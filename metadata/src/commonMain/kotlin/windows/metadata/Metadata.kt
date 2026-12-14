package windows.metadata

sealed class Ty

class Prim(val code: Int) : Ty()

class Ptr(val to: Ty) : Ty()

class Ref(val name: String, val def: Def?) : Ty()

class Inst(val generic: Ref, val args: List<Ty>) : Ty()

class Var(val index: Int) : Ty()

class Fixed(val of: Ty, val size: Int) : Ty()

class Arr(val of: Ty) : Ty()

class Attribute(val name: String, val args: List<Any?>)

class MethodSig(val result: Ty, val params: List<Ty>)

class Field(val name: String, val type: Ty, val flags: Int, val row: Int)

class Method(val name: String, val sig: MethodSig, val params: List<String>, val flags: Int, val row: Int)

enum class Kind { INTERFACE, ENUM, STRUCT, TYPEDEF, DELEGATE, CLASS }

class Def(val meta: Metadata, val md: Winmd, val row: Int, val namespace: String, val name: String, val outer: Def?) {
    val key: String = if (outer != null) outer.key + "/" + name else "$namespace.$name"
    val flags = md.column(MdTables.TYPE_DEF, row, 0)
    val attributes: List<Attribute> by lazy { meta.attributes(md, MdTables.TYPE_DEF, row) }
    val winrt get() = flags and 0x4000 != 0
    val explicit get() = flags and 0x18 == 0x10

    val base: String by lazy {
        val (table, index) = md.coded(MdTables.TYPE_DEF, row, 3)
        if (index == 0) "" else meta.typeName(md, table, index)
    }

    val kind: Kind by lazy {
        when {
            flags and 0x20 != 0 -> Kind.INTERFACE
            base == "System.Enum" -> Kind.ENUM
            base == "System.ValueType" -> if (attribute("NativeTypedefAttribute") != null) Kind.TYPEDEF else Kind.STRUCT
            base == "System.MulticastDelegate" -> Kind.DELEGATE
            else -> Kind.CLASS
        }
    }

    val fields: List<Field> by lazy {
        md.range(MdTables.TYPE_DEF, row, 4, MdTables.FIELD).map { f ->
            val sig = md.blob(MdTables.FIELD, f, 2)
            sig.byte()
            Field(md.string(MdTables.FIELD, f, 1), meta.type(md, sig), md.column(MdTables.FIELD, f, 0), f)
        }
    }

    val methods: List<Method> by lazy {
        md.range(MdTables.TYPE_DEF, row, 5, MdTables.METHOD_DEF).map { m ->
            val names = md.range(MdTables.METHOD_DEF, m, 5, MdTables.PARAM).map { p -> md.column(MdTables.PARAM, p, 1) to md.string(MdTables.PARAM, p, 2) }
            val sig = meta.methodSig(md, md.blob(MdTables.METHOD_DEF, m, 4))
            val params = List(sig.params.size) { i -> names.firstOrNull { it.first == i + 1 }?.second ?: "p$i" }
            Method(md.string(MdTables.METHOD_DEF, m, 3), sig, params, md.column(MdTables.METHOD_DEF, m, 2), m)
        }
    }

    val interfaces: List<Pair<Ty, Boolean>> by lazy {
        meta.rows(md, MdTables.INTERFACE_IMPL, 0, row).map { i ->
            val (table, index) = md.coded(MdTables.INTERFACE_IMPL, i, 1)
            val default = meta.attributes(md, MdTables.INTERFACE_IMPL, i).any { it.name == "DefaultAttribute" }
            meta.typeOf(md, table, index) to default
        }
    }

    val packing: Int by lazy { meta.rows(md, MdTables.CLASS_LAYOUT, 2, row).firstOrNull()?.let { md.column(MdTables.CLASS_LAYOUT, it, 0) } ?: 0 }

    val guid: Guid? by lazy { attribute("GuidAttribute")?.let { Guid.of(it.args) } }

    val nested: List<Def> by lazy { meta.nestedIn(this) }

    fun attribute(name: String): Attribute? = attributes.firstOrNull { it.name == name }

    fun underlying(): Ty = fields.first { it.flags and 0x10 == 0 }.type
}

class Guid(val data1: Long, val data2: Int, val data3: Int, val data4: ByteArray) {
    override fun toString(): String {
        val h = data4.joinToString("") { (it.toInt() and 0xff).toString(16).padStart(2, '0') }
        return data1.toString(16).padStart(8, '0') + "-" + data2.toString(16).padStart(4, '0') + "-" + data3.toString(16).padStart(4, '0') + "-" + h.substring(0, 4) + "-" + h.substring(4)
    }

    fun bytes(): ByteArray {
        val out = ByteArray(16)
        for (i in 0 until 4) out[i] = (data1 ushr (24 - 8 * i)).toByte()
        out[4] = (data2 ushr 8).toByte()
        out[5] = data2.toByte()
        out[6] = (data3 ushr 8).toByte()
        out[7] = data3.toByte()
        data4.copyInto(out, 8)
        return out
    }

    companion object {
        fun of(args: List<Any?>): Guid? {
            if (args.size != 11) return null
            val n = args.map { (it as Number).toLong() }
            return Guid(n[0] and 0xffffffffL, (n[1] and 0xffff).toInt(), (n[2] and 0xffff).toInt(), ByteArray(8) { n[3 + it].toByte() })
        }

        fun ofBytes(b: ByteArray): Guid {
            fun at(i: Int) = b[i].toLong() and 0xff
            return Guid((at(0) shl 24) or (at(1) shl 16) or (at(2) shl 8) or at(3), ((at(4) shl 8) or at(5)).toInt(), ((at(6) shl 8) or at(7)).toInt(), b.copyOfRange(8, 16))
        }

        private val winrtNamespace = byteArrayOf(0x11, 0xf4.toByte(), 0x7a, 0xd5.toByte(), 0x7b, 0x73, 0x42, 0xc0.toByte(), 0xab.toByte(), 0xae.toByte(), 0x87.toByte(), 0x8b.toByte(), 0x1e, 0x16, 0xad.toByte(), 0xee.toByte())

        fun pinterface(signature: String): Guid {
            val hash = Sha1.digest(winrtNamespace + signature.encodeToByteArray())
            hash[6] = ((hash[6].toInt() and 0x0f) or 0x50).toByte()
            hash[8] = ((hash[8].toInt() and 0x3f) or 0x80).toByte()
            return ofBytes(hash.copyOfRange(0, 16))
        }
    }
}

object Sha1 {
    fun digest(data: ByteArray): ByteArray {
        val length = data.size.toLong() * 8
        val padded = ByteArray(((data.size + 8) / 64 + 1) * 64)
        data.copyInto(padded)
        padded[data.size] = 0x80.toByte()
        for (i in 0 until 8) padded[padded.size - 1 - i] = (length ushr (8 * i)).toByte()
        val h = intArrayOf(0x67452301, 0xEFCDAB89.toInt(), 0x98BADCFE.toInt(), 0x10325476, 0xC3D2E1F0.toInt())
        val w = IntArray(80)
        for (block in padded.indices step 64) {
            for (i in 0 until 16) w[i] = (0 until 4).fold(0) { v, k -> (v shl 8) or (padded[block + i * 4 + k].toInt() and 0xff) }
            for (i in 16 until 80) w[i] = (w[i - 3] xor w[i - 8] xor w[i - 14] xor w[i - 16]).rotateLeft(1)
            var a = h[0]
            var b = h[1]
            var c = h[2]
            var d = h[3]
            var e = h[4]
            for (i in 0 until 80) {
                val f = when {
                    i < 20 -> (b and c) or (b.inv() and d)
                    i < 40 -> b xor c xor d
                    i < 60 -> (b and c) or (b and d) or (c and d)
                    else -> b xor c xor d
                }
                val k = when {
                    i < 20 -> 0x5A827999
                    i < 40 -> 0x6ED9EBA1
                    i < 60 -> 0x8F1BBCDC.toInt()
                    else -> 0xCA62C1D6.toInt()
                }
                val t = a.rotateLeft(5) + f + e + k + w[i]
                e = d
                d = c
                c = b.rotateLeft(30)
                b = a
                a = t
            }
            h[0] += a
            h[1] += b
            h[2] += c
            h[3] += d
            h[4] += e
        }
        return ByteArray(20) { (h[it / 4] ushr (24 - 8 * (it % 4))).toByte() }
    }
}

class Metadata(winmds: List<ByteArray>) {
    val mds = winmds.map { Winmd(it) }
    val types = HashMap<String, Def>()
    private val defs = HashMap<Winmd, Array<Def?>>()

    init {
        for (md in mds) {
            val all = arrayOfNulls<Def>(md.count(MdTables.TYPE_DEF) + 1)
            defs[md] = all
            val enclosing = HashMap<Int, Int>()
            for (n in 1..md.count(MdTables.NESTED_CLASS)) enclosing[md.column(MdTables.NESTED_CLASS, n, 0)] = md.column(MdTables.NESTED_CLASS, n, 1)
            fun def(row: Int): Def = all[row] ?: Def(this, md, row, md.string(MdTables.TYPE_DEF, row, 2), md.string(MdTables.TYPE_DEF, row, 1), enclosing[row]?.let { def(it) }).also { all[row] = it }
            for (row in 2..md.count(MdTables.TYPE_DEF)) {
                val d = def(row)
                val old = types[d.key]
                if (old == null || x64(d)) types[d.key] = d
            }
        }
    }

    private fun x64(d: Def): Boolean = x64(d.attributes)

    fun x64(attributes: List<Attribute>): Boolean {
        val arch = attributes.firstOrNull { it.name == "SupportedArchitectureAttribute" } ?: return true
        return ((arch.args.firstOrNull() as? Number)?.toInt() ?: 2) and 2 != 0
    }

    fun fieldOffset(md: Winmd, field: Int): Long = rows(md, MdTables.FIELD_LAYOUT, 1, field).firstOrNull()?.let { md.column(MdTables.FIELD_LAYOUT, it, 0).toLong() } ?: 0L

    fun nestedIn(outer: Def): List<Def> = defs.getValue(outer.md).filterNotNull().filter { it.outer === outer }

    fun def(md: Winmd, row: Int): Def = defs.getValue(md)[row]!!

    fun typeName(md: Winmd, table: Int, index: Int): String = when (table) {
        MdTables.TYPE_DEF -> def(md, index).key
        MdTables.TYPE_REF -> {
            val (scope, outer) = md.coded(MdTables.TYPE_REF, index, 0)
            val name = md.string(MdTables.TYPE_REF, index, 1)
            if (scope == MdTables.TYPE_REF) typeName(md, MdTables.TYPE_REF, outer) + "/" + name else md.string(MdTables.TYPE_REF, index, 2) + "." + name
        }
        else -> "?"
    }

    fun typeOf(md: Winmd, table: Int, index: Int): Ty {
        if (table == MdTables.TYPE_SPEC) return type(md, md.blob(MdTables.TYPE_SPEC, index, 0))
        if (table == MdTables.TYPE_DEF) return def(md, index).let { Ref(it.key, it) }
        val name = typeName(md, table, index)
        return Ref(name, types[name])
    }

    fun type(md: Winmd, b: Blob): Ty = when (val e = b.byte()) {
        0x0f, 0x10 -> Ptr(type(md, b))
        0x11, 0x12 -> b.typeDefOrRef().let { (t, i) -> typeOf(md, t, i) }
        0x13, 0x1e -> Var(b.compressed())
        0x15 -> {
            b.byte()
            val (t, i) = b.typeDefOrRef()
            val generic = typeOf(md, t, i) as Ref
            Inst(generic, List(b.compressed()) { type(md, b) })
        }
        0x14 -> {
            val of = type(md, b)
            b.compressed()
            val sizes = List(b.compressed()) { b.compressed() }
            repeat(b.compressed()) { b.compressed() }
            Fixed(of, sizes.firstOrNull() ?: 1)
        }
        0x1d -> Arr(type(md, b))
        0x1f, 0x20 -> {
            b.compressed()
            type(md, b)
        }
        0x1b -> {
            methodSig(md, b)
            Prim(0x18)
        }
        else -> Prim(e)
    }

    fun methodSig(md: Winmd, b: Blob): MethodSig {
        val conv = b.byte()
        if (conv and 0x10 != 0) b.compressed()
        val count = b.compressed()
        val result = type(md, b)
        return MethodSig(result, List(count) { type(md, b) })
    }

    fun rows(md: Winmd, table: Int, col: Int, target: Int): List<Int> {
        var lo = 1
        var hi = md.count(table)
        while (lo <= hi) {
            val mid = (lo + hi) ushr 1
            if (md.column(table, mid, col) < target) lo = mid + 1 else hi = mid - 1
        }
        val out = ArrayList<Int>()
        var r = lo
        while (r <= md.count(table) && md.column(table, r, col) == target) out.add(r++)
        return out
    }

    fun attributes(md: Winmd, table: Int, row: Int): List<Attribute> {
        val tag = MdTables.coded[2].indexOf(table)
        return rows(md, MdTables.CUSTOM_ATTRIBUTE, 0, (row shl 5) or tag).mapNotNull { a -> attribute(md, a) }
    }

    private fun attribute(md: Winmd, a: Int): Attribute? {
        val (table, index) = md.coded(MdTables.CUSTOM_ATTRIBUTE, a, 1)
        if (table != MdTables.MEMBER_REF) return null
        val (parent, owner) = md.coded(MdTables.MEMBER_REF, index, 0)
        val name = typeName(md, parent, owner).substringAfterLast('.')
        val sig = methodSig(md, md.blob(MdTables.MEMBER_REF, index, 2))
        val b = md.blob(MdTables.CUSTOM_ATTRIBUTE, a, 2)
        if (!b.more()) return Attribute(name, emptyList())
        b.u16()
        val args = sig.params.map { p ->
            when {
                p is Prim && (p.code == 2 || p.code == 4 || p.code == 5) -> b.byte()
                p is Prim && (p.code == 6 || p.code == 7) -> b.u16()
                p is Prim && (p.code == 8 || p.code == 9) -> b.u32()
                p is Prim && (p.code == 0xa || p.code == 0xb) -> b.u64()
                p is Prim && p.code == 0xe -> b.serString()
                p is Ref && p.name == "System.Type" -> b.serString()
                p is Ref && p.def?.kind == Kind.ENUM -> b.u32()
                else -> return Attribute(name, emptyList())
            }
        }
        return Attribute(name, args)
    }

    fun constant(md: Winmd, field: Int): Any? {
        val c = rows(md, MdTables.CONSTANT, 1, (field shl 2) or 0).firstOrNull() ?: return null
        val type = md.column(MdTables.CONSTANT, c, 0) and 0xff
        val b = md.blob(MdTables.CONSTANT, c, 2)
        return when (type) {
            2, 4, 5 -> b.byte().let { if (type == 4) it.toByte().toLong() else it.toLong() }
            6 -> b.u16().toShort().toLong()
            7 -> b.u16().toLong()
            8 -> b.u32().toLong()
            9 -> b.u32().toLong() and 0xffffffffL
            0xa, 0xb -> b.u64()
            0xc -> Float.fromBits(b.u32())
            0xd -> Double.fromBits(b.u64())
            0xe -> CharArray((b.end - b.at) / 2) { b.u16().toChar() }.concatToString()
            else -> null
        }
    }

    fun dll(md: Winmd, method: Int): String? {
        val m = rows(md, MdTables.IMPL_MAP, 1, (method shl 1) or 1).firstOrNull() ?: return null
        return md.string(MdTables.MODULE_REF, md.column(MdTables.IMPL_MAP, m, 3), 0)
    }
}
