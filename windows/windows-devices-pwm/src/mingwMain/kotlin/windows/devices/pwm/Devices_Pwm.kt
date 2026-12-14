@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.pwm

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPwmController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmController_8(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPwmController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmController_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmController_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPwmControllerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmControllerStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_PwmController: CValue<GUID> get() = guidOf(0xa288d41u, 0x1f20u, 0x5d16u, 0x85dd52855b11569auL)

private fun abiIPwmControllerStatics3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPwmControllerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_PwmController: CValue<GUID> get() = guidOf(0xe4151e8du, 0x4688u, 0x5023u, 0x9f5d008bbd904891uL)

private fun abiIPwmControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVectorView_1_6_7653(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_7654(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PwmController(ptr: COpaquePointer) : ComVector<windows.devices.pwm.PwmController?>(ptr) {
    override operator fun get(index: UInt): windows.devices.pwm.PwmController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_7653(ptr, index, out.ptr))
        out.value?.let { windows.devices.pwm.PwmController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7654(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cb8bacu, 0x3bacu, 0x5ea0u, 0x919a9eaf620270aeuL)
    }
}

class PwmController(ptr: COpaquePointer) : Inspectable(ptr) {
    val pinCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPwmController_6(ptr, out.ptr))
        out.value
    }
    val actualFrequency: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPwmController_7(ptr, out.ptr))
        out.value
    }
    fun setDesiredFrequency(desiredFrequency: Double): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPwmController_8(ptr, desiredFrequency, out.ptr))
        out.value
    }
    val minFrequency: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPwmController_9(ptr, out.ptr))
        out.value
    }
    val maxFrequency: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPwmController_10(ptr, out.ptr))
        out.value
    }
    fun openPin(pinNumber: Int): windows.devices.pwm.PwmPin? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPwmController_11(ptr, pinNumber, out.ptr))
        out.value?.let { windows.devices.pwm.PwmPin(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc45f5c85u, 0xd2e8u, 0x42cfu, 0x9bd6cf5ed029e6a7uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPwmControllerStatics3_6(factory("Windows.Devices.Pwm.PwmController", guidOf(0xb2581871u, 0x229u, 0x4344u, 0xae3f9b7cd0e66b94uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelector(friendlyName: String): String = memScoped {
            val h0 = hstringOf(friendlyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPwmControllerStatics3_7(factory("Windows.Devices.Pwm.PwmController", guidOf(0xb2581871u, 0x229u, 0x4344u, 0xae3f9b7cd0e66b94uL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.pwm.PwmController? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPwmControllerStatics3_8(factory("Windows.Devices.Pwm.PwmController", guidOf(0xb2581871u, 0x229u, 0x4344u, 0xae3f9b7cd0e66b94uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5fc68e9fu, 0xffffu, 0x5d53u, 0xba219c33ef56b240uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pwm.PwmController(it) }
                }
            }
        }
    
        suspend fun getDefaultAsync(): windows.devices.pwm.PwmController? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPwmControllerStatics2_6(factory("Windows.Devices.Pwm.PwmController", guidOf(0x44fc5b1fu, 0xf119u, 0x4bddu, 0x97adf76ef986736duL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5fc68e9fu, 0xffffu, 0x5d53u, 0xba219c33ef56b240uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pwm.PwmController(it) }
                }
            }
        }
    
        suspend fun getControllersAsync(provider: Inspectable?): windows.devices.pwm.IVectorView_PwmController? {
            val operation = memScoped {
                val q0 = provider?.let { query(it.ptr, guidOf(0xa3301228u, 0x52f1u, 0x47b0u, 0x934966ba43d25902uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPwmControllerStatics_6(factory("Windows.Devices.Pwm.PwmController", guidOf(0x4263bda1u, 0x8946u, 0x4404u, 0xbd4881dd124af4d9uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe72bd078u, 0xce02u, 0x55acu, 0xa7b9abd01248d888uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pwm.IVectorView_PwmController(it) }
                }
            }
        }
    
    }
}

private fun abiIPwmPin_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmPin_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmPin_8(self: COpaquePointer?, a0: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIPwmPin_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPwmPin_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPwmPin_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPwmPin_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPwmPin_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_7663(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PwmPin(ptr: COpaquePointer) : Inspectable(ptr) {
    val controller: windows.devices.pwm.PwmController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPwmPin_6(ptr, out.ptr))
        out.value?.let { windows.devices.pwm.PwmController(it) }
    }
    fun getActiveDutyCyclePercentage(): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIPwmPin_7(ptr, out.ptr))
        out.value
    }
    fun setActiveDutyCyclePercentage(dutyCyclePercentage: Double): Unit = memScoped {
        checkHresult(abiIPwmPin_8(ptr, dutyCyclePercentage))
        Unit
    }
    var polarity: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPwmPin_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPwmPin_10(ptr, value))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIPwmPin_11(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIPwmPin_12(ptr))
        Unit
    }
    val isStarted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPwmPin_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_7663(query(this@PwmPin.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22972dc8u, 0xc6cfu, 0x4821u, 0xb7f9c6454fb6af79uL)
    }
}

object PwmPulsePolarity {
    const val ActiveHigh: Int = 0
    const val ActiveLow: Int = 1
}

