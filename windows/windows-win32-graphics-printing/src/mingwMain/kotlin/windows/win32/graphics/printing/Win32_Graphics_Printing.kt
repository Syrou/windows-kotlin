@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.printing

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(214)

class ADDJOB_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ADDJOB_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ATTRIBUTE_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwJobNumberOfPagesPerSide: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDrvNumberOfPagesPerSide: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNupBorderFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwJobPageOrderFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwDrvPageOrderFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwJobNumberOfCopies: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwDrvNumberOfCopies: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class ATTRIBUTE_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var dwJobNumberOfPagesPerSide: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDrvNumberOfPagesPerSide: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNupBorderFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwJobPageOrderFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwDrvPageOrderFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwJobNumberOfCopies: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwDrvNumberOfCopies: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwColorOptimization: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class ATTRIBUTE_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwJobNumberOfPagesPerSide: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDrvNumberOfPagesPerSide: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNupBorderFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwJobPageOrderFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwDrvPageOrderFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwJobNumberOfCopies: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwDrvNumberOfCopies: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwColorOptimization: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dmPrintQuality: Short
        get() = memberAt<ShortVar>(32L).value
        set(value) {
            memberAt<ShortVar>(32L).value = value
        }
    var dmYResolution: Short
        get() = memberAt<ShortVar>(34L).value
        set(value) {
            memberAt<ShortVar>(34L).value = value
        }
}

class ATTRIBUTE_INFO_4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 4)

    var dwJobNumberOfPagesPerSide: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwDrvNumberOfPagesPerSide: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNupBorderFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwJobPageOrderFlags: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwDrvPageOrderFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwJobNumberOfCopies: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwDrvNumberOfCopies: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwColorOptimization: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dmPrintQuality: Short
        get() = memberAt<ShortVar>(32L).value
        set(value) {
            memberAt<ShortVar>(32L).value = value
        }
    var dmYResolution: Short
        get() = memberAt<ShortVar>(34L).value
        set(value) {
            memberAt<ShortVar>(34L).value = value
        }
    var dwDuplexFlags: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwNupDirection: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwBookletFlags: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwScalingPercentX: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwScalingPercentY: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
}

const val USB_PRINTER_INTERFACE_CLASSIC: UInt = 0x1u

const val USB_PRINTER_INTERFACE_IPP: UInt = 0x2u

const val USB_PRINTER_INTERFACE_DUAL: UInt = 0x3u

const val USB_PRINT_IPP_COMPAT_ID: UInt = 0x1u

const val USB_PRINT_IPP_FAXOUT: UInt = 0x2u

const val USBPRINT_IOCTL_INDEX: UInt = 0x0u

const val IOCTL_USBPRINT_GET_LPT_STATUS: UInt = 0x220030u

const val IOCTL_USBPRINT_GET_1284_ID: UInt = 0x220034u

const val IOCTL_USBPRINT_VENDOR_SET_COMMAND: UInt = 0x220038u

const val IOCTL_USBPRINT_VENDOR_GET_COMMAND: UInt = 0x22003cu

const val IOCTL_USBPRINT_SOFT_RESET: UInt = 0x220040u

const val IOCTL_USBPRINT_GET_PROTOCOL: UInt = 0x220044u

const val IOCTL_USBPRINT_SET_PROTOCOL: UInt = 0x220048u

const val IOCTL_USBPRINT_GET_INTERFACE_TYPE: UInt = 0x22004cu

const val IOCTL_USBPRINT_SET_PORT_NUMBER: UInt = 0x220050u

const val IOCTL_USBPRINT_ADD_MSIPP_COMPAT_ID: UInt = 0x220054u

const val IOCTL_USBPRINT_SET_DEVICE_ID: UInt = 0x220058u

const val IOCTL_USBPRINT_ADD_CHILD_DEVICE: UInt = 0x22005cu

const val IOCTL_USBPRINT_CYCLE_PORT: UInt = 0x220060u

const val IOCTL_USBPRINT_GET_MFG_MDL_ID: UInt = 0x220064u

const val TVOT_2STATES: UInt = 0x0u

const val TVOT_3STATES: UInt = 0x1u

const val TVOT_UDARROW: UInt = 0x2u

const val TVOT_TRACKBAR: UInt = 0x3u

const val TVOT_SCROLLBAR: UInt = 0x4u

const val TVOT_LISTBOX: UInt = 0x5u

const val TVOT_COMBOBOX: UInt = 0x6u

const val TVOT_EDITBOX: UInt = 0x7u

const val TVOT_PUSHBUTTON: UInt = 0x8u

const val TVOT_CHKBOX: UInt = 0x9u

const val TVOT_NSTATES_EX: UInt = 0xau

const val CHKBOXS_FALSE_TRUE: UInt = 0x0u

const val CHKBOXS_NO_YES: UInt = 0x1u

const val CHKBOXS_OFF_ON: UInt = 0x2u

const val CHKBOXS_FALSE_PDATA: UInt = 0x3u

const val CHKBOXS_NO_PDATA: UInt = 0x4u

const val CHKBOXS_OFF_PDATA: UInt = 0x5u

const val CHKBOXS_NONE_PDATA: UInt = 0x6u

const val PUSHBUTTON_TYPE_DLGPROC: UInt = 0x0u

const val PUSHBUTTON_TYPE_CALLBACK: UInt = 0x1u

const val PUSHBUTTON_TYPE_HTCLRADJ: UInt = 0x2u

const val PUSHBUTTON_TYPE_HTSETUP: UInt = 0x3u

const val MAX_RES_STR_CHARS: UInt = 0xa0u

const val OPTPF_HIDE: UInt = 0x1u

const val OPTPF_DISABLED: UInt = 0x2u

const val OPTPF_ICONID_AS_HICON: UInt = 0x4u

const val OPTPF_OVERLAY_WARNING_ICON: UInt = 0x8u

const val OPTPF_OVERLAY_STOP_ICON: UInt = 0x10u

const val OPTPF_OVERLAY_NO_ICON: UInt = 0x20u

const val OPTPF_USE_HDLGTEMPLATE: UInt = 0x40u

const val OPTPF_MASK: UInt = 0x7fu

const val OPTCF_HIDE: UInt = 0x1u

const val OPTCF_MASK: UInt = 0x1u

const val OPTTF_TYPE_DISABLED: UInt = 0x1u

const val OPTTF_NOSPACE_BEFORE_POSTFIX: UInt = 0x2u

const val OPTTF_MASK: UInt = 0x3u

const val OTS_LBCB_SORT: UInt = 0x1u

const val OTS_LBCB_PROPPAGE_LBUSECB: UInt = 0x2u

const val OTS_LBCB_PROPPAGE_CBUSELB: UInt = 0x4u

const val OTS_LBCB_INCL_ITEM_NONE: UInt = 0x8u

const val OTS_LBCB_NO_ICON16_IN_ITEM: UInt = 0x10u

const val OTS_PUSH_INCL_SETUP_TITLE: UInt = 0x20u

const val OTS_PUSH_NO_DOT_DOT_DOT: UInt = 0x40u

const val OTS_PUSH_ENABLE_ALWAYS: UInt = 0x80u

const val OTS_MASK: UInt = 0xffu

const val EPF_PUSH_TYPE_DLGPROC: UInt = 0x1u

const val EPF_INCL_SETUP_TITLE: UInt = 0x2u

const val EPF_NO_DOT_DOT_DOT: UInt = 0x4u

const val EPF_ICONID_AS_HICON: UInt = 0x8u

const val EPF_OVERLAY_WARNING_ICON: UInt = 0x10u

const val EPF_OVERLAY_STOP_ICON: UInt = 0x20u

const val EPF_OVERLAY_NO_ICON: UInt = 0x40u

const val EPF_USE_HDLGTEMPLATE: UInt = 0x80u

const val EPF_MASK: UInt = 0xffu

const val ECBF_CHECKNAME_AT_FRONT: UInt = 0x1u

const val ECBF_CHECKNAME_ONLY_ENABLED: UInt = 0x2u

const val ECBF_ICONID_AS_HICON: UInt = 0x4u

const val ECBF_OVERLAY_WARNING_ICON: UInt = 0x8u

const val ECBF_OVERLAY_ECBICON_IF_CHECKED: UInt = 0x10u

const val ECBF_OVERLAY_STOP_ICON: UInt = 0x20u

const val ECBF_OVERLAY_NO_ICON: UInt = 0x40u

const val ECBF_CHECKNAME_ONLY: UInt = 0x80u

const val ECBF_MASK: UInt = 0xffu

const val OPTIF_COLLAPSE: Int = 1

const val OPTIF_HIDE: Int = 2

const val OPTIF_CALLBACK: Int = 4

const val OPTIF_CHANGED: Int = 8

const val OPTIF_CHANGEONCE: Int = 16

const val OPTIF_DISABLED: Int = 32

const val OPTIF_ECB_CHECKED: Int = 64

const val OPTIF_EXT_HIDE: Int = 128

const val OPTIF_EXT_DISABLED: Int = 256

const val OPTIF_SEL_AS_HICON: Int = 512

const val OPTIF_EXT_IS_EXTPUSH: Int = 1024

const val OPTIF_NO_GROUPBOX_NAME: Int = 2048

const val OPTIF_OVERLAY_WARNING_ICON: Int = 4096

const val OPTIF_OVERLAY_STOP_ICON: Int = 8192

const val OPTIF_OVERLAY_NO_ICON: Int = 16384

const val OPTIF_INITIAL_TVITEM: Int = 32768

const val OPTIF_HAS_POIEXT: Int = 65536

const val OPTIF_MASK: Int = 131071

const val DMPUB_NONE: UInt = 0x0u

const val DMPUB_FIRST: UInt = 0x1u

const val DMPUB_ORIENTATION: UInt = 0x1u

const val DMPUB_SCALE: UInt = 0x2u

const val DMPUB_COPIES_COLLATE: UInt = 0x3u

const val DMPUB_DEFSOURCE: UInt = 0x4u

const val DMPUB_PRINTQUALITY: UInt = 0x5u

const val DMPUB_COLOR: UInt = 0x6u

const val DMPUB_DUPLEX: UInt = 0x7u

const val DMPUB_TTOPTION: UInt = 0x8u

const val DMPUB_FORMNAME: UInt = 0x9u

const val DMPUB_ICMMETHOD: UInt = 0xau

const val DMPUB_ICMINTENT: UInt = 0xbu

const val DMPUB_MEDIATYPE: UInt = 0xcu

const val DMPUB_DITHERTYPE: UInt = 0xdu

const val DMPUB_OUTPUTBIN: UInt = 0xeu

const val DMPUB_QUALITY: UInt = 0xfu

const val DMPUB_NUP: UInt = 0x10u

const val DMPUB_PAGEORDER: UInt = 0x11u

const val DMPUB_NUP_DIRECTION: UInt = 0x12u

const val DMPUB_MANUAL_DUPLEX: UInt = 0x13u

const val DMPUB_STAPLE: UInt = 0x14u

const val DMPUB_BOOKLET_EDGE: UInt = 0x15u

const val DMPUB_LAST: UInt = 0x15u

const val DMPUB_OEM_PAPER_ITEM: UInt = 0x61u

const val DMPUB_OEM_GRAPHIC_ITEM: UInt = 0x62u

const val DMPUB_OEM_ROOT_ITEM: UInt = 0x63u

const val DMPUB_USER: UInt = 0x64u

const val OIEXTF_ANSI_STRING: UInt = 0x1u

const val CPSUICB_REASON_SEL_CHANGED: UInt = 0x0u

const val CPSUICB_REASON_PUSHBUTTON: UInt = 0x1u

const val CPSUICB_REASON_ECB_CHANGED: UInt = 0x2u

const val CPSUICB_REASON_DLGPROC: UInt = 0x3u

const val CPSUICB_REASON_UNDO_CHANGES: UInt = 0x4u

const val CPSUICB_REASON_EXTPUSH: UInt = 0x5u

const val CPSUICB_REASON_APPLYNOW: UInt = 0x6u

const val CPSUICB_REASON_OPTITEM_SETFOCUS: UInt = 0x7u

const val CPSUICB_REASON_ITEMS_REVERTED: UInt = 0x8u

const val CPSUICB_REASON_ABOUT: UInt = 0x9u

const val CPSUICB_REASON_SETACTIVE: UInt = 0xau

const val CPSUICB_REASON_KILLACTIVE: UInt = 0xbu

const val CPSUICB_ACTION_NONE: UInt = 0x0u

const val CPSUICB_ACTION_OPTIF_CHANGED: UInt = 0x1u

const val CPSUICB_ACTION_REINIT_ITEMS: UInt = 0x2u

const val CPSUICB_ACTION_NO_APPLY_EXIT: UInt = 0x3u

const val CPSUICB_ACTION_ITEMS_APPLIED: UInt = 0x4u

const val DP_STD_TREEVIEWPAGE: UInt = 0xffffu

const val DP_STD_DOCPROPPAGE2: UInt = 0xfffeu

const val DP_STD_DOCPROPPAGE1: UInt = 0xfffdu

const val DP_STD_RESERVED_START: UInt = 0xfff0u

const val MAX_DLGPAGE_COUNT: UInt = 0x40u

const val DPF_ICONID_AS_HICON: UInt = 0x1u

const val DPF_USE_HDLGTEMPLATE: UInt = 0x2u

const val CPSUIF_UPDATE_PERMISSION: UInt = 0x1u

const val CPSUIF_ICONID_AS_HICON: UInt = 0x2u

const val CPSUIF_ABOUT_CALLBACK: UInt = 0x4u

const val CPSFUNC_ADD_HPROPSHEETPAGE: UInt = 0x0u

const val CPSFUNC_ADD_PROPSHEETPAGEW: UInt = 0x1u

const val CPSFUNC_ADD_PCOMPROPSHEETUIA: UInt = 0x2u

const val CPSFUNC_ADD_PCOMPROPSHEETUIW: UInt = 0x3u

const val CPSFUNC_ADD_PFNPROPSHEETUIA: UInt = 0x4u

const val CPSFUNC_ADD_PFNPROPSHEETUIW: UInt = 0x5u

const val CPSFUNC_DELETE_HCOMPROPSHEET: UInt = 0x6u

const val CPSFUNC_SET_HSTARTPAGE: UInt = 0x7u

const val CPSFUNC_GET_PAGECOUNT: UInt = 0x8u

const val CPSFUNC_SET_RESULT: UInt = 0x9u

const val CPSFUNC_GET_HPSUIPAGES: UInt = 0xau

const val CPSFUNC_LOAD_CPSUI_STRINGA: UInt = 0xbu

const val CPSFUNC_LOAD_CPSUI_STRINGW: UInt = 0xcu

const val CPSFUNC_LOAD_CPSUI_ICON: UInt = 0xdu

const val CPSFUNC_GET_PFNPROPSHEETUI_ICON: UInt = 0xeu

const val CPSFUNC_ADD_PROPSHEETPAGEA: UInt = 0xfu

const val CPSFUNC_INSERT_PSUIPAGEA: UInt = 0x10u

const val CPSFUNC_INSERT_PSUIPAGEW: UInt = 0x11u

const val CPSFUNC_SET_PSUIPAGE_TITLEA: UInt = 0x12u

const val CPSFUNC_SET_PSUIPAGE_TITLEW: UInt = 0x13u

const val CPSFUNC_SET_PSUIPAGE_ICON: UInt = 0x14u

const val CPSFUNC_SET_DATABLOCK: UInt = 0x15u

const val CPSFUNC_QUERY_DATABLOCK: UInt = 0x16u

const val CPSFUNC_SET_DMPUB_HIDEBITS: UInt = 0x17u

const val CPSFUNC_IGNORE_CPSUI_PSN_APPLY: UInt = 0x18u

const val CPSFUNC_DO_APPLY_CPSUI: UInt = 0x19u

const val CPSFUNC_SET_FUSION_CONTEXT: UInt = 0x1au

const val MAX_CPSFUNC_INDEX: UInt = 0x1au

const val CPSFUNC_ADD_PCOMPROPSHEETUI: UInt = 0x3u

const val CPSFUNC_ADD_PFNPROPSHEETUI: UInt = 0x5u

const val CPSFUNC_LOAD_CPSUI_STRING: UInt = 0xcu

const val CPSFUNC_ADD_PROPSHEETPAGE: UInt = 0x1u

const val CPSFUNC_INSERT_PSUIPAGE: UInt = 0x11u

const val CPSFUNC_SET_PSUIPAGE_TITLE: UInt = 0x13u

const val SR_OWNER: UInt = 0x0u

const val SR_OWNER_PARENT: UInt = 0x1u

const val PSUIPAGEINSERT_GROUP_PARENT: UInt = 0x0u

const val PSUIPAGEINSERT_PCOMPROPSHEETUI: UInt = 0x1u

const val PSUIPAGEINSERT_PFNPROPSHEETUI: UInt = 0x2u

const val PSUIPAGEINSERT_PROPSHEETPAGE: UInt = 0x3u

const val PSUIPAGEINSERT_HPROPSHEETPAGE: UInt = 0x4u

const val PSUIPAGEINSERT_DLL: UInt = 0x5u

const val MAX_PSUIPAGEINSERT_INDEX: UInt = 0x5u

const val INSPSUIPAGE_MODE_BEFORE: UInt = 0x0u

const val INSPSUIPAGE_MODE_AFTER: UInt = 0x1u

const val INSPSUIPAGE_MODE_FIRST_CHILD: UInt = 0x2u

const val INSPSUIPAGE_MODE_LAST_CHILD: UInt = 0x3u

const val INSPSUIPAGE_MODE_INDEX: UInt = 0x4u

const val SSP_TVPAGE: UInt = 0x2710u

const val SSP_STDPAGE1: UInt = 0x2711u

const val SSP_STDPAGE2: UInt = 0x2712u

const val APPLYCPSUI_NO_NEWDEF: UInt = 0x1u

const val APPLYCPSUI_OK_CANCEL_BUTTON: UInt = 0x2u

const val PROPSHEETUI_REASON_INIT: UInt = 0x0u

const val PROPSHEETUI_REASON_GET_INFO_HEADER: UInt = 0x1u

const val PROPSHEETUI_REASON_DESTROY: UInt = 0x2u

const val PROPSHEETUI_REASON_SET_RESULT: UInt = 0x3u

const val PROPSHEETUI_REASON_GET_ICON: UInt = 0x4u

const val PROPSHEETUI_REASON_BEFORE_INIT: UInt = 0x5u

const val MAX_PROPSHEETUI_REASON_INDEX: UInt = 0x5u

const val PROPSHEETUI_INFO_VERSION: UInt = 0x100u

const val PSUIINFO_UNICODE: UInt = 0x1u

const val PSUIHDRF_OBSOLETE: UInt = 0x1u

const val PSUIHDRF_NOAPPLYNOW: UInt = 0x2u

const val PSUIHDRF_PROPTITLE: UInt = 0x4u

const val PSUIHDRF_USEHICON: UInt = 0x8u

const val PSUIHDRF_DEFTITLE: UInt = 0x10u

const val PSUIHDRF_EXACT_PTITLE: UInt = 0x20u

const val CPSUI_CANCEL: UInt = 0x0u

const val CPSUI_OK: UInt = 0x1u

const val CPSUI_RESTARTWINDOWS: UInt = 0x2u

const val CPSUI_REBOOTSYSTEM: UInt = 0x3u

const val ERR_CPSUI_GETLASTERROR: Int = -1

const val ERR_CPSUI_ALLOCMEM_FAILED: Int = -2

const val ERR_CPSUI_INVALID_PDATA: Int = -3

const val ERR_CPSUI_INVALID_LPARAM: Int = -4

const val ERR_CPSUI_NULL_HINST: Int = -5

const val ERR_CPSUI_NULL_CALLERNAME: Int = -6

const val ERR_CPSUI_NULL_OPTITEMNAME: Int = -7

const val ERR_CPSUI_NO_PROPSHEETPAGE: Int = -8

const val ERR_CPSUI_TOO_MANY_PROPSHEETPAGES: Int = -9

const val ERR_CPSUI_CREATEPROPPAGE_FAILED: Int = -10

const val ERR_CPSUI_MORE_THAN_ONE_TVPAGE: Int = -11

const val ERR_CPSUI_MORE_THAN_ONE_STDPAGE: Int = -12

const val ERR_CPSUI_INVALID_PDLGPAGE: Int = -13

const val ERR_CPSUI_INVALID_DLGPAGE_CBSIZE: Int = -14

const val ERR_CPSUI_TOO_MANY_DLGPAGES: Int = -15

const val ERR_CPSUI_INVALID_DLGPAGEIDX: Int = -16

const val ERR_CPSUI_SUBITEM_DIFF_DLGPAGEIDX: Int = -17

const val ERR_CPSUI_NULL_POPTITEM: Int = -18

const val ERR_CPSUI_INVALID_OPTITEM_CBSIZE: Int = -19

const val ERR_CPSUI_INVALID_OPTTYPE_CBSIZE: Int = -20

const val ERR_CPSUI_INVALID_OPTTYPE_COUNT: Int = -21

const val ERR_CPSUI_NULL_POPTPARAM: Int = -22

const val ERR_CPSUI_INVALID_OPTPARAM_CBSIZE: Int = -23

const val ERR_CPSUI_INVALID_EDITBOX_PSEL: Int = -24

const val ERR_CPSUI_INVALID_EDITBOX_BUF_SIZE: Int = -25

const val ERR_CPSUI_INVALID_ECB_CBSIZE: Int = -26

const val ERR_CPSUI_NULL_ECB_PTITLE: Int = -27

const val ERR_CPSUI_NULL_ECB_PCHECKEDNAME: Int = -28

const val ERR_CPSUI_INVALID_DMPUBID: Int = -29

const val ERR_CPSUI_INVALID_DMPUB_TVOT: Int = -30

const val ERR_CPSUI_CREATE_TRACKBAR_FAILED: Int = -31

const val ERR_CPSUI_CREATE_UDARROW_FAILED: Int = -32

const val ERR_CPSUI_CREATE_IMAGELIST_FAILED: Int = -33

const val ERR_CPSUI_INVALID_TVOT_TYPE: Int = -34

const val ERR_CPSUI_INVALID_LBCB_TYPE: Int = -35

const val ERR_CPSUI_SUBITEM_DIFF_OPTIF_HIDE: Int = -36

const val ERR_CPSUI_INVALID_PUSHBUTTON_TYPE: Int = -38

const val ERR_CPSUI_INVALID_EXTPUSH_CBSIZE: Int = -39

const val ERR_CPSUI_NULL_EXTPUSH_DLGPROC: Int = -40

const val ERR_CPSUI_NO_EXTPUSH_DLGTEMPLATEID: Int = -41

const val ERR_CPSUI_NULL_EXTPUSH_CALLBACK: Int = -42

const val ERR_CPSUI_DMCOPIES_USE_EXTPUSH: Int = -43

const val ERR_CPSUI_ZERO_OPTITEM: Int = -44

const val ERR_CPSUI_FUNCTION_NOT_IMPLEMENTED: Int = -9999

const val ERR_CPSUI_INTERNAL_ERROR: Int = -10000

const val IDI_CPSUI_ICONID_FIRST: UInt = 0xfa00u

const val IDI_CPSUI_EMPTY: UInt = 0xfa00u

const val IDI_CPSUI_SEL_NONE: UInt = 0xfa01u

const val IDI_CPSUI_WARNING: UInt = 0xfa02u

const val IDI_CPSUI_NO: UInt = 0xfa03u

const val IDI_CPSUI_YES: UInt = 0xfa04u

const val IDI_CPSUI_FALSE: UInt = 0xfa05u

const val IDI_CPSUI_TRUE: UInt = 0xfa06u

const val IDI_CPSUI_OFF: UInt = 0xfa07u

const val IDI_CPSUI_ON: UInt = 0xfa08u

const val IDI_CPSUI_PAPER_OUTPUT: UInt = 0xfa09u

const val IDI_CPSUI_ENVELOPE: UInt = 0xfa0au

const val IDI_CPSUI_MEM: UInt = 0xfa0bu

const val IDI_CPSUI_FONTCARTHDR: UInt = 0xfa0cu

const val IDI_CPSUI_FONTCART: UInt = 0xfa0du

const val IDI_CPSUI_STAPLER_ON: UInt = 0xfa0eu

const val IDI_CPSUI_STAPLER_OFF: UInt = 0xfa0fu

const val IDI_CPSUI_HT_HOST: UInt = 0xfa10u

const val IDI_CPSUI_HT_DEVICE: UInt = 0xfa11u

const val IDI_CPSUI_TT_PRINTASGRAPHIC: UInt = 0xfa12u

const val IDI_CPSUI_TT_DOWNLOADSOFT: UInt = 0xfa13u

const val IDI_CPSUI_TT_DOWNLOADVECT: UInt = 0xfa14u

const val IDI_CPSUI_TT_SUBDEV: UInt = 0xfa15u

const val IDI_CPSUI_PORTRAIT: UInt = 0xfa16u

const val IDI_CPSUI_LANDSCAPE: UInt = 0xfa17u

const val IDI_CPSUI_ROT_LAND: UInt = 0xfa18u

const val IDI_CPSUI_AUTOSEL: UInt = 0xfa19u

const val IDI_CPSUI_PAPER_TRAY: UInt = 0xfa1au

const val IDI_CPSUI_PAPER_TRAY2: UInt = 0xfa1bu

const val IDI_CPSUI_PAPER_TRAY3: UInt = 0xfa1cu

const val IDI_CPSUI_TRANSPARENT: UInt = 0xfa1du

const val IDI_CPSUI_COLLATE: UInt = 0xfa1eu

const val IDI_CPSUI_DUPLEX_NONE: UInt = 0xfa1fu

const val IDI_CPSUI_DUPLEX_HORZ: UInt = 0xfa20u

const val IDI_CPSUI_DUPLEX_VERT: UInt = 0xfa21u

const val IDI_CPSUI_RES_DRAFT: UInt = 0xfa22u

const val IDI_CPSUI_RES_LOW: UInt = 0xfa23u

const val IDI_CPSUI_RES_MEDIUM: UInt = 0xfa24u

const val IDI_CPSUI_RES_HIGH: UInt = 0xfa25u

const val IDI_CPSUI_RES_PRESENTATION: UInt = 0xfa26u

const val IDI_CPSUI_MONO: UInt = 0xfa27u

const val IDI_CPSUI_COLOR: UInt = 0xfa28u

const val IDI_CPSUI_DITHER_NONE: UInt = 0xfa29u

const val IDI_CPSUI_DITHER_COARSE: UInt = 0xfa2au

const val IDI_CPSUI_DITHER_FINE: UInt = 0xfa2bu

const val IDI_CPSUI_DITHER_LINEART: UInt = 0xfa2cu

const val IDI_CPSUI_SCALING: UInt = 0xfa2du

const val IDI_CPSUI_COPY: UInt = 0xfa2eu

const val IDI_CPSUI_HTCLRADJ: UInt = 0xfa2fu

const val IDI_CPSUI_HALFTONE_SETUP: UInt = 0xfa30u

const val IDI_CPSUI_WATERMARK: UInt = 0xfa31u

const val IDI_CPSUI_ERROR: UInt = 0xfa32u

const val IDI_CPSUI_ICM_OPTION: UInt = 0xfa33u

const val IDI_CPSUI_ICM_METHOD: UInt = 0xfa34u

const val IDI_CPSUI_ICM_INTENT: UInt = 0xfa35u

const val IDI_CPSUI_STD_FORM: UInt = 0xfa36u

const val IDI_CPSUI_OUTBIN: UInt = 0xfa37u

const val IDI_CPSUI_OUTPUT: UInt = 0xfa38u

const val IDI_CPSUI_GRAPHIC: UInt = 0xfa39u

const val IDI_CPSUI_ADVANCE: UInt = 0xfa3au

const val IDI_CPSUI_DOCUMENT: UInt = 0xfa3bu

const val IDI_CPSUI_DEVICE: UInt = 0xfa3cu

const val IDI_CPSUI_DEVICE2: UInt = 0xfa3du

const val IDI_CPSUI_PRINTER: UInt = 0xfa3eu

const val IDI_CPSUI_PRINTER2: UInt = 0xfa3fu

const val IDI_CPSUI_PRINTER3: UInt = 0xfa40u

const val IDI_CPSUI_PRINTER4: UInt = 0xfa41u

const val IDI_CPSUI_OPTION: UInt = 0xfa42u

const val IDI_CPSUI_OPTION2: UInt = 0xfa43u

const val IDI_CPSUI_STOP: UInt = 0xfa44u

const val IDI_CPSUI_NOTINSTALLED: UInt = 0xfa45u

const val IDI_CPSUI_WARNING_OVERLAY: UInt = 0xfa46u

const val IDI_CPSUI_STOP_WARNING_OVERLAY: UInt = 0xfa47u

const val IDI_CPSUI_GENERIC_OPTION: UInt = 0xfa48u

const val IDI_CPSUI_GENERIC_ITEM: UInt = 0xfa49u

const val IDI_CPSUI_RUN_DIALOG: UInt = 0xfa4au

const val IDI_CPSUI_QUESTION: UInt = 0xfa4bu

const val IDI_CPSUI_FORMTRAYASSIGN: UInt = 0xfa4cu

const val IDI_CPSUI_PRINTER_FOLDER: UInt = 0xfa4du

const val IDI_CPSUI_INSTALLABLE_OPTION: UInt = 0xfa4eu

const val IDI_CPSUI_PRINTER_FEATURE: UInt = 0xfa4fu

const val IDI_CPSUI_DEVICE_FEATURE: UInt = 0xfa50u

const val IDI_CPSUI_FONTSUB: UInt = 0xfa51u

const val IDI_CPSUI_POSTSCRIPT: UInt = 0xfa52u

const val IDI_CPSUI_TELEPHONE: UInt = 0xfa53u

const val IDI_CPSUI_DUPLEX_NONE_L: UInt = 0xfa54u

const val IDI_CPSUI_DUPLEX_HORZ_L: UInt = 0xfa55u

const val IDI_CPSUI_DUPLEX_VERT_L: UInt = 0xfa56u

const val IDI_CPSUI_LF_PEN_PLOTTER: UInt = 0xfa57u

const val IDI_CPSUI_SF_PEN_PLOTTER: UInt = 0xfa58u

const val IDI_CPSUI_LF_RASTER_PLOTTER: UInt = 0xfa59u

const val IDI_CPSUI_SF_RASTER_PLOTTER: UInt = 0xfa5au

const val IDI_CPSUI_ROLL_PAPER: UInt = 0xfa5bu

const val IDI_CPSUI_PEN_CARROUSEL: UInt = 0xfa5cu

const val IDI_CPSUI_PLOTTER_PEN: UInt = 0xfa5du

const val IDI_CPSUI_MANUAL_FEED: UInt = 0xfa5eu

const val IDI_CPSUI_FAX: UInt = 0xfa5fu

const val IDI_CPSUI_PAGE_PROTECT: UInt = 0xfa60u

const val IDI_CPSUI_ENVELOPE_FEED: UInt = 0xfa61u

const val IDI_CPSUI_FONTCART_SLOT: UInt = 0xfa62u

const val IDI_CPSUI_LAYOUT_BMP_PORTRAIT: UInt = 0xfa63u

const val IDI_CPSUI_LAYOUT_BMP_ARROWL: UInt = 0xfa64u

const val IDI_CPSUI_LAYOUT_BMP_ARROWS: UInt = 0xfa65u

const val IDI_CPSUI_LAYOUT_BMP_BOOKLETL: UInt = 0xfa66u

const val IDI_CPSUI_LAYOUT_BMP_BOOKLETP: UInt = 0xfa67u

const val IDI_CPSUI_LAYOUT_BMP_ARROWLR: UInt = 0xfa68u

const val IDI_CPSUI_LAYOUT_BMP_ROT_PORT: UInt = 0xfa69u

const val IDI_CPSUI_LAYOUT_BMP_BOOKLETL_NB: UInt = 0xfa6au

const val IDI_CPSUI_LAYOUT_BMP_BOOKLETP_NB: UInt = 0xfa6bu

const val IDI_CPSUI_ROT_PORT: UInt = 0xfa6eu

const val IDI_CPSUI_NUP_BORDER: UInt = 0xfa6fu

const val IDI_CPSUI_ICONID_LAST: UInt = 0xfa6fu

const val IDS_CPSUI_STRID_FIRST: UInt = 0xfcbcu

const val IDS_CPSUI_SETUP: UInt = 0xfcbcu

const val IDS_CPSUI_MORE: UInt = 0xfcbdu

const val IDS_CPSUI_CHANGE: UInt = 0xfcbeu

const val IDS_CPSUI_OPTION: UInt = 0xfcbfu

const val IDS_CPSUI_OF: UInt = 0xfcc0u

const val IDS_CPSUI_RANGE_FROM: UInt = 0xfcc1u

const val IDS_CPSUI_TO: UInt = 0xfcc2u

const val IDS_CPSUI_COLON_SEP: UInt = 0xfcc3u

const val IDS_CPSUI_LEFT_ANGLE: UInt = 0xfcc4u

const val IDS_CPSUI_RIGHT_ANGLE: UInt = 0xfcc5u

const val IDS_CPSUI_SLASH_SEP: UInt = 0xfcc6u

const val IDS_CPSUI_PERCENT: UInt = 0xfcc7u

const val IDS_CPSUI_LBCB_NOSEL: UInt = 0xfcc8u

const val IDS_CPSUI_PROPERTIES: UInt = 0xfcc9u

const val IDS_CPSUI_DEFAULTDOCUMENT: UInt = 0xfccau

const val IDS_CPSUI_DOCUMENT: UInt = 0xfccbu

const val IDS_CPSUI_ADVANCEDOCUMENT: UInt = 0xfcccu

const val IDS_CPSUI_PRINTER: UInt = 0xfccdu

const val IDS_CPSUI_AUTOSELECT: UInt = 0xfcceu

const val IDS_CPSUI_PAPER_OUTPUT: UInt = 0xfccfu

const val IDS_CPSUI_GRAPHIC: UInt = 0xfcd0u

const val IDS_CPSUI_OPTIONS: UInt = 0xfcd1u

const val IDS_CPSUI_ADVANCED: UInt = 0xfcd2u

const val IDS_CPSUI_STDDOCPROPTAB: UInt = 0xfcd3u

const val IDS_CPSUI_STDDOCPROPTVTAB: UInt = 0xfcd4u

const val IDS_CPSUI_DEVICEOPTIONS: UInt = 0xfcd5u

const val IDS_CPSUI_FALSE: UInt = 0xfcd6u

const val IDS_CPSUI_TRUE: UInt = 0xfcd7u

const val IDS_CPSUI_NO: UInt = 0xfcd8u

const val IDS_CPSUI_YES: UInt = 0xfcd9u

const val IDS_CPSUI_OFF: UInt = 0xfcdau

const val IDS_CPSUI_ON: UInt = 0xfcdbu

const val IDS_CPSUI_DEFAULT: UInt = 0xfcdcu

const val IDS_CPSUI_ERROR: UInt = 0xfcddu

const val IDS_CPSUI_NONE: UInt = 0xfcdeu

const val IDS_CPSUI_NOT: UInt = 0xfcdfu

const val IDS_CPSUI_EXIST: UInt = 0xfce0u

const val IDS_CPSUI_NOTINSTALLED: UInt = 0xfce1u

const val IDS_CPSUI_ORIENTATION: UInt = 0xfce2u

const val IDS_CPSUI_SCALING: UInt = 0xfce3u

const val IDS_CPSUI_NUM_OF_COPIES: UInt = 0xfce4u

const val IDS_CPSUI_SOURCE: UInt = 0xfce5u

const val IDS_CPSUI_PRINTQUALITY: UInt = 0xfce6u

const val IDS_CPSUI_RESOLUTION: UInt = 0xfce7u

const val IDS_CPSUI_COLOR_APPERANCE: UInt = 0xfce8u

const val IDS_CPSUI_DUPLEX: UInt = 0xfce9u

const val IDS_CPSUI_TTOPTION: UInt = 0xfceau

const val IDS_CPSUI_FORMNAME: UInt = 0xfcebu

const val IDS_CPSUI_ICM: UInt = 0xfcecu

const val IDS_CPSUI_ICMMETHOD: UInt = 0xfcedu

const val IDS_CPSUI_ICMINTENT: UInt = 0xfceeu

const val IDS_CPSUI_MEDIA: UInt = 0xfcefu

const val IDS_CPSUI_DITHERING: UInt = 0xfcf0u

const val IDS_CPSUI_PORTRAIT: UInt = 0xfcf1u

const val IDS_CPSUI_LANDSCAPE: UInt = 0xfcf2u

const val IDS_CPSUI_ROT_LAND: UInt = 0xfcf3u

const val IDS_CPSUI_COLLATE: UInt = 0xfcf4u

const val IDS_CPSUI_COLLATED: UInt = 0xfcf5u

const val IDS_CPSUI_PRINTFLDSETTING: UInt = 0xfcf6u

const val IDS_CPSUI_DRAFT: UInt = 0xfcf7u

const val IDS_CPSUI_LOW: UInt = 0xfcf8u

const val IDS_CPSUI_MEDIUM: UInt = 0xfcf9u

const val IDS_CPSUI_HIGH: UInt = 0xfcfau

const val IDS_CPSUI_PRESENTATION: UInt = 0xfcfbu

const val IDS_CPSUI_COLOR: UInt = 0xfcfcu

const val IDS_CPSUI_GRAYSCALE: UInt = 0xfcfdu

const val IDS_CPSUI_MONOCHROME: UInt = 0xfcfeu

const val IDS_CPSUI_SIMPLEX: UInt = 0xfcffu

const val IDS_CPSUI_HORIZONTAL: UInt = 0xfd00u

const val IDS_CPSUI_VERTICAL: UInt = 0xfd01u

const val IDS_CPSUI_LONG_SIDE: UInt = 0xfd02u

const val IDS_CPSUI_SHORT_SIDE: UInt = 0xfd03u

const val IDS_CPSUI_TT_PRINTASGRAPHIC: UInt = 0xfd04u

const val IDS_CPSUI_TT_DOWNLOADSOFT: UInt = 0xfd05u

const val IDS_CPSUI_TT_DOWNLOADVECT: UInt = 0xfd06u

const val IDS_CPSUI_TT_SUBDEV: UInt = 0xfd07u

const val IDS_CPSUI_ICM_BLACKWHITE: UInt = 0xfd08u

const val IDS_CPSUI_ICM_NO: UInt = 0xfd09u

const val IDS_CPSUI_ICM_YES: UInt = 0xfd0au

const val IDS_CPSUI_ICM_SATURATION: UInt = 0xfd0bu

const val IDS_CPSUI_ICM_CONTRAST: UInt = 0xfd0cu

const val IDS_CPSUI_ICM_COLORMETRIC: UInt = 0xfd0du

const val IDS_CPSUI_STANDARD: UInt = 0xfd0eu

const val IDS_CPSUI_GLOSSY: UInt = 0xfd0fu

const val IDS_CPSUI_TRANSPARENCY: UInt = 0xfd10u

const val IDS_CPSUI_REGULAR: UInt = 0xfd11u

const val IDS_CPSUI_BOND: UInt = 0xfd12u

const val IDS_CPSUI_COARSE: UInt = 0xfd13u

const val IDS_CPSUI_FINE: UInt = 0xfd14u

const val IDS_CPSUI_LINEART: UInt = 0xfd15u

const val IDS_CPSUI_ERRDIFFUSE: UInt = 0xfd16u

const val IDS_CPSUI_HALFTONE: UInt = 0xfd17u

const val IDS_CPSUI_HTCLRADJ: UInt = 0xfd18u

const val IDS_CPSUI_USE_HOST_HT: UInt = 0xfd19u

const val IDS_CPSUI_USE_DEVICE_HT: UInt = 0xfd1au

const val IDS_CPSUI_USE_PRINTER_HT: UInt = 0xfd1bu

const val IDS_CPSUI_OUTBINASSIGN: UInt = 0xfd1cu

const val IDS_CPSUI_WATERMARK: UInt = 0xfd1du

const val IDS_CPSUI_FORMTRAYASSIGN: UInt = 0xfd1eu

const val IDS_CPSUI_UPPER_TRAY: UInt = 0xfd1fu

const val IDS_CPSUI_ONLYONE: UInt = 0xfd20u

const val IDS_CPSUI_LOWER_TRAY: UInt = 0xfd21u

const val IDS_CPSUI_MIDDLE_TRAY: UInt = 0xfd22u

const val IDS_CPSUI_MANUAL_TRAY: UInt = 0xfd23u

const val IDS_CPSUI_ENVELOPE_TRAY: UInt = 0xfd24u

const val IDS_CPSUI_ENVMANUAL_TRAY: UInt = 0xfd25u

const val IDS_CPSUI_TRACTOR_TRAY: UInt = 0xfd26u

const val IDS_CPSUI_SMALLFMT_TRAY: UInt = 0xfd27u

const val IDS_CPSUI_LARGEFMT_TRAY: UInt = 0xfd28u

const val IDS_CPSUI_LARGECAP_TRAY: UInt = 0xfd29u

const val IDS_CPSUI_CASSETTE_TRAY: UInt = 0xfd2au

const val IDS_CPSUI_DEFAULT_TRAY: UInt = 0xfd2bu

const val IDS_CPSUI_FORMSOURCE: UInt = 0xfd2cu

const val IDS_CPSUI_MANUALFEED: UInt = 0xfd2du

const val IDS_CPSUI_PRINTERMEM_KB: UInt = 0xfd2eu

const val IDS_CPSUI_PRINTERMEM_MB: UInt = 0xfd2fu

const val IDS_CPSUI_PAGEPROTECT: UInt = 0xfd30u

const val IDS_CPSUI_HALFTONE_SETUP: UInt = 0xfd31u

const val IDS_CPSUI_INSTFONTCART: UInt = 0xfd32u

const val IDS_CPSUI_SLOT1: UInt = 0xfd33u

const val IDS_CPSUI_SLOT2: UInt = 0xfd34u

const val IDS_CPSUI_SLOT3: UInt = 0xfd35u

const val IDS_CPSUI_SLOT4: UInt = 0xfd36u

const val IDS_CPSUI_LEFT_SLOT: UInt = 0xfd37u

const val IDS_CPSUI_RIGHT_SLOT: UInt = 0xfd38u

const val IDS_CPSUI_STAPLER: UInt = 0xfd39u

const val IDS_CPSUI_STAPLER_ON: UInt = 0xfd3au

const val IDS_CPSUI_STAPLER_OFF: UInt = 0xfd3bu

const val IDS_CPSUI_STACKER: UInt = 0xfd3cu

const val IDS_CPSUI_MAILBOX: UInt = 0xfd3du

const val IDS_CPSUI_COPY: UInt = 0xfd3eu

const val IDS_CPSUI_COPIES: UInt = 0xfd3fu

const val IDS_CPSUI_TOTAL: UInt = 0xfd40u

const val IDS_CPSUI_MAKE: UInt = 0xfd41u

const val IDS_CPSUI_PRINT: UInt = 0xfd42u

const val IDS_CPSUI_FAX: UInt = 0xfd43u

const val IDS_CPSUI_PLOT: UInt = 0xfd44u

const val IDS_CPSUI_SLOW: UInt = 0xfd45u

const val IDS_CPSUI_FAST: UInt = 0xfd46u

const val IDS_CPSUI_ROTATED: UInt = 0xfd47u

const val IDS_CPSUI_RESET: UInt = 0xfd48u

const val IDS_CPSUI_ALL: UInt = 0xfd49u

const val IDS_CPSUI_DEVICE: UInt = 0xfd4au

const val IDS_CPSUI_SETTINGS: UInt = 0xfd4bu

const val IDS_CPSUI_REVERT: UInt = 0xfd4cu

const val IDS_CPSUI_CHANGES: UInt = 0xfd4du

const val IDS_CPSUI_CHANGED: UInt = 0xfd4eu

const val IDS_CPSUI_WARNING: UInt = 0xfd4fu

const val IDS_CPSUI_ABOUT: UInt = 0xfd50u

const val IDS_CPSUI_VERSION: UInt = 0xfd51u

const val IDS_CPSUI_NO_NAME: UInt = 0xfd52u

const val IDS_CPSUI_SETTING: UInt = 0xfd53u

const val IDS_CPSUI_DEVICE_SETTINGS: UInt = 0xfd54u

const val IDS_CPSUI_STDDOCPROPTAB1: UInt = 0xfd55u

const val IDS_CPSUI_STDDOCPROPTAB2: UInt = 0xfd56u

const val IDS_CPSUI_PAGEORDER: UInt = 0xfd57u

const val IDS_CPSUI_FRONTTOBACK: UInt = 0xfd58u

const val IDS_CPSUI_BACKTOFRONT: UInt = 0xfd59u

const val IDS_CPSUI_QUALITY_SETTINGS: UInt = 0xfd5au

const val IDS_CPSUI_QUALITY_DRAFT: UInt = 0xfd5bu

const val IDS_CPSUI_QUALITY_BETTER: UInt = 0xfd5cu

const val IDS_CPSUI_QUALITY_BEST: UInt = 0xfd5du

const val IDS_CPSUI_QUALITY_CUSTOM: UInt = 0xfd5eu

const val IDS_CPSUI_OUTPUTBIN: UInt = 0xfd5fu

const val IDS_CPSUI_NUP: UInt = 0xfd60u

const val IDS_CPSUI_NUP_NORMAL: UInt = 0xfd61u

const val IDS_CPSUI_NUP_TWOUP: UInt = 0xfd62u

const val IDS_CPSUI_NUP_FOURUP: UInt = 0xfd63u

const val IDS_CPSUI_NUP_SIXUP: UInt = 0xfd64u

const val IDS_CPSUI_NUP_NINEUP: UInt = 0xfd65u

const val IDS_CPSUI_NUP_SIXTEENUP: UInt = 0xfd66u

const val IDS_CPSUI_SIDE1: UInt = 0xfd67u

const val IDS_CPSUI_SIDE2: UInt = 0xfd68u

const val IDS_CPSUI_BOOKLET: UInt = 0xfd69u

const val IDS_CPSUI_POSTER: UInt = 0xfd6au

const val IDS_CPSUI_POSTER_2x2: UInt = 0xfd6bu

const val IDS_CPSUI_POSTER_3x3: UInt = 0xfd6cu

const val IDS_CPSUI_POSTER_4x4: UInt = 0xfd6du

const val IDS_CPSUI_NUP_DIRECTION: UInt = 0xfd6eu

const val IDS_CPSUI_RIGHT_THEN_DOWN: UInt = 0xfd6fu

const val IDS_CPSUI_DOWN_THEN_RIGHT: UInt = 0xfd70u

const val IDS_CPSUI_LEFT_THEN_DOWN: UInt = 0xfd71u

const val IDS_CPSUI_DOWN_THEN_LEFT: UInt = 0xfd72u

const val IDS_CPSUI_MANUAL_DUPLEX: UInt = 0xfd73u

const val IDS_CPSUI_MANUAL_DUPLEX_ON: UInt = 0xfd74u

const val IDS_CPSUI_MANUAL_DUPLEX_OFF: UInt = 0xfd75u

const val IDS_CPSUI_ROT_PORT: UInt = 0xfd76u

const val IDS_CPSUI_STAPLE: UInt = 0xfd77u

const val IDS_CPSUI_BOOKLET_EDGE: UInt = 0xfd78u

const val IDS_CPSUI_BOOKLET_EDGE_LEFT: UInt = 0xfd79u

const val IDS_CPSUI_BOOKLET_EDGE_RIGHT: UInt = 0xfd7au

const val IDS_CPSUI_NUP_BORDER: UInt = 0xfd7bu

const val IDS_CPSUI_NUP_BORDERED: UInt = 0xfd7cu

const val IDS_CPSUI_STRID_LAST: UInt = 0xfd7cu

const val XPS_FP_PRINTER_NAME: String = "PrinterName"

const val XPS_FP_PROGRESS_REPORT: String = "ProgressReport"

const val XPS_FP_PRINTER_HANDLE: String = "PrinterHandle"

const val XPS_FP_USER_PRINT_TICKET: String = "PerUserPrintTicket"

const val XPS_FP_USER_TOKEN: String = "UserSecurityToken"

const val XPS_FP_JOB_ID: String = "PrintJobId"

const val XPS_FP_PRINT_CLASS_FACTORY: String = "PrintClassFactory"

const val XPS_FP_OUTPUT_FILE: String = "PrintOutputFileName"

const val XPS_FP_MS_CONTENT_TYPE: String = "DriverMultiContentType"

const val XPS_FP_MS_CONTENT_TYPE_XPS: String = "XPS"

const val XPS_FP_MS_CONTENT_TYPE_OPENXPS: String = "OpenXPS"

const val XPS_FP_DRIVER_PROPERTY_BAG: String = "DriverPropertyBag"

const val XPS_FP_QUEUE_PROPERTY_BAG: String = "QueuePropertyBag"

const val XPS_FP_MERGED_DATAFILE_PATH: String = "MergedDataFilePath"

const val XPS_FP_RESOURCE_DLL_PATHS: String = "ResourceDLLPaths"

const val XPS_FP_JOB_LEVEL_PRINTTICKET: String = "JobPrintTicket"

const val XPS_FP_PRINTDEVICECAPABILITIES: String = "PrintDeviceCapabilities"

const val XPS_FP_FAX_JOB_PROPERTIES: String = "JobFaxProperties"

const val MXDC_ESCAPE: UInt = 0x101au

const val MXDCOP_GET_FILENAME: UInt = 0xeu

const val MXDCOP_PRINTTICKET_FIXED_DOC_SEQ: UInt = 0x16u

const val MXDCOP_PRINTTICKET_FIXED_DOC: UInt = 0x18u

const val MXDCOP_PRINTTICKET_FIXED_PAGE: UInt = 0x1au

const val MXDCOP_SET_S0PAGE: UInt = 0x1cu

const val MXDCOP_SET_S0PAGE_RESOURCE: UInt = 0x1eu

const val MXDCOP_SET_XPSPASSTHRU_MODE: UInt = 0x20u

val CLSID_OEMRENDER: CValue<GUID> get() = guidOf(0x6d6abf26u, 0x9f38u, 0x11d1u, 0x882a00c04fb961ecuL)

val CLSID_OEMUI: CValue<GUID> get() = guidOf(0xabce80d7u, 0x9f46u, 0x11d1u, 0x882a00c04fb961ecuL)

val CLSID_OEMUIMXDC: CValue<GUID> get() = guidOf(0x4e144300u, 0x5b43u, 0x4288u, 0x932a5e4dd6d82beduL)

val CLSID_OEMPTPROVIDER: CValue<GUID> get() = guidOf(0x91723892u, 0x45d2u, 0x48e2u, 0x9ec9562379daf992uL)

const val S_DEVCAP_OUTPUT_FULL_REPLACEMENT: Int = 318465

val CLSID_PTPROVIDER: CValue<GUID> get() = guidOf(0x46ac151bu, 0x8490u, 0x4531u, 0x96cc55bf2bf19e11uL)

const val E_VERSION_NOT_SUPPORTED: UInt = 0x80040001u

const val S_NO_CONFLICT: UInt = 0x40001u

const val S_CONFLICT_RESOLVED: UInt = 0x40002u

val PRINTER_EXTENSION_DETAILEDREASON_PRINTER_STATUS: CValue<GUID> get() = guidOf(0x5d5a1704u, 0xdfd1u, 0x4181u, 0x8eee815c86edad31uL)

val PRINTER_EXTENSION_REASON_PRINT_PREFERENCES: CValue<GUID> get() = guidOf(0xec8f261fu, 0x267cu, 0x469fu, 0xb5d63933023c29ccuL)

val PRINTER_EXTENSION_REASON_DRIVER_EVENT: CValue<GUID> get() = guidOf(0x23bb1328u, 0x63deu, 0x4293u, 0x915ba6a23d929acbuL)

val FMTID_PrinterPropertyBag: CValue<GUID> get() = guidOf(0x75f9adcau, 0x97du, 0x45c3u, 0xa6e4bab29e276f3euL)

const val PRINTER_OEMINTF_VERSION: UInt = 0x10000u

const val OEM_MODE_PUBLISHER: UInt = 0x1u

const val OEMGI_GETSIGNATURE: UInt = 0x1u

const val OEMGI_GETINTERFACEVERSION: UInt = 0x2u

const val OEMGI_GETVERSION: UInt = 0x3u

const val OEMGI_GETPUBLISHERINFO: UInt = 0x4u

const val OEMGI_GETREQUESTEDHELPERINTERFACES: UInt = 0x5u

const val OEMPUBLISH_DEFAULT: UInt = 0x0u

const val OEMPUBLISH_IPRINTCOREHELPER: UInt = 0x1u

const val OEMDM_SIZE: UInt = 0x1u

const val OEMDM_DEFAULT: UInt = 0x2u

const val OEMDM_CONVERT: UInt = 0x3u

const val OEMDM_MERGE: UInt = 0x4u

const val OEMGDS_MIN_DOCSTICKY: UInt = 0x1u

const val OEMGDS_PSDM_FLAGS: UInt = 0x1u

const val OEMGDS_PSDM_DIALECT: UInt = 0x2u

const val OEMGDS_PSDM_TTDLFMT: UInt = 0x3u

const val OEMGDS_PSDM_NUP: UInt = 0x4u

const val OEMGDS_PSDM_PSLEVEL: UInt = 0x5u

const val OEMGDS_PSDM_CUSTOMSIZE: UInt = 0x6u

const val OEMGDS_UNIDM_GPDVER: UInt = 0x4000u

const val OEMGDS_UNIDM_FLAGS: UInt = 0x4001u

const val OEMGDS_MIN_PRINTERSTICKY: UInt = 0x8000u

const val OEMGDS_PRINTFLAGS: UInt = 0x8000u

const val OEMGDS_FREEMEM: UInt = 0x8001u

const val OEMGDS_JOBTIMEOUT: UInt = 0x8002u

const val OEMGDS_WAITTIMEOUT: UInt = 0x8003u

const val OEMGDS_PROTOCOL: UInt = 0x8004u

const val OEMGDS_MINOUTLINE: UInt = 0x8005u

const val OEMGDS_MAXBITMAP: UInt = 0x8006u

const val OEMGDS_MAX: UInt = 0x10000u

const val GPD_OEMCUSTOMDATA: UInt = 0x1u

const val MV_UPDATE: UInt = 0x1u

const val MV_RELATIVE: UInt = 0x2u

const val MV_GRAPHICS: UInt = 0x4u

const val MV_PHYSICAL: UInt = 0x8u

const val MV_SENDXMOVECMD: UInt = 0x10u

const val MV_SENDYMOVECMD: UInt = 0x20u

const val OEMTTY_INFO_MARGINS: UInt = 0x1u

const val OEMTTY_INFO_CODEPAGE: UInt = 0x2u

const val OEMTTY_INFO_NUM_UFMS: UInt = 0x3u

const val OEMTTY_INFO_UFM_IDS: UInt = 0x4u

const val UFOFLAG_TTFONT: UInt = 0x1u

const val UFOFLAG_TTDOWNLOAD_BITMAP: UInt = 0x2u

const val UFOFLAG_TTDOWNLOAD_TTOUTLINE: UInt = 0x4u

const val UFOFLAG_TTOUTLINE_BOLD_SIM: UInt = 0x8u

const val UFOFLAG_TTOUTLINE_ITALIC_SIM: UInt = 0x10u

const val UFOFLAG_TTOUTLINE_VERTICAL: UInt = 0x20u

const val UFOFLAG_TTSUBSTITUTED: UInt = 0x40u

const val UFO_GETINFO_FONTOBJ: UInt = 0x1u

const val UFO_GETINFO_GLYPHSTRING: UInt = 0x2u

const val UFO_GETINFO_GLYPHBITMAP: UInt = 0x3u

const val UFO_GETINFO_GLYPHWIDTH: UInt = 0x4u

const val UFO_GETINFO_MEMORY: UInt = 0x5u

const val UFO_GETINFO_STDVARIABLE: UInt = 0x6u

const val FNT_INFO_PRINTDIRINCCDEGREES: UInt = 0x0u

const val FNT_INFO_GRAYPERCENTAGE: UInt = 0x1u

const val FNT_INFO_NEXTFONTID: UInt = 0x2u

const val FNT_INFO_NEXTGLYPH: UInt = 0x3u

const val FNT_INFO_FONTHEIGHT: UInt = 0x4u

const val FNT_INFO_FONTWIDTH: UInt = 0x5u

const val FNT_INFO_FONTBOLD: UInt = 0x6u

const val FNT_INFO_FONTITALIC: UInt = 0x7u

const val FNT_INFO_FONTUNDERLINE: UInt = 0x8u

const val FNT_INFO_FONTSTRIKETHRU: UInt = 0x9u

const val FNT_INFO_CURRENTFONTID: UInt = 0xau

const val FNT_INFO_TEXTYRES: UInt = 0xbu

const val FNT_INFO_TEXTXRES: UInt = 0xcu

const val FNT_INFO_FONTMAXWIDTH: UInt = 0xdu

const val FNT_INFO_MAX: UInt = 0xeu

const val TTDOWNLOAD_DONTCARE: UInt = 0x0u

const val TTDOWNLOAD_GRAPHICS: UInt = 0x1u

const val TTDOWNLOAD_BITMAP: UInt = 0x2u

const val TTDOWNLOAD_TTOUTLINE: UInt = 0x3u

const val TYPE_UNICODE: UInt = 0x1u

const val TYPE_TRANSDATA: UInt = 0x2u

const val TYPE_GLYPHHANDLE: UInt = 0x3u

const val TYPE_GLYPHID: UInt = 0x4u

const val PDEV_ADJUST_PAPER_MARGIN_TYPE: UInt = 0x1u

const val PDEV_HOSTFONT_ENABLED_TYPE: UInt = 0x2u

const val PDEV_USE_TRUE_COLOR_TYPE: UInt = 0x3u

const val PDEV_ADJUST_GRAPHICS_RESOLUTION_TYPE: UInt = 0x4u

const val PDEV_ADJUST_IMAGEABLE_ORIGIN_AREA_TYPE: UInt = 0x8u

const val PDEV_ADJUST_PHYSICAL_PAPER_SIZE_TYPE: UInt = 0x10u

const val OEMCUIP_DOCPROP: UInt = 0x1u

const val OEMCUIP_PRNPROP: UInt = 0x2u

const val CUSTOMPARAM_WIDTH: UInt = 0x0u

const val CUSTOMPARAM_HEIGHT: UInt = 0x1u

const val CUSTOMPARAM_WIDTHOFFSET: UInt = 0x2u

const val CUSTOMPARAM_HEIGHTOFFSET: UInt = 0x3u

const val CUSTOMPARAM_ORIENTATION: UInt = 0x4u

const val CUSTOMPARAM_MAX: UInt = 0x5u

const val SETOPTIONS_FLAG_RESOLVE_CONFLICT: UInt = 0x1u

const val SETOPTIONS_FLAG_KEEP_CONFLICT: UInt = 0x2u

const val SETOPTIONS_RESULT_NO_CONFLICT: UInt = 0x0u

const val SETOPTIONS_RESULT_CONFLICT_RESOLVED: UInt = 0x1u

const val SETOPTIONS_RESULT_CONFLICT_REMAINED: UInt = 0x2u

const val UNIFM_VERSION_1_0: UInt = 0x10000u

const val UFM_SOFT: UInt = 0x1u

const val UFM_CART: UInt = 0x2u

const val UFM_SCALABLE: UInt = 0x4u

const val DF_TYPE_HPINTELLIFONT: UInt = 0x0u

const val DF_TYPE_TRUETYPE: UInt = 0x1u

const val DF_TYPE_PST1: UInt = 0x2u

const val DF_TYPE_CAPSL: UInt = 0x3u

const val DF_TYPE_OEM1: UInt = 0x4u

const val DF_TYPE_OEM2: UInt = 0x5u

const val DF_NOITALIC: UInt = 0x1u

const val DF_NOUNDER: UInt = 0x2u

const val DF_XM_CR: UInt = 0x4u

const val DF_NO_BOLD: UInt = 0x8u

const val DF_NO_DOUBLE_UNDERLINE: UInt = 0x10u

const val DF_NO_STRIKETHRU: UInt = 0x20u

const val DF_BKSP_OK: UInt = 0x40u

const val UNI_GLYPHSETDATA_VERSION_1_0: UInt = 0x10000u

const val MTYPE_FORMAT_MASK: UInt = 0x7u

const val MTYPE_COMPOSE: UInt = 0x1u

const val MTYPE_DIRECT: UInt = 0x2u

const val MTYPE_PAIRED: UInt = 0x4u

const val MTYPE_DOUBLEBYTECHAR_MASK: UInt = 0x18u

const val MTYPE_SINGLE: UInt = 0x8u

const val MTYPE_DOUBLE: UInt = 0x10u

const val MTYPE_PREDEFIN_MASK: UInt = 0xe0u

const val MTYPE_REPLACE: UInt = 0x20u

const val MTYPE_ADD: UInt = 0x40u

const val MTYPE_DISABLE: UInt = 0x80u

const val CC_NOPRECNV: UInt = 0xffffu

const val CC_DEFAULT: UInt = 0x0u

const val CC_CP437: Int = -1

const val CC_CP850: Int = -2

const val CC_CP863: Int = -3

const val CC_BIG5: Int = -10

const val CC_ISC: Int = -11

const val CC_JIS: Int = -12

const val CC_JIS_ANK: Int = -13

const val CC_NS86: Int = -14

const val CC_TCA: Int = -15

const val CC_GB2312: Int = -16

const val CC_SJIS: Int = -17

const val CC_WANSUNG: Int = -18

const val UFF_VERSION_NUMBER: UInt = 0x10001u

const val FONT_DIR_SORTED: UInt = 0x1u

const val FONT_FL_UFM: UInt = 0x1u

const val FONT_FL_IFI: UInt = 0x2u

const val FONT_FL_SOFTFONT: UInt = 0x4u

const val FONT_FL_PERMANENT_SF: UInt = 0x8u

const val FONT_FL_DEVICEFONT: UInt = 0x10u

const val FONT_FL_GLYPHSET_GTT: UInt = 0x20u

const val FONT_FL_GLYPHSET_RLE: UInt = 0x40u

const val FONT_FL_RESERVED: UInt = 0x8000u

const val FG_CANCHANGE: UInt = 0x80u

const val WM_FI_FILENAME: UInt = 0x384u

const val UNKNOWN_PROTOCOL: UInt = 0x0u

const val PROTOCOL_UNKNOWN_TYPE: UInt = 0x0u

const val RAWTCP: UInt = 0x1u

const val PROTOCOL_RAWTCP_TYPE: UInt = 0x1u

const val LPR: UInt = 0x2u

const val PROTOCOL_LPR_TYPE: UInt = 0x2u

const val MAX_PORTNAME_LEN: UInt = 0x40u

const val MAX_NETWORKNAME_LEN: UInt = 0x31u

const val MAX_NETWORKNAME2_LEN: UInt = 0x80u

const val MAX_SNMP_COMMUNITY_STR_LEN: UInt = 0x21u

const val MAX_QUEUENAME_LEN: UInt = 0x21u

const val MAX_IPADDR_STR_LEN: UInt = 0x10u

const val MAX_ADDRESS_STR_LEN: UInt = 0xdu

const val MAX_DEVICEDESCRIPTION_STR_LEN: UInt = 0x101u

const val DPS_NOPERMISSION: UInt = 0x1u

const val DM_ADVANCED: UInt = 0x10u

const val DM_NOPERMISSION: UInt = 0x20u

const val DM_USER_DEFAULT: UInt = 0x40u

const val DM_PROMPT_NON_MODAL: UInt = 0x40000000u

const val DM_INVALIDATE_DRIVER_CACHE: UInt = 0x20000000u

const val DM_RESERVED: UInt = 0x80000000u

const val CDM_CONVERT: UInt = 0x1u

const val CDM_CONVERT351: UInt = 0x2u

const val CDM_DRIVER_DEFAULT: UInt = 0x4u

const val DOCUMENTEVENT_FIRST: UInt = 0x1u

const val DOCUMENTEVENT_CREATEDCPRE: UInt = 0x1u

const val DOCUMENTEVENT_CREATEDCPOST: UInt = 0x2u

const val DOCUMENTEVENT_RESETDCPRE: UInt = 0x3u

const val DOCUMENTEVENT_RESETDCPOST: UInt = 0x4u

const val DOCUMENTEVENT_STARTDOC: UInt = 0x5u

const val DOCUMENTEVENT_STARTDOCPRE: UInt = 0x5u

const val DOCUMENTEVENT_STARTPAGE: UInt = 0x6u

const val DOCUMENTEVENT_ENDPAGE: UInt = 0x7u

const val DOCUMENTEVENT_ENDDOC: UInt = 0x8u

const val DOCUMENTEVENT_ENDDOCPRE: UInt = 0x8u

const val DOCUMENTEVENT_ABORTDOC: UInt = 0x9u

const val DOCUMENTEVENT_DELETEDC: UInt = 0xau

const val DOCUMENTEVENT_ESCAPE: UInt = 0xbu

const val DOCUMENTEVENT_ENDDOCPOST: UInt = 0xcu

const val DOCUMENTEVENT_STARTDOCPOST: UInt = 0xdu

const val DOCUMENTEVENT_QUERYFILTER: UInt = 0xeu

const val DOCUMENTEVENT_XPS_ADDFIXEDDOCUMENTSEQUENCEPRE: UInt = 0x1u

const val DOCUMENTEVENT_XPS_ADDFIXEDDOCUMENTPRE: UInt = 0x2u

const val DOCUMENTEVENT_XPS_ADDFIXEDPAGEEPRE: UInt = 0x3u

const val DOCUMENTEVENT_XPS_ADDFIXEDPAGEPOST: UInt = 0x4u

const val DOCUMENTEVENT_XPS_ADDFIXEDDOCUMENTPOST: UInt = 0x5u

const val DOCUMENTEVENT_XPS_CANCELJOB: UInt = 0x6u

const val DOCUMENTEVENT_XPS_ADDFIXEDDOCUMENTSEQUENCEPRINTTICKETPRE: UInt = 0x7u

const val DOCUMENTEVENT_XPS_ADDFIXEDDOCUMENTPRINTTICKETPRE: UInt = 0x8u

const val DOCUMENTEVENT_XPS_ADDFIXEDPAGEPRINTTICKETPRE: UInt = 0x9u

const val DOCUMENTEVENT_XPS_ADDFIXEDPAGEPRINTTICKETPOST: UInt = 0xau

const val DOCUMENTEVENT_XPS_ADDFIXEDDOCUMENTPRINTTICKETPOST: UInt = 0xbu

const val DOCUMENTEVENT_XPS_ADDFIXEDDOCUMENTSEQUENCEPRINTTICKETPOST: UInt = 0xcu

const val DOCUMENTEVENT_XPS_ADDFIXEDDOCUMENTSEQUENCEPOST: UInt = 0xdu

const val DOCUMENTEVENT_LAST: UInt = 0xfu

const val DOCUMENTEVENT_SPOOLED: UInt = 0x10000u

const val DOCUMENTEVENT_SUCCESS: UInt = 0x1u

const val DOCUMENTEVENT_UNSUPPORTED: UInt = 0x0u

const val DOCUMENTEVENT_FAILURE: Int = -1

const val PRINTER_EVENT_CONFIGURATION_CHANGE: UInt = 0x0u

const val PRINTER_EVENT_ADD_CONNECTION: UInt = 0x1u

const val PRINTER_EVENT_DELETE_CONNECTION: UInt = 0x2u

const val PRINTER_EVENT_INITIALIZE: UInt = 0x3u

const val PRINTER_EVENT_DELETE: UInt = 0x4u

const val PRINTER_EVENT_CACHE_REFRESH: UInt = 0x5u

const val PRINTER_EVENT_CACHE_DELETE: UInt = 0x6u

const val PRINTER_EVENT_ATTRIBUTES_CHANGED: UInt = 0x7u

const val PRINTER_EVENT_CONFIGURATION_UPDATE: UInt = 0x8u

const val PRINTER_EVENT_ADD_CONNECTION_NO_UI: UInt = 0x9u

const val PRINTER_EVENT_DELETE_CONNECTION_NO_UI: UInt = 0xau

const val PRINTER_EVENT_FLAG_NO_UI: UInt = 0x1u

const val DRIVER_EVENT_INITIALIZE: UInt = 0x1u

const val DRIVER_EVENT_DELETE: UInt = 0x2u

const val BORDER_PRINT: UInt = 0x0u

const val NO_BORDER_PRINT: UInt = 0x1u

const val NORMAL_PRINT: UInt = 0x0u

const val REVERSE_PRINT: UInt = 0x1u

const val BOOKLET_PRINT: UInt = 0x2u

const val NO_COLOR_OPTIMIZATION: UInt = 0x0u

const val COLOR_OPTIMIZATION: UInt = 0x1u

const val REVERSE_PAGES_FOR_REVERSE_DUPLEX: UInt = 0x1u

const val DONT_SEND_EXTRA_PAGES_FOR_DUPLEX: UInt = 0x2u

const val RIGHT_THEN_DOWN: UInt = 0x1u

const val DOWN_THEN_RIGHT: UInt = 0x2u

const val LEFT_THEN_DOWN: UInt = 0x4u

const val DOWN_THEN_LEFT: UInt = 0x8u

const val BOOKLET_EDGE_LEFT: UInt = 0x0u

const val BOOKLET_EDGE_RIGHT: UInt = 0x1u

const val QCP_DEVICEPROFILE: UInt = 0x0u

const val QCP_SOURCEPROFILE: UInt = 0x1u

const val QCP_PROFILEMEMORY: UInt = 0x1u

const val QCP_PROFILEDISK: UInt = 0x2u

const val SPLPRINTER_USER_MODE_PRINTER_DRIVER: String = "SPLUserModePrinterDriver"

const val EMF_PP_COLOR_OPTIMIZATION: UInt = 0x1u

const val PRINTER_NOTIFY_STATUS_ENDPOINT: UInt = 0x1u

const val PRINTER_NOTIFY_STATUS_POLL: UInt = 0x2u

const val PRINTER_NOTIFY_STATUS_INFO: UInt = 0x4u

const val ROUTER_UNKNOWN: UInt = 0x0u

const val ROUTER_SUCCESS: UInt = 0x1u

const val ROUTER_STOP_ROUTING: UInt = 0x2u

const val DOC_INFO_INTERNAL_LEVEL: UInt = 0x64u

const val SPLCLIENT_INFO_INTERNAL_LEVEL: UInt = 0x64u

const val FILL_WITH_DEFAULTS: UInt = 0x1u

const val PRINTER_NOTIFY_INFO_DATA_COMPACT: UInt = 0x1u

const val COPYFILE_EVENT_SET_PRINTER_DATAEX: UInt = 0x1u

const val COPYFILE_EVENT_DELETE_PRINTER: UInt = 0x2u

const val COPYFILE_EVENT_ADD_PRINTER_CONNECTION: UInt = 0x3u

const val COPYFILE_EVENT_DELETE_PRINTER_CONNECTION: UInt = 0x4u

const val COPYFILE_EVENT_FILES_CHANGED: UInt = 0x5u

const val COPYFILE_FLAG_CLIENT_SPOOLER: UInt = 0x1u

const val COPYFILE_FLAG_SERVER_SPOOLER: UInt = 0x2u

const val DSPRINT_PUBLISH: UInt = 0x1u

const val DSPRINT_UPDATE: UInt = 0x2u

const val DSPRINT_UNPUBLISH: UInt = 0x4u

const val DSPRINT_REPUBLISH: UInt = 0x8u

const val DSPRINT_PENDING: UInt = 0x80000000u

const val PRINTER_CONTROL_PAUSE: UInt = 0x1u

const val PRINTER_CONTROL_RESUME: UInt = 0x2u

const val PRINTER_CONTROL_PURGE: UInt = 0x3u

const val PRINTER_CONTROL_SET_STATUS: UInt = 0x4u

const val PRINTER_STATUS_PAUSED: UInt = 0x1u

const val PRINTER_STATUS_ERROR: UInt = 0x2u

const val PRINTER_STATUS_PENDING_DELETION: UInt = 0x4u

const val PRINTER_STATUS_PAPER_JAM: UInt = 0x8u

const val PRINTER_STATUS_PAPER_OUT: UInt = 0x10u

const val PRINTER_STATUS_MANUAL_FEED: UInt = 0x20u

const val PRINTER_STATUS_PAPER_PROBLEM: UInt = 0x40u

const val PRINTER_STATUS_OFFLINE: UInt = 0x80u

const val PRINTER_STATUS_IO_ACTIVE: UInt = 0x100u

const val PRINTER_STATUS_BUSY: UInt = 0x200u

const val PRINTER_STATUS_PRINTING: UInt = 0x400u

const val PRINTER_STATUS_OUTPUT_BIN_FULL: UInt = 0x800u

const val PRINTER_STATUS_NOT_AVAILABLE: UInt = 0x1000u

const val PRINTER_STATUS_WAITING: UInt = 0x2000u

const val PRINTER_STATUS_PROCESSING: UInt = 0x4000u

const val PRINTER_STATUS_INITIALIZING: UInt = 0x8000u

const val PRINTER_STATUS_WARMING_UP: UInt = 0x10000u

const val PRINTER_STATUS_TONER_LOW: UInt = 0x20000u

const val PRINTER_STATUS_NO_TONER: UInt = 0x40000u

const val PRINTER_STATUS_PAGE_PUNT: UInt = 0x80000u

const val PRINTER_STATUS_USER_INTERVENTION: UInt = 0x100000u

const val PRINTER_STATUS_OUT_OF_MEMORY: UInt = 0x200000u

const val PRINTER_STATUS_DOOR_OPEN: UInt = 0x400000u

const val PRINTER_STATUS_SERVER_UNKNOWN: UInt = 0x800000u

const val PRINTER_STATUS_POWER_SAVE: UInt = 0x1000000u

const val PRINTER_STATUS_SERVER_OFFLINE: UInt = 0x2000000u

const val PRINTER_STATUS_DRIVER_UPDATE_NEEDED: UInt = 0x4000000u

const val PRINTER_ATTRIBUTE_QUEUED: UInt = 0x1u

const val PRINTER_ATTRIBUTE_DIRECT: UInt = 0x2u

const val PRINTER_ATTRIBUTE_DEFAULT: UInt = 0x4u

const val PRINTER_ATTRIBUTE_SHARED: UInt = 0x8u

const val PRINTER_ATTRIBUTE_NETWORK: UInt = 0x10u

const val PRINTER_ATTRIBUTE_HIDDEN: UInt = 0x20u

const val PRINTER_ATTRIBUTE_LOCAL: UInt = 0x40u

const val PRINTER_ATTRIBUTE_ENABLE_DEVQ: UInt = 0x80u

const val PRINTER_ATTRIBUTE_KEEPPRINTEDJOBS: UInt = 0x100u

const val PRINTER_ATTRIBUTE_DO_COMPLETE_FIRST: UInt = 0x200u

const val PRINTER_ATTRIBUTE_WORK_OFFLINE: UInt = 0x400u

const val PRINTER_ATTRIBUTE_ENABLE_BIDI: UInt = 0x800u

const val PRINTER_ATTRIBUTE_RAW_ONLY: UInt = 0x1000u

const val PRINTER_ATTRIBUTE_PUBLISHED: UInt = 0x2000u

const val PRINTER_ATTRIBUTE_FAX: UInt = 0x4000u

const val PRINTER_ATTRIBUTE_TS: UInt = 0x8000u

const val PRINTER_ATTRIBUTE_PUSHED_USER: UInt = 0x20000u

const val PRINTER_ATTRIBUTE_PUSHED_MACHINE: UInt = 0x40000u

const val PRINTER_ATTRIBUTE_MACHINE: UInt = 0x80000u

const val PRINTER_ATTRIBUTE_FRIENDLY_NAME: UInt = 0x100000u

const val PRINTER_ATTRIBUTE_TS_GENERIC_DRIVER: UInt = 0x200000u

const val PRINTER_ATTRIBUTE_PER_USER: UInt = 0x400000u

const val PRINTER_ATTRIBUTE_ENTERPRISE_CLOUD: UInt = 0x800000u

const val NO_PRIORITY: UInt = 0x0u

const val MAX_PRIORITY: UInt = 0x63u

const val MIN_PRIORITY: UInt = 0x1u

const val DEF_PRIORITY: UInt = 0x1u

const val JOB_CONTROL_PAUSE: UInt = 0x1u

const val JOB_CONTROL_RESUME: UInt = 0x2u

const val JOB_CONTROL_CANCEL: UInt = 0x3u

const val JOB_CONTROL_RESTART: UInt = 0x4u

const val JOB_CONTROL_DELETE: UInt = 0x5u

const val JOB_CONTROL_SENT_TO_PRINTER: UInt = 0x6u

const val JOB_CONTROL_LAST_PAGE_EJECTED: UInt = 0x7u

const val JOB_CONTROL_RETAIN: UInt = 0x8u

const val JOB_CONTROL_RELEASE: UInt = 0x9u

const val JOB_CONTROL_SEND_TOAST: UInt = 0xau

const val JOB_CONTROL_PENDING_ON_DEVICE: UInt = 0xbu

const val JOB_STATUS_PAUSED: UInt = 0x1u

const val JOB_STATUS_ERROR: UInt = 0x2u

const val JOB_STATUS_DELETING: UInt = 0x4u

const val JOB_STATUS_SPOOLING: UInt = 0x8u

const val JOB_STATUS_PRINTING: UInt = 0x10u

const val JOB_STATUS_OFFLINE: UInt = 0x20u

const val JOB_STATUS_PAPEROUT: UInt = 0x40u

const val JOB_STATUS_PRINTED: UInt = 0x80u

const val JOB_STATUS_DELETED: UInt = 0x100u

const val JOB_STATUS_BLOCKED_DEVQ: UInt = 0x200u

const val JOB_STATUS_USER_INTERVENTION: UInt = 0x400u

const val JOB_STATUS_RESTART: UInt = 0x800u

const val JOB_STATUS_COMPLETE: UInt = 0x1000u

const val JOB_STATUS_RETAINED: UInt = 0x2000u

const val JOB_STATUS_RENDERING_LOCALLY: UInt = 0x4000u

const val JOB_POSITION_UNSPECIFIED: UInt = 0x0u

const val PRINTER_DRIVER_PACKAGE_AWARE: UInt = 0x1u

const val PRINTER_DRIVER_XPS: UInt = 0x2u

const val PRINTER_DRIVER_SANDBOX_ENABLED: UInt = 0x4u

const val PRINTER_DRIVER_CLASS: UInt = 0x8u

const val PRINTER_DRIVER_DERIVED: UInt = 0x10u

const val PRINTER_DRIVER_NOT_SHAREABLE: UInt = 0x20u

const val PRINTER_DRIVER_CATEGORY_FAX: UInt = 0x40u

const val PRINTER_DRIVER_CATEGORY_FILE: UInt = 0x80u

const val PRINTER_DRIVER_CATEGORY_VIRTUAL: UInt = 0x100u

const val PRINTER_DRIVER_CATEGORY_SERVICE: UInt = 0x200u

const val PRINTER_DRIVER_SOFT_RESET_REQUIRED: UInt = 0x400u

const val PRINTER_DRIVER_SANDBOX_DISABLED: UInt = 0x800u

const val PRINTER_DRIVER_CATEGORY_3D: UInt = 0x1000u

const val PRINTER_DRIVER_CATEGORY_CLOUD: UInt = 0x2000u

const val DRIVER_KERNELMODE: UInt = 0x1u

const val DRIVER_USERMODE: UInt = 0x2u

const val DPD_DELETE_UNUSED_FILES: UInt = 0x1u

const val DPD_DELETE_SPECIFIC_VERSION: UInt = 0x2u

const val DPD_DELETE_ALL_FILES: UInt = 0x4u

const val APD_STRICT_UPGRADE: UInt = 0x1u

const val APD_STRICT_DOWNGRADE: UInt = 0x2u

const val APD_COPY_ALL_FILES: UInt = 0x4u

const val APD_COPY_NEW_FILES: UInt = 0x8u

const val APD_COPY_FROM_DIRECTORY: UInt = 0x10u

const val STRING_NONE: UInt = 0x1u

const val STRING_MUIDLL: UInt = 0x2u

const val STRING_LANGPAIR: UInt = 0x4u

const val MAX_FORM_KEYWORD_LENGTH: UInt = 0x40u

const val DI_CHANNEL: UInt = 0x1u

const val DI_READ_SPOOL_JOB: UInt = 0x3u

const val DI_MEMORYMAP_WRITE: UInt = 0x1u

const val FORM_USER: UInt = 0x0u

const val FORM_BUILTIN: UInt = 0x1u

const val FORM_PRINTER: UInt = 0x2u

const val PPCAPS_RIGHT_THEN_DOWN: UInt = 0x1u

const val PPCAPS_DOWN_THEN_RIGHT: UInt = 0x2u

const val PPCAPS_LEFT_THEN_DOWN: UInt = 0x4u

const val PPCAPS_DOWN_THEN_LEFT: UInt = 0x8u

const val PPCAPS_BORDER_PRINT: UInt = 0x1u

const val PPCAPS_BOOKLET_EDGE: UInt = 0x1u

const val PPCAPS_REVERSE_PAGES_FOR_REVERSE_DUPLEX: UInt = 0x1u

const val PPCAPS_DONT_SEND_EXTRA_PAGES_FOR_DUPLEX: UInt = 0x2u

const val PPCAPS_SQUARE_SCALING: UInt = 0x1u

const val PORT_TYPE_WRITE: UInt = 0x1u

const val PORT_TYPE_READ: UInt = 0x2u

const val PORT_TYPE_REDIRECTED: UInt = 0x4u

const val PORT_TYPE_NET_ATTACHED: UInt = 0x8u

const val PORT_STATUS_TYPE_ERROR: UInt = 0x1u

const val PORT_STATUS_TYPE_WARNING: UInt = 0x2u

const val PORT_STATUS_TYPE_INFO: UInt = 0x3u

const val PORT_STATUS_OFFLINE: UInt = 0x1u

const val PORT_STATUS_PAPER_JAM: UInt = 0x2u

const val PORT_STATUS_PAPER_OUT: UInt = 0x3u

const val PORT_STATUS_OUTPUT_BIN_FULL: UInt = 0x4u

const val PORT_STATUS_PAPER_PROBLEM: UInt = 0x5u

const val PORT_STATUS_NO_TONER: UInt = 0x6u

const val PORT_STATUS_DOOR_OPEN: UInt = 0x7u

const val PORT_STATUS_USER_INTERVENTION: UInt = 0x8u

const val PORT_STATUS_OUT_OF_MEMORY: UInt = 0x9u

const val PORT_STATUS_TONER_LOW: UInt = 0xau

const val PORT_STATUS_WARMING_UP: UInt = 0xbu

const val PORT_STATUS_POWER_SAVE: UInt = 0xcu

const val PRINTER_ENUM_DEFAULT: UInt = 0x1u

const val PRINTER_ENUM_LOCAL: UInt = 0x2u

const val PRINTER_ENUM_CONNECTIONS: UInt = 0x4u

const val PRINTER_ENUM_FAVORITE: UInt = 0x4u

const val PRINTER_ENUM_NAME: UInt = 0x8u

const val PRINTER_ENUM_REMOTE: UInt = 0x10u

const val PRINTER_ENUM_SHARED: UInt = 0x20u

const val PRINTER_ENUM_NETWORK: UInt = 0x40u

const val PRINTER_ENUM_EXPAND: UInt = 0x4000u

const val PRINTER_ENUM_CONTAINER: UInt = 0x8000u

const val PRINTER_ENUM_ICONMASK: UInt = 0xff0000u

const val PRINTER_ENUM_ICON1: UInt = 0x10000u

const val PRINTER_ENUM_ICON2: UInt = 0x20000u

const val PRINTER_ENUM_ICON3: UInt = 0x40000u

const val PRINTER_ENUM_ICON4: UInt = 0x80000u

const val PRINTER_ENUM_ICON5: UInt = 0x100000u

const val PRINTER_ENUM_ICON6: UInt = 0x200000u

const val PRINTER_ENUM_ICON7: UInt = 0x400000u

const val PRINTER_ENUM_ICON8: UInt = 0x800000u

const val PRINTER_ENUM_HIDE: UInt = 0x1000000u

const val PRINTER_ENUM_CATEGORY_ALL: UInt = 0x2000000u

const val PRINTER_ENUM_CATEGORY_3D: UInt = 0x4000000u

const val SPOOL_FILE_PERSISTENT: UInt = 0x1u

const val SPOOL_FILE_TEMPORARY: UInt = 0x2u

const val PRINTER_NOTIFY_TYPE: UInt = 0x0u

const val JOB_NOTIFY_TYPE: UInt = 0x1u

const val SERVER_NOTIFY_TYPE: UInt = 0x2u

const val PRINTER_NOTIFY_FIELD_SERVER_NAME: UInt = 0x0u

const val PRINTER_NOTIFY_FIELD_PRINTER_NAME: UInt = 0x1u

const val PRINTER_NOTIFY_FIELD_SHARE_NAME: UInt = 0x2u

const val PRINTER_NOTIFY_FIELD_PORT_NAME: UInt = 0x3u

const val PRINTER_NOTIFY_FIELD_DRIVER_NAME: UInt = 0x4u

const val PRINTER_NOTIFY_FIELD_COMMENT: UInt = 0x5u

const val PRINTER_NOTIFY_FIELD_LOCATION: UInt = 0x6u

const val PRINTER_NOTIFY_FIELD_DEVMODE: UInt = 0x7u

const val PRINTER_NOTIFY_FIELD_SEPFILE: UInt = 0x8u

const val PRINTER_NOTIFY_FIELD_PRINT_PROCESSOR: UInt = 0x9u

const val PRINTER_NOTIFY_FIELD_PARAMETERS: UInt = 0xau

const val PRINTER_NOTIFY_FIELD_DATATYPE: UInt = 0xbu

const val PRINTER_NOTIFY_FIELD_SECURITY_DESCRIPTOR: UInt = 0xcu

const val PRINTER_NOTIFY_FIELD_ATTRIBUTES: UInt = 0xdu

const val PRINTER_NOTIFY_FIELD_PRIORITY: UInt = 0xeu

const val PRINTER_NOTIFY_FIELD_DEFAULT_PRIORITY: UInt = 0xfu

const val PRINTER_NOTIFY_FIELD_START_TIME: UInt = 0x10u

const val PRINTER_NOTIFY_FIELD_UNTIL_TIME: UInt = 0x11u

const val PRINTER_NOTIFY_FIELD_STATUS: UInt = 0x12u

const val PRINTER_NOTIFY_FIELD_STATUS_STRING: UInt = 0x13u

const val PRINTER_NOTIFY_FIELD_CJOBS: UInt = 0x14u

const val PRINTER_NOTIFY_FIELD_AVERAGE_PPM: UInt = 0x15u

const val PRINTER_NOTIFY_FIELD_TOTAL_PAGES: UInt = 0x16u

const val PRINTER_NOTIFY_FIELD_PAGES_PRINTED: UInt = 0x17u

const val PRINTER_NOTIFY_FIELD_TOTAL_BYTES: UInt = 0x18u

const val PRINTER_NOTIFY_FIELD_BYTES_PRINTED: UInt = 0x19u

const val PRINTER_NOTIFY_FIELD_OBJECT_GUID: UInt = 0x1au

const val PRINTER_NOTIFY_FIELD_FRIENDLY_NAME: UInt = 0x1bu

const val PRINTER_NOTIFY_FIELD_BRANCH_OFFICE_PRINTING: UInt = 0x1cu

const val JOB_NOTIFY_FIELD_PRINTER_NAME: UInt = 0x0u

const val JOB_NOTIFY_FIELD_MACHINE_NAME: UInt = 0x1u

const val JOB_NOTIFY_FIELD_PORT_NAME: UInt = 0x2u

const val JOB_NOTIFY_FIELD_USER_NAME: UInt = 0x3u

const val JOB_NOTIFY_FIELD_NOTIFY_NAME: UInt = 0x4u

const val JOB_NOTIFY_FIELD_DATATYPE: UInt = 0x5u

const val JOB_NOTIFY_FIELD_PRINT_PROCESSOR: UInt = 0x6u

const val JOB_NOTIFY_FIELD_PARAMETERS: UInt = 0x7u

const val JOB_NOTIFY_FIELD_DRIVER_NAME: UInt = 0x8u

const val JOB_NOTIFY_FIELD_DEVMODE: UInt = 0x9u

const val JOB_NOTIFY_FIELD_STATUS: UInt = 0xau

const val JOB_NOTIFY_FIELD_STATUS_STRING: UInt = 0xbu

const val JOB_NOTIFY_FIELD_SECURITY_DESCRIPTOR: UInt = 0xcu

const val JOB_NOTIFY_FIELD_DOCUMENT: UInt = 0xdu

const val JOB_NOTIFY_FIELD_PRIORITY: UInt = 0xeu

const val JOB_NOTIFY_FIELD_POSITION: UInt = 0xfu

const val JOB_NOTIFY_FIELD_SUBMITTED: UInt = 0x10u

const val JOB_NOTIFY_FIELD_START_TIME: UInt = 0x11u

const val JOB_NOTIFY_FIELD_UNTIL_TIME: UInt = 0x12u

const val JOB_NOTIFY_FIELD_TIME: UInt = 0x13u

const val JOB_NOTIFY_FIELD_TOTAL_PAGES: UInt = 0x14u

const val JOB_NOTIFY_FIELD_PAGES_PRINTED: UInt = 0x15u

const val JOB_NOTIFY_FIELD_TOTAL_BYTES: UInt = 0x16u

const val JOB_NOTIFY_FIELD_BYTES_PRINTED: UInt = 0x17u

const val JOB_NOTIFY_FIELD_REMOTE_JOB_ID: UInt = 0x18u

const val SERVER_NOTIFY_FIELD_PRINT_DRIVER_ISOLATION_GROUP: UInt = 0x0u

const val PRINTER_NOTIFY_CATEGORY_ALL: UInt = 0x1000u

const val PRINTER_NOTIFY_CATEGORY_3D: UInt = 0x2000u

const val PRINTER_NOTIFY_OPTIONS_REFRESH: UInt = 0x1u

const val PRINTER_NOTIFY_INFO_DISCARDED: UInt = 0x1u

const val BIDI_ACTION_ENUM_SCHEMA: String = "EnumSchema"

const val BIDI_ACTION_GET: String = "Get"

const val BIDI_ACTION_SET: String = "Set"

const val BIDI_ACTION_GET_ALL: String = "GetAll"

const val BIDI_ACTION_GET_WITH_ARGUMENT: String = "GetWithArgument"

const val BIDI_ACCESS_ADMINISTRATOR: UInt = 0x1u

const val BIDI_ACCESS_USER: UInt = 0x2u

const val ERROR_BIDI_STATUS_OK: UInt = 0x0u

const val ERROR_BIDI_ERROR_BASE: UInt = 0x32c8u

const val ERROR_BIDI_STATUS_WARNING: UInt = 0x32c9u

const val ERROR_BIDI_SCHEMA_READ_ONLY: UInt = 0x32cau

const val ERROR_BIDI_SERVER_OFFLINE: UInt = 0x32cbu

const val ERROR_BIDI_DEVICE_OFFLINE: UInt = 0x32ccu

const val ERROR_BIDI_SCHEMA_NOT_SUPPORTED: UInt = 0x32cdu

const val ERROR_BIDI_SET_DIFFERENT_TYPE: UInt = 0x32ceu

const val ERROR_BIDI_SET_MULTIPLE_SCHEMAPATH: UInt = 0x32cfu

const val ERROR_BIDI_SET_INVALID_SCHEMAPATH: UInt = 0x32d0u

const val ERROR_BIDI_SET_UNKNOWN_FAILURE: UInt = 0x32d1u

const val ERROR_BIDI_SCHEMA_WRITE_ONLY: UInt = 0x32d2u

const val ERROR_BIDI_GET_REQUIRES_ARGUMENT: UInt = 0x32d3u

const val ERROR_BIDI_GET_ARGUMENT_NOT_SUPPORTED: UInt = 0x32d4u

const val ERROR_BIDI_GET_MISSING_ARGUMENT: UInt = 0x32d5u

const val ERROR_BIDI_DEVICE_CONFIG_UNCHANGED: UInt = 0x32d6u

const val ERROR_BIDI_NO_LOCALIZED_RESOURCES: UInt = 0x32d7u

const val ERROR_BIDI_NO_BIDI_SCHEMA_EXTENSIONS: UInt = 0x32d8u

const val ERROR_BIDI_UNSUPPORTED_CLIENT_LANGUAGE: UInt = 0x32d9u

const val ERROR_BIDI_UNSUPPORTED_RESOURCE_FORMAT: UInt = 0x32dau

const val PRINTER_CHANGE_ADD_PRINTER: UInt = 0x1u

const val PRINTER_CHANGE_SET_PRINTER: UInt = 0x2u

const val PRINTER_CHANGE_DELETE_PRINTER: UInt = 0x4u

const val PRINTER_CHANGE_FAILED_CONNECTION_PRINTER: UInt = 0x8u

const val PRINTER_CHANGE_PRINTER: UInt = 0xffu

const val PRINTER_CHANGE_ADD_JOB: UInt = 0x100u

const val PRINTER_CHANGE_SET_JOB: UInt = 0x200u

const val PRINTER_CHANGE_DELETE_JOB: UInt = 0x400u

const val PRINTER_CHANGE_WRITE_JOB: UInt = 0x800u

const val PRINTER_CHANGE_JOB: UInt = 0xff00u

const val PRINTER_CHANGE_ADD_FORM: UInt = 0x10000u

const val PRINTER_CHANGE_SET_FORM: UInt = 0x20000u

const val PRINTER_CHANGE_DELETE_FORM: UInt = 0x40000u

const val PRINTER_CHANGE_FORM: UInt = 0x70000u

const val PRINTER_CHANGE_ADD_PORT: UInt = 0x100000u

const val PRINTER_CHANGE_CONFIGURE_PORT: UInt = 0x200000u

const val PRINTER_CHANGE_DELETE_PORT: UInt = 0x400000u

const val PRINTER_CHANGE_PORT: UInt = 0x700000u

const val PRINTER_CHANGE_ADD_PRINT_PROCESSOR: UInt = 0x1000000u

const val PRINTER_CHANGE_DELETE_PRINT_PROCESSOR: UInt = 0x4000000u

const val PRINTER_CHANGE_PRINT_PROCESSOR: UInt = 0x7000000u

const val PRINTER_CHANGE_SERVER: UInt = 0x8000000u

const val PRINTER_CHANGE_ADD_PRINTER_DRIVER: UInt = 0x10000000u

const val PRINTER_CHANGE_SET_PRINTER_DRIVER: UInt = 0x20000000u

const val PRINTER_CHANGE_DELETE_PRINTER_DRIVER: UInt = 0x40000000u

const val PRINTER_CHANGE_PRINTER_DRIVER: UInt = 0x70000000u

const val PRINTER_CHANGE_TIMEOUT: UInt = 0x80000000u

const val PRINTER_CHANGE_ALL: UInt = 0x7f77ffffu

const val PRINTER_ERROR_INFORMATION: UInt = 0x80000000u

const val PRINTER_ERROR_WARNING: UInt = 0x40000000u

const val PRINTER_ERROR_SEVERE: UInt = 0x20000000u

const val PRINTER_ERROR_OUTOFPAPER: UInt = 0x1u

const val PRINTER_ERROR_JAM: UInt = 0x2u

const val PRINTER_ERROR_OUTOFTONER: UInt = 0x4u

const val SPLREG_DEFAULT_SPOOL_DIRECTORY: String = "DefaultSpoolDirectory"

const val SPLREG_PORT_THREAD_PRIORITY_DEFAULT: String = "PortThreadPriorityDefault"

const val SPLREG_PORT_THREAD_PRIORITY: String = "PortThreadPriority"

const val SPLREG_SCHEDULER_THREAD_PRIORITY_DEFAULT: String = "SchedulerThreadPriorityDefault"

const val SPLREG_SCHEDULER_THREAD_PRIORITY: String = "SchedulerThreadPriority"

const val SPLREG_BEEP_ENABLED: String = "BeepEnabled"

const val SPLREG_NET_POPUP: String = "NetPopup"

const val SPLREG_RETRY_POPUP: String = "RetryPopup"

const val SPLREG_NET_POPUP_TO_COMPUTER: String = "NetPopupToComputer"

const val SPLREG_EVENT_LOG: String = "EventLog"

const val SPLREG_MAJOR_VERSION: String = "MajorVersion"

const val SPLREG_MINOR_VERSION: String = "MinorVersion"

const val SPLREG_ARCHITECTURE: String = "Architecture"

const val SPLREG_OS_VERSION: String = "OSVersion"

const val SPLREG_OS_VERSIONEX: String = "OSVersionEx"

const val SPLREG_DS_PRESENT: String = "DsPresent"

const val SPLREG_DS_PRESENT_FOR_USER: String = "DsPresentForUser"

const val SPLREG_REMOTE_FAX: String = "RemoteFax"

const val SPLREG_RESTART_JOB_ON_POOL_ERROR: String = "RestartJobOnPoolError"

const val SPLREG_RESTART_JOB_ON_POOL_ENABLED: String = "RestartJobOnPoolEnabled"

const val SPLREG_DNS_MACHINE_NAME: String = "DNSMachineName"

const val SPLREG_ALLOW_USER_MANAGEFORMS: String = "AllowUserManageForms"

const val SPLREG_WEBSHAREMGMT: String = "WebShareMgmt"

const val SPLREG_PRINT_DRIVER_ISOLATION_GROUPS: String = "PrintDriverIsolationGroups"

const val SPLREG_PRINT_DRIVER_ISOLATION_TIME_BEFORE_RECYCLE: String = "PrintDriverIsolationTimeBeforeRecycle"

const val SPLREG_PRINT_DRIVER_ISOLATION_MAX_OBJECTS_BEFORE_RECYCLE: String = "PrintDriverIsolationMaxobjsBeforeRecycle"

const val SPLREG_PRINT_DRIVER_ISOLATION_IDLE_TIMEOUT: String = "PrintDriverIsolationIdleTimeout"

const val SPLREG_PRINT_DRIVER_ISOLATION_EXECUTION_POLICY: String = "PrintDriverIsolationExecutionPolicy"

const val SPLREG_PRINT_DRIVER_ISOLATION_OVERRIDE_POLICY: String = "PrintDriverIsolationOverrideCompat"

const val SPLREG_PRINT_QUEUE_V4_DRIVER_DIRECTORY: String = "PrintQueueV4DriverDirectory"

const val JOB_ACCESS_ADMINISTER: UInt = 0x10u

const val JOB_ACCESS_READ: UInt = 0x20u

const val SPLDS_SPOOLER_KEY: String = "DsSpooler"

const val SPLDS_DRIVER_KEY: String = "DsDriver"

const val SPLDS_USER_KEY: String = "DsUser"

const val SPLDS_ASSET_NUMBER: String = "assetNumber"

const val SPLDS_BYTES_PER_MINUTE: String = "bytesPerMinute"

const val SPLDS_DESCRIPTION: String = "description"

const val SPLDS_DRIVER_NAME: String = "driverName"

const val SPLDS_DRIVER_VERSION: String = "driverVersion"

const val SPLDS_LOCATION: String = "location"

const val SPLDS_PORT_NAME: String = "portName"

const val SPLDS_PRINT_ATTRIBUTES: String = "printAttributes"

const val SPLDS_PRINT_BIN_NAMES: String = "printBinNames"

const val SPLDS_PRINT_COLLATE: String = "printCollate"

const val SPLDS_PRINT_COLOR: String = "printColor"

const val SPLDS_PRINT_DUPLEX_SUPPORTED: String = "printDuplexSupported"

const val SPLDS_PRINT_END_TIME: String = "printEndTime"

const val SPLDS_PRINTER_CLASS: String = "printQueue"

const val SPLDS_PRINTER_NAME: String = "printerName"

const val SPLDS_PRINT_KEEP_PRINTED_JOBS: String = "printKeepPrintedJobs"

const val SPLDS_PRINT_LANGUAGE: String = "printLanguage"

const val SPLDS_PRINT_MAC_ADDRESS: String = "printMACAddress"

const val SPLDS_PRINT_MAX_X_EXTENT: String = "printMaxXExtent"

const val SPLDS_PRINT_MAX_Y_EXTENT: String = "printMaxYExtent"

const val SPLDS_PRINT_MAX_RESOLUTION_SUPPORTED: String = "printMaxResolutionSupported"

const val SPLDS_PRINT_MEDIA_READY: String = "printMediaReady"

const val SPLDS_PRINT_MEDIA_SUPPORTED: String = "printMediaSupported"

const val SPLDS_PRINT_MEMORY: String = "printMemory"

const val SPLDS_PRINT_MIN_X_EXTENT: String = "printMinXExtent"

const val SPLDS_PRINT_MIN_Y_EXTENT: String = "printMinYExtent"

const val SPLDS_PRINT_NETWORK_ADDRESS: String = "printNetworkAddress"

const val SPLDS_PRINT_NOTIFY: String = "printNotify"

const val SPLDS_PRINT_NUMBER_UP: String = "printNumberUp"

const val SPLDS_PRINT_ORIENTATIONS_SUPPORTED: String = "printOrientationsSupported"

const val SPLDS_PRINT_OWNER: String = "printOwner"

const val SPLDS_PRINT_PAGES_PER_MINUTE: String = "printPagesPerMinute"

const val SPLDS_PRINT_RATE: String = "printRate"

const val SPLDS_PRINT_RATE_UNIT: String = "printRateUnit"

const val SPLDS_PRINT_SEPARATOR_FILE: String = "printSeparatorFile"

const val SPLDS_PRINT_SHARE_NAME: String = "printShareName"

const val SPLDS_PRINT_SPOOLING: String = "printSpooling"

const val SPLDS_PRINT_STAPLING_SUPPORTED: String = "printStaplingSupported"

const val SPLDS_PRINT_START_TIME: String = "printStartTime"

const val SPLDS_PRINT_STATUS: String = "printStatus"

const val SPLDS_PRIORITY: String = "priority"

const val SPLDS_SERVER_NAME: String = "serverName"

const val SPLDS_SHORT_SERVER_NAME: String = "shortServerName"

const val SPLDS_UNC_NAME: String = "uNCName"

const val SPLDS_URL: String = "url"

const val SPLDS_FLAGS: String = "flags"

const val SPLDS_VERSION_NUMBER: String = "versionNumber"

const val SPLDS_PRINT_IPP_COMPRESSION_SUPPORTED: String = "ippCompressionSupported"

const val SPLDS_PRINTER_NAME_ALIASES: String = "printerNameAliases"

const val SPLDS_PRINTER_LOCATIONS: String = "printerLocations"

const val SPLDS_PRINTER_MODEL: String = "printerModel"

const val PRINTER_CONNECTION_MISMATCH: UInt = 0x20u

const val PRINTER_CONNECTION_NO_UI: UInt = 0x40u

const val IPDFP_COPY_ALL_FILES: UInt = 0x1u

const val UPDP_SILENT_UPLOAD: UInt = 0x1u

const val UPDP_UPLOAD_ALWAYS: UInt = 0x2u

const val UPDP_CHECK_DRIVERSTORE: UInt = 0x4u

const val MS_PRINT_JOB_OUTPUT_FILE: String = "MsPrintJobOutputFile"

const val DISPID_PRINTSCHEMA_ELEMENT: UInt = 0x2710u

const val DISPID_PRINTSCHEMA_ELEMENT_XMLNODE: UInt = 0x2711u

const val DISPID_PRINTSCHEMA_ELEMENT_NAME: UInt = 0x2712u

const val DISPID_PRINTSCHEMA_ELEMENT_NAMESPACEURI: UInt = 0x2713u

const val DISPID_PRINTSCHEMA_DISPLAYABLEELEMENT: UInt = 0x2774u

const val DISPID_PRINTSCHEMA_DISPLAYABLEELEMENT_DISPLAYNAME: UInt = 0x2775u

const val DISPID_PRINTSCHEMA_OPTION: UInt = 0x27d8u

const val DISPID_PRINTSCHEMA_OPTION_SELECTED: UInt = 0x27d9u

const val DISPID_PRINTSCHEMA_OPTION_CONSTRAINED: UInt = 0x27dau

const val DISPID_PRINTSCHEMA_OPTION_GETPROPERTYVALUE: UInt = 0x27dbu

const val DISPID_PRINTSCHEMA_PAGEMEDIASIZEOPTION: UInt = 0x283cu

const val DISPID_PRINTSCHEMA_PAGEMEDIASIZEOPTION_WIDTH: UInt = 0x283du

const val DISPID_PRINTSCHEMA_PAGEMEDIASIZEOPTION_HEIGHT: UInt = 0x283eu

const val DISPID_PRINTSCHEMA_NUPOPTION: UInt = 0x28a0u

const val DISPID_PRINTSCHEMA_NUPOPTION_PAGESPERSHEET: UInt = 0x28a1u

const val DISPID_PRINTSCHEMA_OPTIONCOLLECTION: UInt = 0x2904u

const val DISPID_PRINTSCHEMA_OPTIONCOLLECTION_COUNT: UInt = 0x2905u

const val DISPID_PRINTSCHEMA_OPTIONCOLLECTION_GETAT: UInt = 0x2906u

const val DISPID_PRINTSCHEMA_FEATURE: UInt = 0x2968u

const val DISPID_PRINTSCHEMA_FEATURE_SELECTEDOPTION: UInt = 0x2969u

const val DISPID_PRINTSCHEMA_FEATURE_SELECTIONTYPE: UInt = 0x296au

const val DISPID_PRINTSCHEMA_FEATURE_GETOPTION: UInt = 0x296bu

const val DISPID_PRINTSCHEMA_FEATURE_DISPLAYUI: UInt = 0x296cu

const val DISPID_PRINTSCHEMA_PAGEIMAGEABLESIZE: UInt = 0x29ccu

const val DISPID_PRINTSCHEMA_PAGEIMAGEABLESIZE_IMAGEABLE_WIDTH: UInt = 0x29cdu

const val DISPID_PRINTSCHEMA_PAGEIMAGEABLESIZE_IMAGEABLE_HEIGHT: UInt = 0x29ceu

const val DISPID_PRINTSCHEMA_PAGEIMAGEABLESIZE_ORIGIN_WIDTH: UInt = 0x29cfu

const val DISPID_PRINTSCHEMA_PAGEIMAGEABLESIZE_ORIGIN_HEIGHT: UInt = 0x29d0u

const val DISPID_PRINTSCHEMA_PAGEIMAGEABLESIZE_EXTENT_WIDTH: UInt = 0x29d1u

const val DISPID_PRINTSCHEMA_PAGEIMAGEABLESIZE_EXTENT_HEIGHT: UInt = 0x29d2u

const val DISPID_PRINTSCHEMA_CAPABILITIES: UInt = 0x2a30u

const val DISPID_PRINTSCHEMA_CAPABILITIES_GETFEATURE_KEYNAME: UInt = 0x2a31u

const val DISPID_PRINTSCHEMA_CAPABILITIES_GETFEATURE: UInt = 0x2a32u

const val DISPID_PRINTSCHEMA_CAPABILITIES_PAGEIMAGEABLESIZE: UInt = 0x2a33u

const val DISPID_PRINTSCHEMA_CAPABILITIES_JOBCOPIESMINVALUE: UInt = 0x2a34u

const val DISPID_PRINTSCHEMA_CAPABILITIES_JOBCOPIESMAXVALUE: UInt = 0x2a35u

const val DISPID_PRINTSCHEMA_CAPABILITIES_GETSELECTEDOPTION: UInt = 0x2a36u

const val DISPID_PRINTSCHEMA_CAPABILITIES_GETOPTIONS: UInt = 0x2a37u

const val DISPID_PRINTSCHEMA_CAPABILITIES_GETPARAMETERDEFINITION: UInt = 0x2a38u

const val DISPID_PRINTSCHEMA_ASYNCOPERATION: UInt = 0x2a94u

const val DISPID_PRINTSCHEMA_ASYNCOPERATION_START: UInt = 0x2a95u

const val DISPID_PRINTSCHEMA_ASYNCOPERATION_CANCEL: UInt = 0x2a96u

const val DISPID_PRINTSCHEMA_TICKET: UInt = 0x2af8u

const val DISPID_PRINTSCHEMA_TICKET_GETFEATURE_KEYNAME: UInt = 0x2af9u

const val DISPID_PRINTSCHEMA_TICKET_GETFEATURE: UInt = 0x2afau

const val DISPID_PRINTSCHEMA_TICKET_VALIDATEASYNC: UInt = 0x2afbu

const val DISPID_PRINTSCHEMA_TICKET_COMMITASYNC: UInt = 0x2afcu

const val DISPID_PRINTSCHEMA_TICKET_NOTIFYXMLCHANGED: UInt = 0x2afdu

const val DISPID_PRINTSCHEMA_TICKET_GETCAPABILITIES: UInt = 0x2afeu

const val DISPID_PRINTSCHEMA_TICKET_JOBCOPIESALLDOCUMENTS: UInt = 0x2affu

const val DISPID_PRINTSCHEMA_TICKET_GETPARAMETERINITIALIZER: UInt = 0x2b00u

const val DISPID_PRINTSCHEMA_ASYNCOPERATIONEVENT: UInt = 0x2b5cu

const val DISPID_PRINTSCHEMA_ASYNCOPERATIONEVENT_COMPLETED: UInt = 0x2b5du

const val DISPID_PRINTERSCRIPTABLESEQUENTIALSTREAM: UInt = 0x2bc0u

const val DISPID_PRINTERSCRIPTABLESEQUENTIALSTREAM_READ: UInt = 0x2bc1u

const val DISPID_PRINTERSCRIPTABLESEQUENTIALSTREAM_WRITE: UInt = 0x2bc2u

const val DISPID_PRINTERSCRIPTABLESTREAM: UInt = 0x2c24u

const val DISPID_PRINTERSCRIPTABLESTREAM_COMMIT: UInt = 0x2c25u

const val DISPID_PRINTERSCRIPTABLESTREAM_SEEK: UInt = 0x2c26u

const val DISPID_PRINTERSCRIPTABLESTREAM_SETSIZE: UInt = 0x2c27u

const val DISPID_PRINTERPROPERTYBAG: UInt = 0x2c88u

const val DISPID_PRINTERPROPERTYBAG_GETBOOL: UInt = 0x2c89u

const val DISPID_PRINTERPROPERTYBAG_SETBOOL: UInt = 0x2c8au

const val DISPID_PRINTERPROPERTYBAG_GETINT32: UInt = 0x2c8bu

const val DISPID_PRINTERPROPERTYBAG_SETINT32: UInt = 0x2c8cu

const val DISPID_PRINTERPROPERTYBAG_GETSTRING: UInt = 0x2c8du

const val DISPID_PRINTERPROPERTYBAG_SETSTRING: UInt = 0x2c8eu

const val DISPID_PRINTERPROPERTYBAG_GETBYTES: UInt = 0x2c8fu

const val DISPID_PRINTERPROPERTYBAG_SETBYTES: UInt = 0x2c90u

const val DISPID_PRINTERPROPERTYBAG_GETREADSTREAM: UInt = 0x2c91u

const val DISPID_PRINTERPROPERTYBAG_GETWRITESTREAM: UInt = 0x2c92u

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_GETSTREAMASXML: UInt = 0x2c93u

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG: UInt = 0x2cecu

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_GETBOOL: UInt = 0x2cedu

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_SETBOOL: UInt = 0x2ceeu

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_GETINT32: UInt = 0x2cefu

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_SETINT32: UInt = 0x2cf0u

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_GETSTRING: UInt = 0x2cf1u

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_SETSTRING: UInt = 0x2cf2u

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_GETBYTES: UInt = 0x2cf3u

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_SETBYTES: UInt = 0x2cf4u

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_GETREADSTREAM: UInt = 0x2cf5u

const val DISPID_PRINTERSCRIPTABLEPROPERTYBAG_GETWRITESTREAM: UInt = 0x2cf6u

const val DISPID_PRINTERQUEUE: UInt = 0x2d50u

const val DISPID_PRINTERQUEUE_HANDLE: UInt = 0x2d51u

const val DISPID_PRINTERQUEUE_NAME: UInt = 0x2d52u

const val DISPID_PRINTERQUEUE_SENDBIDIQUERY: UInt = 0x2d53u

const val DISPID_PRINTERQUEUE_GETPROPERTIES: UInt = 0x2d54u

const val DISPID_PRINTERQUEUE_SENDBIDISETREQUESTASYNC: UInt = 0x2d55u

const val DISPID_PRINTERQUEUE_GETPRINTERQUEUEVIEW: UInt = 0x2d56u

const val DISPID_PRINTERQUEUEEVENT: UInt = 0x2db4u

const val DISPID_PRINTERQUEUEEVENT_ONBIDIRESPONSERECEIVED: UInt = 0x2db5u

const val DISPID_PRINTEREXTENSION_CONTEXT: UInt = 0x2e18u

const val DISPID_PRINTEREXTENSION_CONTEXT_PRINTERQUEUE: UInt = 0x2e19u

const val DISPID_PRINTEREXTENSION_CONTEXT_PRINTSCHEMATICKET: UInt = 0x2e1au

const val DISPID_PRINTEREXTENSION_CONTEXT_DRIVERPROPERTIES: UInt = 0x2e1bu

const val DISPID_PRINTEREXTENSION_CONTEXT_USERPROPERTIES: UInt = 0x2e1cu

const val DISPID_PRINTEREXTENSION_REQUEST: UInt = 0x2e7cu

const val DISPID_PRINTEREXTENSION_REQUEST_CANCEL: UInt = 0x2e7du

const val DISPID_PRINTEREXTENSION_REQUEST_COMPLETE: UInt = 0x2e7eu

const val DISPID_PRINTEREXTENSION_EVENTARGS: UInt = 0x2ee0u

const val DISPID_PRINTEREXTENSION_EVENTARGS_BIDINOTIFICATION: UInt = 0x2ee1u

const val DISPID_PRINTEREXTENSION_EVENTARGS_REASONID: UInt = 0x2ee2u

const val DISPID_PRINTEREXTENSION_EVENTARGS_REQUEST: UInt = 0x2ee3u

const val DISPID_PRINTEREXTENSION_EVENTARGS_SOURCEAPPLICATION: UInt = 0x2ee4u

const val DISPID_PRINTEREXTENSION_EVENTARGS_DETAILEDREASONID: UInt = 0x2ee5u

const val DISPID_PRINTEREXTENSION_EVENTARGS_WINDOWMODAL: UInt = 0x2ee6u

const val DISPID_PRINTEREXTENSION_EVENTARGS_WINDOWPARENT: UInt = 0x2ee7u

const val DISPID_PRINTEREXTENSION_CONTEXTCOLLECTION: UInt = 0x2f44u

const val DISPID_PRINTEREXTENSION_CONTEXTCOLLECTION_COUNT: UInt = 0x2f45u

const val DISPID_PRINTEREXTENSION_CONTEXTCOLLECTION_GETAT: UInt = 0x2f46u

const val DISPID_PRINTEREXTENSION_EVENT: UInt = 0x2fa8u

const val DISPID_PRINTEREXTENSION_EVENT_ONDRIVEREVENT: UInt = 0x2fa9u

const val DISPID_PRINTEREXTENSION_EVENT_ONPRINTERQUEUESENUMERATED: UInt = 0x2faau

const val DISPID_PRINTERSCRIPTCONTEXT: UInt = 0x300cu

const val DISPID_PRINTERSCRIPTCONTEXT_DRIVERPROPERTIES: UInt = 0x300du

const val DISPID_PRINTERSCRIPTCONTEXT_QUEUEPROPERTIES: UInt = 0x300eu

const val DISPID_PRINTERSCRIPTCONTEXT_USERPROPERTIES: UInt = 0x300fu

const val DISPID_PRINTSCHEMA_PARAMETERINITIALIZER: UInt = 0x3070u

const val DISPID_PRINTSCHEMA_PARAMETERINITIALIZER_VALUE: UInt = 0x3071u

const val DISPID_PRINTSCHEMA_PARAMETERDEFINITION: UInt = 0x30d4u

const val DISPID_PRINTSCHEMA_PARAMETERDEFINITION_USERINPUTREQUIRED: UInt = 0x30d5u

const val DISPID_PRINTSCHEMA_PARAMETERDEFINITION_UNITTYPE: UInt = 0x30d6u

const val DISPID_PRINTSCHEMA_PARAMETERDEFINITION_DATATYPE: UInt = 0x30d7u

const val DISPID_PRINTSCHEMA_PARAMETERDEFINITION_RANGEMIN: UInt = 0x30d8u

const val DISPID_PRINTSCHEMA_PARAMETERDEFINITION_RANGEMAX: UInt = 0x30d9u

const val DISPID_PRINTJOBCOLLECTION: UInt = 0x3138u

const val DISPID_PRINTJOBCOLLECTION_COUNT: UInt = 0x3139u

const val DISPID_PRINTJOBCOLLECTION_GETAT: UInt = 0x313au

const val DISPID_PRINTERQUEUEVIEW: UInt = 0x319cu

const val DISPID_PRINTERQUEUEVIEW_SETVIEWRANGE: UInt = 0x319du

const val DISPID_PRINTERQUEUEVIEW_EVENT: UInt = 0x3200u

const val DISPID_PRINTERQUEUEVIEW_EVENT_ONCHANGED: UInt = 0x3201u

val NOTIFICATION_RELEASE: CValue<GUID> get() = guidOf(0xba9a5027u, 0xa70eu, 0x4ae7u, 0x9b7deb3e06ad4157uL)

val PRINT_APP_BIDI_NOTIFY_CHANNEL: CValue<GUID> get() = guidOf(0x2abad223u, 0xb994u, 0x4acau, 0x82fc4571b1b585acuL)

val PRINT_PORT_MONITOR_NOTIFY_CHANNEL: CValue<GUID> get() = guidOf(0x25df3b0eu, 0x74a9u, 0x47f5u, 0x80ce79b4b1eb5c58uL)

val GUID_DEVINTERFACE_USBPRINT: CValue<GUID> get() = guidOf(0x28d78fadu, 0x5a12u, 0x11d1u, 0xae5b0000f803a8c2uL)

val GUID_DEVINTERFACE_IPPUSB_PRINT: CValue<GUID> get() = guidOf(0xf2f40381u, 0xf46du, 0x4e51u, 0xbce762de6cf2d098uL)

val CLSID_XPSRASTERIZER_FACTORY: CValue<GUID> get() = guidOf(0x503e79bfu, 0x1d09u, 0x4764u, 0x9d721eb0c65967c6uL)

fun CommonPropertySheetUIA(hWndOwner: CPointer<*>?, pfnPropSheetUI: CPointer<*>?, lParam: Long, pResult: CPointer<*>?): Int = proc(procs, 0, "COMPSTUI.dll", "CommonPropertySheetUIA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hWndOwner), address(pfnPropSheetUI), lParam, address(pResult))

fun CommonPropertySheetUIA(hWndOwner: CValuesRef<*>?, pfnPropSheetUI: CValuesRef<*>?, lParam: Long, pResult: CValuesRef<*>?): Int = memScoped { CommonPropertySheetUIA(hWndOwner?.getPointer(this), pfnPropSheetUI?.getPointer(this), lParam, pResult?.getPointer(this)) }

fun CommonPropertySheetUIW(hWndOwner: CPointer<*>?, pfnPropSheetUI: CPointer<*>?, lParam: Long, pResult: CPointer<*>?): Int = proc(procs, 1, "COMPSTUI.dll", "CommonPropertySheetUIW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hWndOwner), address(pfnPropSheetUI), lParam, address(pResult))

fun CommonPropertySheetUIW(hWndOwner: CValuesRef<*>?, pfnPropSheetUI: CValuesRef<*>?, lParam: Long, pResult: CValuesRef<*>?): Int = memScoped { CommonPropertySheetUIW(hWndOwner?.getPointer(this), pfnPropSheetUI?.getPointer(this), lParam, pResult?.getPointer(this)) }

fun GetCPSUIUserData(hDlg: CPointer<*>?): ULong = proc(procs, 2, "COMPSTUI.dll", "GetCPSUIUserData").toCPointer<CFunction<(Long) -> Long>>()!!(address(hDlg)).toULong()

fun GetCPSUIUserData(hDlg: CValuesRef<*>?): ULong = memScoped { GetCPSUIUserData(hDlg?.getPointer(this)) }

fun SetCPSUIUserData(hDlg: CPointer<*>?, CPSUIUserData: ULong): Int = proc(procs, 3, "COMPSTUI.dll", "SetCPSUIUserData").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hDlg), CPSUIUserData.toLong())

fun SetCPSUIUserData(hDlg: CValuesRef<*>?, CPSUIUserData: ULong): Int = memScoped { SetCPSUIUserData(hDlg?.getPointer(this), CPSUIUserData) }

fun EnumPrintersA(Flags: UInt, Name: CPointer<*>?, Level: UInt, pPrinterEnum: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 4, "winspool.drv", "EnumPrintersA").toCPointer<CFunction<(Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(Name), Level.toInt(), address(pPrinterEnum), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumPrintersA(Flags: UInt, Name: CValuesRef<*>?, Level: UInt, pPrinterEnum: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumPrintersA(Flags, Name?.getPointer(this), Level, pPrinterEnum?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun EnumPrintersW(Flags: UInt, Name: CPointer<*>?, Level: UInt, pPrinterEnum: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 5, "winspool.drv", "EnumPrintersW").toCPointer<CFunction<(Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(Flags.toInt(), address(Name), Level.toInt(), address(pPrinterEnum), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumPrintersW(Flags: UInt, Name: CValuesRef<*>?, Level: UInt, pPrinterEnum: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumPrintersW(Flags, Name?.getPointer(this), Level, pPrinterEnum?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun GetSpoolFileHandle(hPrinter: CValue<PRINTER_HANDLE>): COpaquePointer? = memScoped { proc(procs, 6, "winspool.drv", "GetSpoolFileHandle").toCPointer<CFunction<(Long) -> Long>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>())).toCPointer<COpaque>() }

fun CommitSpoolData(hPrinter: CValue<PRINTER_HANDLE>, hSpoolFile: CPointer<*>?, cbCommit: UInt): COpaquePointer? = memScoped { proc(procs, 7, "winspool.drv", "CommitSpoolData").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(hSpoolFile), cbCommit.toInt()).toCPointer<COpaque>() }

fun CommitSpoolData(hPrinter: CValue<PRINTER_HANDLE>, hSpoolFile: CValuesRef<*>?, cbCommit: UInt): COpaquePointer? = memScoped { CommitSpoolData(hPrinter, hSpoolFile?.getPointer(this), cbCommit) }

fun CloseSpoolFileHandle(hPrinter: CValue<PRINTER_HANDLE>, hSpoolFile: CPointer<*>?): Int = memScoped { proc(procs, 8, "winspool.drv", "CloseSpoolFileHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(hSpoolFile)) }

fun CloseSpoolFileHandle(hPrinter: CValue<PRINTER_HANDLE>, hSpoolFile: CValuesRef<*>?): Int = memScoped { CloseSpoolFileHandle(hPrinter, hSpoolFile?.getPointer(this)) }

fun OpenPrinterA(pPrinterName: CPointer<*>?, phPrinter: CPointer<*>?, pDefault: CPointer<*>?): Int = proc(procs, 9, "winspool.drv", "OpenPrinterA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pPrinterName), address(phPrinter), address(pDefault))

fun OpenPrinterA(pPrinterName: CValuesRef<*>?, phPrinter: CValuesRef<*>?, pDefault: CValuesRef<*>?): Int = memScoped { OpenPrinterA(pPrinterName?.getPointer(this), phPrinter?.getPointer(this), pDefault?.getPointer(this)) }

fun OpenPrinterW(pPrinterName: CPointer<*>?, phPrinter: CPointer<*>?, pDefault: CPointer<*>?): Int = proc(procs, 10, "winspool.drv", "OpenPrinterW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pPrinterName), address(phPrinter), address(pDefault))

fun OpenPrinterW(pPrinterName: CValuesRef<*>?, phPrinter: CValuesRef<*>?, pDefault: CValuesRef<*>?): Int = memScoped { OpenPrinterW(pPrinterName?.getPointer(this), phPrinter?.getPointer(this), pDefault?.getPointer(this)) }

fun ResetPrinterA(hPrinter: CValue<PRINTER_HANDLE>, pDefault: CPointer<*>?): Int = memScoped { proc(procs, 11, "winspool.drv", "ResetPrinterA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pDefault)) }

fun ResetPrinterA(hPrinter: CValue<PRINTER_HANDLE>, pDefault: CValuesRef<*>?): Int = memScoped { ResetPrinterA(hPrinter, pDefault?.getPointer(this)) }

fun ResetPrinterW(hPrinter: CValue<PRINTER_HANDLE>, pDefault: CPointer<*>?): Int = memScoped { proc(procs, 12, "winspool.drv", "ResetPrinterW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pDefault)) }

fun ResetPrinterW(hPrinter: CValue<PRINTER_HANDLE>, pDefault: CValuesRef<*>?): Int = memScoped { ResetPrinterW(hPrinter, pDefault?.getPointer(this)) }

fun SetJobA(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, Level: UInt, pJob: CPointer<*>?, Command: UInt): Int = memScoped { proc(procs, 13, "winspool.drv", "SetJobA").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt(), Level.toInt(), address(pJob), Command.toInt()) }

fun SetJobA(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, Level: UInt, pJob: CValuesRef<*>?, Command: UInt): Int = memScoped { SetJobA(hPrinter, JobId, Level, pJob?.getPointer(this), Command) }

fun SetJobW(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, Level: UInt, pJob: CPointer<*>?, Command: UInt): Int = memScoped { proc(procs, 14, "winspool.drv", "SetJobW").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt(), Level.toInt(), address(pJob), Command.toInt()) }

fun SetJobW(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, Level: UInt, pJob: CValuesRef<*>?, Command: UInt): Int = memScoped { SetJobW(hPrinter, JobId, Level, pJob?.getPointer(this), Command) }

fun GetJobA(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, Level: UInt, pJob: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 15, "winspool.drv", "GetJobA").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt(), Level.toInt(), address(pJob), cbBuf.toInt(), address(pcbNeeded)) }

fun GetJobA(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, Level: UInt, pJob: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetJobA(hPrinter, JobId, Level, pJob?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun GetJobW(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, Level: UInt, pJob: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 16, "winspool.drv", "GetJobW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt(), Level.toInt(), address(pJob), cbBuf.toInt(), address(pcbNeeded)) }

fun GetJobW(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, Level: UInt, pJob: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetJobW(hPrinter, JobId, Level, pJob?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun EnumJobsA(hPrinter: CValue<PRINTER_HANDLE>, FirstJob: UInt, NoJobs: UInt, Level: UInt, pJob: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = memScoped { proc(procs, 17, "winspool.drv", "EnumJobsA").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), FirstJob.toInt(), NoJobs.toInt(), Level.toInt(), address(pJob), cbBuf.toInt(), address(pcbNeeded), address(pcReturned)) }

fun EnumJobsA(hPrinter: CValue<PRINTER_HANDLE>, FirstJob: UInt, NoJobs: UInt, Level: UInt, pJob: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumJobsA(hPrinter, FirstJob, NoJobs, Level, pJob?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun EnumJobsW(hPrinter: CValue<PRINTER_HANDLE>, FirstJob: UInt, NoJobs: UInt, Level: UInt, pJob: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = memScoped { proc(procs, 18, "winspool.drv", "EnumJobsW").toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), FirstJob.toInt(), NoJobs.toInt(), Level.toInt(), address(pJob), cbBuf.toInt(), address(pcbNeeded), address(pcReturned)) }

fun EnumJobsW(hPrinter: CValue<PRINTER_HANDLE>, FirstJob: UInt, NoJobs: UInt, Level: UInt, pJob: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumJobsW(hPrinter, FirstJob, NoJobs, Level, pJob?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun DeletePrinter(hPrinter: CValue<PRINTER_HANDLE>): Int = memScoped { proc(procs, 19, "winspool.drv", "DeletePrinter").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>())) }

fun SetPrinterA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pPrinter: CPointer<*>?, Command: UInt): Int = memScoped { proc(procs, 20, "winspool.drv", "SetPrinterA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pPrinter), Command.toInt()) }

fun SetPrinterA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pPrinter: CValuesRef<*>?, Command: UInt): Int = memScoped { SetPrinterA(hPrinter, Level, pPrinter?.getPointer(this), Command) }

fun SetPrinterW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pPrinter: CPointer<*>?, Command: UInt): Int = memScoped { proc(procs, 21, "winspool.drv", "SetPrinterW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pPrinter), Command.toInt()) }

fun SetPrinterW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pPrinter: CValuesRef<*>?, Command: UInt): Int = memScoped { SetPrinterW(hPrinter, Level, pPrinter?.getPointer(this), Command) }

fun GetPrinterA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pPrinter: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 22, "winspool.drv", "GetPrinterA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pPrinter), cbBuf.toInt(), address(pcbNeeded)) }

fun GetPrinterA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pPrinter: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetPrinterA(hPrinter, Level, pPrinter?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun GetPrinterW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pPrinter: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 23, "winspool.drv", "GetPrinterW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pPrinter), cbBuf.toInt(), address(pcbNeeded)) }

fun GetPrinterW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pPrinter: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetPrinterW(hPrinter, Level, pPrinter?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun AddPrinterDriverA(pName: CPointer<*>?, Level: UInt, pDriverInfo: CPointer<*>?): Int = proc(procs, 24, "winspool.drv", "AddPrinterDriverA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pName), Level.toInt(), address(pDriverInfo))

fun AddPrinterDriverA(pName: CValuesRef<*>?, Level: UInt, pDriverInfo: CValuesRef<*>?): Int = memScoped { AddPrinterDriverA(pName?.getPointer(this), Level, pDriverInfo?.getPointer(this)) }

fun AddPrinterDriverW(pName: CPointer<*>?, Level: UInt, pDriverInfo: CPointer<*>?): Int = proc(procs, 25, "winspool.drv", "AddPrinterDriverW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pName), Level.toInt(), address(pDriverInfo))

fun AddPrinterDriverW(pName: CValuesRef<*>?, Level: UInt, pDriverInfo: CValuesRef<*>?): Int = memScoped { AddPrinterDriverW(pName?.getPointer(this), Level, pDriverInfo?.getPointer(this)) }

fun AddPrinterDriverExA(pName: CPointer<*>?, Level: UInt, lpbDriverInfo: CPointer<*>?, dwFileCopyFlags: UInt): Int = proc(procs, 26, "winspool.drv", "AddPrinterDriverExA").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pName), Level.toInt(), address(lpbDriverInfo), dwFileCopyFlags.toInt())

fun AddPrinterDriverExA(pName: CValuesRef<*>?, Level: UInt, lpbDriverInfo: CValuesRef<*>?, dwFileCopyFlags: UInt): Int = memScoped { AddPrinterDriverExA(pName?.getPointer(this), Level, lpbDriverInfo?.getPointer(this), dwFileCopyFlags) }

fun AddPrinterDriverExW(pName: CPointer<*>?, Level: UInt, lpbDriverInfo: CPointer<*>?, dwFileCopyFlags: UInt): Int = proc(procs, 27, "winspool.drv", "AddPrinterDriverExW").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(pName), Level.toInt(), address(lpbDriverInfo), dwFileCopyFlags.toInt())

fun AddPrinterDriverExW(pName: CValuesRef<*>?, Level: UInt, lpbDriverInfo: CValuesRef<*>?, dwFileCopyFlags: UInt): Int = memScoped { AddPrinterDriverExW(pName?.getPointer(this), Level, lpbDriverInfo?.getPointer(this), dwFileCopyFlags) }

fun EnumPrinterDriversA(pName: CPointer<*>?, pEnvironment: CPointer<*>?, Level: UInt, pDriverInfo: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 28, "winspool.drv", "EnumPrinterDriversA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), Level.toInt(), address(pDriverInfo), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumPrinterDriversA(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, Level: UInt, pDriverInfo: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumPrinterDriversA(pName?.getPointer(this), pEnvironment?.getPointer(this), Level, pDriverInfo?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun EnumPrinterDriversW(pName: CPointer<*>?, pEnvironment: CPointer<*>?, Level: UInt, pDriverInfo: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 29, "winspool.drv", "EnumPrinterDriversW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), Level.toInt(), address(pDriverInfo), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumPrinterDriversW(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, Level: UInt, pDriverInfo: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumPrinterDriversW(pName?.getPointer(this), pEnvironment?.getPointer(this), Level, pDriverInfo?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun GetPrinterDriverA(hPrinter: CValue<PRINTER_HANDLE>, pEnvironment: CPointer<*>?, Level: UInt, pDriverInfo: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 30, "winspool.drv", "GetPrinterDriverA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pEnvironment), Level.toInt(), address(pDriverInfo), cbBuf.toInt(), address(pcbNeeded)) }

fun GetPrinterDriverA(hPrinter: CValue<PRINTER_HANDLE>, pEnvironment: CValuesRef<*>?, Level: UInt, pDriverInfo: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetPrinterDriverA(hPrinter, pEnvironment?.getPointer(this), Level, pDriverInfo?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun GetPrinterDriverW(hPrinter: CValue<PRINTER_HANDLE>, pEnvironment: CPointer<*>?, Level: UInt, pDriverInfo: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 31, "winspool.drv", "GetPrinterDriverW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pEnvironment), Level.toInt(), address(pDriverInfo), cbBuf.toInt(), address(pcbNeeded)) }

fun GetPrinterDriverW(hPrinter: CValue<PRINTER_HANDLE>, pEnvironment: CValuesRef<*>?, Level: UInt, pDriverInfo: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetPrinterDriverW(hPrinter, pEnvironment?.getPointer(this), Level, pDriverInfo?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun GetPrinterDriverDirectoryA(pName: CPointer<*>?, pEnvironment: CPointer<*>?, Level: UInt, pDriverDirectory: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = proc(procs, 32, "winspool.drv", "GetPrinterDriverDirectoryA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pName), address(pEnvironment), Level.toInt(), address(pDriverDirectory), cbBuf.toInt(), address(pcbNeeded))

fun GetPrinterDriverDirectoryA(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, Level: UInt, pDriverDirectory: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetPrinterDriverDirectoryA(pName?.getPointer(this), pEnvironment?.getPointer(this), Level, pDriverDirectory?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun GetPrinterDriverDirectoryW(pName: CPointer<*>?, pEnvironment: CPointer<*>?, Level: UInt, pDriverDirectory: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = proc(procs, 33, "winspool.drv", "GetPrinterDriverDirectoryW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pName), address(pEnvironment), Level.toInt(), address(pDriverDirectory), cbBuf.toInt(), address(pcbNeeded))

fun GetPrinterDriverDirectoryW(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, Level: UInt, pDriverDirectory: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetPrinterDriverDirectoryW(pName?.getPointer(this), pEnvironment?.getPointer(this), Level, pDriverDirectory?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun DeletePrinterDriverA(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pDriverName: CPointer<*>?): Int = proc(procs, 34, "winspool.drv", "DeletePrinterDriverA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), address(pDriverName))

fun DeletePrinterDriverA(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pDriverName: CValuesRef<*>?): Int = memScoped { DeletePrinterDriverA(pName?.getPointer(this), pEnvironment?.getPointer(this), pDriverName?.getPointer(this)) }

fun DeletePrinterDriverW(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pDriverName: CPointer<*>?): Int = proc(procs, 35, "winspool.drv", "DeletePrinterDriverW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), address(pDriverName))

fun DeletePrinterDriverW(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pDriverName: CValuesRef<*>?): Int = memScoped { DeletePrinterDriverW(pName?.getPointer(this), pEnvironment?.getPointer(this), pDriverName?.getPointer(this)) }

fun DeletePrinterDriverExA(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pDriverName: CPointer<*>?, dwDeleteFlag: UInt, dwVersionFlag: UInt): Int = proc(procs, 36, "winspool.drv", "DeletePrinterDriverExA").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(pName), address(pEnvironment), address(pDriverName), dwDeleteFlag.toInt(), dwVersionFlag.toInt())

fun DeletePrinterDriverExA(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pDriverName: CValuesRef<*>?, dwDeleteFlag: UInt, dwVersionFlag: UInt): Int = memScoped { DeletePrinterDriverExA(pName?.getPointer(this), pEnvironment?.getPointer(this), pDriverName?.getPointer(this), dwDeleteFlag, dwVersionFlag) }

fun DeletePrinterDriverExW(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pDriverName: CPointer<*>?, dwDeleteFlag: UInt, dwVersionFlag: UInt): Int = proc(procs, 37, "winspool.drv", "DeletePrinterDriverExW").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(pName), address(pEnvironment), address(pDriverName), dwDeleteFlag.toInt(), dwVersionFlag.toInt())

fun DeletePrinterDriverExW(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pDriverName: CValuesRef<*>?, dwDeleteFlag: UInt, dwVersionFlag: UInt): Int = memScoped { DeletePrinterDriverExW(pName?.getPointer(this), pEnvironment?.getPointer(this), pDriverName?.getPointer(this), dwDeleteFlag, dwVersionFlag) }

fun AddPrintProcessorA(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pPathName: CPointer<*>?, pPrintProcessorName: CPointer<*>?): Int = proc(procs, 38, "winspool.drv", "AddPrintProcessorA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), address(pPathName), address(pPrintProcessorName))

fun AddPrintProcessorA(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pPathName: CValuesRef<*>?, pPrintProcessorName: CValuesRef<*>?): Int = memScoped { AddPrintProcessorA(pName?.getPointer(this), pEnvironment?.getPointer(this), pPathName?.getPointer(this), pPrintProcessorName?.getPointer(this)) }

fun AddPrintProcessorW(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pPathName: CPointer<*>?, pPrintProcessorName: CPointer<*>?): Int = proc(procs, 39, "winspool.drv", "AddPrintProcessorW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), address(pPathName), address(pPrintProcessorName))

fun AddPrintProcessorW(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pPathName: CValuesRef<*>?, pPrintProcessorName: CValuesRef<*>?): Int = memScoped { AddPrintProcessorW(pName?.getPointer(this), pEnvironment?.getPointer(this), pPathName?.getPointer(this), pPrintProcessorName?.getPointer(this)) }

fun EnumPrintProcessorsA(pName: CPointer<*>?, pEnvironment: CPointer<*>?, Level: UInt, pPrintProcessorInfo: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 40, "winspool.drv", "EnumPrintProcessorsA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), Level.toInt(), address(pPrintProcessorInfo), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumPrintProcessorsA(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, Level: UInt, pPrintProcessorInfo: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumPrintProcessorsA(pName?.getPointer(this), pEnvironment?.getPointer(this), Level, pPrintProcessorInfo?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun EnumPrintProcessorsW(pName: CPointer<*>?, pEnvironment: CPointer<*>?, Level: UInt, pPrintProcessorInfo: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 41, "winspool.drv", "EnumPrintProcessorsW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), Level.toInt(), address(pPrintProcessorInfo), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumPrintProcessorsW(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, Level: UInt, pPrintProcessorInfo: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumPrintProcessorsW(pName?.getPointer(this), pEnvironment?.getPointer(this), Level, pPrintProcessorInfo?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun GetPrintProcessorDirectoryA(pName: CPointer<*>?, pEnvironment: CPointer<*>?, Level: UInt, pPrintProcessorInfo: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = proc(procs, 42, "winspool.drv", "GetPrintProcessorDirectoryA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pName), address(pEnvironment), Level.toInt(), address(pPrintProcessorInfo), cbBuf.toInt(), address(pcbNeeded))

fun GetPrintProcessorDirectoryA(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, Level: UInt, pPrintProcessorInfo: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetPrintProcessorDirectoryA(pName?.getPointer(this), pEnvironment?.getPointer(this), Level, pPrintProcessorInfo?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun GetPrintProcessorDirectoryW(pName: CPointer<*>?, pEnvironment: CPointer<*>?, Level: UInt, pPrintProcessorInfo: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = proc(procs, 43, "winspool.drv", "GetPrintProcessorDirectoryW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(pName), address(pEnvironment), Level.toInt(), address(pPrintProcessorInfo), cbBuf.toInt(), address(pcbNeeded))

fun GetPrintProcessorDirectoryW(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, Level: UInt, pPrintProcessorInfo: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetPrintProcessorDirectoryW(pName?.getPointer(this), pEnvironment?.getPointer(this), Level, pPrintProcessorInfo?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun EnumPrintProcessorDatatypesA(pName: CPointer<*>?, pPrintProcessorName: CPointer<*>?, Level: UInt, pDatatypes: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 44, "winspool.drv", "EnumPrintProcessorDatatypesA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pName), address(pPrintProcessorName), Level.toInt(), address(pDatatypes), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumPrintProcessorDatatypesA(pName: CValuesRef<*>?, pPrintProcessorName: CValuesRef<*>?, Level: UInt, pDatatypes: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumPrintProcessorDatatypesA(pName?.getPointer(this), pPrintProcessorName?.getPointer(this), Level, pDatatypes?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun EnumPrintProcessorDatatypesW(pName: CPointer<*>?, pPrintProcessorName: CPointer<*>?, Level: UInt, pDatatypes: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 45, "winspool.drv", "EnumPrintProcessorDatatypesW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pName), address(pPrintProcessorName), Level.toInt(), address(pDatatypes), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumPrintProcessorDatatypesW(pName: CValuesRef<*>?, pPrintProcessorName: CValuesRef<*>?, Level: UInt, pDatatypes: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumPrintProcessorDatatypesW(pName?.getPointer(this), pPrintProcessorName?.getPointer(this), Level, pDatatypes?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun DeletePrintProcessorA(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pPrintProcessorName: CPointer<*>?): Int = proc(procs, 46, "winspool.drv", "DeletePrintProcessorA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), address(pPrintProcessorName))

fun DeletePrintProcessorA(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pPrintProcessorName: CValuesRef<*>?): Int = memScoped { DeletePrintProcessorA(pName?.getPointer(this), pEnvironment?.getPointer(this), pPrintProcessorName?.getPointer(this)) }

fun DeletePrintProcessorW(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pPrintProcessorName: CPointer<*>?): Int = proc(procs, 47, "winspool.drv", "DeletePrintProcessorW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), address(pPrintProcessorName))

fun DeletePrintProcessorW(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pPrintProcessorName: CValuesRef<*>?): Int = memScoped { DeletePrintProcessorW(pName?.getPointer(this), pEnvironment?.getPointer(this), pPrintProcessorName?.getPointer(this)) }

fun StartDocPrinterA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pDocInfo: CPointer<*>?): UInt = memScoped { proc(procs, 48, "winspool.drv", "StartDocPrinterA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pDocInfo)).toUInt() }

fun StartDocPrinterA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pDocInfo: CValuesRef<*>?): UInt = memScoped { StartDocPrinterA(hPrinter, Level, pDocInfo?.getPointer(this)) }

fun StartDocPrinterW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pDocInfo: CPointer<*>?): UInt = memScoped { proc(procs, 49, "winspool.drv", "StartDocPrinterW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pDocInfo)).toUInt() }

fun StartDocPrinterW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pDocInfo: CValuesRef<*>?): UInt = memScoped { StartDocPrinterW(hPrinter, Level, pDocInfo?.getPointer(this)) }

fun StartPagePrinter(hPrinter: CValue<PRINTER_HANDLE>): Int = memScoped { proc(procs, 50, "winspool.drv", "StartPagePrinter").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>())) }

fun WritePrinter(hPrinter: CValue<PRINTER_HANDLE>, pBuf: CPointer<*>?, cbBuf: UInt, pcWritten: CPointer<*>?): Int = memScoped { proc(procs, 51, "winspool.drv", "WritePrinter").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pBuf), cbBuf.toInt(), address(pcWritten)) }

fun WritePrinter(hPrinter: CValue<PRINTER_HANDLE>, pBuf: CValuesRef<*>?, cbBuf: UInt, pcWritten: CValuesRef<*>?): Int = memScoped { WritePrinter(hPrinter, pBuf?.getPointer(this), cbBuf, pcWritten?.getPointer(this)) }

fun FlushPrinter(hPrinter: CValue<PRINTER_HANDLE>, pBuf: CPointer<*>?, cbBuf: UInt, pcWritten: CPointer<*>?, cSleep: UInt): Int = memScoped { proc(procs, 52, "winspool.drv", "FlushPrinter").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pBuf), cbBuf.toInt(), address(pcWritten), cSleep.toInt()) }

fun FlushPrinter(hPrinter: CValue<PRINTER_HANDLE>, pBuf: CValuesRef<*>?, cbBuf: UInt, pcWritten: CValuesRef<*>?, cSleep: UInt): Int = memScoped { FlushPrinter(hPrinter, pBuf?.getPointer(this), cbBuf, pcWritten?.getPointer(this), cSleep) }

fun EndPagePrinter(hPrinter: CValue<PRINTER_HANDLE>): Int = memScoped { proc(procs, 53, "winspool.drv", "EndPagePrinter").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>())) }

fun AbortPrinter(hPrinter: CValue<PRINTER_HANDLE>): Int = memScoped { proc(procs, 54, "winspool.drv", "AbortPrinter").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>())) }

fun ReadPrinter(hPrinter: CValue<PRINTER_HANDLE>, pBuf: CPointer<*>?, cbBuf: UInt, pNoBytesRead: CPointer<*>?): Int = memScoped { proc(procs, 55, "winspool.drv", "ReadPrinter").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pBuf), cbBuf.toInt(), address(pNoBytesRead)) }

fun ReadPrinter(hPrinter: CValue<PRINTER_HANDLE>, pBuf: CValuesRef<*>?, cbBuf: UInt, pNoBytesRead: CValuesRef<*>?): Int = memScoped { ReadPrinter(hPrinter, pBuf?.getPointer(this), cbBuf, pNoBytesRead?.getPointer(this)) }

fun EndDocPrinter(hPrinter: CValue<PRINTER_HANDLE>): Int = memScoped { proc(procs, 56, "winspool.drv", "EndDocPrinter").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>())) }

fun AddJobA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pData: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 57, "winspool.drv", "AddJobA").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pData), cbBuf.toInt(), address(pcbNeeded)) }

fun AddJobA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pData: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { AddJobA(hPrinter, Level, pData?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun AddJobW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pData: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 58, "winspool.drv", "AddJobW").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pData), cbBuf.toInt(), address(pcbNeeded)) }

fun AddJobW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pData: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { AddJobW(hPrinter, Level, pData?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun ScheduleJob(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt): Int = memScoped { proc(procs, 59, "winspool.drv", "ScheduleJob").toCPointer<CFunction<(Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt()) }

fun PrinterProperties(hWnd: CPointer<*>?, hPrinter: CValue<PRINTER_HANDLE>): Int = memScoped { proc(procs, 60, "winspool.drv", "PrinterProperties").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hWnd), byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>())) }

fun PrinterProperties(hWnd: CValuesRef<*>?, hPrinter: CValue<PRINTER_HANDLE>): Int = memScoped { PrinterProperties(hWnd?.getPointer(this), hPrinter) }

fun DocumentPropertiesA(hWnd: CPointer<*>?, hPrinter: CValue<PRINTER_HANDLE>, pDeviceName: CPointer<*>?, pDevModeOutput: CPointer<*>?, pDevModeInput: CPointer<*>?, fMode: UInt): Int = memScoped { proc(procs, 61, "winspool.drv", "DocumentPropertiesA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hWnd), byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pDeviceName), address(pDevModeOutput), address(pDevModeInput), fMode.toInt()) }

fun DocumentPropertiesA(hWnd: CValuesRef<*>?, hPrinter: CValue<PRINTER_HANDLE>, pDeviceName: CValuesRef<*>?, pDevModeOutput: CValuesRef<*>?, pDevModeInput: CValuesRef<*>?, fMode: UInt): Int = memScoped { DocumentPropertiesA(hWnd?.getPointer(this), hPrinter, pDeviceName?.getPointer(this), pDevModeOutput?.getPointer(this), pDevModeInput?.getPointer(this), fMode) }

fun DocumentPropertiesW(hWnd: CPointer<*>?, hPrinter: CValue<PRINTER_HANDLE>, pDeviceName: CPointer<*>?, pDevModeOutput: CPointer<*>?, pDevModeInput: CPointer<*>?, fMode: UInt): Int = memScoped { proc(procs, 62, "winspool.drv", "DocumentPropertiesW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hWnd), byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pDeviceName), address(pDevModeOutput), address(pDevModeInput), fMode.toInt()) }

fun DocumentPropertiesW(hWnd: CValuesRef<*>?, hPrinter: CValue<PRINTER_HANDLE>, pDeviceName: CValuesRef<*>?, pDevModeOutput: CValuesRef<*>?, pDevModeInput: CValuesRef<*>?, fMode: UInt): Int = memScoped { DocumentPropertiesW(hWnd?.getPointer(this), hPrinter, pDeviceName?.getPointer(this), pDevModeOutput?.getPointer(this), pDevModeInput?.getPointer(this), fMode) }

fun AdvancedDocumentPropertiesA(hWnd: CPointer<*>?, hPrinter: CValue<PRINTER_HANDLE>, pDeviceName: CPointer<*>?, pDevModeOutput: CPointer<*>?, pDevModeInput: CPointer<*>?): Int = memScoped { proc(procs, 63, "winspool.drv", "AdvancedDocumentPropertiesA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hWnd), byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pDeviceName), address(pDevModeOutput), address(pDevModeInput)) }

fun AdvancedDocumentPropertiesA(hWnd: CValuesRef<*>?, hPrinter: CValue<PRINTER_HANDLE>, pDeviceName: CValuesRef<*>?, pDevModeOutput: CValuesRef<*>?, pDevModeInput: CValuesRef<*>?): Int = memScoped { AdvancedDocumentPropertiesA(hWnd?.getPointer(this), hPrinter, pDeviceName?.getPointer(this), pDevModeOutput?.getPointer(this), pDevModeInput?.getPointer(this)) }

fun AdvancedDocumentPropertiesW(hWnd: CPointer<*>?, hPrinter: CValue<PRINTER_HANDLE>, pDeviceName: CPointer<*>?, pDevModeOutput: CPointer<*>?, pDevModeInput: CPointer<*>?): Int = memScoped { proc(procs, 64, "winspool.drv", "AdvancedDocumentPropertiesW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hWnd), byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pDeviceName), address(pDevModeOutput), address(pDevModeInput)) }

fun AdvancedDocumentPropertiesW(hWnd: CValuesRef<*>?, hPrinter: CValue<PRINTER_HANDLE>, pDeviceName: CValuesRef<*>?, pDevModeOutput: CValuesRef<*>?, pDevModeInput: CValuesRef<*>?): Int = memScoped { AdvancedDocumentPropertiesW(hWnd?.getPointer(this), hPrinter, pDeviceName?.getPointer(this), pDevModeOutput?.getPointer(this), pDevModeInput?.getPointer(this)) }

fun ExtDeviceMode(hWnd: CPointer<*>?, hInst: CPointer<*>?, pDevModeOutput: CPointer<*>?, pDeviceName: CPointer<*>?, pPort: CPointer<*>?, pDevModeInput: CPointer<*>?, pProfile: CPointer<*>?, fMode: UInt): Int = proc(procs, 65, "winspool.drv", "ExtDeviceMode").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int) -> Int>>()!!(address(hWnd), address(hInst), address(pDevModeOutput), address(pDeviceName), address(pPort), address(pDevModeInput), address(pProfile), fMode.toInt())

fun ExtDeviceMode(hWnd: CValuesRef<*>?, hInst: CValuesRef<*>?, pDevModeOutput: CValuesRef<*>?, pDeviceName: CValuesRef<*>?, pPort: CValuesRef<*>?, pDevModeInput: CValuesRef<*>?, pProfile: CValuesRef<*>?, fMode: UInt): Int = memScoped { ExtDeviceMode(hWnd?.getPointer(this), hInst?.getPointer(this), pDevModeOutput?.getPointer(this), pDeviceName?.getPointer(this), pPort?.getPointer(this), pDevModeInput?.getPointer(this), pProfile?.getPointer(this), fMode) }

fun GetPrinterDataA(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CPointer<*>?, pType: CPointer<*>?, pData: CPointer<*>?, nSize: UInt, pcbNeeded: CPointer<*>?): UInt = memScoped { proc(procs, 66, "winspool.drv", "GetPrinterDataA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pValueName), address(pType), address(pData), nSize.toInt(), address(pcbNeeded)).toUInt() }

fun GetPrinterDataA(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CValuesRef<*>?, pType: CValuesRef<*>?, pData: CValuesRef<*>?, nSize: UInt, pcbNeeded: CValuesRef<*>?): UInt = memScoped { GetPrinterDataA(hPrinter, pValueName?.getPointer(this), pType?.getPointer(this), pData?.getPointer(this), nSize, pcbNeeded?.getPointer(this)) }

fun GetPrinterDataW(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CPointer<*>?, pType: CPointer<*>?, pData: CPointer<*>?, nSize: UInt, pcbNeeded: CPointer<*>?): UInt = memScoped { proc(procs, 67, "winspool.drv", "GetPrinterDataW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pValueName), address(pType), address(pData), nSize.toInt(), address(pcbNeeded)).toUInt() }

fun GetPrinterDataW(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CValuesRef<*>?, pType: CValuesRef<*>?, pData: CValuesRef<*>?, nSize: UInt, pcbNeeded: CValuesRef<*>?): UInt = memScoped { GetPrinterDataW(hPrinter, pValueName?.getPointer(this), pType?.getPointer(this), pData?.getPointer(this), nSize, pcbNeeded?.getPointer(this)) }

fun GetPrinterDataExA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?, pValueName: CPointer<*>?, pType: CPointer<*>?, pData: CPointer<*>?, nSize: UInt, pcbNeeded: CPointer<*>?): UInt = memScoped { proc(procs, 68, "winspool.drv", "GetPrinterDataExA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName), address(pValueName), address(pType), address(pData), nSize.toInt(), address(pcbNeeded)).toUInt() }

fun GetPrinterDataExA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?, pValueName: CValuesRef<*>?, pType: CValuesRef<*>?, pData: CValuesRef<*>?, nSize: UInt, pcbNeeded: CValuesRef<*>?): UInt = memScoped { GetPrinterDataExA(hPrinter, pKeyName?.getPointer(this), pValueName?.getPointer(this), pType?.getPointer(this), pData?.getPointer(this), nSize, pcbNeeded?.getPointer(this)) }

fun GetPrinterDataExW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?, pValueName: CPointer<*>?, pType: CPointer<*>?, pData: CPointer<*>?, nSize: UInt, pcbNeeded: CPointer<*>?): UInt = memScoped { proc(procs, 69, "winspool.drv", "GetPrinterDataExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName), address(pValueName), address(pType), address(pData), nSize.toInt(), address(pcbNeeded)).toUInt() }

fun GetPrinterDataExW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?, pValueName: CValuesRef<*>?, pType: CValuesRef<*>?, pData: CValuesRef<*>?, nSize: UInt, pcbNeeded: CValuesRef<*>?): UInt = memScoped { GetPrinterDataExW(hPrinter, pKeyName?.getPointer(this), pValueName?.getPointer(this), pType?.getPointer(this), pData?.getPointer(this), nSize, pcbNeeded?.getPointer(this)) }

fun EnumPrinterDataA(hPrinter: CValue<PRINTER_HANDLE>, dwIndex: UInt, pValueName: CPointer<*>?, cbValueName: UInt, pcbValueName: CPointer<*>?, pType: CPointer<*>?, pData: CPointer<*>?, cbData: UInt, pcbData: CPointer<*>?): UInt = memScoped { proc(procs, 70, "winspool.drv", "EnumPrinterDataA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), dwIndex.toInt(), address(pValueName), cbValueName.toInt(), address(pcbValueName), address(pType), address(pData), cbData.toInt(), address(pcbData)).toUInt() }

fun EnumPrinterDataA(hPrinter: CValue<PRINTER_HANDLE>, dwIndex: UInt, pValueName: CValuesRef<*>?, cbValueName: UInt, pcbValueName: CValuesRef<*>?, pType: CValuesRef<*>?, pData: CValuesRef<*>?, cbData: UInt, pcbData: CValuesRef<*>?): UInt = memScoped { EnumPrinterDataA(hPrinter, dwIndex, pValueName?.getPointer(this), cbValueName, pcbValueName?.getPointer(this), pType?.getPointer(this), pData?.getPointer(this), cbData, pcbData?.getPointer(this)) }

fun EnumPrinterDataW(hPrinter: CValue<PRINTER_HANDLE>, dwIndex: UInt, pValueName: CPointer<*>?, cbValueName: UInt, pcbValueName: CPointer<*>?, pType: CPointer<*>?, pData: CPointer<*>?, cbData: UInt, pcbData: CPointer<*>?): UInt = memScoped { proc(procs, 71, "winspool.drv", "EnumPrinterDataW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), dwIndex.toInt(), address(pValueName), cbValueName.toInt(), address(pcbValueName), address(pType), address(pData), cbData.toInt(), address(pcbData)).toUInt() }

fun EnumPrinterDataW(hPrinter: CValue<PRINTER_HANDLE>, dwIndex: UInt, pValueName: CValuesRef<*>?, cbValueName: UInt, pcbValueName: CValuesRef<*>?, pType: CValuesRef<*>?, pData: CValuesRef<*>?, cbData: UInt, pcbData: CValuesRef<*>?): UInt = memScoped { EnumPrinterDataW(hPrinter, dwIndex, pValueName?.getPointer(this), cbValueName, pcbValueName?.getPointer(this), pType?.getPointer(this), pData?.getPointer(this), cbData, pcbData?.getPointer(this)) }

fun EnumPrinterDataExA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?, pEnumValues: CPointer<*>?, cbEnumValues: UInt, pcbEnumValues: CPointer<*>?, pnEnumValues: CPointer<*>?): UInt = memScoped { proc(procs, 72, "winspool.drv", "EnumPrinterDataExA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName), address(pEnumValues), cbEnumValues.toInt(), address(pcbEnumValues), address(pnEnumValues)).toUInt() }

fun EnumPrinterDataExA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?, pEnumValues: CValuesRef<*>?, cbEnumValues: UInt, pcbEnumValues: CValuesRef<*>?, pnEnumValues: CValuesRef<*>?): UInt = memScoped { EnumPrinterDataExA(hPrinter, pKeyName?.getPointer(this), pEnumValues?.getPointer(this), cbEnumValues, pcbEnumValues?.getPointer(this), pnEnumValues?.getPointer(this)) }

fun EnumPrinterDataExW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?, pEnumValues: CPointer<*>?, cbEnumValues: UInt, pcbEnumValues: CPointer<*>?, pnEnumValues: CPointer<*>?): UInt = memScoped { proc(procs, 73, "winspool.drv", "EnumPrinterDataExW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName), address(pEnumValues), cbEnumValues.toInt(), address(pcbEnumValues), address(pnEnumValues)).toUInt() }

fun EnumPrinterDataExW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?, pEnumValues: CValuesRef<*>?, cbEnumValues: UInt, pcbEnumValues: CValuesRef<*>?, pnEnumValues: CValuesRef<*>?): UInt = memScoped { EnumPrinterDataExW(hPrinter, pKeyName?.getPointer(this), pEnumValues?.getPointer(this), cbEnumValues, pcbEnumValues?.getPointer(this), pnEnumValues?.getPointer(this)) }

fun EnumPrinterKeyA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?, pSubkey: CPointer<*>?, cbSubkey: UInt, pcbSubkey: CPointer<*>?): UInt = memScoped { proc(procs, 74, "winspool.drv", "EnumPrinterKeyA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName), address(pSubkey), cbSubkey.toInt(), address(pcbSubkey)).toUInt() }

fun EnumPrinterKeyA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?, pSubkey: CValuesRef<*>?, cbSubkey: UInt, pcbSubkey: CValuesRef<*>?): UInt = memScoped { EnumPrinterKeyA(hPrinter, pKeyName?.getPointer(this), pSubkey?.getPointer(this), cbSubkey, pcbSubkey?.getPointer(this)) }

fun EnumPrinterKeyW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?, pSubkey: CPointer<*>?, cbSubkey: UInt, pcbSubkey: CPointer<*>?): UInt = memScoped { proc(procs, 75, "winspool.drv", "EnumPrinterKeyW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName), address(pSubkey), cbSubkey.toInt(), address(pcbSubkey)).toUInt() }

fun EnumPrinterKeyW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?, pSubkey: CValuesRef<*>?, cbSubkey: UInt, pcbSubkey: CValuesRef<*>?): UInt = memScoped { EnumPrinterKeyW(hPrinter, pKeyName?.getPointer(this), pSubkey?.getPointer(this), cbSubkey, pcbSubkey?.getPointer(this)) }

fun SetPrinterDataA(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CPointer<*>?, Type: UInt, pData: CPointer<*>?, cbData: UInt): UInt = memScoped { proc(procs, 76, "winspool.drv", "SetPrinterDataA").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pValueName), Type.toInt(), address(pData), cbData.toInt()).toUInt() }

fun SetPrinterDataA(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CValuesRef<*>?, Type: UInt, pData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { SetPrinterDataA(hPrinter, pValueName?.getPointer(this), Type, pData?.getPointer(this), cbData) }

fun SetPrinterDataW(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CPointer<*>?, Type: UInt, pData: CPointer<*>?, cbData: UInt): UInt = memScoped { proc(procs, 77, "winspool.drv", "SetPrinterDataW").toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pValueName), Type.toInt(), address(pData), cbData.toInt()).toUInt() }

fun SetPrinterDataW(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CValuesRef<*>?, Type: UInt, pData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { SetPrinterDataW(hPrinter, pValueName?.getPointer(this), Type, pData?.getPointer(this), cbData) }

fun SetPrinterDataExA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?, pValueName: CPointer<*>?, Type: UInt, pData: CPointer<*>?, cbData: UInt): UInt = memScoped { proc(procs, 78, "winspool.drv", "SetPrinterDataExA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName), address(pValueName), Type.toInt(), address(pData), cbData.toInt()).toUInt() }

fun SetPrinterDataExA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?, pValueName: CValuesRef<*>?, Type: UInt, pData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { SetPrinterDataExA(hPrinter, pKeyName?.getPointer(this), pValueName?.getPointer(this), Type, pData?.getPointer(this), cbData) }

fun SetPrinterDataExW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?, pValueName: CPointer<*>?, Type: UInt, pData: CPointer<*>?, cbData: UInt): UInt = memScoped { proc(procs, 79, "winspool.drv", "SetPrinterDataExW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName), address(pValueName), Type.toInt(), address(pData), cbData.toInt()).toUInt() }

fun SetPrinterDataExW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?, pValueName: CValuesRef<*>?, Type: UInt, pData: CValuesRef<*>?, cbData: UInt): UInt = memScoped { SetPrinterDataExW(hPrinter, pKeyName?.getPointer(this), pValueName?.getPointer(this), Type, pData?.getPointer(this), cbData) }

fun DeletePrinterDataA(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CPointer<*>?): UInt = memScoped { proc(procs, 80, "winspool.drv", "DeletePrinterDataA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pValueName)).toUInt() }

fun DeletePrinterDataA(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CValuesRef<*>?): UInt = memScoped { DeletePrinterDataA(hPrinter, pValueName?.getPointer(this)) }

fun DeletePrinterDataW(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CPointer<*>?): UInt = memScoped { proc(procs, 81, "winspool.drv", "DeletePrinterDataW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pValueName)).toUInt() }

fun DeletePrinterDataW(hPrinter: CValue<PRINTER_HANDLE>, pValueName: CValuesRef<*>?): UInt = memScoped { DeletePrinterDataW(hPrinter, pValueName?.getPointer(this)) }

fun DeletePrinterDataExA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?, pValueName: CPointer<*>?): UInt = memScoped { proc(procs, 82, "winspool.drv", "DeletePrinterDataExA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName), address(pValueName)).toUInt() }

fun DeletePrinterDataExA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?, pValueName: CValuesRef<*>?): UInt = memScoped { DeletePrinterDataExA(hPrinter, pKeyName?.getPointer(this), pValueName?.getPointer(this)) }

fun DeletePrinterDataExW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?, pValueName: CPointer<*>?): UInt = memScoped { proc(procs, 83, "winspool.drv", "DeletePrinterDataExW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName), address(pValueName)).toUInt() }

fun DeletePrinterDataExW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?, pValueName: CValuesRef<*>?): UInt = memScoped { DeletePrinterDataExW(hPrinter, pKeyName?.getPointer(this), pValueName?.getPointer(this)) }

fun DeletePrinterKeyA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?): UInt = memScoped { proc(procs, 84, "winspool.drv", "DeletePrinterKeyA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName)).toUInt() }

fun DeletePrinterKeyA(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?): UInt = memScoped { DeletePrinterKeyA(hPrinter, pKeyName?.getPointer(this)) }

fun DeletePrinterKeyW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CPointer<*>?): UInt = memScoped { proc(procs, 85, "winspool.drv", "DeletePrinterKeyW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pKeyName)).toUInt() }

fun DeletePrinterKeyW(hPrinter: CValue<PRINTER_HANDLE>, pKeyName: CValuesRef<*>?): UInt = memScoped { DeletePrinterKeyW(hPrinter, pKeyName?.getPointer(this)) }

fun WaitForPrinterChange(hPrinter: CValue<PRINTER_HANDLE>, Flags: UInt): UInt = memScoped { proc(procs, 86, "winspool.drv", "WaitForPrinterChange").toCPointer<CFunction<(Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Flags.toInt()).toUInt() }

fun FindNextPrinterChangeNotification(hChange: CValue<FINDPRINTERCHANGENOTIFICATION_HANDLE>, pdwChange: CPointer<*>?, pvReserved: CPointer<*>?, ppPrinterNotifyInfo: CPointer<*>?): Int = memScoped { proc(procs, 87, "winspool.drv", "FindNextPrinterChangeNotification").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(byValue(hChange.getPointer(this), sizeOf<FINDPRINTERCHANGENOTIFICATION_HANDLE>()), address(pdwChange), address(pvReserved), address(ppPrinterNotifyInfo)) }

fun FindNextPrinterChangeNotification(hChange: CValue<FINDPRINTERCHANGENOTIFICATION_HANDLE>, pdwChange: CValuesRef<*>?, pvReserved: CValuesRef<*>?, ppPrinterNotifyInfo: CValuesRef<*>?): Int = memScoped { FindNextPrinterChangeNotification(hChange, pdwChange?.getPointer(this), pvReserved?.getPointer(this), ppPrinterNotifyInfo?.getPointer(this)) }

fun FreePrinterNotifyInfo(pPrinterNotifyInfo: CPointer<*>?): Int = proc(procs, 88, "winspool.drv", "FreePrinterNotifyInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(pPrinterNotifyInfo))

fun FreePrinterNotifyInfo(pPrinterNotifyInfo: CValuesRef<*>?): Int = memScoped { FreePrinterNotifyInfo(pPrinterNotifyInfo?.getPointer(this)) }

fun FindClosePrinterChangeNotification(hChange: CValue<FINDPRINTERCHANGENOTIFICATION_HANDLE>): Int = memScoped { proc(procs, 89, "winspool.drv", "FindClosePrinterChangeNotification").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(hChange.getPointer(this), sizeOf<FINDPRINTERCHANGENOTIFICATION_HANDLE>())) }

fun PrinterMessageBoxA(hPrinter: CValue<PRINTER_HANDLE>, Error: UInt, hWnd: CPointer<*>?, pText: CPointer<*>?, pCaption: CPointer<*>?, dwType: UInt): UInt = memScoped { proc(procs, 90, "winspool.drv", "PrinterMessageBoxA").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Error.toInt(), address(hWnd), address(pText), address(pCaption), dwType.toInt()).toUInt() }

fun PrinterMessageBoxA(hPrinter: CValue<PRINTER_HANDLE>, Error: UInt, hWnd: CValuesRef<*>?, pText: CValuesRef<*>?, pCaption: CValuesRef<*>?, dwType: UInt): UInt = memScoped { PrinterMessageBoxA(hPrinter, Error, hWnd?.getPointer(this), pText?.getPointer(this), pCaption?.getPointer(this), dwType) }

fun PrinterMessageBoxW(hPrinter: CValue<PRINTER_HANDLE>, Error: UInt, hWnd: CPointer<*>?, pText: CPointer<*>?, pCaption: CPointer<*>?, dwType: UInt): UInt = memScoped { proc(procs, 91, "winspool.drv", "PrinterMessageBoxW").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Error.toInt(), address(hWnd), address(pText), address(pCaption), dwType.toInt()).toUInt() }

fun PrinterMessageBoxW(hPrinter: CValue<PRINTER_HANDLE>, Error: UInt, hWnd: CValuesRef<*>?, pText: CValuesRef<*>?, pCaption: CValuesRef<*>?, dwType: UInt): UInt = memScoped { PrinterMessageBoxW(hPrinter, Error, hWnd?.getPointer(this), pText?.getPointer(this), pCaption?.getPointer(this), dwType) }

fun ClosePrinter(hPrinter: CValue<PRINTER_HANDLE>): Int = memScoped { proc(procs, 92, "winspool.drv", "ClosePrinter").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>())) }

fun AddFormA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pForm: CPointer<*>?): Int = memScoped { proc(procs, 93, "winspool.drv", "AddFormA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pForm)) }

fun AddFormA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pForm: CValuesRef<*>?): Int = memScoped { AddFormA(hPrinter, Level, pForm?.getPointer(this)) }

fun AddFormW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pForm: CPointer<*>?): Int = memScoped { proc(procs, 94, "winspool.drv", "AddFormW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pForm)) }

fun AddFormW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pForm: CValuesRef<*>?): Int = memScoped { AddFormW(hPrinter, Level, pForm?.getPointer(this)) }

fun DeleteFormA(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CPointer<*>?): Int = memScoped { proc(procs, 95, "winspool.drv", "DeleteFormA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pFormName)) }

fun DeleteFormA(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CValuesRef<*>?): Int = memScoped { DeleteFormA(hPrinter, pFormName?.getPointer(this)) }

fun DeleteFormW(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CPointer<*>?): Int = memScoped { proc(procs, 96, "winspool.drv", "DeleteFormW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pFormName)) }

fun DeleteFormW(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CValuesRef<*>?): Int = memScoped { DeleteFormW(hPrinter, pFormName?.getPointer(this)) }

fun GetFormA(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CPointer<*>?, Level: UInt, pForm: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 97, "winspool.drv", "GetFormA").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pFormName), Level.toInt(), address(pForm), cbBuf.toInt(), address(pcbNeeded)) }

fun GetFormA(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CValuesRef<*>?, Level: UInt, pForm: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetFormA(hPrinter, pFormName?.getPointer(this), Level, pForm?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun GetFormW(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CPointer<*>?, Level: UInt, pForm: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 98, "winspool.drv", "GetFormW").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pFormName), Level.toInt(), address(pForm), cbBuf.toInt(), address(pcbNeeded)) }

fun GetFormW(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CValuesRef<*>?, Level: UInt, pForm: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetFormW(hPrinter, pFormName?.getPointer(this), Level, pForm?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun SetFormA(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CPointer<*>?, Level: UInt, pForm: CPointer<*>?): Int = memScoped { proc(procs, 99, "winspool.drv", "SetFormA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pFormName), Level.toInt(), address(pForm)) }

fun SetFormA(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CValuesRef<*>?, Level: UInt, pForm: CValuesRef<*>?): Int = memScoped { SetFormA(hPrinter, pFormName?.getPointer(this), Level, pForm?.getPointer(this)) }

fun SetFormW(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CPointer<*>?, Level: UInt, pForm: CPointer<*>?): Int = memScoped { proc(procs, 100, "winspool.drv", "SetFormW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pFormName), Level.toInt(), address(pForm)) }

fun SetFormW(hPrinter: CValue<PRINTER_HANDLE>, pFormName: CValuesRef<*>?, Level: UInt, pForm: CValuesRef<*>?): Int = memScoped { SetFormW(hPrinter, pFormName?.getPointer(this), Level, pForm?.getPointer(this)) }

fun EnumFormsA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pForm: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = memScoped { proc(procs, 101, "winspool.drv", "EnumFormsA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pForm), cbBuf.toInt(), address(pcbNeeded), address(pcReturned)) }

fun EnumFormsA(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pForm: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumFormsA(hPrinter, Level, pForm?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun EnumFormsW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pForm: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = memScoped { proc(procs, 102, "winspool.drv", "EnumFormsW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), Level.toInt(), address(pForm), cbBuf.toInt(), address(pcbNeeded), address(pcReturned)) }

fun EnumFormsW(hPrinter: CValue<PRINTER_HANDLE>, Level: UInt, pForm: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumFormsW(hPrinter, Level, pForm?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun EnumMonitorsA(pName: CPointer<*>?, Level: UInt, pMonitor: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 103, "winspool.drv", "EnumMonitorsA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pName), Level.toInt(), address(pMonitor), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumMonitorsA(pName: CValuesRef<*>?, Level: UInt, pMonitor: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumMonitorsA(pName?.getPointer(this), Level, pMonitor?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun EnumMonitorsW(pName: CPointer<*>?, Level: UInt, pMonitor: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 104, "winspool.drv", "EnumMonitorsW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pName), Level.toInt(), address(pMonitor), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumMonitorsW(pName: CValuesRef<*>?, Level: UInt, pMonitor: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumMonitorsW(pName?.getPointer(this), Level, pMonitor?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun AddMonitorA(pName: CPointer<*>?, Level: UInt, pMonitors: CPointer<*>?): Int = proc(procs, 105, "winspool.drv", "AddMonitorA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pName), Level.toInt(), address(pMonitors))

fun AddMonitorA(pName: CValuesRef<*>?, Level: UInt, pMonitors: CValuesRef<*>?): Int = memScoped { AddMonitorA(pName?.getPointer(this), Level, pMonitors?.getPointer(this)) }

fun AddMonitorW(pName: CPointer<*>?, Level: UInt, pMonitors: CPointer<*>?): Int = proc(procs, 106, "winspool.drv", "AddMonitorW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pName), Level.toInt(), address(pMonitors))

fun AddMonitorW(pName: CValuesRef<*>?, Level: UInt, pMonitors: CValuesRef<*>?): Int = memScoped { AddMonitorW(pName?.getPointer(this), Level, pMonitors?.getPointer(this)) }

fun DeleteMonitorA(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pMonitorName: CPointer<*>?): Int = proc(procs, 107, "winspool.drv", "DeleteMonitorA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), address(pMonitorName))

fun DeleteMonitorA(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pMonitorName: CValuesRef<*>?): Int = memScoped { DeleteMonitorA(pName?.getPointer(this), pEnvironment?.getPointer(this), pMonitorName?.getPointer(this)) }

fun DeleteMonitorW(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pMonitorName: CPointer<*>?): Int = proc(procs, 108, "winspool.drv", "DeleteMonitorW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), address(pMonitorName))

fun DeleteMonitorW(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pMonitorName: CValuesRef<*>?): Int = memScoped { DeleteMonitorW(pName?.getPointer(this), pEnvironment?.getPointer(this), pMonitorName?.getPointer(this)) }

fun EnumPortsA(pName: CPointer<*>?, Level: UInt, pPort: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 109, "winspool.drv", "EnumPortsA").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pName), Level.toInt(), address(pPort), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumPortsA(pName: CValuesRef<*>?, Level: UInt, pPort: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumPortsA(pName?.getPointer(this), Level, pPort?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun EnumPortsW(pName: CPointer<*>?, Level: UInt, pPort: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?, pcReturned: CPointer<*>?): Int = proc(procs, 110, "winspool.drv", "EnumPortsW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(pName), Level.toInt(), address(pPort), cbBuf.toInt(), address(pcbNeeded), address(pcReturned))

fun EnumPortsW(pName: CValuesRef<*>?, Level: UInt, pPort: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?, pcReturned: CValuesRef<*>?): Int = memScoped { EnumPortsW(pName?.getPointer(this), Level, pPort?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this), pcReturned?.getPointer(this)) }

fun AddPortA(pName: CPointer<*>?, hWnd: CPointer<*>?, pMonitorName: CPointer<*>?): Int = proc(procs, 111, "winspool.drv", "AddPortA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(hWnd), address(pMonitorName))

fun AddPortA(pName: CValuesRef<*>?, hWnd: CValuesRef<*>?, pMonitorName: CValuesRef<*>?): Int = memScoped { AddPortA(pName?.getPointer(this), hWnd?.getPointer(this), pMonitorName?.getPointer(this)) }

fun AddPortW(pName: CPointer<*>?, hWnd: CPointer<*>?, pMonitorName: CPointer<*>?): Int = proc(procs, 112, "winspool.drv", "AddPortW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(hWnd), address(pMonitorName))

fun AddPortW(pName: CValuesRef<*>?, hWnd: CValuesRef<*>?, pMonitorName: CValuesRef<*>?): Int = memScoped { AddPortW(pName?.getPointer(this), hWnd?.getPointer(this), pMonitorName?.getPointer(this)) }

fun ConfigurePortA(pName: CPointer<*>?, hWnd: CPointer<*>?, pPortName: CPointer<*>?): Int = proc(procs, 113, "winspool.drv", "ConfigurePortA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(hWnd), address(pPortName))

fun ConfigurePortA(pName: CValuesRef<*>?, hWnd: CValuesRef<*>?, pPortName: CValuesRef<*>?): Int = memScoped { ConfigurePortA(pName?.getPointer(this), hWnd?.getPointer(this), pPortName?.getPointer(this)) }

fun ConfigurePortW(pName: CPointer<*>?, hWnd: CPointer<*>?, pPortName: CPointer<*>?): Int = proc(procs, 114, "winspool.drv", "ConfigurePortW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(hWnd), address(pPortName))

fun ConfigurePortW(pName: CValuesRef<*>?, hWnd: CValuesRef<*>?, pPortName: CValuesRef<*>?): Int = memScoped { ConfigurePortW(pName?.getPointer(this), hWnd?.getPointer(this), pPortName?.getPointer(this)) }

fun DeletePortA(pName: CPointer<*>?, hWnd: CPointer<*>?, pPortName: CPointer<*>?): Int = proc(procs, 115, "winspool.drv", "DeletePortA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(hWnd), address(pPortName))

fun DeletePortA(pName: CValuesRef<*>?, hWnd: CValuesRef<*>?, pPortName: CValuesRef<*>?): Int = memScoped { DeletePortA(pName?.getPointer(this), hWnd?.getPointer(this), pPortName?.getPointer(this)) }

fun DeletePortW(pName: CPointer<*>?, hWnd: CPointer<*>?, pPortName: CPointer<*>?): Int = proc(procs, 116, "winspool.drv", "DeletePortW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(hWnd), address(pPortName))

fun DeletePortW(pName: CValuesRef<*>?, hWnd: CValuesRef<*>?, pPortName: CValuesRef<*>?): Int = memScoped { DeletePortW(pName?.getPointer(this), hWnd?.getPointer(this), pPortName?.getPointer(this)) }

fun XcvDataW(hXcv: CPointer<*>?, pszDataName: CPointer<*>?, pInputData: CPointer<*>?, cbInputData: UInt, pOutputData: CPointer<*>?, cbOutputData: UInt, pcbOutputNeeded: CPointer<*>?, pdwStatus: CPointer<*>?): Int = proc(procs, 117, "winspool.drv", "XcvDataW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hXcv), address(pszDataName), address(pInputData), cbInputData.toInt(), address(pOutputData), cbOutputData.toInt(), address(pcbOutputNeeded), address(pdwStatus))

fun XcvDataW(hXcv: CValuesRef<*>?, pszDataName: CValuesRef<*>?, pInputData: CValuesRef<*>?, cbInputData: UInt, pOutputData: CValuesRef<*>?, cbOutputData: UInt, pcbOutputNeeded: CValuesRef<*>?, pdwStatus: CValuesRef<*>?): Int = memScoped { XcvDataW(hXcv?.getPointer(this), pszDataName?.getPointer(this), pInputData?.getPointer(this), cbInputData, pOutputData?.getPointer(this), cbOutputData, pcbOutputNeeded?.getPointer(this), pdwStatus?.getPointer(this)) }

fun GetDefaultPrinterA(pszBuffer: CPointer<*>?, pcchBuffer: CPointer<*>?): Int = proc(procs, 118, "winspool.drv", "GetDefaultPrinterA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszBuffer), address(pcchBuffer))

fun GetDefaultPrinterA(pszBuffer: CValuesRef<*>?, pcchBuffer: CValuesRef<*>?): Int = memScoped { GetDefaultPrinterA(pszBuffer?.getPointer(this), pcchBuffer?.getPointer(this)) }

fun GetDefaultPrinterW(pszBuffer: CPointer<*>?, pcchBuffer: CPointer<*>?): Int = proc(procs, 119, "winspool.drv", "GetDefaultPrinterW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pszBuffer), address(pcchBuffer))

fun GetDefaultPrinterW(pszBuffer: CValuesRef<*>?, pcchBuffer: CValuesRef<*>?): Int = memScoped { GetDefaultPrinterW(pszBuffer?.getPointer(this), pcchBuffer?.getPointer(this)) }

fun SetDefaultPrinterA(pszPrinter: CPointer<*>?): Int = proc(procs, 120, "winspool.drv", "SetDefaultPrinterA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszPrinter))

fun SetDefaultPrinterA(pszPrinter: CValuesRef<*>?): Int = memScoped { SetDefaultPrinterA(pszPrinter?.getPointer(this)) }

fun SetDefaultPrinterW(pszPrinter: CPointer<*>?): Int = proc(procs, 121, "winspool.drv", "SetDefaultPrinterW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pszPrinter))

fun SetDefaultPrinterW(pszPrinter: CValuesRef<*>?): Int = memScoped { SetDefaultPrinterW(pszPrinter?.getPointer(this)) }

fun SetPortA(pName: CPointer<*>?, pPortName: CPointer<*>?, dwLevel: UInt, pPortInfo: CPointer<*>?): Int = proc(procs, 122, "winspool.drv", "SetPortA").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pName), address(pPortName), dwLevel.toInt(), address(pPortInfo))

fun SetPortA(pName: CValuesRef<*>?, pPortName: CValuesRef<*>?, dwLevel: UInt, pPortInfo: CValuesRef<*>?): Int = memScoped { SetPortA(pName?.getPointer(this), pPortName?.getPointer(this), dwLevel, pPortInfo?.getPointer(this)) }

fun SetPortW(pName: CPointer<*>?, pPortName: CPointer<*>?, dwLevel: UInt, pPortInfo: CPointer<*>?): Int = proc(procs, 123, "winspool.drv", "SetPortW").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pName), address(pPortName), dwLevel.toInt(), address(pPortInfo))

fun SetPortW(pName: CValuesRef<*>?, pPortName: CValuesRef<*>?, dwLevel: UInt, pPortInfo: CValuesRef<*>?): Int = memScoped { SetPortW(pName?.getPointer(this), pPortName?.getPointer(this), dwLevel, pPortInfo?.getPointer(this)) }

fun AddPrinterConnectionA(pName: CPointer<*>?): Int = proc(procs, 124, "winspool.drv", "AddPrinterConnectionA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pName))

fun AddPrinterConnectionA(pName: CValuesRef<*>?): Int = memScoped { AddPrinterConnectionA(pName?.getPointer(this)) }

fun AddPrinterConnectionW(pName: CPointer<*>?): Int = proc(procs, 125, "winspool.drv", "AddPrinterConnectionW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pName))

fun AddPrinterConnectionW(pName: CValuesRef<*>?): Int = memScoped { AddPrinterConnectionW(pName?.getPointer(this)) }

fun DeletePrinterConnectionA(pName: CPointer<*>?): Int = proc(procs, 126, "winspool.drv", "DeletePrinterConnectionA").toCPointer<CFunction<(Long) -> Int>>()!!(address(pName))

fun DeletePrinterConnectionA(pName: CValuesRef<*>?): Int = memScoped { DeletePrinterConnectionA(pName?.getPointer(this)) }

fun DeletePrinterConnectionW(pName: CPointer<*>?): Int = proc(procs, 127, "winspool.drv", "DeletePrinterConnectionW").toCPointer<CFunction<(Long) -> Int>>()!!(address(pName))

fun DeletePrinterConnectionW(pName: CValuesRef<*>?): Int = memScoped { DeletePrinterConnectionW(pName?.getPointer(this)) }

fun ConnectToPrinterDlg(hwnd: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 128, "winspool.drv", "ConnectToPrinterDlg").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(hwnd), Flags.toInt()).toCPointer<COpaque>()

fun ConnectToPrinterDlg(hwnd: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { ConnectToPrinterDlg(hwnd?.getPointer(this), Flags) }

fun AddPrintProvidorA(pName: CPointer<*>?, Level: UInt, pProvidorInfo: CPointer<*>?): Int = proc(procs, 129, "winspool.drv", "AddPrintProvidorA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pName), Level.toInt(), address(pProvidorInfo))

fun AddPrintProvidorA(pName: CValuesRef<*>?, Level: UInt, pProvidorInfo: CValuesRef<*>?): Int = memScoped { AddPrintProvidorA(pName?.getPointer(this), Level, pProvidorInfo?.getPointer(this)) }

fun AddPrintProvidorW(pName: CPointer<*>?, Level: UInt, pProvidorInfo: CPointer<*>?): Int = proc(procs, 130, "winspool.drv", "AddPrintProvidorW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pName), Level.toInt(), address(pProvidorInfo))

fun AddPrintProvidorW(pName: CValuesRef<*>?, Level: UInt, pProvidorInfo: CValuesRef<*>?): Int = memScoped { AddPrintProvidorW(pName?.getPointer(this), Level, pProvidorInfo?.getPointer(this)) }

fun DeletePrintProvidorA(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pPrintProvidorName: CPointer<*>?): Int = proc(procs, 131, "winspool.drv", "DeletePrintProvidorA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), address(pPrintProvidorName))

fun DeletePrintProvidorA(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pPrintProvidorName: CValuesRef<*>?): Int = memScoped { DeletePrintProvidorA(pName?.getPointer(this), pEnvironment?.getPointer(this), pPrintProvidorName?.getPointer(this)) }

fun DeletePrintProvidorW(pName: CPointer<*>?, pEnvironment: CPointer<*>?, pPrintProvidorName: CPointer<*>?): Int = proc(procs, 132, "winspool.drv", "DeletePrintProvidorW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pName), address(pEnvironment), address(pPrintProvidorName))

fun DeletePrintProvidorW(pName: CValuesRef<*>?, pEnvironment: CValuesRef<*>?, pPrintProvidorName: CValuesRef<*>?): Int = memScoped { DeletePrintProvidorW(pName?.getPointer(this), pEnvironment?.getPointer(this), pPrintProvidorName?.getPointer(this)) }

fun IsValidDevmodeA(pDevmode: CPointer<*>?, DevmodeSize: ULong): Int = proc(procs, 133, "winspool.drv", "IsValidDevmodeA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pDevmode), DevmodeSize.toLong())

fun IsValidDevmodeA(pDevmode: CValuesRef<*>?, DevmodeSize: ULong): Int = memScoped { IsValidDevmodeA(pDevmode?.getPointer(this), DevmodeSize) }

fun IsValidDevmodeW(pDevmode: CPointer<*>?, DevmodeSize: ULong): Int = proc(procs, 134, "winspool.drv", "IsValidDevmodeW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pDevmode), DevmodeSize.toLong())

fun IsValidDevmodeW(pDevmode: CValuesRef<*>?, DevmodeSize: ULong): Int = memScoped { IsValidDevmodeW(pDevmode?.getPointer(this), DevmodeSize) }

fun OpenPrinter2A(pPrinterName: CPointer<*>?, phPrinter: CPointer<*>?, pDefault: CPointer<*>?, pOptions: CPointer<*>?): Int = proc(procs, 135, "winspool.drv", "OpenPrinter2A").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pPrinterName), address(phPrinter), address(pDefault), address(pOptions))

fun OpenPrinter2A(pPrinterName: CValuesRef<*>?, phPrinter: CValuesRef<*>?, pDefault: CValuesRef<*>?, pOptions: CValuesRef<*>?): Int = memScoped { OpenPrinter2A(pPrinterName?.getPointer(this), phPrinter?.getPointer(this), pDefault?.getPointer(this), pOptions?.getPointer(this)) }

fun OpenPrinter2W(pPrinterName: CPointer<*>?, phPrinter: CPointer<*>?, pDefault: CPointer<*>?, pOptions: CPointer<*>?): Int = proc(procs, 136, "winspool.drv", "OpenPrinter2W").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pPrinterName), address(phPrinter), address(pDefault), address(pOptions))

fun OpenPrinter2W(pPrinterName: CValuesRef<*>?, phPrinter: CValuesRef<*>?, pDefault: CValuesRef<*>?, pOptions: CValuesRef<*>?): Int = memScoped { OpenPrinter2W(pPrinterName?.getPointer(this), phPrinter?.getPointer(this), pDefault?.getPointer(this), pOptions?.getPointer(this)) }

fun AddPrinterConnection2A(hWnd: CPointer<*>?, pszName: CPointer<*>?, dwLevel: UInt, pConnectionInfo: CPointer<*>?): Int = proc(procs, 137, "winspool.drv", "AddPrinterConnection2A").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hWnd), address(pszName), dwLevel.toInt(), address(pConnectionInfo))

fun AddPrinterConnection2A(hWnd: CValuesRef<*>?, pszName: CValuesRef<*>?, dwLevel: UInt, pConnectionInfo: CValuesRef<*>?): Int = memScoped { AddPrinterConnection2A(hWnd?.getPointer(this), pszName?.getPointer(this), dwLevel, pConnectionInfo?.getPointer(this)) }

fun AddPrinterConnection2W(hWnd: CPointer<*>?, pszName: CPointer<*>?, dwLevel: UInt, pConnectionInfo: CPointer<*>?): Int = proc(procs, 138, "winspool.drv", "AddPrinterConnection2W").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hWnd), address(pszName), dwLevel.toInt(), address(pConnectionInfo))

fun AddPrinterConnection2W(hWnd: CValuesRef<*>?, pszName: CValuesRef<*>?, dwLevel: UInt, pConnectionInfo: CValuesRef<*>?): Int = memScoped { AddPrinterConnection2W(hWnd?.getPointer(this), pszName?.getPointer(this), dwLevel, pConnectionInfo?.getPointer(this)) }

fun InstallPrinterDriverFromPackageA(pszServer: CPointer<*>?, pszInfPath: CPointer<*>?, pszDriverName: CPointer<*>?, pszEnvironment: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 139, "winspool.drv", "InstallPrinterDriverFromPackageA").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(pszServer), address(pszInfPath), address(pszDriverName), address(pszEnvironment), dwFlags.toInt())

fun InstallPrinterDriverFromPackageA(pszServer: CValuesRef<*>?, pszInfPath: CValuesRef<*>?, pszDriverName: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { InstallPrinterDriverFromPackageA(pszServer?.getPointer(this), pszInfPath?.getPointer(this), pszDriverName?.getPointer(this), pszEnvironment?.getPointer(this), dwFlags) }

fun InstallPrinterDriverFromPackageW(pszServer: CPointer<*>?, pszInfPath: CPointer<*>?, pszDriverName: CPointer<*>?, pszEnvironment: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 140, "winspool.drv", "InstallPrinterDriverFromPackageW").toCPointer<CFunction<(Long, Long, Long, Long, Int) -> Int>>()!!(address(pszServer), address(pszInfPath), address(pszDriverName), address(pszEnvironment), dwFlags.toInt())

fun InstallPrinterDriverFromPackageW(pszServer: CValuesRef<*>?, pszInfPath: CValuesRef<*>?, pszDriverName: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { InstallPrinterDriverFromPackageW(pszServer?.getPointer(this), pszInfPath?.getPointer(this), pszDriverName?.getPointer(this), pszEnvironment?.getPointer(this), dwFlags) }

fun UploadPrinterDriverPackageA(pszServer: CPointer<*>?, pszInfPath: CPointer<*>?, pszEnvironment: CPointer<*>?, dwFlags: UInt, hwnd: CPointer<*>?, pszDestInfPath: CPointer<*>?, pcchDestInfPath: CPointer<*>?): Int = proc(procs, 141, "winspool.drv", "UploadPrinterDriverPackageA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(pszServer), address(pszInfPath), address(pszEnvironment), dwFlags.toInt(), address(hwnd), address(pszDestInfPath), address(pcchDestInfPath))

fun UploadPrinterDriverPackageA(pszServer: CValuesRef<*>?, pszInfPath: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?, dwFlags: UInt, hwnd: CValuesRef<*>?, pszDestInfPath: CValuesRef<*>?, pcchDestInfPath: CValuesRef<*>?): Int = memScoped { UploadPrinterDriverPackageA(pszServer?.getPointer(this), pszInfPath?.getPointer(this), pszEnvironment?.getPointer(this), dwFlags, hwnd?.getPointer(this), pszDestInfPath?.getPointer(this), pcchDestInfPath?.getPointer(this)) }

fun UploadPrinterDriverPackageW(pszServer: CPointer<*>?, pszInfPath: CPointer<*>?, pszEnvironment: CPointer<*>?, dwFlags: UInt, hwnd: CPointer<*>?, pszDestInfPath: CPointer<*>?, pcchDestInfPath: CPointer<*>?): Int = proc(procs, 142, "winspool.drv", "UploadPrinterDriverPackageW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(pszServer), address(pszInfPath), address(pszEnvironment), dwFlags.toInt(), address(hwnd), address(pszDestInfPath), address(pcchDestInfPath))

fun UploadPrinterDriverPackageW(pszServer: CValuesRef<*>?, pszInfPath: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?, dwFlags: UInt, hwnd: CValuesRef<*>?, pszDestInfPath: CValuesRef<*>?, pcchDestInfPath: CValuesRef<*>?): Int = memScoped { UploadPrinterDriverPackageW(pszServer?.getPointer(this), pszInfPath?.getPointer(this), pszEnvironment?.getPointer(this), dwFlags, hwnd?.getPointer(this), pszDestInfPath?.getPointer(this), pcchDestInfPath?.getPointer(this)) }

fun GetCorePrinterDriversA(pszServer: CPointer<*>?, pszEnvironment: CPointer<*>?, pszzCoreDriverDependencies: CPointer<*>?, cCorePrinterDrivers: UInt, pCorePrinterDrivers: CPointer<*>?): Int = proc(procs, 143, "winspool.drv", "GetCorePrinterDriversA").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(pszServer), address(pszEnvironment), address(pszzCoreDriverDependencies), cCorePrinterDrivers.toInt(), address(pCorePrinterDrivers))

fun GetCorePrinterDriversA(pszServer: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?, pszzCoreDriverDependencies: CValuesRef<*>?, cCorePrinterDrivers: UInt, pCorePrinterDrivers: CValuesRef<*>?): Int = memScoped { GetCorePrinterDriversA(pszServer?.getPointer(this), pszEnvironment?.getPointer(this), pszzCoreDriverDependencies?.getPointer(this), cCorePrinterDrivers, pCorePrinterDrivers?.getPointer(this)) }

fun GetCorePrinterDriversW(pszServer: CPointer<*>?, pszEnvironment: CPointer<*>?, pszzCoreDriverDependencies: CPointer<*>?, cCorePrinterDrivers: UInt, pCorePrinterDrivers: CPointer<*>?): Int = proc(procs, 144, "winspool.drv", "GetCorePrinterDriversW").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(pszServer), address(pszEnvironment), address(pszzCoreDriverDependencies), cCorePrinterDrivers.toInt(), address(pCorePrinterDrivers))

fun GetCorePrinterDriversW(pszServer: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?, pszzCoreDriverDependencies: CValuesRef<*>?, cCorePrinterDrivers: UInt, pCorePrinterDrivers: CValuesRef<*>?): Int = memScoped { GetCorePrinterDriversW(pszServer?.getPointer(this), pszEnvironment?.getPointer(this), pszzCoreDriverDependencies?.getPointer(this), cCorePrinterDrivers, pCorePrinterDrivers?.getPointer(this)) }

fun CorePrinterDriverInstalledA(pszServer: CPointer<*>?, pszEnvironment: CPointer<*>?, CoreDriverGUID: CValue<GUID>, ftDriverDate: CValue<platform.windows.FILETIME>, dwlDriverVersion: ULong, pbDriverInstalled: CPointer<*>?): Int = memScoped { proc(procs, 145, "winspool.drv", "CorePrinterDriverInstalledA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszServer), address(pszEnvironment), byValue(CoreDriverGUID.getPointer(this), sizeOf<GUID>()), byValue(ftDriverDate.getPointer(this), sizeOf<platform.windows.FILETIME>()), dwlDriverVersion.toLong(), address(pbDriverInstalled)) }

fun CorePrinterDriverInstalledA(pszServer: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?, CoreDriverGUID: CValue<GUID>, ftDriverDate: CValue<platform.windows.FILETIME>, dwlDriverVersion: ULong, pbDriverInstalled: CValuesRef<*>?): Int = memScoped { CorePrinterDriverInstalledA(pszServer?.getPointer(this), pszEnvironment?.getPointer(this), CoreDriverGUID, ftDriverDate, dwlDriverVersion, pbDriverInstalled?.getPointer(this)) }

fun CorePrinterDriverInstalledW(pszServer: CPointer<*>?, pszEnvironment: CPointer<*>?, CoreDriverGUID: CValue<GUID>, ftDriverDate: CValue<platform.windows.FILETIME>, dwlDriverVersion: ULong, pbDriverInstalled: CPointer<*>?): Int = memScoped { proc(procs, 146, "winspool.drv", "CorePrinterDriverInstalledW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pszServer), address(pszEnvironment), byValue(CoreDriverGUID.getPointer(this), sizeOf<GUID>()), byValue(ftDriverDate.getPointer(this), sizeOf<platform.windows.FILETIME>()), dwlDriverVersion.toLong(), address(pbDriverInstalled)) }

fun CorePrinterDriverInstalledW(pszServer: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?, CoreDriverGUID: CValue<GUID>, ftDriverDate: CValue<platform.windows.FILETIME>, dwlDriverVersion: ULong, pbDriverInstalled: CValuesRef<*>?): Int = memScoped { CorePrinterDriverInstalledW(pszServer?.getPointer(this), pszEnvironment?.getPointer(this), CoreDriverGUID, ftDriverDate, dwlDriverVersion, pbDriverInstalled?.getPointer(this)) }

fun GetPrinterDriverPackagePathA(pszServer: CPointer<*>?, pszEnvironment: CPointer<*>?, pszLanguage: CPointer<*>?, pszPackageID: CPointer<*>?, pszDriverPackageCab: CPointer<*>?, cchDriverPackageCab: UInt, pcchRequiredSize: CPointer<*>?): Int = proc(procs, 147, "winspool.drv", "GetPrinterDriverPackagePathA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pszServer), address(pszEnvironment), address(pszLanguage), address(pszPackageID), address(pszDriverPackageCab), cchDriverPackageCab.toInt(), address(pcchRequiredSize))

fun GetPrinterDriverPackagePathA(pszServer: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?, pszLanguage: CValuesRef<*>?, pszPackageID: CValuesRef<*>?, pszDriverPackageCab: CValuesRef<*>?, cchDriverPackageCab: UInt, pcchRequiredSize: CValuesRef<*>?): Int = memScoped { GetPrinterDriverPackagePathA(pszServer?.getPointer(this), pszEnvironment?.getPointer(this), pszLanguage?.getPointer(this), pszPackageID?.getPointer(this), pszDriverPackageCab?.getPointer(this), cchDriverPackageCab, pcchRequiredSize?.getPointer(this)) }

fun GetPrinterDriverPackagePathW(pszServer: CPointer<*>?, pszEnvironment: CPointer<*>?, pszLanguage: CPointer<*>?, pszPackageID: CPointer<*>?, pszDriverPackageCab: CPointer<*>?, cchDriverPackageCab: UInt, pcchRequiredSize: CPointer<*>?): Int = proc(procs, 148, "winspool.drv", "GetPrinterDriverPackagePathW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(pszServer), address(pszEnvironment), address(pszLanguage), address(pszPackageID), address(pszDriverPackageCab), cchDriverPackageCab.toInt(), address(pcchRequiredSize))

fun GetPrinterDriverPackagePathW(pszServer: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?, pszLanguage: CValuesRef<*>?, pszPackageID: CValuesRef<*>?, pszDriverPackageCab: CValuesRef<*>?, cchDriverPackageCab: UInt, pcchRequiredSize: CValuesRef<*>?): Int = memScoped { GetPrinterDriverPackagePathW(pszServer?.getPointer(this), pszEnvironment?.getPointer(this), pszLanguage?.getPointer(this), pszPackageID?.getPointer(this), pszDriverPackageCab?.getPointer(this), cchDriverPackageCab, pcchRequiredSize?.getPointer(this)) }

fun DeletePrinterDriverPackageA(pszServer: CPointer<*>?, pszInfPath: CPointer<*>?, pszEnvironment: CPointer<*>?): Int = proc(procs, 149, "winspool.drv", "DeletePrinterDriverPackageA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pszServer), address(pszInfPath), address(pszEnvironment))

fun DeletePrinterDriverPackageA(pszServer: CValuesRef<*>?, pszInfPath: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?): Int = memScoped { DeletePrinterDriverPackageA(pszServer?.getPointer(this), pszInfPath?.getPointer(this), pszEnvironment?.getPointer(this)) }

fun DeletePrinterDriverPackageW(pszServer: CPointer<*>?, pszInfPath: CPointer<*>?, pszEnvironment: CPointer<*>?): Int = proc(procs, 150, "winspool.drv", "DeletePrinterDriverPackageW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pszServer), address(pszInfPath), address(pszEnvironment))

fun DeletePrinterDriverPackageW(pszServer: CValuesRef<*>?, pszInfPath: CValuesRef<*>?, pszEnvironment: CValuesRef<*>?): Int = memScoped { DeletePrinterDriverPackageW(pszServer?.getPointer(this), pszInfPath?.getPointer(this), pszEnvironment?.getPointer(this)) }

fun ReportJobProcessingProgress(printerHandle: CPointer<*>?, jobId: UInt, jobOperation: Int, jobProgress: Int): Int = proc(procs, 151, "winspool.drv", "ReportJobProcessingProgress").toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(printerHandle), jobId.toInt(), jobOperation, jobProgress)

fun ReportJobProcessingProgress(printerHandle: CValuesRef<*>?, jobId: UInt, jobOperation: Int, jobProgress: Int): Int = memScoped { ReportJobProcessingProgress(printerHandle?.getPointer(this), jobId, jobOperation, jobProgress) }

fun GetPrinterDriver2A(hWnd: CPointer<*>?, hPrinter: CValue<PRINTER_HANDLE>, pEnvironment: CPointer<*>?, Level: UInt, pDriverInfo: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 152, "winspool.drv", "GetPrinterDriver2A").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hWnd), byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pEnvironment), Level.toInt(), address(pDriverInfo), cbBuf.toInt(), address(pcbNeeded)) }

fun GetPrinterDriver2A(hWnd: CValuesRef<*>?, hPrinter: CValue<PRINTER_HANDLE>, pEnvironment: CValuesRef<*>?, Level: UInt, pDriverInfo: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetPrinterDriver2A(hWnd?.getPointer(this), hPrinter, pEnvironment?.getPointer(this), Level, pDriverInfo?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun GetPrinterDriver2W(hWnd: CPointer<*>?, hPrinter: CValue<PRINTER_HANDLE>, pEnvironment: CPointer<*>?, Level: UInt, pDriverInfo: CPointer<*>?, cbBuf: UInt, pcbNeeded: CPointer<*>?): Int = memScoped { proc(procs, 153, "winspool.drv", "GetPrinterDriver2W").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(hWnd), byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pEnvironment), Level.toInt(), address(pDriverInfo), cbBuf.toInt(), address(pcbNeeded)) }

fun GetPrinterDriver2W(hWnd: CValuesRef<*>?, hPrinter: CValue<PRINTER_HANDLE>, pEnvironment: CValuesRef<*>?, Level: UInt, pDriverInfo: CValuesRef<*>?, cbBuf: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetPrinterDriver2W(hWnd?.getPointer(this), hPrinter, pEnvironment?.getPointer(this), Level, pDriverInfo?.getPointer(this), cbBuf, pcbNeeded?.getPointer(this)) }

fun GetPrintExecutionData(pData: CPointer<*>?): Int = proc(procs, 154, "winspool.drv", "GetPrintExecutionData").toCPointer<CFunction<(Long) -> Int>>()!!(address(pData))

fun GetPrintExecutionData(pData: CValuesRef<*>?): Int = memScoped { GetPrintExecutionData(pData?.getPointer(this)) }

fun GetJobNamedPropertyValue(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pszName: CPointer<*>?, pValue: CPointer<*>?): UInt = memScoped { proc(procs, 155, "winspool.drv", "GetJobNamedPropertyValue").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt(), address(pszName), address(pValue)).toUInt() }

fun GetJobNamedPropertyValue(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pszName: CValuesRef<*>?, pValue: CValuesRef<*>?): UInt = memScoped { GetJobNamedPropertyValue(hPrinter, JobId, pszName?.getPointer(this), pValue?.getPointer(this)) }

fun FreePrintPropertyValue(pValue: CPointer<*>?): Unit = proc(procs, 156, "winspool.drv", "FreePrintPropertyValue").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pValue))

fun FreePrintPropertyValue(pValue: CValuesRef<*>?): Unit = memScoped { FreePrintPropertyValue(pValue?.getPointer(this)) }

fun FreePrintNamedPropertyArray(cProperties: UInt, ppProperties: CPointer<*>?): Unit = proc(procs, 157, "winspool.drv", "FreePrintNamedPropertyArray").toCPointer<CFunction<(Int, Long) -> Unit>>()!!(cProperties.toInt(), address(ppProperties))

fun FreePrintNamedPropertyArray(cProperties: UInt, ppProperties: CValuesRef<*>?): Unit = memScoped { FreePrintNamedPropertyArray(cProperties, ppProperties?.getPointer(this)) }

fun SetJobNamedProperty(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pProperty: CPointer<*>?): UInt = memScoped { proc(procs, 158, "winspool.drv", "SetJobNamedProperty").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt(), address(pProperty)).toUInt() }

fun SetJobNamedProperty(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pProperty: CValuesRef<*>?): UInt = memScoped { SetJobNamedProperty(hPrinter, JobId, pProperty?.getPointer(this)) }

fun DeleteJobNamedProperty(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pszName: CPointer<*>?): UInt = memScoped { proc(procs, 159, "winspool.drv", "DeleteJobNamedProperty").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt(), address(pszName)).toUInt() }

fun DeleteJobNamedProperty(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pszName: CValuesRef<*>?): UInt = memScoped { DeleteJobNamedProperty(hPrinter, JobId, pszName?.getPointer(this)) }

fun EnumJobNamedProperties(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pcProperties: CPointer<*>?, ppProperties: CPointer<*>?): UInt = memScoped { proc(procs, 160, "winspool.drv", "EnumJobNamedProperties").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt(), address(pcProperties), address(ppProperties)).toUInt() }

fun EnumJobNamedProperties(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pcProperties: CValuesRef<*>?, ppProperties: CValuesRef<*>?): UInt = memScoped { EnumJobNamedProperties(hPrinter, JobId, pcProperties?.getPointer(this), ppProperties?.getPointer(this)) }

fun GetPrintOutputInfo(hWnd: CPointer<*>?, pszPrinter: CPointer<*>?, phFile: CPointer<*>?, ppszOutputFile: CPointer<*>?): Int = proc(procs, 161, "winspool.drv", "GetPrintOutputInfo").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hWnd), address(pszPrinter), address(phFile), address(ppszOutputFile))

fun GetPrintOutputInfo(hWnd: CValuesRef<*>?, pszPrinter: CValuesRef<*>?, phFile: CValuesRef<*>?, ppszOutputFile: CValuesRef<*>?): Int = memScoped { GetPrintOutputInfo(hWnd?.getPointer(this), pszPrinter?.getPointer(this), phFile?.getPointer(this), ppszOutputFile?.getPointer(this)) }

fun DevQueryPrintEx(pDQPInfo: CPointer<*>?): Int = proc(procs, 162, "winspool.drv", "DevQueryPrintEx").toCPointer<CFunction<(Long) -> Int>>()!!(address(pDQPInfo))

fun DevQueryPrintEx(pDQPInfo: CValuesRef<*>?): Int = memScoped { DevQueryPrintEx(pDQPInfo?.getPointer(this)) }

fun RegisterForPrintAsyncNotifications(pszName: CPointer<*>?, pNotificationType: CPointer<*>?, eUserFilter: Int, eConversationStyle: Int, pCallback: CPointer<*>?, phNotify: CPointer<*>?): Int = proc(procs, 163, "winspool.drv", "RegisterForPrintAsyncNotifications").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(pszName), address(pNotificationType), eUserFilter, eConversationStyle, address(pCallback), address(phNotify))

fun RegisterForPrintAsyncNotifications(pszName: CValuesRef<*>?, pNotificationType: CValuesRef<*>?, eUserFilter: Int, eConversationStyle: Int, pCallback: CValuesRef<*>?, phNotify: CValuesRef<*>?): Int = memScoped { RegisterForPrintAsyncNotifications(pszName?.getPointer(this), pNotificationType?.getPointer(this), eUserFilter, eConversationStyle, pCallback?.getPointer(this), phNotify?.getPointer(this)) }

fun UnRegisterForPrintAsyncNotifications(param0: CPointer<*>?): Int = proc(procs, 164, "winspool.drv", "UnRegisterForPrintAsyncNotifications").toCPointer<CFunction<(Long) -> Int>>()!!(address(param0))

fun UnRegisterForPrintAsyncNotifications(param0: CValuesRef<*>?): Int = memScoped { UnRegisterForPrintAsyncNotifications(param0?.getPointer(this)) }

fun CreatePrintAsyncNotifyChannel(pszName: CPointer<*>?, pNotificationType: CPointer<*>?, eUserFilter: Int, eConversationStyle: Int, pCallback: CPointer<*>?, ppIAsynchNotification: CPointer<*>?): Int = proc(procs, 165, "winspool.drv", "CreatePrintAsyncNotifyChannel").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(pszName), address(pNotificationType), eUserFilter, eConversationStyle, address(pCallback), address(ppIAsynchNotification))

fun CreatePrintAsyncNotifyChannel(pszName: CValuesRef<*>?, pNotificationType: CValuesRef<*>?, eUserFilter: Int, eConversationStyle: Int, pCallback: CValuesRef<*>?, ppIAsynchNotification: CValuesRef<*>?): Int = memScoped { CreatePrintAsyncNotifyChannel(pszName?.getPointer(this), pNotificationType?.getPointer(this), eUserFilter, eConversationStyle, pCallback?.getPointer(this), ppIAsynchNotification?.getPointer(this)) }

fun RouterUnregisterForPrintAsyncNotifications(hNotify: CPointer<*>?): Int = proc(procs, 166, "SPOOLSS.dll", "RouterUnregisterForPrintAsyncNotifications").toCPointer<CFunction<(Long) -> Int>>()!!(address(hNotify))

fun RouterUnregisterForPrintAsyncNotifications(hNotify: CValuesRef<*>?): Int = memScoped { RouterUnregisterForPrintAsyncNotifications(hNotify?.getPointer(this)) }

fun RouterCreatePrintAsyncNotificationChannel(pName: CPointer<*>?, pNotificationType: CPointer<*>?, eNotifyFilter: Int, eConversationStyle: Int, pCallback: CPointer<*>?, ppIAsynchNotification: CPointer<*>?): Int = proc(procs, 167, "SPOOLSS.dll", "RouterCreatePrintAsyncNotificationChannel").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(pName), address(pNotificationType), eNotifyFilter, eConversationStyle, address(pCallback), address(ppIAsynchNotification))

fun RouterCreatePrintAsyncNotificationChannel(pName: CValuesRef<*>?, pNotificationType: CValuesRef<*>?, eNotifyFilter: Int, eConversationStyle: Int, pCallback: CValuesRef<*>?, ppIAsynchNotification: CValuesRef<*>?): Int = memScoped { RouterCreatePrintAsyncNotificationChannel(pName?.getPointer(this), pNotificationType?.getPointer(this), eNotifyFilter, eConversationStyle, pCallback?.getPointer(this), ppIAsynchNotification?.getPointer(this)) }

fun RouterGetPrintClassObject(pPrinter: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 168, "SPOOLSS.dll", "RouterGetPrintClassObject").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pPrinter), address(riid), address(ppv))

fun RouterGetPrintClassObject(pPrinter: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { RouterGetPrintClassObject(pPrinter?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun GdiGetSpoolFileHandle(pwszPrinterName: CPointer<*>?, pDevmode: CPointer<*>?, pwszDocName: CPointer<*>?): COpaquePointer? = proc(procs, 169, "GDI32.dll", "GdiGetSpoolFileHandle").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pwszPrinterName), address(pDevmode), address(pwszDocName)).toCPointer<COpaque>()

fun GdiGetSpoolFileHandle(pwszPrinterName: CValuesRef<*>?, pDevmode: CValuesRef<*>?, pwszDocName: CValuesRef<*>?): COpaquePointer? = memScoped { GdiGetSpoolFileHandle(pwszPrinterName?.getPointer(this), pDevmode?.getPointer(this), pwszDocName?.getPointer(this)) }

fun GdiDeleteSpoolFileHandle(SpoolFileHandle: CPointer<*>?): Int = proc(procs, 170, "GDI32.dll", "GdiDeleteSpoolFileHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(SpoolFileHandle))

fun GdiDeleteSpoolFileHandle(SpoolFileHandle: CValuesRef<*>?): Int = memScoped { GdiDeleteSpoolFileHandle(SpoolFileHandle?.getPointer(this)) }

fun GdiGetPageCount(SpoolFileHandle: CPointer<*>?): UInt = proc(procs, 171, "GDI32.dll", "GdiGetPageCount").toCPointer<CFunction<(Long) -> Int>>()!!(address(SpoolFileHandle)).toUInt()

fun GdiGetPageCount(SpoolFileHandle: CValuesRef<*>?): UInt = memScoped { GdiGetPageCount(SpoolFileHandle?.getPointer(this)) }

fun GdiGetDC(SpoolFileHandle: CPointer<*>?): COpaquePointer? = proc(procs, 172, "GDI32.dll", "GdiGetDC").toCPointer<CFunction<(Long) -> Long>>()!!(address(SpoolFileHandle)).toCPointer<COpaque>()

fun GdiGetDC(SpoolFileHandle: CValuesRef<*>?): COpaquePointer? = memScoped { GdiGetDC(SpoolFileHandle?.getPointer(this)) }

fun GdiGetPageHandle(SpoolFileHandle: CPointer<*>?, Page: UInt, pdwPageType: CPointer<*>?): COpaquePointer? = proc(procs, 173, "GDI32.dll", "GdiGetPageHandle").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(SpoolFileHandle), Page.toInt(), address(pdwPageType)).toCPointer<COpaque>()

fun GdiGetPageHandle(SpoolFileHandle: CValuesRef<*>?, Page: UInt, pdwPageType: CValuesRef<*>?): COpaquePointer? = memScoped { GdiGetPageHandle(SpoolFileHandle?.getPointer(this), Page, pdwPageType?.getPointer(this)) }

fun GdiStartDocEMF(SpoolFileHandle: CPointer<*>?, pDocInfo: CPointer<*>?): Int = proc(procs, 174, "GDI32.dll", "GdiStartDocEMF").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SpoolFileHandle), address(pDocInfo))

fun GdiStartDocEMF(SpoolFileHandle: CValuesRef<*>?, pDocInfo: CValuesRef<*>?): Int = memScoped { GdiStartDocEMF(SpoolFileHandle?.getPointer(this), pDocInfo?.getPointer(this)) }

fun GdiStartPageEMF(SpoolFileHandle: CPointer<*>?): Int = proc(procs, 175, "GDI32.dll", "GdiStartPageEMF").toCPointer<CFunction<(Long) -> Int>>()!!(address(SpoolFileHandle))

fun GdiStartPageEMF(SpoolFileHandle: CValuesRef<*>?): Int = memScoped { GdiStartPageEMF(SpoolFileHandle?.getPointer(this)) }

fun GdiPlayPageEMF(SpoolFileHandle: CPointer<*>?, hemf: CPointer<*>?, prectDocument: CPointer<*>?, prectBorder: CPointer<*>?, prectClip: CPointer<*>?): Int = proc(procs, 176, "GDI32.dll", "GdiPlayPageEMF").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(SpoolFileHandle), address(hemf), address(prectDocument), address(prectBorder), address(prectClip))

fun GdiPlayPageEMF(SpoolFileHandle: CValuesRef<*>?, hemf: CValuesRef<*>?, prectDocument: CValuesRef<*>?, prectBorder: CValuesRef<*>?, prectClip: CValuesRef<*>?): Int = memScoped { GdiPlayPageEMF(SpoolFileHandle?.getPointer(this), hemf?.getPointer(this), prectDocument?.getPointer(this), prectBorder?.getPointer(this), prectClip?.getPointer(this)) }

fun GdiEndPageEMF(SpoolFileHandle: CPointer<*>?, dwOptimization: UInt): Int = proc(procs, 177, "GDI32.dll", "GdiEndPageEMF").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(SpoolFileHandle), dwOptimization.toInt())

fun GdiEndPageEMF(SpoolFileHandle: CValuesRef<*>?, dwOptimization: UInt): Int = memScoped { GdiEndPageEMF(SpoolFileHandle?.getPointer(this), dwOptimization) }

fun GdiEndDocEMF(SpoolFileHandle: CPointer<*>?): Int = proc(procs, 178, "GDI32.dll", "GdiEndDocEMF").toCPointer<CFunction<(Long) -> Int>>()!!(address(SpoolFileHandle))

fun GdiEndDocEMF(SpoolFileHandle: CValuesRef<*>?): Int = memScoped { GdiEndDocEMF(SpoolFileHandle?.getPointer(this)) }

fun GdiGetDevmodeForPage(SpoolFileHandle: CPointer<*>?, dwPageNumber: UInt, pCurrDM: CPointer<*>?, pLastDM: CPointer<*>?): Int = proc(procs, 179, "GDI32.dll", "GdiGetDevmodeForPage").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(SpoolFileHandle), dwPageNumber.toInt(), address(pCurrDM), address(pLastDM))

fun GdiGetDevmodeForPage(SpoolFileHandle: CValuesRef<*>?, dwPageNumber: UInt, pCurrDM: CValuesRef<*>?, pLastDM: CValuesRef<*>?): Int = memScoped { GdiGetDevmodeForPage(SpoolFileHandle?.getPointer(this), dwPageNumber, pCurrDM?.getPointer(this), pLastDM?.getPointer(this)) }

fun GdiResetDCEMF(SpoolFileHandle: CPointer<*>?, pCurrDM: CPointer<*>?): Int = proc(procs, 180, "GDI32.dll", "GdiResetDCEMF").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(SpoolFileHandle), address(pCurrDM))

fun GdiResetDCEMF(SpoolFileHandle: CValuesRef<*>?, pCurrDM: CValuesRef<*>?): Int = memScoped { GdiResetDCEMF(SpoolFileHandle?.getPointer(this), pCurrDM?.getPointer(this)) }

fun GetJobAttributes(pPrinterName: CPointer<*>?, pDevmode: CPointer<*>?, pAttributeInfo: CPointer<*>?): Int = proc(procs, 181, "SPOOLSS.dll", "GetJobAttributes").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pPrinterName), address(pDevmode), address(pAttributeInfo))

fun GetJobAttributes(pPrinterName: CValuesRef<*>?, pDevmode: CValuesRef<*>?, pAttributeInfo: CValuesRef<*>?): Int = memScoped { GetJobAttributes(pPrinterName?.getPointer(this), pDevmode?.getPointer(this), pAttributeInfo?.getPointer(this)) }

fun GetJobAttributesEx(pPrinterName: CPointer<*>?, pDevmode: CPointer<*>?, dwLevel: UInt, pAttributeInfo: CPointer<*>?, nSize: UInt, dwFlags: UInt): Int = proc(procs, 182, "SPOOLSS.dll", "GetJobAttributesEx").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(pPrinterName), address(pDevmode), dwLevel.toInt(), address(pAttributeInfo), nSize.toInt(), dwFlags.toInt())

fun GetJobAttributesEx(pPrinterName: CValuesRef<*>?, pDevmode: CValuesRef<*>?, dwLevel: UInt, pAttributeInfo: CValuesRef<*>?, nSize: UInt, dwFlags: UInt): Int = memScoped { GetJobAttributesEx(pPrinterName?.getPointer(this), pDevmode?.getPointer(this), dwLevel, pAttributeInfo?.getPointer(this), nSize, dwFlags) }

fun CreatePrinterIC(hPrinter: CValue<PRINTER_HANDLE>, pDevMode: CPointer<*>?): COpaquePointer? = memScoped { proc(procs, 183, "winspool.drv", "CreatePrinterIC").toCPointer<CFunction<(Long, Long) -> Long>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pDevMode)).toCPointer<COpaque>() }

fun CreatePrinterIC(hPrinter: CValue<PRINTER_HANDLE>, pDevMode: CValuesRef<*>?): COpaquePointer? = memScoped { CreatePrinterIC(hPrinter, pDevMode?.getPointer(this)) }

fun PlayGdiScriptOnPrinterIC(hPrinterIC: CPointer<*>?, pIn: CPointer<*>?, cIn: UInt, pOut: CPointer<*>?, cOut: UInt, ul: UInt): Int = proc(procs, 184, "winspool.drv", "PlayGdiScriptOnPrinterIC").toCPointer<CFunction<(Long, Long, Int, Long, Int, Int) -> Int>>()!!(address(hPrinterIC), address(pIn), cIn.toInt(), address(pOut), cOut.toInt(), ul.toInt())

fun PlayGdiScriptOnPrinterIC(hPrinterIC: CValuesRef<*>?, pIn: CValuesRef<*>?, cIn: UInt, pOut: CValuesRef<*>?, cOut: UInt, ul: UInt): Int = memScoped { PlayGdiScriptOnPrinterIC(hPrinterIC?.getPointer(this), pIn?.getPointer(this), cIn, pOut?.getPointer(this), cOut, ul) }

fun DeletePrinterIC(hPrinterIC: CPointer<*>?): Int = proc(procs, 185, "winspool.drv", "DeletePrinterIC").toCPointer<CFunction<(Long) -> Int>>()!!(address(hPrinterIC))

fun DeletePrinterIC(hPrinterIC: CValuesRef<*>?): Int = memScoped { DeletePrinterIC(hPrinterIC?.getPointer(this)) }

fun DevQueryPrint(hPrinter: CValue<PRINTER_HANDLE>, pDevMode: CPointer<*>?, pResID: CPointer<*>?): Int = memScoped { proc(procs, 186, "winspool.drv", "DevQueryPrint").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pDevMode), address(pResID)) }

fun DevQueryPrint(hPrinter: CValue<PRINTER_HANDLE>, pDevMode: CValuesRef<*>?, pResID: CValuesRef<*>?): Int = memScoped { DevQueryPrint(hPrinter, pDevMode?.getPointer(this), pResID?.getPointer(this)) }

fun RevertToPrinterSelf(): COpaquePointer? = proc(procs, 187, "SPOOLSS.dll", "RevertToPrinterSelf").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun ImpersonatePrinterClient(hToken: CPointer<*>?): Int = proc(procs, 188, "SPOOLSS.dll", "ImpersonatePrinterClient").toCPointer<CFunction<(Long) -> Int>>()!!(address(hToken))

fun ImpersonatePrinterClient(hToken: CValuesRef<*>?): Int = memScoped { ImpersonatePrinterClient(hToken?.getPointer(this)) }

fun ReplyPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, fdwChangeFlags: UInt, pdwResult: CPointer<*>?, pPrinterNotifyInfo: CPointer<*>?): Int = memScoped { proc(procs, 189, "SPOOLSS.dll", "ReplyPrinterChangeNotification").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), fdwChangeFlags.toInt(), address(pdwResult), address(pPrinterNotifyInfo)) }

fun ReplyPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, fdwChangeFlags: UInt, pdwResult: CValuesRef<*>?, pPrinterNotifyInfo: CValuesRef<*>?): Int = memScoped { ReplyPrinterChangeNotification(hPrinter, fdwChangeFlags, pdwResult?.getPointer(this), pPrinterNotifyInfo?.getPointer(this)) }

fun ReplyPrinterChangeNotificationEx(hNotify: CPointer<*>?, dwColor: UInt, fdwFlags: UInt, pdwResult: CPointer<*>?, pPrinterNotifyInfo: CPointer<*>?): Int = proc(procs, 190, "SPOOLSS.dll", "ReplyPrinterChangeNotificationEx").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hNotify), dwColor.toInt(), fdwFlags.toInt(), address(pdwResult), address(pPrinterNotifyInfo))

fun ReplyPrinterChangeNotificationEx(hNotify: CValuesRef<*>?, dwColor: UInt, fdwFlags: UInt, pdwResult: CValuesRef<*>?, pPrinterNotifyInfo: CValuesRef<*>?): Int = memScoped { ReplyPrinterChangeNotificationEx(hNotify?.getPointer(this), dwColor, fdwFlags, pdwResult?.getPointer(this), pPrinterNotifyInfo?.getPointer(this)) }

fun PartialReplyPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, pDataSrc: CPointer<*>?): Int = memScoped { proc(procs, 191, "SPOOLSS.dll", "PartialReplyPrinterChangeNotification").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pDataSrc)) }

fun PartialReplyPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, pDataSrc: CValuesRef<*>?): Int = memScoped { PartialReplyPrinterChangeNotification(hPrinter, pDataSrc?.getPointer(this)) }

fun RouterAllocPrinterNotifyInfo(cPrinterNotifyInfoData: UInt): COpaquePointer? = proc(procs, 192, "SPOOLSS.dll", "RouterAllocPrinterNotifyInfo").toCPointer<CFunction<(Int) -> Long>>()!!(cPrinterNotifyInfoData.toInt()).toCPointer<COpaque>()

fun RouterFreePrinterNotifyInfo(pInfo: CPointer<*>?): Int = proc(procs, 193, "SPOOLSS.dll", "RouterFreePrinterNotifyInfo").toCPointer<CFunction<(Long) -> Int>>()!!(address(pInfo))

fun RouterFreePrinterNotifyInfo(pInfo: CValuesRef<*>?): Int = memScoped { RouterFreePrinterNotifyInfo(pInfo?.getPointer(this)) }

fun RouterAllocBidiResponseContainer(Count: UInt): COpaquePointer? = proc(procs, 194, "SPOOLSS.dll", "RouterAllocBidiResponseContainer").toCPointer<CFunction<(Int) -> Long>>()!!(Count.toInt()).toCPointer<COpaque>()

fun RouterAllocBidiMem(NumBytes: ULong): COpaquePointer? = proc(procs, 195, "SPOOLSS.dll", "RouterAllocBidiMem").toCPointer<CFunction<(Long) -> Long>>()!!(NumBytes.toLong()).toCPointer<COpaque>()

fun RouterFreeBidiResponseContainer(pData: CPointer<*>?): UInt = proc(procs, 196, "winspool.drv", "RouterFreeBidiResponseContainer").toCPointer<CFunction<(Long) -> Int>>()!!(address(pData)).toUInt()

fun RouterFreeBidiResponseContainer(pData: CValuesRef<*>?): UInt = memScoped { RouterFreeBidiResponseContainer(pData?.getPointer(this)) }

fun RouterFreeBidiMem(pMemPointer: CPointer<*>?): Unit = proc(procs, 197, "SPOOLSS.dll", "RouterFreeBidiMem").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pMemPointer))

fun RouterFreeBidiMem(pMemPointer: CValuesRef<*>?): Unit = memScoped { RouterFreeBidiMem(pMemPointer?.getPointer(this)) }

fun AppendPrinterNotifyInfoData(pInfoDest: CPointer<*>?, pDataSrc: CPointer<*>?, fdwFlags: UInt): Int = proc(procs, 198, "SPOOLSS.dll", "AppendPrinterNotifyInfoData").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pInfoDest), address(pDataSrc), fdwFlags.toInt())

fun AppendPrinterNotifyInfoData(pInfoDest: CValuesRef<*>?, pDataSrc: CValuesRef<*>?, fdwFlags: UInt): Int = memScoped { AppendPrinterNotifyInfoData(pInfoDest?.getPointer(this), pDataSrc?.getPointer(this), fdwFlags) }

fun CallRouterFindFirstPrinterChangeNotification(hPrinterRPC: CPointer<*>?, fdwFilterFlags: UInt, fdwOptions: UInt, hNotify: CPointer<*>?, pPrinterNotifyOptions: CPointer<*>?): UInt = proc(procs, 199, "SPOOLSS.dll", "CallRouterFindFirstPrinterChangeNotification").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hPrinterRPC), fdwFilterFlags.toInt(), fdwOptions.toInt(), address(hNotify), address(pPrinterNotifyOptions)).toUInt()

fun CallRouterFindFirstPrinterChangeNotification(hPrinterRPC: CValuesRef<*>?, fdwFilterFlags: UInt, fdwOptions: UInt, hNotify: CValuesRef<*>?, pPrinterNotifyOptions: CValuesRef<*>?): UInt = memScoped { CallRouterFindFirstPrinterChangeNotification(hPrinterRPC?.getPointer(this), fdwFilterFlags, fdwOptions, hNotify?.getPointer(this), pPrinterNotifyOptions?.getPointer(this)) }

fun ProvidorFindFirstPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, fdwFlags: UInt, fdwOptions: UInt, hNotify: CPointer<*>?, pPrinterNotifyOptions: CPointer<*>?, pvReserved1: CPointer<*>?): Int = memScoped { proc(procs, 200, "SPOOLSS.dll", "ProvidorFindFirstPrinterChangeNotification").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), fdwFlags.toInt(), fdwOptions.toInt(), address(hNotify), address(pPrinterNotifyOptions), address(pvReserved1)) }

fun ProvidorFindFirstPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, fdwFlags: UInt, fdwOptions: UInt, hNotify: CValuesRef<*>?, pPrinterNotifyOptions: CValuesRef<*>?, pvReserved1: CValuesRef<*>?): Int = memScoped { ProvidorFindFirstPrinterChangeNotification(hPrinter, fdwFlags, fdwOptions, hNotify?.getPointer(this), pPrinterNotifyOptions?.getPointer(this), pvReserved1?.getPointer(this)) }

fun ProvidorFindClosePrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>): Int = memScoped { proc(procs, 201, "SPOOLSS.dll", "ProvidorFindClosePrinterChangeNotification").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>())) }

fun SpoolerFindFirstPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, fdwFilterFlags: UInt, fdwOptions: UInt, pPrinterNotifyOptions: CPointer<*>?, pvReserved: CPointer<*>?, pNotificationConfig: CPointer<*>?, phNotify: CPointer<*>?, phEvent: CPointer<*>?): Int = memScoped { proc(procs, 202, "SPOOLSS.dll", "SpoolerFindFirstPrinterChangeNotification").toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), fdwFilterFlags.toInt(), fdwOptions.toInt(), address(pPrinterNotifyOptions), address(pvReserved), address(pNotificationConfig), address(phNotify), address(phEvent)) }

fun SpoolerFindFirstPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, fdwFilterFlags: UInt, fdwOptions: UInt, pPrinterNotifyOptions: CValuesRef<*>?, pvReserved: CValuesRef<*>?, pNotificationConfig: CValuesRef<*>?, phNotify: CValuesRef<*>?, phEvent: CValuesRef<*>?): Int = memScoped { SpoolerFindFirstPrinterChangeNotification(hPrinter, fdwFilterFlags, fdwOptions, pPrinterNotifyOptions?.getPointer(this), pvReserved?.getPointer(this), pNotificationConfig?.getPointer(this), phNotify?.getPointer(this), phEvent?.getPointer(this)) }

fun SpoolerFindNextPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, pfdwChange: CPointer<*>?, pPrinterNotifyOptions: CPointer<*>?, ppPrinterNotifyInfo: CPointer<*>?): Int = memScoped { proc(procs, 203, "SPOOLSS.dll", "SpoolerFindNextPrinterChangeNotification").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(pfdwChange), address(pPrinterNotifyOptions), address(ppPrinterNotifyInfo)) }

fun SpoolerFindNextPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, pfdwChange: CValuesRef<*>?, pPrinterNotifyOptions: CValuesRef<*>?, ppPrinterNotifyInfo: CValuesRef<*>?): Int = memScoped { SpoolerFindNextPrinterChangeNotification(hPrinter, pfdwChange?.getPointer(this), pPrinterNotifyOptions?.getPointer(this), ppPrinterNotifyInfo?.getPointer(this)) }

fun SpoolerRefreshPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, dwColor: UInt, pOptions: CPointer<*>?, ppInfo: CPointer<*>?): Int = memScoped { proc(procs, 204, "SPOOLSS.dll", "SpoolerRefreshPrinterChangeNotification").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), dwColor.toInt(), address(pOptions), address(ppInfo)) }

fun SpoolerRefreshPrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>, dwColor: UInt, pOptions: CValuesRef<*>?, ppInfo: CValuesRef<*>?): Int = memScoped { SpoolerRefreshPrinterChangeNotification(hPrinter, dwColor, pOptions?.getPointer(this), ppInfo?.getPointer(this)) }

fun SpoolerFreePrinterNotifyInfo(pInfo: CPointer<*>?): Unit = proc(procs, 205, "SPOOLSS.dll", "SpoolerFreePrinterNotifyInfo").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pInfo))

fun SpoolerFreePrinterNotifyInfo(pInfo: CValuesRef<*>?): Unit = memScoped { SpoolerFreePrinterNotifyInfo(pInfo?.getPointer(this)) }

fun SpoolerFindClosePrinterChangeNotification(hPrinter: CValue<PRINTER_HANDLE>): Int = memScoped { proc(procs, 206, "SPOOLSS.dll", "SpoolerFindClosePrinterChangeNotification").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>())) }

fun SpoolerCopyFileEvent(pszPrinterName: CPointer<*>?, pszKey: CPointer<*>?, dwCopyFileEvent: UInt): Int = proc(procs, 207, "mscms.dll", "SpoolerCopyFileEvent").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pszPrinterName), address(pszKey), dwCopyFileEvent.toInt())

fun SpoolerCopyFileEvent(pszPrinterName: CValuesRef<*>?, pszKey: CValuesRef<*>?, dwCopyFileEvent: UInt): Int = memScoped { SpoolerCopyFileEvent(pszPrinterName?.getPointer(this), pszKey?.getPointer(this), dwCopyFileEvent) }

fun GenerateCopyFilePaths(pszPrinterName: CPointer<*>?, pszDirectory: CPointer<*>?, pSplClientInfo: CPointer<*>?, dwLevel: UInt, pszSourceDir: CPointer<*>?, pcchSourceDirSize: CPointer<*>?, pszTargetDir: CPointer<*>?, pcchTargetDirSize: CPointer<*>?, dwFlags: UInt): UInt = proc(procs, 208, "mscms.dll", "GenerateCopyFilePaths").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long, Long, Int) -> Int>>()!!(address(pszPrinterName), address(pszDirectory), address(pSplClientInfo), dwLevel.toInt(), address(pszSourceDir), address(pcchSourceDirSize), address(pszTargetDir), address(pcchTargetDirSize), dwFlags.toInt()).toUInt()

fun GenerateCopyFilePaths(pszPrinterName: CValuesRef<*>?, pszDirectory: CValuesRef<*>?, pSplClientInfo: CValuesRef<*>?, dwLevel: UInt, pszSourceDir: CValuesRef<*>?, pcchSourceDirSize: CValuesRef<*>?, pszTargetDir: CValuesRef<*>?, pcchTargetDirSize: CValuesRef<*>?, dwFlags: UInt): UInt = memScoped { GenerateCopyFilePaths(pszPrinterName?.getPointer(this), pszDirectory?.getPointer(this), pSplClientInfo?.getPointer(this), dwLevel, pszSourceDir?.getPointer(this), pcchSourceDirSize?.getPointer(this), pszTargetDir?.getPointer(this), pcchTargetDirSize?.getPointer(this), dwFlags) }

fun SplPromptUIInUsersSession(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pUIParams: CPointer<*>?, pResponse: CPointer<*>?): Int = memScoped { proc(procs, 209, "SPOOLSS.dll", "SplPromptUIInUsersSession").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt(), address(pUIParams), address(pResponse)) }

fun SplPromptUIInUsersSession(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pUIParams: CValuesRef<*>?, pResponse: CValuesRef<*>?): Int = memScoped { SplPromptUIInUsersSession(hPrinter, JobId, pUIParams?.getPointer(this), pResponse?.getPointer(this)) }

fun SplIsSessionZero(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pIsSessionZero: CPointer<*>?): UInt = memScoped { proc(procs, 210, "SPOOLSS.dll", "SplIsSessionZero").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), JobId.toInt(), address(pIsSessionZero)).toUInt() }

fun SplIsSessionZero(hPrinter: CValue<PRINTER_HANDLE>, JobId: UInt, pIsSessionZero: CValuesRef<*>?): UInt = memScoped { SplIsSessionZero(hPrinter, JobId, pIsSessionZero?.getPointer(this)) }

fun AddPrintDeviceObject(hPrinter: CValue<PRINTER_HANDLE>, phDeviceObject: CPointer<*>?): Int = memScoped { proc(procs, 211, "SPOOLSS.dll", "AddPrintDeviceObject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(phDeviceObject)) }

fun AddPrintDeviceObject(hPrinter: CValue<PRINTER_HANDLE>, phDeviceObject: CValuesRef<*>?): Int = memScoped { AddPrintDeviceObject(hPrinter, phDeviceObject?.getPointer(this)) }

fun UpdatePrintDeviceObject(hPrinter: CValue<PRINTER_HANDLE>, hDeviceObject: CPointer<*>?): Int = memScoped { proc(procs, 212, "SPOOLSS.dll", "UpdatePrintDeviceObject").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(hPrinter.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(hDeviceObject)) }

fun UpdatePrintDeviceObject(hPrinter: CValue<PRINTER_HANDLE>, hDeviceObject: CValuesRef<*>?): Int = memScoped { UpdatePrintDeviceObject(hPrinter, hDeviceObject?.getPointer(this)) }

fun RemovePrintDeviceObject(hDeviceObject: CPointer<*>?): Int = proc(procs, 213, "SPOOLSS.dll", "RemovePrintDeviceObject").toCPointer<CFunction<(Long) -> Int>>()!!(address(hDeviceObject))

fun RemovePrintDeviceObject(hDeviceObject: CValuesRef<*>?): Int = memScoped { RemovePrintDeviceObject(hDeviceObject?.getPointer(this)) }

class BIDI_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        var bData: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var iData: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var sData: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var fData: Float
            get() = memberAt<FloatVar>(0L).value
            set(value) {
                memberAt<FloatVar>(0L).value = value
            }
        val biData: BINARY_CONTAINER get() = memberAt(0L)
    }

    var dwBidiType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val u: _u_e__Union get() = memberAt(8L)
}

class BIDI_REQUEST_CONTAINER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val aData: CPointer<BIDI_REQUEST_DATA> get() = arrayMemberAt(16L)
}

class BIDI_REQUEST_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwReqNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pSchema: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val data: BIDI_DATA get() = memberAt(16L)
}

class BIDI_RESPONSE_CONTAINER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val aData: CPointer<BIDI_RESPONSE_DATA> get() = arrayMemberAt(16L)
}

class BIDI_RESPONSE_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwResult: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwReqNumber: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pSchema: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val data: BIDI_DATA get() = memberAt(16L)
}

typealias BIDI_TYPE = Int

const val BIDI_NULL: Int = 0

const val BIDI_INT: Int = 1

const val BIDI_FLOAT: Int = 2

const val BIDI_BOOL: Int = 3

const val BIDI_STRING: Int = 4

const val BIDI_TEXT: Int = 5

const val BIDI_ENUM: Int = 6

const val BIDI_BLOB: Int = 7

class BINARY_CONTAINER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbBuf: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

val BidiRequest: CValue<GUID> get() = guidOf(0xb9162a23u, 0x45f9u, 0x47ccu, 0x80f5fe0fe9b9e1a2uL)

val BidiRequestContainer: CValue<GUID> get() = guidOf(0xfc5b8a24u, 0xdb05u, 0x4a01u, 0x838822edf6c2bbbauL)

val BidiSpl: CValue<GUID> get() = guidOf(0x2a614240u, 0xa4c5u, 0x4c33u, 0xbd871bc709331639uL)

class BranchOfficeJobData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    class _JobInfo_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(88, 8)

        val LogJobPrinted: BranchOfficeJobDataPrinted get() = memberAt(0L)
        val LogJobRendered: BranchOfficeJobDataRendered get() = memberAt(0L)
        val LogJobError: BranchOfficeJobDataError get() = memberAt(0L)
        val LogPipelineFailed: BranchOfficeJobDataPipelineFailed get() = memberAt(0L)
        val LogOfflineFileFull: BranchOfficeLogOfflineFileFull get() = memberAt(0L)
    }

    var eEventType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val JobInfo: _JobInfo_e__Union get() = memberAt(8L)
}

class BranchOfficeJobDataContainer(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var cJobDataEntries: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val JobData: CPointer<BranchOfficeJobData> get() = arrayMemberAt(8L)
}

class BranchOfficeJobDataError(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var LastError: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pDocumentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var TotalSize: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var PrintedSize: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var TotalPages: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var PrintedPages: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pJobError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pErrorDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class BranchOfficeJobDataPipelineFailed(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pDocumentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pExtraErrorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class BranchOfficeJobDataPrinted(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var Status: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pDocumentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pPortName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var Size: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var TotalPages: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class BranchOfficeJobDataRendered(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Size: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var ICMMethod: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Color: Short
        get() = memberAt<ShortVar>(12L).value
        set(value) {
            memberAt<ShortVar>(12L).value = value
        }
    var PrintQuality: Short
        get() = memberAt<ShortVar>(14L).value
        set(value) {
            memberAt<ShortVar>(14L).value = value
        }
    var YResolution: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
    var Copies: Short
        get() = memberAt<ShortVar>(18L).value
        set(value) {
            memberAt<ShortVar>(18L).value = value
        }
    var TTOption: Short
        get() = memberAt<ShortVar>(20L).value
        set(value) {
            memberAt<ShortVar>(20L).value = value
        }
}

class BranchOfficeLogOfflineFileFull(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class COMPROPSHEETUI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var hInstCaller: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pCallerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var UserData: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnCallBack: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pOptItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDlgPage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cOptItem: UShort
        get() = memberAt<UShortVar>(64L).value
        set(value) {
            memberAt<UShortVar>(64L).value = value
        }
    var cDlgPage: UShort
        get() = memberAt<UShortVar>(66L).value
        set(value) {
            memberAt<UShortVar>(66L).value = value
        }
    var IconID: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var pOptItemName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var CallerVersion: UShort
        get() = memberAt<UShortVar>(88L).value
        set(value) {
            memberAt<UShortVar>(88L).value = value
        }
    var OptItemVersion: UShort
        get() = memberAt<UShortVar>(90L).value
        set(value) {
            memberAt<UShortVar>(90L).value = value
        }
    val dwReserved: CPointer<ULongVar> get() = arrayMemberAt(96L)
}

class CONFIG_INFO_DATA_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(132, 4)

    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
}

class CORE_PRINTER_DRIVERA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(296, 8)

    val CoreDriverGUID: GUID get() = memberAt(0L)
    val ftDriverDate: platform.windows.FILETIME get() = memberAt(16L)
    var dwlDriverVersion: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val szPackageID: CPointer<ByteVar> get() = arrayMemberAt(32L)
}

class CORE_PRINTER_DRIVERW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(552, 8)

    val CoreDriverGUID: GUID get() = memberAt(0L)
    val ftDriverDate: platform.windows.FILETIME get() = memberAt(16L)
    var dwlDriverVersion: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val szPackageID: CPointer<UShortVar> get() = arrayMemberAt(32L)
}

class CPSUICBPARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var OldSel: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var pOldSel: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reason: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var hDlg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pOptItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cOptItem: UShort
        get() = memberAt<UShortVar>(24L).value
        set(value) {
            memberAt<UShortVar>(24L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
    var pCurItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(40L)
    var UserData: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var Result: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
}

class CPSUIDATABLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class CUSTOMSIZEPARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwOrder: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lMinVal: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lMaxVal: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class DATATYPES_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DATATYPES_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DATA_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwSignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wSize: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wDataID: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var dwDataSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class DELETE_PORT_DATA_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(236, 4)

    val psztPortName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(128L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(228L).value
        set(value) {
            memberAt<UIntVar>(228L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(232L).value
        set(value) {
            memberAt<UIntVar>(232L).value = value
        }
}

class DEVICEPROPERTYHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var hPrinter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DEVQUERYPRINT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Level: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var hPrinter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pszErrorStr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var cchErrorStr: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var cchNeeded: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class DLGPAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var DlgTemplateID: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var hDlgTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var DlgProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pTabName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var IconID: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
}

class DOCEVENT_CREATEDCPRE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pszDriver: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszDevice: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pdm: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var bIC: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class DOCEVENT_ESCAPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var iEscape: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var cjInput: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var pvInData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DOCEVENT_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cElementsAllocated: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var cElementsNeeded: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cElementsReturned: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val aDocEventCall: CPointer<UIntVar> get() = arrayMemberAt(16L)
}

class DOCUMENTPROPERTYHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var hPrinter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pszPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pdmIn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pdmOut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var cbOut: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var fMode: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

class DOC_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pDocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pOutputFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DOC_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pDocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pOutputFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DOC_INFO_2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pDocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pOutputFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwMode: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class DOC_INFO_2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pDocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pOutputFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwMode: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class DOC_INFO_3A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pDocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pOutputFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DOC_INFO_3W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pDocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pOutputFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DOC_INFO_INTERNAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var pDocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pOutputFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var bLowILJob: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var hTokenLowIL: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class DRIVER_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DRIVER_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DRIVER_INFO_2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DRIVER_INFO_2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class DRIVER_INFO_3A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDependentFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDefaultDataType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class DRIVER_INFO_3W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDependentFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDefaultDataType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
}

class DRIVER_INFO_4A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDependentFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDefaultDataType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszzPreviousNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class DRIVER_INFO_4W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDependentFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDefaultDataType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszzPreviousNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class DRIVER_INFO_5A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwDriverAttributes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwConfigVersion: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwDriverVersion: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class DRIVER_INFO_5W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var dwDriverAttributes: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwConfigVersion: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwDriverVersion: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
}

class DRIVER_INFO_6A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDependentFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDefaultDataType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszzPreviousNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val ftDriverDate: platform.windows.FILETIME get() = memberAt(88L)
    var dwlDriverVersion: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var pszMfgName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pszOEMUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pszHardwareID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var pszProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class DRIVER_INFO_6W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDependentFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDefaultDataType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszzPreviousNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val ftDriverDate: platform.windows.FILETIME get() = memberAt(88L)
    var dwlDriverVersion: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var pszMfgName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pszOEMUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pszHardwareID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var pszProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class DRIVER_INFO_8A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDependentFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDefaultDataType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszzPreviousNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val ftDriverDate: platform.windows.FILETIME get() = memberAt(88L)
    var dwlDriverVersion: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var pszMfgName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pszOEMUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pszHardwareID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var pszProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var pszPrintProcessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var pszVendorSetup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var pszzColorProfiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var pszInfPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var dwPrinterDriverAttributes: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var pszzCoreDriverDependencies: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    val ftMinInboxDriverVerDate: platform.windows.FILETIME get() = memberAt(184L)
    var dwlMinInboxDriverVerVersion: ULong
        get() = memberAt<ULongVar>(192L).value
        set(value) {
            memberAt<ULongVar>(192L).value = value
        }
}

class DRIVER_INFO_8W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(200, 8)

    var cVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDependentFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDefaultDataType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pszzPreviousNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    val ftDriverDate: platform.windows.FILETIME get() = memberAt(88L)
    var dwlDriverVersion: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var pszMfgName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pszOEMUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pszHardwareID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var pszProvider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var pszPrintProcessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var pszVendorSetup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var pszzColorProfiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var pszInfPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var dwPrinterDriverAttributes: UInt
        get() = memberAt<UIntVar>(168L).value
        set(value) {
            memberAt<UIntVar>(168L).value = value
        }
    var pszzCoreDriverDependencies: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    val ftMinInboxDriverVerDate: platform.windows.FILETIME get() = memberAt(184L)
    var dwlMinInboxDriverVerVersion: ULong
        get() = memberAt<ULongVar>(192L).value
        set(value) {
            memberAt<ULongVar>(192L).value = value
        }
}

class DRIVER_UPGRADE_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pOldDriverDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DRIVER_UPGRADE_INFO_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pOldDriverDirectory: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cVersion: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pDriverPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pDataFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pConfigFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDependentFiles: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pDefaultDataType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pszzPreviousNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

typealias EATTRIBUTE_DATATYPE = Int

const val kADT_UNKNOWN: Int = 0

const val kADT_BOOL: Int = 1

const val kADT_INT: Int = 2

const val kADT_LONG: Int = 3

const val kADT_DWORD: Int = 4

const val kADT_ASCII: Int = 5

const val kADT_UNICODE: Int = 6

const val kADT_BINARY: Int = 7

const val kADT_SIZE: Int = 8

const val kADT_RECT: Int = 9

const val kADT_CUSTOMSIZEPARAMS: Int = 10

typealias EBranchOfficeJobEventType = Int

const val kInvalidJobState: Int = 0

const val kLogJobPrinted: Int = 1

const val kLogJobRendered: Int = 2

const val kLogJobError: Int = 3

const val kLogJobPipelineError: Int = 4

const val kLogOfflineFileFull: Int = 5

typealias EPrintPropertyType = Int

const val kPropertyTypeString: Int = 1

const val kPropertyTypeInt32: Int = 2

const val kPropertyTypeInt64: Int = 3

const val kPropertyTypeByte: Int = 4

const val kPropertyTypeTime: Int = 5

const val kPropertyTypeDevMode: Int = 6

const val kPropertyTypeSD: Int = 7

const val kPropertyTypeNotificationReply: Int = 8

const val kPropertyTypeNotificationOptions: Int = 9

const val kPropertyTypeBuffer: Int = 10

typealias EPrintXPSJobOperation = Int

const val kJobProduction: Int = 1

const val kJobConsumption: Int = 2

typealias EPrintXPSJobProgress = Int

const val kAddingDocumentSequence: Int = 0

const val kDocumentSequenceAdded: Int = 1

const val kAddingFixedDocument: Int = 2

const val kFixedDocumentAdded: Int = 3

const val kAddingFixedPage: Int = 4

const val kFixedPageAdded: Int = 5

const val kResourceAdded: Int = 6

const val kFontAdded: Int = 7

const val kImageAdded: Int = 8

const val kXpsDocumentCommitted: Int = 9

class EXTCHKBOX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var pTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pSeparator: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pCheckedName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var IconID: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    val wReserved: CPointer<UShortVar> get() = arrayMemberAt(40L)
    val dwReserved: CPointer<ULongVar> get() = arrayMemberAt(48L)
}

class EXTPUSH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var DlgProc: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pfnCallBack: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var DlgTemplateID: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var hDlgTemplate: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var pTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(16L)
    var IconID: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(32L)
    val dwReserved: CPointer<ULongVar> get() = arrayMemberAt(40L)
}

class EXTTEXTMETRIC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(52, 2)

    var emSize: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var emPointSize: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    var emOrientation: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
    var emMasterHeight: Short
        get() = memberAt<ShortVar>(6L).value
        set(value) {
            memberAt<ShortVar>(6L).value = value
        }
    var emMinScale: Short
        get() = memberAt<ShortVar>(8L).value
        set(value) {
            memberAt<ShortVar>(8L).value = value
        }
    var emMaxScale: Short
        get() = memberAt<ShortVar>(10L).value
        set(value) {
            memberAt<ShortVar>(10L).value = value
        }
    var emMasterUnits: Short
        get() = memberAt<ShortVar>(12L).value
        set(value) {
            memberAt<ShortVar>(12L).value = value
        }
    var emCapHeight: Short
        get() = memberAt<ShortVar>(14L).value
        set(value) {
            memberAt<ShortVar>(14L).value = value
        }
    var emXHeight: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
    var emLowerCaseAscent: Short
        get() = memberAt<ShortVar>(18L).value
        set(value) {
            memberAt<ShortVar>(18L).value = value
        }
    var emLowerCaseDescent: Short
        get() = memberAt<ShortVar>(20L).value
        set(value) {
            memberAt<ShortVar>(20L).value = value
        }
    var emSlant: Short
        get() = memberAt<ShortVar>(22L).value
        set(value) {
            memberAt<ShortVar>(22L).value = value
        }
    var emSuperScript: Short
        get() = memberAt<ShortVar>(24L).value
        set(value) {
            memberAt<ShortVar>(24L).value = value
        }
    var emSubScript: Short
        get() = memberAt<ShortVar>(26L).value
        set(value) {
            memberAt<ShortVar>(26L).value = value
        }
    var emSuperScriptSize: Short
        get() = memberAt<ShortVar>(28L).value
        set(value) {
            memberAt<ShortVar>(28L).value = value
        }
    var emSubScriptSize: Short
        get() = memberAt<ShortVar>(30L).value
        set(value) {
            memberAt<ShortVar>(30L).value = value
        }
    var emUnderlineOffset: Short
        get() = memberAt<ShortVar>(32L).value
        set(value) {
            memberAt<ShortVar>(32L).value = value
        }
    var emUnderlineWidth: Short
        get() = memberAt<ShortVar>(34L).value
        set(value) {
            memberAt<ShortVar>(34L).value = value
        }
    var emDoubleUpperUnderlineOffset: Short
        get() = memberAt<ShortVar>(36L).value
        set(value) {
            memberAt<ShortVar>(36L).value = value
        }
    var emDoubleLowerUnderlineOffset: Short
        get() = memberAt<ShortVar>(38L).value
        set(value) {
            memberAt<ShortVar>(38L).value = value
        }
    var emDoubleUpperUnderlineWidth: Short
        get() = memberAt<ShortVar>(40L).value
        set(value) {
            memberAt<ShortVar>(40L).value = value
        }
    var emDoubleLowerUnderlineWidth: Short
        get() = memberAt<ShortVar>(42L).value
        set(value) {
            memberAt<ShortVar>(42L).value = value
        }
    var emStrikeOutOffset: Short
        get() = memberAt<ShortVar>(44L).value
        set(value) {
            memberAt<ShortVar>(44L).value = value
        }
    var emStrikeOutWidth: Short
        get() = memberAt<ShortVar>(46L).value
        set(value) {
            memberAt<ShortVar>(46L).value = value
        }
    var emKernPairs: UShort
        get() = memberAt<UShortVar>(48L).value
        set(value) {
            memberAt<UShortVar>(48L).value = value
        }
    var emKernTracks: UShort
        get() = memberAt<UShortVar>(50L).value
        set(value) {
            memberAt<UShortVar>(50L).value = value
        }
}

typealias EXpsCompressionOptions = Int

const val Compression_NotCompressed: Int = 0

const val Compression_Normal: Int = 1

const val Compression_Small: Int = 2

const val Compression_Fast: Int = 3

typealias EXpsFontOptions = Int

const val Font_Normal: Int = 0

const val Font_Obfusticate: Int = 1

typealias EXpsFontRestriction = Int

const val Xps_Restricted_Font_Installable: Int = 0

const val Xps_Restricted_Font_NoEmbedding: Int = 2

const val Xps_Restricted_Font_PreviewPrint: Int = 4

const val Xps_Restricted_Font_Editable: Int = 8

typealias EXpsJobConsumption = Int

const val XpsJob_DocumentSequenceAdded: Int = 0

const val XpsJob_FixedDocumentAdded: Int = 1

const val XpsJob_FixedPageAdded: Int = 2

class FINDPRINTERCHANGENOTIFICATION_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class FORM_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Size: platform.windows.SIZE get() = memberAt(16L)
    val ImageableArea: platform.windows.RECTL get() = memberAt(24L)
}

class FORM_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Size: platform.windows.SIZE get() = memberAt(16L)
    val ImageableArea: platform.windows.RECTL get() = memberAt(24L)
}

class FORM_INFO_2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Size: platform.windows.SIZE get() = memberAt(16L)
    val ImageableArea: platform.windows.RECTL get() = memberAt(24L)
    var pKeyword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var StringType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pMuiDll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwResourceId: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var wLangId: UShort
        get() = memberAt<UShortVar>(80L).value
        set(value) {
            memberAt<UShortVar>(80L).value = value
        }
}

class FORM_INFO_2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val Size: platform.windows.SIZE get() = memberAt(16L)
    val ImageableArea: platform.windows.RECTL get() = memberAt(24L)
    var pKeyword: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var StringType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var pMuiDll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwResourceId: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pDisplayName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var wLangId: UShort
        get() = memberAt<UShortVar>(80L).value
        set(value) {
            memberAt<UShortVar>(80L).value = value
        }
}

class GLYPHRUN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var wcLow: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wGlyphCount: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

private fun abiIAsyncGetSendNotificationCookie_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IAsyncGetSendNotificationCookie(ptr: COpaquePointer) : IPrintAsyncCookie(ptr) {
    fun FinishAsyncCallWithData(param0: CPointer<*>?, param1: Int): Int = checkHresult(abiIAsyncGetSendNotificationCookie_5(ptr, param0, param1))
    fun FinishAsyncCallWithData(param0: CValuesRef<*>?, param1: Int): Int = memScoped { FinishAsyncCallWithData(param0?.getPointer(this), param1) }
}

private fun abiIAsyncGetSrvReferralCookie_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAsyncGetSrvReferralCookie_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAsyncGetSrvReferralCookie_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IAsyncGetSrvReferralCookie(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FinishAsyncCall(param0: Int): Int = checkHresult(abiIAsyncGetSrvReferralCookie_3(ptr, param0))
    fun CancelAsyncCall(param0: Int): Int = checkHresult(abiIAsyncGetSrvReferralCookie_4(ptr, param0))
    fun FinishAsyncCallWithData(param0: CPointer<*>?): Int = checkHresult(abiIAsyncGetSrvReferralCookie_5(ptr, param0))
    fun FinishAsyncCallWithData(param0: CValuesRef<*>?): Int = memScoped { FinishAsyncCallWithData(param0?.getPointer(this)) }
}

private fun abiIBidiAsyncNotifyChannel_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBidiAsyncNotifyChannel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBidiAsyncNotifyChannel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBidiAsyncNotifyChannel_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBidiAsyncNotifyChannel_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBidiAsyncNotifyChannel(ptr: COpaquePointer) : IPrintAsyncNotifyChannel(ptr) {
    fun CreateNotificationChannel(): Int = checkHresult(abiIBidiAsyncNotifyChannel_5(ptr))
    fun GetPrintName(param0: CPointer<*>?): Int = checkHresult(abiIBidiAsyncNotifyChannel_6(ptr, param0))
    fun GetPrintName(param0: CValuesRef<*>?): Int = memScoped { GetPrintName(param0?.getPointer(this)) }
    fun GetChannelNotificationType(param0: CPointer<*>?): Int = checkHresult(abiIBidiAsyncNotifyChannel_7(ptr, param0))
    fun GetChannelNotificationType(param0: CValuesRef<*>?): Int = memScoped { GetChannelNotificationType(param0?.getPointer(this)) }
    fun AsyncGetNotificationSendResponse(param0: CPointer<*>?, param1: CPointer<*>?): Int = checkHresult(abiIBidiAsyncNotifyChannel_8(ptr, param0, param1))
    fun AsyncGetNotificationSendResponse(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { AsyncGetNotificationSendResponse(param0?.getPointer(this), param1?.getPointer(this)) }
    fun AsyncCloseChannel(param0: CPointer<*>?, param1: CPointer<*>?): Int = checkHresult(abiIBidiAsyncNotifyChannel_9(ptr, param0, param1))
    fun AsyncCloseChannel(param0: CValuesRef<*>?, param1: CValuesRef<*>?): Int = memScoped { AsyncCloseChannel(param0?.getPointer(this), param1?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x532818f7u, 0x921bu, 0x4fb2u, 0xbff82f4fd52ebebfuL)
    }
}

interface IBidiAsyncNotifyChannelImpl : IPrintAsyncNotifyChannelImpl {
    fun CreateNotificationChannel(): Int
    fun GetPrintName(param0: COpaquePointer?): Int
    fun GetChannelNotificationType(param0: COpaquePointer?): Int
    fun AsyncGetNotificationSendResponse(param0: COpaquePointer?, param1: COpaquePointer?): Int
    fun AsyncCloseChannel(param0: COpaquePointer?, param1: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x532818f7u, 0x921bu, 0x4fb2u, 0xbff82f4fd52ebebfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x532818f7u, 0x921bu, 0x4fb2u, 0xbff82f4fd52ebebfuL), guidOf(0x4a5031b1u, 0x1f3fu, 0x4db0u, 0xa4624530ed8b0451uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBidiAsyncNotifyChannelImpl).SendNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBidiAsyncNotifyChannelImpl).CloseChannel(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBidiAsyncNotifyChannelImpl).CreateNotificationChannel() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBidiAsyncNotifyChannelImpl).GetPrintName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBidiAsyncNotifyChannelImpl).GetChannelNotificationType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBidiAsyncNotifyChannelImpl).AsyncGetNotificationSendResponse(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBidiAsyncNotifyChannelImpl).AsyncCloseChannel(a0, a1) } },
            ))
        }
    }
}

private fun abiIBidiRequest_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBidiRequest_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIBidiRequest_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBidiRequest_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIBidiRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBidiRequest(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSchema(pszSchema: CPointer<*>?): Int = checkHresult(abiIBidiRequest_3(ptr, pszSchema))
    fun SetSchema(pszSchema: CValuesRef<*>?): Int = memScoped { SetSchema(pszSchema?.getPointer(this)) }
    fun SetInputData(dwType: UInt, pData: CPointer<*>?, uSize: UInt): Int = checkHresult(abiIBidiRequest_4(ptr, dwType, pData, uSize))
    fun SetInputData(dwType: UInt, pData: CValuesRef<*>?, uSize: UInt): Int = memScoped { SetInputData(dwType, pData?.getPointer(this), uSize) }
    fun GetResult(phr: CPointer<*>?): Int = checkHresult(abiIBidiRequest_5(ptr, phr))
    fun GetResult(phr: CValuesRef<*>?): Int = memScoped { GetResult(phr?.getPointer(this)) }
    fun GetOutputData(dwIndex: UInt, ppszSchema: CPointer<*>?, pdwType: CPointer<*>?, ppData: CPointer<*>?, uSize: CPointer<*>?): Int = checkHresult(abiIBidiRequest_6(ptr, dwIndex, ppszSchema, pdwType, ppData, uSize))
    fun GetOutputData(dwIndex: UInt, ppszSchema: CValuesRef<*>?, pdwType: CValuesRef<*>?, ppData: CValuesRef<*>?, uSize: CValuesRef<*>?): Int = memScoped { GetOutputData(dwIndex, ppszSchema?.getPointer(this), pdwType?.getPointer(this), ppData?.getPointer(this), uSize?.getPointer(this)) }
    fun GetEnumCount(pdwTotal: CPointer<*>?): Int = checkHresult(abiIBidiRequest_7(ptr, pdwTotal))
    fun GetEnumCount(pdwTotal: CValuesRef<*>?): Int = memScoped { GetEnumCount(pdwTotal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f348bd7u, 0x4b47u, 0x4755u, 0x8a9d0f422df3dc89uL)
    }
}

interface IBidiRequestImpl {
    fun SetSchema(pszSchema: COpaquePointer?): Int
    fun SetInputData(dwType: UInt, pData: COpaquePointer?, uSize: UInt): Int
    fun GetResult(phr: COpaquePointer?): Int
    fun GetOutputData(dwIndex: UInt, ppszSchema: COpaquePointer?, pdwType: COpaquePointer?, ppData: COpaquePointer?, uSize: COpaquePointer?): Int
    fun GetEnumCount(pdwTotal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8f348bd7u, 0x4b47u, 0x4755u, 0x8a9d0f422df3dc89uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8f348bd7u, 0x4b47u, 0x4755u, 0x8a9d0f422df3dc89uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBidiRequestImpl).SetSchema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IBidiRequestImpl).SetInputData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBidiRequestImpl).GetResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IBidiRequestImpl).GetOutputData(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBidiRequestImpl).GetEnumCount(a0) } },
            ))
        }
    }
}

private fun abiIBidiRequestContainer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBidiRequestContainer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBidiRequestContainer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBidiRequestContainer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddRequest(pRequest: CPointer<*>?): Int = checkHresult(abiIBidiRequestContainer_3(ptr, pRequest))
    fun AddRequest(pRequest: CValuesRef<*>?): Int = memScoped { AddRequest(pRequest?.getPointer(this)) }
    fun GetEnumObject(ppenum: CPointer<*>?): Int = checkHresult(abiIBidiRequestContainer_4(ptr, ppenum))
    fun GetEnumObject(ppenum: CValuesRef<*>?): Int = memScoped { GetEnumObject(ppenum?.getPointer(this)) }
    fun GetRequestCount(puCount: CPointer<*>?): Int = checkHresult(abiIBidiRequestContainer_5(ptr, puCount))
    fun GetRequestCount(puCount: CValuesRef<*>?): Int = memScoped { GetRequestCount(puCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd752f6c0u, 0x94a8u, 0x4275u, 0xa77d8f1d1a1121aeuL)
    }
}

interface IBidiRequestContainerImpl {
    fun AddRequest(pRequest: COpaquePointer?): Int
    fun GetEnumObject(ppenum: COpaquePointer?): Int
    fun GetRequestCount(puCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd752f6c0u, 0x94a8u, 0x4275u, 0xa77d8f1d1a1121aeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd752f6c0u, 0x94a8u, 0x4275u, 0xa77d8f1d1a1121aeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBidiRequestContainerImpl).AddRequest(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBidiRequestContainerImpl).GetEnumObject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBidiRequestContainerImpl).GetRequestCount(a0) } },
            ))
        }
    }
}

private fun abiIBidiSpl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIBidiSpl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBidiSpl_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBidiSpl_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBidiSpl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BindDevice(pszDeviceName: CPointer<*>?, dwAccess: UInt): Int = checkHresult(abiIBidiSpl_3(ptr, pszDeviceName, dwAccess))
    fun BindDevice(pszDeviceName: CValuesRef<*>?, dwAccess: UInt): Int = memScoped { BindDevice(pszDeviceName?.getPointer(this), dwAccess) }
    fun UnbindDevice(): Int = checkHresult(abiIBidiSpl_4(ptr))
    fun SendRecv(pszAction: CPointer<*>?, pRequest: CPointer<*>?): Int = checkHresult(abiIBidiSpl_5(ptr, pszAction, pRequest))
    fun SendRecv(pszAction: CValuesRef<*>?, pRequest: CValuesRef<*>?): Int = memScoped { SendRecv(pszAction?.getPointer(this), pRequest?.getPointer(this)) }
    fun MultiSendRecv(pszAction: CPointer<*>?, pRequestContainer: CPointer<*>?): Int = checkHresult(abiIBidiSpl_6(ptr, pszAction, pRequestContainer))
    fun MultiSendRecv(pszAction: CValuesRef<*>?, pRequestContainer: CValuesRef<*>?): Int = memScoped { MultiSendRecv(pszAction?.getPointer(this), pRequestContainer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd580dc0eu, 0xde39u, 0x4649u, 0xbaa8bf0b85a03a97uL)
    }
}

interface IBidiSplImpl {
    fun BindDevice(pszDeviceName: COpaquePointer?, dwAccess: UInt): Int
    fun UnbindDevice(): Int
    fun SendRecv(pszAction: COpaquePointer?, pRequest: COpaquePointer?): Int
    fun MultiSendRecv(pszAction: COpaquePointer?, pRequestContainer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd580dc0eu, 0xde39u, 0x4649u, 0xbaa8bf0b85a03a97uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd580dc0eu, 0xde39u, 0x4649u, 0xbaa8bf0b85a03a97uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IBidiSplImpl).BindDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBidiSplImpl).UnbindDevice() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBidiSplImpl).SendRecv(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBidiSplImpl).MultiSendRecv(a0, a1) } },
            ))
        }
    }
}

private fun abiIBidiSpl2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIBidiSpl2_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBidiSpl2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBidiSpl2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IBidiSpl2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun BindDevice(pszDeviceName: CPointer<*>?, dwAccess: UInt): Int = checkHresult(abiIBidiSpl2_3(ptr, pszDeviceName, dwAccess))
    fun BindDevice(pszDeviceName: CValuesRef<*>?, dwAccess: UInt): Int = memScoped { BindDevice(pszDeviceName?.getPointer(this), dwAccess) }
    fun UnbindDevice(): Int = checkHresult(abiIBidiSpl2_4(ptr))
    fun SendRecvXMLString(bstrRequest: CPointer<*>?, pbstrResponse: CPointer<*>?): Int = checkHresult(abiIBidiSpl2_5(ptr, bstrRequest, pbstrResponse))
    fun SendRecvXMLString(bstrRequest: CValuesRef<*>?, pbstrResponse: CValuesRef<*>?): Int = memScoped { SendRecvXMLString(bstrRequest?.getPointer(this), pbstrResponse?.getPointer(this)) }
    fun SendRecvXMLStream(pSRequest: CPointer<*>?, ppSResponse: CPointer<*>?): Int = checkHresult(abiIBidiSpl2_6(ptr, pSRequest, ppSResponse))
    fun SendRecvXMLStream(pSRequest: CValuesRef<*>?, ppSResponse: CValuesRef<*>?): Int = memScoped { SendRecvXMLStream(pSRequest?.getPointer(this), ppSResponse?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8f51b8u, 0x8273u, 0x4906u, 0x8e7bbe453ffd2e2buL)
    }
}

interface IBidiSpl2Impl {
    fun BindDevice(pszDeviceName: COpaquePointer?, dwAccess: UInt): Int
    fun UnbindDevice(): Int
    fun SendRecvXMLString(bstrRequest: COpaquePointer?, pbstrResponse: COpaquePointer?): Int
    fun SendRecvXMLStream(pSRequest: COpaquePointer?, ppSResponse: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8f51b8u, 0x8273u, 0x4906u, 0x8e7bbe453ffd2e2buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe8f51b8u, 0x8273u, 0x4906u, 0x8e7bbe453ffd2e2buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IBidiSpl2Impl).BindDevice(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IBidiSpl2Impl).UnbindDevice() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBidiSpl2Impl).SendRecvXMLString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IBidiSpl2Impl).SendRecvXMLStream(a0, a1) } },
            ))
        }
    }
}

private fun abiIFixedDocument_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFixedDocument_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFixedDocument_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFixedDocument(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUri(uri: CPointer<*>?): Int = checkHresult(abiIFixedDocument_3(ptr, uri))
    fun GetUri(uri: CValuesRef<*>?): Int = memScoped { GetUri(uri?.getPointer(this)) }
    fun GetPrintTicket(ppPrintTicket: CPointer<*>?): Int = checkHresult(abiIFixedDocument_4(ptr, ppPrintTicket))
    fun GetPrintTicket(ppPrintTicket: CValuesRef<*>?): Int = memScoped { GetPrintTicket(ppPrintTicket?.getPointer(this)) }
    fun SetPrintTicket(pPrintTicket: CPointer<*>?): Int = checkHresult(abiIFixedDocument_5(ptr, pPrintTicket))
    fun SetPrintTicket(pPrintTicket: CValuesRef<*>?): Int = memScoped { SetPrintTicket(pPrintTicket?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf222ca9fu, 0x9968u, 0x4db9u, 0x81bdabaebf15f93fuL)
    }
}

interface IFixedDocumentImpl {
    fun GetUri(uri: COpaquePointer?): Int
    fun GetPrintTicket(ppPrintTicket: COpaquePointer?): Int
    fun SetPrintTicket(pPrintTicket: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf222ca9fu, 0x9968u, 0x4db9u, 0x81bdabaebf15f93fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf222ca9fu, 0x9968u, 0x4db9u, 0x81bdabaebf15f93fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedDocumentImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedDocumentImpl).GetPrintTicket(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedDocumentImpl).SetPrintTicket(a0) } },
            ))
        }
    }
}

private fun abiIFixedDocumentSequence_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFixedDocumentSequence_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFixedDocumentSequence_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFixedDocumentSequence(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUri(uri: CPointer<*>?): Int = checkHresult(abiIFixedDocumentSequence_3(ptr, uri))
    fun GetUri(uri: CValuesRef<*>?): Int = memScoped { GetUri(uri?.getPointer(this)) }
    fun GetPrintTicket(ppPrintTicket: CPointer<*>?): Int = checkHresult(abiIFixedDocumentSequence_4(ptr, ppPrintTicket))
    fun GetPrintTicket(ppPrintTicket: CValuesRef<*>?): Int = memScoped { GetPrintTicket(ppPrintTicket?.getPointer(this)) }
    fun SetPrintTicket(pPrintTicket: CPointer<*>?): Int = checkHresult(abiIFixedDocumentSequence_5(ptr, pPrintTicket))
    fun SetPrintTicket(pPrintTicket: CValuesRef<*>?): Int = memScoped { SetPrintTicket(pPrintTicket?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8028d181u, 0x2c32u, 0x4249u, 0x84931bfb22045574uL)
    }
}

interface IFixedDocumentSequenceImpl {
    fun GetUri(uri: COpaquePointer?): Int
    fun GetPrintTicket(ppPrintTicket: COpaquePointer?): Int
    fun SetPrintTicket(pPrintTicket: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8028d181u, 0x2c32u, 0x4249u, 0x84931bfb22045574uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8028d181u, 0x2c32u, 0x4249u, 0x84931bfb22045574uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedDocumentSequenceImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedDocumentSequenceImpl).GetPrintTicket(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedDocumentSequenceImpl).SetPrintTicket(a0) } },
            ))
        }
    }
}

private fun abiIFixedPage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFixedPage_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFixedPage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFixedPage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFixedPage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFixedPage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFixedPage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IFixedPage(ptr: COpaquePointer) : IPartBase(ptr) {
    fun GetPrintTicket(ppPrintTicket: CPointer<*>?): Int = checkHresult(abiIFixedPage_7(ptr, ppPrintTicket))
    fun GetPrintTicket(ppPrintTicket: CValuesRef<*>?): Int = memScoped { GetPrintTicket(ppPrintTicket?.getPointer(this)) }
    fun GetPagePart(uri: CPointer<*>?, ppUnk: CPointer<*>?): Int = checkHresult(abiIFixedPage_8(ptr, uri, ppUnk))
    fun GetPagePart(uri: CValuesRef<*>?, ppUnk: CValuesRef<*>?): Int = memScoped { GetPagePart(uri?.getPointer(this), ppUnk?.getPointer(this)) }
    fun GetWriteStream(ppWriteStream: CPointer<*>?): Int = checkHresult(abiIFixedPage_9(ptr, ppWriteStream))
    fun GetWriteStream(ppWriteStream: CValuesRef<*>?): Int = memScoped { GetWriteStream(ppWriteStream?.getPointer(this)) }
    fun SetPrintTicket(ppPrintTicket: CPointer<*>?): Int = checkHresult(abiIFixedPage_10(ptr, ppPrintTicket))
    fun SetPrintTicket(ppPrintTicket: CValuesRef<*>?): Int = memScoped { SetPrintTicket(ppPrintTicket?.getPointer(this)) }
    fun SetPagePart(pUnk: CPointer<*>?): Int = checkHresult(abiIFixedPage_11(ptr, pUnk))
    fun SetPagePart(pUnk: CValuesRef<*>?): Int = memScoped { SetPagePart(pUnk?.getPointer(this)) }
    fun DeleteResource(uri: CPointer<*>?): Int = checkHresult(abiIFixedPage_12(ptr, uri))
    fun DeleteResource(uri: CValuesRef<*>?): Int = memScoped { DeleteResource(uri?.getPointer(this)) }
    fun GetXpsPartIterator(pXpsPartIt: CPointer<*>?): Int = checkHresult(abiIFixedPage_13(ptr, pXpsPartIt))
    fun GetXpsPartIterator(pXpsPartIt: CValuesRef<*>?): Int = memScoped { GetXpsPartIterator(pXpsPartIt?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d9f6448u, 0x7e95u, 0x4cb5u, 0x94fb0180c2883a57uL)
    }
}

interface IFixedPageImpl : IPartBaseImpl {
    fun GetPrintTicket(ppPrintTicket: COpaquePointer?): Int
    fun GetPagePart(uri: COpaquePointer?, ppUnk: COpaquePointer?): Int
    fun GetWriteStream(ppWriteStream: COpaquePointer?): Int
    fun SetPrintTicket(ppPrintTicket: COpaquePointer?): Int
    fun SetPagePart(pUnk: COpaquePointer?): Int
    fun DeleteResource(uri: COpaquePointer?): Int
    fun GetXpsPartIterator(pXpsPartIt: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d9f6448u, 0x7e95u, 0x4cb5u, 0x94fb0180c2883a57uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d9f6448u, 0x7e95u, 0x4cb5u, 0x94fb0180c2883a57uL), guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedPageImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedPageImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedPageImpl).GetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IFixedPageImpl).SetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedPageImpl).GetPrintTicket(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFixedPageImpl).GetPagePart(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedPageImpl).GetWriteStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedPageImpl).SetPrintTicket(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedPageImpl).SetPagePart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedPageImpl).DeleteResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFixedPageImpl).GetXpsPartIterator(a0) } },
            ))
        }
    }
}

private fun abiIImgCreateErrorInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IImgCreateErrorInfo(ptr: COpaquePointer) : windows.win32.system.ole.ICreateErrorInfo(ptr) {
    fun AttachToErrorInfo(pErrorInfo: CPointer<*>?): Int = checkHresult(abiIImgCreateErrorInfo_8(ptr, pErrorInfo))
    fun AttachToErrorInfo(pErrorInfo: CValuesRef<*>?): Int = memScoped { AttachToErrorInfo(pErrorInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c55a64cu, 0x7cdu, 0x4fb5u, 0x90f7b753d91f0c9euL)
    }
}

interface IImgCreateErrorInfoImpl : windows.win32.system.ole.ICreateErrorInfoImpl {
    fun AttachToErrorInfo(pErrorInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c55a64cu, 0x7cdu, 0x4fb5u, 0x90f7b753d91f0c9euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1c55a64cu, 0x7cdu, 0x4fb5u, 0x90f7b753d91f0c9euL), guidOf(0x22f03340u, 0x547du, 0x101bu, 0x8e6508002b2bd119uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgCreateErrorInfoImpl).SetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgCreateErrorInfoImpl).SetSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgCreateErrorInfoImpl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgCreateErrorInfoImpl).SetHelpFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IImgCreateErrorInfoImpl).SetHelpContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgCreateErrorInfoImpl).AttachToErrorInfo(a0) } },
            ))
        }
    }
}

private fun abiIImgErrorInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImgErrorInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImgErrorInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImgErrorInfo_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIImgErrorInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImgErrorInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIImgErrorInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IImgErrorInfo(ptr: COpaquePointer) : windows.win32.system.com.IErrorInfo(ptr) {
    fun GetDeveloperDescription(pbstrDevDescription: CPointer<*>?): Int = checkHresult(abiIImgErrorInfo_8(ptr, pbstrDevDescription))
    fun GetDeveloperDescription(pbstrDevDescription: CValuesRef<*>?): Int = memScoped { GetDeveloperDescription(pbstrDevDescription?.getPointer(this)) }
    fun GetUserErrorId(pErrorId: CPointer<*>?): Int = checkHresult(abiIImgErrorInfo_9(ptr, pErrorId))
    fun GetUserErrorId(pErrorId: CValuesRef<*>?): Int = memScoped { GetUserErrorId(pErrorId?.getPointer(this)) }
    fun GetUserParameterCount(pcUserParams: CPointer<*>?): Int = checkHresult(abiIImgErrorInfo_10(ptr, pcUserParams))
    fun GetUserParameterCount(pcUserParams: CValuesRef<*>?): Int = memScoped { GetUserParameterCount(pcUserParams?.getPointer(this)) }
    fun GetUserParameter(cParam: UInt, pbstrParam: CPointer<*>?): Int = checkHresult(abiIImgErrorInfo_11(ptr, cParam, pbstrParam))
    fun GetUserParameter(cParam: UInt, pbstrParam: CValuesRef<*>?): Int = memScoped { GetUserParameter(cParam, pbstrParam?.getPointer(this)) }
    fun GetUserFallback(pbstrFallback: CPointer<*>?): Int = checkHresult(abiIImgErrorInfo_12(ptr, pbstrFallback))
    fun GetUserFallback(pbstrFallback: CValuesRef<*>?): Int = memScoped { GetUserFallback(pbstrFallback?.getPointer(this)) }
    fun GetExceptionId(pExceptionId: CPointer<*>?): Int = checkHresult(abiIImgErrorInfo_13(ptr, pExceptionId))
    fun GetExceptionId(pExceptionId: CValuesRef<*>?): Int = memScoped { GetExceptionId(pExceptionId?.getPointer(this)) }
    fun DetachErrorInfo(pErrorInfo: CPointer<*>?): Int = checkHresult(abiIImgErrorInfo_14(ptr, pErrorInfo))
    fun DetachErrorInfo(pErrorInfo: CValuesRef<*>?): Int = memScoped { DetachErrorInfo(pErrorInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bce4eceu, 0xd30eu, 0x445au, 0x94236829be945ad8uL)
    }
}

interface IImgErrorInfoImpl : windows.win32.system.com.IErrorInfoImpl {
    fun GetDeveloperDescription(pbstrDevDescription: COpaquePointer?): Int
    fun GetUserErrorId(pErrorId: COpaquePointer?): Int
    fun GetUserParameterCount(pcUserParams: COpaquePointer?): Int
    fun GetUserParameter(cParam: UInt, pbstrParam: COpaquePointer?): Int
    fun GetUserFallback(pbstrFallback: COpaquePointer?): Int
    fun GetExceptionId(pExceptionId: COpaquePointer?): Int
    fun DetachErrorInfo(pErrorInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bce4eceu, 0xd30eu, 0x445au, 0x94236829be945ad8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2bce4eceu, 0xd30eu, 0x445au, 0x94236829be945ad8uL), guidOf(0x1cf2b120u, 0x547du, 0x101bu, 0x8e6508002b2bd119uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetGUID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetSource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetHelpFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetHelpContext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetDeveloperDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetUserErrorId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetUserParameterCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetUserParameter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetUserFallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).GetExceptionId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IImgErrorInfoImpl).DetachErrorInfo(a0) } },
            ))
        }
    }
}

private fun abiIInterFilterCommunicator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIInterFilterCommunicator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IInterFilterCommunicator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RequestReader(ppIReader: CPointer<*>?): Int = checkHresult(abiIInterFilterCommunicator_3(ptr, ppIReader))
    fun RequestReader(ppIReader: CValuesRef<*>?): Int = memScoped { RequestReader(ppIReader?.getPointer(this)) }
    fun RequestWriter(ppIWriter: CPointer<*>?): Int = checkHresult(abiIInterFilterCommunicator_4(ptr, ppIWriter))
    fun RequestWriter(ppIWriter: CValuesRef<*>?): Int = memScoped { RequestWriter(ppIWriter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4daf1e69u, 0x81fdu, 0x462du, 0x940f8cd3ddf56fcauL)
    }
}

interface IInterFilterCommunicatorImpl {
    fun RequestReader(ppIReader: COpaquePointer?): Int
    fun RequestWriter(ppIWriter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4daf1e69u, 0x81fdu, 0x462du, 0x940f8cd3ddf56fcauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4daf1e69u, 0x81fdu, 0x462du, 0x940f8cd3ddf56fcauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInterFilterCommunicatorImpl).RequestReader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IInterFilterCommunicatorImpl).RequestWriter(a0) } },
            ))
        }
    }
}

class INSERTPSUIPAGE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Type: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Mode: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var dwData1: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var dwData2: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var dwData3: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class INVOC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var loOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

private fun abiIPartBase_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPartBase_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPartBase_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPartBase_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPartBase(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUri(uri: CPointer<*>?): Int = checkHresult(abiIPartBase_3(ptr, uri))
    fun GetUri(uri: CValuesRef<*>?): Int = memScoped { GetUri(uri?.getPointer(this)) }
    fun GetStream(ppStream: CPointer<*>?): Int = checkHresult(abiIPartBase_4(ptr, ppStream))
    fun GetStream(ppStream: CValuesRef<*>?): Int = memScoped { GetStream(ppStream?.getPointer(this)) }
    fun GetPartCompression(pCompression: CPointer<*>?): Int = checkHresult(abiIPartBase_5(ptr, pCompression))
    fun GetPartCompression(pCompression: CValuesRef<*>?): Int = memScoped { GetPartCompression(pCompression?.getPointer(this)) }
    fun SetPartCompression(compression: Int): Int = checkHresult(abiIPartBase_6(ptr, compression))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)
    }
}

interface IPartBaseImpl {
    fun GetUri(uri: COpaquePointer?): Int
    fun GetStream(ppStream: COpaquePointer?): Int
    fun GetPartCompression(pCompression: COpaquePointer?): Int
    fun SetPartCompression(compression: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartBaseImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartBaseImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartBaseImpl).GetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPartBaseImpl).SetPartCompression(a0) } },
            ))
        }
    }
}

open class IPartColorProfile(ptr: COpaquePointer) : IPartBase(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63cca95bu, 0x7d18u, 0x4762u, 0xb15e98658693d24auL)
    }
}

interface IPartColorProfileImpl : IPartBaseImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63cca95bu, 0x7d18u, 0x4762u, 0xb15e98658693d24auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x63cca95bu, 0x7d18u, 0x4762u, 0xb15e98658693d24auL), guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartColorProfileImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartColorProfileImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartColorProfileImpl).GetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPartColorProfileImpl).SetPartCompression(a0) } },
            ))
        }
    }
}

private fun abiIPartDiscardControl_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPartDiscardControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDiscardProperties(uriSentinelPage: CPointer<*>?, uriPartToDiscard: CPointer<*>?): Int = checkHresult(abiIPartDiscardControl_3(ptr, uriSentinelPage, uriPartToDiscard))
    fun GetDiscardProperties(uriSentinelPage: CValuesRef<*>?, uriPartToDiscard: CValuesRef<*>?): Int = memScoped { GetDiscardProperties(uriSentinelPage?.getPointer(this), uriPartToDiscard?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc350c00u, 0x95bu, 0x42a5u, 0xbf0fc8780edadb3cuL)
    }
}

interface IPartDiscardControlImpl {
    fun GetDiscardProperties(uriSentinelPage: COpaquePointer?, uriPartToDiscard: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc350c00u, 0x95bu, 0x42a5u, 0xbf0fc8780edadb3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcc350c00u, 0x95bu, 0x42a5u, 0xbf0fc8780edadb3cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPartDiscardControlImpl).GetDiscardProperties(a0, a1) } },
            ))
        }
    }
}

private fun abiIPartFont_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPartFont_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPartFont_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPartFont(ptr: COpaquePointer) : IPartBase(ptr) {
    fun GetFontProperties(pContentType: CPointer<*>?, pFontOptions: CPointer<*>?): Int = checkHresult(abiIPartFont_7(ptr, pContentType, pFontOptions))
    fun GetFontProperties(pContentType: CValuesRef<*>?, pFontOptions: CValuesRef<*>?): Int = memScoped { GetFontProperties(pContentType?.getPointer(this), pFontOptions?.getPointer(this)) }
    fun SetFontContent(pContentType: CPointer<*>?): Int = checkHresult(abiIPartFont_8(ptr, pContentType))
    fun SetFontContent(pContentType: CValuesRef<*>?): Int = memScoped { SetFontContent(pContentType?.getPointer(this)) }
    fun SetFontOptions(options: Int): Int = checkHresult(abiIPartFont_9(ptr, options))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe07fe0abu, 0x1124u, 0x43d0u, 0xa865e8ffb6a3ea82uL)
    }
}

interface IPartFontImpl : IPartBaseImpl {
    fun GetFontProperties(pContentType: COpaquePointer?, pFontOptions: COpaquePointer?): Int
    fun SetFontContent(pContentType: COpaquePointer?): Int
    fun SetFontOptions(options: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe07fe0abu, 0x1124u, 0x43d0u, 0xa865e8ffb6a3ea82uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe07fe0abu, 0x1124u, 0x43d0u, 0xa865e8ffb6a3ea82uL), guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartFontImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartFontImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartFontImpl).GetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPartFontImpl).SetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPartFontImpl).GetFontProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartFontImpl).SetFontContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPartFontImpl).SetFontOptions(a0) } },
            ))
        }
    }
}

private fun abiIPartFont2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPartFont2(ptr: COpaquePointer) : IPartFont(ptr) {
    fun GetFontRestriction(pRestriction: CPointer<*>?): Int = checkHresult(abiIPartFont2_10(ptr, pRestriction))
    fun GetFontRestriction(pRestriction: CValuesRef<*>?): Int = memScoped { GetFontRestriction(pRestriction?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x511e025fu, 0xd6cbu, 0x43beu, 0xbf6563fe88515a39uL)
    }
}

interface IPartFont2Impl : IPartFontImpl {
    fun GetFontRestriction(pRestriction: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x511e025fu, 0xd6cbu, 0x43beu, 0xbf6563fe88515a39uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x511e025fu, 0xd6cbu, 0x43beu, 0xbf6563fe88515a39uL), guidOf(0xe07fe0abu, 0x1124u, 0x43d0u, 0xa865e8ffb6a3ea82uL), guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartFont2Impl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartFont2Impl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartFont2Impl).GetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPartFont2Impl).SetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPartFont2Impl).GetFontProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartFont2Impl).SetFontContent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPartFont2Impl).SetFontOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartFont2Impl).GetFontRestriction(a0) } },
            ))
        }
    }
}

private fun abiIPartImage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPartImage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPartImage(ptr: COpaquePointer) : IPartBase(ptr) {
    fun GetImageProperties(pContentType: CPointer<*>?): Int = checkHresult(abiIPartImage_7(ptr, pContentType))
    fun GetImageProperties(pContentType: CValuesRef<*>?): Int = memScoped { GetImageProperties(pContentType?.getPointer(this)) }
    fun SetImageContent(pContentType: CPointer<*>?): Int = checkHresult(abiIPartImage_8(ptr, pContentType))
    fun SetImageContent(pContentType: CValuesRef<*>?): Int = memScoped { SetImageContent(pContentType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x725f2e3cu, 0x401au, 0x4705u, 0x9de0fe6f1353b87fuL)
    }
}

interface IPartImageImpl : IPartBaseImpl {
    fun GetImageProperties(pContentType: COpaquePointer?): Int
    fun SetImageContent(pContentType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x725f2e3cu, 0x401au, 0x4705u, 0x9de0fe6f1353b87fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x725f2e3cu, 0x401au, 0x4705u, 0x9de0fe6f1353b87fuL), guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImageImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImageImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImageImpl).GetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPartImageImpl).SetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImageImpl).GetImageProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartImageImpl).SetImageContent(a0) } },
            ))
        }
    }
}

open class IPartPrintTicket(ptr: COpaquePointer) : IPartBase(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a0f50f6u, 0xf9a2u, 0x41f0u, 0x99e75ae955be8e9euL)
    }
}

interface IPartPrintTicketImpl : IPartBaseImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a0f50f6u, 0xf9a2u, 0x41f0u, 0x99e75ae955be8e9euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4a0f50f6u, 0xf9a2u, 0x41f0u, 0x99e75ae955be8e9euL), guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartPrintTicketImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartPrintTicketImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartPrintTicketImpl).GetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPartPrintTicketImpl).SetPartCompression(a0) } },
            ))
        }
    }
}

open class IPartResourceDictionary(ptr: COpaquePointer) : IPartBase(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16cfce6du, 0xe744u, 0x4fb3u, 0xb474f1d54f024a01uL)
    }
}

interface IPartResourceDictionaryImpl : IPartBaseImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16cfce6du, 0xe744u, 0x4fb3u, 0xb474f1d54f024a01uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x16cfce6du, 0xe744u, 0x4fb3u, 0xb474f1d54f024a01uL), guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartResourceDictionaryImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartResourceDictionaryImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartResourceDictionaryImpl).GetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPartResourceDictionaryImpl).SetPartCompression(a0) } },
            ))
        }
    }
}

private fun abiIPartThumbnail_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPartThumbnail_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPartThumbnail(ptr: COpaquePointer) : IPartBase(ptr) {
    fun GetThumbnailProperties(pContentType: CPointer<*>?): Int = checkHresult(abiIPartThumbnail_7(ptr, pContentType))
    fun GetThumbnailProperties(pContentType: CValuesRef<*>?): Int = memScoped { GetThumbnailProperties(pContentType?.getPointer(this)) }
    fun SetThumbnailContent(pContentType: CPointer<*>?): Int = checkHresult(abiIPartThumbnail_8(ptr, pContentType))
    fun SetThumbnailContent(pContentType: CValuesRef<*>?): Int = memScoped { SetThumbnailContent(pContentType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27ed1c9u, 0xba39u, 0x4cc5u, 0xaa557ec3a0de171auL)
    }
}

interface IPartThumbnailImpl : IPartBaseImpl {
    fun GetThumbnailProperties(pContentType: COpaquePointer?): Int
    fun SetThumbnailContent(pContentType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x27ed1c9u, 0xba39u, 0x4cc5u, 0xaa557ec3a0de171auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x27ed1c9u, 0xba39u, 0x4cc5u, 0xaa557ec3a0de171auL), guidOf(0x36d51e28u, 0x369eu, 0x43bau, 0xa6669540c62c3f58uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartThumbnailImpl).GetUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartThumbnailImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartThumbnailImpl).GetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPartThumbnailImpl).SetPartCompression(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartThumbnailImpl).GetThumbnailProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPartThumbnailImpl).SetThumbnailContent(a0) } },
            ))
        }
    }
}

private fun abiIPrintAsyncCookie_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPrintAsyncCookie_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPrintAsyncCookie(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FinishAsyncCall(param0: Int): Int = checkHresult(abiIPrintAsyncCookie_3(ptr, param0))
    fun CancelAsyncCall(param0: Int): Int = checkHresult(abiIPrintAsyncCookie_4(ptr, param0))
}

private fun abiIPrintAsyncNewChannelCookie_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IPrintAsyncNewChannelCookie(ptr: COpaquePointer) : IPrintAsyncCookie(ptr) {
    fun FinishAsyncCallWithData(param0: CPointer<*>?, param1: UInt): Int = checkHresult(abiIPrintAsyncNewChannelCookie_5(ptr, param0, param1))
    fun FinishAsyncCallWithData(param0: CValuesRef<*>?, param1: UInt): Int = memScoped { FinishAsyncCallWithData(param0?.getPointer(this), param1) }
}

private fun abiIPrintAsyncNotify_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, a3, address(a4), address(a5))

private fun abiIPrintAsyncNotify_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

open class IPrintAsyncNotify(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePrintAsyncNotifyChannel(param0: UInt, param1: CPointer<*>?, param2: Int, param3: Int, param4: CPointer<*>?, param5: CPointer<*>?): Int = checkHresult(abiIPrintAsyncNotify_3(ptr, param0, param1, param2, param3, param4, param5))
    fun CreatePrintAsyncNotifyChannel(param0: UInt, param1: CValuesRef<*>?, param2: Int, param3: Int, param4: CValuesRef<*>?, param5: CValuesRef<*>?): Int = memScoped { CreatePrintAsyncNotifyChannel(param0, param1?.getPointer(this), param2, param3, param4?.getPointer(this), param5?.getPointer(this)) }
    fun CreatePrintAsyncNotifyRegistration(param0: CPointer<*>?, param1: Int, param2: Int, param3: CPointer<*>?, param4: CPointer<*>?): Int = checkHresult(abiIPrintAsyncNotify_4(ptr, param0, param1, param2, param3, param4))
    fun CreatePrintAsyncNotifyRegistration(param0: CValuesRef<*>?, param1: Int, param2: Int, param3: CValuesRef<*>?, param4: CValuesRef<*>?): Int = memScoped { CreatePrintAsyncNotifyRegistration(param0?.getPointer(this), param1, param2, param3?.getPointer(this), param4?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x532818f7u, 0x921bu, 0x4fb2u, 0xbff82f4fd52ebebfuL)
    }
}

interface IPrintAsyncNotifyImpl {
    fun CreatePrintAsyncNotifyChannel(param0: UInt, param1: COpaquePointer?, param2: Int, param3: Int, param4: COpaquePointer?, param5: COpaquePointer?): Int
    fun CreatePrintAsyncNotifyRegistration(param0: COpaquePointer?, param1: Int, param2: Int, param3: COpaquePointer?, param4: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x532818f7u, 0x921bu, 0x4fb2u, 0xbff82f4fd52ebebfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x532818f7u, 0x921bu, 0x4fb2u, 0xbff82f4fd52ebebfuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IPrintAsyncNotifyImpl).CreatePrintAsyncNotifyChannel(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintAsyncNotifyImpl).CreatePrintAsyncNotifyRegistration(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIPrintAsyncNotifyCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintAsyncNotifyCallback_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPrintAsyncNotifyCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnEventNotify(pChannel: CPointer<*>?, pData: CPointer<*>?): Int = checkHresult(abiIPrintAsyncNotifyCallback_3(ptr, pChannel, pData))
    fun OnEventNotify(pChannel: CValuesRef<*>?, pData: CValuesRef<*>?): Int = memScoped { OnEventNotify(pChannel?.getPointer(this), pData?.getPointer(this)) }
    fun ChannelClosed(pChannel: CPointer<*>?, pData: CPointer<*>?): Int = checkHresult(abiIPrintAsyncNotifyCallback_4(ptr, pChannel, pData))
    fun ChannelClosed(pChannel: CValuesRef<*>?, pData: CValuesRef<*>?): Int = memScoped { ChannelClosed(pChannel?.getPointer(this), pData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7def34c1u, 0x9d92u, 0x4c99u, 0xb3b3db94a9d4191buL)
    }
}

interface IPrintAsyncNotifyCallbackImpl {
    fun OnEventNotify(pChannel: COpaquePointer?, pData: COpaquePointer?): Int
    fun ChannelClosed(pChannel: COpaquePointer?, pData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7def34c1u, 0x9d92u, 0x4c99u, 0xb3b3db94a9d4191buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7def34c1u, 0x9d92u, 0x4c99u, 0xb3b3db94a9d4191buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintAsyncNotifyCallbackImpl).OnEventNotify(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintAsyncNotifyCallbackImpl).ChannelClosed(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrintAsyncNotifyChannel_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintAsyncNotifyChannel_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintAsyncNotifyChannel(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SendNotification(pData: CPointer<*>?): Int = checkHresult(abiIPrintAsyncNotifyChannel_3(ptr, pData))
    fun SendNotification(pData: CValuesRef<*>?): Int = memScoped { SendNotification(pData?.getPointer(this)) }
    fun CloseChannel(pData: CPointer<*>?): Int = checkHresult(abiIPrintAsyncNotifyChannel_4(ptr, pData))
    fun CloseChannel(pData: CValuesRef<*>?): Int = memScoped { CloseChannel(pData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a5031b1u, 0x1f3fu, 0x4db0u, 0xa4624530ed8b0451uL)
    }
}

interface IPrintAsyncNotifyChannelImpl {
    fun SendNotification(pData: COpaquePointer?): Int
    fun CloseChannel(pData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a5031b1u, 0x1f3fu, 0x4db0u, 0xa4624530ed8b0451uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4a5031b1u, 0x1f3fu, 0x4db0u, 0xa4624530ed8b0451uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintAsyncNotifyChannelImpl).SendNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintAsyncNotifyChannelImpl).CloseChannel(a0) } },
            ))
        }
    }
}

private fun abiIPrintAsyncNotifyDataObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintAsyncNotifyDataObject_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrintAsyncNotifyDataObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AcquireData(ppNotificationData: CPointer<*>?, pSize: CPointer<*>?, ppSchema: CPointer<*>?): Int = checkHresult(abiIPrintAsyncNotifyDataObject_3(ptr, ppNotificationData, pSize, ppSchema))
    fun AcquireData(ppNotificationData: CValuesRef<*>?, pSize: CValuesRef<*>?, ppSchema: CValuesRef<*>?): Int = memScoped { AcquireData(ppNotificationData?.getPointer(this), pSize?.getPointer(this), ppSchema?.getPointer(this)) }
    fun ReleaseData(): Int = checkHresult(abiIPrintAsyncNotifyDataObject_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77cf513eu, 0x5d49u, 0x4789u, 0x9f30d0822b335c0duL)
    }
}

interface IPrintAsyncNotifyDataObjectImpl {
    fun AcquireData(ppNotificationData: COpaquePointer?, pSize: COpaquePointer?, ppSchema: COpaquePointer?): Int
    fun ReleaseData(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x77cf513eu, 0x5d49u, 0x4789u, 0x9f30d0822b335c0duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x77cf513eu, 0x5d49u, 0x4789u, 0x9f30d0822b335c0duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintAsyncNotifyDataObjectImpl).AcquireData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintAsyncNotifyDataObjectImpl).ReleaseData() } },
            ))
        }
    }
}

private fun abiIPrintAsyncNotifyRegistration_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintAsyncNotifyRegistration_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrintAsyncNotifyRegistration(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterForNotifications(): Int = checkHresult(abiIPrintAsyncNotifyRegistration_3(ptr))
    fun UnregisterForNotifications(): Int = checkHresult(abiIPrintAsyncNotifyRegistration_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6f27b6u, 0x6f86u, 0x4591u, 0x920364c3bfadedfeuL)
    }
}

interface IPrintAsyncNotifyRegistrationImpl {
    fun RegisterForNotifications(): Int
    fun UnregisterForNotifications(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6f27b6u, 0x6f86u, 0x4591u, 0x920364c3bfadedfeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf6f27b6u, 0x6f86u, 0x4591u, 0x920364c3bfadedfeuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintAsyncNotifyRegistrationImpl).RegisterForNotifications() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintAsyncNotifyRegistrationImpl).UnregisterForNotifications() } },
            ))
        }
    }
}

private fun abiIPrintAsyncNotifyServerReferral_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintAsyncNotifyServerReferral_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintAsyncNotifyServerReferral_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintAsyncNotifyServerReferral(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetServerReferral(param0: CPointer<*>?): Int = checkHresult(abiIPrintAsyncNotifyServerReferral_3(ptr, param0))
    fun GetServerReferral(param0: CValuesRef<*>?): Int = memScoped { GetServerReferral(param0?.getPointer(this)) }
    fun AsyncGetServerReferral(param0: CPointer<*>?): Int = checkHresult(abiIPrintAsyncNotifyServerReferral_4(ptr, param0))
    fun AsyncGetServerReferral(param0: CValuesRef<*>?): Int = memScoped { AsyncGetServerReferral(param0?.getPointer(this)) }
    fun SetServerReferral(pRmtServerReferral: CPointer<*>?): Int = checkHresult(abiIPrintAsyncNotifyServerReferral_5(ptr, pRmtServerReferral))
    fun SetServerReferral(pRmtServerReferral: CValuesRef<*>?): Int = memScoped { SetServerReferral(pRmtServerReferral?.getPointer(this)) }
}

private fun abiIPrintBidiAsyncNotifyRegistration_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintBidiAsyncNotifyRegistration(ptr: COpaquePointer) : IPrintAsyncNotifyRegistration(ptr) {
    fun AsyncGetNewChannel(param0: CPointer<*>?): Int = checkHresult(abiIPrintBidiAsyncNotifyRegistration_5(ptr, param0))
    fun AsyncGetNewChannel(param0: CValuesRef<*>?): Int = memScoped { AsyncGetNewChannel(param0?.getPointer(this)) }
}

private fun abiIPrintClassObjectFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPrintClassObjectFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPrintClassObject(pszPrinterName: CPointer<*>?, riid: CPointer<*>?, ppNewObject: CPointer<*>?): Int = checkHresult(abiIPrintClassObjectFactory_3(ptr, pszPrinterName, riid, ppNewObject))
    fun GetPrintClassObject(pszPrinterName: CValuesRef<*>?, riid: CValuesRef<*>?, ppNewObject: CValuesRef<*>?): Int = memScoped { GetPrintClassObject(pszPrinterName?.getPointer(this), riid?.getPointer(this), ppNewObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9af593ddu, 0x9b02u, 0x48a8u, 0x9bad69ace423f88buL)
    }
}

interface IPrintClassObjectFactoryImpl {
    fun GetPrintClassObject(pszPrinterName: COpaquePointer?, riid: COpaquePointer?, ppNewObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9af593ddu, 0x9b02u, 0x48a8u, 0x9bad69ace423f88buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9af593ddu, 0x9b02u, 0x48a8u, 0x9bad69ace423f88buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintClassObjectFactoryImpl).GetPrintClassObject(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPrintCoreHelper_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIPrintCoreHelper_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), a4.toInt(), address(a5), address(a6))

private fun abiIPrintCoreHelper_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIPrintCoreHelper_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIPrintCoreHelper_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintCoreHelper_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintCoreHelper_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintCoreHelper_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintCoreHelper_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

open class IPrintCoreHelper(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOption(pDevmode: CPointer<*>?, cbSize: UInt, pszFeatureRequested: CPointer<*>?, ppszOption: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelper_3(ptr, pDevmode, cbSize, pszFeatureRequested, ppszOption))
    fun GetOption(pDevmode: CValuesRef<*>?, cbSize: UInt, pszFeatureRequested: CValuesRef<*>?, ppszOption: CValuesRef<*>?): Int = memScoped { GetOption(pDevmode?.getPointer(this), cbSize, pszFeatureRequested?.getPointer(this), ppszOption?.getPointer(this)) }
    fun SetOptions(pDevmode: CPointer<*>?, cbSize: UInt, bResolveConflicts: Int, pFOPairs: CPointer<*>?, cPairs: UInt, pcPairsWritten: CPointer<*>?, pdwResult: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelper_4(ptr, pDevmode, cbSize, bResolveConflicts, pFOPairs, cPairs, pcPairsWritten, pdwResult))
    fun SetOptions(pDevmode: CValuesRef<*>?, cbSize: UInt, bResolveConflicts: Int, pFOPairs: CValuesRef<*>?, cPairs: UInt, pcPairsWritten: CValuesRef<*>?, pdwResult: CValuesRef<*>?): Int = memScoped { SetOptions(pDevmode?.getPointer(this), cbSize, bResolveConflicts, pFOPairs?.getPointer(this), cPairs, pcPairsWritten?.getPointer(this), pdwResult?.getPointer(this)) }
    fun EnumConstrainedOptions(pDevmode: CPointer<*>?, cbSize: UInt, pszFeatureKeyword: CPointer<*>?, pConstrainedOptionList: CPointer<*>?, pdwNumOptions: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelper_5(ptr, pDevmode, cbSize, pszFeatureKeyword, pConstrainedOptionList, pdwNumOptions))
    fun EnumConstrainedOptions(pDevmode: CValuesRef<*>?, cbSize: UInt, pszFeatureKeyword: CValuesRef<*>?, pConstrainedOptionList: CValuesRef<*>?, pdwNumOptions: CValuesRef<*>?): Int = memScoped { EnumConstrainedOptions(pDevmode?.getPointer(this), cbSize, pszFeatureKeyword?.getPointer(this), pConstrainedOptionList?.getPointer(this), pdwNumOptions?.getPointer(this)) }
    fun WhyConstrained(pDevmode: CPointer<*>?, cbSize: UInt, pszFeatureKeyword: CPointer<*>?, pszOptionKeyword: CPointer<*>?, ppFOConstraints: CPointer<*>?, pdwNumOptions: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelper_6(ptr, pDevmode, cbSize, pszFeatureKeyword, pszOptionKeyword, ppFOConstraints, pdwNumOptions))
    fun WhyConstrained(pDevmode: CValuesRef<*>?, cbSize: UInt, pszFeatureKeyword: CValuesRef<*>?, pszOptionKeyword: CValuesRef<*>?, ppFOConstraints: CValuesRef<*>?, pdwNumOptions: CValuesRef<*>?): Int = memScoped { WhyConstrained(pDevmode?.getPointer(this), cbSize, pszFeatureKeyword?.getPointer(this), pszOptionKeyword?.getPointer(this), ppFOConstraints?.getPointer(this), pdwNumOptions?.getPointer(this)) }
    fun EnumFeatures(pFeatureList: CPointer<*>?, pdwNumFeatures: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelper_7(ptr, pFeatureList, pdwNumFeatures))
    fun EnumFeatures(pFeatureList: CValuesRef<*>?, pdwNumFeatures: CValuesRef<*>?): Int = memScoped { EnumFeatures(pFeatureList?.getPointer(this), pdwNumFeatures?.getPointer(this)) }
    fun EnumOptions(pszFeatureKeyword: CPointer<*>?, pOptionList: CPointer<*>?, pdwNumOptions: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelper_8(ptr, pszFeatureKeyword, pOptionList, pdwNumOptions))
    fun EnumOptions(pszFeatureKeyword: CValuesRef<*>?, pOptionList: CValuesRef<*>?, pdwNumOptions: CValuesRef<*>?): Int = memScoped { EnumOptions(pszFeatureKeyword?.getPointer(this), pOptionList?.getPointer(this), pdwNumOptions?.getPointer(this)) }
    fun GetFontSubstitution(pszTrueTypeFontName: CPointer<*>?, ppszDevFontName: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelper_9(ptr, pszTrueTypeFontName, ppszDevFontName))
    fun GetFontSubstitution(pszTrueTypeFontName: CValuesRef<*>?, ppszDevFontName: CValuesRef<*>?): Int = memScoped { GetFontSubstitution(pszTrueTypeFontName?.getPointer(this), ppszDevFontName?.getPointer(this)) }
    fun SetFontSubstitution(pszTrueTypeFontName: CPointer<*>?, pszDevFontName: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelper_10(ptr, pszTrueTypeFontName, pszDevFontName))
    fun SetFontSubstitution(pszTrueTypeFontName: CValuesRef<*>?, pszDevFontName: CValuesRef<*>?): Int = memScoped { SetFontSubstitution(pszTrueTypeFontName?.getPointer(this), pszDevFontName?.getPointer(this)) }
    fun CreateInstanceOfMSXMLObject(rclsid: CPointer<*>?, pUnkOuter: CPointer<*>?, dwClsContext: UInt, riid: CPointer<*>?, ppv: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelper_11(ptr, rclsid, pUnkOuter, dwClsContext, riid, ppv))
    fun CreateInstanceOfMSXMLObject(rclsid: CValuesRef<*>?, pUnkOuter: CValuesRef<*>?, dwClsContext: UInt, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { CreateInstanceOfMSXMLObject(rclsid?.getPointer(this), pUnkOuter?.getPointer(this), dwClsContext, riid?.getPointer(this), ppv?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa89ec53eu, 0x3905u, 0x49c6u, 0x9c1ac0a88117fdb6uL)
    }
}

interface IPrintCoreHelperImpl {
    fun GetOption(pDevmode: COpaquePointer?, cbSize: UInt, pszFeatureRequested: COpaquePointer?, ppszOption: COpaquePointer?): Int
    fun SetOptions(pDevmode: COpaquePointer?, cbSize: UInt, bResolveConflicts: Int, pFOPairs: COpaquePointer?, cPairs: UInt, pcPairsWritten: COpaquePointer?, pdwResult: COpaquePointer?): Int
    fun EnumConstrainedOptions(pDevmode: COpaquePointer?, cbSize: UInt, pszFeatureKeyword: COpaquePointer?, pConstrainedOptionList: COpaquePointer?, pdwNumOptions: COpaquePointer?): Int
    fun WhyConstrained(pDevmode: COpaquePointer?, cbSize: UInt, pszFeatureKeyword: COpaquePointer?, pszOptionKeyword: COpaquePointer?, ppFOConstraints: COpaquePointer?, pdwNumOptions: COpaquePointer?): Int
    fun EnumFeatures(pFeatureList: COpaquePointer?, pdwNumFeatures: COpaquePointer?): Int
    fun EnumOptions(pszFeatureKeyword: COpaquePointer?, pOptionList: COpaquePointer?, pdwNumOptions: COpaquePointer?): Int
    fun GetFontSubstitution(pszTrueTypeFontName: COpaquePointer?, ppszDevFontName: COpaquePointer?): Int
    fun SetFontSubstitution(pszTrueTypeFontName: COpaquePointer?, pszDevFontName: COpaquePointer?): Int
    fun CreateInstanceOfMSXMLObject(rclsid: COpaquePointer?, pUnkOuter: COpaquePointer?, dwClsContext: UInt, riid: COpaquePointer?, ppv: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa89ec53eu, 0x3905u, 0x49c6u, 0x9c1ac0a88117fdb6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa89ec53eu, 0x3905u, 0x49c6u, 0x9c1ac0a88117fdb6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperImpl).GetOption(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperImpl).SetOptions(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperImpl).EnumConstrainedOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperImpl).WhyConstrained(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperImpl).EnumFeatures(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperImpl).EnumOptions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperImpl).GetFontSubstitution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperImpl).SetFontSubstitution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperImpl).CreateInstanceOfMSXMLObject(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIPrintCoreHelperPS_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPrintCoreHelperPS_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIPrintCoreHelperPS_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

open class IPrintCoreHelperPS(ptr: COpaquePointer) : IPrintCoreHelper(ptr) {
    fun GetGlobalAttribute(pszAttribute: CPointer<*>?, pdwDataType: CPointer<*>?, ppbData: CPointer<*>?, pcbSize: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelperPS_12(ptr, pszAttribute, pdwDataType, ppbData, pcbSize))
    fun GetGlobalAttribute(pszAttribute: CValuesRef<*>?, pdwDataType: CValuesRef<*>?, ppbData: CValuesRef<*>?, pcbSize: CValuesRef<*>?): Int = memScoped { GetGlobalAttribute(pszAttribute?.getPointer(this), pdwDataType?.getPointer(this), ppbData?.getPointer(this), pcbSize?.getPointer(this)) }
    fun GetFeatureAttribute(pszFeatureKeyword: CPointer<*>?, pszAttribute: CPointer<*>?, pdwDataType: CPointer<*>?, ppbData: CPointer<*>?, pcbSize: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelperPS_13(ptr, pszFeatureKeyword, pszAttribute, pdwDataType, ppbData, pcbSize))
    fun GetFeatureAttribute(pszFeatureKeyword: CValuesRef<*>?, pszAttribute: CValuesRef<*>?, pdwDataType: CValuesRef<*>?, ppbData: CValuesRef<*>?, pcbSize: CValuesRef<*>?): Int = memScoped { GetFeatureAttribute(pszFeatureKeyword?.getPointer(this), pszAttribute?.getPointer(this), pdwDataType?.getPointer(this), ppbData?.getPointer(this), pcbSize?.getPointer(this)) }
    fun GetOptionAttribute(pszFeatureKeyword: CPointer<*>?, pszOptionKeyword: CPointer<*>?, pszAttribute: CPointer<*>?, pdwDataType: CPointer<*>?, ppbData: CPointer<*>?, pcbSize: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelperPS_14(ptr, pszFeatureKeyword, pszOptionKeyword, pszAttribute, pdwDataType, ppbData, pcbSize))
    fun GetOptionAttribute(pszFeatureKeyword: CValuesRef<*>?, pszOptionKeyword: CValuesRef<*>?, pszAttribute: CValuesRef<*>?, pdwDataType: CValuesRef<*>?, ppbData: CValuesRef<*>?, pcbSize: CValuesRef<*>?): Int = memScoped { GetOptionAttribute(pszFeatureKeyword?.getPointer(this), pszOptionKeyword?.getPointer(this), pszAttribute?.getPointer(this), pdwDataType?.getPointer(this), ppbData?.getPointer(this), pcbSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2c14f6fu, 0x95d3u, 0x4d63u, 0x96cf6bd9e6c907c2uL)
    }
}

interface IPrintCoreHelperPSImpl : IPrintCoreHelperImpl {
    fun GetGlobalAttribute(pszAttribute: COpaquePointer?, pdwDataType: COpaquePointer?, ppbData: COpaquePointer?, pcbSize: COpaquePointer?): Int
    fun GetFeatureAttribute(pszFeatureKeyword: COpaquePointer?, pszAttribute: COpaquePointer?, pdwDataType: COpaquePointer?, ppbData: COpaquePointer?, pcbSize: COpaquePointer?): Int
    fun GetOptionAttribute(pszFeatureKeyword: COpaquePointer?, pszOptionKeyword: COpaquePointer?, pszAttribute: COpaquePointer?, pdwDataType: COpaquePointer?, ppbData: COpaquePointer?, pcbSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2c14f6fu, 0x95d3u, 0x4d63u, 0x96cf6bd9e6c907c2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2c14f6fu, 0x95d3u, 0x4d63u, 0x96cf6bd9e6c907c2uL), guidOf(0xa89ec53eu, 0x3905u, 0x49c6u, 0x9c1ac0a88117fdb6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).GetOption(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).SetOptions(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).EnumConstrainedOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).WhyConstrained(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).EnumFeatures(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).EnumOptions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).GetFontSubstitution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).SetFontSubstitution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).CreateInstanceOfMSXMLObject(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).GetGlobalAttribute(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).GetFeatureAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperPSImpl).GetOptionAttribute(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIPrintCoreHelperUni_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIPrintCoreHelperUni_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IPrintCoreHelperUni(ptr: COpaquePointer) : IPrintCoreHelper(ptr) {
    fun CreateGDLSnapshot(pDevmode: CPointer<*>?, cbSize: UInt, dwFlags: UInt, ppSnapshotStream: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelperUni_12(ptr, pDevmode, cbSize, dwFlags, ppSnapshotStream))
    fun CreateGDLSnapshot(pDevmode: CValuesRef<*>?, cbSize: UInt, dwFlags: UInt, ppSnapshotStream: CValuesRef<*>?): Int = memScoped { CreateGDLSnapshot(pDevmode?.getPointer(this), cbSize, dwFlags, ppSnapshotStream?.getPointer(this)) }
    fun CreateDefaultGDLSnapshot(dwFlags: UInt, ppSnapshotStream: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelperUni_13(ptr, dwFlags, ppSnapshotStream))
    fun CreateDefaultGDLSnapshot(dwFlags: UInt, ppSnapshotStream: CValuesRef<*>?): Int = memScoped { CreateDefaultGDLSnapshot(dwFlags, ppSnapshotStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e8e51d6u, 0xe5eeu, 0x4426u, 0x817b958b9444eb79uL)
    }
}

interface IPrintCoreHelperUniImpl : IPrintCoreHelperImpl {
    fun CreateGDLSnapshot(pDevmode: COpaquePointer?, cbSize: UInt, dwFlags: UInt, ppSnapshotStream: COpaquePointer?): Int
    fun CreateDefaultGDLSnapshot(dwFlags: UInt, ppSnapshotStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e8e51d6u, 0xe5eeu, 0x4426u, 0x817b958b9444eb79uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7e8e51d6u, 0xe5eeu, 0x4426u, 0x817b958b9444eb79uL), guidOf(0xa89ec53eu, 0x3905u, 0x49c6u, 0x9c1ac0a88117fdb6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).GetOption(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).SetOptions(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).EnumConstrainedOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).WhyConstrained(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).EnumFeatures(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).EnumOptions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).GetFontSubstitution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).SetFontSubstitution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).CreateInstanceOfMSXMLObject(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).CreateGDLSnapshot(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUniImpl).CreateDefaultGDLSnapshot(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrintCoreHelperUni2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

open class IPrintCoreHelperUni2(ptr: COpaquePointer) : IPrintCoreHelperUni(ptr) {
    fun GetNamedCommand(pDevmode: CPointer<*>?, cbSize: UInt, pszCommandName: CPointer<*>?, ppCommandBytes: CPointer<*>?, pcbCommandSize: CPointer<*>?): Int = checkHresult(abiIPrintCoreHelperUni2_14(ptr, pDevmode, cbSize, pszCommandName, ppCommandBytes, pcbCommandSize))
    fun GetNamedCommand(pDevmode: CValuesRef<*>?, cbSize: UInt, pszCommandName: CValuesRef<*>?, ppCommandBytes: CValuesRef<*>?, pcbCommandSize: CValuesRef<*>?): Int = memScoped { GetNamedCommand(pDevmode?.getPointer(this), cbSize, pszCommandName?.getPointer(this), ppCommandBytes?.getPointer(this), pcbCommandSize?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c8afdfcu, 0xead0u, 0x4d2du, 0x80719bf0175a6c3auL)
    }
}

interface IPrintCoreHelperUni2Impl : IPrintCoreHelperUniImpl {
    fun GetNamedCommand(pDevmode: COpaquePointer?, cbSize: UInt, pszCommandName: COpaquePointer?, ppCommandBytes: COpaquePointer?, pcbCommandSize: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6c8afdfcu, 0xead0u, 0x4d2du, 0x80719bf0175a6c3auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6c8afdfcu, 0xead0u, 0x4d2du, 0x80719bf0175a6c3auL), guidOf(0x7e8e51d6u, 0xe5eeu, 0x4426u, 0x817b958b9444eb79uL), guidOf(0xa89ec53eu, 0x3905u, 0x49c6u, 0x9c1ac0a88117fdb6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).GetOption(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).SetOptions(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).EnumConstrainedOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).WhyConstrained(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).EnumFeatures(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).EnumOptions(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).GetFontSubstitution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).SetFontSubstitution(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).CreateInstanceOfMSXMLObject(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).CreateGDLSnapshot(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).CreateDefaultGDLSnapshot(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreHelperUni2Impl).GetNamedCommand(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIPrintCoreUI2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6))

private fun abiIPrintCoreUI2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIPrintCoreUI2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIPrintCoreUI2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIPrintCoreUI2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIPrintCoreUI2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), a6.toInt(), address(a7))

private fun abiIPrintCoreUI2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), address(a5), address(a6), a7.toInt(), address(a8))

private fun abiIPrintCoreUI2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIPrintCoreUI2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIPrintCoreUI2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

open class IPrintCoreUI2(ptr: COpaquePointer) : IPrintOemDriverUI(ptr) {
    fun GetOptions(poemuiobj: CPointer<*>?, dwFlags: UInt, pmszFeaturesRequested: CPointer<*>?, cbIn: UInt, pmszFeatureOptionBuf: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?): Int = checkHresult(abiIPrintCoreUI2_6(ptr, poemuiobj, dwFlags, pmszFeaturesRequested, cbIn, pmszFeatureOptionBuf, cbSize, pcbNeeded))
    fun GetOptions(poemuiobj: CValuesRef<*>?, dwFlags: UInt, pmszFeaturesRequested: CValuesRef<*>?, cbIn: UInt, pmszFeatureOptionBuf: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetOptions(poemuiobj?.getPointer(this), dwFlags, pmszFeaturesRequested?.getPointer(this), cbIn, pmszFeatureOptionBuf?.getPointer(this), cbSize, pcbNeeded?.getPointer(this)) }
    fun SetOptions(poemuiobj: CPointer<*>?, dwFlags: UInt, pmszFeatureOptionBuf: CPointer<*>?, cbIn: UInt, pdwResult: CPointer<*>?): Int = checkHresult(abiIPrintCoreUI2_7(ptr, poemuiobj, dwFlags, pmszFeatureOptionBuf, cbIn, pdwResult))
    fun SetOptions(poemuiobj: CValuesRef<*>?, dwFlags: UInt, pmszFeatureOptionBuf: CValuesRef<*>?, cbIn: UInt, pdwResult: CValuesRef<*>?): Int = memScoped { SetOptions(poemuiobj?.getPointer(this), dwFlags, pmszFeatureOptionBuf?.getPointer(this), cbIn, pdwResult?.getPointer(this)) }
    fun EnumConstrainedOptions(poemuiobj: CPointer<*>?, dwFlags: UInt, pszFeatureKeyword: CPointer<*>?, pmszConstrainedOptionList: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?): Int = checkHresult(abiIPrintCoreUI2_8(ptr, poemuiobj, dwFlags, pszFeatureKeyword, pmszConstrainedOptionList, cbSize, pcbNeeded))
    fun EnumConstrainedOptions(poemuiobj: CValuesRef<*>?, dwFlags: UInt, pszFeatureKeyword: CValuesRef<*>?, pmszConstrainedOptionList: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { EnumConstrainedOptions(poemuiobj?.getPointer(this), dwFlags, pszFeatureKeyword?.getPointer(this), pmszConstrainedOptionList?.getPointer(this), cbSize, pcbNeeded?.getPointer(this)) }
    fun WhyConstrained(poemuiobj: CPointer<*>?, dwFlags: UInt, pszFeatureKeyword: CPointer<*>?, pszOptionKeyword: CPointer<*>?, pmszReasonList: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?): Int = checkHresult(abiIPrintCoreUI2_9(ptr, poemuiobj, dwFlags, pszFeatureKeyword, pszOptionKeyword, pmszReasonList, cbSize, pcbNeeded))
    fun WhyConstrained(poemuiobj: CValuesRef<*>?, dwFlags: UInt, pszFeatureKeyword: CValuesRef<*>?, pszOptionKeyword: CValuesRef<*>?, pmszReasonList: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { WhyConstrained(poemuiobj?.getPointer(this), dwFlags, pszFeatureKeyword?.getPointer(this), pszOptionKeyword?.getPointer(this), pmszReasonList?.getPointer(this), cbSize, pcbNeeded?.getPointer(this)) }
    fun GetGlobalAttribute(poemuiobj: CPointer<*>?, dwFlags: UInt, pszAttribute: CPointer<*>?, pdwDataType: CPointer<*>?, pbData: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?): Int = checkHresult(abiIPrintCoreUI2_10(ptr, poemuiobj, dwFlags, pszAttribute, pdwDataType, pbData, cbSize, pcbNeeded))
    fun GetGlobalAttribute(poemuiobj: CValuesRef<*>?, dwFlags: UInt, pszAttribute: CValuesRef<*>?, pdwDataType: CValuesRef<*>?, pbData: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetGlobalAttribute(poemuiobj?.getPointer(this), dwFlags, pszAttribute?.getPointer(this), pdwDataType?.getPointer(this), pbData?.getPointer(this), cbSize, pcbNeeded?.getPointer(this)) }
    fun GetFeatureAttribute(poemuiobj: CPointer<*>?, dwFlags: UInt, pszFeatureKeyword: CPointer<*>?, pszAttribute: CPointer<*>?, pdwDataType: CPointer<*>?, pbData: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?): Int = checkHresult(abiIPrintCoreUI2_11(ptr, poemuiobj, dwFlags, pszFeatureKeyword, pszAttribute, pdwDataType, pbData, cbSize, pcbNeeded))
    fun GetFeatureAttribute(poemuiobj: CValuesRef<*>?, dwFlags: UInt, pszFeatureKeyword: CValuesRef<*>?, pszAttribute: CValuesRef<*>?, pdwDataType: CValuesRef<*>?, pbData: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetFeatureAttribute(poemuiobj?.getPointer(this), dwFlags, pszFeatureKeyword?.getPointer(this), pszAttribute?.getPointer(this), pdwDataType?.getPointer(this), pbData?.getPointer(this), cbSize, pcbNeeded?.getPointer(this)) }
    fun GetOptionAttribute(poemuiobj: CPointer<*>?, dwFlags: UInt, pszFeatureKeyword: CPointer<*>?, pszOptionKeyword: CPointer<*>?, pszAttribute: CPointer<*>?, pdwDataType: CPointer<*>?, pbData: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?): Int = checkHresult(abiIPrintCoreUI2_12(ptr, poemuiobj, dwFlags, pszFeatureKeyword, pszOptionKeyword, pszAttribute, pdwDataType, pbData, cbSize, pcbNeeded))
    fun GetOptionAttribute(poemuiobj: CValuesRef<*>?, dwFlags: UInt, pszFeatureKeyword: CValuesRef<*>?, pszOptionKeyword: CValuesRef<*>?, pszAttribute: CValuesRef<*>?, pdwDataType: CValuesRef<*>?, pbData: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetOptionAttribute(poemuiobj?.getPointer(this), dwFlags, pszFeatureKeyword?.getPointer(this), pszOptionKeyword?.getPointer(this), pszAttribute?.getPointer(this), pdwDataType?.getPointer(this), pbData?.getPointer(this), cbSize, pcbNeeded?.getPointer(this)) }
    fun EnumFeatures(poemuiobj: CPointer<*>?, dwFlags: UInt, pmszFeatureList: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?): Int = checkHresult(abiIPrintCoreUI2_13(ptr, poemuiobj, dwFlags, pmszFeatureList, cbSize, pcbNeeded))
    fun EnumFeatures(poemuiobj: CValuesRef<*>?, dwFlags: UInt, pmszFeatureList: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { EnumFeatures(poemuiobj?.getPointer(this), dwFlags, pmszFeatureList?.getPointer(this), cbSize, pcbNeeded?.getPointer(this)) }
    fun EnumOptions(poemuiobj: CPointer<*>?, dwFlags: UInt, pszFeatureKeyword: CPointer<*>?, pmszOptionList: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?): Int = checkHresult(abiIPrintCoreUI2_14(ptr, poemuiobj, dwFlags, pszFeatureKeyword, pmszOptionList, cbSize, pcbNeeded))
    fun EnumOptions(poemuiobj: CValuesRef<*>?, dwFlags: UInt, pszFeatureKeyword: CValuesRef<*>?, pmszOptionList: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { EnumOptions(poemuiobj?.getPointer(this), dwFlags, pszFeatureKeyword?.getPointer(this), pmszOptionList?.getPointer(this), cbSize, pcbNeeded?.getPointer(this)) }
    fun QuerySimulationSupport(hPrinter: CPointer<*>?, dwLevel: UInt, pCaps: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?): Int = checkHresult(abiIPrintCoreUI2_15(ptr, hPrinter, dwLevel, pCaps, cbSize, pcbNeeded))
    fun QuerySimulationSupport(hPrinter: CValuesRef<*>?, dwLevel: UInt, pCaps: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { QuerySimulationSupport(hPrinter?.getPointer(this), dwLevel, pCaps?.getPointer(this), cbSize, pcbNeeded?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85ccfcau, 0x3adfu, 0x4c9eu, 0xb491d851a6edc997uL)
    }
}

interface IPrintCoreUI2Impl : IPrintOemDriverUIImpl {
    fun GetOptions(poemuiobj: COpaquePointer?, dwFlags: UInt, pmszFeaturesRequested: COpaquePointer?, cbIn: UInt, pmszFeatureOptionBuf: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?): Int
    fun SetOptions(poemuiobj: COpaquePointer?, dwFlags: UInt, pmszFeatureOptionBuf: COpaquePointer?, cbIn: UInt, pdwResult: COpaquePointer?): Int
    fun EnumConstrainedOptions(poemuiobj: COpaquePointer?, dwFlags: UInt, pszFeatureKeyword: COpaquePointer?, pmszConstrainedOptionList: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?): Int
    fun WhyConstrained(poemuiobj: COpaquePointer?, dwFlags: UInt, pszFeatureKeyword: COpaquePointer?, pszOptionKeyword: COpaquePointer?, pmszReasonList: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?): Int
    fun GetGlobalAttribute(poemuiobj: COpaquePointer?, dwFlags: UInt, pszAttribute: COpaquePointer?, pdwDataType: COpaquePointer?, pbData: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?): Int
    fun GetFeatureAttribute(poemuiobj: COpaquePointer?, dwFlags: UInt, pszFeatureKeyword: COpaquePointer?, pszAttribute: COpaquePointer?, pdwDataType: COpaquePointer?, pbData: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?): Int
    fun GetOptionAttribute(poemuiobj: COpaquePointer?, dwFlags: UInt, pszFeatureKeyword: COpaquePointer?, pszOptionKeyword: COpaquePointer?, pszAttribute: COpaquePointer?, pdwDataType: COpaquePointer?, pbData: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?): Int
    fun EnumFeatures(poemuiobj: COpaquePointer?, dwFlags: UInt, pmszFeatureList: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?): Int
    fun EnumOptions(poemuiobj: COpaquePointer?, dwFlags: UInt, pszFeatureKeyword: COpaquePointer?, pmszOptionList: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?): Int
    fun QuerySimulationSupport(hPrinter: COpaquePointer?, dwLevel: UInt, pCaps: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85ccfcau, 0x3adfu, 0x4c9eu, 0xb491d851a6edc997uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85ccfcau, 0x3adfu, 0x4c9eu, 0xb491d851a6edc997uL), guidOf(0x92b05d50u, 0x78bcu, 0x11d1u, 0x948000a0c90640b8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).DrvGetDriverSetting(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).DrvUpgradeRegistrySetting(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IPrintCoreUI2Impl).DrvUpdateUISetting(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).GetOptions(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).SetOptions(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).EnumConstrainedOptions(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).WhyConstrained(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).GetGlobalAttribute(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).GetFeatureAttribute(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).GetOptionAttribute(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).EnumFeatures(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).EnumOptions(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintCoreUI2Impl).QuerySimulationSupport(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIPrintJob_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintJob_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintJob_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintJob_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintJob_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintJob_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintJob_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrintJob(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIPrintJob_3(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_Id(pulID: CPointer<*>?): Int = checkHresult(abiIPrintJob_4(ptr, pulID))
    fun get_Id(pulID: CValuesRef<*>?): Int = memScoped { get_Id(pulID?.getPointer(this)) }
    fun get_PrintedPages(pulPages: CPointer<*>?): Int = checkHresult(abiIPrintJob_5(ptr, pulPages))
    fun get_PrintedPages(pulPages: CValuesRef<*>?): Int = memScoped { get_PrintedPages(pulPages?.getPointer(this)) }
    fun get_TotalPages(pulPages: CPointer<*>?): Int = checkHresult(abiIPrintJob_6(ptr, pulPages))
    fun get_TotalPages(pulPages: CValuesRef<*>?): Int = memScoped { get_TotalPages(pulPages?.getPointer(this)) }
    fun get_Status(pStatus: CPointer<*>?): Int = checkHresult(abiIPrintJob_7(ptr, pStatus))
    fun get_Status(pStatus: CValuesRef<*>?): Int = memScoped { get_Status(pStatus?.getPointer(this)) }
    fun get_SubmissionTime(pSubmissionTime: CPointer<*>?): Int = checkHresult(abiIPrintJob_8(ptr, pSubmissionTime))
    fun get_SubmissionTime(pSubmissionTime: CValuesRef<*>?): Int = memScoped { get_SubmissionTime(pSubmissionTime?.getPointer(this)) }
    fun RequestCancel(): Int = checkHresult(abiIPrintJob_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb771dab8u, 0x1282u, 0x41b7u, 0x858cf206e4d20577uL)
    }
}

interface IPrintJobImpl {
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_Id(pulID: COpaquePointer?): Int
    fun get_PrintedPages(pulPages: COpaquePointer?): Int
    fun get_TotalPages(pulPages: COpaquePointer?): Int
    fun get_Status(pStatus: COpaquePointer?): Int
    fun get_SubmissionTime(pSubmissionTime: COpaquePointer?): Int
    fun RequestCancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb771dab8u, 0x1282u, 0x41b7u, 0x858cf206e4d20577uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb771dab8u, 0x1282u, 0x41b7u, 0x858cf206e4d20577uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintJobImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintJobImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintJobImpl).get_PrintedPages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintJobImpl).get_TotalPages(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintJobImpl).get_Status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintJobImpl).get_SubmissionTime(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintJobImpl).RequestCancel() } },
            ))
        }
    }
}

private fun abiIPrintJobCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintJobCollection_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPrintJobCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintJobCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pulCount: CPointer<*>?): Int = checkHresult(abiIPrintJobCollection_7(ptr, pulCount))
    fun get_Count(pulCount: CValuesRef<*>?): Int = memScoped { get_Count(pulCount?.getPointer(this)) }
    fun GetAt(ulIndex: UInt, ppJob: CPointer<*>?): Int = checkHresult(abiIPrintJobCollection_8(ptr, ulIndex, ppJob))
    fun GetAt(ulIndex: UInt, ppJob: CValuesRef<*>?): Int = memScoped { GetAt(ulIndex, ppJob?.getPointer(this)) }
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIPrintJobCollection_9(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72b82a24u, 0xa598u, 0x4e87u, 0x895fcdb23a49e9dcuL)
    }
}

interface IPrintJobCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pulCount: COpaquePointer?): Int
    fun GetAt(ulIndex: UInt, ppJob: COpaquePointer?): Int
    fun get__NewEnum(ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72b82a24u, 0xa598u, 0x4e87u, 0x895fcdb23a49e9dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x72b82a24u, 0xa598u, 0x4e87u, 0x895fcdb23a49e9dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintJobCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintJobCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintJobCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintJobCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintJobCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintJobCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintJobCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIPrintOemCommon_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIPrintOemCommon_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IPrintOemCommon(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetInfo(dwMode: UInt, pBuffer: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?): Int = checkHresult(abiIPrintOemCommon_3(ptr, dwMode, pBuffer, cbSize, pcbNeeded))
    fun GetInfo(dwMode: UInt, pBuffer: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?): Int = memScoped { GetInfo(dwMode, pBuffer?.getPointer(this), cbSize, pcbNeeded?.getPointer(this)) }
    fun DevMode(dwMode: UInt, pOemDMParam: CPointer<*>?): Int = checkHresult(abiIPrintOemCommon_4(ptr, dwMode, pOemDMParam))
    fun DevMode(dwMode: UInt, pOemDMParam: CValuesRef<*>?): Int = memScoped { DevMode(dwMode, pOemDMParam?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f42285eu, 0x91d5u, 0x11d1u, 0x882000c04fb961ecuL)
    }
}

interface IPrintOemCommonImpl {
    fun GetInfo(dwMode: UInt, pBuffer: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?): Int
    fun DevMode(dwMode: UInt, pOemDMParam: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f42285eu, 0x91d5u, 0x11d1u, 0x882000c04fb961ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7f42285eu, 0x91d5u, 0x11d1u, 0x882000c04fb961ecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IPrintOemCommonImpl).GetInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintOemCommonImpl).DevMode(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrintOemDriverUI_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIPrintOemDriverUI_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintOemDriverUI_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt())

open class IPrintOemDriverUI(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DrvGetDriverSetting(pci: CPointer<*>?, Feature: CPointer<*>?, pOutput: CPointer<*>?, cbSize: UInt, pcbNeeded: CPointer<*>?, pdwOptionsReturned: CPointer<*>?): Int = checkHresult(abiIPrintOemDriverUI_3(ptr, pci, Feature, pOutput, cbSize, pcbNeeded, pdwOptionsReturned))
    fun DrvGetDriverSetting(pci: CValuesRef<*>?, Feature: CValuesRef<*>?, pOutput: CValuesRef<*>?, cbSize: UInt, pcbNeeded: CValuesRef<*>?, pdwOptionsReturned: CValuesRef<*>?): Int = memScoped { DrvGetDriverSetting(pci?.getPointer(this), Feature?.getPointer(this), pOutput?.getPointer(this), cbSize, pcbNeeded?.getPointer(this), pdwOptionsReturned?.getPointer(this)) }
    fun DrvUpgradeRegistrySetting(hPrinter: CPointer<*>?, pFeature: CPointer<*>?, pOption: CPointer<*>?): Int = checkHresult(abiIPrintOemDriverUI_4(ptr, hPrinter, pFeature, pOption))
    fun DrvUpgradeRegistrySetting(hPrinter: CValuesRef<*>?, pFeature: CValuesRef<*>?, pOption: CValuesRef<*>?): Int = memScoped { DrvUpgradeRegistrySetting(hPrinter?.getPointer(this), pFeature?.getPointer(this), pOption?.getPointer(this)) }
    fun DrvUpdateUISetting(pci: CPointer<*>?, pOptItem: CPointer<*>?, dwPreviousSelection: UInt, dwMode: UInt): Int = checkHresult(abiIPrintOemDriverUI_5(ptr, pci, pOptItem, dwPreviousSelection, dwMode))
    fun DrvUpdateUISetting(pci: CValuesRef<*>?, pOptItem: CValuesRef<*>?, dwPreviousSelection: UInt, dwMode: UInt): Int = memScoped { DrvUpdateUISetting(pci?.getPointer(this), pOptItem?.getPointer(this), dwPreviousSelection, dwMode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92b05d50u, 0x78bcu, 0x11d1u, 0x948000a0c90640b8uL)
    }
}

interface IPrintOemDriverUIImpl {
    fun DrvGetDriverSetting(pci: COpaquePointer?, Feature: COpaquePointer?, pOutput: COpaquePointer?, cbSize: UInt, pcbNeeded: COpaquePointer?, pdwOptionsReturned: COpaquePointer?): Int
    fun DrvUpgradeRegistrySetting(hPrinter: COpaquePointer?, pFeature: COpaquePointer?, pOption: COpaquePointer?): Int
    fun DrvUpdateUISetting(pci: COpaquePointer?, pOptItem: COpaquePointer?, dwPreviousSelection: UInt, dwMode: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92b05d50u, 0x78bcu, 0x11d1u, 0x948000a0c90640b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x92b05d50u, 0x78bcu, 0x11d1u, 0x948000a0c90640b8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IPrintOemDriverUIImpl).DrvGetDriverSetting(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintOemDriverUIImpl).DrvUpgradeRegistrySetting(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IPrintOemDriverUIImpl).DrvUpdateUISetting(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIPrintOemUI_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintOemUI_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPrintOemUI_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPrintOemUI_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPrintOemUI_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIPrintOemUI_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UShort, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6), a7.toInt(), address(a8))

private fun abiIPrintOemUI_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPrintOemUI_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3)

private fun abiIPrintOemUI_13(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3)

private fun abiIPrintOemUI_14(self: COpaquePointer?, a0: CValue<PRINTER_HANDLE>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6), address(a7)) }

private fun abiIPrintOemUI_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: ULong, a3: Long): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toLong(), a3)

private fun abiIPrintOemUI_16(self: COpaquePointer?, a0: CValue<PRINTER_HANDLE>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(a1), address(a2)) }

open class IPrintOemUI(ptr: COpaquePointer) : IPrintOemCommon(ptr) {
    fun PublishDriverInterface(pIUnknown: CPointer<*>?): Int = checkHresult(abiIPrintOemUI_5(ptr, pIUnknown))
    fun PublishDriverInterface(pIUnknown: CValuesRef<*>?): Int = memScoped { PublishDriverInterface(pIUnknown?.getPointer(this)) }
    fun CommonUIProp(dwMode: UInt, pOemCUIPParam: CPointer<*>?): Int = checkHresult(abiIPrintOemUI_6(ptr, dwMode, pOemCUIPParam))
    fun CommonUIProp(dwMode: UInt, pOemCUIPParam: CValuesRef<*>?): Int = memScoped { CommonUIProp(dwMode, pOemCUIPParam?.getPointer(this)) }
    fun DocumentPropertySheets(pPSUIInfo: CPointer<*>?, lParam: Long): Int = checkHresult(abiIPrintOemUI_7(ptr, pPSUIInfo, lParam))
    fun DocumentPropertySheets(pPSUIInfo: CValuesRef<*>?, lParam: Long): Int = memScoped { DocumentPropertySheets(pPSUIInfo?.getPointer(this), lParam) }
    fun DevicePropertySheets(pPSUIInfo: CPointer<*>?, lParam: Long): Int = checkHresult(abiIPrintOemUI_8(ptr, pPSUIInfo, lParam))
    fun DevicePropertySheets(pPSUIInfo: CValuesRef<*>?, lParam: Long): Int = memScoped { DevicePropertySheets(pPSUIInfo?.getPointer(this), lParam) }
    fun DevQueryPrintEx(poemuiobj: CPointer<*>?, pDQPInfo: CPointer<*>?, pPublicDM: CPointer<*>?, pOEMDM: CPointer<*>?): Int = checkHresult(abiIPrintOemUI_9(ptr, poemuiobj, pDQPInfo, pPublicDM, pOEMDM))
    fun DevQueryPrintEx(poemuiobj: CValuesRef<*>?, pDQPInfo: CValuesRef<*>?, pPublicDM: CValuesRef<*>?, pOEMDM: CValuesRef<*>?): Int = memScoped { DevQueryPrintEx(poemuiobj?.getPointer(this), pDQPInfo?.getPointer(this), pPublicDM?.getPointer(this), pOEMDM?.getPointer(this)) }
    fun DeviceCapabilitiesA(poemuiobj: CPointer<*>?, hPrinter: CPointer<*>?, pDeviceName: CPointer<*>?, wCapability: UShort, pOutput: CPointer<*>?, pPublicDM: CPointer<*>?, pOEMDM: CPointer<*>?, dwOld: UInt, dwResult: CPointer<*>?): Int = checkHresult(abiIPrintOemUI_10(ptr, poemuiobj, hPrinter, pDeviceName, wCapability, pOutput, pPublicDM, pOEMDM, dwOld, dwResult))
    fun DeviceCapabilitiesA(poemuiobj: CValuesRef<*>?, hPrinter: CValuesRef<*>?, pDeviceName: CValuesRef<*>?, wCapability: UShort, pOutput: CValuesRef<*>?, pPublicDM: CValuesRef<*>?, pOEMDM: CValuesRef<*>?, dwOld: UInt, dwResult: CValuesRef<*>?): Int = memScoped { DeviceCapabilitiesA(poemuiobj?.getPointer(this), hPrinter?.getPointer(this), pDeviceName?.getPointer(this), wCapability, pOutput?.getPointer(this), pPublicDM?.getPointer(this), pOEMDM?.getPointer(this), dwOld, dwResult?.getPointer(this)) }
    fun UpgradePrinter(dwLevel: UInt, pDriverUpgradeInfo: CPointer<*>?): Int = checkHresult(abiIPrintOemUI_11(ptr, dwLevel, pDriverUpgradeInfo))
    fun UpgradePrinter(dwLevel: UInt, pDriverUpgradeInfo: CValuesRef<*>?): Int = memScoped { UpgradePrinter(dwLevel, pDriverUpgradeInfo?.getPointer(this)) }
    fun PrinterEvent(pPrinterName: CPointer<*>?, iDriverEvent: Int, dwFlags: UInt, lParam: Long): Int = checkHresult(abiIPrintOemUI_12(ptr, pPrinterName, iDriverEvent, dwFlags, lParam))
    fun PrinterEvent(pPrinterName: CValuesRef<*>?, iDriverEvent: Int, dwFlags: UInt, lParam: Long): Int = memScoped { PrinterEvent(pPrinterName?.getPointer(this), iDriverEvent, dwFlags, lParam) }
    fun DriverEvent(dwDriverEvent: UInt, dwLevel: UInt, pDriverInfo: CPointer<*>?, lParam: Long): Int = checkHresult(abiIPrintOemUI_13(ptr, dwDriverEvent, dwLevel, pDriverInfo, lParam))
    fun DriverEvent(dwDriverEvent: UInt, dwLevel: UInt, pDriverInfo: CValuesRef<*>?, lParam: Long): Int = memScoped { DriverEvent(dwDriverEvent, dwLevel, pDriverInfo?.getPointer(this), lParam) }
    fun QueryColorProfile(hPrinter: CValue<PRINTER_HANDLE>, poemuiobj: CPointer<*>?, pPublicDM: CPointer<*>?, pOEMDM: CPointer<*>?, ulQueryMode: UInt, pvProfileData: CPointer<*>?, pcbProfileData: CPointer<*>?, pflProfileData: CPointer<*>?): Int = checkHresult(abiIPrintOemUI_14(ptr, hPrinter, poemuiobj, pPublicDM, pOEMDM, ulQueryMode, pvProfileData, pcbProfileData, pflProfileData))
    fun QueryColorProfile(hPrinter: CValue<PRINTER_HANDLE>, poemuiobj: CValuesRef<*>?, pPublicDM: CValuesRef<*>?, pOEMDM: CValuesRef<*>?, ulQueryMode: UInt, pvProfileData: CValuesRef<*>?, pcbProfileData: CValuesRef<*>?, pflProfileData: CValuesRef<*>?): Int = memScoped { QueryColorProfile(hPrinter, poemuiobj?.getPointer(this), pPublicDM?.getPointer(this), pOEMDM?.getPointer(this), ulQueryMode, pvProfileData?.getPointer(this), pcbProfileData?.getPointer(this), pflProfileData?.getPointer(this)) }
    fun FontInstallerDlgProc(hWnd: CPointer<*>?, usMsg: UInt, wParam: ULong, lParam: Long): Int = checkHresult(abiIPrintOemUI_15(ptr, hWnd, usMsg, wParam, lParam))
    fun FontInstallerDlgProc(hWnd: CValuesRef<*>?, usMsg: UInt, wParam: ULong, lParam: Long): Int = memScoped { FontInstallerDlgProc(hWnd?.getPointer(this), usMsg, wParam, lParam) }
    fun UpdateExternalFonts(hPrinter: CValue<PRINTER_HANDLE>, hHeap: CPointer<*>?, pwstrCartridges: CPointer<*>?): Int = checkHresult(abiIPrintOemUI_16(ptr, hPrinter, hHeap, pwstrCartridges))
    fun UpdateExternalFonts(hPrinter: CValue<PRINTER_HANDLE>, hHeap: CValuesRef<*>?, pwstrCartridges: CValuesRef<*>?): Int = memScoped { UpdateExternalFonts(hPrinter, hHeap?.getPointer(this), pwstrCartridges?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6a7a9d0u, 0x774cu, 0x11d1u, 0x947f00a0c90640b8uL)
    }
}

interface IPrintOemUIImpl : IPrintOemCommonImpl {
    fun PublishDriverInterface(pIUnknown: COpaquePointer?): Int
    fun CommonUIProp(dwMode: UInt, pOemCUIPParam: COpaquePointer?): Int
    fun DocumentPropertySheets(pPSUIInfo: COpaquePointer?, lParam: Long): Int
    fun DevicePropertySheets(pPSUIInfo: COpaquePointer?, lParam: Long): Int
    fun DevQueryPrintEx(poemuiobj: COpaquePointer?, pDQPInfo: COpaquePointer?, pPublicDM: COpaquePointer?, pOEMDM: COpaquePointer?): Int
    fun DeviceCapabilitiesA(poemuiobj: COpaquePointer?, hPrinter: COpaquePointer?, pDeviceName: COpaquePointer?, wCapability: UShort, pOutput: COpaquePointer?, pPublicDM: COpaquePointer?, pOEMDM: COpaquePointer?, dwOld: UInt, dwResult: COpaquePointer?): Int
    fun UpgradePrinter(dwLevel: UInt, pDriverUpgradeInfo: COpaquePointer?): Int
    fun PrinterEvent(pPrinterName: COpaquePointer?, iDriverEvent: Int, dwFlags: UInt, lParam: Long): Int
    fun DriverEvent(dwDriverEvent: UInt, dwLevel: UInt, pDriverInfo: COpaquePointer?, lParam: Long): Int
    fun FontInstallerDlgProc(hWnd: COpaquePointer?, usMsg: UInt, wParam: ULong, lParam: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6a7a9d0u, 0x774cu, 0x11d1u, 0x947f00a0c90640b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc6a7a9d0u, 0x774cu, 0x11d1u, 0x947f00a0c90640b8uL), guidOf(0x7f42285eu, 0x91d5u, 0x11d1u, 0x882000c04fb961ecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IPrintOemUIImpl).GetInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintOemUIImpl).DevMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintOemUIImpl).PublishDriverInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintOemUIImpl).CommonUIProp(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long -> implemented(self) { (it as IPrintOemUIImpl).DocumentPropertySheets(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long -> implemented(self) { (it as IPrintOemUIImpl).DevicePropertySheets(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPrintOemUIImpl).DevQueryPrintEx(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IPrintOemUIImpl).DeviceCapabilitiesA(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintOemUIImpl).UpgradePrinter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: Long -> implemented(self) { (it as IPrintOemUIImpl).PrinterEvent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Long -> implemented(self) { (it as IPrintOemUIImpl).DriverEvent(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as IPrintOemUIImpl).FontInstallerDlgProc(a0, a1, a2, a3) } },
                null,
            ))
        }
    }
}

private fun abiIPrintOemUI2_17(self: COpaquePointer?, a0: CValue<PRINTER_HANDLE>, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = memScoped { method(self, 17).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(a1), a2.toInt(), address(a3)) }

private fun abiIPrintOemUI2_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPrintOemUI2_19(self: COpaquePointer?, a0: CValue<PRINTER_HANDLE>, a1: CPointer<*>?, a2: Int, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(a1), a2, a3.toInt(), address(a4), a5.toInt(), address(a6), address(a7)) }

open class IPrintOemUI2(ptr: COpaquePointer) : IPrintOemUI(ptr) {
    fun QueryJobAttributes(hPrinter: CValue<PRINTER_HANDLE>, pDevmode: CPointer<*>?, dwLevel: UInt, lpAttributeInfo: CPointer<*>?): Int = checkHresult(abiIPrintOemUI2_17(ptr, hPrinter, pDevmode, dwLevel, lpAttributeInfo))
    fun QueryJobAttributes(hPrinter: CValue<PRINTER_HANDLE>, pDevmode: CValuesRef<*>?, dwLevel: UInt, lpAttributeInfo: CValuesRef<*>?): Int = memScoped { QueryJobAttributes(hPrinter, pDevmode?.getPointer(this), dwLevel, lpAttributeInfo?.getPointer(this)) }
    fun HideStandardUI(dwMode: UInt): Int = checkHresult(abiIPrintOemUI2_18(ptr, dwMode))
    fun DocumentEvent(hPrinter: CValue<PRINTER_HANDLE>, hdc: CPointer<*>?, iEsc: Int, cbIn: UInt, pvIn: CPointer<*>?, cbOut: UInt, pvOut: CPointer<*>?, piResult: CPointer<*>?): Int = checkHresult(abiIPrintOemUI2_19(ptr, hPrinter, hdc, iEsc, cbIn, pvIn, cbOut, pvOut, piResult))
    fun DocumentEvent(hPrinter: CValue<PRINTER_HANDLE>, hdc: CValuesRef<*>?, iEsc: Int, cbIn: UInt, pvIn: CValuesRef<*>?, cbOut: UInt, pvOut: CValuesRef<*>?, piResult: CValuesRef<*>?): Int = memScoped { DocumentEvent(hPrinter, hdc?.getPointer(this), iEsc, cbIn, pvIn?.getPointer(this), cbOut, pvOut?.getPointer(this), piResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x292515f9u, 0xb54bu, 0x489bu, 0x9275bab56821395euL)
    }
}

interface IPrintOemUI2Impl : IPrintOemUIImpl {
    fun HideStandardUI(dwMode: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x292515f9u, 0xb54bu, 0x489bu, 0x9275bab56821395euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x292515f9u, 0xb54bu, 0x489bu, 0x9275bab56821395euL), guidOf(0xc6a7a9d0u, 0x774cu, 0x11d1u, 0x947f00a0c90640b8uL), guidOf(0x7f42285eu, 0x91d5u, 0x11d1u, 0x882000c04fb961ecuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IPrintOemUI2Impl).GetInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintOemUI2Impl).DevMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintOemUI2Impl).PublishDriverInterface(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintOemUI2Impl).CommonUIProp(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long -> implemented(self) { (it as IPrintOemUI2Impl).DocumentPropertySheets(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long -> implemented(self) { (it as IPrintOemUI2Impl).DevicePropertySheets(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPrintOemUI2Impl).DevQueryPrintEx(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IPrintOemUI2Impl).DeviceCapabilitiesA(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintOemUI2Impl).UpgradePrinter(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: Long -> implemented(self) { (it as IPrintOemUI2Impl).PrinterEvent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: Long -> implemented(self) { (it as IPrintOemUI2Impl).DriverEvent(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: ULong, a3: Long -> implemented(self) { (it as IPrintOemUI2Impl).FontInstallerDlgProc(a0, a1, a2, a3) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPrintOemUI2Impl).HideStandardUI(a0) } },
                null,
            ))
        }
    }
}

private fun abiIPrintOemUIMXDC_3(self: COpaquePointer?, a0: CValue<PRINTER_HANDLE>, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PRINTER_HANDLE>()), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5)) }

private fun abiIPrintOemUIMXDC_4(self: COpaquePointer?, a0: CValue<PRINTER_HANDLE>, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PRINTER_HANDLE>()), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5)) }

private fun abiIPrintOemUIMXDC_5(self: COpaquePointer?, a0: CValue<PRINTER_HANDLE>, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PRINTER_HANDLE>()), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5)) }

open class IPrintOemUIMXDC(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AdjustImageableArea(hPrinter: CValue<PRINTER_HANDLE>, cbDevMode: UInt, pDevMode: CPointer<*>?, cbOEMDM: UInt, pOEMDM: CPointer<*>?, prclImageableArea: CPointer<*>?): Int = checkHresult(abiIPrintOemUIMXDC_3(ptr, hPrinter, cbDevMode, pDevMode, cbOEMDM, pOEMDM, prclImageableArea))
    fun AdjustImageableArea(hPrinter: CValue<PRINTER_HANDLE>, cbDevMode: UInt, pDevMode: CValuesRef<*>?, cbOEMDM: UInt, pOEMDM: CValuesRef<*>?, prclImageableArea: CValuesRef<*>?): Int = memScoped { AdjustImageableArea(hPrinter, cbDevMode, pDevMode?.getPointer(this), cbOEMDM, pOEMDM?.getPointer(this), prclImageableArea?.getPointer(this)) }
    fun AdjustImageCompression(hPrinter: CValue<PRINTER_HANDLE>, cbDevMode: UInt, pDevMode: CPointer<*>?, cbOEMDM: UInt, pOEMDM: CPointer<*>?, pCompressionMode: CPointer<*>?): Int = checkHresult(abiIPrintOemUIMXDC_4(ptr, hPrinter, cbDevMode, pDevMode, cbOEMDM, pOEMDM, pCompressionMode))
    fun AdjustImageCompression(hPrinter: CValue<PRINTER_HANDLE>, cbDevMode: UInt, pDevMode: CValuesRef<*>?, cbOEMDM: UInt, pOEMDM: CValuesRef<*>?, pCompressionMode: CValuesRef<*>?): Int = memScoped { AdjustImageCompression(hPrinter, cbDevMode, pDevMode?.getPointer(this), cbOEMDM, pOEMDM?.getPointer(this), pCompressionMode?.getPointer(this)) }
    fun AdjustDPI(hPrinter: CValue<PRINTER_HANDLE>, cbDevMode: UInt, pDevMode: CPointer<*>?, cbOEMDM: UInt, pOEMDM: CPointer<*>?, pDPI: CPointer<*>?): Int = checkHresult(abiIPrintOemUIMXDC_5(ptr, hPrinter, cbDevMode, pDevMode, cbOEMDM, pOEMDM, pDPI))
    fun AdjustDPI(hPrinter: CValue<PRINTER_HANDLE>, cbDevMode: UInt, pDevMode: CValuesRef<*>?, cbOEMDM: UInt, pOEMDM: CValuesRef<*>?, pDPI: CValuesRef<*>?): Int = memScoped { AdjustDPI(hPrinter, cbDevMode, pDevMode?.getPointer(this), cbOEMDM, pOEMDM?.getPointer(this), pDPI?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7349d725u, 0xe2c1u, 0x4dcau, 0xafb5c13e91bc9306uL)
    }
}

interface IPrintOemUIMXDCImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7349d725u, 0xe2c1u, 0x4dcau, 0xafb5c13e91bc9306uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7349d725u, 0xe2c1u, 0x4dcau, 0xafb5c13e91bc9306uL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIPrintPipelineFilter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintPipelineFilter_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintPipelineFilter_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrintPipelineFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitializeFilter(pINegotiation: CPointer<*>?, pIPropertyBag: CPointer<*>?, pIPipelineControl: CPointer<*>?): Int = checkHresult(abiIPrintPipelineFilter_3(ptr, pINegotiation, pIPropertyBag, pIPipelineControl))
    fun InitializeFilter(pINegotiation: CValuesRef<*>?, pIPropertyBag: CValuesRef<*>?, pIPipelineControl: CValuesRef<*>?): Int = memScoped { InitializeFilter(pINegotiation?.getPointer(this), pIPropertyBag?.getPointer(this), pIPipelineControl?.getPointer(this)) }
    fun ShutdownOperation(): Int = checkHresult(abiIPrintPipelineFilter_4(ptr))
    fun StartOperation(): Int = checkHresult(abiIPrintPipelineFilter_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcdb62fc0u, 0x8bedu, 0x434eu, 0x86fba2cae55f19eauL)
    }
}

interface IPrintPipelineFilterImpl {
    fun InitializeFilter(pINegotiation: COpaquePointer?, pIPropertyBag: COpaquePointer?, pIPipelineControl: COpaquePointer?): Int
    fun ShutdownOperation(): Int
    fun StartOperation(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcdb62fc0u, 0x8bedu, 0x434eu, 0x86fba2cae55f19eauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcdb62fc0u, 0x8bedu, 0x434eu, 0x86fba2cae55f19eauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintPipelineFilterImpl).InitializeFilter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintPipelineFilterImpl).ShutdownOperation() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintPipelineFilterImpl).StartOperation() } },
            ))
        }
    }
}

private fun abiIPrintPipelineManagerControl_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPrintPipelineManagerControl_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrintPipelineManagerControl(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RequestShutdown(hrReason: Int, pReason: CPointer<*>?): Int = checkHresult(abiIPrintPipelineManagerControl_3(ptr, hrReason, pReason))
    fun RequestShutdown(hrReason: Int, pReason: CValuesRef<*>?): Int = memScoped { RequestShutdown(hrReason, pReason?.getPointer(this)) }
    fun FilterFinished(): Int = checkHresult(abiIPrintPipelineManagerControl_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa3e4910u, 0x5889u, 0x4681u, 0x91ef823ad4ed4e44uL)
    }
}

interface IPrintPipelineManagerControlImpl {
    fun RequestShutdown(hrReason: Int, pReason: COpaquePointer?): Int
    fun FilterFinished(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa3e4910u, 0x5889u, 0x4681u, 0x91ef823ad4ed4e44uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa3e4910u, 0x5889u, 0x4681u, 0x91ef823ad4ed4e44uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPrintPipelineManagerControlImpl).RequestShutdown(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintPipelineManagerControlImpl).FilterFinished() } },
            ))
        }
    }
}

private fun abiIPrintPipelineProgressReport_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPrintPipelineProgressReport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReportProgress(update: Int): Int = checkHresult(abiIPrintPipelineProgressReport_3(ptr, update))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedc12c7cu, 0xed40u, 0x4ea5u, 0x96a65e4397497a61uL)
    }
}

interface IPrintPipelineProgressReportImpl {
    fun ReportProgress(update: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedc12c7cu, 0xed40u, 0x4ea5u, 0x96a65e4397497a61uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xedc12c7cu, 0xed40u, 0x4ea5u, 0x96a65e4397497a61uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPrintPipelineProgressReportImpl).ReportProgress(a0) } },
            ))
        }
    }
}

private fun abiIPrintPipelinePropertyBag_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintPipelinePropertyBag_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintPipelinePropertyBag_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintPipelinePropertyBag(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AddProperty(pszName: CPointer<*>?, pVar: CPointer<*>?): Int = checkHresult(abiIPrintPipelinePropertyBag_3(ptr, pszName, pVar))
    fun AddProperty(pszName: CValuesRef<*>?, pVar: CValuesRef<*>?): Int = memScoped { AddProperty(pszName?.getPointer(this), pVar?.getPointer(this)) }
    fun GetProperty(pszName: CPointer<*>?, pVar: CPointer<*>?): Int = checkHresult(abiIPrintPipelinePropertyBag_4(ptr, pszName, pVar))
    fun GetProperty(pszName: CValuesRef<*>?, pVar: CValuesRef<*>?): Int = memScoped { GetProperty(pszName?.getPointer(this), pVar?.getPointer(this)) }
    fun DeleteProperty(pszName: CPointer<*>?): Int = abiIPrintPipelinePropertyBag_5(ptr, pszName)
    fun DeleteProperty(pszName: CValuesRef<*>?): Int = memScoped { DeleteProperty(pszName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b8c99dcu, 0x7892u, 0x4a95u, 0x8a0457422e9fbb47uL)
    }
}

interface IPrintPipelinePropertyBagImpl {
    fun AddProperty(pszName: COpaquePointer?, pVar: COpaquePointer?): Int
    fun GetProperty(pszName: COpaquePointer?, pVar: COpaquePointer?): Int
    fun DeleteProperty(pszName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b8c99dcu, 0x7892u, 0x4a95u, 0x8a0457422e9fbb47uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8b8c99dcu, 0x7892u, 0x4a95u, 0x8a0457422e9fbb47uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintPipelinePropertyBagImpl).AddProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintPipelinePropertyBagImpl).GetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintPipelinePropertyBagImpl).DeleteProperty(a0) } },
            ))
        }
    }
}

private fun abiIPrintPreviewDxgiPackageTarget_3(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIPrintPreviewDxgiPackageTarget_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Float, a3: Float): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Float, Float) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, a3)

private fun abiIPrintPreviewDxgiPackageTarget_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrintPreviewDxgiPackageTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetJobPageCount(countType: Int, count: UInt): Int = checkHresult(abiIPrintPreviewDxgiPackageTarget_3(ptr, countType, count))
    fun DrawPage(jobPageNumber: UInt, pageImage: CPointer<*>?, dpiX: Float, dpiY: Float): Int = checkHresult(abiIPrintPreviewDxgiPackageTarget_4(ptr, jobPageNumber, pageImage, dpiX, dpiY))
    fun DrawPage(jobPageNumber: UInt, pageImage: CValuesRef<*>?, dpiX: Float, dpiY: Float): Int = memScoped { DrawPage(jobPageNumber, pageImage?.getPointer(this), dpiX, dpiY) }
    fun InvalidatePreview(): Int = checkHresult(abiIPrintPreviewDxgiPackageTarget_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a6dd0adu, 0x1e2au, 0x4e99u, 0xa5ba91f17818290euL)
    }
}

interface IPrintPreviewDxgiPackageTargetImpl {
    fun SetJobPageCount(countType: Int, count: UInt): Int
    fun DrawPage(jobPageNumber: UInt, pageImage: COpaquePointer?, dpiX: Float, dpiY: Float): Int
    fun InvalidatePreview(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a6dd0adu, 0x1e2au, 0x4e99u, 0xa5ba91f17818290euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a6dd0adu, 0x1e2au, 0x4e99u, 0xa5ba91f17818290euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IPrintPreviewDxgiPackageTargetImpl).SetJobPageCount(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: Float, a3: Float -> implemented(self) { (it as IPrintPreviewDxgiPackageTargetImpl).DrawPage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintPreviewDxgiPackageTargetImpl).InvalidatePreview() } },
            ))
        }
    }
}

private fun abiIPrintReadStream_3(self: COpaquePointer?, a0: Long, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIPrintReadStream_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IPrintReadStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Seek(dlibMove: Long, dwOrigin: UInt, plibNewPosition: CPointer<*>?): Int = checkHresult(abiIPrintReadStream_3(ptr, dlibMove, dwOrigin, plibNewPosition))
    fun Seek(dlibMove: Long, dwOrigin: UInt, plibNewPosition: CValuesRef<*>?): Int = memScoped { Seek(dlibMove, dwOrigin, plibNewPosition?.getPointer(this)) }
    fun ReadBytes(pvBuffer: CPointer<*>?, cbRequested: UInt, pcbRead: CPointer<*>?, pbEndOfFile: CPointer<*>?): Int = checkHresult(abiIPrintReadStream_4(ptr, pvBuffer, cbRequested, pcbRead, pbEndOfFile))
    fun ReadBytes(pvBuffer: CValuesRef<*>?, cbRequested: UInt, pcbRead: CValuesRef<*>?, pbEndOfFile: CValuesRef<*>?): Int = memScoped { ReadBytes(pvBuffer?.getPointer(this), cbRequested, pcbRead?.getPointer(this), pbEndOfFile?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d47a67cu, 0x66ccu, 0x4430u, 0x850edaf466fe5bc4uL)
    }
}

interface IPrintReadStreamImpl {
    fun Seek(dlibMove: Long, dwOrigin: UInt, plibNewPosition: COpaquePointer?): Int
    fun ReadBytes(pvBuffer: COpaquePointer?, cbRequested: UInt, pcbRead: COpaquePointer?, pbEndOfFile: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d47a67cu, 0x66ccu, 0x4430u, 0x850edaf466fe5bc4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4d47a67cu, 0x66ccu, 0x4430u, 0x850edaf466fe5bc4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintReadStreamImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IPrintReadStreamImpl).ReadBytes(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIPrintReadStreamFactory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintReadStreamFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStream(ppStream: CPointer<*>?): Int = checkHresult(abiIPrintReadStreamFactory_3(ptr, ppStream))
    fun GetStream(ppStream: CValuesRef<*>?): Int = memScoped { GetStream(ppStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacb971e3u, 0xdf8du, 0x4fc2u, 0xbee60609d15f3cf9uL)
    }
}

interface IPrintReadStreamFactoryImpl {
    fun GetStream(ppStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xacb971e3u, 0xdf8du, 0x4fc2u, 0xbee60609d15f3cf9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xacb971e3u, 0xdf8du, 0x4fc2u, 0xbee60609d15f3cf9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintReadStreamFactoryImpl).GetStream(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaAsyncOperation_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintSchemaAsyncOperation_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrintSchemaAsyncOperation(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Start(): Int = checkHresult(abiIPrintSchemaAsyncOperation_7(ptr))
    fun Cancel(): Int = checkHresult(abiIPrintSchemaAsyncOperation_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x143c8dcbu, 0xd37fu, 0x47f7u, 0x88e86b1d21f2c5f7uL)
    }
}

interface IPrintSchemaAsyncOperationImpl : windows.win32.system.com.IDispatchImpl {
    fun Start(): Int
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x143c8dcbu, 0xd37fu, 0x47f7u, 0x88e86b1d21f2c5f7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x143c8dcbu, 0xd37fu, 0x47f7u, 0x88e86b1d21f2c5f7uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaAsyncOperationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaAsyncOperationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaAsyncOperationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaAsyncOperationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintSchemaAsyncOperationImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintSchemaAsyncOperationImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIPrintSchemaAsyncOperationEvent_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IPrintSchemaAsyncOperationEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Completed(pTicket: CPointer<*>?, hrOperation: Int): Int = checkHresult(abiIPrintSchemaAsyncOperationEvent_7(ptr, pTicket, hrOperation))
    fun Completed(pTicket: CValuesRef<*>?, hrOperation: Int): Int = memScoped { Completed(pTicket?.getPointer(this), hrOperation) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23adbb16u, 0x133u, 0x4906u, 0xb29a1dce1d026379uL)
    }
}

interface IPrintSchemaAsyncOperationEventImpl : windows.win32.system.com.IDispatchImpl {
    fun Completed(pTicket: COpaquePointer?, hrOperation: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23adbb16u, 0x133u, 0x4906u, 0xb29a1dce1d026379uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23adbb16u, 0x133u, 0x4906u, 0xb29a1dce1d026379uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaAsyncOperationEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaAsyncOperationEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaAsyncOperationEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaAsyncOperationEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPrintSchemaAsyncOperationEventImpl).Completed(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrintSchemaCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintSchemaCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintSchemaCapabilities_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaCapabilities_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaCapabilities_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaCapabilities_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintSchemaCapabilities_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPrintSchemaCapabilities(ptr: COpaquePointer) : IPrintSchemaElement(ptr) {
    fun GetFeatureByKeyName(bstrKeyName: CPointer<*>?, ppFeature: CPointer<*>?): Int = checkHresult(abiIPrintSchemaCapabilities_10(ptr, bstrKeyName, ppFeature))
    fun GetFeatureByKeyName(bstrKeyName: CValuesRef<*>?, ppFeature: CValuesRef<*>?): Int = memScoped { GetFeatureByKeyName(bstrKeyName?.getPointer(this), ppFeature?.getPointer(this)) }
    fun GetFeature(bstrName: CPointer<*>?, bstrNamespaceUri: CPointer<*>?, ppFeature: CPointer<*>?): Int = checkHresult(abiIPrintSchemaCapabilities_11(ptr, bstrName, bstrNamespaceUri, ppFeature))
    fun GetFeature(bstrName: CValuesRef<*>?, bstrNamespaceUri: CValuesRef<*>?, ppFeature: CValuesRef<*>?): Int = memScoped { GetFeature(bstrName?.getPointer(this), bstrNamespaceUri?.getPointer(this), ppFeature?.getPointer(this)) }
    fun get_PageImageableSize(ppPageImageableSize: CPointer<*>?): Int = checkHresult(abiIPrintSchemaCapabilities_12(ptr, ppPageImageableSize))
    fun get_PageImageableSize(ppPageImageableSize: CValuesRef<*>?): Int = memScoped { get_PageImageableSize(ppPageImageableSize?.getPointer(this)) }
    fun get_JobCopiesAllDocumentsMinValue(pulJobCopiesAllDocumentsMinValue: CPointer<*>?): Int = checkHresult(abiIPrintSchemaCapabilities_13(ptr, pulJobCopiesAllDocumentsMinValue))
    fun get_JobCopiesAllDocumentsMinValue(pulJobCopiesAllDocumentsMinValue: CValuesRef<*>?): Int = memScoped { get_JobCopiesAllDocumentsMinValue(pulJobCopiesAllDocumentsMinValue?.getPointer(this)) }
    fun get_JobCopiesAllDocumentsMaxValue(pulJobCopiesAllDocumentsMaxValue: CPointer<*>?): Int = checkHresult(abiIPrintSchemaCapabilities_14(ptr, pulJobCopiesAllDocumentsMaxValue))
    fun get_JobCopiesAllDocumentsMaxValue(pulJobCopiesAllDocumentsMaxValue: CValuesRef<*>?): Int = memScoped { get_JobCopiesAllDocumentsMaxValue(pulJobCopiesAllDocumentsMaxValue?.getPointer(this)) }
    fun GetSelectedOptionInPrintTicket(pFeature: CPointer<*>?, ppOption: CPointer<*>?): Int = checkHresult(abiIPrintSchemaCapabilities_15(ptr, pFeature, ppOption))
    fun GetSelectedOptionInPrintTicket(pFeature: CValuesRef<*>?, ppOption: CValuesRef<*>?): Int = memScoped { GetSelectedOptionInPrintTicket(pFeature?.getPointer(this), ppOption?.getPointer(this)) }
    fun GetOptions(pFeature: CPointer<*>?, ppOptionCollection: CPointer<*>?): Int = checkHresult(abiIPrintSchemaCapabilities_16(ptr, pFeature, ppOptionCollection))
    fun GetOptions(pFeature: CValuesRef<*>?, ppOptionCollection: CValuesRef<*>?): Int = memScoped { GetOptions(pFeature?.getPointer(this), ppOptionCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a577640u, 0x501du, 0x4927u, 0xbcd05ef57a7ed175uL)
    }
}

interface IPrintSchemaCapabilitiesImpl : IPrintSchemaElementImpl {
    fun GetFeatureByKeyName(bstrKeyName: COpaquePointer?, ppFeature: COpaquePointer?): Int
    fun GetFeature(bstrName: COpaquePointer?, bstrNamespaceUri: COpaquePointer?, ppFeature: COpaquePointer?): Int
    fun get_PageImageableSize(ppPageImageableSize: COpaquePointer?): Int
    fun get_JobCopiesAllDocumentsMinValue(pulJobCopiesAllDocumentsMinValue: COpaquePointer?): Int
    fun get_JobCopiesAllDocumentsMaxValue(pulJobCopiesAllDocumentsMaxValue: COpaquePointer?): Int
    fun GetSelectedOptionInPrintTicket(pFeature: COpaquePointer?, ppOption: COpaquePointer?): Int
    fun GetOptions(pFeature: COpaquePointer?, ppOptionCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a577640u, 0x501du, 0x4927u, 0xbcd05ef57a7ed175uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5a577640u, 0x501du, 0x4927u, 0xbcd05ef57a7ed175uL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).GetFeatureByKeyName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).GetFeature(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).get_PageImageableSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).get_JobCopiesAllDocumentsMinValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).get_JobCopiesAllDocumentsMaxValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).GetSelectedOptionInPrintTicket(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilitiesImpl).GetOptions(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrintSchemaCapabilities2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPrintSchemaCapabilities2(ptr: COpaquePointer) : IPrintSchemaCapabilities(ptr) {
    fun GetParameterDefinition(bstrName: CPointer<*>?, bstrNamespaceUri: CPointer<*>?, ppParameterDefinition: CPointer<*>?): Int = checkHresult(abiIPrintSchemaCapabilities2_17(ptr, bstrName, bstrNamespaceUri, ppParameterDefinition))
    fun GetParameterDefinition(bstrName: CValuesRef<*>?, bstrNamespaceUri: CValuesRef<*>?, ppParameterDefinition: CValuesRef<*>?): Int = memScoped { GetParameterDefinition(bstrName?.getPointer(this), bstrNamespaceUri?.getPointer(this), ppParameterDefinition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb58845f4u, 0x9970u, 0x4d87u, 0xa636169fb82ed642uL)
    }
}

interface IPrintSchemaCapabilities2Impl : IPrintSchemaCapabilitiesImpl {
    fun GetParameterDefinition(bstrName: COpaquePointer?, bstrNamespaceUri: COpaquePointer?, ppParameterDefinition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb58845f4u, 0x9970u, 0x4d87u, 0xa636169fb82ed642uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb58845f4u, 0x9970u, 0x4d87u, 0xa636169fb82ed642uL), guidOf(0x5a577640u, 0x501du, 0x4927u, 0xbcd05ef57a7ed175uL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).GetFeatureByKeyName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).GetFeature(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).get_PageImageableSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).get_JobCopiesAllDocumentsMinValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).get_JobCopiesAllDocumentsMaxValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).GetSelectedOptionInPrintTicket(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).GetOptions(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaCapabilities2Impl).GetParameterDefinition(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPrintSchemaDisplayableElement_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintSchemaDisplayableElement(ptr: COpaquePointer) : IPrintSchemaElement(ptr) {
    fun get_DisplayName(pbstrDisplayName: CPointer<*>?): Int = checkHresult(abiIPrintSchemaDisplayableElement_10(ptr, pbstrDisplayName))
    fun get_DisplayName(pbstrDisplayName: CValuesRef<*>?): Int = memScoped { get_DisplayName(pbstrDisplayName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf45af49u, 0xd6aau, 0x407du, 0xbf873912236e9d94uL)
    }
}

interface IPrintSchemaDisplayableElementImpl : IPrintSchemaElementImpl {
    fun get_DisplayName(pbstrDisplayName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf45af49u, 0xd6aau, 0x407du, 0xbf873912236e9d94uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaf45af49u, 0xd6aau, 0x407du, 0xbf873912236e9d94uL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaDisplayableElementImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaDisplayableElementImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaDisplayableElementImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaDisplayableElementImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaDisplayableElementImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaDisplayableElementImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaDisplayableElementImpl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaDisplayableElementImpl).get_DisplayName(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaElement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaElement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintSchemaElement(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_XmlNode(ppXmlNode: CPointer<*>?): Int = checkHresult(abiIPrintSchemaElement_7(ptr, ppXmlNode))
    fun get_XmlNode(ppXmlNode: CValuesRef<*>?): Int = memScoped { get_XmlNode(ppXmlNode?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIPrintSchemaElement_8(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_NamespaceUri(pbstrNamespaceUri: CPointer<*>?): Int = checkHresult(abiIPrintSchemaElement_9(ptr, pbstrNamespaceUri))
    fun get_NamespaceUri(pbstrNamespaceUri: CValuesRef<*>?): Int = memScoped { get_NamespaceUri(pbstrNamespaceUri?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL)
    }
}

interface IPrintSchemaElementImpl : windows.win32.system.com.IDispatchImpl {
    fun get_XmlNode(ppXmlNode: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_NamespaceUri(pbstrNamespaceUri: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaElementImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaElementImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaElementImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaElementImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaElementImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaElementImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaElementImpl).get_NamespaceUri(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaFeature_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaFeature_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaFeature_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaFeature_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintSchemaFeature_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintSchemaFeature(ptr: COpaquePointer) : IPrintSchemaDisplayableElement(ptr) {
    fun get_SelectedOption(ppOption: CPointer<*>?): Int = checkHresult(abiIPrintSchemaFeature_11(ptr, ppOption))
    fun get_SelectedOption(ppOption: CValuesRef<*>?): Int = memScoped { get_SelectedOption(ppOption?.getPointer(this)) }
    fun put_SelectedOption(pOption: CPointer<*>?): Int = checkHresult(abiIPrintSchemaFeature_12(ptr, pOption))
    fun put_SelectedOption(pOption: CValuesRef<*>?): Int = memScoped { put_SelectedOption(pOption?.getPointer(this)) }
    fun get_SelectionType(pSelectionType: CPointer<*>?): Int = checkHresult(abiIPrintSchemaFeature_13(ptr, pSelectionType))
    fun get_SelectionType(pSelectionType: CValuesRef<*>?): Int = memScoped { get_SelectionType(pSelectionType?.getPointer(this)) }
    fun GetOption(bstrName: CPointer<*>?, bstrNamespaceUri: CPointer<*>?, ppOption: CPointer<*>?): Int = checkHresult(abiIPrintSchemaFeature_14(ptr, bstrName, bstrNamespaceUri, ppOption))
    fun GetOption(bstrName: CValuesRef<*>?, bstrNamespaceUri: CValuesRef<*>?, ppOption: CValuesRef<*>?): Int = memScoped { GetOption(bstrName?.getPointer(this), bstrNamespaceUri?.getPointer(this), ppOption?.getPointer(this)) }
    fun get_DisplayUI(pbShow: CPointer<*>?): Int = checkHresult(abiIPrintSchemaFeature_15(ptr, pbShow))
    fun get_DisplayUI(pbShow: CValuesRef<*>?): Int = memScoped { get_DisplayUI(pbShow?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef189461u, 0x5d62u, 0x4626u, 0x8e57ff83583c4826uL)
    }
}

interface IPrintSchemaFeatureImpl : IPrintSchemaDisplayableElementImpl {
    fun get_SelectedOption(ppOption: COpaquePointer?): Int
    fun put_SelectedOption(pOption: COpaquePointer?): Int
    fun get_SelectionType(pSelectionType: COpaquePointer?): Int
    fun GetOption(bstrName: COpaquePointer?, bstrNamespaceUri: COpaquePointer?, ppOption: COpaquePointer?): Int
    fun get_DisplayUI(pbShow: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef189461u, 0x5d62u, 0x4626u, 0x8e57ff83583c4826uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xef189461u, 0x5d62u, 0x4626u, 0x8e57ff83583c4826uL), guidOf(0xaf45af49u, 0xd6aau, 0x407du, 0xbf873912236e9d94uL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).get_SelectedOption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).put_SelectedOption(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).get_SelectionType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).GetOption(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaFeatureImpl).get_DisplayUI(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaNUpOption_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintSchemaNUpOption(ptr: COpaquePointer) : IPrintSchemaOption(ptr) {
    fun get_PagesPerSheet(pulPagesPerSheet: CPointer<*>?): Int = checkHresult(abiIPrintSchemaNUpOption_14(ptr, pulPagesPerSheet))
    fun get_PagesPerSheet(pulPagesPerSheet: CValuesRef<*>?): Int = memScoped { get_PagesPerSheet(pulPagesPerSheet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f6342f2u, 0xd848u, 0x42e3u, 0x8995c10a9ef9a3bauL)
    }
}

interface IPrintSchemaNUpOptionImpl : IPrintSchemaOptionImpl {
    fun get_PagesPerSheet(pulPagesPerSheet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f6342f2u, 0xd848u, 0x42e3u, 0x8995c10a9ef9a3bauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1f6342f2u, 0xd848u, 0x42e3u, 0x8995c10a9ef9a3bauL), guidOf(0x66bb2f51u, 0x5844u, 0x4997u, 0x8d704b7cc221cf92uL), guidOf(0xaf45af49u, 0xd6aau, 0x407du, 0xbf873912236e9d94uL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).get_Selected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).get_Constrained(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).GetPropertyValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaNUpOptionImpl).get_PagesPerSheet(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaOption_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaOption_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaOption_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPrintSchemaOption(ptr: COpaquePointer) : IPrintSchemaDisplayableElement(ptr) {
    fun get_Selected(pbIsSelected: CPointer<*>?): Int = checkHresult(abiIPrintSchemaOption_11(ptr, pbIsSelected))
    fun get_Selected(pbIsSelected: CValuesRef<*>?): Int = memScoped { get_Selected(pbIsSelected?.getPointer(this)) }
    fun get_Constrained(pSetting: CPointer<*>?): Int = checkHresult(abiIPrintSchemaOption_12(ptr, pSetting))
    fun get_Constrained(pSetting: CValuesRef<*>?): Int = memScoped { get_Constrained(pSetting?.getPointer(this)) }
    fun GetPropertyValue(bstrName: CPointer<*>?, bstrNamespaceUri: CPointer<*>?, ppXmlValueNode: CPointer<*>?): Int = checkHresult(abiIPrintSchemaOption_13(ptr, bstrName, bstrNamespaceUri, ppXmlValueNode))
    fun GetPropertyValue(bstrName: CValuesRef<*>?, bstrNamespaceUri: CValuesRef<*>?, ppXmlValueNode: CValuesRef<*>?): Int = memScoped { GetPropertyValue(bstrName?.getPointer(this), bstrNamespaceUri?.getPointer(this), ppXmlValueNode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66bb2f51u, 0x5844u, 0x4997u, 0x8d704b7cc221cf92uL)
    }
}

interface IPrintSchemaOptionImpl : IPrintSchemaDisplayableElementImpl {
    fun get_Selected(pbIsSelected: COpaquePointer?): Int
    fun get_Constrained(pSetting: COpaquePointer?): Int
    fun GetPropertyValue(bstrName: COpaquePointer?, bstrNamespaceUri: COpaquePointer?, ppXmlValueNode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66bb2f51u, 0x5844u, 0x4997u, 0x8d704b7cc221cf92uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x66bb2f51u, 0x5844u, 0x4997u, 0x8d704b7cc221cf92uL), guidOf(0xaf45af49u, 0xd6aau, 0x407du, 0xbf873912236e9d94uL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).get_Selected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).get_Constrained(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionImpl).GetPropertyValue(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPrintSchemaOptionCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaOptionCollection_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPrintSchemaOptionCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintSchemaOptionCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pulCount: CPointer<*>?): Int = checkHresult(abiIPrintSchemaOptionCollection_7(ptr, pulCount))
    fun get_Count(pulCount: CValuesRef<*>?): Int = memScoped { get_Count(pulCount?.getPointer(this)) }
    fun GetAt(ulIndex: UInt, ppOption: CPointer<*>?): Int = checkHresult(abiIPrintSchemaOptionCollection_8(ptr, ulIndex, ppOption))
    fun GetAt(ulIndex: UInt, ppOption: CValuesRef<*>?): Int = memScoped { GetAt(ulIndex, ppOption?.getPointer(this)) }
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIPrintSchemaOptionCollection_9(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbaecb0bdu, 0xa946u, 0x4771u, 0xbc30e8b24f8d45c1uL)
    }
}

interface IPrintSchemaOptionCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pulCount: COpaquePointer?): Int
    fun GetAt(ulIndex: UInt, ppOption: COpaquePointer?): Int
    fun get__NewEnum(ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbaecb0bdu, 0xa946u, 0x4771u, 0xbc30e8b24f8d45c1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbaecb0bdu, 0xa946u, 0x4771u, 0xbc30e8b24f8d45c1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaOptionCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaPageImageableSize_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaPageImageableSize_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaPageImageableSize_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaPageImageableSize_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaPageImageableSize_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaPageImageableSize_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintSchemaPageImageableSize(ptr: COpaquePointer) : IPrintSchemaElement(ptr) {
    fun get_ImageableSizeWidthInMicrons(pulImageableSizeWidth: CPointer<*>?): Int = checkHresult(abiIPrintSchemaPageImageableSize_10(ptr, pulImageableSizeWidth))
    fun get_ImageableSizeWidthInMicrons(pulImageableSizeWidth: CValuesRef<*>?): Int = memScoped { get_ImageableSizeWidthInMicrons(pulImageableSizeWidth?.getPointer(this)) }
    fun get_ImageableSizeHeightInMicrons(pulImageableSizeHeight: CPointer<*>?): Int = checkHresult(abiIPrintSchemaPageImageableSize_11(ptr, pulImageableSizeHeight))
    fun get_ImageableSizeHeightInMicrons(pulImageableSizeHeight: CValuesRef<*>?): Int = memScoped { get_ImageableSizeHeightInMicrons(pulImageableSizeHeight?.getPointer(this)) }
    fun get_OriginWidthInMicrons(pulOriginWidth: CPointer<*>?): Int = checkHresult(abiIPrintSchemaPageImageableSize_12(ptr, pulOriginWidth))
    fun get_OriginWidthInMicrons(pulOriginWidth: CValuesRef<*>?): Int = memScoped { get_OriginWidthInMicrons(pulOriginWidth?.getPointer(this)) }
    fun get_OriginHeightInMicrons(pulOriginHeight: CPointer<*>?): Int = checkHresult(abiIPrintSchemaPageImageableSize_13(ptr, pulOriginHeight))
    fun get_OriginHeightInMicrons(pulOriginHeight: CValuesRef<*>?): Int = memScoped { get_OriginHeightInMicrons(pulOriginHeight?.getPointer(this)) }
    fun get_ExtentWidthInMicrons(pulExtentWidth: CPointer<*>?): Int = checkHresult(abiIPrintSchemaPageImageableSize_14(ptr, pulExtentWidth))
    fun get_ExtentWidthInMicrons(pulExtentWidth: CValuesRef<*>?): Int = memScoped { get_ExtentWidthInMicrons(pulExtentWidth?.getPointer(this)) }
    fun get_ExtentHeightInMicrons(pulExtentHeight: CPointer<*>?): Int = checkHresult(abiIPrintSchemaPageImageableSize_15(ptr, pulExtentHeight))
    fun get_ExtentHeightInMicrons(pulExtentHeight: CValuesRef<*>?): Int = memScoped { get_ExtentHeightInMicrons(pulExtentHeight?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c85bf5eu, 0xdc7cu, 0x4f61u, 0x839b4107e1c9b68euL)
    }
}

interface IPrintSchemaPageImageableSizeImpl : IPrintSchemaElementImpl {
    fun get_ImageableSizeWidthInMicrons(pulImageableSizeWidth: COpaquePointer?): Int
    fun get_ImageableSizeHeightInMicrons(pulImageableSizeHeight: COpaquePointer?): Int
    fun get_OriginWidthInMicrons(pulOriginWidth: COpaquePointer?): Int
    fun get_OriginHeightInMicrons(pulOriginHeight: COpaquePointer?): Int
    fun get_ExtentWidthInMicrons(pulExtentWidth: COpaquePointer?): Int
    fun get_ExtentHeightInMicrons(pulExtentHeight: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c85bf5eu, 0xdc7cu, 0x4f61u, 0x839b4107e1c9b68euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7c85bf5eu, 0xdc7cu, 0x4f61u, 0x839b4107e1c9b68euL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).get_ImageableSizeWidthInMicrons(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).get_ImageableSizeHeightInMicrons(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).get_OriginWidthInMicrons(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).get_OriginHeightInMicrons(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).get_ExtentWidthInMicrons(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageImageableSizeImpl).get_ExtentHeightInMicrons(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaPageMediaSizeOption_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaPageMediaSizeOption_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintSchemaPageMediaSizeOption(ptr: COpaquePointer) : IPrintSchemaOption(ptr) {
    fun get_WidthInMicrons(pulWidth: CPointer<*>?): Int = checkHresult(abiIPrintSchemaPageMediaSizeOption_14(ptr, pulWidth))
    fun get_WidthInMicrons(pulWidth: CValuesRef<*>?): Int = memScoped { get_WidthInMicrons(pulWidth?.getPointer(this)) }
    fun get_HeightInMicrons(pulHeight: CPointer<*>?): Int = checkHresult(abiIPrintSchemaPageMediaSizeOption_15(ptr, pulHeight))
    fun get_HeightInMicrons(pulHeight: CValuesRef<*>?): Int = memScoped { get_HeightInMicrons(pulHeight?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68746729u, 0xf493u, 0x4830u, 0xa10f69028774605duL)
    }
}

interface IPrintSchemaPageMediaSizeOptionImpl : IPrintSchemaOptionImpl {
    fun get_WidthInMicrons(pulWidth: COpaquePointer?): Int
    fun get_HeightInMicrons(pulHeight: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68746729u, 0xf493u, 0x4830u, 0xa10f69028774605duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x68746729u, 0xf493u, 0x4830u, 0xa10f69028774605duL), guidOf(0x66bb2f51u, 0x5844u, 0x4997u, 0x8d704b7cc221cf92uL), guidOf(0xaf45af49u, 0xd6aau, 0x407du, 0xbf873912236e9d94uL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).get_Selected(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).get_Constrained(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).GetPropertyValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).get_WidthInMicrons(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaPageMediaSizeOptionImpl).get_HeightInMicrons(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaParameterDefinition_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaParameterDefinition_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaParameterDefinition_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaParameterDefinition_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaParameterDefinition_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintSchemaParameterDefinition(ptr: COpaquePointer) : IPrintSchemaDisplayableElement(ptr) {
    fun get_UserInputRequired(pbIsRequired: CPointer<*>?): Int = checkHresult(abiIPrintSchemaParameterDefinition_11(ptr, pbIsRequired))
    fun get_UserInputRequired(pbIsRequired: CValuesRef<*>?): Int = memScoped { get_UserInputRequired(pbIsRequired?.getPointer(this)) }
    fun get_UnitType(pbstrUnitType: CPointer<*>?): Int = checkHresult(abiIPrintSchemaParameterDefinition_12(ptr, pbstrUnitType))
    fun get_UnitType(pbstrUnitType: CValuesRef<*>?): Int = memScoped { get_UnitType(pbstrUnitType?.getPointer(this)) }
    fun get_DataType(pDataType: CPointer<*>?): Int = checkHresult(abiIPrintSchemaParameterDefinition_13(ptr, pDataType))
    fun get_DataType(pDataType: CValuesRef<*>?): Int = memScoped { get_DataType(pDataType?.getPointer(this)) }
    fun get_RangeMin(pRangeMin: CPointer<*>?): Int = checkHresult(abiIPrintSchemaParameterDefinition_14(ptr, pRangeMin))
    fun get_RangeMin(pRangeMin: CValuesRef<*>?): Int = memScoped { get_RangeMin(pRangeMin?.getPointer(this)) }
    fun get_RangeMax(pRangeMax: CPointer<*>?): Int = checkHresult(abiIPrintSchemaParameterDefinition_15(ptr, pRangeMax))
    fun get_RangeMax(pRangeMax: CValuesRef<*>?): Int = memScoped { get_RangeMax(pRangeMax?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5ade81eu, 0xe61u, 0x4fe1u, 0x81c6c333e4ffe0f1uL)
    }
}

interface IPrintSchemaParameterDefinitionImpl : IPrintSchemaDisplayableElementImpl {
    fun get_UserInputRequired(pbIsRequired: COpaquePointer?): Int
    fun get_UnitType(pbstrUnitType: COpaquePointer?): Int
    fun get_DataType(pDataType: COpaquePointer?): Int
    fun get_RangeMin(pRangeMin: COpaquePointer?): Int
    fun get_RangeMax(pRangeMax: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5ade81eu, 0xe61u, 0x4fe1u, 0x81c6c333e4ffe0f1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb5ade81eu, 0xe61u, 0x4fe1u, 0x81c6c333e4ffe0f1uL), guidOf(0xaf45af49u, 0xd6aau, 0x407du, 0xbf873912236e9d94uL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).get_DisplayName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).get_UserInputRequired(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).get_UnitType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).get_DataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).get_RangeMin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterDefinitionImpl).get_RangeMax(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaParameterInitializer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaParameterInitializer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintSchemaParameterInitializer(ptr: COpaquePointer) : IPrintSchemaElement(ptr) {
    fun get_Value(pVar: CPointer<*>?): Int = checkHresult(abiIPrintSchemaParameterInitializer_10(ptr, pVar))
    fun get_Value(pVar: CValuesRef<*>?): Int = memScoped { get_Value(pVar?.getPointer(this)) }
    fun put_Value(pVar: CPointer<*>?): Int = checkHresult(abiIPrintSchemaParameterInitializer_11(ptr, pVar))
    fun put_Value(pVar: CValuesRef<*>?): Int = memScoped { put_Value(pVar?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52027082u, 0xb74u, 0x4648u, 0x9564828cc6cb656cuL)
    }
}

interface IPrintSchemaParameterInitializerImpl : IPrintSchemaElementImpl {
    fun get_Value(pVar: COpaquePointer?): Int
    fun put_Value(pVar: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52027082u, 0xb74u, 0x4648u, 0x9564828cc6cb656cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x52027082u, 0xb74u, 0x4648u, 0x9564828cc6cb656cuL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterInitializerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterInitializerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterInitializerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterInitializerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterInitializerImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterInitializerImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterInitializerImpl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterInitializerImpl).get_Value(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaParameterInitializerImpl).put_Value(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaTicket_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintSchemaTicket_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrintSchemaTicket_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaTicket_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintSchemaTicket_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrintSchemaTicket_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaTicket_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintSchemaTicket_17(self: COpaquePointer?, a0: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IPrintSchemaTicket(ptr: COpaquePointer) : IPrintSchemaElement(ptr) {
    fun GetFeatureByKeyName(bstrKeyName: CPointer<*>?, ppFeature: CPointer<*>?): Int = checkHresult(abiIPrintSchemaTicket_10(ptr, bstrKeyName, ppFeature))
    fun GetFeatureByKeyName(bstrKeyName: CValuesRef<*>?, ppFeature: CValuesRef<*>?): Int = memScoped { GetFeatureByKeyName(bstrKeyName?.getPointer(this), ppFeature?.getPointer(this)) }
    fun GetFeature(bstrName: CPointer<*>?, bstrNamespaceUri: CPointer<*>?, ppFeature: CPointer<*>?): Int = checkHresult(abiIPrintSchemaTicket_11(ptr, bstrName, bstrNamespaceUri, ppFeature))
    fun GetFeature(bstrName: CValuesRef<*>?, bstrNamespaceUri: CValuesRef<*>?, ppFeature: CValuesRef<*>?): Int = memScoped { GetFeature(bstrName?.getPointer(this), bstrNamespaceUri?.getPointer(this), ppFeature?.getPointer(this)) }
    fun ValidateAsync(ppAsyncOperation: CPointer<*>?): Int = checkHresult(abiIPrintSchemaTicket_12(ptr, ppAsyncOperation))
    fun ValidateAsync(ppAsyncOperation: CValuesRef<*>?): Int = memScoped { ValidateAsync(ppAsyncOperation?.getPointer(this)) }
    fun CommitAsync(pPrintTicketCommit: CPointer<*>?, ppAsyncOperation: CPointer<*>?): Int = checkHresult(abiIPrintSchemaTicket_13(ptr, pPrintTicketCommit, ppAsyncOperation))
    fun CommitAsync(pPrintTicketCommit: CValuesRef<*>?, ppAsyncOperation: CValuesRef<*>?): Int = memScoped { CommitAsync(pPrintTicketCommit?.getPointer(this), ppAsyncOperation?.getPointer(this)) }
    fun NotifyXmlChanged(): Int = checkHresult(abiIPrintSchemaTicket_14(ptr))
    fun GetCapabilities(ppCapabilities: CPointer<*>?): Int = checkHresult(abiIPrintSchemaTicket_15(ptr, ppCapabilities))
    fun GetCapabilities(ppCapabilities: CValuesRef<*>?): Int = memScoped { GetCapabilities(ppCapabilities?.getPointer(this)) }
    fun get_JobCopiesAllDocuments(pulJobCopiesAllDocuments: CPointer<*>?): Int = checkHresult(abiIPrintSchemaTicket_16(ptr, pulJobCopiesAllDocuments))
    fun get_JobCopiesAllDocuments(pulJobCopiesAllDocuments: CValuesRef<*>?): Int = memScoped { get_JobCopiesAllDocuments(pulJobCopiesAllDocuments?.getPointer(this)) }
    fun put_JobCopiesAllDocuments(ulJobCopiesAllDocuments: UInt): Int = checkHresult(abiIPrintSchemaTicket_17(ptr, ulJobCopiesAllDocuments))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe480b861u, 0x4708u, 0x4e6du, 0xa5b4a2b4eeb9baa4uL)
    }
}

interface IPrintSchemaTicketImpl : IPrintSchemaElementImpl {
    fun GetFeatureByKeyName(bstrKeyName: COpaquePointer?, ppFeature: COpaquePointer?): Int
    fun GetFeature(bstrName: COpaquePointer?, bstrNamespaceUri: COpaquePointer?, ppFeature: COpaquePointer?): Int
    fun ValidateAsync(ppAsyncOperation: COpaquePointer?): Int
    fun CommitAsync(pPrintTicketCommit: COpaquePointer?, ppAsyncOperation: COpaquePointer?): Int
    fun NotifyXmlChanged(): Int
    fun GetCapabilities(ppCapabilities: COpaquePointer?): Int
    fun get_JobCopiesAllDocuments(pulJobCopiesAllDocuments: COpaquePointer?): Int
    fun put_JobCopiesAllDocuments(ulJobCopiesAllDocuments: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe480b861u, 0x4708u, 0x4e6du, 0xa5b4a2b4eeb9baa4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe480b861u, 0x4708u, 0x4e6du, 0xa5b4a2b4eeb9baa4uL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).GetFeatureByKeyName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).GetFeature(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).ValidateAsync(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).CommitAsync(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).NotifyXmlChanged() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicketImpl).get_JobCopiesAllDocuments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPrintSchemaTicketImpl).put_JobCopiesAllDocuments(a0) } },
            ))
        }
    }
}

private fun abiIPrintSchemaTicket2_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPrintSchemaTicket2(ptr: COpaquePointer) : IPrintSchemaTicket(ptr) {
    fun GetParameterInitializer(bstrName: CPointer<*>?, bstrNamespaceUri: CPointer<*>?, ppParameterInitializer: CPointer<*>?): Int = checkHresult(abiIPrintSchemaTicket2_18(ptr, bstrName, bstrNamespaceUri, ppParameterInitializer))
    fun GetParameterInitializer(bstrName: CValuesRef<*>?, bstrNamespaceUri: CValuesRef<*>?, ppParameterInitializer: CValuesRef<*>?): Int = memScoped { GetParameterInitializer(bstrName?.getPointer(this), bstrNamespaceUri?.getPointer(this), ppParameterInitializer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ec1f844u, 0x766au, 0x47a1u, 0x91f42eeb6190f80cuL)
    }
}

interface IPrintSchemaTicket2Impl : IPrintSchemaTicketImpl {
    fun GetParameterInitializer(bstrName: COpaquePointer?, bstrNamespaceUri: COpaquePointer?, ppParameterInitializer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ec1f844u, 0x766au, 0x47a1u, 0x91f42eeb6190f80cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2ec1f844u, 0x766au, 0x47a1u, 0x91f42eeb6190f80cuL), guidOf(0xe480b861u, 0x4708u, 0x4e6du, 0xa5b4a2b4eeb9baa4uL), guidOf(0x724c1646u, 0xe64bu, 0x4bbfu, 0x8eb4d45e4fd580dauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).get_XmlNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).get_NamespaceUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).GetFeatureByKeyName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).GetFeature(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).ValidateAsync(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).CommitAsync(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).NotifyXmlChanged() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).GetCapabilities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).get_JobCopiesAllDocuments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IPrintSchemaTicket2Impl).put_JobCopiesAllDocuments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintSchemaTicket2Impl).GetParameterInitializer(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPrintTicketProvider_3(self: COpaquePointer?, a0: CValue<PRINTER_HANDLE>, a1: CPointer<*>?, a2: CPointer<*>?): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PRINTER_HANDLE>()), address(a1), address(a2)) }

private fun abiIPrintTicketProvider_4(self: COpaquePointer?, a0: CValue<PRINTER_HANDLE>, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<PRINTER_HANDLE>()), a1, address(a2), address(a3), address(a4), address(a5)) }

private fun abiIPrintTicketProvider_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrintTicketProvider_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIPrintTicketProvider_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIPrintTicketProvider_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintTicketProvider_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintTicketProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSupportedVersions(hPrinter: CValue<PRINTER_HANDLE>, ppVersions: CPointer<*>?, cVersions: CPointer<*>?): Int = checkHresult(abiIPrintTicketProvider_3(ptr, hPrinter, ppVersions, cVersions))
    fun GetSupportedVersions(hPrinter: CValue<PRINTER_HANDLE>, ppVersions: CValuesRef<*>?, cVersions: CValuesRef<*>?): Int = memScoped { GetSupportedVersions(hPrinter, ppVersions?.getPointer(this), cVersions?.getPointer(this)) }
    fun BindPrinter(hPrinter: CValue<PRINTER_HANDLE>, version: Int, pOptions: CPointer<*>?, pDevModeFlags: CPointer<*>?, cNamespaces: CPointer<*>?, ppNamespaces: CPointer<*>?): Int = checkHresult(abiIPrintTicketProvider_4(ptr, hPrinter, version, pOptions, pDevModeFlags, cNamespaces, ppNamespaces))
    fun BindPrinter(hPrinter: CValue<PRINTER_HANDLE>, version: Int, pOptions: CValuesRef<*>?, pDevModeFlags: CValuesRef<*>?, cNamespaces: CValuesRef<*>?, ppNamespaces: CValuesRef<*>?): Int = memScoped { BindPrinter(hPrinter, version, pOptions?.getPointer(this), pDevModeFlags?.getPointer(this), cNamespaces?.getPointer(this), ppNamespaces?.getPointer(this)) }
    fun QueryDeviceNamespace(pDefaultNamespace: CPointer<*>?): Int = checkHresult(abiIPrintTicketProvider_5(ptr, pDefaultNamespace))
    fun QueryDeviceNamespace(pDefaultNamespace: CValuesRef<*>?): Int = memScoped { QueryDeviceNamespace(pDefaultNamespace?.getPointer(this)) }
    fun ConvertPrintTicketToDevMode(pPrintTicket: CPointer<*>?, cbDevmodeIn: UInt, pDevmodeIn: CPointer<*>?, pcbDevmodeOut: CPointer<*>?, ppDevmodeOut: CPointer<*>?): Int = checkHresult(abiIPrintTicketProvider_6(ptr, pPrintTicket, cbDevmodeIn, pDevmodeIn, pcbDevmodeOut, ppDevmodeOut))
    fun ConvertPrintTicketToDevMode(pPrintTicket: CValuesRef<*>?, cbDevmodeIn: UInt, pDevmodeIn: CValuesRef<*>?, pcbDevmodeOut: CValuesRef<*>?, ppDevmodeOut: CValuesRef<*>?): Int = memScoped { ConvertPrintTicketToDevMode(pPrintTicket?.getPointer(this), cbDevmodeIn, pDevmodeIn?.getPointer(this), pcbDevmodeOut?.getPointer(this), ppDevmodeOut?.getPointer(this)) }
    fun ConvertDevModeToPrintTicket(cbDevmode: UInt, pDevmode: CPointer<*>?, pPrintTicket: CPointer<*>?): Int = checkHresult(abiIPrintTicketProvider_7(ptr, cbDevmode, pDevmode, pPrintTicket))
    fun ConvertDevModeToPrintTicket(cbDevmode: UInt, pDevmode: CValuesRef<*>?, pPrintTicket: CValuesRef<*>?): Int = memScoped { ConvertDevModeToPrintTicket(cbDevmode, pDevmode?.getPointer(this), pPrintTicket?.getPointer(this)) }
    fun GetPrintCapabilities(pPrintTicket: CPointer<*>?, ppCapabilities: CPointer<*>?): Int = checkHresult(abiIPrintTicketProvider_8(ptr, pPrintTicket, ppCapabilities))
    fun GetPrintCapabilities(pPrintTicket: CValuesRef<*>?, ppCapabilities: CValuesRef<*>?): Int = memScoped { GetPrintCapabilities(pPrintTicket?.getPointer(this), ppCapabilities?.getPointer(this)) }
    fun ValidatePrintTicket(pBaseTicket: CPointer<*>?): Int = checkHresult(abiIPrintTicketProvider_9(ptr, pBaseTicket))
    fun ValidatePrintTicket(pBaseTicket: CValuesRef<*>?): Int = memScoped { ValidatePrintTicket(pBaseTicket?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb5116dbu, 0xa23u, 0x4c3au, 0xa6b689e5558dfb5duL)
    }
}

interface IPrintTicketProviderImpl {
    fun QueryDeviceNamespace(pDefaultNamespace: COpaquePointer?): Int
    fun ConvertPrintTicketToDevMode(pPrintTicket: COpaquePointer?, cbDevmodeIn: UInt, pDevmodeIn: COpaquePointer?, pcbDevmodeOut: COpaquePointer?, ppDevmodeOut: COpaquePointer?): Int
    fun ConvertDevModeToPrintTicket(cbDevmode: UInt, pDevmode: COpaquePointer?, pPrintTicket: COpaquePointer?): Int
    fun GetPrintCapabilities(pPrintTicket: COpaquePointer?, ppCapabilities: COpaquePointer?): Int
    fun ValidatePrintTicket(pBaseTicket: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb5116dbu, 0xa23u, 0x4c3au, 0xa6b689e5558dfb5duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb5116dbu, 0xa23u, 0x4c3au, 0xa6b689e5558dfb5duL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintTicketProviderImpl).QueryDeviceNamespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintTicketProviderImpl).ConvertPrintTicketToDevMode(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintTicketProviderImpl).ConvertDevModeToPrintTicket(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintTicketProviderImpl).GetPrintCapabilities(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintTicketProviderImpl).ValidatePrintTicket(a0) } },
            ))
        }
    }
}

private fun abiIPrintTicketProvider2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrintTicketProvider2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IPrintTicketProvider2(ptr: COpaquePointer) : IPrintTicketProvider(ptr) {
    fun GetPrintDeviceCapabilities(pPrintTicket: CPointer<*>?, ppDeviceCapabilities: CPointer<*>?): Int = checkHresult(abiIPrintTicketProvider2_10(ptr, pPrintTicket, ppDeviceCapabilities))
    fun GetPrintDeviceCapabilities(pPrintTicket: CValuesRef<*>?, ppDeviceCapabilities: CValuesRef<*>?): Int = memScoped { GetPrintDeviceCapabilities(pPrintTicket?.getPointer(this), ppDeviceCapabilities?.getPointer(this)) }
    fun GetPrintDeviceResources(pszLocaleName: CPointer<*>?, pPrintTicket: CPointer<*>?, ppDeviceResources: CPointer<*>?): Int = checkHresult(abiIPrintTicketProvider2_11(ptr, pszLocaleName, pPrintTicket, ppDeviceResources))
    fun GetPrintDeviceResources(pszLocaleName: CValuesRef<*>?, pPrintTicket: CValuesRef<*>?, ppDeviceResources: CValuesRef<*>?): Int = memScoped { GetPrintDeviceResources(pszLocaleName?.getPointer(this), pPrintTicket?.getPointer(this), ppDeviceResources?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8a70ab2u, 0x3dfcu, 0x4fecu, 0xa074511b13c651cbuL)
    }
}

interface IPrintTicketProvider2Impl : IPrintTicketProviderImpl {
    fun GetPrintDeviceCapabilities(pPrintTicket: COpaquePointer?, ppDeviceCapabilities: COpaquePointer?): Int
    fun GetPrintDeviceResources(pszLocaleName: COpaquePointer?, pPrintTicket: COpaquePointer?, ppDeviceResources: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8a70ab2u, 0x3dfcu, 0x4fecu, 0xa074511b13c651cbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb8a70ab2u, 0x3dfcu, 0x4fecu, 0xa074511b13c651cbuL), guidOf(0xbb5116dbu, 0xa23u, 0x4c3au, 0xa6b689e5558dfb5duL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintTicketProvider2Impl).QueryDeviceNamespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IPrintTicketProvider2Impl).ConvertPrintTicketToDevMode(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintTicketProvider2Impl).ConvertDevModeToPrintTicket(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintTicketProvider2Impl).GetPrintCapabilities(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrintTicketProvider2Impl).ValidatePrintTicket(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrintTicketProvider2Impl).GetPrintDeviceCapabilities(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrintTicketProvider2Impl).GetPrintDeviceResources(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPrintUnidiAsyncNotifyRegistration_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrintUnidiAsyncNotifyRegistration(ptr: COpaquePointer) : IPrintAsyncNotifyRegistration(ptr) {
    fun AsyncGetNotification(param0: CPointer<*>?): Int = checkHresult(abiIPrintUnidiAsyncNotifyRegistration_5(ptr, param0))
    fun AsyncGetNotification(param0: CValuesRef<*>?): Int = memScoped { AsyncGetNotification(param0?.getPointer(this)) }
}

private fun abiIPrintWriteStream_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPrintWriteStream_4(self: COpaquePointer?): Unit = method(self, 4).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IPrintWriteStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun WriteBytes(pvBuffer: CPointer<*>?, cbBuffer: UInt, pcbWritten: CPointer<*>?): Int = checkHresult(abiIPrintWriteStream_3(ptr, pvBuffer, cbBuffer, pcbWritten))
    fun WriteBytes(pvBuffer: CValuesRef<*>?, cbBuffer: UInt, pcbWritten: CValuesRef<*>?): Int = memScoped { WriteBytes(pvBuffer?.getPointer(this), cbBuffer, pcbWritten?.getPointer(this)) }
    fun Close(): Unit = abiIPrintWriteStream_4(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65bb7f1bu, 0x371eu, 0x4571u, 0x8ac7912f510c1a38uL)
    }
}

interface IPrintWriteStreamImpl {
    fun WriteBytes(pvBuffer: COpaquePointer?, cbBuffer: UInt, pcbWritten: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65bb7f1bu, 0x371eu, 0x4571u, 0x8ac7912f510c1a38uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x65bb7f1bu, 0x371eu, 0x4571u, 0x8ac7912f510c1a38uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrintWriteStreamImpl).WriteBytes(a0, a1, a2) } },
                null,
            ))
        }
    }
}

private fun abiIPrintWriteStreamFlush_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrintWriteStreamFlush(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FlushData(): Int = checkHresult(abiIPrintWriteStreamFlush_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d11ff8u, 0x1753u, 0x4873u, 0xb7496cdaf068e4c3uL)
    }
}

interface IPrintWriteStreamFlushImpl {
    fun FlushData(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d11ff8u, 0x1753u, 0x4873u, 0xb7496cdaf068e4c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7d11ff8u, 0x1753u, 0x4873u, 0xb7496cdaf068e4c3uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrintWriteStreamFlushImpl).FlushData() } },
            ))
        }
    }
}

private fun abiIPrinterBidiSetRequestCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IPrinterBidiSetRequestCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Completed(bstrResponse: CPointer<*>?, hrStatus: Int): Int = checkHresult(abiIPrinterBidiSetRequestCallback_3(ptr, bstrResponse, hrStatus))
    fun Completed(bstrResponse: CValuesRef<*>?, hrStatus: Int): Int = memScoped { Completed(bstrResponse?.getPointer(this), hrStatus) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc52d32ddu, 0xf2b4u, 0x4052u, 0x8502ec4305ecb71fuL)
    }
}

interface IPrinterBidiSetRequestCallbackImpl {
    fun Completed(bstrResponse: COpaquePointer?, hrStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc52d32ddu, 0xf2b4u, 0x4052u, 0x8502ec4305ecb71fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc52d32ddu, 0xf2b4u, 0x4052u, 0x8502ec4305ecb71fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPrinterBidiSetRequestCallbackImpl).Completed(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrinterExtensionAsyncOperation_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrinterExtensionAsyncOperation(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Cancel(): Int = checkHresult(abiIPrinterExtensionAsyncOperation_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x108d6a23u, 0x6a4bu, 0x4552u, 0x944868b427186acduL)
    }
}

interface IPrinterExtensionAsyncOperationImpl {
    fun Cancel(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x108d6a23u, 0x6a4bu, 0x4552u, 0x944868b427186acduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x108d6a23u, 0x6a4bu, 0x4552u, 0x944868b427186acduL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionAsyncOperationImpl).Cancel() } },
            ))
        }
    }
}

private fun abiIPrinterExtensionContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionContext_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrinterExtensionContext(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_PrinterQueue(ppQueue: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionContext_7(ptr, ppQueue))
    fun get_PrinterQueue(ppQueue: CValuesRef<*>?): Int = memScoped { get_PrinterQueue(ppQueue?.getPointer(this)) }
    fun get_PrintSchemaTicket(ppTicket: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionContext_8(ptr, ppTicket))
    fun get_PrintSchemaTicket(ppTicket: CValuesRef<*>?): Int = memScoped { get_PrintSchemaTicket(ppTicket?.getPointer(this)) }
    fun get_DriverProperties(ppPropertyBag: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionContext_9(ptr, ppPropertyBag))
    fun get_DriverProperties(ppPropertyBag: CValuesRef<*>?): Int = memScoped { get_DriverProperties(ppPropertyBag?.getPointer(this)) }
    fun get_UserProperties(ppPropertyBag: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionContext_10(ptr, ppPropertyBag))
    fun get_UserProperties(ppPropertyBag: CValuesRef<*>?): Int = memScoped { get_UserProperties(ppPropertyBag?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39843bf2u, 0xc4d2u, 0x41fdu, 0xb4b2aedbee5e1900uL)
    }
}

interface IPrinterExtensionContextImpl : windows.win32.system.com.IDispatchImpl {
    fun get_PrinterQueue(ppQueue: COpaquePointer?): Int
    fun get_PrintSchemaTicket(ppTicket: COpaquePointer?): Int
    fun get_DriverProperties(ppPropertyBag: COpaquePointer?): Int
    fun get_UserProperties(ppPropertyBag: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39843bf2u, 0xc4d2u, 0x41fdu, 0xb4b2aedbee5e1900uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x39843bf2u, 0xc4d2u, 0x41fdu, 0xb4b2aedbee5e1900uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextImpl).get_PrinterQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextImpl).get_PrintSchemaTicket(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextImpl).get_DriverProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextImpl).get_UserProperties(a0) } },
            ))
        }
    }
}

private fun abiIPrinterExtensionContextCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionContextCollection_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIPrinterExtensionContextCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrinterExtensionContextCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Count(pulCount: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionContextCollection_7(ptr, pulCount))
    fun get_Count(pulCount: CValuesRef<*>?): Int = memScoped { get_Count(pulCount?.getPointer(this)) }
    fun GetAt(ulIndex: UInt, ppContext: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionContextCollection_8(ptr, ulIndex, ppContext))
    fun GetAt(ulIndex: UInt, ppContext: CValuesRef<*>?): Int = memScoped { GetAt(ulIndex, ppContext?.getPointer(this)) }
    fun get__NewEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionContextCollection_9(ptr, ppUnk))
    fun get__NewEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__NewEnum(ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb476970u, 0x9babu, 0x4861u, 0x811e3e98b0c5addfuL)
    }
}

interface IPrinterExtensionContextCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Count(pulCount: COpaquePointer?): Int
    fun GetAt(ulIndex: UInt, ppContext: COpaquePointer?): Int
    fun get__NewEnum(ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb476970u, 0x9babu, 0x4861u, 0x811e3e98b0c5addfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb476970u, 0x9babu, 0x4861u, 0x811e3e98b0c5addfuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionContextCollectionImpl).get__NewEnum(a0) } },
            ))
        }
    }
}

private fun abiIPrinterExtensionEvent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionEvent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrinterExtensionEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun OnDriverEvent(pEventArgs: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionEvent_7(ptr, pEventArgs))
    fun OnDriverEvent(pEventArgs: CValuesRef<*>?): Int = memScoped { OnDriverEvent(pEventArgs?.getPointer(this)) }
    fun OnPrinterQueuesEnumerated(pContextCollection: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionEvent_8(ptr, pContextCollection))
    fun OnPrinterQueuesEnumerated(pContextCollection: CValuesRef<*>?): Int = memScoped { OnPrinterQueuesEnumerated(pContextCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc093cb63u, 0x5ef5u, 0x4585u, 0xaf8e4d5637487b57uL)
    }
}

interface IPrinterExtensionEventImpl : windows.win32.system.com.IDispatchImpl {
    fun OnDriverEvent(pEventArgs: COpaquePointer?): Int
    fun OnPrinterQueuesEnumerated(pContextCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc093cb63u, 0x5ef5u, 0x4585u, 0xaf8e4d5637487b57uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc093cb63u, 0x5ef5u, 0x4585u, 0xaf8e4d5637487b57uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventImpl).OnDriverEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventImpl).OnPrinterQueuesEnumerated(a0) } },
            ))
        }
    }
}

private fun abiIPrinterExtensionEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionEventArgs_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionEventArgs_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterExtensionEventArgs_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrinterExtensionEventArgs(ptr: COpaquePointer) : IPrinterExtensionContext(ptr) {
    fun get_BidiNotification(pbstrBidiNotification: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionEventArgs_11(ptr, pbstrBidiNotification))
    fun get_BidiNotification(pbstrBidiNotification: CValuesRef<*>?): Int = memScoped { get_BidiNotification(pbstrBidiNotification?.getPointer(this)) }
    fun get_ReasonId(pReasonId: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionEventArgs_12(ptr, pReasonId))
    fun get_ReasonId(pReasonId: CValuesRef<*>?): Int = memScoped { get_ReasonId(pReasonId?.getPointer(this)) }
    fun get_Request(ppRequest: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionEventArgs_13(ptr, ppRequest))
    fun get_Request(ppRequest: CValuesRef<*>?): Int = memScoped { get_Request(ppRequest?.getPointer(this)) }
    fun get_SourceApplication(pbstrApplication: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionEventArgs_14(ptr, pbstrApplication))
    fun get_SourceApplication(pbstrApplication: CValuesRef<*>?): Int = memScoped { get_SourceApplication(pbstrApplication?.getPointer(this)) }
    fun get_DetailedReasonId(pDetailedReasonId: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionEventArgs_15(ptr, pDetailedReasonId))
    fun get_DetailedReasonId(pDetailedReasonId: CValuesRef<*>?): Int = memScoped { get_DetailedReasonId(pDetailedReasonId?.getPointer(this)) }
    fun get_WindowModal(pbModal: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionEventArgs_16(ptr, pbModal))
    fun get_WindowModal(pbModal: CValuesRef<*>?): Int = memScoped { get_WindowModal(pbModal?.getPointer(this)) }
    fun get_WindowParent(phwndParent: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionEventArgs_17(ptr, phwndParent))
    fun get_WindowParent(phwndParent: CValuesRef<*>?): Int = memScoped { get_WindowParent(phwndParent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39843bf4u, 0xc4d2u, 0x41fdu, 0xb4b2aedbee5e1900uL)
    }
}

interface IPrinterExtensionEventArgsImpl : IPrinterExtensionContextImpl {
    fun get_BidiNotification(pbstrBidiNotification: COpaquePointer?): Int
    fun get_ReasonId(pReasonId: COpaquePointer?): Int
    fun get_Request(ppRequest: COpaquePointer?): Int
    fun get_SourceApplication(pbstrApplication: COpaquePointer?): Int
    fun get_DetailedReasonId(pDetailedReasonId: COpaquePointer?): Int
    fun get_WindowModal(pbModal: COpaquePointer?): Int
    fun get_WindowParent(phwndParent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39843bf4u, 0xc4d2u, 0x41fdu, 0xb4b2aedbee5e1900uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x39843bf4u, 0xc4d2u, 0x41fdu, 0xb4b2aedbee5e1900uL), guidOf(0x39843bf2u, 0xc4d2u, 0x41fdu, 0xb4b2aedbee5e1900uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_PrinterQueue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_PrintSchemaTicket(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_DriverProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_UserProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_BidiNotification(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_ReasonId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_Request(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_SourceApplication(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_DetailedReasonId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_WindowModal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionEventArgsImpl).get_WindowParent(a0) } },
            ))
        }
    }
}

private fun abiIPrinterExtensionManager_3(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIPrinterExtensionManager_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrinterExtensionManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnableEvents(printerDriverId: CValue<GUID>): Int = checkHresult(abiIPrinterExtensionManager_3(ptr, printerDriverId))
    fun DisableEvents(): Int = checkHresult(abiIPrinterExtensionManager_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93c6eb8cu, 0xb001u, 0x4355u, 0x96298e8a1b3f8e77uL)
    }
}

interface IPrinterExtensionManagerImpl {
    fun DisableEvents(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x93c6eb8cu, 0xb001u, 0x4355u, 0x96298e8a1b3f8e77uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x93c6eb8cu, 0xb001u, 0x4355u, 0x96298e8a1b3f8e77uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionManagerImpl).DisableEvents() } },
            ))
        }
    }
}

private fun abiIPrinterExtensionRequest_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPrinterExtensionRequest_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IPrinterExtensionRequest(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Cancel(hrStatus: Int, bstrLogMessage: CPointer<*>?): Int = checkHresult(abiIPrinterExtensionRequest_7(ptr, hrStatus, bstrLogMessage))
    fun Cancel(hrStatus: Int, bstrLogMessage: CValuesRef<*>?): Int = memScoped { Cancel(hrStatus, bstrLogMessage?.getPointer(this)) }
    fun Complete(): Int = checkHresult(abiIPrinterExtensionRequest_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39843bf3u, 0xc4d2u, 0x41fdu, 0xb4b2aedbee5e1900uL)
    }
}

interface IPrinterExtensionRequestImpl : windows.win32.system.com.IDispatchImpl {
    fun Cancel(hrStatus: Int, bstrLogMessage: COpaquePointer?): Int
    fun Complete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39843bf3u, 0xc4d2u, 0x41fdu, 0xb4b2aedbee5e1900uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x39843bf3u, 0xc4d2u, 0x41fdu, 0xb4b2aedbee5e1900uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionRequestImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionRequestImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionRequestImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionRequestImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionRequestImpl).Cancel(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrinterExtensionRequestImpl).Complete() } },
            ))
        }
    }
}

private fun abiIPrinterPropertyBag_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterPropertyBag_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPrinterPropertyBag_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterPropertyBag_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPrinterPropertyBag_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterPropertyBag_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterPropertyBag_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrinterPropertyBag_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIPrinterPropertyBag_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterPropertyBag_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPrinterPropertyBag(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetBool(bstrName: CPointer<*>?, pbValue: CPointer<*>?): Int = checkHresult(abiIPrinterPropertyBag_7(ptr, bstrName, pbValue))
    fun GetBool(bstrName: CValuesRef<*>?, pbValue: CValuesRef<*>?): Int = memScoped { GetBool(bstrName?.getPointer(this), pbValue?.getPointer(this)) }
    fun SetBool(bstrName: CPointer<*>?, bValue: Int): Int = checkHresult(abiIPrinterPropertyBag_8(ptr, bstrName, bValue))
    fun SetBool(bstrName: CValuesRef<*>?, bValue: Int): Int = memScoped { SetBool(bstrName?.getPointer(this), bValue) }
    fun GetInt32(bstrName: CPointer<*>?, pnValue: CPointer<*>?): Int = checkHresult(abiIPrinterPropertyBag_9(ptr, bstrName, pnValue))
    fun GetInt32(bstrName: CValuesRef<*>?, pnValue: CValuesRef<*>?): Int = memScoped { GetInt32(bstrName?.getPointer(this), pnValue?.getPointer(this)) }
    fun SetInt32(bstrName: CPointer<*>?, nValue: Int): Int = checkHresult(abiIPrinterPropertyBag_10(ptr, bstrName, nValue))
    fun SetInt32(bstrName: CValuesRef<*>?, nValue: Int): Int = memScoped { SetInt32(bstrName?.getPointer(this), nValue) }
    fun GetString(bstrName: CPointer<*>?, pbstrValue: CPointer<*>?): Int = checkHresult(abiIPrinterPropertyBag_11(ptr, bstrName, pbstrValue))
    fun GetString(bstrName: CValuesRef<*>?, pbstrValue: CValuesRef<*>?): Int = memScoped { GetString(bstrName?.getPointer(this), pbstrValue?.getPointer(this)) }
    fun SetString(bstrName: CPointer<*>?, bstrValue: CPointer<*>?): Int = checkHresult(abiIPrinterPropertyBag_12(ptr, bstrName, bstrValue))
    fun SetString(bstrName: CValuesRef<*>?, bstrValue: CValuesRef<*>?): Int = memScoped { SetString(bstrName?.getPointer(this), bstrValue?.getPointer(this)) }
    fun GetBytes(bstrName: CPointer<*>?, pcbValue: CPointer<*>?, ppValue: CPointer<*>?): Int = checkHresult(abiIPrinterPropertyBag_13(ptr, bstrName, pcbValue, ppValue))
    fun GetBytes(bstrName: CValuesRef<*>?, pcbValue: CValuesRef<*>?, ppValue: CValuesRef<*>?): Int = memScoped { GetBytes(bstrName?.getPointer(this), pcbValue?.getPointer(this), ppValue?.getPointer(this)) }
    fun SetBytes(bstrName: CPointer<*>?, cbValue: UInt, pValue: CPointer<*>?): Int = checkHresult(abiIPrinterPropertyBag_14(ptr, bstrName, cbValue, pValue))
    fun SetBytes(bstrName: CValuesRef<*>?, cbValue: UInt, pValue: CValuesRef<*>?): Int = memScoped { SetBytes(bstrName?.getPointer(this), cbValue, pValue?.getPointer(this)) }
    fun GetReadStream(bstrName: CPointer<*>?, ppValue: CPointer<*>?): Int = checkHresult(abiIPrinterPropertyBag_15(ptr, bstrName, ppValue))
    fun GetReadStream(bstrName: CValuesRef<*>?, ppValue: CValuesRef<*>?): Int = memScoped { GetReadStream(bstrName?.getPointer(this), ppValue?.getPointer(this)) }
    fun GetWriteStream(bstrName: CPointer<*>?, ppValue: CPointer<*>?): Int = checkHresult(abiIPrinterPropertyBag_16(ptr, bstrName, ppValue))
    fun GetWriteStream(bstrName: CValuesRef<*>?, ppValue: CValuesRef<*>?): Int = memScoped { GetWriteStream(bstrName?.getPointer(this), ppValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfea77364u, 0xdf95u, 0x4a23u, 0xa905019b79a8e481uL)
    }
}

interface IPrinterPropertyBagImpl : windows.win32.system.com.IDispatchImpl {
    fun GetBool(bstrName: COpaquePointer?, pbValue: COpaquePointer?): Int
    fun SetBool(bstrName: COpaquePointer?, bValue: Int): Int
    fun GetInt32(bstrName: COpaquePointer?, pnValue: COpaquePointer?): Int
    fun SetInt32(bstrName: COpaquePointer?, nValue: Int): Int
    fun GetString(bstrName: COpaquePointer?, pbstrValue: COpaquePointer?): Int
    fun SetString(bstrName: COpaquePointer?, bstrValue: COpaquePointer?): Int
    fun GetBytes(bstrName: COpaquePointer?, pcbValue: COpaquePointer?, ppValue: COpaquePointer?): Int
    fun SetBytes(bstrName: COpaquePointer?, cbValue: UInt, pValue: COpaquePointer?): Int
    fun GetReadStream(bstrName: COpaquePointer?, ppValue: COpaquePointer?): Int
    fun GetWriteStream(bstrName: COpaquePointer?, ppValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfea77364u, 0xdf95u, 0x4a23u, 0xa905019b79a8e481uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfea77364u, 0xdf95u, 0x4a23u, 0xa905019b79a8e481uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).GetBool(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPrinterPropertyBagImpl).SetBool(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).GetInt32(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPrinterPropertyBagImpl).SetInt32(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).GetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).SetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).GetBytes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).SetBytes(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).GetReadStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterPropertyBagImpl).GetWriteStream(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrinterQueue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterQueue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterQueue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterQueue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrinterQueue(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Handle(phPrinter: CPointer<*>?): Int = checkHresult(abiIPrinterQueue_7(ptr, phPrinter))
    fun get_Handle(phPrinter: CValuesRef<*>?): Int = memScoped { get_Handle(phPrinter?.getPointer(this)) }
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIPrinterQueue_8(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun SendBidiQuery(bstrBidiQuery: CPointer<*>?): Int = checkHresult(abiIPrinterQueue_9(ptr, bstrBidiQuery))
    fun SendBidiQuery(bstrBidiQuery: CValuesRef<*>?): Int = memScoped { SendBidiQuery(bstrBidiQuery?.getPointer(this)) }
    fun GetProperties(ppPropertyBag: CPointer<*>?): Int = checkHresult(abiIPrinterQueue_10(ptr, ppPropertyBag))
    fun GetProperties(ppPropertyBag: CValuesRef<*>?): Int = memScoped { GetProperties(ppPropertyBag?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3580a828u, 0x7feu, 0x4b94u, 0xac1a757d9d2d3056uL)
    }
}

interface IPrinterQueueImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Handle(phPrinter: COpaquePointer?): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun SendBidiQuery(bstrBidiQuery: COpaquePointer?): Int
    fun GetProperties(ppPropertyBag: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3580a828u, 0x7feu, 0x4b94u, 0xac1a757d9d2d3056uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3580a828u, 0x7feu, 0x4b94u, 0xac1a757d9d2d3056uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueueImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterQueueImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterQueueImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterQueueImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueueImpl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueueImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueueImpl).SendBidiQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueueImpl).GetProperties(a0) } },
            ))
        }
    }
}

private fun abiIPrinterQueue2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPrinterQueue2_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IPrinterQueue2(ptr: COpaquePointer) : IPrinterQueue(ptr) {
    fun SendBidiSetRequestAsync(bstrBidiRequest: CPointer<*>?, pCallback: CPointer<*>?, ppAsyncOperation: CPointer<*>?): Int = checkHresult(abiIPrinterQueue2_11(ptr, bstrBidiRequest, pCallback, ppAsyncOperation))
    fun SendBidiSetRequestAsync(bstrBidiRequest: CValuesRef<*>?, pCallback: CValuesRef<*>?, ppAsyncOperation: CValuesRef<*>?): Int = memScoped { SendBidiSetRequestAsync(bstrBidiRequest?.getPointer(this), pCallback?.getPointer(this), ppAsyncOperation?.getPointer(this)) }
    fun GetPrinterQueueView(ulViewOffset: UInt, ulViewSize: UInt, ppJobView: CPointer<*>?): Int = checkHresult(abiIPrinterQueue2_12(ptr, ulViewOffset, ulViewSize, ppJobView))
    fun GetPrinterQueueView(ulViewOffset: UInt, ulViewSize: UInt, ppJobView: CValuesRef<*>?): Int = memScoped { GetPrinterQueueView(ulViewOffset, ulViewSize, ppJobView?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cd444e8u, 0xc9bbu, 0x49b3u, 0x8e38e03209416131uL)
    }
}

interface IPrinterQueue2Impl : IPrinterQueueImpl {
    fun SendBidiSetRequestAsync(bstrBidiRequest: COpaquePointer?, pCallback: COpaquePointer?, ppAsyncOperation: COpaquePointer?): Int
    fun GetPrinterQueueView(ulViewOffset: UInt, ulViewSize: UInt, ppJobView: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cd444e8u, 0xc9bbu, 0x49b3u, 0x8e38e03209416131uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8cd444e8u, 0xc9bbu, 0x49b3u, 0x8e38e03209416131uL), guidOf(0x3580a828u, 0x7feu, 0x4b94u, 0xac1a757d9d2d3056uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueue2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterQueue2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterQueue2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterQueue2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueue2Impl).get_Handle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueue2Impl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueue2Impl).SendBidiQuery(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueue2Impl).GetProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IPrinterQueue2Impl).SendBidiSetRequestAsync(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterQueue2Impl).GetPrinterQueueView(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIPrinterQueueEvent_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IPrinterQueueEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun OnBidiResponseReceived(bstrResponse: CPointer<*>?, hrStatus: Int): Int = checkHresult(abiIPrinterQueueEvent_7(ptr, bstrResponse, hrStatus))
    fun OnBidiResponseReceived(bstrResponse: CValuesRef<*>?, hrStatus: Int): Int = memScoped { OnBidiResponseReceived(bstrResponse?.getPointer(this), hrStatus) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x214685f6u, 0x7b78u, 0x4681u, 0x87e0495f739273d1uL)
    }
}

interface IPrinterQueueEventImpl : windows.win32.system.com.IDispatchImpl {
    fun OnBidiResponseReceived(bstrResponse: COpaquePointer?, hrStatus: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x214685f6u, 0x7b78u, 0x4681u, 0x87e0495f739273d1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x214685f6u, 0x7b78u, 0x4681u, 0x87e0495f739273d1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueueEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterQueueEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterQueueEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterQueueEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPrinterQueueEventImpl).OnBidiResponseReceived(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrinterQueueView_7(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class IPrinterQueueView(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun SetViewRange(ulViewOffset: UInt, ulViewSize: UInt): Int = checkHresult(abiIPrinterQueueView_7(ptr, ulViewOffset, ulViewSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x476e2969u, 0x3b2bu, 0x4b3fu, 0x8277cff6056042aauL)
    }
}

interface IPrinterQueueViewImpl : windows.win32.system.com.IDispatchImpl {
    fun SetViewRange(ulViewOffset: UInt, ulViewSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x476e2969u, 0x3b2bu, 0x4b3fu, 0x8277cff6056042aauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x476e2969u, 0x3b2bu, 0x4b3fu, 0x8277cff6056042aauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueueViewImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterQueueViewImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterQueueViewImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterQueueViewImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IPrinterQueueViewImpl).SetViewRange(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrinterQueueViewEvent_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt())

open class IPrinterQueueViewEvent(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun OnChanged(pCollection: CPointer<*>?, ulViewOffset: UInt, ulViewSize: UInt, ulCountJobsInPrintQueue: UInt): Int = checkHresult(abiIPrinterQueueViewEvent_7(ptr, pCollection, ulViewOffset, ulViewSize, ulCountJobsInPrintQueue))
    fun OnChanged(pCollection: CValuesRef<*>?, ulViewOffset: UInt, ulViewSize: UInt, ulCountJobsInPrintQueue: UInt): Int = memScoped { OnChanged(pCollection?.getPointer(this), ulViewOffset, ulViewSize, ulCountJobsInPrintQueue) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5b6042bu, 0xfd21u, 0x404au, 0xa0efe2fbb52b9080uL)
    }
}

interface IPrinterQueueViewEventImpl : windows.win32.system.com.IDispatchImpl {
    fun OnChanged(pCollection: COpaquePointer?, ulViewOffset: UInt, ulViewSize: UInt, ulCountJobsInPrintQueue: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc5b6042bu, 0xfd21u, 0x404au, 0xa0efe2fbb52b9080uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc5b6042bu, 0xfd21u, 0x404au, 0xa0efe2fbb52b9080uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterQueueViewEventImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterQueueViewEventImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterQueueViewEventImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterQueueViewEventImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IPrinterQueueViewEventImpl).OnChanged(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIPrinterScriptContext_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterScriptContext_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPrinterScriptContext_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IPrinterScriptContext(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_DriverProperties(ppPropertyBag: CPointer<*>?): Int = checkHresult(abiIPrinterScriptContext_7(ptr, ppPropertyBag))
    fun get_DriverProperties(ppPropertyBag: CValuesRef<*>?): Int = memScoped { get_DriverProperties(ppPropertyBag?.getPointer(this)) }
    fun get_QueueProperties(ppPropertyBag: CPointer<*>?): Int = checkHresult(abiIPrinterScriptContext_8(ptr, ppPropertyBag))
    fun get_QueueProperties(ppPropertyBag: CValuesRef<*>?): Int = memScoped { get_QueueProperties(ppPropertyBag?.getPointer(this)) }
    fun get_UserProperties(ppPropertyBag: CPointer<*>?): Int = checkHresult(abiIPrinterScriptContext_9(ptr, ppPropertyBag))
    fun get_UserProperties(ppPropertyBag: CValuesRef<*>?): Int = memScoped { get_UserProperties(ppPropertyBag?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66acbcau, 0x8881u, 0x49c9u, 0xbb98fae16b4889e1uL)
    }
}

interface IPrinterScriptContextImpl : windows.win32.system.com.IDispatchImpl {
    fun get_DriverProperties(ppPropertyBag: COpaquePointer?): Int
    fun get_QueueProperties(ppPropertyBag: COpaquePointer?): Int
    fun get_UserProperties(ppPropertyBag: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66acbcau, 0x8881u, 0x49c9u, 0xbb98fae16b4889e1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x66acbcau, 0x8881u, 0x49c9u, 0xbb98fae16b4889e1uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterScriptContextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterScriptContextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterScriptContextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterScriptContextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterScriptContextImpl).get_DriverProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterScriptContextImpl).get_QueueProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterScriptContextImpl).get_UserProperties(a0) } },
            ))
        }
    }
}

private fun abiIPrinterScriptablePropertyBag_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterScriptablePropertyBag_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPrinterScriptablePropertyBag_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterScriptablePropertyBag_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIPrinterScriptablePropertyBag_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterScriptablePropertyBag_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterScriptablePropertyBag_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterScriptablePropertyBag_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterScriptablePropertyBag_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPrinterScriptablePropertyBag_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPrinterScriptablePropertyBag(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetBool(bstrName: CPointer<*>?, pbValue: CPointer<*>?): Int = checkHresult(abiIPrinterScriptablePropertyBag_7(ptr, bstrName, pbValue))
    fun GetBool(bstrName: CValuesRef<*>?, pbValue: CValuesRef<*>?): Int = memScoped { GetBool(bstrName?.getPointer(this), pbValue?.getPointer(this)) }
    fun SetBool(bstrName: CPointer<*>?, bValue: Int): Int = checkHresult(abiIPrinterScriptablePropertyBag_8(ptr, bstrName, bValue))
    fun SetBool(bstrName: CValuesRef<*>?, bValue: Int): Int = memScoped { SetBool(bstrName?.getPointer(this), bValue) }
    fun GetInt32(bstrName: CPointer<*>?, pnValue: CPointer<*>?): Int = checkHresult(abiIPrinterScriptablePropertyBag_9(ptr, bstrName, pnValue))
    fun GetInt32(bstrName: CValuesRef<*>?, pnValue: CValuesRef<*>?): Int = memScoped { GetInt32(bstrName?.getPointer(this), pnValue?.getPointer(this)) }
    fun SetInt32(bstrName: CPointer<*>?, nValue: Int): Int = checkHresult(abiIPrinterScriptablePropertyBag_10(ptr, bstrName, nValue))
    fun SetInt32(bstrName: CValuesRef<*>?, nValue: Int): Int = memScoped { SetInt32(bstrName?.getPointer(this), nValue) }
    fun GetString(bstrName: CPointer<*>?, pbstrValue: CPointer<*>?): Int = checkHresult(abiIPrinterScriptablePropertyBag_11(ptr, bstrName, pbstrValue))
    fun GetString(bstrName: CValuesRef<*>?, pbstrValue: CValuesRef<*>?): Int = memScoped { GetString(bstrName?.getPointer(this), pbstrValue?.getPointer(this)) }
    fun SetString(bstrName: CPointer<*>?, bstrValue: CPointer<*>?): Int = checkHresult(abiIPrinterScriptablePropertyBag_12(ptr, bstrName, bstrValue))
    fun SetString(bstrName: CValuesRef<*>?, bstrValue: CValuesRef<*>?): Int = memScoped { SetString(bstrName?.getPointer(this), bstrValue?.getPointer(this)) }
    fun GetBytes(bstrName: CPointer<*>?, ppArray: CPointer<*>?): Int = checkHresult(abiIPrinterScriptablePropertyBag_13(ptr, bstrName, ppArray))
    fun GetBytes(bstrName: CValuesRef<*>?, ppArray: CValuesRef<*>?): Int = memScoped { GetBytes(bstrName?.getPointer(this), ppArray?.getPointer(this)) }
    fun SetBytes(bstrName: CPointer<*>?, pArray: CPointer<*>?): Int = checkHresult(abiIPrinterScriptablePropertyBag_14(ptr, bstrName, pArray))
    fun SetBytes(bstrName: CValuesRef<*>?, pArray: CValuesRef<*>?): Int = memScoped { SetBytes(bstrName?.getPointer(this), pArray?.getPointer(this)) }
    fun GetReadStream(bstrName: CPointer<*>?, ppStream: CPointer<*>?): Int = checkHresult(abiIPrinterScriptablePropertyBag_15(ptr, bstrName, ppStream))
    fun GetReadStream(bstrName: CValuesRef<*>?, ppStream: CValuesRef<*>?): Int = memScoped { GetReadStream(bstrName?.getPointer(this), ppStream?.getPointer(this)) }
    fun GetWriteStream(bstrName: CPointer<*>?, ppStream: CPointer<*>?): Int = checkHresult(abiIPrinterScriptablePropertyBag_16(ptr, bstrName, ppStream))
    fun GetWriteStream(bstrName: CValuesRef<*>?, ppStream: CValuesRef<*>?): Int = memScoped { GetWriteStream(bstrName?.getPointer(this), ppStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91c7765fu, 0xed57u, 0x49adu, 0x8b01dc24816a5294uL)
    }
}

interface IPrinterScriptablePropertyBagImpl : windows.win32.system.com.IDispatchImpl {
    fun GetBool(bstrName: COpaquePointer?, pbValue: COpaquePointer?): Int
    fun SetBool(bstrName: COpaquePointer?, bValue: Int): Int
    fun GetInt32(bstrName: COpaquePointer?, pnValue: COpaquePointer?): Int
    fun SetInt32(bstrName: COpaquePointer?, nValue: Int): Int
    fun GetString(bstrName: COpaquePointer?, pbstrValue: COpaquePointer?): Int
    fun SetString(bstrName: COpaquePointer?, bstrValue: COpaquePointer?): Int
    fun GetBytes(bstrName: COpaquePointer?, ppArray: COpaquePointer?): Int
    fun SetBytes(bstrName: COpaquePointer?, pArray: COpaquePointer?): Int
    fun GetReadStream(bstrName: COpaquePointer?, ppStream: COpaquePointer?): Int
    fun GetWriteStream(bstrName: COpaquePointer?, ppStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91c7765fu, 0xed57u, 0x49adu, 0x8b01dc24816a5294uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x91c7765fu, 0xed57u, 0x49adu, 0x8b01dc24816a5294uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).GetBool(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).SetBool(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).GetInt32(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).SetInt32(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).GetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).SetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).GetBytes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).SetBytes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).GetReadStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBagImpl).GetWriteStream(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrinterScriptablePropertyBag2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPrinterScriptablePropertyBag2(ptr: COpaquePointer) : IPrinterScriptablePropertyBag(ptr) {
    fun GetReadStreamAsXML(bstrName: CPointer<*>?, ppXmlNode: CPointer<*>?): Int = checkHresult(abiIPrinterScriptablePropertyBag2_17(ptr, bstrName, ppXmlNode))
    fun GetReadStreamAsXML(bstrName: CValuesRef<*>?, ppXmlNode: CValuesRef<*>?): Int = memScoped { GetReadStreamAsXML(bstrName?.getPointer(this), ppXmlNode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a1c53c4u, 0x8638u, 0x4b3eu, 0xb5182773c94556a3uL)
    }
}

interface IPrinterScriptablePropertyBag2Impl : IPrinterScriptablePropertyBagImpl {
    fun GetReadStreamAsXML(bstrName: COpaquePointer?, ppXmlNode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a1c53c4u, 0x8638u, 0x4b3eu, 0xb5182773c94556a3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2a1c53c4u, 0x8638u, 0x4b3eu, 0xb5182773c94556a3uL), guidOf(0x91c7765fu, 0xed57u, 0x49adu, 0x8b01dc24816a5294uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).GetBool(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).SetBool(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).GetInt32(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).SetInt32(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).GetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).SetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).GetBytes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).SetBytes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).GetReadStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).GetWriteStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptablePropertyBag2Impl).GetReadStreamAsXML(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrinterScriptableSequentialStream_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPrinterScriptableSequentialStream_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IPrinterScriptableSequentialStream(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Read(cbRead: Int, ppArray: CPointer<*>?): Int = checkHresult(abiIPrinterScriptableSequentialStream_7(ptr, cbRead, ppArray))
    fun Read(cbRead: Int, ppArray: CValuesRef<*>?): Int = memScoped { Read(cbRead, ppArray?.getPointer(this)) }
    fun Write(pArray: CPointer<*>?, pcbWritten: CPointer<*>?): Int = checkHresult(abiIPrinterScriptableSequentialStream_8(ptr, pArray, pcbWritten))
    fun Write(pArray: CValuesRef<*>?, pcbWritten: CValuesRef<*>?): Int = memScoped { Write(pArray?.getPointer(this), pcbWritten?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2072838au, 0x316fu, 0x467au, 0xa94927f68c44a854uL)
    }
}

interface IPrinterScriptableSequentialStreamImpl : windows.win32.system.com.IDispatchImpl {
    fun Read(cbRead: Int, ppArray: COpaquePointer?): Int
    fun Write(pArray: COpaquePointer?, pcbWritten: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2072838au, 0x316fu, 0x467au, 0xa94927f68c44a854uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2072838au, 0x316fu, 0x467au, 0xa94927f68c44a854uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableSequentialStreamImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableSequentialStreamImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableSequentialStreamImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableSequentialStreamImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableSequentialStreamImpl).Read(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableSequentialStreamImpl).Write(a0, a1) } },
            ))
        }
    }
}

private fun abiIPrinterScriptableStream_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPrinterScriptableStream_10(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIPrinterScriptableStream_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IPrinterScriptableStream(ptr: COpaquePointer) : IPrinterScriptableSequentialStream(ptr) {
    fun Commit(): Int = checkHresult(abiIPrinterScriptableStream_9(ptr))
    fun Seek(lOffset: Int, streamSeek: UInt, plPosition: CPointer<*>?): Int = checkHresult(abiIPrinterScriptableStream_10(ptr, lOffset, streamSeek, plPosition))
    fun Seek(lOffset: Int, streamSeek: UInt, plPosition: CValuesRef<*>?): Int = memScoped { Seek(lOffset, streamSeek, plPosition?.getPointer(this)) }
    fun SetSize(lSize: Int): Int = checkHresult(abiIPrinterScriptableStream_11(ptr, lSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7edf9a92u, 0x4750u, 0x41a5u, 0xa17f879a6f4f7dcbuL)
    }
}

interface IPrinterScriptableStreamImpl : IPrinterScriptableSequentialStreamImpl {
    fun Commit(): Int
    fun Seek(lOffset: Int, streamSeek: UInt, plPosition: COpaquePointer?): Int
    fun SetSize(lSize: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7edf9a92u, 0x4750u, 0x41a5u, 0xa17f879a6f4f7dcbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7edf9a92u, 0x4750u, 0x41a5u, 0xa17f879a6f4f7dcbuL), guidOf(0x2072838au, 0x316fu, 0x467au, 0xa94927f68c44a854uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableStreamImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableStreamImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableStreamImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableStreamImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableStreamImpl).Read(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableStreamImpl).Write(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableStreamImpl).Commit() } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IPrinterScriptableStreamImpl).Seek(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IPrinterScriptableStreamImpl).SetSize(a0) } },
            ))
        }
    }
}

private fun abiIXpsDocument_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsDocument_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsDocument(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetThumbnail(ppThumbnail: CPointer<*>?): Int = checkHresult(abiIXpsDocument_3(ptr, ppThumbnail))
    fun GetThumbnail(ppThumbnail: CValuesRef<*>?): Int = memScoped { GetThumbnail(ppThumbnail?.getPointer(this)) }
    fun SetThumbnail(pThumbnail: CPointer<*>?): Int = checkHresult(abiIXpsDocument_4(ptr, pThumbnail))
    fun SetThumbnail(pThumbnail: CValuesRef<*>?): Int = memScoped { SetThumbnail(pThumbnail?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8d907dbu, 0x62a9u, 0x4a95u, 0xabe7e01763dd30f8uL)
    }
}

interface IXpsDocumentImpl {
    fun GetThumbnail(ppThumbnail: COpaquePointer?): Int
    fun SetThumbnail(pThumbnail: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8d907dbu, 0x62a9u, 0x4a95u, 0xabe7e01763dd30f8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe8d907dbu, 0x62a9u, 0x4a95u, 0xabe7e01763dd30f8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentImpl).GetThumbnail(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentImpl).SetThumbnail(a0) } },
            ))
        }
    }
}

private fun abiIXpsDocumentConsumer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsDocumentConsumer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsDocumentConsumer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsDocumentConsumer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsDocumentConsumer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsDocumentConsumer_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXpsDocumentConsumer_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IXpsDocumentConsumer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SendXpsUnknown(pUnknown: CPointer<*>?): Int = checkHresult(abiIXpsDocumentConsumer_3(ptr, pUnknown))
    fun SendXpsUnknown(pUnknown: CValuesRef<*>?): Int = memScoped { SendXpsUnknown(pUnknown?.getPointer(this)) }
    fun SendXpsDocument(pIXpsDocument: CPointer<*>?): Int = checkHresult(abiIXpsDocumentConsumer_4(ptr, pIXpsDocument))
    fun SendXpsDocument(pIXpsDocument: CValuesRef<*>?): Int = memScoped { SendXpsDocument(pIXpsDocument?.getPointer(this)) }
    fun SendFixedDocumentSequence(pIFixedDocumentSequence: CPointer<*>?): Int = checkHresult(abiIXpsDocumentConsumer_5(ptr, pIFixedDocumentSequence))
    fun SendFixedDocumentSequence(pIFixedDocumentSequence: CValuesRef<*>?): Int = memScoped { SendFixedDocumentSequence(pIFixedDocumentSequence?.getPointer(this)) }
    fun SendFixedDocument(pIFixedDocument: CPointer<*>?): Int = checkHresult(abiIXpsDocumentConsumer_6(ptr, pIFixedDocument))
    fun SendFixedDocument(pIFixedDocument: CValuesRef<*>?): Int = memScoped { SendFixedDocument(pIFixedDocument?.getPointer(this)) }
    fun SendFixedPage(pIFixedPage: CPointer<*>?): Int = checkHresult(abiIXpsDocumentConsumer_7(ptr, pIFixedPage))
    fun SendFixedPage(pIFixedPage: CValuesRef<*>?): Int = memScoped { SendFixedPage(pIFixedPage?.getPointer(this)) }
    fun CloseSender(): Int = checkHresult(abiIXpsDocumentConsumer_8(ptr))
    fun GetNewEmptyPart(uri: CPointer<*>?, riid: CPointer<*>?, ppNewObject: CPointer<*>?, ppWriteStream: CPointer<*>?): Int = checkHresult(abiIXpsDocumentConsumer_9(ptr, uri, riid, ppNewObject, ppWriteStream))
    fun GetNewEmptyPart(uri: CValuesRef<*>?, riid: CValuesRef<*>?, ppNewObject: CValuesRef<*>?, ppWriteStream: CValuesRef<*>?): Int = memScoped { GetNewEmptyPart(uri?.getPointer(this), riid?.getPointer(this), ppNewObject?.getPointer(this), ppWriteStream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4368d8a2u, 0x4181u, 0x4a9fu, 0xb2953d9a38bb9ba0uL)
    }
}

interface IXpsDocumentConsumerImpl {
    fun SendXpsUnknown(pUnknown: COpaquePointer?): Int
    fun SendXpsDocument(pIXpsDocument: COpaquePointer?): Int
    fun SendFixedDocumentSequence(pIFixedDocumentSequence: COpaquePointer?): Int
    fun SendFixedDocument(pIFixedDocument: COpaquePointer?): Int
    fun SendFixedPage(pIFixedPage: COpaquePointer?): Int
    fun CloseSender(): Int
    fun GetNewEmptyPart(uri: COpaquePointer?, riid: COpaquePointer?, ppNewObject: COpaquePointer?, ppWriteStream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4368d8a2u, 0x4181u, 0x4a9fu, 0xb2953d9a38bb9ba0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4368d8a2u, 0x4181u, 0x4a9fu, 0xb2953d9a38bb9ba0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentConsumerImpl).SendXpsUnknown(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentConsumerImpl).SendXpsDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentConsumerImpl).SendFixedDocumentSequence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentConsumerImpl).SendFixedDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentConsumerImpl).SendFixedPage(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXpsDocumentConsumerImpl).CloseSender() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsDocumentConsumerImpl).GetNewEmptyPart(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIXpsDocumentProvider_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsDocumentProvider(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetXpsPart(ppIXpsPart: CPointer<*>?): Int = checkHresult(abiIXpsDocumentProvider_3(ptr, ppIXpsPart))
    fun GetXpsPart(ppIXpsPart: CValuesRef<*>?): Int = memScoped { GetXpsPart(ppIXpsPart?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8cf8530u, 0x5562u, 0x47c4u, 0xab67b1f69ecf961euL)
    }
}

interface IXpsDocumentProviderImpl {
    fun GetXpsPart(ppIXpsPart: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8cf8530u, 0x5562u, 0x47c4u, 0xab67b1f69ecf961euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb8cf8530u, 0x5562u, 0x47c4u, 0xab67b1f69ecf961euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentProviderImpl).GetXpsPart(a0) } },
            ))
        }
    }
}

private fun abiIXpsPartIterator_3(self: COpaquePointer?): Unit = method(self, 3).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiIXpsPartIterator_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsPartIterator_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXpsPartIterator_6(self: COpaquePointer?): Unit = method(self, 6).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

open class IXpsPartIterator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Reset(): Unit = abiIXpsPartIterator_3(ptr)
    fun Current(pUri: CPointer<*>?, ppXpsPart: CPointer<*>?): Int = checkHresult(abiIXpsPartIterator_4(ptr, pUri, ppXpsPart))
    fun Current(pUri: CValuesRef<*>?, ppXpsPart: CValuesRef<*>?): Int = memScoped { Current(pUri?.getPointer(this), ppXpsPart?.getPointer(this)) }
    fun IsDone(): Int = abiIXpsPartIterator_5(ptr)
    fun Next(): Unit = abiIXpsPartIterator_6(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21d3cdu, 0xaf6fu, 0x42abu, 0x999914bc82a62d2euL)
    }
}

interface IXpsPartIteratorImpl {
    fun Current(pUri: COpaquePointer?, ppXpsPart: COpaquePointer?): Int
    fun IsDone(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x21d3cdu, 0xaf6fu, 0x42abu, 0x999914bc82a62d2euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x21d3cdu, 0xaf6fu, 0x42abu, 0x999914bc82a62d2euL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsPartIteratorImpl).Current(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXpsPartIteratorImpl).IsDone() } },
                null,
            ))
        }
    }
}

private fun abiIXpsRasterizationFactory_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Float, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

open class IXpsRasterizationFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateRasterizer(xpsPage: CPointer<*>?, DPI: Float, nonTextRenderingMode: Int, textRenderingMode: Int, ppIXPSRasterizer: CPointer<*>?): Int = checkHresult(abiIXpsRasterizationFactory_3(ptr, xpsPage, DPI, nonTextRenderingMode, textRenderingMode, ppIXPSRasterizer))
    fun CreateRasterizer(xpsPage: CValuesRef<*>?, DPI: Float, nonTextRenderingMode: Int, textRenderingMode: Int, ppIXPSRasterizer: CValuesRef<*>?): Int = memScoped { CreateRasterizer(xpsPage?.getPointer(this), DPI, nonTextRenderingMode, textRenderingMode, ppIXPSRasterizer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe094808au, 0x24c6u, 0x482bu, 0xa3a7c21ac9b55f17uL)
    }
}

interface IXpsRasterizationFactoryImpl {
    fun CreateRasterizer(xpsPage: COpaquePointer?, DPI: Float, nonTextRenderingMode: Int, textRenderingMode: Int, ppIXPSRasterizer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe094808au, 0x24c6u, 0x482bu, 0xa3a7c21ac9b55f17uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe094808au, 0x24c6u, 0x482bu, 0xa3a7c21ac9b55f17uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IXpsRasterizationFactoryImpl).CreateRasterizer(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIXpsRasterizationFactory1_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Int, a3: Int, a4: Int, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Float, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, address(a5))

open class IXpsRasterizationFactory1(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateRasterizer(xpsPage: CPointer<*>?, DPI: Float, nonTextRenderingMode: Int, textRenderingMode: Int, pixelFormat: Int, ppIXPSRasterizer: CPointer<*>?): Int = checkHresult(abiIXpsRasterizationFactory1_3(ptr, xpsPage, DPI, nonTextRenderingMode, textRenderingMode, pixelFormat, ppIXPSRasterizer))
    fun CreateRasterizer(xpsPage: CValuesRef<*>?, DPI: Float, nonTextRenderingMode: Int, textRenderingMode: Int, pixelFormat: Int, ppIXPSRasterizer: CValuesRef<*>?): Int = memScoped { CreateRasterizer(xpsPage?.getPointer(this), DPI, nonTextRenderingMode, textRenderingMode, pixelFormat, ppIXPSRasterizer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d6e5f77u, 0x6414u, 0x4a1eu, 0xa8e0d4194ce6a26fuL)
    }
}

interface IXpsRasterizationFactory1Impl {
    fun CreateRasterizer(xpsPage: COpaquePointer?, DPI: Float, nonTextRenderingMode: Int, textRenderingMode: Int, pixelFormat: Int, ppIXPSRasterizer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d6e5f77u, 0x6414u, 0x4a1eu, 0xa8e0d4194ce6a26fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2d6e5f77u, 0x6414u, 0x4a1eu, 0xa8e0d4194ce6a26fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Int, a3: Int, a4: Int, a5: COpaquePointer? -> implemented(self) { (it as IXpsRasterizationFactory1Impl).CreateRasterizer(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIXpsRasterizationFactory2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Float, a2: Float, a3: Int, a4: Int, a5: Int, a6: Int, a7: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Float, Float, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, a4, a5, a6, address(a7))

open class IXpsRasterizationFactory2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateRasterizer(xpsPage: CPointer<*>?, DPIX: Float, DPIY: Float, nonTextRenderingMode: Int, textRenderingMode: Int, pixelFormat: Int, backgroundColor: Int, ppIXpsRasterizer: CPointer<*>?): Int = checkHresult(abiIXpsRasterizationFactory2_3(ptr, xpsPage, DPIX, DPIY, nonTextRenderingMode, textRenderingMode, pixelFormat, backgroundColor, ppIXpsRasterizer))
    fun CreateRasterizer(xpsPage: CValuesRef<*>?, DPIX: Float, DPIY: Float, nonTextRenderingMode: Int, textRenderingMode: Int, pixelFormat: Int, backgroundColor: Int, ppIXpsRasterizer: CValuesRef<*>?): Int = memScoped { CreateRasterizer(xpsPage?.getPointer(this), DPIX, DPIY, nonTextRenderingMode, textRenderingMode, pixelFormat, backgroundColor, ppIXpsRasterizer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c16ce3eu, 0x10f5u, 0x41fdu, 0x9ddc6826669c2ff6uL)
    }
}

interface IXpsRasterizationFactory2Impl {
    fun CreateRasterizer(xpsPage: COpaquePointer?, DPIX: Float, DPIY: Float, nonTextRenderingMode: Int, textRenderingMode: Int, pixelFormat: Int, backgroundColor: Int, ppIXpsRasterizer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9c16ce3eu, 0x10f5u, 0x41fdu, 0x9ddc6826669c2ff6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9c16ce3eu, 0x10f5u, 0x41fdu, 0x9ddc6826669c2ff6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Float, a2: Float, a3: Int, a4: Int, a5: Int, a6: Int, a7: COpaquePointer? -> implemented(self) { (it as IXpsRasterizationFactory2Impl).CreateRasterizer(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIXpsRasterizer_3(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4), address(a5))

private fun abiIXpsRasterizer_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IXpsRasterizer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RasterizeRect(x: Int, y: Int, width: Int, height: Int, notificationCallback: CPointer<*>?, bitmap: CPointer<*>?): Int = checkHresult(abiIXpsRasterizer_3(ptr, x, y, width, height, notificationCallback, bitmap))
    fun RasterizeRect(x: Int, y: Int, width: Int, height: Int, notificationCallback: CValuesRef<*>?, bitmap: CValuesRef<*>?): Int = memScoped { RasterizeRect(x, y, width, height, notificationCallback?.getPointer(this), bitmap?.getPointer(this)) }
    fun SetMinimalLineWidth(width: Int): Int = checkHresult(abiIXpsRasterizer_4(ptr, width))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7567cfc8u, 0xc156u, 0x47a8u, 0x9dac11a2ae5bdd6buL)
    }
}

interface IXpsRasterizerImpl {
    fun RasterizeRect(x: Int, y: Int, width: Int, height: Int, notificationCallback: COpaquePointer?, bitmap: COpaquePointer?): Int
    fun SetMinimalLineWidth(width: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7567cfc8u, 0xc156u, 0x47a8u, 0x9dac11a2ae5bdd6buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7567cfc8u, 0xc156u, 0x47a8u, 0x9dac11a2ae5bdd6buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IXpsRasterizerImpl).RasterizeRect(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsRasterizerImpl).SetMinimalLineWidth(a0) } },
            ))
        }
    }
}

private fun abiIXpsRasterizerNotificationCallback_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IXpsRasterizerNotificationCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Continue(): Int = checkHresult(abiIXpsRasterizerNotificationCallback_3(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ab8fd0du, 0xcb94u, 0x49c2u, 0x9cb097ec1d5469d2uL)
    }
}

interface IXpsRasterizerNotificationCallbackImpl {
    fun Continue(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ab8fd0du, 0xcb94u, 0x49c2u, 0x9cb097ec1d5469d2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9ab8fd0du, 0xcb94u, 0x49c2u, 0x9cb097ec1d5469d2uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXpsRasterizerNotificationCallbackImpl).Continue() } },
            ))
        }
    }
}

class ImgErrorInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val guid: GUID get() = memberAt(8L)
    var helpContext: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var helpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var source: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var devDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val errorID: GUID get() = memberAt(56L)
    var cUserParameters: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var aUserParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var userFallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var exceptionID: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
}

class JOB_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var JobId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDocument: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var Position: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var TotalPages: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var PagesPrinted: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val Submitted: platform.windows.SYSTEMTIME get() = memberAt(76L)
}

class JOB_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var JobId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDocument: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var Position: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var TotalPages: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var PagesPrinted: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    val Submitted: platform.windows.SYSTEMTIME get() = memberAt(76L)
}

class JOB_INFO_2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var JobId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDocument: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pNotifyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pPrintProcessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDriverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var Position: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var StartTime: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var UntilTime: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var TotalPages: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    val Submitted: platform.windows.SYSTEMTIME get() = memberAt(132L)
    var Time: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var PagesPrinted: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
}

class JOB_INFO_2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var JobId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDocument: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pNotifyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pPrintProcessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDriverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var Position: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var StartTime: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var UntilTime: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var TotalPages: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    val Submitted: platform.windows.SYSTEMTIME get() = memberAt(132L)
    var Time: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var PagesPrinted: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
}

class JOB_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var JobId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NextJobId: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class JOB_INFO_4A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var JobId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDocument: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pNotifyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pPrintProcessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDriverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var Position: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var StartTime: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var UntilTime: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var TotalPages: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    val Submitted: platform.windows.SYSTEMTIME get() = memberAt(132L)
    var Time: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var PagesPrinted: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var SizeHigh: Int
        get() = memberAt<IntVar>(156L).value
        set(value) {
            memberAt<IntVar>(156L).value = value
        }
}

class JOB_INFO_4W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(160, 8)

    var JobId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDocument: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pNotifyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pPrintProcessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pDriverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var Position: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var StartTime: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var UntilTime: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var TotalPages: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    val Submitted: platform.windows.SYSTEMTIME get() = memberAt(132L)
    var Time: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
    var PagesPrinted: UInt
        get() = memberAt<UIntVar>(152L).value
        set(value) {
            memberAt<UIntVar>(152L).value = value
        }
    var SizeHigh: Int
        get() = memberAt<IntVar>(156L).value
        set(value) {
            memberAt<IntVar>(156L).value = value
        }
}

class KERNDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwKernPairNum: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val KernPair: CPointer<windows.win32.devices.display.FD_KERNINGPAIR> get() = arrayMemberAt(8L)
}

class MAPTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwGlyphNum: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Trans: CPointer<TRANSDATA> get() = arrayMemberAt(8L)
}

class MESSAGEBOX_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var Style: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwTimeout: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var bWait: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
}

class MONITOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var pfnEnumPorts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pfnOpenPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnOpenPortEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnStartDocPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfnWritePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnReadPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pfnEndDocPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pfnClosePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pfnAddPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pfnAddPortEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pfnConfigurePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pfnDeletePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pfnGetPrinterDataFromPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pfnSetPortTimeOuts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pfnXcvOpenPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pfnXcvDataPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var pfnXcvClosePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
}

class MONITOR2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnEnumPorts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnOpenPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnOpenPortEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfnStartDocPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pfnWritePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pfnReadPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pfnEndDocPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pfnClosePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pfnAddPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pfnAddPortEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pfnConfigurePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pfnDeletePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var pfnGetPrinterDataFromPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var pfnSetPortTimeOuts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var pfnXcvOpenPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var pfnXcvDataPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var pfnXcvClosePort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var pfnShutdown: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var pfnSendRecvBidiDataFromPort: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var pfnNotifyUsedPorts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var pfnNotifyUnusedPorts: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var pfnPowerEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
}

class MONITOREX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var dwMonitorSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Monitor: MONITOR get() = memberAt(8L)
}

class MONITORINIT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hSpooler: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hckRegistryRoot: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pMonitorReg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var bLocal: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var pszServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class MONITORREG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fpCreateKey: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var fpOpenKey: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var fpCloseKey: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var fpDeleteKey: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var fpEnumKey: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var fpQueryInfoKey: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var fpSetValue: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var fpDeleteValue: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var fpEnumValue: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var fpQueryValue: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
}

class MONITORUI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwMonitorUISize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pfnAddPortUI: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var pfnConfigurePortUI: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var pfnDeletePortUI: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
}

class MONITOR_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class MONITOR_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class MONITOR_INFO_2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDLLName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MONITOR_INFO_2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDLLName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class MXDC_ESCAPE_HEADER_T(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 1)

    var cbInput: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cbOutput: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var opCode: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class MXDC_GET_FILENAME_DATA_T(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    var cbOutput: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val wszData: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

typealias MXDC_IMAGE_TYPE_ENUMS = Int

const val MXDC_IMAGETYPE_JPEGHIGH_COMPRESSION: Int = 1

const val MXDC_IMAGETYPE_JPEGMEDIUM_COMPRESSION: Int = 2

const val MXDC_IMAGETYPE_JPEGLOW_COMPRESSION: Int = 3

const val MXDC_IMAGETYPE_PNG: Int = 4

typealias MXDC_LANDSCAPE_ROTATION_ENUMS = Int

const val MXDC_LANDSCAPE_ROTATE_COUNTERCLOCKWISE_90_DEGREES: Int = 90

const val MXDC_LANDSCAPE_ROTATE_NONE: Int = 0

const val MXDC_LANDSCAPE_ROTATE_COUNTERCLOCKWISE_270_DEGREES: Int = -90

class MXDC_PRINTTICKET_DATA_T(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var dwDataSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val bData: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class MXDC_PRINTTICKET_ESCAPE_T(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(17, 1)

    val mxdcEscape: MXDC_ESCAPE_HEADER_T get() = memberAt(0L)
    val printTicketData: MXDC_PRINTTICKET_DATA_T get() = memberAt(12L)
}

class MXDC_S0PAGE_DATA_T(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val bData: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class MXDC_S0PAGE_PASSTHROUGH_ESCAPE_T(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(17, 1)

    val mxdcEscape: MXDC_ESCAPE_HEADER_T get() = memberAt(0L)
    val xpsS0PageData: MXDC_S0PAGE_DATA_T get() = memberAt(12L)
}

class MXDC_S0PAGE_RESOURCE_ESCAPE_T(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(285, 1)

    val mxdcEscape: MXDC_ESCAPE_HEADER_T get() = memberAt(0L)
    val xpsS0PageResourcePassthrough: MXDC_XPS_S0PAGE_RESOURCE_T get() = memberAt(12L)
}

typealias MXDC_S0_PAGE_ENUMS = Int

const val MXDC_RESOURCE_TTF: Int = 0

const val MXDC_RESOURCE_JPEG: Int = 1

const val MXDC_RESOURCE_PNG: Int = 2

const val MXDC_RESOURCE_TIFF: Int = 3

const val MXDC_RESOURCE_WDP: Int = 4

const val MXDC_RESOURCE_DICTIONARY: Int = 5

const val MXDC_RESOURCE_ICC_PROFILE: Int = 6

const val MXDC_RESOURCE_JPEG_THUMBNAIL: Int = 7

const val MXDC_RESOURCE_PNG_THUMBNAIL: Int = 8

const val MXDC_RESOURCE_MAX: Int = 9

class MXDC_XPS_S0PAGE_RESOURCE_T(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(273, 1)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwResourceType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val szUri: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var dwDataSize: UInt
        get() = memberAt<UIntVar>(268L).value
        set(value) {
            memberAt<UIntVar>(268L).value = value
        }
    val bData: CPointer<UByteVar> get() = arrayMemberAt(272L)
}

typealias NOTIFICATION_CALLBACK_COMMANDS = Int

const val NOTIFICATION_COMMAND_NOTIFY: Int = 0

const val NOTIFICATION_COMMAND_CONTEXT_ACQUIRE: Int = 1

const val NOTIFICATION_COMMAND_CONTEXT_RELEASE: Int = 2

class NOTIFICATION_CONFIG_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var fdwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pfnNotifyCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias NOTIFICATION_CONFIG_FLAGS = Int

const val NOTIFICATION_CONFIG_CREATE_EVENT: Int = 1

const val NOTIFICATION_CONFIG_REGISTER_CALLBACK: Int = 2

const val NOTIFICATION_CONFIG_EVENT_TRIGGER: Int = 4

const val NOTIFICATION_CONFIG_ASYNC_CHANNEL: Int = 8

class OEMCUIPPARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var poemuiobj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hPrinter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hOEMHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pPublicDM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pOEMDM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var pDrvOptItems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var cDrvOptItems: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var pOEMOptItems: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var cOEMOptItems: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var pOEMUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var OEMCUIPCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

class OEMDMPARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pdriverobj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hPrinter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pPublicDMIn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pPublicDMOut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pOEMDMIn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pOEMDMOut: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var cbBufSize: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

class OEMFONTINSTPARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var hPrinter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pFontInstallerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class OEMUIOBJ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pOemUIProcs: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class OEMUIPROCS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var DrvGetDriverSetting: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DrvUpdateUISetting: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class OEMUIPSPARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var poemuiobj: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hPrinter: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var hModule: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var hOEMHeap: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pPublicDM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pOEMDM: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pOEMUserData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var pOemEntry: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class OEM_DMEXTRAHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwSignature: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class OIEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var hInstCaller: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pHelpFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val dwReserved: CPointer<ULongVar> get() = arrayMemberAt(24L)
}

class OPTCOMBO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var cListItem: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var pListItem: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Sel: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(20L)
}

class OPTITEM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var Sel: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var pSel: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var pExtChkBox: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var pExtPush: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Level: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var DlgPageIdx: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var UserData: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(24L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(32L)
    var pOptType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var HelpIndex: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var DMPubID: UByte
        get() = memberAt<UByteVar>(52L).value
        set(value) {
            memberAt<UByteVar>(52L).value = value
        }
    var UserItemID: UByte
        get() = memberAt<UByteVar>(53L).value
        set(value) {
            memberAt<UByteVar>(53L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(54L).value
        set(value) {
            memberAt<UShortVar>(54L).value = value
        }
    var pOIExt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val dwReserved: CPointer<ULongVar> get() = arrayMemberAt(64L)
}

class OPTPARAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Style: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var IconID: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    val dwReserved: CPointer<ULongVar> get() = arrayMemberAt(32L)
}

class OPTTYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Type: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var Flags: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var Count: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var BegCtrlID: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var pOptParam: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Style: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val wReserved: CPointer<UShortVar> get() = arrayMemberAt(18L)
    val dwReserved: CPointer<ULongVar> get() = arrayMemberAt(24L)
}

class PORT_DATA_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(964, 4)

    val sztPortName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dwProtocol: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var cbSize: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    val sztHostAddress: CPointer<UShortVar> get() = arrayMemberAt(144L)
    val sztSNMPCommunity: CPointer<UShortVar> get() = arrayMemberAt(242L)
    var dwDoubleSpool: UInt
        get() = memberAt<UIntVar>(308L).value
        set(value) {
            memberAt<UIntVar>(308L).value = value
        }
    val sztQueue: CPointer<UShortVar> get() = arrayMemberAt(312L)
    val sztIPAddress: CPointer<UShortVar> get() = arrayMemberAt(378L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(410L)
    var dwPortNumber: UInt
        get() = memberAt<UIntVar>(952L).value
        set(value) {
            memberAt<UIntVar>(952L).value = value
        }
    var dwSNMPEnabled: UInt
        get() = memberAt<UIntVar>(956L).value
        set(value) {
            memberAt<UIntVar>(956L).value = value
        }
    var dwSNMPDevIndex: UInt
        get() = memberAt<UIntVar>(960L).value
        set(value) {
            memberAt<UIntVar>(960L).value = value
        }
}

class PORT_DATA_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1068, 4)

    val sztPortName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var dwProtocol: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
    var cbSize: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var dwReserved: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    val sztHostAddress: CPointer<UShortVar> get() = arrayMemberAt(144L)
    val sztSNMPCommunity: CPointer<UShortVar> get() = arrayMemberAt(400L)
    var dwDoubleSpool: UInt
        get() = memberAt<UIntVar>(468L).value
        set(value) {
            memberAt<UIntVar>(468L).value = value
        }
    val sztQueue: CPointer<UShortVar> get() = arrayMemberAt(472L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(538L)
    var dwPortNumber: UInt
        get() = memberAt<UIntVar>(1052L).value
        set(value) {
            memberAt<UIntVar>(1052L).value = value
        }
    var dwSNMPEnabled: UInt
        get() = memberAt<UIntVar>(1056L).value
        set(value) {
            memberAt<UIntVar>(1056L).value = value
        }
    var dwSNMPDevIndex: UInt
        get() = memberAt<UIntVar>(1060L).value
        set(value) {
            memberAt<UIntVar>(1060L).value = value
        }
    var dwPortMonitorMibIndex: UInt
        get() = memberAt<UIntVar>(1064L).value
        set(value) {
            memberAt<UIntVar>(1064L).value = value
        }
}

class PORT_DATA_LIST_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1076, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cPortData: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val pPortData: CPointer<PORT_DATA_2> get() = arrayMemberAt(8L)
}

class PORT_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PORT_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PORT_INFO_2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pPortName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fPortType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class PORT_INFO_2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pPortName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pMonitorName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var fPortType: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class PORT_INFO_3A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSeverity: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PORT_INFO_3W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var dwStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszStatus: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwSeverity: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias PRINTER_ACCESS_RIGHTS = UInt

const val PRINTER_ALL_ACCESS: UInt = 0xf000cu

const val PRINTER_READ: UInt = 0x20008u

const val PRINTER_WRITE: UInt = 0x20008u

const val PRINTER_EXECUTE: UInt = 0x20008u

const val SERVER_ALL_ACCESS: UInt = 0xf0003u

const val SERVER_READ: UInt = 0x20002u

const val SERVER_WRITE: UInt = 0x20003u

const val SERVER_EXECUTE: UInt = 0x20002u

const val PRINTER_DELETE: UInt = 0x10000u

const val PRINTER_READ_CONTROL: UInt = 0x20000u

const val PRINTER_WRITE_DAC: UInt = 0x40000u

const val PRINTER_WRITE_OWNER: UInt = 0x80000u

const val PRINTER_SYNCHRONIZE: UInt = 0x100000u

const val PRINTER_STANDARD_RIGHTS_REQUIRED: UInt = 0xf0000u

const val PRINTER_STANDARD_RIGHTS_READ: UInt = 0x20000u

const val PRINTER_STANDARD_RIGHTS_WRITE: UInt = 0x20000u

const val PRINTER_STANDARD_RIGHTS_EXECUTE: UInt = 0x20000u

const val SERVER_ACCESS_ADMINISTER: UInt = 0x1u

const val SERVER_ACCESS_ENUMERATE: UInt = 0x2u

const val PRINTER_ACCESS_ADMINISTER: UInt = 0x4u

const val PRINTER_ACCESS_USE: UInt = 0x8u

const val PRINTER_ACCESS_MANAGE_LIMITED: UInt = 0x40u

class PRINTER_CONNECTION_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszDriverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PRINTER_CONNECTION_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pszDriverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PRINTER_DEFAULTSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DesiredAccess: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PRINTER_DEFAULTSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var DesiredAccess: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PRINTER_ENUM_VALUESA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pValueName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbValueName: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class PRINTER_ENUM_VALUESW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pValueName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var cbValueName: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pData: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var cbData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class PRINTER_EVENT_ATTRIBUTES_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwOldAttributes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNewAttributes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class PRINTER_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PRINTER_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class PRINTER_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pDescription: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class PRINTER_INFO_2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var pServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pShareName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pPortName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDriverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pSepFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pPrintProcessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var DefaultPriority: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var StartTime: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var UntilTime: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var cJobs: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var AveragePPM: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
}

class PRINTER_INFO_2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var pServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pShareName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pPortName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pDriverName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var pComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pLocation: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var pSepFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var pPrintProcessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var pParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var Priority: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var DefaultPriority: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    var StartTime: UInt
        get() = memberAt<UIntVar>(116L).value
        set(value) {
            memberAt<UIntVar>(116L).value = value
        }
    var UntilTime: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var Status: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var cJobs: UInt
        get() = memberAt<UIntVar>(128L).value
        set(value) {
            memberAt<UIntVar>(128L).value = value
        }
    var AveragePPM: UInt
        get() = memberAt<UIntVar>(132L).value
        set(value) {
            memberAt<UIntVar>(132L).value = value
        }
}

class PRINTER_INFO_3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pSecurityDescriptor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PRINTER_INFO_4A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PRINTER_INFO_4W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pServerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PRINTER_INFO_5A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pPortName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DeviceNotSelectedTimeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var TransmissionRetryTimeout: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class PRINTER_INFO_5W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pPortName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Attributes: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var DeviceNotSelectedTimeout: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var TransmissionRetryTimeout: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class PRINTER_INFO_6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var dwStatus: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class PRINTER_INFO_7A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszObjectGUID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwAction: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class PRINTER_INFO_7W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszObjectGUID: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwAction: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class PRINTER_INFO_8A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PRINTER_INFO_8W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PRINTER_INFO_9A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PRINTER_INFO_9W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PRINTER_NOTIFY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val aData: CPointer<PRINTER_NOTIFY_INFO_DATA> get() = arrayMemberAt(16L)
}

class PRINTER_NOTIFY_INFO_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _NotifyData_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Data_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var cbBuf: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var pBuf: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        val adwData: CPointer<UIntVar> get() = arrayMemberAt(0L)
        val Data: _Data_e__Struct get() = memberAt(0L)
    }

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Field: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Id: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val NotifyData: _NotifyData_e__Union get() = memberAt(16L)
}

class PRINTER_NOTIFY_INIT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PollTime: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class PRINTER_NOTIFY_OPTIONS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pTypes: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class PRINTER_NOTIFY_OPTIONS_TYPE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved0: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved1: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Count: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var pFields: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class PRINTER_OPTIONSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PRINTER_OPTIONSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias PRINTER_OPTION_FLAGS = Int

const val PRINTER_OPTION_NO_CACHE: Int = 1

const val PRINTER_OPTION_CACHE: Int = 2

const val PRINTER_OPTION_CLIENT_CHANGE: Int = 4

const val PRINTER_OPTION_NO_CLIENT_DATA: Int = 8

class PRINTIFI32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(184, 4)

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
}

class PRINTPROCESSOROPENDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var pDevMode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pDocumentName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var JobId: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var pOutputFile: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var pPrinterName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
}

class PRINTPROCESSOR_CAPS_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNupOptions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwPageOrderFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwNumberOfCopies: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class PRINTPROCESSOR_CAPS_2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNupOptions: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwPageOrderFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwNumberOfCopies: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwDuplexHandlingCaps: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwNupDirectionCaps: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var dwNupBorderCaps: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwBookletHandlingCaps: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwScalingCaps: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class PRINTPROCESSOR_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PRINTPROCESSOR_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PRINTPROVIDOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(864, 8)

    var fpOpenPrinter: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var fpSetJob: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var fpGetJob: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var fpEnumJobs: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var fpAddPrinter: Long
        get() = memberAt<LongVar>(32L).value
        set(value) {
            memberAt<LongVar>(32L).value = value
        }
    var fpDeletePrinter: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var fpSetPrinter: Long
        get() = memberAt<LongVar>(48L).value
        set(value) {
            memberAt<LongVar>(48L).value = value
        }
    var fpGetPrinter: Long
        get() = memberAt<LongVar>(56L).value
        set(value) {
            memberAt<LongVar>(56L).value = value
        }
    var fpEnumPrinters: Long
        get() = memberAt<LongVar>(64L).value
        set(value) {
            memberAt<LongVar>(64L).value = value
        }
    var fpAddPrinterDriver: Long
        get() = memberAt<LongVar>(72L).value
        set(value) {
            memberAt<LongVar>(72L).value = value
        }
    var fpEnumPrinterDrivers: Long
        get() = memberAt<LongVar>(80L).value
        set(value) {
            memberAt<LongVar>(80L).value = value
        }
    var fpGetPrinterDriver: Long
        get() = memberAt<LongVar>(88L).value
        set(value) {
            memberAt<LongVar>(88L).value = value
        }
    var fpGetPrinterDriverDirectory: Long
        get() = memberAt<LongVar>(96L).value
        set(value) {
            memberAt<LongVar>(96L).value = value
        }
    var fpDeletePrinterDriver: Long
        get() = memberAt<LongVar>(104L).value
        set(value) {
            memberAt<LongVar>(104L).value = value
        }
    var fpAddPrintProcessor: Long
        get() = memberAt<LongVar>(112L).value
        set(value) {
            memberAt<LongVar>(112L).value = value
        }
    var fpEnumPrintProcessors: Long
        get() = memberAt<LongVar>(120L).value
        set(value) {
            memberAt<LongVar>(120L).value = value
        }
    var fpGetPrintProcessorDirectory: Long
        get() = memberAt<LongVar>(128L).value
        set(value) {
            memberAt<LongVar>(128L).value = value
        }
    var fpDeletePrintProcessor: Long
        get() = memberAt<LongVar>(136L).value
        set(value) {
            memberAt<LongVar>(136L).value = value
        }
    var fpEnumPrintProcessorDatatypes: Long
        get() = memberAt<LongVar>(144L).value
        set(value) {
            memberAt<LongVar>(144L).value = value
        }
    var fpStartDocPrinter: Long
        get() = memberAt<LongVar>(152L).value
        set(value) {
            memberAt<LongVar>(152L).value = value
        }
    var fpStartPagePrinter: Long
        get() = memberAt<LongVar>(160L).value
        set(value) {
            memberAt<LongVar>(160L).value = value
        }
    var fpWritePrinter: Long
        get() = memberAt<LongVar>(168L).value
        set(value) {
            memberAt<LongVar>(168L).value = value
        }
    var fpEndPagePrinter: Long
        get() = memberAt<LongVar>(176L).value
        set(value) {
            memberAt<LongVar>(176L).value = value
        }
    var fpAbortPrinter: Long
        get() = memberAt<LongVar>(184L).value
        set(value) {
            memberAt<LongVar>(184L).value = value
        }
    var fpReadPrinter: Long
        get() = memberAt<LongVar>(192L).value
        set(value) {
            memberAt<LongVar>(192L).value = value
        }
    var fpEndDocPrinter: Long
        get() = memberAt<LongVar>(200L).value
        set(value) {
            memberAt<LongVar>(200L).value = value
        }
    var fpAddJob: Long
        get() = memberAt<LongVar>(208L).value
        set(value) {
            memberAt<LongVar>(208L).value = value
        }
    var fpScheduleJob: Long
        get() = memberAt<LongVar>(216L).value
        set(value) {
            memberAt<LongVar>(216L).value = value
        }
    var fpGetPrinterData: Long
        get() = memberAt<LongVar>(224L).value
        set(value) {
            memberAt<LongVar>(224L).value = value
        }
    var fpSetPrinterData: Long
        get() = memberAt<LongVar>(232L).value
        set(value) {
            memberAt<LongVar>(232L).value = value
        }
    var fpWaitForPrinterChange: Long
        get() = memberAt<LongVar>(240L).value
        set(value) {
            memberAt<LongVar>(240L).value = value
        }
    var fpClosePrinter: Long
        get() = memberAt<LongVar>(248L).value
        set(value) {
            memberAt<LongVar>(248L).value = value
        }
    var fpAddForm: Long
        get() = memberAt<LongVar>(256L).value
        set(value) {
            memberAt<LongVar>(256L).value = value
        }
    var fpDeleteForm: Long
        get() = memberAt<LongVar>(264L).value
        set(value) {
            memberAt<LongVar>(264L).value = value
        }
    var fpGetForm: Long
        get() = memberAt<LongVar>(272L).value
        set(value) {
            memberAt<LongVar>(272L).value = value
        }
    var fpSetForm: Long
        get() = memberAt<LongVar>(280L).value
        set(value) {
            memberAt<LongVar>(280L).value = value
        }
    var fpEnumForms: Long
        get() = memberAt<LongVar>(288L).value
        set(value) {
            memberAt<LongVar>(288L).value = value
        }
    var fpEnumMonitors: Long
        get() = memberAt<LongVar>(296L).value
        set(value) {
            memberAt<LongVar>(296L).value = value
        }
    var fpEnumPorts: Long
        get() = memberAt<LongVar>(304L).value
        set(value) {
            memberAt<LongVar>(304L).value = value
        }
    var fpAddPort: Long
        get() = memberAt<LongVar>(312L).value
        set(value) {
            memberAt<LongVar>(312L).value = value
        }
    var fpConfigurePort: Long
        get() = memberAt<LongVar>(320L).value
        set(value) {
            memberAt<LongVar>(320L).value = value
        }
    var fpDeletePort: Long
        get() = memberAt<LongVar>(328L).value
        set(value) {
            memberAt<LongVar>(328L).value = value
        }
    var fpCreatePrinterIC: Long
        get() = memberAt<LongVar>(336L).value
        set(value) {
            memberAt<LongVar>(336L).value = value
        }
    var fpPlayGdiScriptOnPrinterIC: Long
        get() = memberAt<LongVar>(344L).value
        set(value) {
            memberAt<LongVar>(344L).value = value
        }
    var fpDeletePrinterIC: Long
        get() = memberAt<LongVar>(352L).value
        set(value) {
            memberAt<LongVar>(352L).value = value
        }
    var fpAddPrinterConnection: Long
        get() = memberAt<LongVar>(360L).value
        set(value) {
            memberAt<LongVar>(360L).value = value
        }
    var fpDeletePrinterConnection: Long
        get() = memberAt<LongVar>(368L).value
        set(value) {
            memberAt<LongVar>(368L).value = value
        }
    var fpPrinterMessageBox: Long
        get() = memberAt<LongVar>(376L).value
        set(value) {
            memberAt<LongVar>(376L).value = value
        }
    var fpAddMonitor: Long
        get() = memberAt<LongVar>(384L).value
        set(value) {
            memberAt<LongVar>(384L).value = value
        }
    var fpDeleteMonitor: Long
        get() = memberAt<LongVar>(392L).value
        set(value) {
            memberAt<LongVar>(392L).value = value
        }
    var fpResetPrinter: Long
        get() = memberAt<LongVar>(400L).value
        set(value) {
            memberAt<LongVar>(400L).value = value
        }
    var fpGetPrinterDriverEx: Long
        get() = memberAt<LongVar>(408L).value
        set(value) {
            memberAt<LongVar>(408L).value = value
        }
    var fpFindFirstPrinterChangeNotification: Long
        get() = memberAt<LongVar>(416L).value
        set(value) {
            memberAt<LongVar>(416L).value = value
        }
    var fpFindClosePrinterChangeNotification: Long
        get() = memberAt<LongVar>(424L).value
        set(value) {
            memberAt<LongVar>(424L).value = value
        }
    var fpAddPortEx: Long
        get() = memberAt<LongVar>(432L).value
        set(value) {
            memberAt<LongVar>(432L).value = value
        }
    var fpShutDown: Long
        get() = memberAt<LongVar>(440L).value
        set(value) {
            memberAt<LongVar>(440L).value = value
        }
    var fpRefreshPrinterChangeNotification: Long
        get() = memberAt<LongVar>(448L).value
        set(value) {
            memberAt<LongVar>(448L).value = value
        }
    var fpOpenPrinterEx: Long
        get() = memberAt<LongVar>(456L).value
        set(value) {
            memberAt<LongVar>(456L).value = value
        }
    var fpAddPrinterEx: Long
        get() = memberAt<LongVar>(464L).value
        set(value) {
            memberAt<LongVar>(464L).value = value
        }
    var fpSetPort: Long
        get() = memberAt<LongVar>(472L).value
        set(value) {
            memberAt<LongVar>(472L).value = value
        }
    var fpEnumPrinterData: Long
        get() = memberAt<LongVar>(480L).value
        set(value) {
            memberAt<LongVar>(480L).value = value
        }
    var fpDeletePrinterData: Long
        get() = memberAt<LongVar>(488L).value
        set(value) {
            memberAt<LongVar>(488L).value = value
        }
    var fpClusterSplOpen: Long
        get() = memberAt<LongVar>(496L).value
        set(value) {
            memberAt<LongVar>(496L).value = value
        }
    var fpClusterSplClose: Long
        get() = memberAt<LongVar>(504L).value
        set(value) {
            memberAt<LongVar>(504L).value = value
        }
    var fpClusterSplIsAlive: Long
        get() = memberAt<LongVar>(512L).value
        set(value) {
            memberAt<LongVar>(512L).value = value
        }
    var fpSetPrinterDataEx: Long
        get() = memberAt<LongVar>(520L).value
        set(value) {
            memberAt<LongVar>(520L).value = value
        }
    var fpGetPrinterDataEx: Long
        get() = memberAt<LongVar>(528L).value
        set(value) {
            memberAt<LongVar>(528L).value = value
        }
    var fpEnumPrinterDataEx: Long
        get() = memberAt<LongVar>(536L).value
        set(value) {
            memberAt<LongVar>(536L).value = value
        }
    var fpEnumPrinterKey: Long
        get() = memberAt<LongVar>(544L).value
        set(value) {
            memberAt<LongVar>(544L).value = value
        }
    var fpDeletePrinterDataEx: Long
        get() = memberAt<LongVar>(552L).value
        set(value) {
            memberAt<LongVar>(552L).value = value
        }
    var fpDeletePrinterKey: Long
        get() = memberAt<LongVar>(560L).value
        set(value) {
            memberAt<LongVar>(560L).value = value
        }
    var fpSeekPrinter: Long
        get() = memberAt<LongVar>(568L).value
        set(value) {
            memberAt<LongVar>(568L).value = value
        }
    var fpDeletePrinterDriverEx: Long
        get() = memberAt<LongVar>(576L).value
        set(value) {
            memberAt<LongVar>(576L).value = value
        }
    var fpAddPerMachineConnection: Long
        get() = memberAt<LongVar>(584L).value
        set(value) {
            memberAt<LongVar>(584L).value = value
        }
    var fpDeletePerMachineConnection: Long
        get() = memberAt<LongVar>(592L).value
        set(value) {
            memberAt<LongVar>(592L).value = value
        }
    var fpEnumPerMachineConnections: Long
        get() = memberAt<LongVar>(600L).value
        set(value) {
            memberAt<LongVar>(600L).value = value
        }
    var fpXcvData: Long
        get() = memberAt<LongVar>(608L).value
        set(value) {
            memberAt<LongVar>(608L).value = value
        }
    var fpAddPrinterDriverEx: Long
        get() = memberAt<LongVar>(616L).value
        set(value) {
            memberAt<LongVar>(616L).value = value
        }
    var fpSplReadPrinter: Long
        get() = memberAt<LongVar>(624L).value
        set(value) {
            memberAt<LongVar>(624L).value = value
        }
    var fpDriverUnloadComplete: Long
        get() = memberAt<LongVar>(632L).value
        set(value) {
            memberAt<LongVar>(632L).value = value
        }
    var fpGetSpoolFileInfo: Long
        get() = memberAt<LongVar>(640L).value
        set(value) {
            memberAt<LongVar>(640L).value = value
        }
    var fpCommitSpoolData: Long
        get() = memberAt<LongVar>(648L).value
        set(value) {
            memberAt<LongVar>(648L).value = value
        }
    var fpCloseSpoolFileHandle: Long
        get() = memberAt<LongVar>(656L).value
        set(value) {
            memberAt<LongVar>(656L).value = value
        }
    var fpFlushPrinter: Long
        get() = memberAt<LongVar>(664L).value
        set(value) {
            memberAt<LongVar>(664L).value = value
        }
    var fpSendRecvBidiData: Long
        get() = memberAt<LongVar>(672L).value
        set(value) {
            memberAt<LongVar>(672L).value = value
        }
    var fpAddPrinterConnection2: Long
        get() = memberAt<LongVar>(680L).value
        set(value) {
            memberAt<LongVar>(680L).value = value
        }
    var fpGetPrintClassObject: Long
        get() = memberAt<LongVar>(688L).value
        set(value) {
            memberAt<LongVar>(688L).value = value
        }
    var fpReportJobProcessingProgress: Long
        get() = memberAt<LongVar>(696L).value
        set(value) {
            memberAt<LongVar>(696L).value = value
        }
    var fpEnumAndLogProvidorObjects: Long
        get() = memberAt<LongVar>(704L).value
        set(value) {
            memberAt<LongVar>(704L).value = value
        }
    var fpInternalGetPrinterDriver: Long
        get() = memberAt<LongVar>(712L).value
        set(value) {
            memberAt<LongVar>(712L).value = value
        }
    var fpFindCompatibleDriver: Long
        get() = memberAt<LongVar>(720L).value
        set(value) {
            memberAt<LongVar>(720L).value = value
        }
    var fpInstallPrinterDriverPackageFromConnection: Long
        get() = memberAt<LongVar>(728L).value
        set(value) {
            memberAt<LongVar>(728L).value = value
        }
    var fpGetJobNamedPropertyValue: Long
        get() = memberAt<LongVar>(736L).value
        set(value) {
            memberAt<LongVar>(736L).value = value
        }
    var fpSetJobNamedProperty: Long
        get() = memberAt<LongVar>(744L).value
        set(value) {
            memberAt<LongVar>(744L).value = value
        }
    var fpDeleteJobNamedProperty: Long
        get() = memberAt<LongVar>(752L).value
        set(value) {
            memberAt<LongVar>(752L).value = value
        }
    var fpEnumJobNamedProperties: Long
        get() = memberAt<LongVar>(760L).value
        set(value) {
            memberAt<LongVar>(760L).value = value
        }
    var fpPowerEvent: Long
        get() = memberAt<LongVar>(768L).value
        set(value) {
            memberAt<LongVar>(768L).value = value
        }
    var fpGetUserPropertyBag: Long
        get() = memberAt<LongVar>(776L).value
        set(value) {
            memberAt<LongVar>(776L).value = value
        }
    var fpCanShutdown: Long
        get() = memberAt<LongVar>(784L).value
        set(value) {
            memberAt<LongVar>(784L).value = value
        }
    var fpLogJobInfoForBranchOffice: Long
        get() = memberAt<LongVar>(792L).value
        set(value) {
            memberAt<LongVar>(792L).value = value
        }
    var fpRegeneratePrintDeviceCapabilities: Long
        get() = memberAt<LongVar>(800L).value
        set(value) {
            memberAt<LongVar>(800L).value = value
        }
    var fpPrintSupportOperation: Long
        get() = memberAt<LongVar>(808L).value
        set(value) {
            memberAt<LongVar>(808L).value = value
        }
    var fpIppCreateJobOnPrinter: Long
        get() = memberAt<LongVar>(816L).value
        set(value) {
            memberAt<LongVar>(816L).value = value
        }
    var fpIppGetJobAttributes: Long
        get() = memberAt<LongVar>(824L).value
        set(value) {
            memberAt<LongVar>(824L).value = value
        }
    var fpIppSetJobAttributes: Long
        get() = memberAt<LongVar>(832L).value
        set(value) {
            memberAt<LongVar>(832L).value = value
        }
    var fpIppGetPrinterAttributes: Long
        get() = memberAt<LongVar>(840L).value
        set(value) {
            memberAt<LongVar>(840L).value = value
        }
    var fpIppSetPrinterAttributes: Long
        get() = memberAt<LongVar>(848L).value
        set(value) {
            memberAt<LongVar>(848L).value = value
        }
    var fpIppCreateJobOnPrinterWithAttributes: Long
        get() = memberAt<LongVar>(856L).value
        set(value) {
            memberAt<LongVar>(856L).value = value
        }
}

typealias PRINT_EXECUTION_CONTEXT = Int

const val PRINT_EXECUTION_CONTEXT_APPLICATION: Int = 0

const val PRINT_EXECUTION_CONTEXT_SPOOLER_SERVICE: Int = 1

const val PRINT_EXECUTION_CONTEXT_SPOOLER_ISOLATION_HOST: Int = 2

const val PRINT_EXECUTION_CONTEXT_FILTER_PIPELINE: Int = 3

const val PRINT_EXECUTION_CONTEXT_WOW64: Int = 4

class PRINT_EXECUTION_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var context: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var clientAppPID: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PRINT_FEATURE_OPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pszFeature: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pszOption: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PROPSHEETUI_GETICON_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var cxIcon: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var cyIcon: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var hIcon: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PROPSHEETUI_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Version: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reason: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var hComPropSheet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfnComPropSheet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lParamInit: Long
        get() = memberAt<LongVar>(24L).value
        set(value) {
            memberAt<LongVar>(24L).value = value
        }
    var UserData: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var Result: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

class PROPSHEETUI_INFO_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var hIcon: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var IconID: ULong
            get() = memberAt<ULongVar>(0L).value
            set(value) {
                memberAt<ULongVar>(0L).value = value
            }
    }

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Flags: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var pTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hWndParent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var hInst: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
}

class PROVIDOR_INFO_1A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDLLName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class PROVIDOR_INFO_1W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pEnvironment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pDLLName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class PROVIDOR_INFO_2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pOrder: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PROVIDOR_INFO_2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var pOrder: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class PSCRIPT5_PRIVATE_DEVMODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(116, 2)

    val wReserved: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var wSize: UShort
        get() = memberAt<UShortVar>(114L).value
        set(value) {
            memberAt<UShortVar>(114L).value = value
        }
}

class PSPINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var hComPropSheet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var hCPSUIPage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfnComPropSheet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class PUBLISHERINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwMode: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wMinoutlinePPEM: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wMaxbitmapPPEM: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

typealias PageCountType = Int

const val FinalPageCount: Int = 0

const val IntermediatePageCount: Int = 1

typealias PrintAsyncNotifyConversationStyle = Int

const val kBiDirectional: Int = 0

const val kUniDirectional: Int = 1

typealias PrintAsyncNotifyError = Int

const val CHANNEL_CLOSED_BY_SERVER: Int = 1

const val CHANNEL_CLOSED_BY_ANOTHER_LISTENER: Int = 2

const val CHANNEL_CLOSED_BY_SAME_LISTENER: Int = 3

const val CHANNEL_RELEASED_BY_LISTENER: Int = 4

const val UNIRECTIONAL_NOTIFICATION_LOST: Int = 5

const val ASYNC_NOTIFICATION_FAILURE: Int = 6

const val NO_LISTENERS: Int = 7

const val CHANNEL_ALREADY_CLOSED: Int = 8

const val CHANNEL_ALREADY_OPENED: Int = 9

const val CHANNEL_WAITING_FOR_CLIENT_NOTIFICATION: Int = 10

const val CHANNEL_NOT_OPENED: Int = 11

const val ASYNC_CALL_ALREADY_PARKED: Int = 12

const val NOT_REGISTERED: Int = 13

const val ALREADY_UNREGISTERED: Int = 14

const val ALREADY_REGISTERED: Int = 15

const val CHANNEL_ACQUIRED: Int = 16

const val ASYNC_CALL_IN_PROGRESS: Int = 17

const val MAX_NOTIFICATION_SIZE_EXCEEDED: Int = 18

const val INTERNAL_NOTIFICATION_QUEUE_IS_FULL: Int = 19

const val INVALID_NOTIFICATION_TYPE: Int = 20

const val MAX_REGISTRATION_COUNT_EXCEEDED: Int = 21

const val MAX_CHANNEL_COUNT_EXCEEDED: Int = 22

const val LOCAL_ONLY_REGISTRATION: Int = 23

const val REMOTE_ONLY_REGISTRATION: Int = 24

typealias PrintAsyncNotifyUserFilter = Int

const val kPerUser: Int = 0

const val kAllUsers: Int = 1

typealias PrintJobStatus = Int

const val PrintJobStatus_Paused: Int = 1

const val PrintJobStatus_Error: Int = 2

const val PrintJobStatus_Deleting: Int = 4

const val PrintJobStatus_Spooling: Int = 8

const val PrintJobStatus_Printing: Int = 16

const val PrintJobStatus_Offline: Int = 32

const val PrintJobStatus_PaperOut: Int = 64

const val PrintJobStatus_Printed: Int = 128

const val PrintJobStatus_Deleted: Int = 256

const val PrintJobStatus_BlockedDeviceQueue: Int = 512

const val PrintJobStatus_UserIntervention: Int = 1024

const val PrintJobStatus_Restarted: Int = 2048

const val PrintJobStatus_Complete: Int = 4096

const val PrintJobStatus_Retained: Int = 8192

class PrintNamedProperty(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var propertyName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    val propertyValue: PrintPropertyValue get() = memberAt(8L)
}

class PrintPropertiesCollection(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var numberOfProperties: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var propertiesCollection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PrintPropertyValue(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _value_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _propertyBlob_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var cbBuf: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var pBuf: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        var propertyByte: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var propertyString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var propertyInt32: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var propertyInt64: Long
            get() = memberAt<LongVar>(0L).value
            set(value) {
                memberAt<LongVar>(0L).value = value
            }
        val propertyBlob: _propertyBlob_e__Struct get() = memberAt(0L)
    }

    var ePropertyType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val value: _value_e__Union get() = memberAt(8L)
}

val PrintSchemaAsyncOperation: CValue<GUID> get() = guidOf(0x43b2f83du, 0x10f2u, 0x48abu, 0x831b55fdbdbd34a4uL)

typealias PrintSchemaConstrainedSetting = Int

const val PrintSchemaConstrainedSetting_None: Int = 0

const val PrintSchemaConstrainedSetting_PrintTicket: Int = 1

const val PrintSchemaConstrainedSetting_Admin: Int = 2

const val PrintSchemaConstrainedSetting_Device: Int = 3

typealias PrintSchemaParameterDataType = Int

const val PrintSchemaParameterDataType_Integer: Int = 0

const val PrintSchemaParameterDataType_NumericString: Int = 1

const val PrintSchemaParameterDataType_String: Int = 2

typealias PrintSchemaSelectionType = Int

const val PrintSchemaSelectionType_PickOne: Int = 0

const val PrintSchemaSelectionType_PickMany: Int = 1

val PrinterExtensionManager: CValue<GUID> get() = guidOf(0x331b60dau, 0x9e90u, 0x4dd0u, 0x9c84eac4e659b61fuL)

val PrinterQueue: CValue<GUID> get() = guidOf(0xeb54c230u, 0x798cu, 0x4c9eu, 0xb46129fad04039b1uL)

val PrinterQueueView: CValue<GUID> get() = guidOf(0xeb54c231u, 0x798cu, 0x4c9eu, 0xb46129fad04039b1uL)

class SETRESULT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var cbSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wReserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var hSetResult: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var Result: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

typealias SHIMOPTS = Int

const val PTSHIM_DEFAULT: Int = 0

const val PTSHIM_NOSNAPSHOT: Int = 1

class SHOWUIPARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var UIType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val MessageBoxParams: MESSAGEBOX_PARAMS get() = memberAt(8L)
}

class SIMULATE_CAPS_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwPageOrderFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwNumberOfCopies: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwCollate: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwNupOptions: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SPLCLIENT_INFO_1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwBuildNum: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var wProcessorArchitecture: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
}

class SPLCLIENT_INFO_2_W2K(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var hSplPrinter: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class SPLCLIENT_INFO_2_WINXP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var hSplPrinter: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class SPLCLIENT_INFO_3_VISTA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwBuildNum: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wProcessorArchitecture: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var hSplPrinter: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
}

class SPLCLIENT_INFO_INTERNAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var pMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pUserName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwBuildNum: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var wProcessorArchitecture: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var hSplPrinter: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var dwProcessId: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwSessionId: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
}

class TRANSDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    class _uCode_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var sCode: Short
            get() = memberAt<ShortVar>(0L).value
            set(value) {
                memberAt<ShortVar>(0L).value = value
            }
        var ubCode: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val ubPairs: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    var ubCodePageID: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var ubType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val uCode: _uCode_e__Union get() = memberAt(2L)
}

class UFF_FILEHEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var dwSignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var nFonts: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var nGlyphSets: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var nVarData: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var offFontDir: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(32L)
}

class UFF_FONTDIRECTORY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var dwSignature: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wSize: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var wFontID: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var sGlyphID: Short
        get() = memberAt<ShortVar>(8L).value
        set(value) {
            memberAt<ShortVar>(8L).value = value
        }
    var wFlags: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var dwInstallerSig: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var offFontName: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var offCartridgeName: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var offFontData: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var offGlyphData: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var offVarData: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

typealias UI_TYPE = Int

const val kMessageBox: Int = 0

class UNIDRVINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var flGenFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var wType: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var fCaps: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var wXRes: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var wYRes: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var sYAdjust: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
    var sYMoved: Short
        get() = memberAt<ShortVar>(18L).value
        set(value) {
            memberAt<ShortVar>(18L).value = value
        }
    var wPrivateData: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var sShift: Short
        get() = memberAt<ShortVar>(22L).value
        set(value) {
            memberAt<ShortVar>(22L).value = value
        }
    val SelectFont: INVOC get() = memberAt(24L)
    val UnSelectFont: INVOC get() = memberAt(32L)
    val wReserved: CPointer<UShortVar> get() = arrayMemberAt(40L)
}

class UNIDRV_PRIVATE_DEVMODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    val wReserved: CPointer<UShortVar> get() = arrayMemberAt(0L)
    var wSize: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
}

class UNIFM_HDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ulDefaultCodepage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lGlyphSetDataRCID: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var loUnidrvInfo: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var loIFIMetrics: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var loExtTextMetric: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var loWidthTable: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var loKernPair: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(36L)
}

class UNI_CODEPAGEINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwCodePage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val SelectSymbolSet: INVOC get() = memberAt(4L)
    val UnSelectSymbolSet: INVOC get() = memberAt(12L)
}

class UNI_GLYPHSETDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lPredefinedID: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var dwGlyphCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwRunCount: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var loRunOffset: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var dwCodePageCount: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var loCodePageOffset: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var loMapTableOffset: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(40L)
}

class USERDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwItemID: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var pKeyWordName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    val dwReserved: CPointer<UIntVar> get() = arrayMemberAt(24L)
}

class WIDTHRUN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var wStartGlyph: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wGlyphCount: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var loCharWidthOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class WIDTHTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwRunNum: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val WidthRun: CPointer<WIDTHRUN> get() = arrayMemberAt(8L)
}

typealias XPSRAS_BACKGROUND_COLOR = Int

const val XPSRAS_BACKGROUND_COLOR_TRANSPARENT: Int = 0

const val XPSRAS_BACKGROUND_COLOR_OPAQUE: Int = 1

typealias XPSRAS_PIXEL_FORMAT = Int

const val XPSRAS_PIXEL_FORMAT_32BPP_PBGRA_UINT_SRGB: Int = 1

const val XPSRAS_PIXEL_FORMAT_64BPP_PRGBA_HALF_SCRGB: Int = 2

const val XPSRAS_PIXEL_FORMAT_128BPP_PRGBA_FLOAT_SCRGB: Int = 3

typealias XPSRAS_RENDERING_MODE = Int

const val XPSRAS_RENDERING_MODE_ANTIALIASED: Int = 0

const val XPSRAS_RENDERING_MODE_ALIASED: Int = 1

class _SPLCLIENT_INFO_2_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var hSplPrinter: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

