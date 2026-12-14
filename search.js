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
