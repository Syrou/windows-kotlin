@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.display

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(119)

typealias AR_STATE = Int

const val AR_ENABLED: Int = 0

const val AR_DISABLED: Int = 1

const val AR_SUPPRESSED: Int = 2

const val AR_REMOTESESSION: Int = 4

const val AR_MULTIMON: Int = 8

const val AR_NOSENSOR: Int = 16

const val AR_NOT_SUPPORTED: Int = 32

const val AR_DOCKED: Int = 64

const val AR_LAPTOP: Int = 128

class Adapter(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 4)

    val AdapterName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var numSources: Int
        get() = memberAt<IntVar>(256L).value
        set(value) {
            memberAt<IntVar>(256L).value = value
        }
    val sources: CPointer<Sources> get() = arrayMemberAt(260L)
}

class Adapters(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(276, 4)

    var numAdapters: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val adapter: CPointer<Adapter> get() = arrayMemberAt(4L)
}

val GUID_DEVINTERFACE_DISPLAY_ADAPTER: CValue<GUID> get() = guidOf(0x5b45201du, 0xf2f2u, 0x4f3bu, 0x85bb30ff1f953599uL)

val GUID_DEVINTERFACE_MONITOR: CValue<GUID> get() = guidOf(0xe6f07b5fu, 0xee97u, 0x4a90u, 0xb07633f57bf4eaa7uL)

val GUID_DISPLAY_DEVICE_ARRIVAL: CValue<GUID> get() = guidOf(0x1ca05180u, 0xa699u, 0x450au, 0x9a0cde4fbe3ddd89uL)

val GUID_DEVINTERFACE_VIDEO_OUTPUT_ARRIVAL: CValue<GUID> get() = guidOf(0x1ad9e4f0u, 0xf88du, 0x4360u, 0xbab94c2d55e564cduL)

val GUID_DEVINTERFACE_DISPLAYMUX: CValue<GUID> get() = guidOf(0x93c33929u, 0x3180u, 0x46d3u, 0x8aab008c84ad1e6euL)

val DEVPKEY_IndirectDisplay: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xc50a3f10u, 0xaa5cu, 0x4247u, 0xb830d6a6f8eaa310uL).place(fmtid.ptr)
    pid = 0x1u
}

val DEVPKEY_Device_TerminalLuid: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xc50a3f10u, 0xaa5cu, 0x4247u, 0xb830d6a6f8eaa310uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_AdapterLuid: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xc50a3f10u, 0xaa5cu, 0x4247u, 0xb830d6a6f8eaa310uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_Device_ActivityId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xc50a3f10u, 0xaa5cu, 0x4247u, 0xb830d6a6f8eaa310uL).place(fmtid.ptr)
    pid = 0x4u
}

const val INDIRECT_DISPLAY_INFO_FLAGS_CREATED_IDDCX_ADAPTER: UInt = 0x1u

const val INDIRECT_DISPLAY_INFO_FLAGS_SUPPORT_FP16: UInt = 0x2u

val DEVPKEY_DisplayMux_InitStatus: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xfefa7434u, 0xe0fdu, 0x4b2au, 0x905a7d0127a9f01cuL).place(fmtid.ptr)
    pid = 0x1u
}

val DEVPKEY_DisplayMux_SupportLevel: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xfefa7434u, 0xe0fdu, 0x4b2au, 0x905a7d0127a9f01cuL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_DisplayMux_MuxTarget1: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xfefa7434u, 0xe0fdu, 0x4b2au, 0x905a7d0127a9f01cuL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_DisplayMux_MuxTarget2: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xfefa7434u, 0xe0fdu, 0x4b2au, 0x905a7d0127a9f01cuL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_DisplayMux_CurrentTarget: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xfefa7434u, 0xe0fdu, 0x4b2au, 0x905a7d0127a9f01cuL).place(fmtid.ptr)
    pid = 0x5u
}

const val VIDEO_DEVICE_NAME: String = "DISPLAY%d"

const val WVIDEO_DEVICE_NAME: String = "DISPLAY%d"

const val IOCTL_VIDEO_DISABLE_VDM: UInt = 0x230004u

const val IOCTL_VIDEO_REGISTER_VDM: UInt = 0x230008u

const val IOCTL_VIDEO_SET_OUTPUT_DEVICE_POWER_STATE: UInt = 0x23000cu

const val IOCTL_VIDEO_GET_OUTPUT_DEVICE_POWER_STATE: UInt = 0x230010u

const val IOCTL_VIDEO_MONITOR_DEVICE: UInt = 0x230014u

const val IOCTL_VIDEO_ENUM_MONITOR_PDO: UInt = 0x230018u

const val IOCTL_VIDEO_INIT_WIN32K_CALLBACKS: UInt = 0x23001cu

const val IOCTL_VIDEO_IS_VGA_DEVICE: UInt = 0x230024u

const val IOCTL_VIDEO_USE_DEVICE_IN_SESSION: UInt = 0x230028u

const val IOCTL_VIDEO_PREPARE_FOR_EARECOVERY: UInt = 0x23002cu

const val IOCTL_VIDEO_ENABLE_VDM: UInt = 0x230000u

const val IOCTL_VIDEO_SAVE_HARDWARE_STATE: UInt = 0x230200u

const val IOCTL_VIDEO_RESTORE_HARDWARE_STATE: UInt = 0x230204u

const val IOCTL_VIDEO_HANDLE_VIDEOPARAMETERS: UInt = 0x230020u

const val IOCTL_VIDEO_QUERY_AVAIL_MODES: UInt = 0x230400u

const val IOCTL_VIDEO_QUERY_NUM_AVAIL_MODES: UInt = 0x230404u

const val IOCTL_VIDEO_QUERY_CURRENT_MODE: UInt = 0x230408u

const val IOCTL_VIDEO_SET_CURRENT_MODE: UInt = 0x23040cu

const val IOCTL_VIDEO_RESET_DEVICE: UInt = 0x230410u

const val IOCTL_VIDEO_LOAD_AND_SET_FONT: UInt = 0x230414u

const val IOCTL_VIDEO_SET_PALETTE_REGISTERS: UInt = 0x230418u

const val IOCTL_VIDEO_SET_COLOR_REGISTERS: UInt = 0x23041cu

const val IOCTL_VIDEO_ENABLE_CURSOR: UInt = 0x230420u

const val IOCTL_VIDEO_DISABLE_CURSOR: UInt = 0x230424u

const val IOCTL_VIDEO_SET_CURSOR_ATTR: UInt = 0x230428u

const val IOCTL_VIDEO_QUERY_CURSOR_ATTR: UInt = 0x23042cu

const val IOCTL_VIDEO_SET_CURSOR_POSITION: UInt = 0x230430u

const val IOCTL_VIDEO_QUERY_CURSOR_POSITION: UInt = 0x230434u

const val IOCTL_VIDEO_ENABLE_POINTER: UInt = 0x230438u

const val IOCTL_VIDEO_DISABLE_POINTER: UInt = 0x23043cu

const val IOCTL_VIDEO_SET_POINTER_ATTR: UInt = 0x230440u

const val IOCTL_VIDEO_QUERY_POINTER_ATTR: UInt = 0x230444u

const val IOCTL_VIDEO_SET_POINTER_POSITION: UInt = 0x230448u

const val IOCTL_VIDEO_QUERY_POINTER_POSITION: UInt = 0x23044cu

const val IOCTL_VIDEO_QUERY_POINTER_CAPABILITIES: UInt = 0x230450u

const val IOCTL_VIDEO_GET_BANK_SELECT_CODE: UInt = 0x230454u

const val IOCTL_VIDEO_MAP_VIDEO_MEMORY: UInt = 0x230458u

const val IOCTL_VIDEO_UNMAP_VIDEO_MEMORY: UInt = 0x23045cu

const val IOCTL_VIDEO_QUERY_PUBLIC_ACCESS_RANGES: UInt = 0x230460u

const val IOCTL_VIDEO_FREE_PUBLIC_ACCESS_RANGES: UInt = 0x230464u

const val IOCTL_VIDEO_QUERY_COLOR_CAPABILITIES: UInt = 0x230468u

const val IOCTL_VIDEO_SET_POWER_MANAGEMENT: UInt = 0x23046cu

const val IOCTL_VIDEO_GET_POWER_MANAGEMENT: UInt = 0x230470u

const val IOCTL_VIDEO_SHARE_VIDEO_MEMORY: UInt = 0x230474u

const val IOCTL_VIDEO_UNSHARE_VIDEO_MEMORY: UInt = 0x230478u

const val IOCTL_VIDEO_SET_COLOR_LUT_DATA: UInt = 0x23047cu

const val IOCTL_VIDEO_GET_CHILD_STATE: UInt = 0x230480u

const val IOCTL_VIDEO_VALIDATE_CHILD_STATE_CONFIGURATION: UInt = 0x230484u

const val IOCTL_VIDEO_SET_CHILD_STATE_CONFIGURATION: UInt = 0x230488u

const val IOCTL_VIDEO_SWITCH_DUALVIEW: UInt = 0x23048cu

const val IOCTL_VIDEO_SET_BANK_POSITION: UInt = 0x230490u

const val IOCTL_VIDEO_QUERY_SUPPORTED_BRIGHTNESS: UInt = 0x230494u

const val IOCTL_VIDEO_QUERY_DISPLAY_BRIGHTNESS: UInt = 0x230498u

const val IOCTL_VIDEO_SET_DISPLAY_BRIGHTNESS: UInt = 0x23049cu

const val IOCTL_FSVIDEO_COPY_FRAME_BUFFER: UInt = 0x340800u

const val IOCTL_FSVIDEO_WRITE_TO_FRAME_BUFFER: UInt = 0x340804u

const val IOCTL_FSVIDEO_REVERSE_MOUSE_POINTER: UInt = 0x340808u

const val IOCTL_FSVIDEO_SET_CURRENT_MODE: UInt = 0x34080cu

const val IOCTL_FSVIDEO_SET_SCREEN_INFORMATION: UInt = 0x340810u

const val IOCTL_FSVIDEO_SET_CURSOR_POSITION: UInt = 0x340814u

const val IOCTL_PANEL_QUERY_BRIGHTNESS_CAPS: UInt = 0x230c00u

const val IOCTL_PANEL_QUERY_BRIGHTNESS_RANGES: UInt = 0x230c04u

const val IOCTL_PANEL_GET_BRIGHTNESS: UInt = 0x230c08u

const val IOCTL_PANEL_SET_BRIGHTNESS: UInt = 0x230c0cu

const val IOCTL_PANEL_SET_BRIGHTNESS_STATE: UInt = 0x230c10u

const val IOCTL_PANEL_SET_BACKLIGHT_OPTIMIZATION: UInt = 0x230c14u

const val IOCTL_PANEL_GET_BACKLIGHT_REDUCTION: UInt = 0x230c18u

const val IOCTL_PANEL_GET_MANUFACTURING_MODE: UInt = 0x230c1cu

const val IOCTL_COLORSPACE_TRANSFORM_QUERY_TARGET_CAPS: UInt = 0x231000u

const val IOCTL_COLORSPACE_TRANSFORM_SET: UInt = 0x231004u

const val IOCTL_SET_ACTIVE_COLOR_PROFILE_NAME: UInt = 0x231008u

const val IOCTL_GET_SCALAR_MULTIPLIER_CAPS: UInt = 0x23100cu

const val IOCTL_SET_SCALAR_MULTIPLIER: UInt = 0x231010u

const val IOCTL_MIPI_DSI_QUERY_CAPS: UInt = 0x231400u

const val IOCTL_MIPI_DSI_TRANSMISSION: UInt = 0x231404u

const val IOCTL_MIPI_DSI_RESET: UInt = 0x231408u

const val DXGK_WIN32K_PARAM_FLAG_UPDATEREGISTRY: UInt = 0x1u

const val DXGK_WIN32K_PARAM_FLAG_MODESWITCH: UInt = 0x2u

const val DXGK_WIN32K_PARAM_FLAG_DISABLEVIEW: UInt = 0x4u

const val VIDEO_DUALVIEW_REMOVABLE: UInt = 0x1u

const val VIDEO_DUALVIEW_PRIMARY: UInt = 0x80000000u

const val VIDEO_DUALVIEW_SECONDARY: UInt = 0x40000000u

const val VIDEO_DUALVIEW_WDDM_VGA: UInt = 0x20000000u

const val VIDEO_STATE_NON_STANDARD_VGA: UInt = 0x1u

const val VIDEO_STATE_UNEMULATED_VGA_STATE: UInt = 0x2u

const val VIDEO_STATE_PACKED_CHAIN4_MODE: UInt = 0x4u

const val VIDEO_MODE_NO_ZERO_MEMORY: UInt = 0x80000000u

const val VIDEO_MODE_MAP_MEM_LINEAR: UInt = 0x40000000u

const val VIDEO_MODE_COLOR: UInt = 0x1u

const val VIDEO_MODE_GRAPHICS: UInt = 0x2u

const val VIDEO_MODE_PALETTE_DRIVEN: UInt = 0x4u

const val VIDEO_MODE_MANAGED_PALETTE: UInt = 0x8u

const val VIDEO_MODE_INTERLACED: UInt = 0x10u

const val VIDEO_MODE_NO_OFF_SCREEN: UInt = 0x20u

const val VIDEO_MODE_NO_64_BIT_ACCESS: UInt = 0x40u

const val VIDEO_MODE_BANKED: UInt = 0x80u

const val VIDEO_MODE_LINEAR: UInt = 0x100u

const val VIDEO_MODE_ASYNC_POINTER: UInt = 0x1u

const val VIDEO_MODE_MONO_POINTER: UInt = 0x2u

const val VIDEO_MODE_COLOR_POINTER: UInt = 0x4u

const val VIDEO_MODE_ANIMATE_START: UInt = 0x8u

const val VIDEO_MODE_ANIMATE_UPDATE: UInt = 0x10u

const val PLANAR_HC: UInt = 0x1u

const val VIDEO_DEVICE_COLOR: UInt = 0x1u

const val VIDEO_OPTIONAL_GAMMET_TABLE: UInt = 0x2u

const val VIDEO_COLOR_LUT_DATA_FORMAT_RGB256WORDS: UInt = 0x1u

const val VIDEO_COLOR_LUT_DATA_FORMAT_PRIVATEFORMAT: UInt = 0x80000000u

const val DISPLAYPOLICY_AC: UInt = 0x1u

const val DISPLAYPOLICY_DC: UInt = 0x2u

const val BITMAP_BITS_BYTE_ALIGN: UInt = 0x8u

const val BITMAP_BITS_WORD_ALIGN: UInt = 0x10u

const val BITMAP_ARRAY_BYTE: UInt = 0x3u

const val BITMAP_PLANES: UInt = 0x1u

const val BITMAP_BITS_PIXEL: UInt = 0x1u

const val DD_FULLSCREEN_VIDEO_DEVICE_NAME: String = "\\Device\\FSVideo"

const val VIDEO_REASON_NONE: UInt = 0x0u

const val VIDEO_REASON_POLICY1: UInt = 0x1u

const val VIDEO_REASON_POLICY2: UInt = 0x2u

const val VIDEO_REASON_POLICY3: UInt = 0x3u

const val VIDEO_REASON_POLICY4: UInt = 0x4u

const val VIDEO_REASON_LOCK: UInt = 0x5u

const val VIDEO_REASON_FAILED_ROTATION: UInt = 0x5u

const val VIDEO_REASON_ALLOCATION: UInt = 0x6u

const val VIDEO_REASON_SCRATCH: UInt = 0x8u

const val VIDEO_REASON_CONFIGURATION: UInt = 0x9u

const val VIDEO_MAX_REASON: UInt = 0x9u

const val BRIGHTNESS_MAX_LEVEL_COUNT: UInt = 0x67u

const val BRIGHTNESS_MAX_NIT_RANGE_COUNT: UInt = 0x10u

const val DSI_PACKET_EMBEDDED_PAYLOAD_SIZE: UInt = 0x8u

const val MAX_PACKET_COUNT: UInt = 0x80u

const val DSI_INVALID_PACKET_INDEX: UInt = 0xffu

const val DSI_SOT_ERROR: UInt = 0x1u

const val DSI_SOT_SYNC_ERROR: UInt = 0x2u

const val DSI_EOT_SYNC_ERROR: UInt = 0x4u

const val DSI_ESCAPE_MODE_ENTRY_COMMAND_ERROR: UInt = 0x8u

const val DSI_LOW_POWER_TRANSMIT_SYNC_ERROR: UInt = 0x10u

const val DSI_PERIPHERAL_TIMEOUT_ERROR: UInt = 0x20u

const val DSI_FALSE_CONTROL_ERROR: UInt = 0x40u

const val DSI_CONTENTION_DETECTED: UInt = 0x80u

const val DSI_CHECKSUM_ERROR_CORRECTED: UInt = 0x100u

const val DSI_CHECKSUM_ERROR_NOT_CORRECTED: UInt = 0x200u

const val DSI_LONG_PACKET_PAYLOAD_CHECKSUM_ERROR: UInt = 0x400u

const val DSI_DSI_DATA_TYPE_NOT_RECOGNIZED: UInt = 0x800u

const val DSI_DSI_VC_ID_INVALID: UInt = 0x1000u

const val DSI_INVALID_TRANSMISSION_LENGTH: UInt = 0x2000u

const val DSI_DSI_PROTOCOL_VIOLATION: UInt = 0x8000u

const val HOST_DSI_DEVICE_NOT_READY: UInt = 0x1u

const val HOST_DSI_INTERFACE_RESET: UInt = 0x2u

const val HOST_DSI_DEVICE_RESET: UInt = 0x4u

const val HOST_DSI_TRANSMISSION_CANCELLED: UInt = 0x10u

const val HOST_DSI_TRANSMISSION_DROPPED: UInt = 0x20u

const val HOST_DSI_TRANSMISSION_TIMEOUT: UInt = 0x40u

const val HOST_DSI_INVALID_TRANSMISSION: UInt = 0x100u

const val HOST_DSI_OS_REJECTED_PACKET: UInt = 0x200u

const val HOST_DSI_DRIVER_REJECTED_PACKET: UInt = 0x400u

const val HOST_DSI_BAD_TRANSMISSION_MODE: UInt = 0x1000u

val GUID_MONITOR_OVERRIDE_PSEUDO_SPECIALIZED: CValue<GUID> get() = guidOf(0xf196c02fu, 0xf86fu, 0x4f9au, 0xaa15e9cebdfe3b96uL)

val GUID_MONITOR_OVERRIDE_TEST_SPECIALIZED: CValue<GUID> get() = guidOf(0x457e531u, 0x3cb9u, 0x4a07u, 0x83c1a79146c64db3uL)

const val FD_ERROR: UInt = 0xffffffffu

const val DDI_ERROR: UInt = 0xffffffffu

const val FDM_TYPE_BM_SIDE_CONST: UInt = 0x1u

const val FDM_TYPE_MAXEXT_EQUAL_BM_SIDE: UInt = 0x2u

const val FDM_TYPE_CHAR_INC_EQUAL_BM_BASE: UInt = 0x4u

const val FDM_TYPE_ZERO_BEARINGS: UInt = 0x8u

const val FDM_TYPE_CONST_BEARINGS: UInt = 0x10u

const val GS_UNICODE_HANDLES: UInt = 0x1u

const val GS_8BIT_HANDLES: UInt = 0x2u

const val GS_16BIT_HANDLES: UInt = 0x4u

const val FM_VERSION_NUMBER: UInt = 0x0u

const val FM_TYPE_LICENSED: UInt = 0x2u

const val FM_READONLY_EMBED: UInt = 0x4u

const val FM_EDITABLE_EMBED: UInt = 0x8u

const val FM_NO_EMBEDDING: UInt = 0x2u

const val FM_INFO_TECH_TRUETYPE: UInt = 0x1u

const val FM_INFO_TECH_BITMAP: UInt = 0x2u

const val FM_INFO_TECH_STROKE: UInt = 0x4u

const val FM_INFO_TECH_OUTLINE_NOT_TRUETYPE: UInt = 0x8u

const val FM_INFO_ARB_XFORMS: UInt = 0x10u

const val FM_INFO_1BPP: UInt = 0x20u

const val FM_INFO_4BPP: UInt = 0x40u

const val FM_INFO_8BPP: UInt = 0x80u

const val FM_INFO_16BPP: UInt = 0x100u

const val FM_INFO_24BPP: UInt = 0x200u

const val FM_INFO_32BPP: UInt = 0x400u

const val FM_INFO_INTEGER_WIDTH: UInt = 0x800u

const val FM_INFO_CONSTANT_WIDTH: UInt = 0x1000u

const val FM_INFO_NOT_CONTIGUOUS: UInt = 0x2000u

const val FM_INFO_TECH_MM: UInt = 0x4000u

const val FM_INFO_RETURNS_OUTLINES: UInt = 0x8000u

const val FM_INFO_RETURNS_STROKES: UInt = 0x10000u

const val FM_INFO_RETURNS_BITMAPS: UInt = 0x20000u

const val FM_INFO_DSIG: UInt = 0x40000u

const val FM_INFO_RIGHT_HANDED: UInt = 0x80000u

const val FM_INFO_INTEGRAL_SCALING: UInt = 0x100000u

const val FM_INFO_90DEGREE_ROTATIONS: UInt = 0x200000u

const val FM_INFO_OPTICALLY_FIXED_PITCH: UInt = 0x400000u

const val FM_INFO_DO_NOT_ENUMERATE: UInt = 0x800000u

const val FM_INFO_ISOTROPIC_SCALING_ONLY: UInt = 0x1000000u

const val FM_INFO_ANISOTROPIC_SCALING_ONLY: UInt = 0x2000000u

const val FM_INFO_TECH_CFF: UInt = 0x4000000u

const val FM_INFO_FAMILY_EQUIV: UInt = 0x8000000u

const val FM_INFO_DBCS_FIXED_PITCH: UInt = 0x10000000u

const val FM_INFO_NONNEGATIVE_AC: UInt = 0x20000000u

const val FM_INFO_IGNORE_TC_RA_ABLE: UInt = 0x40000000u

const val FM_INFO_TECH_TYPE1: UInt = 0x80000000u

const val MAXCHARSETS: UInt = 0x10u

const val FM_PANOSE_CULTURE_LATIN: UInt = 0x0u

const val FM_SEL_ITALIC: UInt = 0x1u

const val FM_SEL_UNDERSCORE: UInt = 0x2u

const val FM_SEL_NEGATIVE: UInt = 0x4u

const val FM_SEL_OUTLINED: UInt = 0x8u

const val FM_SEL_STRIKEOUT: UInt = 0x10u

const val FM_SEL_BOLD: UInt = 0x20u

const val FM_SEL_REGULAR: UInt = 0x40u

const val FM_SEL_USE_TYPO_METRICS: UInt = 0x80u

const val OPENGL_CMD: UInt = 0x1100u

const val OPENGL_GETINFO: UInt = 0x1101u

const val WNDOBJ_SETUP: UInt = 0x1102u

const val DDI_DRIVER_VERSION_NT4: UInt = 0x20000u

const val DDI_DRIVER_VERSION_SP3: UInt = 0x20003u

const val DDI_DRIVER_VERSION_NT5: UInt = 0x30000u

const val DDI_DRIVER_VERSION_NT5_01: UInt = 0x30100u

const val DDI_DRIVER_VERSION_NT5_01_SP1: UInt = 0x30101u

const val GDI_DRIVER_VERSION: UInt = 0x4000u

const val INDEX_DrvEnablePDEV: Int = 0

const val INDEX_DrvCompletePDEV: Int = 1

const val INDEX_DrvDisablePDEV: Int = 2

const val INDEX_DrvEnableSurface: Int = 3

const val INDEX_DrvDisableSurface: Int = 4

const val INDEX_DrvAssertMode: Int = 5

const val INDEX_DrvOffset: Int = 6

const val INDEX_DrvResetPDEV: Int = 7

const val INDEX_DrvDisableDriver: Int = 8

const val INDEX_DrvCreateDeviceBitmap: Int = 10

const val INDEX_DrvDeleteDeviceBitmap: Int = 11

const val INDEX_DrvRealizeBrush: Int = 12

const val INDEX_DrvDitherColor: Int = 13

const val INDEX_DrvStrokePath: Int = 14

const val INDEX_DrvFillPath: Int = 15

const val INDEX_DrvStrokeAndFillPath: Int = 16

const val INDEX_DrvPaint: Int = 17

const val INDEX_DrvBitBlt: Int = 18

const val INDEX_DrvCopyBits: Int = 19

const val INDEX_DrvStretchBlt: Int = 20

const val INDEX_DrvSetPalette: Int = 22

const val INDEX_DrvTextOut: Int = 23

const val INDEX_DrvEscape: Int = 24

const val INDEX_DrvDrawEscape: Int = 25

const val INDEX_DrvQueryFont: Int = 26

const val INDEX_DrvQueryFontTree: Int = 27

const val INDEX_DrvQueryFontData: Int = 28

const val INDEX_DrvSetPointerShape: Int = 29

const val INDEX_DrvMovePointer: Int = 30

const val INDEX_DrvLineTo: Int = 31

const val INDEX_DrvSendPage: Int = 32

const val INDEX_DrvStartPage: Int = 33

const val INDEX_DrvEndDoc: Int = 34

const val INDEX_DrvStartDoc: Int = 35

const val INDEX_DrvGetGlyphMode: Int = 37

const val INDEX_DrvSynchronize: Int = 38

const val INDEX_DrvSaveScreenBits: Int = 40

const val INDEX_DrvGetModes: Int = 41

const val INDEX_DrvFree: Int = 42

const val INDEX_DrvDestroyFont: Int = 43

const val INDEX_DrvQueryFontCaps: Int = 44

const val INDEX_DrvLoadFontFile: Int = 45

const val INDEX_DrvUnloadFontFile: Int = 46

const val INDEX_DrvFontManagement: Int = 47

const val INDEX_DrvQueryTrueTypeTable: Int = 48

const val INDEX_DrvQueryTrueTypeOutline: Int = 49

const val INDEX_DrvGetTrueTypeFile: Int = 50

const val INDEX_DrvQueryFontFile: Int = 51

const val INDEX_DrvMovePanning: Int = 52

const val INDEX_DrvQueryAdvanceWidths: Int = 53

const val INDEX_DrvSetPixelFormat: Int = 54

const val INDEX_DrvDescribePixelFormat: Int = 55

const val INDEX_DrvSwapBuffers: Int = 56

const val INDEX_DrvStartBanding: Int = 57

const val INDEX_DrvNextBand: Int = 58

const val INDEX_DrvGetDirectDrawInfo: Int = 59

const val INDEX_DrvEnableDirectDraw: Int = 60

const val INDEX_DrvDisableDirectDraw: Int = 61

const val INDEX_DrvQuerySpoolType: Int = 62

const val INDEX_DrvIcmCreateColorTransform: Int = 64

const val INDEX_DrvIcmDeleteColorTransform: Int = 65

const val INDEX_DrvIcmCheckBitmapBits: Int = 66

const val INDEX_DrvIcmSetDeviceGammaRamp: Int = 67

const val INDEX_DrvGradientFill: Int = 68

const val INDEX_DrvStretchBltROP: Int = 69

const val INDEX_DrvPlgBlt: Int = 70

const val INDEX_DrvAlphaBlend: Int = 71

const val INDEX_DrvSynthesizeFont: Int = 72

const val INDEX_DrvGetSynthesizedFontFiles: Int = 73

const val INDEX_DrvTransparentBlt: Int = 74

const val INDEX_DrvQueryPerBandInfo: Int = 75

const val INDEX_DrvQueryDeviceSupport: Int = 76

const val INDEX_DrvReserved1: Int = 77

const val INDEX_DrvReserved2: Int = 78

const val INDEX_DrvReserved3: Int = 79

const val INDEX_DrvReserved4: Int = 80

const val INDEX_DrvReserved5: Int = 81

const val INDEX_DrvReserved6: Int = 82

const val INDEX_DrvReserved7: Int = 83

const val INDEX_DrvReserved8: Int = 84

const val INDEX_DrvDeriveSurface: Int = 85

const val INDEX_DrvQueryGlyphAttrs: Int = 86

const val INDEX_DrvNotify: Int = 87

const val INDEX_DrvSynchronizeSurface: Int = 88

const val INDEX_DrvResetDevice: Int = 89

const val INDEX_DrvReserved9: Int = 90

const val INDEX_DrvReserved10: Int = 91

const val INDEX_DrvReserved11: Int = 92

const val INDEX_DrvRenderHint: Int = 93

const val INDEX_DrvCreateDeviceBitmapEx: Int = 94

const val INDEX_DrvDeleteDeviceBitmapEx: Int = 95

const val INDEX_DrvAssociateSharedSurface: Int = 96

const val INDEX_DrvSynchronizeRedirectionBitmaps: Int = 97

const val INDEX_DrvAccumulateD3DDirtyRect: Int = 98

const val INDEX_DrvStartDxInterop: Int = 99

const val INDEX_DrvEndDxInterop: Int = 100

const val INDEX_DrvLockDisplayArea: Int = 101

const val INDEX_DrvUnlockDisplayArea: Int = 102

const val INDEX_DrvSurfaceComplete: Int = 103

const val INDEX_LAST: Int = 89

const val GCAPS_BEZIERS: UInt = 0x1u

const val GCAPS_GEOMETRICWIDE: UInt = 0x2u

const val GCAPS_ALTERNATEFILL: UInt = 0x4u

const val GCAPS_WINDINGFILL: UInt = 0x8u

const val GCAPS_HALFTONE: UInt = 0x10u

const val GCAPS_COLOR_DITHER: UInt = 0x20u

const val GCAPS_HORIZSTRIKE: UInt = 0x40u

const val GCAPS_VERTSTRIKE: UInt = 0x80u

const val GCAPS_OPAQUERECT: UInt = 0x100u

const val GCAPS_VECTORFONT: UInt = 0x200u

const val GCAPS_MONO_DITHER: UInt = 0x400u

const val GCAPS_ASYNCCHANGE: UInt = 0x800u

const val GCAPS_ASYNCMOVE: UInt = 0x1000u

const val GCAPS_DONTJOURNAL: UInt = 0x2000u

const val GCAPS_DIRECTDRAW: UInt = 0x4000u

const val GCAPS_ARBRUSHOPAQUE: UInt = 0x8000u

const val GCAPS_PANNING: UInt = 0x10000u

const val GCAPS_HIGHRESTEXT: UInt = 0x40000u

const val GCAPS_PALMANAGED: UInt = 0x80000u

const val GCAPS_DITHERONREALIZE: UInt = 0x200000u

const val GCAPS_NO64BITMEMACCESS: UInt = 0x400000u

const val GCAPS_FORCEDITHER: UInt = 0x800000u

const val GCAPS_GRAY16: UInt = 0x1000000u

const val GCAPS_ICM: UInt = 0x2000000u

const val GCAPS_CMYKCOLOR: UInt = 0x4000000u

const val GCAPS_LAYERED: UInt = 0x8000000u

const val GCAPS_ARBRUSHTEXT: UInt = 0x10000000u

const val GCAPS_SCREENPRECISION: UInt = 0x20000000u

const val GCAPS_FONT_RASTERIZER: UInt = 0x40000000u

const val GCAPS_NUP: UInt = 0x80000000u

const val GCAPS2_JPEGSRC: UInt = 0x1u

const val GCAPS2_xxxx: UInt = 0x2u

const val GCAPS2_PNGSRC: UInt = 0x8u

const val GCAPS2_CHANGEGAMMARAMP: UInt = 0x10u

const val GCAPS2_ALPHACURSOR: UInt = 0x20u

const val GCAPS2_SYNCFLUSH: UInt = 0x40u

const val GCAPS2_SYNCTIMER: UInt = 0x80u

const val GCAPS2_ICD_MULTIMON: UInt = 0x100u

const val GCAPS2_MOUSETRAILS: UInt = 0x200u

const val GCAPS2_RESERVED1: UInt = 0x400u

const val GCAPS2_REMOTEDRIVER: UInt = 0x400u

const val GCAPS2_EXCLUDELAYERED: UInt = 0x800u

const val GCAPS2_INCLUDEAPIBITMAPS: UInt = 0x1000u

const val GCAPS2_SHOWHIDDENPOINTER: UInt = 0x2000u

const val GCAPS2_CLEARTYPE: UInt = 0x4000u

const val GCAPS2_ACC_DRIVER: UInt = 0x8000u

const val GCAPS2_BITMAPEXREUSE: UInt = 0x10000u

const val LA_GEOMETRIC: UInt = 0x1u

const val LA_ALTERNATE: UInt = 0x2u

const val LA_STARTGAP: UInt = 0x4u

const val LA_STYLED: UInt = 0x8u

const val JOIN_ROUND: Int = 0

const val JOIN_BEVEL: Int = 1

const val JOIN_MITER: Int = 2

const val ENDCAP_ROUND: Int = 0

const val ENDCAP_SQUARE: Int = 1

const val ENDCAP_BUTT: Int = 2

const val PRIMARY_ORDER_ABC: UInt = 0x0u

const val PRIMARY_ORDER_ACB: UInt = 0x1u

const val PRIMARY_ORDER_BAC: UInt = 0x2u

const val PRIMARY_ORDER_BCA: UInt = 0x3u

const val PRIMARY_ORDER_CBA: UInt = 0x4u

const val PRIMARY_ORDER_CAB: UInt = 0x5u

const val HT_PATSIZE_2x2: UInt = 0x0u

const val HT_PATSIZE_2x2_M: UInt = 0x1u

const val HT_PATSIZE_4x4: UInt = 0x2u

const val HT_PATSIZE_4x4_M: UInt = 0x3u

const val HT_PATSIZE_6x6: UInt = 0x4u

const val HT_PATSIZE_6x6_M: UInt = 0x5u

const val HT_PATSIZE_8x8: UInt = 0x6u

const val HT_PATSIZE_8x8_M: UInt = 0x7u

const val HT_PATSIZE_10x10: UInt = 0x8u

const val HT_PATSIZE_10x10_M: UInt = 0x9u

const val HT_PATSIZE_12x12: UInt = 0xau

const val HT_PATSIZE_12x12_M: UInt = 0xbu

const val HT_PATSIZE_14x14: UInt = 0xcu

const val HT_PATSIZE_14x14_M: UInt = 0xdu

const val HT_PATSIZE_16x16: UInt = 0xeu

const val HT_PATSIZE_16x16_M: UInt = 0xfu

const val HT_PATSIZE_SUPERCELL: UInt = 0x10u

const val HT_PATSIZE_SUPERCELL_M: UInt = 0x11u

const val HT_PATSIZE_USER: UInt = 0x12u

const val HT_PATSIZE_MAX_INDEX: UInt = 0x12u

const val HT_PATSIZE_DEFAULT: UInt = 0x11u

const val HT_USERPAT_CX_MIN: UInt = 0x4u

const val HT_USERPAT_CX_MAX: UInt = 0x100u

const val HT_USERPAT_CY_MIN: UInt = 0x4u

const val HT_USERPAT_CY_MAX: UInt = 0x100u

const val HT_FORMAT_1BPP: UInt = 0x0u

const val HT_FORMAT_4BPP: UInt = 0x2u

const val HT_FORMAT_4BPP_IRGB: UInt = 0x3u

const val HT_FORMAT_8BPP: UInt = 0x4u

const val HT_FORMAT_16BPP: UInt = 0x5u

const val HT_FORMAT_24BPP: UInt = 0x6u

const val HT_FORMAT_32BPP: UInt = 0x7u

const val WINDDI_MAX_BROADCAST_CONTEXT: UInt = 0x40u

const val HT_FLAG_SQUARE_DEVICE_PEL: UInt = 0x1u

const val HT_FLAG_HAS_BLACK_DYE: UInt = 0x2u

const val HT_FLAG_ADDITIVE_PRIMS: UInt = 0x4u

const val HT_FLAG_USE_8BPP_BITMASK: UInt = 0x8u

const val HT_FLAG_INK_HIGH_ABSORPTION: UInt = 0x10u

const val HT_FLAG_INK_ABSORPTION_INDICES: UInt = 0x60u

const val HT_FLAG_DO_DEVCLR_XFORM: UInt = 0x80u

const val HT_FLAG_OUTPUT_CMY: UInt = 0x100u

const val HT_FLAG_PRINT_DRAFT_MODE: UInt = 0x200u

const val HT_FLAG_INVERT_8BPP_BITMASK_IDX: UInt = 0x400u

const val HT_FLAG_8BPP_CMY332_MASK: UInt = 0xff000000u

const val HT_FLAG_INK_ABSORPTION_IDX0: UInt = 0x0u

const val HT_FLAG_INK_ABSORPTION_IDX1: UInt = 0x20u

const val HT_FLAG_INK_ABSORPTION_IDX2: UInt = 0x40u

const val HT_FLAG_INK_ABSORPTION_IDX3: UInt = 0x60u

const val HT_FLAG_NORMAL_INK_ABSORPTION: UInt = 0x0u

const val HT_FLAG_LOW_INK_ABSORPTION: UInt = 0x20u

const val HT_FLAG_LOWER_INK_ABSORPTION: UInt = 0x40u

const val HT_FLAG_LOWEST_INK_ABSORPTION: UInt = 0x60u

const val PPC_DEFAULT: UInt = 0x0u

const val PPC_UNDEFINED: UInt = 0x1u

const val PPC_RGB_ORDER_VERTICAL_STRIPES: UInt = 0x2u

const val PPC_BGR_ORDER_VERTICAL_STRIPES: UInt = 0x3u

const val PPC_RGB_ORDER_HORIZONTAL_STRIPES: UInt = 0x4u

const val PPC_BGR_ORDER_HORIZONTAL_STRIPES: UInt = 0x5u

const val PPG_DEFAULT: UInt = 0x0u

const val PPG_SRGB: UInt = 0x1u

const val BR_DEVICE_ICM: UInt = 0x1u

const val BR_HOST_ICM: UInt = 0x2u

const val BR_CMYKCOLOR: UInt = 0x4u

const val BR_ORIGCOLOR: UInt = 0x8u

const val FO_SIM_BOLD: UInt = 0x2000u

const val FO_SIM_ITALIC: UInt = 0x4000u

const val FO_EM_HEIGHT: UInt = 0x8000u

const val FO_GRAY16: UInt = 0x10000u

const val FO_NOGRAY16: UInt = 0x20000u

const val FO_NOHINTS: UInt = 0x40000u

const val FO_NO_CHOICE: UInt = 0x80000u

const val FO_CFF: UInt = 0x100000u

const val FO_POSTSCRIPT: UInt = 0x200000u

const val FO_MULTIPLEMASTER: UInt = 0x400000u

const val FO_VERT_FACE: UInt = 0x800000u

const val FO_DBCS_FONT: UInt = 0x1000000u

const val FO_NOCLEARTYPE: UInt = 0x2000000u

const val FO_CLEARTYPE_X: UInt = 0x10000000u

const val FO_CLEARTYPE_Y: UInt = 0x20000000u

const val FO_CLEARTYPENATURAL_X: UInt = 0x40000000u

const val DC_TRIVIAL: UInt = 0x0u

const val DC_RECT: UInt = 0x1u

const val DC_COMPLEX: UInt = 0x3u

const val FC_RECT: UInt = 0x1u

const val FC_RECT4: UInt = 0x2u

const val FC_COMPLEX: UInt = 0x3u

const val TC_RECTANGLES: UInt = 0x0u

const val TC_PATHOBJ: UInt = 0x2u

const val OC_BANK_CLIP: UInt = 0x1u

const val CT_RECTANGLES: Int = 0

const val CD_RIGHTDOWN: Int = 0

const val CD_LEFTDOWN: Int = 1

const val CD_RIGHTUP: Int = 2

const val CD_LEFTUP: Int = 3

const val CD_ANY: Int = 4

const val CD_LEFTWARDS: Int = 1

const val CD_UPWARDS: Int = 2

const val FO_HGLYPHS: Int = 0

const val FO_GLYPHBITS: Int = 1

const val FO_PATHOBJ: Int = 2

const val FD_NEGATIVE_FONT: Int = 1

const val FO_DEVICE_FONT: Int = 1

const val FO_OUTLINE_CAPABLE: Int = 2

const val SO_FLAG_DEFAULT_PLACEMENT: UInt = 0x1u

const val SO_HORIZONTAL: UInt = 0x2u

const val SO_VERTICAL: UInt = 0x4u

const val SO_REVERSED: UInt = 0x8u

const val SO_ZERO_BEARINGS: UInt = 0x10u

const val SO_CHAR_INC_EQUAL_BM_BASE: UInt = 0x20u

const val SO_MAXEXT_EQUAL_BM_SIDE: UInt = 0x40u

const val SO_DO_NOT_SUBSTITUTE_DEVICE_FONT: UInt = 0x80u

const val SO_GLYPHINDEX_TEXTOUT: UInt = 0x100u

const val SO_ESC_NOT_ORIENT: UInt = 0x200u

const val SO_DXDY: UInt = 0x400u

const val SO_CHARACTER_EXTRA: UInt = 0x800u

const val SO_BREAK_EXTRA: UInt = 0x1000u

const val FO_ATTR_MODE_ROTATE: UInt = 0x1u

const val PAL_INDEXED: UInt = 0x1u

const val PAL_BITFIELDS: UInt = 0x2u

const val PAL_RGB: UInt = 0x4u

const val PAL_BGR: UInt = 0x8u

const val PAL_CMYK: UInt = 0x10u

const val PO_BEZIERS: UInt = 0x1u

const val PO_ELLIPSE: UInt = 0x2u

const val PO_ALL_INTEGERS: UInt = 0x4u

const val PO_ENUM_AS_INTEGERS: UInt = 0x8u

const val PO_WIDENED: UInt = 0x10u

const val PD_BEGINSUBPATH: UInt = 0x1u

const val PD_ENDSUBPATH: UInt = 0x2u

const val PD_RESETSTYLE: UInt = 0x4u

const val PD_CLOSEFIGURE: UInt = 0x8u

const val PD_BEZIERS: UInt = 0x10u

const val SGI_EXTRASPACE: UInt = 0x0u

const val STYPE_BITMAP: Int = 0

const val STYPE_DEVBITMAP: Int = 3

const val BMF_1BPP: Int = 1

const val BMF_4BPP: Int = 2

const val BMF_8BPP: Int = 3

const val BMF_16BPP: Int = 4

const val BMF_24BPP: Int = 5

const val BMF_32BPP: Int = 6

const val BMF_4RLE: Int = 7

const val BMF_8RLE: Int = 8

const val BMF_JPEG: Int = 9

const val BMF_PNG: Int = 10

const val BMF_TOPDOWN: UInt = 0x1u

const val BMF_NOZEROINIT: UInt = 0x2u

const val BMF_DONTCACHE: UInt = 0x4u

const val BMF_USERMEM: UInt = 0x8u

const val BMF_KMSECTION: UInt = 0x10u

const val BMF_NOTSYSMEM: UInt = 0x20u

const val BMF_WINDOW_BLT: UInt = 0x40u

const val BMF_UMPDMEM: UInt = 0x80u

const val BMF_TEMP_ALPHA: UInt = 0x100u

const val BMF_ACC_NOTIFY: UInt = 0x8000u

const val BMF_RMT_ENTER: UInt = 0x4000u

const val BMF_RESERVED: UInt = 0x3e00u

const val GX_IDENTITY: Int = 0

const val GX_OFFSET: Int = 1

const val GX_SCALE: Int = 2

const val GX_GENERAL: Int = 3

const val XF_LTOL: Int = 0

const val XF_INV_LTOL: Int = 1

const val XF_LTOFX: Int = 2

const val XF_INV_FXTOL: Int = 3

const val XO_TRIVIAL: UInt = 0x1u

const val XO_TABLE: UInt = 0x2u

const val XO_TO_MONO: UInt = 0x4u

const val XO_FROM_CMYK: UInt = 0x8u

const val XO_DEVICE_ICM: UInt = 0x10u

const val XO_HOST_ICM: UInt = 0x20u

const val XO_SRCPALETTE: UInt = 0x1u

const val XO_DESTPALETTE: UInt = 0x2u

const val XO_DESTDCPALETTE: UInt = 0x3u

const val XO_SRCBITFIELDS: UInt = 0x4u

const val XO_DESTBITFIELDS: UInt = 0x5u

const val HOOK_BITBLT: UInt = 0x1u

const val HOOK_STRETCHBLT: UInt = 0x2u

const val HOOK_PLGBLT: UInt = 0x4u

const val HOOK_TEXTOUT: UInt = 0x8u

const val HOOK_PAINT: UInt = 0x10u

const val HOOK_STROKEPATH: UInt = 0x20u

const val HOOK_FILLPATH: UInt = 0x40u

const val HOOK_STROKEANDFILLPATH: UInt = 0x80u

const val HOOK_LINETO: UInt = 0x100u

const val HOOK_COPYBITS: UInt = 0x400u

const val HOOK_MOVEPANNING: UInt = 0x800u

const val HOOK_SYNCHRONIZE: UInt = 0x1000u

const val HOOK_STRETCHBLTROP: UInt = 0x2000u

const val HOOK_SYNCHRONIZEACCESS: UInt = 0x4000u

const val HOOK_TRANSPARENTBLT: UInt = 0x8000u

const val HOOK_ALPHABLEND: UInt = 0x10000u

const val HOOK_GRADIENTFILL: UInt = 0x20000u

const val HOOK_FLAGS: UInt = 0x3b5ffu

const val MS_NOTSYSTEMMEMORY: UInt = 0x1u

const val MS_SHAREDACCESS: UInt = 0x2u

const val MS_CDDDEVICEBITMAP: UInt = 0x4u

const val MS_REUSEDDEVICEBITMAP: UInt = 0x8u

const val DRVQUERY_USERMODE: UInt = 0x1u

const val HS_DDI_MAX: UInt = 0x6u

const val DRD_SUCCESS: UInt = 0x0u

const val DRD_ERROR: UInt = 0x1u

const val SS_SAVE: UInt = 0x0u

const val SS_RESTORE: UInt = 0x1u

const val SS_FREE: UInt = 0x2u

const val CDBEX_REDIRECTION: UInt = 0x1u

const val CDBEX_DXINTEROP: UInt = 0x2u

const val CDBEX_NTSHAREDSURFACEHANDLE: UInt = 0x4u

const val CDBEX_CROSSADAPTER: UInt = 0x8u

const val CDBEX_REUSE: UInt = 0x10u

const val WINDDI_MAXSETPALETTECOLORS: UInt = 0x100u

const val WINDDI_MAXSETPALETTECOLORINDEX: UInt = 0xffu

const val DM_DEFAULT: UInt = 0x1u

const val DM_MONOCHROME: UInt = 0x2u

const val DCR_SOLID: UInt = 0x0u

const val DCR_DRIVER: UInt = 0x1u

const val DCR_HALFTONE: UInt = 0x2u

const val RB_DITHERCOLOR: Int = -2147483648

const val QFT_LIGATURES: Int = 1

const val QFT_KERNPAIRS: Int = 2

const val QFT_GLYPHSET: Int = 3

const val QFD_GLYPHANDBITMAP: Int = 1

const val QFD_GLYPHANDOUTLINE: Int = 2

const val QFD_MAXEXTENTS: Int = 3

const val QFD_TT_GLYPHANDBITMAP: Int = 4

const val QFD_TT_GRAY1_BITMAP: Int = 5

const val QFD_TT_GRAY2_BITMAP: Int = 6

const val QFD_TT_GRAY4_BITMAP: Int = 8

const val QFD_TT_GRAY8_BITMAP: Int = 9

const val QFD_TT_MONO_BITMAP: Int = 5

const val QC_OUTLINES: UInt = 0x1u

const val QC_1BIT: UInt = 0x2u

const val QC_4BIT: UInt = 0x4u

const val FF_SIGNATURE_VERIFIED: UInt = 0x1u

const val FF_IGNORED_SIGNATURE: UInt = 0x2u

const val QAW_GETWIDTHS: UInt = 0x0u

const val QAW_GETEASYWIDTHS: UInt = 0x1u

const val TTO_METRICS_ONLY: UInt = 0x1u

const val TTO_QUBICS: UInt = 0x2u

const val TTO_UNHINTED: UInt = 0x4u

const val QFF_DESCRIPTION: Int = 1

const val QFF_NUMFACES: Int = 2

const val FP_ALTERNATEMODE: Int = 1

const val FP_WINDINGMODE: Int = 2

const val SPS_ERROR: UInt = 0x0u

const val SPS_DECLINE: UInt = 0x1u

const val SPS_ACCEPT_NOEXCLUDE: UInt = 0x2u

const val SPS_ACCEPT_EXCLUDE: UInt = 0x3u

const val SPS_ACCEPT_SYNCHRONOUS: UInt = 0x4u

const val SPS_CHANGE: Int = 1

const val SPS_ASYNCCHANGE: Int = 2

const val SPS_ANIMATESTART: Int = 4

const val SPS_ANIMATEUPDATE: Int = 8

const val SPS_ALPHA: Int = 16

const val SPS_RESERVED: Int = 32

const val SPS_RESERVED1: Int = 64

const val SPS_FLAGSMASK: Int = 255

const val SPS_LENGTHMASK: Int = 3840

const val SPS_FREQMASK: Int = 1044480

const val ED_ABORTDOC: UInt = 0x1u

const val IGRF_RGB_256BYTES: UInt = 0x0u

const val IGRF_RGB_256WORDS: UInt = 0x1u

const val QDS_CHECKJPEGFORMAT: UInt = 0x0u

const val QDS_CHECKPNGFORMAT: UInt = 0x1u

const val DSS_TIMER_EVENT: UInt = 0x1u

const val DSS_FLUSH_EVENT: UInt = 0x2u

const val DSS_RESERVED: UInt = 0x4u

const val DSS_RESERVED1: UInt = 0x8u

const val DSS_RESERVED2: UInt = 0x10u

const val DN_ACCELERATION_LEVEL: UInt = 0x1u

const val DN_DEVICE_ORIGIN: UInt = 0x2u

const val DN_SLEEP_MODE: UInt = 0x3u

const val DN_DRAWING_BEGIN: UInt = 0x4u

const val DN_ASSOCIATE_WINDOW: UInt = 0x5u

const val DN_COMPOSITION_CHANGED: UInt = 0x6u

const val DN_DRAWING_BEGIN_APIBITMAP: UInt = 0x7u

const val DN_SURFOBJ_DESTRUCTION: UInt = 0x8u

const val WOC_RGN_CLIENT_DELTA: UInt = 0x1u

const val WOC_RGN_CLIENT: UInt = 0x2u

const val WOC_RGN_SURFACE_DELTA: UInt = 0x4u

const val WOC_RGN_SURFACE: UInt = 0x8u

const val WOC_CHANGED: UInt = 0x10u

const val WOC_DELETE: UInt = 0x20u

const val WOC_DRAWN: UInt = 0x40u

const val WOC_SPRITE_OVERLAP: UInt = 0x80u

const val WOC_SPRITE_NO_OVERLAP: UInt = 0x100u

const val WOC_RGN_SPRITE: UInt = 0x200u

const val WO_RGN_CLIENT_DELTA: UInt = 0x1u

const val WO_RGN_CLIENT: UInt = 0x2u

const val WO_RGN_SURFACE_DELTA: UInt = 0x4u

const val WO_RGN_SURFACE: UInt = 0x8u

const val WO_RGN_UPDATE_ALL: UInt = 0x10u

const val WO_RGN_WINDOW: UInt = 0x20u

const val WO_DRAW_NOTIFY: UInt = 0x40u

const val WO_SPRITE_NOTIFY: UInt = 0x80u

const val WO_RGN_DESKTOP_COORD: UInt = 0x100u

const val WO_RGN_SPRITE: UInt = 0x200u

const val EHN_RESTORED: UInt = 0x0u

const val EHN_ERROR: UInt = 0x1u

const val ECS_TEARDOWN: UInt = 0x1u

const val ECS_REDRAW: UInt = 0x2u

const val DEVHTADJF_COLOR_DEVICE: UInt = 0x1u

const val DEVHTADJF_ADDITIVE_DEVICE: UInt = 0x2u

const val FL_ZERO_MEMORY: UInt = 0x1u

const val FL_NONPAGED_MEMORY: UInt = 0x2u

const val FL_NON_SESSION: UInt = 0x4u

const val QSA_MMX: UInt = 0x100u

const val QSA_SSE: UInt = 0x2000u

const val QSA_3DNOW: UInt = 0x4000u

const val QSA_SSE1: UInt = 0x2000u

const val QSA_SSE2: UInt = 0x10000u

const val QSA_SSE3: UInt = 0x80000u

const val ENG_FNT_CACHE_READ_FAULT: UInt = 0x1u

const val ENG_FNT_CACHE_WRITE_FAULT: UInt = 0x2u

const val DRH_APIBITMAP: UInt = 0x1u

const val MC_CAPS_NONE: UInt = 0x0u

const val MC_CAPS_MONITOR_TECHNOLOGY_TYPE: UInt = 0x1u

const val MC_CAPS_BRIGHTNESS: UInt = 0x2u

const val MC_CAPS_CONTRAST: UInt = 0x4u

const val MC_CAPS_COLOR_TEMPERATURE: UInt = 0x8u

const val MC_CAPS_RED_GREEN_BLUE_GAIN: UInt = 0x10u

const val MC_CAPS_RED_GREEN_BLUE_DRIVE: UInt = 0x20u

const val MC_CAPS_DEGAUSS: UInt = 0x40u

const val MC_CAPS_DISPLAY_AREA_POSITION: UInt = 0x80u

const val MC_CAPS_DISPLAY_AREA_SIZE: UInt = 0x100u

const val MC_CAPS_RESTORE_FACTORY_DEFAULTS: UInt = 0x400u

const val MC_CAPS_RESTORE_FACTORY_COLOR_DEFAULTS: UInt = 0x800u

const val MC_RESTORE_FACTORY_DEFAULTS_ENABLES_MONITOR_SETTINGS: UInt = 0x1000u

const val MC_SUPPORTED_COLOR_TEMPERATURE_NONE: UInt = 0x0u

const val MC_SUPPORTED_COLOR_TEMPERATURE_4000K: UInt = 0x1u

const val MC_SUPPORTED_COLOR_TEMPERATURE_5000K: UInt = 0x2u

const val MC_SUPPORTED_COLOR_TEMPERATURE_6500K: UInt = 0x4u

const val MC_SUPPORTED_COLOR_TEMPERATURE_7500K: UInt = 0x8u

const val MC_SUPPORTED_COLOR_TEMPERATURE_8200K: UInt = 0x10u

const val MC_SUPPORTED_COLOR_TEMPERATURE_9300K: UInt = 0x20u

const val MC_SUPPORTED_COLOR_TEMPERATURE_10000K: UInt = 0x40u

const val MC_SUPPORTED_COLOR_TEMPERATURE_11500K: UInt = 0x80u

const val PHYSICAL_MONITOR_DESCRIPTION_SIZE: UInt = 0x80u

const val GETCONNECTEDIDS_TARGET: UInt = 0x0u

const val GETCONNECTEDIDS_SOURCE: UInt = 0x1u

const val S_INIT: UInt = 0x2u

const val SETCONFIGURATION_STATUS_APPLIED: UInt = 0x0u

const val SETCONFIGURATION_STATUS_ADDITIONAL: UInt = 0x1u

const val SETCONFIGURATION_STATUS_OVERRIDDEN: UInt = 0x2u

fun GetNumberOfPhysicalMonitorsFromHMONITOR(hMonitor: CPointer<*>?, pdwNumberOfPhysicalMonitors: CPointer<*>?): Int = proc(procs, 0, "dxva2.dll", "GetNumberOfPhysicalMonitorsFromHMONITOR").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMonitor), address(pdwNumberOfPhysicalMonitors))

fun GetNumberOfPhysicalMonitorsFromHMONITOR(hMonitor: CValuesRef<*>?, pdwNumberOfPhysicalMonitors: CValuesRef<*>?): Int = memScoped { GetNumberOfPhysicalMonitorsFromHMONITOR(hMonitor?.getPointer(this), pdwNumberOfPhysicalMonitors?.getPointer(this)) }

fun GetNumberOfPhysicalMonitorsFromIDirect3DDevice9(pDirect3DDevice9: CPointer<*>?, pdwNumberOfPhysicalMonitors: CPointer<*>?): Int = proc(procs, 1, "dxva2.dll", "GetNumberOfPhysicalMonitorsFromIDirect3DDevice9").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pDirect3DDevice9), address(pdwNumberOfPhysicalMonitors))

fun GetNumberOfPhysicalMonitorsFromIDirect3DDevice9(pDirect3DDevice9: CValuesRef<*>?, pdwNumberOfPhysicalMonitors: CValuesRef<*>?): Int = memScoped { GetNumberOfPhysicalMonitorsFromIDirect3DDevice9(pDirect3DDevice9?.getPointer(this), pdwNumberOfPhysicalMonitors?.getPointer(this)) }

fun GetPhysicalMonitorsFromHMONITOR(hMonitor: CPointer<*>?, dwPhysicalMonitorArraySize: UInt, pPhysicalMonitorArray: CPointer<*>?): Int = proc(procs, 2, "dxva2.dll", "GetPhysicalMonitorsFromHMONITOR").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hMonitor), dwPhysicalMonitorArraySize.toInt(), address(pPhysicalMonitorArray))

fun GetPhysicalMonitorsFromHMONITOR(hMonitor: CValuesRef<*>?, dwPhysicalMonitorArraySize: UInt, pPhysicalMonitorArray: CValuesRef<*>?): Int = memScoped { GetPhysicalMonitorsFromHMONITOR(hMonitor?.getPointer(this), dwPhysicalMonitorArraySize, pPhysicalMonitorArray?.getPointer(this)) }

fun GetPhysicalMonitorsFromIDirect3DDevice9(pDirect3DDevice9: CPointer<*>?, dwPhysicalMonitorArraySize: UInt, pPhysicalMonitorArray: CPointer<*>?): Int = proc(procs, 3, "dxva2.dll", "GetPhysicalMonitorsFromIDirect3DDevice9").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pDirect3DDevice9), dwPhysicalMonitorArraySize.toInt(), address(pPhysicalMonitorArray))

fun GetPhysicalMonitorsFromIDirect3DDevice9(pDirect3DDevice9: CValuesRef<*>?, dwPhysicalMonitorArraySize: UInt, pPhysicalMonitorArray: CValuesRef<*>?): Int = memScoped { GetPhysicalMonitorsFromIDirect3DDevice9(pDirect3DDevice9?.getPointer(this), dwPhysicalMonitorArraySize, pPhysicalMonitorArray?.getPointer(this)) }

fun DestroyPhysicalMonitor(hMonitor: CPointer<*>?): Int = proc(procs, 4, "dxva2.dll", "DestroyPhysicalMonitor").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMonitor))

fun DestroyPhysicalMonitor(hMonitor: CValuesRef<*>?): Int = memScoped { DestroyPhysicalMonitor(hMonitor?.getPointer(this)) }

fun DestroyPhysicalMonitors(dwPhysicalMonitorArraySize: UInt, pPhysicalMonitorArray: CPointer<*>?): Int = proc(procs, 5, "dxva2.dll", "DestroyPhysicalMonitors").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwPhysicalMonitorArraySize.toInt(), address(pPhysicalMonitorArray))

fun DestroyPhysicalMonitors(dwPhysicalMonitorArraySize: UInt, pPhysicalMonitorArray: CValuesRef<*>?): Int = memScoped { DestroyPhysicalMonitors(dwPhysicalMonitorArraySize, pPhysicalMonitorArray?.getPointer(this)) }

fun GetVCPFeatureAndVCPFeatureReply(hMonitor: CPointer<*>?, bVCPCode: UByte, pvct: CPointer<*>?, pdwCurrentValue: CPointer<*>?, pdwMaximumValue: CPointer<*>?): Int = proc(procs, 6, "dxva2.dll", "GetVCPFeatureAndVCPFeatureReply").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hMonitor), bVCPCode.toInt(), address(pvct), address(pdwCurrentValue), address(pdwMaximumValue))

fun GetVCPFeatureAndVCPFeatureReply(hMonitor: CValuesRef<*>?, bVCPCode: UByte, pvct: CValuesRef<*>?, pdwCurrentValue: CValuesRef<*>?, pdwMaximumValue: CValuesRef<*>?): Int = memScoped { GetVCPFeatureAndVCPFeatureReply(hMonitor?.getPointer(this), bVCPCode, pvct?.getPointer(this), pdwCurrentValue?.getPointer(this), pdwMaximumValue?.getPointer(this)) }

fun SetVCPFeature(hMonitor: CPointer<*>?, bVCPCode: UByte, dwNewValue: UInt): Int = proc(procs, 7, "dxva2.dll", "SetVCPFeature").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMonitor), bVCPCode.toInt(), dwNewValue.toInt())

fun SetVCPFeature(hMonitor: CValuesRef<*>?, bVCPCode: UByte, dwNewValue: UInt): Int = memScoped { SetVCPFeature(hMonitor?.getPointer(this), bVCPCode, dwNewValue) }

fun SaveCurrentSettings(hMonitor: CPointer<*>?): Int = proc(procs, 8, "dxva2.dll", "SaveCurrentSettings").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMonitor))

fun SaveCurrentSettings(hMonitor: CValuesRef<*>?): Int = memScoped { SaveCurrentSettings(hMonitor?.getPointer(this)) }

fun GetCapabilitiesStringLength(hMonitor: CPointer<*>?, pdwCapabilitiesStringLengthInCharacters: CPointer<*>?): Int = proc(procs, 9, "dxva2.dll", "GetCapabilitiesStringLength").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMonitor), address(pdwCapabilitiesStringLengthInCharacters))

fun GetCapabilitiesStringLength(hMonitor: CValuesRef<*>?, pdwCapabilitiesStringLengthInCharacters: CValuesRef<*>?): Int = memScoped { GetCapabilitiesStringLength(hMonitor?.getPointer(this), pdwCapabilitiesStringLengthInCharacters?.getPointer(this)) }

fun CapabilitiesRequestAndCapabilitiesReply(hMonitor: CPointer<*>?, pszASCIICapabilitiesString: CPointer<*>?, dwCapabilitiesStringLengthInCharacters: UInt): Int = proc(procs, 10, "dxva2.dll", "CapabilitiesRequestAndCapabilitiesReply").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hMonitor), address(pszASCIICapabilitiesString), dwCapabilitiesStringLengthInCharacters.toInt())

fun CapabilitiesRequestAndCapabilitiesReply(hMonitor: CValuesRef<*>?, pszASCIICapabilitiesString: CValuesRef<*>?, dwCapabilitiesStringLengthInCharacters: UInt): Int = memScoped { CapabilitiesRequestAndCapabilitiesReply(hMonitor?.getPointer(this), pszASCIICapabilitiesString?.getPointer(this), dwCapabilitiesStringLengthInCharacters) }

fun GetTimingReport(hMonitor: CPointer<*>?, pmtrMonitorTimingReport: CPointer<*>?): Int = proc(procs, 11, "dxva2.dll", "GetTimingReport").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMonitor), address(pmtrMonitorTimingReport))

fun GetTimingReport(hMonitor: CValuesRef<*>?, pmtrMonitorTimingReport: CValuesRef<*>?): Int = memScoped { GetTimingReport(hMonitor?.getPointer(this), pmtrMonitorTimingReport?.getPointer(this)) }

fun GetMonitorCapabilities(hMonitor: CPointer<*>?, pdwMonitorCapabilities: CPointer<*>?, pdwSupportedColorTemperatures: CPointer<*>?): Int = proc(procs, 12, "dxva2.dll", "GetMonitorCapabilities").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hMonitor), address(pdwMonitorCapabilities), address(pdwSupportedColorTemperatures))

fun GetMonitorCapabilities(hMonitor: CValuesRef<*>?, pdwMonitorCapabilities: CValuesRef<*>?, pdwSupportedColorTemperatures: CValuesRef<*>?): Int = memScoped { GetMonitorCapabilities(hMonitor?.getPointer(this), pdwMonitorCapabilities?.getPointer(this), pdwSupportedColorTemperatures?.getPointer(this)) }

fun SaveCurrentMonitorSettings(hMonitor: CPointer<*>?): Int = proc(procs, 13, "dxva2.dll", "SaveCurrentMonitorSettings").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMonitor))

fun SaveCurrentMonitorSettings(hMonitor: CValuesRef<*>?): Int = memScoped { SaveCurrentMonitorSettings(hMonitor?.getPointer(this)) }

fun GetMonitorTechnologyType(hMonitor: CPointer<*>?, pdtyDisplayTechnologyType: CPointer<*>?): Int = proc(procs, 14, "dxva2.dll", "GetMonitorTechnologyType").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMonitor), address(pdtyDisplayTechnologyType))

fun GetMonitorTechnologyType(hMonitor: CValuesRef<*>?, pdtyDisplayTechnologyType: CValuesRef<*>?): Int = memScoped { GetMonitorTechnologyType(hMonitor?.getPointer(this), pdtyDisplayTechnologyType?.getPointer(this)) }

fun GetMonitorBrightness(hMonitor: CPointer<*>?, pdwMinimumBrightness: CPointer<*>?, pdwCurrentBrightness: CPointer<*>?, pdwMaximumBrightness: CPointer<*>?): Int = proc(procs, 15, "dxva2.dll", "GetMonitorBrightness").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hMonitor), address(pdwMinimumBrightness), address(pdwCurrentBrightness), address(pdwMaximumBrightness))

fun GetMonitorBrightness(hMonitor: CValuesRef<*>?, pdwMinimumBrightness: CValuesRef<*>?, pdwCurrentBrightness: CValuesRef<*>?, pdwMaximumBrightness: CValuesRef<*>?): Int = memScoped { GetMonitorBrightness(hMonitor?.getPointer(this), pdwMinimumBrightness?.getPointer(this), pdwCurrentBrightness?.getPointer(this), pdwMaximumBrightness?.getPointer(this)) }

fun GetMonitorContrast(hMonitor: CPointer<*>?, pdwMinimumContrast: CPointer<*>?, pdwCurrentContrast: CPointer<*>?, pdwMaximumContrast: CPointer<*>?): Int = proc(procs, 16, "dxva2.dll", "GetMonitorContrast").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hMonitor), address(pdwMinimumContrast), address(pdwCurrentContrast), address(pdwMaximumContrast))

fun GetMonitorContrast(hMonitor: CValuesRef<*>?, pdwMinimumContrast: CValuesRef<*>?, pdwCurrentContrast: CValuesRef<*>?, pdwMaximumContrast: CValuesRef<*>?): Int = memScoped { GetMonitorContrast(hMonitor?.getPointer(this), pdwMinimumContrast?.getPointer(this), pdwCurrentContrast?.getPointer(this), pdwMaximumContrast?.getPointer(this)) }

fun GetMonitorColorTemperature(hMonitor: CPointer<*>?, pctCurrentColorTemperature: CPointer<*>?): Int = proc(procs, 17, "dxva2.dll", "GetMonitorColorTemperature").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hMonitor), address(pctCurrentColorTemperature))

fun GetMonitorColorTemperature(hMonitor: CValuesRef<*>?, pctCurrentColorTemperature: CValuesRef<*>?): Int = memScoped { GetMonitorColorTemperature(hMonitor?.getPointer(this), pctCurrentColorTemperature?.getPointer(this)) }

fun GetMonitorRedGreenOrBlueDrive(hMonitor: CPointer<*>?, dtDriveType: Int, pdwMinimumDrive: CPointer<*>?, pdwCurrentDrive: CPointer<*>?, pdwMaximumDrive: CPointer<*>?): Int = proc(procs, 18, "dxva2.dll", "GetMonitorRedGreenOrBlueDrive").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hMonitor), dtDriveType, address(pdwMinimumDrive), address(pdwCurrentDrive), address(pdwMaximumDrive))

fun GetMonitorRedGreenOrBlueDrive(hMonitor: CValuesRef<*>?, dtDriveType: Int, pdwMinimumDrive: CValuesRef<*>?, pdwCurrentDrive: CValuesRef<*>?, pdwMaximumDrive: CValuesRef<*>?): Int = memScoped { GetMonitorRedGreenOrBlueDrive(hMonitor?.getPointer(this), dtDriveType, pdwMinimumDrive?.getPointer(this), pdwCurrentDrive?.getPointer(this), pdwMaximumDrive?.getPointer(this)) }

fun GetMonitorRedGreenOrBlueGain(hMonitor: CPointer<*>?, gtGainType: Int, pdwMinimumGain: CPointer<*>?, pdwCurrentGain: CPointer<*>?, pdwMaximumGain: CPointer<*>?): Int = proc(procs, 19, "dxva2.dll", "GetMonitorRedGreenOrBlueGain").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hMonitor), gtGainType, address(pdwMinimumGain), address(pdwCurrentGain), address(pdwMaximumGain))

fun GetMonitorRedGreenOrBlueGain(hMonitor: CValuesRef<*>?, gtGainType: Int, pdwMinimumGain: CValuesRef<*>?, pdwCurrentGain: CValuesRef<*>?, pdwMaximumGain: CValuesRef<*>?): Int = memScoped { GetMonitorRedGreenOrBlueGain(hMonitor?.getPointer(this), gtGainType, pdwMinimumGain?.getPointer(this), pdwCurrentGain?.getPointer(this), pdwMaximumGain?.getPointer(this)) }

fun SetMonitorBrightness(hMonitor: CPointer<*>?, dwNewBrightness: UInt): Int = proc(procs, 20, "dxva2.dll", "SetMonitorBrightness").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hMonitor), dwNewBrightness.toInt())

fun SetMonitorBrightness(hMonitor: CValuesRef<*>?, dwNewBrightness: UInt): Int = memScoped { SetMonitorBrightness(hMonitor?.getPointer(this), dwNewBrightness) }

fun SetMonitorContrast(hMonitor: CPointer<*>?, dwNewContrast: UInt): Int = proc(procs, 21, "dxva2.dll", "SetMonitorContrast").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hMonitor), dwNewContrast.toInt())

fun SetMonitorContrast(hMonitor: CValuesRef<*>?, dwNewContrast: UInt): Int = memScoped { SetMonitorContrast(hMonitor?.getPointer(this), dwNewContrast) }

fun SetMonitorColorTemperature(hMonitor: CPointer<*>?, ctCurrentColorTemperature: Int): Int = proc(procs, 22, "dxva2.dll", "SetMonitorColorTemperature").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hMonitor), ctCurrentColorTemperature)

fun SetMonitorColorTemperature(hMonitor: CValuesRef<*>?, ctCurrentColorTemperature: Int): Int = memScoped { SetMonitorColorTemperature(hMonitor?.getPointer(this), ctCurrentColorTemperature) }

fun SetMonitorRedGreenOrBlueDrive(hMonitor: CPointer<*>?, dtDriveType: Int, dwNewDrive: UInt): Int = proc(procs, 23, "dxva2.dll", "SetMonitorRedGreenOrBlueDrive").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMonitor), dtDriveType, dwNewDrive.toInt())

fun SetMonitorRedGreenOrBlueDrive(hMonitor: CValuesRef<*>?, dtDriveType: Int, dwNewDrive: UInt): Int = memScoped { SetMonitorRedGreenOrBlueDrive(hMonitor?.getPointer(this), dtDriveType, dwNewDrive) }

fun SetMonitorRedGreenOrBlueGain(hMonitor: CPointer<*>?, gtGainType: Int, dwNewGain: UInt): Int = proc(procs, 24, "dxva2.dll", "SetMonitorRedGreenOrBlueGain").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMonitor), gtGainType, dwNewGain.toInt())

fun SetMonitorRedGreenOrBlueGain(hMonitor: CValuesRef<*>?, gtGainType: Int, dwNewGain: UInt): Int = memScoped { SetMonitorRedGreenOrBlueGain(hMonitor?.getPointer(this), gtGainType, dwNewGain) }

fun DegaussMonitor(hMonitor: CPointer<*>?): Int = proc(procs, 25, "dxva2.dll", "DegaussMonitor").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMonitor))

fun DegaussMonitor(hMonitor: CValuesRef<*>?): Int = memScoped { DegaussMonitor(hMonitor?.getPointer(this)) }

fun GetMonitorDisplayAreaSize(hMonitor: CPointer<*>?, stSizeType: Int, pdwMinimumWidthOrHeight: CPointer<*>?, pdwCurrentWidthOrHeight: CPointer<*>?, pdwMaximumWidthOrHeight: CPointer<*>?): Int = proc(procs, 26, "dxva2.dll", "GetMonitorDisplayAreaSize").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hMonitor), stSizeType, address(pdwMinimumWidthOrHeight), address(pdwCurrentWidthOrHeight), address(pdwMaximumWidthOrHeight))

fun GetMonitorDisplayAreaSize(hMonitor: CValuesRef<*>?, stSizeType: Int, pdwMinimumWidthOrHeight: CValuesRef<*>?, pdwCurrentWidthOrHeight: CValuesRef<*>?, pdwMaximumWidthOrHeight: CValuesRef<*>?): Int = memScoped { GetMonitorDisplayAreaSize(hMonitor?.getPointer(this), stSizeType, pdwMinimumWidthOrHeight?.getPointer(this), pdwCurrentWidthOrHeight?.getPointer(this), pdwMaximumWidthOrHeight?.getPointer(this)) }

fun GetMonitorDisplayAreaPosition(hMonitor: CPointer<*>?, ptPositionType: Int, pdwMinimumPosition: CPointer<*>?, pdwCurrentPosition: CPointer<*>?, pdwMaximumPosition: CPointer<*>?): Int = proc(procs, 27, "dxva2.dll", "GetMonitorDisplayAreaPosition").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(hMonitor), ptPositionType, address(pdwMinimumPosition), address(pdwCurrentPosition), address(pdwMaximumPosition))

fun GetMonitorDisplayAreaPosition(hMonitor: CValuesRef<*>?, ptPositionType: Int, pdwMinimumPosition: CValuesRef<*>?, pdwCurrentPosition: CValuesRef<*>?, pdwMaximumPosition: CValuesRef<*>?): Int = memScoped { GetMonitorDisplayAreaPosition(hMonitor?.getPointer(this), ptPositionType, pdwMinimumPosition?.getPointer(this), pdwCurrentPosition?.getPointer(this), pdwMaximumPosition?.getPointer(this)) }

fun SetMonitorDisplayAreaSize(hMonitor: CPointer<*>?, stSizeType: Int, dwNewDisplayAreaWidthOrHeight: UInt): Int = proc(procs, 28, "dxva2.dll", "SetMonitorDisplayAreaSize").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMonitor), stSizeType, dwNewDisplayAreaWidthOrHeight.toInt())

fun SetMonitorDisplayAreaSize(hMonitor: CValuesRef<*>?, stSizeType: Int, dwNewDisplayAreaWidthOrHeight: UInt): Int = memScoped { SetMonitorDisplayAreaSize(hMonitor?.getPointer(this), stSizeType, dwNewDisplayAreaWidthOrHeight) }

fun SetMonitorDisplayAreaPosition(hMonitor: CPointer<*>?, ptPositionType: Int, dwNewPosition: UInt): Int = proc(procs, 29, "dxva2.dll", "SetMonitorDisplayAreaPosition").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hMonitor), ptPositionType, dwNewPosition.toInt())

fun SetMonitorDisplayAreaPosition(hMonitor: CValuesRef<*>?, ptPositionType: Int, dwNewPosition: UInt): Int = memScoped { SetMonitorDisplayAreaPosition(hMonitor?.getPointer(this), ptPositionType, dwNewPosition) }

fun RestoreMonitorFactoryColorDefaults(hMonitor: CPointer<*>?): Int = proc(procs, 30, "dxva2.dll", "RestoreMonitorFactoryColorDefaults").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMonitor))

fun RestoreMonitorFactoryColorDefaults(hMonitor: CValuesRef<*>?): Int = memScoped { RestoreMonitorFactoryColorDefaults(hMonitor?.getPointer(this)) }

fun RestoreMonitorFactoryDefaults(hMonitor: CPointer<*>?): Int = proc(procs, 31, "dxva2.dll", "RestoreMonitorFactoryDefaults").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMonitor))

fun RestoreMonitorFactoryDefaults(hMonitor: CValuesRef<*>?): Int = memScoped { RestoreMonitorFactoryDefaults(hMonitor?.getPointer(this)) }

fun BRUSHOBJ_pvAllocRbrush(pbo: CPointer<*>?, cj: UInt): COpaquePointer? = proc(procs, 32, "GDI32.dll", "BRUSHOBJ_pvAllocRbrush").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pbo), cj.toInt()).toCPointer<COpaque>()

fun BRUSHOBJ_pvAllocRbrush(pbo: CValuesRef<*>?, cj: UInt): COpaquePointer? = memScoped { BRUSHOBJ_pvAllocRbrush(pbo?.getPointer(this), cj) }

fun BRUSHOBJ_pvGetRbrush(pbo: CPointer<*>?): COpaquePointer? = proc(procs, 33, "GDI32.dll", "BRUSHOBJ_pvGetRbrush").toCPointer<CFunction<(Long) -> Long>>()!!(address(pbo)).toCPointer<COpaque>()

fun BRUSHOBJ_pvGetRbrush(pbo: CValuesRef<*>?): COpaquePointer? = memScoped { BRUSHOBJ_pvGetRbrush(pbo?.getPointer(this)) }

fun BRUSHOBJ_ulGetBrushColor(pbo: CPointer<*>?): UInt = proc(procs, 34, "GDI32.dll", "BRUSHOBJ_ulGetBrushColor").toCPointer<CFunction<(Long) -> Int>>()!!(address(pbo)).toUInt()

fun BRUSHOBJ_ulGetBrushColor(pbo: CValuesRef<*>?): UInt = memScoped { BRUSHOBJ_ulGetBrushColor(pbo?.getPointer(this)) }

fun BRUSHOBJ_hGetColorTransform(pbo: CPointer<*>?): COpaquePointer? = proc(procs, 35, "GDI32.dll", "BRUSHOBJ_hGetColorTransform").toCPointer<CFunction<(Long) -> Long>>()!!(address(pbo)).toCPointer<COpaque>()

fun BRUSHOBJ_hGetColorTransform(pbo: CValuesRef<*>?): COpaquePointer? = memScoped { BRUSHOBJ_hGetColorTransform(pbo?.getPointer(this)) }

fun CLIPOBJ_cEnumStart(pco: CPointer<*>?, bAll: Int, iType: UInt, iDirection: UInt, cLimit: UInt): UInt = proc(procs, 36, "GDI32.dll", "CLIPOBJ_cEnumStart").toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(pco), bAll, iType.toInt(), iDirection.toInt(), cLimit.toInt()).toUInt()

fun CLIPOBJ_cEnumStart(pco: CValuesRef<*>?, bAll: Int, iType: UInt, iDirection: UInt, cLimit: UInt): UInt = memScoped { CLIPOBJ_cEnumStart(pco?.getPointer(this), bAll, iType, iDirection, cLimit) }

fun CLIPOBJ_bEnum(pco: CPointer<*>?, cj: UInt, pul: CPointer<*>?): Int = proc(procs, 37, "GDI32.dll", "CLIPOBJ_bEnum").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pco), cj.toInt(), address(pul))

fun CLIPOBJ_bEnum(pco: CValuesRef<*>?, cj: UInt, pul: CValuesRef<*>?): Int = memScoped { CLIPOBJ_bEnum(pco?.getPointer(this), cj, pul?.getPointer(this)) }

fun CLIPOBJ_ppoGetPath(pco: CPointer<*>?): COpaquePointer? = proc(procs, 38, "GDI32.dll", "CLIPOBJ_ppoGetPath").toCPointer<CFunction<(Long) -> Long>>()!!(address(pco)).toCPointer<COpaque>()

fun CLIPOBJ_ppoGetPath(pco: CValuesRef<*>?): COpaquePointer? = memScoped { CLIPOBJ_ppoGetPath(pco?.getPointer(this)) }

fun FONTOBJ_cGetAllGlyphHandles(pfo: CPointer<*>?, phg: CPointer<*>?): UInt = proc(procs, 39, "GDI32.dll", "FONTOBJ_cGetAllGlyphHandles").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pfo), address(phg)).toUInt()

fun FONTOBJ_cGetAllGlyphHandles(pfo: CValuesRef<*>?, phg: CValuesRef<*>?): UInt = memScoped { FONTOBJ_cGetAllGlyphHandles(pfo?.getPointer(this), phg?.getPointer(this)) }

fun FONTOBJ_vGetInfo(pfo: CPointer<*>?, cjSize: UInt, pfi: CPointer<*>?): Unit = proc(procs, 40, "GDI32.dll", "FONTOBJ_vGetInfo").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(address(pfo), cjSize.toInt(), address(pfi))

fun FONTOBJ_vGetInfo(pfo: CValuesRef<*>?, cjSize: UInt, pfi: CValuesRef<*>?): Unit = memScoped { FONTOBJ_vGetInfo(pfo?.getPointer(this), cjSize, pfi?.getPointer(this)) }

fun FONTOBJ_cGetGlyphs(pfo: CPointer<*>?, iMode: UInt, cGlyph: UInt, phg: CPointer<*>?, ppvGlyph: CPointer<*>?): UInt = proc(procs, 41, "GDI32.dll", "FONTOBJ_cGetGlyphs").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pfo), iMode.toInt(), cGlyph.toInt(), address(phg), address(ppvGlyph)).toUInt()

fun FONTOBJ_cGetGlyphs(pfo: CValuesRef<*>?, iMode: UInt, cGlyph: UInt, phg: CValuesRef<*>?, ppvGlyph: CValuesRef<*>?): UInt = memScoped { FONTOBJ_cGetGlyphs(pfo?.getPointer(this), iMode, cGlyph, phg?.getPointer(this), ppvGlyph?.getPointer(this)) }

fun FONTOBJ_pxoGetXform(pfo: CPointer<*>?): COpaquePointer? = proc(procs, 42, "GDI32.dll", "FONTOBJ_pxoGetXform").toCPointer<CFunction<(Long) -> Long>>()!!(address(pfo)).toCPointer<COpaque>()

fun FONTOBJ_pxoGetXform(pfo: CValuesRef<*>?): COpaquePointer? = memScoped { FONTOBJ_pxoGetXform(pfo?.getPointer(this)) }

fun FONTOBJ_pifi(pfo: CPointer<*>?): COpaquePointer? = proc(procs, 43, "GDI32.dll", "FONTOBJ_pifi").toCPointer<CFunction<(Long) -> Long>>()!!(address(pfo)).toCPointer<COpaque>()

fun FONTOBJ_pifi(pfo: CValuesRef<*>?): COpaquePointer? = memScoped { FONTOBJ_pifi(pfo?.getPointer(this)) }

fun FONTOBJ_pfdg(pfo: CPointer<*>?): COpaquePointer? = proc(procs, 44, "GDI32.dll", "FONTOBJ_pfdg").toCPointer<CFunction<(Long) -> Long>>()!!(address(pfo)).toCPointer<COpaque>()

fun FONTOBJ_pfdg(pfo: CValuesRef<*>?): COpaquePointer? = memScoped { FONTOBJ_pfdg(pfo?.getPointer(this)) }

fun FONTOBJ_pvTrueTypeFontFile(pfo: CPointer<*>?, pcjFile: CPointer<*>?): COpaquePointer? = proc(procs, 45, "GDI32.dll", "FONTOBJ_pvTrueTypeFontFile").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(pfo), address(pcjFile)).toCPointer<COpaque>()

fun FONTOBJ_pvTrueTypeFontFile(pfo: CValuesRef<*>?, pcjFile: CValuesRef<*>?): COpaquePointer? = memScoped { FONTOBJ_pvTrueTypeFontFile(pfo?.getPointer(this), pcjFile?.getPointer(this)) }

fun FONTOBJ_pQueryGlyphAttrs(pfo: CPointer<*>?, iMode: UInt): COpaquePointer? = proc(procs, 46, "GDI32.dll", "FONTOBJ_pQueryGlyphAttrs").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pfo), iMode.toInt()).toCPointer<COpaque>()

fun FONTOBJ_pQueryGlyphAttrs(pfo: CValuesRef<*>?, iMode: UInt): COpaquePointer? = memScoped { FONTOBJ_pQueryGlyphAttrs(pfo?.getPointer(this), iMode) }

fun PATHOBJ_vEnumStart(ppo: CPointer<*>?): Unit = proc(procs, 47, "GDI32.dll", "PATHOBJ_vEnumStart").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ppo))

fun PATHOBJ_vEnumStart(ppo: CValuesRef<*>?): Unit = memScoped { PATHOBJ_vEnumStart(ppo?.getPointer(this)) }

fun PATHOBJ_bEnum(ppo: CPointer<*>?, ppd: CPointer<*>?): Int = proc(procs, 48, "GDI32.dll", "PATHOBJ_bEnum").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ppo), address(ppd))

fun PATHOBJ_bEnum(ppo: CValuesRef<*>?, ppd: CValuesRef<*>?): Int = memScoped { PATHOBJ_bEnum(ppo?.getPointer(this), ppd?.getPointer(this)) }

fun PATHOBJ_vEnumStartClipLines(ppo: CPointer<*>?, pco: CPointer<*>?, pso: CPointer<*>?, pla: CPointer<*>?): Unit = proc(procs, 49, "GDI32.dll", "PATHOBJ_vEnumStartClipLines").toCPointer<CFunction<(Long, Long, Long, Long) -> Unit>>()!!(address(ppo), address(pco), address(pso), address(pla))

fun PATHOBJ_vEnumStartClipLines(ppo: CValuesRef<*>?, pco: CValuesRef<*>?, pso: CValuesRef<*>?, pla: CValuesRef<*>?): Unit = memScoped { PATHOBJ_vEnumStartClipLines(ppo?.getPointer(this), pco?.getPointer(this), pso?.getPointer(this), pla?.getPointer(this)) }

fun PATHOBJ_bEnumClipLines(ppo: CPointer<*>?, cb: UInt, pcl: CPointer<*>?): Int = proc(procs, 50, "GDI32.dll", "PATHOBJ_bEnumClipLines").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ppo), cb.toInt(), address(pcl))

fun PATHOBJ_bEnumClipLines(ppo: CValuesRef<*>?, cb: UInt, pcl: CValuesRef<*>?): Int = memScoped { PATHOBJ_bEnumClipLines(ppo?.getPointer(this), cb, pcl?.getPointer(this)) }

fun PATHOBJ_vGetBounds(ppo: CPointer<*>?, prectfx: CPointer<*>?): Unit = proc(procs, 51, "GDI32.dll", "PATHOBJ_vGetBounds").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(ppo), address(prectfx))

fun PATHOBJ_vGetBounds(ppo: CValuesRef<*>?, prectfx: CValuesRef<*>?): Unit = memScoped { PATHOBJ_vGetBounds(ppo?.getPointer(this), prectfx?.getPointer(this)) }

fun STROBJ_vEnumStart(pstro: CPointer<*>?): Unit = proc(procs, 52, "GDI32.dll", "STROBJ_vEnumStart").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pstro))

fun STROBJ_vEnumStart(pstro: CValuesRef<*>?): Unit = memScoped { STROBJ_vEnumStart(pstro?.getPointer(this)) }

fun STROBJ_bEnum(pstro: CPointer<*>?, pc: CPointer<*>?, ppgpos: CPointer<*>?): Int = proc(procs, 53, "GDI32.dll", "STROBJ_bEnum").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pstro), address(pc), address(ppgpos))

fun STROBJ_bEnum(pstro: CValuesRef<*>?, pc: CValuesRef<*>?, ppgpos: CValuesRef<*>?): Int = memScoped { STROBJ_bEnum(pstro?.getPointer(this), pc?.getPointer(this), ppgpos?.getPointer(this)) }

fun STROBJ_bEnumPositionsOnly(pstro: CPointer<*>?, pc: CPointer<*>?, ppgpos: CPointer<*>?): Int = proc(procs, 54, "GDI32.dll", "STROBJ_bEnumPositionsOnly").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pstro), address(pc), address(ppgpos))

fun STROBJ_bEnumPositionsOnly(pstro: CValuesRef<*>?, pc: CValuesRef<*>?, ppgpos: CValuesRef<*>?): Int = memScoped { STROBJ_bEnumPositionsOnly(pstro?.getPointer(this), pc?.getPointer(this), ppgpos?.getPointer(this)) }

fun STROBJ_dwGetCodePage(pstro: CPointer<*>?): UInt = proc(procs, 55, "GDI32.dll", "STROBJ_dwGetCodePage").toCPointer<CFunction<(Long) -> Int>>()!!(address(pstro)).toUInt()

fun STROBJ_dwGetCodePage(pstro: CValuesRef<*>?): UInt = memScoped { STROBJ_dwGetCodePage(pstro?.getPointer(this)) }

fun STROBJ_bGetAdvanceWidths(pso: CPointer<*>?, iFirst: UInt, c: UInt, pptqD: CPointer<*>?): Int = proc(procs, 56, "GDI32.dll", "STROBJ_bGetAdvanceWidths").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pso), iFirst.toInt(), c.toInt(), address(pptqD))

fun STROBJ_bGetAdvanceWidths(pso: CValuesRef<*>?, iFirst: UInt, c: UInt, pptqD: CValuesRef<*>?): Int = memScoped { STROBJ_bGetAdvanceWidths(pso?.getPointer(this), iFirst, c, pptqD?.getPointer(this)) }

fun XFORMOBJ_iGetXform(pxo: CPointer<*>?, pxform: CPointer<*>?): UInt = proc(procs, 57, "GDI32.dll", "XFORMOBJ_iGetXform").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pxo), address(pxform)).toUInt()

fun XFORMOBJ_iGetXform(pxo: CValuesRef<*>?, pxform: CValuesRef<*>?): UInt = memScoped { XFORMOBJ_iGetXform(pxo?.getPointer(this), pxform?.getPointer(this)) }

fun XFORMOBJ_bApplyXform(pxo: CPointer<*>?, iMode: UInt, cPoints: UInt, pvIn: CPointer<*>?, pvOut: CPointer<*>?): Int = proc(procs, 58, "GDI32.dll", "XFORMOBJ_bApplyXform").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(pxo), iMode.toInt(), cPoints.toInt(), address(pvIn), address(pvOut))

fun XFORMOBJ_bApplyXform(pxo: CValuesRef<*>?, iMode: UInt, cPoints: UInt, pvIn: CValuesRef<*>?, pvOut: CValuesRef<*>?): Int = memScoped { XFORMOBJ_bApplyXform(pxo?.getPointer(this), iMode, cPoints, pvIn?.getPointer(this), pvOut?.getPointer(this)) }

fun XLATEOBJ_iXlate(pxlo: CPointer<*>?, iColor: UInt): UInt = proc(procs, 59, "GDI32.dll", "XLATEOBJ_iXlate").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(pxlo), iColor.toInt()).toUInt()

fun XLATEOBJ_iXlate(pxlo: CValuesRef<*>?, iColor: UInt): UInt = memScoped { XLATEOBJ_iXlate(pxlo?.getPointer(this), iColor) }

fun XLATEOBJ_piVector(pxlo: CPointer<*>?): COpaquePointer? = proc(procs, 60, "GDI32.dll", "XLATEOBJ_piVector").toCPointer<CFunction<(Long) -> Long>>()!!(address(pxlo)).toCPointer<COpaque>()

fun XLATEOBJ_piVector(pxlo: CValuesRef<*>?): COpaquePointer? = memScoped { XLATEOBJ_piVector(pxlo?.getPointer(this)) }

fun XLATEOBJ_cGetPalette(pxlo: CPointer<*>?, iPal: UInt, cPal: UInt, pPal: CPointer<*>?): UInt = proc(procs, 61, "GDI32.dll", "XLATEOBJ_cGetPalette").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(pxlo), iPal.toInt(), cPal.toInt(), address(pPal)).toUInt()

fun XLATEOBJ_cGetPalette(pxlo: CValuesRef<*>?, iPal: UInt, cPal: UInt, pPal: CValuesRef<*>?): UInt = memScoped { XLATEOBJ_cGetPalette(pxlo?.getPointer(this), iPal, cPal, pPal?.getPointer(this)) }

fun XLATEOBJ_hGetColorTransform(pxlo: CPointer<*>?): COpaquePointer? = proc(procs, 62, "GDI32.dll", "XLATEOBJ_hGetColorTransform").toCPointer<CFunction<(Long) -> Long>>()!!(address(pxlo)).toCPointer<COpaque>()

fun XLATEOBJ_hGetColorTransform(pxlo: CValuesRef<*>?): COpaquePointer? = memScoped { XLATEOBJ_hGetColorTransform(pxlo?.getPointer(this)) }

fun EngCreateBitmap(sizl: CValue<platform.windows.SIZE>, lWidth: Int, iFormat: UInt, fl: UInt, pvBits: CPointer<*>?): COpaquePointer? = memScoped { proc(procs, 63, "GDI32.dll", "EngCreateBitmap").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Long>>()!!(byValue(sizl.getPointer(this), sizeOf<platform.windows.SIZE>()), lWidth, iFormat.toInt(), fl.toInt(), address(pvBits)).toCPointer<COpaque>() }

fun EngCreateBitmap(sizl: CValue<platform.windows.SIZE>, lWidth: Int, iFormat: UInt, fl: UInt, pvBits: CValuesRef<*>?): COpaquePointer? = memScoped { EngCreateBitmap(sizl, lWidth, iFormat, fl, pvBits?.getPointer(this)) }

fun EngCreateDeviceSurface(dhsurf: CPointer<*>?, sizl: CValue<platform.windows.SIZE>, iFormatCompat: UInt): COpaquePointer? = memScoped { proc(procs, 64, "GDI32.dll", "EngCreateDeviceSurface").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(dhsurf), byValue(sizl.getPointer(this), sizeOf<platform.windows.SIZE>()), iFormatCompat.toInt()).toCPointer<COpaque>() }

fun EngCreateDeviceSurface(dhsurf: CValuesRef<*>?, sizl: CValue<platform.windows.SIZE>, iFormatCompat: UInt): COpaquePointer? = memScoped { EngCreateDeviceSurface(dhsurf?.getPointer(this), sizl, iFormatCompat) }

fun EngCreateDeviceBitmap(dhsurf: CPointer<*>?, sizl: CValue<platform.windows.SIZE>, iFormatCompat: UInt): COpaquePointer? = memScoped { proc(procs, 65, "GDI32.dll", "EngCreateDeviceBitmap").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(dhsurf), byValue(sizl.getPointer(this), sizeOf<platform.windows.SIZE>()), iFormatCompat.toInt()).toCPointer<COpaque>() }

fun EngCreateDeviceBitmap(dhsurf: CValuesRef<*>?, sizl: CValue<platform.windows.SIZE>, iFormatCompat: UInt): COpaquePointer? = memScoped { EngCreateDeviceBitmap(dhsurf?.getPointer(this), sizl, iFormatCompat) }

fun EngDeleteSurface(hsurf: CPointer<*>?): Int = proc(procs, 66, "GDI32.dll", "EngDeleteSurface").toCPointer<CFunction<(Long) -> Int>>()!!(address(hsurf))

fun EngDeleteSurface(hsurf: CValuesRef<*>?): Int = memScoped { EngDeleteSurface(hsurf?.getPointer(this)) }

fun EngLockSurface(hsurf: CPointer<*>?): COpaquePointer? = proc(procs, 67, "GDI32.dll", "EngLockSurface").toCPointer<CFunction<(Long) -> Long>>()!!(address(hsurf)).toCPointer<COpaque>()

fun EngLockSurface(hsurf: CValuesRef<*>?): COpaquePointer? = memScoped { EngLockSurface(hsurf?.getPointer(this)) }

fun EngUnlockSurface(pso: CPointer<*>?): Unit = proc(procs, 68, "GDI32.dll", "EngUnlockSurface").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pso))

fun EngUnlockSurface(pso: CValuesRef<*>?): Unit = memScoped { EngUnlockSurface(pso?.getPointer(this)) }

fun EngEraseSurface(pso: CPointer<*>?, prcl: CPointer<*>?, iColor: UInt): Int = proc(procs, 69, "GDI32.dll", "EngEraseSurface").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pso), address(prcl), iColor.toInt())

fun EngEraseSurface(pso: CValuesRef<*>?, prcl: CValuesRef<*>?, iColor: UInt): Int = memScoped { EngEraseSurface(pso?.getPointer(this), prcl?.getPointer(this), iColor) }

fun EngAssociateSurface(hsurf: CPointer<*>?, hdev: CPointer<*>?, flHooks: UInt): Int = proc(procs, 70, "GDI32.dll", "EngAssociateSurface").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hsurf), address(hdev), flHooks.toInt())

fun EngAssociateSurface(hsurf: CValuesRef<*>?, hdev: CValuesRef<*>?, flHooks: UInt): Int = memScoped { EngAssociateSurface(hsurf?.getPointer(this), hdev?.getPointer(this), flHooks) }

fun EngMarkBandingSurface(hsurf: CPointer<*>?): Int = proc(procs, 71, "GDI32.dll", "EngMarkBandingSurface").toCPointer<CFunction<(Long) -> Int>>()!!(address(hsurf))

fun EngMarkBandingSurface(hsurf: CValuesRef<*>?): Int = memScoped { EngMarkBandingSurface(hsurf?.getPointer(this)) }

fun EngCheckAbort(pso: CPointer<*>?): Int = proc(procs, 72, "GDI32.dll", "EngCheckAbort").toCPointer<CFunction<(Long) -> Int>>()!!(address(pso))

fun EngCheckAbort(pso: CValuesRef<*>?): Int = memScoped { EngCheckAbort(pso?.getPointer(this)) }

fun EngDeletePath(ppo: CPointer<*>?): Unit = proc(procs, 73, "GDI32.dll", "EngDeletePath").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ppo))

fun EngDeletePath(ppo: CValuesRef<*>?): Unit = memScoped { EngDeletePath(ppo?.getPointer(this)) }

fun EngCreatePalette(iMode: UInt, cColors: UInt, pulColors: CPointer<*>?, flRed: UInt, flGreen: UInt, flBlue: UInt): COpaquePointer? = proc(procs, 74, "GDI32.dll", "EngCreatePalette").toCPointer<CFunction<(Int, Int, Long, Int, Int, Int) -> Long>>()!!(iMode.toInt(), cColors.toInt(), address(pulColors), flRed.toInt(), flGreen.toInt(), flBlue.toInt()).toCPointer<COpaque>()

fun EngCreatePalette(iMode: UInt, cColors: UInt, pulColors: CValuesRef<*>?, flRed: UInt, flGreen: UInt, flBlue: UInt): COpaquePointer? = memScoped { EngCreatePalette(iMode, cColors, pulColors?.getPointer(this), flRed, flGreen, flBlue) }

fun EngDeletePalette(hpal: CPointer<*>?): Int = proc(procs, 75, "GDI32.dll", "EngDeletePalette").toCPointer<CFunction<(Long) -> Int>>()!!(address(hpal))

fun EngDeletePalette(hpal: CValuesRef<*>?): Int = memScoped { EngDeletePalette(hpal?.getPointer(this)) }

fun EngCreateClip(): COpaquePointer? = proc(procs, 76, "GDI32.dll", "EngCreateClip").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun EngDeleteClip(pco: CPointer<*>?): Unit = proc(procs, 77, "GDI32.dll", "EngDeleteClip").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pco))

fun EngDeleteClip(pco: CValuesRef<*>?): Unit = memScoped { EngDeleteClip(pco?.getPointer(this)) }

fun EngBitBlt(psoTrg: CPointer<*>?, psoSrc: CPointer<*>?, psoMask: CPointer<*>?, pco: CPointer<*>?, pxlo: CPointer<*>?, prclTrg: CPointer<*>?, pptlSrc: CPointer<*>?, pptlMask: CPointer<*>?, pbo: CPointer<*>?, pptlBrush: CPointer<*>?, rop4: UInt): Int = proc(procs, 78, "GDI32.dll", "EngBitBlt").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(psoTrg), address(psoSrc), address(psoMask), address(pco), address(pxlo), address(prclTrg), address(pptlSrc), address(pptlMask), address(pbo), address(pptlBrush), rop4.toInt())

fun EngBitBlt(psoTrg: CValuesRef<*>?, psoSrc: CValuesRef<*>?, psoMask: CValuesRef<*>?, pco: CValuesRef<*>?, pxlo: CValuesRef<*>?, prclTrg: CValuesRef<*>?, pptlSrc: CValuesRef<*>?, pptlMask: CValuesRef<*>?, pbo: CValuesRef<*>?, pptlBrush: CValuesRef<*>?, rop4: UInt): Int = memScoped { EngBitBlt(psoTrg?.getPointer(this), psoSrc?.getPointer(this), psoMask?.getPointer(this), pco?.getPointer(this), pxlo?.getPointer(this), prclTrg?.getPointer(this), pptlSrc?.getPointer(this), pptlMask?.getPointer(this), pbo?.getPointer(this), pptlBrush?.getPointer(this), rop4) }

fun EngLineTo(pso: CPointer<*>?, pco: CPointer<*>?, pbo: CPointer<*>?, x1: Int, y1: Int, x2: Int, y2: Int, prclBounds: CPointer<*>?, mix: UInt): Int = proc(procs, 79, "GDI32.dll", "EngLineTo").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Int, Long, Int) -> Int>>()!!(address(pso), address(pco), address(pbo), x1, y1, x2, y2, address(prclBounds), mix.toInt())

fun EngLineTo(pso: CValuesRef<*>?, pco: CValuesRef<*>?, pbo: CValuesRef<*>?, x1: Int, y1: Int, x2: Int, y2: Int, prclBounds: CValuesRef<*>?, mix: UInt): Int = memScoped { EngLineTo(pso?.getPointer(this), pco?.getPointer(this), pbo?.getPointer(this), x1, y1, x2, y2, prclBounds?.getPointer(this), mix) }

fun EngStretchBlt(psoDest: CPointer<*>?, psoSrc: CPointer<*>?, psoMask: CPointer<*>?, pco: CPointer<*>?, pxlo: CPointer<*>?, pca: CPointer<*>?, pptlHTOrg: CPointer<*>?, prclDest: CPointer<*>?, prclSrc: CPointer<*>?, pptlMask: CPointer<*>?, iMode: UInt): Int = proc(procs, 80, "GDI32.dll", "EngStretchBlt").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(psoDest), address(psoSrc), address(psoMask), address(pco), address(pxlo), address(pca), address(pptlHTOrg), address(prclDest), address(prclSrc), address(pptlMask), iMode.toInt())

fun EngStretchBlt(psoDest: CValuesRef<*>?, psoSrc: CValuesRef<*>?, psoMask: CValuesRef<*>?, pco: CValuesRef<*>?, pxlo: CValuesRef<*>?, pca: CValuesRef<*>?, pptlHTOrg: CValuesRef<*>?, prclDest: CValuesRef<*>?, prclSrc: CValuesRef<*>?, pptlMask: CValuesRef<*>?, iMode: UInt): Int = memScoped { EngStretchBlt(psoDest?.getPointer(this), psoSrc?.getPointer(this), psoMask?.getPointer(this), pco?.getPointer(this), pxlo?.getPointer(this), pca?.getPointer(this), pptlHTOrg?.getPointer(this), prclDest?.getPointer(this), prclSrc?.getPointer(this), pptlMask?.getPointer(this), iMode) }

fun EngStretchBltROP(psoDest: CPointer<*>?, psoSrc: CPointer<*>?, psoMask: CPointer<*>?, pco: CPointer<*>?, pxlo: CPointer<*>?, pca: CPointer<*>?, pptlHTOrg: CPointer<*>?, prclDest: CPointer<*>?, prclSrc: CPointer<*>?, pptlMask: CPointer<*>?, iMode: UInt, pbo: CPointer<*>?, rop4: UInt): Int = proc(procs, 81, "GDI32.dll", "EngStretchBltROP").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(psoDest), address(psoSrc), address(psoMask), address(pco), address(pxlo), address(pca), address(pptlHTOrg), address(prclDest), address(prclSrc), address(pptlMask), iMode.toInt(), address(pbo), rop4.toInt())

fun EngStretchBltROP(psoDest: CValuesRef<*>?, psoSrc: CValuesRef<*>?, psoMask: CValuesRef<*>?, pco: CValuesRef<*>?, pxlo: CValuesRef<*>?, pca: CValuesRef<*>?, pptlHTOrg: CValuesRef<*>?, prclDest: CValuesRef<*>?, prclSrc: CValuesRef<*>?, pptlMask: CValuesRef<*>?, iMode: UInt, pbo: CValuesRef<*>?, rop4: UInt): Int = memScoped { EngStretchBltROP(psoDest?.getPointer(this), psoSrc?.getPointer(this), psoMask?.getPointer(this), pco?.getPointer(this), pxlo?.getPointer(this), pca?.getPointer(this), pptlHTOrg?.getPointer(this), prclDest?.getPointer(this), prclSrc?.getPointer(this), pptlMask?.getPointer(this), iMode, pbo?.getPointer(this), rop4) }

fun EngAlphaBlend(psoDest: CPointer<*>?, psoSrc: CPointer<*>?, pco: CPointer<*>?, pxlo: CPointer<*>?, prclDest: CPointer<*>?, prclSrc: CPointer<*>?, pBlendObj: CPointer<*>?): Int = proc(procs, 82, "GDI32.dll", "EngAlphaBlend").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(psoDest), address(psoSrc), address(pco), address(pxlo), address(prclDest), address(prclSrc), address(pBlendObj))

fun EngAlphaBlend(psoDest: CValuesRef<*>?, psoSrc: CValuesRef<*>?, pco: CValuesRef<*>?, pxlo: CValuesRef<*>?, prclDest: CValuesRef<*>?, prclSrc: CValuesRef<*>?, pBlendObj: CValuesRef<*>?): Int = memScoped { EngAlphaBlend(psoDest?.getPointer(this), psoSrc?.getPointer(this), pco?.getPointer(this), pxlo?.getPointer(this), prclDest?.getPointer(this), prclSrc?.getPointer(this), pBlendObj?.getPointer(this)) }

fun EngGradientFill(psoDest: CPointer<*>?, pco: CPointer<*>?, pxlo: CPointer<*>?, pVertex: CPointer<*>?, nVertex: UInt, pMesh: CPointer<*>?, nMesh: UInt, prclExtents: CPointer<*>?, pptlDitherOrg: CPointer<*>?, ulMode: UInt): Int = proc(procs, 83, "GDI32.dll", "EngGradientFill").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long, Long, Int) -> Int>>()!!(address(psoDest), address(pco), address(pxlo), address(pVertex), nVertex.toInt(), address(pMesh), nMesh.toInt(), address(prclExtents), address(pptlDitherOrg), ulMode.toInt())

fun EngGradientFill(psoDest: CValuesRef<*>?, pco: CValuesRef<*>?, pxlo: CValuesRef<*>?, pVertex: CValuesRef<*>?, nVertex: UInt, pMesh: CValuesRef<*>?, nMesh: UInt, prclExtents: CValuesRef<*>?, pptlDitherOrg: CValuesRef<*>?, ulMode: UInt): Int = memScoped { EngGradientFill(psoDest?.getPointer(this), pco?.getPointer(this), pxlo?.getPointer(this), pVertex?.getPointer(this), nVertex, pMesh?.getPointer(this), nMesh, prclExtents?.getPointer(this), pptlDitherOrg?.getPointer(this), ulMode) }

fun EngTransparentBlt(psoDst: CPointer<*>?, psoSrc: CPointer<*>?, pco: CPointer<*>?, pxlo: CPointer<*>?, prclDst: CPointer<*>?, prclSrc: CPointer<*>?, TransColor: UInt, bCalledFromBitBlt: UInt): Int = proc(procs, 84, "GDI32.dll", "EngTransparentBlt").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(psoDst), address(psoSrc), address(pco), address(pxlo), address(prclDst), address(prclSrc), TransColor.toInt(), bCalledFromBitBlt.toInt())

fun EngTransparentBlt(psoDst: CValuesRef<*>?, psoSrc: CValuesRef<*>?, pco: CValuesRef<*>?, pxlo: CValuesRef<*>?, prclDst: CValuesRef<*>?, prclSrc: CValuesRef<*>?, TransColor: UInt, bCalledFromBitBlt: UInt): Int = memScoped { EngTransparentBlt(psoDst?.getPointer(this), psoSrc?.getPointer(this), pco?.getPointer(this), pxlo?.getPointer(this), prclDst?.getPointer(this), prclSrc?.getPointer(this), TransColor, bCalledFromBitBlt) }

fun EngTextOut(pso: CPointer<*>?, pstro: CPointer<*>?, pfo: CPointer<*>?, pco: CPointer<*>?, prclExtra: CPointer<*>?, prclOpaque: CPointer<*>?, pboFore: CPointer<*>?, pboOpaque: CPointer<*>?, pptlOrg: CPointer<*>?, mix: UInt): Int = proc(procs, 85, "GDI32.dll", "EngTextOut").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(pso), address(pstro), address(pfo), address(pco), address(prclExtra), address(prclOpaque), address(pboFore), address(pboOpaque), address(pptlOrg), mix.toInt())

fun EngTextOut(pso: CValuesRef<*>?, pstro: CValuesRef<*>?, pfo: CValuesRef<*>?, pco: CValuesRef<*>?, prclExtra: CValuesRef<*>?, prclOpaque: CValuesRef<*>?, pboFore: CValuesRef<*>?, pboOpaque: CValuesRef<*>?, pptlOrg: CValuesRef<*>?, mix: UInt): Int = memScoped { EngTextOut(pso?.getPointer(this), pstro?.getPointer(this), pfo?.getPointer(this), pco?.getPointer(this), prclExtra?.getPointer(this), prclOpaque?.getPointer(this), pboFore?.getPointer(this), pboOpaque?.getPointer(this), pptlOrg?.getPointer(this), mix) }

fun EngStrokePath(pso: CPointer<*>?, ppo: CPointer<*>?, pco: CPointer<*>?, pxo: CPointer<*>?, pbo: CPointer<*>?, pptlBrushOrg: CPointer<*>?, plineattrs: CPointer<*>?, mix: UInt): Int = proc(procs, 86, "GDI32.dll", "EngStrokePath").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(pso), address(ppo), address(pco), address(pxo), address(pbo), address(pptlBrushOrg), address(plineattrs), mix.toInt())

fun EngStrokePath(pso: CValuesRef<*>?, ppo: CValuesRef<*>?, pco: CValuesRef<*>?, pxo: CValuesRef<*>?, pbo: CValuesRef<*>?, pptlBrushOrg: CValuesRef<*>?, plineattrs: CValuesRef<*>?, mix: UInt): Int = memScoped { EngStrokePath(pso?.getPointer(this), ppo?.getPointer(this), pco?.getPointer(this), pxo?.getPointer(this), pbo?.getPointer(this), pptlBrushOrg?.getPointer(this), plineattrs?.getPointer(this), mix) }

fun EngFillPath(pso: CPointer<*>?, ppo: CPointer<*>?, pco: CPointer<*>?, pbo: CPointer<*>?, pptlBrushOrg: CPointer<*>?, mix: UInt, flOptions: UInt): Int = proc(procs, 87, "GDI32.dll", "EngFillPath").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(pso), address(ppo), address(pco), address(pbo), address(pptlBrushOrg), mix.toInt(), flOptions.toInt())

fun EngFillPath(pso: CValuesRef<*>?, ppo: CValuesRef<*>?, pco: CValuesRef<*>?, pbo: CValuesRef<*>?, pptlBrushOrg: CValuesRef<*>?, mix: UInt, flOptions: UInt): Int = memScoped { EngFillPath(pso?.getPointer(this), ppo?.getPointer(this), pco?.getPointer(this), pbo?.getPointer(this), pptlBrushOrg?.getPointer(this), mix, flOptions) }

fun EngStrokeAndFillPath(pso: CPointer<*>?, ppo: CPointer<*>?, pco: CPointer<*>?, pxo: CPointer<*>?, pboStroke: CPointer<*>?, plineattrs: CPointer<*>?, pboFill: CPointer<*>?, pptlBrushOrg: CPointer<*>?, mixFill: UInt, flOptions: UInt): Int = proc(procs, 88, "GDI32.dll", "EngStrokeAndFillPath").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(pso), address(ppo), address(pco), address(pxo), address(pboStroke), address(plineattrs), address(pboFill), address(pptlBrushOrg), mixFill.toInt(), flOptions.toInt())

fun EngStrokeAndFillPath(pso: CValuesRef<*>?, ppo: CValuesRef<*>?, pco: CValuesRef<*>?, pxo: CValuesRef<*>?, pboStroke: CValuesRef<*>?, plineattrs: CValuesRef<*>?, pboFill: CValuesRef<*>?, pptlBrushOrg: CValuesRef<*>?, mixFill: UInt, flOptions: UInt): Int = memScoped { EngStrokeAndFillPath(pso?.getPointer(this), ppo?.getPointer(this), pco?.getPointer(this), pxo?.getPointer(this), pboStroke?.getPointer(this), plineattrs?.getPointer(this), pboFill?.getPointer(this), pptlBrushOrg?.getPointer(this), mixFill, flOptions) }

fun EngPaint(pso: CPointer<*>?, pco: CPointer<*>?, pbo: CPointer<*>?, pptlBrushOrg: CPointer<*>?, mix: UInt): Int = proc(procs, 89, "GDI32.dll", "EngPaint").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(pso), address(pco), address(pbo), address(pptlBrushOrg), mix.toInt())

fun EngPaint(pso: CValuesRef<*>?, pco: CValuesRef<*>?, pbo: CValuesRef<*>?, pptlBrushOrg: CValuesRef<*>?, mix: UInt): Int = memScoped { EngPaint(pso?.getPointer(this), pco?.getPointer(this), pbo?.getPointer(this), pptlBrushOrg?.getPointer(this), mix) }

fun EngCopyBits(psoDest: CPointer<*>?, psoSrc: CPointer<*>?, pco: CPointer<*>?, pxlo: CPointer<*>?, prclDest: CPointer<*>?, pptlSrc: CPointer<*>?): Int = proc(procs, 90, "GDI32.dll", "EngCopyBits").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(psoDest), address(psoSrc), address(pco), address(pxlo), address(prclDest), address(pptlSrc))

fun EngCopyBits(psoDest: CValuesRef<*>?, psoSrc: CValuesRef<*>?, pco: CValuesRef<*>?, pxlo: CValuesRef<*>?, prclDest: CValuesRef<*>?, pptlSrc: CValuesRef<*>?): Int = memScoped { EngCopyBits(psoDest?.getPointer(this), psoSrc?.getPointer(this), pco?.getPointer(this), pxlo?.getPointer(this), prclDest?.getPointer(this), pptlSrc?.getPointer(this)) }

fun EngPlgBlt(psoTrg: CPointer<*>?, psoSrc: CPointer<*>?, psoMsk: CPointer<*>?, pco: CPointer<*>?, pxlo: CPointer<*>?, pca: CPointer<*>?, pptlBrushOrg: CPointer<*>?, pptfx: CPointer<*>?, prcl: CPointer<*>?, pptl: CPointer<*>?, iMode: UInt): Int = proc(procs, 91, "GDI32.dll", "EngPlgBlt").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(psoTrg), address(psoSrc), address(psoMsk), address(pco), address(pxlo), address(pca), address(pptlBrushOrg), address(pptfx), address(prcl), address(pptl), iMode.toInt())

fun EngPlgBlt(psoTrg: CValuesRef<*>?, psoSrc: CValuesRef<*>?, psoMsk: CValuesRef<*>?, pco: CValuesRef<*>?, pxlo: CValuesRef<*>?, pca: CValuesRef<*>?, pptlBrushOrg: CValuesRef<*>?, pptfx: CValuesRef<*>?, prcl: CValuesRef<*>?, pptl: CValuesRef<*>?, iMode: UInt): Int = memScoped { EngPlgBlt(psoTrg?.getPointer(this), psoSrc?.getPointer(this), psoMsk?.getPointer(this), pco?.getPointer(this), pxlo?.getPointer(this), pca?.getPointer(this), pptlBrushOrg?.getPointer(this), pptfx?.getPointer(this), prcl?.getPointer(this), pptl?.getPointer(this), iMode) }

fun HT_Get8BPPFormatPalette(pPaletteEntry: CPointer<*>?, RedGamma: UShort, GreenGamma: UShort, BlueGamma: UShort): Int = proc(procs, 92, "GDI32.dll", "HT_Get8BPPFormatPalette").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(pPaletteEntry), RedGamma.toInt(), GreenGamma.toInt(), BlueGamma.toInt())

fun HT_Get8BPPFormatPalette(pPaletteEntry: CValuesRef<*>?, RedGamma: UShort, GreenGamma: UShort, BlueGamma: UShort): Int = memScoped { HT_Get8BPPFormatPalette(pPaletteEntry?.getPointer(this), RedGamma, GreenGamma, BlueGamma) }

fun HT_Get8BPPMaskPalette(pPaletteEntry: CPointer<*>?, Use8BPPMaskPal: Int, CMYMask: UByte, RedGamma: UShort, GreenGamma: UShort, BlueGamma: UShort): Int = proc(procs, 93, "GDI32.dll", "HT_Get8BPPMaskPalette").toCPointer<CFunction<(Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(pPaletteEntry), Use8BPPMaskPal, CMYMask.toInt(), RedGamma.toInt(), GreenGamma.toInt(), BlueGamma.toInt())

fun HT_Get8BPPMaskPalette(pPaletteEntry: CValuesRef<*>?, Use8BPPMaskPal: Int, CMYMask: UByte, RedGamma: UShort, GreenGamma: UShort, BlueGamma: UShort): Int = memScoped { HT_Get8BPPMaskPalette(pPaletteEntry?.getPointer(this), Use8BPPMaskPal, CMYMask, RedGamma, GreenGamma, BlueGamma) }

fun EngGetPrinterDataFileName(hdev: CPointer<*>?): COpaquePointer? = proc(procs, 94, "GDI32.dll", "EngGetPrinterDataFileName").toCPointer<CFunction<(Long) -> Long>>()!!(address(hdev)).toCPointer<COpaque>()

fun EngGetPrinterDataFileName(hdev: CValuesRef<*>?): COpaquePointer? = memScoped { EngGetPrinterDataFileName(hdev?.getPointer(this)) }

fun EngGetDriverName(hdev: CPointer<*>?): COpaquePointer? = proc(procs, 95, "GDI32.dll", "EngGetDriverName").toCPointer<CFunction<(Long) -> Long>>()!!(address(hdev)).toCPointer<COpaque>()

fun EngGetDriverName(hdev: CValuesRef<*>?): COpaquePointer? = memScoped { EngGetDriverName(hdev?.getPointer(this)) }

fun EngLoadModule(pwsz: CPointer<*>?): COpaquePointer? = proc(procs, 96, "GDI32.dll", "EngLoadModule").toCPointer<CFunction<(Long) -> Long>>()!!(address(pwsz)).toCPointer<COpaque>()

fun EngLoadModule(pwsz: CValuesRef<*>?): COpaquePointer? = memScoped { EngLoadModule(pwsz?.getPointer(this)) }

fun EngFindResource(h: CPointer<*>?, iName: Int, iType: Int, pulSize: CPointer<*>?): COpaquePointer? = proc(procs, 97, "GDI32.dll", "EngFindResource").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(h), iName, iType, address(pulSize)).toCPointer<COpaque>()

fun EngFindResource(h: CValuesRef<*>?, iName: Int, iType: Int, pulSize: CValuesRef<*>?): COpaquePointer? = memScoped { EngFindResource(h?.getPointer(this), iName, iType, pulSize?.getPointer(this)) }

fun EngFreeModule(h: CPointer<*>?): Unit = proc(procs, 98, "GDI32.dll", "EngFreeModule").toCPointer<CFunction<(Long) -> Unit>>()!!(address(h))

fun EngFreeModule(h: CValuesRef<*>?): Unit = memScoped { EngFreeModule(h?.getPointer(this)) }

fun EngCreateSemaphore(): COpaquePointer? = proc(procs, 99, "GDI32.dll", "EngCreateSemaphore").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun EngAcquireSemaphore(hsem: CPointer<*>?): Unit = proc(procs, 100, "GDI32.dll", "EngAcquireSemaphore").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hsem))

fun EngAcquireSemaphore(hsem: CValuesRef<*>?): Unit = memScoped { EngAcquireSemaphore(hsem?.getPointer(this)) }

fun EngReleaseSemaphore(hsem: CPointer<*>?): Unit = proc(procs, 101, "GDI32.dll", "EngReleaseSemaphore").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hsem))

fun EngReleaseSemaphore(hsem: CValuesRef<*>?): Unit = memScoped { EngReleaseSemaphore(hsem?.getPointer(this)) }

fun EngDeleteSemaphore(hsem: CPointer<*>?): Unit = proc(procs, 102, "GDI32.dll", "EngDeleteSemaphore").toCPointer<CFunction<(Long) -> Unit>>()!!(address(hsem))

fun EngDeleteSemaphore(hsem: CValuesRef<*>?): Unit = memScoped { EngDeleteSemaphore(hsem?.getPointer(this)) }

fun EngMultiByteToUnicodeN(UnicodeString: CPointer<*>?, MaxBytesInUnicodeString: UInt, BytesInUnicodeString: CPointer<*>?, MultiByteString: CPointer<*>?, BytesInMultiByteString: UInt): Unit = proc(procs, 103, "GDI32.dll", "EngMultiByteToUnicodeN").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Unit>>()!!(address(UnicodeString), MaxBytesInUnicodeString.toInt(), address(BytesInUnicodeString), address(MultiByteString), BytesInMultiByteString.toInt())

fun EngMultiByteToUnicodeN(UnicodeString: CValuesRef<*>?, MaxBytesInUnicodeString: UInt, BytesInUnicodeString: CValuesRef<*>?, MultiByteString: CValuesRef<*>?, BytesInMultiByteString: UInt): Unit = memScoped { EngMultiByteToUnicodeN(UnicodeString?.getPointer(this), MaxBytesInUnicodeString, BytesInUnicodeString?.getPointer(this), MultiByteString?.getPointer(this), BytesInMultiByteString) }

fun EngUnicodeToMultiByteN(MultiByteString: CPointer<*>?, MaxBytesInMultiByteString: UInt, BytesInMultiByteString: CPointer<*>?, UnicodeString: CPointer<*>?, BytesInUnicodeString: UInt): Unit = proc(procs, 104, "GDI32.dll", "EngUnicodeToMultiByteN").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Unit>>()!!(address(MultiByteString), MaxBytesInMultiByteString.toInt(), address(BytesInMultiByteString), address(UnicodeString), BytesInUnicodeString.toInt())

fun EngUnicodeToMultiByteN(MultiByteString: CValuesRef<*>?, MaxBytesInMultiByteString: UInt, BytesInMultiByteString: CValuesRef<*>?, UnicodeString: CValuesRef<*>?, BytesInUnicodeString: UInt): Unit = memScoped { EngUnicodeToMultiByteN(MultiByteString?.getPointer(this), MaxBytesInMultiByteString, BytesInMultiByteString?.getPointer(this), UnicodeString?.getPointer(this), BytesInUnicodeString) }

fun EngQueryLocalTime(param0: CPointer<*>?): Unit = proc(procs, 105, "GDI32.dll", "EngQueryLocalTime").toCPointer<CFunction<(Long) -> Unit>>()!!(address(param0))

fun EngQueryLocalTime(param0: CValuesRef<*>?): Unit = memScoped { EngQueryLocalTime(param0?.getPointer(this)) }

fun EngComputeGlyphSet(nCodePage: Int, nFirstChar: Int, cChars: Int): COpaquePointer? = proc(procs, 106, "GDI32.dll", "EngComputeGlyphSet").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(nCodePage, nFirstChar, cChars).toCPointer<COpaque>()

fun EngMultiByteToWideChar(CodePage: UInt, WideCharString: CPointer<*>?, BytesInWideCharString: Int, MultiByteString: CPointer<*>?, BytesInMultiByteString: Int): Int = proc(procs, 107, "GDI32.dll", "EngMultiByteToWideChar").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(CodePage.toInt(), address(WideCharString), BytesInWideCharString, address(MultiByteString), BytesInMultiByteString)

fun EngMultiByteToWideChar(CodePage: UInt, WideCharString: CValuesRef<*>?, BytesInWideCharString: Int, MultiByteString: CValuesRef<*>?, BytesInMultiByteString: Int): Int = memScoped { EngMultiByteToWideChar(CodePage, WideCharString?.getPointer(this), BytesInWideCharString, MultiByteString?.getPointer(this), BytesInMultiByteString) }

fun EngWideCharToMultiByte(CodePage: UInt, WideCharString: CPointer<*>?, BytesInWideCharString: Int, MultiByteString: CPointer<*>?, BytesInMultiByteString: Int): Int = proc(procs, 108, "GDI32.dll", "EngWideCharToMultiByte").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(CodePage.toInt(), address(WideCharString), BytesInWideCharString, address(MultiByteString), BytesInMultiByteString)

fun EngWideCharToMultiByte(CodePage: UInt, WideCharString: CValuesRef<*>?, BytesInWideCharString: Int, MultiByteString: CValuesRef<*>?, BytesInMultiByteString: Int): Int = memScoped { EngWideCharToMultiByte(CodePage, WideCharString?.getPointer(this), BytesInWideCharString, MultiByteString?.getPointer(this), BytesInMultiByteString) }

fun EngGetCurrentCodePage(OemCodePage: CPointer<*>?, AnsiCodePage: CPointer<*>?): Unit = proc(procs, 109, "GDI32.dll", "EngGetCurrentCodePage").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(OemCodePage), address(AnsiCodePage))

fun EngGetCurrentCodePage(OemCodePage: CValuesRef<*>?, AnsiCodePage: CValuesRef<*>?): Unit = memScoped { EngGetCurrentCodePage(OemCodePage?.getPointer(this), AnsiCodePage?.getPointer(this)) }

fun EngQueryEMFInfo(hdev: CPointer<*>?, pEMFInfo: CPointer<*>?): Int = proc(procs, 110, "GDI32.dll", "EngQueryEMFInfo").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdev), address(pEMFInfo))

fun EngQueryEMFInfo(hdev: CValuesRef<*>?, pEMFInfo: CValuesRef<*>?): Int = memScoped { EngQueryEMFInfo(hdev?.getPointer(this), pEMFInfo?.getPointer(this)) }

fun GetDisplayConfigBufferSizes(flags: UInt, numPathArrayElements: CPointer<*>?, numModeInfoArrayElements: CPointer<*>?): UInt = proc(procs, 111, "USER32.dll", "GetDisplayConfigBufferSizes").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(flags.toInt(), address(numPathArrayElements), address(numModeInfoArrayElements)).toUInt()

fun GetDisplayConfigBufferSizes(flags: UInt, numPathArrayElements: CValuesRef<*>?, numModeInfoArrayElements: CValuesRef<*>?): UInt = memScoped { GetDisplayConfigBufferSizes(flags, numPathArrayElements?.getPointer(this), numModeInfoArrayElements?.getPointer(this)) }

fun SetDisplayConfig(numPathArrayElements: UInt, pathArray: CPointer<*>?, numModeInfoArrayElements: UInt, modeInfoArray: CPointer<*>?, flags: UInt): Int = proc(procs, 112, "USER32.dll", "SetDisplayConfig").toCPointer<CFunction<(Int, Long, Int, Long, Int) -> Int>>()!!(numPathArrayElements.toInt(), address(pathArray), numModeInfoArrayElements.toInt(), address(modeInfoArray), flags.toInt())

fun SetDisplayConfig(numPathArrayElements: UInt, pathArray: CValuesRef<*>?, numModeInfoArrayElements: UInt, modeInfoArray: CValuesRef<*>?, flags: UInt): Int = memScoped { SetDisplayConfig(numPathArrayElements, pathArray?.getPointer(this), numModeInfoArrayElements, modeInfoArray?.getPointer(this), flags) }

fun QueryDisplayConfig(flags: UInt, numPathArrayElements: CPointer<*>?, pathArray: CPointer<*>?, numModeInfoArrayElements: CPointer<*>?, modeInfoArray: CPointer<*>?, currentTopologyId: CPointer<*>?): UInt = proc(procs, 113, "USER32.dll", "QueryDisplayConfig").toCPointer<CFunction<(Int, Long, Long, Long, Long, Long) -> Int>>()!!(flags.toInt(), address(numPathArrayElements), address(pathArray), address(numModeInfoArrayElements), address(modeInfoArray), address(currentTopologyId)).toUInt()

fun QueryDisplayConfig(flags: UInt, numPathArrayElements: CValuesRef<*>?, pathArray: CValuesRef<*>?, numModeInfoArrayElements: CValuesRef<*>?, modeInfoArray: CValuesRef<*>?, currentTopologyId: CValuesRef<*>?): UInt = memScoped { QueryDisplayConfig(flags, numPathArrayElements?.getPointer(this), pathArray?.getPointer(this), numModeInfoArrayElements?.getPointer(this), modeInfoArray?.getPointer(this), currentTopologyId?.getPointer(this)) }

fun DisplayConfigGetDeviceInfo(requestPacket: CPointer<*>?): Int = proc(procs, 114, "USER32.dll", "DisplayConfigGetDeviceInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(requestPacket))

fun DisplayConfigGetDeviceInfo(requestPacket: CValuesRef<*>?): Int = memScoped { DisplayConfigGetDeviceInfo(requestPacket?.getPointer(this)) }

fun DisplayConfigSetDeviceInfo(setPacket: CPointer<*>?): Int = proc(procs, 115, "USER32.dll", "DisplayConfigSetDeviceInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(setPacket))

fun DisplayConfigSetDeviceInfo(setPacket: CValuesRef<*>?): Int = memScoped { DisplayConfigSetDeviceInfo(setPacket?.getPointer(this)) }

fun GetAutoRotationState(pState: CPointer<*>?): Int = proc(procs, 116, "USER32.dll", "GetAutoRotationState").toCPointer<CFunction<(Long) -> Int>>()!!(address(pState))

fun GetAutoRotationState(pState: CValuesRef<*>?): Int = memScoped { GetAutoRotationState(pState?.getPointer(this)) }

fun GetDisplayAutoRotationPreferences(pOrientation: CPointer<*>?): Int = proc(procs, 117, "USER32.dll", "GetDisplayAutoRotationPreferences").toCPointer<CFunction<(Long) -> Int>>()!!(address(pOrientation))

fun GetDisplayAutoRotationPreferences(pOrientation: CValuesRef<*>?): Int = memScoped { GetDisplayAutoRotationPreferences(pOrientation?.getPointer(this)) }

fun SetDisplayAutoRotationPreferences(orientation: Int): Int = proc(procs, 118, "USER32.dll", "SetDisplayAutoRotationPreferences").toCPointer<CFunction<(Int) -> Int>>()!!(orientation)

typealias BACKLIGHT_OPTIMIZATION_LEVEL = Int

const val BacklightOptimizationDisable: Int = 0

const val BacklightOptimizationDesktop: Int = 1

const val BacklightOptimizationDynamic: Int = 2

const val BacklightOptimizationDimmed: Int = 3

const val BacklightOptimizationEDR: Int = 4

class BACKLIGHT_REDUCTION_GAMMA_RAMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1536, 2)

    val R: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val G: CPointer<UShortVar> get() = arrayMemberAt(512L)
    val B: CPointer<UShortVar> get() = arrayMemberAt(1024L)
}

class BANK_POSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ReadBankPosition: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WriteBankPosition: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class BLENDOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    val BlendFunction: windows.win32.graphics.gdi.BLENDFUNCTION get() = memberAt(0L)
}

typealias BRIGHTNESS_INTERFACE_VERSION = Int

const val BRIGHTNESS_INTERFACE_VERSION_1: Int = 1

const val BRIGHTNESS_INTERFACE_VERSION_2: Int = 2

const val BRIGHTNESS_INTERFACE_VERSION_3: Int = 3

class BRIGHTNESS_LEVEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 1)

    var Count: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Level: CPointer<UByteVar> get() = arrayMemberAt(1L)
}

class BRIGHTNESS_NIT_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var MinLevelInMillinit: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxLevelInMillinit: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StepSizeInMillinit: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class BRIGHTNESS_NIT_RANGES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(204, 4)

    var NormalRangeCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RangeCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PreferredMaximumBrightness: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val SupportedRanges: CPointer<BRIGHTNESS_NIT_RANGE> get() = arrayMemberAt(12L)
}

class BRUSHOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var iSolidColor: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pvRbrush: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var flColorType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias BlackScreenDiagnosticsCalloutParam = Int

const val BlackScreenDiagnosticsData: Int = 1

const val BlackScreenDisplayRecovery: Int = 2

class CDDDXGK_REDIRBITMAPPRESENTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(552, 8)

    var NumDirtyRects: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DirtyRect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NumContexts: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val hContext: CPointer<COpaquePointerVar> get() = arrayMemberAt(24L)
    var bDoNotSynchronizeWithDxContent: UByte
        get() = memberAt<UByteVar>(544L).value
        set(value) {
            memberAt<UByteVar>(544L).value = value
        }
}

class CHAR_IMAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val CharInfo: windows.win32.system.console.CHAR_INFO get() = memberAt(0L)
    val FontImageInfo: FONT_IMAGE_INFO get() = memberAt(8L)
}

class CHROMATICITY_COORDINATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var x: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class CIECHROMA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var x: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Y: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class CLIPLINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val ptfxA: POINTFIX get() = memberAt(0L)
    val ptfxB: POINTFIX get() = memberAt(8L)
    var lStyleState: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var c: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    val arun: CPointer<RUN> get() = arrayMemberAt(24L)
}

class CLIPOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var iUniq: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val rclBounds: platform.windows.RECTL get() = memberAt(4L)
    var iDComplexity: UByte
        get() = memberAt<UByteVar>(20L).value
        set(value) {
            memberAt<UByteVar>(20L).value = value
        }
    var iFComplexity: UByte
        get() = memberAt<UByteVar>(21L).value
        set(value) {
            memberAt<UByteVar>(21L).value = value
        }
    var iMode: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var fjOptions: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
}

class COLORINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 4)

    val Red: CIECHROMA get() = memberAt(0L)
    val Green: CIECHROMA get() = memberAt(12L)
    val Blue: CIECHROMA get() = memberAt(24L)
    val Cyan: CIECHROMA get() = memberAt(36L)
    val Magenta: CIECHROMA get() = memberAt(48L)
    val Yellow: CIECHROMA get() = memberAt(60L)
    val AlignmentWhite: CIECHROMA get() = memberAt(72L)
    var RedGamma: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var GreenGamma: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var BlueGamma: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var MagentaInCyanDye: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var YellowInCyanDye: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var CyanInMagentaDye: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var YellowInMagentaDye: Int
        get() = memberAt<IntVar>(108L).value
        set(value) {
            memberAt<IntVar>(108L).value = value
        }
    var CyanInYellowDye: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var MagentaInYellowDye: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
}

class COLORSPACE_SCALAR_MULTIPLIER_CAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Valid: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var NumericRangeMin: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var NumericRangeMax: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class COLORSPACE_TRANSFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(98356, 4)

    class _Data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(98352, 4)

        val Rgb256x3x16: GAMMA_RAMP_RGB256x3x16 get() = memberAt(0L)
        val Dxgi1: GAMMA_RAMP_DXGI_1 get() = memberAt(0L)
        val T3x4: COLORSPACE_TRANSFORM_3x4 get() = memberAt(0L)
        val MatrixV2: COLORSPACE_TRANSFORM_MATRIX_V2 get() = memberAt(0L)
    }

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Data: _Data_e__Union get() = memberAt(4L)
}

class COLORSPACE_TRANSFORM_1DLUT_CAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var NumberOfLUTEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val DataCap: COLORSPACE_TRANSFORM_DATA_CAP get() = memberAt(4L)
}

class COLORSPACE_TRANSFORM_3x4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(49204, 4)

    val ColorMatrix3x4: CPointer<FloatVar> get() = arrayMemberAt(0L)
    var ScalarMultiplier: Float
        get() = memberAt<FloatVar>(48L).value
        set(value) {
            memberAt<FloatVar>(48L).value = value
        }
    val LookupTable1D: CPointer<GAMMA_RAMP_RGB> get() = arrayMemberAt(52L)
}

class COLORSPACE_TRANSFORM_DATA_CAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous1_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        class _Anonymous2_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous1: _Anonymous1_e__Struct get() = memberAt(0L)
        val Anonymous2: _Anonymous2_e__Struct get() = memberAt(0L)
        var Value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var DataType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
    var NumericRangeMin: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var NumericRangeMax: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias COLORSPACE_TRANSFORM_DATA_TYPE = Int

const val COLORSPACE_TRANSFORM_DATA_TYPE_FIXED_POINT: Int = 0

const val COLORSPACE_TRANSFORM_DATA_TYPE_FLOAT: Int = 1

class COLORSPACE_TRANSFORM_MATRIX_CAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var Value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    val DataCap: COLORSPACE_TRANSFORM_DATA_CAP get() = memberAt(4L)
}

class COLORSPACE_TRANSFORM_MATRIX_V2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(98352, 4)

    var StageControlLookupTable1DDegamma: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LookupTable1DDegamma: CPointer<GAMMA_RAMP_RGB> get() = arrayMemberAt(4L)
    var StageControlColorMatrix3x3: Int
        get() = memberAt<IntVar>(49156L).value
        set(value) {
            memberAt<IntVar>(49156L).value = value
        }
    val ColorMatrix3x3: CPointer<FloatVar> get() = arrayMemberAt(49160L)
    var StageControlLookupTable1DRegamma: Int
        get() = memberAt<IntVar>(49196L).value
        set(value) {
            memberAt<IntVar>(49196L).value = value
        }
    val LookupTable1DRegamma: CPointer<GAMMA_RAMP_RGB> get() = arrayMemberAt(49200L)
}

class COLORSPACE_TRANSFORM_SET_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(98368, 4)

    var OutputWireColorSpaceExpected: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val OutputWireFormatExpected: OUTPUT_WIRE_FORMAT get() = memberAt(4L)
    val ColorSpaceTransform: COLORSPACE_TRANSFORM get() = memberAt(12L)
}

typealias COLORSPACE_TRANSFORM_STAGE_CONTROL = Int

const val ColorSpaceTransformStageControl_No_Change: Int = 0

const val ColorSpaceTransformStageControl_Enable: Int = 1

const val ColorSpaceTransformStageControl_Bypass: Int = 2

class COLORSPACE_TRANSFORM_TARGET_CAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 4)

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val LookupTable1DDegammaCap: COLORSPACE_TRANSFORM_1DLUT_CAP get() = memberAt(4L)
    val ColorMatrix3x3Cap: COLORSPACE_TRANSFORM_MATRIX_CAP get() = memberAt(24L)
    val LookupTable1DRegammaCap: COLORSPACE_TRANSFORM_1DLUT_CAP get() = memberAt(44L)
}

typealias COLORSPACE_TRANSFORM_TARGET_CAPS_VERSION = Int

const val COLORSPACE_TRANSFORM_VERSION_DEFAULT: Int = 0

const val COLORSPACE_TRANSFORM_VERSION_1: Int = 1

const val COLORSPACE_TRANSFORM_VERSION_NOT_SUPPORTED: Int = 0

typealias COLORSPACE_TRANSFORM_TYPE = Int

const val COLORSPACE_TRANSFORM_TYPE_UNINITIALIZED: Int = 0

const val COLORSPACE_TRANSFORM_TYPE_DEFAULT: Int = 1

const val COLORSPACE_TRANSFORM_TYPE_RGB256x3x16: Int = 2

const val COLORSPACE_TRANSFORM_TYPE_DXGI_1: Int = 3

const val COLORSPACE_TRANSFORM_TYPE_MATRIX_3x4: Int = 4

const val COLORSPACE_TRANSFORM_TYPE_MATRIX_V2: Int = 5

class DEVHTADJDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var DeviceFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DeviceXDPI: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DeviceYDPI: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pDefHTInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pAdjHTInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DEVHTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(132, 4)

    var HTFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var HTPatternSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var DevPelsDPI: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val ColorInfo: COLORINFO get() = memberAt(12L)
}

class DEVINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(312, 8)

    var flGraphicsCaps: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val lfDefaultFont: windows.win32.graphics.gdi.LOGFONTW get() = memberAt(4L)
    val lfAnsiVarFont: windows.win32.graphics.gdi.LOGFONTW get() = memberAt(96L)
    val lfAnsiFixFont: windows.win32.graphics.gdi.LOGFONTW get() = memberAt(188L)
    var cFonts: UInt
        get() = memberAt<UIntVar>(280L).value
        set(value) {
            memberAt<UIntVar>(280L).value = value
        }
    var iDitherFormat: UInt
        get() = memberAt<UIntVar>(284L).value
        set(value) {
            memberAt<UIntVar>(284L).value = value
        }
    var cxDither: UShort
        get() = memberAt<UShortVar>(288L).value
        set(value) {
            memberAt<UShortVar>(288L).value = value
        }
    var cyDither: UShort
        get() = memberAt<UShortVar>(290L).value
        set(value) {
            memberAt<UShortVar>(290L).value = value
        }
    var hpalDefault: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var flGraphicsCaps2: UInt
        get() = memberAt<UIntVar>(304L).value
        set(value) {
            memberAt<UIntVar>(304L).value = value
        }
}

typealias DHPDEV = COpaquePointer?

typealias DHSURF = COpaquePointer?

class DISPLAYCONFIG_2DREGION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cx: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cy: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DISPLAYCONFIG_ADAPTER_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(276, 4)

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val adapterDevicePath: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class DISPLAYCONFIG_DESKTOP_IMAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val PathSourceSize: platform.windows.POINTL get() = memberAt(0L)
    val DesktopImageRegion: platform.windows.RECTL get() = memberAt(8L)
    val DesktopImageClip: platform.windows.RECTL get() = memberAt(24L)
}

class DISPLAYCONFIG_DEVICE_INFO_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val adapterId: platform.windows.LUID get() = memberAt(8L)
    var id: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias DISPLAYCONFIG_DEVICE_INFO_TYPE = Int

const val DISPLAYCONFIG_DEVICE_INFO_GET_SOURCE_NAME: Int = 1

const val DISPLAYCONFIG_DEVICE_INFO_GET_TARGET_NAME: Int = 2

const val DISPLAYCONFIG_DEVICE_INFO_GET_TARGET_PREFERRED_MODE: Int = 3

const val DISPLAYCONFIG_DEVICE_INFO_GET_ADAPTER_NAME: Int = 4

const val DISPLAYCONFIG_DEVICE_INFO_SET_TARGET_PERSISTENCE: Int = 5

const val DISPLAYCONFIG_DEVICE_INFO_GET_TARGET_BASE_TYPE: Int = 6

const val DISPLAYCONFIG_DEVICE_INFO_GET_SUPPORT_VIRTUAL_RESOLUTION: Int = 7

const val DISPLAYCONFIG_DEVICE_INFO_SET_SUPPORT_VIRTUAL_RESOLUTION: Int = 8

const val DISPLAYCONFIG_DEVICE_INFO_GET_ADVANCED_COLOR_INFO: Int = 9

const val DISPLAYCONFIG_DEVICE_INFO_SET_ADVANCED_COLOR_STATE: Int = 10

const val DISPLAYCONFIG_DEVICE_INFO_GET_SDR_WHITE_LEVEL: Int = 11

const val DISPLAYCONFIG_DEVICE_INFO_GET_MONITOR_SPECIALIZATION: Int = 12

const val DISPLAYCONFIG_DEVICE_INFO_SET_MONITOR_SPECIALIZATION: Int = 13

const val DISPLAYCONFIG_DEVICE_INFO_SET_RESERVED1: Int = 14

const val DISPLAYCONFIG_DEVICE_INFO_GET_ADVANCED_COLOR_INFO_2: Int = 15

const val DISPLAYCONFIG_DEVICE_INFO_SET_HDR_STATE: Int = 16

const val DISPLAYCONFIG_DEVICE_INFO_SET_WCG_STATE: Int = 17

class DISPLAYCONFIG_GET_ADVANCED_COLOR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
    var colorEncoding: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var bitsPerColorChannel: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class DISPLAYCONFIG_GET_ADVANCED_COLOR_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
    var colorEncoding: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var bitsPerColorChannel: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var activeColorMode: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class DISPLAYCONFIG_GET_MONITOR_SPECIALIZATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
}

class DISPLAYCONFIG_MODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(48, 8)

        val targetMode: DISPLAYCONFIG_TARGET_MODE get() = memberAt(0L)
        val sourceMode: DISPLAYCONFIG_SOURCE_MODE get() = memberAt(0L)
        val desktopImageInfo: DISPLAYCONFIG_DESKTOP_IMAGE_INFO get() = memberAt(0L)
    }

    var infoType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var id: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val adapterId: platform.windows.LUID get() = memberAt(8L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(16L)
}

typealias DISPLAYCONFIG_MODE_INFO_TYPE = Int

const val DISPLAYCONFIG_MODE_INFO_TYPE_SOURCE: Int = 1

const val DISPLAYCONFIG_MODE_INFO_TYPE_TARGET: Int = 2

const val DISPLAYCONFIG_MODE_INFO_TYPE_DESKTOP_IMAGE: Int = 3

class DISPLAYCONFIG_PATH_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    val sourceInfo: DISPLAYCONFIG_PATH_SOURCE_INFO get() = memberAt(0L)
    val targetInfo: DISPLAYCONFIG_PATH_TARGET_INFO get() = memberAt(20L)
    var flags: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
}

class DISPLAYCONFIG_PATH_SOURCE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var modeInfoIdx: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val adapterId: platform.windows.LUID get() = memberAt(0L)
    var id: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
    var statusFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DISPLAYCONFIG_PATH_TARGET_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var modeInfoIdx: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val adapterId: platform.windows.LUID get() = memberAt(0L)
    var id: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
    var outputTechnology: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var rotation: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var scaling: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val refreshRate: DISPLAYCONFIG_RATIONAL get() = memberAt(28L)
    var scanLineOrdering: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var targetAvailable: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var statusFlags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

typealias DISPLAYCONFIG_PIXELFORMAT = Int

const val DISPLAYCONFIG_PIXELFORMAT_8BPP: Int = 1

const val DISPLAYCONFIG_PIXELFORMAT_16BPP: Int = 2

const val DISPLAYCONFIG_PIXELFORMAT_24BPP: Int = 3

const val DISPLAYCONFIG_PIXELFORMAT_32BPP: Int = 4

const val DISPLAYCONFIG_PIXELFORMAT_NONGDI: Int = 5

class DISPLAYCONFIG_RATIONAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Numerator: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Denominator: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias DISPLAYCONFIG_ROTATION = Int

const val DISPLAYCONFIG_ROTATION_IDENTITY: Int = 1

const val DISPLAYCONFIG_ROTATION_ROTATE90: Int = 2

const val DISPLAYCONFIG_ROTATION_ROTATE180: Int = 3

const val DISPLAYCONFIG_ROTATION_ROTATE270: Int = 4

typealias DISPLAYCONFIG_SCALING = Int

const val DISPLAYCONFIG_SCALING_IDENTITY: Int = 1

const val DISPLAYCONFIG_SCALING_CENTERED: Int = 2

const val DISPLAYCONFIG_SCALING_STRETCHED: Int = 3

const val DISPLAYCONFIG_SCALING_ASPECTRATIOCENTEREDMAX: Int = 4

const val DISPLAYCONFIG_SCALING_CUSTOM: Int = 5

const val DISPLAYCONFIG_SCALING_PREFERRED: Int = 128

typealias DISPLAYCONFIG_SCANLINE_ORDERING = Int

const val DISPLAYCONFIG_SCANLINE_ORDERING_UNSPECIFIED: Int = 0

const val DISPLAYCONFIG_SCANLINE_ORDERING_PROGRESSIVE: Int = 1

const val DISPLAYCONFIG_SCANLINE_ORDERING_INTERLACED: Int = 2

const val DISPLAYCONFIG_SCANLINE_ORDERING_INTERLACED_UPPERFIELDFIRST: Int = 2

const val DISPLAYCONFIG_SCANLINE_ORDERING_INTERLACED_LOWERFIELDFIRST: Int = 3

class DISPLAYCONFIG_SDR_WHITE_LEVEL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    var SDRWhiteLevel: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class DISPLAYCONFIG_SET_ADVANCED_COLOR_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
}

class DISPLAYCONFIG_SET_HDR_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
}

class DISPLAYCONFIG_SET_MONITOR_SPECIALIZATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(312, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
    val specializationType: GUID get() = memberAt(24L)
    val specializationSubType: GUID get() = memberAt(40L)
    val specializationApplicationName: CPointer<UShortVar> get() = arrayMemberAt(56L)
}

class DISPLAYCONFIG_SET_TARGET_PERSISTENCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
}

class DISPLAYCONFIG_SET_WCG_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
}

class DISPLAYCONFIG_SOURCE_DEVICE_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(84, 4)

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val viewGdiDeviceName: CPointer<UShortVar> get() = arrayMemberAt(20L)
}

class DISPLAYCONFIG_SOURCE_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var width: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var height: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pixelFormat: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val position: platform.windows.POINTL get() = memberAt(12L)
}

class DISPLAYCONFIG_SUPPORT_VIRTUAL_RESOLUTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
}

class DISPLAYCONFIG_TARGET_BASE_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    var baseOutputTechnology: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
}

class DISPLAYCONFIG_TARGET_DEVICE_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(420, 4)

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    val flags: DISPLAYCONFIG_TARGET_DEVICE_NAME_FLAGS get() = memberAt(20L)
    var outputTechnology: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var edidManufactureId: UShort
        get() = memberAt<UShortVar>(28L).value
        set(value) {
            memberAt<UShortVar>(28L).value = value
        }
    var edidProductCodeId: UShort
        get() = memberAt<UShortVar>(30L).value
        set(value) {
            memberAt<UShortVar>(30L).value = value
        }
    var connectorInstance: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val monitorFriendlyDeviceName: CPointer<UShortVar> get() = arrayMemberAt(36L)
    val monitorDevicePath: CPointer<UShortVar> get() = arrayMemberAt(164L)
}

class DISPLAYCONFIG_TARGET_DEVICE_NAME_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class DISPLAYCONFIG_TARGET_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val targetVideoSignalInfo: DISPLAYCONFIG_VIDEO_SIGNAL_INFO get() = memberAt(0L)
}

class DISPLAYCONFIG_TARGET_PREFERRED_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val header: DISPLAYCONFIG_DEVICE_INFO_HEADER get() = memberAt(0L)
    var width: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var height: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val targetMode: DISPLAYCONFIG_TARGET_MODE get() = memberAt(32L)
}

typealias DISPLAYCONFIG_TOPOLOGY_ID = Int

const val DISPLAYCONFIG_TOPOLOGY_INTERNAL: Int = 1

const val DISPLAYCONFIG_TOPOLOGY_CLONE: Int = 2

const val DISPLAYCONFIG_TOPOLOGY_EXTEND: Int = 4

const val DISPLAYCONFIG_TOPOLOGY_EXTERNAL: Int = 8

typealias DISPLAYCONFIG_VIDEO_OUTPUT_TECHNOLOGY = Int

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_OTHER: Int = -1

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_HD15: Int = 0

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_SVIDEO: Int = 1

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_COMPOSITE_VIDEO: Int = 2

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_COMPONENT_VIDEO: Int = 3

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_DVI: Int = 4

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_HDMI: Int = 5

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_LVDS: Int = 6

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_D_JPN: Int = 8

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_SDI: Int = 9

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_DISPLAYPORT_EXTERNAL: Int = 10

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_DISPLAYPORT_EMBEDDED: Int = 11

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_UDI_EXTERNAL: Int = 12

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_UDI_EMBEDDED: Int = 13

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_SDTVDONGLE: Int = 14

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_MIRACAST: Int = 15

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_INDIRECT_WIRED: Int = 16

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_INDIRECT_VIRTUAL: Int = 17

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_DISPLAYPORT_USB_TUNNEL: Int = 18

const val DISPLAYCONFIG_OUTPUT_TECHNOLOGY_INTERNAL: Int = -2147483648

class DISPLAYCONFIG_VIDEO_SIGNAL_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _AdditionalSignalInfo_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val AdditionalSignalInfo: _AdditionalSignalInfo_e__Struct get() = memberAt(0L)
        var videoStandard: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var pixelRate: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val hSyncFreq: DISPLAYCONFIG_RATIONAL get() = memberAt(8L)
    val vSyncFreq: DISPLAYCONFIG_RATIONAL get() = memberAt(16L)
    val activeSize: DISPLAYCONFIG_2DREGION get() = memberAt(24L)
    val totalSize: DISPLAYCONFIG_2DREGION get() = memberAt(32L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(40L)
    var scanLineOrdering: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
}

class DISPLAY_BRIGHTNESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var ucDisplayPolicy: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ucACBrightness: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var ucDCBrightness: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class DRH_APIBITMAPDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pso: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var b: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class DRIVEROBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pvObj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pFreeProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hdev: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dhpdev: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DRVENABLEDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var iDriverVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var c: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pdrvfn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DRVFN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var iFunc: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias DSI_CONTROL_TRANSMISSION_MODE = Int

const val DCT_DEFAULT: Int = 0

const val DCT_FORCE_LOW_POWER: Int = 1

const val DCT_FORCE_HIGH_PERFORMANCE: Int = 2

class DXGK_WIN32K_PARAM_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var PathsArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ModesArray: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var NumPathArrayElements: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumModeArrayElements: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var SDCFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DisplayMode(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(284, 4)

    val DeviceName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val devMode: windows.win32.graphics.gdi.DEVMODEW get() = memberAt(64L)
}

class DisplayModes(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(288, 4)

    var numDisplayModes: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val displayMode: CPointer<DisplayMode> get() = arrayMemberAt(4L)
}

class EMFINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var nSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hdc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pvEMF: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pvCurrentRecord: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class ENGSAFESEMAPHORE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var hsem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lCount: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

typealias ENG_DEVICE_ATTRIBUTE = Int

const val QDA_RESERVED: Int = 0

const val QDA_ACCELERATION_LEVEL: Int = 1

class ENG_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pKEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var fFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias ENG_SYSTEM_ATTRIBUTE = Int

const val EngProcessorFeature: Int = 1

const val EngNumberOfProcessors: Int = 2

const val EngOptimumAvailableUserMemory: Int = 3

const val EngOptimumAvailableSystemMemory: Int = 4

class ENG_TIME_FIELDS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    var usYear: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usMonth: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var usDay: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var usHour: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var usMinute: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var usSecond: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var usMilliseconds: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var usWeekday: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
}

class ENUMRECTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var c: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val arcl: CPointer<platform.windows.RECTL> get() = arrayMemberAt(4L)
}

class FD_DEVICEMETRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(124, 4)

    var flRealizedType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val pteBase: POINTE get() = memberAt(4L)
    val pteSide: POINTE get() = memberAt(12L)
    var lD: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var fxMaxAscender: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fxMaxDescender: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val ptlUnderline1: platform.windows.POINTL get() = memberAt(32L)
    val ptlStrikeOut: platform.windows.POINTL get() = memberAt(40L)
    val ptlULThickness: platform.windows.POINTL get() = memberAt(48L)
    val ptlSOThickness: platform.windows.POINTL get() = memberAt(56L)
    var cxMax: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var cyMax: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var cjGlyphMax: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val fdxQuantized: FD_XFORM get() = memberAt(76L)
    var lNonLinearExtLeading: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var lNonLinearIntLeading: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var lNonLinearMaxCharWidth: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var lNonLinearAvgCharWidth: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var lMinA: Int
        get() = memberAt<IntVar>(108L).value
        set(value) {
            memberAt<IntVar>(108L).value = value
        }
    var lMinC: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var lMinD: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    val alReserved: CPointer<IntVar> get() = arrayMemberAt(120L)
}

class FD_GLYPHATTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var cjThis: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cGlyphs: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var iMode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val aGlyphAttr: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class FD_GLYPHSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cjThis: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flAccel: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cGlyphsSupported: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cRuns: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val awcrun: CPointer<WCRUN> get() = arrayMemberAt(16L)
}

class FD_KERNINGPAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var wcFirst: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wcSecond: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var fwdKern: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
}

class FD_LIGATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var culThis: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cLigatures: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val alig: CPointer<LIGATURE> get() = arrayMemberAt(16L)
}

class FD_XFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var eXX: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var eXY: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var eYX: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var eYY: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

class FLOATOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ul1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ul2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class FLOATOBJ_XFORM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var eM11: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var eM12: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var eM21: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var eM22: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var eDx: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var eDy: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class FLOAT_LONG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var e: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var l: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class FONTDIFF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var jReserved1: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var jReserved2: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var jReserved3: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var bWeight: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var usWinWeight: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var fsSelection: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var fwdAveCharWidth: Short
        get() = memberAt<ShortVar>(8L).value
        set(value) {
            memberAt<ShortVar>(8L).value = value
        }
    var fwdMaxCharInc: Short
        get() = memberAt<ShortVar>(10L).value
        set(value) {
            memberAt<ShortVar>(10L).value = value
        }
    val ptlCaret: platform.windows.POINTL get() = memberAt(12L)
}

class FONTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var cjThis: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flCaps: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cGlyphsSupported: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cjMaxGlyph1: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var cjMaxGlyph4: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var cjMaxGlyph8: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cjMaxGlyph32: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class FONTOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var iUniq: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iFace: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cxMax: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var flFontType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var iTTUniq: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var iFile: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val sizLogResPpi: platform.windows.SIZE get() = memberAt(32L)
    var ulStyleSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pvConsumer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pvProducer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
}

class FONTSIM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dpBold: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dpItalic: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var dpBoldItalic: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class FONT_IMAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val FontSize: windows.win32.system.console.COORD get() = memberAt(0L)
    var ImageBits: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class FSCNTL_SCREEN_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Position: windows.win32.system.console.COORD get() = memberAt(0L)
    val ScreenSize: windows.win32.system.console.COORD get() = memberAt(4L)
    var nNumberOfChars: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class FSVIDEO_COPY_FRAME_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val SrcScreen: FSCNTL_SCREEN_INFO get() = memberAt(0L)
    val DestScreen: FSCNTL_SCREEN_INFO get() = memberAt(12L)
}

class FSVIDEO_CURSOR_POSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val Coord: VIDEO_CURSOR_POSITION get() = memberAt(0L)
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class FSVIDEO_MODE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val VideoMode: VIDEO_MODE_INFORMATION get() = memberAt(0L)
    val VideoMemory: VIDEO_MEMORY_INFORMATION get() = memberAt(80L)
}

class FSVIDEO_REVERSE_MOUSE_POINTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Screen: FSCNTL_SCREEN_INFO get() = memberAt(0L)
    var dwType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class FSVIDEO_SCREEN_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    val ScreenSize: windows.win32.system.console.COORD get() = memberAt(0L)
    val FontSize: windows.win32.system.console.COORD get() = memberAt(4L)
}

class FSVIDEO_WRITE_TO_FRAME_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SrcBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val DestScreen: FSCNTL_SCREEN_INFO get() = memberAt(8L)
}

class GAMMARAMP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1536, 2)

    val Red: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Green: CPointer<UShortVar> get() = arrayMemberAt(512L)
    val Blue: CPointer<UShortVar> get() = arrayMemberAt(1024L)
}

class GAMMA_RAMP_DXGI_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12324, 4)

    val Scale: GAMMA_RAMP_RGB get() = memberAt(0L)
    val Offset: GAMMA_RAMP_RGB get() = memberAt(12L)
    val GammaCurve: CPointer<GAMMA_RAMP_RGB> get() = arrayMemberAt(24L)
}

class GAMMA_RAMP_RGB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Red: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var Green: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var Blue: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
}

class GAMMA_RAMP_RGB256x3x16(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1536, 2)

    val Red: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Green: CPointer<UShortVar> get() = arrayMemberAt(512L)
    val Blue: CPointer<UShortVar> get() = arrayMemberAt(1024L)
}

class GDIINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(320, 8)

    var ulVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulTechnology: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulHorzSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulVertSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulHorzRes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulVertRes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cBitsPixel: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var cPlanes: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulNumColors: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var flRaster: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var ulLogPixelsX: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var ulLogPixelsY: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var flTextCaps: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var ulDACRed: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var ulDACGreen: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var ulDACBlue: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var ulAspectX: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var ulAspectY: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var ulAspectXY: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var xStyleStep: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var yStyleStep: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var denStyleStep: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    val ptlPhysOffset: platform.windows.POINTL get() = memberAt(88L)
    val szlPhysSize: platform.windows.SIZE get() = memberAt(96L)
    var ulNumPalReg: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    val ciDevice: COLORINFO get() = memberAt(108L)
    var ulDevicePelsDPI: UInt
        get() = memberAt<UIntVar>(228L).value
        set(value) {
            memberAt<UIntVar>(228L).value = value
        }
    var ulPrimaryOrder: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
    var ulHTPatternSize: UInt
        get() = memberAt<UIntVar>(236L).value
        set(value) {
            memberAt<UIntVar>(236L).value = value
        }
    var ulHTOutputFormat: UInt
        get() = memberAt<UIntVar>(240L).value
        set(value) {
            memberAt<UIntVar>(240L).value = value
        }
    var flHTFlags: UInt
        get() = memberAt<UIntVar>(244L).value
        set(value) {
            memberAt<UIntVar>(244L).value = value
        }
    var ulVRefresh: UInt
        get() = memberAt<UIntVar>(248L).value
        set(value) {
            memberAt<UIntVar>(248L).value = value
        }
    var ulBltAlignment: UInt
        get() = memberAt<UIntVar>(252L).value
        set(value) {
            memberAt<UIntVar>(252L).value = value
        }
    var ulPanningHorzRes: UInt
        get() = memberAt<UIntVar>(256L).value
        set(value) {
            memberAt<UIntVar>(256L).value = value
        }
    var ulPanningVertRes: UInt
        get() = memberAt<UIntVar>(260L).value
        set(value) {
            memberAt<UIntVar>(260L).value = value
        }
    var xPanningAlignment: UInt
        get() = memberAt<UIntVar>(264L).value
        set(value) {
            memberAt<UIntVar>(264L).value = value
        }
    var yPanningAlignment: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    var cxHTPat: UInt
        get() = memberAt<UIntVar>(272L).value
        set(value) {
            memberAt<UIntVar>(272L).value = value
        }
    var cyHTPat: UInt
        get() = memberAt<UIntVar>(276L).value
        set(value) {
            memberAt<UIntVar>(276L).value = value
        }
    var pHTPatA: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(280L).value
        set(value) {
            memberAt<COpaquePointerVar>(280L).value = value
        }
    var pHTPatB: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(288L).value
        set(value) {
            memberAt<COpaquePointerVar>(288L).value = value
        }
    var pHTPatC: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(296L).value
        set(value) {
            memberAt<COpaquePointerVar>(296L).value = value
        }
    var flShadeBlend: UInt
        get() = memberAt<UIntVar>(304L).value
        set(value) {
            memberAt<UIntVar>(304L).value = value
        }
    var ulPhysicalPixelCharacteristics: UInt
        get() = memberAt<UIntVar>(308L).value
        set(value) {
            memberAt<UIntVar>(308L).value = value
        }
    var ulPhysicalPixelGamma: UInt
        get() = memberAt<UIntVar>(312L).value
        set(value) {
            memberAt<UIntVar>(312L).value = value
        }
}

class GLYPHBITS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val ptlOrigin: platform.windows.POINTL get() = memberAt(0L)
    val sizlBitmap: platform.windows.SIZE get() = memberAt(8L)
    val aj: CPointer<UByteVar> get() = arrayMemberAt(16L)
}

class GLYPHDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val gdf: GLYPHDEF get() = memberAt(0L)
    var hg: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var fxD: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var fxA: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var fxAB: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var fxInkTop: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var fxInkBottom: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val rclInk: platform.windows.RECTL get() = memberAt(32L)
    val ptqD: POINTQF get() = memberAt(48L)
}

class GLYPHDEF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pgb: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ppo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class GLYPHPOS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hg: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pgdf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ptl: platform.windows.POINTL get() = memberAt(16L)
}

typealias HBM = COpaquePointer?

typealias HDEV = COpaquePointer?

typealias HDRVOBJ = COpaquePointer?

typealias HFASTMUTEX = COpaquePointer?

typealias HSEMAPHORE = COpaquePointer?

typealias HSURF = COpaquePointer?

private fun abiICloneViewHelper_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiICloneViewHelper_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiICloneViewHelper_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiICloneViewHelper_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ICloneViewHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetConnectedIDs(wszAdaptorName: CPointer<*>?, pulCount: CPointer<*>?, pulID: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiICloneViewHelper_3(ptr, wszAdaptorName, pulCount, pulID, ulFlags))
    fun GetConnectedIDs(wszAdaptorName: CValuesRef<*>?, pulCount: CValuesRef<*>?, pulID: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { GetConnectedIDs(wszAdaptorName?.getPointer(this), pulCount?.getPointer(this), pulID?.getPointer(this), ulFlags) }
    fun GetActiveTopology(wszAdaptorName: CPointer<*>?, ulSourceID: UInt, pulCount: CPointer<*>?, pulTargetID: CPointer<*>?): Int = checkHresult(abiICloneViewHelper_4(ptr, wszAdaptorName, ulSourceID, pulCount, pulTargetID))
    fun GetActiveTopology(wszAdaptorName: CValuesRef<*>?, ulSourceID: UInt, pulCount: CValuesRef<*>?, pulTargetID: CValuesRef<*>?): Int = memScoped { GetActiveTopology(wszAdaptorName?.getPointer(this), ulSourceID, pulCount?.getPointer(this), pulTargetID?.getPointer(this)) }
    fun SetActiveTopology(wszAdaptorName: CPointer<*>?, ulSourceID: UInt, ulCount: UInt, pulTargetID: CPointer<*>?): Int = checkHresult(abiICloneViewHelper_5(ptr, wszAdaptorName, ulSourceID, ulCount, pulTargetID))
    fun SetActiveTopology(wszAdaptorName: CValuesRef<*>?, ulSourceID: UInt, ulCount: UInt, pulTargetID: CValuesRef<*>?): Int = memScoped { SetActiveTopology(wszAdaptorName?.getPointer(this), ulSourceID, ulCount, pulTargetID?.getPointer(this)) }
    fun Commit(fFinalCall: Int): Int = checkHresult(abiICloneViewHelper_6(ptr, fFinalCall))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6a3d4c4u, 0x5632u, 0x4d83u, 0xb0a1fb88712b1eb7uL)
    }
}

interface ICloneViewHelperImpl {
    fun GetConnectedIDs(wszAdaptorName: COpaquePointer?, pulCount: COpaquePointer?, pulID: COpaquePointer?, ulFlags: UInt): Int
    fun GetActiveTopology(wszAdaptorName: COpaquePointer?, ulSourceID: UInt, pulCount: COpaquePointer?, pulTargetID: COpaquePointer?): Int
    fun SetActiveTopology(wszAdaptorName: COpaquePointer?, ulSourceID: UInt, ulCount: UInt, pulTargetID: COpaquePointer?): Int
    fun Commit(fFinalCall: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6a3d4c4u, 0x5632u, 0x4d83u, 0xb0a1fb88712b1eb7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf6a3d4c4u, 0x5632u, 0x4d83u, 0xb0a1fb88712b1eb7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as ICloneViewHelperImpl).GetConnectedIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ICloneViewHelperImpl).GetActiveTopology(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICloneViewHelperImpl).SetActiveTopology(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ICloneViewHelperImpl).Commit(a0) } },
            ))
        }
    }
}

class IFIEXTRA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var ulIdentifier: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dpFontSig: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var cig: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dpDesignVector: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dpAxesInfoW: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val aulReserved: CPointer<UIntVar> get() = arrayMemberAt(20L)
}

class IFIMETRICS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(192, 8)

    var cjThis: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cjIfiExtra: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dpwszFamilyName: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var dpwszStyleName: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dpwszFaceName: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var dpwszUniqueName: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dpFontSim: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var lEmbedId: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lItalicAngle: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var lCharBias: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var dpCharSets: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var jWinCharSet: UByte
        get() = memberAt<UByteVar>(44L).value
        set(value) {
            memberAt<UByteVar>(44L).value = value
        }
    var jWinPitchAndFamily: UByte
        get() = memberAt<UByteVar>(45L).value
        set(value) {
            memberAt<UByteVar>(45L).value = value
        }
    var usWinWeight: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
    var flInfo: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var fsSelection: UShort
        get() = memberAt<UShortVar>(52L).value
        set(value) {
            memberAt<UShortVar>(52L).value = value
        }
    var fsType: UShort
        get() = memberAt<UShortVar>(54L).value
        set(value) {
            memberAt<UShortVar>(54L).value = value
        }
    var fwdUnitsPerEm: Short
        get() = memberAt<ShortVar>(56L).value
        set(value) {
            memberAt<ShortVar>(56L).value = value
        }
    var fwdLowestPPEm: Short
        get() = memberAt<ShortVar>(58L).value
        set(value) {
            memberAt<ShortVar>(58L).value = value
        }
    var fwdWinAscender: Short
        get() = memberAt<ShortVar>(60L).value
        set(value) {
            memberAt<ShortVar>(60L).value = value
        }
    var fwdWinDescender: Short
        get() = memberAt<ShortVar>(62L).value
        set(value) {
            memberAt<ShortVar>(62L).value = value
        }
    var fwdMacAscender: Short
        get() = memberAt<ShortVar>(64L).value
        set(value) {
            memberAt<ShortVar>(64L).value = value
        }
    var fwdMacDescender: Short
        get() = memberAt<ShortVar>(66L).value
        set(value) {
            memberAt<ShortVar>(66L).value = value
        }
    var fwdMacLineGap: Short
        get() = memberAt<ShortVar>(68L).value
        set(value) {
            memberAt<ShortVar>(68L).value = value
        }
    var fwdTypoAscender: Short
        get() = memberAt<ShortVar>(70L).value
        set(value) {
            memberAt<ShortVar>(70L).value = value
        }
    var fwdTypoDescender: Short
        get() = memberAt<ShortVar>(72L).value
        set(value) {
            memberAt<ShortVar>(72L).value = value
        }
    var fwdTypoLineGap: Short
        get() = memberAt<ShortVar>(74L).value
        set(value) {
            memberAt<ShortVar>(74L).value = value
        }
    var fwdAveCharWidth: Short
        get() = memberAt<ShortVar>(76L).value
        set(value) {
            memberAt<ShortVar>(76L).value = value
        }
    var fwdMaxCharInc: Short
        get() = memberAt<ShortVar>(78L).value
        set(value) {
            memberAt<ShortVar>(78L).value = value
        }
    var fwdCapHeight: Short
        get() = memberAt<ShortVar>(80L).value
        set(value) {
            memberAt<ShortVar>(80L).value = value
        }
    var fwdXHeight: Short
        get() = memberAt<ShortVar>(82L).value
        set(value) {
            memberAt<ShortVar>(82L).value = value
        }
    var fwdSubscriptXSize: Short
        get() = memberAt<ShortVar>(84L).value
        set(value) {
            memberAt<ShortVar>(84L).value = value
        }
    var fwdSubscriptYSize: Short
        get() = memberAt<ShortVar>(86L).value
        set(value) {
            memberAt<ShortVar>(86L).value = value
        }
    var fwdSubscriptXOffset: Short
        get() = memberAt<ShortVar>(88L).value
        set(value) {
            memberAt<ShortVar>(88L).value = value
        }
    var fwdSubscriptYOffset: Short
        get() = memberAt<ShortVar>(90L).value
        set(value) {
            memberAt<ShortVar>(90L).value = value
        }
    var fwdSuperscriptXSize: Short
        get() = memberAt<ShortVar>(92L).value
        set(value) {
            memberAt<ShortVar>(92L).value = value
        }
    var fwdSuperscriptYSize: Short
        get() = memberAt<ShortVar>(94L).value
        set(value) {
            memberAt<ShortVar>(94L).value = value
        }
    var fwdSuperscriptXOffset: Short
        get() = memberAt<ShortVar>(96L).value
        set(value) {
            memberAt<ShortVar>(96L).value = value
        }
    var fwdSuperscriptYOffset: Short
        get() = memberAt<ShortVar>(98L).value
        set(value) {
            memberAt<ShortVar>(98L).value = value
        }
    var fwdUnderscoreSize: Short
        get() = memberAt<ShortVar>(100L).value
        set(value) {
            memberAt<ShortVar>(100L).value = value
        }
    var fwdUnderscorePosition: Short
        get() = memberAt<ShortVar>(102L).value
        set(value) {
            memberAt<ShortVar>(102L).value = value
        }
    var fwdStrikeoutSize: Short
        get() = memberAt<ShortVar>(104L).value
        set(value) {
            memberAt<ShortVar>(104L).value = value
        }
    var fwdStrikeoutPosition: Short
        get() = memberAt<ShortVar>(106L).value
        set(value) {
            memberAt<ShortVar>(106L).value = value
        }
    var chFirstChar: UByte
        get() = memberAt<UByteVar>(108L).value
        set(value) {
            memberAt<UByteVar>(108L).value = value
        }
    var chLastChar: UByte
        get() = memberAt<UByteVar>(109L).value
        set(value) {
            memberAt<UByteVar>(109L).value = value
        }
    var chDefaultChar: UByte
        get() = memberAt<UByteVar>(110L).value
        set(value) {
            memberAt<UByteVar>(110L).value = value
        }
    var chBreakChar: UByte
        get() = memberAt<UByteVar>(111L).value
        set(value) {
            memberAt<UByteVar>(111L).value = value
        }
    var wcFirstChar: UShort
        get() = memberAt<UShortVar>(112L).value
        set(value) {
            memberAt<UShortVar>(112L).value = value
        }
    var wcLastChar: UShort
        get() = memberAt<UShortVar>(114L).value
        set(value) {
            memberAt<UShortVar>(114L).value = value
        }
    var wcDefaultChar: UShort
        get() = memberAt<UShortVar>(116L).value
        set(value) {
            memberAt<UShortVar>(116L).value = value
        }
    var wcBreakChar: UShort
        get() = memberAt<UShortVar>(118L).value
        set(value) {
            memberAt<UShortVar>(118L).value = value
        }
    val ptlBaseline: platform.windows.POINTL get() = memberAt(120L)
    val ptlAspect: platform.windows.POINTL get() = memberAt(128L)
    val ptlCaret: platform.windows.POINTL get() = memberAt(136L)
    val rclFontBox: platform.windows.RECTL get() = memberAt(144L)
    val achVendId: CPointer<UByteVar> get() = arrayMemberAt(160L)
    var cKerningPairs: UInt
        get() = memberAt<UIntVar>(164L).value
        set(value) {
            memberAt<UIntVar>(164L).value = value
        }
    var ulPanoseCulture: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    val panose: windows.win32.graphics.gdi.PANOSE get() = memberAt(172L)
    var Align: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
}

class INDIRECT_DISPLAY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val DisplayAdapterLuid: platform.windows.LUID get() = memberAt(0L)
    var Flags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NumMonitors: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DisplayAdapterTargetBase: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DriverVersionMajor: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var DriverVersionMinor: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

private fun abiIViewHelper_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt())

private fun abiIViewHelper_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIViewHelper_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIViewHelper_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIViewHelper_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIViewHelper_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IViewHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetConnectedIDs(wszAdaptorName: CPointer<*>?, pulCount: CPointer<*>?, pulID: CPointer<*>?, ulFlags: UInt): Int = checkHresult(abiIViewHelper_3(ptr, wszAdaptorName, pulCount, pulID, ulFlags))
    fun GetConnectedIDs(wszAdaptorName: CValuesRef<*>?, pulCount: CValuesRef<*>?, pulID: CValuesRef<*>?, ulFlags: UInt): Int = memScoped { GetConnectedIDs(wszAdaptorName?.getPointer(this), pulCount?.getPointer(this), pulID?.getPointer(this), ulFlags) }
    fun GetActiveTopology(wszAdaptorName: CPointer<*>?, ulSourceID: UInt, pulCount: CPointer<*>?, pulTargetID: CPointer<*>?): Int = checkHresult(abiIViewHelper_4(ptr, wszAdaptorName, ulSourceID, pulCount, pulTargetID))
    fun GetActiveTopology(wszAdaptorName: CValuesRef<*>?, ulSourceID: UInt, pulCount: CValuesRef<*>?, pulTargetID: CValuesRef<*>?): Int = memScoped { GetActiveTopology(wszAdaptorName?.getPointer(this), ulSourceID, pulCount?.getPointer(this), pulTargetID?.getPointer(this)) }
    fun SetActiveTopology(wszAdaptorName: CPointer<*>?, ulSourceID: UInt, ulCount: UInt, pulTargetID: CPointer<*>?): Int = checkHresult(abiIViewHelper_5(ptr, wszAdaptorName, ulSourceID, ulCount, pulTargetID))
    fun SetActiveTopology(wszAdaptorName: CValuesRef<*>?, ulSourceID: UInt, ulCount: UInt, pulTargetID: CValuesRef<*>?): Int = memScoped { SetActiveTopology(wszAdaptorName?.getPointer(this), ulSourceID, ulCount, pulTargetID?.getPointer(this)) }
    fun Commit(): Int = checkHresult(abiIViewHelper_6(ptr))
    fun SetConfiguration(pIStream: CPointer<*>?, pulStatus: CPointer<*>?): Int = checkHresult(abiIViewHelper_7(ptr, pIStream, pulStatus))
    fun SetConfiguration(pIStream: CValuesRef<*>?, pulStatus: CValuesRef<*>?): Int = memScoped { SetConfiguration(pIStream?.getPointer(this), pulStatus?.getPointer(this)) }
    fun GetProceedOnNewConfiguration(): Int = checkHresult(abiIViewHelper_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe85ccef5u, 0xaaaau, 0x47f0u, 0xb5e361f7aecdc4c1uL)
    }
}

interface IViewHelperImpl {
    fun GetConnectedIDs(wszAdaptorName: COpaquePointer?, pulCount: COpaquePointer?, pulID: COpaquePointer?, ulFlags: UInt): Int
    fun GetActiveTopology(wszAdaptorName: COpaquePointer?, ulSourceID: UInt, pulCount: COpaquePointer?, pulTargetID: COpaquePointer?): Int
    fun SetActiveTopology(wszAdaptorName: COpaquePointer?, ulSourceID: UInt, ulCount: UInt, pulTargetID: COpaquePointer?): Int
    fun Commit(): Int
    fun SetConfiguration(pIStream: COpaquePointer?, pulStatus: COpaquePointer?): Int
    fun GetProceedOnNewConfiguration(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe85ccef5u, 0xaaaau, 0x47f0u, 0xb5e361f7aecdc4c1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe85ccef5u, 0xaaaau, 0x47f0u, 0xb5e361f7aecdc4c1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IViewHelperImpl).GetConnectedIDs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IViewHelperImpl).GetActiveTopology(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IViewHelperImpl).SetActiveTopology(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IViewHelperImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IViewHelperImpl).SetConfiguration(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IViewHelperImpl).GetProceedOnNewConfiguration() } },
            ))
        }
    }
}

class LIGATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var culSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pwsz: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var chglyph: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val ahglyph: CPointer<UIntVar> get() = arrayMemberAt(20L)
}

class LINEATTRS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var fl: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iJoin: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var iEndCap: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val elWidth: FLOAT_LONG get() = memberAt(12L)
    var eMiterLimit: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var cstyle: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var pstyle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val elStyleState: FLOAT_LONG get() = memberAt(32L)
}

typealias MC_COLOR_TEMPERATURE = Int

const val MC_COLOR_TEMPERATURE_UNKNOWN: Int = 0

const val MC_COLOR_TEMPERATURE_4000K: Int = 1

const val MC_COLOR_TEMPERATURE_5000K: Int = 2

const val MC_COLOR_TEMPERATURE_6500K: Int = 3

const val MC_COLOR_TEMPERATURE_7500K: Int = 4

const val MC_COLOR_TEMPERATURE_8200K: Int = 5

const val MC_COLOR_TEMPERATURE_9300K: Int = 6

const val MC_COLOR_TEMPERATURE_10000K: Int = 7

const val MC_COLOR_TEMPERATURE_11500K: Int = 8

typealias MC_DISPLAY_TECHNOLOGY_TYPE = Int

const val MC_SHADOW_MASK_CATHODE_RAY_TUBE: Int = 0

const val MC_APERTURE_GRILL_CATHODE_RAY_TUBE: Int = 1

const val MC_THIN_FILM_TRANSISTOR: Int = 2

const val MC_LIQUID_CRYSTAL_ON_SILICON: Int = 3

const val MC_PLASMA: Int = 4

const val MC_ORGANIC_LIGHT_EMITTING_DIODE: Int = 5

const val MC_ELECTROLUMINESCENT: Int = 6

const val MC_MICROELECTROMECHANICAL: Int = 7

const val MC_FIELD_EMISSION_DEVICE: Int = 8

typealias MC_DRIVE_TYPE = Int

const val MC_RED_DRIVE: Int = 0

const val MC_GREEN_DRIVE: Int = 1

const val MC_BLUE_DRIVE: Int = 2

typealias MC_GAIN_TYPE = Int

const val MC_RED_GAIN: Int = 0

const val MC_GREEN_GAIN: Int = 1

const val MC_BLUE_GAIN: Int = 2

typealias MC_POSITION_TYPE = Int

const val MC_HORIZONTAL_POSITION: Int = 0

const val MC_VERTICAL_POSITION: Int = 1

typealias MC_SIZE_TYPE = Int

const val MC_WIDTH: Int = 0

const val MC_HEIGHT: Int = 1

class MC_TIMING_REPORT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(9, 1)

    var dwHorizontalFrequencyInHZ: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVerticalFrequencyInHZ: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var bTimingStatusByte: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
}

typealias MC_VCP_CODE_TYPE = Int

const val MC_MOMENTARY: Int = 0

const val MC_SET_PARAMETER: Int = 1

class MIPI_DSI_CAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 2)

    var DSITypeMajor: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var DSITypeMinor: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var SpecVersionMajor: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var SpecVersionMinor: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var SpecVersionPatch: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var TargetMaximumReturnPacketSize: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var ResultCodeFlags: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var ResultCodeStatus: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var Revision: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    var Level: UByte
        get() = memberAt<UByteVar>(11L).value
        set(value) {
            memberAt<UByteVar>(11L).value = value
        }
    var DeviceClassHi: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var DeviceClassLo: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var ManufacturerHi: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var ManufacturerLo: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var ProductHi: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var ProductLo: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var LengthHi: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var LengthLo: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
}

class MIPI_DSI_PACKET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 2)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var DataId: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 1)

            var Data0: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var Data1: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var LongWriteWordCount: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(2L)
    var EccFiller: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    val Payload: CPointer<UByteVar> get() = arrayMemberAt(5L)
}

class MIPI_DSI_RESET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var Results: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class MIPI_DSI_TRANSMISSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var _bitfield: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var TotalBufferSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PacketCount: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var FailedPacket: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(6L)
    var ReadWordCount: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var FinalCommandExtraPayload: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var MipiErrors: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var HostErrors: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    val Packets: CPointer<MIPI_DSI_PACKET> get() = arrayMemberAt(16L)
}

typealias ORIENTATION_PREFERENCE = Int

const val ORIENTATION_PREFERENCE_NONE: Int = 0

const val ORIENTATION_PREFERENCE_LANDSCAPE: Int = 1

const val ORIENTATION_PREFERENCE_PORTRAIT: Int = 2

const val ORIENTATION_PREFERENCE_LANDSCAPE_FLIPPED: Int = 4

const val ORIENTATION_PREFERENCE_PORTRAIT_FLIPPED: Int = 8

typealias OUTPUT_COLOR_ENCODING = Int

const val OUTPUT_COLOR_ENCODING_RGB: Int = 0

const val OUTPUT_COLOR_ENCODING_YCBCR444: Int = 1

const val OUTPUT_COLOR_ENCODING_YCBCR422: Int = 2

const val OUTPUT_COLOR_ENCODING_YCBCR420: Int = 3

const val OUTPUT_COLOR_ENCODING_INTENSITY: Int = 4

typealias OUTPUT_WIRE_COLOR_SPACE_TYPE = Int

const val OUTPUT_WIRE_COLOR_SPACE_G22_P709: Int = 0

const val OUTPUT_WIRE_COLOR_SPACE_RESERVED: Int = 4

const val OUTPUT_WIRE_COLOR_SPACE_G2084_P2020: Int = 12

const val OUTPUT_WIRE_COLOR_SPACE_G22_P709_WCG: Int = 30

const val OUTPUT_WIRE_COLOR_SPACE_G22_P2020: Int = 31

const val OUTPUT_WIRE_COLOR_SPACE_G2084_P2020_HDR10PLUS: Int = 32

const val OUTPUT_WIRE_COLOR_SPACE_G2084_P2020_DVLL: Int = 33

class OUTPUT_WIRE_FORMAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ColorEncoding: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var BitsPerPixel: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PALOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ulReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class PANEL_BRIGHTNESS_SENSOR_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var Value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var AlsReading: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    val ChromaticityCoordinate: CHROMATICITY_COORDINATE get() = memberAt(8L)
    var ColorTemperature: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
}

class PANEL_GET_BACKLIGHT_REDUCTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1540, 2)

    var BacklightUsersetting: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var BacklightEffective: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val GammaRamp: BACKLIGHT_REDUCTION_GAMMA_RAMP get() = memberAt(4L)
}

class PANEL_GET_BRIGHTNESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var CurrentInMillinits: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var TargetInMillinits: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
        }

        var Level: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class PANEL_QUERY_BRIGHTNESS_CAPS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var Value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class PANEL_QUERY_BRIGHTNESS_RANGES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(208, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(204, 4)

        val BrightnessLevel: BRIGHTNESS_LEVEL get() = memberAt(0L)
        val NitRanges: BRIGHTNESS_NIT_RANGES get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class PANEL_SET_BACKLIGHT_OPTIMIZATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Level: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class PANEL_SET_BRIGHTNESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(28, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(28, 4)

            var Millinits: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var TransitionTimeInMs: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            val SensorData: PANEL_BRIGHTNESS_SENSOR_DATA get() = memberAt(8L)
        }

        var Level: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var Version: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class PANEL_SET_BRIGHTNESS_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var Value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

class PATHDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var count: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pptfx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PATHOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var fl: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cCurves: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PERBANDINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var bRepeatThisBand: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val szlBand: platform.windows.SIZE get() = memberAt(4L)
    var ulHorzRes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulVertRes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PHYSICAL_MONITOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 1)

    var hPhysicalMonitor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val szPhysicalMonitorDescription: CPointer<UShortVar> get() = arrayMemberAt(8L)
}

class POINTE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var x: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var y: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

class POINTFIX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var x: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var y: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class POINTQF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var x: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var y: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

typealias QUERY_DISPLAY_CONFIG_FLAGS = UInt

const val QDC_ALL_PATHS: UInt = 0x1u

const val QDC_ONLY_ACTIVE_PATHS: UInt = 0x2u

const val QDC_DATABASE_CURRENT: UInt = 0x4u

const val QDC_VIRTUAL_MODE_AWARE: UInt = 0x10u

const val QDC_INCLUDE_HMD: UInt = 0x20u

const val QDC_VIRTUAL_REFRESH_RATE_AWARE: UInt = 0x40u

class RECTFX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var xLeft: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var yTop: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var xRight: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var yBottom: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class RUN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var iStart: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var iStop: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class SET_ACTIVE_COLOR_PROFILE_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    val ColorProfileName: CPointer<UShortVar> get() = arrayMemberAt(0L)
}

typealias SET_DISPLAY_CONFIG_FLAGS = UInt

const val SDC_USE_DATABASE_CURRENT: UInt = 0xfu

const val SDC_TOPOLOGY_INTERNAL: UInt = 0x1u

const val SDC_TOPOLOGY_CLONE: UInt = 0x2u

const val SDC_TOPOLOGY_EXTEND: UInt = 0x4u

const val SDC_TOPOLOGY_EXTERNAL: UInt = 0x8u

const val SDC_TOPOLOGY_SUPPLIED: UInt = 0x10u

const val SDC_USE_SUPPLIED_DISPLAY_CONFIG: UInt = 0x20u

const val SDC_VALIDATE: UInt = 0x40u

const val SDC_APPLY: UInt = 0x80u

const val SDC_NO_OPTIMIZATION: UInt = 0x100u

const val SDC_SAVE_TO_DATABASE: UInt = 0x200u

const val SDC_ALLOW_CHANGES: UInt = 0x400u

const val SDC_PATH_PERSIST_IF_REQUIRED: UInt = 0x800u

const val SDC_FORCE_MODE_ENUMERATION: UInt = 0x1000u

const val SDC_ALLOW_PATH_ORDER_CHANGES: UInt = 0x2000u

const val SDC_VIRTUAL_MODE_AWARE: UInt = 0x8000u

const val SDC_VIRTUAL_REFRESH_RATE_AWARE: UInt = 0x20000u

class STROBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cGlyphs: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flAccel: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulCharInc: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val rclBkGround: platform.windows.RECTL get() = memberAt(12L)
    var pgp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pwszOrg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class SURFOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var dhsurf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hsurf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dhpdev: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hdev: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val sizlBitmap: platform.windows.SIZE get() = memberAt(32L)
    var cjBits: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var pvBits: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pvScan0: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lDelta: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var iUniq: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var iBitmapFormat: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var iType: UShort
        get() = memberAt<UShortVar>(76L).value
        set(value) {
            memberAt<UShortVar>(76L).value = value
        }
    var fjBitmap: UShort
        get() = memberAt<UShortVar>(78L).value
        set(value) {
            memberAt<UShortVar>(78L).value = value
        }
}

class Sources(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var sourceId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var numTargets: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val aTargets: CPointer<UIntVar> get() = arrayMemberAt(8L)
}

class TYPE1_FONT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hPFM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hPFB: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ulIdentifier: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class VGA_CHAR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var Char: Byte
        get() = memberAt<ByteVar>(0L).value
        set(value) {
            memberAt<ByteVar>(0L).value = value
        }
    var Attributes: Byte
        get() = memberAt<ByteVar>(1L).value
        set(value) {
            memberAt<ByteVar>(1L).value = value
        }
}

class VIDEOPARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(356, 4)

    val Guid: GUID get() = memberAt(0L)
    var dwOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwCommand: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwMode: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwTVStandard: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwAvailableModes: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwAvailableTVStandard: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwFlickerFilter: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwOverScanX: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwOverScanY: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwMaxUnscaledX: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwMaxUnscaledY: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var dwPositionX: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var dwPositionY: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var dwBrightness: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var dwContrast: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var dwCPType: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var dwCPCommand: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var dwCPStandard: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var dwCPKey: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var bCP_APSTriggerBits: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    val bOEMCopyProtection: CPointer<UByteVar> get() = arrayMemberAt(100L)
}

class VIDEO_BANK_SELECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var BankingFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var BankingType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var PlanarHCBankingType: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var BitmapWidthInBytes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var BitmapSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Granularity: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var PlanarHCGranularity: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var CodeOffset: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var PlanarHCBankCodeOffset: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var PlanarHCEnableCodeOffset: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var PlanarHCDisableCodeOffset: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

typealias VIDEO_BANK_TYPE = Int

const val VideoNotBanked: Int = 0

const val VideoBanked1RW: Int = 1

const val VideoBanked1R1W: Int = 2

const val VideoBanked2RW: Int = 3

const val NumVideoBankTypes: Int = 4

class VIDEO_BRIGHTNESS_POLICY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 1)

        var BatteryLevel: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var Brightness: UByte
            get() = memberAt<UByteVar>(1L).value
            set(value) {
                memberAt<UByteVar>(1L).value = value
            }
    }

    var DefaultToBiosPolicy: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var LevelCount: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Level: CPointer<_Anonymous_e__Struct> get() = arrayMemberAt(2L)
}

class VIDEO_CLUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        val RgbArray: VIDEO_CLUTDATA get() = memberAt(0L)
        var RgbLong: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var NumEntries: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var FirstEntry: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val LookupTable: CPointer<_Anonymous_e__Union> get() = arrayMemberAt(4L)
}

class VIDEO_CLUTDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var Red: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Green: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Blue: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Unused: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
}

class VIDEO_COLOR_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var AttributeFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var RedPhosphoreDecay: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var GreenPhosphoreDecay: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var BluePhosphoreDecay: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var WhiteChromaticity_x: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var WhiteChromaticity_y: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var WhiteChromaticity_Y: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var RedChromaticity_x: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var RedChromaticity_y: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var GreenChromaticity_x: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var GreenChromaticity_y: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var BlueChromaticity_x: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var BlueChromaticity_y: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var WhiteGamma: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var RedGamma: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var GreenGamma: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var BlueGamma: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
}

class VIDEO_COLOR_LUT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var LutDataFormat: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val LutData: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class VIDEO_CURSOR_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var Width: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Height: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Column: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
    var Row: Short
        get() = memberAt<ShortVar>(6L).value
        set(value) {
            memberAt<ShortVar>(6L).value = value
        }
    var Rate: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var Enable: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class VIDEO_CURSOR_POSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Column: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var Row: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
}

class VIDEO_DEVICE_SESSION_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var bEnable: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var bSuccess: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class VIDEO_HARDWARE_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var StateHeader: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var StateLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class VIDEO_HARDWARE_STATE_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(168, 8)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val PortValue: CPointer<UByteVar> get() = arrayMemberAt(4L)
    var AttribIndexDataState: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var BasicSequencerOffset: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var BasicCrtContOffset: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var BasicGraphContOffset: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var BasicAttribContOffset: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var BasicDacOffset: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var BasicLatchesOffset: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var ExtendedSequencerOffset: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var ExtendedCrtContOffset: UInt
        get() = memberAt<UIntVar>(84L).value
        set(value) {
            memberAt<UIntVar>(84L).value = value
        }
    var ExtendedGraphContOffset: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var ExtendedAttribContOffset: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var ExtendedDacOffset: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var ExtendedValidatorStateOffset: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    var ExtendedMiscDataOffset: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var PlaneLength: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var Plane1Offset: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var Plane2Offset: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var Plane3Offset: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var Plane4Offset: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var VGAStateFlags: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var DIBOffset: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var DIBBitsPerPixel: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var DIBXResolution: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var DIBYResolution: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var DIBXlatOffset: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var DIBXlatLength: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var VesaInfoOffset: UInt
        get() = memberAt<UIntVar>(156L).value
        set(value) {
            memberAt<UIntVar>(156L).value = value
        }
    var FrameBufferData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
}

class VIDEO_LOAD_FONT_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var WidthInPixels: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var HeightInPixels: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var FontSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Font: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class VIDEO_LUT_RGB256WORDS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1536, 2)

    val Red: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Green: CPointer<UShortVar> get() = arrayMemberAt(512L)
    val Blue: CPointer<UShortVar> get() = arrayMemberAt(1024L)
}

class VIDEO_MEMORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var RequestedVirtualAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class VIDEO_MEMORY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var VideoRamBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var VideoRamLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var FrameBufferBase: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var FrameBufferLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class VIDEO_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var RequestedMode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class VIDEO_MODE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ModeIndex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var VisScreenWidth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var VisScreenHeight: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ScreenStride: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var NumberOfPlanes: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var BitsPerPlane: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Frequency: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var XMillimeter: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var YMillimeter: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var NumberRedBits: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var NumberGreenBits: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var NumberBlueBits: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var RedMask: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var GreenMask: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var BlueMask: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var AttributeFlags: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var VideoMemoryBitmapWidth: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var VideoMemoryBitmapHeight: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var DriverSpecificAttributeFlags: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

class VIDEO_MONITOR_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var DescriptorSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Descriptor: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class VIDEO_NUM_MODES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var NumModes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ModeInformationLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class VIDEO_PALETTE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var NumEntries: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var FirstEntry: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Colors: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class VIDEO_PERFORMANCE_COUNTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(600, 8)

    val NbOfAllocationEvicted: CPointer<ULongVar> get() = arrayMemberAt(0L)
    val NbOfAllocationMarked: CPointer<ULongVar> get() = arrayMemberAt(80L)
    val NbOfAllocationRestored: CPointer<ULongVar> get() = arrayMemberAt(160L)
    val KBytesEvicted: CPointer<ULongVar> get() = arrayMemberAt(240L)
    val KBytesMarked: CPointer<ULongVar> get() = arrayMemberAt(320L)
    val KBytesRestored: CPointer<ULongVar> get() = arrayMemberAt(400L)
    var NbProcessCommited: ULong
        get() = memberAt<ULongVar>(480L).value
        set(value) {
            memberAt<ULongVar>(480L).value = value
        }
    var NbAllocationCommited: ULong
        get() = memberAt<ULongVar>(488L).value
        set(value) {
            memberAt<ULongVar>(488L).value = value
        }
    var NbAllocationMarked: ULong
        get() = memberAt<ULongVar>(496L).value
        set(value) {
            memberAt<ULongVar>(496L).value = value
        }
    var KBytesAllocated: ULong
        get() = memberAt<ULongVar>(504L).value
        set(value) {
            memberAt<ULongVar>(504L).value = value
        }
    var KBytesAvailable: ULong
        get() = memberAt<ULongVar>(512L).value
        set(value) {
            memberAt<ULongVar>(512L).value = value
        }
    var KBytesCurMarked: ULong
        get() = memberAt<ULongVar>(520L).value
        set(value) {
            memberAt<ULongVar>(520L).value = value
        }
    var Reference: ULong
        get() = memberAt<ULongVar>(528L).value
        set(value) {
            memberAt<ULongVar>(528L).value = value
        }
    var Unreference: ULong
        get() = memberAt<ULongVar>(536L).value
        set(value) {
            memberAt<ULongVar>(536L).value = value
        }
    var TrueReference: ULong
        get() = memberAt<ULongVar>(544L).value
        set(value) {
            memberAt<ULongVar>(544L).value = value
        }
    var NbOfPageIn: ULong
        get() = memberAt<ULongVar>(552L).value
        set(value) {
            memberAt<ULongVar>(552L).value = value
        }
    var KBytesPageIn: ULong
        get() = memberAt<ULongVar>(560L).value
        set(value) {
            memberAt<ULongVar>(560L).value = value
        }
    var NbOfPageOut: ULong
        get() = memberAt<ULongVar>(568L).value
        set(value) {
            memberAt<ULongVar>(568L).value = value
        }
    var KBytesPageOut: ULong
        get() = memberAt<ULongVar>(576L).value
        set(value) {
            memberAt<ULongVar>(576L).value = value
        }
    var NbOfRotateOut: ULong
        get() = memberAt<ULongVar>(584L).value
        set(value) {
            memberAt<ULongVar>(584L).value = value
        }
    var KBytesRotateOut: ULong
        get() = memberAt<ULongVar>(592L).value
        set(value) {
            memberAt<ULongVar>(592L).value = value
        }
}

class VIDEO_POINTER_ATTRIBUTES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Width: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Height: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var WidthInBytes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Enable: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var Column: Short
        get() = memberAt<ShortVar>(20L).value
        set(value) {
            memberAt<ShortVar>(20L).value = value
        }
    var Row: Short
        get() = memberAt<ShortVar>(22L).value
        set(value) {
            memberAt<ShortVar>(22L).value = value
        }
    val Pixels: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class VIDEO_POINTER_CAPABILITIES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MaxWidth: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var MaxHeight: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var HWPtrBitmapStart: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HWPtrBitmapEnd: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class VIDEO_POINTER_POSITION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Column: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var Row: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
}

class VIDEO_POWER_MANAGEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Length: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var DPMSVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PowerState: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias VIDEO_POWER_STATE = Int

const val VideoPowerUnspecified: Int = 0

const val VideoPowerOn: Int = 1

const val VideoPowerStandBy: Int = 2

const val VideoPowerSuspend: Int = 3

const val VideoPowerOff: Int = 4

const val VideoPowerHibernate: Int = 5

const val VideoPowerShutdown: Int = 6

const val VideoPowerMaximum: Int = 7

class VIDEO_PUBLIC_ACCESS_RANGES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var InIoSpace: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var MappedInIoSpace: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var VirtualAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class VIDEO_QUERY_PERFORMANCE_COUNTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var BufferSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class VIDEO_REGISTER_VDM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MinimumStateSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class VIDEO_SHARE_MEMORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ProcessHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ViewOffset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ViewSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var RequestedVirtualAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class VIDEO_SHARE_MEMORY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SharedViewOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SharedViewSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var VirtualAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class VIDEO_VDM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var ProcessHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class VIDEO_WIN32K_CALLBACKS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var PhysDisp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Callout: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var bACPI: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pPhysDeviceObject: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var DualviewFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class VIDEO_WIN32K_CALLBACKS_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var CalloutType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PhysDisp: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Param: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var Status: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var LockUserSession: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var IsPostDevice: UByte
        get() = memberAt<UByteVar>(29L).value
        set(value) {
            memberAt<UByteVar>(29L).value = value
        }
    var SurpriseRemoval: UByte
        get() = memberAt<UByteVar>(30L).value
        set(value) {
            memberAt<UByteVar>(30L).value = value
        }
    var WaitForQueueReady: UByte
        get() = memberAt<UByteVar>(31L).value
        set(value) {
            memberAt<UByteVar>(31L).value = value
        }
}

typealias VIDEO_WIN32K_CALLBACKS_PARAMS_TYPE = Int

const val VideoPowerNotifyCallout: Int = 1

const val VideoEnumChildPdoNotifyCallout: Int = 3

const val VideoFindAdapterCallout: Int = 4

const val VideoPnpNotifyCallout: Int = 7

const val VideoDxgkDisplaySwitchCallout: Int = 8

const val VideoDxgkFindAdapterTdrCallout: Int = 10

const val VideoDxgkHardwareProtectionTeardown: Int = 11

const val VideoRepaintDesktop: Int = 12

const val VideoUpdateCursor: Int = 13

const val VideoDisableMultiPlaneOverlay: Int = 14

const val VideoDesktopDuplicationChange: Int = 15

const val VideoBlackScreenDiagnostics: Int = 16

const val VideoForceCompositionRender: Int = 17

class WCRUN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var wcLow: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var cGlyphs: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var phg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WNDOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val coClient: CLIPOBJ get() = memberAt(0L)
    var pvConsumer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val rclClient: platform.windows.RECTL get() = memberAt(32L)
    var psoOwner: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class XFORML(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var eM11: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var eM12: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var eM21: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var eM22: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var eDx: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var eDy: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

class XFORMOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ulReserved: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class XLATEOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var iUniq: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flXlate: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var iSrcType: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var iDstType: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var cEntries: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pulXlate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

