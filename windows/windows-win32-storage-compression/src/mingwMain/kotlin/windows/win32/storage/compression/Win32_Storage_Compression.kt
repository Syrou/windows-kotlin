@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.storage.compression

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(12)

const val COMPRESS_ALGORITHM_INVALID: UInt = 0x0u

const val COMPRESS_ALGORITHM_NULL: UInt = 0x1u

const val COMPRESS_ALGORITHM_MAX: UInt = 0x6u

const val COMPRESS_RAW: UInt = 0x20000000u

fun CreateCompressor(Algorithm: UInt, AllocationRoutines: CPointer<*>?, CompressorHandle: CPointer<*>?): Int = proc(procs, 0, "Cabinet.dll", "CreateCompressor").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Algorithm.toInt(), address(AllocationRoutines), address(CompressorHandle))

fun CreateCompressor(Algorithm: UInt, AllocationRoutines: CValuesRef<*>?, CompressorHandle: CValuesRef<*>?): Int = memScoped { CreateCompressor(Algorithm, AllocationRoutines?.getPointer(this), CompressorHandle?.getPointer(this)) }

fun SetCompressorInformation(CompressorHandle: CPointer<*>?, CompressInformationClass: Int, CompressInformation: CPointer<*>?, CompressInformationSize: ULong): Int = proc(procs, 1, "Cabinet.dll", "SetCompressorInformation").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(CompressorHandle), CompressInformationClass, address(CompressInformation), CompressInformationSize.toLong())

fun SetCompressorInformation(CompressorHandle: CValuesRef<*>?, CompressInformationClass: Int, CompressInformation: CValuesRef<*>?, CompressInformationSize: ULong): Int = memScoped { SetCompressorInformation(CompressorHandle?.getPointer(this), CompressInformationClass, CompressInformation?.getPointer(this), CompressInformationSize) }

fun QueryCompressorInformation(CompressorHandle: CPointer<*>?, CompressInformationClass: Int, CompressInformation: CPointer<*>?, CompressInformationSize: ULong): Int = proc(procs, 2, "Cabinet.dll", "QueryCompressorInformation").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(CompressorHandle), CompressInformationClass, address(CompressInformation), CompressInformationSize.toLong())

fun QueryCompressorInformation(CompressorHandle: CValuesRef<*>?, CompressInformationClass: Int, CompressInformation: CValuesRef<*>?, CompressInformationSize: ULong): Int = memScoped { QueryCompressorInformation(CompressorHandle?.getPointer(this), CompressInformationClass, CompressInformation?.getPointer(this), CompressInformationSize) }

fun Compress(CompressorHandle: CPointer<*>?, UncompressedData: CPointer<*>?, UncompressedDataSize: ULong, CompressedBuffer: CPointer<*>?, CompressedBufferSize: ULong, CompressedDataSize: CPointer<*>?): Int = proc(procs, 3, "Cabinet.dll", "Compress").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(CompressorHandle), address(UncompressedData), UncompressedDataSize.toLong(), address(CompressedBuffer), CompressedBufferSize.toLong(), address(CompressedDataSize))

fun Compress(CompressorHandle: CValuesRef<*>?, UncompressedData: CValuesRef<*>?, UncompressedDataSize: ULong, CompressedBuffer: CValuesRef<*>?, CompressedBufferSize: ULong, CompressedDataSize: CValuesRef<*>?): Int = memScoped { Compress(CompressorHandle?.getPointer(this), UncompressedData?.getPointer(this), UncompressedDataSize, CompressedBuffer?.getPointer(this), CompressedBufferSize, CompressedDataSize?.getPointer(this)) }

fun ResetCompressor(CompressorHandle: CPointer<*>?): Int = proc(procs, 4, "Cabinet.dll", "ResetCompressor").toCPointer<CFunction<(Long) -> Int>>()!!(address(CompressorHandle))

fun ResetCompressor(CompressorHandle: CValuesRef<*>?): Int = memScoped { ResetCompressor(CompressorHandle?.getPointer(this)) }

fun CloseCompressor(CompressorHandle: CPointer<*>?): Int = proc(procs, 5, "Cabinet.dll", "CloseCompressor").toCPointer<CFunction<(Long) -> Int>>()!!(address(CompressorHandle))

fun CloseCompressor(CompressorHandle: CValuesRef<*>?): Int = memScoped { CloseCompressor(CompressorHandle?.getPointer(this)) }

fun CreateDecompressor(Algorithm: UInt, AllocationRoutines: CPointer<*>?, DecompressorHandle: CPointer<*>?): Int = proc(procs, 6, "Cabinet.dll", "CreateDecompressor").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Algorithm.toInt(), address(AllocationRoutines), address(DecompressorHandle))

fun CreateDecompressor(Algorithm: UInt, AllocationRoutines: CValuesRef<*>?, DecompressorHandle: CValuesRef<*>?): Int = memScoped { CreateDecompressor(Algorithm, AllocationRoutines?.getPointer(this), DecompressorHandle?.getPointer(this)) }

fun SetDecompressorInformation(DecompressorHandle: CPointer<*>?, CompressInformationClass: Int, CompressInformation: CPointer<*>?, CompressInformationSize: ULong): Int = proc(procs, 7, "Cabinet.dll", "SetDecompressorInformation").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(DecompressorHandle), CompressInformationClass, address(CompressInformation), CompressInformationSize.toLong())

fun SetDecompressorInformation(DecompressorHandle: CValuesRef<*>?, CompressInformationClass: Int, CompressInformation: CValuesRef<*>?, CompressInformationSize: ULong): Int = memScoped { SetDecompressorInformation(DecompressorHandle?.getPointer(this), CompressInformationClass, CompressInformation?.getPointer(this), CompressInformationSize) }

fun QueryDecompressorInformation(DecompressorHandle: CPointer<*>?, CompressInformationClass: Int, CompressInformation: CPointer<*>?, CompressInformationSize: ULong): Int = proc(procs, 8, "Cabinet.dll", "QueryDecompressorInformation").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(DecompressorHandle), CompressInformationClass, address(CompressInformation), CompressInformationSize.toLong())

fun QueryDecompressorInformation(DecompressorHandle: CValuesRef<*>?, CompressInformationClass: Int, CompressInformation: CValuesRef<*>?, CompressInformationSize: ULong): Int = memScoped { QueryDecompressorInformation(DecompressorHandle?.getPointer(this), CompressInformationClass, CompressInformation?.getPointer(this), CompressInformationSize) }

fun Decompress(DecompressorHandle: CPointer<*>?, CompressedData: CPointer<*>?, CompressedDataSize: ULong, UncompressedBuffer: CPointer<*>?, UncompressedBufferSize: ULong, UncompressedDataSize: CPointer<*>?): Int = proc(procs, 9, "Cabinet.dll", "Decompress").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(DecompressorHandle), address(CompressedData), CompressedDataSize.toLong(), address(UncompressedBuffer), UncompressedBufferSize.toLong(), address(UncompressedDataSize))

fun Decompress(DecompressorHandle: CValuesRef<*>?, CompressedData: CValuesRef<*>?, CompressedDataSize: ULong, UncompressedBuffer: CValuesRef<*>?, UncompressedBufferSize: ULong, UncompressedDataSize: CValuesRef<*>?): Int = memScoped { Decompress(DecompressorHandle?.getPointer(this), CompressedData?.getPointer(this), CompressedDataSize, UncompressedBuffer?.getPointer(this), UncompressedBufferSize, UncompressedDataSize?.getPointer(this)) }

fun ResetDecompressor(DecompressorHandle: CPointer<*>?): Int = proc(procs, 10, "Cabinet.dll", "ResetDecompressor").toCPointer<CFunction<(Long) -> Int>>()!!(address(DecompressorHandle))

fun ResetDecompressor(DecompressorHandle: CValuesRef<*>?): Int = memScoped { ResetDecompressor(DecompressorHandle?.getPointer(this)) }

fun CloseDecompressor(DecompressorHandle: CPointer<*>?): Int = proc(procs, 11, "Cabinet.dll", "CloseDecompressor").toCPointer<CFunction<(Long) -> Int>>()!!(address(DecompressorHandle))

fun CloseDecompressor(DecompressorHandle: CValuesRef<*>?): Int = memScoped { CloseDecompressor(DecompressorHandle?.getPointer(this)) }

typealias COMPRESSOR_HANDLE = COpaquePointer?

typealias COMPRESS_ALGORITHM = UInt

const val COMPRESS_ALGORITHM_MSZIP: UInt = 0x2u

const val COMPRESS_ALGORITHM_XPRESS: UInt = 0x3u

const val COMPRESS_ALGORITHM_XPRESS_HUFF: UInt = 0x4u

const val COMPRESS_ALGORITHM_LZMS: UInt = 0x5u

class COMPRESS_ALLOCATION_ROUTINES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Allocate: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Free: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var UserContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

typealias COMPRESS_INFORMATION_CLASS = Int

const val COMPRESS_INFORMATION_CLASS_INVALID: Int = 0

const val COMPRESS_INFORMATION_CLASS_BLOCK_SIZE: Int = 1

const val COMPRESS_INFORMATION_CLASS_LEVEL: Int = 2

typealias DECOMPRESSOR_HANDLE = COpaquePointer?

