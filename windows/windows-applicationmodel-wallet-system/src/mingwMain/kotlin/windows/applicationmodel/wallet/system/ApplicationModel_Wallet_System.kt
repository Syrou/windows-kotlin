@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.wallet.system

import kotlinx.cinterop.*
import windows.runtime.*

object WalletItemAppAssociation {
    const val None: Int = 0
    const val AppInstalled: Int = 1
    const val AppNotInstalled: Int = 2
}

val IID_IAsyncOperation_IVectorView_WalletItem: CValue<GUID> get() = guidOf(0x23540dddu, 0x166fu, 0x5b93u, 0x8669e340b5e1820duL)

private fun abiIWalletItemSystemStore_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_4562(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4563(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_WalletItem(ptr: COpaquePointer) : ComVector<windows.applicationmodel.wallet.WalletItem?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.wallet.WalletItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4562(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.wallet.WalletItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4563(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2dc89188u, 0x2b5bu, 0x591au, 0xbb3dd7d57ff7312cuL)
    }
}

private fun abiIWalletItemSystemStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_WalletItem: CValue<GUID> get() = guidOf(0x8e64ddb0u, 0xea5cu, 0x5593u, 0xa1f30b8209df3905uL)

private fun abiIWalletItemSystemStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIWalletItemSystemStore_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIWalletItemSystemStore_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class WalletItemSystemStore(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getItemsAsync(): windows.applicationmodel.wallet.system.IVectorView_WalletItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemSystemStore_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9302d49eu, 0xdda3u, 0x5971u, 0xb48adfdf02c572afuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.wallet.system.IVectorView_WalletItem(it) }
            }
        }
    }
    suspend fun deleteAsync(item: windows.applicationmodel.wallet.WalletItem?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemSystemStore_7(ptr, item?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun importItemAsync(stream: Inspectable?): windows.applicationmodel.wallet.WalletItem? {
        val operation = memScoped {
            val q0 = stream?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemSystemStore_8(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x88b0349fu, 0x503du, 0x5786u, 0xa26755bb37a8a1b1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.wallet.WalletItem(it) }
            }
        }
    }
    fun getAppStatusForItem(item: windows.applicationmodel.wallet.WalletItem?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIWalletItemSystemStore_9(ptr, item?.ptr, out.ptr))
        out.value
    }
    suspend fun launchAppForItemAsync(item: windows.applicationmodel.wallet.WalletItem?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIWalletItemSystemStore_10(ptr, item?.ptr, out.ptr))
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
    fun onItemsChanged(handler: (windows.applicationmodel.wallet.system.WalletItemSystemStore?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@WalletItemSystemStore.ptr, guidOf(0xf98d3a4eu, 0xbe00u, 0x4fddu, 0x97346c113c1ac1cbuL)), 6, 7, delegate2(guidOf(0x3c619943u, 0xa672u, 0x57eeu, 0xad32f6d97a6f4217uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.wallet.system.WalletItemSystemStore(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x522e2bffu, 0x96a2u, 0x4a17u, 0x8d19fe1d9f837561uL)
    }
}

val IID_IAsyncOperation_WalletItemSystemStore: CValue<GUID> get() = guidOf(0x587c5f4fu, 0x7c55u, 0x5f74u, 0xb26af80e3bc6d4f2uL)

private fun abiIWalletManagerSystemStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WalletManagerSystem(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestStoreAsync(): windows.applicationmodel.wallet.system.WalletItemSystemStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWalletManagerSystemStatics_6(factory("Windows.ApplicationModel.Wallet.System.WalletManagerSystem", guidOf(0xbee8eb89u, 0x2634u, 0x4b9au, 0x8b23ee8903c91fe0uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfe76bd86u, 0x3570u, 0x5d56u, 0x932ea6fb8093a557uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.wallet.system.WalletItemSystemStore(it) }
                }
            }
        }
    
    }
}

