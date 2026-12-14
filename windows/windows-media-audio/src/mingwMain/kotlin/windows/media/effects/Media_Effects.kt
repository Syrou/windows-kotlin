@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.effects

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAcousticEchoCancellationConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AcousticEchoCancellationConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setEchoCancellationRenderEndpoint(deviceId: String): Unit = memScoped {
        val h0 = hstringOf(deviceId)
        checkHresult(abiIAcousticEchoCancellationConfiguration_6(ptr, h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x587e735bu, 0x175bu, 0x5177u, 0xa4072e33bafe33a5uL)
    }
}

val IID_IVectorView_AudioEffect: CValue<GUID> get() = guidOf(0xcdcbc9e7u, 0x53d8u, 0x5e66u, 0x9e4531d5a23fd01duL)

private fun abiIVectorView_1_6_14112(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_14113(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AudioEffect(ptr: COpaquePointer) : ComVector<windows.media.effects.AudioEffect?>(ptr) {
    override operator fun get(index: UInt): windows.media.effects.AudioEffect? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14112(ptr, index, out.ptr))
        out.value?.let { windows.media.effects.AudioEffect(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14113(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcdcbc9e7u, 0x53d8u, 0x5e66u, 0x9e4531d5a23fd01duL)
    }
}

private fun abiIAudioCaptureEffectsManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioCaptureEffectsManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAudioCaptureEffectsChanged(handler: (windows.media.effects.AudioCaptureEffectsManager?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xa1c5e803u, 0xa275u, 0x5bb1u, 0x9d442ac8ae9ffb89uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.effects.AudioCaptureEffectsManager(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getAudioCaptureEffects(): windows.media.effects.IVectorView_AudioEffect? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioCaptureEffectsManager_8(ptr, out.ptr))
        out.value?.let { windows.media.effects.IVectorView_AudioEffect(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f85c271u, 0x38du, 0x4393u, 0x8298540110608eefuL)
    }
}

private fun abiIAudioEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffect2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffect2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffect2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffect2_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class AudioEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    val audioEffectType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioEffect_6(ptr, out.ptr))
        out.value
    }
    val acousticEchoCancellationConfiguration: windows.media.effects.AcousticEchoCancellationConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffect2_6(query(this@AudioEffect.ptr, guidOf(0x6703cb0u, 0x757eu, 0x5757u, 0x8af06ba58a8b2990uL)), out.ptr))
        out.value?.let { windows.media.effects.AcousticEchoCancellationConfiguration(it) }
    }
    val canSetState: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioEffect2_7(query(this@AudioEffect.ptr, guidOf(0x6703cb0u, 0x757eu, 0x5757u, 0x8af06ba58a8b2990uL)), out.ptr))
        out.value.toInt() != 0
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioEffect2_8(query(this@AudioEffect.ptr, guidOf(0x6703cb0u, 0x757eu, 0x5757u, 0x8af06ba58a8b2990uL)), out.ptr))
        out.value
    }
    fun setState(newState: Int): Unit = memScoped {
        checkHresult(abiIAudioEffect2_9(query(this@AudioEffect.ptr, guidOf(0x6703cb0u, 0x757eu, 0x5757u, 0x8af06ba58a8b2990uL)), newState))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34aafa51u, 0x9207u, 0x4055u, 0xbe936e5734a86ae4uL)
    }
}

private fun abiIAudioEffectDefinition_6_14120(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffectDefinition_7_14121(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffectDefinitionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioEffectDefinitionFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class AudioEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(activatableClassId: String) : this(newAudioEffectDefinition0(activatableClassId))
    constructor(activatableClassId: String, props: Inspectable?) : this(newAudioEffectDefinition1(activatableClassId, props))
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_6_14120(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_7_14121(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)
    }
}

private fun newAudioEffectDefinition0(activatableClassId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(activatableClassId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAudioEffectDefinitionFactory_6(factory("Windows.Media.Effects.AudioEffectDefinition", guidOf(0x8e1da646u, 0xe705u, 0x45edu, 0x8a2bfc4e4f405a97uL)), h0, out.ptr))
    out.value!!
}

private fun newAudioEffectDefinition1(activatableClassId: String, props: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(activatableClassId)
    val q1 = props?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAudioEffectDefinitionFactory_7(factory("Windows.Media.Effects.AudioEffectDefinition", guidOf(0x8e1da646u, 0xe705u, 0x45edu, 0x8a2bfc4e4f405a97uL)), h0, q1, out.ptr))
    out.value!!
}

object AudioEffectState {
    const val Off: Int = 0
    const val On: Int = 1
}

object AudioEffectType {
    const val Other: Int = 0
    const val AcousticEchoCancellation: Int = 1
    const val NoiseSuppression: Int = 2
    const val AutomaticGainControl: Int = 3
    const val BeamForming: Int = 4
    const val ConstantToneRemoval: Int = 5
    const val Equalizer: Int = 6
    const val LoudnessEqualizer: Int = 7
    const val BassBoost: Int = 8
    const val VirtualSurround: Int = 9
    const val VirtualHeadphones: Int = 10
    const val SpeakerFill: Int = 11
    const val RoomCorrection: Int = 12
    const val BassManagement: Int = 13
    const val EnvironmentalEffects: Int = 14
    const val SpeakerProtection: Int = 15
    const val SpeakerCompensation: Int = 16
    const val DynamicRangeCompression: Int = 17
    const val FarFieldBeamForming: Int = 18
    const val DeepNoiseSuppression: Int = 19
}

private fun abiIAudioEffectsManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAudioEffectsManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIAudioEffectsManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIAudioEffectsManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

class AudioEffectsManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun createAudioRenderEffectsManager(deviceId: String, category: Int): windows.media.effects.AudioRenderEffectsManager? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEffectsManagerStatics_6(factory("Windows.Media.Effects.AudioEffectsManager", guidOf(0x66406c04u, 0x86fau, 0x47ccu, 0xa315f489d8c3fe10uL)), h0, category, out.ptr))
            out.value?.let { windows.media.effects.AudioRenderEffectsManager(it) }
        }
    
        fun createAudioRenderEffectsManager(deviceId: String, category: Int, mode: Int): windows.media.effects.AudioRenderEffectsManager? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEffectsManagerStatics_7(factory("Windows.Media.Effects.AudioEffectsManager", guidOf(0x66406c04u, 0x86fau, 0x47ccu, 0xa315f489d8c3fe10uL)), h0, category, mode, out.ptr))
            out.value?.let { windows.media.effects.AudioRenderEffectsManager(it) }
        }
    
        fun createAudioCaptureEffectsManager(deviceId: String, category: Int): windows.media.effects.AudioCaptureEffectsManager? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEffectsManagerStatics_8(factory("Windows.Media.Effects.AudioEffectsManager", guidOf(0x66406c04u, 0x86fau, 0x47ccu, 0xa315f489d8c3fe10uL)), h0, category, out.ptr))
            out.value?.let { windows.media.effects.AudioCaptureEffectsManager(it) }
        }
    
        fun createAudioCaptureEffectsManager(deviceId: String, category: Int, mode: Int): windows.media.effects.AudioCaptureEffectsManager? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEffectsManagerStatics_9(factory("Windows.Media.Effects.AudioEffectsManager", guidOf(0x66406c04u, 0x86fau, 0x47ccu, 0xa315f489d8c3fe10uL)), h0, category, mode, out.ptr))
            out.value?.let { windows.media.effects.AudioCaptureEffectsManager(it) }
        }
    
    }
}

private fun abiIAudioRenderEffectsManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioRenderEffectsManager2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioRenderEffectsManager2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioRenderEffectsManager2_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AudioRenderEffectsManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAudioRenderEffectsChanged(handler: (windows.media.effects.AudioRenderEffectsManager?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x4be29c7eu, 0x449cu, 0x576eu, 0xa7b83a40f2f01dc8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.effects.AudioRenderEffectsManager(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getAudioRenderEffects(): windows.media.effects.IVectorView_AudioEffect? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioRenderEffectsManager_8(ptr, out.ptr))
        out.value?.let { windows.media.effects.IVectorView_AudioEffect(it) }
    }
    val effectsProviderThumbnail: windows.storage.streams.IRandomAccessStreamWithContentType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioRenderEffectsManager2_6(query(this@AudioRenderEffectsManager.ptr, guidOf(0xa844cd09u, 0x5eccu, 0x44b3u, 0xbb4e1db07287139cuL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
    }
    val effectsProviderSettingsLabel: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioRenderEffectsManager2_7(query(this@AudioRenderEffectsManager.ptr, guidOf(0xa844cd09u, 0x5eccu, 0x44b3u, 0xbb4e1db07287139cuL)), out.ptr))
        takeHstring(out.value)
    }
    fun showSettingsUI(): Unit = memScoped {
        checkHresult(abiIAudioRenderEffectsManager2_8(query(this@AudioRenderEffectsManager.ptr, guidOf(0xa844cd09u, 0x5eccu, 0x44b3u, 0xbb4e1db07287139cuL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4dc98966u, 0x8751u, 0x42b2u, 0xbfcb39ca7864bd47uL)
    }
}

val IID_IVectorView_IDirect3DSurface: CValue<GUID> get() = guidOf(0x1a81ec3eu, 0x5afbu, 0x5e10u, 0x92bbc843fec70887uL)

class IVectorView_IDirect3DSurface(ptr: COpaquePointer) : ComVector<windows.graphics.directx.direct3d11.IDirect3DSurface?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.directx.direct3d11.IDirect3DSurface? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14112(ptr, index, out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DSurface(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14113(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a81ec3eu, 0x5afbu, 0x5e10u, 0x92bbc843fec70887uL)
    }
}

private fun abiICompositeVideoFrameContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeVideoFrameContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeVideoFrameContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositeVideoFrameContext_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CompositeVideoFrameContext(ptr: COpaquePointer) : Inspectable(ptr) {
    val surfacesToOverlay: windows.media.effects.IVectorView_IDirect3DSurface? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositeVideoFrameContext_6(ptr, out.ptr))
        out.value?.let { windows.media.effects.IVectorView_IDirect3DSurface(it) }
    }
    val backgroundFrame: windows.media.VideoFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositeVideoFrameContext_7(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }
    val outputFrame: windows.media.VideoFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositeVideoFrameContext_8(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }
    fun getOverlayForSurface(surfaceToOverlay: Inspectable?): windows.media.editing.MediaOverlay? = memScoped {
        val q0 = surfaceToOverlay?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositeVideoFrameContext_9(ptr, q0, out.ptr))
        out.value?.let { windows.media.editing.MediaOverlay(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c30024bu, 0xf514u, 0x4278u, 0xa5f7b9188049d110uL)
    }
}

class IAudioEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_6_14120(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_7_14121(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)
    }
}

private fun abiIBasicAudioEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AudioEncodingProperties: CValue<GUID> get() = guidOf(0x64ac506cu, 0xccd0u, 0x56cbu, 0xb088b1a36e8755dfuL)

class IVectorView_AudioEncodingProperties(ptr: COpaquePointer) : ComVector<windows.media.mediaproperties.AudioEncodingProperties?>(ptr) {
    override operator fun get(index: UInt): windows.media.mediaproperties.AudioEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14112(ptr, index, out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14113(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64ac506cu, 0xccd0u, 0x56cbu, 0xb088b1a36e8755dfuL)
    }
}

private fun abiIBasicAudioEffect_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBasicAudioEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBasicAudioEffect_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBasicAudioEffect_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBasicAudioEffect_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IBasicAudioEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    val useInputFrameForOutput: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBasicAudioEffect_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedEncodingProperties: windows.media.effects.IVectorView_AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBasicAudioEffect_7(ptr, out.ptr))
        out.value?.let { windows.media.effects.IVectorView_AudioEncodingProperties(it) }
    }
    fun setEncodingProperties(encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?): Unit = memScoped {
        checkHresult(abiIBasicAudioEffect_8(ptr, encodingProperties?.ptr))
        Unit
    }
    fun processFrame(context: windows.media.effects.ProcessAudioFrameContext?): Unit = memScoped {
        checkHresult(abiIBasicAudioEffect_9(ptr, context?.ptr))
        Unit
    }
    fun close(reason: Int): Unit = memScoped {
        checkHresult(abiIBasicAudioEffect_10(ptr, reason))
        Unit
    }
    fun discardQueuedFrames(): Unit = memScoped {
        checkHresult(abiIBasicAudioEffect_11(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c062c53u, 0x6bc0u, 0x48b8u, 0xa99a4b41550f1359uL)
    }
}

private fun abiIBasicVideoEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBasicVideoEffect_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBasicVideoEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_VideoEncodingProperties: CValue<GUID> get() = guidOf(0x4c7babau, 0x4d7u, 0x51dbu, 0xa4e35147963ec5ffuL)

class IVectorView_VideoEncodingProperties(ptr: COpaquePointer) : ComVector<windows.media.mediaproperties.VideoEncodingProperties?>(ptr) {
    override operator fun get(index: UInt): windows.media.mediaproperties.VideoEncodingProperties? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14112(ptr, index, out.ptr))
        out.value?.let { windows.media.mediaproperties.VideoEncodingProperties(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14113(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c7babau, 0x4d7u, 0x51dbu, 0xa4e35147963ec5ffuL)
    }
}

private fun abiIBasicVideoEffect_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBasicVideoEffect_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBasicVideoEffect_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBasicVideoEffect_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBasicVideoEffect_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IBasicVideoEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBasicVideoEffect_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedMemoryTypes: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBasicVideoEffect_7(ptr, out.ptr))
        out.value
    }
    val timeIndependent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBasicVideoEffect_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedEncodingProperties: windows.media.effects.IVectorView_VideoEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBasicVideoEffect_9(ptr, out.ptr))
        out.value?.let { windows.media.effects.IVectorView_VideoEncodingProperties(it) }
    }
    fun setEncodingProperties(encodingProperties: windows.media.mediaproperties.VideoEncodingProperties?, device: Inspectable?): Unit = memScoped {
        val q1 = device?.let { query(it.ptr, guidOf(0xa37624abu, 0x8d5fu, 0x4650u, 0x9d3e9eae3d9bc670uL)) }
        checkHresult(abiIBasicVideoEffect_10(ptr, encodingProperties?.ptr, q1))
        Unit
    }
    fun processFrame(context: windows.media.effects.ProcessVideoFrameContext?): Unit = memScoped {
        checkHresult(abiIBasicVideoEffect_11(ptr, context?.ptr))
        Unit
    }
    fun close(reason: Int): Unit = memScoped {
        checkHresult(abiIBasicVideoEffect_12(ptr, reason))
        Unit
    }
    fun discardQueuedFrames(): Unit = memScoped {
        checkHresult(abiIBasicVideoEffect_13(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8262c7efu, 0xb360u, 0x40beu, 0x949b2ff42ff35693uL)
    }
}

private fun abiIVideoCompositor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoCompositor_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVideoCompositor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoCompositor_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVideoCompositor_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVideoCompositor(ptr: COpaquePointer) : Inspectable(ptr) {
    val timeIndependent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVideoCompositor_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun setEncodingProperties(backgroundProperties: windows.media.mediaproperties.VideoEncodingProperties?, device: Inspectable?): Unit = memScoped {
        val q1 = device?.let { query(it.ptr, guidOf(0xa37624abu, 0x8d5fu, 0x4650u, 0x9d3e9eae3d9bc670uL)) }
        checkHresult(abiIVideoCompositor_7(ptr, backgroundProperties?.ptr, q1))
        Unit
    }
    fun compositeFrame(context: windows.media.effects.CompositeVideoFrameContext?): Unit = memScoped {
        checkHresult(abiIVideoCompositor_8(ptr, context?.ptr))
        Unit
    }
    fun close(reason: Int): Unit = memScoped {
        checkHresult(abiIVideoCompositor_9(ptr, reason))
        Unit
    }
    fun discardQueuedFrames(): Unit = memScoped {
        checkHresult(abiIVideoCompositor_10(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8510b43eu, 0x420cu, 0x420fu, 0x96c77c98bba1fc55uL)
    }
}

private fun abiIVideoCompositorDefinition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoCompositorDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVideoCompositorDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoCompositorDefinition_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoCompositorDefinition_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7946b8d0u, 0x2010u, 0x4ae3u, 0x9ab22cef42edd4d2uL)
    }
}

private fun abiIVideoEffectDefinition_6_14157(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoEffectDefinition_7_14158(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVideoEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_6_14157(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_7_14158(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39f38cf0u, 0x8d0fu, 0x4f3eu, 0x84fc2d46a5297943uL)
    }
}

object MediaEffectClosedReason {
    const val Done: Int = 0
    const val UnknownError: Int = 1
    const val UnsupportedEncodingFormat: Int = 2
    const val EffectCurrentlyUnloaded: Int = 3
}

object MediaMemoryTypes {
    const val Gpu: Int = 0
    const val Cpu: Int = 1
    const val GpuAndCpu: Int = 2
}

private fun abiIProcessAudioFrameContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessAudioFrameContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessAudioFrameContext(ptr: COpaquePointer) : Inspectable(ptr) {
    val inputFrame: windows.media.AudioFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessAudioFrameContext_6(ptr, out.ptr))
        out.value?.let { windows.media.AudioFrame(it) }
    }
    val outputFrame: windows.media.AudioFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessAudioFrameContext_7(ptr, out.ptr))
        out.value?.let { windows.media.AudioFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4cd92946u, 0x1222u, 0x4a27u, 0xa586fb3e20273255uL)
    }
}

private fun abiIProcessVideoFrameContext_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessVideoFrameContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessVideoFrameContext(ptr: COpaquePointer) : Inspectable(ptr) {
    val inputFrame: windows.media.VideoFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessVideoFrameContext_6(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }
    val outputFrame: windows.media.VideoFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessVideoFrameContext_7(ptr, out.ptr))
        out.value?.let { windows.media.VideoFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x276f0e2bu, 0x6461u, 0x401eu, 0xba780fdad6114eecuL)
    }
}

private fun abiIVideoCompositorDefinitionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVideoCompositorDefinitionFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class VideoCompositorDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(activatableClassId: String) : this(newVideoCompositorDefinition0(activatableClassId))
    constructor(activatableClassId: String, props: Inspectable?) : this(newVideoCompositorDefinition1(activatableClassId, props))
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoCompositorDefinition_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoCompositorDefinition_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7946b8d0u, 0x2010u, 0x4ae3u, 0x9ab22cef42edd4d2uL)
    }
}

private fun newVideoCompositorDefinition0(activatableClassId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(activatableClassId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVideoCompositorDefinitionFactory_6(factory("Windows.Media.Effects.VideoCompositorDefinition", guidOf(0x4366fd10u, 0x68b8u, 0x4d52u, 0x89b602a968cca899uL)), h0, out.ptr))
    out.value!!
}

private fun newVideoCompositorDefinition1(activatableClassId: String, props: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(activatableClassId)
    val q1 = props?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVideoCompositorDefinitionFactory_7(factory("Windows.Media.Effects.VideoCompositorDefinition", guidOf(0x4366fd10u, 0x68b8u, 0x4d52u, 0x89b602a968cca899uL)), h0, q1, out.ptr))
    out.value!!
}

private fun abiIVideoEffectDefinitionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVideoEffectDefinitionFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class VideoEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(activatableClassId: String) : this(newVideoEffectDefinition0(activatableClassId))
    constructor(activatableClassId: String, props: Inspectable?) : this(newVideoEffectDefinition1(activatableClassId, props))
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_6_14157(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_7_14158(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39f38cf0u, 0x8d0fu, 0x4f3eu, 0x84fc2d46a5297943uL)
    }
}

private fun newVideoEffectDefinition0(activatableClassId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(activatableClassId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVideoEffectDefinitionFactory_6(factory("Windows.Media.Effects.VideoEffectDefinition", guidOf(0x81439b4eu, 0x6e33u, 0x428fu, 0x9d21b5aafef7617cuL)), h0, out.ptr))
    out.value!!
}

private fun newVideoEffectDefinition1(activatableClassId: String, props: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(activatableClassId)
    val q1 = props?.let { query(it.ptr, guidOf(0x8a43ed9fu, 0xf4e6u, 0x4421u, 0xacf91dab2986820cuL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVideoEffectDefinitionFactory_7(factory("Windows.Media.Effects.VideoEffectDefinition", guidOf(0x81439b4eu, 0x6e33u, 0x428fu, 0x9d21b5aafef7617cuL)), h0, q1, out.ptr))
    out.value!!
}

private fun abiIVideoTransformEffectDefinition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformEffectDefinition_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVideoTransformEffectDefinition_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformEffectDefinition_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVideoTransformEffectDefinition_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformEffectDefinition_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVideoTransformEffectDefinition_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformEffectDefinition_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVideoTransformEffectDefinition_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformEffectDefinition_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVideoTransformEffectDefinition_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformEffectDefinition_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVideoTransformEffectDefinition2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VideoTransformEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Effects.VideoTransformEffectDefinition"))
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_6_14157(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoEffectDefinition_7_14158(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    var paddingColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVideoTransformEffectDefinition_6(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIVideoTransformEffectDefinition_7(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), byValue(s0, 4L)))
        }
    var outputSize: windows.foundation.Size
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVideoTransformEffectDefinition_8(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), out))
        windows.foundation.Size.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIVideoTransformEffectDefinition_9(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), byValue(s0, 8L)))
        }
    var cropRectangle: windows.foundation.Rect
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVideoTransformEffectDefinition_10(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), out))
        windows.foundation.Rect.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIVideoTransformEffectDefinition_11(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), byValue(s0, 16L)))
        }
    var rotation: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoTransformEffectDefinition_12(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoTransformEffectDefinition_13(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), value))
        }
    var mirror: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVideoTransformEffectDefinition_14(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoTransformEffectDefinition_15(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), value))
        }
    var processingAlgorithm: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoTransformEffectDefinition_17(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoTransformEffectDefinition_16(query(this@VideoTransformEffectDefinition.ptr, guidOf(0x9664bb6au, 0x1ea6u, 0x4aa6u, 0x8074abe8851ecae2uL)), value))
        }
    val sphericalProjection: windows.media.effects.VideoTransformSphericalProjection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVideoTransformEffectDefinition2_6(query(this@VideoTransformEffectDefinition.ptr, guidOf(0xf0a8089fu, 0x66c8u, 0x4694u, 0x9fd91136abf7444auL)), out.ptr))
        out.value?.let { windows.media.effects.VideoTransformSphericalProjection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39f38cf0u, 0x8d0fu, 0x4f3eu, 0x84fc2d46a5297943uL)
    }
}

private fun abiIVideoTransformSphericalProjection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformSphericalProjection_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVideoTransformSphericalProjection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformSphericalProjection_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVideoTransformSphericalProjection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformSphericalProjection_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVideoTransformSphericalProjection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformSphericalProjection_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIVideoTransformSphericalProjection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVideoTransformSphericalProjection_15(self: COpaquePointer?, a0: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class VideoTransformSphericalProjection(ptr: COpaquePointer) : Inspectable(ptr) {
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVideoTransformSphericalProjection_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVideoTransformSphericalProjection_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var frameFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoTransformSphericalProjection_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoTransformSphericalProjection_9(ptr, value))
        }
    var projectionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVideoTransformSphericalProjection_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoTransformSphericalProjection_11(ptr, value))
        }
    var horizontalFieldOfViewInDegrees: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIVideoTransformSphericalProjection_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVideoTransformSphericalProjection_13(ptr, value))
        }
    var viewOrientation: windows.foundation.numerics.Quaternion
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVideoTransformSphericalProjection_14(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIVideoTransformSphericalProjection_15(ptr, byValue(s0, 16L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf4401f0u, 0x9bf2u, 0x4c39u, 0x9f41e022514a8468uL)
    }
}

