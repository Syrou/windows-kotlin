@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.adc

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAdcChannel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcChannel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcChannel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_4861(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AdcChannel(ptr: COpaquePointer) : Inspectable(ptr) {
    val controller: windows.devices.adc.AdcController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdcChannel_6(ptr, out.ptr))
        out.value?.let { windows.devices.adc.AdcController(it) }
    }
    fun readValue(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcChannel_7(ptr, out.ptr))
        out.value
    }
    fun readRatio(): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAdcChannel_8(ptr, out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_4861(query(this@AdcChannel.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40bf414u, 0x2588u, 0x4a56u, 0xabef73a260acc60auL)
    }
}

object AdcChannelMode {
    const val SingleEnded: Int = 0
    const val Differential: Int = 1
}

private fun abiIAdcController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcController_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdcController_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAdcController_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAdcController_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_AdcController: CValue<GUID> get() = guidOf(0x69420262u, 0x35c9u, 0x583fu, 0xa40ec2694562c9e2uL)

private fun abiIAdcControllerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_AdcController: CValue<GUID> get() = guidOf(0x1b0cddfbu, 0xd255u, 0x5a93u, 0xbcb9de2047a3e4f3uL)

private fun abiIAdcControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVectorView_1_6_4872(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4873(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AdcController(ptr: COpaquePointer) : ComVector<windows.devices.adc.AdcController?>(ptr) {
    override operator fun get(index: UInt): windows.devices.adc.AdcController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4872(ptr, index, out.ptr))
        out.value?.let { windows.devices.adc.AdcController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4873(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27547dc1u, 0x376eu, 0x5ce4u, 0xa24634f210c8443cuL)
    }
}

class AdcController(ptr: COpaquePointer) : Inspectable(ptr) {
    val channelCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcController_6(ptr, out.ptr))
        out.value
    }
    val resolutionInBits: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcController_7(ptr, out.ptr))
        out.value
    }
    val minValue: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcController_8(ptr, out.ptr))
        out.value
    }
    val maxValue: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcController_9(ptr, out.ptr))
        out.value
    }
    var channelMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdcController_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAdcController_11(ptr, value))
        }
    fun isChannelModeSupported(channelMode: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAdcController_12(ptr, channelMode, out.ptr))
        out.value.toInt() != 0
    }
    fun openChannel(channelNumber: Int): windows.devices.adc.AdcChannel? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdcController_13(ptr, channelNumber, out.ptr))
        out.value?.let { windows.devices.adc.AdcChannel(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a76e4b0u, 0xa896u, 0x4219u, 0x86b6ea8cdce98f56uL)
        suspend fun getDefaultAsync(): windows.devices.adc.AdcController? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAdcControllerStatics2_6(factory("Windows.Devices.Adc.AdcController", guidOf(0xa2b93b1du, 0x977bu, 0x4f5au, 0xa5fea6abaffe6484uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xbaf66488u, 0x202fu, 0x5d51u, 0xb05e18606c46b808uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.adc.AdcController(it) }
                }
            }
        }
    
        suspend fun getControllersAsync(provider: Inspectable?): windows.devices.adc.IVectorView_AdcController? {
            val operation = memScoped {
                val q0 = provider?.let { query(it.ptr, guidOf(0x28953668u, 0x9359u, 0x4c57u, 0xbc88e275e81638c9uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAdcControllerStatics_6(factory("Windows.Devices.Adc.AdcController", guidOf(0xcce98e0cu, 0x1f8u, 0x4891u, 0xbc3bbe53ef279ca4uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7c4038c8u, 0xd920u, 0x53c7u, 0xa5d6a976070d7637uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.adc.IVectorView_AdcController(it) }
                }
            }
        }
    
    }
}

