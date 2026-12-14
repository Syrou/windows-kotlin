@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.power

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(101)

class ACPI_REAL_TIME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    var Year: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Month: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Day: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var Hour: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Minute: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Second: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var Valid: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var Milliseconds: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var TimeZone: Short
        get() = memberAt<ShortVar>(10L).value
        set(value) {
            memberAt<ShortVar>(10L).value = value
        }
    var DayLight: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(13L)
}

class ACPI_TIME_AND_ALARM_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var AcWakeSupported: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var DcWakeSupported: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var S4AcWakeSupported: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var S4DcWakeSupported: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var S5AcWakeSupported: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var S5DcWakeSupported: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var S4S5WakeStatusSupported: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var DeepestWakeSystemState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var RealTimeFeaturesSupported: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var RealTimeResolution: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

typealias ACPI_TIME_RESOLUTION = Int

const val AcpiTimeResolutionMilliseconds: Int = 0

const val AcpiTimeResolutionSeconds: Int = 1

const val AcpiTimeResolutionMax: Int = 2

class ADMINISTRATOR_POWER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var MinSleep: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var MaxSleep: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var MinVideoTimeout: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaxVideoTimeout: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MinSpindownTimeout: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MaxSpindownTimeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

const val PPM_FIRMWARE_ACPI1C2: UInt = 0x1u

const val PPM_FIRMWARE_ACPI1C3: UInt = 0x2u

const val PPM_FIRMWARE_ACPI1TSTATES: UInt = 0x4u

const val PPM_FIRMWARE_CST: UInt = 0x8u

const val PPM_FIRMWARE_CSD: UInt = 0x10u

const val PPM_FIRMWARE_PCT: UInt = 0x20u

const val PPM_FIRMWARE_PSS: UInt = 0x40u

const val PPM_FIRMWARE_XPSS: UInt = 0x80u

const val PPM_FIRMWARE_PPC: UInt = 0x100u

const val PPM_FIRMWARE_PSD: UInt = 0x200u

const val PPM_FIRMWARE_PTC: UInt = 0x400u

const val PPM_FIRMWARE_TSS: UInt = 0x800u

const val PPM_FIRMWARE_TPC: UInt = 0x1000u

const val PPM_FIRMWARE_TSD: UInt = 0x2000u

const val PPM_FIRMWARE_PCCH: UInt = 0x4000u

const val PPM_FIRMWARE_PCCP: UInt = 0x8000u

const val PPM_FIRMWARE_OSC: UInt = 0x10000u

const val PPM_FIRMWARE_PDC: UInt = 0x20000u

const val PPM_FIRMWARE_CPC: UInt = 0x40000u

const val PPM_FIRMWARE_LPI: UInt = 0x80000u

const val PPM_PERFORMANCE_IMPLEMENTATION_NONE: UInt = 0x0u

const val PPM_PERFORMANCE_IMPLEMENTATION_PSTATES: UInt = 0x1u

const val PPM_PERFORMANCE_IMPLEMENTATION_PCCV1: UInt = 0x2u

const val PPM_PERFORMANCE_IMPLEMENTATION_CPPC: UInt = 0x3u

const val PPM_PERFORMANCE_IMPLEMENTATION_PEP: UInt = 0x4u

const val PPM_IDLE_IMPLEMENTATION_NONE: UInt = 0x0u

const val PPM_IDLE_IMPLEMENTATION_CSTATES: UInt = 0x1u

const val PPM_IDLE_IMPLEMENTATION_PEP: UInt = 0x2u

const val PPM_IDLE_IMPLEMENTATION_MICROPEP: UInt = 0x3u

const val PPM_IDLE_IMPLEMENTATION_LPISTATES: UInt = 0x4u

val PPM_PERFSTATE_CHANGE_GUID: CValue<GUID> get() = guidOf(0xa5b32dddu, 0x7f39u, 0x4abcu, 0xb892900e43b59ebbuL)

val PPM_PERFSTATE_DOMAIN_CHANGE_GUID: CValue<GUID> get() = guidOf(0x995e6b7fu, 0xd653u, 0x497au, 0xb97836a30c29bf01uL)

val PPM_IDLESTATE_CHANGE_GUID: CValue<GUID> get() = guidOf(0x4838fe4fu, 0xf71cu, 0x4e51u, 0x9ecc8430a7ac4c6cuL)

val PPM_PERFSTATES_DATA_GUID: CValue<GUID> get() = guidOf(0x5708cc20u, 0x7d40u, 0x4bf4u, 0xb4aa2b01338d0126uL)

val PPM_IDLESTATES_DATA_GUID: CValue<GUID> get() = guidOf(0xba138e10u, 0xe250u, 0x4ad7u, 0x8616cf1a7ad410e7uL)

val PPM_IDLE_ACCOUNTING_GUID: CValue<GUID> get() = guidOf(0xe2a26f78u, 0xae07u, 0x4ee0u, 0xa30fce54f55a94cduL)

val PPM_IDLE_ACCOUNTING_EX_GUID: CValue<GUID> get() = guidOf(0xd67abd39u, 0x81f8u, 0x4a5eu, 0x815272e31ec912eeuL)

val PPM_THERMALCONSTRAINT_GUID: CValue<GUID> get() = guidOf(0xa852c2c8u, 0x1a4cu, 0x423bu, 0x8c2cf30d82931a88uL)

val PPM_PERFMON_PERFSTATE_GUID: CValue<GUID> get() = guidOf(0x7fd18652u, 0xcfeu, 0x40d2u, 0xb0a10b066a87759euL)

val PPM_THERMAL_POLICY_CHANGE_GUID: CValue<GUID> get() = guidOf(0x48f377b8u, 0x6880u, 0x4c7bu, 0x8bdc380176c6654duL)

val PROCESSOR_NUMBER_PKEY: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x5724c81du, 0xd5afu, 0x4c1fu, 0xa103a06e28f204c6uL).place(fmtid.ptr)
    pid = 0x1u
}

val GUID_DEVICE_BATTERY: CValue<GUID> get() = guidOf(0x72631e54u, 0x78a4u, 0x11d0u, 0xbcf700aa00b7b32auL)

val GUID_DEVICE_APPLICATIONLAUNCH_BUTTON: CValue<GUID> get() = guidOf(0x629758eeu, 0x986eu, 0x4d9eu, 0x8e47de27f8ab054duL)

val GUID_DEVICE_SYS_BUTTON: CValue<GUID> get() = guidOf(0x4afa3d53u, 0x74a7u, 0x11d0u, 0xbe5e00a0c9062857uL)

val GUID_DEVICE_LID: CValue<GUID> get() = guidOf(0x4afa3d52u, 0x74a7u, 0x11d0u, 0xbe5e00a0c9062857uL)

val GUID_DEVICE_THERMAL_ZONE: CValue<GUID> get() = guidOf(0x4afa3d51u, 0x74a7u, 0x11d0u, 0xbe5e00a0c9062857uL)

val GUID_DEVICE_FAN: CValue<GUID> get() = guidOf(0x5ecd13du, 0x81dau, 0x4a2au, 0x8a4c524f23dd4dc9uL)

val GUID_DEVICE_PROCESSOR: CValue<GUID> get() = guidOf(0x97fadb10u, 0x4e33u, 0x40aeu, 0x359c8bef029dbdd0uL)

val GUID_DEVICE_MEMORY: CValue<GUID> get() = guidOf(0x3fd0f03du, 0x92e0u, 0x45fbu, 0xb75c5ed8ffb01021uL)

val GUID_DEVICE_ACPI_TIME: CValue<GUID> get() = guidOf(0x97f99bf6u, 0x4497u, 0x4f18u, 0xbb224b9fb2fbef9cuL)

val GUID_DEVICE_MESSAGE_INDICATOR: CValue<GUID> get() = guidOf(0xcd48a365u, 0xfa94u, 0x4ce2u, 0xa232a1b764e5d8b4uL)

val GUID_DEVICE_POWER_ADAPTER: CValue<GUID> get() = guidOf(0xf76c6c62u, 0x7deau, 0x43cdu, 0x8689d9a4af3d8557uL)

val GUID_CLASS_INPUT: CValue<GUID> get() = guidOf(0x4d1e55b2u, 0xf16fu, 0x11cfu, 0x88cb001111000030uL)

val GUID_DEVINTERFACE_THERMAL_COOLING: CValue<GUID> get() = guidOf(0xdbe4373du, 0x3c81u, 0x40cbu, 0xace4e0e5d05f0c9fuL)

val GUID_DEVINTERFACE_THERMAL_MANAGER: CValue<GUID> get() = guidOf(0x927ec093u, 0x69a4u, 0x4bc0u, 0xbd02711664714463uL)

val GUID_DEVINTERFACE_POWER_LIMIT: CValue<GUID> get() = guidOf(0x8f366301u, 0x91eu, 0x4056u, 0xb92f958b27625fceuL)

val GUID_DEVINTERFACE_TEMPERATURE_SENSOR: CValue<GUID> get() = guidOf(0x2a6c8538u, 0x7895u, 0x4d56u, 0x8567795d3844858auL)

val GUID_DEVINTERFACE_CUSTOMIZED_IO: CValue<GUID> get() = guidOf(0x2ed8544au, 0x8eefu, 0x4033u, 0xb2a004aaa507cecbuL)

const val BATTERY_UNKNOWN_CAPACITY: UInt = 0xffffffffu

const val UNKNOWN_CAPACITY: UInt = 0xffffffffu

const val BATTERY_SYSTEM_BATTERY: UInt = 0x80000000u

const val BATTERY_CAPACITY_RELATIVE: UInt = 0x40000000u

const val BATTERY_IS_SHORT_TERM: UInt = 0x20000000u

const val BATTERY_SEALED: UInt = 0x10000000u

const val BATTERY_SET_CHARGE_SUPPORTED: UInt = 0x1u

const val BATTERY_SET_DISCHARGE_SUPPORTED: UInt = 0x2u

const val BATTERY_SET_CHARGINGSOURCE_SUPPORTED: UInt = 0x4u

const val BATTERY_SET_CHARGER_ID_SUPPORTED: UInt = 0x8u

const val BATTERY_TEST_EXEMPT: UInt = 0x10u

const val BATTERY_UNKNOWN_TIME: UInt = 0xffffffffu

const val BATTERY_UNKNOWN_CURRENT: UInt = 0xffffffffu

const val UNKNOWN_CURRENT: UInt = 0xffffffffu

const val BATTERY_USB_CHARGER_STATUS_FN_DEFAULT_USB: UInt = 0x1u

const val BATTERY_USB_CHARGER_STATUS_UCM_PD: UInt = 0x2u

const val BATTERY_UNKNOWN_VOLTAGE: UInt = 0xffffffffu

const val BATTERY_UNKNOWN_RATE: UInt = 0x80000000u

const val UNKNOWN_RATE: UInt = 0x80000000u

const val UNKNOWN_VOLTAGE: UInt = 0xffffffffu

const val BATTERY_POWER_ON_LINE: UInt = 0x1u

const val BATTERY_DISCHARGING: UInt = 0x2u

const val BATTERY_CHARGING: UInt = 0x4u

const val BATTERY_CRITICAL: UInt = 0x8u

const val MAX_BATTERY_STRING_SIZE: UInt = 0x80u

const val IOCTL_BATTERY_QUERY_TAG: UInt = 0x294040u

const val IOCTL_BATTERY_QUERY_INFORMATION: UInt = 0x294044u

const val IOCTL_BATTERY_SET_INFORMATION: UInt = 0x298048u

const val IOCTL_BATTERY_QUERY_STATUS: UInt = 0x29404cu

const val IOCTL_BATTERY_CHARGING_SOURCE_CHANGE: UInt = 0x294050u

const val BATTERY_TAG_INVALID: UInt = 0x0u

const val IOCTL_QUERY_CUSTOMIZED_IO_CAPABILITIES: UInt = 0x294280u

const val IOCTL_QUERY_CUSTOMIZED_INPUT_FROM_PLATFORM: UInt = 0x294284u

const val IOCTL_SEND_CUSTOMIZED_OUTPUT_TO_PLATFORM: UInt = 0x298288u

const val MAX_ACTIVE_COOLING_LEVELS: UInt = 0xau

const val ACTIVE_COOLING: UInt = 0x0u

const val PASSIVE_COOLING: UInt = 0x1u

const val THERMAL_WAIT_READ_TIMEOUT_IMMEDIATE: UInt = 0x0u

const val THERMAL_WAIT_READ_TIMEOUT_NONE: UInt = 0xffffffffu

const val TZ_ACTIVATION_REASON_THERMAL: UInt = 0x1u

const val TZ_ACTIVATION_REASON_CURRENT: UInt = 0x2u

const val THERMAL_POLICY_VERSION_1: UInt = 0x1u

const val THERMAL_POLICY_VERSION_2: UInt = 0x2u

const val IOCTL_THERMAL_QUERY_INFORMATION: UInt = 0x294080u

const val IOCTL_THERMAL_SET_COOLING_POLICY: UInt = 0x298084u

const val IOCTL_RUN_ACTIVE_COOLING_METHOD: UInt = 0x298088u

const val IOCTL_THERMAL_SET_PASSIVE_LIMIT: UInt = 0x29808cu

const val IOCTL_THERMAL_READ_TEMPERATURE: UInt = 0x294090u

const val IOCTL_THERMAL_READ_POLICY: UInt = 0x294094u

const val IOCTL_QUERY_LID: UInt = 0x2940c0u

const val IOCTL_NOTIFY_SWITCH_EVENT: UInt = 0x294100u

const val IOCTL_GET_SYS_BUTTON_CAPS: UInt = 0x294140u

const val IOCTL_GET_SYS_BUTTON_EVENT: UInt = 0x294144u

const val SYS_BUTTON_POWER: UInt = 0x1u

const val SYS_BUTTON_SLEEP: UInt = 0x2u

const val SYS_BUTTON_LID: UInt = 0x4u

const val SYS_BUTTON_WAKE: UInt = 0x80000000u

const val SYS_BUTTON_LID_STATE_MASK: UInt = 0x30000u

const val SYS_BUTTON_LID_OPEN: UInt = 0x10000u

const val SYS_BUTTON_LID_CLOSED: UInt = 0x20000u

const val SYS_BUTTON_LID_INITIAL: UInt = 0x40000u

const val SYS_BUTTON_LID_CHANGED: UInt = 0x80000u

const val IOCTL_GET_PROCESSOR_OBJ_INFO: UInt = 0x294180u

const val THERMAL_COOLING_INTERFACE_VERSION: UInt = 0x1u

const val THERMAL_DEVICE_INTERFACE_VERSION: UInt = 0x1u

const val POWER_LIMIT_INTERFACE_VERSION: UInt = 0x1u

const val IOCTL_SET_SYS_MESSAGE_INDICATOR: UInt = 0x2981c0u

const val IOCTL_SET_WAKE_ALARM_VALUE: UInt = 0x298200u

const val IOCTL_SET_WAKE_ALARM_POLICY: UInt = 0x298204u

const val IOCTL_GET_WAKE_ALARM_VALUE: UInt = 0x29c208u

const val IOCTL_GET_WAKE_ALARM_POLICY: UInt = 0x29c20cu

const val ACPI_TIME_ADJUST_DAYLIGHT: UInt = 0x1u

const val ACPI_TIME_IN_DAYLIGHT: UInt = 0x2u

const val ACPI_TIME_ZONE_UNKNOWN: UInt = 0x7ffu

const val IOCTL_ACPI_GET_REAL_TIME: UInt = 0x294210u

const val IOCTL_ACPI_SET_REAL_TIME: UInt = 0x298214u

const val IOCTL_GET_WAKE_ALARM_SYSTEM_POWERSTATE: UInt = 0x294218u

const val IOCTL_GET_ACPI_TIME_AND_ALARM_CAPABILITIES: UInt = 0x29421cu

val BATTERY_STATUS_WMI_GUID: CValue<GUID> get() = guidOf(0xfc4670d1u, 0xebbfu, 0x416eu, 0x87ce374a4ebc111auL)

val BATTERY_RUNTIME_WMI_GUID: CValue<GUID> get() = guidOf(0x535a3767u, 0x1ac2u, 0x49bcu, 0xa0773f7a02e40aecuL)

val BATTERY_TEMPERATURE_WMI_GUID: CValue<GUID> get() = guidOf(0x1a52a14du, 0xadceu, 0x4a44u, 0x9a3ec8d8f15ff2c2uL)

val BATTERY_FULL_CHARGED_CAPACITY_WMI_GUID: CValue<GUID> get() = guidOf(0x40b40565u, 0x96f7u, 0x4435u, 0x869497e0e4395905uL)

val BATTERY_CYCLE_COUNT_WMI_GUID: CValue<GUID> get() = guidOf(0xef98db24u, 0x14u, 0x4c25u, 0xa50bc724ae5cd371uL)

val BATTERY_STATIC_DATA_WMI_GUID: CValue<GUID> get() = guidOf(0x5e1e463u, 0xe4e2u, 0x4ea9u, 0x80cb9bd4b3ca0655uL)

val BATTERY_STATUS_CHANGE_WMI_GUID: CValue<GUID> get() = guidOf(0xcddfa0c3u, 0x7c5bu, 0x4e43u, 0xa034059fa5b84364uL)

val BATTERY_TAG_CHANGE_WMI_GUID: CValue<GUID> get() = guidOf(0x5e1f6e19u, 0x8786u, 0x4d23u, 0x94fc9e746bd5d888uL)

const val BATTERY_NOTIFY_VERSION_1: UInt = 0x1u

const val BATTERY_NOTIFY_VERSION_2: UInt = 0x2u

const val CHARGE_REQUIREMENT_MAX_POWER_SOURCE_TYPES: UInt = 0x2u

const val BATTERY_MINIPORT_UPDATE_DATA_VER_1: UInt = 0x1u

const val BATTERY_MINIPORT_UPDATE_DATA_VER_2: UInt = 0x2u

const val BATTERY_CLASS_MAJOR_VERSION: UInt = 0x1u

const val BATTERY_CLASS_MINOR_VERSION: UInt = 0x0u

const val BATTERY_CLASS_MINOR_VERSION_1: UInt = 0x1u

const val BATTERY_CLASS_MINOR_VERSION_2: UInt = 0x2u

const val ADAPTER_CLASS_MAJOR_VERSION: UInt = 0x1u

const val ADAPTER_CLASS_MINOR_VERSION: UInt = 0x0u

val GUID_DEVICE_ENERGY_METER: CValue<GUID> get() = guidOf(0x45bd8344u, 0x7ed6u, 0x49cfu, 0xa440c276c933b053uL)

const val IOCTL_EMI_GET_VERSION: UInt = 0x224000u

const val IOCTL_EMI_GET_METADATA_SIZE: UInt = 0x224004u

const val IOCTL_EMI_GET_METADATA: UInt = 0x224008u

const val IOCTL_EMI_GET_MEASUREMENT: UInt = 0x22400cu

const val EMI_NAME_MAX: UInt = 0x10u

const val EMI_VERSION_V1: UInt = 0x1u

const val EMI_VERSION_V2: UInt = 0x2u

const val EFFECTIVE_POWER_MODE_V1: UInt = 0x1u

const val EFFECTIVE_POWER_MODE_V2: UInt = 0x2u

const val EnableSysTrayBatteryMeter: UInt = 0x1u

const val EnableMultiBatteryDisplay: UInt = 0x2u

const val EnablePasswordLogon: UInt = 0x4u

const val EnableWakeOnRing: UInt = 0x8u

const val EnableVideoDimDisplay: UInt = 0x10u

const val POWER_ATTRIBUTE_HIDE: UInt = 0x1u

const val POWER_ATTRIBUTE_SHOW_AOAC: UInt = 0x2u

const val DEVICEPOWER_HARDWAREID: UInt = 0x80000000u

const val DEVICEPOWER_AND_OPERATION: UInt = 0x40000000u

const val DEVICEPOWER_FILTER_DEVICES_PRESENT: UInt = 0x20000000u

const val DEVICEPOWER_FILTER_HARDWARE: UInt = 0x10000000u

const val DEVICEPOWER_FILTER_WAKEENABLED: UInt = 0x8000000u

const val DEVICEPOWER_FILTER_WAKEPROGRAMMABLE: UInt = 0x4000000u

const val DEVICEPOWER_FILTER_ON_NAME: UInt = 0x2000000u

const val DEVICEPOWER_SET_WAKEENABLED: UInt = 0x1u

const val DEVICEPOWER_CLEAR_WAKEENABLED: UInt = 0x2u

const val THERMAL_EVENT_VERSION: UInt = 0x1u

fun CallNtPowerInformation(InformationLevel: Int, InputBuffer: CPointer<*>?, InputBufferLength: UInt, OutputBuffer: CPointer<*>?, OutputBufferLength: UInt): Int = proc(procs, 0, "POWRPROF.dll", "CallNtPowerInformation").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(InformationLevel, address(InputBuffer), InputBufferLength.toInt(), address(OutputBuffer), OutputBufferLength.toInt())

fun CallNtPowerInformation(InformationLevel: Int, InputBuffer: CValuesRef<*>?, InputBufferLength: UInt, OutputBuffer: CValuesRef<*>?, OutputBufferLength: UInt): Int = memScoped { CallNtPowerInformation(InformationLevel, InputBuffer?.getPointer(this), InputBufferLength, OutputBuffer?.getPointer(this), OutputBufferLength) }

fun GetPwrCapabilities(lpspc: CPointer<*>?): UByte = proc(procs, 1, "POWRPROF.dll", "GetPwrCapabilities").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpspc)).toUByte()

fun GetPwrCapabilities(lpspc: CValuesRef<*>?): UByte = memScoped { GetPwrCapabilities(lpspc?.getPointer(this)) }

fun PowerDeterminePlatformRoleEx(Version: UInt): Int = proc(procs, 2, "POWRPROF.dll", "PowerDeterminePlatformRoleEx").toCPointer<CFunction<(Int) -> Int>>()!!(Version.toInt())

fun PowerRegisterSuspendResumeNotification(Flags: UInt, Recipient: CPointer<*>?, RegistrationHandle: CPointer<*>?): UInt = proc(procs, 3, "POWRPROF.dll", "PowerRegisterSuspendResumeNotification").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(Recipient), address(RegistrationHandle)).toUInt()

fun PowerRegisterSuspendResumeNotification(Flags: UInt, Recipient: CValuesRef<*>?, RegistrationHandle: CValuesRef<*>?): UInt = memScoped { PowerRegisterSuspendResumeNotification(Flags, Recipient?.getPointer(this), RegistrationHandle?.getPointer(this)) }

fun PowerUnregisterSuspendResumeNotification(RegistrationHandle: Long): UInt = proc(procs, 4, "POWRPROF.dll", "PowerUnregisterSuspendResumeNotification").toCPointer<CFunction<(Long) -> Int>>()!!(RegistrationHandle).toUInt()

fun PowerReadACValue(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Type: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 5, "POWRPROF.dll", "PowerReadACValue").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Type), address(Buffer), address(BufferSize)).toUInt()

fun PowerReadACValue(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Type: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { PowerReadACValue(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Type?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun PowerReadDCValue(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Type: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 6, "POWRPROF.dll", "PowerReadDCValue").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Type), address(Buffer), address(BufferSize)).toUInt()

fun PowerReadDCValue(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Type: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { PowerReadDCValue(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Type?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun PowerWriteACValueIndex(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, AcValueIndex: UInt): UInt = proc(procs, 7, "POWRPROF.dll", "PowerWriteACValueIndex").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), AcValueIndex.toInt()).toUInt()

fun PowerWriteACValueIndex(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, AcValueIndex: UInt): UInt = memScoped { PowerWriteACValueIndex(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), AcValueIndex) }

fun PowerWriteDCValueIndex(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, DcValueIndex: UInt): UInt = proc(procs, 8, "POWRPROF.dll", "PowerWriteDCValueIndex").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), DcValueIndex.toInt()).toUInt()

fun PowerWriteDCValueIndex(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, DcValueIndex: UInt): UInt = memScoped { PowerWriteDCValueIndex(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), DcValueIndex) }

fun PowerGetActiveScheme(UserRootPowerKey: CPointer<*>?, ActivePolicyGuid: CPointer<*>?): UInt = proc(procs, 9, "POWRPROF.dll", "PowerGetActiveScheme").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(UserRootPowerKey), address(ActivePolicyGuid)).toUInt()

fun PowerGetActiveScheme(UserRootPowerKey: CValuesRef<*>?, ActivePolicyGuid: CValuesRef<*>?): UInt = memScoped { PowerGetActiveScheme(UserRootPowerKey?.getPointer(this), ActivePolicyGuid?.getPointer(this)) }

fun PowerSetActiveScheme(UserRootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?): UInt = proc(procs, 10, "POWRPROF.dll", "PowerSetActiveScheme").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(UserRootPowerKey), address(SchemeGuid)).toUInt()

fun PowerSetActiveScheme(UserRootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?): UInt = memScoped { PowerSetActiveScheme(UserRootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this)) }

fun PowerSettingRegisterNotification(SettingGuid: CPointer<*>?, Flags: UInt, Recipient: CPointer<*>?, RegistrationHandle: CPointer<*>?): UInt = proc(procs, 11, "POWRPROF.dll", "PowerSettingRegisterNotification").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(SettingGuid), Flags.toInt(), address(Recipient), address(RegistrationHandle)).toUInt()

fun PowerSettingRegisterNotification(SettingGuid: CValuesRef<*>?, Flags: UInt, Recipient: CValuesRef<*>?, RegistrationHandle: CValuesRef<*>?): UInt = memScoped { PowerSettingRegisterNotification(SettingGuid?.getPointer(this), Flags, Recipient?.getPointer(this), RegistrationHandle?.getPointer(this)) }

fun PowerSettingUnregisterNotification(RegistrationHandle: Long): UInt = proc(procs, 12, "POWRPROF.dll", "PowerSettingUnregisterNotification").toCPointer<CFunction<(Long) -> Int>>()!!(RegistrationHandle).toUInt()

fun PowerRegisterForEffectivePowerModeNotifications(Version: UInt, Callback: CPointer<*>?, Context: CPointer<*>?, RegistrationHandle: CPointer<*>?): Int = proc(procs, 13, "POWRPROF.dll", "PowerRegisterForEffectivePowerModeNotifications").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(Version.toInt(), address(Callback), address(Context), address(RegistrationHandle))

fun PowerRegisterForEffectivePowerModeNotifications(Version: UInt, Callback: CValuesRef<*>?, Context: CValuesRef<*>?, RegistrationHandle: CValuesRef<*>?): Int = memScoped { PowerRegisterForEffectivePowerModeNotifications(Version, Callback?.getPointer(this), Context?.getPointer(this), RegistrationHandle?.getPointer(this)) }

fun PowerUnregisterFromEffectivePowerModeNotifications(RegistrationHandle: CPointer<*>?): Int = proc(procs, 14, "POWRPROF.dll", "PowerUnregisterFromEffectivePowerModeNotifications").toCPointer<CFunction<(Long) -> Int>>()!!(address(RegistrationHandle))

fun PowerUnregisterFromEffectivePowerModeNotifications(RegistrationHandle: CValuesRef<*>?): Int = memScoped { PowerUnregisterFromEffectivePowerModeNotifications(RegistrationHandle?.getPointer(this)) }

fun GetPwrDiskSpindownRange(puiMax: CPointer<*>?, puiMin: CPointer<*>?): UByte = proc(procs, 15, "POWRPROF.dll", "GetPwrDiskSpindownRange").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(puiMax), address(puiMin)).toUByte()

fun GetPwrDiskSpindownRange(puiMax: CValuesRef<*>?, puiMin: CValuesRef<*>?): UByte = memScoped { GetPwrDiskSpindownRange(puiMax?.getPointer(this), puiMin?.getPointer(this)) }

fun EnumPwrSchemes(lpfn: CPointer<*>?, lParam: Long): UByte = proc(procs, 16, "POWRPROF.dll", "EnumPwrSchemes").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpfn), lParam).toUByte()

fun EnumPwrSchemes(lpfn: CValuesRef<*>?, lParam: Long): UByte = memScoped { EnumPwrSchemes(lpfn?.getPointer(this), lParam) }

fun ReadGlobalPwrPolicy(pGlobalPowerPolicy: CPointer<*>?): UByte = proc(procs, 17, "POWRPROF.dll", "ReadGlobalPwrPolicy").toCPointer<CFunction<(Long) -> Int>>()!!(address(pGlobalPowerPolicy)).toUByte()

fun ReadGlobalPwrPolicy(pGlobalPowerPolicy: CValuesRef<*>?): UByte = memScoped { ReadGlobalPwrPolicy(pGlobalPowerPolicy?.getPointer(this)) }

fun ReadPwrScheme(uiID: UInt, pPowerPolicy: CPointer<*>?): UByte = proc(procs, 18, "POWRPROF.dll", "ReadPwrScheme").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiID.toInt(), address(pPowerPolicy)).toUByte()

fun ReadPwrScheme(uiID: UInt, pPowerPolicy: CValuesRef<*>?): UByte = memScoped { ReadPwrScheme(uiID, pPowerPolicy?.getPointer(this)) }

fun WritePwrScheme(puiID: CPointer<*>?, lpszSchemeName: CPointer<*>?, lpszDescription: CPointer<*>?, lpScheme: CPointer<*>?): UByte = proc(procs, 19, "POWRPROF.dll", "WritePwrScheme").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(puiID), address(lpszSchemeName), address(lpszDescription), address(lpScheme)).toUByte()

fun WritePwrScheme(puiID: CValuesRef<*>?, lpszSchemeName: CValuesRef<*>?, lpszDescription: CValuesRef<*>?, lpScheme: CValuesRef<*>?): UByte = memScoped { WritePwrScheme(puiID?.getPointer(this), lpszSchemeName?.getPointer(this), lpszDescription?.getPointer(this), lpScheme?.getPointer(this)) }

fun WriteGlobalPwrPolicy(pGlobalPowerPolicy: CPointer<*>?): UByte = proc(procs, 20, "POWRPROF.dll", "WriteGlobalPwrPolicy").toCPointer<CFunction<(Long) -> Int>>()!!(address(pGlobalPowerPolicy)).toUByte()

fun WriteGlobalPwrPolicy(pGlobalPowerPolicy: CValuesRef<*>?): UByte = memScoped { WriteGlobalPwrPolicy(pGlobalPowerPolicy?.getPointer(this)) }

fun DeletePwrScheme(uiID: UInt): UByte = proc(procs, 21, "POWRPROF.dll", "DeletePwrScheme").toCPointer<CFunction<(Int) -> Int>>()!!(uiID.toInt()).toUByte()

fun GetActivePwrScheme(puiID: CPointer<*>?): UByte = proc(procs, 22, "POWRPROF.dll", "GetActivePwrScheme").toCPointer<CFunction<(Long) -> Int>>()!!(address(puiID)).toUByte()

fun GetActivePwrScheme(puiID: CValuesRef<*>?): UByte = memScoped { GetActivePwrScheme(puiID?.getPointer(this)) }

fun SetActivePwrScheme(uiID: UInt, pGlobalPowerPolicy: CPointer<*>?, pPowerPolicy: CPointer<*>?): UByte = proc(procs, 23, "POWRPROF.dll", "SetActivePwrScheme").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(uiID.toInt(), address(pGlobalPowerPolicy), address(pPowerPolicy)).toUByte()

fun SetActivePwrScheme(uiID: UInt, pGlobalPowerPolicy: CValuesRef<*>?, pPowerPolicy: CValuesRef<*>?): UByte = memScoped { SetActivePwrScheme(uiID, pGlobalPowerPolicy?.getPointer(this), pPowerPolicy?.getPointer(this)) }

fun IsPwrSuspendAllowed(): UByte = proc(procs, 24, "POWRPROF.dll", "IsPwrSuspendAllowed").toCPointer<CFunction<() -> Int>>()!!().toUByte()

fun IsPwrHibernateAllowed(): UByte = proc(procs, 25, "POWRPROF.dll", "IsPwrHibernateAllowed").toCPointer<CFunction<() -> Int>>()!!().toUByte()

fun IsPwrShutdownAllowed(): UByte = proc(procs, 26, "POWRPROF.dll", "IsPwrShutdownAllowed").toCPointer<CFunction<() -> Int>>()!!().toUByte()

fun IsAdminOverrideActive(papp: CPointer<*>?): UByte = proc(procs, 27, "POWRPROF.dll", "IsAdminOverrideActive").toCPointer<CFunction<(Long) -> Int>>()!!(address(papp)).toUByte()

fun IsAdminOverrideActive(papp: CValuesRef<*>?): UByte = memScoped { IsAdminOverrideActive(papp?.getPointer(this)) }

fun SetSuspendState(bHibernate: UByte, bForce: UByte, bWakeupEventsDisabled: UByte): UByte = proc(procs, 28, "POWRPROF.dll", "SetSuspendState").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(bHibernate.toInt(), bForce.toInt(), bWakeupEventsDisabled.toInt()).toUByte()

fun GetCurrentPowerPolicies(pGlobalPowerPolicy: CPointer<*>?, pPowerPolicy: CPointer<*>?): UByte = proc(procs, 29, "POWRPROF.dll", "GetCurrentPowerPolicies").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pGlobalPowerPolicy), address(pPowerPolicy)).toUByte()

fun GetCurrentPowerPolicies(pGlobalPowerPolicy: CValuesRef<*>?, pPowerPolicy: CValuesRef<*>?): UByte = memScoped { GetCurrentPowerPolicies(pGlobalPowerPolicy?.getPointer(this), pPowerPolicy?.getPointer(this)) }

fun CanUserWritePwrScheme(): UByte = proc(procs, 30, "POWRPROF.dll", "CanUserWritePwrScheme").toCPointer<CFunction<() -> Int>>()!!().toUByte()

fun ReadProcessorPwrScheme(uiID: UInt, pMachineProcessorPowerPolicy: CPointer<*>?): UByte = proc(procs, 31, "POWRPROF.dll", "ReadProcessorPwrScheme").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiID.toInt(), address(pMachineProcessorPowerPolicy)).toUByte()

fun ReadProcessorPwrScheme(uiID: UInt, pMachineProcessorPowerPolicy: CValuesRef<*>?): UByte = memScoped { ReadProcessorPwrScheme(uiID, pMachineProcessorPowerPolicy?.getPointer(this)) }

fun WriteProcessorPwrScheme(uiID: UInt, pMachineProcessorPowerPolicy: CPointer<*>?): UByte = proc(procs, 32, "POWRPROF.dll", "WriteProcessorPwrScheme").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uiID.toInt(), address(pMachineProcessorPowerPolicy)).toUByte()

fun WriteProcessorPwrScheme(uiID: UInt, pMachineProcessorPowerPolicy: CValuesRef<*>?): UByte = memScoped { WriteProcessorPwrScheme(uiID, pMachineProcessorPowerPolicy?.getPointer(this)) }

fun ValidatePowerPolicies(pGlobalPowerPolicy: CPointer<*>?, pPowerPolicy: CPointer<*>?): UByte = proc(procs, 33, "POWRPROF.dll", "ValidatePowerPolicies").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pGlobalPowerPolicy), address(pPowerPolicy)).toUByte()

fun ValidatePowerPolicies(pGlobalPowerPolicy: CValuesRef<*>?, pPowerPolicy: CValuesRef<*>?): UByte = memScoped { ValidatePowerPolicies(pGlobalPowerPolicy?.getPointer(this), pPowerPolicy?.getPointer(this)) }

fun PowerIsSettingRangeDefined(SubKeyGuid: CPointer<*>?, SettingGuid: CPointer<*>?): UByte = proc(procs, 34, "POWRPROF.dll", "PowerIsSettingRangeDefined").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SubKeyGuid), address(SettingGuid)).toUByte()

fun PowerIsSettingRangeDefined(SubKeyGuid: CValuesRef<*>?, SettingGuid: CValuesRef<*>?): UByte = memScoped { PowerIsSettingRangeDefined(SubKeyGuid?.getPointer(this), SettingGuid?.getPointer(this)) }

fun PowerSettingAccessCheckEx(AccessFlags: Int, PowerGuid: CPointer<*>?, AccessType: UInt): UInt = proc(procs, 35, "POWRPROF.dll", "PowerSettingAccessCheckEx").toCPointer<CFunction<(Int, Long, Int) -> Int>>()!!(AccessFlags, address(PowerGuid), AccessType.toInt()).toUInt()

fun PowerSettingAccessCheckEx(AccessFlags: Int, PowerGuid: CValuesRef<*>?, AccessType: UInt): UInt = memScoped { PowerSettingAccessCheckEx(AccessFlags, PowerGuid?.getPointer(this), AccessType) }

fun PowerSettingAccessCheck(AccessFlags: Int, PowerGuid: CPointer<*>?): UInt = proc(procs, 36, "POWRPROF.dll", "PowerSettingAccessCheck").toCPointer<CFunction<(Int, Long) -> Int>>()!!(AccessFlags, address(PowerGuid)).toUInt()

fun PowerSettingAccessCheck(AccessFlags: Int, PowerGuid: CValuesRef<*>?): UInt = memScoped { PowerSettingAccessCheck(AccessFlags, PowerGuid?.getPointer(this)) }

fun PowerGetUserConfiguredACPowerMode(PowerModeGuid: CPointer<*>?): UInt = proc(procs, 37, "POWRPROF.dll", "PowerGetUserConfiguredACPowerMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(PowerModeGuid)).toUInt()

fun PowerGetUserConfiguredACPowerMode(PowerModeGuid: CValuesRef<*>?): UInt = memScoped { PowerGetUserConfiguredACPowerMode(PowerModeGuid?.getPointer(this)) }

fun PowerGetUserConfiguredDCPowerMode(PowerModeGuid: CPointer<*>?): UInt = proc(procs, 38, "POWRPROF.dll", "PowerGetUserConfiguredDCPowerMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(PowerModeGuid)).toUInt()

fun PowerGetUserConfiguredDCPowerMode(PowerModeGuid: CValuesRef<*>?): UInt = memScoped { PowerGetUserConfiguredDCPowerMode(PowerModeGuid?.getPointer(this)) }

fun PowerSetUserConfiguredACPowerMode(PowerModeGuid: CPointer<*>?): UInt = proc(procs, 39, "POWRPROF.dll", "PowerSetUserConfiguredACPowerMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(PowerModeGuid)).toUInt()

fun PowerSetUserConfiguredACPowerMode(PowerModeGuid: CValuesRef<*>?): UInt = memScoped { PowerSetUserConfiguredACPowerMode(PowerModeGuid?.getPointer(this)) }

fun PowerSetUserConfiguredDCPowerMode(PowerModeGuid: CPointer<*>?): UInt = proc(procs, 40, "POWRPROF.dll", "PowerSetUserConfiguredDCPowerMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(PowerModeGuid)).toUInt()

fun PowerSetUserConfiguredDCPowerMode(PowerModeGuid: CValuesRef<*>?): UInt = memScoped { PowerSetUserConfiguredDCPowerMode(PowerModeGuid?.getPointer(this)) }

fun PowerReadACValueIndex(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, AcValueIndex: CPointer<*>?): UInt = proc(procs, 41, "POWRPROF.dll", "PowerReadACValueIndex").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(AcValueIndex)).toUInt()

fun PowerReadACValueIndex(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, AcValueIndex: CValuesRef<*>?): UInt = memScoped { PowerReadACValueIndex(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), AcValueIndex?.getPointer(this)) }

fun PowerReadDCValueIndex(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, DcValueIndex: CPointer<*>?): UInt = proc(procs, 42, "POWRPROF.dll", "PowerReadDCValueIndex").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(DcValueIndex)).toUInt()

fun PowerReadDCValueIndex(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, DcValueIndex: CValuesRef<*>?): UInt = memScoped { PowerReadDCValueIndex(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), DcValueIndex?.getPointer(this)) }

fun PowerReadFriendlyName(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 43, "POWRPROF.dll", "PowerReadFriendlyName").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Buffer), address(BufferSize)).toUInt()

fun PowerReadFriendlyName(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { PowerReadFriendlyName(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun PowerReadDescription(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 44, "POWRPROF.dll", "PowerReadDescription").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Buffer), address(BufferSize)).toUInt()

fun PowerReadDescription(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { PowerReadDescription(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun PowerReadPossibleValue(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Type: CPointer<*>?, PossibleSettingIndex: UInt, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 45, "POWRPROF.dll", "PowerReadPossibleValue").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Type), PossibleSettingIndex.toInt(), address(Buffer), address(BufferSize)).toUInt()

fun PowerReadPossibleValue(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Type: CValuesRef<*>?, PossibleSettingIndex: UInt, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { PowerReadPossibleValue(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Type?.getPointer(this), PossibleSettingIndex, Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun PowerReadPossibleFriendlyName(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, PossibleSettingIndex: UInt, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 46, "POWRPROF.dll", "PowerReadPossibleFriendlyName").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), PossibleSettingIndex.toInt(), address(Buffer), address(BufferSize)).toUInt()

fun PowerReadPossibleFriendlyName(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, PossibleSettingIndex: UInt, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { PowerReadPossibleFriendlyName(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), PossibleSettingIndex, Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun PowerReadPossibleDescription(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, PossibleSettingIndex: UInt, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 47, "POWRPROF.dll", "PowerReadPossibleDescription").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), PossibleSettingIndex.toInt(), address(Buffer), address(BufferSize)).toUInt()

fun PowerReadPossibleDescription(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, PossibleSettingIndex: UInt, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { PowerReadPossibleDescription(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), PossibleSettingIndex, Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun PowerReadValueMin(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, ValueMinimum: CPointer<*>?): UInt = proc(procs, 48, "POWRPROF.dll", "PowerReadValueMin").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(ValueMinimum)).toUInt()

fun PowerReadValueMin(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, ValueMinimum: CValuesRef<*>?): UInt = memScoped { PowerReadValueMin(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), ValueMinimum?.getPointer(this)) }

fun PowerReadValueMax(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, ValueMaximum: CPointer<*>?): UInt = proc(procs, 49, "POWRPROF.dll", "PowerReadValueMax").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(ValueMaximum)).toUInt()

fun PowerReadValueMax(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, ValueMaximum: CValuesRef<*>?): UInt = memScoped { PowerReadValueMax(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), ValueMaximum?.getPointer(this)) }

fun PowerReadValueIncrement(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, ValueIncrement: CPointer<*>?): UInt = proc(procs, 50, "POWRPROF.dll", "PowerReadValueIncrement").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(ValueIncrement)).toUInt()

fun PowerReadValueIncrement(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, ValueIncrement: CValuesRef<*>?): UInt = memScoped { PowerReadValueIncrement(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), ValueIncrement?.getPointer(this)) }

fun PowerReadValueUnitsSpecifier(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 51, "POWRPROF.dll", "PowerReadValueUnitsSpecifier").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Buffer), address(BufferSize)).toUInt()

fun PowerReadValueUnitsSpecifier(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { PowerReadValueUnitsSpecifier(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun PowerReadACDefaultIndex(RootPowerKey: CPointer<*>?, SchemePersonalityGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, AcDefaultIndex: CPointer<*>?): UInt = proc(procs, 52, "POWRPROF.dll", "PowerReadACDefaultIndex").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemePersonalityGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(AcDefaultIndex)).toUInt()

fun PowerReadACDefaultIndex(RootPowerKey: CValuesRef<*>?, SchemePersonalityGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, AcDefaultIndex: CValuesRef<*>?): UInt = memScoped { PowerReadACDefaultIndex(RootPowerKey?.getPointer(this), SchemePersonalityGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), AcDefaultIndex?.getPointer(this)) }

fun PowerReadDCDefaultIndex(RootPowerKey: CPointer<*>?, SchemePersonalityGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, DcDefaultIndex: CPointer<*>?): UInt = proc(procs, 53, "POWRPROF.dll", "PowerReadDCDefaultIndex").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemePersonalityGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(DcDefaultIndex)).toUInt()

fun PowerReadDCDefaultIndex(RootPowerKey: CValuesRef<*>?, SchemePersonalityGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, DcDefaultIndex: CValuesRef<*>?): UInt = memScoped { PowerReadDCDefaultIndex(RootPowerKey?.getPointer(this), SchemePersonalityGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), DcDefaultIndex?.getPointer(this)) }

fun PowerReadIconResourceSpecifier(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 54, "POWRPROF.dll", "PowerReadIconResourceSpecifier").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Buffer), address(BufferSize)).toUInt()

fun PowerReadIconResourceSpecifier(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { PowerReadIconResourceSpecifier(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun PowerReadSettingAttributes(SubGroupGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?): UInt = proc(procs, 55, "POWRPROF.dll", "PowerReadSettingAttributes").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SubGroupGuid), address(PowerSettingGuid)).toUInt()

fun PowerReadSettingAttributes(SubGroupGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?): UInt = memScoped { PowerReadSettingAttributes(SubGroupGuid?.getPointer(this), PowerSettingGuid?.getPointer(this)) }

fun PowerWriteFriendlyName(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: UInt): UInt = proc(procs, 56, "POWRPROF.dll", "PowerWriteFriendlyName").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Buffer), BufferSize.toInt()).toUInt()

fun PowerWriteFriendlyName(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { PowerWriteFriendlyName(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Buffer?.getPointer(this), BufferSize) }

fun PowerWriteDescription(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: UInt): UInt = proc(procs, 57, "POWRPROF.dll", "PowerWriteDescription").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Buffer), BufferSize.toInt()).toUInt()

fun PowerWriteDescription(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { PowerWriteDescription(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Buffer?.getPointer(this), BufferSize) }

fun PowerWritePossibleValue(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Type: UInt, PossibleSettingIndex: UInt, Buffer: CPointer<*>?, BufferSize: UInt): UInt = proc(procs, 58, "POWRPROF.dll", "PowerWritePossibleValue").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), Type.toInt(), PossibleSettingIndex.toInt(), address(Buffer), BufferSize.toInt()).toUInt()

fun PowerWritePossibleValue(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Type: UInt, PossibleSettingIndex: UInt, Buffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { PowerWritePossibleValue(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Type, PossibleSettingIndex, Buffer?.getPointer(this), BufferSize) }

fun PowerWritePossibleFriendlyName(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, PossibleSettingIndex: UInt, Buffer: CPointer<*>?, BufferSize: UInt): UInt = proc(procs, 59, "POWRPROF.dll", "PowerWritePossibleFriendlyName").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), PossibleSettingIndex.toInt(), address(Buffer), BufferSize.toInt()).toUInt()

fun PowerWritePossibleFriendlyName(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, PossibleSettingIndex: UInt, Buffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { PowerWritePossibleFriendlyName(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), PossibleSettingIndex, Buffer?.getPointer(this), BufferSize) }

fun PowerWritePossibleDescription(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, PossibleSettingIndex: UInt, Buffer: CPointer<*>?, BufferSize: UInt): UInt = proc(procs, 60, "POWRPROF.dll", "PowerWritePossibleDescription").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), PossibleSettingIndex.toInt(), address(Buffer), BufferSize.toInt()).toUInt()

fun PowerWritePossibleDescription(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, PossibleSettingIndex: UInt, Buffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { PowerWritePossibleDescription(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), PossibleSettingIndex, Buffer?.getPointer(this), BufferSize) }

fun PowerWriteValueMin(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, ValueMinimum: UInt): UInt = proc(procs, 61, "POWRPROF.dll", "PowerWriteValueMin").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), ValueMinimum.toInt()).toUInt()

fun PowerWriteValueMin(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, ValueMinimum: UInt): UInt = memScoped { PowerWriteValueMin(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), ValueMinimum) }

fun PowerWriteValueMax(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, ValueMaximum: UInt): UInt = proc(procs, 62, "POWRPROF.dll", "PowerWriteValueMax").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), ValueMaximum.toInt()).toUInt()

fun PowerWriteValueMax(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, ValueMaximum: UInt): UInt = memScoped { PowerWriteValueMax(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), ValueMaximum) }

fun PowerWriteValueIncrement(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, ValueIncrement: UInt): UInt = proc(procs, 63, "POWRPROF.dll", "PowerWriteValueIncrement").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), ValueIncrement.toInt()).toUInt()

fun PowerWriteValueIncrement(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, ValueIncrement: UInt): UInt = memScoped { PowerWriteValueIncrement(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), ValueIncrement) }

fun PowerWriteValueUnitsSpecifier(RootPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: UInt): UInt = proc(procs, 64, "POWRPROF.dll", "PowerWriteValueUnitsSpecifier").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Buffer), BufferSize.toInt()).toUInt()

fun PowerWriteValueUnitsSpecifier(RootPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { PowerWriteValueUnitsSpecifier(RootPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Buffer?.getPointer(this), BufferSize) }

fun PowerWriteACDefaultIndex(RootSystemPowerKey: CPointer<*>?, SchemePersonalityGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, DefaultAcIndex: UInt): UInt = proc(procs, 65, "POWRPROF.dll", "PowerWriteACDefaultIndex").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(RootSystemPowerKey), address(SchemePersonalityGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), DefaultAcIndex.toInt()).toUInt()

fun PowerWriteACDefaultIndex(RootSystemPowerKey: CValuesRef<*>?, SchemePersonalityGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, DefaultAcIndex: UInt): UInt = memScoped { PowerWriteACDefaultIndex(RootSystemPowerKey?.getPointer(this), SchemePersonalityGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), DefaultAcIndex) }

fun PowerWriteDCDefaultIndex(RootSystemPowerKey: CPointer<*>?, SchemePersonalityGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, DefaultDcIndex: UInt): UInt = proc(procs, 66, "POWRPROF.dll", "PowerWriteDCDefaultIndex").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(RootSystemPowerKey), address(SchemePersonalityGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), DefaultDcIndex.toInt()).toUInt()

fun PowerWriteDCDefaultIndex(RootSystemPowerKey: CValuesRef<*>?, SchemePersonalityGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, DefaultDcIndex: UInt): UInt = memScoped { PowerWriteDCDefaultIndex(RootSystemPowerKey?.getPointer(this), SchemePersonalityGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), DefaultDcIndex) }

fun PowerWriteIconResourceSpecifier(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Buffer: CPointer<*>?, BufferSize: UInt): UInt = proc(procs, 67, "POWRPROF.dll", "PowerWriteIconResourceSpecifier").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), address(Buffer), BufferSize.toInt()).toUInt()

fun PowerWriteIconResourceSpecifier(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Buffer: CValuesRef<*>?, BufferSize: UInt): UInt = memScoped { PowerWriteIconResourceSpecifier(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Buffer?.getPointer(this), BufferSize) }

fun PowerWriteSettingAttributes(SubGroupGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Attributes: UInt): UInt = proc(procs, 68, "POWRPROF.dll", "PowerWriteSettingAttributes").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(SubGroupGuid), address(PowerSettingGuid), Attributes.toInt()).toUInt()

fun PowerWriteSettingAttributes(SubGroupGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Attributes: UInt): UInt = memScoped { PowerWriteSettingAttributes(SubGroupGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), Attributes) }

fun PowerDuplicateScheme(RootPowerKey: CPointer<*>?, SourceSchemeGuid: CPointer<*>?, DestinationSchemeGuid: CPointer<*>?): UInt = proc(procs, 69, "POWRPROF.dll", "PowerDuplicateScheme").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SourceSchemeGuid), address(DestinationSchemeGuid)).toUInt()

fun PowerDuplicateScheme(RootPowerKey: CValuesRef<*>?, SourceSchemeGuid: CValuesRef<*>?, DestinationSchemeGuid: CValuesRef<*>?): UInt = memScoped { PowerDuplicateScheme(RootPowerKey?.getPointer(this), SourceSchemeGuid?.getPointer(this), DestinationSchemeGuid?.getPointer(this)) }

fun PowerImportPowerScheme(RootPowerKey: CPointer<*>?, ImportFileNamePath: CPointer<*>?, DestinationSchemeGuid: CPointer<*>?): UInt = proc(procs, 70, "POWRPROF.dll", "PowerImportPowerScheme").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(RootPowerKey), address(ImportFileNamePath), address(DestinationSchemeGuid)).toUInt()

fun PowerImportPowerScheme(RootPowerKey: CValuesRef<*>?, ImportFileNamePath: CValuesRef<*>?, DestinationSchemeGuid: CValuesRef<*>?): UInt = memScoped { PowerImportPowerScheme(RootPowerKey?.getPointer(this), ImportFileNamePath?.getPointer(this), DestinationSchemeGuid?.getPointer(this)) }

fun PowerDeleteScheme(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?): UInt = proc(procs, 71, "POWRPROF.dll", "PowerDeleteScheme").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid)).toUInt()

fun PowerDeleteScheme(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?): UInt = memScoped { PowerDeleteScheme(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this)) }

fun PowerRemovePowerSetting(PowerSettingSubKeyGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?): UInt = proc(procs, 72, "POWRPROF.dll", "PowerRemovePowerSetting").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(PowerSettingSubKeyGuid), address(PowerSettingGuid)).toUInt()

fun PowerRemovePowerSetting(PowerSettingSubKeyGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?): UInt = memScoped { PowerRemovePowerSetting(PowerSettingSubKeyGuid?.getPointer(this), PowerSettingGuid?.getPointer(this)) }

fun PowerCreateSetting(RootSystemPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?): UInt = proc(procs, 73, "POWRPROF.dll", "PowerCreateSetting").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(RootSystemPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid)).toUInt()

fun PowerCreateSetting(RootSystemPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?): UInt = memScoped { PowerCreateSetting(RootSystemPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this)) }

fun PowerCreatePossibleSetting(RootSystemPowerKey: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, PowerSettingGuid: CPointer<*>?, PossibleSettingIndex: UInt): UInt = proc(procs, 74, "POWRPROF.dll", "PowerCreatePossibleSetting").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(RootSystemPowerKey), address(SubGroupOfPowerSettingsGuid), address(PowerSettingGuid), PossibleSettingIndex.toInt()).toUInt()

fun PowerCreatePossibleSetting(RootSystemPowerKey: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, PossibleSettingIndex: UInt): UInt = memScoped { PowerCreatePossibleSetting(RootSystemPowerKey?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), PowerSettingGuid?.getPointer(this), PossibleSettingIndex) }

fun PowerEnumerate(RootPowerKey: CPointer<*>?, SchemeGuid: CPointer<*>?, SubGroupOfPowerSettingsGuid: CPointer<*>?, AccessFlags: Int, Index: UInt, Buffer: CPointer<*>?, BufferSize: CPointer<*>?): UInt = proc(procs, 75, "POWRPROF.dll", "PowerEnumerate").toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(RootPowerKey), address(SchemeGuid), address(SubGroupOfPowerSettingsGuid), AccessFlags, Index.toInt(), address(Buffer), address(BufferSize)).toUInt()

fun PowerEnumerate(RootPowerKey: CValuesRef<*>?, SchemeGuid: CValuesRef<*>?, SubGroupOfPowerSettingsGuid: CValuesRef<*>?, AccessFlags: Int, Index: UInt, Buffer: CValuesRef<*>?, BufferSize: CValuesRef<*>?): UInt = memScoped { PowerEnumerate(RootPowerKey?.getPointer(this), SchemeGuid?.getPointer(this), SubGroupOfPowerSettingsGuid?.getPointer(this), AccessFlags, Index, Buffer?.getPointer(this), BufferSize?.getPointer(this)) }

fun PowerOpenUserPowerKey(phUserPowerKey: CPointer<*>?, Access: UInt, OpenExisting: Int): UInt = proc(procs, 76, "POWRPROF.dll", "PowerOpenUserPowerKey").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(phUserPowerKey), Access.toInt(), OpenExisting).toUInt()

fun PowerOpenUserPowerKey(phUserPowerKey: CValuesRef<*>?, Access: UInt, OpenExisting: Int): UInt = memScoped { PowerOpenUserPowerKey(phUserPowerKey?.getPointer(this), Access, OpenExisting) }

fun PowerOpenSystemPowerKey(phSystemPowerKey: CPointer<*>?, Access: UInt, OpenExisting: Int): UInt = proc(procs, 77, "POWRPROF.dll", "PowerOpenSystemPowerKey").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(phSystemPowerKey), Access.toInt(), OpenExisting).toUInt()

fun PowerOpenSystemPowerKey(phSystemPowerKey: CValuesRef<*>?, Access: UInt, OpenExisting: Int): UInt = memScoped { PowerOpenSystemPowerKey(phSystemPowerKey?.getPointer(this), Access, OpenExisting) }

fun PowerCanRestoreIndividualDefaultPowerScheme(SchemeGuid: CPointer<*>?): UInt = proc(procs, 78, "POWRPROF.dll", "PowerCanRestoreIndividualDefaultPowerScheme").toCPointer<CFunction<(Long) -> Int>>()!!(address(SchemeGuid)).toUInt()

fun PowerCanRestoreIndividualDefaultPowerScheme(SchemeGuid: CValuesRef<*>?): UInt = memScoped { PowerCanRestoreIndividualDefaultPowerScheme(SchemeGuid?.getPointer(this)) }

fun PowerRestoreIndividualDefaultPowerScheme(SchemeGuid: CPointer<*>?): UInt = proc(procs, 79, "POWRPROF.dll", "PowerRestoreIndividualDefaultPowerScheme").toCPointer<CFunction<(Long) -> Int>>()!!(address(SchemeGuid)).toUInt()

fun PowerRestoreIndividualDefaultPowerScheme(SchemeGuid: CValuesRef<*>?): UInt = memScoped { PowerRestoreIndividualDefaultPowerScheme(SchemeGuid?.getPointer(this)) }

fun PowerRestoreDefaultPowerSchemes(): UInt = proc(procs, 80, "POWRPROF.dll", "PowerRestoreDefaultPowerSchemes").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun PowerReplaceDefaultPowerSchemes(): UInt = proc(procs, 81, "POWRPROF.dll", "PowerReplaceDefaultPowerSchemes").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun PowerDeterminePlatformRole(): Int = proc(procs, 82, "POWRPROF.dll", "PowerDeterminePlatformRole").toCPointer<CFunction<() -> Int>>()!!()

fun DevicePowerEnumDevices(QueryIndex: UInt, QueryInterpretationFlags: UInt, QueryFlags: UInt, pReturnBuffer: CPointer<*>?, pBufferSize: CPointer<*>?): UByte = proc(procs, 83, "POWRPROF.dll", "DevicePowerEnumDevices").toCPointer<CFunction<(Int, Int, Int, Long, Long) -> Int>>()!!(QueryIndex.toInt(), QueryInterpretationFlags.toInt(), QueryFlags.toInt(), address(pReturnBuffer), address(pBufferSize)).toUByte()

fun DevicePowerEnumDevices(QueryIndex: UInt, QueryInterpretationFlags: UInt, QueryFlags: UInt, pReturnBuffer: CValuesRef<*>?, pBufferSize: CValuesRef<*>?): UByte = memScoped { DevicePowerEnumDevices(QueryIndex, QueryInterpretationFlags, QueryFlags, pReturnBuffer?.getPointer(this), pBufferSize?.getPointer(this)) }

fun DevicePowerSetDeviceState(DeviceDescription: CPointer<*>?, SetFlags: UInt, SetData: CPointer<*>?): UInt = proc(procs, 84, "POWRPROF.dll", "DevicePowerSetDeviceState").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(DeviceDescription), SetFlags.toInt(), address(SetData)).toUInt()

fun DevicePowerSetDeviceState(DeviceDescription: CValuesRef<*>?, SetFlags: UInt, SetData: CValuesRef<*>?): UInt = memScoped { DevicePowerSetDeviceState(DeviceDescription?.getPointer(this), SetFlags, SetData?.getPointer(this)) }

fun DevicePowerOpen(DebugMask: UInt): UByte = proc(procs, 85, "POWRPROF.dll", "DevicePowerOpen").toCPointer<CFunction<(Int) -> Int>>()!!(DebugMask.toInt()).toUByte()

fun DevicePowerClose(): UByte = proc(procs, 86, "POWRPROF.dll", "DevicePowerClose").toCPointer<CFunction<() -> Int>>()!!().toUByte()

fun PowerReportThermalEvent(Event: CPointer<*>?): UInt = proc(procs, 87, "POWRPROF.dll", "PowerReportThermalEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(Event)).toUInt()

fun PowerReportThermalEvent(Event: CValuesRef<*>?): UInt = memScoped { PowerReportThermalEvent(Event?.getPointer(this)) }

fun RegisterPowerSettingNotification(hRecipient: CPointer<*>?, PowerSettingGuid: CPointer<*>?, Flags: UInt): Long = proc(procs, 88, "USER32.dll", "RegisterPowerSettingNotification").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(hRecipient), address(PowerSettingGuid), Flags.toInt())

fun RegisterPowerSettingNotification(hRecipient: CValuesRef<*>?, PowerSettingGuid: CValuesRef<*>?, Flags: UInt): Long = memScoped { RegisterPowerSettingNotification(hRecipient?.getPointer(this), PowerSettingGuid?.getPointer(this), Flags) }

fun UnregisterPowerSettingNotification(Handle: Long): Int = proc(procs, 89, "USER32.dll", "UnregisterPowerSettingNotification").toCPointer<CFunction<(Long) -> Int>>()!!(Handle)

fun RegisterSuspendResumeNotification(hRecipient: CPointer<*>?, Flags: UInt): Long = proc(procs, 90, "USER32.dll", "RegisterSuspendResumeNotification").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hRecipient), Flags.toInt())

fun RegisterSuspendResumeNotification(hRecipient: CValuesRef<*>?, Flags: UInt): Long = memScoped { RegisterSuspendResumeNotification(hRecipient?.getPointer(this), Flags) }

fun UnregisterSuspendResumeNotification(Handle: Long): Int = proc(procs, 91, "USER32.dll", "UnregisterSuspendResumeNotification").toCPointer<CFunction<(Long) -> Int>>()!!(Handle)

fun RequestWakeupLatency(latency: Int): Int = proc(procs, 92, "KERNEL32.dll", "RequestWakeupLatency").toCPointer<CFunction<(Int) -> Int>>()!!(latency)

fun IsSystemResumeAutomatic(): Int = proc(procs, 93, "KERNEL32.dll", "IsSystemResumeAutomatic").toCPointer<CFunction<() -> Int>>()!!()

fun SetThreadExecutionState(esFlags: UInt): UInt = proc(procs, 94, "KERNEL32.dll", "SetThreadExecutionState").toCPointer<CFunction<(Int) -> Int>>()!!(esFlags.toInt()).toUInt()

fun PowerCreateRequest(Context: CPointer<*>?): COpaquePointer? = proc(procs, 95, "KERNEL32.dll", "PowerCreateRequest").toCPointer<CFunction<(Long) -> Long>>()!!(address(Context)).toCPointer<COpaque>()

fun PowerCreateRequest(Context: CValuesRef<*>?): COpaquePointer? = memScoped { PowerCreateRequest(Context?.getPointer(this)) }

fun PowerSetRequest(PowerRequest: CPointer<*>?, RequestType: Int): Int = proc(procs, 96, "KERNEL32.dll", "PowerSetRequest").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(PowerRequest), RequestType)

fun PowerSetRequest(PowerRequest: CValuesRef<*>?, RequestType: Int): Int = memScoped { PowerSetRequest(PowerRequest?.getPointer(this), RequestType) }

fun PowerClearRequest(PowerRequest: CPointer<*>?, RequestType: Int): Int = proc(procs, 97, "KERNEL32.dll", "PowerClearRequest").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(PowerRequest), RequestType)

fun PowerClearRequest(PowerRequest: CValuesRef<*>?, RequestType: Int): Int = memScoped { PowerClearRequest(PowerRequest?.getPointer(this), RequestType) }

fun GetDevicePowerState(hDevice: CPointer<*>?, pfOn: CPointer<*>?): Int = proc(procs, 98, "KERNEL32.dll", "GetDevicePowerState").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDevice), address(pfOn))

fun GetDevicePowerState(hDevice: CValuesRef<*>?, pfOn: CValuesRef<*>?): Int = memScoped { GetDevicePowerState(hDevice?.getPointer(this), pfOn?.getPointer(this)) }

fun SetSystemPowerState(fSuspend: Int, fForce: Int): Int = proc(procs, 99, "KERNEL32.dll", "SetSystemPowerState").toCPointer<CFunction<(Int, Int) -> Int>>()!!(fSuspend, fForce)

fun GetSystemPowerStatus(lpSystemPowerStatus: CPointer<*>?): Int = proc(procs, 100, "KERNEL32.dll", "GetSystemPowerStatus").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpSystemPowerStatus))

fun GetSystemPowerStatus(lpSystemPowerStatus: CValuesRef<*>?): Int = memScoped { GetSystemPowerStatus(lpSystemPowerStatus?.getPointer(this)) }

class BATTERY_CHARGER_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val VaData: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class BATTERY_CHARGING_SOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var MaxCurrent: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class BATTERY_CHARGING_SOURCE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SourceOnline: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

typealias BATTERY_CHARGING_SOURCE_TYPE = Int

const val BatteryChargingSourceType_AC: Int = 1

const val BatteryChargingSourceType_USB: Int = 2

const val BatteryChargingSourceType_Wireless: Int = 3

const val BatteryChargingSourceType_Max: Int = 4

class BATTERY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var Capabilities: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Technology: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(5L)
    val Chemistry: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var DesignedCapacity: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var FullChargedCapacity: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DefaultAlert1: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DefaultAlert2: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var CriticalBias: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var CycleCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class BATTERY_MANUFACTURE_DATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Day: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Month: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Year: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class BATTERY_QUERY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var BatteryTag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InformationLevel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var AtRate: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias BATTERY_QUERY_INFORMATION_LEVEL = Int

const val BatteryInformation: Int = 0

const val BatteryGranularityInformation: Int = 1

const val BatteryTemperature: Int = 2

const val BatteryEstimatedTime: Int = 3

const val BatteryDeviceName: Int = 4

const val BatteryManufactureDate: Int = 5

const val BatteryManufactureName: Int = 6

const val BatteryUniqueID: Int = 7

const val BatterySerialNumber: Int = 8

class BATTERY_REPORTING_SCALE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Granularity: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Capacity: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class BATTERY_SET_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var BatteryTag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InformationLevel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Buffer: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

typealias BATTERY_SET_INFORMATION_LEVEL = Int

const val BatteryCriticalBias: Int = 0

const val BatteryCharge: Int = 1

const val BatteryDischarge: Int = 2

const val BatteryChargingSource: Int = 3

const val BatteryChargerId: Int = 4

const val BatteryChargerStatus: Int = 5

class BATTERY_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var PowerState: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Capacity: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Voltage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Rate: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class BATTERY_USB_CHARGER_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaxCurrent: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Voltage: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PortType: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var PortId: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var PowerSourceInformation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val OemCharger: GUID get() = memberAt(40L)
}

class BATTERY_WAIT_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var BatteryTag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PowerState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var LowCapacity: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HighCapacity: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class CM_POWER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var PD_Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PD_MostRecentPowerState: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var PD_Capabilities: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PD_D1Latency: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var PD_D2Latency: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var PD_D3Latency: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val PD_PowerStateMapping: CPointer<IntVar> get() = arrayMemberAt(24L)
    var PD_DeepestSystemWake: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

class CUSTOMIZED_IO_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var SupportedInputs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SupportedOutputs: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class CUSTOMIZED_IO_QUERY_INPUT_RETURN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var FunctionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ErrorCode: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Value: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class CUSTOMIZED_IO_SEND_OUTPUT_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var FunctionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Value: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DEVICE_NOTIFY_SUBSCRIBE_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Callback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Context: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DEVICE_POWER_CAPABILITIES = UInt

const val PDCAP_D0_SUPPORTED: UInt = 0x1u

const val PDCAP_D1_SUPPORTED: UInt = 0x2u

const val PDCAP_D2_SUPPORTED: UInt = 0x4u

const val PDCAP_D3_SUPPORTED: UInt = 0x8u

const val PDCAP_WAKE_FROM_D0_SUPPORTED: UInt = 0x10u

const val PDCAP_WAKE_FROM_D1_SUPPORTED: UInt = 0x20u

const val PDCAP_WAKE_FROM_D2_SUPPORTED: UInt = 0x40u

const val PDCAP_WAKE_FROM_D3_SUPPORTED: UInt = 0x80u

const val PDCAP_WARM_EJECT_SUPPORTED: UInt = 0x100u

const val PDCAP_S0_SUPPORTED: UInt = 0x10000u

const val PDCAP_S1_SUPPORTED: UInt = 0x20000u

const val PDCAP_S2_SUPPORTED: UInt = 0x40000u

const val PDCAP_S3_SUPPORTED: UInt = 0x80000u

const val PDCAP_WAKE_FROM_S0_SUPPORTED: UInt = 0x100000u

const val PDCAP_WAKE_FROM_S1_SUPPORTED: UInt = 0x200000u

const val PDCAP_WAKE_FROM_S2_SUPPORTED: UInt = 0x400000u

const val PDCAP_WAKE_FROM_S3_SUPPORTED: UInt = 0x800000u

const val PDCAP_S4_SUPPORTED: UInt = 0x1000000u

const val PDCAP_S5_SUPPORTED: UInt = 0x2000000u

typealias DEVICE_POWER_STATE = Int

const val PowerDeviceUnspecified: Int = 0

const val PowerDeviceD0: Int = 1

const val PowerDeviceD1: Int = 2

const val PowerDeviceD2: Int = 3

const val PowerDeviceD3: Int = 4

const val PowerDeviceMaximum: Int = 5

typealias EFFECTIVE_POWER_MODE = Int

const val EffectivePowerModeBatterySaver: Int = 0

const val EffectivePowerModeEnergySaverHighSavings: Int = 0

const val EffectivePowerModeBetterBattery: Int = 1

const val EffectivePowerModeEnergySaverStandard: Int = 1

const val EffectivePowerModeBalanced: Int = 2

const val EffectivePowerModeHighPerformance: Int = 3

const val EffectivePowerModeMaxPerformance: Int = 4

const val EffectivePowerModeGameMode: Int = 5

const val EffectivePowerModeMixedReality: Int = 6

class EMI_CHANNEL_MEASUREMENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var AbsoluteEnergy: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var AbsoluteTime: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class EMI_CHANNEL_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var MeasurementUnit: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ChannelNameSize: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val ChannelName: CPointer<UShortVar> get() = arrayMemberAt(6L)
}

class EMI_MEASUREMENT_DATA_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val ChannelData: CPointer<EMI_CHANNEL_MEASUREMENT_DATA> get() = arrayMemberAt(0L)
}

typealias EMI_MEASUREMENT_UNIT = Int

const val EmiMeasurementUnitPicowattHours: Int = 0

class EMI_METADATA_SIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MetadataSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class EMI_METADATA_V1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var MeasurementUnit: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val HardwareOEM: CPointer<UShortVar> get() = arrayMemberAt(4L)
    val HardwareModel: CPointer<UShortVar> get() = arrayMemberAt(36L)
    var HardwareRevision: UShort
        get() = memberAt<UShortVar>(68L).value
        set(value) {
            memberAt<UShortVar>(68L).value = value
        }
    var MeteredHardwareNameSize: UShort
        get() = memberAt<UShortVar>(70L).value
        set(value) {
            memberAt<UShortVar>(70L).value = value
        }
    val MeteredHardwareName: CPointer<UShortVar> get() = arrayMemberAt(72L)
}

class EMI_METADATA_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    val HardwareOEM: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val HardwareModel: CPointer<UShortVar> get() = arrayMemberAt(32L)
    var HardwareRevision: UShort
        get() = memberAt<UShortVar>(64L).value
        set(value) {
            memberAt<UShortVar>(64L).value = value
        }
    var ChannelCount: UShort
        get() = memberAt<UShortVar>(66L).value
        set(value) {
            memberAt<UShortVar>(66L).value = value
        }
    val Channels: CPointer<EMI_CHANNEL_V2> get() = arrayMemberAt(68L)
}

class EMI_VERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var EmiVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

typealias EXECUTION_STATE = UInt

const val ES_AWAYMODE_REQUIRED: UInt = 0x40u

const val ES_CONTINUOUS: UInt = 0x80000000u

const val ES_DISPLAY_REQUIRED: UInt = 0x2u

const val ES_SYSTEM_REQUIRED: UInt = 0x1u

const val ES_USER_PRESENT: UInt = 0x4u

class GLOBAL_MACHINE_POWER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Revision: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LidOpenWakeAc: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var LidOpenWakeDc: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var BroadcastCapacityResolution: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class GLOBAL_POWER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 4)

    val user: GLOBAL_USER_POWER_POLICY get() = memberAt(0L)
    val mach: GLOBAL_MACHINE_POWER_POLICY get() = memberAt(176L)
}

class GLOBAL_USER_POWER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(176, 4)

    var Revision: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PowerButtonAc: POWER_ACTION_POLICY get() = memberAt(4L)
    val PowerButtonDc: POWER_ACTION_POLICY get() = memberAt(16L)
    val SleepButtonAc: POWER_ACTION_POLICY get() = memberAt(28L)
    val SleepButtonDc: POWER_ACTION_POLICY get() = memberAt(40L)
    val LidCloseAc: POWER_ACTION_POLICY get() = memberAt(52L)
    val LidCloseDc: POWER_ACTION_POLICY get() = memberAt(64L)
    val DischargePolicy: CPointer<SYSTEM_POWER_LEVEL> get() = arrayMemberAt(76L)
    var GlobalFlags: UInt
        get() = memberAt<UIntVar>(172L).value
        set(value) {
            memberAt<UIntVar>(172L).value = value
        }
}

typealias HPOWERNOTIFY = Long

typealias LATENCY_TIME = Int

const val LT_DONT_CARE: Int = 0

const val LT_LOWEST_LATENCY: Int = 1

class MACHINE_POWER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var Revision: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MinSleepAc: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var MinSleepDc: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ReducedLatencySleepAc: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ReducedLatencySleepDc: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var DozeTimeoutAc: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DozeTimeoutDc: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DozeS4TimeoutAc: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var DozeS4TimeoutDc: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var MinThrottleAc: UByte
        get() = memberAt<UByteVar>(36L).value
        set(value) {
            memberAt<UByteVar>(36L).value = value
        }
    var MinThrottleDc: UByte
        get() = memberAt<UByteVar>(37L).value
        set(value) {
            memberAt<UByteVar>(37L).value = value
        }
    val pad1: CPointer<UByteVar> get() = arrayMemberAt(38L)
    val OverThrottledAc: POWER_ACTION_POLICY get() = memberAt(40L)
    val OverThrottledDc: POWER_ACTION_POLICY get() = memberAt(52L)
}

class MACHINE_PROCESSOR_POWER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(156, 4)

    var Revision: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ProcessorPolicyAc: PROCESSOR_POWER_POLICY get() = memberAt(4L)
    val ProcessorPolicyDc: PROCESSOR_POWER_POLICY get() = memberAt(80L)
}

class POWERBROADCAST_SETTING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val PowerSetting: GUID get() = memberAt(0L)
    var DataLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

typealias POWER_ACTION = Int

const val PowerActionNone: Int = 0

const val PowerActionReserved: Int = 1

const val PowerActionSleep: Int = 2

const val PowerActionHibernate: Int = 3

const val PowerActionShutdown: Int = 4

const val PowerActionShutdownReset: Int = 5

const val PowerActionShutdownOff: Int = 6

const val PowerActionWarmEject: Int = 7

const val PowerActionDisplayOff: Int = 8

class POWER_ACTION_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Action: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var EventCode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias POWER_ACTION_POLICY_EVENT_CODE = UInt

const val POWER_FORCE_TRIGGER_RESET: UInt = 0x80000000u

const val POWER_LEVEL_USER_NOTIFY_EXEC: UInt = 0x4u

const val POWER_LEVEL_USER_NOTIFY_SOUND: UInt = 0x2u

const val POWER_LEVEL_USER_NOTIFY_TEXT: UInt = 0x1u

const val POWER_USER_NOTIFY_BUTTON: UInt = 0x8u

const val POWER_USER_NOTIFY_SHUTDOWN: UInt = 0x10u

class POWER_ADAPTER_CHARGE_REQUIREMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var AcAdapterType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MinimumPower: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var NominalPower: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaximumPower: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class POWER_ADAPTER_POWER_STATES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _States_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var _bitfield: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val States: _States_e__Struct get() = memberAt(0L)
    var AsUlong: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class POWER_ADAPTER_SET_STATUS_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var Version: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var RecOverride: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class POWER_ADAPTER_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Version: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(1L)
    val PowerState: POWER_ADAPTER_POWER_STATES get() = memberAt(4L)
    var PeakPower: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaxOutputPower: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxInputPower: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var RecStartTime: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var RecEndTime: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

typealias POWER_COOLING_MODE = UShort

const val PO_TZ_ACTIVE: UShort = 0u

const val PO_TZ_PASSIVE: UShort = 1u

const val PO_TZ_INVALID_MODE: UShort = 2u

typealias POWER_DATA_ACCESSOR = Int

const val ACCESS_AC_POWER_SETTING_INDEX: Int = 0

const val ACCESS_DC_POWER_SETTING_INDEX: Int = 1

const val ACCESS_FRIENDLY_NAME: Int = 2

const val ACCESS_DESCRIPTION: Int = 3

const val ACCESS_POSSIBLE_POWER_SETTING: Int = 4

const val ACCESS_POSSIBLE_POWER_SETTING_FRIENDLY_NAME: Int = 5

const val ACCESS_POSSIBLE_POWER_SETTING_DESCRIPTION: Int = 6

const val ACCESS_DEFAULT_AC_POWER_SETTING: Int = 7

const val ACCESS_DEFAULT_DC_POWER_SETTING: Int = 8

const val ACCESS_POSSIBLE_VALUE_MIN: Int = 9

const val ACCESS_POSSIBLE_VALUE_MAX: Int = 10

const val ACCESS_POSSIBLE_VALUE_INCREMENT: Int = 11

const val ACCESS_POSSIBLE_VALUE_UNITS: Int = 12

const val ACCESS_ICON_RESOURCE: Int = 13

const val ACCESS_DEFAULT_SECURITY_DESCRIPTOR: Int = 14

const val ACCESS_ATTRIBUTES: Int = 15

const val ACCESS_SCHEME: Int = 16

const val ACCESS_SUBGROUP: Int = 17

const val ACCESS_INDIVIDUAL_SETTING: Int = 18

const val ACCESS_ACTIVE_SCHEME: Int = 19

const val ACCESS_CREATE_SCHEME: Int = 20

const val ACCESS_AC_POWER_SETTING_MAX: Int = 21

const val ACCESS_DC_POWER_SETTING_MAX: Int = 22

const val ACCESS_AC_POWER_SETTING_MIN: Int = 23

const val ACCESS_DC_POWER_SETTING_MIN: Int = 24

const val ACCESS_PROFILE: Int = 25

const val ACCESS_OVERLAY_SCHEME: Int = 26

const val ACCESS_POWER_MODE: Int = 26

const val ACCESS_ACTIVE_OVERLAY_SCHEME: Int = 27

class POWER_IDLE_RESILIENCY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var CoalescingTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var IdleResiliencyPeriod: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias POWER_INFORMATION_LEVEL = Int

const val SystemPowerPolicyAc: Int = 0

const val SystemPowerPolicyDc: Int = 1

const val VerifySystemPolicyAc: Int = 2

const val VerifySystemPolicyDc: Int = 3

const val SystemPowerCapabilities: Int = 4

const val SystemBatteryState: Int = 5

const val SystemPowerStateHandler: Int = 6

const val ProcessorStateHandler: Int = 7

const val SystemPowerPolicyCurrent: Int = 8

const val AdministratorPowerPolicy: Int = 9

const val SystemReserveHiberFile: Int = 10

const val ProcessorInformation: Int = 11

const val SystemPowerInformation: Int = 12

const val ProcessorStateHandler2: Int = 13

const val LastWakeTime: Int = 14

const val LastSleepTime: Int = 15

const val SystemExecutionState: Int = 16

const val SystemPowerStateNotifyHandler: Int = 17

const val ProcessorPowerPolicyAc: Int = 18

const val ProcessorPowerPolicyDc: Int = 19

const val VerifyProcessorPowerPolicyAc: Int = 20

const val VerifyProcessorPowerPolicyDc: Int = 21

const val ProcessorPowerPolicyCurrent: Int = 22

const val SystemPowerStateLogging: Int = 23

const val SystemPowerLoggingEntry: Int = 24

const val SetPowerSettingValue: Int = 25

const val NotifyUserPowerSetting: Int = 26

const val PowerInformationLevelUnused0: Int = 27

const val SystemMonitorHiberBootPowerOff: Int = 28

const val SystemVideoState: Int = 29

const val TraceApplicationPowerMessage: Int = 30

const val TraceApplicationPowerMessageEnd: Int = 31

const val ProcessorPerfStates: Int = 32

const val ProcessorIdleStates: Int = 33

const val ProcessorCap: Int = 34

const val SystemWakeSource: Int = 35

const val SystemHiberFileInformation: Int = 36

const val TraceServicePowerMessage: Int = 37

const val ProcessorLoad: Int = 38

const val PowerShutdownNotification: Int = 39

const val MonitorCapabilities: Int = 40

const val SessionPowerInit: Int = 41

const val SessionDisplayState: Int = 42

const val PowerRequestCreate: Int = 43

const val PowerRequestAction: Int = 44

const val GetPowerRequestList: Int = 45

const val ProcessorInformationEx: Int = 46

const val NotifyUserModeLegacyPowerEvent: Int = 47

const val GroupPark: Int = 48

const val ProcessorIdleDomains: Int = 49

const val WakeTimerList: Int = 50

const val SystemHiberFileSize: Int = 51

const val ProcessorIdleStatesHv: Int = 52

const val ProcessorPerfStatesHv: Int = 53

const val ProcessorPerfCapHv: Int = 54

const val ProcessorSetIdle: Int = 55

const val LogicalProcessorIdling: Int = 56

const val UserPresence: Int = 57

const val PowerSettingNotificationName: Int = 58

const val GetPowerSettingValue: Int = 59

const val IdleResiliency: Int = 60

const val SessionRITState: Int = 61

const val SessionConnectNotification: Int = 62

const val SessionPowerCleanup: Int = 63

const val SessionLockState: Int = 64

const val SystemHiberbootState: Int = 65

const val PlatformInformation: Int = 66

const val PdcInvocation: Int = 67

const val MonitorInvocation: Int = 68

const val FirmwareTableInformationRegistered: Int = 69

const val SetShutdownSelectedTime: Int = 70

const val SuspendResumeInvocation: Int = 71

const val PlmPowerRequestCreate: Int = 72

const val ScreenOff: Int = 73

const val CsDeviceNotification: Int = 74

const val PlatformRole: Int = 75

const val LastResumePerformance: Int = 76

const val DisplayBurst: Int = 77

const val ExitLatencySamplingPercentage: Int = 78

const val RegisterSpmPowerSettings: Int = 79

const val PlatformIdleStates: Int = 80

const val ProcessorIdleVeto: Int = 81

const val PlatformIdleVeto: Int = 82

const val SystemBatteryStatePrecise: Int = 83

const val ThermalEvent: Int = 84

const val PowerRequestActionInternal: Int = 85

const val BatteryDeviceState: Int = 86

const val PowerInformationInternal: Int = 87

const val ThermalStandby: Int = 88

const val SystemHiberFileType: Int = 89

const val PhysicalPowerButtonPress: Int = 90

const val QueryPotentialDripsConstraint: Int = 91

const val EnergyTrackerCreate: Int = 92

const val EnergyTrackerQuery: Int = 93

const val UpdateBlackBoxRecorder: Int = 94

const val SessionAllowExternalDmaDevices: Int = 95

const val SendSuspendResumeNotification: Int = 96

const val BlackBoxRecorderDirectAccessBuffer: Int = 97

const val SystemPowerSourceState: Int = 98

const val PowerInformationLevelMaximum: Int = 99

class POWER_MONITOR_INVOCATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Console: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var RequestReason: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias POWER_MONITOR_REQUEST_REASON = Int

const val MonitorRequestReasonUnknown: Int = 0

const val MonitorRequestReasonPowerButton: Int = 1

const val MonitorRequestReasonRemoteConnection: Int = 2

const val MonitorRequestReasonScMonitorpower: Int = 3

const val MonitorRequestReasonUserInput: Int = 4

const val MonitorRequestReasonAcDcDisplayBurst: Int = 5

const val MonitorRequestReasonUserDisplayBurst: Int = 6

const val MonitorRequestReasonPoSetSystemState: Int = 7

const val MonitorRequestReasonSetThreadExecutionState: Int = 8

const val MonitorRequestReasonFullWake: Int = 9

const val MonitorRequestReasonSessionUnlock: Int = 10

const val MonitorRequestReasonScreenOffRequest: Int = 11

const val MonitorRequestReasonIdleTimeout: Int = 12

const val MonitorRequestReasonPolicyChange: Int = 13

const val MonitorRequestReasonSleepButton: Int = 14

const val MonitorRequestReasonLid: Int = 15

const val MonitorRequestReasonBatteryCountChange: Int = 16

const val MonitorRequestReasonGracePeriod: Int = 17

const val MonitorRequestReasonPnP: Int = 18

const val MonitorRequestReasonDP: Int = 19

const val MonitorRequestReasonSxTransition: Int = 20

const val MonitorRequestReasonSystemIdle: Int = 21

const val MonitorRequestReasonNearProximity: Int = 22

const val MonitorRequestReasonThermalStandby: Int = 23

const val MonitorRequestReasonResumePdc: Int = 24

const val MonitorRequestReasonResumeS4: Int = 25

const val MonitorRequestReasonTerminal: Int = 26

const val MonitorRequestReasonPdcSignal: Int = 27

const val MonitorRequestReasonAcDcDisplayBurstSuppressed: Int = 28

const val MonitorRequestReasonSystemStateEntered: Int = 29

const val MonitorRequestReasonWinrt: Int = 30

const val MonitorRequestReasonUserInputKeyboard: Int = 31

const val MonitorRequestReasonUserInputMouse: Int = 32

const val MonitorRequestReasonUserInputTouchpad: Int = 33

const val MonitorRequestReasonUserInputPen: Int = 34

const val MonitorRequestReasonUserInputAccelerometer: Int = 35

const val MonitorRequestReasonUserInputHid: Int = 36

const val MonitorRequestReasonUserInputPoUserPresent: Int = 37

const val MonitorRequestReasonUserInputSessionSwitch: Int = 38

const val MonitorRequestReasonUserInputInitialization: Int = 39

const val MonitorRequestReasonPdcSignalWindowsMobilePwrNotif: Int = 40

const val MonitorRequestReasonPdcSignalWindowsMobileShell: Int = 41

const val MonitorRequestReasonPdcSignalHeyCortana: Int = 42

const val MonitorRequestReasonPdcSignalHolographicShell: Int = 43

const val MonitorRequestReasonPdcSignalFingerprint: Int = 44

const val MonitorRequestReasonDirectedDrips: Int = 45

const val MonitorRequestReasonDim: Int = 46

const val MonitorRequestReasonBuiltinPanel: Int = 47

const val MonitorRequestReasonDisplayRequiredUnDim: Int = 48

const val MonitorRequestReasonBatteryCountChangeSuppressed: Int = 49

const val MonitorRequestReasonResumeModernStandby: Int = 50

const val MonitorRequestReasonTerminalInit: Int = 51

const val MonitorRequestReasonPdcSignalSensorsHumanPresence: Int = 52

const val MonitorRequestReasonBatteryPreCritical: Int = 53

const val MonitorRequestReasonUserInputTouch: Int = 54

const val MonitorRequestReasonRestrictedStandbyBatteryDrain: Int = 55

const val MonitorRequestReasonDozeRestrictedStandby: Int = 56

const val MonitorRequestReasonSmartRestrictedStandby: Int = 57

const val MonitorRequestReasonMax: Int = 58

typealias POWER_MONITOR_REQUEST_TYPE = Int

const val MonitorRequestTypeOff: Int = 0

const val MonitorRequestTypeOnAndPresent: Int = 1

const val MonitorRequestTypeToggleOn: Int = 2

class POWER_PLATFORM_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var AoAc: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

typealias POWER_PLATFORM_ROLE = Int

const val PlatformRoleUnspecified: Int = 0

const val PlatformRoleDesktop: Int = 1

const val PlatformRoleMobile: Int = 2

const val PlatformRoleWorkstation: Int = 3

const val PlatformRoleEnterpriseServer: Int = 4

const val PlatformRoleSOHOServer: Int = 5

const val PlatformRoleAppliancePC: Int = 6

const val PlatformRolePerformanceServer: Int = 7

const val PlatformRoleSlate: Int = 8

const val PlatformRoleMaximum: Int = 9

typealias POWER_PLATFORM_ROLE_VERSION = UInt

const val POWER_PLATFORM_ROLE_V1: UInt = 0x1u

const val POWER_PLATFORM_ROLE_V2: UInt = 0x2u

class POWER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 4)

    val user: USER_POWER_POLICY get() = memberAt(0L)
    val mach: MACHINE_POWER_POLICY get() = memberAt(80L)
}

typealias POWER_REQUEST_TYPE = Int

const val PowerRequestDisplayRequired: Int = 0

const val PowerRequestSystemRequired: Int = 1

const val PowerRequestAwayModeRequired: Int = 2

const val PowerRequestExecutionRequired: Int = 3

class POWER_SESSION_ALLOW_EXTERNAL_DMA_DEVICES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var IsAllowed: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class POWER_SESSION_CONNECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var Connected: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Console: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class POWER_SESSION_RIT_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Active: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var LastInputTime: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class POWER_SESSION_TIMEOUTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var InputTimeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DisplayTimeout: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class POWER_SESSION_WINLOGON(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var SessionId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Console: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Locked: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

typealias POWER_SETTING_ALTITUDE = Int

const val ALTITUDE_GROUP_POLICY: Int = 0

const val ALTITUDE_USER: Int = 1

const val ALTITUDE_RUNTIME_OVERRIDE: Int = 2

const val ALTITUDE_PROVISIONING: Int = 3

const val ALTITUDE_OEM_CUSTOMIZATION: Int = 4

const val ALTITUDE_INTERNAL_OVERRIDE: Int = 5

const val ALTITUDE_OS_DEFAULT: Int = 6

class POWER_USER_PRESENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var UserPresence: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias POWER_USER_PRESENCE_TYPE = Int

const val UserNotPresent: Int = 0

const val UserPresent: Int = 1

const val UserUnknown: Int = 255

class PPM_IDLESTATE_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NewState: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var OldState: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Processors: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class PPM_IDLE_ACCOUNTING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var StateCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TotalTransitions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ResetCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var StartTime: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val State: CPointer<PPM_IDLE_STATE_ACCOUNTING> get() = arrayMemberAt(24L)
}

class PPM_IDLE_ACCOUNTING_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(440, 8)

    var StateCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TotalTransitions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ResetCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var AbortCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var StartTime: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val State: CPointer<PPM_IDLE_STATE_ACCOUNTING_EX> get() = arrayMemberAt(24L)
}

class PPM_IDLE_STATE_ACCOUNTING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var IdleTransitions: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FailedTransitions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var InvalidBucketIndex: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var TotalTime: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val IdleTimeBuckets: CPointer<UIntVar> get() = arrayMemberAt(24L)
}

class PPM_IDLE_STATE_ACCOUNTING_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(416, 8)

    var TotalTime: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var IdleTransitions: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FailedTransitions: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var InvalidBucketIndex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MinTimeUs: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MaxTimeUs: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var CancelledTransitions: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val IdleTimeBuckets: CPointer<PPM_IDLE_STATE_BUCKET_EX> get() = arrayMemberAt(32L)
}

class PPM_IDLE_STATE_BUCKET_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var TotalTimeUs: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var MinTimeUs: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaxTimeUs: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PPM_PERFSTATE_DOMAIN_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var State: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Latency: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Speed: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Processors: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class PPM_PERFSTATE_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var State: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Latency: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Speed: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Processor: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PPM_THERMALCHANGE_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ThermalConstraint: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Processors: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class PPM_THERMAL_POLICY_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Mode: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Processors: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class PPM_WMI_IDLE_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Latency: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Power: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TimeCheck: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PromotePercent: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var DemotePercent: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var StateType: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var StateFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Context: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var IdleHandler: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class PPM_WMI_IDLE_STATES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TargetState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var OldState: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TargetProcessors: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val State: CPointer<PPM_WMI_IDLE_STATE> get() = arrayMemberAt(24L)
}

class PPM_WMI_IDLE_STATES_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TargetState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var OldState: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TargetProcessors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val State: CPointer<PPM_WMI_IDLE_STATE> get() = arrayMemberAt(24L)
}

class PPM_WMI_LEGACY_PERFSTATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Frequency: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PercentFrequency: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class PPM_WMI_PERF_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Frequency: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Power: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PercentFrequency: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var IncreaseLevel: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var DecreaseLevel: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var Type: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var IncreaseTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DecreaseTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Control: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var Status: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var HitCount: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var Reserved2: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Reserved3: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

class PPM_WMI_PERF_STATES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxFrequency: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CurrentState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaxPerfState: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MinPerfState: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var LowestPerfState: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ThermalConstraint: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BusyAdjThreshold: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var PolicyType: UByte
        get() = memberAt<UByteVar>(29L).value
        set(value) {
            memberAt<UByteVar>(29L).value = value
        }
    var Type: UByte
        get() = memberAt<UByteVar>(30L).value
        set(value) {
            memberAt<UByteVar>(30L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(31L).value
        set(value) {
            memberAt<UByteVar>(31L).value = value
        }
    var TimerInterval: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TargetProcessors: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var PStateHandler: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var PStateContext: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var TStateHandler: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var TStateContext: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var FeedbackHandler: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var Reserved2: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    val State: CPointer<PPM_WMI_PERF_STATE> get() = arrayMemberAt(80L)
}

class PPM_WMI_PERF_STATES_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxFrequency: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CurrentState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MaxPerfState: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MinPerfState: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var LowestPerfState: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ThermalConstraint: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BusyAdjThreshold: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var PolicyType: UByte
        get() = memberAt<UByteVar>(29L).value
        set(value) {
            memberAt<UByteVar>(29L).value = value
        }
    var Type: UByte
        get() = memberAt<UByteVar>(30L).value
        set(value) {
            memberAt<UByteVar>(30L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(31L).value
        set(value) {
            memberAt<UByteVar>(31L).value = value
        }
    var TimerInterval: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var TargetProcessors: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var PStateHandler: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var PStateContext: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var TStateHandler: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var TStateContext: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var FeedbackHandler: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var Reserved2: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    val State: CPointer<PPM_WMI_PERF_STATE> get() = arrayMemberAt(80L)
}

class PROCESSOR_OBJECT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var PhysicalID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PBlkAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PBlkLength: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

class PROCESSOR_OBJECT_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var PhysicalID: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PBlkAddress: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PBlkLength: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var InitialApicId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class PROCESSOR_POWER_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Number: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxMhz: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var CurrentMhz: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MhzLimit: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxIdleState: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var CurrentIdleState: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class PROCESSOR_POWER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var Revision: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DynamicThrottle: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Spare: CPointer<UByteVar> get() = arrayMemberAt(5L)
    var _bitfield: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PolicyCount: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Policy: CPointer<PROCESSOR_POWER_POLICY_INFO> get() = arrayMemberAt(16L)
}

class PROCESSOR_POWER_POLICY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var TimeCheck: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DemoteLimit: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PromoteLimit: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var DemotePercent: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var PromotePercent: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    val Spare: CPointer<UByteVar> get() = arrayMemberAt(14L)
    var _bitfield: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class RESUME_PERFORMANCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var PostTimeMs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TotalResumeTimeMs: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ResumeCompleteTimestamp: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class SET_POWER_SETTING_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Guid: GUID get() = memberAt(4L)
    var PowerCondition: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var DataLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class SYSTEM_BATTERY_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var AcOnLine: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var BatteryPresent: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Charging: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Discharging: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Spare1: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var Tag: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var MaxCapacity: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var RemainingCapacity: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Rate: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var EstimatedTime: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DefaultAlert1: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var DefaultAlert2: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class SYSTEM_POWER_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var PowerButtonPresent: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var SleepButtonPresent: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var LidPresent: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var SystemS1: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var SystemS2: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var SystemS3: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var SystemS4: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var SystemS5: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var HiberFilePresent: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var FullWake: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var VideoDimPresent: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var ApmPresent: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var UpsPresent: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var ThermalControl: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var ProcessorThrottle: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var ProcessorMinThrottle: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var ProcessorMaxThrottle: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var FastSystemS4: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var Hiberboot: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var WakeAlarmPresent: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var AoAc: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var DiskSpinDown: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var HiberFileType: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var AoAcConnectivitySupported: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
    val spare3: CPointer<UByteVar> get() = arrayMemberAt(24L)
    var SystemBatteriesPresent: UByte
        get() = memberAt<UByteVar>(30L).value
        set(value) {
            memberAt<UByteVar>(30L).value = value
        }
    var BatteriesAreShortTerm: UByte
        get() = memberAt<UByteVar>(31L).value
        set(value) {
            memberAt<UByteVar>(31L).value = value
        }
    val BatteryScale: CPointer<BATTERY_REPORTING_SCALE> get() = arrayMemberAt(32L)
    var AcOnLineWake: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var SoftLidWake: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var RtcWake: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var MinDeviceWakeState: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var DefaultLowLatencyWake: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
}

typealias SYSTEM_POWER_CONDITION = Int

const val PoAc: Int = 0

const val PoDc: Int = 1

const val PoHot: Int = 2

const val PoConditionMaximum: Int = 3

class SYSTEM_POWER_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var MaxIdlenessAllowed: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Idleness: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TimeRemaining: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var CoolingMode: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
}

class SYSTEM_POWER_LEVEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Enable: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Spare: CPointer<UByteVar> get() = arrayMemberAt(1L)
    var BatteryLevel: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val PowerPolicy: POWER_ACTION_POLICY get() = memberAt(8L)
    var MinSystemState: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class SYSTEM_POWER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(232, 4)

    var Revision: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PowerButton: POWER_ACTION_POLICY get() = memberAt(4L)
    val SleepButton: POWER_ACTION_POLICY get() = memberAt(16L)
    val LidClose: POWER_ACTION_POLICY get() = memberAt(28L)
    var LidOpenWake: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    val Idle: POWER_ACTION_POLICY get() = memberAt(48L)
    var IdleTimeout: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var IdleSensitivity: UByte
        get() = memberAt<UByteVar>(64L).value
        set(value) {
            memberAt<UByteVar>(64L).value = value
        }
    var DynamicThrottle: UByte
        get() = memberAt<UByteVar>(65L).value
        set(value) {
            memberAt<UByteVar>(65L).value = value
        }
    val Spare2: CPointer<UByteVar> get() = arrayMemberAt(66L)
    var MinSleep: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var MaxSleep: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var ReducedLatencySleep: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var WinLogonFlags: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var Spare3: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var DozeS4Timeout: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var BroadcastCapacityResolution: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    val DischargePolicy: CPointer<SYSTEM_POWER_LEVEL> get() = arrayMemberAt(96L)
    var VideoTimeout: UInt
        get() = memberAt<UIntVar>(192L).value
        set(value) {
            memberAt<UIntVar>(192L).value = value
        }
    var VideoDimDisplay: UByte
        get() = memberAt<UByteVar>(196L).value
        set(value) {
            memberAt<UByteVar>(196L).value = value
        }
    val VideoReserved: CPointer<UIntVar> get() = arrayMemberAt(200L)
    var SpindownTimeout: UInt
        get() = memberAt<UIntVar>(212L).value
        set(value) {
            memberAt<UIntVar>(212L).value = value
        }
    var OptimizeForPower: UByte
        get() = memberAt<UByteVar>(216L).value
        set(value) {
            memberAt<UByteVar>(216L).value = value
        }
    var FanThrottleTolerance: UByte
        get() = memberAt<UByteVar>(217L).value
        set(value) {
            memberAt<UByteVar>(217L).value = value
        }
    var ForcedThrottle: UByte
        get() = memberAt<UByteVar>(218L).value
        set(value) {
            memberAt<UByteVar>(218L).value = value
        }
    var MinThrottle: UByte
        get() = memberAt<UByteVar>(219L).value
        set(value) {
            memberAt<UByteVar>(219L).value = value
        }
    val OverThrottled: POWER_ACTION_POLICY get() = memberAt(220L)
}

typealias SYSTEM_POWER_STATE = Int

const val PowerSystemUnspecified: Int = 0

const val PowerSystemWorking: Int = 1

const val PowerSystemSleeping1: Int = 2

const val PowerSystemSleeping2: Int = 3

const val PowerSystemSleeping3: Int = 4

const val PowerSystemHibernate: Int = 5

const val PowerSystemShutdown: Int = 6

const val PowerSystemMaximum: Int = 7

class SYSTEM_POWER_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ACLineStatus: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var BatteryFlag: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var BatteryLifePercent: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var SystemStatusFlag: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var BatteryLifeTime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BatteryFullLifeTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class THERMAL_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Temperature: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TripPointTemperature: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Initiator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class THERMAL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var ThermalStamp: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ThermalConstant1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ThermalConstant2: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Processors: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var SamplingPeriod: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var CurrentTemperature: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PassiveTripPoint: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var CriticalTripPoint: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ActiveTripPointCount: UByte
        get() = memberAt<UByteVar>(40L).value
        set(value) {
            memberAt<UByteVar>(40L).value = value
        }
    val ActiveTripPoint: CPointer<UIntVar> get() = arrayMemberAt(44L)
}

class THERMAL_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WaitForUpdate: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Hibernate: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Critical: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var ThermalStandby: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    var ActivationReasons: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var PassiveLimit: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ActiveLevel: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var OverThrottled: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
}

class THERMAL_WAIT_READ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Timeout: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LowTemperature: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var HighTemperature: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias USB_CHARGER_PORT = Int

const val UsbChargerPort_Legacy: Int = 0

const val UsbChargerPort_TypeC: Int = 1

const val UsbChargerPort_Max: Int = 2

typealias USER_ACTIVITY_PRESENCE = Int

const val PowerUserPresent: Int = 0

const val PowerUserNotPresent: Int = 1

const val PowerUserInactive: Int = 2

const val PowerUserMaximum: Int = 3

const val PowerUserInvalid: Int = 3

class USER_POWER_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var Revision: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val IdleAc: POWER_ACTION_POLICY get() = memberAt(4L)
    val IdleDc: POWER_ACTION_POLICY get() = memberAt(16L)
    var IdleTimeoutAc: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var IdleTimeoutDc: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var IdleSensitivityAc: UByte
        get() = memberAt<UByteVar>(36L).value
        set(value) {
            memberAt<UByteVar>(36L).value = value
        }
    var IdleSensitivityDc: UByte
        get() = memberAt<UByteVar>(37L).value
        set(value) {
            memberAt<UByteVar>(37L).value = value
        }
    var ThrottlePolicyAc: UByte
        get() = memberAt<UByteVar>(38L).value
        set(value) {
            memberAt<UByteVar>(38L).value = value
        }
    var ThrottlePolicyDc: UByte
        get() = memberAt<UByteVar>(39L).value
        set(value) {
            memberAt<UByteVar>(39L).value = value
        }
    var MaxSleepAc: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var MaxSleepDc: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    val Reserved: CPointer<UIntVar> get() = arrayMemberAt(48L)
    var VideoTimeoutAc: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var VideoTimeoutDc: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var SpindownTimeoutAc: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var SpindownTimeoutDc: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var OptimizeForPowerAc: UByte
        get() = memberAt<UByteVar>(72L).value
        set(value) {
            memberAt<UByteVar>(72L).value = value
        }
    var OptimizeForPowerDc: UByte
        get() = memberAt<UByteVar>(73L).value
        set(value) {
            memberAt<UByteVar>(73L).value = value
        }
    var FanThrottleToleranceAc: UByte
        get() = memberAt<UByteVar>(74L).value
        set(value) {
            memberAt<UByteVar>(74L).value = value
        }
    var FanThrottleToleranceDc: UByte
        get() = memberAt<UByteVar>(75L).value
        set(value) {
            memberAt<UByteVar>(75L).value = value
        }
    var ForcedThrottleAc: UByte
        get() = memberAt<UByteVar>(76L).value
        set(value) {
            memberAt<UByteVar>(76L).value = value
        }
    var ForcedThrottleDc: UByte
        get() = memberAt<UByteVar>(77L).value
        set(value) {
            memberAt<UByteVar>(77L).value = value
        }
}

class WAKE_ALARM_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var TimerIdentifier: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Timeout: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

