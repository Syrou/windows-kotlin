@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.directmanipulation

import kotlinx.cinterop.*
import windows.runtime.*

const val DIRECTMANIPULATION_KEYBOARDFOCUS: UInt = 0xfffffffeu

const val DIRECTMANIPULATION_MOUSEFOCUS: UInt = 0xfffffffdu

val CLSID_VerticalIndicatorContent: CValue<GUID> get() = guidOf(0xa10b5f17u, 0xafe0u, 0x4aa2u, 0x91e93e7001d2e6b4uL)

val CLSID_HorizontalIndicatorContent: CValue<GUID> get() = guidOf(0xe7d18cf5u, 0x3ec7u, 0x44d5u, 0xa76b3770f3cf903duL)

val CLSID_VirtualViewportContent: CValue<GUID> get() = guidOf(0x3206a19au, 0x86f0u, 0x4cb4u, 0xa7f316e3b7e2d852uL)

val CLSID_DragDropConfigurationBehavior: CValue<GUID> get() = guidOf(0x9b01b3eu, 0xba6cu, 0x454du, 0x82e895e352329f23uL)

val CLSID_AutoScrollBehavior: CValue<GUID> get() = guidOf(0x26126a51u, 0x3c70u, 0x4c9au, 0xaec2948849eeb093uL)

val CLSID_DeferContactService: CValue<GUID> get() = guidOf(0xd7b67cf4u, 0x84bbu, 0x434eu, 0x86ae6592bbc9abd9uL)

val DCompManipulationCompositor: CValue<GUID> get() = guidOf(0x79dea627u, 0xa08au, 0x43acu, 0x8ef56900b9299126uL)

typealias DIRECTMANIPULATION_AUTOSCROLL_CONFIGURATION = Int

const val DIRECTMANIPULATION_AUTOSCROLL_CONFIGURATION_STOP: Int = 0

const val DIRECTMANIPULATION_AUTOSCROLL_CONFIGURATION_FORWARD: Int = 1

const val DIRECTMANIPULATION_AUTOSCROLL_CONFIGURATION_REVERSE: Int = 2

typealias DIRECTMANIPULATION_CONFIGURATION = Int

const val DIRECTMANIPULATION_CONFIGURATION_NONE: Int = 0

const val DIRECTMANIPULATION_CONFIGURATION_INTERACTION: Int = 1

const val DIRECTMANIPULATION_CONFIGURATION_TRANSLATION_X: Int = 2

const val DIRECTMANIPULATION_CONFIGURATION_TRANSLATION_Y: Int = 4

const val DIRECTMANIPULATION_CONFIGURATION_SCALING: Int = 16

const val DIRECTMANIPULATION_CONFIGURATION_TRANSLATION_INERTIA: Int = 32

const val DIRECTMANIPULATION_CONFIGURATION_SCALING_INERTIA: Int = 128

const val DIRECTMANIPULATION_CONFIGURATION_RAILS_X: Int = 256

const val DIRECTMANIPULATION_CONFIGURATION_RAILS_Y: Int = 512

typealias DIRECTMANIPULATION_DRAG_DROP_CONFIGURATION = Int

const val DIRECTMANIPULATION_DRAG_DROP_CONFIGURATION_VERTICAL: Int = 1

const val DIRECTMANIPULATION_DRAG_DROP_CONFIGURATION_HORIZONTAL: Int = 2

const val DIRECTMANIPULATION_DRAG_DROP_CONFIGURATION_SELECT_ONLY: Int = 16

const val DIRECTMANIPULATION_DRAG_DROP_CONFIGURATION_SELECT_DRAG: Int = 32

const val DIRECTMANIPULATION_DRAG_DROP_CONFIGURATION_HOLD_DRAG: Int = 64

typealias DIRECTMANIPULATION_DRAG_DROP_STATUS = Int

const val DIRECTMANIPULATION_DRAG_DROP_READY: Int = 0

const val DIRECTMANIPULATION_DRAG_DROP_PRESELECT: Int = 1

const val DIRECTMANIPULATION_DRAG_DROP_SELECTING: Int = 2

const val DIRECTMANIPULATION_DRAG_DROP_DRAGGING: Int = 3

const val DIRECTMANIPULATION_DRAG_DROP_CANCELLED: Int = 4

const val DIRECTMANIPULATION_DRAG_DROP_COMMITTED: Int = 5

typealias DIRECTMANIPULATION_GESTURE_CONFIGURATION = Int

const val DIRECTMANIPULATION_GESTURE_NONE: Int = 0

const val DIRECTMANIPULATION_GESTURE_DEFAULT: Int = 0

const val DIRECTMANIPULATION_GESTURE_CROSS_SLIDE_VERTICAL: Int = 8

const val DIRECTMANIPULATION_GESTURE_CROSS_SLIDE_HORIZONTAL: Int = 16

const val DIRECTMANIPULATION_GESTURE_PINCH_ZOOM: Int = 32

typealias DIRECTMANIPULATION_HITTEST_TYPE = Int

const val DIRECTMANIPULATION_HITTEST_TYPE_ASYNCHRONOUS: Int = 0

const val DIRECTMANIPULATION_HITTEST_TYPE_SYNCHRONOUS: Int = 1

const val DIRECTMANIPULATION_HITTEST_TYPE_AUTO_SYNCHRONOUS: Int = 2

typealias DIRECTMANIPULATION_HORIZONTALALIGNMENT = Int

const val DIRECTMANIPULATION_HORIZONTALALIGNMENT_NONE: Int = 0

const val DIRECTMANIPULATION_HORIZONTALALIGNMENT_LEFT: Int = 1

const val DIRECTMANIPULATION_HORIZONTALALIGNMENT_CENTER: Int = 2

const val DIRECTMANIPULATION_HORIZONTALALIGNMENT_RIGHT: Int = 4

const val DIRECTMANIPULATION_HORIZONTALALIGNMENT_UNLOCKCENTER: Int = 8

typealias DIRECTMANIPULATION_INPUT_MODE = Int

const val DIRECTMANIPULATION_INPUT_MODE_AUTOMATIC: Int = 0

const val DIRECTMANIPULATION_INPUT_MODE_MANUAL: Int = 1

typealias DIRECTMANIPULATION_INTERACTION_TYPE = Int

const val DIRECTMANIPULATION_INTERACTION_BEGIN: Int = 0

const val DIRECTMANIPULATION_INTERACTION_TYPE_MANIPULATION: Int = 1

const val DIRECTMANIPULATION_INTERACTION_TYPE_GESTURE_TAP: Int = 2

const val DIRECTMANIPULATION_INTERACTION_TYPE_GESTURE_HOLD: Int = 3

const val DIRECTMANIPULATION_INTERACTION_TYPE_GESTURE_CROSS_SLIDE: Int = 4

const val DIRECTMANIPULATION_INTERACTION_TYPE_GESTURE_PINCH_ZOOM: Int = 5

const val DIRECTMANIPULATION_INTERACTION_END: Int = 100

typealias DIRECTMANIPULATION_MOTION_TYPES = Int

const val DIRECTMANIPULATION_MOTION_NONE: Int = 0

const val DIRECTMANIPULATION_MOTION_TRANSLATEX: Int = 1

const val DIRECTMANIPULATION_MOTION_TRANSLATEY: Int = 2

const val DIRECTMANIPULATION_MOTION_ZOOM: Int = 4

const val DIRECTMANIPULATION_MOTION_CENTERX: Int = 16

const val DIRECTMANIPULATION_MOTION_CENTERY: Int = 32

const val DIRECTMANIPULATION_MOTION_ALL: Int = 55

typealias DIRECTMANIPULATION_SNAPPOINT_COORDINATE = Int

const val DIRECTMANIPULATION_COORDINATE_BOUNDARY: Int = 0

const val DIRECTMANIPULATION_COORDINATE_ORIGIN: Int = 1

const val DIRECTMANIPULATION_COORDINATE_MIRRORED: Int = 16

typealias DIRECTMANIPULATION_SNAPPOINT_TYPE = Int

const val DIRECTMANIPULATION_SNAPPOINT_MANDATORY: Int = 0

const val DIRECTMANIPULATION_SNAPPOINT_OPTIONAL: Int = 1

const val DIRECTMANIPULATION_SNAPPOINT_MANDATORY_SINGLE: Int = 2

const val DIRECTMANIPULATION_SNAPPOINT_OPTIONAL_SINGLE: Int = 3

typealias DIRECTMANIPULATION_STATUS = Int

const val DIRECTMANIPULATION_BUILDING: Int = 0

const val DIRECTMANIPULATION_ENABLED: Int = 1

const val DIRECTMANIPULATION_DISABLED: Int = 2

const val DIRECTMANIPULATION_RUNNING: Int = 3

const val DIRECTMANIPULATION_INERTIA: Int = 4

const val DIRECTMANIPULATION_READY: Int = 5

const val DIRECTMANIPULATION_SUSPENDED: Int = 6

typealias DIRECTMANIPULATION_VERTICALALIGNMENT = Int

const val DIRECTMANIPULATION_VERTICALALIGNMENT_NONE: Int = 0

const val DIRECTMANIPULATION_VERTICALALIGNMENT_TOP: Int = 1

const val DIRECTMANIPULATION_VERTICALALIGNMENT_CENTER: Int = 2

const val DIRECTMANIPULATION_VERTICALALIGNMENT_BOTTOM: Int = 4

const val DIRECTMANIPULATION_VERTICALALIGNMENT_UNLOCKCENTER: Int = 8

typealias DIRECTMANIPULATION_VIEWPORT_OPTIONS = Int

const val DIRECTMANIPULATION_VIEWPORT_OPTIONS_DEFAULT: Int = 0

const val DIRECTMANIPULATION_VIEWPORT_OPTIONS_AUTODISABLE: Int = 1

const val DIRECTMANIPULATION_VIEWPORT_OPTIONS_MANUALUPDATE: Int = 2

const val DIRECTMANIPULATION_VIEWPORT_OPTIONS_INPUT: Int = 4

const val DIRECTMANIPULATION_VIEWPORT_OPTIONS_EXPLICITHITTEST: Int = 8

const val DIRECTMANIPULATION_VIEWPORT_OPTIONS_DISABLEPIXELSNAPPING: Int = 16

val DirectManipulationManager: CValue<GUID> get() = guidOf(0x54e211b6u, 0x3650u, 0x4f75u, 0x8334fa359598e1c5uL)

val DirectManipulationPrimaryContent: CValue<GUID> get() = guidOf(0xcaa02661u, 0xd59eu, 0x41c7u, 0x83933ba3bacb6b57uL)

val DirectManipulationSharedManager: CValue<GUID> get() = guidOf(0x99793286u, 0x77ccu, 0x4b57u, 0x96db3b354f6f9fb5uL)

val DirectManipulationUpdateManager: CValue<GUID> get() = guidOf(0x9fc1bfd5u, 0x1835u, 0x441au, 0xb3b1b6cc74b727d0uL)

val DirectManipulationViewport: CValue<GUID> get() = guidOf(0x34e211b6u, 0x3650u, 0x4f75u, 0x8334fa359598e1c5uL)

private fun abiIDirectManipulationAutoScrollBehavior_3(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

open class IDirectManipulationAutoScrollBehavior(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetConfiguration(motionTypes: Int, scrollMotion: Int): Int = checkHresult(abiIDirectManipulationAutoScrollBehavior_3(ptr, motionTypes, scrollMotion))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d5954d4u, 0x2003u, 0x4356u, 0x9b31d051c9ff0af7uL)
    }
}

interface IDirectManipulationAutoScrollBehaviorImpl {
    fun SetConfiguration(motionTypes: Int, scrollMotion: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d5954d4u, 0x2003u, 0x4356u, 0x9b31d051c9ff0af7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d5954d4u, 0x2003u, 0x4356u, 0x9b31d051c9ff0af7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IDirectManipulationAutoScrollBehaviorImpl).SetConfiguration(a0, a1) } },
            ))
        }
    }
}

private fun abiIDirectManipulationCompositor_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIDirectManipulationCompositor_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationCompositor_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationCompositor_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDirectManipulationCompositor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddContent(content: CPointer<*>?, device: CPointer<*>?, parentVisual: CPointer<*>?, childVisual: CPointer<*>?): Int = checkHresult(abiIDirectManipulationCompositor_3(ptr, content, device, parentVisual, childVisual))
    fun AddContent(content: CValuesRef<*>?, device: CValuesRef<*>?, parentVisual: CValuesRef<*>?, childVisual: CValuesRef<*>?): Int = memScoped { AddContent(content?.getPointer(this), device?.getPointer(this), parentVisual?.getPointer(this), childVisual?.getPointer(this)) }
    fun RemoveContent(content: CPointer<*>?): Int = checkHresult(abiIDirectManipulationCompositor_4(ptr, content))
    fun RemoveContent(content: CValuesRef<*>?): Int = memScoped { RemoveContent(content?.getPointer(this)) }
    fun SetUpdateManager(updateManager: CPointer<*>?): Int = checkHresult(abiIDirectManipulationCompositor_5(ptr, updateManager))
    fun SetUpdateManager(updateManager: CValuesRef<*>?): Int = memScoped { SetUpdateManager(updateManager?.getPointer(this)) }
    fun Flush(): Int = checkHresult(abiIDirectManipulationCompositor_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x537a0825u, 0x387u, 0x4efau, 0xb62f71eb1f085a7euL)
    }
}

interface IDirectManipulationCompositorImpl {
    fun AddContent(content: COpaquePointer?, device: COpaquePointer?, parentVisual: COpaquePointer?, childVisual: COpaquePointer?): Int
    fun RemoveContent(content: COpaquePointer?): Int
    fun SetUpdateManager(updateManager: COpaquePointer?): Int
    fun Flush(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x537a0825u, 0x387u, 0x4efau, 0xb62f71eb1f085a7euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x537a0825u, 0x387u, 0x4efau, 0xb62f71eb1f085a7euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectManipulationCompositorImpl).AddContent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationCompositorImpl).RemoveContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationCompositorImpl).SetUpdateManager(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationCompositorImpl).Flush() } },
            ))
        }
    }
}

private fun abiIDirectManipulationCompositor2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IDirectManipulationCompositor2(ptr: COpaquePointer) : IDirectManipulationCompositor(ptr) {
    fun AddContentWithCrossProcessChaining(content: CPointer<*>?, device: CPointer<*>?, parentVisual: CPointer<*>?, childVisual: CPointer<*>?): Int = checkHresult(abiIDirectManipulationCompositor2_7(ptr, content, device, parentVisual, childVisual))
    fun AddContentWithCrossProcessChaining(content: CValuesRef<*>?, device: CValuesRef<*>?, parentVisual: CValuesRef<*>?, childVisual: CValuesRef<*>?): Int = memScoped { AddContentWithCrossProcessChaining(content?.getPointer(this), device?.getPointer(this), parentVisual?.getPointer(this), childVisual?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd38c7822u, 0xf1cbu, 0x43cbu, 0xb4b9ac0c767a412euL)
    }
}

interface IDirectManipulationCompositor2Impl : IDirectManipulationCompositorImpl {
    fun AddContentWithCrossProcessChaining(content: COpaquePointer?, device: COpaquePointer?, parentVisual: COpaquePointer?, childVisual: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd38c7822u, 0xf1cbu, 0x43cbu, 0xb4b9ac0c767a412euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd38c7822u, 0xf1cbu, 0x43cbu, 0xb4b9ac0c767a412euL), guidOf(0x537a0825u, 0x387u, 0x4efau, 0xb62f71eb1f085a7euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectManipulationCompositor2Impl).AddContent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationCompositor2Impl).RemoveContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationCompositor2Impl).SetUpdateManager(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationCompositor2Impl).Flush() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectManipulationCompositor2Impl).AddContentWithCrossProcessChaining(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDirectManipulationContent_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationContent_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationContent_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectManipulationContent_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDirectManipulationContent_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectManipulationContent_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectManipulationContent_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectManipulationContent_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IDirectManipulationContent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetContentRect(contentSize: CPointer<*>?): Int = checkHresult(abiIDirectManipulationContent_3(ptr, contentSize))
    fun GetContentRect(contentSize: CValuesRef<*>?): Int = memScoped { GetContentRect(contentSize?.getPointer(this)) }
    fun SetContentRect(contentSize: CPointer<*>?): Int = checkHresult(abiIDirectManipulationContent_4(ptr, contentSize))
    fun SetContentRect(contentSize: CValuesRef<*>?): Int = memScoped { SetContentRect(contentSize?.getPointer(this)) }
    fun GetViewport(riid: CPointer<*>?, `object`: CPointer<*>?): Int = checkHresult(abiIDirectManipulationContent_5(ptr, riid, `object`))
    fun GetViewport(riid: CValuesRef<*>?, `object`: CValuesRef<*>?): Int = memScoped { GetViewport(riid?.getPointer(this), `object`?.getPointer(this)) }
    fun GetTag(riid: CPointer<*>?, `object`: CPointer<*>?, id: CPointer<*>?): Int = checkHresult(abiIDirectManipulationContent_6(ptr, riid, `object`, id))
    fun GetTag(riid: CValuesRef<*>?, `object`: CValuesRef<*>?, id: CValuesRef<*>?): Int = memScoped { GetTag(riid?.getPointer(this), `object`?.getPointer(this), id?.getPointer(this)) }
    fun SetTag(`object`: CPointer<*>?, id: UInt): Int = checkHresult(abiIDirectManipulationContent_7(ptr, `object`, id))
    fun SetTag(`object`: CValuesRef<*>?, id: UInt): Int = memScoped { SetTag(`object`?.getPointer(this), id) }
    fun GetOutputTransform(matrix: CPointer<*>?, pointCount: UInt): Int = checkHresult(abiIDirectManipulationContent_8(ptr, matrix, pointCount))
    fun GetOutputTransform(matrix: CValuesRef<*>?, pointCount: UInt): Int = memScoped { GetOutputTransform(matrix?.getPointer(this), pointCount) }
    fun GetContentTransform(matrix: CPointer<*>?, pointCount: UInt): Int = checkHresult(abiIDirectManipulationContent_9(ptr, matrix, pointCount))
    fun GetContentTransform(matrix: CValuesRef<*>?, pointCount: UInt): Int = memScoped { GetContentTransform(matrix?.getPointer(this), pointCount) }
    fun SyncContentTransform(matrix: CPointer<*>?, pointCount: UInt): Int = checkHresult(abiIDirectManipulationContent_10(ptr, matrix, pointCount))
    fun SyncContentTransform(matrix: CValuesRef<*>?, pointCount: UInt): Int = memScoped { SyncContentTransform(matrix?.getPointer(this), pointCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb89962cbu, 0x3d89u, 0x442bu, 0xbb585098fa0f9f16uL)
    }
}

interface IDirectManipulationContentImpl {
    fun GetContentRect(contentSize: COpaquePointer?): Int
    fun SetContentRect(contentSize: COpaquePointer?): Int
    fun GetViewport(riid: COpaquePointer?, `object`: COpaquePointer?): Int
    fun GetTag(riid: COpaquePointer?, `object`: COpaquePointer?, id: COpaquePointer?): Int
    fun SetTag(`object`: COpaquePointer?, id: UInt): Int
    fun GetOutputTransform(matrix: COpaquePointer?, pointCount: UInt): Int
    fun GetContentTransform(matrix: COpaquePointer?, pointCount: UInt): Int
    fun SyncContentTransform(matrix: COpaquePointer?, pointCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb89962cbu, 0x3d89u, 0x442bu, 0xbb585098fa0f9f16uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb89962cbu, 0x3d89u, 0x442bu, 0xbb585098fa0f9f16uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationContentImpl).GetContentRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationContentImpl).SetContentRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationContentImpl).GetViewport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectManipulationContentImpl).GetTag(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationContentImpl).SetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationContentImpl).GetOutputTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationContentImpl).GetContentTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationContentImpl).SyncContentTransform(a0, a1) } },
            ))
        }
    }
}

private fun abiIDirectManipulationDeferContactService_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIDirectManipulationDeferContactService_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectManipulationDeferContactService_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IDirectManipulationDeferContactService(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DeferContact(pointerId: UInt, timeout: UInt): Int = checkHresult(abiIDirectManipulationDeferContactService_3(ptr, pointerId, timeout))
    fun CancelContact(pointerId: UInt): Int = checkHresult(abiIDirectManipulationDeferContactService_4(ptr, pointerId))
    fun CancelDeferral(pointerId: UInt): Int = checkHresult(abiIDirectManipulationDeferContactService_5(ptr, pointerId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x652d5c71u, 0xfe60u, 0x4a98u, 0xbe70e5f21291e7f1uL)
    }
}

interface IDirectManipulationDeferContactServiceImpl {
    fun DeferContact(pointerId: UInt, timeout: UInt): Int
    fun CancelContact(pointerId: UInt): Int
    fun CancelDeferral(pointerId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x652d5c71u, 0xfe60u, 0x4a98u, 0xbe70e5f21291e7f1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x652d5c71u, 0xfe60u, 0x4a98u, 0xbe70e5f21291e7f1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IDirectManipulationDeferContactServiceImpl).DeferContact(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectManipulationDeferContactServiceImpl).CancelContact(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectManipulationDeferContactServiceImpl).CancelDeferral(a0) } },
            ))
        }
    }
}

private fun abiIDirectManipulationDragDropBehavior_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationDragDropBehavior_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectManipulationDragDropBehavior(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetConfiguration(configuration: Int): Int = checkHresult(abiIDirectManipulationDragDropBehavior_3(ptr, configuration))
    fun GetStatus(status: CPointer<*>?): Int = checkHresult(abiIDirectManipulationDragDropBehavior_4(ptr, status))
    fun GetStatus(status: CValuesRef<*>?): Int = memScoped { GetStatus(status?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x814b5af5u, 0xc2c8u, 0x4270u, 0xa9b7a198ce8d02fauL)
    }
}

interface IDirectManipulationDragDropBehaviorImpl {
    fun SetConfiguration(configuration: Int): Int
    fun GetStatus(status: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x814b5af5u, 0xc2c8u, 0x4270u, 0xa9b7a198ce8d02fauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x814b5af5u, 0xc2c8u, 0x4270u, 0xa9b7a198ce8d02fauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationDragDropBehaviorImpl).SetConfiguration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationDragDropBehaviorImpl).GetStatus(a0) } },
            ))
        }
    }
}

private fun abiIDirectManipulationDragDropEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

open class IDirectManipulationDragDropEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnDragDropStatusChange(viewport: CPointer<*>?, current: Int, previous: Int): Int = checkHresult(abiIDirectManipulationDragDropEventHandler_3(ptr, viewport, current, previous))
    fun OnDragDropStatusChange(viewport: CValuesRef<*>?, current: Int, previous: Int): Int = memScoped { OnDragDropStatusChange(viewport?.getPointer(this), current, previous) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fa11b10u, 0x701bu, 0x41aeu, 0xb5f249e36bd595aauL)
    }
}

interface IDirectManipulationDragDropEventHandlerImpl {
    fun OnDragDropStatusChange(viewport: COpaquePointer?, current: Int, previous: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fa11b10u, 0x701bu, 0x41aeu, 0xb5f249e36bd595aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1fa11b10u, 0x701bu, 0x41aeu, 0xb5f249e36bd595aauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IDirectManipulationDragDropEventHandlerImpl).OnDragDropStatusChange(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDirectManipulationFrameInfoProvider_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDirectManipulationFrameInfoProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNextFrameInfo(time: CPointer<*>?, processTime: CPointer<*>?, compositionTime: CPointer<*>?): Int = checkHresult(abiIDirectManipulationFrameInfoProvider_3(ptr, time, processTime, compositionTime))
    fun GetNextFrameInfo(time: CValuesRef<*>?, processTime: CValuesRef<*>?, compositionTime: CValuesRef<*>?): Int = memScoped { GetNextFrameInfo(time?.getPointer(this), processTime?.getPointer(this), compositionTime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb759dbau, 0x6f4cu, 0x4c01u, 0x874e19c8a05907f9uL)
    }
}

interface IDirectManipulationFrameInfoProviderImpl {
    fun GetNextFrameInfo(time: COpaquePointer?, processTime: COpaquePointer?, compositionTime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb759dbau, 0x6f4cu, 0x4c01u, 0x874e19c8a05907f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb759dbau, 0x6f4cu, 0x4c01u, 0x874e19c8a05907f9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectManipulationFrameInfoProviderImpl).GetNextFrameInfo(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDirectManipulationInteractionEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IDirectManipulationInteractionEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnInteraction(viewport: CPointer<*>?, interaction: Int): Int = checkHresult(abiIDirectManipulationInteractionEventHandler_3(ptr, viewport, interaction))
    fun OnInteraction(viewport: CValuesRef<*>?, interaction: Int): Int = memScoped { OnInteraction(viewport?.getPointer(this), interaction) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe43f45b8u, 0x42b4u, 0x403eu, 0xb1f2273b8f510830uL)
    }
}

interface IDirectManipulationInteractionEventHandlerImpl {
    fun OnInteraction(viewport: COpaquePointer?, interaction: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe43f45b8u, 0x42b4u, 0x403eu, 0xb1f2273b8f510830uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe43f45b8u, 0x42b4u, 0x403eu, 0xb1f2273b8f510830uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IDirectManipulationInteractionEventHandlerImpl).OnInteraction(a0, a1) } },
            ))
        }
    }
}

private fun abiIDirectManipulationManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIDirectManipulationManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectManipulationManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectManipulationManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIDirectManipulationManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IDirectManipulationManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Activate(window: CPointer<*>?): Int = checkHresult(abiIDirectManipulationManager_3(ptr, window))
    fun Activate(window: CValuesRef<*>?): Int = memScoped { Activate(window?.getPointer(this)) }
    fun Deactivate(window: CPointer<*>?): Int = checkHresult(abiIDirectManipulationManager_4(ptr, window))
    fun Deactivate(window: CValuesRef<*>?): Int = memScoped { Deactivate(window?.getPointer(this)) }
    fun RegisterHitTestTarget(window: CPointer<*>?, hitTestWindow: CPointer<*>?, type: Int): Int = checkHresult(abiIDirectManipulationManager_5(ptr, window, hitTestWindow, type))
    fun RegisterHitTestTarget(window: CValuesRef<*>?, hitTestWindow: CValuesRef<*>?, type: Int): Int = memScoped { RegisterHitTestTarget(window?.getPointer(this), hitTestWindow?.getPointer(this), type) }
    fun ProcessInput(message: CPointer<*>?, handled: CPointer<*>?): Int = checkHresult(abiIDirectManipulationManager_6(ptr, message, handled))
    fun ProcessInput(message: CValuesRef<*>?, handled: CValuesRef<*>?): Int = memScoped { ProcessInput(message?.getPointer(this), handled?.getPointer(this)) }
    fun GetUpdateManager(riid: CPointer<*>?, `object`: CPointer<*>?): Int = checkHresult(abiIDirectManipulationManager_7(ptr, riid, `object`))
    fun GetUpdateManager(riid: CValuesRef<*>?, `object`: CValuesRef<*>?): Int = memScoped { GetUpdateManager(riid?.getPointer(this), `object`?.getPointer(this)) }
    fun CreateViewport(frameInfo: CPointer<*>?, window: CPointer<*>?, riid: CPointer<*>?, `object`: CPointer<*>?): Int = checkHresult(abiIDirectManipulationManager_8(ptr, frameInfo, window, riid, `object`))
    fun CreateViewport(frameInfo: CValuesRef<*>?, window: CValuesRef<*>?, riid: CValuesRef<*>?, `object`: CValuesRef<*>?): Int = memScoped { CreateViewport(frameInfo?.getPointer(this), window?.getPointer(this), riid?.getPointer(this), `object`?.getPointer(this)) }
    fun CreateContent(frameInfo: CPointer<*>?, clsid: CPointer<*>?, riid: CPointer<*>?, `object`: CPointer<*>?): Int = checkHresult(abiIDirectManipulationManager_9(ptr, frameInfo, clsid, riid, `object`))
    fun CreateContent(frameInfo: CValuesRef<*>?, clsid: CValuesRef<*>?, riid: CValuesRef<*>?, `object`: CValuesRef<*>?): Int = memScoped { CreateContent(frameInfo?.getPointer(this), clsid?.getPointer(this), riid?.getPointer(this), `object`?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbf5d3b4u, 0x70c7u, 0x4163u, 0x93225a6f660d6fbcuL)
    }
}

interface IDirectManipulationManagerImpl {
    fun Activate(window: COpaquePointer?): Int
    fun Deactivate(window: COpaquePointer?): Int
    fun RegisterHitTestTarget(window: COpaquePointer?, hitTestWindow: COpaquePointer?, type: Int): Int
    fun ProcessInput(message: COpaquePointer?, handled: COpaquePointer?): Int
    fun GetUpdateManager(riid: COpaquePointer?, `object`: COpaquePointer?): Int
    fun CreateViewport(frameInfo: COpaquePointer?, window: COpaquePointer?, riid: COpaquePointer?, `object`: COpaquePointer?): Int
    fun CreateContent(frameInfo: COpaquePointer?, clsid: COpaquePointer?, riid: COpaquePointer?, `object`: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbf5d3b4u, 0x70c7u, 0x4163u, 0x93225a6f660d6fbcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfbf5d3b4u, 0x70c7u, 0x4163u, 0x93225a6f660d6fbcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManagerImpl).Activate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManagerImpl).Deactivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDirectManipulationManagerImpl).RegisterHitTestTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManagerImpl).ProcessInput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManagerImpl).GetUpdateManager(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManagerImpl).CreateViewport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManagerImpl).CreateContent(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDirectManipulationManager2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDirectManipulationManager2(ptr: COpaquePointer) : IDirectManipulationManager(ptr) {
    fun CreateBehavior(clsid: CPointer<*>?, riid: CPointer<*>?, `object`: CPointer<*>?): Int = checkHresult(abiIDirectManipulationManager2_10(ptr, clsid, riid, `object`))
    fun CreateBehavior(clsid: CValuesRef<*>?, riid: CValuesRef<*>?, `object`: CValuesRef<*>?): Int = memScoped { CreateBehavior(clsid?.getPointer(this), riid?.getPointer(this), `object`?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa1005e9u, 0x3d16u, 0x484cu, 0xbfc962b61e56ec4euL)
    }
}

interface IDirectManipulationManager2Impl : IDirectManipulationManagerImpl {
    fun CreateBehavior(clsid: COpaquePointer?, riid: COpaquePointer?, `object`: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa1005e9u, 0x3d16u, 0x484cu, 0xbfc962b61e56ec4euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfa1005e9u, 0x3d16u, 0x484cu, 0xbfc962b61e56ec4euL), guidOf(0xfbf5d3b4u, 0x70c7u, 0x4163u, 0x93225a6f660d6fbcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager2Impl).Activate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager2Impl).Deactivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDirectManipulationManager2Impl).RegisterHitTestTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager2Impl).ProcessInput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager2Impl).GetUpdateManager(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager2Impl).CreateViewport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager2Impl).CreateContent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager2Impl).CreateBehavior(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDirectManipulationManager3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDirectManipulationManager3(ptr: COpaquePointer) : IDirectManipulationManager2(ptr) {
    fun GetService(clsid: CPointer<*>?, riid: CPointer<*>?, `object`: CPointer<*>?): Int = checkHresult(abiIDirectManipulationManager3_11(ptr, clsid, riid, `object`))
    fun GetService(clsid: CValuesRef<*>?, riid: CValuesRef<*>?, `object`: CValuesRef<*>?): Int = memScoped { GetService(clsid?.getPointer(this), riid?.getPointer(this), `object`?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cb6b33du, 0xffe8u, 0x488cu, 0xb750fbdfe88dca8cuL)
    }
}

interface IDirectManipulationManager3Impl : IDirectManipulationManager2Impl {
    fun GetService(clsid: COpaquePointer?, riid: COpaquePointer?, `object`: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cb6b33du, 0xffe8u, 0x488cu, 0xb750fbdfe88dca8cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2cb6b33du, 0xffe8u, 0x488cu, 0xb750fbdfe88dca8cuL), guidOf(0xfa1005e9u, 0x3d16u, 0x484cu, 0xbfc962b61e56ec4euL), guidOf(0xfbf5d3b4u, 0x70c7u, 0x4163u, 0x93225a6f660d6fbcuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager3Impl).Activate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager3Impl).Deactivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IDirectManipulationManager3Impl).RegisterHitTestTarget(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager3Impl).ProcessInput(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager3Impl).GetUpdateManager(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager3Impl).CreateViewport(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager3Impl).CreateContent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager3Impl).CreateBehavior(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectManipulationManager3Impl).GetService(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDirectManipulationPrimaryContent_3(self: COpaquePointer?, a0: Int, a1: Float, a2: Float): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIDirectManipulationPrimaryContent_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0, address(a1), a2.toInt())

private fun abiIDirectManipulationPrimaryContent_5(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIDirectManipulationPrimaryContent_6(self: COpaquePointer?, a0: Int, a1: Int, a2: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIDirectManipulationPrimaryContent_7(self: COpaquePointer?, a0: Float, a1: Float): Int = method(self, 7).toCPointer<CFunction<(Long, Float, Float) -> Int>>()!!(address(self), a0, a1)

private fun abiIDirectManipulationPrimaryContent_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationPrimaryContent_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationPrimaryContent_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectManipulationPrimaryContent_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDirectManipulationPrimaryContent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSnapInterval(motion: Int, interval: Float, offset: Float): Int = checkHresult(abiIDirectManipulationPrimaryContent_3(ptr, motion, interval, offset))
    fun SetSnapPoints(motion: Int, points: CPointer<*>?, pointCount: UInt): Int = checkHresult(abiIDirectManipulationPrimaryContent_4(ptr, motion, points, pointCount))
    fun SetSnapPoints(motion: Int, points: CValuesRef<*>?, pointCount: UInt): Int = memScoped { SetSnapPoints(motion, points?.getPointer(this), pointCount) }
    fun SetSnapType(motion: Int, type: Int): Int = checkHresult(abiIDirectManipulationPrimaryContent_5(ptr, motion, type))
    fun SetSnapCoordinate(motion: Int, coordinate: Int, origin: Float): Int = checkHresult(abiIDirectManipulationPrimaryContent_6(ptr, motion, coordinate, origin))
    fun SetZoomBoundaries(zoomMinimum: Float, zoomMaximum: Float): Int = checkHresult(abiIDirectManipulationPrimaryContent_7(ptr, zoomMinimum, zoomMaximum))
    fun SetHorizontalAlignment(alignment: Int): Int = checkHresult(abiIDirectManipulationPrimaryContent_8(ptr, alignment))
    fun SetVerticalAlignment(alignment: Int): Int = checkHresult(abiIDirectManipulationPrimaryContent_9(ptr, alignment))
    fun GetInertiaEndTransform(matrix: CPointer<*>?, pointCount: UInt): Int = checkHresult(abiIDirectManipulationPrimaryContent_10(ptr, matrix, pointCount))
    fun GetInertiaEndTransform(matrix: CValuesRef<*>?, pointCount: UInt): Int = memScoped { GetInertiaEndTransform(matrix?.getPointer(this), pointCount) }
    fun GetCenterPoint(centerX: CPointer<*>?, centerY: CPointer<*>?): Int = checkHresult(abiIDirectManipulationPrimaryContent_11(ptr, centerX, centerY))
    fun GetCenterPoint(centerX: CValuesRef<*>?, centerY: CValuesRef<*>?): Int = memScoped { GetCenterPoint(centerX?.getPointer(this), centerY?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc12851e4u, 0x1698u, 0x4625u, 0xb9b17ca3ec18630buL)
    }
}

interface IDirectManipulationPrimaryContentImpl {
    fun SetSnapInterval(motion: Int, interval: Float, offset: Float): Int
    fun SetSnapPoints(motion: Int, points: COpaquePointer?, pointCount: UInt): Int
    fun SetSnapType(motion: Int, type: Int): Int
    fun SetSnapCoordinate(motion: Int, coordinate: Int, origin: Float): Int
    fun SetZoomBoundaries(zoomMinimum: Float, zoomMaximum: Float): Int
    fun SetHorizontalAlignment(alignment: Int): Int
    fun SetVerticalAlignment(alignment: Int): Int
    fun GetInertiaEndTransform(matrix: COpaquePointer?, pointCount: UInt): Int
    fun GetCenterPoint(centerX: COpaquePointer?, centerY: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc12851e4u, 0x1698u, 0x4625u, 0xb9b17ca3ec18630buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc12851e4u, 0x1698u, 0x4625u, 0xb9b17ca3ec18630buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IDirectManipulationPrimaryContentImpl).SetSnapInterval(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IDirectManipulationPrimaryContentImpl).SetSnapPoints(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IDirectManipulationPrimaryContentImpl).SetSnapType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Float -> implemented(self) { (it as IDirectManipulationPrimaryContentImpl).SetSnapCoordinate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float -> implemented(self) { (it as IDirectManipulationPrimaryContentImpl).SetZoomBoundaries(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationPrimaryContentImpl).SetHorizontalAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationPrimaryContentImpl).SetVerticalAlignment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationPrimaryContentImpl).GetInertiaEndTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationPrimaryContentImpl).GetCenterPoint(a0, a1) } },
            ))
        }
    }
}

private fun abiIDirectManipulationUpdateHandler_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDirectManipulationUpdateHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Update(): Int = checkHresult(abiIDirectManipulationUpdateHandler_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x790b6337u, 0x64f8u, 0x4ff5u, 0xa269b32bc2af27a7uL)
    }
}

interface IDirectManipulationUpdateHandlerImpl {
    fun Update(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x790b6337u, 0x64f8u, 0x4ff5u, 0xa269b32bc2af27a7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x790b6337u, 0x64f8u, 0x4ff5u, 0xa269b32bc2af27a7uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationUpdateHandlerImpl).Update() } },
            ))
        }
    }
}

private fun abiIDirectManipulationUpdateManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDirectManipulationUpdateManager_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectManipulationUpdateManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDirectManipulationUpdateManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterWaitHandleCallback(handle: CPointer<*>?, eventHandler: CPointer<*>?, cookie: CPointer<*>?): Int = checkHresult(abiIDirectManipulationUpdateManager_3(ptr, handle, eventHandler, cookie))
    fun RegisterWaitHandleCallback(handle: CValuesRef<*>?, eventHandler: CValuesRef<*>?, cookie: CValuesRef<*>?): Int = memScoped { RegisterWaitHandleCallback(handle?.getPointer(this), eventHandler?.getPointer(this), cookie?.getPointer(this)) }
    fun UnregisterWaitHandleCallback(cookie: UInt): Int = checkHresult(abiIDirectManipulationUpdateManager_4(ptr, cookie))
    fun Update(frameInfo: CPointer<*>?): Int = checkHresult(abiIDirectManipulationUpdateManager_5(ptr, frameInfo))
    fun Update(frameInfo: CValuesRef<*>?): Int = memScoped { Update(frameInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0ae62fdu, 0xbe34u, 0x46e7u, 0x9caad361facbb9ccuL)
    }
}

interface IDirectManipulationUpdateManagerImpl {
    fun RegisterWaitHandleCallback(handle: COpaquePointer?, eventHandler: COpaquePointer?, cookie: COpaquePointer?): Int
    fun UnregisterWaitHandleCallback(cookie: UInt): Int
    fun Update(frameInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0ae62fdu, 0xbe34u, 0x46e7u, 0x9caad361facbb9ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb0ae62fdu, 0xbe34u, 0x46e7u, 0x9caad361facbb9ccuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectManipulationUpdateManagerImpl).RegisterWaitHandleCallback(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectManipulationUpdateManagerImpl).UnregisterWaitHandleCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationUpdateManagerImpl).Update(a0) } },
            ))
        }
    }
}

private fun abiIDirectManipulationViewport_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectManipulationViewport_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectManipulationViewport_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectManipulationViewport_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectManipulationViewport_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectManipulationViewport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationViewport_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDirectManipulationViewport_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectManipulationViewport_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationViewport_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationViewport_13(self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Float, Float, Float, Float, Int) -> Int>>()!!(address(self), a0, a1, a2, a3, a4)

private fun abiIDirectManipulationViewport_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectManipulationViewport_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDirectManipulationViewport_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectManipulationViewport_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationViewport_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationViewport_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationViewport_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationViewport_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationViewport_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationViewport_23(self: COpaquePointer?, a0: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationViewport_24(self: COpaquePointer?, a0: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationViewport_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDirectManipulationViewport_26(self: COpaquePointer?, a0: UInt): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectManipulationViewport_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationViewport_28(self: COpaquePointer?, a0: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDirectManipulationViewport_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDirectManipulationViewport_30(self: COpaquePointer?): Int = method(self, 30).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDirectManipulationViewport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Enable(): Int = checkHresult(abiIDirectManipulationViewport_3(ptr))
    fun Disable(): Int = checkHresult(abiIDirectManipulationViewport_4(ptr))
    fun SetContact(pointerId: UInt): Int = checkHresult(abiIDirectManipulationViewport_5(ptr, pointerId))
    fun ReleaseContact(pointerId: UInt): Int = checkHresult(abiIDirectManipulationViewport_6(ptr, pointerId))
    fun ReleaseAllContacts(): Int = checkHresult(abiIDirectManipulationViewport_7(ptr))
    fun GetStatus(status: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewport_8(ptr, status))
    fun GetStatus(status: CValuesRef<*>?): Int = memScoped { GetStatus(status?.getPointer(this)) }
    fun GetTag(riid: CPointer<*>?, `object`: CPointer<*>?, id: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewport_9(ptr, riid, `object`, id))
    fun GetTag(riid: CValuesRef<*>?, `object`: CValuesRef<*>?, id: CValuesRef<*>?): Int = memScoped { GetTag(riid?.getPointer(this), `object`?.getPointer(this), id?.getPointer(this)) }
    fun SetTag(`object`: CPointer<*>?, id: UInt): Int = checkHresult(abiIDirectManipulationViewport_10(ptr, `object`, id))
    fun SetTag(`object`: CValuesRef<*>?, id: UInt): Int = memScoped { SetTag(`object`?.getPointer(this), id) }
    fun GetViewportRect(viewport: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewport_11(ptr, viewport))
    fun GetViewportRect(viewport: CValuesRef<*>?): Int = memScoped { GetViewportRect(viewport?.getPointer(this)) }
    fun SetViewportRect(viewport: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewport_12(ptr, viewport))
    fun SetViewportRect(viewport: CValuesRef<*>?): Int = memScoped { SetViewportRect(viewport?.getPointer(this)) }
    fun ZoomToRect(left: Float, top: Float, right: Float, bottom: Float, animate: Int): Int = checkHresult(abiIDirectManipulationViewport_13(ptr, left, top, right, bottom, animate))
    fun SetViewportTransform(matrix: CPointer<*>?, pointCount: UInt): Int = checkHresult(abiIDirectManipulationViewport_14(ptr, matrix, pointCount))
    fun SetViewportTransform(matrix: CValuesRef<*>?, pointCount: UInt): Int = memScoped { SetViewportTransform(matrix?.getPointer(this), pointCount) }
    fun SyncDisplayTransform(matrix: CPointer<*>?, pointCount: UInt): Int = checkHresult(abiIDirectManipulationViewport_15(ptr, matrix, pointCount))
    fun SyncDisplayTransform(matrix: CValuesRef<*>?, pointCount: UInt): Int = memScoped { SyncDisplayTransform(matrix?.getPointer(this), pointCount) }
    fun GetPrimaryContent(riid: CPointer<*>?, `object`: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewport_16(ptr, riid, `object`))
    fun GetPrimaryContent(riid: CValuesRef<*>?, `object`: CValuesRef<*>?): Int = memScoped { GetPrimaryContent(riid?.getPointer(this), `object`?.getPointer(this)) }
    fun AddContent(content: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewport_17(ptr, content))
    fun AddContent(content: CValuesRef<*>?): Int = memScoped { AddContent(content?.getPointer(this)) }
    fun RemoveContent(content: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewport_18(ptr, content))
    fun RemoveContent(content: CValuesRef<*>?): Int = memScoped { RemoveContent(content?.getPointer(this)) }
    fun SetViewportOptions(options: Int): Int = checkHresult(abiIDirectManipulationViewport_19(ptr, options))
    fun AddConfiguration(configuration: Int): Int = checkHresult(abiIDirectManipulationViewport_20(ptr, configuration))
    fun RemoveConfiguration(configuration: Int): Int = checkHresult(abiIDirectManipulationViewport_21(ptr, configuration))
    fun ActivateConfiguration(configuration: Int): Int = checkHresult(abiIDirectManipulationViewport_22(ptr, configuration))
    fun SetManualGesture(configuration: Int): Int = checkHresult(abiIDirectManipulationViewport_23(ptr, configuration))
    fun SetChaining(enabledTypes: Int): Int = checkHresult(abiIDirectManipulationViewport_24(ptr, enabledTypes))
    fun AddEventHandler(window: CPointer<*>?, eventHandler: CPointer<*>?, cookie: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewport_25(ptr, window, eventHandler, cookie))
    fun AddEventHandler(window: CValuesRef<*>?, eventHandler: CValuesRef<*>?, cookie: CValuesRef<*>?): Int = memScoped { AddEventHandler(window?.getPointer(this), eventHandler?.getPointer(this), cookie?.getPointer(this)) }
    fun RemoveEventHandler(cookie: UInt): Int = checkHresult(abiIDirectManipulationViewport_26(ptr, cookie))
    fun SetInputMode(mode: Int): Int = checkHresult(abiIDirectManipulationViewport_27(ptr, mode))
    fun SetUpdateMode(mode: Int): Int = checkHresult(abiIDirectManipulationViewport_28(ptr, mode))
    fun Stop(): Int = checkHresult(abiIDirectManipulationViewport_29(ptr))
    fun Abandon(): Int = checkHresult(abiIDirectManipulationViewport_30(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28b85a3du, 0x60a0u, 0x48bdu, 0x9ba15ce8d9ea3a6duL)
    }
}

interface IDirectManipulationViewportImpl {
    fun Enable(): Int
    fun Disable(): Int
    fun SetContact(pointerId: UInt): Int
    fun ReleaseContact(pointerId: UInt): Int
    fun ReleaseAllContacts(): Int
    fun GetStatus(status: COpaquePointer?): Int
    fun GetTag(riid: COpaquePointer?, `object`: COpaquePointer?, id: COpaquePointer?): Int
    fun SetTag(`object`: COpaquePointer?, id: UInt): Int
    fun GetViewportRect(viewport: COpaquePointer?): Int
    fun SetViewportRect(viewport: COpaquePointer?): Int
    fun ZoomToRect(left: Float, top: Float, right: Float, bottom: Float, animate: Int): Int
    fun SetViewportTransform(matrix: COpaquePointer?, pointCount: UInt): Int
    fun SyncDisplayTransform(matrix: COpaquePointer?, pointCount: UInt): Int
    fun GetPrimaryContent(riid: COpaquePointer?, `object`: COpaquePointer?): Int
    fun AddContent(content: COpaquePointer?): Int
    fun RemoveContent(content: COpaquePointer?): Int
    fun SetViewportOptions(options: Int): Int
    fun AddConfiguration(configuration: Int): Int
    fun RemoveConfiguration(configuration: Int): Int
    fun ActivateConfiguration(configuration: Int): Int
    fun SetManualGesture(configuration: Int): Int
    fun SetChaining(enabledTypes: Int): Int
    fun AddEventHandler(window: COpaquePointer?, eventHandler: COpaquePointer?, cookie: COpaquePointer?): Int
    fun RemoveEventHandler(cookie: UInt): Int
    fun SetInputMode(mode: Int): Int
    fun SetUpdateMode(mode: Int): Int
    fun Stop(): Int
    fun Abandon(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28b85a3du, 0x60a0u, 0x48bdu, 0x9ba15ce8d9ea3a6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x28b85a3du, 0x60a0u, 0x48bdu, 0x9ba15ce8d9ea3a6duL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).Enable() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).Disable() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectManipulationViewportImpl).SetContact(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectManipulationViewportImpl).ReleaseContact(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).ReleaseAllContacts() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).GetTag(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationViewportImpl).SetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).GetViewportRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).SetViewportRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int -> implemented(self) { (it as IDirectManipulationViewportImpl).ZoomToRect(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationViewportImpl).SetViewportTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationViewportImpl).SyncDisplayTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).GetPrimaryContent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).AddContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).RemoveContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewportImpl).SetViewportOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewportImpl).AddConfiguration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewportImpl).RemoveConfiguration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewportImpl).ActivateConfiguration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewportImpl).SetManualGesture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewportImpl).SetChaining(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).AddEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectManipulationViewportImpl).RemoveEventHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewportImpl).SetInputMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewportImpl).SetUpdateMode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportImpl).Abandon() } },
            ))
        }
    }
}

private fun abiIDirectManipulationViewport2_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDirectManipulationViewport2_32(self: COpaquePointer?, a0: UInt): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDirectManipulationViewport2_33(self: COpaquePointer?): Int = method(self, 33).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDirectManipulationViewport2(ptr: COpaquePointer) : IDirectManipulationViewport(ptr) {
    fun AddBehavior(behavior: CPointer<*>?, cookie: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewport2_31(ptr, behavior, cookie))
    fun AddBehavior(behavior: CValuesRef<*>?, cookie: CValuesRef<*>?): Int = memScoped { AddBehavior(behavior?.getPointer(this), cookie?.getPointer(this)) }
    fun RemoveBehavior(cookie: UInt): Int = checkHresult(abiIDirectManipulationViewport2_32(ptr, cookie))
    fun RemoveAllBehaviors(): Int = checkHresult(abiIDirectManipulationViewport2_33(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x923ccaacu, 0x61e1u, 0x4385u, 0xb726017af189882auL)
    }
}

interface IDirectManipulationViewport2Impl : IDirectManipulationViewportImpl {
    fun AddBehavior(behavior: COpaquePointer?, cookie: COpaquePointer?): Int
    fun RemoveBehavior(cookie: UInt): Int
    fun RemoveAllBehaviors(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x923ccaacu, 0x61e1u, 0x4385u, 0xb726017af189882auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x923ccaacu, 0x61e1u, 0x4385u, 0xb726017af189882auL), guidOf(0x28b85a3du, 0x60a0u, 0x48bdu, 0x9ba15ce8d9ea3a6duL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).Enable() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).Disable() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectManipulationViewport2Impl).SetContact(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectManipulationViewport2Impl).ReleaseContact(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).ReleaseAllContacts() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).GetTag(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationViewport2Impl).SetTag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).GetViewportRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).SetViewportRect(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float, a1: Float, a2: Float, a3: Float, a4: Int -> implemented(self) { (it as IDirectManipulationViewport2Impl).ZoomToRect(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationViewport2Impl).SetViewportTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDirectManipulationViewport2Impl).SyncDisplayTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).GetPrimaryContent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).AddContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).RemoveContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewport2Impl).SetViewportOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewport2Impl).AddConfiguration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewport2Impl).RemoveConfiguration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewport2Impl).ActivateConfiguration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewport2Impl).SetManualGesture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewport2Impl).SetChaining(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).AddEventHandler(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectManipulationViewport2Impl).RemoveEventHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewport2Impl).SetInputMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDirectManipulationViewport2Impl).SetUpdateMode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).Stop() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).Abandon() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).AddBehavior(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDirectManipulationViewport2Impl).RemoveBehavior(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewport2Impl).RemoveAllBehaviors() } },
            ))
        }
    }
}

private fun abiIDirectManipulationViewportEventHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIDirectManipulationViewportEventHandler_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDirectManipulationViewportEventHandler_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDirectManipulationViewportEventHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnViewportStatusChanged(viewport: CPointer<*>?, current: Int, previous: Int): Int = checkHresult(abiIDirectManipulationViewportEventHandler_3(ptr, viewport, current, previous))
    fun OnViewportStatusChanged(viewport: CValuesRef<*>?, current: Int, previous: Int): Int = memScoped { OnViewportStatusChanged(viewport?.getPointer(this), current, previous) }
    fun OnViewportUpdated(viewport: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewportEventHandler_4(ptr, viewport))
    fun OnViewportUpdated(viewport: CValuesRef<*>?): Int = memScoped { OnViewportUpdated(viewport?.getPointer(this)) }
    fun OnContentUpdated(viewport: CPointer<*>?, content: CPointer<*>?): Int = checkHresult(abiIDirectManipulationViewportEventHandler_5(ptr, viewport, content))
    fun OnContentUpdated(viewport: CValuesRef<*>?, content: CValuesRef<*>?): Int = memScoped { OnContentUpdated(viewport?.getPointer(this), content?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x952121dau, 0xd69fu, 0x45f9u, 0xb0f9f23944321a6duL)
    }
}

interface IDirectManipulationViewportEventHandlerImpl {
    fun OnViewportStatusChanged(viewport: COpaquePointer?, current: Int, previous: Int): Int
    fun OnViewportUpdated(viewport: COpaquePointer?): Int
    fun OnContentUpdated(viewport: COpaquePointer?, content: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x952121dau, 0xd69fu, 0x45f9u, 0xb0f9f23944321a6duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x952121dau, 0xd69fu, 0x45f9u, 0xb0f9f23944321a6duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IDirectManipulationViewportEventHandlerImpl).OnViewportStatusChanged(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportEventHandlerImpl).OnViewportUpdated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDirectManipulationViewportEventHandlerImpl).OnContentUpdated(a0, a1) } },
            ))
        }
    }
}

