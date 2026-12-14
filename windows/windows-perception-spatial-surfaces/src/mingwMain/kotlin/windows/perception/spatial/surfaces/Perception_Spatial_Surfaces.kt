@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.perception.spatial.surfaces

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISpatialSurfaceInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_SpatialBoundingOrientedBox: CValue<GUID> get() = guidOf(0x9f88309u, 0x9f81u, 0x5207u, 0xbdb2abef926db18fuL)

private fun abiIReference_1_6_16936(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_SpatialBoundingOrientedBox(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.perception.spatial.SpatialBoundingOrientedBox get() = memScoped {
        val out = allocArray<LongVar>(5)
        checkHresult(abiIReference_1_6_16936(ptr, out))
        windows.perception.spatial.SpatialBoundingOrientedBox.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f88309u, 0x9f81u, 0x5207u, 0xbdb2abef926db18fuL)
    }
}

private fun abiISpatialSurfaceInfo_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_SpatialSurfaceMesh: CValue<GUID> get() = guidOf(0xf5938fadu, 0xa8a1u, 0x5f7eu, 0x9440bdb781ad26b6uL)

private fun abiISpatialSurfaceInfo_9(self: COpaquePointer?, a0: Double, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Double, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpatialSurfaceInfo_10(self: COpaquePointer?, a0: Double, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Double, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class SpatialSurfaceInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val updateTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISpatialSurfaceInfo_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun tryGetBounds(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.perception.spatial.surfaces.IReference_SpatialBoundingOrientedBox? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialSurfaceInfo_8(ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.perception.spatial.surfaces.IReference_SpatialBoundingOrientedBox(it) }
    }
    suspend fun tryComputeLatestMeshAsync(maxTrianglesPerCubicMeter: Double): windows.perception.spatial.surfaces.SpatialSurfaceMesh? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialSurfaceInfo_9(ptr, maxTrianglesPerCubicMeter, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4680f7f6u, 0x44c5u, 0x5fc6u, 0x8d51d6962915fa23uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.perception.spatial.surfaces.SpatialSurfaceMesh(it) }
            }
        }
    }
    suspend fun tryComputeLatestMeshAsync(maxTrianglesPerCubicMeter: Double, options: windows.perception.spatial.surfaces.SpatialSurfaceMeshOptions?): windows.perception.spatial.surfaces.SpatialSurfaceMesh? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialSurfaceInfo_10(ptr, maxTrianglesPerCubicMeter, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4680f7f6u, 0x44c5u, 0x5fc6u, 0x8d51d6962915fa23uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.perception.spatial.surfaces.SpatialSurfaceMesh(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8e9ebe7u, 0x39b7u, 0x3962u, 0xbb0357f56e1fb0a1uL)
    }
}

private fun abiISpatialSurfaceMesh_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMesh_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMesh_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMesh_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMesh_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMesh_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialSurfaceMesh(ptr: COpaquePointer) : Inspectable(ptr) {
    val surfaceInfo: windows.perception.spatial.surfaces.SpatialSurfaceInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialSurfaceMesh_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.surfaces.SpatialSurfaceInfo(it) }
    }
    val coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialSurfaceMesh_7(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }
    val triangleIndices: windows.perception.spatial.surfaces.SpatialSurfaceMeshBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialSurfaceMesh_8(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.surfaces.SpatialSurfaceMeshBuffer(it) }
    }
    val vertexPositions: windows.perception.spatial.surfaces.SpatialSurfaceMeshBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialSurfaceMesh_9(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.surfaces.SpatialSurfaceMeshBuffer(it) }
    }
    val vertexPositionScale: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialSurfaceMesh_10(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val vertexNormals: windows.perception.spatial.surfaces.SpatialSurfaceMeshBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialSurfaceMesh_11(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.surfaces.SpatialSurfaceMeshBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x108f57d9u, 0xdf0du, 0x3950u, 0xa0fdf972c77c27b4uL)
    }
}

private fun abiISpatialSurfaceMeshBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMeshBuffer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMeshBuffer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMeshBuffer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialSurfaceMeshBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    val format: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialSurfaceMeshBuffer_6(ptr, out.ptr))
        out.value
    }
    val stride: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISpatialSurfaceMeshBuffer_7(ptr, out.ptr))
        out.value
    }
    val elementCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISpatialSurfaceMeshBuffer_8(ptr, out.ptr))
        out.value
    }
    val data: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialSurfaceMeshBuffer_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93cf59e0u, 0x871fu, 0x33f8u, 0x98b203d101458f6fuL)
    }
}

private fun abiISpatialSurfaceMeshOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMeshOptions_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpatialSurfaceMeshOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMeshOptions_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpatialSurfaceMeshOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMeshOptions_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISpatialSurfaceMeshOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMeshOptions_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVectorView_DirectXPixelFormat: CValue<GUID> get() = guidOf(0x1edda1c2u, 0xf6eu, 0x516cu, 0x80b87687dcd1280euL)

private fun abiIVectorView_1_6_16958(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_16959(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_DirectXPixelFormat(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_16958(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16959(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1edda1c2u, 0xf6eu, 0x516cu, 0x80b87687dcd1280euL)
    }
}

private fun abiISpatialSurfaceMeshOptionsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMeshOptionsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceMeshOptionsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialSurfaceMeshOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Perception.Spatial.Surfaces.SpatialSurfaceMeshOptions"))
    var vertexPositionFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialSurfaceMeshOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpatialSurfaceMeshOptions_7(ptr, value))
        }
    var triangleIndexFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialSurfaceMeshOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpatialSurfaceMeshOptions_9(ptr, value))
        }
    var vertexNormalFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialSurfaceMeshOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISpatialSurfaceMeshOptions_11(ptr, value))
        }
    var includeVertexNormals: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialSurfaceMeshOptions_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpatialSurfaceMeshOptions_13(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2759f89u, 0x3572u, 0x3d2du, 0xa10d5fee9394aa37uL)
        val supportedVertexPositionFormats: windows.perception.spatial.surfaces.IVectorView_DirectXPixelFormat? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialSurfaceMeshOptionsStatics_6(factory("Windows.Perception.Spatial.Surfaces.SpatialSurfaceMeshOptions", guidOf(0x9b340abfu, 0x9781u, 0x4505u, 0x8935013575caae5euL)), out.ptr))
            out.value?.let { windows.perception.spatial.surfaces.IVectorView_DirectXPixelFormat(it) }
        }
    
        val supportedTriangleIndexFormats: windows.perception.spatial.surfaces.IVectorView_DirectXPixelFormat? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialSurfaceMeshOptionsStatics_7(factory("Windows.Perception.Spatial.Surfaces.SpatialSurfaceMeshOptions", guidOf(0x9b340abfu, 0x9781u, 0x4505u, 0x8935013575caae5euL)), out.ptr))
            out.value?.let { windows.perception.spatial.surfaces.IVectorView_DirectXPixelFormat(it) }
        }
    
        val supportedVertexNormalFormats: windows.perception.spatial.surfaces.IVectorView_DirectXPixelFormat? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialSurfaceMeshOptionsStatics_8(factory("Windows.Perception.Spatial.Surfaces.SpatialSurfaceMeshOptions", guidOf(0x9b340abfu, 0x9781u, 0x4505u, 0x8935013575caae5euL)), out.ptr))
            out.value?.let { windows.perception.spatial.surfaces.IVectorView_DirectXPixelFormat(it) }
        }
    
    }
}

val IID_IMapView_Guid_SpatialSurfaceInfo: CValue<GUID> get() = guidOf(0xeaa722b9u, 0x2859u, 0x593du, 0xbb660c538e415e71uL)

private fun abiIMapView_2_7_16963(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IMapView_Guid_SpatialSurfaceInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_16963(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeaa722b9u, 0x2859u, 0x593du, 0xbb660c538e415e71uL)
    }
}

private fun abiISpatialSurfaceObserver_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceObserver_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_SpatialBoundingVolume: CValue<GUID> get() = guidOf(0x89e8f1eeu, 0x3a2au, 0x5b69u, 0xa786cddcf7456a3auL)

val IID_IIterator_SpatialBoundingVolume: CValue<GUID> get() = guidOf(0xeb8385c5u, 0x775u, 0x5415u, 0x8f76327e6e388ac5uL)

private fun abiIIterator_1_6_16966(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_16967(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_16968(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_SpatialBoundingVolume(ptr: COpaquePointer) : ComIterator<windows.perception.spatial.SpatialBoundingVolume?>(ptr) {
    override val current: windows.perception.spatial.SpatialBoundingVolume? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_16966(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialBoundingVolume(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_16967(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_16968(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb8385c5u, 0x775u, 0x5415u, 0x8f76327e6e388ac5uL)
    }
}

private fun abiIIterable_1_6_16969(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_SpatialBoundingVolume(ptr: COpaquePointer) : ComIterable<windows.perception.spatial.SpatialBoundingVolume?>(ptr) {
    override fun first(): windows.perception.spatial.surfaces.IIterator_SpatialBoundingVolume? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_16969(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.surfaces.IIterator_SpatialBoundingVolume(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89e8f1eeu, 0x3a2au, 0x5b69u, 0xa786cddcf7456a3auL)
    }
}

private fun abiISpatialSurfaceObserver_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SpatialPerceptionAccessStatus: CValue<GUID> get() = guidOf(0xb425d126u, 0x1069u, 0x563fu, 0xa86344a30a8f071duL)

private fun abiISpatialSurfaceObserverStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialSurfaceObserverStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialSurfaceObserver(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Perception.Spatial.Surfaces.SpatialSurfaceObserver"))
    fun getObservedSurfaces(): windows.perception.spatial.surfaces.IMapView_Guid_SpatialSurfaceInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialSurfaceObserver_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.surfaces.IMapView_Guid_SpatialSurfaceInfo(it) }
    }
    fun setBoundingVolume(bounds: windows.perception.spatial.SpatialBoundingVolume?): Unit = memScoped {
        checkHresult(abiISpatialSurfaceObserver_7(ptr, bounds?.ptr))
        Unit
    }
    fun setBoundingVolumes(bounds: Inspectable?): Unit = memScoped {
        val q0 = bounds?.let { query(it.ptr, guidOf(0x89e8f1eeu, 0x3a2au, 0x5b69u, 0xa786cddcf7456a3auL)) }
        checkHresult(abiISpatialSurfaceObserver_8(ptr, q0))
        Unit
    }
    fun onObservedSurfacesChanged(handler: (windows.perception.spatial.surfaces.SpatialSurfaceObserver?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x8b31274au, 0x7693u, 0x52beu, 0x9014b0f5f65a3539uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.perception.spatial.surfaces.SpatialSurfaceObserver(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10b69819u, 0xddcau, 0x3483u, 0xac3a748fe8c86df5uL)
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpatialSurfaceObserverStatics_6(factory("Windows.Perception.Spatial.Surfaces.SpatialSurfaceObserver", guidOf(0x165951edu, 0x2108u, 0x4168u, 0x917587e027bc9285uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6ced54c8u, 0x7689u, 0x525au, 0x80e1956a9d85cd83uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISpatialSurfaceObserverStatics2_6(factory("Windows.Perception.Spatial.Surfaces.SpatialSurfaceObserver", guidOf(0xf534261u, 0xc55du, 0x4e6bu, 0xa895a19de69a42e3uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

