@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.assessmenttool

import kotlinx.cinterop.*
import windows.runtime.*

val CAccessiblityWinSAT: CValue<GUID> get() = guidOf(0x6e18f9c6u, 0xa3ebu, 0x495au, 0x89b7956482e19f7auL)

val CInitiateWinSAT: CValue<GUID> get() = guidOf(0x489331dcu, 0xf5e0u, 0x4528u, 0x9fda45331bf4a571uL)

val CProvideWinSATVisuals: CValue<GUID> get() = guidOf(0x9f377d7eu, 0xe551u, 0x44f8u, 0x9f949db392b03b7buL)

val CQueryAllWinSAT: CValue<GUID> get() = guidOf(0x5df8d13u, 0xc355u, 0x47f4u, 0xa11e851b338cefb8uL)

val CQueryOEMWinSATCustomization: CValue<GUID> get() = guidOf(0xc47a41b7u, 0xb729u, 0x424fu, 0x9af95cb3934f2dfauL)

val CQueryWinSAT: CValue<GUID> get() = guidOf(0xf3bdfad3u, 0xf276u, 0x49e9u, 0x9b17c474f48f0764uL)

private fun abiIAccessibleWinSAT_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IAccessibleWinSAT(ptr: COpaquePointer) : windows.win32.ui.accessibility.IAccessible(ptr) {
    fun SetAccessiblityData(wsName: CPointer<*>?, wsValue: CPointer<*>?, wsDesc: CPointer<*>?): Int = checkHresult(abiIAccessibleWinSAT_28(ptr, wsName, wsValue, wsDesc))
    fun SetAccessiblityData(wsName: CValuesRef<*>?, wsValue: CValuesRef<*>?, wsDesc: CValuesRef<*>?): Int = memScoped { SetAccessiblityData(wsName?.getPointer(this), wsValue?.getPointer(this), wsDesc?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30e6018au, 0x94a8u, 0x4ff8u, 0xa69a71b67413f07buL)
    }
}

interface IAccessibleWinSATImpl : windows.win32.ui.accessibility.IAccessibleImpl {
    fun SetAccessiblityData(wsName: COpaquePointer?, wsValue: COpaquePointer?, wsDesc: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30e6018au, 0x94a8u, 0x4ff8u, 0xa69a71b67413f07buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x30e6018au, 0x94a8u, 0x4ff8u, 0xa69a71b67413f07buL), guidOf(0x618736e0u, 0x3c3du, 0x11cfu, 0x810c00aa00389b71uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleWinSATImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IAccessibleWinSATImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IAccessibleWinSATImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IAccessibleWinSATImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleWinSATImpl).get_accParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleWinSATImpl).get_accChildCount(a0) } },
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleWinSATImpl).get_accFocus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IAccessibleWinSATImpl).get_accSelection(a0) } },
                null,
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IAccessibleWinSATImpl).accHitTest(a0, a1, a2) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IAccessibleWinSATImpl).SetAccessiblityData(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIInitiateWinSATAssessment_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIInitiateWinSATAssessment_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIInitiateWinSATAssessment_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IInitiateWinSATAssessment(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitiateAssessment(cmdLine: CPointer<*>?, pCallbacks: CPointer<*>?, callerHwnd: CPointer<*>?): Int = checkHresult(abiIInitiateWinSATAssessment_3(ptr, cmdLine, pCallbacks, callerHwnd))
    fun InitiateAssessment(cmdLine: CValuesRef<*>?, pCallbacks: CValuesRef<*>?, callerHwnd: CValuesRef<*>?): Int = memScoped { InitiateAssessment(cmdLine?.getPointer(this), pCallbacks?.getPointer(this), callerHwnd?.getPointer(this)) }
    fun InitiateFormalAssessment(pCallbacks: CPointer<*>?, callerHwnd: CPointer<*>?): Int = checkHresult(abiIInitiateWinSATAssessment_4(ptr, pCallbacks, callerHwnd))
    fun InitiateFormalAssessment(pCallbacks: CValuesRef<*>?, callerHwnd: CValuesRef<*>?): Int = memScoped { InitiateFormalAssessment(pCallbacks?.getPointer(this), callerHwnd?.getPointer(this)) }
    fun CancelAssessment(): Int = checkHresult(abiIInitiateWinSATAssessment_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd983fc50u, 0xf5bfu, 0x49d5u, 0xb5edcccb18aa7fc1uL)
    }
}

interface IInitiateWinSATAssessmentImpl {
    fun InitiateAssessment(cmdLine: COpaquePointer?, pCallbacks: COpaquePointer?, callerHwnd: COpaquePointer?): Int
    fun InitiateFormalAssessment(pCallbacks: COpaquePointer?, callerHwnd: COpaquePointer?): Int
    fun CancelAssessment(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd983fc50u, 0xf5bfu, 0x49d5u, 0xb5edcccb18aa7fc1uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd983fc50u, 0xf5bfu, 0x49d5u, 0xb5edcccb18aa7fc1uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IInitiateWinSATAssessmentImpl).InitiateAssessment(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IInitiateWinSATAssessmentImpl).InitiateFormalAssessment(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IInitiateWinSATAssessmentImpl).CancelAssessment() } },
            ))
        }
    }
}

private fun abiIProvideWinSATAssessmentInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProvideWinSATAssessmentInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProvideWinSATAssessmentInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IProvideWinSATAssessmentInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_Score(score: CPointer<*>?): Int = checkHresult(abiIProvideWinSATAssessmentInfo_7(ptr, score))
    fun get_Score(score: CValuesRef<*>?): Int = memScoped { get_Score(score?.getPointer(this)) }
    fun get_Title(title: CPointer<*>?): Int = checkHresult(abiIProvideWinSATAssessmentInfo_8(ptr, title))
    fun get_Title(title: CValuesRef<*>?): Int = memScoped { get_Title(title?.getPointer(this)) }
    fun get_Description(description: CPointer<*>?): Int = checkHresult(abiIProvideWinSATAssessmentInfo_9(ptr, description))
    fun get_Description(description: CValuesRef<*>?): Int = memScoped { get_Description(description?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd1c380u, 0x52d3u, 0x4678u, 0xac6fe929e480be9euL)
    }
}

interface IProvideWinSATAssessmentInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun get_Score(score: COpaquePointer?): Int
    fun get_Title(title: COpaquePointer?): Int
    fun get_Description(description: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd1c380u, 0x52d3u, 0x4678u, 0xac6fe929e480be9euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcd1c380u, 0x52d3u, 0x4678u, 0xac6fe929e480be9euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideWinSATAssessmentInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IProvideWinSATAssessmentInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IProvideWinSATAssessmentInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IProvideWinSATAssessmentInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideWinSATAssessmentInfoImpl).get_Score(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideWinSATAssessmentInfoImpl).get_Title(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideWinSATAssessmentInfoImpl).get_Description(a0) } },
            ))
        }
    }
}

private fun abiIProvideWinSATResultsInfo_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIProvideWinSATResultsInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProvideWinSATResultsInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProvideWinSATResultsInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProvideWinSATResultsInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IProvideWinSATResultsInfo(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun GetAssessmentInfo(assessment: Int, ppinfo: CPointer<*>?): Int = checkHresult(abiIProvideWinSATResultsInfo_7(ptr, assessment, ppinfo))
    fun GetAssessmentInfo(assessment: Int, ppinfo: CValuesRef<*>?): Int = memScoped { GetAssessmentInfo(assessment, ppinfo?.getPointer(this)) }
    fun get_AssessmentState(state: CPointer<*>?): Int = checkHresult(abiIProvideWinSATResultsInfo_8(ptr, state))
    fun get_AssessmentState(state: CValuesRef<*>?): Int = memScoped { get_AssessmentState(state?.getPointer(this)) }
    fun get_AssessmentDateTime(fileTime: CPointer<*>?): Int = checkHresult(abiIProvideWinSATResultsInfo_9(ptr, fileTime))
    fun get_AssessmentDateTime(fileTime: CValuesRef<*>?): Int = memScoped { get_AssessmentDateTime(fileTime?.getPointer(this)) }
    fun get_SystemRating(level: CPointer<*>?): Int = checkHresult(abiIProvideWinSATResultsInfo_10(ptr, level))
    fun get_SystemRating(level: CValuesRef<*>?): Int = memScoped { get_SystemRating(level?.getPointer(this)) }
    fun get_RatingStateDesc(description: CPointer<*>?): Int = checkHresult(abiIProvideWinSATResultsInfo_11(ptr, description))
    fun get_RatingStateDesc(description: CValuesRef<*>?): Int = memScoped { get_RatingStateDesc(description?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8334d5du, 0x568eu, 0x4075u, 0x875f9df341506640uL)
    }
}

interface IProvideWinSATResultsInfoImpl : windows.win32.system.com.IDispatchImpl {
    fun GetAssessmentInfo(assessment: Int, ppinfo: COpaquePointer?): Int
    fun get_AssessmentState(state: COpaquePointer?): Int
    fun get_AssessmentDateTime(fileTime: COpaquePointer?): Int
    fun get_SystemRating(level: COpaquePointer?): Int
    fun get_RatingStateDesc(description: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8334d5du, 0x568eu, 0x4075u, 0x875f9df341506640uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf8334d5du, 0x568eu, 0x4075u, 0x875f9df341506640uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideWinSATResultsInfoImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IProvideWinSATResultsInfoImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IProvideWinSATResultsInfoImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IProvideWinSATResultsInfoImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IProvideWinSATResultsInfoImpl).GetAssessmentInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideWinSATResultsInfoImpl).get_AssessmentState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideWinSATResultsInfoImpl).get_AssessmentDateTime(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideWinSATResultsInfoImpl).get_SystemRating(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IProvideWinSATResultsInfoImpl).get_RatingStateDesc(a0) } },
            ))
        }
    }
}

private fun abiIProvideWinSATVisuals_3(self: COpaquePointer?, a0: Int, a1: Int, a2: Float, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int, Float, Long) -> Int>>()!!(address(self), a0, a1, a2, address(a3))

open class IProvideWinSATVisuals(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun get_Bitmap(bitmapSize: Int, state: Int, rating: Float, pBitmap: CPointer<*>?): Int = checkHresult(abiIProvideWinSATVisuals_3(ptr, bitmapSize, state, rating, pBitmap))
    fun get_Bitmap(bitmapSize: Int, state: Int, rating: Float, pBitmap: CValuesRef<*>?): Int = memScoped { get_Bitmap(bitmapSize, state, rating, pBitmap?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9f4ade0u, 0x871au, 0x42a3u, 0xb8133078d25162c9uL)
    }
}

interface IProvideWinSATVisualsImpl {
    fun get_Bitmap(bitmapSize: Int, state: Int, rating: Float, pBitmap: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9f4ade0u, 0x871au, 0x42a3u, 0xb8133078d25162c9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa9f4ade0u, 0x871au, 0x42a3u, 0xb8133078d25162c9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Float, a3: COpaquePointer? -> implemented(self) { (it as IProvideWinSATVisualsImpl).get_Bitmap(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIQueryAllWinSATAssessments_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IQueryAllWinSATAssessments(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_AllXML(xPath: CPointer<*>?, namespaces: CPointer<*>?, ppDomNodeList: CPointer<*>?): Int = checkHresult(abiIQueryAllWinSATAssessments_7(ptr, xPath, namespaces, ppDomNodeList))
    fun get_AllXML(xPath: CValuesRef<*>?, namespaces: CValuesRef<*>?, ppDomNodeList: CValuesRef<*>?): Int = memScoped { get_AllXML(xPath?.getPointer(this), namespaces?.getPointer(this), ppDomNodeList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb89ed1du, 0x6398u, 0x4feau, 0x87fc567d8d19176fuL)
    }
}

interface IQueryAllWinSATAssessmentsImpl : windows.win32.system.com.IDispatchImpl {
    fun get_AllXML(xPath: COpaquePointer?, namespaces: COpaquePointer?, ppDomNodeList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb89ed1du, 0x6398u, 0x4feau, 0x87fc567d8d19176fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb89ed1du, 0x6398u, 0x4feau, 0x87fc567d8d19176fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IQueryAllWinSATAssessmentsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IQueryAllWinSATAssessmentsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IQueryAllWinSATAssessmentsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IQueryAllWinSATAssessmentsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IQueryAllWinSATAssessmentsImpl).get_AllXML(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIQueryOEMWinSATCustomization_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IQueryOEMWinSATCustomization(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOEMPrePopulationInfo(state: CPointer<*>?): Int = checkHresult(abiIQueryOEMWinSATCustomization_3(ptr, state))
    fun GetOEMPrePopulationInfo(state: CValuesRef<*>?): Int = memScoped { GetOEMPrePopulationInfo(state?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc9a6a9fu, 0xad4eu, 0x420eu, 0x9953b34671e9df22uL)
    }
}

interface IQueryOEMWinSATCustomizationImpl {
    fun GetOEMPrePopulationInfo(state: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc9a6a9fu, 0xad4eu, 0x420eu, 0x9953b34671e9df22uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbc9a6a9fu, 0xad4eu, 0x420eu, 0x9953b34671e9df22uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IQueryOEMWinSATCustomizationImpl).GetOEMPrePopulationInfo(a0) } },
            ))
        }
    }
}

private fun abiIQueryRecentWinSATAssessment_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIQueryRecentWinSATAssessment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IQueryRecentWinSATAssessment(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_XML(xPath: CPointer<*>?, namespaces: CPointer<*>?, ppDomNodeList: CPointer<*>?): Int = checkHresult(abiIQueryRecentWinSATAssessment_7(ptr, xPath, namespaces, ppDomNodeList))
    fun get_XML(xPath: CValuesRef<*>?, namespaces: CValuesRef<*>?, ppDomNodeList: CValuesRef<*>?): Int = memScoped { get_XML(xPath?.getPointer(this), namespaces?.getPointer(this), ppDomNodeList?.getPointer(this)) }
    fun get_Info(ppWinSATAssessmentInfo: CPointer<*>?): Int = checkHresult(abiIQueryRecentWinSATAssessment_8(ptr, ppWinSATAssessmentInfo))
    fun get_Info(ppWinSATAssessmentInfo: CValuesRef<*>?): Int = memScoped { get_Info(ppWinSATAssessmentInfo?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8ad5d1fu, 0x3b47u, 0x4bdcu, 0x93757c6b1da4eca7uL)
    }
}

interface IQueryRecentWinSATAssessmentImpl : windows.win32.system.com.IDispatchImpl {
    fun get_XML(xPath: COpaquePointer?, namespaces: COpaquePointer?, ppDomNodeList: COpaquePointer?): Int
    fun get_Info(ppWinSATAssessmentInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8ad5d1fu, 0x3b47u, 0x4bdcu, 0x93757c6b1da4eca7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf8ad5d1fu, 0x3b47u, 0x4bdcu, 0x93757c6b1da4eca7uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IQueryRecentWinSATAssessmentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IQueryRecentWinSATAssessmentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IQueryRecentWinSATAssessmentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IQueryRecentWinSATAssessmentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IQueryRecentWinSATAssessmentImpl).get_XML(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IQueryRecentWinSATAssessmentImpl).get_Info(a0) } },
            ))
        }
    }
}

private fun abiIWinSATInitiateEvents_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIWinSATInitiateEvents_4(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

open class IWinSATInitiateEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun WinSATComplete(hresult: Int, strDescription: CPointer<*>?): Int = checkHresult(abiIWinSATInitiateEvents_3(ptr, hresult, strDescription))
    fun WinSATComplete(hresult: Int, strDescription: CValuesRef<*>?): Int = memScoped { WinSATComplete(hresult, strDescription?.getPointer(this)) }
    fun WinSATUpdate(uCurrentTick: UInt, uTickTotal: UInt, strCurrentState: CPointer<*>?): Int = checkHresult(abiIWinSATInitiateEvents_4(ptr, uCurrentTick, uTickTotal, strCurrentState))
    fun WinSATUpdate(uCurrentTick: UInt, uTickTotal: UInt, strCurrentState: CValuesRef<*>?): Int = memScoped { WinSATUpdate(uCurrentTick, uTickTotal, strCurrentState?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x262a1918u, 0xba0du, 0x41d5u, 0x92c2fab4633ee74fuL)
    }
}

interface IWinSATInitiateEventsImpl {
    fun WinSATComplete(hresult: Int, strDescription: COpaquePointer?): Int
    fun WinSATUpdate(uCurrentTick: UInt, uTickTotal: UInt, strCurrentState: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x262a1918u, 0xba0du, 0x41d5u, 0x92c2fab4633ee74fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x262a1918u, 0xba0du, 0x41d5u, 0x92c2fab4633ee74fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IWinSATInitiateEventsImpl).WinSATComplete(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IWinSATInitiateEventsImpl).WinSATUpdate(a0, a1, a2) } },
            ))
        }
    }
}

typealias WINSAT_ASSESSMENT_STATE = Int

const val WINSAT_ASSESSMENT_STATE_MIN: Int = 0

const val WINSAT_ASSESSMENT_STATE_UNKNOWN: Int = 0

const val WINSAT_ASSESSMENT_STATE_VALID: Int = 1

const val WINSAT_ASSESSMENT_STATE_INCOHERENT_WITH_HARDWARE: Int = 2

const val WINSAT_ASSESSMENT_STATE_NOT_AVAILABLE: Int = 3

const val WINSAT_ASSESSMENT_STATE_INVALID: Int = 4

const val WINSAT_ASSESSMENT_STATE_MAX: Int = 4

typealias WINSAT_ASSESSMENT_TYPE = Int

const val WINSAT_ASSESSMENT_MEMORY: Int = 0

const val WINSAT_ASSESSMENT_CPU: Int = 1

const val WINSAT_ASSESSMENT_DISK: Int = 2

const val WINSAT_ASSESSMENT_D3D: Int = 3

const val WINSAT_ASSESSMENT_GRAPHICS: Int = 4

typealias WINSAT_BITMAP_SIZE = Int

const val WINSAT_BITMAP_SIZE_SMALL: Int = 0

const val WINSAT_BITMAP_SIZE_NORMAL: Int = 1

typealias WINSAT_OEM_CUSTOMIZATION_STATE = Int

const val WINSAT_OEM_DATA_VALID: Int = 0

const val WINSAT_OEM_DATA_NON_SYS_CONFIG_MATCH: Int = 1

const val WINSAT_OEM_DATA_INVALID: Int = 2

const val WINSAT_OEM_NO_DATA_SUPPLIED: Int = 3

