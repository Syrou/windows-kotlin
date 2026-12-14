@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.remotedifferentialcompression

import kotlinx.cinterop.*
import windows.runtime.*

const val RDCE_TABLE_FULL: UInt = 0x80040001u

const val RDCE_TABLE_CORRUPT: UInt = 0x80040002u

const val MSRDC_SIGNATURE_HASHSIZE: UInt = 0x10u

const val SimilarityFileIdMinSize: UInt = 0x4u

const val SimilarityFileIdMaxSize: UInt = 0x20u

const val MSRDC_VERSION: UInt = 0x10000u

const val MSRDC_MINIMUM_COMPATIBLE_APP_VERSION: UInt = 0x10000u

const val MSRDC_MINIMUM_DEPTH: UInt = 0x1u

const val MSRDC_MAXIMUM_DEPTH: UInt = 0x8u

const val MSRDC_MINIMUM_COMPAREBUFFER: UInt = 0x186a0u

const val MSRDC_MAXIMUM_COMPAREBUFFER: UInt = 0x40000000u

const val MSRDC_DEFAULT_COMPAREBUFFER: UInt = 0x30d400u

const val MSRDC_MINIMUM_INPUTBUFFERSIZE: UInt = 0x400u

const val MSRDC_MINIMUM_HORIZONSIZE: UInt = 0x80u

const val MSRDC_MAXIMUM_HORIZONSIZE: UInt = 0x4000u

const val MSRDC_MINIMUM_HASHWINDOWSIZE: UInt = 0x2u

const val MSRDC_MAXIMUM_HASHWINDOWSIZE: UInt = 0x60u

const val MSRDC_DEFAULT_HASHWINDOWSIZE_1: UInt = 0x30u

const val MSRDC_DEFAULT_HORIZONSIZE_1: UInt = 0x400u

const val MSRDC_DEFAULT_HASHWINDOWSIZE_N: UInt = 0x2u

const val MSRDC_DEFAULT_HORIZONSIZE_N: UInt = 0x80u

const val MSRDC_MAXIMUM_TRAITVALUE: UInt = 0x3fu

const val MSRDC_MINIMUM_MATCHESREQUIRED: UInt = 0x1u

const val MSRDC_MAXIMUM_MATCHESREQUIRED: UInt = 0x10u

class FindSimilarFileIndexResults(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var m_FileIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_MatchCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

val FindSimilarResults: CValue<GUID> get() = guidOf(0x96236a93u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

typealias GeneratorParametersType = Int

const val RDCGENTYPE_Unused: Int = 0

const val RDCGENTYPE_FilterMax: Int = 1

private fun abiIFindSimilarResults_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFindSimilarResults_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IFindSimilarResults(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetSize(size: CPointer<*>?): Int = checkHresult(abiIFindSimilarResults_3(ptr, size))
    fun GetSize(size: CValuesRef<*>?): Int = memScoped { GetSize(size?.getPointer(this)) }
    fun GetNextFileId(numTraitsMatched: CPointer<*>?, similarityFileId: CPointer<*>?): Int = checkHresult(abiIFindSimilarResults_4(ptr, numTraitsMatched, similarityFileId))
    fun GetNextFileId(numTraitsMatched: CValuesRef<*>?, similarityFileId: CValuesRef<*>?): Int = memScoped { GetNextFileId(numTraitsMatched?.getPointer(this), similarityFileId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a81u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface IFindSimilarResultsImpl {
    fun GetSize(size: COpaquePointer?): Int
    fun GetNextFileId(numTraitsMatched: COpaquePointer?, similarityFileId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a81u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a81u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IFindSimilarResultsImpl).GetSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IFindSimilarResultsImpl).GetNextFileId(a0, a1) } },
            ))
        }
    }
}

private fun abiIRdcComparator_3(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

open class IRdcComparator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Process(endOfInput: Int, endOfOutput: CPointer<*>?, inputBuffer: CPointer<*>?, outputBuffer: CPointer<*>?, rdc_ErrorCode: CPointer<*>?): Int = checkHresult(abiIRdcComparator_3(ptr, endOfInput, endOfOutput, inputBuffer, outputBuffer, rdc_ErrorCode))
    fun Process(endOfInput: Int, endOfOutput: CValuesRef<*>?, inputBuffer: CValuesRef<*>?, outputBuffer: CValuesRef<*>?, rdc_ErrorCode: CValuesRef<*>?): Int = memScoped { Process(endOfInput, endOfOutput?.getPointer(this), inputBuffer?.getPointer(this), outputBuffer?.getPointer(this), rdc_ErrorCode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a77u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface IRdcComparatorImpl {
    fun Process(endOfInput: Int, endOfOutput: COpaquePointer?, inputBuffer: COpaquePointer?, outputBuffer: COpaquePointer?, rdc_ErrorCode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a77u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a77u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IRdcComparatorImpl).Process(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIRdcFileReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRdcFileReader_4(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2), address(a3), address(a4))

private fun abiIRdcFileReader_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRdcFileReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFileSize(fileSize: CPointer<*>?): Int = checkHresult(abiIRdcFileReader_3(ptr, fileSize))
    fun GetFileSize(fileSize: CValuesRef<*>?): Int = memScoped { GetFileSize(fileSize?.getPointer(this)) }
    fun Read(offsetFileStart: ULong, bytesToRead: UInt, bytesActuallyRead: CPointer<*>?, buffer: CPointer<*>?, eof: CPointer<*>?): Int = checkHresult(abiIRdcFileReader_4(ptr, offsetFileStart, bytesToRead, bytesActuallyRead, buffer, eof))
    fun Read(offsetFileStart: ULong, bytesToRead: UInt, bytesActuallyRead: CValuesRef<*>?, buffer: CValuesRef<*>?, eof: CValuesRef<*>?): Int = memScoped { Read(offsetFileStart, bytesToRead, bytesActuallyRead?.getPointer(this), buffer?.getPointer(this), eof?.getPointer(this)) }
    fun GetFilePosition(offsetFromStart: CPointer<*>?): Int = checkHresult(abiIRdcFileReader_5(ptr, offsetFromStart))
    fun GetFilePosition(offsetFromStart: CValuesRef<*>?): Int = memScoped { GetFilePosition(offsetFromStart?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a74u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface IRdcFileReaderImpl {
    fun GetFileSize(fileSize: COpaquePointer?): Int
    fun Read(offsetFileStart: ULong, bytesToRead: UInt, bytesActuallyRead: COpaquePointer?, buffer: COpaquePointer?, eof: COpaquePointer?): Int
    fun GetFilePosition(offsetFromStart: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a74u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a74u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRdcFileReaderImpl).GetFileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IRdcFileReaderImpl).Read(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRdcFileReaderImpl).GetFilePosition(a0) } },
            ))
        }
    }
}

private fun abiIRdcFileWriter_6(self: COpaquePointer?, a0: ULong, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1.toInt(), address(a2))

private fun abiIRdcFileWriter_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRdcFileWriter_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRdcFileWriter(ptr: COpaquePointer) : IRdcFileReader(ptr) {
    fun Write(offsetFileStart: ULong, bytesToWrite: UInt, buffer: CPointer<*>?): Int = checkHresult(abiIRdcFileWriter_6(ptr, offsetFileStart, bytesToWrite, buffer))
    fun Write(offsetFileStart: ULong, bytesToWrite: UInt, buffer: CValuesRef<*>?): Int = memScoped { Write(offsetFileStart, bytesToWrite, buffer?.getPointer(this)) }
    fun Truncate(): Int = checkHresult(abiIRdcFileWriter_7(ptr))
    fun DeleteOnClose(): Int = checkHresult(abiIRdcFileWriter_8(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a75u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface IRdcFileWriterImpl : IRdcFileReaderImpl {
    fun Write(offsetFileStart: ULong, bytesToWrite: UInt, buffer: COpaquePointer?): Int
    fun Truncate(): Int
    fun DeleteOnClose(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a75u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a75u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL), guidOf(0x96236a74u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRdcFileWriterImpl).GetFileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IRdcFileWriterImpl).Read(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRdcFileWriterImpl).GetFilePosition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRdcFileWriterImpl).Write(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRdcFileWriterImpl).Truncate() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRdcFileWriterImpl).DeleteOnClose() } },
            ))
        }
    }
}

private fun abiIRdcGenerator_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIRdcGenerator_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), a3.toInt(), address(a4), address(a5))

open class IRdcGenerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetGeneratorParameters(level: UInt, iGeneratorParameters: CPointer<*>?): Int = checkHresult(abiIRdcGenerator_3(ptr, level, iGeneratorParameters))
    fun GetGeneratorParameters(level: UInt, iGeneratorParameters: CValuesRef<*>?): Int = memScoped { GetGeneratorParameters(level, iGeneratorParameters?.getPointer(this)) }
    fun Process(endOfInput: Int, endOfOutput: CPointer<*>?, inputBuffer: CPointer<*>?, depth: UInt, outputBuffers: CPointer<*>?, rdc_ErrorCode: CPointer<*>?): Int = checkHresult(abiIRdcGenerator_4(ptr, endOfInput, endOfOutput, inputBuffer, depth, outputBuffers, rdc_ErrorCode))
    fun Process(endOfInput: Int, endOfOutput: CValuesRef<*>?, inputBuffer: CValuesRef<*>?, depth: UInt, outputBuffers: CValuesRef<*>?, rdc_ErrorCode: CValuesRef<*>?): Int = memScoped { Process(endOfInput, endOfOutput?.getPointer(this), inputBuffer?.getPointer(this), depth, outputBuffers?.getPointer(this), rdc_ErrorCode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a73u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface IRdcGeneratorImpl {
    fun GetGeneratorParameters(level: UInt, iGeneratorParameters: COpaquePointer?): Int
    fun Process(endOfInput: Int, endOfOutput: COpaquePointer?, inputBuffer: COpaquePointer?, depth: UInt, outputBuffers: COpaquePointer?, rdc_ErrorCode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a73u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a73u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IRdcGeneratorImpl).GetGeneratorParameters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IRdcGeneratorImpl).Process(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIRdcGeneratorFilterMaxParameters_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRdcGeneratorFilterMaxParameters_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIRdcGeneratorFilterMaxParameters_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRdcGeneratorFilterMaxParameters_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IRdcGeneratorFilterMaxParameters(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetHorizonSize(horizonSize: CPointer<*>?): Int = checkHresult(abiIRdcGeneratorFilterMaxParameters_3(ptr, horizonSize))
    fun GetHorizonSize(horizonSize: CValuesRef<*>?): Int = memScoped { GetHorizonSize(horizonSize?.getPointer(this)) }
    fun SetHorizonSize(horizonSize: UInt): Int = checkHresult(abiIRdcGeneratorFilterMaxParameters_4(ptr, horizonSize))
    fun GetHashWindowSize(hashWindowSize: CPointer<*>?): Int = checkHresult(abiIRdcGeneratorFilterMaxParameters_5(ptr, hashWindowSize))
    fun GetHashWindowSize(hashWindowSize: CValuesRef<*>?): Int = memScoped { GetHashWindowSize(hashWindowSize?.getPointer(this)) }
    fun SetHashWindowSize(hashWindowSize: UInt): Int = checkHresult(abiIRdcGeneratorFilterMaxParameters_6(ptr, hashWindowSize))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a72u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface IRdcGeneratorFilterMaxParametersImpl {
    fun GetHorizonSize(horizonSize: COpaquePointer?): Int
    fun SetHorizonSize(horizonSize: UInt): Int
    fun GetHashWindowSize(hashWindowSize: COpaquePointer?): Int
    fun SetHashWindowSize(hashWindowSize: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a72u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a72u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRdcGeneratorFilterMaxParametersImpl).GetHorizonSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRdcGeneratorFilterMaxParametersImpl).SetHorizonSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRdcGeneratorFilterMaxParametersImpl).GetHashWindowSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IRdcGeneratorFilterMaxParametersImpl).SetHashWindowSize(a0) } },
            ))
        }
    }
}

private fun abiIRdcGeneratorParameters_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRdcGeneratorParameters_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRdcGeneratorParameters_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRdcGeneratorParameters_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IRdcGeneratorParameters(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetGeneratorParametersType(parametersType: CPointer<*>?): Int = checkHresult(abiIRdcGeneratorParameters_3(ptr, parametersType))
    fun GetGeneratorParametersType(parametersType: CValuesRef<*>?): Int = memScoped { GetGeneratorParametersType(parametersType?.getPointer(this)) }
    fun GetParametersVersion(currentVersion: CPointer<*>?, minimumCompatibleAppVersion: CPointer<*>?): Int = checkHresult(abiIRdcGeneratorParameters_4(ptr, currentVersion, minimumCompatibleAppVersion))
    fun GetParametersVersion(currentVersion: CValuesRef<*>?, minimumCompatibleAppVersion: CValuesRef<*>?): Int = memScoped { GetParametersVersion(currentVersion?.getPointer(this), minimumCompatibleAppVersion?.getPointer(this)) }
    fun GetSerializeSize(size: CPointer<*>?): Int = checkHresult(abiIRdcGeneratorParameters_5(ptr, size))
    fun GetSerializeSize(size: CValuesRef<*>?): Int = memScoped { GetSerializeSize(size?.getPointer(this)) }
    fun Serialize(size: UInt, parametersBlob: CPointer<*>?, bytesWritten: CPointer<*>?): Int = checkHresult(abiIRdcGeneratorParameters_6(ptr, size, parametersBlob, bytesWritten))
    fun Serialize(size: UInt, parametersBlob: CValuesRef<*>?, bytesWritten: CValuesRef<*>?): Int = memScoped { Serialize(size, parametersBlob?.getPointer(this), bytesWritten?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a71u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface IRdcGeneratorParametersImpl {
    fun GetGeneratorParametersType(parametersType: COpaquePointer?): Int
    fun GetParametersVersion(currentVersion: COpaquePointer?, minimumCompatibleAppVersion: COpaquePointer?): Int
    fun GetSerializeSize(size: COpaquePointer?): Int
    fun Serialize(size: UInt, parametersBlob: COpaquePointer?, bytesWritten: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a71u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a71u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRdcGeneratorParametersImpl).GetGeneratorParametersType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRdcGeneratorParametersImpl).GetParametersVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRdcGeneratorParametersImpl).GetSerializeSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRdcGeneratorParametersImpl).Serialize(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIRdcLibrary_3(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIRdcLibrary_4(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIRdcLibrary_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIRdcLibrary_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIRdcLibrary_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIRdcLibrary_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRdcLibrary_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRdcLibrary(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ComputeDefaultRecursionDepth(fileSize: ULong, depth: CPointer<*>?): Int = checkHresult(abiIRdcLibrary_3(ptr, fileSize, depth))
    fun ComputeDefaultRecursionDepth(fileSize: ULong, depth: CValuesRef<*>?): Int = memScoped { ComputeDefaultRecursionDepth(fileSize, depth?.getPointer(this)) }
    fun CreateGeneratorParameters(parametersType: Int, level: UInt, iGeneratorParameters: CPointer<*>?): Int = checkHresult(abiIRdcLibrary_4(ptr, parametersType, level, iGeneratorParameters))
    fun CreateGeneratorParameters(parametersType: Int, level: UInt, iGeneratorParameters: CValuesRef<*>?): Int = memScoped { CreateGeneratorParameters(parametersType, level, iGeneratorParameters?.getPointer(this)) }
    fun OpenGeneratorParameters(size: UInt, parametersBlob: CPointer<*>?, iGeneratorParameters: CPointer<*>?): Int = checkHresult(abiIRdcLibrary_5(ptr, size, parametersBlob, iGeneratorParameters))
    fun OpenGeneratorParameters(size: UInt, parametersBlob: CValuesRef<*>?, iGeneratorParameters: CValuesRef<*>?): Int = memScoped { OpenGeneratorParameters(size, parametersBlob?.getPointer(this), iGeneratorParameters?.getPointer(this)) }
    fun CreateGenerator(depth: UInt, iGeneratorParametersArray: CPointer<*>?, iGenerator: CPointer<*>?): Int = checkHresult(abiIRdcLibrary_6(ptr, depth, iGeneratorParametersArray, iGenerator))
    fun CreateGenerator(depth: UInt, iGeneratorParametersArray: CValuesRef<*>?, iGenerator: CValuesRef<*>?): Int = memScoped { CreateGenerator(depth, iGeneratorParametersArray?.getPointer(this), iGenerator?.getPointer(this)) }
    fun CreateComparator(iSeedSignaturesFile: CPointer<*>?, comparatorBufferSize: UInt, iComparator: CPointer<*>?): Int = checkHresult(abiIRdcLibrary_7(ptr, iSeedSignaturesFile, comparatorBufferSize, iComparator))
    fun CreateComparator(iSeedSignaturesFile: CValuesRef<*>?, comparatorBufferSize: UInt, iComparator: CValuesRef<*>?): Int = memScoped { CreateComparator(iSeedSignaturesFile?.getPointer(this), comparatorBufferSize, iComparator?.getPointer(this)) }
    fun CreateSignatureReader(iFileReader: CPointer<*>?, iSignatureReader: CPointer<*>?): Int = checkHresult(abiIRdcLibrary_8(ptr, iFileReader, iSignatureReader))
    fun CreateSignatureReader(iFileReader: CValuesRef<*>?, iSignatureReader: CValuesRef<*>?): Int = memScoped { CreateSignatureReader(iFileReader?.getPointer(this), iSignatureReader?.getPointer(this)) }
    fun GetRDCVersion(currentVersion: CPointer<*>?, minimumCompatibleAppVersion: CPointer<*>?): Int = checkHresult(abiIRdcLibrary_9(ptr, currentVersion, minimumCompatibleAppVersion))
    fun GetRDCVersion(currentVersion: CValuesRef<*>?, minimumCompatibleAppVersion: CValuesRef<*>?): Int = memScoped { GetRDCVersion(currentVersion?.getPointer(this), minimumCompatibleAppVersion?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a78u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface IRdcLibraryImpl {
    fun ComputeDefaultRecursionDepth(fileSize: ULong, depth: COpaquePointer?): Int
    fun CreateGeneratorParameters(parametersType: Int, level: UInt, iGeneratorParameters: COpaquePointer?): Int
    fun OpenGeneratorParameters(size: UInt, parametersBlob: COpaquePointer?, iGeneratorParameters: COpaquePointer?): Int
    fun CreateGenerator(depth: UInt, iGeneratorParametersArray: COpaquePointer?, iGenerator: COpaquePointer?): Int
    fun CreateComparator(iSeedSignaturesFile: COpaquePointer?, comparatorBufferSize: UInt, iComparator: COpaquePointer?): Int
    fun CreateSignatureReader(iFileReader: COpaquePointer?, iSignatureReader: COpaquePointer?): Int
    fun GetRDCVersion(currentVersion: COpaquePointer?, minimumCompatibleAppVersion: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a78u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a78u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: COpaquePointer? -> implemented(self) { (it as IRdcLibraryImpl).ComputeDefaultRecursionDepth(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRdcLibraryImpl).CreateGeneratorParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRdcLibraryImpl).OpenGeneratorParameters(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IRdcLibraryImpl).CreateGenerator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IRdcLibraryImpl).CreateComparator(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRdcLibraryImpl).CreateSignatureReader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRdcLibraryImpl).GetRDCVersion(a0, a1) } },
            ))
        }
    }
}

private fun abiIRdcSignatureReader_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRdcSignatureReader_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRdcSignatureReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReadHeader(rdc_ErrorCode: CPointer<*>?): Int = checkHresult(abiIRdcSignatureReader_3(ptr, rdc_ErrorCode))
    fun ReadHeader(rdc_ErrorCode: CValuesRef<*>?): Int = memScoped { ReadHeader(rdc_ErrorCode?.getPointer(this)) }
    fun ReadSignatures(rdcSignaturePointer: CPointer<*>?, endOfOutput: CPointer<*>?): Int = checkHresult(abiIRdcSignatureReader_4(ptr, rdcSignaturePointer, endOfOutput))
    fun ReadSignatures(rdcSignaturePointer: CValuesRef<*>?, endOfOutput: CValuesRef<*>?): Int = memScoped { ReadSignatures(rdcSignaturePointer?.getPointer(this), endOfOutput?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a76u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface IRdcSignatureReaderImpl {
    fun ReadHeader(rdc_ErrorCode: COpaquePointer?): Int
    fun ReadSignatures(rdcSignaturePointer: COpaquePointer?, endOfOutput: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a76u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a76u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRdcSignatureReaderImpl).ReadHeader(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRdcSignatureReaderImpl).ReadSignatures(a0, a1) } },
            ))
        }
    }
}

private fun abiIRdcSimilarityGenerator_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRdcSimilarityGenerator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRdcSimilarityGenerator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EnableSimilarity(): Int = checkHresult(abiIRdcSimilarityGenerator_3(ptr))
    fun Results(similarityData: CPointer<*>?): Int = checkHresult(abiIRdcSimilarityGenerator_4(ptr, similarityData))
    fun Results(similarityData: CValuesRef<*>?): Int = memScoped { Results(similarityData?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a80u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface IRdcSimilarityGeneratorImpl {
    fun EnableSimilarity(): Int
    fun Results(similarityData: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a80u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a80u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRdcSimilarityGeneratorImpl).EnableSimilarity() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRdcSimilarityGeneratorImpl).Results(a0) } },
            ))
        }
    }
}

private fun abiISimilarity_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt(), address(a4))

private fun abiISimilarity_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: UInt, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3.toInt(), address(a4))

private fun abiISimilarity_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISimilarity_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISimilarity_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiISimilarity_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISimilarity_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISimilarity(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTable(path: CPointer<*>?, truncate: Int, securityDescriptor: CPointer<*>?, recordSize: UInt, isNew: CPointer<*>?): Int = checkHresult(abiISimilarity_3(ptr, path, truncate, securityDescriptor, recordSize, isNew))
    fun CreateTable(path: CValuesRef<*>?, truncate: Int, securityDescriptor: CValuesRef<*>?, recordSize: UInt, isNew: CValuesRef<*>?): Int = memScoped { CreateTable(path?.getPointer(this), truncate, securityDescriptor?.getPointer(this), recordSize, isNew?.getPointer(this)) }
    fun CreateTableIndirect(mapping: CPointer<*>?, fileIdFile: CPointer<*>?, truncate: Int, recordSize: UInt, isNew: CPointer<*>?): Int = checkHresult(abiISimilarity_4(ptr, mapping, fileIdFile, truncate, recordSize, isNew))
    fun CreateTableIndirect(mapping: CValuesRef<*>?, fileIdFile: CValuesRef<*>?, truncate: Int, recordSize: UInt, isNew: CValuesRef<*>?): Int = memScoped { CreateTableIndirect(mapping?.getPointer(this), fileIdFile?.getPointer(this), truncate, recordSize, isNew?.getPointer(this)) }
    fun CloseTable(isValid: Int): Int = checkHresult(abiISimilarity_5(ptr, isValid))
    fun Append(similarityFileId: CPointer<*>?, similarityData: CPointer<*>?): Int = checkHresult(abiISimilarity_6(ptr, similarityFileId, similarityData))
    fun Append(similarityFileId: CValuesRef<*>?, similarityData: CValuesRef<*>?): Int = memScoped { Append(similarityFileId?.getPointer(this), similarityData?.getPointer(this)) }
    fun FindSimilarFileId(similarityData: CPointer<*>?, numberOfMatchesRequired: UShort, resultsSize: UInt, findSimilarResults: CPointer<*>?): Int = checkHresult(abiISimilarity_7(ptr, similarityData, numberOfMatchesRequired, resultsSize, findSimilarResults))
    fun FindSimilarFileId(similarityData: CValuesRef<*>?, numberOfMatchesRequired: UShort, resultsSize: UInt, findSimilarResults: CValuesRef<*>?): Int = memScoped { FindSimilarFileId(similarityData?.getPointer(this), numberOfMatchesRequired, resultsSize, findSimilarResults?.getPointer(this)) }
    fun CopyAndSwap(newSimilarityTables: CPointer<*>?, reportProgress: CPointer<*>?): Int = checkHresult(abiISimilarity_8(ptr, newSimilarityTables, reportProgress))
    fun CopyAndSwap(newSimilarityTables: CValuesRef<*>?, reportProgress: CValuesRef<*>?): Int = memScoped { CopyAndSwap(newSimilarityTables?.getPointer(this), reportProgress?.getPointer(this)) }
    fun GetRecordCount(recordCount: CPointer<*>?): Int = checkHresult(abiISimilarity_9(ptr, recordCount))
    fun GetRecordCount(recordCount: CValuesRef<*>?): Int = memScoped { GetRecordCount(recordCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a83u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface ISimilarityImpl {
    fun CreateTable(path: COpaquePointer?, truncate: Int, securityDescriptor: COpaquePointer?, recordSize: UInt, isNew: COpaquePointer?): Int
    fun CreateTableIndirect(mapping: COpaquePointer?, fileIdFile: COpaquePointer?, truncate: Int, recordSize: UInt, isNew: COpaquePointer?): Int
    fun CloseTable(isValid: Int): Int
    fun Append(similarityFileId: COpaquePointer?, similarityData: COpaquePointer?): Int
    fun FindSimilarFileId(similarityData: COpaquePointer?, numberOfMatchesRequired: UShort, resultsSize: UInt, findSimilarResults: COpaquePointer?): Int
    fun CopyAndSwap(newSimilarityTables: COpaquePointer?, reportProgress: COpaquePointer?): Int
    fun GetRecordCount(recordCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a83u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a83u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISimilarityImpl).CreateTable(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISimilarityImpl).CreateTableIndirect(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISimilarityImpl).CloseTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISimilarityImpl).Append(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISimilarityImpl).FindSimilarFileId(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISimilarityImpl).CopyAndSwap(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISimilarityImpl).GetRecordCount(a0) } },
            ))
        }
    }
}

private fun abiISimilarityFileIdTable_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3.toInt(), address(a4))

private fun abiISimilarityFileIdTable_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), address(a3))

private fun abiISimilarityFileIdTable_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISimilarityFileIdTable_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISimilarityFileIdTable_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiISimilarityFileIdTable_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISimilarityFileIdTable_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISimilarityFileIdTable(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTable(path: CPointer<*>?, truncate: Int, securityDescriptor: CPointer<*>?, recordSize: UInt, isNew: CPointer<*>?): Int = checkHresult(abiISimilarityFileIdTable_3(ptr, path, truncate, securityDescriptor, recordSize, isNew))
    fun CreateTable(path: CValuesRef<*>?, truncate: Int, securityDescriptor: CValuesRef<*>?, recordSize: UInt, isNew: CValuesRef<*>?): Int = memScoped { CreateTable(path?.getPointer(this), truncate, securityDescriptor?.getPointer(this), recordSize, isNew?.getPointer(this)) }
    fun CreateTableIndirect(fileIdFile: CPointer<*>?, truncate: Int, recordSize: UInt, isNew: CPointer<*>?): Int = checkHresult(abiISimilarityFileIdTable_4(ptr, fileIdFile, truncate, recordSize, isNew))
    fun CreateTableIndirect(fileIdFile: CValuesRef<*>?, truncate: Int, recordSize: UInt, isNew: CValuesRef<*>?): Int = memScoped { CreateTableIndirect(fileIdFile?.getPointer(this), truncate, recordSize, isNew?.getPointer(this)) }
    fun CloseTable(isValid: Int): Int = checkHresult(abiISimilarityFileIdTable_5(ptr, isValid))
    fun Append(similarityFileId: CPointer<*>?, similarityFileIndex: CPointer<*>?): Int = checkHresult(abiISimilarityFileIdTable_6(ptr, similarityFileId, similarityFileIndex))
    fun Append(similarityFileId: CValuesRef<*>?, similarityFileIndex: CValuesRef<*>?): Int = memScoped { Append(similarityFileId?.getPointer(this), similarityFileIndex?.getPointer(this)) }
    fun Lookup(similarityFileIndex: UInt, similarityFileId: CPointer<*>?): Int = checkHresult(abiISimilarityFileIdTable_7(ptr, similarityFileIndex, similarityFileId))
    fun Lookup(similarityFileIndex: UInt, similarityFileId: CValuesRef<*>?): Int = memScoped { Lookup(similarityFileIndex, similarityFileId?.getPointer(this)) }
    fun Invalidate(similarityFileIndex: UInt): Int = checkHresult(abiISimilarityFileIdTable_8(ptr, similarityFileIndex))
    fun GetRecordCount(recordCount: CPointer<*>?): Int = checkHresult(abiISimilarityFileIdTable_9(ptr, recordCount))
    fun GetRecordCount(recordCount: CValuesRef<*>?): Int = memScoped { GetRecordCount(recordCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7fu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface ISimilarityFileIdTableImpl {
    fun CreateTable(path: COpaquePointer?, truncate: Int, securityDescriptor: COpaquePointer?, recordSize: UInt, isNew: COpaquePointer?): Int
    fun CreateTableIndirect(fileIdFile: COpaquePointer?, truncate: Int, recordSize: UInt, isNew: COpaquePointer?): Int
    fun CloseTable(isValid: Int): Int
    fun Append(similarityFileId: COpaquePointer?, similarityFileIndex: COpaquePointer?): Int
    fun Lookup(similarityFileIndex: UInt, similarityFileId: COpaquePointer?): Int
    fun Invalidate(similarityFileIndex: UInt): Int
    fun GetRecordCount(recordCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7fu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a7fu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISimilarityFileIdTableImpl).CreateTable(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISimilarityFileIdTableImpl).CreateTableIndirect(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISimilarityFileIdTableImpl).CloseTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISimilarityFileIdTableImpl).Append(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ISimilarityFileIdTableImpl).Lookup(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISimilarityFileIdTableImpl).Invalidate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISimilarityFileIdTableImpl).GetRecordCount(a0) } },
            ))
        }
    }
}

private fun abiISimilarityReportProgress_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class ISimilarityReportProgress(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ReportProgress(percentCompleted: UInt): Int = checkHresult(abiISimilarityReportProgress_3(ptr, percentCompleted))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7au, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface ISimilarityReportProgressImpl {
    fun ReportProgress(percentCompleted: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7au, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a7au, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as ISimilarityReportProgressImpl).ReportProgress(a0) } },
            ))
        }
    }
}

private fun abiISimilarityTableDumpState_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class ISimilarityTableDumpState(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetNextData(resultsSize: UInt, resultsUsed: CPointer<*>?, eof: CPointer<*>?, results: CPointer<*>?): Int = checkHresult(abiISimilarityTableDumpState_3(ptr, resultsSize, resultsUsed, eof, results))
    fun GetNextData(resultsSize: UInt, resultsUsed: CValuesRef<*>?, eof: CValuesRef<*>?, results: CValuesRef<*>?): Int = memScoped { GetNextData(resultsSize, resultsUsed?.getPointer(this), eof?.getPointer(this), results?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7bu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface ISimilarityTableDumpStateImpl {
    fun GetNextData(resultsSize: UInt, resultsUsed: COpaquePointer?, eof: COpaquePointer?, results: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7bu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a7bu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISimilarityTableDumpStateImpl).GetNextData(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISimilarityTraitsMappedView_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISimilarityTraitsMappedView_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISimilarityTraitsMappedView_5(self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toLong(), a1, a2.toInt(), address(a3))

private fun abiISimilarityTraitsMappedView_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Unit = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(address(self), address(a0), address(a1))

open class ISimilarityTraitsMappedView(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Flush(): Int = checkHresult(abiISimilarityTraitsMappedView_3(ptr))
    fun Unmap(): Int = checkHresult(abiISimilarityTraitsMappedView_4(ptr))
    fun Get(index: ULong, dirty: Int, numElements: UInt, viewInfo: CPointer<*>?): Int = checkHresult(abiISimilarityTraitsMappedView_5(ptr, index, dirty, numElements, viewInfo))
    fun Get(index: ULong, dirty: Int, numElements: UInt, viewInfo: CValuesRef<*>?): Int = memScoped { Get(index, dirty, numElements, viewInfo?.getPointer(this)) }
    fun GetView(mappedPageBegin: CPointer<*>?, mappedPageEnd: CPointer<*>?): Unit = abiISimilarityTraitsMappedView_6(ptr, mappedPageBegin, mappedPageEnd)
    fun GetView(mappedPageBegin: CValuesRef<*>?, mappedPageEnd: CValuesRef<*>?): Unit = memScoped { GetView(mappedPageBegin?.getPointer(this), mappedPageEnd?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7cu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface ISimilarityTraitsMappedViewImpl {
    fun Flush(): Int
    fun Unmap(): Int
    fun Get(index: ULong, dirty: Int, numElements: UInt, viewInfo: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7cu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a7cu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsMappedViewImpl).Flush() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsMappedViewImpl).Unmap() } },
                staticCFunction { self: COpaquePointer?, a0: ULong, a1: Int, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsMappedViewImpl).Get(a0, a1, a2, a3) } },
                null,
            ))
        }
    }
}

private fun abiISimilarityTraitsMapping_3(self: COpaquePointer?): Unit = method(self, 3).toCPointer<CFunction<(Long) -> Unit>>()!!(address(self))

private fun abiISimilarityTraitsMapping_4(self: COpaquePointer?, a0: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiISimilarityTraitsMapping_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimilarityTraitsMapping_6(self: COpaquePointer?, a0: Int, a1: ULong, a2: ULong, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), a2.toLong(), address(a3))

private fun abiISimilarityTraitsMapping_7(self: COpaquePointer?, a0: Int, a1: ULong, a2: ULong, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, a1.toLong(), a2.toLong(), address(a3))

private fun abiISimilarityTraitsMapping_8(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 8).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiISimilarityTraitsMapping_9(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

open class ISimilarityTraitsMapping(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CloseMapping(): Unit = abiISimilarityTraitsMapping_3(ptr)
    fun SetFileSize(fileSize: ULong): Int = checkHresult(abiISimilarityTraitsMapping_4(ptr, fileSize))
    fun GetFileSize(fileSize: CPointer<*>?): Int = checkHresult(abiISimilarityTraitsMapping_5(ptr, fileSize))
    fun GetFileSize(fileSize: CValuesRef<*>?): Int = memScoped { GetFileSize(fileSize?.getPointer(this)) }
    fun OpenMapping(accessMode: Int, begin: ULong, end: ULong, actualEnd: CPointer<*>?): Int = checkHresult(abiISimilarityTraitsMapping_6(ptr, accessMode, begin, end, actualEnd))
    fun OpenMapping(accessMode: Int, begin: ULong, end: ULong, actualEnd: CValuesRef<*>?): Int = memScoped { OpenMapping(accessMode, begin, end, actualEnd?.getPointer(this)) }
    fun ResizeMapping(accessMode: Int, begin: ULong, end: ULong, actualEnd: CPointer<*>?): Int = checkHresult(abiISimilarityTraitsMapping_7(ptr, accessMode, begin, end, actualEnd))
    fun ResizeMapping(accessMode: Int, begin: ULong, end: ULong, actualEnd: CValuesRef<*>?): Int = memScoped { ResizeMapping(accessMode, begin, end, actualEnd?.getPointer(this)) }
    fun GetPageSize(pageSize: CPointer<*>?): Unit = abiISimilarityTraitsMapping_8(ptr, pageSize)
    fun GetPageSize(pageSize: CValuesRef<*>?): Unit = memScoped { GetPageSize(pageSize?.getPointer(this)) }
    fun CreateView(minimumMappedPages: UInt, accessMode: Int, mappedView: CPointer<*>?): Int = checkHresult(abiISimilarityTraitsMapping_9(ptr, minimumMappedPages, accessMode, mappedView))
    fun CreateView(minimumMappedPages: UInt, accessMode: Int, mappedView: CValuesRef<*>?): Int = memScoped { CreateView(minimumMappedPages, accessMode, mappedView?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7du, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface ISimilarityTraitsMappingImpl {
    fun SetFileSize(fileSize: ULong): Int
    fun GetFileSize(fileSize: COpaquePointer?): Int
    fun OpenMapping(accessMode: Int, begin: ULong, end: ULong, actualEnd: COpaquePointer?): Int
    fun ResizeMapping(accessMode: Int, begin: ULong, end: ULong, actualEnd: COpaquePointer?): Int
    fun CreateView(minimumMappedPages: UInt, accessMode: Int, mappedView: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7du, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a7du, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: ULong -> implemented(self) { (it as ISimilarityTraitsMappingImpl).SetFileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsMappingImpl).GetFileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsMappingImpl).OpenMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong, a2: ULong, a3: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsMappingImpl).ResizeMapping(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsMappingImpl).CreateView(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISimilarityTraitsTable_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISimilarityTraitsTable_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISimilarityTraitsTable_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISimilarityTraitsTable_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISimilarityTraitsTable_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UShort, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiISimilarityTraitsTable_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISimilarityTraitsTable_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISimilarityTraitsTable(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateTable(path: CPointer<*>?, truncate: Int, securityDescriptor: CPointer<*>?, isNew: CPointer<*>?): Int = checkHresult(abiISimilarityTraitsTable_3(ptr, path, truncate, securityDescriptor, isNew))
    fun CreateTable(path: CValuesRef<*>?, truncate: Int, securityDescriptor: CValuesRef<*>?, isNew: CValuesRef<*>?): Int = memScoped { CreateTable(path?.getPointer(this), truncate, securityDescriptor?.getPointer(this), isNew?.getPointer(this)) }
    fun CreateTableIndirect(mapping: CPointer<*>?, truncate: Int, isNew: CPointer<*>?): Int = checkHresult(abiISimilarityTraitsTable_4(ptr, mapping, truncate, isNew))
    fun CreateTableIndirect(mapping: CValuesRef<*>?, truncate: Int, isNew: CValuesRef<*>?): Int = memScoped { CreateTableIndirect(mapping?.getPointer(this), truncate, isNew?.getPointer(this)) }
    fun CloseTable(isValid: Int): Int = checkHresult(abiISimilarityTraitsTable_5(ptr, isValid))
    fun Append(data: CPointer<*>?, fileIndex: UInt): Int = checkHresult(abiISimilarityTraitsTable_6(ptr, data, fileIndex))
    fun Append(data: CValuesRef<*>?, fileIndex: UInt): Int = memScoped { Append(data?.getPointer(this), fileIndex) }
    fun FindSimilarFileIndex(similarityData: CPointer<*>?, numberOfMatchesRequired: UShort, findSimilarFileIndexResults: CPointer<*>?, resultsSize: UInt, resultsUsed: CPointer<*>?): Int = checkHresult(abiISimilarityTraitsTable_7(ptr, similarityData, numberOfMatchesRequired, findSimilarFileIndexResults, resultsSize, resultsUsed))
    fun FindSimilarFileIndex(similarityData: CValuesRef<*>?, numberOfMatchesRequired: UShort, findSimilarFileIndexResults: CValuesRef<*>?, resultsSize: UInt, resultsUsed: CValuesRef<*>?): Int = memScoped { FindSimilarFileIndex(similarityData?.getPointer(this), numberOfMatchesRequired, findSimilarFileIndexResults?.getPointer(this), resultsSize, resultsUsed?.getPointer(this)) }
    fun BeginDump(similarityTableDumpState: CPointer<*>?): Int = checkHresult(abiISimilarityTraitsTable_8(ptr, similarityTableDumpState))
    fun BeginDump(similarityTableDumpState: CValuesRef<*>?): Int = memScoped { BeginDump(similarityTableDumpState?.getPointer(this)) }
    fun GetLastIndex(fileIndex: CPointer<*>?): Int = checkHresult(abiISimilarityTraitsTable_9(ptr, fileIndex))
    fun GetLastIndex(fileIndex: CValuesRef<*>?): Int = memScoped { GetLastIndex(fileIndex?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7eu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)
    }
}

interface ISimilarityTraitsTableImpl {
    fun CreateTable(path: COpaquePointer?, truncate: Int, securityDescriptor: COpaquePointer?, isNew: COpaquePointer?): Int
    fun CreateTableIndirect(mapping: COpaquePointer?, truncate: Int, isNew: COpaquePointer?): Int
    fun CloseTable(isValid: Int): Int
    fun Append(data: COpaquePointer?, fileIndex: UInt): Int
    fun FindSimilarFileIndex(similarityData: COpaquePointer?, numberOfMatchesRequired: UShort, findSimilarFileIndexResults: COpaquePointer?, resultsSize: UInt, resultsUsed: COpaquePointer?): Int
    fun BeginDump(similarityTableDumpState: COpaquePointer?): Int
    fun GetLastIndex(fileIndex: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x96236a7eu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x96236a7eu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsTableImpl).CreateTable(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsTableImpl).CreateTableIndirect(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as ISimilarityTraitsTableImpl).CloseTable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ISimilarityTraitsTableImpl).Append(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UShort, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsTableImpl).FindSimilarFileIndex(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsTableImpl).BeginDump(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISimilarityTraitsTableImpl).GetLastIndex(a0) } },
            ))
        }
    }
}

typealias RDC_ErrorCode = Int

const val RDC_NoError: Int = 0

const val RDC_HeaderVersionNewer: Int = 1

const val RDC_HeaderVersionOlder: Int = 2

const val RDC_HeaderMissingOrCorrupt: Int = 3

const val RDC_HeaderWrongType: Int = 4

const val RDC_DataMissingOrCorrupt: Int = 5

const val RDC_DataTooManyRecords: Int = 6

const val RDC_FileChecksumMismatch: Int = 7

const val RDC_ApplicationError: Int = 8

const val RDC_Aborted: Int = 9

const val RDC_Win32Error: Int = 10

class RdcBufferPointer(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var m_Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_Used: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

val RdcComparator: CValue<GUID> get() = guidOf(0x96236a8bu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

typealias RdcCreatedTables = Int

const val RDCTABLE_InvalidOrUnknown: Int = 0

const val RDCTABLE_Existing: Int = 1

const val RDCTABLE_New: Int = 2

val RdcFileReader: CValue<GUID> get() = guidOf(0x96236a89u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

val RdcGenerator: CValue<GUID> get() = guidOf(0x96236a88u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

val RdcGeneratorFilterMaxParameters: CValue<GUID> get() = guidOf(0x96236a87u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

val RdcGeneratorParameters: CValue<GUID> get() = guidOf(0x96236a86u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

val RdcLibrary: CValue<GUID> get() = guidOf(0x96236a85u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

typealias RdcMappingAccessMode = Int

const val RDCMAPPING_Undefined: Int = 0

const val RDCMAPPING_ReadOnly: Int = 1

const val RDCMAPPING_ReadWrite: Int = 2

class RdcNeed(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var m_BlockType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var m_FileOffset: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var m_BlockLength: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class RdcNeedPointer(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var m_Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_Used: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias RdcNeedType = Int

const val RDCNEED_SOURCE: Int = 0

const val RDCNEED_TARGET: Int = 1

const val RDCNEED_SEED: Int = 2

const val RDCNEED_SEED_MAX: Int = 255

class RdcSignature(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(18, 2)

    val m_Signature: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var m_BlockLength: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
}

class RdcSignaturePointer(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var m_Size: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var m_Used: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var m_Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

val RdcSignatureReader: CValue<GUID> get() = guidOf(0x96236a8au, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

val RdcSimilarityGenerator: CValue<GUID> get() = guidOf(0x96236a92u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

val Similarity: CValue<GUID> get() = guidOf(0x96236a91u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

class SimilarityData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 1)

    val m_Data: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class SimilarityDumpData(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var m_FileIndex: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val m_Data: SimilarityData get() = memberAt(4L)
}

class SimilarityFileId(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 1)

    val m_FileId: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

val SimilarityFileIdTable: CValue<GUID> get() = guidOf(0x96236a90u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

class SimilarityMappedViewInfo(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var m_Data: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var m_Length: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

val SimilarityReportProgress: CValue<GUID> get() = guidOf(0x96236a8du, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

val SimilarityTableDumpState: CValue<GUID> get() = guidOf(0x96236a8eu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

val SimilarityTraitsMappedView: CValue<GUID> get() = guidOf(0x96236a95u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

val SimilarityTraitsMapping: CValue<GUID> get() = guidOf(0x96236a94u, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

val SimilarityTraitsTable: CValue<GUID> get() = guidOf(0x96236a8fu, 0x9dbcu, 0x11dau, 0x9e3f0011114ae311uL)

