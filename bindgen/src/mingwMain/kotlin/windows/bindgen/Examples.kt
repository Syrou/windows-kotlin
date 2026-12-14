package windows.bindgen

class Example(val namespace: String, val text: String, val modules: List<String>)

class Examples(gen: Generator, private val home: Map<String, String>) {
    private val holder = HashMap<String, String>()
    private val root = gen.packageOf("Windows") + "."

    init {
        holder[Generator.RUNTIME] = Generator.RUNTIME.replace('.', '-')
        for ((ns, module) in home) holder[gen.packageOf(ns)] = module
    }

    fun read(dir: String): List<Example> {
        val names = list(dir) ?: throw IllegalArgumentException("$dir is not a folder of examples")
        return names.map { read(dir, it) }
    }

    private fun read(dir: String, name: String): Example {
        val file = "$dir/$name"
        val ns = name.removeSuffix(".kt")
        val own = home[ns] ?: throw IllegalArgumentException("$file names no namespace, an example is named for its namespace, such as Windows.Data.Json.kt")
        val text = readBytes(file).decodeToString().replace("\r\n", "\n")
        val named = HashSet<String>()
        for (line in text.lines()) {
            if (!line.startsWith("import ")) continue
            val path = line.removePrefix("import ").substringBefore(" as ").trim().removeSuffix(".*")
            val module = holderOf(path)
            if (module != null) named.add(module)
            else if (path.startsWith(root)) throw IllegalArgumentException("$file imports $path, which no module holds")
        }
        return Example(ns, text, listOf(own) + (named - own).sorted())
    }

    private fun holderOf(path: String): String? {
        var at = path
        while (true) {
            holder[at]?.let { return it }
            val dot = at.lastIndexOf('.')
            if (dot < 0) return null
            at = at.substring(0, dot)
        }
    }
}
