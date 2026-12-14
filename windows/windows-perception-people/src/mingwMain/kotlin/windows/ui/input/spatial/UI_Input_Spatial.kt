@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.input.spatial

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISpatialGestureRecognizer_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialGestureRecognizer_35(self: COpaquePointer?): Int = method(self, 35).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpatialGestureRecognizer_36(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISpatialGestureRecognizer_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialGestureRecognizerFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class SpatialGestureRecognizer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(settings: UInt) : this(newSpatialGestureRecognizer0(settings))
    fun onRecognitionStarted(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialRecognitionStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xf2bd99d6u, 0x99fau, 0x5599u, 0xa14a1f7a7a92e3d7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialRecognitionStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRecognitionEnded(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialRecognitionEndedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xafa7fad7u, 0x3fd7u, 0x5c81u, 0x8802195c523f6e7buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialRecognitionEndedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTapped(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialTappedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x630205a4u, 0x2f93u, 0x5022u, 0xb7b8c43ed428498auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialTappedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHoldStarted(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialHoldStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x7537dd12u, 0x2b8u, 0x5132u, 0x8ff790c80ef454d1uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialHoldStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHoldCompleted(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialHoldCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xe425d80eu, 0x8c18u, 0x5375u, 0xb6001dd7a11dba5euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialHoldCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHoldCanceled(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialHoldCanceledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x6a715963u, 0xc49fu, 0x5f3du, 0xbfec952700308860uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialHoldCanceledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationStarted(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialManipulationStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 18, 19, delegate2(guidOf(0xa123252bu, 0xcfe8u, 0x5cfbu, 0xb61cf2dc011eb12euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialManipulationStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationUpdated(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialManipulationUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0xcecbe023u, 0x3c49u, 0x530eu, 0xa0108c0c3cbd3088uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialManipulationUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationCompleted(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialManipulationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0x10dac914u, 0xbea2u, 0x5d67u, 0x8607dc470ea1dcd8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialManipulationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onManipulationCanceled(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialManipulationCanceledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0xb92a6754u, 0x3946u, 0x5353u, 0xb8f92a07eb0e8886uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialManipulationCanceledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNavigationStarted(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialNavigationStartedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0x5419cadcu, 0x2600u, 0x527bu, 0x93981744318d0618uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialNavigationStartedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNavigationUpdated(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialNavigationUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 28, 29, delegate2(guidOf(0xa7216b90u, 0xc175u, 0x5a28u, 0xb500a445f0751c5buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialNavigationUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNavigationCompleted(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialNavigationCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 30, 31, delegate2(guidOf(0xf0d459dfu, 0xebd3u, 0x5388u, 0xb0a95f44bcd6f58fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialNavigationCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onNavigationCanceled(handler: (windows.ui.input.spatial.SpatialGestureRecognizer?, windows.ui.input.spatial.SpatialNavigationCanceledEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 32, 33, delegate2(guidOf(0x9947ea8eu, 0xeb4du, 0x5f93u, 0x9fd92ade6470bc5duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialGestureRecognizer(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialNavigationCanceledEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun captureInteraction(interaction: windows.ui.input.spatial.SpatialInteraction?): Unit = memScoped {
        checkHresult(abiISpatialGestureRecognizer_34(ptr, interaction?.ptr))
        Unit
    }
    fun cancelPendingGestures(): Unit = memScoped {
        checkHresult(abiISpatialGestureRecognizer_35(ptr))
        Unit
    }
    fun trySetGestureSettings(settings: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialGestureRecognizer_36(ptr, settings, out.ptr))
        out.value.toInt() != 0
    }
    val gestureSettings: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISpatialGestureRecognizer_37(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71605bccu, 0xc35u, 0x4673u, 0xadbdcc04caa6ef45uL)
    }
}

private fun newSpatialGestureRecognizer0(settings: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpatialGestureRecognizerFactory_6(factory("Windows.UI.Input.Spatial.SpatialGestureRecognizer", guidOf(0x77214186u, 0x57b9u, 0x3150u, 0x8382698b24e264d0uL)), settings, out.ptr))
    out.value!!
}

object SpatialGestureSettings {
    const val None: Int = 0
    const val Tap: Int = 1
    const val DoubleTap: Int = 2
    const val Hold: Int = 4
    const val ManipulationTranslate: Int = 8
    const val NavigationX: Int = 16
    const val NavigationY: Int = 32
    const val NavigationZ: Int = 64
    const val NavigationRailsX: Int = 128
    const val NavigationRailsY: Int = 256
    const val NavigationRailsZ: Int = 512
}

private fun abiISpatialHoldCanceledEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialHoldCanceledEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialHoldCanceledEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5dfcb667u, 0x4caau, 0x4093u, 0x8c35b601a839f31buL)
    }
}

private fun abiISpatialHoldCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialHoldCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialHoldCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f64470bu, 0x4cfdu, 0x43dau, 0x8dc4e64552173971uL)
    }
}

private fun abiISpatialHoldStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialHoldStartedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpatialHoldStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialHoldStartedEventArgs_6(ptr, out.ptr))
        out.value
    }
    fun tryGetPointerPose(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.SpatialPointerPose? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialHoldStartedEventArgs_7(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialPointerPose(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e343d79u, 0xacb6u, 0x4144u, 0x86152cfba8a3cb3fuL)
    }
}

private fun abiISpatialInteraction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialInteraction(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceState: windows.ui.input.spatial.SpatialInteractionSourceState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteraction_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionSourceState(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc967639u, 0x88e6u, 0x4646u, 0x91124344aaec9dfauL)
    }
}

private fun abiISpatialInteractionController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionController_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionController_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionController_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionController_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IRandomAccessStreamWithContentType: CValue<GUID> get() = guidOf(0xc4a57c5eu, 0x32b0u, 0x55b3u, 0xad13ce1c23041ed6uL)

private fun abiISpatialInteractionController2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionController3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialInteractionController(ptr: COpaquePointer) : Inspectable(ptr) {
    val hasTouchpad: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionController_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val hasThumbstick: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionController_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val simpleHapticsController: windows.devices.haptics.SimpleHapticsController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionController_8(ptr, out.ptr))
        out.value?.let { windows.devices.haptics.SimpleHapticsController(it) }
    }
    val vendorId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiISpatialInteractionController_9(ptr, out.ptr))
        out.value
    }
    val productId: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiISpatialInteractionController_10(ptr, out.ptr))
        out.value
    }
    val version: UShort get() = memScoped {
        val out = alloc<UShortVar>()
        checkHresult(abiISpatialInteractionController_11(ptr, out.ptr))
        out.value
    }
    suspend fun tryGetRenderableModelAsync(): windows.storage.streams.IRandomAccessStreamWithContentType? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialInteractionController2_6(query(this@SpatialInteractionController.ptr, guidOf(0x35b6d924u, 0xc7a2u, 0x49b7u, 0xb72e5436b2fb8f9cuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3dddecf4u, 0x1d39u, 0x58e8u, 0x83b1dbed541c7f35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
            }
        }
    }
    fun tryGetBatteryReport(): windows.devices.power.BatteryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionController3_6(query(this@SpatialInteractionController.ptr, guidOf(0x628466a0u, 0x9d91u, 0x4a0bu, 0x888d165e670a8cd5uL)), out.ptr))
        out.value?.let { windows.devices.power.BatteryReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f0e5ba3u, 0x954u, 0x4e97u, 0x86c5e7f30b114dfduL)
    }
}

private fun abiISpatialInteractionControllerProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionControllerProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionControllerProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionControllerProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionControllerProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionControllerProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionControllerProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialInteractionControllerProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    val isTouchpadTouched: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionControllerProperties_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTouchpadPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionControllerProperties_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isThumbstickPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionControllerProperties_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val thumbstickX: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpatialInteractionControllerProperties_9(ptr, out.ptr))
        out.value
    }
    val thumbstickY: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpatialInteractionControllerProperties_10(ptr, out.ptr))
        out.value
    }
    val touchpadX: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpatialInteractionControllerProperties_11(ptr, out.ptr))
        out.value
    }
    val touchpadY: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpatialInteractionControllerProperties_12(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61056fb1u, 0x7ba9u, 0x4e35u, 0xb93f9272cba9b28buL)
    }
}

private fun abiISpatialInteractionDetectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionDetectedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialInteractionDetectedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionDetectedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialInteractionDetectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialInteractionDetectedEventArgs_6(ptr, out.ptr))
        out.value
    }
    fun tryGetPointerPose(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.SpatialPointerPose? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionDetectedEventArgs_7(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialPointerPose(it) }
    }
    val interaction: windows.ui.input.spatial.SpatialInteraction? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionDetectedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteraction(it) }
    }
    val interactionSource: windows.ui.input.spatial.SpatialInteractionSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionDetectedEventArgs2_6(query(this@SpatialInteractionDetectedEventArgs.ptr, guidOf(0x7b263e93u, 0x5f13u, 0x419cu, 0x97d5834678266aa6uL)), out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionSource(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75878e4u, 0x5961u, 0x3b41u, 0x9dfbcea5d89cc38auL)
    }
}

val IID_IVectorView_SpatialInteractionSourceState: CValue<GUID> get() = guidOf(0xdfdcf091u, 0x6e3cu, 0x5e5bu, 0xa19303acc414c921uL)

private fun abiIVectorView_1_6_22512(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_22513(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SpatialInteractionSourceState(ptr: COpaquePointer) : ComVector<windows.ui.input.spatial.SpatialInteractionSourceState?>(ptr) {
    override operator fun get(index: UInt): windows.ui.input.spatial.SpatialInteractionSourceState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22512(ptr, index, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionSourceState(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22513(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfdcf091u, 0x6e3cu, 0x5e5bu, 0xa19303acc414c921uL)
    }
}

private fun abiISpatialInteractionManager_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialInteractionManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionManagerStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class SpatialInteractionManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onSourceDetected(handler: (windows.ui.input.spatial.SpatialInteractionManager?, windows.ui.input.spatial.SpatialInteractionSourceEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xae831d66u, 0x70f0u, 0x5371u, 0x866fa3fc8b60e2d8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialInteractionManager(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialInteractionSourceEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceLost(handler: (windows.ui.input.spatial.SpatialInteractionManager?, windows.ui.input.spatial.SpatialInteractionSourceEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xae831d66u, 0x70f0u, 0x5371u, 0x866fa3fc8b60e2d8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialInteractionManager(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialInteractionSourceEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceUpdated(handler: (windows.ui.input.spatial.SpatialInteractionManager?, windows.ui.input.spatial.SpatialInteractionSourceEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xae831d66u, 0x70f0u, 0x5371u, 0x866fa3fc8b60e2d8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialInteractionManager(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialInteractionSourceEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourcePressed(handler: (windows.ui.input.spatial.SpatialInteractionManager?, windows.ui.input.spatial.SpatialInteractionSourceEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xae831d66u, 0x70f0u, 0x5371u, 0x866fa3fc8b60e2d8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialInteractionManager(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialInteractionSourceEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSourceReleased(handler: (windows.ui.input.spatial.SpatialInteractionManager?, windows.ui.input.spatial.SpatialInteractionSourceEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xae831d66u, 0x70f0u, 0x5371u, 0x866fa3fc8b60e2d8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialInteractionManager(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialInteractionSourceEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onInteractionDetected(handler: (windows.ui.input.spatial.SpatialInteractionManager?, windows.ui.input.spatial.SpatialInteractionDetectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xf223f8fu, 0xf220u, 0x5388u, 0x8fe6b3b7e7930987uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.input.spatial.SpatialInteractionManager(it) }
            val p1 = lent(a1) { windows.ui.input.spatial.SpatialInteractionDetectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getDetectedSourcesAtTimestamp(timeStamp: windows.perception.PerceptionTimestamp?): windows.ui.input.spatial.IVectorView_SpatialInteractionSourceState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionManager_18(ptr, timeStamp?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.IVectorView_SpatialInteractionSourceState(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32a64ea8u, 0xa15au, 0x3995u, 0xb8bd80513cb5adefuL)
        fun getForCurrentView(): windows.ui.input.spatial.SpatialInteractionManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialInteractionManagerStatics_6(factory("Windows.UI.Input.Spatial.SpatialInteractionManager", guidOf(0xe31fa6u, 0x8ca2u, 0x30bfu, 0x91fed9cb4a008990uL)), out.ptr))
            out.value?.let { windows.ui.input.spatial.SpatialInteractionManager(it) }
        }
    
        fun isSourceKindSupported(kind: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISpatialInteractionManagerStatics2_6(factory("Windows.UI.Input.Spatial.SpatialInteractionManager", guidOf(0x93f16c52u, 0xb88au, 0x5929u, 0x8d7c48cb948b081cuL)), kind, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object SpatialInteractionPressKind {
    const val None: Int = 0
    const val Select: Int = 1
    const val Menu: Int = 2
    const val Grasp: Int = 3
    const val Touchpad: Int = 4
    const val Thumbstick: Int = 5
}

private fun abiISpatialInteractionSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSource2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSource2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSource2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSource2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSource2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialInteractionSource3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSource4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_HandMeshObserver: CValue<GUID> get() = guidOf(0xbfeea40u, 0x9b97u, 0x5abfu, 0xaf9e2e6367a50bf8uL)

private fun abiISpatialInteractionSource4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialInteractionSource(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISpatialInteractionSource_6(ptr, out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialInteractionSource_7(ptr, out.ptr))
        out.value
    }
    val isPointingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionSource2_6(query(this@SpatialInteractionSource.ptr, guidOf(0xe4c5b70cu, 0x470u, 0x4028u, 0x88c0a0eb44d34efeuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isMenuSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionSource2_7(query(this@SpatialInteractionSource.ptr, guidOf(0xe4c5b70cu, 0x470u, 0x4028u, 0x88c0a0eb44d34efeuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isGraspSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionSource2_8(query(this@SpatialInteractionSource.ptr, guidOf(0xe4c5b70cu, 0x470u, 0x4028u, 0x88c0a0eb44d34efeuL)), out.ptr))
        out.value.toInt() != 0
    }
    val controller: windows.ui.input.spatial.SpatialInteractionController? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSource2_9(query(this@SpatialInteractionSource.ptr, guidOf(0xe4c5b70cu, 0x470u, 0x4028u, 0x88c0a0eb44d34efeuL)), out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionController(it) }
    }
    fun tryGetStateAtTimestamp(timestamp: windows.perception.PerceptionTimestamp?): windows.ui.input.spatial.SpatialInteractionSourceState? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSource2_10(query(this@SpatialInteractionSource.ptr, guidOf(0xe4c5b70cu, 0x470u, 0x4028u, 0x88c0a0eb44d34efeuL)), timestamp?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionSourceState(it) }
    }
    val handedness: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialInteractionSource3_6(query(this@SpatialInteractionSource.ptr, guidOf(0x406d9f9u, 0x9afdu, 0x44f9u, 0x85dc700023a962e3uL)), out.ptr))
        out.value
    }
    fun tryCreateHandMeshObserver(): windows.perception.people.HandMeshObserver? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSource4_6(query(this@SpatialInteractionSource.ptr, guidOf(0x73bc4du, 0xdf66u, 0x5a91u, 0xa2bacea3e5c58a19uL)), out.ptr))
        out.value?.let { windows.perception.people.HandMeshObserver(it) }
    }
    suspend fun tryCreateHandMeshObserverAsync(): windows.perception.people.HandMeshObserver? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialInteractionSource4_7(query(this@SpatialInteractionSource.ptr, guidOf(0x73bc4du, 0xdf66u, 0x5a91u, 0xa2bacea3e5c58a19uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x75e7a8a7u, 0xb66du, 0x5e6bu, 0xa060eef7002d9e62uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.perception.people.HandMeshObserver(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb5433bau, 0xb0b3u, 0x3148u, 0x9f3be9f5de568f5duL)
    }
}

private fun abiISpatialInteractionSourceEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialInteractionSourceEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: windows.ui.input.spatial.SpatialInteractionSourceState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionSourceState(it) }
    }
    val pressKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialInteractionSourceEventArgs2_6(query(this@SpatialInteractionSourceEventArgs.ptr, guidOf(0xd8b4b467u, 0xe648u, 0x4d52u, 0xab49e0d227199f63uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23b786cfu, 0xec23u, 0x3979u, 0xb27ceb0e12feb7c7uL)
    }
}

object SpatialInteractionSourceHandedness {
    const val Unspecified: Int = 0
    const val Left: Int = 1
    const val Right: Int = 2
}

object SpatialInteractionSourceKind {
    const val Other: Int = 0
    const val Hand: Int = 1
    const val Voice: Int = 2
    const val Controller: Int = 3
}

val IID_IReference_Vector3: CValue<GUID> get() = guidOf(0x1ee770ffu, 0xc954u, 0x59cau, 0xa7546199a9be282cuL)

private fun abiIReference_1_6_22529(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Vector3(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_22529(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ee770ffu, 0xc954u, 0x59cau, 0xa7546199a9be282cuL)
    }
}

private fun abiISpatialInteractionSourceLocation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceLocation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Quaternion: CValue<GUID> get() = guidOf(0xb27004bbu, 0xc014u, 0x5dceu, 0x9a21799c5a3c1461uL)

class IReference_Quaternion(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.numerics.Quaternion get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_22529(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb27004bbu, 0xc014u, 0x5dceu, 0x9a21799c5a3c1461uL)
    }
}

private fun abiISpatialInteractionSourceLocation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceLocation3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceLocation3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceLocation3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialInteractionSourceLocation(ptr: COpaquePointer) : Inspectable(ptr) {
    val position: windows.ui.input.spatial.IReference_Vector3? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceLocation_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.IReference_Vector3(it) }
    }
    val velocity: windows.ui.input.spatial.IReference_Vector3? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceLocation_7(ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.IReference_Vector3(it) }
    }
    val orientation: windows.ui.input.spatial.IReference_Quaternion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceLocation2_6(query(this@SpatialInteractionSourceLocation.ptr, guidOf(0x4c671045u, 0x3917u, 0x40fcu, 0xa9ac31c9cf5ff91buL)), out.ptr))
        out.value?.let { windows.ui.input.spatial.IReference_Quaternion(it) }
    }
    val positionAccuracy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialInteractionSourceLocation3_6(query(this@SpatialInteractionSourceLocation.ptr, guidOf(0x6702e65eu, 0xe915u, 0x4cfbu, 0x9c1b0538efc86687uL)), out.ptr))
        out.value
    }
    val angularVelocity: windows.ui.input.spatial.IReference_Vector3? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceLocation3_7(query(this@SpatialInteractionSourceLocation.ptr, guidOf(0x6702e65eu, 0xe915u, 0x4cfbu, 0x9c1b0538efc86687uL)), out.ptr))
        out.value?.let { windows.ui.input.spatial.IReference_Vector3(it) }
    }
    val sourcePointerPose: windows.ui.input.spatial.SpatialPointerInteractionSourcePose? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceLocation3_8(query(this@SpatialInteractionSourceLocation.ptr, guidOf(0x6702e65eu, 0xe915u, 0x4cfbu, 0x9c1b0538efc86687uL)), out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialPointerInteractionSourcePose(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea4696c4u, 0x7e8bu, 0x30cau, 0xbcc5c77189cea30auL)
    }
}

object SpatialInteractionSourcePositionAccuracy {
    const val High: Int = 0
    const val Approximate: Int = 1
}

private fun abiISpatialInteractionSourceProperties_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialInteractionSourceProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceProperties_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpatialInteractionSourceProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    fun tryGetSourceLossMitigationDirection(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.IReference_Vector3? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceProperties_6(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.IReference_Vector3(it) }
    }
    val sourceLossRisk: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpatialInteractionSourceProperties_7(ptr, out.ptr))
        out.value
    }
    fun tryGetLocation(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.SpatialInteractionSourceLocation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceProperties_8(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionSourceLocation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5604542u, 0x3ef7u, 0x3222u, 0x9f5363c9cb7e3bc7uL)
    }
}

private fun abiISpatialInteractionSourceState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceState_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceState_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceState_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceState_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialInteractionSourceState2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceState2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceState2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceState2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceState2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialInteractionSourceState3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialInteractionSourceState(ptr: COpaquePointer) : Inspectable(ptr) {
    val source: windows.ui.input.spatial.SpatialInteractionSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceState_6(ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionSource(it) }
    }
    val properties: windows.ui.input.spatial.SpatialInteractionSourceProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceState_7(ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionSourceProperties(it) }
    }
    val isPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionSourceState_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val timestamp: windows.perception.PerceptionTimestamp? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceState_9(ptr, out.ptr))
        out.value?.let { windows.perception.PerceptionTimestamp(it) }
    }
    fun tryGetPointerPose(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.SpatialPointerPose? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceState_10(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialPointerPose(it) }
    }
    val isSelectPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionSourceState2_6(query(this@SpatialInteractionSourceState.ptr, guidOf(0x45f6d0bdu, 0x1773u, 0x492eu, 0x9ba38ac1cbe77c08uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isMenuPressed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionSourceState2_7(query(this@SpatialInteractionSourceState.ptr, guidOf(0x45f6d0bdu, 0x1773u, 0x492eu, 0x9ba38ac1cbe77c08uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isGrasped: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialInteractionSourceState2_8(query(this@SpatialInteractionSourceState.ptr, guidOf(0x45f6d0bdu, 0x1773u, 0x492eu, 0x9ba38ac1cbe77c08uL)), out.ptr))
        out.value.toInt() != 0
    }
    val selectPressedValue: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpatialInteractionSourceState2_9(query(this@SpatialInteractionSourceState.ptr, guidOf(0x45f6d0bdu, 0x1773u, 0x492eu, 0x9ba38ac1cbe77c08uL)), out.ptr))
        out.value
    }
    val controllerProperties: windows.ui.input.spatial.SpatialInteractionControllerProperties? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceState2_10(query(this@SpatialInteractionSourceState.ptr, guidOf(0x45f6d0bdu, 0x1773u, 0x492eu, 0x9ba38ac1cbe77c08uL)), out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialInteractionControllerProperties(it) }
    }
    fun tryGetHandPose(): windows.perception.people.HandPose? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialInteractionSourceState3_6(query(this@SpatialInteractionSourceState.ptr, guidOf(0xf2f00bc2u, 0xbd2bu, 0x4a01u, 0xa8fb323e0158527cuL)), out.ptr))
        out.value?.let { windows.perception.people.HandPose(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5c475efu, 0x4b63u, 0x37ecu, 0x98b99fc652b9d2f2uL)
    }
}

private fun abiISpatialManipulationCanceledEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialManipulationCanceledEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialManipulationCanceledEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d40d1cbu, 0xe7dau, 0x4220u, 0xb0bf819301674780uL)
    }
}

private fun abiISpatialManipulationCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialManipulationCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpatialManipulationCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialManipulationCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }
    fun tryGetCumulativeDelta(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.SpatialManipulationDelta? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialManipulationCompletedEventArgs_7(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialManipulationDelta(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5086802u, 0xf301u, 0x4343u, 0x92502fbaa5f87a37uL)
    }
}

private fun abiISpatialManipulationDelta_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialManipulationDelta(ptr: COpaquePointer) : Inspectable(ptr) {
    val translation: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialManipulationDelta_6(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7ec967au, 0xd123u, 0x3a81u, 0xa15b992923dcbe91uL)
    }
}

private fun abiISpatialManipulationStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialManipulationStartedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpatialManipulationStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialManipulationStartedEventArgs_6(ptr, out.ptr))
        out.value
    }
    fun tryGetPointerPose(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.SpatialPointerPose? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialManipulationStartedEventArgs_7(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialPointerPose(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1d6bbceu, 0x42a5u, 0x377bu, 0xada6d28e3d384737uL)
    }
}

private fun abiISpatialManipulationUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialManipulationUpdatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpatialManipulationUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialManipulationUpdatedEventArgs_6(ptr, out.ptr))
        out.value
    }
    fun tryGetCumulativeDelta(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.SpatialManipulationDelta? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialManipulationUpdatedEventArgs_7(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialManipulationDelta(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f230b9bu, 0x60c6u, 0x4dc6u, 0xbdc99f4a6f15fe49uL)
    }
}

private fun abiISpatialNavigationCanceledEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialNavigationCanceledEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialNavigationCanceledEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xce503edcu, 0xe8a5u, 0x46f0u, 0x92d43c122b35112auL)
    }
}

private fun abiISpatialNavigationCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialNavigationCompletedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialNavigationCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialNavigationCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val normalizedOffset: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialNavigationCompletedEventArgs_7(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12e80b7u, 0xaf3bu, 0x42c2u, 0x9e41baaa0e721f3auL)
    }
}

private fun abiISpatialNavigationStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialNavigationStartedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialNavigationStartedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialNavigationStartedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialNavigationStartedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialNavigationStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialNavigationStartedEventArgs_6(ptr, out.ptr))
        out.value
    }
    fun tryGetPointerPose(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.SpatialPointerPose? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialNavigationStartedEventArgs_7(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialPointerPose(it) }
    }
    val isNavigatingX: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialNavigationStartedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isNavigatingY: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialNavigationStartedEventArgs_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isNavigatingZ: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialNavigationStartedEventArgs_10(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x754a348au, 0xfb64u, 0x4656u, 0x8ebd9deecaafe475uL)
    }
}

private fun abiISpatialNavigationUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialNavigationUpdatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialNavigationUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialNavigationUpdatedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val normalizedOffset: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialNavigationUpdatedEventArgs_7(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b713fd7u, 0x839du, 0x4a74u, 0x873245466fc044b5uL)
    }
}

private fun abiISpatialPointerInteractionSourcePose_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialPointerInteractionSourcePose_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialPointerInteractionSourcePose_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialPointerInteractionSourcePose2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialPointerInteractionSourcePose2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialPointerInteractionSourcePose(ptr: COpaquePointer) : Inspectable(ptr) {
    val position: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialPointerInteractionSourcePose_6(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val forwardDirection: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialPointerInteractionSourcePose_7(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val upDirection: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialPointerInteractionSourcePose_8(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val orientation: windows.foundation.numerics.Quaternion get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialPointerInteractionSourcePose2_6(query(this@SpatialPointerInteractionSourcePose.ptr, guidOf(0xeccd86b8u, 0x52dbu, 0x469fu, 0x9e3f80c47f74bce9uL)), out))
        windows.foundation.numerics.Quaternion.read(out)
    }
    val positionAccuracy: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialPointerInteractionSourcePose2_7(query(this@SpatialPointerInteractionSourcePose.ptr, guidOf(0xeccd86b8u, 0x52dbu, 0x469fu, 0x9e3f80c47f74bce9uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7104307u, 0x2c2bu, 0x4d3au, 0x92a780ced7c4a0d0uL)
    }
}

private fun abiISpatialPointerPose_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialPointerPose_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialPointerPose2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialPointerPose3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialPointerPose3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialPointerPoseStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class SpatialPointerPose(ptr: COpaquePointer) : Inspectable(ptr) {
    val timestamp: windows.perception.PerceptionTimestamp? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialPointerPose_6(ptr, out.ptr))
        out.value?.let { windows.perception.PerceptionTimestamp(it) }
    }
    val head: windows.perception.people.HeadPose? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialPointerPose_7(ptr, out.ptr))
        out.value?.let { windows.perception.people.HeadPose(it) }
    }
    fun tryGetInteractionSourcePose(source: windows.ui.input.spatial.SpatialInteractionSource?): windows.ui.input.spatial.SpatialPointerInteractionSourcePose? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialPointerPose2_6(query(this@SpatialPointerPose.ptr, guidOf(0x9d202b17u, 0x954eu, 0x4e0cu, 0x96d1b6790b6fc2fduL)), source?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialPointerInteractionSourcePose(it) }
    }
    val eyes: windows.perception.people.EyesPose? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialPointerPose3_6(query(this@SpatialPointerPose.ptr, guidOf(0x6342f3f0u, 0xec49u, 0x5b4bu, 0xb8d1d16cbb16be84uL)), out.ptr))
        out.value?.let { windows.perception.people.EyesPose(it) }
    }
    val isHeadCapturedBySystem: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialPointerPose3_7(query(this@SpatialPointerPose.ptr, guidOf(0x6342f3f0u, 0xec49u, 0x5b4bu, 0xb8d1d16cbb16be84uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6953a42eu, 0xc17eu, 0x357du, 0x97a17269d0ed2d10uL)
        fun tryGetAtTimestamp(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, timestamp: windows.perception.PerceptionTimestamp?): windows.ui.input.spatial.SpatialPointerPose? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialPointerPoseStatics_6(factory("Windows.UI.Input.Spatial.SpatialPointerPose", guidOf(0xa25591a9u, 0xaca1u, 0x3ee0u, 0x9816785cfb2e3fb8uL)), coordinateSystem?.ptr, timestamp?.ptr, out.ptr))
            out.value?.let { windows.ui.input.spatial.SpatialPointerPose(it) }
        }
    
    }
}

private fun abiISpatialRecognitionEndedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialRecognitionEndedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialRecognitionEndedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe35f5cbu, 0x3f75u, 0x43f3u, 0xac81d1dc2df9b1fbuL)
    }
}

private fun abiISpatialRecognitionStartedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialRecognitionStartedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialRecognitionStartedEventArgs_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class SpatialRecognitionStartedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialRecognitionStartedEventArgs_6(ptr, out.ptr))
        out.value
    }
    fun tryGetPointerPose(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.SpatialPointerPose? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialRecognitionStartedEventArgs_7(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialPointerPose(it) }
    }
    fun isGesturePossible(gesture: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialRecognitionStartedEventArgs_8(ptr, gesture, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24da128fu, 0x8u, 0x4a6du, 0xaa502a76f9cfb264uL)
    }
}

private fun abiISpatialTappedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialTappedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialTappedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialTappedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val interactionSourceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialTappedEventArgs_6(ptr, out.ptr))
        out.value
    }
    fun tryGetPointerPose(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.ui.input.spatial.SpatialPointerPose? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialTappedEventArgs_7(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.ui.input.spatial.SpatialPointerPose(it) }
    }
    val tapCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISpatialTappedEventArgs_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x296d83deu, 0xf444u, 0x4aa1u, 0xb2bf9dc88d567da6uL)
    }
}

