@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.tpmbaseservices

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(15)

const val TBS_CONTEXT_VERSION_ONE: UInt = 0x1u

const val TBS_SUCCESS: UInt = 0x0u

const val TBS_OWNERAUTH_TYPE_FULL: UInt = 0x1u

const val TBS_OWNERAUTH_TYPE_ADMIN: UInt = 0x2u

const val TBS_OWNERAUTH_TYPE_USER: UInt = 0x3u

const val TBS_OWNERAUTH_TYPE_ENDORSEMENT: UInt = 0x4u

const val TBS_OWNERAUTH_TYPE_ENDORSEMENT_20: UInt = 0xcu

const val TBS_OWNERAUTH_TYPE_STORAGE_20: UInt = 0xdu

const val TBS_CONTEXT_VERSION_TWO: UInt = 0x2u

const val TPM_WNF_INFO_CLEAR_SUCCESSFUL: UInt = 0x1u

const val TPM_WNF_INFO_OWNERSHIP_SUCCESSFUL: UInt = 0x2u

const val TPM_WNF_INFO_NO_REBOOT_REQUIRED: UInt = 0x1u

const val TPM_VERSION_UNKNOWN: UInt = 0x0u

const val TPM_VERSION_12: UInt = 0x1u

const val TPM_VERSION_20: UInt = 0x2u

const val TPM_IFTYPE_UNKNOWN: UInt = 0x0u

const val TPM_IFTYPE_1: UInt = 0x1u

const val TPM_IFTYPE_TRUSTZONE: UInt = 0x2u

const val TPM_IFTYPE_HW: UInt = 0x3u

const val TPM_IFTYPE_EMULATOR: UInt = 0x4u

const val TPM_IFTYPE_SPB: UInt = 0x5u

const val TBS_TCGLOG_SRTM_CURRENT: UInt = 0x0u

const val TBS_TCGLOG_DRTM_CURRENT: UInt = 0x1u

const val TBS_TCGLOG_SRTM_BOOT: UInt = 0x2u

const val TBS_TCGLOG_SRTM_RESUME: UInt = 0x3u

const val TBS_TCGLOG_DRTM_BOOT: UInt = 0x4u

const val TBS_TCGLOG_DRTM_RESUME: UInt = 0x5u

fun Tbsi_Context_Create(pContextParams: CPointer<*>?, phContext: CPointer<*>?): UInt = proc(procs, 0, "tbs.dll", "Tbsi_Context_Create").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pContextParams), address(phContext)).toUInt()

fun Tbsi_Context_Create(pContextParams: CValuesRef<*>?, phContext: CValuesRef<*>?): UInt = memScoped { Tbsi_Context_Create(pContextParams?.getPointer(this), phContext?.getPointer(this)) }

fun Tbsi_Tpm_Vendor_Maintenance_Mode(pContextParams: CPointer<*>?, phContext: CPointer<*>?): UInt = proc(procs, 1, "tbs.dll", "Tbsi_Tpm_Vendor_Maintenance_Mode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pContextParams), address(phContext)).toUInt()

fun Tbsi_Tpm_Vendor_Maintenance_Mode(pContextParams: CValuesRef<*>?, phContext: CValuesRef<*>?): UInt = memScoped { Tbsi_Tpm_Vendor_Maintenance_Mode(pContextParams?.getPointer(this), phContext?.getPointer(this)) }

fun Tbsip_Context_Close(hContext: CPointer<*>?): UInt = proc(procs, 2, "tbs.dll", "Tbsip_Context_Close").toCPointer<CFunction<(Long) -> Int>>()!!(address(hContext)).toUInt()

fun Tbsip_Context_Close(hContext: CValuesRef<*>?): UInt = memScoped { Tbsip_Context_Close(hContext?.getPointer(this)) }

fun Tbsip_Submit_Command(hContext: CPointer<*>?, Locality: UInt, Priority: UInt, pabCommand: CPointer<*>?, cbCommand: UInt, pabResult: CPointer<*>?, pcbResult: CPointer<*>?): UInt = proc(procs, 3, "tbs.dll", "Tbsip_Submit_Command").toCPointer<CFunction<(Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(hContext), Locality.toInt(), Priority.toInt(), address(pabCommand), cbCommand.toInt(), address(pabResult), address(pcbResult)).toUInt()

fun Tbsip_Submit_Command(hContext: CValuesRef<*>?, Locality: UInt, Priority: UInt, pabCommand: CValuesRef<*>?, cbCommand: UInt, pabResult: CValuesRef<*>?, pcbResult: CValuesRef<*>?): UInt = memScoped { Tbsip_Submit_Command(hContext?.getPointer(this), Locality, Priority, pabCommand?.getPointer(this), cbCommand, pabResult?.getPointer(this), pcbResult?.getPointer(this)) }

fun Tbsip_Cancel_Commands(hContext: CPointer<*>?): UInt = proc(procs, 4, "tbs.dll", "Tbsip_Cancel_Commands").toCPointer<CFunction<(Long) -> Int>>()!!(address(hContext)).toUInt()

fun Tbsip_Cancel_Commands(hContext: CValuesRef<*>?): UInt = memScoped { Tbsip_Cancel_Commands(hContext?.getPointer(this)) }

fun Tbsi_Physical_Presence_Command(hContext: CPointer<*>?, pabInput: CPointer<*>?, cbInput: UInt, pabOutput: CPointer<*>?, pcbOutput: CPointer<*>?): UInt = proc(procs, 5, "tbs.dll", "Tbsi_Physical_Presence_Command").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hContext), address(pabInput), cbInput.toInt(), address(pabOutput), address(pcbOutput)).toUInt()

fun Tbsi_Physical_Presence_Command(hContext: CValuesRef<*>?, pabInput: CValuesRef<*>?, cbInput: UInt, pabOutput: CValuesRef<*>?, pcbOutput: CValuesRef<*>?): UInt = memScoped { Tbsi_Physical_Presence_Command(hContext?.getPointer(this), pabInput?.getPointer(this), cbInput, pabOutput?.getPointer(this), pcbOutput?.getPointer(this)) }

fun Tbsi_Get_TCG_Log(hContext: CPointer<*>?, pOutputBuf: CPointer<*>?, pOutputBufLen: CPointer<*>?): UInt = proc(procs, 6, "tbs.dll", "Tbsi_Get_TCG_Log").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hContext), address(pOutputBuf), address(pOutputBufLen)).toUInt()

fun Tbsi_Get_TCG_Log(hContext: CValuesRef<*>?, pOutputBuf: CValuesRef<*>?, pOutputBufLen: CValuesRef<*>?): UInt = memScoped { Tbsi_Get_TCG_Log(hContext?.getPointer(this), pOutputBuf?.getPointer(this), pOutputBufLen?.getPointer(this)) }

fun Tbsi_GetDeviceInfo(Size: UInt, Info: CPointer<*>?): UInt = proc(procs, 7, "tbs.dll", "Tbsi_GetDeviceInfo").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Size.toInt(), address(Info)).toUInt()

fun Tbsi_GetDeviceInfo(Size: UInt, Info: CValuesRef<*>?): UInt = memScoped { Tbsi_GetDeviceInfo(Size, Info?.getPointer(this)) }

fun Tbsi_Get_OwnerAuth(hContext: CPointer<*>?, ownerauthType: UInt, pOutputBuf: CPointer<*>?, pOutputBufLen: CPointer<*>?): UInt = proc(procs, 8, "tbs.dll", "Tbsi_Get_OwnerAuth").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hContext), ownerauthType.toInt(), address(pOutputBuf), address(pOutputBufLen)).toUInt()

fun Tbsi_Get_OwnerAuth(hContext: CValuesRef<*>?, ownerauthType: UInt, pOutputBuf: CValuesRef<*>?, pOutputBufLen: CValuesRef<*>?): UInt = memScoped { Tbsi_Get_OwnerAuth(hContext?.getPointer(this), ownerauthType, pOutputBuf?.getPointer(this), pOutputBufLen?.getPointer(this)) }

fun Tbsi_Revoke_Attestation(): UInt = proc(procs, 9, "tbs.dll", "Tbsi_Revoke_Attestation").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun GetDeviceID(pbWindowsAIK: CPointer<*>?, cbWindowsAIK: UInt, pcbResult: CPointer<*>?, pfProtectedByTPM: CPointer<*>?): Int = proc(procs, 10, "tbs.dll", "GetDeviceID").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pbWindowsAIK), cbWindowsAIK.toInt(), address(pcbResult), address(pfProtectedByTPM))

fun GetDeviceID(pbWindowsAIK: CValuesRef<*>?, cbWindowsAIK: UInt, pcbResult: CValuesRef<*>?, pfProtectedByTPM: CValuesRef<*>?): Int = memScoped { GetDeviceID(pbWindowsAIK?.getPointer(this), cbWindowsAIK, pcbResult?.getPointer(this), pfProtectedByTPM?.getPointer(this)) }

fun GetDeviceIDString(pszWindowsAIK: CPointer<*>?, cchWindowsAIK: UInt, pcchResult: CPointer<*>?, pfProtectedByTPM: CPointer<*>?): Int = proc(procs, 11, "tbs.dll", "GetDeviceIDString").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(pszWindowsAIK), cchWindowsAIK.toInt(), address(pcchResult), address(pfProtectedByTPM))

fun GetDeviceIDString(pszWindowsAIK: CValuesRef<*>?, cchWindowsAIK: UInt, pcchResult: CValuesRef<*>?, pfProtectedByTPM: CValuesRef<*>?): Int = memScoped { GetDeviceIDString(pszWindowsAIK?.getPointer(this), cchWindowsAIK, pcchResult?.getPointer(this), pfProtectedByTPM?.getPointer(this)) }

fun Tbsi_Create_Windows_Key(keyHandle: UInt): UInt = proc(procs, 12, "tbs.dll", "Tbsi_Create_Windows_Key").toCPointer<CFunction<(Int) -> Int>>()!!(keyHandle.toInt()).toUInt()

fun Tbsi_Get_TCG_Log_Ex(logType: UInt, pbOutput: CPointer<*>?, pcbOutput: CPointer<*>?): UInt = proc(procs, 13, "tbs.dll", "Tbsi_Get_TCG_Log_Ex").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(logType.toInt(), address(pbOutput), address(pcbOutput)).toUInt()

fun Tbsi_Get_TCG_Log_Ex(logType: UInt, pbOutput: CValuesRef<*>?, pcbOutput: CValuesRef<*>?): UInt = memScoped { Tbsi_Get_TCG_Log_Ex(logType, pbOutput?.getPointer(this), pcbOutput?.getPointer(this)) }

fun Tbsi_Is_Tpm_Present(): Int = proc(procs, 14, "tbs.dll", "Tbsi_Is_Tpm_Present").toCPointer<CFunction<() -> Int>>()!!()

typealias TBS_COMMAND_LOCALITY = UInt

const val TBS_COMMAND_LOCALITY_ZERO: UInt = 0x0u

const val TBS_COMMAND_LOCALITY_ONE: UInt = 0x1u

const val TBS_COMMAND_LOCALITY_TWO: UInt = 0x2u

const val TBS_COMMAND_LOCALITY_THREE: UInt = 0x3u

const val TBS_COMMAND_LOCALITY_FOUR: UInt = 0x4u

typealias TBS_COMMAND_PRIORITY = UInt

const val TBS_COMMAND_PRIORITY_LOW: UInt = 0x64u

const val TBS_COMMAND_PRIORITY_NORMAL: UInt = 0xc8u

const val TBS_COMMAND_PRIORITY_SYSTEM: UInt = 0x190u

const val TBS_COMMAND_PRIORITY_HIGH: UInt = 0x12cu

const val TBS_COMMAND_PRIORITY_MAX: UInt = 0x80000000u

class TBS_CONTEXT_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class TBS_CONTEXT_PARAMS2(rawPtr: NativePtr) : CStructVar(rawPtr) {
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
        var asUINT32: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

class TPM_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var structVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var tpmVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var tpmInterfaceType: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var tpmImpRevision: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class TPM_WNF_PROVISIONING(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var status: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val message: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

