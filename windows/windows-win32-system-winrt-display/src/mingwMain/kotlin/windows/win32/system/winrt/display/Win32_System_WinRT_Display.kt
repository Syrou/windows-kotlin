@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.display

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDisplayDeviceInterop_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIDisplayDeviceInterop_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<GUID>, a2: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<GUID>()), address(a2)) }

open class IDisplayDeviceInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateSharedHandle(pObject: CPointer<*>?, pSecurityAttributes: CPointer<*>?, Access: UInt, Name: CPointer<*>?, pHandle: CPointer<*>?): Int = checkHresult(abiIDisplayDeviceInterop_3(ptr, pObject, pSecurityAttributes, Access, Name, pHandle))
    fun CreateSharedHandle(pObject: CValuesRef<*>?, pSecurityAttributes: CValuesRef<*>?, Access: UInt, Name: CValuesRef<*>?, pHandle: CValuesRef<*>?): Int = memScoped { CreateSharedHandle(pObject?.getPointer(this), pSecurityAttributes?.getPointer(this), Access, Name?.getPointer(this), pHandle?.getPointer(this)) }
    fun OpenSharedHandle(NTHandle: CPointer<*>?, riid: CValue<GUID>, ppvObj: CPointer<*>?): Int = checkHresult(abiIDisplayDeviceInterop_4(ptr, NTHandle, riid, ppvObj))
    fun OpenSharedHandle(NTHandle: CValuesRef<*>?, riid: CValue<GUID>, ppvObj: CValuesRef<*>?): Int = memScoped { OpenSharedHandle(NTHandle?.getPointer(this), riid, ppvObj?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64338358u, 0x366au, 0x471bu, 0xbd56dd8ef48e439buL)
    }
}

interface IDisplayDeviceInteropImpl {
    fun CreateSharedHandle(pObject: COpaquePointer?, pSecurityAttributes: COpaquePointer?, Access: UInt, Name: COpaquePointer?, pHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64338358u, 0x366au, 0x471bu, 0xbd56dd8ef48e439buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x64338358u, 0x366au, 0x471bu, 0xbd56dd8ef48e439buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDisplayDeviceInteropImpl).CreateSharedHandle(a0, a1, a2, a3, a4) } },
                null,
            ))
        }
    }
}

private fun abiIDisplayPathInterop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayPathInterop_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDisplayPathInterop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateSourcePresentationHandle(pValue: CPointer<*>?): Int = checkHresult(abiIDisplayPathInterop_3(ptr, pValue))
    fun CreateSourcePresentationHandle(pValue: CValuesRef<*>?): Int = memScoped { CreateSourcePresentationHandle(pValue?.getPointer(this)) }
    fun GetSourceId(pSourceId: CPointer<*>?): Int = checkHresult(abiIDisplayPathInterop_4(ptr, pSourceId))
    fun GetSourceId(pSourceId: CValuesRef<*>?): Int = memScoped { GetSourceId(pSourceId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6ba4205u, 0xe59eu, 0x4e71u, 0xb25b4e436d21ee3duL)
    }
}

interface IDisplayPathInteropImpl {
    fun CreateSourcePresentationHandle(pValue: COpaquePointer?): Int
    fun GetSourceId(pSourceId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6ba4205u, 0xe59eu, 0x4e71u, 0xb25b4e436d21ee3duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6ba4205u, 0xe59eu, 0x4e71u, 0xb25b4e436d21ee3duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDisplayPathInteropImpl).CreateSourcePresentationHandle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDisplayPathInteropImpl).GetSourceId(a0) } },
            ))
        }
    }
}

