@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.store.preview.installcontrol

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppInstallItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppInstallItem_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppInstallItem_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppInstallItem2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AppInstallItem: CValue<GUID> get() = guidOf(0x48d7f874u, 0xa83cu, 0x55dbu, 0xb2e6940be9569869uL)

private fun abiIVectorView_1_6_3900(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3901(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppInstallItem(ptr: COpaquePointer) : ComVector<windows.applicationmodel.store.preview.installcontrol.AppInstallItem?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3900(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3901(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x48d7f874u, 0xa83cu, 0x55dbu, 0xb2e6940be9569869uL)
    }
}

private fun abiIAppInstallItem3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem4_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallItem5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem5_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallItem5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem5_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallItem5_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem5_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallItem5_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem5_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppInstallItem5_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallItem5_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class AppInstallItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val productId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val packageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallItem_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val installType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppInstallItem_8(ptr, out.ptr))
        out.value
    }
    val isUserInitiated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallItem_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getCurrentStatus(): windows.applicationmodel.store.preview.installcontrol.AppInstallStatus? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallItem_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallStatus(it) }
    }
    fun cancel(): Unit = memScoped {
        checkHresult(abiIAppInstallItem_11(ptr))
        Unit
    }
    fun pause(): Unit = memScoped {
        checkHresult(abiIAppInstallItem_12(ptr))
        Unit
    }
    fun restart(): Unit = memScoped {
        checkHresult(abiIAppInstallItem_13(ptr))
        Unit
    }
    fun onCompleted(handler: (windows.applicationmodel.store.preview.installcontrol.AppInstallItem?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x92730467u, 0x501eu, 0x5b05u, 0x8826926f86925b03uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStatusChanged(handler: (windows.applicationmodel.store.preview.installcontrol.AppInstallItem?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x92730467u, 0x501eu, 0x5b05u, 0x8826926f86925b03uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun cancel(correlationVector: String): Unit = memScoped {
        val h0 = hstringOf(correlationVector)
        checkHresult(abiIAppInstallItem2_6(query(this@AppInstallItem.ptr, guidOf(0xd3972af8u, 0x40c0u, 0x4fd7u, 0xaa6c0aa13ca6188cuL)), h0))
        Unit
    }
    fun pause(correlationVector: String): Unit = memScoped {
        val h0 = hstringOf(correlationVector)
        checkHresult(abiIAppInstallItem2_7(query(this@AppInstallItem.ptr, guidOf(0xd3972af8u, 0x40c0u, 0x4fd7u, 0xaa6c0aa13ca6188cuL)), h0))
        Unit
    }
    fun restart(correlationVector: String): Unit = memScoped {
        val h0 = hstringOf(correlationVector)
        checkHresult(abiIAppInstallItem2_8(query(this@AppInstallItem.ptr, guidOf(0xd3972af8u, 0x40c0u, 0x4fd7u, 0xaa6c0aa13ca6188cuL)), h0))
        Unit
    }
    val children: windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallItem3_6(query(this@AppInstallItem.ptr, guidOf(0x6f3dc998u, 0xdd47u, 0x433cu, 0x9234560172d67a45uL)), out.ptr))
        out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
    }
    val itemOperationsMightAffectOtherItems: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallItem3_7(query(this@AppInstallItem.ptr, guidOf(0x6f3dc998u, 0xdd47u, 0x433cu, 0x9234560172d67a45uL)), out.ptr))
        out.value.toInt() != 0
    }
    var launchAfterInstall: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallItem4_6(query(this@AppInstallItem.ptr, guidOf(0xc2d1ce12u, 0x71ffu, 0x4fc8u, 0xb540453d4b37e1d1uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallItem4_7(query(this@AppInstallItem.ptr, guidOf(0xc2d1ce12u, 0x71ffu, 0x4fc8u, 0xb540453d4b37e1d1uL)), (if (value) 1 else 0).toUByte()))
        }
    var pinToDesktopAfterInstall: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallItem5_6(query(this@AppInstallItem.ptr, guidOf(0x5510e7ccu, 0x4076u, 0x4a0bu, 0x9472c21d9d380e55uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallItem5_7(query(this@AppInstallItem.ptr, guidOf(0x5510e7ccu, 0x4076u, 0x4a0bu, 0x9472c21d9d380e55uL)), (if (value) 1 else 0).toUByte()))
        }
    var pinToStartAfterInstall: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallItem5_8(query(this@AppInstallItem.ptr, guidOf(0x5510e7ccu, 0x4076u, 0x4a0bu, 0x9472c21d9d380e55uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallItem5_9(query(this@AppInstallItem.ptr, guidOf(0x5510e7ccu, 0x4076u, 0x4a0bu, 0x9472c21d9d380e55uL)), (if (value) 1 else 0).toUByte()))
        }
    var pinToTaskbarAfterInstall: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallItem5_10(query(this@AppInstallItem.ptr, guidOf(0x5510e7ccu, 0x4076u, 0x4a0bu, 0x9472c21d9d380e55uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallItem5_11(query(this@AppInstallItem.ptr, guidOf(0x5510e7ccu, 0x4076u, 0x4a0bu, 0x9472c21d9d380e55uL)), (if (value) 1 else 0).toUByte()))
        }
    var completedInstallToastNotificationMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppInstallItem5_12(query(this@AppInstallItem.ptr, guidOf(0x5510e7ccu, 0x4076u, 0x4a0bu, 0x9472c21d9d380e55uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallItem5_13(query(this@AppInstallItem.ptr, guidOf(0x5510e7ccu, 0x4076u, 0x4a0bu, 0x9472c21d9d380e55uL)), value))
        }
    var installInProgressToastNotificationMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppInstallItem5_14(query(this@AppInstallItem.ptr, guidOf(0x5510e7ccu, 0x4076u, 0x4a0bu, 0x9472c21d9d380e55uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallItem5_15(query(this@AppInstallItem.ptr, guidOf(0x5510e7ccu, 0x4076u, 0x4a0bu, 0x9472c21d9d380e55uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x49d3dfabu, 0x168au, 0x4cbfu, 0xa93a9e448c82737duL)
    }
}

private fun abiIAppInstallManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallManager_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallManager_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallManager_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppInstallManager_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallManager_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIAppInstallManager_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_AppInstallItem: CValue<GUID> get() = guidOf(0x83b51cbfu, 0x35e0u, 0x59adu, 0xab3effb3f03704f9uL)

private fun abiIAppInstallManager_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte, a3: UByte, a4: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIAppInstallManager_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppInstallManager_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_IVectorView_AppInstallItem: CValue<GUID> get() = guidOf(0x9267e107u, 0x2ac6u, 0x5e0du, 0x86e93154f616c68buL)

private fun abiIAppInstallManager_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallManager_23(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppInstallManager_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppInstallManager2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte, a3: UByte, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5), address(a6), address(a7))

private fun abiIAppInstallManager2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppInstallManager2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAppInstallManager2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppInstallManager2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAppInstallManager2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppInstallManager2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppInstallManager2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppInstallManager3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UByte, a5: UByte, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), a5.toInt(), address(a6), address(a7), address(a8))

private fun abiIAppInstallManager3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UByte, a6: UByte, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), address(a7), address(a8), address(a9))

private fun abiIAppInstallManager3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAppInstallManager3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIAppInstallManager3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppInstallManager3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIAppInstallManager3_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAppInstallManager3_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_GetEntitlementResult: CValue<GUID> get() = guidOf(0x4c24d7eeu, 0x4b92u, 0x5ceau, 0xa4f47a5d6e919062uL)

private fun abiIAppInstallManager4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAppInstallManager4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAppInstallManager4_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAppInstallManager5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallManager6_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAppInstallManager6_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAppInstallManager6_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIAppInstallManager6_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIAppInstallManager6_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIAppInstallManager6_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIAppInstallManager6_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIAppInstallManager6_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIAppInstallManager7_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppInstallManager(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Store.Preview.InstallControl.AppInstallManager"))
    val appInstallItems: windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallManager_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
    }
    fun cancel(productId: String): Unit = memScoped {
        val h0 = hstringOf(productId)
        checkHresult(abiIAppInstallManager_7(ptr, h0))
        Unit
    }
    fun pause(productId: String): Unit = memScoped {
        val h0 = hstringOf(productId)
        checkHresult(abiIAppInstallManager_8(ptr, h0))
        Unit
    }
    fun restart(productId: String): Unit = memScoped {
        val h0 = hstringOf(productId)
        checkHresult(abiIAppInstallManager_9(ptr, h0))
        Unit
    }
    fun onItemCompleted(handler: (windows.applicationmodel.store.preview.installcontrol.AppInstallManager?, windows.applicationmodel.store.preview.installcontrol.AppInstallManagerItemEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xabf1c837u, 0xdacdu, 0x5446u, 0xa0323ee902880244uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.store.preview.installcontrol.AppInstallManager(it) }
            val p1 = lent(a1) { windows.applicationmodel.store.preview.installcontrol.AppInstallManagerItemEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onItemStatusChanged(handler: (windows.applicationmodel.store.preview.installcontrol.AppInstallManager?, windows.applicationmodel.store.preview.installcontrol.AppInstallManagerItemEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xabf1c837u, 0xdacdu, 0x5446u, 0xa0323ee902880244uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.store.preview.installcontrol.AppInstallManager(it) }
            val p1 = lent(a1) { windows.applicationmodel.store.preview.installcontrol.AppInstallManagerItemEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var autoUpdateSetting: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppInstallManager_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallManager_15(ptr, value))
        }
    var acquisitionIdentity: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallManager_16(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppInstallManager_17(ptr, h0))
        }
    suspend fun getIsApplicableAsync(productId: String, skuId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(productId)
            val h1 = hstringOf(skuId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager_18(ptr, h0, h1, out.ptr))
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
    suspend fun startAppInstallAsync(productId: String, skuId: String, repair: Boolean, forceUseOfNonRemovableStorage: Boolean): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(productId)
            val h1 = hstringOf(skuId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager_19(ptr, h0, h1, (if (repair) 1 else 0).toUByte(), (if (forceUseOfNonRemovableStorage) 1 else 0).toUByte(), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa85c1cebu, 0xe8cu, 0x5422u, 0xb2efad48ed338706uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            }
        }
    }
    suspend fun updateAppByPackageFamilyNameAsync(packageFamilyName: String): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(packageFamilyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager_20(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa85c1cebu, 0xe8cu, 0x5422u, 0xb2efad48ed338706uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            }
        }
    }
    suspend fun searchForUpdatesAsync(productId: String, skuId: String): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(productId)
            val h1 = hstringOf(skuId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager_21(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa85c1cebu, 0xe8cu, 0x5422u, 0xb2efad48ed338706uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            }
        }
    }
    suspend fun searchForAllUpdatesAsync(): windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager_22(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf92bfe4eu, 0xcf96u, 0x54cfu, 0xab89388ca004b5a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
            }
        }
    }
    suspend fun isStoreBlockedByPolicyAsync(storeClientName: String, storeClientPublisher: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(storeClientName)
            val h1 = hstringOf(storeClientPublisher)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager_23(ptr, h0, h1, out.ptr))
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
    suspend fun getIsAppAllowedToInstallAsync(productId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(productId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager_24(ptr, h0, out.ptr))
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
    suspend fun startAppInstallAsync(productId: String, skuId: String, repair: Boolean, forceUseOfNonRemovableStorage: Boolean, catalogId: String, bundleId: String, correlationVector: String): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(productId)
            val h1 = hstringOf(skuId)
            val h4 = hstringOf(catalogId)
            val h5 = hstringOf(bundleId)
            val h6 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager2_6(query(this@AppInstallManager.ptr, guidOf(0x16937851u, 0xed37u, 0x480du, 0x831452e27c03f04auL)), h0, h1, (if (repair) 1 else 0).toUByte(), (if (forceUseOfNonRemovableStorage) 1 else 0).toUByte(), h4, h5, h6, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa85c1cebu, 0xe8cu, 0x5422u, 0xb2efad48ed338706uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            }
        }
    }
    suspend fun updateAppByPackageFamilyNameAsync(packageFamilyName: String, correlationVector: String): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(packageFamilyName)
            val h1 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager2_7(query(this@AppInstallManager.ptr, guidOf(0x16937851u, 0xed37u, 0x480du, 0x831452e27c03f04auL)), h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa85c1cebu, 0xe8cu, 0x5422u, 0xb2efad48ed338706uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            }
        }
    }
    suspend fun searchForUpdatesAsync(productId: String, skuId: String, catalogId: String, correlationVector: String): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(productId)
            val h1 = hstringOf(skuId)
            val h2 = hstringOf(catalogId)
            val h3 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager2_8(query(this@AppInstallManager.ptr, guidOf(0x16937851u, 0xed37u, 0x480du, 0x831452e27c03f04auL)), h0, h1, h2, h3, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa85c1cebu, 0xe8cu, 0x5422u, 0xb2efad48ed338706uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            }
        }
    }
    suspend fun searchForAllUpdatesAsync(correlationVector: String): windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager2_9(query(this@AppInstallManager.ptr, guidOf(0x16937851u, 0xed37u, 0x480du, 0x831452e27c03f04auL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf92bfe4eu, 0xcf96u, 0x54cfu, 0xab89388ca004b5a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
            }
        }
    }
    suspend fun getIsAppAllowedToInstallAsync(productId: String, skuId: String, catalogId: String, correlationVector: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(productId)
            val h1 = hstringOf(skuId)
            val h2 = hstringOf(catalogId)
            val h3 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager2_10(query(this@AppInstallManager.ptr, guidOf(0x16937851u, 0xed37u, 0x480du, 0x831452e27c03f04auL)), h0, h1, h2, h3, out.ptr))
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
    fun cancel(productId: String, correlationVector: String): Unit = memScoped {
        val h0 = hstringOf(productId)
        val h1 = hstringOf(correlationVector)
        checkHresult(abiIAppInstallManager2_11(query(this@AppInstallManager.ptr, guidOf(0x16937851u, 0xed37u, 0x480du, 0x831452e27c03f04auL)), h0, h1))
        Unit
    }
    fun pause(productId: String, correlationVector: String): Unit = memScoped {
        val h0 = hstringOf(productId)
        val h1 = hstringOf(correlationVector)
        checkHresult(abiIAppInstallManager2_12(query(this@AppInstallManager.ptr, guidOf(0x16937851u, 0xed37u, 0x480du, 0x831452e27c03f04auL)), h0, h1))
        Unit
    }
    fun restart(productId: String, correlationVector: String): Unit = memScoped {
        val h0 = hstringOf(productId)
        val h1 = hstringOf(correlationVector)
        checkHresult(abiIAppInstallManager2_13(query(this@AppInstallManager.ptr, guidOf(0x16937851u, 0xed37u, 0x480du, 0x831452e27c03f04auL)), h0, h1))
        Unit
    }
    suspend fun startProductInstallAsync(productId: String, catalogId: String, flightId: String, clientId: String, repair: Boolean, forceUseOfNonRemovableStorage: Boolean, correlationVector: String, targetVolume: windows.management.deployment.PackageVolume?): windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(productId)
            val h1 = hstringOf(catalogId)
            val h2 = hstringOf(flightId)
            val h3 = hstringOf(clientId)
            val h6 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager3_6(query(this@AppInstallManager.ptr, guidOf(0x95b24b17u, 0xe96au, 0x4d0eu, 0x84e1c8cb417a0178uL)), h0, h1, h2, h3, (if (repair) 1 else 0).toUByte(), (if (forceUseOfNonRemovableStorage) 1 else 0).toUByte(), h6, targetVolume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf92bfe4eu, 0xcf96u, 0x54cfu, 0xab89388ca004b5a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
            }
        }
    }
    suspend fun startProductInstallForUserAsync(user: windows.system.User?, productId: String, catalogId: String, flightId: String, clientId: String, repair: Boolean, forceUseOfNonRemovableStorage: Boolean, correlationVector: String, targetVolume: windows.management.deployment.PackageVolume?): windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? {
        val operation = memScoped {
            val h1 = hstringOf(productId)
            val h2 = hstringOf(catalogId)
            val h3 = hstringOf(flightId)
            val h4 = hstringOf(clientId)
            val h7 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager3_7(query(this@AppInstallManager.ptr, guidOf(0x95b24b17u, 0xe96au, 0x4d0eu, 0x84e1c8cb417a0178uL)), user?.ptr, h1, h2, h3, h4, (if (repair) 1 else 0).toUByte(), (if (forceUseOfNonRemovableStorage) 1 else 0).toUByte(), h7, targetVolume?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf92bfe4eu, 0xcf96u, 0x54cfu, 0xab89388ca004b5a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
            }
        }
    }
    suspend fun updateAppByPackageFamilyNameForUserAsync(user: windows.system.User?, packageFamilyName: String, correlationVector: String): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? {
        val operation = memScoped {
            val h1 = hstringOf(packageFamilyName)
            val h2 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager3_8(query(this@AppInstallManager.ptr, guidOf(0x95b24b17u, 0xe96au, 0x4d0eu, 0x84e1c8cb417a0178uL)), user?.ptr, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa85c1cebu, 0xe8cu, 0x5422u, 0xb2efad48ed338706uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            }
        }
    }
    suspend fun searchForUpdatesForUserAsync(user: windows.system.User?, productId: String, skuId: String, catalogId: String, correlationVector: String): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? {
        val operation = memScoped {
            val h1 = hstringOf(productId)
            val h2 = hstringOf(skuId)
            val h3 = hstringOf(catalogId)
            val h4 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager3_9(query(this@AppInstallManager.ptr, guidOf(0x95b24b17u, 0xe96au, 0x4d0eu, 0x84e1c8cb417a0178uL)), user?.ptr, h1, h2, h3, h4, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa85c1cebu, 0xe8cu, 0x5422u, 0xb2efad48ed338706uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            }
        }
    }
    suspend fun searchForAllUpdatesForUserAsync(user: windows.system.User?, correlationVector: String): windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? {
        val operation = memScoped {
            val h1 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager3_10(query(this@AppInstallManager.ptr, guidOf(0x95b24b17u, 0xe96au, 0x4d0eu, 0x84e1c8cb417a0178uL)), user?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf92bfe4eu, 0xcf96u, 0x54cfu, 0xab89388ca004b5a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
            }
        }
    }
    suspend fun getIsAppAllowedToInstallForUserAsync(user: windows.system.User?, productId: String, skuId: String, catalogId: String, correlationVector: String): Boolean {
        val operation = memScoped {
            val h1 = hstringOf(productId)
            val h2 = hstringOf(skuId)
            val h3 = hstringOf(catalogId)
            val h4 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager3_11(query(this@AppInstallManager.ptr, guidOf(0x95b24b17u, 0xe96au, 0x4d0eu, 0x84e1c8cb417a0178uL)), user?.ptr, h1, h2, h3, h4, out.ptr))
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
    suspend fun getIsApplicableForUserAsync(user: windows.system.User?, productId: String, skuId: String): Boolean {
        val operation = memScoped {
            val h1 = hstringOf(productId)
            val h2 = hstringOf(skuId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager3_12(query(this@AppInstallManager.ptr, guidOf(0x95b24b17u, 0xe96au, 0x4d0eu, 0x84e1c8cb417a0178uL)), user?.ptr, h1, h2, out.ptr))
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
    fun moveToFrontOfDownloadQueue(productId: String, correlationVector: String): Unit = memScoped {
        val h0 = hstringOf(productId)
        val h1 = hstringOf(correlationVector)
        checkHresult(abiIAppInstallManager3_13(query(this@AppInstallManager.ptr, guidOf(0x95b24b17u, 0xe96au, 0x4d0eu, 0x84e1c8cb417a0178uL)), h0, h1))
        Unit
    }
    suspend fun getFreeUserEntitlementAsync(storeId: String, campaignId: String, correlationVector: String): windows.applicationmodel.store.preview.installcontrol.GetEntitlementResult? {
        val operation = memScoped {
            val h0 = hstringOf(storeId)
            val h1 = hstringOf(campaignId)
            val h2 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager4_6(query(this@AppInstallManager.ptr, guidOf(0x260a2a16u, 0x5a9eu, 0x4ebdu, 0xb944f2ba75c31159uL)), h0, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x62559e90u, 0x1c0au, 0x5708u, 0x923003a658652db3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.GetEntitlementResult(it) }
            }
        }
    }
    suspend fun getFreeUserEntitlementForUserAsync(user: windows.system.User?, storeId: String, campaignId: String, correlationVector: String): windows.applicationmodel.store.preview.installcontrol.GetEntitlementResult? {
        val operation = memScoped {
            val h1 = hstringOf(storeId)
            val h2 = hstringOf(campaignId)
            val h3 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager4_7(query(this@AppInstallManager.ptr, guidOf(0x260a2a16u, 0x5a9eu, 0x4ebdu, 0xb944f2ba75c31159uL)), user?.ptr, h1, h2, h3, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x62559e90u, 0x1c0au, 0x5708u, 0x923003a658652db3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.GetEntitlementResult(it) }
            }
        }
    }
    suspend fun getFreeDeviceEntitlementAsync(storeId: String, campaignId: String, correlationVector: String): windows.applicationmodel.store.preview.installcontrol.GetEntitlementResult? {
        val operation = memScoped {
            val h0 = hstringOf(storeId)
            val h1 = hstringOf(campaignId)
            val h2 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager4_8(query(this@AppInstallManager.ptr, guidOf(0x260a2a16u, 0x5a9eu, 0x4ebdu, 0xb944f2ba75c31159uL)), h0, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x62559e90u, 0x1c0au, 0x5708u, 0x923003a658652db3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.GetEntitlementResult(it) }
            }
        }
    }
    val appInstallItemsWithGroupSupport: windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallManager5_6(query(this@AppInstallManager.ptr, guidOf(0x3cd7be4cu, 0x1be9u, 0x4f7fu, 0xb675aa1d64a529b2uL)), out.ptr))
        out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
    }
    suspend fun searchForAllUpdatesAsync(correlationVector: String, clientId: String, updateOptions: windows.applicationmodel.store.preview.installcontrol.AppUpdateOptions?): windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(correlationVector)
            val h1 = hstringOf(clientId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager6_6(query(this@AppInstallManager.ptr, guidOf(0xc9e7d408u, 0xf27au, 0x4471u, 0xb2f4e76efcbebccauL)), h0, h1, updateOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf92bfe4eu, 0xcf96u, 0x54cfu, 0xab89388ca004b5a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
            }
        }
    }
    suspend fun searchForAllUpdatesForUserAsync(user: windows.system.User?, correlationVector: String, clientId: String, updateOptions: windows.applicationmodel.store.preview.installcontrol.AppUpdateOptions?): windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? {
        val operation = memScoped {
            val h1 = hstringOf(correlationVector)
            val h2 = hstringOf(clientId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager6_7(query(this@AppInstallManager.ptr, guidOf(0xc9e7d408u, 0xf27au, 0x4471u, 0xb2f4e76efcbebccauL)), user?.ptr, h1, h2, updateOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf92bfe4eu, 0xcf96u, 0x54cfu, 0xab89388ca004b5a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
            }
        }
    }
    suspend fun searchForUpdatesAsync(productId: String, skuId: String, correlationVector: String, clientId: String, updateOptions: windows.applicationmodel.store.preview.installcontrol.AppUpdateOptions?): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(productId)
            val h1 = hstringOf(skuId)
            val h2 = hstringOf(correlationVector)
            val h3 = hstringOf(clientId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager6_8(query(this@AppInstallManager.ptr, guidOf(0xc9e7d408u, 0xf27au, 0x4471u, 0xb2f4e76efcbebccauL)), h0, h1, h2, h3, updateOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa85c1cebu, 0xe8cu, 0x5422u, 0xb2efad48ed338706uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            }
        }
    }
    suspend fun searchForUpdatesForUserAsync(user: windows.system.User?, productId: String, skuId: String, correlationVector: String, clientId: String, updateOptions: windows.applicationmodel.store.preview.installcontrol.AppUpdateOptions?): windows.applicationmodel.store.preview.installcontrol.AppInstallItem? {
        val operation = memScoped {
            val h1 = hstringOf(productId)
            val h2 = hstringOf(skuId)
            val h3 = hstringOf(correlationVector)
            val h4 = hstringOf(clientId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager6_9(query(this@AppInstallManager.ptr, guidOf(0xc9e7d408u, 0xf27au, 0x4471u, 0xb2f4e76efcbebccauL)), user?.ptr, h1, h2, h3, h4, updateOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa85c1cebu, 0xe8cu, 0x5422u, 0xb2efad48ed338706uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
            }
        }
    }
    suspend fun startProductInstallAsync(productId: String, flightId: String, clientId: String, correlationVector: String, installOptions: windows.applicationmodel.store.preview.installcontrol.AppInstallOptions?): windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? {
        val operation = memScoped {
            val h0 = hstringOf(productId)
            val h1 = hstringOf(flightId)
            val h2 = hstringOf(clientId)
            val h3 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager6_10(query(this@AppInstallManager.ptr, guidOf(0xc9e7d408u, 0xf27au, 0x4471u, 0xb2f4e76efcbebccauL)), h0, h1, h2, h3, installOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf92bfe4eu, 0xcf96u, 0x54cfu, 0xab89388ca004b5a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
            }
        }
    }
    suspend fun startProductInstallForUserAsync(user: windows.system.User?, productId: String, flightId: String, clientId: String, correlationVector: String, installOptions: windows.applicationmodel.store.preview.installcontrol.AppInstallOptions?): windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem? {
        val operation = memScoped {
            val h1 = hstringOf(productId)
            val h2 = hstringOf(flightId)
            val h3 = hstringOf(clientId)
            val h4 = hstringOf(correlationVector)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager6_11(query(this@AppInstallManager.ptr, guidOf(0xc9e7d408u, 0xf27au, 0x4471u, 0xb2f4e76efcbebccauL)), user?.ptr, h1, h2, h3, h4, installOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf92bfe4eu, 0xcf96u, 0x54cfu, 0xab89388ca004b5a9uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.store.preview.installcontrol.IVectorView_AppInstallItem(it) }
            }
        }
    }
    suspend fun getIsPackageIdentityAllowedToInstallAsync(correlationVector: String, packageIdentityName: String, publisherCertificateName: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(correlationVector)
            val h1 = hstringOf(packageIdentityName)
            val h2 = hstringOf(publisherCertificateName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager6_12(query(this@AppInstallManager.ptr, guidOf(0xc9e7d408u, 0xf27au, 0x4471u, 0xb2f4e76efcbebccauL)), h0, h1, h2, out.ptr))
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
    suspend fun getIsPackageIdentityAllowedToInstallForUserAsync(user: windows.system.User?, correlationVector: String, packageIdentityName: String, publisherCertificateName: String): Boolean {
        val operation = memScoped {
            val h1 = hstringOf(correlationVector)
            val h2 = hstringOf(packageIdentityName)
            val h3 = hstringOf(publisherCertificateName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppInstallManager6_13(query(this@AppInstallManager.ptr, guidOf(0xc9e7d408u, 0xf27au, 0x4471u, 0xb2f4e76efcbebccauL)), user?.ptr, h1, h2, h3, out.ptr))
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
    val canInstallForAllUsers: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallManager7_6(query(this@AppInstallManager.ptr, guidOf(0xa5ee7b30u, 0xd5e4u, 0x49a3u, 0x98533db03203321duL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9353e170u, 0x8441u, 0x4b45u, 0xbd727c2fa925beeeuL)
    }
}

private fun abiIAppInstallManagerItemEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppInstallManagerItemEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val item: windows.applicationmodel.store.preview.installcontrol.AppInstallItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallManagerItemEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.store.preview.installcontrol.AppInstallItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc505743u, 0x4674u, 0x4dd1u, 0x957ec25682086a14uL)
    }
}

private fun abiIAppInstallOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallOptions2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions2_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallOptions2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions2_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallOptions2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions2_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppInstallOptions2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions2_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppInstallOptions2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions2_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallOptions2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions2_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppInstallOptions2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallOptions2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppInstallOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Store.Preview.InstallControl.AppInstallOptions"))
    var catalogId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppInstallOptions_7(ptr, h0))
        }
    var forceUseOfNonRemovableStorage: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allowForcedAppRestart: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallOptions_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var repair: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallOptions_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var targetVolume: windows.management.deployment.PackageVolume?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallOptions_14(ptr, out.ptr))
        out.value?.let { windows.management.deployment.PackageVolume(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions_15(ptr, value?.ptr))
        }
    var launchAfterInstall: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallOptions_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var pinToDesktopAfterInstall: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallOptions2_6(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions2_7(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), (if (value) 1 else 0).toUByte()))
        }
    var pinToStartAfterInstall: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallOptions2_8(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions2_9(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), (if (value) 1 else 0).toUByte()))
        }
    var pinToTaskbarAfterInstall: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallOptions2_10(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions2_11(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), (if (value) 1 else 0).toUByte()))
        }
    var completedInstallToastNotificationMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppInstallOptions2_12(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions2_13(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), value))
        }
    var installInProgressToastNotificationMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppInstallOptions2_14(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions2_15(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), value))
        }
    var installForAllUsers: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallOptions2_16(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions2_17(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), (if (value) 1 else 0).toUByte()))
        }
    var stageButDoNotInstall: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallOptions2_18(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppInstallOptions2_19(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), (if (value) 1 else 0).toUByte()))
        }
    var campaignId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallOptions2_20(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppInstallOptions2_21(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), h0))
        }
    var extendedCampaignId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallOptions2_22(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppInstallOptions2_23(query(this@AppInstallOptions.ptr, guidOf(0x8a04c0d7u, 0xc94bu, 0x425eu, 0x95b4bf27faeaee89uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9808300u, 0x1cb8u, 0x4eb6u, 0x8c9f6a30c64a5b51uL)
    }
}

object AppInstallState {
    const val Pending: Int = 0
    const val Starting: Int = 1
    const val AcquiringLicense: Int = 2
    const val Downloading: Int = 3
    const val RestoringData: Int = 4
    const val Installing: Int = 5
    const val Completed: Int = 6
    const val Canceled: Int = 7
    const val Paused: Int = 8
    const val Error: Int = 9
    const val PausedLowBattery: Int = 10
    const val PausedWiFiRecommended: Int = 11
    const val PausedWiFiRequired: Int = 12
    const val ReadyToDownload: Int = 13
}

private fun abiIAppInstallStatus_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallStatus_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallStatus_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallStatus_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallStatus2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallStatus2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppInstallStatus3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppInstallStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    val installState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppInstallStatus_6(ptr, out.ptr))
        out.value
    }
    val downloadSizeInBytes: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppInstallStatus_7(ptr, out.ptr))
        out.value
    }
    val bytesDownloaded: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppInstallStatus_8(ptr, out.ptr))
        out.value
    }
    val percentComplete: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIAppInstallStatus_9(ptr, out.ptr))
        out.value
    }
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppInstallStatus_10(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppInstallStatus2_6(query(this@AppInstallStatus.ptr, guidOf(0x96e7818au, 0x5e92u, 0x4aa9u, 0x8edc58fed4b87e00uL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val readyForLaunch: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallStatus2_7(query(this@AppInstallStatus.ptr, guidOf(0x96e7818au, 0x5e92u, 0x4aa9u, 0x8edc58fed4b87e00uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isStaged: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppInstallStatus3_6(query(this@AppInstallStatus.ptr, guidOf(0xcb880c56u, 0x837bu, 0x4b4cu, 0x9ebb6d44a0a96307uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x936dccfau, 0x2450u, 0x4126u, 0x88b16127a644dd5cuL)
    }
}

object AppInstallType {
    const val Install: Int = 0
    const val Update: Int = 1
    const val Repair: Int = 2
}

object AppInstallationToastNotificationMode {
    const val Default: Int = 0
    const val Toast: Int = 1
    const val ToastWithoutPopup: Int = 2
    const val NoToast: Int = 3
}

private fun abiIAppUpdateOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUpdateOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUpdateOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUpdateOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppUpdateOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUpdateOptions2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class AppUpdateOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Store.Preview.InstallControl.AppUpdateOptions"))
    var catalogId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppUpdateOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppUpdateOptions_7(ptr, h0))
        }
    var allowForcedAppRestart: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppUpdateOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppUpdateOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var automaticallyDownloadAndInstallUpdateIfFound: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppUpdateOptions2_6(query(this@AppUpdateOptions.ptr, guidOf(0xf4646e08u, 0xed26u, 0x4bf9u, 0x967948f628e53df8uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppUpdateOptions2_7(query(this@AppUpdateOptions.ptr, guidOf(0xf4646e08u, 0xed26u, 0x4bf9u, 0x967948f628e53df8uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x26f0b02fu, 0xc2f3u, 0x4aeau, 0xaf8c6308dd9db85fuL)
    }
}

object AutoUpdateSetting {
    const val Disabled: Int = 0
    const val Enabled: Int = 1
    const val DisabledByPolicy: Int = 2
    const val EnabledByPolicy: Int = 3
}

private fun abiIGetEntitlementResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGetEntitlementResult2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGetEntitlementResult2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGetEntitlementResult2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGetEntitlementResult2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GetEntitlementResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGetEntitlementResult_6(ptr, out.ptr))
        out.value
    }
    val isAlreadyOwned: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIGetEntitlementResult2_6(query(this@GetEntitlementResult.ptr, guidOf(0xe3906641u, 0xa981u, 0x4302u, 0x8c68ff836666bb3buL)), out.ptr))
        out.value.toInt() != 0
    }
    val orderId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGetEntitlementResult2_7(query(this@GetEntitlementResult.ptr, guidOf(0xe3906641u, 0xa981u, 0x4302u, 0x8c68ff836666bb3buL)), out.ptr))
        takeHstring(out.value)
    }
    val skuId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGetEntitlementResult2_8(query(this@GetEntitlementResult.ptr, guidOf(0xe3906641u, 0xa981u, 0x4302u, 0x8c68ff836666bb3buL)), out.ptr))
        takeHstring(out.value)
    }
    val availabilityId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGetEntitlementResult2_9(query(this@GetEntitlementResult.ptr, guidOf(0xe3906641u, 0xa981u, 0x4302u, 0x8c68ff836666bb3buL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74fc843fu, 0x1a9eu, 0x4609u, 0x8e4d819086d08a3duL)
    }
}

object GetEntitlementStatus {
    const val Succeeded: Int = 0
    const val NoStoreAccount: Int = 1
    const val NetworkError: Int = 2
    const val ServerError: Int = 3
}

