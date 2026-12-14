@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.gaming.preview.gamesenumeration

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_GameListEntry: CValue<GUID> get() = guidOf(0x37bcb2e2u, 0x9c6fu, 0x5658u, 0xa43bed28fe0c8458uL)

private fun abiIGameListStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_IVectorView_GameListEntry: CValue<GUID> get() = guidOf(0x721a94fbu, 0xa733u, 0x5e19u, 0x8abf03249c29870euL)

private fun abiIGameListStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVectorView_1_6_9344(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_9345(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_GameListEntry(ptr: COpaquePointer) : ComVector<windows.gaming.preview.gamesenumeration.GameListEntry?>(ptr) {
    override operator fun get(index: UInt): windows.gaming.preview.gamesenumeration.GameListEntry? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9344(ptr, index, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.GameListEntry(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9345(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeea1ad9u, 0x3e2u, 0x5ba9u, 0xae02daca432f362auL)
    }
}

private fun abiIGameListStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameListStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GameList(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun mergeEntriesAsync(left: windows.gaming.preview.gamesenumeration.GameListEntry?, right: windows.gaming.preview.gamesenumeration.GameListEntry?): windows.gaming.preview.gamesenumeration.GameListEntry? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGameListStatics2_6(factory("Windows.Gaming.Preview.GamesEnumeration.GameList", guidOf(0x395f2098u, 0xea1au, 0x45aau, 0x9268a83905686f27uL)), left?.ptr, right?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa77293e0u, 0xd508u, 0x5582u, 0xac768c9605fa1de9uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.gaming.preview.gamesenumeration.GameListEntry(it) }
                }
            }
        }
    
        suspend fun unmergeEntryAsync(mergedEntry: windows.gaming.preview.gamesenumeration.GameListEntry?): windows.gaming.preview.gamesenumeration.IVectorView_GameListEntry? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGameListStatics2_7(factory("Windows.Gaming.Preview.GamesEnumeration.GameList", guidOf(0x395f2098u, 0xea1au, 0x45aau, 0x9268a83905686f27uL)), mergedEntry?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xeadac44bu, 0x7fddu, 0x5589u, 0xb0931bb73cc64f02uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.gaming.preview.gamesenumeration.IVectorView_GameListEntry(it) }
                }
            }
        }
    
        suspend fun findAllAsync(): windows.gaming.preview.gamesenumeration.IVectorView_GameListEntry? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGameListStatics_6(factory("Windows.Gaming.Preview.GamesEnumeration.GameList", guidOf(0x2ddd0f6fu, 0x9c66u, 0x4b05u, 0x945cd6ed78491b8cuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xeadac44bu, 0x7fddu, 0x5589u, 0xb0931bb73cc64f02uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.gaming.preview.gamesenumeration.IVectorView_GameListEntry(it) }
                }
            }
        }
    
        suspend fun findAllAsync(packageFamilyName: String): windows.gaming.preview.gamesenumeration.IVectorView_GameListEntry? {
            val operation = memScoped {
                val h0 = hstringOf(packageFamilyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIGameListStatics_7(factory("Windows.Gaming.Preview.GamesEnumeration.GameList", guidOf(0x2ddd0f6fu, 0x9c66u, 0x4b05u, 0x945cd6ed78491b8cuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xeadac44bu, 0x7fddu, 0x5589u, 0xb0931bb73cc64f02uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.gaming.preview.gamesenumeration.IVectorView_GameListEntry(it) }
                }
            }
        }
    
        fun onGameAdded(handler: (windows.gaming.preview.gamesenumeration.GameListEntry?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Preview.GamesEnumeration.GameList", guidOf(0x2ddd0f6fu, 0x9c66u, 0x4b05u, 0x945cd6ed78491b8cuL)), 8, 9, delegate1(guidOf(0x25f6a421u, 0xd8f5u, 0x4d91u, 0xb40e53d5e86fde64uL)) { a0 ->
                val p0 = lent(a0) { windows.gaming.preview.gamesenumeration.GameListEntry(it) }
                handler(p0)
                p0?.release()
            })
        }
    
        fun onGameRemoved(handler: (String) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Preview.GamesEnumeration.GameList", guidOf(0x2ddd0f6fu, 0x9c66u, 0x4b05u, 0x945cd6ed78491b8cuL)), 10, 11, delegate1(guidOf(0x10c5648fu, 0x6c8fu, 0x4712u, 0x9b38474bc22e76d8uL)) { a0 ->
                handler(lentHstring(a0))
            })
        }
    
        fun onGameUpdated(handler: (windows.gaming.preview.gamesenumeration.GameListEntry?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Gaming.Preview.GamesEnumeration.GameList", guidOf(0x2ddd0f6fu, 0x9c66u, 0x4b05u, 0x945cd6ed78491b8cuL)), 12, 13, delegate1(guidOf(0x25f6a421u, 0xd8f5u, 0x4d91u, 0xb40e53d5e86fde64uL)) { a0 ->
                val p0 = lent(a0) { windows.gaming.preview.gamesenumeration.GameListEntry(it) }
                handler(p0)
                p0?.release()
            })
        }
    
    }
}

object GameListCategory {
    const val Candidate: Int = 0
    const val ConfirmedBySystem: Int = 1
    const val ConfirmedByUser: Int = 2
}

private fun abiIGameListEntry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIGameListEntry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameListEntry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_9351(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_9352(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_9353(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_9351(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_9352(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_9353(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIGameListEntry_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameListEntry_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIGameListEntry2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameListEntry2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameListEntry2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameListEntry2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameListEntry2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIGameListEntry2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameListEntry2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIGameListEntry2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameListEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayInfo: windows.applicationmodel.AppDisplayInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameListEntry_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.AppDisplayInfo(it) }
    }
    suspend fun launchAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameListEntry_7(ptr, out.ptr))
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
    val category: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameListEntry_8(ptr, out.ptr))
        out.value
    }
    val properties: windows.gaming.preview.gamesenumeration.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameListEntry_9(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IMapView_String_Object(it) }
    }
    suspend fun setCategoryAsync(value0: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameListEntry_10(ptr, value0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val launchableState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameListEntry2_6(query(this@GameListEntry.ptr, guidOf(0xd84a8f8bu, 0x8749u, 0x4a25u, 0x90d3f6c5a427886duL)), out.ptr))
        out.value
    }
    val launcherExecutable: windows.storage.IStorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameListEntry2_7(query(this@GameListEntry.ptr, guidOf(0xd84a8f8bu, 0x8749u, 0x4a25u, 0x90d3f6c5a427886duL)), out.ptr))
        out.value?.let { windows.storage.IStorageFile(it) }
    }
    val launchParameters: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameListEntry2_8(query(this@GameListEntry.ptr, guidOf(0xd84a8f8bu, 0x8749u, 0x4a25u, 0x90d3f6c5a427886duL)), out.ptr))
        takeHstring(out.value)
    }
    suspend fun setLauncherExecutableFileAsync(executableFile: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = executableFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameListEntry2_9(query(this@GameListEntry.ptr, guidOf(0xd84a8f8bu, 0x8749u, 0x4a25u, 0x90d3f6c5a427886duL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun setLauncherExecutableFileAsync(executableFile: Inspectable?, launchParams: String): Unit {
        val operation = memScoped {
            val q0 = executableFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val h1 = hstringOf(launchParams)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameListEntry2_10(query(this@GameListEntry.ptr, guidOf(0xd84a8f8bu, 0x8749u, 0x4a25u, 0x90d3f6c5a427886duL)), q0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val titleId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameListEntry2_11(query(this@GameListEntry.ptr, guidOf(0xd84a8f8bu, 0x8749u, 0x4a25u, 0x90d3f6c5a427886duL)), out.ptr))
        takeHstring(out.value)
    }
    suspend fun setTitleIdAsync(id: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(id)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameListEntry2_12(query(this@GameListEntry.ptr, guidOf(0xd84a8f8bu, 0x8749u, 0x4a25u, 0x90d3f6c5a427886duL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val gameModeConfiguration: windows.gaming.preview.gamesenumeration.GameModeConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameListEntry2_13(query(this@GameListEntry.ptr, guidOf(0xd84a8f8bu, 0x8749u, 0x4a25u, 0x90d3f6c5a427886duL)), out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.GameModeConfiguration(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x735924d3u, 0x811fu, 0x4494u, 0xb69cc641a0c61543uL)
    }
}

object GameListEntryLaunchableState {
    const val NotLaunchable: Int = 0
    const val ByLastRunningFullPath: Int = 1
    const val ByUserProvidedPath: Int = 2
    const val ByTile: Int = 3
}

private fun abiIGameModeConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_9366(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_9367(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_9344(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_9345(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_9368(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_9369(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_9370(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_9371(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_9372(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_9373(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_9374(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_9366(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_9367(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.gaming.preview.gamesenumeration.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_9368(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_9369(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_9370(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_9371(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_9372(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_9373(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_9374(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIGameModeConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Int32: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)

private fun abiIReference_1_6_9376(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Int32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_9376(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)
    }
}

private fun abiIGameModeConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeConfiguration_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIGameModeConfiguration_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameModeConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameModeConfiguration_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGameModeConfiguration_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val relatedProcessNames: windows.gaming.preview.gamesenumeration.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameModeConfiguration_8(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IVector_String(it) }
    }
    var percentGpuTimeAllocatedToGame: windows.gaming.preview.gamesenumeration.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameModeConfiguration_9(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIGameModeConfiguration_10(ptr, q0))
        }
    var percentGpuMemoryAllocatedToGame: windows.gaming.preview.gamesenumeration.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameModeConfiguration_11(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIGameModeConfiguration_12(ptr, q0))
        }
    var percentGpuMemoryAllocatedToSystemCompositor: windows.gaming.preview.gamesenumeration.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameModeConfiguration_13(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIGameModeConfiguration_14(ptr, q0))
        }
    var maxCpuCount: windows.gaming.preview.gamesenumeration.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameModeConfiguration_15(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIGameModeConfiguration_16(ptr, q0))
        }
    var cpuExclusivityMaskLow: windows.gaming.preview.gamesenumeration.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameModeConfiguration_17(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIGameModeConfiguration_18(ptr, q0))
        }
    var cpuExclusivityMaskHigh: windows.gaming.preview.gamesenumeration.IReference_Int32?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameModeConfiguration_19(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IReference_Int32(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x548cefbdu, 0xbc8au, 0x5fa0u, 0x8df2957440fc8bf4uL)) }
            checkHresult(abiIGameModeConfiguration_20(ptr, q0))
        }
    var affinitizeToExclusiveCpus: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGameModeConfiguration_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIGameModeConfiguration_22(ptr, (if (value) 1 else 0).toUByte()))
        }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameModeConfiguration_23(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78e591afu, 0xb142u, 0x4ef0u, 0x883055bc2be4f5eauL)
    }
}

private fun abiIGameModeUserConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeUserConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGameModeUserConfigurationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GameModeUserConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val gamingRelatedProcessNames: windows.gaming.preview.gamesenumeration.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameModeUserConfiguration_6(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IVector_String(it) }
    }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameModeUserConfiguration_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x72d34af4u, 0x756bu, 0x470fu, 0xa0c2ba62a90795dbuL)
        fun getDefault(): windows.gaming.preview.gamesenumeration.GameModeUserConfiguration? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameModeUserConfigurationStatics_6(factory("Windows.Gaming.Preview.GamesEnumeration.GameModeUserConfiguration", guidOf(0x6e50d97cu, 0x66eau, 0x478eu, 0xa4a1f57c0e8d00e7uL)), out.ptr))
            out.value?.let { windows.gaming.preview.gamesenumeration.GameModeUserConfiguration(it) }
        }
    
    }
}

class IGameListEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayInfo: windows.applicationmodel.AppDisplayInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameListEntry_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.AppDisplayInfo(it) }
    }
    suspend fun launchAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameListEntry_7(ptr, out.ptr))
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
    val category: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGameListEntry_8(ptr, out.ptr))
        out.value
    }
    val properties: windows.gaming.preview.gamesenumeration.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGameListEntry_9(ptr, out.ptr))
        out.value?.let { windows.gaming.preview.gamesenumeration.IMapView_String_Object(it) }
    }
    suspend fun setCategoryAsync(value0: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGameListEntry_10(ptr, value0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x735924d3u, 0x811fu, 0x4494u, 0xb69cc641a0c61543uL)
    }
}

