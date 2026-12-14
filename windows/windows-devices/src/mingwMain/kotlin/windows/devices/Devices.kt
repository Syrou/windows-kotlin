@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiILowLevelDevicesAggregateProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLevelDevicesAggregateProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLevelDevicesAggregateProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLevelDevicesAggregateProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLevelDevicesAggregateProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ILowLevelDevicesAggregateProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val adcControllerProvider: windows.devices.adc.provider.IAdcControllerProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLevelDevicesAggregateProvider_6(ptr, out.ptr))
        out.value?.let { windows.devices.adc.provider.IAdcControllerProvider(it) }
    }
    val pwmControllerProvider: windows.devices.pwm.provider.IPwmControllerProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLevelDevicesAggregateProvider_7(ptr, out.ptr))
        out.value?.let { windows.devices.pwm.provider.IPwmControllerProvider(it) }
    }
    val gpioControllerProvider: windows.devices.gpio.provider.IGpioControllerProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLevelDevicesAggregateProvider_8(ptr, out.ptr))
        out.value?.let { windows.devices.gpio.provider.IGpioControllerProvider(it) }
    }
    val i2cControllerProvider: windows.devices.i2c.provider.II2cControllerProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLevelDevicesAggregateProvider_9(ptr, out.ptr))
        out.value?.let { windows.devices.i2c.provider.II2cControllerProvider(it) }
    }
    val spiControllerProvider: windows.devices.spi.provider.ISpiControllerProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLevelDevicesAggregateProvider_10(ptr, out.ptr))
        out.value?.let { windows.devices.spi.provider.ISpiControllerProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa73e561cu, 0xaac1u, 0x4ec7u, 0xa852479f7060d01fuL)
    }
}

private fun abiILowLevelDevicesAggregateProviderFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

class LowLevelDevicesAggregateProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(adc: Inspectable?, pwm: Inspectable?, gpio: Inspectable?, i2c: Inspectable?, spi: Inspectable?) : this(newLowLevelDevicesAggregateProvider0(adc, pwm, gpio, i2c, spi))
    val adcControllerProvider: windows.devices.adc.provider.IAdcControllerProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLevelDevicesAggregateProvider_6(ptr, out.ptr))
        out.value?.let { windows.devices.adc.provider.IAdcControllerProvider(it) }
    }
    val pwmControllerProvider: windows.devices.pwm.provider.IPwmControllerProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLevelDevicesAggregateProvider_7(ptr, out.ptr))
        out.value?.let { windows.devices.pwm.provider.IPwmControllerProvider(it) }
    }
    val gpioControllerProvider: windows.devices.gpio.provider.IGpioControllerProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLevelDevicesAggregateProvider_8(ptr, out.ptr))
        out.value?.let { windows.devices.gpio.provider.IGpioControllerProvider(it) }
    }
    val i2cControllerProvider: windows.devices.i2c.provider.II2cControllerProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLevelDevicesAggregateProvider_9(ptr, out.ptr))
        out.value?.let { windows.devices.i2c.provider.II2cControllerProvider(it) }
    }
    val spiControllerProvider: windows.devices.spi.provider.ISpiControllerProvider? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILowLevelDevicesAggregateProvider_10(ptr, out.ptr))
        out.value?.let { windows.devices.spi.provider.ISpiControllerProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa73e561cu, 0xaac1u, 0x4ec7u, 0xa852479f7060d01fuL)
    }
}

private fun newLowLevelDevicesAggregateProvider0(adc: Inspectable?, pwm: Inspectable?, gpio: Inspectable?, i2c: Inspectable?, spi: Inspectable?): COpaquePointer = memScoped {
    val q0 = adc?.let { query(it.ptr, guidOf(0xbe545828u, 0x816du, 0x4de5u, 0xa048aba06958aaa8uL)) }
    val q1 = pwm?.let { query(it.ptr, guidOf(0x1300593bu, 0xe2e3u, 0x40a4u, 0xb7d948dff0377a52uL)) }
    val q2 = gpio?.let { query(it.ptr, guidOf(0xad11cec7u, 0x19eau, 0x4b21u, 0x874fb91aed4a25dbuL)) }
    val q3 = i2c?.let { query(it.ptr, guidOf(0x61c2bb82u, 0x4510u, 0x4163u, 0xa87c4e15a9558980uL)) }
    val q4 = spi?.let { query(it.ptr, guidOf(0xc1686504u, 0x2ceu, 0x4226u, 0xa3854f11fb04b41buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILowLevelDevicesAggregateProviderFactory_6(factory("Windows.Devices.LowLevelDevicesAggregateProvider", guidOf(0x9ac4aaf6u, 0x3473u, 0x465eu, 0x96d536281a2c57afuL)), q0, q1, q2, q3, q4, out.ptr))
    out.value!!
}

private fun abiILowLevelDevicesControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILowLevelDevicesControllerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LowLevelDevicesController(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ec23dd4u, 0x179bu, 0x45deu, 0x9b393ae02527de52uL)
        var defaultProvider: windows.devices.ILowLevelDevicesAggregateProvider?
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILowLevelDevicesControllerStatics_6(factory("Windows.Devices.LowLevelDevicesController", guidOf(0x93e926au, 0xfccbu, 0x4394u, 0xa69719de637c2db3uL)), out.ptr))
            out.value?.let { windows.devices.ILowLevelDevicesAggregateProvider(it) }
        }
            set(value) = memScoped {
                val q0 = value?.let { query(it.ptr, guidOf(0xa73e561cu, 0xaac1u, 0x4ec7u, 0xa852479f7060d01fuL)) }
                checkHresult(abiILowLevelDevicesControllerStatics_7(factory("Windows.Devices.LowLevelDevicesController", guidOf(0x93e926au, 0xfccbu, 0x4394u, 0xa69719de637c2db3uL)), q0))
            }
    
    }
}

