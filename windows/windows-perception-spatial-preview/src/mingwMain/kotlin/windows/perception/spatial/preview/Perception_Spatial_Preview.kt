@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.perception.spatial.preview

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISpatialGraphInteropFrameOfReferencePreview_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialGraphInteropFrameOfReferencePreview_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialGraphInteropFrameOfReferencePreview(ptr: COpaquePointer) : Inspectable(ptr) {
    val coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialGraphInteropFrameOfReferencePreview_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }
    val coordinateSystemToNodeTransform: windows.foundation.numerics.Matrix4x4 get() = memScoped {
        val out = allocArray<LongVar>(8)
        checkHresult(abiISpatialGraphInteropFrameOfReferencePreview_8(ptr, out))
        windows.foundation.numerics.Matrix4x4.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8271b23u, 0x735fu, 0x5729u, 0xa98ee64ed189abc5uL)
    }
}

private fun abiISpatialGraphInteropPreviewStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialGraphInteropPreviewStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpatialGraphInteropPreviewStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

class SpatialGraphInteropPreview(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun tryCreateFrameOfReference(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.perception.spatial.preview.SpatialGraphInteropFrameOfReferencePreview? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialGraphInteropPreviewStatics2_6(factory("Windows.Perception.Spatial.Preview.SpatialGraphInteropPreview", guidOf(0x2490b15fu, 0x6cbdu, 0x4b1eu, 0xb76531e462a32df2uL)), coordinateSystem?.ptr, out.ptr))
            out.value?.let { windows.perception.spatial.preview.SpatialGraphInteropFrameOfReferencePreview(it) }
        }
    
        fun tryCreateFrameOfReference(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, relativePosition: windows.foundation.numerics.Vector3): windows.perception.spatial.preview.SpatialGraphInteropFrameOfReferencePreview? = memScoped {
            val s1 = allocArray<LongVar>(2)
            relativePosition.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialGraphInteropPreviewStatics2_7(factory("Windows.Perception.Spatial.Preview.SpatialGraphInteropPreview", guidOf(0x2490b15fu, 0x6cbdu, 0x4b1eu, 0xb76531e462a32df2uL)), coordinateSystem?.ptr, byValue(s1, 12L), out.ptr))
            out.value?.let { windows.perception.spatial.preview.SpatialGraphInteropFrameOfReferencePreview(it) }
        }
    
        fun tryCreateFrameOfReference(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, relativePosition: windows.foundation.numerics.Vector3, relativeOrientation: windows.foundation.numerics.Quaternion): windows.perception.spatial.preview.SpatialGraphInteropFrameOfReferencePreview? = memScoped {
            val s1 = allocArray<LongVar>(2)
            relativePosition.write(s1)
            val s2 = allocArray<LongVar>(2)
            relativeOrientation.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialGraphInteropPreviewStatics2_8(factory("Windows.Perception.Spatial.Preview.SpatialGraphInteropPreview", guidOf(0x2490b15fu, 0x6cbdu, 0x4b1eu, 0xb76531e462a32df2uL)), coordinateSystem?.ptr, byValue(s1, 12L), byValue(s2, 16L), out.ptr))
            out.value?.let { windows.perception.spatial.preview.SpatialGraphInteropFrameOfReferencePreview(it) }
        }
    
    }
}

