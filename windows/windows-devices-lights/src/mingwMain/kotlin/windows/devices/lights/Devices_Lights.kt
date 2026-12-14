@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.lights

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiILamp_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILamp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILamp_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILamp_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILamp_10(self: COpaquePointer?, a0: Float): Int = method(self, 10).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiILamp_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILamp_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILamp_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIClosable_6_6296(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILampStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Lamp: CValue<GUID> get() = guidOf(0x52a69dfdu, 0xf0d6u, 0x5931u, 0xb8e1f38066d71bf2uL)

private fun abiILampStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILampStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Lamp(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILamp_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILamp_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILamp_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var brightnessLevel: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiILamp_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILamp_10(ptr, value))
        }
    val isColorSettable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILamp_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var color: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILamp_12(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILamp_13(ptr, byValue(s0, 4L)))
        }
    fun onAvailabilityChanged(handler: (windows.devices.lights.Lamp?, windows.devices.lights.LampAvailabilityChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x556a02d9u, 0x7685u, 0x576fu, 0x89cab62dc481d29duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.lights.Lamp(it) }
            val p1 = lent(a1) { windows.devices.lights.LampAvailabilityChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6296(query(this@Lamp.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47d5b9au, 0xea45u, 0x4b2bu, 0xb1a214dff00bde7buL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILampStatics_6(factory("Windows.Devices.Lights.Lamp", guidOf(0xa822416cu, 0x8885u, 0x401eu, 0xb8218e8b38a8e8ecuL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.lights.Lamp? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILampStatics_7(factory("Windows.Devices.Lights.Lamp", guidOf(0xa822416cu, 0x8885u, 0x401eu, 0xb8218e8b38a8e8ecuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x191a8c6eu, 0x60ddu, 0x5a21u, 0xa53cbf3f940a1ddeuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.lights.Lamp(it) }
                }
            }
        }
    
        suspend fun getDefaultAsync(): windows.devices.lights.Lamp? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILampStatics_8(factory("Windows.Devices.Lights.Lamp", guidOf(0xa822416cu, 0x8885u, 0x401eu, 0xb8218e8b38a8e8ecuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x191a8c6eu, 0x60ddu, 0x5a21u, 0xa53cbf3f940a1ddeuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.lights.Lamp(it) }
                }
            }
        }
    
    }
}

private fun abiILampArray_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILampArray_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_17(self: COpaquePointer?, a0: Double): Int = method(self, 17).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiILampArray_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArray_20(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiILampArray_23(self: COpaquePointer?, a0: Long): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILampArray_24(self: COpaquePointer?, a0: Int, a1: Long): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiILampArray_27(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiILampArray_29(self: COpaquePointer?, a0: Long, a1: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiILampArray_30(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

val IID_IAsyncOperation_IBuffer: CValue<GUID> get() = guidOf(0x3bee8834u, 0xb9a7u, 0x5a80u, 0xa7465ef097227878uL)

private fun abiILampArray_31(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiILampArray2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampArrayStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_LampArray: CValue<GUID> get() = guidOf(0x3e9a9900u, 0x6eb1u, 0x5db1u, 0xb7789a64a16542f8uL)

private fun abiILampArrayStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LampArray(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILampArray_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val hardwareVendorId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiILampArray_7(ptr, out.ptr))
        out.value
    }
    val hardwareProductId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiILampArray_8(ptr, out.ptr))
        out.value
    }
    val hardwareVersion: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiILampArray_9(ptr, out.ptr))
        out.value
    }
    val lampArrayKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArray_10(ptr, out.ptr))
        out.value
    }
    val lampCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampArray_11(ptr, out.ptr))
        out.value
    }
    val minUpdateInterval: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampArray_12(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val boundingBox: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiILampArray_13(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILampArray_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILampArray_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var brightnessLevel: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiILampArray_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILampArray_17(ptr, value))
        }
    val isConnected: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILampArray_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportsVirtualKeys: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILampArray_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getLampInfo(lampIndex: Int): windows.devices.lights.LampInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILampArray_20(ptr, lampIndex, out.ptr))
        out.value?.let { windows.devices.lights.LampInfo(it) }
    }
    fun setColor(desiredColor: windows.ui.Color): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        desiredColor.write(s0)
        checkHresult(abiILampArray_23(ptr, byValue(s0, 4L)))
        Unit
    }
    fun setColorForIndex(lampIndex: Int, desiredColor: windows.ui.Color): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        desiredColor.write(s1)
        checkHresult(abiILampArray_24(ptr, lampIndex, byValue(s1, 4L)))
        Unit
    }
    fun setColorsForKey(desiredColor: windows.ui.Color, key: Int): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        desiredColor.write(s0)
        checkHresult(abiILampArray_27(ptr, byValue(s0, 4L), key))
        Unit
    }
    fun setColorsForPurposes(desiredColor: windows.ui.Color, purposes: UInt): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        desiredColor.write(s0)
        checkHresult(abiILampArray_29(ptr, byValue(s0, 4L), purposes))
        Unit
    }
    suspend fun sendMessageAsync(messageId: Int, message: Inspectable?): Unit {
        val operation = memScoped {
            val q1 = message?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILampArray_30(ptr, messageId, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun requestMessageAsync(messageId: Int): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILampArray_31(ptr, messageId, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    val isAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILampArray2_6(query(this@LampArray.ptr, guidOf(0x50c181fu, 0x60a8u, 0x4711u, 0xa1af1b1b4c658ea2uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onAvailabilityChanged(handler: (windows.devices.lights.LampArray?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@LampArray.ptr, guidOf(0x50c181fu, 0x60a8u, 0x4711u, 0xa1af1b1b4c658ea2uL)), 7, 8, delegate2(guidOf(0x1229c9f2u, 0x783eu, 0x5bc8u, 0x9a1e772e45e66401uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.lights.LampArray(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ace9787u, 0xc8a0u, 0x4e95u, 0xa1e0d58676538649uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILampArrayStatics_6(factory("Windows.Devices.Lights.LampArray", guidOf(0x7bb8c98du, 0x5fc1u, 0x452du, 0xbb1f4ad410d398ffuL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.lights.LampArray? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILampArrayStatics_7(factory("Windows.Devices.Lights.LampArray", guidOf(0x7bb8c98du, 0x5fc1u, 0x452du, 0xbb1f4ad410d398ffuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xeba415dbu, 0x42afu, 0x54b8u, 0xa2f35b34494c8972uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.lights.LampArray(it) }
                }
            }
        }
    
    }
}

object LampArrayKind {
    const val Undefined: Int = 0
    const val Keyboard: Int = 1
    const val Mouse: Int = 2
    const val GameController: Int = 3
    const val Peripheral: Int = 4
    const val Scene: Int = 5
    const val Notification: Int = 6
    const val Chassis: Int = 7
    const val Wearable: Int = 8
    const val Furniture: Int = 9
    const val Art: Int = 10
    const val Headset: Int = 11
    const val Microphone: Int = 12
    const val Speaker: Int = 13
}

private fun abiILampAvailabilityChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LampAvailabilityChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val isAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILampAvailabilityChangedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f6e3dedu, 0x7a2u, 0x499du, 0x926067e304532ba4uL)
    }
}

private fun abiILampInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Color: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)

private fun abiIReference_1_6_6332(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Color(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_6332(ptr, out))
        windows.ui.Color.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab8e5d11u, 0xb0c1u, 0x5a21u, 0x95aef16bf3a37624uL)
    }
}

private fun abiILampInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILampInfo_14(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiILampInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LampInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val index: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampInfo_6(ptr, out.ptr))
        out.value
    }
    val purposes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILampInfo_7(ptr, out.ptr))
        out.value
    }
    val position: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiILampInfo_8(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val redLevelCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampInfo_9(ptr, out.ptr))
        out.value
    }
    val greenLevelCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampInfo_10(ptr, out.ptr))
        out.value
    }
    val blueLevelCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampInfo_11(ptr, out.ptr))
        out.value
    }
    val gainLevelCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILampInfo_12(ptr, out.ptr))
        out.value
    }
    val fixedColor: windows.devices.lights.IReference_Color? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILampInfo_13(ptr, out.ptr))
        out.value?.let { windows.devices.lights.IReference_Color(it) }
    }
    fun getNearestSupportedColor(desiredColor: windows.ui.Color): windows.ui.Color = memScoped {
        val s0 = allocArray<LongVar>(1)
        desiredColor.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampInfo_14(ptr, byValue(s0, 4L), out))
        windows.ui.Color.read(out)
    }
    val updateLatency: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILampInfo_15(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30bb521cu, 0xacfu, 0x49dau, 0x8c10150b9cf62713uL)
    }
}

object LampPurposes {
    const val Undefined: Int = 0
    const val Control: Int = 1
    const val Accent: Int = 2
    const val Branding: Int = 4
    const val Status: Int = 8
    const val Illumination: Int = 16
    const val Presentation: Int = 32
}

