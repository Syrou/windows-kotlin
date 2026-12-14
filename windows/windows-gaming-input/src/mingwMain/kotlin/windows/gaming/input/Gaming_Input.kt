@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.gaming.input

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIArcadeStick_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIArcadeStick_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class ArcadeStickReading(val timestamp: ULong, val buttons: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = timestamp
        fieldAt<UIntVar>(memory, 8L).value = buttons
    }

    companion object {
        fun read(memory: COpaquePointer): ArcadeStickReading = ArcadeStickReading(fieldAt<ULongVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 8L).value)
    }
}

private fun abiIGameController_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameController_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameController_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameControllerBatteryInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIArcadeStickStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_ArcadeStick: CValue<GUID> get() = guidOf(0xbecace75u, 0xd0cdu, 0x5a9cu, 0x845f72f085503cdfuL)

private fun abiIVectorView_1_6_9223(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_9224(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ArcadeStick(ptr: COpaquePointer) : ComVector<windows.gaming.input.ArcadeStick?>(ptr) {
    override operator fun get(index: UInt): windows.gaming.input.ArcadeStick? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9223(ptr, index, out.ptr))
        out.value?.let { windows.gaming.input.ArcadeStick(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbecace75u, 0xd0cdu, 0x5a9cu, 0x845f72f085503cdfuL)
    }
}

private fun abiIArcadeStickStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ArcadeStick(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getButtonLabel(button: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIArcadeStick_6(ptr, button, out.ptr))
        out.value
    }
    fun getCurrentReading(): windows.gaming.input.ArcadeStickReading = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIArcadeStick_7(ptr, out))
        windows.gaming.input.ArcadeStickReading.read(out)
    }
    fun onHeadsetConnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ArcadeStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 6, 7, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHeadsetDisconnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ArcadeStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 8, 9, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUserChanged(handler: (windows.gaming.input.IGameController?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ArcadeStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 10, 11, delegate2(guidOf(0xcb753f2cu, 0x2f36u, 0x5a8fu, 0xadad057beae73aa4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val headset: windows.gaming.input.Headset? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_12(query(this@ArcadeStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.gaming.input.Headset(it) }
    }
    val isWireless: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameController_13(query(this@ArcadeStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value.toInt() != 0
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_14(query(this@ArcadeStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun tryGetBatteryReport(): windows.devices.power.BatteryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameControllerBatteryInfo_6(query(this@ArcadeStick.ptr, guidOf(0xdcecc681u, 0x3963u, 0x4da6u, 0x955d553f3b6f6161uL)), out.ptr))
        out.value?.let { windows.devices.power.BatteryReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb14a539du, 0xbefbu, 0x4c81u, 0x805115ecf3b13036uL)
        fun fromGameController(gameController: Inspectable?): windows.gaming.input.ArcadeStick? = memScoped {
            val q0 = gameController?.let { query(it.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIArcadeStickStatics2_6(factory("Windows.Gaming.Input.ArcadeStick", guidOf(0x52b5d744u, 0xbb86u, 0x445au, 0xb59c596f0e2a49dfuL)), q0, out.ptr))
            out.value?.let { windows.gaming.input.ArcadeStick(it) }
        }
    
        fun onArcadeStickAdded(handler: (Inspectable?, windows.gaming.input.ArcadeStick?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.ArcadeStick", guidOf(0x5c37b8c8u, 0x37b1u, 0x4ad8u, 0x9458200f1a30018euL)), 6, 7, delegate2(guidOf(0x6afb8188u, 0xd28du, 0x539bu, 0xbb69ea1763fb9920uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.ArcadeStick(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onArcadeStickRemoved(handler: (Inspectable?, windows.gaming.input.ArcadeStick?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.ArcadeStick", guidOf(0x5c37b8c8u, 0x37b1u, 0x4ad8u, 0x9458200f1a30018euL)), 8, 9, delegate2(guidOf(0x6afb8188u, 0xd28du, 0x539bu, 0xbb69ea1763fb9920uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.ArcadeStick(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val arcadeSticks: windows.gaming.input.IVectorView_ArcadeStick? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIArcadeStickStatics_10(factory("Windows.Gaming.Input.ArcadeStick", guidOf(0x5c37b8c8u, 0x37b1u, 0x4ad8u, 0x9458200f1a30018euL)), out.ptr))
            out.value?.let { windows.gaming.input.IVectorView_ArcadeStick(it) }
        }
    
    }
}

object ArcadeStickButtons {
    const val None: Int = 0
    const val StickUp: Int = 1
    const val StickDown: Int = 2
    const val StickLeft: Int = 4
    const val StickRight: Int = 8
    const val Action1: Int = 16
    const val Action2: Int = 32
    const val Action3: Int = 64
    const val Action4: Int = 128
    const val Action5: Int = 256
    const val Action6: Int = 512
    const val Special1: Int = 1024
    const val Special2: Int = 2048
}

private fun abiIFlightStick_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlightStick_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIFlightStick_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class FlightStickReading(val timestamp: ULong, val buttons: UInt, val hatSwitch: Int, val roll: Double, val pitch: Double, val yaw: Double, val throttle: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = timestamp
        fieldAt<UIntVar>(memory, 8L).value = buttons
        fieldAt<IntVar>(memory, 12L).value = hatSwitch
        fieldAt<DoubleVar>(memory, 16L).value = roll
        fieldAt<DoubleVar>(memory, 24L).value = pitch
        fieldAt<DoubleVar>(memory, 32L).value = yaw
        fieldAt<DoubleVar>(memory, 40L).value = throttle
    }

    companion object {
        fun read(memory: COpaquePointer): FlightStickReading = FlightStickReading(fieldAt<ULongVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 8L).value, fieldAt<IntVar>(memory, 12L).value, fieldAt<DoubleVar>(memory, 16L).value, fieldAt<DoubleVar>(memory, 24L).value, fieldAt<DoubleVar>(memory, 32L).value, fieldAt<DoubleVar>(memory, 40L).value)
    }
}

val IID_IVectorView_FlightStick: CValue<GUID> get() = guidOf(0x8b9d067eu, 0xb6f5u, 0x592fu, 0xa90ad72c3d98d4dauL)

class IVectorView_FlightStick(ptr: COpaquePointer) : ComVector<windows.gaming.input.FlightStick?>(ptr) {
    override operator fun get(index: UInt): windows.gaming.input.FlightStick? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9223(ptr, index, out.ptr))
        out.value?.let { windows.gaming.input.FlightStick(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b9d067eu, 0xb6f5u, 0x592fu, 0xa90ad72c3d98d4dauL)
    }
}

private fun abiIFlightStickStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFlightStickStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class FlightStick(ptr: COpaquePointer) : Inspectable(ptr) {
    val hatSwitchKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFlightStick_6(ptr, out.ptr))
        out.value
    }
    fun getButtonLabel(button: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFlightStick_7(ptr, button, out.ptr))
        out.value
    }
    fun getCurrentReading(): windows.gaming.input.FlightStickReading = memScoped {
        val out = allocArray<LongVar>(6)
        checkHresult(abiIFlightStick_8(ptr, out))
        windows.gaming.input.FlightStickReading.read(out)
    }
    fun onHeadsetConnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@FlightStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 6, 7, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHeadsetDisconnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@FlightStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 8, 9, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUserChanged(handler: (windows.gaming.input.IGameController?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@FlightStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 10, 11, delegate2(guidOf(0xcb753f2cu, 0x2f36u, 0x5a8fu, 0xadad057beae73aa4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val headset: windows.gaming.input.Headset? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_12(query(this@FlightStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.gaming.input.Headset(it) }
    }
    val isWireless: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameController_13(query(this@FlightStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value.toInt() != 0
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_14(query(this@FlightStick.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun tryGetBatteryReport(): windows.devices.power.BatteryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameControllerBatteryInfo_6(query(this@FlightStick.ptr, guidOf(0xdcecc681u, 0x3963u, 0x4da6u, 0x955d553f3b6f6161uL)), out.ptr))
        out.value?.let { windows.devices.power.BatteryReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4a2c01cu, 0xb83bu, 0x4459u, 0xa1a997b03c33da7cuL)
        fun onFlightStickAdded(handler: (Inspectable?, windows.gaming.input.FlightStick?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.FlightStick", guidOf(0x5514924au, 0xfeccu, 0x435eu, 0x83dc5cec8a18a520uL)), 6, 7, delegate2(guidOf(0xd57470b1u, 0xcc22u, 0x5a43u, 0x8e185ca064aafe21uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.FlightStick(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onFlightStickRemoved(handler: (Inspectable?, windows.gaming.input.FlightStick?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.FlightStick", guidOf(0x5514924au, 0xfeccu, 0x435eu, 0x83dc5cec8a18a520uL)), 8, 9, delegate2(guidOf(0xd57470b1u, 0xcc22u, 0x5a43u, 0x8e185ca064aafe21uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.FlightStick(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val flightSticks: windows.gaming.input.IVectorView_FlightStick? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlightStickStatics_10(factory("Windows.Gaming.Input.FlightStick", guidOf(0x5514924au, 0xfeccu, 0x435eu, 0x83dc5cec8a18a520uL)), out.ptr))
            out.value?.let { windows.gaming.input.IVectorView_FlightStick(it) }
        }
    
        fun fromGameController(gameController: Inspectable?): windows.gaming.input.FlightStick? = memScoped {
            val q0 = gameController?.let { query(it.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFlightStickStatics_11(factory("Windows.Gaming.Input.FlightStick", guidOf(0x5514924au, 0xfeccu, 0x435eu, 0x83dc5cec8a18a520uL)), q0, out.ptr))
            out.value?.let { windows.gaming.input.FlightStick(it) }
        }
    
    }
}

object FlightStickButtons {
    const val None: Int = 0
    const val FirePrimary: Int = 1
    const val FireSecondary: Int = 2
}

object GameControllerButtonLabel {
    const val None: Int = 0
    const val XboxBack: Int = 1
    const val XboxStart: Int = 2
    const val XboxMenu: Int = 3
    const val XboxView: Int = 4
    const val XboxUp: Int = 5
    const val XboxDown: Int = 6
    const val XboxLeft: Int = 7
    const val XboxRight: Int = 8
    const val XboxA: Int = 9
    const val XboxB: Int = 10
    const val XboxX: Int = 11
    const val XboxY: Int = 12
    const val XboxLeftBumper: Int = 13
    const val XboxLeftTrigger: Int = 14
    const val XboxLeftStickButton: Int = 15
    const val XboxRightBumper: Int = 16
    const val XboxRightTrigger: Int = 17
    const val XboxRightStickButton: Int = 18
    const val XboxPaddle1: Int = 19
    const val XboxPaddle2: Int = 20
    const val XboxPaddle3: Int = 21
    const val XboxPaddle4: Int = 22
    const val Mode: Int = 23
    const val Select: Int = 24
    const val Menu: Int = 25
    const val View: Int = 26
    const val Back: Int = 27
    const val Start: Int = 28
    const val Options: Int = 29
    const val Share: Int = 30
    const val Up: Int = 31
    const val Down: Int = 32
    const val Left: Int = 33
    const val Right: Int = 34
    const val LetterA: Int = 35
    const val LetterB: Int = 36
    const val LetterC: Int = 37
    const val LetterL: Int = 38
    const val LetterR: Int = 39
    const val LetterX: Int = 40
    const val LetterY: Int = 41
    const val LetterZ: Int = 42
    const val Cross: Int = 43
    const val Circle: Int = 44
    const val Square: Int = 45
    const val Triangle: Int = 46
    const val LeftBumper: Int = 47
    const val LeftTrigger: Int = 48
    const val LeftStickButton: Int = 49
    const val Left1: Int = 50
    const val Left2: Int = 51
    const val Left3: Int = 52
    const val RightBumper: Int = 53
    const val RightTrigger: Int = 54
    const val RightStickButton: Int = 55
    const val Right1: Int = 56
    const val Right2: Int = 57
    const val Right3: Int = 58
    const val Paddle1: Int = 59
    const val Paddle2: Int = 60
    const val Paddle3: Int = 61
    const val Paddle4: Int = 62
    const val Plus: Int = 63
    const val Minus: Int = 64
    const val DownLeftArrow: Int = 65
    const val DialLeft: Int = 66
    const val DialRight: Int = 67
    const val Suspension: Int = 68
}

object GameControllerSwitchKind {
    const val TwoWay: Int = 0
    const val FourWay: Int = 1
    const val EightWay: Int = 2
}

object GameControllerSwitchPosition {
    const val Center: Int = 0
    const val Up: Int = 1
    const val UpRight: Int = 2
    const val Right: Int = 3
    const val DownRight: Int = 4
    const val Down: Int = 5
    const val DownLeft: Int = 6
    const val Left: Int = 7
    const val UpLeft: Int = 8
}

private fun abiIGamepad_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class GamepadVibration(val leftMotor: Double, val rightMotor: Double, val leftTrigger: Double, val rightTrigger: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = leftMotor
        fieldAt<DoubleVar>(memory, 8L).value = rightMotor
        fieldAt<DoubleVar>(memory, 16L).value = leftTrigger
        fieldAt<DoubleVar>(memory, 24L).value = rightTrigger
    }

    companion object {
        fun read(memory: COpaquePointer): GamepadVibration = GamepadVibration(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value, fieldAt<DoubleVar>(memory, 16L).value, fieldAt<DoubleVar>(memory, 24L).value)
    }
}

private fun abiIGamepad_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIGamepad_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class GamepadReading(val timestamp: ULong, val buttons: UInt, val leftTrigger: Double, val rightTrigger: Double, val leftThumbstickX: Double, val leftThumbstickY: Double, val rightThumbstickX: Double, val rightThumbstickY: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = timestamp
        fieldAt<UIntVar>(memory, 8L).value = buttons
        fieldAt<DoubleVar>(memory, 16L).value = leftTrigger
        fieldAt<DoubleVar>(memory, 24L).value = rightTrigger
        fieldAt<DoubleVar>(memory, 32L).value = leftThumbstickX
        fieldAt<DoubleVar>(memory, 40L).value = leftThumbstickY
        fieldAt<DoubleVar>(memory, 48L).value = rightThumbstickX
        fieldAt<DoubleVar>(memory, 56L).value = rightThumbstickY
    }

    companion object {
        fun read(memory: COpaquePointer): GamepadReading = GamepadReading(fieldAt<ULongVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 8L).value, fieldAt<DoubleVar>(memory, 16L).value, fieldAt<DoubleVar>(memory, 24L).value, fieldAt<DoubleVar>(memory, 32L).value, fieldAt<DoubleVar>(memory, 40L).value, fieldAt<DoubleVar>(memory, 48L).value, fieldAt<DoubleVar>(memory, 56L).value)
    }
}

private fun abiIGamepad2_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIGamepadStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_Gamepad: CValue<GUID> get() = guidOf(0xeb97bb69u, 0x9c9u, 0x5a99u, 0x86b23e36085284d4uL)

class IVectorView_Gamepad(ptr: COpaquePointer) : ComVector<windows.gaming.input.Gamepad?>(ptr) {
    override operator fun get(index: UInt): windows.gaming.input.Gamepad? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9223(ptr, index, out.ptr))
        out.value?.let { windows.gaming.input.Gamepad(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb97bb69u, 0x9c9u, 0x5a99u, 0x86b23e36085284d4uL)
    }
}

private fun abiIGamepadStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Gamepad(ptr: COpaquePointer) : Inspectable(ptr) {
    var vibration: windows.gaming.input.GamepadVibration
        get() = memScoped {
        val out = allocArray<LongVar>(4)
        checkHresult(abiIGamepad_6(ptr, out))
        windows.gaming.input.GamepadVibration.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(4)
            value.write(s0)
            checkHresult(abiIGamepad_7(ptr, byValue(s0, 32L)))
        }
    fun getCurrentReading(): windows.gaming.input.GamepadReading = memScoped {
        val out = allocArray<LongVar>(8)
        checkHresult(abiIGamepad_8(ptr, out))
        windows.gaming.input.GamepadReading.read(out)
    }
    fun onHeadsetConnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@Gamepad.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 6, 7, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHeadsetDisconnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@Gamepad.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 8, 9, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUserChanged(handler: (windows.gaming.input.IGameController?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@Gamepad.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 10, 11, delegate2(guidOf(0xcb753f2cu, 0x2f36u, 0x5a8fu, 0xadad057beae73aa4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val headset: windows.gaming.input.Headset? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_12(query(this@Gamepad.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.gaming.input.Headset(it) }
    }
    val isWireless: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameController_13(query(this@Gamepad.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value.toInt() != 0
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_14(query(this@Gamepad.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun getButtonLabel(button: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGamepad2_6(query(this@Gamepad.ptr, guidOf(0x3c1689bdu, 0x5915u, 0x4245u, 0xb0c0c89fae0308ffuL)), button, out.ptr))
        out.value
    }
    fun tryGetBatteryReport(): windows.devices.power.BatteryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameControllerBatteryInfo_6(query(this@Gamepad.ptr, guidOf(0xdcecc681u, 0x3963u, 0x4da6u, 0x955d553f3b6f6161uL)), out.ptr))
        out.value?.let { windows.devices.power.BatteryReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc7bb43cu, 0xa69u, 0x3903u, 0x9e9da50f86a45de5uL)
        fun fromGameController(gameController: Inspectable?): windows.gaming.input.Gamepad? = memScoped {
            val q0 = gameController?.let { query(it.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGamepadStatics2_6(factory("Windows.Gaming.Input.Gamepad", guidOf(0x42676dc5u, 0x856u, 0x47c4u, 0x9213b395504c3a3cuL)), q0, out.ptr))
            out.value?.let { windows.gaming.input.Gamepad(it) }
        }
    
        fun onGamepadAdded(handler: (Inspectable?, windows.gaming.input.Gamepad?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.Gamepad", guidOf(0x8bbce529u, 0xd49cu, 0x39e9u, 0x9560e47dde96b7c8uL)), 6, 7, delegate2(guidOf(0x8a7639eeu, 0x624au, 0x501au, 0xbb53562d1ec11b52uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.Gamepad(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onGamepadRemoved(handler: (Inspectable?, windows.gaming.input.Gamepad?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.Gamepad", guidOf(0x8bbce529u, 0xd49cu, 0x39e9u, 0x9560e47dde96b7c8uL)), 8, 9, delegate2(guidOf(0x8a7639eeu, 0x624au, 0x501au, 0xbb53562d1ec11b52uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.Gamepad(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val gamepads: windows.gaming.input.IVectorView_Gamepad? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGamepadStatics_10(factory("Windows.Gaming.Input.Gamepad", guidOf(0x8bbce529u, 0xd49cu, 0x39e9u, 0x9560e47dde96b7c8uL)), out.ptr))
            out.value?.let { windows.gaming.input.IVectorView_Gamepad(it) }
        }
    
    }
}

object GamepadButtons {
    const val None: Int = 0
    const val Menu: Int = 1
    const val View: Int = 2
    const val A: Int = 4
    const val B: Int = 8
    const val X: Int = 16
    const val Y: Int = 32
    const val DPadUp: Int = 64
    const val DPadDown: Int = 128
    const val DPadLeft: Int = 256
    const val DPadRight: Int = 512
    const val LeftShoulder: Int = 1024
    const val RightShoulder: Int = 2048
    const val LeftThumbstick: Int = 4096
    const val RightThumbstick: Int = 8192
    const val Paddle1: Int = 16384
    const val Paddle2: Int = 32768
    const val Paddle3: Int = 65536
    const val Paddle4: Int = 131072
}

private fun abiIHeadset_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHeadset_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Headset(ptr: COpaquePointer) : Inspectable(ptr) {
    val captureDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHeadset_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val renderDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHeadset_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun tryGetBatteryReport(): windows.devices.power.BatteryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameControllerBatteryInfo_6(query(this@Headset.ptr, guidOf(0xdcecc681u, 0x3963u, 0x4da6u, 0x955d553f3b6f6161uL)), out.ptr))
        out.value?.let { windows.devices.power.BatteryReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3fd156efu, 0x6925u, 0x3fa8u, 0x9181029c5223ae3buL)
    }
}

class IGameController(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onHeadsetConnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHeadsetDisconnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUserChanged(handler: (windows.gaming.input.IGameController?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xcb753f2cu, 0x2f36u, 0x5a8fu, 0xadad057beae73aa4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val headset: windows.gaming.input.Headset? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_12(ptr, out.ptr))
        out.value?.let { windows.gaming.input.Headset(it) }
    }
    val isWireless: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameController_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_14(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)
    }
}

class IGameControllerBatteryInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun tryGetBatteryReport(): windows.devices.power.BatteryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameControllerBatteryInfo_6(ptr, out.ptr))
        out.value?.let { windows.devices.power.BatteryReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdcecc681u, 0x3963u, 0x4da6u, 0x955d553f3b6f6161uL)
    }
}

object OptionalUINavigationButtons {
    const val None: Int = 0
    const val Context1: Int = 1
    const val Context2: Int = 2
    const val Context3: Int = 4
    const val Context4: Int = 8
    const val PageUp: Int = 16
    const val PageDown: Int = 32
    const val PageLeft: Int = 64
    const val PageRight: Int = 128
    const val ScrollUp: Int = 256
    const val ScrollDown: Int = 512
    const val ScrollLeft: Int = 1024
    const val ScrollRight: Int = 2048
}

private fun abiIRacingWheel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRacingWheel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRacingWheel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRacingWheel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRacingWheel_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRacingWheel_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRacingWheel_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRacingWheel_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class RacingWheelReading(val timestamp: ULong, val buttons: UInt, val patternShifterGear: Int, val wheel: Double, val throttle: Double, val brake: Double, val clutch: Double, val handbrake: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = timestamp
        fieldAt<UIntVar>(memory, 8L).value = buttons
        fieldAt<IntVar>(memory, 12L).value = patternShifterGear
        fieldAt<DoubleVar>(memory, 16L).value = wheel
        fieldAt<DoubleVar>(memory, 24L).value = throttle
        fieldAt<DoubleVar>(memory, 32L).value = brake
        fieldAt<DoubleVar>(memory, 40L).value = clutch
        fieldAt<DoubleVar>(memory, 48L).value = handbrake
    }

    companion object {
        fun read(memory: COpaquePointer): RacingWheelReading = RacingWheelReading(fieldAt<ULongVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 8L).value, fieldAt<IntVar>(memory, 12L).value, fieldAt<DoubleVar>(memory, 16L).value, fieldAt<DoubleVar>(memory, 24L).value, fieldAt<DoubleVar>(memory, 32L).value, fieldAt<DoubleVar>(memory, 40L).value, fieldAt<DoubleVar>(memory, 48L).value)
    }
}

private fun abiIRacingWheelStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_RacingWheel: CValue<GUID> get() = guidOf(0x153993b2u, 0x6052u, 0x5959u, 0x91ec900c53fef120uL)

class IVectorView_RacingWheel(ptr: COpaquePointer) : ComVector<windows.gaming.input.RacingWheel?>(ptr) {
    override operator fun get(index: UInt): windows.gaming.input.RacingWheel? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9223(ptr, index, out.ptr))
        out.value?.let { windows.gaming.input.RacingWheel(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x153993b2u, 0x6052u, 0x5959u, 0x91ec900c53fef120uL)
    }
}

private fun abiIRacingWheelStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RacingWheel(ptr: COpaquePointer) : Inspectable(ptr) {
    val hasClutch: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRacingWheel_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasHandbrake: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRacingWheel_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasPatternShifter: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRacingWheel_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val maxPatternShifterGear: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRacingWheel_9(ptr, out.ptr))
        out.value
    }
    val maxWheelAngle: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIRacingWheel_10(ptr, out.ptr))
        out.value
    }
    val wheelMotor: windows.gaming.input.forcefeedback.ForceFeedbackMotor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRacingWheel_11(ptr, out.ptr))
        out.value?.let { windows.gaming.input.forcefeedback.ForceFeedbackMotor(it) }
    }
    fun getButtonLabel(button: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRacingWheel_12(ptr, button, out.ptr))
        out.value
    }
    fun getCurrentReading(): windows.gaming.input.RacingWheelReading = memScoped {
        val out = allocArray<LongVar>(7)
        checkHresult(abiIRacingWheel_13(ptr, out))
        windows.gaming.input.RacingWheelReading.read(out)
    }
    fun onHeadsetConnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RacingWheel.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 6, 7, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHeadsetDisconnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RacingWheel.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 8, 9, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUserChanged(handler: (windows.gaming.input.IGameController?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RacingWheel.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 10, 11, delegate2(guidOf(0xcb753f2cu, 0x2f36u, 0x5a8fu, 0xadad057beae73aa4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val headset: windows.gaming.input.Headset? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_12(query(this@RacingWheel.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.gaming.input.Headset(it) }
    }
    val isWireless: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameController_13(query(this@RacingWheel.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value.toInt() != 0
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_14(query(this@RacingWheel.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun tryGetBatteryReport(): windows.devices.power.BatteryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameControllerBatteryInfo_6(query(this@RacingWheel.ptr, guidOf(0xdcecc681u, 0x3963u, 0x4da6u, 0x955d553f3b6f6161uL)), out.ptr))
        out.value?.let { windows.devices.power.BatteryReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf546656fu, 0xe106u, 0x4c82u, 0xa90f554012904b85uL)
        fun fromGameController(gameController: Inspectable?): windows.gaming.input.RacingWheel? = memScoped {
            val q0 = gameController?.let { query(it.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRacingWheelStatics2_6(factory("Windows.Gaming.Input.RacingWheel", guidOf(0xe666bcaau, 0xedfdu, 0x4323u, 0xa9f63c384048d1eduL)), q0, out.ptr))
            out.value?.let { windows.gaming.input.RacingWheel(it) }
        }
    
        fun onRacingWheelAdded(handler: (Inspectable?, windows.gaming.input.RacingWheel?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.RacingWheel", guidOf(0x3ac12cd5u, 0x581bu, 0x4936u, 0x9f9469f1e6514c7duL)), 6, 7, delegate2(guidOf(0x352ec824u, 0xf64bu, 0x5353u, 0x80ea7ff58e3b92a4uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.RacingWheel(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onRacingWheelRemoved(handler: (Inspectable?, windows.gaming.input.RacingWheel?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.RacingWheel", guidOf(0x3ac12cd5u, 0x581bu, 0x4936u, 0x9f9469f1e6514c7duL)), 8, 9, delegate2(guidOf(0x352ec824u, 0xf64bu, 0x5353u, 0x80ea7ff58e3b92a4uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.RacingWheel(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val racingWheels: windows.gaming.input.IVectorView_RacingWheel? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRacingWheelStatics_10(factory("Windows.Gaming.Input.RacingWheel", guidOf(0x3ac12cd5u, 0x581bu, 0x4936u, 0x9f9469f1e6514c7duL)), out.ptr))
            out.value?.let { windows.gaming.input.IVectorView_RacingWheel(it) }
        }
    
    }
}

object RacingWheelButtons {
    const val None: Int = 0
    const val PreviousGear: Int = 1
    const val NextGear: Int = 2
    const val DPadUp: Int = 4
    const val DPadDown: Int = 8
    const val DPadLeft: Int = 16
    const val DPadRight: Int = 32
    const val Button1: Int = 64
    const val Button2: Int = 128
    const val Button3: Int = 256
    const val Button4: Int = 512
    const val Button5: Int = 1024
    const val Button6: Int = 2048
    const val Button7: Int = 4096
    const val Button8: Int = 8192
    const val Button9: Int = 16384
    const val Button10: Int = 32768
    const val Button11: Int = 65536
    const val Button12: Int = 131072
    const val Button13: Int = 262144
    const val Button14: Int = 524288
    const val Button15: Int = 1048576
    const val Button16: Int = 2097152
}

private fun abiIRawGameController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawGameController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ForceFeedbackMotor: CValue<GUID> get() = guidOf(0x5bfc5070u, 0x101du, 0x5fbbu, 0x8d5fce5c23becdd9uL)

class IVectorView_ForceFeedbackMotor(ptr: COpaquePointer) : ComVector<windows.gaming.input.forcefeedback.ForceFeedbackMotor?>(ptr) {
    override operator fun get(index: UInt): windows.gaming.input.forcefeedback.ForceFeedbackMotor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9223(ptr, index, out.ptr))
        out.value?.let { windows.gaming.input.forcefeedback.ForceFeedbackMotor(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5bfc5070u, 0x101du, 0x5fbbu, 0x8d5fce5c23becdd9uL)
    }
}

private fun abiIRawGameController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawGameController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawGameController_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawGameController_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawGameController_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRawGameController_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IVectorView_SimpleHapticsController: CValue<GUID> get() = guidOf(0x5390f01eu, 0xc701u, 0x5382u, 0x97cc94eaac4b6cbfuL)

class IVectorView_SimpleHapticsController(ptr: COpaquePointer) : ComVector<windows.devices.haptics.SimpleHapticsController?>(ptr) {
    override operator fun get(index: UInt): windows.devices.haptics.SimpleHapticsController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9223(ptr, index, out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5390f01eu, 0xc701u, 0x5382u, 0x97cc94eaac4b6cbfuL)
    }
}

private fun abiIRawGameController2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawGameController2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawGameController2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_RawGameController: CValue<GUID> get() = guidOf(0x779cc322u, 0x40c0u, 0x55c1u, 0x8dc5cc6e3afe02cfuL)

class IVectorView_RawGameController(ptr: COpaquePointer) : ComVector<windows.gaming.input.RawGameController?>(ptr) {
    override operator fun get(index: UInt): windows.gaming.input.RawGameController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9223(ptr, index, out.ptr))
        out.value?.let { windows.gaming.input.RawGameController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x779cc322u, 0x40c0u, 0x55c1u, 0x8dc5cc6e3afe02cfuL)
    }
}

private fun abiIRawGameControllerStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawGameControllerStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RawGameController(ptr: COpaquePointer) : Inspectable(ptr) {
    val axisCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRawGameController_6(ptr, out.ptr))
        out.value
    }
    val buttonCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRawGameController_7(ptr, out.ptr))
        out.value
    }
    val forceFeedbackMotors: windows.gaming.input.IVectorView_ForceFeedbackMotor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRawGameController_8(ptr, out.ptr))
        out.value?.let { windows.gaming.input.IVectorView_ForceFeedbackMotor(it) }
    }
    val hardwareProductId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIRawGameController_9(ptr, out.ptr))
        out.value
    }
    val hardwareVendorId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiIRawGameController_10(ptr, out.ptr))
        out.value
    }
    val switchCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRawGameController_11(ptr, out.ptr))
        out.value
    }
    fun getButtonLabel(buttonIndex: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRawGameController_12(ptr, buttonIndex, out.ptr))
        out.value
    }
    fun getSwitchKind(switchIndex: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRawGameController_14(ptr, switchIndex, out.ptr))
        out.value
    }
    fun onHeadsetConnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RawGameController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 6, 7, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHeadsetDisconnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RawGameController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 8, 9, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUserChanged(handler: (windows.gaming.input.IGameController?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@RawGameController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 10, 11, delegate2(guidOf(0xcb753f2cu, 0x2f36u, 0x5a8fu, 0xadad057beae73aa4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val headset: windows.gaming.input.Headset? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_12(query(this@RawGameController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.gaming.input.Headset(it) }
    }
    val isWireless: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameController_13(query(this@RawGameController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value.toInt() != 0
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_14(query(this@RawGameController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun tryGetBatteryReport(): windows.devices.power.BatteryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameControllerBatteryInfo_6(query(this@RawGameController.ptr, guidOf(0xdcecc681u, 0x3963u, 0x4da6u, 0x955d553f3b6f6161uL)), out.ptr))
        out.value?.let { windows.devices.power.BatteryReport(it) }
    }
    val simpleHapticsControllers: windows.gaming.input.IVectorView_SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRawGameController2_6(query(this@RawGameController.ptr, guidOf(0x43c0c035u, 0xbb73u, 0x4756u, 0xa7873ed6bea617bduL)), out.ptr))
        out.value?.let { windows.gaming.input.IVectorView_SimpleHapticsController(it) }
    }
    val nonRoamableId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRawGameController2_7(query(this@RawGameController.ptr, guidOf(0x43c0c035u, 0xbb73u, 0x4756u, 0xa7873ed6bea617bduL)), out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRawGameController2_8(query(this@RawGameController.ptr, guidOf(0x43c0c035u, 0xbb73u, 0x4756u, 0xa7873ed6bea617bduL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cad6d91u, 0xa7e1u, 0x4f71u, 0x9a7833e9c5dfea62uL)
        fun onRawGameControllerAdded(handler: (Inspectable?, windows.gaming.input.RawGameController?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.RawGameController", guidOf(0xeb8d0792u, 0xe95au, 0x4b19u, 0xafc70a59f8bf759euL)), 6, 7, delegate2(guidOf(0x621c22u, 0x42e8u, 0x529fu, 0x9270836b32931d72uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.RawGameController(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onRawGameControllerRemoved(handler: (Inspectable?, windows.gaming.input.RawGameController?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.RawGameController", guidOf(0xeb8d0792u, 0xe95au, 0x4b19u, 0xafc70a59f8bf759euL)), 8, 9, delegate2(guidOf(0x621c22u, 0x42e8u, 0x529fu, 0x9270836b32931d72uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.RawGameController(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val rawGameControllers: windows.gaming.input.IVectorView_RawGameController? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRawGameControllerStatics_10(factory("Windows.Gaming.Input.RawGameController", guidOf(0xeb8d0792u, 0xe95au, 0x4b19u, 0xafc70a59f8bf759euL)), out.ptr))
            out.value?.let { windows.gaming.input.IVectorView_RawGameController(it) }
        }
    
        fun fromGameController(gameController: Inspectable?): windows.gaming.input.RawGameController? = memScoped {
            val q0 = gameController?.let { query(it.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRawGameControllerStatics_11(factory("Windows.Gaming.Input.RawGameController", guidOf(0xeb8d0792u, 0xe95au, 0x4b19u, 0xafc70a59f8bf759euL)), q0, out.ptr))
            out.value?.let { windows.gaming.input.RawGameController(it) }
        }
    
    }
}

object RequiredUINavigationButtons {
    const val None: Int = 0
    const val Menu: Int = 1
    const val View: Int = 2
    const val Accept: Int = 4
    const val Cancel: Int = 8
    const val Up: Int = 16
    const val Down: Int = 32
    const val Left: Int = 64
    const val Right: Int = 128
}

private fun abiIUINavigationController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class UINavigationReading(val timestamp: ULong, val requiredButtons: UInt, val optionalButtons: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = timestamp
        fieldAt<UIntVar>(memory, 8L).value = requiredButtons
        fieldAt<UIntVar>(memory, 12L).value = optionalButtons
    }

    companion object {
        fun read(memory: COpaquePointer): UINavigationReading = UINavigationReading(fieldAt<ULongVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 8L).value, fieldAt<UIntVar>(memory, 12L).value)
    }
}

private fun abiIUINavigationController_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUINavigationController_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IVectorView_UINavigationController: CValue<GUID> get() = guidOf(0x684b9e5au, 0x2dc2u, 0x54fcu, 0xadf55ca8f6871425uL)

class IVectorView_UINavigationController(ptr: COpaquePointer) : ComVector<windows.gaming.input.UINavigationController?>(ptr) {
    override operator fun get(index: UInt): windows.gaming.input.UINavigationController? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9223(ptr, index, out.ptr))
        out.value?.let { windows.gaming.input.UINavigationController(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x684b9e5au, 0x2dc2u, 0x54fcu, 0xadf55ca8f6871425uL)
    }
}

private fun abiIUINavigationControllerStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUINavigationControllerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UINavigationController(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getCurrentReading(): windows.gaming.input.UINavigationReading = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIUINavigationController_6(ptr, out))
        windows.gaming.input.UINavigationReading.read(out)
    }
    fun getOptionalButtonLabel(button: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUINavigationController_7(ptr, button, out.ptr))
        out.value
    }
    fun getRequiredButtonLabel(button: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUINavigationController_8(ptr, button, out.ptr))
        out.value
    }
    fun onHeadsetConnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UINavigationController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 6, 7, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHeadsetDisconnected(handler: (windows.gaming.input.IGameController?, windows.gaming.input.Headset?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UINavigationController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 8, 9, delegate2(guidOf(0x7b2f2b7u, 0x8825u, 0x5c4eu, 0xa052fcfedf3aeea1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.gaming.input.Headset(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUserChanged(handler: (windows.gaming.input.IGameController?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@UINavigationController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), 10, 11, delegate2(guidOf(0xcb753f2cu, 0x2f36u, 0x5a8fu, 0xadad057beae73aa4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.gaming.input.IGameController(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val headset: windows.gaming.input.Headset? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_12(query(this@UINavigationController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.gaming.input.Headset(it) }
    }
    val isWireless: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameController_13(query(this@UINavigationController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value.toInt() != 0
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameController_14(query(this@UINavigationController.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun tryGetBatteryReport(): windows.devices.power.BatteryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameControllerBatteryInfo_6(query(this@UINavigationController.ptr, guidOf(0xdcecc681u, 0x3963u, 0x4da6u, 0x955d553f3b6f6161uL)), out.ptr))
        out.value?.let { windows.devices.power.BatteryReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5aeefddu, 0xf50eu, 0x4a55u, 0x8cdcd33229548175uL)
        fun onUINavigationControllerAdded(handler: (Inspectable?, windows.gaming.input.UINavigationController?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.UINavigationController", guidOf(0x2f14930au, 0xf6f8u, 0x4a48u, 0x8d8994786cca0c2euL)), 6, 7, delegate2(guidOf(0x9eaec424u, 0x75c1u, 0x5871u, 0x8da9ce590c653045uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.UINavigationController(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onUINavigationControllerRemoved(handler: (Inspectable?, windows.gaming.input.UINavigationController?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Input.UINavigationController", guidOf(0x2f14930au, 0xf6f8u, 0x4a48u, 0x8d8994786cca0c2euL)), 8, 9, delegate2(guidOf(0x9eaec424u, 0x75c1u, 0x5871u, 0x8da9ce590c653045uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.gaming.input.UINavigationController(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val uINavigationControllers: windows.gaming.input.IVectorView_UINavigationController? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUINavigationControllerStatics_10(factory("Windows.Gaming.Input.UINavigationController", guidOf(0x2f14930au, 0xf6f8u, 0x4a48u, 0x8d8994786cca0c2euL)), out.ptr))
            out.value?.let { windows.gaming.input.IVectorView_UINavigationController(it) }
        }
    
        fun fromGameController(gameController: Inspectable?): windows.gaming.input.UINavigationController? = memScoped {
            val q0 = gameController?.let { query(it.ptr, guidOf(0x1baf6522u, 0x5f64u, 0x42c5u, 0x8267b9fe2215bfbduL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUINavigationControllerStatics2_6(factory("Windows.Gaming.Input.UINavigationController", guidOf(0xe0cb28e3u, 0xb20bu, 0x4b0bu, 0x9ed4f3d53cec0de4uL)), q0, out.ptr))
            out.value?.let { windows.gaming.input.UINavigationController(it) }
        }
    
    }
}

