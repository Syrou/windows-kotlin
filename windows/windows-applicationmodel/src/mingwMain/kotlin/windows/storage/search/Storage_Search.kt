@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.storage.search

import kotlinx.cinterop.*
import windows.runtime.*

object CommonFileQuery {
    const val DefaultQuery: Int = 0
    const val OrderByName: Int = 1
    const val OrderByTitle: Int = 2
    const val OrderByMusicProperties: Int = 3
    const val OrderBySearchRank: Int = 4
    const val OrderByDate: Int = 5
}

object CommonFolderQuery {
    const val DefaultQuery: Int = 0
    const val GroupByYear: Int = 100
    const val GroupByMonth: Int = 101
    const val GroupByArtist: Int = 102
    const val GroupByAlbum: Int = 103
    const val GroupByAlbumArtist: Int = 104
    const val GroupByComposer: Int = 105
    const val GroupByGenre: Int = 106
    const val GroupByPublishedYear: Int = 107
    const val GroupByRating: Int = 108
    const val GroupByTag: Int = 109
    const val GroupByAuthor: Int = 110
    const val GroupByType: Int = 111
}

private fun abiIContentIndexer_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContentIndexer_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContentIndexer_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_19453(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_19454(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_19455(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_19453(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_19454(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_19455(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_19456(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.storage.search.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_19456(ptr, out.ptr))
        out.value?.let { windows.storage.search.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIContentIndexer_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContentIndexer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IMapView_String_Object: CValue<GUID> get() = guidOf(0x5dcbee48u, 0x9965u, 0x51dau, 0xa461177c885be7e5uL)

private fun abiIContentIndexer_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMapView_2_6_19460(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_19461(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_19462(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_19460(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_19461(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_19462(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIContentIndexer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_SortEntry: CValue<GUID> get() = guidOf(0x35aff6f9u, 0xef75u, 0x5280u, 0xbb84a2bf8317cf35uL)

val IID_IIterator_SortEntry: CValue<GUID> get() = guidOf(0x520434a2u, 0xacf7u, 0x58c9u, 0xb47a2741f2fac2c2uL)

class IIterator_SortEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_19454(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_19455(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x520434a2u, 0xacf7u, 0x58c9u, 0xb47a2741f2fac2c2uL)
    }
}

class IIterable_SortEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    fun first(): windows.storage.search.IIterator_SortEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_19456(ptr, out.ptr))
        out.value?.let { windows.storage.search.IIterator_SortEntry(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35aff6f9u, 0xef75u, 0x5280u, 0xbb84a2bf8317cf35uL)
    }
}

private fun abiIContentIndexerQueryOperations_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIContentIndexerQueryOperations_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIContentIndexerQueryOperations_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIContentIndexerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContentIndexerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContentIndexer(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun addAsync(indexableContent: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = indexableContent?.let { query(it.ptr, guidOf(0xccf1a05fu, 0xd4b5u, 0x483au, 0xb06ee0db1ec420e4uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexer_6(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun updateAsync(indexableContent: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = indexableContent?.let { query(it.ptr, guidOf(0xccf1a05fu, 0xd4b5u, 0x483au, 0xb06ee0db1ec420e4uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexer_7(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAsync(contentId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(contentId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexer_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteMultipleAsync(contentIds: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = contentIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexer_9(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAllAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexer_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun retrievePropertiesAsync(contentId: String, propertiesToRetrieve: Inspectable?): windows.storage.search.IMapView_String_Object? {
        val operation = memScoped {
            val h0 = hstringOf(contentId)
            val q1 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexer_11(ptr, h0, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x89981889u, 0x1207u, 0x5ae6u, 0x9b28ccc58f3aac6euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IMapView_String_Object(it) }
            }
        }
    }
    val revision: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIContentIndexer_12(ptr, out.ptr))
        out.value
    }
    fun createQuery(searchFilter: String, propertiesToRetrieve: Inspectable?, sortOrder: Inspectable?, searchFilterLanguage: String): windows.storage.search.ContentIndexerQuery? = memScoped {
        val h0 = hstringOf(searchFilter)
        val q1 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        val q2 = sortOrder?.let { query(it.ptr, guidOf(0x35aff6f9u, 0xef75u, 0x5280u, 0xbb84a2bf8317cf35uL)) }
        val h3 = hstringOf(searchFilterLanguage)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentIndexerQueryOperations_6(query(this@ContentIndexer.ptr, guidOf(0x28823e10u, 0x4786u, 0x42f1u, 0x9730792b3566b150uL)), h0, q1, q2, h3, out.ptr))
        out.value?.let { windows.storage.search.ContentIndexerQuery(it) }
    }
    fun createQuery(searchFilter: String, propertiesToRetrieve: Inspectable?, sortOrder: Inspectable?): windows.storage.search.ContentIndexerQuery? = memScoped {
        val h0 = hstringOf(searchFilter)
        val q1 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        val q2 = sortOrder?.let { query(it.ptr, guidOf(0x35aff6f9u, 0xef75u, 0x5280u, 0xbb84a2bf8317cf35uL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentIndexerQueryOperations_7(query(this@ContentIndexer.ptr, guidOf(0x28823e10u, 0x4786u, 0x42f1u, 0x9730792b3566b150uL)), h0, q1, q2, out.ptr))
        out.value?.let { windows.storage.search.ContentIndexerQuery(it) }
    }
    fun createQuery(searchFilter: String, propertiesToRetrieve: Inspectable?): windows.storage.search.ContentIndexerQuery? = memScoped {
        val h0 = hstringOf(searchFilter)
        val q1 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentIndexerQueryOperations_8(query(this@ContentIndexer.ptr, guidOf(0x28823e10u, 0x4786u, 0x42f1u, 0x9730792b3566b150uL)), h0, q1, out.ptr))
        out.value?.let { windows.storage.search.ContentIndexerQuery(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb1767f8du, 0xf698u, 0x4982u, 0xb05f3a6e8cab01a2uL)
        fun getIndexer(indexName: String): windows.storage.search.ContentIndexer? = memScoped {
            val h0 = hstringOf(indexName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexerStatics_6(factory("Windows.Storage.Search.ContentIndexer", guidOf(0x8c488375u, 0xb37eu, 0x4c60u, 0x9ba8b760fda3e59duL)), h0, out.ptr))
            out.value?.let { windows.storage.search.ContentIndexer(it) }
        }
    
        fun getIndexer(): windows.storage.search.ContentIndexer? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexerStatics_7(factory("Windows.Storage.Search.ContentIndexer", guidOf(0x8c488375u, 0xb37eu, 0x4c60u, 0x9ba8b760fda3e59duL)), out.ptr))
            out.value?.let { windows.storage.search.ContentIndexer(it) }
        }
    
    }
}

val IID_IAsyncOperation_UInt32: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)

private fun abiIContentIndexerQuery_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_IMapView_String_Object: CValue<GUID> get() = guidOf(0xfc227365u, 0x219du, 0x5d59u, 0x8b5b58eb0a91ca0auL)

private fun abiIContentIndexerQuery_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIVectorView_1_6_19471(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_19472(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IMapView_String_Object(ptr: COpaquePointer) : ComVector<windows.storage.search.IMapView_String_Object?>(ptr) {
    override operator fun get(index: UInt): windows.storage.search.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19471(ptr, index, out.ptr))
        out.value?.let { windows.storage.search.IMapView_String_Object(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19472(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x172a655bu, 0xb3b8u, 0x5eaeu, 0xbc2ea6a1f1708b4buL)
    }
}

private fun abiIContentIndexerQuery_8(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

val IID_IAsyncOperation_IVectorView_IIndexableContent: CValue<GUID> get() = guidOf(0x919850e1u, 0x84bu, 0x5f9bu, 0xa0a050db0cd5da91uL)

private fun abiIContentIndexerQuery_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IIndexableContent(ptr: COpaquePointer) : ComVector<windows.storage.search.IIndexableContent?>(ptr) {
    override operator fun get(index: UInt): windows.storage.search.IIndexableContent? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19471(ptr, index, out.ptr))
        out.value?.let { windows.storage.search.IIndexableContent(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19472(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4512416u, 0x6bb8u, 0x5c6fu, 0xb83abf8a2788ce9fuL)
    }
}

private fun abiIContentIndexerQuery_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIContentIndexerQuery_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContentIndexerQuery(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getCountAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexerQuery_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun getPropertiesAsync(): windows.storage.search.IVectorView_IMapView_String_Object? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexerQuery_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa782a13au, 0x16a0u, 0x5326u, 0xb985c4ca49e54e77uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_IMapView_String_Object(it) }
            }
        }
    }
    suspend fun getPropertiesAsync(startIndex: UInt, maxItems: UInt): windows.storage.search.IVectorView_IMapView_String_Object? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexerQuery_8(ptr, startIndex, maxItems, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa782a13au, 0x16a0u, 0x5326u, 0xb985c4ca49e54e77uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_IMapView_String_Object(it) }
            }
        }
    }
    suspend fun getAsync(): windows.storage.search.IVectorView_IIndexableContent? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexerQuery_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6a29f493u, 0xefb7u, 0x5fdbu, 0xa13ef2c28b4dab58uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_IIndexableContent(it) }
            }
        }
    }
    suspend fun getAsync(startIndex: UInt, maxItems: UInt): windows.storage.search.IVectorView_IIndexableContent? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentIndexerQuery_10(ptr, startIndex, maxItems, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x6a29f493u, 0xefb7u, 0x5fdbu, 0xa13ef2c28b4dab58uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_IIndexableContent(it) }
            }
        }
    }
    val queryFolder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIContentIndexerQuery_11(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70e3b0f8u, 0x4bfcu, 0x428au, 0x8889cc51da9a7b9duL)
    }
}

object DateStackOption {
    const val None: Int = 0
    const val Year: Int = 1
    const val Month: Int = 2
}

object FolderDepth {
    const val Shallow: Int = 0
    const val Deep: Int = 1
}

private fun abiIIndexableContent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIndexableContent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_Object: CValue<GUID> get() = guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)

private fun abiIMap_2_6_19479(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_19480(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_19481(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_9_19482(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_19483(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_19484(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_19485(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_19479(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_19480(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_19481(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.storage.search.IMapView_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_19482(ptr, out.ptr))
        out.value?.let { windows.storage.search.IMapView_String_Object(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_19483(ptr, h0, value0?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_19484(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_19485(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b0d3570u, 0x877u, 0x5ec2u, 0x8a2c3b9539506acauL)
    }
}

private fun abiIIndexableContent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIndexableContent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIndexableContent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIndexableContent_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIndexableContent_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIndexableContent(ptr: COpaquePointer) : Inspectable(ptr) {
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexableContent_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIndexableContent_7(ptr, h0))
        }
    val properties: windows.storage.search.IMap_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexableContent_8(ptr, out.ptr))
        out.value?.let { windows.storage.search.IMap_String_Object(it) }
    }
    var stream: windows.storage.streams.IRandomAccessStream?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexableContent_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIIndexableContent_10(ptr, q0))
        }
    var streamContentType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexableContent_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIndexableContent_12(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xccf1a05fu, 0xd4b5u, 0x483au, 0xb06ee0db1ec420e4uL)
    }
}

val IID_IAsyncOperation_IndexedState: CValue<GUID> get() = guidOf(0x88694b1fu, 0xf380u, 0x574du, 0x8a054f67bd52cd11uL)

private fun abiIStorageFolderQueryOperations_6_19491(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_7_19492(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_8_19493(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_9_19494(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_10_19495(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_11_19496(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_12_19497(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_13_19498(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageFolderQueryOperations_14_19499(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_StorageFile: CValue<GUID> get() = guidOf(0x3362e33u, 0xe413u, 0x5f29u, 0x97d048a4780935f9uL)

private fun abiIStorageFolderQueryOperations_15_19500(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

class IVectorView_StorageFile(ptr: COpaquePointer) : ComVector<windows.storage.StorageFile?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19471(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19472(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)
    }
}

private fun abiIStorageFolderQueryOperations_16_19501(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_IVectorView_StorageFolder: CValue<GUID> get() = guidOf(0xca40b21bu, 0xaeb1u, 0x5a61u, 0x9e083bd5d9594023uL)

private fun abiIStorageFolderQueryOperations_17_19502(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3))

class IVectorView_StorageFolder(ptr: COpaquePointer) : ComVector<windows.storage.StorageFolder?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFolder? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19471(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19472(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe20debc6u, 0xdc4eu, 0x542eu, 0xa2e7a24d19c8dd62uL)
    }
}

private fun abiIStorageFolderQueryOperations_18_19503(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_IVectorView_IStorageItem: CValue<GUID> get() = guidOf(0x4b1c0fd7u, 0x7a01u, 0x5e7au, 0xa6febe4500283f23uL)

private fun abiIStorageFolderQueryOperations_19_19504(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

class IVectorView_IStorageItem(ptr: COpaquePointer) : ComVector<windows.storage.IStorageItem?>(ptr) {
    override operator fun get(index: UInt): windows.storage.IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19471(ptr, index, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19472(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)
    }
}

private fun abiIStorageFolderQueryOperations_20_19505(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageFolderQueryOperations_21_19506(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIStorageFolderQueryOperations_22_19507(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class IStorageFolderQueryOperations(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getIndexedStateAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_6_19491(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb67a3cbau, 0xf5f7u, 0x5e51u, 0x968a385126d1f918uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun createFileQuery(): windows.storage.search.StorageFileQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_7_19492(ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    fun createFileQuery(query: Int): windows.storage.search.StorageFileQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_8_19493(ptr, query, out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    fun createFileQueryWithOptions(queryOptions: windows.storage.search.QueryOptions?): windows.storage.search.StorageFileQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_9_19494(ptr, queryOptions?.ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
    fun createFolderQuery(): windows.storage.search.StorageFolderQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_10_19495(ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageFolderQueryResult(it) }
    }
    fun createFolderQuery(query: Int): windows.storage.search.StorageFolderQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_11_19496(ptr, query, out.ptr))
        out.value?.let { windows.storage.search.StorageFolderQueryResult(it) }
    }
    fun createFolderQueryWithOptions(queryOptions: windows.storage.search.QueryOptions?): windows.storage.search.StorageFolderQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_12_19497(ptr, queryOptions?.ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageFolderQueryResult(it) }
    }
    fun createItemQuery(): windows.storage.search.StorageItemQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_13_19498(ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageItemQueryResult(it) }
    }
    fun createItemQueryWithOptions(queryOptions: windows.storage.search.QueryOptions?): windows.storage.search.StorageItemQueryResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFolderQueryOperations_14_19499(ptr, queryOptions?.ptr, out.ptr))
        out.value?.let { windows.storage.search.StorageItemQueryResult(it) }
    }
    suspend fun getFilesAsync(query: Int, startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.search.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_15_19500(ptr, query, startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getFilesAsync(query: Int): windows.storage.search.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_16_19501(ptr, query, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getFoldersAsync(query: Int, startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.search.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_17_19502(ptr, query, startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getFoldersAsync(query: Int): windows.storage.search.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_18_19503(ptr, query, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getItemsAsync(startIndex: UInt, maxItemsToRetrieve: UInt): windows.storage.search.IVectorView_IStorageItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryOperations_19_19504(ptr, startIndex, maxItemsToRetrieve, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51436e75u, 0xace1u, 0x5a68u, 0xb260f843b846f0dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_IStorageItem(it) }
            }
        }
    }
    fun areQueryOptionsSupported(queryOptions: windows.storage.search.QueryOptions?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFolderQueryOperations_20_19505(ptr, queryOptions?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun isCommonFolderQuerySupported(query: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFolderQueryOperations_21_19506(ptr, query, out.ptr))
        out.value.toInt() != 0
    }
    fun isCommonFileQuerySupported(query: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStorageFolderQueryOperations_22_19507(ptr, query, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb43ccc9u, 0x446bu, 0x4a4fu, 0xbe97757771be5203uL)
    }
}

private fun abiIStorageQueryResultBase_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageQueryResultBase_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageQueryResultBase_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStorageQueryResultBase_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageQueryResultBase_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IStorageQueryResultBase(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getItemCountAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageQueryResultBase_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    val folder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageQueryResultBase_7(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    fun onContentsChanged(handler: (windows.storage.search.IStorageQueryResultBase?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x4ba22861u, 0xc4u, 0x597fu, 0xb6bf3af516f3b870uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.search.IStorageQueryResultBase(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onOptionsChanged(handler: (windows.storage.search.IStorageQueryResultBase?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x4ba22861u, 0xc4u, 0x597fu, 0xb6bf3af516f3b870uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.search.IStorageQueryResultBase(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun findStartIndexAsync(value0: Inspectable?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageQueryResultBase_12(ptr, value0?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun getCurrentQueryOptions(): windows.storage.search.QueryOptions? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageQueryResultBase_13(ptr, out.ptr))
        out.value?.let { windows.storage.search.QueryOptions(it) }
    }
    fun applyNewQueryOptions(newQueryOptions: windows.storage.search.QueryOptions?): Unit = memScoped {
        checkHresult(abiIStorageQueryResultBase_14(ptr, newQueryOptions?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)
    }
}

class IndexableContent(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Search.IndexableContent"))
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexableContent_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIndexableContent_7(ptr, h0))
        }
    val properties: windows.storage.search.IMap_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexableContent_8(ptr, out.ptr))
        out.value?.let { windows.storage.search.IMap_String_Object(it) }
    }
    var stream: windows.storage.streams.IRandomAccessStream?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexableContent_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIIndexableContent_10(ptr, q0))
        }
    var streamContentType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIndexableContent_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIndexableContent_12(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xccf1a05fu, 0xd4b5u, 0x483au, 0xb06ee0db1ec420e4uL)
    }
}

object IndexedState {
    const val Unknown: Int = 0
    const val NotIndexed: Int = 1
    const val PartiallyIndexed: Int = 2
    const val FullyIndexed: Int = 3
}

object IndexerOption {
    const val UseIndexerWhenAvailable: Int = 0
    const val OnlyUseIndexer: Int = 1
    const val DoNotUseIndexer: Int = 2
    const val OnlyUseIndexerAndOptimizeForIndexedProperties: Int = 3
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_19513(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_19514(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19471(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19472(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_19515(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_19516(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_19517(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_19518(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_19519(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_19520(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_19521(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19513(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19514(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.search.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19515(ptr, out.ptr))
        out.value?.let { windows.storage.search.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_19516(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_19517(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19518(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_19519(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19520(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19521(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIQueryOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIQueryOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IVector_SortEntry: CValue<GUID> get() = guidOf(0xd8ea401bu, 0x47b3u, 0x5254u, 0x84f4eea10c4cf068uL)

val IID_IVectorView_SortEntry: CValue<GUID> get() = guidOf(0x823c7604u, 0xb37bu, 0x5465u, 0xa16929497893cdb9uL)

class IVectorView_SortEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19472(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x823c7604u, 0xb37bu, 0x5465u, 0xa16929497893cdb9uL)
    }
}

class IVector_SortEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19514(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.search.IVectorView_SortEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19515(ptr, out.ptr))
        out.value?.let { windows.storage.search.IVectorView_SortEntry(it) }
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19518(ptr, index))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19520(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19521(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8ea401bu, 0x47b3u, 0x5254u, 0x84f4eea10c4cf068uL)
    }
}

private fun abiIQueryOptions_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptions_22(self: COpaquePointer?, a0: Int, a1: UInt, a2: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt())

private fun abiIQueryOptions_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIQueryOptionsWithProviderFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptionsAdditionalSearchSources_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptionsAdditionalSearchSources_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIQueryOptionsAdditionalSearchSources_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIQueryOptionsAdditionalSearchSources_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIQueryOptionsFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIQueryOptionsFactory_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class QueryOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(query: Int, fileTypeFilter: Inspectable?) : this(newQueryOptions0(query, fileTypeFilter))
    constructor(query: Int) : this(newQueryOptions1(query))
    constructor() : this(activate("Windows.Storage.Search.QueryOptions"))
    val fileTypeFilter: windows.storage.search.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQueryOptions_6(ptr, out.ptr))
        out.value?.let { windows.storage.search.IVector_String(it) }
    }
    var folderDepth: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIQueryOptions_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIQueryOptions_8(ptr, value))
        }
    var applicationSearchFilter: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQueryOptions_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIQueryOptions_10(ptr, h0))
        }
    var userSearchFilter: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQueryOptions_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIQueryOptions_12(ptr, h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQueryOptions_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIQueryOptions_14(ptr, h0))
        }
    var indexerOption: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIQueryOptions_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIQueryOptions_16(ptr, value))
        }
    val sortOrder: windows.storage.search.IVector_SortEntry? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQueryOptions_17(ptr, out.ptr))
        out.value?.let { windows.storage.search.IVector_SortEntry(it) }
    }
    val groupPropertyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQueryOptions_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val dateStackOption: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIQueryOptions_19(ptr, out.ptr))
        out.value
    }
    fun saveToString(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQueryOptions_20(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun loadFromString(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIQueryOptions_21(ptr, h0))
        Unit
    }
    fun setThumbnailPrefetch(mode: Int, requestedSize: UInt, options: UInt): Unit = memScoped {
        checkHresult(abiIQueryOptions_22(ptr, mode, requestedSize, options))
        Unit
    }
    fun setPropertyPrefetch(options: UInt, propertiesToRetrieve: Inspectable?): Unit = memScoped {
        val q1 = propertiesToRetrieve?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        checkHresult(abiIQueryOptions_23(ptr, options, q1))
        Unit
    }
    val storageProviderIdFilter: windows.storage.search.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIQueryOptionsWithProviderFilter_6(query(this@QueryOptions.ptr, guidOf(0x5b9d1026u, 0x15c4u, 0x44ddu, 0xb89a47a59b7d7c4fuL)), out.ptr))
        out.value?.let { windows.storage.search.IVector_String(it) }
    }
    var includeLocalSemanticIndex: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIQueryOptionsAdditionalSearchSources_6(query(this@QueryOptions.ptr, guidOf(0x8d342d6bu, 0x8800u, 0x426eu, 0xb5cf4b328f824e7euL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIQueryOptionsAdditionalSearchSources_7(query(this@QueryOptions.ptr, guidOf(0x8d342d6bu, 0x8800u, 0x426eu, 0xb5cf4b328f824e7euL)), (if (value) 1 else 0).toUByte()))
        }
    var includeCloudProviders: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIQueryOptionsAdditionalSearchSources_8(query(this@QueryOptions.ptr, guidOf(0x8d342d6bu, 0x8800u, 0x426eu, 0xb5cf4b328f824e7euL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIQueryOptionsAdditionalSearchSources_9(query(this@QueryOptions.ptr, guidOf(0x8d342d6bu, 0x8800u, 0x426eu, 0xb5cf4b328f824e7euL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1e5e46eeu, 0xf45u, 0x4838u, 0xa8e9d0479d446c30uL)
    }
}

private fun newQueryOptions0(query: Int, fileTypeFilter: Inspectable?): COpaquePointer = memScoped {
    val q1 = fileTypeFilter?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIQueryOptionsFactory_6(factory("Windows.Storage.Search.QueryOptions", guidOf(0x32e1f8cu, 0xa9c1u, 0x4e71u, 0x80110dee9d4811a3uL)), query, q1, out.ptr))
    out.value!!
}

private fun newQueryOptions1(query: Int): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIQueryOptionsFactory_7(factory("Windows.Storage.Search.QueryOptions", guidOf(0x32e1f8cu, 0xa9c1u, 0x4e71u, 0x80110dee9d4811a3uL)), query, out.ptr))
    out.value!!
}

class SortEntryVector(ptr: COpaquePointer) : Inspectable(ptr) {
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19514(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.storage.search.IVectorView_SortEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19515(ptr, out.ptr))
        out.value?.let { windows.storage.search.IVectorView_SortEntry(it) }
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19518(ptr, index))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19520(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19521(ptr))
        Unit
    }
    fun first(): windows.storage.search.IIterator_SortEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_19456(query(this@SortEntryVector.ptr, guidOf(0x35aff6f9u, 0xef75u, 0x5280u, 0xbb84a2bf8317cf35uL)), out.ptr))
        out.value?.let { windows.storage.search.IIterator_SortEntry(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8ea401bu, 0x47b3u, 0x5254u, 0x84f4eea10c4cf068uL)
    }
}

private fun abiIStorageFileQueryResult_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIStorageFileQueryResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_IVectorView_TextSegment: CValue<GUID> get() = guidOf(0xa31b6540u, 0xb2b1u, 0x536du, 0x818f8ade7051c3b3uL)

val IID_IVectorView_TextSegment: CValue<GUID> get() = guidOf(0x2f245f9du, 0xeb5fu, 0x5641u, 0x9dcc6ab1946cc7e6uL)

class IVectorView_TextSegment(ptr: COpaquePointer) : ComVector<windows.data.text.TextSegment>(ptr) {
    override operator fun get(index: UInt): windows.data.text.TextSegment = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_19471(ptr, index, out))
        windows.data.text.TextSegment.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19472(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f245f9du, 0xeb5fu, 0x5641u, 0x9dcc6ab1946cc7e6uL)
    }
}

val IID_IMapView_String_IVectorView_TextSegment: CValue<GUID> get() = guidOf(0x91d443d6u, 0x3777u, 0x5102u, 0xb0bc3d4183a26ff9uL)

class IMapView_String_IVectorView_TextSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.storage.search.IVectorView_TextSegment? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_19460(ptr, h0, out.ptr))
        out.value?.let { windows.storage.search.IVectorView_TextSegment(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_19461(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_19462(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91d443d6u, 0x3777u, 0x5102u, 0xb0bc3d4183a26ff9uL)
    }
}

class IMap_String_IVectorView_TextSegment(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.storage.search.IVectorView_TextSegment? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_19479(ptr, h0, out.ptr))
        out.value?.let { windows.storage.search.IVectorView_TextSegment(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_19480(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_19481(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.storage.search.IMapView_String_IVectorView_TextSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_19482(ptr, out.ptr))
        out.value?.let { windows.storage.search.IMapView_String_IVectorView_TextSegment(it) }
    }
    fun insert(key: String, value0: Inspectable?): Boolean = memScoped {
        val h0 = hstringOf(key)
        val q1 = value0?.let { query(it.ptr, guidOf(0x2f245f9du, 0xeb5fu, 0x5641u, 0x9dcc6ab1946cc7e6uL)) }
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_19483(ptr, h0, q1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_19484(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_19485(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa31b6540u, 0xb2b1u, 0x536du, 0x818f8ade7051c3b3uL)
    }
}

private fun abiIStorageFileQueryResult2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StorageFileQueryResult(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getFilesAsync(startIndex: UInt, maxNumberOfItems: UInt): windows.storage.search.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFileQueryResult_6(ptr, startIndex, maxNumberOfItems, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getFilesAsync(): windows.storage.search.IVectorView_StorageFile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFileQueryResult_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcb4206c5u, 0x988u, 0x5104u, 0xafa9253c298f86fduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_StorageFile(it) }
            }
        }
    }
    suspend fun getItemCountAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageQueryResultBase_6(query(this@StorageFileQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    val folder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageQueryResultBase_7(query(this@StorageFileQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    fun onContentsChanged(handler: (windows.storage.search.IStorageQueryResultBase?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@StorageFileQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), 8, 9, delegate2(guidOf(0x4ba22861u, 0xc4u, 0x597fu, 0xb6bf3af516f3b870uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.search.IStorageQueryResultBase(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onOptionsChanged(handler: (windows.storage.search.IStorageQueryResultBase?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@StorageFileQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), 10, 11, delegate2(guidOf(0x4ba22861u, 0xc4u, 0x597fu, 0xb6bf3af516f3b870uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.search.IStorageQueryResultBase(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun findStartIndexAsync(value0: Inspectable?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageQueryResultBase_12(query(this@StorageFileQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), value0?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun getCurrentQueryOptions(): windows.storage.search.QueryOptions? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageQueryResultBase_13(query(this@StorageFileQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), out.ptr))
        out.value?.let { windows.storage.search.QueryOptions(it) }
    }
    fun applyNewQueryOptions(newQueryOptions: windows.storage.search.QueryOptions?): Unit = memScoped {
        checkHresult(abiIStorageQueryResultBase_14(query(this@StorageFileQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), newQueryOptions?.ptr))
        Unit
    }
    fun getMatchingPropertiesWithRanges(file: windows.storage.StorageFile?): windows.storage.search.IMap_String_IVectorView_TextSegment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageFileQueryResult2_6(query(this@StorageFileQueryResult.ptr, guidOf(0x4e5db9ddu, 0x7141u, 0x46c4u, 0x8be3e9dc9e27275cuL)), file?.ptr, out.ptr))
        out.value?.let { windows.storage.search.IMap_String_IVectorView_TextSegment(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52fda447u, 0x2baau, 0x412cu, 0xb29fd4b1778efa1euL)
    }
}

private fun abiIStorageFolderQueryResult_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIStorageFolderQueryResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageFolderQueryResult(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getFoldersAsync(startIndex: UInt, maxNumberOfItems: UInt): windows.storage.search.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryResult_6(ptr, startIndex, maxNumberOfItems, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getFoldersAsync(): windows.storage.search.IVectorView_StorageFolder? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageFolderQueryResult_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xed2d1d9bu, 0x26ecu, 0x5be7u, 0xa8a356458933d25fuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_StorageFolder(it) }
            }
        }
    }
    suspend fun getItemCountAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageQueryResultBase_6(query(this@StorageFolderQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    val folder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageQueryResultBase_7(query(this@StorageFolderQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    fun onContentsChanged(handler: (windows.storage.search.IStorageQueryResultBase?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@StorageFolderQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), 8, 9, delegate2(guidOf(0x4ba22861u, 0xc4u, 0x597fu, 0xb6bf3af516f3b870uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.search.IStorageQueryResultBase(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onOptionsChanged(handler: (windows.storage.search.IStorageQueryResultBase?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@StorageFolderQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), 10, 11, delegate2(guidOf(0x4ba22861u, 0xc4u, 0x597fu, 0xb6bf3af516f3b870uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.search.IStorageQueryResultBase(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun findStartIndexAsync(value0: Inspectable?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageQueryResultBase_12(query(this@StorageFolderQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), value0?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun getCurrentQueryOptions(): windows.storage.search.QueryOptions? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageQueryResultBase_13(query(this@StorageFolderQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), out.ptr))
        out.value?.let { windows.storage.search.QueryOptions(it) }
    }
    fun applyNewQueryOptions(newQueryOptions: windows.storage.search.QueryOptions?): Unit = memScoped {
        checkHresult(abiIStorageQueryResultBase_14(query(this@StorageFolderQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), newQueryOptions?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6654c911u, 0x7d66u, 0x46fau, 0xaecfe4a4baa93ab8uL)
    }
}

private fun abiIStorageItemQueryResult_6(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIStorageItemQueryResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageItemQueryResult(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getItemsAsync(startIndex: UInt, maxNumberOfItems: UInt): windows.storage.search.IVectorView_IStorageItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemQueryResult_6(ptr, startIndex, maxNumberOfItems, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51436e75u, 0xace1u, 0x5a68u, 0xb260f843b846f0dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_IStorageItem(it) }
            }
        }
    }
    suspend fun getItemsAsync(): windows.storage.search.IVectorView_IStorageItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageItemQueryResult_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51436e75u, 0xace1u, 0x5a68u, 0xb260f843b846f0dbuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.search.IVectorView_IStorageItem(it) }
            }
        }
    }
    suspend fun getItemCountAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageQueryResultBase_6(query(this@StorageItemQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    val folder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageQueryResultBase_7(query(this@StorageItemQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    fun onContentsChanged(handler: (windows.storage.search.IStorageQueryResultBase?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@StorageItemQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), 8, 9, delegate2(guidOf(0x4ba22861u, 0xc4u, 0x597fu, 0xb6bf3af516f3b870uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.search.IStorageQueryResultBase(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onOptionsChanged(handler: (windows.storage.search.IStorageQueryResultBase?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@StorageItemQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), 10, 11, delegate2(guidOf(0x4ba22861u, 0xc4u, 0x597fu, 0xb6bf3af516f3b870uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.storage.search.IStorageQueryResultBase(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun findStartIndexAsync(value0: Inspectable?): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStorageQueryResultBase_12(query(this@StorageItemQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), value0?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9343b6e7u, 0xe3d2u, 0x5e4au, 0xab2d2bce4919a6a4uL)) { op ->
            memScoped {
                val out = alloc<UIntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun getCurrentQueryOptions(): windows.storage.search.QueryOptions? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageQueryResultBase_13(query(this@StorageItemQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), out.ptr))
        out.value?.let { windows.storage.search.QueryOptions(it) }
    }
    fun applyNewQueryOptions(newQueryOptions: windows.storage.search.QueryOptions?): Unit = memScoped {
        checkHresult(abiIStorageQueryResultBase_14(query(this@StorageItemQueryResult.ptr, guidOf(0xc297d70du, 0x7353u, 0x47abu, 0xba588c61425dc54buL)), newQueryOptions?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8948079u, 0x9d58u, 0x47b8u, 0xb2b241b07f4795f9uL)
    }
}

private fun abiIStorageLibraryChangeTrackerTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibraryChangeTrackerTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorageLibraryChangeTrackerTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val folder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageLibraryChangeTrackerTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    val changeTracker: windows.storage.StorageLibraryChangeTracker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageLibraryChangeTrackerTriggerDetails_7(ptr, out.ptr))
        out.value?.let { windows.storage.StorageLibraryChangeTracker(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1dc7a369u, 0xb7a3u, 0x4df2u, 0x9d61eba85a0343d2uL)
    }
}

private fun abiIStorageLibraryContentChangedTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorageLibraryContentChangedTriggerDetails_7(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class StorageLibraryContentChangedTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val folder: windows.storage.StorageFolder? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageLibraryContentChangedTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFolder(it) }
    }
    fun createModifiedSinceQuery(lastQueryTime: windows.foundation.DateTime): windows.storage.search.StorageItemQueryResult? = memScoped {
        val s0 = allocArray<LongVar>(1)
        lastQueryTime.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorageLibraryContentChangedTriggerDetails_7(ptr, byValue(s0, 8L), out.ptr))
        out.value?.let { windows.storage.search.StorageItemQueryResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a371977u, 0xabbfu, 0x4e1du, 0x8aa56385d8884799uL)
    }
}

private fun abiIValueAndLanguage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueAndLanguage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueAndLanguage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIValueAndLanguage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ValueAndLanguage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Storage.Search.ValueAndLanguage"))
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIValueAndLanguage_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIValueAndLanguage_7(ptr, h0))
        }
    var value: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIValueAndLanguage_8(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIValueAndLanguage_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9914881u, 0xa1eeu, 0x4bc4u, 0x92a5466968e30436uL)
    }
}

