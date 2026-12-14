package windows.bindgen

import windows.metadata.*

class Generator(private val meta: Metadata, private val root: String) {
    private val bodies = LinkedHashMap<String, StringBuilder>()
    private val edges = HashMap<String, MutableSet<String>>()
    private val wrapped = HashSet<Def>()
    private val implemented = HashSet<Def>()
    private val named = HashMap<String, String>()
    private val placements = HashMap<Def, Placement>()
    private val plain = HashMap<Def, Boolean>()
    private val methodNames = HashMap<Def, List<String>>()
    private val procs = HashMap<String, Int>()
    private val thunks = HashMap<String, String>()
    private val claimed = HashSet<String>()
    private val iterators = HashSet<String>()
    private val status = HashMap<String, String>()
    private val byNamespace: Map<String, List<Def>> by lazy { meta.types.values.filter { it.outer == null }.groupBy { it.namespace }.mapValues { e -> e.value.sortedBy { it.name } } }
    private val typeNames: Set<String> by lazy { byNamespace.values.flatten().filter { it.name != "Apis" }.mapTo(HashSet()) { packageOf(it.namespace) + "\t" + it.name } }
    private var here = ""
    var count = 0
        private set

    init {
        for (d in meta.types.values) if (d.outer == null && d.winrt && wrapper(d)) named[d.key] = fqn(d)
    }

    fun packageOf(namespace: String): String = root + namespace.removePrefix("Windows").lowercase()

    fun pathOf(namespace: String): String = packageOf(namespace).replace('.', '/') + "/" + namespace.removePrefix("Windows.").replace('.', '_') + ".kt"

    fun namespaces(): List<String> = byNamespace.keys.filter { it.startsWith("Windows.") }.sorted()

    fun namespace(ns: String): String? {
        here = ns
        for (d in byNamespace[ns].orEmpty()) if (ns.startsWith(WIN32)) win32Def(d) else winrtDef(d)
        val body = bodies.remove(ns) ?: return null
        return file(ns, body)
    }

    fun reaches(ns: String): Set<String> = edges[ns].orEmpty()

    fun links(ns: String): Map<String, String> {
        val out = HashMap<String, String>()
        for (d in byNamespace[ns].orEmpty()) when {
            d.winrt -> out[d.name] = "https://learn.microsoft.com/uwp/api/${d.key}"
            d.name == "Apis" -> {
                for (m in d.methods) documented(meta.attributes(d.md, MdTables.METHOD_DEF, m.row))?.let { out.keep(m.name, it) }
                for (f in d.fields) documented(meta.attributes(d.md, MdTables.FIELD, f.row))?.let { out.keep(f.name, it) }
            }
            else -> documented(d.attributes)?.let { out.keep(d.name, it) }
        }
        return out
    }

    private fun documented(attributes: List<Attribute>): String? =
        (attributes.firstOrNull { it.name == "DocumentationAttribute" }?.args?.firstOrNull() as? String)?.takeIf { it.startsWith("https://") }

    fun census(): String {
        val total = LinkedHashMap<String, Int>()
        val generated = HashMap<String, Int>()
        val gaps = HashMap<String, ArrayList<String>>()
        fun row(kind: String, ns: String, name: String) {
            val key = "$kind\t$ns\t$name"
            val reason = status[key] ?: "not generated"
            total[kind] = (total[kind] ?: 0) + 1
            if (reason == GENERATED) generated[kind] = (generated[kind] ?: 0) + 1 else gaps.getOrPut(reason) { ArrayList() }.add(key)
        }
        for (ns in namespaces()) for (d in byNamespace[ns].orEmpty()) {
            if (d.name == "Apis") {
                for (f in d.fields) row(CONSTANT, ns, f.name)
                for (m in d.methods) row(FUNCTION, ns, m.name)
                continue
            }
            row(TYPE, ns, d.name)
            if (d.kind == Kind.INTERFACE) for (m in d.methods) row(METHOD, ns, "${d.name}.${m.name}")
            if (d.kind == Kind.ENUM) for (f in literals(d)) row(ENUM_VALUE, ns, "${d.name}.${f.name}")
        }
        val text = StringBuilder()
        for ((kind, n) in total) text.append(kind).append('\t').append(generated[kind] ?: 0).append(" of ").append(n).append('\n')
        val largest = gaps.entries.sortedWith(compareByDescending<Map.Entry<String, ArrayList<String>>> { it.value.size }.thenBy { it.key })
        for ((reason, keys) in largest) for (k in keys) text.append(k).append('\t').append(reason).append('\n')
        return text.toString()
    }

    private fun file(ns: String, body: StringBuilder): String {
        val pkg = packageOf(ns)
        val head = StringBuilder("@file:OptIn(ExperimentalForeignApi::class)\n@file:Suppress(\"DEPRECATION\")\n\npackage $pkg\n\nimport kotlinx.cinterop.*\n")
        head.append("import $RUNTIME.*\n")
        head.append('\n')
        procs[ns]?.let { head.append("private val procs = LongArray($it)\n\n") }
        return head.append(body).toString()
    }

    private fun out(): StringBuilder = bodies.getOrPut(here) { StringBuilder() }

    private inline fun inside(ns: String, block: () -> Unit) {
        val was = here
        here = ns
        block()
        here = was
    }

    private fun use(ns: String) {
        if (ns != here) edges.getOrPut(here) { HashSet() }.add(ns)
    }

    private fun ref(d: Def): String {
        use(d.namespace)
        return if (packageOf(d.namespace) == packageOf(here)) d.name else fqn(d)
    }

    private fun claim(kind: String, name: String): Boolean = claimed.add(packageOf(here) + "\t" + kind + "\t" + name)

    private fun took(kind: String, ns: String, name: String) {
        status["$kind\t$ns\t$name"] = GENERATED
    }

    private fun skip(kind: String, ns: String, name: String, reason: String) {
        status.keep("$kind\t$ns\t$name", reason)
    }

    private fun reused(d: Def) = d.namespace == FOUNDATION && d.name in KOTLIN_NATIVE

    private fun canon(d: Def): Def = if (d.outer == null) meta.types[d.key] ?: d else d

    private fun literals(d: Def) = d.fields.filter { it.flags and 0x40 != 0 }

    private fun fieldsOf(d: Def) = d.fields.filter { it.flags and 0x10 == 0 }

    private fun wrapper(d: Def) = d.kind == Kind.CLASS && d.base != "System.Attribute" ||
        d.kind == Kind.INTERFACE && d.guid != null && '`' !in d.name && d.attribute("ExclusiveToAttribute") == null

    private fun win32Def(d: Def) {
        if (d.name != "Apis") return win32Item(d, d)
        for (f in d.fields) constant(d, f)
        for (m in d.methods) if (meta.x64(meta.attributes(d.md, MdTables.METHOD_DEF, m.row))) flat(d, m) else skip(FUNCTION, d.namespace, m.name, "not on x64")
    }

    private fun win32Item(owner: Def, item: Any) {
        when (item) {
            is Method -> flat(owner, item)
            is Field -> constant(owner, item)
            is Def -> win32Type(item)
        }
    }

    private fun win32Type(d: Def) {
        when (d.kind) {
            Kind.STRUCT -> if (d.guid != null && d.fields.isEmpty()) classId(d) else declareStruct(d)
            Kind.INTERFACE -> {
                comWrapper(d)
                if (d.guid != null) implementation(d)
            }
            Kind.ENUM -> enumeration(d)
            Kind.TYPEDEF -> typedef(d)
            Kind.DELEGATE -> skip(TYPE, d.namespace, d.name, "a function pointer type, passed as a CPointer")
            Kind.CLASS -> skip(TYPE, d.namespace, d.name, if (d.base == "System.Attribute") "an attribute of the metadata" else "a class of no shape")
        }
    }

    private fun cOf(t: Ty): String = when (t) {
        is Prim -> PRIM_C[t.code] ?: "void*"
        is Ref -> refC(t)
        else -> "void*"
    }

    private fun refC(t: Ref): String {
        if (t.name == "System.Guid") return "GUID"
        val d = canon(t.def ?: return "void*")
        return when (d.kind) {
            Kind.ENUM, Kind.TYPEDEF -> cOf(d.underlying())
            Kind.STRUCT -> if (d.winrt) "" else structRef(d)
            else -> "void*"
        }
    }

    private fun structRef(d: Def): String {
        if (d.outer != null) return d.name
        if (reused(d)) return "platform.windows.${d.name}"
        return ref(d)
    }

    private fun declareStruct(d: Def) {
        if (!wrapped.add(d)) return
        if (reused(d)) return skip(TYPE, d.namespace, d.name, KN)
        inside(d.namespace) {
            if (claim("t", d.name)) {
                val text = StringBuilder()
                structClass(d, text, "")
                out().append(text).append('\n')
                took(TYPE, d.namespace, d.name)
                count++
            } else {
                skip(TYPE, d.namespace, d.name, TWICE)
            }
        }
    }

    private class Placement(val offsets: LongArray, val size: Long, val align: Int)

    private fun placed(d: Def): Placement = placements.getOrPut(d) {
        val fields = fieldsOf(d)
        val offsets = LongArray(fields.size)
        var end = 0L
        var align = 1
        for ((i, f) in fields.withIndex()) {
            val (size, natural) = sizeOf(f.type)
            val a = if (d.packing > 0) minOf(natural, d.packing) else natural
            align = maxOf(align, a)
            val at = if (d.explicit) meta.fieldOffset(d.md, f.row) else (end + a - 1) / a * a
            offsets[i] = at
            end = maxOf(end, at + size)
        }
        Placement(offsets, maxOf(1L, (end + align - 1) / align * align), align)
    }

    private fun sizeOf(t: Ty): Pair<Long, Int> = when (t) {
        is Prim -> (PRIM_SIZE[t.code] ?: 8).let { it.toLong() to it }
        is Fixed -> sizeOf(t.of).let { it.first * t.size to it.second }
        is Ref -> refSize(t)
        else -> 8L to 8
    }

    private fun refSize(t: Ref): Pair<Long, Int> {
        if (t.name == "System.Guid") return 16L to 4
        val d = canon(t.def ?: return 8L to 8)
        return when (d.kind) {
            Kind.ENUM, Kind.TYPEDEF -> sizeOf(d.underlying())
            Kind.STRUCT -> placed(d).let { it.size to it.align }
            else -> 8L to 8
        }
    }

    private fun nestedOf(t: Ty): Def? = (((t as? Fixed)?.of ?: t) as? Ref)?.def?.takeIf { it.outer != null && it.kind == Kind.STRUCT }

    private fun structClass(d: Def, sb: StringBuilder, indent: String) {
        val p = placed(d)
        val fields = fieldsOf(d)
        sb.append(indent).append("class ${d.name}(rawPtr: NativePtr) : CStructVar(rawPtr) {\n")
        sb.append(indent).append("    companion object : CStructVar.Type(${p.size}, ${p.align})\n")
        for (inner in fields.mapNotNull { nestedOf(it.type) }.distinct()) {
            sb.append('\n')
            structClass(inner, sb, "$indent    ")
        }
        if (fields.isNotEmpty()) sb.append('\n')
        for ((i, f) in fields.withIndex()) field(f, p.offsets[i], sb, "$indent    ")
        sb.append(indent).append("}\n")
    }

    private fun field(f: Field, offset: Long, sb: StringBuilder, indent: String) {
        val name = member(f.name)
        val t = f.type
        if (t is Fixed) {
            val element = varOf(t.of) ?: return
            sb.append(indent).append("val $name: CPointer<${element.first}> get() = arrayMemberAt(${offset}L)\n")
            return
        }
        val (v, kt) = varOf(t) ?: return
        if (kt == null) {
            sb.append(indent).append("val $name: $v get() = memberAt(${offset}L)\n")
            return
        }
        sb.append(indent).append("var $name: $kt\n")
        sb.append(indent).append("    get() = memberAt<$v>(${offset}L).value\n")
        sb.append(indent).append("    set(value) {\n")
        sb.append(indent).append("        memberAt<$v>(${offset}L).value = value\n")
        sb.append(indent).append("    }\n")
    }

    private fun varOf(t: Ty): Pair<String, String?>? = when (t) {
        is Prim -> PRIM_VAR[t.code]?.let { it to PRIM_KT.getValue(t.code) } ?: ("COpaquePointerVar" to "COpaquePointer?")
        is Ptr -> "COpaquePointerVar" to "COpaquePointer?"
        is Ref -> if (t.name == "System.Guid") "GUID" to null else t.def?.let { refVar(canon(it)) }
        else -> null
    }

    private fun refVar(d: Def): Pair<String, String?>? = when (d.kind) {
        Kind.ENUM, Kind.TYPEDEF -> varOf(d.underlying())
        Kind.STRUCT -> if (d.winrt) null else structRef(d) to null
        else -> "COpaquePointerVar" to "COpaquePointer?"
    }

    private fun enumeration(d: Def) {
        if (!wrapped.add(d)) return
        when {
            !claim("t", d.name) -> skip(TYPE, d.namespace, d.name, TWICE)
            else -> {
                out().append("typealias ${d.name} = ${ktOfC(cOf(d.underlying()))}\n\n")
                took(TYPE, d.namespace, d.name)
            }
        }
        for (f in literals(d)) constant(d, f)
    }

    private fun typedef(d: Def) {
        if (!wrapped.add(d)) return
        when {
            !claim("t", d.name) -> skip(TYPE, d.namespace, d.name, TWICE)
            else -> {
                out().append("typealias ${d.name} = ${ktResultOfC(cOf(d.underlying()))}\n\n")
                took(TYPE, d.namespace, d.name)
            }
        }
    }

    private fun ktOfC(c: String): String = C_KT[c] ?: "CValue<$c>"

    private fun ktResultOfC(c: String): String = if (c == "void*") "COpaquePointer?" else ktOfC(c)

    private fun flat(owner: Def, m: Method) {
        val ns = owner.namespace
        val dll = meta.dll(owner.md, m.row) ?: return skip(FUNCTION, ns, m.name, "names no DLL")
        val result = cOf(m.sig.result)
        val params = m.sig.params.map { cOf(it) }
        if (result !in SCALARS) return skip(FUNCTION, ns, m.name, "returns a struct by value")
        if (params.any { it.isEmpty() }) return skip(FUNCTION, ns, m.name, "takes a WinRT struct")
        if (!claim("f", m.name + params.joinToString(",", "(", ")") { ktOfC(it) })) return skip(FUNCTION, ns, m.name, TWICE)
        val names = m.params.map { param(it) }
        val args = names.mapIndexed { k, n -> "$n: ${ktOfC(params[k])}" }.joinToString(", ")
        val kt = ktResultOfC(result)
        val slot = procs[here] ?: 0
        procs[here] = slot + 1
        val library = if ('.' in dll) dll else "$dll.dll"
        val sb = out()
        sb.append("fun ${m.name}($args): $kt = ${nativeCall("proc(procs, $slot, \"$library\", \"${m.name}\")", params, names, result, null)}\n\n")
        valuesOverload(m.name, names, params, kt)?.let { sb.append(it).append('\n') }
        took(FUNCTION, ns, m.name)
        count++
    }

    private fun nativeCall(target: String, params: List<String>, names: List<String>, result: String, self: String?): String {
        val types = listOfNotNull(self?.let { "Long" }) + params.map { abiType(it) }
        val args = listOfNotNull(self?.let { "address($it)" }) + params.indices.map { abiArg(params[it], names[it]) }
        val call = "$target.toCPointer<CFunction<(${types.joinToString(", ")}) -> ${abiType(result)}>>()!!(${args.joinToString(", ")})" + (ABI_RESULTS[result] ?: "")
        return if (params.any { it !in SCALARS }) "memScoped { $call }" else call
    }

    private fun valuesOverload(name: String, names: List<String>, params: List<String>, kt: String): String? {
        if ("void*" !in params) return null
        val decl = names.indices.joinToString(", ") { "${names[it]}: ${if (params[it] == "void*") "CValuesRef<*>?" else ktOfC(params[it])}" }
        val args = names.indices.joinToString(", ") { if (params[it] == "void*") "${names[it]}?.getPointer(this)" else names[it] }
        return "fun $name($decl): $kt = memScoped { $name($args) }\n"
    }

    private fun abiType(c: String): String = when (c) {
        "void" -> "Unit"
        "float" -> "Float"
        "double" -> "Double"
        "int", "unsigned int", "unsigned char", "unsigned short", "signed char", "short" -> "Int"
        else -> "Long"
    }

    private fun abiArg(c: String, n: String): String = when (c) {
        "void*" -> "address($n)"
        "int", "long long", "float", "double" -> n
        "unsigned int", "unsigned char", "unsigned short", "signed char", "short" -> "$n.toInt()"
        "unsigned long long" -> "$n.toLong()"
        else -> "byValue($n.getPointer(this), sizeOf<$c>())"
    }

    private fun constant(owner: Def, f: Field) {
        val enum = owner.kind == Kind.ENUM
        val kind = if (enum) ENUM_VALUE else CONSTANT
        val entry = if (enum) "${owner.name}.${f.name}" else f.name
        val ns = owner.namespace
        val name = if (packageOf(here) + "\t" + f.name in typeNames) f.name + "_" else f.name
        if (!claim("v", name)) return skip(kind, ns, entry, TWICE)
        val sb = out()
        val attributes = meta.attributes(owner.md, MdTables.FIELD, f.row)
        val guid = attributes.firstOrNull { it.name == "GuidAttribute" }?.let { Guid.of(it.args) }
        val value = meta.constant(owner.md, f.row)
        when {
            guid != null -> sb.append("val $name: CValue<GUID> get() = ${guidExpr(guid)}\n\n")
            value == null -> {
                val d = defOf(f.type)?.takeIf { it.kind == Kind.STRUCT && !it.winrt } ?: return skip(kind, ns, entry, "a value of no shape")
                val text = attributes.firstOrNull { it.name == "ConstantAttribute" }?.args?.firstOrNull() as? String
                val init = text?.let { structValue(d, it) } ?: return skip(kind, ns, entry, "a struct value whose text does not fit its fields")
                sb.append("val $name: CValue<${structRef(d)}> get() = cValue {\n$init}\n\n")
            }
            else -> {
                val kt = if (value is String) "String" else ktOfC(cOf(f.type))
                if (kt == "CPointer<*>?" && value is Long) {
                    sb.append("val $name: COpaquePointer? get() = (${value}L).toCPointer()\n\n")
                } else {
                    val text = literal(value, kt) ?: return skip(kind, ns, entry, "a $kt value Kotlin has no literal for")
                    sb.append("const val $name: $kt = $text\n\n")
                }
            }
        }
        took(kind, ns, entry)
        count++
    }

    private fun structValue(d: Def, text: String): String? {
        val numbers = text.split('{', '}', ',').map { it.trim() }.filter { it.isNotEmpty() }.map { it.toLongOrNull() ?: return null }
        val lines = StringBuilder()
        val rest = numbers.iterator()
        if (!fill(d, "", rest, lines) || rest.hasNext()) return null
        return lines.toString()
    }

    private fun fill(d: Def, path: String, rest: Iterator<Long>, lines: StringBuilder): Boolean {
        for (f in fieldsOf(d)) {
            val name = path + member(f.name)
            val t = f.type
            val nested = defOf(t)?.takeIf { it.kind == Kind.STRUCT }
            when {
                t is Ref && t.name == "System.Guid" -> {
                    val parts = List(11) { if (rest.hasNext()) rest.next() else return false }
                    if (parts.withIndex().any { (i, v) -> v < 0 || v >= 1L shl GUID_BITS[i] }) return false
                    val target = if (reused(d)) "$name.ptr.reinterpret()" else "$name.ptr"
                    lines.append("    ${guidExpr(Guid.of(parts)!!)}.place($target)\n")
                }
                t is Fixed -> for (i in 0 until t.size) lines.append("    $name[$i] = ${scalar(t.of, rest) ?: return false}\n")
                nested != null -> if (!fill(nested, "$name.", rest, lines)) return false
                else -> lines.append("    $name = ${scalar(t, rest) ?: return false}\n")
            }
        }
        return true
    }

    private fun scalar(t: Ty, rest: Iterator<Long>): String? {
        if (!rest.hasNext()) return null
        val v = rest.next()
        val kt = varOf(t)?.second ?: return null
        return if (kt == "COpaquePointer?") "null".takeIf { v == 0L } else literal(v, kt)
    }

    private fun classId(d: Def) {
        if (!wrapped.add(d)) return
        inside(d.namespace) {
            if (!claim("v", d.name)) {
                skip(TYPE, d.namespace, d.name, TWICE)
            } else {
                out().append("val ${d.name}: CValue<GUID> get() = ${guidExpr(d.guid!!)}\n\n")
                took(TYPE, d.namespace, d.name)
                count++
            }
        }
    }

    private fun literal(v: Any, kt: String): String? = when {
        v is String -> quoted(v)
        v is Float -> if (v.isFinite()) "${v}f" else null
        v is Double -> if (v.isFinite()) "$v" else null
        v !is Long -> null
        kt == "Int" -> if (v > Int.MAX_VALUE) "${v.toInt()}" else "$v"
        kt == "UInt" -> "0x${(v and 0xffffffffL).toString(16)}u"
        kt == "Long" -> if (v == Long.MIN_VALUE) "Long.MIN_VALUE" else "${v}L"
        kt == "ULong" -> "0x${v.toULong().toString(16)}uL"
        kt == "Short" || kt == "Byte" -> "$v"
        kt == "UShort" || kt == "UByte" -> "${v and 0xffff}u"
        kt == "Float" -> "${v}f"
        kt == "Double" -> "$v.0"
        else -> null
    }

    private fun quoted(text: String): String {
        val sb = StringBuilder("\"")
        for (c in text) {
            when {
                c == '\\' || c == '"' || c == '$' -> sb.append('\\').append(c)
                c == '\n' -> sb.append("\\n")
                c == '\r' -> sb.append("\\r")
                c == '\t' -> sb.append("\\t")
                c < ' ' || c == '\u007f' || c.isSurrogate() -> sb.append("\\u").append(c.code.toString(16).padStart(4, '0'))
                else -> sb.append(c)
            }
        }
        return sb.append('"').toString()
    }

    private fun guidExpr(g: Guid): String {
        val d4 = g.data4.fold(0L) { a, b -> (a shl 8) or (b.toLong() and 0xff) }
        return "guidOf(0x${g.data1.toString(16)}u, 0x${g.data2.toString(16)}u, 0x${g.data3.toString(16)}u, 0x${d4.toULong().toString(16)}uL)"
    }

    private fun vtableThunk(d: Def, slot: Int, result: String, params: List<String>): String {
        val type = "$result (*)(${(listOf("void*") + params).joinToString(", ")})"
        val key = "$here|${d.key}|$slot|$type"
        thunks[key]?.let { return it }
        val base = "abi" + d.key.substringAfterLast('.').replace('/', '_').replace('`', '_') + "_" + slot
        val name = if (thunks.values.contains(base)) base + "_" + thunks.size else base
        thunks[key] = name
        val names = params.indices.map { "a$it" }
        val decl = (listOf("self: COpaquePointer?") + params.indices.map { "${names[it]}: ${ktOfC(params[it])}" }).joinToString(", ")
        out().append("private fun $name($decl): ${ktResultOfC(result)} = ${nativeCall("method(self, $slot)", params, names, result, "self")}\n\n")
        return name
    }

    private fun baseOf(d: Def): Def? = (d.interfaces.firstOrNull()?.first as? Ref)?.def?.let { canon(it) }

    private fun slots(d: Def): Int {
        val base = baseOf(d) ?: return 0
        return slots(base) + base.methods.size
    }

    private fun namesOf(d: Def): List<String> = methodNames.getOrPut(d) {
        val used = HashSet<String>()
        var b = baseOf(d)
        while (b != null) {
            used.addAll(namesOf(b))
            b = baseOf(b)
        }
        val first = slots(d)
        d.methods.mapIndexed { i, m -> if (used.add(m.name)) m.name else "${m.name}_${first + i}" }
    }

    private fun comWrapper(d: Def) {
        if (!wrapped.add(d)) return
        inside(d.namespace) { comClass(d) }
    }

    private fun parentOf(d: Def): String {
        val base = baseOf(d) ?: return "ComObject"
        return ref(base)
    }

    private fun comClass(d: Def) {
        if (!claim("t", d.name)) return skip(TYPE, d.namespace, d.name, TWICE)
        val parent = parentOf(d)
        val first = slots(d)
        val names = namesOf(d)
        val sb = StringBuilder()
        sb.append("open class ${d.name}(ptr: COpaquePointer) : $parent(ptr) {\n")
        for ((i, m) in d.methods.withIndex()) {
            val entry = "${d.name}.${m.name}"
            val result = cOf(m.sig.result)
            val params = m.sig.params.map { cOf(it) }
            if (result !in SCALARS || params.any { it.isEmpty() }) {
                skip(METHOD, d.namespace, entry, if (result !in SCALARS) "returns a struct by value" else "takes a WinRT struct")
                continue
            }
            val thunk = vtableThunk(d, first + i, result, params)
            val pn = m.params.map { param(it) }
            val args = pn.mapIndexed { k, n -> "$n: ${ktOfC(params[k])}" }.joinToString(", ")
            val call = "$thunk(${(listOf("ptr") + pn).joinToString(", ")})"
            val hresult = (m.sig.result as? Ref)?.name?.endsWith(".HRESULT") == true
            val kt = ktResultOfC(result)
            sb.append("    fun ${names[i]}($args): $kt = ${if (hresult) "checkHresult($call)" else call}\n")
            valuesOverload(names[i], pn, params, kt)?.let { sb.append("    ").append(it) }
            took(METHOD, d.namespace, entry)
        }
        d.guid?.let { sb.append("\n    companion object {\n        val IID: CValue<GUID> get() = ${guidExpr(it)}\n    }\n") }
        sb.append("}\n\n")
        out().append(sb)
        took(TYPE, d.namespace, d.name)
        count++
    }

    private fun implementation(d: Def) {
        if (!implemented.add(d) || !claim("t", d.name + IMPL)) return
        val unnamed = generateSequence(baseOf(d)) { baseOf(it) }.takeWhile { it.name != "IUnknown" && it.guid == null }.toList()
        val base = baseOf(unnamed.lastOrNull() ?: d)?.takeIf { it.name != "IUnknown" }
        val parent = base?.let { ref(it) + IMPL }
        val sb = StringBuilder()
        sb.append("interface ${d.name}$IMPL${if (parent == null) "" else " : $parent"} {\n")
        for (x in unnamed.reversed() + d) {
            val names = namesOf(x)
            for ((i, m) in x.methods.withIndex()) {
                val params = implParams(m) ?: continue
                val pn = m.params.map { param(it) }
                sb.append("    fun ${names[i]}(${pn.zip(params).joinToString(", ") { (n, t) -> "$n: $t" }}): Int\n")
            }
        }
        val chain = generateSequence(d) { x -> baseOf(x)?.takeIf { it.name != "IUnknown" } }.toList().reversed()
        val iids = chain.reversed().mapNotNull { it.guid }.joinToString(", ") { guidExpr(it) }
        val slots = chain.flatMap { x -> x.methods.mapIndexed { i, m -> implSlot(d, namesOf(x)[i], m) } }
        sb.append("\n    companion object {\n        val IID: CValue<GUID> get() = ${guidExpr(d.guid!!)}\n\n        val face: ComFace by lazy {\n            comFace(listOf($iids), listOf(\n")
        for (s in slots) sb.append("                $s,\n")
        sb.append("            ))\n        }\n    }\n}\n\n")
        out().append(sb)
        count++
    }

    private fun implParams(m: Method): List<String>? {
        if (cOf(m.sig.result) != "int") return null
        return m.sig.params.map { implType(cOf(it)) ?: return null }
    }

    private fun implType(c: String): String? = if (c == "void*") "COpaquePointer?" else C_KT[c]?.takeIf { it != "Unit" }

    private fun implSlot(d: Def, name: String, m: Method): String {
        val params = implParams(m) ?: return "null"
        val args = params.indices.joinToString("") { ", a$it: ${params[it]}" }
        val call = params.indices.joinToString(", ") { "a$it" }
        return "staticCFunction { self: COpaquePointer?$args -> implemented(self) { (it as ${d.name}$IMPL).$name($call) } }"
    }

    private fun safe(n: String) = if (n in KEYWORDS) "`$n`" else n

    private fun param(n: String) = if (n in KEYWORDS) "`$n`" else if (n in RESERVED) n + "0" else n

    private fun member(n: String) = if (n in KEYWORDS) "`$n`" else if (n == "rawPtr") n + "0" else n

    private fun lower(n: String) = safe(n.replaceFirstChar { it.lowercaseChar() })

    private fun fqn(d: Def) = packageOf(d.namespace) + "." + d.name

    private fun defOf(t: Ty): Def? = when (t) {
        is Ref -> t.def?.let { canon(it) }
        is Inst -> t.generic.def
        else -> null
    }

    private fun argsOf(t: Ty): List<Ty> = (t as? Inst)?.args ?: emptyList()

    private fun subst(t: Ty, args: List<Ty>): Ty = when {
        t is Var && t.index < args.size -> args[t.index]
        t is Inst -> Inst(t.generic, t.args.map { subst(it, args) })
        else -> t
    }

    private fun substituted(sig: MethodSig, args: List<Ty>) = if (args.isEmpty()) sig else MethodSig(subst(sig.result, args), sig.params.map { subst(it, args) })

    private fun typeKey(t: Ty): String = when (t) {
        is Inst -> t.generic.name + "<" + t.args.joinToString(",") { typeKey(it) } + ">"
        is Ref -> t.name
        is Prim -> "${t.code}"
        else -> "?"
    }

    private fun isVoid(t: Ty) = t is Prim && t.code == 1

    private fun isCom(t: Ty) = t is Prim && t.code == 0x1c || defOf(t)?.kind.let { it == Kind.CLASS || it == Kind.INTERFACE }

    private fun isDelegate(t: Ty) = defOf(t)?.kind == Kind.DELEGATE

    private fun signature(t: Ty): String? = when (t) {
        is Prim -> PRIM_SIG[t.code]
        is Inst -> {
            val g = t.generic.def?.guid ?: return null
            val args = t.args.map { signature(it) ?: return null }
            "pinterface({$g};${args.joinToString(";")})"
        }
        is Ref -> {
            val d = t.def
            when {
                t.name == "System.Guid" -> "g16"
                d == null -> null
                d.kind == Kind.ENUM -> "enum(${d.key};${if (d.underlying().let { it is Prim && it.code == 9 }) "u4" else "i4"})"
                d.kind == Kind.STRUCT -> "struct(${d.key};${fieldsOf(d).map { signature(it.type) ?: return null }.joinToString(";")})"
                d.kind == Kind.DELEGATE -> d.guid?.let { "delegate({$it})" }
                d.kind == Kind.INTERFACE -> d.guid?.let { "{$it}" }
                d.kind == Kind.CLASS -> d.interfaces.firstOrNull { it.second }?.let { signature(it.first) }?.let { "rc(${d.key};$it)" }
                else -> null
            }
        }
        else -> null
    }

    fun iid(t: Ty): Guid? = when (t) {
        is Inst -> signature(t)?.let { Guid.pinterface(it) }
        is Ref -> t.def?.guid
        else -> null
    }

    private fun winrtDef(d: Def) {
        when {
            d.kind == Kind.CLASS && d.base == "System.Attribute" -> skip(TYPE, d.namespace, d.name, "an attribute of the metadata")
            d.kind == Kind.DELEGATE -> skip(TYPE, d.namespace, d.name, "a Kotlin function type where it is used")
            d.kind == Kind.INTERFACE && '`' in d.name -> skip(TYPE, d.namespace, d.name, "generic, a class for each use")
            d.kind == Kind.INTERFACE && d.attribute("ExclusiveToAttribute") != null -> skip(TYPE, d.namespace, d.name, "exclusive to a runtime class, which gives its members")
            else -> winrt(d)
        }
    }

    private fun winrt(d: Def) {
        when (d.kind) {
            Kind.CLASS -> if (wrapped.add(d)) runtimeClass(d)
            Kind.ENUM -> if (wrapped.add(d)) winrtEnum(d)
            Kind.STRUCT -> structOf(d)
            Kind.INTERFACE -> if (d.guid != null && wrapped.add(d)) interfaceClass(Ref(d.key, d), d)
            else -> skip(TYPE, d.namespace, d.name, "a Kotlin function type where it is used")
        }
    }

    private fun winrtEnum(d: Def) {
        if (!claim("t", d.name)) return skip(TYPE, d.namespace, d.name, TWICE)
        val sb = out()
        sb.append("object ${d.name} {\n")
        for (f in literals(d)) {
            sb.append("    const val ${safe(f.name)}: Int = ${(meta.constant(d.md, f.row) as Long).toInt()}\n")
            took(ENUM_VALUE, d.namespace, "${d.name}.${f.name}")
        }
        sb.append("}\n\n")
        took(TYPE, d.namespace, d.name)
        count++
    }

    private fun plainStruct(d: Def): Boolean = plain.getOrPut(d) { fieldsOf(d).isNotEmpty() && fieldsOf(d).all { plainField(it.type) } }

    private fun plainField(t: Ty): Boolean = t is Prim && t.code in 2..0xd ||
        t is Ref && t.def?.let { canon(it) }?.let { it.kind == Kind.ENUM || it.kind == Kind.STRUCT && it.winrt && plainStruct(it) } == true

    private fun winrtStructOf(t: Ty): Def? = (t as? Ref)?.def?.let { canon(it) }?.takeIf { it.kind == Kind.STRUCT && it.winrt && plainStruct(it) }

    private fun structOf(d: Def): String? {
        if (!plainStruct(d)) {
            skip(TYPE, d.namespace, d.name, "a field that is not a number, enum or plain struct")
            return null
        }
        if (d.namespace == here) declareWinrtStruct(d)
        use(d.namespace)
        return fqn(d)
    }

    private fun declareWinrtStruct(d: Def) {
        if (!wrapped.add(d)) return
        inside(d.namespace) {
            if (claim("t", d.name)) winrtStruct(d) else skip(TYPE, d.namespace, d.name, TWICE)
        }
    }

    private fun winrtStruct(d: Def) {
        val fields = fieldsOf(d)
        val at = placed(d).offsets
        val sb = out()
        sb.append("data class ${d.name}(${fields.joinToString(", ") { "val ${lower(it.name)}: ${plainKt(it.type)}" }}) {\n")
        sb.append("    fun write(memory: COpaquePointer) {\n")
        for ((i, f) in fields.withIndex()) sb.append("        ").append(store(f.type, at[i], lower(f.name))).append('\n')
        sb.append("    }\n\n    companion object {\n")
        sb.append("        fun read(memory: COpaquePointer): ${d.name} = ${d.name}(${fields.indices.joinToString(", ") { load(fields[it].type, at[it]) }})\n")
        sb.append("    }\n}\n\n")
        took(TYPE, d.namespace, d.name)
        count++
    }

    private fun plainKt(t: Ty): String = when {
        t is Prim && t.code == 2 -> "Boolean"
        t is Prim && t.code == 3 -> "Char"
        t is Prim -> PRIM_KT.getValue(t.code)
        else -> winrtStructOf(t)?.let { structOf(it)!! } ?: enumKt(t)
    }

    private fun enumKt(t: Ty) = if (cOf(t) == "unsigned int") "UInt" else "Int"

    private fun enumVar(t: Ty) = if (cOf(t) == "unsigned int") "UIntVar" else "IntVar"

    private fun store(t: Ty, offset: Long, v: String): String = when {
        t is Prim && t.code == 2 -> "fieldAt<UByteVar>(memory, ${offset}L).value = if ($v) 1u else 0u"
        t is Prim && t.code == 3 -> "fieldAt<UShortVar>(memory, ${offset}L).value = $v.code.toUShort()"
        t is Prim -> "fieldAt<${PRIM_VAR.getValue(t.code)}>(memory, ${offset}L).value = $v"
        winrtStructOf(t) != null -> "$v.write(shifted(memory, ${offset}L))"
        else -> "fieldAt<${enumVar(t)}>(memory, ${offset}L).value = $v"
    }

    private fun load(t: Ty, offset: Long): String = when {
        t is Prim && t.code == 2 -> "fieldAt<UByteVar>(memory, ${offset}L).value.toInt() != 0"
        t is Prim && t.code == 3 -> "fieldAt<UShortVar>(memory, ${offset}L).value.toInt().toChar()"
        t is Prim -> "fieldAt<${PRIM_VAR.getValue(t.code)}>(memory, ${offset}L).value"
        winrtStructOf(t) != null -> "${structOf(winrtStructOf(t)!!)}.read(shifted(memory, ${offset}L))"
        else -> "fieldAt<${enumVar(t)}>(memory, ${offset}L).value"
    }

    private fun words(d: Def) = (placed(d).size + 7) / 8

    private class Member(val text: String, val signature: String)

    private class Base(val type: String, val overrides: List<String>)

    private class Async(val completed: Int, val results: Int, val handler: Guid, val result: Ty)

    private fun runtimeClass(d: Def) {
        named[d.key] = fqn(d)
        if (!claim("t", d.name)) return skip(TYPE, d.namespace, d.name, TWICE)
        val members = LinkedHashMap<String, Member>()
        val statics = LinkedHashMap<String, Member>()
        val ctors = StringBuilder()
        val helpers = StringBuilder()
        for ((iface, default) in d.interfaces) {
            val def = defOf(iface) ?: continue
            val guid = iid(iface) ?: continue
            val self = if (default) "ptr" else "query(this@${d.name}.ptr, ${guidExpr(guid)})"
            interfaceMembers(def, self, members, argsOf(iface))
        }
        for (a in d.attributes) {
            val type = a.args.firstOrNull() as? String
            when {
                a.name == "StaticAttribute" && type != null -> meta.types[type]?.let { s -> s.guid?.let { interfaceMembers(s, "factory(\"${d.key}\", ${guidExpr(it)})", statics, emptyList()) } }
                a.name == "ActivatableAttribute" && type == null && a.args.size <= 2 -> {
                    ctors.append("    constructor() : this(activate(\"${d.key}\"))\n")
                }
                a.name == "ActivatableAttribute" && type != null -> meta.types[type]?.let { f -> f.guid?.let { factoryCtors(d, f, it, ctors, helpers) } }
            }
        }
        val default = d.interfaces.firstOrNull { it.second }?.let { iid(it.first) }
        val bases = d.interfaces.mapNotNull { (iface, _) -> defOf(iface)?.let { collectionBase(it, argsOf(iface), members) } }
        val base = extend(members, bases.firstOrNull { it.type.startsWith(VECTOR) } ?: bases.firstOrNull())
        val sb = out()
        sb.append("class ${d.name}(ptr: COpaquePointer) : $base(ptr) {\n").append(ctors)
        for (m in members.values) sb.append(m.text)
        if (statics.isNotEmpty() || default != null) {
            sb.append("\n    companion object {\n")
            default?.let { sb.append("        val IID: CValue<GUID> get() = ${guidExpr(it)}\n") }
            for (m in statics.values) sb.append(m.text.prependIndent("    ")).append('\n')
            sb.append("    }\n")
        }
        sb.append("}\n\n").append(helpers)
        took(TYPE, d.namespace, d.name)
        count++
    }

    private fun touch(t: Ty) {
        val d = defOf(t) ?: return
        if (t !is Inst || d.kind != Kind.INTERFACE || nesting(t) > DEEPEST || asyncOf(t) != null || "$here|${typeKey(t)}" in named) return
        interfaceClass(t, d)
    }

    private fun nesting(t: Ty): Int = if (t is Inst) 1 + (t.args.maxOfOrNull { nesting(it) } ?: 0) else 0

    private fun interfaceClass(t: Ty, d: Def) {
        val name = if (t is Inst) simple(t) else d.name
        if (!claim("t", name)) return skip(TYPE, d.namespace, d.name, TWICE)
        if (t is Inst) named["$here|${typeKey(t)}"] = packageOf(here) + "." + name
        val members = LinkedHashMap<String, Member>()
        interfaceMembers(d, "ptr", members, argsOf(t))
        val base = extend(members, collectionBase(d, argsOf(t), members))
        if (base.startsWith(ITERATOR)) iterators.add(packageOf(here) + "." + name)
        val sb = out().append("class $name(ptr: COpaquePointer) : $base(ptr) {\n")
        for (m in members.values) sb.append(m.text)
        iid(t)?.let { sb.append("\n    companion object {\n        val IID: CValue<GUID> get() = ${guidExpr(it)}\n    }\n") }
        sb.append("}\n\n")
        if (t !is Inst) took(TYPE, d.namespace, d.name)
        count++
    }

    private fun collectionBase(def: Def, args: List<Ty>, members: Map<String, Member>): Base? {
        if (def.namespace != COLLECTIONS || args.isEmpty()) return null
        val element = ktResult(args[0])
        val (type, shapes) = when (def.name.substringBefore('`')) {
            "IVectorView", "IVector" -> VECTOR to mapOf("get(UInt)" to "): $element = ", "size" to "val size: UInt ")
            "IIterator" -> ITERATOR to mapOf("current" to "val current: $element ", "hasCurrent" to "val hasCurrent: Boolean ", "moveNext()" to "fun moveNext(): Boolean ")
            "IIterable" -> ITERABLE to mapOf("first()" to "fun first(): ${firstIterator(def, args)}? ")
            else -> return null
        }
        if (shapes.any { (key, shape) -> members[key]?.text?.contains(shape) != true }) return null
        if (type == ITERABLE && firstIterator(def, args) !in iterators) return null
        return Base("$type<$element>", shapes.keys.toList())
    }

    private fun firstIterator(def: Def, args: List<Ty>): String {
        val first = def.methods.firstOrNull { it.name == "First" } ?: return ""
        return wrapperName(substituted(first.sig, args).result)
    }

    private fun extend(members: LinkedHashMap<String, Member>, base: Base?): String {
        if (base == null) return "Inspectable"
        for (key in base.overrides) {
            val m = members.getValue(key)
            members[key] = Member("    override " + m.text.removePrefix("    "), m.signature)
        }
        return base.type
    }

    private fun factoryCtors(d: Def, f: Def, guid: Guid, ctors: StringBuilder, helpers: StringBuilder) {
        for ((i, m) in f.methods.withIndex()) {
            val call = abiCall(f, 6 + i, m, m.sig, "factory(\"${d.key}\", ${guidExpr(guid)})") ?: continue
            val name = "new${d.name}$i"
            val params = paramList(m, m.sig)
            val args = m.params.joinToString(", ") { param(it) }
            ctors.append("    constructor($params) : this($name($args))\n")
            helpers.append("private fun $name($params): COpaquePointer = memScoped {\n${call.prependIndent("    ")}\n    out.value!!\n}\n\n")
            took(METHOD, f.namespace, "${f.name}.${m.name}")
        }
    }

    private fun paramList(m: Method, sig: MethodSig) = m.params.zip(sig.params).joinToString(", ") { (n, t) -> "${param(n)}: ${ktParam(t)}" }

    private fun interfaceMembers(def: Def, self: String, into: LinkedHashMap<String, Member>, args: List<Ty>) {
        val methods = def.methods
        for ((i, m) in methods.withIndex()) {
            val entry = "${def.name}.${m.name}"
            val sig = substituted(m.sig, args)
            if (m.name.startsWith("add_")) {
                event(def, i, m, sig, self, into)
                continue
            }
            if (m.name.startsWith("remove_")) continue
            if (m.name.startsWith("put_")) {
                if (methods.none { it.name == "get_" + m.name.removePrefix("put_") }) skip(METHOD, def.namespace, entry, "a setter with no getter")
                continue
            }
            val async = asyncOf(sig.result)
            if (async != null) {
                asyncMember(def, 6 + i, m, sig, self, async, into)
                continue
            }
            val call = abiCall(def, 6 + i, m, sig, self) ?: continue
            val returns = sig.result.takeUnless { isVoid(it) }
            val read = returns?.let { readOut(it) } ?: "Unit"
            val body = "memScoped {\n${call.prependIndent("        ")}\n        $read\n    }"
            val kt = returns?.let { ktResult(it) } ?: "Unit"
            if (m.name.startsWith("get_") && sig.params.isEmpty()) {
                val prop = lower(m.name.removePrefix("get_"))
                if (prop == "ptr" || prop == "released") {
                    skip(METHOD, def.namespace, entry, "the name is ComObject's")
                    continue
                }
                val setter = methods.indexOfFirst { it.name == "put_" + m.name.removePrefix("get_") }
                val handler = setter >= 0 && methods[setter].sig.params.any { isDelegate(it) }
                if (handler) skip(METHOD, def.namespace, "${def.name}.${methods[setter].name}", "a setter taking a handler")
                val set = if (setter < 0 || handler) null else abiCall(def, 6 + setter, methods[setter], substituted(methods[setter].sig, args), self)
                val text = if (set == null) "    val $prop: $kt get() = $body\n" else
                    "    var $prop: $kt\n        get() = $body\n        set(value) = memScoped {\n${set.replace("arg0", "value").prependIndent("            ")}\n        }\n"
                into.keep(prop, Member(text, prop))
                took(METHOD, def.namespace, entry)
                if (set != null) took(METHOD, def.namespace, "${def.name}.${methods[setter].name}")
            } else {
                val operator = OPERATORS[m.name]?.takeIf { def.namespace == COLLECTIONS }
                val name = operator ?: lower(m.name)
                val params = paramList(m, sig)
                val key = name + "(" + sig.params.joinToString(",") { ktParam(it) } + ")"
                if (key == "release()") {
                    skip(METHOD, def.namespace, entry, "the name is ComObject's")
                    continue
                }
                val modifier = if (key == "toString()") "override " else if (operator != null) "operator " else ""
                into.keep(key, Member("    ${modifier}fun $name($params): $kt = $body\n", key))
                took(METHOD, def.namespace, entry)
            }
        }
    }

    private fun asyncOf(t: Ty): Async? {
        val d = defOf(t) ?: return null
        if (d.namespace != "Windows.Foundation" || !d.name.startsWith("IAsync") || d.kind != Kind.INTERFACE) return null
        val completed = d.methods.indexOfFirst { it.name == "put_Completed" }
        val results = d.methods.indexOfFirst { it.name == "GetResults" }
        if (completed < 0 || results < 0) return null
        val args = argsOf(t)
        val handler = iid(subst(d.methods[completed].sig.params[0], args)) ?: return null
        return Async(6 + completed, 6 + results, handler, subst(d.methods[results].sig.result, args))
    }

    private fun asyncMember(def: Def, slot: Int, m: Method, sig: MethodSig, self: String, async: Async, into: LinkedHashMap<String, Member>) {
        val call = abiCall(def, slot, m, sig, self) ?: return
        touch(async.result)
        val result = async.result.takeUnless { isVoid(it) }
        val read = if (result == null) "results(op, ${async.results})" else {
            val (decl, arg) = outSlot(result) ?: return skip(METHOD, def.namespace, "${def.name}.${m.name}", "an async result of no shape")
            "memScoped {\n    $decl\n    checkHresult(call1(op, ${async.results}, address($arg)))\n    ${readOut(result)}\n}"
        }
        val kt = result?.let { ktResult(it) } ?: "Unit"
        val name = lower(m.name)
        val key = name + "(" + sig.params.joinToString(",") { ktParam(it) } + ")"
        val text = "    suspend fun $name(${paramList(m, sig)}): $kt {\n        val operation = memScoped {\n${call.prependIndent("            ")}\n            out.value!!\n        }\n" +
            "        return await(operation, ${async.completed}, ${guidExpr(async.handler)}) { op ->\n${read.prependIndent("            ")}\n        }\n    }\n"
        into.keep(key, Member(text, key))
        took(METHOD, def.namespace, "${def.name}.${m.name}")
    }

    private fun event(def: Def, i: Int, m: Method, sig: MethodSig, self: String, into: LinkedHashMap<String, Member>) {
        val name = m.name.removePrefix("add_")
        val remove = def.methods.indexOfFirst { it.name == "remove_$name" }
        val handler = sig.params.singleOrNull()
        val make = handler?.let { delegateExpr(it, "handler") }
        if (remove < 0 || handler == null || make == null) return skip(METHOD, def.namespace, "${def.name}.${m.name}", "a handler of no shape")
        val text = "    fun on$name(handler: ${lambdaType(handler)}): AutoCloseable = memScoped {\n        subscribe($self, ${6 + i}, ${6 + remove}, ${make.prependIndent("        ").trimStart()})\n    }\n"
        into.keep("on$name", Member(text, "on$name"))
        took(METHOD, def.namespace, "${def.name}.${m.name}")
        took(METHOD, def.namespace, "${def.name}.remove_$name")
    }

    private fun invokeOf(t: Ty): MethodSig? {
        val invoke = defOf(t)?.methods?.firstOrNull { it.name == "Invoke" } ?: return null
        return substituted(invoke.sig, argsOf(t)).takeIf { isVoid(it.result) && it.params.size <= 3 }
    }

    private fun delegateExpr(t: Ty, handler: String): String? {
        val sig = invokeOf(t) ?: return null
        val iid = iid(t) ?: return null
        val body = StringBuilder()
        val values = ArrayList<String>()
        val lent = StringBuilder()
        for ((k, p) in sig.params.withIndex()) {
            touch(p)
            val v = fromRaw(p, "a$k") ?: return null
            if (isCom(p)) {
                body.append("val p$k = $v\n")
                values.add("p$k")
                lent.append("p$k?.release()\n")
            } else {
                values.add(v)
            }
        }
        body.append("$handler(${values.joinToString(", ")})\n").append(lent)
        val head = if (sig.params.isEmpty()) "" else " " + sig.params.indices.joinToString(", ") { "a$it" } + " ->"
        return "delegate${sig.params.size}(${guidExpr(iid)}) {$head\n${body.toString().trimEnd().prependIndent("    ")}\n}"
    }

    private fun lambdaType(t: Ty): String = "(" + invokeOf(t)!!.params.joinToString(", ") { ktResult(it) } + ") -> Unit"

    private fun fromRaw(t: Ty, raw: String): String? = when {
        t is Prim && t.code == 0xe -> "lentHstring($raw)"
        t is Prim && t.code == 2 -> "$raw.toInt() and 0xff != 0"
        t is Prim && t.code == 3 -> "$raw.toInt().toChar()"
        t is Prim && t.code in 4..0xb -> raw + RAW[t.code]
        t is Ref && t.def?.kind == Kind.ENUM -> if (cOf(t) == "unsigned int") "$raw.toUInt()" else "$raw.toInt()"
        isCom(t) -> "lent($raw) { ${wrapperName(t)}(it) }"
        else -> null
    }

    private fun wrapperName(t: Ty): String {
        if (t is Inst) return named["$here|${typeKey(t)}"] ?: "Inspectable"
        val d = defOf(t) ?: return "Inspectable"
        val n = named[d.key] ?: return "Inspectable"
        use(d.namespace)
        return n
    }

    private fun whyNot(t: Ty): String = when (t) {
        is Arr -> "passes an array"
        is Ptr -> "has an out parameter"
        else -> "a parameter of no shape"
    }

    private fun abiCall(def: Def, slot: Int, m: Method, sig: MethodSig, self: String): String? {
        val entry = "${def.name}.${m.name}"
        val lines = StringBuilder()
        val cParams = ArrayList<String>()
        val args = ArrayList<String>()
        for ((k, t) in sig.params.withIndex()) {
            val n = if (m.name.startsWith("put_")) "arg0" else param(m.params[k])
            val struct = winrtStructOf(t)
            when {
                t is Prim && t.code == 0xe -> {
                    lines.append("val h$k = hstringOf($n)\n")
                    cParams.add("void*")
                    args.add("h$k")
                }
                isDelegate(t) -> {
                    val make = delegateExpr(t, n) ?: return null.also { skip(METHOD, def.namespace, entry, "a handler of no shape") }
                    lines.append("val d$k = $make\ndefer { releaseRef(d$k) }\n")
                    cParams.add("void*")
                    args.add("d$k")
                }
                struct != null -> {
                    lines.append("val s$k = allocArray<LongVar>(${words(struct)})\n$n.write(s$k)\n")
                    cParams.add("long long")
                    args.add("byValue(s$k, ${placed(struct).size}L)")
                }
                t is Inst || t is Ref && defOf(t)?.kind == Kind.INTERFACE -> {
                    val guid = iid(t)
                    cParams.add("void*")
                    if (guid == null) {
                        args.add("$n?.ptr")
                    } else {
                        lines.append("val q$k = $n?.let { query(it.ptr, ${guidExpr(guid)}) }\n")
                        args.add("q$k")
                    }
                }
                else -> {
                    val (c, arg) = abiIn(t, n) ?: return null.also { skip(METHOD, def.namespace, entry, whyNot(t)) }
                    cParams.add(c)
                    args.add(arg)
                }
            }
        }
        val returns = sig.result.takeUnless { isVoid(it) }
        if (returns != null) {
            val (decl, arg) = outSlot(returns) ?: return null.also { skip(METHOD, def.namespace, entry, "a result of no shape") }
            lines.append(decl).append('\n')
            cParams.add("void*")
            args.add(arg)
        }
        for (t in sig.params + sig.result) if (t is Inst) {
            generic(t)
            touch(t)
        }
        val thunk = vtableThunk(def, slot, "int", cParams)
        lines.append("checkHresult($thunk(${(listOf(self) + args).joinToString(", ")}))")
        return lines.toString()
    }

    private fun generic(t: Inst) {
        val guid = iid(t) ?: return
        val name = "IID_" + simple(t)
        if (claim("v", name)) out().append("val $name: CValue<GUID> get() = ${guidExpr(guid)}\n\n")
    }

    private fun simple(t: Ty): String = when (t) {
        is Inst -> simple(t.generic) + "_" + t.args.joinToString("_") { simple(it) }
        is Ref -> t.name.substringAfterLast('.').substringBefore('`')
        is Prim -> PRIM_NAME[t.code] ?: "Object"
        else -> "Object"
    }

    private fun abiIn(t: Ty, n: String): Pair<String, String>? = when {
        t is Prim && t.code == 2 -> "unsigned char" to "(if ($n) 1 else 0).toUByte()"
        t is Prim && t.code == 3 -> "unsigned short" to "$n.code.toUShort()"
        t is Prim && t.code in 4..0xd -> cOf(t) to n
        t is Ref && t.def?.kind == Kind.ENUM -> cOf(t) to n
        isCom(t) -> "void*" to "$n?.ptr"
        else -> null
    }

    private fun outSlot(t: Ty): Pair<String, String>? {
        val struct = winrtStructOf(t)
        if (struct != null) return "val out = allocArray<LongVar>(${words(struct)})" to "out"
        val v = outVar(t) ?: return null
        return "val out = alloc<$v>()" to "out.ptr"
    }

    private fun outVar(t: Ty): String? = when {
        t is Prim && (t.code == 0xe || t.code == 0x1c) -> "COpaquePointerVar"
        t is Prim && (t.code == 2 || t.code == 5) -> "UByteVar"
        t is Prim && t.code in 3..0xd -> PRIM_VAR[t.code]
        t is Ref && t.def?.kind == Kind.ENUM -> enumVar(t)
        isCom(t) || t is Inst -> "COpaquePointerVar"
        else -> null
    }

    private fun readOut(t: Ty): String = when {
        t is Prim && t.code == 0xe -> "takeHstring(out.value)"
        t is Prim && t.code == 2 -> "out.value.toInt() != 0"
        t is Prim && t.code == 3 -> "out.value.toInt().toChar()"
        winrtStructOf(t) != null -> "${structOf(winrtStructOf(t)!!)}.read(out)"
        isCom(t) || t is Inst -> "out.value?.let { ${wrapperName(t)}(it) }"
        else -> "out.value"
    }

    private fun ktResult(t: Ty): String = when {
        t is Prim && t.code == 0xe -> "String"
        t is Prim && t.code == 2 -> "Boolean"
        t is Prim && t.code == 3 -> "Char"
        t is Ref && t.def?.kind == Kind.ENUM -> enumKt(t)
        winrtStructOf(t) != null -> structOf(winrtStructOf(t)!!)!!
        isCom(t) || t is Inst || t is Ref -> wrapperName(t) + "?"
        else -> ktOfC(cOf(t))
    }

    private fun ktParam(t: Ty): String = when {
        isDelegate(t) -> lambdaType(t)
        t is Inst || defOf(t)?.kind == Kind.INTERFACE -> "Inspectable?"
        else -> ktResult(t)
    }

    companion object {
        const val IMPL = "Impl"

        const val RUNTIME = "windows.runtime"

        const val WIN32 = "Windows.Win32."

        const val FOUNDATION = "Windows.Win32.Foundation"

        const val COLLECTIONS = "Windows.Foundation.Collections"

        const val VECTOR = "ComVector"

        const val ITERATOR = "ComIterator"

        const val ITERABLE = "ComIterable"

        val OPERATORS = mapOf("GetAt" to "get", "SetAt" to "set", "HasKey" to "contains")

        val GUID_BITS = intArrayOf(32, 16, 16, 8, 8, 8, 8, 8, 8, 8, 8)

        val KOTLIN_NATIVE = setOf("DECIMAL", "FILETIME", "FLOAT128", "LUID", "POINT", "POINTL", "POINTS", "PROPERTYKEY", "RECT", "RECTL", "SIZE", "SYSTEMTIME")

        const val GENERATED = "generated"

        const val KN = "K/N's platform.windows declares it"

        const val TWICE = "the namespace declares the name twice"

        const val DEEPEST = 6

        const val TYPE = "type"

        const val METHOD = "method"

        const val FUNCTION = "function"

        const val CONSTANT = "constant"

        const val ENUM_VALUE = "enum value"

        val KEYWORDS = setOf("as", "break", "class", "continue", "do", "else", "false", "for", "fun", "if", "in", "interface", "is", "null", "object", "package", "return", "super", "this", "throw", "true", "try", "typealias", "typeof", "val", "var", "when", "while")

        private val RESERVED = setOf("ptr", "out", "procs", "address", "byValue", "proc", "self", "method", "memScoped", "it", "op", "operation", "value", "memory", "handler")

        private val PRIM_C = mapOf(1 to "void", 2 to "unsigned char", 5 to "unsigned char", 3 to "unsigned short", 7 to "unsigned short", 4 to "signed char", 6 to "short", 8 to "int", 9 to "unsigned int", 0xa to "long long", 0x18 to "long long", 0xb to "unsigned long long", 0x19 to "unsigned long long", 0xc to "float", 0xd to "double")

        private val C_KT = mapOf("void*" to "CPointer<*>?", "unsigned char" to "UByte", "unsigned short" to "UShort", "signed char" to "Byte", "short" to "Short", "int" to "Int", "unsigned int" to "UInt", "long long" to "Long", "unsigned long long" to "ULong", "float" to "Float", "double" to "Double", "void" to "Unit")

        private val PRIM_SIZE = mapOf(2 to 1, 3 to 2, 4 to 1, 5 to 1, 6 to 2, 7 to 2, 8 to 4, 9 to 4, 0xa to 8, 0xb to 8, 0xc to 4, 0xd to 8, 0x18 to 8, 0x19 to 8)

        private val PRIM_SIG = mapOf(2 to "b1", 3 to "c2", 4 to "i1", 5 to "u1", 6 to "i2", 7 to "u2", 8 to "i4", 9 to "u4", 0xa to "i8", 0xb to "u8", 0xc to "f4", 0xd to "f8", 0xe to "string", 0x1c to "cinterface(IInspectable)")

        private val PRIM_VAR = mapOf(2 to "UByteVar", 3 to "UShortVar", 4 to "ByteVar", 5 to "UByteVar", 6 to "ShortVar", 7 to "UShortVar", 8 to "IntVar", 9 to "UIntVar", 0xa to "LongVar", 0xb to "ULongVar", 0xc to "FloatVar", 0xd to "DoubleVar", 0x18 to "LongVar", 0x19 to "ULongVar")

        private val PRIM_KT = mapOf(2 to "UByte", 3 to "UShort", 4 to "Byte", 5 to "UByte", 6 to "Short", 7 to "UShort", 8 to "Int", 9 to "UInt", 0xa to "Long", 0xb to "ULong", 0xc to "Float", 0xd to "Double", 0x18 to "Long", 0x19 to "ULong")

        private val PRIM_NAME = mapOf(2 to "Boolean", 3 to "Char", 4 to "Int8", 5 to "UInt8", 6 to "Int16", 7 to "UInt16", 8 to "Int32", 9 to "UInt32", 0xa to "Int64", 0xb to "UInt64", 0xc to "Single", 0xd to "Double", 0xe to "String")

        private val RAW = mapOf(4 to ".toByte()", 5 to ".toUByte()", 6 to ".toShort()", 7 to ".toUShort()", 8 to ".toInt()", 9 to ".toUInt()", 0xa to "", 0xb to ".toULong()")

        private val SCALARS = setOf("void", "void*", "unsigned char", "unsigned short", "signed char", "short", "int", "unsigned int", "long long", "unsigned long long", "float", "double")

        private val ABI_RESULTS = mapOf("unsigned int" to ".toUInt()", "unsigned char" to ".toUByte()", "signed char" to ".toByte()", "short" to ".toShort()", "unsigned short" to ".toUShort()", "unsigned long long" to ".toULong()", "void*" to ".toCPointer<COpaque>()")
    }
}

private fun <K, V> MutableMap<K, V>.keep(key: K, value: V) {
    if (key !in this) this[key] = value
}
