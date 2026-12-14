@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.datadeduplication

import kotlinx.cinterop.*
import windows.runtime.*

const val DEDUP_CHUNKLIB_MAX_CHUNKS_ENUM: UInt = 0x400u

val LIBID_DedupDataPort: CValue<GUID> get() = guidOf(0x8f107207u, 0x1829u, 0x48b2u, 0xa64be61f8e0d9acbuL)

class DDP_FILE_EXTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Length: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Offset: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
}

typealias DEDUP_BACKUP_SUPPORT_PARAM_TYPE = Int

const val DEDUP_RECONSTRUCT_UNOPTIMIZED: Int = 1

const val DEDUP_RECONSTRUCT_OPTIMIZED: Int = 2

class DEDUP_CHUNK_INFO_HASH32(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var ChunkFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ChunkOffsetInStream: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ChunkSize: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    val HashVal: CPointer<UByteVar> get() = arrayMemberAt(24L)
}

class DEDUP_CONTAINER_EXTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var ContainerIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var StartOffset: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var Length: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
}

typealias DEDUP_SET_PARAM_TYPE = Int

const val DEDUP_PT_MinChunkSizeBytes: Int = 1

const val DEDUP_PT_MaxChunkSizeBytes: Int = 2

const val DEDUP_PT_AvgChunkSizeBytes: Int = 3

const val DEDUP_PT_InvariantChunking: Int = 4

const val DEDUP_PT_DisableStrongHashComputation: Int = 5

val DedupBackupSupport: CValue<GUID> get() = guidOf(0x73d6b2adu, 0x2984u, 0x4715u, 0xb2e3924c149744dduL)

class DedupChunk(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    val Hash: DedupHash get() = memberAt(0L)
    var Flags: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var LogicalSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var DataSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias DedupChunkFlags = Int

const val DedupChunkFlags_None: Int = 0

const val DedupChunkFlags_Compressed: Int = 1

typealias DedupChunkingAlgorithm = Int

const val DedupChunkingAlgorithm_Unknonwn: Int = 0

const val DedupChunkingAlgorithm_V1: Int = 1

typealias DedupCompressionAlgorithm = Int

const val DedupCompressionAlgorithm_Unknonwn: Int = 0

const val DedupCompressionAlgorithm_Xpress: Int = 1

val DedupDataPort: CValue<GUID> get() = guidOf(0x8f107207u, 0x1829u, 0x48b2u, 0xa64be61f8e0d9acbuL)

typealias DedupDataPortManagerOption = Int

const val DedupDataPortManagerOption_None: Int = 0

const val DedupDataPortManagerOption_AutoStart: Int = 1

const val DedupDataPortManagerOption_SkipReconciliation: Int = 2

typealias DedupDataPortRequestStatus = Int

const val DedupDataPortRequestStatus_Unknown: Int = 0

const val DedupDataPortRequestStatus_Queued: Int = 1

const val DedupDataPortRequestStatus_Processing: Int = 2

const val DedupDataPortRequestStatus_Partial: Int = 3

const val DedupDataPortRequestStatus_Complete: Int = 4

const val DedupDataPortRequestStatus_Failed: Int = 5

typealias DedupDataPortVolumeStatus = Int

const val DedupDataPortVolumeStatus_Unknown: Int = 0

const val DedupDataPortVolumeStatus_NotEnabled: Int = 1

const val DedupDataPortVolumeStatus_NotAvailable: Int = 2

const val DedupDataPortVolumeStatus_Initializing: Int = 3

const val DedupDataPortVolumeStatus_Ready: Int = 4

const val DedupDataPortVolumeStatus_Maintenance: Int = 5

const val DedupDataPortVolumeStatus_Shutdown: Int = 6

class DedupHash(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val Hash: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

typealias DedupHashingAlgorithm = Int

const val DedupHashingAlgorithm_Unknonwn: Int = 0

const val DedupHashingAlgorithm_V1: Int = 1

class DedupStream(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Path: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Offset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Length: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ChunkCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class DedupStreamEntry(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Hash: DedupHash get() = memberAt(0L)
    var LogicalSize: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var Offset: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

private fun abiIDedupBackupSupport_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4))

open class IDedupBackupSupport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RestoreFiles(NumberOfFiles: UInt, FileFullPaths: CPointer<*>?, Store: CPointer<*>?, Flags: UInt, FileResults: CPointer<*>?): Int = checkHresult(abiIDedupBackupSupport_3(ptr, NumberOfFiles, FileFullPaths, Store, Flags, FileResults))
    fun RestoreFiles(NumberOfFiles: UInt, FileFullPaths: CValuesRef<*>?, Store: CValuesRef<*>?, Flags: UInt, FileResults: CValuesRef<*>?): Int = memScoped { RestoreFiles(NumberOfFiles, FileFullPaths?.getPointer(this), Store?.getPointer(this), Flags, FileResults?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc719d963u, 0x2b2du, 0x415eu, 0xacf77eb7ca596ff4uL)
    }
}

interface IDedupBackupSupportImpl {
    fun RestoreFiles(NumberOfFiles: UInt, FileFullPaths: COpaquePointer?, Store: COpaquePointer?, Flags: UInt, FileResults: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc719d963u, 0x2b2du, 0x415eu, 0xacf77eb7ca596ff4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc719d963u, 0x2b2du, 0x415eu, 0xacf77eb7ca596ff4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDedupBackupSupportImpl).RestoreFiles(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIDedupChunkLibrary_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDedupChunkLibrary_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDedupChunkLibrary_5(self: COpaquePointer?, a0: UInt, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIDedupChunkLibrary_6(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

open class IDedupChunkLibrary(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitializeForPushBuffers(): Int = checkHresult(abiIDedupChunkLibrary_3(ptr))
    fun Uninitialize(): Int = checkHresult(abiIDedupChunkLibrary_4(ptr))
    fun SetParameter(dwParamType: UInt, vParamValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIDedupChunkLibrary_5(ptr, dwParamType, vParamValue))
    fun StartChunking(iidIteratorInterfaceID: CValue<GUID>, ppChunksEnum: CPointer<*>?): Int = checkHresult(abiIDedupChunkLibrary_6(ptr, iidIteratorInterfaceID, ppChunksEnum))
    fun StartChunking(iidIteratorInterfaceID: CValue<GUID>, ppChunksEnum: CValuesRef<*>?): Int = memScoped { StartChunking(iidIteratorInterfaceID, ppChunksEnum?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb5144d7u, 0x2720u, 0x4dccu, 0x877778597416ec23uL)
    }
}

interface IDedupChunkLibraryImpl {
    fun InitializeForPushBuffers(): Int
    fun Uninitialize(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb5144d7u, 0x2720u, 0x4dccu, 0x877778597416ec23uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbb5144d7u, 0x2720u, 0x4dccu, 0x877778597416ec23uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDedupChunkLibraryImpl).InitializeForPushBuffers() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDedupChunkLibraryImpl).Uninitialize() } },
                null,
                null,
            ))
        }
    }
}

private fun abiIDedupDataPort_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDedupDataPort_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDedupDataPort_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIDedupDataPort_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIDedupDataPort_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIDedupDataPort_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIDedupDataPort_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDedupDataPort_10(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8)) }

private fun abiIDedupDataPort_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDedupDataPort_12(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), a2.toInt(), address(a3), address(a4), address(a5), address(a6), address(a7), address(a8)) }

private fun abiIDedupDataPort_13(self: COpaquePointer?, a0: CValue<GUID>, a1: CPointer<*>?): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), address(a1)) }

private fun abiIDedupDataPort_14(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = memScoped { method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt(), address(a2), address(a3), address(a4), address(a5)) }

open class IDedupDataPort(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStatus(pStatus: CPointer<*>?, pDataHeadroomMb: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_3(ptr, pStatus, pDataHeadroomMb))
    fun GetStatus(pStatus: CValuesRef<*>?, pDataHeadroomMb: CValuesRef<*>?): Int = memScoped { GetStatus(pStatus?.getPointer(this), pDataHeadroomMb?.getPointer(this)) }
    fun LookupChunks(Count: UInt, pHashes: CPointer<*>?, pRequestId: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_4(ptr, Count, pHashes, pRequestId))
    fun LookupChunks(Count: UInt, pHashes: CValuesRef<*>?, pRequestId: CValuesRef<*>?): Int = memScoped { LookupChunks(Count, pHashes?.getPointer(this), pRequestId?.getPointer(this)) }
    fun InsertChunks(ChunkCount: UInt, pChunkMetadata: CPointer<*>?, DataByteCount: UInt, pChunkData: CPointer<*>?, pRequestId: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_5(ptr, ChunkCount, pChunkMetadata, DataByteCount, pChunkData, pRequestId))
    fun InsertChunks(ChunkCount: UInt, pChunkMetadata: CValuesRef<*>?, DataByteCount: UInt, pChunkData: CValuesRef<*>?, pRequestId: CValuesRef<*>?): Int = memScoped { InsertChunks(ChunkCount, pChunkMetadata?.getPointer(this), DataByteCount, pChunkData?.getPointer(this), pRequestId?.getPointer(this)) }
    fun InsertChunksWithStream(ChunkCount: UInt, pChunkMetadata: CPointer<*>?, DataByteCount: UInt, pChunkDataStream: CPointer<*>?, pRequestId: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_6(ptr, ChunkCount, pChunkMetadata, DataByteCount, pChunkDataStream, pRequestId))
    fun InsertChunksWithStream(ChunkCount: UInt, pChunkMetadata: CValuesRef<*>?, DataByteCount: UInt, pChunkDataStream: CValuesRef<*>?, pRequestId: CValuesRef<*>?): Int = memScoped { InsertChunksWithStream(ChunkCount, pChunkMetadata?.getPointer(this), DataByteCount, pChunkDataStream?.getPointer(this), pRequestId?.getPointer(this)) }
    fun CommitStreams(StreamCount: UInt, pStreams: CPointer<*>?, EntryCount: UInt, pEntries: CPointer<*>?, pRequestId: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_7(ptr, StreamCount, pStreams, EntryCount, pEntries, pRequestId))
    fun CommitStreams(StreamCount: UInt, pStreams: CValuesRef<*>?, EntryCount: UInt, pEntries: CValuesRef<*>?, pRequestId: CValuesRef<*>?): Int = memScoped { CommitStreams(StreamCount, pStreams?.getPointer(this), EntryCount, pEntries?.getPointer(this), pRequestId?.getPointer(this)) }
    fun CommitStreamsWithStream(StreamCount: UInt, pStreams: CPointer<*>?, EntryCount: UInt, pEntriesStream: CPointer<*>?, pRequestId: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_8(ptr, StreamCount, pStreams, EntryCount, pEntriesStream, pRequestId))
    fun CommitStreamsWithStream(StreamCount: UInt, pStreams: CValuesRef<*>?, EntryCount: UInt, pEntriesStream: CValuesRef<*>?, pRequestId: CValuesRef<*>?): Int = memScoped { CommitStreamsWithStream(StreamCount, pStreams?.getPointer(this), EntryCount, pEntriesStream?.getPointer(this), pRequestId?.getPointer(this)) }
    fun GetStreams(StreamCount: UInt, pStreamPaths: CPointer<*>?, pRequestId: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_9(ptr, StreamCount, pStreamPaths, pRequestId))
    fun GetStreams(StreamCount: UInt, pStreamPaths: CValuesRef<*>?, pRequestId: CValuesRef<*>?): Int = memScoped { GetStreams(StreamCount, pStreamPaths?.getPointer(this), pRequestId?.getPointer(this)) }
    fun GetStreamsResults(RequestId: CValue<GUID>, MaxWaitMs: UInt, StreamEntryIndex: UInt, pStreamCount: CPointer<*>?, ppStreams: CPointer<*>?, pEntryCount: CPointer<*>?, ppEntries: CPointer<*>?, pStatus: CPointer<*>?, ppItemResults: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_10(ptr, RequestId, MaxWaitMs, StreamEntryIndex, pStreamCount, ppStreams, pEntryCount, ppEntries, pStatus, ppItemResults))
    fun GetStreamsResults(RequestId: CValue<GUID>, MaxWaitMs: UInt, StreamEntryIndex: UInt, pStreamCount: CValuesRef<*>?, ppStreams: CValuesRef<*>?, pEntryCount: CValuesRef<*>?, ppEntries: CValuesRef<*>?, pStatus: CValuesRef<*>?, ppItemResults: CValuesRef<*>?): Int = memScoped { GetStreamsResults(RequestId, MaxWaitMs, StreamEntryIndex, pStreamCount?.getPointer(this), ppStreams?.getPointer(this), pEntryCount?.getPointer(this), ppEntries?.getPointer(this), pStatus?.getPointer(this), ppItemResults?.getPointer(this)) }
    fun GetChunks(Count: UInt, pHashes: CPointer<*>?, pRequestId: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_11(ptr, Count, pHashes, pRequestId))
    fun GetChunks(Count: UInt, pHashes: CValuesRef<*>?, pRequestId: CValuesRef<*>?): Int = memScoped { GetChunks(Count, pHashes?.getPointer(this), pRequestId?.getPointer(this)) }
    fun GetChunksResults(RequestId: CValue<GUID>, MaxWaitMs: UInt, ChunkIndex: UInt, pChunkCount: CPointer<*>?, ppChunkMetadata: CPointer<*>?, pDataByteCount: CPointer<*>?, ppChunkData: CPointer<*>?, pStatus: CPointer<*>?, ppItemResults: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_12(ptr, RequestId, MaxWaitMs, ChunkIndex, pChunkCount, ppChunkMetadata, pDataByteCount, ppChunkData, pStatus, ppItemResults))
    fun GetChunksResults(RequestId: CValue<GUID>, MaxWaitMs: UInt, ChunkIndex: UInt, pChunkCount: CValuesRef<*>?, ppChunkMetadata: CValuesRef<*>?, pDataByteCount: CValuesRef<*>?, ppChunkData: CValuesRef<*>?, pStatus: CValuesRef<*>?, ppItemResults: CValuesRef<*>?): Int = memScoped { GetChunksResults(RequestId, MaxWaitMs, ChunkIndex, pChunkCount?.getPointer(this), ppChunkMetadata?.getPointer(this), pDataByteCount?.getPointer(this), ppChunkData?.getPointer(this), pStatus?.getPointer(this), ppItemResults?.getPointer(this)) }
    fun GetRequestStatus(RequestId: CValue<GUID>, pStatus: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_13(ptr, RequestId, pStatus))
    fun GetRequestStatus(RequestId: CValue<GUID>, pStatus: CValuesRef<*>?): Int = memScoped { GetRequestStatus(RequestId, pStatus?.getPointer(this)) }
    fun GetRequestResults(RequestId: CValue<GUID>, MaxWaitMs: UInt, pBatchResult: CPointer<*>?, pBatchCount: CPointer<*>?, pStatus: CPointer<*>?, ppItemResults: CPointer<*>?): Int = checkHresult(abiIDedupDataPort_14(ptr, RequestId, MaxWaitMs, pBatchResult, pBatchCount, pStatus, ppItemResults))
    fun GetRequestResults(RequestId: CValue<GUID>, MaxWaitMs: UInt, pBatchResult: CValuesRef<*>?, pBatchCount: CValuesRef<*>?, pStatus: CValuesRef<*>?, ppItemResults: CValuesRef<*>?): Int = memScoped { GetRequestResults(RequestId, MaxWaitMs, pBatchResult?.getPointer(this), pBatchCount?.getPointer(this), pStatus?.getPointer(this), ppItemResults?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7963d734u, 0x40a9u, 0x4ea3u, 0xbbf65a89d26f7ae8uL)
    }
}

interface IDedupDataPortImpl {
    fun GetStatus(pStatus: COpaquePointer?, pDataHeadroomMb: COpaquePointer?): Int
    fun LookupChunks(Count: UInt, pHashes: COpaquePointer?, pRequestId: COpaquePointer?): Int
    fun InsertChunks(ChunkCount: UInt, pChunkMetadata: COpaquePointer?, DataByteCount: UInt, pChunkData: COpaquePointer?, pRequestId: COpaquePointer?): Int
    fun InsertChunksWithStream(ChunkCount: UInt, pChunkMetadata: COpaquePointer?, DataByteCount: UInt, pChunkDataStream: COpaquePointer?, pRequestId: COpaquePointer?): Int
    fun CommitStreams(StreamCount: UInt, pStreams: COpaquePointer?, EntryCount: UInt, pEntries: COpaquePointer?, pRequestId: COpaquePointer?): Int
    fun CommitStreamsWithStream(StreamCount: UInt, pStreams: COpaquePointer?, EntryCount: UInt, pEntriesStream: COpaquePointer?, pRequestId: COpaquePointer?): Int
    fun GetStreams(StreamCount: UInt, pStreamPaths: COpaquePointer?, pRequestId: COpaquePointer?): Int
    fun GetChunks(Count: UInt, pHashes: COpaquePointer?, pRequestId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7963d734u, 0x40a9u, 0x4ea3u, 0xbbf65a89d26f7ae8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7963d734u, 0x40a9u, 0x4ea3u, 0xbbf65a89d26f7ae8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDedupDataPortImpl).GetStatus(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDedupDataPortImpl).LookupChunks(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDedupDataPortImpl).InsertChunks(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDedupDataPortImpl).InsertChunksWithStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDedupDataPortImpl).CommitStreams(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDedupDataPortImpl).CommitStreamsWithStream(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDedupDataPortImpl).GetStreams(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDedupDataPortImpl).GetChunks(a0, a1, a2) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIDedupDataPortManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIDedupDataPortManager_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDedupDataPortManager_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IDedupDataPortManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetConfiguration(pMinChunkSize: CPointer<*>?, pMaxChunkSize: CPointer<*>?, pChunkingAlgorithm: CPointer<*>?, pHashingAlgorithm: CPointer<*>?, pCompressionAlgorithm: CPointer<*>?): Int = checkHresult(abiIDedupDataPortManager_3(ptr, pMinChunkSize, pMaxChunkSize, pChunkingAlgorithm, pHashingAlgorithm, pCompressionAlgorithm))
    fun GetConfiguration(pMinChunkSize: CValuesRef<*>?, pMaxChunkSize: CValuesRef<*>?, pChunkingAlgorithm: CValuesRef<*>?, pHashingAlgorithm: CValuesRef<*>?, pCompressionAlgorithm: CValuesRef<*>?): Int = memScoped { GetConfiguration(pMinChunkSize?.getPointer(this), pMaxChunkSize?.getPointer(this), pChunkingAlgorithm?.getPointer(this), pHashingAlgorithm?.getPointer(this), pCompressionAlgorithm?.getPointer(this)) }
    fun GetVolumeStatus(Options: UInt, Path: CPointer<*>?, pStatus: CPointer<*>?): Int = checkHresult(abiIDedupDataPortManager_4(ptr, Options, Path, pStatus))
    fun GetVolumeStatus(Options: UInt, Path: CValuesRef<*>?, pStatus: CValuesRef<*>?): Int = memScoped { GetVolumeStatus(Options, Path?.getPointer(this), pStatus?.getPointer(this)) }
    fun GetVolumeDataPort(Options: UInt, Path: CPointer<*>?, ppDataPort: CPointer<*>?): Int = checkHresult(abiIDedupDataPortManager_5(ptr, Options, Path, ppDataPort))
    fun GetVolumeDataPort(Options: UInt, Path: CValuesRef<*>?, ppDataPort: CValuesRef<*>?): Int = memScoped { GetVolumeDataPort(Options, Path?.getPointer(this), ppDataPort?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44677452u, 0xb90au, 0x445eu, 0x8192cdcfe81511fbuL)
    }
}

interface IDedupDataPortManagerImpl {
    fun GetConfiguration(pMinChunkSize: COpaquePointer?, pMaxChunkSize: COpaquePointer?, pChunkingAlgorithm: COpaquePointer?, pHashingAlgorithm: COpaquePointer?, pCompressionAlgorithm: COpaquePointer?): Int
    fun GetVolumeStatus(Options: UInt, Path: COpaquePointer?, pStatus: COpaquePointer?): Int
    fun GetVolumeDataPort(Options: UInt, Path: COpaquePointer?, ppDataPort: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44677452u, 0xb90au, 0x445eu, 0x8192cdcfe81511fbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x44677452u, 0xb90au, 0x445eu, 0x8192cdcfe81511fbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDedupDataPortManagerImpl).GetConfiguration(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDedupDataPortManagerImpl).GetVolumeStatus(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDedupDataPortManagerImpl).GetVolumeDataPort(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDedupIterateChunksHash32_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDedupIterateChunksHash32_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDedupIterateChunksHash32_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDedupIterateChunksHash32_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDedupIterateChunksHash32(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun PushBuffer(pBuffer: CPointer<*>?, ulBufferLength: UInt): Int = checkHresult(abiIDedupIterateChunksHash32_3(ptr, pBuffer, ulBufferLength))
    fun PushBuffer(pBuffer: CValuesRef<*>?, ulBufferLength: UInt): Int = memScoped { PushBuffer(pBuffer?.getPointer(this), ulBufferLength) }
    fun Next(ulMaxChunks: UInt, pArrChunks: CPointer<*>?, pulFetched: CPointer<*>?): Int = checkHresult(abiIDedupIterateChunksHash32_4(ptr, ulMaxChunks, pArrChunks, pulFetched))
    fun Next(ulMaxChunks: UInt, pArrChunks: CValuesRef<*>?, pulFetched: CValuesRef<*>?): Int = memScoped { Next(ulMaxChunks, pArrChunks?.getPointer(this), pulFetched?.getPointer(this)) }
    fun Drain(): Int = checkHresult(abiIDedupIterateChunksHash32_5(ptr))
    fun Reset(): Int = checkHresult(abiIDedupIterateChunksHash32_6(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90b584d3u, 0x72aau, 0x400fu, 0x9767cad866a5a2d8uL)
    }
}

interface IDedupIterateChunksHash32Impl {
    fun PushBuffer(pBuffer: COpaquePointer?, ulBufferLength: UInt): Int
    fun Next(ulMaxChunks: UInt, pArrChunks: COpaquePointer?, pulFetched: COpaquePointer?): Int
    fun Drain(): Int
    fun Reset(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90b584d3u, 0x72aau, 0x400fu, 0x9767cad866a5a2d8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x90b584d3u, 0x72aau, 0x400fu, 0x9767cad866a5a2d8uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDedupIterateChunksHash32Impl).PushBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDedupIterateChunksHash32Impl).Next(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDedupIterateChunksHash32Impl).Drain() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDedupIterateChunksHash32Impl).Reset() } },
            ))
        }
    }
}

private fun abiIDedupReadFileCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3), address(a4), a5.toInt())

private fun abiIDedupReadFileCallback_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIDedupReadFileCallback_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IDedupReadFileCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReadBackupFile(FileFullPath: CPointer<*>?, FileOffset: Long, SizeToRead: UInt, FileBuffer: CPointer<*>?, ReturnedSize: CPointer<*>?, Flags: UInt): Int = checkHresult(abiIDedupReadFileCallback_3(ptr, FileFullPath, FileOffset, SizeToRead, FileBuffer, ReturnedSize, Flags))
    fun ReadBackupFile(FileFullPath: CValuesRef<*>?, FileOffset: Long, SizeToRead: UInt, FileBuffer: CValuesRef<*>?, ReturnedSize: CValuesRef<*>?, Flags: UInt): Int = memScoped { ReadBackupFile(FileFullPath?.getPointer(this), FileOffset, SizeToRead, FileBuffer?.getPointer(this), ReturnedSize?.getPointer(this), Flags) }
    fun OrderContainersRestore(NumberOfContainers: UInt, ContainerPaths: CPointer<*>?, ReadPlanEntries: CPointer<*>?, ReadPlan: CPointer<*>?): Int = checkHresult(abiIDedupReadFileCallback_4(ptr, NumberOfContainers, ContainerPaths, ReadPlanEntries, ReadPlan))
    fun OrderContainersRestore(NumberOfContainers: UInt, ContainerPaths: CValuesRef<*>?, ReadPlanEntries: CValuesRef<*>?, ReadPlan: CValuesRef<*>?): Int = memScoped { OrderContainersRestore(NumberOfContainers, ContainerPaths?.getPointer(this), ReadPlanEntries?.getPointer(this), ReadPlan?.getPointer(this)) }
    fun PreviewContainerRead(FileFullPath: CPointer<*>?, NumberOfReads: UInt, ReadOffsets: CPointer<*>?): Int = checkHresult(abiIDedupReadFileCallback_5(ptr, FileFullPath, NumberOfReads, ReadOffsets))
    fun PreviewContainerRead(FileFullPath: CValuesRef<*>?, NumberOfReads: UInt, ReadOffsets: CValuesRef<*>?): Int = memScoped { PreviewContainerRead(FileFullPath?.getPointer(this), NumberOfReads, ReadOffsets?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bacc67au, 0x2f1du, 0x42d0u, 0x897e6ff62dd533bbuL)
    }
}

interface IDedupReadFileCallbackImpl {
    fun ReadBackupFile(FileFullPath: COpaquePointer?, FileOffset: Long, SizeToRead: UInt, FileBuffer: COpaquePointer?, ReturnedSize: COpaquePointer?, Flags: UInt): Int
    fun OrderContainersRestore(NumberOfContainers: UInt, ContainerPaths: COpaquePointer?, ReadPlanEntries: COpaquePointer?, ReadPlan: COpaquePointer?): Int
    fun PreviewContainerRead(FileFullPath: COpaquePointer?, NumberOfReads: UInt, ReadOffsets: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bacc67au, 0x2f1du, 0x42d0u, 0x897e6ff62dd533bbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7bacc67au, 0x2f1du, 0x42d0u, 0x897e6ff62dd533bbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Long, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IDedupReadFileCallbackImpl).ReadBackupFile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDedupReadFileCallbackImpl).OrderContainersRestore(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDedupReadFileCallbackImpl).PreviewContainerRead(a0, a1, a2) } },
            ))
        }
    }
}

