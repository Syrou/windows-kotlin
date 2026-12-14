@file:OptIn(ExperimentalForeignApi::class)

package windows.bindgen

import kotlinx.cinterop.ExperimentalForeignApi
import platform.posix.fputs
import platform.posix.stderr
import windows.metadata.Metadata
import kotlin.system.exitProcess

private const val USAGE = """bindgen --out DIR [--package ROOT] WINMD...
    writes the bindings into DIR: one Kotlin module per group of namespaces that reach each other, modules.txt and census.tsv
bindgen --site DIR --group GROUP --version VERSION --examples DIR [--package ROOT] WINMD...
    writes the documentation site into DIR
bindgen --example-modules DIR [--package ROOT] WINMD...
    prints each example in DIR with the modules its imports name, its own namespace's first
A WINMD is a .winmd file or a folder of them, read in the order given. The DIR of --out and --site must be new or empty.
ROOT is the package every namespace goes under, windows when absent: Windows.Win32.UI.Accessibility
becomes ROOT.win32.ui.accessibility and its module ROOT-win32-ui-accessibility, with dots as dashes."""

private val PACKAGE_PART = Regex("[A-Za-z_][A-Za-z0-9_]*")

fun main(args: Array<String>) {
    val options = HashMap<String, String>()
    val inputs = ArrayList<String>()
    var i = 0
    while (i < args.size) {
        val arg = args[i++]
        if (arg.startsWith("--")) {
            options[arg.removePrefix("--")] = args.getOrNull(i++)?.let { path(it) } ?: quit(USAGE)
        } else {
            inputs.add(path(arg))
        }
    }
    val out = options["out"]
    val site = options["site"]
    val listed = options["example-modules"]
    if (inputs.isEmpty() || listOfNotNull(out, site, listed).size != 1) quit(USAGE)
    val root = options["package"] ?: "windows"
    if (!root.split('.').all { PACKAGE_PART.matches(it) }) quit("bindgen: --package $root is not a package name such as windows or com.example.windows")
    val dir = out ?: site
    if (dir != null && !list(dir).isNullOrEmpty()) quit("bindgen: $dir is not empty, name a new or empty folder")
    val winmds = inputs.flatMap { input -> list(input)?.filter { it.endsWith(".winmd") }?.map { "$input/$it" } ?: listOf(input) }
    try {
        val meta = Metadata(winmds.map { readBytes(it) })
        val report = when {
            out != null -> writeBindings(meta, out, root)
            listed != null -> exampleModules(meta, listed, root)
            else -> writeSite(meta, site!!, root, options)
        }
        println(report)
    } catch (e: RuntimeException) {
        quit("bindgen: ${e.message ?: e}")
    }
}

private fun writeSite(meta: Metadata, dir: String, root: String, options: Map<String, String>): String {
    val group = options["group"] ?: quit(USAGE)
    val version = options["version"] ?: quit(USAGE)
    val examples = options["examples"] ?: quit(USAGE)
    val gen = Generator(meta, root)
    val home = homes(meta, root)
    return Site(gen, home, Examples(gen, home).read(examples), group, aggregateName(root), version).write(dir)
}

private fun exampleModules(meta: Metadata, dir: String, root: String): String {
    val examples = Examples(Generator(meta, root), homes(meta, root)).read(dir)
    return examples.joinToString("\n") { it.namespace + "\t" + it.modules.joinToString(",") }
}

private fun homes(meta: Metadata, root: String): Map<String, String> {
    val home = HashMap<String, String>()
    for (m in modules(meta, root)) for (ns in m.namespaces) home[ns] = m.name
    return home
}

private fun path(arg: String) = arg.replace('\\', '/').trimEnd('/')

private fun quit(message: String): Nothing {
    fputs(message + "\n", stderr)
    exitProcess(1)
}
