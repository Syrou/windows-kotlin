@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.store

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiICurrentApp2Statics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICurrentApp2Statics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICurrentApp_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentApp_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentApp_9(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICurrentApp_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

val IID_IAsyncOperation_ListingInformation: CValue<GUID> get() = guidOf(0x161600f7u, 0x6d4fu, 0x500du, 0x93a809ad6b5ac4abuL)

private fun abiICurrentApp_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentApp_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentApp_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICurrentAppWithCampaignId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_3738(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_3739(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_3740(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_3738(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3739(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3740(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_3741(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.store.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3741(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.store.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiICurrentAppStaticsWithFiltering_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICurrentAppStaticsWithFiltering_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICurrentAppStaticsWithFiltering_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_PurchaseResults: CValue<GUID> get() = guidOf(0x241f6b10u, 0x6af6u, 0x5164u, 0x85ebbae6bdae0be8uL)

private fun abiICurrentAppWithConsumables_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICurrentAppWithConsumables_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_IVectorView_UnfulfilledConsumable: CValue<GUID> get() = guidOf(0xf1cd679au, 0x3a8fu, 0x5e1bu, 0x82f1f2fd0916ca3fuL)

private fun abiICurrentAppWithConsumables_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_3748(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3749(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UnfulfilledConsumable(ptr: COpaquePointer) : ComVector<windows.applicationmodel.store.UnfulfilledConsumable?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.store.UnfulfilledConsumable? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3748(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.store.UnfulfilledConsumable(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3749(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0ae5962u, 0xe039u, 0x5105u, 0xbcc59b552f13b102uL)
    }
}

class CurrentApp(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun getCustomerPurchaseIdAsync(serviceTicket: String, publisherUserId: String): String {
            val operation = memScoped {
                val h0 = hstringOf(serviceTicket)
                val h1 = hstringOf(publisherUserId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentApp2Statics_6(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xdf4e6e2du, 0x3171u, 0x4ad3u, 0x86142c61244373cbuL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun getCustomerCollectionsIdAsync(serviceTicket: String, publisherUserId: String): String {
            val operation = memScoped {
                val h0 = hstringOf(serviceTicket)
                val h1 = hstringOf(publisherUserId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentApp2Statics_7(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xdf4e6e2du, 0x3171u, 0x4ad3u, 0x86142c61244373cbuL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        val licenseInformation: windows.applicationmodel.store.LicenseInformation? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrentApp_6(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xd52dc065u, 0xda3fu, 0x4685u, 0x995e9b482eb5e603uL)), out.ptr))
            out.value?.let { windows.applicationmodel.store.LicenseInformation(it) }
        }
    
        val linkUri: windows.foundation.Uri? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrentApp_7(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xd52dc065u, 0xda3fu, 0x4685u, 0x995e9b482eb5e603uL)), out.ptr))
            out.value?.let { windows.foundation.Uri(it) }
        }
    
        suspend fun requestAppPurchaseAsync(includeReceipt: Boolean): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentApp_9(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xd52dc065u, 0xda3fu, 0x4685u, 0x995e9b482eb5e603uL)), (if (includeReceipt) 1 else 0).toUByte(), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun requestProductPurchaseAsync(productId: String, includeReceipt: Boolean): String {
            val operation = memScoped {
                val h0 = hstringOf(productId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentApp_10(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xd52dc065u, 0xda3fu, 0x4685u, 0x995e9b482eb5e603uL)), h0, (if (includeReceipt) 1 else 0).toUByte(), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun loadListingInformationAsync(): windows.applicationmodel.store.ListingInformation? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentApp_11(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xd52dc065u, 0xda3fu, 0x4685u, 0x995e9b482eb5e603uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfdf83922u, 0x762eu, 0x57dcu, 0xb721c72ee568fd96uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.ListingInformation(it) }
                }
            }
        }
    
        suspend fun getAppReceiptAsync(): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentApp_12(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xd52dc065u, 0xda3fu, 0x4685u, 0x995e9b482eb5e603uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun getProductReceiptAsync(productId: String): String {
            val operation = memScoped {
                val h0 = hstringOf(productId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentApp_13(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xd52dc065u, 0xda3fu, 0x4685u, 0x995e9b482eb5e603uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun getAppPurchaseCampaignIdAsync(): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppWithCampaignId_6(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0x312f4cd0u, 0x36c1u, 0x44a6u, 0xb32b432d608e4dd6uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun loadListingInformationByProductIdsAsync(productIds: Inspectable?): windows.applicationmodel.store.ListingInformation? {
            val operation = memScoped {
                val q0 = productIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppStaticsWithFiltering_6(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xd36d6542u, 0x9085u, 0x438eu, 0x97baa25c976be2fduL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfdf83922u, 0x762eu, 0x57dcu, 0xb721c72ee568fd96uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.ListingInformation(it) }
                }
            }
        }
    
        suspend fun loadListingInformationByKeywordsAsync(keywords: Inspectable?): windows.applicationmodel.store.ListingInformation? {
            val operation = memScoped {
                val q0 = keywords?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppStaticsWithFiltering_7(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xd36d6542u, 0x9085u, 0x438eu, 0x97baa25c976be2fduL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfdf83922u, 0x762eu, 0x57dcu, 0xb721c72ee568fd96uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.ListingInformation(it) }
                }
            }
        }
    
        fun reportProductFulfillment(productId: String): Unit = memScoped {
            val h0 = hstringOf(productId)
            checkHresult(abiICurrentAppStaticsWithFiltering_8(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0xd36d6542u, 0x9085u, 0x438eu, 0x97baa25c976be2fduL)), h0))
            Unit
        }
    
        suspend fun requestProductPurchaseAsync(productId: String): windows.applicationmodel.store.PurchaseResults? {
            val operation = memScoped {
                val h0 = hstringOf(productId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppWithConsumables_7(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0x844e0071u, 0x9e4fu, 0x4f79u, 0x995a5f91172e6cefuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x24b6922au, 0xfdb1u, 0x5003u, 0xae89c8bf16ca0143uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.PurchaseResults(it) }
                }
            }
        }
    
        suspend fun requestProductPurchaseAsync(productId: String, offerId: String, displayProperties: windows.applicationmodel.store.ProductPurchaseDisplayProperties?): windows.applicationmodel.store.PurchaseResults? {
            val operation = memScoped {
                val h0 = hstringOf(productId)
                val h1 = hstringOf(offerId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppWithConsumables_8(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0x844e0071u, 0x9e4fu, 0x4f79u, 0x995a5f91172e6cefuL)), h0, h1, displayProperties?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x24b6922au, 0xfdb1u, 0x5003u, 0xae89c8bf16ca0143uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.PurchaseResults(it) }
                }
            }
        }
    
        suspend fun getUnfulfilledConsumablesAsync(): windows.applicationmodel.store.IVectorView_UnfulfilledConsumable? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppWithConsumables_9(factory("Windows.ApplicationModel.Store.CurrentApp", guidOf(0x844e0071u, 0x9e4fu, 0x4f79u, 0x995a5f91172e6cefuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x451fe11u, 0x6b50u, 0x54c1u, 0xb765d946b1d5c88buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.IVectorView_UnfulfilledConsumable(it) }
                }
            }
        }
    
    }
}

private fun abiICurrentAppSimulator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentAppSimulator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentAppSimulator_9(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICurrentAppSimulator_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICurrentAppSimulator_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentAppSimulator_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentAppSimulator_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICurrentAppSimulator_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICurrentAppSimulatorWithCampaignId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICurrentAppSimulatorStaticsWithFiltering_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICurrentAppSimulatorStaticsWithFiltering_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICurrentAppSimulatorWithConsumables_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICurrentAppSimulatorWithConsumables_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiICurrentAppSimulatorWithConsumables_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CurrentAppSimulator(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val licenseInformation: windows.applicationmodel.store.LicenseInformation? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrentAppSimulator_6(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0xf17f9db1u, 0x74cdu, 0x4787u, 0x978719866e9a5559uL)), out.ptr))
            out.value?.let { windows.applicationmodel.store.LicenseInformation(it) }
        }
    
        val linkUri: windows.foundation.Uri? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICurrentAppSimulator_7(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0xf17f9db1u, 0x74cdu, 0x4787u, 0x978719866e9a5559uL)), out.ptr))
            out.value?.let { windows.foundation.Uri(it) }
        }
    
        suspend fun requestAppPurchaseAsync(includeReceipt: Boolean): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulator_9(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0xf17f9db1u, 0x74cdu, 0x4787u, 0x978719866e9a5559uL)), (if (includeReceipt) 1 else 0).toUByte(), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun requestProductPurchaseAsync(productId: String, includeReceipt: Boolean): String {
            val operation = memScoped {
                val h0 = hstringOf(productId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulator_10(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0xf17f9db1u, 0x74cdu, 0x4787u, 0x978719866e9a5559uL)), h0, (if (includeReceipt) 1 else 0).toUByte(), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun loadListingInformationAsync(): windows.applicationmodel.store.ListingInformation? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulator_11(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0xf17f9db1u, 0x74cdu, 0x4787u, 0x978719866e9a5559uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfdf83922u, 0x762eu, 0x57dcu, 0xb721c72ee568fd96uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.ListingInformation(it) }
                }
            }
        }
    
        suspend fun getAppReceiptAsync(): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulator_12(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0xf17f9db1u, 0x74cdu, 0x4787u, 0x978719866e9a5559uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun getProductReceiptAsync(productId: String): String {
            val operation = memScoped {
                val h0 = hstringOf(productId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulator_13(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0xf17f9db1u, 0x74cdu, 0x4787u, 0x978719866e9a5559uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun reloadSimulatorAsync(simulatorSettingsFile: windows.storage.StorageFile?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulator_14(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0xf17f9db1u, 0x74cdu, 0x4787u, 0x978719866e9a5559uL)), simulatorSettingsFile?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun getAppPurchaseCampaignIdAsync(): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulatorWithCampaignId_6(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0x84678a43u, 0xdf00u, 0x4672u, 0xa43fb25b1441cfcfuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb79a741fu, 0x7fb5u, 0x50aeu, 0x9e99911201ec3d41uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    takeHstring(out.value)
                }
            }
        }
    
        suspend fun loadListingInformationByProductIdsAsync(productIds: Inspectable?): windows.applicationmodel.store.ListingInformation? {
            val operation = memScoped {
                val q0 = productIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulatorStaticsWithFiltering_6(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0x617e70e2u, 0xf86fu, 0x4b54u, 0x9666dde285092c68uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfdf83922u, 0x762eu, 0x57dcu, 0xb721c72ee568fd96uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.ListingInformation(it) }
                }
            }
        }
    
        suspend fun loadListingInformationByKeywordsAsync(keywords: Inspectable?): windows.applicationmodel.store.ListingInformation? {
            val operation = memScoped {
                val q0 = keywords?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulatorStaticsWithFiltering_7(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0x617e70e2u, 0xf86fu, 0x4b54u, 0x9666dde285092c68uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xfdf83922u, 0x762eu, 0x57dcu, 0xb721c72ee568fd96uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.ListingInformation(it) }
                }
            }
        }
    
        suspend fun requestProductPurchaseAsync(productId: String): windows.applicationmodel.store.PurchaseResults? {
            val operation = memScoped {
                val h0 = hstringOf(productId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulatorWithConsumables_7(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0x4e51f0abu, 0x20e7u, 0x4412u, 0x9b8559bb78388667uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x24b6922au, 0xfdb1u, 0x5003u, 0xae89c8bf16ca0143uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.PurchaseResults(it) }
                }
            }
        }
    
        suspend fun requestProductPurchaseAsync(productId: String, offerId: String, displayProperties: windows.applicationmodel.store.ProductPurchaseDisplayProperties?): windows.applicationmodel.store.PurchaseResults? {
            val operation = memScoped {
                val h0 = hstringOf(productId)
                val h1 = hstringOf(offerId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulatorWithConsumables_8(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0x4e51f0abu, 0x20e7u, 0x4412u, 0x9b8559bb78388667uL)), h0, h1, displayProperties?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x24b6922au, 0xfdb1u, 0x5003u, 0xae89c8bf16ca0143uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.PurchaseResults(it) }
                }
            }
        }
    
        suspend fun getUnfulfilledConsumablesAsync(): windows.applicationmodel.store.IVectorView_UnfulfilledConsumable? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICurrentAppSimulatorWithConsumables_9(factory("Windows.ApplicationModel.Store.CurrentAppSimulator", guidOf(0x4e51f0abu, 0x20e7u, 0x4412u, 0x9b8559bb78388667uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x451fe11u, 0x6b50u, 0x54c1u, 0xb765d946b1d5c88buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.IVectorView_UnfulfilledConsumable(it) }
                }
            }
        }
    
    }
}

object FulfillmentResult {
    const val Succeeded: Int = 0
    const val NothingToFulfill: Int = 1
    const val PurchasePending: Int = 2
    const val PurchaseReverted: Int = 3
    const val ServerError: Int = 4
}

val IID_IMapView_String_ProductLicense: CValue<GUID> get() = guidOf(0xd6434f65u, 0xdd84u, 0x534cu, 0xb579cc10d69ec30auL)

private fun abiIMapView_2_6_3764(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_3765(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_3766(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_ProductLicense(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.store.ProductLicense? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_3764(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.store.ProductLicense(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_3765(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_3766(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd6434f65u, 0xdd84u, 0x534cu, 0xb579cc10d69ec30auL)
    }
}

private fun abiILicenseInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILicenseInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILicenseInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILicenseInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LicenseInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val productLicenses: windows.applicationmodel.store.IMapView_String_ProductLicense? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILicenseInformation_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.store.IMapView_String_ProductLicense(it) }
    }
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILicenseInformation_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTrial: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILicenseInformation_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val expirationDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILicenseInformation_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun onLicenseChanged(handler: () -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate0(guidOf(0xd4a50255u, 0x1369u, 0x4c36u, 0x832f6f2d88e3659buL)) {
            handler()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8eb7dc30u, 0xf170u, 0x4ed5u, 0x8e211516da3fd367uL)
    }
}

private fun abiIListingInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListingInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_ProductListing: CValue<GUID> get() = guidOf(0x3206de83u, 0xefbeu, 0x5791u, 0xa4872ac974206ec6uL)

class IMapView_String_ProductListing(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.store.ProductListing? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_3764(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.store.ProductListing(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_3765(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_3766(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3206de83u, 0xefbeu, 0x5791u, 0xa4872ac974206ec6uL)
    }
}

private fun abiIListingInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListingInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListingInformation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListingInformation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListingInformation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListingInformation2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListingInformation2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIListingInformation2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ListingInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val currentMarket: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListingInformation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListingInformation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val productListings: windows.applicationmodel.store.IMapView_String_ProductListing? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListingInformation_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.store.IMapView_String_ProductListing(it) }
    }
    val formattedPrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListingInformation_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListingInformation_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val ageRating: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIListingInformation_11(ptr, out.ptr))
        out.value
    }
    val formattedBasePrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListingInformation2_6(query(this@ListingInformation.ptr, guidOf(0xc0fd2c1du, 0xb30eu, 0x4384u, 0x84ea72fefa82223euL)), out.ptr))
        takeHstring(out.value)
    }
    val saleEndDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIListingInformation2_7(query(this@ListingInformation.ptr, guidOf(0xc0fd2c1du, 0xb30eu, 0x4384u, 0x84ea72fefa82223euL)), out))
        windows.foundation.DateTime.read(out)
    }
    val isOnSale: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIListingInformation2_8(query(this@ListingInformation.ptr, guidOf(0xc0fd2c1du, 0xb30eu, 0x4384u, 0x84ea72fefa82223euL)), out.ptr))
        out.value.toInt() != 0
    }
    val currencyCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIListingInformation2_9(query(this@ListingInformation.ptr, guidOf(0xc0fd2c1du, 0xb30eu, 0x4384u, 0x84ea72fefa82223euL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x588b4abfu, 0xbc74u, 0x4383u, 0xb78c99606323deceuL)
    }
}

private fun abiIProductLicense_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductLicense_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductLicense_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductLicenseWithFulfillment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProductLicense(ptr: COpaquePointer) : Inspectable(ptr) {
    val productId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductLicense_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIProductLicense_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val expirationDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIProductLicense_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val isConsumable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIProductLicenseWithFulfillment_6(query(this@ProductLicense.ptr, guidOf(0xfc535c8au, 0xf667u, 0x40f3u, 0xba3c045a63abb3acuL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x363308c7u, 0x2bcfu, 0x4c0eu, 0x8f2fe808aaa8f99duL)
    }
}

private fun abiIProductListing_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListing_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListing_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListingWithMetadata_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListingWithMetadata_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListingWithMetadata_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListingWithMetadata_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListingWithMetadata_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListing2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListing2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListing2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductListing2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProductListing(ptr: COpaquePointer) : Inspectable(ptr) {
    val productId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductListing_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val formattedPrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductListing_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductListing_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductListingWithMetadata_6(query(this@ProductListing.ptr, guidOf(0x124da567u, 0x23f8u, 0x423eu, 0x9532189943c40aceuL)), out.ptr))
        takeHstring(out.value)
    }
    val keywords: windows.applicationmodel.store.IIterable_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductListingWithMetadata_7(query(this@ProductListing.ptr, guidOf(0x124da567u, 0x23f8u, 0x423eu, 0x9532189943c40aceuL)), out.ptr))
        out.value?.let { windows.applicationmodel.store.IIterable_String(it) }
    }
    val productType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProductListingWithMetadata_8(query(this@ProductListing.ptr, guidOf(0x124da567u, 0x23f8u, 0x423eu, 0x9532189943c40aceuL)), out.ptr))
        out.value
    }
    val tag: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductListingWithMetadata_9(query(this@ProductListing.ptr, guidOf(0x124da567u, 0x23f8u, 0x423eu, 0x9532189943c40aceuL)), out.ptr))
        takeHstring(out.value)
    }
    val imageUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductListingWithMetadata_10(query(this@ProductListing.ptr, guidOf(0x124da567u, 0x23f8u, 0x423eu, 0x9532189943c40aceuL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val formattedBasePrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductListing2_6(query(this@ProductListing.ptr, guidOf(0xf89e290fu, 0x73feu, 0x494du, 0xa93908a9b2495abeuL)), out.ptr))
        takeHstring(out.value)
    }
    val saleEndDate: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIProductListing2_7(query(this@ProductListing.ptr, guidOf(0xf89e290fu, 0x73feu, 0x494du, 0xa93908a9b2495abeuL)), out))
        windows.foundation.DateTime.read(out)
    }
    val isOnSale: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIProductListing2_8(query(this@ProductListing.ptr, guidOf(0xf89e290fu, 0x73feu, 0x494du, 0xa93908a9b2495abeuL)), out.ptr))
        out.value.toInt() != 0
    }
    val currencyCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductListing2_9(query(this@ProductListing.ptr, guidOf(0xf89e290fu, 0x73feu, 0x494du, 0xa93908a9b2495abeuL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x45a7d6adu, 0xc750u, 0x4d9cu, 0x947cb00dcbf9e9c2uL)
    }
}

private fun abiIProductPurchaseDisplayProperties_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductPurchaseDisplayProperties_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductPurchaseDisplayProperties_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductPurchaseDisplayProperties_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductPurchaseDisplayProperties_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductPurchaseDisplayProperties_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProductPurchaseDisplayPropertiesFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ProductPurchaseDisplayProperties(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Store.ProductPurchaseDisplayProperties"))
    constructor(name: String) : this(newProductPurchaseDisplayProperties0(name))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductPurchaseDisplayProperties_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIProductPurchaseDisplayProperties_7(ptr, h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductPurchaseDisplayProperties_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIProductPurchaseDisplayProperties_9(ptr, h0))
        }
    var image: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProductPurchaseDisplayProperties_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIProductPurchaseDisplayProperties_11(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd70b7420u, 0xbc92u, 0x401bu, 0xa809c9b2e5dbbdafuL)
    }
}

private fun newProductPurchaseDisplayProperties0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIProductPurchaseDisplayPropertiesFactory_6(factory("Windows.ApplicationModel.Store.ProductPurchaseDisplayProperties", guidOf(0x6f491df4u, 0x32d6u, 0x4b40u, 0xb474b83038a4d9cfuL)), h0, out.ptr))
    out.value!!
}

object ProductPurchaseStatus {
    const val Succeeded: Int = 0
    const val AlreadyPurchased: Int = 1
    const val NotFulfilled: Int = 2
    const val NotPurchased: Int = 3
}

object ProductType {
    const val Unknown: Int = 0
    const val Durable: Int = 1
    const val Consumable: Int = 2
}

private fun abiIPurchaseResults_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPurchaseResults_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPurchaseResults_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PurchaseResults(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPurchaseResults_6(ptr, out.ptr))
        out.value
    }
    val receiptXml: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPurchaseResults_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val offerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPurchaseResults_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed50b37eu, 0x8656u, 0x4f65u, 0xb8c8ac7e0cb1a1c2uL)
    }
}

private fun abiIUnfulfilledConsumable_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUnfulfilledConsumable_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UnfulfilledConsumable(ptr: COpaquePointer) : Inspectable(ptr) {
    val productId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUnfulfilledConsumable_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val offerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUnfulfilledConsumable_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2df7fbbbu, 0x1cddu, 0x4cb8u, 0xa0147b9cf8986927uL)
    }
}

