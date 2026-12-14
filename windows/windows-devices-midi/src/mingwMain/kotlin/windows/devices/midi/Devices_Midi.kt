@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.midi

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIMidiMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMidiMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)
    }
}

private fun abiIMidiOutPort_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiOutPort_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiOutPort_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMidiOutPort(ptr: COpaquePointer) : Inspectable(ptr) {
    fun sendMessage(midiMessage: Inspectable?): Unit = memScoped {
        val q0 = midiMessage?.let { query(it.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)) }
        checkHresult(abiIMidiOutPort_6(ptr, q0))
        Unit
    }
    fun sendBuffer(midiData: Inspectable?): Unit = memScoped {
        val q0 = midiData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIMidiOutPort_7(ptr, q0))
        Unit
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiOutPort_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x931d6d9fu, 0x57a2u, 0x4a3au, 0xadb84640886f6693uL)
    }
}

class MidiActiveSensingMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Midi.MidiActiveSensingMessage"))
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)
    }
}

private fun abiIMidiChannelPressureMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiChannelPressureMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiChannelPressureMessageFactory_6(self: COpaquePointer?, a0: UByte, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class MidiChannelPressureMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(channel: UByte, pressure: UByte) : this(newMidiChannelPressureMessage0(channel, pressure))
    val channel: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiChannelPressureMessage_6(ptr, out.ptr))
        out.value
    }
    val pressure: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiChannelPressureMessage_7(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(query(this@MidiChannelPressureMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(query(this@MidiChannelPressureMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(query(this@MidiChannelPressureMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe1fa860u, 0x62b4u, 0x4d52u, 0xa37e92e54d35b909uL)
    }
}

private fun newMidiChannelPressureMessage0(channel: UByte, pressure: UByte): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiChannelPressureMessageFactory_6(factory("Windows.Devices.Midi.MidiChannelPressureMessage", guidOf(0x6218ed2fu, 0x2284u, 0x412au, 0x94cf10fb04842c6cuL)), channel, pressure, out.ptr))
    out.value!!
}

class MidiContinueMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Midi.MidiContinueMessage"))
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)
    }
}

private fun abiIMidiControlChangeMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiControlChangeMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiControlChangeMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiControlChangeMessageFactory_6(self: COpaquePointer?, a0: UByte, a1: UByte, a2: UByte, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

class MidiControlChangeMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(channel: UByte, controller: UByte, controlValue: UByte) : this(newMidiControlChangeMessage0(channel, controller, controlValue))
    val channel: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiControlChangeMessage_6(ptr, out.ptr))
        out.value
    }
    val controller: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiControlChangeMessage_7(ptr, out.ptr))
        out.value
    }
    val controlValue: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiControlChangeMessage_8(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(query(this@MidiControlChangeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(query(this@MidiControlChangeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(query(this@MidiControlChangeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7e15f83u, 0x780du, 0x405fu, 0xb7813e1598c97f40uL)
    }
}

private fun newMidiControlChangeMessage0(channel: UByte, controller: UByte, controlValue: UByte): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiControlChangeMessageFactory_6(factory("Windows.Devices.Midi.MidiControlChangeMessage", guidOf(0x2ab14321u, 0x956cu, 0x46adu, 0x9752f87f55052fe3uL)), channel, controller, controlValue, out.ptr))
    out.value!!
}

private fun abiIMidiInPort_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_6420(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_MidiInPort: CValue<GUID> get() = guidOf(0xcc664f0eu, 0xedb1u, 0x55c8u, 0x9ef7ec9007e4561cuL)

private fun abiIMidiInPortStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMidiInPortStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MidiInPort(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onMessageReceived(handler: (windows.devices.midi.MidiInPort?, windows.devices.midi.MidiMessageReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x50017240u, 0xcc39u, 0x5775u, 0x8a6bf6f22386bfcauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.midi.MidiInPort(it) }
            val p1 = lent(a1) { windows.devices.midi.MidiMessageReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiInPort_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6420(query(this@MidiInPort.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5c1d9dbu, 0x971au, 0x4eafu, 0xa23dea19fe607ff9uL)
        suspend fun fromIdAsync(deviceId: String): windows.devices.midi.MidiInPort? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMidiInPortStatics_6(factory("Windows.Devices.Midi.MidiInPort", guidOf(0x44c439dcu, 0x67ffu, 0x4a6eu, 0x8bacfdb6610cf296uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6c090fb2u, 0x8099u, 0x558fu, 0x8a929a8ea806e6fbuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.midi.MidiInPort(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMidiInPortStatics_7(factory("Windows.Devices.Midi.MidiInPort", guidOf(0x44c439dcu, 0x67ffu, 0x4a6eu, 0x8bacfdb6610cf296uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIMidiMessageReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MidiMessageReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val message: windows.devices.midi.IMidiMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessageReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.midi.IMidiMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76566e56u, 0xf328u, 0x4b51u, 0x907db3a8ce96bf80uL)
    }
}

object MidiMessageType {
    const val None: Int = 0
    const val NoteOff: Int = 128
    const val NoteOn: Int = 144
    const val PolyphonicKeyPressure: Int = 160
    const val ControlChange: Int = 176
    const val ProgramChange: Int = 192
    const val ChannelPressure: Int = 208
    const val PitchBendChange: Int = 224
    const val SystemExclusive: Int = 240
    const val MidiTimeCode: Int = 241
    const val SongPositionPointer: Int = 242
    const val SongSelect: Int = 243
    const val TuneRequest: Int = 246
    const val EndSystemExclusive: Int = 247
    const val TimingClock: Int = 248
    const val Start: Int = 250
    const val Continue: Int = 251
    const val Stop: Int = 252
    const val ActiveSensing: Int = 254
    const val SystemReset: Int = 255
}

private fun abiIMidiNoteOffMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiNoteOffMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiNoteOffMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiNoteOffMessageFactory_6(self: COpaquePointer?, a0: UByte, a1: UByte, a2: UByte, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

class MidiNoteOffMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(channel: UByte, note: UByte, velocity: UByte) : this(newMidiNoteOffMessage0(channel, note, velocity))
    val channel: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiNoteOffMessage_6(ptr, out.ptr))
        out.value
    }
    val note: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiNoteOffMessage_7(ptr, out.ptr))
        out.value
    }
    val velocity: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiNoteOffMessage_8(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(query(this@MidiNoteOffMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(query(this@MidiNoteOffMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(query(this@MidiNoteOffMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16fd8af4u, 0x198eu, 0x4d8fu, 0xa654d305a293548fuL)
    }
}

private fun newMidiNoteOffMessage0(channel: UByte, note: UByte, velocity: UByte): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiNoteOffMessageFactory_6(factory("Windows.Devices.Midi.MidiNoteOffMessage", guidOf(0xa6b240e0u, 0xa749u, 0x425fu, 0x8af4a4d979cc15b5uL)), channel, note, velocity, out.ptr))
    out.value!!
}

private fun abiIMidiNoteOnMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiNoteOnMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiNoteOnMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiNoteOnMessageFactory_6(self: COpaquePointer?, a0: UByte, a1: UByte, a2: UByte, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

class MidiNoteOnMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(channel: UByte, note: UByte, velocity: UByte) : this(newMidiNoteOnMessage0(channel, note, velocity))
    val channel: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiNoteOnMessage_6(ptr, out.ptr))
        out.value
    }
    val note: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiNoteOnMessage_7(ptr, out.ptr))
        out.value
    }
    val velocity: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiNoteOnMessage_8(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(query(this@MidiNoteOnMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(query(this@MidiNoteOnMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(query(this@MidiNoteOnMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0224af5u, 0x6181u, 0x46ddu, 0xafa2410004c057aauL)
    }
}

private fun newMidiNoteOnMessage0(channel: UByte, note: UByte, velocity: UByte): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiNoteOnMessageFactory_6(factory("Windows.Devices.Midi.MidiNoteOnMessage", guidOf(0x9b4280a0u, 0x59c1u, 0x420eu, 0xb51715a10aa9606buL)), channel, note, velocity, out.ptr))
    out.value!!
}

val IID_IAsyncOperation_IMidiOutPort: CValue<GUID> get() = guidOf(0x32699a4du, 0x1cc0u, 0x5a1cu, 0x9da6875197875086uL)

private fun abiIMidiOutPortStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMidiOutPortStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MidiOutPort(ptr: COpaquePointer) : Inspectable(ptr) {
    fun sendMessage(midiMessage: Inspectable?): Unit = memScoped {
        val q0 = midiMessage?.let { query(it.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)) }
        checkHresult(abiIMidiOutPort_6(ptr, q0))
        Unit
    }
    fun sendBuffer(midiData: Inspectable?): Unit = memScoped {
        val q0 = midiData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIMidiOutPort_7(ptr, q0))
        Unit
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiOutPort_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6420(query(this@MidiOutPort.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x931d6d9fu, 0x57a2u, 0x4a3au, 0xadb84640886f6693uL)
        suspend fun fromIdAsync(deviceId: String): windows.devices.midi.IMidiOutPort? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMidiOutPortStatics_6(factory("Windows.Devices.Midi.MidiOutPort", guidOf(0x65cc3e9u, 0xf88u, 0x448bu, 0x9b64a95826c65b8fuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xeed37805u, 0x2a49u, 0x59b4u, 0xb4d41188c6819122uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.midi.IMidiOutPort(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMidiOutPortStatics_7(factory("Windows.Devices.Midi.MidiOutPort", guidOf(0x65cc3e9u, 0xf88u, 0x448bu, 0x9b64a95826c65b8fuL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIMidiPitchBendChangeMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiPitchBendChangeMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiPitchBendChangeMessageFactory_6(self: COpaquePointer?, a0: UByte, a1: UShort, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class MidiPitchBendChangeMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(channel: UByte, bend: UShort) : this(newMidiPitchBendChangeMessage0(channel, bend))
    val channel: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiPitchBendChangeMessage_6(ptr, out.ptr))
        out.value
    }
    val bend: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIMidiPitchBendChangeMessage_7(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(query(this@MidiPitchBendChangeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(query(this@MidiPitchBendChangeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(query(this@MidiPitchBendChangeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x29df4cb1u, 0x2e9fu, 0x4fafu, 0x8c2b9cb82a9079cauL)
    }
}

private fun newMidiPitchBendChangeMessage0(channel: UByte, bend: UShort): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiPitchBendChangeMessageFactory_6(factory("Windows.Devices.Midi.MidiPitchBendChangeMessage", guidOf(0xf5eedf55u, 0xcfc8u, 0x4926u, 0xb30ea3622393306cuL)), channel, bend, out.ptr))
    out.value!!
}

private fun abiIMidiPolyphonicKeyPressureMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiPolyphonicKeyPressureMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiPolyphonicKeyPressureMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiPolyphonicKeyPressureMessageFactory_6(self: COpaquePointer?, a0: UByte, a1: UByte, a2: UByte, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

class MidiPolyphonicKeyPressureMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(channel: UByte, note: UByte, pressure: UByte) : this(newMidiPolyphonicKeyPressureMessage0(channel, note, pressure))
    val channel: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiPolyphonicKeyPressureMessage_6(ptr, out.ptr))
        out.value
    }
    val note: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiPolyphonicKeyPressureMessage_7(ptr, out.ptr))
        out.value
    }
    val pressure: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiPolyphonicKeyPressureMessage_8(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(query(this@MidiPolyphonicKeyPressureMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(query(this@MidiPolyphonicKeyPressureMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(query(this@MidiPolyphonicKeyPressureMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f7337feu, 0xace8u, 0x48a0u, 0x868e7cdbf20f04d6uL)
    }
}

private fun newMidiPolyphonicKeyPressureMessage0(channel: UByte, note: UByte, pressure: UByte): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiPolyphonicKeyPressureMessageFactory_6(factory("Windows.Devices.Midi.MidiPolyphonicKeyPressureMessage", guidOf(0xe98f483eu, 0xc4b3u, 0x4dd2u, 0x917ce349815a1b3buL)), channel, note, pressure, out.ptr))
    out.value!!
}

private fun abiIMidiProgramChangeMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiProgramChangeMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiProgramChangeMessageFactory_6(self: COpaquePointer?, a0: UByte, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class MidiProgramChangeMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(channel: UByte, program: UByte) : this(newMidiProgramChangeMessage0(channel, program))
    val channel: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiProgramChangeMessage_6(ptr, out.ptr))
        out.value
    }
    val program: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiProgramChangeMessage_7(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(query(this@MidiProgramChangeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(query(this@MidiProgramChangeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(query(this@MidiProgramChangeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cbb3c78u, 0x7a3eu, 0x4327u, 0xaa9820b8e4485af8uL)
    }
}

private fun newMidiProgramChangeMessage0(channel: UByte, program: UByte): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiProgramChangeMessageFactory_6(factory("Windows.Devices.Midi.MidiProgramChangeMessage", guidOf(0xd6b04387u, 0x524bu, 0x4104u, 0x9c996572bfd2e261uL)), channel, program, out.ptr))
    out.value!!
}

private fun abiIMidiSongPositionPointerMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiSongPositionPointerMessageFactory_6(self: COpaquePointer?, a0: UShort, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class MidiSongPositionPointerMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(beats: UShort) : this(newMidiSongPositionPointerMessage0(beats))
    val beats: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIMidiSongPositionPointerMessage_6(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(query(this@MidiSongPositionPointerMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(query(this@MidiSongPositionPointerMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(query(this@MidiSongPositionPointerMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ca50c56u, 0xec5eu, 0x4ae4u, 0xa11588dc57cc2b79uL)
    }
}

private fun newMidiSongPositionPointerMessage0(beats: UShort): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiSongPositionPointerMessageFactory_6(factory("Windows.Devices.Midi.MidiSongPositionPointerMessage", guidOf(0x9c00e996u, 0xf10bu, 0x4feau, 0xb395f5d6cf80f64euL)), beats, out.ptr))
    out.value!!
}

private fun abiIMidiSongSelectMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiSongSelectMessageFactory_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class MidiSongSelectMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(song: UByte) : this(newMidiSongSelectMessage0(song))
    val song: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiSongSelectMessage_6(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(query(this@MidiSongSelectMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(query(this@MidiSongSelectMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(query(this@MidiSongSelectMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49f0f27fu, 0x6d83u, 0x4741u, 0xa5bf4629f6be974fuL)
    }
}

private fun newMidiSongSelectMessage0(song: UByte): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiSongSelectMessageFactory_6(factory("Windows.Devices.Midi.MidiSongSelectMessage", guidOf(0x848878e4u, 0x8748u, 0x4129u, 0xa66ca05493f75daauL)), song, out.ptr))
    out.value!!
}

class MidiStartMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Midi.MidiStartMessage"))
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)
    }
}

class MidiStopMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Midi.MidiStopMessage"))
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)
    }
}

private fun abiIMidiSynthesizer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiSynthesizer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiSynthesizer_8(self: COpaquePointer?, a0: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperation_MidiSynthesizer: CValue<GUID> get() = guidOf(0x9388b978u, 0x13f1u, 0x5e37u, 0x813394430d90dd50uL)

private fun abiIMidiSynthesizerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiSynthesizerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMidiSynthesizerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MidiSynthesizer(ptr: COpaquePointer) : Inspectable(ptr) {
    val audioDevice: windows.devices.enumeration.DeviceInformation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiSynthesizer_6(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.DeviceInformation(it) }
    }
    var volume: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMidiSynthesizer_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMidiSynthesizer_8(ptr, value))
        }
    fun sendMessage(midiMessage: Inspectable?): Unit = memScoped {
        val q0 = midiMessage?.let { query(it.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)) }
        checkHresult(abiIMidiOutPort_6(query(this@MidiSynthesizer.ptr, guidOf(0x931d6d9fu, 0x57a2u, 0x4a3au, 0xadb84640886f6693uL)), q0))
        Unit
    }
    fun sendBuffer(midiData: Inspectable?): Unit = memScoped {
        val q0 = midiData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
        checkHresult(abiIMidiOutPort_7(query(this@MidiSynthesizer.ptr, guidOf(0x931d6d9fu, 0x57a2u, 0x4a3au, 0xadb84640886f6693uL)), q0))
        Unit
    }
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiOutPort_8(query(this@MidiSynthesizer.ptr, guidOf(0x931d6d9fu, 0x57a2u, 0x4a3au, 0xadb84640886f6693uL)), out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6420(query(this@MidiSynthesizer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0da155eu, 0xdb90u, 0x405fu, 0xb8ae21d2e17f2e45uL)
        suspend fun createAsync(): windows.devices.midi.MidiSynthesizer? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMidiSynthesizerStatics_6(factory("Windows.Devices.Midi.MidiSynthesizer", guidOf(0x4224eaa8u, 0x6629u, 0x4d6bu, 0xaa8fd4521a5a31ceuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5d716335u, 0xd087u, 0x516fu, 0xad0a63f61cbcf342uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.midi.MidiSynthesizer(it) }
                }
            }
        }
    
        suspend fun createAsync(audioDevice: windows.devices.enumeration.DeviceInformation?): windows.devices.midi.MidiSynthesizer? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMidiSynthesizerStatics_7(factory("Windows.Devices.Midi.MidiSynthesizer", guidOf(0x4224eaa8u, 0x6629u, 0x4d6bu, 0xaa8fd4521a5a31ceuL)), audioDevice?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5d716335u, 0xd087u, 0x516fu, 0xad0a63f61cbcf342uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.midi.MidiSynthesizer(it) }
                }
            }
        }
    
        fun isSynthesizer(midiDevice: windows.devices.enumeration.DeviceInformation?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIMidiSynthesizerStatics_8(factory("Windows.Devices.Midi.MidiSynthesizer", guidOf(0x4224eaa8u, 0x6629u, 0x4d6bu, 0xaa8fd4521a5a31ceuL)), midiDevice?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIMidiSystemExclusiveMessageFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class MidiSystemExclusiveMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(rawData: Inspectable?) : this(newMidiSystemExclusiveMessage0(rawData))
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)
    }
}

private fun newMidiSystemExclusiveMessage0(rawData: Inspectable?): COpaquePointer = memScoped {
    val q0 = rawData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiSystemExclusiveMessageFactory_6(factory("Windows.Devices.Midi.MidiSystemExclusiveMessage", guidOf(0x83de222u, 0x3b74u, 0x4320u, 0x9b420ca8545f8a24uL)), q0, out.ptr))
    out.value!!
}

class MidiSystemResetMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Midi.MidiSystemResetMessage"))
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)
    }
}

private fun abiIMidiTimeCodeMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiTimeCodeMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMidiTimeCodeMessageFactory_6(self: COpaquePointer?, a0: UByte, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class MidiTimeCodeMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(frameType: UByte, values: UByte) : this(newMidiTimeCodeMessage0(frameType, values))
    val frameType: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiTimeCodeMessage_6(ptr, out.ptr))
        out.value
    }
    val values: UByte get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMidiTimeCodeMessage_7(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(query(this@MidiTimeCodeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(query(this@MidiTimeCodeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(query(this@MidiTimeCodeMessage.ptr, guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf7087du, 0xfa63u, 0x4a1cu, 0x8debc0e87796a6d7uL)
    }
}

private fun newMidiTimeCodeMessage0(frameType: UByte, values: UByte): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIMidiTimeCodeMessageFactory_6(factory("Windows.Devices.Midi.MidiTimeCodeMessage", guidOf(0xeb3099c5u, 0x771cu, 0x40deu, 0xb961175a7489a85euL)), frameType, values, out.ptr))
    out.value!!
}

class MidiTimingClockMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Midi.MidiTimingClockMessage"))
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)
    }
}

class MidiTuneRequestMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Midi.MidiTuneRequestMessage"))
    val timestamp: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMidiMessage_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val rawData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMidiMessage_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMidiMessage_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79767945u, 0x1094u, 0x4283u, 0x9be0289fc0ee8334uL)
    }
}

