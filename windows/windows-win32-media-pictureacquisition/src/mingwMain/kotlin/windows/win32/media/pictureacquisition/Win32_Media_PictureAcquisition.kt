@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.pictureacquisition

import kotlinx.cinterop.*
import windows.runtime.*

val PKEY_PhotoAcquire_RelativePathname: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf23377u, 0x7ac6u, 0x4b7au, 0x8443345e731fa57auL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val PKEY_PhotoAcquire_FinalFilename: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf23377u, 0x7ac6u, 0x4b7au, 0x8443345e731fa57auL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val PKEY_PhotoAcquire_GroupTag: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf23377u, 0x7ac6u, 0x4b7au, 0x8443345e731fa57auL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val PKEY_PhotoAcquire_TransferResult: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf23377u, 0x7ac6u, 0x4b7au, 0x8443345e731fa57auL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val PKEY_PhotoAcquire_OriginalFilename: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf23377u, 0x7ac6u, 0x4b7au, 0x8443345e731fa57auL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val PKEY_PhotoAcquire_CameraSequenceNumber: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf23377u, 0x7ac6u, 0x4b7au, 0x8443345e731fa57auL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val PKEY_PhotoAcquire_IntermediateFile: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf23377u, 0x7ac6u, 0x4b7au, 0x8443345e731fa57auL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val PKEY_PhotoAcquire_SkipImport: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf23377u, 0x7ac6u, 0x4b7au, 0x8443345e731fa57auL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val PKEY_PhotoAcquire_DuplicateDetectionID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xf23377u, 0x7ac6u, 0x4b7au, 0x8443345e731fa57auL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

const val PROGRESS_INDETERMINATE: Int = -1

const val PHOTOACQ_ERROR_RESTART_REQUIRED: Int = -2147180543

const val PHOTOACQ_RUN_DEFAULT: UInt = 0x0u

const val PHOTOACQ_NO_GALLERY_LAUNCH: UInt = 0x1u

const val PHOTOACQ_DISABLE_AUTO_ROTATE: UInt = 0x2u

const val PHOTOACQ_DISABLE_PLUGINS: UInt = 0x4u

const val PHOTOACQ_DISABLE_GROUP_TAG_PROMPT: UInt = 0x8u

const val PHOTOACQ_DISABLE_DB_INTEGRATION: UInt = 0x10u

const val PHOTOACQ_DELETE_AFTER_ACQUIRE: UInt = 0x20u

const val PHOTOACQ_DISABLE_DUPLICATE_DETECTION: UInt = 0x40u

const val PHOTOACQ_ENABLE_THUMBNAIL_CACHING: UInt = 0x80u

const val PHOTOACQ_DISABLE_METADATA_WRITE: UInt = 0x100u

const val PHOTOACQ_DISABLE_THUMBNAIL_PROGRESS: UInt = 0x200u

const val PHOTOACQ_DISABLE_SETTINGS_LINK: UInt = 0x400u

const val PHOTOACQ_ABORT_ON_SETTINGS_UPDATE: UInt = 0x800u

const val PHOTOACQ_IMPORT_VIDEO_AS_MULTIPLE_FILES: UInt = 0x1000u

const val DSF_WPD_DEVICES: UInt = 0x1u

const val DSF_WIA_CAMERAS: UInt = 0x2u

const val DSF_WIA_SCANNERS: UInt = 0x4u

const val DSF_STI_DEVICES: UInt = 0x8u

const val DSF_TWAIN_DEVICES: UInt = 0x10u

const val DSF_FS_DEVICES: UInt = 0x20u

const val DSF_DV_DEVICES: UInt = 0x40u

const val DSF_ALL_DEVICES: UInt = 0xffffu

const val DSF_CPL_MODE: UInt = 0x10000u

const val DSF_SHOW_OFFLINE: UInt = 0x20000u

const val PAPS_PRESAVE: UInt = 0x0u

const val PAPS_POSTSAVE: UInt = 0x1u

const val PAPS_CLEANUP: UInt = 0x2u

typealias DEVICE_SELECTION_DEVICE_TYPE = Int

const val DST_UNKNOWN_DEVICE: Int = 0

const val DST_WPD_DEVICE: Int = 1

const val DST_WIA_DEVICE: Int = 2

const val DST_STI_DEVICE: Int = 3

const val DSF_TWAIN_DEVICE: Int = 4

const val DST_FS_DEVICE: Int = 5

const val DST_DV_DEVICE: Int = 6

typealias ERROR_ADVISE_MESSAGE_TYPE = Int

const val PHOTOACQUIRE_ERROR_SKIPRETRYCANCEL: Int = 0

const val PHOTOACQUIRE_ERROR_RETRYCANCEL: Int = 1

const val PHOTOACQUIRE_ERROR_YESNO: Int = 2

const val PHOTOACQUIRE_ERROR_OK: Int = 3

typealias ERROR_ADVISE_RESULT = Int

const val PHOTOACQUIRE_RESULT_YES: Int = 0

const val PHOTOACQUIRE_RESULT_NO: Int = 1

const val PHOTOACQUIRE_RESULT_OK: Int = 2

const val PHOTOACQUIRE_RESULT_SKIP: Int = 3

const val PHOTOACQUIRE_RESULT_SKIP_ALL: Int = 4

const val PHOTOACQUIRE_RESULT_RETRY: Int = 5

const val PHOTOACQUIRE_RESULT_ABORT: Int = 6

private fun abiIPhotoAcquire_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhotoAcquire_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIPhotoAcquire_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPhotoAcquire(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePhotoSource(pszDevice: CPointer<*>?, ppPhotoAcquireSource: CPointer<*>?): Int = checkHresult(abiIPhotoAcquire_3(ptr, pszDevice, ppPhotoAcquireSource))
    fun CreatePhotoSource(pszDevice: CValuesRef<*>?, ppPhotoAcquireSource: CValuesRef<*>?): Int = memScoped { CreatePhotoSource(pszDevice?.getPointer(this), ppPhotoAcquireSource?.getPointer(this)) }
    fun Acquire(pPhotoAcquireSource: CPointer<*>?, fShowProgress: Int, hWndParent: CPointer<*>?, pszApplicationName: CPointer<*>?, pPhotoAcquireProgressCB: CPointer<*>?): Int = checkHresult(abiIPhotoAcquire_4(ptr, pPhotoAcquireSource, fShowProgress, hWndParent, pszApplicationName, pPhotoAcquireProgressCB))
    fun Acquire(pPhotoAcquireSource: CValuesRef<*>?, fShowProgress: Int, hWndParent: CValuesRef<*>?, pszApplicationName: CValuesRef<*>?, pPhotoAcquireProgressCB: CValuesRef<*>?): Int = memScoped { Acquire(pPhotoAcquireSource?.getPointer(this), fShowProgress, hWndParent?.getPointer(this), pszApplicationName?.getPointer(this), pPhotoAcquireProgressCB?.getPointer(this)) }
    fun EnumResults(ppEnumFilePaths: CPointer<*>?): Int = checkHresult(abiIPhotoAcquire_5(ptr, ppEnumFilePaths))
    fun EnumResults(ppEnumFilePaths: CValuesRef<*>?): Int = memScoped { EnumResults(ppEnumFilePaths?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf23353u, 0xe31bu, 0x4955u, 0xa8adca5ebf31e2ceuL)
    }
}

interface IPhotoAcquireImpl {
    fun CreatePhotoSource(pszDevice: COpaquePointer?, ppPhotoAcquireSource: COpaquePointer?): Int
    fun Acquire(pPhotoAcquireSource: COpaquePointer?, fShowProgress: Int, hWndParent: COpaquePointer?, pszApplicationName: COpaquePointer?, pPhotoAcquireProgressCB: COpaquePointer?): Int
    fun EnumResults(ppEnumFilePaths: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf23353u, 0xe31bu, 0x4955u, 0xa8adca5ebf31e2ceuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf23353u, 0xe31bu, 0x4955u, 0xa8adca5ebf31e2ceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireImpl).CreatePhotoSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireImpl).Acquire(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireImpl).EnumResults(a0) } },
            ))
        }
    }
}

private fun abiIPhotoAcquireDeviceSelectionDialog_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireDeviceSelectionDialog_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireDeviceSelectionDialog_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IPhotoAcquireDeviceSelectionDialog(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetTitle(pszTitle: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireDeviceSelectionDialog_3(ptr, pszTitle))
    fun SetTitle(pszTitle: CValuesRef<*>?): Int = memScoped { SetTitle(pszTitle?.getPointer(this)) }
    fun SetSubmitButtonText(pszSubmitButtonText: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireDeviceSelectionDialog_4(ptr, pszSubmitButtonText))
    fun SetSubmitButtonText(pszSubmitButtonText: CValuesRef<*>?): Int = memScoped { SetSubmitButtonText(pszSubmitButtonText?.getPointer(this)) }
    fun DoModal(hWndParent: CPointer<*>?, dwDeviceFlags: UInt, pbstrDeviceId: CPointer<*>?, pnDeviceType: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireDeviceSelectionDialog_5(ptr, hWndParent, dwDeviceFlags, pbstrDeviceId, pnDeviceType))
    fun DoModal(hWndParent: CValuesRef<*>?, dwDeviceFlags: UInt, pbstrDeviceId: CValuesRef<*>?, pnDeviceType: CValuesRef<*>?): Int = memScoped { DoModal(hWndParent?.getPointer(this), dwDeviceFlags, pbstrDeviceId?.getPointer(this), pnDeviceType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf28837u, 0x55ddu, 0x4f37u, 0xaaf56855a9640467uL)
    }
}

interface IPhotoAcquireDeviceSelectionDialogImpl {
    fun SetTitle(pszTitle: COpaquePointer?): Int
    fun SetSubmitButtonText(pszSubmitButtonText: COpaquePointer?): Int
    fun DoModal(hWndParent: COpaquePointer?, dwDeviceFlags: UInt, pbstrDeviceId: COpaquePointer?, pnDeviceType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf28837u, 0x55ddu, 0x4f37u, 0xaaf56855a9640467uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf28837u, 0x55ddu, 0x4f37u, 0xaaf56855a9640467uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireDeviceSelectionDialogImpl).SetTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireDeviceSelectionDialogImpl).SetSubmitButtonText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireDeviceSelectionDialogImpl).DoModal(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIPhotoAcquireItem_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireItem_4(self: COpaquePointer?, a0: CValue<platform.windows.SIZE>, a1: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<platform.windows.SIZE>()), address(a1)) }

private fun abiIPhotoAcquireItem_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhotoAcquireItem_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhotoAcquireItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireItem_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhotoAcquireItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireItem_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IPhotoAcquireItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItemName(pbstrItemName: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireItem_3(ptr, pbstrItemName))
    fun GetItemName(pbstrItemName: CValuesRef<*>?): Int = memScoped { GetItemName(pbstrItemName?.getPointer(this)) }
    fun GetThumbnail(sizeThumbnail: CValue<platform.windows.SIZE>, phbmpThumbnail: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireItem_4(ptr, sizeThumbnail, phbmpThumbnail))
    fun GetThumbnail(sizeThumbnail: CValue<platform.windows.SIZE>, phbmpThumbnail: CValuesRef<*>?): Int = memScoped { GetThumbnail(sizeThumbnail, phbmpThumbnail?.getPointer(this)) }
    fun GetProperty(key: CPointer<*>?, pv: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireItem_5(ptr, key, pv))
    fun GetProperty(key: CValuesRef<*>?, pv: CValuesRef<*>?): Int = memScoped { GetProperty(key?.getPointer(this), pv?.getPointer(this)) }
    fun SetProperty(key: CPointer<*>?, pv: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireItem_6(ptr, key, pv))
    fun SetProperty(key: CValuesRef<*>?, pv: CValuesRef<*>?): Int = memScoped { SetProperty(key?.getPointer(this), pv?.getPointer(this)) }
    fun GetStream(ppStream: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireItem_7(ptr, ppStream))
    fun GetStream(ppStream: CValuesRef<*>?): Int = memScoped { GetStream(ppStream?.getPointer(this)) }
    fun CanDelete(pfCanDelete: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireItem_8(ptr, pfCanDelete))
    fun CanDelete(pfCanDelete: CValuesRef<*>?): Int = memScoped { CanDelete(pfCanDelete?.getPointer(this)) }
    fun Delete(): Int = checkHresult(abiIPhotoAcquireItem_9(ptr))
    fun GetSubItemCount(pnCount: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireItem_10(ptr, pnCount))
    fun GetSubItemCount(pnCount: CValuesRef<*>?): Int = memScoped { GetSubItemCount(pnCount?.getPointer(this)) }
    fun GetSubItemAt(nItemIndex: UInt, ppPhotoAcquireItem: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireItem_11(ptr, nItemIndex, ppPhotoAcquireItem))
    fun GetSubItemAt(nItemIndex: UInt, ppPhotoAcquireItem: CValuesRef<*>?): Int = memScoped { GetSubItemAt(nItemIndex, ppPhotoAcquireItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf21c97u, 0x28bfu, 0x4c02u, 0xb8425e4e90139a30uL)
    }
}

interface IPhotoAcquireItemImpl {
    fun GetItemName(pbstrItemName: COpaquePointer?): Int
    fun GetProperty(key: COpaquePointer?, pv: COpaquePointer?): Int
    fun SetProperty(key: COpaquePointer?, pv: COpaquePointer?): Int
    fun GetStream(ppStream: COpaquePointer?): Int
    fun CanDelete(pfCanDelete: COpaquePointer?): Int
    fun Delete(): Int
    fun GetSubItemCount(pnCount: COpaquePointer?): Int
    fun GetSubItemAt(nItemIndex: UInt, ppPhotoAcquireItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf21c97u, 0x28bfu, 0x4c02u, 0xb8425e4e90139a30uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf21c97u, 0x28bfu, 0x4c02u, 0xb8425e4e90139a30uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireItemImpl).GetItemName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireItemImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireItemImpl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireItemImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireItemImpl).CanDelete(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireItemImpl).Delete() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireItemImpl).GetSubItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireItemImpl).GetSubItemAt(a0, a1) } },
            ))
        }
    }
}

private fun abiIPhotoAcquireOptionsDialog_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireOptionsDialog_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhotoAcquireOptionsDialog_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhotoAcquireOptionsDialog_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhotoAcquireOptionsDialog_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPhotoAcquireOptionsDialog(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pszRegistryRoot: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireOptionsDialog_3(ptr, pszRegistryRoot))
    fun Initialize(pszRegistryRoot: CValuesRef<*>?): Int = memScoped { Initialize(pszRegistryRoot?.getPointer(this)) }
    fun Create(hWndParent: CPointer<*>?, phWndDialog: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireOptionsDialog_4(ptr, hWndParent, phWndDialog))
    fun Create(hWndParent: CValuesRef<*>?, phWndDialog: CValuesRef<*>?): Int = memScoped { Create(hWndParent?.getPointer(this), phWndDialog?.getPointer(this)) }
    fun Destroy(): Int = checkHresult(abiIPhotoAcquireOptionsDialog_5(ptr))
    fun DoModal(hWndParent: CPointer<*>?, ppnReturnCode: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireOptionsDialog_6(ptr, hWndParent, ppnReturnCode))
    fun DoModal(hWndParent: CValuesRef<*>?, ppnReturnCode: CValuesRef<*>?): Int = memScoped { DoModal(hWndParent?.getPointer(this), ppnReturnCode?.getPointer(this)) }
    fun SaveData(): Int = checkHresult(abiIPhotoAcquireOptionsDialog_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2b3eeu, 0xbf64u, 0x47eeu, 0x89f44dedd79643f2uL)
    }
}

interface IPhotoAcquireOptionsDialogImpl {
    fun Initialize(pszRegistryRoot: COpaquePointer?): Int
    fun Create(hWndParent: COpaquePointer?, phWndDialog: COpaquePointer?): Int
    fun Destroy(): Int
    fun DoModal(hWndParent: COpaquePointer?, ppnReturnCode: COpaquePointer?): Int
    fun SaveData(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2b3eeu, 0xbf64u, 0x47eeu, 0x89f44dedd79643f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2b3eeu, 0xbf64u, 0x47eeu, 0x89f44dedd79643f2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireOptionsDialogImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireOptionsDialogImpl).Create(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireOptionsDialogImpl).Destroy() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireOptionsDialogImpl).DoModal(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireOptionsDialogImpl).SaveData() } },
            ))
        }
    }
}

private fun abiIPhotoAcquirePlugin_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhotoAcquirePlugin_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIPhotoAcquirePlugin_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoAcquirePlugin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPhotoAcquirePlugin(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pPhotoAcquireSource: CPointer<*>?, pPhotoAcquireProgressCB: CPointer<*>?): Int = checkHresult(abiIPhotoAcquirePlugin_3(ptr, pPhotoAcquireSource, pPhotoAcquireProgressCB))
    fun Initialize(pPhotoAcquireSource: CValuesRef<*>?, pPhotoAcquireProgressCB: CValuesRef<*>?): Int = memScoped { Initialize(pPhotoAcquireSource?.getPointer(this), pPhotoAcquireProgressCB?.getPointer(this)) }
    fun ProcessItem(dwAcquireStage: UInt, pPhotoAcquireItem: CPointer<*>?, pOriginalItemStream: CPointer<*>?, pszFinalFilename: CPointer<*>?, pPropertyStore: CPointer<*>?): Int = checkHresult(abiIPhotoAcquirePlugin_4(ptr, dwAcquireStage, pPhotoAcquireItem, pOriginalItemStream, pszFinalFilename, pPropertyStore))
    fun ProcessItem(dwAcquireStage: UInt, pPhotoAcquireItem: CValuesRef<*>?, pOriginalItemStream: CValuesRef<*>?, pszFinalFilename: CValuesRef<*>?, pPropertyStore: CValuesRef<*>?): Int = memScoped { ProcessItem(dwAcquireStage, pPhotoAcquireItem?.getPointer(this), pOriginalItemStream?.getPointer(this), pszFinalFilename?.getPointer(this), pPropertyStore?.getPointer(this)) }
    fun TransferComplete(hr: Int): Int = checkHresult(abiIPhotoAcquirePlugin_5(ptr, hr))
    fun DisplayConfigureDialog(hWndParent: CPointer<*>?): Int = checkHresult(abiIPhotoAcquirePlugin_6(ptr, hWndParent))
    fun DisplayConfigureDialog(hWndParent: CValuesRef<*>?): Int = memScoped { DisplayConfigureDialog(hWndParent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2dcebu, 0xecb8u, 0x4f77u, 0x8e47e7a987c83dd0uL)
    }
}

interface IPhotoAcquirePluginImpl {
    fun Initialize(pPhotoAcquireSource: COpaquePointer?, pPhotoAcquireProgressCB: COpaquePointer?): Int
    fun ProcessItem(dwAcquireStage: UInt, pPhotoAcquireItem: COpaquePointer?, pOriginalItemStream: COpaquePointer?, pszFinalFilename: COpaquePointer?, pPropertyStore: COpaquePointer?): Int
    fun TransferComplete(hr: Int): Int
    fun DisplayConfigureDialog(hWndParent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2dcebu, 0xecb8u, 0x4f77u, 0x8e47e7a987c83dd0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2dcebu, 0xecb8u, 0x4f77u, 0x8e47e7a987c83dd0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquirePluginImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPhotoAcquirePluginImpl).ProcessItem(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPhotoAcquirePluginImpl).TransferComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquirePluginImpl).DisplayConfigureDialog(a0) } },
            ))
        }
    }
}

private fun abiIPhotoAcquireProgressCB_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireProgressCB_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireProgressCB_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireProgressCB_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoAcquireProgressCB_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireProgressCB_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPhotoAcquireProgressCB_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireProgressCB_10(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIPhotoAcquireProgressCB_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIPhotoAcquireProgressCB_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoAcquireProgressCB_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireProgressCB_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPhotoAcquireProgressCB_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhotoAcquireProgressCB_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIPhotoAcquireProgressCB_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoAcquireProgressCB_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoAcquireProgressCB_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireProgressCB_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

private fun abiIPhotoAcquireProgressCB_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IPhotoAcquireProgressCB(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Cancelled(pfCancelled: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_3(ptr, pfCancelled))
    fun Cancelled(pfCancelled: CValuesRef<*>?): Int = memScoped { Cancelled(pfCancelled?.getPointer(this)) }
    fun StartEnumeration(pPhotoAcquireSource: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_4(ptr, pPhotoAcquireSource))
    fun StartEnumeration(pPhotoAcquireSource: CValuesRef<*>?): Int = memScoped { StartEnumeration(pPhotoAcquireSource?.getPointer(this)) }
    fun FoundItem(pPhotoAcquireItem: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_5(ptr, pPhotoAcquireItem))
    fun FoundItem(pPhotoAcquireItem: CValuesRef<*>?): Int = memScoped { FoundItem(pPhotoAcquireItem?.getPointer(this)) }
    fun EndEnumeration(hr: Int): Int = checkHresult(abiIPhotoAcquireProgressCB_6(ptr, hr))
    fun StartTransfer(pPhotoAcquireSource: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_7(ptr, pPhotoAcquireSource))
    fun StartTransfer(pPhotoAcquireSource: CValuesRef<*>?): Int = memScoped { StartTransfer(pPhotoAcquireSource?.getPointer(this)) }
    fun StartItemTransfer(nItemIndex: UInt, pPhotoAcquireItem: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_8(ptr, nItemIndex, pPhotoAcquireItem))
    fun StartItemTransfer(nItemIndex: UInt, pPhotoAcquireItem: CValuesRef<*>?): Int = memScoped { StartItemTransfer(nItemIndex, pPhotoAcquireItem?.getPointer(this)) }
    fun DirectoryCreated(pszDirectory: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_9(ptr, pszDirectory))
    fun DirectoryCreated(pszDirectory: CValuesRef<*>?): Int = memScoped { DirectoryCreated(pszDirectory?.getPointer(this)) }
    fun UpdateTransferPercent(fOverall: Int, nPercent: UInt): Int = checkHresult(abiIPhotoAcquireProgressCB_10(ptr, fOverall, nPercent))
    fun EndItemTransfer(nItemIndex: UInt, pPhotoAcquireItem: CPointer<*>?, hr: Int): Int = checkHresult(abiIPhotoAcquireProgressCB_11(ptr, nItemIndex, pPhotoAcquireItem, hr))
    fun EndItemTransfer(nItemIndex: UInt, pPhotoAcquireItem: CValuesRef<*>?, hr: Int): Int = memScoped { EndItemTransfer(nItemIndex, pPhotoAcquireItem?.getPointer(this), hr) }
    fun EndTransfer(hr: Int): Int = checkHresult(abiIPhotoAcquireProgressCB_12(ptr, hr))
    fun StartDelete(pPhotoAcquireSource: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_13(ptr, pPhotoAcquireSource))
    fun StartDelete(pPhotoAcquireSource: CValuesRef<*>?): Int = memScoped { StartDelete(pPhotoAcquireSource?.getPointer(this)) }
    fun StartItemDelete(nItemIndex: UInt, pPhotoAcquireItem: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_14(ptr, nItemIndex, pPhotoAcquireItem))
    fun StartItemDelete(nItemIndex: UInt, pPhotoAcquireItem: CValuesRef<*>?): Int = memScoped { StartItemDelete(nItemIndex, pPhotoAcquireItem?.getPointer(this)) }
    fun UpdateDeletePercent(nPercent: UInt): Int = checkHresult(abiIPhotoAcquireProgressCB_15(ptr, nPercent))
    fun EndItemDelete(nItemIndex: UInt, pPhotoAcquireItem: CPointer<*>?, hr: Int): Int = checkHresult(abiIPhotoAcquireProgressCB_16(ptr, nItemIndex, pPhotoAcquireItem, hr))
    fun EndItemDelete(nItemIndex: UInt, pPhotoAcquireItem: CValuesRef<*>?, hr: Int): Int = memScoped { EndItemDelete(nItemIndex, pPhotoAcquireItem?.getPointer(this), hr) }
    fun EndDelete(hr: Int): Int = checkHresult(abiIPhotoAcquireProgressCB_17(ptr, hr))
    fun EndSession(hr: Int): Int = checkHresult(abiIPhotoAcquireProgressCB_18(ptr, hr))
    fun GetDeleteAfterAcquire(pfDeleteAfterAcquire: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_19(ptr, pfDeleteAfterAcquire))
    fun GetDeleteAfterAcquire(pfDeleteAfterAcquire: CValuesRef<*>?): Int = memScoped { GetDeleteAfterAcquire(pfDeleteAfterAcquire?.getPointer(this)) }
    fun ErrorAdvise(hr: Int, pszErrorMessage: CPointer<*>?, nMessageType: Int, pnErrorAdviseResult: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_20(ptr, hr, pszErrorMessage, nMessageType, pnErrorAdviseResult))
    fun ErrorAdvise(hr: Int, pszErrorMessage: CValuesRef<*>?, nMessageType: Int, pnErrorAdviseResult: CValuesRef<*>?): Int = memScoped { ErrorAdvise(hr, pszErrorMessage?.getPointer(this), nMessageType, pnErrorAdviseResult?.getPointer(this)) }
    fun GetUserInput(riidType: CPointer<*>?, pUnknown: CPointer<*>?, pPropVarResult: CPointer<*>?, pPropVarDefault: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireProgressCB_21(ptr, riidType, pUnknown, pPropVarResult, pPropVarDefault))
    fun GetUserInput(riidType: CValuesRef<*>?, pUnknown: CValuesRef<*>?, pPropVarResult: CValuesRef<*>?, pPropVarDefault: CValuesRef<*>?): Int = memScoped { GetUserInput(riidType?.getPointer(this), pUnknown?.getPointer(this), pPropVarResult?.getPointer(this), pPropVarDefault?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2ce1eu, 0x935eu, 0x4248u, 0x892c130f32c45cb4uL)
    }
}

interface IPhotoAcquireProgressCBImpl {
    fun Cancelled(pfCancelled: COpaquePointer?): Int
    fun StartEnumeration(pPhotoAcquireSource: COpaquePointer?): Int
    fun FoundItem(pPhotoAcquireItem: COpaquePointer?): Int
    fun EndEnumeration(hr: Int): Int
    fun StartTransfer(pPhotoAcquireSource: COpaquePointer?): Int
    fun StartItemTransfer(nItemIndex: UInt, pPhotoAcquireItem: COpaquePointer?): Int
    fun DirectoryCreated(pszDirectory: COpaquePointer?): Int
    fun UpdateTransferPercent(fOverall: Int, nPercent: UInt): Int
    fun EndItemTransfer(nItemIndex: UInt, pPhotoAcquireItem: COpaquePointer?, hr: Int): Int
    fun EndTransfer(hr: Int): Int
    fun StartDelete(pPhotoAcquireSource: COpaquePointer?): Int
    fun StartItemDelete(nItemIndex: UInt, pPhotoAcquireItem: COpaquePointer?): Int
    fun UpdateDeletePercent(nPercent: UInt): Int
    fun EndItemDelete(nItemIndex: UInt, pPhotoAcquireItem: COpaquePointer?, hr: Int): Int
    fun EndDelete(hr: Int): Int
    fun EndSession(hr: Int): Int
    fun GetDeleteAfterAcquire(pfDeleteAfterAcquire: COpaquePointer?): Int
    fun ErrorAdvise(hr: Int, pszErrorMessage: COpaquePointer?, nMessageType: Int, pnErrorAdviseResult: COpaquePointer?): Int
    fun GetUserInput(riidType: COpaquePointer?, pUnknown: COpaquePointer?, pPropVarResult: COpaquePointer?, pPropVarDefault: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2ce1eu, 0x935eu, 0x4248u, 0x892c130f32c45cb4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2ce1eu, 0x935eu, 0x4248u, 0x892c130f32c45cb4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).Cancelled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).StartEnumeration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).FoundItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).EndEnumeration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).StartTransfer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).StartItemTransfer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).DirectoryCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).UpdateTransferPercent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).EndItemTransfer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).EndTransfer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).StartDelete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).StartItemDelete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).UpdateDeletePercent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).EndItemDelete(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).EndDelete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).EndSession(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).GetDeleteAfterAcquire(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).ErrorAdvise(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireProgressCBImpl).GetUserInput(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIPhotoAcquireSettings_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSettings_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhotoAcquireSettings_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSettings_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhotoAcquireSettings_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoAcquireSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSettings_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSettings_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSettings_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPhotoAcquireSettings(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitializeFromRegistry(pszRegistryKey: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSettings_3(ptr, pszRegistryKey))
    fun InitializeFromRegistry(pszRegistryKey: CValuesRef<*>?): Int = memScoped { InitializeFromRegistry(pszRegistryKey?.getPointer(this)) }
    fun SetFlags(dwPhotoAcquireFlags: UInt): Int = checkHresult(abiIPhotoAcquireSettings_4(ptr, dwPhotoAcquireFlags))
    fun SetOutputFilenameTemplate(pszTemplate: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSettings_5(ptr, pszTemplate))
    fun SetOutputFilenameTemplate(pszTemplate: CValuesRef<*>?): Int = memScoped { SetOutputFilenameTemplate(pszTemplate?.getPointer(this)) }
    fun SetSequencePaddingWidth(dwWidth: UInt): Int = checkHresult(abiIPhotoAcquireSettings_6(ptr, dwWidth))
    fun SetSequenceZeroPadding(fZeroPad: Int): Int = checkHresult(abiIPhotoAcquireSettings_7(ptr, fZeroPad))
    fun SetGroupTag(pszGroupTag: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSettings_8(ptr, pszGroupTag))
    fun SetGroupTag(pszGroupTag: CValuesRef<*>?): Int = memScoped { SetGroupTag(pszGroupTag?.getPointer(this)) }
    fun SetAcquisitionTime(pftAcquisitionTime: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSettings_9(ptr, pftAcquisitionTime))
    fun SetAcquisitionTime(pftAcquisitionTime: CValuesRef<*>?): Int = memScoped { SetAcquisitionTime(pftAcquisitionTime?.getPointer(this)) }
    fun GetFlags(pdwPhotoAcquireFlags: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSettings_10(ptr, pdwPhotoAcquireFlags))
    fun GetFlags(pdwPhotoAcquireFlags: CValuesRef<*>?): Int = memScoped { GetFlags(pdwPhotoAcquireFlags?.getPointer(this)) }
    fun GetOutputFilenameTemplate(pbstrTemplate: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSettings_11(ptr, pbstrTemplate))
    fun GetOutputFilenameTemplate(pbstrTemplate: CValuesRef<*>?): Int = memScoped { GetOutputFilenameTemplate(pbstrTemplate?.getPointer(this)) }
    fun GetSequencePaddingWidth(pdwWidth: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSettings_12(ptr, pdwWidth))
    fun GetSequencePaddingWidth(pdwWidth: CValuesRef<*>?): Int = memScoped { GetSequencePaddingWidth(pdwWidth?.getPointer(this)) }
    fun GetSequenceZeroPadding(pfZeroPad: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSettings_13(ptr, pfZeroPad))
    fun GetSequenceZeroPadding(pfZeroPad: CValuesRef<*>?): Int = memScoped { GetSequenceZeroPadding(pfZeroPad?.getPointer(this)) }
    fun GetGroupTag(pbstrGroupTag: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSettings_14(ptr, pbstrGroupTag))
    fun GetGroupTag(pbstrGroupTag: CValuesRef<*>?): Int = memScoped { GetGroupTag(pbstrGroupTag?.getPointer(this)) }
    fun GetAcquisitionTime(pftAcquisitionTime: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSettings_15(ptr, pftAcquisitionTime))
    fun GetAcquisitionTime(pftAcquisitionTime: CValuesRef<*>?): Int = memScoped { GetAcquisitionTime(pftAcquisitionTime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2b868u, 0xdd67u, 0x487cu, 0x9553049240767e91uL)
    }
}

interface IPhotoAcquireSettingsImpl {
    fun InitializeFromRegistry(pszRegistryKey: COpaquePointer?): Int
    fun SetFlags(dwPhotoAcquireFlags: UInt): Int
    fun SetOutputFilenameTemplate(pszTemplate: COpaquePointer?): Int
    fun SetSequencePaddingWidth(dwWidth: UInt): Int
    fun SetSequenceZeroPadding(fZeroPad: Int): Int
    fun SetGroupTag(pszGroupTag: COpaquePointer?): Int
    fun SetAcquisitionTime(pftAcquisitionTime: COpaquePointer?): Int
    fun GetFlags(pdwPhotoAcquireFlags: COpaquePointer?): Int
    fun GetOutputFilenameTemplate(pbstrTemplate: COpaquePointer?): Int
    fun GetSequencePaddingWidth(pdwWidth: COpaquePointer?): Int
    fun GetSequenceZeroPadding(pfZeroPad: COpaquePointer?): Int
    fun GetGroupTag(pbstrGroupTag: COpaquePointer?): Int
    fun GetAcquisitionTime(pftAcquisitionTime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2b868u, 0xdd67u, 0x487cu, 0x9553049240767e91uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2b868u, 0xdd67u, 0x487cu, 0x9553049240767e91uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSettingsImpl).InitializeFromRegistry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPhotoAcquireSettingsImpl).SetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSettingsImpl).SetOutputFilenameTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPhotoAcquireSettingsImpl).SetSequencePaddingWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPhotoAcquireSettingsImpl).SetSequenceZeroPadding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSettingsImpl).SetGroupTag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSettingsImpl).SetAcquisitionTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSettingsImpl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSettingsImpl).GetOutputFilenameTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSettingsImpl).GetSequencePaddingWidth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSettingsImpl).GetSequenceZeroPadding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSettingsImpl).GetGroupTag(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSettingsImpl).GetAcquisitionTime(a0) } },
            ))
        }
    }
}

private fun abiIPhotoAcquireSource_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSource_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPhotoAcquireSource_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIPhotoAcquireSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSource_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPhotoAcquireSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoAcquireSource_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPhotoAcquireSource(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFriendlyName(pbstrFriendlyName: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSource_3(ptr, pbstrFriendlyName))
    fun GetFriendlyName(pbstrFriendlyName: CValuesRef<*>?): Int = memScoped { GetFriendlyName(pbstrFriendlyName?.getPointer(this)) }
    fun GetDeviceIcons(nSize: UInt, phLargeIcon: CPointer<*>?, phSmallIcon: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSource_4(ptr, nSize, phLargeIcon, phSmallIcon))
    fun GetDeviceIcons(nSize: UInt, phLargeIcon: CValuesRef<*>?, phSmallIcon: CValuesRef<*>?): Int = memScoped { GetDeviceIcons(nSize, phLargeIcon?.getPointer(this), phSmallIcon?.getPointer(this)) }
    fun InitializeItemList(fForceEnumeration: Int, pPhotoAcquireProgressCB: CPointer<*>?, pnItemCount: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSource_5(ptr, fForceEnumeration, pPhotoAcquireProgressCB, pnItemCount))
    fun InitializeItemList(fForceEnumeration: Int, pPhotoAcquireProgressCB: CValuesRef<*>?, pnItemCount: CValuesRef<*>?): Int = memScoped { InitializeItemList(fForceEnumeration, pPhotoAcquireProgressCB?.getPointer(this), pnItemCount?.getPointer(this)) }
    fun GetItemCount(pnItemCount: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSource_6(ptr, pnItemCount))
    fun GetItemCount(pnItemCount: CValuesRef<*>?): Int = memScoped { GetItemCount(pnItemCount?.getPointer(this)) }
    fun GetItemAt(nIndex: UInt, ppPhotoAcquireItem: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSource_7(ptr, nIndex, ppPhotoAcquireItem))
    fun GetItemAt(nIndex: UInt, ppPhotoAcquireItem: CValuesRef<*>?): Int = memScoped { GetItemAt(nIndex, ppPhotoAcquireItem?.getPointer(this)) }
    fun GetPhotoAcquireSettings(ppPhotoAcquireSettings: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSource_8(ptr, ppPhotoAcquireSettings))
    fun GetPhotoAcquireSettings(ppPhotoAcquireSettings: CValuesRef<*>?): Int = memScoped { GetPhotoAcquireSettings(ppPhotoAcquireSettings?.getPointer(this)) }
    fun GetDeviceId(pbstrDeviceId: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSource_9(ptr, pbstrDeviceId))
    fun GetDeviceId(pbstrDeviceId: CValuesRef<*>?): Int = memScoped { GetDeviceId(pbstrDeviceId?.getPointer(this)) }
    fun BindToObject(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPhotoAcquireSource_10(ptr, riid, ppv))
    fun BindToObject(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { BindToObject(riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2c703u, 0x8613u, 0x4282u, 0xa53b6ec59c5883acuL)
    }
}

interface IPhotoAcquireSourceImpl {
    fun GetFriendlyName(pbstrFriendlyName: COpaquePointer?): Int
    fun GetDeviceIcons(nSize: UInt, phLargeIcon: COpaquePointer?, phSmallIcon: COpaquePointer?): Int
    fun InitializeItemList(fForceEnumeration: Int, pPhotoAcquireProgressCB: COpaquePointer?, pnItemCount: COpaquePointer?): Int
    fun GetItemCount(pnItemCount: COpaquePointer?): Int
    fun GetItemAt(nIndex: UInt, ppPhotoAcquireItem: COpaquePointer?): Int
    fun GetPhotoAcquireSettings(ppPhotoAcquireSettings: COpaquePointer?): Int
    fun GetDeviceId(pbstrDeviceId: COpaquePointer?): Int
    fun BindToObject(riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2c703u, 0x8613u, 0x4282u, 0xa53b6ec59c5883acuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf2c703u, 0x8613u, 0x4282u, 0xa53b6ec59c5883acuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSourceImpl).GetFriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSourceImpl).GetDeviceIcons(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSourceImpl).InitializeItemList(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSourceImpl).GetItemCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSourceImpl).GetItemAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSourceImpl).GetPhotoAcquireSettings(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSourceImpl).GetDeviceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPhotoAcquireSourceImpl).BindToObject(a0, a1) } },
            ))
        }
    }
}

private fun abiIPhotoProgressActionCB_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPhotoProgressActionCB(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DoAction(hWndParent: CPointer<*>?): Int = checkHresult(abiIPhotoProgressActionCB_3(ptr, hWndParent))
    fun DoAction(hWndParent: CValuesRef<*>?): Int = memScoped { DoAction(hWndParent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf242d0u, 0xb206u, 0x4e7du, 0xb4c14755bcbb9c9fuL)
    }
}

interface IPhotoProgressActionCBImpl {
    fun DoAction(hWndParent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf242d0u, 0xb206u, 0x4e7du, 0xb4c14755bcbb9c9fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf242d0u, 0xb206u, 0x4e7du, 0xb4c14755bcbb9c9fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoProgressActionCBImpl).DoAction(a0) } },
            ))
        }
    }
}

private fun abiIPhotoProgressDialog_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoProgressDialog_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoProgressDialog_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhotoProgressDialog_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoProgressDialog_7(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIPhotoProgressDialog_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPhotoProgressDialog_9(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIPhotoProgressDialog_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPhotoProgressDialog_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPhotoProgressDialog_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoProgressDialog_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIPhotoProgressDialog_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoProgressDialog_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoProgressDialog_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoProgressDialog_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoProgressDialog_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoProgressDialog_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoProgressDialog_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IPhotoProgressDialog(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(hwndParent: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_3(ptr, hwndParent))
    fun Create(hwndParent: CValuesRef<*>?): Int = memScoped { Create(hwndParent?.getPointer(this)) }
    fun GetWindow(phwndProgressDialog: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_4(ptr, phwndProgressDialog))
    fun GetWindow(phwndProgressDialog: CValuesRef<*>?): Int = memScoped { GetWindow(phwndProgressDialog?.getPointer(this)) }
    fun Destroy(): Int = checkHresult(abiIPhotoProgressDialog_5(ptr))
    fun SetTitle(pszTitle: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_6(ptr, pszTitle))
    fun SetTitle(pszTitle: CValuesRef<*>?): Int = memScoped { SetTitle(pszTitle?.getPointer(this)) }
    fun ShowCheckbox(nCheckboxId: Int, fShow: Int): Int = checkHresult(abiIPhotoProgressDialog_7(ptr, nCheckboxId, fShow))
    fun SetCheckboxText(nCheckboxId: Int, pszCheckboxText: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_8(ptr, nCheckboxId, pszCheckboxText))
    fun SetCheckboxText(nCheckboxId: Int, pszCheckboxText: CValuesRef<*>?): Int = memScoped { SetCheckboxText(nCheckboxId, pszCheckboxText?.getPointer(this)) }
    fun SetCheckboxCheck(nCheckboxId: Int, fChecked: Int): Int = checkHresult(abiIPhotoProgressDialog_9(ptr, nCheckboxId, fChecked))
    fun SetCheckboxTooltip(nCheckboxId: Int, pszCheckboxTooltipText: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_10(ptr, nCheckboxId, pszCheckboxTooltipText))
    fun SetCheckboxTooltip(nCheckboxId: Int, pszCheckboxTooltipText: CValuesRef<*>?): Int = memScoped { SetCheckboxTooltip(nCheckboxId, pszCheckboxTooltipText?.getPointer(this)) }
    fun IsCheckboxChecked(nCheckboxId: Int, pfChecked: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_11(ptr, nCheckboxId, pfChecked))
    fun IsCheckboxChecked(nCheckboxId: Int, pfChecked: CValuesRef<*>?): Int = memScoped { IsCheckboxChecked(nCheckboxId, pfChecked?.getPointer(this)) }
    fun SetCaption(pszTitle: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_12(ptr, pszTitle))
    fun SetCaption(pszTitle: CValuesRef<*>?): Int = memScoped { SetCaption(pszTitle?.getPointer(this)) }
    fun SetImage(nImageType: Int, hIcon: CPointer<*>?, hBitmap: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_13(ptr, nImageType, hIcon, hBitmap))
    fun SetImage(nImageType: Int, hIcon: CValuesRef<*>?, hBitmap: CValuesRef<*>?): Int = memScoped { SetImage(nImageType, hIcon?.getPointer(this), hBitmap?.getPointer(this)) }
    fun SetPercentComplete(nPercent: Int): Int = checkHresult(abiIPhotoProgressDialog_14(ptr, nPercent))
    fun SetProgressText(pszProgressText: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_15(ptr, pszProgressText))
    fun SetProgressText(pszProgressText: CValuesRef<*>?): Int = memScoped { SetProgressText(pszProgressText?.getPointer(this)) }
    fun SetActionLinkCallback(pPhotoProgressActionCB: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_16(ptr, pPhotoProgressActionCB))
    fun SetActionLinkCallback(pPhotoProgressActionCB: CValuesRef<*>?): Int = memScoped { SetActionLinkCallback(pPhotoProgressActionCB?.getPointer(this)) }
    fun SetActionLinkText(pszCaption: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_17(ptr, pszCaption))
    fun SetActionLinkText(pszCaption: CValuesRef<*>?): Int = memScoped { SetActionLinkText(pszCaption?.getPointer(this)) }
    fun ShowActionLink(fShow: Int): Int = checkHresult(abiIPhotoProgressDialog_18(ptr, fShow))
    fun IsCancelled(pfCancelled: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_19(ptr, pfCancelled))
    fun IsCancelled(pfCancelled: CValuesRef<*>?): Int = memScoped { IsCancelled(pfCancelled?.getPointer(this)) }
    fun GetUserInput(riidType: CPointer<*>?, pUnknown: CPointer<*>?, pPropVarResult: CPointer<*>?, pPropVarDefault: CPointer<*>?): Int = checkHresult(abiIPhotoProgressDialog_20(ptr, riidType, pUnknown, pPropVarResult, pPropVarDefault))
    fun GetUserInput(riidType: CValuesRef<*>?, pUnknown: CValuesRef<*>?, pPropVarResult: CValuesRef<*>?, pPropVarDefault: CValuesRef<*>?): Int = memScoped { GetUserInput(riidType?.getPointer(this), pUnknown?.getPointer(this), pPropVarResult?.getPointer(this), pPropVarDefault?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf246f9u, 0x750u, 0x4f08u, 0x93812cd8e906a4aeuL)
    }
}

interface IPhotoProgressDialogImpl {
    fun Create(hwndParent: COpaquePointer?): Int
    fun GetWindow(phwndProgressDialog: COpaquePointer?): Int
    fun Destroy(): Int
    fun SetTitle(pszTitle: COpaquePointer?): Int
    fun ShowCheckbox(nCheckboxId: Int, fShow: Int): Int
    fun SetCheckboxText(nCheckboxId: Int, pszCheckboxText: COpaquePointer?): Int
    fun SetCheckboxCheck(nCheckboxId: Int, fChecked: Int): Int
    fun SetCheckboxTooltip(nCheckboxId: Int, pszCheckboxTooltipText: COpaquePointer?): Int
    fun IsCheckboxChecked(nCheckboxId: Int, pfChecked: COpaquePointer?): Int
    fun SetCaption(pszTitle: COpaquePointer?): Int
    fun SetImage(nImageType: Int, hIcon: COpaquePointer?, hBitmap: COpaquePointer?): Int
    fun SetPercentComplete(nPercent: Int): Int
    fun SetProgressText(pszProgressText: COpaquePointer?): Int
    fun SetActionLinkCallback(pPhotoProgressActionCB: COpaquePointer?): Int
    fun SetActionLinkText(pszCaption: COpaquePointer?): Int
    fun ShowActionLink(fShow: Int): Int
    fun IsCancelled(pfCancelled: COpaquePointer?): Int
    fun GetUserInput(riidType: COpaquePointer?, pUnknown: COpaquePointer?, pPropVarResult: COpaquePointer?, pPropVarDefault: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf246f9u, 0x750u, 0x4f08u, 0x93812cd8e906a4aeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf246f9u, 0x750u, 0x4f08u, 0x93812cd8e906a4aeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).Create(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).Destroy() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).SetTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IPhotoProgressDialogImpl).ShowCheckbox(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).SetCheckboxText(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IPhotoProgressDialogImpl).SetCheckboxCheck(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).SetCheckboxTooltip(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).IsCheckboxChecked(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).SetCaption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).SetImage(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPhotoProgressDialogImpl).SetPercentComplete(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).SetProgressText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).SetActionLinkCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).SetActionLinkText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPhotoProgressDialogImpl).ShowActionLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).IsCancelled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPhotoProgressDialogImpl).GetUserInput(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIUserInputString_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInputString_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInputString_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInputString_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInputString_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInputString_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInputString_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInputString_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInputString_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUserInputString_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IUserInputString(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSubmitButtonText(pbstrSubmitButtonText: CPointer<*>?): Int = checkHresult(abiIUserInputString_3(ptr, pbstrSubmitButtonText))
    fun GetSubmitButtonText(pbstrSubmitButtonText: CValuesRef<*>?): Int = memScoped { GetSubmitButtonText(pbstrSubmitButtonText?.getPointer(this)) }
    fun GetPrompt(pbstrPromptTitle: CPointer<*>?): Int = checkHresult(abiIUserInputString_4(ptr, pbstrPromptTitle))
    fun GetPrompt(pbstrPromptTitle: CValuesRef<*>?): Int = memScoped { GetPrompt(pbstrPromptTitle?.getPointer(this)) }
    fun GetStringId(pbstrStringId: CPointer<*>?): Int = checkHresult(abiIUserInputString_5(ptr, pbstrStringId))
    fun GetStringId(pbstrStringId: CValuesRef<*>?): Int = memScoped { GetStringId(pbstrStringId?.getPointer(this)) }
    fun GetStringType(pnStringType: CPointer<*>?): Int = checkHresult(abiIUserInputString_6(ptr, pnStringType))
    fun GetStringType(pnStringType: CValuesRef<*>?): Int = memScoped { GetStringType(pnStringType?.getPointer(this)) }
    fun GetTooltipText(pbstrTooltipText: CPointer<*>?): Int = checkHresult(abiIUserInputString_7(ptr, pbstrTooltipText))
    fun GetTooltipText(pbstrTooltipText: CValuesRef<*>?): Int = memScoped { GetTooltipText(pbstrTooltipText?.getPointer(this)) }
    fun GetMaxLength(pcchMaxLength: CPointer<*>?): Int = checkHresult(abiIUserInputString_8(ptr, pcchMaxLength))
    fun GetMaxLength(pcchMaxLength: CValuesRef<*>?): Int = memScoped { GetMaxLength(pcchMaxLength?.getPointer(this)) }
    fun GetDefault(pbstrDefault: CPointer<*>?): Int = checkHresult(abiIUserInputString_9(ptr, pbstrDefault))
    fun GetDefault(pbstrDefault: CValuesRef<*>?): Int = memScoped { GetDefault(pbstrDefault?.getPointer(this)) }
    fun GetMruCount(pnMruCount: CPointer<*>?): Int = checkHresult(abiIUserInputString_10(ptr, pnMruCount))
    fun GetMruCount(pnMruCount: CValuesRef<*>?): Int = memScoped { GetMruCount(pnMruCount?.getPointer(this)) }
    fun GetMruEntryAt(nIndex: UInt, pbstrMruEntry: CPointer<*>?): Int = checkHresult(abiIUserInputString_11(ptr, nIndex, pbstrMruEntry))
    fun GetMruEntryAt(nIndex: UInt, pbstrMruEntry: CValuesRef<*>?): Int = memScoped { GetMruEntryAt(nIndex, pbstrMruEntry?.getPointer(this)) }
    fun GetImage(nSize: UInt, phBitmap: CPointer<*>?, phIcon: CPointer<*>?): Int = checkHresult(abiIUserInputString_12(ptr, nSize, phBitmap, phIcon))
    fun GetImage(nSize: UInt, phBitmap: CValuesRef<*>?, phIcon: CValuesRef<*>?): Int = memScoped { GetImage(nSize, phBitmap?.getPointer(this), phIcon?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf243a1u, 0x205bu, 0x45bau, 0xae26abbc53aa7a6fuL)
    }
}

interface IUserInputStringImpl {
    fun GetSubmitButtonText(pbstrSubmitButtonText: COpaquePointer?): Int
    fun GetPrompt(pbstrPromptTitle: COpaquePointer?): Int
    fun GetStringId(pbstrStringId: COpaquePointer?): Int
    fun GetStringType(pnStringType: COpaquePointer?): Int
    fun GetTooltipText(pbstrTooltipText: COpaquePointer?): Int
    fun GetMaxLength(pcchMaxLength: COpaquePointer?): Int
    fun GetDefault(pbstrDefault: COpaquePointer?): Int
    fun GetMruCount(pnMruCount: COpaquePointer?): Int
    fun GetMruEntryAt(nIndex: UInt, pbstrMruEntry: COpaquePointer?): Int
    fun GetImage(nSize: UInt, phBitmap: COpaquePointer?, phIcon: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf243a1u, 0x205bu, 0x45bau, 0xae26abbc53aa7a6fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf243a1u, 0x205bu, 0x45bau, 0xae26abbc53aa7a6fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserInputStringImpl).GetSubmitButtonText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserInputStringImpl).GetPrompt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserInputStringImpl).GetStringId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserInputStringImpl).GetStringType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserInputStringImpl).GetTooltipText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserInputStringImpl).GetMaxLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserInputStringImpl).GetDefault(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IUserInputStringImpl).GetMruCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IUserInputStringImpl).GetMruEntryAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IUserInputStringImpl).GetImage(a0, a1, a2) } },
            ))
        }
    }
}

typealias PROGRESS_DIALOG_CHECKBOX_ID = Int

const val PROGRESS_DIALOG_CHECKBOX_ID_DEFAULT: Int = 0

typealias PROGRESS_DIALOG_IMAGE_TYPE = Int

const val PROGRESS_DIALOG_ICON_SMALL: Int = 0

const val PROGRESS_DIALOG_ICON_LARGE: Int = 1

const val PROGRESS_DIALOG_ICON_THUMBNAIL: Int = 2

const val PROGRESS_DIALOG_BITMAP_THUMBNAIL: Int = 3

val PhotoAcquire: CValue<GUID> get() = guidOf(0xf26e02u, 0xe9f2u, 0x4a9fu, 0x9fdd5a962fb26a98uL)

val PhotoAcquireAutoPlayDropTarget: CValue<GUID> get() = guidOf(0xf20eb5u, 0x8fd6u, 0x4d9du, 0xb75e36801766c8f1uL)

val PhotoAcquireAutoPlayHWEventHandler: CValue<GUID> get() = guidOf(0xf2b433u, 0x44e4u, 0x4d88u, 0xb2b02698a0a91dbauL)

val PhotoAcquireDeviceSelectionDialog: CValue<GUID> get() = guidOf(0xf29a34u, 0xb8a1u, 0x482cu, 0xbcf83ac7b0fe8f62uL)

val PhotoAcquireOptionsDialog: CValue<GUID> get() = guidOf(0xf210a1u, 0x62f0u, 0x438bu, 0x9f7e9618d72a1831uL)

val PhotoProgressDialog: CValue<GUID> get() = guidOf(0xf24ca0u, 0x748fu, 0x4e8au, 0x894f0e0357c6799fuL)

typealias USER_INPUT_STRING_TYPE = Int

const val USER_INPUT_DEFAULT: Int = 0

const val USER_INPUT_PATH_ELEMENT: Int = 1

