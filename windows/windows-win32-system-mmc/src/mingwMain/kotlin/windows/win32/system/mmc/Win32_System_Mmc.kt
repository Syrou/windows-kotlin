@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.mmc

import kotlinx.cinterop.*
import windows.runtime.*

const val MMC_VER: UInt = 0x200u

const val MMC_PROP_CHANGEAFFECTSUI: UInt = 0x1u

const val MMC_PROP_MODIFIABLE: UInt = 0x2u

const val MMC_PROP_REMOVABLE: UInt = 0x4u

const val MMC_PROP_PERSIST: UInt = 0x8u

const val MMCLV_AUTO: Int = -1

const val MMCLV_NOPARAM: Int = -2

const val MMCLV_NOICON: Int = -1

const val MMCLV_VIEWSTYLE_ICON: UInt = 0x0u

const val MMCLV_VIEWSTYLE_SMALLICON: UInt = 0x2u

const val MMCLV_VIEWSTYLE_LIST: UInt = 0x3u

const val MMCLV_VIEWSTYLE_REPORT: UInt = 0x1u

const val MMCLV_VIEWSTYLE_FILTERED: UInt = 0x4u

const val MMCLV_NOPTR: UInt = 0x0u

const val MMCLV_UPDATE_NOINVALIDATEALL: UInt = 0x1u

const val MMCLV_UPDATE_NOSCROLL: UInt = 0x2u

const val MMC_IMAGECALLBACK: Int = -1

const val RDI_STR: UInt = 0x2u

const val RDI_IMAGE: UInt = 0x4u

const val RDI_STATE: UInt = 0x8u

const val RDI_PARAM: UInt = 0x10u

const val RDI_INDEX: UInt = 0x20u

const val RDI_INDENT: UInt = 0x40u

const val MMC_VIEW_OPTIONS_NONE: UInt = 0x0u

const val MMC_VIEW_OPTIONS_NOLISTVIEWS: UInt = 0x1u

const val MMC_VIEW_OPTIONS_MULTISELECT: UInt = 0x2u

const val MMC_VIEW_OPTIONS_OWNERDATALIST: UInt = 0x4u

const val MMC_VIEW_OPTIONS_FILTERED: UInt = 0x8u

const val MMC_VIEW_OPTIONS_CREATENEW: UInt = 0x10u

const val MMC_VIEW_OPTIONS_USEFONTLINKING: UInt = 0x20u

const val MMC_VIEW_OPTIONS_EXCLUDE_SCOPE_ITEMS_FROM_LIST: UInt = 0x40u

const val MMC_VIEW_OPTIONS_LEXICAL_SORT: UInt = 0x80u

const val MMC_PSO_NOAPPLYNOW: UInt = 0x1u

const val MMC_PSO_HASHELP: UInt = 0x2u

const val MMC_PSO_NEWWIZARDTYPE: UInt = 0x4u

const val MMC_PSO_NO_PROPTITLE: UInt = 0x8u

const val RFI_PARTIAL: UInt = 0x1u

const val RFI_WRAP: UInt = 0x2u

const val RSI_DESCENDING: UInt = 0x1u

const val RSI_NOSORTICON: UInt = 0x2u

const val SDI_STR: UInt = 0x2u

const val SDI_IMAGE: UInt = 0x4u

const val SDI_OPENIMAGE: UInt = 0x8u

const val SDI_STATE: UInt = 0x10u

const val SDI_PARAM: UInt = 0x20u

const val SDI_CHILDREN: UInt = 0x40u

const val SDI_PARENT: UInt = 0x0u

const val SDI_PREVIOUS: UInt = 0x10000000u

const val SDI_NEXT: UInt = 0x20000000u

const val SDI_FIRST: UInt = 0x8000000u

const val MMC_MULTI_SELECT_COOKIE: Int = -2

const val MMC_WINDOW_COOKIE: Int = -3

const val SPECIAL_COOKIE_MIN: Int = -10

const val SPECIAL_COOKIE_MAX: Int = -1

const val MMC_NW_OPTION_NONE: UInt = 0x0u

const val MMC_NW_OPTION_NOSCOPEPANE: UInt = 0x1u

const val MMC_NW_OPTION_NOTOOLBARS: UInt = 0x2u

const val MMC_NW_OPTION_SHORTTITLE: UInt = 0x4u

const val MMC_NW_OPTION_CUSTOMTITLE: UInt = 0x8u

const val MMC_NW_OPTION_NOPERSIST: UInt = 0x10u

const val MMC_NW_OPTION_NOACTIONPANE: UInt = 0x20u

const val MMC_NODEID_SLOW_RETRIEVAL: UInt = 0x1u

const val SPECIAL_DOBJ_MIN: Int = -10

const val SPECIAL_DOBJ_MAX: UInt = 0x0u

const val AUTO_WIDTH: Int = -1

const val HIDE_COLUMN: Int = -4

const val ILSIF_LEAVE_LARGE_ICON: UInt = 0x40000000u

const val ILSIF_LEAVE_SMALL_ICON: UInt = 0x20000000u

const val HDI_HIDDEN: UInt = 0x1u

const val RDCI_ScopeItem: UInt = 0x80000000u

const val RVTI_MISC_OPTIONS_NOLISTVIEWS: UInt = 0x1u

const val RVTI_LIST_OPTIONS_NONE: UInt = 0x0u

const val RVTI_LIST_OPTIONS_OWNERDATALIST: UInt = 0x2u

const val RVTI_LIST_OPTIONS_MULTISELECT: UInt = 0x4u

const val RVTI_LIST_OPTIONS_FILTERED: UInt = 0x8u

const val RVTI_LIST_OPTIONS_USEFONTLINKING: UInt = 0x20u

const val RVTI_LIST_OPTIONS_EXCLUDE_SCOPE_ITEMS_FROM_LIST: UInt = 0x40u

const val RVTI_LIST_OPTIONS_LEXICAL_SORT: UInt = 0x80u

const val RVTI_LIST_OPTIONS_ALLOWPASTE: UInt = 0x100u

const val RVTI_HTML_OPTIONS_NONE: UInt = 0x0u

const val RVTI_HTML_OPTIONS_NOLISTVIEW: UInt = 0x1u

const val RVTI_OCX_OPTIONS_NONE: UInt = 0x0u

const val RVTI_OCX_OPTIONS_NOLISTVIEW: UInt = 0x1u

const val RVTI_OCX_OPTIONS_CACHE_OCX: UInt = 0x2u

const val MMC_DEFAULT_OPERATION_COPY: UInt = 0x1u

const val MMC_ITEM_OVERLAY_STATE_MASK: UInt = 0xf00u

const val MMC_ITEM_OVERLAY_STATE_SHIFT: UInt = 0x8u

const val MMC_ITEM_STATE_MASK: UInt = 0xffu

open class AppEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc7a4252u, 0x78acu, 0x4532u, 0x8c5a563cfe138863uL)
    }
}

interface AppEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc7a4252u, 0x78acu, 0x4532u, 0x8c5a563cfe138863uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc7a4252u, 0x78acu, 0x4532u, 0x8c5a563cfe138863uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as AppEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as AppEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as AppEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as AppEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

val AppEventsDHTMLConnector: CValue<GUID> get() = guidOf(0xade6444bu, 0xc91fu, 0x4e37u, 0x92a45bb430a33340uL)

val Application: CValue<GUID> get() = guidOf(0x49b2791au, 0xb1aeu, 0x4c90u, 0x9b8ee860ba07f889uL)

typealias CCM_COMMANDID_MASK_CONSTANTS = UInt

const val CCM_COMMANDID_MASK_RESERVED: UInt = 0xffff0000u

typealias CCM_INSERTIONALLOWED = Int

const val CCM_INSERTIONALLOWED_TOP: Int = 1

const val CCM_INSERTIONALLOWED_NEW: Int = 2

const val CCM_INSERTIONALLOWED_TASK: Int = 4

const val CCM_INSERTIONALLOWED_VIEW: Int = 8

typealias CCM_INSERTIONPOINTID = Int

const val CCM_INSERTIONPOINTID_MASK_SPECIAL: Int = -65536

const val CCM_INSERTIONPOINTID_MASK_SHARED: Int = -2147483648

const val CCM_INSERTIONPOINTID_MASK_CREATE_PRIMARY: Int = 1073741824

const val CCM_INSERTIONPOINTID_MASK_ADD_PRIMARY: Int = 536870912

const val CCM_INSERTIONPOINTID_MASK_ADD_3RDPARTY: Int = 268435456

const val CCM_INSERTIONPOINTID_MASK_RESERVED: Int = 268369920

const val CCM_INSERTIONPOINTID_MASK_FLAGINDEX: Int = 31

const val CCM_INSERTIONPOINTID_PRIMARY_TOP: Int = -1610612736

const val CCM_INSERTIONPOINTID_PRIMARY_NEW: Int = -1610612735

const val CCM_INSERTIONPOINTID_PRIMARY_TASK: Int = -1610612734

const val CCM_INSERTIONPOINTID_PRIMARY_VIEW: Int = -1610612733

const val CCM_INSERTIONPOINTID_PRIMARY_HELP: Int = -1610612732

const val CCM_INSERTIONPOINTID_3RDPARTY_NEW: Int = -1879048191

const val CCM_INSERTIONPOINTID_3RDPARTY_TASK: Int = -1879048190

const val CCM_INSERTIONPOINTID_ROOT_MENU: Int = -2147483648

typealias CCM_SPECIAL = Int

const val CCM_SPECIAL_SEPARATOR: Int = 1

const val CCM_SPECIAL_SUBMENU: Int = 2

const val CCM_SPECIAL_DEFAULT_ITEM: Int = 4

const val CCM_SPECIAL_INSERTION_POINT: Int = 8

const val CCM_SPECIAL_TESTONLY: Int = 16

const val CCM_SPECIAL_ELEVATION_ICON: Int = 32

class CONTEXTMENUITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var strName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var strStatusBarText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lCommandID: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var lInsertionPointID: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var fFlags: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fSpecialFlags: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

class CONTEXTMENUITEM2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var strName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var strStatusBarText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lCommandID: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var lInsertionPointID: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var fFlags: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fSpecialFlags: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var strLanguageIndependentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

private fun abiColumn_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiColumn_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiColumn_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiColumn_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiColumn_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiColumn_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiColumn_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiColumn_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiColumn_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class Column(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Name(Name: CPointer<*>?): Int = checkHresult(abiColumn_7(ptr, Name))
    fun Name(Name: CValuesRef<*>?): Int = memScoped { Name(Name?.getPointer(this)) }
    fun get_Width(Width: CPointer<*>?): Int = checkHresult(abiColumn_8(ptr, Width))
    fun get_Width(Width: CValuesRef<*>?): Int = memScoped { get_Width(Width?.getPointer(this)) }
    fun put_Width(Width: Int): Int = checkHresult(abiColumn_9(ptr, Width))
    fun get_DisplayPosition(DisplayPosition: CPointer<*>?): Int = checkHresult(abiColumn_10(ptr, DisplayPosition))
    fun get_DisplayPosition(DisplayPosition: CValuesRef<*>?): Int = memScoped { get_DisplayPosition(DisplayPosition?.getPointer(this)) }
    fun put_DisplayPosition(Index: Int): Int = checkHresult(abiColumn_11(ptr, Index))
    fun get_Hidden(Hidden: CPointer<*>?): Int = checkHresult(abiColumn_12(ptr, Hidden))
    fun get_Hidden(Hidden: CValuesRef<*>?): Int = memScoped { get_Hidden(Hidden?.getPointer(this)) }
    fun put_Hidden(Hidden: Int): Int = checkHresult(abiColumn_13(ptr, Hidden))
    fun SetAsSortColumn(SortOrder: Int): Int = checkHresult(abiColumn_14(ptr, SortOrder))
    fun IsSortColumn(IsSortColumn: CPointer<*>?): Int = checkHresult(abiColumn_15(ptr, IsSortColumn))
    fun IsSortColumn(IsSortColumn: CValuesRef<*>?): Int = memScoped { IsSortColumn(IsSortColumn?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd1c5f63u, 0x2b16u, 0x4d06u, 0x9ab3f45350b940abuL)
    }
}

interface ColumnImpl : windows.win32.system.com.IDispatchImpl {
    fun Name(Name: COpaquePointer?): Int
    fun get_Width(Width: COpaquePointer?): Int
    fun put_Width(Width: Int): Int
    fun get_DisplayPosition(DisplayPosition: COpaquePointer?): Int
    fun put_DisplayPosition(Index: Int): Int
    fun get_Hidden(Hidden: COpaquePointer?): Int
    fun put_Hidden(Hidden: Int): Int
    fun SetAsSortColumn(SortOrder: Int): Int
    fun IsSortColumn(IsSortColumn: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd1c5f63u, 0x2b16u, 0x4d06u, 0x9ab3f45350b940abuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd1c5f63u, 0x2b16u, 0x4d06u, 0x9ab3f45350b940abuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ColumnImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ColumnImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ColumnImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ColumnImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ColumnImpl).Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ColumnImpl).get_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ColumnImpl).put_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ColumnImpl).get_DisplayPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ColumnImpl).put_DisplayPosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ColumnImpl).get_Hidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ColumnImpl).put_Hidden(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ColumnImpl).SetAsSortColumn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ColumnImpl).IsSortColumn(a0) } },
            ))
        }
    }
}

private fun abiColumns_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiColumns_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiColumns_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class Columns(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Item(Index: Int, Column: CPointer<*>?): Int = checkHresult(abiColumns_7(ptr, Index, Column))
    fun Item(Index: Int, Column: CValuesRef<*>?): Int = memScoped { Item(Index, Column?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiColumns_8(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiColumns_9(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383d4d97u, 0xfc44u, 0x478bu, 0xb1396323dc48611cuL)
    }
}

interface ColumnsImpl : windows.win32.system.com.IDispatchImpl {
    fun Item(Index: Int, Column: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int
    fun get__NewEnum(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x383d4d97u, 0xfc44u, 0x478bu, 0xb1396323dc48611cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x383d4d97u, 0xfc44u, 0x478bu, 0xb1396323dc48611cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ColumnsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ColumnsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ColumnsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ColumnsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ColumnsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ColumnsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ColumnsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

val ConsolePower: CValue<GUID> get() = guidOf(0xf0285374u, 0xdff1u, 0x11d3u, 0xb43300c04f8ecd78uL)

private fun abiContextMenu_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiContextMenu_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiContextMenu_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ContextMenu(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiContextMenu_7(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Item(IndexOrPath: CValue<windows.win32.system.variant.VARIANT>, MenuItem: CPointer<*>?): Int = checkHresult(abiContextMenu_8(ptr, IndexOrPath, MenuItem))
    fun get_Item(IndexOrPath: CValue<windows.win32.system.variant.VARIANT>, MenuItem: CValuesRef<*>?): Int = memScoped { get_Item(IndexOrPath, MenuItem?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiContextMenu_9(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdab39ce0u, 0x25e6u, 0x4e07u, 0x8362ba9c95706545uL)
    }
}

interface ContextMenuImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdab39ce0u, 0x25e6u, 0x4e07u, 0x8362ba9c95706545uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdab39ce0u, 0x25e6u, 0x4e07u, 0x8362ba9c95706545uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextMenuImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ContextMenuImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ContextMenuImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ContextMenuImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextMenuImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ContextMenuImpl).get_Count(a0) } },
            ))
        }
    }
}

typealias DATA_OBJECT_TYPES = Int

const val CCT_SCOPE: Int = 32768

const val CCT_RESULT: Int = 32769

const val CCT_SNAPIN_MANAGER: Int = 32770

const val CCT_UNINITIALIZED: Int = 65535

private fun abiDocument_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiDocument_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiDocument_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiDocument_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiDocument_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class Document(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Save(): Int = checkHresult(abiDocument_7(ptr))
    fun SaveAs(Filename: CPointer<*>?): Int = checkHresult(abiDocument_8(ptr, Filename))
    fun SaveAs(Filename: CValuesRef<*>?): Int = memScoped { SaveAs(Filename?.getPointer(this)) }
    fun Close(SaveChanges: Int): Int = checkHresult(abiDocument_9(ptr, SaveChanges))
    fun get_Views(Views: CPointer<*>?): Int = checkHresult(abiDocument_10(ptr, Views))
    fun get_Views(Views: CValuesRef<*>?): Int = memScoped { get_Views(Views?.getPointer(this)) }
    fun get_SnapIns(SnapIns: CPointer<*>?): Int = checkHresult(abiDocument_11(ptr, SnapIns))
    fun get_SnapIns(SnapIns: CValuesRef<*>?): Int = memScoped { get_SnapIns(SnapIns?.getPointer(this)) }
    fun get_ActiveView(View: CPointer<*>?): Int = checkHresult(abiDocument_12(ptr, View))
    fun get_ActiveView(View: CValuesRef<*>?): Int = memScoped { get_ActiveView(View?.getPointer(this)) }
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiDocument_13(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun put_Name(Name: CPointer<*>?): Int = checkHresult(abiDocument_14(ptr, Name))
    fun put_Name(Name: CValuesRef<*>?): Int = memScoped { put_Name(Name?.getPointer(this)) }
    fun get_Location(Location: CPointer<*>?): Int = checkHresult(abiDocument_15(ptr, Location))
    fun get_Location(Location: CValuesRef<*>?): Int = memScoped { get_Location(Location?.getPointer(this)) }
    fun get_IsSaved(IsSaved: CPointer<*>?): Int = checkHresult(abiDocument_16(ptr, IsSaved))
    fun get_IsSaved(IsSaved: CValuesRef<*>?): Int = memScoped { get_IsSaved(IsSaved?.getPointer(this)) }
    fun get_Mode(Mode: CPointer<*>?): Int = checkHresult(abiDocument_17(ptr, Mode))
    fun get_Mode(Mode: CValuesRef<*>?): Int = memScoped { get_Mode(Mode?.getPointer(this)) }
    fun put_Mode(Mode: Int): Int = checkHresult(abiDocument_18(ptr, Mode))
    fun get_RootNode(Node: CPointer<*>?): Int = checkHresult(abiDocument_19(ptr, Node))
    fun get_RootNode(Node: CValuesRef<*>?): Int = memScoped { get_RootNode(Node?.getPointer(this)) }
    fun get_ScopeNamespace(ScopeNamespace: CPointer<*>?): Int = checkHresult(abiDocument_20(ptr, ScopeNamespace))
    fun get_ScopeNamespace(ScopeNamespace: CValuesRef<*>?): Int = memScoped { get_ScopeNamespace(ScopeNamespace?.getPointer(this)) }
    fun CreateProperties(Properties: CPointer<*>?): Int = checkHresult(abiDocument_21(ptr, Properties))
    fun CreateProperties(Properties: CValuesRef<*>?): Int = memScoped { CreateProperties(Properties?.getPointer(this)) }
    fun get_Application(Application: CPointer<*>?): Int = checkHresult(abiDocument_22(ptr, Application))
    fun get_Application(Application: CValuesRef<*>?): Int = memScoped { get_Application(Application?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x225120d6u, 0x1e0fu, 0x40a3u, 0x93fe1079e6a8017buL)
    }
}

interface DocumentImpl : windows.win32.system.com.IDispatchImpl {
    fun Save(): Int
    fun SaveAs(Filename: COpaquePointer?): Int
    fun Close(SaveChanges: Int): Int
    fun get_Views(Views: COpaquePointer?): Int
    fun get_SnapIns(SnapIns: COpaquePointer?): Int
    fun get_ActiveView(View: COpaquePointer?): Int
    fun get_Name(Name: COpaquePointer?): Int
    fun put_Name(Name: COpaquePointer?): Int
    fun get_Location(Location: COpaquePointer?): Int
    fun get_IsSaved(IsSaved: COpaquePointer?): Int
    fun get_Mode(Mode: COpaquePointer?): Int
    fun put_Mode(Mode: Int): Int
    fun get_RootNode(Node: COpaquePointer?): Int
    fun get_ScopeNamespace(ScopeNamespace: COpaquePointer?): Int
    fun CreateProperties(Properties: COpaquePointer?): Int
    fun get_Application(Application: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x225120d6u, 0x1e0fu, 0x40a3u, 0x93fe1079e6a8017buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x225120d6u, 0x1e0fu, 0x40a3u, 0x93fe1079e6a8017buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as DocumentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as DocumentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as DocumentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as DocumentImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).SaveAs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as DocumentImpl).Close(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).get_Views(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).get_SnapIns(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).get_ActiveView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).put_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).get_Location(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).get_IsSaved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).get_Mode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as DocumentImpl).put_Mode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).get_RootNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).get_ScopeNamespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).CreateProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as DocumentImpl).get_Application(a0) } },
            ))
        }
    }
}

private fun abiExtension_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiExtension_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiExtension_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiExtension_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiExtension_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiExtension_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiExtension_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class Extension(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiExtension_7(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun get_Vendor(Vendor: CPointer<*>?): Int = checkHresult(abiExtension_8(ptr, Vendor))
    fun get_Vendor(Vendor: CValuesRef<*>?): Int = memScoped { get_Vendor(Vendor?.getPointer(this)) }
    fun get_Version(Version: CPointer<*>?): Int = checkHresult(abiExtension_9(ptr, Version))
    fun get_Version(Version: CValuesRef<*>?): Int = memScoped { get_Version(Version?.getPointer(this)) }
    fun get_Extensions(Extensions: CPointer<*>?): Int = checkHresult(abiExtension_10(ptr, Extensions))
    fun get_Extensions(Extensions: CValuesRef<*>?): Int = memScoped { get_Extensions(Extensions?.getPointer(this)) }
    fun get_SnapinCLSID(SnapinCLSID: CPointer<*>?): Int = checkHresult(abiExtension_11(ptr, SnapinCLSID))
    fun get_SnapinCLSID(SnapinCLSID: CValuesRef<*>?): Int = memScoped { get_SnapinCLSID(SnapinCLSID?.getPointer(this)) }
    fun EnableAllExtensions(Enable: Int): Int = checkHresult(abiExtension_12(ptr, Enable))
    fun Enable(Enable: Int): Int = checkHresult(abiExtension_13(ptr, Enable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad4d6ca6u, 0x912fu, 0x409bu, 0xa26e7fd234aef542uL)
    }
}

interface ExtensionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(Name: COpaquePointer?): Int
    fun get_Vendor(Vendor: COpaquePointer?): Int
    fun get_Version(Version: COpaquePointer?): Int
    fun get_Extensions(Extensions: COpaquePointer?): Int
    fun get_SnapinCLSID(SnapinCLSID: COpaquePointer?): Int
    fun EnableAllExtensions(Enable: Int): Int
    fun Enable(Enable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad4d6ca6u, 0x912fu, 0x409bu, 0xa26e7fd234aef542uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad4d6ca6u, 0x912fu, 0x409bu, 0xa26e7fd234aef542uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ExtensionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ExtensionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ExtensionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ExtensionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ExtensionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ExtensionImpl).get_Vendor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ExtensionImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ExtensionImpl).get_Extensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ExtensionImpl).get_SnapinCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ExtensionImpl).EnableAllExtensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ExtensionImpl).Enable(a0) } },
            ))
        }
    }
}

private fun abiExtensions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiExtensions_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiExtensions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class Extensions(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiExtensions_7(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Item(Index: Int, Extension: CPointer<*>?): Int = checkHresult(abiExtensions_8(ptr, Index, Extension))
    fun Item(Index: Int, Extension: CValuesRef<*>?): Int = memScoped { Item(Index, Extension?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiExtensions_9(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82dbea43u, 0x8ca4u, 0x44bcu, 0xa2cad18741059ec8uL)
    }
}

interface ExtensionsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Item(Index: Int, Extension: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x82dbea43u, 0x8ca4u, 0x44bcu, 0xa2cad18741059ec8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x82dbea43u, 0x8ca4u, 0x44bcu, 0xa2cad18741059ec8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ExtensionsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ExtensionsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ExtensionsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ExtensionsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ExtensionsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ExtensionsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ExtensionsImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiFrame_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiFrame_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiFrame_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiFrame_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiFrame_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiFrame_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiFrame_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiFrame_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiFrame_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiFrame_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiFrame_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class Frame(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Maximize(): Int = checkHresult(abiFrame_7(ptr))
    fun Minimize(): Int = checkHresult(abiFrame_8(ptr))
    fun Restore(): Int = checkHresult(abiFrame_9(ptr))
    fun get_Top(Top: CPointer<*>?): Int = checkHresult(abiFrame_10(ptr, Top))
    fun get_Top(Top: CValuesRef<*>?): Int = memScoped { get_Top(Top?.getPointer(this)) }
    fun put_Top(top: Int): Int = checkHresult(abiFrame_11(ptr, top))
    fun get_Bottom(Bottom: CPointer<*>?): Int = checkHresult(abiFrame_12(ptr, Bottom))
    fun get_Bottom(Bottom: CValuesRef<*>?): Int = memScoped { get_Bottom(Bottom?.getPointer(this)) }
    fun put_Bottom(bottom: Int): Int = checkHresult(abiFrame_13(ptr, bottom))
    fun get_Left(Left: CPointer<*>?): Int = checkHresult(abiFrame_14(ptr, Left))
    fun get_Left(Left: CValuesRef<*>?): Int = memScoped { get_Left(Left?.getPointer(this)) }
    fun put_Left(left: Int): Int = checkHresult(abiFrame_15(ptr, left))
    fun get_Right(Right: CPointer<*>?): Int = checkHresult(abiFrame_16(ptr, Right))
    fun get_Right(Right: CValuesRef<*>?): Int = memScoped { get_Right(Right?.getPointer(this)) }
    fun put_Right(right: Int): Int = checkHresult(abiFrame_17(ptr, right))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5e2d970u, 0x5bb3u, 0x4306u, 0x8804b0968a31c8e6uL)
    }
}

interface FrameImpl : windows.win32.system.com.IDispatchImpl {
    fun Maximize(): Int
    fun Minimize(): Int
    fun Restore(): Int
    fun get_Top(Top: COpaquePointer?): Int
    fun put_Top(top: Int): Int
    fun get_Bottom(Bottom: COpaquePointer?): Int
    fun put_Bottom(bottom: Int): Int
    fun get_Left(Left: COpaquePointer?): Int
    fun put_Left(left: Int): Int
    fun get_Right(Right: COpaquePointer?): Int
    fun put_Right(right: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5e2d970u, 0x5bb3u, 0x4306u, 0x8804b0968a31c8e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe5e2d970u, 0x5bb3u, 0x4306u, 0x8804b0968a31c8e6uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as FrameImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as FrameImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as FrameImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as FrameImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as FrameImpl).Maximize() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as FrameImpl).Minimize() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as FrameImpl).Restore() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as FrameImpl).get_Top(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as FrameImpl).put_Top(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as FrameImpl).get_Bottom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as FrameImpl).put_Bottom(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as FrameImpl).get_Left(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as FrameImpl).put_Left(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as FrameImpl).get_Right(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as FrameImpl).put_Right(a0) } },
            ))
        }
    }
}

private fun abiIColumnData_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIColumnData_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIColumnData_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIColumnData_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IColumnData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetColumnConfigData(pColID: CPointer<*>?, pColSetData: CPointer<*>?): Int = checkHresult(abiIColumnData_3(ptr, pColID, pColSetData))
    fun SetColumnConfigData(pColID: CValuesRef<*>?, pColSetData: CValuesRef<*>?): Int = memScoped { SetColumnConfigData(pColID?.getPointer(this), pColSetData?.getPointer(this)) }
    fun GetColumnConfigData(pColID: CPointer<*>?, ppColSetData: CPointer<*>?): Int = checkHresult(abiIColumnData_4(ptr, pColID, ppColSetData))
    fun GetColumnConfigData(pColID: CValuesRef<*>?, ppColSetData: CValuesRef<*>?): Int = memScoped { GetColumnConfigData(pColID?.getPointer(this), ppColSetData?.getPointer(this)) }
    fun SetColumnSortData(pColID: CPointer<*>?, pColSortData: CPointer<*>?): Int = checkHresult(abiIColumnData_5(ptr, pColID, pColSortData))
    fun SetColumnSortData(pColID: CValuesRef<*>?, pColSortData: CValuesRef<*>?): Int = memScoped { SetColumnSortData(pColID?.getPointer(this), pColSortData?.getPointer(this)) }
    fun GetColumnSortData(pColID: CPointer<*>?, ppColSortData: CPointer<*>?): Int = checkHresult(abiIColumnData_6(ptr, pColID, ppColSortData))
    fun GetColumnSortData(pColID: CValuesRef<*>?, ppColSortData: CValuesRef<*>?): Int = memScoped { GetColumnSortData(pColID?.getPointer(this), ppColSortData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x547c1354u, 0x24du, 0x11d3u, 0xa70700c04f8ef4cbuL)
    }
}

interface IColumnDataImpl {
    fun SetColumnConfigData(pColID: COpaquePointer?, pColSetData: COpaquePointer?): Int
    fun GetColumnConfigData(pColID: COpaquePointer?, ppColSetData: COpaquePointer?): Int
    fun SetColumnSortData(pColID: COpaquePointer?, pColSortData: COpaquePointer?): Int
    fun GetColumnSortData(pColID: COpaquePointer?, ppColSortData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x547c1354u, 0x24du, 0x11d3u, 0xa70700c04f8ef4cbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x547c1354u, 0x24du, 0x11d3u, 0xa70700c04f8ef4cbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IColumnDataImpl).SetColumnConfigData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IColumnDataImpl).GetColumnConfigData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IColumnDataImpl).SetColumnSortData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IColumnDataImpl).GetColumnSortData(a0, a1) } },
            ))
        }
    }
}

private fun abiIComponent_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComponent_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long, a3: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiIComponent_5(self: COpaquePointer?, a0: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIComponent_6(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIComponent_7_62427(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIComponent_8_62428(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComponent_9_62429(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IComponent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(lpConsole: CPointer<*>?): Int = checkHresult(abiIComponent_3(ptr, lpConsole))
    fun Initialize(lpConsole: CValuesRef<*>?): Int = memScoped { Initialize(lpConsole?.getPointer(this)) }
    fun Notify(lpDataObject: CPointer<*>?, event: Int, arg: Long, param3: Long): Int = checkHresult(abiIComponent_4(ptr, lpDataObject, event, arg, param3))
    fun Notify(lpDataObject: CValuesRef<*>?, event: Int, arg: Long, param3: Long): Int = memScoped { Notify(lpDataObject?.getPointer(this), event, arg, param3) }
    fun Destroy(cookie: Long): Int = checkHresult(abiIComponent_5(ptr, cookie))
    fun QueryDataObject(cookie: Long, type: Int, ppDataObject: CPointer<*>?): Int = checkHresult(abiIComponent_6(ptr, cookie, type, ppDataObject))
    fun QueryDataObject(cookie: Long, type: Int, ppDataObject: CValuesRef<*>?): Int = memScoped { QueryDataObject(cookie, type, ppDataObject?.getPointer(this)) }
    fun GetResultViewType(cookie: Long, ppViewType: CPointer<*>?, pViewOptions: CPointer<*>?): Int = checkHresult(abiIComponent_7_62427(ptr, cookie, ppViewType, pViewOptions))
    fun GetResultViewType(cookie: Long, ppViewType: CValuesRef<*>?, pViewOptions: CValuesRef<*>?): Int = memScoped { GetResultViewType(cookie, ppViewType?.getPointer(this), pViewOptions?.getPointer(this)) }
    fun GetDisplayInfo(pResultDataItem: CPointer<*>?): Int = checkHresult(abiIComponent_8_62428(ptr, pResultDataItem))
    fun GetDisplayInfo(pResultDataItem: CValuesRef<*>?): Int = memScoped { GetDisplayInfo(pResultDataItem?.getPointer(this)) }
    fun CompareObjects(lpDataObjectA: CPointer<*>?, lpDataObjectB: CPointer<*>?): Int = checkHresult(abiIComponent_9_62429(ptr, lpDataObjectA, lpDataObjectB))
    fun CompareObjects(lpDataObjectA: CValuesRef<*>?, lpDataObjectB: CValuesRef<*>?): Int = memScoped { CompareObjects(lpDataObjectA?.getPointer(this), lpDataObjectB?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb2u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)
    }
}

interface IComponentImpl {
    fun Initialize(lpConsole: COpaquePointer?): Int
    fun Notify(lpDataObject: COpaquePointer?, event: Int, arg: Long, param3: Long): Int
    fun Destroy(cookie: Long): Int
    fun QueryDataObject(cookie: Long, type: Int, ppDataObject: COpaquePointer?): Int
    fun GetResultViewType(cookie: Long, ppViewType: COpaquePointer?, pViewOptions: COpaquePointer?): Int
    fun GetDisplayInfo(pResultDataItem: COpaquePointer?): Int
    fun CompareObjects(lpDataObjectA: COpaquePointer?, lpDataObjectB: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb2u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43136eb2u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Long, a3: Long -> implemented(self) { (it as IComponentImpl).Notify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IComponentImpl).Destroy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IComponentImpl).QueryDataObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IComponentImpl).GetResultViewType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentImpl).GetDisplayInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComponentImpl).CompareObjects(a0, a1) } },
            ))
        }
    }
}

private fun abiIComponent2_10(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIComponent2_11(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIComponent2_12(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IComponent2(ptr: COpaquePointer) : IComponent(ptr) {
    fun QueryDispatch(cookie: Long, type: Int, ppDispatch: CPointer<*>?): Int = checkHresult(abiIComponent2_10(ptr, cookie, type, ppDispatch))
    fun QueryDispatch(cookie: Long, type: Int, ppDispatch: CValuesRef<*>?): Int = memScoped { QueryDispatch(cookie, type, ppDispatch?.getPointer(this)) }
    fun GetResultViewType2(cookie: Long, pResultViewType: CPointer<*>?): Int = checkHresult(abiIComponent2_11(ptr, cookie, pResultViewType))
    fun GetResultViewType2(cookie: Long, pResultViewType: CValuesRef<*>?): Int = memScoped { GetResultViewType2(cookie, pResultViewType?.getPointer(this)) }
    fun RestoreResultView(cookie: Long, pResultViewType: CPointer<*>?): Int = checkHresult(abiIComponent2_12(ptr, cookie, pResultViewType))
    fun RestoreResultView(cookie: Long, pResultViewType: CValuesRef<*>?): Int = memScoped { RestoreResultView(cookie, pResultViewType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79a2d615u, 0x4a10u, 0x4ed4u, 0x8c658633f9335095uL)
    }
}

interface IComponent2Impl : IComponentImpl {
    fun QueryDispatch(cookie: Long, type: Int, ppDispatch: COpaquePointer?): Int
    fun GetResultViewType2(cookie: Long, pResultViewType: COpaquePointer?): Int
    fun RestoreResultView(cookie: Long, pResultViewType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79a2d615u, 0x4a10u, 0x4ed4u, 0x8c658633f9335095uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79a2d615u, 0x4a10u, 0x4ed4u, 0x8c658633f9335095uL), guidOf(0x43136eb2u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponent2Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Long, a3: Long -> implemented(self) { (it as IComponent2Impl).Notify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IComponent2Impl).Destroy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IComponent2Impl).QueryDataObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IComponent2Impl).GetResultViewType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponent2Impl).GetDisplayInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComponent2Impl).CompareObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IComponent2Impl).QueryDispatch(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IComponent2Impl).GetResultViewType2(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IComponent2Impl).RestoreResultView(a0, a1) } },
            ))
        }
    }
}

private fun abiIComponentData_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComponentData_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComponentData_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long, a3: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiIComponentData_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIComponentData_7(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIComponentData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIComponentData_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IComponentData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pUnknown: CPointer<*>?): Int = checkHresult(abiIComponentData_3(ptr, pUnknown))
    fun Initialize(pUnknown: CValuesRef<*>?): Int = memScoped { Initialize(pUnknown?.getPointer(this)) }
    fun CreateComponent(ppComponent: CPointer<*>?): Int = checkHresult(abiIComponentData_4(ptr, ppComponent))
    fun CreateComponent(ppComponent: CValuesRef<*>?): Int = memScoped { CreateComponent(ppComponent?.getPointer(this)) }
    fun Notify(lpDataObject: CPointer<*>?, event: Int, arg: Long, param3: Long): Int = checkHresult(abiIComponentData_5(ptr, lpDataObject, event, arg, param3))
    fun Notify(lpDataObject: CValuesRef<*>?, event: Int, arg: Long, param3: Long): Int = memScoped { Notify(lpDataObject?.getPointer(this), event, arg, param3) }
    fun Destroy(): Int = checkHresult(abiIComponentData_6(ptr))
    fun QueryDataObject(cookie: Long, type: Int, ppDataObject: CPointer<*>?): Int = checkHresult(abiIComponentData_7(ptr, cookie, type, ppDataObject))
    fun QueryDataObject(cookie: Long, type: Int, ppDataObject: CValuesRef<*>?): Int = memScoped { QueryDataObject(cookie, type, ppDataObject?.getPointer(this)) }
    fun GetDisplayInfo(pScopeDataItem: CPointer<*>?): Int = checkHresult(abiIComponentData_8(ptr, pScopeDataItem))
    fun GetDisplayInfo(pScopeDataItem: CValuesRef<*>?): Int = memScoped { GetDisplayInfo(pScopeDataItem?.getPointer(this)) }
    fun CompareObjects(lpDataObjectA: CPointer<*>?, lpDataObjectB: CPointer<*>?): Int = checkHresult(abiIComponentData_9(ptr, lpDataObjectA, lpDataObjectB))
    fun CompareObjects(lpDataObjectA: CValuesRef<*>?, lpDataObjectB: CValuesRef<*>?): Int = memScoped { CompareObjects(lpDataObjectA?.getPointer(this), lpDataObjectB?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x955ab28au, 0x5218u, 0x11d0u, 0xa98500c04fd8d565uL)
    }
}

interface IComponentDataImpl {
    fun Initialize(pUnknown: COpaquePointer?): Int
    fun CreateComponent(ppComponent: COpaquePointer?): Int
    fun Notify(lpDataObject: COpaquePointer?, event: Int, arg: Long, param3: Long): Int
    fun Destroy(): Int
    fun QueryDataObject(cookie: Long, type: Int, ppDataObject: COpaquePointer?): Int
    fun GetDisplayInfo(pScopeDataItem: COpaquePointer?): Int
    fun CompareObjects(lpDataObjectA: COpaquePointer?, lpDataObjectB: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x955ab28au, 0x5218u, 0x11d0u, 0xa98500c04fd8d565uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x955ab28au, 0x5218u, 0x11d0u, 0xa98500c04fd8d565uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentDataImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentDataImpl).CreateComponent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Long, a3: Long -> implemented(self) { (it as IComponentDataImpl).Notify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IComponentDataImpl).Destroy() } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IComponentDataImpl).QueryDataObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentDataImpl).GetDisplayInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComponentDataImpl).CompareObjects(a0, a1) } },
            ))
        }
    }
}

private fun abiIComponentData2_10(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IComponentData2(ptr: COpaquePointer) : IComponentData(ptr) {
    fun QueryDispatch(cookie: Long, type: Int, ppDispatch: CPointer<*>?): Int = checkHresult(abiIComponentData2_10(ptr, cookie, type, ppDispatch))
    fun QueryDispatch(cookie: Long, type: Int, ppDispatch: CValuesRef<*>?): Int = memScoped { QueryDispatch(cookie, type, ppDispatch?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcca0f2d2u, 0x82deu, 0x41b5u, 0xbf473b2076273d5cuL)
    }
}

interface IComponentData2Impl : IComponentDataImpl {
    fun QueryDispatch(cookie: Long, type: Int, ppDispatch: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcca0f2d2u, 0x82deu, 0x41b5u, 0xbf473b2076273d5cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcca0f2d2u, 0x82deu, 0x41b5u, 0xbf473b2076273d5cuL), guidOf(0x955ab28au, 0x5218u, 0x11d0u, 0xa98500c04fd8d565uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentData2Impl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentData2Impl).CreateComponent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Long, a3: Long -> implemented(self) { (it as IComponentData2Impl).Notify(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IComponentData2Impl).Destroy() } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IComponentData2Impl).QueryDataObject(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IComponentData2Impl).GetDisplayInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IComponentData2Impl).CompareObjects(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IComponentData2Impl).QueryDispatch(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIConsole_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConsole_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConsole_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConsole_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConsole_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConsole_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIConsole_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIConsole_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConsole_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIConsole_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConsole_13(self: COpaquePointer?, a0: Long, a1: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IConsole(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetHeader(pHeader: CPointer<*>?): Int = checkHresult(abiIConsole_3(ptr, pHeader))
    fun SetHeader(pHeader: CValuesRef<*>?): Int = memScoped { SetHeader(pHeader?.getPointer(this)) }
    fun SetToolbar(pToolbar: CPointer<*>?): Int = checkHresult(abiIConsole_4(ptr, pToolbar))
    fun SetToolbar(pToolbar: CValuesRef<*>?): Int = memScoped { SetToolbar(pToolbar?.getPointer(this)) }
    fun QueryResultView(pUnknown: CPointer<*>?): Int = checkHresult(abiIConsole_5(ptr, pUnknown))
    fun QueryResultView(pUnknown: CValuesRef<*>?): Int = memScoped { QueryResultView(pUnknown?.getPointer(this)) }
    fun QueryScopeImageList(ppImageList: CPointer<*>?): Int = checkHresult(abiIConsole_6(ptr, ppImageList))
    fun QueryScopeImageList(ppImageList: CValuesRef<*>?): Int = memScoped { QueryScopeImageList(ppImageList?.getPointer(this)) }
    fun QueryResultImageList(ppImageList: CPointer<*>?): Int = checkHresult(abiIConsole_7(ptr, ppImageList))
    fun QueryResultImageList(ppImageList: CValuesRef<*>?): Int = memScoped { QueryResultImageList(ppImageList?.getPointer(this)) }
    fun UpdateAllViews(lpDataObject: CPointer<*>?, data: Long, hint: Long): Int = checkHresult(abiIConsole_8(ptr, lpDataObject, data, hint))
    fun UpdateAllViews(lpDataObject: CValuesRef<*>?, data: Long, hint: Long): Int = memScoped { UpdateAllViews(lpDataObject?.getPointer(this), data, hint) }
    fun MessageBox(lpszText: CPointer<*>?, lpszTitle: CPointer<*>?, fuStyle: UInt, piRetval: CPointer<*>?): Int = checkHresult(abiIConsole_9(ptr, lpszText, lpszTitle, fuStyle, piRetval))
    fun MessageBox(lpszText: CValuesRef<*>?, lpszTitle: CValuesRef<*>?, fuStyle: UInt, piRetval: CValuesRef<*>?): Int = memScoped { MessageBox(lpszText?.getPointer(this), lpszTitle?.getPointer(this), fuStyle, piRetval?.getPointer(this)) }
    fun QueryConsoleVerb(ppConsoleVerb: CPointer<*>?): Int = checkHresult(abiIConsole_10(ptr, ppConsoleVerb))
    fun QueryConsoleVerb(ppConsoleVerb: CValuesRef<*>?): Int = memScoped { QueryConsoleVerb(ppConsoleVerb?.getPointer(this)) }
    fun SelectScopeItem(hScopeItem: Long): Int = checkHresult(abiIConsole_11(ptr, hScopeItem))
    fun GetMainWindow(phwnd: CPointer<*>?): Int = checkHresult(abiIConsole_12(ptr, phwnd))
    fun GetMainWindow(phwnd: CValuesRef<*>?): Int = memScoped { GetMainWindow(phwnd?.getPointer(this)) }
    fun NewWindow(hScopeItem: Long, lOptions: UInt): Int = checkHresult(abiIConsole_13(ptr, hScopeItem, lOptions))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb1u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)
    }
}

interface IConsoleImpl {
    fun SetHeader(pHeader: COpaquePointer?): Int
    fun SetToolbar(pToolbar: COpaquePointer?): Int
    fun QueryResultView(pUnknown: COpaquePointer?): Int
    fun QueryScopeImageList(ppImageList: COpaquePointer?): Int
    fun QueryResultImageList(ppImageList: COpaquePointer?): Int
    fun UpdateAllViews(lpDataObject: COpaquePointer?, data: Long, hint: Long): Int
    fun MessageBox(lpszText: COpaquePointer?, lpszTitle: COpaquePointer?, fuStyle: UInt, piRetval: COpaquePointer?): Int
    fun QueryConsoleVerb(ppConsoleVerb: COpaquePointer?): Int
    fun SelectScopeItem(hScopeItem: Long): Int
    fun GetMainWindow(phwnd: COpaquePointer?): Int
    fun NewWindow(hScopeItem: Long, lOptions: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb1u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43136eb1u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleImpl).SetHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleImpl).SetToolbar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleImpl).QueryResultView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleImpl).QueryScopeImageList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleImpl).QueryResultImageList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: Long -> implemented(self) { (it as IConsoleImpl).UpdateAllViews(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IConsoleImpl).MessageBox(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleImpl).QueryConsoleVerb(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IConsoleImpl).SelectScopeItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleImpl).GetMainWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt -> implemented(self) { (it as IConsoleImpl).NewWindow(a0, a1) } },
            ))
        }
    }
}

private fun abiIConsole2_14(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIConsole2_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIConsole2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IConsole2(ptr: COpaquePointer) : IConsole(ptr) {
    fun Expand(hItem: Long, bExpand: Int): Int = checkHresult(abiIConsole2_14(ptr, hItem, bExpand))
    fun IsTaskpadViewPreferred(): Int = checkHresult(abiIConsole2_15(ptr))
    fun SetStatusText(pszStatusText: CPointer<*>?): Int = checkHresult(abiIConsole2_16(ptr, pszStatusText))
    fun SetStatusText(pszStatusText: CValuesRef<*>?): Int = memScoped { SetStatusText(pszStatusText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x103d842au, 0xaa63u, 0x11d1u, 0xa7e100c04fd8d565uL)
    }
}

interface IConsole2Impl : IConsoleImpl {
    fun Expand(hItem: Long, bExpand: Int): Int
    fun IsTaskpadViewPreferred(): Int
    fun SetStatusText(pszStatusText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x103d842au, 0xaa63u, 0x11d1u, 0xa7e100c04fd8d565uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x103d842au, 0xaa63u, 0x11d1u, 0xa7e100c04fd8d565uL), guidOf(0x43136eb1u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole2Impl).SetHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole2Impl).SetToolbar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole2Impl).QueryResultView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole2Impl).QueryScopeImageList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole2Impl).QueryResultImageList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: Long -> implemented(self) { (it as IConsole2Impl).UpdateAllViews(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IConsole2Impl).MessageBox(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole2Impl).QueryConsoleVerb(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IConsole2Impl).SelectScopeItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole2Impl).GetMainWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt -> implemented(self) { (it as IConsole2Impl).NewWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int -> implemented(self) { (it as IConsole2Impl).Expand(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IConsole2Impl).IsTaskpadViewPreferred() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole2Impl).SetStatusText(a0) } },
            ))
        }
    }
}

private fun abiIConsole3_17(self: COpaquePointer?, a0: Long): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

open class IConsole3(ptr: COpaquePointer) : IConsole2(ptr) {
    fun RenameScopeItem(hScopeItem: Long): Int = checkHresult(abiIConsole3_17(ptr, hScopeItem))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f85efdbu, 0xd0e1u, 0x498cu, 0x8d4ad010dfdd404fuL)
    }
}

interface IConsole3Impl : IConsole2Impl {
    fun RenameScopeItem(hScopeItem: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f85efdbu, 0xd0e1u, 0x498cu, 0x8d4ad010dfdd404fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f85efdbu, 0xd0e1u, 0x498cu, 0x8d4ad010dfdd404fuL), guidOf(0x103d842au, 0xaa63u, 0x11d1u, 0xa7e100c04fd8d565uL), guidOf(0x43136eb1u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole3Impl).SetHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole3Impl).SetToolbar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole3Impl).QueryResultView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole3Impl).QueryScopeImageList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole3Impl).QueryResultImageList(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: Long -> implemented(self) { (it as IConsole3Impl).UpdateAllViews(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IConsole3Impl).MessageBox(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole3Impl).QueryConsoleVerb(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IConsole3Impl).SelectScopeItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole3Impl).GetMainWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt -> implemented(self) { (it as IConsole3Impl).NewWindow(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int -> implemented(self) { (it as IConsole3Impl).Expand(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IConsole3Impl).IsTaskpadViewPreferred() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsole3Impl).SetStatusText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IConsole3Impl).RenameScopeItem(a0) } },
            ))
        }
    }
}

private fun abiIConsoleNameSpace_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConsoleNameSpace_4(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIConsoleNameSpace_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConsoleNameSpace_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConsoleNameSpace_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIConsoleNameSpace_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIConsoleNameSpace_9(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IConsoleNameSpace(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InsertItem(item: CPointer<*>?): Int = checkHresult(abiIConsoleNameSpace_3(ptr, item))
    fun InsertItem(item: CValuesRef<*>?): Int = memScoped { InsertItem(item?.getPointer(this)) }
    fun DeleteItem(hItem: Long, fDeleteThis: Int): Int = checkHresult(abiIConsoleNameSpace_4(ptr, hItem, fDeleteThis))
    fun SetItem(item: CPointer<*>?): Int = checkHresult(abiIConsoleNameSpace_5(ptr, item))
    fun SetItem(item: CValuesRef<*>?): Int = memScoped { SetItem(item?.getPointer(this)) }
    fun GetItem(item: CPointer<*>?): Int = checkHresult(abiIConsoleNameSpace_6(ptr, item))
    fun GetItem(item: CValuesRef<*>?): Int = memScoped { GetItem(item?.getPointer(this)) }
    fun GetChildItem(item: Long, pItemChild: CPointer<*>?, pCookie: CPointer<*>?): Int = checkHresult(abiIConsoleNameSpace_7(ptr, item, pItemChild, pCookie))
    fun GetChildItem(item: Long, pItemChild: CValuesRef<*>?, pCookie: CValuesRef<*>?): Int = memScoped { GetChildItem(item, pItemChild?.getPointer(this), pCookie?.getPointer(this)) }
    fun GetNextItem(item: Long, pItemNext: CPointer<*>?, pCookie: CPointer<*>?): Int = checkHresult(abiIConsoleNameSpace_8(ptr, item, pItemNext, pCookie))
    fun GetNextItem(item: Long, pItemNext: CValuesRef<*>?, pCookie: CValuesRef<*>?): Int = memScoped { GetNextItem(item, pItemNext?.getPointer(this), pCookie?.getPointer(this)) }
    fun GetParentItem(item: Long, pItemParent: CPointer<*>?, pCookie: CPointer<*>?): Int = checkHresult(abiIConsoleNameSpace_9(ptr, item, pItemParent, pCookie))
    fun GetParentItem(item: Long, pItemParent: CValuesRef<*>?, pCookie: CValuesRef<*>?): Int = memScoped { GetParentItem(item, pItemParent?.getPointer(this), pCookie?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbedeb620u, 0xf24du, 0x11cfu, 0x8afc00aa003ca9f6uL)
    }
}

interface IConsoleNameSpaceImpl {
    fun InsertItem(item: COpaquePointer?): Int
    fun DeleteItem(hItem: Long, fDeleteThis: Int): Int
    fun SetItem(item: COpaquePointer?): Int
    fun GetItem(item: COpaquePointer?): Int
    fun GetChildItem(item: Long, pItemChild: COpaquePointer?, pCookie: COpaquePointer?): Int
    fun GetNextItem(item: Long, pItemNext: COpaquePointer?, pCookie: COpaquePointer?): Int
    fun GetParentItem(item: Long, pItemParent: COpaquePointer?, pCookie: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbedeb620u, 0xf24du, 0x11cfu, 0x8afc00aa003ca9f6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbedeb620u, 0xf24du, 0x11cfu, 0x8afc00aa003ca9f6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpaceImpl).InsertItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int -> implemented(self) { (it as IConsoleNameSpaceImpl).DeleteItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpaceImpl).SetItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpaceImpl).GetItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpaceImpl).GetChildItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpaceImpl).GetNextItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpaceImpl).GetParentItem(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIConsoleNameSpace2_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIConsoleNameSpace2_11(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IConsoleNameSpace2(ptr: COpaquePointer) : IConsoleNameSpace(ptr) {
    fun Expand(hItem: Long): Int = checkHresult(abiIConsoleNameSpace2_10(ptr, hItem))
    fun AddExtension(hItem: Long, lpClsid: CPointer<*>?): Int = checkHresult(abiIConsoleNameSpace2_11(ptr, hItem, lpClsid))
    fun AddExtension(hItem: Long, lpClsid: CValuesRef<*>?): Int = memScoped { AddExtension(hItem, lpClsid?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x255f18ccu, 0x65dbu, 0x11d1u, 0xa7dc00c04fd8d565uL)
    }
}

interface IConsoleNameSpace2Impl : IConsoleNameSpaceImpl {
    fun Expand(hItem: Long): Int
    fun AddExtension(hItem: Long, lpClsid: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x255f18ccu, 0x65dbu, 0x11d1u, 0xa7dc00c04fd8d565uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x255f18ccu, 0x65dbu, 0x11d1u, 0xa7dc00c04fd8d565uL), guidOf(0xbedeb620u, 0xf24du, 0x11cfu, 0x8afc00aa003ca9f6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpace2Impl).InsertItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int -> implemented(self) { (it as IConsoleNameSpace2Impl).DeleteItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpace2Impl).SetItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpace2Impl).GetItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpace2Impl).GetChildItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpace2Impl).GetNextItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpace2Impl).GetParentItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IConsoleNameSpace2Impl).Expand(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IConsoleNameSpace2Impl).AddExtension(a0, a1) } },
            ))
        }
    }
}

private fun abiIConsolePower_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIConsolePower_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IConsolePower(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetExecutionState(dwAdd: UInt, dwRemove: UInt): Int = checkHresult(abiIConsolePower_3(ptr, dwAdd, dwRemove))
    fun ResetIdleTimer(dwFlags: UInt): Int = checkHresult(abiIConsolePower_4(ptr, dwFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cfbdd0eu, 0x62cau, 0x49ceu, 0xa3afdbb2de61b068uL)
    }
}

interface IConsolePowerImpl {
    fun SetExecutionState(dwAdd: UInt, dwRemove: UInt): Int
    fun ResetIdleTimer(dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cfbdd0eu, 0x62cau, 0x49ceu, 0xa3afdbb2de61b068uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1cfbdd0eu, 0x62cau, 0x49ceu, 0xa3afdbb2de61b068uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IConsolePowerImpl).SetExecutionState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IConsolePowerImpl).ResetIdleTimer(a0) } },
            ))
        }
    }
}

private fun abiIConsolePowerSink_3(self: COpaquePointer?, a0: UInt, a1: Long, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

open class IConsolePowerSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnPowerBroadcast(nEvent: UInt, lParam: Long, plReturn: CPointer<*>?): Int = checkHresult(abiIConsolePowerSink_3(ptr, nEvent, lParam, plReturn))
    fun OnPowerBroadcast(nEvent: UInt, lParam: Long, plReturn: CValuesRef<*>?): Int = memScoped { OnPowerBroadcast(nEvent, lParam, plReturn?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3333759fu, 0xfe4fu, 0x4975u, 0xb143fec0a5dd6d65uL)
    }
}

interface IConsolePowerSinkImpl {
    fun OnPowerBroadcast(nEvent: UInt, lParam: Long, plReturn: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3333759fu, 0xfe4fu, 0x4975u, 0xb143fec0a5dd6d65uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3333759fu, 0xfe4fu, 0x4975u, 0xb143fec0a5dd6d65uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as IConsolePowerSinkImpl).OnPowerBroadcast(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIConsoleVerb_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIConsoleVerb_4(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIConsoleVerb_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIConsoleVerb_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IConsoleVerb(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetVerbState(eCmdID: Int, nState: Int, pState: CPointer<*>?): Int = checkHresult(abiIConsoleVerb_3(ptr, eCmdID, nState, pState))
    fun GetVerbState(eCmdID: Int, nState: Int, pState: CValuesRef<*>?): Int = memScoped { GetVerbState(eCmdID, nState, pState?.getPointer(this)) }
    fun SetVerbState(eCmdID: Int, nState: Int, bState: Int): Int = checkHresult(abiIConsoleVerb_4(ptr, eCmdID, nState, bState))
    fun SetDefaultVerb(eCmdID: Int): Int = checkHresult(abiIConsoleVerb_5(ptr, eCmdID))
    fun GetDefaultVerb(peCmdID: CPointer<*>?): Int = checkHresult(abiIConsoleVerb_6(ptr, peCmdID))
    fun GetDefaultVerb(peCmdID: CValuesRef<*>?): Int = memScoped { GetDefaultVerb(peCmdID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe49f7a60u, 0x74afu, 0x11d0u, 0xa28600c04fd8fe93uL)
    }
}

interface IConsoleVerbImpl {
    fun GetVerbState(eCmdID: Int, nState: Int, pState: COpaquePointer?): Int
    fun SetVerbState(eCmdID: Int, nState: Int, bState: Int): Int
    fun SetDefaultVerb(eCmdID: Int): Int
    fun GetDefaultVerb(peCmdID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe49f7a60u, 0x74afu, 0x11d0u, 0xa28600c04fd8fe93uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe49f7a60u, 0x74afu, 0x11d0u, 0xa28600c04fd8fe93uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IConsoleVerbImpl).GetVerbState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as IConsoleVerbImpl).SetVerbState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IConsoleVerbImpl).SetDefaultVerb(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IConsoleVerbImpl).GetDefaultVerb(a0) } },
            ))
        }
    }
}

private fun abiIContextMenuCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContextMenuCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddItem(pItem: CPointer<*>?): Int = checkHresult(abiIContextMenuCallback_3(ptr, pItem))
    fun AddItem(pItem: CValuesRef<*>?): Int = memScoped { AddItem(pItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb7u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)
    }
}

interface IContextMenuCallbackImpl {
    fun AddItem(pItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb7u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43136eb7u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextMenuCallbackImpl).AddItem(a0) } },
            ))
        }
    }
}

private fun abiIContextMenuCallback2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContextMenuCallback2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddItem(pItem: CPointer<*>?): Int = checkHresult(abiIContextMenuCallback2_3(ptr, pItem))
    fun AddItem(pItem: CValuesRef<*>?): Int = memScoped { AddItem(pItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe178bc0eu, 0x2ed0u, 0x4b5eu, 0x809742c9087e8b33uL)
    }
}

interface IContextMenuCallback2Impl {
    fun AddItem(pItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe178bc0eu, 0x2ed0u, 0x4b5eu, 0x809742c9087e8b33uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe178bc0eu, 0x2ed0u, 0x4b5eu, 0x809742c9087e8b33uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextMenuCallback2Impl).AddItem(a0) } },
            ))
        }
    }
}

private fun abiIContextMenuProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContextMenuProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContextMenuProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContextMenuProvider_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

open class IContextMenuProvider(ptr: COpaquePointer) : IContextMenuCallback(ptr) {
    fun EmptyMenuList(): Int = checkHresult(abiIContextMenuProvider_4(ptr))
    fun AddPrimaryExtensionItems(piExtension: CPointer<*>?, piDataObject: CPointer<*>?): Int = checkHresult(abiIContextMenuProvider_5(ptr, piExtension, piDataObject))
    fun AddPrimaryExtensionItems(piExtension: CValuesRef<*>?, piDataObject: CValuesRef<*>?): Int = memScoped { AddPrimaryExtensionItems(piExtension?.getPointer(this), piDataObject?.getPointer(this)) }
    fun AddThirdPartyExtensionItems(piDataObject: CPointer<*>?): Int = checkHresult(abiIContextMenuProvider_6(ptr, piDataObject))
    fun AddThirdPartyExtensionItems(piDataObject: CValuesRef<*>?): Int = memScoped { AddThirdPartyExtensionItems(piDataObject?.getPointer(this)) }
    fun ShowContextMenu(hwndParent: CPointer<*>?, xPos: Int, yPos: Int, plSelected: CPointer<*>?): Int = checkHresult(abiIContextMenuProvider_7(ptr, hwndParent, xPos, yPos, plSelected))
    fun ShowContextMenu(hwndParent: CValuesRef<*>?, xPos: Int, yPos: Int, plSelected: CValuesRef<*>?): Int = memScoped { ShowContextMenu(hwndParent?.getPointer(this), xPos, yPos, plSelected?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb6u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)
    }
}

interface IContextMenuProviderImpl : IContextMenuCallbackImpl {
    fun EmptyMenuList(): Int
    fun AddPrimaryExtensionItems(piExtension: COpaquePointer?, piDataObject: COpaquePointer?): Int
    fun AddThirdPartyExtensionItems(piDataObject: COpaquePointer?): Int
    fun ShowContextMenu(hwndParent: COpaquePointer?, xPos: Int, yPos: Int, plSelected: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb6u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43136eb6u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL), guidOf(0x43136eb7u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextMenuProviderImpl).AddItem(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContextMenuProviderImpl).EmptyMenuList() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContextMenuProviderImpl).AddPrimaryExtensionItems(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContextMenuProviderImpl).AddThirdPartyExtensionItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IContextMenuProviderImpl).ShowContextMenu(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIControlbar_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIControlbar_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIControlbar_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IControlbar(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(nType: Int, pExtendControlbar: CPointer<*>?, ppUnknown: CPointer<*>?): Int = checkHresult(abiIControlbar_3(ptr, nType, pExtendControlbar, ppUnknown))
    fun Create(nType: Int, pExtendControlbar: CValuesRef<*>?, ppUnknown: CValuesRef<*>?): Int = memScoped { Create(nType, pExtendControlbar?.getPointer(this), ppUnknown?.getPointer(this)) }
    fun Attach(nType: Int, lpUnknown: CPointer<*>?): Int = checkHresult(abiIControlbar_4(ptr, nType, lpUnknown))
    fun Attach(nType: Int, lpUnknown: CValuesRef<*>?): Int = memScoped { Attach(nType, lpUnknown?.getPointer(this)) }
    fun Detach(lpUnknown: CPointer<*>?): Int = checkHresult(abiIControlbar_5(ptr, lpUnknown))
    fun Detach(lpUnknown: CValuesRef<*>?): Int = memScoped { Detach(lpUnknown?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69fb811eu, 0x6c1cu, 0x11d0u, 0xa2cb00c04fd909dduL)
    }
}

interface IControlbarImpl {
    fun Create(nType: Int, pExtendControlbar: COpaquePointer?, ppUnknown: COpaquePointer?): Int
    fun Attach(nType: Int, lpUnknown: COpaquePointer?): Int
    fun Detach(lpUnknown: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69fb811eu, 0x6c1cu, 0x11d0u, 0xa2cb00c04fd909dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x69fb811eu, 0x6c1cu, 0x11d0u, 0xa2cb00c04fd909dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IControlbarImpl).Create(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IControlbarImpl).Attach(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IControlbarImpl).Detach(a0) } },
            ))
        }
    }
}

private fun abiIDisplayHelp_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDisplayHelp(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ShowTopic(pszHelpTopic: CPointer<*>?): Int = checkHresult(abiIDisplayHelp_3(ptr, pszHelpTopic))
    fun ShowTopic(pszHelpTopic: CValuesRef<*>?): Int = memScoped { ShowTopic(pszHelpTopic?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc593830u, 0xb926u, 0x11d1u, 0x80630000f875a9ceuL)
    }
}

interface IDisplayHelpImpl {
    fun ShowTopic(pszHelpTopic: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc593830u, 0xb926u, 0x11d1u, 0x80630000f875a9ceuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcc593830u, 0xb926u, 0x11d1u, 0x80630000f875a9ceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDisplayHelpImpl).ShowTopic(a0) } },
            ))
        }
    }
}

private fun abiIEnumTASK_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumTASK_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumTASK_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumTASK_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumTASK(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumTASK_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumTASK_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumTASK_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumTASK_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x338698b1u, 0x5a02u, 0x11d1u, 0x9fec00600832db4auL)
    }
}

interface IEnumTASKImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x338698b1u, 0x5a02u, 0x11d1u, 0x9fec00600832db4auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x338698b1u, 0x5a02u, 0x11d1u, 0x9fec00600832db4auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumTASKImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumTASKImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumTASKImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumTASKImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIExtendContextMenu_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIExtendContextMenu_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IExtendContextMenu(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddMenuItems(piDataObject: CPointer<*>?, piCallback: CPointer<*>?, pInsertionAllowed: CPointer<*>?): Int = checkHresult(abiIExtendContextMenu_3(ptr, piDataObject, piCallback, pInsertionAllowed))
    fun AddMenuItems(piDataObject: CValuesRef<*>?, piCallback: CValuesRef<*>?, pInsertionAllowed: CValuesRef<*>?): Int = memScoped { AddMenuItems(piDataObject?.getPointer(this), piCallback?.getPointer(this), pInsertionAllowed?.getPointer(this)) }
    fun Command(lCommandID: Int, piDataObject: CPointer<*>?): Int = checkHresult(abiIExtendContextMenu_4(ptr, lCommandID, piDataObject))
    fun Command(lCommandID: Int, piDataObject: CValuesRef<*>?): Int = memScoped { Command(lCommandID, piDataObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f3b7a4fu, 0xcfacu, 0x11cfu, 0xb8e300c04fd8d5b0uL)
    }
}

interface IExtendContextMenuImpl {
    fun AddMenuItems(piDataObject: COpaquePointer?, piCallback: COpaquePointer?, pInsertionAllowed: COpaquePointer?): Int
    fun Command(lCommandID: Int, piDataObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f3b7a4fu, 0xcfacu, 0x11cfu, 0xb8e300c04fd8d5b0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f3b7a4fu, 0xcfacu, 0x11cfu, 0xb8e300c04fd8d5b0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IExtendContextMenuImpl).AddMenuItems(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IExtendContextMenuImpl).Command(a0, a1) } },
            ))
        }
    }
}

private fun abiIExtendControlbar_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIExtendControlbar_4(self: COpaquePointer?, a0: Int, a1: Long, a2: Long): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2)

open class IExtendControlbar(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetControlbar(pControlbar: CPointer<*>?): Int = checkHresult(abiIExtendControlbar_3(ptr, pControlbar))
    fun SetControlbar(pControlbar: CValuesRef<*>?): Int = memScoped { SetControlbar(pControlbar?.getPointer(this)) }
    fun ControlbarNotify(event: Int, arg: Long, param2: Long): Int = checkHresult(abiIExtendControlbar_4(ptr, event, arg, param2))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49506520u, 0x6f40u, 0x11d0u, 0xa98b00c04fd8d565uL)
    }
}

interface IExtendControlbarImpl {
    fun SetControlbar(pControlbar: COpaquePointer?): Int
    fun ControlbarNotify(event: Int, arg: Long, param2: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49506520u, 0x6f40u, 0x11d0u, 0xa98b00c04fd8d565uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x49506520u, 0x6f40u, 0x11d0u, 0xa98b00c04fd8d565uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExtendControlbarImpl).SetControlbar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Long, a2: Long -> implemented(self) { (it as IExtendControlbarImpl).ControlbarNotify(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIExtendPropertySheet_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIExtendPropertySheet_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IExtendPropertySheet(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePropertyPages(lpProvider: CPointer<*>?, handle: Long, lpIDataObject: CPointer<*>?): Int = checkHresult(abiIExtendPropertySheet_3(ptr, lpProvider, handle, lpIDataObject))
    fun CreatePropertyPages(lpProvider: CValuesRef<*>?, handle: Long, lpIDataObject: CValuesRef<*>?): Int = memScoped { CreatePropertyPages(lpProvider?.getPointer(this), handle, lpIDataObject?.getPointer(this)) }
    fun QueryPagesFor(lpDataObject: CPointer<*>?): Int = checkHresult(abiIExtendPropertySheet_4(ptr, lpDataObject))
    fun QueryPagesFor(lpDataObject: CValuesRef<*>?): Int = memScoped { QueryPagesFor(lpDataObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85de64dcu, 0xef21u, 0x11cfu, 0xa28500c04fd8dbe6uL)
    }
}

interface IExtendPropertySheetImpl {
    fun CreatePropertyPages(lpProvider: COpaquePointer?, handle: Long, lpIDataObject: COpaquePointer?): Int
    fun QueryPagesFor(lpDataObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85de64dcu, 0xef21u, 0x11cfu, 0xa28500c04fd8dbe6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85de64dcu, 0xef21u, 0x11cfu, 0xa28500c04fd8dbe6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as IExtendPropertySheetImpl).CreatePropertyPages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExtendPropertySheetImpl).QueryPagesFor(a0) } },
            ))
        }
    }
}

private fun abiIExtendPropertySheet2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

open class IExtendPropertySheet2(ptr: COpaquePointer) : IExtendPropertySheet(ptr) {
    fun GetWatermarks(lpIDataObject: CPointer<*>?, lphWatermark: CPointer<*>?, lphHeader: CPointer<*>?, lphPalette: CPointer<*>?, bStretch: CPointer<*>?): Int = checkHresult(abiIExtendPropertySheet2_5(ptr, lpIDataObject, lphWatermark, lphHeader, lphPalette, bStretch))
    fun GetWatermarks(lpIDataObject: CValuesRef<*>?, lphWatermark: CValuesRef<*>?, lphHeader: CValuesRef<*>?, lphPalette: CValuesRef<*>?, bStretch: CValuesRef<*>?): Int = memScoped { GetWatermarks(lpIDataObject?.getPointer(this), lphWatermark?.getPointer(this), lphHeader?.getPointer(this), lphPalette?.getPointer(this), bStretch?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7a87232u, 0x4a51u, 0x11d1u, 0xa7ea00c04fd909dduL)
    }
}

interface IExtendPropertySheet2Impl : IExtendPropertySheetImpl {
    fun GetWatermarks(lpIDataObject: COpaquePointer?, lphWatermark: COpaquePointer?, lphHeader: COpaquePointer?, lphPalette: COpaquePointer?, bStretch: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7a87232u, 0x4a51u, 0x11d1u, 0xa7ea00c04fd909dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb7a87232u, 0x4a51u, 0x11d1u, 0xa7ea00c04fd909dduL), guidOf(0x85de64dcu, 0xef21u, 0x11cfu, 0xa28500c04fd8dbe6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: COpaquePointer? -> implemented(self) { (it as IExtendPropertySheet2Impl).CreatePropertyPages(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IExtendPropertySheet2Impl).QueryPagesFor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IExtendPropertySheet2Impl).GetWatermarks(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIExtendTaskPad_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIExtendTaskPad_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIExtendTaskPad_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIExtendTaskPad_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIExtendTaskPad_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIExtendTaskPad_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IExtendTaskPad(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TaskNotify(pdo: CPointer<*>?, arg: CPointer<*>?, param2: CPointer<*>?): Int = checkHresult(abiIExtendTaskPad_3(ptr, pdo, arg, param2))
    fun TaskNotify(pdo: CValuesRef<*>?, arg: CValuesRef<*>?, param2: CValuesRef<*>?): Int = memScoped { TaskNotify(pdo?.getPointer(this), arg?.getPointer(this), param2?.getPointer(this)) }
    fun EnumTasks(pdo: CPointer<*>?, szTaskGroup: CPointer<*>?, ppEnumTASK: CPointer<*>?): Int = checkHresult(abiIExtendTaskPad_4(ptr, pdo, szTaskGroup, ppEnumTASK))
    fun EnumTasks(pdo: CValuesRef<*>?, szTaskGroup: CValuesRef<*>?, ppEnumTASK: CValuesRef<*>?): Int = memScoped { EnumTasks(pdo?.getPointer(this), szTaskGroup?.getPointer(this), ppEnumTASK?.getPointer(this)) }
    fun GetTitle(pszGroup: CPointer<*>?, pszTitle: CPointer<*>?): Int = checkHresult(abiIExtendTaskPad_5(ptr, pszGroup, pszTitle))
    fun GetTitle(pszGroup: CValuesRef<*>?, pszTitle: CValuesRef<*>?): Int = memScoped { GetTitle(pszGroup?.getPointer(this), pszTitle?.getPointer(this)) }
    fun GetDescriptiveText(pszGroup: CPointer<*>?, pszDescriptiveText: CPointer<*>?): Int = checkHresult(abiIExtendTaskPad_6(ptr, pszGroup, pszDescriptiveText))
    fun GetDescriptiveText(pszGroup: CValuesRef<*>?, pszDescriptiveText: CValuesRef<*>?): Int = memScoped { GetDescriptiveText(pszGroup?.getPointer(this), pszDescriptiveText?.getPointer(this)) }
    fun GetBackground(pszGroup: CPointer<*>?, pTDO: CPointer<*>?): Int = checkHresult(abiIExtendTaskPad_7(ptr, pszGroup, pTDO))
    fun GetBackground(pszGroup: CValuesRef<*>?, pTDO: CValuesRef<*>?): Int = memScoped { GetBackground(pszGroup?.getPointer(this), pTDO?.getPointer(this)) }
    fun GetListPadInfo(pszGroup: CPointer<*>?, lpListPadInfo: CPointer<*>?): Int = checkHresult(abiIExtendTaskPad_8(ptr, pszGroup, lpListPadInfo))
    fun GetListPadInfo(pszGroup: CValuesRef<*>?, lpListPadInfo: CValuesRef<*>?): Int = memScoped { GetListPadInfo(pszGroup?.getPointer(this), lpListPadInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dee6511u, 0x554du, 0x11d1u, 0x9fea00600832db4auL)
    }
}

interface IExtendTaskPadImpl {
    fun TaskNotify(pdo: COpaquePointer?, arg: COpaquePointer?, param2: COpaquePointer?): Int
    fun EnumTasks(pdo: COpaquePointer?, szTaskGroup: COpaquePointer?, ppEnumTASK: COpaquePointer?): Int
    fun GetTitle(pszGroup: COpaquePointer?, pszTitle: COpaquePointer?): Int
    fun GetDescriptiveText(pszGroup: COpaquePointer?, pszDescriptiveText: COpaquePointer?): Int
    fun GetBackground(pszGroup: COpaquePointer?, pTDO: COpaquePointer?): Int
    fun GetListPadInfo(pszGroup: COpaquePointer?, lpListPadInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dee6511u, 0x554du, 0x11d1u, 0x9fea00600832db4auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8dee6511u, 0x554du, 0x11d1u, 0x9fea00600832db4auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IExtendTaskPadImpl).TaskNotify(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IExtendTaskPadImpl).EnumTasks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IExtendTaskPadImpl).GetTitle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IExtendTaskPadImpl).GetDescriptiveText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IExtendTaskPadImpl).GetBackground(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IExtendTaskPadImpl).GetListPadInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIExtendView_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IExtendView(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetViews(pDataObject: CPointer<*>?, pViewExtensionCallback: CPointer<*>?): Int = checkHresult(abiIExtendView_3(ptr, pDataObject, pViewExtensionCallback))
    fun GetViews(pDataObject: CValuesRef<*>?, pViewExtensionCallback: CValuesRef<*>?): Int = memScoped { GetViews(pDataObject?.getPointer(this), pViewExtensionCallback?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89995ceeu, 0xd2edu, 0x4c0eu, 0xae5edf7e76f3fa53uL)
    }
}

interface IExtendViewImpl {
    fun GetViews(pDataObject: COpaquePointer?, pViewExtensionCallback: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89995ceeu, 0xd2edu, 0x4c0eu, 0xae5edf7e76f3fa53uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x89995ceeu, 0xd2edu, 0x4c0eu, 0xae5edf7e76f3fa53uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IExtendViewImpl).GetViews(a0, a1) } },
            ))
        }
    }
}

private fun abiIHeaderCtrl_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0, address(a1), a2, a3)

private fun abiIHeaderCtrl_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHeaderCtrl_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIHeaderCtrl_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIHeaderCtrl_7(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIHeaderCtrl_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IHeaderCtrl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InsertColumn(nCol: Int, title: CPointer<*>?, nFormat: Int, nWidth: Int): Int = checkHresult(abiIHeaderCtrl_3(ptr, nCol, title, nFormat, nWidth))
    fun InsertColumn(nCol: Int, title: CValuesRef<*>?, nFormat: Int, nWidth: Int): Int = memScoped { InsertColumn(nCol, title?.getPointer(this), nFormat, nWidth) }
    fun DeleteColumn(nCol: Int): Int = checkHresult(abiIHeaderCtrl_4(ptr, nCol))
    fun SetColumnText(nCol: Int, title: CPointer<*>?): Int = checkHresult(abiIHeaderCtrl_5(ptr, nCol, title))
    fun SetColumnText(nCol: Int, title: CValuesRef<*>?): Int = memScoped { SetColumnText(nCol, title?.getPointer(this)) }
    fun GetColumnText(nCol: Int, pText: CPointer<*>?): Int = checkHresult(abiIHeaderCtrl_6(ptr, nCol, pText))
    fun GetColumnText(nCol: Int, pText: CValuesRef<*>?): Int = memScoped { GetColumnText(nCol, pText?.getPointer(this)) }
    fun SetColumnWidth(nCol: Int, nWidth: Int): Int = checkHresult(abiIHeaderCtrl_7(ptr, nCol, nWidth))
    fun GetColumnWidth(nCol: Int, pWidth: CPointer<*>?): Int = checkHresult(abiIHeaderCtrl_8(ptr, nCol, pWidth))
    fun GetColumnWidth(nCol: Int, pWidth: CValuesRef<*>?): Int = memScoped { GetColumnWidth(nCol, pWidth?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb3u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)
    }
}

interface IHeaderCtrlImpl {
    fun InsertColumn(nCol: Int, title: COpaquePointer?, nFormat: Int, nWidth: Int): Int
    fun DeleteColumn(nCol: Int): Int
    fun SetColumnText(nCol: Int, title: COpaquePointer?): Int
    fun GetColumnText(nCol: Int, pText: COpaquePointer?): Int
    fun SetColumnWidth(nCol: Int, nWidth: Int): Int
    fun GetColumnWidth(nCol: Int, pWidth: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb3u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43136eb3u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as IHeaderCtrlImpl).InsertColumn(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IHeaderCtrlImpl).DeleteColumn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHeaderCtrlImpl).SetColumnText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHeaderCtrlImpl).GetColumnText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IHeaderCtrlImpl).SetColumnWidth(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHeaderCtrlImpl).GetColumnWidth(a0, a1) } },
            ))
        }
    }
}

private fun abiIHeaderCtrl2_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHeaderCtrl2_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIHeaderCtrl2_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IHeaderCtrl2(ptr: COpaquePointer) : IHeaderCtrl(ptr) {
    fun SetChangeTimeOut(uTimeout: UInt): Int = checkHresult(abiIHeaderCtrl2_9(ptr, uTimeout))
    fun SetColumnFilter(nColumn: UInt, dwType: UInt, pFilterData: CPointer<*>?): Int = checkHresult(abiIHeaderCtrl2_10(ptr, nColumn, dwType, pFilterData))
    fun SetColumnFilter(nColumn: UInt, dwType: UInt, pFilterData: CValuesRef<*>?): Int = memScoped { SetColumnFilter(nColumn, dwType, pFilterData?.getPointer(this)) }
    fun GetColumnFilter(nColumn: UInt, pdwType: CPointer<*>?, pFilterData: CPointer<*>?): Int = checkHresult(abiIHeaderCtrl2_11(ptr, nColumn, pdwType, pFilterData))
    fun GetColumnFilter(nColumn: UInt, pdwType: CValuesRef<*>?, pFilterData: CValuesRef<*>?): Int = memScoped { GetColumnFilter(nColumn, pdwType?.getPointer(this), pFilterData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9757abb8u, 0x1b32u, 0x11d1u, 0xa7ce00c04fd8d565uL)
    }
}

interface IHeaderCtrl2Impl : IHeaderCtrlImpl {
    fun SetChangeTimeOut(uTimeout: UInt): Int
    fun SetColumnFilter(nColumn: UInt, dwType: UInt, pFilterData: COpaquePointer?): Int
    fun GetColumnFilter(nColumn: UInt, pdwType: COpaquePointer?, pFilterData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9757abb8u, 0x1b32u, 0x11d1u, 0xa7ce00c04fd8d565uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9757abb8u, 0x1b32u, 0x11d1u, 0xa7ce00c04fd8d565uL), guidOf(0x43136eb3u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as IHeaderCtrl2Impl).InsertColumn(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IHeaderCtrl2Impl).DeleteColumn(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHeaderCtrl2Impl).SetColumnText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHeaderCtrl2Impl).GetColumnText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IHeaderCtrl2Impl).SetColumnWidth(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IHeaderCtrl2Impl).GetColumnWidth(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHeaderCtrl2Impl).SetChangeTimeOut(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IHeaderCtrl2Impl).SetColumnFilter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IHeaderCtrl2Impl).GetColumnFilter(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIImageList_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIImageList_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3.toInt())

open class IImageList(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ImageListSetIcon(pIcon: CPointer<*>?, nLoc: Int): Int = checkHresult(abiIImageList_3(ptr, pIcon, nLoc))
    fun ImageListSetIcon(pIcon: CValuesRef<*>?, nLoc: Int): Int = memScoped { ImageListSetIcon(pIcon?.getPointer(this), nLoc) }
    fun ImageListSetStrip(pBMapSm: CPointer<*>?, pBMapLg: CPointer<*>?, nStartLoc: Int, cMask: UInt): Int = checkHresult(abiIImageList_4(ptr, pBMapSm, pBMapLg, nStartLoc, cMask))
    fun ImageListSetStrip(pBMapSm: CValuesRef<*>?, pBMapLg: CValuesRef<*>?, nStartLoc: Int, cMask: UInt): Int = memScoped { ImageListSetStrip(pBMapSm?.getPointer(this), pBMapLg?.getPointer(this), nStartLoc, cMask) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb8u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)
    }
}

interface IImageListImpl {
    fun ImageListSetIcon(pIcon: COpaquePointer?, nLoc: Int): Int
    fun ImageListSetStrip(pBMapSm: COpaquePointer?, pBMapLg: COpaquePointer?, nStartLoc: Int, cMask: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb8u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43136eb8u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IImageListImpl).ImageListSetIcon(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: UInt -> implemented(self) { (it as IImageListImpl).ImageListSetStrip(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMMCVersionInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IMMCVersionInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMMCVersion(pVersionMajor: CPointer<*>?, pVersionMinor: CPointer<*>?): Int = checkHresult(abiIMMCVersionInfo_3(ptr, pVersionMajor, pVersionMinor))
    fun GetMMCVersion(pVersionMajor: CValuesRef<*>?, pVersionMinor: CValuesRef<*>?): Int = memScoped { GetMMCVersion(pVersionMajor?.getPointer(this), pVersionMinor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8d2c5feu, 0xcdcbu, 0x4b9du, 0xbde5a27343ff54bcuL)
    }
}

interface IMMCVersionInfoImpl {
    fun GetMMCVersion(pVersionMajor: COpaquePointer?, pVersionMinor: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8d2c5feu, 0xcdcbu, 0x4b9du, 0xbde5a27343ff54bcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8d2c5feu, 0xcdcbu, 0x4b9du, 0xbde5a27343ff54bcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMMCVersionInfoImpl).GetMMCVersion(a0, a1) } },
            ))
        }
    }
}

private fun abiIMenuButton_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIMenuButton_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIMenuButton_5(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

open class IMenuButton(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddButton(idCommand: Int, lpButtonText: CPointer<*>?, lpTooltipText: CPointer<*>?): Int = checkHresult(abiIMenuButton_3(ptr, idCommand, lpButtonText, lpTooltipText))
    fun AddButton(idCommand: Int, lpButtonText: CValuesRef<*>?, lpTooltipText: CValuesRef<*>?): Int = memScoped { AddButton(idCommand, lpButtonText?.getPointer(this), lpTooltipText?.getPointer(this)) }
    fun SetButton(idCommand: Int, lpButtonText: CPointer<*>?, lpTooltipText: CPointer<*>?): Int = checkHresult(abiIMenuButton_4(ptr, idCommand, lpButtonText, lpTooltipText))
    fun SetButton(idCommand: Int, lpButtonText: CValuesRef<*>?, lpTooltipText: CValuesRef<*>?): Int = memScoped { SetButton(idCommand, lpButtonText?.getPointer(this), lpTooltipText?.getPointer(this)) }
    fun SetButtonState(idCommand: Int, nState: Int, bState: Int): Int = checkHresult(abiIMenuButton_5(ptr, idCommand, nState, bState))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x951ed750u, 0xd080u, 0x11d0u, 0xb197000000000000uL)
    }
}

interface IMenuButtonImpl {
    fun AddButton(idCommand: Int, lpButtonText: COpaquePointer?, lpTooltipText: COpaquePointer?): Int
    fun SetButton(idCommand: Int, lpButtonText: COpaquePointer?, lpTooltipText: COpaquePointer?): Int
    fun SetButtonState(idCommand: Int, nState: Int, bState: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x951ed750u, 0xd080u, 0x11d0u, 0xb197000000000000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x951ed750u, 0xd080u, 0x11d0u, 0xb197000000000000uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMenuButtonImpl).AddButton(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMenuButtonImpl).SetButton(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as IMenuButtonImpl).SetButtonState(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMessageView_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageView_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMessageView_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMessageView_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMessageView(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetTitleText(pszTitleText: CPointer<*>?): Int = checkHresult(abiIMessageView_3(ptr, pszTitleText))
    fun SetTitleText(pszTitleText: CValuesRef<*>?): Int = memScoped { SetTitleText(pszTitleText?.getPointer(this)) }
    fun SetBodyText(pszBodyText: CPointer<*>?): Int = checkHresult(abiIMessageView_4(ptr, pszBodyText))
    fun SetBodyText(pszBodyText: CValuesRef<*>?): Int = memScoped { SetBodyText(pszBodyText?.getPointer(this)) }
    fun SetIcon(id: Int): Int = checkHresult(abiIMessageView_5(ptr, id))
    fun Clear(): Int = checkHresult(abiIMessageView_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80f94174u, 0xfcccu, 0x11d2u, 0xb99100c04f8ecd78uL)
    }
}

interface IMessageViewImpl {
    fun SetTitleText(pszTitleText: COpaquePointer?): Int
    fun SetBodyText(pszBodyText: COpaquePointer?): Int
    fun SetIcon(id: Int): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80f94174u, 0xfcccu, 0x11d2u, 0xb99100c04f8ecd78uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x80f94174u, 0xfcccu, 0x11d2u, 0xb99100c04f8ecd78uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageViewImpl).SetTitleText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMessageViewImpl).SetBodyText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMessageViewImpl).SetIcon(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMessageViewImpl).Clear() } },
            ))
        }
    }
}

private fun abiINodeProperties_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class INodeProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetProperty(pDataObject: CPointer<*>?, szPropertyName: CPointer<*>?, pbstrProperty: CPointer<*>?): Int = checkHresult(abiINodeProperties_3(ptr, pDataObject, szPropertyName, pbstrProperty))
    fun GetProperty(pDataObject: CValuesRef<*>?, szPropertyName: CValuesRef<*>?, pbstrProperty: CValuesRef<*>?): Int = memScoped { GetProperty(pDataObject?.getPointer(this), szPropertyName?.getPointer(this), pbstrProperty?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15bc4d24u, 0xa522u, 0x4406u, 0xaa550749537a6865uL)
    }
}

interface INodePropertiesImpl {
    fun GetProperty(pDataObject: COpaquePointer?, szPropertyName: COpaquePointer?, pbstrProperty: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15bc4d24u, 0xa522u, 0x4406u, 0xaa550749537a6865uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x15bc4d24u, 0xa522u, 0x4406u, 0xaa550749537a6865uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as INodePropertiesImpl).GetProperty(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPropertySheetCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPropertySheetCallback_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPropertySheetCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPage(hPage: CPointer<*>?): Int = checkHresult(abiIPropertySheetCallback_3(ptr, hPage))
    fun AddPage(hPage: CValuesRef<*>?): Int = memScoped { AddPage(hPage?.getPointer(this)) }
    fun RemovePage(hPage: CPointer<*>?): Int = checkHresult(abiIPropertySheetCallback_4(ptr, hPage))
    fun RemovePage(hPage: CValuesRef<*>?): Int = memScoped { RemovePage(hPage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85de64ddu, 0xef21u, 0x11cfu, 0xa28500c04fd8dbe6uL)
    }
}

interface IPropertySheetCallbackImpl {
    fun AddPage(hPage: COpaquePointer?): Int
    fun RemovePage(hPage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85de64ddu, 0xef21u, 0x11cfu, 0xa28500c04fd8dbe6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85de64ddu, 0xef21u, 0x11cfu, 0xa28500c04fd8dbe6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertySheetCallbackImpl).AddPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPropertySheetCallbackImpl).RemovePage(a0) } },
            ))
        }
    }
}

private fun abiIPropertySheetProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: Long, a3: CPointer<*>?, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), a4.toInt())

private fun abiIPropertySheetProvider_4(self: COpaquePointer?, a0: Long, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIPropertySheetProvider_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

private fun abiIPropertySheetProvider_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPropertySheetProvider_7(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

open class IPropertySheetProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePropertySheet(title: CPointer<*>?, type: UByte, cookie: Long, pIDataObjectm: CPointer<*>?, dwOptions: UInt): Int = checkHresult(abiIPropertySheetProvider_3(ptr, title, type, cookie, pIDataObjectm, dwOptions))
    fun CreatePropertySheet(title: CValuesRef<*>?, type: UByte, cookie: Long, pIDataObjectm: CValuesRef<*>?, dwOptions: UInt): Int = memScoped { CreatePropertySheet(title?.getPointer(this), type, cookie, pIDataObjectm?.getPointer(this), dwOptions) }
    fun FindPropertySheet(hItem: Long, lpComponent: CPointer<*>?, lpDataObject: CPointer<*>?): Int = checkHresult(abiIPropertySheetProvider_4(ptr, hItem, lpComponent, lpDataObject))
    fun FindPropertySheet(hItem: Long, lpComponent: CValuesRef<*>?, lpDataObject: CValuesRef<*>?): Int = memScoped { FindPropertySheet(hItem, lpComponent?.getPointer(this), lpDataObject?.getPointer(this)) }
    fun AddPrimaryPages(lpUnknown: CPointer<*>?, bCreateHandle: Int, hNotifyWindow: CPointer<*>?, bScopePane: Int): Int = checkHresult(abiIPropertySheetProvider_5(ptr, lpUnknown, bCreateHandle, hNotifyWindow, bScopePane))
    fun AddPrimaryPages(lpUnknown: CValuesRef<*>?, bCreateHandle: Int, hNotifyWindow: CValuesRef<*>?, bScopePane: Int): Int = memScoped { AddPrimaryPages(lpUnknown?.getPointer(this), bCreateHandle, hNotifyWindow?.getPointer(this), bScopePane) }
    fun AddExtensionPages(): Int = checkHresult(abiIPropertySheetProvider_6(ptr))
    fun Show(window: Long, page: Int): Int = checkHresult(abiIPropertySheetProvider_7(ptr, window, page))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85de64deu, 0xef21u, 0x11cfu, 0xa28500c04fd8dbe6uL)
    }
}

interface IPropertySheetProviderImpl {
    fun CreatePropertySheet(title: COpaquePointer?, type: UByte, cookie: Long, pIDataObjectm: COpaquePointer?, dwOptions: UInt): Int
    fun FindPropertySheet(hItem: Long, lpComponent: COpaquePointer?, lpDataObject: COpaquePointer?): Int
    fun AddPrimaryPages(lpUnknown: COpaquePointer?, bCreateHandle: Int, hNotifyWindow: COpaquePointer?, bScopePane: Int): Int
    fun AddExtensionPages(): Int
    fun Show(window: Long, page: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85de64deu, 0xef21u, 0x11cfu, 0xa28500c04fd8dbe6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85de64deu, 0xef21u, 0x11cfu, 0xa28500c04fd8dbe6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: Long, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IPropertySheetProviderImpl).CreatePropertySheet(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPropertySheetProviderImpl).FindPropertySheet(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as IPropertySheetProviderImpl).AddPrimaryPages(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPropertySheetProviderImpl).AddExtensionPages() } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int -> implemented(self) { (it as IPropertySheetProviderImpl).Show(a0, a1) } },
            ))
        }
    }
}

private fun abiIRequiredExtensions_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRequiredExtensions_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRequiredExtensions_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRequiredExtensions(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnableAllExtensions(): Int = checkHresult(abiIRequiredExtensions_3(ptr))
    fun GetFirstExtension(pExtCLSID: CPointer<*>?): Int = checkHresult(abiIRequiredExtensions_4(ptr, pExtCLSID))
    fun GetFirstExtension(pExtCLSID: CValuesRef<*>?): Int = memScoped { GetFirstExtension(pExtCLSID?.getPointer(this)) }
    fun GetNextExtension(pExtCLSID: CPointer<*>?): Int = checkHresult(abiIRequiredExtensions_5(ptr, pExtCLSID))
    fun GetNextExtension(pExtCLSID: CValuesRef<*>?): Int = memScoped { GetNextExtension(pExtCLSID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72782d7au, 0xa4a0u, 0x11d1u, 0xaf0f00c04fb6dd2cuL)
    }
}

interface IRequiredExtensionsImpl {
    fun EnableAllExtensions(): Int
    fun GetFirstExtension(pExtCLSID: COpaquePointer?): Int
    fun GetNextExtension(pExtCLSID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72782d7au, 0xa4a0u, 0x11d1u, 0xaf0f00c04fb6dd2cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72782d7au, 0xa4a0u, 0x11d1u, 0xaf0f00c04fb6dd2cuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRequiredExtensionsImpl).EnableAllExtensions() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRequiredExtensionsImpl).GetFirstExtension(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRequiredExtensionsImpl).GetNextExtension(a0) } },
            ))
        }
    }
}

private fun abiIResultData_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResultData_4(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIResultData_5(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIResultData_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIResultData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResultData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResultData_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResultData_10(self: COpaquePointer?, a0: Int, a1: Long, a2: UInt, a3: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0, a1, a2.toInt(), a3.toInt())

private fun abiIResultData_11(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIResultData_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIResultData_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResultData_14(self: COpaquePointer?, a0: Long): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIResultData_15(self: COpaquePointer?, a0: Int, a1: UInt, a2: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2)

private fun abiIResultData_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResultData_17(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IResultData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InsertItem(item: CPointer<*>?): Int = checkHresult(abiIResultData_3(ptr, item))
    fun InsertItem(item: CValuesRef<*>?): Int = memScoped { InsertItem(item?.getPointer(this)) }
    fun DeleteItem(itemID: Long, nCol: Int): Int = checkHresult(abiIResultData_4(ptr, itemID, nCol))
    fun FindItemByLParam(lParam: Long, pItemID: CPointer<*>?): Int = checkHresult(abiIResultData_5(ptr, lParam, pItemID))
    fun FindItemByLParam(lParam: Long, pItemID: CValuesRef<*>?): Int = memScoped { FindItemByLParam(lParam, pItemID?.getPointer(this)) }
    fun DeleteAllRsltItems(): Int = checkHresult(abiIResultData_6(ptr))
    fun SetItem(item: CPointer<*>?): Int = checkHresult(abiIResultData_7(ptr, item))
    fun SetItem(item: CValuesRef<*>?): Int = memScoped { SetItem(item?.getPointer(this)) }
    fun GetItem(item: CPointer<*>?): Int = checkHresult(abiIResultData_8(ptr, item))
    fun GetItem(item: CValuesRef<*>?): Int = memScoped { GetItem(item?.getPointer(this)) }
    fun GetNextItem(item: CPointer<*>?): Int = checkHresult(abiIResultData_9(ptr, item))
    fun GetNextItem(item: CValuesRef<*>?): Int = memScoped { GetNextItem(item?.getPointer(this)) }
    fun ModifyItemState(nIndex: Int, itemID: Long, uAdd: UInt, uRemove: UInt): Int = checkHresult(abiIResultData_10(ptr, nIndex, itemID, uAdd, uRemove))
    fun ModifyViewStyle(add: Int, remove: Int): Int = checkHresult(abiIResultData_11(ptr, add, remove))
    fun SetViewMode(lViewMode: Int): Int = checkHresult(abiIResultData_12(ptr, lViewMode))
    fun GetViewMode(lViewMode: CPointer<*>?): Int = checkHresult(abiIResultData_13(ptr, lViewMode))
    fun GetViewMode(lViewMode: CValuesRef<*>?): Int = memScoped { GetViewMode(lViewMode?.getPointer(this)) }
    fun UpdateItem(itemID: Long): Int = checkHresult(abiIResultData_14(ptr, itemID))
    fun Sort(nColumn: Int, dwSortOptions: UInt, lUserParam: Long): Int = checkHresult(abiIResultData_15(ptr, nColumn, dwSortOptions, lUserParam))
    fun SetDescBarText(DescText: CPointer<*>?): Int = checkHresult(abiIResultData_16(ptr, DescText))
    fun SetDescBarText(DescText: CValuesRef<*>?): Int = memScoped { SetDescBarText(DescText?.getPointer(this)) }
    fun SetItemCount(nItemCount: Int, dwOptions: UInt): Int = checkHresult(abiIResultData_17(ptr, nItemCount, dwOptions))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31da5fa0u, 0xe0ebu, 0x11cfu, 0x9f2100aa003ca9f6uL)
    }
}

interface IResultDataImpl {
    fun InsertItem(item: COpaquePointer?): Int
    fun DeleteItem(itemID: Long, nCol: Int): Int
    fun FindItemByLParam(lParam: Long, pItemID: COpaquePointer?): Int
    fun DeleteAllRsltItems(): Int
    fun SetItem(item: COpaquePointer?): Int
    fun GetItem(item: COpaquePointer?): Int
    fun GetNextItem(item: COpaquePointer?): Int
    fun ModifyItemState(nIndex: Int, itemID: Long, uAdd: UInt, uRemove: UInt): Int
    fun ModifyViewStyle(add: Int, remove: Int): Int
    fun SetViewMode(lViewMode: Int): Int
    fun GetViewMode(lViewMode: COpaquePointer?): Int
    fun UpdateItem(itemID: Long): Int
    fun Sort(nColumn: Int, dwSortOptions: UInt, lUserParam: Long): Int
    fun SetDescBarText(DescText: COpaquePointer?): Int
    fun SetItemCount(nItemCount: Int, dwOptions: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31da5fa0u, 0xe0ebu, 0x11cfu, 0x9f2100aa003ca9f6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x31da5fa0u, 0xe0ebu, 0x11cfu, 0x9f2100aa003ca9f6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultDataImpl).InsertItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int -> implemented(self) { (it as IResultDataImpl).DeleteItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IResultDataImpl).FindItemByLParam(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IResultDataImpl).DeleteAllRsltItems() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultDataImpl).SetItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultDataImpl).GetItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultDataImpl).GetNextItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Long, a2: UInt, a3: UInt -> implemented(self) { (it as IResultDataImpl).ModifyItemState(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IResultDataImpl).ModifyViewStyle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IResultDataImpl).SetViewMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultDataImpl).GetViewMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IResultDataImpl).UpdateItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Long -> implemented(self) { (it as IResultDataImpl).Sort(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultDataImpl).SetDescBarText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IResultDataImpl).SetItemCount(a0, a1) } },
            ))
        }
    }
}

private fun abiIResultData2_18(self: COpaquePointer?, a0: Long): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

open class IResultData2(ptr: COpaquePointer) : IResultData(ptr) {
    fun RenameResultItem(itemID: Long): Int = checkHresult(abiIResultData2_18(ptr, itemID))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf36e0ebu, 0xa7f1u, 0x4a81u, 0xbe5a9247f7de4b1buL)
    }
}

interface IResultData2Impl : IResultDataImpl {
    fun RenameResultItem(itemID: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf36e0ebu, 0xa7f1u, 0x4a81u, 0xbe5a9247f7de4b1buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf36e0ebu, 0xa7f1u, 0x4a81u, 0xbe5a9247f7de4b1buL), guidOf(0x31da5fa0u, 0xe0ebu, 0x11cfu, 0x9f2100aa003ca9f6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultData2Impl).InsertItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Int -> implemented(self) { (it as IResultData2Impl).DeleteItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long, a1: COpaquePointer? -> implemented(self) { (it as IResultData2Impl).FindItemByLParam(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IResultData2Impl).DeleteAllRsltItems() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultData2Impl).SetItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultData2Impl).GetItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultData2Impl).GetNextItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Long, a2: UInt, a3: UInt -> implemented(self) { (it as IResultData2Impl).ModifyItemState(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IResultData2Impl).ModifyViewStyle(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IResultData2Impl).SetViewMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultData2Impl).GetViewMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IResultData2Impl).UpdateItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Long -> implemented(self) { (it as IResultData2Impl).Sort(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IResultData2Impl).SetDescBarText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IResultData2Impl).SetItemCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IResultData2Impl).RenameResultItem(a0) } },
            ))
        }
    }
}

private fun abiIResultDataCompare_3(self: COpaquePointer?, a0: Long, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

open class IResultDataCompare(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Compare(lUserParam: Long, cookieA: Long, cookieB: Long, pnResult: CPointer<*>?): Int = checkHresult(abiIResultDataCompare_3(ptr, lUserParam, cookieA, cookieB, pnResult))
    fun Compare(lUserParam: Long, cookieA: Long, cookieB: Long, pnResult: CValuesRef<*>?): Int = memScoped { Compare(lUserParam, cookieA, cookieB, pnResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8315a52u, 0x7a1au, 0x11d0u, 0xa2d200c04fd909dduL)
    }
}

interface IResultDataCompareImpl {
    fun Compare(lUserParam: Long, cookieA: Long, cookieB: Long, pnResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8315a52u, 0x7a1au, 0x11d0u, 0xa2d200c04fd909dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe8315a52u, 0x7a1au, 0x11d0u, 0xa2d200c04fd909dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long, a1: Long, a2: Long, a3: COpaquePointer? -> implemented(self) { (it as IResultDataCompareImpl).Compare(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIResultDataCompareEx_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IResultDataCompareEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Compare(prdc: CPointer<*>?, pnResult: CPointer<*>?): Int = checkHresult(abiIResultDataCompareEx_3(ptr, prdc, pnResult))
    fun Compare(prdc: CValuesRef<*>?, pnResult: CValuesRef<*>?): Int = memScoped { Compare(prdc?.getPointer(this), pnResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96933476u, 0x251u, 0x11d3u, 0xaeb000c04f8ecd78uL)
    }
}

interface IResultDataCompareExImpl {
    fun Compare(prdc: COpaquePointer?, pnResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96933476u, 0x251u, 0x11d3u, 0xaeb000c04f8ecd78uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96933476u, 0x251u, 0x11d3u, 0xaeb000c04f8ecd78uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IResultDataCompareExImpl).Compare(a0, a1) } },
            ))
        }
    }
}

private fun abiIResultOwnerData_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIResultOwnerData_4(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIResultOwnerData_5(self: COpaquePointer?, a0: Int, a1: UInt, a2: Long): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2)

open class IResultOwnerData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindItem(pFindInfo: CPointer<*>?, pnFoundIndex: CPointer<*>?): Int = checkHresult(abiIResultOwnerData_3(ptr, pFindInfo, pnFoundIndex))
    fun FindItem(pFindInfo: CValuesRef<*>?, pnFoundIndex: CValuesRef<*>?): Int = memScoped { FindItem(pFindInfo?.getPointer(this), pnFoundIndex?.getPointer(this)) }
    fun CacheHint(nStartIndex: Int, nEndIndex: Int): Int = checkHresult(abiIResultOwnerData_4(ptr, nStartIndex, nEndIndex))
    fun SortItems(nColumn: Int, dwSortOptions: UInt, lUserParam: Long): Int = checkHresult(abiIResultOwnerData_5(ptr, nColumn, dwSortOptions, lUserParam))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cb396d8u, 0xea83u, 0x11d0u, 0xaef100c04fb6dd2cuL)
    }
}

interface IResultOwnerDataImpl {
    fun FindItem(pFindInfo: COpaquePointer?, pnFoundIndex: COpaquePointer?): Int
    fun CacheHint(nStartIndex: Int, nEndIndex: Int): Int
    fun SortItems(nColumn: Int, dwSortOptions: UInt, lUserParam: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cb396d8u, 0xea83u, 0x11d0u, 0xaef100c04fb6dd2cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9cb396d8u, 0xea83u, 0x11d0u, 0xaef100c04fb6dd2cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IResultOwnerDataImpl).FindItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IResultOwnerDataImpl).CacheHint(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: Long -> implemented(self) { (it as IResultOwnerDataImpl).SortItems(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISnapinAbout_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISnapinAbout_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISnapinAbout_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISnapinAbout_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISnapinAbout_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class ISnapinAbout(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSnapinDescription(lpDescription: CPointer<*>?): Int = checkHresult(abiISnapinAbout_3(ptr, lpDescription))
    fun GetSnapinDescription(lpDescription: CValuesRef<*>?): Int = memScoped { GetSnapinDescription(lpDescription?.getPointer(this)) }
    fun GetProvider(lpName: CPointer<*>?): Int = checkHresult(abiISnapinAbout_4(ptr, lpName))
    fun GetProvider(lpName: CValuesRef<*>?): Int = memScoped { GetProvider(lpName?.getPointer(this)) }
    fun GetSnapinVersion(lpVersion: CPointer<*>?): Int = checkHresult(abiISnapinAbout_5(ptr, lpVersion))
    fun GetSnapinVersion(lpVersion: CValuesRef<*>?): Int = memScoped { GetSnapinVersion(lpVersion?.getPointer(this)) }
    fun GetSnapinImage(hAppIcon: CPointer<*>?): Int = checkHresult(abiISnapinAbout_6(ptr, hAppIcon))
    fun GetSnapinImage(hAppIcon: CValuesRef<*>?): Int = memScoped { GetSnapinImage(hAppIcon?.getPointer(this)) }
    fun GetStaticFolderImage(hSmallImage: CPointer<*>?, hSmallImageOpen: CPointer<*>?, hLargeImage: CPointer<*>?, cMask: CPointer<*>?): Int = checkHresult(abiISnapinAbout_7(ptr, hSmallImage, hSmallImageOpen, hLargeImage, cMask))
    fun GetStaticFolderImage(hSmallImage: CValuesRef<*>?, hSmallImageOpen: CValuesRef<*>?, hLargeImage: CValuesRef<*>?, cMask: CValuesRef<*>?): Int = memScoped { GetStaticFolderImage(hSmallImage?.getPointer(this), hSmallImageOpen?.getPointer(this), hLargeImage?.getPointer(this), cMask?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1245208cu, 0xa151u, 0x11d0u, 0xa7d700c04fd909dduL)
    }
}

interface ISnapinAboutImpl {
    fun GetSnapinDescription(lpDescription: COpaquePointer?): Int
    fun GetProvider(lpName: COpaquePointer?): Int
    fun GetSnapinVersion(lpVersion: COpaquePointer?): Int
    fun GetSnapinImage(hAppIcon: COpaquePointer?): Int
    fun GetStaticFolderImage(hSmallImage: COpaquePointer?, hSmallImageOpen: COpaquePointer?, hLargeImage: COpaquePointer?, cMask: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1245208cu, 0xa151u, 0x11d0u, 0xa7d700c04fd909dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1245208cu, 0xa151u, 0x11d0u, 0xa7d700c04fd909dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISnapinAboutImpl).GetSnapinDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISnapinAboutImpl).GetProvider(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISnapinAboutImpl).GetSnapinVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISnapinAboutImpl).GetSnapinImage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISnapinAboutImpl).GetStaticFolderImage(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISnapinHelp_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISnapinHelp(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetHelpTopic(lpCompiledHelpFile: CPointer<*>?): Int = checkHresult(abiISnapinHelp_3(ptr, lpCompiledHelpFile))
    fun GetHelpTopic(lpCompiledHelpFile: CValuesRef<*>?): Int = memScoped { GetHelpTopic(lpCompiledHelpFile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6b15aceu, 0xdf59u, 0x11d0u, 0xa7dd00c04fd909dduL)
    }
}

interface ISnapinHelpImpl {
    fun GetHelpTopic(lpCompiledHelpFile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6b15aceu, 0xdf59u, 0x11d0u, 0xa7dd00c04fd909dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6b15aceu, 0xdf59u, 0x11d0u, 0xa7dd00c04fd909dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISnapinHelpImpl).GetHelpTopic(a0) } },
            ))
        }
    }
}

private fun abiISnapinHelp2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISnapinHelp2(ptr: COpaquePointer) : ISnapinHelp(ptr) {
    fun GetLinkedTopics(lpCompiledHelpFiles: CPointer<*>?): Int = checkHresult(abiISnapinHelp2_4(ptr, lpCompiledHelpFiles))
    fun GetLinkedTopics(lpCompiledHelpFiles: CValuesRef<*>?): Int = memScoped { GetLinkedTopics(lpCompiledHelpFiles?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4861a010u, 0x20f9u, 0x11d2u, 0xa51000c04fb6dd2cuL)
    }
}

interface ISnapinHelp2Impl : ISnapinHelpImpl {
    fun GetLinkedTopics(lpCompiledHelpFiles: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4861a010u, 0x20f9u, 0x11d2u, 0xa51000c04fb6dd2cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4861a010u, 0x20f9u, 0x11d2u, 0xa51000c04fb6dd2cuL), guidOf(0xa6b15aceu, 0xdf59u, 0x11d0u, 0xa7dd00c04fd909dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISnapinHelp2Impl).GetHelpTopic(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISnapinHelp2Impl).GetLinkedTopics(a0) } },
            ))
        }
    }
}

private fun abiISnapinProperties_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISnapinProperties_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISnapinProperties_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class ISnapinProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pProperties: CPointer<*>?): Int = checkHresult(abiISnapinProperties_3(ptr, pProperties))
    fun Initialize(pProperties: CValuesRef<*>?): Int = memScoped { Initialize(pProperties?.getPointer(this)) }
    fun QueryPropertyNames(pCallback: CPointer<*>?): Int = checkHresult(abiISnapinProperties_4(ptr, pCallback))
    fun QueryPropertyNames(pCallback: CValuesRef<*>?): Int = memScoped { QueryPropertyNames(pCallback?.getPointer(this)) }
    fun PropertiesChanged(cProperties: Int, pProperties: CPointer<*>?): Int = checkHresult(abiISnapinProperties_5(ptr, cProperties, pProperties))
    fun PropertiesChanged(cProperties: Int, pProperties: CValuesRef<*>?): Int = memScoped { PropertiesChanged(cProperties, pProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7889da9u, 0x4a02u, 0x4837u, 0xbf891a6f2a021010uL)
    }
}

interface ISnapinPropertiesImpl {
    fun Initialize(pProperties: COpaquePointer?): Int
    fun QueryPropertyNames(pCallback: COpaquePointer?): Int
    fun PropertiesChanged(cProperties: Int, pProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7889da9u, 0x4a02u, 0x4837u, 0xbf891a6f2a021010uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf7889da9u, 0x4a02u, 0x4837u, 0xbf891a6f2a021010uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISnapinPropertiesImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISnapinPropertiesImpl).QueryPropertyNames(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISnapinPropertiesImpl).PropertiesChanged(a0, a1) } },
            ))
        }
    }
}

private fun abiISnapinPropertiesCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class ISnapinPropertiesCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddPropertyName(pszPropName: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiISnapinPropertiesCallback_3(ptr, pszPropName, dwFlags))
    fun AddPropertyName(pszPropName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { AddPropertyName(pszPropName?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa50fa2e5u, 0x7e61u, 0x45ebu, 0xa8d49a07b3e851a8uL)
    }
}

interface ISnapinPropertiesCallbackImpl {
    fun AddPropertyName(pszPropName: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa50fa2e5u, 0x7e61u, 0x45ebu, 0xa8d49a07b3e851a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa50fa2e5u, 0x7e61u, 0x45ebu, 0xa8d49a07b3e851a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISnapinPropertiesCallbackImpl).AddPropertyName(a0, a1) } },
            ))
        }
    }
}

private fun abiIStringTable_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStringTable_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3))

private fun abiIStringTable_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIStringTable_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIStringTable_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIStringTable_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStringTable_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IStringTable(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddString(pszAdd: CPointer<*>?, pStringID: CPointer<*>?): Int = checkHresult(abiIStringTable_3(ptr, pszAdd, pStringID))
    fun AddString(pszAdd: CValuesRef<*>?, pStringID: CValuesRef<*>?): Int = memScoped { AddString(pszAdd?.getPointer(this), pStringID?.getPointer(this)) }
    fun GetString(StringID: UInt, cchBuffer: UInt, lpBuffer: CPointer<*>?, pcchOut: CPointer<*>?): Int = checkHresult(abiIStringTable_4(ptr, StringID, cchBuffer, lpBuffer, pcchOut))
    fun GetString(StringID: UInt, cchBuffer: UInt, lpBuffer: CValuesRef<*>?, pcchOut: CValuesRef<*>?): Int = memScoped { GetString(StringID, cchBuffer, lpBuffer?.getPointer(this), pcchOut?.getPointer(this)) }
    fun GetStringLength(StringID: UInt, pcchString: CPointer<*>?): Int = checkHresult(abiIStringTable_5(ptr, StringID, pcchString))
    fun GetStringLength(StringID: UInt, pcchString: CValuesRef<*>?): Int = memScoped { GetStringLength(StringID, pcchString?.getPointer(this)) }
    fun DeleteString(StringID: UInt): Int = checkHresult(abiIStringTable_6(ptr, StringID))
    fun DeleteAllStrings(): Int = checkHresult(abiIStringTable_7(ptr))
    fun FindString(pszFind: CPointer<*>?, pStringID: CPointer<*>?): Int = checkHresult(abiIStringTable_8(ptr, pszFind, pStringID))
    fun FindString(pszFind: CValuesRef<*>?, pStringID: CValuesRef<*>?): Int = memScoped { FindString(pszFind?.getPointer(this), pStringID?.getPointer(this)) }
    fun Enumerate(ppEnum: CPointer<*>?): Int = checkHresult(abiIStringTable_9(ptr, ppEnum))
    fun Enumerate(ppEnum: CValuesRef<*>?): Int = memScoped { Enumerate(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde40b7a4u, 0xf65u, 0x11d2u, 0x8e2500c04f8ecd78uL)
    }
}

interface IStringTableImpl {
    fun AddString(pszAdd: COpaquePointer?, pStringID: COpaquePointer?): Int
    fun GetString(StringID: UInt, cchBuffer: UInt, lpBuffer: COpaquePointer?, pcchOut: COpaquePointer?): Int
    fun GetStringLength(StringID: UInt, pcchString: COpaquePointer?): Int
    fun DeleteString(StringID: UInt): Int
    fun DeleteAllStrings(): Int
    fun FindString(pszFind: COpaquePointer?, pStringID: COpaquePointer?): Int
    fun Enumerate(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde40b7a4u, 0xf65u, 0x11d2u, 0x8e2500c04f8ecd78uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xde40b7a4u, 0xf65u, 0x11d2u, 0x8e2500c04f8ecd78uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStringTableImpl).AddString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IStringTableImpl).GetString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IStringTableImpl).GetStringLength(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IStringTableImpl).DeleteString(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IStringTableImpl).DeleteAllStrings() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IStringTableImpl).FindString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IStringTableImpl).Enumerate(a0) } },
            ))
        }
    }
}

private fun abiIToolbar_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: Int, a4: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int) -> Int>>()!!(address(self), a0, address(a1), a2, a3, a4.toInt())

private fun abiIToolbar_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIToolbar_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIToolbar_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIToolbar_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIToolbar_8(self: COpaquePointer?, a0: Int, a1: Int, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2)

open class IToolbar(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddBitmap(nImages: Int, hbmp: CPointer<*>?, cxSize: Int, cySize: Int, crMask: UInt): Int = checkHresult(abiIToolbar_3(ptr, nImages, hbmp, cxSize, cySize, crMask))
    fun AddBitmap(nImages: Int, hbmp: CValuesRef<*>?, cxSize: Int, cySize: Int, crMask: UInt): Int = memScoped { AddBitmap(nImages, hbmp?.getPointer(this), cxSize, cySize, crMask) }
    fun AddButtons(nButtons: Int, lpButtons: CPointer<*>?): Int = checkHresult(abiIToolbar_4(ptr, nButtons, lpButtons))
    fun AddButtons(nButtons: Int, lpButtons: CValuesRef<*>?): Int = memScoped { AddButtons(nButtons, lpButtons?.getPointer(this)) }
    fun InsertButton(nIndex: Int, lpButton: CPointer<*>?): Int = checkHresult(abiIToolbar_5(ptr, nIndex, lpButton))
    fun InsertButton(nIndex: Int, lpButton: CValuesRef<*>?): Int = memScoped { InsertButton(nIndex, lpButton?.getPointer(this)) }
    fun DeleteButton(nIndex: Int): Int = checkHresult(abiIToolbar_6(ptr, nIndex))
    fun GetButtonState(idCommand: Int, nState: Int, pState: CPointer<*>?): Int = checkHresult(abiIToolbar_7(ptr, idCommand, nState, pState))
    fun GetButtonState(idCommand: Int, nState: Int, pState: CValuesRef<*>?): Int = memScoped { GetButtonState(idCommand, nState, pState?.getPointer(this)) }
    fun SetButtonState(idCommand: Int, nState: Int, bState: Int): Int = checkHresult(abiIToolbar_8(ptr, idCommand, nState, bState))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb9u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)
    }
}

interface IToolbarImpl {
    fun AddBitmap(nImages: Int, hbmp: COpaquePointer?, cxSize: Int, cySize: Int, crMask: UInt): Int
    fun AddButtons(nButtons: Int, lpButtons: COpaquePointer?): Int
    fun InsertButton(nIndex: Int, lpButton: COpaquePointer?): Int
    fun DeleteButton(nIndex: Int): Int
    fun GetButtonState(idCommand: Int, nState: Int, pState: COpaquePointer?): Int
    fun SetButtonState(idCommand: Int, nState: Int, bState: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43136eb9u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x43136eb9u, 0xd36cu, 0x11cfu, 0xadbc00aa00a80033uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: Int, a4: UInt -> implemented(self) { (it as IToolbarImpl).AddBitmap(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IToolbarImpl).AddButtons(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IToolbarImpl).InsertButton(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IToolbarImpl).DeleteButton(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IToolbarImpl).GetButtonState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int -> implemented(self) { (it as IToolbarImpl).SetButtonState(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIViewExtensionCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IViewExtensionCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddView(pExtViewData: CPointer<*>?): Int = checkHresult(abiIViewExtensionCallback_3(ptr, pExtViewData))
    fun AddView(pExtViewData: CValuesRef<*>?): Int = memScoped { AddView(pExtViewData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34dd928au, 0x7599u, 0x41e5u, 0x9f5ed6bc3062c2dauL)
    }
}

interface IViewExtensionCallbackImpl {
    fun AddView(pExtViewData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34dd928au, 0x7599u, 0x41e5u, 0x9f5ed6bc3062c2dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x34dd928au, 0x7599u, 0x41e5u, 0x9f5ed6bc3062c2dauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IViewExtensionCallbackImpl).AddView(a0) } },
            ))
        }
    }
}

typealias IconIdentifier = Int

const val Icon_None: Int = 0

const val Icon_Error: Int = 32513

const val Icon_Question: Int = 32514

const val Icon_Warning: Int = 32515

const val Icon_Information: Int = 32516

const val Icon_First: Int = 32513

const val Icon_Last: Int = 32516

class MENUBUTTONDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var idCommand: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var x: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class MMCBUTTON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var nBitmap: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var idCommand: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var fsState: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var fsType: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var lpButtonText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpTooltipText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

val MMCVersionInfo: CValue<GUID> get() = guidOf(0xd6fedb1du, 0xcf21u, 0x4bd9u, 0xaf3bc5468e9c6684uL)

typealias MMC_ACTION_TYPE = Int

const val MMC_ACTION_UNINITIALIZED: Int = -1

const val MMC_ACTION_ID: Int = 0

const val MMC_ACTION_LINK: Int = 1

const val MMC_ACTION_SCRIPT: Int = 2

typealias MMC_BUTTON_STATE = Int

const val ENABLED: Int = 1

const val CHECKED: Int = 2

const val HIDDEN: Int = 4

const val INDETERMINATE: Int = 8

const val BUTTONPRESSED: Int = 16

class MMC_COLUMN_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var nColIndex: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nWidth: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ulReserved: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class MMC_COLUMN_SET_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var nNumCols: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pColData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias MMC_CONSOLE_VERB = Int

const val MMC_VERB_NONE: Int = 0

const val MMC_VERB_OPEN: Int = 32768

const val MMC_VERB_COPY: Int = 32769

const val MMC_VERB_PASTE: Int = 32770

const val MMC_VERB_DELETE: Int = 32771

const val MMC_VERB_PROPERTIES: Int = 32772

const val MMC_VERB_RENAME: Int = 32773

const val MMC_VERB_REFRESH: Int = 32774

const val MMC_VERB_PRINT: Int = 32775

const val MMC_VERB_CUT: Int = 32776

const val MMC_VERB_MAX: Int = 32777

const val MMC_VERB_FIRST: Int = 32768

const val MMC_VERB_LAST: Int = 32776

typealias MMC_CONTROL_TYPE = Int

const val TOOLBAR: Int = 0

const val MENUBUTTON: Int = 1

const val COMBOBOXBAR: Int = 2

class MMC_EXPANDSYNC_STRUCT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var bHandled: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bExpanding: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var hItem: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

class MMC_EXT_VIEW_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val viewID: GUID get() = memberAt(0L)
    var pszURL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszViewTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pszTooltipText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var bReplacesDefaultView: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
}

class MMC_FILTERDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cchTextMax: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lValue: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias MMC_FILTER_CHANGE_CODE = Int

const val MFCC_DISABLE: Int = 0

const val MFCC_ENABLE: Int = 1

const val MFCC_VALUE_CHANGE: Int = 2

typealias MMC_FILTER_TYPE = Int

const val MMC_STRING_FILTER: Int = 0

const val MMC_INT_FILTER: Int = 1

const val MMC_FILTER_NOVALUE: Int = 32768

class MMC_LISTPAD_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var szTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szButtonText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nCommandID: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

typealias MMC_MENU_COMMAND_IDS = Int

const val MMCC_STANDARD_VIEW_SELECT: Int = -1

typealias MMC_NOTIFY_TYPE = Int

const val MMCN_ACTIVATE: Int = 32769

const val MMCN_ADD_IMAGES: Int = 32770

const val MMCN_BTN_CLICK: Int = 32771

const val MMCN_CLICK: Int = 32772

const val MMCN_COLUMN_CLICK: Int = 32773

const val MMCN_CONTEXTMENU: Int = 32774

const val MMCN_CUTORMOVE: Int = 32775

const val MMCN_DBLCLICK: Int = 32776

const val MMCN_DELETE: Int = 32777

const val MMCN_DESELECT_ALL: Int = 32778

const val MMCN_EXPAND: Int = 32779

const val MMCN_HELP: Int = 32780

const val MMCN_MENU_BTNCLICK: Int = 32781

const val MMCN_MINIMIZED: Int = 32782

const val MMCN_PASTE: Int = 32783

const val MMCN_PROPERTY_CHANGE: Int = 32784

const val MMCN_QUERY_PASTE: Int = 32785

const val MMCN_REFRESH: Int = 32786

const val MMCN_REMOVE_CHILDREN: Int = 32787

const val MMCN_RENAME: Int = 32788

const val MMCN_SELECT: Int = 32789

const val MMCN_SHOW: Int = 32790

const val MMCN_VIEW_CHANGE: Int = 32791

const val MMCN_SNAPINHELP: Int = 32792

const val MMCN_CONTEXTHELP: Int = 32793

const val MMCN_INITOCX: Int = 32794

const val MMCN_FILTER_CHANGE: Int = 32795

const val MMCN_FILTERBTN_CLICK: Int = 32796

const val MMCN_RESTORE_VIEW: Int = 32797

const val MMCN_PRINT: Int = 32798

const val MMCN_PRELOAD: Int = 32799

const val MMCN_LISTPAD: Int = 32800

const val MMCN_EXPANDSYNC: Int = 32801

const val MMCN_COLUMNS_CHANGED: Int = 32802

const val MMCN_CANPASTE_OUTOFPROC: Int = 32803

typealias MMC_PROPERTY_ACTION = Int

const val MMC_PROPACT_DELETING: Int = 1

const val MMC_PROPACT_CHANGING: Int = 2

const val MMC_PROPACT_INITIALIZED: Int = 3

class MMC_RESTORE_VIEW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cookie: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var pViewType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lViewOptions: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

typealias MMC_RESULT_VIEW_STYLE = Int

const val MMC_SINGLESEL: Int = 1

const val MMC_SHOWSELALWAYS: Int = 2

const val MMC_NOSORTHEADER: Int = 4

const val MMC_ENSUREFOCUSVISIBLE: Int = 8

typealias MMC_SCOPE_ITEM_STATE = Int

const val MMC_SCOPE_ITEM_STATE_NORMAL: Int = 1

const val MMC_SCOPE_ITEM_STATE_BOLD: Int = 2

const val MMC_SCOPE_ITEM_STATE_EXPANDEDONCE: Int = 3

class MMC_SNAPIN_PROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pszPropName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val varValue: windows.win32.system.variant.VARIANT get() = memberAt(8L)
    var eAction: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class MMC_SORT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var nColIndex: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dwSortOptions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulReserved: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class MMC_SORT_SET_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var nNumItems: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pSortData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MMC_TASK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var nCommandID: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        var szActionURL: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var szScript: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    val sDisplayObject: MMC_TASK_DISPLAY_OBJECT get() = memberAt(0L)
    var szText: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var szHelpString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var eActionType: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(56L)
}

class MMC_TASK_DISPLAY_BITMAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var szMouseOverBitmap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szMouseOffBitmap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class MMC_TASK_DISPLAY_OBJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        val uBitmap: MMC_TASK_DISPLAY_BITMAP get() = memberAt(0L)
        val uSymbol: MMC_TASK_DISPLAY_SYMBOL get() = memberAt(0L)
    }

    var eDisplayType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class MMC_TASK_DISPLAY_SYMBOL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var szFontFamilyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var szURLtoEOT: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var szSymbolString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias MMC_TASK_DISPLAY_TYPE = Int

const val MMC_TASK_DISPLAY_UNINITIALIZED: Int = 0

const val MMC_TASK_DISPLAY_TYPE_SYMBOL: Int = 1

const val MMC_TASK_DISPLAY_TYPE_VANILLA_GIF: Int = 2

const val MMC_TASK_DISPLAY_TYPE_CHOCOLATE_GIF: Int = 3

const val MMC_TASK_DISPLAY_TYPE_BITMAP: Int = 4

typealias MMC_VIEW_TYPE = Int

const val MMC_VIEW_TYPE_LIST: Int = 0

const val MMC_VIEW_TYPE_HTML: Int = 1

const val MMC_VIEW_TYPE_OCX: Int = 2

class MMC_VISIBLE_COLUMNS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nVisibleColumns: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val rgVisibleCols: CPointer<IntVar> get() = arrayMemberAt(4L)
}

private fun abiMenuItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiMenuItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiMenuItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiMenuItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiMenuItem_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiMenuItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class MenuItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DisplayName(DisplayName: CPointer<*>?): Int = checkHresult(abiMenuItem_7(ptr, DisplayName))
    fun get_DisplayName(DisplayName: CValuesRef<*>?): Int = memScoped { get_DisplayName(DisplayName?.getPointer(this)) }
    fun get_LanguageIndependentName(LanguageIndependentName: CPointer<*>?): Int = checkHresult(abiMenuItem_8(ptr, LanguageIndependentName))
    fun get_LanguageIndependentName(LanguageIndependentName: CValuesRef<*>?): Int = memScoped { get_LanguageIndependentName(LanguageIndependentName?.getPointer(this)) }
    fun get_Path(Path: CPointer<*>?): Int = checkHresult(abiMenuItem_9(ptr, Path))
    fun get_Path(Path: CValuesRef<*>?): Int = memScoped { get_Path(Path?.getPointer(this)) }
    fun get_LanguageIndependentPath(LanguageIndependentPath: CPointer<*>?): Int = checkHresult(abiMenuItem_10(ptr, LanguageIndependentPath))
    fun get_LanguageIndependentPath(LanguageIndependentPath: CValuesRef<*>?): Int = memScoped { get_LanguageIndependentPath(LanguageIndependentPath?.getPointer(this)) }
    fun Execute(): Int = checkHresult(abiMenuItem_11(ptr))
    fun get_Enabled(Enabled: CPointer<*>?): Int = checkHresult(abiMenuItem_12(ptr, Enabled))
    fun get_Enabled(Enabled: CValuesRef<*>?): Int = memScoped { get_Enabled(Enabled?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x178fad1u, 0xb361u, 0x4b27u, 0x96ad67c57ebf2e1duL)
    }
}

interface MenuItemImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DisplayName(DisplayName: COpaquePointer?): Int
    fun get_LanguageIndependentName(LanguageIndependentName: COpaquePointer?): Int
    fun get_Path(Path: COpaquePointer?): Int
    fun get_LanguageIndependentPath(LanguageIndependentPath: COpaquePointer?): Int
    fun Execute(): Int
    fun get_Enabled(Enabled: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x178fad1u, 0xb361u, 0x4b27u, 0x96ad67c57ebf2e1duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x178fad1u, 0xb361u, 0x4b27u, 0x96ad67c57ebf2e1duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as MenuItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as MenuItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as MenuItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as MenuItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as MenuItemImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as MenuItemImpl).get_LanguageIndependentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as MenuItemImpl).get_Path(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as MenuItemImpl).get_LanguageIndependentPath(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as MenuItemImpl).Execute() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as MenuItemImpl).get_Enabled(a0) } },
            ))
        }
    }
}

private fun abiNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiNode_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiNode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiNode_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class Node(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiNode_7(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun get_Property(PropertyName: CPointer<*>?, PropertyValue: CPointer<*>?): Int = checkHresult(abiNode_8(ptr, PropertyName, PropertyValue))
    fun get_Property(PropertyName: CValuesRef<*>?, PropertyValue: CValuesRef<*>?): Int = memScoped { get_Property(PropertyName?.getPointer(this), PropertyValue?.getPointer(this)) }
    fun get_Bookmark(Bookmark: CPointer<*>?): Int = checkHresult(abiNode_9(ptr, Bookmark))
    fun get_Bookmark(Bookmark: CValuesRef<*>?): Int = memScoped { get_Bookmark(Bookmark?.getPointer(this)) }
    fun IsScopeNode(IsScopeNode: CPointer<*>?): Int = checkHresult(abiNode_10(ptr, IsScopeNode))
    fun IsScopeNode(IsScopeNode: CValuesRef<*>?): Int = memScoped { IsScopeNode(IsScopeNode?.getPointer(this)) }
    fun get_Nodetype(Nodetype: CPointer<*>?): Int = checkHresult(abiNode_11(ptr, Nodetype))
    fun get_Nodetype(Nodetype: CValuesRef<*>?): Int = memScoped { get_Nodetype(Nodetype?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf81ed800u, 0x7839u, 0x4447u, 0x945d8e15da59ca55uL)
    }
}

interface NodeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(Name: COpaquePointer?): Int
    fun get_Property(PropertyName: COpaquePointer?, PropertyValue: COpaquePointer?): Int
    fun get_Bookmark(Bookmark: COpaquePointer?): Int
    fun IsScopeNode(IsScopeNode: COpaquePointer?): Int
    fun get_Nodetype(Nodetype: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf81ed800u, 0x7839u, 0x4447u, 0x945d8e15da59ca55uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf81ed800u, 0x7839u, 0x4447u, 0x945d8e15da59ca55uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as NodeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as NodeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as NodeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as NodeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as NodeImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as NodeImpl).get_Property(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as NodeImpl).get_Bookmark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as NodeImpl).IsScopeNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as NodeImpl).get_Nodetype(a0) } },
            ))
        }
    }
}

private fun abiNodes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiNodes_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiNodes_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class Nodes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiNodes_7(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Item(Index: Int, Node: CPointer<*>?): Int = checkHresult(abiNodes_8(ptr, Index, Node))
    fun Item(Index: Int, Node: CValuesRef<*>?): Int = memScoped { Item(Index, Node?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiNodes_9(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x313b01dfu, 0xb22fu, 0x4d42u, 0xb1b8483cdcf51d35uL)
    }
}

interface NodesImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Item(Index: Int, Node: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x313b01dfu, 0xb22fu, 0x4d42u, 0xb1b8483cdcf51d35uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x313b01dfu, 0xb22fu, 0x4d42u, 0xb1b8483cdcf51d35uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as NodesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as NodesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as NodesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as NodesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as NodesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as NodesImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as NodesImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiProperties_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class Properties(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiProperties_7(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Item(Name: CPointer<*>?, Property: CPointer<*>?): Int = checkHresult(abiProperties_8(ptr, Name, Property))
    fun Item(Name: CValuesRef<*>?, Property: CValuesRef<*>?): Int = memScoped { Item(Name?.getPointer(this), Property?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiProperties_9(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Remove(Name: CPointer<*>?): Int = checkHresult(abiProperties_10(ptr, Name))
    fun Remove(Name: CValuesRef<*>?): Int = memScoped { Remove(Name?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2886abc2u, 0xa425u, 0x42b2u, 0x91c6e25c0e04581cuL)
    }
}

interface PropertiesImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Item(Name: COpaquePointer?, Property: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int
    fun Remove(Name: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2886abc2u, 0xa425u, 0x42b2u, 0x91c6e25c0e04581cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2886abc2u, 0xa425u, 0x42b2u, 0x91c6e25c0e04581cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as PropertiesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as PropertiesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as PropertiesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as PropertiesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as PropertiesImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as PropertiesImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as PropertiesImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as PropertiesImpl).Remove(a0) } },
            ))
        }
    }
}

private fun abiProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiProperty_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiProperty_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class Property(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Value(Value: CPointer<*>?): Int = checkHresult(abiProperty_7(ptr, Value))
    fun get_Value(Value: CValuesRef<*>?): Int = memScoped { get_Value(Value?.getPointer(this)) }
    fun put_Value(Value: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiProperty_8(ptr, Value))
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiProperty_9(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4600c3a5u, 0xe301u, 0x41d8u, 0xb6d0ef2e4212e0cauL)
    }
}

interface PropertyImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Value(Value: COpaquePointer?): Int
    fun get_Name(Name: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4600c3a5u, 0xe301u, 0x41d8u, 0xb6d0ef2e4212e0cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4600c3a5u, 0xe301u, 0x41d8u, 0xb6d0ef2e4212e0cauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as PropertyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as PropertyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as PropertyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as PropertyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as PropertyImpl).get_Value(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as PropertyImpl).get_Name(a0) } },
            ))
        }
    }
}

class RDCOMPARE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nColumn: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lUserParam: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var prdch1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var prdch2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class RDITEMHDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cookie: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var lpReserved: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

class RESULTDATAITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bScopeItem: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var itemID: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var nIndex: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var nCol: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var str: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var nImage: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var nState: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var iIndent: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
}

class RESULTFINDINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var psz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var nStart: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwOptions: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class RESULT_VIEW_TYPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var dwHTMLOptions: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var pstrURL: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var dwOCXOptions: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var pUnkControl: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        var dwListOptions: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
    }

    var pstrPersistableViewDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var eViewType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dwMiscOptions: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class SCOPEDATAITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var mask: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var displayname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var nImage: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var nOpenImage: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var nState: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cChildren: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var relativeID: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var ID: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
}

class SColumnSetID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val id: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class SMMCDataObjects(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val lpDataObject: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
}

class SMMCObjectTypes(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val guid: CPointer<GUID> get() = arrayMemberAt(4L)
}

class SNodeID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val id: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class SNodeID2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val id: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

private fun abiScopeNamespace_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiScopeNamespace_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiScopeNamespace_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiScopeNamespace_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiScopeNamespace_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ScopeNamespace(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetParent(Node: CPointer<*>?, Parent: CPointer<*>?): Int = checkHresult(abiScopeNamespace_7(ptr, Node, Parent))
    fun GetParent(Node: CValuesRef<*>?, Parent: CValuesRef<*>?): Int = memScoped { GetParent(Node?.getPointer(this), Parent?.getPointer(this)) }
    fun GetChild(Node: CPointer<*>?, Child: CPointer<*>?): Int = checkHresult(abiScopeNamespace_8(ptr, Node, Child))
    fun GetChild(Node: CValuesRef<*>?, Child: CValuesRef<*>?): Int = memScoped { GetChild(Node?.getPointer(this), Child?.getPointer(this)) }
    fun GetNext(Node: CPointer<*>?, Next: CPointer<*>?): Int = checkHresult(abiScopeNamespace_9(ptr, Node, Next))
    fun GetNext(Node: CValuesRef<*>?, Next: CValuesRef<*>?): Int = memScoped { GetNext(Node?.getPointer(this), Next?.getPointer(this)) }
    fun GetRoot(Root: CPointer<*>?): Int = checkHresult(abiScopeNamespace_10(ptr, Root))
    fun GetRoot(Root: CValuesRef<*>?): Int = memScoped { GetRoot(Root?.getPointer(this)) }
    fun Expand(Node: CPointer<*>?): Int = checkHresult(abiScopeNamespace_11(ptr, Node))
    fun Expand(Node: CValuesRef<*>?): Int = memScoped { Expand(Node?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebbb48dcu, 0x1a3bu, 0x4d86u, 0xb786c21b28389012uL)
    }
}

interface ScopeNamespaceImpl : windows.win32.system.com.IDispatchImpl {
    fun GetParent(Node: COpaquePointer?, Parent: COpaquePointer?): Int
    fun GetChild(Node: COpaquePointer?, Child: COpaquePointer?): Int
    fun GetNext(Node: COpaquePointer?, Next: COpaquePointer?): Int
    fun GetRoot(Root: COpaquePointer?): Int
    fun Expand(Node: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebbb48dcu, 0x1a3bu, 0x4d86u, 0xb786c21b28389012uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xebbb48dcu, 0x1a3bu, 0x4d86u, 0xb786c21b28389012uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ScopeNamespaceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ScopeNamespaceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ScopeNamespaceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ScopeNamespaceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ScopeNamespaceImpl).GetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ScopeNamespaceImpl).GetChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ScopeNamespaceImpl).GetNext(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ScopeNamespaceImpl).GetRoot(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ScopeNamespaceImpl).Expand(a0) } },
            ))
        }
    }
}

private fun abiSnapIn_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSnapIn_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSnapIn_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSnapIn_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSnapIn_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSnapIn_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSnapIn_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class SnapIn(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Name(Name: CPointer<*>?): Int = checkHresult(abiSnapIn_7(ptr, Name))
    fun get_Name(Name: CValuesRef<*>?): Int = memScoped { get_Name(Name?.getPointer(this)) }
    fun get_Vendor(Vendor: CPointer<*>?): Int = checkHresult(abiSnapIn_8(ptr, Vendor))
    fun get_Vendor(Vendor: CValuesRef<*>?): Int = memScoped { get_Vendor(Vendor?.getPointer(this)) }
    fun get_Version(Version: CPointer<*>?): Int = checkHresult(abiSnapIn_9(ptr, Version))
    fun get_Version(Version: CValuesRef<*>?): Int = memScoped { get_Version(Version?.getPointer(this)) }
    fun get_Extensions(Extensions: CPointer<*>?): Int = checkHresult(abiSnapIn_10(ptr, Extensions))
    fun get_Extensions(Extensions: CValuesRef<*>?): Int = memScoped { get_Extensions(Extensions?.getPointer(this)) }
    fun get_SnapinCLSID(SnapinCLSID: CPointer<*>?): Int = checkHresult(abiSnapIn_11(ptr, SnapinCLSID))
    fun get_SnapinCLSID(SnapinCLSID: CValuesRef<*>?): Int = memScoped { get_SnapinCLSID(SnapinCLSID?.getPointer(this)) }
    fun get_Properties(Properties: CPointer<*>?): Int = checkHresult(abiSnapIn_12(ptr, Properties))
    fun get_Properties(Properties: CValuesRef<*>?): Int = memScoped { get_Properties(Properties?.getPointer(this)) }
    fun EnableAllExtensions(Enable: Int): Int = checkHresult(abiSnapIn_13(ptr, Enable))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3be910f6u, 0x3459u, 0x49c6u, 0xa1bb41e6be9df3eauL)
    }
}

interface SnapInImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Name(Name: COpaquePointer?): Int
    fun get_Vendor(Vendor: COpaquePointer?): Int
    fun get_Version(Version: COpaquePointer?): Int
    fun get_Extensions(Extensions: COpaquePointer?): Int
    fun get_SnapinCLSID(SnapinCLSID: COpaquePointer?): Int
    fun get_Properties(Properties: COpaquePointer?): Int
    fun EnableAllExtensions(Enable: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3be910f6u, 0x3459u, 0x49c6u, 0xa1bb41e6be9df3eauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3be910f6u, 0x3459u, 0x49c6u, 0xa1bb41e6be9df3eauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as SnapInImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as SnapInImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as SnapInImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInImpl).get_Vendor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInImpl).get_Version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInImpl).get_Extensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInImpl).get_SnapinCLSID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInImpl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as SnapInImpl).EnableAllExtensions(a0) } },
            ))
        }
    }
}

private fun abiSnapIns_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSnapIns_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiSnapIns_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiSnapIns_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

private fun abiSnapIns_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class SnapIns(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiSnapIns_7(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun Item(Index: Int, SnapIn: CPointer<*>?): Int = checkHresult(abiSnapIns_8(ptr, Index, SnapIn))
    fun Item(Index: Int, SnapIn: CValuesRef<*>?): Int = memScoped { Item(Index, SnapIn?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiSnapIns_9(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Add(SnapinNameOrCLSID: CPointer<*>?, ParentSnapin: CValue<windows.win32.system.variant.VARIANT>, Properties: CValue<windows.win32.system.variant.VARIANT>, SnapIn: CPointer<*>?): Int = checkHresult(abiSnapIns_10(ptr, SnapinNameOrCLSID, ParentSnapin, Properties, SnapIn))
    fun Add(SnapinNameOrCLSID: CValuesRef<*>?, ParentSnapin: CValue<windows.win32.system.variant.VARIANT>, Properties: CValue<windows.win32.system.variant.VARIANT>, SnapIn: CValuesRef<*>?): Int = memScoped { Add(SnapinNameOrCLSID?.getPointer(this), ParentSnapin, Properties, SnapIn?.getPointer(this)) }
    fun Remove(SnapIn: CPointer<*>?): Int = checkHresult(abiSnapIns_11(ptr, SnapIn))
    fun Remove(SnapIn: CValuesRef<*>?): Int = memScoped { Remove(SnapIn?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ef3de1du, 0xb12au, 0x49d1u, 0x92c50b00798768f1uL)
    }
}

interface SnapInsImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun Item(Index: Int, SnapIn: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int
    fun Remove(SnapIn: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ef3de1du, 0xb12au, 0x49d1u, 0x92c50b00798768f1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2ef3de1du, 0xb12au, 0x49d1u, 0x92c50b00798768f1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as SnapInsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as SnapInsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as SnapInsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInsImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as SnapInsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInsImpl).get_Count(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as SnapInsImpl).Remove(a0) } },
            ))
        }
    }
}

private fun abiView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiView_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiView_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiView_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiView_19(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiView_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiView_21(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiView_22(self: COpaquePointer?): Int = method(self, 22).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiView_23(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiView_24(self: COpaquePointer?): Int = method(self, 24).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiView_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiView_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_27(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiView_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_29(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiView_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiView_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiView_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiView_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiView_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_37(self: COpaquePointer?, a0: Int): Int = method(self, 37).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiView_38(self: COpaquePointer?): Int = method(self, 38).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiView_39(self: COpaquePointer?): Int = method(self, 39).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiView_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_44(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiView_45(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiView_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiView_47(self: COpaquePointer?, a0: Int): Int = method(self, 47).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiView_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class View(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ActiveScopeNode(Node: CPointer<*>?): Int = checkHresult(abiView_7(ptr, Node))
    fun get_ActiveScopeNode(Node: CValuesRef<*>?): Int = memScoped { get_ActiveScopeNode(Node?.getPointer(this)) }
    fun put_ActiveScopeNode(Node: CPointer<*>?): Int = checkHresult(abiView_8(ptr, Node))
    fun put_ActiveScopeNode(Node: CValuesRef<*>?): Int = memScoped { put_ActiveScopeNode(Node?.getPointer(this)) }
    fun get_Selection(Nodes: CPointer<*>?): Int = checkHresult(abiView_9(ptr, Nodes))
    fun get_Selection(Nodes: CValuesRef<*>?): Int = memScoped { get_Selection(Nodes?.getPointer(this)) }
    fun get_ListItems(Nodes: CPointer<*>?): Int = checkHresult(abiView_10(ptr, Nodes))
    fun get_ListItems(Nodes: CValuesRef<*>?): Int = memScoped { get_ListItems(Nodes?.getPointer(this)) }
    fun SnapinScopeObject(ScopeNode: CValue<windows.win32.system.variant.VARIANT>, ScopeNodeObject: CPointer<*>?): Int = checkHresult(abiView_11(ptr, ScopeNode, ScopeNodeObject))
    fun SnapinScopeObject(ScopeNode: CValue<windows.win32.system.variant.VARIANT>, ScopeNodeObject: CValuesRef<*>?): Int = memScoped { SnapinScopeObject(ScopeNode, ScopeNodeObject?.getPointer(this)) }
    fun SnapinSelectionObject(SelectionObject: CPointer<*>?): Int = checkHresult(abiView_12(ptr, SelectionObject))
    fun SnapinSelectionObject(SelectionObject: CValuesRef<*>?): Int = memScoped { SnapinSelectionObject(SelectionObject?.getPointer(this)) }
    fun Is(View: CPointer<*>?, TheSame: CPointer<*>?): Int = checkHresult(abiView_13(ptr, View, TheSame))
    fun Is(View: CValuesRef<*>?, TheSame: CValuesRef<*>?): Int = memScoped { Is(View?.getPointer(this), TheSame?.getPointer(this)) }
    fun get_Document(Document: CPointer<*>?): Int = checkHresult(abiView_14(ptr, Document))
    fun get_Document(Document: CValuesRef<*>?): Int = memScoped { get_Document(Document?.getPointer(this)) }
    fun SelectAll(): Int = checkHresult(abiView_15(ptr))
    fun Select(Node: CPointer<*>?): Int = checkHresult(abiView_16(ptr, Node))
    fun Select(Node: CValuesRef<*>?): Int = memScoped { Select(Node?.getPointer(this)) }
    fun Deselect(Node: CPointer<*>?): Int = checkHresult(abiView_17(ptr, Node))
    fun Deselect(Node: CValuesRef<*>?): Int = memScoped { Deselect(Node?.getPointer(this)) }
    fun IsSelected(Node: CPointer<*>?, IsSelected: CPointer<*>?): Int = checkHresult(abiView_18(ptr, Node, IsSelected))
    fun IsSelected(Node: CValuesRef<*>?, IsSelected: CValuesRef<*>?): Int = memScoped { IsSelected(Node?.getPointer(this), IsSelected?.getPointer(this)) }
    fun DisplayScopeNodePropertySheet(ScopeNode: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiView_19(ptr, ScopeNode))
    fun DisplaySelectionPropertySheet(): Int = checkHresult(abiView_20(ptr))
    fun CopyScopeNode(ScopeNode: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiView_21(ptr, ScopeNode))
    fun CopySelection(): Int = checkHresult(abiView_22(ptr))
    fun DeleteScopeNode(ScopeNode: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiView_23(ptr, ScopeNode))
    fun DeleteSelection(): Int = checkHresult(abiView_24(ptr))
    fun RenameScopeNode(NewName: CPointer<*>?, ScopeNode: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiView_25(ptr, NewName, ScopeNode))
    fun RenameScopeNode(NewName: CValuesRef<*>?, ScopeNode: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { RenameScopeNode(NewName?.getPointer(this), ScopeNode) }
    fun RenameSelectedItem(NewName: CPointer<*>?): Int = checkHresult(abiView_26(ptr, NewName))
    fun RenameSelectedItem(NewName: CValuesRef<*>?): Int = memScoped { RenameSelectedItem(NewName?.getPointer(this)) }
    fun get_ScopeNodeContextMenu(ScopeNode: CValue<windows.win32.system.variant.VARIANT>, ContextMenu: CPointer<*>?): Int = checkHresult(abiView_27(ptr, ScopeNode, ContextMenu))
    fun get_ScopeNodeContextMenu(ScopeNode: CValue<windows.win32.system.variant.VARIANT>, ContextMenu: CValuesRef<*>?): Int = memScoped { get_ScopeNodeContextMenu(ScopeNode, ContextMenu?.getPointer(this)) }
    fun get_SelectionContextMenu(ContextMenu: CPointer<*>?): Int = checkHresult(abiView_28(ptr, ContextMenu))
    fun get_SelectionContextMenu(ContextMenu: CValuesRef<*>?): Int = memScoped { get_SelectionContextMenu(ContextMenu?.getPointer(this)) }
    fun RefreshScopeNode(ScopeNode: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiView_29(ptr, ScopeNode))
    fun RefreshSelection(): Int = checkHresult(abiView_30(ptr))
    fun ExecuteSelectionMenuItem(MenuItemPath: CPointer<*>?): Int = checkHresult(abiView_31(ptr, MenuItemPath))
    fun ExecuteSelectionMenuItem(MenuItemPath: CValuesRef<*>?): Int = memScoped { ExecuteSelectionMenuItem(MenuItemPath?.getPointer(this)) }
    fun ExecuteScopeNodeMenuItem(MenuItemPath: CPointer<*>?, ScopeNode: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiView_32(ptr, MenuItemPath, ScopeNode))
    fun ExecuteScopeNodeMenuItem(MenuItemPath: CValuesRef<*>?, ScopeNode: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { ExecuteScopeNodeMenuItem(MenuItemPath?.getPointer(this), ScopeNode) }
    fun ExecuteShellCommand(Command: CPointer<*>?, Directory: CPointer<*>?, Parameters: CPointer<*>?, WindowState: CPointer<*>?): Int = checkHresult(abiView_33(ptr, Command, Directory, Parameters, WindowState))
    fun ExecuteShellCommand(Command: CValuesRef<*>?, Directory: CValuesRef<*>?, Parameters: CValuesRef<*>?, WindowState: CValuesRef<*>?): Int = memScoped { ExecuteShellCommand(Command?.getPointer(this), Directory?.getPointer(this), Parameters?.getPointer(this), WindowState?.getPointer(this)) }
    fun get_Frame(Frame: CPointer<*>?): Int = checkHresult(abiView_34(ptr, Frame))
    fun get_Frame(Frame: CValuesRef<*>?): Int = memScoped { get_Frame(Frame?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiView_35(ptr))
    fun get_ScopeTreeVisible(Visible: CPointer<*>?): Int = checkHresult(abiView_36(ptr, Visible))
    fun get_ScopeTreeVisible(Visible: CValuesRef<*>?): Int = memScoped { get_ScopeTreeVisible(Visible?.getPointer(this)) }
    fun put_ScopeTreeVisible(Visible: Int): Int = checkHresult(abiView_37(ptr, Visible))
    fun Back(): Int = checkHresult(abiView_38(ptr))
    fun Forward(): Int = checkHresult(abiView_39(ptr))
    fun put_StatusBarText(StatusBarText: CPointer<*>?): Int = checkHresult(abiView_40(ptr, StatusBarText))
    fun put_StatusBarText(StatusBarText: CValuesRef<*>?): Int = memScoped { put_StatusBarText(StatusBarText?.getPointer(this)) }
    fun get_Memento(Memento: CPointer<*>?): Int = checkHresult(abiView_41(ptr, Memento))
    fun get_Memento(Memento: CValuesRef<*>?): Int = memScoped { get_Memento(Memento?.getPointer(this)) }
    fun ViewMemento(Memento: CPointer<*>?): Int = checkHresult(abiView_42(ptr, Memento))
    fun ViewMemento(Memento: CValuesRef<*>?): Int = memScoped { ViewMemento(Memento?.getPointer(this)) }
    fun get_Columns(Columns: CPointer<*>?): Int = checkHresult(abiView_43(ptr, Columns))
    fun get_Columns(Columns: CValuesRef<*>?): Int = memScoped { get_Columns(Columns?.getPointer(this)) }
    fun get_CellContents(Node: CPointer<*>?, Column: Int, CellContents: CPointer<*>?): Int = checkHresult(abiView_44(ptr, Node, Column, CellContents))
    fun get_CellContents(Node: CValuesRef<*>?, Column: Int, CellContents: CValuesRef<*>?): Int = memScoped { get_CellContents(Node?.getPointer(this), Column, CellContents?.getPointer(this)) }
    fun ExportList(File: CPointer<*>?, exportoptions: Int): Int = checkHresult(abiView_45(ptr, File, exportoptions))
    fun ExportList(File: CValuesRef<*>?, exportoptions: Int): Int = memScoped { ExportList(File?.getPointer(this), exportoptions) }
    fun get_ListViewMode(Mode: CPointer<*>?): Int = checkHresult(abiView_46(ptr, Mode))
    fun get_ListViewMode(Mode: CValuesRef<*>?): Int = memScoped { get_ListViewMode(Mode?.getPointer(this)) }
    fun put_ListViewMode(mode: Int): Int = checkHresult(abiView_47(ptr, mode))
    fun get_ControlObject(Control: CPointer<*>?): Int = checkHresult(abiView_48(ptr, Control))
    fun get_ControlObject(Control: CValuesRef<*>?): Int = memScoped { get_ControlObject(Control?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6efc2da2u, 0xb38cu, 0x457eu, 0x9abbed2d189b8c38uL)
    }
}

interface ViewImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ActiveScopeNode(Node: COpaquePointer?): Int
    fun put_ActiveScopeNode(Node: COpaquePointer?): Int
    fun get_Selection(Nodes: COpaquePointer?): Int
    fun get_ListItems(Nodes: COpaquePointer?): Int
    fun SnapinSelectionObject(SelectionObject: COpaquePointer?): Int
    fun Is(View: COpaquePointer?, TheSame: COpaquePointer?): Int
    fun get_Document(Document: COpaquePointer?): Int
    fun SelectAll(): Int
    fun Select(Node: COpaquePointer?): Int
    fun Deselect(Node: COpaquePointer?): Int
    fun IsSelected(Node: COpaquePointer?, IsSelected: COpaquePointer?): Int
    fun DisplaySelectionPropertySheet(): Int
    fun CopySelection(): Int
    fun DeleteSelection(): Int
    fun RenameSelectedItem(NewName: COpaquePointer?): Int
    fun get_SelectionContextMenu(ContextMenu: COpaquePointer?): Int
    fun RefreshSelection(): Int
    fun ExecuteSelectionMenuItem(MenuItemPath: COpaquePointer?): Int
    fun ExecuteShellCommand(Command: COpaquePointer?, Directory: COpaquePointer?, Parameters: COpaquePointer?, WindowState: COpaquePointer?): Int
    fun get_Frame(Frame: COpaquePointer?): Int
    fun Close(): Int
    fun get_ScopeTreeVisible(Visible: COpaquePointer?): Int
    fun put_ScopeTreeVisible(Visible: Int): Int
    fun Back(): Int
    fun Forward(): Int
    fun put_StatusBarText(StatusBarText: COpaquePointer?): Int
    fun get_Memento(Memento: COpaquePointer?): Int
    fun ViewMemento(Memento: COpaquePointer?): Int
    fun get_Columns(Columns: COpaquePointer?): Int
    fun get_CellContents(Node: COpaquePointer?, Column: Int, CellContents: COpaquePointer?): Int
    fun ExportList(File: COpaquePointer?, exportoptions: Int): Int
    fun get_ListViewMode(Mode: COpaquePointer?): Int
    fun put_ListViewMode(mode: Int): Int
    fun get_ControlObject(Control: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6efc2da2u, 0xb38cu, 0x457eu, 0x9abbed2d189b8c38uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6efc2da2u, 0xb38cu, 0x457eu, 0x9abbed2d189b8c38uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ViewImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ViewImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ViewImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_ActiveScopeNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).put_ActiveScopeNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_Selection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_ListItems(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).SnapinSelectionObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ViewImpl).Is(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_Document(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ViewImpl).SelectAll() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).Select(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).Deselect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ViewImpl).IsSelected(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ViewImpl).DisplaySelectionPropertySheet() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ViewImpl).CopySelection() } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ViewImpl).DeleteSelection() } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).RenameSelectedItem(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_SelectionContextMenu(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ViewImpl).RefreshSelection() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).ExecuteSelectionMenuItem(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ViewImpl).ExecuteShellCommand(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_Frame(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ViewImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_ScopeTreeVisible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ViewImpl).put_ScopeTreeVisible(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ViewImpl).Back() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ViewImpl).Forward() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).put_StatusBarText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_Memento(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).ViewMemento(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_Columns(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_CellContents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ViewImpl).ExportList(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_ListViewMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ViewImpl).put_ListViewMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewImpl).get_ControlObject(a0) } },
            ))
        }
    }
}

private fun abiViews_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiViews_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiViews_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiViews_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class Views(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Item(Index: Int, View: CPointer<*>?): Int = checkHresult(abiViews_7(ptr, Index, View))
    fun Item(Index: Int, View: CValuesRef<*>?): Int = memScoped { Item(Index, View?.getPointer(this)) }
    fun get_Count(Count: CPointer<*>?): Int = checkHresult(abiViews_8(ptr, Count))
    fun get_Count(Count: CValuesRef<*>?): Int = memScoped { get_Count(Count?.getPointer(this)) }
    fun Add(Node: CPointer<*>?, viewOptions: Int): Int = checkHresult(abiViews_9(ptr, Node, viewOptions))
    fun Add(Node: CValuesRef<*>?, viewOptions: Int): Int = memScoped { Add(Node?.getPointer(this), viewOptions) }
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiViews_10(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6b8c29du, 0xa1ffu, 0x4d72u, 0xaab0e381e9b9338duL)
    }
}

interface ViewsImpl : windows.win32.system.com.IDispatchImpl {
    fun Item(Index: Int, View: COpaquePointer?): Int
    fun get_Count(Count: COpaquePointer?): Int
    fun Add(Node: COpaquePointer?, viewOptions: Int): Int
    fun get__NewEnum(retval: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6b8c29du, 0xa1ffu, 0x4d72u, 0xaab0e381e9b9338duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd6b8c29du, 0xa1ffu, 0x4d72u, 0xaab0e381e9b9338duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ViewsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ViewsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ViewsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ViewsImpl).Item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewsImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ViewsImpl).Add(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ViewsImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abi_AppEvents_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_AppEvents_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abi_AppEvents_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_AppEvents_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abi_AppEvents_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abi_AppEvents_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_AppEvents_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_AppEvents_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abi_AppEvents_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abi_AppEvents_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_AppEvents_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_AppEvents_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class _AppEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun OnQuit(Application: CPointer<*>?): Int = checkHresult(abi_AppEvents_7(ptr, Application))
    fun OnQuit(Application: CValuesRef<*>?): Int = memScoped { OnQuit(Application?.getPointer(this)) }
    fun OnDocumentOpen(Document: CPointer<*>?, New: Int): Int = checkHresult(abi_AppEvents_8(ptr, Document, New))
    fun OnDocumentOpen(Document: CValuesRef<*>?, New: Int): Int = memScoped { OnDocumentOpen(Document?.getPointer(this), New) }
    fun OnDocumentClose(Document: CPointer<*>?): Int = checkHresult(abi_AppEvents_9(ptr, Document))
    fun OnDocumentClose(Document: CValuesRef<*>?): Int = memScoped { OnDocumentClose(Document?.getPointer(this)) }
    fun OnSnapInAdded(Document: CPointer<*>?, SnapIn: CPointer<*>?): Int = checkHresult(abi_AppEvents_10(ptr, Document, SnapIn))
    fun OnSnapInAdded(Document: CValuesRef<*>?, SnapIn: CValuesRef<*>?): Int = memScoped { OnSnapInAdded(Document?.getPointer(this), SnapIn?.getPointer(this)) }
    fun OnSnapInRemoved(Document: CPointer<*>?, SnapIn: CPointer<*>?): Int = checkHresult(abi_AppEvents_11(ptr, Document, SnapIn))
    fun OnSnapInRemoved(Document: CValuesRef<*>?, SnapIn: CValuesRef<*>?): Int = memScoped { OnSnapInRemoved(Document?.getPointer(this), SnapIn?.getPointer(this)) }
    fun OnNewView(View: CPointer<*>?): Int = checkHresult(abi_AppEvents_12(ptr, View))
    fun OnNewView(View: CValuesRef<*>?): Int = memScoped { OnNewView(View?.getPointer(this)) }
    fun OnViewClose(View: CPointer<*>?): Int = checkHresult(abi_AppEvents_13(ptr, View))
    fun OnViewClose(View: CValuesRef<*>?): Int = memScoped { OnViewClose(View?.getPointer(this)) }
    fun OnViewChange(View: CPointer<*>?, NewOwnerNode: CPointer<*>?): Int = checkHresult(abi_AppEvents_14(ptr, View, NewOwnerNode))
    fun OnViewChange(View: CValuesRef<*>?, NewOwnerNode: CValuesRef<*>?): Int = memScoped { OnViewChange(View?.getPointer(this), NewOwnerNode?.getPointer(this)) }
    fun OnSelectionChange(View: CPointer<*>?, NewNodes: CPointer<*>?): Int = checkHresult(abi_AppEvents_15(ptr, View, NewNodes))
    fun OnSelectionChange(View: CValuesRef<*>?, NewNodes: CValuesRef<*>?): Int = memScoped { OnSelectionChange(View?.getPointer(this), NewNodes?.getPointer(this)) }
    fun OnContextMenuExecuted(MenuItem: CPointer<*>?): Int = checkHresult(abi_AppEvents_16(ptr, MenuItem))
    fun OnContextMenuExecuted(MenuItem: CValuesRef<*>?): Int = memScoped { OnContextMenuExecuted(MenuItem?.getPointer(this)) }
    fun OnToolbarButtonClicked(): Int = checkHresult(abi_AppEvents_17(ptr))
    fun OnListUpdated(View: CPointer<*>?): Int = checkHresult(abi_AppEvents_18(ptr, View))
    fun OnListUpdated(View: CValuesRef<*>?): Int = memScoped { OnListUpdated(View?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde46cbddu, 0x53f5u, 0x4635u, 0xaf544fe71e923d3fuL)
    }
}

interface _AppEventsImpl : windows.win32.system.com.IDispatchImpl {
    fun OnQuit(Application: COpaquePointer?): Int
    fun OnDocumentOpen(Document: COpaquePointer?, New: Int): Int
    fun OnDocumentClose(Document: COpaquePointer?): Int
    fun OnSnapInAdded(Document: COpaquePointer?, SnapIn: COpaquePointer?): Int
    fun OnSnapInRemoved(Document: COpaquePointer?, SnapIn: COpaquePointer?): Int
    fun OnNewView(View: COpaquePointer?): Int
    fun OnViewClose(View: COpaquePointer?): Int
    fun OnViewChange(View: COpaquePointer?, NewOwnerNode: COpaquePointer?): Int
    fun OnSelectionChange(View: COpaquePointer?, NewNodes: COpaquePointer?): Int
    fun OnContextMenuExecuted(MenuItem: COpaquePointer?): Int
    fun OnToolbarButtonClicked(): Int
    fun OnListUpdated(View: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde46cbddu, 0x53f5u, 0x4635u, 0xaf544fe71e923d3fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xde46cbddu, 0x53f5u, 0x4635u, 0xaf544fe71e923d3fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnQuit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as _AppEventsImpl).OnDocumentOpen(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnDocumentClose(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnSnapInAdded(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnSnapInRemoved(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnNewView(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnViewClose(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnViewChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnSelectionChange(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnContextMenuExecuted(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnToolbarButtonClicked() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _AppEventsImpl).OnListUpdated(a0) } },
            ))
        }
    }
}

private fun abi_Application_7(self: COpaquePointer?): Unit = method(self, 7).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abi_Application_8(self: COpaquePointer?): Unit = method(self, 8).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abi_Application_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_Application_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_Application_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_Application_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_Application_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_Application_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abi_Application_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_Application_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abi_Application_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_Application_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class _Application(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Help(): Unit = abi_Application_7(ptr)
    fun Quit(): Unit = abi_Application_8(ptr)
    fun get_Document(Document: CPointer<*>?): Int = checkHresult(abi_Application_9(ptr, Document))
    fun get_Document(Document: CValuesRef<*>?): Int = memScoped { get_Document(Document?.getPointer(this)) }
    fun Load(Filename: CPointer<*>?): Int = checkHresult(abi_Application_10(ptr, Filename))
    fun Load(Filename: CValuesRef<*>?): Int = memScoped { Load(Filename?.getPointer(this)) }
    fun get_Frame(Frame: CPointer<*>?): Int = checkHresult(abi_Application_11(ptr, Frame))
    fun get_Frame(Frame: CValuesRef<*>?): Int = memScoped { get_Frame(Frame?.getPointer(this)) }
    fun get_Visible(Visible: CPointer<*>?): Int = checkHresult(abi_Application_12(ptr, Visible))
    fun get_Visible(Visible: CValuesRef<*>?): Int = memScoped { get_Visible(Visible?.getPointer(this)) }
    fun Show(): Int = checkHresult(abi_Application_13(ptr))
    fun Hide(): Int = checkHresult(abi_Application_14(ptr))
    fun get_UserControl(UserControl: CPointer<*>?): Int = checkHresult(abi_Application_15(ptr, UserControl))
    fun get_UserControl(UserControl: CValuesRef<*>?): Int = memScoped { get_UserControl(UserControl?.getPointer(this)) }
    fun put_UserControl(UserControl: Int): Int = checkHresult(abi_Application_16(ptr, UserControl))
    fun get_VersionMajor(VersionMajor: CPointer<*>?): Int = checkHresult(abi_Application_17(ptr, VersionMajor))
    fun get_VersionMajor(VersionMajor: CValuesRef<*>?): Int = memScoped { get_VersionMajor(VersionMajor?.getPointer(this)) }
    fun get_VersionMinor(VersionMinor: CPointer<*>?): Int = checkHresult(abi_Application_18(ptr, VersionMinor))
    fun get_VersionMinor(VersionMinor: CValuesRef<*>?): Int = memScoped { get_VersionMinor(VersionMinor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3afb9ccu, 0xb653u, 0x4741u, 0x86abf0470ec1384cuL)
    }
}

interface _ApplicationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Document(Document: COpaquePointer?): Int
    fun Load(Filename: COpaquePointer?): Int
    fun get_Frame(Frame: COpaquePointer?): Int
    fun get_Visible(Visible: COpaquePointer?): Int
    fun Show(): Int
    fun Hide(): Int
    fun get_UserControl(UserControl: COpaquePointer?): Int
    fun put_UserControl(UserControl: Int): Int
    fun get_VersionMajor(VersionMajor: COpaquePointer?): Int
    fun get_VersionMinor(VersionMinor: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3afb9ccu, 0xb653u, 0x4741u, 0x86abf0470ec1384cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa3afb9ccu, 0xb653u, 0x4741u, 0x86abf0470ec1384cuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).get_Document(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).get_Frame(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).get_Visible(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).Show() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).Hide() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).get_UserControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as _ApplicationImpl).put_UserControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).get_VersionMajor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ApplicationImpl).get_VersionMinor(a0) } },
            ))
        }
    }
}

typealias _ColumnSortOrder = Int

const val SortOrder_Ascending: Int = 0

const val SortOrder_Descending: Int = 1

typealias _DocumentMode = Int

const val DocumentMode_Author: Int = 0

const val DocumentMode_User: Int = 1

const val DocumentMode_User_MDI: Int = 2

const val DocumentMode_User_SDI: Int = 3

private fun abi_EventConnector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abi_EventConnector_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class _EventConnector(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun ConnectTo(Application: CPointer<*>?): Int = checkHresult(abi_EventConnector_7(ptr, Application))
    fun ConnectTo(Application: CValuesRef<*>?): Int = memScoped { ConnectTo(Application?.getPointer(this)) }
    fun Disconnect(): Int = checkHresult(abi_EventConnector_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0bccd30u, 0xde44u, 0x4528u, 0x8403a05a6a1cc8eauL)
    }
}

interface _EventConnectorImpl : windows.win32.system.com.IDispatchImpl {
    fun ConnectTo(Application: COpaquePointer?): Int
    fun Disconnect(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0bccd30u, 0xde44u, 0x4528u, 0x8403a05a6a1cc8eauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0bccd30u, 0xde44u, 0x4528u, 0x8403a05a6a1cc8eauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _EventConnectorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _EventConnectorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _EventConnectorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _EventConnectorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _EventConnectorImpl).ConnectTo(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as _EventConnectorImpl).Disconnect() } },
            ))
        }
    }
}

typealias _ExportListOptions = Int

const val ExportListOptions_Default: Int = 0

const val ExportListOptions_Unicode: Int = 1

const val ExportListOptions_TabDelimited: Int = 2

const val ExportListOptions_SelectedItemsOnly: Int = 4

typealias _ListViewMode = Int

const val ListMode_Small_Icons: Int = 0

const val ListMode_Large_Icons: Int = 1

const val ListMode_List: Int = 2

const val ListMode_Detail: Int = 3

const val ListMode_Filtered: Int = 4

typealias _ViewOptions = Int

const val ViewOption_Default: Int = 0

const val ViewOption_ScopeTreeHidden: Int = 1

const val ViewOption_NoToolBars: Int = 2

const val ViewOption_NotPersistable: Int = 4

const val ViewOption_ActionPaneHidden: Int = 8

