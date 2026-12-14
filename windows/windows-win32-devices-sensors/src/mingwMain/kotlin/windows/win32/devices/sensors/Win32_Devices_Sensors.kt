@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.sensors

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(40)

typealias ACTIVITY_STATE = Int

const val ActivityState_Unknown: Int = 1

const val ActivityState_Stationary: Int = 2

const val ActivityState_Fidgeting: Int = 4

const val ActivityState_Walking: Int = 8

const val ActivityState_Running: Int = 16

const val ActivityState_InVehicle: Int = 32

const val ActivityState_Biking: Int = 64

const val ActivityState_Idle: Int = 128

const val ActivityState_Max: Int = 256

const val ActivityState_Force_Dword: Int = -1

typealias ACTIVITY_STATE_COUNT = Int

const val ActivityStateCount: Int = 8

typealias AXIS = Int

const val AXIS_X: Int = 0

const val AXIS_Y: Int = 1

const val AXIS_Z: Int = 2

const val AXIS_MAX: Int = 3

val GUID_DEVINTERFACE_SENSOR: CValue<GUID> get() = guidOf(0xba1bb692u, 0x9b7au, 0x4833u, 0x9a1e525ed134e7e2uL)

val SENSOR_EVENT_STATE_CHANGED: CValue<GUID> get() = guidOf(0xbfd96016u, 0x6bd7u, 0x4560u, 0xad34f2f6607e8f81uL)

val SENSOR_EVENT_DATA_UPDATED: CValue<GUID> get() = guidOf(0x2ed0f2a4u, 0x87u, 0x41d3u, 0x87db6773370b3c88uL)

val SENSOR_EVENT_PROPERTY_CHANGED: CValue<GUID> get() = guidOf(0x2358f099u, 0x84c9u, 0x4d3du, 0x90dfc2421e2b2045uL)

val SENSOR_EVENT_ACCELEROMETER_SHAKE: CValue<GUID> get() = guidOf(0x825f5a94u, 0xf48u, 0x4396u, 0x9ca06ecb5c99d915uL)

val SENSOR_EVENT_PARAMETER_COMMON_GUID: CValue<GUID> get() = guidOf(0x64346e30u, 0x8728u, 0x4b34u, 0xbdf64f52442c5c28uL)

val SENSOR_EVENT_PARAMETER_EVENT_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64346e30u, 0x8728u, 0x4b34u, 0xbdf64f52442c5c28uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_EVENT_PARAMETER_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x64346e30u, 0x8728u, 0x4b34u, 0xbdf64f52442c5c28uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SENSOR_ERROR_PARAMETER_COMMON_GUID: CValue<GUID> get() = guidOf(0x77112bcdu, 0xfce1u, 0x4f43u, 0xb8b8a88256adb4b3uL)

val SENSOR_PROPERTY_COMMON_GUID: CValue<GUID> get() = guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL)

val SENSOR_PROPERTY_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_PROPERTY_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SENSOR_PROPERTY_PERSISTENT_UNIQUE_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val SENSOR_PROPERTY_MANUFACTURER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val SENSOR_PROPERTY_MODEL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val SENSOR_PROPERTY_SERIAL_NUMBER: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val SENSOR_PROPERTY_FRIENDLY_NAME: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val SENSOR_PROPERTY_DESCRIPTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val SENSOR_PROPERTY_CONNECTION_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val SENSOR_PROPERTY_MIN_REPORT_INTERVAL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val SENSOR_PROPERTY_CURRENT_REPORT_INTERVAL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val SENSOR_PROPERTY_CHANGE_SENSITIVITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val SENSOR_PROPERTY_DEVICE_PATH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val SENSOR_PROPERTY_LIGHT_RESPONSE_CURVE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val SENSOR_PROPERTY_ACCURACY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val SENSOR_PROPERTY_RESOLUTION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val SENSOR_PROPERTY_LOCATION_DESIRED_ACCURACY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val SENSOR_PROPERTY_RANGE_MINIMUM: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val SENSOR_PROPERTY_RANGE_MAXIMUM: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val SENSOR_PROPERTY_HID_USAGE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val SENSOR_PROPERTY_RADIO_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val SENSOR_PROPERTY_RADIO_STATE_PREVIOUS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x7f8383ecu, 0xd3ecu, 0x495cu, 0xa8cfb8bbe85c2920uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val SENSOR_CATEGORY_ALL: CValue<GUID> get() = guidOf(0xc317c286u, 0xc468u, 0x4288u, 0x9975d4c4587c442cuL)

val SENSOR_CATEGORY_LOCATION: CValue<GUID> get() = guidOf(0xbfa794e4u, 0xf964u, 0x4fdbu, 0x90f651056bfe4b44uL)

val SENSOR_CATEGORY_ENVIRONMENTAL: CValue<GUID> get() = guidOf(0x323439aau, 0x7f66u, 0x492bu, 0xba0c73e9aa0a65d5uL)

val SENSOR_CATEGORY_MOTION: CValue<GUID> get() = guidOf(0xcd09daf1u, 0x3b2eu, 0x4c3du, 0xb598b5e5ff93fd46uL)

val SENSOR_CATEGORY_ORIENTATION: CValue<GUID> get() = guidOf(0x9e6c04b6u, 0x96feu, 0x4954u, 0xb72668682a473f69uL)

val SENSOR_CATEGORY_MECHANICAL: CValue<GUID> get() = guidOf(0x8d131d68u, 0x8ef7u, 0x4656u, 0x80b5cccbd93791c5uL)

val SENSOR_CATEGORY_ELECTRICAL: CValue<GUID> get() = guidOf(0xfb73fcd8u, 0xfc4au, 0x483cu, 0xac5827b691c6beffuL)

val SENSOR_CATEGORY_BIOMETRIC: CValue<GUID> get() = guidOf(0xca19690fu, 0xa2c7u, 0x477du, 0xa99e99ec6e2b5648uL)

val SENSOR_CATEGORY_LIGHT: CValue<GUID> get() = guidOf(0x17a665c0u, 0x9063u, 0x4216u, 0xb2025c7a255e18ceuL)

val SENSOR_CATEGORY_SCANNER: CValue<GUID> get() = guidOf(0xb000e77eu, 0xf5b5u, 0x420fu, 0x815d0270a726f270uL)

val SENSOR_CATEGORY_OTHER: CValue<GUID> get() = guidOf(0x2c90e7a9u, 0xf4c9u, 0x4fa2u, 0xaf3756d471fe5a3duL)

val SENSOR_CATEGORY_UNSUPPORTED: CValue<GUID> get() = guidOf(0x2beae7fau, 0x19b0u, 0x48c5u, 0xa1f6b5480dc206b0uL)

val SENSOR_TYPE_LOCATION_GPS: CValue<GUID> get() = guidOf(0xed4ca589u, 0x327au, 0x4ff9u, 0xa56091da4b48275euL)

val SENSOR_TYPE_LOCATION_STATIC: CValue<GUID> get() = guidOf(0x95f8184u, 0xfa9u, 0x4445u, 0x8e6eb70f320b6b4cuL)

val SENSOR_TYPE_LOCATION_LOOKUP: CValue<GUID> get() = guidOf(0x3b2eae4au, 0x72ceu, 0x436du, 0x96d23c5b8570e987uL)

val SENSOR_TYPE_LOCATION_TRIANGULATION: CValue<GUID> get() = guidOf(0x691c341au, 0x5406u, 0x4fe1u, 0x942f2246cbeb39e0uL)

val SENSOR_TYPE_LOCATION_OTHER: CValue<GUID> get() = guidOf(0x9b2d0566u, 0x368u, 0x4f71u, 0xb88d533f132031deuL)

val SENSOR_TYPE_LOCATION_BROADCAST: CValue<GUID> get() = guidOf(0xd26988cfu, 0x5162u, 0x4039u, 0xbb174c58b698e44auL)

val SENSOR_TYPE_LOCATION_DEAD_RECKONING: CValue<GUID> get() = guidOf(0x1a37d538u, 0xf28bu, 0x42dau, 0x9fcea9d0a2a6d829uL)

val SENSOR_TYPE_ENVIRONMENTAL_TEMPERATURE: CValue<GUID> get() = guidOf(0x4fd0ec4u, 0xd5dau, 0x45fau, 0x95a95db38ee19306uL)

val SENSOR_TYPE_ENVIRONMENTAL_ATMOSPHERIC_PRESSURE: CValue<GUID> get() = guidOf(0xe903829u, 0xff8au, 0x4a93u, 0x97df3dcbde402288uL)

val SENSOR_TYPE_ENVIRONMENTAL_HUMIDITY: CValue<GUID> get() = guidOf(0x5c72bf67u, 0xbd7eu, 0x4257u, 0x990b98a3ba3b400auL)

val SENSOR_TYPE_ENVIRONMENTAL_WIND_SPEED: CValue<GUID> get() = guidOf(0xdd50607bu, 0xa45fu, 0x42cdu, 0x8efdec61761c4226uL)

val SENSOR_TYPE_ENVIRONMENTAL_WIND_DIRECTION: CValue<GUID> get() = guidOf(0x9ef57a35u, 0x9306u, 0x434du, 0xaf0937fa5a9c00bduL)

val SENSOR_TYPE_ACCELEROMETER_1D: CValue<GUID> get() = guidOf(0xc04d2387u, 0x7340u, 0x4cc2u, 0x991e3b18cb8ef2f4uL)

val SENSOR_TYPE_ACCELEROMETER_2D: CValue<GUID> get() = guidOf(0xb2c517a8u, 0xf6b5u, 0x4ba6u, 0xa4235df560b4cc07uL)

val SENSOR_TYPE_ACCELEROMETER_3D: CValue<GUID> get() = guidOf(0xc2fb0f5fu, 0xe2d2u, 0x4c78u, 0xbcd0352a9582819duL)

val SENSOR_TYPE_MOTION_DETECTOR: CValue<GUID> get() = guidOf(0x5c7c1a12u, 0x30a5u, 0x43b9u, 0xa4b2cf09ec5b7be8uL)

val SENSOR_TYPE_GYROMETER_1D: CValue<GUID> get() = guidOf(0xfa088734u, 0xf552u, 0x4584u, 0x8324edfaf649652cuL)

val SENSOR_TYPE_GYROMETER_2D: CValue<GUID> get() = guidOf(0x31ef4f83u, 0x919bu, 0x48bfu, 0x8de05d7a9d240556uL)

val SENSOR_TYPE_GYROMETER_3D: CValue<GUID> get() = guidOf(0x9485f5au, 0x759eu, 0x42c2u, 0xbd4ba349b75c8643uL)

val SENSOR_TYPE_SPEEDOMETER: CValue<GUID> get() = guidOf(0x6bd73c1fu, 0xbb4u, 0x4310u, 0x81b2dfc18a52bf94uL)

val SENSOR_TYPE_COMPASS_1D: CValue<GUID> get() = guidOf(0xa415f6c5u, 0xcb50u, 0x49d0u, 0x8e62a8270bd7a26cuL)

val SENSOR_TYPE_COMPASS_2D: CValue<GUID> get() = guidOf(0x15655cc0u, 0x997au, 0x4d30u, 0x84db57caba3648bbuL)

val SENSOR_TYPE_COMPASS_3D: CValue<GUID> get() = guidOf(0x76b5ce0du, 0x17ddu, 0x414du, 0x93a1e127f40bdf6euL)

val SENSOR_TYPE_INCLINOMETER_1D: CValue<GUID> get() = guidOf(0xb96f98c5u, 0x7a75u, 0x4ba7u, 0x94e9ac868c966dd8uL)

val SENSOR_TYPE_INCLINOMETER_2D: CValue<GUID> get() = guidOf(0xab140f6du, 0x83ebu, 0x4264u, 0xb70bb16a5b256a01uL)

val SENSOR_TYPE_INCLINOMETER_3D: CValue<GUID> get() = guidOf(0xb84919fbu, 0xea85u, 0x4976u, 0x84446f6f5c6d31dbuL)

val SENSOR_TYPE_DISTANCE_1D: CValue<GUID> get() = guidOf(0x5f14ab2fu, 0x1407u, 0x4306u, 0xa93fb1dbabe4f9c0uL)

val SENSOR_TYPE_DISTANCE_2D: CValue<GUID> get() = guidOf(0x5cf9a46cu, 0xa9a2u, 0x4e55u, 0xb6a1a04aafa95a92uL)

val SENSOR_TYPE_DISTANCE_3D: CValue<GUID> get() = guidOf(0xa20cae31u, 0xe25u, 0x4772u, 0x9fe596608a1354b2uL)

val SENSOR_TYPE_AGGREGATED_QUADRANT_ORIENTATION: CValue<GUID> get() = guidOf(0x9f81f1afu, 0xc4abu, 0x4307u, 0x9904c828bfb90829uL)

val SENSOR_TYPE_AGGREGATED_DEVICE_ORIENTATION: CValue<GUID> get() = guidOf(0xcdb5d8f7u, 0x3cfdu, 0x41c8u, 0x8542cce622cf5d6euL)

val SENSOR_TYPE_AGGREGATED_SIMPLE_DEVICE_ORIENTATION: CValue<GUID> get() = guidOf(0x86a19291u, 0x482u, 0x402cu, 0xbf4caddac52b1c39uL)

val SENSOR_TYPE_VOLTAGE: CValue<GUID> get() = guidOf(0xc5484637u, 0x4fb7u, 0x4953u, 0x98b8a56d8aa1fb1euL)

val SENSOR_TYPE_CURRENT: CValue<GUID> get() = guidOf(0x5adc9fceu, 0x15a0u, 0x4bbeu, 0xa1ad2d38a9ae831cuL)

val SENSOR_TYPE_CAPACITANCE: CValue<GUID> get() = guidOf(0xca2ffb1cu, 0x2317u, 0x49c0u, 0xa0b4b63ce63461a0uL)

val SENSOR_TYPE_RESISTANCE: CValue<GUID> get() = guidOf(0x9993d2c8u, 0xc157u, 0x4a52u, 0xa7b5195c76037231uL)

val SENSOR_TYPE_INDUCTANCE: CValue<GUID> get() = guidOf(0xdc1d933fu, 0xc435u, 0x4c7du, 0xa2fe607192a524d3uL)

val SENSOR_TYPE_ELECTRICAL_POWER: CValue<GUID> get() = guidOf(0x212f10f5u, 0x14abu, 0x4376u, 0x9a43a7794098c2feuL)

val SENSOR_TYPE_POTENTIOMETER: CValue<GUID> get() = guidOf(0x2b3681a9u, 0xcadcu, 0x45aau, 0xa6ff54957c8bb440uL)

val SENSOR_TYPE_FREQUENCY: CValue<GUID> get() = guidOf(0x8cd2cbb6u, 0x73e6u, 0x4640u, 0xa70972ae8fb60d7fuL)

val SENSOR_TYPE_BOOLEAN_SWITCH: CValue<GUID> get() = guidOf(0x9c7e371fu, 0x1041u, 0x460bu, 0x8d5c71e4752e350cuL)

val SENSOR_TYPE_MULTIVALUE_SWITCH: CValue<GUID> get() = guidOf(0xb3ee4d76u, 0x37a4u, 0x4402u, 0xb25e99c60a775fa1uL)

val SENSOR_TYPE_FORCE: CValue<GUID> get() = guidOf(0xc2ab2b02u, 0x1a1cu, 0x4778u, 0xa81b954a1788cc75uL)

val SENSOR_TYPE_SCALE: CValue<GUID> get() = guidOf(0xc06dd92cu, 0x7febu, 0x438eu, 0x9bf682207fff5bb8uL)

val SENSOR_TYPE_PRESSURE: CValue<GUID> get() = guidOf(0x26d31f34u, 0x6352u, 0x41cfu, 0xb793ea0713d53d77uL)

val SENSOR_TYPE_STRAIN: CValue<GUID> get() = guidOf(0xc6d1ec0eu, 0x6803u, 0x4361u, 0xad3d85bcc58c6d29uL)

val SENSOR_TYPE_BOOLEAN_SWITCH_ARRAY: CValue<GUID> get() = guidOf(0x545c8ba5u, 0xb143u, 0x4545u, 0x868fca7fd986b4f6uL)

val SENSOR_TYPE_HUMAN_PRESENCE: CValue<GUID> get() = guidOf(0xc138c12bu, 0xad52u, 0x451cu, 0x937587f518ff10c6uL)

val SENSOR_TYPE_HUMAN_PROXIMITY: CValue<GUID> get() = guidOf(0x5220dae9u, 0x3179u, 0x4430u, 0x9f9006266d2a34deuL)

val SENSOR_TYPE_TOUCH: CValue<GUID> get() = guidOf(0x17db3018u, 0x6c4u, 0x4f7du, 0x81af9274b7599c27uL)

val SENSOR_TYPE_AMBIENT_LIGHT: CValue<GUID> get() = guidOf(0x97f115c8u, 0x599au, 0x4153u, 0x8894d2d12899918auL)

val SENSOR_TYPE_RFID_SCANNER: CValue<GUID> get() = guidOf(0x44328ef5u, 0x2ddu, 0x4e8du, 0xad5d9249832b2ecauL)

val SENSOR_TYPE_BARCODE_SCANNER: CValue<GUID> get() = guidOf(0x990b3d8fu, 0x85bbu, 0x45ffu, 0x914d998c04f372dfuL)

val SENSOR_TYPE_CUSTOM: CValue<GUID> get() = guidOf(0xe83af229u, 0x8640u, 0x4d18u, 0xa213e22675ebb2c3uL)

val SENSOR_TYPE_UNKNOWN: CValue<GUID> get() = guidOf(0x10ba83e3u, 0xef4fu, 0x41edu, 0x9885a87d6435a8e1uL)

val SENSOR_DATA_TYPE_COMMON_GUID: CValue<GUID> get() = guidOf(0xdb5e0cf2u, 0xcf1fu, 0x4c18u, 0xb46cd86011d62150uL)

val SENSOR_DATA_TYPE_TIMESTAMP: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xdb5e0cf2u, 0xcf1fu, 0x4c18u, 0xb46cd86011d62150uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_DATA_TYPE_LOCATION_GUID: CValue<GUID> get() = guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL)

val SENSOR_DATA_TYPE_LATITUDE_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_DATA_TYPE_LONGITUDE_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SENSOR_DATA_TYPE_ALTITUDE_SEALEVEL_METERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val SENSOR_DATA_TYPE_ALTITUDE_ELLIPSOID_METERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val SENSOR_DATA_TYPE_SPEED_KNOTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val SENSOR_DATA_TYPE_TRUE_HEADING_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val SENSOR_DATA_TYPE_MAGNETIC_HEADING_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val SENSOR_DATA_TYPE_MAGNETIC_VARIATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val SENSOR_DATA_TYPE_FIX_QUALITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val SENSOR_DATA_TYPE_FIX_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val SENSOR_DATA_TYPE_POSITION_DILUTION_OF_PRECISION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val SENSOR_DATA_TYPE_HORIZONAL_DILUTION_OF_PRECISION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val SENSOR_DATA_TYPE_VERTICAL_DILUTION_OF_PRECISION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val SENSOR_DATA_TYPE_SATELLITES_USED_COUNT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val SENSOR_DATA_TYPE_SATELLITES_USED_PRNS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val SENSOR_DATA_TYPE_SATELLITES_IN_VIEW: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val SENSOR_DATA_TYPE_SATELLITES_IN_VIEW_PRNS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val SENSOR_DATA_TYPE_SATELLITES_IN_VIEW_ELEVATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val SENSOR_DATA_TYPE_SATELLITES_IN_VIEW_AZIMUTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val SENSOR_DATA_TYPE_SATELLITES_IN_VIEW_STN_RATIO: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val SENSOR_DATA_TYPE_ERROR_RADIUS_METERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val SENSOR_DATA_TYPE_ADDRESS1: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val SENSOR_DATA_TYPE_ADDRESS2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val SENSOR_DATA_TYPE_CITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val SENSOR_DATA_TYPE_STATE_PROVINCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val SENSOR_DATA_TYPE_POSTALCODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val SENSOR_DATA_TYPE_COUNTRY_REGION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val SENSOR_DATA_TYPE_ALTITUDE_ELLIPSOID_ERROR_METERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val SENSOR_DATA_TYPE_ALTITUDE_SEALEVEL_ERROR_METERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x1eu
}

val SENSOR_DATA_TYPE_GPS_SELECTION_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x1fu
}

val SENSOR_DATA_TYPE_GPS_OPERATION_MODE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x20u
}

val SENSOR_DATA_TYPE_GPS_STATUS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x21u
}

val SENSOR_DATA_TYPE_GEOIDAL_SEPARATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x22u
}

val SENSOR_DATA_TYPE_DGPS_DATA_AGE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x23u
}

val SENSOR_DATA_TYPE_ALTITUDE_ANTENNA_SEALEVEL_METERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x24u
}

val SENSOR_DATA_TYPE_DIFFERENTIAL_REFERENCE_STATION_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x25u
}

val SENSOR_DATA_TYPE_NMEA_SENTENCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x26u
}

val SENSOR_DATA_TYPE_SATELLITES_IN_VIEW_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x27u
}

val SENSOR_DATA_TYPE_LOCATION_SOURCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x28u
}

val SENSOR_DATA_TYPE_SATELLITES_USED_PRNS_AND_CONSTELLATIONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x55c74d8u, 0xca6fu, 0x47d6u, 0x95c61ed3637a0ff4uL).place(fmtid.ptr.reinterpret())
    pid = 0x29u
}

val SENSOR_DATA_TYPE_ENVIRONMENTAL_GUID: CValue<GUID> get() = guidOf(0x8b0aa2f1u, 0x2d57u, 0x42eeu, 0x8cc04d27622b46c4uL)

val SENSOR_DATA_TYPE_TEMPERATURE_CELSIUS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8b0aa2f1u, 0x2d57u, 0x42eeu, 0x8cc04d27622b46c4uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_DATA_TYPE_RELATIVE_HUMIDITY_PERCENT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8b0aa2f1u, 0x2d57u, 0x42eeu, 0x8cc04d27622b46c4uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SENSOR_DATA_TYPE_ATMOSPHERIC_PRESSURE_BAR: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8b0aa2f1u, 0x2d57u, 0x42eeu, 0x8cc04d27622b46c4uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val SENSOR_DATA_TYPE_WIND_DIRECTION_DEGREES_ANTICLOCKWISE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8b0aa2f1u, 0x2d57u, 0x42eeu, 0x8cc04d27622b46c4uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val SENSOR_DATA_TYPE_WIND_SPEED_METERS_PER_SECOND: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8b0aa2f1u, 0x2d57u, 0x42eeu, 0x8cc04d27622b46c4uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val SENSOR_DATA_TYPE_MOTION_GUID: CValue<GUID> get() = guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL)

val SENSOR_DATA_TYPE_ACCELERATION_X_G: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_DATA_TYPE_ACCELERATION_Y_G: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SENSOR_DATA_TYPE_ACCELERATION_Z_G: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val SENSOR_DATA_TYPE_ANGULAR_ACCELERATION_X_DEGREES_PER_SECOND_SQUARED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val SENSOR_DATA_TYPE_ANGULAR_ACCELERATION_Y_DEGREES_PER_SECOND_SQUARED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val SENSOR_DATA_TYPE_ANGULAR_ACCELERATION_Z_DEGREES_PER_SECOND_SQUARED: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val SENSOR_DATA_TYPE_SPEED_METERS_PER_SECOND: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val SENSOR_DATA_TYPE_MOTION_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val SENSOR_DATA_TYPE_ANGULAR_VELOCITY_X_DEGREES_PER_SECOND: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val SENSOR_DATA_TYPE_ANGULAR_VELOCITY_Y_DEGREES_PER_SECOND: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val SENSOR_DATA_TYPE_ANGULAR_VELOCITY_Z_DEGREES_PER_SECOND: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x3f8a69a2u, 0x7c5u, 0x4e48u, 0xa965cd797aab56d5uL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val SENSOR_DATA_TYPE_ORIENTATION_GUID: CValue<GUID> get() = guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL)

val SENSOR_DATA_TYPE_TILT_X_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_DATA_TYPE_TILT_Y_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SENSOR_DATA_TYPE_TILT_Z_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val SENSOR_DATA_TYPE_MAGNETIC_HEADING_X_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val SENSOR_DATA_TYPE_MAGNETIC_HEADING_Y_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val SENSOR_DATA_TYPE_MAGNETIC_HEADING_Z_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val SENSOR_DATA_TYPE_DISTANCE_X_METERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val SENSOR_DATA_TYPE_DISTANCE_Y_METERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val SENSOR_DATA_TYPE_DISTANCE_Z_METERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val SENSOR_DATA_TYPE_MAGNETIC_HEADING_COMPENSATED_MAGNETIC_NORTH_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val SENSOR_DATA_TYPE_MAGNETIC_HEADING_COMPENSATED_TRUE_NORTH_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val SENSOR_DATA_TYPE_MAGNETIC_HEADING_MAGNETIC_NORTH_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val SENSOR_DATA_TYPE_MAGNETIC_HEADING_TRUE_NORTH_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val SENSOR_DATA_TYPE_QUADRANT_ANGLE_DEGREES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val SENSOR_DATA_TYPE_ROTATION_MATRIX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val SENSOR_DATA_TYPE_QUATERNION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val SENSOR_DATA_TYPE_SIMPLE_DEVICE_ORIENTATION: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val SENSOR_DATA_TYPE_MAGNETIC_FIELD_STRENGTH_X_MILLIGAUSS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val SENSOR_DATA_TYPE_MAGNETIC_FIELD_STRENGTH_Y_MILLIGAUSS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val SENSOR_DATA_TYPE_MAGNETIC_FIELD_STRENGTH_Z_MILLIGAUSS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val SENSOR_DATA_TYPE_MAGNETOMETER_ACCURACY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x1637d8a2u, 0x4248u, 0x4275u, 0x865d558de84aedfduL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val SENSOR_DATA_TYPE_GUID_MECHANICAL_GUID: CValue<GUID> get() = guidOf(0x38564a7cu, 0xf2f2u, 0x49bbu, 0x9b2bba60f66a58dfuL)

val SENSOR_DATA_TYPE_BOOLEAN_SWITCH_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38564a7cu, 0xf2f2u, 0x49bbu, 0x9b2bba60f66a58dfuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_DATA_TYPE_MULTIVALUE_SWITCH_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38564a7cu, 0xf2f2u, 0x49bbu, 0x9b2bba60f66a58dfuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SENSOR_DATA_TYPE_FORCE_NEWTONS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38564a7cu, 0xf2f2u, 0x49bbu, 0x9b2bba60f66a58dfuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val SENSOR_DATA_TYPE_ABSOLUTE_PRESSURE_PASCAL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38564a7cu, 0xf2f2u, 0x49bbu, 0x9b2bba60f66a58dfuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val SENSOR_DATA_TYPE_GAUGE_PRESSURE_PASCAL: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38564a7cu, 0xf2f2u, 0x49bbu, 0x9b2bba60f66a58dfuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val SENSOR_DATA_TYPE_STRAIN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38564a7cu, 0xf2f2u, 0x49bbu, 0x9b2bba60f66a58dfuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val SENSOR_DATA_TYPE_WEIGHT_KILOGRAMS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38564a7cu, 0xf2f2u, 0x49bbu, 0x9b2bba60f66a58dfuL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val SENSOR_DATA_TYPE_BOOLEAN_SWITCH_ARRAY_STATES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x38564a7cu, 0xf2f2u, 0x49bbu, 0x9b2bba60f66a58dfuL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val SENSOR_DATA_TYPE_BIOMETRIC_GUID: CValue<GUID> get() = guidOf(0x2299288au, 0x6d9eu, 0x4b0bu, 0xb7ec3528f89e40afuL)

val SENSOR_DATA_TYPE_HUMAN_PRESENCE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2299288au, 0x6d9eu, 0x4b0bu, 0xb7ec3528f89e40afuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_DATA_TYPE_HUMAN_PROXIMITY_METERS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2299288au, 0x6d9eu, 0x4b0bu, 0xb7ec3528f89e40afuL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SENSOR_DATA_TYPE_TOUCH_STATE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x2299288au, 0x6d9eu, 0x4b0bu, 0xb7ec3528f89e40afuL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val SENSOR_DATA_TYPE_LIGHT_GUID: CValue<GUID> get() = guidOf(0xe4c77ce2u, 0xdcb7u, 0x46e9u, 0x84394fec548833a6uL)

val SENSOR_DATA_TYPE_LIGHT_LEVEL_LUX: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe4c77ce2u, 0xdcb7u, 0x46e9u, 0x84394fec548833a6uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_DATA_TYPE_LIGHT_TEMPERATURE_KELVIN: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe4c77ce2u, 0xdcb7u, 0x46e9u, 0x84394fec548833a6uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SENSOR_DATA_TYPE_LIGHT_CHROMACITY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe4c77ce2u, 0xdcb7u, 0x46e9u, 0x84394fec548833a6uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val SENSOR_DATA_TYPE_SCANNER_GUID: CValue<GUID> get() = guidOf(0xd7a59a3cu, 0x3421u, 0x44abu, 0x8d3a9de8ab6c4caeuL)

val SENSOR_DATA_TYPE_RFID_TAG_40_BIT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xd7a59a3cu, 0x3421u, 0x44abu, 0x8d3a9de8ab6c4caeuL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_DATA_TYPE_ELECTRICAL_GUID: CValue<GUID> get() = guidOf(0xbbb246d1u, 0xe242u, 0x4780u, 0xa2d3cded84f35842uL)

val SENSOR_DATA_TYPE_VOLTAGE_VOLTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbbb246d1u, 0xe242u, 0x4780u, 0xa2d3cded84f35842uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_DATA_TYPE_CURRENT_AMPS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbbb246d1u, 0xe242u, 0x4780u, 0xa2d3cded84f35842uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SENSOR_DATA_TYPE_CAPACITANCE_FARAD: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbbb246d1u, 0xe242u, 0x4780u, 0xa2d3cded84f35842uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val SENSOR_DATA_TYPE_RESISTANCE_OHMS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbbb246d1u, 0xe242u, 0x4780u, 0xa2d3cded84f35842uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val SENSOR_DATA_TYPE_INDUCTANCE_HENRY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbbb246d1u, 0xe242u, 0x4780u, 0xa2d3cded84f35842uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val SENSOR_DATA_TYPE_ELECTRICAL_POWER_WATTS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbbb246d1u, 0xe242u, 0x4780u, 0xa2d3cded84f35842uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val SENSOR_DATA_TYPE_ELECTRICAL_PERCENT_OF_RANGE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbbb246d1u, 0xe242u, 0x4780u, 0xa2d3cded84f35842uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val SENSOR_DATA_TYPE_ELECTRICAL_FREQUENCY_HERTZ: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xbbb246d1u, 0xe242u, 0x4780u, 0xa2d3cded84f35842uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val SENSOR_DATA_TYPE_CUSTOM_GUID: CValue<GUID> get() = guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL)

val SENSOR_DATA_TYPE_CUSTOM_USAGE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val SENSOR_DATA_TYPE_CUSTOM_BOOLEAN_ARRAY: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE1: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE2: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE3: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE4: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE5: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0xbu
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE6: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0xcu
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE7: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0xdu
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE8: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE9: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE10: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE11: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x11u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE12: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x12u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE13: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x13u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE14: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x14u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE15: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x15u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE16: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x16u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE17: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x17u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE18: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x18u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE19: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x19u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE20: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x1au
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE21: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x1bu
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE22: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x1cu
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE23: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x1du
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE24: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x1eu
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE25: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x1fu
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE26: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x20u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE27: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x21u
}

val SENSOR_DATA_TYPE_CUSTOM_VALUE28: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xb14c764fu, 0x7cfu, 0x41e8u, 0x9d82ebe3d0776a6fuL).place(fmtid.ptr.reinterpret())
    pid = 0x22u
}

val SENSOR_PROPERTY_TEST_GUID: CValue<GUID> get() = guidOf(0xe1e962f4u, 0x6e65u, 0x45f7u, 0x9c36d487b7b1bd34uL)

val SENSOR_PROPERTY_CLEAR_ASSISTANCE_DATA: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe1e962f4u, 0x6e65u, 0x45f7u, 0x9c36d487b7b1bd34uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SENSOR_PROPERTY_TURN_ON_OFF_NMEA: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0xe1e962f4u, 0x6e65u, 0x45f7u, 0x9c36d487b7b1bd34uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

const val GNSS_CLEAR_ALL_ASSISTANCE_DATA: UInt = 0x1u

val GUID_SensorCategory_All: CValue<GUID> get() = guidOf(0xc317c286u, 0xc468u, 0x4288u, 0x9975d4c4587c442cuL)

val GUID_SensorCategory_Biometric: CValue<GUID> get() = guidOf(0xca19690fu, 0xa2c7u, 0x477du, 0xa99e99ec6e2b5648uL)

val GUID_SensorCategory_Electrical: CValue<GUID> get() = guidOf(0xfb73fcd8u, 0xfc4au, 0x483cu, 0xac5827b691c6beffuL)

val GUID_SensorCategory_Environmental: CValue<GUID> get() = guidOf(0x323439aau, 0x7f66u, 0x492bu, 0xba0c73e9aa0a65d5uL)

val GUID_SensorCategory_Light: CValue<GUID> get() = guidOf(0x17a665c0u, 0x9063u, 0x4216u, 0xb2025c7a255e18ceuL)

val GUID_SensorCategory_Location: CValue<GUID> get() = guidOf(0xbfa794e4u, 0xf964u, 0x4fdbu, 0x90f651056bfe4b44uL)

val GUID_SensorCategory_Mechanical: CValue<GUID> get() = guidOf(0x8d131d68u, 0x8ef7u, 0x4656u, 0x80b5cccbd93791c5uL)

val GUID_SensorCategory_Motion: CValue<GUID> get() = guidOf(0xcd09daf1u, 0x3b2eu, 0x4c3du, 0xb598b5e5ff93fd46uL)

val GUID_SensorCategory_Orientation: CValue<GUID> get() = guidOf(0x9e6c04b6u, 0x96feu, 0x4954u, 0xb72668682a473f69uL)

val GUID_SensorCategory_Other: CValue<GUID> get() = guidOf(0x2c90e7a9u, 0xf4c9u, 0x4fa2u, 0xaf3756d471fe5a3duL)

val GUID_SensorCategory_PersonalActivity: CValue<GUID> get() = guidOf(0xf1609081u, 0x1e12u, 0x412bu, 0xa14dcbb0e95bd2e5uL)

val GUID_SensorCategory_Scanner: CValue<GUID> get() = guidOf(0xb000e77eu, 0xf5b5u, 0x420fu, 0x815d0270a726f270uL)

val GUID_SensorCategory_Unsupported: CValue<GUID> get() = guidOf(0x2beae7fau, 0x19b0u, 0x48c5u, 0xa1f6b5480dc206b0uL)

val GUID_SensorType_Accelerometer3D: CValue<GUID> get() = guidOf(0xc2fb0f5fu, 0xe2d2u, 0x4c78u, 0xbcd0352a9582819duL)

val GUID_SensorType_ActivityDetection: CValue<GUID> get() = guidOf(0x9d9e0118u, 0x1807u, 0x4f2eu, 0x96e42ce57142e196uL)

val GUID_SensorType_AmbientLight: CValue<GUID> get() = guidOf(0x97f115c8u, 0x599au, 0x4153u, 0x8894d2d12899918auL)

val GUID_SensorType_Barometer: CValue<GUID> get() = guidOf(0xe903829u, 0xff8au, 0x4a93u, 0x97df3dcbde402288uL)

val GUID_SensorType_Custom: CValue<GUID> get() = guidOf(0xe83af229u, 0x8640u, 0x4d18u, 0xa213e22675ebb2c3uL)

val GUID_SensorType_FloorElevation: CValue<GUID> get() = guidOf(0xade4987fu, 0x7ac4u, 0x4dfau, 0x97220a027181c747uL)

val GUID_SensorType_GeomagneticOrientation: CValue<GUID> get() = guidOf(0xe77195f8u, 0x2d1fu, 0x4823u, 0x971b1c4467556c9duL)

val GUID_SensorType_GravityVector: CValue<GUID> get() = guidOf(0x3b52c73u, 0xbb76u, 0x463fu, 0x952438de76eb700buL)

val GUID_SensorType_Gyrometer3D: CValue<GUID> get() = guidOf(0x9485f5au, 0x759eu, 0x42c2u, 0xbd4ba349b75c8643uL)

val GUID_SensorType_Humidity: CValue<GUID> get() = guidOf(0x5c72bf67u, 0xbd7eu, 0x4257u, 0x990b98a3ba3b400auL)

val GUID_SensorType_LinearAccelerometer: CValue<GUID> get() = guidOf(0x38b0283u, 0x97b4u, 0x41c8u, 0xbc245ff1aa48fec7uL)

val GUID_SensorType_Magnetometer3D: CValue<GUID> get() = guidOf(0x55e5effbu, 0x15c7u, 0x40dfu, 0x8698a84b7c863c53uL)

val GUID_SensorType_Orientation: CValue<GUID> get() = guidOf(0xcdb5d8f7u, 0x3cfdu, 0x41c8u, 0x8542cce622cf5d6euL)

val GUID_SensorType_Pedometer: CValue<GUID> get() = guidOf(0xb19f89afu, 0xe3ebu, 0x444bu, 0x8dea202575a71599uL)

val GUID_SensorType_Proximity: CValue<GUID> get() = guidOf(0x5220dae9u, 0x3179u, 0x4430u, 0x9f9006266d2a34deuL)

val GUID_SensorType_RelativeOrientation: CValue<GUID> get() = guidOf(0x40993b51u, 0x4706u, 0x44dcu, 0x98d5c920c037ffabuL)

val GUID_SensorType_SimpleDeviceOrientation: CValue<GUID> get() = guidOf(0x86a19291u, 0x482u, 0x402cu, 0xbf4caddac52b1c39uL)

val GUID_SensorType_Temperature: CValue<GUID> get() = guidOf(0x4fd0ec4u, 0xd5dau, 0x45fau, 0x95a95db38ee19306uL)

val GUID_SensorType_HingeAngle: CValue<GUID> get() = guidOf(0x82358065u, 0xf4c4u, 0x4da1u, 0xb27213c23332a207uL)

const val SENSOR_PROPERTY_LIST_HEADER_SIZE: UInt = 0x8u

fun GetPerformanceTime(TimeMs: CPointer<*>?): Int = proc(procs, 0, "SensorsUtilsV2.dll", "GetPerformanceTime").toCPointer<CFunction<(Long) -> Int>>()!!(address(TimeMs))

fun GetPerformanceTime(TimeMs: CValuesRef<*>?): Int = memScoped { GetPerformanceTime(TimeMs?.getPointer(this)) }

fun InitPropVariantFromFloat(fltVal: Float, ppropvar: CPointer<*>?): Int = proc(procs, 1, "SensorsUtilsV2.dll", "InitPropVariantFromFloat").toCPointer<CFunction<(Float, Long) -> Int>>()!!(fltVal, address(ppropvar))

fun InitPropVariantFromFloat(fltVal: Float, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromFloat(fltVal, ppropvar?.getPointer(this)) }

fun PropKeyFindKeyGetPropVariant(pList: CPointer<*>?, pKey: CPointer<*>?, TypeCheck: UByte, pValue: CPointer<*>?): Int = proc(procs, 2, "SensorsUtilsV2.dll", "PropKeyFindKeyGetPropVariant").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pList), address(pKey), TypeCheck.toInt(), address(pValue))

fun PropKeyFindKeyGetPropVariant(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, TypeCheck: UByte, pValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetPropVariant(pList?.getPointer(this), pKey?.getPointer(this), TypeCheck, pValue?.getPointer(this)) }

fun PropKeyFindKeySetPropVariant(pList: CPointer<*>?, pKey: CPointer<*>?, TypeCheck: UByte, pValue: CPointer<*>?): Int = proc(procs, 3, "SensorsUtilsV2.dll", "PropKeyFindKeySetPropVariant").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pList), address(pKey), TypeCheck.toInt(), address(pValue))

fun PropKeyFindKeySetPropVariant(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, TypeCheck: UByte, pValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeySetPropVariant(pList?.getPointer(this), pKey?.getPointer(this), TypeCheck, pValue?.getPointer(this)) }

fun PropKeyFindKeyGetFileTime(pList: CPointer<*>?, pKey: CPointer<*>?, pRetValue: CPointer<*>?): Int = proc(procs, 4, "SensorsUtilsV2.dll", "PropKeyFindKeyGetFileTime").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pList), address(pKey), address(pRetValue))

fun PropKeyFindKeyGetFileTime(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetFileTime(pList?.getPointer(this), pKey?.getPointer(this), pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetGuid(pList: CPointer<*>?, pKey: CPointer<*>?, pRetValue: CPointer<*>?): Int = proc(procs, 5, "SensorsUtilsV2.dll", "PropKeyFindKeyGetGuid").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pList), address(pKey), address(pRetValue))

fun PropKeyFindKeyGetGuid(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetGuid(pList?.getPointer(this), pKey?.getPointer(this), pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetBool(pList: CPointer<*>?, pKey: CPointer<*>?, pRetValue: CPointer<*>?): Int = proc(procs, 6, "SensorsUtilsV2.dll", "PropKeyFindKeyGetBool").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pList), address(pKey), address(pRetValue))

fun PropKeyFindKeyGetBool(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetBool(pList?.getPointer(this), pKey?.getPointer(this), pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetUlong(pList: CPointer<*>?, pKey: CPointer<*>?, pRetValue: CPointer<*>?): Int = proc(procs, 7, "SensorsUtilsV2.dll", "PropKeyFindKeyGetUlong").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pList), address(pKey), address(pRetValue))

fun PropKeyFindKeyGetUlong(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetUlong(pList?.getPointer(this), pKey?.getPointer(this), pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetUshort(pList: CPointer<*>?, pKey: CPointer<*>?, pRetValue: CPointer<*>?): Int = proc(procs, 8, "SensorsUtilsV2.dll", "PropKeyFindKeyGetUshort").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pList), address(pKey), address(pRetValue))

fun PropKeyFindKeyGetUshort(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetUshort(pList?.getPointer(this), pKey?.getPointer(this), pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetFloat(pList: CPointer<*>?, pKey: CPointer<*>?, pRetValue: CPointer<*>?): Int = proc(procs, 9, "SensorsUtilsV2.dll", "PropKeyFindKeyGetFloat").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pList), address(pKey), address(pRetValue))

fun PropKeyFindKeyGetFloat(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetFloat(pList?.getPointer(this), pKey?.getPointer(this), pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetDouble(pList: CPointer<*>?, pKey: CPointer<*>?, pRetValue: CPointer<*>?): Int = proc(procs, 10, "SensorsUtilsV2.dll", "PropKeyFindKeyGetDouble").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pList), address(pKey), address(pRetValue))

fun PropKeyFindKeyGetDouble(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetDouble(pList?.getPointer(this), pKey?.getPointer(this), pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetInt32(pList: CPointer<*>?, pKey: CPointer<*>?, pRetValue: CPointer<*>?): Int = proc(procs, 11, "SensorsUtilsV2.dll", "PropKeyFindKeyGetInt32").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pList), address(pKey), address(pRetValue))

fun PropKeyFindKeyGetInt32(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetInt32(pList?.getPointer(this), pKey?.getPointer(this), pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetInt64(pList: CPointer<*>?, pKey: CPointer<*>?, pRetValue: CPointer<*>?): Int = proc(procs, 12, "SensorsUtilsV2.dll", "PropKeyFindKeyGetInt64").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pList), address(pKey), address(pRetValue))

fun PropKeyFindKeyGetInt64(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetInt64(pList?.getPointer(this), pKey?.getPointer(this), pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetNthUlong(pList: CPointer<*>?, pKey: CPointer<*>?, Occurrence: UInt, pRetValue: CPointer<*>?): Int = proc(procs, 13, "SensorsUtilsV2.dll", "PropKeyFindKeyGetNthUlong").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pList), address(pKey), Occurrence.toInt(), address(pRetValue))

fun PropKeyFindKeyGetNthUlong(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, Occurrence: UInt, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetNthUlong(pList?.getPointer(this), pKey?.getPointer(this), Occurrence, pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetNthUshort(pList: CPointer<*>?, pKey: CPointer<*>?, Occurrence: UInt, pRetValue: CPointer<*>?): Int = proc(procs, 14, "SensorsUtilsV2.dll", "PropKeyFindKeyGetNthUshort").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pList), address(pKey), Occurrence.toInt(), address(pRetValue))

fun PropKeyFindKeyGetNthUshort(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, Occurrence: UInt, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetNthUshort(pList?.getPointer(this), pKey?.getPointer(this), Occurrence, pRetValue?.getPointer(this)) }

fun PropKeyFindKeyGetNthInt64(pList: CPointer<*>?, pKey: CPointer<*>?, Occurrence: UInt, pRetValue: CPointer<*>?): Int = proc(procs, 15, "SensorsUtilsV2.dll", "PropKeyFindKeyGetNthInt64").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pList), address(pKey), Occurrence.toInt(), address(pRetValue))

fun PropKeyFindKeyGetNthInt64(pList: CValuesRef<*>?, pKey: CValuesRef<*>?, Occurrence: UInt, pRetValue: CValuesRef<*>?): Int = memScoped { PropKeyFindKeyGetNthInt64(pList?.getPointer(this), pKey?.getPointer(this), Occurrence, pRetValue?.getPointer(this)) }

fun IsKeyPresentInPropertyList(pList: CPointer<*>?, pKey: CPointer<*>?): UByte = proc(procs, 16, "SensorsUtilsV2.dll", "IsKeyPresentInPropertyList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pList), address(pKey)).toUByte()

fun IsKeyPresentInPropertyList(pList: CValuesRef<*>?, pKey: CValuesRef<*>?): UByte = memScoped { IsKeyPresentInPropertyList(pList?.getPointer(this), pKey?.getPointer(this)) }

fun IsKeyPresentInCollectionList(pList: CPointer<*>?, pKey: CPointer<*>?): UByte = proc(procs, 17, "SensorsUtilsV2.dll", "IsKeyPresentInCollectionList").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pList), address(pKey)).toUByte()

fun IsKeyPresentInCollectionList(pList: CValuesRef<*>?, pKey: CValuesRef<*>?): UByte = memScoped { IsKeyPresentInCollectionList(pList?.getPointer(this), pKey?.getPointer(this)) }

fun IsCollectionListSame(ListA: CPointer<*>?, ListB: CPointer<*>?): UByte = proc(procs, 18, "SensorsUtilsV2.dll", "IsCollectionListSame").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ListA), address(ListB)).toUByte()

fun IsCollectionListSame(ListA: CValuesRef<*>?, ListB: CValuesRef<*>?): UByte = memScoped { IsCollectionListSame(ListA?.getPointer(this), ListB?.getPointer(this)) }

fun PropVariantGetInformation(PropVariantValue: CPointer<*>?, PropVariantOffset: CPointer<*>?, PropVariantSize: CPointer<*>?, PropVariantPointer: CPointer<*>?, RemappedType: CPointer<*>?): Int = proc(procs, 19, "SensorsUtilsV2.dll", "PropVariantGetInformation").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(PropVariantValue), address(PropVariantOffset), address(PropVariantSize), address(PropVariantPointer), address(RemappedType))

fun PropVariantGetInformation(PropVariantValue: CValuesRef<*>?, PropVariantOffset: CValuesRef<*>?, PropVariantSize: CValuesRef<*>?, PropVariantPointer: CValuesRef<*>?, RemappedType: CValuesRef<*>?): Int = memScoped { PropVariantGetInformation(PropVariantValue?.getPointer(this), PropVariantOffset?.getPointer(this), PropVariantSize?.getPointer(this), PropVariantPointer?.getPointer(this), RemappedType?.getPointer(this)) }

fun PropertiesListCopy(Target: CPointer<*>?, Source: CPointer<*>?): Int = proc(procs, 20, "SensorsUtilsV2.dll", "PropertiesListCopy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Target), address(Source))

fun PropertiesListCopy(Target: CValuesRef<*>?, Source: CValuesRef<*>?): Int = memScoped { PropertiesListCopy(Target?.getPointer(this), Source?.getPointer(this)) }

fun PropertiesListGetFillableCount(BufferSizeBytes: UInt): UInt = proc(procs, 21, "SensorsUtilsV2.dll", "PropertiesListGetFillableCount").toCPointer<CFunction<(Int) -> Int>>()!!(BufferSizeBytes.toInt()).toUInt()

fun CollectionsListGetMarshalledSize(Collection: CPointer<*>?): UInt = proc(procs, 22, "SensorsUtilsV2.dll", "CollectionsListGetMarshalledSize").toCPointer<CFunction<(Long) -> Int>>()!!(address(Collection)).toUInt()

fun CollectionsListGetMarshalledSize(Collection: CValuesRef<*>?): UInt = memScoped { CollectionsListGetMarshalledSize(Collection?.getPointer(this)) }

fun CollectionsListCopyAndMarshall(Target: CPointer<*>?, Source: CPointer<*>?): Int = proc(procs, 23, "SensorsUtilsV2.dll", "CollectionsListCopyAndMarshall").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Target), address(Source))

fun CollectionsListCopyAndMarshall(Target: CValuesRef<*>?, Source: CValuesRef<*>?): Int = memScoped { CollectionsListCopyAndMarshall(Target?.getPointer(this), Source?.getPointer(this)) }

fun CollectionsListMarshall(Target: CPointer<*>?): Int = proc(procs, 24, "SensorsUtilsV2.dll", "CollectionsListMarshall").toCPointer<CFunction<(Long) -> Int>>()!!(address(Target))

fun CollectionsListMarshall(Target: CValuesRef<*>?): Int = memScoped { CollectionsListMarshall(Target?.getPointer(this)) }

fun CollectionsListGetMarshalledSizeWithoutSerialization(Collection: CPointer<*>?): UInt = proc(procs, 25, "SensorsUtilsV2.dll", "CollectionsListGetMarshalledSizeWithoutSerialization").toCPointer<CFunction<(Long) -> Int>>()!!(address(Collection)).toUInt()

fun CollectionsListGetMarshalledSizeWithoutSerialization(Collection: CValuesRef<*>?): UInt = memScoped { CollectionsListGetMarshalledSizeWithoutSerialization(Collection?.getPointer(this)) }

fun CollectionsListUpdateMarshalledPointer(Collection: CPointer<*>?): Int = proc(procs, 26, "SensorsUtilsV2.dll", "CollectionsListUpdateMarshalledPointer").toCPointer<CFunction<(Long) -> Int>>()!!(address(Collection))

fun CollectionsListUpdateMarshalledPointer(Collection: CValuesRef<*>?): Int = memScoped { CollectionsListUpdateMarshalledPointer(Collection?.getPointer(this)) }

fun SerializationBufferAllocate(SizeInBytes: UInt, pBuffer: CPointer<*>?): Int = proc(procs, 27, "SensorsUtilsV2.dll", "SerializationBufferAllocate").toCPointer<CFunction<(Int, Long) -> Int>>()!!(SizeInBytes.toInt(), address(pBuffer))

fun SerializationBufferAllocate(SizeInBytes: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { SerializationBufferAllocate(SizeInBytes, pBuffer?.getPointer(this)) }

fun SerializationBufferFree(Buffer: CPointer<*>?): Unit = proc(procs, 28, "SensorsUtilsV2.dll", "SerializationBufferFree").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Buffer))

fun SerializationBufferFree(Buffer: CValuesRef<*>?): Unit = memScoped { SerializationBufferFree(Buffer?.getPointer(this)) }

fun CollectionsListGetSerializedSize(Collection: CPointer<*>?): UInt = proc(procs, 29, "SensorsUtilsV2.dll", "CollectionsListGetSerializedSize").toCPointer<CFunction<(Long) -> Int>>()!!(address(Collection)).toUInt()

fun CollectionsListGetSerializedSize(Collection: CValuesRef<*>?): UInt = memScoped { CollectionsListGetSerializedSize(Collection?.getPointer(this)) }

fun CollectionsListSerializeToBuffer(SourceCollection: CPointer<*>?, TargetBufferSizeInBytes: UInt, TargetBuffer: CPointer<*>?): Int = proc(procs, 30, "SensorsUtilsV2.dll", "CollectionsListSerializeToBuffer").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(SourceCollection), TargetBufferSizeInBytes.toInt(), address(TargetBuffer))

fun CollectionsListSerializeToBuffer(SourceCollection: CValuesRef<*>?, TargetBufferSizeInBytes: UInt, TargetBuffer: CValuesRef<*>?): Int = memScoped { CollectionsListSerializeToBuffer(SourceCollection?.getPointer(this), TargetBufferSizeInBytes, TargetBuffer?.getPointer(this)) }

fun CollectionsListAllocateBufferAndSerialize(SourceCollection: CPointer<*>?, pTargetBufferSizeInBytes: CPointer<*>?, pTargetBuffer: CPointer<*>?): Int = proc(procs, 31, "SensorsUtilsV2.dll", "CollectionsListAllocateBufferAndSerialize").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(SourceCollection), address(pTargetBufferSizeInBytes), address(pTargetBuffer))

fun CollectionsListAllocateBufferAndSerialize(SourceCollection: CValuesRef<*>?, pTargetBufferSizeInBytes: CValuesRef<*>?, pTargetBuffer: CValuesRef<*>?): Int = memScoped { CollectionsListAllocateBufferAndSerialize(SourceCollection?.getPointer(this), pTargetBufferSizeInBytes?.getPointer(this), pTargetBuffer?.getPointer(this)) }

fun CollectionsListDeserializeFromBuffer(SourceBufferSizeInBytes: UInt, SourceBuffer: CPointer<*>?, TargetCollection: CPointer<*>?): Int = proc(procs, 32, "SensorsUtilsV2.dll", "CollectionsListDeserializeFromBuffer").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(SourceBufferSizeInBytes.toInt(), address(SourceBuffer), address(TargetCollection))

fun CollectionsListDeserializeFromBuffer(SourceBufferSizeInBytes: UInt, SourceBuffer: CValuesRef<*>?, TargetCollection: CValuesRef<*>?): Int = memScoped { CollectionsListDeserializeFromBuffer(SourceBufferSizeInBytes, SourceBuffer?.getPointer(this), TargetCollection?.getPointer(this)) }

fun SensorCollectionGetAt(Index: UInt, pSensorsList: CPointer<*>?, pKey: CPointer<*>?, pValue: CPointer<*>?): Int = proc(procs, 33, "SensorsUtilsV2.dll", "SensorCollectionGetAt").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(Index.toInt(), address(pSensorsList), address(pKey), address(pValue))

fun SensorCollectionGetAt(Index: UInt, pSensorsList: CValuesRef<*>?, pKey: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { SensorCollectionGetAt(Index, pSensorsList?.getPointer(this), pKey?.getPointer(this), pValue?.getPointer(this)) }

fun CollectionsListGetFillableCount(BufferSizeBytes: UInt): UInt = proc(procs, 34, "SensorsUtilsV2.dll", "CollectionsListGetFillableCount").toCPointer<CFunction<(Int) -> Int>>()!!(BufferSizeBytes.toInt()).toUInt()

fun EvaluateActivityThresholds(newSample: CPointer<*>?, oldSample: CPointer<*>?, thresholds: CPointer<*>?): UByte = proc(procs, 35, "SensorsUtilsV2.dll", "EvaluateActivityThresholds").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(newSample), address(oldSample), address(thresholds)).toUByte()

fun EvaluateActivityThresholds(newSample: CValuesRef<*>?, oldSample: CValuesRef<*>?, thresholds: CValuesRef<*>?): UByte = memScoped { EvaluateActivityThresholds(newSample?.getPointer(this), oldSample?.getPointer(this), thresholds?.getPointer(this)) }

fun CollectionsListSortSubscribedActivitiesByConfidence(thresholds: CPointer<*>?, pCollection: CPointer<*>?): Int = proc(procs, 36, "SensorsUtilsV2.dll", "CollectionsListSortSubscribedActivitiesByConfidence").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(thresholds), address(pCollection))

fun CollectionsListSortSubscribedActivitiesByConfidence(thresholds: CValuesRef<*>?, pCollection: CValuesRef<*>?): Int = memScoped { CollectionsListSortSubscribedActivitiesByConfidence(thresholds?.getPointer(this), pCollection?.getPointer(this)) }

fun InitPropVariantFromCLSIDArray(members: CPointer<*>?, size: UInt, ppropvar: CPointer<*>?): Int = proc(procs, 37, "SensorsUtilsV2.dll", "InitPropVariantFromCLSIDArray").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(members), size.toInt(), address(ppropvar))

fun InitPropVariantFromCLSIDArray(members: CValuesRef<*>?, size: UInt, ppropvar: CValuesRef<*>?): Int = memScoped { InitPropVariantFromCLSIDArray(members?.getPointer(this), size, ppropvar?.getPointer(this)) }

fun IsSensorSubscribed(subscriptionList: CPointer<*>?, currentType: CValue<GUID>): UByte = memScoped { proc(procs, 38, "SensorsUtilsV2.dll", "IsSensorSubscribed").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(subscriptionList), byValue(currentType.getPointer(this), sizeOf<GUID>())).toUByte() }

fun IsSensorSubscribed(subscriptionList: CValuesRef<*>?, currentType: CValue<GUID>): UByte = memScoped { IsSensorSubscribed(subscriptionList?.getPointer(this), currentType) }

fun IsGUIDPresentInList(guidArray: CPointer<*>?, arrayLength: UInt, guidElem: CPointer<*>?): UByte = proc(procs, 39, "SensorsUtilsV2.dll", "IsGUIDPresentInList").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(guidArray), arrayLength.toInt(), address(guidElem)).toUByte()

fun IsGUIDPresentInList(guidArray: CValuesRef<*>?, arrayLength: UInt, guidElem: CValuesRef<*>?): UByte = memScoped { IsGUIDPresentInList(guidArray?.getPointer(this), arrayLength, guidElem?.getPointer(this)) }

typealias ELEVATION_CHANGE_MODE = Int

const val ElevationChangeMode_Unknown: Int = 0

const val ElevationChangeMode_Elevator: Int = 1

const val ElevationChangeMode_Stepping: Int = 2

const val ElevationChangeMode_Max: Int = 3

const val ElevationChangeMode_Force_Dword: Int = -1

typealias HUMAN_PRESENCE_DETECTION_TYPE = Int

const val HumanPresenceDetectionType_Undefined: Int = 0

const val HumanPresenceDetectionType_VendorDefinedNonBiometric: Int = 1

const val HumanPresenceDetectionType_VendorDefinedBiometric: Int = 2

const val HumanPresenceDetectionType_FacialBiometric: Int = 4

const val HumanPresenceDetectionType_AudioBiometric: Int = 8

const val HumanPresenceDetectionType_Force_Dword: Int = -1

typealias HUMAN_PRESENCE_DETECTION_TYPE_COUNT = Int

const val HumanPresenceDetectionTypeCount: Int = 4

private fun abiILocationPermissions_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILocationPermissions_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ILocationPermissions(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetGlobalLocationPermission(pfEnabled: CPointer<*>?): Int = checkHresult(abiILocationPermissions_3(ptr, pfEnabled))
    fun GetGlobalLocationPermission(pfEnabled: CValuesRef<*>?): Int = memScoped { GetGlobalLocationPermission(pfEnabled?.getPointer(this)) }
    fun CheckLocationCapability(dwClientThreadId: UInt): Int = checkHresult(abiILocationPermissions_4(ptr, dwClientThreadId))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5fb0a7fu, 0xe74eu, 0x44f5u, 0x8e024806863a274fuL)
    }
}

interface ILocationPermissionsImpl {
    fun GetGlobalLocationPermission(pfEnabled: COpaquePointer?): Int
    fun CheckLocationCapability(dwClientThreadId: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5fb0a7fu, 0xe74eu, 0x44f5u, 0x8e024806863a274fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd5fb0a7fu, 0xe74eu, 0x44f5u, 0x8e024806863a274fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ILocationPermissionsImpl).GetGlobalLocationPermission(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ILocationPermissionsImpl).CheckLocationCapability(a0) } },
            ))
        }
    }
}

private fun abiISensor_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensor_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensor_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensor_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensor_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensor_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensor_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensor_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensor_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensor_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensor_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISensor_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISensor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetID(pID: CPointer<*>?): Int = checkHresult(abiISensor_3(ptr, pID))
    fun GetID(pID: CValuesRef<*>?): Int = memScoped { GetID(pID?.getPointer(this)) }
    fun GetCategory(pSensorCategory: CPointer<*>?): Int = checkHresult(abiISensor_4(ptr, pSensorCategory))
    fun GetCategory(pSensorCategory: CValuesRef<*>?): Int = memScoped { GetCategory(pSensorCategory?.getPointer(this)) }
    fun GetType(pSensorType: CPointer<*>?): Int = checkHresult(abiISensor_5(ptr, pSensorType))
    fun GetType(pSensorType: CValuesRef<*>?): Int = memScoped { GetType(pSensorType?.getPointer(this)) }
    fun GetFriendlyName(pFriendlyName: CPointer<*>?): Int = checkHresult(abiISensor_6(ptr, pFriendlyName))
    fun GetFriendlyName(pFriendlyName: CValuesRef<*>?): Int = memScoped { GetFriendlyName(pFriendlyName?.getPointer(this)) }
    fun GetProperty(key: CPointer<*>?, pProperty: CPointer<*>?): Int = checkHresult(abiISensor_7(ptr, key, pProperty))
    fun GetProperty(key: CValuesRef<*>?, pProperty: CValuesRef<*>?): Int = memScoped { GetProperty(key?.getPointer(this), pProperty?.getPointer(this)) }
    fun GetProperties(pKeys: CPointer<*>?, ppProperties: CPointer<*>?): Int = checkHresult(abiISensor_8(ptr, pKeys, ppProperties))
    fun GetProperties(pKeys: CValuesRef<*>?, ppProperties: CValuesRef<*>?): Int = memScoped { GetProperties(pKeys?.getPointer(this), ppProperties?.getPointer(this)) }
    fun GetSupportedDataFields(ppDataFields: CPointer<*>?): Int = checkHresult(abiISensor_9(ptr, ppDataFields))
    fun GetSupportedDataFields(ppDataFields: CValuesRef<*>?): Int = memScoped { GetSupportedDataFields(ppDataFields?.getPointer(this)) }
    fun SetProperties(pProperties: CPointer<*>?, ppResults: CPointer<*>?): Int = checkHresult(abiISensor_10(ptr, pProperties, ppResults))
    fun SetProperties(pProperties: CValuesRef<*>?, ppResults: CValuesRef<*>?): Int = memScoped { SetProperties(pProperties?.getPointer(this), ppResults?.getPointer(this)) }
    fun SupportsDataField(key: CPointer<*>?, pIsSupported: CPointer<*>?): Int = checkHresult(abiISensor_11(ptr, key, pIsSupported))
    fun SupportsDataField(key: CValuesRef<*>?, pIsSupported: CValuesRef<*>?): Int = memScoped { SupportsDataField(key?.getPointer(this), pIsSupported?.getPointer(this)) }
    fun GetState(pState: CPointer<*>?): Int = checkHresult(abiISensor_12(ptr, pState))
    fun GetState(pState: CValuesRef<*>?): Int = memScoped { GetState(pState?.getPointer(this)) }
    fun GetData(ppDataReport: CPointer<*>?): Int = checkHresult(abiISensor_13(ptr, ppDataReport))
    fun GetData(ppDataReport: CValuesRef<*>?): Int = memScoped { GetData(ppDataReport?.getPointer(this)) }
    fun SupportsEvent(eventGuid: CPointer<*>?, pIsSupported: CPointer<*>?): Int = checkHresult(abiISensor_14(ptr, eventGuid, pIsSupported))
    fun SupportsEvent(eventGuid: CValuesRef<*>?, pIsSupported: CValuesRef<*>?): Int = memScoped { SupportsEvent(eventGuid?.getPointer(this), pIsSupported?.getPointer(this)) }
    fun GetEventInterest(ppValues: CPointer<*>?, pCount: CPointer<*>?): Int = checkHresult(abiISensor_15(ptr, ppValues, pCount))
    fun GetEventInterest(ppValues: CValuesRef<*>?, pCount: CValuesRef<*>?): Int = memScoped { GetEventInterest(ppValues?.getPointer(this), pCount?.getPointer(this)) }
    fun SetEventInterest(pValues: CPointer<*>?, count: UInt): Int = checkHresult(abiISensor_16(ptr, pValues, count))
    fun SetEventInterest(pValues: CValuesRef<*>?, count: UInt): Int = memScoped { SetEventInterest(pValues?.getPointer(this), count) }
    fun SetEventSink(pEvents: CPointer<*>?): Int = checkHresult(abiISensor_17(ptr, pEvents))
    fun SetEventSink(pEvents: CValuesRef<*>?): Int = memScoped { SetEventSink(pEvents?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fa08f80u, 0x2657u, 0x458eu, 0xaf7546f73fa6ac5cuL)
    }
}

interface ISensorImpl {
    fun GetID(pID: COpaquePointer?): Int
    fun GetCategory(pSensorCategory: COpaquePointer?): Int
    fun GetType(pSensorType: COpaquePointer?): Int
    fun GetFriendlyName(pFriendlyName: COpaquePointer?): Int
    fun GetProperty(key: COpaquePointer?, pProperty: COpaquePointer?): Int
    fun GetProperties(pKeys: COpaquePointer?, ppProperties: COpaquePointer?): Int
    fun GetSupportedDataFields(ppDataFields: COpaquePointer?): Int
    fun SetProperties(pProperties: COpaquePointer?, ppResults: COpaquePointer?): Int
    fun SupportsDataField(key: COpaquePointer?, pIsSupported: COpaquePointer?): Int
    fun GetState(pState: COpaquePointer?): Int
    fun GetData(ppDataReport: COpaquePointer?): Int
    fun SupportsEvent(eventGuid: COpaquePointer?, pIsSupported: COpaquePointer?): Int
    fun GetEventInterest(ppValues: COpaquePointer?, pCount: COpaquePointer?): Int
    fun SetEventInterest(pValues: COpaquePointer?, count: UInt): Int
    fun SetEventSink(pEvents: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5fa08f80u, 0x2657u, 0x458eu, 0xaf7546f73fa6ac5cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5fa08f80u, 0x2657u, 0x458eu, 0xaf7546f73fa6ac5cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorImpl).GetID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorImpl).GetCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorImpl).GetFriendlyName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorImpl).GetProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorImpl).GetSupportedDataFields(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorImpl).SetProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorImpl).SupportsDataField(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorImpl).GetState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorImpl).GetData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorImpl).SupportsEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorImpl).GetEventInterest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISensorImpl).SetEventInterest(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorImpl).SetEventSink(a0) } },
            ))
        }
    }
}

private fun abiISensorCollection_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISensorCollection_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorCollection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorCollection_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISensorCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAt(ulIndex: UInt, ppSensor: CPointer<*>?): Int = checkHresult(abiISensorCollection_3(ptr, ulIndex, ppSensor))
    fun GetAt(ulIndex: UInt, ppSensor: CValuesRef<*>?): Int = memScoped { GetAt(ulIndex, ppSensor?.getPointer(this)) }
    fun GetCount(pCount: CPointer<*>?): Int = checkHresult(abiISensorCollection_4(ptr, pCount))
    fun GetCount(pCount: CValuesRef<*>?): Int = memScoped { GetCount(pCount?.getPointer(this)) }
    fun Add(pSensor: CPointer<*>?): Int = checkHresult(abiISensorCollection_5(ptr, pSensor))
    fun Add(pSensor: CValuesRef<*>?): Int = memScoped { Add(pSensor?.getPointer(this)) }
    fun Remove(pSensor: CPointer<*>?): Int = checkHresult(abiISensorCollection_6(ptr, pSensor))
    fun Remove(pSensor: CValuesRef<*>?): Int = memScoped { Remove(pSensor?.getPointer(this)) }
    fun RemoveByID(sensorID: CPointer<*>?): Int = checkHresult(abiISensorCollection_7(ptr, sensorID))
    fun RemoveByID(sensorID: CValuesRef<*>?): Int = memScoped { RemoveByID(sensorID?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiISensorCollection_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23571e11u, 0xe545u, 0x4dd8u, 0xa337b89bf44b10dfuL)
    }
}

interface ISensorCollectionImpl {
    fun GetAt(ulIndex: UInt, ppSensor: COpaquePointer?): Int
    fun GetCount(pCount: COpaquePointer?): Int
    fun Add(pSensor: COpaquePointer?): Int
    fun Remove(pSensor: COpaquePointer?): Int
    fun RemoveByID(sensorID: COpaquePointer?): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23571e11u, 0xe545u, 0x4dd8u, 0xa337b89bf44b10dfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23571e11u, 0xe545u, 0x4dd8u, 0xa337b89bf44b10dfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISensorCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorCollectionImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorCollectionImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorCollectionImpl).RemoveByID(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISensorCollectionImpl).Clear() } },
            ))
        }
    }
}

private fun abiISensorDataReport_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorDataReport_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensorDataReport_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISensorDataReport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetTimestamp(pTimeStamp: CPointer<*>?): Int = checkHresult(abiISensorDataReport_3(ptr, pTimeStamp))
    fun GetTimestamp(pTimeStamp: CValuesRef<*>?): Int = memScoped { GetTimestamp(pTimeStamp?.getPointer(this)) }
    fun GetSensorValue(pKey: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiISensorDataReport_4(ptr, pKey, pValue))
    fun GetSensorValue(pKey: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetSensorValue(pKey?.getPointer(this), pValue?.getPointer(this)) }
    fun GetSensorValues(pKeys: CPointer<*>?, ppValues: CPointer<*>?): Int = checkHresult(abiISensorDataReport_5(ptr, pKeys, ppValues))
    fun GetSensorValues(pKeys: CValuesRef<*>?, ppValues: CValuesRef<*>?): Int = memScoped { GetSensorValues(pKeys?.getPointer(this), ppValues?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab9df9bu, 0xc4b5u, 0x4796u, 0x88980470706a2e1duL)
    }
}

interface ISensorDataReportImpl {
    fun GetTimestamp(pTimeStamp: COpaquePointer?): Int
    fun GetSensorValue(pKey: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetSensorValues(pKeys: COpaquePointer?, ppValues: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab9df9bu, 0xc4b5u, 0x4796u, 0x88980470706a2e1duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xab9df9bu, 0xc4b5u, 0x4796u, 0x88980470706a2e1duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorDataReportImpl).GetTimestamp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorDataReportImpl).GetSensorValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorDataReportImpl).GetSensorValues(a0, a1) } },
            ))
        }
    }
}

private fun abiISensorEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISensorEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensorEvents_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISensorEvents_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISensorEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnStateChanged(pSensor: CPointer<*>?, state: Int): Int = checkHresult(abiISensorEvents_3(ptr, pSensor, state))
    fun OnStateChanged(pSensor: CValuesRef<*>?, state: Int): Int = memScoped { OnStateChanged(pSensor?.getPointer(this), state) }
    fun OnDataUpdated(pSensor: CPointer<*>?, pNewData: CPointer<*>?): Int = checkHresult(abiISensorEvents_4(ptr, pSensor, pNewData))
    fun OnDataUpdated(pSensor: CValuesRef<*>?, pNewData: CValuesRef<*>?): Int = memScoped { OnDataUpdated(pSensor?.getPointer(this), pNewData?.getPointer(this)) }
    fun OnEvent(pSensor: CPointer<*>?, eventID: CPointer<*>?, pEventData: CPointer<*>?): Int = checkHresult(abiISensorEvents_5(ptr, pSensor, eventID, pEventData))
    fun OnEvent(pSensor: CValuesRef<*>?, eventID: CValuesRef<*>?, pEventData: CValuesRef<*>?): Int = memScoped { OnEvent(pSensor?.getPointer(this), eventID?.getPointer(this), pEventData?.getPointer(this)) }
    fun OnLeave(ID: CPointer<*>?): Int = checkHresult(abiISensorEvents_6(ptr, ID))
    fun OnLeave(ID: CValuesRef<*>?): Int = memScoped { OnLeave(ID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d8dcc91u, 0x4641u, 0x47e7u, 0xb7c3b74f48a6c391uL)
    }
}

interface ISensorEventsImpl {
    fun OnStateChanged(pSensor: COpaquePointer?, state: Int): Int
    fun OnDataUpdated(pSensor: COpaquePointer?, pNewData: COpaquePointer?): Int
    fun OnEvent(pSensor: COpaquePointer?, eventID: COpaquePointer?, pEventData: COpaquePointer?): Int
    fun OnLeave(ID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d8dcc91u, 0x4641u, 0x47e7u, 0xb7c3b74f48a6c391uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5d8dcc91u, 0x4641u, 0x47e7u, 0xb7c3b74f48a6c391uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISensorEventsImpl).OnStateChanged(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorEventsImpl).OnDataUpdated(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISensorEventsImpl).OnEvent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorEventsImpl).OnLeave(a0) } },
            ))
        }
    }
}

private fun abiISensorManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensorManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensorManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISensorManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISensorManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class ISensorManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSensorsByCategory(sensorCategory: CPointer<*>?, ppSensorsFound: CPointer<*>?): Int = checkHresult(abiISensorManager_3(ptr, sensorCategory, ppSensorsFound))
    fun GetSensorsByCategory(sensorCategory: CValuesRef<*>?, ppSensorsFound: CValuesRef<*>?): Int = memScoped { GetSensorsByCategory(sensorCategory?.getPointer(this), ppSensorsFound?.getPointer(this)) }
    fun GetSensorsByType(sensorType: CPointer<*>?, ppSensorsFound: CPointer<*>?): Int = checkHresult(abiISensorManager_4(ptr, sensorType, ppSensorsFound))
    fun GetSensorsByType(sensorType: CValuesRef<*>?, ppSensorsFound: CValuesRef<*>?): Int = memScoped { GetSensorsByType(sensorType?.getPointer(this), ppSensorsFound?.getPointer(this)) }
    fun GetSensorByID(sensorID: CPointer<*>?, ppSensor: CPointer<*>?): Int = checkHresult(abiISensorManager_5(ptr, sensorID, ppSensor))
    fun GetSensorByID(sensorID: CValuesRef<*>?, ppSensor: CValuesRef<*>?): Int = memScoped { GetSensorByID(sensorID?.getPointer(this), ppSensor?.getPointer(this)) }
    fun SetEventSink(pEvents: CPointer<*>?): Int = checkHresult(abiISensorManager_6(ptr, pEvents))
    fun SetEventSink(pEvents: CValuesRef<*>?): Int = memScoped { SetEventSink(pEvents?.getPointer(this)) }
    fun RequestPermissions(hParent: CPointer<*>?, pSensors: CPointer<*>?, fModal: Int): Int = checkHresult(abiISensorManager_7(ptr, hParent, pSensors, fModal))
    fun RequestPermissions(hParent: CValuesRef<*>?, pSensors: CValuesRef<*>?, fModal: Int): Int = memScoped { RequestPermissions(hParent?.getPointer(this), pSensors?.getPointer(this), fModal) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd77db67u, 0x45a8u, 0x42dcu, 0x8d006dcf15f8377auL)
    }
}

interface ISensorManagerImpl {
    fun GetSensorsByCategory(sensorCategory: COpaquePointer?, ppSensorsFound: COpaquePointer?): Int
    fun GetSensorsByType(sensorType: COpaquePointer?, ppSensorsFound: COpaquePointer?): Int
    fun GetSensorByID(sensorID: COpaquePointer?, ppSensor: COpaquePointer?): Int
    fun SetEventSink(pEvents: COpaquePointer?): Int
    fun RequestPermissions(hParent: COpaquePointer?, pSensors: COpaquePointer?, fModal: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd77db67u, 0x45a8u, 0x42dcu, 0x8d006dcf15f8377auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbd77db67u, 0x45a8u, 0x42dcu, 0x8d006dcf15f8377auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorManagerImpl).GetSensorsByCategory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorManagerImpl).GetSensorsByType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISensorManagerImpl).GetSensorByID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISensorManagerImpl).SetEventSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISensorManagerImpl).RequestPermissions(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISensorManagerEvents_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ISensorManagerEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnSensorEnter(pSensor: CPointer<*>?, state: Int): Int = checkHresult(abiISensorManagerEvents_3(ptr, pSensor, state))
    fun OnSensorEnter(pSensor: CValuesRef<*>?, state: Int): Int = memScoped { OnSensorEnter(pSensor?.getPointer(this), state) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b3b0b86u, 0x266au, 0x4aadu, 0xb21ffde5501001b7uL)
    }
}

interface ISensorManagerEventsImpl {
    fun OnSensorEnter(pSensor: COpaquePointer?, state: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b3b0b86u, 0x266au, 0x4aadu, 0xb21ffde5501001b7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b3b0b86u, 0x266au, 0x4aadu, 0xb21ffde5501001b7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISensorManagerEventsImpl).OnSensorEnter(a0, a1) } },
            ))
        }
    }
}

typealias LOCATION_DESIRED_ACCURACY = Int

const val LOCATION_DESIRED_ACCURACY_DEFAULT: Int = 0

const val LOCATION_DESIRED_ACCURACY_HIGH: Int = 1

typealias LOCATION_POSITION_SOURCE = Int

const val LOCATION_POSITION_SOURCE_CELLULAR: Int = 0

const val LOCATION_POSITION_SOURCE_SATELLITE: Int = 1

const val LOCATION_POSITION_SOURCE_WIFI: Int = 2

const val LOCATION_POSITION_SOURCE_IPADDRESS: Int = 3

const val LOCATION_POSITION_SOURCE_UNKNOWN: Int = 4

typealias MAGNETOMETER_ACCURACY = Int

const val MagnetometerAccuracy_Unknown: Int = 0

const val MagnetometerAccuracy_Unreliable: Int = 1

const val MagnetometerAccuracy_Approximate: Int = 2

const val MagnetometerAccuracy_High: Int = 3

class MATRIX3X3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(36, 4)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(36, 4)

            var A11: Float
                get() = memberAt<FloatVar>(0L).value
                set(value) {
                    memberAt<FloatVar>(0L).value = value
                }
            var A12: Float
                get() = memberAt<FloatVar>(4L).value
                set(value) {
                    memberAt<FloatVar>(4L).value = value
                }
            var A13: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var A21: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
            var A22: Float
                get() = memberAt<FloatVar>(16L).value
                set(value) {
                    memberAt<FloatVar>(16L).value = value
                }
            var A23: Float
                get() = memberAt<FloatVar>(20L).value
                set(value) {
                    memberAt<FloatVar>(20L).value = value
                }
            var A31: Float
                get() = memberAt<FloatVar>(24L).value
                set(value) {
                    memberAt<FloatVar>(24L).value = value
                }
            var A32: Float
                get() = memberAt<FloatVar>(28L).value
                set(value) {
                    memberAt<FloatVar>(28L).value = value
                }
            var A33: Float
                get() = memberAt<FloatVar>(32L).value
                set(value) {
                    memberAt<FloatVar>(32L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(36, 4)

            val V1: VEC3D get() = memberAt(0L)
            val V2: VEC3D get() = memberAt(12L)
            val V3: VEC3D get() = memberAt(24L)
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
        val M: CPointer<FloatVar> get() = arrayMemberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias MagnetometerAccuracy = Int

const val MAGNETOMETER_ACCURACY_UNKNOWN: Int = 0

const val MAGNETOMETER_ACCURACY_UNRELIABLE: Int = 1

const val MAGNETOMETER_ACCURACY_APPROXIMATE: Int = 2

const val MAGNETOMETER_ACCURACY_HIGH: Int = 3

typealias PEDOMETER_STEP_TYPE = Int

const val PedometerStepType_Unknown: Int = 1

const val PedometerStepType_Walking: Int = 2

const val PedometerStepType_Running: Int = 4

const val PedometerStepType_Max: Int = 8

const val PedometerStepType_Force_Dword: Int = -1

typealias PEDOMETER_STEP_TYPE_COUNT = Int

const val PedometerStepTypeCount: Int = 3

typealias PROXIMITY_SENSOR_CAPABILITIES = Int

const val Proximity_Sensor_Human_Presence_Capable: Int = 1

const val Proximity_Sensor_Human_Engagement_Capable: Int = 2

const val Proximity_Sensor_Human_Head_Azimuth_Capable: Int = 4

const val Proximity_Sensor_Human_Head_Altitude_Capable: Int = 8

const val Proximity_Sensor_Human_Head_Roll_Capable: Int = 16

const val Proximity_Sensor_Human_Head_Pitch_Capable: Int = 32

const val Proximity_Sensor_Human_Head_Yaw_Capable: Int = 64

const val Proximity_Sensor_Human_Identification_Capable: Int = 128

const val Proximity_Sensor_Multi_Person_Detection_Capable: Int = 256

const val Proximity_Sensor_Supported_Capabilities: Int = 511

typealias PROXIMITY_TYPE = Int

const val ProximityType_ObjectProximity: Int = 0

const val ProximityType_HumanProximity: Int = 1

const val ProximityType_Force_Dword: Int = -1

class QUATERNION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var X: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var Z: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var W: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

class SENSOR_COLLECTION_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var AllocatedSizeInBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val List: CPointer<SENSOR_VALUE_PAIR> get() = arrayMemberAt(8L)
}

typealias SENSOR_CONNECTION_TYPES = Int

const val SensorConnectionType_Integrated: Int = 0

const val SensorConnectionType_Attached: Int = 1

const val SensorConnectionType_External: Int = 2

class SENSOR_PROPERTY_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var AllocatedSizeInBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val List: CPointer<platform.windows.PROPERTYKEY> get() = arrayMemberAt(8L)
}

typealias SENSOR_STATE = Int

const val SensorState_Initializing: Int = 0

const val SensorState_Idle: Int = 1

const val SensorState_Active: Int = 2

const val SensorState_Error: Int = 3

class SENSOR_VALUE_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Key: platform.windows.PROPERTYKEY get() = memberAt(0L)
    val Value: windows.win32.system.com.structuredstorage.PROPVARIANT get() = memberAt(24L)
}

typealias SIMPLE_DEVICE_ORIENTATION = Int

const val SimpleDeviceOrientation_NotRotated: Int = 0

const val SimpleDeviceOrientation_Rotated90DegreesCounterclockwise: Int = 1

const val SimpleDeviceOrientation_Rotated180DegreesCounterclockwise: Int = 2

const val SimpleDeviceOrientation_Rotated270DegreesCounterclockwise: Int = 3

const val SimpleDeviceOrientation_Faceup: Int = 4

const val SimpleDeviceOrientation_Facedown: Int = 5

val Sensor: CValue<GUID> get() = guidOf(0xe97ced00u, 0x523au, 0x4133u, 0xbf6fd3a2dae7f6bauL)

val SensorCollection: CValue<GUID> get() = guidOf(0x79c43adbu, 0xa429u, 0x469fu, 0xaa392f2b74b75937uL)

typealias SensorConnectionType = Int

const val SENSOR_CONNECTION_TYPE_PC_INTEGRATED: Int = 0

const val SENSOR_CONNECTION_TYPE_PC_ATTACHED: Int = 1

const val SENSOR_CONNECTION_TYPE_PC_EXTERNAL: Int = 2

val SensorDataReport: CValue<GUID> get() = guidOf(0x4ea9d6efu, 0x694bu, 0x4218u, 0x8816ccda8da74bbauL)

val SensorManager: CValue<GUID> get() = guidOf(0x77a1c827u, 0xfcd2u, 0x4689u, 0x89159d613cc5fa3euL)

typealias SensorState = Int

const val SENSOR_STATE_MIN: Int = 0

const val SENSOR_STATE_READY: Int = 0

const val SENSOR_STATE_NOT_AVAILABLE: Int = 1

const val SENSOR_STATE_NO_DATA: Int = 2

const val SENSOR_STATE_INITIALIZING: Int = 3

const val SENSOR_STATE_ACCESS_DENIED: Int = 4

const val SENSOR_STATE_ERROR: Int = 5

const val SENSOR_STATE_MAX: Int = 5

typealias SimpleDeviceOrientation = Int

const val SIMPLE_DEVICE_ORIENTATION_NOT_ROTATED: Int = 0

const val SIMPLE_DEVICE_ORIENTATION_ROTATED_90: Int = 1

const val SIMPLE_DEVICE_ORIENTATION_ROTATED_180: Int = 2

const val SIMPLE_DEVICE_ORIENTATION_ROTATED_270: Int = 3

const val SIMPLE_DEVICE_ORIENTATION_ROTATED_FACE_UP: Int = 4

const val SIMPLE_DEVICE_ORIENTATION_ROTATED_FACE_DOWN: Int = 5

class VEC3D(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var X: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var Z: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

