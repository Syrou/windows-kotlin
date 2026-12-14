@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.offlinefiles

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(4)

const val OFFLINEFILES_SYNC_STATE_LOCAL_KNOWN: UInt = 0x1u

const val OFFLINEFILES_SYNC_STATE_REMOTE_KNOWN: UInt = 0x2u

const val OFFLINEFILES_CHANGES_NONE: UInt = 0x0u

const val OFFLINEFILES_CHANGES_LOCAL_SIZE: UInt = 0x1u

const val OFFLINEFILES_CHANGES_LOCAL_ATTRIBUTES: UInt = 0x2u

const val OFFLINEFILES_CHANGES_LOCAL_TIME: UInt = 0x4u

const val OFFLINEFILES_CHANGES_REMOTE_SIZE: UInt = 0x8u

const val OFFLINEFILES_CHANGES_REMOTE_ATTRIBUTES: UInt = 0x10u

const val OFFLINEFILES_CHANGES_REMOTE_TIME: UInt = 0x20u

const val OFFLINEFILES_ITEM_FILTER_FLAG_MODIFIED_DATA: UInt = 0x1u

const val OFFLINEFILES_ITEM_FILTER_FLAG_MODIFIED_ATTRIBUTES: UInt = 0x2u

const val OFFLINEFILES_ITEM_FILTER_FLAG_MODIFIED: UInt = 0x4u

const val OFFLINEFILES_ITEM_FILTER_FLAG_CREATED: UInt = 0x8u

const val OFFLINEFILES_ITEM_FILTER_FLAG_DELETED: UInt = 0x10u

const val OFFLINEFILES_ITEM_FILTER_FLAG_DIRTY: UInt = 0x20u

const val OFFLINEFILES_ITEM_FILTER_FLAG_SPARSE: UInt = 0x40u

const val OFFLINEFILES_ITEM_FILTER_FLAG_FILE: UInt = 0x80u

const val OFFLINEFILES_ITEM_FILTER_FLAG_DIRECTORY: UInt = 0x100u

const val OFFLINEFILES_ITEM_FILTER_FLAG_PINNED_USER: UInt = 0x200u

const val OFFLINEFILES_ITEM_FILTER_FLAG_PINNED_OTHERS: UInt = 0x400u

const val OFFLINEFILES_ITEM_FILTER_FLAG_PINNED_COMPUTER: UInt = 0x800u

const val OFFLINEFILES_ITEM_FILTER_FLAG_PINNED: UInt = 0x1000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_GHOST: UInt = 0x2000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_SUSPENDED: UInt = 0x4000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_OFFLINE: UInt = 0x8000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_ONLINE: UInt = 0x10000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_USER_WRITE: UInt = 0x20000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_USER_READ: UInt = 0x40000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_USER_ANYACCESS: UInt = 0x80000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_OTHER_WRITE: UInt = 0x100000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_OTHER_READ: UInt = 0x200000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_OTHER_ANYACCESS: UInt = 0x400000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_GUEST_WRITE: UInt = 0x800000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_GUEST_READ: UInt = 0x1000000u

const val OFFLINEFILES_ITEM_FILTER_FLAG_GUEST_ANYACCESS: UInt = 0x2000000u

const val OFFLINEFILES_ITEM_QUERY_REMOTEINFO: UInt = 0x1u

const val OFFLINEFILES_ITEM_QUERY_CONNECTIONSTATE: UInt = 0x2u

const val OFFLINEFILES_ITEM_QUERY_LOCALDIRTYBYTECOUNT: UInt = 0x4u

const val OFFLINEFILES_ITEM_QUERY_REMOTEDIRTYBYTECOUNT: UInt = 0x8u

const val OFFLINEFILES_ITEM_QUERY_INCLUDETRANSPARENTCACHE: UInt = 0x10u

const val OFFLINEFILES_ITEM_QUERY_ATTEMPT_TRANSITIONONLINE: UInt = 0x20u

const val OFFLINEFILES_ITEM_QUERY_ADMIN: UInt = 0x80000000u

const val OFFLINEFILES_ENUM_FLAT: UInt = 0x1u

const val OFFLINEFILES_ENUM_FLAT_FILESONLY: UInt = 0x2u

const val OFFLINEFILES_SETTING_SCOPE_USER: UInt = 0x1u

const val OFFLINEFILES_SETTING_SCOPE_COMPUTER: UInt = 0x2u

const val OFFLINEFILES_SETTING_PinLinkTargets: String = "LinkTargetCaching"

const val OFFLINEFILES_PINLINKTARGETS_NEVER: UInt = 0x0u

const val OFFLINEFILES_PINLINKTARGETS_EXPLICIT: UInt = 0x1u

const val OFFLINEFILES_PINLINKTARGETS_ALWAYS: UInt = 0x2u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_FILLSPARSE: UInt = 0x1u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_SYNCIN: UInt = 0x2u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_SYNCOUT: UInt = 0x4u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_PINNEWFILES: UInt = 0x8u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_PINLINKTARGETS: UInt = 0x10u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_PINFORUSER: UInt = 0x20u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_PINFORUSER_POLICY: UInt = 0x40u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_PINFORALL: UInt = 0x80u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_PINFORREDIR: UInt = 0x100u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_LOWPRIORITY: UInt = 0x200u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_ASYNCPROGRESS: UInt = 0x400u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_INTERACTIVE: UInt = 0x800u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_CONSOLE: UInt = 0x1000u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_SKIPSUSPENDEDDIRS: UInt = 0x2000u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_BACKGROUND: UInt = 0x10000u

const val OFFLINEFILES_SYNC_CONTROL_FLAG_NONEWFILESOUT: UInt = 0x20000u

const val OFFLINEFILES_SYNC_CONTROL_CR_MASK: UInt = 0xf0000000u

const val OFFLINEFILES_SYNC_CONTROL_CR_DEFAULT: UInt = 0x0u

const val OFFLINEFILES_SYNC_CONTROL_CR_KEEPLOCAL: UInt = 0x10000000u

const val OFFLINEFILES_SYNC_CONTROL_CR_KEEPREMOTE: UInt = 0x20000000u

const val OFFLINEFILES_SYNC_CONTROL_CR_KEEPLATEST: UInt = 0x30000000u

const val OFFLINEFILES_PIN_CONTROL_FLAG_FORUSER: UInt = 0x20u

const val OFFLINEFILES_PIN_CONTROL_FLAG_FORUSER_POLICY: UInt = 0x40u

const val OFFLINEFILES_PIN_CONTROL_FLAG_FORALL: UInt = 0x80u

const val OFFLINEFILES_PIN_CONTROL_FLAG_FORREDIR: UInt = 0x100u

const val OFFLINEFILES_PIN_CONTROL_FLAG_FILL: UInt = 0x1u

const val OFFLINEFILES_PIN_CONTROL_FLAG_LOWPRIORITY: UInt = 0x200u

const val OFFLINEFILES_PIN_CONTROL_FLAG_ASYNCPROGRESS: UInt = 0x400u

const val OFFLINEFILES_PIN_CONTROL_FLAG_INTERACTIVE: UInt = 0x800u

const val OFFLINEFILES_PIN_CONTROL_FLAG_CONSOLE: UInt = 0x1000u

const val OFFLINEFILES_PIN_CONTROL_FLAG_PINLINKTARGETS: UInt = 0x10u

const val OFFLINEFILES_PIN_CONTROL_FLAG_BACKGROUND: UInt = 0x10000u

const val OFFLINEFILES_ENCRYPTION_CONTROL_FLAG_LOWPRIORITY: UInt = 0x200u

const val OFFLINEFILES_ENCRYPTION_CONTROL_FLAG_ASYNCPROGRESS: UInt = 0x400u

const val OFFLINEFILES_ENCRYPTION_CONTROL_FLAG_INTERACTIVE: UInt = 0x800u

const val OFFLINEFILES_ENCRYPTION_CONTROL_FLAG_CONSOLE: UInt = 0x1000u

const val OFFLINEFILES_ENCRYPTION_CONTROL_FLAG_BACKGROUND: UInt = 0x10000u

const val OFFLINEFILES_DELETE_FLAG_NOAUTOCACHED: UInt = 0x1u

const val OFFLINEFILES_DELETE_FLAG_NOPINNED: UInt = 0x2u

const val OFFLINEFILES_DELETE_FLAG_DELMODIFIED: UInt = 0x4u

const val OFFLINEFILES_DELETE_FLAG_ADMIN: UInt = 0x80000000u

const val OFFLINEFILES_TRANSITION_FLAG_INTERACTIVE: UInt = 0x1u

const val OFFLINEFILES_TRANSITION_FLAG_CONSOLE: UInt = 0x2u

const val OFFLINEFILES_SYNC_ITEM_CHANGE_NONE: UInt = 0x0u

const val OFFLINEFILES_SYNC_ITEM_CHANGE_CHANGETIME: UInt = 0x1u

const val OFFLINEFILES_SYNC_ITEM_CHANGE_WRITETIME: UInt = 0x2u

const val OFFLINEFILES_SYNC_ITEM_CHANGE_FILESIZE: UInt = 0x4u

const val OFFLINEFILES_SYNC_ITEM_CHANGE_ATTRIBUTES: UInt = 0x8u

fun OfflineFilesEnable(bEnable: Int, pbRebootRequired: CPointer<*>?): UInt = proc(procs, 0, "CSCAPI.dll", "OfflineFilesEnable").toCPointer<CFunction<(Int, Long) -> Int>>()!!(bEnable, address(pbRebootRequired)).toUInt()

fun OfflineFilesEnable(bEnable: Int, pbRebootRequired: CValuesRef<*>?): UInt = memScoped { OfflineFilesEnable(bEnable, pbRebootRequired?.getPointer(this)) }

fun OfflineFilesStart(): UInt = proc(procs, 1, "CSCAPI.dll", "OfflineFilesStart").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun OfflineFilesQueryStatus(pbActive: CPointer<*>?, pbEnabled: CPointer<*>?): UInt = proc(procs, 2, "CSCAPI.dll", "OfflineFilesQueryStatus").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pbActive), address(pbEnabled)).toUInt()

fun OfflineFilesQueryStatus(pbActive: CValuesRef<*>?, pbEnabled: CValuesRef<*>?): UInt = memScoped { OfflineFilesQueryStatus(pbActive?.getPointer(this), pbEnabled?.getPointer(this)) }

fun OfflineFilesQueryStatusEx(pbActive: CPointer<*>?, pbEnabled: CPointer<*>?, pbAvailable: CPointer<*>?): UInt = proc(procs, 3, "CSCAPI.dll", "OfflineFilesQueryStatusEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pbActive), address(pbEnabled), address(pbAvailable)).toUInt()

fun OfflineFilesQueryStatusEx(pbActive: CValuesRef<*>?, pbEnabled: CValuesRef<*>?, pbAvailable: CValuesRef<*>?): UInt = memScoped { OfflineFilesQueryStatusEx(pbActive?.getPointer(this), pbEnabled?.getPointer(this), pbAvailable?.getPointer(this)) }

private fun abiIEnumOfflineFilesItems_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumOfflineFilesItems_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumOfflineFilesItems_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumOfflineFilesItems_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumOfflineFilesItems(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumOfflineFilesItems_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumOfflineFilesItems_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumOfflineFilesItems_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumOfflineFilesItems_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda70e815u, 0xc361u, 0x4407u, 0xbc0b0d7046e5f2cduL)
    }
}

interface IEnumOfflineFilesItemsImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda70e815u, 0xc361u, 0x4407u, 0xbc0b0d7046e5f2cduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xda70e815u, 0xc361u, 0x4407u, 0xbc0b0d7046e5f2cduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumOfflineFilesItemsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumOfflineFilesItemsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumOfflineFilesItemsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumOfflineFilesItemsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIEnumOfflineFilesSettings_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumOfflineFilesSettings_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumOfflineFilesSettings_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumOfflineFilesSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumOfflineFilesSettings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumOfflineFilesSettings_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumOfflineFilesSettings_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumOfflineFilesSettings_5(ptr))
    fun Clone(ppenum: CPointer<*>?): Int = checkHresult(abiIEnumOfflineFilesSettings_6(ptr, ppenum))
    fun Clone(ppenum: CValuesRef<*>?): Int = memScoped { Clone(ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x729680c4u, 0x1a38u, 0x47bcu, 0x9e5c02c51562ac30uL)
    }
}

interface IEnumOfflineFilesSettingsImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x729680c4u, 0x1a38u, 0x47bcu, 0x9e5c02c51562ac30uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x729680c4u, 0x1a38u, 0x47bcu, 0x9e5c02c51562ac30uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumOfflineFilesSettingsImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumOfflineFilesSettingsImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumOfflineFilesSettingsImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumOfflineFilesSettingsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesCache_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, a4.toInt(), address(a5), address(a6), address(a7))

private fun abiIOfflineFilesCache_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: Int, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3, address(a4))

private fun abiIOfflineFilesCache_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: Int, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4, address(a5))

private fun abiIOfflineFilesCache_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: Int, a5: UInt, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, a4, a5.toInt(), address(a6))

private fun abiIOfflineFilesCache_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: Int, a5: UInt, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, a4, a5.toInt(), address(a6))

private fun abiIOfflineFilesCache_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesCache_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3, address(a4))

private fun abiIOfflineFilesCache_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIOfflineFilesCache_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIOfflineFilesCache_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIOfflineFilesCache_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesCache_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIOfflineFilesCache_15(self: COpaquePointer?, a0: ULong, a1: ULong): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong())

private fun abiIOfflineFilesCache_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesCache_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesCache_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesCache_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IOfflineFilesCache(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Synchronize(hwndParent: CPointer<*>?, rgpszPaths: CPointer<*>?, cPaths: UInt, bAsync: Int, dwSyncControl: UInt, pISyncConflictHandler: CPointer<*>?, pIProgress: CPointer<*>?, pSyncId: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_3(ptr, hwndParent, rgpszPaths, cPaths, bAsync, dwSyncControl, pISyncConflictHandler, pIProgress, pSyncId))
    fun Synchronize(hwndParent: CValuesRef<*>?, rgpszPaths: CValuesRef<*>?, cPaths: UInt, bAsync: Int, dwSyncControl: UInt, pISyncConflictHandler: CValuesRef<*>?, pIProgress: CValuesRef<*>?, pSyncId: CValuesRef<*>?): Int = memScoped { Synchronize(hwndParent?.getPointer(this), rgpszPaths?.getPointer(this), cPaths, bAsync, dwSyncControl, pISyncConflictHandler?.getPointer(this), pIProgress?.getPointer(this), pSyncId?.getPointer(this)) }
    fun DeleteItems(rgpszPaths: CPointer<*>?, cPaths: UInt, dwFlags: UInt, bAsync: Int, pIProgress: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_4(ptr, rgpszPaths, cPaths, dwFlags, bAsync, pIProgress))
    fun DeleteItems(rgpszPaths: CValuesRef<*>?, cPaths: UInt, dwFlags: UInt, bAsync: Int, pIProgress: CValuesRef<*>?): Int = memScoped { DeleteItems(rgpszPaths?.getPointer(this), cPaths, dwFlags, bAsync, pIProgress?.getPointer(this)) }
    fun DeleteItemsForUser(pszUser: CPointer<*>?, rgpszPaths: CPointer<*>?, cPaths: UInt, dwFlags: UInt, bAsync: Int, pIProgress: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_5(ptr, pszUser, rgpszPaths, cPaths, dwFlags, bAsync, pIProgress))
    fun DeleteItemsForUser(pszUser: CValuesRef<*>?, rgpszPaths: CValuesRef<*>?, cPaths: UInt, dwFlags: UInt, bAsync: Int, pIProgress: CValuesRef<*>?): Int = memScoped { DeleteItemsForUser(pszUser?.getPointer(this), rgpszPaths?.getPointer(this), cPaths, dwFlags, bAsync, pIProgress?.getPointer(this)) }
    fun Pin(hwndParent: CPointer<*>?, rgpszPaths: CPointer<*>?, cPaths: UInt, bDeep: Int, bAsync: Int, dwPinControlFlags: UInt, pIProgress: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_6(ptr, hwndParent, rgpszPaths, cPaths, bDeep, bAsync, dwPinControlFlags, pIProgress))
    fun Pin(hwndParent: CValuesRef<*>?, rgpszPaths: CValuesRef<*>?, cPaths: UInt, bDeep: Int, bAsync: Int, dwPinControlFlags: UInt, pIProgress: CValuesRef<*>?): Int = memScoped { Pin(hwndParent?.getPointer(this), rgpszPaths?.getPointer(this), cPaths, bDeep, bAsync, dwPinControlFlags, pIProgress?.getPointer(this)) }
    fun Unpin(hwndParent: CPointer<*>?, rgpszPaths: CPointer<*>?, cPaths: UInt, bDeep: Int, bAsync: Int, dwPinControlFlags: UInt, pIProgress: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_7(ptr, hwndParent, rgpszPaths, cPaths, bDeep, bAsync, dwPinControlFlags, pIProgress))
    fun Unpin(hwndParent: CValuesRef<*>?, rgpszPaths: CValuesRef<*>?, cPaths: UInt, bDeep: Int, bAsync: Int, dwPinControlFlags: UInt, pIProgress: CValuesRef<*>?): Int = memScoped { Unpin(hwndParent?.getPointer(this), rgpszPaths?.getPointer(this), cPaths, bDeep, bAsync, dwPinControlFlags, pIProgress?.getPointer(this)) }
    fun GetEncryptionStatus(pbEncrypted: CPointer<*>?, pbPartial: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_8(ptr, pbEncrypted, pbPartial))
    fun GetEncryptionStatus(pbEncrypted: CValuesRef<*>?, pbPartial: CValuesRef<*>?): Int = memScoped { GetEncryptionStatus(pbEncrypted?.getPointer(this), pbPartial?.getPointer(this)) }
    fun Encrypt(hwndParent: CPointer<*>?, bEncrypt: Int, dwEncryptionControlFlags: UInt, bAsync: Int, pIProgress: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_9(ptr, hwndParent, bEncrypt, dwEncryptionControlFlags, bAsync, pIProgress))
    fun Encrypt(hwndParent: CValuesRef<*>?, bEncrypt: Int, dwEncryptionControlFlags: UInt, bAsync: Int, pIProgress: CValuesRef<*>?): Int = memScoped { Encrypt(hwndParent?.getPointer(this), bEncrypt, dwEncryptionControlFlags, bAsync, pIProgress?.getPointer(this)) }
    fun FindItem(pszPath: CPointer<*>?, dwQueryFlags: UInt, ppItem: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_10(ptr, pszPath, dwQueryFlags, ppItem))
    fun FindItem(pszPath: CValuesRef<*>?, dwQueryFlags: UInt, ppItem: CValuesRef<*>?): Int = memScoped { FindItem(pszPath?.getPointer(this), dwQueryFlags, ppItem?.getPointer(this)) }
    fun FindItemEx(pszPath: CPointer<*>?, pIncludeFileFilter: CPointer<*>?, pIncludeDirFilter: CPointer<*>?, pExcludeFileFilter: CPointer<*>?, pExcludeDirFilter: CPointer<*>?, dwQueryFlags: UInt, ppItem: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_11(ptr, pszPath, pIncludeFileFilter, pIncludeDirFilter, pExcludeFileFilter, pExcludeDirFilter, dwQueryFlags, ppItem))
    fun FindItemEx(pszPath: CValuesRef<*>?, pIncludeFileFilter: CValuesRef<*>?, pIncludeDirFilter: CValuesRef<*>?, pExcludeFileFilter: CValuesRef<*>?, pExcludeDirFilter: CValuesRef<*>?, dwQueryFlags: UInt, ppItem: CValuesRef<*>?): Int = memScoped { FindItemEx(pszPath?.getPointer(this), pIncludeFileFilter?.getPointer(this), pIncludeDirFilter?.getPointer(this), pExcludeFileFilter?.getPointer(this), pExcludeDirFilter?.getPointer(this), dwQueryFlags, ppItem?.getPointer(this)) }
    fun RenameItem(pszPathOriginal: CPointer<*>?, pszPathNew: CPointer<*>?, bReplaceIfExists: Int): Int = checkHresult(abiIOfflineFilesCache_12(ptr, pszPathOriginal, pszPathNew, bReplaceIfExists))
    fun RenameItem(pszPathOriginal: CValuesRef<*>?, pszPathNew: CValuesRef<*>?, bReplaceIfExists: Int): Int = memScoped { RenameItem(pszPathOriginal?.getPointer(this), pszPathNew?.getPointer(this), bReplaceIfExists) }
    fun GetLocation(ppszPath: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_13(ptr, ppszPath))
    fun GetLocation(ppszPath: CValuesRef<*>?): Int = memScoped { GetLocation(ppszPath?.getPointer(this)) }
    fun GetDiskSpaceInformation(pcbVolumeTotal: CPointer<*>?, pcbLimit: CPointer<*>?, pcbUsed: CPointer<*>?, pcbUnpinnedLimit: CPointer<*>?, pcbUnpinnedUsed: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_14(ptr, pcbVolumeTotal, pcbLimit, pcbUsed, pcbUnpinnedLimit, pcbUnpinnedUsed))
    fun GetDiskSpaceInformation(pcbVolumeTotal: CValuesRef<*>?, pcbLimit: CValuesRef<*>?, pcbUsed: CValuesRef<*>?, pcbUnpinnedLimit: CValuesRef<*>?, pcbUnpinnedUsed: CValuesRef<*>?): Int = memScoped { GetDiskSpaceInformation(pcbVolumeTotal?.getPointer(this), pcbLimit?.getPointer(this), pcbUsed?.getPointer(this), pcbUnpinnedLimit?.getPointer(this), pcbUnpinnedUsed?.getPointer(this)) }
    fun SetDiskSpaceLimits(cbLimit: ULong, cbUnpinnedLimit: ULong): Int = checkHresult(abiIOfflineFilesCache_15(ptr, cbLimit, cbUnpinnedLimit))
    fun ProcessAdminPinPolicy(pPinProgress: CPointer<*>?, pUnpinProgress: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_16(ptr, pPinProgress, pUnpinProgress))
    fun ProcessAdminPinPolicy(pPinProgress: CValuesRef<*>?, pUnpinProgress: CValuesRef<*>?): Int = memScoped { ProcessAdminPinPolicy(pPinProgress?.getPointer(this), pUnpinProgress?.getPointer(this)) }
    fun GetSettingObject(pszSettingName: CPointer<*>?, ppSetting: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_17(ptr, pszSettingName, ppSetting))
    fun GetSettingObject(pszSettingName: CValuesRef<*>?, ppSetting: CValuesRef<*>?): Int = memScoped { GetSettingObject(pszSettingName?.getPointer(this), ppSetting?.getPointer(this)) }
    fun EnumSettingObjects(ppEnum: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_18(ptr, ppEnum))
    fun EnumSettingObjects(ppEnum: CValuesRef<*>?): Int = memScoped { EnumSettingObjects(ppEnum?.getPointer(this)) }
    fun IsPathCacheable(pszPath: CPointer<*>?, pbCacheable: CPointer<*>?, pShareCachingMode: CPointer<*>?): Int = checkHresult(abiIOfflineFilesCache_19(ptr, pszPath, pbCacheable, pShareCachingMode))
    fun IsPathCacheable(pszPath: CValuesRef<*>?, pbCacheable: CValuesRef<*>?, pShareCachingMode: CValuesRef<*>?): Int = memScoped { IsPathCacheable(pszPath?.getPointer(this), pbCacheable?.getPointer(this), pShareCachingMode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x855d6203u, 0x7914u, 0x48b9u, 0x8d404c56f5acffc5uL)
    }
}

interface IOfflineFilesCacheImpl {
    fun Synchronize(hwndParent: COpaquePointer?, rgpszPaths: COpaquePointer?, cPaths: UInt, bAsync: Int, dwSyncControl: UInt, pISyncConflictHandler: COpaquePointer?, pIProgress: COpaquePointer?, pSyncId: COpaquePointer?): Int
    fun DeleteItems(rgpszPaths: COpaquePointer?, cPaths: UInt, dwFlags: UInt, bAsync: Int, pIProgress: COpaquePointer?): Int
    fun DeleteItemsForUser(pszUser: COpaquePointer?, rgpszPaths: COpaquePointer?, cPaths: UInt, dwFlags: UInt, bAsync: Int, pIProgress: COpaquePointer?): Int
    fun Pin(hwndParent: COpaquePointer?, rgpszPaths: COpaquePointer?, cPaths: UInt, bDeep: Int, bAsync: Int, dwPinControlFlags: UInt, pIProgress: COpaquePointer?): Int
    fun Unpin(hwndParent: COpaquePointer?, rgpszPaths: COpaquePointer?, cPaths: UInt, bDeep: Int, bAsync: Int, dwPinControlFlags: UInt, pIProgress: COpaquePointer?): Int
    fun GetEncryptionStatus(pbEncrypted: COpaquePointer?, pbPartial: COpaquePointer?): Int
    fun Encrypt(hwndParent: COpaquePointer?, bEncrypt: Int, dwEncryptionControlFlags: UInt, bAsync: Int, pIProgress: COpaquePointer?): Int
    fun FindItem(pszPath: COpaquePointer?, dwQueryFlags: UInt, ppItem: COpaquePointer?): Int
    fun FindItemEx(pszPath: COpaquePointer?, pIncludeFileFilter: COpaquePointer?, pIncludeDirFilter: COpaquePointer?, pExcludeFileFilter: COpaquePointer?, pExcludeDirFilter: COpaquePointer?, dwQueryFlags: UInt, ppItem: COpaquePointer?): Int
    fun RenameItem(pszPathOriginal: COpaquePointer?, pszPathNew: COpaquePointer?, bReplaceIfExists: Int): Int
    fun GetLocation(ppszPath: COpaquePointer?): Int
    fun GetDiskSpaceInformation(pcbVolumeTotal: COpaquePointer?, pcbLimit: COpaquePointer?, pcbUsed: COpaquePointer?, pcbUnpinnedLimit: COpaquePointer?, pcbUnpinnedUsed: COpaquePointer?): Int
    fun SetDiskSpaceLimits(cbLimit: ULong, cbUnpinnedLimit: ULong): Int
    fun ProcessAdminPinPolicy(pPinProgress: COpaquePointer?, pUnpinProgress: COpaquePointer?): Int
    fun GetSettingObject(pszSettingName: COpaquePointer?, ppSetting: COpaquePointer?): Int
    fun EnumSettingObjects(ppEnum: COpaquePointer?): Int
    fun IsPathCacheable(pszPath: COpaquePointer?, pbCacheable: COpaquePointer?, pShareCachingMode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x855d6203u, 0x7914u, 0x48b9u, 0x8d404c56f5acffc5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x855d6203u, 0x7914u, 0x48b9u, 0x8d404c56f5acffc5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).Synchronize(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).DeleteItems(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).DeleteItemsForUser(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).Pin(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).Unpin(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).GetEncryptionStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).Encrypt(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).FindItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).FindItemEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesCacheImpl).RenameItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).GetLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).GetDiskSpaceInformation(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as IOfflineFilesCacheImpl).SetDiskSpaceLimits(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).ProcessAdminPinPolicy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).GetSettingObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).EnumSettingObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCacheImpl).IsPathCacheable(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIOfflineFilesCache2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IOfflineFilesCache2(ptr: COpaquePointer) : IOfflineFilesCache(ptr) {
    fun RenameItemEx(pszPathOriginal: CPointer<*>?, pszPathNew: CPointer<*>?, bReplaceIfExists: Int): Int = checkHresult(abiIOfflineFilesCache2_20(ptr, pszPathOriginal, pszPathNew, bReplaceIfExists))
    fun RenameItemEx(pszPathOriginal: CValuesRef<*>?, pszPathNew: CValuesRef<*>?, bReplaceIfExists: Int): Int = memScoped { RenameItemEx(pszPathOriginal?.getPointer(this), pszPathNew?.getPointer(this), bReplaceIfExists) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c075039u, 0x1551u, 0x4ed9u, 0x878156705c04d3c0uL)
    }
}

interface IOfflineFilesCache2Impl : IOfflineFilesCacheImpl {
    fun RenameItemEx(pszPathOriginal: COpaquePointer?, pszPathNew: COpaquePointer?, bReplaceIfExists: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c075039u, 0x1551u, 0x4ed9u, 0x878156705c04d3c0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c075039u, 0x1551u, 0x4ed9u, 0x878156705c04d3c0uL), guidOf(0x855d6203u, 0x7914u, 0x48b9u, 0x8d404c56f5acffc5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).Synchronize(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).DeleteItems(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).DeleteItemsForUser(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).Pin(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: Int, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).Unpin(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).GetEncryptionStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).Encrypt(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).FindItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).FindItemEx(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesCache2Impl).RenameItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).GetLocation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).GetDiskSpaceInformation(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong -> implemented(self) { (it as IOfflineFilesCache2Impl).SetDiskSpaceLimits(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).ProcessAdminPinPolicy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).GetSettingObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).EnumSettingObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOfflineFilesCache2Impl).IsPathCacheable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesCache2Impl).RenameItemEx(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIOfflineFilesChangeInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesChangeInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesChangeInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesChangeInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesChangeInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesChangeInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesChangeInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsDirty(pbDirty: CPointer<*>?): Int = checkHresult(abiIOfflineFilesChangeInfo_3(ptr, pbDirty))
    fun IsDirty(pbDirty: CValuesRef<*>?): Int = memScoped { IsDirty(pbDirty?.getPointer(this)) }
    fun IsDeletedOffline(pbDeletedOffline: CPointer<*>?): Int = checkHresult(abiIOfflineFilesChangeInfo_4(ptr, pbDeletedOffline))
    fun IsDeletedOffline(pbDeletedOffline: CValuesRef<*>?): Int = memScoped { IsDeletedOffline(pbDeletedOffline?.getPointer(this)) }
    fun IsCreatedOffline(pbCreatedOffline: CPointer<*>?): Int = checkHresult(abiIOfflineFilesChangeInfo_5(ptr, pbCreatedOffline))
    fun IsCreatedOffline(pbCreatedOffline: CValuesRef<*>?): Int = memScoped { IsCreatedOffline(pbCreatedOffline?.getPointer(this)) }
    fun IsLocallyModifiedData(pbLocallyModifiedData: CPointer<*>?): Int = checkHresult(abiIOfflineFilesChangeInfo_6(ptr, pbLocallyModifiedData))
    fun IsLocallyModifiedData(pbLocallyModifiedData: CValuesRef<*>?): Int = memScoped { IsLocallyModifiedData(pbLocallyModifiedData?.getPointer(this)) }
    fun IsLocallyModifiedAttributes(pbLocallyModifiedAttributes: CPointer<*>?): Int = checkHresult(abiIOfflineFilesChangeInfo_7(ptr, pbLocallyModifiedAttributes))
    fun IsLocallyModifiedAttributes(pbLocallyModifiedAttributes: CValuesRef<*>?): Int = memScoped { IsLocallyModifiedAttributes(pbLocallyModifiedAttributes?.getPointer(this)) }
    fun IsLocallyModifiedTime(pbLocallyModifiedTime: CPointer<*>?): Int = checkHresult(abiIOfflineFilesChangeInfo_8(ptr, pbLocallyModifiedTime))
    fun IsLocallyModifiedTime(pbLocallyModifiedTime: CValuesRef<*>?): Int = memScoped { IsLocallyModifiedTime(pbLocallyModifiedTime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa96e6fa4u, 0xe0d1u, 0x4c29u, 0x960bee508fe68c72uL)
    }
}

interface IOfflineFilesChangeInfoImpl {
    fun IsDirty(pbDirty: COpaquePointer?): Int
    fun IsDeletedOffline(pbDeletedOffline: COpaquePointer?): Int
    fun IsCreatedOffline(pbCreatedOffline: COpaquePointer?): Int
    fun IsLocallyModifiedData(pbLocallyModifiedData: COpaquePointer?): Int
    fun IsLocallyModifiedAttributes(pbLocallyModifiedAttributes: COpaquePointer?): Int
    fun IsLocallyModifiedTime(pbLocallyModifiedTime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa96e6fa4u, 0xe0d1u, 0x4c29u, 0x960bee508fe68c72uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa96e6fa4u, 0xe0d1u, 0x4c29u, 0x960bee508fe68c72uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesChangeInfoImpl).IsDirty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesChangeInfoImpl).IsDeletedOffline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesChangeInfoImpl).IsCreatedOffline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesChangeInfoImpl).IsLocallyModifiedData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesChangeInfoImpl).IsLocallyModifiedAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesChangeInfoImpl).IsLocallyModifiedTime(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesConnectionInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesConnectionInfo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2)

private fun abiIOfflineFilesConnectionInfo_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIOfflineFilesConnectionInfo_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3))

open class IOfflineFilesConnectionInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetConnectState(pConnectState: CPointer<*>?, pOfflineReason: CPointer<*>?): Int = checkHresult(abiIOfflineFilesConnectionInfo_3(ptr, pConnectState, pOfflineReason))
    fun GetConnectState(pConnectState: CValuesRef<*>?, pOfflineReason: CValuesRef<*>?): Int = memScoped { GetConnectState(pConnectState?.getPointer(this), pOfflineReason?.getPointer(this)) }
    fun SetConnectState(hwndParent: CPointer<*>?, dwFlags: UInt, ConnectState: Int): Int = checkHresult(abiIOfflineFilesConnectionInfo_4(ptr, hwndParent, dwFlags, ConnectState))
    fun SetConnectState(hwndParent: CValuesRef<*>?, dwFlags: UInt, ConnectState: Int): Int = memScoped { SetConnectState(hwndParent?.getPointer(this), dwFlags, ConnectState) }
    fun TransitionOnline(hwndParent: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIOfflineFilesConnectionInfo_5(ptr, hwndParent, dwFlags))
    fun TransitionOnline(hwndParent: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { TransitionOnline(hwndParent?.getPointer(this), dwFlags) }
    fun TransitionOffline(hwndParent: CPointer<*>?, dwFlags: UInt, bForceOpenFilesClosed: Int, pbOpenFilesPreventedTransition: CPointer<*>?): Int = checkHresult(abiIOfflineFilesConnectionInfo_6(ptr, hwndParent, dwFlags, bForceOpenFilesClosed, pbOpenFilesPreventedTransition))
    fun TransitionOffline(hwndParent: CValuesRef<*>?, dwFlags: UInt, bForceOpenFilesClosed: Int, pbOpenFilesPreventedTransition: CValuesRef<*>?): Int = memScoped { TransitionOffline(hwndParent?.getPointer(this), dwFlags, bForceOpenFilesClosed, pbOpenFilesPreventedTransition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefb23a09u, 0xa867u, 0x4be8u, 0x83a686969a7d0856uL)
    }
}

interface IOfflineFilesConnectionInfoImpl {
    fun GetConnectState(pConnectState: COpaquePointer?, pOfflineReason: COpaquePointer?): Int
    fun SetConnectState(hwndParent: COpaquePointer?, dwFlags: UInt, ConnectState: Int): Int
    fun TransitionOnline(hwndParent: COpaquePointer?, dwFlags: UInt): Int
    fun TransitionOffline(hwndParent: COpaquePointer?, dwFlags: UInt, bForceOpenFilesClosed: Int, pbOpenFilesPreventedTransition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xefb23a09u, 0xa867u, 0x4be8u, 0x83a686969a7d0856uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xefb23a09u, 0xa867u, 0x4be8u, 0x83a686969a7d0856uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesConnectionInfoImpl).GetConnectState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int -> implemented(self) { (it as IOfflineFilesConnectionInfoImpl).SetConnectState(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IOfflineFilesConnectionInfoImpl).TransitionOnline(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IOfflineFilesConnectionInfoImpl).TransitionOffline(a0, a1, a2, a3) } },
            ))
        }
    }
}

open class IOfflineFilesDirectoryItem(ptr: COpaquePointer) : IOfflineFilesItem(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2273597au, 0xa08cu, 0x4a00u, 0xa37ac1ae4e9a1cfduL)
    }
}

interface IOfflineFilesDirectoryItemImpl : IOfflineFilesItemImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2273597au, 0xa08cu, 0x4a00u, 0xa37ac1ae4e9a1cfduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2273597au, 0xa08cu, 0x4a00u, 0xa37ac1ae4e9a1cfduL), guidOf(0x4a753da6u, 0xe044u, 0x4f12u, 0xa7185d14d079a906uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesDirectoryItemImpl).GetItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesDirectoryItemImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesDirectoryItemImpl).GetParentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesDirectoryItemImpl).Refresh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesDirectoryItemImpl).IsMarkedForDeletion(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesDirtyInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesDirtyInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesDirtyInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LocalDirtyByteCount(pDirtyByteCount: CPointer<*>?): Int = checkHresult(abiIOfflineFilesDirtyInfo_3(ptr, pDirtyByteCount))
    fun LocalDirtyByteCount(pDirtyByteCount: CValuesRef<*>?): Int = memScoped { LocalDirtyByteCount(pDirtyByteCount?.getPointer(this)) }
    fun RemoteDirtyByteCount(pDirtyByteCount: CPointer<*>?): Int = checkHresult(abiIOfflineFilesDirtyInfo_4(ptr, pDirtyByteCount))
    fun RemoteDirtyByteCount(pDirtyByteCount: CValuesRef<*>?): Int = memScoped { RemoteDirtyByteCount(pDirtyByteCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf50ce33u, 0xbac9u, 0x4eaau, 0xa11dda0e527d047duL)
    }
}

interface IOfflineFilesDirtyInfoImpl {
    fun LocalDirtyByteCount(pDirtyByteCount: COpaquePointer?): Int
    fun RemoteDirtyByteCount(pDirtyByteCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf50ce33u, 0xbac9u, 0x4eaau, 0xa11dda0e527d047duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf50ce33u, 0xbac9u, 0x4eaau, 0xa11dda0e527d047duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesDirtyInfoImpl).LocalDirtyByteCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesDirtyInfoImpl).RemoteDirtyByteCount(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesErrorInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesErrorInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesErrorInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRawData(ppBlob: CPointer<*>?): Int = checkHresult(abiIOfflineFilesErrorInfo_3(ptr, ppBlob))
    fun GetRawData(ppBlob: CValuesRef<*>?): Int = memScoped { GetRawData(ppBlob?.getPointer(this)) }
    fun GetDescription(ppszDescription: CPointer<*>?): Int = checkHresult(abiIOfflineFilesErrorInfo_4(ptr, ppszDescription))
    fun GetDescription(ppszDescription: CValuesRef<*>?): Int = memScoped { GetDescription(ppszDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7112fa5fu, 0x7571u, 0x435au, 0x8eb7195c7c1429bcuL)
    }
}

interface IOfflineFilesErrorInfoImpl {
    fun GetRawData(ppBlob: COpaquePointer?): Int
    fun GetDescription(ppszDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7112fa5fu, 0x7571u, 0x435au, 0x8eb7195c7c1429bcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7112fa5fu, 0x7571u, 0x435au, 0x8eb7195c7c1429bcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesErrorInfoImpl).GetRawData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesErrorInfoImpl).GetDescription(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesEvents_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIOfflineFilesEvents_7(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2, a3)

private fun abiIOfflineFilesEvents_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesEvents_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIOfflineFilesEvents_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIOfflineFilesEvents_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIOfflineFilesEvents_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIOfflineFilesEvents_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOfflineFilesEvents_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOfflineFilesEvents_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOfflineFilesEvents_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOfflineFilesEvents_19(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOfflineFilesEvents_20(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOfflineFilesEvents_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOfflineFilesEvents_22(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiIOfflineFilesEvents_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOfflineFilesEvents_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIOfflineFilesEvents_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIOfflineFilesEvents_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IOfflineFilesEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CacheMoved(pszOldPath: CPointer<*>?, pszNewPath: CPointer<*>?): Int = checkHresult(abiIOfflineFilesEvents_3(ptr, pszOldPath, pszNewPath))
    fun CacheMoved(pszOldPath: CValuesRef<*>?, pszNewPath: CValuesRef<*>?): Int = memScoped { CacheMoved(pszOldPath?.getPointer(this), pszNewPath?.getPointer(this)) }
    fun CacheIsFull(): Int = checkHresult(abiIOfflineFilesEvents_4(ptr))
    fun CacheIsCorrupted(): Int = checkHresult(abiIOfflineFilesEvents_5(ptr))
    fun Enabled(bEnabled: Int): Int = checkHresult(abiIOfflineFilesEvents_6(ptr, bEnabled))
    fun EncryptionChanged(bWasEncrypted: Int, bWasPartial: Int, bIsEncrypted: Int, bIsPartial: Int): Int = checkHresult(abiIOfflineFilesEvents_7(ptr, bWasEncrypted, bWasPartial, bIsEncrypted, bIsPartial))
    fun SyncBegin(rSyncId: CPointer<*>?): Int = checkHresult(abiIOfflineFilesEvents_8(ptr, rSyncId))
    fun SyncBegin(rSyncId: CValuesRef<*>?): Int = memScoped { SyncBegin(rSyncId?.getPointer(this)) }
    fun SyncFileResult(rSyncId: CPointer<*>?, pszFile: CPointer<*>?, hrResult: Int): Int = checkHresult(abiIOfflineFilesEvents_9(ptr, rSyncId, pszFile, hrResult))
    fun SyncFileResult(rSyncId: CValuesRef<*>?, pszFile: CValuesRef<*>?, hrResult: Int): Int = memScoped { SyncFileResult(rSyncId?.getPointer(this), pszFile?.getPointer(this), hrResult) }
    fun SyncConflictRecAdded(pszConflictPath: CPointer<*>?, pftConflictDateTime: CPointer<*>?, ConflictSyncState: Int): Int = checkHresult(abiIOfflineFilesEvents_10(ptr, pszConflictPath, pftConflictDateTime, ConflictSyncState))
    fun SyncConflictRecAdded(pszConflictPath: CValuesRef<*>?, pftConflictDateTime: CValuesRef<*>?, ConflictSyncState: Int): Int = memScoped { SyncConflictRecAdded(pszConflictPath?.getPointer(this), pftConflictDateTime?.getPointer(this), ConflictSyncState) }
    fun SyncConflictRecUpdated(pszConflictPath: CPointer<*>?, pftConflictDateTime: CPointer<*>?, ConflictSyncState: Int): Int = checkHresult(abiIOfflineFilesEvents_11(ptr, pszConflictPath, pftConflictDateTime, ConflictSyncState))
    fun SyncConflictRecUpdated(pszConflictPath: CValuesRef<*>?, pftConflictDateTime: CValuesRef<*>?, ConflictSyncState: Int): Int = memScoped { SyncConflictRecUpdated(pszConflictPath?.getPointer(this), pftConflictDateTime?.getPointer(this), ConflictSyncState) }
    fun SyncConflictRecRemoved(pszConflictPath: CPointer<*>?, pftConflictDateTime: CPointer<*>?, ConflictSyncState: Int): Int = checkHresult(abiIOfflineFilesEvents_12(ptr, pszConflictPath, pftConflictDateTime, ConflictSyncState))
    fun SyncConflictRecRemoved(pszConflictPath: CValuesRef<*>?, pftConflictDateTime: CValuesRef<*>?, ConflictSyncState: Int): Int = memScoped { SyncConflictRecRemoved(pszConflictPath?.getPointer(this), pftConflictDateTime?.getPointer(this), ConflictSyncState) }
    fun SyncEnd(rSyncId: CPointer<*>?, hrResult: Int): Int = checkHresult(abiIOfflineFilesEvents_13(ptr, rSyncId, hrResult))
    fun SyncEnd(rSyncId: CValuesRef<*>?, hrResult: Int): Int = memScoped { SyncEnd(rSyncId?.getPointer(this), hrResult) }
    fun NetTransportArrived(): Int = checkHresult(abiIOfflineFilesEvents_14(ptr))
    fun NoNetTransports(): Int = checkHresult(abiIOfflineFilesEvents_15(ptr))
    fun ItemDisconnected(pszPath: CPointer<*>?, ItemType: Int): Int = checkHresult(abiIOfflineFilesEvents_16(ptr, pszPath, ItemType))
    fun ItemDisconnected(pszPath: CValuesRef<*>?, ItemType: Int): Int = memScoped { ItemDisconnected(pszPath?.getPointer(this), ItemType) }
    fun ItemReconnected(pszPath: CPointer<*>?, ItemType: Int): Int = checkHresult(abiIOfflineFilesEvents_17(ptr, pszPath, ItemType))
    fun ItemReconnected(pszPath: CValuesRef<*>?, ItemType: Int): Int = memScoped { ItemReconnected(pszPath?.getPointer(this), ItemType) }
    fun ItemAvailableOffline(pszPath: CPointer<*>?, ItemType: Int): Int = checkHresult(abiIOfflineFilesEvents_18(ptr, pszPath, ItemType))
    fun ItemAvailableOffline(pszPath: CValuesRef<*>?, ItemType: Int): Int = memScoped { ItemAvailableOffline(pszPath?.getPointer(this), ItemType) }
    fun ItemNotAvailableOffline(pszPath: CPointer<*>?, ItemType: Int): Int = checkHresult(abiIOfflineFilesEvents_19(ptr, pszPath, ItemType))
    fun ItemNotAvailableOffline(pszPath: CValuesRef<*>?, ItemType: Int): Int = memScoped { ItemNotAvailableOffline(pszPath?.getPointer(this), ItemType) }
    fun ItemPinned(pszPath: CPointer<*>?, ItemType: Int): Int = checkHresult(abiIOfflineFilesEvents_20(ptr, pszPath, ItemType))
    fun ItemPinned(pszPath: CValuesRef<*>?, ItemType: Int): Int = memScoped { ItemPinned(pszPath?.getPointer(this), ItemType) }
    fun ItemNotPinned(pszPath: CPointer<*>?, ItemType: Int): Int = checkHresult(abiIOfflineFilesEvents_21(ptr, pszPath, ItemType))
    fun ItemNotPinned(pszPath: CValuesRef<*>?, ItemType: Int): Int = memScoped { ItemNotPinned(pszPath?.getPointer(this), ItemType) }
    fun ItemModified(pszPath: CPointer<*>?, ItemType: Int, bModifiedData: Int, bModifiedAttributes: Int): Int = checkHresult(abiIOfflineFilesEvents_22(ptr, pszPath, ItemType, bModifiedData, bModifiedAttributes))
    fun ItemModified(pszPath: CValuesRef<*>?, ItemType: Int, bModifiedData: Int, bModifiedAttributes: Int): Int = memScoped { ItemModified(pszPath?.getPointer(this), ItemType, bModifiedData, bModifiedAttributes) }
    fun ItemAddedToCache(pszPath: CPointer<*>?, ItemType: Int): Int = checkHresult(abiIOfflineFilesEvents_23(ptr, pszPath, ItemType))
    fun ItemAddedToCache(pszPath: CValuesRef<*>?, ItemType: Int): Int = memScoped { ItemAddedToCache(pszPath?.getPointer(this), ItemType) }
    fun ItemDeletedFromCache(pszPath: CPointer<*>?, ItemType: Int): Int = checkHresult(abiIOfflineFilesEvents_24(ptr, pszPath, ItemType))
    fun ItemDeletedFromCache(pszPath: CValuesRef<*>?, ItemType: Int): Int = memScoped { ItemDeletedFromCache(pszPath?.getPointer(this), ItemType) }
    fun ItemRenamed(pszOldPath: CPointer<*>?, pszNewPath: CPointer<*>?, ItemType: Int): Int = checkHresult(abiIOfflineFilesEvents_25(ptr, pszOldPath, pszNewPath, ItemType))
    fun ItemRenamed(pszOldPath: CValuesRef<*>?, pszNewPath: CValuesRef<*>?, ItemType: Int): Int = memScoped { ItemRenamed(pszOldPath?.getPointer(this), pszNewPath?.getPointer(this), ItemType) }
    fun DataLost(): Int = checkHresult(abiIOfflineFilesEvents_26(ptr))
    fun Ping(): Int = checkHresult(abiIOfflineFilesEvents_27(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe25585c1u, 0xcaau, 0x4eb1u, 0x873b1cae5b77c314uL)
    }
}

interface IOfflineFilesEventsImpl {
    fun CacheMoved(pszOldPath: COpaquePointer?, pszNewPath: COpaquePointer?): Int
    fun CacheIsFull(): Int
    fun CacheIsCorrupted(): Int
    fun Enabled(bEnabled: Int): Int
    fun EncryptionChanged(bWasEncrypted: Int, bWasPartial: Int, bIsEncrypted: Int, bIsPartial: Int): Int
    fun SyncBegin(rSyncId: COpaquePointer?): Int
    fun SyncFileResult(rSyncId: COpaquePointer?, pszFile: COpaquePointer?, hrResult: Int): Int
    fun SyncConflictRecAdded(pszConflictPath: COpaquePointer?, pftConflictDateTime: COpaquePointer?, ConflictSyncState: Int): Int
    fun SyncConflictRecUpdated(pszConflictPath: COpaquePointer?, pftConflictDateTime: COpaquePointer?, ConflictSyncState: Int): Int
    fun SyncConflictRecRemoved(pszConflictPath: COpaquePointer?, pftConflictDateTime: COpaquePointer?, ConflictSyncState: Int): Int
    fun SyncEnd(rSyncId: COpaquePointer?, hrResult: Int): Int
    fun NetTransportArrived(): Int
    fun NoNetTransports(): Int
    fun ItemDisconnected(pszPath: COpaquePointer?, ItemType: Int): Int
    fun ItemReconnected(pszPath: COpaquePointer?, ItemType: Int): Int
    fun ItemAvailableOffline(pszPath: COpaquePointer?, ItemType: Int): Int
    fun ItemNotAvailableOffline(pszPath: COpaquePointer?, ItemType: Int): Int
    fun ItemPinned(pszPath: COpaquePointer?, ItemType: Int): Int
    fun ItemNotPinned(pszPath: COpaquePointer?, ItemType: Int): Int
    fun ItemModified(pszPath: COpaquePointer?, ItemType: Int, bModifiedData: Int, bModifiedAttributes: Int): Int
    fun ItemAddedToCache(pszPath: COpaquePointer?, ItemType: Int): Int
    fun ItemDeletedFromCache(pszPath: COpaquePointer?, ItemType: Int): Int
    fun ItemRenamed(pszOldPath: COpaquePointer?, pszNewPath: COpaquePointer?, ItemType: Int): Int
    fun DataLost(): Int
    fun Ping(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe25585c1u, 0xcaau, 0x4eb1u, 0x873b1cae5b77c314uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe25585c1u, 0xcaau, 0x4eb1u, 0x873b1cae5b77c314uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsImpl).CacheMoved(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsImpl).CacheIsFull() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsImpl).CacheIsCorrupted() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).EncryptionChanged(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsImpl).SyncBegin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).SyncFileResult(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).SyncConflictRecAdded(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).SyncConflictRecUpdated(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).SyncConflictRecRemoved(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).SyncEnd(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsImpl).NetTransportArrived() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsImpl).NoNetTransports() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).ItemDisconnected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).ItemReconnected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).ItemAvailableOffline(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).ItemNotAvailableOffline(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).ItemPinned(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).ItemNotPinned(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).ItemModified(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).ItemAddedToCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).ItemDeletedFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEventsImpl).ItemRenamed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsImpl).DataLost() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsImpl).Ping() } },
            ))
        }
    }
}

private fun abiIOfflineFilesEvents2_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents2_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents2_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents2_31(self: COpaquePointer?): Int = method(self, 31).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents2_32(self: COpaquePointer?, a0: UInt): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOfflineFilesEvents2_33(self: COpaquePointer?, a0: UInt): Int = method(self, 33).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOfflineFilesEvents2_34(self: COpaquePointer?): Int = method(self, 34).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents2_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents2_36(self: COpaquePointer?): Int = method(self, 36).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IOfflineFilesEvents2(ptr: COpaquePointer) : IOfflineFilesEvents(ptr) {
    fun ItemReconnectBegin(): Int = checkHresult(abiIOfflineFilesEvents2_28(ptr))
    fun ItemReconnectEnd(): Int = checkHresult(abiIOfflineFilesEvents2_29(ptr))
    fun CacheEvictBegin(): Int = checkHresult(abiIOfflineFilesEvents2_30(ptr))
    fun CacheEvictEnd(): Int = checkHresult(abiIOfflineFilesEvents2_31(ptr))
    fun BackgroundSyncBegin(dwSyncControlFlags: UInt): Int = checkHresult(abiIOfflineFilesEvents2_32(ptr, dwSyncControlFlags))
    fun BackgroundSyncEnd(dwSyncControlFlags: UInt): Int = checkHresult(abiIOfflineFilesEvents2_33(ptr, dwSyncControlFlags))
    fun PolicyChangeDetected(): Int = checkHresult(abiIOfflineFilesEvents2_34(ptr))
    fun PreferenceChangeDetected(): Int = checkHresult(abiIOfflineFilesEvents2_35(ptr))
    fun SettingsChangesApplied(): Int = checkHresult(abiIOfflineFilesEvents2_36(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ead8f56u, 0xff76u, 0x4faau, 0xa7956f6ef792498buL)
    }
}

interface IOfflineFilesEvents2Impl : IOfflineFilesEventsImpl {
    fun ItemReconnectBegin(): Int
    fun ItemReconnectEnd(): Int
    fun CacheEvictBegin(): Int
    fun CacheEvictEnd(): Int
    fun BackgroundSyncBegin(dwSyncControlFlags: UInt): Int
    fun BackgroundSyncEnd(dwSyncControlFlags: UInt): Int
    fun PolicyChangeDetected(): Int
    fun PreferenceChangeDetected(): Int
    fun SettingsChangesApplied(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ead8f56u, 0xff76u, 0x4faau, 0xa7956f6ef792498buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1ead8f56u, 0xff76u, 0x4faau, 0xa7956f6ef792498buL), guidOf(0xe25585c1u, 0xcaau, 0x4eb1u, 0x873b1cae5b77c314uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).CacheMoved(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).CacheIsFull() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).CacheIsCorrupted() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).EncryptionChanged(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).SyncBegin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).SyncFileResult(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).SyncConflictRecAdded(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).SyncConflictRecUpdated(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).SyncConflictRecRemoved(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).SyncEnd(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).NetTransportArrived() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).NoNetTransports() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemDisconnected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemReconnected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemAvailableOffline(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemNotAvailableOffline(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemPinned(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemNotPinned(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemModified(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemAddedToCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemDeletedFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemRenamed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).DataLost() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).Ping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemReconnectBegin() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).ItemReconnectEnd() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).CacheEvictBegin() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).CacheEvictEnd() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesEvents2Impl).BackgroundSyncBegin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesEvents2Impl).BackgroundSyncEnd(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).PolicyChangeDetected() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).PreferenceChangeDetected() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents2Impl).SettingsChangesApplied() } },
            ))
        }
    }
}

private fun abiIOfflineFilesEvents3_37(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, address(a5))

private fun abiIOfflineFilesEvents3_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesEvents3_39(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IOfflineFilesEvents3(ptr: COpaquePointer) : IOfflineFilesEvents2(ptr) {
    fun TransparentCacheItemNotify(pszPath: CPointer<*>?, EventType: Int, ItemType: Int, bModifiedData: Int, bModifiedAttributes: Int, pzsOldPath: CPointer<*>?): Int = checkHresult(abiIOfflineFilesEvents3_37(ptr, pszPath, EventType, ItemType, bModifiedData, bModifiedAttributes, pzsOldPath))
    fun TransparentCacheItemNotify(pszPath: CValuesRef<*>?, EventType: Int, ItemType: Int, bModifiedData: Int, bModifiedAttributes: Int, pzsOldPath: CValuesRef<*>?): Int = memScoped { TransparentCacheItemNotify(pszPath?.getPointer(this), EventType, ItemType, bModifiedData, bModifiedAttributes, pzsOldPath?.getPointer(this)) }
    fun PrefetchFileBegin(pszPath: CPointer<*>?): Int = checkHresult(abiIOfflineFilesEvents3_38(ptr, pszPath))
    fun PrefetchFileBegin(pszPath: CValuesRef<*>?): Int = memScoped { PrefetchFileBegin(pszPath?.getPointer(this)) }
    fun PrefetchFileEnd(pszPath: CPointer<*>?, hrResult: Int): Int = checkHresult(abiIOfflineFilesEvents3_39(ptr, pszPath, hrResult))
    fun PrefetchFileEnd(pszPath: CValuesRef<*>?, hrResult: Int): Int = memScoped { PrefetchFileEnd(pszPath?.getPointer(this), hrResult) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ba04a45u, 0xee69u, 0x42f0u, 0x9ab17db5c8805808uL)
    }
}

interface IOfflineFilesEvents3Impl : IOfflineFilesEvents2Impl {
    fun TransparentCacheItemNotify(pszPath: COpaquePointer?, EventType: Int, ItemType: Int, bModifiedData: Int, bModifiedAttributes: Int, pzsOldPath: COpaquePointer?): Int
    fun PrefetchFileBegin(pszPath: COpaquePointer?): Int
    fun PrefetchFileEnd(pszPath: COpaquePointer?, hrResult: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ba04a45u, 0xee69u, 0x42f0u, 0x9ab17db5c8805808uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ba04a45u, 0xee69u, 0x42f0u, 0x9ab17db5c8805808uL), guidOf(0x1ead8f56u, 0xff76u, 0x4faau, 0xa7956f6ef792498buL), guidOf(0xe25585c1u, 0xcaau, 0x4eb1u, 0x873b1cae5b77c314uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).CacheMoved(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).CacheIsFull() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).CacheIsCorrupted() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).EncryptionChanged(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).SyncBegin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).SyncFileResult(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).SyncConflictRecAdded(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).SyncConflictRecUpdated(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).SyncConflictRecRemoved(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).SyncEnd(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).NetTransportArrived() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).NoNetTransports() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemDisconnected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemReconnected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemAvailableOffline(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemNotAvailableOffline(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemPinned(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemNotPinned(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemModified(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemAddedToCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemDeletedFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemRenamed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).DataLost() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).Ping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemReconnectBegin() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).ItemReconnectEnd() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).CacheEvictBegin() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).CacheEvictEnd() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesEvents3Impl).BackgroundSyncBegin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesEvents3Impl).BackgroundSyncEnd(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).PolicyChangeDetected() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).PreferenceChangeDetected() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).SettingsChangesApplied() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).TransparentCacheItemNotify(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents3Impl).PrefetchFileBegin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents3Impl).PrefetchFileEnd(a0, a1) } },
            ))
        }
    }
}

private fun abiIOfflineFilesEvents4_40(self: COpaquePointer?): Int = method(self, 40).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIOfflineFilesEvents4_41(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2)

open class IOfflineFilesEvents4(ptr: COpaquePointer) : IOfflineFilesEvents3(ptr) {
    fun PrefetchCloseHandleBegin(): Int = checkHresult(abiIOfflineFilesEvents4_40(ptr))
    fun PrefetchCloseHandleEnd(dwClosedHandleCount: UInt, dwOpenHandleCount: UInt, hrResult: Int): Int = checkHresult(abiIOfflineFilesEvents4_41(ptr, dwClosedHandleCount, dwOpenHandleCount, hrResult))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbd69b1eu, 0xc7d2u, 0x473eu, 0xb35f9d8c24c0c484uL)
    }
}

interface IOfflineFilesEvents4Impl : IOfflineFilesEvents3Impl {
    fun PrefetchCloseHandleBegin(): Int
    fun PrefetchCloseHandleEnd(dwClosedHandleCount: UInt, dwOpenHandleCount: UInt, hrResult: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbd69b1eu, 0xc7d2u, 0x473eu, 0xb35f9d8c24c0c484uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdbd69b1eu, 0xc7d2u, 0x473eu, 0xb35f9d8c24c0c484uL), guidOf(0x9ba04a45u, 0xee69u, 0x42f0u, 0x9ab17db5c8805808uL), guidOf(0x1ead8f56u, 0xff76u, 0x4faau, 0xa7956f6ef792498buL), guidOf(0xe25585c1u, 0xcaau, 0x4eb1u, 0x873b1cae5b77c314uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).CacheMoved(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).CacheIsFull() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).CacheIsCorrupted() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).EncryptionChanged(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).SyncBegin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).SyncFileResult(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).SyncConflictRecAdded(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).SyncConflictRecUpdated(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).SyncConflictRecRemoved(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).SyncEnd(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).NetTransportArrived() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).NoNetTransports() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemDisconnected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemReconnected(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemAvailableOffline(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemNotAvailableOffline(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemPinned(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemNotPinned(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemModified(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemAddedToCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemDeletedFromCache(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemRenamed(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).DataLost() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).Ping() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemReconnectBegin() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).ItemReconnectEnd() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).CacheEvictBegin() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).CacheEvictEnd() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesEvents4Impl).BackgroundSyncBegin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesEvents4Impl).BackgroundSyncEnd(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).PolicyChangeDetected() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).PreferenceChangeDetected() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).SettingsChangesApplied() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).TransparentCacheItemNotify(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).PrefetchFileBegin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).PrefetchFileEnd(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEvents4Impl).PrefetchCloseHandleBegin() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int -> implemented(self) { (it as IOfflineFilesEvents4Impl).PrefetchCloseHandleEnd(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIOfflineFilesEventsFilter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesEventsFilter_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIOfflineFilesEventsFilter_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IOfflineFilesEventsFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPathFilter(ppszFilter: CPointer<*>?, pMatch: CPointer<*>?): Int = checkHresult(abiIOfflineFilesEventsFilter_3(ptr, ppszFilter, pMatch))
    fun GetPathFilter(ppszFilter: CValuesRef<*>?, pMatch: CValuesRef<*>?): Int = memScoped { GetPathFilter(ppszFilter?.getPointer(this), pMatch?.getPointer(this)) }
    fun GetIncludedEvents(cElements: UInt, prgEvents: CPointer<*>?, pcEvents: CPointer<*>?): Int = checkHresult(abiIOfflineFilesEventsFilter_4(ptr, cElements, prgEvents, pcEvents))
    fun GetIncludedEvents(cElements: UInt, prgEvents: CValuesRef<*>?, pcEvents: CValuesRef<*>?): Int = memScoped { GetIncludedEvents(cElements, prgEvents?.getPointer(this), pcEvents?.getPointer(this)) }
    fun GetExcludedEvents(cElements: UInt, prgEvents: CPointer<*>?, pcEvents: CPointer<*>?): Int = checkHresult(abiIOfflineFilesEventsFilter_5(ptr, cElements, prgEvents, pcEvents))
    fun GetExcludedEvents(cElements: UInt, prgEvents: CValuesRef<*>?, pcEvents: CValuesRef<*>?): Int = memScoped { GetExcludedEvents(cElements, prgEvents?.getPointer(this), pcEvents?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33fc4e1bu, 0x716u, 0x40fau, 0xba656e62a84a846fuL)
    }
}

interface IOfflineFilesEventsFilterImpl {
    fun GetPathFilter(ppszFilter: COpaquePointer?, pMatch: COpaquePointer?): Int
    fun GetIncludedEvents(cElements: UInt, prgEvents: COpaquePointer?, pcEvents: COpaquePointer?): Int
    fun GetExcludedEvents(cElements: UInt, prgEvents: COpaquePointer?, pcEvents: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33fc4e1bu, 0x716u, 0x40fau, 0xba656e62a84a846fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33fc4e1bu, 0x716u, 0x40fau, 0xba656e62a84a846fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsFilterImpl).GetPathFilter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsFilterImpl).GetIncludedEvents(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOfflineFilesEventsFilterImpl).GetExcludedEvents(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIOfflineFilesFileItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesFileItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesFileItem(ptr: COpaquePointer) : IOfflineFilesItem(ptr) {
    fun IsSparse(pbIsSparse: CPointer<*>?): Int = checkHresult(abiIOfflineFilesFileItem_8(ptr, pbIsSparse))
    fun IsSparse(pbIsSparse: CValuesRef<*>?): Int = memScoped { IsSparse(pbIsSparse?.getPointer(this)) }
    fun IsEncrypted(pbIsEncrypted: CPointer<*>?): Int = checkHresult(abiIOfflineFilesFileItem_9(ptr, pbIsEncrypted))
    fun IsEncrypted(pbIsEncrypted: CValuesRef<*>?): Int = memScoped { IsEncrypted(pbIsEncrypted?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dfadeadu, 0x26c2u, 0x4effu, 0x8a726b50723d9a00uL)
    }
}

interface IOfflineFilesFileItemImpl : IOfflineFilesItemImpl {
    fun IsSparse(pbIsSparse: COpaquePointer?): Int
    fun IsEncrypted(pbIsEncrypted: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8dfadeadu, 0x26c2u, 0x4effu, 0x8a726b50723d9a00uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8dfadeadu, 0x26c2u, 0x4effu, 0x8a726b50723d9a00uL), guidOf(0x4a753da6u, 0xe044u, 0x4f12u, 0xa7185d14d079a906uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesFileItemImpl).GetItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesFileItemImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesFileItemImpl).GetParentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesFileItemImpl).Refresh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesFileItemImpl).IsMarkedForDeletion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesFileItemImpl).IsSparse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesFileItemImpl).IsEncrypted(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesFileSysInfo_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIOfflineFilesFileSysInfo_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIOfflineFilesFileSysInfo_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IOfflineFilesFileSysInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAttributes(copy: Int, pdwAttributes: CPointer<*>?): Int = checkHresult(abiIOfflineFilesFileSysInfo_3(ptr, copy, pdwAttributes))
    fun GetAttributes(copy: Int, pdwAttributes: CValuesRef<*>?): Int = memScoped { GetAttributes(copy, pdwAttributes?.getPointer(this)) }
    fun GetTimes(copy: Int, pftCreationTime: CPointer<*>?, pftLastWriteTime: CPointer<*>?, pftChangeTime: CPointer<*>?, pftLastAccessTime: CPointer<*>?): Int = checkHresult(abiIOfflineFilesFileSysInfo_4(ptr, copy, pftCreationTime, pftLastWriteTime, pftChangeTime, pftLastAccessTime))
    fun GetTimes(copy: Int, pftCreationTime: CValuesRef<*>?, pftLastWriteTime: CValuesRef<*>?, pftChangeTime: CValuesRef<*>?, pftLastAccessTime: CValuesRef<*>?): Int = memScoped { GetTimes(copy, pftCreationTime?.getPointer(this), pftLastWriteTime?.getPointer(this), pftChangeTime?.getPointer(this), pftLastAccessTime?.getPointer(this)) }
    fun GetFileSize(copy: Int, pSize: CPointer<*>?): Int = checkHresult(abiIOfflineFilesFileSysInfo_5(ptr, copy, pSize))
    fun GetFileSize(copy: Int, pSize: CValuesRef<*>?): Int = memScoped { GetFileSize(copy, pSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc1a163fu, 0x7bfdu, 0x4d88u, 0x9c6696ea9a6a3d6buL)
    }
}

interface IOfflineFilesFileSysInfoImpl {
    fun GetAttributes(copy: Int, pdwAttributes: COpaquePointer?): Int
    fun GetTimes(copy: Int, pftCreationTime: COpaquePointer?, pftLastWriteTime: COpaquePointer?, pftChangeTime: COpaquePointer?, pftLastAccessTime: COpaquePointer?): Int
    fun GetFileSize(copy: Int, pSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc1a163fu, 0x7bfdu, 0x4d88u, 0x9c6696ea9a6a3d6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc1a163fu, 0x7bfdu, 0x4d88u, 0x9c6696ea9a6a3d6buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesFileSysInfoImpl).GetAttributes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IOfflineFilesFileSysInfoImpl).GetTimes(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesFileSysInfoImpl).GetFileSize(a0, a1) } },
            ))
        }
    }
}

private fun abiIOfflineFilesGhostInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesGhostInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsGhosted(pbGhosted: CPointer<*>?): Int = checkHresult(abiIOfflineFilesGhostInfo_3(ptr, pbGhosted))
    fun IsGhosted(pbGhosted: CValuesRef<*>?): Int = memScoped { IsGhosted(pbGhosted?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b09d48cu, 0x8ab5u, 0x464fu, 0xa755a59d92f99429uL)
    }
}

interface IOfflineFilesGhostInfoImpl {
    fun IsGhosted(pbGhosted: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b09d48cu, 0x8ab5u, 0x464fu, 0xa755a59d92f99429uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2b09d48cu, 0x8ab5u, 0x464fu, 0xa755a59d92f99429uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesGhostInfoImpl).IsGhosted(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesItem_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesItem_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesItem_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesItem_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOfflineFilesItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItemType(pItemType: CPointer<*>?): Int = checkHresult(abiIOfflineFilesItem_3(ptr, pItemType))
    fun GetItemType(pItemType: CValuesRef<*>?): Int = memScoped { GetItemType(pItemType?.getPointer(this)) }
    fun GetPath(ppszPath: CPointer<*>?): Int = checkHresult(abiIOfflineFilesItem_4(ptr, ppszPath))
    fun GetPath(ppszPath: CValuesRef<*>?): Int = memScoped { GetPath(ppszPath?.getPointer(this)) }
    fun GetParentItem(ppItem: CPointer<*>?): Int = checkHresult(abiIOfflineFilesItem_5(ptr, ppItem))
    fun GetParentItem(ppItem: CValuesRef<*>?): Int = memScoped { GetParentItem(ppItem?.getPointer(this)) }
    fun Refresh(dwQueryFlags: UInt): Int = checkHresult(abiIOfflineFilesItem_6(ptr, dwQueryFlags))
    fun IsMarkedForDeletion(pbMarkedForDeletion: CPointer<*>?): Int = checkHresult(abiIOfflineFilesItem_7(ptr, pbMarkedForDeletion))
    fun IsMarkedForDeletion(pbMarkedForDeletion: CValuesRef<*>?): Int = memScoped { IsMarkedForDeletion(pbMarkedForDeletion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a753da6u, 0xe044u, 0x4f12u, 0xa7185d14d079a906uL)
    }
}

interface IOfflineFilesItemImpl {
    fun GetItemType(pItemType: COpaquePointer?): Int
    fun GetPath(ppszPath: COpaquePointer?): Int
    fun GetParentItem(ppItem: COpaquePointer?): Int
    fun Refresh(dwQueryFlags: UInt): Int
    fun IsMarkedForDeletion(pbMarkedForDeletion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a753da6u, 0xe044u, 0x4f12u, 0xa7185d14d079a906uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4a753da6u, 0xe044u, 0x4f12u, 0xa7185d14d079a906uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesItemImpl).GetItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesItemImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesItemImpl).GetParentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesItemImpl).Refresh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesItemImpl).IsMarkedForDeletion(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesItemContainer_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIOfflineFilesItemContainer_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), a5.toInt(), address(a6))

open class IOfflineFilesItemContainer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumItems(dwQueryFlags: UInt, ppenum: CPointer<*>?): Int = checkHresult(abiIOfflineFilesItemContainer_3(ptr, dwQueryFlags, ppenum))
    fun EnumItems(dwQueryFlags: UInt, ppenum: CValuesRef<*>?): Int = memScoped { EnumItems(dwQueryFlags, ppenum?.getPointer(this)) }
    fun EnumItemsEx(pIncludeFileFilter: CPointer<*>?, pIncludeDirFilter: CPointer<*>?, pExcludeFileFilter: CPointer<*>?, pExcludeDirFilter: CPointer<*>?, dwEnumFlags: UInt, dwQueryFlags: UInt, ppenum: CPointer<*>?): Int = checkHresult(abiIOfflineFilesItemContainer_4(ptr, pIncludeFileFilter, pIncludeDirFilter, pExcludeFileFilter, pExcludeDirFilter, dwEnumFlags, dwQueryFlags, ppenum))
    fun EnumItemsEx(pIncludeFileFilter: CValuesRef<*>?, pIncludeDirFilter: CValuesRef<*>?, pExcludeFileFilter: CValuesRef<*>?, pExcludeDirFilter: CValuesRef<*>?, dwEnumFlags: UInt, dwQueryFlags: UInt, ppenum: CValuesRef<*>?): Int = memScoped { EnumItemsEx(pIncludeFileFilter?.getPointer(this), pIncludeDirFilter?.getPointer(this), pExcludeFileFilter?.getPointer(this), pExcludeDirFilter?.getPointer(this), dwEnumFlags, dwQueryFlags, ppenum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3836f049u, 0x9413u, 0x45ddu, 0xbf46b5aaa82dc310uL)
    }
}

interface IOfflineFilesItemContainerImpl {
    fun EnumItems(dwQueryFlags: UInt, ppenum: COpaquePointer?): Int
    fun EnumItemsEx(pIncludeFileFilter: COpaquePointer?, pIncludeDirFilter: COpaquePointer?, pExcludeFileFilter: COpaquePointer?, pExcludeDirFilter: COpaquePointer?, dwEnumFlags: UInt, dwQueryFlags: UInt, ppenum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3836f049u, 0x9413u, 0x45ddu, 0xbf46b5aaa82dc310uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3836f049u, 0x9413u, 0x45ddu, 0xbf46b5aaa82dc310uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesItemContainerImpl).EnumItems(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IOfflineFilesItemContainerImpl).EnumItemsEx(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIOfflineFilesItemFilter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesItemFilter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIOfflineFilesItemFilter_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IOfflineFilesItemFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFilterFlags(pullFlags: CPointer<*>?, pullMask: CPointer<*>?): Int = checkHresult(abiIOfflineFilesItemFilter_3(ptr, pullFlags, pullMask))
    fun GetFilterFlags(pullFlags: CValuesRef<*>?, pullMask: CValuesRef<*>?): Int = memScoped { GetFilterFlags(pullFlags?.getPointer(this), pullMask?.getPointer(this)) }
    fun GetTimeFilter(pftTime: CPointer<*>?, pbEvalTimeOfDay: CPointer<*>?, pTimeType: CPointer<*>?, pCompare: CPointer<*>?): Int = checkHresult(abiIOfflineFilesItemFilter_4(ptr, pftTime, pbEvalTimeOfDay, pTimeType, pCompare))
    fun GetTimeFilter(pftTime: CValuesRef<*>?, pbEvalTimeOfDay: CValuesRef<*>?, pTimeType: CValuesRef<*>?, pCompare: CValuesRef<*>?): Int = memScoped { GetTimeFilter(pftTime?.getPointer(this), pbEvalTimeOfDay?.getPointer(this), pTimeType?.getPointer(this), pCompare?.getPointer(this)) }
    fun GetPatternFilter(pszPattern: CPointer<*>?, cchPattern: UInt): Int = checkHresult(abiIOfflineFilesItemFilter_5(ptr, pszPattern, cchPattern))
    fun GetPatternFilter(pszPattern: CValuesRef<*>?, cchPattern: UInt): Int = memScoped { GetPatternFilter(pszPattern?.getPointer(this), cchPattern) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4b5a26cu, 0xdc05u, 0x4f20u, 0xada4551f1077be5cuL)
    }
}

interface IOfflineFilesItemFilterImpl {
    fun GetFilterFlags(pullFlags: COpaquePointer?, pullMask: COpaquePointer?): Int
    fun GetTimeFilter(pftTime: COpaquePointer?, pbEvalTimeOfDay: COpaquePointer?, pTimeType: COpaquePointer?, pCompare: COpaquePointer?): Int
    fun GetPatternFilter(pszPattern: COpaquePointer?, cchPattern: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4b5a26cu, 0xdc05u, 0x4f20u, 0xada4551f1077be5cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4b5a26cu, 0xdc05u, 0x4f20u, 0xada4551f1077be5cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesItemFilterImpl).GetFilterFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IOfflineFilesItemFilterImpl).GetTimeFilter(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IOfflineFilesItemFilterImpl).GetPatternFilter(a0, a1) } },
            ))
        }
    }
}

private fun abiIOfflineFilesPinInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesPinInfo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesPinInfo_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesPinInfo_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesPinInfo_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOfflineFilesPinInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsPinned(pbPinned: CPointer<*>?): Int = checkHresult(abiIOfflineFilesPinInfo_3(ptr, pbPinned))
    fun IsPinned(pbPinned: CValuesRef<*>?): Int = memScoped { IsPinned(pbPinned?.getPointer(this)) }
    fun IsPinnedForUser(pbPinnedForUser: CPointer<*>?, pbInherit: CPointer<*>?): Int = checkHresult(abiIOfflineFilesPinInfo_4(ptr, pbPinnedForUser, pbInherit))
    fun IsPinnedForUser(pbPinnedForUser: CValuesRef<*>?, pbInherit: CValuesRef<*>?): Int = memScoped { IsPinnedForUser(pbPinnedForUser?.getPointer(this), pbInherit?.getPointer(this)) }
    fun IsPinnedForUserByPolicy(pbPinnedForUser: CPointer<*>?, pbInherit: CPointer<*>?): Int = checkHresult(abiIOfflineFilesPinInfo_5(ptr, pbPinnedForUser, pbInherit))
    fun IsPinnedForUserByPolicy(pbPinnedForUser: CValuesRef<*>?, pbInherit: CValuesRef<*>?): Int = memScoped { IsPinnedForUserByPolicy(pbPinnedForUser?.getPointer(this), pbInherit?.getPointer(this)) }
    fun IsPinnedForComputer(pbPinnedForComputer: CPointer<*>?, pbInherit: CPointer<*>?): Int = checkHresult(abiIOfflineFilesPinInfo_6(ptr, pbPinnedForComputer, pbInherit))
    fun IsPinnedForComputer(pbPinnedForComputer: CValuesRef<*>?, pbInherit: CValuesRef<*>?): Int = memScoped { IsPinnedForComputer(pbPinnedForComputer?.getPointer(this), pbInherit?.getPointer(this)) }
    fun IsPinnedForFolderRedirection(pbPinnedForFolderRedirection: CPointer<*>?, pbInherit: CPointer<*>?): Int = checkHresult(abiIOfflineFilesPinInfo_7(ptr, pbPinnedForFolderRedirection, pbInherit))
    fun IsPinnedForFolderRedirection(pbPinnedForFolderRedirection: CValuesRef<*>?, pbInherit: CValuesRef<*>?): Int = memScoped { IsPinnedForFolderRedirection(pbPinnedForFolderRedirection?.getPointer(this), pbInherit?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b2b0655u, 0xb3fdu, 0x497du, 0xadebbd156bc8355buL)
    }
}

interface IOfflineFilesPinInfoImpl {
    fun IsPinned(pbPinned: COpaquePointer?): Int
    fun IsPinnedForUser(pbPinnedForUser: COpaquePointer?, pbInherit: COpaquePointer?): Int
    fun IsPinnedForUserByPolicy(pbPinnedForUser: COpaquePointer?, pbInherit: COpaquePointer?): Int
    fun IsPinnedForComputer(pbPinnedForComputer: COpaquePointer?, pbInherit: COpaquePointer?): Int
    fun IsPinnedForFolderRedirection(pbPinnedForFolderRedirection: COpaquePointer?, pbInherit: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b2b0655u, 0xb3fdu, 0x497du, 0xadebbd156bc8355buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5b2b0655u, 0xb3fdu, 0x497du, 0xadebbd156bc8355buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfoImpl).IsPinned(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfoImpl).IsPinnedForUser(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfoImpl).IsPinnedForUserByPolicy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfoImpl).IsPinnedForComputer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfoImpl).IsPinnedForFolderRedirection(a0, a1) } },
            ))
        }
    }
}

private fun abiIOfflineFilesPinInfo2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesPinInfo2(ptr: COpaquePointer) : IOfflineFilesPinInfo(ptr) {
    fun IsPartlyPinned(pbPartlyPinned: CPointer<*>?): Int = checkHresult(abiIOfflineFilesPinInfo2_8(ptr, pbPartlyPinned))
    fun IsPartlyPinned(pbPartlyPinned: CValuesRef<*>?): Int = memScoped { IsPartlyPinned(pbPartlyPinned?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x623c58a2u, 0x42edu, 0x4ad7u, 0xb69a0f1b30a72d0duL)
    }
}

interface IOfflineFilesPinInfo2Impl : IOfflineFilesPinInfoImpl {
    fun IsPartlyPinned(pbPartlyPinned: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x623c58a2u, 0x42edu, 0x4ad7u, 0xb69a0f1b30a72d0duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x623c58a2u, 0x42edu, 0x4ad7u, 0xb69a0f1b30a72d0duL), guidOf(0x5b2b0655u, 0xb3fdu, 0x497du, 0xadebbd156bc8355buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfo2Impl).IsPinned(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfo2Impl).IsPinnedForUser(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfo2Impl).IsPinnedForUserByPolicy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfo2Impl).IsPinnedForComputer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfo2Impl).IsPinnedForFolderRedirection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesPinInfo2Impl).IsPartlyPinned(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesProgress_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesProgress_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesProgress_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IOfflineFilesProgress(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Begin(pbAbort: CPointer<*>?): Int = checkHresult(abiIOfflineFilesProgress_3(ptr, pbAbort))
    fun Begin(pbAbort: CValuesRef<*>?): Int = memScoped { Begin(pbAbort?.getPointer(this)) }
    fun QueryAbort(pbAbort: CPointer<*>?): Int = checkHresult(abiIOfflineFilesProgress_4(ptr, pbAbort))
    fun QueryAbort(pbAbort: CValuesRef<*>?): Int = memScoped { QueryAbort(pbAbort?.getPointer(this)) }
    fun End(hrResult: Int): Int = checkHresult(abiIOfflineFilesProgress_5(ptr, hrResult))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfad63237u, 0xc55bu, 0x4911u, 0x9850bcf96d4c979euL)
    }
}

interface IOfflineFilesProgressImpl {
    fun Begin(pbAbort: COpaquePointer?): Int
    fun QueryAbort(pbAbort: COpaquePointer?): Int
    fun End(hrResult: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfad63237u, 0xc55bu, 0x4911u, 0x9850bcf96d4c979euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfad63237u, 0xc55bu, 0x4911u, 0x9850bcf96d4c979euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesProgressImpl).Begin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesProgressImpl).QueryAbort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOfflineFilesProgressImpl).End(a0) } },
            ))
        }
    }
}

open class IOfflineFilesServerItem(ptr: COpaquePointer) : IOfflineFilesItem(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b1c9576u, 0xa92bu, 0x4151u, 0x8e9e7c7b3ec2e016uL)
    }
}

interface IOfflineFilesServerItemImpl : IOfflineFilesItemImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b1c9576u, 0xa92bu, 0x4151u, 0x8e9e7c7b3ec2e016uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b1c9576u, 0xa92bu, 0x4151u, 0x8e9e7c7b3ec2e016uL), guidOf(0x4a753da6u, 0xe044u, 0x4f12u, 0xa7185d14d079a906uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesServerItemImpl).GetItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesServerItemImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesServerItemImpl).GetParentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesServerItemImpl).Refresh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesServerItemImpl).IsMarkedForDeletion(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesSetting_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesSetting_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesSetting_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIOfflineFilesSetting_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesSetting_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIOfflineFilesSetting_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIOfflineFilesSetting_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIOfflineFilesSetting_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesSetting_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOfflineFilesSetting(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetName(ppszName: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSetting_3(ptr, ppszName))
    fun GetName(ppszName: CValuesRef<*>?): Int = memScoped { GetName(ppszName?.getPointer(this)) }
    fun GetValueType(pType: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSetting_4(ptr, pType))
    fun GetValueType(pType: CValuesRef<*>?): Int = memScoped { GetValueType(pType?.getPointer(this)) }
    fun GetPreference(pvarValue: CPointer<*>?, dwScope: UInt): Int = checkHresult(abiIOfflineFilesSetting_5(ptr, pvarValue, dwScope))
    fun GetPreference(pvarValue: CValuesRef<*>?, dwScope: UInt): Int = memScoped { GetPreference(pvarValue?.getPointer(this), dwScope) }
    fun GetPreferenceScope(pdwScope: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSetting_6(ptr, pdwScope))
    fun GetPreferenceScope(pdwScope: CValuesRef<*>?): Int = memScoped { GetPreferenceScope(pdwScope?.getPointer(this)) }
    fun SetPreference(pvarValue: CPointer<*>?, dwScope: UInt): Int = checkHresult(abiIOfflineFilesSetting_7(ptr, pvarValue, dwScope))
    fun SetPreference(pvarValue: CValuesRef<*>?, dwScope: UInt): Int = memScoped { SetPreference(pvarValue?.getPointer(this), dwScope) }
    fun DeletePreference(dwScope: UInt): Int = checkHresult(abiIOfflineFilesSetting_8(ptr, dwScope))
    fun GetPolicy(pvarValue: CPointer<*>?, dwScope: UInt): Int = checkHresult(abiIOfflineFilesSetting_9(ptr, pvarValue, dwScope))
    fun GetPolicy(pvarValue: CValuesRef<*>?, dwScope: UInt): Int = memScoped { GetPolicy(pvarValue?.getPointer(this), dwScope) }
    fun GetPolicyScope(pdwScope: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSetting_10(ptr, pdwScope))
    fun GetPolicyScope(pdwScope: CValuesRef<*>?): Int = memScoped { GetPolicyScope(pdwScope?.getPointer(this)) }
    fun GetValue(pvarValue: CPointer<*>?, pbSetByPolicy: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSetting_11(ptr, pvarValue, pbSetByPolicy))
    fun GetValue(pvarValue: CValuesRef<*>?, pbSetByPolicy: CValuesRef<*>?): Int = memScoped { GetValue(pvarValue?.getPointer(this), pbSetByPolicy?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd871d3f7u, 0xf613u, 0x48a1u, 0x827e7a34e560fff6uL)
    }
}

interface IOfflineFilesSettingImpl {
    fun GetName(ppszName: COpaquePointer?): Int
    fun GetValueType(pType: COpaquePointer?): Int
    fun GetPreference(pvarValue: COpaquePointer?, dwScope: UInt): Int
    fun GetPreferenceScope(pdwScope: COpaquePointer?): Int
    fun SetPreference(pvarValue: COpaquePointer?, dwScope: UInt): Int
    fun DeletePreference(dwScope: UInt): Int
    fun GetPolicy(pvarValue: COpaquePointer?, dwScope: UInt): Int
    fun GetPolicyScope(pdwScope: COpaquePointer?): Int
    fun GetValue(pvarValue: COpaquePointer?, pbSetByPolicy: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd871d3f7u, 0xf613u, 0x48a1u, 0x827e7a34e560fff6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd871d3f7u, 0xf613u, 0x48a1u, 0x827e7a34e560fff6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSettingImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSettingImpl).GetValueType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IOfflineFilesSettingImpl).GetPreference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSettingImpl).GetPreferenceScope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IOfflineFilesSettingImpl).SetPreference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesSettingImpl).DeletePreference(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IOfflineFilesSettingImpl).GetPolicy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSettingImpl).GetPolicyScope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSettingImpl).GetValue(a0, a1) } },
            ))
        }
    }
}

private fun abiIOfflineFilesShareInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesShareInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesShareInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesShareInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetShareItem(ppShareItem: CPointer<*>?): Int = checkHresult(abiIOfflineFilesShareInfo_3(ptr, ppShareItem))
    fun GetShareItem(ppShareItem: CValuesRef<*>?): Int = memScoped { GetShareItem(ppShareItem?.getPointer(this)) }
    fun GetShareCachingMode(pCachingMode: CPointer<*>?): Int = checkHresult(abiIOfflineFilesShareInfo_4(ptr, pCachingMode))
    fun GetShareCachingMode(pCachingMode: CValuesRef<*>?): Int = memScoped { GetShareCachingMode(pCachingMode?.getPointer(this)) }
    fun IsShareDfsJunction(pbIsDfsJunction: CPointer<*>?): Int = checkHresult(abiIOfflineFilesShareInfo_5(ptr, pbIsDfsJunction))
    fun IsShareDfsJunction(pbIsDfsJunction: CValuesRef<*>?): Int = memScoped { IsShareDfsJunction(pbIsDfsJunction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bcc43e7u, 0x31ceu, 0x4ca4u, 0x8ccd1cff2dc494dauL)
    }
}

interface IOfflineFilesShareInfoImpl {
    fun GetShareItem(ppShareItem: COpaquePointer?): Int
    fun GetShareCachingMode(pCachingMode: COpaquePointer?): Int
    fun IsShareDfsJunction(pbIsDfsJunction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bcc43e7u, 0x31ceu, 0x4ca4u, 0x8ccd1cff2dc494dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7bcc43e7u, 0x31ceu, 0x4ca4u, 0x8ccd1cff2dc494dauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesShareInfoImpl).GetShareItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesShareInfoImpl).GetShareCachingMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesShareInfoImpl).IsShareDfsJunction(a0) } },
            ))
        }
    }
}

open class IOfflineFilesShareItem(ptr: COpaquePointer) : IOfflineFilesItem(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbab7e48du, 0x4804u, 0x41b5u, 0xa44d0f199b06b145uL)
    }
}

interface IOfflineFilesShareItemImpl : IOfflineFilesItemImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbab7e48du, 0x4804u, 0x41b5u, 0xa44d0f199b06b145uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbab7e48du, 0x4804u, 0x41b5u, 0xa44d0f199b06b145uL), guidOf(0x4a753da6u, 0xe044u, 0x4f12u, 0xa7185d14d079a906uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesShareItemImpl).GetItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesShareItemImpl).GetPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesShareItemImpl).GetParentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IOfflineFilesShareItemImpl).Refresh(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesShareItemImpl).IsMarkedForDeletion(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesSimpleProgress_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesSimpleProgress_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

open class IOfflineFilesSimpleProgress(ptr: COpaquePointer) : IOfflineFilesProgress(ptr) {
    fun ItemBegin(pszFile: CPointer<*>?, pResponse: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSimpleProgress_6(ptr, pszFile, pResponse))
    fun ItemBegin(pszFile: CValuesRef<*>?, pResponse: CValuesRef<*>?): Int = memScoped { ItemBegin(pszFile?.getPointer(this), pResponse?.getPointer(this)) }
    fun ItemResult(pszFile: CPointer<*>?, hrResult: Int, pResponse: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSimpleProgress_7(ptr, pszFile, hrResult, pResponse))
    fun ItemResult(pszFile: CValuesRef<*>?, hrResult: Int, pResponse: CValuesRef<*>?): Int = memScoped { ItemResult(pszFile?.getPointer(this), hrResult, pResponse?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc34f7f9bu, 0xc43du, 0x4f9du, 0xa776c0eb6de5d401uL)
    }
}

interface IOfflineFilesSimpleProgressImpl : IOfflineFilesProgressImpl {
    fun ItemBegin(pszFile: COpaquePointer?, pResponse: COpaquePointer?): Int
    fun ItemResult(pszFile: COpaquePointer?, hrResult: Int, pResponse: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc34f7f9bu, 0xc43du, 0x4f9du, 0xa776c0eb6de5d401uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc34f7f9bu, 0xc43du, 0x4f9du, 0xa776c0eb6de5d401uL), guidOf(0xfad63237u, 0xc55bu, 0x4911u, 0x9850bcf96d4c979euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSimpleProgressImpl).Begin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSimpleProgressImpl).QueryAbort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOfflineFilesSimpleProgressImpl).End(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSimpleProgressImpl).ItemBegin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSimpleProgressImpl).ItemResult(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIOfflineFilesSuspend_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IOfflineFilesSuspend(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SuspendRoot(bSuspend: Int): Int = checkHresult(abiIOfflineFilesSuspend_3(ptr, bSuspend))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62c4560fu, 0xbc0bu, 0x48cau, 0xad9d34cb528d99a9uL)
    }
}

interface IOfflineFilesSuspendImpl {
    fun SuspendRoot(bSuspend: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62c4560fu, 0xbc0bu, 0x48cau, 0xad9d34cb528d99a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x62c4560fu, 0xbc0bu, 0x48cau, 0xad9d34cb528d99a9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOfflineFilesSuspendImpl).SuspendRoot(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesSuspendInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IOfflineFilesSuspendInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsSuspended(pbSuspended: CPointer<*>?, pbSuspendedRoot: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSuspendInfo_3(ptr, pbSuspended, pbSuspendedRoot))
    fun IsSuspended(pbSuspended: CValuesRef<*>?, pbSuspendedRoot: CValuesRef<*>?): Int = memScoped { IsSuspended(pbSuspended?.getPointer(this), pbSuspendedRoot?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa457c25bu, 0x4e9cu, 0x4b04u, 0x85af8932ccd97889uL)
    }
}

interface IOfflineFilesSuspendInfoImpl {
    fun IsSuspended(pbSuspended: COpaquePointer?, pbSuspendedRoot: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa457c25bu, 0x4e9cu, 0x4b04u, 0x85af8932ccd97889uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa457c25bu, 0x4e9cu, 0x4b04u, 0x85af8932ccd97889uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSuspendInfoImpl).IsSuspended(a0, a1) } },
            ))
        }
    }
}

private fun abiIOfflineFilesSyncConflictHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, a3.toInt(), address(a4), address(a5))

open class IOfflineFilesSyncConflictHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ResolveConflict(pszPath: CPointer<*>?, fStateKnown: UInt, state: Int, fChangeDetails: UInt, pConflictResolution: CPointer<*>?, ppszNewName: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncConflictHandler_3(ptr, pszPath, fStateKnown, state, fChangeDetails, pConflictResolution, ppszNewName))
    fun ResolveConflict(pszPath: CValuesRef<*>?, fStateKnown: UInt, state: Int, fChangeDetails: UInt, pConflictResolution: CValuesRef<*>?, ppszNewName: CValuesRef<*>?): Int = memScoped { ResolveConflict(pszPath?.getPointer(this), fStateKnown, state, fChangeDetails, pConflictResolution?.getPointer(this), ppszNewName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6dd5092u, 0xc65cu, 0x46b6u, 0x97b8fadd08e7e1beuL)
    }
}

interface IOfflineFilesSyncConflictHandlerImpl {
    fun ResolveConflict(pszPath: COpaquePointer?, fStateKnown: UInt, state: Int, fChangeDetails: UInt, pConflictResolution: COpaquePointer?, ppszNewName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6dd5092u, 0xc65cu, 0x46b6u, 0x97b8fadd08e7e1beuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb6dd5092u, 0xc65cu, 0x46b6u, 0x97b8fadd08e7e1beuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncConflictHandlerImpl).ResolveConflict(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIOfflineFilesSyncErrorInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesSyncErrorInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesSyncErrorInfo_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOfflineFilesSyncErrorInfo_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIOfflineFilesSyncErrorInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesSyncErrorInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesSyncErrorInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesSyncErrorInfo(ptr: COpaquePointer) : IOfflineFilesErrorInfo(ptr) {
    fun GetSyncOperation(pSyncOp: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncErrorInfo_5(ptr, pSyncOp))
    fun GetSyncOperation(pSyncOp: CValuesRef<*>?): Int = memScoped { GetSyncOperation(pSyncOp?.getPointer(this)) }
    fun GetItemChangeFlags(pdwItemChangeFlags: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncErrorInfo_6(ptr, pdwItemChangeFlags))
    fun GetItemChangeFlags(pdwItemChangeFlags: CValuesRef<*>?): Int = memScoped { GetItemChangeFlags(pdwItemChangeFlags?.getPointer(this)) }
    fun InfoEnumerated(pbLocalEnumerated: CPointer<*>?, pbRemoteEnumerated: CPointer<*>?, pbOriginalEnumerated: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncErrorInfo_7(ptr, pbLocalEnumerated, pbRemoteEnumerated, pbOriginalEnumerated))
    fun InfoEnumerated(pbLocalEnumerated: CValuesRef<*>?, pbRemoteEnumerated: CValuesRef<*>?, pbOriginalEnumerated: CValuesRef<*>?): Int = memScoped { InfoEnumerated(pbLocalEnumerated?.getPointer(this), pbRemoteEnumerated?.getPointer(this), pbOriginalEnumerated?.getPointer(this)) }
    fun InfoAvailable(pbLocalInfo: CPointer<*>?, pbRemoteInfo: CPointer<*>?, pbOriginalInfo: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncErrorInfo_8(ptr, pbLocalInfo, pbRemoteInfo, pbOriginalInfo))
    fun InfoAvailable(pbLocalInfo: CValuesRef<*>?, pbRemoteInfo: CValuesRef<*>?, pbOriginalInfo: CValuesRef<*>?): Int = memScoped { InfoAvailable(pbLocalInfo?.getPointer(this), pbRemoteInfo?.getPointer(this), pbOriginalInfo?.getPointer(this)) }
    fun GetLocalInfo(ppInfo: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncErrorInfo_9(ptr, ppInfo))
    fun GetLocalInfo(ppInfo: CValuesRef<*>?): Int = memScoped { GetLocalInfo(ppInfo?.getPointer(this)) }
    fun GetRemoteInfo(ppInfo: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncErrorInfo_10(ptr, ppInfo))
    fun GetRemoteInfo(ppInfo: CValuesRef<*>?): Int = memScoped { GetRemoteInfo(ppInfo?.getPointer(this)) }
    fun GetOriginalInfo(ppInfo: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncErrorInfo_11(ptr, ppInfo))
    fun GetOriginalInfo(ppInfo: CValuesRef<*>?): Int = memScoped { GetOriginalInfo(ppInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59f95e46u, 0xeb54u, 0x49d1u, 0xbe76de95458d01b0uL)
    }
}

interface IOfflineFilesSyncErrorInfoImpl : IOfflineFilesErrorInfoImpl {
    fun GetSyncOperation(pSyncOp: COpaquePointer?): Int
    fun GetItemChangeFlags(pdwItemChangeFlags: COpaquePointer?): Int
    fun InfoEnumerated(pbLocalEnumerated: COpaquePointer?, pbRemoteEnumerated: COpaquePointer?, pbOriginalEnumerated: COpaquePointer?): Int
    fun InfoAvailable(pbLocalInfo: COpaquePointer?, pbRemoteInfo: COpaquePointer?, pbOriginalInfo: COpaquePointer?): Int
    fun GetLocalInfo(ppInfo: COpaquePointer?): Int
    fun GetRemoteInfo(ppInfo: COpaquePointer?): Int
    fun GetOriginalInfo(ppInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59f95e46u, 0xeb54u, 0x49d1u, 0xbe76de95458d01b0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x59f95e46u, 0xeb54u, 0x49d1u, 0xbe76de95458d01b0uL), guidOf(0x7112fa5fu, 0x7571u, 0x435au, 0x8eb7195c7c1429bcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorInfoImpl).GetRawData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorInfoImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorInfoImpl).GetSyncOperation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorInfoImpl).GetItemChangeFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorInfoImpl).InfoEnumerated(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorInfoImpl).InfoAvailable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorInfoImpl).GetLocalInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorInfoImpl).GetRemoteInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorInfoImpl).GetOriginalInfo(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesSyncErrorItemInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIOfflineFilesSyncErrorItemInfo_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesSyncErrorItemInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesSyncErrorItemInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFileAttributes(pdwAttributes: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncErrorItemInfo_3(ptr, pdwAttributes))
    fun GetFileAttributes(pdwAttributes: CValuesRef<*>?): Int = memScoped { GetFileAttributes(pdwAttributes?.getPointer(this)) }
    fun GetFileTimes(pftLastWrite: CPointer<*>?, pftChange: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncErrorItemInfo_4(ptr, pftLastWrite, pftChange))
    fun GetFileTimes(pftLastWrite: CValuesRef<*>?, pftChange: CValuesRef<*>?): Int = memScoped { GetFileTimes(pftLastWrite?.getPointer(this), pftChange?.getPointer(this)) }
    fun GetFileSize(pSize: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncErrorItemInfo_5(ptr, pSize))
    fun GetFileSize(pSize: CValuesRef<*>?): Int = memScoped { GetFileSize(pSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xecdbaf0du, 0x6a18u, 0x4d55u, 0x8017108f7660ba44uL)
    }
}

interface IOfflineFilesSyncErrorItemInfoImpl {
    fun GetFileAttributes(pdwAttributes: COpaquePointer?): Int
    fun GetFileTimes(pftLastWrite: COpaquePointer?, pftChange: COpaquePointer?): Int
    fun GetFileSize(pSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xecdbaf0du, 0x6a18u, 0x4d55u, 0x8017108f7660ba44uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xecdbaf0du, 0x6a18u, 0x4d55u, 0x8017108f7660ba44uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorItemInfoImpl).GetFileAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorItemInfoImpl).GetFileTimes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncErrorItemInfoImpl).GetFileSize(a0) } },
            ))
        }
    }
}

private fun abiIOfflineFilesSyncProgress_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIOfflineFilesSyncProgress_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

open class IOfflineFilesSyncProgress(ptr: COpaquePointer) : IOfflineFilesProgress(ptr) {
    fun SyncItemBegin(pszFile: CPointer<*>?, pResponse: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncProgress_6(ptr, pszFile, pResponse))
    fun SyncItemBegin(pszFile: CValuesRef<*>?, pResponse: CValuesRef<*>?): Int = memScoped { SyncItemBegin(pszFile?.getPointer(this), pResponse?.getPointer(this)) }
    fun SyncItemResult(pszFile: CPointer<*>?, hrResult: Int, pErrorInfo: CPointer<*>?, pResponse: CPointer<*>?): Int = checkHresult(abiIOfflineFilesSyncProgress_7(ptr, pszFile, hrResult, pErrorInfo, pResponse))
    fun SyncItemResult(pszFile: CValuesRef<*>?, hrResult: Int, pErrorInfo: CValuesRef<*>?, pResponse: CValuesRef<*>?): Int = memScoped { SyncItemResult(pszFile?.getPointer(this), hrResult, pErrorInfo?.getPointer(this), pResponse?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6931f49au, 0x6fc7u, 0x4c1bu, 0xb26556793fc451b7uL)
    }
}

interface IOfflineFilesSyncProgressImpl : IOfflineFilesProgressImpl {
    fun SyncItemBegin(pszFile: COpaquePointer?, pResponse: COpaquePointer?): Int
    fun SyncItemResult(pszFile: COpaquePointer?, hrResult: Int, pErrorInfo: COpaquePointer?, pResponse: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6931f49au, 0x6fc7u, 0x4c1bu, 0xb26556793fc451b7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6931f49au, 0x6fc7u, 0x4c1bu, 0xb26556793fc451b7uL), guidOf(0xfad63237u, 0xc55bu, 0x4911u, 0x9850bcf96d4c979euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncProgressImpl).Begin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncProgressImpl).QueryAbort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IOfflineFilesSyncProgressImpl).End(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncProgressImpl).SyncItemBegin(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IOfflineFilesSyncProgressImpl).SyncItemResult(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIOfflineFilesTransparentCacheInfo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IOfflineFilesTransparentCacheInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsTransparentlyCached(pbTransparentlyCached: CPointer<*>?): Int = checkHresult(abiIOfflineFilesTransparentCacheInfo_3(ptr, pbTransparentlyCached))
    fun IsTransparentlyCached(pbTransparentlyCached: CValuesRef<*>?): Int = memScoped { IsTransparentlyCached(pbTransparentlyCached?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcaf4a01u, 0x5b68u, 0x4b56u, 0xa6a18d2786ede8e3uL)
    }
}

interface IOfflineFilesTransparentCacheInfoImpl {
    fun IsTransparentlyCached(pbTransparentlyCached: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbcaf4a01u, 0x5b68u, 0x4b56u, 0xa6a18d2786ede8e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbcaf4a01u, 0x5b68u, 0x4b56u, 0xa6a18d2786ede8e3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IOfflineFilesTransparentCacheInfoImpl).IsTransparentlyCached(a0) } },
            ))
        }
    }
}

typealias OFFLINEFILES_CACHING_MODE = Int

const val OFFLINEFILES_CACHING_MODE_NONE: Int = 0

const val OFFLINEFILES_CACHING_MODE_NOCACHING: Int = 1

const val OFFLINEFILES_CACHING_MODE_MANUAL: Int = 2

const val OFFLINEFILES_CACHING_MODE_AUTO_DOC: Int = 3

const val OFFLINEFILES_CACHING_MODE_AUTO_PROGANDDOC: Int = 4

typealias OFFLINEFILES_COMPARE = Int

const val OFFLINEFILES_COMPARE_EQ: Int = 0

const val OFFLINEFILES_COMPARE_NEQ: Int = 1

const val OFFLINEFILES_COMPARE_LT: Int = 2

const val OFFLINEFILES_COMPARE_GT: Int = 3

const val OFFLINEFILES_COMPARE_LTE: Int = 4

const val OFFLINEFILES_COMPARE_GTE: Int = 5

typealias OFFLINEFILES_CONNECT_STATE = Int

const val OFFLINEFILES_CONNECT_STATE_UNKNOWN: Int = 0

const val OFFLINEFILES_CONNECT_STATE_OFFLINE: Int = 1

const val OFFLINEFILES_CONNECT_STATE_ONLINE: Int = 2

const val OFFLINEFILES_CONNECT_STATE_TRANSPARENTLY_CACHED: Int = 3

const val OFFLINEFILES_CONNECT_STATE_PARTLY_TRANSPARENTLY_CACHED: Int = 4

typealias OFFLINEFILES_EVENTS = Int

const val OFFLINEFILES_EVENT_CACHEMOVED: Int = 0

const val OFFLINEFILES_EVENT_CACHEISFULL: Int = 1

const val OFFLINEFILES_EVENT_CACHEISCORRUPTED: Int = 2

const val OFFLINEFILES_EVENT_ENABLED: Int = 3

const val OFFLINEFILES_EVENT_ENCRYPTIONCHANGED: Int = 4

const val OFFLINEFILES_EVENT_SYNCBEGIN: Int = 5

const val OFFLINEFILES_EVENT_SYNCFILERESULT: Int = 6

const val OFFLINEFILES_EVENT_SYNCCONFLICTRECADDED: Int = 7

const val OFFLINEFILES_EVENT_SYNCCONFLICTRECUPDATED: Int = 8

const val OFFLINEFILES_EVENT_SYNCCONFLICTRECREMOVED: Int = 9

const val OFFLINEFILES_EVENT_SYNCEND: Int = 10

const val OFFLINEFILES_EVENT_BACKGROUNDSYNCBEGIN: Int = 11

const val OFFLINEFILES_EVENT_BACKGROUNDSYNCEND: Int = 12

const val OFFLINEFILES_EVENT_NETTRANSPORTARRIVED: Int = 13

const val OFFLINEFILES_EVENT_NONETTRANSPORTS: Int = 14

const val OFFLINEFILES_EVENT_ITEMDISCONNECTED: Int = 15

const val OFFLINEFILES_EVENT_ITEMRECONNECTED: Int = 16

const val OFFLINEFILES_EVENT_ITEMAVAILABLEOFFLINE: Int = 17

const val OFFLINEFILES_EVENT_ITEMNOTAVAILABLEOFFLINE: Int = 18

const val OFFLINEFILES_EVENT_ITEMPINNED: Int = 19

const val OFFLINEFILES_EVENT_ITEMNOTPINNED: Int = 20

const val OFFLINEFILES_EVENT_ITEMMODIFIED: Int = 21

const val OFFLINEFILES_EVENT_ITEMADDEDTOCACHE: Int = 22

const val OFFLINEFILES_EVENT_ITEMDELETEDFROMCACHE: Int = 23

const val OFFLINEFILES_EVENT_ITEMRENAMED: Int = 24

const val OFFLINEFILES_EVENT_DATALOST: Int = 25

const val OFFLINEFILES_EVENT_PING: Int = 26

const val OFFLINEFILES_EVENT_ITEMRECONNECTBEGIN: Int = 27

const val OFFLINEFILES_EVENT_ITEMRECONNECTEND: Int = 28

const val OFFLINEFILES_EVENT_CACHEEVICTBEGIN: Int = 29

const val OFFLINEFILES_EVENT_CACHEEVICTEND: Int = 30

const val OFFLINEFILES_EVENT_POLICYCHANGEDETECTED: Int = 31

const val OFFLINEFILES_EVENT_PREFERENCECHANGEDETECTED: Int = 32

const val OFFLINEFILES_EVENT_SETTINGSCHANGESAPPLIED: Int = 33

const val OFFLINEFILES_EVENT_TRANSPARENTCACHEITEMNOTIFY: Int = 34

const val OFFLINEFILES_EVENT_PREFETCHFILEBEGIN: Int = 35

const val OFFLINEFILES_EVENT_PREFETCHFILEEND: Int = 36

const val OFFLINEFILES_EVENT_PREFETCHCLOSEHANDLEBEGIN: Int = 37

const val OFFLINEFILES_EVENT_PREFETCHCLOSEHANDLEEND: Int = 38

const val OFFLINEFILES_NUM_EVENTS: Int = 39

typealias OFFLINEFILES_ITEM_COPY = Int

const val OFFLINEFILES_ITEM_COPY_LOCAL: Int = 0

const val OFFLINEFILES_ITEM_COPY_REMOTE: Int = 1

const val OFFLINEFILES_ITEM_COPY_ORIGINAL: Int = 2

typealias OFFLINEFILES_ITEM_TIME = Int

const val OFFLINEFILES_ITEM_TIME_CREATION: Int = 0

const val OFFLINEFILES_ITEM_TIME_LASTACCESS: Int = 1

const val OFFLINEFILES_ITEM_TIME_LASTWRITE: Int = 2

typealias OFFLINEFILES_ITEM_TYPE = Int

const val OFFLINEFILES_ITEM_TYPE_FILE: Int = 0

const val OFFLINEFILES_ITEM_TYPE_DIRECTORY: Int = 1

const val OFFLINEFILES_ITEM_TYPE_SHARE: Int = 2

const val OFFLINEFILES_ITEM_TYPE_SERVER: Int = 3

typealias OFFLINEFILES_OFFLINE_REASON = Int

const val OFFLINEFILES_OFFLINE_REASON_UNKNOWN: Int = 0

const val OFFLINEFILES_OFFLINE_REASON_NOT_APPLICABLE: Int = 1

const val OFFLINEFILES_OFFLINE_REASON_CONNECTION_FORCED: Int = 2

const val OFFLINEFILES_OFFLINE_REASON_CONNECTION_SLOW: Int = 3

const val OFFLINEFILES_OFFLINE_REASON_CONNECTION_ERROR: Int = 4

const val OFFLINEFILES_OFFLINE_REASON_ITEM_VERSION_CONFLICT: Int = 5

const val OFFLINEFILES_OFFLINE_REASON_ITEM_SUSPENDED: Int = 6

typealias OFFLINEFILES_OP_RESPONSE = Int

const val OFFLINEFILES_OP_CONTINUE: Int = 0

const val OFFLINEFILES_OP_RETRY: Int = 1

const val OFFLINEFILES_OP_ABORT: Int = 2

typealias OFFLINEFILES_PATHFILTER_MATCH = Int

const val OFFLINEFILES_PATHFILTER_SELF: Int = 0

const val OFFLINEFILES_PATHFILTER_CHILD: Int = 1

const val OFFLINEFILES_PATHFILTER_DESCENDENT: Int = 2

const val OFFLINEFILES_PATHFILTER_SELFORCHILD: Int = 3

const val OFFLINEFILES_PATHFILTER_SELFORDESCENDENT: Int = 4

typealias OFFLINEFILES_SETTING_VALUE_TYPE = Int

const val OFFLINEFILES_SETTING_VALUE_UI4: Int = 0

const val OFFLINEFILES_SETTING_VALUE_BSTR: Int = 1

const val OFFLINEFILES_SETTING_VALUE_BSTR_DBLNULTERM: Int = 2

const val OFFLINEFILES_SETTING_VALUE_2DIM_ARRAY_BSTR_UI4: Int = 3

const val OFFLINEFILES_SETTING_VALUE_2DIM_ARRAY_BSTR_BSTR: Int = 4

typealias OFFLINEFILES_SYNC_CONFLICT_RESOLVE = Int

const val OFFLINEFILES_SYNC_CONFLICT_RESOLVE_NONE: Int = 0

const val OFFLINEFILES_SYNC_CONFLICT_RESOLVE_KEEPLOCAL: Int = 1

const val OFFLINEFILES_SYNC_CONFLICT_RESOLVE_KEEPREMOTE: Int = 2

const val OFFLINEFILES_SYNC_CONFLICT_RESOLVE_KEEPALLCHANGES: Int = 3

const val OFFLINEFILES_SYNC_CONFLICT_RESOLVE_KEEPLATEST: Int = 4

const val OFFLINEFILES_SYNC_CONFLICT_RESOLVE_LOG: Int = 5

const val OFFLINEFILES_SYNC_CONFLICT_RESOLVE_SKIP: Int = 6

const val OFFLINEFILES_SYNC_CONFLICT_ABORT: Int = 7

const val OFFLINEFILES_SYNC_CONFLICT_RESOLVE_NUMCODES: Int = 8

typealias OFFLINEFILES_SYNC_OPERATION = Int

const val OFFLINEFILES_SYNC_OPERATION_CREATE_COPY_ON_SERVER: Int = 0

const val OFFLINEFILES_SYNC_OPERATION_CREATE_COPY_ON_CLIENT: Int = 1

const val OFFLINEFILES_SYNC_OPERATION_SYNC_TO_SERVER: Int = 2

const val OFFLINEFILES_SYNC_OPERATION_SYNC_TO_CLIENT: Int = 3

const val OFFLINEFILES_SYNC_OPERATION_DELETE_SERVER_COPY: Int = 4

const val OFFLINEFILES_SYNC_OPERATION_DELETE_CLIENT_COPY: Int = 5

const val OFFLINEFILES_SYNC_OPERATION_PIN: Int = 6

const val OFFLINEFILES_SYNC_OPERATION_PREPARE: Int = 7

typealias OFFLINEFILES_SYNC_STATE = Int

const val OFFLINEFILES_SYNC_STATE_Stable: Int = 0

const val OFFLINEFILES_SYNC_STATE_FileOnClient_DirOnServer: Int = 1

const val OFFLINEFILES_SYNC_STATE_FileOnClient_NoServerCopy: Int = 2

const val OFFLINEFILES_SYNC_STATE_DirOnClient_FileOnServer: Int = 3

const val OFFLINEFILES_SYNC_STATE_DirOnClient_FileChangedOnServer: Int = 4

const val OFFLINEFILES_SYNC_STATE_DirOnClient_NoServerCopy: Int = 5

const val OFFLINEFILES_SYNC_STATE_FileCreatedOnClient_NoServerCopy: Int = 6

const val OFFLINEFILES_SYNC_STATE_FileCreatedOnClient_FileChangedOnServer: Int = 7

const val OFFLINEFILES_SYNC_STATE_FileCreatedOnClient_DirChangedOnServer: Int = 8

const val OFFLINEFILES_SYNC_STATE_FileCreatedOnClient_FileOnServer: Int = 9

const val OFFLINEFILES_SYNC_STATE_FileCreatedOnClient_DirOnServer: Int = 10

const val OFFLINEFILES_SYNC_STATE_FileCreatedOnClient_DeletedOnServer: Int = 11

const val OFFLINEFILES_SYNC_STATE_FileChangedOnClient_ChangedOnServer: Int = 12

const val OFFLINEFILES_SYNC_STATE_FileChangedOnClient_DirOnServer: Int = 13

const val OFFLINEFILES_SYNC_STATE_FileChangedOnClient_DirChangedOnServer: Int = 14

const val OFFLINEFILES_SYNC_STATE_FileChangedOnClient_DeletedOnServer: Int = 15

const val OFFLINEFILES_SYNC_STATE_FileSparseOnClient_ChangedOnServer: Int = 16

const val OFFLINEFILES_SYNC_STATE_FileSparseOnClient_DeletedOnServer: Int = 17

const val OFFLINEFILES_SYNC_STATE_FileSparseOnClient_DirOnServer: Int = 18

const val OFFLINEFILES_SYNC_STATE_FileSparseOnClient_DirChangedOnServer: Int = 19

const val OFFLINEFILES_SYNC_STATE_DirCreatedOnClient_NoServerCopy: Int = 20

const val OFFLINEFILES_SYNC_STATE_DirCreatedOnClient_DirOnServer: Int = 21

const val OFFLINEFILES_SYNC_STATE_DirCreatedOnClient_FileOnServer: Int = 22

const val OFFLINEFILES_SYNC_STATE_DirCreatedOnClient_FileChangedOnServer: Int = 23

const val OFFLINEFILES_SYNC_STATE_DirCreatedOnClient_DirChangedOnServer: Int = 24

const val OFFLINEFILES_SYNC_STATE_DirCreatedOnClient_DeletedOnServer: Int = 25

const val OFFLINEFILES_SYNC_STATE_DirChangedOnClient_FileOnServer: Int = 26

const val OFFLINEFILES_SYNC_STATE_DirChangedOnClient_FileChangedOnServer: Int = 27

const val OFFLINEFILES_SYNC_STATE_DirChangedOnClient_ChangedOnServer: Int = 28

const val OFFLINEFILES_SYNC_STATE_DirChangedOnClient_DeletedOnServer: Int = 29

const val OFFLINEFILES_SYNC_STATE_NoClientCopy_FileOnServer: Int = 30

const val OFFLINEFILES_SYNC_STATE_NoClientCopy_DirOnServer: Int = 31

const val OFFLINEFILES_SYNC_STATE_NoClientCopy_FileChangedOnServer: Int = 32

const val OFFLINEFILES_SYNC_STATE_NoClientCopy_DirChangedOnServer: Int = 33

const val OFFLINEFILES_SYNC_STATE_DeletedOnClient_FileOnServer: Int = 34

const val OFFLINEFILES_SYNC_STATE_DeletedOnClient_DirOnServer: Int = 35

const val OFFLINEFILES_SYNC_STATE_DeletedOnClient_FileChangedOnServer: Int = 36

const val OFFLINEFILES_SYNC_STATE_DeletedOnClient_DirChangedOnServer: Int = 37

const val OFFLINEFILES_SYNC_STATE_FileSparseOnClient: Int = 38

const val OFFLINEFILES_SYNC_STATE_FileChangedOnClient: Int = 39

const val OFFLINEFILES_SYNC_STATE_FileRenamedOnClient: Int = 40

const val OFFLINEFILES_SYNC_STATE_DirSparseOnClient: Int = 41

const val OFFLINEFILES_SYNC_STATE_DirChangedOnClient: Int = 42

const val OFFLINEFILES_SYNC_STATE_DirRenamedOnClient: Int = 43

const val OFFLINEFILES_SYNC_STATE_FileChangedOnServer: Int = 44

const val OFFLINEFILES_SYNC_STATE_FileRenamedOnServer: Int = 45

const val OFFLINEFILES_SYNC_STATE_FileDeletedOnServer: Int = 46

const val OFFLINEFILES_SYNC_STATE_DirChangedOnServer: Int = 47

const val OFFLINEFILES_SYNC_STATE_DirRenamedOnServer: Int = 48

const val OFFLINEFILES_SYNC_STATE_DirDeletedOnServer: Int = 49

const val OFFLINEFILES_SYNC_STATE_FileReplacedAndDeletedOnClient_FileOnServer: Int = 50

const val OFFLINEFILES_SYNC_STATE_FileReplacedAndDeletedOnClient_FileChangedOnServer: Int = 51

const val OFFLINEFILES_SYNC_STATE_FileReplacedAndDeletedOnClient_DirOnServer: Int = 52

const val OFFLINEFILES_SYNC_STATE_FileReplacedAndDeletedOnClient_DirChangedOnServer: Int = 53

const val OFFLINEFILES_SYNC_STATE_NUMSTATES: Int = 54

val OfflineFilesCache: CValue<GUID> get() = guidOf(0x48c6be7cu, 0x3871u, 0x43ccu, 0xb46f1449a1bb2ff3uL)

val OfflineFilesSetting: CValue<GUID> get() = guidOf(0xfd3659e9u, 0xa920u, 0x4123u, 0xad647fc76c7aacdfuL)

