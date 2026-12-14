@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.perception.spatial

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISpatialAnchor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAnchor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAnchor2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAnchorStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialAnchorStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpatialAnchorStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

class SpatialAnchor(ptr: COpaquePointer) : Inspectable(ptr) {
    val coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialAnchor_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }
    val rawCoordinateSystem: windows.perception.spatial.SpatialCoordinateSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialAnchor_7(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }
    fun onRawCoordinateSystemAdjusted(handler: (windows.perception.spatial.SpatialAnchor?, windows.perception.spatial.SpatialAnchorRawCoordinateSystemAdjustedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xfa43f9e4u, 0x3558u, 0x59c8u, 0x9a776e8b765adcc8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.perception.spatial.SpatialAnchor(it) }
            val p1 = lent(a1) { windows.perception.spatial.SpatialAnchorRawCoordinateSystemAdjustedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val removedByUser: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialAnchor2_6(query(this@SpatialAnchor.ptr, guidOf(0xed17c908u, 0xa695u, 0x4cf6u, 0x92fd97263ba71047uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x529e5ceu, 0x1d34u, 0x3702u, 0xbceceabff578a869uL)
        fun tryCreateRelativeTo(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.perception.spatial.SpatialAnchor? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAnchorStatics_6(factory("Windows.Perception.Spatial.SpatialAnchor", guidOf(0xa9928642u, 0x174u, 0x311cu, 0xae790e5107669f16uL)), coordinateSystem?.ptr, out.ptr))
            out.value?.let { windows.perception.spatial.SpatialAnchor(it) }
        }
    
        fun tryCreateRelativeTo(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, position: windows.foundation.numerics.Vector3): windows.perception.spatial.SpatialAnchor? = memScoped {
            val s1 = allocArray<LongVar>(2)
            position.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAnchorStatics_7(factory("Windows.Perception.Spatial.SpatialAnchor", guidOf(0xa9928642u, 0x174u, 0x311cu, 0xae790e5107669f16uL)), coordinateSystem?.ptr, byValue(s1, 12L), out.ptr))
            out.value?.let { windows.perception.spatial.SpatialAnchor(it) }
        }
    
        fun tryCreateRelativeTo(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, position: windows.foundation.numerics.Vector3, orientation: windows.foundation.numerics.Quaternion): windows.perception.spatial.SpatialAnchor? = memScoped {
            val s1 = allocArray<LongVar>(2)
            position.write(s1)
            val s2 = allocArray<LongVar>(2)
            orientation.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAnchorStatics_8(factory("Windows.Perception.Spatial.SpatialAnchor", guidOf(0xa9928642u, 0x174u, 0x311cu, 0xae790e5107669f16uL)), coordinateSystem?.ptr, byValue(s1, 12L), byValue(s2, 16L), out.ptr))
            out.value?.let { windows.perception.spatial.SpatialAnchor(it) }
        }
    
    }
}

object SpatialAnchorExportPurpose {
    const val Relocalization: Int = 0
    const val Sharing: Int = 1
}

private fun abiISpatialAnchorExportSufficiency_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAnchorExportSufficiency_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAnchorExportSufficiency_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialAnchorExportSufficiency(ptr: COpaquePointer) : Inspectable(ptr) {
    val isMinimallySufficient: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialAnchorExportSufficiency_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val sufficiencyLevel: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpatialAnchorExportSufficiency_7(ptr, out.ptr))
        out.value
    }
    val recommendedSufficiencyLevel: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISpatialAnchorExportSufficiency_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77c25b2bu, 0x3409u, 0x4088u, 0xb91bfdfd05d1648fuL)
    }
}

val IID_IAsyncOperation_SpatialAnchorExportSufficiency: CValue<GUID> get() = guidOf(0x260957b8u, 0x5b76u, 0x5159u, 0x8dc5e03d74aa5f3duL)

private fun abiISpatialAnchorExporter_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiISpatialAnchorExporter_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISpatialAnchorExporterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SpatialPerceptionAccessStatus: CValue<GUID> get() = guidOf(0xb425d126u, 0x1069u, 0x563fu, 0xa86344a30a8f071duL)

private fun abiISpatialAnchorExporterStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialAnchorExporter(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getAnchorExportSufficiencyAsync(anchor: windows.perception.spatial.SpatialAnchor?, purpose: Int): windows.perception.spatial.SpatialAnchorExportSufficiency? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAnchorExporter_6(ptr, anchor?.ptr, purpose, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4b6593d2u, 0x11a8u, 0x513eu, 0x838d4226fb1e3c1fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.perception.spatial.SpatialAnchorExportSufficiency(it) }
            }
        }
    }
    suspend fun tryExportAnchorAsync(anchor: windows.perception.spatial.SpatialAnchor?, purpose: Int, stream: Inspectable?): Boolean {
        val operation = memScoped {
            val q2 = stream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAnchorExporter_7(ptr, anchor?.ptr, purpose, q2, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x9a2a4338u, 0x24fbu, 0x4269u, 0x89c588304aeef20fuL)
        fun getDefault(): windows.perception.spatial.SpatialAnchorExporter? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialAnchorExporterStatics_6(factory("Windows.Perception.Spatial.SpatialAnchorExporter", guidOf(0xed2507b8u, 0x2475u, 0x439cu, 0x85ff7fed341fdc88uL)), out.ptr))
            out.value?.let { windows.perception.spatial.SpatialAnchorExporter(it) }
        }
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpatialAnchorExporterStatics_7(factory("Windows.Perception.Spatial.SpatialAnchorExporter", guidOf(0xed2507b8u, 0x2475u, 0x439cu, 0x85ff7fed341fdc88uL)), out.ptr))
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
    
    }
}

val IID_IAsyncOperation_SpatialAnchorStore: CValue<GUID> get() = guidOf(0x1cd05e51u, 0x1457u, 0x5023u, 0x8f5dfe5e5a953423uL)

private fun abiISpatialAnchorManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialAnchorManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestStoreAsync(): windows.perception.spatial.SpatialAnchorStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpatialAnchorManagerStatics_6(factory("Windows.Perception.Spatial.SpatialAnchorManager", guidOf(0x88e30eabu, 0xf3b7u, 0x420bu, 0xb0868a80c07d910duL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x84c21a3au, 0x37au, 0x503fu, 0x8006ab577b7f6f66uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.perception.spatial.SpatialAnchorStore(it) }
                }
            }
        }
    
    }
}

private fun abiISpatialAnchorRawCoordinateSystemAdjustedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialAnchorRawCoordinateSystemAdjustedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldRawCoordinateSystemToNewRawCoordinateSystemTransform: windows.foundation.numerics.Matrix4x4 get() = memScoped {
        val out = allocArray<LongVar>(8)
        checkHresult(abiISpatialAnchorRawCoordinateSystemAdjustedEventArgs_6(ptr, out))
        windows.foundation.numerics.Matrix4x4.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1e81eb8u, 0x56c7u, 0x3117u, 0xa2e481e0fcf28e00uL)
    }
}

val IID_IMapView_String_SpatialAnchor: CValue<GUID> get() = guidOf(0x2d344564u, 0x21b1u, 0x5470u, 0xb013488cdde45c48uL)

private fun abiIMapView_2_6_16857(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_16858(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_16859(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_SpatialAnchor(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.perception.spatial.SpatialAnchor? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_16857(ptr, h0, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialAnchor(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_16858(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_16859(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d344564u, 0x21b1u, 0x5470u, 0xb013488cdde45c48uL)
    }
}

private fun abiISpatialAnchorStore_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAnchorStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpatialAnchorStore_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialAnchorStore_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SpatialAnchorStore(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getAllSavedAnchors(): windows.perception.spatial.IMapView_String_SpatialAnchor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialAnchorStore_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.IMapView_String_SpatialAnchor(it) }
    }
    fun trySave(id: String, anchor: windows.perception.spatial.SpatialAnchor?): Boolean = memScoped {
        val h0 = hstringOf(id)
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialAnchorStore_7(ptr, h0, anchor?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(id: String): Unit = memScoped {
        val h0 = hstringOf(id)
        checkHresult(abiISpatialAnchorStore_8(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiISpatialAnchorStore_9(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0bc3636u, 0x486au, 0x3cb0u, 0x9e6f1245165c4db6uL)
    }
}

val IID_IAsyncOperation_IMapView_String_SpatialAnchor: CValue<GUID> get() = guidOf(0xbbe07728u, 0xda33u, 0x52c5u, 0xaae0a5e74cdf0471uL)

private fun abiISpatialAnchorTransferManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_IKeyValuePair_String_SpatialAnchor: CValue<GUID> get() = guidOf(0x55f0fa8au, 0xafd4u, 0x5541u, 0xa1c336f12147d606uL)

val IID_IIterator_IKeyValuePair_String_SpatialAnchor: CValue<GUID> get() = guidOf(0x67a5f318u, 0x232u, 0x5900u, 0xac7e5c647d731cbcuL)

val IID_IKeyValuePair_String_SpatialAnchor: CValue<GUID> get() = guidOf(0x627298e7u, 0x68du, 0x53f6u, 0x9154d7d8d8091463uL)

private fun abiIKeyValuePair_2_6_16865(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_16866(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_SpatialAnchor(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_16865(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: windows.perception.spatial.SpatialAnchor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_16866(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialAnchor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x627298e7u, 0x68du, 0x53f6u, 0x9154d7d8d8091463uL)
    }
}

private fun abiIIterator_1_6_16867(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_16868(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_16869(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_SpatialAnchor(ptr: COpaquePointer) : ComIterator<windows.perception.spatial.IKeyValuePair_String_SpatialAnchor?>(ptr) {
    override val current: windows.perception.spatial.IKeyValuePair_String_SpatialAnchor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_16867(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.IKeyValuePair_String_SpatialAnchor(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_16868(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_16869(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67a5f318u, 0x232u, 0x5900u, 0xac7e5c647d731cbcuL)
    }
}

private fun abiIIterable_1_6_16870(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_IKeyValuePair_String_SpatialAnchor(ptr: COpaquePointer) : ComIterable<windows.perception.spatial.IKeyValuePair_String_SpatialAnchor?>(ptr) {
    override fun first(): windows.perception.spatial.IIterator_IKeyValuePair_String_SpatialAnchor? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_16870(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.IIterator_IKeyValuePair_String_SpatialAnchor(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55f0fa8au, 0xafd4u, 0x5541u, 0xa1c336f12147d606uL)
    }
}

private fun abiISpatialAnchorTransferManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpatialAnchorTransferManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialAnchorTransferManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun tryImportAnchorsAsync(stream: Inspectable?): windows.perception.spatial.IMapView_String_SpatialAnchor? {
            val operation = memScoped {
                val q0 = stream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpatialAnchorTransferManagerStatics_6(factory("Windows.Perception.Spatial.SpatialAnchorTransferManager", guidOf(0x3bbf9b9u, 0x12d8u, 0x4bceu, 0x8835c5df3ac0adabuL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3a950aa3u, 0x9c65u, 0x586eu, 0xaf751acf07190e90uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.perception.spatial.IMapView_String_SpatialAnchor(it) }
                }
            }
        }
    
        suspend fun tryExportAnchorsAsync(anchors: Inspectable?, stream: Inspectable?): Boolean {
            val operation = memScoped {
                val q0 = anchors?.let { query(it.ptr, guidOf(0x55f0fa8au, 0xafd4u, 0x5541u, 0xa1c336f12147d606uL)) }
                val q1 = stream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpatialAnchorTransferManagerStatics_7(factory("Windows.Perception.Spatial.SpatialAnchorTransferManager", guidOf(0x3bbf9b9u, 0x12d8u, 0x4bceu, 0x8835c5df3ac0adabuL)), q0, q1, out.ptr))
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
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpatialAnchorTransferManagerStatics_8(factory("Windows.Perception.Spatial.SpatialAnchorTransferManager", guidOf(0x3bbf9b9u, 0x12d8u, 0x4bceu, 0x8835c5df3ac0adabuL)), out.ptr))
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
    
    }
}

data class SpatialBoundingBox(val center: windows.foundation.numerics.Vector3, val extents: windows.foundation.numerics.Vector3) {
    fun write(memory: COpaquePointer) {
        center.write(shifted(memory, 0L))
        extents.write(shifted(memory, 12L))
    }

    companion object {
        fun read(memory: COpaquePointer): SpatialBoundingBox = SpatialBoundingBox(windows.foundation.numerics.Vector3.read(shifted(memory, 0L)), windows.foundation.numerics.Vector3.read(shifted(memory, 12L)))
    }
}

data class SpatialBoundingFrustum(val near: windows.foundation.numerics.Plane, val far: windows.foundation.numerics.Plane, val right: windows.foundation.numerics.Plane, val left: windows.foundation.numerics.Plane, val top: windows.foundation.numerics.Plane, val bottom: windows.foundation.numerics.Plane) {
    fun write(memory: COpaquePointer) {
        near.write(shifted(memory, 0L))
        far.write(shifted(memory, 16L))
        right.write(shifted(memory, 32L))
        left.write(shifted(memory, 48L))
        top.write(shifted(memory, 64L))
        bottom.write(shifted(memory, 80L))
    }

    companion object {
        fun read(memory: COpaquePointer): SpatialBoundingFrustum = SpatialBoundingFrustum(windows.foundation.numerics.Plane.read(shifted(memory, 0L)), windows.foundation.numerics.Plane.read(shifted(memory, 16L)), windows.foundation.numerics.Plane.read(shifted(memory, 32L)), windows.foundation.numerics.Plane.read(shifted(memory, 48L)), windows.foundation.numerics.Plane.read(shifted(memory, 64L)), windows.foundation.numerics.Plane.read(shifted(memory, 80L)))
    }
}

data class SpatialBoundingOrientedBox(val center: windows.foundation.numerics.Vector3, val extents: windows.foundation.numerics.Vector3, val orientation: windows.foundation.numerics.Quaternion) {
    fun write(memory: COpaquePointer) {
        center.write(shifted(memory, 0L))
        extents.write(shifted(memory, 12L))
        orientation.write(shifted(memory, 24L))
    }

    companion object {
        fun read(memory: COpaquePointer): SpatialBoundingOrientedBox = SpatialBoundingOrientedBox(windows.foundation.numerics.Vector3.read(shifted(memory, 0L)), windows.foundation.numerics.Vector3.read(shifted(memory, 12L)), windows.foundation.numerics.Quaternion.read(shifted(memory, 24L)))
    }
}

data class SpatialBoundingSphere(val center: windows.foundation.numerics.Vector3, val radius: Float) {
    fun write(memory: COpaquePointer) {
        center.write(shifted(memory, 0L))
        fieldAt<FloatVar>(memory, 12L).value = radius
    }

    companion object {
        fun read(memory: COpaquePointer): SpatialBoundingSphere = SpatialBoundingSphere(windows.foundation.numerics.Vector3.read(shifted(memory, 0L)), fieldAt<FloatVar>(memory, 12L).value)
    }
}

private fun abiISpatialBoundingVolumeStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpatialBoundingVolumeStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpatialBoundingVolumeStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISpatialBoundingVolumeStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class SpatialBoundingVolume(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb2065dau, 0x68c3u, 0x33dfu, 0xb7af4c787207999cuL)
        fun fromBox(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, box: windows.perception.spatial.SpatialBoundingBox): windows.perception.spatial.SpatialBoundingVolume? = memScoped {
            val s1 = allocArray<LongVar>(3)
            box.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialBoundingVolumeStatics_6(factory("Windows.Perception.Spatial.SpatialBoundingVolume", guidOf(0x5889117u, 0xb3e1u, 0x36d8u, 0xb017566181a5b196uL)), coordinateSystem?.ptr, byValue(s1, 24L), out.ptr))
            out.value?.let { windows.perception.spatial.SpatialBoundingVolume(it) }
        }
    
        fun fromOrientedBox(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, box: windows.perception.spatial.SpatialBoundingOrientedBox): windows.perception.spatial.SpatialBoundingVolume? = memScoped {
            val s1 = allocArray<LongVar>(5)
            box.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialBoundingVolumeStatics_7(factory("Windows.Perception.Spatial.SpatialBoundingVolume", guidOf(0x5889117u, 0xb3e1u, 0x36d8u, 0xb017566181a5b196uL)), coordinateSystem?.ptr, byValue(s1, 40L), out.ptr))
            out.value?.let { windows.perception.spatial.SpatialBoundingVolume(it) }
        }
    
        fun fromSphere(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, sphere: windows.perception.spatial.SpatialBoundingSphere): windows.perception.spatial.SpatialBoundingVolume? = memScoped {
            val s1 = allocArray<LongVar>(2)
            sphere.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialBoundingVolumeStatics_8(factory("Windows.Perception.Spatial.SpatialBoundingVolume", guidOf(0x5889117u, 0xb3e1u, 0x36d8u, 0xb017566181a5b196uL)), coordinateSystem?.ptr, byValue(s1, 16L), out.ptr))
            out.value?.let { windows.perception.spatial.SpatialBoundingVolume(it) }
        }
    
        fun fromFrustum(coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?, frustum: windows.perception.spatial.SpatialBoundingFrustum): windows.perception.spatial.SpatialBoundingVolume? = memScoped {
            val s1 = allocArray<LongVar>(12)
            frustum.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialBoundingVolumeStatics_9(factory("Windows.Perception.Spatial.SpatialBoundingVolume", guidOf(0x5889117u, 0xb3e1u, 0x36d8u, 0xb017566181a5b196uL)), coordinateSystem?.ptr, byValue(s1, 96L), out.ptr))
            out.value?.let { windows.perception.spatial.SpatialBoundingVolume(it) }
        }
    
    }
}

val IID_IReference_Matrix4x4: CValue<GUID> get() = guidOf(0xdacbffdcu, 0x68efu, 0x5fd0u, 0xb657782d0ac9807euL)

private fun abiIReference_1_6_16877(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Matrix4x4(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.numerics.Matrix4x4 get() = memScoped {
        val out = allocArray<LongVar>(8)
        checkHresult(abiIReference_1_6_16877(ptr, out))
        windows.foundation.numerics.Matrix4x4.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdacbffdcu, 0x68efu, 0x5fd0u, 0xb657782d0ac9807euL)
    }
}

private fun abiISpatialCoordinateSystem_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpatialCoordinateSystem(ptr: COpaquePointer) : Inspectable(ptr) {
    fun tryGetTransformTo(target: windows.perception.spatial.SpatialCoordinateSystem?): windows.perception.spatial.IReference_Matrix4x4? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialCoordinateSystem_6(ptr, target?.ptr, out.ptr))
        out.value?.let { windows.perception.spatial.IReference_Matrix4x4(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69ebca4bu, 0x60a3u, 0x3586u, 0xa65359a7bd676d07uL)
    }
}

private fun abiISpatialEntity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialEntity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialEntity_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialEntityFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialEntityFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class SpatialEntity(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(spatialAnchor: windows.perception.spatial.SpatialAnchor?) : this(newSpatialEntity0(spatialAnchor))
    constructor(spatialAnchor: windows.perception.spatial.SpatialAnchor?, propertySet: windows.foundation.collections.ValueSet?) : this(newSpatialEntity1(spatialAnchor, propertySet))
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialEntity_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val anchor: windows.perception.spatial.SpatialAnchor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialEntity_7(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialAnchor(it) }
    }
    val properties: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialEntity_8(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x166de955u, 0xe1ebu, 0x454cu, 0xba08e6c0668ddc65uL)
    }
}

private fun newSpatialEntity0(spatialAnchor: windows.perception.spatial.SpatialAnchor?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpatialEntityFactory_6(factory("Windows.Perception.Spatial.SpatialEntity", guidOf(0xe1f1e325u, 0x349fu, 0x4225u, 0xa2f34b01c15fe056uL)), spatialAnchor?.ptr, out.ptr))
    out.value!!
}

private fun newSpatialEntity1(spatialAnchor: windows.perception.spatial.SpatialAnchor?, propertySet: windows.foundation.collections.ValueSet?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISpatialEntityFactory_7(factory("Windows.Perception.Spatial.SpatialEntity", guidOf(0xe1f1e325u, 0x349fu, 0x4225u, 0xa2f34b01c15fe056uL)), spatialAnchor?.ptr, propertySet?.ptr, out.ptr))
    out.value!!
}

private fun abiISpatialEntityAddedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialEntityAddedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val entity: windows.perception.spatial.SpatialEntity? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialEntityAddedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialEntity(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa397f49bu, 0x156au, 0x4707u, 0xac2cd31d570ed399uL)
    }
}

private fun abiISpatialEntityRemovedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialEntityRemovedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val entity: windows.perception.spatial.SpatialEntity? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialEntityRemovedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialEntity(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91741800u, 0x536du, 0x4e9fu, 0xabf6415b5444d651uL)
    }
}

private fun abiISpatialEntityStore_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialEntityStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialEntityStore_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialEntityStoreStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialEntityStoreStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpatialEntityStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun saveAsync(entity: windows.perception.spatial.SpatialEntity?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialEntityStore_6(ptr, entity?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun removeAsync(entity: windows.perception.spatial.SpatialEntity?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialEntityStore_7(ptr, entity?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun createEntityWatcher(): windows.perception.spatial.SpatialEntityWatcher? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialEntityStore_8(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialEntityWatcher(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x329788bau, 0xe513u, 0x4f06u, 0x889d1be30ecf43e6uL)
        val isSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISpatialEntityStoreStatics_6(factory("Windows.Perception.Spatial.SpatialEntityStore", guidOf(0x6b4b389eu, 0x7c50u, 0x4e92u, 0x8a624d1d4b7ccd3euL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun tryGet(session: windows.system.remotesystems.RemoteSystemSession?): windows.perception.spatial.SpatialEntityStore? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialEntityStoreStatics_7(factory("Windows.Perception.Spatial.SpatialEntityStore", guidOf(0x6b4b389eu, 0x7c50u, 0x4e92u, 0x8a624d1d4b7ccd3euL)), session?.ptr, out.ptr))
            out.value?.let { windows.perception.spatial.SpatialEntityStore(it) }
        }
    
    }
}

private fun abiISpatialEntityUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialEntityUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val entity: windows.perception.spatial.SpatialEntity? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialEntityUpdatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialEntity(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5671766u, 0x627bu, 0x43cbu, 0xa49fb3be6d47deeduL)
    }
}

private fun abiISpatialEntityWatcher_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialEntityWatcher_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISpatialEntityWatcher_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SpatialEntityWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialEntityWatcher_6(ptr, out.ptr))
        out.value
    }
    fun onAdded(handler: (windows.perception.spatial.SpatialEntityWatcher?, windows.perception.spatial.SpatialEntityAddedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xf8edae01u, 0x6a30u, 0x52ccu, 0xb5438abdb26529b4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.perception.spatial.SpatialEntityWatcher(it) }
            val p1 = lent(a1) { windows.perception.spatial.SpatialEntityAddedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdated(handler: (windows.perception.spatial.SpatialEntityWatcher?, windows.perception.spatial.SpatialEntityUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xa15fd0c0u, 0x8a0au, 0x5a7du, 0x897af206cc509190uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.perception.spatial.SpatialEntityWatcher(it) }
            val p1 = lent(a1) { windows.perception.spatial.SpatialEntityUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.perception.spatial.SpatialEntityWatcher?, windows.perception.spatial.SpatialEntityRemovedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x36f982adu, 0xeaa2u, 0x5263u, 0x861e2acf030c9e17uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.perception.spatial.SpatialEntityWatcher(it) }
            val p1 = lent(a1) { windows.perception.spatial.SpatialEntityRemovedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.perception.spatial.SpatialEntityWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x50171823u, 0x30a9u, 0x5938u, 0x9f3b358d86169f2euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.perception.spatial.SpatialEntityWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun start(): Unit = memScoped {
        checkHresult(abiISpatialEntityWatcher_15(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiISpatialEntityWatcher_16(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb3b85fa0u, 0x6d5eu, 0x4bbcu, 0x805d5fe5b9ba1959uL)
    }
}

object SpatialEntityWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
    const val Aborted: Int = 5
}

object SpatialLocatability {
    const val Unavailable: Int = 0
    const val OrientationOnly: Int = 1
    const val PositionalTrackingActivating: Int = 2
    const val PositionalTrackingActive: Int = 3
    const val PositionalTrackingInhibited: Int = 4
}

private fun abiISpatialLocation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocation2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialLocation(ptr: COpaquePointer) : Inspectable(ptr) {
    val position: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialLocation_6(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val orientation: windows.foundation.numerics.Quaternion get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialLocation_7(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }
    val absoluteLinearVelocity: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialLocation_8(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val absoluteLinearAcceleration: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialLocation_9(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val absoluteAngularVelocity: windows.foundation.numerics.Quaternion get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialLocation_10(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }
    val absoluteAngularAcceleration: windows.foundation.numerics.Quaternion get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialLocation_11(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }
    val absoluteAngularVelocityAxisAngle: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialLocation2_6(query(this@SpatialLocation.ptr, guidOf(0x117f2416u, 0x38a7u, 0x4a18u, 0xb404ab8fabe1d78buL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val absoluteAngularAccelerationAxisAngle: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialLocation2_7(query(this@SpatialLocation.ptr, guidOf(0x117f2416u, 0x38a7u, 0x4a18u, 0xb404ab8fabe1d78buL)), out))
        windows.foundation.numerics.Vector3.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d81d29du, 0x24a1u, 0x37d5u, 0x8fa139b4f9ad67e2uL)
    }
}

private fun abiISpatialLocator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocator_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISpatialLocator_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocator_13(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpatialLocator_14(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiISpatialLocator_15(self: COpaquePointer?, a0: Long, a1: Long, a2: Double, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiISpatialLocator_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocator_17(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISpatialLocator_18(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiISpatialLocator_19(self: COpaquePointer?, a0: Long, a1: Long, a2: Double, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Double, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiISpatialLocatorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialLocator(ptr: COpaquePointer) : Inspectable(ptr) {
    val locatability: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialLocator_6(ptr, out.ptr))
        out.value
    }
    fun onLocatabilityChanged(handler: (windows.perception.spatial.SpatialLocator?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xdbb08ab5u, 0x6b40u, 0x55fbu, 0x83d350d5373a3b20uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.perception.spatial.SpatialLocator(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPositionalTrackingDeactivating(handler: (windows.perception.spatial.SpatialLocator?, windows.perception.spatial.SpatialLocatorPositionalTrackingDeactivatingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x34bf236cu, 0xe5d6u, 0x501fu, 0x8693bc1d8d431d7euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.perception.spatial.SpatialLocator(it) }
            val p1 = lent(a1) { windows.perception.spatial.SpatialLocatorPositionalTrackingDeactivatingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun tryLocateAtTimestamp(timestamp: windows.perception.PerceptionTimestamp?, coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem?): windows.perception.spatial.SpatialLocation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocator_11(ptr, timestamp?.ptr, coordinateSystem?.ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialLocation(it) }
    }
    fun createAttachedFrameOfReferenceAtCurrentHeading(): windows.perception.spatial.SpatialLocatorAttachedFrameOfReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocator_12(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialLocatorAttachedFrameOfReference(it) }
    }
    fun createAttachedFrameOfReferenceAtCurrentHeading(relativePosition: windows.foundation.numerics.Vector3): windows.perception.spatial.SpatialLocatorAttachedFrameOfReference? = memScoped {
        val s0 = allocArray<LongVar>(2)
        relativePosition.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocator_13(ptr, byValue(s0, 12L), out.ptr))
        out.value?.let { windows.perception.spatial.SpatialLocatorAttachedFrameOfReference(it) }
    }
    fun createAttachedFrameOfReferenceAtCurrentHeading(relativePosition: windows.foundation.numerics.Vector3, relativeOrientation: windows.foundation.numerics.Quaternion): windows.perception.spatial.SpatialLocatorAttachedFrameOfReference? = memScoped {
        val s0 = allocArray<LongVar>(2)
        relativePosition.write(s0)
        val s1 = allocArray<LongVar>(2)
        relativeOrientation.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocator_14(ptr, byValue(s0, 12L), byValue(s1, 16L), out.ptr))
        out.value?.let { windows.perception.spatial.SpatialLocatorAttachedFrameOfReference(it) }
    }
    fun createAttachedFrameOfReferenceAtCurrentHeading(relativePosition: windows.foundation.numerics.Vector3, relativeOrientation: windows.foundation.numerics.Quaternion, relativeHeadingInRadians: Double): windows.perception.spatial.SpatialLocatorAttachedFrameOfReference? = memScoped {
        val s0 = allocArray<LongVar>(2)
        relativePosition.write(s0)
        val s1 = allocArray<LongVar>(2)
        relativeOrientation.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocator_15(ptr, byValue(s0, 12L), byValue(s1, 16L), relativeHeadingInRadians, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialLocatorAttachedFrameOfReference(it) }
    }
    fun createStationaryFrameOfReferenceAtCurrentLocation(): windows.perception.spatial.SpatialStationaryFrameOfReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocator_16(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialStationaryFrameOfReference(it) }
    }
    fun createStationaryFrameOfReferenceAtCurrentLocation(relativePosition: windows.foundation.numerics.Vector3): windows.perception.spatial.SpatialStationaryFrameOfReference? = memScoped {
        val s0 = allocArray<LongVar>(2)
        relativePosition.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocator_17(ptr, byValue(s0, 12L), out.ptr))
        out.value?.let { windows.perception.spatial.SpatialStationaryFrameOfReference(it) }
    }
    fun createStationaryFrameOfReferenceAtCurrentLocation(relativePosition: windows.foundation.numerics.Vector3, relativeOrientation: windows.foundation.numerics.Quaternion): windows.perception.spatial.SpatialStationaryFrameOfReference? = memScoped {
        val s0 = allocArray<LongVar>(2)
        relativePosition.write(s0)
        val s1 = allocArray<LongVar>(2)
        relativeOrientation.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocator_18(ptr, byValue(s0, 12L), byValue(s1, 16L), out.ptr))
        out.value?.let { windows.perception.spatial.SpatialStationaryFrameOfReference(it) }
    }
    fun createStationaryFrameOfReferenceAtCurrentLocation(relativePosition: windows.foundation.numerics.Vector3, relativeOrientation: windows.foundation.numerics.Quaternion, relativeHeadingInRadians: Double): windows.perception.spatial.SpatialStationaryFrameOfReference? = memScoped {
        val s0 = allocArray<LongVar>(2)
        relativePosition.write(s0)
        val s1 = allocArray<LongVar>(2)
        relativeOrientation.write(s1)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocator_19(ptr, byValue(s0, 12L), byValue(s1, 16L), relativeHeadingInRadians, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialStationaryFrameOfReference(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6478925u, 0x9e0cu, 0x3bb6u, 0x997eb64ecca24cf4uL)
        fun getDefault(): windows.perception.spatial.SpatialLocator? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialLocatorStatics_6(factory("Windows.Perception.Spatial.SpatialLocator", guidOf(0xb76e3340u, 0xa7c2u, 0x361bu, 0xbb8256e93b89b1bbuL)), out.ptr))
            out.value?.let { windows.perception.spatial.SpatialLocator(it) }
        }
    
    }
}

private fun abiISpatialLocatorAttachedFrameOfReference_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocatorAttachedFrameOfReference_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISpatialLocatorAttachedFrameOfReference_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocatorAttachedFrameOfReference_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISpatialLocatorAttachedFrameOfReference_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiISpatialLocatorAttachedFrameOfReference_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_16877(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiISpatialLocatorAttachedFrameOfReference_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SpatialLocatorAttachedFrameOfReference(ptr: COpaquePointer) : Inspectable(ptr) {
    var relativePosition: windows.foundation.numerics.Vector3
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialLocatorAttachedFrameOfReference_6(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiISpatialLocatorAttachedFrameOfReference_7(ptr, byValue(s0, 12L)))
        }
    var relativeOrientation: windows.foundation.numerics.Quaternion
        get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiISpatialLocatorAttachedFrameOfReference_8(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(2)
            value.write(s0)
            checkHresult(abiISpatialLocatorAttachedFrameOfReference_9(ptr, byValue(s0, 16L)))
        }
    fun adjustHeading(headingOffsetInRadians: Double): Unit = memScoped {
        checkHresult(abiISpatialLocatorAttachedFrameOfReference_10(ptr, headingOffsetInRadians))
        Unit
    }
    fun getStationaryCoordinateSystemAtTimestamp(timestamp: windows.perception.PerceptionTimestamp?): windows.perception.spatial.SpatialCoordinateSystem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocatorAttachedFrameOfReference_11(ptr, timestamp?.ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }
    fun tryGetRelativeHeadingAtTimestamp(timestamp: windows.perception.PerceptionTimestamp?): windows.perception.spatial.IReference_Double? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialLocatorAttachedFrameOfReference_12(ptr, timestamp?.ptr, out.ptr))
        out.value?.let { windows.perception.spatial.IReference_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe1774ef6u, 0x1f4fu, 0x499cu, 0x9625ef5e6ed7a048uL)
    }
}

private fun abiISpatialLocatorPositionalTrackingDeactivatingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialLocatorPositionalTrackingDeactivatingEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class SpatialLocatorPositionalTrackingDeactivatingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var canceled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISpatialLocatorPositionalTrackingDeactivatingEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISpatialLocatorPositionalTrackingDeactivatingEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8a84063u, 0xe3f4u, 0x368bu, 0x90619ea9d1d6cc16uL)
    }
}

object SpatialLookDirectionRange {
    const val ForwardOnly: Int = 0
    const val Omnidirectional: Int = 1
}

object SpatialMovementRange {
    const val NoMovement: Int = 0
    const val Bounded: Int = 1
}

object SpatialPerceptionAccessStatus {
    const val Unspecified: Int = 0
    const val Allowed: Int = 1
    const val DeniedByUser: Int = 2
    const val DeniedBySystem: Int = 3
}

data class SpatialRay(val origin: windows.foundation.numerics.Vector3, val direction: windows.foundation.numerics.Vector3) {
    fun write(memory: COpaquePointer) {
        origin.write(shifted(memory, 0L))
        direction.write(shifted(memory, 12L))
    }

    companion object {
        fun read(memory: COpaquePointer): SpatialRay = SpatialRay(windows.foundation.numerics.Vector3.read(shifted(memory, 0L)), windows.foundation.numerics.Vector3.read(shifted(memory, 12L)))
    }
}

private fun abiISpatialStageFrameOfReference_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialStageFrameOfReference_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialStageFrameOfReference_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISpatialStageFrameOfReference_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISpatialStageFrameOfReferenceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_SpatialStageFrameOfReference: CValue<GUID> get() = guidOf(0xb4d8b1bfu, 0x1d66u, 0x5458u, 0xa5df3f4f6c366c58uL)

private fun abiISpatialStageFrameOfReferenceStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialStageFrameOfReference(ptr: COpaquePointer) : Inspectable(ptr) {
    val coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialStageFrameOfReference_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }
    val movementRange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialStageFrameOfReference_7(ptr, out.ptr))
        out.value
    }
    val lookDirectionRange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISpatialStageFrameOfReference_8(ptr, out.ptr))
        out.value
    }
    fun getCoordinateSystemAtCurrentLocation(locator: windows.perception.spatial.SpatialLocator?): windows.perception.spatial.SpatialCoordinateSystem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialStageFrameOfReference_9(ptr, locator?.ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a8a3464u, 0xad0du, 0x4590u, 0xab8633062b674926uL)
        val current: windows.perception.spatial.SpatialStageFrameOfReference? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISpatialStageFrameOfReferenceStatics_6(factory("Windows.Perception.Spatial.SpatialStageFrameOfReference", guidOf(0xf78d5c4du, 0xa0a4u, 0x499cu, 0x8d91a8c965d40654uL)), out.ptr))
            out.value?.let { windows.perception.spatial.SpatialStageFrameOfReference(it) }
        }
    
        fun onCurrentChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Perception.Spatial.SpatialStageFrameOfReference", guidOf(0xf78d5c4du, 0xa0a4u, 0x499cu, 0x8d91a8c965d40654uL)), 7, 8, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        suspend fun requestNewStageAsync(): windows.perception.spatial.SpatialStageFrameOfReference? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISpatialStageFrameOfReferenceStatics_9(factory("Windows.Perception.Spatial.SpatialStageFrameOfReference", guidOf(0xf78d5c4du, 0xa0a4u, 0x499cu, 0x8d91a8c965d40654uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfbb7e9fbu, 0xe49au, 0x54e1u, 0x8c83d1a87e4d2304uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.perception.spatial.SpatialStageFrameOfReference(it) }
                }
            }
        }
    
    }
}

private fun abiISpatialStationaryFrameOfReference_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SpatialStationaryFrameOfReference(ptr: COpaquePointer) : Inspectable(ptr) {
    val coordinateSystem: windows.perception.spatial.SpatialCoordinateSystem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISpatialStationaryFrameOfReference_6(ptr, out.ptr))
        out.value?.let { windows.perception.spatial.SpatialCoordinateSystem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9dbccb9u, 0xbcf8u, 0x3e7fu, 0xbe7e7edccbb178a8uL)
    }
}

