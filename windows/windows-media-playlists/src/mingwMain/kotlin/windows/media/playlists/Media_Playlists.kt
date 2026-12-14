@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.media.playlists

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IVector_StorageFile: CValue<GUID> get() = guidOf(0xfcbc8b8bu, 0x6103u, 0x5b4eu, 0xba004bc2cedb6a35uL)

private fun abiIVector_1_6_15019(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_15020(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_StorageFile: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)

private fun abiIVectorView_1_6_15021(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_15022(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorageFile(ptr: COpaquePointer) : ComVector<windows.storage.StorageFile?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15021(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15022(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80646519u, 0x5e2au, 0x595du, 0xa8cd2a24b4067f1buL)
    }
}

private fun abiIVector_1_8_15023(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_15024(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_15025(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_15026(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_15027(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_15028(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_15029(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_StorageFile(ptr: COpaquePointer) : ComVector<windows.storage.StorageFile?>(ptr) {
    override operator fun get(index: UInt): windows.storage.StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_15019(ptr, index, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_15020(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.media.playlists.IVectorView_StorageFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_15023(ptr, out.ptr))
        out.value?.let { windows.media.playlists.IVectorView_StorageFile(it) }
    }
    operator fun set(index: UInt, value0: windows.storage.StorageFile?): Unit = memScoped {
        checkHresult(abiIVector_1_10_15024(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.storage.StorageFile?): Unit = memScoped {
        checkHresult(abiIVector_1_11_15025(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_15026(ptr, index))
        Unit
    }
    fun append(value0: windows.storage.StorageFile?): Unit = memScoped {
        checkHresult(abiIVector_1_13_15027(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_15028(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_15029(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcbc8b8bu, 0x6103u, 0x5b4eu, 0xba004bc2cedb6a35uL)
    }
}

private fun abiIPlaylist_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlaylist_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_StorageFile: CValue<GUID> get() = guidOf(0x5e52f8ceu, 0xacedu, 0x5a42u, 0x95b4f674dd84885euL)

private fun abiIPlaylist_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIPlaylist_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, a3, address(a4))

val IID_IAsyncOperation_Playlist: CValue<GUID> get() = guidOf(0x8ffb74abu, 0x912fu, 0x5bc1u, 0x87fa2865f673cbfcuL)

private fun abiIPlaylistStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Playlist(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Media.Playlists.Playlist"))
    val files: windows.media.playlists.IVector_StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPlaylist_6(ptr, out.ptr))
        out.value?.let { windows.media.playlists.IVector_StorageFile(it) }
    }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaylist_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun saveAsAsync(saveLocation: Inspectable?, desiredName: String, option: Int): windows.storage.StorageFile? {
        val operation = memScoped {
            val q0 = saveLocation?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val h1 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaylist_8(ptr, q0, h1, option, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }
    suspend fun saveAsAsync(saveLocation: Inspectable?, desiredName: String, option: Int, playlistFormat: Int): windows.storage.StorageFile? {
        val operation = memScoped {
            val q0 = saveLocation?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
            val h1 = hstringOf(desiredName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPlaylist_9(ptr, q0, h1, option, playlistFormat, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe521c894u, 0x2c26u, 0x5946u, 0x9e612b5e188d01eduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.StorageFile(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x803736f5u, 0xcf44u, 0x4d97u, 0x83b37a089e9ab663uL)
        suspend fun loadAsync(file: Inspectable?): windows.media.playlists.Playlist? {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPlaylistStatics_6(factory("Windows.Media.Playlists.Playlist", guidOf(0xc5c331cdu, 0x81f9u, 0x4ff3u, 0x95b970b6ff046b68uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x427deafdu, 0xb226u, 0x5ef0u, 0x9320c9f325e37474uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.media.playlists.Playlist(it) }
                }
            }
        }
    
    }
}

object PlaylistFormat {
    const val WindowsMedia: Int = 0
    const val Zune: Int = 1
    const val M3u: Int = 2
}

