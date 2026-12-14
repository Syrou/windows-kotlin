@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.gaming.input.forcefeedback

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIForceFeedbackEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForceFeedbackEffect_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIForceFeedbackEffect_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForceFeedbackEffect_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIForceFeedbackEffect_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIConditionForceEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIConditionForceEffect_7(self: COpaquePointer?, a0: Long, a1: Float, a2: Float, a3: Float, a4: Float, a5: Float, a6: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Float, Float, Float, Float, Float, Float) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6)

private fun abiIConditionForceEffectFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ConditionForceEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(effectKind: Int) : this(newConditionForceEffect0(effectKind))
    var gain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIForceFeedbackEffect_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIForceFeedbackEffect_7(ptr, value))
        }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIForceFeedbackEffect_8(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIForceFeedbackEffect_9(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIForceFeedbackEffect_10(ptr))
        Unit
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIConditionForceEffect_6(query(this@ConditionForceEffect.ptr, guidOf(0x32d1ea68u, 0x3695u, 0x4e69u, 0x85c0cd1944189140uL)), out.ptr))
        out.value
    }
    fun setParameters(direction: windows.foundation.numerics.Vector3, positiveCoefficient: Float, negativeCoefficient: Float, maxPositiveMagnitude: Float, maxNegativeMagnitude: Float, deadZone: Float, bias: Float): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        direction.write(s0)
        checkHresult(abiIConditionForceEffect_7(query(this@ConditionForceEffect.ptr, guidOf(0x32d1ea68u, 0x3695u, 0x4e69u, 0x85c0cd1944189140uL)), byValue(s0, 12L), positiveCoefficient, negativeCoefficient, maxPositiveMagnitude, maxNegativeMagnitude, deadZone, bias))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa17fba0cu, 0x2ae4u, 0x48c2u, 0x8063eabd0777cb89uL)
    }
}

private fun newConditionForceEffect0(effectKind: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIConditionForceEffectFactory_6(factory("Windows.Gaming.Input.ForceFeedback.ConditionForceEffect", guidOf(0x91a99264u, 0x1810u, 0x4eb6u, 0xa773bfd3b8cddbabuL)), effectKind, out.ptr))
    out.value!!
}

object ConditionForceEffectKind {
    const val Spring: Int = 0
    const val Damper: Int = 1
    const val Inertia: Int = 2
    const val Friction: Int = 3
}

private fun abiIConstantForceEffect_6(self: COpaquePointer?, a0: Long, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIConstantForceEffect_7(self: COpaquePointer?, a0: Long, a1: Float, a2: Float, a3: Float, a4: Long, a5: Long, a6: Long, a7: Long, a8: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Float, Float, Float, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, a7, a8.toInt())

class ConstantForceEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Gaming.Input.ForceFeedback.ConstantForceEffect"))
    var gain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIForceFeedbackEffect_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIForceFeedbackEffect_7(ptr, value))
        }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIForceFeedbackEffect_8(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIForceFeedbackEffect_9(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIForceFeedbackEffect_10(ptr))
        Unit
    }
    fun setParameters(vector: windows.foundation.numerics.Vector3, duration: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        vector.write(s0)
        val s1 = allocArray<LongVar>(1)
        duration.write(s1)
        checkHresult(abiIConstantForceEffect_6(query(this@ConstantForceEffect.ptr, guidOf(0x9bfa0140u, 0xf3c7u, 0x415cu, 0xb0680f068734bce0uL)), byValue(s0, 12L), byValue(s1, 8L)))
        Unit
    }
    fun setParametersWithEnvelope(vector: windows.foundation.numerics.Vector3, attackGain: Float, sustainGain: Float, releaseGain: Float, startDelay: windows.foundation.TimeSpan, attackDuration: windows.foundation.TimeSpan, sustainDuration: windows.foundation.TimeSpan, releaseDuration: windows.foundation.TimeSpan, repeatCount: UInt): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        vector.write(s0)
        val s4 = allocArray<LongVar>(1)
        startDelay.write(s4)
        val s5 = allocArray<LongVar>(1)
        attackDuration.write(s5)
        val s6 = allocArray<LongVar>(1)
        sustainDuration.write(s6)
        val s7 = allocArray<LongVar>(1)
        releaseDuration.write(s7)
        checkHresult(abiIConstantForceEffect_7(query(this@ConstantForceEffect.ptr, guidOf(0x9bfa0140u, 0xf3c7u, 0x415cu, 0xb0680f068734bce0uL)), byValue(s0, 12L), attackGain, sustainGain, releaseGain, byValue(s4, 8L), byValue(s5, 8L), byValue(s6, 8L), byValue(s7, 8L), repeatCount))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa17fba0cu, 0x2ae4u, 0x48c2u, 0x8063eabd0777cb89uL)
    }
}

object ForceFeedbackEffectAxes {
    const val None: Int = 0
    const val X: Int = 1
    const val Y: Int = 2
    const val Z: Int = 4
}

object ForceFeedbackEffectState {
    const val Stopped: Int = 0
    const val Running: Int = 1
    const val Paused: Int = 2
    const val Faulted: Int = 3
}

object ForceFeedbackLoadEffectResult {
    const val Succeeded: Int = 0
    const val EffectStorageFull: Int = 1
    const val EffectNotSupported: Int = 2
}

private fun abiIForceFeedbackMotor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForceFeedbackMotor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForceFeedbackMotor_8(self: COpaquePointer?, a0: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIForceFeedbackMotor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForceFeedbackMotor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ForceFeedbackLoadEffectResult: CValue<GUID> get() = guidOf(0x21f834fcu, 0xe845u, 0x5ab9u, 0xbf859534e2397798uL)

private fun abiIForceFeedbackMotor_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIForceFeedbackMotor_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIForceFeedbackMotor_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIForceFeedbackMotor_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIForceFeedbackMotor_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForceFeedbackMotor_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForceFeedbackMotor_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIForceFeedbackMotor_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ForceFeedbackMotor(ptr: COpaquePointer) : Inspectable(ptr) {
    val areEffectsPaused: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIForceFeedbackMotor_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var masterGain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIForceFeedbackMotor_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIForceFeedbackMotor_8(ptr, value))
        }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIForceFeedbackMotor_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedAxes: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIForceFeedbackMotor_10(ptr, out.ptr))
        out.value
    }
    suspend fun loadEffectAsync(effect: Inspectable?): Int {
        val operation = memScoped {
            val q0 = effect?.let { query(it.ptr, guidOf(0xa17fba0cu, 0x2ae4u, 0x48c2u, 0x8063eabd0777cb89uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIForceFeedbackMotor_11(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf8220a41u, 0xf738u, 0x51e8u, 0x89ba76bbd66158cbuL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun pauseAllEffects(): Unit = memScoped {
        checkHresult(abiIForceFeedbackMotor_12(ptr))
        Unit
    }
    fun resumeAllEffects(): Unit = memScoped {
        checkHresult(abiIForceFeedbackMotor_13(ptr))
        Unit
    }
    fun stopAllEffects(): Unit = memScoped {
        checkHresult(abiIForceFeedbackMotor_14(ptr))
        Unit
    }
    suspend fun tryDisableAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIForceFeedbackMotor_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryEnableAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIForceFeedbackMotor_16(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryResetAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIForceFeedbackMotor_17(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }
    suspend fun tryUnloadEffectAsync(effect: Inspectable?): Boolean {
        val operation = memScoped {
            val q0 = effect?.let { query(it.ptr, guidOf(0xa17fba0cu, 0x2ae4u, 0x48c2u, 0x8063eabd0777cb89uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIForceFeedbackMotor_18(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d3d417cu, 0xa5eau, 0x4516u, 0x80262b00f74ef6e5uL)
    }
}

class IForceFeedbackEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    var gain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIForceFeedbackEffect_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIForceFeedbackEffect_7(ptr, value))
        }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIForceFeedbackEffect_8(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIForceFeedbackEffect_9(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIForceFeedbackEffect_10(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa17fba0cu, 0x2ae4u, 0x48c2u, 0x8063eabd0777cb89uL)
    }
}

private fun abiIPeriodicForceEffect_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPeriodicForceEffect_7(self: COpaquePointer?, a0: Long, a1: Float, a2: Float, a3: Float, a4: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Float, Float, Float, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4)

private fun abiIPeriodicForceEffect_8(self: COpaquePointer?, a0: Long, a1: Float, a2: Float, a3: Float, a4: Float, a5: Float, a6: Float, a7: Long, a8: Long, a9: Long, a10: Long, a11: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Float, Float, Float, Float, Float, Float, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11.toInt())

private fun abiIPeriodicForceEffectFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class PeriodicForceEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(effectKind: Int) : this(newPeriodicForceEffect0(effectKind))
    var gain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIForceFeedbackEffect_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIForceFeedbackEffect_7(ptr, value))
        }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIForceFeedbackEffect_8(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIForceFeedbackEffect_9(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIForceFeedbackEffect_10(ptr))
        Unit
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPeriodicForceEffect_6(query(this@PeriodicForceEffect.ptr, guidOf(0x5c5138d7u, 0xfc75u, 0x4d52u, 0x9a0aefe4cab5fe64uL)), out.ptr))
        out.value
    }
    fun setParameters(vector: windows.foundation.numerics.Vector3, frequency: Float, phase: Float, bias: Float, duration: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        vector.write(s0)
        val s4 = allocArray<LongVar>(1)
        duration.write(s4)
        checkHresult(abiIPeriodicForceEffect_7(query(this@PeriodicForceEffect.ptr, guidOf(0x5c5138d7u, 0xfc75u, 0x4d52u, 0x9a0aefe4cab5fe64uL)), byValue(s0, 12L), frequency, phase, bias, byValue(s4, 8L)))
        Unit
    }
    fun setParametersWithEnvelope(vector: windows.foundation.numerics.Vector3, frequency: Float, phase: Float, bias: Float, attackGain: Float, sustainGain: Float, releaseGain: Float, startDelay: windows.foundation.TimeSpan, attackDuration: windows.foundation.TimeSpan, sustainDuration: windows.foundation.TimeSpan, releaseDuration: windows.foundation.TimeSpan, repeatCount: UInt): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        vector.write(s0)
        val s7 = allocArray<LongVar>(1)
        startDelay.write(s7)
        val s8 = allocArray<LongVar>(1)
        attackDuration.write(s8)
        val s9 = allocArray<LongVar>(1)
        sustainDuration.write(s9)
        val s10 = allocArray<LongVar>(1)
        releaseDuration.write(s10)
        checkHresult(abiIPeriodicForceEffect_8(query(this@PeriodicForceEffect.ptr, guidOf(0x5c5138d7u, 0xfc75u, 0x4d52u, 0x9a0aefe4cab5fe64uL)), byValue(s0, 12L), frequency, phase, bias, attackGain, sustainGain, releaseGain, byValue(s7, 8L), byValue(s8, 8L), byValue(s9, 8L), byValue(s10, 8L), repeatCount))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa17fba0cu, 0x2ae4u, 0x48c2u, 0x8063eabd0777cb89uL)
    }
}

private fun newPeriodicForceEffect0(effectKind: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPeriodicForceEffectFactory_6(factory("Windows.Gaming.Input.ForceFeedback.PeriodicForceEffect", guidOf(0x6f62eb1au, 0x9851u, 0x477bu, 0xb31835ecaa15070fuL)), effectKind, out.ptr))
    out.value!!
}

object PeriodicForceEffectKind {
    const val SquareWave: Int = 0
    const val SineWave: Int = 1
    const val TriangleWave: Int = 2
    const val SawtoothWaveUp: Int = 3
    const val SawtoothWaveDown: Int = 4
}

private fun abiIRampForceEffect_6(self: COpaquePointer?, a0: Long, a1: Long, a2: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIRampForceEffect_7(self: COpaquePointer?, a0: Long, a1: Long, a2: Float, a3: Float, a4: Float, a5: Long, a6: Long, a7: Long, a8: Long, a9: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Float, Float, Float, Long, Long, Long, Long, Int) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, a7, a8, a9.toInt())

class RampForceEffect(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Gaming.Input.ForceFeedback.RampForceEffect"))
    var gain: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIForceFeedbackEffect_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIForceFeedbackEffect_7(ptr, value))
        }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIForceFeedbackEffect_8(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIForceFeedbackEffect_9(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIForceFeedbackEffect_10(ptr))
        Unit
    }
    fun setParameters(startVector: windows.foundation.numerics.Vector3, endVector: windows.foundation.numerics.Vector3, duration: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        startVector.write(s0)
        val s1 = allocArray<LongVar>(2)
        endVector.write(s1)
        val s2 = allocArray<LongVar>(1)
        duration.write(s2)
        checkHresult(abiIRampForceEffect_6(query(this@RampForceEffect.ptr, guidOf(0xf1f81259u, 0x1ca6u, 0x4080u, 0xb56db43f3354d052uL)), byValue(s0, 12L), byValue(s1, 12L), byValue(s2, 8L)))
        Unit
    }
    fun setParametersWithEnvelope(startVector: windows.foundation.numerics.Vector3, endVector: windows.foundation.numerics.Vector3, attackGain: Float, sustainGain: Float, releaseGain: Float, startDelay: windows.foundation.TimeSpan, attackDuration: windows.foundation.TimeSpan, sustainDuration: windows.foundation.TimeSpan, releaseDuration: windows.foundation.TimeSpan, repeatCount: UInt): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        startVector.write(s0)
        val s1 = allocArray<LongVar>(2)
        endVector.write(s1)
        val s5 = allocArray<LongVar>(1)
        startDelay.write(s5)
        val s6 = allocArray<LongVar>(1)
        attackDuration.write(s6)
        val s7 = allocArray<LongVar>(1)
        sustainDuration.write(s7)
        val s8 = allocArray<LongVar>(1)
        releaseDuration.write(s8)
        checkHresult(abiIRampForceEffect_7(query(this@RampForceEffect.ptr, guidOf(0xf1f81259u, 0x1ca6u, 0x4080u, 0xb56db43f3354d052uL)), byValue(s0, 12L), byValue(s1, 12L), attackGain, sustainGain, releaseGain, byValue(s5, 8L), byValue(s6, 8L), byValue(s7, 8L), byValue(s8, 8L), repeatCount))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa17fba0cu, 0x2ae4u, 0x48c2u, 0x8063eabd0777cb89uL)
    }
}

