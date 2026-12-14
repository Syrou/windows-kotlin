@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.ui.legacywindowsenvironmentfeatures

import kotlinx.cinterop.*
import windows.runtime.*

const val EVCCBF_LASTNOTIFICATION: UInt = 0x1u

const val STATEBITS_FLAT: UInt = 0x1u

const val REC_S_IDIDTHEUPDATES: Int = 266240

const val REC_S_NOTCOMPLETE: Int = 266241

const val REC_S_NOTCOMPLETEBUTPROPAGATE: Int = 266242

const val REC_E_ABORTED: Int = -2147217408

const val REC_E_NOCALLBACK: Int = -2147217407

const val REC_E_NORESIDUES: Int = -2147217406

const val REC_E_TOODIFFERENT: Int = -2147217405

const val REC_E_INEEDTODOTHEUPDATES: Int = -2147217404

typealias EMPTY_VOLUME_CACHE_FLAGS = UInt

const val EVCF_HASSETTINGS: UInt = 0x1u

const val EVCF_ENABLEBYDEFAULT: UInt = 0x2u

const val EVCF_REMOVEFROMLIST: UInt = 0x4u

const val EVCF_ENABLEBYDEFAULT_AUTO: UInt = 0x8u

const val EVCF_DONTSHOWIFZERO: UInt = 0x10u

const val EVCF_SETTINGSMODE: UInt = 0x20u

const val EVCF_OUTOFDISKSPACE: UInt = 0x40u

const val EVCF_USERCONSENTOBTAINED: UInt = 0x80u

const val EVCF_SYSTEMAUTORUN: UInt = 0x100u

private fun abiIADesktopP2_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADesktopP2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIADesktopP2_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIADesktopP2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IADesktopP2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReReadWallpaper(): Int = checkHresult(abiIADesktopP2_3(ptr))
    fun GetADObjectFlags(pdwFlags: CPointer<*>?, dwMask: UInt): Int = checkHresult(abiIADesktopP2_4(ptr, pdwFlags, dwMask))
    fun GetADObjectFlags(pdwFlags: CValuesRef<*>?, dwMask: UInt): Int = memScoped { GetADObjectFlags(pdwFlags?.getPointer(this), dwMask) }
    fun UpdateAllDesktopSubscriptions(): Int = checkHresult(abiIADesktopP2_5(ptr))
    fun MakeDynamicChanges(pOleObj: CPointer<*>?): Int = checkHresult(abiIADesktopP2_6(ptr, pOleObj))
    fun MakeDynamicChanges(pOleObj: CValuesRef<*>?): Int = memScoped { MakeDynamicChanges(pOleObj?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb22754e2u, 0x4574u, 0x11d1u, 0x9888006097deacf9uL)
    }
}

interface IADesktopP2Impl {
    fun ReReadWallpaper(): Int
    fun GetADObjectFlags(pdwFlags: COpaquePointer?, dwMask: UInt): Int
    fun UpdateAllDesktopSubscriptions(): Int
    fun MakeDynamicChanges(pOleObj: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb22754e2u, 0x4574u, 0x11d1u, 0x9888006097deacf9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb22754e2u, 0x4574u, 0x11d1u, 0x9888006097deacf9uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADesktopP2Impl).ReReadWallpaper() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IADesktopP2Impl).GetADObjectFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IADesktopP2Impl).UpdateAllDesktopSubscriptions() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IADesktopP2Impl).MakeDynamicChanges(a0) } },
            ))
        }
    }
}

private fun abiIActiveDesktopP_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIActiveDesktopP_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIActiveDesktopP_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIActiveDesktopP_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

open class IActiveDesktopP(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetSafeMode(dwFlags: UInt): Int = checkHresult(abiIActiveDesktopP_3(ptr, dwFlags))
    fun EnsureUpdateHTML(): Int = checkHresult(abiIActiveDesktopP_4(ptr))
    fun SetScheme(pwszSchemeName: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIActiveDesktopP_5(ptr, pwszSchemeName, dwFlags))
    fun SetScheme(pwszSchemeName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SetScheme(pwszSchemeName?.getPointer(this), dwFlags) }
    fun GetScheme(pwszSchemeName: CPointer<*>?, pdwcchBuffer: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIActiveDesktopP_6(ptr, pwszSchemeName, pdwcchBuffer, dwFlags))
    fun GetScheme(pwszSchemeName: CValuesRef<*>?, pdwcchBuffer: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { GetScheme(pwszSchemeName?.getPointer(this), pdwcchBuffer?.getPointer(this), dwFlags) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52502ee0u, 0xec80u, 0x11d0u, 0x89ab00c04fc2972duL)
    }
}

interface IActiveDesktopPImpl {
    fun SetSafeMode(dwFlags: UInt): Int
    fun EnsureUpdateHTML(): Int
    fun SetScheme(pwszSchemeName: COpaquePointer?, dwFlags: UInt): Int
    fun GetScheme(pwszSchemeName: COpaquePointer?, pdwcchBuffer: COpaquePointer?, dwFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52502ee0u, 0xec80u, 0x11d0u, 0x89ab00c04fc2972duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x52502ee0u, 0xec80u, 0x11d0u, 0x89ab00c04fc2972duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IActiveDesktopPImpl).SetSafeMode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IActiveDesktopPImpl).EnsureUpdateHTML() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IActiveDesktopPImpl).SetScheme(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IActiveDesktopPImpl).GetScheme(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIBriefcaseInitiator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IBriefcaseInitiator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun IsMonikerInBriefcase(pmk: CPointer<*>?): Int = checkHresult(abiIBriefcaseInitiator_3(ptr, pmk))
    fun IsMonikerInBriefcase(pmk: CValuesRef<*>?): Int = memScoped { IsMonikerInBriefcase(pmk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99180164u, 0xda16u, 0x101au, 0x935c444553540000uL)
    }
}

interface IBriefcaseInitiatorImpl {
    fun IsMonikerInBriefcase(pmk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99180164u, 0xda16u, 0x101au, 0x935c444553540000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x99180164u, 0xda16u, 0x101au, 0x935c444553540000uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IBriefcaseInitiatorImpl).IsMonikerInBriefcase(a0) } },
            ))
        }
    }
}

private fun abiIEmptyVolumeCache_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIEmptyVolumeCache_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIEmptyVolumeCache_5(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIEmptyVolumeCache_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIEmptyVolumeCache_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IEmptyVolumeCache(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(hkRegKey: CPointer<*>?, pcwszVolume: CPointer<*>?, ppwszDisplayName: CPointer<*>?, ppwszDescription: CPointer<*>?, pdwFlags: CPointer<*>?): Int = checkHresult(abiIEmptyVolumeCache_3(ptr, hkRegKey, pcwszVolume, ppwszDisplayName, ppwszDescription, pdwFlags))
    fun Initialize(hkRegKey: CValuesRef<*>?, pcwszVolume: CValuesRef<*>?, ppwszDisplayName: CValuesRef<*>?, ppwszDescription: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { Initialize(hkRegKey?.getPointer(this), pcwszVolume?.getPointer(this), ppwszDisplayName?.getPointer(this), ppwszDescription?.getPointer(this), pdwFlags?.getPointer(this)) }
    fun GetSpaceUsed(pdwlSpaceUsed: CPointer<*>?, picb: CPointer<*>?): Int = checkHresult(abiIEmptyVolumeCache_4(ptr, pdwlSpaceUsed, picb))
    fun GetSpaceUsed(pdwlSpaceUsed: CValuesRef<*>?, picb: CValuesRef<*>?): Int = memScoped { GetSpaceUsed(pdwlSpaceUsed?.getPointer(this), picb?.getPointer(this)) }
    fun Purge(dwlSpaceToFree: ULong, picb: CPointer<*>?): Int = checkHresult(abiIEmptyVolumeCache_5(ptr, dwlSpaceToFree, picb))
    fun Purge(dwlSpaceToFree: ULong, picb: CValuesRef<*>?): Int = memScoped { Purge(dwlSpaceToFree, picb?.getPointer(this)) }
    fun ShowProperties(hwnd: CPointer<*>?): Int = checkHresult(abiIEmptyVolumeCache_6(ptr, hwnd))
    fun ShowProperties(hwnd: CValuesRef<*>?): Int = memScoped { ShowProperties(hwnd?.getPointer(this)) }
    fun Deactivate(pdwFlags: CPointer<*>?): Int = checkHresult(abiIEmptyVolumeCache_7(ptr, pdwFlags))
    fun Deactivate(pdwFlags: CValuesRef<*>?): Int = memScoped { Deactivate(pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fce5227u, 0x4dau, 0x11d1u, 0xa00400805f8abe06uL)
    }
}

interface IEmptyVolumeCacheImpl {
    fun Initialize(hkRegKey: COpaquePointer?, pcwszVolume: COpaquePointer?, ppwszDisplayName: COpaquePointer?, ppwszDescription: COpaquePointer?, pdwFlags: COpaquePointer?): Int
    fun GetSpaceUsed(pdwlSpaceUsed: COpaquePointer?, picb: COpaquePointer?): Int
    fun Purge(dwlSpaceToFree: ULong, picb: COpaquePointer?): Int
    fun ShowProperties(hwnd: COpaquePointer?): Int
    fun Deactivate(pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fce5227u, 0x4dau, 0x11d1u, 0xa00400805f8abe06uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8fce5227u, 0x4dau, 0x11d1u, 0xa00400805f8abe06uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCacheImpl).Initialize(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCacheImpl).GetSpaceUsed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCacheImpl).Purge(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCacheImpl).ShowProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCacheImpl).Deactivate(a0) } },
            ))
        }
    }
}

private fun abiIEmptyVolumeCache2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

open class IEmptyVolumeCache2(ptr: COpaquePointer) : IEmptyVolumeCache(ptr) {
    fun InitializeEx(hkRegKey: CPointer<*>?, pcwszVolume: CPointer<*>?, pcwszKeyName: CPointer<*>?, ppwszDisplayName: CPointer<*>?, ppwszDescription: CPointer<*>?, ppwszBtnText: CPointer<*>?, pdwFlags: CPointer<*>?): Int = checkHresult(abiIEmptyVolumeCache2_8(ptr, hkRegKey, pcwszVolume, pcwszKeyName, ppwszDisplayName, ppwszDescription, ppwszBtnText, pdwFlags))
    fun InitializeEx(hkRegKey: CValuesRef<*>?, pcwszVolume: CValuesRef<*>?, pcwszKeyName: CValuesRef<*>?, ppwszDisplayName: CValuesRef<*>?, ppwszDescription: CValuesRef<*>?, ppwszBtnText: CValuesRef<*>?, pdwFlags: CValuesRef<*>?): Int = memScoped { InitializeEx(hkRegKey?.getPointer(this), pcwszVolume?.getPointer(this), pcwszKeyName?.getPointer(this), ppwszDisplayName?.getPointer(this), ppwszDescription?.getPointer(this), ppwszBtnText?.getPointer(this), pdwFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b7e3bau, 0x4db3u, 0x11d2u, 0xb2d900c04f8eec8cuL)
    }
}

interface IEmptyVolumeCache2Impl : IEmptyVolumeCacheImpl {
    fun InitializeEx(hkRegKey: COpaquePointer?, pcwszVolume: COpaquePointer?, pcwszKeyName: COpaquePointer?, ppwszDisplayName: COpaquePointer?, ppwszDescription: COpaquePointer?, ppwszBtnText: COpaquePointer?, pdwFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b7e3bau, 0x4db3u, 0x11d2u, 0xb2d900c04f8eec8cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2b7e3bau, 0x4db3u, 0x11d2u, 0xb2d900c04f8eec8cuL), guidOf(0x8fce5227u, 0x4dau, 0x11d1u, 0xa00400805f8abe06uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCache2Impl).Initialize(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCache2Impl).GetSpaceUsed(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCache2Impl).Purge(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCache2Impl).ShowProperties(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCache2Impl).Deactivate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCache2Impl).InitializeEx(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIEmptyVolumeCacheCallBack_3(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiIEmptyVolumeCacheCallBack_4(self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toLong(), a2.toInt(), address(a3))

open class IEmptyVolumeCacheCallBack(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ScanProgress(dwlSpaceUsed: ULong, dwFlags: UInt, pcwszStatus: CPointer<*>?): Int = checkHresult(abiIEmptyVolumeCacheCallBack_3(ptr, dwlSpaceUsed, dwFlags, pcwszStatus))
    fun ScanProgress(dwlSpaceUsed: ULong, dwFlags: UInt, pcwszStatus: CValuesRef<*>?): Int = memScoped { ScanProgress(dwlSpaceUsed, dwFlags, pcwszStatus?.getPointer(this)) }
    fun PurgeProgress(dwlSpaceFreed: ULong, dwlSpaceToFree: ULong, dwFlags: UInt, pcwszStatus: CPointer<*>?): Int = checkHresult(abiIEmptyVolumeCacheCallBack_4(ptr, dwlSpaceFreed, dwlSpaceToFree, dwFlags, pcwszStatus))
    fun PurgeProgress(dwlSpaceFreed: ULong, dwlSpaceToFree: ULong, dwFlags: UInt, pcwszStatus: CValuesRef<*>?): Int = memScoped { PurgeProgress(dwlSpaceFreed, dwlSpaceToFree, dwFlags, pcwszStatus?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e793361u, 0x73c6u, 0x11d0u, 0x846900aa00442901uL)
    }
}

interface IEmptyVolumeCacheCallBackImpl {
    fun ScanProgress(dwlSpaceUsed: ULong, dwFlags: UInt, pcwszStatus: COpaquePointer?): Int
    fun PurgeProgress(dwlSpaceFreed: ULong, dwlSpaceToFree: ULong, dwFlags: UInt, pcwszStatus: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6e793361u, 0x73c6u, 0x11d0u, 0x846900aa00442901uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6e793361u, 0x73c6u, 0x11d0u, 0x846900aa00442901uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCacheCallBackImpl).ScanProgress(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: ULong, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IEmptyVolumeCacheCallBackImpl).PurgeProgress(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIReconcilableObject_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5), address(a6), address(a7), address(a8))

private fun abiIReconcilableObject_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IReconcilableObject(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Reconcile(pInitiator: CPointer<*>?, dwFlags: UInt, hwndOwner: CPointer<*>?, hwndProgressFeedback: CPointer<*>?, ulcInput: UInt, rgpmkOtherInput: CPointer<*>?, plOutIndex: CPointer<*>?, pstgNewResidues: CPointer<*>?, pvReserved: CPointer<*>?): Int = checkHresult(abiIReconcilableObject_3(ptr, pInitiator, dwFlags, hwndOwner, hwndProgressFeedback, ulcInput, rgpmkOtherInput, plOutIndex, pstgNewResidues, pvReserved))
    fun Reconcile(pInitiator: CValuesRef<*>?, dwFlags: UInt, hwndOwner: CValuesRef<*>?, hwndProgressFeedback: CValuesRef<*>?, ulcInput: UInt, rgpmkOtherInput: CValuesRef<*>?, plOutIndex: CValuesRef<*>?, pstgNewResidues: CValuesRef<*>?, pvReserved: CValuesRef<*>?): Int = memScoped { Reconcile(pInitiator?.getPointer(this), dwFlags, hwndOwner?.getPointer(this), hwndProgressFeedback?.getPointer(this), ulcInput, rgpmkOtherInput?.getPointer(this), plOutIndex?.getPointer(this), pstgNewResidues?.getPointer(this), pvReserved?.getPointer(this)) }
    fun GetProgressFeedbackMaxEstimate(pulProgressMax: CPointer<*>?): Int = checkHresult(abiIReconcilableObject_4(ptr, pulProgressMax))
    fun GetProgressFeedbackMaxEstimate(pulProgressMax: CValuesRef<*>?): Int = memScoped { GetProgressFeedbackMaxEstimate(pulProgressMax?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99180162u, 0xda16u, 0x101au, 0x935c444553540000uL)
    }
}

interface IReconcilableObjectImpl {
    fun Reconcile(pInitiator: COpaquePointer?, dwFlags: UInt, hwndOwner: COpaquePointer?, hwndProgressFeedback: COpaquePointer?, ulcInput: UInt, rgpmkOtherInput: COpaquePointer?, plOutIndex: COpaquePointer?, pstgNewResidues: COpaquePointer?, pvReserved: COpaquePointer?): Int
    fun GetProgressFeedbackMaxEstimate(pulProgressMax: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99180162u, 0xda16u, 0x101au, 0x935c444553540000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x99180162u, 0xda16u, 0x101au, 0x935c444553540000uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IReconcilableObjectImpl).Reconcile(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IReconcilableObjectImpl).GetProgressFeedbackMaxEstimate(a0) } },
            ))
        }
    }
}

private fun abiIReconcileInitiator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReconcileInitiator_4(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class IReconcileInitiator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetAbortCallback(punkForAbort: CPointer<*>?): Int = checkHresult(abiIReconcileInitiator_3(ptr, punkForAbort))
    fun SetAbortCallback(punkForAbort: CValuesRef<*>?): Int = memScoped { SetAbortCallback(punkForAbort?.getPointer(this)) }
    fun SetProgressFeedback(ulProgress: UInt, ulProgressMax: UInt): Int = checkHresult(abiIReconcileInitiator_4(ptr, ulProgress, ulProgressMax))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99180161u, 0xda16u, 0x101au, 0x935c444553540000uL)
    }
}

interface IReconcileInitiatorImpl {
    fun SetAbortCallback(punkForAbort: COpaquePointer?): Int
    fun SetProgressFeedback(ulProgress: UInt, ulProgressMax: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99180161u, 0xda16u, 0x101au, 0x935c444553540000uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x99180161u, 0xda16u, 0x101au, 0x935c444553540000uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IReconcileInitiatorImpl).SetAbortCallback(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IReconcileInitiatorImpl).SetProgressFeedback(a0, a1) } },
            ))
        }
    }
}

typealias RECONCILEF = Int

const val RECONCILEF_MAYBOTHERUSER: Int = 1

const val RECONCILEF_FEEDBACKWINDOWVALID: Int = 2

const val RECONCILEF_NORESIDUESOK: Int = 4

const val RECONCILEF_OMITSELFRESIDUE: Int = 8

const val RECONCILEF_RESUMERECONCILIATION: Int = 16

const val RECONCILEF_YOUMAYDOTHEUPDATES: Int = 32

const val RECONCILEF_ONLYYOUWERECHANGED: Int = 64

const val ALL_RECONCILE_FLAGS: Int = 127

