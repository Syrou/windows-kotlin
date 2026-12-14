@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.services.maps.guidance

import kotlinx.cinterop.*
import windows.runtime.*

object GuidanceAudioMeasurementSystem {
    const val Meters: Int = 0
    const val MilesAndYards: Int = 1
    const val MilesAndFeet: Int = 2
}

object GuidanceAudioNotificationKind {
    const val Maneuver: Int = 0
    const val Route: Int = 1
    const val Gps: Int = 2
    const val SpeedLimit: Int = 3
    const val Traffic: Int = 4
    const val TrafficCamera: Int = 5
}

private fun abiIGuidanceAudioNotificationRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_18177(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_18178(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18177(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18178(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIGuidanceAudioNotificationRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceAudioNotificationRequestedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GuidanceAudioNotificationRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val audioNotification: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceAudioNotificationRequestedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val audioFilePaths: windows.services.maps.guidance.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceAudioNotificationRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.IVectorView_String(it) }
    }
    val audioText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceAudioNotificationRequestedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca2aa24au, 0xc7c2u, 0x4d4cu, 0x9d7c499576bceddbuL)
    }
}

object GuidanceAudioNotifications {
    const val None: Int = 0
    const val Maneuver: Int = 1
    const val Route: Int = 2
    const val Gps: Int = 4
    const val SpeedLimit: Int = 8
    const val Traffic: Int = 16
    const val TrafficCamera: Int = 32
}

private fun abiIGuidanceLaneInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceLaneInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GuidanceLaneInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val laneMarkers: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGuidanceLaneInfo_6(ptr, out.ptr))
        out.value
    }
    val isOnRoute: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGuidanceLaneInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8404d114u, 0x6581u, 0x43b7u, 0xac15c9079bf90df1uL)
    }
}

object GuidanceLaneMarkers {
    const val None: Int = 0
    const val LightRight: Int = 1
    const val Right: Int = 2
    const val HardRight: Int = 4
    const val Straight: Int = 8
    const val UTurnLeft: Int = 16
    const val HardLeft: Int = 32
    const val Left: Int = 64
    const val LightLeft: Int = 128
    const val UTurnRight: Int = 256
    const val Unknown: Int = -1
}

private fun abiIGuidanceManeuver_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceManeuver_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GuidanceManeuver(ptr: COpaquePointer) : Inspectable(ptr) {
    val startLocation: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceManeuver_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val distanceFromRouteStart: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceManeuver_7(ptr, out.ptr))
        out.value
    }
    val distanceFromPreviousManeuver: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceManeuver_8(ptr, out.ptr))
        out.value
    }
    val departureRoadName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceManeuver_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val nextRoadName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceManeuver_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val departureShortRoadName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceManeuver_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val nextShortRoadName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceManeuver_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceManeuver_13(ptr, out.ptr))
        out.value
    }
    val startAngle: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceManeuver_14(ptr, out.ptr))
        out.value
    }
    val endAngle: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceManeuver_15(ptr, out.ptr))
        out.value
    }
    val roadSignpost: windows.services.maps.guidance.GuidanceRoadSignpost? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceManeuver_16(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.GuidanceRoadSignpost(it) }
    }
    val instructionText: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceManeuver_17(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc09326cu, 0xecc9u, 0x4928u, 0xa2a17232b99b94a1uL)
    }
}

object GuidanceManeuverKind {
    const val None: Int = 0
    const val GoStraight: Int = 1
    const val UTurnRight: Int = 2
    const val UTurnLeft: Int = 3
    const val TurnKeepRight: Int = 4
    const val TurnLightRight: Int = 5
    const val TurnRight: Int = 6
    const val TurnHardRight: Int = 7
    const val KeepMiddle: Int = 8
    const val TurnKeepLeft: Int = 9
    const val TurnLightLeft: Int = 10
    const val TurnLeft: Int = 11
    const val TurnHardLeft: Int = 12
    const val FreewayEnterRight: Int = 13
    const val FreewayEnterLeft: Int = 14
    const val FreewayLeaveRight: Int = 15
    const val FreewayLeaveLeft: Int = 16
    const val FreewayKeepRight: Int = 17
    const val FreewayKeepLeft: Int = 18
    const val TrafficCircleRight1: Int = 19
    const val TrafficCircleRight2: Int = 20
    const val TrafficCircleRight3: Int = 21
    const val TrafficCircleRight4: Int = 22
    const val TrafficCircleRight5: Int = 23
    const val TrafficCircleRight6: Int = 24
    const val TrafficCircleRight7: Int = 25
    const val TrafficCircleRight8: Int = 26
    const val TrafficCircleRight9: Int = 27
    const val TrafficCircleRight10: Int = 28
    const val TrafficCircleRight11: Int = 29
    const val TrafficCircleRight12: Int = 30
    const val TrafficCircleLeft1: Int = 31
    const val TrafficCircleLeft2: Int = 32
    const val TrafficCircleLeft3: Int = 33
    const val TrafficCircleLeft4: Int = 34
    const val TrafficCircleLeft5: Int = 35
    const val TrafficCircleLeft6: Int = 36
    const val TrafficCircleLeft7: Int = 37
    const val TrafficCircleLeft8: Int = 38
    const val TrafficCircleLeft9: Int = 39
    const val TrafficCircleLeft10: Int = 40
    const val TrafficCircleLeft11: Int = 41
    const val TrafficCircleLeft12: Int = 42
    const val Start: Int = 43
    const val End: Int = 44
    const val TakeFerry: Int = 45
    const val PassTransitStation: Int = 46
    const val LeaveTransitStation: Int = 47
}

private fun abiIGuidanceMapMatchedCoordinate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceMapMatchedCoordinate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceMapMatchedCoordinate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceMapMatchedCoordinate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceMapMatchedCoordinate_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GuidanceMapMatchedCoordinate(ptr: COpaquePointer) : Inspectable(ptr) {
    val location: windows.devices.geolocation.Geopoint? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceMapMatchedCoordinate_6(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopoint(it) }
    }
    val currentHeading: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGuidanceMapMatchedCoordinate_7(ptr, out.ptr))
        out.value
    }
    val currentSpeed: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGuidanceMapMatchedCoordinate_8(ptr, out.ptr))
        out.value
    }
    val isOnStreet: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGuidanceMapMatchedCoordinate_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val road: windows.services.maps.guidance.GuidanceRoadSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceMapMatchedCoordinate_10(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.GuidanceRoadSegment(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7acb168u, 0x2912u, 0x4a99u, 0xaff1798609b981feuL)
    }
}

object GuidanceMode {
    const val None: Int = 0
    const val Simulation: Int = 1
    const val Navigation: Int = 2
    const val Tracking: Int = 3
}

private fun abiIGuidanceNavigator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceNavigator_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIGuidanceNavigator_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGuidanceNavigator_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGuidanceNavigator_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGuidanceNavigator_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGuidanceNavigator_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGuidanceNavigator_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceNavigator_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGuidanceNavigator_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceNavigator_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGuidanceNavigator_31(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGuidanceNavigator_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceNavigator_33(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIGuidanceNavigator2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceNavigator2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGuidanceNavigatorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceNavigatorStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GuidanceNavigator(ptr: COpaquePointer) : Inspectable(ptr) {
    fun startNavigating(route: windows.services.maps.guidance.GuidanceRoute?): Unit = memScoped {
        checkHresult(abiIGuidanceNavigator_6(ptr, route?.ptr))
        Unit
    }
    fun startSimulating(route: windows.services.maps.guidance.GuidanceRoute?, speedInMetersPerSecond: Int): Unit = memScoped {
        checkHresult(abiIGuidanceNavigator_7(ptr, route?.ptr, speedInMetersPerSecond))
        Unit
    }
    fun startTracking(): Unit = memScoped {
        checkHresult(abiIGuidanceNavigator_8(ptr))
        Unit
    }
    fun pause(): Unit = memScoped {
        checkHresult(abiIGuidanceNavigator_9(ptr))
        Unit
    }
    fun resume(): Unit = memScoped {
        checkHresult(abiIGuidanceNavigator_10(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIGuidanceNavigator_11(ptr))
        Unit
    }
    fun repeatLastAudioNotification(): Unit = memScoped {
        checkHresult(abiIGuidanceNavigator_12(ptr))
        Unit
    }
    var audioMeasurementSystem: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceNavigator_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGuidanceNavigator_14(ptr, value))
        }
    var audioNotifications: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIGuidanceNavigator_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGuidanceNavigator_16(ptr, value))
        }
    fun onGuidanceUpdated(handler: (windows.services.maps.guidance.GuidanceNavigator?, windows.services.maps.guidance.GuidanceUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x82b3f7dfu, 0xbf13u, 0x5445u, 0xaadcec61b50fbb46uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.maps.guidance.GuidanceNavigator(it) }
            val p1 = lent(a1) { windows.services.maps.guidance.GuidanceUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDestinationReached(handler: (windows.services.maps.guidance.GuidanceNavigator?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x3f496c35u, 0x3dcau, 0x5e91u, 0x87306ef77e9d70bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.maps.guidance.GuidanceNavigator(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRerouting(handler: (windows.services.maps.guidance.GuidanceNavigator?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate2(guidOf(0x3f496c35u, 0x3dcau, 0x5e91u, 0x87306ef77e9d70bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.maps.guidance.GuidanceNavigator(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRerouted(handler: (windows.services.maps.guidance.GuidanceNavigator?, windows.services.maps.guidance.GuidanceReroutedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 23, 24, delegate2(guidOf(0x61b92b1bu, 0xf22fu, 0x581bu, 0xbfa04868c314c63auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.maps.guidance.GuidanceNavigator(it) }
            val p1 = lent(a1) { windows.services.maps.guidance.GuidanceReroutedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRerouteFailed(handler: (windows.services.maps.guidance.GuidanceNavigator?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 25, 26, delegate2(guidOf(0x3f496c35u, 0x3dcau, 0x5e91u, 0x87306ef77e9d70bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.maps.guidance.GuidanceNavigator(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUserLocationLost(handler: (windows.services.maps.guidance.GuidanceNavigator?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 27, 28, delegate2(guidOf(0x3f496c35u, 0x3dcau, 0x5e91u, 0x87306ef77e9d70bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.maps.guidance.GuidanceNavigator(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUserLocationRestored(handler: (windows.services.maps.guidance.GuidanceNavigator?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 29, 30, delegate2(guidOf(0x3f496c35u, 0x3dcau, 0x5e91u, 0x87306ef77e9d70bduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.maps.guidance.GuidanceNavigator(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun setGuidanceVoice(voiceId: Int, voiceFolder: String): Unit = memScoped {
        val h1 = hstringOf(voiceFolder)
        checkHresult(abiIGuidanceNavigator_31(ptr, voiceId, h1))
        Unit
    }
    fun updateUserLocation(userLocation: windows.devices.geolocation.Geocoordinate?): Unit = memScoped {
        checkHresult(abiIGuidanceNavigator_32(ptr, userLocation?.ptr))
        Unit
    }
    fun updateUserLocation(userLocation: windows.devices.geolocation.Geocoordinate?, positionOverride: windows.devices.geolocation.BasicGeoposition): Unit = memScoped {
        val s1 = allocArray<LongVar>(3)
        positionOverride.write(s1)
        checkHresult(abiIGuidanceNavigator_33(ptr, userLocation?.ptr, byValue(s1, 24L)))
        Unit
    }
    fun onAudioNotificationRequested(handler: (windows.services.maps.guidance.GuidanceNavigator?, windows.services.maps.guidance.GuidanceAudioNotificationRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@GuidanceNavigator.ptr, guidOf(0x6cdc50d1u, 0x41cu, 0x4bf3u, 0xb633a101fc2f6b57uL)), 6, 7, delegate2(guidOf(0x743db36fu, 0xe9aau, 0x557au, 0x9fd7304c9b0499dfuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.maps.guidance.GuidanceNavigator(it) }
            val p1 = lent(a1) { windows.services.maps.guidance.GuidanceAudioNotificationRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var isGuidanceAudioMuted: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGuidanceNavigator2_8(query(this@GuidanceNavigator.ptr, guidOf(0x6cdc50d1u, 0x41cu, 0x4bf3u, 0xb633a101fc2f6b57uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGuidanceNavigator2_9(query(this@GuidanceNavigator.ptr, guidOf(0x6cdc50d1u, 0x41cu, 0x4bf3u, 0xb633a101fc2f6b57uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f17ef7u, 0x8e3fu, 0x4d9au, 0xbe8a108f9a012c67uL)
        fun getCurrent(): windows.services.maps.guidance.GuidanceNavigator? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGuidanceNavigatorStatics_6(factory("Windows.Services.Maps.Guidance.GuidanceNavigator", guidOf(0xfd9513u, 0x4456u, 0x4e66u, 0xa1433add6be08426uL)), out.ptr))
            out.value?.let { windows.services.maps.guidance.GuidanceNavigator(it) }
        }
    
        val useAppProvidedVoice: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGuidanceNavigatorStatics2_6(factory("Windows.Services.Maps.Guidance.GuidanceNavigator", guidOf(0x54c5c3e2u, 0x7784u, 0x4c85u, 0x8c95d0c6efb43965uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIGuidanceReroutedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GuidanceReroutedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val route: windows.services.maps.guidance.GuidanceRoute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceReroutedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.GuidanceRoute(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x115d4008u, 0xd528u, 0x454eu, 0xbb94a50341d2c9f1uL)
    }
}

private fun abiIGuidanceRoadSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSegment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSegment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSegment_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSegment_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSegment_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSegment_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSegment_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSegment_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSegment2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GuidanceRoadSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    val roadName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoadSegment_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val shortRoadName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoadSegment_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val speedLimit: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGuidanceRoadSegment_8(ptr, out.ptr))
        out.value
    }
    val travelTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGuidanceRoadSegment_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val path: windows.devices.geolocation.Geopath? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoadSegment_10(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopath(it) }
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoadSegment_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isHighway: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGuidanceRoadSegment_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTunnel: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGuidanceRoadSegment_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTollRoad: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGuidanceRoadSegment_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isScenic: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGuidanceRoadSegment2_6(query(this@GuidanceRoadSegment.ptr, guidOf(0x2474a61du, 0x1723u, 0x49f1u, 0x895b47a2c4aa9c55uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb32758a6u, 0xbe78u, 0x4c63u, 0xafe76c2957479b3euL)
    }
}

private fun abiIGuidanceRoadSignpost_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSignpost_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSignpost_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSignpost_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoadSignpost_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GuidanceRoadSignpost(ptr: COpaquePointer) : Inspectable(ptr) {
    val exitNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoadSignpost_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val exit: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoadSignpost_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val backgroundColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGuidanceRoadSignpost_8(ptr, out))
        windows.ui.Color.read(out)
    }
    val foregroundColor: windows.ui.Color get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGuidanceRoadSignpost_9(ptr, out))
        windows.ui.Color.read(out)
    }
    val exitDirections: windows.services.maps.guidance.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoadSignpost_10(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1a728b6u, 0xf77au, 0x4742u, 0x831253300f9845f0uL)
    }
}

private fun abiIGuidanceRoute_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoute_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GuidanceManeuver: CValue<GUID> get() = guidOf(0x875644d8u, 0x57a4u, 0x59d6u, 0x9d2c5d450d39d2f6uL)

class IVectorView_GuidanceManeuver(ptr: COpaquePointer) : ComVector<windows.services.maps.guidance.GuidanceManeuver?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.guidance.GuidanceManeuver? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18177(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.guidance.GuidanceManeuver(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18178(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x875644d8u, 0x57a4u, 0x59d6u, 0x9d2c5d450d39d2f6uL)
    }
}

private fun abiIGuidanceRoute_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoute_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoute_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GuidanceRoadSegment: CValue<GUID> get() = guidOf(0xf04c7cc2u, 0x4d54u, 0x5244u, 0xbeb28f4f05c184e6uL)

class IVectorView_GuidanceRoadSegment(ptr: COpaquePointer) : ComVector<windows.services.maps.guidance.GuidanceRoadSegment?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.guidance.GuidanceRoadSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18177(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.guidance.GuidanceRoadSegment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18178(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf04c7cc2u, 0x4d54u, 0x5244u, 0xbeb28f4f05c184e6uL)
    }
}

private fun abiIGuidanceRoute_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRoute_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceRouteStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGuidanceRouteStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GuidanceRoute(ptr: COpaquePointer) : Inspectable(ptr) {
    val duration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGuidanceRoute_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val distance: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceRoute_7(ptr, out.ptr))
        out.value
    }
    val maneuvers: windows.services.maps.guidance.IVectorView_GuidanceManeuver? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoute_8(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.IVectorView_GuidanceManeuver(it) }
    }
    val boundingBox: windows.devices.geolocation.GeoboundingBox? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoute_9(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.GeoboundingBox(it) }
    }
    val path: windows.devices.geolocation.Geopath? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoute_10(ptr, out.ptr))
        out.value?.let { windows.devices.geolocation.Geopath(it) }
    }
    val roadSegments: windows.services.maps.guidance.IVectorView_GuidanceRoadSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoute_11(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.IVectorView_GuidanceRoadSegment(it) }
    }
    fun convertToMapRoute(): windows.services.maps.MapRoute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceRoute_12(ptr, out.ptr))
        out.value?.let { windows.services.maps.MapRoute(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a14545du, 0x801au, 0x40bdu, 0xa286afb2010cce6cuL)
        fun canCreateFromMapRoute(mapRoute: windows.services.maps.MapRoute?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIGuidanceRouteStatics_6(factory("Windows.Services.Maps.Guidance.GuidanceRoute", guidOf(0xf56d926au, 0x55edu, 0x49c1u, 0xb09c4b8223b50db3uL)), mapRoute?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun tryCreateFromMapRoute(mapRoute: windows.services.maps.MapRoute?): windows.services.maps.guidance.GuidanceRoute? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGuidanceRouteStatics_7(factory("Windows.Services.Maps.Guidance.GuidanceRoute", guidOf(0xf56d926au, 0x55edu, 0x49c1u, 0xb09c4b8223b50db3uL)), mapRoute?.ptr, out.ptr))
            out.value?.let { windows.services.maps.guidance.GuidanceRoute(it) }
        }
    
    }
}

private fun abiIGuidanceTelemetryCollector_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceTelemetryCollector_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGuidanceTelemetryCollector_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIGuidanceTelemetryCollector_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceTelemetryCollector_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIGuidanceTelemetryCollector_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceTelemetryCollector_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIGuidanceTelemetryCollectorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GuidanceTelemetryCollector(ptr: COpaquePointer) : Inspectable(ptr) {
    var enabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGuidanceTelemetryCollector_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGuidanceTelemetryCollector_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun clearLocalData(): Unit = memScoped {
        checkHresult(abiIGuidanceTelemetryCollector_8(ptr))
        Unit
    }
    var speedTrigger: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIGuidanceTelemetryCollector_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGuidanceTelemetryCollector_10(ptr, value))
        }
    var uploadFrequency: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceTelemetryCollector_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIGuidanceTelemetryCollector_12(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb1f8da5u, 0xb878u, 0x4d92u, 0x98dd347d23d38262uL)
        fun getCurrent(): windows.services.maps.guidance.GuidanceTelemetryCollector? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGuidanceTelemetryCollectorStatics_6(factory("Windows.Services.Maps.Guidance.GuidanceTelemetryCollector", guidOf(0x36532047u, 0xf160u, 0x44fbu, 0xb57894577ca05990uL)), out.ptr))
            out.value?.let { windows.services.maps.guidance.GuidanceTelemetryCollector(it) }
        }
    
    }
}

private fun abiIGuidanceUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGuidanceUpdatedEventArgs_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_GuidanceLaneInfo: CValue<GUID> get() = guidOf(0x81493670u, 0xe515u, 0x5c62u, 0xb34c6e3d996cad31uL)

class IVectorView_GuidanceLaneInfo(ptr: COpaquePointer) : ComVector<windows.services.maps.guidance.GuidanceLaneInfo?>(ptr) {
    override operator fun get(index: UInt): windows.services.maps.guidance.GuidanceLaneInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18177(ptr, index, out.ptr))
        out.value?.let { windows.services.maps.guidance.GuidanceLaneInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18178(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81493670u, 0xe515u, 0x5c62u, 0xb34c6e3d996cad31uL)
    }
}

private fun abiIGuidanceUpdatedEventArgs_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GuidanceUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val mode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val nextManeuver: windows.services.maps.guidance.GuidanceManeuver? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.GuidanceManeuver(it) }
    }
    val nextManeuverDistance: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_8(ptr, out.ptr))
        out.value
    }
    val afterNextManeuver: windows.services.maps.guidance.GuidanceManeuver? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.GuidanceManeuver(it) }
    }
    val afterNextManeuverDistance: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_10(ptr, out.ptr))
        out.value
    }
    val distanceToDestination: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_11(ptr, out.ptr))
        out.value
    }
    val elapsedDistance: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_12(ptr, out.ptr))
        out.value
    }
    val elapsedTime: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGuidanceUpdatedEventArgs_13(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val timeToDestination: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIGuidanceUpdatedEventArgs_14(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
    val roadName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    val route: windows.services.maps.guidance.GuidanceRoute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_16(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.GuidanceRoute(it) }
    }
    val currentLocation: windows.services.maps.guidance.GuidanceMapMatchedCoordinate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_17(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.GuidanceMapMatchedCoordinate(it) }
    }
    val isNewManeuver: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val laneInfo: windows.services.maps.guidance.IVectorView_GuidanceLaneInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGuidanceUpdatedEventArgs_19(ptr, out.ptr))
        out.value?.let { windows.services.maps.guidance.IVectorView_GuidanceLaneInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdac160bu, 0x9e8du, 0x4de3u, 0xa9fab06321d18db9uL)
    }
}

