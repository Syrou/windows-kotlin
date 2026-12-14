@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.sideshow

import kotlinx.cinterop.*
import windows.runtime.*

class APPLICATION_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(45, 1)

    var cbApplicationEventData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ApplicationId: GUID get() = memberAt(4L)
    val EndpointId: GUID get() = memberAt(20L)
    var dwEventId: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var cbEventData: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val bEventData: CPointer<UByteVar> get() = arrayMemberAt(44L)
}

val SIDESHOW_ENDPOINT_SIMPLE_CONTENT_FORMAT: CValue<GUID> get() = guidOf(0xa9a5353fu, 0x2d4bu, 0x47ceu, 0x93ee759f3a7dda4fuL)

val SIDESHOW_ENDPOINT_ICAL: CValue<GUID> get() = guidOf(0x4dff36b5u, 0x9ddeu, 0x4f76u, 0x9a2a96435047063duL)

val SIDESHOW_CAPABILITY_DEVICE_PROPERTIES: CValue<GUID> get() = guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL)

val SIDESHOW_CAPABILITY_DEVICE_ID: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0x1u
}

val SIDESHOW_CAPABILITY_SCREEN_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0x2u
}

val SIDESHOW_CAPABILITY_SCREEN_WIDTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0x3u
}

val SIDESHOW_CAPABILITY_SCREEN_HEIGHT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0x4u
}

val SIDESHOW_CAPABILITY_COLOR_DEPTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0x5u
}

val SIDESHOW_CAPABILITY_COLOR_TYPE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0x6u
}

val SIDESHOW_CAPABILITY_DATA_CACHE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0x7u
}

val SIDESHOW_CAPABILITY_SUPPORTED_LANGUAGES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0x8u
}

val SIDESHOW_CAPABILITY_CURRENT_LANGUAGE: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0x9u
}

val SIDESHOW_CAPABILITY_SUPPORTED_THEMES: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0xau
}

val SIDESHOW_CAPABILITY_SUPPORTED_IMAGE_FORMATS: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0xeu
}

val SIDESHOW_CAPABILITY_CLIENT_AREA_WIDTH: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0xfu
}

val SIDESHOW_CAPABILITY_CLIENT_AREA_HEIGHT: CValue<platform.windows.PROPERTYKEY> get() = cValue {
    guidOf(0x8abc88a8u, 0x857bu, 0x4ad7u, 0xa35ab5942f492b99uL).place(fmtid.ptr.reinterpret())
    pid = 0x10u
}

val GUID_DEVINTERFACE_SIDESHOW: CValue<GUID> get() = guidOf(0x152e5811u, 0xfeb9u, 0x4b00u, 0x90f4d32947ae1681uL)

val SIDESHOW_CONTENT_MISSING_EVENT: CValue<GUID> get() = guidOf(0x5007fba8u, 0xd313u, 0x439fu, 0xbea2a50201d3e9a8uL)

val SIDESHOW_APPLICATION_EVENT: CValue<GUID> get() = guidOf(0x4cb572fau, 0x1d3bu, 0x49b3u, 0xa17a2e6bff052854uL)

val SIDESHOW_USER_CHANGE_REQUEST_EVENT: CValue<GUID> get() = guidOf(0x5009673cu, 0x3f7du, 0x4c7eu, 0x9971eaa2e91f1575uL)

val SIDESHOW_NEW_EVENT_DATA_AVAILABLE: CValue<GUID> get() = guidOf(0x57813854u, 0x2fc1u, 0x411cu, 0xa59ff24927608804uL)

const val CONTENT_ID_GLANCE: UInt = 0x0u

const val SIDESHOW_EVENTID_APPLICATION_ENTER: UInt = 0xffff0000u

const val SIDESHOW_EVENTID_APPLICATION_EXIT: UInt = 0xffff0001u

const val CONTENT_ID_HOME: UInt = 0x1u

const val VERSION_1_WINDOWS_7: UInt = 0x0u

class CONTENT_MISSING_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 1)

    var cbContentMissingEventData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ApplicationId: GUID get() = memberAt(4L)
    val EndpointId: GUID get() = memberAt(20L)
    var ContentId: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
}

class DEVICE_USER_CHANGE_EVENT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    var cbDeviceUserChangeEventData: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var wszUser: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class EVENT_DATA_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    var cbEventDataHeader: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val guidEventType: GUID get() = memberAt(4L)
    var dwVersion: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var cbEventDataSid: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

private fun abiISideShowBulkCapabilities_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISideShowBulkCapabilities(ptr: COpaquePointer) : ISideShowCapabilities(ptr) {
    fun GetCapabilities(in_keyCollection: CPointer<*>?, inout_pValues: CPointer<*>?): Int = checkHresult(abiISideShowBulkCapabilities_4(ptr, in_keyCollection, inout_pValues))
    fun GetCapabilities(in_keyCollection: CValuesRef<*>?, inout_pValues: CValuesRef<*>?): Int = memScoped { GetCapabilities(in_keyCollection?.getPointer(this), inout_pValues?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a2b7fbcu, 0x3ad5u, 0x48bdu, 0xbbf10e6cfbd10807uL)
    }
}

interface ISideShowBulkCapabilitiesImpl : ISideShowCapabilitiesImpl {
    fun GetCapabilities(in_keyCollection: COpaquePointer?, inout_pValues: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3a2b7fbcu, 0x3ad5u, 0x48bdu, 0xbbf10e6cfbd10807uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3a2b7fbcu, 0x3ad5u, 0x48bdu, 0xbbf10e6cfbd10807uL), guidOf(0x535e1379u, 0xc09eu, 0x4a54u, 0xa511597bab3a72b8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISideShowBulkCapabilitiesImpl).GetCapability(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISideShowBulkCapabilitiesImpl).GetCapabilities(a0, a1) } },
            ))
        }
    }
}

private fun abiISideShowCapabilities_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISideShowCapabilities(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCapability(in_keyCapability: CPointer<*>?, inout_pValue: CPointer<*>?): Int = checkHresult(abiISideShowCapabilities_3(ptr, in_keyCapability, inout_pValue))
    fun GetCapability(in_keyCapability: CValuesRef<*>?, inout_pValue: CValuesRef<*>?): Int = memScoped { GetCapability(in_keyCapability?.getPointer(this), inout_pValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x535e1379u, 0xc09eu, 0x4a54u, 0xa511597bab3a72b8uL)
    }
}

interface ISideShowCapabilitiesImpl {
    fun GetCapability(in_keyCapability: COpaquePointer?, inout_pValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x535e1379u, 0xc09eu, 0x4a54u, 0xa511597bab3a72b8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x535e1379u, 0xc09eu, 0x4a54u, 0xa511597bab3a72b8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISideShowCapabilitiesImpl).GetCapability(a0, a1) } },
            ))
        }
    }
}

private fun abiISideShowCapabilitiesCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowCapabilitiesCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class ISideShowCapabilitiesCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(out_pdwCount: CPointer<*>?): Int = checkHresult(abiISideShowCapabilitiesCollection_3(ptr, out_pdwCount))
    fun GetCount(out_pdwCount: CValuesRef<*>?): Int = memScoped { GetCount(out_pdwCount?.getPointer(this)) }
    fun GetAt(in_dwIndex: UInt, out_ppCapabilities: CPointer<*>?): Int = checkHresult(abiISideShowCapabilitiesCollection_4(ptr, in_dwIndex, out_ppCapabilities))
    fun GetAt(in_dwIndex: UInt, out_ppCapabilities: CValuesRef<*>?): Int = memScoped { GetAt(in_dwIndex, out_ppCapabilities?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50305597u, 0x5e0du, 0x4ff7u, 0xb3af33d0d9bd52dduL)
    }
}

interface ISideShowCapabilitiesCollectionImpl {
    fun GetCount(out_pdwCount: COpaquePointer?): Int
    fun GetAt(in_dwIndex: UInt, out_ppCapabilities: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50305597u, 0x5e0du, 0x4ff7u, 0xb3af33d0d9bd52dduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50305597u, 0x5e0du, 0x4ff7u, 0xb3af33d0d9bd52dduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowCapabilitiesCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISideShowCapabilitiesCollectionImpl).GetAt(a0, a1) } },
            ))
        }
    }
}

private fun abiISideShowContent_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISideShowContent_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowContent_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISideShowContent(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetContent(in_pICapabilities: CPointer<*>?, out_pdwSize: CPointer<*>?, out_ppbData: CPointer<*>?): Int = checkHresult(abiISideShowContent_3(ptr, in_pICapabilities, out_pdwSize, out_ppbData))
    fun GetContent(in_pICapabilities: CValuesRef<*>?, out_pdwSize: CValuesRef<*>?, out_ppbData: CValuesRef<*>?): Int = memScoped { GetContent(in_pICapabilities?.getPointer(this), out_pdwSize?.getPointer(this), out_ppbData?.getPointer(this)) }
    fun get_ContentId(out_pcontentId: CPointer<*>?): Int = checkHresult(abiISideShowContent_4(ptr, out_pcontentId))
    fun get_ContentId(out_pcontentId: CValuesRef<*>?): Int = memScoped { get_ContentId(out_pcontentId?.getPointer(this)) }
    fun get_DifferentiateContent(out_pfDifferentiateContent: CPointer<*>?): Int = checkHresult(abiISideShowContent_5(ptr, out_pfDifferentiateContent))
    fun get_DifferentiateContent(out_pfDifferentiateContent: CValuesRef<*>?): Int = memScoped { get_DifferentiateContent(out_pfDifferentiateContent?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc18552edu, 0x74ffu, 0x4fecu, 0xbe074cfed29d4887uL)
    }
}

interface ISideShowContentImpl {
    fun GetContent(in_pICapabilities: COpaquePointer?, out_pdwSize: COpaquePointer?, out_ppbData: COpaquePointer?): Int
    fun get_ContentId(out_pcontentId: COpaquePointer?): Int
    fun get_DifferentiateContent(out_pfDifferentiateContent: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc18552edu, 0x74ffu, 0x4fecu, 0xbe074cfed29d4887uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc18552edu, 0x74ffu, 0x4fecu, 0xbe074cfed29d4887uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISideShowContentImpl).GetContent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowContentImpl).get_ContentId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowContentImpl).get_DifferentiateContent(a0) } },
            ))
        }
    }
}

private fun abiISideShowContentManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowContentManager_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISideShowContentManager_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISideShowContentManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowContentManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISideShowContentManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Add(in_pIContent: CPointer<*>?): Int = checkHresult(abiISideShowContentManager_3(ptr, in_pIContent))
    fun Add(in_pIContent: CValuesRef<*>?): Int = memScoped { Add(in_pIContent?.getPointer(this)) }
    fun Remove(in_contentId: UInt): Int = checkHresult(abiISideShowContentManager_4(ptr, in_contentId))
    fun RemoveAll(): Int = checkHresult(abiISideShowContentManager_5(ptr))
    fun SetEventSink(in_pIEvents: CPointer<*>?): Int = checkHresult(abiISideShowContentManager_6(ptr, in_pIEvents))
    fun SetEventSink(in_pIEvents: CValuesRef<*>?): Int = memScoped { SetEventSink(in_pIEvents?.getPointer(this)) }
    fun GetDeviceCapabilities(out_ppCollection: CPointer<*>?): Int = checkHresult(abiISideShowContentManager_7(ptr, out_ppCollection))
    fun GetDeviceCapabilities(out_ppCollection: CValuesRef<*>?): Int = memScoped { GetDeviceCapabilities(out_ppCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5d5b66bu, 0xeef9u, 0x41dbu, 0x8d7ee17c33ab10b0uL)
    }
}

interface ISideShowContentManagerImpl {
    fun Add(in_pIContent: COpaquePointer?): Int
    fun Remove(in_contentId: UInt): Int
    fun RemoveAll(): Int
    fun SetEventSink(in_pIEvents: COpaquePointer?): Int
    fun GetDeviceCapabilities(out_ppCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5d5b66bu, 0xeef9u, 0x41dbu, 0x8d7ee17c33ab10b0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa5d5b66bu, 0xeef9u, 0x41dbu, 0x8d7ee17c33ab10b0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowContentManagerImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISideShowContentManagerImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISideShowContentManagerImpl).RemoveAll() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowContentManagerImpl).SetEventSink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowContentManagerImpl).GetDeviceCapabilities(a0) } },
            ))
        }
    }
}

private fun abiISideShowEvents_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISideShowEvents_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiISideShowEvents_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowEvents_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISideShowEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ContentMissing(in_contentId: UInt, out_ppIContent: CPointer<*>?): Int = checkHresult(abiISideShowEvents_3(ptr, in_contentId, out_ppIContent))
    fun ContentMissing(in_contentId: UInt, out_ppIContent: CValuesRef<*>?): Int = memScoped { ContentMissing(in_contentId, out_ppIContent?.getPointer(this)) }
    fun ApplicationEvent(in_pICapabilities: CPointer<*>?, in_dwEventId: UInt, in_dwEventSize: UInt, in_pbEventData: CPointer<*>?): Int = checkHresult(abiISideShowEvents_4(ptr, in_pICapabilities, in_dwEventId, in_dwEventSize, in_pbEventData))
    fun ApplicationEvent(in_pICapabilities: CValuesRef<*>?, in_dwEventId: UInt, in_dwEventSize: UInt, in_pbEventData: CValuesRef<*>?): Int = memScoped { ApplicationEvent(in_pICapabilities?.getPointer(this), in_dwEventId, in_dwEventSize, in_pbEventData?.getPointer(this)) }
    fun DeviceAdded(in_pIDevice: CPointer<*>?): Int = checkHresult(abiISideShowEvents_5(ptr, in_pIDevice))
    fun DeviceAdded(in_pIDevice: CValuesRef<*>?): Int = memScoped { DeviceAdded(in_pIDevice?.getPointer(this)) }
    fun DeviceRemoved(in_pIDevice: CPointer<*>?): Int = checkHresult(abiISideShowEvents_6(ptr, in_pIDevice))
    fun DeviceRemoved(in_pIDevice: CValuesRef<*>?): Int = memScoped { DeviceRemoved(in_pIDevice?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61feca4cu, 0xdeb4u, 0x4a7eu, 0x8d7551f1132d615buL)
    }
}

interface ISideShowEventsImpl {
    fun ContentMissing(in_contentId: UInt, out_ppIContent: COpaquePointer?): Int
    fun ApplicationEvent(in_pICapabilities: COpaquePointer?, in_dwEventId: UInt, in_dwEventSize: UInt, in_pbEventData: COpaquePointer?): Int
    fun DeviceAdded(in_pIDevice: COpaquePointer?): Int
    fun DeviceRemoved(in_pIDevice: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61feca4cu, 0xdeb4u, 0x4a7eu, 0x8d7551f1132d615buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x61feca4cu, 0xdeb4u, 0x4a7eu, 0x8d7551f1132d615buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISideShowEventsImpl).ContentMissing(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISideShowEventsImpl).ApplicationEvent(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowEventsImpl).DeviceAdded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowEventsImpl).DeviceRemoved(a0) } },
            ))
        }
    }
}

private fun abiISideShowKeyCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowKeyCollection_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISideShowKeyCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISideShowKeyCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowKeyCollection_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISideShowKeyCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Add(Key: CPointer<*>?): Int = checkHresult(abiISideShowKeyCollection_3(ptr, Key))
    fun Add(Key: CValuesRef<*>?): Int = memScoped { Add(Key?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiISideShowKeyCollection_4(ptr))
    fun GetAt(dwIndex: UInt, pKey: CPointer<*>?): Int = checkHresult(abiISideShowKeyCollection_5(ptr, dwIndex, pKey))
    fun GetAt(dwIndex: UInt, pKey: CValuesRef<*>?): Int = memScoped { GetAt(dwIndex, pKey?.getPointer(this)) }
    fun GetCount(pcElems: CPointer<*>?): Int = checkHresult(abiISideShowKeyCollection_6(ptr, pcElems))
    fun GetCount(pcElems: CValuesRef<*>?): Int = memScoped { GetCount(pcElems?.getPointer(this)) }
    fun RemoveAt(dwIndex: UInt): Int = checkHresult(abiISideShowKeyCollection_7(ptr, dwIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45473bcu, 0xa37bu, 0x4957u, 0xb14468105411ed8euL)
    }
}

interface ISideShowKeyCollectionImpl {
    fun Add(Key: COpaquePointer?): Int
    fun Clear(): Int
    fun GetAt(dwIndex: UInt, pKey: COpaquePointer?): Int
    fun GetCount(pcElems: COpaquePointer?): Int
    fun RemoveAt(dwIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45473bcu, 0xa37bu, 0x4957u, 0xb14468105411ed8euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x45473bcu, 0xa37bu, 0x4957u, 0xb14468105411ed8euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowKeyCollectionImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISideShowKeyCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISideShowKeyCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowKeyCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISideShowKeyCollectionImpl).RemoveAt(a0) } },
            ))
        }
    }
}

private fun abiISideShowNotification_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowNotification_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISideShowNotification_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowNotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowNotification_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowNotification_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowNotification_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowNotification_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowNotification_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowNotification_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISideShowNotification(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_NotificationId(out_pNotificationId: CPointer<*>?): Int = checkHresult(abiISideShowNotification_3(ptr, out_pNotificationId))
    fun get_NotificationId(out_pNotificationId: CValuesRef<*>?): Int = memScoped { get_NotificationId(out_pNotificationId?.getPointer(this)) }
    fun put_NotificationId(in_notificationId: UInt): Int = checkHresult(abiISideShowNotification_4(ptr, in_notificationId))
    fun get_Title(out_ppwszTitle: CPointer<*>?): Int = checkHresult(abiISideShowNotification_5(ptr, out_ppwszTitle))
    fun get_Title(out_ppwszTitle: CValuesRef<*>?): Int = memScoped { get_Title(out_ppwszTitle?.getPointer(this)) }
    fun put_Title(in_pwszTitle: CPointer<*>?): Int = checkHresult(abiISideShowNotification_6(ptr, in_pwszTitle))
    fun put_Title(in_pwszTitle: CValuesRef<*>?): Int = memScoped { put_Title(in_pwszTitle?.getPointer(this)) }
    fun get_Message(out_ppwszMessage: CPointer<*>?): Int = checkHresult(abiISideShowNotification_7(ptr, out_ppwszMessage))
    fun get_Message(out_ppwszMessage: CValuesRef<*>?): Int = memScoped { get_Message(out_ppwszMessage?.getPointer(this)) }
    fun put_Message(in_pwszMessage: CPointer<*>?): Int = checkHresult(abiISideShowNotification_8(ptr, in_pwszMessage))
    fun put_Message(in_pwszMessage: CValuesRef<*>?): Int = memScoped { put_Message(in_pwszMessage?.getPointer(this)) }
    fun get_Image(out_phIcon: CPointer<*>?): Int = checkHresult(abiISideShowNotification_9(ptr, out_phIcon))
    fun get_Image(out_phIcon: CValuesRef<*>?): Int = memScoped { get_Image(out_phIcon?.getPointer(this)) }
    fun put_Image(in_hIcon: CPointer<*>?): Int = checkHresult(abiISideShowNotification_10(ptr, in_hIcon))
    fun put_Image(in_hIcon: CValuesRef<*>?): Int = memScoped { put_Image(in_hIcon?.getPointer(this)) }
    fun get_ExpirationTime(out_pTime: CPointer<*>?): Int = checkHresult(abiISideShowNotification_11(ptr, out_pTime))
    fun get_ExpirationTime(out_pTime: CValuesRef<*>?): Int = memScoped { get_ExpirationTime(out_pTime?.getPointer(this)) }
    fun put_ExpirationTime(in_pTime: CPointer<*>?): Int = checkHresult(abiISideShowNotification_12(ptr, in_pTime))
    fun put_ExpirationTime(in_pTime: CValuesRef<*>?): Int = memScoped { put_ExpirationTime(in_pTime?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c93300u, 0x8ab2u, 0x41c5u, 0x9b7946127a30e148uL)
    }
}

interface ISideShowNotificationImpl {
    fun get_NotificationId(out_pNotificationId: COpaquePointer?): Int
    fun put_NotificationId(in_notificationId: UInt): Int
    fun get_Title(out_ppwszTitle: COpaquePointer?): Int
    fun put_Title(in_pwszTitle: COpaquePointer?): Int
    fun get_Message(out_ppwszMessage: COpaquePointer?): Int
    fun put_Message(in_pwszMessage: COpaquePointer?): Int
    fun get_Image(out_phIcon: COpaquePointer?): Int
    fun put_Image(in_hIcon: COpaquePointer?): Int
    fun get_ExpirationTime(out_pTime: COpaquePointer?): Int
    fun put_ExpirationTime(in_pTime: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c93300u, 0x8ab2u, 0x41c5u, 0x9b7946127a30e148uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3c93300u, 0x8ab2u, 0x41c5u, 0x9b7946127a30e148uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationImpl).get_NotificationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISideShowNotificationImpl).put_NotificationId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationImpl).put_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationImpl).get_Message(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationImpl).put_Message(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationImpl).get_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationImpl).put_Image(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationImpl).get_ExpirationTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationImpl).put_ExpirationTime(a0) } },
            ))
        }
    }
}

private fun abiISideShowNotificationManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowNotificationManager_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISideShowNotificationManager_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class ISideShowNotificationManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Show(in_pINotification: CPointer<*>?): Int = checkHresult(abiISideShowNotificationManager_3(ptr, in_pINotification))
    fun Show(in_pINotification: CValuesRef<*>?): Int = memScoped { Show(in_pINotification?.getPointer(this)) }
    fun Revoke(in_notificationId: UInt): Int = checkHresult(abiISideShowNotificationManager_4(ptr, in_notificationId))
    fun RevokeAll(): Int = checkHresult(abiISideShowNotificationManager_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63cea909u, 0xf2b9u, 0x4302u, 0xb5e1c68e6d9ab833uL)
    }
}

interface ISideShowNotificationManagerImpl {
    fun Show(in_pINotification: COpaquePointer?): Int
    fun Revoke(in_notificationId: UInt): Int
    fun RevokeAll(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63cea909u, 0xf2b9u, 0x4302u, 0xb5e1c68e6d9ab833uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x63cea909u, 0xf2b9u, 0x4302u, 0xb5e1c68e6d9ab833uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationManagerImpl).Show(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISideShowNotificationManagerImpl).Revoke(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISideShowNotificationManagerImpl).RevokeAll() } },
            ))
        }
    }
}

private fun abiISideShowPropVariantCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowPropVariantCollection_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISideShowPropVariantCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISideShowPropVariantCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISideShowPropVariantCollection_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISideShowPropVariantCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Add(pValue: CPointer<*>?): Int = checkHresult(abiISideShowPropVariantCollection_3(ptr, pValue))
    fun Add(pValue: CValuesRef<*>?): Int = memScoped { Add(pValue?.getPointer(this)) }
    fun Clear(): Int = checkHresult(abiISideShowPropVariantCollection_4(ptr))
    fun GetAt(dwIndex: UInt, pValue: CPointer<*>?): Int = checkHresult(abiISideShowPropVariantCollection_5(ptr, dwIndex, pValue))
    fun GetAt(dwIndex: UInt, pValue: CValuesRef<*>?): Int = memScoped { GetAt(dwIndex, pValue?.getPointer(this)) }
    fun GetCount(pcElems: CPointer<*>?): Int = checkHresult(abiISideShowPropVariantCollection_6(ptr, pcElems))
    fun GetCount(pcElems: CValuesRef<*>?): Int = memScoped { GetCount(pcElems?.getPointer(this)) }
    fun RemoveAt(dwIndex: UInt): Int = checkHresult(abiISideShowPropVariantCollection_7(ptr, dwIndex))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ea7a549u, 0x7bffu, 0x4aaeu, 0xbab022d43111de49uL)
    }
}

interface ISideShowPropVariantCollectionImpl {
    fun Add(pValue: COpaquePointer?): Int
    fun Clear(): Int
    fun GetAt(dwIndex: UInt, pValue: COpaquePointer?): Int
    fun GetCount(pcElems: COpaquePointer?): Int
    fun RemoveAt(dwIndex: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ea7a549u, 0x7bffu, 0x4aaeu, 0xbab022d43111de49uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2ea7a549u, 0x7bffu, 0x4aaeu, 0xbab022d43111de49uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowPropVariantCollectionImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISideShowPropVariantCollectionImpl).Clear() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISideShowPropVariantCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISideShowPropVariantCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISideShowPropVariantCollectionImpl).RemoveAt(a0) } },
            ))
        }
    }
}

private fun abiISideShowSession_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISideShowSession_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISideShowSession(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterContent(in_applicationId: CPointer<*>?, in_endpointId: CPointer<*>?, out_ppIContent: CPointer<*>?): Int = checkHresult(abiISideShowSession_3(ptr, in_applicationId, in_endpointId, out_ppIContent))
    fun RegisterContent(in_applicationId: CValuesRef<*>?, in_endpointId: CValuesRef<*>?, out_ppIContent: CValuesRef<*>?): Int = memScoped { RegisterContent(in_applicationId?.getPointer(this), in_endpointId?.getPointer(this), out_ppIContent?.getPointer(this)) }
    fun RegisterNotifications(in_applicationId: CPointer<*>?, out_ppINotification: CPointer<*>?): Int = checkHresult(abiISideShowSession_4(ptr, in_applicationId, out_ppINotification))
    fun RegisterNotifications(in_applicationId: CValuesRef<*>?, out_ppINotification: CValuesRef<*>?): Int = memScoped { RegisterNotifications(in_applicationId?.getPointer(this), out_ppINotification?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe22331eeu, 0x9e7du, 0x4922u, 0x9fc2ab7aa41ce491uL)
    }
}

interface ISideShowSessionImpl {
    fun RegisterContent(in_applicationId: COpaquePointer?, in_endpointId: COpaquePointer?, out_ppIContent: COpaquePointer?): Int
    fun RegisterNotifications(in_applicationId: COpaquePointer?, out_ppINotification: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe22331eeu, 0x9e7du, 0x4922u, 0x9fc2ab7aa41ce491uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe22331eeu, 0x9e7du, 0x4922u, 0x9fc2ab7aa41ce491uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISideShowSessionImpl).RegisterContent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISideShowSessionImpl).RegisterNotifications(a0, a1) } },
            ))
        }
    }
}

class NEW_EVENT_DATA_AVAILABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var cbNewEventDataAvailable: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias SCF_BUTTON_IDS = Int

const val SCF_BUTTON_MENU: Int = 1

const val SCF_BUTTON_SELECT: Int = 2

const val SCF_BUTTON_UP: Int = 3

const val SCF_BUTTON_DOWN: Int = 4

const val SCF_BUTTON_LEFT: Int = 5

const val SCF_BUTTON_RIGHT: Int = 6

const val SCF_BUTTON_PLAY: Int = 7

const val SCF_BUTTON_PAUSE: Int = 8

const val SCF_BUTTON_FASTFORWARD: Int = 9

const val SCF_BUTTON_REWIND: Int = 10

const val SCF_BUTTON_STOP: Int = 11

const val SCF_BUTTON_BACK: Int = 65280

class SCF_CONTEXTMENU_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var PreviousPage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TargetPage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PreviousItemId: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var MenuPage: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MenuItemId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SCF_EVENT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var PreviousPage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TargetPage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias SCF_EVENT_IDS = Int

const val SCF_EVENT_NAVIGATION: Int = 1

const val SCF_EVENT_MENUACTION: Int = 2

const val SCF_EVENT_CONTEXTMENU: Int = 3

class SCF_MENUACTION_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var PreviousPage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TargetPage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Button: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ItemId: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class SCF_NAVIGATION_EVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var PreviousPage: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TargetPage: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Button: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias SIDESHOW_COLOR_TYPE = Int

const val SIDESHOW_COLOR_TYPE_COLOR: Int = 0

const val SIDESHOW_COLOR_TYPE_GREYSCALE: Int = 1

const val SIDESHOW_COLOR_TYPE_BLACK_AND_WHITE: Int = 2

typealias SIDESHOW_SCREEN_TYPE = Int

const val SIDESHOW_SCREEN_TYPE_BITMAP: Int = 0

const val SIDESHOW_SCREEN_TYPE_TEXT: Int = 1

val SideShowKeyCollection: CValue<GUID> get() = guidOf(0xdfbbdbf8u, 0x18deu, 0x49b8u, 0x83dcebc727c62d94uL)

val SideShowNotification: CValue<GUID> get() = guidOf(0xce3e86fu, 0xd5cdu, 0x4525u, 0xa7661abab1a752f5uL)

val SideShowPropVariantCollection: CValue<GUID> get() = guidOf(0xe640f415u, 0x539eu, 0x4923u, 0x96cd5f093bc250cduL)

val SideShowSession: CValue<GUID> get() = guidOf(0xe20543b9u, 0xf785u, 0x4ea2u, 0x981ec4ffa76bbc7cuL)

