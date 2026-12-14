package windows.metadata

object MdTables {
    const val MODULE = 0
    const val TYPE_REF = 1
    const val TYPE_DEF = 2
    const val FIELD = 4
    const val METHOD_DEF = 6
    const val PARAM = 8
    const val INTERFACE_IMPL = 9
    const val MEMBER_REF = 10
    const val CONSTANT = 11
    const val CUSTOM_ATTRIBUTE = 12
    const val CLASS_LAYOUT = 15
    const val FIELD_LAYOUT = 16
    const val MODULE_REF = 26
    const val TYPE_SPEC = 27
    const val IMPL_MAP = 28
    const val NESTED_CLASS = 41
    const val GENERIC_PARAM = 42

    const val U16 = -2
    const val U32 = -4
    const val STRING = -10
    const val GUID = -11
    const val BLOB = -12
    const val CODED = 100

    val coded = listOf(
        intArrayOf(TYPE_DEF, TYPE_REF, TYPE_SPEC),
        intArrayOf(FIELD, PARAM, 23),
        intArrayOf(METHOD_DEF, FIELD, TYPE_REF, TYPE_DEF, PARAM, INTERFACE_IMPL, MEMBER_REF, MODULE, 14, 23, 20, 17, MODULE_REF, TYPE_SPEC, 32, 35, 38, 39, 40, GENERIC_PARAM, 44, 43),
        intArrayOf(FIELD, PARAM),
        intArrayOf(TYPE_DEF, METHOD_DEF, 32),
        intArrayOf(TYPE_DEF, TYPE_REF, MODULE_REF, METHOD_DEF, TYPE_SPEC),
        intArrayOf(20, 23),
        intArrayOf(METHOD_DEF, MEMBER_REF),
        intArrayOf(FIELD, METHOD_DEF),
        intArrayOf(38, 35, 39),
        intArrayOf(-1, -1, METHOD_DEF, MEMBER_REF, -1),
        intArrayOf(MODULE, MODULE_REF, 35, TYPE_REF),
        intArrayOf(TYPE_DEF, METHOD_DEF),
    )

    const val TYPE_DEF_OR_REF = CODED
    const val HAS_CONSTANT = CODED + 1
    const val HAS_CUSTOM_ATTRIBUTE = CODED + 2
    const val MEMBER_REF_PARENT = CODED + 5
    const val CUSTOM_ATTRIBUTE_TYPE = CODED + 10
    const val TYPE_OR_METHOD_DEF = CODED + 12

    val columns: List<IntArray> = listOf(
        intArrayOf(U16, STRING, GUID, GUID, GUID),
        intArrayOf(CODED + 11, STRING, STRING),
        intArrayOf(U32, STRING, STRING, TYPE_DEF_OR_REF, FIELD, METHOD_DEF),
        intArrayOf(FIELD),
        intArrayOf(U16, STRING, BLOB),
        intArrayOf(METHOD_DEF),
        intArrayOf(U32, U16, U16, STRING, BLOB, PARAM),
        intArrayOf(PARAM),
        intArrayOf(U16, U16, STRING),
        intArrayOf(TYPE_DEF, TYPE_DEF_OR_REF),
        intArrayOf(MEMBER_REF_PARENT, STRING, BLOB),
        intArrayOf(U16, HAS_CONSTANT, BLOB),
        intArrayOf(HAS_CUSTOM_ATTRIBUTE, CUSTOM_ATTRIBUTE_TYPE, BLOB),
        intArrayOf(CODED + 3, BLOB),
        intArrayOf(U16, CODED + 4, BLOB),
        intArrayOf(U16, U32, TYPE_DEF),
        intArrayOf(U32, FIELD),
        intArrayOf(BLOB),
        intArrayOf(TYPE_DEF, 20),
        intArrayOf(20),
        intArrayOf(U16, STRING, TYPE_DEF_OR_REF),
        intArrayOf(TYPE_DEF, 23),
        intArrayOf(23),
        intArrayOf(U16, STRING, BLOB),
        intArrayOf(U16, METHOD_DEF, CODED + 6),
        intArrayOf(TYPE_DEF, CODED + 7, CODED + 7),
        intArrayOf(STRING),
        intArrayOf(BLOB),
        intArrayOf(U16, CODED + 8, STRING, MODULE_REF),
        intArrayOf(U32, FIELD),
        intArrayOf(U32, U32),
        intArrayOf(U32),
        intArrayOf(U32, U16, U16, U16, U16, U32, BLOB, STRING, STRING),
        intArrayOf(U32),
        intArrayOf(U32, U32, U32),
        intArrayOf(U16, U16, U16, U16, U32, BLOB, STRING, STRING, BLOB),
        intArrayOf(U32, 35),
        intArrayOf(U32, U32, U32, 35),
        intArrayOf(U32, STRING, BLOB),
        intArrayOf(U32, U32, STRING, STRING, CODED + 9),
        intArrayOf(U32, U32, STRING, CODED + 9),
        intArrayOf(TYPE_DEF, TYPE_DEF),
        intArrayOf(U16, U16, TYPE_OR_METHOD_DEF, STRING),
        intArrayOf(CODED + 7, BLOB),
        intArrayOf(GENERIC_PARAM, TYPE_DEF_OR_REF),
    )
}

class Winmd(val bytes: ByteArray) {
    private var strings = 0
    private var blobs = 0
    private var guids = 0
    private val rows = IntArray(64)
    private val start = IntArray(64)
    private val rowSize = IntArray(64)
    private val columnOffset = arrayOfNulls<IntArray>(64)
    private val columnWide = arrayOfNulls<BooleanArray>(64)
    private var stringWide = false
    private var guidWide = false
    private var blobWide = false

    init {
        val pe = u32(0x3c)
        val sections = u16(pe + 6)
        val optional = pe + 24
        val magic = u16(optional)
        val directories = optional + if (magic == 0x20b) 112 else 96
        val cli = offsetOf(u32(directories + 14 * 8), pe, sections)
        val root = offsetOf(u32(cli + 8), pe, sections)
        val versionLength = u32(root + 12)
        var at = root + 16 + versionLength + 2
        val streams = u16(at)
        at += 2
        var tables = 0
        repeat(streams) {
            val offset = root + u32(at)
            var end = at + 8
            while (bytes[end].toInt() != 0) end++
            val name = bytes.decodeToString(at + 8, end)
            at = (end + 4) and 3.inv()
            when (name) {
                "#Strings" -> strings = offset
                "#Blob" -> blobs = offset
                "#GUID" -> guids = offset
                "#~", "#-" -> tables = offset
            }
        }
        readTables(tables)
    }

    private fun offsetOf(rva: Int, pe: Int, sections: Int): Int {
        val first = pe + 24 + u16(pe + 20)
        for (s in 0 until sections) {
            val h = first + s * 40
            val virtual = u32(h + 12)
            if (rva >= virtual && rva < virtual + u32(h + 8).coerceAtLeast(u32(h + 16))) return rva - virtual + u32(h + 20)
        }
        throw IllegalArgumentException("the metadata names RVA $rva, which lies in no section")
    }

    private fun readTables(at: Int) {
        val heaps = bytes[at + 6].toInt()
        stringWide = heaps and 1 != 0
        guidWide = heaps and 2 != 0
        blobWide = heaps and 4 != 0
        val valid = u64(at + 8)
        var p = at + 24
        for (t in 0 until 64) if ((valid ushr t) and 1L == 1L) {
            rows[t] = u32(p)
            p += 4
        }
        for (t in MdTables.columns.indices) {
            val cols = MdTables.columns[t]
            val offsets = IntArray(cols.size)
            val wide = BooleanArray(cols.size)
            var size = 0
            for ((c, kind) in cols.withIndex()) {
                offsets[c] = size
                val w = width(kind)
                wide[c] = w == 4
                size += w
            }
            rowSize[t] = size
            columnOffset[t] = offsets
            columnWide[t] = wide
            start[t] = p
            p += size * rows[t]
        }
    }

    private fun width(kind: Int): Int = when {
        kind == MdTables.U16 -> 2
        kind == MdTables.U32 -> 4
        kind == MdTables.STRING -> if (stringWide) 4 else 2
        kind == MdTables.GUID -> if (guidWide) 4 else 2
        kind == MdTables.BLOB -> if (blobWide) 4 else 2
        kind >= MdTables.CODED -> {
            val targets = MdTables.coded[kind - MdTables.CODED]
            val bits = 32 - (targets.size - 1).countLeadingZeroBits()
            if (targets.maxOf { if (it < 0) 0 else rows[it] } < (1 shl (16 - bits))) 2 else 4
        }
        else -> if (rows[kind] < 65536) 2 else 4
    }

    fun count(table: Int) = rows[table]

    fun column(table: Int, row: Int, col: Int): Int {
        val at = start[table] + (row - 1) * rowSize[table] + columnOffset[table]!![col]
        return if (columnWide[table]!![col]) u32(at) else u16(at)
    }

    fun string(table: Int, row: Int, col: Int): String = heapString(column(table, row, col))

    fun heapString(index: Int): String {
        var end = strings + index
        while (bytes[end].toInt() != 0) end++
        return bytes.decodeToString(strings + index, end)
    }

    fun blob(table: Int, row: Int, col: Int): Blob = blobAt(column(table, row, col))

    fun blobAt(index: Int): Blob {
        val b = Blob(bytes, blobs + index)
        val length = b.compressed()
        return Blob(bytes, b.at, b.at + length)
    }

    fun guid(index: Int): ByteArray = bytes.copyOfRange(guids + (index - 1) * 16, guids + index * 16)

    fun coded(table: Int, row: Int, col: Int): Pair<Int, Int> {
        val kind = MdTables.columns[table][col]
        val targets = MdTables.coded[kind - MdTables.CODED]
        val bits = 32 - (targets.size - 1).countLeadingZeroBits()
        val value = column(table, row, col)
        return targets[value and ((1 shl bits) - 1)] to (value ushr bits)
    }

    fun range(table: Int, row: Int, col: Int, child: Int): IntRange {
        val first = column(table, row, col)
        val last = if (row < rows[table]) column(table, row + 1, col) else rows[child] + 1
        return first until last
    }

    fun u16(at: Int) = (bytes[at].toInt() and 0xff) or ((bytes[at + 1].toInt() and 0xff) shl 8)

    fun u32(at: Int) = u16(at) or (u16(at + 2) shl 16)

    private fun u64(at: Int) = (u32(at).toLong() and 0xffffffffL) or (u32(at + 4).toLong() shl 32)
}

class Blob(private val bytes: ByteArray, var at: Int, val end: Int = Int.MAX_VALUE) {
    fun more() = at < end

    fun byte(): Int = bytes[at++].toInt() and 0xff

    fun peek(): Int = bytes[at].toInt() and 0xff

    fun compressed(): Int {
        val b = byte()
        if (b and 0x80 == 0) return b
        if (b and 0x40 == 0) return ((b and 0x3f) shl 8) or byte()
        return ((b and 0x1f) shl 24) or (byte() shl 16) or (byte() shl 8) or byte()
    }

    fun u16(): Int = byte() or (byte() shl 8)

    fun u32(): Int = u16() or (u16() shl 16)

    fun u64(): Long = (u32().toLong() and 0xffffffffL) or (u32().toLong() shl 32)

    fun serString(): String? {
        if (peek() == 0xff) {
            at++
            return null
        }
        val n = compressed()
        val s = bytes.decodeToString(at, at + n)
        at += n
        return s
    }

    fun typeDefOrRef(): Pair<Int, Int> {
        val v = compressed()
        return intArrayOf(MdTables.TYPE_DEF, MdTables.TYPE_REF, MdTables.TYPE_SPEC)[v and 3] to (v ushr 2)
    }
}
