@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.alljoyn

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIWindowsDevicesAllJoynBusAttachmentFactoryInterop_6(self: COpaquePointer?, a0: ULong, a1: UByte, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3))

open class IWindowsDevicesAllJoynBusAttachmentFactoryInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CreateFromWin32Handle(win32handle: ULong, enableAboutData: UByte, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIWindowsDevicesAllJoynBusAttachmentFactoryInterop_6(ptr, win32handle, enableAboutData, riid, ppv))
    fun CreateFromWin32Handle(win32handle: ULong, enableAboutData: UByte, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateFromWin32Handle(win32handle, enableAboutData, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b8f7505u, 0xb239u, 0x4e7bu, 0x88aff6682575d861uL)
    }
}

interface IWindowsDevicesAllJoynBusAttachmentFactoryInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CreateFromWin32Handle(win32handle: ULong, enableAboutData: UByte, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b8f7505u, 0xb239u, 0x4e7bu, 0x88aff6682575d861uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4b8f7505u, 0xb239u, 0x4e7bu, 0x88aff6682575d861uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusAttachmentFactoryInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusAttachmentFactoryInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusAttachmentFactoryInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UByte, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusAttachmentFactoryInteropImpl).CreateFromWin32Handle(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWindowsDevicesAllJoynBusAttachmentInterop_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsDevicesAllJoynBusAttachmentInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun get_Win32Handle(value0: CPointer<*>?): Int = checkHresult(abiIWindowsDevicesAllJoynBusAttachmentInterop_6(ptr, value0))
    fun get_Win32Handle(value0: CValuesRef<*>?): Int = memScoped { get_Win32Handle(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd89c65bu, 0xb50eu, 0x4a19u, 0x9d0cb42b783281cduL)
    }
}

interface IWindowsDevicesAllJoynBusAttachmentInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun get_Win32Handle(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd89c65bu, 0xb50eu, 0x4a19u, 0x9d0cb42b783281cduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd89c65bu, 0xb50eu, 0x4a19u, 0x9d0cb42b783281cduL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusAttachmentInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusAttachmentInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusAttachmentInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusAttachmentInteropImpl).get_Win32Handle(a0) } },
            ))
        }
    }
}

private fun abiIWindowsDevicesAllJoynBusObjectFactoryInterop_6(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1), address(a2))

open class IWindowsDevicesAllJoynBusObjectFactoryInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CreateFromWin32Handle(win32handle: ULong, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIWindowsDevicesAllJoynBusObjectFactoryInterop_6(ptr, win32handle, riid, ppv))
    fun CreateFromWin32Handle(win32handle: ULong, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateFromWin32Handle(win32handle, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6174e506u, 0x8b95u, 0x4e36u, 0x95c0b88fed34938cuL)
    }
}

interface IWindowsDevicesAllJoynBusObjectFactoryInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CreateFromWin32Handle(win32handle: ULong, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6174e506u, 0x8b95u, 0x4e36u, 0x95c0b88fed34938cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6174e506u, 0x8b95u, 0x4e36u, 0x95c0b88fed34938cuL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusObjectFactoryInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusObjectFactoryInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusObjectFactoryInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusObjectFactoryInteropImpl).CreateFromWin32Handle(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWindowsDevicesAllJoynBusObjectInterop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIWindowsDevicesAllJoynBusObjectInterop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIWindowsDevicesAllJoynBusObjectInterop_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWindowsDevicesAllJoynBusObjectInterop(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun AddPropertyGetHandler(context: CPointer<*>?, interfaceName: CPointer<*>?, callback: Long): Int = checkHresult(abiIWindowsDevicesAllJoynBusObjectInterop_6(ptr, context, interfaceName, callback))
    fun AddPropertyGetHandler(context: CValuesRef<*>?, interfaceName: CValuesRef<*>?, callback: Long): Int = memScoped { AddPropertyGetHandler(context?.getPointer(this), interfaceName?.getPointer(this), callback) }
    fun AddPropertySetHandler(context: CPointer<*>?, interfaceName: CPointer<*>?, callback: Long): Int = checkHresult(abiIWindowsDevicesAllJoynBusObjectInterop_7(ptr, context, interfaceName, callback))
    fun AddPropertySetHandler(context: CValuesRef<*>?, interfaceName: CValuesRef<*>?, callback: Long): Int = memScoped { AddPropertySetHandler(context?.getPointer(this), interfaceName?.getPointer(this), callback) }
    fun get_Win32Handle(value0: CPointer<*>?): Int = checkHresult(abiIWindowsDevicesAllJoynBusObjectInterop_8(ptr, value0))
    fun get_Win32Handle(value0: CValuesRef<*>?): Int = memScoped { get_Win32Handle(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd78aa3d5u, 0x5054u, 0x428fu, 0x99f2ec3a5de3c3bcuL)
    }
}

interface IWindowsDevicesAllJoynBusObjectInteropImpl : windows.win32.system.winrt.IInspectableImpl {
    fun AddPropertyGetHandler(context: COpaquePointer?, interfaceName: COpaquePointer?, callback: Long): Int
    fun AddPropertySetHandler(context: COpaquePointer?, interfaceName: COpaquePointer?, callback: Long): Int
    fun get_Win32Handle(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd78aa3d5u, 0x5054u, 0x428fu, 0x99f2ec3a5de3c3bcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd78aa3d5u, 0x5054u, 0x428fu, 0x99f2ec3a5de3c3bcuL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusObjectInteropImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusObjectInteropImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusObjectInteropImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IWindowsDevicesAllJoynBusObjectInteropImpl).AddPropertyGetHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Long -> implemented(self) { (it as IWindowsDevicesAllJoynBusObjectInteropImpl).AddPropertySetHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWindowsDevicesAllJoynBusObjectInteropImpl).get_Win32Handle(a0) } },
            ))
        }
    }
}

