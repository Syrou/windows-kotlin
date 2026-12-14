@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.security.diagnosticdataquery

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(35)

fun DdqCreateSession(accessLevel: Int, hSession: CPointer<*>?): Int = proc(procs, 0, "DiagnosticDataQuery.dll", "DdqCreateSession").toCPointer<CFunction<(Int, Long) -> Int>>()!!(accessLevel, address(hSession))

fun DdqCreateSession(accessLevel: Int, hSession: CValuesRef<*>?): Int = memScoped { DdqCreateSession(accessLevel, hSession?.getPointer(this)) }

fun DdqCloseSession(hSession: CPointer<*>?): Int = proc(procs, 1, "DiagnosticDataQuery.dll", "DdqCloseSession").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSession))

fun DdqCloseSession(hSession: CValuesRef<*>?): Int = memScoped { DdqCloseSession(hSession?.getPointer(this)) }

fun DdqGetSessionAccessLevel(hSession: CPointer<*>?, accessLevel: CPointer<*>?): Int = proc(procs, 2, "DiagnosticDataQuery.dll", "DdqGetSessionAccessLevel").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSession), address(accessLevel))

fun DdqGetSessionAccessLevel(hSession: CValuesRef<*>?, accessLevel: CValuesRef<*>?): Int = memScoped { DdqGetSessionAccessLevel(hSession?.getPointer(this), accessLevel?.getPointer(this)) }

fun DdqGetDiagnosticDataAccessLevelAllowed(accessLevel: CPointer<*>?): Int = proc(procs, 3, "DiagnosticDataQuery.dll", "DdqGetDiagnosticDataAccessLevelAllowed").toCPointer<CFunction<(Long) -> Int>>()!!(address(accessLevel))

fun DdqGetDiagnosticDataAccessLevelAllowed(accessLevel: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticDataAccessLevelAllowed(accessLevel?.getPointer(this)) }

fun DdqGetDiagnosticRecordStats(hSession: CPointer<*>?, searchCriteria: CPointer<*>?, recordCount: CPointer<*>?, minRowId: CPointer<*>?, maxRowId: CPointer<*>?): Int = proc(procs, 4, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordStats").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hSession), address(searchCriteria), address(recordCount), address(minRowId), address(maxRowId))

fun DdqGetDiagnosticRecordStats(hSession: CValuesRef<*>?, searchCriteria: CValuesRef<*>?, recordCount: CValuesRef<*>?, minRowId: CValuesRef<*>?, maxRowId: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordStats(hSession?.getPointer(this), searchCriteria?.getPointer(this), recordCount?.getPointer(this), minRowId?.getPointer(this), maxRowId?.getPointer(this)) }

fun DdqGetDiagnosticRecordPayload(hSession: CPointer<*>?, rowId: Long, payload: CPointer<*>?): Int = proc(procs, 5, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordPayload").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hSession), rowId, address(payload))

fun DdqGetDiagnosticRecordPayload(hSession: CValuesRef<*>?, rowId: Long, payload: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordPayload(hSession?.getPointer(this), rowId, payload?.getPointer(this)) }

fun DdqGetDiagnosticRecordLocaleTags(hSession: CPointer<*>?, locale: CPointer<*>?, hTagDescription: CPointer<*>?): Int = proc(procs, 6, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordLocaleTags").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hSession), address(locale), address(hTagDescription))

fun DdqGetDiagnosticRecordLocaleTags(hSession: CValuesRef<*>?, locale: CValuesRef<*>?, hTagDescription: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordLocaleTags(hSession?.getPointer(this), locale?.getPointer(this), hTagDescription?.getPointer(this)) }

fun DdqFreeDiagnosticRecordLocaleTags(hTagDescription: CPointer<*>?): Int = proc(procs, 7, "DiagnosticDataQuery.dll", "DdqFreeDiagnosticRecordLocaleTags").toCPointer<CFunction<(Long) -> Int>>()!!(address(hTagDescription))

fun DdqFreeDiagnosticRecordLocaleTags(hTagDescription: CValuesRef<*>?): Int = memScoped { DdqFreeDiagnosticRecordLocaleTags(hTagDescription?.getPointer(this)) }

fun DdqGetDiagnosticRecordLocaleTagAtIndex(hTagDescription: CPointer<*>?, index: UInt, tagDescription: CPointer<*>?): Int = proc(procs, 8, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordLocaleTagAtIndex").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hTagDescription), index.toInt(), address(tagDescription))

fun DdqGetDiagnosticRecordLocaleTagAtIndex(hTagDescription: CValuesRef<*>?, index: UInt, tagDescription: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordLocaleTagAtIndex(hTagDescription?.getPointer(this), index, tagDescription?.getPointer(this)) }

fun DdqGetDiagnosticRecordLocaleTagCount(hTagDescription: CPointer<*>?, tagDescriptionCount: CPointer<*>?): Int = proc(procs, 9, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordLocaleTagCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hTagDescription), address(tagDescriptionCount))

fun DdqGetDiagnosticRecordLocaleTagCount(hTagDescription: CValuesRef<*>?, tagDescriptionCount: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordLocaleTagCount(hTagDescription?.getPointer(this), tagDescriptionCount?.getPointer(this)) }

fun DdqGetDiagnosticRecordProducers(hSession: CPointer<*>?, hProducerDescription: CPointer<*>?): Int = proc(procs, 10, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordProducers").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSession), address(hProducerDescription))

fun DdqGetDiagnosticRecordProducers(hSession: CValuesRef<*>?, hProducerDescription: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordProducers(hSession?.getPointer(this), hProducerDescription?.getPointer(this)) }

fun DdqFreeDiagnosticRecordProducers(hProducerDescription: CPointer<*>?): Int = proc(procs, 11, "DiagnosticDataQuery.dll", "DdqFreeDiagnosticRecordProducers").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProducerDescription))

fun DdqFreeDiagnosticRecordProducers(hProducerDescription: CValuesRef<*>?): Int = memScoped { DdqFreeDiagnosticRecordProducers(hProducerDescription?.getPointer(this)) }

fun DdqGetDiagnosticRecordProducerAtIndex(hProducerDescription: CPointer<*>?, index: UInt, producerDescription: CPointer<*>?): Int = proc(procs, 12, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordProducerAtIndex").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hProducerDescription), index.toInt(), address(producerDescription))

fun DdqGetDiagnosticRecordProducerAtIndex(hProducerDescription: CValuesRef<*>?, index: UInt, producerDescription: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordProducerAtIndex(hProducerDescription?.getPointer(this), index, producerDescription?.getPointer(this)) }

fun DdqGetDiagnosticRecordProducerCount(hProducerDescription: CPointer<*>?, producerDescriptionCount: CPointer<*>?): Int = proc(procs, 13, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordProducerCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProducerDescription), address(producerDescriptionCount))

fun DdqGetDiagnosticRecordProducerCount(hProducerDescription: CValuesRef<*>?, producerDescriptionCount: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordProducerCount(hProducerDescription?.getPointer(this), producerDescriptionCount?.getPointer(this)) }

fun DdqGetDiagnosticRecordProducerCategories(hSession: CPointer<*>?, producerName: CPointer<*>?, hCategoryDescription: CPointer<*>?): Int = proc(procs, 14, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordProducerCategories").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hSession), address(producerName), address(hCategoryDescription))

fun DdqGetDiagnosticRecordProducerCategories(hSession: CValuesRef<*>?, producerName: CValuesRef<*>?, hCategoryDescription: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordProducerCategories(hSession?.getPointer(this), producerName?.getPointer(this), hCategoryDescription?.getPointer(this)) }

fun DdqFreeDiagnosticRecordProducerCategories(hCategoryDescription: CPointer<*>?): Int = proc(procs, 15, "DiagnosticDataQuery.dll", "DdqFreeDiagnosticRecordProducerCategories").toCPointer<CFunction<(Long) -> Int>>()!!(address(hCategoryDescription))

fun DdqFreeDiagnosticRecordProducerCategories(hCategoryDescription: CValuesRef<*>?): Int = memScoped { DdqFreeDiagnosticRecordProducerCategories(hCategoryDescription?.getPointer(this)) }

fun DdqGetDiagnosticRecordCategoryAtIndex(hCategoryDescription: CPointer<*>?, index: UInt, categoryDescription: CPointer<*>?): Int = proc(procs, 16, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordCategoryAtIndex").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hCategoryDescription), index.toInt(), address(categoryDescription))

fun DdqGetDiagnosticRecordCategoryAtIndex(hCategoryDescription: CValuesRef<*>?, index: UInt, categoryDescription: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordCategoryAtIndex(hCategoryDescription?.getPointer(this), index, categoryDescription?.getPointer(this)) }

fun DdqGetDiagnosticRecordCategoryCount(hCategoryDescription: CPointer<*>?, categoryDescriptionCount: CPointer<*>?): Int = proc(procs, 17, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordCategoryCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hCategoryDescription), address(categoryDescriptionCount))

fun DdqGetDiagnosticRecordCategoryCount(hCategoryDescription: CValuesRef<*>?, categoryDescriptionCount: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordCategoryCount(hCategoryDescription?.getPointer(this), categoryDescriptionCount?.getPointer(this)) }

fun DdqIsDiagnosticRecordSampledIn(hSession: CPointer<*>?, providerGroup: CPointer<*>?, providerId: CPointer<*>?, providerName: CPointer<*>?, eventId: CPointer<*>?, eventName: CPointer<*>?, eventVersion: CPointer<*>?, eventKeywords: CPointer<*>?, isSampledIn: CPointer<*>?): Int = proc(procs, 18, "DiagnosticDataQuery.dll", "DdqIsDiagnosticRecordSampledIn").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(hSession), address(providerGroup), address(providerId), address(providerName), address(eventId), address(eventName), address(eventVersion), address(eventKeywords), address(isSampledIn))

fun DdqIsDiagnosticRecordSampledIn(hSession: CValuesRef<*>?, providerGroup: CValuesRef<*>?, providerId: CValuesRef<*>?, providerName: CValuesRef<*>?, eventId: CValuesRef<*>?, eventName: CValuesRef<*>?, eventVersion: CValuesRef<*>?, eventKeywords: CValuesRef<*>?, isSampledIn: CValuesRef<*>?): Int = memScoped { DdqIsDiagnosticRecordSampledIn(hSession?.getPointer(this), providerGroup?.getPointer(this), providerId?.getPointer(this), providerName?.getPointer(this), eventId?.getPointer(this), eventName?.getPointer(this), eventVersion?.getPointer(this), eventKeywords?.getPointer(this), isSampledIn?.getPointer(this)) }

fun DdqGetDiagnosticRecordPage(hSession: CPointer<*>?, searchCriteria: CPointer<*>?, offset: UInt, pageRecordCount: UInt, baseRowId: Long, hRecord: CPointer<*>?): Int = proc(procs, 19, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordPage").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hSession), address(searchCriteria), offset.toInt(), pageRecordCount.toInt(), baseRowId, address(hRecord))

fun DdqGetDiagnosticRecordPage(hSession: CValuesRef<*>?, searchCriteria: CValuesRef<*>?, offset: UInt, pageRecordCount: UInt, baseRowId: Long, hRecord: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordPage(hSession?.getPointer(this), searchCriteria?.getPointer(this), offset, pageRecordCount, baseRowId, hRecord?.getPointer(this)) }

fun DdqFreeDiagnosticRecordPage(hRecord: CPointer<*>?): Int = proc(procs, 20, "DiagnosticDataQuery.dll", "DdqFreeDiagnosticRecordPage").toCPointer<CFunction<(Long) -> Int>>()!!(address(hRecord))

fun DdqFreeDiagnosticRecordPage(hRecord: CValuesRef<*>?): Int = memScoped { DdqFreeDiagnosticRecordPage(hRecord?.getPointer(this)) }

fun DdqGetDiagnosticRecordAtIndex(hRecord: CPointer<*>?, index: UInt, record: CPointer<*>?): Int = proc(procs, 21, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordAtIndex").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hRecord), index.toInt(), address(record))

fun DdqGetDiagnosticRecordAtIndex(hRecord: CValuesRef<*>?, index: UInt, record: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordAtIndex(hRecord?.getPointer(this), index, record?.getPointer(this)) }

fun DdqGetDiagnosticRecordCount(hRecord: CPointer<*>?, recordCount: CPointer<*>?): Int = proc(procs, 22, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hRecord), address(recordCount))

fun DdqGetDiagnosticRecordCount(hRecord: CValuesRef<*>?, recordCount: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordCount(hRecord?.getPointer(this), recordCount?.getPointer(this)) }

fun DdqGetDiagnosticReportStoreReportCount(hSession: CPointer<*>?, reportStoreType: UInt, reportCount: CPointer<*>?): Int = proc(procs, 23, "DiagnosticDataQuery.dll", "DdqGetDiagnosticReportStoreReportCount").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hSession), reportStoreType.toInt(), address(reportCount))

fun DdqGetDiagnosticReportStoreReportCount(hSession: CValuesRef<*>?, reportStoreType: UInt, reportCount: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticReportStoreReportCount(hSession?.getPointer(this), reportStoreType, reportCount?.getPointer(this)) }

fun DdqCancelDiagnosticRecordOperation(hSession: CPointer<*>?): Int = proc(procs, 24, "DiagnosticDataQuery.dll", "DdqCancelDiagnosticRecordOperation").toCPointer<CFunction<(Long) -> Int>>()!!(address(hSession))

fun DdqCancelDiagnosticRecordOperation(hSession: CValuesRef<*>?): Int = memScoped { DdqCancelDiagnosticRecordOperation(hSession?.getPointer(this)) }

fun DdqGetDiagnosticReport(hSession: CPointer<*>?, reportStoreType: UInt, hReport: CPointer<*>?): Int = proc(procs, 25, "DiagnosticDataQuery.dll", "DdqGetDiagnosticReport").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hSession), reportStoreType.toInt(), address(hReport))

fun DdqGetDiagnosticReport(hSession: CValuesRef<*>?, reportStoreType: UInt, hReport: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticReport(hSession?.getPointer(this), reportStoreType, hReport?.getPointer(this)) }

fun DdqFreeDiagnosticReport(hReport: CPointer<*>?): Int = proc(procs, 26, "DiagnosticDataQuery.dll", "DdqFreeDiagnosticReport").toCPointer<CFunction<(Long) -> Int>>()!!(address(hReport))

fun DdqFreeDiagnosticReport(hReport: CValuesRef<*>?): Int = memScoped { DdqFreeDiagnosticReport(hReport?.getPointer(this)) }

fun DdqGetDiagnosticReportAtIndex(hReport: CPointer<*>?, index: UInt, report: CPointer<*>?): Int = proc(procs, 27, "DiagnosticDataQuery.dll", "DdqGetDiagnosticReportAtIndex").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hReport), index.toInt(), address(report))

fun DdqGetDiagnosticReportAtIndex(hReport: CValuesRef<*>?, index: UInt, report: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticReportAtIndex(hReport?.getPointer(this), index, report?.getPointer(this)) }

fun DdqGetDiagnosticReportCount(hReport: CPointer<*>?, reportCount: CPointer<*>?): Int = proc(procs, 28, "DiagnosticDataQuery.dll", "DdqGetDiagnosticReportCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hReport), address(reportCount))

fun DdqGetDiagnosticReportCount(hReport: CValuesRef<*>?, reportCount: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticReportCount(hReport?.getPointer(this), reportCount?.getPointer(this)) }

fun DdqExtractDiagnosticReport(hSession: CPointer<*>?, reportStoreType: UInt, reportKey: CPointer<*>?, destinationPath: CPointer<*>?): Int = proc(procs, 29, "DiagnosticDataQuery.dll", "DdqExtractDiagnosticReport").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hSession), reportStoreType.toInt(), address(reportKey), address(destinationPath))

fun DdqExtractDiagnosticReport(hSession: CValuesRef<*>?, reportStoreType: UInt, reportKey: CValuesRef<*>?, destinationPath: CValuesRef<*>?): Int = memScoped { DdqExtractDiagnosticReport(hSession?.getPointer(this), reportStoreType, reportKey?.getPointer(this), destinationPath?.getPointer(this)) }

fun DdqGetDiagnosticRecordTagDistribution(hSession: CPointer<*>?, producerNames: CPointer<*>?, producerNameCount: UInt, tagStats: CPointer<*>?, statCount: CPointer<*>?): Int = proc(procs, 30, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordTagDistribution").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(hSession), address(producerNames), producerNameCount.toInt(), address(tagStats), address(statCount))

fun DdqGetDiagnosticRecordTagDistribution(hSession: CValuesRef<*>?, producerNames: CValuesRef<*>?, producerNameCount: UInt, tagStats: CValuesRef<*>?, statCount: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordTagDistribution(hSession?.getPointer(this), producerNames?.getPointer(this), producerNameCount, tagStats?.getPointer(this), statCount?.getPointer(this)) }

fun DdqGetDiagnosticRecordBinaryDistribution(hSession: CPointer<*>?, producerNames: CPointer<*>?, producerNameCount: UInt, topNBinaries: UInt, binaryStats: CPointer<*>?, statCount: CPointer<*>?): Int = proc(procs, 31, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordBinaryDistribution").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(hSession), address(producerNames), producerNameCount.toInt(), topNBinaries.toInt(), address(binaryStats), address(statCount))

fun DdqGetDiagnosticRecordBinaryDistribution(hSession: CValuesRef<*>?, producerNames: CValuesRef<*>?, producerNameCount: UInt, topNBinaries: UInt, binaryStats: CValuesRef<*>?, statCount: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordBinaryDistribution(hSession?.getPointer(this), producerNames?.getPointer(this), producerNameCount, topNBinaries, binaryStats?.getPointer(this), statCount?.getPointer(this)) }

fun DdqGetDiagnosticRecordSummary(hSession: CPointer<*>?, producerNames: CPointer<*>?, producerNameCount: UInt, generalStats: CPointer<*>?): Int = proc(procs, 32, "DiagnosticDataQuery.dll", "DdqGetDiagnosticRecordSummary").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(hSession), address(producerNames), producerNameCount.toInt(), address(generalStats))

fun DdqGetDiagnosticRecordSummary(hSession: CValuesRef<*>?, producerNames: CValuesRef<*>?, producerNameCount: UInt, generalStats: CValuesRef<*>?): Int = memScoped { DdqGetDiagnosticRecordSummary(hSession?.getPointer(this), producerNames?.getPointer(this), producerNameCount, generalStats?.getPointer(this)) }

fun DdqSetTranscriptConfiguration(hSession: CPointer<*>?, desiredConfig: CPointer<*>?): Int = proc(procs, 33, "DiagnosticDataQuery.dll", "DdqSetTranscriptConfiguration").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSession), address(desiredConfig))

fun DdqSetTranscriptConfiguration(hSession: CValuesRef<*>?, desiredConfig: CValuesRef<*>?): Int = memScoped { DdqSetTranscriptConfiguration(hSession?.getPointer(this), desiredConfig?.getPointer(this)) }

fun DdqGetTranscriptConfiguration(hSession: CPointer<*>?, currentConfig: CPointer<*>?): Int = proc(procs, 34, "DiagnosticDataQuery.dll", "DdqGetTranscriptConfiguration").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hSession), address(currentConfig))

fun DdqGetTranscriptConfiguration(hSession: CValuesRef<*>?, currentConfig: CValuesRef<*>?): Int = memScoped { DdqGetTranscriptConfiguration(hSession?.getPointer(this), currentConfig?.getPointer(this)) }

class DIAGNOSTIC_DATA_EVENT_BINARY_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var moduleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var friendlyModuleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var eventCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var uploadSizeBytes: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

class DIAGNOSTIC_DATA_EVENT_CATEGORY_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var id: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DIAGNOSTIC_DATA_EVENT_PRODUCER_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class DIAGNOSTIC_DATA_EVENT_TAG_DESCRIPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var privacyTag: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class DIAGNOSTIC_DATA_EVENT_TAG_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var privacyTag: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var eventCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class DIAGNOSTIC_DATA_EVENT_TRANSCRIPT_CONFIGURATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var hoursOfHistoryToKeep: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var maxStoreMegabytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var requestedMaxStoreMegabytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class DIAGNOSTIC_DATA_GENERAL_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var optInLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var transcriptSizeBytes: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var oldestEventTimestamp: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var totalEventCountLast24Hours: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var averageDailyEvents: Float
        get() = memberAt<FloatVar>(28L).value
        set(value) {
            memberAt<FloatVar>(28L).value = value
        }
}

class DIAGNOSTIC_DATA_RECORD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var rowId: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var timestamp: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var eventKeywords: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var fullEventName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var providerGroupGuid: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var producerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var privacyTags: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var privacyTagCount: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var categoryIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var categoryIdCount: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var isCoreData: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var extra1: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var extra2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var extra3: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class DIAGNOSTIC_DATA_SEARCH_CRITERIA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var producerNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var producerNameCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var textToMatch: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var categoryIds: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var categoryIdCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var privacyTags: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var privacyTagCount: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var coreDataOnly: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
}

class DIAGNOSTIC_REPORT_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8064, 8)

    val signature: DIAGNOSTIC_REPORT_SIGNATURE get() = memberAt(0L)
    val bucketId: GUID get() = memberAt(7912L)
    val reportId: GUID get() = memberAt(7928L)
    val creationTime: platform.windows.FILETIME get() = memberAt(7944L)
    var sizeInBytes: ULong
        get() = memberAt<ULongVar>(7952L).value
        set(value) {
            memberAt<ULongVar>(7952L).value = value
        }
    var cabId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(7960L).value
        set(value) {
            memberAt<COpaquePointerVar>(7960L).value = value
        }
    var reportStatus: UInt
        get() = memberAt<UIntVar>(7968L).value
        set(value) {
            memberAt<UIntVar>(7968L).value = value
        }
    val reportIntegratorId: GUID get() = memberAt(7972L)
    var fileNames: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(7992L).value
        set(value) {
            memberAt<COpaquePointerVar>(7992L).value = value
        }
    var fileCount: UInt
        get() = memberAt<UIntVar>(8000L).value
        set(value) {
            memberAt<UIntVar>(8000L).value = value
        }
    var friendlyEventName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8008L).value
        set(value) {
            memberAt<COpaquePointerVar>(8008L).value = value
        }
    var applicationName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8016L).value
        set(value) {
            memberAt<COpaquePointerVar>(8016L).value = value
        }
    var applicationPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8024L).value
        set(value) {
            memberAt<COpaquePointerVar>(8024L).value = value
        }
    var description: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8032L).value
        set(value) {
            memberAt<COpaquePointerVar>(8032L).value = value
        }
    var bucketIdString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8040L).value
        set(value) {
            memberAt<COpaquePointerVar>(8040L).value = value
        }
    var legacyBucketId: ULong
        get() = memberAt<ULongVar>(8048L).value
        set(value) {
            memberAt<ULongVar>(8048L).value = value
        }
    var reportKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8056L).value
        set(value) {
            memberAt<COpaquePointerVar>(8056L).value = value
        }
}

class DIAGNOSTIC_REPORT_PARAMETER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(778, 2)

    val name: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val value: CPointer<UShortVar> get() = arrayMemberAt(258L)
}

class DIAGNOSTIC_REPORT_SIGNATURE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(7910, 2)

    val eventName: CPointer<UShortVar> get() = arrayMemberAt(0L)
    val parameters: CPointer<DIAGNOSTIC_REPORT_PARAMETER> get() = arrayMemberAt(130L)
}

typealias DdqAccessLevel = Int

const val NoData: Int = 0

const val CurrentUserData: Int = 1

const val AllUserData: Int = 2

typealias HDIAGNOSTIC_DATA_QUERY_SESSION = COpaquePointer?

typealias HDIAGNOSTIC_EVENT_CATEGORY_DESCRIPTION = COpaquePointer?

typealias HDIAGNOSTIC_EVENT_PRODUCER_DESCRIPTION = COpaquePointer?

typealias HDIAGNOSTIC_EVENT_TAG_DESCRIPTION = COpaquePointer?

typealias HDIAGNOSTIC_RECORD = COpaquePointer?

typealias HDIAGNOSTIC_REPORT = COpaquePointer?

