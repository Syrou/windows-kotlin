package windows.bindgen

import windows.metadata.Metadata

const val DESCRIPTION = "Windows' Win32 and WinRT API for Kotlin/Native, generated from Windows' metadata"

class Module(val name: String, val namespaces: List<String>, val dependencies: List<String>)

fun modules(meta: Metadata, root: String): List<Module> {
    val gen = Generator(meta, root)
    val written = gen.namespaces().filter { gen.namespace(it) != null }
    val present = written.toSet()
    val reaches = written.associateWith { ns -> gen.reaches(ns).filter { it in present }.toSet() }
    val groups = cycles(written, reaches)
    val nameOf = HashMap<String, String>()
    for (g in groups) for (ns in g) nameOf[ns] = gen.packageOf(g.first()).replace('.', '-')
    return groups.map { g ->
        val name = nameOf.getValue(g.first())
        Module(name, g, g.flatMap { reaches.getValue(it) }.map { nameOf.getValue(it) }.filter { it != name }.distinct().sorted())
    }
}

fun writeBindings(meta: Metadata, dir: String, root: String): String {
    val modules = modules(meta, root)
    val home = HashMap<String, String>()
    for (m in modules) for (ns in m.namespaces) home[ns] = m.name
    val gen = Generator(meta, root)
    for (ns in gen.namespaces()) {
        val text = gen.namespace(ns) ?: continue
        writeText("$dir/${home.getValue(ns)}/src/mingwMain/kotlin/${gen.pathOf(ns)}", text)
    }
    writeText("$dir/census.tsv", gen.census())
    writeText("$dir/modules.txt", modules.joinToString("") { it.name + "\t" + it.namespaces.joinToString(",") + "\t" + it.dependencies.joinToString(",") + "\n" })
    for (m in modules) writeText("$dir/${m.name}/skb.toml", moduleFile(m))
    writeText("$dir/skb.toml", aggregateFile(aggregateName(root), modules))
    return "bindgen: ${home.size} namespaces in ${modules.size} modules, ${gen.count} declarations, written to $dir"
}

private fun moduleFile(m: Module): String {
    val sb = StringBuilder("[module]\nname = \"${m.name}\"\nkind = \"lib\"\n\n[dependencies]\nwindows-runtime = { path = \"../../runtime\" }\n")
    for (d in m.dependencies) sb.append("$d = { path = \"../$d\" }\n")
    return sb.append("\n[publish]\ndescription = \"$DESCRIPTION: ${m.namespaces.joinToString(", ")}\"\n").toString()
}

fun aggregateName(root: String): String = root.replace('.', '-')

private fun aggregateFile(name: String, modules: List<Module>): String {
    val sb = StringBuilder("[module]\nname = \"$name\"\nkind = \"lib\"\n\n[dependencies]\n")
    for (m in modules) sb.append("${m.name} = { path = \"${m.name}\" }\n")
    return sb.append("\n[publish]\ndescription = \"$DESCRIPTION\"\n").toString()
}

private fun cycles(nodes: List<String>, reaches: Map<String, Set<String>>): List<List<String>> {
    val reach = nodes.associateWith { start ->
        val seen = HashSet<String>()
        val stack = ArrayDeque(listOf(start))
        while (stack.isNotEmpty()) for (e in reaches.getValue(stack.removeLast())) if (seen.add(e)) stack.add(e)
        seen
    }
    val done = HashSet<String>()
    val out = ArrayList<List<String>>()
    for (n in nodes) if (n !in done) {
        val group = nodes.filter { it == n || it in reach.getValue(n) && n in reach.getValue(it) }
        done.addAll(group)
        out.add(group)
    }
    return out
}
