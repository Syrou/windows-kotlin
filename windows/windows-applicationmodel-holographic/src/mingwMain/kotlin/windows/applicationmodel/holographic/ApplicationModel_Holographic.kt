@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.holographic

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIHolographicKeyboard_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIHolographicKeyboard_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiIHolographicKeyboard_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHolographicKeyboardStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicKeyboard(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setPlacementOverride(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, topCenterPosition: windows.foundation.numerics.Vector3, orientation: windows.foundation.numerics.Quaternion): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        topCenterPosition.write(s1)
        val s2 = allocArray<LongVar>(2)
        orientation.write(s2)
        checkHresult(abiIHolographicKeyboard_6(ptr, coordinateSystem?.ptr, byValue(s1, 12L), byValue(s2, 16L)))
        Unit
    }
    fun setPlacementOverride(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, topCenterPosition: windows.foundation.numerics.Vector3, orientation: windows.foundation.numerics.Quaternion, maxSize: windows.foundation.numerics.Vector2): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        topCenterPosition.write(s1)
        val s2 = allocArray<LongVar>(2)
        orientation.write(s2)
        val s3 = allocArray<LongVar>(1)
        maxSize.write(s3)
        checkHresult(abiIHolographicKeyboard_7(ptr, coordinateSystem?.ptr, byValue(s1, 12L), byValue(s2, 16L), byValue(s3, 8L)))
        Unit
    }
    fun resetPlacementOverride(): Unit = memScoped {
        checkHresult(abiIHolographicKeyboard_8(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7dd0893u, 0xaa21u, 0x5e6fu, 0xa91b11b2b3fd7be3uL)
        fun getDefault(): windows.applicationmodel.holographic.HolographicKeyboard? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHolographicKeyboardStatics_6(factory("Windows.ApplicationModel.Holographic.HolographicKeyboard", guidOf(0xb676c624u, 0x63d7u, 0x58cfu, 0xb06b08baa032a23fuL)), out.ptr))
            out.value?.let { windows.applicationmodel.holographic.HolographicKeyboard(it) }
        }
    
    }
}

