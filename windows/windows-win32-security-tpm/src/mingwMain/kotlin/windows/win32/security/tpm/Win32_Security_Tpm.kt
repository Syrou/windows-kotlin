@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.tpm

import kotlinx.cinterop.*
import windows.runtime.*

const val TPMVSC_DEFAULT_ADMIN_ALGORITHM_ID: UInt = 0x82u

private fun abiITpmVirtualSmartCardManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: UInt, a10: Int, a11: CPointer<*>?, a12: CPointer<*>?, a13: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6), a7.toInt(), address(a8), a9.toInt(), a10, address(a11), address(a12), address(a13))

private fun abiITpmVirtualSmartCardManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ITpmVirtualSmartCardManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateVirtualSmartCard(pszFriendlyName: CPointer<*>?, bAdminAlgId: UByte, pbAdminKey: CPointer<*>?, cbAdminKey: UInt, pbAdminKcv: CPointer<*>?, cbAdminKcv: UInt, pbPuk: CPointer<*>?, cbPuk: UInt, pbPin: CPointer<*>?, cbPin: UInt, fGenerate: Int, pStatusCallback: CPointer<*>?, ppszInstanceId: CPointer<*>?, pfNeedReboot: CPointer<*>?): Int = checkHresult(abiITpmVirtualSmartCardManager_3(ptr, pszFriendlyName, bAdminAlgId, pbAdminKey, cbAdminKey, pbAdminKcv, cbAdminKcv, pbPuk, cbPuk, pbPin, cbPin, fGenerate, pStatusCallback, ppszInstanceId, pfNeedReboot))
    fun CreateVirtualSmartCard(pszFriendlyName: CValuesRef<*>?, bAdminAlgId: UByte, pbAdminKey: CValuesRef<*>?, cbAdminKey: UInt, pbAdminKcv: CValuesRef<*>?, cbAdminKcv: UInt, pbPuk: CValuesRef<*>?, cbPuk: UInt, pbPin: CValuesRef<*>?, cbPin: UInt, fGenerate: Int, pStatusCallback: CValuesRef<*>?, ppszInstanceId: CValuesRef<*>?, pfNeedReboot: CValuesRef<*>?): Int = memScoped { CreateVirtualSmartCard(pszFriendlyName?.getPointer(this), bAdminAlgId, pbAdminKey?.getPointer(this), cbAdminKey, pbAdminKcv?.getPointer(this), cbAdminKcv, pbPuk?.getPointer(this), cbPuk, pbPin?.getPointer(this), cbPin, fGenerate, pStatusCallback?.getPointer(this), ppszInstanceId?.getPointer(this), pfNeedReboot?.getPointer(this)) }
    fun DestroyVirtualSmartCard(pszInstanceId: CPointer<*>?, pStatusCallback: CPointer<*>?, pfNeedReboot: CPointer<*>?): Int = checkHresult(abiITpmVirtualSmartCardManager_4(ptr, pszInstanceId, pStatusCallback, pfNeedReboot))
    fun DestroyVirtualSmartCard(pszInstanceId: CValuesRef<*>?, pStatusCallback: CValuesRef<*>?, pfNeedReboot: CValuesRef<*>?): Int = memScoped { DestroyVirtualSmartCard(pszInstanceId?.getPointer(this), pStatusCallback?.getPointer(this), pfNeedReboot?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x112b1dffu, 0xd9dcu, 0x41f7u, 0x869fd67fee7cb591uL)
    }
}

interface ITpmVirtualSmartCardManagerImpl {
    fun CreateVirtualSmartCard(pszFriendlyName: COpaquePointer?, bAdminAlgId: UByte, pbAdminKey: COpaquePointer?, cbAdminKey: UInt, pbAdminKcv: COpaquePointer?, cbAdminKcv: UInt, pbPuk: COpaquePointer?, cbPuk: UInt, pbPin: COpaquePointer?, cbPin: UInt, fGenerate: Int, pStatusCallback: COpaquePointer?, ppszInstanceId: COpaquePointer?, pfNeedReboot: COpaquePointer?): Int
    fun DestroyVirtualSmartCard(pszInstanceId: COpaquePointer?, pStatusCallback: COpaquePointer?, pfNeedReboot: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x112b1dffu, 0xd9dcu, 0x41f7u, 0x869fd67fee7cb591uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x112b1dffu, 0xd9dcu, 0x41f7u, 0x869fd67fee7cb591uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: UInt, a10: Int, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer? -> implemented(self) { (it as ITpmVirtualSmartCardManagerImpl).CreateVirtualSmartCard(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITpmVirtualSmartCardManagerImpl).DestroyVirtualSmartCard(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiITpmVirtualSmartCardManager2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: UInt, a10: CPointer<*>?, a11: UInt, a12: Int, a13: CPointer<*>?, a14: CPointer<*>?, a15: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int, Long, Int, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6), a7.toInt(), address(a8), a9.toInt(), address(a10), a11.toInt(), a12, address(a13), address(a14), address(a15))

open class ITpmVirtualSmartCardManager2(ptr: COpaquePointer) : ITpmVirtualSmartCardManager(ptr) {
    fun CreateVirtualSmartCardWithPinPolicy(pszFriendlyName: CPointer<*>?, bAdminAlgId: UByte, pbAdminKey: CPointer<*>?, cbAdminKey: UInt, pbAdminKcv: CPointer<*>?, cbAdminKcv: UInt, pbPuk: CPointer<*>?, cbPuk: UInt, pbPin: CPointer<*>?, cbPin: UInt, pbPinPolicy: CPointer<*>?, cbPinPolicy: UInt, fGenerate: Int, pStatusCallback: CPointer<*>?, ppszInstanceId: CPointer<*>?, pfNeedReboot: CPointer<*>?): Int = checkHresult(abiITpmVirtualSmartCardManager2_5(ptr, pszFriendlyName, bAdminAlgId, pbAdminKey, cbAdminKey, pbAdminKcv, cbAdminKcv, pbPuk, cbPuk, pbPin, cbPin, pbPinPolicy, cbPinPolicy, fGenerate, pStatusCallback, ppszInstanceId, pfNeedReboot))
    fun CreateVirtualSmartCardWithPinPolicy(pszFriendlyName: CValuesRef<*>?, bAdminAlgId: UByte, pbAdminKey: CValuesRef<*>?, cbAdminKey: UInt, pbAdminKcv: CValuesRef<*>?, cbAdminKcv: UInt, pbPuk: CValuesRef<*>?, cbPuk: UInt, pbPin: CValuesRef<*>?, cbPin: UInt, pbPinPolicy: CValuesRef<*>?, cbPinPolicy: UInt, fGenerate: Int, pStatusCallback: CValuesRef<*>?, ppszInstanceId: CValuesRef<*>?, pfNeedReboot: CValuesRef<*>?): Int = memScoped { CreateVirtualSmartCardWithPinPolicy(pszFriendlyName?.getPointer(this), bAdminAlgId, pbAdminKey?.getPointer(this), cbAdminKey, pbAdminKcv?.getPointer(this), cbAdminKcv, pbPuk?.getPointer(this), cbPuk, pbPin?.getPointer(this), cbPin, pbPinPolicy?.getPointer(this), cbPinPolicy, fGenerate, pStatusCallback?.getPointer(this), ppszInstanceId?.getPointer(this), pfNeedReboot?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdf8a2b9u, 0x2deu, 0x47f4u, 0xbc26aa85ab5e5267uL)
    }
}

interface ITpmVirtualSmartCardManager2Impl : ITpmVirtualSmartCardManagerImpl {
    fun CreateVirtualSmartCardWithPinPolicy(pszFriendlyName: COpaquePointer?, bAdminAlgId: UByte, pbAdminKey: COpaquePointer?, cbAdminKey: UInt, pbAdminKcv: COpaquePointer?, cbAdminKcv: UInt, pbPuk: COpaquePointer?, cbPuk: UInt, pbPin: COpaquePointer?, cbPin: UInt, pbPinPolicy: COpaquePointer?, cbPinPolicy: UInt, fGenerate: Int, pStatusCallback: COpaquePointer?, ppszInstanceId: COpaquePointer?, pfNeedReboot: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfdf8a2b9u, 0x2deu, 0x47f4u, 0xbc26aa85ab5e5267uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfdf8a2b9u, 0x2deu, 0x47f4u, 0xbc26aa85ab5e5267uL), guidOf(0x112b1dffu, 0xd9dcu, 0x41f7u, 0x869fd67fee7cb591uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: UInt, a10: Int, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer? -> implemented(self) { (it as ITpmVirtualSmartCardManager2Impl).CreateVirtualSmartCard(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITpmVirtualSmartCardManager2Impl).DestroyVirtualSmartCard(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: UInt, a10: COpaquePointer?, a11: UInt, a12: Int, a13: COpaquePointer?, a14: COpaquePointer?, a15: COpaquePointer? -> implemented(self) { (it as ITpmVirtualSmartCardManager2Impl).CreateVirtualSmartCardWithPinPolicy(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15) } },
            ))
        }
    }
}

private fun abiITpmVirtualSmartCardManager3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: UInt, a10: CPointer<*>?, a11: UInt, a12: Int, a13: Int, a14: CPointer<*>?, a15: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int, Long, Int, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6), a7.toInt(), address(a8), a9.toInt(), address(a10), a11.toInt(), a12, a13, address(a14), address(a15))

open class ITpmVirtualSmartCardManager3(ptr: COpaquePointer) : ITpmVirtualSmartCardManager2(ptr) {
    fun CreateVirtualSmartCardWithAttestation(pszFriendlyName: CPointer<*>?, bAdminAlgId: UByte, pbAdminKey: CPointer<*>?, cbAdminKey: UInt, pbAdminKcv: CPointer<*>?, cbAdminKcv: UInt, pbPuk: CPointer<*>?, cbPuk: UInt, pbPin: CPointer<*>?, cbPin: UInt, pbPinPolicy: CPointer<*>?, cbPinPolicy: UInt, attestationType: Int, fGenerate: Int, pStatusCallback: CPointer<*>?, ppszInstanceId: CPointer<*>?): Int = checkHresult(abiITpmVirtualSmartCardManager3_6(ptr, pszFriendlyName, bAdminAlgId, pbAdminKey, cbAdminKey, pbAdminKcv, cbAdminKcv, pbPuk, cbPuk, pbPin, cbPin, pbPinPolicy, cbPinPolicy, attestationType, fGenerate, pStatusCallback, ppszInstanceId))
    fun CreateVirtualSmartCardWithAttestation(pszFriendlyName: CValuesRef<*>?, bAdminAlgId: UByte, pbAdminKey: CValuesRef<*>?, cbAdminKey: UInt, pbAdminKcv: CValuesRef<*>?, cbAdminKcv: UInt, pbPuk: CValuesRef<*>?, cbPuk: UInt, pbPin: CValuesRef<*>?, cbPin: UInt, pbPinPolicy: CValuesRef<*>?, cbPinPolicy: UInt, attestationType: Int, fGenerate: Int, pStatusCallback: CValuesRef<*>?, ppszInstanceId: CValuesRef<*>?): Int = memScoped { CreateVirtualSmartCardWithAttestation(pszFriendlyName?.getPointer(this), bAdminAlgId, pbAdminKey?.getPointer(this), cbAdminKey, pbAdminKcv?.getPointer(this), cbAdminKcv, pbPuk?.getPointer(this), cbPuk, pbPin?.getPointer(this), cbPin, pbPinPolicy?.getPointer(this), cbPinPolicy, attestationType, fGenerate, pStatusCallback?.getPointer(this), ppszInstanceId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c745a97u, 0xf375u, 0x4150u, 0xbe175950f694c699uL)
    }
}

interface ITpmVirtualSmartCardManager3Impl : ITpmVirtualSmartCardManager2Impl {
    fun CreateVirtualSmartCardWithAttestation(pszFriendlyName: COpaquePointer?, bAdminAlgId: UByte, pbAdminKey: COpaquePointer?, cbAdminKey: UInt, pbAdminKcv: COpaquePointer?, cbAdminKcv: UInt, pbPuk: COpaquePointer?, cbPuk: UInt, pbPin: COpaquePointer?, cbPin: UInt, pbPinPolicy: COpaquePointer?, cbPinPolicy: UInt, attestationType: Int, fGenerate: Int, pStatusCallback: COpaquePointer?, ppszInstanceId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c745a97u, 0xf375u, 0x4150u, 0xbe175950f694c699uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3c745a97u, 0xf375u, 0x4150u, 0xbe175950f694c699uL), guidOf(0xfdf8a2b9u, 0x2deu, 0x47f4u, 0xbc26aa85ab5e5267uL), guidOf(0x112b1dffu, 0xd9dcu, 0x41f7u, 0x869fd67fee7cb591uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: UInt, a10: Int, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer? -> implemented(self) { (it as ITpmVirtualSmartCardManager3Impl).CreateVirtualSmartCard(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ITpmVirtualSmartCardManager3Impl).DestroyVirtualSmartCard(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: UInt, a10: COpaquePointer?, a11: UInt, a12: Int, a13: COpaquePointer?, a14: COpaquePointer?, a15: COpaquePointer? -> implemented(self) { (it as ITpmVirtualSmartCardManager3Impl).CreateVirtualSmartCardWithPinPolicy(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UByte, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: UInt, a10: COpaquePointer?, a11: UInt, a12: Int, a13: Int, a14: COpaquePointer?, a15: COpaquePointer? -> implemented(self) { (it as ITpmVirtualSmartCardManager3Impl).CreateVirtualSmartCardWithAttestation(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15) } },
            ))
        }
    }
}

private fun abiITpmVirtualSmartCardManagerStatusCallback_3(self: COpaquePointer?, a0: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITpmVirtualSmartCardManagerStatusCallback_4(self: COpaquePointer?, a0: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

open class ITpmVirtualSmartCardManagerStatusCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReportProgress(Status: Int): Int = checkHresult(abiITpmVirtualSmartCardManagerStatusCallback_3(ptr, Status))
    fun ReportError(Error: Int): Int = checkHresult(abiITpmVirtualSmartCardManagerStatusCallback_4(ptr, Error))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a1bb35fu, 0xabb8u, 0x451cu, 0xa1ae33d98f1bef4auL)
    }
}

interface ITpmVirtualSmartCardManagerStatusCallbackImpl {
    fun ReportProgress(Status: Int): Int
    fun ReportError(Error: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a1bb35fu, 0xabb8u, 0x451cu, 0xa1ae33d98f1bef4auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1a1bb35fu, 0xabb8u, 0x451cu, 0xa1ae33d98f1bef4auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITpmVirtualSmartCardManagerStatusCallbackImpl).ReportProgress(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ITpmVirtualSmartCardManagerStatusCallbackImpl).ReportError(a0) } },
            ))
        }
    }
}

val RemoteTpmVirtualSmartCardManager: CValue<GUID> get() = guidOf(0x152ea2a8u, 0x70dcu, 0x4c59u, 0x8b2a32aa3ca0dcacuL)

typealias TPMVSCMGR_ERROR = Int

const val TPMVSCMGR_ERROR_IMPERSONATION: Int = 0

const val TPMVSCMGR_ERROR_PIN_COMPLEXITY: Int = 1

const val TPMVSCMGR_ERROR_READER_COUNT_LIMIT: Int = 2

const val TPMVSCMGR_ERROR_TERMINAL_SERVICES_SESSION: Int = 3

const val TPMVSCMGR_ERROR_VTPMSMARTCARD_INITIALIZE: Int = 4

const val TPMVSCMGR_ERROR_VTPMSMARTCARD_CREATE: Int = 5

const val TPMVSCMGR_ERROR_VTPMSMARTCARD_DESTROY: Int = 6

const val TPMVSCMGR_ERROR_VGIDSSIMULATOR_INITIALIZE: Int = 7

const val TPMVSCMGR_ERROR_VGIDSSIMULATOR_CREATE: Int = 8

const val TPMVSCMGR_ERROR_VGIDSSIMULATOR_DESTROY: Int = 9

const val TPMVSCMGR_ERROR_VGIDSSIMULATOR_WRITE_PROPERTY: Int = 10

const val TPMVSCMGR_ERROR_VGIDSSIMULATOR_READ_PROPERTY: Int = 11

const val TPMVSCMGR_ERROR_VREADER_INITIALIZE: Int = 12

const val TPMVSCMGR_ERROR_VREADER_CREATE: Int = 13

const val TPMVSCMGR_ERROR_VREADER_DESTROY: Int = 14

const val TPMVSCMGR_ERROR_GENERATE_LOCATE_READER: Int = 15

const val TPMVSCMGR_ERROR_GENERATE_FILESYSTEM: Int = 16

const val TPMVSCMGR_ERROR_CARD_CREATE: Int = 17

const val TPMVSCMGR_ERROR_CARD_DESTROY: Int = 18

typealias TPMVSCMGR_STATUS = Int

const val TPMVSCMGR_STATUS_VTPMSMARTCARD_INITIALIZING: Int = 0

const val TPMVSCMGR_STATUS_VTPMSMARTCARD_CREATING: Int = 1

const val TPMVSCMGR_STATUS_VTPMSMARTCARD_DESTROYING: Int = 2

const val TPMVSCMGR_STATUS_VGIDSSIMULATOR_INITIALIZING: Int = 3

const val TPMVSCMGR_STATUS_VGIDSSIMULATOR_CREATING: Int = 4

const val TPMVSCMGR_STATUS_VGIDSSIMULATOR_DESTROYING: Int = 5

const val TPMVSCMGR_STATUS_VREADER_INITIALIZING: Int = 6

const val TPMVSCMGR_STATUS_VREADER_CREATING: Int = 7

const val TPMVSCMGR_STATUS_VREADER_DESTROYING: Int = 8

const val TPMVSCMGR_STATUS_GENERATE_WAITING: Int = 9

const val TPMVSCMGR_STATUS_GENERATE_AUTHENTICATING: Int = 10

const val TPMVSCMGR_STATUS_GENERATE_RUNNING: Int = 11

const val TPMVSCMGR_STATUS_CARD_CREATED: Int = 12

const val TPMVSCMGR_STATUS_CARD_DESTROYED: Int = 13

typealias TPMVSC_ATTESTATION_TYPE = Int

const val TPMVSC_ATTESTATION_NONE: Int = 0

const val TPMVSC_ATTESTATION_AIK_ONLY: Int = 1

const val TPMVSC_ATTESTATION_AIK_AND_CERTIFICATE: Int = 2

val TpmVirtualSmartCardManager: CValue<GUID> get() = guidOf(0x16a18e86u, 0x7f6eu, 0x4c20u, 0xad894ffc0db7a96auL)

