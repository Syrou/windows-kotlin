@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.audio

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAudioDeviceInputNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AudioGraphConnection: CValue<GUID> get() = guidOf(0x8485aed1u, 0x9b0cu, 0x59d2u, 0xa206699bf746c3ffuL)

private fun abiIVectorView_1_6_12039(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_12040(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AudioGraphConnection(ptr: COpaquePointer) : ComVector<windows.media.audio.AudioGraphConnection?>(ptr) {
    override operator fun get(index: UInt): windows.media.audio.AudioGraphConnection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12039(ptr, index, out.ptr))
        out.value?.let { windows.media.audio.AudioGraphConnection(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8485aed1u, 0x9b0cu, 0x59d2u, 0xa206699bf746c3ffuL)
    }
}

private fun abiIAudioInputNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioInputNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioInputNode_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Double) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIAudioInputNode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_IAudioEffectDefinition: CValue<GUID> get() = guidOf(0x2828a982u, 0xd849u, 0x5fc9u, 0x84cef9a4b3b4d341uL)

private fun abiIVector_1_6_12045(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_12046(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IAudioEffectDefinition: CValue<GUID> get() = guidOf(0xde9e6a7fu, 0xd28eu, 0x5ef1u, 0x916aefa880b489d1uL)

class IVectorView_IAudioEffectDefinition(ptr: COpaquePointer) : ComVector<windows.media.effects.IAudioEffectDefinition?>(ptr) {
    override operator fun get(index: UInt): windows.media.effects.IAudioEffectDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12039(ptr, index, out.ptr))
        out.value?.let { windows.media.effects.IAudioEffectDefinition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde9e6a7fu, 0xd28eu, 0x5ef1u, 0x916aefa880b489d1uL)
    }
}

private fun abiIVector_1_8_12047(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_12048(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_12049(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_12050(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_12051(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_12052(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_12053(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_IAudioEffectDefinition(ptr: COpaquePointer) : ComVector<windows.media.effects.IAudioEffectDefinition?>(ptr) {
    override operator fun get(index: UInt): windows.media.effects.IAudioEffectDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_12045(ptr, index, out.ptr))
        out.value?.let { windows.media.effects.IAudioEffectDefinition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_12046(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.audio.IVectorView_IAudioEffectDefinition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_12047(ptr, out.ptr))
        out.value?.let { windows.media.audio.IVectorView_IAudioEffectDefinition(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIVector_1_10_12048(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIVector_1_11_12049(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_12050(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIVector_1_13_12051(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_12052(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_12053(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2828a982u, 0xd849u, 0x5fc9u, 0x84cef9a4b3b4d341uL)
    }
}

private fun abiIAudioNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNode_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAudioNode_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNode_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAudioNode_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioNode_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioNode_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioNode_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNode_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_12065(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioInputNode2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioDeviceInputNode(ptr: COpaquePointer) : Inspectable(ptr) {
    val device: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioDeviceInputNode_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val outgoingConnections: windows.media.audio.IVectorView_AudioGraphConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode_6(query(this@AudioDeviceInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), out.ptr))
        out.value?.let { windows.media.audio.IVectorView_AudioGraphConnection(it) }
    }
    fun addOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_7(query(this@AudioDeviceInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0))
        Unit
    }
    fun addOutgoingConnection(destination: Inspectable?, gain: Double): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_8(query(this@AudioDeviceInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0, gain))
        Unit
    }
    fun removeOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_9(query(this@AudioDeviceInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0))
        Unit
    }
    val effectDefinitions: windows.media.audio.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_6(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.audio.IVector_IAudioEffectDefinition(it) }
    }
    var outgoingGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNode_8(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_7(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), value))
        }
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_9(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    var consumeInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioNode_10(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_11(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), (if (value) 1 else 0).toUByte()))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioNode_12(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAudioNode_13(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIAudioNode_14(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun disableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_15(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun enableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_16(query(this@AudioDeviceInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(query(this@AudioDeviceInputNode.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val emitter: windows.media.audio.AudioNodeEmitter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode2_6(query(this@AudioDeviceInputNode.ptr, guidOf(0x905156b7u, 0xca68u, 0x4c6du, 0xa8bce3ee17fe3fd2uL)), out.ptr))
        out.value?.let { windows.media.audio.AudioNodeEmitter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb01b6be1u, 0x6f4eu, 0x49e2u, 0xac01559d62beb3a9uL)
    }
}

object AudioDeviceNodeCreationStatus {
    const val Success: Int = 0
    const val DeviceNotAvailable: Int = 1
    const val FormatNotSupported: Int = 2
    const val UnknownFailure: Int = 3
    const val AccessDenied: Int = 4
}

private fun abiIAudioDeviceOutputNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeWithListener_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeWithListener_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioDeviceOutputNode(ptr: COpaquePointer) : Inspectable(ptr) {
    val device: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioDeviceOutputNode_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val effectDefinitions: windows.media.audio.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_6(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.audio.IVector_IAudioEffectDefinition(it) }
    }
    var outgoingGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNode_8(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_7(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), value))
        }
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_9(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    var consumeInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioNode_10(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_11(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), (if (value) 1 else 0).toUByte()))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioNode_12(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAudioNode_13(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIAudioNode_14(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun disableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_15(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun enableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_16(query(this@AudioDeviceOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(query(this@AudioDeviceOutputNode.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    var listener: windows.media.audio.AudioNodeListener?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNodeWithListener_7(query(this@AudioDeviceOutputNode.ptr, guidOf(0xe0f907cu, 0x79ffu, 0x4544u, 0x9eeb01257b15105auL)), out.ptr))
        out.value?.let { windows.media.audio.AudioNodeListener(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNodeWithListener_6(query(this@AudioDeviceOutputNode.ptr, guidOf(0xe0f907cu, 0x79ffu, 0x4544u, 0x9eeb01257b15105auL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x362edbffu, 0xff1cu, 0x4434u, 0x9e0fbd2ef522ac82uL)
    }
}

private fun abiIAudioEffectsPackConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffectsPackConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffectsPackConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffectsPackConfigurationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAudioEffectsPackConfigurationStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class AudioEffectsPackConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectsPackConfiguration_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val effectsPackId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectsPackConfiguration_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioEffectsPackConfiguration_8(ptr, out.ptr))
        out.value
    }
    fun onStatusChanged(handler: (windows.media.audio.AudioEffectsPackConfiguration?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x41cdcf69u, 0x8822u, 0x5062u, 0xaf8b68e32ef9884duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.AudioEffectsPackConfiguration(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71d7627du, 0x70c1u, 0x536cu, 0xa8f86f98015a7f06uL)
        fun getForDeviceId(effectsPackId: String, deviceId: String): windows.media.audio.AudioEffectsPackConfiguration? = memScoped {
            val h0 = hstringOf(effectsPackId)
            val h1 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioEffectsPackConfigurationStatics_6(factory("Windows.Media.Audio.AudioEffectsPackConfiguration", guidOf(0x61c20413u, 0x530cu, 0x55ffu, 0xba2b8e68a9b56a04uL)), h0, h1, out.ptr))
            out.value?.let { windows.media.audio.AudioEffectsPackConfiguration(it) }
        }
    
        fun isDeviceIdSupported(effectsPackId: String, deviceId: String): Boolean = memScoped {
            val h0 = hstringOf(effectsPackId)
            val h1 = hstringOf(deviceId)
            val out = alloc<UByteVar>()
            checkHresult(abiIAudioEffectsPackConfigurationStatics_7(factory("Windows.Media.Audio.AudioEffectsPackConfiguration", guidOf(0x61c20413u, 0x530cu, 0x55ffu, 0xba2b8e68a9b56a04uL)), h0, h1, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object AudioEffectsPackStatus {
    const val NotEnabled: Int = 0
    const val Enabled: Int = 1
    const val NotSupported: Int = 2
}

private fun abiIAudioFileInputNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFileInputNode_6(self: COpaquePointer?, a0: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAudioFileInputNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFileInputNode_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

private fun abiIReference_1_6_12079(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_12079(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIAudioFileInputNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFileInputNode_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFileInputNode_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFileInputNode_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_12079(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiIAudioFileInputNode_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFileInputNode_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFileInputNode_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFileInputNode_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioFileInputNode(ptr: COpaquePointer) : Inspectable(ptr) {
    var playbackSpeedFactor: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioFileInputNode_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioFileInputNode_6(ptr, value))
        }
    val position: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAudioFileInputNode_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun seek(position: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        position.write(s0)
        checkHresult(abiIAudioFileInputNode_9(ptr, byValue(s0, 8L)))
        Unit
    }
    var startTime: windows.media.audio.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioFileInputNode_10(ptr, out.ptr))
        out.value?.let { windows.media.audio.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIAudioFileInputNode_11(ptr, q0))
        }
    var endTime: windows.media.audio.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioFileInputNode_12(ptr, out.ptr))
        out.value?.let { windows.media.audio.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIAudioFileInputNode_13(ptr, q0))
        }
    var loopCount: windows.media.audio.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioFileInputNode_14(ptr, out.ptr))
        out.value?.let { windows.media.audio.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIAudioFileInputNode_15(ptr, q0))
        }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAudioFileInputNode_16(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val sourceFile: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioFileInputNode_17(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    fun onFileCompleted(handler: (windows.media.audio.AudioFileInputNode?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0x4481085bu, 0x8b8bu, 0x5520u, 0x9825e9671da2a89fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.AudioFileInputNode(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val outgoingConnections: windows.media.audio.IVectorView_AudioGraphConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode_6(query(this@AudioFileInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), out.ptr))
        out.value?.let { windows.media.audio.IVectorView_AudioGraphConnection(it) }
    }
    fun addOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_7(query(this@AudioFileInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0))
        Unit
    }
    fun addOutgoingConnection(destination: Inspectable?, gain: Double): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_8(query(this@AudioFileInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0, gain))
        Unit
    }
    fun removeOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_9(query(this@AudioFileInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0))
        Unit
    }
    val effectDefinitions: windows.media.audio.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_6(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.audio.IVector_IAudioEffectDefinition(it) }
    }
    var outgoingGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNode_8(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_7(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), value))
        }
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_9(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    var consumeInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioNode_10(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_11(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), (if (value) 1 else 0).toUByte()))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioNode_12(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAudioNode_13(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIAudioNode_14(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun disableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_15(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun enableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_16(query(this@AudioFileInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(query(this@AudioFileInputNode.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val emitter: windows.media.audio.AudioNodeEmitter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode2_6(query(this@AudioFileInputNode.ptr, guidOf(0x905156b7u, 0xca68u, 0x4c6du, 0xa8bce3ee17fe3fd2uL)), out.ptr))
        out.value?.let { windows.media.audio.AudioNodeEmitter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905b67c8u, 0x6f65u, 0x4cd4u, 0x88904694843c276duL)
    }
}

object AudioFileNodeCreationStatus {
    const val Success: Int = 0
    const val FileNotFound: Int = 1
    const val InvalidFileType: Int = 2
    const val FormatNotSupported: Int = 3
    const val UnknownFailure: Int = 4
}

private fun abiIAudioFileOutputNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFileOutputNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_TranscodeFailureReason: CValue<GUID> get() = guidOf(0x2132510u, 0x3899u, 0x5257u, 0xbed9a43e5149d28cuL)

private fun abiIAudioFileOutputNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioFileOutputNode(ptr: COpaquePointer) : Inspectable(ptr) {
    val file: windows.storage.IStorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioFileOutputNode_6(ptr, out.ptr))
        out.value?.let { windows.storage.IStorageFile(it) }
    }
    val fileEncodingProfile: windows.media.mediaproperties.MediaEncodingProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioFileOutputNode_7(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
    }
    suspend fun finalizeAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioFileOutputNode_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc42ae2bfu, 0xe194u, 0x5179u, 0xb8ad03b51c04e1dauL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    val effectDefinitions: windows.media.audio.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_6(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.audio.IVector_IAudioEffectDefinition(it) }
    }
    var outgoingGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNode_8(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_7(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), value))
        }
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_9(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    var consumeInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioNode_10(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_11(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), (if (value) 1 else 0).toUByte()))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioNode_12(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAudioNode_13(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIAudioNode_14(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun disableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_15(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun enableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_16(query(this@AudioFileOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(query(this@AudioFileOutputNode.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50e01980u, 0x5166u, 0x4093u, 0x80f8ada00089e9cfuL)
    }
}

private fun abiIAudioFrameCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioFrameCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val frame: windows.media.AudioFrame? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioFrameCompletedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.AudioFrame(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdc7c829eu, 0x208u, 0x4504u, 0xa5a8f0f268920a65uL)
    }
}

private fun abiIAudioFrameInputNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFrameInputNode_6(self: COpaquePointer?, a0: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAudioFrameInputNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioFrameInputNode_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioFrameInputNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioFrameInputNode(ptr: COpaquePointer) : Inspectable(ptr) {
    var playbackSpeedFactor: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioFrameInputNode_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioFrameInputNode_6(ptr, value))
        }
    fun addFrame(frame: windows.media.AudioFrame?): Unit = memScoped {
        checkHresult(abiIAudioFrameInputNode_8(ptr, frame?.ptr))
        Unit
    }
    fun discardQueuedFrames(): Unit = memScoped {
        checkHresult(abiIAudioFrameInputNode_9(ptr))
        Unit
    }
    val queuedSampleCount: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAudioFrameInputNode_10(ptr, out.ptr))
        out.value
    }
    fun onAudioFrameCompleted(handler: (windows.media.audio.AudioFrameInputNode?, windows.media.audio.AudioFrameCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xad59dcfeu, 0x71b0u, 0x5e16u, 0x99c2cd90644d8ee8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.AudioFrameInputNode(it) }
            val p1 = lent(a1) { windows.media.audio.AudioFrameCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onQuantumStarted(handler: (windows.media.audio.AudioFrameInputNode?, windows.media.audio.FrameInputNodeQuantumStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x4530d121u, 0xbb9au, 0x57feu, 0x922fa98eeedf59afuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.AudioFrameInputNode(it) }
            val p1 = lent(a1) { windows.media.audio.FrameInputNodeQuantumStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val outgoingConnections: windows.media.audio.IVectorView_AudioGraphConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode_6(query(this@AudioFrameInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), out.ptr))
        out.value?.let { windows.media.audio.IVectorView_AudioGraphConnection(it) }
    }
    fun addOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_7(query(this@AudioFrameInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0))
        Unit
    }
    fun addOutgoingConnection(destination: Inspectable?, gain: Double): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_8(query(this@AudioFrameInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0, gain))
        Unit
    }
    fun removeOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_9(query(this@AudioFrameInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0))
        Unit
    }
    val effectDefinitions: windows.media.audio.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_6(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.audio.IVector_IAudioEffectDefinition(it) }
    }
    var outgoingGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNode_8(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_7(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), value))
        }
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_9(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    var consumeInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioNode_10(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_11(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), (if (value) 1 else 0).toUByte()))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioNode_12(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAudioNode_13(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIAudioNode_14(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun disableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_15(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun enableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_16(query(this@AudioFrameInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(query(this@AudioFrameInputNode.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val emitter: windows.media.audio.AudioNodeEmitter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode2_6(query(this@AudioFrameInputNode.ptr, guidOf(0x905156b7u, 0xca68u, 0x4c6du, 0xa8bce3ee17fe3fd2uL)), out.ptr))
        out.value?.let { windows.media.audio.AudioNodeEmitter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b266c7u, 0xfd96u, 0x4ff5u, 0xa3c5d27a9bf44237uL)
    }
}

private fun abiIAudioFrameOutputNode_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioFrameOutputNode(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getFrame(): windows.media.AudioFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioFrameOutputNode_6(ptr, out.ptr))
        out.value?.let { windows.media.AudioFrame(it) }
    }
    val effectDefinitions: windows.media.audio.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_6(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.audio.IVector_IAudioEffectDefinition(it) }
    }
    var outgoingGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNode_8(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_7(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), value))
        }
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_9(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    var consumeInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioNode_10(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_11(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), (if (value) 1 else 0).toUByte()))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioNode_12(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAudioNode_13(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIAudioNode_14(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun disableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_15(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun enableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_16(query(this@AudioFrameOutputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(query(this@AudioFrameOutputNode.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb847371bu, 0x3299u, 0x45f5u, 0x88b3c9d12a3f1cc8uL)
    }
}

private fun abiIAudioGraph_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraph_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_CreateAudioDeviceInputNodeResult: CValue<GUID> get() = guidOf(0x71ab4481u, 0xec4au, 0x5ee9u, 0xa3423a31747829b8uL)

private fun abiIAudioGraph_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAudioGraph_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIAudioGraph_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIAudioGraph_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraph_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_CreateAudioDeviceOutputNodeResult: CValue<GUID> get() = guidOf(0xf810d730u, 0xde15u, 0x58e0u, 0xa5f4c159f73669eduL)

private fun abiIAudioGraph_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_CreateAudioFileInputNodeResult: CValue<GUID> get() = guidOf(0x473b06bfu, 0x387bu, 0x56cau, 0xbee1527480272b0fuL)

private fun abiIAudioGraph_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_CreateAudioFileOutputNodeResult: CValue<GUID> get() = guidOf(0x1164517du, 0xe953u, 0x5415u, 0xa5b34249a969be7buL)

private fun abiIAudioGraph_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioGraph_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAudioGraph_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraph_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioGraph_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioGraph_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioGraph_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioGraph_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraph_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraph_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraph_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraph_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraph_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraph2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAudioGraph2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIAudioGraph2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAudioGraph2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAudioGraph2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_CreateMediaSourceAudioInputNodeResult: CValue<GUID> get() = guidOf(0xc69c20f3u, 0x88fcu, 0x5f3au, 0x95d02816eae45968uL)

private fun abiIAudioGraph3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAudioGraph3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_CreateAudioGraphResult: CValue<GUID> get() = guidOf(0x3e13b431u, 0x65ceu, 0x5bfbu, 0xb0aafac8df958b95uL)

private fun abiIAudioGraphStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AudioGraph(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createFrameInputNode(): windows.media.audio.AudioFrameInputNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph_6(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioFrameInputNode(it) }
    }
    fun createFrameInputNode(encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?): windows.media.audio.AudioFrameInputNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph_7(ptr, encodingProperties?.ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioFrameInputNode(it) }
    }
    suspend fun createDeviceInputNodeAsync(category: Int): windows.media.audio.CreateAudioDeviceInputNodeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph_8(ptr, category, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6cc56450u, 0xe4e8u, 0x59c9u, 0x83d863e46eacb20buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateAudioDeviceInputNodeResult(it) }
            }
        }
    }
    suspend fun createDeviceInputNodeAsync(category: Int, encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?): windows.media.audio.CreateAudioDeviceInputNodeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph_9(ptr, category, encodingProperties?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6cc56450u, 0xe4e8u, 0x59c9u, 0x83d863e46eacb20buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateAudioDeviceInputNodeResult(it) }
            }
        }
    }
    suspend fun createDeviceInputNodeAsync(category: Int, encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?, device: windows.devices.enumeration.DeviceInformation?): windows.media.audio.CreateAudioDeviceInputNodeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph_10(ptr, category, encodingProperties?.ptr, device?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6cc56450u, 0xe4e8u, 0x59c9u, 0x83d863e46eacb20buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateAudioDeviceInputNodeResult(it) }
            }
        }
    }
    fun createFrameOutputNode(): windows.media.audio.AudioFrameOutputNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph_11(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioFrameOutputNode(it) }
    }
    fun createFrameOutputNode(encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?): windows.media.audio.AudioFrameOutputNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph_12(ptr, encodingProperties?.ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioFrameOutputNode(it) }
    }
    suspend fun createDeviceOutputNodeAsync(): windows.media.audio.CreateAudioDeviceOutputNodeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xedbc9b59u, 0x7caeu, 0x513fu, 0xb0dc17666d37ba77uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateAudioDeviceOutputNodeResult(it) }
            }
        }
    }
    suspend fun createFileInputNodeAsync(file: Inspectable?): windows.media.audio.CreateAudioFileInputNodeResult? {
        val operation = memScoped {
            val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph_14(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x504d1efdu, 0xc11cu, 0x506eu, 0xb8c9af17c771efb5uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateAudioFileInputNodeResult(it) }
            }
        }
    }
    suspend fun createFileOutputNodeAsync(file: Inspectable?): windows.media.audio.CreateAudioFileOutputNodeResult? {
        val operation = memScoped {
            val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph_15(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa7a95713u, 0xa08fu, 0x5fdfu, 0x89c69627bcf5d80auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateAudioFileOutputNodeResult(it) }
            }
        }
    }
    suspend fun createFileOutputNodeAsync(file: Inspectable?, fileEncodingProfile: windows.media.mediaproperties.MediaEncodingProfile?): windows.media.audio.CreateAudioFileOutputNodeResult? {
        val operation = memScoped {
            val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph_16(ptr, q0, fileEncodingProfile?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa7a95713u, 0xa08fu, 0x5fdfu, 0x89c69627bcf5d80auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateAudioFileOutputNodeResult(it) }
            }
        }
    }
    fun createSubmixNode(): windows.media.audio.AudioSubmixNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph_17(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioSubmixNode(it) }
    }
    fun createSubmixNode(encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?): windows.media.audio.AudioSubmixNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph_18(ptr, encodingProperties?.ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioSubmixNode(it) }
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioGraph_19(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAudioGraph_20(ptr))
        Unit
    }
    fun resetAllNodes(): Unit = memScoped {
        checkHresult(abiIAudioGraph_21(ptr))
        Unit
    }
    fun onQuantumStarted(handler: (windows.media.audio.AudioGraph?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0xe1407134u, 0x9e7u, 0x53deu, 0xb54c8a0659397b88uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.AudioGraph(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onQuantumProcessed(handler: (windows.media.audio.AudioGraph?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0xe1407134u, 0x9e7u, 0x53deu, 0xb54c8a0659397b88uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.AudioGraph(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUnrecoverableErrorOccurred(handler: (windows.media.audio.AudioGraph?, windows.media.audio.AudioGraphUnrecoverableErrorOccurredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0x899670c9u, 0xdd7fu, 0x5f12u, 0x98cb8b17fe80a47fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.AudioGraph(it) }
            val p1 = lent(a1) { windows.media.audio.AudioGraphUnrecoverableErrorOccurredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val completedQuantumCount: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAudioGraph_28(ptr, out.ptr))
        out.value
    }
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph_29(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    val latencyInSamples: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioGraph_30(ptr, out.ptr))
        out.value
    }
    val primaryRenderDevice: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph_31(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    val renderDeviceAudioProcessing: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioGraph_32(ptr, out.ptr))
        out.value
    }
    val samplesPerQuantum: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioGraph_33(ptr, out.ptr))
        out.value
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(query(this@AudioGraph.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    fun createFrameInputNode(encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?, emitter: windows.media.audio.AudioNodeEmitter?): windows.media.audio.AudioFrameInputNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph2_6(query(this@AudioGraph.ptr, guidOf(0x4e4c3bd5u, 0x4fc1u, 0x45f6u, 0xa9473cd38f4fd839uL)), encodingProperties?.ptr, emitter?.ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioFrameInputNode(it) }
    }
    suspend fun createDeviceInputNodeAsync(category: Int, encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?, device: windows.devices.enumeration.DeviceInformation?, emitter: windows.media.audio.AudioNodeEmitter?): windows.media.audio.CreateAudioDeviceInputNodeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph2_7(query(this@AudioGraph.ptr, guidOf(0x4e4c3bd5u, 0x4fc1u, 0x45f6u, 0xa9473cd38f4fd839uL)), category, encodingProperties?.ptr, device?.ptr, emitter?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6cc56450u, 0xe4e8u, 0x59c9u, 0x83d863e46eacb20buL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateAudioDeviceInputNodeResult(it) }
            }
        }
    }
    suspend fun createFileInputNodeAsync(file: Inspectable?, emitter: windows.media.audio.AudioNodeEmitter?): windows.media.audio.CreateAudioFileInputNodeResult? {
        val operation = memScoped {
            val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph2_8(query(this@AudioGraph.ptr, guidOf(0x4e4c3bd5u, 0x4fc1u, 0x45f6u, 0xa9473cd38f4fd839uL)), q0, emitter?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x504d1efdu, 0xc11cu, 0x506eu, 0xb8c9af17c771efb5uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateAudioFileInputNodeResult(it) }
            }
        }
    }
    fun createSubmixNode(encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?, emitter: windows.media.audio.AudioNodeEmitter?): windows.media.audio.AudioSubmixNode? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph2_9(query(this@AudioGraph.ptr, guidOf(0x4e4c3bd5u, 0x4fc1u, 0x45f6u, 0xa9473cd38f4fd839uL)), encodingProperties?.ptr, emitter?.ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioSubmixNode(it) }
    }
    fun createBatchUpdater(): windows.media.audio.AudioGraphBatchUpdater? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraph2_10(query(this@AudioGraph.ptr, guidOf(0x4e4c3bd5u, 0x4fc1u, 0x45f6u, 0xa9473cd38f4fd839uL)), out.ptr))
        out.value?.let { windows.media.audio.AudioGraphBatchUpdater(it) }
    }
    suspend fun createMediaSourceAudioInputNodeAsync(mediaSource: windows.media.core.MediaSource?): windows.media.audio.CreateMediaSourceAudioInputNodeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph3_6(query(this@AudioGraph.ptr, guidOf(0xddcd25aeu, 0x1185u, 0x42a7u, 0x831d6a9b0fc86820uL)), mediaSource?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe471b446u, 0x3a01u, 0x5190u, 0x89c915e740374cfcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateMediaSourceAudioInputNodeResult(it) }
            }
        }
    }
    suspend fun createMediaSourceAudioInputNodeAsync(mediaSource: windows.media.core.MediaSource?, emitter: windows.media.audio.AudioNodeEmitter?): windows.media.audio.CreateMediaSourceAudioInputNodeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioGraph3_7(query(this@AudioGraph.ptr, guidOf(0xddcd25aeu, 0x1185u, 0x42a7u, 0x831d6a9b0fc86820uL)), mediaSource?.ptr, emitter?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe471b446u, 0x3a01u, 0x5190u, 0x89c915e740374cfcuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.CreateMediaSourceAudioInputNodeResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ad46eedu, 0xe48cu, 0x4e14u, 0x96602c4f83e9cdd8uL)
        suspend fun createAsync(settings: windows.media.audio.AudioGraphSettings?): windows.media.audio.CreateAudioGraphResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAudioGraphStatics_6(factory("Windows.Media.Audio.AudioGraph", guidOf(0x76ec3132u, 0xe159u, 0x4ab7u, 0xa82a17beb4b31e94uL)), settings?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4e660bdau, 0xd438u, 0x5741u, 0x8b6685fe72574aabuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.audio.CreateAudioGraphResult(it) }
                }
            }
        }
    
    }
}

class AudioGraphBatchUpdater(ptr: COpaquePointer) : Inspectable(ptr) {
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL)
    }
}

private fun abiIAudioGraphConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphConnection_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class AudioGraphConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    val destination: windows.media.audio.IAudioNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraphConnection_6(ptr, out.ptr))
        out.value?.let { windows.media.audio.IAudioNode(it) }
    }
    var gain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioGraphConnection_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioGraphConnection_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x763070edu, 0xd04eu, 0x4facu, 0xb233600b42edd469uL)
    }
}

object AudioGraphCreationStatus {
    const val Success: Int = 0
    const val DeviceNotAvailable: Int = 1
    const val FormatNotSupported: Int = 2
    const val UnknownFailure: Int = 3
}

private fun abiIAudioGraphSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphSettings_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphSettings_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphSettings_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAudioGraphSettings_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphSettings_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAudioGraphSettings_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphSettings_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAudioGraphSettings_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphSettings_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAudioGraphSettings2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioGraphSettings2_6(self: COpaquePointer?, a0: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAudioGraphSettingsFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class AudioGraphSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(audioRenderCategory: Int) : this(newAudioGraphSettings0(audioRenderCategory))
    var encodingProperties: windows.media.mediaproperties.AudioEncodingProperties?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraphSettings_6(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAudioGraphSettings_7(ptr, value?.ptr))
        }
    var primaryRenderDevice: windows.devices.enumeration.DeviceInformation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioGraphSettings_8(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAudioGraphSettings_9(ptr, value?.ptr))
        }
    var quantumSizeSelectionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioGraphSettings_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioGraphSettings_11(ptr, value))
        }
    var desiredSamplesPerQuantum: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioGraphSettings_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioGraphSettings_13(ptr, value))
        }
    var audioRenderCategory: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioGraphSettings_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioGraphSettings_15(ptr, value))
        }
    var desiredRenderDeviceAudioProcessing: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioGraphSettings_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioGraphSettings_17(ptr, value))
        }
    var maxPlaybackSpeedFactor: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioGraphSettings2_7(query(this@AudioGraphSettings.ptr, guidOf(0x72919787u, 0x4dabu, 0x46e3u, 0xb4c9d8e1a2636062uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioGraphSettings2_6(query(this@AudioGraphSettings.ptr, guidOf(0x72919787u, 0x4dabu, 0x46e3u, 0xb4c9d8e1a2636062uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d59647fu, 0xe6feu, 0x4628u, 0x84f89d8bdba25785uL)
    }
}

private fun newAudioGraphSettings0(audioRenderCategory: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAudioGraphSettingsFactory_6(factory("Windows.Media.Audio.AudioGraphSettings", guidOf(0xa5d91cc6u, 0xc2ebu, 0x4a61u, 0xa2141d66d75f83dauL)), audioRenderCategory, out.ptr))
    out.value!!
}

object AudioGraphUnrecoverableError {
    const val None: Int = 0
    const val AudioDeviceLost: Int = 1
    const val AudioSessionDisconnected: Int = 2
    const val UnknownFailure: Int = 3
}

private fun abiIAudioGraphUnrecoverableErrorOccurredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioGraphUnrecoverableErrorOccurredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val error: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioGraphUnrecoverableErrorOccurredEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc3d9cbe0u, 0x3ff6u, 0x4fb3u, 0xb26250d435c55423uL)
    }
}

private fun abiIAudioNodeEmitter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitter_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAudioNodeEmitter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitter_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAudioNodeEmitter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitter_13(self: COpaquePointer?, a0: Double): Int = method(self, 13).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAudioNodeEmitter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitter_15(self: COpaquePointer?, a0: Double): Int = method(self, 15).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAudioNodeEmitter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitter_17(self: COpaquePointer?, a0: Double): Int = method(self, 17).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAudioNodeEmitter_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitter_19(self: COpaquePointer?, a0: Long): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAudioNodeEmitter_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitter2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitter2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAudioNodeEmitterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

class AudioNodeEmitter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Audio.AudioNodeEmitter"))
    constructor(shape: windows.media.audio.AudioNodeEmitterShape?, decayModel: windows.media.audio.AudioNodeEmitterDecayModel?, settings: UInt) : this(newAudioNodeEmitter0(shape, decayModel, settings))
    var position: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAudioNodeEmitter_6(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIAudioNodeEmitter_7(ptr, byValue(s0, 12L)))
        }
    var direction: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAudioNodeEmitter_8(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIAudioNodeEmitter_9(ptr, byValue(s0, 12L)))
        }
    val shape: windows.media.audio.AudioNodeEmitterShape? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNodeEmitter_10(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioNodeEmitterShape(it) }
    }
    val decayModel: windows.media.audio.AudioNodeEmitterDecayModel? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNodeEmitter_11(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioNodeEmitterDecayModel(it) }
    }
    var gain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeEmitter_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNodeEmitter_13(ptr, value))
        }
    var distanceScale: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeEmitter_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNodeEmitter_15(ptr, value))
        }
    var dopplerScale: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeEmitter_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNodeEmitter_17(ptr, value))
        }
    var dopplerVelocity: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAudioNodeEmitter_18(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIAudioNodeEmitter_19(ptr, byValue(s0, 12L)))
        }
    val isDopplerDisabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioNodeEmitter_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var spatialAudioModel: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioNodeEmitter2_6(query(this@AudioNodeEmitter.ptr, guidOf(0x4ab6eecbu, 0xec29u, 0x47f8u, 0x818cb6b660a5aeb1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNodeEmitter2_7(query(this@AudioNodeEmitter.ptr, guidOf(0x4ab6eecbu, 0xec29u, 0x47f8u, 0x818cb6b660a5aeb1uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3676971du, 0x880au, 0x47b8u, 0xadf71323a9d965beuL)
    }
}

private fun newAudioNodeEmitter0(shape: windows.media.audio.AudioNodeEmitterShape?, decayModel: windows.media.audio.AudioNodeEmitterDecayModel?, settings: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAudioNodeEmitterFactory_6(factory("Windows.Media.Audio.AudioNodeEmitter", guidOf(0xfdc8489au, 0x6ad6u, 0x4ce4u, 0xb7f7a99370df7ee9uL)), shape?.ptr, decayModel?.ptr, settings, out.ptr))
    out.value!!
}

private fun abiIAudioNodeEmitterConeProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitterConeProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitterConeProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioNodeEmitterConeProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val innerAngle: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeEmitterConeProperties_6(ptr, out.ptr))
        out.value
    }
    val outerAngle: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeEmitterConeProperties_7(ptr, out.ptr))
        out.value
    }
    val outerAngleGain: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeEmitterConeProperties_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe99b2ceeu, 0x2cau, 0x4375u, 0x93260c6ae4bcdfb5uL)
    }
}

object AudioNodeEmitterDecayKind {
    const val Natural: Int = 0
    const val Custom: Int = 1
}

private fun abiIAudioNodeEmitterDecayModel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitterDecayModel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitterDecayModel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitterDecayModel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitterDecayModelStatics_6(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: Double, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Double, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

private fun abiIAudioNodeEmitterDecayModelStatics_7(self: COpaquePointer?, a0: Double, a1: Double, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class AudioNodeEmitterDecayModel(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioNodeEmitterDecayModel_6(ptr, out.ptr))
        out.value
    }
    val minGain: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeEmitterDecayModel_7(ptr, out.ptr))
        out.value
    }
    val maxGain: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeEmitterDecayModel_8(ptr, out.ptr))
        out.value
    }
    val naturalProperties: windows.media.audio.AudioNodeEmitterNaturalDecayModelProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNodeEmitterDecayModel_9(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioNodeEmitterNaturalDecayModelProperties(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d1d5af7u, 0xd53u, 0x4fa9u, 0xbd84d5816a86f3ffuL)
        fun createNatural(minGain: Double, maxGain: Double, unityGainDistance: Double, cutoffDistance: Double): windows.media.audio.AudioNodeEmitterDecayModel? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioNodeEmitterDecayModelStatics_6(factory("Windows.Media.Audio.AudioNodeEmitterDecayModel", guidOf(0xc7787ca8u, 0xf178u, 0x462fu, 0xbc818dd5cbe5dae8uL)), minGain, maxGain, unityGainDistance, cutoffDistance, out.ptr))
            out.value?.let { windows.media.audio.AudioNodeEmitterDecayModel(it) }
        }
    
        fun createCustom(minGain: Double, maxGain: Double): windows.media.audio.AudioNodeEmitterDecayModel? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioNodeEmitterDecayModelStatics_7(factory("Windows.Media.Audio.AudioNodeEmitterDecayModel", guidOf(0xc7787ca8u, 0xf178u, 0x462fu, 0xbc818dd5cbe5dae8uL)), minGain, maxGain, out.ptr))
            out.value?.let { windows.media.audio.AudioNodeEmitterDecayModel(it) }
        }
    
    }
}

private fun abiIAudioNodeEmitterNaturalDecayModelProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitterNaturalDecayModelProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioNodeEmitterNaturalDecayModelProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val unityGainDistance: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeEmitterNaturalDecayModelProperties_6(ptr, out.ptr))
        out.value
    }
    val cutoffDistance: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeEmitterNaturalDecayModelProperties_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48934bcfu, 0xcf2cu, 0x4efcu, 0x933175bd22df1f0cuL)
    }
}

object AudioNodeEmitterSettings {
    const val None: Int = 0
    const val DisableDoppler: Int = 1
}

private fun abiIAudioNodeEmitterShape_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitterShape_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeEmitterShapeStatics_6(self: COpaquePointer?, a0: Double, a1: Double, a2: Double, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Double, Double, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIAudioNodeEmitterShapeStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioNodeEmitterShape(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioNodeEmitterShape_6(ptr, out.ptr))
        out.value
    }
    val coneProperties: windows.media.audio.AudioNodeEmitterConeProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNodeEmitterShape_7(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioNodeEmitterConeProperties(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea0311c5u, 0xe73du, 0x44bcu, 0x859c45553bbc4828uL)
        fun createCone(innerAngle: Double, outerAngle: Double, outerAngleGain: Double): windows.media.audio.AudioNodeEmitterShape? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioNodeEmitterShapeStatics_6(factory("Windows.Media.Audio.AudioNodeEmitterShape", guidOf(0x57bb2771u, 0xffa5u, 0x4b86u, 0xa779e264aeb9145fuL)), innerAngle, outerAngle, outerAngleGain, out.ptr))
            out.value?.let { windows.media.audio.AudioNodeEmitterShape(it) }
        }
    
        fun createOmnidirectional(): windows.media.audio.AudioNodeEmitterShape? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioNodeEmitterShapeStatics_7(factory("Windows.Media.Audio.AudioNodeEmitterShape", guidOf(0x57bb2771u, 0xffa5u, 0x4b86u, 0xa779e264aeb9145fuL)), out.ptr))
            out.value?.let { windows.media.audio.AudioNodeEmitterShape(it) }
        }
    
    }
}

object AudioNodeEmitterShapeKind {
    const val Omnidirectional: Int = 0
    const val Cone: Int = 1
}

private fun abiIAudioNodeListener_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeListener_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAudioNodeListener_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeListener_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIAudioNodeListener_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeListener_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAudioNodeListener_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioNodeListener_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class AudioNodeListener(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Audio.AudioNodeListener"))
    var position: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAudioNodeListener_6(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIAudioNodeListener_7(ptr, byValue(s0, 12L)))
        }
    var orientation: windows.foundation.numerics.Quaternion
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAudioNodeListener_8(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIAudioNodeListener_9(ptr, byValue(s0, 16L)))
        }
    var speedOfSound: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNodeListener_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNodeListener_11(ptr, value))
        }
    var dopplerVelocity: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIAudioNodeListener_12(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIAudioNodeListener_13(ptr, byValue(s0, 12L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9722e16u, 0xc0au, 0x41dau, 0xb7556c77835fb1ebuL)
    }
}

private fun abiIAudioPlaybackConnection_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAudioPlaybackConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioPlaybackConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioPlaybackConnection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioPlaybackConnection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AudioPlaybackConnectionOpenResult: CValue<GUID> get() = guidOf(0xf5245f8au, 0x3dd1u, 0x56b2u, 0x829b9888251d689cuL)

private fun abiIAudioPlaybackConnection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioPlaybackConnectionStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioPlaybackConnectionStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AudioPlaybackConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioPlaybackConnection_6(ptr))
        Unit
    }
    suspend fun startAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioPlaybackConnection_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioPlaybackConnection_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioPlaybackConnection_9(ptr, out.ptr))
        out.value
    }
    fun open(): windows.media.audio.AudioPlaybackConnectionOpenResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioPlaybackConnection_10(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioPlaybackConnectionOpenResult(it) }
    }
    suspend fun openAsync(): windows.media.audio.AudioPlaybackConnectionOpenResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioPlaybackConnection_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x56ddb54du, 0xeb8du, 0x5ffbu, 0xa54b8faf918c8031uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.AudioPlaybackConnectionOpenResult(it) }
            }
        }
    }
    fun onStateChanged(handler: (windows.media.audio.AudioPlaybackConnection?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xe389b05u, 0x31a6u, 0x58f1u, 0x9ea40c1e4d70a7b8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.AudioPlaybackConnection(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(query(this@AudioPlaybackConnection.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a4c1deau, 0xcafcu, 0x50e7u, 0x8718ea3f81cbfa51uL)
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioPlaybackConnectionStatics_6(factory("Windows.Media.Audio.AudioPlaybackConnection", guidOf(0xe60963a2u, 0x69e6u, 0x5ffcu, 0x9e13824a85213dafuL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun tryCreateFromId(id: String): windows.media.audio.AudioPlaybackConnection? = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioPlaybackConnectionStatics_7(factory("Windows.Media.Audio.AudioPlaybackConnection", guidOf(0xe60963a2u, 0x69e6u, 0x5ffcu, 0x9e13824a85213dafuL)), h0, out.ptr))
            out.value?.let { windows.media.audio.AudioPlaybackConnection(it) }
        }
    
    }
}

private fun abiIAudioPlaybackConnectionOpenResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioPlaybackConnectionOpenResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AudioPlaybackConnectionOpenResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioPlaybackConnectionOpenResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAudioPlaybackConnectionOpenResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e656aefu, 0x39f9u, 0x5fc9u, 0xa519a5bbfd9fe921uL)
    }
}

object AudioPlaybackConnectionOpenResultStatus {
    const val Success: Int = 0
    const val RequestTimedOut: Int = 1
    const val DeniedBySystem: Int = 2
    const val UnknownFailure: Int = 3
}

object AudioPlaybackConnectionState {
    const val Closed: Int = 0
    const val Opened: Int = 1
}

private fun abiIAudioStateMonitor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioStateMonitorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioStateMonitorStatics_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAudioStateMonitorStatics_8(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIAudioStateMonitorStatics_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIAudioStateMonitorStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioStateMonitorStatics_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAudioStateMonitorStatics_12(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIAudioStateMonitorStatics_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class AudioStateMonitor(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSoundLevelChanged(handler: (windows.media.audio.AudioStateMonitor?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x1333df3fu, 0xc55bu, 0x5a23u, 0x959634657c2a3406uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.AudioStateMonitor(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val soundLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAudioStateMonitor_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d13d136u, 0x199u, 0x4cdcu, 0xb84ee72c2b581eceuL)
        fun createForRenderMonitoring(): windows.media.audio.AudioStateMonitor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioStateMonitorStatics_6(factory("Windows.Media.Audio.AudioStateMonitor", guidOf(0x6374ea4cu, 0x1b3bu, 0x4001u, 0x94d9dd225330fa40uL)), out.ptr))
            out.value?.let { windows.media.audio.AudioStateMonitor(it) }
        }
    
        fun createForRenderMonitoring(category: Int): windows.media.audio.AudioStateMonitor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioStateMonitorStatics_7(factory("Windows.Media.Audio.AudioStateMonitor", guidOf(0x6374ea4cu, 0x1b3bu, 0x4001u, 0x94d9dd225330fa40uL)), category, out.ptr))
            out.value?.let { windows.media.audio.AudioStateMonitor(it) }
        }
    
        fun createForRenderMonitoring(category: Int, role: Int): windows.media.audio.AudioStateMonitor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioStateMonitorStatics_8(factory("Windows.Media.Audio.AudioStateMonitor", guidOf(0x6374ea4cu, 0x1b3bu, 0x4001u, 0x94d9dd225330fa40uL)), category, role, out.ptr))
            out.value?.let { windows.media.audio.AudioStateMonitor(it) }
        }
    
        fun createForRenderMonitoringWithCategoryAndDeviceId(category: Int, deviceId: String): windows.media.audio.AudioStateMonitor? = memScoped {
            val h1 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioStateMonitorStatics_9(factory("Windows.Media.Audio.AudioStateMonitor", guidOf(0x6374ea4cu, 0x1b3bu, 0x4001u, 0x94d9dd225330fa40uL)), category, h1, out.ptr))
            out.value?.let { windows.media.audio.AudioStateMonitor(it) }
        }
    
        fun createForCaptureMonitoring(): windows.media.audio.AudioStateMonitor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioStateMonitorStatics_10(factory("Windows.Media.Audio.AudioStateMonitor", guidOf(0x6374ea4cu, 0x1b3bu, 0x4001u, 0x94d9dd225330fa40uL)), out.ptr))
            out.value?.let { windows.media.audio.AudioStateMonitor(it) }
        }
    
        fun createForCaptureMonitoring(category: Int): windows.media.audio.AudioStateMonitor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioStateMonitorStatics_11(factory("Windows.Media.Audio.AudioStateMonitor", guidOf(0x6374ea4cu, 0x1b3bu, 0x4001u, 0x94d9dd225330fa40uL)), category, out.ptr))
            out.value?.let { windows.media.audio.AudioStateMonitor(it) }
        }
    
        fun createForCaptureMonitoring(category: Int, role: Int): windows.media.audio.AudioStateMonitor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioStateMonitorStatics_12(factory("Windows.Media.Audio.AudioStateMonitor", guidOf(0x6374ea4cu, 0x1b3bu, 0x4001u, 0x94d9dd225330fa40uL)), category, role, out.ptr))
            out.value?.let { windows.media.audio.AudioStateMonitor(it) }
        }
    
        fun createForCaptureMonitoringWithCategoryAndDeviceId(category: Int, deviceId: String): windows.media.audio.AudioStateMonitor? = memScoped {
            val h1 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAudioStateMonitorStatics_13(factory("Windows.Media.Audio.AudioStateMonitor", guidOf(0x6374ea4cu, 0x1b3bu, 0x4001u, 0x94d9dd225330fa40uL)), category, h1, out.ptr))
            out.value?.let { windows.media.audio.AudioStateMonitor(it) }
        }
    
    }
}

class AudioSubmixNode(ptr: COpaquePointer) : Inspectable(ptr) {
    val outgoingConnections: windows.media.audio.IVectorView_AudioGraphConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode_6(ptr, out.ptr))
        out.value?.let { windows.media.audio.IVectorView_AudioGraphConnection(it) }
    }
    fun addOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_7(ptr, q0))
        Unit
    }
    fun addOutgoingConnection(destination: Inspectable?, gain: Double): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_8(ptr, q0, gain))
        Unit
    }
    fun removeOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_9(ptr, q0))
        Unit
    }
    val effectDefinitions: windows.media.audio.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_6(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.audio.IVector_IAudioEffectDefinition(it) }
    }
    var outgoingGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNode_8(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_7(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), value))
        }
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_9(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    var consumeInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioNode_10(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_11(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), (if (value) 1 else 0).toUByte()))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioNode_12(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAudioNode_13(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIAudioNode_14(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun disableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_15(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun enableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_16(query(this@AudioSubmixNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(query(this@AudioSubmixNode.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val emitter: windows.media.audio.AudioNodeEmitter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode2_6(query(this@AudioSubmixNode.ptr, guidOf(0x905156b7u, 0xca68u, 0x4c6du, 0xa8bce3ee17fe3fd2uL)), out.ptr))
        out.value?.let { windows.media.audio.AudioNodeEmitter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)
    }
}

private fun abiICreateAudioDeviceInputNodeResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateAudioDeviceInputNodeResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateAudioDeviceInputNodeResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CreateAudioDeviceInputNodeResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICreateAudioDeviceInputNodeResult_6(ptr, out.ptr))
        out.value
    }
    val deviceInputNode: windows.media.audio.AudioDeviceInputNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICreateAudioDeviceInputNodeResult_7(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioDeviceInputNode(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICreateAudioDeviceInputNodeResult2_6(query(this@CreateAudioDeviceInputNodeResult.ptr, guidOf(0x921c69ceu, 0x3f35u, 0x41c7u, 0x962279f608baedc2uL)), out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16eec7a8u, 0x1ca7u, 0x40efu, 0x91a4d346e0aa1bbauL)
    }
}

private fun abiICreateAudioDeviceOutputNodeResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateAudioDeviceOutputNodeResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateAudioDeviceOutputNodeResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CreateAudioDeviceOutputNodeResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICreateAudioDeviceOutputNodeResult_6(ptr, out.ptr))
        out.value
    }
    val deviceOutputNode: windows.media.audio.AudioDeviceOutputNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICreateAudioDeviceOutputNodeResult_7(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioDeviceOutputNode(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICreateAudioDeviceOutputNodeResult2_6(query(this@CreateAudioDeviceOutputNodeResult.ptr, guidOf(0x4864269fu, 0xbdceu, 0x4ab1u, 0xbd38fbae93aedacauL)), out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf7776d27u, 0x1d9au, 0x47f7u, 0x9cd42859cc1b7bffuL)
    }
}

private fun abiICreateAudioFileInputNodeResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateAudioFileInputNodeResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateAudioFileInputNodeResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CreateAudioFileInputNodeResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICreateAudioFileInputNodeResult_6(ptr, out.ptr))
        out.value
    }
    val fileInputNode: windows.media.audio.AudioFileInputNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICreateAudioFileInputNodeResult_7(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioFileInputNode(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICreateAudioFileInputNodeResult2_6(query(this@CreateAudioFileInputNodeResult.ptr, guidOf(0xf9082020u, 0x3d80u, 0x4fe0u, 0x81c1768fea7ca7e0uL)), out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce83d61cu, 0xe297u, 0x4c50u, 0x9ce71c7a69d6bd09uL)
    }
}

private fun abiICreateAudioFileOutputNodeResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateAudioFileOutputNodeResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateAudioFileOutputNodeResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CreateAudioFileOutputNodeResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICreateAudioFileOutputNodeResult_6(ptr, out.ptr))
        out.value
    }
    val fileOutputNode: windows.media.audio.AudioFileOutputNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICreateAudioFileOutputNodeResult_7(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioFileOutputNode(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICreateAudioFileOutputNodeResult2_6(query(this@CreateAudioFileOutputNodeResult.ptr, guidOf(0x9f01b50du, 0x3318u, 0x47b3u, 0xa60a1b492be7fc0duL)), out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47d6ba7bu, 0xe909u, 0x453fu, 0x866e5540cda734ffuL)
    }
}

private fun abiICreateAudioGraphResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateAudioGraphResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateAudioGraphResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CreateAudioGraphResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICreateAudioGraphResult_6(ptr, out.ptr))
        out.value
    }
    val graph: windows.media.audio.AudioGraph? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICreateAudioGraphResult_7(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioGraph(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICreateAudioGraphResult2_6(query(this@CreateAudioGraphResult.ptr, guidOf(0x6d738dfcu, 0x88c6u, 0x4fcbu, 0xa53485cedd4050a1uL)), out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5453ef7eu, 0x7bdeu, 0x4b76u, 0xbb5d48f79cfc8c0buL)
    }
}

private fun abiICreateMediaSourceAudioInputNodeResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateMediaSourceAudioInputNodeResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICreateMediaSourceAudioInputNodeResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CreateMediaSourceAudioInputNodeResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICreateMediaSourceAudioInputNodeResult_6(ptr, out.ptr))
        out.value
    }
    val node: windows.media.audio.MediaSourceAudioInputNode? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICreateMediaSourceAudioInputNodeResult_7(ptr, out.ptr))
        out.value?.let { windows.media.audio.MediaSourceAudioInputNode(it) }
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICreateMediaSourceAudioInputNodeResult2_6(query(this@CreateMediaSourceAudioInputNodeResult.ptr, guidOf(0x63514ce8u, 0x6a1au, 0x49e3u, 0x97ec28fd5be114e5uL)), out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46a658a3u, 0x53c0u, 0x4d59u, 0x9e51cc1d1044a4c4uL)
    }
}

private fun abiIEchoEffectDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEchoEffectDefinition_6(self: COpaquePointer?, a0: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIEchoEffectDefinition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEchoEffectDefinition_8(self: COpaquePointer?, a0: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIEchoEffectDefinition_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEchoEffectDefinition_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIAudioEffectDefinition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAudioEffectDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEchoEffectDefinitionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class EchoEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(audioGraph: windows.media.audio.AudioGraph?) : this(newEchoEffectDefinition0(audioGraph))
    var wetDryMix: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEchoEffectDefinition_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEchoEffectDefinition_6(ptr, value))
        }
    var feedback: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEchoEffectDefinition_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEchoEffectDefinition_8(ptr, value))
        }
    var delay: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEchoEffectDefinition_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEchoEffectDefinition_10(ptr, value))
        }
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_6(query(this@EchoEffectDefinition.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)), out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_7(query(this@EchoEffectDefinition.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4d3faau, 0x36b8u, 0x4c91u, 0xb9da11f44a8a6610uL)
    }
}

private fun newEchoEffectDefinition0(audioGraph: windows.media.audio.AudioGraph?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEchoEffectDefinitionFactory_6(factory("Windows.Media.Audio.EchoEffectDefinition", guidOf(0xd4e2257u, 0xaaf2u, 0x4e86u, 0xa54cfb79db8f6c12uL)), audioGraph?.ptr, out.ptr))
    out.value!!
}

private fun abiIEqualizerBand_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEqualizerBand_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIEqualizerBand_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEqualizerBand_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIEqualizerBand_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEqualizerBand_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

class EqualizerBand(ptr: COpaquePointer) : Inspectable(ptr) {
    var bandwidth: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEqualizerBand_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEqualizerBand_7(ptr, value))
        }
    var frequencyCenter: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEqualizerBand_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEqualizerBand_9(ptr, value))
        }
    var gain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIEqualizerBand_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIEqualizerBand_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc00a5a6au, 0x262du, 0x4b85u, 0x9bb743280b62ed0cuL)
    }
}

val IID_IVectorView_EqualizerBand: CValue<GUID> get() = guidOf(0x48f26053u, 0xea7du, 0x59e1u, 0x952bfb78af42d2e2uL)

class IVectorView_EqualizerBand(ptr: COpaquePointer) : ComVector<windows.media.audio.EqualizerBand?>(ptr) {
    override operator fun get(index: UInt): windows.media.audio.EqualizerBand? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_12039(ptr, index, out.ptr))
        out.value?.let { windows.media.audio.EqualizerBand(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_12040(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48f26053u, 0xea7du, 0x59e1u, 0x952bfb78af42d2e2uL)
    }
}

private fun abiIEqualizerEffectDefinition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEqualizerEffectDefinitionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class EqualizerEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(audioGraph: windows.media.audio.AudioGraph?) : this(newEqualizerEffectDefinition0(audioGraph))
    val bands: windows.media.audio.IVectorView_EqualizerBand? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEqualizerEffectDefinition_6(ptr, out.ptr))
        out.value?.let { windows.media.audio.IVectorView_EqualizerBand(it) }
    }
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_6(query(this@EqualizerEffectDefinition.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)), out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_7(query(this@EqualizerEffectDefinition.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23f6f1fu, 0x83feu, 0x449au, 0xa822c696442d16b0uL)
    }
}

private fun newEqualizerEffectDefinition0(audioGraph: windows.media.audio.AudioGraph?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEqualizerEffectDefinitionFactory_6(factory("Windows.Media.Audio.EqualizerEffectDefinition", guidOf(0xd2876fc4u, 0xd410u, 0x4eb5u, 0x9e69c9aa1277eaf0uL)), audioGraph?.ptr, out.ptr))
    out.value!!
}

private fun abiIFrameInputNodeQuantumStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameInputNodeQuantumStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requiredSamples: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFrameInputNodeQuantumStartedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d9bd498u, 0xa306u, 0x4f06u, 0xbd9fe9efc8226304uL)
    }
}

class IAudioInputNode(ptr: COpaquePointer) : Inspectable(ptr) {
    val outgoingConnections: windows.media.audio.IVectorView_AudioGraphConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode_6(ptr, out.ptr))
        out.value?.let { windows.media.audio.IVectorView_AudioGraphConnection(it) }
    }
    fun addOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_7(ptr, q0))
        Unit
    }
    fun addOutgoingConnection(destination: Inspectable?, gain: Double): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_8(ptr, q0, gain))
        Unit
    }
    fun removeOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_9(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)
    }
}

class IAudioInputNode2(ptr: COpaquePointer) : Inspectable(ptr) {
    val emitter: windows.media.audio.AudioNodeEmitter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode2_6(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioNodeEmitter(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x905156b7u, 0xca68u, 0x4c6du, 0xa8bce3ee17fe3fd2uL)
    }
}

class IAudioNode(ptr: COpaquePointer) : Inspectable(ptr) {
    val effectDefinitions: windows.media.audio.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_6(ptr, out.ptr))
        out.value?.let { windows.media.audio.IVector_IAudioEffectDefinition(it) }
    }
    var outgoingGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNode_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_7(ptr, value))
        }
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_9(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    var consumeInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioNode_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioNode_12(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAudioNode_13(ptr))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIAudioNode_14(ptr))
        Unit
    }
    fun disableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_15(ptr, q0))
        Unit
    }
    fun enableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_16(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)
    }
}

class IAudioNodeWithListener(ptr: COpaquePointer) : Inspectable(ptr) {
    var listener: windows.media.audio.AudioNodeListener?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNodeWithListener_7(ptr, out.ptr))
        out.value?.let { windows.media.audio.AudioNodeListener(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNodeWithListener_6(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0f907cu, 0x79ffu, 0x4544u, 0x9eeb01257b15105auL)
    }
}

private fun abiILimiterEffectDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILimiterEffectDefinition_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILimiterEffectDefinition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILimiterEffectDefinition_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILimiterEffectDefinitionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LimiterEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(audioGraph: windows.media.audio.AudioGraph?) : this(newLimiterEffectDefinition0(audioGraph))
    var release: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILimiterEffectDefinition_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILimiterEffectDefinition_6(ptr, value))
        }
    var loudness: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILimiterEffectDefinition_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILimiterEffectDefinition_8(ptr, value))
        }
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_6(query(this@LimiterEffectDefinition.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)), out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_7(query(this@LimiterEffectDefinition.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b755d19u, 0x2603u, 0x47bau, 0xbdeb39055e3486dcuL)
    }
}

private fun newLimiterEffectDefinition0(audioGraph: windows.media.audio.AudioGraph?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiILimiterEffectDefinitionFactory_6(factory("Windows.Media.Audio.LimiterEffectDefinition", guidOf(0xecbae6f1u, 0x61ffu, 0x45efu, 0xb8f548659a57c72duL)), audioGraph?.ptr, out.ptr))
    out.value!!
}

private fun abiIMediaSourceAudioInputNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceAudioInputNode_6(self: COpaquePointer?, a0: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIMediaSourceAudioInputNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceAudioInputNode_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIMediaSourceAudioInputNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceAudioInputNode_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceAudioInputNode_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceAudioInputNode_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceAudioInputNode_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceAudioInputNode_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceAudioInputNode_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMediaSourceAudioInputNode_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MediaSourceAudioInputNode(ptr: COpaquePointer) : Inspectable(ptr) {
    var playbackSpeedFactor: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMediaSourceAudioInputNode_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMediaSourceAudioInputNode_6(ptr, value))
        }
    val position: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaSourceAudioInputNode_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    fun seek(position: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        position.write(s0)
        checkHresult(abiIMediaSourceAudioInputNode_9(ptr, byValue(s0, 8L)))
        Unit
    }
    var startTime: windows.media.audio.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSourceAudioInputNode_10(ptr, out.ptr))
        out.value?.let { windows.media.audio.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaSourceAudioInputNode_11(ptr, q0))
        }
    var endTime: windows.media.audio.IReference_TimeSpan?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSourceAudioInputNode_12(ptr, out.ptr))
        out.value?.let { windows.media.audio.IReference_TimeSpan(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)) }
            checkHresult(abiIMediaSourceAudioInputNode_13(ptr, q0))
        }
    var loopCount: windows.media.audio.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSourceAudioInputNode_14(ptr, out.ptr))
        out.value?.let { windows.media.audio.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIMediaSourceAudioInputNode_15(ptr, q0))
        }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMediaSourceAudioInputNode_16(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val mediaSource: windows.media.core.MediaSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMediaSourceAudioInputNode_17(ptr, out.ptr))
        out.value?.let { windows.media.core.MediaSource(it) }
    }
    fun onMediaSourceCompleted(handler: (windows.media.audio.MediaSourceAudioInputNode?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0xb78980bfu, 0x7acfu, 0x5dc8u, 0x9fcd31d6ab2f92f1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.MediaSourceAudioInputNode(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val emitter: windows.media.audio.AudioNodeEmitter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode2_6(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x905156b7u, 0xca68u, 0x4c6du, 0xa8bce3ee17fe3fd2uL)), out.ptr))
        out.value?.let { windows.media.audio.AudioNodeEmitter(it) }
    }
    val outgoingConnections: windows.media.audio.IVectorView_AudioGraphConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioInputNode_6(query(this@MediaSourceAudioInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), out.ptr))
        out.value?.let { windows.media.audio.IVectorView_AudioGraphConnection(it) }
    }
    fun addOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_7(query(this@MediaSourceAudioInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0))
        Unit
    }
    fun addOutgoingConnection(destination: Inspectable?, gain: Double): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_8(query(this@MediaSourceAudioInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0, gain))
        Unit
    }
    fun removeOutgoingConnection(destination: Inspectable?): Unit = memScoped {
        val q0 = destination?.let { query(it.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)) }
        checkHresult(abiIAudioInputNode_9(query(this@MediaSourceAudioInputNode.ptr, guidOf(0xd148005cu, 0x8428u, 0x4784u, 0xb7fda99d468c5d20uL)), q0))
        Unit
    }
    val effectDefinitions: windows.media.audio.IVector_IAudioEffectDefinition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_6(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.audio.IVector_IAudioEffectDefinition(it) }
    }
    var outgoingGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAudioNode_8(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_7(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), value))
        }
    val encodingProperties: windows.media.mediaproperties.AudioEncodingProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioNode_9(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value?.let { windows.media.mediaproperties.AudioEncodingProperties(it) }
    }
    var consumeInput: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAudioNode_10(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAudioNode_11(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), (if (value) 1 else 0).toUByte()))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIAudioNode_12(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAudioNode_13(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIAudioNode_14(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL))))
        Unit
    }
    fun disableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_15(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun enableEffectsByDefinition(definition: Inspectable?): Unit = memScoped {
        val q0 = definition?.let { query(it.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)) }
        checkHresult(abiIAudioNode_16(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x15389d7fu, 0xdbd8u, 0x4819u, 0xbf03668e9357cd6duL)), q0))
        Unit
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_12065(query(this@MediaSourceAudioInputNode.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99d8983bu, 0xa88au, 0x4041u, 0x8e4fddbac0c91fd3uL)
    }
}

object MediaSourceAudioInputNodeCreationStatus {
    const val Success: Int = 0
    const val FormatNotSupported: Int = 1
    const val NetworkError: Int = 2
    const val UnknownFailure: Int = 3
}

object MixedRealitySpatialAudioFormatPolicy {
    const val UseMixedRealityDefaultSpatialAudioFormat: Int = 0
    const val UseDeviceConfigurationDefaultSpatialAudioFormat: Int = 1
}

object QuantumSizeSelectionMode {
    const val SystemDefault: Int = 0
    const val LowestLatency: Int = 1
    const val ClosestToDesired: Int = 2
}

private fun abiIReverbEffectDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_6(self: COpaquePointer?, a0: Double): Int = method(self, 6).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIReverbEffectDefinition_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_18(self: COpaquePointer?, a0: UByte): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_20(self: COpaquePointer?, a0: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_24(self: COpaquePointer?, a0: UByte): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_26(self: COpaquePointer?, a0: UByte): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_28(self: COpaquePointer?, a0: UByte): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_30(self: COpaquePointer?, a0: UByte): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_32(self: COpaquePointer?, a0: UByte): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinition_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_34(self: COpaquePointer?, a0: Double): Int = method(self, 34).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIReverbEffectDefinition_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_36(self: COpaquePointer?, a0: Double): Int = method(self, 36).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIReverbEffectDefinition_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_38(self: COpaquePointer?, a0: Double): Int = method(self, 38).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIReverbEffectDefinition_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_40(self: COpaquePointer?, a0: Double): Int = method(self, 40).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIReverbEffectDefinition_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_42(self: COpaquePointer?, a0: Double): Int = method(self, 42).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIReverbEffectDefinition_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_44(self: COpaquePointer?, a0: Double): Int = method(self, 44).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIReverbEffectDefinition_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_46(self: COpaquePointer?, a0: Double): Int = method(self, 46).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIReverbEffectDefinition_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_48(self: COpaquePointer?, a0: Double): Int = method(self, 48).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIReverbEffectDefinition_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReverbEffectDefinition_50(self: COpaquePointer?, a0: UByte): Int = method(self, 50).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReverbEffectDefinitionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ReverbEffectDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(audioGraph: windows.media.audio.AudioGraph?) : this(newReverbEffectDefinition0(audioGraph))
    var wetDryMix: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReverbEffectDefinition_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_6(ptr, value))
        }
    var reflectionsDelay: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReverbEffectDefinition_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_8(ptr, value))
        }
    var reverbDelay: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_10(ptr, value))
        }
    var rearDelay: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_12(ptr, value))
        }
    var positionLeft: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_14(ptr, value))
        }
    var positionRight: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_16(ptr, value))
        }
    var positionMatrixLeft: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_19(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_18(ptr, value))
        }
    var positionMatrixRight: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_21(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_20(ptr, value))
        }
    var earlyDiffusion: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_23(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_22(ptr, value))
        }
    var lateDiffusion: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_24(ptr, value))
        }
    var lowEQGain: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_26(ptr, value))
        }
    var lowEQCutoff: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_29(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_28(ptr, value))
        }
    var highEQGain: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_31(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_30(ptr, value))
        }
    var highEQCutoff: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_33(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_32(ptr, value))
        }
    var roomFilterFreq: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReverbEffectDefinition_35(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_34(ptr, value))
        }
    var roomFilterMain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReverbEffectDefinition_37(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_36(ptr, value))
        }
    var roomFilterHF: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReverbEffectDefinition_39(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_38(ptr, value))
        }
    var reflectionsGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReverbEffectDefinition_41(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_40(ptr, value))
        }
    var reverbGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReverbEffectDefinition_43(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_42(ptr, value))
        }
    var decayTime: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReverbEffectDefinition_45(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_44(ptr, value))
        }
    var density: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReverbEffectDefinition_47(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_46(ptr, value))
        }
    var roomSize: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReverbEffectDefinition_49(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_48(ptr, value))
        }
    var disableLateField: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReverbEffectDefinition_51(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIReverbEffectDefinition_50(ptr, (if (value) 1 else 0).toUByte()))
        }
    val activatableClassId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_6(query(this@ReverbEffectDefinition.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)), out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAudioEffectDefinition_7(query(this@ReverbEffectDefinition.ptr, guidOf(0xe4d7f974u, 0x7d80u, 0x4f73u, 0x9089e31c9db9c294uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4606aa89u, 0xf563u, 0x4d0au, 0x8f6ef0cddff35d84uL)
    }
}

private fun newReverbEffectDefinition0(audioGraph: windows.media.audio.AudioGraph?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIReverbEffectDefinitionFactory_6(factory("Windows.Media.Audio.ReverbEffectDefinition", guidOf(0xa7d5cbfeu, 0x100bu, 0x4ff0u, 0x9da6dc4e05a759f0uL)), audioGraph?.ptr, out.ptr))
    out.value!!
}

private fun abiISetDefaultSpatialAudioFormatResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SetDefaultSpatialAudioFormatResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISetDefaultSpatialAudioFormatResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c2aa511u, 0x1400u, 0x5e70u, 0x9ea9ae151241e8eauL)
    }
}

object SetDefaultSpatialAudioFormatStatus {
    const val Succeeded: Int = 0
    const val AccessDenied: Int = 1
    const val LicenseExpired: Int = 2
    const val LicenseNotValidForAudioEndpoint: Int = 3
    const val NotSupportedOnAudioEndpoint: Int = 4
    const val UnknownError: Int = 5
}

private fun abiISpatialAudioDeviceConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioDeviceConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioDeviceConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAudioDeviceConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioDeviceConfiguration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SetDefaultSpatialAudioFormatResult: CValue<GUID> get() = guidOf(0x49e3b522u, 0x42d9u, 0x5909u, 0x80f133f9dae69bc1uL)

private fun abiISpatialAudioDeviceConfiguration_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAudioDeviceConfigurationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpatialAudioDeviceConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialAudioDeviceConfiguration_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isSpatialAudioSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialAudioDeviceConfiguration_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isSpatialAudioFormatSupported(subtype: String): Boolean = memScoped {
        val h0 = hstringOf(subtype)
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialAudioDeviceConfiguration_8(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    val activeSpatialAudioFormat: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialAudioDeviceConfiguration_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val defaultSpatialAudioFormat: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialAudioDeviceConfiguration_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun setDefaultSpatialAudioFormatAsync(subtype: String): windows.media.audio.SetDefaultSpatialAudioFormatResult? {
        val operation = memScoped {
            val h0 = hstringOf(subtype)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioDeviceConfiguration_11(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb059d94du, 0xc13u, 0x5e6bu, 0x9cdab3cfa15b5be8uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.audio.SetDefaultSpatialAudioFormatResult(it) }
            }
        }
    }
    fun onConfigurationChanged(handler: (windows.media.audio.SpatialAudioDeviceConfiguration?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x34cb725du, 0xd620u, 0x5c8du, 0x97f6a3ebdff1f964uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.audio.SpatialAudioDeviceConfiguration(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee830034u, 0x61cfu, 0x5749u, 0x9da410f0fe028199uL)
        fun getForDeviceId(deviceId: String): windows.media.audio.SpatialAudioDeviceConfiguration? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioDeviceConfigurationStatics_6(factory("Windows.Media.Audio.SpatialAudioDeviceConfiguration", guidOf(0x3ec37f7bu, 0x936du, 0x4e04u, 0x97282827d9f758c4uL)), h0, out.ptr))
            out.value?.let { windows.media.audio.SpatialAudioDeviceConfiguration(it) }
        }
    
    }
}

private fun abiISpatialAudioFormatConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAudioFormatConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAudioFormatConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioFormatConfiguration_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpatialAudioFormatConfigurationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialAudioFormatConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun reportLicenseChangedAsync(subtype: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(subtype)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioFormatConfiguration_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportConfigurationChangedAsync(subtype: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(subtype)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioFormatConfiguration_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    var mixedRealityExclusiveModePolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialAudioFormatConfiguration_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpatialAudioFormatConfiguration_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32df09a8u, 0x50f0u, 0x5395u, 0x99237d44ca71ed6duL)
        fun getDefault(): windows.media.audio.SpatialAudioFormatConfiguration? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioFormatConfigurationStatics_6(factory("Windows.Media.Audio.SpatialAudioFormatConfiguration", guidOf(0x2b5fef71u, 0x67c9u, 0x4e5fu, 0xa35b41680711f8c7uL)), out.ptr))
            out.value?.let { windows.media.audio.SpatialAudioFormatConfiguration(it) }
        }
    
    }
}

private fun abiISpatialAudioFormatSubtypeStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioFormatSubtypeStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioFormatSubtypeStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioFormatSubtypeStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioFormatSubtypeStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioFormatSubtypeStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAudioFormatSubtypeStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialAudioFormatSubtype(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val windowsSonic: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioFormatSubtypeStatics_6(factory("Windows.Media.Audio.SpatialAudioFormatSubtype", guidOf(0xb3de8a47u, 0x83eeu, 0x4266u, 0xa945bedf507afeeduL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dolbyAtmosForHeadphones: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioFormatSubtypeStatics_7(factory("Windows.Media.Audio.SpatialAudioFormatSubtype", guidOf(0xb3de8a47u, 0x83eeu, 0x4266u, 0xa945bedf507afeeduL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dolbyAtmosForHomeTheater: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioFormatSubtypeStatics_8(factory("Windows.Media.Audio.SpatialAudioFormatSubtype", guidOf(0xb3de8a47u, 0x83eeu, 0x4266u, 0xa945bedf507afeeduL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dolbyAtmosForSpeakers: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioFormatSubtypeStatics_9(factory("Windows.Media.Audio.SpatialAudioFormatSubtype", guidOf(0xb3de8a47u, 0x83eeu, 0x4266u, 0xa945bedf507afeeduL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dTSHeadphoneX: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioFormatSubtypeStatics_10(factory("Windows.Media.Audio.SpatialAudioFormatSubtype", guidOf(0xb3de8a47u, 0x83eeu, 0x4266u, 0xa945bedf507afeeduL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dTSXUltra: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioFormatSubtypeStatics_11(factory("Windows.Media.Audio.SpatialAudioFormatSubtype", guidOf(0xb3de8a47u, 0x83eeu, 0x4266u, 0xa945bedf507afeeduL)), out.ptr))
            takeHstring(out.value)
        }
    
        val dTSXForHomeTheater: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAudioFormatSubtypeStatics2_6(factory("Windows.Media.Audio.SpatialAudioFormatSubtype", guidOf(0x4565e6cbu, 0xd95bu, 0x5621u, 0xb6af0e8849c57c80uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object SpatialAudioModel {
    const val ObjectBased: Int = 0
    const val FoldDown: Int = 1
}

