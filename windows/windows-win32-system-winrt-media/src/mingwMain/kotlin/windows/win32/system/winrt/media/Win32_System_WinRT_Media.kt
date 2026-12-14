@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.media

import kotlinx.cinterop.*
import windows.runtime.*

val CLSID_AudioFrameNativeFactory: CValue<GUID> get() = guidOf(0x16a0a3b9u, 0x9f65u, 0x4102u, 0x93672cda3a4f372auL)

val CLSID_VideoFrameNativeFactory: CValue<GUID> get() = guidOf(0xd194386au, 0x4e3u, 0x4814u, 0x8100b2b0ae6d78c7uL)

private fun abiIAudioFrameNative_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IAudioFrameNative(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun GetData(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIAudioFrameNative_6(ptr, riid, ppv))
    fun GetData(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetData(riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20be1e2eu, 0x930fu, 0x4746u, 0x93353c332f255093uL)
    }
}

interface IAudioFrameNativeImpl : windows.win32.system.winrt.IInspectableImpl {
    fun GetData(riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20be1e2eu, 0x930fu, 0x4746u, 0x93353c332f255093uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20be1e2eu, 0x930fu, 0x4746u, 0x93353c332f255093uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioFrameNativeImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioFrameNativeImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioFrameNativeImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioFrameNativeImpl).GetData(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioFrameNativeFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

open class IAudioFrameNativeFactory(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CreateFromMFSample(data: CPointer<*>?, forceReadOnly: Int, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIAudioFrameNativeFactory_6(ptr, data, forceReadOnly, riid, ppv))
    fun CreateFromMFSample(data: CValuesRef<*>?, forceReadOnly: Int, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateFromMFSample(data?.getPointer(this), forceReadOnly, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bd67cf8u, 0xbf7du, 0x43e6u, 0xaf8db170ee0c0110uL)
    }
}

interface IAudioFrameNativeFactoryImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CreateFromMFSample(data: COpaquePointer?, forceReadOnly: Int, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bd67cf8u, 0xbf7du, 0x43e6u, 0xaf8db170ee0c0110uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7bd67cf8u, 0xbf7du, 0x43e6u, 0xaf8db170ee0c0110uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioFrameNativeFactoryImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioFrameNativeFactoryImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioFrameNativeFactoryImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAudioFrameNativeFactoryImpl).CreateFromMFSample(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIVideoFrameNative_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVideoFrameNative_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVideoFrameNative(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun GetData(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIVideoFrameNative_6(ptr, riid, ppv))
    fun GetData(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetData(riid?.getPointer(this), ppv?.getPointer(this)) }
    fun GetDevice(riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIVideoFrameNative_7(ptr, riid, ppv))
    fun GetDevice(riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { GetDevice(riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26ba702bu, 0x314au, 0x4620u, 0xaaf67a51aa58fa18uL)
    }
}

interface IVideoFrameNativeImpl : windows.win32.system.winrt.IInspectableImpl {
    fun GetData(riid: COpaquePointer?, ppv: COpaquePointer?): Int
    fun GetDevice(riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26ba702bu, 0x314au, 0x4620u, 0xaaf67a51aa58fa18uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x26ba702bu, 0x314au, 0x4620u, 0xaaf67a51aa58fa18uL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVideoFrameNativeImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVideoFrameNativeImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVideoFrameNativeImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVideoFrameNativeImpl).GetData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVideoFrameNativeImpl).GetDevice(a0, a1) } },
            ))
        }
    }
}

private fun abiIVideoFrameNativeFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), a4, address(a5), address(a6), address(a7), address(a8))

open class IVideoFrameNativeFactory(ptr: COpaquePointer) : windows.win32.system.winrt.IInspectable(ptr) {
    fun CreateFromMFSample(data: CPointer<*>?, subtype: CPointer<*>?, width: UInt, height: UInt, forceReadOnly: Int, minDisplayAperture: CPointer<*>?, device: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIVideoFrameNativeFactory_6(ptr, data, subtype, width, height, forceReadOnly, minDisplayAperture, device, riid, ppv))
    fun CreateFromMFSample(data: CValuesRef<*>?, subtype: CValuesRef<*>?, width: UInt, height: UInt, forceReadOnly: Int, minDisplayAperture: CValuesRef<*>?, device: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateFromMFSample(data?.getPointer(this), subtype?.getPointer(this), width, height, forceReadOnly, minDisplayAperture?.getPointer(this), device?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69e3693eu, 0x8e1eu, 0x4e63u, 0xac4c7fdc21d9731duL)
    }
}

interface IVideoFrameNativeFactoryImpl : windows.win32.system.winrt.IInspectableImpl {
    fun CreateFromMFSample(data: COpaquePointer?, subtype: COpaquePointer?, width: UInt, height: UInt, forceReadOnly: Int, minDisplayAperture: COpaquePointer?, device: COpaquePointer?, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69e3693eu, 0x8e1eu, 0x4e63u, 0xac4c7fdc21d9731duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x69e3693eu, 0x8e1eu, 0x4e63u, 0xac4c7fdc21d9731duL), guidOf(0xaf86e2e0u, 0xb12du, 0x4c6au, 0x9c5ad7aa65101e90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVideoFrameNativeFactoryImpl).GetIids(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVideoFrameNativeFactoryImpl).GetRuntimeClassName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVideoFrameNativeFactoryImpl).GetTrustLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IVideoFrameNativeFactoryImpl).CreateFromMFSample(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
            ))
        }
    }
}

