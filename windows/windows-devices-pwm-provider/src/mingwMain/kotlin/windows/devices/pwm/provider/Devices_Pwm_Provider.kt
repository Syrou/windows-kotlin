@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.pwm.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPwmControllerProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmControllerProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmControllerProvider_8(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPwmControllerProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmControllerProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmControllerProvider_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPwmControllerProvider_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPwmControllerProvider_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPwmControllerProvider_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPwmControllerProvider_15(self: COpaquePointer?, a0: Int, a1: Double, a2: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Double, Int) -> Int>>()!!(address(self), a0, a1, a2.toInt())

class IPwmControllerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val pinCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPwmControllerProvider_6(ptr, out.ptr))
        out.value
    }
    val actualFrequency: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPwmControllerProvider_7(ptr, out.ptr))
        out.value
    }
    fun setDesiredFrequency(frequency: Double): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPwmControllerProvider_8(ptr, frequency, out.ptr))
        out.value
    }
    val maxFrequency: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPwmControllerProvider_9(ptr, out.ptr))
        out.value
    }
    val minFrequency: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPwmControllerProvider_10(ptr, out.ptr))
        out.value
    }
    fun acquirePin(pin: Int): Unit = memScoped {
        checkHresult(abiIPwmControllerProvider_11(ptr, pin))
        Unit
    }
    fun releasePin(pin: Int): Unit = memScoped {
        checkHresult(abiIPwmControllerProvider_12(ptr, pin))
        Unit
    }
    fun enablePin(pin: Int): Unit = memScoped {
        checkHresult(abiIPwmControllerProvider_13(ptr, pin))
        Unit
    }
    fun disablePin(pin: Int): Unit = memScoped {
        checkHresult(abiIPwmControllerProvider_14(ptr, pin))
        Unit
    }
    fun setPulseParameters(pin: Int, dutyCycle: Double, invertPolarity: Boolean): Unit = memScoped {
        checkHresult(abiIPwmControllerProvider_15(ptr, pin, dutyCycle, (if (invertPolarity) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1300593bu, 0xe2e3u, 0x40a4u, 0xb7d948dff0377a52uL)
    }
}

val IID_IVectorView_IPwmControllerProvider: CValue<GUID> get() = guidOf(0x1a166093u, 0x1a7au, 0x5e12u, 0x9d38f892fec3ec66uL)

private fun abiIVectorView_1_6_7674(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_7675(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IPwmControllerProvider(ptr: COpaquePointer) : ComVector<windows.devices.pwm.provider.IPwmControllerProvider?>(ptr) {
    override operator fun get(index: UInt): windows.devices.pwm.provider.IPwmControllerProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7674(ptr, index, out.ptr))
        out.value?.let { windows.devices.pwm.provider.IPwmControllerProvider(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7675(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a166093u, 0x1a7au, 0x5e12u, 0x9d38f892fec3ec66uL)
    }
}

private fun abiIPwmProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPwmProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getControllers(): windows.devices.pwm.provider.IVectorView_IPwmControllerProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPwmProvider_6(ptr, out.ptr))
        out.value?.let { windows.devices.pwm.provider.IVectorView_IPwmControllerProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3301228u, 0x52f1u, 0x47b0u, 0x934966ba43d25902uL)
    }
}

