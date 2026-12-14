@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.startscreen

import kotlinx.cinterop.*
import windows.runtime.*

object ForegroundText {
    const val Dark: Int = 0
    const val Light: Int = 1
}

val IID_IVector_JumpListItem: CValue<GUID> get() = guidOf(0xaf8f3fb2u, 0xf179u, 0x5f0au, 0xaa0928942eedf625uL)

private fun abiIVector_1_6_23007(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_23008(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_JumpListItem: CValue<GUID> get() = guidOf(0xbe418be9u, 0xab72u, 0x56b0u, 0xb6d3ec70ef11f663uL)

private fun abiIVectorView_1_6_23009(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_23010(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_JumpListItem(ptr: COpaquePointer) : ComVector<windows.ui.startscreen.JumpListItem?>(ptr) {
    override operator fun get(index: UInt): windows.ui.startscreen.JumpListItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23009(ptr, index, out.ptr))
        out.value?.let { windows.ui.startscreen.JumpListItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23010(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe418be9u, 0xab72u, 0x56b0u, 0xb6d3ec70ef11f663uL)
    }
}

private fun abiIVector_1_8_23011(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_23012(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_23013(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_23014(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_23015(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_23016(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_23017(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_JumpListItem(ptr: COpaquePointer) : ComVector<windows.ui.startscreen.JumpListItem?>(ptr) {
    override operator fun get(index: UInt): windows.ui.startscreen.JumpListItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_23007(ptr, index, out.ptr))
        out.value?.let { windows.ui.startscreen.JumpListItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_23008(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.startscreen.IVectorView_JumpListItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_23011(ptr, out.ptr))
        out.value?.let { windows.ui.startscreen.IVectorView_JumpListItem(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.startscreen.JumpListItem?): Unit = memScoped {
        checkHresult(abiIVector_1_10_23012(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.startscreen.JumpListItem?): Unit = memScoped {
        checkHresult(abiIVector_1_11_23013(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_23014(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.startscreen.JumpListItem?): Unit = memScoped {
        checkHresult(abiIVector_1_13_23015(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_23016(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_23017(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf8f3fb2u, 0xf179u, 0x5f0au, 0xaa0928942eedf625uL)
    }
}

private fun abiIJumpList_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpList_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIJumpList_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_JumpList: CValue<GUID> get() = guidOf(0x1c008c58u, 0x733bu, 0x5b42u, 0x962ab33328236cd3uL)

private fun abiIJumpListStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class JumpList(ptr: COpaquePointer) : Inspectable(ptr) {
    val items: windows.ui.startscreen.IVector_JumpListItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJumpList_6(ptr, out.ptr))
        out.value?.let { windows.ui.startscreen.IVector_JumpListItem(it) }
    }
    var systemGroupKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIJumpList_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIJumpList_8(ptr, value))
        }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJumpList_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0234c3eu, 0xcd6fu, 0x4cb6u, 0xa61161fd505f3ed1uL)
        suspend fun loadCurrentAsync(): windows.ui.startscreen.JumpList? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIJumpListStatics_6(factory("Windows.UI.StartScreen.JumpList", guidOf(0xa7e0c681u, 0xe67eu, 0x4b74u, 0x82503f322c4d92c3uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3c047c6au, 0xc55bu, 0x5485u, 0xb6738d4bd7c342e2uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.startscreen.JumpList(it) }
                }
            }
        }
    
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIJumpListStatics_7(factory("Windows.UI.StartScreen.JumpList", guidOf(0xa7e0c681u, 0xe67eu, 0x4b74u, 0x82503f322c4d92c3uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIJumpListItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItem_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJumpListItemStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIJumpListItemStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class JumpListItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIJumpListItem_6(ptr, out.ptr))
        out.value
    }
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJumpListItem_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val removedByUser: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJumpListItem_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJumpListItem_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIJumpListItem_10(ptr, h0))
        }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJumpListItem_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIJumpListItem_12(ptr, h0))
        }
    var groupName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJumpListItem_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIJumpListItem_14(ptr, h0))
        }
    var logo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIJumpListItem_15(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIJumpListItem_16(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7adb6717u, 0x8b5du, 0x4820u, 0x995b9b418dbe48b0uL)
        fun createWithArguments(arguments: String, displayName: String): windows.ui.startscreen.JumpListItem? = memScoped {
            val h0 = hstringOf(arguments)
            val h1 = hstringOf(displayName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJumpListItemStatics_6(factory("Windows.UI.StartScreen.JumpListItem", guidOf(0xf1bfc4e8u, 0xc7aau, 0x49cbu, 0x8ddeecfccd7ad7e4uL)), h0, h1, out.ptr))
            out.value?.let { windows.ui.startscreen.JumpListItem(it) }
        }
    
        fun createSeparator(): windows.ui.startscreen.JumpListItem? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIJumpListItemStatics_7(factory("Windows.UI.StartScreen.JumpListItem", guidOf(0xf1bfc4e8u, 0xc7aau, 0x49cbu, 0x8ddeecfccd7ad7e4uL)), out.ptr))
            out.value?.let { windows.ui.startscreen.JumpListItem(it) }
        }
    
    }
}

object JumpListItemKind {
    const val Arguments: Int = 0
    const val Separator: Int = 1
}

object JumpListSystemGroupKind {
    const val None: Int = 0
    const val Frequent: Int = 1
    const val Recent: Int = 2
}

private fun abiISecondaryTile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISecondaryTile_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_24(self: COpaquePointer?, a0: UInt): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISecondaryTile_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_26(self: COpaquePointer?, a0: Int): Int = method(self, 26).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISecondaryTile_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_28(self: COpaquePointer?, a0: Long): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiISecondaryTile_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_31(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISecondaryTile_32(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISecondaryTile_33(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiISecondaryTile_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile_35(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISecondaryTile_36(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISecondaryTile_37(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiISecondaryTile_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTile2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISecondaryTileFactory2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5))

private fun abiISecondaryTileFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6))

private fun abiISecondaryTileFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6), address(a7))

private fun abiISecondaryTileFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISecondaryTileStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_SecondaryTile: CValue<GUID> get() = guidOf(0xf72d55b2u, 0xb004u, 0x5e35u, 0xb5c422e87619b30auL)

private fun abiISecondaryTileStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SecondaryTile(ptr: COpaquePointer) : ComVector<windows.ui.startscreen.SecondaryTile?>(ptr) {
    override operator fun get(index: UInt): windows.ui.startscreen.SecondaryTile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23009(ptr, index, out.ptr))
        out.value?.let { windows.ui.startscreen.SecondaryTile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23010(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16f89727u, 0xd811u, 0x5051u, 0x9ab50cb86a0f0ac3uL)
    }
}

private fun abiISecondaryTileStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISecondaryTileStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SecondaryTile(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(tileId: String, displayName: String, arguments: String, square150x150Logo: windows.foundation.Uri?, desiredSize: Int) : this(newSecondaryTile0(tileId, displayName, arguments, square150x150Logo, desiredSize))
    constructor(tileId: String, shortName: String, displayName: String, arguments: String, tileOptions: UInt, logoReference: windows.foundation.Uri?) : this(newSecondaryTile0(tileId, shortName, displayName, arguments, tileOptions, logoReference))
    constructor(tileId: String, shortName: String, displayName: String, arguments: String, tileOptions: UInt, logoReference: windows.foundation.Uri?, wideLogoReference: windows.foundation.Uri?) : this(newSecondaryTile1(tileId, shortName, displayName, arguments, tileOptions, logoReference, wideLogoReference))
    constructor(tileId: String) : this(newSecondaryTile2(tileId))
    constructor() : this(activate("Windows.UI.StartScreen.SecondaryTile"))
    var tileId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTile_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISecondaryTile_6(ptr, h0))
        }
    var arguments: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTile_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISecondaryTile_8(ptr, h0))
        }
    var shortName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTile_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISecondaryTile_10(ptr, h0))
        }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTile_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISecondaryTile_12(ptr, h0))
        }
    var logo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTile_15(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTile_14(ptr, value?.ptr))
        }
    var smallLogo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTile_17(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTile_16(ptr, value?.ptr))
        }
    var wideLogo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTile_19(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTile_18(ptr, value?.ptr))
        }
    var lockScreenBadgeLogo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTile_21(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTile_20(ptr, value?.ptr))
        }
    var lockScreenDisplayBadgeAndTileText: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISecondaryTile_23(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTile_22(ptr, (if (value) 1 else 0).toUByte()))
        }
    var tileOptions: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISecondaryTile_25(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTile_24(ptr, value))
        }
    var foregroundText: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISecondaryTile_27(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTile_26(ptr, value))
        }
    var backgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISecondaryTile_29(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISecondaryTile_28(ptr, byValue(s0, 4L)))
        }
    suspend fun requestCreateAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryTile_30(ptr, out.ptr))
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
    suspend fun requestCreateAsync(invocationPoint: windows.foundation.Point): Boolean {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            invocationPoint.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryTile_31(ptr, byValue(s0, 8L), out.ptr))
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
    suspend fun requestCreateForSelectionAsync(selection: windows.foundation.Rect): Boolean {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            selection.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryTile_32(ptr, byValue(s0, 16L), out.ptr))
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
    suspend fun requestCreateForSelectionAsync(selection: windows.foundation.Rect, preferredPlacement: Int): Boolean {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            selection.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryTile_33(ptr, byValue(s0, 16L), preferredPlacement, out.ptr))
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
    suspend fun requestDeleteAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryTile_34(ptr, out.ptr))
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
    suspend fun requestDeleteAsync(invocationPoint: windows.foundation.Point): Boolean {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            invocationPoint.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryTile_35(ptr, byValue(s0, 8L), out.ptr))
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
    suspend fun requestDeleteForSelectionAsync(selection: windows.foundation.Rect): Boolean {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            selection.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryTile_36(ptr, byValue(s0, 16L), out.ptr))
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
    suspend fun requestDeleteForSelectionAsync(selection: windows.foundation.Rect, preferredPlacement: Int): Boolean {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            selection.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryTile_37(ptr, byValue(s0, 16L), preferredPlacement, out.ptr))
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
    suspend fun updateAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISecondaryTile_38(ptr, out.ptr))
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
    var phoneticName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTile2_7(query(this@SecondaryTile.ptr, guidOf(0xb2f6cc35u, 0x3250u, 0x4990u, 0x923c294ab4b694dduL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISecondaryTile2_6(query(this@SecondaryTile.ptr, guidOf(0xb2f6cc35u, 0x3250u, 0x4990u, 0x923c294ab4b694dduL)), h0))
        }
    val visualElements: windows.ui.startscreen.SecondaryTileVisualElements? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTile2_8(query(this@SecondaryTile.ptr, guidOf(0xb2f6cc35u, 0x3250u, 0x4990u, 0x923c294ab4b694dduL)), out.ptr))
        out.value?.let { windows.ui.startscreen.SecondaryTileVisualElements(it) }
    }
    var roamingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISecondaryTile2_10(query(this@SecondaryTile.ptr, guidOf(0xb2f6cc35u, 0x3250u, 0x4990u, 0x923c294ab4b694dduL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTile2_9(query(this@SecondaryTile.ptr, guidOf(0xb2f6cc35u, 0x3250u, 0x4990u, 0x923c294ab4b694dduL)), (if (value) 1 else 0).toUByte()))
        }
    fun onVisualElementsRequested(handler: (windows.ui.startscreen.SecondaryTile?, windows.ui.startscreen.VisualElementsRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@SecondaryTile.ptr, guidOf(0xb2f6cc35u, 0x3250u, 0x4990u, 0x923c294ab4b694dduL)), 11, 12, delegate2(guidOf(0x2d9f968u, 0xfa76u, 0x5d77u, 0x934b665e7c3be7cfuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.startscreen.SecondaryTile(it) }
            val p1 = lent(a1) { windows.ui.startscreen.VisualElementsRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e9e51e0u, 0x2bb5u, 0x4bc0u, 0xbb8d42b23abcc88duL)
        fun exists(tileId: String): Boolean = memScoped {
            val h0 = hstringOf(tileId)
            val out = alloc<UByteVar>()
            checkHresult(abiISecondaryTileStatics_6(factory("Windows.UI.StartScreen.SecondaryTile", guidOf(0x99908daeu, 0xd051u, 0x4676u, 0x87fe9ec242d83c74uL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        suspend fun findAllAsync(): windows.ui.startscreen.IVectorView_SecondaryTile? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryTileStatics_7(factory("Windows.UI.StartScreen.SecondaryTile", guidOf(0x99908daeu, 0xd051u, 0x4676u, 0x87fe9ec242d83c74uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb9d6d973u, 0xa089u, 0x550au, 0x83b7f659ea0dea04uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.startscreen.IVectorView_SecondaryTile(it) }
                }
            }
        }
    
        suspend fun findAllAsync(applicationId: String): windows.ui.startscreen.IVectorView_SecondaryTile? {
            val operation = memScoped {
                val h0 = hstringOf(applicationId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryTileStatics_8(factory("Windows.UI.StartScreen.SecondaryTile", guidOf(0x99908daeu, 0xd051u, 0x4676u, 0x87fe9ec242d83c74uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb9d6d973u, 0xa089u, 0x550au, 0x83b7f659ea0dea04uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.startscreen.IVectorView_SecondaryTile(it) }
                }
            }
        }
    
        suspend fun findAllForPackageAsync(): windows.ui.startscreen.IVectorView_SecondaryTile? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISecondaryTileStatics_9(factory("Windows.UI.StartScreen.SecondaryTile", guidOf(0x99908daeu, 0xd051u, 0x4676u, 0x87fe9ec242d83c74uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb9d6d973u, 0xa089u, 0x550au, 0x83b7f659ea0dea04uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.startscreen.IVectorView_SecondaryTile(it) }
                }
            }
        }
    
    }
}

private fun newSecondaryTile0(tileId: String, displayName: String, arguments: String, square150x150Logo: windows.foundation.Uri?, desiredSize: Int): COpaquePointer = memScoped {
    val h0 = hstringOf(tileId)
    val h1 = hstringOf(displayName)
    val h2 = hstringOf(arguments)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISecondaryTileFactory2_6(factory("Windows.UI.StartScreen.SecondaryTile", guidOf(0x274b8a3bu, 0x522du, 0x448eu, 0x9eb2d0672ab345c8uL)), h0, h1, h2, square150x150Logo?.ptr, desiredSize, out.ptr))
    out.value!!
}

private fun newSecondaryTile0(tileId: String, shortName: String, displayName: String, arguments: String, tileOptions: UInt, logoReference: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h0 = hstringOf(tileId)
    val h1 = hstringOf(shortName)
    val h2 = hstringOf(displayName)
    val h3 = hstringOf(arguments)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISecondaryTileFactory_6(factory("Windows.UI.StartScreen.SecondaryTile", guidOf(0x57f52ca0u, 0x51bcu, 0x4abfu, 0x8ebf627a0398b05auL)), h0, h1, h2, h3, tileOptions, logoReference?.ptr, out.ptr))
    out.value!!
}

private fun newSecondaryTile1(tileId: String, shortName: String, displayName: String, arguments: String, tileOptions: UInt, logoReference: windows.foundation.Uri?, wideLogoReference: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h0 = hstringOf(tileId)
    val h1 = hstringOf(shortName)
    val h2 = hstringOf(displayName)
    val h3 = hstringOf(arguments)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISecondaryTileFactory_7(factory("Windows.UI.StartScreen.SecondaryTile", guidOf(0x57f52ca0u, 0x51bcu, 0x4abfu, 0x8ebf627a0398b05auL)), h0, h1, h2, h3, tileOptions, logoReference?.ptr, wideLogoReference?.ptr, out.ptr))
    out.value!!
}

private fun newSecondaryTile2(tileId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(tileId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiISecondaryTileFactory_8(factory("Windows.UI.StartScreen.SecondaryTile", guidOf(0x57f52ca0u, 0x51bcu, 0x4abfu, 0x8ebf627a0398b05auL)), h0, out.ptr))
    out.value!!
}

private fun abiISecondaryTileVisualElements_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISecondaryTileVisualElements_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_18(self: COpaquePointer?, a0: Long): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISecondaryTileVisualElements_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_20(self: COpaquePointer?, a0: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISecondaryTileVisualElements_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISecondaryTileVisualElements_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements_24(self: COpaquePointer?, a0: UByte): Int = method(self, 24).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiISecondaryTileVisualElements2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISecondaryTileVisualElements4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SecondaryTileVisualElements(ptr: COpaquePointer) : Inspectable(ptr) {
    var square30x30Logo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTileVisualElements_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements_6(ptr, value?.ptr))
        }
    var square70x70Logo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTileVisualElements_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements_8(ptr, value?.ptr))
        }
    var square150x150Logo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTileVisualElements_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements_10(ptr, value?.ptr))
        }
    var wide310x150Logo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTileVisualElements_13(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements_12(ptr, value?.ptr))
        }
    var square310x310Logo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTileVisualElements_15(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements_14(ptr, value?.ptr))
        }
    var foregroundText: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISecondaryTileVisualElements_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements_16(ptr, value))
        }
    var backgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISecondaryTileVisualElements_19(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISecondaryTileVisualElements_18(ptr, byValue(s0, 4L)))
        }
    var showNameOnSquare150x150Logo: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISecondaryTileVisualElements_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements_20(ptr, (if (value) 1 else 0).toUByte()))
        }
    var showNameOnWide310x150Logo: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISecondaryTileVisualElements_23(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements_22(ptr, (if (value) 1 else 0).toUByte()))
        }
    var showNameOnSquare310x310Logo: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISecondaryTileVisualElements_25(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements_24(ptr, (if (value) 1 else 0).toUByte()))
        }
    var square71x71Logo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTileVisualElements2_7(query(this@SecondaryTileVisualElements.ptr, guidOf(0xfd2e31d0u, 0x57dcu, 0x4794u, 0x8ecf5682f5f3e6efuL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements2_6(query(this@SecondaryTileVisualElements.ptr, guidOf(0xfd2e31d0u, 0x57dcu, 0x4794u, 0x8ecf5682f5f3e6efuL)), value?.ptr))
        }
    var square44x44Logo: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTileVisualElements3_7(query(this@SecondaryTileVisualElements.ptr, guidOf(0x56b55ad6u, 0xd15cu, 0x40f4u, 0x81e757ffd8f8a4e9uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISecondaryTileVisualElements3_6(query(this@SecondaryTileVisualElements.ptr, guidOf(0x56b55ad6u, 0xd15cu, 0x40f4u, 0x81e757ffd8f8a4e9uL)), value?.ptr))
        }
    val mixedRealityModel: windows.ui.startscreen.TileMixedRealityModel? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISecondaryTileVisualElements4_6(query(this@SecondaryTileVisualElements.ptr, guidOf(0x66566117u, 0xb544u, 0x40d2u, 0x8d1274d4ec24d04cuL)), out.ptr))
        out.value?.let { windows.ui.startscreen.TileMixedRealityModel(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d8df333u, 0x815eu, 0x413fu, 0x9f50a81da70a96b2uL)
    }
}

private fun abiIStartScreenManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStartScreenManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStartScreenManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStartScreenManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStartScreenManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStartScreenManager2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStartScreenManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStartScreenManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StartScreenManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStartScreenManager_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun supportsAppListEntry(appListEntry: windows.applicationmodel.core.AppListEntry?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIStartScreenManager_7(ptr, appListEntry?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    suspend fun containsAppListEntryAsync(appListEntry: windows.applicationmodel.core.AppListEntry?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStartScreenManager_8(ptr, appListEntry?.ptr, out.ptr))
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
    suspend fun requestAddAppListEntryAsync(appListEntry: windows.applicationmodel.core.AppListEntry?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStartScreenManager_9(ptr, appListEntry?.ptr, out.ptr))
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
    suspend fun containsSecondaryTileAsync(tileId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(tileId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStartScreenManager2_6(query(this@StartScreenManager.ptr, guidOf(0x8a716b6u, 0x316bu, 0x4ad9u, 0xacb8fe9cf00bd608uL)), h0, out.ptr))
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
    suspend fun tryRemoveSecondaryTileAsync(tileId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(tileId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStartScreenManager2_7(query(this@StartScreenManager.ptr, guidOf(0x8a716b6u, 0x316bu, 0x4ad9u, 0xacb8fe9cf00bd608uL)), h0, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a1dcbcbu, 0x26e9u, 0x4eb4u, 0x8933859eb6ecdb29uL)
        fun getDefault(): windows.ui.startscreen.StartScreenManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStartScreenManagerStatics_6(factory("Windows.UI.StartScreen.StartScreenManager", guidOf(0x7865ef0fu, 0xb585u, 0x464eu, 0x899334e8f8738d48uL)), out.ptr))
            out.value?.let { windows.ui.startscreen.StartScreenManager(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.ui.startscreen.StartScreenManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStartScreenManagerStatics_7(factory("Windows.UI.StartScreen.StartScreenManager", guidOf(0x7865ef0fu, 0xb585u, 0x464eu, 0x899334e8f8738d48uL)), user?.ptr, out.ptr))
            out.value?.let { windows.ui.startscreen.StartScreenManager(it) }
        }
    
    }
}

private fun abiITileMixedRealityModel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileMixedRealityModel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_SpatialBoundingBox: CValue<GUID> get() = guidOf(0xab3274d9u, 0x9b82u, 0x5396u, 0xbb00d70c539796b3uL)

private fun abiIReference_1_6_23118(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_SpatialBoundingBox(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.perception.spatial.SpatialBoundingBox get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIReference_1_6_23118(ptr, out))
        windows.perception.spatial.SpatialBoundingBox.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xab3274d9u, 0x9b82u, 0x5396u, 0xbb00d70c539796b3uL)
    }
}

private fun abiITileMixedRealityModel_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileMixedRealityModel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileMixedRealityModel2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileMixedRealityModel2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class TileMixedRealityModel(ptr: COpaquePointer) : Inspectable(ptr) {
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileMixedRealityModel_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiITileMixedRealityModel_6(ptr, value?.ptr))
        }
    var boundingBox: windows.ui.startscreen.IReference_SpatialBoundingBox?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileMixedRealityModel_9(ptr, out.ptr))
        out.value?.let { windows.ui.startscreen.IReference_SpatialBoundingBox(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xab3274d9u, 0x9b82u, 0x5396u, 0xbb00d70c539796b3uL)) }
            checkHresult(abiITileMixedRealityModel_8(ptr, q0))
        }
    var activationBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITileMixedRealityModel2_7(query(this@TileMixedRealityModel.ptr, guidOf(0x439470b2u, 0xd7c5u, 0x410bu, 0x83199486a27b6c67uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiITileMixedRealityModel2_6(query(this@TileMixedRealityModel.ptr, guidOf(0x439470b2u, 0xd7c5u, 0x410bu, 0x83199486a27b6c67uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0764e5bu, 0x887du, 0x4242u, 0x9a193d0a4ea78031uL)
    }
}

object TileMixedRealityModelActivationBehavior {
    const val Default: Int = 0
    const val None: Int = 1
}

object TileOptions {
    const val None: Int = 0
    const val ShowNameOnLogo: Int = 1
    const val ShowNameOnWideLogo: Int = 2
    const val CopyOnDeployment: Int = 4
}

object TileSize {
    const val Default: Int = 0
    const val Square30x30: Int = 1
    const val Square70x70: Int = 2
    const val Square150x150: Int = 3
    const val Wide310x150: Int = 4
    const val Square310x310: Int = 5
    const val Square71x71: Int = 6
    const val Square44x44: Int = 7
}

private fun abiIVisualElementsRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SecondaryTileVisualElements: CValue<GUID> get() = guidOf(0x1cd2cc9bu, 0xa41cu, 0x5dc7u, 0x9d954cef69a293f4uL)

class IVectorView_SecondaryTileVisualElements(ptr: COpaquePointer) : ComVector<windows.ui.startscreen.SecondaryTileVisualElements?>(ptr) {
    override operator fun get(index: UInt): windows.ui.startscreen.SecondaryTileVisualElements? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23009(ptr, index, out.ptr))
        out.value?.let { windows.ui.startscreen.SecondaryTileVisualElements(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23010(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1cd2cc9bu, 0xa41cu, 0x5dc7u, 0x9d954cef69a293f4uL)
    }
}

private fun abiIVisualElementsRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualElementsRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVisualElementsRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VisualElementsRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val visualElements: windows.ui.startscreen.SecondaryTileVisualElements? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualElementsRequest_6(ptr, out.ptr))
        out.value?.let { windows.ui.startscreen.SecondaryTileVisualElements(it) }
    }
    val alternateVisualElements: windows.ui.startscreen.IVectorView_SecondaryTileVisualElements? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualElementsRequest_7(ptr, out.ptr))
        out.value?.let { windows.ui.startscreen.IVectorView_SecondaryTileVisualElements(it) }
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVisualElementsRequest_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun getDeferral(): windows.ui.startscreen.VisualElementsRequestDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualElementsRequest_9(ptr, out.ptr))
        out.value?.let { windows.ui.startscreen.VisualElementsRequestDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc138333au, 0x9308u, 0x4072u, 0x88ccd068db347c68uL)
    }
}

private fun abiIVisualElementsRequestDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class VisualElementsRequestDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIVisualElementsRequestDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1656eb0u, 0x126u, 0x4357u, 0x8204bd82bb2a046duL)
    }
}

private fun abiIVisualElementsRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VisualElementsRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.ui.startscreen.VisualElementsRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVisualElementsRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.startscreen.VisualElementsRequest(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b6fc982u, 0x3a0du, 0x4eceu, 0xaf96cd17e1b00b2duL)
    }
}

