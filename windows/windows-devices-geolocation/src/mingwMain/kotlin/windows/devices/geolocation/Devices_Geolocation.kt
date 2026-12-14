@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.geolocation

import kotlinx.cinterop.*
import windows.runtime.*

object AltitudeReferenceSystem {
    const val Unspecified: Int = 0
    const val Terrain: Int = 1
    const val Ellipsoid: Int = 2
    const val Geoid: Int = 3
    const val Surface: Int = 4
}

data class BasicGeoposition(val latitude: Double, val longitude: Double, val altitude: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<DoubleVar>(memory, 0L).value = latitude
        fieldAt<DoubleVar>(memory, 8L).value = longitude
        fieldAt<DoubleVar>(memory, 16L).value = altitude
    }

    companion object {
        fun read(memory: COpaquePointer): BasicGeoposition = BasicGeoposition(fieldAt<DoubleVar>(memory, 0L).value, fieldAt<DoubleVar>(memory, 8L).value, fieldAt<DoubleVar>(memory, 16L).value)
    }
}

private fun abiICivicAddress_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICivicAddress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICivicAddress_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICivicAddress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICivicAddress_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CivicAddress(ptr: COpaquePointer) : Inspectable(ptr) {
    val country: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICivicAddress_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val state: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICivicAddress_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val city: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICivicAddress_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val postalCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICivicAddress_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICivicAddress_10(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8567a1au, 0x64f4u, 0x4d48u, 0xbceaf6b008eca34cuL)
    }
}

private fun abiIGeoboundingBox_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeoboundingBox_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeoboundingBox_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeoboundingBox_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeoboundingBox_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeoshape_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeoshape_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeoshape_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeoboundingBoxFactory_6(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIGeoboundingBoxFactory_7(self: COpaquePointer?, a0: Long, a1: Long, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIGeoboundingBoxFactory_8(self: COpaquePointer?, a0: Long, a1: Long, a2: Int, a3: UInt, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3.toInt(), address(a4))

val IID_IIterable_BasicGeoposition: CValue<GUID> get() = guidOf(0x922399a8u, 0x93u, 0x5009u, 0xa8d2f87b0eae75f5uL)

val IID_IIterator_BasicGeoposition: CValue<GUID> get() = guidOf(0x1b4e26a1u, 0x88e4u, 0x5872u, 0xbb2d4f31700828b2uL)

private fun abiIIterator_1_6_5871(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_5872(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_5873(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_BasicGeoposition(ptr: COpaquePointer) : ComIterator<windows.devices.geolocation.BasicGeoposition>(ptr) {
    override val current: windows.devices.geolocation.BasicGeoposition get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIIterator_1_6_5871(ptr, out))
        windows.devices.geolocation.BasicGeoposition.read(out)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_5872(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_5873(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b4e26a1u, 0x88e4u, 0x5872u, 0xbb2d4f31700828b2uL)
    }
}

private fun abiIIterable_1_6_5874(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_BasicGeoposition(ptr: COpaquePointer) : ComIterable<windows.devices.geolocation.BasicGeoposition>(ptr) {
    override fun first(): windows.devices.geolocation.IIterator_BasicGeoposition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_5874(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IIterator_BasicGeoposition(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x922399a8u, 0x93u, 0x5009u, 0xa8d2f87b0eae75f5uL)
    }
}

private fun abiIGeoboundingBoxStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGeoboundingBoxStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIGeoboundingBoxStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

class GeoboundingBox(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(northwestCorner: windows.devices.geolocation.BasicGeoposition, southeastCorner: windows.devices.geolocation.BasicGeoposition) : this(newGeoboundingBox0(northwestCorner, southeastCorner))
    constructor(northwestCorner: windows.devices.geolocation.BasicGeoposition, southeastCorner: windows.devices.geolocation.BasicGeoposition, altitudeReferenceSystem: Int) : this(newGeoboundingBox1(northwestCorner, southeastCorner, altitudeReferenceSystem))
    constructor(northwestCorner: windows.devices.geolocation.BasicGeoposition, southeastCorner: windows.devices.geolocation.BasicGeoposition, altitudeReferenceSystem: Int, spatialReferenceId: UInt) : this(newGeoboundingBox2(northwestCorner, southeastCorner, altitudeReferenceSystem, spatialReferenceId))
    val northwestCorner: windows.devices.geolocation.BasicGeoposition get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIGeoboundingBox_6(ptr, out))
        windows.devices.geolocation.BasicGeoposition.read(out)
    }
    val southeastCorner: windows.devices.geolocation.BasicGeoposition get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIGeoboundingBox_7(ptr, out))
        windows.devices.geolocation.BasicGeoposition.read(out)
    }
    val center: windows.devices.geolocation.BasicGeoposition get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIGeoboundingBox_8(ptr, out))
        windows.devices.geolocation.BasicGeoposition.read(out)
    }
    val minAltitude: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGeoboundingBox_9(ptr, out.ptr))
        out.value
    }
    val maxAltitude: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGeoboundingBox_10(ptr, out.ptr))
        out.value
    }
    val geoshapeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeoshape_6(query(this@GeoboundingBox.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }
    val spatialReferenceId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGeoshape_7(query(this@GeoboundingBox.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }
    val altitudeReferenceSystem: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeoshape_8(query(this@GeoboundingBox.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x896c80bu, 0x274fu, 0x43dau, 0x9a06cbfcdaeb4ec2uL)
        fun tryCompute(positions: Inspectable?): windows.devices.geolocation.GeoboundingBox? = memScoped {
            val q0 = positions?.let { query(it.ptr, guidOf(0x922399a8u, 0x93u, 0x5009u, 0xa8d2f87b0eae75f5uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeoboundingBoxStatics_6(factory("Windows.Devices.Geolocation.GeoboundingBox", guidOf(0x67b80708u, 0xe61au, 0x4cd0u, 0x841b93233792b5cauL)), q0, out.ptr))
            out.value?.let { windows.devices.geolocation.GeoboundingBox(it) }
        }
    
        fun tryCompute(positions: Inspectable?, altitudeRefSystem: Int): windows.devices.geolocation.GeoboundingBox? = memScoped {
            val q0 = positions?.let { query(it.ptr, guidOf(0x922399a8u, 0x93u, 0x5009u, 0xa8d2f87b0eae75f5uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeoboundingBoxStatics_7(factory("Windows.Devices.Geolocation.GeoboundingBox", guidOf(0x67b80708u, 0xe61au, 0x4cd0u, 0x841b93233792b5cauL)), q0, altitudeRefSystem, out.ptr))
            out.value?.let { windows.devices.geolocation.GeoboundingBox(it) }
        }
    
        fun tryCompute(positions: Inspectable?, altitudeRefSystem: Int, spatialReferenceId: UInt): windows.devices.geolocation.GeoboundingBox? = memScoped {
            val q0 = positions?.let { query(it.ptr, guidOf(0x922399a8u, 0x93u, 0x5009u, 0xa8d2f87b0eae75f5uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeoboundingBoxStatics_8(factory("Windows.Devices.Geolocation.GeoboundingBox", guidOf(0x67b80708u, 0xe61au, 0x4cd0u, 0x841b93233792b5cauL)), q0, altitudeRefSystem, spatialReferenceId, out.ptr))
            out.value?.let { windows.devices.geolocation.GeoboundingBox(it) }
        }
    
    }
}

private fun newGeoboundingBox0(northwestCorner: windows.devices.geolocation.BasicGeoposition, southeastCorner: windows.devices.geolocation.BasicGeoposition): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(3)
    northwestCorner.write(s0)
    val s1 = allocArray<LongVar>(3)
    southeastCorner.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeoboundingBoxFactory_6(factory("Windows.Devices.Geolocation.GeoboundingBox", guidOf(0x4dfba589u, 0x411u, 0x4abcu, 0xb3b55bbccb57d98cuL)), byValue(s0, 24L), byValue(s1, 24L), out.ptr))
    out.value!!
}

private fun newGeoboundingBox1(northwestCorner: windows.devices.geolocation.BasicGeoposition, southeastCorner: windows.devices.geolocation.BasicGeoposition, altitudeReferenceSystem: Int): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(3)
    northwestCorner.write(s0)
    val s1 = allocArray<LongVar>(3)
    southeastCorner.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeoboundingBoxFactory_7(factory("Windows.Devices.Geolocation.GeoboundingBox", guidOf(0x4dfba589u, 0x411u, 0x4abcu, 0xb3b55bbccb57d98cuL)), byValue(s0, 24L), byValue(s1, 24L), altitudeReferenceSystem, out.ptr))
    out.value!!
}

private fun newGeoboundingBox2(northwestCorner: windows.devices.geolocation.BasicGeoposition, southeastCorner: windows.devices.geolocation.BasicGeoposition, altitudeReferenceSystem: Int, spatialReferenceId: UInt): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(3)
    northwestCorner.write(s0)
    val s1 = allocArray<LongVar>(3)
    southeastCorner.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeoboundingBoxFactory_8(factory("Windows.Devices.Geolocation.GeoboundingBox", guidOf(0x4dfba589u, 0x411u, 0x4abcu, 0xb3b55bbccb57d98cuL)), byValue(s0, 24L), byValue(s1, 24L), altitudeReferenceSystem, spatialReferenceId, out.ptr))
    out.value!!
}

private fun abiIGeocircle_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocircle_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocircleFactory_6(self: COpaquePointer?, a0: Long, a1: Double, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Double, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIGeocircleFactory_7(self: COpaquePointer?, a0: Long, a1: Double, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Double, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIGeocircleFactory_8(self: COpaquePointer?, a0: Long, a1: Double, a2: Int, a3: UInt, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Double, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3.toInt(), address(a4))

class Geocircle(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(position: windows.devices.geolocation.BasicGeoposition, radius: Double) : this(newGeocircle0(position, radius))
    constructor(position: windows.devices.geolocation.BasicGeoposition, radius: Double, altitudeReferenceSystem: Int) : this(newGeocircle1(position, radius, altitudeReferenceSystem))
    constructor(position: windows.devices.geolocation.BasicGeoposition, radius: Double, altitudeReferenceSystem: Int, spatialReferenceId: UInt) : this(newGeocircle2(position, radius, altitudeReferenceSystem, spatialReferenceId))
    val center: windows.devices.geolocation.BasicGeoposition get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIGeocircle_6(ptr, out))
        windows.devices.geolocation.BasicGeoposition.read(out)
    }
    val radius: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGeocircle_7(ptr, out.ptr))
        out.value
    }
    val geoshapeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeoshape_6(query(this@Geocircle.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }
    val spatialReferenceId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGeoshape_7(query(this@Geocircle.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }
    val altitudeReferenceSystem: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeoshape_8(query(this@Geocircle.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39e45843u, 0xa7f9u, 0x4e63u, 0x92a7ba0c28d124b1uL)
    }
}

private fun newGeocircle0(position: windows.devices.geolocation.BasicGeoposition, radius: Double): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(3)
    position.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeocircleFactory_6(factory("Windows.Devices.Geolocation.Geocircle", guidOf(0xafd6531fu, 0x72b1u, 0x4f7du, 0x87cc4ed4c9849c05uL)), byValue(s0, 24L), radius, out.ptr))
    out.value!!
}

private fun newGeocircle1(position: windows.devices.geolocation.BasicGeoposition, radius: Double, altitudeReferenceSystem: Int): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(3)
    position.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeocircleFactory_7(factory("Windows.Devices.Geolocation.Geocircle", guidOf(0xafd6531fu, 0x72b1u, 0x4f7du, 0x87cc4ed4c9849c05uL)), byValue(s0, 24L), radius, altitudeReferenceSystem, out.ptr))
    out.value!!
}

private fun newGeocircle2(position: windows.devices.geolocation.BasicGeoposition, radius: Double, altitudeReferenceSystem: Int, spatialReferenceId: UInt): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(3)
    position.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeocircleFactory_8(factory("Windows.Devices.Geolocation.Geocircle", guidOf(0xafd6531fu, 0x72b1u, 0x4f7du, 0x87cc4ed4c9849c05uL)), byValue(s0, 24L), radius, altitudeReferenceSystem, spatialReferenceId, out.ptr))
    out.value!!
}

private fun abiIGeocoordinate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

private fun abiIReference_1_6_5885(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_5885(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIGeocoordinate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinate_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinate_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinateWithPositionData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinateWithPositionData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinateWithPoint_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_5885(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIGeocoordinateWithPositionSourceTimestamp_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinateWithRemoteSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Geocoordinate(ptr: COpaquePointer) : Inspectable(ptr) {
    val latitude: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGeocoordinate_6(ptr, out.ptr))
        out.value
    }
    val longitude: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGeocoordinate_7(ptr, out.ptr))
        out.value
    }
    val altitude: windows.devices.geolocation.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinate_8(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_Double(it) }
    }
    val accuracy: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGeocoordinate_9(ptr, out.ptr))
        out.value
    }
    val altitudeAccuracy: windows.devices.geolocation.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinate_10(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_Double(it) }
    }
    val heading: windows.devices.geolocation.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinate_11(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_Double(it) }
    }
    val speed: windows.devices.geolocation.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinate_12(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_Double(it) }
    }
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGeocoordinate_13(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val positionSource: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeocoordinateWithPositionData_6(query(this@Geocoordinate.ptr, guidOf(0x95e634beu, 0xdbd6u, 0x40acu, 0xb8f2a65c0340d9a6uL)), out.ptr))
        out.value
    }
    val satelliteData: windows.devices.geolocation.GeocoordinateSatelliteData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinateWithPositionData_7(query(this@Geocoordinate.ptr, guidOf(0x95e634beu, 0xdbd6u, 0x40acu, 0xb8f2a65c0340d9a6uL)), out.ptr))
        out.value?.let { windows.devices.geolocation.GeocoordinateSatelliteData(it) }
    }
    val point: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinateWithPoint_6(query(this@Geocoordinate.ptr, guidOf(0xfeea0525u, 0xd22cu, 0x4d46u, 0xb5270b96066fc7dbuL)), out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val positionSourceTimestamp: windows.devices.geolocation.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinateWithPositionSourceTimestamp_6(query(this@Geocoordinate.ptr, guidOf(0x8543fc02u, 0xc9f1u, 0x4610u, 0xafe08bc3a6a87036uL)), out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_DateTime(it) }
    }
    val isRemoteSource: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGeocoordinateWithRemoteSource_6(query(this@Geocoordinate.ptr, guidOf(0x397cebd7u, 0xee38u, 0x5f3bu, 0x8900c4a7bc9cf953uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee21a3aau, 0x976au, 0x4c70u, 0x803d083ea55bcbc4uL)
    }
}

private fun abiIGeocoordinateSatelliteData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinateSatelliteData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinateSatelliteData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinateSatelliteData2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeocoordinateSatelliteData2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GeocoordinateSatelliteData(ptr: COpaquePointer) : Inspectable(ptr) {
    val positionDilutionOfPrecision: windows.devices.geolocation.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinateSatelliteData_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_Double(it) }
    }
    val horizontalDilutionOfPrecision: windows.devices.geolocation.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinateSatelliteData_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_Double(it) }
    }
    val verticalDilutionOfPrecision: windows.devices.geolocation.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinateSatelliteData_8(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_Double(it) }
    }
    val geometricDilutionOfPrecision: windows.devices.geolocation.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinateSatelliteData2_6(query(this@GeocoordinateSatelliteData.ptr, guidOf(0x761c8cfdu, 0xa19du, 0x5a51u, 0x80f571676115483euL)), out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_Double(it) }
    }
    val timeDilutionOfPrecision: windows.devices.geolocation.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeocoordinateSatelliteData2_7(query(this@GeocoordinateSatelliteData.ptr, guidOf(0x761c8cfdu, 0xa19du, 0x5a51u, 0x80f571676115483euL)), out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_Double(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc32a74d9u, 0x2608u, 0x474cu, 0x912c06dd490f4af7uL)
    }
}

object GeolocationAccessStatus {
    const val Unspecified: Int = 0
    const val Allowed: Int = 1
    const val Denied: Int = 2
}

private fun abiIGeolocator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeolocator_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGeolocator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeolocator_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGeolocator_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeolocator_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGeolocator_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Geoposition: CValue<GUID> get() = guidOf(0xee73ecf0u, 0x99du, 0x57e5u, 0x84075b32e5af1cc4uL)

private fun abiIGeolocator_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeolocator_14(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_5885(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIGeolocatorWithScalarAccuracy_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeolocatorWithScalarAccuracy_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeolocator2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGeolocatorStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_BasicGeoposition: CValue<GUID> get() = guidOf(0xe4d5dda6u, 0xf57cu, 0x57ccu, 0xb67f2939a901dabeuL)

class IReference_BasicGeoposition(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.devices.geolocation.BasicGeoposition get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIReference_1_6_5885(ptr, out))
        windows.devices.geolocation.BasicGeoposition.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4d5dda6u, 0xf57cu, 0x57ccu, 0xb67f2939a901dabeuL)
    }
}

private fun abiIGeolocatorStatics2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeolocatorStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_GeolocationAccessStatus: CValue<GUID> get() = guidOf(0xde2b24d0u, 0xb726u, 0x57b1u, 0xa7c5e5a13932b7deuL)

private fun abiIGeolocatorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_Geoposition: CValue<GUID> get() = guidOf(0x9454b533u, 0xefb4u, 0x5385u, 0x8d3a437fabc32d91uL)

private fun abiIGeolocatorStatics_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIVectorView_1_6_5919(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_5920(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_Geoposition(ptr: COpaquePointer) : ComVector<windows.devices.geolocation.Geoposition?>(ptr) {
    override operator fun get(index: UInt): windows.devices.geolocation.Geoposition? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5919(ptr, index, out.ptr))
        out.value?.let { windows.devices.geolocation.Geoposition(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5920(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd572ccf3u, 0xc60u, 0x553fu, 0xa624c71648af8e7auL)
    }
}

private fun abiIGeolocatorStatics_8(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class Geolocator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Geolocation.Geolocator"))
    var desiredAccuracy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeolocator_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGeolocator_7(ptr, value))
        }
    var movementThreshold: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGeolocator_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGeolocator_9(ptr, value))
        }
    var reportInterval: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGeolocator_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGeolocator_11(ptr, value))
        }
    val locationStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeolocator_12(ptr, out.ptr))
        out.value
    }
    suspend fun getGeopositionAsync(): windows.devices.geolocation.Geoposition? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeolocator_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7668a704u, 0x244eu, 0x5e12u, 0x8dcb92a3299eba26uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.geolocation.Geoposition(it) }
            }
        }
    }
    suspend fun getGeopositionAsync(maximumAge: windows.foundation.TimeSpan, timeout: windows.foundation.TimeSpan): windows.devices.geolocation.Geoposition? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            maximumAge.write(s0)
            val s1 = allocArray<LongVar>(1)
            timeout.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeolocator_14(ptr, byValue(s0, 8L), byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x7668a704u, 0x244eu, 0x5e12u, 0x8dcb92a3299eba26uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.geolocation.Geoposition(it) }
            }
        }
    }
    fun onPositionChanged(handler: (windows.devices.geolocation.Geolocator?, windows.devices.geolocation.PositionChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xdf3c6164u, 0x4e7bu, 0x5e8eu, 0x9a7e13da059dec1euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.geolocation.Geolocator(it) }
            val p1 = lent(a1) { windows.devices.geolocation.PositionChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStatusChanged(handler: (windows.devices.geolocation.Geolocator?, windows.devices.geolocation.StatusChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x97fcf582u, 0xde6bu, 0x5cd3u, 0x9690e2ecbb66da4duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.geolocation.Geolocator(it) }
            val p1 = lent(a1) { windows.devices.geolocation.StatusChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var desiredAccuracyInMeters: windows.devices.geolocation.IReference_UInt32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeolocatorWithScalarAccuracy_6(query(this@Geolocator.ptr, guidOf(0x96f5d3c1u, 0xb80fu, 0x460au, 0x994da96c47a51aa4uL)), out.ptr))
        out.value?.let { windows.devices.geolocation.IReference_UInt32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIGeolocatorWithScalarAccuracy_7(query(this@Geolocator.ptr, guidOf(0x96f5d3c1u, 0xb80fu, 0x460au, 0x994da96c47a51aa4uL)), q0))
        }
    fun allowFallbackToConsentlessPositions(): Unit = memScoped {
        checkHresult(abiIGeolocator2_6(query(this@Geolocator.ptr, guidOf(0xd1b42e6du, 0x8891u, 0x43b4u, 0xad3627c6fe9a97b1uL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9c3bf62u, 0x4524u, 0x4989u, 0x8aa9de019d2e551fuL)
        val isDefaultGeopositionRecommended: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGeolocatorStatics2_6(factory("Windows.Devices.Geolocation.Geolocator", guidOf(0x993011a2u, 0xfa1cu, 0x4631u, 0xa71d0dbeb1250d9cuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        var defaultGeoposition: windows.devices.geolocation.IReference_BasicGeoposition?
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGeolocatorStatics2_8(factory("Windows.Devices.Geolocation.Geolocator", guidOf(0x993011a2u, 0xfa1cu, 0x4631u, 0xa71d0dbeb1250d9cuL)), out.ptr))
            out.value?.let { windows.devices.geolocation.IReference_BasicGeoposition(it) }
        }
            set(value) = memScoped {
                val q0 = value?.let { query(it.ptr, guidOf(0xe4d5dda6u, 0xf57cu, 0x57ccu, 0xb67f2939a901dabeuL)) }
                checkHresult(abiIGeolocatorStatics2_7(factory("Windows.Devices.Geolocation.Geolocator", guidOf(0x993011a2u, 0xfa1cu, 0x4631u, 0xa71d0dbeb1250d9cuL)), q0))
            }
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGeolocatorStatics_6(factory("Windows.Devices.Geolocation.Geolocator", guidOf(0x9a8e7571u, 0x2df5u, 0x4591u, 0x9f87eb5fd894e9b7uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xf3524c93u, 0xe5c7u, 0x5b88u, 0xbedbd3e637cff271uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun getGeopositionHistoryAsync(startTime: windows.foundation.DateTime): windows.devices.geolocation.IVectorView_Geoposition? {
            val operation = memScoped {
                val s0 = allocArray<LongVar>(1)
                startTime.write(s0)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGeolocatorStatics_7(factory("Windows.Devices.Geolocation.Geolocator", guidOf(0x9a8e7571u, 0x2df5u, 0x4591u, 0x9f87eb5fd894e9b7uL)), byValue(s0, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6c67a1d1u, 0x9441u, 0x5aeeu, 0xb625e3c1b5676a6duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.geolocation.IVectorView_Geoposition(it) }
                }
            }
        }
    
        suspend fun getGeopositionHistoryAsync(startTime: windows.foundation.DateTime, duration: windows.foundation.TimeSpan): windows.devices.geolocation.IVectorView_Geoposition? {
            val operation = memScoped {
                val s0 = allocArray<LongVar>(1)
                startTime.write(s0)
                val s1 = allocArray<LongVar>(1)
                duration.write(s1)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGeolocatorStatics_8(factory("Windows.Devices.Geolocation.Geolocator", guidOf(0x9a8e7571u, 0x2df5u, 0x4591u, 0x9f87eb5fd894e9b7uL)), byValue(s0, 8L), byValue(s1, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6c67a1d1u, 0x9441u, 0x5aeeu, 0xb625e3c1b5676a6duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.geolocation.IVectorView_Geoposition(it) }
                }
            }
        }
    
    }
}

val IID_IVectorView_BasicGeoposition: CValue<GUID> get() = guidOf(0x177f5719u, 0xe234u, 0x59dbu, 0x99baf7fdddf31430uL)

class IVectorView_BasicGeoposition(ptr: COpaquePointer) : ComVector<windows.devices.geolocation.BasicGeoposition>(ptr) {
    override operator fun get(index: UInt): windows.devices.geolocation.BasicGeoposition = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIVectorView_1_6_5919(ptr, index, out))
        windows.devices.geolocation.BasicGeoposition.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5920(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x177f5719u, 0xe234u, 0x59dbu, 0x99baf7fdddf31430uL)
    }
}

private fun abiIGeopath_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeopathFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGeopathFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIGeopathFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

class Geopath(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(positions: Inspectable?) : this(newGeopath0(positions))
    constructor(positions: Inspectable?, altitudeReferenceSystem: Int) : this(newGeopath1(positions, altitudeReferenceSystem))
    constructor(positions: Inspectable?, altitudeReferenceSystem: Int, spatialReferenceId: UInt) : this(newGeopath2(positions, altitudeReferenceSystem, spatialReferenceId))
    val positions: windows.devices.geolocation.IVectorView_BasicGeoposition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeopath_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IVectorView_BasicGeoposition(it) }
    }
    val geoshapeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeoshape_6(query(this@Geopath.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }
    val spatialReferenceId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGeoshape_7(query(this@Geopath.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }
    val altitudeReferenceSystem: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeoshape_8(query(this@Geopath.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe53fd7b9u, 0x2da4u, 0x4714u, 0xa652de8593289898uL)
    }
}

private fun newGeopath0(positions: Inspectable?): COpaquePointer = memScoped {
    val q0 = positions?.let { query(it.ptr, guidOf(0x922399a8u, 0x93u, 0x5009u, 0xa8d2f87b0eae75f5uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeopathFactory_6(factory("Windows.Devices.Geolocation.Geopath", guidOf(0x27bea9c8u, 0xc7e7u, 0x4359u, 0x9b9bfca3e05ef593uL)), q0, out.ptr))
    out.value!!
}

private fun newGeopath1(positions: Inspectable?, altitudeReferenceSystem: Int): COpaquePointer = memScoped {
    val q0 = positions?.let { query(it.ptr, guidOf(0x922399a8u, 0x93u, 0x5009u, 0xa8d2f87b0eae75f5uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeopathFactory_7(factory("Windows.Devices.Geolocation.Geopath", guidOf(0x27bea9c8u, 0xc7e7u, 0x4359u, 0x9b9bfca3e05ef593uL)), q0, altitudeReferenceSystem, out.ptr))
    out.value!!
}

private fun newGeopath2(positions: Inspectable?, altitudeReferenceSystem: Int, spatialReferenceId: UInt): COpaquePointer = memScoped {
    val q0 = positions?.let { query(it.ptr, guidOf(0x922399a8u, 0x93u, 0x5009u, 0xa8d2f87b0eae75f5uL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeopathFactory_8(factory("Windows.Devices.Geolocation.Geopath", guidOf(0x27bea9c8u, 0xc7e7u, 0x4359u, 0x9b9bfca3e05ef593uL)), q0, altitudeReferenceSystem, spatialReferenceId, out.ptr))
    out.value!!
}

private fun abiIGeopoint_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeopointFactory_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGeopointFactory_7(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIGeopointFactory_8(self: COpaquePointer?, a0: Long, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2.toInt(), address(a3))

class Geopoint(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(position: windows.devices.geolocation.BasicGeoposition) : this(newGeopoint0(position))
    constructor(position: windows.devices.geolocation.BasicGeoposition, altitudeReferenceSystem: Int) : this(newGeopoint1(position, altitudeReferenceSystem))
    constructor(position: windows.devices.geolocation.BasicGeoposition, altitudeReferenceSystem: Int, spatialReferenceId: UInt) : this(newGeopoint2(position, altitudeReferenceSystem, spatialReferenceId))
    val position: windows.devices.geolocation.BasicGeoposition get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIGeopoint_6(ptr, out))
        windows.devices.geolocation.BasicGeoposition.read(out)
    }
    val geoshapeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeoshape_6(query(this@Geopoint.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }
    val spatialReferenceId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGeoshape_7(query(this@Geopoint.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }
    val altitudeReferenceSystem: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeoshape_8(query(this@Geopoint.ptr, guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bfa00ebu, 0xe56eu, 0x49bbu, 0x9cafcbaa78a8bcefuL)
    }
}

private fun newGeopoint0(position: windows.devices.geolocation.BasicGeoposition): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(3)
    position.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeopointFactory_6(factory("Windows.Devices.Geolocation.Geopoint", guidOf(0xdb6b8d33u, 0x76bdu, 0x4e30u, 0x8af7a844dc37b7a0uL)), byValue(s0, 24L), out.ptr))
    out.value!!
}

private fun newGeopoint1(position: windows.devices.geolocation.BasicGeoposition, altitudeReferenceSystem: Int): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(3)
    position.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeopointFactory_7(factory("Windows.Devices.Geolocation.Geopoint", guidOf(0xdb6b8d33u, 0x76bdu, 0x4e30u, 0x8af7a844dc37b7a0uL)), byValue(s0, 24L), altitudeReferenceSystem, out.ptr))
    out.value!!
}

private fun newGeopoint2(position: windows.devices.geolocation.BasicGeoposition, altitudeReferenceSystem: Int, spatialReferenceId: UInt): COpaquePointer = memScoped {
    val s0 = allocArray<LongVar>(3)
    position.write(s0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIGeopointFactory_8(factory("Windows.Devices.Geolocation.Geopoint", guidOf(0xdb6b8d33u, 0x76bdu, 0x4e30u, 0x8af7a844dc37b7a0uL)), byValue(s0, 24L), altitudeReferenceSystem, spatialReferenceId, out.ptr))
    out.value!!
}

private fun abiIGeoposition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeoposition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeoposition2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Geoposition(ptr: COpaquePointer) : Inspectable(ptr) {
    val coordinate: windows.devices.geolocation.Geocoordinate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeoposition_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geocoordinate(it) }
    }
    val civicAddress: windows.devices.geolocation.CivicAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeoposition_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.CivicAddress(it) }
    }
    val venueData: windows.devices.geolocation.VenueData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeoposition2_6(query(this@Geoposition.ptr, guidOf(0x7f62f697u, 0x8671u, 0x4b0du, 0x86f8474a8496187cuL)), out.ptr))
        out.value?.let { windows.devices.geolocation.VenueData(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc18d0454u, 0x7d41u, 0x4ff7u, 0xa9579dffb4ef7f5buL)
    }
}

object GeoshapeType {
    const val Geopoint: Int = 0
    const val Geocircle: Int = 1
    const val Geopath: Int = 2
    const val GeoboundingBox: Int = 3
}

private fun abiIGeovisit_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeovisit_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeovisit_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Geovisit(ptr: COpaquePointer) : Inspectable(ptr) {
    val position: windows.devices.geolocation.Geoposition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeovisit_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geoposition(it) }
    }
    val stateChange: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeovisit_7(ptr, out.ptr))
        out.value
    }
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGeovisit_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1877a76u, 0x9ef6u, 0x41abu, 0xa0dd793ece76e2deuL)
    }
}

private fun abiIGeovisitMonitor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGeovisitMonitor_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGeovisitMonitor_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_Geovisit: CValue<GUID> get() = guidOf(0x8d1c950au, 0xefb9u, 0x5440u, 0xa6a7820a839be07buL)

private fun abiIGeovisitMonitorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GeovisitMonitor(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Geolocation.GeovisitMonitor"))
    val monitoringScope: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeovisitMonitor_6(ptr, out.ptr))
        out.value
    }
    fun start(value0: Int): Unit = memScoped {
        checkHresult(abiIGeovisitMonitor_7(ptr, value0))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIGeovisitMonitor_8(ptr))
        Unit
    }
    fun onVisitStateChanged(handler: (windows.devices.geolocation.GeovisitMonitor?, windows.devices.geolocation.GeovisitStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x76abc5eau, 0xee4fu, 0x5391u, 0x9b50deca5d4311c9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.geolocation.GeovisitMonitor(it) }
            val p1 = lent(a1) { windows.devices.geolocation.GeovisitStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80118aafu, 0x5944u, 0x4591u, 0x83c1396647f54f2cuL)
        suspend fun getLastReportAsync(): windows.devices.geolocation.Geovisit? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGeovisitMonitorStatics_6(factory("Windows.Devices.Geolocation.GeovisitMonitor", guidOf(0xbcf976a7u, 0xbbf2u, 0x4cddu, 0x95cf554c82edfb87uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb9bce8cbu, 0x2e04u, 0x5269u, 0x9b031614d0c00b01uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.geolocation.Geovisit(it) }
                }
            }
        }
    
    }
}

private fun abiIGeovisitStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GeovisitStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val visit: windows.devices.geolocation.Geovisit? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeovisitStateChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geovisit(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xceb4d1ffu, 0x8b53u, 0x4968u, 0xbeed4cecd029ce15uL)
    }
}

val IID_IVectorView_Geovisit: CValue<GUID> get() = guidOf(0x90ad35e9u, 0xf1deu, 0x5ba7u, 0xabbf04a21976d362uL)

class IVectorView_Geovisit(ptr: COpaquePointer) : ComVector<windows.devices.geolocation.Geovisit?>(ptr) {
    override operator fun get(index: UInt): windows.devices.geolocation.Geovisit? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5919(ptr, index, out.ptr))
        out.value?.let { windows.devices.geolocation.Geovisit(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5920(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90ad35e9u, 0xf1deu, 0x5ba7u, 0xabbf04a21976d362uL)
    }
}

private fun abiIGeovisitTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GeovisitTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    fun readReports(): windows.devices.geolocation.IVectorView_Geovisit? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGeovisitTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IVectorView_Geovisit(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea770d9eu, 0xd1c9u, 0x454bu, 0x99b7b2f8cdd2482fuL)
    }
}

class IGeoshape(ptr: COpaquePointer) : Inspectable(ptr) {
    val geoshapeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeoshape_6(ptr, out.ptr))
        out.value
    }
    val spatialReferenceId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGeoshape_7(ptr, out.ptr))
        out.value
    }
    val altitudeReferenceSystem: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGeoshape_8(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc99ca2afu, 0xc729u, 0x43c1u, 0x8fabd6dec914df7euL)
    }
}

object PositionAccuracy {
    const val Default: Int = 0
    const val High: Int = 1
}

private fun abiIPositionChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PositionChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val position: windows.devices.geolocation.Geoposition? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPositionChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geoposition(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37859ce5u, 0x9d1eu, 0x46c5u, 0xbf3b6ad8cac1a093uL)
    }
}

object PositionSource {
    const val Cellular: Int = 0
    const val Satellite: Int = 1
    const val WiFi: Int = 2
    const val IPAddress: Int = 3
    const val Unknown: Int = 4
    const val Default: Int = 5
    const val Obfuscated: Int = 6
}

object PositionStatus {
    const val Ready: Int = 0
    const val Initializing: Int = 1
    const val NoData: Int = 2
    const val Disabled: Int = 3
    const val NotInitialized: Int = 4
    const val NotAvailable: Int = 5
}

private fun abiIStatusChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StatusChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStatusChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3453d2dau, 0x8c93u, 0x4111u, 0xa2059aecfc9be5c0uL)
    }
}

private fun abiIVenueData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVenueData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VenueData(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVenueData_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val level: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVenueData_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66f39187u, 0x60e3u, 0x4b2fu, 0xb5274f53f1c3c677uL)
    }
}

object VisitMonitoringScope {
    const val Venue: Int = 0
    const val City: Int = 1
}

object VisitStateChange {
    const val TrackingLost: Int = 0
    const val Arrived: Int = 1
    const val Departed: Int = 2
    const val OtherMovement: Int = 3
}

