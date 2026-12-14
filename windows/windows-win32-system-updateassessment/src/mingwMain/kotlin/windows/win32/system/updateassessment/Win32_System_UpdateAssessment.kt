@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.updateassessment

import kotlinx.cinterop.*
import windows.runtime.*

class CloudCampaignAssessment(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var tool: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

private fun abiIWaaSAssessor_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IWaaSAssessor(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOSUpdateAssessment(result: CPointer<*>?): Int = checkHresult(abiIWaaSAssessor_3(ptr, result))
    fun GetOSUpdateAssessment(result: CValuesRef<*>?): Int = memScoped { GetOSUpdateAssessment(result?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2347bbefu, 0x1a3bu, 0x45a4u, 0x902d3e09c269b45euL)
    }
}

interface IWaaSAssessorImpl {
    fun GetOSUpdateAssessment(result: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2347bbefu, 0x1a3bu, 0x45a4u, 0x902d3e09c269b45euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2347bbefu, 0x1a3bu, 0x45a4u, 0x902d3e09c269b45euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IWaaSAssessorImpl).GetOSUpdateAssessment(a0) } },
            ))
        }
    }
}

class OSUpdateAssessment(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var isEndOfSupport: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val assessmentForCurrent: UpdateAssessment get() = memberAt(4L)
    val assessmentForUpToDate: UpdateAssessment get() = memberAt(16L)
    var securityStatus: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    val assessmentTime: platform.windows.FILETIME get() = memberAt(32L)
    val releaseInfoTime: platform.windows.FILETIME get() = memberAt(40L)
    var currentOSBuild: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val currentOSReleaseTime: platform.windows.FILETIME get() = memberAt(56L)
    var upToDateOSBuild: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    val upToDateOSReleaseTime: platform.windows.FILETIME get() = memberAt(72L)
}

class UpdateAssessment(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var status: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var impact: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var daysOutOfDate: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias UpdateAssessmentStatus = Int

const val UpdateAssessmentStatus_Latest: Int = 0

const val UpdateAssessmentStatus_NotLatestSoftRestriction: Int = 1

const val UpdateAssessmentStatus_NotLatestHardRestriction: Int = 2

const val UpdateAssessmentStatus_NotLatestEndOfSupport: Int = 3

const val UpdateAssessmentStatus_NotLatestServicingTrain: Int = 4

const val UpdateAssessmentStatus_NotLatestDeferredFeature: Int = 5

const val UpdateAssessmentStatus_NotLatestDeferredQuality: Int = 6

const val UpdateAssessmentStatus_NotLatestPausedFeature: Int = 7

const val UpdateAssessmentStatus_NotLatestPausedQuality: Int = 8

const val UpdateAssessmentStatus_NotLatestManaged: Int = 9

const val UpdateAssessmentStatus_NotLatestUnknown: Int = 10

const val UpdateAssessmentStatus_NotLatestTargetedVersion: Int = 11

typealias UpdateImpactLevel = Int

const val UpdateImpactLevel_None: Int = 0

const val UpdateImpactLevel_Low: Int = 1

const val UpdateImpactLevel_Medium: Int = 2

const val UpdateImpactLevel_High: Int = 3

val WaaSAssessor: CValue<GUID> get() = guidOf(0x98ef871u, 0xfa9fu, 0x46afu, 0x8958c083515d7c9cuL)

