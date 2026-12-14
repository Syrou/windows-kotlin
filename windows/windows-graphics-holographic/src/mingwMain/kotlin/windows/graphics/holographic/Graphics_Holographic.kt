@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.graphics.holographic

import kotlinx.cinterop.*
import windows.runtime.*

data class HolographicAdapterId(val lowPart: UInt, val highPart: Int) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = lowPart
        fieldAt<IntVar>(memory, 4L).value = highPart
    }

    companion object {
        fun read(memory: COpaquePointer): HolographicAdapterId = HolographicAdapterId(fieldAt<UIntVar>(memory, 0L).value, fieldAt<IntVar>(memory, 4L).value)
    }
}

private fun abiIHolographicCamera_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera_8(self: COpaquePointer?, a0: Double): Int = method(self, 8).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIHolographicCamera_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera_11(self: COpaquePointer?, a0: Double): Int = method(self, 11).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIHolographicCamera_12(self: COpaquePointer?, a0: Double): Int = method(self, 12).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIHolographicCamera2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHolographicCamera3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_HolographicQuadLayer: CValue<GUID> get() = guidOf(0xda24dfccu, 0x4c54u, 0x5193u, 0x921dc685b57de559uL)

private fun abiIVector_1_6_10136(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_10137(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HolographicQuadLayer: CValue<GUID> get() = guidOf(0x1f51ecdfu, 0xcf2du, 0x5b7eu, 0xaae9d6628a518dbeuL)

private fun abiIVectorView_1_6_10138(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_10139(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_HolographicQuadLayer(ptr: COpaquePointer) : ComVector<windows.graphics.holographic.HolographicQuadLayer?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.holographic.HolographicQuadLayer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10138(ptr, index, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicQuadLayer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10139(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f51ecdfu, 0xcf2du, 0x5b7eu, 0xaae9d6628a518dbeuL)
    }
}

private fun abiIVector_1_8_10140(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_10141(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_10142(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_10143(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_10144(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_10145(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_10146(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_HolographicQuadLayer(ptr: COpaquePointer) : ComVector<windows.graphics.holographic.HolographicQuadLayer?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.holographic.HolographicQuadLayer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10136(ptr, index, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicQuadLayer(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10137(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.holographic.IVectorView_HolographicQuadLayer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10140(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IVectorView_HolographicQuadLayer(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.holographic.HolographicQuadLayer?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10141(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.holographic.HolographicQuadLayer?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10142(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10143(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.holographic.HolographicQuadLayer?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10144(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10145(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10146(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda24dfccu, 0x4c54u, 0x5193u, 0x921dc685b57de559uL)
    }
}

private fun abiIHolographicCamera3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCamera5_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHolographicCamera6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicCamera(ptr: COpaquePointer) : Inspectable(ptr) {
    val renderTargetSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicCamera_6(ptr, out))
        windows.foundation.Size.read(out)
    }
    var viewportScaleFactor: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIHolographicCamera_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHolographicCamera_8(ptr, value))
        }
    val isStereo: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicCamera_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHolographicCamera_10(ptr, out.ptr))
        out.value
    }
    fun setNearPlaneDistance(value0: Double): Unit = memScoped {
        checkHresult(abiIHolographicCamera_11(ptr, value0))
        Unit
    }
    fun setFarPlaneDistance(value0: Double): Unit = memScoped {
        checkHresult(abiIHolographicCamera_12(ptr, value0))
        Unit
    }
    val leftViewportParameters: windows.graphics.holographic.HolographicCameraViewportParameters? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCamera2_6(query(this@HolographicCamera.ptr, guidOf(0xb55b9f1au, 0xba8cu, 0x4f84u, 0xad792e7e1e2450f3uL)), out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicCameraViewportParameters(it) }
    }
    val rightViewportParameters: windows.graphics.holographic.HolographicCameraViewportParameters? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCamera2_7(query(this@HolographicCamera.ptr, guidOf(0xb55b9f1au, 0xba8cu, 0x4f84u, 0xad792e7e1e2450f3uL)), out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicCameraViewportParameters(it) }
    }
    val display: windows.graphics.holographic.HolographicDisplay? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCamera2_8(query(this@HolographicCamera.ptr, guidOf(0xb55b9f1au, 0xba8cu, 0x4f84u, 0xad792e7e1e2450f3uL)), out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicDisplay(it) }
    }
    var isPrimaryLayerEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicCamera3_6(query(this@HolographicCamera.ptr, guidOf(0x45aa4fb3u, 0x7b59u, 0x524eu, 0x4a3f4a6ad6650477uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHolographicCamera3_7(query(this@HolographicCamera.ptr, guidOf(0x45aa4fb3u, 0x7b59u, 0x524eu, 0x4a3f4a6ad6650477uL)), (if (value) 1 else 0).toUByte()))
        }
    val maxQuadLayerCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHolographicCamera3_8(query(this@HolographicCamera.ptr, guidOf(0x45aa4fb3u, 0x7b59u, 0x524eu, 0x4a3f4a6ad6650477uL)), out.ptr))
        out.value
    }
    val quadLayers: windows.graphics.holographic.IVector_HolographicQuadLayer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCamera3_9(query(this@HolographicCamera.ptr, guidOf(0x45aa4fb3u, 0x7b59u, 0x524eu, 0x4a3f4a6ad6650477uL)), out.ptr))
        out.value?.let { windows.graphics.holographic.IVector_HolographicQuadLayer(it) }
    }
    val canOverrideViewport: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicCamera4_6(query(this@HolographicCamera.ptr, guidOf(0x9a2531d6u, 0x4723u, 0x4f39u, 0xa9a59d05181d9b44uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isHardwareContentProtectionSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicCamera5_6(query(this@HolographicCamera.ptr, guidOf(0x229706f2u, 0x628du, 0x4ef5u, 0x9c08a63fdd7787c6uL)), out.ptr))
        out.value.toInt() != 0
    }
    var isHardwareContentProtectionEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicCamera5_7(query(this@HolographicCamera.ptr, guidOf(0x229706f2u, 0x628du, 0x4ef5u, 0x9c08a63fdd7787c6uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHolographicCamera5_8(query(this@HolographicCamera.ptr, guidOf(0x229706f2u, 0x628du, 0x4ef5u, 0x9c08a63fdd7787c6uL)), (if (value) 1 else 0).toUByte()))
        }
    val viewConfiguration: windows.graphics.holographic.HolographicViewConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCamera6_6(query(this@HolographicCamera.ptr, guidOf(0x209194fu, 0x632du, 0x5154u, 0xab520b5d15b12505uL)), out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicViewConfiguration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4e98445u, 0x9bedu, 0x4980u, 0x9ba0e87680d1cb74uL)
    }
}

private fun abiIHolographicCameraPose_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCameraPose_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_HolographicStereoTransform: CValue<GUID> get() = guidOf(0x6e67ce78u, 0xcc67u, 0x52c0u, 0xb635991db0bff5cauL)

private fun abiIReference_1_6_10155(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class HolographicStereoTransform(val left: windows.foundation.numerics.Matrix4x4, val right: windows.foundation.numerics.Matrix4x4) {
    fun write(memory: COpaquePointer) {
        left.write(shifted(memory, 0L))
        right.write(shifted(memory, 64L))
    }

    companion object {
        fun read(memory: COpaquePointer): HolographicStereoTransform = HolographicStereoTransform(windows.foundation.numerics.Matrix4x4.read(shifted(memory, 0L)), windows.foundation.numerics.Matrix4x4.read(shifted(memory, 64L)))
    }
}

class IReference_HolographicStereoTransform(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.graphics.holographic.HolographicStereoTransform get() = memScoped {
        val out = allocArray<LongVar>(16)
        checkHresult(abiIReference_1_6_10155(ptr, out))
        windows.graphics.holographic.HolographicStereoTransform.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e67ce78u, 0xcc67u, 0x52c0u, 0xb635991db0bff5cauL)
    }
}

private fun abiIHolographicCameraPose_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHolographicCameraPose_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_SpatialBoundingFrustum: CValue<GUID> get() = guidOf(0xf434faceu, 0xc36u, 0x5749u, 0xa8a00bb6ce78a614uL)

class IReference_SpatialBoundingFrustum(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.perception.spatial.SpatialBoundingFrustum get() = memScoped {
        val out = allocArray<LongVar>(12)
        checkHresult(abiIReference_1_6_10155(ptr, out))
        windows.perception.spatial.SpatialBoundingFrustum.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf434faceu, 0xc36u, 0x5749u, 0xa8a00bb6ce78a614uL)
    }
}

private fun abiIHolographicCameraPose_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHolographicCameraPose_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHolographicCameraPose_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCameraPose_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCameraPose2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIHolographicCameraPose2_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIHolographicCameraPose2_8(self: COpaquePointer?, a0: Long, a1: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, a1)

class HolographicCameraPose(ptr: COpaquePointer) : Inspectable(ptr) {
    val holographicCamera: windows.graphics.holographic.HolographicCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCameraPose_6(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicCamera(it) }
    }
    val viewport: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIHolographicCameraPose_7(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun tryGetViewTransform(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.graphics.holographic.IReference_HolographicStereoTransform? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCameraPose_8(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IReference_HolographicStereoTransform(it) }
    }
    val projectionTransform: windows.graphics.holographic.HolographicStereoTransform get() = memScoped {
        val out = allocArray<LongVar>(16)
        checkHresult(abiIHolographicCameraPose_9(ptr, out))
        windows.graphics.holographic.HolographicStereoTransform.read(out)
    }
    fun tryGetCullingFrustum(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.graphics.holographic.IReference_SpatialBoundingFrustum? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCameraPose_10(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IReference_SpatialBoundingFrustum(it) }
    }
    fun tryGetVisibleFrustum(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.graphics.holographic.IReference_SpatialBoundingFrustum? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCameraPose_11(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IReference_SpatialBoundingFrustum(it) }
    }
    val nearPlaneDistance: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIHolographicCameraPose_12(ptr, out.ptr))
        out.value
    }
    val farPlaneDistance: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIHolographicCameraPose_13(ptr, out.ptr))
        out.value
    }
    fun overrideViewTransform(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, coordinateSystemToViewTransform: windows.graphics.holographic.HolographicStereoTransform): Unit = memScoped {
        val s1 = allocArray<LongVar>(16)
        coordinateSystemToViewTransform.write(s1)
        checkHresult(abiIHolographicCameraPose2_6(query(this@HolographicCameraPose.ptr, guidOf(0x232be073u, 0x5d2du, 0x4560u, 0x814e2697c4fce16buL)), coordinateSystem?.ptr, byValue(s1, 128L)))
        Unit
    }
    fun overrideProjectionTransform(projectionTransform: windows.graphics.holographic.HolographicStereoTransform): Unit = memScoped {
        val s0 = allocArray<LongVar>(16)
        projectionTransform.write(s0)
        checkHresult(abiIHolographicCameraPose2_7(query(this@HolographicCameraPose.ptr, guidOf(0x232be073u, 0x5d2du, 0x4560u, 0x814e2697c4fce16buL)), byValue(s0, 128L)))
        Unit
    }
    fun overrideViewport(leftViewport: windows.foundation.Rect, rightViewport: windows.foundation.Rect): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        leftViewport.write(s0)
        val s1 = allocArray<LongVar>(2)
        rightViewport.write(s1)
        checkHresult(abiIHolographicCameraPose2_8(query(this@HolographicCameraPose.ptr, guidOf(0x232be073u, 0x5d2du, 0x4560u, 0x814e2697c4fce16buL)), byValue(s0, 16L), byValue(s1, 16L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7d7e30u, 0x12deu, 0x45bdu, 0x912bc7f6561599d1uL)
    }
}

private fun abiIHolographicCameraRenderingParameters_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIHolographicCameraRenderingParameters_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIHolographicCameraRenderingParameters_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3)

private fun abiIHolographicCameraRenderingParameters_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCameraRenderingParameters_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCameraRenderingParameters2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCameraRenderingParameters2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHolographicCameraRenderingParameters2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCameraRenderingParameters3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCameraRenderingParameters3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHolographicCameraRenderingParameters4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicCameraRenderingParameters4_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class HolographicCameraRenderingParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setFocusPoint(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, position: windows.foundation.numerics.Vector3): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        position.write(s1)
        checkHresult(abiIHolographicCameraRenderingParameters_6(ptr, coordinateSystem?.ptr, byValue(s1, 12L)))
        Unit
    }
    fun setFocusPoint(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, position: windows.foundation.numerics.Vector3, normal: windows.foundation.numerics.Vector3): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        position.write(s1)
        val s2 = allocArray<LongVar>(2)
        normal.write(s2)
        checkHresult(abiIHolographicCameraRenderingParameters_7(ptr, coordinateSystem?.ptr, byValue(s1, 12L), byValue(s2, 12L)))
        Unit
    }
    fun setFocusPoint(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, position: windows.foundation.numerics.Vector3, normal: windows.foundation.numerics.Vector3, linearVelocity: windows.foundation.numerics.Vector3): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        position.write(s1)
        val s2 = allocArray<LongVar>(2)
        normal.write(s2)
        val s3 = allocArray<LongVar>(2)
        linearVelocity.write(s3)
        checkHresult(abiIHolographicCameraRenderingParameters_8(ptr, coordinateSystem?.ptr, byValue(s1, 12L), byValue(s2, 12L), byValue(s3, 12L)))
        Unit
    }
    val direct3D11Device: windows.graphics.directx.direct3d11.IDirect3DDevice? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCameraRenderingParameters_9(ptr, out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DDevice(it) }
    }
    val direct3D11BackBuffer: windows.graphics.directx.direct3d11.IDirect3DSurface? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicCameraRenderingParameters_10(ptr, out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DSurface(it) }
    }
    var reprojectionMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHolographicCameraRenderingParameters2_6(query(this@HolographicCameraRenderingParameters.ptr, guidOf(0x261270e3u, 0xb696u, 0x4634u, 0x94d6be0681643599uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHolographicCameraRenderingParameters2_7(query(this@HolographicCameraRenderingParameters.ptr, guidOf(0x261270e3u, 0xb696u, 0x4634u, 0x94d6be0681643599uL)), value))
        }
    fun commitDirect3D11DepthBuffer(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xbf4a146u, 0x13c1u, 0x4694u, 0xbee37abf15eaf586uL)) }
        checkHresult(abiIHolographicCameraRenderingParameters2_8(query(this@HolographicCameraRenderingParameters.ptr, guidOf(0x261270e3u, 0xb696u, 0x4634u, 0x94d6be0681643599uL)), q0))
        Unit
    }
    var isContentProtectionEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicCameraRenderingParameters3_6(query(this@HolographicCameraRenderingParameters.ptr, guidOf(0xb1aa513fu, 0x136du, 0x4b06u, 0xb9d4e4b914cd0683uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHolographicCameraRenderingParameters3_7(query(this@HolographicCameraRenderingParameters.ptr, guidOf(0xb1aa513fu, 0x136du, 0x4b06u, 0xb9d4e4b914cd0683uL)), (if (value) 1 else 0).toUByte()))
        }
    var depthReprojectionMethod: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHolographicCameraRenderingParameters4_6(query(this@HolographicCameraRenderingParameters.ptr, guidOf(0x878fa4cu, 0xe163u, 0x57dcu, 0x82b7c406ab3e0537uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHolographicCameraRenderingParameters4_7(query(this@HolographicCameraRenderingParameters.ptr, guidOf(0x878fa4cu, 0xe163u, 0x57dcu, 0x82b7c406ab3e0537uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8eac2ed1u, 0x5bf4u, 0x4e16u, 0x8236ae0800c11d0duL)
    }
}

class HolographicCameraViewportParameters(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80cdf3f7u, 0x842au, 0x41e1u, 0x93ed5692ab1fbb10uL)
    }
}

object HolographicDepthReprojectionMethod {
    const val DepthReprojection: Int = 0
    const val AutoPlanar: Int = 1
}

private fun abiIHolographicDisplay_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicDisplay_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicDisplay_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicDisplay_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicDisplay_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicDisplay_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicDisplay2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicDisplay3_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIHolographicDisplayStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicDisplay(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicDisplay_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val maxViewportSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicDisplay_7(ptr, out))
        windows.foundation.Size.read(out)
    }
    val isStereo: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicDisplay_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isOpaque: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicDisplay_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val adapterId: windows.graphics.holographic.HolographicAdapterId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicDisplay_10(ptr, out))
        windows.graphics.holographic.HolographicAdapterId.read(out)
    }
    val spatialLocator: windows.perception.spatial.SpatialLocator? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicDisplay_11(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialLocator(it) }
    }
    val refreshRate: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIHolographicDisplay2_6(query(this@HolographicDisplay.ptr, guidOf(0x75ac3f82u, 0xe755u, 0x436cu, 0x8d964d32d131473euL)), out.ptr))
        out.value
    }
    fun tryGetViewConfiguration(kind: Int): windows.graphics.holographic.HolographicViewConfiguration? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicDisplay3_6(query(this@HolographicDisplay.ptr, guidOf(0xfc4c6ac6u, 0x6480u, 0x5008u, 0xb29e157d77c843f7uL)), kind, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicViewConfiguration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9acea414u, 0x1d9fu, 0x4090u, 0xa38890c06f6eae9cuL)
        fun getDefault(): windows.graphics.holographic.HolographicDisplay? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHolographicDisplayStatics_6(factory("Windows.Graphics.Holographic.HolographicDisplay", guidOf(0xcb374983u, 0xe7b0u, 0x4841u, 0x83553ae5b536e9a4uL)), out.ptr))
            out.value?.let { windows.graphics.holographic.HolographicDisplay(it) }
        }
    
    }
}

val IID_IVectorView_HolographicCamera: CValue<GUID> get() = guidOf(0x1d6c0aeu, 0xada5u, 0x50b0u, 0x856241fb1205bb4auL)

class IVectorView_HolographicCamera(ptr: COpaquePointer) : ComVector<windows.graphics.holographic.HolographicCamera?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.holographic.HolographicCamera? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10138(ptr, index, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicCamera(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10139(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d6c0aeu, 0xada5u, 0x50b0u, 0x856241fb1205bb4auL)
    }
}

private fun abiIHolographicFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrame_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHolographicFrame_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrame_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrame_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHolographicFrame_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrame_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIHolographicFrame_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHolographicFrame2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHolographicFrame3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

data class HolographicFrameId(val value: ULong) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = value
    }

    companion object {
        fun read(memory: COpaquePointer): HolographicFrameId = HolographicFrameId(fieldAt<ULongVar>(memory, 0L).value)
    }
}

class HolographicFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val addedCameras: windows.graphics.holographic.IVectorView_HolographicCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicFrame_6(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IVectorView_HolographicCamera(it) }
    }
    val removedCameras: windows.graphics.holographic.IVectorView_HolographicCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicFrame_7(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IVectorView_HolographicCamera(it) }
    }
    fun getRenderingParameters(cameraPose: windows.graphics.holographic.HolographicCameraPose?): windows.graphics.holographic.HolographicCameraRenderingParameters? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicFrame_8(ptr, cameraPose?.ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicCameraRenderingParameters(it) }
    }
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFrame_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val currentPrediction: windows.graphics.holographic.HolographicFramePrediction? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicFrame_10(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicFramePrediction(it) }
    }
    fun updateCurrentPrediction(): Unit = memScoped {
        checkHresult(abiIHolographicFrame_11(ptr))
        Unit
    }
    fun presentUsingCurrentPrediction(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHolographicFrame_12(ptr, out.ptr))
        out.value
    }
    fun presentUsingCurrentPrediction(waitBehavior: Int): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHolographicFrame_13(ptr, waitBehavior, out.ptr))
        out.value
    }
    fun waitForFrameToFinish(): Unit = memScoped {
        checkHresult(abiIHolographicFrame_14(ptr))
        Unit
    }
    fun getQuadLayerUpdateParameters(layer: windows.graphics.holographic.HolographicQuadLayer?): windows.graphics.holographic.HolographicQuadLayerUpdateParameters? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicFrame2_6(query(this@HolographicFrame.ptr, guidOf(0x283f37bfu, 0x3bf2u, 0x5e91u, 0x6633870574e6f217uL)), layer?.ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicQuadLayerUpdateParameters(it) }
    }
    val id: windows.graphics.holographic.HolographicFrameId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFrame3_6(query(this@HolographicFrame.ptr, guidOf(0xe5e964c9u, 0x8a27u, 0x55d3u, 0x9f9894530d369052uL)), out))
        windows.graphics.holographic.HolographicFrameId.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6988eb6u, 0xa8b9u, 0x3054u, 0xa6ebd624b6536375uL)
    }
}

val IID_IVectorView_HolographicCameraPose: CValue<GUID> get() = guidOf(0x17c5dfb1u, 0x6e87u, 0x5a17u, 0xa791ac07f8ee9292uL)

class IVectorView_HolographicCameraPose(ptr: COpaquePointer) : ComVector<windows.graphics.holographic.HolographicCameraPose?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.holographic.HolographicCameraPose? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10138(ptr, index, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicCameraPose(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10139(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17c5dfb1u, 0x6e87u, 0x5a17u, 0xa791ac07f8ee9292uL)
    }
}

private fun abiIHolographicFramePrediction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFramePrediction_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicFramePrediction(ptr: COpaquePointer) : Inspectable(ptr) {
    val cameraPoses: windows.graphics.holographic.IVectorView_HolographicCameraPose? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicFramePrediction_6(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IVectorView_HolographicCameraPose(it) }
    }
    val timestamp: windows.perception.PerceptionTimestamp? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicFramePrediction_7(ptr, out.ptr))
        out.value?.let { windows.perception.PerceptionTimestamp(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x520f4de1u, 0x5c0au, 0x4e79u, 0xa81e6abe02bb2739uL)
    }
}

object HolographicFramePresentResult {
    const val Success: Int = 0
    const val DeviceRemoved: Int = 1
}

object HolographicFramePresentWaitBehavior {
    const val WaitForFrameToFinish: Int = 0
    const val DoNotWaitForFrameToFinish: Int = 1
}

val IID_IVectorView_HolographicFramePresentationReport: CValue<GUID> get() = guidOf(0x14f37bau, 0xabc1u, 0x5d85u, 0x855eec053183a635uL)

class IVectorView_HolographicFramePresentationReport(ptr: COpaquePointer) : ComVector<windows.graphics.holographic.HolographicFramePresentationReport?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.holographic.HolographicFramePresentationReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10138(ptr, index, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicFramePresentationReport(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10139(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14f37bau, 0xabc1u, 0x5d85u, 0x855eec053183a635uL)
    }
}

private fun abiIHolographicFramePresentationMonitor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_10200(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class HolographicFramePresentationMonitor(ptr: COpaquePointer) : Inspectable(ptr) {
    fun readReports(): windows.graphics.holographic.IVectorView_HolographicFramePresentationReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicFramePresentationMonitor_6(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IVectorView_HolographicFramePresentationReport(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_10200(query(this@HolographicFramePresentationMonitor.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca87256cu, 0x6faeu, 0x428eu, 0xbb8325dfee51136buL)
    }
}

private fun abiIHolographicFramePresentationReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFramePresentationReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFramePresentationReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFramePresentationReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFramePresentationReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicFramePresentationReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val compositorGpuDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFramePresentationReport_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val appGpuDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFramePresentationReport_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val appGpuOverrun: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFramePresentationReport_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val missedPresentationOpportunityCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHolographicFramePresentationReport_9(ptr, out.ptr))
        out.value
    }
    val presentationCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHolographicFramePresentationReport_10(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80baf614u, 0xf2f4u, 0x4c8au, 0x8de3065c78f6d5deuL)
    }
}

private fun abiIHolographicFrameRenderingReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrameRenderingReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrameRenderingReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrameRenderingReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrameRenderingReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicFrameRenderingReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameId: windows.graphics.holographic.HolographicFrameId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFrameRenderingReport_6(ptr, out))
        windows.graphics.holographic.HolographicFrameId.read(out)
    }
    val missedLatchCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHolographicFrameRenderingReport_7(ptr, out.ptr))
        out.value
    }
    val systemRelativeFrameReadyTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFrameRenderingReport_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val systemRelativeActualGpuFinishTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFrameRenderingReport_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val systemRelativeTargetLatchTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFrameRenderingReport_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5f32de4u, 0xe384u, 0x51b3u, 0xb934f0d3a0f78606uL)
    }
}

val IID_IVector_HolographicFrameScanoutReport: CValue<GUID> get() = guidOf(0xa8081e2bu, 0x440du, 0x53fcu, 0xa310cf8a07ea0935uL)

val IID_IVectorView_HolographicFrameScanoutReport: CValue<GUID> get() = guidOf(0xa127f0f1u, 0xfb53u, 0x50e2u, 0x8a980ecaea62e32buL)

class IVectorView_HolographicFrameScanoutReport(ptr: COpaquePointer) : ComVector<windows.graphics.holographic.HolographicFrameScanoutReport?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.holographic.HolographicFrameScanoutReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_10138(ptr, index, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicFrameScanoutReport(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10139(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa127f0f1u, 0xfb53u, 0x50e2u, 0x8a980ecaea62e32buL)
    }
}

class IVector_HolographicFrameScanoutReport(ptr: COpaquePointer) : ComVector<windows.graphics.holographic.HolographicFrameScanoutReport?>(ptr) {
    override operator fun get(index: UInt): windows.graphics.holographic.HolographicFrameScanoutReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_10136(ptr, index, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicFrameScanoutReport(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_10137(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.graphics.holographic.IVectorView_HolographicFrameScanoutReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_10140(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IVectorView_HolographicFrameScanoutReport(it) }
    }
    operator fun set(index: UInt, value0: windows.graphics.holographic.HolographicFrameScanoutReport?): Unit = memScoped {
        checkHresult(abiIVector_1_10_10141(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.graphics.holographic.HolographicFrameScanoutReport?): Unit = memScoped {
        checkHresult(abiIVector_1_11_10142(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_10143(ptr, index))
        Unit
    }
    fun append(value0: windows.graphics.holographic.HolographicFrameScanoutReport?): Unit = memScoped {
        checkHresult(abiIVector_1_13_10144(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_10145(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_10146(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8081e2bu, 0x440du, 0x53fcu, 0xa310cf8a07ea0935uL)
    }
}

private fun abiIHolographicFrameScanoutMonitor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicFrameScanoutMonitor(ptr: COpaquePointer) : Inspectable(ptr) {
    fun readReports(): windows.graphics.holographic.IVector_HolographicFrameScanoutReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicFrameScanoutMonitor_6(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IVector_HolographicFrameScanoutReport(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_10200(query(this@HolographicFrameScanoutMonitor.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e83efa9u, 0x843cu, 0x5401u, 0x80959bc1b8b08638uL)
    }
}

private fun abiIHolographicFrameScanoutReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrameScanoutReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrameScanoutReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrameScanoutReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicFrameScanoutReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicFrameScanoutReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val renderingReport: windows.graphics.holographic.HolographicFrameRenderingReport? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicFrameScanoutReport_6(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicFrameRenderingReport(it) }
    }
    val missedScanoutCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIHolographicFrameScanoutReport_7(ptr, out.ptr))
        out.value
    }
    val systemRelativeLatchTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFrameScanoutReport_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val systemRelativeScanoutStartTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFrameScanoutReport_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val systemRelativePhotonTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicFrameScanoutReport_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebbe606u, 0x3a0u, 0x5ca0u, 0xb46ebba068d7233fuL)
    }
}

private fun abiIHolographicQuadLayer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicQuadLayer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicQuadLayerFactory_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIHolographicQuadLayerFactory_7(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class HolographicQuadLayer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(size: windows.foundation.Size) : this(newHolographicQuadLayer0(size))
    constructor(size: windows.foundation.Size, pixelFormat: Int) : this(newHolographicQuadLayer1(size, pixelFormat))
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_10200(query(this@HolographicQuadLayer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    val pixelFormat: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHolographicQuadLayer_6(ptr, out.ptr))
        out.value
    }
    val size: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicQuadLayer_7(ptr, out))
        windows.foundation.Size.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x903460c9u, 0xc9d9u, 0x5d5cu, 0x41aca2d5ab0fd331uL)
    }
}

private fun newHolographicQuadLayer0(size: windows.foundation.Size): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    size.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHolographicQuadLayerFactory_6(factory("Windows.Graphics.Holographic.HolographicQuadLayer", guidOf(0xa67538f3u, 0x5a14u, 0x5a10u, 0x489a455065b37b76uL)), byValue(s0, 8L), out.ptr))
    out.value!!
}

private fun newHolographicQuadLayer1(size: windows.foundation.Size, pixelFormat: Int): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(1)
    size.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIHolographicQuadLayerFactory_7(factory("Windows.Graphics.Holographic.HolographicQuadLayer", guidOf(0xa67538f3u, 0x5a14u, 0x5a10u, 0x489a455065b37b76uL)), byValue(s0, 8L), pixelFormat, out.ptr))
    out.value!!
}

private fun abiIHolographicQuadLayerUpdateParameters_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicQuadLayerUpdateParameters_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIHolographicQuadLayerUpdateParameters_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIHolographicQuadLayerUpdateParameters_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIHolographicQuadLayerUpdateParameters_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIHolographicQuadLayerUpdateParameters_11(self: COpaquePointer?, a0: Long, a1: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIHolographicQuadLayerUpdateParameters2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicQuadLayerUpdateParameters2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicQuadLayerUpdateParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    fun acquireBufferToUpdateContent(): windows.graphics.directx.direct3d11.IDirect3DSurface? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicQuadLayerUpdateParameters_6(ptr, out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DSurface(it) }
    }
    fun updateViewport(value0: windows.foundation.Rect): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        value0.write(s0)
        checkHresult(abiIHolographicQuadLayerUpdateParameters_7(ptr, byValue(s0, 16L)))
        Unit
    }
    fun updateContentProtectionEnabled(value0: Boolean): Unit = memScoped {
        checkHresult(abiIHolographicQuadLayerUpdateParameters_8(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun updateExtents(value0: windows.foundation.numerics.Vector2): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        value0.write(s0)
        checkHresult(abiIHolographicQuadLayerUpdateParameters_9(ptr, byValue(s0, 8L)))
        Unit
    }
    fun updateLocationWithStationaryMode(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, position: windows.foundation.numerics.Vector3, orientation: windows.foundation.numerics.Quaternion): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        position.write(s1)
        val s2 = allocArray<LongVar>(2)
        orientation.write(s2)
        checkHresult(abiIHolographicQuadLayerUpdateParameters_10(ptr, coordinateSystem?.ptr, byValue(s1, 12L), byValue(s2, 16L)))
        Unit
    }
    fun updateLocationWithDisplayRelativeMode(position: windows.foundation.numerics.Vector3, orientation: windows.foundation.numerics.Quaternion): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        position.write(s0)
        val s1 = allocArray<LongVar>(2)
        orientation.write(s1)
        checkHresult(abiIHolographicQuadLayerUpdateParameters_11(ptr, byValue(s0, 12L), byValue(s1, 16L)))
        Unit
    }
    val canAcquireWithHardwareProtection: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicQuadLayerUpdateParameters2_6(query(this@HolographicQuadLayerUpdateParameters.ptr, guidOf(0x4f33d32du, 0x82c1u, 0x46c1u, 0x89803cb70d98182buL)), out.ptr))
        out.value.toInt() != 0
    }
    fun acquireBufferToUpdateContentWithHardwareProtection(): windows.graphics.directx.direct3d11.IDirect3DSurface? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicQuadLayerUpdateParameters2_7(query(this@HolographicQuadLayerUpdateParameters.ptr, guidOf(0x4f33d32du, 0x82c1u, 0x46c1u, 0x89803cb70d98182buL)), out.ptr))
        out.value?.let { windows.graphics.directx.direct3d11.IDirect3DSurface(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b0ea3b0u, 0x798du, 0x5bcau, 0x55c22c0c762ebb08uL)
    }
}

object HolographicReprojectionMode {
    const val PositionAndOrientation: Int = 0
    const val OrientationOnly: Int = 1
    const val Disabled: Int = 2
}

private fun abiIHolographicSpace_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicSpace_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicSpace_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicSpace2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicSpace2_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIHolographicSpace2_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIHolographicSpace2_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIHolographicSpace3_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIHolographicSpaceStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicSpaceStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicSpaceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIHolographicSpaceStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicSpace(ptr: COpaquePointer) : Inspectable(ptr) {
    val primaryAdapterId: windows.graphics.holographic.HolographicAdapterId get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicSpace_6(ptr, out))
        windows.graphics.holographic.HolographicAdapterId.read(out)
    }
    fun setDirect3D11Device(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xa37624abu, 0x8d5fu, 0x4650u, 0x9d3e9eae3d9bc670uL)) }
        checkHresult(abiIHolographicSpace_7(ptr, q0))
        Unit
    }
    fun onCameraAdded(handler: (windows.graphics.holographic.HolographicSpace?, windows.graphics.holographic.HolographicSpaceCameraAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x71d80b7cu, 0x1d27u, 0x5102u, 0x83d14f0efc7c9d6fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.holographic.HolographicSpace(it) }
            val p1 = lent(a1) { windows.graphics.holographic.HolographicSpaceCameraAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onCameraRemoved(handler: (windows.graphics.holographic.HolographicSpace?, windows.graphics.holographic.HolographicSpaceCameraRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xdb68cfc3u, 0x874u, 0x502au, 0xa3b92b1fe86c67beuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.holographic.HolographicSpace(it) }
            val p1 = lent(a1) { windows.graphics.holographic.HolographicSpaceCameraRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun createNextFrame(): windows.graphics.holographic.HolographicFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicSpace_12(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicFrame(it) }
    }
    val userPresence: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHolographicSpace2_6(query(this@HolographicSpace.ptr, guidOf(0x4f81a9a8u, 0xb7ffu, 0x4883u, 0x98277d677287ea70uL)), out.ptr))
        out.value
    }
    fun onUserPresenceChanged(handler: (windows.graphics.holographic.HolographicSpace?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@HolographicSpace.ptr, guidOf(0x4f81a9a8u, 0xb7ffu, 0x4883u, 0x98277d677287ea70uL)), 7, 8, delegate2(guidOf(0x67aae2f2u, 0x42d8u, 0x5503u, 0x9131deeb45a6ca03uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.graphics.holographic.HolographicSpace(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun waitForNextFrameReady(): Unit = memScoped {
        checkHresult(abiIHolographicSpace2_9(query(this@HolographicSpace.ptr, guidOf(0x4f81a9a8u, 0xb7ffu, 0x4883u, 0x98277d677287ea70uL))))
        Unit
    }
    fun waitForNextFrameReadyWithHeadStart(requestedHeadStartDuration: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        requestedHeadStartDuration.write(s0)
        checkHresult(abiIHolographicSpace2_10(query(this@HolographicSpace.ptr, guidOf(0x4f81a9a8u, 0xb7ffu, 0x4883u, 0x98277d677287ea70uL)), byValue(s0, 8L)))
        Unit
    }
    fun createFramePresentationMonitor(maxQueuedReports: UInt): windows.graphics.holographic.HolographicFramePresentationMonitor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicSpace2_11(query(this@HolographicSpace.ptr, guidOf(0x4f81a9a8u, 0xb7ffu, 0x4883u, 0x98277d677287ea70uL)), maxQueuedReports, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicFramePresentationMonitor(it) }
    }
    fun createFrameScanoutMonitor(maxQueuedReports: UInt): windows.graphics.holographic.HolographicFrameScanoutMonitor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicSpace3_6(query(this@HolographicSpace.ptr, guidOf(0xdf1733d1u, 0xf224u, 0x587eu, 0x8d711e8fc8f07b1fuL)), maxQueuedReports, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicFrameScanoutMonitor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4380dba6u, 0x5e78u, 0x434fu, 0x807c3433d1efe8b7uL)
        val isSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIHolographicSpaceStatics2_6(factory("Windows.Graphics.Holographic.HolographicSpace", guidOf(0xe777088u, 0x75fcu, 0x48afu, 0x87580652f6f07c59uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val isAvailable: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIHolographicSpaceStatics2_7(factory("Windows.Graphics.Holographic.HolographicSpace", guidOf(0xe777088u, 0x75fcu, 0x48afu, 0x87580652f6f07c59uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun onIsAvailableChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Graphics.Holographic.HolographicSpace", guidOf(0xe777088u, 0x75fcu, 0x48afu, 0x87580652f6f07c59uL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun createForCoreWindow(window: windows.ui.core.CoreWindow?): windows.graphics.holographic.HolographicSpace? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHolographicSpaceStatics_6(factory("Windows.Graphics.Holographic.HolographicSpace", guidOf(0x364e6064u, 0xc8f2u, 0x3ba1u, 0x839166b8489e67fduL)), window?.ptr, out.ptr))
            out.value?.let { windows.graphics.holographic.HolographicSpace(it) }
        }
    
        val isConfigured: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIHolographicSpaceStatics3_6(factory("Windows.Graphics.Holographic.HolographicSpace", guidOf(0x3b00de3du, 0xb1a3u, 0x4dfeu, 0x8e79fec5909e6df8uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIHolographicSpaceCameraAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicSpaceCameraAddedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicSpaceCameraAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val camera: windows.graphics.holographic.HolographicCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicSpaceCameraAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicCamera(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicSpaceCameraAddedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58f1da35u, 0xbbb3u, 0x3c8fu, 0x993d6c80e7feb99fuL)
    }
}

private fun abiIHolographicSpaceCameraRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicSpaceCameraRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val camera: windows.graphics.holographic.HolographicCamera? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicSpaceCameraRemovedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicCamera(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x805444a8u, 0xf2aeu, 0x322eu, 0x8da9836a0a95a4c1uL)
    }
}

object HolographicSpaceUserPresence {
    const val Absent: Int = 0
    const val PresentPassive: Int = 1
    const val PresentActive: Int = 2
}

private fun abiIHolographicViewConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicViewConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicViewConfiguration_8(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IVectorView_DirectXPixelFormat: CValue<GUID> get() = guidOf(0x1edda1c2u, 0xf6eu, 0x516cu, 0x80b87687dcd1280euL)

class IVectorView_DirectXPixelFormat(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_10138(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10139(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1edda1c2u, 0xf6eu, 0x516cu, 0x80b87687dcd1280euL)
    }
}

private fun abiIHolographicViewConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicViewConfiguration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicViewConfiguration_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIHolographicViewConfiguration_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicViewConfiguration_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicViewConfiguration_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicViewConfiguration_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicViewConfiguration_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHolographicViewConfiguration_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVectorView_HolographicDepthReprojectionMethod: CValue<GUID> get() = guidOf(0x7ac6dc9eu, 0xea0bu, 0x594au, 0xb0ed2d1764ec58e9uL)

class IVectorView_HolographicDepthReprojectionMethod(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_10138(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_10139(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ac6dc9eu, 0xea0bu, 0x594au, 0xb0ed2d1764ec58e9uL)
    }
}

private fun abiIHolographicViewConfiguration2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HolographicViewConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val nativeRenderTargetSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicViewConfiguration_6(ptr, out))
        windows.foundation.Size.read(out)
    }
    val renderTargetSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicViewConfiguration_7(ptr, out))
        windows.foundation.Size.read(out)
    }
    fun requestRenderTargetSize(size: windows.foundation.Size): windows.foundation.Size = memScoped {
        val s0 = allocArray<LongVar>(1)
        size.write(s0)
        val out = allocArray<LongVar>(1)
        checkHresult(abiIHolographicViewConfiguration_8(ptr, byValue(s0, 8L), out))
        windows.foundation.Size.read(out)
    }
    val supportedPixelFormats: windows.graphics.holographic.IVectorView_DirectXPixelFormat? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicViewConfiguration_9(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.IVectorView_DirectXPixelFormat(it) }
    }
    var pixelFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHolographicViewConfiguration_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIHolographicViewConfiguration_11(ptr, value))
        }
    val isStereo: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicViewConfiguration_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val refreshRate: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIHolographicViewConfiguration_13(ptr, out.ptr))
        out.value
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIHolographicViewConfiguration_14(ptr, out.ptr))
        out.value
    }
    val display: windows.graphics.holographic.HolographicDisplay? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicViewConfiguration_15(ptr, out.ptr))
        out.value?.let { windows.graphics.holographic.HolographicDisplay(it) }
    }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIHolographicViewConfiguration_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIHolographicViewConfiguration_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    val supportedDepthReprojectionMethods: windows.graphics.holographic.IVectorView_HolographicDepthReprojectionMethod? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHolographicViewConfiguration2_6(query(this@HolographicViewConfiguration.ptr, guidOf(0xe241756eu, 0xe0d0u, 0x5019u, 0x9af51b165bc2f54euL)), out.ptr))
        out.value?.let { windows.graphics.holographic.IVectorView_HolographicDepthReprojectionMethod(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c1de6e6u, 0x67e9u, 0x5004u, 0xb02c67a3a122b576uL)
    }
}

object HolographicViewConfigurationKind {
    const val Display: Int = 0
    const val PhotoVideoCamera: Int = 1
}

