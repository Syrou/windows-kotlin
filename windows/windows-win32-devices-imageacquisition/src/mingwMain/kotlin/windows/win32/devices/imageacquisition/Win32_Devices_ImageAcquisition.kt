@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.imageacquisition

import kotlinx.cinterop.*
import windows.runtime.*

const val WIA_DIP_DEV_ID: UInt = 0x2u

const val WIA_DIP_DEV_ID_STR: String = "Unique Device ID"

const val WIA_DIP_VEND_DESC: UInt = 0x3u

const val WIA_DIP_VEND_DESC_STR: String = "Manufacturer"

const val WIA_DIP_DEV_DESC: UInt = 0x4u

const val WIA_DIP_DEV_DESC_STR: String = "Description"

const val WIA_DIP_DEV_TYPE: UInt = 0x5u

const val WIA_DIP_DEV_TYPE_STR: String = "Type"

const val WIA_DIP_PORT_NAME: UInt = 0x6u

const val WIA_DIP_PORT_NAME_STR: String = "Port"

const val WIA_DIP_DEV_NAME: UInt = 0x7u

const val WIA_DIP_DEV_NAME_STR: String = "Name"

const val WIA_DIP_SERVER_NAME: UInt = 0x8u

const val WIA_DIP_SERVER_NAME_STR: String = "Server"

const val WIA_DIP_REMOTE_DEV_ID: UInt = 0x9u

const val WIA_DIP_REMOTE_DEV_ID_STR: String = "Remote Device ID"

const val WIA_DIP_UI_CLSID: UInt = 0xau

const val WIA_DIP_UI_CLSID_STR: String = "UI Class ID"

const val WIA_DIP_HW_CONFIG: UInt = 0xbu

const val WIA_DIP_HW_CONFIG_STR: String = "Hardware Configuration"

const val WIA_DIP_BAUDRATE: UInt = 0xcu

const val WIA_DIP_BAUDRATE_STR: String = "BaudRate"

const val WIA_DIP_STI_GEN_CAPABILITIES: UInt = 0xdu

const val WIA_DIP_STI_GEN_CAPABILITIES_STR: String = "STI Generic Capabilities"

const val WIA_DIP_WIA_VERSION: UInt = 0xeu

const val WIA_DIP_WIA_VERSION_STR: String = "WIA Version"

const val WIA_DIP_DRIVER_VERSION: UInt = 0xfu

const val WIA_DIP_DRIVER_VERSION_STR: String = "Driver Version"

const val WIA_DIP_PNP_ID: UInt = 0x10u

const val WIA_DIP_PNP_ID_STR: String = "PnP ID String"

const val WIA_DIP_STI_DRIVER_VERSION: UInt = 0x11u

const val WIA_DIP_STI_DRIVER_VERSION_STR: String = "STI Driver Version"

const val WIA_DPA_FIRMWARE_VERSION: UInt = 0x402u

const val WIA_DPA_FIRMWARE_VERSION_STR: String = "Firmware Version"

const val WIA_DPA_CONNECT_STATUS: UInt = 0x403u

const val WIA_DPA_CONNECT_STATUS_STR: String = "Connect Status"

const val WIA_DPA_DEVICE_TIME: UInt = 0x404u

const val WIA_DPA_DEVICE_TIME_STR: String = "Device Time"

const val WIA_DPC_PICTURES_TAKEN: UInt = 0x802u

const val WIA_DPC_PICTURES_TAKEN_STR: String = "Pictures Taken"

const val WIA_DPC_PICTURES_REMAINING: UInt = 0x803u

const val WIA_DPC_PICTURES_REMAINING_STR: String = "Pictures Remaining"

const val WIA_DPC_EXPOSURE_MODE: UInt = 0x804u

const val WIA_DPC_EXPOSURE_MODE_STR: String = "Exposure Mode"

const val WIA_DPC_EXPOSURE_COMP: UInt = 0x805u

const val WIA_DPC_EXPOSURE_COMP_STR: String = "Exposure Compensation"

const val WIA_DPC_EXPOSURE_TIME: UInt = 0x806u

const val WIA_DPC_EXPOSURE_TIME_STR: String = "Exposure Time"

const val WIA_DPC_FNUMBER: UInt = 0x807u

const val WIA_DPC_FNUMBER_STR: String = "F Number"

const val WIA_DPC_FLASH_MODE: UInt = 0x808u

const val WIA_DPC_FLASH_MODE_STR: String = "Flash Mode"

const val WIA_DPC_FOCUS_MODE: UInt = 0x809u

const val WIA_DPC_FOCUS_MODE_STR: String = "Focus Mode"

const val WIA_DPC_FOCUS_MANUAL_DIST: UInt = 0x80au

const val WIA_DPC_FOCUS_MANUAL_DIST_STR: String = "Focus Manual Dist"

const val WIA_DPC_ZOOM_POSITION: UInt = 0x80bu

const val WIA_DPC_ZOOM_POSITION_STR: String = "Zoom Position"

const val WIA_DPC_PAN_POSITION: UInt = 0x80cu

const val WIA_DPC_PAN_POSITION_STR: String = "Pan Position"

const val WIA_DPC_TILT_POSITION: UInt = 0x80du

const val WIA_DPC_TILT_POSITION_STR: String = "Tilt Position"

const val WIA_DPC_TIMER_MODE: UInt = 0x80eu

const val WIA_DPC_TIMER_MODE_STR: String = "Timer Mode"

const val WIA_DPC_TIMER_VALUE: UInt = 0x80fu

const val WIA_DPC_TIMER_VALUE_STR: String = "Timer Value"

const val WIA_DPC_POWER_MODE: UInt = 0x810u

const val WIA_DPC_POWER_MODE_STR: String = "Power Mode"

const val WIA_DPC_BATTERY_STATUS: UInt = 0x811u

const val WIA_DPC_BATTERY_STATUS_STR: String = "Battery Status"

const val WIA_DPC_THUMB_WIDTH: UInt = 0x812u

const val WIA_DPC_THUMB_WIDTH_STR: String = "Thumbnail Width"

const val WIA_DPC_THUMB_HEIGHT: UInt = 0x813u

const val WIA_DPC_THUMB_HEIGHT_STR: String = "Thumbnail Height"

const val WIA_DPC_PICT_WIDTH: UInt = 0x814u

const val WIA_DPC_PICT_WIDTH_STR: String = "Picture Width"

const val WIA_DPC_PICT_HEIGHT: UInt = 0x815u

const val WIA_DPC_PICT_HEIGHT_STR: String = "Picture Height"

const val WIA_DPC_DIMENSION: UInt = 0x816u

const val WIA_DPC_DIMENSION_STR: String = "Dimension"

const val WIA_DPC_COMPRESSION_SETTING: UInt = 0x817u

const val WIA_DPC_COMPRESSION_SETTING_STR: String = "Compression Setting"

const val WIA_DPC_FOCUS_METERING: UInt = 0x818u

const val WIA_DPC_FOCUS_METERING_STR: String = "Focus Metering Mode"

const val WIA_DPC_TIMELAPSE_INTERVAL: UInt = 0x819u

const val WIA_DPC_TIMELAPSE_INTERVAL_STR: String = "Timelapse Interval"

const val WIA_DPC_TIMELAPSE_NUMBER: UInt = 0x81au

const val WIA_DPC_TIMELAPSE_NUMBER_STR: String = "Timelapse Number"

const val WIA_DPC_BURST_INTERVAL: UInt = 0x81bu

const val WIA_DPC_BURST_INTERVAL_STR: String = "Burst Interval"

const val WIA_DPC_BURST_NUMBER: UInt = 0x81cu

const val WIA_DPC_BURST_NUMBER_STR: String = "Burst Number"

const val WIA_DPC_EFFECT_MODE: UInt = 0x81du

const val WIA_DPC_EFFECT_MODE_STR: String = "Effect Mode"

const val WIA_DPC_DIGITAL_ZOOM: UInt = 0x81eu

const val WIA_DPC_DIGITAL_ZOOM_STR: String = "Digital Zoom"

const val WIA_DPC_SHARPNESS: UInt = 0x81fu

const val WIA_DPC_SHARPNESS_STR: String = "Sharpness"

const val WIA_DPC_CONTRAST: UInt = 0x820u

const val WIA_DPC_CONTRAST_STR: String = "Contrast"

const val WIA_DPC_CAPTURE_MODE: UInt = 0x821u

const val WIA_DPC_CAPTURE_MODE_STR: String = "Capture Mode"

const val WIA_DPC_CAPTURE_DELAY: UInt = 0x822u

const val WIA_DPC_CAPTURE_DELAY_STR: String = "Capture Delay"

const val WIA_DPC_EXPOSURE_INDEX: UInt = 0x823u

const val WIA_DPC_EXPOSURE_INDEX_STR: String = "Exposure Index"

const val WIA_DPC_EXPOSURE_METERING_MODE: UInt = 0x824u

const val WIA_DPC_EXPOSURE_METERING_MODE_STR: String = "Exposure Metering Mode"

const val WIA_DPC_FOCUS_METERING_MODE: UInt = 0x825u

const val WIA_DPC_FOCUS_METERING_MODE_STR: String = "Focus Metering Mode"

const val WIA_DPC_FOCUS_DISTANCE: UInt = 0x826u

const val WIA_DPC_FOCUS_DISTANCE_STR: String = "Focus Distance"

const val WIA_DPC_FOCAL_LENGTH: UInt = 0x827u

const val WIA_DPC_FOCAL_LENGTH_STR: String = "Focus Length"

const val WIA_DPC_RGB_GAIN: UInt = 0x828u

const val WIA_DPC_RGB_GAIN_STR: String = "RGB Gain"

const val WIA_DPC_WHITE_BALANCE: UInt = 0x829u

const val WIA_DPC_WHITE_BALANCE_STR: String = "White Balance"

const val WIA_DPC_UPLOAD_URL: UInt = 0x82au

const val WIA_DPC_UPLOAD_URL_STR: String = "Upload URL"

const val WIA_DPC_ARTIST: UInt = 0x82bu

const val WIA_DPC_ARTIST_STR: String = "Artist"

const val WIA_DPC_COPYRIGHT_INFO: UInt = 0x82cu

const val WIA_DPC_COPYRIGHT_INFO_STR: String = "Copyright Info"

const val WIA_DPS_HORIZONTAL_BED_SIZE: UInt = 0xc02u

const val WIA_DPS_HORIZONTAL_BED_SIZE_STR: String = "Horizontal Bed Size"

const val WIA_DPS_VERTICAL_BED_SIZE: UInt = 0xc03u

const val WIA_DPS_VERTICAL_BED_SIZE_STR: String = "Vertical Bed Size"

const val WIA_DPS_HORIZONTAL_SHEET_FEED_SIZE: UInt = 0xc04u

const val WIA_DPS_HORIZONTAL_SHEET_FEED_SIZE_STR: String = "Horizontal Sheet Feed Size"

const val WIA_DPS_VERTICAL_SHEET_FEED_SIZE: UInt = 0xc05u

const val WIA_DPS_VERTICAL_SHEET_FEED_SIZE_STR: String = "Vertical Sheet Feed Size"

const val WIA_DPS_SHEET_FEEDER_REGISTRATION: UInt = 0xc06u

const val WIA_DPS_SHEET_FEEDER_REGISTRATION_STR: String = "Sheet Feeder Registration"

const val WIA_DPS_HORIZONTAL_BED_REGISTRATION: UInt = 0xc07u

const val WIA_DPS_HORIZONTAL_BED_REGISTRATION_STR: String = "Horizontal Bed Registration"

const val WIA_DPS_VERTICAL_BED_REGISTRATION: UInt = 0xc08u

const val WIA_DPS_VERTICAL_BED_REGISTRATION_STR: String = "Vertical Bed Registration"

const val WIA_DPS_PLATEN_COLOR: UInt = 0xc09u

const val WIA_DPS_PLATEN_COLOR_STR: String = "Platen Color"

const val WIA_DPS_PAD_COLOR: UInt = 0xc0au

const val WIA_DPS_PAD_COLOR_STR: String = "Pad Color"

const val WIA_DPS_FILTER_SELECT: UInt = 0xc0bu

const val WIA_DPS_FILTER_SELECT_STR: String = "Filter Select"

const val WIA_DPS_DITHER_SELECT: UInt = 0xc0cu

const val WIA_DPS_DITHER_SELECT_STR: String = "Dither Select"

const val WIA_DPS_DITHER_PATTERN_DATA: UInt = 0xc0du

const val WIA_DPS_DITHER_PATTERN_DATA_STR: String = "Dither Pattern Data"

const val WIA_DPS_DOCUMENT_HANDLING_CAPABILITIES: UInt = 0xc0eu

const val WIA_DPS_DOCUMENT_HANDLING_CAPABILITIES_STR: String = "Document Handling Capabilities"

const val WIA_DPS_DOCUMENT_HANDLING_STATUS: UInt = 0xc0fu

const val WIA_DPS_DOCUMENT_HANDLING_STATUS_STR: String = "Document Handling Status"

const val WIA_DPS_DOCUMENT_HANDLING_SELECT: UInt = 0xc10u

const val WIA_DPS_DOCUMENT_HANDLING_SELECT_STR: String = "Document Handling Select"

const val WIA_DPS_DOCUMENT_HANDLING_CAPACITY: UInt = 0xc11u

const val WIA_DPS_DOCUMENT_HANDLING_CAPACITY_STR: String = "Document Handling Capacity"

const val WIA_DPS_OPTICAL_XRES: UInt = 0xc12u

const val WIA_DPS_OPTICAL_XRES_STR: String = "Horizontal Optical Resolution"

const val WIA_DPS_OPTICAL_YRES: UInt = 0xc13u

const val WIA_DPS_OPTICAL_YRES_STR: String = "Vertical Optical Resolution"

const val WIA_DPS_ENDORSER_CHARACTERS: UInt = 0xc14u

const val WIA_DPS_ENDORSER_CHARACTERS_STR: String = "Endorser Characters"

const val WIA_DPS_ENDORSER_STRING: UInt = 0xc15u

const val WIA_DPS_ENDORSER_STRING_STR: String = "Endorser String"

const val WIA_DPS_SCAN_AHEAD_PAGES: UInt = 0xc16u

const val WIA_DPS_SCAN_AHEAD_PAGES_STR: String = "Scan Ahead Pages"

const val WIA_DPS_MAX_SCAN_TIME: UInt = 0xc17u

const val WIA_DPS_MAX_SCAN_TIME_STR: String = "Max Scan Time"

const val WIA_DPS_PAGES: UInt = 0xc18u

const val WIA_DPS_PAGES_STR: String = "Pages"

const val WIA_DPS_PAGE_SIZE: UInt = 0xc19u

const val WIA_DPS_PAGE_SIZE_STR: String = "Page Size"

const val WIA_DPS_PAGE_WIDTH: UInt = 0xc1au

const val WIA_DPS_PAGE_WIDTH_STR: String = "Page Width"

const val WIA_DPS_PAGE_HEIGHT: UInt = 0xc1bu

const val WIA_DPS_PAGE_HEIGHT_STR: String = "Page Height"

const val WIA_DPS_PREVIEW: UInt = 0xc1cu

const val WIA_DPS_PREVIEW_STR: String = "Preview"

const val WIA_DPS_TRANSPARENCY: UInt = 0xc1du

const val WIA_DPS_TRANSPARENCY_STR: String = "Transparency Adapter"

const val WIA_DPS_TRANSPARENCY_SELECT: UInt = 0xc1eu

const val WIA_DPS_TRANSPARENCY_SELECT_STR: String = "Transparency Adapter Select"

const val WIA_DPS_SHOW_PREVIEW_CONTROL: UInt = 0xc1fu

const val WIA_DPS_SHOW_PREVIEW_CONTROL_STR: String = "Show preview control"

const val WIA_DPS_MIN_HORIZONTAL_SHEET_FEED_SIZE: UInt = 0xc20u

const val WIA_DPS_MIN_HORIZONTAL_SHEET_FEED_SIZE_STR: String = "Minimum Horizontal Sheet Feed Size"

const val WIA_DPS_MIN_VERTICAL_SHEET_FEED_SIZE: UInt = 0xc21u

const val WIA_DPS_MIN_VERTICAL_SHEET_FEED_SIZE_STR: String = "Minimum Vertical Sheet Feed Size"

const val WIA_DPS_TRANSPARENCY_CAPABILITIES: UInt = 0xc22u

const val WIA_DPS_TRANSPARENCY_CAPABILITIES_STR: String = "Transparency Adapter Capabilities"

const val WIA_DPS_TRANSPARENCY_STATUS: UInt = 0xc23u

const val WIA_DPS_TRANSPARENCY_STATUS_STR: String = "Transparency Adapter Status"

const val WIA_DPF_MOUNT_POINT: UInt = 0xd02u

const val WIA_DPF_MOUNT_POINT_STR: String = "Directory mount point"

const val WIA_DPV_LAST_PICTURE_TAKEN: UInt = 0xe02u

const val WIA_DPV_LAST_PICTURE_TAKEN_STR: String = "Last Picture Taken"

const val WIA_DPV_IMAGES_DIRECTORY: UInt = 0xe03u

const val WIA_DPV_IMAGES_DIRECTORY_STR: String = "Images Directory"

const val WIA_DPV_DSHOW_DEVICE_PATH: UInt = 0xe04u

const val WIA_DPV_DSHOW_DEVICE_PATH_STR: String = "Directshow Device Path"

const val WIA_IPA_ITEM_NAME: UInt = 0x1002u

const val WIA_IPA_ITEM_NAME_STR: String = "Item Name"

const val WIA_IPA_FULL_ITEM_NAME: UInt = 0x1003u

const val WIA_IPA_FULL_ITEM_NAME_STR: String = "Full Item Name"

const val WIA_IPA_ITEM_TIME: UInt = 0x1004u

const val WIA_IPA_ITEM_TIME_STR: String = "Item Time Stamp"

const val WIA_IPA_ITEM_FLAGS: UInt = 0x1005u

const val WIA_IPA_ITEM_FLAGS_STR: String = "Item Flags"

const val WIA_IPA_ACCESS_RIGHTS: UInt = 0x1006u

const val WIA_IPA_ACCESS_RIGHTS_STR: String = "Access Rights"

const val WIA_IPA_DATATYPE: UInt = 0x1007u

const val WIA_IPA_DATATYPE_STR: String = "Data Type"

const val WIA_IPA_DEPTH: UInt = 0x1008u

const val WIA_IPA_DEPTH_STR: String = "Bits Per Pixel"

const val WIA_IPA_PREFERRED_FORMAT: UInt = 0x1009u

const val WIA_IPA_PREFERRED_FORMAT_STR: String = "Preferred Format"

const val WIA_IPA_FORMAT: UInt = 0x100au

const val WIA_IPA_FORMAT_STR: String = "Format"

const val WIA_IPA_COMPRESSION: UInt = 0x100bu

const val WIA_IPA_COMPRESSION_STR: String = "Compression"

const val WIA_IPA_TYMED: UInt = 0x100cu

const val WIA_IPA_TYMED_STR: String = "Media Type"

const val WIA_IPA_CHANNELS_PER_PIXEL: UInt = 0x100du

const val WIA_IPA_CHANNELS_PER_PIXEL_STR: String = "Channels Per Pixel"

const val WIA_IPA_BITS_PER_CHANNEL: UInt = 0x100eu

const val WIA_IPA_BITS_PER_CHANNEL_STR: String = "Bits Per Channel"

const val WIA_IPA_PLANAR: UInt = 0x100fu

const val WIA_IPA_PLANAR_STR: String = "Planar"

const val WIA_IPA_PIXELS_PER_LINE: UInt = 0x1010u

const val WIA_IPA_PIXELS_PER_LINE_STR: String = "Pixels Per Line"

const val WIA_IPA_BYTES_PER_LINE: UInt = 0x1011u

const val WIA_IPA_BYTES_PER_LINE_STR: String = "Bytes Per Line"

const val WIA_IPA_NUMBER_OF_LINES: UInt = 0x1012u

const val WIA_IPA_NUMBER_OF_LINES_STR: String = "Number of Lines"

const val WIA_IPA_GAMMA_CURVES: UInt = 0x1013u

const val WIA_IPA_GAMMA_CURVES_STR: String = "Gamma Curves"

const val WIA_IPA_ITEM_SIZE: UInt = 0x1014u

const val WIA_IPA_ITEM_SIZE_STR: String = "Item Size"

const val WIA_IPA_COLOR_PROFILE: UInt = 0x1015u

const val WIA_IPA_COLOR_PROFILE_STR: String = "Color Profiles"

const val WIA_IPA_MIN_BUFFER_SIZE: UInt = 0x1016u

const val WIA_IPA_MIN_BUFFER_SIZE_STR: String = "Buffer Size"

const val WIA_IPA_BUFFER_SIZE: UInt = 0x1016u

const val WIA_IPA_BUFFER_SIZE_STR: String = "Buffer Size"

const val WIA_IPA_REGION_TYPE: UInt = 0x1017u

const val WIA_IPA_REGION_TYPE_STR: String = "Region Type"

const val WIA_IPA_ICM_PROFILE_NAME: UInt = 0x1018u

const val WIA_IPA_ICM_PROFILE_NAME_STR: String = "Color Profile Name"

const val WIA_IPA_APP_COLOR_MAPPING: UInt = 0x1019u

const val WIA_IPA_APP_COLOR_MAPPING_STR: String = "Application Applies Color Mapping"

const val WIA_IPA_PROP_STREAM_COMPAT_ID: UInt = 0x101au

const val WIA_IPA_PROP_STREAM_COMPAT_ID_STR: String = "Stream Compatibility ID"

const val WIA_IPA_FILENAME_EXTENSION: UInt = 0x101bu

const val WIA_IPA_FILENAME_EXTENSION_STR: String = "Filename extension"

const val WIA_IPA_SUPPRESS_PROPERTY_PAGE: UInt = 0x101cu

const val WIA_IPA_SUPPRESS_PROPERTY_PAGE_STR: String = "Suppress a property page"

const val WIA_IPC_THUMBNAIL: UInt = 0x1402u

const val WIA_IPC_THUMBNAIL_STR: String = "Thumbnail Data"

const val WIA_IPC_THUMB_WIDTH: UInt = 0x1403u

const val WIA_IPC_THUMB_WIDTH_STR: String = "Thumbnail Width"

const val WIA_IPC_THUMB_HEIGHT: UInt = 0x1404u

const val WIA_IPC_THUMB_HEIGHT_STR: String = "Thumbnail Height"

const val WIA_IPC_AUDIO_AVAILABLE: UInt = 0x1405u

const val WIA_IPC_AUDIO_AVAILABLE_STR: String = "Audio Available"

const val WIA_IPC_AUDIO_DATA_FORMAT: UInt = 0x1406u

const val WIA_IPC_AUDIO_DATA_FORMAT_STR: String = "Audio Format"

const val WIA_IPC_AUDIO_DATA: UInt = 0x1407u

const val WIA_IPC_AUDIO_DATA_STR: String = "Audio Data"

const val WIA_IPC_NUM_PICT_PER_ROW: UInt = 0x1408u

const val WIA_IPC_NUM_PICT_PER_ROW_STR: String = "Pictures per Row"

const val WIA_IPC_SEQUENCE: UInt = 0x1409u

const val WIA_IPC_SEQUENCE_STR: String = "Sequence Number"

const val WIA_IPC_TIMEDELAY: UInt = 0x140au

const val WIA_IPC_TIMEDELAY_STR: String = "Time Delay"

const val WIA_IPS_CUR_INTENT: UInt = 0x1802u

const val WIA_IPS_CUR_INTENT_STR: String = "Current Intent"

const val WIA_IPS_XRES: UInt = 0x1803u

const val WIA_IPS_XRES_STR: String = "Horizontal Resolution"

const val WIA_IPS_YRES: UInt = 0x1804u

const val WIA_IPS_YRES_STR: String = "Vertical Resolution"

const val WIA_IPS_XPOS: UInt = 0x1805u

const val WIA_IPS_XPOS_STR: String = "Horizontal Start Position"

const val WIA_IPS_YPOS: UInt = 0x1806u

const val WIA_IPS_YPOS_STR: String = "Vertical Start Position"

const val WIA_IPS_XEXTENT: UInt = 0x1807u

const val WIA_IPS_XEXTENT_STR: String = "Horizontal Extent"

const val WIA_IPS_YEXTENT: UInt = 0x1808u

const val WIA_IPS_YEXTENT_STR: String = "Vertical Extent"

const val WIA_IPS_PHOTOMETRIC_INTERP: UInt = 0x1809u

const val WIA_IPS_PHOTOMETRIC_INTERP_STR: String = "Photometric Interpretation"

const val WIA_IPS_BRIGHTNESS: UInt = 0x180au

const val WIA_IPS_BRIGHTNESS_STR: String = "Brightness"

const val WIA_IPS_CONTRAST: UInt = 0x180bu

const val WIA_IPS_CONTRAST_STR: String = "Contrast"

const val WIA_IPS_ORIENTATION: UInt = 0x180cu

const val WIA_IPS_ORIENTATION_STR: String = "Orientation"

const val WIA_IPS_ROTATION: UInt = 0x180du

const val WIA_IPS_ROTATION_STR: String = "Rotation"

const val WIA_IPS_MIRROR: UInt = 0x180eu

const val WIA_IPS_MIRROR_STR: String = "Mirror"

const val WIA_IPS_THRESHOLD: UInt = 0x180fu

const val WIA_IPS_THRESHOLD_STR: String = "Threshold"

const val WIA_IPS_INVERT: UInt = 0x1810u

const val WIA_IPS_INVERT_STR: String = "Invert"

const val WIA_IPS_WARM_UP_TIME: UInt = 0x1811u

const val WIA_IPS_WARM_UP_TIME_STR: String = "Lamp Warm up Time"

const val WIA_DPS_USER_NAME: UInt = 0xc28u

const val WIA_DPS_USER_NAME_STR: String = "User Name"

const val WIA_DPS_SERVICE_ID: UInt = 0xc29u

const val WIA_DPS_SERVICE_ID_STR: String = "Service ID"

const val WIA_DPS_DEVICE_ID: UInt = 0xc2au

const val WIA_DPS_DEVICE_ID_STR: String = "Device ID"

const val WIA_DPS_GLOBAL_IDENTITY: UInt = 0xc2bu

const val WIA_DPS_GLOBAL_IDENTITY_STR: String = "Global Identity"

const val WIA_DPS_SCAN_AVAILABLE_ITEM: UInt = 0xc2cu

const val WIA_DPS_SCAN_AVAILABLE_ITEM_STR: String = "Scan Available Item"

const val WIA_IPS_DESKEW_X: UInt = 0x1812u

const val WIA_IPS_DESKEW_X_STR: String = "DeskewX"

const val WIA_IPS_DESKEW_Y: UInt = 0x1813u

const val WIA_IPS_DESKEW_Y_STR: String = "DeskewY"

const val WIA_IPS_SEGMENTATION: UInt = 0x1814u

const val WIA_IPS_SEGMENTATION_STR: String = "Segmentation"

const val WIA_SEGMENTATION_FILTER_STR: String = "SegmentationFilter"

const val WIA_IMAGEPROC_FILTER_STR: String = "ImageProcessingFilter"

const val WIA_IPS_MAX_HORIZONTAL_SIZE: UInt = 0x1815u

const val WIA_IPS_MAX_HORIZONTAL_SIZE_STR: String = "Maximum Horizontal Scan Size"

const val WIA_IPS_MAX_VERTICAL_SIZE: UInt = 0x1816u

const val WIA_IPS_MAX_VERTICAL_SIZE_STR: String = "Maximum Vertical Scan Size"

const val WIA_IPS_MIN_HORIZONTAL_SIZE: UInt = 0x1817u

const val WIA_IPS_MIN_HORIZONTAL_SIZE_STR: String = "Minimum Horizontal Scan Size"

const val WIA_IPS_MIN_VERTICAL_SIZE: UInt = 0x1818u

const val WIA_IPS_MIN_VERTICAL_SIZE_STR: String = "Minimum Vertical Scan Size"

const val WIA_IPS_TRANSFER_CAPABILITIES: UInt = 0x1819u

const val WIA_IPS_TRANSFER_CAPABILITIES_STR: String = "Transfer Capabilities"

const val WIA_IPS_SHEET_FEEDER_REGISTRATION: UInt = 0xc06u

const val WIA_IPS_SHEET_FEEDER_REGISTRATION_STR: String = "Sheet Feeder Registration"

const val WIA_IPS_DOCUMENT_HANDLING_SELECT: UInt = 0xc10u

const val WIA_IPS_DOCUMENT_HANDLING_SELECT_STR: String = "Document Handling Select"

const val WIA_IPS_OPTICAL_XRES: UInt = 0xc12u

const val WIA_IPS_OPTICAL_XRES_STR: String = "Horizontal Optical Resolution"

const val WIA_IPS_OPTICAL_YRES: UInt = 0xc13u

const val WIA_IPS_OPTICAL_YRES_STR: String = "Vertical Optical Resolution"

const val WIA_IPS_PAGES: UInt = 0xc18u

const val WIA_IPS_PAGES_STR: String = "Pages"

const val WIA_IPS_PAGE_SIZE: UInt = 0xc19u

const val WIA_IPS_PAGE_SIZE_STR: String = "Page Size"

const val WIA_IPS_PAGE_WIDTH: UInt = 0xc1au

const val WIA_IPS_PAGE_WIDTH_STR: String = "Page Width"

const val WIA_IPS_PAGE_HEIGHT: UInt = 0xc1bu

const val WIA_IPS_PAGE_HEIGHT_STR: String = "Page Height"

const val WIA_IPS_PREVIEW: UInt = 0xc1cu

const val WIA_IPS_PREVIEW_STR: String = "Preview"

const val WIA_IPS_SHOW_PREVIEW_CONTROL: UInt = 0xc1fu

const val WIA_IPS_SHOW_PREVIEW_CONTROL_STR: String = "Show preview control"

const val WIA_IPS_FILM_SCAN_MODE: UInt = 0xc20u

const val WIA_IPS_FILM_SCAN_MODE_STR: String = "Film Scan Mode"

const val WIA_IPS_LAMP: UInt = 0xc21u

const val WIA_IPS_LAMP_STR: String = "Lamp"

const val WIA_IPS_LAMP_AUTO_OFF: UInt = 0xc22u

const val WIA_IPS_LAMP_AUTO_OFF_STR: String = "Lamp Auto Off"

const val WIA_IPS_AUTO_DESKEW: UInt = 0xc23u

const val WIA_IPS_AUTO_DESKEW_STR: String = "Automatic Deskew"

const val WIA_IPS_SUPPORTS_CHILD_ITEM_CREATION: UInt = 0xc24u

const val WIA_IPS_SUPPORTS_CHILD_ITEM_CREATION_STR: String = "Supports Child Item Creation"

const val WIA_IPS_XSCALING: UInt = 0xc25u

const val WIA_IPS_XSCALING_STR: String = "Horizontal Scaling"

const val WIA_IPS_YSCALING: UInt = 0xc26u

const val WIA_IPS_YSCALING_STR: String = "Vertical Scaling"

const val WIA_IPS_PREVIEW_TYPE: UInt = 0xc27u

const val WIA_IPS_PREVIEW_TYPE_STR: String = "Preview Type"

const val WIA_IPA_ITEM_CATEGORY: UInt = 0x101du

const val WIA_IPA_ITEM_CATEGORY_STR: String = "Item Category"

const val WIA_IPA_UPLOAD_ITEM_SIZE: UInt = 0x101eu

const val WIA_IPA_UPLOAD_ITEM_SIZE_STR: String = "Upload Item Size"

const val WIA_IPA_ITEMS_STORED: UInt = 0x101fu

const val WIA_IPA_ITEMS_STORED_STR: String = "Items Stored"

const val WIA_IPA_RAW_BITS_PER_CHANNEL: UInt = 0x1020u

const val WIA_IPA_RAW_BITS_PER_CHANNEL_STR: String = "Raw Bits Per Channel"

const val WIA_IPS_FILM_NODE_NAME: UInt = 0x1021u

const val WIA_IPS_FILM_NODE_NAME_STR: String = "Film Node Name"

const val WIA_IPS_PRINTER_ENDORSER: UInt = 0x1022u

const val WIA_IPS_PRINTER_ENDORSER_STR: String = "Printer/Endorser"

const val WIA_IPS_PRINTER_ENDORSER_ORDER: UInt = 0x1023u

const val WIA_IPS_PRINTER_ENDORSER_ORDER_STR: String = "Printer/Endorser Order"

const val WIA_IPS_PRINTER_ENDORSER_COUNTER: UInt = 0x1024u

const val WIA_IPS_PRINTER_ENDORSER_COUNTER_STR: String = "Printer/Endorser Counter"

const val WIA_IPS_PRINTER_ENDORSER_STEP: UInt = 0x1025u

const val WIA_IPS_PRINTER_ENDORSER_STEP_STR: String = "Printer/Endorser Step"

const val WIA_IPS_PRINTER_ENDORSER_XOFFSET: UInt = 0x1026u

const val WIA_IPS_PRINTER_ENDORSER_XOFFSET_STR: String = "Printer/Endorser Horizontal Offset"

const val WIA_IPS_PRINTER_ENDORSER_YOFFSET: UInt = 0x1027u

const val WIA_IPS_PRINTER_ENDORSER_YOFFSET_STR: String = "Printer/Endorser Vertical Offset"

const val WIA_IPS_PRINTER_ENDORSER_NUM_LINES: UInt = 0x1028u

const val WIA_IPS_PRINTER_ENDORSER_NUM_LINES_STR: String = "Printer/Endorser Lines"

const val WIA_IPS_PRINTER_ENDORSER_STRING: UInt = 0x1029u

const val WIA_IPS_PRINTER_ENDORSER_STRING_STR: String = "Printer/Endorser String"

const val WIA_IPS_PRINTER_ENDORSER_VALID_CHARACTERS: UInt = 0x102au

const val WIA_IPS_PRINTER_ENDORSER_VALID_CHARACTERS_STR: String = "Printer/Endorser Valid Characters"

const val WIA_IPS_PRINTER_ENDORSER_VALID_FORMAT_SPECIFIERS: UInt = 0x102bu

const val WIA_IPS_PRINTER_ENDORSER_VALID_FORMAT_SPECIFIERS_STR: String = "Printer/Endorser Valid Format Specifiers"

const val WIA_IPS_PRINTER_ENDORSER_TEXT_UPLOAD: UInt = 0x102cu

const val WIA_IPS_PRINTER_ENDORSER_TEXT_UPLOAD_STR: String = "Printer/Endorser Text Upload"

const val WIA_IPS_PRINTER_ENDORSER_TEXT_DOWNLOAD: UInt = 0x102du

const val WIA_IPS_PRINTER_ENDORSER_TEXT_DOWNLOAD_STR: String = "Printer/Endorser Text Download"

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS: UInt = 0x102eu

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_STR: String = "Printer/Endorser Graphics"

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_POSITION: UInt = 0x102fu

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_POSITION_STR: String = "Printer/Endorser Graphics Position"

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_MIN_WIDTH: UInt = 0x1030u

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_MIN_WIDTH_STR: String = "Printer/Endorser Graphics Minimum Width"

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_MAX_WIDTH: UInt = 0x1031u

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_MAX_WIDTH_STR: String = "Printer/Endorser Graphics Maximum Width"

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_MIN_HEIGHT: UInt = 0x1032u

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_MIN_HEIGHT_STR: String = "Printer/Endorser Graphics Minimum Height"

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_MAX_HEIGHT: UInt = 0x1033u

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_MAX_HEIGHT_STR: String = "Printer/Endorser Graphics Maximum Height"

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_UPLOAD: UInt = 0x1034u

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_UPLOAD_STR: String = "Printer/Endorser Graphics Upload"

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_DOWNLOAD: UInt = 0x1035u

const val WIA_IPS_PRINTER_ENDORSER_GRAPHICS_DOWNLOAD_STR: String = "Printer/Endorser Graphics Download"

const val WIA_IPS_BARCODE_READER: UInt = 0x1036u

const val WIA_IPS_BARCODE_READER_STR: String = "Barcode Reader"

const val WIA_IPS_MAXIMUM_BARCODES_PER_PAGE: UInt = 0x1037u

const val WIA_IPS_MAXIMUM_BARCODES_PER_PAGE_STR: String = "Maximum Barcodes Per Page"

const val WIA_IPS_BARCODE_SEARCH_DIRECTION: UInt = 0x1038u

const val WIA_IPS_BARCODE_SEARCH_DIRECTION_STR: String = "Barcode Search Direction"

const val WIA_IPS_MAXIMUM_BARCODE_SEARCH_RETRIES: UInt = 0x1039u

const val WIA_IPS_MAXIMUM_BARCODE_SEARCH_RETRIES_STR: String = "Barcode Search Retries"

const val WIA_IPS_BARCODE_SEARCH_TIMEOUT: UInt = 0x103au

const val WIA_IPS_BARCODE_SEARCH_TIMEOUT_STR: String = "Barcode Search Timeout"

const val WIA_IPS_SUPPORTED_BARCODE_TYPES: UInt = 0x103bu

const val WIA_IPS_SUPPORTED_BARCODE_TYPES_STR: String = "Supported Barcode Types"

const val WIA_IPS_ENABLED_BARCODE_TYPES: UInt = 0x103cu

const val WIA_IPS_ENABLED_BARCODE_TYPES_STR: String = "Enabled Barcode Types"

const val WIA_IPS_PATCH_CODE_READER: UInt = 0x103du

const val WIA_IPS_PATCH_CODE_READER_STR: String = "Patch Code Reader"

const val WIA_IPS_SUPPORTED_PATCH_CODE_TYPES: UInt = 0x1042u

const val WIA_IPS_SUPPORTED_PATCH_CODE_TYPES_STR: String = "Supported Patch Code Types"

const val WIA_IPS_ENABLED_PATCH_CODE_TYPES: UInt = 0x1043u

const val WIA_IPS_ENABLED_PATCH_CODE_TYPES_STR: String = "Enabled Path Code Types"

const val WIA_IPS_MICR_READER: UInt = 0x1044u

const val WIA_IPS_MICR_READER_STR: String = "MICR Reader"

const val WIA_IPS_JOB_SEPARATORS: UInt = 0x1045u

const val WIA_IPS_JOB_SEPARATORS_STR: String = "Job Separators"

const val WIA_IPS_LONG_DOCUMENT: UInt = 0x1046u

const val WIA_IPS_LONG_DOCUMENT_STR: String = "Long Document"

const val WIA_IPS_BLANK_PAGES: UInt = 0x1047u

const val WIA_IPS_BLANK_PAGES_STR: String = "Blank Pages"

const val WIA_IPS_MULTI_FEED: UInt = 0x1048u

const val WIA_IPS_MULTI_FEED_STR: String = "Multi-Feed"

const val WIA_IPS_MULTI_FEED_SENSITIVITY: UInt = 0x1049u

const val WIA_IPS_MULTI_FEED_SENSITIVITY_STR: String = "Multi-Feed Sensitivity"

const val WIA_IPS_AUTO_CROP: UInt = 0x104au

const val WIA_IPS_AUTO_CROP_STR: String = "Auto-Crop"

const val WIA_IPS_OVER_SCAN: UInt = 0x104bu

const val WIA_IPS_OVER_SCAN_STR: String = "Overscan"

const val WIA_IPS_OVER_SCAN_LEFT: UInt = 0x104cu

const val WIA_IPS_OVER_SCAN_LEFT_STR: String = "Overscan Left"

const val WIA_IPS_OVER_SCAN_RIGHT: UInt = 0x104du

const val WIA_IPS_OVER_SCAN_RIGHT_STR: String = "Overscan Right"

const val WIA_IPS_OVER_SCAN_TOP: UInt = 0x104eu

const val WIA_IPS_OVER_SCAN_TOP_STR: String = "Overscan Top"

const val WIA_IPS_OVER_SCAN_BOTTOM: UInt = 0x104fu

const val WIA_IPS_OVER_SCAN_BOTTOM_STR: String = "Overscan Bottom"

const val WIA_IPS_COLOR_DROP: UInt = 0x1050u

const val WIA_IPS_COLOR_DROP_STR: String = "Color Drop"

const val WIA_IPS_COLOR_DROP_RED: UInt = 0x1051u

const val WIA_IPS_COLOR_DROP_RED_STR: String = "Color Drop Red"

const val WIA_IPS_COLOR_DROP_GREEN: UInt = 0x1052u

const val WIA_IPS_COLOR_DROP_GREEN_STR: String = "Color Drop Green"

const val WIA_IPS_COLOR_DROP_BLUE: UInt = 0x1053u

const val WIA_IPS_COLOR_DROP_BLUE_STR: String = "Color Drop Blue"

const val WIA_IPS_SCAN_AHEAD: UInt = 0x1054u

const val WIA_IPS_SCAN_AHEAD_STR: String = "Scan Ahead"

const val WIA_IPS_SCAN_AHEAD_CAPACITY: UInt = 0x1055u

const val WIA_IPS_SCAN_AHEAD_CAPACITY_STR: String = "Scan Ahead Capacity"

const val WIA_IPS_FEEDER_CONTROL: UInt = 0x1056u

const val WIA_IPS_FEEDER_CONTROL_STR: String = "Feeder Control"

const val WIA_IPS_PRINTER_ENDORSER_PADDING: UInt = 0x1057u

const val WIA_IPS_PRINTER_ENDORSER_PADDING_STR: String = "Printer/Endorser Padding"

const val WIA_IPS_PRINTER_ENDORSER_FONT_TYPE: UInt = 0x1058u

const val WIA_IPS_PRINTER_ENDORSER_FONT_TYPE_STR: String = "Printer/Endorser Font Type"

const val WIA_IPS_ALARM: UInt = 0x1059u

const val WIA_IPS_ALARM_STR: String = "Alarm"

const val WIA_IPS_PRINTER_ENDORSER_INK: UInt = 0x105au

const val WIA_IPS_PRINTER_ENDORSER_INK_STR: String = "Printer/Endorser Ink"

const val WIA_IPS_PRINTER_ENDORSER_CHARACTER_ROTATION: UInt = 0x105bu

const val WIA_IPS_PRINTER_ENDORSER_CHARACTER_ROTATION_STR: String = "Printer/Endorser Character Rotation"

const val WIA_IPS_PRINTER_ENDORSER_MAX_CHARACTERS: UInt = 0x105cu

const val WIA_IPS_PRINTER_ENDORSER_MAX_CHARACTERS_STR: String = "Printer/Endorser Maximum Characters"

const val WIA_IPS_PRINTER_ENDORSER_MAX_GRAPHICS: UInt = 0x105du

const val WIA_IPS_PRINTER_ENDORSER_MAX_GRAPHICS_STR: String = "Printer/Endorser Maximum Graphics"

const val WIA_IPS_PRINTER_ENDORSER_COUNTER_DIGITS: UInt = 0x105eu

const val WIA_IPS_PRINTER_ENDORSER_COUNTER_DIGITS_STR: String = "Printer/Endorser Counter Digits"

const val WIA_IPS_COLOR_DROP_MULTI: UInt = 0x105fu

const val WIA_IPS_COLOR_DROP_MULTI_STR: String = "Color Drop Multiple"

const val WIA_IPS_BLANK_PAGES_SENSITIVITY: UInt = 0x1060u

const val WIA_IPS_BLANK_PAGES_SENSITIVITY_STR: String = "Blank Pages Sensitivity"

const val WIA_IPS_MULTI_FEED_DETECT_METHOD: UInt = 0x1061u

const val WIA_IPS_MULTI_FEED_DETECT_METHOD_STR: String = "Multi-Feed Detection Method"

val WIA_CATEGORY_FINISHED_FILE: CValue<GUID> get() = guidOf(0xff2b77cau, 0xcf84u, 0x432bu, 0xa7353a130dde2a88uL)

val WIA_CATEGORY_FLATBED: CValue<GUID> get() = guidOf(0xfb607b1fu, 0x43f3u, 0x488bu, 0x855bfb703ec342a6uL)

val WIA_CATEGORY_FEEDER: CValue<GUID> get() = guidOf(0xfe131934u, 0xf84cu, 0x42adu, 0x8da46129cddd7288uL)

val WIA_CATEGORY_FILM: CValue<GUID> get() = guidOf(0xfcf65be7u, 0x3ce3u, 0x4473u, 0xaf85f5d37d21b68auL)

val WIA_CATEGORY_ROOT: CValue<GUID> get() = guidOf(0xf193526fu, 0x59b8u, 0x4a26u, 0x9888e16e4f97ce10uL)

val WIA_CATEGORY_FOLDER: CValue<GUID> get() = guidOf(0xc692a446u, 0x6f5au, 0x481du, 0x85bb92e2e86fd30auL)

val WIA_CATEGORY_FEEDER_FRONT: CValue<GUID> get() = guidOf(0x4823175cu, 0x3b28u, 0x487bu, 0xa7e6eebc17614fd1uL)

val WIA_CATEGORY_FEEDER_BACK: CValue<GUID> get() = guidOf(0x61ca74d4u, 0x39dbu, 0x42aau, 0x89b18c19c9cd4c23uL)

val WIA_CATEGORY_AUTO: CValue<GUID> get() = guidOf(0xdefe5fd8u, 0x6c97u, 0x4ddeu, 0xb11ecb509b270e11uL)

val WIA_CATEGORY_IMPRINTER: CValue<GUID> get() = guidOf(0xfc65016du, 0x9202u, 0x43ddu, 0x91a764c2954cfb8buL)

val WIA_CATEGORY_ENDORSER: CValue<GUID> get() = guidOf(0x47102cc3u, 0x127fu, 0x4771u, 0xadfc991ab8ee1e97uL)

val WIA_CATEGORY_BARCODE_READER: CValue<GUID> get() = guidOf(0x36e178a0u, 0x473fu, 0x494bu, 0xaf8f6c3f6d7486fcuL)

val WIA_CATEGORY_PATCH_CODE_READER: CValue<GUID> get() = guidOf(0x8faa1a6du, 0x9c8au, 0x42cdu, 0x98b3ee9700cbc74fuL)

val WIA_CATEGORY_MICR_READER: CValue<GUID> get() = guidOf(0x3b86c1ecu, 0x71bcu, 0x4645u, 0xb4d51b19da2be978uL)

val CLSID_WiaDefaultSegFilter: CValue<GUID> get() = guidOf(0xd4f4d30bu, 0xb29u, 0x4508u, 0x89220c5797d42765uL)

const val WIA_TRANSFER_CHILDREN_SINGLE_SCAN: UInt = 0x1u

const val WIA_USE_SEGMENTATION_FILTER: UInt = 0x0u

const val WIA_DONT_USE_SEGMENTATION_FILTER: UInt = 0x1u

const val WIA_FILM_COLOR_SLIDE: UInt = 0x0u

const val WIA_FILM_COLOR_NEGATIVE: UInt = 0x1u

const val WIA_FILM_BW_NEGATIVE: UInt = 0x2u

const val WIA_LAMP_ON: UInt = 0x0u

const val WIA_LAMP_OFF: UInt = 0x1u

const val WIA_AUTO_DESKEW_ON: UInt = 0x0u

const val WIA_AUTO_DESKEW_OFF: UInt = 0x1u

const val WIA_ADVANCED_PREVIEW: UInt = 0x0u

const val WIA_BASIC_PREVIEW: UInt = 0x1u

const val WIA_PRINTER_ENDORSER_DISABLED: UInt = 0x0u

const val WIA_PRINTER_ENDORSER_AUTO: UInt = 0x1u

const val WIA_PRINTER_ENDORSER_FLATBED: UInt = 0x2u

const val WIA_PRINTER_ENDORSER_FEEDER_FRONT: UInt = 0x3u

const val WIA_PRINTER_ENDORSER_FEEDER_BACK: UInt = 0x4u

const val WIA_PRINTER_ENDORSER_FEEDER_DUPLEX: UInt = 0x5u

const val WIA_PRINTER_ENDORSER_DIGITAL: UInt = 0x6u

const val WIA_PRINTER_ENDORSER_BEFORE_SCAN: UInt = 0x0u

const val WIA_PRINTER_ENDORSER_AFTER_SCAN: UInt = 0x1u

const val WIA_PRINT_DATE: UInt = 0x0u

const val WIA_PRINT_YEAR: UInt = 0x1u

const val WIA_PRINT_MONTH: UInt = 0x2u

const val WIA_PRINT_DAY: UInt = 0x3u

const val WIA_PRINT_WEEK_DAY: UInt = 0x4u

const val WIA_PRINT_TIME_24H: UInt = 0x5u

const val WIA_PRINT_TIME_12H: UInt = 0x6u

const val WIA_PRINT_HOUR_24H: UInt = 0x7u

const val WIA_PRINT_HOUR_12H: UInt = 0x8u

const val WIA_PRINT_AM_PM: UInt = 0x9u

const val WIA_PRINT_MINUTE: UInt = 0xau

const val WIA_PRINT_SECOND: UInt = 0xbu

const val WIA_PRINT_PAGE_COUNT: UInt = 0xcu

const val WIA_PRINT_IMAGE: UInt = 0xdu

const val WIA_PRINT_MILLISECOND: UInt = 0xeu

const val WIA_PRINT_MONTH_NAME: UInt = 0xfu

const val WIA_PRINT_MONTH_SHORT: UInt = 0x10u

const val WIA_PRINT_WEEK_DAY_SHORT: UInt = 0x11u

const val WIA_PRINTER_ENDORSER_GRAPHICS_LEFT: UInt = 0x0u

const val WIA_PRINTER_ENDORSER_GRAPHICS_RIGHT: UInt = 0x1u

const val WIA_PRINTER_ENDORSER_GRAPHICS_TOP: UInt = 0x2u

const val WIA_PRINTER_ENDORSER_GRAPHICS_BOTTOM: UInt = 0x3u

const val WIA_PRINTER_ENDORSER_GRAPHICS_TOP_LEFT: UInt = 0x4u

const val WIA_PRINTER_ENDORSER_GRAPHICS_TOP_RIGHT: UInt = 0x5u

const val WIA_PRINTER_ENDORSER_GRAPHICS_BOTTOM_LEFT: UInt = 0x6u

const val WIA_PRINTER_ENDORSER_GRAPHICS_BOTTOM_RIGHT: UInt = 0x7u

const val WIA_PRINTER_ENDORSER_GRAPHICS_BACKGROUND: UInt = 0x8u

const val WIA_PRINTER_ENDORSER_GRAPHICS_DEVICE_DEFAULT: UInt = 0x9u

const val WIA_BARCODE_READER_DISABLED: UInt = 0x0u

const val WIA_BARCODE_READER_AUTO: UInt = 0x1u

const val WIA_BARCODE_READER_FLATBED: UInt = 0x2u

const val WIA_BARCODE_READER_FEEDER_FRONT: UInt = 0x3u

const val WIA_BARCODE_READER_FEEDER_BACK: UInt = 0x4u

const val WIA_BARCODE_READER_FEEDER_DUPLEX: UInt = 0x5u

const val WIA_BARCODE_HORIZONTAL_SEARCH: UInt = 0x0u

const val WIA_BARCODE_VERTICAL_SEARCH: UInt = 0x1u

const val WIA_BARCODE_HORIZONTAL_VERTICAL_SEARCH: UInt = 0x2u

const val WIA_BARCODE_VERTICAL_HORIZONTAL_SEARCH: UInt = 0x3u

const val WIA_BARCODE_AUTO_SEARCH: UInt = 0x4u

const val WIA_BARCODE_UPCA: UInt = 0x0u

const val WIA_BARCODE_UPCE: UInt = 0x1u

const val WIA_BARCODE_CODABAR: UInt = 0x2u

const val WIA_BARCODE_NONINTERLEAVED_2OF5: UInt = 0x3u

const val WIA_BARCODE_INTERLEAVED_2OF5: UInt = 0x4u

const val WIA_BARCODE_CODE39: UInt = 0x5u

const val WIA_BARCODE_CODE39_MOD43: UInt = 0x6u

const val WIA_BARCODE_CODE39_FULLASCII: UInt = 0x7u

const val WIA_BARCODE_CODE93: UInt = 0x8u

const val WIA_BARCODE_CODE128: UInt = 0x9u

const val WIA_BARCODE_CODE128A: UInt = 0xau

const val WIA_BARCODE_CODE128B: UInt = 0xbu

const val WIA_BARCODE_CODE128C: UInt = 0xcu

const val WIA_BARCODE_GS1128: UInt = 0xdu

const val WIA_BARCODE_GS1DATABAR: UInt = 0xeu

const val WIA_BARCODE_ITF14: UInt = 0xfu

const val WIA_BARCODE_EAN8: UInt = 0x10u

const val WIA_BARCODE_EAN13: UInt = 0x11u

const val WIA_BARCODE_POSTNETA: UInt = 0x12u

const val WIA_BARCODE_POSTNETB: UInt = 0x13u

const val WIA_BARCODE_POSTNETC: UInt = 0x14u

const val WIA_BARCODE_POSTNET_DPBC: UInt = 0x15u

const val WIA_BARCODE_PLANET: UInt = 0x16u

const val WIA_BARCODE_INTELLIGENT_MAIL: UInt = 0x17u

const val WIA_BARCODE_POSTBAR: UInt = 0x18u

const val WIA_BARCODE_RM4SCC: UInt = 0x19u

const val WIA_BARCODE_HIGH_CAPACITY_COLOR: UInt = 0x1au

const val WIA_BARCODE_MAXICODE: UInt = 0x1bu

const val WIA_BARCODE_PDF417: UInt = 0x1cu

const val WIA_BARCODE_CPCBINARY: UInt = 0x1du

const val WIA_BARCODE_FIM: UInt = 0x1eu

const val WIA_BARCODE_PHARMACODE: UInt = 0x1fu

const val WIA_BARCODE_PLESSEY: UInt = 0x20u

const val WIA_BARCODE_MSI: UInt = 0x21u

const val WIA_BARCODE_JAN: UInt = 0x22u

const val WIA_BARCODE_TELEPEN: UInt = 0x23u

const val WIA_BARCODE_AZTEC: UInt = 0x24u

const val WIA_BARCODE_SMALLAZTEC: UInt = 0x25u

const val WIA_BARCODE_DATAMATRIX: UInt = 0x26u

const val WIA_BARCODE_DATASTRIP: UInt = 0x27u

const val WIA_BARCODE_EZCODE: UInt = 0x28u

const val WIA_BARCODE_QRCODE: UInt = 0x29u

const val WIA_BARCODE_SHOTCODE: UInt = 0x2au

const val WIA_BARCODE_SPARQCODE: UInt = 0x2bu

const val WIA_BARCODE_CUSTOMBASE: UInt = 0x8000u

const val WIA_PATCH_CODE_READER_DISABLED: UInt = 0x0u

const val WIA_PATCH_CODE_READER_AUTO: UInt = 0x1u

const val WIA_PATCH_CODE_READER_FLATBED: UInt = 0x2u

const val WIA_PATCH_CODE_READER_FEEDER_FRONT: UInt = 0x3u

const val WIA_PATCH_CODE_READER_FEEDER_BACK: UInt = 0x4u

const val WIA_PATCH_CODE_READER_FEEDER_DUPLEX: UInt = 0x5u

const val WIA_PATCH_CODE_UNKNOWN: UInt = 0x0u

const val WIA_PATCH_CODE_1: UInt = 0x1u

const val WIA_PATCH_CODE_2: UInt = 0x2u

const val WIA_PATCH_CODE_3: UInt = 0x3u

const val WIA_PATCH_CODE_4: UInt = 0x4u

const val WIA_PATCH_CODE_T: UInt = 0x5u

const val WIA_PATCH_CODE_6: UInt = 0x6u

const val WIA_PATCH_CODE_7: UInt = 0x7u

const val WIA_PATCH_CODE_8: UInt = 0x8u

const val WIA_PATCH_CODE_9: UInt = 0x9u

const val WIA_PATCH_CODE_10: UInt = 0xau

const val WIA_PATCH_CODE_11: UInt = 0xbu

const val WIA_PATCH_CODE_12: UInt = 0xcu

const val WIA_PATCH_CODE_13: UInt = 0xdu

const val WIA_PATCH_CODE_14: UInt = 0xeu

const val WIA_PATCH_CODE_CUSTOM_BASE: UInt = 0x8000u

const val WIA_MICR_READER_DISABLED: UInt = 0x0u

const val WIA_MICR_READER_AUTO: UInt = 0x1u

const val WIA_MICR_READER_FLATBED: UInt = 0x2u

const val WIA_MICR_READER_FEEDER_FRONT: UInt = 0x3u

const val WIA_MICR_READER_FEEDER_BACK: UInt = 0x4u

const val WIA_MICR_READER_FEEDER_DUPLEX: UInt = 0x5u

const val WIA_SEPARATOR_DISABLED: UInt = 0x0u

const val WIA_SEPARATOR_DETECT_SCAN_CONTINUE: UInt = 0x1u

const val WIA_SEPARATOR_DETECT_SCAN_STOP: UInt = 0x2u

const val WIA_SEPARATOR_DETECT_NOSCAN_CONTINUE: UInt = 0x3u

const val WIA_SEPARATOR_DETECT_NOSCAN_STOP: UInt = 0x4u

const val WIA_LONG_DOCUMENT_DISABLED: UInt = 0x0u

const val WIA_LONG_DOCUMENT_ENABLED: UInt = 0x1u

const val WIA_LONG_DOCUMENT_SPLIT: UInt = 0x2u

const val WIA_BLANK_PAGE_DETECTION_DISABLED: UInt = 0x0u

const val WIA_BLANK_PAGE_DISCARD: UInt = 0x1u

const val WIA_BLANK_PAGE_JOB_SEPARATOR: UInt = 0x2u

const val WIA_MULTI_FEED_DETECT_DISABLED: UInt = 0x0u

const val WIA_MULTI_FEED_DETECT_STOP_ERROR: UInt = 0x1u

const val WIA_MULTI_FEED_DETECT_STOP_SUCCESS: UInt = 0x2u

const val WIA_MULTI_FEED_DETECT_CONTINUE: UInt = 0x3u

const val WIA_MULTI_FEED_DETECT_METHOD_LENGTH: UInt = 0x0u

const val WIA_MULTI_FEED_DETECT_METHOD_OVERLAP: UInt = 0x1u

const val WIA_AUTO_CROP_DISABLED: UInt = 0x0u

const val WIA_AUTO_CROP_SINGLE: UInt = 0x1u

const val WIA_AUTO_CROP_MULTI: UInt = 0x2u

const val WIA_OVER_SCAN_DISABLED: UInt = 0x0u

const val WIA_OVER_SCAN_TOP_BOTTOM: UInt = 0x1u

const val WIA_OVER_SCAN_LEFT_RIGHT: UInt = 0x2u

const val WIA_OVER_SCAN_ALL: UInt = 0x3u

const val WIA_COLOR_DROP_DISABLED: UInt = 0x0u

const val WIA_COLOR_DROP_RED: UInt = 0x1u

const val WIA_COLOR_DROP_GREEN: UInt = 0x2u

const val WIA_COLOR_DROP_BLUE: UInt = 0x3u

const val WIA_COLOR_DROP_RGB: UInt = 0x4u

const val WIA_SCAN_AHEAD_DISABLED: UInt = 0x0u

const val WIA_SCAN_AHEAD_ENABLED: UInt = 0x1u

const val WIA_FEEDER_CONTROL_AUTO: UInt = 0x0u

const val WIA_FEEDER_CONTROL_MANUAL: UInt = 0x1u

const val WIA_PRINT_PADDING_NONE: UInt = 0x0u

const val WIA_PRINT_PADDING_ZERO: UInt = 0x1u

const val WIA_PRINT_PADDING_BLANK: UInt = 0x2u

const val WIA_PRINT_FONT_NORMAL: UInt = 0x0u

const val WIA_PRINT_FONT_BOLD: UInt = 0x1u

const val WIA_PRINT_FONT_EXTRA_BOLD: UInt = 0x2u

const val WIA_PRINT_FONT_ITALIC_BOLD: UInt = 0x3u

const val WIA_PRINT_FONT_ITALIC_EXTRA_BOLD: UInt = 0x4u

const val WIA_PRINT_FONT_ITALIC: UInt = 0x5u

const val WIA_PRINT_FONT_SMALL: UInt = 0x6u

const val WIA_PRINT_FONT_SMALL_BOLD: UInt = 0x7u

const val WIA_PRINT_FONT_SMALL_EXTRA_BOLD: UInt = 0x8u

const val WIA_PRINT_FONT_SMALL_ITALIC_BOLD: UInt = 0x9u

const val WIA_PRINT_FONT_SMALL_ITALIC_EXTRA_BOLD: UInt = 0xau

const val WIA_PRINT_FONT_SMALL_ITALIC: UInt = 0xbu

const val WIA_PRINT_FONT_LARGE: UInt = 0xcu

const val WIA_PRINT_FONT_LARGE_BOLD: UInt = 0xdu

const val WIA_PRINT_FONT_LARGE_EXTRA_BOLD: UInt = 0xeu

const val WIA_PRINT_FONT_LARGE_ITALIC_BOLD: UInt = 0xfu

const val WIA_PRINT_FONT_LARGE_ITALIC_EXTRA_BOLD: UInt = 0x10u

const val WIA_PRINT_FONT_LARGE_ITALIC: UInt = 0x11u

const val WIA_ALARM_NONE: UInt = 0x0u

const val WIA_ALARM_BEEP1: UInt = 0x1u

const val WIA_ALARM_BEEP2: UInt = 0x2u

const val WIA_ALARM_BEEP3: UInt = 0x3u

const val WIA_ALARM_BEEP4: UInt = 0x4u

const val WIA_ALARM_BEEP5: UInt = 0x5u

const val WIA_ALARM_BEEP6: UInt = 0x6u

const val WIA_ALARM_BEEP7: UInt = 0x7u

const val WIA_ALARM_BEEP8: UInt = 0x8u

const val WIA_ALARM_BEEP9: UInt = 0x9u

const val WIA_ALARM_BEEP10: UInt = 0xau

const val WIA_PRIVATE_DEVPROP: UInt = 0x9802u

const val WIA_PRIVATE_ITEMPROP: UInt = 0x11802u

val WiaImgFmt_UNDEFINED: CValue<GUID> get() = guidOf(0xb96b3ca9u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_RAWRGB: CValue<GUID> get() = guidOf(0xbca48b55u, 0xf272u, 0x4371u, 0xb0f14a150d057bb4uL)

val WiaImgFmt_MEMORYBMP: CValue<GUID> get() = guidOf(0xb96b3caau, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_BMP: CValue<GUID> get() = guidOf(0xb96b3cabu, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_EMF: CValue<GUID> get() = guidOf(0xb96b3cacu, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_WMF: CValue<GUID> get() = guidOf(0xb96b3cadu, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_JPEG: CValue<GUID> get() = guidOf(0xb96b3caeu, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_PNG: CValue<GUID> get() = guidOf(0xb96b3cafu, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_GIF: CValue<GUID> get() = guidOf(0xb96b3cb0u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_TIFF: CValue<GUID> get() = guidOf(0xb96b3cb1u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_EXIF: CValue<GUID> get() = guidOf(0xb96b3cb2u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_PHOTOCD: CValue<GUID> get() = guidOf(0xb96b3cb3u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_FLASHPIX: CValue<GUID> get() = guidOf(0xb96b3cb4u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_ICO: CValue<GUID> get() = guidOf(0xb96b3cb5u, 0x728u, 0x11d3u, 0x9d7b0000f81ef32euL)

val WiaImgFmt_CIFF: CValue<GUID> get() = guidOf(0x9821a8abu, 0x3a7eu, 0x4215u, 0x94e0d27a460c03b2uL)

val WiaImgFmt_PICT: CValue<GUID> get() = guidOf(0xa6bc85d8u, 0x6b3eu, 0x40eeu, 0xa95c25d482e41adcuL)

val WiaImgFmt_JPEG2K: CValue<GUID> get() = guidOf(0x344ee2b2u, 0x39dbu, 0x4ddeu, 0x8173c4b75f8f1e49uL)

val WiaImgFmt_JPEG2KX: CValue<GUID> get() = guidOf(0x43e14614u, 0xc80au, 0x4850u, 0xbaf34b152dc8da27uL)

val WiaImgFmt_RAW: CValue<GUID> get() = guidOf(0x6f120719u, 0xf1a8u, 0x4e07u, 0x9ade9b64c63a3dccuL)

val WiaImgFmt_JBIG: CValue<GUID> get() = guidOf(0x41e8dd92u, 0x2f0au, 0x43d4u, 0x8636f1614ba11e46uL)

val WiaImgFmt_JBIG2: CValue<GUID> get() = guidOf(0xbb8e7e67u, 0x283cu, 0x4235u, 0x9e590b9bf94ca687uL)

val WiaImgFmt_RTF: CValue<GUID> get() = guidOf(0x573dd6a3u, 0x4834u, 0x432du, 0xa9b5e198dd9e890duL)

val WiaImgFmt_XML: CValue<GUID> get() = guidOf(0xb9171457u, 0xdac8u, 0x4884u, 0xb39315b471d5f07euL)

val WiaImgFmt_HTML: CValue<GUID> get() = guidOf(0xc99a4e62u, 0x99deu, 0x4a94u, 0xacca71956ac2977duL)

val WiaImgFmt_TXT: CValue<GUID> get() = guidOf(0xfafd4d82u, 0x723fu, 0x421fu, 0x931830501ac44b59uL)

val WiaImgFmt_PDFA: CValue<GUID> get() = guidOf(0x9980bd5bu, 0x3463u, 0x43c7u, 0xbdca3caa146f229fuL)

val WiaImgFmt_XPS: CValue<GUID> get() = guidOf(0x700b4a0fu, 0x2011u, 0x411cu, 0xb430d1e0b2e10b28uL)

val WiaImgFmt_OXPS: CValue<GUID> get() = guidOf(0x2c7b1240u, 0xc14du, 0x4109u, 0x975504b89025153auL)

val WiaImgFmt_CSV: CValue<GUID> get() = guidOf(0x355bda24u, 0x5a9fu, 0x4494u, 0x80dcbe752cecbc8cuL)

val WiaImgFmt_MPG: CValue<GUID> get() = guidOf(0xecd757e4u, 0xd2ecu, 0x4f57u, 0x955dbcf8a97c4e52uL)

val WiaImgFmt_AVI: CValue<GUID> get() = guidOf(0x32f8ca14u, 0x87cu, 0x4908u, 0xb7c46757fe7e90abuL)

val WiaAudFmt_WAV: CValue<GUID> get() = guidOf(0xf818e146u, 0x7afu, 0x40ffu, 0xae55be8f2c065dbeuL)

val WiaAudFmt_MP3: CValue<GUID> get() = guidOf(0xfbc71fbu, 0x43bfu, 0x49f2u, 0x9190e6fecff37e54uL)

val WiaAudFmt_AIFF: CValue<GUID> get() = guidOf(0x66e2bf4fu, 0xb6fcu, 0x443fu, 0x94c82f33c8a65aafuL)

val WiaAudFmt_WMA: CValue<GUID> get() = guidOf(0xd61d6413u, 0x8bc2u, 0x438fu, 0x93ad21bd484db6a1uL)

val WiaImgFmt_ASF: CValue<GUID> get() = guidOf(0x8d948ee9u, 0xd0aau, 0x4a12u, 0x9d9a9cc5de36199buL)

val WiaImgFmt_SCRIPT: CValue<GUID> get() = guidOf(0xfe7d6c53u, 0x2dacu, 0x446au, 0xb0bdd73e21e924c9uL)

val WiaImgFmt_EXEC: CValue<GUID> get() = guidOf(0x485da097u, 0x141eu, 0x4aa5u, 0xbb3ba5618d95d02buL)

val WiaImgFmt_UNICODE16: CValue<GUID> get() = guidOf(0x1b7639b6u, 0x6357u, 0x47d1u, 0x9a0712452dc073e9uL)

val WiaImgFmt_DPOF: CValue<GUID> get() = guidOf(0x369eeeabu, 0xa0e8u, 0x45cau, 0x86a6a83ce5697e28uL)

val WiaImgFmt_XMLBAR: CValue<GUID> get() = guidOf(0x6235701cu, 0x3a98u, 0x484cu, 0xb2a8fdffd87e6b16uL)

val WiaImgFmt_RAWBAR: CValue<GUID> get() = guidOf(0xda63f833u, 0xd26eu, 0x451eu, 0x90d2ea55a1365d62uL)

val WiaImgFmt_XMLPAT: CValue<GUID> get() = guidOf(0xf8986f55u, 0xf052u, 0x460du, 0x95233a7dfedbb33cuL)

val WiaImgFmt_RAWPAT: CValue<GUID> get() = guidOf(0x7760507cu, 0x5064u, 0x400cu, 0x9a17575624d8824buL)

val WiaImgFmt_XMLMIC: CValue<GUID> get() = guidOf(0x2d164c61u, 0xb9aeu, 0x4b23u, 0x8973c7067e1fbd31uL)

val WiaImgFmt_RAWMIC: CValue<GUID> get() = guidOf(0x22c4f058u, 0xd88u, 0x409cu, 0xac1ceec12b0ea680uL)

val WIA_EVENT_DEVICE_DISCONNECTED: CValue<GUID> get() = guidOf(0x143e4e83u, 0x6497u, 0x11d2u, 0xa23100c04fa31809uL)

val WIA_EVENT_DEVICE_CONNECTED: CValue<GUID> get() = guidOf(0xa28bbadeu, 0x64b6u, 0x11d2u, 0xa23100c04fa31809uL)

val WIA_EVENT_ITEM_DELETED: CValue<GUID> get() = guidOf(0x1d22a559u, 0xe14fu, 0x11d2u, 0xb32600c04f68ce61uL)

val WIA_EVENT_ITEM_CREATED: CValue<GUID> get() = guidOf(0x4c8f4ef5u, 0xe14fu, 0x11d2u, 0xb32600c04f68ce61uL)

val WIA_EVENT_TREE_UPDATED: CValue<GUID> get() = guidOf(0xc9859b91u, 0x4ab2u, 0x4cd6u, 0xa1fc582eec55e585uL)

val WIA_EVENT_VOLUME_INSERT: CValue<GUID> get() = guidOf(0x9638bbfdu, 0xd1bdu, 0x11d2u, 0xb31f00c04f68ce61uL)

val WIA_EVENT_SCAN_IMAGE: CValue<GUID> get() = guidOf(0xa6c5a715u, 0x8c6eu, 0x11d2u, 0x977a0000f87a926fuL)

val WIA_EVENT_SCAN_PRINT_IMAGE: CValue<GUID> get() = guidOf(0xb441f425u, 0x8c6eu, 0x11d2u, 0x977a0000f87a926fuL)

val WIA_EVENT_SCAN_FAX_IMAGE: CValue<GUID> get() = guidOf(0xc00eb793u, 0x8c6eu, 0x11d2u, 0x977a0000f87a926fuL)

val WIA_EVENT_SCAN_OCR_IMAGE: CValue<GUID> get() = guidOf(0x9d095b89u, 0x37d6u, 0x4877u, 0xafed62a297dc6dbeuL)

val WIA_EVENT_SCAN_EMAIL_IMAGE: CValue<GUID> get() = guidOf(0xc686dceeu, 0x54f2u, 0x419eu, 0x9a272fc7f2e98f9euL)

val WIA_EVENT_SCAN_FILM_IMAGE: CValue<GUID> get() = guidOf(0x9b2b662cu, 0x6185u, 0x438cu, 0xb68be39ee25e71cbuL)

val WIA_EVENT_SCAN_IMAGE2: CValue<GUID> get() = guidOf(0xfc4767c1u, 0xc8b3u, 0x48a2u, 0x9cfa2e90cb3d3590uL)

val WIA_EVENT_SCAN_IMAGE3: CValue<GUID> get() = guidOf(0x154e27beu, 0xb617u, 0x4653u, 0xacc50fd7bd4c65ceuL)

val WIA_EVENT_SCAN_IMAGE4: CValue<GUID> get() = guidOf(0xa65b704au, 0x7f3cu, 0x4447u, 0xa75d8a26dfca1fdfuL)

val WIA_EVENT_STORAGE_CREATED: CValue<GUID> get() = guidOf(0x353308b2u, 0xfe73u, 0x46c8u, 0x895efa4551ccc85auL)

val WIA_EVENT_STORAGE_DELETED: CValue<GUID> get() = guidOf(0x5e41e75eu, 0x9390u, 0x44c5u, 0x9a51e47019e390cfuL)

val WIA_EVENT_STI_PROXY: CValue<GUID> get() = guidOf(0xd711f81fu, 0x1f0du, 0x422du, 0x8641927d1b93e5e5uL)

val WIA_EVENT_CANCEL_IO: CValue<GUID> get() = guidOf(0xc860f7b8u, 0x9ccdu, 0x41eau, 0xbbbf4dd09c5b1795uL)

val WIA_EVENT_POWER_SUSPEND: CValue<GUID> get() = guidOf(0xa0922ff9u, 0xc3b4u, 0x411cu, 0x9e2903a66993d2beuL)

val WIA_EVENT_POWER_RESUME: CValue<GUID> get() = guidOf(0x618f153eu, 0xf686u, 0x4350u, 0x96344115a304830cuL)

val WIA_EVENT_HANDLER_NO_ACTION: CValue<GUID> get() = guidOf(0xe0372b7du, 0xe115u, 0x4525u, 0xbc55b629e68c745auL)

val WIA_EVENT_HANDLER_PROMPT: CValue<GUID> get() = guidOf(0x5f4baad0u, 0x4d59u, 0x4fcdu, 0xb213783ce7a92f22uL)

val WIA_EVENT_DEVICE_NOT_READY: CValue<GUID> get() = guidOf(0xd8962d7eu, 0xe4dcu, 0x4b4du, 0xba29668a87f42e6fuL)

val WIA_EVENT_DEVICE_READY: CValue<GUID> get() = guidOf(0x7523ec6cu, 0x988bu, 0x419eu, 0x9a0a425ac31b37dcuL)

val WIA_EVENT_FLATBED_LID_OPEN: CValue<GUID> get() = guidOf(0xba0a0623u, 0x437du, 0x4f03u, 0xa97d7793b123113cuL)

val WIA_EVENT_FLATBED_LID_CLOSED: CValue<GUID> get() = guidOf(0xf879af0fu, 0x9b29u, 0x4283u, 0xad95d412164d39a9uL)

val WIA_EVENT_FEEDER_LOADED: CValue<GUID> get() = guidOf(0xcc8d701eu, 0x9abau, 0x481du, 0xbf7478f763dc342auL)

val WIA_EVENT_FEEDER_EMPTIED: CValue<GUID> get() = guidOf(0xe70b4b82u, 0x6ddau, 0x46bbu, 0x8ff953ceb1a03e35uL)

val WIA_EVENT_COVER_OPEN: CValue<GUID> get() = guidOf(0x19a12136u, 0xfa1cu, 0x4f66u, 0x900f8f914ec74ec9uL)

val WIA_EVENT_COVER_CLOSED: CValue<GUID> get() = guidOf(0x6714a1e6u, 0xe285u, 0x468cu, 0x9b8cda7dc4cbaa05uL)

val WIA_CMD_SYNCHRONIZE: CValue<GUID> get() = guidOf(0x9b26b7b2u, 0xacadu, 0x11d2u, 0xa09300c04f72dc3cuL)

val WIA_CMD_TAKE_PICTURE: CValue<GUID> get() = guidOf(0xaf933cacu, 0xacadu, 0x11d2u, 0xa09300c04f72dc3cuL)

val WIA_CMD_DELETE_ALL_ITEMS: CValue<GUID> get() = guidOf(0xe208c170u, 0xacadu, 0x11d2u, 0xa09300c04f72dc3cuL)

val WIA_CMD_CHANGE_DOCUMENT: CValue<GUID> get() = guidOf(0x4e725b0u, 0xacaeu, 0x11d2u, 0xa09300c04f72dc3cuL)

val WIA_CMD_UNLOAD_DOCUMENT: CValue<GUID> get() = guidOf(0x1f3b3d8eu, 0xacaeu, 0x11d2u, 0xa09300c04f72dc3cuL)

val WIA_CMD_DIAGNOSTIC: CValue<GUID> get() = guidOf(0x10ff52f5u, 0xde04u, 0x4cf0u, 0xa5ad691f8dce0141uL)

val WIA_CMD_FORMAT: CValue<GUID> get() = guidOf(0xc3a693aau, 0xf788u, 0x4d34u, 0xa5b0be7190759a24uL)

val WIA_CMD_DELETE_DEVICE_TREE: CValue<GUID> get() = guidOf(0x73815942u, 0xdbeau, 0x11d2u, 0x841600c04fa36145uL)

val WIA_CMD_BUILD_DEVICE_TREE: CValue<GUID> get() = guidOf(0x9cba5ce0u, 0xdbeau, 0x11d2u, 0x841600c04fa36145uL)

val WIA_CMD_START_FEEDER: CValue<GUID> get() = guidOf(0x5a9df6c9u, 0x5f2du, 0x4a39u, 0x9d6c00456d047f00uL)

val WIA_CMD_STOP_FEEDER: CValue<GUID> get() = guidOf(0xd847b06du, 0x3905u, 0x459cu, 0x95099b29cdb691e7uL)

val WIA_CMD_PAUSE_FEEDER: CValue<GUID> get() = guidOf(0x50985e4du, 0xa5b2u, 0x4b71u, 0x9c956d7d7c469a43uL)

const val BASE_VAL_WIA_ERROR: UInt = 0x0u

const val BASE_VAL_WIA_SUCCESS: UInt = 0x0u

const val WIA_ERROR_GENERAL_ERROR: Int = -2145320959

const val WIA_ERROR_PAPER_JAM: Int = -2145320958

const val WIA_ERROR_PAPER_EMPTY: Int = -2145320957

const val WIA_ERROR_PAPER_PROBLEM: Int = -2145320956

const val WIA_ERROR_OFFLINE: Int = -2145320955

const val WIA_ERROR_BUSY: Int = -2145320954

const val WIA_ERROR_WARMING_UP: Int = -2145320953

const val WIA_ERROR_USER_INTERVENTION: Int = -2145320952

const val WIA_ERROR_ITEM_DELETED: Int = -2145320951

const val WIA_ERROR_DEVICE_COMMUNICATION: Int = -2145320950

const val WIA_ERROR_INVALID_COMMAND: Int = -2145320949

const val WIA_ERROR_INCORRECT_HARDWARE_SETTING: Int = -2145320948

const val WIA_ERROR_DEVICE_LOCKED: Int = -2145320947

const val WIA_ERROR_EXCEPTION_IN_DRIVER: Int = -2145320946

const val WIA_ERROR_INVALID_DRIVER_RESPONSE: Int = -2145320945

const val WIA_ERROR_COVER_OPEN: Int = -2145320944

const val WIA_ERROR_LAMP_OFF: Int = -2145320943

const val WIA_ERROR_DESTINATION: Int = -2145320942

const val WIA_ERROR_NETWORK_RESERVATION_FAILED: Int = -2145320941

const val WIA_ERROR_MULTI_FEED: Int = -2145320940

const val WIA_ERROR_MAXIMUM_PRINTER_ENDORSER_COUNTER: Int = -2145320939

const val WIA_STATUS_END_OF_MEDIA: Int = 2162689

const val WIA_STATUS_WARMING_UP: Int = 2162690

const val WIA_STATUS_CALIBRATING: Int = 2162691

const val WIA_STATUS_RESERVING_NETWORK_DEVICE: Int = 2162694

const val WIA_STATUS_NETWORK_DEVICE_RESERVED: Int = 2162695

const val WIA_STATUS_CLEAR: Int = 2162696

const val WIA_STATUS_SKIP_ITEM: Int = 2162697

const val WIA_STATUS_NOT_HANDLED: Int = 2162698

const val WIA_S_CHANGE_DEVICE: Int = 2162699

const val WIA_S_NO_DEVICE_AVAILABLE: Int = -2145320939

const val WIA_SELECT_DEVICE_NODEFAULT: UInt = 0x1u

const val WIA_DEVICE_DIALOG_SINGLE_IMAGE: UInt = 0x2u

const val WIA_DEVICE_DIALOG_USE_COMMON_UI: UInt = 0x4u

const val WIA_REGISTER_EVENT_CALLBACK: UInt = 0x1u

const val WIA_UNREGISTER_EVENT_CALLBACK: UInt = 0x2u

const val WIA_SET_DEFAULT_HANDLER: UInt = 0x4u

const val WIA_NOTIFICATION_EVENT: UInt = 0x1u

const val WIA_ACTION_EVENT: UInt = 0x2u

const val WIA_LINE_ORDER_TOP_TO_BOTTOM: UInt = 0x1u

const val WIA_LINE_ORDER_BOTTOM_TO_TOP: UInt = 0x2u

const val WIA_IS_DEFAULT_HANDLER: UInt = 0x1u

const val WIA_EVENT_DEVICE_DISCONNECTED_STR: String = "Device Disconnected"

const val WIA_EVENT_DEVICE_CONNECTED_STR: String = "Device Connected"

const val TYMED_CALLBACK: UInt = 0x80u

const val TYMED_MULTIPAGE_FILE: UInt = 0x100u

const val TYMED_MULTIPAGE_CALLBACK: UInt = 0x200u

const val IT_MSG_DATA_HEADER: UInt = 0x1u

const val IT_MSG_DATA: UInt = 0x2u

const val IT_MSG_STATUS: UInt = 0x3u

const val IT_MSG_TERMINATION: UInt = 0x4u

const val IT_MSG_NEW_PAGE: UInt = 0x5u

const val IT_MSG_FILE_PREVIEW_DATA: UInt = 0x6u

const val IT_MSG_FILE_PREVIEW_DATA_HEADER: UInt = 0x7u

const val IT_STATUS_TRANSFER_FROM_DEVICE: UInt = 0x1u

const val IT_STATUS_PROCESSING_DATA: UInt = 0x2u

const val IT_STATUS_TRANSFER_TO_CLIENT: UInt = 0x4u

const val IT_STATUS_MASK: UInt = 0x7u

const val WIA_TRANSFER_ACQUIRE_CHILDREN: UInt = 0x1u

const val WIA_TRANSFER_MSG_STATUS: UInt = 0x1u

const val WIA_TRANSFER_MSG_END_OF_STREAM: UInt = 0x2u

const val WIA_TRANSFER_MSG_END_OF_TRANSFER: UInt = 0x3u

const val WIA_TRANSFER_MSG_DEVICE_STATUS: UInt = 0x5u

const val WIA_TRANSFER_MSG_NEW_PAGE: UInt = 0x6u

const val WIA_MAJOR_EVENT_DEVICE_CONNECT: UInt = 0x1u

const val WIA_MAJOR_EVENT_DEVICE_DISCONNECT: UInt = 0x2u

const val WIA_MAJOR_EVENT_PICTURE_TAKEN: UInt = 0x3u

const val WIA_MAJOR_EVENT_PICTURE_DELETED: UInt = 0x4u

const val WIA_DEVICE_NOT_CONNECTED: UInt = 0x0u

const val WIA_DEVICE_CONNECTED: UInt = 0x1u

const val WIA_DEVICE_COMMANDS: UInt = 0x1u

const val WIA_DEVICE_EVENTS: UInt = 0x2u

const val WIA_DEVINFO_ENUM_ALL: UInt = 0xfu

const val WIA_DEVINFO_ENUM_LOCAL: UInt = 0x10u

const val WiaItemTypeFree: UInt = 0x0u

const val WiaItemTypeImage: UInt = 0x1u

const val WiaItemTypeFile: UInt = 0x2u

const val WiaItemTypeFolder: UInt = 0x4u

const val WiaItemTypeRoot: UInt = 0x8u

const val WiaItemTypeAnalyze: UInt = 0x10u

const val WiaItemTypeAudio: UInt = 0x20u

const val WiaItemTypeDevice: UInt = 0x40u

const val WiaItemTypeDeleted: UInt = 0x80u

const val WiaItemTypeDisconnected: UInt = 0x100u

const val WiaItemTypeHPanorama: UInt = 0x200u

const val WiaItemTypeVPanorama: UInt = 0x400u

const val WiaItemTypeBurst: UInt = 0x800u

const val WiaItemTypeStorage: UInt = 0x1000u

const val WiaItemTypeTransfer: UInt = 0x2000u

const val WiaItemTypeGenerated: UInt = 0x4000u

const val WiaItemTypeHasAttachments: UInt = 0x8000u

const val WiaItemTypeVideo: UInt = 0x10000u

const val WiaItemTypeRemoved: UInt = 0x80000000u

const val WiaItemTypeDocument: UInt = 0x40000u

const val WiaItemTypeProgrammableDataSource: UInt = 0x80000u

const val WiaItemTypeMask: UInt = 0x800fffffu

const val WIA_MAX_CTX_SIZE: UInt = 0x1000000u

const val WIA_PROP_READ: UInt = 0x1u

const val WIA_PROP_WRITE: UInt = 0x2u

const val WIA_PROP_SYNC_REQUIRED: UInt = 0x4u

const val WIA_PROP_NONE: UInt = 0x8u

const val WIA_PROP_RANGE: UInt = 0x10u

const val WIA_PROP_LIST: UInt = 0x20u

const val WIA_PROP_FLAG: UInt = 0x40u

const val WIA_PROP_CACHEABLE: UInt = 0x10000u

const val COPY_PARENT_PROPERTY_VALUES: UInt = 0x40000000u

const val WIA_ITEM_CAN_BE_DELETED: UInt = 0x80u

const val WIA_ITEM_READ: UInt = 0x1u

const val WIA_ITEM_WRITE: UInt = 0x2u

const val WIA_RANGE_MIN: UInt = 0x0u

const val WIA_RANGE_NOM: UInt = 0x1u

const val WIA_RANGE_MAX: UInt = 0x2u

const val WIA_RANGE_STEP: UInt = 0x3u

const val WIA_RANGE_NUM_ELEMS: UInt = 0x4u

const val WIA_LIST_COUNT: UInt = 0x0u

const val WIA_LIST_NOM: UInt = 0x1u

const val WIA_LIST_VALUES: UInt = 0x2u

const val WIA_LIST_NUM_ELEMS: UInt = 0x2u

const val WIA_FLAG_NOM: UInt = 0x0u

const val WIA_FLAG_VALUES: UInt = 0x1u

const val WIA_FLAG_NUM_ELEMS: UInt = 0x2u

const val WIA_DIP_FIRST: UInt = 0x2u

const val WIA_IPA_FIRST: UInt = 0x1002u

const val WIA_DPF_FIRST: UInt = 0xd02u

const val WIA_IPS_FIRST: UInt = 0x1802u

const val WIA_DPS_FIRST: UInt = 0xc02u

const val WIA_IPC_FIRST: UInt = 0x1402u

const val WIA_NUM_IPC: UInt = 0x9u

const val WIA_RESERVED_FOR_NEW_PROPS: UInt = 0x400u

const val WHITEBALANCE_MANUAL: UInt = 0x1u

const val WHITEBALANCE_AUTO: UInt = 0x2u

const val WHITEBALANCE_ONEPUSH_AUTO: UInt = 0x3u

const val WHITEBALANCE_DAYLIGHT: UInt = 0x4u

const val WHITEBALANCE_FLORESCENT: UInt = 0x5u

const val WHITEBALANCE_TUNGSTEN: UInt = 0x6u

const val WHITEBALANCE_FLASH: UInt = 0x7u

const val FOCUSMODE_MANUAL: UInt = 0x1u

const val FOCUSMODE_AUTO: UInt = 0x2u

const val FOCUSMODE_MACROAUTO: UInt = 0x3u

const val EXPOSUREMETERING_AVERAGE: UInt = 0x1u

const val EXPOSUREMETERING_CENTERWEIGHT: UInt = 0x2u

const val EXPOSUREMETERING_MULTISPOT: UInt = 0x3u

const val EXPOSUREMETERING_CENTERSPOT: UInt = 0x4u

const val FLASHMODE_AUTO: UInt = 0x1u

const val FLASHMODE_OFF: UInt = 0x2u

const val FLASHMODE_FILL: UInt = 0x3u

const val FLASHMODE_REDEYE_AUTO: UInt = 0x4u

const val FLASHMODE_REDEYE_FILL: UInt = 0x5u

const val FLASHMODE_EXTERNALSYNC: UInt = 0x6u

const val EXPOSUREMODE_MANUAL: UInt = 0x1u

const val EXPOSUREMODE_AUTO: UInt = 0x2u

const val EXPOSUREMODE_APERTURE_PRIORITY: UInt = 0x3u

const val EXPOSUREMODE_SHUTTER_PRIORITY: UInt = 0x4u

const val EXPOSUREMODE_PROGRAM_CREATIVE: UInt = 0x5u

const val EXPOSUREMODE_PROGRAM_ACTION: UInt = 0x6u

const val EXPOSUREMODE_PORTRAIT: UInt = 0x7u

const val CAPTUREMODE_NORMAL: UInt = 0x1u

const val CAPTUREMODE_BURST: UInt = 0x2u

const val CAPTUREMODE_TIMELAPSE: UInt = 0x3u

const val EFFECTMODE_STANDARD: UInt = 0x1u

const val EFFECTMODE_BW: UInt = 0x2u

const val EFFECTMODE_SEPIA: UInt = 0x3u

const val FOCUSMETERING_CENTERSPOT: UInt = 0x1u

const val FOCUSMETERING_MULTISPOT: UInt = 0x2u

const val POWERMODE_LINE: UInt = 0x1u

const val POWERMODE_BATTERY: UInt = 0x2u

const val LEFT_JUSTIFIED: UInt = 0x0u

const val CENTERED: UInt = 0x1u

const val RIGHT_JUSTIFIED: UInt = 0x2u

const val TOP_JUSTIFIED: UInt = 0x0u

const val BOTTOM_JUSTIFIED: UInt = 0x2u

const val PORTRAIT: UInt = 0x0u

const val LANSCAPE: UInt = 0x1u

const val LANDSCAPE: UInt = 0x1u

const val ROT180: UInt = 0x2u

const val ROT270: UInt = 0x3u

const val MIRRORED: UInt = 0x1u

const val FEED: UInt = 0x1u

const val FLAT: UInt = 0x2u

const val DUP: UInt = 0x4u

const val DETECT_FLAT: UInt = 0x8u

const val DETECT_SCAN: UInt = 0x10u

const val DETECT_FEED: UInt = 0x20u

const val DETECT_DUP: UInt = 0x40u

const val DETECT_FEED_AVAIL: UInt = 0x80u

const val DETECT_DUP_AVAIL: UInt = 0x100u

const val FILM_TPA: UInt = 0x200u

const val DETECT_FILM_TPA: UInt = 0x400u

const val STOR: UInt = 0x800u

const val DETECT_STOR: UInt = 0x1000u

const val ADVANCED_DUP: UInt = 0x2000u

const val AUTO_SOURCE: UInt = 0x8000u

const val IMPRINTER: UInt = 0x10000u

const val ENDORSER: UInt = 0x20000u

const val BARCODE_READER: UInt = 0x40000u

const val PATCH_CODE_READER: UInt = 0x80000u

const val MICR_READER: UInt = 0x100000u

const val FEED_READY: UInt = 0x1u

const val FLAT_READY: UInt = 0x2u

const val DUP_READY: UInt = 0x4u

const val FLAT_COVER_UP: UInt = 0x8u

const val PATH_COVER_UP: UInt = 0x10u

const val PAPER_JAM: UInt = 0x20u

const val FILM_TPA_READY: UInt = 0x40u

const val STORAGE_READY: UInt = 0x80u

const val STORAGE_FULL: UInt = 0x100u

const val MULTIPLE_FEED: UInt = 0x200u

const val DEVICE_ATTENTION: UInt = 0x400u

const val LAMP_ERR: UInt = 0x800u

const val IMPRINTER_READY: UInt = 0x1000u

const val ENDORSER_READY: UInt = 0x2000u

const val BARCODE_READER_READY: UInt = 0x4000u

const val PATCH_CODE_READER_READY: UInt = 0x8000u

const val MICR_READER_READY: UInt = 0x10000u

const val FEEDER: UInt = 0x1u

const val FLATBED: UInt = 0x2u

const val DUPLEX: UInt = 0x4u

const val FRONT_FIRST: UInt = 0x8u

const val BACK_FIRST: UInt = 0x10u

const val FRONT_ONLY: UInt = 0x20u

const val BACK_ONLY: UInt = 0x40u

const val NEXT_PAGE: UInt = 0x80u

const val PREFEED: UInt = 0x100u

const val AUTO_ADVANCE: UInt = 0x200u

const val ADVANCED_DUPLEX: UInt = 0x400u

const val LIGHT_SOURCE_PRESENT_DETECT: UInt = 0x1u

const val LIGHT_SOURCE_PRESENT: UInt = 0x2u

const val LIGHT_SOURCE_DETECT_READY: UInt = 0x4u

const val LIGHT_SOURCE_READY: UInt = 0x8u

const val TRANSPARENCY_DYNAMIC_FRAME_SUPPORT: UInt = 0x1u

const val TRANSPARENCY_STATIC_FRAME_SUPPORT: UInt = 0x2u

const val LIGHT_SOURCE_SELECT: UInt = 0x1u

const val LIGHT_SOURCE_POSITIVE: UInt = 0x2u

const val LIGHT_SOURCE_NEGATIVE: UInt = 0x4u

const val WIA_SCAN_AHEAD_ALL: UInt = 0x0u

const val ALL_PAGES: UInt = 0x0u

const val WIA_FINAL_SCAN: UInt = 0x0u

const val WIA_PREVIEW_SCAN: UInt = 0x1u

const val WIA_SHOW_PREVIEW_CONTROL: UInt = 0x0u

const val WIA_DONT_SHOW_PREVIEW_CONTROL: UInt = 0x1u

const val WIA_ENDORSER_TOK_DATE: String = "\$DATE\$"

const val WIA_ENDORSER_TOK_TIME: String = "\$TIME\$"

const val WIA_ENDORSER_TOK_PAGE_COUNT: String = "\$PAGE_COUNT\$"

const val WIA_ENDORSER_TOK_DAY: String = "\$DAY\$"

const val WIA_ENDORSER_TOK_MONTH: String = "\$MONTH\$"

const val WIA_ENDORSER_TOK_YEAR: String = "\$YEAR\$"

const val WIA_PAGE_A4: UInt = 0x0u

const val WIA_PAGE_LETTER: UInt = 0x1u

const val WIA_PAGE_CUSTOM: UInt = 0x2u

const val WIA_PAGE_USLEGAL: UInt = 0x3u

const val WIA_PAGE_USLETTER: UInt = 0x1u

const val WIA_PAGE_USLEDGER: UInt = 0x4u

const val WIA_PAGE_USSTATEMENT: UInt = 0x5u

const val WIA_PAGE_BUSINESSCARD: UInt = 0x6u

const val WIA_PAGE_ISO_A0: UInt = 0x7u

const val WIA_PAGE_ISO_A1: UInt = 0x8u

const val WIA_PAGE_ISO_A2: UInt = 0x9u

const val WIA_PAGE_ISO_A3: UInt = 0xau

const val WIA_PAGE_ISO_A4: UInt = 0x0u

const val WIA_PAGE_ISO_A5: UInt = 0xbu

const val WIA_PAGE_ISO_A6: UInt = 0xcu

const val WIA_PAGE_ISO_A7: UInt = 0xdu

const val WIA_PAGE_ISO_A8: UInt = 0xeu

const val WIA_PAGE_ISO_A9: UInt = 0xfu

const val WIA_PAGE_ISO_A10: UInt = 0x10u

const val WIA_PAGE_ISO_B0: UInt = 0x11u

const val WIA_PAGE_ISO_B1: UInt = 0x12u

const val WIA_PAGE_ISO_B2: UInt = 0x13u

const val WIA_PAGE_ISO_B3: UInt = 0x14u

const val WIA_PAGE_ISO_B4: UInt = 0x15u

const val WIA_PAGE_ISO_B5: UInt = 0x16u

const val WIA_PAGE_ISO_B6: UInt = 0x17u

const val WIA_PAGE_ISO_B7: UInt = 0x18u

const val WIA_PAGE_ISO_B8: UInt = 0x19u

const val WIA_PAGE_ISO_B9: UInt = 0x1au

const val WIA_PAGE_ISO_B10: UInt = 0x1bu

const val WIA_PAGE_ISO_C0: UInt = 0x1cu

const val WIA_PAGE_ISO_C1: UInt = 0x1du

const val WIA_PAGE_ISO_C2: UInt = 0x1eu

const val WIA_PAGE_ISO_C3: UInt = 0x1fu

const val WIA_PAGE_ISO_C4: UInt = 0x20u

const val WIA_PAGE_ISO_C5: UInt = 0x21u

const val WIA_PAGE_ISO_C6: UInt = 0x22u

const val WIA_PAGE_ISO_C7: UInt = 0x23u

const val WIA_PAGE_ISO_C8: UInt = 0x24u

const val WIA_PAGE_ISO_C9: UInt = 0x25u

const val WIA_PAGE_ISO_C10: UInt = 0x26u

const val WIA_PAGE_JIS_B0: UInt = 0x27u

const val WIA_PAGE_JIS_B1: UInt = 0x28u

const val WIA_PAGE_JIS_B2: UInt = 0x29u

const val WIA_PAGE_JIS_B3: UInt = 0x2au

const val WIA_PAGE_JIS_B4: UInt = 0x2bu

const val WIA_PAGE_JIS_B5: UInt = 0x2cu

const val WIA_PAGE_JIS_B6: UInt = 0x2du

const val WIA_PAGE_JIS_B7: UInt = 0x2eu

const val WIA_PAGE_JIS_B8: UInt = 0x2fu

const val WIA_PAGE_JIS_B9: UInt = 0x30u

const val WIA_PAGE_JIS_B10: UInt = 0x31u

const val WIA_PAGE_JIS_2A: UInt = 0x32u

const val WIA_PAGE_JIS_4A: UInt = 0x33u

const val WIA_PAGE_DIN_2B: UInt = 0x34u

const val WIA_PAGE_DIN_4B: UInt = 0x35u

const val WIA_PAGE_AUTO: UInt = 0x64u

const val WIA_PAGE_CUSTOM_BASE: UInt = 0x8000u

const val WIA_COMPRESSION_NONE: UInt = 0x0u

const val WIA_COMPRESSION_BI_RLE4: UInt = 0x1u

const val WIA_COMPRESSION_BI_RLE8: UInt = 0x2u

const val WIA_COMPRESSION_G3: UInt = 0x3u

const val WIA_COMPRESSION_G4: UInt = 0x4u

const val WIA_COMPRESSION_JPEG: UInt = 0x5u

const val WIA_COMPRESSION_JBIG: UInt = 0x6u

const val WIA_COMPRESSION_JPEG2K: UInt = 0x7u

const val WIA_COMPRESSION_PNG: UInt = 0x8u

const val WIA_COMPRESSION_AUTO: UInt = 0x64u

const val WIA_PACKED_PIXEL: UInt = 0x0u

const val WIA_PLANAR: UInt = 0x1u

const val WIA_DATA_THRESHOLD: UInt = 0x0u

const val WIA_DATA_DITHER: UInt = 0x1u

const val WIA_DATA_GRAYSCALE: UInt = 0x2u

const val WIA_DATA_COLOR: UInt = 0x3u

const val WIA_DATA_COLOR_THRESHOLD: UInt = 0x4u

const val WIA_DATA_COLOR_DITHER: UInt = 0x5u

const val WIA_DATA_RAW_RGB: UInt = 0x6u

const val WIA_DATA_RAW_BGR: UInt = 0x7u

const val WIA_DATA_RAW_YUV: UInt = 0x8u

const val WIA_DATA_RAW_YUVK: UInt = 0x9u

const val WIA_DATA_RAW_CMY: UInt = 0xau

const val WIA_DATA_RAW_CMYK: UInt = 0xbu

const val WIA_DATA_AUTO: UInt = 0x64u

const val WIA_DEPTH_AUTO: UInt = 0x0u

const val WIA_PHOTO_WHITE_1: UInt = 0x0u

const val WIA_PHOTO_WHITE_0: UInt = 0x1u

const val WIA_PROPPAGE_SCANNER_ITEM_GENERAL: UInt = 0x1u

const val WIA_PROPPAGE_CAMERA_ITEM_GENERAL: UInt = 0x2u

const val WIA_PROPPAGE_DEVICE_GENERAL: UInt = 0x4u

const val WIA_INTENT_NONE: UInt = 0x0u

const val WIA_INTENT_IMAGE_TYPE_COLOR: UInt = 0x1u

const val WIA_INTENT_IMAGE_TYPE_GRAYSCALE: UInt = 0x2u

const val WIA_INTENT_IMAGE_TYPE_TEXT: UInt = 0x4u

const val WIA_INTENT_IMAGE_TYPE_MASK: UInt = 0xfu

const val WIA_INTENT_MINIMIZE_SIZE: UInt = 0x10000u

const val WIA_INTENT_MAXIMIZE_QUALITY: UInt = 0x20000u

const val WIA_INTENT_BEST_PREVIEW: UInt = 0x40000u

const val WIA_INTENT_SIZE_MASK: UInt = 0xf0000u

const val WIA_NUM_DIP: UInt = 0x10u

const val SHELLEX_WIAUIEXTENSION_NAME: String = "WiaDialogExtensionHandlers"

const val CFSTR_WIAITEMNAMES: String = "WIAItemNames"

const val CFSTR_WIAITEMPTR: String = "WIAItemPointer"

val GUID_DEVINTERFACE_IMAGE: CValue<GUID> get() = guidOf(0x6bdd1fc6u, 0x810fu, 0x11d0u, 0xbec708002be2092fuL)

const val MAX_IO_HANDLES: UInt = 0x10u

const val MAX_RESERVED: UInt = 0x4u

const val MAX_ANSI_CHAR: UInt = 0xffu

const val BUS_TYPE_SCSI: UInt = 0xc8u

const val BUS_TYPE_USB: UInt = 0xc9u

const val BUS_TYPE_PARALLEL: UInt = 0xcau

const val BUS_TYPE_FIREWIRE: UInt = 0xcbu

const val SCAN_FIRST: UInt = 0xau

const val SCAN_NEXT: UInt = 0x14u

const val SCAN_FINISHED: UInt = 0x1eu

const val SCANMODE_FINALSCAN: UInt = 0x0u

const val SCANMODE_PREVIEWSCAN: UInt = 0x1u

const val CMD_INITIALIZE: UInt = 0x64u

const val CMD_UNINITIALIZE: UInt = 0x65u

const val CMD_SETXRESOLUTION: UInt = 0x66u

const val CMD_SETYRESOLUTION: UInt = 0x67u

const val CMD_SETCONTRAST: UInt = 0x68u

const val CMD_SETINTENSITY: UInt = 0x69u

const val CMD_SETDATATYPE: UInt = 0x6au

const val CMD_SETDITHER: UInt = 0x6bu

const val CMD_SETMIRROR: UInt = 0x6cu

const val CMD_SETNEGATIVE: UInt = 0x6du

const val CMD_SETTONEMAP: UInt = 0x6eu

const val CMD_SETCOLORDITHER: UInt = 0x6fu

const val CMD_SETMATRIX: UInt = 0x70u

const val CMD_SETSPEED: UInt = 0x71u

const val CMD_SETFILTER: UInt = 0x72u

const val CMD_LOAD_ADF: UInt = 0x73u

const val CMD_UNLOAD_ADF: UInt = 0x74u

const val CMD_GETADFAVAILABLE: UInt = 0x75u

const val CMD_GETADFOPEN: UInt = 0x76u

const val CMD_GETADFREADY: UInt = 0x77u

const val CMD_GETADFHASPAPER: UInt = 0x78u

const val CMD_GETADFSTATUS: UInt = 0x79u

const val CMD_GETADFUNLOADREADY: UInt = 0x7au

const val CMD_GETTPAAVAILABLE: UInt = 0x7bu

const val CMD_GETTPAOPENED: UInt = 0x7cu

const val CMD_TPAREADY: UInt = 0x7du

const val CMD_SETLAMP: UInt = 0x7eu

const val CMD_SENDSCSICOMMAND: UInt = 0x7fu

const val CMD_STI_DEVICERESET: UInt = 0x80u

const val CMD_STI_GETSTATUS: UInt = 0x81u

const val CMD_STI_DIAGNOSTIC: UInt = 0x82u

const val CMD_RESETSCANNER: UInt = 0x83u

const val CMD_GETCAPABILITIES: UInt = 0x84u

const val CMD_GET_INTERRUPT_EVENT: UInt = 0x85u

const val CMD_SETGSDNAME: UInt = 0x86u

const val CMD_SETSCANMODE: UInt = 0x87u

const val CMD_SETSTIDEVICEHKEY: UInt = 0x88u

const val CMD_GETSUPPORTEDFILEFORMATS: UInt = 0x8au

const val CMD_GETSUPPORTEDMEMORYFORMATS: UInt = 0x8bu

const val CMD_SETFORMAT: UInt = 0x8cu

const val SUPPORT_COLOR: UInt = 0x1u

const val SUPPORT_BW: UInt = 0x2u

const val SUPPORT_GRAYSCALE: UInt = 0x4u

const val MCRO_ERROR_GENERAL_ERROR: UInt = 0x0u

const val MCRO_STATUS_OK: UInt = 0x1u

const val MCRO_ERROR_PAPER_JAM: UInt = 0x2u

const val MCRO_ERROR_PAPER_PROBLEM: UInt = 0x3u

const val MCRO_ERROR_PAPER_EMPTY: UInt = 0x4u

const val MCRO_ERROR_OFFLINE: UInt = 0x5u

const val MCRO_ERROR_USER_INTERVENTION: UInt = 0x6u

const val WIA_ORDER_RGB: UInt = 0x0u

const val WIA_ORDER_BGR: UInt = 0x1u

const val WiaItemTypeTwainCapabilityPassThrough: UInt = 0x20000u

const val ESC_TWAIN_CAPABILITY: UInt = 0x7d1u

const val ESC_TWAIN_PRIVATE_SUPPORTED_CAPS: UInt = 0x7d2u

const val WIAU_DEBUG_TSTR: String = "S"

const val g_dwDebugFlags: UInt = 0x0u

const val WIA_WSD_MANUFACTURER: UInt = 0x9802u

const val WIA_WSD_MANUFACTURER_STR: String = "Device manufacturer"

const val WIA_WSD_MANUFACTURER_URL: UInt = 0x9803u

const val WIA_WSD_MANUFACTURER_URL_STR: String = "Manufacurer URL"

const val WIA_WSD_MODEL_NAME: UInt = 0x9804u

const val WIA_WSD_MODEL_NAME_STR: String = "Model name"

const val WIA_WSD_MODEL_NUMBER: UInt = 0x9805u

const val WIA_WSD_MODEL_NUMBER_STR: String = "Model number"

const val WIA_WSD_MODEL_URL: UInt = 0x9806u

const val WIA_WSD_MODEL_URL_STR: String = "Model URL"

const val WIA_WSD_PRESENTATION_URL: UInt = 0x9807u

const val WIA_WSD_PRESENTATION_URL_STR: String = "Presentation URL"

const val WIA_WSD_FRIENDLY_NAME: UInt = 0x9808u

const val WIA_WSD_FRIENDLY_NAME_STR: String = "Friendly name"

const val WIA_WSD_SERIAL_NUMBER: UInt = 0x9809u

const val WIA_WSD_SERIAL_NUMBER_STR: String = "Serial number"

const val WIA_WSD_SCAN_AVAILABLE_ITEM: UInt = 0x980au

const val WIA_WSD_SCAN_AVAILABLE_ITEM_STR: String = "Scan Available Item"

val LIBID_WiaDevMgr: CValue<GUID> get() = guidOf(0xa1f4e726u, 0x8cf1u, 0x11d1u, 0xbf920060081ed811uL)

class DEVICEDIALOGDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pIWiaItemRoot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lIntent: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var lItemCount: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var ppWiaItems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DEVICEDIALOGDATA2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pIWiaItemRoot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var hwndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var bstrFolderName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var bstrFilename: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lNumFiles: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var pbstrFilePaths: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pWiaItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

private fun abiIEnumWIA_DEV_CAPS_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumWIA_DEV_CAPS_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumWIA_DEV_CAPS_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumWIA_DEV_CAPS_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumWIA_DEV_CAPS_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumWIA_DEV_CAPS(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumWIA_DEV_CAPS_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumWIA_DEV_CAPS_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumWIA_DEV_CAPS_5(ptr))
    fun Clone(ppIEnum: CPointer<*>?): Int = checkHresult(abiIEnumWIA_DEV_CAPS_6(ptr, ppIEnum))
    fun Clone(ppIEnum: CValuesRef<*>?): Int = memScoped { Clone(ppIEnum?.getPointer(this)) }
    fun GetCount(pcelt: CPointer<*>?): Int = checkHresult(abiIEnumWIA_DEV_CAPS_7(ptr, pcelt))
    fun GetCount(pcelt: CValuesRef<*>?): Int = memScoped { GetCount(pcelt?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fcc4287u, 0xaca6u, 0x11d2u, 0xa09300c04f72dc3cuL)
    }
}

interface IEnumWIA_DEV_CAPSImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppIEnum: COpaquePointer?): Int
    fun GetCount(pcelt: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fcc4287u, 0xaca6u, 0x11d2u, 0xa09300c04f72dc3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1fcc4287u, 0xaca6u, 0x11d2u, 0xa09300c04f72dc3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumWIA_DEV_CAPSImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumWIA_DEV_CAPSImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumWIA_DEV_CAPSImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWIA_DEV_CAPSImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWIA_DEV_CAPSImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIEnumWIA_DEV_INFO_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumWIA_DEV_INFO_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumWIA_DEV_INFO_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumWIA_DEV_INFO_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumWIA_DEV_INFO_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumWIA_DEV_INFO(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumWIA_DEV_INFO_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumWIA_DEV_INFO_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumWIA_DEV_INFO_5(ptr))
    fun Clone(ppIEnum: CPointer<*>?): Int = checkHresult(abiIEnumWIA_DEV_INFO_6(ptr, ppIEnum))
    fun Clone(ppIEnum: CValuesRef<*>?): Int = memScoped { Clone(ppIEnum?.getPointer(this)) }
    fun GetCount(celt: CPointer<*>?): Int = checkHresult(abiIEnumWIA_DEV_INFO_7(ptr, celt))
    fun GetCount(celt: CValuesRef<*>?): Int = memScoped { GetCount(celt?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e38b83cu, 0x8cf1u, 0x11d1u, 0xbf920060081ed811uL)
    }
}

interface IEnumWIA_DEV_INFOImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppIEnum: COpaquePointer?): Int
    fun GetCount(celt: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e38b83cu, 0x8cf1u, 0x11d1u, 0xbf920060081ed811uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e38b83cu, 0x8cf1u, 0x11d1u, 0xbf920060081ed811uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumWIA_DEV_INFOImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumWIA_DEV_INFOImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumWIA_DEV_INFOImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWIA_DEV_INFOImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWIA_DEV_INFOImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIEnumWIA_FORMAT_INFO_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumWIA_FORMAT_INFO_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumWIA_FORMAT_INFO_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumWIA_FORMAT_INFO_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumWIA_FORMAT_INFO_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumWIA_FORMAT_INFO(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, rgelt: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumWIA_FORMAT_INFO_3(ptr, celt, rgelt, pceltFetched))
    fun Next(celt: UInt, rgelt: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, rgelt?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumWIA_FORMAT_INFO_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumWIA_FORMAT_INFO_5(ptr))
    fun Clone(ppIEnum: CPointer<*>?): Int = checkHresult(abiIEnumWIA_FORMAT_INFO_6(ptr, ppIEnum))
    fun Clone(ppIEnum: CValuesRef<*>?): Int = memScoped { Clone(ppIEnum?.getPointer(this)) }
    fun GetCount(pcelt: CPointer<*>?): Int = checkHresult(abiIEnumWIA_FORMAT_INFO_7(ptr, pcelt))
    fun GetCount(pcelt: CValuesRef<*>?): Int = memScoped { GetCount(pcelt?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81befc5bu, 0x656du, 0x44f1u, 0xb24cd41d51b4dc81uL)
    }
}

interface IEnumWIA_FORMAT_INFOImpl {
    fun Next(celt: UInt, rgelt: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppIEnum: COpaquePointer?): Int
    fun GetCount(pcelt: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81befc5bu, 0x656du, 0x44f1u, 0xb24cd41d51b4dc81uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x81befc5bu, 0x656du, 0x44f1u, 0xb24cd41d51b4dc81uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumWIA_FORMAT_INFOImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumWIA_FORMAT_INFOImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumWIA_FORMAT_INFOImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWIA_FORMAT_INFOImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWIA_FORMAT_INFOImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIEnumWiaItem_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumWiaItem_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumWiaItem_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumWiaItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumWiaItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumWiaItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(celt: UInt, ppIWiaItem: CPointer<*>?, pceltFetched: CPointer<*>?): Int = checkHresult(abiIEnumWiaItem_3(ptr, celt, ppIWiaItem, pceltFetched))
    fun Next(celt: UInt, ppIWiaItem: CValuesRef<*>?, pceltFetched: CValuesRef<*>?): Int = memScoped { Next(celt, ppIWiaItem?.getPointer(this), pceltFetched?.getPointer(this)) }
    fun Skip(celt: UInt): Int = checkHresult(abiIEnumWiaItem_4(ptr, celt))
    fun Reset(): Int = checkHresult(abiIEnumWiaItem_5(ptr))
    fun Clone(ppIEnum: CPointer<*>?): Int = checkHresult(abiIEnumWiaItem_6(ptr, ppIEnum))
    fun Clone(ppIEnum: CValuesRef<*>?): Int = memScoped { Clone(ppIEnum?.getPointer(this)) }
    fun GetCount(celt: CPointer<*>?): Int = checkHresult(abiIEnumWiaItem_7(ptr, celt))
    fun GetCount(celt: CValuesRef<*>?): Int = memScoped { GetCount(celt?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e8383fcu, 0x3391u, 0x11d2u, 0x9a3300c04fa36145uL)
    }
}

interface IEnumWiaItemImpl {
    fun Next(celt: UInt, ppIWiaItem: COpaquePointer?, pceltFetched: COpaquePointer?): Int
    fun Skip(celt: UInt): Int
    fun Reset(): Int
    fun Clone(ppIEnum: COpaquePointer?): Int
    fun GetCount(celt: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e8383fcu, 0x3391u, 0x11d2u, 0x9a3300c04fa36145uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e8383fcu, 0x3391u, 0x11d2u, 0x9a3300c04fa36145uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumWiaItemImpl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumWiaItemImpl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumWiaItemImpl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWiaItemImpl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWiaItemImpl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIEnumWiaItem2_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIEnumWiaItem2_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIEnumWiaItem2_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIEnumWiaItem2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEnumWiaItem2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEnumWiaItem2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Next(cElt: UInt, ppIWiaItem2: CPointer<*>?, pcEltFetched: CPointer<*>?): Int = checkHresult(abiIEnumWiaItem2_3(ptr, cElt, ppIWiaItem2, pcEltFetched))
    fun Next(cElt: UInt, ppIWiaItem2: CValuesRef<*>?, pcEltFetched: CValuesRef<*>?): Int = memScoped { Next(cElt, ppIWiaItem2?.getPointer(this), pcEltFetched?.getPointer(this)) }
    fun Skip(cElt: UInt): Int = checkHresult(abiIEnumWiaItem2_4(ptr, cElt))
    fun Reset(): Int = checkHresult(abiIEnumWiaItem2_5(ptr))
    fun Clone(ppIEnum: CPointer<*>?): Int = checkHresult(abiIEnumWiaItem2_6(ptr, ppIEnum))
    fun Clone(ppIEnum: CValuesRef<*>?): Int = memScoped { Clone(ppIEnum?.getPointer(this)) }
    fun GetCount(cElt: CPointer<*>?): Int = checkHresult(abiIEnumWiaItem2_7(ptr, cElt))
    fun GetCount(cElt: CValuesRef<*>?): Int = memScoped { GetCount(cElt?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59970af4u, 0xcd0du, 0x44d9u, 0xab2452295630e582uL)
    }
}

interface IEnumWiaItem2Impl {
    fun Next(cElt: UInt, ppIWiaItem2: COpaquePointer?, pcEltFetched: COpaquePointer?): Int
    fun Skip(cElt: UInt): Int
    fun Reset(): Int
    fun Clone(ppIEnum: COpaquePointer?): Int
    fun GetCount(cElt: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x59970af4u, 0xcd0du, 0x44d9u, 0xab2452295630e582uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x59970af4u, 0xcd0du, 0x44d9u, 0xab2452295630e582uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IEnumWiaItem2Impl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IEnumWiaItem2Impl).Skip(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IEnumWiaItem2Impl).Reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWiaItem2Impl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEnumWiaItem2Impl).GetCount(a0) } },
            ))
        }
    }
}

private fun abiIWiaAppErrorHandler_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaAppErrorHandler_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0, address(a1), a2, a3)

open class IWiaAppErrorHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetWindow(phwnd: CPointer<*>?): Int = checkHresult(abiIWiaAppErrorHandler_3(ptr, phwnd))
    fun GetWindow(phwnd: CValuesRef<*>?): Int = memScoped { GetWindow(phwnd?.getPointer(this)) }
    fun ReportStatus(lFlags: Int, pWiaItem2: CPointer<*>?, hrStatus: Int, lPercentComplete: Int): Int = checkHresult(abiIWiaAppErrorHandler_4(ptr, lFlags, pWiaItem2, hrStatus, lPercentComplete))
    fun ReportStatus(lFlags: Int, pWiaItem2: CValuesRef<*>?, hrStatus: Int, lPercentComplete: Int): Int = memScoped { ReportStatus(lFlags, pWiaItem2?.getPointer(this), hrStatus, lPercentComplete) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c16186cu, 0xd0a6u, 0x400cu, 0x80f4d26986a0e734uL)
    }
}

interface IWiaAppErrorHandlerImpl {
    fun GetWindow(phwnd: COpaquePointer?): Int
    fun ReportStatus(lFlags: Int, pWiaItem2: COpaquePointer?, hrStatus: Int, lPercentComplete: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c16186cu, 0xd0a6u, 0x400cu, 0x80f4d26986a0e734uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c16186cu, 0xd0a6u, 0x400cu, 0x80f4d26986a0e734uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaAppErrorHandlerImpl).GetWindow(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as IWiaAppErrorHandlerImpl).ReportStatus(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWiaDataCallback_3(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, a5, a6, address(a7))

open class IWiaDataCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BandedDataCallback(lMessage: Int, lStatus: Int, lPercentComplete: Int, lOffset: Int, lLength: Int, lReserved: Int, lResLength: Int, pbBuffer: CPointer<*>?): Int = checkHresult(abiIWiaDataCallback_3(ptr, lMessage, lStatus, lPercentComplete, lOffset, lLength, lReserved, lResLength, pbBuffer))
    fun BandedDataCallback(lMessage: Int, lStatus: Int, lPercentComplete: Int, lOffset: Int, lLength: Int, lReserved: Int, lResLength: Int, pbBuffer: CValuesRef<*>?): Int = memScoped { BandedDataCallback(lMessage, lStatus, lPercentComplete, lOffset, lLength, lReserved, lResLength, pbBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa558a866u, 0xa5b0u, 0x11d2u, 0xa08f00c04f72dc3cuL)
    }
}

interface IWiaDataCallbackImpl {
    fun BandedDataCallback(lMessage: Int, lStatus: Int, lPercentComplete: Int, lOffset: Int, lLength: Int, lReserved: Int, lResLength: Int, pbBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa558a866u, 0xa5b0u, 0x11d2u, 0xa08f00c04f72dc3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa558a866u, 0xa5b0u, 0x11d2u, 0xa08f00c04f72dc3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IWiaDataCallbackImpl).BandedDataCallback(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIWiaDataTransfer_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiaDataTransfer_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiaDataTransfer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaDataTransfer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaDataTransfer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWiaDataTransfer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun idtGetData(pMedium: CPointer<*>?, pIWiaDataCallback: CPointer<*>?): Int = checkHresult(abiIWiaDataTransfer_3(ptr, pMedium, pIWiaDataCallback))
    fun idtGetData(pMedium: CValuesRef<*>?, pIWiaDataCallback: CValuesRef<*>?): Int = memScoped { idtGetData(pMedium?.getPointer(this), pIWiaDataCallback?.getPointer(this)) }
    fun idtGetBandedData(pWiaDataTransInfo: CPointer<*>?, pIWiaDataCallback: CPointer<*>?): Int = checkHresult(abiIWiaDataTransfer_4(ptr, pWiaDataTransInfo, pIWiaDataCallback))
    fun idtGetBandedData(pWiaDataTransInfo: CValuesRef<*>?, pIWiaDataCallback: CValuesRef<*>?): Int = memScoped { idtGetBandedData(pWiaDataTransInfo?.getPointer(this), pIWiaDataCallback?.getPointer(this)) }
    fun idtQueryGetData(pfe: CPointer<*>?): Int = checkHresult(abiIWiaDataTransfer_5(ptr, pfe))
    fun idtQueryGetData(pfe: CValuesRef<*>?): Int = memScoped { idtQueryGetData(pfe?.getPointer(this)) }
    fun idtEnumWIA_FORMAT_INFO(ppEnum: CPointer<*>?): Int = checkHresult(abiIWiaDataTransfer_6(ptr, ppEnum))
    fun idtEnumWIA_FORMAT_INFO(ppEnum: CValuesRef<*>?): Int = memScoped { idtEnumWIA_FORMAT_INFO(ppEnum?.getPointer(this)) }
    fun idtGetExtendedTransferInfo(pExtendedTransferInfo: CPointer<*>?): Int = checkHresult(abiIWiaDataTransfer_7(ptr, pExtendedTransferInfo))
    fun idtGetExtendedTransferInfo(pExtendedTransferInfo: CValuesRef<*>?): Int = memScoped { idtGetExtendedTransferInfo(pExtendedTransferInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6cef998u, 0xa5b0u, 0x11d2u, 0xa08f00c04f72dc3cuL)
    }
}

interface IWiaDataTransferImpl {
    fun idtGetData(pMedium: COpaquePointer?, pIWiaDataCallback: COpaquePointer?): Int
    fun idtGetBandedData(pWiaDataTransInfo: COpaquePointer?, pIWiaDataCallback: COpaquePointer?): Int
    fun idtQueryGetData(pfe: COpaquePointer?): Int
    fun idtEnumWIA_FORMAT_INFO(ppEnum: COpaquePointer?): Int
    fun idtGetExtendedTransferInfo(pExtendedTransferInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6cef998u, 0xa5b0u, 0x11d2u, 0xa08f00c04f72dc3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6cef998u, 0xa5b0u, 0x11d2u, 0xa08f00c04f72dc3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWiaDataTransferImpl).idtGetData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWiaDataTransferImpl).idtGetBandedData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDataTransferImpl).idtQueryGetData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDataTransferImpl).idtEnumWIA_FORMAT_INFO(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDataTransferImpl).idtGetExtendedTransferInfo(a0) } },
            ))
        }
    }
}

private fun abiIWiaDevMgr_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWiaDevMgr_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiaDevMgr_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

private fun abiIWiaDevMgr_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIWiaDevMgr_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4), address(a5), address(a6))

private fun abiIWiaDevMgr_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWiaDevMgr_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIWiaDevMgr_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWiaDevMgr_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IWiaDevMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumDeviceInfo(lFlag: Int, ppIEnum: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr_3(ptr, lFlag, ppIEnum))
    fun EnumDeviceInfo(lFlag: Int, ppIEnum: CValuesRef<*>?): Int = memScoped { EnumDeviceInfo(lFlag, ppIEnum?.getPointer(this)) }
    fun CreateDevice(bstrDeviceID: CPointer<*>?, ppWiaItemRoot: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr_4(ptr, bstrDeviceID, ppWiaItemRoot))
    fun CreateDevice(bstrDeviceID: CValuesRef<*>?, ppWiaItemRoot: CValuesRef<*>?): Int = memScoped { CreateDevice(bstrDeviceID?.getPointer(this), ppWiaItemRoot?.getPointer(this)) }
    fun SelectDeviceDlg(hwndParent: CPointer<*>?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: CPointer<*>?, ppItemRoot: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr_5(ptr, hwndParent, lDeviceType, lFlags, pbstrDeviceID, ppItemRoot))
    fun SelectDeviceDlg(hwndParent: CValuesRef<*>?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: CValuesRef<*>?, ppItemRoot: CValuesRef<*>?): Int = memScoped { SelectDeviceDlg(hwndParent?.getPointer(this), lDeviceType, lFlags, pbstrDeviceID?.getPointer(this), ppItemRoot?.getPointer(this)) }
    fun SelectDeviceDlgID(hwndParent: CPointer<*>?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr_6(ptr, hwndParent, lDeviceType, lFlags, pbstrDeviceID))
    fun SelectDeviceDlgID(hwndParent: CValuesRef<*>?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: CValuesRef<*>?): Int = memScoped { SelectDeviceDlgID(hwndParent?.getPointer(this), lDeviceType, lFlags, pbstrDeviceID?.getPointer(this)) }
    fun GetImageDlg(hwndParent: CPointer<*>?, lDeviceType: Int, lFlags: Int, lIntent: Int, pItemRoot: CPointer<*>?, bstrFilename: CPointer<*>?, pguidFormat: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr_7(ptr, hwndParent, lDeviceType, lFlags, lIntent, pItemRoot, bstrFilename, pguidFormat))
    fun GetImageDlg(hwndParent: CValuesRef<*>?, lDeviceType: Int, lFlags: Int, lIntent: Int, pItemRoot: CValuesRef<*>?, bstrFilename: CValuesRef<*>?, pguidFormat: CValuesRef<*>?): Int = memScoped { GetImageDlg(hwndParent?.getPointer(this), lDeviceType, lFlags, lIntent, pItemRoot?.getPointer(this), bstrFilename?.getPointer(this), pguidFormat?.getPointer(this)) }
    fun RegisterEventCallbackProgram(lFlags: Int, bstrDeviceID: CPointer<*>?, pEventGUID: CPointer<*>?, bstrCommandline: CPointer<*>?, bstrName: CPointer<*>?, bstrDescription: CPointer<*>?, bstrIcon: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr_8(ptr, lFlags, bstrDeviceID, pEventGUID, bstrCommandline, bstrName, bstrDescription, bstrIcon))
    fun RegisterEventCallbackProgram(lFlags: Int, bstrDeviceID: CValuesRef<*>?, pEventGUID: CValuesRef<*>?, bstrCommandline: CValuesRef<*>?, bstrName: CValuesRef<*>?, bstrDescription: CValuesRef<*>?, bstrIcon: CValuesRef<*>?): Int = memScoped { RegisterEventCallbackProgram(lFlags, bstrDeviceID?.getPointer(this), pEventGUID?.getPointer(this), bstrCommandline?.getPointer(this), bstrName?.getPointer(this), bstrDescription?.getPointer(this), bstrIcon?.getPointer(this)) }
    fun RegisterEventCallbackInterface(lFlags: Int, bstrDeviceID: CPointer<*>?, pEventGUID: CPointer<*>?, pIWiaEventCallback: CPointer<*>?, pEventObject: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr_9(ptr, lFlags, bstrDeviceID, pEventGUID, pIWiaEventCallback, pEventObject))
    fun RegisterEventCallbackInterface(lFlags: Int, bstrDeviceID: CValuesRef<*>?, pEventGUID: CValuesRef<*>?, pIWiaEventCallback: CValuesRef<*>?, pEventObject: CValuesRef<*>?): Int = memScoped { RegisterEventCallbackInterface(lFlags, bstrDeviceID?.getPointer(this), pEventGUID?.getPointer(this), pIWiaEventCallback?.getPointer(this), pEventObject?.getPointer(this)) }
    fun RegisterEventCallbackCLSID(lFlags: Int, bstrDeviceID: CPointer<*>?, pEventGUID: CPointer<*>?, pClsID: CPointer<*>?, bstrName: CPointer<*>?, bstrDescription: CPointer<*>?, bstrIcon: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr_10(ptr, lFlags, bstrDeviceID, pEventGUID, pClsID, bstrName, bstrDescription, bstrIcon))
    fun RegisterEventCallbackCLSID(lFlags: Int, bstrDeviceID: CValuesRef<*>?, pEventGUID: CValuesRef<*>?, pClsID: CValuesRef<*>?, bstrName: CValuesRef<*>?, bstrDescription: CValuesRef<*>?, bstrIcon: CValuesRef<*>?): Int = memScoped { RegisterEventCallbackCLSID(lFlags, bstrDeviceID?.getPointer(this), pEventGUID?.getPointer(this), pClsID?.getPointer(this), bstrName?.getPointer(this), bstrDescription?.getPointer(this), bstrIcon?.getPointer(this)) }
    fun AddDeviceDlg(hwndParent: CPointer<*>?, lFlags: Int): Int = checkHresult(abiIWiaDevMgr_11(ptr, hwndParent, lFlags))
    fun AddDeviceDlg(hwndParent: CValuesRef<*>?, lFlags: Int): Int = memScoped { AddDeviceDlg(hwndParent?.getPointer(this), lFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eb2502au, 0x8cf1u, 0x11d1u, 0xbf920060081ed811uL)
    }
}

interface IWiaDevMgrImpl {
    fun EnumDeviceInfo(lFlag: Int, ppIEnum: COpaquePointer?): Int
    fun CreateDevice(bstrDeviceID: COpaquePointer?, ppWiaItemRoot: COpaquePointer?): Int
    fun SelectDeviceDlg(hwndParent: COpaquePointer?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: COpaquePointer?, ppItemRoot: COpaquePointer?): Int
    fun SelectDeviceDlgID(hwndParent: COpaquePointer?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: COpaquePointer?): Int
    fun GetImageDlg(hwndParent: COpaquePointer?, lDeviceType: Int, lFlags: Int, lIntent: Int, pItemRoot: COpaquePointer?, bstrFilename: COpaquePointer?, pguidFormat: COpaquePointer?): Int
    fun RegisterEventCallbackProgram(lFlags: Int, bstrDeviceID: COpaquePointer?, pEventGUID: COpaquePointer?, bstrCommandline: COpaquePointer?, bstrName: COpaquePointer?, bstrDescription: COpaquePointer?, bstrIcon: COpaquePointer?): Int
    fun RegisterEventCallbackInterface(lFlags: Int, bstrDeviceID: COpaquePointer?, pEventGUID: COpaquePointer?, pIWiaEventCallback: COpaquePointer?, pEventObject: COpaquePointer?): Int
    fun RegisterEventCallbackCLSID(lFlags: Int, bstrDeviceID: COpaquePointer?, pEventGUID: COpaquePointer?, pClsID: COpaquePointer?, bstrName: COpaquePointer?, bstrDescription: COpaquePointer?, bstrIcon: COpaquePointer?): Int
    fun AddDeviceDlg(hwndParent: COpaquePointer?, lFlags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eb2502au, 0x8cf1u, 0x11d1u, 0xbf920060081ed811uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5eb2502au, 0x8cf1u, 0x11d1u, 0xbf920060081ed811uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWiaDevMgrImpl).EnumDeviceInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWiaDevMgrImpl).CreateDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWiaDevMgrImpl).SelectDeviceDlg(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWiaDevMgrImpl).SelectDeviceDlgID(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWiaDevMgrImpl).GetImageDlg(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWiaDevMgrImpl).RegisterEventCallbackProgram(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWiaDevMgrImpl).RegisterEventCallbackInterface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWiaDevMgrImpl).RegisterEventCallbackCLSID(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IWiaDevMgrImpl).AddDeviceDlg(a0, a1) } },
            ))
        }
    }
}

private fun abiIWiaDevMgr2_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWiaDevMgr2_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaDevMgr2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

private fun abiIWiaDevMgr2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIWiaDevMgr2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIWiaDevMgr2_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

private fun abiIWiaDevMgr2_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWiaDevMgr2_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6), address(a7))

open class IWiaDevMgr2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnumDeviceInfo(lFlags: Int, ppIEnum: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr2_3(ptr, lFlags, ppIEnum))
    fun EnumDeviceInfo(lFlags: Int, ppIEnum: CValuesRef<*>?): Int = memScoped { EnumDeviceInfo(lFlags, ppIEnum?.getPointer(this)) }
    fun CreateDevice(lFlags: Int, bstrDeviceID: CPointer<*>?, ppWiaItem2Root: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr2_4(ptr, lFlags, bstrDeviceID, ppWiaItem2Root))
    fun CreateDevice(lFlags: Int, bstrDeviceID: CValuesRef<*>?, ppWiaItem2Root: CValuesRef<*>?): Int = memScoped { CreateDevice(lFlags, bstrDeviceID?.getPointer(this), ppWiaItem2Root?.getPointer(this)) }
    fun SelectDeviceDlg(hwndParent: CPointer<*>?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: CPointer<*>?, ppItemRoot: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr2_5(ptr, hwndParent, lDeviceType, lFlags, pbstrDeviceID, ppItemRoot))
    fun SelectDeviceDlg(hwndParent: CValuesRef<*>?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: CValuesRef<*>?, ppItemRoot: CValuesRef<*>?): Int = memScoped { SelectDeviceDlg(hwndParent?.getPointer(this), lDeviceType, lFlags, pbstrDeviceID?.getPointer(this), ppItemRoot?.getPointer(this)) }
    fun SelectDeviceDlgID(hwndParent: CPointer<*>?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr2_6(ptr, hwndParent, lDeviceType, lFlags, pbstrDeviceID))
    fun SelectDeviceDlgID(hwndParent: CValuesRef<*>?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: CValuesRef<*>?): Int = memScoped { SelectDeviceDlgID(hwndParent?.getPointer(this), lDeviceType, lFlags, pbstrDeviceID?.getPointer(this)) }
    fun RegisterEventCallbackInterface(lFlags: Int, bstrDeviceID: CPointer<*>?, pEventGUID: CPointer<*>?, pIWiaEventCallback: CPointer<*>?, pEventObject: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr2_7(ptr, lFlags, bstrDeviceID, pEventGUID, pIWiaEventCallback, pEventObject))
    fun RegisterEventCallbackInterface(lFlags: Int, bstrDeviceID: CValuesRef<*>?, pEventGUID: CValuesRef<*>?, pIWiaEventCallback: CValuesRef<*>?, pEventObject: CValuesRef<*>?): Int = memScoped { RegisterEventCallbackInterface(lFlags, bstrDeviceID?.getPointer(this), pEventGUID?.getPointer(this), pIWiaEventCallback?.getPointer(this), pEventObject?.getPointer(this)) }
    fun RegisterEventCallbackProgram(lFlags: Int, bstrDeviceID: CPointer<*>?, pEventGUID: CPointer<*>?, bstrFullAppName: CPointer<*>?, bstrCommandLineArg: CPointer<*>?, bstrName: CPointer<*>?, bstrDescription: CPointer<*>?, bstrIcon: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr2_8(ptr, lFlags, bstrDeviceID, pEventGUID, bstrFullAppName, bstrCommandLineArg, bstrName, bstrDescription, bstrIcon))
    fun RegisterEventCallbackProgram(lFlags: Int, bstrDeviceID: CValuesRef<*>?, pEventGUID: CValuesRef<*>?, bstrFullAppName: CValuesRef<*>?, bstrCommandLineArg: CValuesRef<*>?, bstrName: CValuesRef<*>?, bstrDescription: CValuesRef<*>?, bstrIcon: CValuesRef<*>?): Int = memScoped { RegisterEventCallbackProgram(lFlags, bstrDeviceID?.getPointer(this), pEventGUID?.getPointer(this), bstrFullAppName?.getPointer(this), bstrCommandLineArg?.getPointer(this), bstrName?.getPointer(this), bstrDescription?.getPointer(this), bstrIcon?.getPointer(this)) }
    fun RegisterEventCallbackCLSID(lFlags: Int, bstrDeviceID: CPointer<*>?, pEventGUID: CPointer<*>?, pClsID: CPointer<*>?, bstrName: CPointer<*>?, bstrDescription: CPointer<*>?, bstrIcon: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr2_9(ptr, lFlags, bstrDeviceID, pEventGUID, pClsID, bstrName, bstrDescription, bstrIcon))
    fun RegisterEventCallbackCLSID(lFlags: Int, bstrDeviceID: CValuesRef<*>?, pEventGUID: CValuesRef<*>?, pClsID: CValuesRef<*>?, bstrName: CValuesRef<*>?, bstrDescription: CValuesRef<*>?, bstrIcon: CValuesRef<*>?): Int = memScoped { RegisterEventCallbackCLSID(lFlags, bstrDeviceID?.getPointer(this), pEventGUID?.getPointer(this), pClsID?.getPointer(this), bstrName?.getPointer(this), bstrDescription?.getPointer(this), bstrIcon?.getPointer(this)) }
    fun GetImageDlg(lFlags: Int, bstrDeviceID: CPointer<*>?, hwndParent: CPointer<*>?, bstrFolderName: CPointer<*>?, bstrFilename: CPointer<*>?, plNumFiles: CPointer<*>?, ppbstrFilePaths: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiIWiaDevMgr2_10(ptr, lFlags, bstrDeviceID, hwndParent, bstrFolderName, bstrFilename, plNumFiles, ppbstrFilePaths, ppItem))
    fun GetImageDlg(lFlags: Int, bstrDeviceID: CValuesRef<*>?, hwndParent: CValuesRef<*>?, bstrFolderName: CValuesRef<*>?, bstrFilename: CValuesRef<*>?, plNumFiles: CValuesRef<*>?, ppbstrFilePaths: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { GetImageDlg(lFlags, bstrDeviceID?.getPointer(this), hwndParent?.getPointer(this), bstrFolderName?.getPointer(this), bstrFilename?.getPointer(this), plNumFiles?.getPointer(this), ppbstrFilePaths?.getPointer(this), ppItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79c07cf1u, 0xcbddu, 0x41eeu, 0x8ec3f00080cada7auL)
    }
}

interface IWiaDevMgr2Impl {
    fun EnumDeviceInfo(lFlags: Int, ppIEnum: COpaquePointer?): Int
    fun CreateDevice(lFlags: Int, bstrDeviceID: COpaquePointer?, ppWiaItem2Root: COpaquePointer?): Int
    fun SelectDeviceDlg(hwndParent: COpaquePointer?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: COpaquePointer?, ppItemRoot: COpaquePointer?): Int
    fun SelectDeviceDlgID(hwndParent: COpaquePointer?, lDeviceType: Int, lFlags: Int, pbstrDeviceID: COpaquePointer?): Int
    fun RegisterEventCallbackInterface(lFlags: Int, bstrDeviceID: COpaquePointer?, pEventGUID: COpaquePointer?, pIWiaEventCallback: COpaquePointer?, pEventObject: COpaquePointer?): Int
    fun RegisterEventCallbackProgram(lFlags: Int, bstrDeviceID: COpaquePointer?, pEventGUID: COpaquePointer?, bstrFullAppName: COpaquePointer?, bstrCommandLineArg: COpaquePointer?, bstrName: COpaquePointer?, bstrDescription: COpaquePointer?, bstrIcon: COpaquePointer?): Int
    fun RegisterEventCallbackCLSID(lFlags: Int, bstrDeviceID: COpaquePointer?, pEventGUID: COpaquePointer?, pClsID: COpaquePointer?, bstrName: COpaquePointer?, bstrDescription: COpaquePointer?, bstrIcon: COpaquePointer?): Int
    fun GetImageDlg(lFlags: Int, bstrDeviceID: COpaquePointer?, hwndParent: COpaquePointer?, bstrFolderName: COpaquePointer?, bstrFilename: COpaquePointer?, plNumFiles: COpaquePointer?, ppbstrFilePaths: COpaquePointer?, ppItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79c07cf1u, 0xcbddu, 0x41eeu, 0x8ec3f00080cada7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x79c07cf1u, 0xcbddu, 0x41eeu, 0x8ec3f00080cada7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWiaDevMgr2Impl).EnumDeviceInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaDevMgr2Impl).CreateDevice(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWiaDevMgr2Impl).SelectDeviceDlg(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWiaDevMgr2Impl).SelectDeviceDlgID(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWiaDevMgr2Impl).RegisterEventCallbackInterface(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWiaDevMgr2Impl).RegisterEventCallbackProgram(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWiaDevMgr2Impl).RegisterEventCallbackCLSID(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IWiaDevMgr2Impl).GetImageDlg(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIWiaDrvItem_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaDrvItem_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaDrvItem_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaDrvItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaDrvItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaDrvItem_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaDrvItem_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaDrvItem_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaDrvItem_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiaDrvItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaDrvItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaDrvItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaDrvItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWiaDrvItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItemFlags(__MIDL__IWiaDrvItem0000: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_3(ptr, __MIDL__IWiaDrvItem0000))
    fun GetItemFlags(__MIDL__IWiaDrvItem0000: CValuesRef<*>?): Int = memScoped { GetItemFlags(__MIDL__IWiaDrvItem0000?.getPointer(this)) }
    fun GetDeviceSpecContext(__MIDL__IWiaDrvItem0001: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_4(ptr, __MIDL__IWiaDrvItem0001))
    fun GetDeviceSpecContext(__MIDL__IWiaDrvItem0001: CValuesRef<*>?): Int = memScoped { GetDeviceSpecContext(__MIDL__IWiaDrvItem0001?.getPointer(this)) }
    fun GetFullItemName(__MIDL__IWiaDrvItem0002: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_5(ptr, __MIDL__IWiaDrvItem0002))
    fun GetFullItemName(__MIDL__IWiaDrvItem0002: CValuesRef<*>?): Int = memScoped { GetFullItemName(__MIDL__IWiaDrvItem0002?.getPointer(this)) }
    fun GetItemName(__MIDL__IWiaDrvItem0003: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_6(ptr, __MIDL__IWiaDrvItem0003))
    fun GetItemName(__MIDL__IWiaDrvItem0003: CValuesRef<*>?): Int = memScoped { GetItemName(__MIDL__IWiaDrvItem0003?.getPointer(this)) }
    fun AddItemToFolder(__MIDL__IWiaDrvItem0004: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_7(ptr, __MIDL__IWiaDrvItem0004))
    fun AddItemToFolder(__MIDL__IWiaDrvItem0004: CValuesRef<*>?): Int = memScoped { AddItemToFolder(__MIDL__IWiaDrvItem0004?.getPointer(this)) }
    fun UnlinkItemTree(__MIDL__IWiaDrvItem0005: Int): Int = checkHresult(abiIWiaDrvItem_8(ptr, __MIDL__IWiaDrvItem0005))
    fun RemoveItemFromFolder(__MIDL__IWiaDrvItem0006: Int): Int = checkHresult(abiIWiaDrvItem_9(ptr, __MIDL__IWiaDrvItem0006))
    fun FindItemByName(__MIDL__IWiaDrvItem0007: Int, __MIDL__IWiaDrvItem0008: CPointer<*>?, __MIDL__IWiaDrvItem0009: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_10(ptr, __MIDL__IWiaDrvItem0007, __MIDL__IWiaDrvItem0008, __MIDL__IWiaDrvItem0009))
    fun FindItemByName(__MIDL__IWiaDrvItem0007: Int, __MIDL__IWiaDrvItem0008: CValuesRef<*>?, __MIDL__IWiaDrvItem0009: CValuesRef<*>?): Int = memScoped { FindItemByName(__MIDL__IWiaDrvItem0007, __MIDL__IWiaDrvItem0008?.getPointer(this), __MIDL__IWiaDrvItem0009?.getPointer(this)) }
    fun FindChildItemByName(__MIDL__IWiaDrvItem0010: CPointer<*>?, __MIDL__IWiaDrvItem0011: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_11(ptr, __MIDL__IWiaDrvItem0010, __MIDL__IWiaDrvItem0011))
    fun FindChildItemByName(__MIDL__IWiaDrvItem0010: CValuesRef<*>?, __MIDL__IWiaDrvItem0011: CValuesRef<*>?): Int = memScoped { FindChildItemByName(__MIDL__IWiaDrvItem0010?.getPointer(this), __MIDL__IWiaDrvItem0011?.getPointer(this)) }
    fun GetParentItem(__MIDL__IWiaDrvItem0012: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_12(ptr, __MIDL__IWiaDrvItem0012))
    fun GetParentItem(__MIDL__IWiaDrvItem0012: CValuesRef<*>?): Int = memScoped { GetParentItem(__MIDL__IWiaDrvItem0012?.getPointer(this)) }
    fun GetFirstChildItem(__MIDL__IWiaDrvItem0013: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_13(ptr, __MIDL__IWiaDrvItem0013))
    fun GetFirstChildItem(__MIDL__IWiaDrvItem0013: CValuesRef<*>?): Int = memScoped { GetFirstChildItem(__MIDL__IWiaDrvItem0013?.getPointer(this)) }
    fun GetNextSiblingItem(__MIDL__IWiaDrvItem0014: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_14(ptr, __MIDL__IWiaDrvItem0014))
    fun GetNextSiblingItem(__MIDL__IWiaDrvItem0014: CValuesRef<*>?): Int = memScoped { GetNextSiblingItem(__MIDL__IWiaDrvItem0014?.getPointer(this)) }
    fun DumpItemData(__MIDL__IWiaDrvItem0015: CPointer<*>?): Int = checkHresult(abiIWiaDrvItem_15(ptr, __MIDL__IWiaDrvItem0015))
    fun DumpItemData(__MIDL__IWiaDrvItem0015: CValuesRef<*>?): Int = memScoped { DumpItemData(__MIDL__IWiaDrvItem0015?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f02b5c5u, 0xb00cu, 0x11d2u, 0xa09400c04f72dc3cuL)
    }
}

interface IWiaDrvItemImpl {
    fun GetItemFlags(__MIDL__IWiaDrvItem0000: COpaquePointer?): Int
    fun GetDeviceSpecContext(__MIDL__IWiaDrvItem0001: COpaquePointer?): Int
    fun GetFullItemName(__MIDL__IWiaDrvItem0002: COpaquePointer?): Int
    fun GetItemName(__MIDL__IWiaDrvItem0003: COpaquePointer?): Int
    fun AddItemToFolder(__MIDL__IWiaDrvItem0004: COpaquePointer?): Int
    fun UnlinkItemTree(__MIDL__IWiaDrvItem0005: Int): Int
    fun RemoveItemFromFolder(__MIDL__IWiaDrvItem0006: Int): Int
    fun FindItemByName(__MIDL__IWiaDrvItem0007: Int, __MIDL__IWiaDrvItem0008: COpaquePointer?, __MIDL__IWiaDrvItem0009: COpaquePointer?): Int
    fun FindChildItemByName(__MIDL__IWiaDrvItem0010: COpaquePointer?, __MIDL__IWiaDrvItem0011: COpaquePointer?): Int
    fun GetParentItem(__MIDL__IWiaDrvItem0012: COpaquePointer?): Int
    fun GetFirstChildItem(__MIDL__IWiaDrvItem0013: COpaquePointer?): Int
    fun GetNextSiblingItem(__MIDL__IWiaDrvItem0014: COpaquePointer?): Int
    fun DumpItemData(__MIDL__IWiaDrvItem0015: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f02b5c5u, 0xb00cu, 0x11d2u, 0xa09400c04f72dc3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1f02b5c5u, 0xb00cu, 0x11d2u, 0xa09400c04f72dc3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).GetItemFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).GetDeviceSpecContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).GetFullItemName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).GetItemName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).AddItemToFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaDrvItemImpl).UnlinkItemTree(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaDrvItemImpl).RemoveItemFromFolder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).FindItemByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).FindChildItemByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).GetParentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).GetFirstChildItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).GetNextSiblingItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaDrvItemImpl).DumpItemData(a0) } },
            ))
        }
    }
}

private fun abiIWiaErrorHandler_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Int, Int) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3, a4)

private fun abiIWiaErrorHandler_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1), a2, address(a3))

open class IWiaErrorHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReportStatus(lFlags: Int, hwndParent: CPointer<*>?, pWiaItem2: CPointer<*>?, hrStatus: Int, lPercentComplete: Int): Int = checkHresult(abiIWiaErrorHandler_3(ptr, lFlags, hwndParent, pWiaItem2, hrStatus, lPercentComplete))
    fun ReportStatus(lFlags: Int, hwndParent: CValuesRef<*>?, pWiaItem2: CValuesRef<*>?, hrStatus: Int, lPercentComplete: Int): Int = memScoped { ReportStatus(lFlags, hwndParent?.getPointer(this), pWiaItem2?.getPointer(this), hrStatus, lPercentComplete) }
    fun GetStatusDescription(lFlags: Int, pWiaItem2: CPointer<*>?, hrStatus: Int, pbstrDescription: CPointer<*>?): Int = checkHresult(abiIWiaErrorHandler_4(ptr, lFlags, pWiaItem2, hrStatus, pbstrDescription))
    fun GetStatusDescription(lFlags: Int, pWiaItem2: CValuesRef<*>?, hrStatus: Int, pbstrDescription: CValuesRef<*>?): Int = memScoped { GetStatusDescription(lFlags, pWiaItem2?.getPointer(this), hrStatus, pbstrDescription?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4a51b1u, 0xbc1fu, 0x443du, 0xa83572e890759ef3uL)
    }
}

interface IWiaErrorHandlerImpl {
    fun ReportStatus(lFlags: Int, hwndParent: COpaquePointer?, pWiaItem2: COpaquePointer?, hrStatus: Int, lPercentComplete: Int): Int
    fun GetStatusDescription(lFlags: Int, pWiaItem2: COpaquePointer?, hrStatus: Int, pbstrDescription: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4a51b1u, 0xbc1fu, 0x443du, 0xa83572e890759ef3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe4a51b1u, 0xbc1fu, 0x443du, 0xa83572e890759ef3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: Int -> implemented(self) { (it as IWiaErrorHandlerImpl).ReportStatus(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWiaErrorHandlerImpl).GetStatusDescription(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWiaEventCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6), a7.toInt())

open class IWiaEventCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ImageEventCallback(pEventGUID: CPointer<*>?, bstrEventDescription: CPointer<*>?, bstrDeviceID: CPointer<*>?, bstrDeviceDescription: CPointer<*>?, dwDeviceType: UInt, bstrFullItemName: CPointer<*>?, pulEventType: CPointer<*>?, ulReserved: UInt): Int = checkHresult(abiIWiaEventCallback_3(ptr, pEventGUID, bstrEventDescription, bstrDeviceID, bstrDeviceDescription, dwDeviceType, bstrFullItemName, pulEventType, ulReserved))
    fun ImageEventCallback(pEventGUID: CValuesRef<*>?, bstrEventDescription: CValuesRef<*>?, bstrDeviceID: CValuesRef<*>?, bstrDeviceDescription: CValuesRef<*>?, dwDeviceType: UInt, bstrFullItemName: CValuesRef<*>?, pulEventType: CValuesRef<*>?, ulReserved: UInt): Int = memScoped { ImageEventCallback(pEventGUID?.getPointer(this), bstrEventDescription?.getPointer(this), bstrDeviceID?.getPointer(this), bstrDeviceDescription?.getPointer(this), dwDeviceType, bstrFullItemName?.getPointer(this), pulEventType?.getPointer(this), ulReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae6287b0u, 0x84u, 0x11d2u, 0x973b00a0c9068f2euL)
    }
}

interface IWiaEventCallbackImpl {
    fun ImageEventCallback(pEventGUID: COpaquePointer?, bstrEventDescription: COpaquePointer?, bstrDeviceID: COpaquePointer?, bstrDeviceDescription: COpaquePointer?, dwDeviceType: UInt, bstrFullItemName: COpaquePointer?, pulEventType: COpaquePointer?, ulReserved: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae6287b0u, 0x84u, 0x11d2u, 0x973b00a0c9068f2euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae6287b0u, 0x84u, 0x11d2u, 0x973b00a0c9068f2euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: UInt -> implemented(self) { (it as IWiaEventCallbackImpl).ImageEventCallback(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIWiaImageFilter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiaImageFilter_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaImageFilter_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CValue<platform.windows.RECT>, a3: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), byValue(a2.getPointer(this), sizeOf<platform.windows.RECT>()), address(a3)) }

private fun abiIWiaImageFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWiaImageFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitializeFilter(pWiaItem2: CPointer<*>?, pWiaTransferCallback: CPointer<*>?): Int = checkHresult(abiIWiaImageFilter_3(ptr, pWiaItem2, pWiaTransferCallback))
    fun InitializeFilter(pWiaItem2: CValuesRef<*>?, pWiaTransferCallback: CValuesRef<*>?): Int = memScoped { InitializeFilter(pWiaItem2?.getPointer(this), pWiaTransferCallback?.getPointer(this)) }
    fun SetNewCallback(pWiaTransferCallback: CPointer<*>?): Int = checkHresult(abiIWiaImageFilter_4(ptr, pWiaTransferCallback))
    fun SetNewCallback(pWiaTransferCallback: CValuesRef<*>?): Int = memScoped { SetNewCallback(pWiaTransferCallback?.getPointer(this)) }
    fun FilterPreviewImage(lFlags: Int, pWiaChildItem2: CPointer<*>?, InputImageExtents: CValue<platform.windows.RECT>, pInputStream: CPointer<*>?): Int = checkHresult(abiIWiaImageFilter_5(ptr, lFlags, pWiaChildItem2, InputImageExtents, pInputStream))
    fun FilterPreviewImage(lFlags: Int, pWiaChildItem2: CValuesRef<*>?, InputImageExtents: CValue<platform.windows.RECT>, pInputStream: CValuesRef<*>?): Int = memScoped { FilterPreviewImage(lFlags, pWiaChildItem2?.getPointer(this), InputImageExtents, pInputStream?.getPointer(this)) }
    fun ApplyProperties(pWiaPropertyStorage: CPointer<*>?): Int = checkHresult(abiIWiaImageFilter_6(ptr, pWiaPropertyStorage))
    fun ApplyProperties(pWiaPropertyStorage: CValuesRef<*>?): Int = memScoped { ApplyProperties(pWiaPropertyStorage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8a79ffau, 0x450bu, 0x41f1u, 0x8f87849ccd94ebf6uL)
    }
}

interface IWiaImageFilterImpl {
    fun InitializeFilter(pWiaItem2: COpaquePointer?, pWiaTransferCallback: COpaquePointer?): Int
    fun SetNewCallback(pWiaTransferCallback: COpaquePointer?): Int
    fun ApplyProperties(pWiaPropertyStorage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8a79ffau, 0x450bu, 0x41f1u, 0x8f87849ccd94ebf6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8a79ffau, 0x450bu, 0x41f1u, 0x8f87849ccd94ebf6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWiaImageFilterImpl).InitializeFilter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaImageFilterImpl).SetNewCallback(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaImageFilterImpl).ApplyProperties(a0) } },
            ))
        }
    }
}

private fun abiIWiaItem_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItem_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaItem_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItem_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaItem_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIWiaItem_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaItem_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaItem_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

private fun abiIWiaItem_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItem_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWiaItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItem_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItem_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWiaItem(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetItemType(pItemType: CPointer<*>?): Int = checkHresult(abiIWiaItem_3(ptr, pItemType))
    fun GetItemType(pItemType: CValuesRef<*>?): Int = memScoped { GetItemType(pItemType?.getPointer(this)) }
    fun AnalyzeItem(lFlags: Int): Int = checkHresult(abiIWiaItem_4(ptr, lFlags))
    fun EnumChildItems(ppIEnumWiaItem: CPointer<*>?): Int = checkHresult(abiIWiaItem_5(ptr, ppIEnumWiaItem))
    fun EnumChildItems(ppIEnumWiaItem: CValuesRef<*>?): Int = memScoped { EnumChildItems(ppIEnumWiaItem?.getPointer(this)) }
    fun DeleteItem(lFlags: Int): Int = checkHresult(abiIWiaItem_6(ptr, lFlags))
    fun CreateChildItem(lFlags: Int, bstrItemName: CPointer<*>?, bstrFullItemName: CPointer<*>?, ppIWiaItem: CPointer<*>?): Int = checkHresult(abiIWiaItem_7(ptr, lFlags, bstrItemName, bstrFullItemName, ppIWiaItem))
    fun CreateChildItem(lFlags: Int, bstrItemName: CValuesRef<*>?, bstrFullItemName: CValuesRef<*>?, ppIWiaItem: CValuesRef<*>?): Int = memScoped { CreateChildItem(lFlags, bstrItemName?.getPointer(this), bstrFullItemName?.getPointer(this), ppIWiaItem?.getPointer(this)) }
    fun EnumRegisterEventInfo(lFlags: Int, pEventGUID: CPointer<*>?, ppIEnum: CPointer<*>?): Int = checkHresult(abiIWiaItem_8(ptr, lFlags, pEventGUID, ppIEnum))
    fun EnumRegisterEventInfo(lFlags: Int, pEventGUID: CValuesRef<*>?, ppIEnum: CValuesRef<*>?): Int = memScoped { EnumRegisterEventInfo(lFlags, pEventGUID?.getPointer(this), ppIEnum?.getPointer(this)) }
    fun FindItemByName(lFlags: Int, bstrFullItemName: CPointer<*>?, ppIWiaItem: CPointer<*>?): Int = checkHresult(abiIWiaItem_9(ptr, lFlags, bstrFullItemName, ppIWiaItem))
    fun FindItemByName(lFlags: Int, bstrFullItemName: CValuesRef<*>?, ppIWiaItem: CValuesRef<*>?): Int = memScoped { FindItemByName(lFlags, bstrFullItemName?.getPointer(this), ppIWiaItem?.getPointer(this)) }
    fun DeviceDlg(hwndParent: CPointer<*>?, lFlags: Int, lIntent: Int, plItemCount: CPointer<*>?, ppIWiaItem: CPointer<*>?): Int = checkHresult(abiIWiaItem_10(ptr, hwndParent, lFlags, lIntent, plItemCount, ppIWiaItem))
    fun DeviceDlg(hwndParent: CValuesRef<*>?, lFlags: Int, lIntent: Int, plItemCount: CValuesRef<*>?, ppIWiaItem: CValuesRef<*>?): Int = memScoped { DeviceDlg(hwndParent?.getPointer(this), lFlags, lIntent, plItemCount?.getPointer(this), ppIWiaItem?.getPointer(this)) }
    fun DeviceCommand(lFlags: Int, pCmdGUID: CPointer<*>?, pIWiaItem: CPointer<*>?): Int = checkHresult(abiIWiaItem_11(ptr, lFlags, pCmdGUID, pIWiaItem))
    fun DeviceCommand(lFlags: Int, pCmdGUID: CValuesRef<*>?, pIWiaItem: CValuesRef<*>?): Int = memScoped { DeviceCommand(lFlags, pCmdGUID?.getPointer(this), pIWiaItem?.getPointer(this)) }
    fun GetRootItem(ppIWiaItem: CPointer<*>?): Int = checkHresult(abiIWiaItem_12(ptr, ppIWiaItem))
    fun GetRootItem(ppIWiaItem: CValuesRef<*>?): Int = memScoped { GetRootItem(ppIWiaItem?.getPointer(this)) }
    fun EnumDeviceCapabilities(lFlags: Int, ppIEnumWIA_DEV_CAPS: CPointer<*>?): Int = checkHresult(abiIWiaItem_13(ptr, lFlags, ppIEnumWIA_DEV_CAPS))
    fun EnumDeviceCapabilities(lFlags: Int, ppIEnumWIA_DEV_CAPS: CValuesRef<*>?): Int = memScoped { EnumDeviceCapabilities(lFlags, ppIEnumWIA_DEV_CAPS?.getPointer(this)) }
    fun DumpItemData(bstrData: CPointer<*>?): Int = checkHresult(abiIWiaItem_14(ptr, bstrData))
    fun DumpItemData(bstrData: CValuesRef<*>?): Int = memScoped { DumpItemData(bstrData?.getPointer(this)) }
    fun DumpDrvItemData(bstrData: CPointer<*>?): Int = checkHresult(abiIWiaItem_15(ptr, bstrData))
    fun DumpDrvItemData(bstrData: CValuesRef<*>?): Int = memScoped { DumpDrvItemData(bstrData?.getPointer(this)) }
    fun DumpTreeItemData(bstrData: CPointer<*>?): Int = checkHresult(abiIWiaItem_16(ptr, bstrData))
    fun DumpTreeItemData(bstrData: CValuesRef<*>?): Int = memScoped { DumpTreeItemData(bstrData?.getPointer(this)) }
    fun Diagnostic(ulSize: UInt, pBuffer: CPointer<*>?): Int = checkHresult(abiIWiaItem_17(ptr, ulSize, pBuffer))
    fun Diagnostic(ulSize: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { Diagnostic(ulSize, pBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4db1ad10u, 0x3391u, 0x11d2u, 0x9a3300c04fa36145uL)
    }
}

interface IWiaItemImpl {
    fun GetItemType(pItemType: COpaquePointer?): Int
    fun AnalyzeItem(lFlags: Int): Int
    fun EnumChildItems(ppIEnumWiaItem: COpaquePointer?): Int
    fun DeleteItem(lFlags: Int): Int
    fun CreateChildItem(lFlags: Int, bstrItemName: COpaquePointer?, bstrFullItemName: COpaquePointer?, ppIWiaItem: COpaquePointer?): Int
    fun EnumRegisterEventInfo(lFlags: Int, pEventGUID: COpaquePointer?, ppIEnum: COpaquePointer?): Int
    fun FindItemByName(lFlags: Int, bstrFullItemName: COpaquePointer?, ppIWiaItem: COpaquePointer?): Int
    fun DeviceDlg(hwndParent: COpaquePointer?, lFlags: Int, lIntent: Int, plItemCount: COpaquePointer?, ppIWiaItem: COpaquePointer?): Int
    fun DeviceCommand(lFlags: Int, pCmdGUID: COpaquePointer?, pIWiaItem: COpaquePointer?): Int
    fun GetRootItem(ppIWiaItem: COpaquePointer?): Int
    fun EnumDeviceCapabilities(lFlags: Int, ppIEnumWIA_DEV_CAPS: COpaquePointer?): Int
    fun DumpItemData(bstrData: COpaquePointer?): Int
    fun DumpDrvItemData(bstrData: COpaquePointer?): Int
    fun DumpTreeItemData(bstrData: COpaquePointer?): Int
    fun Diagnostic(ulSize: UInt, pBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4db1ad10u, 0x3391u, 0x11d2u, 0x9a3300c04fa36145uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4db1ad10u, 0x3391u, 0x11d2u, 0x9a3300c04fa36145uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).GetItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaItemImpl).AnalyzeItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).EnumChildItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaItemImpl).DeleteItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).CreateChildItem(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).EnumRegisterEventInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).FindItemByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).DeviceDlg(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).DeviceCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).GetRootItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).EnumDeviceCapabilities(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).DumpItemData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).DumpDrvItemData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).DumpTreeItemData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWiaItemImpl).Diagnostic(a0, a1) } },
            ))
        }
    }
}

private fun abiIWiaItem2_3(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIWiaItem2_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaItem2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiaItem2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaItem2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItem2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItem2_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIWiaItem2_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaItem2_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWiaItem2_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIWiaItem2_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIWiaItem2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItem2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItem2_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWiaItem2_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaItem2_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IWiaItem2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateChildItem(lItemFlags: Int, lCreationFlags: Int, bstrItemName: CPointer<*>?, ppIWiaItem2: CPointer<*>?): Int = checkHresult(abiIWiaItem2_3(ptr, lItemFlags, lCreationFlags, bstrItemName, ppIWiaItem2))
    fun CreateChildItem(lItemFlags: Int, lCreationFlags: Int, bstrItemName: CValuesRef<*>?, ppIWiaItem2: CValuesRef<*>?): Int = memScoped { CreateChildItem(lItemFlags, lCreationFlags, bstrItemName?.getPointer(this), ppIWiaItem2?.getPointer(this)) }
    fun DeleteItem(lFlags: Int): Int = checkHresult(abiIWiaItem2_4(ptr, lFlags))
    fun EnumChildItems(pCategoryGUID: CPointer<*>?, ppIEnumWiaItem2: CPointer<*>?): Int = checkHresult(abiIWiaItem2_5(ptr, pCategoryGUID, ppIEnumWiaItem2))
    fun EnumChildItems(pCategoryGUID: CValuesRef<*>?, ppIEnumWiaItem2: CValuesRef<*>?): Int = memScoped { EnumChildItems(pCategoryGUID?.getPointer(this), ppIEnumWiaItem2?.getPointer(this)) }
    fun FindItemByName(lFlags: Int, bstrFullItemName: CPointer<*>?, ppIWiaItem2: CPointer<*>?): Int = checkHresult(abiIWiaItem2_6(ptr, lFlags, bstrFullItemName, ppIWiaItem2))
    fun FindItemByName(lFlags: Int, bstrFullItemName: CValuesRef<*>?, ppIWiaItem2: CValuesRef<*>?): Int = memScoped { FindItemByName(lFlags, bstrFullItemName?.getPointer(this), ppIWiaItem2?.getPointer(this)) }
    fun GetItemCategory(pItemCategoryGUID: CPointer<*>?): Int = checkHresult(abiIWiaItem2_7(ptr, pItemCategoryGUID))
    fun GetItemCategory(pItemCategoryGUID: CValuesRef<*>?): Int = memScoped { GetItemCategory(pItemCategoryGUID?.getPointer(this)) }
    fun GetItemType(pItemType: CPointer<*>?): Int = checkHresult(abiIWiaItem2_8(ptr, pItemType))
    fun GetItemType(pItemType: CValuesRef<*>?): Int = memScoped { GetItemType(pItemType?.getPointer(this)) }
    fun DeviceDlg(lFlags: Int, hwndParent: CPointer<*>?, bstrFolderName: CPointer<*>?, bstrFilename: CPointer<*>?, plNumFiles: CPointer<*>?, ppbstrFilePaths: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiIWiaItem2_9(ptr, lFlags, hwndParent, bstrFolderName, bstrFilename, plNumFiles, ppbstrFilePaths, ppItem))
    fun DeviceDlg(lFlags: Int, hwndParent: CValuesRef<*>?, bstrFolderName: CValuesRef<*>?, bstrFilename: CValuesRef<*>?, plNumFiles: CValuesRef<*>?, ppbstrFilePaths: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { DeviceDlg(lFlags, hwndParent?.getPointer(this), bstrFolderName?.getPointer(this), bstrFilename?.getPointer(this), plNumFiles?.getPointer(this), ppbstrFilePaths?.getPointer(this), ppItem?.getPointer(this)) }
    fun DeviceCommand(lFlags: Int, pCmdGUID: CPointer<*>?, ppIWiaItem2: CPointer<*>?): Int = checkHresult(abiIWiaItem2_10(ptr, lFlags, pCmdGUID, ppIWiaItem2))
    fun DeviceCommand(lFlags: Int, pCmdGUID: CValuesRef<*>?, ppIWiaItem2: CValuesRef<*>?): Int = memScoped { DeviceCommand(lFlags, pCmdGUID?.getPointer(this), ppIWiaItem2?.getPointer(this)) }
    fun EnumDeviceCapabilities(lFlags: Int, ppIEnumWIA_DEV_CAPS: CPointer<*>?): Int = checkHresult(abiIWiaItem2_11(ptr, lFlags, ppIEnumWIA_DEV_CAPS))
    fun EnumDeviceCapabilities(lFlags: Int, ppIEnumWIA_DEV_CAPS: CValuesRef<*>?): Int = memScoped { EnumDeviceCapabilities(lFlags, ppIEnumWIA_DEV_CAPS?.getPointer(this)) }
    fun CheckExtension(lFlags: Int, bstrName: CPointer<*>?, riidExtensionInterface: CPointer<*>?, pbExtensionExists: CPointer<*>?): Int = checkHresult(abiIWiaItem2_12(ptr, lFlags, bstrName, riidExtensionInterface, pbExtensionExists))
    fun CheckExtension(lFlags: Int, bstrName: CValuesRef<*>?, riidExtensionInterface: CValuesRef<*>?, pbExtensionExists: CValuesRef<*>?): Int = memScoped { CheckExtension(lFlags, bstrName?.getPointer(this), riidExtensionInterface?.getPointer(this), pbExtensionExists?.getPointer(this)) }
    fun GetExtension(lFlags: Int, bstrName: CPointer<*>?, riidExtensionInterface: CPointer<*>?, ppOut: CPointer<*>?): Int = checkHresult(abiIWiaItem2_13(ptr, lFlags, bstrName, riidExtensionInterface, ppOut))
    fun GetExtension(lFlags: Int, bstrName: CValuesRef<*>?, riidExtensionInterface: CValuesRef<*>?, ppOut: CValuesRef<*>?): Int = memScoped { GetExtension(lFlags, bstrName?.getPointer(this), riidExtensionInterface?.getPointer(this), ppOut?.getPointer(this)) }
    fun GetParentItem(ppIWiaItem2: CPointer<*>?): Int = checkHresult(abiIWiaItem2_14(ptr, ppIWiaItem2))
    fun GetParentItem(ppIWiaItem2: CValuesRef<*>?): Int = memScoped { GetParentItem(ppIWiaItem2?.getPointer(this)) }
    fun GetRootItem(ppIWiaItem2: CPointer<*>?): Int = checkHresult(abiIWiaItem2_15(ptr, ppIWiaItem2))
    fun GetRootItem(ppIWiaItem2: CValuesRef<*>?): Int = memScoped { GetRootItem(ppIWiaItem2?.getPointer(this)) }
    fun GetPreviewComponent(lFlags: Int, ppWiaPreview: CPointer<*>?): Int = checkHresult(abiIWiaItem2_16(ptr, lFlags, ppWiaPreview))
    fun GetPreviewComponent(lFlags: Int, ppWiaPreview: CValuesRef<*>?): Int = memScoped { GetPreviewComponent(lFlags, ppWiaPreview?.getPointer(this)) }
    fun EnumRegisterEventInfo(lFlags: Int, pEventGUID: CPointer<*>?, ppIEnum: CPointer<*>?): Int = checkHresult(abiIWiaItem2_17(ptr, lFlags, pEventGUID, ppIEnum))
    fun EnumRegisterEventInfo(lFlags: Int, pEventGUID: CValuesRef<*>?, ppIEnum: CValuesRef<*>?): Int = memScoped { EnumRegisterEventInfo(lFlags, pEventGUID?.getPointer(this), ppIEnum?.getPointer(this)) }
    fun Diagnostic(ulSize: UInt, pBuffer: CPointer<*>?): Int = checkHresult(abiIWiaItem2_18(ptr, ulSize, pBuffer))
    fun Diagnostic(ulSize: UInt, pBuffer: CValuesRef<*>?): Int = memScoped { Diagnostic(ulSize, pBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cba0075u, 0x1287u, 0x407du, 0x9b77cf0e030435ccuL)
    }
}

interface IWiaItem2Impl {
    fun CreateChildItem(lItemFlags: Int, lCreationFlags: Int, bstrItemName: COpaquePointer?, ppIWiaItem2: COpaquePointer?): Int
    fun DeleteItem(lFlags: Int): Int
    fun EnumChildItems(pCategoryGUID: COpaquePointer?, ppIEnumWiaItem2: COpaquePointer?): Int
    fun FindItemByName(lFlags: Int, bstrFullItemName: COpaquePointer?, ppIWiaItem2: COpaquePointer?): Int
    fun GetItemCategory(pItemCategoryGUID: COpaquePointer?): Int
    fun GetItemType(pItemType: COpaquePointer?): Int
    fun DeviceDlg(lFlags: Int, hwndParent: COpaquePointer?, bstrFolderName: COpaquePointer?, bstrFilename: COpaquePointer?, plNumFiles: COpaquePointer?, ppbstrFilePaths: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun DeviceCommand(lFlags: Int, pCmdGUID: COpaquePointer?, ppIWiaItem2: COpaquePointer?): Int
    fun EnumDeviceCapabilities(lFlags: Int, ppIEnumWIA_DEV_CAPS: COpaquePointer?): Int
    fun CheckExtension(lFlags: Int, bstrName: COpaquePointer?, riidExtensionInterface: COpaquePointer?, pbExtensionExists: COpaquePointer?): Int
    fun GetExtension(lFlags: Int, bstrName: COpaquePointer?, riidExtensionInterface: COpaquePointer?, ppOut: COpaquePointer?): Int
    fun GetParentItem(ppIWiaItem2: COpaquePointer?): Int
    fun GetRootItem(ppIWiaItem2: COpaquePointer?): Int
    fun GetPreviewComponent(lFlags: Int, ppWiaPreview: COpaquePointer?): Int
    fun EnumRegisterEventInfo(lFlags: Int, pEventGUID: COpaquePointer?, ppIEnum: COpaquePointer?): Int
    fun Diagnostic(ulSize: UInt, pBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6cba0075u, 0x1287u, 0x407du, 0x9b77cf0e030435ccuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6cba0075u, 0x1287u, 0x407du, 0x9b77cf0e030435ccuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).CreateChildItem(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaItem2Impl).DeleteItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).EnumChildItems(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).FindItemByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).GetItemCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).GetItemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).DeviceDlg(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).DeviceCommand(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).EnumDeviceCapabilities(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).CheckExtension(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).GetExtension(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).GetParentItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).GetRootItem(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).GetPreviewComponent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).EnumRegisterEventInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWiaItem2Impl).Diagnostic(a0, a1) } },
            ))
        }
    }
}

private fun abiIWiaItemExtras_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaItemExtras_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIWiaItemExtras_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWiaItemExtras(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetExtendedErrorInfo(bstrErrorText: CPointer<*>?): Int = checkHresult(abiIWiaItemExtras_3(ptr, bstrErrorText))
    fun GetExtendedErrorInfo(bstrErrorText: CValuesRef<*>?): Int = memScoped { GetExtendedErrorInfo(bstrErrorText?.getPointer(this)) }
    fun Escape(dwEscapeCode: UInt, lpInData: CPointer<*>?, cbInDataSize: UInt, pOutData: CPointer<*>?, dwOutDataSize: UInt, pdwActualDataSize: CPointer<*>?): Int = checkHresult(abiIWiaItemExtras_4(ptr, dwEscapeCode, lpInData, cbInDataSize, pOutData, dwOutDataSize, pdwActualDataSize))
    fun Escape(dwEscapeCode: UInt, lpInData: CValuesRef<*>?, cbInDataSize: UInt, pOutData: CValuesRef<*>?, dwOutDataSize: UInt, pdwActualDataSize: CValuesRef<*>?): Int = memScoped { Escape(dwEscapeCode, lpInData?.getPointer(this), cbInDataSize, pOutData?.getPointer(this), dwOutDataSize, pdwActualDataSize?.getPointer(this)) }
    fun CancelPendingIO(): Int = checkHresult(abiIWiaItemExtras_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6291ef2cu, 0x36efu, 0x4532u, 0x876a8e132593778duL)
    }
}

interface IWiaItemExtrasImpl {
    fun GetExtendedErrorInfo(bstrErrorText: COpaquePointer?): Int
    fun Escape(dwEscapeCode: UInt, lpInData: COpaquePointer?, cbInDataSize: UInt, pOutData: COpaquePointer?, dwOutDataSize: UInt, pdwActualDataSize: COpaquePointer?): Int
    fun CancelPendingIO(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6291ef2cu, 0x36efu, 0x4532u, 0x876a8e132593778duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6291ef2cu, 0x36efu, 0x4532u, 0x876a8e132593778duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaItemExtrasImpl).GetExtendedErrorInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IWiaItemExtrasImpl).Escape(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWiaItemExtrasImpl).CancelPendingIO() } },
            ))
        }
    }
}

private fun abiIWiaLog_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaLog_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaLog_5(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

open class IWiaLog(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitializeLog(hInstance: Int): Int = checkHresult(abiIWiaLog_3(ptr, hInstance))
    fun hResult(hResult: Int): Int = checkHresult(abiIWiaLog_4(ptr, hResult))
    fun Log(lFlags: Int, lResID: Int, lDetail: Int, bstrText: CPointer<*>?): Int = checkHresult(abiIWiaLog_5(ptr, lFlags, lResID, lDetail, bstrText))
    fun Log(lFlags: Int, lResID: Int, lDetail: Int, bstrText: CValuesRef<*>?): Int = memScoped { Log(lFlags, lResID, lDetail, bstrText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa00c10b6u, 0x82a1u, 0x452fu, 0x8b6c86062aad6890uL)
    }
}

interface IWiaLogImpl {
    fun InitializeLog(hInstance: Int): Int
    fun hResult(hResult: Int): Int
    fun Log(lFlags: Int, lResID: Int, lDetail: Int, bstrText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa00c10b6u, 0x82a1u, 0x452fu, 0x8b6c86062aad6890uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa00c10b6u, 0x82a1u, 0x452fu, 0x8b6c86062aad6890uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaLogImpl).InitializeLog(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaLogImpl).hResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWiaLogImpl).Log(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWiaLogEx_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaLogEx_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaLogEx_5(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

private fun abiIWiaLogEx_6(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIWiaLogEx_7(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

open class IWiaLogEx(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitializeLogEx(hInstance: CPointer<*>?): Int = checkHresult(abiIWiaLogEx_3(ptr, hInstance))
    fun InitializeLogEx(hInstance: CValuesRef<*>?): Int = memScoped { InitializeLogEx(hInstance?.getPointer(this)) }
    fun hResult(hResult: Int): Int = checkHresult(abiIWiaLogEx_4(ptr, hResult))
    fun Log(lFlags: Int, lResID: Int, lDetail: Int, bstrText: CPointer<*>?): Int = checkHresult(abiIWiaLogEx_5(ptr, lFlags, lResID, lDetail, bstrText))
    fun Log(lFlags: Int, lResID: Int, lDetail: Int, bstrText: CValuesRef<*>?): Int = memScoped { Log(lFlags, lResID, lDetail, bstrText?.getPointer(this)) }
    fun hResultEx(lMethodId: Int, hResult: Int): Int = checkHresult(abiIWiaLogEx_6(ptr, lMethodId, hResult))
    fun LogEx(lMethodId: Int, lFlags: Int, lResID: Int, lDetail: Int, bstrText: CPointer<*>?): Int = checkHresult(abiIWiaLogEx_7(ptr, lMethodId, lFlags, lResID, lDetail, bstrText))
    fun LogEx(lMethodId: Int, lFlags: Int, lResID: Int, lDetail: Int, bstrText: CValuesRef<*>?): Int = memScoped { LogEx(lMethodId, lFlags, lResID, lDetail, bstrText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf1f22acu, 0x7a40u, 0x4787u, 0xb421aeb47a1fbd0buL)
    }
}

interface IWiaLogExImpl {
    fun InitializeLogEx(hInstance: COpaquePointer?): Int
    fun hResult(hResult: Int): Int
    fun Log(lFlags: Int, lResID: Int, lDetail: Int, bstrText: COpaquePointer?): Int
    fun hResultEx(lMethodId: Int, hResult: Int): Int
    fun LogEx(lMethodId: Int, lFlags: Int, lResID: Int, lDetail: Int, bstrText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf1f22acu, 0x7a40u, 0x4787u, 0xb421aeb47a1fbd0buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaf1f22acu, 0x7a40u, 0x4787u, 0xb421aeb47a1fbd0buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaLogExImpl).InitializeLogEx(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaLogExImpl).hResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: COpaquePointer? -> implemented(self) { (it as IWiaLogExImpl).Log(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IWiaLogExImpl).hResultEx(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IWiaLogExImpl).LogEx(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIWiaMiniDrv_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8))

private fun abiIWiaMiniDrv_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWiaMiniDrv_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWiaMiniDrv_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3), address(a4))

private fun abiIWiaMiniDrv_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIWiaMiniDrv_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3), address(a4))

private fun abiIWiaMiniDrv_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWiaMiniDrv_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWiaMiniDrv_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWiaMiniDrv_12(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

private fun abiIWiaMiniDrv_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIWiaMiniDrv_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIWiaMiniDrv_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIWiaMiniDrv_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaMiniDrv_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

private fun abiIWiaMiniDrv_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIWiaMiniDrv_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWiaMiniDrv(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun drvInitializeWia(__MIDL__IWiaMiniDrv0000: CPointer<*>?, __MIDL__IWiaMiniDrv0001: Int, __MIDL__IWiaMiniDrv0002: CPointer<*>?, __MIDL__IWiaMiniDrv0003: CPointer<*>?, __MIDL__IWiaMiniDrv0004: CPointer<*>?, __MIDL__IWiaMiniDrv0005: CPointer<*>?, __MIDL__IWiaMiniDrv0006: CPointer<*>?, __MIDL__IWiaMiniDrv0007: CPointer<*>?, __MIDL__IWiaMiniDrv0008: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_3(ptr, __MIDL__IWiaMiniDrv0000, __MIDL__IWiaMiniDrv0001, __MIDL__IWiaMiniDrv0002, __MIDL__IWiaMiniDrv0003, __MIDL__IWiaMiniDrv0004, __MIDL__IWiaMiniDrv0005, __MIDL__IWiaMiniDrv0006, __MIDL__IWiaMiniDrv0007, __MIDL__IWiaMiniDrv0008))
    fun drvInitializeWia(__MIDL__IWiaMiniDrv0000: CValuesRef<*>?, __MIDL__IWiaMiniDrv0001: Int, __MIDL__IWiaMiniDrv0002: CValuesRef<*>?, __MIDL__IWiaMiniDrv0003: CValuesRef<*>?, __MIDL__IWiaMiniDrv0004: CValuesRef<*>?, __MIDL__IWiaMiniDrv0005: CValuesRef<*>?, __MIDL__IWiaMiniDrv0006: CValuesRef<*>?, __MIDL__IWiaMiniDrv0007: CValuesRef<*>?, __MIDL__IWiaMiniDrv0008: CValuesRef<*>?): Int = memScoped { drvInitializeWia(__MIDL__IWiaMiniDrv0000?.getPointer(this), __MIDL__IWiaMiniDrv0001, __MIDL__IWiaMiniDrv0002?.getPointer(this), __MIDL__IWiaMiniDrv0003?.getPointer(this), __MIDL__IWiaMiniDrv0004?.getPointer(this), __MIDL__IWiaMiniDrv0005?.getPointer(this), __MIDL__IWiaMiniDrv0006?.getPointer(this), __MIDL__IWiaMiniDrv0007?.getPointer(this), __MIDL__IWiaMiniDrv0008?.getPointer(this)) }
    fun drvAcquireItemData(__MIDL__IWiaMiniDrv0009: CPointer<*>?, __MIDL__IWiaMiniDrv0010: Int, __MIDL__IWiaMiniDrv0011: CPointer<*>?, __MIDL__IWiaMiniDrv0012: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_4(ptr, __MIDL__IWiaMiniDrv0009, __MIDL__IWiaMiniDrv0010, __MIDL__IWiaMiniDrv0011, __MIDL__IWiaMiniDrv0012))
    fun drvAcquireItemData(__MIDL__IWiaMiniDrv0009: CValuesRef<*>?, __MIDL__IWiaMiniDrv0010: Int, __MIDL__IWiaMiniDrv0011: CValuesRef<*>?, __MIDL__IWiaMiniDrv0012: CValuesRef<*>?): Int = memScoped { drvAcquireItemData(__MIDL__IWiaMiniDrv0009?.getPointer(this), __MIDL__IWiaMiniDrv0010, __MIDL__IWiaMiniDrv0011?.getPointer(this), __MIDL__IWiaMiniDrv0012?.getPointer(this)) }
    fun drvInitItemProperties(__MIDL__IWiaMiniDrv0013: CPointer<*>?, __MIDL__IWiaMiniDrv0014: Int, __MIDL__IWiaMiniDrv0015: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_5(ptr, __MIDL__IWiaMiniDrv0013, __MIDL__IWiaMiniDrv0014, __MIDL__IWiaMiniDrv0015))
    fun drvInitItemProperties(__MIDL__IWiaMiniDrv0013: CValuesRef<*>?, __MIDL__IWiaMiniDrv0014: Int, __MIDL__IWiaMiniDrv0015: CValuesRef<*>?): Int = memScoped { drvInitItemProperties(__MIDL__IWiaMiniDrv0013?.getPointer(this), __MIDL__IWiaMiniDrv0014, __MIDL__IWiaMiniDrv0015?.getPointer(this)) }
    fun drvValidateItemProperties(__MIDL__IWiaMiniDrv0016: CPointer<*>?, __MIDL__IWiaMiniDrv0017: Int, __MIDL__IWiaMiniDrv0018: UInt, __MIDL__IWiaMiniDrv0019: CPointer<*>?, __MIDL__IWiaMiniDrv0020: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_6(ptr, __MIDL__IWiaMiniDrv0016, __MIDL__IWiaMiniDrv0017, __MIDL__IWiaMiniDrv0018, __MIDL__IWiaMiniDrv0019, __MIDL__IWiaMiniDrv0020))
    fun drvValidateItemProperties(__MIDL__IWiaMiniDrv0016: CValuesRef<*>?, __MIDL__IWiaMiniDrv0017: Int, __MIDL__IWiaMiniDrv0018: UInt, __MIDL__IWiaMiniDrv0019: CValuesRef<*>?, __MIDL__IWiaMiniDrv0020: CValuesRef<*>?): Int = memScoped { drvValidateItemProperties(__MIDL__IWiaMiniDrv0016?.getPointer(this), __MIDL__IWiaMiniDrv0017, __MIDL__IWiaMiniDrv0018, __MIDL__IWiaMiniDrv0019?.getPointer(this), __MIDL__IWiaMiniDrv0020?.getPointer(this)) }
    fun drvWriteItemProperties(__MIDL__IWiaMiniDrv0021: CPointer<*>?, __MIDL__IWiaMiniDrv0022: Int, __MIDL__IWiaMiniDrv0023: CPointer<*>?, __MIDL__IWiaMiniDrv0024: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_7(ptr, __MIDL__IWiaMiniDrv0021, __MIDL__IWiaMiniDrv0022, __MIDL__IWiaMiniDrv0023, __MIDL__IWiaMiniDrv0024))
    fun drvWriteItemProperties(__MIDL__IWiaMiniDrv0021: CValuesRef<*>?, __MIDL__IWiaMiniDrv0022: Int, __MIDL__IWiaMiniDrv0023: CValuesRef<*>?, __MIDL__IWiaMiniDrv0024: CValuesRef<*>?): Int = memScoped { drvWriteItemProperties(__MIDL__IWiaMiniDrv0021?.getPointer(this), __MIDL__IWiaMiniDrv0022, __MIDL__IWiaMiniDrv0023?.getPointer(this), __MIDL__IWiaMiniDrv0024?.getPointer(this)) }
    fun drvReadItemProperties(__MIDL__IWiaMiniDrv0025: CPointer<*>?, __MIDL__IWiaMiniDrv0026: Int, __MIDL__IWiaMiniDrv0027: UInt, __MIDL__IWiaMiniDrv0028: CPointer<*>?, __MIDL__IWiaMiniDrv0029: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_8(ptr, __MIDL__IWiaMiniDrv0025, __MIDL__IWiaMiniDrv0026, __MIDL__IWiaMiniDrv0027, __MIDL__IWiaMiniDrv0028, __MIDL__IWiaMiniDrv0029))
    fun drvReadItemProperties(__MIDL__IWiaMiniDrv0025: CValuesRef<*>?, __MIDL__IWiaMiniDrv0026: Int, __MIDL__IWiaMiniDrv0027: UInt, __MIDL__IWiaMiniDrv0028: CValuesRef<*>?, __MIDL__IWiaMiniDrv0029: CValuesRef<*>?): Int = memScoped { drvReadItemProperties(__MIDL__IWiaMiniDrv0025?.getPointer(this), __MIDL__IWiaMiniDrv0026, __MIDL__IWiaMiniDrv0027, __MIDL__IWiaMiniDrv0028?.getPointer(this), __MIDL__IWiaMiniDrv0029?.getPointer(this)) }
    fun drvLockWiaDevice(__MIDL__IWiaMiniDrv0030: CPointer<*>?, __MIDL__IWiaMiniDrv0031: Int, __MIDL__IWiaMiniDrv0032: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_9(ptr, __MIDL__IWiaMiniDrv0030, __MIDL__IWiaMiniDrv0031, __MIDL__IWiaMiniDrv0032))
    fun drvLockWiaDevice(__MIDL__IWiaMiniDrv0030: CValuesRef<*>?, __MIDL__IWiaMiniDrv0031: Int, __MIDL__IWiaMiniDrv0032: CValuesRef<*>?): Int = memScoped { drvLockWiaDevice(__MIDL__IWiaMiniDrv0030?.getPointer(this), __MIDL__IWiaMiniDrv0031, __MIDL__IWiaMiniDrv0032?.getPointer(this)) }
    fun drvUnLockWiaDevice(__MIDL__IWiaMiniDrv0033: CPointer<*>?, __MIDL__IWiaMiniDrv0034: Int, __MIDL__IWiaMiniDrv0035: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_10(ptr, __MIDL__IWiaMiniDrv0033, __MIDL__IWiaMiniDrv0034, __MIDL__IWiaMiniDrv0035))
    fun drvUnLockWiaDevice(__MIDL__IWiaMiniDrv0033: CValuesRef<*>?, __MIDL__IWiaMiniDrv0034: Int, __MIDL__IWiaMiniDrv0035: CValuesRef<*>?): Int = memScoped { drvUnLockWiaDevice(__MIDL__IWiaMiniDrv0033?.getPointer(this), __MIDL__IWiaMiniDrv0034, __MIDL__IWiaMiniDrv0035?.getPointer(this)) }
    fun drvAnalyzeItem(__MIDL__IWiaMiniDrv0036: CPointer<*>?, __MIDL__IWiaMiniDrv0037: Int, __MIDL__IWiaMiniDrv0038: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_11(ptr, __MIDL__IWiaMiniDrv0036, __MIDL__IWiaMiniDrv0037, __MIDL__IWiaMiniDrv0038))
    fun drvAnalyzeItem(__MIDL__IWiaMiniDrv0036: CValuesRef<*>?, __MIDL__IWiaMiniDrv0037: Int, __MIDL__IWiaMiniDrv0038: CValuesRef<*>?): Int = memScoped { drvAnalyzeItem(__MIDL__IWiaMiniDrv0036?.getPointer(this), __MIDL__IWiaMiniDrv0037, __MIDL__IWiaMiniDrv0038?.getPointer(this)) }
    fun drvGetDeviceErrorStr(__MIDL__IWiaMiniDrv0039: Int, __MIDL__IWiaMiniDrv0040: Int, __MIDL__IWiaMiniDrv0041: CPointer<*>?, __MIDL__IWiaMiniDrv0042: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_12(ptr, __MIDL__IWiaMiniDrv0039, __MIDL__IWiaMiniDrv0040, __MIDL__IWiaMiniDrv0041, __MIDL__IWiaMiniDrv0042))
    fun drvGetDeviceErrorStr(__MIDL__IWiaMiniDrv0039: Int, __MIDL__IWiaMiniDrv0040: Int, __MIDL__IWiaMiniDrv0041: CValuesRef<*>?, __MIDL__IWiaMiniDrv0042: CValuesRef<*>?): Int = memScoped { drvGetDeviceErrorStr(__MIDL__IWiaMiniDrv0039, __MIDL__IWiaMiniDrv0040, __MIDL__IWiaMiniDrv0041?.getPointer(this), __MIDL__IWiaMiniDrv0042?.getPointer(this)) }
    fun drvDeviceCommand(__MIDL__IWiaMiniDrv0043: CPointer<*>?, __MIDL__IWiaMiniDrv0044: Int, __MIDL__IWiaMiniDrv0045: CPointer<*>?, __MIDL__IWiaMiniDrv0046: CPointer<*>?, __MIDL__IWiaMiniDrv0047: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_13(ptr, __MIDL__IWiaMiniDrv0043, __MIDL__IWiaMiniDrv0044, __MIDL__IWiaMiniDrv0045, __MIDL__IWiaMiniDrv0046, __MIDL__IWiaMiniDrv0047))
    fun drvDeviceCommand(__MIDL__IWiaMiniDrv0043: CValuesRef<*>?, __MIDL__IWiaMiniDrv0044: Int, __MIDL__IWiaMiniDrv0045: CValuesRef<*>?, __MIDL__IWiaMiniDrv0046: CValuesRef<*>?, __MIDL__IWiaMiniDrv0047: CValuesRef<*>?): Int = memScoped { drvDeviceCommand(__MIDL__IWiaMiniDrv0043?.getPointer(this), __MIDL__IWiaMiniDrv0044, __MIDL__IWiaMiniDrv0045?.getPointer(this), __MIDL__IWiaMiniDrv0046?.getPointer(this), __MIDL__IWiaMiniDrv0047?.getPointer(this)) }
    fun drvGetCapabilities(__MIDL__IWiaMiniDrv0048: CPointer<*>?, __MIDL__IWiaMiniDrv0049: Int, __MIDL__IWiaMiniDrv0050: CPointer<*>?, __MIDL__IWiaMiniDrv0051: CPointer<*>?, __MIDL__IWiaMiniDrv0052: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_14(ptr, __MIDL__IWiaMiniDrv0048, __MIDL__IWiaMiniDrv0049, __MIDL__IWiaMiniDrv0050, __MIDL__IWiaMiniDrv0051, __MIDL__IWiaMiniDrv0052))
    fun drvGetCapabilities(__MIDL__IWiaMiniDrv0048: CValuesRef<*>?, __MIDL__IWiaMiniDrv0049: Int, __MIDL__IWiaMiniDrv0050: CValuesRef<*>?, __MIDL__IWiaMiniDrv0051: CValuesRef<*>?, __MIDL__IWiaMiniDrv0052: CValuesRef<*>?): Int = memScoped { drvGetCapabilities(__MIDL__IWiaMiniDrv0048?.getPointer(this), __MIDL__IWiaMiniDrv0049, __MIDL__IWiaMiniDrv0050?.getPointer(this), __MIDL__IWiaMiniDrv0051?.getPointer(this), __MIDL__IWiaMiniDrv0052?.getPointer(this)) }
    fun drvDeleteItem(__MIDL__IWiaMiniDrv0053: CPointer<*>?, __MIDL__IWiaMiniDrv0054: Int, __MIDL__IWiaMiniDrv0055: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_15(ptr, __MIDL__IWiaMiniDrv0053, __MIDL__IWiaMiniDrv0054, __MIDL__IWiaMiniDrv0055))
    fun drvDeleteItem(__MIDL__IWiaMiniDrv0053: CValuesRef<*>?, __MIDL__IWiaMiniDrv0054: Int, __MIDL__IWiaMiniDrv0055: CValuesRef<*>?): Int = memScoped { drvDeleteItem(__MIDL__IWiaMiniDrv0053?.getPointer(this), __MIDL__IWiaMiniDrv0054, __MIDL__IWiaMiniDrv0055?.getPointer(this)) }
    fun drvFreeDrvItemContext(__MIDL__IWiaMiniDrv0056: Int, __MIDL__IWiaMiniDrv0057: CPointer<*>?, __MIDL__IWiaMiniDrv0058: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_16(ptr, __MIDL__IWiaMiniDrv0056, __MIDL__IWiaMiniDrv0057, __MIDL__IWiaMiniDrv0058))
    fun drvFreeDrvItemContext(__MIDL__IWiaMiniDrv0056: Int, __MIDL__IWiaMiniDrv0057: CValuesRef<*>?, __MIDL__IWiaMiniDrv0058: CValuesRef<*>?): Int = memScoped { drvFreeDrvItemContext(__MIDL__IWiaMiniDrv0056, __MIDL__IWiaMiniDrv0057?.getPointer(this), __MIDL__IWiaMiniDrv0058?.getPointer(this)) }
    fun drvGetWiaFormatInfo(__MIDL__IWiaMiniDrv0059: CPointer<*>?, __MIDL__IWiaMiniDrv0060: Int, __MIDL__IWiaMiniDrv0061: CPointer<*>?, __MIDL__IWiaMiniDrv0062: CPointer<*>?, __MIDL__IWiaMiniDrv0063: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_17(ptr, __MIDL__IWiaMiniDrv0059, __MIDL__IWiaMiniDrv0060, __MIDL__IWiaMiniDrv0061, __MIDL__IWiaMiniDrv0062, __MIDL__IWiaMiniDrv0063))
    fun drvGetWiaFormatInfo(__MIDL__IWiaMiniDrv0059: CValuesRef<*>?, __MIDL__IWiaMiniDrv0060: Int, __MIDL__IWiaMiniDrv0061: CValuesRef<*>?, __MIDL__IWiaMiniDrv0062: CValuesRef<*>?, __MIDL__IWiaMiniDrv0063: CValuesRef<*>?): Int = memScoped { drvGetWiaFormatInfo(__MIDL__IWiaMiniDrv0059?.getPointer(this), __MIDL__IWiaMiniDrv0060, __MIDL__IWiaMiniDrv0061?.getPointer(this), __MIDL__IWiaMiniDrv0062?.getPointer(this), __MIDL__IWiaMiniDrv0063?.getPointer(this)) }
    fun drvNotifyPnpEvent(pEventGUID: CPointer<*>?, bstrDeviceID: CPointer<*>?, ulReserved: UInt): Int = checkHresult(abiIWiaMiniDrv_18(ptr, pEventGUID, bstrDeviceID, ulReserved))
    fun drvNotifyPnpEvent(pEventGUID: CValuesRef<*>?, bstrDeviceID: CValuesRef<*>?, ulReserved: UInt): Int = memScoped { drvNotifyPnpEvent(pEventGUID?.getPointer(this), bstrDeviceID?.getPointer(this), ulReserved) }
    fun drvUnInitializeWia(__MIDL__IWiaMiniDrv0064: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrv_19(ptr, __MIDL__IWiaMiniDrv0064))
    fun drvUnInitializeWia(__MIDL__IWiaMiniDrv0064: CValuesRef<*>?): Int = memScoped { drvUnInitializeWia(__MIDL__IWiaMiniDrv0064?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8cdee14u, 0x3c6cu, 0x11d2u, 0x9a3500c04fa36145uL)
    }
}

interface IWiaMiniDrvImpl {
    fun drvInitializeWia(__MIDL__IWiaMiniDrv0000: COpaquePointer?, __MIDL__IWiaMiniDrv0001: Int, __MIDL__IWiaMiniDrv0002: COpaquePointer?, __MIDL__IWiaMiniDrv0003: COpaquePointer?, __MIDL__IWiaMiniDrv0004: COpaquePointer?, __MIDL__IWiaMiniDrv0005: COpaquePointer?, __MIDL__IWiaMiniDrv0006: COpaquePointer?, __MIDL__IWiaMiniDrv0007: COpaquePointer?, __MIDL__IWiaMiniDrv0008: COpaquePointer?): Int
    fun drvAcquireItemData(__MIDL__IWiaMiniDrv0009: COpaquePointer?, __MIDL__IWiaMiniDrv0010: Int, __MIDL__IWiaMiniDrv0011: COpaquePointer?, __MIDL__IWiaMiniDrv0012: COpaquePointer?): Int
    fun drvInitItemProperties(__MIDL__IWiaMiniDrv0013: COpaquePointer?, __MIDL__IWiaMiniDrv0014: Int, __MIDL__IWiaMiniDrv0015: COpaquePointer?): Int
    fun drvValidateItemProperties(__MIDL__IWiaMiniDrv0016: COpaquePointer?, __MIDL__IWiaMiniDrv0017: Int, __MIDL__IWiaMiniDrv0018: UInt, __MIDL__IWiaMiniDrv0019: COpaquePointer?, __MIDL__IWiaMiniDrv0020: COpaquePointer?): Int
    fun drvWriteItemProperties(__MIDL__IWiaMiniDrv0021: COpaquePointer?, __MIDL__IWiaMiniDrv0022: Int, __MIDL__IWiaMiniDrv0023: COpaquePointer?, __MIDL__IWiaMiniDrv0024: COpaquePointer?): Int
    fun drvReadItemProperties(__MIDL__IWiaMiniDrv0025: COpaquePointer?, __MIDL__IWiaMiniDrv0026: Int, __MIDL__IWiaMiniDrv0027: UInt, __MIDL__IWiaMiniDrv0028: COpaquePointer?, __MIDL__IWiaMiniDrv0029: COpaquePointer?): Int
    fun drvLockWiaDevice(__MIDL__IWiaMiniDrv0030: COpaquePointer?, __MIDL__IWiaMiniDrv0031: Int, __MIDL__IWiaMiniDrv0032: COpaquePointer?): Int
    fun drvUnLockWiaDevice(__MIDL__IWiaMiniDrv0033: COpaquePointer?, __MIDL__IWiaMiniDrv0034: Int, __MIDL__IWiaMiniDrv0035: COpaquePointer?): Int
    fun drvAnalyzeItem(__MIDL__IWiaMiniDrv0036: COpaquePointer?, __MIDL__IWiaMiniDrv0037: Int, __MIDL__IWiaMiniDrv0038: COpaquePointer?): Int
    fun drvGetDeviceErrorStr(__MIDL__IWiaMiniDrv0039: Int, __MIDL__IWiaMiniDrv0040: Int, __MIDL__IWiaMiniDrv0041: COpaquePointer?, __MIDL__IWiaMiniDrv0042: COpaquePointer?): Int
    fun drvDeviceCommand(__MIDL__IWiaMiniDrv0043: COpaquePointer?, __MIDL__IWiaMiniDrv0044: Int, __MIDL__IWiaMiniDrv0045: COpaquePointer?, __MIDL__IWiaMiniDrv0046: COpaquePointer?, __MIDL__IWiaMiniDrv0047: COpaquePointer?): Int
    fun drvGetCapabilities(__MIDL__IWiaMiniDrv0048: COpaquePointer?, __MIDL__IWiaMiniDrv0049: Int, __MIDL__IWiaMiniDrv0050: COpaquePointer?, __MIDL__IWiaMiniDrv0051: COpaquePointer?, __MIDL__IWiaMiniDrv0052: COpaquePointer?): Int
    fun drvDeleteItem(__MIDL__IWiaMiniDrv0053: COpaquePointer?, __MIDL__IWiaMiniDrv0054: Int, __MIDL__IWiaMiniDrv0055: COpaquePointer?): Int
    fun drvFreeDrvItemContext(__MIDL__IWiaMiniDrv0056: Int, __MIDL__IWiaMiniDrv0057: COpaquePointer?, __MIDL__IWiaMiniDrv0058: COpaquePointer?): Int
    fun drvGetWiaFormatInfo(__MIDL__IWiaMiniDrv0059: COpaquePointer?, __MIDL__IWiaMiniDrv0060: Int, __MIDL__IWiaMiniDrv0061: COpaquePointer?, __MIDL__IWiaMiniDrv0062: COpaquePointer?, __MIDL__IWiaMiniDrv0063: COpaquePointer?): Int
    fun drvNotifyPnpEvent(pEventGUID: COpaquePointer?, bstrDeviceID: COpaquePointer?, ulReserved: UInt): Int
    fun drvUnInitializeWia(__MIDL__IWiaMiniDrv0064: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8cdee14u, 0x3c6cu, 0x11d2u, 0x9a3500c04fa36145uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8cdee14u, 0x3c6cu, 0x11d2u, 0x9a3500c04fa36145uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvInitializeWia(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvAcquireItemData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvInitItemProperties(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvValidateItemProperties(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvWriteItemProperties(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvReadItemProperties(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvLockWiaDevice(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvUnLockWiaDevice(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvAnalyzeItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvGetDeviceErrorStr(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvDeviceCommand(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvGetCapabilities(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvDeleteItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvFreeDrvItemContext(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvGetWiaFormatInfo(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWiaMiniDrvImpl).drvNotifyPnpEvent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvImpl).drvUnInitializeWia(a0) } },
            ))
        }
    }
}

private fun abiIWiaMiniDrvCallBack_3(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?, a6: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Long, Int) -> Int>>()!!(address(self), a0, a1, a2, a3, a4, address(a5), a6)

open class IWiaMiniDrvCallBack(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MiniDrvCallback(lReason: Int, lStatus: Int, lPercentComplete: Int, lOffset: Int, lLength: Int, pTranCtx: CPointer<*>?, lReserved: Int): Int = checkHresult(abiIWiaMiniDrvCallBack_3(ptr, lReason, lStatus, lPercentComplete, lOffset, lLength, pTranCtx, lReserved))
    fun MiniDrvCallback(lReason: Int, lStatus: Int, lPercentComplete: Int, lOffset: Int, lLength: Int, pTranCtx: CValuesRef<*>?, lReserved: Int): Int = memScoped { MiniDrvCallback(lReason, lStatus, lPercentComplete, lOffset, lLength, pTranCtx?.getPointer(this), lReserved) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33a57d5au, 0x3de8u, 0x11d2u, 0x9a3600c04fa36145uL)
    }
}

interface IWiaMiniDrvCallBackImpl {
    fun MiniDrvCallback(lReason: Int, lStatus: Int, lPercentComplete: Int, lOffset: Int, lLength: Int, pTranCtx: COpaquePointer?, lReserved: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33a57d5au, 0x3de8u, 0x11d2u, 0x9a3600c04fa36145uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x33a57d5au, 0x3de8u, 0x11d2u, 0x9a3600c04fa36145uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: Int, a5: COpaquePointer?, a6: Int -> implemented(self) { (it as IWiaMiniDrvCallBackImpl).MiniDrvCallback(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIWiaMiniDrvTransferCallback_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIWiaMiniDrvTransferCallback_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IWiaMiniDrvTransferCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNextStream(lFlags: Int, bstrItemName: CPointer<*>?, bstrFullItemName: CPointer<*>?, ppIStream: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrvTransferCallback_3(ptr, lFlags, bstrItemName, bstrFullItemName, ppIStream))
    fun GetNextStream(lFlags: Int, bstrItemName: CValuesRef<*>?, bstrFullItemName: CValuesRef<*>?, ppIStream: CValuesRef<*>?): Int = memScoped { GetNextStream(lFlags, bstrItemName?.getPointer(this), bstrFullItemName?.getPointer(this), ppIStream?.getPointer(this)) }
    fun SendMessage(lFlags: Int, pWiaTransferParams: CPointer<*>?): Int = checkHresult(abiIWiaMiniDrvTransferCallback_4(ptr, lFlags, pWiaTransferParams))
    fun SendMessage(lFlags: Int, pWiaTransferParams: CValuesRef<*>?): Int = memScoped { SendMessage(lFlags, pWiaTransferParams?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9d2ee89u, 0x2ce5u, 0x4ff0u, 0x8adbc961d1d774cauL)
    }
}

interface IWiaMiniDrvTransferCallbackImpl {
    fun GetNextStream(lFlags: Int, bstrItemName: COpaquePointer?, bstrFullItemName: COpaquePointer?, ppIStream: COpaquePointer?): Int
    fun SendMessage(lFlags: Int, pWiaTransferParams: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9d2ee89u, 0x2ce5u, 0x4ff0u, 0x8adbc961d1d774cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9d2ee89u, 0x2ce5u, 0x4ff0u, 0x8adbc961d1d774cauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvTransferCallbackImpl).GetNextStream(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWiaMiniDrvTransferCallbackImpl).SendMessage(a0, a1) } },
            ))
        }
    }
}

private fun abiIWiaNotifyDevMgr_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWiaNotifyDevMgr(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun NewDeviceArrival(): Int = checkHresult(abiIWiaNotifyDevMgr_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70681ea0u, 0xe7bfu, 0x4291u, 0x9fb14e8813a3f78euL)
    }
}

interface IWiaNotifyDevMgrImpl {
    fun NewDeviceArrival(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70681ea0u, 0xe7bfu, 0x4291u, 0x9fb14e8813a3f78euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70681ea0u, 0xe7bfu, 0x4291u, 0x9fb14e8813a3f78euL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWiaNotifyDevMgrImpl).NewDeviceArrival() } },
            ))
        }
    }
}

private fun abiIWiaPreview_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaPreview_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaPreview_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaPreview_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IWiaPreview(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNewPreview(lFlags: Int, pWiaItem2: CPointer<*>?, pWiaTransferCallback: CPointer<*>?): Int = checkHresult(abiIWiaPreview_3(ptr, lFlags, pWiaItem2, pWiaTransferCallback))
    fun GetNewPreview(lFlags: Int, pWiaItem2: CValuesRef<*>?, pWiaTransferCallback: CValuesRef<*>?): Int = memScoped { GetNewPreview(lFlags, pWiaItem2?.getPointer(this), pWiaTransferCallback?.getPointer(this)) }
    fun UpdatePreview(lFlags: Int, pChildWiaItem2: CPointer<*>?, pWiaTransferCallback: CPointer<*>?): Int = checkHresult(abiIWiaPreview_4(ptr, lFlags, pChildWiaItem2, pWiaTransferCallback))
    fun UpdatePreview(lFlags: Int, pChildWiaItem2: CValuesRef<*>?, pWiaTransferCallback: CValuesRef<*>?): Int = memScoped { UpdatePreview(lFlags, pChildWiaItem2?.getPointer(this), pWiaTransferCallback?.getPointer(this)) }
    fun DetectRegions(lFlags: Int): Int = checkHresult(abiIWiaPreview_5(ptr, lFlags))
    fun Clear(): Int = checkHresult(abiIWiaPreview_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95c2b4fdu, 0x33f2u, 0x4d86u, 0xad409431f0df08f7uL)
    }
}

interface IWiaPreviewImpl {
    fun GetNewPreview(lFlags: Int, pWiaItem2: COpaquePointer?, pWiaTransferCallback: COpaquePointer?): Int
    fun UpdatePreview(lFlags: Int, pChildWiaItem2: COpaquePointer?, pWiaTransferCallback: COpaquePointer?): Int
    fun DetectRegions(lFlags: Int): Int
    fun Clear(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95c2b4fdu, 0x33f2u, 0x4d86u, 0xad409431f0df08f7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x95c2b4fdu, 0x33f2u, 0x4d86u, 0xad409431f0df08f7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaPreviewImpl).GetNewPreview(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaPreviewImpl).UpdatePreview(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaPreviewImpl).DetectRegions(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWiaPreviewImpl).Clear() } },
            ))
        }
    }
}

private fun abiIWiaPropertyStorage_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWiaPropertyStorage_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt())

private fun abiIWiaPropertyStorage_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWiaPropertyStorage_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWiaPropertyStorage_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIWiaPropertyStorage_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIWiaPropertyStorage_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIWiaPropertyStorage_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWiaPropertyStorage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaPropertyStorage_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWiaPropertyStorage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaPropertyStorage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaPropertyStorage_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIWiaPropertyStorage_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaPropertyStorage_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWiaPropertyStorage_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IWiaPropertyStorage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReadMultiple(cpspec: UInt, rgpspec: CPointer<*>?, rgpropvar: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_3(ptr, cpspec, rgpspec, rgpropvar))
    fun ReadMultiple(cpspec: UInt, rgpspec: CValuesRef<*>?, rgpropvar: CValuesRef<*>?): Int = memScoped { ReadMultiple(cpspec, rgpspec?.getPointer(this), rgpropvar?.getPointer(this)) }
    fun WriteMultiple(cpspec: UInt, rgpspec: CPointer<*>?, rgpropvar: CPointer<*>?, propidNameFirst: UInt): Int = checkHresult(abiIWiaPropertyStorage_4(ptr, cpspec, rgpspec, rgpropvar, propidNameFirst))
    fun WriteMultiple(cpspec: UInt, rgpspec: CValuesRef<*>?, rgpropvar: CValuesRef<*>?, propidNameFirst: UInt): Int = memScoped { WriteMultiple(cpspec, rgpspec?.getPointer(this), rgpropvar?.getPointer(this), propidNameFirst) }
    fun DeleteMultiple(cpspec: UInt, rgpspec: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_5(ptr, cpspec, rgpspec))
    fun DeleteMultiple(cpspec: UInt, rgpspec: CValuesRef<*>?): Int = memScoped { DeleteMultiple(cpspec, rgpspec?.getPointer(this)) }
    fun ReadPropertyNames(cpropid: UInt, rgpropid: CPointer<*>?, rglpwstrName: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_6(ptr, cpropid, rgpropid, rglpwstrName))
    fun ReadPropertyNames(cpropid: UInt, rgpropid: CValuesRef<*>?, rglpwstrName: CValuesRef<*>?): Int = memScoped { ReadPropertyNames(cpropid, rgpropid?.getPointer(this), rglpwstrName?.getPointer(this)) }
    fun WritePropertyNames(cpropid: UInt, rgpropid: CPointer<*>?, rglpwstrName: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_7(ptr, cpropid, rgpropid, rglpwstrName))
    fun WritePropertyNames(cpropid: UInt, rgpropid: CValuesRef<*>?, rglpwstrName: CValuesRef<*>?): Int = memScoped { WritePropertyNames(cpropid, rgpropid?.getPointer(this), rglpwstrName?.getPointer(this)) }
    fun DeletePropertyNames(cpropid: UInt, rgpropid: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_8(ptr, cpropid, rgpropid))
    fun DeletePropertyNames(cpropid: UInt, rgpropid: CValuesRef<*>?): Int = memScoped { DeletePropertyNames(cpropid, rgpropid?.getPointer(this)) }
    fun Commit(grfCommitFlags: UInt): Int = checkHresult(abiIWiaPropertyStorage_9(ptr, grfCommitFlags))
    fun Revert(): Int = checkHresult(abiIWiaPropertyStorage_10(ptr))
    fun Enum(ppenum: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_11(ptr, ppenum))
    fun Enum(ppenum: CValuesRef<*>?): Int = memScoped { Enum(ppenum?.getPointer(this)) }
    fun SetTimes(pctime: CPointer<*>?, patime: CPointer<*>?, pmtime: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_12(ptr, pctime, patime, pmtime))
    fun SetTimes(pctime: CValuesRef<*>?, patime: CValuesRef<*>?, pmtime: CValuesRef<*>?): Int = memScoped { SetTimes(pctime?.getPointer(this), patime?.getPointer(this), pmtime?.getPointer(this)) }
    fun SetClass(clsid: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_13(ptr, clsid))
    fun SetClass(clsid: CValuesRef<*>?): Int = memScoped { SetClass(clsid?.getPointer(this)) }
    fun Stat(pstatpsstg: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_14(ptr, pstatpsstg))
    fun Stat(pstatpsstg: CValuesRef<*>?): Int = memScoped { Stat(pstatpsstg?.getPointer(this)) }
    fun GetPropertyAttributes(cpspec: UInt, rgpspec: CPointer<*>?, rgflags: CPointer<*>?, rgpropvar: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_15(ptr, cpspec, rgpspec, rgflags, rgpropvar))
    fun GetPropertyAttributes(cpspec: UInt, rgpspec: CValuesRef<*>?, rgflags: CValuesRef<*>?, rgpropvar: CValuesRef<*>?): Int = memScoped { GetPropertyAttributes(cpspec, rgpspec?.getPointer(this), rgflags?.getPointer(this), rgpropvar?.getPointer(this)) }
    fun GetCount(pulNumProps: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_16(ptr, pulNumProps))
    fun GetCount(pulNumProps: CValuesRef<*>?): Int = memScoped { GetCount(pulNumProps?.getPointer(this)) }
    fun GetPropertyStream(pCompatibilityId: CPointer<*>?, ppIStream: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_17(ptr, pCompatibilityId, ppIStream))
    fun GetPropertyStream(pCompatibilityId: CValuesRef<*>?, ppIStream: CValuesRef<*>?): Int = memScoped { GetPropertyStream(pCompatibilityId?.getPointer(this), ppIStream?.getPointer(this)) }
    fun SetPropertyStream(pCompatibilityId: CPointer<*>?, pIStream: CPointer<*>?): Int = checkHresult(abiIWiaPropertyStorage_18(ptr, pCompatibilityId, pIStream))
    fun SetPropertyStream(pCompatibilityId: CValuesRef<*>?, pIStream: CValuesRef<*>?): Int = memScoped { SetPropertyStream(pCompatibilityId?.getPointer(this), pIStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b5e8a0u, 0x29ccu, 0x491au, 0xaac0e6db4fdcceb6uL)
    }
}

interface IWiaPropertyStorageImpl {
    fun ReadMultiple(cpspec: UInt, rgpspec: COpaquePointer?, rgpropvar: COpaquePointer?): Int
    fun WriteMultiple(cpspec: UInt, rgpspec: COpaquePointer?, rgpropvar: COpaquePointer?, propidNameFirst: UInt): Int
    fun DeleteMultiple(cpspec: UInt, rgpspec: COpaquePointer?): Int
    fun ReadPropertyNames(cpropid: UInt, rgpropid: COpaquePointer?, rglpwstrName: COpaquePointer?): Int
    fun WritePropertyNames(cpropid: UInt, rgpropid: COpaquePointer?, rglpwstrName: COpaquePointer?): Int
    fun DeletePropertyNames(cpropid: UInt, rgpropid: COpaquePointer?): Int
    fun Commit(grfCommitFlags: UInt): Int
    fun Revert(): Int
    fun Enum(ppenum: COpaquePointer?): Int
    fun SetTimes(pctime: COpaquePointer?, patime: COpaquePointer?, pmtime: COpaquePointer?): Int
    fun SetClass(clsid: COpaquePointer?): Int
    fun Stat(pstatpsstg: COpaquePointer?): Int
    fun GetPropertyAttributes(cpspec: UInt, rgpspec: COpaquePointer?, rgflags: COpaquePointer?, rgpropvar: COpaquePointer?): Int
    fun GetCount(pulNumProps: COpaquePointer?): Int
    fun GetPropertyStream(pCompatibilityId: COpaquePointer?, ppIStream: COpaquePointer?): Int
    fun SetPropertyStream(pCompatibilityId: COpaquePointer?, pIStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b5e8a0u, 0x29ccu, 0x491au, 0xaac0e6db4fdcceb6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98b5e8a0u, 0x29ccu, 0x491au, 0xaac0e6db4fdcceb6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).ReadMultiple(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IWiaPropertyStorageImpl).WriteMultiple(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).DeleteMultiple(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).ReadPropertyNames(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).WritePropertyNames(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).DeletePropertyNames(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IWiaPropertyStorageImpl).Commit(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).Revert() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).Enum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).SetTimes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).SetClass(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).Stat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).GetPropertyAttributes(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).GetPropertyStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IWiaPropertyStorageImpl).SetPropertyStream(a0, a1) } },
            ))
        }
    }
}

private fun abiIWiaSegmentationFilter_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

open class IWiaSegmentationFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DetectRegions(lFlags: Int, pInputStream: CPointer<*>?, pWiaItem2: CPointer<*>?): Int = checkHresult(abiIWiaSegmentationFilter_3(ptr, lFlags, pInputStream, pWiaItem2))
    fun DetectRegions(lFlags: Int, pInputStream: CValuesRef<*>?, pWiaItem2: CValuesRef<*>?): Int = memScoped { DetectRegions(lFlags, pInputStream?.getPointer(this), pWiaItem2?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec46a697u, 0xac04u, 0x4447u, 0x8f65ff63d5154b21uL)
    }
}

interface IWiaSegmentationFilterImpl {
    fun DetectRegions(lFlags: Int, pInputStream: COpaquePointer?, pWiaItem2: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec46a697u, 0xac04u, 0x4447u, 0x8f65ff63d5154b21uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec46a697u, 0xac04u, 0x4447u, 0x8f65ff63d5154b21uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaSegmentationFilterImpl).DetectRegions(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWiaTransfer_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWiaTransfer_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIWiaTransfer_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWiaTransfer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWiaTransfer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Download(lFlags: Int, pIWiaTransferCallback: CPointer<*>?): Int = checkHresult(abiIWiaTransfer_3(ptr, lFlags, pIWiaTransferCallback))
    fun Download(lFlags: Int, pIWiaTransferCallback: CValuesRef<*>?): Int = memScoped { Download(lFlags, pIWiaTransferCallback?.getPointer(this)) }
    fun Upload(lFlags: Int, pSource: CPointer<*>?, pIWiaTransferCallback: CPointer<*>?): Int = checkHresult(abiIWiaTransfer_4(ptr, lFlags, pSource, pIWiaTransferCallback))
    fun Upload(lFlags: Int, pSource: CValuesRef<*>?, pIWiaTransferCallback: CValuesRef<*>?): Int = memScoped { Upload(lFlags, pSource?.getPointer(this), pIWiaTransferCallback?.getPointer(this)) }
    fun Cancel(): Int = checkHresult(abiIWiaTransfer_5(ptr))
    fun EnumWIA_FORMAT_INFO(ppEnum: CPointer<*>?): Int = checkHresult(abiIWiaTransfer_6(ptr, ppEnum))
    fun EnumWIA_FORMAT_INFO(ppEnum: CValuesRef<*>?): Int = memScoped { EnumWIA_FORMAT_INFO(ppEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc39d6942u, 0x2f4eu, 0x4d04u, 0x92fe4ef4d3a1de5auL)
    }
}

interface IWiaTransferImpl {
    fun Download(lFlags: Int, pIWiaTransferCallback: COpaquePointer?): Int
    fun Upload(lFlags: Int, pSource: COpaquePointer?, pIWiaTransferCallback: COpaquePointer?): Int
    fun Cancel(): Int
    fun EnumWIA_FORMAT_INFO(ppEnum: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc39d6942u, 0x2f4eu, 0x4d04u, 0x92fe4ef4d3a1de5auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc39d6942u, 0x2f4eu, 0x4d04u, 0x92fe4ef4d3a1de5auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWiaTransferImpl).Download(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IWiaTransferImpl).Upload(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWiaTransferImpl).Cancel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaTransferImpl).EnumWIA_FORMAT_INFO(a0) } },
            ))
        }
    }
}

private fun abiIWiaTransferCallback_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWiaTransferCallback_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

open class IWiaTransferCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun TransferCallback(lFlags: Int, pWiaTransferParams: CPointer<*>?): Int = checkHresult(abiIWiaTransferCallback_3(ptr, lFlags, pWiaTransferParams))
    fun TransferCallback(lFlags: Int, pWiaTransferParams: CValuesRef<*>?): Int = memScoped { TransferCallback(lFlags, pWiaTransferParams?.getPointer(this)) }
    fun GetNextStream(lFlags: Int, bstrItemName: CPointer<*>?, bstrFullItemName: CPointer<*>?, ppDestination: CPointer<*>?): Int = checkHresult(abiIWiaTransferCallback_4(ptr, lFlags, bstrItemName, bstrFullItemName, ppDestination))
    fun GetNextStream(lFlags: Int, bstrItemName: CValuesRef<*>?, bstrFullItemName: CValuesRef<*>?, ppDestination: CValuesRef<*>?): Int = memScoped { GetNextStream(lFlags, bstrItemName?.getPointer(this), bstrFullItemName?.getPointer(this), ppDestination?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27d4eaafu, 0x28a6u, 0x4ca5u, 0x9aabe678168b9527uL)
    }
}

interface IWiaTransferCallbackImpl {
    fun TransferCallback(lFlags: Int, pWiaTransferParams: COpaquePointer?): Int
    fun GetNextStream(lFlags: Int, bstrItemName: COpaquePointer?, bstrFullItemName: COpaquePointer?, ppDestination: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27d4eaafu, 0x28a6u, 0x4ca5u, 0x9aabe678168b9527uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27d4eaafu, 0x28a6u, 0x4ca5u, 0x9aabe678168b9527uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWiaTransferCallbackImpl).TransferCallback(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IWiaTransferCallbackImpl).GetNextStream(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWiaUIExtension_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaUIExtension_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIWiaUIExtension_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt())

open class IWiaUIExtension(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DeviceDialog(pDeviceDialogData: CPointer<*>?): Int = checkHresult(abiIWiaUIExtension_3(ptr, pDeviceDialogData))
    fun DeviceDialog(pDeviceDialogData: CValuesRef<*>?): Int = memScoped { DeviceDialog(pDeviceDialogData?.getPointer(this)) }
    fun GetDeviceIcon(bstrDeviceId: CPointer<*>?, phIcon: CPointer<*>?, nSize: UInt): Int = checkHresult(abiIWiaUIExtension_4(ptr, bstrDeviceId, phIcon, nSize))
    fun GetDeviceIcon(bstrDeviceId: CValuesRef<*>?, phIcon: CValuesRef<*>?, nSize: UInt): Int = memScoped { GetDeviceIcon(bstrDeviceId?.getPointer(this), phIcon?.getPointer(this), nSize) }
    fun GetDeviceBitmapLogo(bstrDeviceId: CPointer<*>?, phBitmap: CPointer<*>?, nMaxWidth: UInt, nMaxHeight: UInt): Int = checkHresult(abiIWiaUIExtension_5(ptr, bstrDeviceId, phBitmap, nMaxWidth, nMaxHeight))
    fun GetDeviceBitmapLogo(bstrDeviceId: CValuesRef<*>?, phBitmap: CValuesRef<*>?, nMaxWidth: UInt, nMaxHeight: UInt): Int = memScoped { GetDeviceBitmapLogo(bstrDeviceId?.getPointer(this), phBitmap?.getPointer(this), nMaxWidth, nMaxHeight) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda319113u, 0x50eeu, 0x4c80u, 0xb46057d005d44a2cuL)
    }
}

interface IWiaUIExtensionImpl {
    fun DeviceDialog(pDeviceDialogData: COpaquePointer?): Int
    fun GetDeviceIcon(bstrDeviceId: COpaquePointer?, phIcon: COpaquePointer?, nSize: UInt): Int
    fun GetDeviceBitmapLogo(bstrDeviceId: COpaquePointer?, phBitmap: COpaquePointer?, nMaxWidth: UInt, nMaxHeight: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda319113u, 0x50eeu, 0x4c80u, 0xb46057d005d44a2cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xda319113u, 0x50eeu, 0x4c80u, 0xb46057d005d44a2cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaUIExtensionImpl).DeviceDialog(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWiaUIExtensionImpl).GetDeviceIcon(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IWiaUIExtensionImpl).GetDeviceBitmapLogo(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIWiaUIExtension2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaUIExtension2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class IWiaUIExtension2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DeviceDialog(pDeviceDialogData: CPointer<*>?): Int = checkHresult(abiIWiaUIExtension2_3(ptr, pDeviceDialogData))
    fun DeviceDialog(pDeviceDialogData: CValuesRef<*>?): Int = memScoped { DeviceDialog(pDeviceDialogData?.getPointer(this)) }
    fun GetDeviceIcon(bstrDeviceId: CPointer<*>?, phIcon: CPointer<*>?, nSize: UInt): Int = checkHresult(abiIWiaUIExtension2_4(ptr, bstrDeviceId, phIcon, nSize))
    fun GetDeviceIcon(bstrDeviceId: CValuesRef<*>?, phIcon: CValuesRef<*>?, nSize: UInt): Int = memScoped { GetDeviceIcon(bstrDeviceId?.getPointer(this), phIcon?.getPointer(this), nSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x305600d7u, 0x5088u, 0x46d7u, 0x9a15b77b09cdba7auL)
    }
}

interface IWiaUIExtension2Impl {
    fun DeviceDialog(pDeviceDialogData: COpaquePointer?): Int
    fun GetDeviceIcon(bstrDeviceId: COpaquePointer?, phIcon: COpaquePointer?, nSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x305600d7u, 0x5088u, 0x46d7u, 0x9a15b77b09cdba7auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x305600d7u, 0x5088u, 0x46d7u, 0x9a15b77b09cdba7auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaUIExtension2Impl).DeviceDialog(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IWiaUIExtension2Impl).GetDeviceIcon(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIWiaVideo_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaVideo_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaVideo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaVideo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaVideo_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

private fun abiIWiaVideo_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, a3)

private fun abiIWiaVideo_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3)

private fun abiIWiaVideo_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWiaVideo_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWiaVideo_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIWiaVideo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWiaVideo_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIWiaVideo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWiaVideo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_PreviewVisible(pbPreviewVisible: CPointer<*>?): Int = checkHresult(abiIWiaVideo_3(ptr, pbPreviewVisible))
    fun get_PreviewVisible(pbPreviewVisible: CValuesRef<*>?): Int = memScoped { get_PreviewVisible(pbPreviewVisible?.getPointer(this)) }
    fun put_PreviewVisible(bPreviewVisible: Int): Int = checkHresult(abiIWiaVideo_4(ptr, bPreviewVisible))
    fun get_ImagesDirectory(pbstrImageDirectory: CPointer<*>?): Int = checkHresult(abiIWiaVideo_5(ptr, pbstrImageDirectory))
    fun get_ImagesDirectory(pbstrImageDirectory: CValuesRef<*>?): Int = memScoped { get_ImagesDirectory(pbstrImageDirectory?.getPointer(this)) }
    fun put_ImagesDirectory(bstrImageDirectory: CPointer<*>?): Int = checkHresult(abiIWiaVideo_6(ptr, bstrImageDirectory))
    fun put_ImagesDirectory(bstrImageDirectory: CValuesRef<*>?): Int = memScoped { put_ImagesDirectory(bstrImageDirectory?.getPointer(this)) }
    fun CreateVideoByWiaDevID(bstrWiaDeviceID: CPointer<*>?, hwndParent: CPointer<*>?, bStretchToFitParent: Int, bAutoBeginPlayback: Int): Int = checkHresult(abiIWiaVideo_7(ptr, bstrWiaDeviceID, hwndParent, bStretchToFitParent, bAutoBeginPlayback))
    fun CreateVideoByWiaDevID(bstrWiaDeviceID: CValuesRef<*>?, hwndParent: CValuesRef<*>?, bStretchToFitParent: Int, bAutoBeginPlayback: Int): Int = memScoped { CreateVideoByWiaDevID(bstrWiaDeviceID?.getPointer(this), hwndParent?.getPointer(this), bStretchToFitParent, bAutoBeginPlayback) }
    fun CreateVideoByDevNum(uiDeviceNumber: UInt, hwndParent: CPointer<*>?, bStretchToFitParent: Int, bAutoBeginPlayback: Int): Int = checkHresult(abiIWiaVideo_8(ptr, uiDeviceNumber, hwndParent, bStretchToFitParent, bAutoBeginPlayback))
    fun CreateVideoByDevNum(uiDeviceNumber: UInt, hwndParent: CValuesRef<*>?, bStretchToFitParent: Int, bAutoBeginPlayback: Int): Int = memScoped { CreateVideoByDevNum(uiDeviceNumber, hwndParent?.getPointer(this), bStretchToFitParent, bAutoBeginPlayback) }
    fun CreateVideoByName(bstrFriendlyName: CPointer<*>?, hwndParent: CPointer<*>?, bStretchToFitParent: Int, bAutoBeginPlayback: Int): Int = checkHresult(abiIWiaVideo_9(ptr, bstrFriendlyName, hwndParent, bStretchToFitParent, bAutoBeginPlayback))
    fun CreateVideoByName(bstrFriendlyName: CValuesRef<*>?, hwndParent: CValuesRef<*>?, bStretchToFitParent: Int, bAutoBeginPlayback: Int): Int = memScoped { CreateVideoByName(bstrFriendlyName?.getPointer(this), hwndParent?.getPointer(this), bStretchToFitParent, bAutoBeginPlayback) }
    fun DestroyVideo(): Int = checkHresult(abiIWiaVideo_10(ptr))
    fun Play(): Int = checkHresult(abiIWiaVideo_11(ptr))
    fun Pause(): Int = checkHresult(abiIWiaVideo_12(ptr))
    fun TakePicture(pbstrNewImageFilename: CPointer<*>?): Int = checkHresult(abiIWiaVideo_13(ptr, pbstrNewImageFilename))
    fun TakePicture(pbstrNewImageFilename: CValuesRef<*>?): Int = memScoped { TakePicture(pbstrNewImageFilename?.getPointer(this)) }
    fun ResizeVideo(bStretchToFitParent: Int): Int = checkHresult(abiIWiaVideo_14(ptr, bStretchToFitParent))
    fun GetCurrentState(pState: CPointer<*>?): Int = checkHresult(abiIWiaVideo_15(ptr, pState))
    fun GetCurrentState(pState: CValuesRef<*>?): Int = memScoped { GetCurrentState(pState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd52920aau, 0xdb88u, 0x41f0u, 0x946ce00dc0a19cfauL)
    }
}

interface IWiaVideoImpl {
    fun get_PreviewVisible(pbPreviewVisible: COpaquePointer?): Int
    fun put_PreviewVisible(bPreviewVisible: Int): Int
    fun get_ImagesDirectory(pbstrImageDirectory: COpaquePointer?): Int
    fun put_ImagesDirectory(bstrImageDirectory: COpaquePointer?): Int
    fun CreateVideoByWiaDevID(bstrWiaDeviceID: COpaquePointer?, hwndParent: COpaquePointer?, bStretchToFitParent: Int, bAutoBeginPlayback: Int): Int
    fun CreateVideoByDevNum(uiDeviceNumber: UInt, hwndParent: COpaquePointer?, bStretchToFitParent: Int, bAutoBeginPlayback: Int): Int
    fun CreateVideoByName(bstrFriendlyName: COpaquePointer?, hwndParent: COpaquePointer?, bStretchToFitParent: Int, bAutoBeginPlayback: Int): Int
    fun DestroyVideo(): Int
    fun Play(): Int
    fun Pause(): Int
    fun TakePicture(pbstrNewImageFilename: COpaquePointer?): Int
    fun ResizeVideo(bStretchToFitParent: Int): Int
    fun GetCurrentState(pState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd52920aau, 0xdb88u, 0x41f0u, 0x946ce00dc0a19cfauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd52920aau, 0xdb88u, 0x41f0u, 0x946ce00dc0a19cfauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaVideoImpl).get_PreviewVisible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaVideoImpl).put_PreviewVisible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaVideoImpl).get_ImagesDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaVideoImpl).put_ImagesDirectory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as IWiaVideoImpl).CreateVideoByWiaDevID(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as IWiaVideoImpl).CreateVideoByDevNum(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: Int -> implemented(self) { (it as IWiaVideoImpl).CreateVideoByName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWiaVideoImpl).DestroyVideo() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWiaVideoImpl).Play() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IWiaVideoImpl).Pause() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaVideoImpl).TakePicture(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IWiaVideoImpl).ResizeVideo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWiaVideoImpl).GetCurrentState(a0) } },
            ))
        }
    }
}

class MINIDRV_TRANSFER_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var lSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lWidthInPixels: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lLines: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lDepth: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var lXRes: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var lYRes: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var lCompression: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val guidFormatID: GUID get() = memberAt(28L)
    var tymed: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var hFile: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var cbOffset: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var lBufferSize: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var lActiveBuffer: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var lNumBuffers: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var pBaseBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pTransferBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var bTransferDataCB: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var bClassDrvAllocBuf: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var lClientAddress: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var pIWiaMiniDrvCallBack: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lImageSize: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var lHeaderSize: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var lItemSize: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var cbWidthInBytes: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
    var lPage: Int
        get() = memberAt<IntVar>(128L).value
        set(value) {
            memberAt<IntVar>(128L).value = value
        }
    var lCurIfdOffset: Int
        get() = memberAt<IntVar>(132L).value
        set(value) {
            memberAt<IntVar>(132L).value = value
        }
    var lPrevIfdOffset: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
}

class RANGEVALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var lMin: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lMax: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lStep: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class SCANINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(312, 8)

    var ADF: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var TPA: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Endorser: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var OpticalXResolution: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var OpticalYResolution: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var BedWidth: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var BedHeight: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val IntensityRange: RANGEVALUE get() = memberAt(28L)
    val ContrastRange: RANGEVALUE get() = memberAt(40L)
    var SupportedCompressionType: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var SupportedDataTypes: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var WidthPixels: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var WidthBytes: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var Lines: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var DataType: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var PixelBits: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var Intensity: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var Contrast: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var Xresolution: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var Yresolution: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    val Window: SCANWINDOW get() = memberAt(96L)
    var DitherPattern: Int
        get() = memberAt<IntVar>(112L).value
        set(value) {
            memberAt<IntVar>(112L).value = value
        }
    var Negative: Int
        get() = memberAt<IntVar>(116L).value
        set(value) {
            memberAt<IntVar>(116L).value = value
        }
    var Mirror: Int
        get() = memberAt<IntVar>(120L).value
        set(value) {
            memberAt<IntVar>(120L).value = value
        }
    var AutoBack: Int
        get() = memberAt<IntVar>(124L).value
        set(value) {
            memberAt<IntVar>(124L).value = value
        }
    var ColorDitherPattern: Int
        get() = memberAt<IntVar>(128L).value
        set(value) {
            memberAt<IntVar>(128L).value = value
        }
    var ToneMap: Int
        get() = memberAt<IntVar>(132L).value
        set(value) {
            memberAt<IntVar>(132L).value = value
        }
    var Compression: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var RawDataFormat: Int
        get() = memberAt<IntVar>(140L).value
        set(value) {
            memberAt<IntVar>(140L).value = value
        }
    var RawPixelOrder: Int
        get() = memberAt<IntVar>(144L).value
        set(value) {
            memberAt<IntVar>(144L).value = value
        }
    var bNeedDataAlignment: Int
        get() = memberAt<IntVar>(148L).value
        set(value) {
            memberAt<IntVar>(148L).value = value
        }
    var DelayBetweenRead: Int
        get() = memberAt<IntVar>(152L).value
        set(value) {
            memberAt<IntVar>(152L).value = value
        }
    var MaxBufferSize: Int
        get() = memberAt<IntVar>(156L).value
        set(value) {
            memberAt<IntVar>(156L).value = value
        }
    val DeviceIOHandles: CPointer<COpaquePointerVar> get() = arrayMemberAt(160L)
    val lReserved: CPointer<IntVar> get() = arrayMemberAt(288L)
    var pMicroDriverContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(304L).value
        set(value) {
            memberAt<COpaquePointerVar>(304L).value = value
        }
}

class SCANWINDOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var xPos: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var yPos: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var xExtent: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var yExtent: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

class TWAIN_CAPABILITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var lSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lMSG: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lCapID: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lConType: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var lRC: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var lCC: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var lDataSize: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    val Data: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class VAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(320, 8)

    var lVal: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var dblVal: Double
        get() = memberAt<DoubleVar>(8L).value
        set(value) {
            memberAt<DoubleVar>(8L).value = value
        }
    var pGuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pScanInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var handle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ppButtonNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lReserved: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    val szVal: CPointer<ByteVar> get() = arrayMemberAt(60L)
}

class WIAS_CHANGED_VALUE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Old_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var lVal: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var fltVal: Float
            get() = memberAt<FloatVar>(0L).value
            set(value) {
                memberAt<FloatVar>(0L).value = value
            }
        var bstrVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val guidVal: GUID get() = memberAt(0L)
    }

    class _Current_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var lVal: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var fltVal: Float
            get() = memberAt<FloatVar>(0L).value
            set(value) {
                memberAt<FloatVar>(0L).value = value
            }
        var bstrVal: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        val guidVal: GUID get() = memberAt(0L)
    }

    var bChanged: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var vt: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Old: _Old_e__Union get() = memberAt(8L)
    val Current: _Current_e__Union get() = memberAt(24L)
}

class WIAS_DOWN_SAMPLE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var ulOriginalWidth: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulOriginalHeight: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulBitsPerPixel: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulXRes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulYRes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulDownSampledWidth: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ulDownSampledHeight: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var ulActualSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var ulDestBufSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ulSrcBufSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var pSrcBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pDestBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WIAS_ENDORSER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ulPageCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulNumEndorserValues: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pEndorserValues: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WIAS_ENDORSER_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var wszTokenName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var wszValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WIAVIDEO_STATE = Int

const val WIAVIDEO_NO_VIDEO: Int = 1

const val WIAVIDEO_CREATING_VIDEO: Int = 2

const val WIAVIDEO_VIDEO_CREATED: Int = 3

const val WIAVIDEO_VIDEO_PLAYING: Int = 4

const val WIAVIDEO_VIDEO_PAUSED: Int = 5

const val WIAVIDEO_DESTROYING_VIDEO: Int = 6

class WIA_BARCODES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 4)

    var Tag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val Barcodes: CPointer<WIA_BARCODE_INFO> get() = arrayMemberAt(16L)
}

class WIA_BARCODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Type: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Page: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Confidence: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var XOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var YOffset: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Rotation: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val Text: CPointer<UShortVar> get() = arrayMemberAt(32L)
}

class WIA_DATA_CALLBACK_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var lSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val guidFormatID: GUID get() = memberAt(4L)
    var lBufferSize: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var lPageCount: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class WIA_DATA_TRANSFER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var ulSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulSection: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulBufferSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var bDoubleBuffer: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ulReserved1: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ulReserved2: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var ulReserved3: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class WIA_DEV_CAP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val guid: GUID get() = memberAt(0L)
    var ulFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var bstrName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var bstrDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var bstrIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var bstrCommandline: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class WIA_DEV_CAP_DRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var guid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var ulFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var wszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var wszDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var wszIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WIA_DITHER_PATTERN_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var lSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bstrPatternName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lPatternWidth: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var lPatternLength: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var cbPattern: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var pbPattern: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WIA_EXTENDED_TRANSFER_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var ulSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulMinBufferSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulOptimalBufferSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ulMaxBufferSize: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var ulNumBuffers: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class WIA_FORMAT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val guidFormatID: GUID get() = memberAt(0L)
    var lTymed: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class WIA_MICR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var Tag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Placeholder: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Micr: CPointer<WIA_MICR_INFO> get() = arrayMemberAt(20L)
}

class WIA_MICR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Page: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Text: CPointer<UShortVar> get() = arrayMemberAt(12L)
}

class WIA_PATCH_CODES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Tag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val PatchCodes: CPointer<WIA_PATCH_CODE_INFO> get() = arrayMemberAt(16L)
}

class WIA_PATCH_CODE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Type: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class WIA_PROPERTY_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cProps: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pProps: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pChanged: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class WIA_PROPERTY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _ValidVal_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(32, 8)

        class _Range_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            var Min: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Nom: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
            var Max: Int
                get() = memberAt<IntVar>(8L).value
                set(value) {
                    memberAt<IntVar>(8L).value = value
                }
            var Inc: Int
                get() = memberAt<IntVar>(12L).value
                set(value) {
                    memberAt<IntVar>(12L).value = value
                }
        }

        class _RangeFloat_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 8)

            var Min: Double
                get() = memberAt<DoubleVar>(0L).value
                set(value) {
                    memberAt<DoubleVar>(0L).value = value
                }
            var Nom: Double
                get() = memberAt<DoubleVar>(8L).value
                set(value) {
                    memberAt<DoubleVar>(8L).value = value
                }
            var Max: Double
                get() = memberAt<DoubleVar>(16L).value
                set(value) {
                    memberAt<DoubleVar>(16L).value = value
                }
            var Inc: Double
                get() = memberAt<DoubleVar>(24L).value
                set(value) {
                    memberAt<DoubleVar>(24L).value = value
                }
        }

        class _List_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var cNumList: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Nom: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
            var pList: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _ListFloat_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var cNumList: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Nom: Double
                get() = memberAt<DoubleVar>(8L).value
                set(value) {
                    memberAt<DoubleVar>(8L).value = value
                }
            var pList: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        class _ListGuid_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(32, 8)

            var cNumList: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            val Nom: GUID get() = memberAt(4L)
            var pList: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(24L).value
                set(value) {
                    memberAt<COpaquePointerVar>(24L).value = value
                }
        }

        class _ListBStr_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var cNumList: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var Nom: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var pList: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        class _Flag_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var Nom: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var ValidBits: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        class _None_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var Dummy: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
        }

        val Range: _Range_e__Struct get() = memberAt(0L)
        val RangeFloat: _RangeFloat_e__Struct get() = memberAt(0L)
        val List: _List_e__Struct get() = memberAt(0L)
        val ListFloat: _ListFloat_e__Struct get() = memberAt(0L)
        val ListGuid: _ListGuid_e__Struct get() = memberAt(0L)
        val ListBStr: _ListBStr_e__Struct get() = memberAt(0L)
        val Flag: _Flag_e__Struct get() = memberAt(0L)
        val None: _None_e__Struct get() = memberAt(0L)
    }

    var lAccessFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var vt: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val ValidVal: _ValidVal_e__Union get() = memberAt(8L)
}

class WIA_PROPID_TO_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var propid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WIA_RAW_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 4)

    var Tag: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Version: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var HeaderSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var XRes: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var YRes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var XExtent: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var YExtent: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BytesPerLine: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var BitsPerPixel: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ChannelsPerPixel: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var DataType: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val BitsPerChannel: CPointer<UByteVar> get() = arrayMemberAt(44L)
    var Compression: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var PhotometricInterp: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var LineOrder: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var RawDataOffset: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var RawDataSize: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var PaletteOffset: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var PaletteSize: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
}

val WiaDevMgr: CValue<GUID> get() = guidOf(0xa1f4e726u, 0x8cf1u, 0x11d1u, 0xbf920060081ed811uL)

val WiaDevMgr2: CValue<GUID> get() = guidOf(0xb6c292bcu, 0x7c88u, 0x41eeu, 0x8b548ec92617e599uL)

val WiaLog: CValue<GUID> get() = guidOf(0xa1e75357u, 0x881au, 0x419eu, 0x83e2bb16db197c68uL)

class WiaTransferParams(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lMessage: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lPercentComplete: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ulTransferredBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var hrErrorStatus: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

val WiaVideo: CValue<GUID> get() = guidOf(0x3908c3cdu, 0x4478u, 0x4536u, 0xaf2f10c25d4ef89auL)

