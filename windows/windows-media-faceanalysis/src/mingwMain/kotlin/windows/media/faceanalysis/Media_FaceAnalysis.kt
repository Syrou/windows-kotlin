@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.faceanalysis

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIDetectedFace_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DetectedFace(ptr: COpaquePointer) : Inspectable(ptr) {
    val faceBox: windows.graphics.imaging.BitmapBounds get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIDetectedFace_6(ptr, out))
        windows.graphics.imaging.BitmapBounds.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8200d454u, 0x66bcu, 0x34dfu, 0x9410e89400195414uL)
    }
}

val IID_IAsyncOperation_IVector_DetectedFace: CValue<GUID> get() = guidOf(0x37f1d7dcu, 0xa1a4u, 0x5a94u, 0xb33b74205a65a1eduL)

private fun abiIFaceDetector_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVector_1_6_14192(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_14193(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_DetectedFace: CValue<GUID> get() = guidOf(0x39ef4411u, 0x618u, 0x5b8du, 0x8ea281c637f823f8uL)

private fun abiIVectorView_1_6_14194(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_14195(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_DetectedFace(ptr: COpaquePointer) : ComVector<windows.media.faceanalysis.DetectedFace?>(ptr) {
    override operator fun get(index: UInt): windows.media.faceanalysis.DetectedFace? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14194(ptr, index, out.ptr))
        out.value?.let { windows.media.faceanalysis.DetectedFace(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14195(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x39ef4411u, 0x618u, 0x5b8du, 0x8ea281c637f823f8uL)
    }
}

private fun abiIVector_1_8_14196(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_14197(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_14198(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_14199(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_14200(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_14201(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_14202(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_DetectedFace(ptr: COpaquePointer) : ComVector<windows.media.faceanalysis.DetectedFace?>(ptr) {
    override operator fun get(index: UInt): windows.media.faceanalysis.DetectedFace? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_14192(ptr, index, out.ptr))
        out.value?.let { windows.media.faceanalysis.DetectedFace(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_14193(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.faceanalysis.IVectorView_DetectedFace? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_14196(ptr, out.ptr))
        out.value?.let { windows.media.faceanalysis.IVectorView_DetectedFace(it) }
    }
    operator fun set(index: UInt, value0: windows.media.faceanalysis.DetectedFace?): Unit = memScoped {
        checkHresult(abiIVector_1_10_14197(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.media.faceanalysis.DetectedFace?): Unit = memScoped {
        checkHresult(abiIVector_1_11_14198(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_14199(ptr, index))
        Unit
    }
    fun append(value0: windows.media.faceanalysis.DetectedFace?): Unit = memScoped {
        checkHresult(abiIVector_1_13_14200(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_14201(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_14202(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfd8e09u, 0x73f2u, 0x505cu, 0xa796a8f031b4ede0uL)
    }
}

private fun abiIFaceDetector_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIFaceDetector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceDetector_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIFaceDetector_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceDetector_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperation_FaceDetector: CValue<GUID> get() = guidOf(0xc0141cd2u, 0x7a65u, 0x514cu, 0xbfc4b49e991f03ebuL)

private fun abiIFaceDetectorStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_BitmapPixelFormat: CValue<GUID> get() = guidOf(0x76ac4bc2u, 0xc19cu, 0x559cu, 0xb2871694c0dc3a0duL)

class IVectorView_BitmapPixelFormat(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_14194(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14195(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x76ac4bc2u, 0xc19cu, 0x559cu, 0xb2871694c0dc3a0duL)
    }
}

private fun abiIFaceDetectorStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceDetectorStatics_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFaceDetectorStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FaceDetector(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun detectFacesAsync(image: windows.graphics.imaging.SoftwareBitmap?): windows.media.faceanalysis.IVector_DetectedFace? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFaceDetector_6(ptr, image?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb0a53153u, 0x2015u, 0x58b3u, 0x9dd0bdf291b856b2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.faceanalysis.IVector_DetectedFace(it) }
            }
        }
    }
    suspend fun detectFacesAsync(image: windows.graphics.imaging.SoftwareBitmap?, searchArea: windows.graphics.imaging.BitmapBounds): windows.media.faceanalysis.IVector_DetectedFace? {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(2)
            searchArea.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFaceDetector_7(ptr, image?.ptr, byValue(s1, 16L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb0a53153u, 0x2015u, 0x58b3u, 0x9dd0bdf291b856b2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.faceanalysis.IVector_DetectedFace(it) }
            }
        }
    }
    var minDetectableFaceSize: windows.graphics.imaging.BitmapSize
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFaceDetector_8(ptr, out))
        windows.graphics.imaging.BitmapSize.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIFaceDetector_9(ptr, byValue(s0, 8L)))
        }
    var maxDetectableFaceSize: windows.graphics.imaging.BitmapSize
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFaceDetector_10(ptr, out))
        windows.graphics.imaging.BitmapSize.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIFaceDetector_11(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16b672dcu, 0xfe6fu, 0x3117u, 0x8d95c3f04d51630cuL)
        suspend fun createAsync(): windows.media.faceanalysis.FaceDetector? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFaceDetectorStatics_6(factory("Windows.Media.FaceAnalysis.FaceDetector", guidOf(0xbc042d67u, 0x9047u, 0x33f6u, 0x881b6746c1b218b8uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3224aec6u, 0xe785u, 0x5066u, 0x976f79dd081b75a9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.faceanalysis.FaceDetector(it) }
                }
            }
        }
    
        fun getSupportedBitmapPixelFormats(): windows.media.faceanalysis.IVectorView_BitmapPixelFormat? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFaceDetectorStatics_7(factory("Windows.Media.FaceAnalysis.FaceDetector", guidOf(0xbc042d67u, 0x9047u, 0x33f6u, 0x881b6746c1b218b8uL)), out.ptr))
            out.value?.let { windows.media.faceanalysis.IVectorView_BitmapPixelFormat(it) }
        }
    
        fun isBitmapPixelFormatSupported(bitmapPixelFormat: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIFaceDetectorStatics_8(factory("Windows.Media.FaceAnalysis.FaceDetector", guidOf(0xbc042d67u, 0x9047u, 0x33f6u, 0x881b6746c1b218b8uL)), bitmapPixelFormat, out.ptr))
            out.value.toInt() != 0
        }
    
        val isSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIFaceDetectorStatics_9(factory("Windows.Media.FaceAnalysis.FaceDetector", guidOf(0xbc042d67u, 0x9047u, 0x33f6u, 0x881b6746c1b218b8uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIFaceTracker_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFaceTracker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceTracker_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIFaceTracker_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceTracker_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperation_FaceTracker: CValue<GUID> get() = guidOf(0x7f32c680u, 0xe37eu, 0x539au, 0x89932abbea71afdauL)

private fun abiIFaceTrackerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceTrackerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFaceTrackerStatics_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIFaceTrackerStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FaceTracker(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun processNextFrameAsync(videoFrame: windows.media.VideoFrame?): windows.media.faceanalysis.IVector_DetectedFace? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFaceTracker_6(ptr, videoFrame?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb0a53153u, 0x2015u, 0x58b3u, 0x9dd0bdf291b856b2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.media.faceanalysis.IVector_DetectedFace(it) }
            }
        }
    }
    var minDetectableFaceSize: windows.graphics.imaging.BitmapSize
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFaceTracker_7(ptr, out))
        windows.graphics.imaging.BitmapSize.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIFaceTracker_8(ptr, byValue(s0, 8L)))
        }
    var maxDetectableFaceSize: windows.graphics.imaging.BitmapSize
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIFaceTracker_9(ptr, out))
        windows.graphics.imaging.BitmapSize.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIFaceTracker_10(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6ba67d8cu, 0xa841u, 0x4420u, 0x93e62420a1884fcfuL)
        suspend fun createAsync(): windows.media.faceanalysis.FaceTracker? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFaceTrackerStatics_6(factory("Windows.Media.FaceAnalysis.FaceTracker", guidOf(0xe9629198u, 0x1801u, 0x3fa5u, 0x932e31d767af6c4duL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x57d5163du, 0x9e80u, 0x59d2u, 0x9366d2b5248b2724uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.faceanalysis.FaceTracker(it) }
                }
            }
        }
    
        fun getSupportedBitmapPixelFormats(): windows.media.faceanalysis.IVectorView_BitmapPixelFormat? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFaceTrackerStatics_7(factory("Windows.Media.FaceAnalysis.FaceTracker", guidOf(0xe9629198u, 0x1801u, 0x3fa5u, 0x932e31d767af6c4duL)), out.ptr))
            out.value?.let { windows.media.faceanalysis.IVectorView_BitmapPixelFormat(it) }
        }
    
        fun isBitmapPixelFormatSupported(bitmapPixelFormat: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIFaceTrackerStatics_8(factory("Windows.Media.FaceAnalysis.FaceTracker", guidOf(0xe9629198u, 0x1801u, 0x3fa5u, 0x932e31d767af6c4duL)), bitmapPixelFormat, out.ptr))
            out.value.toInt() != 0
        }
    
        val isSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIFaceTrackerStatics_9(factory("Windows.Media.FaceAnalysis.FaceTracker", guidOf(0xe9629198u, 0x1801u, 0x3fa5u, 0x932e31d767af6c4duL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

