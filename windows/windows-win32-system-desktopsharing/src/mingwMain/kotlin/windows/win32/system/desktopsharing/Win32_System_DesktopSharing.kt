@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.desktopsharing

import kotlinx.cinterop.*
import windows.runtime.*

typealias ATTENDEE_DISCONNECT_REASON = Int

const val ATTENDEE_DISCONNECT_REASON_MIN: Int = 0

const val ATTENDEE_DISCONNECT_REASON_APP: Int = 0

const val ATTENDEE_DISCONNECT_REASON_ERR: Int = 1

const val ATTENDEE_DISCONNECT_REASON_CLI: Int = 2

const val ATTENDEE_DISCONNECT_REASON_MAX: Int = 2

const val DISPID_RDPSRAPI_METHOD_OPEN: UInt = 0x64u

const val DISPID_RDPSRAPI_METHOD_CLOSE: UInt = 0x65u

const val DISPID_RDPSRAPI_METHOD_SETSHAREDRECT: UInt = 0x66u

const val DISPID_RDPSRAPI_METHOD_GETSHAREDRECT: UInt = 0x67u

const val DISPID_RDPSRAPI_METHOD_VIEWERCONNECT: UInt = 0x68u

const val DISPID_RDPSRAPI_METHOD_VIEWERDISCONNECT: UInt = 0x69u

const val DISPID_RDPSRAPI_METHOD_TERMINATE_CONNECTION: UInt = 0x6au

const val DISPID_RDPSRAPI_METHOD_CREATE_INVITATION: UInt = 0x6bu

const val DISPID_RDPSRAPI_METHOD_REQUEST_CONTROL: UInt = 0x6cu

const val DISPID_RDPSRAPI_METHOD_VIRTUAL_CHANNEL_CREATE: UInt = 0x6du

const val DISPID_RDPSRAPI_METHOD_VIRTUAL_CHANNEL_SEND_DATA: UInt = 0x6eu

const val DISPID_RDPSRAPI_METHOD_VIRTUAL_CHANNEL_SET_ACCESS: UInt = 0x6fu

const val DISPID_RDPSRAPI_METHOD_PAUSE: UInt = 0x70u

const val DISPID_RDPSRAPI_METHOD_RESUME: UInt = 0x71u

const val DISPID_RDPSRAPI_METHOD_SHOW_WINDOW: UInt = 0x72u

const val DISPID_RDPSRAPI_METHOD_REQUEST_COLOR_DEPTH_CHANGE: UInt = 0x73u

const val DISPID_RDPSRAPI_METHOD_STARTREVCONNECTLISTENER: UInt = 0x74u

const val DISPID_RDPSRAPI_METHOD_CONNECTTOCLIENT: UInt = 0x75u

const val DISPID_RDPSRAPI_METHOD_SET_RENDERING_SURFACE: UInt = 0x76u

const val DISPID_RDPSRAPI_METHOD_SEND_MOUSE_BUTTON_EVENT: UInt = 0x77u

const val DISPID_RDPSRAPI_METHOD_SEND_MOUSE_MOVE_EVENT: UInt = 0x78u

const val DISPID_RDPSRAPI_METHOD_SEND_MOUSE_WHEEL_EVENT: UInt = 0x79u

const val DISPID_RDPSRAPI_METHOD_SEND_KEYBOARD_EVENT: UInt = 0x7au

const val DISPID_RDPSRAPI_METHOD_SEND_SYNC_EVENT: UInt = 0x7bu

const val DISPID_RDPSRAPI_METHOD_BEGIN_TOUCH_FRAME: UInt = 0x7cu

const val DISPID_RDPSRAPI_METHOD_ADD_TOUCH_INPUT: UInt = 0x7du

const val DISPID_RDPSRAPI_METHOD_END_TOUCH_FRAME: UInt = 0x7eu

const val DISPID_RDPSRAPI_METHOD_CONNECTUSINGTRANSPORTSTREAM: UInt = 0x7fu

const val DISPID_RDPSRAPI_METHOD_SENDCONTROLLEVELCHANGERESPONSE: UInt = 0x94u

const val DISPID_RDPSRAPI_METHOD_GETFRAMEBUFFERBITS: UInt = 0x95u

const val DISPID_RDPSRAPI_PROP_DISPIDVALUE: UInt = 0xc8u

const val DISPID_RDPSRAPI_PROP_ID: UInt = 0xc9u

const val DISPID_RDPSRAPI_PROP_SESSION_PROPERTIES: UInt = 0xcau

const val DISPID_RDPSRAPI_PROP_ATTENDEES: UInt = 0xcbu

const val DISPID_RDPSRAPI_PROP_INVITATIONS: UInt = 0xccu

const val DISPID_RDPSRAPI_PROP_INVITATION: UInt = 0xcdu

const val DISPID_RDPSRAPI_PROP_CHANNELMANAGER: UInt = 0xceu

const val DISPID_RDPSRAPI_PROP_VIRTUAL_CHANNEL_GETNAME: UInt = 0xcfu

const val DISPID_RDPSRAPI_PROP_VIRTUAL_CHANNEL_GETFLAGS: UInt = 0xd0u

const val DISPID_RDPSRAPI_PROP_VIRTUAL_CHANNEL_GETPRIORITY: UInt = 0xd1u

const val DISPID_RDPSRAPI_PROP_WINDOWID: UInt = 0xd2u

const val DISPID_RDPSRAPI_PROP_APPLICATION: UInt = 0xd3u

const val DISPID_RDPSRAPI_PROP_WINDOWSHARED: UInt = 0xd4u

const val DISPID_RDPSRAPI_PROP_WINDOWNAME: UInt = 0xd5u

const val DISPID_RDPSRAPI_PROP_APPNAME: UInt = 0xd6u

const val DISPID_RDPSRAPI_PROP_APPLICATION_FILTER: UInt = 0xd7u

const val DISPID_RDPSRAPI_PROP_WINDOW_LIST: UInt = 0xd8u

const val DISPID_RDPSRAPI_PROP_APPLICATION_LIST: UInt = 0xd9u

const val DISPID_RDPSRAPI_PROP_APPFILTER_ENABLED: UInt = 0xdau

const val DISPID_RDPSRAPI_PROP_APPFILTERENABLED: UInt = 0xdbu

const val DISPID_RDPSRAPI_PROP_SHARED: UInt = 0xdcu

const val DISPID_RDPSRAPI_PROP_INVITATIONITEM: UInt = 0xddu

const val DISPID_RDPSRAPI_PROP_DBG_CLX_CMDLINE: UInt = 0xdeu

const val DISPID_RDPSRAPI_PROP_APPFLAGS: UInt = 0xdfu

const val DISPID_RDPSRAPI_PROP_WNDFLAGS: UInt = 0xe0u

const val DISPID_RDPSRAPI_PROP_PROTOCOL_TYPE: UInt = 0xe1u

const val DISPID_RDPSRAPI_PROP_LOCAL_PORT: UInt = 0xe2u

const val DISPID_RDPSRAPI_PROP_LOCAL_IP: UInt = 0xe3u

const val DISPID_RDPSRAPI_PROP_PEER_PORT: UInt = 0xe4u

const val DISPID_RDPSRAPI_PROP_PEER_IP: UInt = 0xe5u

const val DISPID_RDPSRAPI_PROP_ATTENDEE_FLAGS: UInt = 0xe6u

const val DISPID_RDPSRAPI_PROP_CONINFO: UInt = 0xe7u

const val DISPID_RDPSRAPI_PROP_CONNECTION_STRING: UInt = 0xe8u

const val DISPID_RDPSRAPI_PROP_GROUP_NAME: UInt = 0xe9u

const val DISPID_RDPSRAPI_PROP_PASSWORD: UInt = 0xeau

const val DISPID_RDPSRAPI_PROP_ATTENDEELIMIT: UInt = 0xebu

const val DISPID_RDPSRAPI_PROP_REVOKED: UInt = 0xecu

const val DISPID_RDPSRAPI_PROP_DISCONNECTED_STRING: UInt = 0xedu

const val DISPID_RDPSRAPI_PROP_USESMARTSIZING: UInt = 0xeeu

const val DISPID_RDPSRAPI_PROP_SESSION_COLORDEPTH: UInt = 0xefu

const val DISPID_RDPSRAPI_PROP_REASON: UInt = 0xf0u

const val DISPID_RDPSRAPI_PROP_CODE: UInt = 0xf1u

const val DISPID_RDPSRAPI_PROP_CTRL_LEVEL: UInt = 0xf2u

const val DISPID_RDPSRAPI_PROP_REMOTENAME: UInt = 0xf3u

const val DISPID_RDPSRAPI_PROP_COUNT: UInt = 0xf4u

const val DISPID_RDPSRAPI_PROP_FRAMEBUFFER_HEIGHT: UInt = 0xfbu

const val DISPID_RDPSRAPI_PROP_FRAMEBUFFER_WIDTH: UInt = 0xfcu

const val DISPID_RDPSRAPI_PROP_FRAMEBUFFER_BPP: UInt = 0xfdu

const val DISPID_RDPSRAPI_PROP_FRAMEBUFFER: UInt = 0xfeu

const val DISPID_RDPSRAPI_EVENT_ON_ATTENDEE_CONNECTED: UInt = 0x12du

const val DISPID_RDPSRAPI_EVENT_ON_ATTENDEE_DISCONNECTED: UInt = 0x12eu

const val DISPID_RDPSRAPI_EVENT_ON_ATTENDEE_UPDATE: UInt = 0x12fu

const val DISPID_RDPSRAPI_EVENT_ON_ERROR: UInt = 0x130u

const val DISPID_RDPSRAPI_EVENT_ON_VIEWER_CONNECTED: UInt = 0x131u

const val DISPID_RDPSRAPI_EVENT_ON_VIEWER_DISCONNECTED: UInt = 0x132u

const val DISPID_RDPSRAPI_EVENT_ON_VIEWER_AUTHENTICATED: UInt = 0x133u

const val DISPID_RDPSRAPI_EVENT_ON_VIEWER_CONNECTFAILED: UInt = 0x134u

const val DISPID_RDPSRAPI_EVENT_ON_CTRLLEVEL_CHANGE_REQUEST: UInt = 0x135u

const val DISPID_RDPSRAPI_EVENT_ON_GRAPHICS_STREAM_PAUSED: UInt = 0x136u

const val DISPID_RDPSRAPI_EVENT_ON_GRAPHICS_STREAM_RESUMED: UInt = 0x137u

const val DISPID_RDPSRAPI_EVENT_ON_VIRTUAL_CHANNEL_JOIN: UInt = 0x138u

const val DISPID_RDPSRAPI_EVENT_ON_VIRTUAL_CHANNEL_LEAVE: UInt = 0x139u

const val DISPID_RDPSRAPI_EVENT_ON_VIRTUAL_CHANNEL_DATARECEIVED: UInt = 0x13au

const val DISPID_RDPSRAPI_EVENT_ON_VIRTUAL_CHANNEL_SENDCOMPLETED: UInt = 0x13bu

const val DISPID_RDPSRAPI_EVENT_ON_APPLICATION_OPEN: UInt = 0x13cu

const val DISPID_RDPSRAPI_EVENT_ON_APPLICATION_CLOSE: UInt = 0x13du

const val DISPID_RDPSRAPI_EVENT_ON_APPLICATION_UPDATE: UInt = 0x13eu

const val DISPID_RDPSRAPI_EVENT_ON_WINDOW_OPEN: UInt = 0x13fu

const val DISPID_RDPSRAPI_EVENT_ON_WINDOW_CLOSE: UInt = 0x140u

const val DISPID_RDPSRAPI_EVENT_ON_WINDOW_UPDATE: UInt = 0x141u

const val DISPID_RDPSRAPI_EVENT_ON_APPFILTER_UPDATE: UInt = 0x142u

const val DISPID_RDPSRAPI_EVENT_ON_SHARED_RECT_CHANGED: UInt = 0x143u

const val DISPID_RDPSRAPI_EVENT_ON_FOCUSRELEASED: UInt = 0x144u

const val DISPID_RDPSRAPI_EVENT_ON_SHARED_DESKTOP_SETTINGS_CHANGED: UInt = 0x145u

const val DISPID_RDPSRAPI_EVENT_ON_CTRLLEVEL_CHANGE_RESPONSE: UInt = 0x152u

const val DISPID_RDPAPI_EVENT_ON_BOUNDING_RECT_CHANGED: UInt = 0x154u

const val DISPID_RDPSRAPI_METHOD_STREAM_ALLOCBUFFER: UInt = 0x1a5u

const val DISPID_RDPSRAPI_METHOD_STREAM_FREEBUFFER: UInt = 0x1a6u

const val DISPID_RDPSRAPI_METHOD_STREAMSENDDATA: UInt = 0x1a7u

const val DISPID_RDPSRAPI_METHOD_STREAMREADDATA: UInt = 0x1a8u

const val DISPID_RDPSRAPI_METHOD_STREAMOPEN: UInt = 0x1a9u

const val DISPID_RDPSRAPI_METHOD_STREAMCLOSE: UInt = 0x1aau

const val DISPID_RDPSRAPI_PROP_STREAMBUFFER_STORAGE: UInt = 0x22bu

const val DISPID_RDPSRAPI_PROP_STREAMBUFFER_PAYLOADSIZE: UInt = 0x22eu

const val DISPID_RDPSRAPI_PROP_STREAMBUFFER_PAYLOADOFFSET: UInt = 0x22fu

const val DISPID_RDPSRAPI_PROP_STREAMBUFFER_CONTEXT: UInt = 0x230u

const val DISPID_RDPSRAPI_PROP_STREAMBUFFER_FLAGS: UInt = 0x231u

const val DISPID_RDPSRAPI_PROP_STREAMBUFFER_STORESIZE: UInt = 0x232u

const val DISPID_RDPSRAPI_EVENT_ON_STREAM_SENDCOMPLETED: UInt = 0x278u

const val DISPID_RDPSRAPI_EVENT_ON_STREAM_DATARECEIVED: UInt = 0x279u

const val DISPID_RDPSRAPI_EVENT_ON_STREAM_CLOSED: UInt = 0x27au

const val DISPID_RDPSRAPI_EVENT_VIEW_MOUSE_BUTTON_RECEIVED: UInt = 0x2bcu

const val DISPID_RDPSRAPI_EVENT_VIEW_MOUSE_MOVE_RECEIVED: UInt = 0x2bdu

const val DISPID_RDPSRAPI_EVENT_VIEW_MOUSE_WHEEL_RECEIVED: UInt = 0x2beu

typealias CHANNEL_ACCESS_ENUM = Int

const val CHANNEL_ACCESS_ENUM_NONE: Int = 0

const val CHANNEL_ACCESS_ENUM_SENDRECEIVE: Int = 1

typealias CHANNEL_FLAGS = Int

const val CHANNEL_FLAGS_LEGACY: Int = 1

const val CHANNEL_FLAGS_UNCOMPRESSED: Int = 2

const val CHANNEL_FLAGS_DYNAMIC: Int = 4

typealias CHANNEL_PRIORITY = Int

const val CHANNEL_PRIORITY_LO: Int = 0

const val CHANNEL_PRIORITY_MED: Int = 1

const val CHANNEL_PRIORITY_HI: Int = 2

typealias CTRL_LEVEL = Int

const val CTRL_LEVEL_MIN: Int = 0

const val CTRL_LEVEL_INVALID: Int = 0

const val CTRL_LEVEL_NONE: Int = 1

const val CTRL_LEVEL_VIEW: Int = 2

const val CTRL_LEVEL_INTERACTIVE: Int = 3

const val CTRL_LEVEL_REQCTRL_VIEW: Int = 4

const val CTRL_LEVEL_REQCTRL_INTERACTIVE: Int = 5

const val CTRL_LEVEL_MAX: Int = 5

private fun abiIRDPSRAPIApplication_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIApplication_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIApplication_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIApplication_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRDPSRAPIApplication_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIApplication_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRDPSRAPIApplication(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Windows(pWindowList: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIApplication_7(ptr, pWindowList))
    fun get_Windows(pWindowList: CValuesRef<*>?): Int = memScoped { get_Windows(pWindowList?.getPointer(this)) }
    fun get_Id(pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIApplication_8(ptr, pRetVal))
    fun get_Id(pRetVal: CValuesRef<*>?): Int = memScoped { get_Id(pRetVal?.getPointer(this)) }
    fun get_Shared(pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIApplication_9(ptr, pRetVal))
    fun get_Shared(pRetVal: CValuesRef<*>?): Int = memScoped { get_Shared(pRetVal?.getPointer(this)) }
    fun put_Shared(NewVal: Short): Int = checkHresult(abiIRDPSRAPIApplication_10(ptr, NewVal))
    fun get_Name(pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIApplication_11(ptr, pRetVal))
    fun get_Name(pRetVal: CValuesRef<*>?): Int = memScoped { get_Name(pRetVal?.getPointer(this)) }
    fun get_Flags(pdwFlags: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIApplication_12(ptr, pdwFlags))
    fun get_Flags(pdwFlags: CValuesRef<*>?): Int = memScoped { get_Flags(pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41e7a09du, 0xeb7au, 0x436eu, 0x935d780ca2628324uL)
    }
}

interface IRDPSRAPIApplicationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Windows(pWindowList: COpaquePointer?): Int
    fun get_Id(pRetVal: COpaquePointer?): Int
    fun get_Shared(pRetVal: COpaquePointer?): Int
    fun put_Shared(NewVal: Short): Int
    fun get_Name(pRetVal: COpaquePointer?): Int
    fun get_Flags(pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41e7a09du, 0xeb7au, 0x436eu, 0x935d780ca2628324uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x41e7a09du, 0xeb7au, 0x436eu, 0x935d780ca2628324uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationImpl).get_Windows(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationImpl).get_Shared(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRDPSRAPIApplicationImpl).put_Shared(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationImpl).get_Flags(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIApplicationFilter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIApplicationFilter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIApplicationFilter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIApplicationFilter_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IRDPSRAPIApplicationFilter(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Applications(pApplications: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIApplicationFilter_7(ptr, pApplications))
    fun get_Applications(pApplications: CValuesRef<*>?): Int = memScoped { get_Applications(pApplications?.getPointer(this)) }
    fun get_Windows(pWindows: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIApplicationFilter_8(ptr, pWindows))
    fun get_Windows(pWindows: CValuesRef<*>?): Int = memScoped { get_Windows(pWindows?.getPointer(this)) }
    fun get_Enabled(pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIApplicationFilter_9(ptr, pRetVal))
    fun get_Enabled(pRetVal: CValuesRef<*>?): Int = memScoped { get_Enabled(pRetVal?.getPointer(this)) }
    fun put_Enabled(NewVal: Short): Int = checkHresult(abiIRDPSRAPIApplicationFilter_10(ptr, NewVal))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd20f10cau, 0x6637u, 0x4f06u, 0xb1d5277ea7e5160duL)
    }
}

interface IRDPSRAPIApplicationFilterImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Applications(pApplications: COpaquePointer?): Int
    fun get_Windows(pWindows: COpaquePointer?): Int
    fun get_Enabled(pRetVal: COpaquePointer?): Int
    fun put_Enabled(NewVal: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd20f10cau, 0x6637u, 0x4f06u, 0xb1d5277ea7e5160duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd20f10cau, 0x6637u, 0x4f06u, 0xb1d5277ea7e5160duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationFilterImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationFilterImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationFilterImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationFilterImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationFilterImpl).get_Applications(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationFilterImpl).get_Windows(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationFilterImpl).get_Enabled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRDPSRAPIApplicationFilterImpl).put_Enabled(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIApplicationList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIApplicationList_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IRDPSRAPIApplicationList(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIApplicationList_7(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Item(item: Int, pApplication: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIApplicationList_8(ptr, item, pApplication))
    fun get_Item(item: Int, pApplication: CValuesRef<*>?): Int = memScoped { get_Item(item, pApplication?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4b4aeb3u, 0x22dcu, 0x4837u, 0xb3b642ea2517849auL)
    }
}

interface IRDPSRAPIApplicationListImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Item(item: Int, pApplication: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4b4aeb3u, 0x22dcu, 0x4837u, 0xb3b642ea2517849auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd4b4aeb3u, 0x22dcu, 0x4837u, 0xb3b642ea2517849auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationListImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationListImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationListImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationListImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationListImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIApplicationListImpl).get_Item(a0, a1) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIAttendee_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIAttendee_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIAttendee_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIAttendee_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRDPSRAPIAttendee_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIAttendee_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRDPSRAPIAttendee_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIAttendee_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRDPSRAPIAttendee(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(pId: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendee_7(ptr, pId))
    fun get_Id(pId: CValuesRef<*>?): Int = memScoped { get_Id(pId?.getPointer(this)) }
    fun get_RemoteName(pVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendee_8(ptr, pVal))
    fun get_RemoteName(pVal: CValuesRef<*>?): Int = memScoped { get_RemoteName(pVal?.getPointer(this)) }
    fun get_ControlLevel(pVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendee_9(ptr, pVal))
    fun get_ControlLevel(pVal: CValuesRef<*>?): Int = memScoped { get_ControlLevel(pVal?.getPointer(this)) }
    fun put_ControlLevel(pNewVal: Int): Int = checkHresult(abiIRDPSRAPIAttendee_10(ptr, pNewVal))
    fun get_Invitation(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendee_11(ptr, ppVal))
    fun get_Invitation(ppVal: CValuesRef<*>?): Int = memScoped { get_Invitation(ppVal?.getPointer(this)) }
    fun TerminateConnection(): Int = checkHresult(abiIRDPSRAPIAttendee_12(ptr))
    fun get_Flags(plFlags: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendee_13(ptr, plFlags))
    fun get_Flags(plFlags: CValuesRef<*>?): Int = memScoped { get_Flags(plFlags?.getPointer(this)) }
    fun get_ConnectivityInfo(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendee_14(ptr, ppVal))
    fun get_ConnectivityInfo(ppVal: CValuesRef<*>?): Int = memScoped { get_ConnectivityInfo(ppVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec0671b3u, 0x1b78u, 0x4b80u, 0xa4649132247543e3uL)
    }
}

interface IRDPSRAPIAttendeeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(pId: COpaquePointer?): Int
    fun get_RemoteName(pVal: COpaquePointer?): Int
    fun get_ControlLevel(pVal: COpaquePointer?): Int
    fun put_ControlLevel(pNewVal: Int): Int
    fun get_Invitation(ppVal: COpaquePointer?): Int
    fun TerminateConnection(): Int
    fun get_Flags(plFlags: COpaquePointer?): Int
    fun get_ConnectivityInfo(ppVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec0671b3u, 0x1b78u, 0x4b80u, 0xa4649132247543e3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xec0671b3u, 0x1b78u, 0x4b80u, 0xa4649132247543e3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).get_RemoteName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).get_ControlLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).put_ControlLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).get_Invitation(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).TerminateConnection() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).get_Flags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeImpl).get_ConnectivityInfo(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIAttendeeDisconnectInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIAttendeeDisconnectInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIAttendeeDisconnectInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRDPSRAPIAttendeeDisconnectInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Attendee(retval: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendeeDisconnectInfo_7(ptr, retval))
    fun get_Attendee(retval: CValuesRef<*>?): Int = memScoped { get_Attendee(retval?.getPointer(this)) }
    fun get_Reason(pReason: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendeeDisconnectInfo_8(ptr, pReason))
    fun get_Reason(pReason: CValuesRef<*>?): Int = memScoped { get_Reason(pReason?.getPointer(this)) }
    fun get_Code(pVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendeeDisconnectInfo_9(ptr, pVal))
    fun get_Code(pVal: CValuesRef<*>?): Int = memScoped { get_Code(pVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc187689fu, 0x447cu, 0x44a1u, 0x9c14fffbb3b7ec17uL)
    }
}

interface IRDPSRAPIAttendeeDisconnectInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Attendee(retval: COpaquePointer?): Int
    fun get_Reason(pReason: COpaquePointer?): Int
    fun get_Code(pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc187689fu, 0x447cu, 0x44a1u, 0x9c14fffbb3b7ec17uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc187689fu, 0x447cu, 0x44a1u, 0x9c14fffbb3b7ec17uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeDisconnectInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeDisconnectInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeDisconnectInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeDisconnectInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeDisconnectInfoImpl).get_Attendee(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeDisconnectInfoImpl).get_Reason(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeDisconnectInfoImpl).get_Code(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIAttendeeManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIAttendeeManager_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IRDPSRAPIAttendeeManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendeeManager_7(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Item(id: Int, ppItem: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAttendeeManager_8(ptr, id, ppItem))
    fun get_Item(id: Int, ppItem: CValuesRef<*>?): Int = memScoped { get_Item(id, ppItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba3a37e8u, 0x33dau, 0x4749u, 0x8da007fa34da7944uL)
    }
}

interface IRDPSRAPIAttendeeManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Item(id: Int, ppItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba3a37e8u, 0x33dau, 0x4749u, 0x8da007fa34da7944uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xba3a37e8u, 0x33dau, 0x4749u, 0x8da007fa34da7944uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeManagerImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAttendeeManagerImpl).get_Item(a0, a1) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIAudioStream_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIAudioStream_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRDPSRAPIAudioStream_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRDPSRAPIAudioStream_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRDPSRAPIAudioStream_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRDPSRAPIAudioStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pnPeriodInHundredNsIntervals: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAudioStream_3(ptr, pnPeriodInHundredNsIntervals))
    fun Initialize(pnPeriodInHundredNsIntervals: CValuesRef<*>?): Int = memScoped { Initialize(pnPeriodInHundredNsIntervals?.getPointer(this)) }
    fun Start(): Int = checkHresult(abiIRDPSRAPIAudioStream_4(ptr))
    fun Stop(): Int = checkHresult(abiIRDPSRAPIAudioStream_5(ptr))
    fun GetBuffer(ppbData: CPointer<*>?, pcbData: CPointer<*>?, pTimestamp: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIAudioStream_6(ptr, ppbData, pcbData, pTimestamp))
    fun GetBuffer(ppbData: CValuesRef<*>?, pcbData: CValuesRef<*>?, pTimestamp: CValuesRef<*>?): Int = memScoped { GetBuffer(ppbData?.getPointer(this), pcbData?.getPointer(this), pTimestamp?.getPointer(this)) }
    fun FreeBuffer(): Int = checkHresult(abiIRDPSRAPIAudioStream_7(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3e30ef9u, 0x89c6u, 0x4541u, 0xba3b19336ac6d31cuL)
    }
}

interface IRDPSRAPIAudioStreamImpl {
    fun Initialize(pnPeriodInHundredNsIntervals: COpaquePointer?): Int
    fun Start(): Int
    fun Stop(): Int
    fun GetBuffer(ppbData: COpaquePointer?, pcbData: COpaquePointer?, pTimestamp: COpaquePointer?): Int
    fun FreeBuffer(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3e30ef9u, 0x89c6u, 0x4541u, 0xba3b19336ac6d31cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe3e30ef9u, 0x89c6u, 0x4541u, 0xba3b19336ac6d31cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAudioStreamImpl).Initialize(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAudioStreamImpl).Start() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAudioStreamImpl).Stop() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAudioStreamImpl).GetBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIAudioStreamImpl).FreeBuffer() } },
            ))
        }
    }
}

private fun abiIRDPSRAPIClipboardUseEvents_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IRDPSRAPIClipboardUseEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnPasteFromClipboard(clipboardFormat: UInt, pAttendee: CPointer<*>?, pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIClipboardUseEvents_3(ptr, clipboardFormat, pAttendee, pRetVal))
    fun OnPasteFromClipboard(clipboardFormat: UInt, pAttendee: CValuesRef<*>?, pRetVal: CValuesRef<*>?): Int = memScoped { OnPasteFromClipboard(clipboardFormat, pAttendee?.getPointer(this), pRetVal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd559f59au, 0x7a27u, 0x4138u, 0x8763247ce5f659a8uL)
    }
}

interface IRDPSRAPIClipboardUseEventsImpl {
    fun OnPasteFromClipboard(clipboardFormat: UInt, pAttendee: COpaquePointer?, pRetVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd559f59au, 0x7a27u, 0x4138u, 0x8763247ce5f659a8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd559f59au, 0x7a27u, 0x4138u, 0x8763247ce5f659a8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIClipboardUseEventsImpl).OnPasteFromClipboard(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIDebug_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIDebug_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRDPSRAPIDebug(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun put_CLXCmdLine(CLXCmdLine: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIDebug_3(ptr, CLXCmdLine))
    fun put_CLXCmdLine(CLXCmdLine: CValuesRef<*>?): Int = memScoped { put_CLXCmdLine(CLXCmdLine?.getPointer(this)) }
    fun get_CLXCmdLine(pCLXCmdLine: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIDebug_4(ptr, pCLXCmdLine))
    fun get_CLXCmdLine(pCLXCmdLine: CValuesRef<*>?): Int = memScoped { get_CLXCmdLine(pCLXCmdLine?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa1e42b5u, 0x496du, 0x4ca4u, 0xa690348dcb2ec4aduL)
    }
}

interface IRDPSRAPIDebugImpl {
    fun put_CLXCmdLine(CLXCmdLine: COpaquePointer?): Int
    fun get_CLXCmdLine(pCLXCmdLine: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa1e42b5u, 0x496du, 0x4ca4u, 0xa690348dcb2ec4aduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa1e42b5u, 0x496du, 0x4ca4u, 0xa690348dcb2ec4aduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIDebugImpl).put_CLXCmdLine(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIDebugImpl).get_CLXCmdLine(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIFrameBuffer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIFrameBuffer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIFrameBuffer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIFrameBuffer_10(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, a2, a3, address(a4))

open class IRDPSRAPIFrameBuffer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Width(plWidth: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIFrameBuffer_7(ptr, plWidth))
    fun get_Width(plWidth: CValuesRef<*>?): Int = memScoped { get_Width(plWidth?.getPointer(this)) }
    fun get_Height(plHeight: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIFrameBuffer_8(ptr, plHeight))
    fun get_Height(plHeight: CValuesRef<*>?): Int = memScoped { get_Height(plHeight?.getPointer(this)) }
    fun get_Bpp(plBpp: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIFrameBuffer_9(ptr, plBpp))
    fun get_Bpp(plBpp: CValuesRef<*>?): Int = memScoped { get_Bpp(plBpp?.getPointer(this)) }
    fun GetFrameBufferBits(x: Int, y: Int, Width: Int, Heigth: Int, ppBits: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIFrameBuffer_10(ptr, x, y, Width, Heigth, ppBits))
    fun GetFrameBufferBits(x: Int, y: Int, Width: Int, Heigth: Int, ppBits: CValuesRef<*>?): Int = memScoped { GetFrameBufferBits(x, y, Width, Heigth, ppBits?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d67e7d2u, 0xb27bu, 0x448eu, 0x81b3c6110ed8b4beuL)
    }
}

interface IRDPSRAPIFrameBufferImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Width(plWidth: COpaquePointer?): Int
    fun get_Height(plHeight: COpaquePointer?): Int
    fun get_Bpp(plBpp: COpaquePointer?): Int
    fun GetFrameBufferBits(x: Int, y: Int, Width: Int, Heigth: Int, ppBits: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d67e7d2u, 0xb27bu, 0x448eu, 0x81b3c6110ed8b4beuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3d67e7d2u, 0xb27bu, 0x448eu, 0x81b3c6110ed8b4beuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIFrameBufferImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIFrameBufferImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIFrameBufferImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIFrameBufferImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIFrameBufferImpl).get_Width(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIFrameBufferImpl).get_Height(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIFrameBufferImpl).get_Bpp(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIFrameBufferImpl).GetFrameBufferBits(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIInvitation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIInvitation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIInvitation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIInvitation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIInvitation_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRDPSRAPIInvitation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIInvitation_13(self: COpaquePointer?, a0: Short): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IRDPSRAPIInvitation(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_ConnectionString(pbstrVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIInvitation_7(ptr, pbstrVal))
    fun get_ConnectionString(pbstrVal: CValuesRef<*>?): Int = memScoped { get_ConnectionString(pbstrVal?.getPointer(this)) }
    fun get_GroupName(pbstrVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIInvitation_8(ptr, pbstrVal))
    fun get_GroupName(pbstrVal: CValuesRef<*>?): Int = memScoped { get_GroupName(pbstrVal?.getPointer(this)) }
    fun get_Password(pbstrVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIInvitation_9(ptr, pbstrVal))
    fun get_Password(pbstrVal: CValuesRef<*>?): Int = memScoped { get_Password(pbstrVal?.getPointer(this)) }
    fun get_AttendeeLimit(pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIInvitation_10(ptr, pRetVal))
    fun get_AttendeeLimit(pRetVal: CValuesRef<*>?): Int = memScoped { get_AttendeeLimit(pRetVal?.getPointer(this)) }
    fun put_AttendeeLimit(NewVal: Int): Int = checkHresult(abiIRDPSRAPIInvitation_11(ptr, NewVal))
    fun get_Revoked(pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIInvitation_12(ptr, pRetVal))
    fun get_Revoked(pRetVal: CValuesRef<*>?): Int = memScoped { get_Revoked(pRetVal?.getPointer(this)) }
    fun put_Revoked(NewVal: Short): Int = checkHresult(abiIRDPSRAPIInvitation_13(ptr, NewVal))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fac1d43u, 0xfc51u, 0x45bbu, 0xb1b42b53aa562fa3uL)
    }
}

interface IRDPSRAPIInvitationImpl : windows.win32.system.com.IDispatchImpl {
    fun get_ConnectionString(pbstrVal: COpaquePointer?): Int
    fun get_GroupName(pbstrVal: COpaquePointer?): Int
    fun get_Password(pbstrVal: COpaquePointer?): Int
    fun get_AttendeeLimit(pRetVal: COpaquePointer?): Int
    fun put_AttendeeLimit(NewVal: Int): Int
    fun get_Revoked(pRetVal: COpaquePointer?): Int
    fun put_Revoked(NewVal: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4fac1d43u, 0xfc51u, 0x45bbu, 0xb1b42b53aa562fa3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4fac1d43u, 0xfc51u, 0x45bbu, 0xb1b42b53aa562fa3uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationImpl).get_ConnectionString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationImpl).get_GroupName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationImpl).get_Password(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationImpl).get_AttendeeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRDPSRAPIInvitationImpl).put_AttendeeLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationImpl).get_Revoked(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRDPSRAPIInvitationImpl).put_Revoked(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIInvitationManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIInvitationManager_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIRDPSRAPIInvitationManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIInvitationManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

open class IRDPSRAPIInvitationManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIInvitationManager_7(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Item(item: CValue<windows.win32.system.variant.VARIANT>, ppInvitation: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIInvitationManager_8(ptr, item, ppInvitation))
    fun get_Item(item: CValue<windows.win32.system.variant.VARIANT>, ppInvitation: CValuesRef<*>?): Int = memScoped { get_Item(item, ppInvitation?.getPointer(this)) }
    fun get_Count(pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIInvitationManager_9(ptr, pRetVal))
    fun get_Count(pRetVal: CValuesRef<*>?): Int = memScoped { get_Count(pRetVal?.getPointer(this)) }
    fun CreateInvitation(bstrAuthString: CPointer<*>?, bstrGroupName: CPointer<*>?, bstrPassword: CPointer<*>?, AttendeeLimit: Int, ppInvitation: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIInvitationManager_10(ptr, bstrAuthString, bstrGroupName, bstrPassword, AttendeeLimit, ppInvitation))
    fun CreateInvitation(bstrAuthString: CValuesRef<*>?, bstrGroupName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, AttendeeLimit: Int, ppInvitation: CValuesRef<*>?): Int = memScoped { CreateInvitation(bstrAuthString?.getPointer(this), bstrGroupName?.getPointer(this), bstrPassword?.getPointer(this), AttendeeLimit, ppInvitation?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4722b049u, 0x92c3u, 0x4c2du, 0x8a65f7348f644dcfuL)
    }
}

interface IRDPSRAPIInvitationManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Count(pRetVal: COpaquePointer?): Int
    fun CreateInvitation(bstrAuthString: COpaquePointer?, bstrGroupName: COpaquePointer?, bstrPassword: COpaquePointer?, AttendeeLimit: Int, ppInvitation: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4722b049u, 0x92c3u, 0x4c2du, 0x8a65f7348f644dcfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4722b049u, 0x92c3u, 0x4c2du, 0x8a65f7348f644dcfuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationManagerImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationManagerImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIInvitationManagerImpl).CreateInvitation(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIPerfCounterLogger_3(self: COpaquePointer?, a0: Long): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

open class IRDPSRAPIPerfCounterLogger(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LogValue(lValue: Long): Int = checkHresult(abiIRDPSRAPIPerfCounterLogger_3(ptr, lValue))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c2533u, 0xfa4u, 0x4e8fu, 0xae839c10b4305ab5uL)
    }
}

interface IRDPSRAPIPerfCounterLoggerImpl {
    fun LogValue(lValue: Long): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x71c2533u, 0xfa4u, 0x4e8fu, 0xae839c10b4305ab5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x71c2533u, 0xfa4u, 0x4e8fu, 0xae839c10b4305ab5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Long -> implemented(self) { (it as IRDPSRAPIPerfCounterLoggerImpl).LogValue(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIPerfCounterLoggingManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRDPSRAPIPerfCounterLoggingManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateLogger(bstrCounterName: CPointer<*>?, ppLogger: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIPerfCounterLoggingManager_3(ptr, bstrCounterName, ppLogger))
    fun CreateLogger(bstrCounterName: CValuesRef<*>?, ppLogger: CValuesRef<*>?): Int = memScoped { CreateLogger(bstrCounterName?.getPointer(this), ppLogger?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a512c86u, 0xac6eu, 0x4a8eu, 0xb1a4fcef363f6e64uL)
    }
}

interface IRDPSRAPIPerfCounterLoggingManagerImpl {
    fun CreateLogger(bstrCounterName: COpaquePointer?, ppLogger: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a512c86u, 0xac6eu, 0x4a8eu, 0xb1a4fcef363f6e64uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9a512c86u, 0xac6eu, 0x4a8eu, 0xb1a4fcef363f6e64uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIPerfCounterLoggingManagerImpl).CreateLogger(a0, a1) } },
            ))
        }
    }
}

private fun abiIRDPSRAPISessionProperties_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRDPSRAPISessionProperties_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IRDPSRAPISessionProperties(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Property(PropertyName: CPointer<*>?, pVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISessionProperties_7(ptr, PropertyName, pVal))
    fun get_Property(PropertyName: CValuesRef<*>?, pVal: CValuesRef<*>?): Int = memScoped { get_Property(PropertyName?.getPointer(this), pVal?.getPointer(this)) }
    fun put_Property(PropertyName: CPointer<*>?, newVal: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIRDPSRAPISessionProperties_8(ptr, PropertyName, newVal))
    fun put_Property(PropertyName: CValuesRef<*>?, newVal: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { put_Property(PropertyName?.getPointer(this), newVal) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x339b24f2u, 0x9bc0u, 0x4f16u, 0x9aacf165433d13d4uL)
    }
}

interface IRDPSRAPISessionPropertiesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Property(PropertyName: COpaquePointer?, pVal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x339b24f2u, 0x9bc0u, 0x4f16u, 0x9aacf165433d13d4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x339b24f2u, 0x9bc0u, 0x4f16u, 0x9aacf165433d13d4uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISessionPropertiesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISessionPropertiesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISessionPropertiesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISessionPropertiesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISessionPropertiesImpl).get_Property(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIRDPSRAPISharingSession_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRDPSRAPISharingSession_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRDPSRAPISharingSession_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRDPSRAPISharingSession_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPISharingSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPISharingSession_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPISharingSession_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPISharingSession_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPISharingSession_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPISharingSession_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRDPSRAPISharingSession_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRDPSRAPISharingSession_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPISharingSession_19(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2, a3)

private fun abiIRDPSRAPISharingSession_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IRDPSRAPISharingSession(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Open(): Int = checkHresult(abiIRDPSRAPISharingSession_7(ptr))
    fun Close(): Int = checkHresult(abiIRDPSRAPISharingSession_8(ptr))
    fun put_ColorDepth(colorDepth: Int): Int = checkHresult(abiIRDPSRAPISharingSession_9(ptr, colorDepth))
    fun get_ColorDepth(pColorDepth: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISharingSession_10(ptr, pColorDepth))
    fun get_ColorDepth(pColorDepth: CValuesRef<*>?): Int = memScoped { get_ColorDepth(pColorDepth?.getPointer(this)) }
    fun get_Properties(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISharingSession_11(ptr, ppVal))
    fun get_Properties(ppVal: CValuesRef<*>?): Int = memScoped { get_Properties(ppVal?.getPointer(this)) }
    fun get_Attendees(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISharingSession_12(ptr, ppVal))
    fun get_Attendees(ppVal: CValuesRef<*>?): Int = memScoped { get_Attendees(ppVal?.getPointer(this)) }
    fun get_Invitations(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISharingSession_13(ptr, ppVal))
    fun get_Invitations(ppVal: CValuesRef<*>?): Int = memScoped { get_Invitations(ppVal?.getPointer(this)) }
    fun get_ApplicationFilter(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISharingSession_14(ptr, ppVal))
    fun get_ApplicationFilter(ppVal: CValuesRef<*>?): Int = memScoped { get_ApplicationFilter(ppVal?.getPointer(this)) }
    fun get_VirtualChannelManager(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISharingSession_15(ptr, ppVal))
    fun get_VirtualChannelManager(ppVal: CValuesRef<*>?): Int = memScoped { get_VirtualChannelManager(ppVal?.getPointer(this)) }
    fun Pause(): Int = checkHresult(abiIRDPSRAPISharingSession_16(ptr))
    fun Resume(): Int = checkHresult(abiIRDPSRAPISharingSession_17(ptr))
    fun ConnectToClient(bstrConnectionString: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISharingSession_18(ptr, bstrConnectionString))
    fun ConnectToClient(bstrConnectionString: CValuesRef<*>?): Int = memScoped { ConnectToClient(bstrConnectionString?.getPointer(this)) }
    fun SetDesktopSharedRect(left: Int, top: Int, right: Int, bottom: Int): Int = checkHresult(abiIRDPSRAPISharingSession_19(ptr, left, top, right, bottom))
    fun GetDesktopSharedRect(pleft: CPointer<*>?, ptop: CPointer<*>?, pright: CPointer<*>?, pbottom: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISharingSession_20(ptr, pleft, ptop, pright, pbottom))
    fun GetDesktopSharedRect(pleft: CValuesRef<*>?, ptop: CValuesRef<*>?, pright: CValuesRef<*>?, pbottom: CValuesRef<*>?): Int = memScoped { GetDesktopSharedRect(pleft?.getPointer(this), ptop?.getPointer(this), pright?.getPointer(this), pbottom?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeeb20886u, 0xe470u, 0x4cf6u, 0x842b2739c0ec5cfbuL)
    }
}

interface IRDPSRAPISharingSessionImpl : windows.win32.system.com.IDispatchImpl {
    fun Open(): Int
    fun Close(): Int
    fun put_ColorDepth(colorDepth: Int): Int
    fun get_ColorDepth(pColorDepth: COpaquePointer?): Int
    fun get_Properties(ppVal: COpaquePointer?): Int
    fun get_Attendees(ppVal: COpaquePointer?): Int
    fun get_Invitations(ppVal: COpaquePointer?): Int
    fun get_ApplicationFilter(ppVal: COpaquePointer?): Int
    fun get_VirtualChannelManager(ppVal: COpaquePointer?): Int
    fun Pause(): Int
    fun Resume(): Int
    fun ConnectToClient(bstrConnectionString: COpaquePointer?): Int
    fun SetDesktopSharedRect(left: Int, top: Int, right: Int, bottom: Int): Int
    fun GetDesktopSharedRect(pleft: COpaquePointer?, ptop: COpaquePointer?, pright: COpaquePointer?, pbottom: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeeb20886u, 0xe470u, 0x4cf6u, 0x842b2739c0ec5cfbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xeeb20886u, 0xe470u, 0x4cf6u, 0x842b2739c0ec5cfbuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).Open() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).put_ColorDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).get_ColorDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).get_Attendees(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).get_Invitations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).get_ApplicationFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).get_VirtualChannelManager(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).Resume() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).ConnectToClient(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).SetDesktopSharedRect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSessionImpl).GetDesktopSharedRect(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIRDPSRAPISharingSession2_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRDPSRAPISharingSession2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPISharingSession2_23(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

open class IRDPSRAPISharingSession2(ptr: COpaquePointer) : IRDPSRAPISharingSession(ptr) {
    fun ConnectUsingTransportStream(pStream: CPointer<*>?, bstrGroup: CPointer<*>?, bstrAuthenticatedAttendeeName: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISharingSession2_21(ptr, pStream, bstrGroup, bstrAuthenticatedAttendeeName))
    fun ConnectUsingTransportStream(pStream: CValuesRef<*>?, bstrGroup: CValuesRef<*>?, bstrAuthenticatedAttendeeName: CValuesRef<*>?): Int = memScoped { ConnectUsingTransportStream(pStream?.getPointer(this), bstrGroup?.getPointer(this), bstrAuthenticatedAttendeeName?.getPointer(this)) }
    fun get_FrameBuffer(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPISharingSession2_22(ptr, ppVal))
    fun get_FrameBuffer(ppVal: CValuesRef<*>?): Int = memScoped { get_FrameBuffer(ppVal?.getPointer(this)) }
    fun SendControlLevelChangeResponse(pAttendee: CPointer<*>?, RequestedLevel: Int, ReasonCode: Int): Int = checkHresult(abiIRDPSRAPISharingSession2_23(ptr, pAttendee, RequestedLevel, ReasonCode))
    fun SendControlLevelChangeResponse(pAttendee: CValuesRef<*>?, RequestedLevel: Int, ReasonCode: Int): Int = memScoped { SendControlLevelChangeResponse(pAttendee?.getPointer(this), RequestedLevel, ReasonCode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfee4ee57u, 0xe3e8u, 0x4205u, 0x8fb08fd1d0675c21uL)
    }
}

interface IRDPSRAPISharingSession2Impl : IRDPSRAPISharingSessionImpl {
    fun ConnectUsingTransportStream(pStream: COpaquePointer?, bstrGroup: COpaquePointer?, bstrAuthenticatedAttendeeName: COpaquePointer?): Int
    fun get_FrameBuffer(ppVal: COpaquePointer?): Int
    fun SendControlLevelChangeResponse(pAttendee: COpaquePointer?, RequestedLevel: Int, ReasonCode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfee4ee57u, 0xe3e8u, 0x4205u, 0x8fb08fd1d0675c21uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfee4ee57u, 0xe3e8u, 0x4205u, 0x8fb08fd1d0675c21uL), guidOf(0xeeb20886u, 0xe470u, 0x4cf6u, 0x842b2739c0ec5cfbuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).Open() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).put_ColorDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).get_ColorDepth(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).get_Attendees(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).get_Invitations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).get_ApplicationFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).get_VirtualChannelManager(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).Pause() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).Resume() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).ConnectToClient(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).SetDesktopSharedRect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).GetDesktopSharedRect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).ConnectUsingTransportStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).get_FrameBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IRDPSRAPISharingSession2Impl).SendControlLevelChangeResponse(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRDPSRAPITcpConnectionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITcpConnectionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITcpConnectionInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITcpConnectionInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITcpConnectionInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRDPSRAPITcpConnectionInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Protocol(plProtocol: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITcpConnectionInfo_7(ptr, plProtocol))
    fun get_Protocol(plProtocol: CValuesRef<*>?): Int = memScoped { get_Protocol(plProtocol?.getPointer(this)) }
    fun get_LocalPort(plPort: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITcpConnectionInfo_8(ptr, plPort))
    fun get_LocalPort(plPort: CValuesRef<*>?): Int = memScoped { get_LocalPort(plPort?.getPointer(this)) }
    fun get_LocalIP(pbsrLocalIP: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITcpConnectionInfo_9(ptr, pbsrLocalIP))
    fun get_LocalIP(pbsrLocalIP: CValuesRef<*>?): Int = memScoped { get_LocalIP(pbsrLocalIP?.getPointer(this)) }
    fun get_PeerPort(plPort: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITcpConnectionInfo_10(ptr, plPort))
    fun get_PeerPort(plPort: CValuesRef<*>?): Int = memScoped { get_PeerPort(plPort?.getPointer(this)) }
    fun get_PeerIP(pbstrIP: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITcpConnectionInfo_11(ptr, pbstrIP))
    fun get_PeerIP(pbstrIP: CValuesRef<*>?): Int = memScoped { get_PeerIP(pbstrIP?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf74049a4u, 0x3d06u, 0x4028u, 0x81930a8c29bc2452uL)
    }
}

interface IRDPSRAPITcpConnectionInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Protocol(plProtocol: COpaquePointer?): Int
    fun get_LocalPort(plPort: COpaquePointer?): Int
    fun get_LocalIP(pbsrLocalIP: COpaquePointer?): Int
    fun get_PeerPort(plPort: COpaquePointer?): Int
    fun get_PeerIP(pbstrIP: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf74049a4u, 0x3d06u, 0x4028u, 0x81930a8c29bc2452uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf74049a4u, 0x3d06u, 0x4028u, 0x81930a8c29bc2452uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITcpConnectionInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITcpConnectionInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITcpConnectionInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITcpConnectionInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITcpConnectionInfoImpl).get_Protocol(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITcpConnectionInfoImpl).get_LocalPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITcpConnectionInfoImpl).get_LocalIP(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITcpConnectionInfoImpl).get_PeerPort(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITcpConnectionInfoImpl).get_PeerIP(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPITransportStream_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRDPSRAPITransportStream_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStream_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStream_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStream_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStream_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRDPSRAPITransportStream(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AllocBuffer(maxPayload: Int, ppBuffer: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStream_3(ptr, maxPayload, ppBuffer))
    fun AllocBuffer(maxPayload: Int, ppBuffer: CValuesRef<*>?): Int = memScoped { AllocBuffer(maxPayload, ppBuffer?.getPointer(this)) }
    fun FreeBuffer(pBuffer: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStream_4(ptr, pBuffer))
    fun FreeBuffer(pBuffer: CValuesRef<*>?): Int = memScoped { FreeBuffer(pBuffer?.getPointer(this)) }
    fun WriteBuffer(pBuffer: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStream_5(ptr, pBuffer))
    fun WriteBuffer(pBuffer: CValuesRef<*>?): Int = memScoped { WriteBuffer(pBuffer?.getPointer(this)) }
    fun ReadBuffer(pBuffer: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStream_6(ptr, pBuffer))
    fun ReadBuffer(pBuffer: CValuesRef<*>?): Int = memScoped { ReadBuffer(pBuffer?.getPointer(this)) }
    fun Open(pCallbacks: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStream_7(ptr, pCallbacks))
    fun Open(pCallbacks: CValuesRef<*>?): Int = memScoped { Open(pCallbacks?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIRDPSRAPITransportStream_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36cfa065u, 0x43bbu, 0x4ef7u, 0xaed79b88a5053036uL)
    }
}

interface IRDPSRAPITransportStreamImpl {
    fun AllocBuffer(maxPayload: Int, ppBuffer: COpaquePointer?): Int
    fun FreeBuffer(pBuffer: COpaquePointer?): Int
    fun WriteBuffer(pBuffer: COpaquePointer?): Int
    fun ReadBuffer(pBuffer: COpaquePointer?): Int
    fun Open(pCallbacks: COpaquePointer?): Int
    fun Close(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36cfa065u, 0x43bbu, 0x4ef7u, 0xaed79b88a5053036uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x36cfa065u, 0x43bbu, 0x4ef7u, 0xaed79b88a5053036uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamImpl).AllocBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamImpl).FreeBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamImpl).WriteBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamImpl).ReadBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamImpl).Open(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamImpl).Close() } },
            ))
        }
    }
}

private fun abiIRDPSRAPITransportStreamBuffer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStreamBuffer_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStreamBuffer_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStreamBuffer_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRDPSRAPITransportStreamBuffer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStreamBuffer_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRDPSRAPITransportStreamBuffer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStreamBuffer_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRDPSRAPITransportStreamBuffer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStreamBuffer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRDPSRAPITransportStreamBuffer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Storage(ppbStorage: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStreamBuffer_3(ptr, ppbStorage))
    fun get_Storage(ppbStorage: CValuesRef<*>?): Int = memScoped { get_Storage(ppbStorage?.getPointer(this)) }
    fun get_StorageSize(plMaxStore: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStreamBuffer_4(ptr, plMaxStore))
    fun get_StorageSize(plMaxStore: CValuesRef<*>?): Int = memScoped { get_StorageSize(plMaxStore?.getPointer(this)) }
    fun get_PayloadSize(plRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStreamBuffer_5(ptr, plRetVal))
    fun get_PayloadSize(plRetVal: CValuesRef<*>?): Int = memScoped { get_PayloadSize(plRetVal?.getPointer(this)) }
    fun put_PayloadSize(lVal: Int): Int = checkHresult(abiIRDPSRAPITransportStreamBuffer_6(ptr, lVal))
    fun get_PayloadOffset(plRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStreamBuffer_7(ptr, plRetVal))
    fun get_PayloadOffset(plRetVal: CValuesRef<*>?): Int = memScoped { get_PayloadOffset(plRetVal?.getPointer(this)) }
    fun put_PayloadOffset(lRetVal: Int): Int = checkHresult(abiIRDPSRAPITransportStreamBuffer_8(ptr, lRetVal))
    fun get_Flags(plFlags: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStreamBuffer_9(ptr, plFlags))
    fun get_Flags(plFlags: CValuesRef<*>?): Int = memScoped { get_Flags(plFlags?.getPointer(this)) }
    fun put_Flags(lFlags: Int): Int = checkHresult(abiIRDPSRAPITransportStreamBuffer_10(ptr, lFlags))
    fun get_Context(ppContext: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStreamBuffer_11(ptr, ppContext))
    fun get_Context(ppContext: CValuesRef<*>?): Int = memScoped { get_Context(ppContext?.getPointer(this)) }
    fun put_Context(pContext: CPointer<*>?): Int = checkHresult(abiIRDPSRAPITransportStreamBuffer_12(ptr, pContext))
    fun put_Context(pContext: CValuesRef<*>?): Int = memScoped { put_Context(pContext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81c80290u, 0x5085u, 0x44b0u, 0xb460f865c39cb4a9uL)
    }
}

interface IRDPSRAPITransportStreamBufferImpl {
    fun get_Storage(ppbStorage: COpaquePointer?): Int
    fun get_StorageSize(plMaxStore: COpaquePointer?): Int
    fun get_PayloadSize(plRetVal: COpaquePointer?): Int
    fun put_PayloadSize(lVal: Int): Int
    fun get_PayloadOffset(plRetVal: COpaquePointer?): Int
    fun put_PayloadOffset(lRetVal: Int): Int
    fun get_Flags(plFlags: COpaquePointer?): Int
    fun put_Flags(lFlags: Int): Int
    fun get_Context(ppContext: COpaquePointer?): Int
    fun put_Context(pContext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81c80290u, 0x5085u, 0x44b0u, 0xb460f865c39cb4a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x81c80290u, 0x5085u, 0x44b0u, 0xb460f865c39cb4a9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamBufferImpl).get_Storage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamBufferImpl).get_StorageSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamBufferImpl).get_PayloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRDPSRAPITransportStreamBufferImpl).put_PayloadSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamBufferImpl).get_PayloadOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRDPSRAPITransportStreamBufferImpl).put_PayloadOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamBufferImpl).get_Flags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRDPSRAPITransportStreamBufferImpl).put_Flags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamBufferImpl).get_Context(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPITransportStreamBufferImpl).put_Context(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPITransportStreamEvents_3(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStreamEvents_4(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 4).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIRDPSRAPITransportStreamEvents_5(self: COpaquePointer?, a0: Int): Unit = method(self, 5).toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(self), a0)

open class IRDPSRAPITransportStreamEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnWriteCompleted(pBuffer: CPointer<*>?): Unit = abiIRDPSRAPITransportStreamEvents_3(ptr, pBuffer)
    fun OnWriteCompleted(pBuffer: CValuesRef<*>?): Unit = memScoped { OnWriteCompleted(pBuffer?.getPointer(this)) }
    fun OnReadCompleted(pBuffer: CPointer<*>?): Unit = abiIRDPSRAPITransportStreamEvents_4(ptr, pBuffer)
    fun OnReadCompleted(pBuffer: CValuesRef<*>?): Unit = memScoped { OnReadCompleted(pBuffer?.getPointer(this)) }
    fun OnStreamClosed(hrReason: Int): Unit = abiIRDPSRAPITransportStreamEvents_5(ptr, hrReason)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea81c254u, 0xf5afu, 0x4e40u, 0x982e3e63bb595276uL)
    }
}

interface IRDPSRAPITransportStreamEventsImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xea81c254u, 0xf5afu, 0x4e40u, 0x982e3e63bb595276uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xea81c254u, 0xf5afu, 0x4e40u, 0x982e3e63bb595276uL)), listOf(
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIRDPSRAPIViewer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRDPSRAPIViewer_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRDPSRAPIViewer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIViewer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIViewer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIViewer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIViewer_13(self: COpaquePointer?, a0: Short): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRDPSRAPIViewer_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIViewer_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRDPSRAPIViewer_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIViewer_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIViewer_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRDPSRAPIViewer_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIViewer_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IRDPSRAPIViewer(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun Connect(bstrConnectionString: CPointer<*>?, bstrName: CPointer<*>?, bstrPassword: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIViewer_7(ptr, bstrConnectionString, bstrName, bstrPassword))
    fun Connect(bstrConnectionString: CValuesRef<*>?, bstrName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?): Int = memScoped { Connect(bstrConnectionString?.getPointer(this), bstrName?.getPointer(this), bstrPassword?.getPointer(this)) }
    fun Disconnect(): Int = checkHresult(abiIRDPSRAPIViewer_8(ptr))
    fun get_Attendees(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIViewer_9(ptr, ppVal))
    fun get_Attendees(ppVal: CValuesRef<*>?): Int = memScoped { get_Attendees(ppVal?.getPointer(this)) }
    fun get_Invitations(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIViewer_10(ptr, ppVal))
    fun get_Invitations(ppVal: CValuesRef<*>?): Int = memScoped { get_Invitations(ppVal?.getPointer(this)) }
    fun get_ApplicationFilter(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIViewer_11(ptr, ppVal))
    fun get_ApplicationFilter(ppVal: CValuesRef<*>?): Int = memScoped { get_ApplicationFilter(ppVal?.getPointer(this)) }
    fun get_VirtualChannelManager(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIViewer_12(ptr, ppVal))
    fun get_VirtualChannelManager(ppVal: CValuesRef<*>?): Int = memScoped { get_VirtualChannelManager(ppVal?.getPointer(this)) }
    fun put_SmartSizing(vbSmartSizing: Short): Int = checkHresult(abiIRDPSRAPIViewer_13(ptr, vbSmartSizing))
    fun get_SmartSizing(pvbSmartSizing: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIViewer_14(ptr, pvbSmartSizing))
    fun get_SmartSizing(pvbSmartSizing: CValuesRef<*>?): Int = memScoped { get_SmartSizing(pvbSmartSizing?.getPointer(this)) }
    fun RequestControl(CtrlLevel: Int): Int = checkHresult(abiIRDPSRAPIViewer_15(ptr, CtrlLevel))
    fun put_DisconnectedText(bstrDisconnectedText: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIViewer_16(ptr, bstrDisconnectedText))
    fun put_DisconnectedText(bstrDisconnectedText: CValuesRef<*>?): Int = memScoped { put_DisconnectedText(bstrDisconnectedText?.getPointer(this)) }
    fun get_DisconnectedText(pbstrDisconnectedText: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIViewer_17(ptr, pbstrDisconnectedText))
    fun get_DisconnectedText(pbstrDisconnectedText: CValuesRef<*>?): Int = memScoped { get_DisconnectedText(pbstrDisconnectedText?.getPointer(this)) }
    fun RequestColorDepthChange(Bpp: Int): Int = checkHresult(abiIRDPSRAPIViewer_18(ptr, Bpp))
    fun get_Properties(ppVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIViewer_19(ptr, ppVal))
    fun get_Properties(ppVal: CValuesRef<*>?): Int = memScoped { get_Properties(ppVal?.getPointer(this)) }
    fun StartReverseConnectListener(bstrConnectionString: CPointer<*>?, bstrUserName: CPointer<*>?, bstrPassword: CPointer<*>?, pbstrReverseConnectString: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIViewer_20(ptr, bstrConnectionString, bstrUserName, bstrPassword, pbstrReverseConnectString))
    fun StartReverseConnectListener(bstrConnectionString: CValuesRef<*>?, bstrUserName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?, pbstrReverseConnectString: CValuesRef<*>?): Int = memScoped { StartReverseConnectListener(bstrConnectionString?.getPointer(this), bstrUserName?.getPointer(this), bstrPassword?.getPointer(this), pbstrReverseConnectString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6bfcd38u, 0x8ce9u, 0x404du, 0x8ae8f31d00c65cb5uL)
    }
}

interface IRDPSRAPIViewerImpl : windows.win32.system.com.IDispatchImpl {
    fun Connect(bstrConnectionString: COpaquePointer?, bstrName: COpaquePointer?, bstrPassword: COpaquePointer?): Int
    fun Disconnect(): Int
    fun get_Attendees(ppVal: COpaquePointer?): Int
    fun get_Invitations(ppVal: COpaquePointer?): Int
    fun get_ApplicationFilter(ppVal: COpaquePointer?): Int
    fun get_VirtualChannelManager(ppVal: COpaquePointer?): Int
    fun put_SmartSizing(vbSmartSizing: Short): Int
    fun get_SmartSizing(pvbSmartSizing: COpaquePointer?): Int
    fun RequestControl(CtrlLevel: Int): Int
    fun put_DisconnectedText(bstrDisconnectedText: COpaquePointer?): Int
    fun get_DisconnectedText(pbstrDisconnectedText: COpaquePointer?): Int
    fun RequestColorDepthChange(Bpp: Int): Int
    fun get_Properties(ppVal: COpaquePointer?): Int
    fun StartReverseConnectListener(bstrConnectionString: COpaquePointer?, bstrUserName: COpaquePointer?, bstrPassword: COpaquePointer?, pbstrReverseConnectString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6bfcd38u, 0x8ce9u, 0x404du, 0x8ae8f31d00c65cb5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc6bfcd38u, 0x8ce9u, 0x404du, 0x8ae8f31d00c65cb5uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).Connect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).Disconnect() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).get_Attendees(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).get_Invitations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).get_ApplicationFilter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).get_VirtualChannelManager(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRDPSRAPIViewerImpl).put_SmartSizing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).get_SmartSizing(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRDPSRAPIViewerImpl).RequestControl(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).put_DisconnectedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).get_DisconnectedText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRDPSRAPIViewerImpl).RequestColorDepthChange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).get_Properties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIViewerImpl).StartReverseConnectListener(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIVirtualChannel_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIRDPSRAPIVirtualChannel_8(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIRDPSRAPIVirtualChannel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIVirtualChannel_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIVirtualChannel_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRDPSRAPIVirtualChannel(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun SendData(bstrData: CPointer<*>?, lAttendeeId: Int, ChannelSendFlags: UInt): Int = checkHresult(abiIRDPSRAPIVirtualChannel_7(ptr, bstrData, lAttendeeId, ChannelSendFlags))
    fun SendData(bstrData: CValuesRef<*>?, lAttendeeId: Int, ChannelSendFlags: UInt): Int = memScoped { SendData(bstrData?.getPointer(this), lAttendeeId, ChannelSendFlags) }
    fun SetAccess(lAttendeeId: Int, AccessType: Int): Int = checkHresult(abiIRDPSRAPIVirtualChannel_8(ptr, lAttendeeId, AccessType))
    fun get_Name(pbstrName: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIVirtualChannel_9(ptr, pbstrName))
    fun get_Name(pbstrName: CValuesRef<*>?): Int = memScoped { get_Name(pbstrName?.getPointer(this)) }
    fun get_Flags(plFlags: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIVirtualChannel_10(ptr, plFlags))
    fun get_Flags(plFlags: CValuesRef<*>?): Int = memScoped { get_Flags(plFlags?.getPointer(this)) }
    fun get_Priority(pPriority: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIVirtualChannel_11(ptr, pPriority))
    fun get_Priority(pPriority: CValuesRef<*>?): Int = memScoped { get_Priority(pPriority?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e12f95u, 0x28b3u, 0x4c9au, 0x8780d0248574a1e0uL)
    }
}

interface IRDPSRAPIVirtualChannelImpl : windows.win32.system.com.IDispatchImpl {
    fun SendData(bstrData: COpaquePointer?, lAttendeeId: Int, ChannelSendFlags: UInt): Int
    fun SetAccess(lAttendeeId: Int, AccessType: Int): Int
    fun get_Name(pbstrName: COpaquePointer?): Int
    fun get_Flags(plFlags: COpaquePointer?): Int
    fun get_Priority(pPriority: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e12f95u, 0x28b3u, 0x4c9au, 0x8780d0248574a1e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e12f95u, 0x28b3u, 0x4c9au, 0x8780d0248574a1e0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt -> implemented(self) { (it as IRDPSRAPIVirtualChannelImpl).SendData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IRDPSRAPIVirtualChannelImpl).SetAccess(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelImpl).get_Flags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelImpl).get_Priority(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIVirtualChannelManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIVirtualChannelManager_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIRDPSRAPIVirtualChannelManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

open class IRDPSRAPIVirtualChannelManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIVirtualChannelManager_7(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Item(item: CValue<windows.win32.system.variant.VARIANT>, pChannel: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIVirtualChannelManager_8(ptr, item, pChannel))
    fun get_Item(item: CValue<windows.win32.system.variant.VARIANT>, pChannel: CValuesRef<*>?): Int = memScoped { get_Item(item, pChannel?.getPointer(this)) }
    fun CreateVirtualChannel(bstrChannelName: CPointer<*>?, Priority: Int, ChannelFlags: UInt, ppChannel: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIVirtualChannelManager_9(ptr, bstrChannelName, Priority, ChannelFlags, ppChannel))
    fun CreateVirtualChannel(bstrChannelName: CValuesRef<*>?, Priority: Int, ChannelFlags: UInt, ppChannel: CValuesRef<*>?): Int = memScoped { CreateVirtualChannel(bstrChannelName?.getPointer(this), Priority, ChannelFlags, ppChannel?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd11c661u, 0x5d0du, 0x4ee4u, 0x89df2166ae1fdfeduL)
    }
}

interface IRDPSRAPIVirtualChannelManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun CreateVirtualChannel(bstrChannelName: COpaquePointer?, Priority: Int, ChannelFlags: UInt, ppChannel: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd11c661u, 0x5d0du, 0x4ee4u, 0x89df2166ae1fdfeduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd11c661u, 0x5d0du, 0x4ee4u, 0x89df2166ae1fdfeduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelManagerImpl).get__NewEnum(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIVirtualChannelManagerImpl).CreateVirtualChannel(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIWindow_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIWindow_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIWindow_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIWindow_10(self: COpaquePointer?, a0: Short): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRDPSRAPIWindow_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIWindow_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRDPSRAPIWindow_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRDPSRAPIWindow(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Id(pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIWindow_7(ptr, pRetVal))
    fun get_Id(pRetVal: CValuesRef<*>?): Int = memScoped { get_Id(pRetVal?.getPointer(this)) }
    fun get_Application(pApplication: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIWindow_8(ptr, pApplication))
    fun get_Application(pApplication: CValuesRef<*>?): Int = memScoped { get_Application(pApplication?.getPointer(this)) }
    fun get_Shared(pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIWindow_9(ptr, pRetVal))
    fun get_Shared(pRetVal: CValuesRef<*>?): Int = memScoped { get_Shared(pRetVal?.getPointer(this)) }
    fun put_Shared(NewVal: Short): Int = checkHresult(abiIRDPSRAPIWindow_10(ptr, NewVal))
    fun get_Name(pRetVal: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIWindow_11(ptr, pRetVal))
    fun get_Name(pRetVal: CValuesRef<*>?): Int = memScoped { get_Name(pRetVal?.getPointer(this)) }
    fun Show(): Int = checkHresult(abiIRDPSRAPIWindow_12(ptr))
    fun get_Flags(pdwFlags: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIWindow_13(ptr, pdwFlags))
    fun get_Flags(pdwFlags: CValuesRef<*>?): Int = memScoped { get_Flags(pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbeafe0f9u, 0xc77bu, 0x4933u, 0xba9fa24cddcc27cfuL)
    }
}

interface IRDPSRAPIWindowImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Id(pRetVal: COpaquePointer?): Int
    fun get_Application(pApplication: COpaquePointer?): Int
    fun get_Shared(pRetVal: COpaquePointer?): Int
    fun put_Shared(NewVal: Short): Int
    fun get_Name(pRetVal: COpaquePointer?): Int
    fun Show(): Int
    fun get_Flags(pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbeafe0f9u, 0xc77bu, 0x4933u, 0xba9fa24cddcc27cfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbeafe0f9u, 0xc77bu, 0x4933u, 0xba9fa24cddcc27cfuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowImpl).get_Application(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowImpl).get_Shared(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IRDPSRAPIWindowImpl).put_Shared(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowImpl).Show() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowImpl).get_Flags(a0) } },
            ))
        }
    }
}

private fun abiIRDPSRAPIWindowList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRDPSRAPIWindowList_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IRDPSRAPIWindowList(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get__NewEnum(retval: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIWindowList_7(ptr, retval))
    fun get__NewEnum(retval: CValuesRef<*>?): Int = memScoped { get__NewEnum(retval?.getPointer(this)) }
    fun get_Item(item: Int, pWindow: CPointer<*>?): Int = checkHresult(abiIRDPSRAPIWindowList_8(ptr, item, pWindow))
    fun get_Item(item: Int, pWindow: CValuesRef<*>?): Int = memScoped { get_Item(item, pWindow?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a05ce44u, 0x715au, 0x4116u, 0xa189a118f30a07bduL)
    }
}

interface IRDPSRAPIWindowListImpl : windows.win32.system.com.IDispatchImpl {
    fun get__NewEnum(retval: COpaquePointer?): Int
    fun get_Item(item: Int, pWindow: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a05ce44u, 0x715au, 0x4116u, 0xa189a118f30a07bduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8a05ce44u, 0x715au, 0x4116u, 0xa189a118f30a07bduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowListImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowListImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowListImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowListImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowListImpl).get__NewEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IRDPSRAPIWindowListImpl).get_Item(a0, a1) } },
            ))
        }
    }
}

private fun abiIRDPViewerInputSink_3(self: COpaquePointer?, a0: Int, a1: Short, a2: UInt, a3: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIRDPViewerInputSink_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIRDPViewerInputSink_5(self: COpaquePointer?, a0: UShort): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRDPViewerInputSink_6(self: COpaquePointer?, a0: Int, a1: UShort, a2: Short, a3: Short, a4: Short): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), a3.toInt(), a4.toInt())

private fun abiIRDPViewerInputSink_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRDPViewerInputSink_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRDPViewerInputSink_9(self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2, a3)

private fun abiIRDPViewerInputSink_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRDPViewerInputSink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SendMouseButtonEvent(buttonType: Int, vbButtonDown: Short, xPos: UInt, yPos: UInt): Int = checkHresult(abiIRDPViewerInputSink_3(ptr, buttonType, vbButtonDown, xPos, yPos))
    fun SendMouseMoveEvent(xPos: UInt, yPos: UInt): Int = checkHresult(abiIRDPViewerInputSink_4(ptr, xPos, yPos))
    fun SendMouseWheelEvent(wheelRotation: UShort): Int = checkHresult(abiIRDPViewerInputSink_5(ptr, wheelRotation))
    fun SendKeyboardEvent(codeType: Int, keycode: UShort, vbKeyUp: Short, vbRepeat: Short, vbExtended: Short): Int = checkHresult(abiIRDPViewerInputSink_6(ptr, codeType, keycode, vbKeyUp, vbRepeat, vbExtended))
    fun SendSyncEvent(syncFlags: UInt): Int = checkHresult(abiIRDPViewerInputSink_7(ptr, syncFlags))
    fun BeginTouchFrame(): Int = checkHresult(abiIRDPViewerInputSink_8(ptr))
    fun AddTouchInput(contactId: UInt, event: UInt, x: Int, y: Int): Int = checkHresult(abiIRDPViewerInputSink_9(ptr, contactId, event, x, y))
    fun EndTouchFrame(): Int = checkHresult(abiIRDPViewerInputSink_10(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb590853u, 0xa6c5u, 0x4a7bu, 0x8dd476b69eea12d5uL)
    }
}

interface IRDPViewerInputSinkImpl {
    fun SendMouseButtonEvent(buttonType: Int, vbButtonDown: Short, xPos: UInt, yPos: UInt): Int
    fun SendMouseMoveEvent(xPos: UInt, yPos: UInt): Int
    fun SendMouseWheelEvent(wheelRotation: UShort): Int
    fun SendKeyboardEvent(codeType: Int, keycode: UShort, vbKeyUp: Short, vbRepeat: Short, vbExtended: Short): Int
    fun SendSyncEvent(syncFlags: UInt): Int
    fun BeginTouchFrame(): Int
    fun AddTouchInput(contactId: UInt, event: UInt, x: Int, y: Int): Int
    fun EndTouchFrame(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb590853u, 0xa6c5u, 0x4a7bu, 0x8dd476b69eea12d5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb590853u, 0xa6c5u, 0x4a7bu, 0x8dd476b69eea12d5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Short, a2: UInt, a3: UInt -> implemented(self) { (it as IRDPViewerInputSinkImpl).SendMouseButtonEvent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IRDPViewerInputSinkImpl).SendMouseMoveEvent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UShort -> implemented(self) { (it as IRDPViewerInputSinkImpl).SendMouseWheelEvent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UShort, a2: Short, a3: Short, a4: Short -> implemented(self) { (it as IRDPViewerInputSinkImpl).SendKeyboardEvent(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRDPViewerInputSinkImpl).SendSyncEvent(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPViewerInputSinkImpl).BeginTouchFrame() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: Int, a3: Int -> implemented(self) { (it as IRDPViewerInputSinkImpl).AddTouchInput(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRDPViewerInputSinkImpl).EndTouchFrame() } },
            ))
        }
    }
}

typealias RDPENCOMAPI_ATTENDEE_FLAGS = Int

const val ATTENDEE_FLAGS_LOCAL: Int = 1

typealias RDPENCOMAPI_CONSTANTS = Int

const val CONST_MAX_CHANNEL_MESSAGE_SIZE: Int = 1024

const val CONST_MAX_CHANNEL_NAME_LEN: Int = 8

const val CONST_MAX_LEGACY_CHANNEL_MESSAGE_SIZE: Int = 409600

const val CONST_ATTENDEE_ID_EVERYONE: Int = -1

const val CONST_ATTENDEE_ID_HOST: Int = 0

const val CONST_CONN_INTERVAL: Int = 50

const val CONST_ATTENDEE_ID_DEFAULT: Int = -1

val RDPSRAPIApplication: CValue<GUID> get() = guidOf(0xc116a484u, 0x4b25u, 0x4b9fu, 0x8a54b934b06e57fauL)

val RDPSRAPIApplicationFilter: CValue<GUID> get() = guidOf(0xe35ace89u, 0xc7e8u, 0x427eu, 0xa4f9b9da072826bduL)

val RDPSRAPIApplicationList: CValue<GUID> get() = guidOf(0x9e31c815u, 0x7433u, 0x4876u, 0x97fbed59fe2baa22uL)

val RDPSRAPIAttendee: CValue<GUID> get() = guidOf(0x74f93bb5u, 0x755fu, 0x488eu, 0x8a292390108aef55uL)

val RDPSRAPIAttendeeDisconnectInfo: CValue<GUID> get() = guidOf(0xb47d7250u, 0x5bdbu, 0x405du, 0xb487caad9c56f4f8uL)

val RDPSRAPIAttendeeManager: CValue<GUID> get() = guidOf(0xd7b13a01u, 0xf7d4u, 0x42a6u, 0x859512fc8c24e851uL)

val RDPSRAPIFrameBuffer: CValue<GUID> get() = guidOf(0xa4f66bccu, 0x538eu, 0x4101u, 0x951d30847adb5101uL)

val RDPSRAPIInvitation: CValue<GUID> get() = guidOf(0x49174dc6u, 0x731u, 0x4b5eu, 0x8ee183a63d3868fauL)

val RDPSRAPIInvitationManager: CValue<GUID> get() = guidOf(0x53d9c9dbu, 0x75abu, 0x4271u, 0x948a4c4eb36a8f2buL)

val RDPSRAPISessionProperties: CValue<GUID> get() = guidOf(0xdd7594ffu, 0xea2au, 0x4c06u, 0x8fdf132de48b6510uL)

val RDPSRAPITcpConnectionInfo: CValue<GUID> get() = guidOf(0xbe49db3fu, 0xebb6u, 0x4278u, 0x8ce0d5455833eaeeuL)

val RDPSRAPIWindow: CValue<GUID> get() = guidOf(0x3cf46dbu, 0xce45u, 0x4d36u, 0x86eded28b74398bfuL)

val RDPSRAPIWindowList: CValue<GUID> get() = guidOf(0x9c21e2b8u, 0x5dd4u, 0x42ccu, 0x81ba1c099852e6fauL)

typealias RDPSRAPI_APP_FLAGS = Int

const val APP_FLAG_PRIVILEGED: Int = 1

typealias RDPSRAPI_KBD_CODE_TYPE = Int

const val RDPSRAPI_KBD_CODE_SCANCODE: Int = 0

const val RDPSRAPI_KBD_CODE_UNICODE: Int = 1

typealias RDPSRAPI_KBD_SYNC_FLAG = Int

const val RDPSRAPI_KBD_SYNC_FLAG_SCROLL_LOCK: Int = 1

const val RDPSRAPI_KBD_SYNC_FLAG_NUM_LOCK: Int = 2

const val RDPSRAPI_KBD_SYNC_FLAG_CAPS_LOCK: Int = 4

const val RDPSRAPI_KBD_SYNC_FLAG_KANA_LOCK: Int = 8

typealias RDPSRAPI_MOUSE_BUTTON_TYPE = Int

const val RDPSRAPI_MOUSE_BUTTON_BUTTON1: Int = 0

const val RDPSRAPI_MOUSE_BUTTON_BUTTON2: Int = 1

const val RDPSRAPI_MOUSE_BUTTON_BUTTON3: Int = 2

const val RDPSRAPI_MOUSE_BUTTON_XBUTTON1: Int = 3

const val RDPSRAPI_MOUSE_BUTTON_XBUTTON2: Int = 4

const val RDPSRAPI_MOUSE_BUTTON_XBUTTON3: Int = 5

typealias RDPSRAPI_WND_FLAGS = Int

const val WND_FLAG_PRIVILEGED: Int = 1

val RDPSession: CValue<GUID> get() = guidOf(0x9b78f0e6u, 0x3e05u, 0x4a5bu, 0xb2e8e743a8956b65uL)

val RDPTransportStreamBuffer: CValue<GUID> get() = guidOf(0x8d4a1c69u, 0xf17fu, 0x4549u, 0xa699761c6e6b5c0auL)

val RDPTransportStreamEvents: CValue<GUID> get() = guidOf(0x31e3ab20u, 0x5350u, 0x483fu, 0x9dc66748665efdebuL)

val RDPViewer: CValue<GUID> get() = guidOf(0x32be5ed2u, 0x5c86u, 0x480fu, 0xa9140ff8885a1b3fuL)

open class _IRDPSessionEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98a97042u, 0x6698u, 0x40e9u, 0x8efdb3200990004buL)
    }
}

interface _IRDPSessionEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98a97042u, 0x6698u, 0x40e9u, 0x8efdb3200990004buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x98a97042u, 0x6698u, 0x40e9u, 0x8efdb3200990004buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as _IRDPSessionEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as _IRDPSessionEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as _IRDPSessionEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as _IRDPSessionEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

class __ReferenceRemainingTypes__(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var __ctrlLevel__: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var __attendeeDisconnectReason__: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var __channelPriority__: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var __channelFlags__: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var __channelAccessEnum__: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var __rdpencomapiAttendeeFlags__: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var __rdpsrapiWndFlags__: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var __rdpsrapiAppFlags__: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
}

