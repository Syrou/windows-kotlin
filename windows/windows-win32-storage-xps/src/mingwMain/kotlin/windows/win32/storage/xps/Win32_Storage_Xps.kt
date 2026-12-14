@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.xps

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(12)

const val XPS_E_SIGREQUESTID_DUP: Int = -2142108795

const val XPS_E_PACKAGE_NOT_OPENED: Int = -2142108794

const val XPS_E_PACKAGE_ALREADY_OPENED: Int = -2142108793

const val XPS_E_SIGNATUREID_DUP: Int = -2142108792

const val XPS_E_MARKUP_COMPATIBILITY_ELEMENTS: Int = -2142108791

const val XPS_E_OBJECT_DETACHED: Int = -2142108790

const val XPS_E_INVALID_SIGNATUREBLOCK_MARKUP: Int = -2142108789

const val XPS_E_INVALID_NUMBER_OF_POINTS_IN_CURVE_SEGMENTS: Int = -2142108160

const val XPS_E_ABSOLUTE_REFERENCE: Int = -2142108159

const val XPS_E_INVALID_NUMBER_OF_COLOR_CHANNELS: Int = -2142108158

const val XPS_E_INVALID_LANGUAGE: Int = -2142109696

const val XPS_E_INVALID_NAME: Int = -2142109695

const val XPS_E_INVALID_RESOURCE_KEY: Int = -2142109694

const val XPS_E_INVALID_PAGE_SIZE: Int = -2142109693

const val XPS_E_INVALID_BLEED_BOX: Int = -2142109692

const val XPS_E_INVALID_THUMBNAIL_IMAGE_TYPE: Int = -2142109691

const val XPS_E_INVALID_LOOKUP_TYPE: Int = -2142109690

const val XPS_E_INVALID_FLOAT: Int = -2142109689

const val XPS_E_UNEXPECTED_CONTENT_TYPE: Int = -2142109688

const val XPS_E_INVALID_FONT_URI: Int = -2142109686

const val XPS_E_INVALID_CONTENT_BOX: Int = -2142109685

const val XPS_E_INVALID_MARKUP: Int = -2142109684

const val XPS_E_INVALID_XML_ENCODING: Int = -2142109683

const val XPS_E_INVALID_CONTENT_TYPE: Int = -2142109682

const val XPS_E_INVALID_OBFUSCATED_FONT_URI: Int = -2142109681

const val XPS_E_UNEXPECTED_RELATIONSHIP_TYPE: Int = -2142109680

const val XPS_E_UNEXPECTED_RESTRICTED_FONT_RELATIONSHIP: Int = -2142109679

const val XPS_E_MISSING_NAME: Int = -2142109440

const val XPS_E_MISSING_LOOKUP: Int = -2142109439

const val XPS_E_MISSING_GLYPHS: Int = -2142109438

const val XPS_E_MISSING_SEGMENT_DATA: Int = -2142109437

const val XPS_E_MISSING_COLORPROFILE: Int = -2142109436

const val XPS_E_MISSING_RELATIONSHIP_TARGET: Int = -2142109435

const val XPS_E_MISSING_RESOURCE_RELATIONSHIP: Int = -2142109434

const val XPS_E_MISSING_FONTURI: Int = -2142109433

const val XPS_E_MISSING_DOCUMENTSEQUENCE_RELATIONSHIP: Int = -2142109432

const val XPS_E_MISSING_DOCUMENT: Int = -2142109431

const val XPS_E_MISSING_REFERRED_DOCUMENT: Int = -2142109430

const val XPS_E_MISSING_REFERRED_PAGE: Int = -2142109429

const val XPS_E_MISSING_PAGE_IN_DOCUMENT: Int = -2142109428

const val XPS_E_MISSING_PAGE_IN_PAGEREFERENCE: Int = -2142109427

const val XPS_E_MISSING_IMAGE_IN_IMAGEBRUSH: Int = -2142109426

const val XPS_E_MISSING_RESOURCE_KEY: Int = -2142109425

const val XPS_E_MISSING_PART_REFERENCE: Int = -2142109424

const val XPS_E_MISSING_RESTRICTED_FONT_RELATIONSHIP: Int = -2142109423

const val XPS_E_MISSING_DISCARDCONTROL: Int = -2142109422

const val XPS_E_MISSING_PART_STREAM: Int = -2142109421

const val XPS_E_UNAVAILABLE_PACKAGE: Int = -2142109420

const val XPS_E_DUPLICATE_RESOURCE_KEYS: Int = -2142109184

const val XPS_E_MULTIPLE_RESOURCES: Int = -2142109183

const val XPS_E_MULTIPLE_DOCUMENTSEQUENCE_RELATIONSHIPS: Int = -2142109182

const val XPS_E_MULTIPLE_THUMBNAILS_ON_PAGE: Int = -2142109181

const val XPS_E_MULTIPLE_THUMBNAILS_ON_PACKAGE: Int = -2142109180

const val XPS_E_MULTIPLE_PRINTTICKETS_ON_PAGE: Int = -2142109179

const val XPS_E_MULTIPLE_PRINTTICKETS_ON_DOCUMENT: Int = -2142109178

const val XPS_E_MULTIPLE_PRINTTICKETS_ON_DOCUMENTSEQUENCE: Int = -2142109177

const val XPS_E_MULTIPLE_REFERENCES_TO_PART: Int = -2142109176

const val XPS_E_DUPLICATE_NAMES: Int = -2142109175

const val XPS_E_STRING_TOO_LONG: Int = -2142108928

const val XPS_E_TOO_MANY_INDICES: Int = -2142108927

const val XPS_E_MAPPING_OUT_OF_ORDER: Int = -2142108926

const val XPS_E_MAPPING_OUTSIDE_STRING: Int = -2142108925

const val XPS_E_MAPPING_OUTSIDE_INDICES: Int = -2142108924

const val XPS_E_CARET_OUTSIDE_STRING: Int = -2142108923

const val XPS_E_CARET_OUT_OF_ORDER: Int = -2142108922

const val XPS_E_ODD_BIDILEVEL: Int = -2142108921

const val XPS_E_ONE_TO_ONE_MAPPING_EXPECTED: Int = -2142108920

const val XPS_E_RESTRICTED_FONT_NOT_OBFUSCATED: Int = -2142108919

const val XPS_E_NEGATIVE_FLOAT: Int = -2142108918

const val XPS_E_XKEY_ATTR_PRESENT_OUTSIDE_RES_DICT: Int = -2142108672

const val XPS_E_DICTIONARY_ITEM_NAMED: Int = -2142108671

const val XPS_E_NESTED_REMOTE_DICTIONARY: Int = -2142108670

const val XPS_E_INDEX_OUT_OF_RANGE: Int = -2142108416

const val XPS_E_VISUAL_CIRCULAR_REF: Int = -2142108415

const val XPS_E_NO_CUSTOM_OBJECTS: Int = -2142108414

const val XPS_E_ALREADY_OWNED: Int = -2142108413

const val XPS_E_RESOURCE_NOT_OWNED: Int = -2142108412

const val XPS_E_UNEXPECTED_COLORPROFILE: Int = -2142108411

const val XPS_E_COLOR_COMPONENT_OUT_OF_RANGE: Int = -2142108410

const val XPS_E_BOTH_PATHFIGURE_AND_ABBR_SYNTAX_PRESENT: Int = -2142108409

const val XPS_E_BOTH_RESOURCE_AND_SOURCEATTR_PRESENT: Int = -2142108408

const val XPS_E_BLEED_BOX_PAGE_DIMENSIONS_NOT_IN_SYNC: Int = -2142108407

const val XPS_E_RELATIONSHIP_EXTERNAL: Int = -2142108406

const val XPS_E_NOT_ENOUGH_GRADIENT_STOPS: Int = -2142108405

const val XPS_E_PACKAGE_WRITER_NOT_CLOSED: Int = -2142108404

fun DeviceCapabilitiesA(pDevice: CPointer<*>?, pPort: CPointer<*>?, fwCapability: UShort, pOutput: CPointer<*>?, pDevMode: CPointer<*>?): Int = proc(procs, 0, "winspool.drv", "DeviceCapabilitiesA").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pDevice), address(pPort), fwCapability.toInt(), address(pOutput), address(pDevMode))

fun DeviceCapabilitiesA(pDevice: CValuesRef<*>?, pPort: CValuesRef<*>?, fwCapability: UShort, pOutput: CValuesRef<*>?, pDevMode: CValuesRef<*>?): Int = memScoped { DeviceCapabilitiesA(pDevice?.getPointer(this), pPort?.getPointer(this), fwCapability, pOutput?.getPointer(this), pDevMode?.getPointer(this)) }

fun DeviceCapabilitiesW(pDevice: CPointer<*>?, pPort: CPointer<*>?, fwCapability: UShort, pOutput: CPointer<*>?, pDevMode: CPointer<*>?): Int = proc(procs, 1, "winspool.drv", "DeviceCapabilitiesW").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pDevice), address(pPort), fwCapability.toInt(), address(pOutput), address(pDevMode))

fun DeviceCapabilitiesW(pDevice: CValuesRef<*>?, pPort: CValuesRef<*>?, fwCapability: UShort, pOutput: CValuesRef<*>?, pDevMode: CValuesRef<*>?): Int = memScoped { DeviceCapabilitiesW(pDevice?.getPointer(this), pPort?.getPointer(this), fwCapability, pOutput?.getPointer(this), pDevMode?.getPointer(this)) }

fun Escape(hdc: CPointer<*>?, iEscape: Int, cjIn: Int, pvIn: CPointer<*>?, pvOut: CPointer<*>?): Int = proc(procs, 2, "GDI32.dll", "Escape").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(hdc), iEscape, cjIn, address(pvIn), address(pvOut))

fun Escape(hdc: CValuesRef<*>?, iEscape: Int, cjIn: Int, pvIn: CValuesRef<*>?, pvOut: CValuesRef<*>?): Int = memScoped { Escape(hdc?.getPointer(this), iEscape, cjIn, pvIn?.getPointer(this), pvOut?.getPointer(this)) }

fun ExtEscape(hdc: CPointer<*>?, iEscape: Int, cjInput: Int, lpInData: CPointer<*>?, cjOutput: Int, lpOutData: CPointer<*>?): Int = proc(procs, 3, "GDI32.dll", "ExtEscape").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(hdc), iEscape, cjInput, address(lpInData), cjOutput, address(lpOutData))

fun ExtEscape(hdc: CValuesRef<*>?, iEscape: Int, cjInput: Int, lpInData: CValuesRef<*>?, cjOutput: Int, lpOutData: CValuesRef<*>?): Int = memScoped { ExtEscape(hdc?.getPointer(this), iEscape, cjInput, lpInData?.getPointer(this), cjOutput, lpOutData?.getPointer(this)) }

fun StartDocA(hdc: CPointer<*>?, lpdi: CPointer<*>?): Int = proc(procs, 4, "GDI32.dll", "StartDocA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpdi))

fun StartDocA(hdc: CValuesRef<*>?, lpdi: CValuesRef<*>?): Int = memScoped { StartDocA(hdc?.getPointer(this), lpdi?.getPointer(this)) }

fun StartDocW(hdc: CPointer<*>?, lpdi: CPointer<*>?): Int = proc(procs, 5, "GDI32.dll", "StartDocW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(lpdi))

fun StartDocW(hdc: CValuesRef<*>?, lpdi: CValuesRef<*>?): Int = memScoped { StartDocW(hdc?.getPointer(this), lpdi?.getPointer(this)) }

fun EndDoc(hdc: CPointer<*>?): Int = proc(procs, 6, "GDI32.dll", "EndDoc").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun EndDoc(hdc: CValuesRef<*>?): Int = memScoped { EndDoc(hdc?.getPointer(this)) }

fun StartPage(hdc: CPointer<*>?): Int = proc(procs, 7, "GDI32.dll", "StartPage").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun StartPage(hdc: CValuesRef<*>?): Int = memScoped { StartPage(hdc?.getPointer(this)) }

fun EndPage(hdc: CPointer<*>?): Int = proc(procs, 8, "GDI32.dll", "EndPage").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun EndPage(hdc: CValuesRef<*>?): Int = memScoped { EndPage(hdc?.getPointer(this)) }

fun AbortDoc(hdc: CPointer<*>?): Int = proc(procs, 9, "GDI32.dll", "AbortDoc").toCPointer<CFunction<(Long) -> Int>>()!!(address(hdc))

fun AbortDoc(hdc: CValuesRef<*>?): Int = memScoped { AbortDoc(hdc?.getPointer(this)) }

fun SetAbortProc(hdc: CPointer<*>?, proc0: CPointer<*>?): Int = proc(procs, 10, "GDI32.dll", "SetAbortProc").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hdc), address(proc0))

fun SetAbortProc(hdc: CValuesRef<*>?, proc0: CValuesRef<*>?): Int = memScoped { SetAbortProc(hdc?.getPointer(this), proc0?.getPointer(this)) }

fun PrintWindow(hwnd: CPointer<*>?, hdcBlt: CPointer<*>?, nFlags: UInt): Int = proc(procs, 11, "USER32.dll", "PrintWindow").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hwnd), address(hdcBlt), nFlags.toInt())

fun PrintWindow(hwnd: CValuesRef<*>?, hdcBlt: CValuesRef<*>?, nFlags: UInt): Int = memScoped { PrintWindow(hwnd?.getPointer(this), hdcBlt?.getPointer(this), nFlags) }

class DOCINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lpszDocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var fwType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DOCINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var cbSize: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lpszDocName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpszOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszDatatype: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var fwType: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
}

class DRAWPATRECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val ptPosition: platform.windows.POINT get() = memberAt(0L)
    val ptSize: platform.windows.POINT get() = memberAt(8L)
    var wStyle: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var wPattern: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

private fun abiIXpsDocumentPackageTarget_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsDocumentPackageTarget_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsDocumentPackageTarget_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsDocumentPackageTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetXpsOMPackageWriter(documentSequencePartName: CPointer<*>?, discardControlPartName: CPointer<*>?, packageWriter: CPointer<*>?): Int = checkHresult(abiIXpsDocumentPackageTarget_3(ptr, documentSequencePartName, discardControlPartName, packageWriter))
    fun GetXpsOMPackageWriter(documentSequencePartName: CValuesRef<*>?, discardControlPartName: CValuesRef<*>?, packageWriter: CValuesRef<*>?): Int = memScoped { GetXpsOMPackageWriter(documentSequencePartName?.getPointer(this), discardControlPartName?.getPointer(this), packageWriter?.getPointer(this)) }
    fun GetXpsOMFactory(xpsFactory: CPointer<*>?): Int = checkHresult(abiIXpsDocumentPackageTarget_4(ptr, xpsFactory))
    fun GetXpsOMFactory(xpsFactory: CValuesRef<*>?): Int = memScoped { GetXpsOMFactory(xpsFactory?.getPointer(this)) }
    fun GetXpsType(documentType: CPointer<*>?): Int = checkHresult(abiIXpsDocumentPackageTarget_5(ptr, documentType))
    fun GetXpsType(documentType: CValuesRef<*>?): Int = memScoped { GetXpsType(documentType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b0b6d38u, 0x53adu, 0x41dau, 0xb212d37637a6714euL)
    }
}

interface IXpsDocumentPackageTargetImpl {
    fun GetXpsOMPackageWriter(documentSequencePartName: COpaquePointer?, discardControlPartName: COpaquePointer?, packageWriter: COpaquePointer?): Int
    fun GetXpsOMFactory(xpsFactory: COpaquePointer?): Int
    fun GetXpsType(documentType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b0b6d38u, 0x53adu, 0x41dau, 0xb212d37637a6714euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3b0b6d38u, 0x53adu, 0x41dau, 0xb212d37637a6714euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsDocumentPackageTargetImpl).GetXpsOMPackageWriter(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentPackageTargetImpl).GetXpsOMFactory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentPackageTargetImpl).GetXpsType(a0) } },
            ))
        }
    }
}

private fun abiIXpsDocumentPackageTarget3D_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIXpsDocumentPackageTarget3D_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsDocumentPackageTarget3D(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetXpsOMPackageWriter3D(documentSequencePartName: CPointer<*>?, discardControlPartName: CPointer<*>?, modelPartName: CPointer<*>?, modelData: CPointer<*>?, packageWriter: CPointer<*>?): Int = checkHresult(abiIXpsDocumentPackageTarget3D_3(ptr, documentSequencePartName, discardControlPartName, modelPartName, modelData, packageWriter))
    fun GetXpsOMPackageWriter3D(documentSequencePartName: CValuesRef<*>?, discardControlPartName: CValuesRef<*>?, modelPartName: CValuesRef<*>?, modelData: CValuesRef<*>?, packageWriter: CValuesRef<*>?): Int = memScoped { GetXpsOMPackageWriter3D(documentSequencePartName?.getPointer(this), discardControlPartName?.getPointer(this), modelPartName?.getPointer(this), modelData?.getPointer(this), packageWriter?.getPointer(this)) }
    fun GetXpsOMFactory(xpsFactory: CPointer<*>?): Int = checkHresult(abiIXpsDocumentPackageTarget3D_4(ptr, xpsFactory))
    fun GetXpsOMFactory(xpsFactory: CValuesRef<*>?): Int = memScoped { GetXpsOMFactory(xpsFactory?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60ba71b8u, 0x3101u, 0x4984u, 0x9199f4ea775ff01duL)
    }
}

interface IXpsDocumentPackageTarget3DImpl {
    fun GetXpsOMPackageWriter3D(documentSequencePartName: COpaquePointer?, discardControlPartName: COpaquePointer?, modelPartName: COpaquePointer?, modelData: COpaquePointer?, packageWriter: COpaquePointer?): Int
    fun GetXpsOMFactory(xpsFactory: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60ba71b8u, 0x3101u, 0x4984u, 0x9199f4ea775ff01duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x60ba71b8u, 0x3101u, 0x4984u, 0x9199f4ea775ff01duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IXpsDocumentPackageTarget3DImpl).GetXpsOMPackageWriter3D(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsDocumentPackageTarget3DImpl).GetXpsOMFactory(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMBrush_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMBrush_6(self: COpaquePointer?, a0: Float): Int = method(self, 6).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

open class IXpsOMBrush(ptr: COpaquePointer) : IXpsOMShareable(ptr) {
    fun GetOpacity(opacity: CPointer<*>?): Int = checkHresult(abiIXpsOMBrush_5(ptr, opacity))
    fun GetOpacity(opacity: CValuesRef<*>?): Int = memScoped { GetOpacity(opacity?.getPointer(this)) }
    fun SetOpacity(opacity: Float): Int = checkHresult(abiIXpsOMBrush_6(ptr, opacity))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56a3f80cu, 0xea4cu, 0x4187u, 0xa57ba2a473b2b42buL)
    }
}

interface IXpsOMBrushImpl : IXpsOMShareableImpl {
    fun GetOpacity(opacity: COpaquePointer?): Int
    fun SetOpacity(opacity: Float): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56a3f80cu, 0xea4cu, 0x4187u, 0xa57ba2a473b2b42buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56a3f80cu, 0xea4cu, 0x4187u, 0xa57ba2a473b2b42buL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMBrushImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMBrushImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMBrushImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMBrushImpl).SetOpacity(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMCanvas_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_32(self: COpaquePointer?, a0: Int): Int = method(self, 32).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMCanvas_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCanvas_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMCanvas(ptr: COpaquePointer) : IXpsOMVisual(ptr) {
    fun GetVisuals(visuals: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_30(ptr, visuals))
    fun GetVisuals(visuals: CValuesRef<*>?): Int = memScoped { GetVisuals(visuals?.getPointer(this)) }
    fun GetUseAliasedEdgeMode(useAliasedEdgeMode: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_31(ptr, useAliasedEdgeMode))
    fun GetUseAliasedEdgeMode(useAliasedEdgeMode: CValuesRef<*>?): Int = memScoped { GetUseAliasedEdgeMode(useAliasedEdgeMode?.getPointer(this)) }
    fun SetUseAliasedEdgeMode(useAliasedEdgeMode: Int): Int = checkHresult(abiIXpsOMCanvas_32(ptr, useAliasedEdgeMode))
    fun GetAccessibilityShortDescription(shortDescription: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_33(ptr, shortDescription))
    fun GetAccessibilityShortDescription(shortDescription: CValuesRef<*>?): Int = memScoped { GetAccessibilityShortDescription(shortDescription?.getPointer(this)) }
    fun SetAccessibilityShortDescription(shortDescription: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_34(ptr, shortDescription))
    fun SetAccessibilityShortDescription(shortDescription: CValuesRef<*>?): Int = memScoped { SetAccessibilityShortDescription(shortDescription?.getPointer(this)) }
    fun GetAccessibilityLongDescription(longDescription: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_35(ptr, longDescription))
    fun GetAccessibilityLongDescription(longDescription: CValuesRef<*>?): Int = memScoped { GetAccessibilityLongDescription(longDescription?.getPointer(this)) }
    fun SetAccessibilityLongDescription(longDescription: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_36(ptr, longDescription))
    fun SetAccessibilityLongDescription(longDescription: CValuesRef<*>?): Int = memScoped { SetAccessibilityLongDescription(longDescription?.getPointer(this)) }
    fun GetDictionary(resourceDictionary: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_37(ptr, resourceDictionary))
    fun GetDictionary(resourceDictionary: CValuesRef<*>?): Int = memScoped { GetDictionary(resourceDictionary?.getPointer(this)) }
    fun GetDictionaryLocal(resourceDictionary: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_38(ptr, resourceDictionary))
    fun GetDictionaryLocal(resourceDictionary: CValuesRef<*>?): Int = memScoped { GetDictionaryLocal(resourceDictionary?.getPointer(this)) }
    fun SetDictionaryLocal(resourceDictionary: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_39(ptr, resourceDictionary))
    fun SetDictionaryLocal(resourceDictionary: CValuesRef<*>?): Int = memScoped { SetDictionaryLocal(resourceDictionary?.getPointer(this)) }
    fun GetDictionaryResource(remoteDictionaryResource: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_40(ptr, remoteDictionaryResource))
    fun GetDictionaryResource(remoteDictionaryResource: CValuesRef<*>?): Int = memScoped { GetDictionaryResource(remoteDictionaryResource?.getPointer(this)) }
    fun SetDictionaryResource(remoteDictionaryResource: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_41(ptr, remoteDictionaryResource))
    fun SetDictionaryResource(remoteDictionaryResource: CValuesRef<*>?): Int = memScoped { SetDictionaryResource(remoteDictionaryResource?.getPointer(this)) }
    fun Clone(canvas: CPointer<*>?): Int = checkHresult(abiIXpsOMCanvas_42(ptr, canvas))
    fun Clone(canvas: CValuesRef<*>?): Int = memScoped { Clone(canvas?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x221d1452u, 0x331eu, 0x47c6u, 0x87e96ccefb9b5ba3uL)
    }
}

interface IXpsOMCanvasImpl : IXpsOMVisualImpl {
    fun GetVisuals(visuals: COpaquePointer?): Int
    fun GetUseAliasedEdgeMode(useAliasedEdgeMode: COpaquePointer?): Int
    fun SetUseAliasedEdgeMode(useAliasedEdgeMode: Int): Int
    fun GetAccessibilityShortDescription(shortDescription: COpaquePointer?): Int
    fun SetAccessibilityShortDescription(shortDescription: COpaquePointer?): Int
    fun GetAccessibilityLongDescription(longDescription: COpaquePointer?): Int
    fun SetAccessibilityLongDescription(longDescription: COpaquePointer?): Int
    fun GetDictionary(resourceDictionary: COpaquePointer?): Int
    fun GetDictionaryLocal(resourceDictionary: COpaquePointer?): Int
    fun SetDictionaryLocal(resourceDictionary: COpaquePointer?): Int
    fun GetDictionaryResource(remoteDictionaryResource: COpaquePointer?): Int
    fun SetDictionaryResource(remoteDictionaryResource: COpaquePointer?): Int
    fun Clone(canvas: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x221d1452u, 0x331eu, 0x47c6u, 0x87e96ccefb9b5ba3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x221d1452u, 0x331eu, 0x47c6u, 0x87e96ccefb9b5ba3uL), guidOf(0xbc3e7333u, 0xfb0bu, 0x4af3u, 0xa8190b4eaad0d2fduL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetClipGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetClipGeometryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetClipGeometryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetClipGeometryLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetClipGeometryLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMCanvasImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetOpacityMaskBrush(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetOpacityMaskBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetOpacityMaskBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetOpacityMaskBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetOpacityMaskBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMCanvasImpl).SetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetHyperlinkNavigateUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetHyperlinkNavigateUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetVisuals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetUseAliasedEdgeMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMCanvasImpl).SetUseAliasedEdgeMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetAccessibilityShortDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetAccessibilityShortDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetAccessibilityLongDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetAccessibilityLongDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetDictionary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetDictionaryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetDictionaryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).GetDictionaryResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).SetDictionaryResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCanvasImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMColorProfileResource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMColorProfileResource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMColorProfileResource(ptr: COpaquePointer) : IXpsOMResource(ptr) {
    fun GetStream(stream: CPointer<*>?): Int = checkHresult(abiIXpsOMColorProfileResource_5(ptr, stream))
    fun GetStream(stream: CValuesRef<*>?): Int = memScoped { GetStream(stream?.getPointer(this)) }
    fun SetContent(sourceStream: CPointer<*>?, partName: CPointer<*>?): Int = checkHresult(abiIXpsOMColorProfileResource_6(ptr, sourceStream, partName))
    fun SetContent(sourceStream: CValuesRef<*>?, partName: CValuesRef<*>?): Int = memScoped { SetContent(sourceStream?.getPointer(this), partName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67bd7d69u, 0x1eefu, 0x4bb1u, 0xb5e76f4f87be8abeuL)
    }
}

interface IXpsOMColorProfileResourceImpl : IXpsOMResourceImpl {
    fun GetStream(stream: COpaquePointer?): Int
    fun SetContent(sourceStream: COpaquePointer?, partName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67bd7d69u, 0x1eefu, 0x4bb1u, 0xb5e76f4f87be8abeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x67bd7d69u, 0x1eefu, 0x4bb1u, 0xb5e76f4f87be8abeuL), guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMColorProfileResourceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMColorProfileResourceImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMColorProfileResourceImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMColorProfileResourceImpl).SetContent(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMColorProfileResourceCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMColorProfileResourceCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMColorProfileResourceCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMColorProfileResourceCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMColorProfileResourceCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMColorProfileResourceCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMColorProfileResourceCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMColorProfileResourceCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMColorProfileResourceCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMColorProfileResourceCollection_4(ptr, index, `object`))
    fun GetAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { GetAt(index, `object`?.getPointer(this)) }
    fun InsertAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMColorProfileResourceCollection_5(ptr, index, `object`))
    fun InsertAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { InsertAt(index, `object`?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMColorProfileResourceCollection_6(ptr, index))
    fun SetAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMColorProfileResourceCollection_7(ptr, index, `object`))
    fun SetAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { SetAt(index, `object`?.getPointer(this)) }
    fun Append(`object`: CPointer<*>?): Int = checkHresult(abiIXpsOMColorProfileResourceCollection_8(ptr, `object`))
    fun Append(`object`: CValuesRef<*>?): Int = memScoped { Append(`object`?.getPointer(this)) }
    fun GetByPartName(partName: CPointer<*>?, part: CPointer<*>?): Int = checkHresult(abiIXpsOMColorProfileResourceCollection_9(ptr, partName, part))
    fun GetByPartName(partName: CValuesRef<*>?, part: CValuesRef<*>?): Int = memScoped { GetByPartName(partName?.getPointer(this), part?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12759630u, 0x5fbau, 0x4283u, 0x8f7dcca849809edbuL)
    }
}

interface IXpsOMColorProfileResourceCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, `object`: COpaquePointer?): Int
    fun InsertAt(index: UInt, `object`: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, `object`: COpaquePointer?): Int
    fun Append(`object`: COpaquePointer?): Int
    fun GetByPartName(partName: COpaquePointer?, part: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x12759630u, 0x5fbau, 0x4283u, 0x8f7dcca849809edbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x12759630u, 0x5fbau, 0x4283u, 0x8f7dcca849809edbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMColorProfileResourceCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMColorProfileResourceCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMColorProfileResourceCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMColorProfileResourceCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMColorProfileResourceCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMColorProfileResourceCollectionImpl).Append(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMColorProfileResourceCollectionImpl).GetByPartName(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMCoreProperties_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMCoreProperties_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMCoreProperties(ptr: COpaquePointer) : IXpsOMPart(ptr) {
    fun GetOwner(`package`: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_5(ptr, `package`))
    fun GetOwner(`package`: CValuesRef<*>?): Int = memScoped { GetOwner(`package`?.getPointer(this)) }
    fun GetCategory(category: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_6(ptr, category))
    fun GetCategory(category: CValuesRef<*>?): Int = memScoped { GetCategory(category?.getPointer(this)) }
    fun SetCategory(category: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_7(ptr, category))
    fun SetCategory(category: CValuesRef<*>?): Int = memScoped { SetCategory(category?.getPointer(this)) }
    fun GetContentStatus(contentStatus: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_8(ptr, contentStatus))
    fun GetContentStatus(contentStatus: CValuesRef<*>?): Int = memScoped { GetContentStatus(contentStatus?.getPointer(this)) }
    fun SetContentStatus(contentStatus: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_9(ptr, contentStatus))
    fun SetContentStatus(contentStatus: CValuesRef<*>?): Int = memScoped { SetContentStatus(contentStatus?.getPointer(this)) }
    fun GetContentType(contentType: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_10(ptr, contentType))
    fun GetContentType(contentType: CValuesRef<*>?): Int = memScoped { GetContentType(contentType?.getPointer(this)) }
    fun SetContentType(contentType: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_11(ptr, contentType))
    fun SetContentType(contentType: CValuesRef<*>?): Int = memScoped { SetContentType(contentType?.getPointer(this)) }
    fun GetCreated(created: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_12(ptr, created))
    fun GetCreated(created: CValuesRef<*>?): Int = memScoped { GetCreated(created?.getPointer(this)) }
    fun SetCreated(created: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_13(ptr, created))
    fun SetCreated(created: CValuesRef<*>?): Int = memScoped { SetCreated(created?.getPointer(this)) }
    fun GetCreator(creator: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_14(ptr, creator))
    fun GetCreator(creator: CValuesRef<*>?): Int = memScoped { GetCreator(creator?.getPointer(this)) }
    fun SetCreator(creator: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_15(ptr, creator))
    fun SetCreator(creator: CValuesRef<*>?): Int = memScoped { SetCreator(creator?.getPointer(this)) }
    fun GetDescription(description: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_16(ptr, description))
    fun GetDescription(description: CValuesRef<*>?): Int = memScoped { GetDescription(description?.getPointer(this)) }
    fun SetDescription(description: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_17(ptr, description))
    fun SetDescription(description: CValuesRef<*>?): Int = memScoped { SetDescription(description?.getPointer(this)) }
    fun GetIdentifier(identifier: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_18(ptr, identifier))
    fun GetIdentifier(identifier: CValuesRef<*>?): Int = memScoped { GetIdentifier(identifier?.getPointer(this)) }
    fun SetIdentifier(identifier: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_19(ptr, identifier))
    fun SetIdentifier(identifier: CValuesRef<*>?): Int = memScoped { SetIdentifier(identifier?.getPointer(this)) }
    fun GetKeywords(keywords: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_20(ptr, keywords))
    fun GetKeywords(keywords: CValuesRef<*>?): Int = memScoped { GetKeywords(keywords?.getPointer(this)) }
    fun SetKeywords(keywords: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_21(ptr, keywords))
    fun SetKeywords(keywords: CValuesRef<*>?): Int = memScoped { SetKeywords(keywords?.getPointer(this)) }
    fun GetLanguage(language: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_22(ptr, language))
    fun GetLanguage(language: CValuesRef<*>?): Int = memScoped { GetLanguage(language?.getPointer(this)) }
    fun SetLanguage(language: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_23(ptr, language))
    fun SetLanguage(language: CValuesRef<*>?): Int = memScoped { SetLanguage(language?.getPointer(this)) }
    fun GetLastModifiedBy(lastModifiedBy: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_24(ptr, lastModifiedBy))
    fun GetLastModifiedBy(lastModifiedBy: CValuesRef<*>?): Int = memScoped { GetLastModifiedBy(lastModifiedBy?.getPointer(this)) }
    fun SetLastModifiedBy(lastModifiedBy: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_25(ptr, lastModifiedBy))
    fun SetLastModifiedBy(lastModifiedBy: CValuesRef<*>?): Int = memScoped { SetLastModifiedBy(lastModifiedBy?.getPointer(this)) }
    fun GetLastPrinted(lastPrinted: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_26(ptr, lastPrinted))
    fun GetLastPrinted(lastPrinted: CValuesRef<*>?): Int = memScoped { GetLastPrinted(lastPrinted?.getPointer(this)) }
    fun SetLastPrinted(lastPrinted: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_27(ptr, lastPrinted))
    fun SetLastPrinted(lastPrinted: CValuesRef<*>?): Int = memScoped { SetLastPrinted(lastPrinted?.getPointer(this)) }
    fun GetModified(modified: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_28(ptr, modified))
    fun GetModified(modified: CValuesRef<*>?): Int = memScoped { GetModified(modified?.getPointer(this)) }
    fun SetModified(modified: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_29(ptr, modified))
    fun SetModified(modified: CValuesRef<*>?): Int = memScoped { SetModified(modified?.getPointer(this)) }
    fun GetRevision(revision: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_30(ptr, revision))
    fun GetRevision(revision: CValuesRef<*>?): Int = memScoped { GetRevision(revision?.getPointer(this)) }
    fun SetRevision(revision: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_31(ptr, revision))
    fun SetRevision(revision: CValuesRef<*>?): Int = memScoped { SetRevision(revision?.getPointer(this)) }
    fun GetSubject(subject: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_32(ptr, subject))
    fun GetSubject(subject: CValuesRef<*>?): Int = memScoped { GetSubject(subject?.getPointer(this)) }
    fun SetSubject(subject: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_33(ptr, subject))
    fun SetSubject(subject: CValuesRef<*>?): Int = memScoped { SetSubject(subject?.getPointer(this)) }
    fun GetTitle(title: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_34(ptr, title))
    fun GetTitle(title: CValuesRef<*>?): Int = memScoped { GetTitle(title?.getPointer(this)) }
    fun SetTitle(title: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_35(ptr, title))
    fun SetTitle(title: CValuesRef<*>?): Int = memScoped { SetTitle(title?.getPointer(this)) }
    fun GetVersion(version: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_36(ptr, version))
    fun GetVersion(version: CValuesRef<*>?): Int = memScoped { GetVersion(version?.getPointer(this)) }
    fun SetVersion(version: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_37(ptr, version))
    fun SetVersion(version: CValuesRef<*>?): Int = memScoped { SetVersion(version?.getPointer(this)) }
    fun Clone(coreProperties: CPointer<*>?): Int = checkHresult(abiIXpsOMCoreProperties_38(ptr, coreProperties))
    fun Clone(coreProperties: CValuesRef<*>?): Int = memScoped { Clone(coreProperties?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3340fe8fu, 0x4027u, 0x4aa1u, 0x8f5fd35ae45fe597uL)
    }
}

interface IXpsOMCorePropertiesImpl : IXpsOMPartImpl {
    fun GetOwner(`package`: COpaquePointer?): Int
    fun GetCategory(category: COpaquePointer?): Int
    fun SetCategory(category: COpaquePointer?): Int
    fun GetContentStatus(contentStatus: COpaquePointer?): Int
    fun SetContentStatus(contentStatus: COpaquePointer?): Int
    fun GetContentType(contentType: COpaquePointer?): Int
    fun SetContentType(contentType: COpaquePointer?): Int
    fun GetCreated(created: COpaquePointer?): Int
    fun SetCreated(created: COpaquePointer?): Int
    fun GetCreator(creator: COpaquePointer?): Int
    fun SetCreator(creator: COpaquePointer?): Int
    fun GetDescription(description: COpaquePointer?): Int
    fun SetDescription(description: COpaquePointer?): Int
    fun GetIdentifier(identifier: COpaquePointer?): Int
    fun SetIdentifier(identifier: COpaquePointer?): Int
    fun GetKeywords(keywords: COpaquePointer?): Int
    fun SetKeywords(keywords: COpaquePointer?): Int
    fun GetLanguage(language: COpaquePointer?): Int
    fun SetLanguage(language: COpaquePointer?): Int
    fun GetLastModifiedBy(lastModifiedBy: COpaquePointer?): Int
    fun SetLastModifiedBy(lastModifiedBy: COpaquePointer?): Int
    fun GetLastPrinted(lastPrinted: COpaquePointer?): Int
    fun SetLastPrinted(lastPrinted: COpaquePointer?): Int
    fun GetModified(modified: COpaquePointer?): Int
    fun SetModified(modified: COpaquePointer?): Int
    fun GetRevision(revision: COpaquePointer?): Int
    fun SetRevision(revision: COpaquePointer?): Int
    fun GetSubject(subject: COpaquePointer?): Int
    fun SetSubject(subject: COpaquePointer?): Int
    fun GetTitle(title: COpaquePointer?): Int
    fun SetTitle(title: COpaquePointer?): Int
    fun GetVersion(version: COpaquePointer?): Int
    fun SetVersion(version: COpaquePointer?): Int
    fun Clone(coreProperties: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3340fe8fu, 0x4027u, 0x4aa1u, 0x8f5fd35ae45fe597uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3340fe8fu, 0x4027u, 0x4aa1u, 0x8f5fd35ae45fe597uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetCategory(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetContentStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetContentStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetContentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetContentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetCreated(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetCreator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetCreator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetIdentifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetIdentifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetKeywords(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetKeywords(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetLastModifiedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetLastModifiedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetLastPrinted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetLastPrinted(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetModified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetModified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetRevision(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetSubject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetSubject(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetTitle(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).GetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).SetVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMCorePropertiesImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMDashCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDashCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMDashCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMDashCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMDashCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMDashCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMDashCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMDashCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, dash: CPointer<*>?): Int = checkHresult(abiIXpsOMDashCollection_4(ptr, index, dash))
    fun GetAt(index: UInt, dash: CValuesRef<*>?): Int = memScoped { GetAt(index, dash?.getPointer(this)) }
    fun InsertAt(index: UInt, dash: CPointer<*>?): Int = checkHresult(abiIXpsOMDashCollection_5(ptr, index, dash))
    fun InsertAt(index: UInt, dash: CValuesRef<*>?): Int = memScoped { InsertAt(index, dash?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMDashCollection_6(ptr, index))
    fun SetAt(index: UInt, dash: CPointer<*>?): Int = checkHresult(abiIXpsOMDashCollection_7(ptr, index, dash))
    fun SetAt(index: UInt, dash: CValuesRef<*>?): Int = memScoped { SetAt(index, dash?.getPointer(this)) }
    fun Append(dash: CPointer<*>?): Int = checkHresult(abiIXpsOMDashCollection_8(ptr, dash))
    fun Append(dash: CValuesRef<*>?): Int = memScoped { Append(dash?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81613f4u, 0x74ebu, 0x48f2u, 0x83b337a9ce2d7dc6uL)
    }
}

interface IXpsOMDashCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, dash: COpaquePointer?): Int
    fun InsertAt(index: UInt, dash: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, dash: COpaquePointer?): Int
    fun Append(dash: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81613f4u, 0x74ebu, 0x48f2u, 0x83b337a9ce2d7dc6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x81613f4u, 0x74ebu, 0x48f2u, 0x83b337a9ce2d7dc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDashCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMDashCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMDashCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMDashCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMDashCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDashCollectionImpl).Append(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMDictionary_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDictionary_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDictionary_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIXpsOMDictionary_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsOMDictionary_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMDictionary_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMDictionary_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIXpsOMDictionary_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMDictionary_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIXpsOMDictionary_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMDictionary(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOwner(owner: CPointer<*>?): Int = checkHresult(abiIXpsOMDictionary_3(ptr, owner))
    fun GetOwner(owner: CValuesRef<*>?): Int = memScoped { GetOwner(owner?.getPointer(this)) }
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMDictionary_4(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, key: CPointer<*>?, entry: CPointer<*>?): Int = checkHresult(abiIXpsOMDictionary_5(ptr, index, key, entry))
    fun GetAt(index: UInt, key: CValuesRef<*>?, entry: CValuesRef<*>?): Int = memScoped { GetAt(index, key?.getPointer(this), entry?.getPointer(this)) }
    fun GetByKey(key: CPointer<*>?, beforeEntry: CPointer<*>?, entry: CPointer<*>?): Int = checkHresult(abiIXpsOMDictionary_6(ptr, key, beforeEntry, entry))
    fun GetByKey(key: CValuesRef<*>?, beforeEntry: CValuesRef<*>?, entry: CValuesRef<*>?): Int = memScoped { GetByKey(key?.getPointer(this), beforeEntry?.getPointer(this), entry?.getPointer(this)) }
    fun GetIndex(entry: CPointer<*>?, index: CPointer<*>?): Int = checkHresult(abiIXpsOMDictionary_7(ptr, entry, index))
    fun GetIndex(entry: CValuesRef<*>?, index: CValuesRef<*>?): Int = memScoped { GetIndex(entry?.getPointer(this), index?.getPointer(this)) }
    fun Append(key: CPointer<*>?, entry: CPointer<*>?): Int = checkHresult(abiIXpsOMDictionary_8(ptr, key, entry))
    fun Append(key: CValuesRef<*>?, entry: CValuesRef<*>?): Int = memScoped { Append(key?.getPointer(this), entry?.getPointer(this)) }
    fun InsertAt(index: UInt, key: CPointer<*>?, entry: CPointer<*>?): Int = checkHresult(abiIXpsOMDictionary_9(ptr, index, key, entry))
    fun InsertAt(index: UInt, key: CValuesRef<*>?, entry: CValuesRef<*>?): Int = memScoped { InsertAt(index, key?.getPointer(this), entry?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMDictionary_10(ptr, index))
    fun SetAt(index: UInt, key: CPointer<*>?, entry: CPointer<*>?): Int = checkHresult(abiIXpsOMDictionary_11(ptr, index, key, entry))
    fun SetAt(index: UInt, key: CValuesRef<*>?, entry: CValuesRef<*>?): Int = memScoped { SetAt(index, key?.getPointer(this), entry?.getPointer(this)) }
    fun Clone(dictionary: CPointer<*>?): Int = checkHresult(abiIXpsOMDictionary_12(ptr, dictionary))
    fun Clone(dictionary: CValuesRef<*>?): Int = memScoped { Clone(dictionary?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x897c86b8u, 0x8eafu, 0x4ae3u, 0xbdde56419fcf4236uL)
    }
}

interface IXpsOMDictionaryImpl {
    fun GetOwner(owner: COpaquePointer?): Int
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, key: COpaquePointer?, entry: COpaquePointer?): Int
    fun GetByKey(key: COpaquePointer?, beforeEntry: COpaquePointer?, entry: COpaquePointer?): Int
    fun GetIndex(entry: COpaquePointer?, index: COpaquePointer?): Int
    fun Append(key: COpaquePointer?, entry: COpaquePointer?): Int
    fun InsertAt(index: UInt, key: COpaquePointer?, entry: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, key: COpaquePointer?, entry: COpaquePointer?): Int
    fun Clone(dictionary: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x897c86b8u, 0x8eafu, 0x4ae3u, 0xbdde56419fcf4236uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x897c86b8u, 0x8eafu, 0x4ae3u, 0xbdde56419fcf4236uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDictionaryImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDictionaryImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMDictionaryImpl).GetAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMDictionaryImpl).GetByKey(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMDictionaryImpl).GetIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMDictionaryImpl).Append(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMDictionaryImpl).InsertAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMDictionaryImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMDictionaryImpl).SetAt(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDictionaryImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMDocument_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocument_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocument_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocument_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocument_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocument_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocument_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocument_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMDocument(ptr: COpaquePointer) : IXpsOMPart(ptr) {
    fun GetOwner(documentSequence: CPointer<*>?): Int = checkHresult(abiIXpsOMDocument_5(ptr, documentSequence))
    fun GetOwner(documentSequence: CValuesRef<*>?): Int = memScoped { GetOwner(documentSequence?.getPointer(this)) }
    fun GetPageReferences(pageReferences: CPointer<*>?): Int = checkHresult(abiIXpsOMDocument_6(ptr, pageReferences))
    fun GetPageReferences(pageReferences: CValuesRef<*>?): Int = memScoped { GetPageReferences(pageReferences?.getPointer(this)) }
    fun GetPrintTicketResource(printTicketResource: CPointer<*>?): Int = checkHresult(abiIXpsOMDocument_7(ptr, printTicketResource))
    fun GetPrintTicketResource(printTicketResource: CValuesRef<*>?): Int = memScoped { GetPrintTicketResource(printTicketResource?.getPointer(this)) }
    fun SetPrintTicketResource(printTicketResource: CPointer<*>?): Int = checkHresult(abiIXpsOMDocument_8(ptr, printTicketResource))
    fun SetPrintTicketResource(printTicketResource: CValuesRef<*>?): Int = memScoped { SetPrintTicketResource(printTicketResource?.getPointer(this)) }
    fun GetDocumentStructureResource(documentStructureResource: CPointer<*>?): Int = checkHresult(abiIXpsOMDocument_9(ptr, documentStructureResource))
    fun GetDocumentStructureResource(documentStructureResource: CValuesRef<*>?): Int = memScoped { GetDocumentStructureResource(documentStructureResource?.getPointer(this)) }
    fun SetDocumentStructureResource(documentStructureResource: CPointer<*>?): Int = checkHresult(abiIXpsOMDocument_10(ptr, documentStructureResource))
    fun SetDocumentStructureResource(documentStructureResource: CValuesRef<*>?): Int = memScoped { SetDocumentStructureResource(documentStructureResource?.getPointer(this)) }
    fun GetSignatureBlockResources(signatureBlockResources: CPointer<*>?): Int = checkHresult(abiIXpsOMDocument_11(ptr, signatureBlockResources))
    fun GetSignatureBlockResources(signatureBlockResources: CValuesRef<*>?): Int = memScoped { GetSignatureBlockResources(signatureBlockResources?.getPointer(this)) }
    fun Clone(document: CPointer<*>?): Int = checkHresult(abiIXpsOMDocument_12(ptr, document))
    fun Clone(document: CValuesRef<*>?): Int = memScoped { Clone(document?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c2c94cbu, 0xac5fu, 0x4254u, 0x8ee923948309d9f0uL)
    }
}

interface IXpsOMDocumentImpl : IXpsOMPartImpl {
    fun GetOwner(documentSequence: COpaquePointer?): Int
    fun GetPageReferences(pageReferences: COpaquePointer?): Int
    fun GetPrintTicketResource(printTicketResource: COpaquePointer?): Int
    fun SetPrintTicketResource(printTicketResource: COpaquePointer?): Int
    fun GetDocumentStructureResource(documentStructureResource: COpaquePointer?): Int
    fun SetDocumentStructureResource(documentStructureResource: COpaquePointer?): Int
    fun GetSignatureBlockResources(signatureBlockResources: COpaquePointer?): Int
    fun Clone(document: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c2c94cbu, 0xac5fu, 0x4254u, 0x8ee923948309d9f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2c2c94cbu, 0xac5fu, 0x4254u, 0x8ee923948309d9f0uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentImpl).GetPageReferences(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentImpl).GetPrintTicketResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentImpl).SetPrintTicketResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentImpl).GetDocumentStructureResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentImpl).SetDocumentStructureResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentImpl).GetSignatureBlockResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMDocumentCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocumentCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMDocumentCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMDocumentCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMDocumentCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMDocumentCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMDocumentCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, document: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentCollection_4(ptr, index, document))
    fun GetAt(index: UInt, document: CValuesRef<*>?): Int = memScoped { GetAt(index, document?.getPointer(this)) }
    fun InsertAt(index: UInt, document: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentCollection_5(ptr, index, document))
    fun InsertAt(index: UInt, document: CValuesRef<*>?): Int = memScoped { InsertAt(index, document?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMDocumentCollection_6(ptr, index))
    fun SetAt(index: UInt, document: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentCollection_7(ptr, index, document))
    fun SetAt(index: UInt, document: CValuesRef<*>?): Int = memScoped { SetAt(index, document?.getPointer(this)) }
    fun Append(document: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentCollection_8(ptr, document))
    fun Append(document: CValuesRef<*>?): Int = memScoped { Append(document?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1c87f0du, 0xe947u, 0x4754u, 0x8a25971478f7e83euL)
    }
}

interface IXpsOMDocumentCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, document: COpaquePointer?): Int
    fun InsertAt(index: UInt, document: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, document: COpaquePointer?): Int
    fun Append(document: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1c87f0du, 0xe947u, 0x4754u, 0x8a25971478f7e83euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd1c87f0du, 0xe947u, 0x4754u, 0x8a25971478f7e83euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMDocumentCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentCollectionImpl).Append(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMDocumentSequence_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocumentSequence_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocumentSequence_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocumentSequence_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMDocumentSequence(ptr: COpaquePointer) : IXpsOMPart(ptr) {
    fun GetOwner(`package`: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentSequence_5(ptr, `package`))
    fun GetOwner(`package`: CValuesRef<*>?): Int = memScoped { GetOwner(`package`?.getPointer(this)) }
    fun GetDocuments(documents: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentSequence_6(ptr, documents))
    fun GetDocuments(documents: CValuesRef<*>?): Int = memScoped { GetDocuments(documents?.getPointer(this)) }
    fun GetPrintTicketResource(printTicketResource: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentSequence_7(ptr, printTicketResource))
    fun GetPrintTicketResource(printTicketResource: CValuesRef<*>?): Int = memScoped { GetPrintTicketResource(printTicketResource?.getPointer(this)) }
    fun SetPrintTicketResource(printTicketResource: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentSequence_8(ptr, printTicketResource))
    fun SetPrintTicketResource(printTicketResource: CValuesRef<*>?): Int = memScoped { SetPrintTicketResource(printTicketResource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56492eb4u, 0xd8d5u, 0x425eu, 0x82564c2b64ad0264uL)
    }
}

interface IXpsOMDocumentSequenceImpl : IXpsOMPartImpl {
    fun GetOwner(`package`: COpaquePointer?): Int
    fun GetDocuments(documents: COpaquePointer?): Int
    fun GetPrintTicketResource(printTicketResource: COpaquePointer?): Int
    fun SetPrintTicketResource(printTicketResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56492eb4u, 0xd8d5u, 0x425eu, 0x82564c2b64ad0264uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x56492eb4u, 0xd8d5u, 0x425eu, 0x82564c2b64ad0264uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentSequenceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentSequenceImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentSequenceImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentSequenceImpl).GetDocuments(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentSequenceImpl).GetPrintTicketResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentSequenceImpl).SetPrintTicketResource(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMDocumentStructureResource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocumentStructureResource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMDocumentStructureResource_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMDocumentStructureResource(ptr: COpaquePointer) : IXpsOMResource(ptr) {
    fun GetOwner(owner: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentStructureResource_5(ptr, owner))
    fun GetOwner(owner: CValuesRef<*>?): Int = memScoped { GetOwner(owner?.getPointer(this)) }
    fun GetStream(stream: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentStructureResource_6(ptr, stream))
    fun GetStream(stream: CValuesRef<*>?): Int = memScoped { GetStream(stream?.getPointer(this)) }
    fun SetContent(sourceStream: CPointer<*>?, partName: CPointer<*>?): Int = checkHresult(abiIXpsOMDocumentStructureResource_7(ptr, sourceStream, partName))
    fun SetContent(sourceStream: CValuesRef<*>?, partName: CValuesRef<*>?): Int = memScoped { SetContent(sourceStream?.getPointer(this), partName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85febc8au, 0x6b63u, 0x48a9u, 0xaf077064e4ecff30uL)
    }
}

interface IXpsOMDocumentStructureResourceImpl : IXpsOMResourceImpl {
    fun GetOwner(owner: COpaquePointer?): Int
    fun GetStream(stream: COpaquePointer?): Int
    fun SetContent(sourceStream: COpaquePointer?, partName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85febc8au, 0x6b63u, 0x48a9u, 0xaf077064e4ecff30uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x85febc8au, 0x6b63u, 0x48a9u, 0xaf077064e4ecff30uL), guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentStructureResourceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentStructureResourceImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentStructureResourceImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentStructureResourceImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMDocumentStructureResourceImpl).SetContent(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMFontResource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMFontResource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXpsOMFontResource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMFontResource(ptr: COpaquePointer) : IXpsOMResource(ptr) {
    fun GetStream(readerStream: CPointer<*>?): Int = checkHresult(abiIXpsOMFontResource_5(ptr, readerStream))
    fun GetStream(readerStream: CValuesRef<*>?): Int = memScoped { GetStream(readerStream?.getPointer(this)) }
    fun SetContent(sourceStream: CPointer<*>?, embeddingOption: Int, partName: CPointer<*>?): Int = checkHresult(abiIXpsOMFontResource_6(ptr, sourceStream, embeddingOption, partName))
    fun SetContent(sourceStream: CValuesRef<*>?, embeddingOption: Int, partName: CValuesRef<*>?): Int = memScoped { SetContent(sourceStream?.getPointer(this), embeddingOption, partName?.getPointer(this)) }
    fun GetEmbeddingOption(embeddingOption: CPointer<*>?): Int = checkHresult(abiIXpsOMFontResource_7(ptr, embeddingOption))
    fun GetEmbeddingOption(embeddingOption: CValuesRef<*>?): Int = memScoped { GetEmbeddingOption(embeddingOption?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8c45708u, 0x47d9u, 0x4af4u, 0x8d2033b48c9b8485uL)
    }
}

interface IXpsOMFontResourceImpl : IXpsOMResourceImpl {
    fun GetStream(readerStream: COpaquePointer?): Int
    fun SetContent(sourceStream: COpaquePointer?, embeddingOption: Int, partName: COpaquePointer?): Int
    fun GetEmbeddingOption(embeddingOption: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8c45708u, 0x47d9u, 0x4af4u, 0x8d2033b48c9b8485uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa8c45708u, 0x47d9u, 0x4af4u, 0x8d2033b48c9b8485uL), guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceImpl).SetContent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceImpl).GetEmbeddingOption(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMFontResourceCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMFontResourceCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMFontResourceCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMFontResourceCollection_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMFontResourceCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMFontResourceCollection_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMFontResourceCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMFontResourceCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMFontResourceCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, value0: CPointer<*>?): Int = checkHresult(abiIXpsOMFontResourceCollection_4(ptr, index, value0))
    fun GetAt(index: UInt, value0: CValuesRef<*>?): Int = memScoped { GetAt(index, value0?.getPointer(this)) }
    fun SetAt(index: UInt, value0: CPointer<*>?): Int = checkHresult(abiIXpsOMFontResourceCollection_5(ptr, index, value0))
    fun SetAt(index: UInt, value0: CValuesRef<*>?): Int = memScoped { SetAt(index, value0?.getPointer(this)) }
    fun InsertAt(index: UInt, value0: CPointer<*>?): Int = checkHresult(abiIXpsOMFontResourceCollection_6(ptr, index, value0))
    fun InsertAt(index: UInt, value0: CValuesRef<*>?): Int = memScoped { InsertAt(index, value0?.getPointer(this)) }
    fun Append(value0: CPointer<*>?): Int = checkHresult(abiIXpsOMFontResourceCollection_7(ptr, value0))
    fun Append(value0: CValuesRef<*>?): Int = memScoped { Append(value0?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMFontResourceCollection_8(ptr, index))
    fun GetByPartName(partName: CPointer<*>?, part: CPointer<*>?): Int = checkHresult(abiIXpsOMFontResourceCollection_9(ptr, partName, part))
    fun GetByPartName(partName: CValuesRef<*>?, part: CValuesRef<*>?): Int = memScoped { GetByPartName(partName?.getPointer(this), part?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70b4a6bbu, 0x88d4u, 0x4fa8u, 0xaaf96d9c596fdbaduL)
    }
}

interface IXpsOMFontResourceCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, value0: COpaquePointer?): Int
    fun SetAt(index: UInt, value0: COpaquePointer?): Int
    fun InsertAt(index: UInt, value0: COpaquePointer?): Int
    fun Append(value0: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun GetByPartName(partName: COpaquePointer?, part: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70b4a6bbu, 0x88d4u, 0x4fa8u, 0xaaf96d9c596fdbaduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70b4a6bbu, 0x88d4u, 0x4fa8u, 0xaaf96d9c596fdbaduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceCollectionImpl).Append(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMFontResourceCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMFontResourceCollectionImpl).GetByPartName(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMGeometry_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometry_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMGeometry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometry_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometry_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometry_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometry_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometry_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMGeometry(ptr: COpaquePointer) : IXpsOMShareable(ptr) {
    fun GetFigures(figures: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometry_5(ptr, figures))
    fun GetFigures(figures: CValuesRef<*>?): Int = memScoped { GetFigures(figures?.getPointer(this)) }
    fun GetFillRule(fillRule: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometry_6(ptr, fillRule))
    fun GetFillRule(fillRule: CValuesRef<*>?): Int = memScoped { GetFillRule(fillRule?.getPointer(this)) }
    fun SetFillRule(fillRule: Int): Int = checkHresult(abiIXpsOMGeometry_7(ptr, fillRule))
    fun GetTransform(transform: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometry_8(ptr, transform))
    fun GetTransform(transform: CValuesRef<*>?): Int = memScoped { GetTransform(transform?.getPointer(this)) }
    fun GetTransformLocal(transform: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometry_9(ptr, transform))
    fun GetTransformLocal(transform: CValuesRef<*>?): Int = memScoped { GetTransformLocal(transform?.getPointer(this)) }
    fun SetTransformLocal(transform: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometry_10(ptr, transform))
    fun SetTransformLocal(transform: CValuesRef<*>?): Int = memScoped { SetTransformLocal(transform?.getPointer(this)) }
    fun GetTransformLookup(lookup: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometry_11(ptr, lookup))
    fun GetTransformLookup(lookup: CValuesRef<*>?): Int = memScoped { GetTransformLookup(lookup?.getPointer(this)) }
    fun SetTransformLookup(lookup: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometry_12(ptr, lookup))
    fun SetTransformLookup(lookup: CValuesRef<*>?): Int = memScoped { SetTransformLookup(lookup?.getPointer(this)) }
    fun Clone(geometry: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometry_13(ptr, geometry))
    fun Clone(geometry: CValuesRef<*>?): Int = memScoped { Clone(geometry?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64fcf3d7u, 0x4d58u, 0x44bau, 0xad73a13af6492072uL)
    }
}

interface IXpsOMGeometryImpl : IXpsOMShareableImpl {
    fun GetFigures(figures: COpaquePointer?): Int
    fun GetFillRule(fillRule: COpaquePointer?): Int
    fun SetFillRule(fillRule: Int): Int
    fun GetTransform(transform: COpaquePointer?): Int
    fun GetTransformLocal(transform: COpaquePointer?): Int
    fun SetTransformLocal(transform: COpaquePointer?): Int
    fun GetTransformLookup(lookup: COpaquePointer?): Int
    fun SetTransformLookup(lookup: COpaquePointer?): Int
    fun Clone(geometry: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x64fcf3d7u, 0x4d58u, 0x44bau, 0xad73a13af6492072uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x64fcf3d7u, 0x4d58u, 0x44bau, 0xad73a13af6492072uL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryImpl).GetFigures(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryImpl).GetFillRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMGeometryImpl).SetFillRule(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMGeometryFigure_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometryFigure_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGeometryFigure_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGeometryFigure_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGeometryFigure_7(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIXpsOMGeometryFigure_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometryFigure_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometryFigure_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometryFigure_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMGeometryFigure_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometryFigure_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMGeometryFigure_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometryFigure_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometryFigure_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometryFigure_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMGeometryFigure(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOwner(owner: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_3(ptr, owner))
    fun GetOwner(owner: CValuesRef<*>?): Int = memScoped { GetOwner(owner?.getPointer(this)) }
    fun GetSegmentData(dataCount: CPointer<*>?, segmentData: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_4(ptr, dataCount, segmentData))
    fun GetSegmentData(dataCount: CValuesRef<*>?, segmentData: CValuesRef<*>?): Int = memScoped { GetSegmentData(dataCount?.getPointer(this), segmentData?.getPointer(this)) }
    fun GetSegmentTypes(segmentCount: CPointer<*>?, segmentTypes: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_5(ptr, segmentCount, segmentTypes))
    fun GetSegmentTypes(segmentCount: CValuesRef<*>?, segmentTypes: CValuesRef<*>?): Int = memScoped { GetSegmentTypes(segmentCount?.getPointer(this), segmentTypes?.getPointer(this)) }
    fun GetSegmentStrokes(segmentCount: CPointer<*>?, segmentStrokes: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_6(ptr, segmentCount, segmentStrokes))
    fun GetSegmentStrokes(segmentCount: CValuesRef<*>?, segmentStrokes: CValuesRef<*>?): Int = memScoped { GetSegmentStrokes(segmentCount?.getPointer(this), segmentStrokes?.getPointer(this)) }
    fun SetSegments(segmentCount: UInt, segmentDataCount: UInt, segmentTypes: CPointer<*>?, segmentData: CPointer<*>?, segmentStrokes: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_7(ptr, segmentCount, segmentDataCount, segmentTypes, segmentData, segmentStrokes))
    fun SetSegments(segmentCount: UInt, segmentDataCount: UInt, segmentTypes: CValuesRef<*>?, segmentData: CValuesRef<*>?, segmentStrokes: CValuesRef<*>?): Int = memScoped { SetSegments(segmentCount, segmentDataCount, segmentTypes?.getPointer(this), segmentData?.getPointer(this), segmentStrokes?.getPointer(this)) }
    fun GetStartPoint(startPoint: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_8(ptr, startPoint))
    fun GetStartPoint(startPoint: CValuesRef<*>?): Int = memScoped { GetStartPoint(startPoint?.getPointer(this)) }
    fun SetStartPoint(startPoint: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_9(ptr, startPoint))
    fun SetStartPoint(startPoint: CValuesRef<*>?): Int = memScoped { SetStartPoint(startPoint?.getPointer(this)) }
    fun GetIsClosed(isClosed: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_10(ptr, isClosed))
    fun GetIsClosed(isClosed: CValuesRef<*>?): Int = memScoped { GetIsClosed(isClosed?.getPointer(this)) }
    fun SetIsClosed(isClosed: Int): Int = checkHresult(abiIXpsOMGeometryFigure_11(ptr, isClosed))
    fun GetIsFilled(isFilled: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_12(ptr, isFilled))
    fun GetIsFilled(isFilled: CValuesRef<*>?): Int = memScoped { GetIsFilled(isFilled?.getPointer(this)) }
    fun SetIsFilled(isFilled: Int): Int = checkHresult(abiIXpsOMGeometryFigure_13(ptr, isFilled))
    fun GetSegmentCount(segmentCount: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_14(ptr, segmentCount))
    fun GetSegmentCount(segmentCount: CValuesRef<*>?): Int = memScoped { GetSegmentCount(segmentCount?.getPointer(this)) }
    fun GetSegmentDataCount(segmentDataCount: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_15(ptr, segmentDataCount))
    fun GetSegmentDataCount(segmentDataCount: CValuesRef<*>?): Int = memScoped { GetSegmentDataCount(segmentDataCount?.getPointer(this)) }
    fun GetSegmentStrokePattern(segmentStrokePattern: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_16(ptr, segmentStrokePattern))
    fun GetSegmentStrokePattern(segmentStrokePattern: CValuesRef<*>?): Int = memScoped { GetSegmentStrokePattern(segmentStrokePattern?.getPointer(this)) }
    fun Clone(geometryFigure: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigure_17(ptr, geometryFigure))
    fun Clone(geometryFigure: CValuesRef<*>?): Int = memScoped { Clone(geometryFigure?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd410dc83u, 0x908cu, 0x443eu, 0x8947b1795d3c165auL)
    }
}

interface IXpsOMGeometryFigureImpl {
    fun GetOwner(owner: COpaquePointer?): Int
    fun GetSegmentData(dataCount: COpaquePointer?, segmentData: COpaquePointer?): Int
    fun GetSegmentTypes(segmentCount: COpaquePointer?, segmentTypes: COpaquePointer?): Int
    fun GetSegmentStrokes(segmentCount: COpaquePointer?, segmentStrokes: COpaquePointer?): Int
    fun SetSegments(segmentCount: UInt, segmentDataCount: UInt, segmentTypes: COpaquePointer?, segmentData: COpaquePointer?, segmentStrokes: COpaquePointer?): Int
    fun GetStartPoint(startPoint: COpaquePointer?): Int
    fun SetStartPoint(startPoint: COpaquePointer?): Int
    fun GetIsClosed(isClosed: COpaquePointer?): Int
    fun SetIsClosed(isClosed: Int): Int
    fun GetIsFilled(isFilled: COpaquePointer?): Int
    fun SetIsFilled(isFilled: Int): Int
    fun GetSegmentCount(segmentCount: COpaquePointer?): Int
    fun GetSegmentDataCount(segmentDataCount: COpaquePointer?): Int
    fun GetSegmentStrokePattern(segmentStrokePattern: COpaquePointer?): Int
    fun Clone(geometryFigure: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd410dc83u, 0x908cu, 0x443eu, 0x8947b1795d3c165auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd410dc83u, 0x908cu, 0x443eu, 0x8947b1795d3c165auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).GetSegmentData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).GetSegmentTypes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).GetSegmentStrokes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).SetSegments(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).GetStartPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).SetStartPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).GetIsClosed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMGeometryFigureImpl).SetIsClosed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).GetIsFilled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMGeometryFigureImpl).SetIsFilled(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).GetSegmentCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).GetSegmentDataCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).GetSegmentStrokePattern(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMGeometryFigureCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGeometryFigureCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMGeometryFigureCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMGeometryFigureCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMGeometryFigureCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMGeometryFigureCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMGeometryFigureCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigureCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, geometryFigure: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigureCollection_4(ptr, index, geometryFigure))
    fun GetAt(index: UInt, geometryFigure: CValuesRef<*>?): Int = memScoped { GetAt(index, geometryFigure?.getPointer(this)) }
    fun InsertAt(index: UInt, geometryFigure: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigureCollection_5(ptr, index, geometryFigure))
    fun InsertAt(index: UInt, geometryFigure: CValuesRef<*>?): Int = memScoped { InsertAt(index, geometryFigure?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMGeometryFigureCollection_6(ptr, index))
    fun SetAt(index: UInt, geometryFigure: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigureCollection_7(ptr, index, geometryFigure))
    fun SetAt(index: UInt, geometryFigure: CValuesRef<*>?): Int = memScoped { SetAt(index, geometryFigure?.getPointer(this)) }
    fun Append(geometryFigure: CPointer<*>?): Int = checkHresult(abiIXpsOMGeometryFigureCollection_8(ptr, geometryFigure))
    fun Append(geometryFigure: CValuesRef<*>?): Int = memScoped { Append(geometryFigure?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd48c3f3u, 0xa58eu, 0x4b5au, 0x88261de54abe72b2uL)
    }
}

interface IXpsOMGeometryFigureCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, geometryFigure: COpaquePointer?): Int
    fun InsertAt(index: UInt, geometryFigure: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, geometryFigure: COpaquePointer?): Int
    fun Append(geometryFigure: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd48c3f3u, 0xa58eu, 0x4b5au, 0x88261de54abe72b2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfd48c3f3u, 0xa58eu, 0x4b5au, 0x88261de54abe72b2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMGeometryFigureCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGeometryFigureCollectionImpl).Append(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMGlyphs_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGlyphs_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_34(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGlyphs_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGlyphs_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_41(self: COpaquePointer?, a0: Int): Int = method(self, 41).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMGlyphs_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_45(self: COpaquePointer?, a0: Float): Int = method(self, 45).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMGlyphs_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_49(self: COpaquePointer?, a0: Short): Int = method(self, 49).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMGlyphs_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphs_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMGlyphs(ptr: COpaquePointer) : IXpsOMVisual(ptr) {
    fun GetUnicodeString(unicodeString: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_30(ptr, unicodeString))
    fun GetUnicodeString(unicodeString: CValuesRef<*>?): Int = memScoped { GetUnicodeString(unicodeString?.getPointer(this)) }
    fun GetGlyphIndexCount(indexCount: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_31(ptr, indexCount))
    fun GetGlyphIndexCount(indexCount: CValuesRef<*>?): Int = memScoped { GetGlyphIndexCount(indexCount?.getPointer(this)) }
    fun GetGlyphIndices(indexCount: CPointer<*>?, glyphIndices: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_32(ptr, indexCount, glyphIndices))
    fun GetGlyphIndices(indexCount: CValuesRef<*>?, glyphIndices: CValuesRef<*>?): Int = memScoped { GetGlyphIndices(indexCount?.getPointer(this), glyphIndices?.getPointer(this)) }
    fun GetGlyphMappingCount(glyphMappingCount: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_33(ptr, glyphMappingCount))
    fun GetGlyphMappingCount(glyphMappingCount: CValuesRef<*>?): Int = memScoped { GetGlyphMappingCount(glyphMappingCount?.getPointer(this)) }
    fun GetGlyphMappings(glyphMappingCount: CPointer<*>?, glyphMappings: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_34(ptr, glyphMappingCount, glyphMappings))
    fun GetGlyphMappings(glyphMappingCount: CValuesRef<*>?, glyphMappings: CValuesRef<*>?): Int = memScoped { GetGlyphMappings(glyphMappingCount?.getPointer(this), glyphMappings?.getPointer(this)) }
    fun GetProhibitedCaretStopCount(prohibitedCaretStopCount: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_35(ptr, prohibitedCaretStopCount))
    fun GetProhibitedCaretStopCount(prohibitedCaretStopCount: CValuesRef<*>?): Int = memScoped { GetProhibitedCaretStopCount(prohibitedCaretStopCount?.getPointer(this)) }
    fun GetProhibitedCaretStops(prohibitedCaretStopCount: CPointer<*>?, prohibitedCaretStops: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_36(ptr, prohibitedCaretStopCount, prohibitedCaretStops))
    fun GetProhibitedCaretStops(prohibitedCaretStopCount: CValuesRef<*>?, prohibitedCaretStops: CValuesRef<*>?): Int = memScoped { GetProhibitedCaretStops(prohibitedCaretStopCount?.getPointer(this), prohibitedCaretStops?.getPointer(this)) }
    fun GetBidiLevel(bidiLevel: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_37(ptr, bidiLevel))
    fun GetBidiLevel(bidiLevel: CValuesRef<*>?): Int = memScoped { GetBidiLevel(bidiLevel?.getPointer(this)) }
    fun GetIsSideways(isSideways: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_38(ptr, isSideways))
    fun GetIsSideways(isSideways: CValuesRef<*>?): Int = memScoped { GetIsSideways(isSideways?.getPointer(this)) }
    fun GetDeviceFontName(deviceFontName: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_39(ptr, deviceFontName))
    fun GetDeviceFontName(deviceFontName: CValuesRef<*>?): Int = memScoped { GetDeviceFontName(deviceFontName?.getPointer(this)) }
    fun GetStyleSimulations(styleSimulations: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_40(ptr, styleSimulations))
    fun GetStyleSimulations(styleSimulations: CValuesRef<*>?): Int = memScoped { GetStyleSimulations(styleSimulations?.getPointer(this)) }
    fun SetStyleSimulations(styleSimulations: Int): Int = checkHresult(abiIXpsOMGlyphs_41(ptr, styleSimulations))
    fun GetOrigin(origin: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_42(ptr, origin))
    fun GetOrigin(origin: CValuesRef<*>?): Int = memScoped { GetOrigin(origin?.getPointer(this)) }
    fun SetOrigin(origin: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_43(ptr, origin))
    fun SetOrigin(origin: CValuesRef<*>?): Int = memScoped { SetOrigin(origin?.getPointer(this)) }
    fun GetFontRenderingEmSize(fontRenderingEmSize: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_44(ptr, fontRenderingEmSize))
    fun GetFontRenderingEmSize(fontRenderingEmSize: CValuesRef<*>?): Int = memScoped { GetFontRenderingEmSize(fontRenderingEmSize?.getPointer(this)) }
    fun SetFontRenderingEmSize(fontRenderingEmSize: Float): Int = checkHresult(abiIXpsOMGlyphs_45(ptr, fontRenderingEmSize))
    fun GetFontResource(fontResource: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_46(ptr, fontResource))
    fun GetFontResource(fontResource: CValuesRef<*>?): Int = memScoped { GetFontResource(fontResource?.getPointer(this)) }
    fun SetFontResource(fontResource: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_47(ptr, fontResource))
    fun SetFontResource(fontResource: CValuesRef<*>?): Int = memScoped { SetFontResource(fontResource?.getPointer(this)) }
    fun GetFontFaceIndex(fontFaceIndex: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_48(ptr, fontFaceIndex))
    fun GetFontFaceIndex(fontFaceIndex: CValuesRef<*>?): Int = memScoped { GetFontFaceIndex(fontFaceIndex?.getPointer(this)) }
    fun SetFontFaceIndex(fontFaceIndex: Short): Int = checkHresult(abiIXpsOMGlyphs_49(ptr, fontFaceIndex))
    fun GetFillBrush(fillBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_50(ptr, fillBrush))
    fun GetFillBrush(fillBrush: CValuesRef<*>?): Int = memScoped { GetFillBrush(fillBrush?.getPointer(this)) }
    fun GetFillBrushLocal(fillBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_51(ptr, fillBrush))
    fun GetFillBrushLocal(fillBrush: CValuesRef<*>?): Int = memScoped { GetFillBrushLocal(fillBrush?.getPointer(this)) }
    fun SetFillBrushLocal(fillBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_52(ptr, fillBrush))
    fun SetFillBrushLocal(fillBrush: CValuesRef<*>?): Int = memScoped { SetFillBrushLocal(fillBrush?.getPointer(this)) }
    fun GetFillBrushLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_53(ptr, key))
    fun GetFillBrushLookup(key: CValuesRef<*>?): Int = memScoped { GetFillBrushLookup(key?.getPointer(this)) }
    fun SetFillBrushLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_54(ptr, key))
    fun SetFillBrushLookup(key: CValuesRef<*>?): Int = memScoped { SetFillBrushLookup(key?.getPointer(this)) }
    fun GetGlyphsEditor(editor: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_55(ptr, editor))
    fun GetGlyphsEditor(editor: CValuesRef<*>?): Int = memScoped { GetGlyphsEditor(editor?.getPointer(this)) }
    fun Clone(glyphs: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphs_56(ptr, glyphs))
    fun Clone(glyphs: CValuesRef<*>?): Int = memScoped { Clone(glyphs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x819b3199u, 0xa5au, 0x4b64u, 0xbec7a9e17e780de2uL)
    }
}

interface IXpsOMGlyphsImpl : IXpsOMVisualImpl {
    fun GetUnicodeString(unicodeString: COpaquePointer?): Int
    fun GetGlyphIndexCount(indexCount: COpaquePointer?): Int
    fun GetGlyphIndices(indexCount: COpaquePointer?, glyphIndices: COpaquePointer?): Int
    fun GetGlyphMappingCount(glyphMappingCount: COpaquePointer?): Int
    fun GetGlyphMappings(glyphMappingCount: COpaquePointer?, glyphMappings: COpaquePointer?): Int
    fun GetProhibitedCaretStopCount(prohibitedCaretStopCount: COpaquePointer?): Int
    fun GetProhibitedCaretStops(prohibitedCaretStopCount: COpaquePointer?, prohibitedCaretStops: COpaquePointer?): Int
    fun GetBidiLevel(bidiLevel: COpaquePointer?): Int
    fun GetIsSideways(isSideways: COpaquePointer?): Int
    fun GetDeviceFontName(deviceFontName: COpaquePointer?): Int
    fun GetStyleSimulations(styleSimulations: COpaquePointer?): Int
    fun SetStyleSimulations(styleSimulations: Int): Int
    fun GetOrigin(origin: COpaquePointer?): Int
    fun SetOrigin(origin: COpaquePointer?): Int
    fun GetFontRenderingEmSize(fontRenderingEmSize: COpaquePointer?): Int
    fun SetFontRenderingEmSize(fontRenderingEmSize: Float): Int
    fun GetFontResource(fontResource: COpaquePointer?): Int
    fun SetFontResource(fontResource: COpaquePointer?): Int
    fun GetFontFaceIndex(fontFaceIndex: COpaquePointer?): Int
    fun SetFontFaceIndex(fontFaceIndex: Short): Int
    fun GetFillBrush(fillBrush: COpaquePointer?): Int
    fun GetFillBrushLocal(fillBrush: COpaquePointer?): Int
    fun SetFillBrushLocal(fillBrush: COpaquePointer?): Int
    fun GetFillBrushLookup(key: COpaquePointer?): Int
    fun SetFillBrushLookup(key: COpaquePointer?): Int
    fun GetGlyphsEditor(editor: COpaquePointer?): Int
    fun Clone(glyphs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x819b3199u, 0xa5au, 0x4b64u, 0xbec7a9e17e780de2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x819b3199u, 0xa5au, 0x4b64u, 0xbec7a9e17e780de2uL), guidOf(0xbc3e7333u, 0xfb0bu, 0x4af3u, 0xa8190b4eaad0d2fduL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetClipGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetClipGeometryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetClipGeometryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetClipGeometryLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetClipGeometryLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMGlyphsImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetOpacityMaskBrush(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetOpacityMaskBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetOpacityMaskBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetOpacityMaskBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetOpacityMaskBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMGlyphsImpl).SetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetHyperlinkNavigateUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetHyperlinkNavigateUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetUnicodeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetGlyphIndexCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetGlyphIndices(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetGlyphMappingCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetGlyphMappings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetProhibitedCaretStopCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetProhibitedCaretStops(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetBidiLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetIsSideways(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetDeviceFontName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetStyleSimulations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMGlyphsImpl).SetStyleSimulations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetOrigin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetOrigin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetFontRenderingEmSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMGlyphsImpl).SetFontRenderingEmSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetFontResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetFontResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetFontFaceIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXpsOMGlyphsImpl).SetFontFaceIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetFillBrush(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetFillBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetFillBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetFillBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).SetFillBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).GetGlyphsEditor(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMGlyphsEditor_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXpsOMGlyphsEditor_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphsEditor_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphsEditor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphsEditor_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGlyphsEditor_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMGlyphsEditor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphsEditor_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGlyphsEditor_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMGlyphsEditor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphsEditor_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGlyphsEditor_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMGlyphsEditor_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphsEditor_16(self: COpaquePointer?, a0: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMGlyphsEditor_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphsEditor_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMGlyphsEditor_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGlyphsEditor_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMGlyphsEditor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ApplyEdits(): Int = checkHresult(abiIXpsOMGlyphsEditor_3(ptr))
    fun GetUnicodeString(unicodeString: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_4(ptr, unicodeString))
    fun GetUnicodeString(unicodeString: CValuesRef<*>?): Int = memScoped { GetUnicodeString(unicodeString?.getPointer(this)) }
    fun SetUnicodeString(unicodeString: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_5(ptr, unicodeString))
    fun SetUnicodeString(unicodeString: CValuesRef<*>?): Int = memScoped { SetUnicodeString(unicodeString?.getPointer(this)) }
    fun GetGlyphIndexCount(indexCount: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_6(ptr, indexCount))
    fun GetGlyphIndexCount(indexCount: CValuesRef<*>?): Int = memScoped { GetGlyphIndexCount(indexCount?.getPointer(this)) }
    fun GetGlyphIndices(indexCount: CPointer<*>?, glyphIndices: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_7(ptr, indexCount, glyphIndices))
    fun GetGlyphIndices(indexCount: CValuesRef<*>?, glyphIndices: CValuesRef<*>?): Int = memScoped { GetGlyphIndices(indexCount?.getPointer(this), glyphIndices?.getPointer(this)) }
    fun SetGlyphIndices(indexCount: UInt, glyphIndices: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_8(ptr, indexCount, glyphIndices))
    fun SetGlyphIndices(indexCount: UInt, glyphIndices: CValuesRef<*>?): Int = memScoped { SetGlyphIndices(indexCount, glyphIndices?.getPointer(this)) }
    fun GetGlyphMappingCount(glyphMappingCount: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_9(ptr, glyphMappingCount))
    fun GetGlyphMappingCount(glyphMappingCount: CValuesRef<*>?): Int = memScoped { GetGlyphMappingCount(glyphMappingCount?.getPointer(this)) }
    fun GetGlyphMappings(glyphMappingCount: CPointer<*>?, glyphMappings: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_10(ptr, glyphMappingCount, glyphMappings))
    fun GetGlyphMappings(glyphMappingCount: CValuesRef<*>?, glyphMappings: CValuesRef<*>?): Int = memScoped { GetGlyphMappings(glyphMappingCount?.getPointer(this), glyphMappings?.getPointer(this)) }
    fun SetGlyphMappings(glyphMappingCount: UInt, glyphMappings: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_11(ptr, glyphMappingCount, glyphMappings))
    fun SetGlyphMappings(glyphMappingCount: UInt, glyphMappings: CValuesRef<*>?): Int = memScoped { SetGlyphMappings(glyphMappingCount, glyphMappings?.getPointer(this)) }
    fun GetProhibitedCaretStopCount(prohibitedCaretStopCount: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_12(ptr, prohibitedCaretStopCount))
    fun GetProhibitedCaretStopCount(prohibitedCaretStopCount: CValuesRef<*>?): Int = memScoped { GetProhibitedCaretStopCount(prohibitedCaretStopCount?.getPointer(this)) }
    fun GetProhibitedCaretStops(count: CPointer<*>?, prohibitedCaretStops: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_13(ptr, count, prohibitedCaretStops))
    fun GetProhibitedCaretStops(count: CValuesRef<*>?, prohibitedCaretStops: CValuesRef<*>?): Int = memScoped { GetProhibitedCaretStops(count?.getPointer(this), prohibitedCaretStops?.getPointer(this)) }
    fun SetProhibitedCaretStops(count: UInt, prohibitedCaretStops: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_14(ptr, count, prohibitedCaretStops))
    fun SetProhibitedCaretStops(count: UInt, prohibitedCaretStops: CValuesRef<*>?): Int = memScoped { SetProhibitedCaretStops(count, prohibitedCaretStops?.getPointer(this)) }
    fun GetBidiLevel(bidiLevel: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_15(ptr, bidiLevel))
    fun GetBidiLevel(bidiLevel: CValuesRef<*>?): Int = memScoped { GetBidiLevel(bidiLevel?.getPointer(this)) }
    fun SetBidiLevel(bidiLevel: UInt): Int = checkHresult(abiIXpsOMGlyphsEditor_16(ptr, bidiLevel))
    fun GetIsSideways(isSideways: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_17(ptr, isSideways))
    fun GetIsSideways(isSideways: CValuesRef<*>?): Int = memScoped { GetIsSideways(isSideways?.getPointer(this)) }
    fun SetIsSideways(isSideways: Int): Int = checkHresult(abiIXpsOMGlyphsEditor_18(ptr, isSideways))
    fun GetDeviceFontName(deviceFontName: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_19(ptr, deviceFontName))
    fun GetDeviceFontName(deviceFontName: CValuesRef<*>?): Int = memScoped { GetDeviceFontName(deviceFontName?.getPointer(this)) }
    fun SetDeviceFontName(deviceFontName: CPointer<*>?): Int = checkHresult(abiIXpsOMGlyphsEditor_20(ptr, deviceFontName))
    fun SetDeviceFontName(deviceFontName: CValuesRef<*>?): Int = memScoped { SetDeviceFontName(deviceFontName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5ab8616u, 0x5b16u, 0x4b9fu, 0x962989b323ed7909uL)
    }
}

interface IXpsOMGlyphsEditorImpl {
    fun ApplyEdits(): Int
    fun GetUnicodeString(unicodeString: COpaquePointer?): Int
    fun SetUnicodeString(unicodeString: COpaquePointer?): Int
    fun GetGlyphIndexCount(indexCount: COpaquePointer?): Int
    fun GetGlyphIndices(indexCount: COpaquePointer?, glyphIndices: COpaquePointer?): Int
    fun SetGlyphIndices(indexCount: UInt, glyphIndices: COpaquePointer?): Int
    fun GetGlyphMappingCount(glyphMappingCount: COpaquePointer?): Int
    fun GetGlyphMappings(glyphMappingCount: COpaquePointer?, glyphMappings: COpaquePointer?): Int
    fun SetGlyphMappings(glyphMappingCount: UInt, glyphMappings: COpaquePointer?): Int
    fun GetProhibitedCaretStopCount(prohibitedCaretStopCount: COpaquePointer?): Int
    fun GetProhibitedCaretStops(count: COpaquePointer?, prohibitedCaretStops: COpaquePointer?): Int
    fun SetProhibitedCaretStops(count: UInt, prohibitedCaretStops: COpaquePointer?): Int
    fun GetBidiLevel(bidiLevel: COpaquePointer?): Int
    fun SetBidiLevel(bidiLevel: UInt): Int
    fun GetIsSideways(isSideways: COpaquePointer?): Int
    fun SetIsSideways(isSideways: Int): Int
    fun GetDeviceFontName(deviceFontName: COpaquePointer?): Int
    fun SetDeviceFontName(deviceFontName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5ab8616u, 0x5b16u, 0x4b9fu, 0x962989b323ed7909uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa5ab8616u, 0x5b16u, 0x4b9fu, 0x962989b323ed7909uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).ApplyEdits() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).GetUnicodeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).SetUnicodeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).GetGlyphIndexCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).GetGlyphIndices(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).SetGlyphIndices(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).GetGlyphMappingCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).GetGlyphMappings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).SetGlyphMappings(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).GetProhibitedCaretStopCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).GetProhibitedCaretStops(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).SetProhibitedCaretStops(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).GetBidiLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).SetBidiLevel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).GetIsSideways(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).SetIsSideways(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).GetDeviceFontName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGlyphsEditorImpl).SetDeviceFontName(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMGradientBrush_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientBrush_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientBrush_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientBrush_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientBrush_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientBrush_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMGradientBrush_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientBrush_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IXpsOMGradientBrush(ptr: COpaquePointer) : IXpsOMBrush(ptr) {
    fun GetGradientStops(gradientStops: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientBrush_7(ptr, gradientStops))
    fun GetGradientStops(gradientStops: CValuesRef<*>?): Int = memScoped { GetGradientStops(gradientStops?.getPointer(this)) }
    fun GetTransform(transform: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientBrush_8(ptr, transform))
    fun GetTransform(transform: CValuesRef<*>?): Int = memScoped { GetTransform(transform?.getPointer(this)) }
    fun GetTransformLocal(transform: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientBrush_9(ptr, transform))
    fun GetTransformLocal(transform: CValuesRef<*>?): Int = memScoped { GetTransformLocal(transform?.getPointer(this)) }
    fun SetTransformLocal(transform: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientBrush_10(ptr, transform))
    fun SetTransformLocal(transform: CValuesRef<*>?): Int = memScoped { SetTransformLocal(transform?.getPointer(this)) }
    fun GetTransformLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientBrush_11(ptr, key))
    fun GetTransformLookup(key: CValuesRef<*>?): Int = memScoped { GetTransformLookup(key?.getPointer(this)) }
    fun SetTransformLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientBrush_12(ptr, key))
    fun SetTransformLookup(key: CValuesRef<*>?): Int = memScoped { SetTransformLookup(key?.getPointer(this)) }
    fun GetSpreadMethod(spreadMethod: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientBrush_13(ptr, spreadMethod))
    fun GetSpreadMethod(spreadMethod: CValuesRef<*>?): Int = memScoped { GetSpreadMethod(spreadMethod?.getPointer(this)) }
    fun SetSpreadMethod(spreadMethod: Int): Int = checkHresult(abiIXpsOMGradientBrush_14(ptr, spreadMethod))
    fun GetColorInterpolationMode(colorInterpolationMode: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientBrush_15(ptr, colorInterpolationMode))
    fun GetColorInterpolationMode(colorInterpolationMode: CValuesRef<*>?): Int = memScoped { GetColorInterpolationMode(colorInterpolationMode?.getPointer(this)) }
    fun SetColorInterpolationMode(colorInterpolationMode: Int): Int = checkHresult(abiIXpsOMGradientBrush_16(ptr, colorInterpolationMode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedb59622u, 0x61a2u, 0x42c3u, 0xbaceacf2286c06bfuL)
    }
}

interface IXpsOMGradientBrushImpl : IXpsOMBrushImpl {
    fun GetGradientStops(gradientStops: COpaquePointer?): Int
    fun GetTransform(transform: COpaquePointer?): Int
    fun GetTransformLocal(transform: COpaquePointer?): Int
    fun SetTransformLocal(transform: COpaquePointer?): Int
    fun GetTransformLookup(key: COpaquePointer?): Int
    fun SetTransformLookup(key: COpaquePointer?): Int
    fun GetSpreadMethod(spreadMethod: COpaquePointer?): Int
    fun SetSpreadMethod(spreadMethod: Int): Int
    fun GetColorInterpolationMode(colorInterpolationMode: COpaquePointer?): Int
    fun SetColorInterpolationMode(colorInterpolationMode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedb59622u, 0x61a2u, 0x42c3u, 0xbaceacf2286c06bfuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xedb59622u, 0x61a2u, 0x42c3u, 0xbaceacf2286c06bfuL), guidOf(0x56a3f80cu, 0xea4cu, 0x4187u, 0xa57ba2a473b2b42buL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMGradientBrushImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).GetGradientStops(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).GetSpreadMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMGradientBrushImpl).SetSpreadMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientBrushImpl).GetColorInterpolationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMGradientBrushImpl).SetColorInterpolationMode(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMGradientStop_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientStop_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientStop_5(self: COpaquePointer?, a0: Float): Int = method(self, 5).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMGradientStop_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGradientStop_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMGradientStop_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMGradientStop(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOwner(owner: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientStop_3(ptr, owner))
    fun GetOwner(owner: CValuesRef<*>?): Int = memScoped { GetOwner(owner?.getPointer(this)) }
    fun GetOffset(offset: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientStop_4(ptr, offset))
    fun GetOffset(offset: CValuesRef<*>?): Int = memScoped { GetOffset(offset?.getPointer(this)) }
    fun SetOffset(offset: Float): Int = checkHresult(abiIXpsOMGradientStop_5(ptr, offset))
    fun GetColor(color: CPointer<*>?, colorProfile: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientStop_6(ptr, color, colorProfile))
    fun GetColor(color: CValuesRef<*>?, colorProfile: CValuesRef<*>?): Int = memScoped { GetColor(color?.getPointer(this), colorProfile?.getPointer(this)) }
    fun SetColor(color: CPointer<*>?, colorProfile: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientStop_7(ptr, color, colorProfile))
    fun SetColor(color: CValuesRef<*>?, colorProfile: CValuesRef<*>?): Int = memScoped { SetColor(color?.getPointer(this), colorProfile?.getPointer(this)) }
    fun Clone(gradientStop: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientStop_8(ptr, gradientStop))
    fun Clone(gradientStop: CValuesRef<*>?): Int = memScoped { Clone(gradientStop?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cf4f5ccu, 0x3969u, 0x49b5u, 0xa70a5550b618fe49uL)
    }
}

interface IXpsOMGradientStopImpl {
    fun GetOwner(owner: COpaquePointer?): Int
    fun GetOffset(offset: COpaquePointer?): Int
    fun SetOffset(offset: Float): Int
    fun GetColor(color: COpaquePointer?, colorProfile: COpaquePointer?): Int
    fun SetColor(color: COpaquePointer?, colorProfile: COpaquePointer?): Int
    fun Clone(gradientStop: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cf4f5ccu, 0x3969u, 0x49b5u, 0xa70a5550b618fe49uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5cf4f5ccu, 0x3969u, 0x49b5u, 0xa70a5550b618fe49uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientStopImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientStopImpl).GetOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMGradientStopImpl).SetOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientStopImpl).GetColor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientStopImpl).SetColor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientStopImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMGradientStopCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMGradientStopCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMGradientStopCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMGradientStopCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMGradientStopCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMGradientStopCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMGradientStopCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientStopCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, stop: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientStopCollection_4(ptr, index, stop))
    fun GetAt(index: UInt, stop: CValuesRef<*>?): Int = memScoped { GetAt(index, stop?.getPointer(this)) }
    fun InsertAt(index: UInt, stop: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientStopCollection_5(ptr, index, stop))
    fun InsertAt(index: UInt, stop: CValuesRef<*>?): Int = memScoped { InsertAt(index, stop?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMGradientStopCollection_6(ptr, index))
    fun SetAt(index: UInt, stop: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientStopCollection_7(ptr, index, stop))
    fun SetAt(index: UInt, stop: CValuesRef<*>?): Int = memScoped { SetAt(index, stop?.getPointer(this)) }
    fun Append(stop: CPointer<*>?): Int = checkHresult(abiIXpsOMGradientStopCollection_8(ptr, stop))
    fun Append(stop: CValuesRef<*>?): Int = memScoped { Append(stop?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9174c3au, 0x3cd3u, 0x4319u, 0xbda411a39392ceefuL)
    }
}

interface IXpsOMGradientStopCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, stop: COpaquePointer?): Int
    fun InsertAt(index: UInt, stop: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, stop: COpaquePointer?): Int
    fun Append(stop: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9174c3au, 0x3cd3u, 0x4319u, 0xbda411a39392ceefuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc9174c3au, 0x3cd3u, 0x4319u, 0xbda411a39392ceefuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientStopCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientStopCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientStopCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMGradientStopCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientStopCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMGradientStopCollectionImpl).Append(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMImageBrush_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMImageBrush_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMImageBrush_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMImageBrush_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMImageBrush_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMImageBrush(ptr: COpaquePointer) : IXpsOMTileBrush(ptr) {
    fun GetImageResource(imageResource: CPointer<*>?): Int = checkHresult(abiIXpsOMImageBrush_18(ptr, imageResource))
    fun GetImageResource(imageResource: CValuesRef<*>?): Int = memScoped { GetImageResource(imageResource?.getPointer(this)) }
    fun SetImageResource(imageResource: CPointer<*>?): Int = checkHresult(abiIXpsOMImageBrush_19(ptr, imageResource))
    fun SetImageResource(imageResource: CValuesRef<*>?): Int = memScoped { SetImageResource(imageResource?.getPointer(this)) }
    fun GetColorProfileResource(colorProfileResource: CPointer<*>?): Int = checkHresult(abiIXpsOMImageBrush_20(ptr, colorProfileResource))
    fun GetColorProfileResource(colorProfileResource: CValuesRef<*>?): Int = memScoped { GetColorProfileResource(colorProfileResource?.getPointer(this)) }
    fun SetColorProfileResource(colorProfileResource: CPointer<*>?): Int = checkHresult(abiIXpsOMImageBrush_21(ptr, colorProfileResource))
    fun SetColorProfileResource(colorProfileResource: CValuesRef<*>?): Int = memScoped { SetColorProfileResource(colorProfileResource?.getPointer(this)) }
    fun Clone(imageBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMImageBrush_22(ptr, imageBrush))
    fun Clone(imageBrush: CValuesRef<*>?): Int = memScoped { Clone(imageBrush?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3df0b466u, 0xd382u, 0x49efu, 0x8550dd94c80242e4uL)
    }
}

interface IXpsOMImageBrushImpl : IXpsOMTileBrushImpl {
    fun GetImageResource(imageResource: COpaquePointer?): Int
    fun SetImageResource(imageResource: COpaquePointer?): Int
    fun GetColorProfileResource(colorProfileResource: COpaquePointer?): Int
    fun SetColorProfileResource(colorProfileResource: COpaquePointer?): Int
    fun Clone(imageBrush: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3df0b466u, 0xd382u, 0x49efu, 0x8550dd94c80242e4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3df0b466u, 0xd382u, 0x49efu, 0x8550dd94c80242e4uL), guidOf(0xfc2328du, 0xd722u, 0x4a54u, 0xb2ecbe90218a789euL), guidOf(0x56a3f80cu, 0xea4cu, 0x4187u, 0xa57ba2a473b2b42buL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMImageBrushImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetViewbox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).SetViewbox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetViewport(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).SetViewport(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetTileMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMImageBrushImpl).SetTileMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetImageResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).SetImageResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).GetColorProfileResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).SetColorProfileResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageBrushImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMImageResource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMImageResource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXpsOMImageResource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMImageResource(ptr: COpaquePointer) : IXpsOMResource(ptr) {
    fun GetStream(readerStream: CPointer<*>?): Int = checkHresult(abiIXpsOMImageResource_5(ptr, readerStream))
    fun GetStream(readerStream: CValuesRef<*>?): Int = memScoped { GetStream(readerStream?.getPointer(this)) }
    fun SetContent(sourceStream: CPointer<*>?, imageType: Int, partName: CPointer<*>?): Int = checkHresult(abiIXpsOMImageResource_6(ptr, sourceStream, imageType, partName))
    fun SetContent(sourceStream: CValuesRef<*>?, imageType: Int, partName: CValuesRef<*>?): Int = memScoped { SetContent(sourceStream?.getPointer(this), imageType, partName?.getPointer(this)) }
    fun GetImageType(imageType: CPointer<*>?): Int = checkHresult(abiIXpsOMImageResource_7(ptr, imageType))
    fun GetImageType(imageType: CValuesRef<*>?): Int = memScoped { GetImageType(imageType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3db8417du, 0xae50u, 0x485eu, 0x9a44d7758f78a23fuL)
    }
}

interface IXpsOMImageResourceImpl : IXpsOMResourceImpl {
    fun GetStream(readerStream: COpaquePointer?): Int
    fun SetContent(sourceStream: COpaquePointer?, imageType: Int, partName: COpaquePointer?): Int
    fun GetImageType(imageType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3db8417du, 0xae50u, 0x485eu, 0x9a44d7758f78a23fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3db8417du, 0xae50u, 0x485eu, 0x9a44d7758f78a23fuL), guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceImpl).SetContent(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceImpl).GetImageType(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMImageResourceCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMImageResourceCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMImageResourceCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMImageResourceCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMImageResourceCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMImageResourceCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMImageResourceCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMImageResourceCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMImageResourceCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMImageResourceCollection_4(ptr, index, `object`))
    fun GetAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { GetAt(index, `object`?.getPointer(this)) }
    fun InsertAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMImageResourceCollection_5(ptr, index, `object`))
    fun InsertAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { InsertAt(index, `object`?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMImageResourceCollection_6(ptr, index))
    fun SetAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMImageResourceCollection_7(ptr, index, `object`))
    fun SetAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { SetAt(index, `object`?.getPointer(this)) }
    fun Append(`object`: CPointer<*>?): Int = checkHresult(abiIXpsOMImageResourceCollection_8(ptr, `object`))
    fun Append(`object`: CValuesRef<*>?): Int = memScoped { Append(`object`?.getPointer(this)) }
    fun GetByPartName(partName: CPointer<*>?, part: CPointer<*>?): Int = checkHresult(abiIXpsOMImageResourceCollection_9(ptr, partName, part))
    fun GetByPartName(partName: CValuesRef<*>?, part: CValuesRef<*>?): Int = memScoped { GetByPartName(partName?.getPointer(this), part?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a4a1a71u, 0x9cdeu, 0x4b71u, 0xb33f62de843eabfeuL)
    }
}

interface IXpsOMImageResourceCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, `object`: COpaquePointer?): Int
    fun InsertAt(index: UInt, `object`: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, `object`: COpaquePointer?): Int
    fun Append(`object`: COpaquePointer?): Int
    fun GetByPartName(partName: COpaquePointer?, part: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a4a1a71u, 0x9cdeu, 0x4b71u, 0xb33f62de843eabfeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7a4a1a71u, 0x9cdeu, 0x4b71u, 0xb33f62de843eabfeuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMImageResourceCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceCollectionImpl).Append(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMImageResourceCollectionImpl).GetByPartName(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMLinearGradientBrush_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMLinearGradientBrush_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMLinearGradientBrush_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMLinearGradientBrush_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMLinearGradientBrush_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMLinearGradientBrush(ptr: COpaquePointer) : IXpsOMGradientBrush(ptr) {
    fun GetStartPoint(startPoint: CPointer<*>?): Int = checkHresult(abiIXpsOMLinearGradientBrush_17(ptr, startPoint))
    fun GetStartPoint(startPoint: CValuesRef<*>?): Int = memScoped { GetStartPoint(startPoint?.getPointer(this)) }
    fun SetStartPoint(startPoint: CPointer<*>?): Int = checkHresult(abiIXpsOMLinearGradientBrush_18(ptr, startPoint))
    fun SetStartPoint(startPoint: CValuesRef<*>?): Int = memScoped { SetStartPoint(startPoint?.getPointer(this)) }
    fun GetEndPoint(endPoint: CPointer<*>?): Int = checkHresult(abiIXpsOMLinearGradientBrush_19(ptr, endPoint))
    fun GetEndPoint(endPoint: CValuesRef<*>?): Int = memScoped { GetEndPoint(endPoint?.getPointer(this)) }
    fun SetEndPoint(endPoint: CPointer<*>?): Int = checkHresult(abiIXpsOMLinearGradientBrush_20(ptr, endPoint))
    fun SetEndPoint(endPoint: CValuesRef<*>?): Int = memScoped { SetEndPoint(endPoint?.getPointer(this)) }
    fun Clone(linearGradientBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMLinearGradientBrush_21(ptr, linearGradientBrush))
    fun Clone(linearGradientBrush: CValuesRef<*>?): Int = memScoped { Clone(linearGradientBrush?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e279fu, 0xc30du, 0x40ffu, 0x93ec1950d3c528dbuL)
    }
}

interface IXpsOMLinearGradientBrushImpl : IXpsOMGradientBrushImpl {
    fun GetStartPoint(startPoint: COpaquePointer?): Int
    fun SetStartPoint(startPoint: COpaquePointer?): Int
    fun GetEndPoint(endPoint: COpaquePointer?): Int
    fun SetEndPoint(endPoint: COpaquePointer?): Int
    fun Clone(linearGradientBrush: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e279fu, 0xc30du, 0x40ffu, 0x93ec1950d3c528dbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e279fu, 0xc30du, 0x40ffu, 0x93ec1950d3c528dbuL), guidOf(0xedb59622u, 0x61a2u, 0x42c3u, 0xbaceacf2286c06bfuL), guidOf(0x56a3f80cu, 0xea4cu, 0x4187u, 0xa57ba2a473b2b42buL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetGradientStops(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetSpreadMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).SetSpreadMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetColorInterpolationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).SetColorInterpolationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetStartPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).SetStartPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).GetEndPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).SetEndPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMLinearGradientBrushImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMMatrixTransform_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMMatrixTransform_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMMatrixTransform_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMMatrixTransform(ptr: COpaquePointer) : IXpsOMShareable(ptr) {
    fun GetMatrix(matrix: CPointer<*>?): Int = checkHresult(abiIXpsOMMatrixTransform_5(ptr, matrix))
    fun GetMatrix(matrix: CValuesRef<*>?): Int = memScoped { GetMatrix(matrix?.getPointer(this)) }
    fun SetMatrix(matrix: CPointer<*>?): Int = checkHresult(abiIXpsOMMatrixTransform_6(ptr, matrix))
    fun SetMatrix(matrix: CValuesRef<*>?): Int = memScoped { SetMatrix(matrix?.getPointer(this)) }
    fun Clone(matrixTransform: CPointer<*>?): Int = checkHresult(abiIXpsOMMatrixTransform_7(ptr, matrixTransform))
    fun Clone(matrixTransform: CValuesRef<*>?): Int = memScoped { Clone(matrixTransform?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb77330ffu, 0xbb37u, 0x4501u, 0xa93ef1b1e50bfc46uL)
    }
}

interface IXpsOMMatrixTransformImpl : IXpsOMShareableImpl {
    fun GetMatrix(matrix: COpaquePointer?): Int
    fun SetMatrix(matrix: COpaquePointer?): Int
    fun Clone(matrixTransform: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb77330ffu, 0xbb37u, 0x4501u, 0xa93ef1b1e50bfc46uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb77330ffu, 0xbb37u, 0x4501u, 0xa93ef1b1e50bfc46uL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMMatrixTransformImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMMatrixTransformImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMMatrixTransformImpl).GetMatrix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMMatrixTransformImpl).SetMatrix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMMatrixTransformImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMNameCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMNameCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IXpsOMNameCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMNameCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, name: CPointer<*>?): Int = checkHresult(abiIXpsOMNameCollection_4(ptr, index, name))
    fun GetAt(index: UInt, name: CValuesRef<*>?): Int = memScoped { GetAt(index, name?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bddf8ecu, 0xc915u, 0x421bu, 0xa166d173d25653d2uL)
    }
}

interface IXpsOMNameCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, name: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4bddf8ecu, 0xc915u, 0x421bu, 0xa166d173d25653d2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4bddf8ecu, 0xc915u, 0x421bu, 0xa166d173d25653d2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMNameCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMNameCollectionImpl).GetAt(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMObjectFactory_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMObjectFactory_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXpsOMObjectFactory_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXpsOMObjectFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsOMObjectFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsOMObjectFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsOMObjectFactory_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsOMObjectFactory_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXpsOMObjectFactory_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMObjectFactory_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMObjectFactory_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMObjectFactory_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMObjectFactory_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXpsOMObjectFactory_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiIXpsOMObjectFactory_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMObjectFactory_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMObjectFactory_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMObjectFactory_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMObjectFactory_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMObjectFactory_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMObjectFactory_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsOMObjectFactory_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsOMObjectFactory_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXpsOMObjectFactory_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsOMObjectFactory_27(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIXpsOMObjectFactory_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsOMObjectFactory_29(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4))

private fun abiIXpsOMObjectFactory_30(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Float, a3: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long, Long, Float, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIXpsOMObjectFactory_31(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIXpsOMObjectFactory_32(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIXpsOMObjectFactory_33(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMObjectFactory_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMObjectFactory_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMObjectFactory_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, a4, address(a5), address(a6), address(a7), address(a8), address(a9), address(a10))

private fun abiIXpsOMObjectFactory_37(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4), address(a5), address(a6), address(a7), address(a8))

private fun abiIXpsOMObjectFactory_38(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMObjectFactory_39(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMObjectFactory(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreatePackage(`package`: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_3(ptr, `package`))
    fun CreatePackage(`package`: CValuesRef<*>?): Int = memScoped { CreatePackage(`package`?.getPointer(this)) }
    fun CreatePackageFromFile(filename: CPointer<*>?, reuseObjects: Int, `package`: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_4(ptr, filename, reuseObjects, `package`))
    fun CreatePackageFromFile(filename: CValuesRef<*>?, reuseObjects: Int, `package`: CValuesRef<*>?): Int = memScoped { CreatePackageFromFile(filename?.getPointer(this), reuseObjects, `package`?.getPointer(this)) }
    fun CreatePackageFromStream(stream: CPointer<*>?, reuseObjects: Int, `package`: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_5(ptr, stream, reuseObjects, `package`))
    fun CreatePackageFromStream(stream: CValuesRef<*>?, reuseObjects: Int, `package`: CValuesRef<*>?): Int = memScoped { CreatePackageFromStream(stream?.getPointer(this), reuseObjects, `package`?.getPointer(this)) }
    fun CreateStoryFragmentsResource(acquiredStream: CPointer<*>?, partUri: CPointer<*>?, storyFragmentsResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_6(ptr, acquiredStream, partUri, storyFragmentsResource))
    fun CreateStoryFragmentsResource(acquiredStream: CValuesRef<*>?, partUri: CValuesRef<*>?, storyFragmentsResource: CValuesRef<*>?): Int = memScoped { CreateStoryFragmentsResource(acquiredStream?.getPointer(this), partUri?.getPointer(this), storyFragmentsResource?.getPointer(this)) }
    fun CreateDocumentStructureResource(acquiredStream: CPointer<*>?, partUri: CPointer<*>?, documentStructureResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_7(ptr, acquiredStream, partUri, documentStructureResource))
    fun CreateDocumentStructureResource(acquiredStream: CValuesRef<*>?, partUri: CValuesRef<*>?, documentStructureResource: CValuesRef<*>?): Int = memScoped { CreateDocumentStructureResource(acquiredStream?.getPointer(this), partUri?.getPointer(this), documentStructureResource?.getPointer(this)) }
    fun CreateSignatureBlockResource(acquiredStream: CPointer<*>?, partUri: CPointer<*>?, signatureBlockResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_8(ptr, acquiredStream, partUri, signatureBlockResource))
    fun CreateSignatureBlockResource(acquiredStream: CValuesRef<*>?, partUri: CValuesRef<*>?, signatureBlockResource: CValuesRef<*>?): Int = memScoped { CreateSignatureBlockResource(acquiredStream?.getPointer(this), partUri?.getPointer(this), signatureBlockResource?.getPointer(this)) }
    fun CreateRemoteDictionaryResource(dictionary: CPointer<*>?, partUri: CPointer<*>?, remoteDictionaryResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_9(ptr, dictionary, partUri, remoteDictionaryResource))
    fun CreateRemoteDictionaryResource(dictionary: CValuesRef<*>?, partUri: CValuesRef<*>?, remoteDictionaryResource: CValuesRef<*>?): Int = memScoped { CreateRemoteDictionaryResource(dictionary?.getPointer(this), partUri?.getPointer(this), remoteDictionaryResource?.getPointer(this)) }
    fun CreateRemoteDictionaryResourceFromStream(dictionaryMarkupStream: CPointer<*>?, dictionaryPartUri: CPointer<*>?, resources: CPointer<*>?, dictionaryResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_10(ptr, dictionaryMarkupStream, dictionaryPartUri, resources, dictionaryResource))
    fun CreateRemoteDictionaryResourceFromStream(dictionaryMarkupStream: CValuesRef<*>?, dictionaryPartUri: CValuesRef<*>?, resources: CValuesRef<*>?, dictionaryResource: CValuesRef<*>?): Int = memScoped { CreateRemoteDictionaryResourceFromStream(dictionaryMarkupStream?.getPointer(this), dictionaryPartUri?.getPointer(this), resources?.getPointer(this), dictionaryResource?.getPointer(this)) }
    fun CreatePartResources(partResources: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_11(ptr, partResources))
    fun CreatePartResources(partResources: CValuesRef<*>?): Int = memScoped { CreatePartResources(partResources?.getPointer(this)) }
    fun CreateDocumentSequence(partUri: CPointer<*>?, documentSequence: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_12(ptr, partUri, documentSequence))
    fun CreateDocumentSequence(partUri: CValuesRef<*>?, documentSequence: CValuesRef<*>?): Int = memScoped { CreateDocumentSequence(partUri?.getPointer(this), documentSequence?.getPointer(this)) }
    fun CreateDocument(partUri: CPointer<*>?, document: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_13(ptr, partUri, document))
    fun CreateDocument(partUri: CValuesRef<*>?, document: CValuesRef<*>?): Int = memScoped { CreateDocument(partUri?.getPointer(this), document?.getPointer(this)) }
    fun CreatePageReference(advisoryPageDimensions: CPointer<*>?, pageReference: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_14(ptr, advisoryPageDimensions, pageReference))
    fun CreatePageReference(advisoryPageDimensions: CValuesRef<*>?, pageReference: CValuesRef<*>?): Int = memScoped { CreatePageReference(advisoryPageDimensions?.getPointer(this), pageReference?.getPointer(this)) }
    fun CreatePage(pageDimensions: CPointer<*>?, language: CPointer<*>?, partUri: CPointer<*>?, page: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_15(ptr, pageDimensions, language, partUri, page))
    fun CreatePage(pageDimensions: CValuesRef<*>?, language: CValuesRef<*>?, partUri: CValuesRef<*>?, page: CValuesRef<*>?): Int = memScoped { CreatePage(pageDimensions?.getPointer(this), language?.getPointer(this), partUri?.getPointer(this), page?.getPointer(this)) }
    fun CreatePageFromStream(pageMarkupStream: CPointer<*>?, partUri: CPointer<*>?, resources: CPointer<*>?, reuseObjects: Int, page: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_16(ptr, pageMarkupStream, partUri, resources, reuseObjects, page))
    fun CreatePageFromStream(pageMarkupStream: CValuesRef<*>?, partUri: CValuesRef<*>?, resources: CValuesRef<*>?, reuseObjects: Int, page: CValuesRef<*>?): Int = memScoped { CreatePageFromStream(pageMarkupStream?.getPointer(this), partUri?.getPointer(this), resources?.getPointer(this), reuseObjects, page?.getPointer(this)) }
    fun CreateCanvas(canvas: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_17(ptr, canvas))
    fun CreateCanvas(canvas: CValuesRef<*>?): Int = memScoped { CreateCanvas(canvas?.getPointer(this)) }
    fun CreateGlyphs(fontResource: CPointer<*>?, glyphs: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_18(ptr, fontResource, glyphs))
    fun CreateGlyphs(fontResource: CValuesRef<*>?, glyphs: CValuesRef<*>?): Int = memScoped { CreateGlyphs(fontResource?.getPointer(this), glyphs?.getPointer(this)) }
    fun CreatePath(path: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_19(ptr, path))
    fun CreatePath(path: CValuesRef<*>?): Int = memScoped { CreatePath(path?.getPointer(this)) }
    fun CreateGeometry(geometry: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_20(ptr, geometry))
    fun CreateGeometry(geometry: CValuesRef<*>?): Int = memScoped { CreateGeometry(geometry?.getPointer(this)) }
    fun CreateGeometryFigure(startPoint: CPointer<*>?, figure: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_21(ptr, startPoint, figure))
    fun CreateGeometryFigure(startPoint: CValuesRef<*>?, figure: CValuesRef<*>?): Int = memScoped { CreateGeometryFigure(startPoint?.getPointer(this), figure?.getPointer(this)) }
    fun CreateMatrixTransform(matrix: CPointer<*>?, transform: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_22(ptr, matrix, transform))
    fun CreateMatrixTransform(matrix: CValuesRef<*>?, transform: CValuesRef<*>?): Int = memScoped { CreateMatrixTransform(matrix?.getPointer(this), transform?.getPointer(this)) }
    fun CreateSolidColorBrush(color: CPointer<*>?, colorProfile: CPointer<*>?, solidColorBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_23(ptr, color, colorProfile, solidColorBrush))
    fun CreateSolidColorBrush(color: CValuesRef<*>?, colorProfile: CValuesRef<*>?, solidColorBrush: CValuesRef<*>?): Int = memScoped { CreateSolidColorBrush(color?.getPointer(this), colorProfile?.getPointer(this), solidColorBrush?.getPointer(this)) }
    fun CreateColorProfileResource(acquiredStream: CPointer<*>?, partUri: CPointer<*>?, colorProfileResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_24(ptr, acquiredStream, partUri, colorProfileResource))
    fun CreateColorProfileResource(acquiredStream: CValuesRef<*>?, partUri: CValuesRef<*>?, colorProfileResource: CValuesRef<*>?): Int = memScoped { CreateColorProfileResource(acquiredStream?.getPointer(this), partUri?.getPointer(this), colorProfileResource?.getPointer(this)) }
    fun CreateImageBrush(image: CPointer<*>?, viewBox: CPointer<*>?, viewPort: CPointer<*>?, imageBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_25(ptr, image, viewBox, viewPort, imageBrush))
    fun CreateImageBrush(image: CValuesRef<*>?, viewBox: CValuesRef<*>?, viewPort: CValuesRef<*>?, imageBrush: CValuesRef<*>?): Int = memScoped { CreateImageBrush(image?.getPointer(this), viewBox?.getPointer(this), viewPort?.getPointer(this), imageBrush?.getPointer(this)) }
    fun CreateVisualBrush(viewBox: CPointer<*>?, viewPort: CPointer<*>?, visualBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_26(ptr, viewBox, viewPort, visualBrush))
    fun CreateVisualBrush(viewBox: CValuesRef<*>?, viewPort: CValuesRef<*>?, visualBrush: CValuesRef<*>?): Int = memScoped { CreateVisualBrush(viewBox?.getPointer(this), viewPort?.getPointer(this), visualBrush?.getPointer(this)) }
    fun CreateImageResource(acquiredStream: CPointer<*>?, contentType: Int, partUri: CPointer<*>?, imageResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_27(ptr, acquiredStream, contentType, partUri, imageResource))
    fun CreateImageResource(acquiredStream: CValuesRef<*>?, contentType: Int, partUri: CValuesRef<*>?, imageResource: CValuesRef<*>?): Int = memScoped { CreateImageResource(acquiredStream?.getPointer(this), contentType, partUri?.getPointer(this), imageResource?.getPointer(this)) }
    fun CreatePrintTicketResource(acquiredStream: CPointer<*>?, partUri: CPointer<*>?, printTicketResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_28(ptr, acquiredStream, partUri, printTicketResource))
    fun CreatePrintTicketResource(acquiredStream: CValuesRef<*>?, partUri: CValuesRef<*>?, printTicketResource: CValuesRef<*>?): Int = memScoped { CreatePrintTicketResource(acquiredStream?.getPointer(this), partUri?.getPointer(this), printTicketResource?.getPointer(this)) }
    fun CreateFontResource(acquiredStream: CPointer<*>?, fontEmbedding: Int, partUri: CPointer<*>?, isObfSourceStream: Int, fontResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_29(ptr, acquiredStream, fontEmbedding, partUri, isObfSourceStream, fontResource))
    fun CreateFontResource(acquiredStream: CValuesRef<*>?, fontEmbedding: Int, partUri: CValuesRef<*>?, isObfSourceStream: Int, fontResource: CValuesRef<*>?): Int = memScoped { CreateFontResource(acquiredStream?.getPointer(this), fontEmbedding, partUri?.getPointer(this), isObfSourceStream, fontResource?.getPointer(this)) }
    fun CreateGradientStop(color: CPointer<*>?, colorProfile: CPointer<*>?, offset: Float, gradientStop: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_30(ptr, color, colorProfile, offset, gradientStop))
    fun CreateGradientStop(color: CValuesRef<*>?, colorProfile: CValuesRef<*>?, offset: Float, gradientStop: CValuesRef<*>?): Int = memScoped { CreateGradientStop(color?.getPointer(this), colorProfile?.getPointer(this), offset, gradientStop?.getPointer(this)) }
    fun CreateLinearGradientBrush(gradStop1: CPointer<*>?, gradStop2: CPointer<*>?, startPoint: CPointer<*>?, endPoint: CPointer<*>?, linearGradientBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_31(ptr, gradStop1, gradStop2, startPoint, endPoint, linearGradientBrush))
    fun CreateLinearGradientBrush(gradStop1: CValuesRef<*>?, gradStop2: CValuesRef<*>?, startPoint: CValuesRef<*>?, endPoint: CValuesRef<*>?, linearGradientBrush: CValuesRef<*>?): Int = memScoped { CreateLinearGradientBrush(gradStop1?.getPointer(this), gradStop2?.getPointer(this), startPoint?.getPointer(this), endPoint?.getPointer(this), linearGradientBrush?.getPointer(this)) }
    fun CreateRadialGradientBrush(gradStop1: CPointer<*>?, gradStop2: CPointer<*>?, centerPoint: CPointer<*>?, gradientOrigin: CPointer<*>?, radiiSizes: CPointer<*>?, radialGradientBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_32(ptr, gradStop1, gradStop2, centerPoint, gradientOrigin, radiiSizes, radialGradientBrush))
    fun CreateRadialGradientBrush(gradStop1: CValuesRef<*>?, gradStop2: CValuesRef<*>?, centerPoint: CValuesRef<*>?, gradientOrigin: CValuesRef<*>?, radiiSizes: CValuesRef<*>?, radialGradientBrush: CValuesRef<*>?): Int = memScoped { CreateRadialGradientBrush(gradStop1?.getPointer(this), gradStop2?.getPointer(this), centerPoint?.getPointer(this), gradientOrigin?.getPointer(this), radiiSizes?.getPointer(this), radialGradientBrush?.getPointer(this)) }
    fun CreateCoreProperties(partUri: CPointer<*>?, coreProperties: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_33(ptr, partUri, coreProperties))
    fun CreateCoreProperties(partUri: CValuesRef<*>?, coreProperties: CValuesRef<*>?): Int = memScoped { CreateCoreProperties(partUri?.getPointer(this), coreProperties?.getPointer(this)) }
    fun CreateDictionary(dictionary: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_34(ptr, dictionary))
    fun CreateDictionary(dictionary: CValuesRef<*>?): Int = memScoped { CreateDictionary(dictionary?.getPointer(this)) }
    fun CreatePartUriCollection(partUriCollection: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_35(ptr, partUriCollection))
    fun CreatePartUriCollection(partUriCollection: CValuesRef<*>?): Int = memScoped { CreatePartUriCollection(partUriCollection?.getPointer(this)) }
    fun CreatePackageWriterOnFile(fileName: CPointer<*>?, securityAttributes: CPointer<*>?, flagsAndAttributes: UInt, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: CPointer<*>?, coreProperties: CPointer<*>?, packageThumbnail: CPointer<*>?, documentSequencePrintTicket: CPointer<*>?, discardControlPartName: CPointer<*>?, packageWriter: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_36(ptr, fileName, securityAttributes, flagsAndAttributes, optimizeMarkupSize, interleaving, documentSequencePartName, coreProperties, packageThumbnail, documentSequencePrintTicket, discardControlPartName, packageWriter))
    fun CreatePackageWriterOnFile(fileName: CValuesRef<*>?, securityAttributes: CValuesRef<*>?, flagsAndAttributes: UInt, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: CValuesRef<*>?, coreProperties: CValuesRef<*>?, packageThumbnail: CValuesRef<*>?, documentSequencePrintTicket: CValuesRef<*>?, discardControlPartName: CValuesRef<*>?, packageWriter: CValuesRef<*>?): Int = memScoped { CreatePackageWriterOnFile(fileName?.getPointer(this), securityAttributes?.getPointer(this), flagsAndAttributes, optimizeMarkupSize, interleaving, documentSequencePartName?.getPointer(this), coreProperties?.getPointer(this), packageThumbnail?.getPointer(this), documentSequencePrintTicket?.getPointer(this), discardControlPartName?.getPointer(this), packageWriter?.getPointer(this)) }
    fun CreatePackageWriterOnStream(outputStream: CPointer<*>?, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: CPointer<*>?, coreProperties: CPointer<*>?, packageThumbnail: CPointer<*>?, documentSequencePrintTicket: CPointer<*>?, discardControlPartName: CPointer<*>?, packageWriter: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_37(ptr, outputStream, optimizeMarkupSize, interleaving, documentSequencePartName, coreProperties, packageThumbnail, documentSequencePrintTicket, discardControlPartName, packageWriter))
    fun CreatePackageWriterOnStream(outputStream: CValuesRef<*>?, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: CValuesRef<*>?, coreProperties: CValuesRef<*>?, packageThumbnail: CValuesRef<*>?, documentSequencePrintTicket: CValuesRef<*>?, discardControlPartName: CValuesRef<*>?, packageWriter: CValuesRef<*>?): Int = memScoped { CreatePackageWriterOnStream(outputStream?.getPointer(this), optimizeMarkupSize, interleaving, documentSequencePartName?.getPointer(this), coreProperties?.getPointer(this), packageThumbnail?.getPointer(this), documentSequencePrintTicket?.getPointer(this), discardControlPartName?.getPointer(this), packageWriter?.getPointer(this)) }
    fun CreatePartUri(uri: CPointer<*>?, partUri: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_38(ptr, uri, partUri))
    fun CreatePartUri(uri: CValuesRef<*>?, partUri: CValuesRef<*>?): Int = memScoped { CreatePartUri(uri?.getPointer(this), partUri?.getPointer(this)) }
    fun CreateReadOnlyStreamOnFile(filename: CPointer<*>?, stream: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory_39(ptr, filename, stream))
    fun CreateReadOnlyStreamOnFile(filename: CValuesRef<*>?, stream: CValuesRef<*>?): Int = memScoped { CreateReadOnlyStreamOnFile(filename?.getPointer(this), stream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9b2a685u, 0xa50du, 0x4fc2u, 0xb764b56e093ea0cauL)
    }
}

interface IXpsOMObjectFactoryImpl {
    fun CreatePackage(`package`: COpaquePointer?): Int
    fun CreatePackageFromFile(filename: COpaquePointer?, reuseObjects: Int, `package`: COpaquePointer?): Int
    fun CreatePackageFromStream(stream: COpaquePointer?, reuseObjects: Int, `package`: COpaquePointer?): Int
    fun CreateStoryFragmentsResource(acquiredStream: COpaquePointer?, partUri: COpaquePointer?, storyFragmentsResource: COpaquePointer?): Int
    fun CreateDocumentStructureResource(acquiredStream: COpaquePointer?, partUri: COpaquePointer?, documentStructureResource: COpaquePointer?): Int
    fun CreateSignatureBlockResource(acquiredStream: COpaquePointer?, partUri: COpaquePointer?, signatureBlockResource: COpaquePointer?): Int
    fun CreateRemoteDictionaryResource(dictionary: COpaquePointer?, partUri: COpaquePointer?, remoteDictionaryResource: COpaquePointer?): Int
    fun CreateRemoteDictionaryResourceFromStream(dictionaryMarkupStream: COpaquePointer?, dictionaryPartUri: COpaquePointer?, resources: COpaquePointer?, dictionaryResource: COpaquePointer?): Int
    fun CreatePartResources(partResources: COpaquePointer?): Int
    fun CreateDocumentSequence(partUri: COpaquePointer?, documentSequence: COpaquePointer?): Int
    fun CreateDocument(partUri: COpaquePointer?, document: COpaquePointer?): Int
    fun CreatePageReference(advisoryPageDimensions: COpaquePointer?, pageReference: COpaquePointer?): Int
    fun CreatePage(pageDimensions: COpaquePointer?, language: COpaquePointer?, partUri: COpaquePointer?, page: COpaquePointer?): Int
    fun CreatePageFromStream(pageMarkupStream: COpaquePointer?, partUri: COpaquePointer?, resources: COpaquePointer?, reuseObjects: Int, page: COpaquePointer?): Int
    fun CreateCanvas(canvas: COpaquePointer?): Int
    fun CreateGlyphs(fontResource: COpaquePointer?, glyphs: COpaquePointer?): Int
    fun CreatePath(path: COpaquePointer?): Int
    fun CreateGeometry(geometry: COpaquePointer?): Int
    fun CreateGeometryFigure(startPoint: COpaquePointer?, figure: COpaquePointer?): Int
    fun CreateMatrixTransform(matrix: COpaquePointer?, transform: COpaquePointer?): Int
    fun CreateSolidColorBrush(color: COpaquePointer?, colorProfile: COpaquePointer?, solidColorBrush: COpaquePointer?): Int
    fun CreateColorProfileResource(acquiredStream: COpaquePointer?, partUri: COpaquePointer?, colorProfileResource: COpaquePointer?): Int
    fun CreateImageBrush(image: COpaquePointer?, viewBox: COpaquePointer?, viewPort: COpaquePointer?, imageBrush: COpaquePointer?): Int
    fun CreateVisualBrush(viewBox: COpaquePointer?, viewPort: COpaquePointer?, visualBrush: COpaquePointer?): Int
    fun CreateImageResource(acquiredStream: COpaquePointer?, contentType: Int, partUri: COpaquePointer?, imageResource: COpaquePointer?): Int
    fun CreatePrintTicketResource(acquiredStream: COpaquePointer?, partUri: COpaquePointer?, printTicketResource: COpaquePointer?): Int
    fun CreateFontResource(acquiredStream: COpaquePointer?, fontEmbedding: Int, partUri: COpaquePointer?, isObfSourceStream: Int, fontResource: COpaquePointer?): Int
    fun CreateGradientStop(color: COpaquePointer?, colorProfile: COpaquePointer?, offset: Float, gradientStop: COpaquePointer?): Int
    fun CreateLinearGradientBrush(gradStop1: COpaquePointer?, gradStop2: COpaquePointer?, startPoint: COpaquePointer?, endPoint: COpaquePointer?, linearGradientBrush: COpaquePointer?): Int
    fun CreateRadialGradientBrush(gradStop1: COpaquePointer?, gradStop2: COpaquePointer?, centerPoint: COpaquePointer?, gradientOrigin: COpaquePointer?, radiiSizes: COpaquePointer?, radialGradientBrush: COpaquePointer?): Int
    fun CreateCoreProperties(partUri: COpaquePointer?, coreProperties: COpaquePointer?): Int
    fun CreateDictionary(dictionary: COpaquePointer?): Int
    fun CreatePartUriCollection(partUriCollection: COpaquePointer?): Int
    fun CreatePackageWriterOnFile(fileName: COpaquePointer?, securityAttributes: COpaquePointer?, flagsAndAttributes: UInt, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: COpaquePointer?, coreProperties: COpaquePointer?, packageThumbnail: COpaquePointer?, documentSequencePrintTicket: COpaquePointer?, discardControlPartName: COpaquePointer?, packageWriter: COpaquePointer?): Int
    fun CreatePackageWriterOnStream(outputStream: COpaquePointer?, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: COpaquePointer?, coreProperties: COpaquePointer?, packageThumbnail: COpaquePointer?, documentSequencePrintTicket: COpaquePointer?, discardControlPartName: COpaquePointer?, packageWriter: COpaquePointer?): Int
    fun CreatePartUri(uri: COpaquePointer?, partUri: COpaquePointer?): Int
    fun CreateReadOnlyStreamOnFile(filename: COpaquePointer?, stream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf9b2a685u, 0xa50du, 0x4fc2u, 0xb764b56e093ea0cauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf9b2a685u, 0xa50du, 0x4fc2u, 0xb764b56e093ea0cauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePackage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePackageFromFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePackageFromStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateStoryFragmentsResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateDocumentStructureResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateSignatureBlockResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateRemoteDictionaryResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateRemoteDictionaryResourceFromStream(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePartResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateDocumentSequence(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateDocument(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePageReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePageFromStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateCanvas(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateGlyphs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateGeometryFigure(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateMatrixTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateColorProfileResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateImageBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateVisualBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateImageResource(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePrintTicketResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateFontResource(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateGradientStop(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateLinearGradientBrush(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateRadialGradientBrush(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateCoreProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateDictionary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePartUriCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePackageWriterOnFile(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePackageWriterOnStream(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreatePartUri(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactoryImpl).CreateReadOnlyStreamOnFile(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMObjectFactory1_40(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMObjectFactory1_41(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMObjectFactory1_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMObjectFactory1_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMObjectFactory1_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: Int, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: Int, a11: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, a4, address(a5), address(a6), address(a7), address(a8), address(a9), a10, address(a11))

private fun abiIXpsOMObjectFactory1_45(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: Int, a9: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4), address(a5), address(a6), address(a7), a8, address(a9))

private fun abiIXpsOMObjectFactory1_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMObjectFactory1_47(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXpsOMObjectFactory1_48(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIXpsOMObjectFactory1_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXpsOMObjectFactory1_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiIXpsOMObjectFactory1_51(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IXpsOMObjectFactory1(ptr: COpaquePointer) : IXpsOMObjectFactory(ptr) {
    fun GetDocumentTypeFromFile(filename: CPointer<*>?, documentType: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_40(ptr, filename, documentType))
    fun GetDocumentTypeFromFile(filename: CValuesRef<*>?, documentType: CValuesRef<*>?): Int = memScoped { GetDocumentTypeFromFile(filename?.getPointer(this), documentType?.getPointer(this)) }
    fun GetDocumentTypeFromStream(xpsDocumentStream: CPointer<*>?, documentType: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_41(ptr, xpsDocumentStream, documentType))
    fun GetDocumentTypeFromStream(xpsDocumentStream: CValuesRef<*>?, documentType: CValuesRef<*>?): Int = memScoped { GetDocumentTypeFromStream(xpsDocumentStream?.getPointer(this), documentType?.getPointer(this)) }
    fun ConvertHDPhotoToJpegXR(imageResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_42(ptr, imageResource))
    fun ConvertHDPhotoToJpegXR(imageResource: CValuesRef<*>?): Int = memScoped { ConvertHDPhotoToJpegXR(imageResource?.getPointer(this)) }
    fun ConvertJpegXRToHDPhoto(imageResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_43(ptr, imageResource))
    fun ConvertJpegXRToHDPhoto(imageResource: CValuesRef<*>?): Int = memScoped { ConvertJpegXRToHDPhoto(imageResource?.getPointer(this)) }
    fun CreatePackageWriterOnFile1(fileName: CPointer<*>?, securityAttributes: CPointer<*>?, flagsAndAttributes: UInt, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: CPointer<*>?, coreProperties: CPointer<*>?, packageThumbnail: CPointer<*>?, documentSequencePrintTicket: CPointer<*>?, discardControlPartName: CPointer<*>?, documentType: Int, packageWriter: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_44(ptr, fileName, securityAttributes, flagsAndAttributes, optimizeMarkupSize, interleaving, documentSequencePartName, coreProperties, packageThumbnail, documentSequencePrintTicket, discardControlPartName, documentType, packageWriter))
    fun CreatePackageWriterOnFile1(fileName: CValuesRef<*>?, securityAttributes: CValuesRef<*>?, flagsAndAttributes: UInt, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: CValuesRef<*>?, coreProperties: CValuesRef<*>?, packageThumbnail: CValuesRef<*>?, documentSequencePrintTicket: CValuesRef<*>?, discardControlPartName: CValuesRef<*>?, documentType: Int, packageWriter: CValuesRef<*>?): Int = memScoped { CreatePackageWriterOnFile1(fileName?.getPointer(this), securityAttributes?.getPointer(this), flagsAndAttributes, optimizeMarkupSize, interleaving, documentSequencePartName?.getPointer(this), coreProperties?.getPointer(this), packageThumbnail?.getPointer(this), documentSequencePrintTicket?.getPointer(this), discardControlPartName?.getPointer(this), documentType, packageWriter?.getPointer(this)) }
    fun CreatePackageWriterOnStream1(outputStream: CPointer<*>?, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: CPointer<*>?, coreProperties: CPointer<*>?, packageThumbnail: CPointer<*>?, documentSequencePrintTicket: CPointer<*>?, discardControlPartName: CPointer<*>?, documentType: Int, packageWriter: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_45(ptr, outputStream, optimizeMarkupSize, interleaving, documentSequencePartName, coreProperties, packageThumbnail, documentSequencePrintTicket, discardControlPartName, documentType, packageWriter))
    fun CreatePackageWriterOnStream1(outputStream: CValuesRef<*>?, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: CValuesRef<*>?, coreProperties: CValuesRef<*>?, packageThumbnail: CValuesRef<*>?, documentSequencePrintTicket: CValuesRef<*>?, discardControlPartName: CValuesRef<*>?, documentType: Int, packageWriter: CValuesRef<*>?): Int = memScoped { CreatePackageWriterOnStream1(outputStream?.getPointer(this), optimizeMarkupSize, interleaving, documentSequencePartName?.getPointer(this), coreProperties?.getPointer(this), packageThumbnail?.getPointer(this), documentSequencePrintTicket?.getPointer(this), discardControlPartName?.getPointer(this), documentType, packageWriter?.getPointer(this)) }
    fun CreatePackage1(`package`: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_46(ptr, `package`))
    fun CreatePackage1(`package`: CValuesRef<*>?): Int = memScoped { CreatePackage1(`package`?.getPointer(this)) }
    fun CreatePackageFromStream1(stream: CPointer<*>?, reuseObjects: Int, `package`: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_47(ptr, stream, reuseObjects, `package`))
    fun CreatePackageFromStream1(stream: CValuesRef<*>?, reuseObjects: Int, `package`: CValuesRef<*>?): Int = memScoped { CreatePackageFromStream1(stream?.getPointer(this), reuseObjects, `package`?.getPointer(this)) }
    fun CreatePackageFromFile1(filename: CPointer<*>?, reuseObjects: Int, `package`: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_48(ptr, filename, reuseObjects, `package`))
    fun CreatePackageFromFile1(filename: CValuesRef<*>?, reuseObjects: Int, `package`: CValuesRef<*>?): Int = memScoped { CreatePackageFromFile1(filename?.getPointer(this), reuseObjects, `package`?.getPointer(this)) }
    fun CreatePage1(pageDimensions: CPointer<*>?, language: CPointer<*>?, partUri: CPointer<*>?, page: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_49(ptr, pageDimensions, language, partUri, page))
    fun CreatePage1(pageDimensions: CValuesRef<*>?, language: CValuesRef<*>?, partUri: CValuesRef<*>?, page: CValuesRef<*>?): Int = memScoped { CreatePage1(pageDimensions?.getPointer(this), language?.getPointer(this), partUri?.getPointer(this), page?.getPointer(this)) }
    fun CreatePageFromStream1(pageMarkupStream: CPointer<*>?, partUri: CPointer<*>?, resources: CPointer<*>?, reuseObjects: Int, page: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_50(ptr, pageMarkupStream, partUri, resources, reuseObjects, page))
    fun CreatePageFromStream1(pageMarkupStream: CValuesRef<*>?, partUri: CValuesRef<*>?, resources: CValuesRef<*>?, reuseObjects: Int, page: CValuesRef<*>?): Int = memScoped { CreatePageFromStream1(pageMarkupStream?.getPointer(this), partUri?.getPointer(this), resources?.getPointer(this), reuseObjects, page?.getPointer(this)) }
    fun CreateRemoteDictionaryResourceFromStream1(dictionaryMarkupStream: CPointer<*>?, partUri: CPointer<*>?, resources: CPointer<*>?, dictionaryResource: CPointer<*>?): Int = checkHresult(abiIXpsOMObjectFactory1_51(ptr, dictionaryMarkupStream, partUri, resources, dictionaryResource))
    fun CreateRemoteDictionaryResourceFromStream1(dictionaryMarkupStream: CValuesRef<*>?, partUri: CValuesRef<*>?, resources: CValuesRef<*>?, dictionaryResource: CValuesRef<*>?): Int = memScoped { CreateRemoteDictionaryResourceFromStream1(dictionaryMarkupStream?.getPointer(this), partUri?.getPointer(this), resources?.getPointer(this), dictionaryResource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa91b617u, 0xd612u, 0x4181u, 0xbf7cbe5824e9cc8fuL)
    }
}

interface IXpsOMObjectFactory1Impl : IXpsOMObjectFactoryImpl {
    fun GetDocumentTypeFromFile(filename: COpaquePointer?, documentType: COpaquePointer?): Int
    fun GetDocumentTypeFromStream(xpsDocumentStream: COpaquePointer?, documentType: COpaquePointer?): Int
    fun ConvertHDPhotoToJpegXR(imageResource: COpaquePointer?): Int
    fun ConvertJpegXRToHDPhoto(imageResource: COpaquePointer?): Int
    fun CreatePackageWriterOnFile1(fileName: COpaquePointer?, securityAttributes: COpaquePointer?, flagsAndAttributes: UInt, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: COpaquePointer?, coreProperties: COpaquePointer?, packageThumbnail: COpaquePointer?, documentSequencePrintTicket: COpaquePointer?, discardControlPartName: COpaquePointer?, documentType: Int, packageWriter: COpaquePointer?): Int
    fun CreatePackageWriterOnStream1(outputStream: COpaquePointer?, optimizeMarkupSize: Int, interleaving: Int, documentSequencePartName: COpaquePointer?, coreProperties: COpaquePointer?, packageThumbnail: COpaquePointer?, documentSequencePrintTicket: COpaquePointer?, discardControlPartName: COpaquePointer?, documentType: Int, packageWriter: COpaquePointer?): Int
    fun CreatePackage1(`package`: COpaquePointer?): Int
    fun CreatePackageFromStream1(stream: COpaquePointer?, reuseObjects: Int, `package`: COpaquePointer?): Int
    fun CreatePackageFromFile1(filename: COpaquePointer?, reuseObjects: Int, `package`: COpaquePointer?): Int
    fun CreatePage1(pageDimensions: COpaquePointer?, language: COpaquePointer?, partUri: COpaquePointer?, page: COpaquePointer?): Int
    fun CreatePageFromStream1(pageMarkupStream: COpaquePointer?, partUri: COpaquePointer?, resources: COpaquePointer?, reuseObjects: Int, page: COpaquePointer?): Int
    fun CreateRemoteDictionaryResourceFromStream1(dictionaryMarkupStream: COpaquePointer?, partUri: COpaquePointer?, resources: COpaquePointer?, dictionaryResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa91b617u, 0xd612u, 0x4181u, 0xbf7cbe5824e9cc8fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa91b617u, 0xd612u, 0x4181u, 0xbf7cbe5824e9cc8fuL), guidOf(0xf9b2a685u, 0xa50du, 0x4fc2u, 0xb764b56e093ea0cauL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePackage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePackageFromFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePackageFromStream(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateStoryFragmentsResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateDocumentStructureResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateSignatureBlockResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateRemoteDictionaryResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateRemoteDictionaryResourceFromStream(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePartResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateDocumentSequence(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateDocument(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePageReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePage(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePageFromStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateCanvas(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateGlyphs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateGeometryFigure(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateMatrixTransform(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateSolidColorBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateColorProfileResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateImageBrush(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateVisualBrush(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateImageResource(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePrintTicketResource(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateFontResource(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateGradientStop(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateLinearGradientBrush(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateRadialGradientBrush(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateCoreProperties(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateDictionary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePartUriCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePackageWriterOnFile(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePackageWriterOnStream(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePartUri(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateReadOnlyStreamOnFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).GetDocumentTypeFromFile(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).GetDocumentTypeFromStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).ConvertHDPhotoToJpegXR(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).ConvertJpegXRToHDPhoto(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: Int, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: Int, a11: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePackageWriterOnFile1(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: Int, a9: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePackageWriterOnStream1(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePackage1(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePackageFromStream1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePackageFromFile1(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePage1(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreatePageFromStream1(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMObjectFactory1Impl).CreateRemoteDictionaryResourceFromStream1(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIXpsOMPackage_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPackage_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPackage_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPackage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPackage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPackage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPackage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPackage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPackage_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3)

private fun abiIXpsOMPackage_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IXpsOMPackage(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetDocumentSequence(documentSequence: CPointer<*>?): Int = checkHresult(abiIXpsOMPackage_3(ptr, documentSequence))
    fun GetDocumentSequence(documentSequence: CValuesRef<*>?): Int = memScoped { GetDocumentSequence(documentSequence?.getPointer(this)) }
    fun SetDocumentSequence(documentSequence: CPointer<*>?): Int = checkHresult(abiIXpsOMPackage_4(ptr, documentSequence))
    fun SetDocumentSequence(documentSequence: CValuesRef<*>?): Int = memScoped { SetDocumentSequence(documentSequence?.getPointer(this)) }
    fun GetCoreProperties(coreProperties: CPointer<*>?): Int = checkHresult(abiIXpsOMPackage_5(ptr, coreProperties))
    fun GetCoreProperties(coreProperties: CValuesRef<*>?): Int = memScoped { GetCoreProperties(coreProperties?.getPointer(this)) }
    fun SetCoreProperties(coreProperties: CPointer<*>?): Int = checkHresult(abiIXpsOMPackage_6(ptr, coreProperties))
    fun SetCoreProperties(coreProperties: CValuesRef<*>?): Int = memScoped { SetCoreProperties(coreProperties?.getPointer(this)) }
    fun GetDiscardControlPartName(discardControlPartUri: CPointer<*>?): Int = checkHresult(abiIXpsOMPackage_7(ptr, discardControlPartUri))
    fun GetDiscardControlPartName(discardControlPartUri: CValuesRef<*>?): Int = memScoped { GetDiscardControlPartName(discardControlPartUri?.getPointer(this)) }
    fun SetDiscardControlPartName(discardControlPartUri: CPointer<*>?): Int = checkHresult(abiIXpsOMPackage_8(ptr, discardControlPartUri))
    fun SetDiscardControlPartName(discardControlPartUri: CValuesRef<*>?): Int = memScoped { SetDiscardControlPartName(discardControlPartUri?.getPointer(this)) }
    fun GetThumbnailResource(imageResource: CPointer<*>?): Int = checkHresult(abiIXpsOMPackage_9(ptr, imageResource))
    fun GetThumbnailResource(imageResource: CValuesRef<*>?): Int = memScoped { GetThumbnailResource(imageResource?.getPointer(this)) }
    fun SetThumbnailResource(imageResource: CPointer<*>?): Int = checkHresult(abiIXpsOMPackage_10(ptr, imageResource))
    fun SetThumbnailResource(imageResource: CValuesRef<*>?): Int = memScoped { SetThumbnailResource(imageResource?.getPointer(this)) }
    fun WriteToFile(fileName: CPointer<*>?, securityAttributes: CPointer<*>?, flagsAndAttributes: UInt, optimizeMarkupSize: Int): Int = checkHresult(abiIXpsOMPackage_11(ptr, fileName, securityAttributes, flagsAndAttributes, optimizeMarkupSize))
    fun WriteToFile(fileName: CValuesRef<*>?, securityAttributes: CValuesRef<*>?, flagsAndAttributes: UInt, optimizeMarkupSize: Int): Int = memScoped { WriteToFile(fileName?.getPointer(this), securityAttributes?.getPointer(this), flagsAndAttributes, optimizeMarkupSize) }
    fun WriteToStream(stream: CPointer<*>?, optimizeMarkupSize: Int): Int = checkHresult(abiIXpsOMPackage_12(ptr, stream, optimizeMarkupSize))
    fun WriteToStream(stream: CValuesRef<*>?, optimizeMarkupSize: Int): Int = memScoped { WriteToStream(stream?.getPointer(this), optimizeMarkupSize) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18c3df65u, 0x81e1u, 0x4674u, 0x91dcfc452f5a416fuL)
    }
}

interface IXpsOMPackageImpl {
    fun GetDocumentSequence(documentSequence: COpaquePointer?): Int
    fun SetDocumentSequence(documentSequence: COpaquePointer?): Int
    fun GetCoreProperties(coreProperties: COpaquePointer?): Int
    fun SetCoreProperties(coreProperties: COpaquePointer?): Int
    fun GetDiscardControlPartName(discardControlPartUri: COpaquePointer?): Int
    fun SetDiscardControlPartName(discardControlPartUri: COpaquePointer?): Int
    fun GetThumbnailResource(imageResource: COpaquePointer?): Int
    fun SetThumbnailResource(imageResource: COpaquePointer?): Int
    fun WriteToFile(fileName: COpaquePointer?, securityAttributes: COpaquePointer?, flagsAndAttributes: UInt, optimizeMarkupSize: Int): Int
    fun WriteToStream(stream: COpaquePointer?, optimizeMarkupSize: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x18c3df65u, 0x81e1u, 0x4674u, 0x91dcfc452f5a416fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x18c3df65u, 0x81e1u, 0x4674u, 0x91dcfc452f5a416fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageImpl).GetDocumentSequence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageImpl).SetDocumentSequence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageImpl).GetCoreProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageImpl).SetCoreProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageImpl).GetDiscardControlPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageImpl).SetDiscardControlPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageImpl).GetThumbnailResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageImpl).SetThumbnailResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int -> implemented(self) { (it as IXpsOMPackageImpl).WriteToFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXpsOMPackageImpl).WriteToStream(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMPackage1_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPackage1_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: Int, a4: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3, a4)

private fun abiIXpsOMPackage1_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

open class IXpsOMPackage1(ptr: COpaquePointer) : IXpsOMPackage(ptr) {
    fun GetDocumentType(documentType: CPointer<*>?): Int = checkHresult(abiIXpsOMPackage1_13(ptr, documentType))
    fun GetDocumentType(documentType: CValuesRef<*>?): Int = memScoped { GetDocumentType(documentType?.getPointer(this)) }
    fun WriteToFile1(fileName: CPointer<*>?, securityAttributes: CPointer<*>?, flagsAndAttributes: UInt, optimizeMarkupSize: Int, documentType: Int): Int = checkHresult(abiIXpsOMPackage1_14(ptr, fileName, securityAttributes, flagsAndAttributes, optimizeMarkupSize, documentType))
    fun WriteToFile1(fileName: CValuesRef<*>?, securityAttributes: CValuesRef<*>?, flagsAndAttributes: UInt, optimizeMarkupSize: Int, documentType: Int): Int = memScoped { WriteToFile1(fileName?.getPointer(this), securityAttributes?.getPointer(this), flagsAndAttributes, optimizeMarkupSize, documentType) }
    fun WriteToStream1(outputStream: CPointer<*>?, optimizeMarkupSize: Int, documentType: Int): Int = checkHresult(abiIXpsOMPackage1_15(ptr, outputStream, optimizeMarkupSize, documentType))
    fun WriteToStream1(outputStream: CValuesRef<*>?, optimizeMarkupSize: Int, documentType: Int): Int = memScoped { WriteToStream1(outputStream?.getPointer(this), optimizeMarkupSize, documentType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95a9435eu, 0x12bbu, 0x461bu, 0x8e7fc6adb04cd96auL)
    }
}

interface IXpsOMPackage1Impl : IXpsOMPackageImpl {
    fun GetDocumentType(documentType: COpaquePointer?): Int
    fun WriteToFile1(fileName: COpaquePointer?, securityAttributes: COpaquePointer?, flagsAndAttributes: UInt, optimizeMarkupSize: Int, documentType: Int): Int
    fun WriteToStream1(outputStream: COpaquePointer?, optimizeMarkupSize: Int, documentType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95a9435eu, 0x12bbu, 0x461bu, 0x8e7fc6adb04cd96auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x95a9435eu, 0x12bbu, 0x461bu, 0x8e7fc6adb04cd96auL), guidOf(0x18c3df65u, 0x81e1u, 0x4674u, 0x91dcfc452f5a416fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackage1Impl).GetDocumentSequence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackage1Impl).SetDocumentSequence(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackage1Impl).GetCoreProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackage1Impl).SetCoreProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackage1Impl).GetDiscardControlPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackage1Impl).SetDiscardControlPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackage1Impl).GetThumbnailResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackage1Impl).SetThumbnailResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int -> implemented(self) { (it as IXpsOMPackage1Impl).WriteToFile(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXpsOMPackage1Impl).WriteToStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackage1Impl).GetDocumentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: Int, a4: Int -> implemented(self) { (it as IXpsOMPackage1Impl).WriteToFile1(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IXpsOMPackage1Impl).WriteToStream1(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIXpsOMPackageTarget_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IXpsOMPackageTarget(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateXpsOMPackageWriter(documentSequencePartName: CPointer<*>?, documentSequencePrintTicket: CPointer<*>?, discardControlPartName: CPointer<*>?, packageWriter: CPointer<*>?): Int = checkHresult(abiIXpsOMPackageTarget_3(ptr, documentSequencePartName, documentSequencePrintTicket, discardControlPartName, packageWriter))
    fun CreateXpsOMPackageWriter(documentSequencePartName: CValuesRef<*>?, documentSequencePrintTicket: CValuesRef<*>?, discardControlPartName: CValuesRef<*>?, packageWriter: CValuesRef<*>?): Int = memScoped { CreateXpsOMPackageWriter(documentSequencePartName?.getPointer(this), documentSequencePrintTicket?.getPointer(this), discardControlPartName?.getPointer(this), packageWriter?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x219a9db0u, 0x4959u, 0x47d0u, 0x8034b1ce84f41a4duL)
    }
}

interface IXpsOMPackageTargetImpl {
    fun CreateXpsOMPackageWriter(documentSequencePartName: COpaquePointer?, documentSequencePrintTicket: COpaquePointer?, discardControlPartName: COpaquePointer?, packageWriter: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x219a9db0u, 0x4959u, 0x47d0u, 0x8034b1ce84f41a4duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x219a9db0u, 0x4959u, 0x47d0u, 0x8034b1ce84f41a4duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageTargetImpl).CreateXpsOMPackageWriter(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIXpsOMPackageWriter_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIXpsOMPackageWriter_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIXpsOMPackageWriter_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPackageWriter_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXpsOMPackageWriter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMPackageWriter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun StartNewDocument(documentPartName: CPointer<*>?, documentPrintTicket: CPointer<*>?, documentStructure: CPointer<*>?, signatureBlockResources: CPointer<*>?, restrictedFonts: CPointer<*>?): Int = checkHresult(abiIXpsOMPackageWriter_3(ptr, documentPartName, documentPrintTicket, documentStructure, signatureBlockResources, restrictedFonts))
    fun StartNewDocument(documentPartName: CValuesRef<*>?, documentPrintTicket: CValuesRef<*>?, documentStructure: CValuesRef<*>?, signatureBlockResources: CValuesRef<*>?, restrictedFonts: CValuesRef<*>?): Int = memScoped { StartNewDocument(documentPartName?.getPointer(this), documentPrintTicket?.getPointer(this), documentStructure?.getPointer(this), signatureBlockResources?.getPointer(this), restrictedFonts?.getPointer(this)) }
    fun AddPage(page: CPointer<*>?, advisoryPageDimensions: CPointer<*>?, discardableResourceParts: CPointer<*>?, storyFragments: CPointer<*>?, pagePrintTicket: CPointer<*>?, pageThumbnail: CPointer<*>?): Int = checkHresult(abiIXpsOMPackageWriter_4(ptr, page, advisoryPageDimensions, discardableResourceParts, storyFragments, pagePrintTicket, pageThumbnail))
    fun AddPage(page: CValuesRef<*>?, advisoryPageDimensions: CValuesRef<*>?, discardableResourceParts: CValuesRef<*>?, storyFragments: CValuesRef<*>?, pagePrintTicket: CValuesRef<*>?, pageThumbnail: CValuesRef<*>?): Int = memScoped { AddPage(page?.getPointer(this), advisoryPageDimensions?.getPointer(this), discardableResourceParts?.getPointer(this), storyFragments?.getPointer(this), pagePrintTicket?.getPointer(this), pageThumbnail?.getPointer(this)) }
    fun AddResource(resource: CPointer<*>?): Int = checkHresult(abiIXpsOMPackageWriter_5(ptr, resource))
    fun AddResource(resource: CValuesRef<*>?): Int = memScoped { AddResource(resource?.getPointer(this)) }
    fun Close(): Int = checkHresult(abiIXpsOMPackageWriter_6(ptr))
    fun IsClosed(isClosed: CPointer<*>?): Int = checkHresult(abiIXpsOMPackageWriter_7(ptr, isClosed))
    fun IsClosed(isClosed: CValuesRef<*>?): Int = memScoped { IsClosed(isClosed?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e2aa182u, 0xa443u, 0x42c6u, 0xb41b4f8e9de73ff9uL)
    }
}

interface IXpsOMPackageWriterImpl {
    fun StartNewDocument(documentPartName: COpaquePointer?, documentPrintTicket: COpaquePointer?, documentStructure: COpaquePointer?, signatureBlockResources: COpaquePointer?, restrictedFonts: COpaquePointer?): Int
    fun AddPage(page: COpaquePointer?, advisoryPageDimensions: COpaquePointer?, discardableResourceParts: COpaquePointer?, storyFragments: COpaquePointer?, pagePrintTicket: COpaquePointer?, pageThumbnail: COpaquePointer?): Int
    fun AddResource(resource: COpaquePointer?): Int
    fun Close(): Int
    fun IsClosed(isClosed: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e2aa182u, 0xa443u, 0x42c6u, 0xb41b4f8e9de73ff9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4e2aa182u, 0xa443u, 0x42c6u, 0xb41b4f8e9de73ff9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriterImpl).StartNewDocument(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriterImpl).AddPage(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriterImpl).AddResource(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriterImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriterImpl).IsClosed(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMPackageWriter3D_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMPackageWriter3D_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMPackageWriter3D(ptr: COpaquePointer) : IXpsOMPackageWriter(ptr) {
    fun AddModelTexture(texturePartName: CPointer<*>?, textureData: CPointer<*>?): Int = checkHresult(abiIXpsOMPackageWriter3D_8(ptr, texturePartName, textureData))
    fun AddModelTexture(texturePartName: CValuesRef<*>?, textureData: CValuesRef<*>?): Int = memScoped { AddModelTexture(texturePartName?.getPointer(this), textureData?.getPointer(this)) }
    fun SetModelPrintTicket(printTicketPartName: CPointer<*>?, printTicketData: CPointer<*>?): Int = checkHresult(abiIXpsOMPackageWriter3D_9(ptr, printTicketPartName, printTicketData))
    fun SetModelPrintTicket(printTicketPartName: CValuesRef<*>?, printTicketData: CValuesRef<*>?): Int = memScoped { SetModelPrintTicket(printTicketPartName?.getPointer(this), printTicketData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8a45033u, 0x640eu, 0x43fau, 0x9bdffddeaa31c6a0uL)
    }
}

interface IXpsOMPackageWriter3DImpl : IXpsOMPackageWriterImpl {
    fun AddModelTexture(texturePartName: COpaquePointer?, textureData: COpaquePointer?): Int
    fun SetModelPrintTicket(printTicketPartName: COpaquePointer?, printTicketData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8a45033u, 0x640eu, 0x43fau, 0x9bdffddeaa31c6a0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe8a45033u, 0x640eu, 0x43fau, 0x9bdffddeaa31c6a0uL), guidOf(0x4e2aa182u, 0xa443u, 0x42c6u, 0xb41b4f8e9de73ff9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriter3DImpl).StartNewDocument(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriter3DImpl).AddPage(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriter3DImpl).AddResource(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriter3DImpl).Close() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriter3DImpl).IsClosed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriter3DImpl).AddModelTexture(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPackageWriter3DImpl).SetModelPrintTicket(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMPage_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_18(self: COpaquePointer?, a0: Int): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMPage_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage_24(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIXpsOMPage_25(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXpsOMPage_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMPage(ptr: COpaquePointer) : IXpsOMPart(ptr) {
    fun GetOwner(pageReference: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_5(ptr, pageReference))
    fun GetOwner(pageReference: CValuesRef<*>?): Int = memScoped { GetOwner(pageReference?.getPointer(this)) }
    fun GetVisuals(visuals: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_6(ptr, visuals))
    fun GetVisuals(visuals: CValuesRef<*>?): Int = memScoped { GetVisuals(visuals?.getPointer(this)) }
    fun GetPageDimensions(pageDimensions: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_7(ptr, pageDimensions))
    fun GetPageDimensions(pageDimensions: CValuesRef<*>?): Int = memScoped { GetPageDimensions(pageDimensions?.getPointer(this)) }
    fun SetPageDimensions(pageDimensions: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_8(ptr, pageDimensions))
    fun SetPageDimensions(pageDimensions: CValuesRef<*>?): Int = memScoped { SetPageDimensions(pageDimensions?.getPointer(this)) }
    fun GetContentBox(contentBox: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_9(ptr, contentBox))
    fun GetContentBox(contentBox: CValuesRef<*>?): Int = memScoped { GetContentBox(contentBox?.getPointer(this)) }
    fun SetContentBox(contentBox: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_10(ptr, contentBox))
    fun SetContentBox(contentBox: CValuesRef<*>?): Int = memScoped { SetContentBox(contentBox?.getPointer(this)) }
    fun GetBleedBox(bleedBox: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_11(ptr, bleedBox))
    fun GetBleedBox(bleedBox: CValuesRef<*>?): Int = memScoped { GetBleedBox(bleedBox?.getPointer(this)) }
    fun SetBleedBox(bleedBox: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_12(ptr, bleedBox))
    fun SetBleedBox(bleedBox: CValuesRef<*>?): Int = memScoped { SetBleedBox(bleedBox?.getPointer(this)) }
    fun GetLanguage(language: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_13(ptr, language))
    fun GetLanguage(language: CValuesRef<*>?): Int = memScoped { GetLanguage(language?.getPointer(this)) }
    fun SetLanguage(language: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_14(ptr, language))
    fun SetLanguage(language: CValuesRef<*>?): Int = memScoped { SetLanguage(language?.getPointer(this)) }
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_15(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun SetName(name: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_16(ptr, name))
    fun SetName(name: CValuesRef<*>?): Int = memScoped { SetName(name?.getPointer(this)) }
    fun GetIsHyperlinkTarget(isHyperlinkTarget: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_17(ptr, isHyperlinkTarget))
    fun GetIsHyperlinkTarget(isHyperlinkTarget: CValuesRef<*>?): Int = memScoped { GetIsHyperlinkTarget(isHyperlinkTarget?.getPointer(this)) }
    fun SetIsHyperlinkTarget(isHyperlinkTarget: Int): Int = checkHresult(abiIXpsOMPage_18(ptr, isHyperlinkTarget))
    fun GetDictionary(resourceDictionary: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_19(ptr, resourceDictionary))
    fun GetDictionary(resourceDictionary: CValuesRef<*>?): Int = memScoped { GetDictionary(resourceDictionary?.getPointer(this)) }
    fun GetDictionaryLocal(resourceDictionary: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_20(ptr, resourceDictionary))
    fun GetDictionaryLocal(resourceDictionary: CValuesRef<*>?): Int = memScoped { GetDictionaryLocal(resourceDictionary?.getPointer(this)) }
    fun SetDictionaryLocal(resourceDictionary: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_21(ptr, resourceDictionary))
    fun SetDictionaryLocal(resourceDictionary: CValuesRef<*>?): Int = memScoped { SetDictionaryLocal(resourceDictionary?.getPointer(this)) }
    fun GetDictionaryResource(remoteDictionaryResource: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_22(ptr, remoteDictionaryResource))
    fun GetDictionaryResource(remoteDictionaryResource: CValuesRef<*>?): Int = memScoped { GetDictionaryResource(remoteDictionaryResource?.getPointer(this)) }
    fun SetDictionaryResource(remoteDictionaryResource: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_23(ptr, remoteDictionaryResource))
    fun SetDictionaryResource(remoteDictionaryResource: CValuesRef<*>?): Int = memScoped { SetDictionaryResource(remoteDictionaryResource?.getPointer(this)) }
    fun Write(stream: CPointer<*>?, optimizeMarkupSize: Int): Int = checkHresult(abiIXpsOMPage_24(ptr, stream, optimizeMarkupSize))
    fun Write(stream: CValuesRef<*>?, optimizeMarkupSize: Int): Int = memScoped { Write(stream?.getPointer(this), optimizeMarkupSize) }
    fun GenerateUnusedLookupKey(type: Int, key: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_25(ptr, type, key))
    fun GenerateUnusedLookupKey(type: Int, key: CValuesRef<*>?): Int = memScoped { GenerateUnusedLookupKey(type, key?.getPointer(this)) }
    fun Clone(page: CPointer<*>?): Int = checkHresult(abiIXpsOMPage_26(ptr, page))
    fun Clone(page: CValuesRef<*>?): Int = memScoped { Clone(page?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3e18888u, 0xf120u, 0x4feeu, 0x8c6835296eae91d4uL)
    }
}

interface IXpsOMPageImpl : IXpsOMPartImpl {
    fun GetOwner(pageReference: COpaquePointer?): Int
    fun GetVisuals(visuals: COpaquePointer?): Int
    fun GetPageDimensions(pageDimensions: COpaquePointer?): Int
    fun SetPageDimensions(pageDimensions: COpaquePointer?): Int
    fun GetContentBox(contentBox: COpaquePointer?): Int
    fun SetContentBox(contentBox: COpaquePointer?): Int
    fun GetBleedBox(bleedBox: COpaquePointer?): Int
    fun SetBleedBox(bleedBox: COpaquePointer?): Int
    fun GetLanguage(language: COpaquePointer?): Int
    fun SetLanguage(language: COpaquePointer?): Int
    fun GetName(name: COpaquePointer?): Int
    fun SetName(name: COpaquePointer?): Int
    fun GetIsHyperlinkTarget(isHyperlinkTarget: COpaquePointer?): Int
    fun SetIsHyperlinkTarget(isHyperlinkTarget: Int): Int
    fun GetDictionary(resourceDictionary: COpaquePointer?): Int
    fun GetDictionaryLocal(resourceDictionary: COpaquePointer?): Int
    fun SetDictionaryLocal(resourceDictionary: COpaquePointer?): Int
    fun GetDictionaryResource(remoteDictionaryResource: COpaquePointer?): Int
    fun SetDictionaryResource(remoteDictionaryResource: COpaquePointer?): Int
    fun Write(stream: COpaquePointer?, optimizeMarkupSize: Int): Int
    fun GenerateUnusedLookupKey(type: Int, key: COpaquePointer?): Int
    fun Clone(page: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3e18888u, 0xf120u, 0x4feeu, 0x8c6835296eae91d4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3e18888u, 0xf120u, 0x4feeu, 0x8c6835296eae91d4uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetVisuals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetPageDimensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).SetPageDimensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetContentBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).SetContentBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetBleedBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).SetBleedBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).SetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMPageImpl).SetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetDictionary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetDictionaryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).SetDictionaryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GetDictionaryResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).SetDictionaryResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXpsOMPageImpl).Write(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).GenerateUnusedLookupKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMPage1_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPage1_28(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

open class IXpsOMPage1(ptr: COpaquePointer) : IXpsOMPage(ptr) {
    fun GetDocumentType(documentType: CPointer<*>?): Int = checkHresult(abiIXpsOMPage1_27(ptr, documentType))
    fun GetDocumentType(documentType: CValuesRef<*>?): Int = memScoped { GetDocumentType(documentType?.getPointer(this)) }
    fun Write1(stream: CPointer<*>?, optimizeMarkupSize: Int, documentType: Int): Int = checkHresult(abiIXpsOMPage1_28(ptr, stream, optimizeMarkupSize, documentType))
    fun Write1(stream: CValuesRef<*>?, optimizeMarkupSize: Int, documentType: Int): Int = memScoped { Write1(stream?.getPointer(this), optimizeMarkupSize, documentType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x305b60efu, 0x6892u, 0x4ddau, 0x9cbb3aa65974508auL)
    }
}

interface IXpsOMPage1Impl : IXpsOMPageImpl {
    fun GetDocumentType(documentType: COpaquePointer?): Int
    fun Write1(stream: COpaquePointer?, optimizeMarkupSize: Int, documentType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x305b60efu, 0x6892u, 0x4ddau, 0x9cbb3aa65974508auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x305b60efu, 0x6892u, 0x4ddau, 0x9cbb3aa65974508auL), guidOf(0xd3e18888u, 0xf120u, 0x4feeu, 0x8c6835296eae91d4uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetVisuals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetPageDimensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).SetPageDimensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetContentBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).SetContentBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetBleedBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).SetBleedBox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).SetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMPage1Impl).SetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetDictionary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetDictionaryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).SetDictionaryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetDictionaryResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).SetDictionaryResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXpsOMPage1Impl).Write(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GenerateUnusedLookupKey(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).Clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPage1Impl).GetDocumentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IXpsOMPage1Impl).Write1(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIXpsOMPageReference_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXpsOMPageReference_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReference_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMPageReference(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOwner(document: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_3(ptr, document))
    fun GetOwner(document: CValuesRef<*>?): Int = memScoped { GetOwner(document?.getPointer(this)) }
    fun GetPage(page: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_4(ptr, page))
    fun GetPage(page: CValuesRef<*>?): Int = memScoped { GetPage(page?.getPointer(this)) }
    fun SetPage(page: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_5(ptr, page))
    fun SetPage(page: CValuesRef<*>?): Int = memScoped { SetPage(page?.getPointer(this)) }
    fun DiscardPage(): Int = checkHresult(abiIXpsOMPageReference_6(ptr))
    fun IsPageLoaded(isPageLoaded: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_7(ptr, isPageLoaded))
    fun IsPageLoaded(isPageLoaded: CValuesRef<*>?): Int = memScoped { IsPageLoaded(isPageLoaded?.getPointer(this)) }
    fun GetAdvisoryPageDimensions(pageDimensions: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_8(ptr, pageDimensions))
    fun GetAdvisoryPageDimensions(pageDimensions: CValuesRef<*>?): Int = memScoped { GetAdvisoryPageDimensions(pageDimensions?.getPointer(this)) }
    fun SetAdvisoryPageDimensions(pageDimensions: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_9(ptr, pageDimensions))
    fun SetAdvisoryPageDimensions(pageDimensions: CValuesRef<*>?): Int = memScoped { SetAdvisoryPageDimensions(pageDimensions?.getPointer(this)) }
    fun GetStoryFragmentsResource(storyFragmentsResource: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_10(ptr, storyFragmentsResource))
    fun GetStoryFragmentsResource(storyFragmentsResource: CValuesRef<*>?): Int = memScoped { GetStoryFragmentsResource(storyFragmentsResource?.getPointer(this)) }
    fun SetStoryFragmentsResource(storyFragmentsResource: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_11(ptr, storyFragmentsResource))
    fun SetStoryFragmentsResource(storyFragmentsResource: CValuesRef<*>?): Int = memScoped { SetStoryFragmentsResource(storyFragmentsResource?.getPointer(this)) }
    fun GetPrintTicketResource(printTicketResource: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_12(ptr, printTicketResource))
    fun GetPrintTicketResource(printTicketResource: CValuesRef<*>?): Int = memScoped { GetPrintTicketResource(printTicketResource?.getPointer(this)) }
    fun SetPrintTicketResource(printTicketResource: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_13(ptr, printTicketResource))
    fun SetPrintTicketResource(printTicketResource: CValuesRef<*>?): Int = memScoped { SetPrintTicketResource(printTicketResource?.getPointer(this)) }
    fun GetThumbnailResource(imageResource: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_14(ptr, imageResource))
    fun GetThumbnailResource(imageResource: CValuesRef<*>?): Int = memScoped { GetThumbnailResource(imageResource?.getPointer(this)) }
    fun SetThumbnailResource(imageResource: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_15(ptr, imageResource))
    fun SetThumbnailResource(imageResource: CValuesRef<*>?): Int = memScoped { SetThumbnailResource(imageResource?.getPointer(this)) }
    fun CollectLinkTargets(linkTargets: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_16(ptr, linkTargets))
    fun CollectLinkTargets(linkTargets: CValuesRef<*>?): Int = memScoped { CollectLinkTargets(linkTargets?.getPointer(this)) }
    fun CollectPartResources(partResources: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_17(ptr, partResources))
    fun CollectPartResources(partResources: CValuesRef<*>?): Int = memScoped { CollectPartResources(partResources?.getPointer(this)) }
    fun HasRestrictedFonts(restrictedFonts: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_18(ptr, restrictedFonts))
    fun HasRestrictedFonts(restrictedFonts: CValuesRef<*>?): Int = memScoped { HasRestrictedFonts(restrictedFonts?.getPointer(this)) }
    fun Clone(pageReference: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReference_19(ptr, pageReference))
    fun Clone(pageReference: CValuesRef<*>?): Int = memScoped { Clone(pageReference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed360180u, 0x6f92u, 0x4998u, 0x890d2f208531a0a0uL)
    }
}

interface IXpsOMPageReferenceImpl {
    fun GetOwner(document: COpaquePointer?): Int
    fun GetPage(page: COpaquePointer?): Int
    fun SetPage(page: COpaquePointer?): Int
    fun DiscardPage(): Int
    fun IsPageLoaded(isPageLoaded: COpaquePointer?): Int
    fun GetAdvisoryPageDimensions(pageDimensions: COpaquePointer?): Int
    fun SetAdvisoryPageDimensions(pageDimensions: COpaquePointer?): Int
    fun GetStoryFragmentsResource(storyFragmentsResource: COpaquePointer?): Int
    fun SetStoryFragmentsResource(storyFragmentsResource: COpaquePointer?): Int
    fun GetPrintTicketResource(printTicketResource: COpaquePointer?): Int
    fun SetPrintTicketResource(printTicketResource: COpaquePointer?): Int
    fun GetThumbnailResource(imageResource: COpaquePointer?): Int
    fun SetThumbnailResource(imageResource: COpaquePointer?): Int
    fun CollectLinkTargets(linkTargets: COpaquePointer?): Int
    fun CollectPartResources(partResources: COpaquePointer?): Int
    fun HasRestrictedFonts(restrictedFonts: COpaquePointer?): Int
    fun Clone(pageReference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed360180u, 0x6f92u, 0x4998u, 0x890d2f208531a0a0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xed360180u, 0x6f92u, 0x4998u, 0x890d2f208531a0a0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).GetPage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).SetPage(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).DiscardPage() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).IsPageLoaded(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).GetAdvisoryPageDimensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).SetAdvisoryPageDimensions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).GetStoryFragmentsResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).SetStoryFragmentsResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).GetPrintTicketResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).SetPrintTicketResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).GetThumbnailResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).SetThumbnailResource(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).CollectLinkTargets(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).CollectPartResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).HasRestrictedFonts(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMPageReferenceCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPageReferenceCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMPageReferenceCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMPageReferenceCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMPageReferenceCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMPageReferenceCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMPageReferenceCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReferenceCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, pageReference: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReferenceCollection_4(ptr, index, pageReference))
    fun GetAt(index: UInt, pageReference: CValuesRef<*>?): Int = memScoped { GetAt(index, pageReference?.getPointer(this)) }
    fun InsertAt(index: UInt, pageReference: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReferenceCollection_5(ptr, index, pageReference))
    fun InsertAt(index: UInt, pageReference: CValuesRef<*>?): Int = memScoped { InsertAt(index, pageReference?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMPageReferenceCollection_6(ptr, index))
    fun SetAt(index: UInt, pageReference: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReferenceCollection_7(ptr, index, pageReference))
    fun SetAt(index: UInt, pageReference: CValuesRef<*>?): Int = memScoped { SetAt(index, pageReference?.getPointer(this)) }
    fun Append(pageReference: CPointer<*>?): Int = checkHresult(abiIXpsOMPageReferenceCollection_8(ptr, pageReference))
    fun Append(pageReference: CValuesRef<*>?): Int = memScoped { Append(pageReference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca16ba4du, 0xe7b9u, 0x45c5u, 0x958bf98022473745uL)
    }
}

interface IXpsOMPageReferenceCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, pageReference: COpaquePointer?): Int
    fun InsertAt(index: UInt, pageReference: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, pageReference: COpaquePointer?): Int
    fun Append(pageReference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca16ba4du, 0xe7b9u, 0x45c5u, 0x958bf98022473745uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xca16ba4du, 0xe7b9u, 0x45c5u, 0x958bf98022473745uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMPageReferenceCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPageReferenceCollectionImpl).Append(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMPart_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPart_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMPart(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetPartName(partUri: CPointer<*>?): Int = checkHresult(abiIXpsOMPart_3(ptr, partUri))
    fun GetPartName(partUri: CValuesRef<*>?): Int = memScoped { GetPartName(partUri?.getPointer(this)) }
    fun SetPartName(partUri: CPointer<*>?): Int = checkHresult(abiIXpsOMPart_4(ptr, partUri))
    fun SetPartName(partUri: CValuesRef<*>?): Int = memScoped { SetPartName(partUri?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)
    }
}

interface IXpsOMPartImpl {
    fun GetPartName(partUri: COpaquePointer?): Int
    fun SetPartName(partUri: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPartImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPartImpl).SetPartName(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMPartResources_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPartResources_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPartResources_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPartResources_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMPartResources(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFontResources(fontResources: CPointer<*>?): Int = checkHresult(abiIXpsOMPartResources_3(ptr, fontResources))
    fun GetFontResources(fontResources: CValuesRef<*>?): Int = memScoped { GetFontResources(fontResources?.getPointer(this)) }
    fun GetImageResources(imageResources: CPointer<*>?): Int = checkHresult(abiIXpsOMPartResources_4(ptr, imageResources))
    fun GetImageResources(imageResources: CValuesRef<*>?): Int = memScoped { GetImageResources(imageResources?.getPointer(this)) }
    fun GetColorProfileResources(colorProfileResources: CPointer<*>?): Int = checkHresult(abiIXpsOMPartResources_5(ptr, colorProfileResources))
    fun GetColorProfileResources(colorProfileResources: CValuesRef<*>?): Int = memScoped { GetColorProfileResources(colorProfileResources?.getPointer(this)) }
    fun GetRemoteDictionaryResources(dictionaryResources: CPointer<*>?): Int = checkHresult(abiIXpsOMPartResources_6(ptr, dictionaryResources))
    fun GetRemoteDictionaryResources(dictionaryResources: CValuesRef<*>?): Int = memScoped { GetRemoteDictionaryResources(dictionaryResources?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4cf7729u, 0x4864u, 0x4275u, 0x99b3a8717163ecafuL)
    }
}

interface IXpsOMPartResourcesImpl {
    fun GetFontResources(fontResources: COpaquePointer?): Int
    fun GetImageResources(imageResources: COpaquePointer?): Int
    fun GetColorProfileResources(colorProfileResources: COpaquePointer?): Int
    fun GetRemoteDictionaryResources(dictionaryResources: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4cf7729u, 0x4864u, 0x4275u, 0x99b3a8717163ecafuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf4cf7729u, 0x4864u, 0x4275u, 0x99b3a8717163ecafuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPartResourcesImpl).GetFontResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPartResourcesImpl).GetImageResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPartResourcesImpl).GetColorProfileResources(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPartResourcesImpl).GetRemoteDictionaryResources(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMPartUriCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPartUriCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMPartUriCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMPartUriCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMPartUriCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMPartUriCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMPartUriCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMPartUriCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, partUri: CPointer<*>?): Int = checkHresult(abiIXpsOMPartUriCollection_4(ptr, index, partUri))
    fun GetAt(index: UInt, partUri: CValuesRef<*>?): Int = memScoped { GetAt(index, partUri?.getPointer(this)) }
    fun InsertAt(index: UInt, partUri: CPointer<*>?): Int = checkHresult(abiIXpsOMPartUriCollection_5(ptr, index, partUri))
    fun InsertAt(index: UInt, partUri: CValuesRef<*>?): Int = memScoped { InsertAt(index, partUri?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMPartUriCollection_6(ptr, index))
    fun SetAt(index: UInt, partUri: CPointer<*>?): Int = checkHresult(abiIXpsOMPartUriCollection_7(ptr, index, partUri))
    fun SetAt(index: UInt, partUri: CValuesRef<*>?): Int = memScoped { SetAt(index, partUri?.getPointer(this)) }
    fun Append(partUri: CPointer<*>?): Int = checkHresult(abiIXpsOMPartUriCollection_8(ptr, partUri))
    fun Append(partUri: CValuesRef<*>?): Int = memScoped { Append(partUri?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57c650d4u, 0x67cu, 0x4893u, 0x8c33f62a0633730fuL)
    }
}

interface IXpsOMPartUriCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, partUri: COpaquePointer?): Int
    fun InsertAt(index: UInt, partUri: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, partUri: COpaquePointer?): Int
    fun Append(partUri: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x57c650d4u, 0x67cu, 0x4893u, 0x8c33f62a0633730fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x57c650d4u, 0x67cu, 0x4893u, 0x8c33f62a0633730fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPartUriCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPartUriCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPartUriCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMPartUriCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPartUriCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPartUriCollectionImpl).Append(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMPath_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_40(self: COpaquePointer?, a0: Int): Int = method(self, 40).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMPath_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_48(self: COpaquePointer?, a0: Int): Int = method(self, 48).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMPath_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_50(self: COpaquePointer?, a0: Float): Int = method(self, 50).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMPath_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_52(self: COpaquePointer?, a0: Int): Int = method(self, 52).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMPath_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_54(self: COpaquePointer?, a0: Int): Int = method(self, 54).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMPath_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_56(self: COpaquePointer?, a0: Int): Int = method(self, 56).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMPath_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_58(self: COpaquePointer?, a0: Float): Int = method(self, 58).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMPath_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_60(self: COpaquePointer?, a0: Float): Int = method(self, 60).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMPath_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPath_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMPath(ptr: COpaquePointer) : IXpsOMVisual(ptr) {
    fun GetGeometry(geometry: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_30(ptr, geometry))
    fun GetGeometry(geometry: CValuesRef<*>?): Int = memScoped { GetGeometry(geometry?.getPointer(this)) }
    fun GetGeometryLocal(geometry: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_31(ptr, geometry))
    fun GetGeometryLocal(geometry: CValuesRef<*>?): Int = memScoped { GetGeometryLocal(geometry?.getPointer(this)) }
    fun SetGeometryLocal(geometry: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_32(ptr, geometry))
    fun SetGeometryLocal(geometry: CValuesRef<*>?): Int = memScoped { SetGeometryLocal(geometry?.getPointer(this)) }
    fun GetGeometryLookup(lookup: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_33(ptr, lookup))
    fun GetGeometryLookup(lookup: CValuesRef<*>?): Int = memScoped { GetGeometryLookup(lookup?.getPointer(this)) }
    fun SetGeometryLookup(lookup: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_34(ptr, lookup))
    fun SetGeometryLookup(lookup: CValuesRef<*>?): Int = memScoped { SetGeometryLookup(lookup?.getPointer(this)) }
    fun GetAccessibilityShortDescription(shortDescription: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_35(ptr, shortDescription))
    fun GetAccessibilityShortDescription(shortDescription: CValuesRef<*>?): Int = memScoped { GetAccessibilityShortDescription(shortDescription?.getPointer(this)) }
    fun SetAccessibilityShortDescription(shortDescription: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_36(ptr, shortDescription))
    fun SetAccessibilityShortDescription(shortDescription: CValuesRef<*>?): Int = memScoped { SetAccessibilityShortDescription(shortDescription?.getPointer(this)) }
    fun GetAccessibilityLongDescription(longDescription: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_37(ptr, longDescription))
    fun GetAccessibilityLongDescription(longDescription: CValuesRef<*>?): Int = memScoped { GetAccessibilityLongDescription(longDescription?.getPointer(this)) }
    fun SetAccessibilityLongDescription(longDescription: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_38(ptr, longDescription))
    fun SetAccessibilityLongDescription(longDescription: CValuesRef<*>?): Int = memScoped { SetAccessibilityLongDescription(longDescription?.getPointer(this)) }
    fun GetSnapsToPixels(snapsToPixels: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_39(ptr, snapsToPixels))
    fun GetSnapsToPixels(snapsToPixels: CValuesRef<*>?): Int = memScoped { GetSnapsToPixels(snapsToPixels?.getPointer(this)) }
    fun SetSnapsToPixels(snapsToPixels: Int): Int = checkHresult(abiIXpsOMPath_40(ptr, snapsToPixels))
    fun GetStrokeBrush(brush: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_41(ptr, brush))
    fun GetStrokeBrush(brush: CValuesRef<*>?): Int = memScoped { GetStrokeBrush(brush?.getPointer(this)) }
    fun GetStrokeBrushLocal(brush: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_42(ptr, brush))
    fun GetStrokeBrushLocal(brush: CValuesRef<*>?): Int = memScoped { GetStrokeBrushLocal(brush?.getPointer(this)) }
    fun SetStrokeBrushLocal(brush: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_43(ptr, brush))
    fun SetStrokeBrushLocal(brush: CValuesRef<*>?): Int = memScoped { SetStrokeBrushLocal(brush?.getPointer(this)) }
    fun GetStrokeBrushLookup(lookup: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_44(ptr, lookup))
    fun GetStrokeBrushLookup(lookup: CValuesRef<*>?): Int = memScoped { GetStrokeBrushLookup(lookup?.getPointer(this)) }
    fun SetStrokeBrushLookup(lookup: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_45(ptr, lookup))
    fun SetStrokeBrushLookup(lookup: CValuesRef<*>?): Int = memScoped { SetStrokeBrushLookup(lookup?.getPointer(this)) }
    fun GetStrokeDashes(strokeDashes: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_46(ptr, strokeDashes))
    fun GetStrokeDashes(strokeDashes: CValuesRef<*>?): Int = memScoped { GetStrokeDashes(strokeDashes?.getPointer(this)) }
    fun GetStrokeDashCap(strokeDashCap: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_47(ptr, strokeDashCap))
    fun GetStrokeDashCap(strokeDashCap: CValuesRef<*>?): Int = memScoped { GetStrokeDashCap(strokeDashCap?.getPointer(this)) }
    fun SetStrokeDashCap(strokeDashCap: Int): Int = checkHresult(abiIXpsOMPath_48(ptr, strokeDashCap))
    fun GetStrokeDashOffset(strokeDashOffset: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_49(ptr, strokeDashOffset))
    fun GetStrokeDashOffset(strokeDashOffset: CValuesRef<*>?): Int = memScoped { GetStrokeDashOffset(strokeDashOffset?.getPointer(this)) }
    fun SetStrokeDashOffset(strokeDashOffset: Float): Int = checkHresult(abiIXpsOMPath_50(ptr, strokeDashOffset))
    fun GetStrokeStartLineCap(strokeStartLineCap: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_51(ptr, strokeStartLineCap))
    fun GetStrokeStartLineCap(strokeStartLineCap: CValuesRef<*>?): Int = memScoped { GetStrokeStartLineCap(strokeStartLineCap?.getPointer(this)) }
    fun SetStrokeStartLineCap(strokeStartLineCap: Int): Int = checkHresult(abiIXpsOMPath_52(ptr, strokeStartLineCap))
    fun GetStrokeEndLineCap(strokeEndLineCap: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_53(ptr, strokeEndLineCap))
    fun GetStrokeEndLineCap(strokeEndLineCap: CValuesRef<*>?): Int = memScoped { GetStrokeEndLineCap(strokeEndLineCap?.getPointer(this)) }
    fun SetStrokeEndLineCap(strokeEndLineCap: Int): Int = checkHresult(abiIXpsOMPath_54(ptr, strokeEndLineCap))
    fun GetStrokeLineJoin(strokeLineJoin: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_55(ptr, strokeLineJoin))
    fun GetStrokeLineJoin(strokeLineJoin: CValuesRef<*>?): Int = memScoped { GetStrokeLineJoin(strokeLineJoin?.getPointer(this)) }
    fun SetStrokeLineJoin(strokeLineJoin: Int): Int = checkHresult(abiIXpsOMPath_56(ptr, strokeLineJoin))
    fun GetStrokeMiterLimit(strokeMiterLimit: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_57(ptr, strokeMiterLimit))
    fun GetStrokeMiterLimit(strokeMiterLimit: CValuesRef<*>?): Int = memScoped { GetStrokeMiterLimit(strokeMiterLimit?.getPointer(this)) }
    fun SetStrokeMiterLimit(strokeMiterLimit: Float): Int = checkHresult(abiIXpsOMPath_58(ptr, strokeMiterLimit))
    fun GetStrokeThickness(strokeThickness: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_59(ptr, strokeThickness))
    fun GetStrokeThickness(strokeThickness: CValuesRef<*>?): Int = memScoped { GetStrokeThickness(strokeThickness?.getPointer(this)) }
    fun SetStrokeThickness(strokeThickness: Float): Int = checkHresult(abiIXpsOMPath_60(ptr, strokeThickness))
    fun GetFillBrush(brush: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_61(ptr, brush))
    fun GetFillBrush(brush: CValuesRef<*>?): Int = memScoped { GetFillBrush(brush?.getPointer(this)) }
    fun GetFillBrushLocal(brush: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_62(ptr, brush))
    fun GetFillBrushLocal(brush: CValuesRef<*>?): Int = memScoped { GetFillBrushLocal(brush?.getPointer(this)) }
    fun SetFillBrushLocal(brush: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_63(ptr, brush))
    fun SetFillBrushLocal(brush: CValuesRef<*>?): Int = memScoped { SetFillBrushLocal(brush?.getPointer(this)) }
    fun GetFillBrushLookup(lookup: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_64(ptr, lookup))
    fun GetFillBrushLookup(lookup: CValuesRef<*>?): Int = memScoped { GetFillBrushLookup(lookup?.getPointer(this)) }
    fun SetFillBrushLookup(lookup: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_65(ptr, lookup))
    fun SetFillBrushLookup(lookup: CValuesRef<*>?): Int = memScoped { SetFillBrushLookup(lookup?.getPointer(this)) }
    fun Clone(path: CPointer<*>?): Int = checkHresult(abiIXpsOMPath_66(ptr, path))
    fun Clone(path: CValuesRef<*>?): Int = memScoped { Clone(path?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37d38bb6u, 0x3ee9u, 0x4110u, 0x931214b194163337uL)
    }
}

interface IXpsOMPathImpl : IXpsOMVisualImpl {
    fun GetGeometry(geometry: COpaquePointer?): Int
    fun GetGeometryLocal(geometry: COpaquePointer?): Int
    fun SetGeometryLocal(geometry: COpaquePointer?): Int
    fun GetGeometryLookup(lookup: COpaquePointer?): Int
    fun SetGeometryLookup(lookup: COpaquePointer?): Int
    fun GetAccessibilityShortDescription(shortDescription: COpaquePointer?): Int
    fun SetAccessibilityShortDescription(shortDescription: COpaquePointer?): Int
    fun GetAccessibilityLongDescription(longDescription: COpaquePointer?): Int
    fun SetAccessibilityLongDescription(longDescription: COpaquePointer?): Int
    fun GetSnapsToPixels(snapsToPixels: COpaquePointer?): Int
    fun SetSnapsToPixels(snapsToPixels: Int): Int
    fun GetStrokeBrush(brush: COpaquePointer?): Int
    fun GetStrokeBrushLocal(brush: COpaquePointer?): Int
    fun SetStrokeBrushLocal(brush: COpaquePointer?): Int
    fun GetStrokeBrushLookup(lookup: COpaquePointer?): Int
    fun SetStrokeBrushLookup(lookup: COpaquePointer?): Int
    fun GetStrokeDashes(strokeDashes: COpaquePointer?): Int
    fun GetStrokeDashCap(strokeDashCap: COpaquePointer?): Int
    fun SetStrokeDashCap(strokeDashCap: Int): Int
    fun GetStrokeDashOffset(strokeDashOffset: COpaquePointer?): Int
    fun SetStrokeDashOffset(strokeDashOffset: Float): Int
    fun GetStrokeStartLineCap(strokeStartLineCap: COpaquePointer?): Int
    fun SetStrokeStartLineCap(strokeStartLineCap: Int): Int
    fun GetStrokeEndLineCap(strokeEndLineCap: COpaquePointer?): Int
    fun SetStrokeEndLineCap(strokeEndLineCap: Int): Int
    fun GetStrokeLineJoin(strokeLineJoin: COpaquePointer?): Int
    fun SetStrokeLineJoin(strokeLineJoin: Int): Int
    fun GetStrokeMiterLimit(strokeMiterLimit: COpaquePointer?): Int
    fun SetStrokeMiterLimit(strokeMiterLimit: Float): Int
    fun GetStrokeThickness(strokeThickness: COpaquePointer?): Int
    fun SetStrokeThickness(strokeThickness: Float): Int
    fun GetFillBrush(brush: COpaquePointer?): Int
    fun GetFillBrushLocal(brush: COpaquePointer?): Int
    fun SetFillBrushLocal(brush: COpaquePointer?): Int
    fun GetFillBrushLookup(lookup: COpaquePointer?): Int
    fun SetFillBrushLookup(lookup: COpaquePointer?): Int
    fun Clone(path: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37d38bb6u, 0x3ee9u, 0x4110u, 0x931214b194163337uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x37d38bb6u, 0x3ee9u, 0x4110u, 0x931214b194163337uL), guidOf(0xbc3e7333u, 0xfb0bu, 0x4af3u, 0xa8190b4eaad0d2fduL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetClipGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetClipGeometryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetClipGeometryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetClipGeometryLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetClipGeometryLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMPathImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetOpacityMaskBrush(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetOpacityMaskBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetOpacityMaskBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetOpacityMaskBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetOpacityMaskBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMPathImpl).SetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetHyperlinkNavigateUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetHyperlinkNavigateUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetGeometryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetGeometryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetGeometryLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetGeometryLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetAccessibilityShortDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetAccessibilityShortDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetAccessibilityLongDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetAccessibilityLongDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetSnapsToPixels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMPathImpl).SetSnapsToPixels(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeBrush(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetStrokeBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetStrokeBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeDashes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeDashCap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMPathImpl).SetStrokeDashCap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeDashOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMPathImpl).SetStrokeDashOffset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeStartLineCap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMPathImpl).SetStrokeStartLineCap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeEndLineCap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMPathImpl).SetStrokeEndLineCap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeLineJoin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMPathImpl).SetStrokeLineJoin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeMiterLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMPathImpl).SetStrokeMiterLimit(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetStrokeThickness(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMPathImpl).SetStrokeThickness(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetFillBrush(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetFillBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetFillBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).GetFillBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).SetFillBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPathImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMPrintTicketResource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMPrintTicketResource_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMPrintTicketResource(ptr: COpaquePointer) : IXpsOMResource(ptr) {
    fun GetStream(stream: CPointer<*>?): Int = checkHresult(abiIXpsOMPrintTicketResource_5(ptr, stream))
    fun GetStream(stream: CValuesRef<*>?): Int = memScoped { GetStream(stream?.getPointer(this)) }
    fun SetContent(sourceStream: CPointer<*>?, partName: CPointer<*>?): Int = checkHresult(abiIXpsOMPrintTicketResource_6(ptr, sourceStream, partName))
    fun SetContent(sourceStream: CValuesRef<*>?, partName: CValuesRef<*>?): Int = memScoped { SetContent(sourceStream?.getPointer(this), partName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7ff32d2u, 0x34aau, 0x499bu, 0xbbe99cd4ee6c59f7uL)
    }
}

interface IXpsOMPrintTicketResourceImpl : IXpsOMResourceImpl {
    fun GetStream(stream: COpaquePointer?): Int
    fun SetContent(sourceStream: COpaquePointer?, partName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe7ff32d2u, 0x34aau, 0x499bu, 0xbbe99cd4ee6c59f7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe7ff32d2u, 0x34aau, 0x499bu, 0xbbe99cd4ee6c59f7uL), guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPrintTicketResourceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPrintTicketResourceImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMPrintTicketResourceImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMPrintTicketResourceImpl).SetContent(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMRadialGradientBrush_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMRadialGradientBrush_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMRadialGradientBrush_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMRadialGradientBrush_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMRadialGradientBrush_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMRadialGradientBrush_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMRadialGradientBrush_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMRadialGradientBrush(ptr: COpaquePointer) : IXpsOMGradientBrush(ptr) {
    fun GetCenter(center: CPointer<*>?): Int = checkHresult(abiIXpsOMRadialGradientBrush_17(ptr, center))
    fun GetCenter(center: CValuesRef<*>?): Int = memScoped { GetCenter(center?.getPointer(this)) }
    fun SetCenter(center: CPointer<*>?): Int = checkHresult(abiIXpsOMRadialGradientBrush_18(ptr, center))
    fun SetCenter(center: CValuesRef<*>?): Int = memScoped { SetCenter(center?.getPointer(this)) }
    fun GetRadiiSizes(radiiSizes: CPointer<*>?): Int = checkHresult(abiIXpsOMRadialGradientBrush_19(ptr, radiiSizes))
    fun GetRadiiSizes(radiiSizes: CValuesRef<*>?): Int = memScoped { GetRadiiSizes(radiiSizes?.getPointer(this)) }
    fun SetRadiiSizes(radiiSizes: CPointer<*>?): Int = checkHresult(abiIXpsOMRadialGradientBrush_20(ptr, radiiSizes))
    fun SetRadiiSizes(radiiSizes: CValuesRef<*>?): Int = memScoped { SetRadiiSizes(radiiSizes?.getPointer(this)) }
    fun GetGradientOrigin(origin: CPointer<*>?): Int = checkHresult(abiIXpsOMRadialGradientBrush_21(ptr, origin))
    fun GetGradientOrigin(origin: CValuesRef<*>?): Int = memScoped { GetGradientOrigin(origin?.getPointer(this)) }
    fun SetGradientOrigin(origin: CPointer<*>?): Int = checkHresult(abiIXpsOMRadialGradientBrush_22(ptr, origin))
    fun SetGradientOrigin(origin: CValuesRef<*>?): Int = memScoped { SetGradientOrigin(origin?.getPointer(this)) }
    fun Clone(radialGradientBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMRadialGradientBrush_23(ptr, radialGradientBrush))
    fun Clone(radialGradientBrush: CValuesRef<*>?): Int = memScoped { Clone(radialGradientBrush?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75f207e5u, 0x8bfu, 0x413cu, 0x96b1b82b4064176buL)
    }
}

interface IXpsOMRadialGradientBrushImpl : IXpsOMGradientBrushImpl {
    fun GetCenter(center: COpaquePointer?): Int
    fun SetCenter(center: COpaquePointer?): Int
    fun GetRadiiSizes(radiiSizes: COpaquePointer?): Int
    fun SetRadiiSizes(radiiSizes: COpaquePointer?): Int
    fun GetGradientOrigin(origin: COpaquePointer?): Int
    fun SetGradientOrigin(origin: COpaquePointer?): Int
    fun Clone(radialGradientBrush: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75f207e5u, 0x8bfu, 0x413cu, 0x96b1b82b4064176buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x75f207e5u, 0x8bfu, 0x413cu, 0x96b1b82b4064176buL), guidOf(0xedb59622u, 0x61a2u, 0x42c3u, 0xbaceacf2286c06bfuL), guidOf(0x56a3f80cu, 0xea4cu, 0x4187u, 0xa57ba2a473b2b42buL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetGradientStops(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetSpreadMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).SetSpreadMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetColorInterpolationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).SetColorInterpolationMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetCenter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).SetCenter(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetRadiiSizes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).SetRadiiSizes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).GetGradientOrigin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).SetGradientOrigin(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRadialGradientBrushImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMRemoteDictionaryResource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMRemoteDictionaryResource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMRemoteDictionaryResource(ptr: COpaquePointer) : IXpsOMResource(ptr) {
    fun GetDictionary(dictionary: CPointer<*>?): Int = checkHresult(abiIXpsOMRemoteDictionaryResource_5(ptr, dictionary))
    fun GetDictionary(dictionary: CValuesRef<*>?): Int = memScoped { GetDictionary(dictionary?.getPointer(this)) }
    fun SetDictionary(dictionary: CPointer<*>?): Int = checkHresult(abiIXpsOMRemoteDictionaryResource_6(ptr, dictionary))
    fun SetDictionary(dictionary: CValuesRef<*>?): Int = memScoped { SetDictionary(dictionary?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9bd7cd4u, 0xe16au, 0x4bf8u, 0x8c84c950af7a3061uL)
    }
}

interface IXpsOMRemoteDictionaryResourceImpl : IXpsOMResourceImpl {
    fun GetDictionary(dictionary: COpaquePointer?): Int
    fun SetDictionary(dictionary: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9bd7cd4u, 0xe16au, 0x4bf8u, 0x8c84c950af7a3061uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc9bd7cd4u, 0xe16au, 0x4bf8u, 0x8c84c950af7a3061uL), guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceImpl).GetDictionary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceImpl).SetDictionary(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMRemoteDictionaryResource1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMRemoteDictionaryResource1_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IXpsOMRemoteDictionaryResource1(ptr: COpaquePointer) : IXpsOMRemoteDictionaryResource(ptr) {
    fun GetDocumentType(documentType: CPointer<*>?): Int = checkHresult(abiIXpsOMRemoteDictionaryResource1_7(ptr, documentType))
    fun GetDocumentType(documentType: CValuesRef<*>?): Int = memScoped { GetDocumentType(documentType?.getPointer(this)) }
    fun Write1(stream: CPointer<*>?, documentType: Int): Int = checkHresult(abiIXpsOMRemoteDictionaryResource1_8(ptr, stream, documentType))
    fun Write1(stream: CValuesRef<*>?, documentType: Int): Int = memScoped { Write1(stream?.getPointer(this), documentType) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf8fc1d4u, 0x9d46u, 0x4141u, 0xba5f94bb9250d041uL)
    }
}

interface IXpsOMRemoteDictionaryResource1Impl : IXpsOMRemoteDictionaryResourceImpl {
    fun GetDocumentType(documentType: COpaquePointer?): Int
    fun Write1(stream: COpaquePointer?, documentType: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbf8fc1d4u, 0x9d46u, 0x4141u, 0xba5f94bb9250d041uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbf8fc1d4u, 0x9d46u, 0x4141u, 0xba5f94bb9250d041uL), guidOf(0xc9bd7cd4u, 0xe16au, 0x4bf8u, 0x8c84c950af7a3061uL), guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResource1Impl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResource1Impl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResource1Impl).GetDictionary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResource1Impl).SetDictionary(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResource1Impl).GetDocumentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXpsOMRemoteDictionaryResource1Impl).Write1(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMRemoteDictionaryResourceCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMRemoteDictionaryResourceCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMRemoteDictionaryResourceCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMRemoteDictionaryResourceCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMRemoteDictionaryResourceCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMRemoteDictionaryResourceCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMRemoteDictionaryResourceCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMRemoteDictionaryResourceCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMRemoteDictionaryResourceCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMRemoteDictionaryResourceCollection_4(ptr, index, `object`))
    fun GetAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { GetAt(index, `object`?.getPointer(this)) }
    fun InsertAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMRemoteDictionaryResourceCollection_5(ptr, index, `object`))
    fun InsertAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { InsertAt(index, `object`?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMRemoteDictionaryResourceCollection_6(ptr, index))
    fun SetAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMRemoteDictionaryResourceCollection_7(ptr, index, `object`))
    fun SetAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { SetAt(index, `object`?.getPointer(this)) }
    fun Append(`object`: CPointer<*>?): Int = checkHresult(abiIXpsOMRemoteDictionaryResourceCollection_8(ptr, `object`))
    fun Append(`object`: CValuesRef<*>?): Int = memScoped { Append(`object`?.getPointer(this)) }
    fun GetByPartName(partName: CPointer<*>?, remoteDictionaryResource: CPointer<*>?): Int = checkHresult(abiIXpsOMRemoteDictionaryResourceCollection_9(ptr, partName, remoteDictionaryResource))
    fun GetByPartName(partName: CValuesRef<*>?, remoteDictionaryResource: CValuesRef<*>?): Int = memScoped { GetByPartName(partName?.getPointer(this), remoteDictionaryResource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c38db61u, 0x7fecu, 0x464au, 0x87bd41e3bef018beuL)
    }
}

interface IXpsOMRemoteDictionaryResourceCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, `object`: COpaquePointer?): Int
    fun InsertAt(index: UInt, `object`: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, `object`: COpaquePointer?): Int
    fun Append(`object`: COpaquePointer?): Int
    fun GetByPartName(partName: COpaquePointer?, remoteDictionaryResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5c38db61u, 0x7fecu, 0x464au, 0x87bd41e3bef018beuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5c38db61u, 0x7fecu, 0x464au, 0x87bd41e3bef018beuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceCollectionImpl).Append(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMRemoteDictionaryResourceCollectionImpl).GetByPartName(a0, a1) } },
            ))
        }
    }
}

open class IXpsOMResource(ptr: COpaquePointer) : IXpsOMPart(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL)
    }
}

interface IXpsOMResourceImpl : IXpsOMPartImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMResourceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMResourceImpl).SetPartName(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMShareable_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMShareable_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMShareable(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOwner(owner: CPointer<*>?): Int = checkHresult(abiIXpsOMShareable_3(ptr, owner))
    fun GetOwner(owner: CValuesRef<*>?): Int = memScoped { GetOwner(owner?.getPointer(this)) }
    fun GetType(type: CPointer<*>?): Int = checkHresult(abiIXpsOMShareable_4(ptr, type))
    fun GetType(type: CValuesRef<*>?): Int = memScoped { GetType(type?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)
    }
}

interface IXpsOMShareableImpl {
    fun GetOwner(owner: COpaquePointer?): Int
    fun GetType(type: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMShareableImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMShareableImpl).GetType(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMSignatureBlockResource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMSignatureBlockResource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMSignatureBlockResource_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMSignatureBlockResource(ptr: COpaquePointer) : IXpsOMResource(ptr) {
    fun GetOwner(owner: CPointer<*>?): Int = checkHresult(abiIXpsOMSignatureBlockResource_5(ptr, owner))
    fun GetOwner(owner: CValuesRef<*>?): Int = memScoped { GetOwner(owner?.getPointer(this)) }
    fun GetStream(stream: CPointer<*>?): Int = checkHresult(abiIXpsOMSignatureBlockResource_6(ptr, stream))
    fun GetStream(stream: CValuesRef<*>?): Int = memScoped { GetStream(stream?.getPointer(this)) }
    fun SetContent(sourceStream: CPointer<*>?, partName: CPointer<*>?): Int = checkHresult(abiIXpsOMSignatureBlockResource_7(ptr, sourceStream, partName))
    fun SetContent(sourceStream: CValuesRef<*>?, partName: CValuesRef<*>?): Int = memScoped { SetContent(sourceStream?.getPointer(this), partName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4776ad35u, 0x2e04u, 0x4357u, 0x8743ebf6c171a905uL)
    }
}

interface IXpsOMSignatureBlockResourceImpl : IXpsOMResourceImpl {
    fun GetOwner(owner: COpaquePointer?): Int
    fun GetStream(stream: COpaquePointer?): Int
    fun SetContent(sourceStream: COpaquePointer?, partName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4776ad35u, 0x2e04u, 0x4357u, 0x8743ebf6c171a905uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4776ad35u, 0x2e04u, 0x4357u, 0x8743ebf6c171a905uL), guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceImpl).SetContent(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMSignatureBlockResourceCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMSignatureBlockResourceCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMSignatureBlockResourceCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMSignatureBlockResourceCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMSignatureBlockResourceCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMSignatureBlockResourceCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMSignatureBlockResourceCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMSignatureBlockResourceCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMSignatureBlockResourceCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, signatureBlockResource: CPointer<*>?): Int = checkHresult(abiIXpsOMSignatureBlockResourceCollection_4(ptr, index, signatureBlockResource))
    fun GetAt(index: UInt, signatureBlockResource: CValuesRef<*>?): Int = memScoped { GetAt(index, signatureBlockResource?.getPointer(this)) }
    fun InsertAt(index: UInt, signatureBlockResource: CPointer<*>?): Int = checkHresult(abiIXpsOMSignatureBlockResourceCollection_5(ptr, index, signatureBlockResource))
    fun InsertAt(index: UInt, signatureBlockResource: CValuesRef<*>?): Int = memScoped { InsertAt(index, signatureBlockResource?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMSignatureBlockResourceCollection_6(ptr, index))
    fun SetAt(index: UInt, signatureBlockResource: CPointer<*>?): Int = checkHresult(abiIXpsOMSignatureBlockResourceCollection_7(ptr, index, signatureBlockResource))
    fun SetAt(index: UInt, signatureBlockResource: CValuesRef<*>?): Int = memScoped { SetAt(index, signatureBlockResource?.getPointer(this)) }
    fun Append(signatureBlockResource: CPointer<*>?): Int = checkHresult(abiIXpsOMSignatureBlockResourceCollection_8(ptr, signatureBlockResource))
    fun Append(signatureBlockResource: CValuesRef<*>?): Int = memScoped { Append(signatureBlockResource?.getPointer(this)) }
    fun GetByPartName(partName: CPointer<*>?, signatureBlockResource: CPointer<*>?): Int = checkHresult(abiIXpsOMSignatureBlockResourceCollection_9(ptr, partName, signatureBlockResource))
    fun GetByPartName(partName: CValuesRef<*>?, signatureBlockResource: CValuesRef<*>?): Int = memScoped { GetByPartName(partName?.getPointer(this), signatureBlockResource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab8f5d8eu, 0x351bu, 0x4d33u, 0xaaedfa56f0022931uL)
    }
}

interface IXpsOMSignatureBlockResourceCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, signatureBlockResource: COpaquePointer?): Int
    fun InsertAt(index: UInt, signatureBlockResource: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, signatureBlockResource: COpaquePointer?): Int
    fun Append(signatureBlockResource: COpaquePointer?): Int
    fun GetByPartName(partName: COpaquePointer?, signatureBlockResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab8f5d8eu, 0x351bu, 0x4d33u, 0xaaedfa56f0022931uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xab8f5d8eu, 0x351bu, 0x4d33u, 0xaaedfa56f0022931uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMSignatureBlockResourceCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceCollectionImpl).Append(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMSignatureBlockResourceCollectionImpl).GetByPartName(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMSolidColorBrush_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMSolidColorBrush_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsOMSolidColorBrush_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMSolidColorBrush(ptr: COpaquePointer) : IXpsOMBrush(ptr) {
    fun GetColor(color: CPointer<*>?, colorProfile: CPointer<*>?): Int = checkHresult(abiIXpsOMSolidColorBrush_7(ptr, color, colorProfile))
    fun GetColor(color: CValuesRef<*>?, colorProfile: CValuesRef<*>?): Int = memScoped { GetColor(color?.getPointer(this), colorProfile?.getPointer(this)) }
    fun SetColor(color: CPointer<*>?, colorProfile: CPointer<*>?): Int = checkHresult(abiIXpsOMSolidColorBrush_8(ptr, color, colorProfile))
    fun SetColor(color: CValuesRef<*>?, colorProfile: CValuesRef<*>?): Int = memScoped { SetColor(color?.getPointer(this), colorProfile?.getPointer(this)) }
    fun Clone(solidColorBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMSolidColorBrush_9(ptr, solidColorBrush))
    fun Clone(solidColorBrush: CValuesRef<*>?): Int = memScoped { Clone(solidColorBrush?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa06f9f05u, 0x3be9u, 0x4763u, 0x98a8094fc672e488uL)
    }
}

interface IXpsOMSolidColorBrushImpl : IXpsOMBrushImpl {
    fun GetColor(color: COpaquePointer?, colorProfile: COpaquePointer?): Int
    fun SetColor(color: COpaquePointer?, colorProfile: COpaquePointer?): Int
    fun Clone(solidColorBrush: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa06f9f05u, 0x3be9u, 0x4763u, 0x98a8094fc672e488uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa06f9f05u, 0x3be9u, 0x4763u, 0x98a8094fc672e488uL), guidOf(0x56a3f80cu, 0xea4cu, 0x4187u, 0xa57ba2a473b2b42buL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMSolidColorBrushImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMSolidColorBrushImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMSolidColorBrushImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMSolidColorBrushImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMSolidColorBrushImpl).GetColor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMSolidColorBrushImpl).SetColor(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMSolidColorBrushImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMStoryFragmentsResource_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMStoryFragmentsResource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMStoryFragmentsResource_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsOMStoryFragmentsResource(ptr: COpaquePointer) : IXpsOMResource(ptr) {
    fun GetOwner(owner: CPointer<*>?): Int = checkHresult(abiIXpsOMStoryFragmentsResource_5(ptr, owner))
    fun GetOwner(owner: CValuesRef<*>?): Int = memScoped { GetOwner(owner?.getPointer(this)) }
    fun GetStream(stream: CPointer<*>?): Int = checkHresult(abiIXpsOMStoryFragmentsResource_6(ptr, stream))
    fun GetStream(stream: CValuesRef<*>?): Int = memScoped { GetStream(stream?.getPointer(this)) }
    fun SetContent(sourceStream: CPointer<*>?, partName: CPointer<*>?): Int = checkHresult(abiIXpsOMStoryFragmentsResource_7(ptr, sourceStream, partName))
    fun SetContent(sourceStream: CValuesRef<*>?, partName: CValuesRef<*>?): Int = memScoped { SetContent(sourceStream?.getPointer(this), partName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2b3ca09u, 0x473u, 0x4282u, 0x87ae1780863223f0uL)
    }
}

interface IXpsOMStoryFragmentsResourceImpl : IXpsOMResourceImpl {
    fun GetOwner(owner: COpaquePointer?): Int
    fun GetStream(stream: COpaquePointer?): Int
    fun SetContent(sourceStream: COpaquePointer?, partName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2b3ca09u, 0x473u, 0x4282u, 0x87ae1780863223f0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc2b3ca09u, 0x473u, 0x4282u, 0x87ae1780863223f0uL), guidOf(0xda2ac0a2u, 0x73a2u, 0x4975u, 0xad1474097c3ff3a5uL), guidOf(0x74eb2f0bu, 0xa91eu, 0x4486u, 0xafac0fabeca3dfc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMStoryFragmentsResourceImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMStoryFragmentsResourceImpl).SetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMStoryFragmentsResourceImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMStoryFragmentsResourceImpl).GetStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMStoryFragmentsResourceImpl).SetContent(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsOMThumbnailGenerator_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3), address(a4))

open class IXpsOMThumbnailGenerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GenerateThumbnail(page: CPointer<*>?, thumbnailType: Int, thumbnailSize: Int, imageResourcePartName: CPointer<*>?, imageResource: CPointer<*>?): Int = checkHresult(abiIXpsOMThumbnailGenerator_3(ptr, page, thumbnailType, thumbnailSize, imageResourcePartName, imageResource))
    fun GenerateThumbnail(page: CValuesRef<*>?, thumbnailType: Int, thumbnailSize: Int, imageResourcePartName: CValuesRef<*>?, imageResource: CValuesRef<*>?): Int = memScoped { GenerateThumbnail(page?.getPointer(this), thumbnailType, thumbnailSize, imageResourcePartName?.getPointer(this), imageResource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15b873d5u, 0x1971u, 0x41e8u, 0x83a36578403064c7uL)
    }
}

interface IXpsOMThumbnailGeneratorImpl {
    fun GenerateThumbnail(page: COpaquePointer?, thumbnailType: Int, thumbnailSize: Int, imageResourcePartName: COpaquePointer?, imageResource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x15b873d5u, 0x1971u, 0x41e8u, 0x83a36578403064c7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x15b873d5u, 0x1971u, 0x41e8u, 0x83a36578403064c7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IXpsOMThumbnailGeneratorImpl).GenerateThumbnail(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIXpsOMTileBrush_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMTileBrush_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMTileBrush_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMTileBrush_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMTileBrush_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMTileBrush_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMTileBrush_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMTileBrush_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMTileBrush_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMTileBrush_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMTileBrush_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IXpsOMTileBrush(ptr: COpaquePointer) : IXpsOMBrush(ptr) {
    fun GetTransform(transform: CPointer<*>?): Int = checkHresult(abiIXpsOMTileBrush_7(ptr, transform))
    fun GetTransform(transform: CValuesRef<*>?): Int = memScoped { GetTransform(transform?.getPointer(this)) }
    fun GetTransformLocal(transform: CPointer<*>?): Int = checkHresult(abiIXpsOMTileBrush_8(ptr, transform))
    fun GetTransformLocal(transform: CValuesRef<*>?): Int = memScoped { GetTransformLocal(transform?.getPointer(this)) }
    fun SetTransformLocal(transform: CPointer<*>?): Int = checkHresult(abiIXpsOMTileBrush_9(ptr, transform))
    fun SetTransformLocal(transform: CValuesRef<*>?): Int = memScoped { SetTransformLocal(transform?.getPointer(this)) }
    fun GetTransformLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMTileBrush_10(ptr, key))
    fun GetTransformLookup(key: CValuesRef<*>?): Int = memScoped { GetTransformLookup(key?.getPointer(this)) }
    fun SetTransformLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMTileBrush_11(ptr, key))
    fun SetTransformLookup(key: CValuesRef<*>?): Int = memScoped { SetTransformLookup(key?.getPointer(this)) }
    fun GetViewbox(viewbox: CPointer<*>?): Int = checkHresult(abiIXpsOMTileBrush_12(ptr, viewbox))
    fun GetViewbox(viewbox: CValuesRef<*>?): Int = memScoped { GetViewbox(viewbox?.getPointer(this)) }
    fun SetViewbox(viewbox: CPointer<*>?): Int = checkHresult(abiIXpsOMTileBrush_13(ptr, viewbox))
    fun SetViewbox(viewbox: CValuesRef<*>?): Int = memScoped { SetViewbox(viewbox?.getPointer(this)) }
    fun GetViewport(viewport: CPointer<*>?): Int = checkHresult(abiIXpsOMTileBrush_14(ptr, viewport))
    fun GetViewport(viewport: CValuesRef<*>?): Int = memScoped { GetViewport(viewport?.getPointer(this)) }
    fun SetViewport(viewport: CPointer<*>?): Int = checkHresult(abiIXpsOMTileBrush_15(ptr, viewport))
    fun SetViewport(viewport: CValuesRef<*>?): Int = memScoped { SetViewport(viewport?.getPointer(this)) }
    fun GetTileMode(tileMode: CPointer<*>?): Int = checkHresult(abiIXpsOMTileBrush_16(ptr, tileMode))
    fun GetTileMode(tileMode: CValuesRef<*>?): Int = memScoped { GetTileMode(tileMode?.getPointer(this)) }
    fun SetTileMode(tileMode: Int): Int = checkHresult(abiIXpsOMTileBrush_17(ptr, tileMode))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc2328du, 0xd722u, 0x4a54u, 0xb2ecbe90218a789euL)
    }
}

interface IXpsOMTileBrushImpl : IXpsOMBrushImpl {
    fun GetTransform(transform: COpaquePointer?): Int
    fun GetTransformLocal(transform: COpaquePointer?): Int
    fun SetTransformLocal(transform: COpaquePointer?): Int
    fun GetTransformLookup(key: COpaquePointer?): Int
    fun SetTransformLookup(key: COpaquePointer?): Int
    fun GetViewbox(viewbox: COpaquePointer?): Int
    fun SetViewbox(viewbox: COpaquePointer?): Int
    fun GetViewport(viewport: COpaquePointer?): Int
    fun SetViewport(viewport: COpaquePointer?): Int
    fun GetTileMode(tileMode: COpaquePointer?): Int
    fun SetTileMode(tileMode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc2328du, 0xd722u, 0x4a54u, 0xb2ecbe90218a789euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfc2328du, 0xd722u, 0x4a54u, 0xb2ecbe90218a789euL), guidOf(0x56a3f80cu, 0xea4cu, 0x4187u, 0xa57ba2a473b2b42buL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMTileBrushImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).GetViewbox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).SetViewbox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).GetViewport(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).SetViewport(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMTileBrushImpl).GetTileMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMTileBrushImpl).SetTileMode(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMVisual_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_16(self: COpaquePointer?, a0: Float): Int = method(self, 16).toCPointer<CFunction<(Long, Float) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMVisual_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsOMVisual_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisual_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMVisual(ptr: COpaquePointer) : IXpsOMShareable(ptr) {
    fun GetTransform(matrixTransform: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_5(ptr, matrixTransform))
    fun GetTransform(matrixTransform: CValuesRef<*>?): Int = memScoped { GetTransform(matrixTransform?.getPointer(this)) }
    fun GetTransformLocal(matrixTransform: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_6(ptr, matrixTransform))
    fun GetTransformLocal(matrixTransform: CValuesRef<*>?): Int = memScoped { GetTransformLocal(matrixTransform?.getPointer(this)) }
    fun SetTransformLocal(matrixTransform: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_7(ptr, matrixTransform))
    fun SetTransformLocal(matrixTransform: CValuesRef<*>?): Int = memScoped { SetTransformLocal(matrixTransform?.getPointer(this)) }
    fun GetTransformLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_8(ptr, key))
    fun GetTransformLookup(key: CValuesRef<*>?): Int = memScoped { GetTransformLookup(key?.getPointer(this)) }
    fun SetTransformLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_9(ptr, key))
    fun SetTransformLookup(key: CValuesRef<*>?): Int = memScoped { SetTransformLookup(key?.getPointer(this)) }
    fun GetClipGeometry(clipGeometry: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_10(ptr, clipGeometry))
    fun GetClipGeometry(clipGeometry: CValuesRef<*>?): Int = memScoped { GetClipGeometry(clipGeometry?.getPointer(this)) }
    fun GetClipGeometryLocal(clipGeometry: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_11(ptr, clipGeometry))
    fun GetClipGeometryLocal(clipGeometry: CValuesRef<*>?): Int = memScoped { GetClipGeometryLocal(clipGeometry?.getPointer(this)) }
    fun SetClipGeometryLocal(clipGeometry: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_12(ptr, clipGeometry))
    fun SetClipGeometryLocal(clipGeometry: CValuesRef<*>?): Int = memScoped { SetClipGeometryLocal(clipGeometry?.getPointer(this)) }
    fun GetClipGeometryLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_13(ptr, key))
    fun GetClipGeometryLookup(key: CValuesRef<*>?): Int = memScoped { GetClipGeometryLookup(key?.getPointer(this)) }
    fun SetClipGeometryLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_14(ptr, key))
    fun SetClipGeometryLookup(key: CValuesRef<*>?): Int = memScoped { SetClipGeometryLookup(key?.getPointer(this)) }
    fun GetOpacity(opacity: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_15(ptr, opacity))
    fun GetOpacity(opacity: CValuesRef<*>?): Int = memScoped { GetOpacity(opacity?.getPointer(this)) }
    fun SetOpacity(opacity: Float): Int = checkHresult(abiIXpsOMVisual_16(ptr, opacity))
    fun GetOpacityMaskBrush(opacityMaskBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_17(ptr, opacityMaskBrush))
    fun GetOpacityMaskBrush(opacityMaskBrush: CValuesRef<*>?): Int = memScoped { GetOpacityMaskBrush(opacityMaskBrush?.getPointer(this)) }
    fun GetOpacityMaskBrushLocal(opacityMaskBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_18(ptr, opacityMaskBrush))
    fun GetOpacityMaskBrushLocal(opacityMaskBrush: CValuesRef<*>?): Int = memScoped { GetOpacityMaskBrushLocal(opacityMaskBrush?.getPointer(this)) }
    fun SetOpacityMaskBrushLocal(opacityMaskBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_19(ptr, opacityMaskBrush))
    fun SetOpacityMaskBrushLocal(opacityMaskBrush: CValuesRef<*>?): Int = memScoped { SetOpacityMaskBrushLocal(opacityMaskBrush?.getPointer(this)) }
    fun GetOpacityMaskBrushLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_20(ptr, key))
    fun GetOpacityMaskBrushLookup(key: CValuesRef<*>?): Int = memScoped { GetOpacityMaskBrushLookup(key?.getPointer(this)) }
    fun SetOpacityMaskBrushLookup(key: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_21(ptr, key))
    fun SetOpacityMaskBrushLookup(key: CValuesRef<*>?): Int = memScoped { SetOpacityMaskBrushLookup(key?.getPointer(this)) }
    fun GetName(name: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_22(ptr, name))
    fun GetName(name: CValuesRef<*>?): Int = memScoped { GetName(name?.getPointer(this)) }
    fun SetName(name: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_23(ptr, name))
    fun SetName(name: CValuesRef<*>?): Int = memScoped { SetName(name?.getPointer(this)) }
    fun GetIsHyperlinkTarget(isHyperlink: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_24(ptr, isHyperlink))
    fun GetIsHyperlinkTarget(isHyperlink: CValuesRef<*>?): Int = memScoped { GetIsHyperlinkTarget(isHyperlink?.getPointer(this)) }
    fun SetIsHyperlinkTarget(isHyperlink: Int): Int = checkHresult(abiIXpsOMVisual_25(ptr, isHyperlink))
    fun GetHyperlinkNavigateUri(hyperlinkUri: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_26(ptr, hyperlinkUri))
    fun GetHyperlinkNavigateUri(hyperlinkUri: CValuesRef<*>?): Int = memScoped { GetHyperlinkNavigateUri(hyperlinkUri?.getPointer(this)) }
    fun SetHyperlinkNavigateUri(hyperlinkUri: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_27(ptr, hyperlinkUri))
    fun SetHyperlinkNavigateUri(hyperlinkUri: CValuesRef<*>?): Int = memScoped { SetHyperlinkNavigateUri(hyperlinkUri?.getPointer(this)) }
    fun GetLanguage(language: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_28(ptr, language))
    fun GetLanguage(language: CValuesRef<*>?): Int = memScoped { GetLanguage(language?.getPointer(this)) }
    fun SetLanguage(language: CPointer<*>?): Int = checkHresult(abiIXpsOMVisual_29(ptr, language))
    fun SetLanguage(language: CValuesRef<*>?): Int = memScoped { SetLanguage(language?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc3e7333u, 0xfb0bu, 0x4af3u, 0xa8190b4eaad0d2fduL)
    }
}

interface IXpsOMVisualImpl : IXpsOMShareableImpl {
    fun GetTransform(matrixTransform: COpaquePointer?): Int
    fun GetTransformLocal(matrixTransform: COpaquePointer?): Int
    fun SetTransformLocal(matrixTransform: COpaquePointer?): Int
    fun GetTransformLookup(key: COpaquePointer?): Int
    fun SetTransformLookup(key: COpaquePointer?): Int
    fun GetClipGeometry(clipGeometry: COpaquePointer?): Int
    fun GetClipGeometryLocal(clipGeometry: COpaquePointer?): Int
    fun SetClipGeometryLocal(clipGeometry: COpaquePointer?): Int
    fun GetClipGeometryLookup(key: COpaquePointer?): Int
    fun SetClipGeometryLookup(key: COpaquePointer?): Int
    fun GetOpacity(opacity: COpaquePointer?): Int
    fun SetOpacity(opacity: Float): Int
    fun GetOpacityMaskBrush(opacityMaskBrush: COpaquePointer?): Int
    fun GetOpacityMaskBrushLocal(opacityMaskBrush: COpaquePointer?): Int
    fun SetOpacityMaskBrushLocal(opacityMaskBrush: COpaquePointer?): Int
    fun GetOpacityMaskBrushLookup(key: COpaquePointer?): Int
    fun SetOpacityMaskBrushLookup(key: COpaquePointer?): Int
    fun GetName(name: COpaquePointer?): Int
    fun SetName(name: COpaquePointer?): Int
    fun GetIsHyperlinkTarget(isHyperlink: COpaquePointer?): Int
    fun SetIsHyperlinkTarget(isHyperlink: Int): Int
    fun GetHyperlinkNavigateUri(hyperlinkUri: COpaquePointer?): Int
    fun SetHyperlinkNavigateUri(hyperlinkUri: COpaquePointer?): Int
    fun GetLanguage(language: COpaquePointer?): Int
    fun SetLanguage(language: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc3e7333u, 0xfb0bu, 0x4af3u, 0xa8190b4eaad0d2fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc3e7333u, 0xfb0bu, 0x4af3u, 0xa8190b4eaad0d2fduL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetClipGeometry(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetClipGeometryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).SetClipGeometryLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetClipGeometryLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).SetClipGeometryLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMVisualImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetOpacityMaskBrush(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetOpacityMaskBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).SetOpacityMaskBrushLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetOpacityMaskBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).SetOpacityMaskBrushLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).SetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMVisualImpl).SetIsHyperlinkTarget(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetHyperlinkNavigateUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).SetHyperlinkNavigateUri(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).GetLanguage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualImpl).SetLanguage(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMVisualBrush_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisualBrush_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisualBrush_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisualBrush_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisualBrush_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisualBrush_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMVisualBrush(ptr: COpaquePointer) : IXpsOMTileBrush(ptr) {
    fun GetVisual(visual: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualBrush_18(ptr, visual))
    fun GetVisual(visual: CValuesRef<*>?): Int = memScoped { GetVisual(visual?.getPointer(this)) }
    fun GetVisualLocal(visual: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualBrush_19(ptr, visual))
    fun GetVisualLocal(visual: CValuesRef<*>?): Int = memScoped { GetVisualLocal(visual?.getPointer(this)) }
    fun SetVisualLocal(visual: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualBrush_20(ptr, visual))
    fun SetVisualLocal(visual: CValuesRef<*>?): Int = memScoped { SetVisualLocal(visual?.getPointer(this)) }
    fun GetVisualLookup(lookup: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualBrush_21(ptr, lookup))
    fun GetVisualLookup(lookup: CValuesRef<*>?): Int = memScoped { GetVisualLookup(lookup?.getPointer(this)) }
    fun SetVisualLookup(lookup: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualBrush_22(ptr, lookup))
    fun SetVisualLookup(lookup: CValuesRef<*>?): Int = memScoped { SetVisualLookup(lookup?.getPointer(this)) }
    fun Clone(visualBrush: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualBrush_23(ptr, visualBrush))
    fun Clone(visualBrush: CValuesRef<*>?): Int = memScoped { Clone(visualBrush?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97e294afu, 0x5b37u, 0x46b4u, 0x8057874d2f64119buL)
    }
}

interface IXpsOMVisualBrushImpl : IXpsOMTileBrushImpl {
    fun GetVisual(visual: COpaquePointer?): Int
    fun GetVisualLocal(visual: COpaquePointer?): Int
    fun SetVisualLocal(visual: COpaquePointer?): Int
    fun GetVisualLookup(lookup: COpaquePointer?): Int
    fun SetVisualLookup(lookup: COpaquePointer?): Int
    fun Clone(visualBrush: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x97e294afu, 0x5b37u, 0x46b4u, 0x8057874d2f64119buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x97e294afu, 0x5b37u, 0x46b4u, 0x8057874d2f64119buL), guidOf(0xfc2328du, 0xd722u, 0x4a54u, 0xb2ecbe90218a789euL), guidOf(0x56a3f80cu, 0xea4cu, 0x4187u, 0xa57ba2a473b2b42buL), guidOf(0x7137398fu, 0x2fc1u, 0x454du, 0x8c6a2c3115a16eceuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetOwner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Float -> implemented(self) { (it as IXpsOMVisualBrushImpl).SetOpacity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetTransform(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).SetTransformLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).SetTransformLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetViewbox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).SetViewbox(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetViewport(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).SetViewport(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetTileMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsOMVisualBrushImpl).SetTileMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetVisual(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetVisualLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).SetVisualLocal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).GetVisualLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).SetVisualLookup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualBrushImpl).Clone(a0) } },
            ))
        }
    }
}

private fun abiIXpsOMVisualCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsOMVisualCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMVisualCollection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMVisualCollection_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXpsOMVisualCollection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsOMVisualCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsOMVisualCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualCollection_4(ptr, index, `object`))
    fun GetAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { GetAt(index, `object`?.getPointer(this)) }
    fun InsertAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualCollection_5(ptr, index, `object`))
    fun InsertAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { InsertAt(index, `object`?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsOMVisualCollection_6(ptr, index))
    fun SetAt(index: UInt, `object`: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualCollection_7(ptr, index, `object`))
    fun SetAt(index: UInt, `object`: CValuesRef<*>?): Int = memScoped { SetAt(index, `object`?.getPointer(this)) }
    fun Append(`object`: CPointer<*>?): Int = checkHresult(abiIXpsOMVisualCollection_8(ptr, `object`))
    fun Append(`object`: CValuesRef<*>?): Int = memScoped { Append(`object`?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94d8abdeu, 0xab91u, 0x46a8u, 0x82b7f5b05ef01a96uL)
    }
}

interface IXpsOMVisualCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, `object`: COpaquePointer?): Int
    fun InsertAt(index: UInt, `object`: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int
    fun SetAt(index: UInt, `object`: COpaquePointer?): Int
    fun Append(`object`: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94d8abdeu, 0xab91u, 0x46a8u, 0x82b7f5b05ef01a96uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x94d8abdeu, 0xab91u, 0x46a8u, 0x82b7f5b05ef01a96uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualCollectionImpl).InsertAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsOMVisualCollectionImpl).RemoveAt(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualCollectionImpl).SetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsOMVisualCollectionImpl).Append(a0) } },
            ))
        }
    }
}

private fun abiIXpsSignature_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignature_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsSignature_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignature_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignature_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignature_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignature_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsSignature_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignature_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignature_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignature_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXpsSignature_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IXpsSignature(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSignatureId(sigId: CPointer<*>?): Int = checkHresult(abiIXpsSignature_3(ptr, sigId))
    fun GetSignatureId(sigId: CValuesRef<*>?): Int = memScoped { GetSignatureId(sigId?.getPointer(this)) }
    fun GetSignatureValue(signatureHashValue: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIXpsSignature_4(ptr, signatureHashValue, count))
    fun GetSignatureValue(signatureHashValue: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetSignatureValue(signatureHashValue?.getPointer(this), count?.getPointer(this)) }
    fun GetCertificateEnumerator(certificateEnumerator: CPointer<*>?): Int = checkHresult(abiIXpsSignature_5(ptr, certificateEnumerator))
    fun GetCertificateEnumerator(certificateEnumerator: CValuesRef<*>?): Int = memScoped { GetCertificateEnumerator(certificateEnumerator?.getPointer(this)) }
    fun GetSigningTime(sigDateTimeString: CPointer<*>?): Int = checkHresult(abiIXpsSignature_6(ptr, sigDateTimeString))
    fun GetSigningTime(sigDateTimeString: CValuesRef<*>?): Int = memScoped { GetSigningTime(sigDateTimeString?.getPointer(this)) }
    fun GetSigningTimeFormat(timeFormat: CPointer<*>?): Int = checkHresult(abiIXpsSignature_7(ptr, timeFormat))
    fun GetSigningTimeFormat(timeFormat: CValuesRef<*>?): Int = memScoped { GetSigningTimeFormat(timeFormat?.getPointer(this)) }
    fun GetSignaturePartName(signaturePartName: CPointer<*>?): Int = checkHresult(abiIXpsSignature_8(ptr, signaturePartName))
    fun GetSignaturePartName(signaturePartName: CValuesRef<*>?): Int = memScoped { GetSignaturePartName(signaturePartName?.getPointer(this)) }
    fun Verify(x509Certificate: CPointer<*>?, sigStatus: CPointer<*>?): Int = checkHresult(abiIXpsSignature_9(ptr, x509Certificate, sigStatus))
    fun Verify(x509Certificate: CValuesRef<*>?, sigStatus: CValuesRef<*>?): Int = memScoped { Verify(x509Certificate?.getPointer(this), sigStatus?.getPointer(this)) }
    fun GetPolicy(policy: CPointer<*>?): Int = checkHresult(abiIXpsSignature_10(ptr, policy))
    fun GetPolicy(policy: CValuesRef<*>?): Int = memScoped { GetPolicy(policy?.getPointer(this)) }
    fun GetCustomObjectEnumerator(customObjectEnumerator: CPointer<*>?): Int = checkHresult(abiIXpsSignature_11(ptr, customObjectEnumerator))
    fun GetCustomObjectEnumerator(customObjectEnumerator: CValuesRef<*>?): Int = memScoped { GetCustomObjectEnumerator(customObjectEnumerator?.getPointer(this)) }
    fun GetCustomReferenceEnumerator(customReferenceEnumerator: CPointer<*>?): Int = checkHresult(abiIXpsSignature_12(ptr, customReferenceEnumerator))
    fun GetCustomReferenceEnumerator(customReferenceEnumerator: CValuesRef<*>?): Int = memScoped { GetCustomReferenceEnumerator(customReferenceEnumerator?.getPointer(this)) }
    fun GetSignatureXml(signatureXml: CPointer<*>?, count: CPointer<*>?): Int = checkHresult(abiIXpsSignature_13(ptr, signatureXml, count))
    fun GetSignatureXml(signatureXml: CValuesRef<*>?, count: CValuesRef<*>?): Int = memScoped { GetSignatureXml(signatureXml?.getPointer(this), count?.getPointer(this)) }
    fun SetSignatureXml(signatureXml: CPointer<*>?, count: UInt): Int = checkHresult(abiIXpsSignature_14(ptr, signatureXml, count))
    fun SetSignatureXml(signatureXml: CValuesRef<*>?, count: UInt): Int = memScoped { SetSignatureXml(signatureXml?.getPointer(this), count) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ae4c93eu, 0x1adeu, 0x42fbu, 0x898b3a5658284857uL)
    }
}

interface IXpsSignatureImpl {
    fun GetSignatureId(sigId: COpaquePointer?): Int
    fun GetSignatureValue(signatureHashValue: COpaquePointer?, count: COpaquePointer?): Int
    fun GetCertificateEnumerator(certificateEnumerator: COpaquePointer?): Int
    fun GetSigningTime(sigDateTimeString: COpaquePointer?): Int
    fun GetSigningTimeFormat(timeFormat: COpaquePointer?): Int
    fun GetSignaturePartName(signaturePartName: COpaquePointer?): Int
    fun Verify(x509Certificate: COpaquePointer?, sigStatus: COpaquePointer?): Int
    fun GetPolicy(policy: COpaquePointer?): Int
    fun GetCustomObjectEnumerator(customObjectEnumerator: COpaquePointer?): Int
    fun GetCustomReferenceEnumerator(customReferenceEnumerator: COpaquePointer?): Int
    fun GetSignatureXml(signatureXml: COpaquePointer?, count: COpaquePointer?): Int
    fun SetSignatureXml(signatureXml: COpaquePointer?, count: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ae4c93eu, 0x1adeu, 0x42fbu, 0x898b3a5658284857uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6ae4c93eu, 0x1adeu, 0x42fbu, 0x898b3a5658284857uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).GetSignatureId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).GetSignatureValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).GetCertificateEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).GetSigningTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).GetSigningTimeFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).GetSignaturePartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).Verify(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).GetPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).GetCustomObjectEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).GetCustomReferenceEnumerator(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsSignatureImpl).GetSignatureXml(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IXpsSignatureImpl).SetSignatureXml(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsSignatureBlock_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureBlock_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureBlock_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureBlock_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureBlock_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXpsSignatureBlock(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetRequests(requests: CPointer<*>?): Int = checkHresult(abiIXpsSignatureBlock_3(ptr, requests))
    fun GetRequests(requests: CValuesRef<*>?): Int = memScoped { GetRequests(requests?.getPointer(this)) }
    fun GetPartName(partName: CPointer<*>?): Int = checkHresult(abiIXpsSignatureBlock_4(ptr, partName))
    fun GetPartName(partName: CValuesRef<*>?): Int = memScoped { GetPartName(partName?.getPointer(this)) }
    fun GetDocumentIndex(fixedDocumentIndex: CPointer<*>?): Int = checkHresult(abiIXpsSignatureBlock_5(ptr, fixedDocumentIndex))
    fun GetDocumentIndex(fixedDocumentIndex: CValuesRef<*>?): Int = memScoped { GetDocumentIndex(fixedDocumentIndex?.getPointer(this)) }
    fun GetDocumentName(fixedDocumentName: CPointer<*>?): Int = checkHresult(abiIXpsSignatureBlock_6(ptr, fixedDocumentName))
    fun GetDocumentName(fixedDocumentName: CValuesRef<*>?): Int = memScoped { GetDocumentName(fixedDocumentName?.getPointer(this)) }
    fun CreateRequest(requestId: CPointer<*>?, signatureRequest: CPointer<*>?): Int = checkHresult(abiIXpsSignatureBlock_7(ptr, requestId, signatureRequest))
    fun CreateRequest(requestId: CValuesRef<*>?, signatureRequest: CValuesRef<*>?): Int = memScoped { CreateRequest(requestId?.getPointer(this), signatureRequest?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x151fac09u, 0xb97u, 0x4ac6u, 0xa3235e4297d4322buL)
    }
}

interface IXpsSignatureBlockImpl {
    fun GetRequests(requests: COpaquePointer?): Int
    fun GetPartName(partName: COpaquePointer?): Int
    fun GetDocumentIndex(fixedDocumentIndex: COpaquePointer?): Int
    fun GetDocumentName(fixedDocumentName: COpaquePointer?): Int
    fun CreateRequest(requestId: COpaquePointer?, signatureRequest: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x151fac09u, 0xb97u, 0x4ac6u, 0xa3235e4297d4322buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x151fac09u, 0xb97u, 0x4ac6u, 0xa3235e4297d4322buL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureBlockImpl).GetRequests(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureBlockImpl).GetPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureBlockImpl).GetDocumentIndex(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureBlockImpl).GetDocumentName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXpsSignatureBlockImpl).CreateRequest(a0, a1) } },
            ))
        }
    }
}

private fun abiIXpsSignatureBlockCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureBlockCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsSignatureBlockCollection_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IXpsSignatureBlockCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsSignatureBlockCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, signatureBlock: CPointer<*>?): Int = checkHresult(abiIXpsSignatureBlockCollection_4(ptr, index, signatureBlock))
    fun GetAt(index: UInt, signatureBlock: CValuesRef<*>?): Int = memScoped { GetAt(index, signatureBlock?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsSignatureBlockCollection_5(ptr, index))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23397050u, 0xfe99u, 0x467au, 0x8dce9237f074ffe4uL)
    }
}

interface IXpsSignatureBlockCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, signatureBlock: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x23397050u, 0xfe99u, 0x467au, 0x8dce9237f074ffe4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x23397050u, 0xfe99u, 0x467au, 0x8dce9237f074ffe4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureBlockCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsSignatureBlockCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsSignatureBlockCollectionImpl).RemoveAt(a0) } },
            ))
        }
    }
}

private fun abiIXpsSignatureCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsSignatureCollection_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IXpsSignatureCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsSignatureCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, signature: CPointer<*>?): Int = checkHresult(abiIXpsSignatureCollection_4(ptr, index, signature))
    fun GetAt(index: UInt, signature: CValuesRef<*>?): Int = memScoped { GetAt(index, signature?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsSignatureCollection_5(ptr, index))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2d1d95du, 0xadd2u, 0x4dffu, 0xab276b9c645ff322uL)
    }
}

interface IXpsSignatureCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, signature: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2d1d95du, 0xadd2u, 0x4dffu, 0xab276b9c645ff322uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa2d1d95du, 0xadd2u, 0x4dffu, 0xab276b9c645ff322uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsSignatureCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsSignatureCollectionImpl).RemoveAt(a0) } },
            ))
        }
    }
}

private fun abiIXpsSignatureManager_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXpsSignatureManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIXpsSignatureManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIXpsSignatureManager_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsSignatureManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LoadPackageFile(fileName: CPointer<*>?): Int = checkHresult(abiIXpsSignatureManager_3(ptr, fileName))
    fun LoadPackageFile(fileName: CValuesRef<*>?): Int = memScoped { LoadPackageFile(fileName?.getPointer(this)) }
    fun LoadPackageStream(stream: CPointer<*>?): Int = checkHresult(abiIXpsSignatureManager_4(ptr, stream))
    fun LoadPackageStream(stream: CValuesRef<*>?): Int = memScoped { LoadPackageStream(stream?.getPointer(this)) }
    fun Sign(signOptions: CPointer<*>?, x509Certificate: CPointer<*>?, signature: CPointer<*>?): Int = checkHresult(abiIXpsSignatureManager_5(ptr, signOptions, x509Certificate, signature))
    fun Sign(signOptions: CValuesRef<*>?, x509Certificate: CValuesRef<*>?, signature: CValuesRef<*>?): Int = memScoped { Sign(signOptions?.getPointer(this), x509Certificate?.getPointer(this), signature?.getPointer(this)) }
    fun GetSignatureOriginPartName(signatureOriginPartName: CPointer<*>?): Int = checkHresult(abiIXpsSignatureManager_6(ptr, signatureOriginPartName))
    fun GetSignatureOriginPartName(signatureOriginPartName: CValuesRef<*>?): Int = memScoped { GetSignatureOriginPartName(signatureOriginPartName?.getPointer(this)) }
    fun SetSignatureOriginPartName(signatureOriginPartName: CPointer<*>?): Int = checkHresult(abiIXpsSignatureManager_7(ptr, signatureOriginPartName))
    fun SetSignatureOriginPartName(signatureOriginPartName: CValuesRef<*>?): Int = memScoped { SetSignatureOriginPartName(signatureOriginPartName?.getPointer(this)) }
    fun GetSignatures(signatures: CPointer<*>?): Int = checkHresult(abiIXpsSignatureManager_8(ptr, signatures))
    fun GetSignatures(signatures: CValuesRef<*>?): Int = memScoped { GetSignatures(signatures?.getPointer(this)) }
    fun AddSignatureBlock(partName: CPointer<*>?, fixedDocumentIndex: UInt, signatureBlock: CPointer<*>?): Int = checkHresult(abiIXpsSignatureManager_9(ptr, partName, fixedDocumentIndex, signatureBlock))
    fun AddSignatureBlock(partName: CValuesRef<*>?, fixedDocumentIndex: UInt, signatureBlock: CValuesRef<*>?): Int = memScoped { AddSignatureBlock(partName?.getPointer(this), fixedDocumentIndex, signatureBlock?.getPointer(this)) }
    fun GetSignatureBlocks(signatureBlocks: CPointer<*>?): Int = checkHresult(abiIXpsSignatureManager_10(ptr, signatureBlocks))
    fun GetSignatureBlocks(signatureBlocks: CValuesRef<*>?): Int = memScoped { GetSignatureBlocks(signatureBlocks?.getPointer(this)) }
    fun CreateSigningOptions(signingOptions: CPointer<*>?): Int = checkHresult(abiIXpsSignatureManager_11(ptr, signingOptions))
    fun CreateSigningOptions(signingOptions: CValuesRef<*>?): Int = memScoped { CreateSigningOptions(signingOptions?.getPointer(this)) }
    fun SavePackageToFile(fileName: CPointer<*>?, securityAttributes: CPointer<*>?, flagsAndAttributes: UInt): Int = checkHresult(abiIXpsSignatureManager_12(ptr, fileName, securityAttributes, flagsAndAttributes))
    fun SavePackageToFile(fileName: CValuesRef<*>?, securityAttributes: CValuesRef<*>?, flagsAndAttributes: UInt): Int = memScoped { SavePackageToFile(fileName?.getPointer(this), securityAttributes?.getPointer(this), flagsAndAttributes) }
    fun SavePackageToStream(stream: CPointer<*>?): Int = checkHresult(abiIXpsSignatureManager_13(ptr, stream))
    fun SavePackageToStream(stream: CValuesRef<*>?): Int = memScoped { SavePackageToStream(stream?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3e8d338u, 0xfdc4u, 0x4afcu, 0x80b5d532a1782ee1uL)
    }
}

interface IXpsSignatureManagerImpl {
    fun LoadPackageFile(fileName: COpaquePointer?): Int
    fun LoadPackageStream(stream: COpaquePointer?): Int
    fun Sign(signOptions: COpaquePointer?, x509Certificate: COpaquePointer?, signature: COpaquePointer?): Int
    fun GetSignatureOriginPartName(signatureOriginPartName: COpaquePointer?): Int
    fun SetSignatureOriginPartName(signatureOriginPartName: COpaquePointer?): Int
    fun GetSignatures(signatures: COpaquePointer?): Int
    fun AddSignatureBlock(partName: COpaquePointer?, fixedDocumentIndex: UInt, signatureBlock: COpaquePointer?): Int
    fun GetSignatureBlocks(signatureBlocks: COpaquePointer?): Int
    fun CreateSigningOptions(signingOptions: COpaquePointer?): Int
    fun SavePackageToFile(fileName: COpaquePointer?, securityAttributes: COpaquePointer?, flagsAndAttributes: UInt): Int
    fun SavePackageToStream(stream: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd3e8d338u, 0xfdc4u, 0x4afcu, 0x80b5d532a1782ee1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd3e8d338u, 0xfdc4u, 0x4afcu, 0x80b5d532a1782ee1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureManagerImpl).LoadPackageFile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureManagerImpl).LoadPackageStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXpsSignatureManagerImpl).Sign(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureManagerImpl).GetSignatureOriginPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureManagerImpl).SetSignatureOriginPartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureManagerImpl).GetSignatures(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXpsSignatureManagerImpl).AddSignatureBlock(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureManagerImpl).GetSignatureBlocks(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureManagerImpl).CreateSigningOptions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IXpsSignatureManagerImpl).SavePackageToFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureManagerImpl).SavePackageToStream(a0) } },
            ))
        }
    }
}

private fun abiIXpsSignatureRequest_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureRequest_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureRequest_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureRequest_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIXpsSignatureRequest_12(self: COpaquePointer?, a0: Int, a1: Float, a2: Float): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Float, Float) -> Int>>()!!(address(self), a0, a1, a2)

private fun abiIXpsSignatureRequest_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureRequest_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXpsSignatureRequest(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetIntent(intent: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_3(ptr, intent))
    fun GetIntent(intent: CValuesRef<*>?): Int = memScoped { GetIntent(intent?.getPointer(this)) }
    fun SetIntent(intent: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_4(ptr, intent))
    fun SetIntent(intent: CValuesRef<*>?): Int = memScoped { SetIntent(intent?.getPointer(this)) }
    fun GetRequestedSigner(signerName: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_5(ptr, signerName))
    fun GetRequestedSigner(signerName: CValuesRef<*>?): Int = memScoped { GetRequestedSigner(signerName?.getPointer(this)) }
    fun SetRequestedSigner(signerName: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_6(ptr, signerName))
    fun SetRequestedSigner(signerName: CValuesRef<*>?): Int = memScoped { SetRequestedSigner(signerName?.getPointer(this)) }
    fun GetRequestSignByDate(dateString: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_7(ptr, dateString))
    fun GetRequestSignByDate(dateString: CValuesRef<*>?): Int = memScoped { GetRequestSignByDate(dateString?.getPointer(this)) }
    fun SetRequestSignByDate(dateString: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_8(ptr, dateString))
    fun SetRequestSignByDate(dateString: CValuesRef<*>?): Int = memScoped { SetRequestSignByDate(dateString?.getPointer(this)) }
    fun GetSigningLocale(place: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_9(ptr, place))
    fun GetSigningLocale(place: CValuesRef<*>?): Int = memScoped { GetSigningLocale(place?.getPointer(this)) }
    fun SetSigningLocale(place: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_10(ptr, place))
    fun SetSigningLocale(place: CValuesRef<*>?): Int = memScoped { SetSigningLocale(place?.getPointer(this)) }
    fun GetSpotLocation(pageIndex: CPointer<*>?, pagePartName: CPointer<*>?, x: CPointer<*>?, y: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_11(ptr, pageIndex, pagePartName, x, y))
    fun GetSpotLocation(pageIndex: CValuesRef<*>?, pagePartName: CValuesRef<*>?, x: CValuesRef<*>?, y: CValuesRef<*>?): Int = memScoped { GetSpotLocation(pageIndex?.getPointer(this), pagePartName?.getPointer(this), x?.getPointer(this), y?.getPointer(this)) }
    fun SetSpotLocation(pageIndex: Int, x: Float, y: Float): Int = checkHresult(abiIXpsSignatureRequest_12(ptr, pageIndex, x, y))
    fun GetRequestId(requestId: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_13(ptr, requestId))
    fun GetRequestId(requestId: CValuesRef<*>?): Int = memScoped { GetRequestId(requestId?.getPointer(this)) }
    fun GetSignature(signature: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequest_14(ptr, signature))
    fun GetSignature(signature: CValuesRef<*>?): Int = memScoped { GetSignature(signature?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac58950bu, 0x7208u, 0x4b2du, 0xb2c4951083d3b8ebuL)
    }
}

interface IXpsSignatureRequestImpl {
    fun GetIntent(intent: COpaquePointer?): Int
    fun SetIntent(intent: COpaquePointer?): Int
    fun GetRequestedSigner(signerName: COpaquePointer?): Int
    fun SetRequestedSigner(signerName: COpaquePointer?): Int
    fun GetRequestSignByDate(dateString: COpaquePointer?): Int
    fun SetRequestSignByDate(dateString: COpaquePointer?): Int
    fun GetSigningLocale(place: COpaquePointer?): Int
    fun SetSigningLocale(place: COpaquePointer?): Int
    fun GetSpotLocation(pageIndex: COpaquePointer?, pagePartName: COpaquePointer?, x: COpaquePointer?, y: COpaquePointer?): Int
    fun SetSpotLocation(pageIndex: Int, x: Float, y: Float): Int
    fun GetRequestId(requestId: COpaquePointer?): Int
    fun GetSignature(signature: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac58950bu, 0x7208u, 0x4b2du, 0xb2c4951083d3b8ebuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xac58950bu, 0x7208u, 0x4b2du, 0xb2c4951083d3b8ebuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).GetIntent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).SetIntent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).GetRequestedSigner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).SetRequestedSigner(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).GetRequestSignByDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).SetRequestSignByDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).GetSigningLocale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).SetSigningLocale(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).GetSpotLocation(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Float, a2: Float -> implemented(self) { (it as IXpsSignatureRequestImpl).SetSpotLocation(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).GetRequestId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestImpl).GetSignature(a0) } },
            ))
        }
    }
}

private fun abiIXpsSignatureRequestCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSignatureRequestCollection_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXpsSignatureRequestCollection_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IXpsSignatureRequestCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCount(count: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequestCollection_3(ptr, count))
    fun GetCount(count: CValuesRef<*>?): Int = memScoped { GetCount(count?.getPointer(this)) }
    fun GetAt(index: UInt, signatureRequest: CPointer<*>?): Int = checkHresult(abiIXpsSignatureRequestCollection_4(ptr, index, signatureRequest))
    fun GetAt(index: UInt, signatureRequest: CValuesRef<*>?): Int = memScoped { GetAt(index, signatureRequest?.getPointer(this)) }
    fun RemoveAt(index: UInt): Int = checkHresult(abiIXpsSignatureRequestCollection_5(ptr, index))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0253e68u, 0x9f19u, 0x412eu, 0x9b4f54d3b0ac6cd9uL)
    }
}

interface IXpsSignatureRequestCollectionImpl {
    fun GetCount(count: COpaquePointer?): Int
    fun GetAt(index: UInt, signatureRequest: COpaquePointer?): Int
    fun RemoveAt(index: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0253e68u, 0x9f19u, 0x412eu, 0x9b4f54d3b0ac6cd9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf0253e68u, 0x9f19u, 0x412eu, 0x9b4f54d3b0ac6cd9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestCollectionImpl).GetCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IXpsSignatureRequestCollectionImpl).GetAt(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IXpsSignatureRequestCollectionImpl).RemoveAt(a0) } },
            ))
        }
    }
}

private fun abiIXpsSigningOptions_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsSigningOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXpsSigningOptions_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXpsSigningOptions_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class IXpsSigningOptions(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSignatureId(signatureId: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_3(ptr, signatureId))
    fun GetSignatureId(signatureId: CValuesRef<*>?): Int = memScoped { GetSignatureId(signatureId?.getPointer(this)) }
    fun SetSignatureId(signatureId: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_4(ptr, signatureId))
    fun SetSignatureId(signatureId: CValuesRef<*>?): Int = memScoped { SetSignatureId(signatureId?.getPointer(this)) }
    fun GetSignatureMethod(signatureMethod: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_5(ptr, signatureMethod))
    fun GetSignatureMethod(signatureMethod: CValuesRef<*>?): Int = memScoped { GetSignatureMethod(signatureMethod?.getPointer(this)) }
    fun SetSignatureMethod(signatureMethod: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_6(ptr, signatureMethod))
    fun SetSignatureMethod(signatureMethod: CValuesRef<*>?): Int = memScoped { SetSignatureMethod(signatureMethod?.getPointer(this)) }
    fun GetDigestMethod(digestMethod: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_7(ptr, digestMethod))
    fun GetDigestMethod(digestMethod: CValuesRef<*>?): Int = memScoped { GetDigestMethod(digestMethod?.getPointer(this)) }
    fun SetDigestMethod(digestMethod: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_8(ptr, digestMethod))
    fun SetDigestMethod(digestMethod: CValuesRef<*>?): Int = memScoped { SetDigestMethod(digestMethod?.getPointer(this)) }
    fun GetSignaturePartName(signaturePartName: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_9(ptr, signaturePartName))
    fun GetSignaturePartName(signaturePartName: CValuesRef<*>?): Int = memScoped { GetSignaturePartName(signaturePartName?.getPointer(this)) }
    fun SetSignaturePartName(signaturePartName: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_10(ptr, signaturePartName))
    fun SetSignaturePartName(signaturePartName: CValuesRef<*>?): Int = memScoped { SetSignaturePartName(signaturePartName?.getPointer(this)) }
    fun GetPolicy(policy: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_11(ptr, policy))
    fun GetPolicy(policy: CValuesRef<*>?): Int = memScoped { GetPolicy(policy?.getPointer(this)) }
    fun SetPolicy(policy: Int): Int = checkHresult(abiIXpsSigningOptions_12(ptr, policy))
    fun GetSigningTimeFormat(timeFormat: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_13(ptr, timeFormat))
    fun GetSigningTimeFormat(timeFormat: CValuesRef<*>?): Int = memScoped { GetSigningTimeFormat(timeFormat?.getPointer(this)) }
    fun SetSigningTimeFormat(timeFormat: Int): Int = checkHresult(abiIXpsSigningOptions_14(ptr, timeFormat))
    fun GetCustomObjects(customObjectSet: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_15(ptr, customObjectSet))
    fun GetCustomObjects(customObjectSet: CValuesRef<*>?): Int = memScoped { GetCustomObjects(customObjectSet?.getPointer(this)) }
    fun GetCustomReferences(customReferenceSet: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_16(ptr, customReferenceSet))
    fun GetCustomReferences(customReferenceSet: CValuesRef<*>?): Int = memScoped { GetCustomReferences(customReferenceSet?.getPointer(this)) }
    fun GetCertificateSet(certificateSet: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_17(ptr, certificateSet))
    fun GetCertificateSet(certificateSet: CValuesRef<*>?): Int = memScoped { GetCertificateSet(certificateSet?.getPointer(this)) }
    fun GetFlags(flags: CPointer<*>?): Int = checkHresult(abiIXpsSigningOptions_18(ptr, flags))
    fun GetFlags(flags: CValuesRef<*>?): Int = memScoped { GetFlags(flags?.getPointer(this)) }
    fun SetFlags(flags: Int): Int = checkHresult(abiIXpsSigningOptions_19(ptr, flags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7718eae4u, 0x3215u, 0x49beu, 0xaf5b594fef7fcfa6uL)
    }
}

interface IXpsSigningOptionsImpl {
    fun GetSignatureId(signatureId: COpaquePointer?): Int
    fun SetSignatureId(signatureId: COpaquePointer?): Int
    fun GetSignatureMethod(signatureMethod: COpaquePointer?): Int
    fun SetSignatureMethod(signatureMethod: COpaquePointer?): Int
    fun GetDigestMethod(digestMethod: COpaquePointer?): Int
    fun SetDigestMethod(digestMethod: COpaquePointer?): Int
    fun GetSignaturePartName(signaturePartName: COpaquePointer?): Int
    fun SetSignaturePartName(signaturePartName: COpaquePointer?): Int
    fun GetPolicy(policy: COpaquePointer?): Int
    fun SetPolicy(policy: Int): Int
    fun GetSigningTimeFormat(timeFormat: COpaquePointer?): Int
    fun SetSigningTimeFormat(timeFormat: Int): Int
    fun GetCustomObjects(customObjectSet: COpaquePointer?): Int
    fun GetCustomReferences(customReferenceSet: COpaquePointer?): Int
    fun GetCertificateSet(certificateSet: COpaquePointer?): Int
    fun GetFlags(flags: COpaquePointer?): Int
    fun SetFlags(flags: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7718eae4u, 0x3215u, 0x49beu, 0xaf5b594fef7fcfa6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7718eae4u, 0x3215u, 0x49beu, 0xaf5b594fef7fcfa6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).GetSignatureId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).SetSignatureId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).GetSignatureMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).SetSignatureMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).GetDigestMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).SetDigestMethod(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).GetSignaturePartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).SetSignaturePartName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).GetPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsSigningOptionsImpl).SetPolicy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).GetSigningTimeFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsSigningOptionsImpl).SetSigningTimeFormat(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).GetCustomObjects(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).GetCustomReferences(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).GetCertificateSet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXpsSigningOptionsImpl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXpsSigningOptionsImpl).SetFlags(a0) } },
            ))
        }
    }
}

typealias PRINTER_DEVICE_CAPABILITIES = UShort

const val DC_BINNAMES: UShort = 12u

const val DC_BINS: UShort = 6u

const val DC_COLLATE: UShort = 22u

const val DC_COLORDEVICE: UShort = 32u

const val DC_COPIES: UShort = 18u

const val DC_DRIVER: UShort = 11u

const val DC_DUPLEX: UShort = 7u

const val DC_ENUMRESOLUTIONS: UShort = 13u

const val DC_EXTRA: UShort = 9u

const val DC_FIELDS: UShort = 1u

const val DC_FILEDEPENDENCIES: UShort = 14u

const val DC_MAXEXTENT: UShort = 5u

const val DC_MEDIAREADY: UShort = 29u

const val DC_MEDIATYPENAMES: UShort = 34u

const val DC_MEDIATYPES: UShort = 35u

const val DC_MINEXTENT: UShort = 4u

const val DC_ORIENTATION: UShort = 17u

const val DC_NUP: UShort = 33u

const val DC_PAPERNAMES: UShort = 16u

const val DC_PAPERS: UShort = 2u

const val DC_PAPERSIZE: UShort = 3u

const val DC_PERSONALITY: UShort = 25u

const val DC_PRINTERMEM: UShort = 28u

const val DC_PRINTRATE: UShort = 26u

const val DC_PRINTRATEPPM: UShort = 31u

const val DC_PRINTRATEUNIT: UShort = 27u

const val DC_SIZE: UShort = 8u

const val DC_STAPLE: UShort = 30u

const val DC_TRUETYPE: UShort = 15u

const val DC_VERSION: UShort = 10u

typealias PRINT_WINDOW_FLAGS = UInt

const val PW_CLIENTONLY: UInt = 0x1u

class PSFEATURE_CUSTPAPER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var lOrientation: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var lWidth: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var lHeight: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lWidthOffset: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var lHeightOffset: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
}

class PSFEATURE_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var bPageIndependent: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var bSetPageDevice: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class PSINJECTDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var DataBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var InjectionPoint: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var PageNumber: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

typealias PSINJECT_POINT = UShort

const val PSINJECT_BEGINSTREAM: UShort = 1u

const val PSINJECT_PSADOBE: UShort = 2u

const val PSINJECT_PAGESATEND: UShort = 3u

const val PSINJECT_PAGES: UShort = 4u

const val PSINJECT_DOCNEEDEDRES: UShort = 5u

const val PSINJECT_DOCSUPPLIEDRES: UShort = 6u

const val PSINJECT_PAGEORDER: UShort = 7u

const val PSINJECT_ORIENTATION: UShort = 8u

const val PSINJECT_BOUNDINGBOX: UShort = 9u

const val PSINJECT_DOCUMENTPROCESSCOLORS: UShort = 10u

const val PSINJECT_COMMENTS: UShort = 11u

const val PSINJECT_BEGINDEFAULTS: UShort = 12u

const val PSINJECT_ENDDEFAULTS: UShort = 13u

const val PSINJECT_BEGINPROLOG: UShort = 14u

const val PSINJECT_ENDPROLOG: UShort = 15u

const val PSINJECT_BEGINSETUP: UShort = 16u

const val PSINJECT_ENDSETUP: UShort = 17u

const val PSINJECT_TRAILER: UShort = 18u

const val PSINJECT_EOF: UShort = 19u

const val PSINJECT_ENDSTREAM: UShort = 20u

const val PSINJECT_DOCUMENTPROCESSCOLORSATEND: UShort = 21u

const val PSINJECT_PAGENUMBER: UShort = 100u

const val PSINJECT_BEGINPAGESETUP: UShort = 101u

const val PSINJECT_ENDPAGESETUP: UShort = 102u

const val PSINJECT_PAGETRAILER: UShort = 103u

const val PSINJECT_PLATECOLOR: UShort = 104u

const val PSINJECT_SHOWPAGE: UShort = 105u

const val PSINJECT_PAGEBBOX: UShort = 106u

const val PSINJECT_ENDPAGECOMMENTS: UShort = 107u

const val PSINJECT_VMSAVE: UShort = 200u

const val PSINJECT_VMRESTORE: UShort = 201u

class XPS_COLOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    class XPS_COLOR_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(40, 4)

        class _sRGB_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var alpha: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var red: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var green: UByte
                get() = memberAt<UByteVar>(2L).value
                set(value) {
                    memberAt<UByteVar>(2L).value = value
                }
            var blue: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        class _scRGB_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 4)

            var alpha: Float
                get() = memberAt<FloatVar>(0L).value
                set(value) {
                    memberAt<FloatVar>(0L).value = value
                }
            var red: Float
                get() = memberAt<FloatVar>(4L).value
                set(value) {
                    memberAt<FloatVar>(4L).value = value
                }
            var green: Float
                get() = memberAt<FloatVar>(8L).value
                set(value) {
                    memberAt<FloatVar>(8L).value = value
                }
            var blue: Float
                get() = memberAt<FloatVar>(12L).value
                set(value) {
                    memberAt<FloatVar>(12L).value = value
                }
        }

        class _context_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(40, 4)

            var channelCount: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            val channels: CPointer<FloatVar> get() = arrayMemberAt(4L)
        }

        val sRGB: _sRGB_e__Struct get() = memberAt(0L)
        val scRGB: _scRGB_e__Struct get() = memberAt(0L)
        val context: _context_e__Struct get() = memberAt(0L)
    }

    var colorType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val value: XPS_COLOR_VALUE get() = memberAt(4L)
}

typealias XPS_COLOR_INTERPOLATION = Int

const val XPS_COLOR_INTERPOLATION_SCRGBLINEAR: Int = 1

const val XPS_COLOR_INTERPOLATION_SRGBLINEAR: Int = 2

typealias XPS_COLOR_TYPE = Int

const val XPS_COLOR_TYPE_SRGB: Int = 1

const val XPS_COLOR_TYPE_SCRGB: Int = 2

const val XPS_COLOR_TYPE_CONTEXT: Int = 3

class XPS_DASH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var length: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var gap: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

typealias XPS_DASH_CAP = Int

const val XPS_DASH_CAP_FLAT: Int = 1

const val XPS_DASH_CAP_ROUND: Int = 2

const val XPS_DASH_CAP_SQUARE: Int = 3

const val XPS_DASH_CAP_TRIANGLE: Int = 4

typealias XPS_DOCUMENT_TYPE = Int

const val XPS_DOCUMENT_TYPE_UNSPECIFIED: Int = 1

const val XPS_DOCUMENT_TYPE_XPS: Int = 2

const val XPS_DOCUMENT_TYPE_OPENXPS: Int = 3

typealias XPS_FILL_RULE = Int

const val XPS_FILL_RULE_EVENODD: Int = 1

const val XPS_FILL_RULE_NONZERO: Int = 2

typealias XPS_FONT_EMBEDDING = Int

const val XPS_FONT_EMBEDDING_NORMAL: Int = 1

const val XPS_FONT_EMBEDDING_OBFUSCATED: Int = 2

const val XPS_FONT_EMBEDDING_RESTRICTED: Int = 3

const val XPS_FONT_EMBEDDING_RESTRICTED_UNOBFUSCATED: Int = 4

class XPS_GLYPH_INDEX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var index: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var advanceWidth: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var horizontalOffset: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var verticalOffset: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

class XPS_GLYPH_MAPPING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var unicodeStringStart: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var unicodeStringLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var glyphIndicesStart: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var glyphIndicesLength: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
}

typealias XPS_IMAGE_TYPE = Int

const val XPS_IMAGE_TYPE_JPEG: Int = 1

const val XPS_IMAGE_TYPE_PNG: Int = 2

const val XPS_IMAGE_TYPE_TIFF: Int = 3

const val XPS_IMAGE_TYPE_WDP: Int = 4

const val XPS_IMAGE_TYPE_JXR: Int = 5

typealias XPS_INTERLEAVING = Int

const val XPS_INTERLEAVING_OFF: Int = 1

const val XPS_INTERLEAVING_ON: Int = 2

typealias XPS_LINE_CAP = Int

const val XPS_LINE_CAP_FLAT: Int = 1

const val XPS_LINE_CAP_ROUND: Int = 2

const val XPS_LINE_CAP_SQUARE: Int = 3

const val XPS_LINE_CAP_TRIANGLE: Int = 4

typealias XPS_LINE_JOIN = Int

const val XPS_LINE_JOIN_MITER: Int = 1

const val XPS_LINE_JOIN_BEVEL: Int = 2

const val XPS_LINE_JOIN_ROUND: Int = 3

class XPS_MATRIX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var m11: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var m12: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
    var m21: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var m22: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
    var m31: Float
        get() = memberAt<FloatVar>(16L).value
        set(value) {
            memberAt<FloatVar>(16L).value = value
        }
    var m32: Float
        get() = memberAt<FloatVar>(20L).value
        set(value) {
            memberAt<FloatVar>(20L).value = value
        }
}

typealias XPS_OBJECT_TYPE = Int

const val XPS_OBJECT_TYPE_CANVAS: Int = 1

const val XPS_OBJECT_TYPE_GLYPHS: Int = 2

const val XPS_OBJECT_TYPE_PATH: Int = 3

const val XPS_OBJECT_TYPE_MATRIX_TRANSFORM: Int = 4

const val XPS_OBJECT_TYPE_GEOMETRY: Int = 5

const val XPS_OBJECT_TYPE_SOLID_COLOR_BRUSH: Int = 6

const val XPS_OBJECT_TYPE_IMAGE_BRUSH: Int = 7

const val XPS_OBJECT_TYPE_LINEAR_GRADIENT_BRUSH: Int = 8

const val XPS_OBJECT_TYPE_RADIAL_GRADIENT_BRUSH: Int = 9

const val XPS_OBJECT_TYPE_VISUAL_BRUSH: Int = 10

class XPS_POINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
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

class XPS_RECT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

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
    var width: Float
        get() = memberAt<FloatVar>(8L).value
        set(value) {
            memberAt<FloatVar>(8L).value = value
        }
    var height: Float
        get() = memberAt<FloatVar>(12L).value
        set(value) {
            memberAt<FloatVar>(12L).value = value
        }
}

typealias XPS_SEGMENT_STROKE_PATTERN = Int

const val XPS_SEGMENT_STROKE_PATTERN_ALL: Int = 1

const val XPS_SEGMENT_STROKE_PATTERN_NONE: Int = 2

const val XPS_SEGMENT_STROKE_PATTERN_MIXED: Int = 3

typealias XPS_SEGMENT_TYPE = Int

const val XPS_SEGMENT_TYPE_ARC_LARGE_CLOCKWISE: Int = 1

const val XPS_SEGMENT_TYPE_ARC_LARGE_COUNTERCLOCKWISE: Int = 2

const val XPS_SEGMENT_TYPE_ARC_SMALL_CLOCKWISE: Int = 3

const val XPS_SEGMENT_TYPE_ARC_SMALL_COUNTERCLOCKWISE: Int = 4

const val XPS_SEGMENT_TYPE_BEZIER: Int = 5

const val XPS_SEGMENT_TYPE_LINE: Int = 6

const val XPS_SEGMENT_TYPE_QUADRATIC_BEZIER: Int = 7

typealias XPS_SIGNATURE_STATUS = Int

const val XPS_SIGNATURE_STATUS_INCOMPLIANT: Int = 1

const val XPS_SIGNATURE_STATUS_INCOMPLETE: Int = 2

const val XPS_SIGNATURE_STATUS_BROKEN: Int = 3

const val XPS_SIGNATURE_STATUS_QUESTIONABLE: Int = 4

const val XPS_SIGNATURE_STATUS_VALID: Int = 5

typealias XPS_SIGN_FLAGS = Int

const val XPS_SIGN_FLAGS_NONE: Int = 0

const val XPS_SIGN_FLAGS_IGNORE_MARKUP_COMPATIBILITY: Int = 1

typealias XPS_SIGN_POLICY = Int

const val XPS_SIGN_POLICY_NONE: Int = 0

const val XPS_SIGN_POLICY_CORE_PROPERTIES: Int = 1

const val XPS_SIGN_POLICY_SIGNATURE_RELATIONSHIPS: Int = 2

const val XPS_SIGN_POLICY_PRINT_TICKET: Int = 4

const val XPS_SIGN_POLICY_DISCARD_CONTROL: Int = 8

const val XPS_SIGN_POLICY_ALL: Int = 15

class XPS_SIZE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var width: Float
        get() = memberAt<FloatVar>(0L).value
        set(value) {
            memberAt<FloatVar>(0L).value = value
        }
    var height: Float
        get() = memberAt<FloatVar>(4L).value
        set(value) {
            memberAt<FloatVar>(4L).value = value
        }
}

typealias XPS_SPREAD_METHOD = Int

const val XPS_SPREAD_METHOD_PAD: Int = 1

const val XPS_SPREAD_METHOD_REFLECT: Int = 2

const val XPS_SPREAD_METHOD_REPEAT: Int = 3

typealias XPS_STYLE_SIMULATION = Int

const val XPS_STYLE_SIMULATION_NONE: Int = 1

const val XPS_STYLE_SIMULATION_ITALIC: Int = 2

const val XPS_STYLE_SIMULATION_BOLD: Int = 3

const val XPS_STYLE_SIMULATION_BOLDITALIC: Int = 4

typealias XPS_THUMBNAIL_SIZE = Int

const val XPS_THUMBNAIL_SIZE_VERYSMALL: Int = 1

const val XPS_THUMBNAIL_SIZE_SMALL: Int = 2

const val XPS_THUMBNAIL_SIZE_MEDIUM: Int = 3

const val XPS_THUMBNAIL_SIZE_LARGE: Int = 4

typealias XPS_TILE_MODE = Int

const val XPS_TILE_MODE_NONE: Int = 1

const val XPS_TILE_MODE_TILE: Int = 2

const val XPS_TILE_MODE_FLIPX: Int = 3

const val XPS_TILE_MODE_FLIPY: Int = 4

const val XPS_TILE_MODE_FLIPXY: Int = 5

val XpsOMObjectFactory: CValue<GUID> get() = guidOf(0xe974d26du, 0x3d9bu, 0x4d47u, 0x88cc3872f2dc3585uL)

val XpsOMThumbnailGenerator: CValue<GUID> get() = guidOf(0x7e4a23e2u, 0xb969u, 0x4761u, 0xbe351a8ced58e323uL)

val XpsSignatureManager: CValue<GUID> get() = guidOf(0xb0c43320u, 0x2315u, 0x44a2u, 0xb70a0943a140a8eeuL)

