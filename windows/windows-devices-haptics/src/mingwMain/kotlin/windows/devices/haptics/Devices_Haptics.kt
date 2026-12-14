@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.haptics

import kotlinx.cinterop.*
import windows.runtime.*

object HapticDeviceType {
    const val None: Int = 0
    const val Generic: Int = 1
    const val Pen: Int = 2
    const val Touchpad: Int = 3
    const val Mouse: Int = 4
}

data class HapticsControllerOverrideToken(val value: Long) {
    fun write(memory: COpaquePointer) {
        fieldAt<LongVar>(memory, 0L).value = value
    }

    companion object {
        fun read(memory: COpaquePointer): HapticsControllerOverrideToken = HapticsControllerOverrideToken(fieldAt<LongVar>(memory, 0L).value)
    }
}

private fun abiIInputHapticsManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputHapticsManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputHapticsManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputHapticsManager_9(self: COpaquePointer?, a0: UShort, a1: UShort, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIInputHapticsManager_10(self: COpaquePointer?, a0: UShort, a1: UShort, a2: Double, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Double, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, address(a3))

private fun abiIInputHapticsManager_11(self: COpaquePointer?, a0: UShort, a1: UShort, a2: Double, a3: Long, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Double, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, address(a4))

private fun abiIInputHapticsManager_12(self: COpaquePointer?, a0: UShort, a1: UShort, a2: Double, a3: Int, a4: Long, a5: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Double, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3, a4, address(a5))

private fun abiIInputHapticsManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputHapticsManager_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIInputHapticsManager_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInputHapticsManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputHapticsManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputHapticsManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInputHapticsManagerStatics_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class InputHapticsManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val threadId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIInputHapticsManager_6(ptr, out.ptr))
        out.value
    }
    val currentHapticsControllerDeviceType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInputHapticsManager_7(ptr, out.ptr))
        out.value
    }
    val currentHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInputHapticsManager_8(ptr, out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }
    fun trySendHapticWaveform(waveform: UShort, waveformFallback: UShort): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInputHapticsManager_9(ptr, waveform, waveformFallback, out.ptr))
        out.value.toInt() != 0
    }
    fun trySendHapticWaveform(waveform: UShort, waveformFallback: UShort, intensity: Double): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInputHapticsManager_10(ptr, waveform, waveformFallback, intensity, out.ptr))
        out.value.toInt() != 0
    }
    fun trySendHapticWaveformForDuration(waveform: UShort, waveformFallback: UShort, intensity: Double, playDuration: windows.foundation.TimeSpan): Boolean = memScoped {
        val s3 = allocArray<LongVar>(1)
        playDuration.write(s3)
        val out = alloc<UByteVar>()
        checkHresult(abiIInputHapticsManager_11(ptr, waveform, waveformFallback, intensity, byValue(s3, 8L), out.ptr))
        out.value.toInt() != 0
    }
    fun trySendHapticWaveformForPlayCount(waveform: UShort, waveformFallback: UShort, intensity: Double, playCount: Int, replayPauseInterval: windows.foundation.TimeSpan): Boolean = memScoped {
        val s4 = allocArray<LongVar>(1)
        replayPauseInterval.write(s4)
        val out = alloc<UByteVar>()
        checkHresult(abiIInputHapticsManager_12(ptr, waveform, waveformFallback, intensity, playCount, byValue(s4, 8L), out.ptr))
        out.value.toInt() != 0
    }
    fun tryStopFeedback(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInputHapticsManager_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun setOverrideHapticsController(deviceType: Int, controller: windows.devices.haptics.SimpleHapticsController?): windows.devices.haptics.HapticsControllerOverrideToken = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIInputHapticsManager_14(ptr, deviceType, controller?.ptr, out))
        windows.devices.haptics.HapticsControllerOverrideToken.read(out)
    }
    fun clearOverrideHapticsController(token: windows.devices.haptics.HapticsControllerOverrideToken): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        token.write(s0)
        checkHresult(abiIInputHapticsManager_15(ptr, byValue(s0, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40e91dfu, 0xbb3au, 0x507cu, 0x9e25a2d2c685b2e5uL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIInputHapticsManagerStatics_6(factory("Windows.Devices.Haptics.InputHapticsManager", guidOf(0x7bb40f77u, 0xe187u, 0x5322u, 0x844eaa58223c281auL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun isHapticDevicePresent(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIInputHapticsManagerStatics_7(factory("Windows.Devices.Haptics.InputHapticsManager", guidOf(0x7bb40f77u, 0xe187u, 0x5322u, 0x844eaa58223c281auL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun getForCurrentThread(): windows.devices.haptics.InputHapticsManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputHapticsManagerStatics_8(factory("Windows.Devices.Haptics.InputHapticsManager", guidOf(0x7bb40f77u, 0xe187u, 0x5322u, 0x844eaa58223c281auL)), out.ptr))
            out.value?.let { windows.devices.haptics.InputHapticsManager(it) }
        }
    
        fun tryGetForThread(ThreadId: UInt): windows.devices.haptics.InputHapticsManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInputHapticsManagerStatics_9(factory("Windows.Devices.Haptics.InputHapticsManager", guidOf(0x7bb40f77u, 0xe187u, 0x5322u, 0x844eaa58223c281auL)), ThreadId, out.ptr))
            out.value?.let { windows.devices.haptics.InputHapticsManager(it) }
        }
    
    }
}

private fun abiIKnownSimpleHapticsControllerWaveformsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownSimpleHapticsControllerWaveformsStatics2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownSimpleHapticsControllerWaveforms(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val click: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics_6(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0x3d577ef7u, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
            out.value
        }
    
        val buzzContinuous: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics_7(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0x3d577ef7u, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
            out.value
        }
    
        val rumbleContinuous: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics_8(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0x3d577ef7u, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
            out.value
        }
    
        val press: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics_9(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0x3d577ef7u, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
            out.value
        }
    
        val release: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics_10(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0x3d577ef7u, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)), out.ptr))
            out.value
        }
    
        val collide: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics3_6(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xae480ce4u, 0x4ab6u, 0x5b2fu, 0xad0bcb52f37d45fbuL)), out.ptr))
            out.value
        }
    
        val align: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics3_7(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xae480ce4u, 0x4ab6u, 0x5b2fu, 0xad0bcb52f37d45fbuL)), out.ptr))
            out.value
        }
    
        val step: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics3_8(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xae480ce4u, 0x4ab6u, 0x5b2fu, 0xad0bcb52f37d45fbuL)), out.ptr))
            out.value
        }
    
        val grow: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics3_9(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xae480ce4u, 0x4ab6u, 0x5b2fu, 0xad0bcb52f37d45fbuL)), out.ptr))
            out.value
        }
    
        val brushContinuous: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics2_6(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xa7d24c27u, 0xb79du, 0x510au, 0xbf79ff6d49173e1duL)), out.ptr))
            out.value
        }
    
        val chiselMarkerContinuous: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics2_7(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xa7d24c27u, 0xb79du, 0x510au, 0xbf79ff6d49173e1duL)), out.ptr))
            out.value
        }
    
        val eraserContinuous: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics2_8(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xa7d24c27u, 0xb79du, 0x510au, 0xbf79ff6d49173e1duL)), out.ptr))
            out.value
        }
    
        val error: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics2_9(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xa7d24c27u, 0xb79du, 0x510au, 0xbf79ff6d49173e1duL)), out.ptr))
            out.value
        }
    
        val galaxyPenContinuous: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics2_10(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xa7d24c27u, 0xb79du, 0x510au, 0xbf79ff6d49173e1duL)), out.ptr))
            out.value
        }
    
        val hover: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics2_11(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xa7d24c27u, 0xb79du, 0x510au, 0xbf79ff6d49173e1duL)), out.ptr))
            out.value
        }
    
        val inkContinuous: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics2_12(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xa7d24c27u, 0xb79du, 0x510au, 0xbf79ff6d49173e1duL)), out.ptr))
            out.value
        }
    
        val markerContinuous: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics2_13(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xa7d24c27u, 0xb79du, 0x510au, 0xbf79ff6d49173e1duL)), out.ptr))
            out.value
        }
    
        val pencilContinuous: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics2_14(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xa7d24c27u, 0xb79du, 0x510au, 0xbf79ff6d49173e1duL)), out.ptr))
            out.value
        }
    
        val success: UShort get() = memScoped {
            val out = alloc<UShortVar>()
            checkHresult(abiIKnownSimpleHapticsControllerWaveformsStatics2_15(factory("Windows.Devices.Haptics.KnownSimpleHapticsControllerWaveforms", guidOf(0xa7d24c27u, 0xb79du, 0x510au, 0xbf79ff6d49173e1duL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiISimpleHapticsController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SimpleHapticsControllerFeedback: CValue<GUID> get() = guidOf(0x51f54b04u, 0xbb9du, 0x5c7bu, 0x8f5f67f8caf4b003uL)

private fun abiIVectorView_1_6_6082(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6083(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SimpleHapticsControllerFeedback(ptr: COpaquePointer) : ComVector<windows.devices.haptics.SimpleHapticsControllerFeedback?>(ptr) {
    override operator fun get(index: UInt): windows.devices.haptics.SimpleHapticsControllerFeedback? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6082(ptr, index, out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsControllerFeedback(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6083(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x51f54b04u, 0xbb9du, 0x5c7bu, 0x8f5f67f8caf4b003uL)
    }
}

private fun abiISimpleHapticsController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleHapticsController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleHapticsController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleHapticsController_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleHapticsController_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleHapticsController_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISimpleHapticsController_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleHapticsController_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Double): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Double) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISimpleHapticsController_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiISimpleHapticsController_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Double, a2: Int, a3: Long): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Double, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

class SimpleHapticsController(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISimpleHapticsController_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val supportedFeedback: windows.devices.haptics.IVectorView_SimpleHapticsControllerFeedback? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISimpleHapticsController_7(ptr, out.ptr))
        out.value?.let { windows.devices.haptics.IVectorView_SimpleHapticsControllerFeedback(it) }
    }
    val isIntensitySupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISimpleHapticsController_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPlayCountSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISimpleHapticsController_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPlayDurationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISimpleHapticsController_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isReplayPauseIntervalSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISimpleHapticsController_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun stopFeedback(): Unit = memScoped {
        checkHresult(abiISimpleHapticsController_12(ptr))
        Unit
    }
    fun sendHapticFeedback(feedback: windows.devices.haptics.SimpleHapticsControllerFeedback?): Unit = memScoped {
        checkHresult(abiISimpleHapticsController_13(ptr, feedback?.ptr))
        Unit
    }
    fun sendHapticFeedback(feedback: windows.devices.haptics.SimpleHapticsControllerFeedback?, intensity: Double): Unit = memScoped {
        checkHresult(abiISimpleHapticsController_14(ptr, feedback?.ptr, intensity))
        Unit
    }
    fun sendHapticFeedbackForDuration(feedback: windows.devices.haptics.SimpleHapticsControllerFeedback?, intensity: Double, playDuration: windows.foundation.TimeSpan): Unit = memScoped {
        val s2 = allocArray<LongVar>(1)
        playDuration.write(s2)
        checkHresult(abiISimpleHapticsController_15(ptr, feedback?.ptr, intensity, byValue(s2, 8L)))
        Unit
    }
    fun sendHapticFeedbackForPlayCount(feedback: windows.devices.haptics.SimpleHapticsControllerFeedback?, intensity: Double, playCount: Int, replayPauseInterval: windows.foundation.TimeSpan): Unit = memScoped {
        val s3 = allocArray<LongVar>(1)
        replayPauseInterval.write(s3)
        checkHresult(abiISimpleHapticsController_16(ptr, feedback?.ptr, intensity, playCount, byValue(s3, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d577ef9u, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)
    }
}

private fun abiISimpleHapticsControllerFeedback_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimpleHapticsControllerFeedback_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SimpleHapticsControllerFeedback(ptr: COpaquePointer) : Inspectable(ptr) {
    val waveform: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiISimpleHapticsControllerFeedback_6(ptr, out.ptr))
        out.value
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISimpleHapticsControllerFeedback_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d577ef8u, 0x4ceeu, 0x11e6u, 0xb535001bdc06ab3buL)
    }
}

object VibrationAccessStatus {
    const val Allowed: Int = 0
    const val DeniedByUser: Int = 1
    const val DeniedBySystem: Int = 2
    const val DeniedByEnergySaver: Int = 3
}

private fun abiIVibrationDevice_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVibrationDevice_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_VibrationAccessStatus: CValue<GUID> get() = guidOf(0x76b2611u, 0x5614u, 0x55a5u, 0x9c58f9d17a8f0b79uL)

private fun abiIVibrationDeviceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVibrationDeviceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_VibrationDevice: CValue<GUID> get() = guidOf(0x44193494u, 0xe331u, 0x50cau, 0xbb616a71bd9b01c4uL)

private fun abiIVibrationDeviceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVibrationDeviceStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_VibrationDevice: CValue<GUID> get() = guidOf(0xbda8b138u, 0x7862u, 0x59f3u, 0xbfd95f1cb063df02uL)

private fun abiIVibrationDeviceStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_VibrationDevice(ptr: COpaquePointer) : ComVector<windows.devices.haptics.VibrationDevice?>(ptr) {
    override operator fun get(index: UInt): windows.devices.haptics.VibrationDevice? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6082(ptr, index, out.ptr))
        out.value?.let { windows.devices.haptics.VibrationDevice(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6083(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x485aa8a6u, 0x2d29u, 0x5d34u, 0xb8d9b0c961c17f7fuL)
    }
}

class VibrationDevice(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVibrationDevice_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVibrationDevice_7(ptr, out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x40f21a3eu, 0x8844u, 0x47ffu, 0xb31206185a3844dauL)
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVibrationDeviceStatics_6(factory("Windows.Devices.Haptics.VibrationDevice", guidOf(0x53e2ededu, 0x2290u, 0x4ac9u, 0x8eb31a84122eb71cuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa38b59dbu, 0x4ef1u, 0x5bd2u, 0x89eff1d9f1faca96uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVibrationDeviceStatics_7(factory("Windows.Devices.Haptics.VibrationDevice", guidOf(0x53e2ededu, 0x2290u, 0x4ac9u, 0x8eb31a84122eb71cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.haptics.VibrationDevice? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVibrationDeviceStatics_8(factory("Windows.Devices.Haptics.VibrationDevice", guidOf(0x53e2ededu, 0x2290u, 0x4ac9u, 0x8eb31a84122eb71cuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4e22a135u, 0xf59au, 0x546du, 0x9fcf82deb833d968uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.haptics.VibrationDevice(it) }
                }
            }
        }
    
        suspend fun getDefaultAsync(): windows.devices.haptics.VibrationDevice? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVibrationDeviceStatics_9(factory("Windows.Devices.Haptics.VibrationDevice", guidOf(0x53e2ededu, 0x2290u, 0x4ac9u, 0x8eb31a84122eb71cuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4e22a135u, 0xf59au, 0x546du, 0x9fcf82deb833d968uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.haptics.VibrationDevice(it) }
                }
            }
        }
    
        suspend fun findAllAsync(): windows.devices.haptics.IVectorView_VibrationDevice? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVibrationDeviceStatics_10(factory("Windows.Devices.Haptics.VibrationDevice", guidOf(0x53e2ededu, 0x2290u, 0x4ac9u, 0x8eb31a84122eb71cuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x96f6389u, 0x6757u, 0x56dfu, 0xaf12cfe1d8f23fc1uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.haptics.IVectorView_VibrationDevice(it) }
                }
            }
        }
    
    }
}

