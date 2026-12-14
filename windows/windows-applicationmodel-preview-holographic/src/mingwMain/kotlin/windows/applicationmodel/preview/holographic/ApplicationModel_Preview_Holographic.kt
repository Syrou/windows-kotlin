@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.preview.holographic

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIHolographicApplicationPreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicApplicationPreviewStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HolographicApplicationPreview(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun isCurrentViewPresentedOnHolographicDisplay(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIHolographicApplicationPreviewStatics_6(factory("Windows.ApplicationModel.Preview.Holographic.HolographicApplicationPreview", guidOf(0xfe038691u, 0x2a3au, 0x45a9u, 0xa2087bed691919f3uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun isHolographicActivation(activatedEventArgs: Inspectable?): Boolean = memScoped {
            val q0 = activatedEventArgs?.let { query(it.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)) }
            val out = alloc<UByteVar>()
            checkHresult(abiIHolographicApplicationPreviewStatics_7(factory("Windows.ApplicationModel.Preview.Holographic.HolographicApplicationPreview", guidOf(0xfe038691u, 0x2a3au, 0x45a9u, 0xa2087bed691919f3uL)), q0, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIHolographicKeyboardPlacementOverridePreview_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIHolographicKeyboardPlacementOverridePreview_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiIHolographicKeyboardPlacementOverridePreview_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHolographicKeyboardPlacementOverridePreviewStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicKeyboardPlacementOverridePreview(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setPlacementOverride(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, topCenterPosition: windows.foundation.numerics.Vector3, normal: windows.foundation.numerics.Vector3): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        topCenterPosition.write(s1)
        val s2 = allocArray<LongVar>(2)
        normal.write(s2)
        checkHresult(abiIHolographicKeyboardPlacementOverridePreview_6(ptr, coordinateSystem?.ptr, byValue(s1, 12L), byValue(s2, 12L)))
        Unit
    }
    fun setPlacementOverride(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, topCenterPosition: windows.foundation.numerics.Vector3, normal: windows.foundation.numerics.Vector3, maxSize: windows.foundation.numerics.Vector2): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        topCenterPosition.write(s1)
        val s2 = allocArray<LongVar>(2)
        normal.write(s2)
        val s3 = allocArray<LongVar>(1)
        maxSize.write(s3)
        checkHresult(abiIHolographicKeyboardPlacementOverridePreview_7(ptr, coordinateSystem?.ptr, byValue(s1, 12L), byValue(s2, 12L), byValue(s3, 8L)))
        Unit
    }
    fun resetPlacementOverride(): Unit = memScoped {
        checkHresult(abiIHolographicKeyboardPlacementOverridePreview_8(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8a8ce3au, 0xdfdeu, 0x5a14u, 0x8d5f182c526dd9c4uL)
        fun getForCurrentView(): windows.applicationmodel.preview.holographic.HolographicKeyboardPlacementOverridePreview? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHolographicKeyboardPlacementOverridePreviewStatics_6(factory("Windows.ApplicationModel.Preview.Holographic.HolographicKeyboardPlacementOverridePreview", guidOf(0x202e6039u, 0x1ff6u, 0x5a06u, 0xaac4a5e24fa3ec4buL)), out.ptr))
            out.value?.let { windows.applicationmodel.preview.holographic.HolographicKeyboardPlacementOverridePreview(it) }
        }
    
    }
}

