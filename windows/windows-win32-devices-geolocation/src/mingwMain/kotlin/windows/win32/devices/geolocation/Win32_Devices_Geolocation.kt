@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.geolocation

import kotlinx.cinterop.*
import windows.runtime.*

const val GNSS_DRIVER_VERSION_1: UInt = 0x1u

const val GNSS_DRIVER_VERSION_2: UInt = 0x2u

const val GNSS_DRIVER_VERSION_3: UInt = 0x3u

const val GNSS_DRIVER_VERSION_4: UInt = 0x4u

const val GNSS_DRIVER_VERSION_5: UInt = 0x5u

const val GNSS_DRIVER_VERSION_6: UInt = 0x6u

const val IOCTL_GNSS_SEND_PLATFORM_CAPABILITY: UInt = 0x220004u

const val IOCTL_GNSS_GET_DEVICE_CAPABILITY: UInt = 0x220008u

const val IOCTL_GNSS_SEND_DRIVERCOMMAND: UInt = 0x22000cu

const val IOCTL_GNSS_START_FIXSESSION: UInt = 0x220040u

const val IOCTL_GNSS_MODIFY_FIXSESSION: UInt = 0x220044u

const val IOCTL_GNSS_STOP_FIXSESSION: UInt = 0x220048u

const val IOCTL_GNSS_GET_FIXDATA: UInt = 0x22004cu

const val IOCTL_GNSS_INJECT_AGNSS: UInt = 0x220080u

const val IOCTL_GNSS_LISTEN_AGNSS: UInt = 0x2200c0u

const val IOCTL_GNSS_LISTEN_ERROR: UInt = 0x2200c4u

const val IOCTL_GNSS_LISTEN_NI: UInt = 0x220100u

const val IOCTL_GNSS_SET_SUPL_HSLP: UInt = 0x220104u

const val IOCTL_GNSS_CONFIG_SUPL_CERT: UInt = 0x220108u

const val IOCTL_GNSS_RESPOND_NI: UInt = 0x22010cu

const val IOCTL_GNSS_EXECUTE_CWTEST: UInt = 0x220110u

const val IOCTL_GNSS_EXECUTE_SELFTEST: UInt = 0x220114u

const val IOCTL_GNSS_GET_CHIPSETINFO: UInt = 0x220118u

const val IOCTL_GNSS_LISTEN_NMEA: UInt = 0x22011cu

const val IOCTL_GNSS_SET_V2UPL_CONFIG: UInt = 0x220120u

const val IOCTL_GNSS_CREATE_GEOFENCE: UInt = 0x220140u

const val IOCTL_GNSS_DELETE_GEOFENCE: UInt = 0x220144u

const val IOCTL_GNSS_LISTEN_GEOFENCE_ALERT: UInt = 0x220148u

const val IOCTL_GNSS_LISTEN_GEOFENCES_TRACKINGSTATUS: UInt = 0x22014cu

const val IOCTL_GNSS_LISTEN_DRIVER_REQUEST: UInt = 0x220180u

const val IOCTL_GNSS_START_BREADCRUMBING: UInt = 0x2201c0u

const val IOCTL_GNSS_STOP_BREADCRUMBING: UInt = 0x2201c4u

const val IOCTL_GNSS_LISTEN_BREADCRUMBING_ALERT: UInt = 0x2201c8u

const val IOCTL_GNSS_POP_BREADCRUMBS: UInt = 0x2201ccu

const val GNSS_AGNSSFORMAT_XTRA1: UInt = 0x1u

const val GNSS_AGNSSFORMAT_XTRA2: UInt = 0x2u

const val GNSS_AGNSSFORMAT_LTO: UInt = 0x4u

const val GNSS_AGNSSFORMAT_XTRA3: UInt = 0x8u

const val GNSS_AGNSSFORMAT_XTRA3_1: UInt = 0x10u

const val GNSS_AGNSSFORMAT_XTRA3_2: UInt = 0x20u

const val GNSS_AGNSSFORMAT_XTRA_INT: UInt = 0x40u

const val MAX_SERVER_URL_NAME: UInt = 0x104u

const val MIN_GEOFENCES_REQUIRED: UInt = 0x64u

const val BREADCRUMBING_UNSUPPORTED: UInt = 0x0u

const val BREADCRUMBING_VERSION_1: UInt = 0x1u

const val MIN_BREADCRUMBS_SUPPORTED: UInt = 0x78u

const val GNSS_SATELLITE_ANY: UInt = 0x0u

const val GNSS_SATELLITE_GPS: UInt = 0x1u

const val GNSS_SATELLITE_GLONASS: UInt = 0x2u

const val GNSS_SATELLITE_BEIDOU: UInt = 0x4u

const val GNSS_SATELLITE_GALILEO: UInt = 0x8u

const val GNSS_OPERMODE_ANY: UInt = 0x0u

const val GNSS_OPERMODE_MSA: UInt = 0x1u

const val GNSS_OPERMODE_MSB: UInt = 0x2u

const val GNSS_OPERMODE_MSS: UInt = 0x4u

const val GNSS_OPERMODE_CELLID: UInt = 0x8u

const val GNSS_OPERMODE_AFLT: UInt = 0x10u

const val GNSS_OPERMODE_OTDOA: UInt = 0x20u

const val GNSS_NMEALOGGING_NONE: UInt = 0x0u

const val GNSS_NMEALOGGING_ALL: UInt = 0xffu

const val GNSS_FIXDETAIL_BASIC: UInt = 0x1u

const val GNSS_FIXDETAIL_ACCURACY: UInt = 0x2u

const val GNSS_FIXDETAIL_SATELLITE: UInt = 0x4u

const val GNSS_MAXSATELLITE: UInt = 0x40u

const val GNSS_GEOFENCESUPPORT_SUPPORTED: UInt = 0x1u

const val GNSS_GEOFENCESUPPORT_CIRCLE: UInt = 0x2u

const val LOCATION_API_VERSION: UInt = 0x1u

val GUID_DEVINTERFACE_GNSS: CValue<GUID> get() = guidOf(0x3336e5e4u, 0x18au, 0x4669u, 0x84c5bd05f3bd368buL)

val CivicAddressReport: CValue<GUID> get() = guidOf(0xd39e7bddu, 0x7d05u, 0x46b8u, 0x872180cf035f57d7uL)

val CivicAddressReportFactory: CValue<GUID> get() = guidOf(0x2a11f42cu, 0x3e81u, 0x4ad4u, 0x9cbe45579d89671auL)

val DefaultLocation: CValue<GUID> get() = guidOf(0x8b7fbfe0u, 0x5cd7u, 0x494au, 0xaf8c283a65707506uL)

val DispCivicAddressReport: CValue<GUID> get() = guidOf(0x4c596aecu, 0x8544u, 0x4082u, 0xba9feb0a7d8e65c6uL)

val DispLatLongReport: CValue<GUID> get() = guidOf(0x7a7c3277u, 0x8f84u, 0x4636u, 0x95b2ebb5507ff77euL)

class GNSS_AGNSS_INJECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(664, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(128, 8)

        val Time: GNSS_AGNSS_INJECTTIME get() = memberAt(0L)
        val Position: GNSS_AGNSS_INJECTPOSITION get() = memberAt(0L)
        val BlobData: GNSS_AGNSS_INJECTBLOB get() = memberAt(0L)
    }

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var InjectionType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var InjectionStatus: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var InjectionDataSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(20L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(536L)
}

class GNSS_AGNSS_INJECTBLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BlobOui: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var BlobVersion: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var AgnssFormat: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var BlobSize: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val BlobData: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class GNSS_AGNSS_INJECTPOSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Age: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val BasicData: GNSS_FIXDATA_BASIC get() = memberAt(16L)
    val AccuracyData: GNSS_FIXDATA_ACCURACY get() = memberAt(64L)
}

class GNSS_AGNSS_INJECTTIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val UtcTime: platform.windows.FILETIME get() = memberAt(8L)
    var TimeUncertainty: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class GNSS_AGNSS_REQUEST_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RequestType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var BlobFormat: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias GNSS_AGNSS_REQUEST_TYPE = Int

const val GNSS_AGNSS_TimeInjection: Int = 1

const val GNSS_AGNSS_PositionInjection: Int = 2

const val GNSS_AGNSS_BlobInjection: Int = 3

class GNSS_BREADCRUMBING_ALERT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class GNSS_BREADCRUMBING_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaximumHorizontalUncertainty: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MinDistanceBetweenFixes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaximumErrorTimeoutMs: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class GNSS_BREADCRUMB_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2016, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2000, 8)

        val v1: CPointer<GNSS_BREADCRUMB_V1> get() = arrayMemberAt(0L)
    }

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NumCrumbs: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

class GNSS_BREADCRUMB_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val FixTimeStamp: platform.windows.FILETIME get() = memberAt(0L)
    var Latitude: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var Longitude: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var HorizontalAccuracy: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Speed: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var SpeedAccuracy: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    var Altitude: Short
        get() = memberAt<ShortVar>(32L).value
        set(value) {
            memberAt<ShortVar>(32L).value = value
        }
    var AltitudeAccuracy: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var Heading: Short
        get() = memberAt<ShortVar>(36L).value
        set(value) {
            memberAt<ShortVar>(36L).value = value
        }
    var HeadingAccuracy: UByte
        get() = memberAt<UByteVar>(38L).value
        set(value) {
            memberAt<UByteVar>(38L).value = value
        }
    var FixSuccess: UByte
        get() = memberAt<UByteVar>(39L).value
        set(value) {
            memberAt<UByteVar>(39L).value = value
        }
}

class GNSS_CHIPSETINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(660, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val ManufacturerID: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val HardwareID: CPointer<UShortVar> get() = arrayMemberAt(58L)
    val FirmwareVersion: CPointer<UShortVar> get() = arrayMemberAt(108L)
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(148L)
}

class GNSS_CONTINUOUSTRACKING_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PreferredInterval: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class GNSS_CP_NI_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1048, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val RequestorId: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val NotificationText: CPointer<UShortVar> get() = arrayMemberAt(528L)
}

class GNSS_CWTESTDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(544, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TestResultStatus: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var SignalToNoiseRatio: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var Frequency: Double
        get() = memberAt<DoubleVar>(24L).value
        set(value) {
            memberAt<DoubleVar>(24L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(32L)
}

class GNSS_DEVICE_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(604, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SupportMultipleFixSessions: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var SupportMultipleAppSessions: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var RequireAGnssInjection: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var AgnssFormatSupported: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var AgnssFormatPreferred: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var SupportDistanceTracking: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var SupportContinuousTracking: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Reserved2: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var Reserved3: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var Reserved4: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var Reserved5: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var GeofencingSupport: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var Reserved6: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var Reserved7: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var SupportCpLocation: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var SupportUplV2: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var SupportSuplV1: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var SupportSuplV2: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    val SupportedSuplVersion: GNSS_SUPL_VERSION get() = memberAt(84L)
    var MaxGeofencesSupported: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var SupportMultipleSuplRootCert: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var GnssBreadCrumbPayloadVersion: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var MaxGnssBreadCrumbFixes: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(108L)
}

class GNSS_DISTANCETRACKING_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MovementThreshold: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class GNSS_DRIVERCOMMAND_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(536, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CommandType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var CommandDataSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(20L)
    val CommandData: CPointer<UByteVar> get() = arrayMemberAt(532L)
}

typealias GNSS_DRIVERCOMMAND_TYPE = Int

const val GNSS_SetLocationServiceEnabled: Int = 1

const val GNSS_SetLocationNIRequestAllowed: Int = 2

const val GNSS_ForceSatelliteSystem: Int = 3

const val GNSS_ForceOperationMode: Int = 4

const val GNSS_ResetEngine: Int = 9

const val GNSS_ClearAgnssData: Int = 10

const val GNSS_SetSuplVersion: Int = 12

const val GNSS_SetNMEALogging: Int = 13

const val GNSS_SetUplServerAccessInterval: Int = 14

const val GNSS_SetNiTimeoutInterval: Int = 15

const val GNSS_ResetGeofencesTracking: Int = 16

const val GNSS_SetSuplVersion2: Int = 17

const val GNSS_CustomCommand: Int = 256

typealias GNSS_DRIVER_REQUEST = Int

const val SUPL_CONFIG_DATA: Int = 1

class GNSS_DRIVER_REQUEST_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Request: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var RequestFlag: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class GNSS_ERRORINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1040, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ErrorCode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var IsRecoverable: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val ErrorDescription: CPointer<UShortVar> get() = arrayMemberAt(16L)
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(528L)
}

class GNSS_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2736, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2208, 8)

        val FixData: GNSS_FIXDATA get() = memberAt(0L)
        val AgnssRequest: GNSS_AGNSS_REQUEST_PARAM get() = memberAt(0L)
        val NiRequest: GNSS_NI_REQUEST_PARAM get() = memberAt(0L)
        val ErrorInformation: GNSS_ERRORINFO get() = memberAt(0L)
        val NmeaData: GNSS_NMEA_DATA get() = memberAt(0L)
        val GeofenceAlertData: GNSS_GEOFENCE_ALERT_DATA get() = memberAt(0L)
        val BreadcrumbAlertData: GNSS_BREADCRUMBING_ALERT_DATA get() = memberAt(0L)
        val GeofencesTrackingStatus: GNSS_GEOFENCES_TRACKINGSTATUS_DATA get() = memberAt(0L)
        val DriverRequestData: GNSS_DRIVER_REQUEST_DATA get() = memberAt(0L)
        val CustomData: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EventType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var EventDataSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(528L)
}

class GNSS_EVENT_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2800, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2272, 8)

        val FixData: GNSS_FIXDATA get() = memberAt(0L)
        val FixData2: GNSS_FIXDATA_2 get() = memberAt(0L)
        val AgnssRequest: GNSS_AGNSS_REQUEST_PARAM get() = memberAt(0L)
        val NiRequest: GNSS_NI_REQUEST_PARAM get() = memberAt(0L)
        val ErrorInformation: GNSS_ERRORINFO get() = memberAt(0L)
        val NmeaData: GNSS_NMEA_DATA get() = memberAt(0L)
        val GeofenceAlertData: GNSS_GEOFENCE_ALERT_DATA get() = memberAt(0L)
        val BreadcrumbAlertData: GNSS_BREADCRUMBING_ALERT_DATA get() = memberAt(0L)
        val GeofencesTrackingStatus: GNSS_GEOFENCES_TRACKINGSTATUS_DATA get() = memberAt(0L)
        val DriverRequestData: GNSS_DRIVER_REQUEST_DATA get() = memberAt(0L)
        val CustomData: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EventType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var EventDataSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(16L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(528L)
}

typealias GNSS_EVENT_TYPE = Int

const val GNSS_Event_FixAvailable: Int = 1

const val GNSS_Event_RequireAgnss: Int = 2

const val GNSS_Event_Error: Int = 3

const val GNSS_Event_NiRequest: Int = 12

const val GNSS_Event_NmeaData: Int = 13

const val GNSS_Event_GeofenceAlertData: Int = 14

const val GNSS_Event_GeofencesTrackingStatus: Int = 15

const val GNSS_Event_DriverRequest: Int = 16

const val GNSS_Event_BreadcrumbAlertEvent: Int = 17

const val GNSS_Event_FixAvailable_2: Int = 18

const val GNSS_Event_Custom: Int = 32768

class GNSS_FIXDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2208, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FixSessionID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val FixTimeStamp: platform.windows.FILETIME get() = memberAt(12L)
    var IsFinalFix: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var FixStatus: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var FixLevelOfDetails: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val BasicData: GNSS_FIXDATA_BASIC get() = memberAt(32L)
    val AccuracyData: GNSS_FIXDATA_ACCURACY get() = memberAt(80L)
    val SatelliteData: GNSS_FIXDATA_SATELLITE get() = memberAt(144L)
}

class GNSS_FIXDATA_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2272, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FixSessionID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val FixTimeStamp: platform.windows.FILETIME get() = memberAt(12L)
    var IsFinalFix: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var FixStatus: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var FixLevelOfDetails: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val BasicData: GNSS_FIXDATA_BASIC_2 get() = memberAt(32L)
    val AccuracyData: GNSS_FIXDATA_ACCURACY_2 get() = memberAt(88L)
    val SatelliteData: GNSS_FIXDATA_SATELLITE get() = memberAt(208L)
}

class GNSS_FIXDATA_ACCURACY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var HorizontalAccuracy: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var HorizontalErrorMajorAxis: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HorizontalErrorMinorAxis: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var HorizontalErrorAngle: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var HeadingAccuracy: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var AltitudeAccuracy: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var SpeedAccuracy: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var HorizontalConfidence: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var HeadingConfidence: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var AltitudeConfidence: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var SpeedConfidence: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var PositionDilutionOfPrecision: Float
        get() = memberAt<FloatVar>(52L).value
        set(value) {
            memberAt<FloatVar>(52L).value = value
        }
    var HorizontalDilutionOfPrecision: Float
        get() = memberAt<FloatVar>(56L).value
        set(value) {
            memberAt<FloatVar>(56L).value = value
        }
    var VerticalDilutionOfPrecision: Float
        get() = memberAt<FloatVar>(60L).value
        set(value) {
            memberAt<FloatVar>(60L).value = value
        }
}

class GNSS_FIXDATA_ACCURACY_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var HorizontalAccuracy: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var HorizontalErrorMajorAxis: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var HorizontalErrorMinorAxis: Double
        get() = memberAt<DoubleVar>(24L).value
        set(value) {
            memberAt<DoubleVar>(24L).value = value
        }
    var HorizontalErrorAngle: Double
        get() = memberAt<DoubleVar>(32L).value
        set(value) {
            memberAt<DoubleVar>(32L).value = value
        }
    var HeadingAccuracy: Double
        get() = memberAt<DoubleVar>(40L).value
        set(value) {
            memberAt<DoubleVar>(40L).value = value
        }
    var AltitudeAccuracy: Double
        get() = memberAt<DoubleVar>(48L).value
        set(value) {
            memberAt<DoubleVar>(48L).value = value
        }
    var SpeedAccuracy: Double
        get() = memberAt<DoubleVar>(56L).value
        set(value) {
            memberAt<DoubleVar>(56L).value = value
        }
    var HorizontalConfidence: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var HeadingConfidence: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var AltitudeConfidence: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var SpeedConfidence: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var PositionDilutionOfPrecision: Double
        get() = memberAt<DoubleVar>(80L).value
        set(value) {
            memberAt<DoubleVar>(80L).value = value
        }
    var HorizontalDilutionOfPrecision: Double
        get() = memberAt<DoubleVar>(88L).value
        set(value) {
            memberAt<DoubleVar>(88L).value = value
        }
    var VerticalDilutionOfPrecision: Double
        get() = memberAt<DoubleVar>(96L).value
        set(value) {
            memberAt<DoubleVar>(96L).value = value
        }
    var GeometricDilutionOfPrecision: Double
        get() = memberAt<DoubleVar>(104L).value
        set(value) {
            memberAt<DoubleVar>(104L).value = value
        }
    var TimeDilutionOfPrecision: Double
        get() = memberAt<DoubleVar>(112L).value
        set(value) {
            memberAt<DoubleVar>(112L).value = value
        }
}

class GNSS_FIXDATA_BASIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Latitude: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var Longitude: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var Altitude: Double
        get() = memberAt<DoubleVar>(24L).value
        set(value) {
            memberAt<DoubleVar>(24L).value = value
        }
    var Speed: Double
        get() = memberAt<DoubleVar>(32L).value
        set(value) {
            memberAt<DoubleVar>(32L).value = value
        }
    var Heading: Double
        get() = memberAt<DoubleVar>(40L).value
        set(value) {
            memberAt<DoubleVar>(40L).value = value
        }
}

class GNSS_FIXDATA_BASIC_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Latitude: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var Longitude: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var Altitude: Double
        get() = memberAt<DoubleVar>(24L).value
        set(value) {
            memberAt<DoubleVar>(24L).value = value
        }
    var Speed: Double
        get() = memberAt<DoubleVar>(32L).value
        set(value) {
            memberAt<DoubleVar>(32L).value = value
        }
    var Heading: Double
        get() = memberAt<DoubleVar>(40L).value
        set(value) {
            memberAt<DoubleVar>(40L).value = value
        }
    var AltitudeEllipsoid: Double
        get() = memberAt<DoubleVar>(48L).value
        set(value) {
            memberAt<DoubleVar>(48L).value = value
        }
}

class GNSS_FIXDATA_SATELLITE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2064, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SatelliteCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val SatelliteArray: CPointer<GNSS_SATELLITEINFO> get() = arrayMemberAt(16L)
}

typealias GNSS_FIXSESSIONTYPE = Int

const val GNSS_FixSession_SingleShot: Int = 1

const val GNSS_FixSession_DistanceTracking: Int = 2

const val GNSS_FixSession_ContinuousTracking: Int = 3

const val GNSS_FixSession_LKG: Int = 4

class GNSS_FIXSESSION_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(588, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(268, 4)

        val SingleShotParam: GNSS_SINGLESHOT_PARAM get() = memberAt(0L)
        val DistanceParam: GNSS_DISTANCETRACKING_PARAM get() = memberAt(0L)
        val ContinuousParam: GNSS_CONTINUOUSTRACKING_PARAM get() = memberAt(0L)
        val LkgFixParam: GNSS_LKGFIX_PARAM get() = memberAt(0L)
        val UnusedParam: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FixSessionID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SessionType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var HorizontalAccuracy: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var HorizontalConfidence: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(24L)
    var FixLevelOfDetails: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(64L)
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(332L)
}

class GNSS_GEOFENCES_TRACKINGSTATUS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val StatusTimeStamp: platform.windows.FILETIME get() = memberAt(12L)
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class GNSS_GEOFENCE_ALERT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(640, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var GeofenceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var GeofenceState: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val FixBasicData: GNSS_FIXDATA_BASIC get() = memberAt(16L)
    val FixAccuracyData: GNSS_FIXDATA_ACCURACY get() = memberAt(64L)
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(128L)
}

class GNSS_GEOFENCE_CREATE_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1056, 8)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var AlertTypes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var InitialState: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    val Boundary: GNSS_GEOREGION get() = memberAt(16L)
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(544L)
}

class GNSS_GEOFENCE_CREATE_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CreationStatus: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var GeofenceID: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class GNSS_GEOFENCE_DELETE_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var GeofenceID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

typealias GNSS_GEOFENCE_STATE = Int

const val GNSS_GeofenceState_Unknown: Int = 0

const val GNSS_GeofenceState_Entered: Int = 1

const val GNSS_GeofenceState_Exited: Int = 2

class GNSS_GEOREGION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(512, 8)

        val Circle: GNSS_GEOREGION_CIRCLE get() = memberAt(0L)
        val Unused: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var GeoRegionType: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

typealias GNSS_GEOREGIONTYPE = Int

const val GNSS_GeoRegion_Circle: Int = 1

class GNSS_GEOREGION_CIRCLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Latitude: Double
        get() = memberAt<DoubleVar>(0L).value
        set(value) {
            memberAt<DoubleVar>(0L).value = value
        }
    var Longitude: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var RadiusInMeters: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
}

class GNSS_LKGFIX_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias GNSS_NI_NOTIFICATION_TYPE = Int

const val GNSS_NI_NoNotifyNoVerify: Int = 1

const val GNSS_NI_NotifyOnly: Int = 2

const val GNSS_NI_NotifyVerifyDefaultAllow: Int = 3

const val GNSS_NI_NotifyVerifyDefaultNotAllow: Int = 4

const val GNSS_NI_PrivacyOverride: Int = 5

typealias GNSS_NI_PLANE_TYPE = Int

const val GNSS_NI_SUPL: Int = 1

const val GNSS_NI_CP: Int = 2

const val GNSS_NI_V2UPL: Int = 3

class GNSS_NI_REQUEST_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1340, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1308, 4)

        val SuplNiInfo: GNSS_SUPL_NI_INFO get() = memberAt(0L)
        val CpNiInfo: GNSS_CP_NI_INFO get() = memberAt(0L)
        val V2UplNiInfo: GNSS_V2UPL_NI_INFO get() = memberAt(0L)
    }

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RequestId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var RequestType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var NotificationType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var RequestPlaneType: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
    var ResponseTimeInSec: UInt
        get() = memberAt<UIntVar>(1332L).value
        set(value) {
            memberAt<UIntVar>(1332L).value = value
        }
    var EmergencyLocation: Int
        get() = memberAt<IntVar>(1336L).value
        set(value) {
            memberAt<IntVar>(1336L).value = value
        }
}

typealias GNSS_NI_REQUEST_TYPE = Int

const val GNSS_NI_Request_SingleShot: Int = 1

const val GNSS_NI_Request_AreaTrigger: Int = 2

class GNSS_NI_RESPONSE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RequestId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var UserResponse: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias GNSS_NI_USER_RESPONSE = Int

const val GNSS_Ni_UserResponseAccept: Int = 1

const val GNSS_Ni_UserResponseDeny: Int = 2

const val GNSS_Ni_UserResponseTimeout: Int = 3

class GNSS_NMEA_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val NmeaSentences: CPointer<ByteVar> get() = arrayMemberAt(8L)
}

class GNSS_PLATFORM_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SupportAgnssInjection: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var AgnssFormatSupported: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class GNSS_SATELLITEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var SatelliteId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var UsedInPositiong: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Elevation: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var Azimuth: Double
        get() = memberAt<DoubleVar>(16L).value
        set(value) {
            memberAt<DoubleVar>(16L).value = value
        }
    var SignalToNoiseRatio: Double
        get() = memberAt<DoubleVar>(24L).value
        set(value) {
            memberAt<DoubleVar>(24L).value = value
        }
}

class GNSS_SELFTESTCONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(532, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TestType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(12L)
    var InBufLen: UInt
        get() = memberAt<UIntVar>(524L).value
        set(value) {
            memberAt<UIntVar>(524L).value = value
        }
    val InBuffer: CPointer<UByteVar> get() = arrayMemberAt(528L)
}

class GNSS_SELFTESTRESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(540, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TestResultStatus: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var Result: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var PinFailedBitMask: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(20L)
    var OutBufLen: UInt
        get() = memberAt<UIntVar>(532L).value
        set(value) {
            memberAt<UIntVar>(532L).value = value
        }
    val OutBuffer: CPointer<UByteVar> get() = arrayMemberAt(536L)
}

class GNSS_SINGLESHOT_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ResponseTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class GNSS_STOPFIXSESSION_PARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(524, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var FixSessionID: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

typealias GNSS_SUPL_CERT_ACTION = Int

const val GNSS_Supl_Cert_Inject: Int = 1

const val GNSS_Supl_Cert_Delete: Int = 2

const val GNSS_Supl_Cert_Purge: Int = 3

class GNSS_SUPL_CERT_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(792, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CertAction: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val SuplCertName: CPointer<ByteVar> get() = arrayMemberAt(12L)
    var CertSize: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(276L)
    val CertData: CPointer<UByteVar> get() = arrayMemberAt(788L)
}

class GNSS_SUPL_HSLP_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1044, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val SuplHslp: CPointer<ByteVar> get() = arrayMemberAt(8L)
    val SuplHslpFromImsi: CPointer<ByteVar> get() = arrayMemberAt(268L)
    var Reserved: UInt
        get() = memberAt<UIntVar>(528L).value
        set(value) {
            memberAt<UIntVar>(528L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(532L)
}

class GNSS_SUPL_NI_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1308, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val RequestorId: CPointer<UShortVar> get() = arrayMemberAt(8L)
    val ClientName: CPointer<UShortVar> get() = arrayMemberAt(528L)
    val SuplNiUrl: CPointer<ByteVar> get() = arrayMemberAt(1048L)
}

class GNSS_SUPL_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MajorVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class GNSS_SUPL_VERSION_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MajorVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MinorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ServiceIndicator: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class GNSS_V2UPL_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1044, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val MPC: CPointer<ByteVar> get() = arrayMemberAt(8L)
    val PDE: CPointer<ByteVar> get() = arrayMemberAt(268L)
    var ApplicationTypeIndicator_MR: UByte
        get() = memberAt<UByteVar>(528L).value
        set(value) {
            memberAt<UByteVar>(528L).value = value
        }
    val Unused: CPointer<UByteVar> get() = arrayMemberAt(529L)
}

class GNSS_V2UPL_NI_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(528, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val RequestorId: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

private fun abiICivicAddressReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICivicAddressReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICivicAddressReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICivicAddressReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICivicAddressReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICivicAddressReport_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICivicAddressReport_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICivicAddressReport(ptr: COpaquePointer) : ILocationReport(ptr) {
    fun GetAddressLine1(pbstrAddress1: CPointer<*>?): Int = checkHresult(abiICivicAddressReport_6(ptr, pbstrAddress1))
    fun GetAddressLine1(pbstrAddress1: CValuesRef<*>?): Int = memScoped { GetAddressLine1(pbstrAddress1?.getPointer(this)) }
    fun GetAddressLine2(pbstrAddress2: CPointer<*>?): Int = checkHresult(abiICivicAddressReport_7(ptr, pbstrAddress2))
    fun GetAddressLine2(pbstrAddress2: CValuesRef<*>?): Int = memScoped { GetAddressLine2(pbstrAddress2?.getPointer(this)) }
    fun GetCity(pbstrCity: CPointer<*>?): Int = checkHresult(abiICivicAddressReport_8(ptr, pbstrCity))
    fun GetCity(pbstrCity: CValuesRef<*>?): Int = memScoped { GetCity(pbstrCity?.getPointer(this)) }
    fun GetStateProvince(pbstrStateProvince: CPointer<*>?): Int = checkHresult(abiICivicAddressReport_9(ptr, pbstrStateProvince))
    fun GetStateProvince(pbstrStateProvince: CValuesRef<*>?): Int = memScoped { GetStateProvince(pbstrStateProvince?.getPointer(this)) }
    fun GetPostalCode(pbstrPostalCode: CPointer<*>?): Int = checkHresult(abiICivicAddressReport_10(ptr, pbstrPostalCode))
    fun GetPostalCode(pbstrPostalCode: CValuesRef<*>?): Int = memScoped { GetPostalCode(pbstrPostalCode?.getPointer(this)) }
    fun GetCountryRegion(pbstrCountryRegion: CPointer<*>?): Int = checkHresult(abiICivicAddressReport_11(ptr, pbstrCountryRegion))
    fun GetCountryRegion(pbstrCountryRegion: CValuesRef<*>?): Int = memScoped { GetCountryRegion(pbstrCountryRegion?.getPointer(this)) }
    fun GetDetailLevel(pDetailLevel: CPointer<*>?): Int = checkHresult(abiICivicAddressReport_12(ptr, pDetailLevel))
    fun GetDetailLevel(pDetailLevel: CValuesRef<*>?): Int = memScoped { GetDetailLevel(pDetailLevel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0b19f70u, 0x4adfu, 0x445du, 0x87f2cad8fd711792uL)
    }
}

interface ICivicAddressReportImpl : ILocationReportImpl {
    fun GetAddressLine1(pbstrAddress1: COpaquePointer?): Int
    fun GetAddressLine2(pbstrAddress2: COpaquePointer?): Int
    fun GetCity(pbstrCity: COpaquePointer?): Int
    fun GetStateProvince(pbstrStateProvince: COpaquePointer?): Int
    fun GetPostalCode(pbstrPostalCode: COpaquePointer?): Int
    fun GetCountryRegion(pbstrCountryRegion: COpaquePointer?): Int
    fun GetDetailLevel(pDetailLevel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0b19f70u, 0x4adfu, 0x445du, 0x87f2cad8fd711792uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc0b19f70u, 0x4adfu, 0x445du, 0x87f2cad8fd711792uL), guidOf(0xc8b7f7eeu, 0x75d0u, 0x4db9u, 0xb62d7a0f369ca456uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportImpl).GetSensorID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportImpl).GetTimestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportImpl).GetAddressLine1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportImpl).GetAddressLine2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportImpl).GetCity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportImpl).GetStateProvince(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportImpl).GetPostalCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportImpl).GetCountryRegion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportImpl).GetDetailLevel(a0) } },
            ))
        }
    }
}

private fun abiICivicAddressReportFactory_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ICivicAddressReportFactory(ptr: COpaquePointer) : ILocationReportFactory(ptr) {
    fun get_CivicAddressReport(pVal: CPointer<*>?): Int = checkHresult(abiICivicAddressReportFactory_15(ptr, pVal))
    fun get_CivicAddressReport(pVal: CValuesRef<*>?): Int = memScoped { get_CivicAddressReport(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf773b93u, 0xc64fu, 0x4beeu, 0xbeb267c0b8df66e0uL)
    }
}

interface ICivicAddressReportFactoryImpl : ILocationReportFactoryImpl {
    fun get_CivicAddressReport(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf773b93u, 0xc64fu, 0x4beeu, 0xbeb267c0b8df66e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbf773b93u, 0xc64fu, 0x4beeu, 0xbeb267c0b8df66e0uL), guidOf(0x2daec322u, 0x90b2u, 0x47e4u, 0xbb080da841935a6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportFactoryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportFactoryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportFactoryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportFactoryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICivicAddressReportFactoryImpl).ListenForReports(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportFactoryImpl).StopListeningForReports() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportFactoryImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportFactoryImpl).get_ReportInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICivicAddressReportFactoryImpl).put_ReportInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportFactoryImpl).get_DesiredAccuracy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ICivicAddressReportFactoryImpl).put_DesiredAccuracy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportFactoryImpl).RequestPermissions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICivicAddressReportFactoryImpl).get_CivicAddressReport(a0) } },
            ))
        }
    }
}

private fun abiIDefaultLocation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDefaultLocation_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDefaultLocation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetReport(reportType: CPointer<*>?, pLocationReport: CPointer<*>?): Int = checkHresult(abiIDefaultLocation_3(ptr, reportType, pLocationReport))
    fun SetReport(reportType: CValuesRef<*>?, pLocationReport: CValuesRef<*>?): Int = memScoped { SetReport(reportType?.getPointer(this), pLocationReport?.getPointer(this)) }
    fun GetReport(reportType: CPointer<*>?, ppLocationReport: CPointer<*>?): Int = checkHresult(abiIDefaultLocation_4(ptr, reportType, ppLocationReport))
    fun GetReport(reportType: CValuesRef<*>?, ppLocationReport: CValuesRef<*>?): Int = memScoped { GetReport(reportType?.getPointer(this), ppLocationReport?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa65af77eu, 0x969au, 0x4a2eu, 0x8aca33bb7cbb1235uL)
    }
}

interface IDefaultLocationImpl {
    fun SetReport(reportType: COpaquePointer?, pLocationReport: COpaquePointer?): Int
    fun GetReport(reportType: COpaquePointer?, ppLocationReport: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa65af77eu, 0x969au, 0x4a2eu, 0x8aca33bb7cbb1235uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa65af77eu, 0x969au, 0x4a2eu, 0x8aca33bb7cbb1235uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDefaultLocationImpl).SetReport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDefaultLocationImpl).GetReport(a0, a1) } },
            ))
        }
    }
}

private fun abiIDispCivicAddressReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispCivicAddressReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispCivicAddressReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispCivicAddressReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispCivicAddressReport_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispCivicAddressReport_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispCivicAddressReport_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispCivicAddressReport_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDispCivicAddressReport(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AddressLine1(pAddress1: CPointer<*>?): Int = checkHresult(abiIDispCivicAddressReport_7(ptr, pAddress1))
    fun get_AddressLine1(pAddress1: CValuesRef<*>?): Int = memScoped { get_AddressLine1(pAddress1?.getPointer(this)) }
    fun get_AddressLine2(pAddress2: CPointer<*>?): Int = checkHresult(abiIDispCivicAddressReport_8(ptr, pAddress2))
    fun get_AddressLine2(pAddress2: CValuesRef<*>?): Int = memScoped { get_AddressLine2(pAddress2?.getPointer(this)) }
    fun get_City(pCity: CPointer<*>?): Int = checkHresult(abiIDispCivicAddressReport_9(ptr, pCity))
    fun get_City(pCity: CValuesRef<*>?): Int = memScoped { get_City(pCity?.getPointer(this)) }
    fun get_StateProvince(pStateProvince: CPointer<*>?): Int = checkHresult(abiIDispCivicAddressReport_10(ptr, pStateProvince))
    fun get_StateProvince(pStateProvince: CValuesRef<*>?): Int = memScoped { get_StateProvince(pStateProvince?.getPointer(this)) }
    fun get_PostalCode(pPostalCode: CPointer<*>?): Int = checkHresult(abiIDispCivicAddressReport_11(ptr, pPostalCode))
    fun get_PostalCode(pPostalCode: CValuesRef<*>?): Int = memScoped { get_PostalCode(pPostalCode?.getPointer(this)) }
    fun get_CountryRegion(pCountryRegion: CPointer<*>?): Int = checkHresult(abiIDispCivicAddressReport_12(ptr, pCountryRegion))
    fun get_CountryRegion(pCountryRegion: CValuesRef<*>?): Int = memScoped { get_CountryRegion(pCountryRegion?.getPointer(this)) }
    fun get_DetailLevel(pDetailLevel: CPointer<*>?): Int = checkHresult(abiIDispCivicAddressReport_13(ptr, pDetailLevel))
    fun get_DetailLevel(pDetailLevel: CValuesRef<*>?): Int = memScoped { get_DetailLevel(pDetailLevel?.getPointer(this)) }
    fun get_Timestamp(pVal: CPointer<*>?): Int = checkHresult(abiIDispCivicAddressReport_14(ptr, pVal))
    fun get_Timestamp(pVal: CValuesRef<*>?): Int = memScoped { get_Timestamp(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16ff1a34u, 0x9e30u, 0x42c3u, 0xb44de22513b5767auL)
    }
}

interface IDispCivicAddressReportImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AddressLine1(pAddress1: COpaquePointer?): Int
    fun get_AddressLine2(pAddress2: COpaquePointer?): Int
    fun get_City(pCity: COpaquePointer?): Int
    fun get_StateProvince(pStateProvince: COpaquePointer?): Int
    fun get_PostalCode(pPostalCode: COpaquePointer?): Int
    fun get_CountryRegion(pCountryRegion: COpaquePointer?): Int
    fun get_DetailLevel(pDetailLevel: COpaquePointer?): Int
    fun get_Timestamp(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16ff1a34u, 0x9e30u, 0x42c3u, 0xb44de22513b5767auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x16ff1a34u, 0x9e30u, 0x42c3u, 0xb44de22513b5767auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).get_AddressLine1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).get_AddressLine2(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).get_City(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).get_StateProvince(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).get_PostalCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).get_CountryRegion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).get_DetailLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispCivicAddressReportImpl).get_Timestamp(a0) } },
            ))
        }
    }
}

private fun abiIDispLatLongReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispLatLongReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispLatLongReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispLatLongReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispLatLongReport_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispLatLongReport_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDispLatLongReport(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Latitude(pVal: CPointer<*>?): Int = checkHresult(abiIDispLatLongReport_7(ptr, pVal))
    fun get_Latitude(pVal: CValuesRef<*>?): Int = memScoped { get_Latitude(pVal?.getPointer(this)) }
    fun get_Longitude(pVal: CPointer<*>?): Int = checkHresult(abiIDispLatLongReport_8(ptr, pVal))
    fun get_Longitude(pVal: CValuesRef<*>?): Int = memScoped { get_Longitude(pVal?.getPointer(this)) }
    fun get_ErrorRadius(pVal: CPointer<*>?): Int = checkHresult(abiIDispLatLongReport_9(ptr, pVal))
    fun get_ErrorRadius(pVal: CValuesRef<*>?): Int = memScoped { get_ErrorRadius(pVal?.getPointer(this)) }
    fun get_Altitude(pVal: CPointer<*>?): Int = checkHresult(abiIDispLatLongReport_10(ptr, pVal))
    fun get_Altitude(pVal: CValuesRef<*>?): Int = memScoped { get_Altitude(pVal?.getPointer(this)) }
    fun get_AltitudeError(pVal: CPointer<*>?): Int = checkHresult(abiIDispLatLongReport_11(ptr, pVal))
    fun get_AltitudeError(pVal: CValuesRef<*>?): Int = memScoped { get_AltitudeError(pVal?.getPointer(this)) }
    fun get_Timestamp(pVal: CPointer<*>?): Int = checkHresult(abiIDispLatLongReport_12(ptr, pVal))
    fun get_Timestamp(pVal: CValuesRef<*>?): Int = memScoped { get_Timestamp(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ae32723u, 0x389bu, 0x4a11u, 0x99575bdd48fc9617uL)
    }
}

interface IDispLatLongReportImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Latitude(pVal: COpaquePointer?): Int
    fun get_Longitude(pVal: COpaquePointer?): Int
    fun get_ErrorRadius(pVal: COpaquePointer?): Int
    fun get_Altitude(pVal: COpaquePointer?): Int
    fun get_AltitudeError(pVal: COpaquePointer?): Int
    fun get_Timestamp(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ae32723u, 0x389bu, 0x4a11u, 0x99575bdd48fc9617uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ae32723u, 0x389bu, 0x4a11u, 0x99575bdd48fc9617uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispLatLongReportImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDispLatLongReportImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDispLatLongReportImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDispLatLongReportImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispLatLongReportImpl).get_Latitude(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispLatLongReportImpl).get_Longitude(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispLatLongReportImpl).get_ErrorRadius(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispLatLongReportImpl).get_Altitude(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispLatLongReportImpl).get_AltitudeError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDispLatLongReportImpl).get_Timestamp(a0) } },
            ))
        }
    }
}

private fun abiILatLongReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILatLongReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILatLongReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILatLongReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILatLongReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILatLongReport(ptr: COpaquePointer) : ILocationReport(ptr) {
    fun GetLatitude(pLatitude: CPointer<*>?): Int = checkHresult(abiILatLongReport_6(ptr, pLatitude))
    fun GetLatitude(pLatitude: CValuesRef<*>?): Int = memScoped { GetLatitude(pLatitude?.getPointer(this)) }
    fun GetLongitude(pLongitude: CPointer<*>?): Int = checkHresult(abiILatLongReport_7(ptr, pLongitude))
    fun GetLongitude(pLongitude: CValuesRef<*>?): Int = memScoped { GetLongitude(pLongitude?.getPointer(this)) }
    fun GetErrorRadius(pErrorRadius: CPointer<*>?): Int = checkHresult(abiILatLongReport_8(ptr, pErrorRadius))
    fun GetErrorRadius(pErrorRadius: CValuesRef<*>?): Int = memScoped { GetErrorRadius(pErrorRadius?.getPointer(this)) }
    fun GetAltitude(pAltitude: CPointer<*>?): Int = checkHresult(abiILatLongReport_9(ptr, pAltitude))
    fun GetAltitude(pAltitude: CValuesRef<*>?): Int = memScoped { GetAltitude(pAltitude?.getPointer(this)) }
    fun GetAltitudeError(pAltitudeError: CPointer<*>?): Int = checkHresult(abiILatLongReport_10(ptr, pAltitudeError))
    fun GetAltitudeError(pAltitudeError: CValuesRef<*>?): Int = memScoped { GetAltitudeError(pAltitudeError?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fed806du, 0xef8u, 0x4f07u, 0x80ac36a0beae3134uL)
    }
}

interface ILatLongReportImpl : ILocationReportImpl {
    fun GetLatitude(pLatitude: COpaquePointer?): Int
    fun GetLongitude(pLongitude: COpaquePointer?): Int
    fun GetErrorRadius(pErrorRadius: COpaquePointer?): Int
    fun GetAltitude(pAltitude: COpaquePointer?): Int
    fun GetAltitudeError(pAltitudeError: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fed806du, 0xef8u, 0x4f07u, 0x80ac36a0beae3134uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7fed806du, 0xef8u, 0x4f07u, 0x80ac36a0beae3134uL), guidOf(0xc8b7f7eeu, 0x75d0u, 0x4db9u, 0xb62d7a0f369ca456uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportImpl).GetSensorID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportImpl).GetTimestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILatLongReportImpl).GetValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportImpl).GetLatitude(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportImpl).GetLongitude(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportImpl).GetErrorRadius(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportImpl).GetAltitude(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportImpl).GetAltitudeError(a0) } },
            ))
        }
    }
}

private fun abiILatLongReportFactory_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILatLongReportFactory(ptr: COpaquePointer) : ILocationReportFactory(ptr) {
    fun get_LatLongReport(pVal: CPointer<*>?): Int = checkHresult(abiILatLongReportFactory_15(ptr, pVal))
    fun get_LatLongReport(pVal: CValuesRef<*>?): Int = memScoped { get_LatLongReport(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f0804cbu, 0xb114u, 0x447du, 0x83dd390174ebb082uL)
    }
}

interface ILatLongReportFactoryImpl : ILocationReportFactoryImpl {
    fun get_LatLongReport(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f0804cbu, 0xb114u, 0x447du, 0x83dd390174ebb082uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3f0804cbu, 0xb114u, 0x447du, 0x83dd390174ebb082uL), guidOf(0x2daec322u, 0x90b2u, 0x47e4u, 0xbb080da841935a6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportFactoryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ILatLongReportFactoryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ILatLongReportFactoryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ILatLongReportFactoryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ILatLongReportFactoryImpl).ListenForReports(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ILatLongReportFactoryImpl).StopListeningForReports() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportFactoryImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportFactoryImpl).get_ReportInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ILatLongReportFactoryImpl).put_ReportInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportFactoryImpl).get_DesiredAccuracy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ILatLongReportFactoryImpl).put_DesiredAccuracy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportFactoryImpl).RequestPermissions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILatLongReportFactoryImpl).get_LatLongReport(a0) } },
            ))
        }
    }
}

private fun abiILocation_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiILocation_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocation_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILocation_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILocation_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILocation_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiILocation_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILocation_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiILocation_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3)

open class ILocation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterForReport(pEvents: CPointer<*>?, reportType: CPointer<*>?, dwRequestedReportInterval: UInt): Int = checkHresult(abiILocation_3(ptr, pEvents, reportType, dwRequestedReportInterval))
    fun RegisterForReport(pEvents: CValuesRef<*>?, reportType: CValuesRef<*>?, dwRequestedReportInterval: UInt): Int = memScoped { RegisterForReport(pEvents?.getPointer(this), reportType?.getPointer(this), dwRequestedReportInterval) }
    fun UnregisterForReport(reportType: CPointer<*>?): Int = checkHresult(abiILocation_4(ptr, reportType))
    fun UnregisterForReport(reportType: CValuesRef<*>?): Int = memScoped { UnregisterForReport(reportType?.getPointer(this)) }
    fun GetReport(reportType: CPointer<*>?, ppLocationReport: CPointer<*>?): Int = checkHresult(abiILocation_5(ptr, reportType, ppLocationReport))
    fun GetReport(reportType: CValuesRef<*>?, ppLocationReport: CValuesRef<*>?): Int = memScoped { GetReport(reportType?.getPointer(this), ppLocationReport?.getPointer(this)) }
    fun GetReportStatus(reportType: CPointer<*>?, pStatus: CPointer<*>?): Int = checkHresult(abiILocation_6(ptr, reportType, pStatus))
    fun GetReportStatus(reportType: CValuesRef<*>?, pStatus: CValuesRef<*>?): Int = memScoped { GetReportStatus(reportType?.getPointer(this), pStatus?.getPointer(this)) }
    fun GetReportInterval(reportType: CPointer<*>?, pMilliseconds: CPointer<*>?): Int = checkHresult(abiILocation_7(ptr, reportType, pMilliseconds))
    fun GetReportInterval(reportType: CValuesRef<*>?, pMilliseconds: CValuesRef<*>?): Int = memScoped { GetReportInterval(reportType?.getPointer(this), pMilliseconds?.getPointer(this)) }
    fun SetReportInterval(reportType: CPointer<*>?, millisecondsRequested: UInt): Int = checkHresult(abiILocation_8(ptr, reportType, millisecondsRequested))
    fun SetReportInterval(reportType: CValuesRef<*>?, millisecondsRequested: UInt): Int = memScoped { SetReportInterval(reportType?.getPointer(this), millisecondsRequested) }
    fun GetDesiredAccuracy(reportType: CPointer<*>?, pDesiredAccuracy: CPointer<*>?): Int = checkHresult(abiILocation_9(ptr, reportType, pDesiredAccuracy))
    fun GetDesiredAccuracy(reportType: CValuesRef<*>?, pDesiredAccuracy: CValuesRef<*>?): Int = memScoped { GetDesiredAccuracy(reportType?.getPointer(this), pDesiredAccuracy?.getPointer(this)) }
    fun SetDesiredAccuracy(reportType: CPointer<*>?, desiredAccuracy: Int): Int = checkHresult(abiILocation_10(ptr, reportType, desiredAccuracy))
    fun SetDesiredAccuracy(reportType: CValuesRef<*>?, desiredAccuracy: Int): Int = memScoped { SetDesiredAccuracy(reportType?.getPointer(this), desiredAccuracy) }
    fun RequestPermissions(hParent: CPointer<*>?, pReportTypes: CPointer<*>?, count: UInt, fModal: Int): Int = checkHresult(abiILocation_11(ptr, hParent, pReportTypes, count, fModal))
    fun RequestPermissions(hParent: CValuesRef<*>?, pReportTypes: CValuesRef<*>?, count: UInt, fModal: Int): Int = memScoped { RequestPermissions(hParent?.getPointer(this), pReportTypes?.getPointer(this), count, fModal) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab2ece69u, 0x56d9u, 0x4f28u, 0xb525de1b0ee44237uL)
    }
}

interface ILocationImpl {
    fun RegisterForReport(pEvents: COpaquePointer?, reportType: COpaquePointer?, dwRequestedReportInterval: UInt): Int
    fun UnregisterForReport(reportType: COpaquePointer?): Int
    fun GetReport(reportType: COpaquePointer?, ppLocationReport: COpaquePointer?): Int
    fun GetReportStatus(reportType: COpaquePointer?, pStatus: COpaquePointer?): Int
    fun GetReportInterval(reportType: COpaquePointer?, pMilliseconds: COpaquePointer?): Int
    fun SetReportInterval(reportType: COpaquePointer?, millisecondsRequested: UInt): Int
    fun GetDesiredAccuracy(reportType: COpaquePointer?, pDesiredAccuracy: COpaquePointer?): Int
    fun SetDesiredAccuracy(reportType: COpaquePointer?, desiredAccuracy: Int): Int
    fun RequestPermissions(hParent: COpaquePointer?, pReportTypes: COpaquePointer?, count: UInt, fModal: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab2ece69u, 0x56d9u, 0x4f28u, 0xb525de1b0ee44237uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xab2ece69u, 0x56d9u, 0x4f28u, 0xb525de1b0ee44237uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as ILocationImpl).RegisterForReport(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILocationImpl).UnregisterForReport(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILocationImpl).GetReport(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILocationImpl).GetReportStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILocationImpl).GetReportInterval(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ILocationImpl).SetReportInterval(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILocationImpl).GetDesiredAccuracy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ILocationImpl).SetDesiredAccuracy(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int -> implemented(self) { (it as ILocationImpl).RequestPermissions(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiILocationEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILocationEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ILocationEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnLocationChanged(reportType: CPointer<*>?, pLocationReport: CPointer<*>?): Int = checkHresult(abiILocationEvents_3(ptr, reportType, pLocationReport))
    fun OnLocationChanged(reportType: CValuesRef<*>?, pLocationReport: CValuesRef<*>?): Int = memScoped { OnLocationChanged(reportType?.getPointer(this), pLocationReport?.getPointer(this)) }
    fun OnStatusChanged(reportType: CPointer<*>?, newStatus: Int): Int = checkHresult(abiILocationEvents_4(ptr, reportType, newStatus))
    fun OnStatusChanged(reportType: CValuesRef<*>?, newStatus: Int): Int = memScoped { OnStatusChanged(reportType?.getPointer(this), newStatus) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcae02bbfu, 0x798bu, 0x4508u, 0xa20735a7906dc73duL)
    }
}

interface ILocationEventsImpl {
    fun OnLocationChanged(reportType: COpaquePointer?, pLocationReport: COpaquePointer?): Int
    fun OnStatusChanged(reportType: COpaquePointer?, newStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcae02bbfu, 0x798bu, 0x4508u, 0xa20735a7906dc73duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcae02bbfu, 0x798bu, 0x4508u, 0xa20735a7906dc73duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILocationEventsImpl).OnLocationChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ILocationEventsImpl).OnStatusChanged(a0, a1) } },
            ))
        }
    }
}

private fun abiILocationPower_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILocationPower_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ILocationPower(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Connect(): Int = checkHresult(abiILocationPower_3(ptr))
    fun Disconnect(): Int = checkHresult(abiILocationPower_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x193e7729u, 0xab6bu, 0x4b12u, 0x86177596e1bb191cuL)
    }
}

interface ILocationPowerImpl {
    fun Connect(): Int
    fun Disconnect(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x193e7729u, 0xab6bu, 0x4b12u, 0x86177596e1bb191cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x193e7729u, 0xab6bu, 0x4b12u, 0x86177596e1bb191cuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ILocationPowerImpl).Connect() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ILocationPowerImpl).Disconnect() } },
            ))
        }
    }
}

private fun abiILocationReport_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocationReport_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocationReport_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ILocationReport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSensorID(pSensorID: CPointer<*>?): Int = checkHresult(abiILocationReport_3(ptr, pSensorID))
    fun GetSensorID(pSensorID: CValuesRef<*>?): Int = memScoped { GetSensorID(pSensorID?.getPointer(this)) }
    fun GetTimestamp(pCreationTime: CPointer<*>?): Int = checkHresult(abiILocationReport_4(ptr, pCreationTime))
    fun GetTimestamp(pCreationTime: CValuesRef<*>?): Int = memScoped { GetTimestamp(pCreationTime?.getPointer(this)) }
    fun GetValue(pKey: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiILocationReport_5(ptr, pKey, pValue))
    fun GetValue(pKey: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetValue(pKey?.getPointer(this), pValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8b7f7eeu, 0x75d0u, 0x4db9u, 0xb62d7a0f369ca456uL)
    }
}

interface ILocationReportImpl {
    fun GetSensorID(pSensorID: COpaquePointer?): Int
    fun GetTimestamp(pCreationTime: COpaquePointer?): Int
    fun GetValue(pKey: COpaquePointer?, pValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8b7f7eeu, 0x75d0u, 0x4db9u, 0xb62d7a0f369ca456uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc8b7f7eeu, 0x75d0u, 0x4db9u, 0xb62d7a0f369ca456uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILocationReportImpl).GetSensorID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILocationReportImpl).GetTimestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ILocationReportImpl).GetValue(a0, a1) } },
            ))
        }
    }
}

private fun abiILocationReportFactory_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILocationReportFactory_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILocationReportFactory_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocationReportFactory_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocationReportFactory_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILocationReportFactory_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocationReportFactory_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILocationReportFactory_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ILocationReportFactory(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun ListenForReports(requestedReportInterval: UInt): Int = checkHresult(abiILocationReportFactory_7(ptr, requestedReportInterval))
    fun StopListeningForReports(): Int = checkHresult(abiILocationReportFactory_8(ptr))
    fun get_Status(pVal: CPointer<*>?): Int = checkHresult(abiILocationReportFactory_9(ptr, pVal))
    fun get_Status(pVal: CValuesRef<*>?): Int = memScoped { get_Status(pVal?.getPointer(this)) }
    fun get_ReportInterval(pMilliseconds: CPointer<*>?): Int = checkHresult(abiILocationReportFactory_10(ptr, pMilliseconds))
    fun get_ReportInterval(pMilliseconds: CValuesRef<*>?): Int = memScoped { get_ReportInterval(pMilliseconds?.getPointer(this)) }
    fun put_ReportInterval(millisecondsRequested: UInt): Int = checkHresult(abiILocationReportFactory_11(ptr, millisecondsRequested))
    fun get_DesiredAccuracy(pDesiredAccuracy: CPointer<*>?): Int = checkHresult(abiILocationReportFactory_12(ptr, pDesiredAccuracy))
    fun get_DesiredAccuracy(pDesiredAccuracy: CValuesRef<*>?): Int = memScoped { get_DesiredAccuracy(pDesiredAccuracy?.getPointer(this)) }
    fun put_DesiredAccuracy(desiredAccuracy: UInt): Int = checkHresult(abiILocationReportFactory_13(ptr, desiredAccuracy))
    fun RequestPermissions(hWnd: CPointer<*>?): Int = checkHresult(abiILocationReportFactory_14(ptr, hWnd))
    fun RequestPermissions(hWnd: CValuesRef<*>?): Int = memScoped { RequestPermissions(hWnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2daec322u, 0x90b2u, 0x47e4u, 0xbb080da841935a6buL)
    }
}

interface ILocationReportFactoryImpl : windows.win32.system.com.IDispatchImpl {
    fun ListenForReports(requestedReportInterval: UInt): Int
    fun StopListeningForReports(): Int
    fun get_Status(pVal: COpaquePointer?): Int
    fun get_ReportInterval(pMilliseconds: COpaquePointer?): Int
    fun put_ReportInterval(millisecondsRequested: UInt): Int
    fun get_DesiredAccuracy(pDesiredAccuracy: COpaquePointer?): Int
    fun put_DesiredAccuracy(desiredAccuracy: UInt): Int
    fun RequestPermissions(hWnd: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2daec322u, 0x90b2u, 0x47e4u, 0xbb080da841935a6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2daec322u, 0x90b2u, 0x47e4u, 0xbb080da841935a6buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILocationReportFactoryImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ILocationReportFactoryImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ILocationReportFactoryImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ILocationReportFactoryImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ILocationReportFactoryImpl).ListenForReports(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ILocationReportFactoryImpl).StopListeningForReports() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILocationReportFactoryImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILocationReportFactoryImpl).get_ReportInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ILocationReportFactoryImpl).put_ReportInterval(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILocationReportFactoryImpl).get_DesiredAccuracy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ILocationReportFactoryImpl).put_DesiredAccuracy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILocationReportFactoryImpl).RequestPermissions(a0) } },
            ))
        }
    }
}

typealias LOCATION_REPORT_STATUS = Int

const val REPORT_NOT_SUPPORTED: Int = 0

const val REPORT_ERROR: Int = 1

const val REPORT_ACCESS_DENIED: Int = 2

const val REPORT_INITIALIZING: Int = 3

const val REPORT_RUNNING: Int = 4

val LatLongReport: CValue<GUID> get() = guidOf(0xed81c073u, 0x1f84u, 0x4ca8u, 0xa161183c776bc651uL)

val LatLongReportFactory: CValue<GUID> get() = guidOf(0x9dcc3cc8u, 0x8609u, 0x4863u, 0xbad403601f4c65e8uL)

val Location: CValue<GUID> get() = guidOf(0xe5b8e079u, 0xee6du, 0x4e33u, 0xa438c87f2e959254uL)

open class _ICivicAddressReportFactoryEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc96039ffu, 0x72ecu, 0x4617u, 0x89bd84d88bedc722uL)
    }
}

interface _ICivicAddressReportFactoryEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc96039ffu, 0x72ecu, 0x4617u, 0x89bd84d88bedc722uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc96039ffu, 0x72ecu, 0x4617u, 0x89bd84d88bedc722uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ICivicAddressReportFactoryEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _ICivicAddressReportFactoryEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _ICivicAddressReportFactoryEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _ICivicAddressReportFactoryEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

open class _ILatLongReportFactoryEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16ee6cb7u, 0xab3cu, 0x424bu, 0x849f269be551fcbcuL)
    }
}

interface _ILatLongReportFactoryEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16ee6cb7u, 0xab3cu, 0x424bu, 0x849f269be551fcbcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x16ee6cb7u, 0xab3cu, 0x424bu, 0x849f269be551fcbcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _ILatLongReportFactoryEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _ILatLongReportFactoryEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _ILatLongReportFactoryEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _ILatLongReportFactoryEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

