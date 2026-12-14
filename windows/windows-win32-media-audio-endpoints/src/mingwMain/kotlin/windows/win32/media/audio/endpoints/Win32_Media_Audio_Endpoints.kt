@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.media.audio.endpoints

import kotlinx.cinterop.*
import windows.runtime.*

class AUDIO_ENDPOINT_SHARED_CREATE_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var u32Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var u32TSSessionId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var targetEndpointConnectorType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val wfxDeviceFormat: windows.win32.media.audio.WAVEFORMATEX get() = memberAt(12L)
}

val DEVPKEY_AudioEndpointPlugin_FactoryCLSID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x12d83bd7u, 0xcf12u, 0x46beu, 0x8540812710d3021cuL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val DEVPKEY_AudioEndpointPlugin_DataFlow: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x12d83bd7u, 0xcf12u, 0x46beu, 0x8540812710d3021cuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val DEVPKEY_AudioEndpointPlugin_PnPInterface: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x12d83bd7u, 0xcf12u, 0x46beu, 0x8540812710d3021cuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val DEVPKEY_AudioEndpointPlugin2_FactoryCLSID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x12d83bd7u, 0xcf12u, 0x46beu, 0x8540812710d3021cuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val DEVINTERFACE_AUDIOENDPOINTPLUGIN: CValue<GUID> get() = guidOf(0x9f2f7b66u, 0x65acu, 0x4fa6u, 0x8ae4123c78b89313uL)

typealias EndpointConnectorType = Int

const val eHostProcessConnector: Int = 0

const val eOffloadConnector: Int = 1

const val eLoopbackConnector: Int = 2

const val eKeywordDetectorConnector: Int = 3

const val eLoopbackConnectorPostVolume: Int = 4

const val eConnectorCount: Int = 5

private fun abiIAudioEndpointFormatControl_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IAudioEndpointFormatControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ResetToDefault(ResetFlags: UInt): Int = checkHresult(abiIAudioEndpointFormatControl_3(ptr, ResetFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x784cfd40u, 0x9f89u, 0x456eu, 0xa1a6873b006a664euL)
    }
}

interface IAudioEndpointFormatControlImpl {
    fun ResetToDefault(ResetFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x784cfd40u, 0x9f89u, 0x456eu, 0xa1a6873b006a664euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x784cfd40u, 0x9f89u, 0x456eu, 0xa1a6873b006a664euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IAudioEndpointFormatControlImpl).ResetToDefault(a0) } },
            ))
        }
    }
}

private fun abiIAudioEndpointLastBufferControl_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioEndpointLastBufferControl_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

open class IAudioEndpointLastBufferControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsLastBufferControlSupported(): Int = abiIAudioEndpointLastBufferControl_3(ptr)
    fun ReleaseOutputDataPointerForLastBuffer(pConnectionProperty: CPointer<*>?): Unit = abiIAudioEndpointLastBufferControl_4(ptr, pConnectionProperty)
    fun ReleaseOutputDataPointerForLastBuffer(pConnectionProperty: CValuesRef<*>?): Unit = memScoped { ReleaseOutputDataPointerForLastBuffer(pConnectionProperty?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8520dd3u, 0x8f9du, 0x4437u, 0x986162f584c33dd6uL)
    }
}

interface IAudioEndpointLastBufferControlImpl {
    fun IsLastBufferControlSupported(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8520dd3u, 0x8f9du, 0x4437u, 0x986162f584c33dd6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf8520dd3u, 0x8f9du, 0x4437u, 0x986162f584c33dd6uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IAudioEndpointLastBufferControlImpl).IsLastBufferControlSupported() } },
                null,
            ))
        }
    }
}

private fun abiIAudioEndpointOffloadStreamMeter_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointOffloadStreamMeter_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IAudioEndpointOffloadStreamMeter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetMeterChannelCount(pu32ChannelCount: CPointer<*>?): Int = checkHresult(abiIAudioEndpointOffloadStreamMeter_3(ptr, pu32ChannelCount))
    fun GetMeterChannelCount(pu32ChannelCount: CValuesRef<*>?): Int = memScoped { GetMeterChannelCount(pu32ChannelCount?.getPointer(this)) }
    fun GetMeteringData(u32ChannelCount: UInt, pf32PeakValues: CPointer<*>?): Int = checkHresult(abiIAudioEndpointOffloadStreamMeter_4(ptr, u32ChannelCount, pf32PeakValues))
    fun GetMeteringData(u32ChannelCount: UInt, pf32PeakValues: CValuesRef<*>?): Int = memScoped { GetMeteringData(u32ChannelCount, pf32PeakValues?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1546dceu, 0x9dd1u, 0x418bu, 0x9ab2348ced161c86uL)
    }
}

interface IAudioEndpointOffloadStreamMeterImpl {
    fun GetMeterChannelCount(pu32ChannelCount: COpaquePointer?): Int
    fun GetMeteringData(u32ChannelCount: UInt, pf32PeakValues: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1546dceu, 0x9dd1u, 0x418bu, 0x9ab2348ced161c86uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe1546dceu, 0x9dd1u, 0x418bu, 0x9ab2348ced161c86uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointOffloadStreamMeterImpl).GetMeterChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointOffloadStreamMeterImpl).GetMeteringData(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioEndpointOffloadStreamMute_3(self: COpaquePointer?, a0: UByte): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAudioEndpointOffloadStreamMute_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioEndpointOffloadStreamMute(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetMute(bMuted: UByte): Int = checkHresult(abiIAudioEndpointOffloadStreamMute_3(ptr, bMuted))
    fun GetMute(pbMuted: CPointer<*>?): Int = checkHresult(abiIAudioEndpointOffloadStreamMute_4(ptr, pbMuted))
    fun GetMute(pbMuted: CValuesRef<*>?): Int = memScoped { GetMute(pbMuted?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfe21355u, 0x5ec2u, 0x40e0u, 0x8d6b710ac3c00249uL)
    }
}

interface IAudioEndpointOffloadStreamMuteImpl {
    fun SetMute(bMuted: UByte): Int
    fun GetMute(pbMuted: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfe21355u, 0x5ec2u, 0x40e0u, 0x8d6b710ac3c00249uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xdfe21355u, 0x5ec2u, 0x40e0u, 0x8d6b710ac3c00249uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UByte -> implemented(self) { (it as IAudioEndpointOffloadStreamMuteImpl).SetMute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointOffloadStreamMuteImpl).GetMute(a0) } },
            ))
        }
    }
}

private fun abiIAudioEndpointOffloadStreamVolume_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointOffloadStreamVolume_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, address(a3))

private fun abiIAudioEndpointOffloadStreamVolume_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IAudioEndpointOffloadStreamVolume(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetVolumeChannelCount(pu32ChannelCount: CPointer<*>?): Int = checkHresult(abiIAudioEndpointOffloadStreamVolume_3(ptr, pu32ChannelCount))
    fun GetVolumeChannelCount(pu32ChannelCount: CValuesRef<*>?): Int = memScoped { GetVolumeChannelCount(pu32ChannelCount?.getPointer(this)) }
    fun SetChannelVolumes(u32ChannelCount: UInt, pf32Volumes: CPointer<*>?, u32CurveType: Int, pCurveDuration: CPointer<*>?): Int = checkHresult(abiIAudioEndpointOffloadStreamVolume_4(ptr, u32ChannelCount, pf32Volumes, u32CurveType, pCurveDuration))
    fun SetChannelVolumes(u32ChannelCount: UInt, pf32Volumes: CValuesRef<*>?, u32CurveType: Int, pCurveDuration: CValuesRef<*>?): Int = memScoped { SetChannelVolumes(u32ChannelCount, pf32Volumes?.getPointer(this), u32CurveType, pCurveDuration?.getPointer(this)) }
    fun GetChannelVolumes(u32ChannelCount: UInt, pf32Volumes: CPointer<*>?): Int = checkHresult(abiIAudioEndpointOffloadStreamVolume_5(ptr, u32ChannelCount, pf32Volumes))
    fun GetChannelVolumes(u32ChannelCount: UInt, pf32Volumes: CValuesRef<*>?): Int = memScoped { GetChannelVolumes(u32ChannelCount, pf32Volumes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64f1dd49u, 0x71cau, 0x4281u, 0x86723a9eddd1d0b6uL)
    }
}

interface IAudioEndpointOffloadStreamVolumeImpl {
    fun GetVolumeChannelCount(pu32ChannelCount: COpaquePointer?): Int
    fun SetChannelVolumes(u32ChannelCount: UInt, pf32Volumes: COpaquePointer?, u32CurveType: Int, pCurveDuration: COpaquePointer?): Int
    fun GetChannelVolumes(u32ChannelCount: UInt, pf32Volumes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64f1dd49u, 0x71cau, 0x4281u, 0x86723a9eddd1d0b6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x64f1dd49u, 0x71cau, 0x4281u, 0x86723a9eddd1d0b6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointOffloadStreamVolumeImpl).GetVolumeChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IAudioEndpointOffloadStreamVolumeImpl).SetChannelVolumes(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointOffloadStreamVolumeImpl).GetChannelVolumes(a0, a1) } },
            ))
        }
    }
}

private fun abiIAudioEndpointVolume_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointVolume_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointVolume_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointVolume_6(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAudioEndpointVolume_7(self: COpaquePointer?, a0: Float, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAudioEndpointVolume_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointVolume_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointVolume_10(self: COpaquePointer?, a0: UInt, a1: Float, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Float, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIAudioEndpointVolume_11(self: COpaquePointer?, a0: UInt, a1: Float, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Float, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIAudioEndpointVolume_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioEndpointVolume_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioEndpointVolume_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAudioEndpointVolume_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointVolume_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioEndpointVolume_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointVolume_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointVolume_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEndpointVolume_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAudioEndpointVolume(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterControlChangeNotify(pNotify: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_3(ptr, pNotify))
    fun RegisterControlChangeNotify(pNotify: CValuesRef<*>?): Int = memScoped { RegisterControlChangeNotify(pNotify?.getPointer(this)) }
    fun UnregisterControlChangeNotify(pNotify: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_4(ptr, pNotify))
    fun UnregisterControlChangeNotify(pNotify: CValuesRef<*>?): Int = memScoped { UnregisterControlChangeNotify(pNotify?.getPointer(this)) }
    fun GetChannelCount(pnChannelCount: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_5(ptr, pnChannelCount))
    fun GetChannelCount(pnChannelCount: CValuesRef<*>?): Int = memScoped { GetChannelCount(pnChannelCount?.getPointer(this)) }
    fun SetMasterVolumeLevel(fLevelDB: Float, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_6(ptr, fLevelDB, pguidEventContext))
    fun SetMasterVolumeLevel(fLevelDB: Float, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetMasterVolumeLevel(fLevelDB, pguidEventContext?.getPointer(this)) }
    fun SetMasterVolumeLevelScalar(fLevel: Float, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_7(ptr, fLevel, pguidEventContext))
    fun SetMasterVolumeLevelScalar(fLevel: Float, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetMasterVolumeLevelScalar(fLevel, pguidEventContext?.getPointer(this)) }
    fun GetMasterVolumeLevel(pfLevelDB: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_8(ptr, pfLevelDB))
    fun GetMasterVolumeLevel(pfLevelDB: CValuesRef<*>?): Int = memScoped { GetMasterVolumeLevel(pfLevelDB?.getPointer(this)) }
    fun GetMasterVolumeLevelScalar(pfLevel: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_9(ptr, pfLevel))
    fun GetMasterVolumeLevelScalar(pfLevel: CValuesRef<*>?): Int = memScoped { GetMasterVolumeLevelScalar(pfLevel?.getPointer(this)) }
    fun SetChannelVolumeLevel(nChannel: UInt, fLevelDB: Float, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_10(ptr, nChannel, fLevelDB, pguidEventContext))
    fun SetChannelVolumeLevel(nChannel: UInt, fLevelDB: Float, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetChannelVolumeLevel(nChannel, fLevelDB, pguidEventContext?.getPointer(this)) }
    fun SetChannelVolumeLevelScalar(nChannel: UInt, fLevel: Float, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_11(ptr, nChannel, fLevel, pguidEventContext))
    fun SetChannelVolumeLevelScalar(nChannel: UInt, fLevel: Float, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetChannelVolumeLevelScalar(nChannel, fLevel, pguidEventContext?.getPointer(this)) }
    fun GetChannelVolumeLevel(nChannel: UInt, pfLevelDB: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_12(ptr, nChannel, pfLevelDB))
    fun GetChannelVolumeLevel(nChannel: UInt, pfLevelDB: CValuesRef<*>?): Int = memScoped { GetChannelVolumeLevel(nChannel, pfLevelDB?.getPointer(this)) }
    fun GetChannelVolumeLevelScalar(nChannel: UInt, pfLevel: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_13(ptr, nChannel, pfLevel))
    fun GetChannelVolumeLevelScalar(nChannel: UInt, pfLevel: CValuesRef<*>?): Int = memScoped { GetChannelVolumeLevelScalar(nChannel, pfLevel?.getPointer(this)) }
    fun SetMute(bMute: Int, pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_14(ptr, bMute, pguidEventContext))
    fun SetMute(bMute: Int, pguidEventContext: CValuesRef<*>?): Int = memScoped { SetMute(bMute, pguidEventContext?.getPointer(this)) }
    fun GetMute(pbMute: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_15(ptr, pbMute))
    fun GetMute(pbMute: CValuesRef<*>?): Int = memScoped { GetMute(pbMute?.getPointer(this)) }
    fun GetVolumeStepInfo(pnStep: CPointer<*>?, pnStepCount: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_16(ptr, pnStep, pnStepCount))
    fun GetVolumeStepInfo(pnStep: CValuesRef<*>?, pnStepCount: CValuesRef<*>?): Int = memScoped { GetVolumeStepInfo(pnStep?.getPointer(this), pnStepCount?.getPointer(this)) }
    fun VolumeStepUp(pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_17(ptr, pguidEventContext))
    fun VolumeStepUp(pguidEventContext: CValuesRef<*>?): Int = memScoped { VolumeStepUp(pguidEventContext?.getPointer(this)) }
    fun VolumeStepDown(pguidEventContext: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_18(ptr, pguidEventContext))
    fun VolumeStepDown(pguidEventContext: CValuesRef<*>?): Int = memScoped { VolumeStepDown(pguidEventContext?.getPointer(this)) }
    fun QueryHardwareSupport(pdwHardwareSupportMask: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_19(ptr, pdwHardwareSupportMask))
    fun QueryHardwareSupport(pdwHardwareSupportMask: CValuesRef<*>?): Int = memScoped { QueryHardwareSupport(pdwHardwareSupportMask?.getPointer(this)) }
    fun GetVolumeRange(pflVolumeMindB: CPointer<*>?, pflVolumeMaxdB: CPointer<*>?, pflVolumeIncrementdB: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolume_20(ptr, pflVolumeMindB, pflVolumeMaxdB, pflVolumeIncrementdB))
    fun GetVolumeRange(pflVolumeMindB: CValuesRef<*>?, pflVolumeMaxdB: CValuesRef<*>?, pflVolumeIncrementdB: CValuesRef<*>?): Int = memScoped { GetVolumeRange(pflVolumeMindB?.getPointer(this), pflVolumeMaxdB?.getPointer(this), pflVolumeIncrementdB?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cdf2c82u, 0x841eu, 0x4546u, 0x97220cf74078229auL)
    }
}

interface IAudioEndpointVolumeImpl {
    fun RegisterControlChangeNotify(pNotify: COpaquePointer?): Int
    fun UnregisterControlChangeNotify(pNotify: COpaquePointer?): Int
    fun GetChannelCount(pnChannelCount: COpaquePointer?): Int
    fun SetMasterVolumeLevel(fLevelDB: Float, pguidEventContext: COpaquePointer?): Int
    fun SetMasterVolumeLevelScalar(fLevel: Float, pguidEventContext: COpaquePointer?): Int
    fun GetMasterVolumeLevel(pfLevelDB: COpaquePointer?): Int
    fun GetMasterVolumeLevelScalar(pfLevel: COpaquePointer?): Int
    fun SetChannelVolumeLevel(nChannel: UInt, fLevelDB: Float, pguidEventContext: COpaquePointer?): Int
    fun SetChannelVolumeLevelScalar(nChannel: UInt, fLevel: Float, pguidEventContext: COpaquePointer?): Int
    fun GetChannelVolumeLevel(nChannel: UInt, pfLevelDB: COpaquePointer?): Int
    fun GetChannelVolumeLevelScalar(nChannel: UInt, pfLevel: COpaquePointer?): Int
    fun SetMute(bMute: Int, pguidEventContext: COpaquePointer?): Int
    fun GetMute(pbMute: COpaquePointer?): Int
    fun GetVolumeStepInfo(pnStep: COpaquePointer?, pnStepCount: COpaquePointer?): Int
    fun VolumeStepUp(pguidEventContext: COpaquePointer?): Int
    fun VolumeStepDown(pguidEventContext: COpaquePointer?): Int
    fun QueryHardwareSupport(pdwHardwareSupportMask: COpaquePointer?): Int
    fun GetVolumeRange(pflVolumeMindB: COpaquePointer?, pflVolumeMaxdB: COpaquePointer?, pflVolumeIncrementdB: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cdf2c82u, 0x841eu, 0x4546u, 0x97220cf74078229auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5cdf2c82u, 0x841eu, 0x4546u, 0x97220cf74078229auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).RegisterControlChangeNotify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).UnregisterControlChangeNotify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).SetMasterVolumeLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).SetMasterVolumeLevelScalar(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).GetMasterVolumeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).GetMasterVolumeLevelScalar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).SetChannelVolumeLevel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).SetChannelVolumeLevelScalar(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).GetChannelVolumeLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).GetChannelVolumeLevelScalar(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).SetMute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).GetMute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).GetVolumeStepInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).VolumeStepUp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).VolumeStepDown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).QueryHardwareSupport(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeImpl).GetVolumeRange(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIAudioEndpointVolumeCallback_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioEndpointVolumeCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnNotify(pNotify: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolumeCallback_3(ptr, pNotify))
    fun OnNotify(pNotify: CValuesRef<*>?): Int = memScoped { OnNotify(pNotify?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x657804fau, 0xd6adu, 0x4496u, 0x8a60352752af4f89uL)
    }
}

interface IAudioEndpointVolumeCallbackImpl {
    fun OnNotify(pNotify: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x657804fau, 0xd6adu, 0x4496u, 0x8a60352752af4f89uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x657804fau, 0xd6adu, 0x4496u, 0x8a60352752af4f89uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeCallbackImpl).OnNotify(a0) } },
            ))
        }
    }
}

private fun abiIAudioEndpointVolumeEx_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class IAudioEndpointVolumeEx(ptr: COpaquePointer) : IAudioEndpointVolume(ptr) {
    fun GetVolumeRangeChannel(iChannel: UInt, pflVolumeMindB: CPointer<*>?, pflVolumeMaxdB: CPointer<*>?, pflVolumeIncrementdB: CPointer<*>?): Int = checkHresult(abiIAudioEndpointVolumeEx_21(ptr, iChannel, pflVolumeMindB, pflVolumeMaxdB, pflVolumeIncrementdB))
    fun GetVolumeRangeChannel(iChannel: UInt, pflVolumeMindB: CValuesRef<*>?, pflVolumeMaxdB: CValuesRef<*>?, pflVolumeIncrementdB: CValuesRef<*>?): Int = memScoped { GetVolumeRangeChannel(iChannel, pflVolumeMindB?.getPointer(this), pflVolumeMaxdB?.getPointer(this), pflVolumeIncrementdB?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66e11784u, 0xf695u, 0x4f28u, 0xa505a7080081a78fuL)
    }
}

interface IAudioEndpointVolumeExImpl : IAudioEndpointVolumeImpl {
    fun GetVolumeRangeChannel(iChannel: UInt, pflVolumeMindB: COpaquePointer?, pflVolumeMaxdB: COpaquePointer?, pflVolumeIncrementdB: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66e11784u, 0xf695u, 0x4f28u, 0xa505a7080081a78fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x66e11784u, 0xf695u, 0x4f28u, 0xa505a7080081a78fuL), guidOf(0x5cdf2c82u, 0x841eu, 0x4546u, 0x97220cf74078229auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).RegisterControlChangeNotify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).UnregisterControlChangeNotify(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).GetChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).SetMasterVolumeLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).SetMasterVolumeLevelScalar(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).GetMasterVolumeLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).GetMasterVolumeLevelScalar(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).SetChannelVolumeLevel(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Float, a2: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).SetChannelVolumeLevelScalar(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).GetChannelVolumeLevel(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).GetChannelVolumeLevelScalar(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).SetMute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).GetMute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).GetVolumeStepInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).VolumeStepUp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).VolumeStepDown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).QueryHardwareSupport(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).GetVolumeRange(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IAudioEndpointVolumeExImpl).GetVolumeRangeChannel(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIAudioLfxControl_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAudioLfxControl_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioLfxControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetLocalEffectsState(bEnabled: Int): Int = checkHresult(abiIAudioLfxControl_3(ptr, bEnabled))
    fun GetLocalEffectsState(pbEnabled: CPointer<*>?): Int = checkHresult(abiIAudioLfxControl_4(ptr, pbEnabled))
    fun GetLocalEffectsState(pbEnabled: CValuesRef<*>?): Int = memScoped { GetLocalEffectsState(pbEnabled?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a6922u, 0xd802u, 0x4f83u, 0xbaf6409d9ca11bfeuL)
    }
}

interface IAudioLfxControlImpl {
    fun SetLocalEffectsState(bEnabled: Int): Int
    fun GetLocalEffectsState(pbEnabled: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76a6922u, 0xd802u, 0x4f83u, 0xbaf6409d9ca11bfeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x76a6922u, 0xd802u, 0x4f83u, 0xbaf6409d9ca11bfeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IAudioLfxControlImpl).SetLocalEffectsState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioLfxControlImpl).GetLocalEffectsState(a0) } },
            ))
        }
    }
}

private fun abiIAudioMeterInformation_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioMeterInformation_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioMeterInformation_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIAudioMeterInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAudioMeterInformation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPeakValue(pfPeak: CPointer<*>?): Int = checkHresult(abiIAudioMeterInformation_3(ptr, pfPeak))
    fun GetPeakValue(pfPeak: CValuesRef<*>?): Int = memScoped { GetPeakValue(pfPeak?.getPointer(this)) }
    fun GetMeteringChannelCount(pnChannelCount: CPointer<*>?): Int = checkHresult(abiIAudioMeterInformation_4(ptr, pnChannelCount))
    fun GetMeteringChannelCount(pnChannelCount: CValuesRef<*>?): Int = memScoped { GetMeteringChannelCount(pnChannelCount?.getPointer(this)) }
    fun GetChannelsPeakValues(u32ChannelCount: UInt, afPeakValues: CPointer<*>?): Int = checkHresult(abiIAudioMeterInformation_5(ptr, u32ChannelCount, afPeakValues))
    fun GetChannelsPeakValues(u32ChannelCount: UInt, afPeakValues: CValuesRef<*>?): Int = memScoped { GetChannelsPeakValues(u32ChannelCount, afPeakValues?.getPointer(this)) }
    fun QueryHardwareSupport(pdwHardwareSupportMask: CPointer<*>?): Int = checkHresult(abiIAudioMeterInformation_6(ptr, pdwHardwareSupportMask))
    fun QueryHardwareSupport(pdwHardwareSupportMask: CValuesRef<*>?): Int = memScoped { QueryHardwareSupport(pdwHardwareSupportMask?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc02216f6u, 0x8c67u, 0x4b5bu, 0x9d00d008e73e0064uL)
    }
}

interface IAudioMeterInformationImpl {
    fun GetPeakValue(pfPeak: COpaquePointer?): Int
    fun GetMeteringChannelCount(pnChannelCount: COpaquePointer?): Int
    fun GetChannelsPeakValues(u32ChannelCount: UInt, afPeakValues: COpaquePointer?): Int
    fun QueryHardwareSupport(pdwHardwareSupportMask: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc02216f6u, 0x8c67u, 0x4b5bu, 0x9d00d008e73e0064uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc02216f6u, 0x8c67u, 0x4b5bu, 0x9d00d008e73e0064uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioMeterInformationImpl).GetPeakValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioMeterInformationImpl).GetMeteringChannelCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IAudioMeterInformationImpl).GetChannelsPeakValues(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAudioMeterInformationImpl).QueryHardwareSupport(a0) } },
            ))
        }
    }
}

private fun abiIHardwareAudioEngineBase_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIHardwareAudioEngineBase_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIHardwareAudioEngineBase_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHardwareAudioEngineBase_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIHardwareAudioEngineBase_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IHardwareAudioEngineBase(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAvailableOffloadConnectorCount(_pwstrDeviceId: CPointer<*>?, _uConnectorId: UInt, _pAvailableConnectorInstanceCount: CPointer<*>?): Int = checkHresult(abiIHardwareAudioEngineBase_3(ptr, _pwstrDeviceId, _uConnectorId, _pAvailableConnectorInstanceCount))
    fun GetAvailableOffloadConnectorCount(_pwstrDeviceId: CValuesRef<*>?, _uConnectorId: UInt, _pAvailableConnectorInstanceCount: CValuesRef<*>?): Int = memScoped { GetAvailableOffloadConnectorCount(_pwstrDeviceId?.getPointer(this), _uConnectorId, _pAvailableConnectorInstanceCount?.getPointer(this)) }
    fun GetEngineFormat(pDevice: CPointer<*>?, _bRequestDeviceFormat: Int, _ppwfxFormat: CPointer<*>?): Int = checkHresult(abiIHardwareAudioEngineBase_4(ptr, pDevice, _bRequestDeviceFormat, _ppwfxFormat))
    fun GetEngineFormat(pDevice: CValuesRef<*>?, _bRequestDeviceFormat: Int, _ppwfxFormat: CValuesRef<*>?): Int = memScoped { GetEngineFormat(pDevice?.getPointer(this), _bRequestDeviceFormat, _ppwfxFormat?.getPointer(this)) }
    fun SetEngineDeviceFormat(pDevice: CPointer<*>?, _pwfxFormat: CPointer<*>?): Int = checkHresult(abiIHardwareAudioEngineBase_5(ptr, pDevice, _pwfxFormat))
    fun SetEngineDeviceFormat(pDevice: CValuesRef<*>?, _pwfxFormat: CValuesRef<*>?): Int = memScoped { SetEngineDeviceFormat(pDevice?.getPointer(this), _pwfxFormat?.getPointer(this)) }
    fun SetGfxState(pDevice: CPointer<*>?, _bEnable: Int): Int = checkHresult(abiIHardwareAudioEngineBase_6(ptr, pDevice, _bEnable))
    fun SetGfxState(pDevice: CValuesRef<*>?, _bEnable: Int): Int = memScoped { SetGfxState(pDevice?.getPointer(this), _bEnable) }
    fun GetGfxState(pDevice: CPointer<*>?, _pbEnable: CPointer<*>?): Int = checkHresult(abiIHardwareAudioEngineBase_7(ptr, pDevice, _pbEnable))
    fun GetGfxState(pDevice: CValuesRef<*>?, _pbEnable: CValuesRef<*>?): Int = memScoped { GetGfxState(pDevice?.getPointer(this), _pbEnable?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeddce3e4u, 0xf3c1u, 0x453au, 0xb461223563cbd886uL)
    }
}

interface IHardwareAudioEngineBaseImpl {
    fun GetAvailableOffloadConnectorCount(_pwstrDeviceId: COpaquePointer?, _uConnectorId: UInt, _pAvailableConnectorInstanceCount: COpaquePointer?): Int
    fun GetEngineFormat(pDevice: COpaquePointer?, _bRequestDeviceFormat: Int, _ppwfxFormat: COpaquePointer?): Int
    fun SetEngineDeviceFormat(pDevice: COpaquePointer?, _pwfxFormat: COpaquePointer?): Int
    fun SetGfxState(pDevice: COpaquePointer?, _bEnable: Int): Int
    fun GetGfxState(pDevice: COpaquePointer?, _pbEnable: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeddce3e4u, 0xf3c1u, 0x453au, 0xb461223563cbd886uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeddce3e4u, 0xf3c1u, 0x453au, 0xb461223563cbd886uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IHardwareAudioEngineBaseImpl).GetAvailableOffloadConnectorCount(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IHardwareAudioEngineBaseImpl).GetEngineFormat(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHardwareAudioEngineBaseImpl).SetEngineDeviceFormat(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IHardwareAudioEngineBaseImpl).SetGfxState(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IHardwareAudioEngineBaseImpl).GetGfxState(a0, a1) } },
            ))
        }
    }
}

