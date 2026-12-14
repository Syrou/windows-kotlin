import windows.data.json.JsonObject

fun main() {
    val json = JsonObject.parse("""{"name": "windows-kotlin", "stars": 5}""")!!
    println(json.getNamedString("name"))
    println(json.getNamedNumber("stars"))
    json.release()
}
