@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.adc.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAdcControllerProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcControllerProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcControllerProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcControllerProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcControllerProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcControllerProvider_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAdcControllerProvider_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAdcControllerProvider_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAdcControllerProvider_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAdcControllerProvider_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class IAdcControllerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val channelCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcControllerProvider_6(ptr, out.ptr))
        out.value
    }
    val resolutionInBits: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcControllerProvider_7(ptr, out.ptr))
        out.value
    }
    val minValue: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcControllerProvider_8(ptr, out.ptr))
        out.value
    }
    val maxValue: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcControllerProvider_9(ptr, out.ptr))
        out.value
    }
    var channelMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcControllerProvider_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAdcControllerProvider_11(ptr, value))
        }
    fun isChannelModeSupported(channelMode: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAdcControllerProvider_12(ptr, channelMode, out.ptr))
        out.value.toInt() != 0
    }
    fun acquireChannel(channel: Int): Unit = memScoped {
        checkHresult(abiIAdcControllerProvider_13(ptr, channel))
        Unit
    }
    fun releaseChannel(channel: Int): Unit = memScoped {
        checkHresult(abiIAdcControllerProvider_14(ptr, channel))
        Unit
    }
    fun readValue(channelNumber: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcControllerProvider_15(ptr, channelNumber, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe545828u, 0x816du, 0x4de5u, 0xa048aba06958aaa8uL)
    }
}

val IID_IVectorView_IAdcControllerProvider: CValue<GUID> get() = guidOf(0x7c4789c0u, 0x8445u, 0x5757u, 0xaab7659cbf50aaa7uL)

private fun abiIVectorView_1_6_4884(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4885(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IAdcControllerProvider(ptr: COpaquePointer) : ComVector<windows.devices.adc.provider.IAdcControllerProvider?>(ptr) {
    override operator fun get(index: UInt): windows.devices.adc.provider.IAdcControllerProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4884(ptr, index, out.ptr))
        out.value?.let { windows.devices.adc.provider.IAdcControllerProvider(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4885(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c4789c0u, 0x8445u, 0x5757u, 0xaab7659cbf50aaa7uL)
    }
}

private fun abiIAdcProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IAdcProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getControllers(): windows.devices.adc.provider.IVectorView_IAdcControllerProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdcProvider_6(ptr, out.ptr))
        out.value?.let { windows.devices.adc.provider.IVectorView_IAdcControllerProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28953668u, 0x9359u, 0x4c57u, 0xbc88e275e81638c9uL)
    }
}

object ProviderAdcChannelMode {
    const val SingleEnded: Int = 0
    const val Differential: Int = 1
}

