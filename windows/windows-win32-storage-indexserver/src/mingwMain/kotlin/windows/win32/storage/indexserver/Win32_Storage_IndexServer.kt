@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.indexserver

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(4)

const val CI_VERSION_WDS30: UInt = 0x102u

const val CI_VERSION_WDS40: UInt = 0x109u

const val CI_VERSION_WIN70: UInt = 0x700u

const val CI_VERSION_CORRID: UInt = 0x800u

const val CI_VERSION_QUERY_METADATA: UInt = 0x900u

const val CINULLCATALOG: String = "::_noindex_::"

const val CIADMIN: String = "::_nodocstore_::"

const val LIFF_LOAD_DEFINED_FILTER: UInt = 0x1u

const val LIFF_IMPLEMENT_TEXT_FILTER_FALLBACK_POLICY: UInt = 0x2u

const val LIFF_FORCE_TEXT_FILTER_FALLBACK: UInt = 0x3u

val CLSID_INDEX_SERVER_DSO: CValue<GUID> get() = guidOf(0xf9ae8980u, 0x7e52u, 0x11d0u, 0x896400c04fd611d7uL)

val PSGUID_FILENAME: CValue<GUID> get() = guidOf(0x41cf5ae0u, 0xf75au, 0x4806u, 0xbd8759c7d9248eb9uL)

const val PID_FILENAME: UInt = 0x64u

val DBPROPSET_FSCIFRMWRK_EXT: CValue<GUID> get() = guidOf(0xa9bd1526u, 0x6a80u, 0x11d0u, 0x8c9d0020af1d740euL)

const val DBPROP_CI_CATALOG_NAME: UInt = 0x2u

const val DBPROP_CI_INCLUDE_SCOPES: UInt = 0x3u

const val DBPROP_CI_DEPTHS: UInt = 0x4u

const val DBPROP_CI_SCOPE_FLAGS: UInt = 0x4u

const val DBPROP_CI_EXCLUDE_SCOPES: UInt = 0x5u

const val DBPROP_CI_SECURITY_ID: UInt = 0x6u

const val DBPROP_CI_QUERY_TYPE: UInt = 0x7u

const val DBPROP_CI_PROVIDER: UInt = 0x8u

const val CI_PROVIDER_MSSEARCH: UInt = 0x1u

const val CI_PROVIDER_INDEXING_SERVICE: UInt = 0x2u

const val CI_PROVIDER_ALL: UInt = 0xffffffffu

val DBPROPSET_SESS_QUERYEXT: CValue<GUID> get() = guidOf(0x63623309u, 0x2d8bu, 0x4d17u, 0xb1526e2956c26a70uL)

const val DBPROP_DEFAULT_EQUALS_BEHAVIOR: UInt = 0x2u

val DBPROPSET_QUERYEXT: CValue<GUID> get() = guidOf(0xa7ac77edu, 0xf8d7u, 0x11ceu, 0xa7980020f8008025uL)

const val DBPROP_USECONTENTINDEX: UInt = 0x2u

const val DBPROP_DEFERNONINDEXEDTRIMMING: UInt = 0x3u

const val DBPROP_USEEXTENDEDDBTYPES: UInt = 0x4u

const val DBPROP_IGNORENOISEONLYCLAUSES: UInt = 0x5u

const val DBPROP_GENERICOPTIONS_STRING: UInt = 0x6u

const val DBPROP_FIRSTROWS: UInt = 0x7u

const val DBPROP_DEFERCATALOGVERIFICATION: UInt = 0x8u

const val DBPROP_CATALOGLISTID: UInt = 0x9u

const val DBPROP_GENERATEPARSETREE: UInt = 0xau

const val DBPROP_APPLICATION_NAME: UInt = 0xbu

const val DBPROP_FREETEXTANYTERM: UInt = 0xcu

const val DBPROP_FREETEXTUSESTEMMING: UInt = 0xdu

const val DBPROP_IGNORESBRI: UInt = 0xeu

const val DBPROP_DONOTCOMPUTEEXPENSIVEPROPS: UInt = 0xfu

const val DBPROP_ENABLEROWSETEVENTS: UInt = 0x10u

const val DBPROP_SESSION_ID: UInt = 0x11u

const val DBPROP_QUERY_ID: UInt = 0x12u

val DBPROPSET_CIFRMWRKCORE_EXT: CValue<GUID> get() = guidOf(0xafafaca5u, 0xb5d1u, 0x11d0u, 0x8c6200c04fc2db8duL)

const val DBPROP_MACHINE: UInt = 0x2u

const val DBPROP_CLIENT_CLSID: UInt = 0x3u

val DBPROPSET_MSIDXS_ROWSETEXT: CValue<GUID> get() = guidOf(0xaa6ee6b0u, 0xe828u, 0x11d0u, 0xb23e00aa0047fc01uL)

const val MSIDXSPROP_ROWSETQUERYSTATUS: UInt = 0x2u

const val MSIDXSPROP_COMMAND_LOCALE_STRING: UInt = 0x3u

const val MSIDXSPROP_QUERY_RESTRICTION: UInt = 0x4u

const val MSIDXSPROP_PARSE_TREE: UInt = 0x5u

const val MSIDXSPROP_MAX_RANK: UInt = 0x6u

const val MSIDXSPROP_RESULTS_FOUND: UInt = 0x7u

const val MSIDXSPROP_WHEREID: UInt = 0x8u

const val MSIDXSPROP_SERVER_VERSION: UInt = 0x9u

const val MSIDXSPROP_SERVER_WINVER_MAJOR: UInt = 0xau

const val MSIDXSPROP_SERVER_WINVER_MINOR: UInt = 0xbu

const val MSIDXSPROP_SERVER_NLSVERSION: UInt = 0xcu

const val MSIDXSPROP_SERVER_NLSVER_DEFINED: UInt = 0xdu

const val MSIDXSPROP_SAME_SORTORDER_USED: UInt = 0xeu

const val STAT_BUSY: UInt = 0x0u

const val STAT_ERROR: UInt = 0x1u

const val STAT_DONE: UInt = 0x2u

const val STAT_REFRESH: UInt = 0x3u

const val STAT_PARTIAL_SCOPE: UInt = 0x8u

const val STAT_NOISE_WORDS: UInt = 0x10u

const val STAT_CONTENT_OUT_OF_DATE: UInt = 0x20u

const val STAT_REFRESH_INCOMPLETE: UInt = 0x40u

const val STAT_CONTENT_QUERY_INCOMPLETE: UInt = 0x80u

const val STAT_TIME_LIMIT_EXCEEDED: UInt = 0x100u

const val STAT_SHARING_VIOLATION: UInt = 0x200u

const val STAT_MISSING_RELDOC: UInt = 0x400u

const val STAT_MISSING_PROP_IN_RELDOC: UInt = 0x800u

const val STAT_RELDOC_ACCESS_DENIED: UInt = 0x1000u

const val STAT_COALESCE_COMP_ALL_NOISE: UInt = 0x2000u

const val QUERY_SHALLOW: UInt = 0x0u

const val QUERY_DEEP: UInt = 0x1u

const val QUERY_PHYSICAL_PATH: UInt = 0x0u

const val QUERY_VIRTUAL_PATH: UInt = 0x2u

const val PROPID_QUERY_WORKID: UInt = 0x5u

const val PROPID_QUERY_UNFILTERED: UInt = 0x7u

const val PROPID_QUERY_VIRTUALPATH: UInt = 0x9u

const val PROPID_QUERY_LASTSEENTIME: UInt = 0xau

const val CICAT_STOPPED: UInt = 0x1u

const val CICAT_READONLY: UInt = 0x2u

const val CICAT_WRITABLE: UInt = 0x4u

const val CICAT_NO_QUERY: UInt = 0x8u

const val CICAT_GET_STATE: UInt = 0x10u

const val CICAT_ALL_OPENED: UInt = 0x20u

const val CI_STATE_SHADOW_MERGE: UInt = 0x1u

const val CI_STATE_MASTER_MERGE: UInt = 0x2u

const val CI_STATE_CONTENT_SCAN_REQUIRED: UInt = 0x4u

const val CI_STATE_ANNEALING_MERGE: UInt = 0x8u

const val CI_STATE_SCANNING: UInt = 0x10u

const val CI_STATE_RECOVERING: UInt = 0x20u

const val CI_STATE_INDEX_MIGRATION_MERGE: UInt = 0x40u

const val CI_STATE_LOW_MEMORY: UInt = 0x80u

const val CI_STATE_HIGH_IO: UInt = 0x100u

const val CI_STATE_MASTER_MERGE_PAUSED: UInt = 0x200u

const val CI_STATE_READ_ONLY: UInt = 0x400u

const val CI_STATE_BATTERY_POWER: UInt = 0x800u

const val CI_STATE_USER_ACTIVE: UInt = 0x1000u

const val CI_STATE_STARTING: UInt = 0x2000u

const val CI_STATE_READING_USNS: UInt = 0x4000u

const val CI_STATE_DELETION_MERGE: UInt = 0x8000u

const val CI_STATE_LOW_DISK: UInt = 0x10000u

const val CI_STATE_HIGH_CPU: UInt = 0x20000u

const val CI_STATE_BATTERY_POLICY: UInt = 0x40000u

const val GENERATE_METHOD_EXACT: UInt = 0x0u

const val GENERATE_METHOD_PREFIX: UInt = 0x1u

const val GENERATE_METHOD_INFLECT: UInt = 0x2u

const val SCOPE_FLAG_MASK: UInt = 0xffu

const val SCOPE_FLAG_INCLUDE: UInt = 0x1u

const val SCOPE_FLAG_DEEP: UInt = 0x2u

const val SCOPE_TYPE_MASK: UInt = 0xffffff00u

const val SCOPE_TYPE_WINPATH: UInt = 0x100u

const val SCOPE_TYPE_VPATH: UInt = 0x200u

const val PROPID_QUERY_RANKVECTOR: UInt = 0x2u

const val PROPID_QUERY_RANK: UInt = 0x3u

const val PROPID_QUERY_HITCOUNT: UInt = 0x4u

const val PROPID_QUERY_ALL: UInt = 0x6u

const val PROPID_STG_CONTENTS: UInt = 0x13u

const val VECTOR_RANK_MIN: UInt = 0x0u

const val VECTOR_RANK_MAX: UInt = 0x1u

const val VECTOR_RANK_INNER: UInt = 0x2u

const val VECTOR_RANK_DICE: UInt = 0x3u

const val VECTOR_RANK_JACCARD: UInt = 0x4u

const val DBSETFUNC_NONE: UInt = 0x0u

const val DBSETFUNC_ALL: UInt = 0x1u

const val DBSETFUNC_DISTINCT: UInt = 0x2u

const val PROXIMITY_UNIT_WORD: UInt = 0x0u

const val PROXIMITY_UNIT_SENTENCE: UInt = 0x1u

const val PROXIMITY_UNIT_PARAGRAPH: UInt = 0x2u

const val PROXIMITY_UNIT_CHAPTER: UInt = 0x3u

const val NOT_AN_ERROR: Int = 524288

const val FILTER_E_END_OF_CHUNKS: Int = -2147215616

const val FILTER_E_NO_MORE_TEXT: Int = -2147215615

const val FILTER_E_NO_MORE_VALUES: Int = -2147215614

const val FILTER_E_ACCESS: Int = -2147215613

const val FILTER_W_MONIKER_CLIPPED: Int = 268036

const val FILTER_E_NO_TEXT: Int = -2147215611

const val FILTER_E_NO_VALUES: Int = -2147215610

const val FILTER_E_EMBEDDING_UNAVAILABLE: Int = -2147215609

const val FILTER_E_LINK_UNAVAILABLE: Int = -2147215608

const val FILTER_S_LAST_TEXT: Int = 268041

const val FILTER_S_LAST_VALUES: Int = 268042

const val FILTER_E_PASSWORD: Int = -2147215605

const val FILTER_E_UNKNOWNFORMAT: Int = -2147215604

fun LoadIFilter(pwcsPath: CPointer<*>?, pUnkOuter: CPointer<*>?, ppIUnk: CPointer<*>?): Int = proc(procs, 0, "query.dll", "LoadIFilter").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pwcsPath), address(pUnkOuter), address(ppIUnk))

fun LoadIFilter(pwcsPath: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, ppIUnk: CValuesRef<*>?): Int = memScoped { LoadIFilter(pwcsPath?.getPointer(this), pUnkOuter?.getPointer(this), ppIUnk?.getPointer(this)) }

fun LoadIFilterEx(pwcsPath: CPointer<*>?, dwFlags: UInt, riid: CPointer<*>?, ppIUnk: CPointer<*>?): Int = proc(procs, 1, "query.dll", "LoadIFilterEx").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pwcsPath), dwFlags.toInt(), address(riid), address(ppIUnk))

fun LoadIFilterEx(pwcsPath: CValuesRef<*>?, dwFlags: UInt, riid: CValuesRef<*>?, ppIUnk: CValuesRef<*>?): Int = memScoped { LoadIFilterEx(pwcsPath?.getPointer(this), dwFlags, riid?.getPointer(this), ppIUnk?.getPointer(this)) }

fun BindIFilterFromStorage(pStg: CPointer<*>?, pUnkOuter: CPointer<*>?, ppIUnk: CPointer<*>?): Int = proc(procs, 2, "query.dll", "BindIFilterFromStorage").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pStg), address(pUnkOuter), address(ppIUnk))

fun BindIFilterFromStorage(pStg: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, ppIUnk: CValuesRef<*>?): Int = memScoped { BindIFilterFromStorage(pStg?.getPointer(this), pUnkOuter?.getPointer(this), ppIUnk?.getPointer(this)) }

fun BindIFilterFromStream(pStm: CPointer<*>?, pUnkOuter: CPointer<*>?, ppIUnk: CPointer<*>?): Int = proc(procs, 3, "query.dll", "BindIFilterFromStream").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pStm), address(pUnkOuter), address(ppIUnk))

fun BindIFilterFromStream(pStm: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, ppIUnk: CValuesRef<*>?): Int = memScoped { BindIFilterFromStream(pStm?.getPointer(this), pUnkOuter?.getPointer(this), ppIUnk?.getPointer(this)) }

typealias CHUNKSTATE = Int

const val CHUNK_TEXT: Int = 1

const val CHUNK_VALUE: Int = 2

const val CHUNK_FILTER_OWNED_VALUE: Int = 4

const val CHUNK_IMAGE: Int = 8

typealias CHUNK_BREAKTYPE = Int

const val CHUNK_NO_BREAK: Int = 0

const val CHUNK_EOW: Int = 1

const val CHUNK_EOS: Int = 2

const val CHUNK_EOP: Int = 3

const val CHUNK_EOC: Int = 4

class CI_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    var cbStruct: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cWordList: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cPersistentIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cQueries: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cDocuments: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cFreshTest: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwMergeProgress: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var eState: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var cFilteredDocuments: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var cTotalDocuments: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var cPendingScans: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwIndexSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var cUniqueKeys: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cSecQDocuments: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwPropCacheSize: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class DBID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    class _uGuid_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 2)

        val guid: GUID get() = memberAt(0L)
        var pguid: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _uName_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 2)

        var pwszName: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ulPropid: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val uGuid: _uGuid_e__Union get() = memberAt(0L)
    var eKind: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val uName: _uName_e__Union get() = memberAt(20L)
}

typealias DBKINDENUM = Int

const val DBKIND_GUID_NAME: Int = 0

const val DBKIND_GUID_PROPID: Int = 1

const val DBKIND_NAME: Int = 2

const val DBKIND_PGUID_NAME: Int = 3

const val DBKIND_PGUID_PROPID: Int = 4

const val DBKIND_PROPID: Int = 5

const val DBKIND_GUID: Int = 6

class FILTERREGION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var idChunk: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cwcStart: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cwcExtent: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class FULLPROPSPEC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val guidPropSet: GUID get() = memberAt(0L)
    val psProperty: windows.win32.system.com.structuredstorage.PROPSPEC get() = memberAt(16L)
}

typealias IFILTER_FLAGS = Int

const val IFILTER_FLAGS_OLE_PROPERTIES: Int = 1

typealias IFILTER_INIT = Int

const val IFILTER_INIT_CANON_PARAGRAPHS: Int = 1

const val IFILTER_INIT_HARD_LINE_BREAKS: Int = 2

const val IFILTER_INIT_CANON_HYPHENS: Int = 4

const val IFILTER_INIT_CANON_SPACES: Int = 8

const val IFILTER_INIT_APPLY_INDEX_ATTRIBUTES: Int = 16

const val IFILTER_INIT_APPLY_OTHER_ATTRIBUTES: Int = 32

const val IFILTER_INIT_APPLY_CRAWL_ATTRIBUTES: Int = 256

const val IFILTER_INIT_INDEXING_ONLY: Int = 64

const val IFILTER_INIT_SEARCH_LINKS: Int = 128

const val IFILTER_INIT_FILTER_OWNED_VALUE_OK: Int = 512

const val IFILTER_INIT_FILTER_AGGRESSIVE_BREAK: Int = 1024

const val IFILTER_INIT_DISABLE_EMBEDDED: Int = 2048

const val IFILTER_INIT_EMIT_FORMATTING: Int = 4096

private fun abiIFilter_3(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIFilter_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFilter_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFilter_7(self: COpaquePointer?, a0: CValue<FILTERREGION>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<FILTERREGION>()), address(a1), address(a2)) }

open class IFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Init(grfFlags: UInt, cAttributes: UInt, aAttributes: CPointer<*>?, pFlags: CPointer<*>?): Int = abiIFilter_3(ptr, grfFlags, cAttributes, aAttributes, pFlags)
    fun Init(grfFlags: UInt, cAttributes: UInt, aAttributes: CValuesRef<*>?, pFlags: CValuesRef<*>?): Int = memScoped { Init(grfFlags, cAttributes, aAttributes?.getPointer(this), pFlags?.getPointer(this)) }
    fun GetChunk(pStat: CPointer<*>?): Int = abiIFilter_4(ptr, pStat)
    fun GetChunk(pStat: CValuesRef<*>?): Int = memScoped { GetChunk(pStat?.getPointer(this)) }
    fun GetText(pcwcBuffer: CPointer<*>?, awcBuffer: CPointer<*>?): Int = abiIFilter_5(ptr, pcwcBuffer, awcBuffer)
    fun GetText(pcwcBuffer: CValuesRef<*>?, awcBuffer: CValuesRef<*>?): Int = memScoped { GetText(pcwcBuffer?.getPointer(this), awcBuffer?.getPointer(this)) }
    fun GetValue(ppPropValue: CPointer<*>?): Int = abiIFilter_6(ptr, ppPropValue)
    fun GetValue(ppPropValue: CValuesRef<*>?): Int = memScoped { GetValue(ppPropValue?.getPointer(this)) }
    fun BindRegion(origPos: CValue<FILTERREGION>, riid: CPointer<*>?, ppunk: CPointer<*>?): Int = abiIFilter_7(ptr, origPos, riid, ppunk)
    fun BindRegion(origPos: CValue<FILTERREGION>, riid: CValuesRef<*>?, ppunk: CValuesRef<*>?): Int = memScoped { BindRegion(origPos, riid?.getPointer(this), ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89bcb740u, 0x6119u, 0x101au, 0xbcb700dd010655afuL)
    }
}

interface IFilterImpl {
    fun Init(grfFlags: UInt, cAttributes: UInt, aAttributes: COpaquePointer?, pFlags: COpaquePointer?): Int
    fun GetChunk(pStat: COpaquePointer?): Int
    fun GetText(pcwcBuffer: COpaquePointer?, awcBuffer: COpaquePointer?): Int
    fun GetValue(ppPropValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89bcb740u, 0x6119u, 0x101au, 0xbcb700dd010655afuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x89bcb740u, 0x6119u, 0x101au, 0xbcb700dd010655afuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IFilterImpl).Init(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFilterImpl).GetChunk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFilterImpl).GetText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFilterImpl).GetValue(a0) } },
                null,
            ))
        }
    }
}

class IMAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Format: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias IMAGE_PIXELFORMAT = Int

const val FILTER_PIXELFORMAT_BGRA8: Int = 0

const val FILTER_PIXELFORMAT_PBGRA8: Int = 1

const val FILTER_PIXELFORMAT_BGR8: Int = 2

private fun abiIPhraseSink_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), a4.toInt())

private fun abiIPhraseSink_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IPhraseSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PutSmallPhrase(pwcNoun: CPointer<*>?, cwcNoun: UInt, pwcModifier: CPointer<*>?, cwcModifier: UInt, ulAttachmentType: UInt): Int = checkHresult(abiIPhraseSink_3(ptr, pwcNoun, cwcNoun, pwcModifier, cwcModifier, ulAttachmentType))
    fun PutSmallPhrase(pwcNoun: CValuesRef<*>?, cwcNoun: UInt, pwcModifier: CValuesRef<*>?, cwcModifier: UInt, ulAttachmentType: UInt): Int = memScoped { PutSmallPhrase(pwcNoun?.getPointer(this), cwcNoun, pwcModifier?.getPointer(this), cwcModifier, ulAttachmentType) }
    fun PutPhrase(pwcPhrase: CPointer<*>?, cwcPhrase: UInt): Int = checkHresult(abiIPhraseSink_4(ptr, pwcPhrase, cwcPhrase))
    fun PutPhrase(pwcPhrase: CValuesRef<*>?, cwcPhrase: UInt): Int = memScoped { PutPhrase(pwcPhrase?.getPointer(this), cwcPhrase) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc906ff0u, 0xc058u, 0x101au, 0xb55408002b33b0e6uL)
    }
}

interface IPhraseSinkImpl {
    fun PutSmallPhrase(pwcNoun: COpaquePointer?, cwcNoun: UInt, pwcModifier: COpaquePointer?, cwcModifier: UInt, ulAttachmentType: UInt): Int
    fun PutPhrase(pwcPhrase: COpaquePointer?, cwcPhrase: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc906ff0u, 0xc058u, 0x101au, 0xb55408002b33b0e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcc906ff0u, 0xc058u, 0x101au, 0xb55408002b33b0e6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: UInt -> implemented(self) { (it as IPhraseSinkImpl).PutSmallPhrase(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IPhraseSinkImpl).PutPhrase(a0, a1) } },
            ))
        }
    }
}

private fun abiIPixelFilter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPixelFilter_9(self: COpaquePointer?, a0: Float, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Float, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2.toInt(), address(a3))

open class IPixelFilter(ptr: COpaquePointer) : IFilter(ptr) {
    fun GetImageInfo(imageInfo: CPointer<*>?): Int = checkHresult(abiIPixelFilter_8(ptr, imageInfo))
    fun GetImageInfo(imageInfo: CValuesRef<*>?): Int = memScoped { GetImageInfo(imageInfo?.getPointer(this)) }
    fun GetPixelsForImage(scalingFactor: Float, sourceRect: CPointer<*>?, pixelBufferSize: UInt, pixelBuffer: CPointer<*>?): Int = checkHresult(abiIPixelFilter_9(ptr, scalingFactor, sourceRect, pixelBufferSize, pixelBuffer))
    fun GetPixelsForImage(scalingFactor: Float, sourceRect: CValuesRef<*>?, pixelBufferSize: UInt, pixelBuffer: CValuesRef<*>?): Int = memScoped { GetPixelsForImage(scalingFactor, sourceRect?.getPointer(this), pixelBufferSize, pixelBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d7df9a7u, 0x8da6u, 0x4fbfu, 0xa45b7592f06d93a9uL)
    }
}

interface IPixelFilterImpl : IFilterImpl {
    fun GetImageInfo(imageInfo: COpaquePointer?): Int
    fun GetPixelsForImage(scalingFactor: Float, sourceRect: COpaquePointer?, pixelBufferSize: UInt, pixelBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d7df9a7u, 0x8da6u, 0x4fbfu, 0xa45b7592f06d93a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d7df9a7u, 0x8da6u, 0x4fbfu, 0xa45b7592f06d93a9uL), guidOf(0x89bcb740u, 0x6119u, 0x101au, 0xbcb700dd010655afuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPixelFilterImpl).Init(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPixelFilterImpl).GetChunk(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPixelFilterImpl).GetText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPixelFilterImpl).GetValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPixelFilterImpl).GetImageInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IPixelFilterImpl).GetPixelsForImage(a0, a1, a2, a3) } },
            ))
        }
    }
}

class STAT_CHUNK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var idChunk: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var breakType: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var flags: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var locale: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val attribute: FULLPROPSPEC get() = memberAt(16L)
    var idChunkSource: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var cwcStartSource: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var cwcLenSource: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

typealias WORDREP_BREAK_TYPE = Int

const val WORDREP_BREAK_EOW: Int = 0

const val WORDREP_BREAK_EOS: Int = 1

const val WORDREP_BREAK_EOP: Int = 2

const val WORDREP_BREAK_EOC: Int = 3

