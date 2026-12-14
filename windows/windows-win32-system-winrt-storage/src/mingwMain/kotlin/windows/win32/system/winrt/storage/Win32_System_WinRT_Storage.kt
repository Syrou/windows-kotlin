@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.storage

import kotlinx.cinterop.*
import windows.runtime.*

typealias HANDLE_ACCESS_OPTIONS = Int

const val HAO_NONE: Int = 0

const val HAO_READ_ATTRIBUTES: Int = 128

const val HAO_READ: Int = 1179785

const val HAO_WRITE: Int = 1179926

const val HAO_DELETE: Int = 65536

typealias HANDLE_CREATION_OPTIONS = Int

const val HCO_CREATE_NEW: Int = 1

const val HCO_CREATE_ALWAYS: Int = 2

const val HCO_OPEN_EXISTING: Int = 3

const val HCO_OPEN_ALWAYS: Int = 4

const val HCO_TRUNCATE_EXISTING: Int = 5

typealias HANDLE_OPTIONS = UInt

const val HO_NONE: UInt = 0x0u

const val HO_OPEN_REQUIRING_OPLOCK: UInt = 0x40000u

const val HO_DELETE_ON_CLOSE: UInt = 0x4000000u

const val HO_SEQUENTIAL_SCAN: UInt = 0x8000000u

const val HO_RANDOM_ACCESS: UInt = 0x10000000u

const val HO_NO_BUFFERING: UInt = 0x20000000u

const val HO_OVERLAPPED: UInt = 0x40000000u

const val HO_WRITE_THROUGH: UInt = 0x80000000u

typealias HANDLE_SHARING_OPTIONS = Int

const val HSO_SHARE_NONE: Int = 0

const val HSO_SHARE_READ: Int = 1

const val HSO_SHARE_WRITE: Int = 2

const val HSO_SHARE_DELETE: Int = 4

private fun abiIOplockBreakingHandler_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IOplockBreakingHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OplockBreaking(): Int = checkHresult(abiIOplockBreakingHandler_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x826abe3du, 0x3acdu, 0x47d3u, 0x84f288aaedcf6304uL)
    }
}

interface IOplockBreakingHandlerImpl {
    fun OplockBreaking(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x826abe3du, 0x3acdu, 0x47d3u, 0x84f288aaedcf6304uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x826abe3du, 0x3acdu, 0x47d3u, 0x84f288aaedcf6304uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IOplockBreakingHandlerImpl).OplockBreaking() } },
            ))
        }
    }
}

private fun abiIRandomAccessStreamFileAccessMode_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRandomAccessStreamFileAccessMode(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMode(fileAccessMode: CPointer<*>?): Int = checkHresult(abiIRandomAccessStreamFileAccessMode_3(ptr, fileAccessMode))
    fun GetMode(fileAccessMode: CValuesRef<*>?): Int = memScoped { GetMode(fileAccessMode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x332e5848u, 0x2e15u, 0x458eu, 0x85c4c911c0c3d6f4uL)
    }
}

interface IRandomAccessStreamFileAccessModeImpl {
    fun GetMode(fileAccessMode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x332e5848u, 0x2e15u, 0x458eu, 0x85c4c911c0c3d6f4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x332e5848u, 0x2e15u, 0x458eu, 0x85c4c911c0c3d6f4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRandomAccessStreamFileAccessModeImpl).GetMode(a0) } },
            ))
        }
    }
}

private fun abiIStorageFolderHandleAccess_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4.toInt(), address(a5), address(a6))

open class IStorageFolderHandleAccess(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(fileName: CPointer<*>?, creationOptions: Int, accessOptions: Int, sharingOptions: Int, options: UInt, oplockBreakingHandler: CPointer<*>?, interopHandle: CPointer<*>?): Int = checkHresult(abiIStorageFolderHandleAccess_3(ptr, fileName, creationOptions, accessOptions, sharingOptions, options, oplockBreakingHandler, interopHandle))
    fun Create(fileName: CValuesRef<*>?, creationOptions: Int, accessOptions: Int, sharingOptions: Int, options: UInt, oplockBreakingHandler: CValuesRef<*>?, interopHandle: CValuesRef<*>?): Int = memScoped { Create(fileName?.getPointer(this), creationOptions, accessOptions, sharingOptions, options, oplockBreakingHandler?.getPointer(this), interopHandle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf19938fu, 0x5462u, 0x48a0u, 0xbe65d2a3271a08d6uL)
    }
}

interface IStorageFolderHandleAccessImpl {
    fun Create(fileName: COpaquePointer?, creationOptions: Int, accessOptions: Int, sharingOptions: Int, options: UInt, oplockBreakingHandler: COpaquePointer?, interopHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf19938fu, 0x5462u, 0x48a0u, 0xbe65d2a3271a08d6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdf19938fu, 0x5462u, 0x48a0u, 0xbe65d2a3271a08d6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IStorageFolderHandleAccessImpl).Create(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIStorageItemHandleAccess_3(self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3), address(a4))

open class IStorageItemHandleAccess(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Create(accessOptions: Int, sharingOptions: Int, options: UInt, oplockBreakingHandler: CPointer<*>?, interopHandle: CPointer<*>?): Int = checkHresult(abiIStorageItemHandleAccess_3(ptr, accessOptions, sharingOptions, options, oplockBreakingHandler, interopHandle))
    fun Create(accessOptions: Int, sharingOptions: Int, options: UInt, oplockBreakingHandler: CValuesRef<*>?, interopHandle: CValuesRef<*>?): Int = memScoped { Create(accessOptions, sharingOptions, options, oplockBreakingHandler?.getPointer(this), interopHandle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ca296b2u, 0x2c25u, 0x4d22u, 0xb785b885c8201e6auL)
    }
}

interface IStorageItemHandleAccessImpl {
    fun Create(accessOptions: Int, sharingOptions: Int, options: UInt, oplockBreakingHandler: COpaquePointer?, interopHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ca296b2u, 0x2c25u, 0x4d22u, 0xb785b885c8201e6auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5ca296b2u, 0x2c25u, 0x4d22u, 0xb785b885c8201e6auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IStorageItemHandleAccessImpl).Create(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIUnbufferedFileHandleOplockCallback_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUnbufferedFileHandleOplockCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnBrokenCallback(): Int = checkHresult(abiIUnbufferedFileHandleOplockCallback_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1019a0eu, 0x6243u, 0x4329u, 0x84972e75894d7710uL)
    }
}

interface IUnbufferedFileHandleOplockCallbackImpl {
    fun OnBrokenCallback(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1019a0eu, 0x6243u, 0x4329u, 0x84972e75894d7710uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd1019a0eu, 0x6243u, 0x4329u, 0x84972e75894d7710uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUnbufferedFileHandleOplockCallbackImpl).OnBrokenCallback() } },
            ))
        }
    }
}

private fun abiIUnbufferedFileHandleProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUnbufferedFileHandleProvider_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IUnbufferedFileHandleProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OpenUnbufferedFileHandle(oplockBreakCallback: CPointer<*>?, fileHandle: CPointer<*>?): Int = checkHresult(abiIUnbufferedFileHandleProvider_3(ptr, oplockBreakCallback, fileHandle))
    fun OpenUnbufferedFileHandle(oplockBreakCallback: CValuesRef<*>?, fileHandle: CValuesRef<*>?): Int = memScoped { OpenUnbufferedFileHandle(oplockBreakCallback?.getPointer(this), fileHandle?.getPointer(this)) }
    fun CloseUnbufferedFileHandle(): Int = checkHresult(abiIUnbufferedFileHandleProvider_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa65c9109u, 0x42abu, 0x4b94u, 0xa7b1dd2e4e68515euL)
    }
}

interface IUnbufferedFileHandleProviderImpl {
    fun OpenUnbufferedFileHandle(oplockBreakCallback: COpaquePointer?, fileHandle: COpaquePointer?): Int
    fun CloseUnbufferedFileHandle(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa65c9109u, 0x42abu, 0x4b94u, 0xa7b1dd2e4e68515euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa65c9109u, 0x42abu, 0x4b94u, 0xa7b1dd2e4e68515euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IUnbufferedFileHandleProviderImpl).OpenUnbufferedFileHandle(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IUnbufferedFileHandleProviderImpl).CloseUnbufferedFileHandle() } },
            ))
        }
    }
}

