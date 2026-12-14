@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.configurationsnapin

import kotlinx.cinterop.*
import windows.runtime.*

val cNodetypeSceTemplateServices: CValue<GUID> get() = guidOf(0x24a7f717u, 0x1f0cu, 0x11d1u, 0xaffb00c04fb984f9uL)

val cNodetypeSceAnalysisServices: CValue<GUID> get() = guidOf(0x678050c7u, 0x1ff8u, 0x11d1u, 0xaffb00c04fb984f9uL)

val cNodetypeSceEventLog: CValue<GUID> get() = guidOf(0x2ce06698u, 0x4bf3u, 0x11d1u, 0x8c3000c04fb984f9uL)

const val SCESTATUS_SUCCESS: Int = 0

const val SCESTATUS_INVALID_PARAMETER: Int = 1

const val SCESTATUS_RECORD_NOT_FOUND: Int = 2

const val SCESTATUS_INVALID_DATA: Int = 3

const val SCESTATUS_OBJECT_EXIST: Int = 4

const val SCESTATUS_BUFFER_TOO_SMALL: Int = 5

const val SCESTATUS_PROFILE_NOT_FOUND: Int = 6

const val SCESTATUS_BAD_FORMAT: Int = 7

const val SCESTATUS_NOT_ENOUGH_RESOURCE: Int = 8

const val SCESTATUS_ACCESS_DENIED: Int = 9

const val SCESTATUS_CANT_DELETE: Int = 10

const val SCESTATUS_PREFIX_OVERFLOW: Int = 11

const val SCESTATUS_OTHER_ERROR: Int = 12

const val SCESTATUS_ALREADY_RUNNING: Int = 13

const val SCESTATUS_SERVICE_NOT_SUPPORT: Int = 14

const val SCESTATUS_MOD_NOT_FOUND: Int = 15

const val SCESTATUS_EXCEPTION_IN_SERVER: Int = 16

const val SCESTATUS_NO_TEMPLATE_GIVEN: Int = 17

const val SCESTATUS_NO_MAPPING: Int = 18

const val SCESTATUS_TRUST_FAIL: Int = 19

const val SCE_ROOT_PATH: String = "Software\\Microsoft\\Windows NT\\CurrentVersion\\SeCEdit"

const val SCESVC_ENUMERATION_MAX: Int = 100

const val struuidNodetypeSceTemplateServices: String = "{24a7f717-1f0c-11d1-affb-00c04fb984f9}"

const val lstruuidNodetypeSceTemplateServices: String = "{24a7f717-1f0c-11d1-affb-00c04fb984f9}"

const val struuidNodetypeSceAnalysisServices: String = "{678050c7-1ff8-11d1-affb-00c04fb984f9}"

const val lstruuidNodetypeSceAnalysisServices: String = "{678050c7-1ff8-11d1-affb-00c04fb984f9}"

const val struuidNodetypeSceEventLog: String = "{2ce06698-4bf3-11d1-8c30-00c04fb984f9}"

const val lstruuidNodetypeSceEventLog: String = "{2ce06698-4bf3-11d1-8c30-00c04fb984f9}"

const val CCF_SCESVC_ATTACHMENT: String = "CCF_SCESVC_ATTACHMENT"

const val CCF_SCESVC_ATTACHMENT_DATA: String = "CCF_SCESVC_ATTACHMENT_DATA"

private fun abiISceSvcAttachmentData_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISceSvcAttachmentData_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISceSvcAttachmentData_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceSvcAttachmentData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISceSvcAttachmentData(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetData(scesvcHandle: CPointer<*>?, sceType: Int, ppvData: CPointer<*>?, psceEnumHandle: CPointer<*>?): Int = checkHresult(abiISceSvcAttachmentData_3(ptr, scesvcHandle, sceType, ppvData, psceEnumHandle))
    fun GetData(scesvcHandle: CValuesRef<*>?, sceType: Int, ppvData: CValuesRef<*>?, psceEnumHandle: CValuesRef<*>?): Int = memScoped { GetData(scesvcHandle?.getPointer(this), sceType, ppvData?.getPointer(this), psceEnumHandle?.getPointer(this)) }
    fun Initialize(lpServiceName: CPointer<*>?, lpTemplateName: CPointer<*>?, lpSceSvcPersistInfo: CPointer<*>?, pscesvcHandle: CPointer<*>?): Int = checkHresult(abiISceSvcAttachmentData_4(ptr, lpServiceName, lpTemplateName, lpSceSvcPersistInfo, pscesvcHandle))
    fun Initialize(lpServiceName: CValuesRef<*>?, lpTemplateName: CValuesRef<*>?, lpSceSvcPersistInfo: CValuesRef<*>?, pscesvcHandle: CValuesRef<*>?): Int = memScoped { Initialize(lpServiceName?.getPointer(this), lpTemplateName?.getPointer(this), lpSceSvcPersistInfo?.getPointer(this), pscesvcHandle?.getPointer(this)) }
    fun FreeBuffer(pvData: CPointer<*>?): Int = checkHresult(abiISceSvcAttachmentData_5(ptr, pvData))
    fun FreeBuffer(pvData: CValuesRef<*>?): Int = memScoped { FreeBuffer(pvData?.getPointer(this)) }
    fun CloseHandle(scesvcHandle: CPointer<*>?): Int = checkHresult(abiISceSvcAttachmentData_6(ptr, scesvcHandle))
    fun CloseHandle(scesvcHandle: CValuesRef<*>?): Int = memScoped { CloseHandle(scesvcHandle?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17c35fdeu, 0x200du, 0x11d1u, 0xaffb00c04fb984f9uL)
    }
}

interface ISceSvcAttachmentDataImpl {
    fun GetData(scesvcHandle: COpaquePointer?, sceType: Int, ppvData: COpaquePointer?, psceEnumHandle: COpaquePointer?): Int
    fun Initialize(lpServiceName: COpaquePointer?, lpTemplateName: COpaquePointer?, lpSceSvcPersistInfo: COpaquePointer?, pscesvcHandle: COpaquePointer?): Int
    fun FreeBuffer(pvData: COpaquePointer?): Int
    fun CloseHandle(scesvcHandle: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x17c35fdeu, 0x200du, 0x11d1u, 0xaffb00c04fb984f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x17c35fdeu, 0x200du, 0x11d1u, 0xaffb00c04fb984f9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISceSvcAttachmentDataImpl).GetData(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISceSvcAttachmentDataImpl).Initialize(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISceSvcAttachmentDataImpl).FreeBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISceSvcAttachmentDataImpl).CloseHandle(a0) } },
            ))
        }
    }
}

private fun abiISceSvcAttachmentPersistInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiISceSvcAttachmentPersistInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISceSvcAttachmentPersistInfo_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISceSvcAttachmentPersistInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Save(lpTemplateName: CPointer<*>?, scesvcHandle: CPointer<*>?, ppvData: CPointer<*>?, pbOverwriteAll: CPointer<*>?): Int = checkHresult(abiISceSvcAttachmentPersistInfo_3(ptr, lpTemplateName, scesvcHandle, ppvData, pbOverwriteAll))
    fun Save(lpTemplateName: CValuesRef<*>?, scesvcHandle: CValuesRef<*>?, ppvData: CValuesRef<*>?, pbOverwriteAll: CValuesRef<*>?): Int = memScoped { Save(lpTemplateName?.getPointer(this), scesvcHandle?.getPointer(this), ppvData?.getPointer(this), pbOverwriteAll?.getPointer(this)) }
    fun IsDirty(lpTemplateName: CPointer<*>?): Int = checkHresult(abiISceSvcAttachmentPersistInfo_4(ptr, lpTemplateName))
    fun IsDirty(lpTemplateName: CValuesRef<*>?): Int = memScoped { IsDirty(lpTemplateName?.getPointer(this)) }
    fun FreeBuffer(pvData: CPointer<*>?): Int = checkHresult(abiISceSvcAttachmentPersistInfo_5(ptr, pvData))
    fun FreeBuffer(pvData: CValuesRef<*>?): Int = memScoped { FreeBuffer(pvData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d90e0d0u, 0x200du, 0x11d1u, 0xaffb00c04fb984f9uL)
    }
}

interface ISceSvcAttachmentPersistInfoImpl {
    fun Save(lpTemplateName: COpaquePointer?, scesvcHandle: COpaquePointer?, ppvData: COpaquePointer?, pbOverwriteAll: COpaquePointer?): Int
    fun IsDirty(lpTemplateName: COpaquePointer?): Int
    fun FreeBuffer(pvData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d90e0d0u, 0x200du, 0x11d1u, 0xaffb00c04fb984f9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6d90e0d0u, 0x200du, 0x11d1u, 0xaffb00c04fb984f9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISceSvcAttachmentPersistInfoImpl).Save(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISceSvcAttachmentPersistInfoImpl).IsDirty(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISceSvcAttachmentPersistInfoImpl).FreeBuffer(a0) } },
            ))
        }
    }
}

class SCESVC_ANALYSIS_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Lines: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SCESVC_ANALYSIS_LINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ValueLen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SCESVC_CALLBACK_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var sceHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pfQueryInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pfSetInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pfFreeInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var pfLogInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class SCESVC_CONFIGURATION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Lines: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SCESVC_CONFIGURATION_LINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Key: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var ValueLen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias SCESVC_INFO_TYPE = Int

const val SceSvcConfigurationInfo: Int = 0

const val SceSvcMergedPolicyInfo: Int = 1

const val SceSvcAnalysisInfo: Int = 2

const val SceSvcInternalUse: Int = 3

typealias SCE_LOG_ERR_LEVEL = Int

const val SCE_LOG_LEVEL_ALWAYS: Int = 0

const val SCE_LOG_LEVEL_ERROR: Int = 1

const val SCE_LOG_LEVEL_DETAIL: Int = 2

const val SCE_LOG_LEVEL_DEBUG: Int = 3

