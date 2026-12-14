@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.services.maps

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIEnhancedWaypoint_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedWaypoint_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnhancedWaypointFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class EnhancedWaypoint(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(point: windows.devices.geolocation.Geopoint?, kind: Int) : this(newEnhancedWaypoint0(point, kind))
    val point: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIEnhancedWaypoint_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIEnhancedWaypoint_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed268c74u, 0x5913u, 0x11e6u, 0x8b7786f30ca893d3uL)
    }
}

private fun newEnhancedWaypoint0(point: windows.devices.geolocation.Geopoint?, kind: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIEnhancedWaypointFactory_6(factory("Windows.Services.Maps.EnhancedWaypoint", guidOf(0xaf868477u, 0xa2aau, 0x46ddu, 0xb64523b31b8aa6c7uL)), point?.ptr, kind, out.ptr))
    out.value!!
}

private fun abiIManeuverWarning_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIManeuverWarning_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ManeuverWarning(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIManeuverWarning_6(ptr, out.ptr))
        out.value
    }
    val severity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIManeuverWarning_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1a36d8au, 0x2630u, 0x4378u, 0x9e4a6e44253dcebauL)
    }
}

object ManeuverWarningKind {
    const val None: Int = 0
    const val Accident: Int = 1
    const val AdministrativeDivisionChange: Int = 2
    const val Alert: Int = 3
    const val BlockedRoad: Int = 4
    const val CheckTimetable: Int = 5
    const val Congestion: Int = 6
    const val Construction: Int = 7
    const val CountryChange: Int = 8
    const val DisabledVehicle: Int = 9
    const val GateAccess: Int = 10
    const val GetOffTransit: Int = 11
    const val GetOnTransit: Int = 12
    const val IllegalUTurn: Int = 13
    const val MassTransit: Int = 14
    const val Miscellaneous: Int = 15
    const val NoIncident: Int = 16
    const val Other: Int = 17
    const val OtherNews: Int = 18
    const val OtherTrafficIncidents: Int = 19
    const val PlannedEvent: Int = 20
    const val PrivateRoad: Int = 21
    const val RestrictedTurn: Int = 22
    const val RoadClosures: Int = 23
    const val RoadHazard: Int = 24
    const val ScheduledConstruction: Int = 25
    const val SeasonalClosures: Int = 26
    const val Tollbooth: Int = 27
    const val TollRoad: Int = 28
    const val TollZoneEnter: Int = 29
    const val TollZoneExit: Int = 30
    const val TrafficFlow: Int = 31
    const val TransitLineChange: Int = 32
    const val UnpavedRoad: Int = 33
    const val UnscheduledConstruction: Int = 34
    const val Weather: Int = 35
}

object ManeuverWarningSeverity {
    const val None: Int = 0
    const val LowImpact: Int = 1
    const val Minor: Int = 2
    const val Moderate: Int = 3
    const val Serious: Int = 4
}

private fun abiIMapAddress_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapAddress2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapAddress(ptr: COpaquePointer) : Inspectable(ptr) {
    val buildingName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val buildingFloor: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val buildingRoom: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val buildingWing: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val streetNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val street: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val neighborhood: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val district: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val town: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    val region: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    val regionCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    val country: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    val countryCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val postCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_19(ptr, out.ptr))
        takeHstring(out.value)
    }
    val continent: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress_20(ptr, out.ptr))
        takeHstring(out.value)
    }
    val formattedAddress: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapAddress2_6(query(this@MapAddress.ptr, guidOf(0x75cd6df1u, 0xe5adu, 0x45a9u, 0xbf406cf256c1dd13uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcfa7a973u, 0xa3b4u, 0x4494u, 0xb3ffcba94db69699uL)
    }
}

private fun abiIMapLocation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapLocation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapLocation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapLocation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapLocation(ptr: COpaquePointer) : Inspectable(ptr) {
    val point: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapLocation_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapLocation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapLocation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val address: windows.services.maps.MapAddress? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapLocation_9(ptr, out.ptr))
        out.value?.let { windows.services.maps.MapAddress(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c073f57u, 0xda4u, 0x42e8u, 0x9ee2a96fcf2371dcuL)
    }
}

object MapLocationDesiredAccuracy {
    const val High: Int = 0
    const val Low: Int = 1
}

val IID_IAsyncOperation_MapLocationFinderResult: CValue<GUID> get() = guidOf(0xe5e5ee33u, 0xabd8u, 0x5695u, 0x9fe5ac95850d7198uL)

private fun abiIMapLocationFinderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapLocationFinderStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMapLocationFinderStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMapLocationFinderStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class MapLocationFinder(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun findLocationsAtAsync(queryPoint: windows.devices.geolocation.Geopoint?): windows.services.maps.MapLocationFinderResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapLocationFinderStatics_6(factory("Windows.Services.Maps.MapLocationFinder", guidOf(0x318adb5du, 0x1c5du, 0x4f35u, 0xa2dfaaca94959517uL)), queryPoint?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x26ceeb11u, 0x1221u, 0x5c2bu, 0xbbf9cfea3663c2eduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapLocationFinderResult(it) }
                }
            }
        }
    
        suspend fun findLocationsAsync(searchText: String, referencePoint: windows.devices.geolocation.Geopoint?): windows.services.maps.MapLocationFinderResult? {
            val operation = memScoped {
                val h0 = hstringOf(searchText)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapLocationFinderStatics_7(factory("Windows.Services.Maps.MapLocationFinder", guidOf(0x318adb5du, 0x1c5du, 0x4f35u, 0xa2dfaaca94959517uL)), h0, referencePoint?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x26ceeb11u, 0x1221u, 0x5c2bu, 0xbbf9cfea3663c2eduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapLocationFinderResult(it) }
                }
            }
        }
    
        suspend fun findLocationsAsync(searchText: String, referencePoint: windows.devices.geolocation.Geopoint?, maxCount: UInt): windows.services.maps.MapLocationFinderResult? {
            val operation = memScoped {
                val h0 = hstringOf(searchText)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapLocationFinderStatics_8(factory("Windows.Services.Maps.MapLocationFinder", guidOf(0x318adb5du, 0x1c5du, 0x4f35u, 0xa2dfaaca94959517uL)), h0, referencePoint?.ptr, maxCount, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x26ceeb11u, 0x1221u, 0x5c2bu, 0xbbf9cfea3663c2eduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapLocationFinderResult(it) }
                }
            }
        }
    
        suspend fun findLocationsAtAsync(queryPoint: windows.devices.geolocation.Geopoint?, accuracy: Int): windows.services.maps.MapLocationFinderResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapLocationFinderStatics2_6(factory("Windows.Services.Maps.MapLocationFinder", guidOf(0x959a8b96u, 0x6485u, 0x4dfdu, 0x851a33ac317e3af6uL)), queryPoint?.ptr, accuracy, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x26ceeb11u, 0x1221u, 0x5c2bu, 0xbbf9cfea3663c2eduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapLocationFinderResult(it) }
                }
            }
        }
    
    }
}

val IID_IVectorView_MapLocation: CValue<GUID> get() = guidOf(0x58d33d10u, 0xe2efu, 0x59f1u, 0xb85ea8819ff0d926uL)

private fun abiIVectorView_1_6_18087(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_18088(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_MapLocation(ptr: COpaquePointer) : ComVector<windows.services.maps.MapLocation?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.MapLocation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18087(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.MapLocation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18088(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58d33d10u, 0xe2efu, 0x59f1u, 0xb85ea8819ff0d926uL)
    }
}

private fun abiIMapLocationFinderResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapLocationFinderResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapLocationFinderResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val locations: windows.services.maps.IVectorView_MapLocation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapLocationFinderResult_6(ptr, out.ptr))
        out.value?.let { windows.services.maps.IVectorView_MapLocation(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapLocationFinderResult_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43f1f179u, 0xe8ccu, 0x45f6u, 0xbed254ccbf965d9auL)
    }
}

object MapLocationFinderStatus {
    const val Success: Int = 0
    const val UnknownError: Int = 1
    const val InvalidCredentials: Int = 2
    const val BadLocation: Int = 3
    const val IndexFailure: Int = 4
    const val NetworkFailure: Int = 5
    const val NotSupported: Int = 6
}

private fun abiIMapManagerStatics_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMapManagerStatics_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class MapManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun showDownloadedMapsUI(): Unit = memScoped {
            checkHresult(abiIMapManagerStatics_6(factory("Windows.Services.Maps.MapManager", guidOf(0x37e3e515u, 0x82b4u, 0x4d54u, 0x8fd9af2624b3011cuL))))
            Unit
        }
    
        fun showMapsUpdateUI(): Unit = memScoped {
            checkHresult(abiIMapManagerStatics_7(factory("Windows.Services.Maps.MapManager", guidOf(0x37e3e515u, 0x82b4u, 0x4d54u, 0x8fd9af2624b3011cuL))))
            Unit
        }
    
    }
}

object MapManeuverNotices {
    const val None: Int = 0
    const val Toll: Int = 1
    const val Unpaved: Int = 2
}

private fun abiIMapRoute_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRoute_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRoute_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRoute_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MapRouteLeg: CValue<GUID> get() = guidOf(0xf9976360u, 0xb3b0u, 0x5a88u, 0xb1b6f4339bb85bf0uL)

class IVectorView_MapRouteLeg(ptr: COpaquePointer) : ComVector<windows.services.maps.MapRouteLeg?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.MapRouteLeg? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18087(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.MapRouteLeg(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18088(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9976360u, 0xb3b0u, 0x5a88u, 0xb1b6f4339bb85bf0uL)
    }
}

private fun abiIMapRoute_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRoute_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRoute2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRoute2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRoute3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRoute3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRoute4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapRoute(ptr: COpaquePointer) : Inspectable(ptr) {
    val boundingBox: windows.devices.geolocation.GeoboundingBox? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRoute_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.GeoboundingBox(it) }
    }
    val lengthInMeters: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapRoute_7(ptr, out.ptr))
        out.value
    }
    val estimatedDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapRoute_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val path: windows.devices.geolocation.Geopath? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRoute_9(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopath(it) }
    }
    val legs: windows.services.maps.IVectorView_MapRouteLeg? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRoute_10(ptr, out.ptr))
        out.value?.let { windows.services.maps.IVectorView_MapRouteLeg(it) }
    }
    val isTrafficBased: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapRoute_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val violatedRestrictions: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapRoute2_6(query(this@MapRoute.ptr, guidOf(0xd1c5d40cu, 0x2213u, 0x4ab0u, 0xa26046b38169beacuL)), out.ptr))
        out.value
    }
    val hasBlockedRoads: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapRoute2_7(query(this@MapRoute.ptr, guidOf(0xd1c5d40cu, 0x2213u, 0x4ab0u, 0xa26046b38169beacuL)), out.ptr))
        out.value.toInt() != 0
    }
    val durationWithoutTraffic: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapRoute3_6(query(this@MapRoute.ptr, guidOf(0x858d1eaeu, 0xf2adu, 0x429fu, 0xbb37cd21094ffc92uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val trafficCongestion: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapRoute3_7(query(this@MapRoute.ptr, guidOf(0x858d1eaeu, 0xf2adu, 0x429fu, 0xbb37cd21094ffc92uL)), out.ptr))
        out.value
    }
    val isScenic: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMapRoute4_6(query(this@MapRoute.ptr, guidOf(0x366c8ca5u, 0x3053u, 0x4fa1u, 0x80ffd475f3ed1e6euL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb07b732u, 0x584du, 0x4583u, 0x9c60641fea274349uL)
    }
}

private fun abiIMapRouteDrivingOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteDrivingOptions_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IReference_Double: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)

private fun abiIReference_1_6_18106(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Double(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIReference_1_6_18106(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)
    }
}

private fun abiIMapRouteDrivingOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteDrivingOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteDrivingOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteDrivingOptions_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapRouteDrivingOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteDrivingOptions_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_18106(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIMapRouteDrivingOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteDrivingOptions2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapRouteDrivingOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Services.Maps.MapRouteDrivingOptions"))
    var maxAlternateRouteCount: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapRouteDrivingOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapRouteDrivingOptions_7(ptr, value))
        }
    var initialHeading: windows.services.maps.IReference_Double?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteDrivingOptions_8(ptr, out.ptr))
        out.value?.let { windows.services.maps.IReference_Double(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f2d6c29u, 0x5473u, 0x5f3eu, 0x92e796572bb990e2uL)) }
            checkHresult(abiIMapRouteDrivingOptions_9(ptr, q0))
        }
    var routeOptimization: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapRouteDrivingOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapRouteDrivingOptions_11(ptr, value))
        }
    var routeRestrictions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapRouteDrivingOptions_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIMapRouteDrivingOptions_13(ptr, value))
        }
    var departureTime: windows.services.maps.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteDrivingOptions2_6(query(this@MapRouteDrivingOptions.ptr, guidOf(0x35dc8670u, 0xc298u, 0x48d0u, 0xb5ad825460645603uL)), out.ptr))
        out.value?.let { windows.services.maps.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIMapRouteDrivingOptions2_7(query(this@MapRouteDrivingOptions.ptr, guidOf(0x35dc8670u, 0xc298u, 0x48d0u, 0xb5ad825460645603uL)), q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6815364du, 0xc6dcu, 0x4697u, 0xa452b18f8f0b67a1uL)
    }
}

val IID_IAsyncOperation_MapRouteFinderResult: CValue<GUID> get() = guidOf(0xecaa3e7fu, 0xc526u, 0x5097u, 0xb624cf743d78a9bauL)

private fun abiIMapRouteFinderStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMapRouteFinderStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIMapRouteFinderStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: UInt, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3.toInt(), address(a4))

private fun abiIMapRouteFinderStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: UInt, a4: Double, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Int, Double, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3.toInt(), a4, address(a5))

val IID_IIterable_Geopoint: CValue<GUID> get() = guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)

val IID_IIterator_Geopoint: CValue<GUID> get() = guidOf(0x88225b39u, 0x8be9u, 0x5c03u, 0x97148f1642d8a43fuL)

private fun abiIIterator_1_6_18119(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_18120(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_18121(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_Geopoint(ptr: COpaquePointer) : ComIterator<windows.devices.geolocation.Geopoint?>(ptr) {
    override val current: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_18119(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_18120(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_18121(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88225b39u, 0x8be9u, 0x5c03u, 0x97148f1642d8a43fuL)
    }
}

private fun abiIIterable_1_6_18122(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_Geopoint(ptr: COpaquePointer) : ComIterable<windows.devices.geolocation.Geopoint?>(ptr) {
    override fun first(): windows.services.maps.IIterator_Geopoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_18122(ptr, out.ptr))
        out.value?.let { windows.services.maps.IIterator_Geopoint(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)
    }
}

private fun abiIMapRouteFinderStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapRouteFinderStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIMapRouteFinderStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

private fun abiIMapRouteFinderStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: Double, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Int, Double, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3, address(a4))

private fun abiIMapRouteFinderStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMapRouteFinderStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapRouteFinderStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IIterable_EnhancedWaypoint: CValue<GUID> get() = guidOf(0xd0545dbau, 0x9b05u, 0x5e37u, 0xbfc03da2b51d135buL)

val IID_IIterator_EnhancedWaypoint: CValue<GUID> get() = guidOf(0x164a4c21u, 0xd0a0u, 0x5d68u, 0x80e244889dcea6d5uL)

class IIterator_EnhancedWaypoint(ptr: COpaquePointer) : ComIterator<windows.services.maps.EnhancedWaypoint?>(ptr) {
    override val current: windows.services.maps.EnhancedWaypoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_18119(ptr, out.ptr))
        out.value?.let { windows.services.maps.EnhancedWaypoint(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_18120(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_18121(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x164a4c21u, 0xd0a0u, 0x5d68u, 0x80e244889dcea6d5uL)
    }
}

class IIterable_EnhancedWaypoint(ptr: COpaquePointer) : ComIterable<windows.services.maps.EnhancedWaypoint?>(ptr) {
    override fun first(): windows.services.maps.IIterator_EnhancedWaypoint? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_18122(ptr, out.ptr))
        out.value?.let { windows.services.maps.IIterator_EnhancedWaypoint(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0545dbau, 0x9b05u, 0x5e37u, 0xbfc03da2b51d135buL)
    }
}

private fun abiIMapRouteFinderStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapRouteFinderStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class MapRouteFinder(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun getDrivingRouteAsync(startPoint: windows.devices.geolocation.Geopoint?, endPoint: windows.devices.geolocation.Geopoint?): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics_6(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xb8a5c50fu, 0x1c64u, 0x4c3au, 0x81eb1f7c152afbbbuL)), startPoint?.ptr, endPoint?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getDrivingRouteAsync(startPoint: windows.devices.geolocation.Geopoint?, endPoint: windows.devices.geolocation.Geopoint?, optimization: Int): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics_7(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xb8a5c50fu, 0x1c64u, 0x4c3au, 0x81eb1f7c152afbbbuL)), startPoint?.ptr, endPoint?.ptr, optimization, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getDrivingRouteAsync(startPoint: windows.devices.geolocation.Geopoint?, endPoint: windows.devices.geolocation.Geopoint?, optimization: Int, restrictions: UInt): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics_8(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xb8a5c50fu, 0x1c64u, 0x4c3au, 0x81eb1f7c152afbbbuL)), startPoint?.ptr, endPoint?.ptr, optimization, restrictions, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getDrivingRouteAsync(startPoint: windows.devices.geolocation.Geopoint?, endPoint: windows.devices.geolocation.Geopoint?, optimization: Int, restrictions: UInt, headingInDegrees: Double): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics_9(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xb8a5c50fu, 0x1c64u, 0x4c3au, 0x81eb1f7c152afbbbuL)), startPoint?.ptr, endPoint?.ptr, optimization, restrictions, headingInDegrees, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getDrivingRouteFromWaypointsAsync(wayPoints: Inspectable?): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val q0 = wayPoints?.let { query(it.ptr, guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics_10(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xb8a5c50fu, 0x1c64u, 0x4c3au, 0x81eb1f7c152afbbbuL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getDrivingRouteFromWaypointsAsync(wayPoints: Inspectable?, optimization: Int): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val q0 = wayPoints?.let { query(it.ptr, guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics_11(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xb8a5c50fu, 0x1c64u, 0x4c3au, 0x81eb1f7c152afbbbuL)), q0, optimization, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getDrivingRouteFromWaypointsAsync(wayPoints: Inspectable?, optimization: Int, restrictions: UInt): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val q0 = wayPoints?.let { query(it.ptr, guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics_12(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xb8a5c50fu, 0x1c64u, 0x4c3au, 0x81eb1f7c152afbbbuL)), q0, optimization, restrictions, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getDrivingRouteFromWaypointsAsync(wayPoints: Inspectable?, optimization: Int, restrictions: UInt, headingInDegrees: Double): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val q0 = wayPoints?.let { query(it.ptr, guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics_13(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xb8a5c50fu, 0x1c64u, 0x4c3au, 0x81eb1f7c152afbbbuL)), q0, optimization, restrictions, headingInDegrees, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getWalkingRouteAsync(startPoint: windows.devices.geolocation.Geopoint?, endPoint: windows.devices.geolocation.Geopoint?): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics_14(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xb8a5c50fu, 0x1c64u, 0x4c3au, 0x81eb1f7c152afbbbuL)), startPoint?.ptr, endPoint?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getWalkingRouteFromWaypointsAsync(wayPoints: Inspectable?): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val q0 = wayPoints?.let { query(it.ptr, guidOf(0xe7617fc9u, 0x2cc7u, 0x5bd1u, 0xbc5af47260834ed8uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics_15(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xb8a5c50fu, 0x1c64u, 0x4c3au, 0x81eb1f7c152afbbbuL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getDrivingRouteAsync(startPoint: windows.devices.geolocation.Geopoint?, endPoint: windows.devices.geolocation.Geopoint?, options: windows.services.maps.MapRouteDrivingOptions?): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics2_6(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xafcc2c73u, 0x7760u, 0x49afu, 0xb3bdbaf135b703e1uL)), startPoint?.ptr, endPoint?.ptr, options?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getDrivingRouteFromEnhancedWaypointsAsync(waypoints: Inspectable?): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val q0 = waypoints?.let { query(it.ptr, guidOf(0xd0545dbau, 0x9b05u, 0x5e37u, 0xbfc03da2b51d135buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics3_6(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xf6098134u, 0x5913u, 0x11e6u, 0x8b7786f30ca893d3uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
        suspend fun getDrivingRouteFromEnhancedWaypointsAsync(waypoints: Inspectable?, options: windows.services.maps.MapRouteDrivingOptions?): windows.services.maps.MapRouteFinderResult? {
            val operation = memScoped {
                val q0 = waypoints?.let { query(it.ptr, guidOf(0xd0545dbau, 0x9b05u, 0x5e37u, 0xbfc03da2b51d135buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMapRouteFinderStatics3_7(factory("Windows.Services.Maps.MapRouteFinder", guidOf(0xf6098134u, 0x5913u, 0x11e6u, 0x8b7786f30ca893d3uL)), q0, options?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6e7a2b4fu, 0x811cu, 0x54c3u, 0x89386795f4e67009uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.maps.MapRouteFinderResult(it) }
                }
            }
        }
    
    }
}

private fun abiIMapRouteFinderResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteFinderResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MapRoute: CValue<GUID> get() = guidOf(0x265676a9u, 0x4a33u, 0x5d29u, 0x971e8244a021b84euL)

class IVectorView_MapRoute(ptr: COpaquePointer) : ComVector<windows.services.maps.MapRoute?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.MapRoute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18087(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.MapRoute(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18088(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x265676a9u, 0x4a33u, 0x5d29u, 0x971e8244a021b84euL)
    }
}

private fun abiIMapRouteFinderResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapRouteFinderResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val route: windows.services.maps.MapRoute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteFinderResult_6(ptr, out.ptr))
        out.value?.let { windows.services.maps.MapRoute(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapRouteFinderResult_7(ptr, out.ptr))
        out.value
    }
    val alternateRoutes: windows.services.maps.IVectorView_MapRoute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteFinderResult2_6(query(this@MapRouteFinderResult.ptr, guidOf(0x20709c6du, 0xd90cu, 0x46c8u, 0x91c67d4be4efb215uL)), out.ptr))
        out.value?.let { windows.services.maps.IVectorView_MapRoute(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa868a31au, 0x9422u, 0x46acu, 0x8ca1b1614d4bfbe2uL)
    }
}

object MapRouteFinderStatus {
    const val Success: Int = 0
    const val UnknownError: Int = 1
    const val InvalidCredentials: Int = 2
    const val NoRouteFound: Int = 3
    const val NoRouteFoundWithGivenOptions: Int = 4
    const val StartPointNotFound: Int = 5
    const val EndPointNotFound: Int = 6
    const val NoPedestrianRouteFound: Int = 7
    const val NetworkFailure: Int = 8
    const val NotSupported: Int = 9
}

private fun abiIMapRouteLeg_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteLeg_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteLeg_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteLeg_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_MapRouteManeuver: CValue<GUID> get() = guidOf(0xa3f56695u, 0x468fu, 0x55efu, 0xb184c98b4cc7e484uL)

class IVectorView_MapRouteManeuver(ptr: COpaquePointer) : ComVector<windows.services.maps.MapRouteManeuver?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.MapRouteManeuver? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18087(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.MapRouteManeuver(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18088(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3f56695u, 0x468fu, 0x55efu, 0xb184c98b4cc7e484uL)
    }
}

private fun abiIMapRouteLeg_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteLeg2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteLeg2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapRouteLeg(ptr: COpaquePointer) : Inspectable(ptr) {
    val boundingBox: windows.devices.geolocation.GeoboundingBox? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteLeg_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.GeoboundingBox(it) }
    }
    val path: windows.devices.geolocation.Geopath? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteLeg_7(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopath(it) }
    }
    val lengthInMeters: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapRouteLeg_8(ptr, out.ptr))
        out.value
    }
    val estimatedDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapRouteLeg_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val maneuvers: windows.services.maps.IVectorView_MapRouteManeuver? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteLeg_10(ptr, out.ptr))
        out.value?.let { windows.services.maps.IVectorView_MapRouteManeuver(it) }
    }
    val durationWithoutTraffic: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIMapRouteLeg2_6(query(this@MapRouteLeg.ptr, guidOf(0x2e2062du, 0xc9c6u, 0x45b8u, 0x8e541a10b57a17e8uL)), out))
        windows.foundation.TimeSpan.read(out)
    }
    val trafficCongestion: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapRouteLeg2_7(query(this@MapRouteLeg.ptr, guidOf(0x2e2062du, 0xc9c6u, 0x45b8u, 0x8e541a10b57a17e8uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96f8b2f6u, 0x5bbau, 0x4d17u, 0x9db61a263fec7471uL)
    }
}

private fun abiIMapRouteManeuver_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteManeuver_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteManeuver_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteManeuver_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteManeuver_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteManeuver_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteManeuver2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteManeuver2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapRouteManeuver2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ManeuverWarning: CValue<GUID> get() = guidOf(0x44c11b20u, 0xc16du, 0x56e1u, 0xa0a36eb44f2492eauL)

class IVectorView_ManeuverWarning(ptr: COpaquePointer) : ComVector<windows.services.maps.ManeuverWarning?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.ManeuverWarning? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18087(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.ManeuverWarning(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18088(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44c11b20u, 0xc16du, 0x56e1u, 0xa0a36eb44f2492eauL)
    }
}

private fun abiIMapRouteManeuver3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapRouteManeuver(ptr: COpaquePointer) : Inspectable(ptr) {
    val startingPoint: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteManeuver_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val lengthInMeters: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapRouteManeuver_7(ptr, out.ptr))
        out.value
    }
    val instructionText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteManeuver_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMapRouteManeuver_9(ptr, out.ptr))
        out.value
    }
    val exitNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteManeuver_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val maneuverNotices: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapRouteManeuver_11(ptr, out.ptr))
        out.value
    }
    val startHeading: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapRouteManeuver2_6(query(this@MapRouteManeuver.ptr, guidOf(0x5d7bcd9cu, 0x7c9bu, 0x41dfu, 0x838beae21e4b05a9uL)), out.ptr))
        out.value
    }
    val endHeading: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIMapRouteManeuver2_7(query(this@MapRouteManeuver.ptr, guidOf(0x5d7bcd9cu, 0x7c9bu, 0x41dfu, 0x838beae21e4b05a9uL)), out.ptr))
        out.value
    }
    val streetName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteManeuver2_8(query(this@MapRouteManeuver.ptr, guidOf(0x5d7bcd9cu, 0x7c9bu, 0x41dfu, 0x838beae21e4b05a9uL)), out.ptr))
        takeHstring(out.value)
    }
    val warnings: windows.services.maps.IVectorView_ManeuverWarning? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapRouteManeuver3_6(query(this@MapRouteManeuver.ptr, guidOf(0xa6a138dfu, 0x483u, 0x4166u, 0x85beb99336c11875uL)), out.ptr))
        out.value?.let { windows.services.maps.IVectorView_ManeuverWarning(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed5c17f0u, 0xa6abu, 0x4d65u, 0xa086fa8a7e340df2uL)
    }
}

object MapRouteManeuverKind {
    const val None: Int = 0
    const val Start: Int = 1
    const val Stopover: Int = 2
    const val StopoverResume: Int = 3
    const val End: Int = 4
    const val GoStraight: Int = 5
    const val UTurnLeft: Int = 6
    const val UTurnRight: Int = 7
    const val TurnKeepLeft: Int = 8
    const val TurnKeepRight: Int = 9
    const val TurnLightLeft: Int = 10
    const val TurnLightRight: Int = 11
    const val TurnLeft: Int = 12
    const val TurnRight: Int = 13
    const val TurnHardLeft: Int = 14
    const val TurnHardRight: Int = 15
    const val FreewayEnterLeft: Int = 16
    const val FreewayEnterRight: Int = 17
    const val FreewayLeaveLeft: Int = 18
    const val FreewayLeaveRight: Int = 19
    const val FreewayContinueLeft: Int = 20
    const val FreewayContinueRight: Int = 21
    const val TrafficCircleLeft: Int = 22
    const val TrafficCircleRight: Int = 23
    const val TakeFerry: Int = 24
}

object MapRouteOptimization {
    const val Time: Int = 0
    const val Distance: Int = 1
    const val TimeWithTraffic: Int = 2
    const val Scenic: Int = 3
}

object MapRouteRestrictions {
    const val None: Int = 0
    const val Highways: Int = 1
    const val TollRoads: Int = 2
    const val Ferries: Int = 4
    const val Tunnels: Int = 8
    const val DirtRoads: Int = 16
    const val Motorail: Int = 32
}

private fun abiIMapServiceStatics4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapServiceStatics4_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMapServiceStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapServiceStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapServiceStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapServiceStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MapService(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        var dataUsagePreference: Int
            get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIMapServiceStatics4_7(factory("Windows.Services.Maps.MapService", guidOf(0x88a2862u, 0x6abcu, 0x420eu, 0x945f4cfd89c67356uL)), out.ptr))
            out.value
        }
            set(value) = memScoped {
                checkHresult(abiIMapServiceStatics4_6(factory("Windows.Services.Maps.MapService", guidOf(0x88a2862u, 0x6abcu, 0x420eu, 0x945f4cfd89c67356uL)), value))
            }
    
        val worldViewRegionCode: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapServiceStatics2_6(factory("Windows.Services.Maps.MapService", guidOf(0xf8193eedu, 0x9c85u, 0x40a9u, 0x88960fc3fd2b7c2auL)), out.ptr))
            takeHstring(out.value)
        }
    
        var serviceToken: String
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapServiceStatics_7(factory("Windows.Services.Maps.MapService", guidOf(0x144ad85u, 0xc04cu, 0x4cddu, 0x871aa0726d097cd4uL)), out.ptr))
            takeHstring(out.value)
        }
            set(value) = memScoped {
                val h0 = hstringOf(value)
                checkHresult(abiIMapServiceStatics_6(factory("Windows.Services.Maps.MapService", guidOf(0x144ad85u, 0xc04cu, 0x4cddu, 0x871aa0726d097cd4uL)), h0))
            }
    
        val dataAttributions: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMapServiceStatics3_6(factory("Windows.Services.Maps.MapService", guidOf(0xa11ce20u, 0x63a7u, 0x4854u, 0xb355d6dcda223d1buL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object MapServiceDataUsagePreference {
    const val Default: Int = 0
    const val OfflineMapDataOnly: Int = 1
}

private fun abiIPlaceInfo_6(self: COpaquePointer?, a0: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPlaceInfo_7(self: COpaquePointer?, a0: Long, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIPlaceInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaceInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaceInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaceInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaceInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPlaceInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPlaceInfoStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPlaceInfoStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPlaceInfoStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPlaceInfoStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaceInfoStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPlaceInfoStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class PlaceInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun show(selection: windows.foundation.Rect): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        selection.write(s0)
        checkHresult(abiIPlaceInfo_6(ptr, byValue(s0, 16L)))
        Unit
    }
    fun show(selection: windows.foundation.Rect, preferredPlacement: Int): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        selection.write(s0)
        checkHresult(abiIPlaceInfo_7(ptr, byValue(s0, 16L), preferredPlacement))
        Unit
    }
    val identifier: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlaceInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlaceInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayAddress: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlaceInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val geoshape: windows.devices.geolocation.IGeoshape? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlaceInfo_11(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.IGeoshape(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a0810b6u, 0x31c8u, 0x4f6au, 0x9f18950b4c38951auL)
        fun create(referencePoint: windows.devices.geolocation.Geopoint?): windows.services.maps.PlaceInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaceInfoStatics_6(factory("Windows.Services.Maps.PlaceInfo", guidOf(0x82b9ff71u, 0x6cd0u, 0x48a4u, 0xafd95ed82097936buL)), referencePoint?.ptr, out.ptr))
            out.value?.let { windows.services.maps.PlaceInfo(it) }
        }
    
        fun create(referencePoint: windows.devices.geolocation.Geopoint?, options: windows.services.maps.PlaceInfoCreateOptions?): windows.services.maps.PlaceInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaceInfoStatics_7(factory("Windows.Services.Maps.PlaceInfo", guidOf(0x82b9ff71u, 0x6cd0u, 0x48a4u, 0xafd95ed82097936buL)), referencePoint?.ptr, options?.ptr, out.ptr))
            out.value?.let { windows.services.maps.PlaceInfo(it) }
        }
    
        fun createFromIdentifier(identifier: String): windows.services.maps.PlaceInfo? = memScoped {
            val h0 = hstringOf(identifier)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaceInfoStatics_8(factory("Windows.Services.Maps.PlaceInfo", guidOf(0x82b9ff71u, 0x6cd0u, 0x48a4u, 0xafd95ed82097936buL)), h0, out.ptr))
            out.value?.let { windows.services.maps.PlaceInfo(it) }
        }
    
        fun createFromIdentifier(identifier: String, defaultPoint: windows.devices.geolocation.Geopoint?, options: windows.services.maps.PlaceInfoCreateOptions?): windows.services.maps.PlaceInfo? = memScoped {
            val h0 = hstringOf(identifier)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaceInfoStatics_9(factory("Windows.Services.Maps.PlaceInfo", guidOf(0x82b9ff71u, 0x6cd0u, 0x48a4u, 0xafd95ed82097936buL)), h0, defaultPoint?.ptr, options?.ptr, out.ptr))
            out.value?.let { windows.services.maps.PlaceInfo(it) }
        }
    
        fun createFromMapLocation(location: windows.services.maps.MapLocation?): windows.services.maps.PlaceInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaceInfoStatics_10(factory("Windows.Services.Maps.PlaceInfo", guidOf(0x82b9ff71u, 0x6cd0u, 0x48a4u, 0xafd95ed82097936buL)), location?.ptr, out.ptr))
            out.value?.let { windows.services.maps.PlaceInfo(it) }
        }
    
        val isShowSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPlaceInfoStatics_11(factory("Windows.Services.Maps.PlaceInfo", guidOf(0x82b9ff71u, 0x6cd0u, 0x48a4u, 0xafd95ed82097936buL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun createFromAddress(displayAddress: String): windows.services.maps.PlaceInfo? = memScoped {
            val h0 = hstringOf(displayAddress)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaceInfoStatics2_6(factory("Windows.Services.Maps.PlaceInfo", guidOf(0x730f0249u, 0x4047u, 0x44a3u, 0x8f812550a5216370uL)), h0, out.ptr))
            out.value?.let { windows.services.maps.PlaceInfo(it) }
        }
    
        fun createFromAddress(displayAddress: String, displayName: String): windows.services.maps.PlaceInfo? = memScoped {
            val h0 = hstringOf(displayAddress)
            val h1 = hstringOf(displayName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaceInfoStatics2_7(factory("Windows.Services.Maps.PlaceInfo", guidOf(0x730f0249u, 0x4047u, 0x44a3u, 0x8f812550a5216370uL)), h0, h1, out.ptr))
            out.value?.let { windows.services.maps.PlaceInfo(it) }
        }
    
    }
}

private fun abiIPlaceInfoCreateOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaceInfoCreateOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaceInfoCreateOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaceInfoCreateOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlaceInfoCreateOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Services.Maps.PlaceInfoCreateOptions"))
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlaceInfoCreateOptions_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlaceInfoCreateOptions_6(ptr, h0))
        }
    var displayAddress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlaceInfoCreateOptions_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPlaceInfoCreateOptions_8(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd33c125u, 0x67f1u, 0x4bb3u, 0x9907ecce939b0399uL)
    }
}

object TrafficCongestion {
    const val Unknown: Int = 0
    const val Light: Int = 1
    const val Mild: Int = 2
    const val Medium: Int = 3
    const val Heavy: Int = 4
}

object WaypointKind {
    const val Stop: Int = 0
    const val Via: Int = 1
}

