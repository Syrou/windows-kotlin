@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.graphics.imaging

import kotlinx.cinterop.*
import windows.runtime.*

val CLSID_SoftwareBitmapNativeFactory: CValue<GUID> get() = guidOf(0x84e65691u, 0x8602u, 0x4a84u, 0xbe46708be9cd4b74uL)

private fun abiISoftwareBitmapNative_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISoftwareBitmapNative(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun GetData(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiISoftwareBitmapNative_6(ptr, riid, ppv))
    fun GetData(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetData(riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94bc8415u, 0x4eau, 0x4b2eu, 0xaf134de95aa898ebuL)
    }
}

interface ISoftwareBitmapNativeImpl : windows.win32.system.winrt.IInspectableImpl {
    fun GetData(riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94bc8415u, 0x4eau, 0x4b2eu, 0xaf134de95aa898ebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94bc8415u, 0x4eau, 0x4b2eu, 0xaf134de95aa898ebuL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISoftwareBitmapNativeImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISoftwareBitmapNativeImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISoftwareBitmapNativeImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISoftwareBitmapNativeImpl).GetData(a0, a1) } },
            ))
        }
    }
}

private fun abiISoftwareBitmapNativeFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISoftwareBitmapNativeFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4, address(a5), address(a6), address(a7))

open class ISoftwareBitmapNativeFactory(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CreateFromWICBitmap(data: CPointer<*>?, forceReadOnly: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiISoftwareBitmapNativeFactory_6(ptr, data, forceReadOnly, riid, ppv))
    fun CreateFromWICBitmap(data: CValuesRef<*>?, forceReadOnly: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateFromWICBitmap(data?.getPointer(this), forceReadOnly, riid?.getPointer(this), ppv?.getPointer(this)) }
    fun CreateFromMF2DBuffer2(data: CPointer<*>?, subtype: CPointer<*>?, width: UInt, height: UInt, forceReadOnly: Int, minDisplayAperture: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiISoftwareBitmapNativeFactory_7(ptr, data, subtype, width, height, forceReadOnly, minDisplayAperture, riid, ppv))
    fun CreateFromMF2DBuffer2(data: CValuesRef<*>?, subtype: CValuesRef<*>?, width: UInt, height: UInt, forceReadOnly: Int, minDisplayAperture: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateFromMF2DBuffer2(data?.getPointer(this), subtype?.getPointer(this), width, height, forceReadOnly, minDisplayAperture?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3c181ecu, 0x2914u, 0x4791u, 0xaf0202d224a10b43uL)
    }
}

interface ISoftwareBitmapNativeFactoryImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CreateFromWICBitmap(data: COpaquePointer?, forceReadOnly: Int, riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun CreateFromMF2DBuffer2(data: COpaquePointer?, subtype: COpaquePointer?, width: UInt, height: UInt, forceReadOnly: Int, minDisplayAperture: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3c181ecu, 0x2914u, 0x4791u, 0xaf0202d224a10b43uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc3c181ecu, 0x2914u, 0x4791u, 0xaf0202d224a10b43uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISoftwareBitmapNativeFactoryImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISoftwareBitmapNativeFactoryImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISoftwareBitmapNativeFactoryImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISoftwareBitmapNativeFactoryImpl).CreateFromWICBitmap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISoftwareBitmapNativeFactoryImpl).CreateFromMF2DBuffer2(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

