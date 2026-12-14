@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.services.maps.localsearch

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiILocalCategoriesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalCategoriesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalCategoriesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalCategoriesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalCategoriesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalCategoriesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalCategoriesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalCategoriesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LocalCategories(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val bankAndCreditUnions: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILocalCategoriesStatics_6(factory("Windows.Services.Maps.LocalSearch.LocalCategories", guidOf(0xf49399f5u, 0x8261u, 0x4321u, 0x9974ef92d49a8dcauL)), out.ptr))
            takeHstring(out.value)
        }
    
        val eatDrink: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILocalCategoriesStatics_7(factory("Windows.Services.Maps.LocalSearch.LocalCategories", guidOf(0xf49399f5u, 0x8261u, 0x4321u, 0x9974ef92d49a8dcauL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hospitals: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILocalCategoriesStatics_8(factory("Windows.Services.Maps.LocalSearch.LocalCategories", guidOf(0xf49399f5u, 0x8261u, 0x4321u, 0x9974ef92d49a8dcauL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hotelsAndMotels: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILocalCategoriesStatics_9(factory("Windows.Services.Maps.LocalSearch.LocalCategories", guidOf(0xf49399f5u, 0x8261u, 0x4321u, 0x9974ef92d49a8dcauL)), out.ptr))
            takeHstring(out.value)
        }
    
        val all: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILocalCategoriesStatics_10(factory("Windows.Services.Maps.LocalSearch.LocalCategories", guidOf(0xf49399f5u, 0x8261u, 0x4321u, 0x9974ef92d49a8dcauL)), out.ptr))
            takeHstring(out.value)
        }
    
        val parking: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILocalCategoriesStatics_11(factory("Windows.Services.Maps.LocalSearch.LocalCategories", guidOf(0xf49399f5u, 0x8261u, 0x4321u, 0x9974ef92d49a8dcauL)), out.ptr))
            takeHstring(out.value)
        }
    
        val seeDo: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILocalCategoriesStatics_12(factory("Windows.Services.Maps.LocalSearch.LocalCategories", guidOf(0xf49399f5u, 0x8261u, 0x4321u, 0x9974ef92d49a8dcauL)), out.ptr))
            takeHstring(out.value)
        }
    
        val shop: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILocalCategoriesStatics_13(factory("Windows.Services.Maps.LocalSearch.LocalCategories", guidOf(0xf49399f5u, 0x8261u, 0x4321u, 0x9974ef92d49a8dcauL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiILocalLocation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocation2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_LocalLocationHoursOfOperationItem: CValue<GUID> get() = guidOf(0x65535172u, 0xcd91u, 0x5b4cu, 0xaa60dab146301284uL)

private fun abiIVectorView_1_6_18282(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_18283(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_LocalLocationHoursOfOperationItem(ptr: COpaquePointer) : ComVector<windows.services.maps.localsearch.LocalLocationHoursOfOperationItem?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.localsearch.LocalLocationHoursOfOperationItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18282(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.localsearch.LocalLocationHoursOfOperationItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18283(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65535172u, 0xcd91u, 0x5b4cu, 0xaa60dab146301284uL)
    }
}

private fun abiILocalLocation2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LocalLocation(ptr: COpaquePointer) : Inspectable(ptr) {
    val address: windows.services.maps.MapAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocation_6(ptr, out.ptr))
        out.value?.let { windows.services.maps.MapAddress(it) }
    }
    val identifier: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocation_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val point: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocation_10(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val phoneNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocation_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val dataAttribution: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocation_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val category: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocation2_6(query(this@LocalLocation.ptr, guidOf(0x6e9e307cu, 0xecb5u, 0x4ffcu, 0xbb8cba50ba8c2dc6uL)), out.ptr))
        takeHstring(out.value)
    }
    val ratingInfo: windows.services.maps.localsearch.LocalLocationRatingInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocation2_7(query(this@LocalLocation.ptr, guidOf(0x6e9e307cu, 0xecb5u, 0x4ffcu, 0xbb8cba50ba8c2dc6uL)), out.ptr))
        out.value?.let { windows.services.maps.localsearch.LocalLocationRatingInfo(it) }
    }
    val hoursOfOperation: windows.services.maps.localsearch.IVectorView_LocalLocationHoursOfOperationItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocation2_8(query(this@LocalLocation.ptr, guidOf(0x6e9e307cu, 0xecb5u, 0x4ffcu, 0xbb8cba50ba8c2dc6uL)), out.ptr))
        out.value?.let { windows.services.maps.localsearch.IVectorView_LocalLocationHoursOfOperationItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb0fe9abu, 0x4502u, 0x4f2cu, 0x94a90d60de0e2163uL)
    }
}

val IID_IAsyncOperation_LocalLocationFinderResult: CValue<GUID> get() = guidOf(0x8e69b32u, 0xf420u, 0x5280u, 0xa721075b4fd03d94uL)

private fun abiILocalLocationFinderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4))

class LocalLocationFinder(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun findLocalLocationsAsync(searchTerm: String, searchArea: windows.devices.geolocation.Geocircle?, localCategory: String, maxResults: UInt): windows.services.maps.localsearch.LocalLocationFinderResult? {
            val operation = memScoped {
                val h0 = hstringOf(searchTerm)
                val h2 = hstringOf(localCategory)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILocalLocationFinderStatics_6(factory("Windows.Services.Maps.LocalSearch.LocalLocationFinder", guidOf(0xd2ef7344u, 0xa0deu, 0x48cau, 0x81a807c7dcfd37abuL)), h0, searchArea?.ptr, h2, maxResults, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7b4a1b93u, 0x2943u, 0x5e50u, 0xa010ee9aec1bbfe7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.localsearch.LocalLocationFinderResult(it) }
                }
            }
        }
    
    }
}

val IID_IVectorView_LocalLocation: CValue<GUID> get() = guidOf(0x619192f2u, 0x4f9du, 0x5629u, 0xab01b18512503d73uL)

class IVectorView_LocalLocation(ptr: COpaquePointer) : ComVector<windows.services.maps.localsearch.LocalLocation?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.localsearch.LocalLocation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18282(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.localsearch.LocalLocation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18283(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x619192f2u, 0x4f9du, 0x5629u, 0xab01b18512503d73uL)
    }
}

private fun abiILocalLocationFinderResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocationFinderResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LocalLocationFinderResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val localLocations: windows.services.maps.localsearch.IVectorView_LocalLocation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocationFinderResult_6(ptr, out.ptr))
        out.value?.let { windows.services.maps.localsearch.IVectorView_LocalLocation(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILocalLocationFinderResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd09b6cc6u, 0xf338u, 0x4191u, 0x9fd85440b9a68f52uL)
    }
}

object LocalLocationFinderStatus {
    const val Success: Int = 0
    const val UnknownError: Int = 1
    const val InvalidCredentials: Int = 2
    const val InvalidCategory: Int = 3
    const val InvalidSearchTerm: Int = 4
    const val InvalidSearchArea: Int = 5
    const val NetworkFailure: Int = 6
    const val NotSupported: Int = 7
}

private fun abiILocalLocationHoursOfOperationItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocationHoursOfOperationItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocationHoursOfOperationItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LocalLocationHoursOfOperationItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val day: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILocalLocationHoursOfOperationItem_6(ptr, out.ptr))
        out.value
    }
    val start: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILocalLocationHoursOfOperationItem_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val span: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILocalLocationHoursOfOperationItem_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23548c72u, 0xa1c7u, 0x43f1u, 0xa4f01091c39ec640uL)
    }
}

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

private fun abiIReference_1_6_18291(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_18291(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiILocalLocationRatingInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_18291(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiILocalLocationRatingInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocalLocationRatingInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LocalLocationRatingInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val aggregateRating: windows.services.maps.localsearch.IReference_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocationRatingInfo_6(ptr, out.ptr))
        out.value?.let { windows.services.maps.localsearch.IReference_Double(it) }
    }
    val ratingCount: windows.services.maps.localsearch.IReference_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocationRatingInfo_7(ptr, out.ptr))
        out.value?.let { windows.services.maps.localsearch.IReference_Int32(it) }
    }
    val providerIdentifier: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILocalLocationRatingInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb1dab56u, 0x3354u, 0x4311u, 0x8bc0a2d4d5eb806euL)
    }
}

private fun abiIPlaceInfoHelperStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PlaceInfoHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun createFromLocalLocation(location: windows.services.maps.localsearch.LocalLocation?): windows.services.maps.PlaceInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaceInfoHelperStatics_6(factory("Windows.Services.Maps.LocalSearch.PlaceInfoHelper", guidOf(0xdd1ca9a7u, 0xa9c6u, 0x491bu, 0xbc09e80fcea48ee6uL)), location?.ptr, out.ptr))
            out.value?.let { windows.services.maps.PlaceInfo(it) }
        }
    
    }
}

