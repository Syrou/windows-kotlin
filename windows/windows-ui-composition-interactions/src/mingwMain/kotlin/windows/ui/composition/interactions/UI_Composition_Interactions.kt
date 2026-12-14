@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.composition.interactions

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICompositionConditionalValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionConditionalValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionConditionalValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionConditionalValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionConditionalValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CompositionConditionalValue(ptr: COpaquePointer) : Inspectable(ptr) {
    var condition: windows.ui.composition.ExpressionAnimation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionConditionalValue_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ExpressionAnimation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionConditionalValue_7(ptr, value?.ptr))
        }
    var value: windows.ui.composition.ExpressionAnimation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICompositionConditionalValue_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ExpressionAnimation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiICompositionConditionalValue_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43250538u, 0xeb73u, 0x4561u, 0xa71d1a43eaeb7a9buL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.interactions.CompositionConditionalValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICompositionConditionalValueStatics_6(factory("Windows.UI.Composition.Interactions.CompositionConditionalValue", guidOf(0x90c4b72u, 0x8467u, 0x4d0au, 0x9065ac46b80a5522uL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.interactions.CompositionConditionalValue(it) }
        }
    
    }
}

private fun abiICompositionInteractionSourceCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionInteractionSourceCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionInteractionSourceCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICompositionInteractionSourceCollection_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterator_ICompositionInteractionSource: CValue<GUID> get() = guidOf(0x20259ef3u, 0x9f4bu, 0x5257u, 0x85816d3eabbbd690uL)

private fun abiIIterator_1_6_21388(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_21389(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_21390(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_ICompositionInteractionSource(ptr: COpaquePointer) : ComIterator<windows.ui.composition.interactions.ICompositionInteractionSource?>(ptr) {
    override val current: windows.ui.composition.interactions.ICompositionInteractionSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_21388(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.ICompositionInteractionSource(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_21389(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_21390(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20259ef3u, 0x9f4bu, 0x5257u, 0x85816d3eabbbd690uL)
    }
}

private fun abiIIterable_1_6_21391(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CompositionInteractionSourceCollection(ptr: COpaquePointer) : ComIterable<windows.ui.composition.interactions.ICompositionInteractionSource?>(ptr) {
    val count: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICompositionInteractionSourceCollection_6(ptr, out.ptr))
        out.value
    }
    fun add(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x43b2431u, 0x6e3u, 0x495au, 0xba54409f0017fac0uL)) }
        checkHresult(abiICompositionInteractionSourceCollection_7(ptr, q0))
        Unit
    }
    fun remove(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x43b2431u, 0x6e3u, 0x495au, 0xba54409f0017fac0uL)) }
        checkHresult(abiICompositionInteractionSourceCollection_8(ptr, q0))
        Unit
    }
    fun removeAll(): Unit = memScoped {
        checkHresult(abiICompositionInteractionSourceCollection_9(ptr))
        Unit
    }
    override fun first(): windows.ui.composition.interactions.IIterator_ICompositionInteractionSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_21391(query(this@CompositionInteractionSourceCollection.ptr, guidOf(0x17c50e21u, 0xcb70u, 0x5a2bu, 0xb797a8dc01a99113uL)), out.ptr))
        out.value?.let { windows.ui.composition.interactions.IIterator_ICompositionInteractionSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b468e4bu, 0xa5bfu, 0x47d8u, 0xa5473894155a158cuL)
    }
}

class ICompositionInteractionSource(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43b2431u, 0x6e3u, 0x495au, 0xba54409f0017fac0uL)
    }
}

private fun abiIInteractionTrackerOwner_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInteractionTrackerOwner_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInteractionTrackerOwner_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInteractionTrackerOwner_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInteractionTrackerOwner_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInteractionTrackerOwner_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IInteractionTrackerOwner(ptr: COpaquePointer) : Inspectable(ptr) {
    fun customAnimationStateEntered(sender: windows.ui.composition.interactions.InteractionTracker?, args: windows.ui.composition.interactions.InteractionTrackerCustomAnimationStateEnteredArgs?): Unit = memScoped {
        checkHresult(abiIInteractionTrackerOwner_6(ptr, sender?.ptr, args?.ptr))
        Unit
    }
    fun idleStateEntered(sender: windows.ui.composition.interactions.InteractionTracker?, args: windows.ui.composition.interactions.InteractionTrackerIdleStateEnteredArgs?): Unit = memScoped {
        checkHresult(abiIInteractionTrackerOwner_7(ptr, sender?.ptr, args?.ptr))
        Unit
    }
    fun inertiaStateEntered(sender: windows.ui.composition.interactions.InteractionTracker?, args: windows.ui.composition.interactions.InteractionTrackerInertiaStateEnteredArgs?): Unit = memScoped {
        checkHresult(abiIInteractionTrackerOwner_8(ptr, sender?.ptr, args?.ptr))
        Unit
    }
    fun interactingStateEntered(sender: windows.ui.composition.interactions.InteractionTracker?, args: windows.ui.composition.interactions.InteractionTrackerInteractingStateEnteredArgs?): Unit = memScoped {
        checkHresult(abiIInteractionTrackerOwner_9(ptr, sender?.ptr, args?.ptr))
        Unit
    }
    fun requestIgnored(sender: windows.ui.composition.interactions.InteractionTracker?, args: windows.ui.composition.interactions.InteractionTrackerRequestIgnoredArgs?): Unit = memScoped {
        checkHresult(abiIInteractionTrackerOwner_10(ptr, sender?.ptr, args?.ptr))
        Unit
    }
    fun valuesChanged(sender: windows.ui.composition.interactions.InteractionTracker?, args: windows.ui.composition.interactions.InteractionTrackerValuesChangedArgs?): Unit = memScoped {
        checkHresult(abiIInteractionTrackerOwner_11(ptr, sender?.ptr, args?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb2e8af3u, 0x4debu, 0x4e53u, 0xb29cb06c9f96d651uL)
    }
}

object InteractionBindingAxisModes {
    const val None: Int = 0
    const val PositionX: Int = 1
    const val PositionY: Int = 2
    const val Scale: Int = 4
}

object InteractionChainingMode {
    const val Auto: Int = 0
    const val Always: Int = 1
    const val Never: Int = 2
}

private fun abiIInteractionSourceConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionSourceConfiguration_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInteractionSourceConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionSourceConfiguration_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIInteractionSourceConfiguration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionSourceConfiguration_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class InteractionSourceConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    var positionXSourceMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionSourceConfiguration_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionSourceConfiguration_7(ptr, value))
        }
    var positionYSourceMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionSourceConfiguration_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionSourceConfiguration_9(ptr, value))
        }
    var scaleSourceMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionSourceConfiguration_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionSourceConfiguration_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa78347e5u, 0xa9d1u, 0x4d02u, 0x985eb930cd0b9da4uL)
    }
}

object InteractionSourceMode {
    const val Disabled: Int = 0
    const val EnabledWithInertia: Int = 1
    const val EnabledWithoutInertia: Int = 2
}

object InteractionSourceRedirectionMode {
    const val Disabled: Int = 0
    const val Enabled: Int = 1
}

private fun abiIInteractionTracker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInteractionTracker_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_11(self: COpaquePointer?, a0: Float): Int = method(self, 11).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInteractionTracker_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIInteractionTracker_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_15(self: COpaquePointer?, a0: Float): Int = method(self, 15).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIInteractionTracker_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Vector3: CValue<GUID> get() = guidOf(0x1ee770ffu, 0xc954u, 0x59cau, 0xa7546199a9be282cuL)

private fun abiIReference_1_6_21418(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Vector3(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_21418(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ee770ffu, 0xc954u, 0x59cau, 0xa7546199a9be282cuL)
    }
}

private fun abiIInteractionTracker_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Single: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)

class IReference_Single(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIReference_1_6_21418(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)
    }
}

private fun abiIInteractionTracker_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_27(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 27).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIInteractionTracker_28(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 28).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

val IID_IIterable_InteractionTrackerInertiaModifier: CValue<GUID> get() = guidOf(0x9a245c40u, 0xaae6u, 0x59fbu, 0x87f54bb05599f0b1uL)

val IID_IIterator_InteractionTrackerInertiaModifier: CValue<GUID> get() = guidOf(0x46617d87u, 0x2cd2u, 0x5e31u, 0x9a30ea86f8aa7ca1uL)

class IIterator_InteractionTrackerInertiaModifier(ptr: COpaquePointer) : ComIterator<windows.ui.composition.interactions.InteractionTrackerInertiaModifier?>(ptr) {
    override val current: windows.ui.composition.interactions.InteractionTrackerInertiaModifier? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_21388(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.InteractionTrackerInertiaModifier(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_21389(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_21390(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46617d87u, 0x2cd2u, 0x5e31u, 0x9a30ea86f8aa7ca1uL)
    }
}

class IIterable_InteractionTrackerInertiaModifier(ptr: COpaquePointer) : ComIterable<windows.ui.composition.interactions.InteractionTrackerInertiaModifier?>(ptr) {
    override fun first(): windows.ui.composition.interactions.IIterator_InteractionTrackerInertiaModifier? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_21391(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.IIterator_InteractionTrackerInertiaModifier(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a245c40u, 0xaae6u, 0x59fbu, 0x87f54bb05599f0b1uL)
    }
}

private fun abiIInteractionTracker_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker_32(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInteractionTracker_33(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInteractionTracker_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInteractionTracker_35(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIInteractionTracker_36(self: COpaquePointer?, a0: Float, a1: Long, a2: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIInteractionTracker_37(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIInteractionTracker_38(self: COpaquePointer?, a0: Float, a1: Long, a2: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Float, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

val IID_IIterable_CompositionConditionalValue: CValue<GUID> get() = guidOf(0xb268447bu, 0xf519u, 0x5ce5u, 0x89cdb7e1bc5652eeuL)

val IID_IIterator_CompositionConditionalValue: CValue<GUID> get() = guidOf(0x8a75b02du, 0x3991u, 0x55a6u, 0xbfe282cb7dd65b98uL)

class IIterator_CompositionConditionalValue(ptr: COpaquePointer) : ComIterator<windows.ui.composition.interactions.CompositionConditionalValue?>(ptr) {
    override val current: windows.ui.composition.interactions.CompositionConditionalValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_21388(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.CompositionConditionalValue(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_21389(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_21390(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a75b02du, 0x3991u, 0x55a6u, 0xbfe282cb7dd65b98uL)
    }
}

class IIterable_CompositionConditionalValue(ptr: COpaquePointer) : ComIterable<windows.ui.composition.interactions.CompositionConditionalValue?>(ptr) {
    override fun first(): windows.ui.composition.interactions.IIterator_CompositionConditionalValue? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_21391(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.IIterator_CompositionConditionalValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb268447bu, 0xf519u, 0x5ce5u, 0x89cdb7e1bc5652eeuL)
    }
}

private fun abiIInteractionTracker2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_InteractionTrackerVector2InertiaModifier: CValue<GUID> get() = guidOf(0x3aeacfd8u, 0xc7f1u, 0x580cu, 0xa23b99666e42e62buL)

val IID_IIterator_InteractionTrackerVector2InertiaModifier: CValue<GUID> get() = guidOf(0x7762caabu, 0x5b42u, 0x5958u, 0x9f4906aefd43ad75uL)

class IIterator_InteractionTrackerVector2InertiaModifier(ptr: COpaquePointer) : ComIterator<windows.ui.composition.interactions.InteractionTrackerVector2InertiaModifier?>(ptr) {
    override val current: windows.ui.composition.interactions.InteractionTrackerVector2InertiaModifier? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_21388(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.InteractionTrackerVector2InertiaModifier(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_21389(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_21390(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7762caabu, 0x5b42u, 0x5958u, 0x9f4906aefd43ad75uL)
    }
}

class IIterable_InteractionTrackerVector2InertiaModifier(ptr: COpaquePointer) : ComIterable<windows.ui.composition.interactions.InteractionTrackerVector2InertiaModifier?>(ptr) {
    override fun first(): windows.ui.composition.interactions.IIterator_InteractionTrackerVector2InertiaModifier? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_21391(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.IIterator_InteractionTrackerVector2InertiaModifier(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3aeacfd8u, 0xc7f1u, 0x580cu, 0xa23b99666e42e62buL)
    }
}

private fun abiIInteractionTracker3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker4_6(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIInteractionTracker4_7(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIInteractionTracker4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTracker5_6(self: COpaquePointer?, a0: Long, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIInteractionTrackerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInteractionTrackerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIInteractionTrackerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIInteractionTrackerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class InteractionTracker(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSources: windows.ui.composition.interactions.CompositionInteractionSourceCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTracker_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.CompositionInteractionSourceCollection(it) }
    }
    val isPositionRoundingSuggested: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInteractionTracker_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var maxPosition: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInteractionTracker_8(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIInteractionTracker_9(ptr, byValue(s0, 12L)))
        }
    var maxScale: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInteractionTracker_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionTracker_11(ptr, value))
        }
    var minPosition: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInteractionTracker_12(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiIInteractionTracker_13(ptr, byValue(s0, 12L)))
        }
    var minScale: Float
        get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInteractionTracker_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionTracker_15(ptr, value))
        }
    val naturalRestingPosition: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInteractionTracker_16(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val naturalRestingScale: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInteractionTracker_17(ptr, out.ptr))
        out.value
    }
    val owner: windows.ui.composition.interactions.IInteractionTrackerOwner? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTracker_18(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.IInteractionTrackerOwner(it) }
    }
    val position: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInteractionTracker_19(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    var positionInertiaDecayRate: windows.ui.composition.interactions.IReference_Vector3?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTracker_20(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.IReference_Vector3(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x1ee770ffu, 0xc954u, 0x59cau, 0xa7546199a9be282cuL)) }
            checkHresult(abiIInteractionTracker_21(ptr, q0))
        }
    val positionVelocityInPixelsPerSecond: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInteractionTracker_22(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val scale: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInteractionTracker_23(ptr, out.ptr))
        out.value
    }
    var scaleInertiaDecayRate: windows.ui.composition.interactions.IReference_Single?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTracker_24(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.IReference_Single(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x719cc2bau, 0x3e76u, 0x5defu, 0x9f1a38d85a145ea8uL)) }
            checkHresult(abiIInteractionTracker_25(ptr, q0))
        }
    val scaleVelocityInPercentPerSecond: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInteractionTracker_26(ptr, out.ptr))
        out.value
    }
    fun adjustPositionXIfGreaterThanThreshold(adjustment: Float, positionThreshold: Float): Unit = memScoped {
        checkHresult(abiIInteractionTracker_27(ptr, adjustment, positionThreshold))
        Unit
    }
    fun adjustPositionYIfGreaterThanThreshold(adjustment: Float, positionThreshold: Float): Unit = memScoped {
        checkHresult(abiIInteractionTracker_28(ptr, adjustment, positionThreshold))
        Unit
    }
    fun configurePositionXInertiaModifiers(modifiers: Inspectable?): Unit = memScoped {
        val q0 = modifiers?.let { query(it.ptr, guidOf(0x9a245c40u, 0xaae6u, 0x59fbu, 0x87f54bb05599f0b1uL)) }
        checkHresult(abiIInteractionTracker_29(ptr, q0))
        Unit
    }
    fun configurePositionYInertiaModifiers(modifiers: Inspectable?): Unit = memScoped {
        val q0 = modifiers?.let { query(it.ptr, guidOf(0x9a245c40u, 0xaae6u, 0x59fbu, 0x87f54bb05599f0b1uL)) }
        checkHresult(abiIInteractionTracker_30(ptr, q0))
        Unit
    }
    fun configureScaleInertiaModifiers(modifiers: Inspectable?): Unit = memScoped {
        val q0 = modifiers?.let { query(it.ptr, guidOf(0x9a245c40u, 0xaae6u, 0x59fbu, 0x87f54bb05599f0b1uL)) }
        checkHresult(abiIInteractionTracker_31(ptr, q0))
        Unit
    }
    fun tryUpdatePosition(value0: windows.foundation.numerics.Vector3): Int = memScoped {
        val s0 = allocArray<LongVar>(2)
        value0.write(s0)
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTracker_32(ptr, byValue(s0, 12L), out.ptr))
        out.value
    }
    fun tryUpdatePositionBy(amount: windows.foundation.numerics.Vector3): Int = memScoped {
        val s0 = allocArray<LongVar>(2)
        amount.write(s0)
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTracker_33(ptr, byValue(s0, 12L), out.ptr))
        out.value
    }
    fun tryUpdatePositionWithAnimation(animation: windows.ui.composition.CompositionAnimation?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTracker_34(ptr, animation?.ptr, out.ptr))
        out.value
    }
    fun tryUpdatePositionWithAdditionalVelocity(velocityInPixelsPerSecond: windows.foundation.numerics.Vector3): Int = memScoped {
        val s0 = allocArray<LongVar>(2)
        velocityInPixelsPerSecond.write(s0)
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTracker_35(ptr, byValue(s0, 12L), out.ptr))
        out.value
    }
    fun tryUpdateScale(value0: Float, centerPoint: windows.foundation.numerics.Vector3): Int = memScoped {
        val s1 = allocArray<LongVar>(2)
        centerPoint.write(s1)
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTracker_36(ptr, value0, byValue(s1, 12L), out.ptr))
        out.value
    }
    fun tryUpdateScaleWithAnimation(animation: windows.ui.composition.CompositionAnimation?, centerPoint: windows.foundation.numerics.Vector3): Int = memScoped {
        val s1 = allocArray<LongVar>(2)
        centerPoint.write(s1)
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTracker_37(ptr, animation?.ptr, byValue(s1, 12L), out.ptr))
        out.value
    }
    fun tryUpdateScaleWithAdditionalVelocity(velocityInPercentPerSecond: Float, centerPoint: windows.foundation.numerics.Vector3): Int = memScoped {
        val s1 = allocArray<LongVar>(2)
        centerPoint.write(s1)
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTracker_38(ptr, velocityInPercentPerSecond, byValue(s1, 12L), out.ptr))
        out.value
    }
    fun configureCenterPointXInertiaModifiers(conditionalValues: Inspectable?): Unit = memScoped {
        val q0 = conditionalValues?.let { query(it.ptr, guidOf(0xb268447bu, 0xf519u, 0x5ce5u, 0x89cdb7e1bc5652eeuL)) }
        checkHresult(abiIInteractionTracker2_6(query(this@InteractionTracker.ptr, guidOf(0x25769a3eu, 0xce6du, 0x448cu, 0x838692620d240756uL)), q0))
        Unit
    }
    fun configureCenterPointYInertiaModifiers(conditionalValues: Inspectable?): Unit = memScoped {
        val q0 = conditionalValues?.let { query(it.ptr, guidOf(0xb268447bu, 0xf519u, 0x5ce5u, 0x89cdb7e1bc5652eeuL)) }
        checkHresult(abiIInteractionTracker2_7(query(this@InteractionTracker.ptr, guidOf(0x25769a3eu, 0xce6du, 0x448cu, 0x838692620d240756uL)), q0))
        Unit
    }
    fun configureVector2PositionInertiaModifiers(modifiers: Inspectable?): Unit = memScoped {
        val q0 = modifiers?.let { query(it.ptr, guidOf(0x3aeacfd8u, 0xc7f1u, 0x580cu, 0xa23b99666e42e62buL)) }
        checkHresult(abiIInteractionTracker3_6(query(this@InteractionTracker.ptr, guidOf(0xe6c5d7a2u, 0x5c4bu, 0x42c6u, 0x84b7f69441b18091uL)), q0))
        Unit
    }
    fun tryUpdatePosition(value0: windows.foundation.numerics.Vector3, option: Int): Int = memScoped {
        val s0 = allocArray<LongVar>(2)
        value0.write(s0)
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTracker4_6(query(this@InteractionTracker.ptr, guidOf(0xebd222bcu, 0x4afu, 0x4ac7u, 0x847d06ea36e80a16uL)), byValue(s0, 12L), option, out.ptr))
        out.value
    }
    fun tryUpdatePositionBy(amount: windows.foundation.numerics.Vector3, option: Int): Int = memScoped {
        val s0 = allocArray<LongVar>(2)
        amount.write(s0)
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTracker4_7(query(this@InteractionTracker.ptr, guidOf(0xebd222bcu, 0x4afu, 0x4ac7u, 0x847d06ea36e80a16uL)), byValue(s0, 12L), option, out.ptr))
        out.value
    }
    val isInertiaFromImpulse: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInteractionTracker4_8(query(this@InteractionTracker.ptr, guidOf(0xebd222bcu, 0x4afu, 0x4ac7u, 0x847d06ea36e80a16uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun tryUpdatePosition(value0: windows.foundation.numerics.Vector3, option: Int, posUpdateOption: Int): Int = memScoped {
        val s0 = allocArray<LongVar>(2)
        value0.write(s0)
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTracker5_6(query(this@InteractionTracker.ptr, guidOf(0xd3ef5da2u, 0xa254u, 0x40e4u, 0x88d544e4e16b5809uL)), byValue(s0, 12L), option, posUpdateOption, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a8e8cb1u, 0x1000u, 0x4416u, 0x8363cc27fb877308uL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.interactions.InteractionTracker? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInteractionTrackerStatics_6(factory("Windows.UI.Composition.Interactions.InteractionTracker", guidOf(0xbba5d7b7u, 0x6590u, 0x4498u, 0x8d6ceb62b514c92auL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.interactions.InteractionTracker(it) }
        }
    
        fun createWithOwner(compositor: windows.ui.composition.Compositor?, owner: Inspectable?): windows.ui.composition.interactions.InteractionTracker? = memScoped {
            val q1 = owner?.let { query(it.ptr, guidOf(0xdb2e8af3u, 0x4debu, 0x4e53u, 0xb29cb06c9f96d651uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInteractionTrackerStatics_7(factory("Windows.UI.Composition.Interactions.InteractionTracker", guidOf(0xbba5d7b7u, 0x6590u, 0x4498u, 0x8d6ceb62b514c92auL)), compositor?.ptr, q1, out.ptr))
            out.value?.let { windows.ui.composition.interactions.InteractionTracker(it) }
        }
    
        fun setBindingMode(boundTracker1: windows.ui.composition.interactions.InteractionTracker?, boundTracker2: windows.ui.composition.interactions.InteractionTracker?, axisMode: UInt): Unit = memScoped {
            checkHresult(abiIInteractionTrackerStatics2_6(factory("Windows.UI.Composition.Interactions.InteractionTracker", guidOf(0x35e53720u, 0x46b7u, 0x5cb0u, 0xb505f3d6884a6163uL)), boundTracker1?.ptr, boundTracker2?.ptr, axisMode))
            Unit
        }
    
        fun getBindingMode(boundTracker1: windows.ui.composition.interactions.InteractionTracker?, boundTracker2: windows.ui.composition.interactions.InteractionTracker?): UInt = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIInteractionTrackerStatics2_7(factory("Windows.UI.Composition.Interactions.InteractionTracker", guidOf(0x35e53720u, 0x46b7u, 0x5cb0u, 0xb505f3d6884a6163uL)), boundTracker1?.ptr, boundTracker2?.ptr, out.ptr))
            out.value
        }
    
    }
}

object InteractionTrackerClampingOption {
    const val Auto: Int = 0
    const val Disabled: Int = 1
}

private fun abiIInteractionTrackerCustomAnimationStateEnteredArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerCustomAnimationStateEnteredArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InteractionTrackerCustomAnimationStateEnteredArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTrackerCustomAnimationStateEnteredArgs_6(ptr, out.ptr))
        out.value
    }
    val isFromBinding: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInteractionTrackerCustomAnimationStateEnteredArgs2_6(query(this@InteractionTrackerCustomAnimationStateEnteredArgs.ptr, guidOf(0x47d579b7u, 0x985u, 0x5e99u, 0xb0242f32c380c1a4uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d1c8cf1u, 0xd7b0u, 0x434cu, 0xa5d22d7611864834uL)
    }
}

private fun abiIInteractionTrackerIdleStateEnteredArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerIdleStateEnteredArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InteractionTrackerIdleStateEnteredArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTrackerIdleStateEnteredArgs_6(ptr, out.ptr))
        out.value
    }
    val isFromBinding: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInteractionTrackerIdleStateEnteredArgs2_6(query(this@InteractionTrackerIdleStateEnteredArgs.ptr, guidOf(0xf2e771edu, 0xb803u, 0x5137u, 0x94351c96e48721e9uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50012faau, 0x1510u, 0x4142u, 0xa1a5019b09f8857buL)
    }
}

class InteractionTrackerInertiaModifier(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0e2c920u, 0x26b4u, 0x4da2u, 0x8b615e683979bbe2uL)
    }
}

private fun abiIInteractionTrackerInertiaMotion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaMotion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaMotion_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaMotion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaMotionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class InteractionTrackerInertiaMotion(ptr: COpaquePointer) : Inspectable(ptr) {
    var condition: windows.ui.composition.ExpressionAnimation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTrackerInertiaMotion_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ExpressionAnimation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionTrackerInertiaMotion_7(ptr, value?.ptr))
        }
    var motion: windows.ui.composition.ExpressionAnimation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTrackerInertiaMotion_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ExpressionAnimation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionTrackerInertiaMotion_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4922fdcu, 0xf154u, 0x4cb8u, 0xbf33cc1ba611e6dbuL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.interactions.InteractionTrackerInertiaMotion? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInteractionTrackerInertiaMotionStatics_6(factory("Windows.UI.Composition.Interactions.InteractionTrackerInertiaMotion", guidOf(0x8cc83dd6u, 0xba7bu, 0x431au, 0x844b6eac9130f99auL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.interactions.InteractionTrackerInertiaMotion(it) }
        }
    
    }
}

private fun abiIInteractionTrackerInertiaNaturalMotion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaNaturalMotion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaNaturalMotion_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaNaturalMotion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaNaturalMotionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class InteractionTrackerInertiaNaturalMotion(ptr: COpaquePointer) : Inspectable(ptr) {
    var condition: windows.ui.composition.ExpressionAnimation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTrackerInertiaNaturalMotion_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ExpressionAnimation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionTrackerInertiaNaturalMotion_7(ptr, value?.ptr))
        }
    var naturalMotion: windows.ui.composition.ScalarNaturalMotionAnimation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTrackerInertiaNaturalMotion_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ScalarNaturalMotionAnimation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionTrackerInertiaNaturalMotion_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70acdaaeu, 0x27dcu, 0x48edu, 0xa3c36d61c9a029d2uL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.interactions.InteractionTrackerInertiaNaturalMotion? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInteractionTrackerInertiaNaturalMotionStatics_6(factory("Windows.UI.Composition.Interactions.InteractionTrackerInertiaNaturalMotion", guidOf(0xcfda55b0u, 0x5e3eu, 0x4289u, 0x932dee5f50e74283uL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.interactions.InteractionTrackerInertiaNaturalMotion(it) }
        }
    
    }
}

private fun abiIInteractionTrackerInertiaRestingValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaRestingValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaRestingValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaRestingValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaRestingValueStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class InteractionTrackerInertiaRestingValue(ptr: COpaquePointer) : Inspectable(ptr) {
    var condition: windows.ui.composition.ExpressionAnimation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTrackerInertiaRestingValue_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ExpressionAnimation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionTrackerInertiaRestingValue_7(ptr, value?.ptr))
        }
    var restingValue: windows.ui.composition.ExpressionAnimation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTrackerInertiaRestingValue_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ExpressionAnimation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionTrackerInertiaRestingValue_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86f7ec09u, 0x5096u, 0x4170u, 0x9cc8df2fe101bb93uL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.interactions.InteractionTrackerInertiaRestingValue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInteractionTrackerInertiaRestingValueStatics_6(factory("Windows.UI.Composition.Interactions.InteractionTrackerInertiaRestingValue", guidOf(0x18ed4699u, 0x745u, 0x4096u, 0xbcab3a4e99569bcfuL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.interactions.InteractionTrackerInertiaRestingValue(it) }
        }
    
    }
}

private fun abiIInteractionTrackerInertiaStateEnteredArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaStateEnteredArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaStateEnteredArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaStateEnteredArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaStateEnteredArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaStateEnteredArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaStateEnteredArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaStateEnteredArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInertiaStateEnteredArgs3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InteractionTrackerInertiaStateEnteredArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val modifiedRestingPosition: windows.ui.composition.interactions.IReference_Vector3? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTrackerInertiaStateEnteredArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.IReference_Vector3(it) }
    }
    val modifiedRestingScale: windows.ui.composition.interactions.IReference_Single? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTrackerInertiaStateEnteredArgs_7(ptr, out.ptr))
        out.value?.let { windows.ui.composition.interactions.IReference_Single(it) }
    }
    val naturalRestingPosition: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInteractionTrackerInertiaStateEnteredArgs_8(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val naturalRestingScale: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInteractionTrackerInertiaStateEnteredArgs_9(ptr, out.ptr))
        out.value
    }
    val positionVelocityInPixelsPerSecond: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInteractionTrackerInertiaStateEnteredArgs_10(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val requestId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTrackerInertiaStateEnteredArgs_11(ptr, out.ptr))
        out.value
    }
    val scaleVelocityInPercentPerSecond: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInteractionTrackerInertiaStateEnteredArgs_12(ptr, out.ptr))
        out.value
    }
    val isInertiaFromImpulse: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInteractionTrackerInertiaStateEnteredArgs2_6(query(this@InteractionTrackerInertiaStateEnteredArgs.ptr, guidOf(0xb1eb32f6u, 0xc26cu, 0x41f6u, 0xa189fabc22b323ccuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isFromBinding: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInteractionTrackerInertiaStateEnteredArgs3_6(query(this@InteractionTrackerInertiaStateEnteredArgs.ptr, guidOf(0x48ac1c2fu, 0x47bdu, 0x59afu, 0xa58c79bd2eb9ef71uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87108cf2u, 0xe7ffu, 0x4f7du, 0x9ffdd72f1e409b63uL)
    }
}

private fun abiIInteractionTrackerInteractingStateEnteredArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerInteractingStateEnteredArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InteractionTrackerInteractingStateEnteredArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTrackerInteractingStateEnteredArgs_6(ptr, out.ptr))
        out.value
    }
    val isFromBinding: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIInteractionTrackerInteractingStateEnteredArgs2_6(query(this@InteractionTrackerInteractingStateEnteredArgs.ptr, guidOf(0x509652d6u, 0xd488u, 0x59cdu, 0x819ff52310295b11uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7263939u, 0xa17bu, 0x4011u, 0x99fdb5c24f143748uL)
    }
}

object InteractionTrackerPositionUpdateOption {
    const val Default: Int = 0
    const val AllowActiveCustomScaleAnimation: Int = 1
}

private fun abiIInteractionTrackerRequestIgnoredArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InteractionTrackerRequestIgnoredArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTrackerRequestIgnoredArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80dd82f1u, 0xce25u, 0x488fu, 0x91ddcb6455ccff2euL)
    }
}

private fun abiIInteractionTrackerValuesChangedArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerValuesChangedArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerValuesChangedArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class InteractionTrackerValuesChangedArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val position: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIInteractionTrackerValuesChangedArgs_6(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val requestId: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIInteractionTrackerValuesChangedArgs_7(ptr, out.ptr))
        out.value
    }
    val scale: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIInteractionTrackerValuesChangedArgs_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf1578efu, 0xd3dfu, 0x4501u, 0xb9e6f02fb22f73d0uL)
    }
}

class InteractionTrackerVector2InertiaModifier(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87e08ab0u, 0x3086u, 0x4853u, 0xa4b777882ad5d7e3uL)
    }
}

private fun abiIInteractionTrackerVector2InertiaNaturalMotion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerVector2InertiaNaturalMotion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerVector2InertiaNaturalMotion_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerVector2InertiaNaturalMotion_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInteractionTrackerVector2InertiaNaturalMotionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class InteractionTrackerVector2InertiaNaturalMotion(ptr: COpaquePointer) : Inspectable(ptr) {
    var condition: windows.ui.composition.ExpressionAnimation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTrackerVector2InertiaNaturalMotion_6(ptr, out.ptr))
        out.value?.let { windows.ui.composition.ExpressionAnimation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionTrackerVector2InertiaNaturalMotion_7(ptr, value?.ptr))
        }
    var naturalMotion: windows.ui.composition.Vector2NaturalMotionAnimation?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIInteractionTrackerVector2InertiaNaturalMotion_8(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Vector2NaturalMotionAnimation(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIInteractionTrackerVector2InertiaNaturalMotion_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f17695cu, 0x162du, 0x4c07u, 0x9400c282b28276cauL)
        fun create(compositor: windows.ui.composition.Compositor?): windows.ui.composition.interactions.InteractionTrackerVector2InertiaNaturalMotion? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIInteractionTrackerVector2InertiaNaturalMotionStatics_6(factory("Windows.UI.Composition.Interactions.InteractionTrackerVector2InertiaNaturalMotion", guidOf(0x82001a48u, 0x9c0u, 0x434fu, 0x8189141c66df362fuL)), compositor?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.interactions.InteractionTrackerVector2InertiaNaturalMotion(it) }
        }
    
    }
}

private fun abiIVisualInteractionSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVisualInteractionSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVisualInteractionSource_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVisualInteractionSource_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVisualInteractionSource_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVisualInteractionSource_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVisualInteractionSource_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVisualInteractionSource_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVisualInteractionSource_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVisualInteractionSource_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSource3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualInteractionSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVisualInteractionSourceStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class VisualInteractionSource(ptr: COpaquePointer) : Inspectable(ptr) {
    var isPositionXRailsEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVisualInteractionSource_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVisualInteractionSource_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isPositionYRailsEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVisualInteractionSource_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVisualInteractionSource_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var manipulationRedirectionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisualInteractionSource_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisualInteractionSource_11(ptr, value))
        }
    var positionXChainingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisualInteractionSource_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisualInteractionSource_13(ptr, value))
        }
    var positionXSourceMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisualInteractionSource_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisualInteractionSource_15(ptr, value))
        }
    var positionYChainingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisualInteractionSource_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisualInteractionSource_17(ptr, value))
        }
    var positionYSourceMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisualInteractionSource_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisualInteractionSource_19(ptr, value))
        }
    var scaleChainingMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisualInteractionSource_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisualInteractionSource_21(ptr, value))
        }
    var scaleSourceMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVisualInteractionSource_22(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVisualInteractionSource_23(ptr, value))
        }
    val source: windows.ui.composition.Visual? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualInteractionSource_24(ptr, out.ptr))
        out.value?.let { windows.ui.composition.Visual(it) }
    }
    fun tryRedirectForManipulation(pointerPoint: windows.ui.input.PointerPoint?): Unit = memScoped {
        checkHresult(abiIVisualInteractionSource_25(ptr, pointerPoint?.ptr))
        Unit
    }
    val deltaPosition: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVisualInteractionSource2_6(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val deltaScale: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVisualInteractionSource2_7(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), out.ptr))
        out.value
    }
    val position: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVisualInteractionSource2_8(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val positionVelocity: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVisualInteractionSource2_9(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val scale: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVisualInteractionSource2_10(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), out.ptr))
        out.value
    }
    val scaleVelocity: Float get() = memScoped {
        val out = alloc<FloatVar>()
        checkHresult(abiIVisualInteractionSource2_11(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), out.ptr))
        out.value
    }
    fun configureCenterPointXModifiers(conditionalValues: Inspectable?): Unit = memScoped {
        val q0 = conditionalValues?.let { query(it.ptr, guidOf(0xb268447bu, 0xf519u, 0x5ce5u, 0x89cdb7e1bc5652eeuL)) }
        checkHresult(abiIVisualInteractionSource2_12(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), q0))
        Unit
    }
    fun configureCenterPointYModifiers(conditionalValues: Inspectable?): Unit = memScoped {
        val q0 = conditionalValues?.let { query(it.ptr, guidOf(0xb268447bu, 0xf519u, 0x5ce5u, 0x89cdb7e1bc5652eeuL)) }
        checkHresult(abiIVisualInteractionSource2_13(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), q0))
        Unit
    }
    fun configureDeltaPositionXModifiers(conditionalValues: Inspectable?): Unit = memScoped {
        val q0 = conditionalValues?.let { query(it.ptr, guidOf(0xb268447bu, 0xf519u, 0x5ce5u, 0x89cdb7e1bc5652eeuL)) }
        checkHresult(abiIVisualInteractionSource2_14(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), q0))
        Unit
    }
    fun configureDeltaPositionYModifiers(conditionalValues: Inspectable?): Unit = memScoped {
        val q0 = conditionalValues?.let { query(it.ptr, guidOf(0xb268447bu, 0xf519u, 0x5ce5u, 0x89cdb7e1bc5652eeuL)) }
        checkHresult(abiIVisualInteractionSource2_15(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), q0))
        Unit
    }
    fun configureDeltaScaleModifiers(conditionalValues: Inspectable?): Unit = memScoped {
        val q0 = conditionalValues?.let { query(it.ptr, guidOf(0xb268447bu, 0xf519u, 0x5ce5u, 0x89cdb7e1bc5652eeuL)) }
        checkHresult(abiIVisualInteractionSource2_16(query(this@VisualInteractionSource.ptr, guidOf(0xaa914893u, 0xa73cu, 0x414du, 0x80d0249bad2fbd93uL)), q0))
        Unit
    }
    val pointerWheelConfig: windows.ui.composition.interactions.InteractionSourceConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualInteractionSource3_6(query(this@VisualInteractionSource.ptr, guidOf(0xd941ef2au, 0xd5cu, 0x4057u, 0x92d7c9711533204fuL)), out.ptr))
        out.value?.let { windows.ui.composition.interactions.InteractionSourceConfiguration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca0e8a86u, 0xd8d6u, 0x4111u, 0xb08870347bd2b0eduL)
        fun create(source: windows.ui.composition.Visual?): windows.ui.composition.interactions.VisualInteractionSource? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualInteractionSourceStatics_6(factory("Windows.UI.Composition.Interactions.VisualInteractionSource", guidOf(0x369965e1u, 0x8645u, 0x4f75u, 0xba006479cd10c8e6uL)), source?.ptr, out.ptr))
            out.value?.let { windows.ui.composition.interactions.VisualInteractionSource(it) }
        }
    
        fun createFromIVisualElement(source: Inspectable?): windows.ui.composition.interactions.VisualInteractionSource? = memScoped {
            val q0 = source?.let { query(it.ptr, guidOf(0x1e64612u, 0x1d82u, 0x42f4u, 0x8e3fa722ded33fc7uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVisualInteractionSourceStatics2_6(factory("Windows.UI.Composition.Interactions.VisualInteractionSource", guidOf(0xa979c032u, 0x5764u, 0x55e0u, 0xbc1f0778786dcfdeuL)), q0, out.ptr))
            out.value?.let { windows.ui.composition.interactions.VisualInteractionSource(it) }
        }
    
    }
}

object VisualInteractionSourceRedirectionMode {
    const val Off: Int = 0
    const val CapableTouchpadOnly: Int = 1
    const val PointerWheelOnly: Int = 2
    const val CapableTouchpadAndPointerWheel: Int = 3
}

