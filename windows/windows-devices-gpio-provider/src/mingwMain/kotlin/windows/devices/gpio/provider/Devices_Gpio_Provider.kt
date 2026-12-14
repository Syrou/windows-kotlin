@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.gpio.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIGpioPinProviderValueChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioPinProviderValueChangedEventArgsFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class GpioPinProviderValueChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(edge: Int) : this(newGpioPinProviderValueChangedEventArgs0(edge))
    val edge: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioPinProviderValueChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32a6d6f2u, 0x3d5bu, 0x44cdu, 0x8fbe13a69f2edb24uL)
    }
}

private fun newGpioPinProviderValueChangedEventArgs0(edge: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGpioPinProviderValueChangedEventArgsFactory_6(factory("Windows.Devices.Gpio.Provider.GpioPinProviderValueChangedEventArgs", guidOf(0x3ecb0b59u, 0x568cu, 0x4392u, 0xb24a8a59a902b1f1uL)), edge, out.ptr))
    out.value!!
}

private fun abiIGpioControllerProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioControllerProvider_7(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class IGpioControllerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val pinCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioControllerProvider_6(ptr, out.ptr))
        out.value
    }
    fun openPinProvider(pin: Int, sharingMode: Int): windows.devices.gpio.provider.IGpioPinProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGpioControllerProvider_7(ptr, pin, sharingMode, out.ptr))
        out.value?.let { windows.devices.gpio.provider.IGpioPinProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad11cec7u, 0x19eau, 0x4b21u, 0x874fb91aed4a25dbuL)
    }
}

private fun abiIGpioPinProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioPinProvider_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGpioPinProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioPinProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioPinProvider_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGpioPinProvider_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGpioPinProvider_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGpioPinProvider_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGpioPinProvider_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IGpioPinProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onValueChanged(handler: (windows.devices.gpio.provider.IGpioPinProvider?, windows.devices.gpio.provider.GpioPinProviderValueChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xaf259d89u, 0x9e01u, 0x529eu, 0xa879c6763142d160uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.gpio.provider.IGpioPinProvider(it) }
            val p1 = lent(a1) { windows.devices.gpio.provider.GpioPinProviderValueChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var debounceTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGpioPinProvider_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIGpioPinProvider_9(ptr, byValue(s0, 8L)))
        }
    val pinNumber: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioPinProvider_10(ptr, out.ptr))
        out.value
    }
    val sharingMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioPinProvider_11(ptr, out.ptr))
        out.value
    }
    fun isDriveModeSupported(driveMode: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGpioPinProvider_12(ptr, driveMode, out.ptr))
        out.value.toInt() != 0
    }
    fun getDriveMode(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioPinProvider_13(ptr, out.ptr))
        out.value
    }
    fun setDriveMode(value0: Int): Unit = memScoped {
        checkHresult(abiIGpioPinProvider_14(ptr, value0))
        Unit
    }
    fun write(value0: Int): Unit = memScoped {
        checkHresult(abiIGpioPinProvider_15(ptr, value0))
        Unit
    }
    fun read(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGpioPinProvider_16(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42344cb7u, 0x6abcu, 0x40ffu, 0x9ce773b85301b900uL)
    }
}

val IID_IVectorView_IGpioControllerProvider: CValue<GUID> get() = guidOf(0xf429355fu, 0x7a16u, 0x5dcfu, 0xa575db7d2a20eceduL)

private fun abiIVectorView_1_6_6045(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6046(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IGpioControllerProvider(ptr: COpaquePointer) : ComVector<windows.devices.gpio.provider.IGpioControllerProvider?>(ptr) {
    override operator fun get(index: UInt): windows.devices.gpio.provider.IGpioControllerProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6045(ptr, index, out.ptr))
        out.value?.let { windows.devices.gpio.provider.IGpioControllerProvider(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6046(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf429355fu, 0x7a16u, 0x5dcfu, 0xa575db7d2a20eceduL)
    }
}

private fun abiIGpioProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IGpioProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getControllers(): windows.devices.gpio.provider.IVectorView_IGpioControllerProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGpioProvider_6(ptr, out.ptr))
        out.value?.let { windows.devices.gpio.provider.IVectorView_IGpioControllerProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44e82707u, 0x8cau, 0x434au, 0xafe0d61580446f7euL)
    }
}

object ProviderGpioPinDriveMode {
    const val Input: Int = 0
    const val Output: Int = 1
    const val InputPullUp: Int = 2
    const val InputPullDown: Int = 3
    const val OutputOpenDrain: Int = 4
    const val OutputOpenDrainPullUp: Int = 5
    const val OutputOpenSource: Int = 6
    const val OutputOpenSourcePullDown: Int = 7
}

object ProviderGpioPinEdge {
    const val FallingEdge: Int = 0
    const val RisingEdge: Int = 1
}

object ProviderGpioPinValue {
    const val Low: Int = 0
    const val High: Int = 1
}

object ProviderGpioSharingMode {
    const val Exclusive: Int = 0
    const val SharedReadOnly: Int = 1
}

