@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.display

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDisplayMonitor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Size: CValue<GUID> get() = guidOf(0x61723086u, 0x8e53u, 0x5276u, 0x9f362a4bb93e2b75uL)

private fun abiIReference_1_6_5503(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Size(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_5503(ptr, out))
        windows.foundation.Size.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61723086u, 0x8e53u, 0x5276u, 0x9f362a4bb93e2b75uL)
    }
}

private fun abiIDisplayMonitor_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitor2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDisplayMonitorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DisplayMonitor: CValue<GUID> get() = guidOf(0x28c0e623u, 0x4e46u, 0x58c3u, 0xad82502bdecc4345uL)

private fun abiIDisplayMonitorStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDisplayMonitorStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DisplayMonitor(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayMonitor_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayMonitor_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val connectionKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayMonitor_8(ptr, out.ptr))
        out.value
    }
    val physicalConnector: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayMonitor_9(ptr, out.ptr))
        out.value
    }
    val displayAdapterDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayMonitor_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayAdapterId: windows.graphics.DisplayAdapterId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayMonitor_11(ptr, out))
        windows.graphics.DisplayAdapterId.read(out)
    }
    val displayAdapterTargetId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIDisplayMonitor_12(ptr, out.ptr))
        out.value
    }
    val usageKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDisplayMonitor_13(ptr, out.ptr))
        out.value
    }
    val nativeResolutionInRawPixels: windows.graphics.SizeInt32 get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayMonitor_14(ptr, out))
        windows.graphics.SizeInt32.read(out)
    }
    val physicalSizeInInches: windows.devices.display.IReference_Size? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDisplayMonitor_15(ptr, out.ptr))
        out.value?.let { windows.devices.display.IReference_Size(it) }
    }
    val rawDpiX: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDisplayMonitor_16(ptr, out.ptr))
        out.value
    }
    val rawDpiY: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDisplayMonitor_17(ptr, out.ptr))
        out.value
    }
    val redPrimary: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayMonitor_18(ptr, out))
        windows.foundation.Point.read(out)
    }
    val greenPrimary: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayMonitor_19(ptr, out))
        windows.foundation.Point.read(out)
    }
    val bluePrimary: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayMonitor_20(ptr, out))
        windows.foundation.Point.read(out)
    }
    val whitePoint: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDisplayMonitor_21(ptr, out))
        windows.foundation.Point.read(out)
    }
    val maxLuminanceInNits: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDisplayMonitor_22(ptr, out.ptr))
        out.value
    }
    val minLuminanceInNits: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDisplayMonitor_23(ptr, out.ptr))
        out.value
    }
    val maxAverageFullFrameLuminanceInNits: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIDisplayMonitor_24(ptr, out.ptr))
        out.value
    }
    val isDolbyVisionSupportedInHdrMode: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDisplayMonitor2_6(query(this@DisplayMonitor.ptr, guidOf(0x23018e6u, 0xcb23u, 0x5830u, 0x96dfa7bf6e602577uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f6b15d4u, 0x1d01u, 0x4c51u, 0x87e26f954a772b59uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDisplayMonitorStatics_6(factory("Windows.Devices.Display.DisplayMonitor", guidOf(0x6eae698fu, 0xa228u, 0x4c05u, 0x821db695d667de8euL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.display.DisplayMonitor? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDisplayMonitorStatics_7(factory("Windows.Devices.Display.DisplayMonitor", guidOf(0x6eae698fu, 0xa228u, 0x4c05u, 0x821db695d667de8euL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x620f34a8u, 0x5dbau, 0x59dfu, 0xb71999b77970344cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.display.DisplayMonitor(it) }
                }
            }
        }
    
        suspend fun fromInterfaceIdAsync(deviceInterfaceId: String): windows.devices.display.DisplayMonitor? {
            val operation = memScoped {
                val h0 = hstringOf(deviceInterfaceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDisplayMonitorStatics_8(factory("Windows.Devices.Display.DisplayMonitor", guidOf(0x6eae698fu, 0xa228u, 0x4c05u, 0x821db695d667de8euL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x620f34a8u, 0x5dbau, 0x59dfu, 0xb71999b77970344cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.display.DisplayMonitor(it) }
                }
            }
        }
    
    }
}

object DisplayMonitorConnectionKind {
    const val Internal: Int = 0
    const val Wired: Int = 1
    const val Wireless: Int = 2
    const val Virtual: Int = 3
}

object DisplayMonitorDescriptorKind {
    const val Edid: Int = 0
    const val DisplayId: Int = 1
}

object DisplayMonitorPhysicalConnectorKind {
    const val Unknown: Int = 0
    const val HD15: Int = 1
    const val AnalogTV: Int = 2
    const val Dvi: Int = 3
    const val Hdmi: Int = 4
    const val Lvds: Int = 5
    const val Sdi: Int = 6
    const val DisplayPort: Int = 7
}

object DisplayMonitorUsageKind {
    const val Standard: Int = 0
    const val HeadMounted: Int = 1
    const val SpecialPurpose: Int = 2
}

