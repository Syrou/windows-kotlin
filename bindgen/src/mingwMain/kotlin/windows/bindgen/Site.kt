package windows.bindgen

class Site(private val gen: Generator, private val home: Map<String, String>, private val examples: List<Example>, private val group: String, private val whole: String, private val version: String) {
    private class Decl(val kind: String, val name: String, val signature: String) {
        val overloads = ArrayList<String>()
        val members = ArrayList<String>()
        val statics = ArrayList<String>()
    }

    fun write(dir: String): String {
        val shown = examples.associateBy { it.namespace }
        val listed = ArrayList<String>()
        val names = ArrayList<String>()
        for (ns in gen.namespaces()) {
            val text = gen.namespace(ns) ?: continue
            val module = home[ns] ?: continue
            val decls = declarations(text)
            writeText("$dir/api/$ns.html", page(ns, module, decls, gen.links(ns), shown[ns]))
            listed.add(ns)
            names.add(decls.joinToString(" ") { id(it.name) })
        }
        val index = StringBuilder("const VERSION = ${quoted(version)};\nconst NAMESPACES = [")
        listed.joinTo(index, ",") { quoted(it) }
        index.append("];\nconst ARTIFACTS = [")
        listed.joinTo(index, ",") { quoted(artifact(home.getValue(it))) }
        index.append("];\nconst NAMES = [")
        names.joinTo(index, ",\n") { quoted(it) }
        index.append("];\n")
        writeText("$dir/names.js", index.toString())
        writeText("$dir/index.html", indexPage(listed))
        writeText("$dir/search.js", SEARCH)
        writeText("$dir/style.css", STYLE)
        writeText("$dir/.nojekyll", "")
        return "bindgen: ${listed.size} namespace pages and ${examples.size} examples in $dir, the search index over ${names.sumOf { n -> n.count { it == ' ' } + 1 }} names"
    }

    private fun declarations(text: String): List<Decl> {
        val out = LinkedHashMap<String, Decl>()
        var owner: Decl? = null
        var companion = false
        for (line in text.lines()) {
            val t = line.trimStart()
            val indent = line.length - t.length
            if (t.isEmpty()) continue
            if (indent == 0) {
                owner = null
                companion = false
                val kind = TOP.firstOrNull { t.startsWith(it.first) }?.second
                if (kind != null) {
                    val name = nameOf(t)
                    val decl = out.getOrPut(name) { Decl(kind, name, signature(t)) }
                    if (decl.signature != signature(t)) decl.overloads.add(signature(t))
                    if (kind == TYPE && t.endsWith("{")) owner = decl
                }
            } else if (indent == 4 && owner != null) {
                if (t == "companion object {") companion = true
                if (t == "}") companion = false
                if (MEMBER.any { t.startsWith(it) }) owner.members.add(signature(t))
            } else if (indent == 8 && owner != null && companion && MEMBER.any { t.startsWith(it) }) {
                owner.statics.add(signature(t))
            }
        }
        return out.values.toList()
    }

    private fun signature(t: String): String {
        if (t.startsWith("const val ") || t.startsWith("typealias ")) return t
        val cut = CUTS.map { t.indexOf(it) }.filter { it >= 0 }.minOrNull() ?: t.length
        return t.substring(0, cut).removeSuffix("{").trimEnd()
    }

    private fun nameOf(t: String): String {
        val rest = (TOP.map { it.first } + MEMBER).firstOrNull { t.startsWith(it) }?.let { t.removePrefix(it) } ?: t
        return rest.takeWhile { it.isLetterOrDigit() || it == '_' || it == '`' }
    }

    private fun id(name: String) = name.trim('`')

    private fun artifact(module: String) = "$group:$module"

    private fun gradle(module: String) = "implementation(\"${artifact(module)}:$version\")"

    private fun page(ns: String, module: String, decls: List<Decl>, links: Map<String, String>, example: Example?): String {
        val sb = StringBuilder()
        head(sb, ns, "../")
        sb.append("<h1>").append(ns).append("</h1>\n<p>Add to the mingwX64 source set's dependencies:</p>\n<pre><code>")
        (example?.modules ?: listOf(module)).joinTo(sb, "\n") { html(gradle(it)) }
        sb.append("</code></pre>\n")
        sb.append("<pre><code>import ").append(gen.packageOf(ns)).append(".*</code></pre>\n")
        if (!ns.startsWith(Generator.WIN32)) sb.append("<p><a href=\"https://learn.microsoft.com/uwp/api/").append(ns.lowercase()).append("\">Microsoft's documentation of ").append(ns).append("</a></p>\n")
        example?.let { sb.append("<h2>Example</h2>\n<pre><code>").append(html(it.text)).append("</code></pre>\n") }
        for ((kind, title) in SECTIONS) {
            val of = decls.filter { it.kind == kind }
            if (of.isEmpty()) continue
            sb.append("<h2>").append(title).append("</h2>\n")
            for (d in of) declaration(sb, d, links[id(d.name)])
        }
        return sb.append("</main>\n</body>\n</html>\n").toString()
    }

    private fun declaration(sb: StringBuilder, d: Decl, link: String?) {
        sb.append("<div class=\"d\" id=\"").append(html(id(d.name))).append("\"><code>")
        (listOf(d.signature) + d.overloads).joinTo(sb, "<br>") { html(it) }
        sb.append("</code>")
        if (link != null) sb.append(" <a href=\"").append(html(link)).append("\">Microsoft</a>")
        if (d.members.isNotEmpty() || d.statics.isNotEmpty()) {
            sb.append("<ul>")
            for (m in d.members) sb.append("<li><code>").append(html(m)).append("</code></li>")
            for (m in d.statics) sb.append("<li><code>").append(d.name).append(".").append(html(m.substringAfter(' '))).append("</code></li>")
            sb.append("</ul>")
        }
        sb.append("</div>\n")
    }

    private fun indexPage(listed: List<String>): String {
        val sb = StringBuilder()
        head(sb, "Kotlin for Windows", "")
        sb.append("<h1>Kotlin for Windows</h1>\n<p>Windows' Win32 and WinRT API for Kotlin/Native, one Maven artifact per namespace, all of them in ")
        sb.append("<code>").append(html(gradle(whole))).append("</code>.</p>\n")
        sb.append("<p><label for=\"q\">Which artifact do I add for</label> <input id=\"q\" type=\"search\" autocomplete=\"off\" placeholder=\"MessageBoxW, JsonObject, Direct3D11\"></p>\n")
        sb.append("<p id=\"count\"></p>\n<ol id=\"results\"></ol>\n<h2>Namespaces</h2>\n<ul class=\"ns\">\n")
        for (ns in listed) sb.append("<li><a href=\"api/").append(ns).append(".html\">").append(ns).append("</a> <code>").append(html(artifact(home.getValue(ns)))).append("</code></li>\n")
        sb.append("</ul>\n<script src=\"names.js\"></script>\n<script src=\"search.js\"></script>\n</main>\n</body>\n</html>\n")
        return sb.toString()
    }

    private fun head(sb: StringBuilder, title: String, up: String) {
        sb.append("<!doctype html>\n<html lang=\"en\">\n<head>\n<meta charset=\"utf-8\">\n<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n")
        sb.append("<title>").append(html(title)).append("</title>\n<link rel=\"stylesheet\" href=\"").append(up).append("style.css\">\n</head>\n<body>\n")
        sb.append("<header><a href=\"").append(up).append("index.html\">Kotlin for Windows</a> ").append(html(version)).append("</header>\n<main>\n")
    }

    private fun html(s: String) = s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\"", "&quot;")

    private fun quoted(s: String): String {
        val sb = StringBuilder("\"")
        for (c in s) when {
            c == '"' || c == '\\' -> sb.append('\\').append(c)
            c < ' ' || c == '<' -> sb.append("\\u").append(c.code.toString(16).padStart(4, '0'))
            else -> sb.append(c)
        }
        return sb.append('"').toString()
    }

    private companion object {
        const val TYPE = "type"
        const val FUNCTION = "function"
        const val CONSTANT = "constant"

        val TOP = listOf("const val " to CONSTANT, "val " to CONSTANT, "fun " to FUNCTION, "typealias " to TYPE, "open class " to TYPE, "data class " to TYPE, "class " to TYPE, "object " to TYPE, "interface " to TYPE)

        val MEMBER = listOf("fun ", "val ", "var ", "const val ", "operator fun ", "override fun ", "override val ", "override operator fun ", "constructor(", "class ")

        val CUTS = listOf(" get() = ", " = ", " : this(", " by lazy")

        val SECTIONS = listOf(TYPE to "Types", FUNCTION to "Functions", CONSTANT to "Constants")

        val STYLE = """
            body { margin: 0; font: 15px/1.5 system-ui, sans-serif; color: #1b1b1b; background: #fdfdfd; }
            header { padding: 10px 24px; background: #20304a; color: #e8eef8; }
            header a { color: #fff; font-weight: 600; text-decoration: none; margin-right: 8px; }
            main { max-width: 1100px; margin: 0 auto; padding: 8px 24px 48px; }
            code, pre { font: 13px/1.45 ui-monospace, Consolas, monospace; }
            pre { background: #f1f3f6; padding: 12px; overflow-x: auto; border-radius: 4px; }
            .d { padding: 6px 0; border-bottom: 1px solid #eceef2; overflow-wrap: anywhere; }
            .d ul { margin: 4px 0 0; padding-left: 20px; color: #333; }
            .d a, #results a { margin-left: 6px; font-size: 13px; }
            .ns { columns: 2 420px; padding-left: 18px; }
            .ns code { color: #555; font-size: 12px; }
            #q { font-size: 16px; padding: 6px 8px; width: min(100%, 420px); }
            #results li { margin: 3px 0; }
            :target { background: #fff6d6; }
        """.trimIndent() + "\n"

        val SEARCH = """
            const field = document.getElementById("q");
            const list = document.getElementById("results");
            const count = document.getElementById("count");
            let split = null;
            function add(name, i, anchor) {
              const li = document.createElement("li");
              const a = document.createElement("a");
              a.href = "api/" + NAMESPACES[i] + ".html" + anchor;
              a.textContent = name;
              const where = document.createElement("span");
              where.textContent = " in " + NAMESPACES[i] + ": ";
              const line = document.createElement("code");
              line.textContent = "implementation(\"" + ARTIFACTS[i] + ":" + VERSION + "\")";
              li.append(a, where, line);
              list.append(li);
            }
            function search() {
              const q = field.value.trim().toLowerCase();
              list.textContent = "";
              count.textContent = "";
              if (q.length < 2) return;
              if (split === null) split = NAMES.map(n => n.split(" "));
              const exact = [], start = [], inside = [];
              for (let i = 0; i < split.length; i++) {
                if (NAMESPACES[i].toLowerCase().includes(q)) inside.push([NAMESPACES[i], i, ""]);
                for (const name of split[i]) {
                  const n = name.toLowerCase();
                  if (n === q) exact.push([name, i, "#" + name]);
                  else if (n.startsWith(q)) start.push([name, i, "#" + name]);
                  else if (n.includes(q)) inside.push([name, i, "#" + name]);
                }
              }
              const hits = exact.concat(start, inside);
              count.textContent = hits.length + (hits.length === 1 ? " match" : " matches") + (hits.length > 200 ? ", the first 200 shown" : "");
              for (const [name, i, anchor] of hits.slice(0, 200)) add(name, i, anchor);
            }
            field.addEventListener("input", search);
            const asked = new URLSearchParams(location.search).get("q");
            if (asked) {
              field.value = asked;
              search();
            }
        """.trimIndent() + "\n"
    }
}
