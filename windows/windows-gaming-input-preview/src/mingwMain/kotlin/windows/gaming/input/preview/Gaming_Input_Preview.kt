@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.gaming.input.preview

import kotlinx.cinterop.*
import windows.runtime.*

object DeviceCommand {
    const val Reset: Int = 0
}

object GameControllerBatteryChargingState {
    const val Unknown: Int = 0
    const val Inactive: Int = 1
    const val Active: Int = 2
    const val Error: Int = 3
}

object GameControllerBatteryKind {
    const val Unknown: Int = 0
    const val None: Int = 1
    const val Standard: Int = 2
    const val Rechargeable: Int = 3
}

object GameControllerBatteryLevel {
    const val Unknown: Int = 0
    const val Critical: Int = 1
    const val Low: Int = 2
    const val Medium: Int = 3
    const val Full: Int = 4
}

object GameControllerFirmwareCorruptReason {
    const val Unknown: Int = 0
    const val NotCorrupt: Int = 1
    const val TwoUpCorrupt: Int = 2
    const val AppCorrupt: Int = 3
    const val RadioCorrupt: Int = 4
    const val EepromCorrupt: Int = 5
    const val SafeToUpdate: Int = 6
}

private fun abiIGameControllerProviderInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameControllerProviderInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GameControllerProviderInfo(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getParentProviderId(provider: Inspectable?): String = memScoped {
            val q0 = provider?.let { query(it.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameControllerProviderInfoStatics_6(factory("Windows.Gaming.Input.Preview.GameControllerProviderInfo", guidOf(0xbe1e6c5u, 0xd9bdu, 0x44eeu, 0x8362488b2e464bfbuL)), q0, out.ptr))
            takeHstring(out.value)
        }
    
        fun getProviderId(provider: Inspectable?): String = memScoped {
            val q0 = provider?.let { query(it.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameControllerProviderInfoStatics_7(factory("Windows.Gaming.Input.Preview.GameControllerProviderInfo", guidOf(0xbe1e6c5u, 0xd9bdu, 0x44eeu, 0x8362488b2e464bfbuL)), q0, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

data class HeadsetGeqGains(val band1Gain: Int, val band2Gain: Int, val band3Gain: Int, val band4Gain: Int, val band5Gain: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = band1Gain
        fieldAt<IntVar>(memory, 4L).value = band2Gain
        fieldAt<IntVar>(memory, 8L).value = band3Gain
        fieldAt<IntVar>(memory, 12L).value = band4Gain
        fieldAt<IntVar>(memory, 16L).value = band5Gain
    }

    companion object {
        fun read(memory: COpaquePointer): HeadsetGeqGains = HeadsetGeqGains(fieldAt<IntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value, fieldAt<IntVar>(memory, 8L).value, fieldAt<IntVar>(memory, 12L).value, fieldAt<IntVar>(memory, 16L).value)
    }
}

object HeadsetLevel {
    const val Off: Int = 0
    const val Low: Int = 1
    const val Medium: Int = 2
    const val High: Int = 3
}

object HeadsetOperation {
    const val Geq: Int = 0
    const val BassBoostGain: Int = 1
    const val SmartMute: Int = 2
    const val SideTone: Int = 3
    const val MuteLedBrightness: Int = 4
    const val SwapMixAndVolumeDials: Int = 5
}

private fun abiILegacyGipGameControllerProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyGipGameControllerProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyGipGameControllerProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyGipGameControllerProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyGipGameControllerProvider_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyGipGameControllerProvider_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_9325(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_9326(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9325(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9326(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiILegacyGipGameControllerProvider_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILegacyGipGameControllerProvider_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILegacyGipGameControllerProvider_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILegacyGipGameControllerProvider_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_RemappingButtonCategory_Object: CValue<GUID> get() = guidOf(0xa73dd129u, 0x3e15u, 0x5afcu, 0xba2b18ecabbdb6fbuL)

private fun abiIMapView_2_6_9331(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMapView_2_7_9332(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_9333(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class IMapView_RemappingButtonCategory_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: Int): Inspectable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_9331(ptr, key, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_9332(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_9333(ptr, key, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa73dd129u, 0x3e15u, 0x5afcu, 0xba2b18ecabbdb6fbuL)
    }
}

private fun abiILegacyGipGameControllerProvider_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiILegacyGipGameControllerProvider_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiILegacyGipGameControllerProviderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILegacyGipGameControllerProviderStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILegacyGipGameControllerProviderStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILegacyGipGameControllerProviderStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILegacyGipGameControllerProviderStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILegacyGipGameControllerProviderStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class LegacyGipGameControllerProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val batteryChargingState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILegacyGipGameControllerProvider_6(ptr, out.ptr))
        out.value
    }
    val batteryKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILegacyGipGameControllerProvider_7(ptr, out.ptr))
        out.value
    }
    val batteryLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILegacyGipGameControllerProvider_8(ptr, out.ptr))
        out.value
    }
    fun getDeviceFirmwareCorruptionState(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILegacyGipGameControllerProvider_9(ptr, out.ptr))
        out.value
    }
    val isFirmwareCorrupted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILegacyGipGameControllerProvider_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isSyntheticDevice: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILegacyGipGameControllerProvider_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val preferredTypes: windows.gaming.input.preview.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILegacyGipGameControllerProvider_13(ptr, out.ptr))
        out.value?.let { windows.gaming.input.preview.IVectorView_String(it) }
    }
    fun executeCommand(command: Int): Unit = memScoped {
        checkHresult(abiILegacyGipGameControllerProvider_14(ptr, command))
        Unit
    }
    fun setHomeLedIntensity(intensity: UByte): Unit = memScoped {
        checkHresult(abiILegacyGipGameControllerProvider_15(ptr, intensity))
        Unit
    }
    val appCompatVersion: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILegacyGipGameControllerProvider_19(ptr, out.ptr))
        out.value
    }
    fun setStandardControllerButtonRemapping(user: windows.system.User?, previous: Boolean, remapping: Inspectable?): Unit = memScoped {
        val q2 = remapping?.let { query(it.ptr, guidOf(0xa73dd129u, 0x3e15u, 0x5afcu, 0xba2b18ecabbdb6fbuL)) }
        checkHresult(abiILegacyGipGameControllerProvider_20(ptr, user?.ptr, (if (previous) 1 else 0).toUByte(), q2))
        Unit
    }
    fun getStandardControllerButtonRemapping(user: windows.system.User?, previous: Boolean): windows.gaming.input.preview.IMapView_RemappingButtonCategory_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILegacyGipGameControllerProvider_21(ptr, user?.ptr, (if (previous) 1 else 0).toUByte(), out.ptr))
        out.value?.let { windows.gaming.input.preview.IMapView_RemappingButtonCategory_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2da3ed52u, 0xffd9u, 0x43e2u, 0x825c1d2790e04d14uL)
        fun fromGameController(controller: Inspectable?): windows.gaming.input.preview.LegacyGipGameControllerProvider? = memScoped {
            val q0 = controller?.let { query(it.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILegacyGipGameControllerProviderStatics_6(factory("Windows.Gaming.Input.Preview.LegacyGipGameControllerProvider", guidOf(0xd40dda17u, 0xb1f4u, 0x499au, 0x874c7095aac15291uL)), q0, out.ptr))
            out.value?.let { windows.gaming.input.preview.LegacyGipGameControllerProvider(it) }
        }
    
        fun fromGameControllerProvider(provider: Inspectable?): windows.gaming.input.preview.LegacyGipGameControllerProvider? = memScoped {
            val q0 = provider?.let { query(it.ptr, guidOf(0xe6d73982u, 0x2996u, 0x4559u, 0xb16c3e57d46e58d6uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILegacyGipGameControllerProviderStatics_7(factory("Windows.Gaming.Input.Preview.LegacyGipGameControllerProvider", guidOf(0xd40dda17u, 0xb1f4u, 0x499au, 0x874c7095aac15291uL)), q0, out.ptr))
            out.value?.let { windows.gaming.input.preview.LegacyGipGameControllerProvider(it) }
        }
    
        fun pairPilotToCopilot(user: windows.system.User?, pilotControllerProviderId: String, copilotControllerProviderId: String): Unit = memScoped {
            val h1 = hstringOf(pilotControllerProviderId)
            val h2 = hstringOf(copilotControllerProviderId)
            checkHresult(abiILegacyGipGameControllerProviderStatics_8(factory("Windows.Gaming.Input.Preview.LegacyGipGameControllerProvider", guidOf(0xd40dda17u, 0xb1f4u, 0x499au, 0x874c7095aac15291uL)), user?.ptr, h1, h2))
            Unit
        }
    
        fun clearPairing(user: windows.system.User?, controllerProviderId: String): Unit = memScoped {
            val h1 = hstringOf(controllerProviderId)
            checkHresult(abiILegacyGipGameControllerProviderStatics_9(factory("Windows.Gaming.Input.Preview.LegacyGipGameControllerProvider", guidOf(0xd40dda17u, 0xb1f4u, 0x499au, 0x874c7095aac15291uL)), user?.ptr, h1))
            Unit
        }
    
        fun isPilot(user: windows.system.User?, controllerProviderId: String): String = memScoped {
            val h1 = hstringOf(controllerProviderId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILegacyGipGameControllerProviderStatics_10(factory("Windows.Gaming.Input.Preview.LegacyGipGameControllerProvider", guidOf(0xd40dda17u, 0xb1f4u, 0x499au, 0x874c7095aac15291uL)), user?.ptr, h1, out.ptr))
            takeHstring(out.value)
        }
    
        fun isCopilot(user: windows.system.User?, controllerProviderId: String): String = memScoped {
            val h1 = hstringOf(controllerProviderId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILegacyGipGameControllerProviderStatics_11(factory("Windows.Gaming.Input.Preview.LegacyGipGameControllerProvider", guidOf(0xd40dda17u, 0xb1f4u, 0x499au, 0x874c7095aac15291uL)), user?.ptr, h1, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object RemappingButtonCategory {
    const val ButtonSettings: Int = 0
    const val AnalogSettings: Int = 1
    const val VibrationSettings: Int = 2
    const val ShareShortPress: Int = 3
    const val ShareShortPressMetaData: Int = 4
    const val ShareShortPressMetaDataDisplay: Int = 5
    const val ShareLongPress: Int = 6
    const val ShareLongPressMetaData: Int = 7
    const val ShareLongPressMetaDataDisplay: Int = 8
    const val ShareDoublePress: Int = 9
    const val ShareDoublePressMetaData: Int = 10
    const val ShareDoublePressMetaDataDisplay: Int = 11
}

