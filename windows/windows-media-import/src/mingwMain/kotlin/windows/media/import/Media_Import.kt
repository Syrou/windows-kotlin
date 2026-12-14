@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.import

import kotlinx.cinterop.*
import windows.runtime.*

object PhotoImportAccessMode {
    const val ReadWrite: Int = 0
    const val ReadOnly: Int = 1
    const val ReadAndDelete: Int = 2
}

object PhotoImportConnectionTransport {
    const val Unknown: Int = 0
    const val Usb: Int = 1
    const val IP: Int = 2
    const val Bluetooth: Int = 3
}

object PhotoImportContentType {
    const val Unknown: Int = 0
    const val Image: Int = 1
    const val Video: Int = 2
}

object PhotoImportContentTypeFilter {
    const val OnlyImages: Int = 0
    const val OnlyVideos: Int = 1
    const val ImagesAndVideos: Int = 2
    const val ImagesAndVideosFromCameraRoll: Int = 3
}

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PhotoImportItem: CValue<GUID> get() = guidOf(0x9a90a84eu, 0x924bu, 0x5879u, 0x88f7bb2f7b131898uL)

private fun abiIVectorView_1_6_14223(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_14224(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PhotoImportItem(ptr: COpaquePointer) : ComVector<windows.media.import.PhotoImportItem?>(ptr) {
    override operator fun get(index: UInt): windows.media.import.PhotoImportItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14223(ptr, index, out.ptr))
        out.value?.let { windows.media.import.PhotoImportItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a90a84eu, 0x924bu, 0x5879u, 0x88f7bb2f7b131898uL)
    }
}

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportDeleteImportedItemsFromSourceResult_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoImportDeleteImportedItemsFromSourceResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val session: windows.media.import.PhotoImportSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_6(ptr, out.ptr))
        out.value?.let { windows.media.import.PhotoImportSession(it) }
    }
    val hasSucceeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val deletedItems: windows.media.import.IVectorView_PhotoImportItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_8(ptr, out.ptr))
        out.value?.let { windows.media.import.IVectorView_PhotoImportItem(it) }
    }
    val photosCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_9(ptr, out.ptr))
        out.value
    }
    val photosSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_10(ptr, out.ptr))
        out.value
    }
    val videosCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_11(ptr, out.ptr))
        out.value
    }
    val videosSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_12(ptr, out.ptr))
        out.value
    }
    val sidecarsCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_13(ptr, out.ptr))
        out.value
    }
    val sidecarsSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_14(ptr, out.ptr))
        out.value
    }
    val siblingsCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_15(ptr, out.ptr))
        out.value
    }
    val siblingsSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_16(ptr, out.ptr))
        out.value
    }
    val totalCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_17(ptr, out.ptr))
        out.value
    }
    val totalSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportDeleteImportedItemsFromSourceResult_18(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4e112f8u, 0x843du, 0x428au, 0xa1a681510292b0aeuL)
    }
}

private fun abiIPhotoImportFindItemsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhotoImportFindItemsResult_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhotoImportFindItemsResult_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoImportFindItemsResult_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_PhotoImportImportItemsResult_PhotoImportProgress: CValue<GUID> get() = guidOf(0xd874ec64u, 0x951u, 0x5459u, 0xa0dd0f8bf3917eb1uL)

private fun abiIPhotoImportFindItemsResult_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportFindItemsResult2_6(self: COpaquePointer?, a0: Long, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, a1)

class PhotoImportFindItemsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val session: windows.media.import.PhotoImportSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportFindItemsResult_6(ptr, out.ptr))
        out.value?.let { windows.media.import.PhotoImportSession(it) }
    }
    val hasSucceeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhotoImportFindItemsResult_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val foundItems: windows.media.import.IVectorView_PhotoImportItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportFindItemsResult_8(ptr, out.ptr))
        out.value?.let { windows.media.import.IVectorView_PhotoImportItem(it) }
    }
    val photosCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_9(ptr, out.ptr))
        out.value
    }
    val photosSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportFindItemsResult_10(ptr, out.ptr))
        out.value
    }
    val videosCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_11(ptr, out.ptr))
        out.value
    }
    val videosSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportFindItemsResult_12(ptr, out.ptr))
        out.value
    }
    val sidecarsCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_13(ptr, out.ptr))
        out.value
    }
    val sidecarsSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportFindItemsResult_14(ptr, out.ptr))
        out.value
    }
    val siblingsCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_15(ptr, out.ptr))
        out.value
    }
    val siblingsSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportFindItemsResult_16(ptr, out.ptr))
        out.value
    }
    val totalCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_17(ptr, out.ptr))
        out.value
    }
    val totalSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportFindItemsResult_18(ptr, out.ptr))
        out.value
    }
    fun selectAll(): Unit = memScoped {
        checkHresult(abiIPhotoImportFindItemsResult_19(ptr))
        Unit
    }
    fun selectNone(): Unit = memScoped {
        checkHresult(abiIPhotoImportFindItemsResult_20(ptr))
        Unit
    }
    suspend fun selectNewAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhotoImportFindItemsResult_21(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun setImportMode(value0: Int): Unit = memScoped {
        checkHresult(abiIPhotoImportFindItemsResult_22(ptr, value0))
        Unit
    }
    val importMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_23(ptr, out.ptr))
        out.value
    }
    val selectedPhotosCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_24(ptr, out.ptr))
        out.value
    }
    val selectedPhotosSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportFindItemsResult_25(ptr, out.ptr))
        out.value
    }
    val selectedVideosCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_26(ptr, out.ptr))
        out.value
    }
    val selectedVideosSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportFindItemsResult_27(ptr, out.ptr))
        out.value
    }
    val selectedSidecarsCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_28(ptr, out.ptr))
        out.value
    }
    val selectedSidecarsSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportFindItemsResult_29(ptr, out.ptr))
        out.value
    }
    val selectedSiblingsCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_30(ptr, out.ptr))
        out.value
    }
    val selectedSiblingsSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportFindItemsResult_31(ptr, out.ptr))
        out.value
    }
    val selectedTotalCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportFindItemsResult_32(ptr, out.ptr))
        out.value
    }
    val selectedTotalSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportFindItemsResult_33(ptr, out.ptr))
        out.value
    }
    fun onSelectionChanged(handler: (windows.media.import.PhotoImportFindItemsResult?, windows.media.import.PhotoImportSelectionChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 34, 35, delegate2(guidOf(0xe67279feu, 0x692fu, 0x5602u, 0x820b865098d9b43euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.import.PhotoImportFindItemsResult(it) }
            val p1 = lent(a1) { windows.media.import.PhotoImportSelectionChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun importItemsAsync(): windows.media.import.PhotoImportImportItemsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhotoImportFindItemsResult_36(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd141ec2u, 0xee90u, 0x53a0u, 0x931810f0ab7f2d17uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.media.import.PhotoImportImportItemsResult(it) }
            }
        }
    }
    fun onItemImported(handler: (windows.media.import.PhotoImportFindItemsResult?, windows.media.import.PhotoImportItemImportedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 37, 38, delegate2(guidOf(0xa3cce94du, 0xf26eu, 0x58d9u, 0x8138599ad63c7069uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.media.import.PhotoImportFindItemsResult(it) }
            val p1 = lent(a1) { windows.media.import.PhotoImportItemImportedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun addItemsInDateRangeToSelection(rangeStart: windows.foundation.DateTime, rangeLength: windows.foundation.TimeSpan): Unit = memScoped {
        val s0 = allocArray<LongVar>(1)
        rangeStart.write(s0)
        val s1 = allocArray<LongVar>(1)
        rangeLength.write(s1)
        checkHresult(abiIPhotoImportFindItemsResult2_6(query(this@PhotoImportFindItemsResult.ptr, guidOf(0xfbdd6a3bu, 0xecf9u, 0x406au, 0x815e5015625b0a88uL)), byValue(s0, 8L), byValue(s1, 8L)))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3915e647u, 0x6c78u, 0x492bu, 0x844e8fe5e8f6bfb9uL)
    }
}

private fun abiIPhotoImportImportItemsResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportImportItemsResult_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_PhotoImportDeleteImportedItemsFromSourceResult_Double: CValue<GUID> get() = guidOf(0x3e2371a9u, 0x281au, 0x5226u, 0xae85caa55c0d61deuL)

private fun abiIPhotoImportImportItemsResult_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoImportImportItemsResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val session: windows.media.import.PhotoImportSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportImportItemsResult_6(ptr, out.ptr))
        out.value?.let { windows.media.import.PhotoImportSession(it) }
    }
    val hasSucceeded: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhotoImportImportItemsResult_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val importedItems: windows.media.import.IVectorView_PhotoImportItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportImportItemsResult_8(ptr, out.ptr))
        out.value?.let { windows.media.import.IVectorView_PhotoImportItem(it) }
    }
    val photosCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportImportItemsResult_9(ptr, out.ptr))
        out.value
    }
    val photosSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportImportItemsResult_10(ptr, out.ptr))
        out.value
    }
    val videosCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportImportItemsResult_11(ptr, out.ptr))
        out.value
    }
    val videosSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportImportItemsResult_12(ptr, out.ptr))
        out.value
    }
    val sidecarsCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportImportItemsResult_13(ptr, out.ptr))
        out.value
    }
    val sidecarsSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportImportItemsResult_14(ptr, out.ptr))
        out.value
    }
    val siblingsCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportImportItemsResult_15(ptr, out.ptr))
        out.value
    }
    val siblingsSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportImportItemsResult_16(ptr, out.ptr))
        out.value
    }
    val totalCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPhotoImportImportItemsResult_17(ptr, out.ptr))
        out.value
    }
    val totalSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportImportItemsResult_18(ptr, out.ptr))
        out.value
    }
    suspend fun deleteImportedItemsFromSourceAsync(): windows.media.import.PhotoImportDeleteImportedItemsFromSourceResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhotoImportImportItemsResult_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x5e24e7c1u, 0xf356u, 0x59c1u, 0xb0e5b2dfb225eb4euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.media.import.PhotoImportDeleteImportedItemsFromSourceResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe4d4f478u, 0xd419u, 0x4443u, 0xa84ef06a850c0b00uL)
    }
}

object PhotoImportImportMode {
    const val ImportEverything: Int = 0
    const val IgnoreSidecars: Int = 1
    const val IgnoreSiblings: Int = 2
    const val IgnoreSidecarsAndSiblings: Int = 3
}

private fun abiIPhotoImportItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PhotoImportSidecar: CValue<GUID> get() = guidOf(0xa6fa3abeu, 0xcdb9u, 0x5054u, 0xbf3d525607f9c2d2uL)

class IVectorView_PhotoImportSidecar(ptr: COpaquePointer) : ComVector<windows.media.import.PhotoImportSidecar?>(ptr) {
    override operator fun get(index: UInt): windows.media.import.PhotoImportSidecar? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14223(ptr, index, out.ptr))
        out.value?.let { windows.media.import.PhotoImportSidecar(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6fa3abeu, 0xcdb9u, 0x5054u, 0xbf3d525607f9c2d2uL)
    }
}

private fun abiIPhotoImportItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PhotoImportVideoSegment: CValue<GUID> get() = guidOf(0xdb5493cdu, 0x6915u, 0x5682u, 0x8dd51de144ec599duL)

class IVectorView_PhotoImportVideoSegment(ptr: COpaquePointer) : ComVector<windows.media.import.PhotoImportVideoSegment?>(ptr) {
    override operator fun get(index: UInt): windows.media.import.PhotoImportVideoSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14223(ptr, index, out.ptr))
        out.value?.let { windows.media.import.PhotoImportVideoSegment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb5493cdu, 0x6915u, 0x5682u, 0x8dd51de144ec599duL)
    }
}

private fun abiIPhotoImportItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportItem_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhotoImportItem_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14223(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIPhotoImportItem_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportItem_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportItem2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoImportItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val itemKey: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportItem_7(ptr, out.ptr))
        out.value
    }
    val contentType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoImportItem_8(ptr, out.ptr))
        out.value
    }
    val sizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportItem_9(ptr, out.ptr))
        out.value
    }
    val date: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPhotoImportItem_10(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val sibling: windows.media.import.PhotoImportSidecar? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportItem_11(ptr, out.ptr))
        out.value?.let { windows.media.import.PhotoImportSidecar(it) }
    }
    val sidecars: windows.media.import.IVectorView_PhotoImportSidecar? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportItem_12(ptr, out.ptr))
        out.value?.let { windows.media.import.IVectorView_PhotoImportSidecar(it) }
    }
    val videoSegments: windows.media.import.IVectorView_PhotoImportVideoSegment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportItem_13(ptr, out.ptr))
        out.value?.let { windows.media.import.IVectorView_PhotoImportVideoSegment(it) }
    }
    var isSelected: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhotoImportItem_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhotoImportItem_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    val thumbnail: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportItem_16(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    val importedFileNames: windows.media.import.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportItem_17(ptr, out.ptr))
        out.value?.let { windows.media.import.IVectorView_String(it) }
    }
    val deletedFileNames: windows.media.import.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportItem_18(ptr, out.ptr))
        out.value?.let { windows.media.import.IVectorView_String(it) }
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportItem2_6(query(this@PhotoImportItem.ptr, guidOf(0xf1053505u, 0xf53bu, 0x46a3u, 0x9e303610791a9110uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9d07e76u, 0x9bfcu, 0x43b8u, 0xb356633b6a988c9euL)
    }
}

private fun abiIPhotoImportItemImportedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoImportItemImportedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val importedItem: windows.media.import.PhotoImportItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportItemImportedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.media.import.PhotoImportItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x42cb2fddu, 0x7d68u, 0x47b5u, 0xbc7cceb73e0c77dcuL)
    }
}

object PhotoImportItemSelectionMode {
    const val SelectAll: Int = 0
    const val SelectNone: Int = 1
    const val SelectNew: Int = 2
}

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIPhotoImportManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_PhotoImportSource: CValue<GUID> get() = guidOf(0x3ef45f6eu, 0x39b9u, 0x5976u, 0x86436bafea4d1479uL)

private fun abiIPhotoImportManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_PhotoImportSource(ptr: COpaquePointer) : ComVector<windows.media.import.PhotoImportSource?>(ptr) {
    override operator fun get(index: UInt): windows.media.import.PhotoImportSource? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14223(ptr, index, out.ptr))
        out.value?.let { windows.media.import.PhotoImportSource(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8b7e83fcu, 0xe035u, 0x59dcu, 0x8100fcb935c2d7e4uL)
    }
}

val IID_IVectorView_PhotoImportOperation: CValue<GUID> get() = guidOf(0xa5b07808u, 0x7d18u, 0x5300u, 0x9f011d85149546d2uL)

class IVectorView_PhotoImportOperation(ptr: COpaquePointer) : ComVector<windows.media.import.PhotoImportOperation?>(ptr) {
    override operator fun get(index: UInt): windows.media.import.PhotoImportOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14223(ptr, index, out.ptr))
        out.value?.let { windows.media.import.PhotoImportOperation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa5b07808u, 0x7d18u, 0x5300u, 0x9f011d85149546d2uL)
    }
}

private fun abiIPhotoImportManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoImportManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun isSupportedAsync(): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPhotoImportManagerStatics_6(factory("Windows.Media.Import.PhotoImportManager", guidOf(0x2771903du, 0xa046u, 0x4f06u, 0x9b9cbfd662e83287uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc1d3d1a2u, 0xae17u, 0x5a5fu, 0xb5a2bdcc8844889auL)) { op ->
                memScoped {
                    val out = alloc<UByteVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value.toInt() != 0
                }
            }
        }
    
        suspend fun findAllSourcesAsync(): windows.media.import.IVectorView_PhotoImportSource? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPhotoImportManagerStatics_7(factory("Windows.Media.Import.PhotoImportManager", guidOf(0x2771903du, 0xa046u, 0x4f06u, 0x9b9cbfd662e83287uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x72cde698u, 0x9247u, 0x5053u, 0x8cbdd9076bfdfda5uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.import.IVectorView_PhotoImportSource(it) }
                }
            }
        }
    
        fun getPendingOperations(): windows.media.import.IVectorView_PhotoImportOperation? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhotoImportManagerStatics_8(factory("Windows.Media.Import.PhotoImportManager", guidOf(0x2771903du, 0xa046u, 0x4f06u, 0x9b9cbfd662e83287uL)), out.ptr))
            out.value?.let { windows.media.import.IVectorView_PhotoImportOperation(it) }
        }
    
    }
}

private fun abiIPhotoImportOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_PhotoImportFindItemsResult_UInt32: CValue<GUID> get() = guidOf(0x6e6f9b4eu, 0xc6e1u, 0x5364u, 0xa65011c35211beaduL)

private fun abiIPhotoImportOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportOperation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportOperation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoImportOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val stage: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoImportOperation_6(ptr, out.ptr))
        out.value
    }
    val session: windows.media.import.PhotoImportSession? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportOperation_7(ptr, out.ptr))
        out.value?.let { windows.media.import.PhotoImportSession(it) }
    }
    suspend fun get_ContinueFindingItemsAsync(): windows.media.import.PhotoImportFindItemsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhotoImportOperation_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xdd7a69d4u, 0x2456u, 0x5250u, 0x965331bd2d487104uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.media.import.PhotoImportFindItemsResult(it) }
            }
        }
    }
    suspend fun get_ContinueImportingItemsAsync(): windows.media.import.PhotoImportImportItemsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhotoImportOperation_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xd141ec2u, 0xee90u, 0x53a0u, 0x931810f0ab7f2d17uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.media.import.PhotoImportImportItemsResult(it) }
            }
        }
    }
    suspend fun get_ContinueDeletingImportedItemsFromSourceAsync(): windows.media.import.PhotoImportDeleteImportedItemsFromSourceResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhotoImportOperation_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x5e24e7c1u, 0xf356u, 0x59c1u, 0xb0e5b2dfb225eb4euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.media.import.PhotoImportDeleteImportedItemsFromSourceResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9f797e4u, 0xa09au, 0x4ee4u, 0xa4b120940277a5beuL)
    }
}

object PhotoImportPowerSource {
    const val Unknown: Int = 0
    const val Battery: Int = 1
    const val External: Int = 2
}

data class PhotoImportProgress(val itemsImported: UInt, val totalItemsToImport: UInt, val bytesImported: ULong, val totalBytesToImport: ULong, val importProgress: Double) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = itemsImported
        fieldAt<UIntVar>(memory, 4L).value = totalItemsToImport
        fieldAt<ULongVar>(memory, 8L).value = bytesImported
        fieldAt<ULongVar>(memory, 16L).value = totalBytesToImport
        fieldAt<DoubleVar>(memory, 24L).value = importProgress
    }

    companion object {
        fun read(memory: COpaquePointer): PhotoImportProgress = PhotoImportProgress(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value, fieldAt<ULongVar>(memory, 8L).value, fieldAt<ULongVar>(memory, 16L).value, fieldAt<DoubleVar>(memory, 24L).value)
    }
}

private fun abiIPhotoImportSelectionChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoImportSelectionChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val isSelectionEmpty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhotoImportSelectionChangedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10461782u, 0xfa9du, 0x4c30u, 0x8bc94d64911572d5uL)
    }
}

private fun abiIPhotoImportSession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSession_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSession_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSession_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSession_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPhotoImportSession_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSession_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoImportSession_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSession_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSession_16(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIClosable_6_14314(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPhotoImportSession2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSession2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPhotoImportSession2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSession2_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PhotoImportSession(ptr: COpaquePointer) : Inspectable(ptr) {
    val source: windows.media.import.PhotoImportSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSession_6(ptr, out.ptr))
        out.value?.let { windows.media.import.PhotoImportSource(it) }
    }
    var destinationFolder: windows.storage.IStorageFolder?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSession_9(ptr, out.ptr))
        out.value?.let { windows.storage.IStorageFolder(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            checkHresult(abiIPhotoImportSession_8(ptr, q0))
        }
    var appendSessionDateToDestinationFolder: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhotoImportSession_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhotoImportSession_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    var subfolderCreationMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoImportSession_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhotoImportSession_12(ptr, value))
        }
    var destinationFileNamePrefix: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSession_15(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPhotoImportSession_14(ptr, h0))
        }
    suspend fun findItemsAsync(contentTypeFilter: Int, itemSelectionMode: Int): windows.media.import.PhotoImportFindItemsResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPhotoImportSession_16(ptr, contentTypeFilter, itemSelectionMode, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xdd7a69d4u, 0x2456u, 0x5250u, 0x965331bd2d487104uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.media.import.PhotoImportFindItemsResult(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_14314(query(this@PhotoImportSession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }
    var subfolderDateFormat: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoImportSession2_7(query(this@PhotoImportSession.ptr, guidOf(0x2a526710u, 0x3ec6u, 0x469du, 0xa3752b9f4785391euL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPhotoImportSession2_6(query(this@PhotoImportSession.ptr, guidOf(0x2a526710u, 0x3ec6u, 0x469du, 0xa3752b9f4785391euL)), value))
        }
    var rememberDeselectedItems: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhotoImportSession2_9(query(this@PhotoImportSession.ptr, guidOf(0x2a526710u, 0x3ec6u, 0x469du, 0xa3752b9f4785391euL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPhotoImportSession2_8(query(this@PhotoImportSession.ptr, guidOf(0x2a526710u, 0x3ec6u, 0x469du, 0xa3752b9f4785391euL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa63916eu, 0xecdbu, 0x4efeu, 0x94c65f5cafe34cfbuL)
    }
}

private fun abiIPhotoImportSidecar_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSidecar_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSidecar_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoImportSidecar(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSidecar_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportSidecar_7(ptr, out.ptr))
        out.value
    }
    val date: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPhotoImportSidecar_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46d7d757u, 0xf802u, 0x44c7u, 0x9c987a71f4bc1486uL)
    }
}

private fun abiIPhotoImportSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_14332(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_14332(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIPhotoImportSource_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_14332(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIPhotoImportSource_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PhotoImportStorageMedium: CValue<GUID> get() = guidOf(0x35499439u, 0xe03eu, 0x5711u, 0xa955f7c45928bc90uL)

class IVectorView_PhotoImportStorageMedium(ptr: COpaquePointer) : ComVector<windows.media.import.PhotoImportStorageMedium?>(ptr) {
    override operator fun get(index: UInt): windows.media.import.PhotoImportStorageMedium? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_14223(ptr, index, out.ptr))
        out.value?.let { windows.media.import.PhotoImportStorageMedium(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_14224(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35499439u, 0xe03eu, 0x5711u, 0xa955f7c45928bc90uL)
    }
}

private fun abiIPhotoImportSource_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Boolean: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)

class IReference_Boolean(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReference_1_6_14332(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c00fd60u, 0x2950u, 0x5939u, 0xa21a2d12c5a01b8auL)
    }
}

private fun abiIPhotoImportSource_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportSource_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PhotoImportSource: CValue<GUID> get() = guidOf(0xc8c5dc1eu, 0xeb47u, 0x50b8u, 0xb5d9aafe1a82318auL)

private fun abiIPhotoImportSourceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPhotoImportSourceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PhotoImportSource(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val displayName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val manufacturer: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val model: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serialNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val connectionProtocol: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val connectionTransport: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoImportSource_13(ptr, out.ptr))
        out.value
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoImportSource_14(ptr, out.ptr))
        out.value
    }
    val powerSource: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoImportSource_15(ptr, out.ptr))
        out.value
    }
    val batteryLevelPercent: windows.media.import.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_16(ptr, out.ptr))
        out.value?.let { windows.media.import.IReference_UInt32(it) }
    }
    val dateTime: windows.media.import.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_17(ptr, out.ptr))
        out.value?.let { windows.media.import.IReference_DateTime(it) }
    }
    val storageMedia: windows.media.import.IVectorView_PhotoImportStorageMedium? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_18(ptr, out.ptr))
        out.value?.let { windows.media.import.IVectorView_PhotoImportStorageMedium(it) }
    }
    val isLocked: windows.media.import.IReference_Boolean? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_19(ptr, out.ptr))
        out.value?.let { windows.media.import.IReference_Boolean(it) }
    }
    val isMassStorage: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPhotoImportSource_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val thumbnail: windows.storage.streams.IRandomAccessStreamReference? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_21(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    fun createImportSession(): windows.media.import.PhotoImportSession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportSource_22(ptr, out.ptr))
        out.value?.let { windows.media.import.PhotoImportSession(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1f8ea35eu, 0x145bu, 0x4cd6u, 0x87f154965a982fefuL)
        suspend fun fromIdAsync(sourceId: String): windows.media.import.PhotoImportSource? {
            val operation = memScoped {
                val h0 = hstringOf(sourceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPhotoImportSourceStatics_6(factory("Windows.Media.Import.PhotoImportSource", guidOf(0x528e586u, 0x32d8u, 0x467cu, 0x8cee23a1b2f43e85uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdc38b22au, 0x872eu, 0x53f8u, 0x8e9745ed85df0d23uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.import.PhotoImportSource(it) }
                }
            }
        }
    
        suspend fun fromFolderAsync(sourceRootFolder: Inspectable?): windows.media.import.PhotoImportSource? {
            val operation = memScoped {
                val q0 = sourceRootFolder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPhotoImportSourceStatics_7(factory("Windows.Media.Import.PhotoImportSource", guidOf(0x528e586u, 0x32d8u, 0x467cu, 0x8cee23a1b2f43e85uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdc38b22au, 0x872eu, 0x53f8u, 0x8e9745ed85df0d23uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.import.PhotoImportSource(it) }
                }
            }
        }
    
    }
}

object PhotoImportSourceType {
    const val Generic: Int = 0
    const val Camera: Int = 1
    const val MediaPlayer: Int = 2
    const val Phone: Int = 3
    const val Video: Int = 4
    const val PersonalInfoManager: Int = 5
    const val AudioRecorder: Int = 6
}

object PhotoImportStage {
    const val NotStarted: Int = 0
    const val FindingItems: Int = 1
    const val ImportingItems: Int = 2
    const val DeletingImportedItemsFromSource: Int = 3
}

private fun abiIPhotoImportStorageMedium_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportStorageMedium_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportStorageMedium_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportStorageMedium_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportStorageMedium_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportStorageMedium_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportStorageMedium_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportStorageMedium_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PhotoImportStorageMedium(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportStorageMedium_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportStorageMedium_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serialNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportStorageMedium_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val storageMediumType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoImportStorageMedium_9(ptr, out.ptr))
        out.value
    }
    val supportedAccessMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPhotoImportStorageMedium_10(ptr, out.ptr))
        out.value
    }
    val capacityInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportStorageMedium_11(ptr, out.ptr))
        out.value
    }
    val availableSpaceInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportStorageMedium_12(ptr, out.ptr))
        out.value
    }
    fun refresh(): Unit = memScoped {
        checkHresult(abiIPhotoImportStorageMedium_13(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2b9b093u, 0xfc85u, 0x487fu, 0x87c258d675d05b07uL)
    }
}

object PhotoImportStorageMediumType {
    const val Undefined: Int = 0
    const val Fixed: Int = 1
    const val Removable: Int = 2
}

object PhotoImportSubfolderCreationMode {
    const val DoNotCreateSubfolders: Int = 0
    const val CreateSubfoldersFromFileDate: Int = 1
    const val CreateSubfoldersFromExifDate: Int = 2
    const val KeepOriginalFolderStructure: Int = 3
}

object PhotoImportSubfolderDateFormat {
    const val Year: Int = 0
    const val YearMonth: Int = 1
    const val YearMonthDay: Int = 2
}

private fun abiIPhotoImportVideoSegment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportVideoSegment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportVideoSegment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportVideoSegment_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPhotoImportVideoSegment_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PhotoImportVideoSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportVideoSegment_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIPhotoImportVideoSegment_7(ptr, out.ptr))
        out.value
    }
    val date: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPhotoImportVideoSegment_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val sibling: windows.media.import.PhotoImportSidecar? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportVideoSegment_9(ptr, out.ptr))
        out.value?.let { windows.media.import.PhotoImportSidecar(it) }
    }
    val sidecars: windows.media.import.IVectorView_PhotoImportSidecar? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPhotoImportVideoSegment_10(ptr, out.ptr))
        out.value?.let { windows.media.import.IVectorView_PhotoImportSidecar(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x623c0289u, 0x321au, 0x41d8u, 0x91668c62a333276cuL)
    }
}

