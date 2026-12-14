@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.pointofservice

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBarcodeScanner_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScanner_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ClaimedBarcodeScanner: CValue<GUID> get() = guidOf(0xc9704809u, 0xa0e2u, 0x5e1du, 0x87cf75a1d49d7bdbuL)

private fun abiIBarcodeScanner_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIBarcodeScanner_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_IVectorView_UInt32: CValue<GUID> get() = guidOf(0x52c56f3cu, 0x713au, 0x5162u, 0x9e62362ce7ed53beuL)

private fun abiIBarcodeScanner_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_6677(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6678(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_6_6677(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6678(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)
    }
}

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIBarcodeScanner_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_6680(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_6681(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_6682(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_6680(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_6681(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_6682(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_6683(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.devices.pointofservice.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_6683(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_IBuffer: CValue<GUID> get() = guidOf(0x3bee8834u, 0xb9a7u, 0x5a80u, 0xa7465ef097227878uL)

private fun abiIBarcodeScanner_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6677(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6678(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIBarcodeScanner_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScanner_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBarcodeScanner2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_6688(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBarcodeScannerStatics2_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperation_BarcodeScanner: CValue<GUID> get() = guidOf(0x616494ddu, 0x30a2u, 0x523fu, 0xb1a29a1174de3b17uL)

private fun abiIBarcodeScannerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBarcodeScannerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScanner(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScanner_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val capabilities: windows.devices.pointofservice.BarcodeScannerCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScanner_7(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.BarcodeScannerCapabilities(it) }
    }
    suspend fun claimScannerAsync(): windows.devices.pointofservice.ClaimedBarcodeScanner? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScanner_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xff72ba2du, 0xf3c4u, 0x5abeu, 0xbbce53150449b637uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.ClaimedBarcodeScanner(it) }
            }
        }
    }
    suspend fun checkHealthAsync(level: Int): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScanner_9(ptr, level, out.ptr))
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
    suspend fun getSupportedSymbologiesAsync(): windows.devices.pointofservice.IVectorView_UInt32? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScanner_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x55772f29u, 0xda64u, 0x5c87u, 0x871c074337a84573uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.IVectorView_UInt32(it) }
            }
        }
    }
    suspend fun isSymbologySupportedAsync(barcodeSymbology: UInt): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScanner_11(ptr, barcodeSymbology, out.ptr))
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
    suspend fun retrieveStatisticsAsync(statisticsCategories: Inspectable?): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = statisticsCategories?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScanner_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    fun getSupportedProfiles(): windows.devices.pointofservice.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScanner_13(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_String(it) }
    }
    fun isProfileSupported(profile: String): Boolean = memScoped {
        val h0 = hstringOf(profile)
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeScanner_14(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun onStatusUpdated(handler: (windows.devices.pointofservice.BarcodeScanner?, windows.devices.pointofservice.BarcodeScannerStatusUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xcfc8a053u, 0xf611u, 0x521au, 0x8ab0a460e1f7164duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.BarcodeScanner(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.BarcodeScannerStatusUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val videoDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScanner2_6(query(this@BarcodeScanner.ptr, guidOf(0x89215167u, 0x8ceeu, 0x436du, 0x89ab8dfb43bb4286uL)), out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@BarcodeScanner.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbea33e06u, 0xb264u, 0x4f03u, 0xa9c145b20f01134fuL)
        fun getDeviceSelector(connectionTypes: UInt): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerStatics2_6(factory("Windows.Devices.PointOfService.BarcodeScanner", guidOf(0xb8652473u, 0xa36fu, 0x4007u, 0xb1d0279ebe92a656uL)), connectionTypes, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun getDefaultAsync(): windows.devices.pointofservice.BarcodeScanner? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBarcodeScannerStatics_6(factory("Windows.Devices.PointOfService.BarcodeScanner", guidOf(0x5d115f6fu, 0xda49u, 0x41e8u, 0x8c8cf0cb62a9c4fcuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8d8abf39u, 0x99ddu, 0x50a4u, 0xaa7c2f7301b5ca9cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.BarcodeScanner(it) }
                }
            }
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.pointofservice.BarcodeScanner? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBarcodeScannerStatics_7(factory("Windows.Devices.PointOfService.BarcodeScanner", guidOf(0x5d115f6fu, 0xda49u, 0x41e8u, 0x8c8cf0cb62a9c4fcuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8d8abf39u, 0x99ddu, 0x50a4u, 0xaa7c2f7301b5ca9cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.BarcodeScanner(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerStatics_8(factory("Windows.Devices.PointOfService.BarcodeScanner", guidOf(0x5d115f6fu, 0xda49u, 0x41e8u, 0x8c8cf0cb62a9c4fcuL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIBarcodeScannerCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerCapabilities1_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerCapabilities2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val powerReportingType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBarcodeScannerCapabilities_6(ptr, out.ptr))
        out.value
    }
    val isStatisticsReportingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeScannerCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStatisticsUpdatingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeScannerCapabilities_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isImagePreviewSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeScannerCapabilities_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isSoftwareTriggerSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeScannerCapabilities1_6(query(this@BarcodeScannerCapabilities.ptr, guidOf(0x8e5ab3e9u, 0xe2cu, 0x472fu, 0xa1ccee8054b6a684uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isVideoPreviewSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeScannerCapabilities2_6(query(this@BarcodeScannerCapabilities.ptr, guidOf(0xf211cfecu, 0xe1a1u, 0x4ea8u, 0x9abc92b1596270abuL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc60691e4u, 0xf2c8u, 0x4420u, 0xa307b12ef6622857uL)
    }
}

private fun abiIBarcodeScannerDataReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerDataReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val report: windows.devices.pointofservice.BarcodeScannerReport? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerDataReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.BarcodeScannerReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4234a7e2u, 0xed97u, 0x467du, 0xad2b01e44313a929uL)
    }
}

private fun abiIBarcodeScannerErrorOccurredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerErrorOccurredEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerErrorOccurredEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerErrorOccurredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val partialInputData: windows.devices.pointofservice.BarcodeScannerReport? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerErrorOccurredEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.BarcodeScannerReport(it) }
    }
    val isRetriable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeScannerErrorOccurredEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val errorData: windows.devices.pointofservice.UnifiedPosErrorData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerErrorOccurredEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.UnifiedPosErrorData(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2cd2602fu, 0xcf3au, 0x4002u, 0xa75ac5ec468f0a20uL)
    }
}

private fun abiIBarcodeScannerImagePreviewReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerImagePreviewReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val preview: windows.storage.streams.IRandomAccessStreamWithContentType? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerImagePreviewReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf3b7de85u, 0x6e8bu, 0x434eu, 0x9f5806ef26bc4bafuL)
    }
}

private fun abiIBarcodeScannerReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerReportFactory_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

class BarcodeScannerReport(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(scanDataType: UInt, scanData: Inspectable?, scanDataLabel: Inspectable?) : this(newBarcodeScannerReport0(scanDataType, scanData, scanDataLabel))
    val scanDataType: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarcodeScannerReport_6(ptr, out.ptr))
        out.value
    }
    val scanData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerReport_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val scanDataLabel: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerReport_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5ce4d8b0u, 0xa489u, 0x4b96u, 0x86c4f0bf8a37753duL)
    }
}

private fun newBarcodeScannerReport0(scanDataType: UInt, scanData: Inspectable?, scanDataLabel: Inspectable?): COpaquePointer = memScoped {
    val q1 = scanData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val q2 = scanDataLabel?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBarcodeScannerReportFactory_6(factory("Windows.Devices.PointOfService.BarcodeScannerReport", guidOf(0xa2547326u, 0x2013u, 0x457cu, 0x896349c15dca78ceuL)), scanDataType, q1, q2, out.ptr))
    out.value!!
}

object BarcodeScannerStatus {
    const val Online: Int = 0
    const val Off: Int = 1
    const val Offline: Int = 2
    const val OffOrOffline: Int = 3
    const val Extended: Int = 4
}

private fun abiIBarcodeScannerStatusUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerStatusUpdatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerStatusUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBarcodeScannerStatusUpdatedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val extendedStatus: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarcodeScannerStatusUpdatedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x355d8586u, 0x9c43u, 0x462bu, 0xa91a816dc97f452cuL)
    }
}

private fun abiIBarcodeSymbologiesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_37(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_42(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_49(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_50(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_51(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_52(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_53(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_54(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_55(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_56(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_57(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_58(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_63(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_64(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_65(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_66(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_68(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_70(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_72(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_73(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_74(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_75(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_78(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_80(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 80).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_81(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_82(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_83(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_84(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 84).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_85(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 85).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_86(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 86).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_87(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 87).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_88(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 88).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_89(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 89).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_90(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 90).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_91(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 91).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_92(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 92).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_93(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 93).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_94(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 94).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_95(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 95).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_96(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 96).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_97(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 97).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_98(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 98).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologiesStatics_99(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 99).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class BarcodeSymbologies(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val gs1DWCode: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics2_6(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0x8b7518f4u, 0x99d0u, 0x40bfu, 0x9424b91d6dd4c6e0uL)), out.ptr))
            out.value
        }
    
        val unknown: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_6(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ean8: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_7(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ean8Add2: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_8(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ean8Add5: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_9(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val eanv: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_10(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val eanvAdd2: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_11(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val eanvAdd5: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_12(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ean13: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_13(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ean13Add2: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_14(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ean13Add5: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_15(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val isbn: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_16(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val isbnAdd5: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_17(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ismn: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_18(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ismnAdd2: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_19(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ismnAdd5: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_20(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val issn: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_21(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val issnAdd2: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_22(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val issnAdd5: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_23(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ean99: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_24(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ean99Add2: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_25(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ean99Add5: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_26(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val upca: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_27(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val upcaAdd2: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_28(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val upcaAdd5: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_29(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val upce: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_30(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val upceAdd2: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_31(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val upceAdd5: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_32(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val upcCoupon: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_33(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val tfStd: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_34(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val tfDis: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_35(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val tfInt: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_36(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val tfInd: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_37(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val tfMat: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_38(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val tfIata: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_39(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val gs1DatabarType1: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_40(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val gs1DatabarType2: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_41(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val gs1DatabarType3: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_42(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val code39: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_43(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val code39Ex: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_44(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val trioptic39: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_45(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val code32: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_46(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val pzn: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_47(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val code93: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_48(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val code93Ex: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_49(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val code128: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_50(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val gs1128: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_51(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val gs1128Coupon: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_52(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val uccEan128: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_53(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val sisac: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_54(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val isbt: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_55(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val codabar: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_56(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val code11: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_57(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val msi: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_58(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val plessey: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_59(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val telepen: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_60(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val code16k: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_61(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val codablockA: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_62(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val codablockF: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_63(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val codablock128: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_64(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val code49: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_65(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val aztec: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_66(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val dataCode: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_67(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val dataMatrix: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_68(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val hanXin: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_69(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val maxicode: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_70(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val microPdf417: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_71(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val microQr: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_72(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val pdf417: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_73(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val qr: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_74(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val msTag: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_75(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ccab: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_76(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ccc: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_77(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val tlc39: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_78(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ausPost: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_79(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val canPost: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_80(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val chinaPost: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_81(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val dutchKix: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_82(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val infoMail: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_83(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val italianPost25: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_84(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val italianPost39: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_85(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val japanPost: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_86(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val koreanPost: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_87(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val swedenPost: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_88(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ukPost: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_89(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val usIntelligent: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_90(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val usIntelligentPkg: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_91(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val usPlanet: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_92(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val usPostNet: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_93(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val us4StateFics: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_94(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ocrA: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_95(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val ocrB: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_96(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val micr: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_97(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        val extendedBase: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_98(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), out.ptr))
            out.value
        }
    
        fun getName(scanDataType: UInt): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeSymbologiesStatics_99(factory("Windows.Devices.PointOfService.BarcodeSymbologies", guidOf(0xca8549bbu, 0x6d2u, 0x43f4u, 0xa44bc620679fd8d0uL)), scanDataType, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIBarcodeSymbologyAttributes_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologyAttributes_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBarcodeSymbologyAttributes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologyAttributes_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologyAttributes_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBarcodeSymbologyAttributes_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologyAttributes_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologyAttributes_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBarcodeSymbologyAttributes_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologyAttributes_15(self: COpaquePointer?, a0: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBarcodeSymbologyAttributes_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologyAttributes_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBarcodeSymbologyAttributes_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeSymbologyAttributes(ptr: COpaquePointer) : Inspectable(ptr) {
    var isCheckDigitValidationEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeSymbologyAttributes_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBarcodeSymbologyAttributes_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val isCheckDigitValidationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeSymbologyAttributes_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var isCheckDigitTransmissionEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeSymbologyAttributes_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBarcodeSymbologyAttributes_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    val isCheckDigitTransmissionSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeSymbologyAttributes_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var decodeLength1: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarcodeSymbologyAttributes_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBarcodeSymbologyAttributes_13(ptr, value))
        }
    var decodeLength2: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarcodeSymbologyAttributes_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBarcodeSymbologyAttributes_15(ptr, value))
        }
    var decodeLengthKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBarcodeSymbologyAttributes_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBarcodeSymbologyAttributes_17(ptr, value))
        }
    val isDecodeLengthSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeSymbologyAttributes_18(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66413a78u, 0xab7au, 0x4adau, 0x8ece936014b2ead7uL)
    }
}

object BarcodeSymbologyDecodeLengthKind {
    const val AnyLength: Int = 0
    const val Discrete: Int = 1
    const val Range: Int = 2
}

private fun abiICashDrawer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ClaimedCashDrawer: CValue<GUID> get() = guidOf(0x9230e7aau, 0x20a0u, 0x5752u, 0x9c204bf44934a87euL)

private fun abiICashDrawer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawer_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICashDrawer_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICashDrawerStatics2_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperation_CashDrawer: CValue<GUID> get() = guidOf(0x45007467u, 0x92f2u, 0x5bffu, 0xb191aa5000fedd9euL)

private fun abiICashDrawerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICashDrawerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CashDrawer(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICashDrawer_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val capabilities: windows.devices.pointofservice.CashDrawerCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICashDrawer_7(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.CashDrawerCapabilities(it) }
    }
    val status: windows.devices.pointofservice.CashDrawerStatus? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICashDrawer_8(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.CashDrawerStatus(it) }
    }
    val isDrawerOpen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICashDrawer_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val drawerEventSource: windows.devices.pointofservice.CashDrawerEventSource? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICashDrawer_10(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.CashDrawerEventSource(it) }
    }
    suspend fun claimDrawerAsync(): windows.devices.pointofservice.ClaimedCashDrawer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICashDrawer_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe68c3736u, 0xfde7u, 0x5cfbu, 0xb22f92119723e729uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.ClaimedCashDrawer(it) }
            }
        }
    }
    suspend fun checkHealthAsync(level: Int): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICashDrawer_12(ptr, level, out.ptr))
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
    suspend fun getStatisticsAsync(statisticsCategories: Inspectable?): String {
        val operation = memScoped {
            val q0 = statisticsCategories?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICashDrawer_13(ptr, q0, out.ptr))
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
    fun onStatusUpdated(handler: (windows.devices.pointofservice.CashDrawer?, windows.devices.pointofservice.CashDrawerStatusUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x64662ef4u, 0xcb0eu, 0x5c6fu, 0xa8207d0a769554c9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.CashDrawer(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.CashDrawerStatusUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@CashDrawer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f88f5c8u, 0xde54u, 0x4aeeu, 0xa890920bcbfe30fcuL)
        fun getDeviceSelector(connectionTypes: UInt): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICashDrawerStatics2_6(factory("Windows.Devices.PointOfService.CashDrawer", guidOf(0x3e818121u, 0x8c42u, 0x40e8u, 0x9c0e40297048104cuL)), connectionTypes, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun getDefaultAsync(): windows.devices.pointofservice.CashDrawer? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICashDrawerStatics_6(factory("Windows.Devices.PointOfService.CashDrawer", guidOf(0xdfa0955au, 0xd437u, 0x4fffu, 0xb547dda969a4f883uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x57836710u, 0xf186u, 0x5636u, 0x891df8c5398ea6dfuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.CashDrawer(it) }
                }
            }
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.pointofservice.CashDrawer? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICashDrawerStatics_7(factory("Windows.Devices.PointOfService.CashDrawer", guidOf(0xdfa0955au, 0xd437u, 0x4fffu, 0xb547dda969a4f883uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x57836710u, 0xf186u, 0x5636u, 0x891df8c5398ea6dfuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.CashDrawer(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICashDrawerStatics_8(factory("Windows.Devices.PointOfService.CashDrawer", guidOf(0xdfa0955au, 0xd437u, 0x4fffu, 0xb547dda969a4f883uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiICashDrawerCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CashDrawerCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val powerReportingType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICashDrawerCapabilities_6(ptr, out.ptr))
        out.value
    }
    val isStatisticsReportingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICashDrawerCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStatisticsUpdatingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICashDrawerCapabilities_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStatusReportingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICashDrawerCapabilities_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStatusMultiDrawerDetectSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICashDrawerCapabilities_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDrawerOpenSensorAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICashDrawerCapabilities_11(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc6de0bu, 0xe8e7u, 0x4b1fu, 0xb1d13e501ad08247uL)
    }
}

private fun abiICashDrawerCloseAlarm_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerCloseAlarm_6(self: COpaquePointer?, a0: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICashDrawerCloseAlarm_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerCloseAlarm_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICashDrawerCloseAlarm_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerCloseAlarm_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICashDrawerCloseAlarm_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerCloseAlarm_12(self: COpaquePointer?, a0: Long): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiICashDrawerCloseAlarm_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CashDrawerCloseAlarm(ptr: COpaquePointer) : Inspectable(ptr) {
    var alarmTimeout: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICashDrawerCloseAlarm_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICashDrawerCloseAlarm_6(ptr, byValue(s0, 8L)))
        }
    var beepFrequency: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICashDrawerCloseAlarm_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICashDrawerCloseAlarm_8(ptr, value))
        }
    var beepDuration: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICashDrawerCloseAlarm_11(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICashDrawerCloseAlarm_10(ptr, byValue(s0, 8L)))
        }
    var beepDelay: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICashDrawerCloseAlarm_13(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiICashDrawerCloseAlarm_12(ptr, byValue(s0, 8L)))
        }
    fun onAlarmTimeoutExpired(handler: (windows.devices.pointofservice.CashDrawerCloseAlarm?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0xc54fbda4u, 0x5e0bu, 0x54c3u, 0x94f283351e41c46fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.CashDrawerCloseAlarm(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun startAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICashDrawerCloseAlarm_16(ptr, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x6bf88cc7u, 0x6f63u, 0x430eu, 0xab3b95d75ffbe87fuL)
    }
}

private fun abiICashDrawerEventSourceEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CashDrawerClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val cashDrawer: windows.devices.pointofservice.CashDrawer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICashDrawerEventSourceEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.CashDrawer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69cb3bc1u, 0x147fu, 0x421cu, 0x9c23090123bb786cuL)
    }
}

class CashDrawerEventSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onDrawerClosed(handler: (windows.devices.pointofservice.CashDrawerEventSource?, windows.devices.pointofservice.CashDrawerClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x81495aa4u, 0x4476u, 0x577fu, 0xbf887fe8a1286444uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.CashDrawerEventSource(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.CashDrawerClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDrawerOpened(handler: (windows.devices.pointofservice.CashDrawerEventSource?, windows.devices.pointofservice.CashDrawerOpenedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x27648799u, 0xe7d5u, 0x5ce3u, 0x97ce2f4110dd3298uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.CashDrawerEventSource(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.CashDrawerOpenedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe006e46cu, 0xf2f9u, 0x442fu, 0x8dd606c10a4227bauL)
    }
}

class CashDrawerOpenedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val cashDrawer: windows.devices.pointofservice.CashDrawer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICashDrawerEventSourceEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.CashDrawer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69cb3bc1u, 0x147fu, 0x421cu, 0x9c23090123bb786cuL)
    }
}

private fun abiICashDrawerStatus_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICashDrawerStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CashDrawerStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    val statusKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICashDrawerStatus_6(ptr, out.ptr))
        out.value
    }
    val extendedStatus: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICashDrawerStatus_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bbd78bfu, 0xdca1u, 0x4e06u, 0x99eb5af6a5aec108uL)
    }
}

object CashDrawerStatusKind {
    const val Online: Int = 0
    const val Off: Int = 1
    const val Offline: Int = 2
    const val OffOrOffline: Int = 3
    const val Extended: Int = 4
}

private fun abiICashDrawerStatusUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CashDrawerStatusUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: windows.devices.pointofservice.CashDrawerStatus? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICashDrawerStatusUpdatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.CashDrawerStatus(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30aae98au, 0xd70u, 0x459cu, 0x955387e124c52488uL)
    }
}

private fun abiIClaimedBarcodeScanner_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedBarcodeScanner_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedBarcodeScanner_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedBarcodeScanner_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIClaimedBarcodeScanner_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedBarcodeScanner_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIClaimedBarcodeScanner_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedBarcodeScanner_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedBarcodeScanner_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterable_UInt32: CValue<GUID> get() = guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)

val IID_IIterator_UInt32: CValue<GUID> get() = guidOf(0xf06a2739u, 0x9443u, 0x5ef0u, 0xb284dc5aff3e7d10uL)

class IIterator_UInt32(ptr: COpaquePointer) : ComIterator<UInt>(ptr) {
    override val current: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIterator_1_6_6680(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_6681(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_6682(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf06a2739u, 0x9443u, 0x5ef0u, 0xb284dc5aff3e7d10uL)
    }
}

class IIterable_UInt32(ptr: COpaquePointer) : ComIterable<UInt>(ptr) {
    override fun first(): windows.devices.pointofservice.IIterator_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_6683(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IIterator_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)
    }
}

private fun abiIClaimedBarcodeScanner_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClaimedBarcodeScanner_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)

val IID_IIterator_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)

val IID_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)

private fun abiIKeyValuePair_2_6_6860(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_6861(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_6860(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_6861(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)
    }
}

class IIterator_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterator<windows.devices.pointofservice.IKeyValuePair_String_String?>(ptr) {
    override val current: windows.devices.pointofservice.IKeyValuePair_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_6680(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IKeyValuePair_String_String(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_6681(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_6682(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)
    }
}

class IIterable_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterable<windows.devices.pointofservice.IKeyValuePair_String_String?>(ptr) {
    override fun first(): windows.devices.pointofservice.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_6683(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IIterator_IKeyValuePair_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)
    }
}

private fun abiIClaimedBarcodeScanner_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClaimedBarcodeScanner_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClaimedBarcodeScanner1_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedBarcodeScanner1_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_BarcodeSymbologyAttributes: CValue<GUID> get() = guidOf(0x461550cau, 0x7bb3u, 0x5adeu, 0xa64261b8fef2e35cuL)

private fun abiIClaimedBarcodeScanner2_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIClaimedBarcodeScanner2_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIClaimedBarcodeScanner3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedBarcodeScanner3_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClaimedBarcodeScanner3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedBarcodeScanner3_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class ClaimedBarcodeScanner(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedBarcodeScanner_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedBarcodeScanner_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var isDisabledOnDataReceived: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedBarcodeScanner_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedBarcodeScanner_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isDecodeDataEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedBarcodeScanner_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedBarcodeScanner_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    suspend fun enableAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun disableAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun retainDevice(): Unit = memScoped {
        checkHresult(abiIClaimedBarcodeScanner_14(ptr))
        Unit
    }
    suspend fun setActiveSymbologiesAsync(symbologies: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = symbologies?.let { query(it.ptr, guidOf(0x421d4b91u, 0xb13bu, 0x5f37u, 0xae54b5249bd80539uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner_15(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun resetStatisticsAsync(statisticsCategories: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = statisticsCategories?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner_16(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun updateStatisticsAsync(statistics: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = statistics?.let { query(it.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner_17(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun setActiveProfileAsync(profile: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(profile)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner_18(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onDataReceived(handler: (windows.devices.pointofservice.ClaimedBarcodeScanner?, windows.devices.pointofservice.BarcodeScannerDataReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0x4f64e49au, 0xbd8cu, 0x549du, 0x970ca5a250bd27cauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedBarcodeScanner(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.BarcodeScannerDataReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTriggerPressed(handler: (Inspectable?, windows.devices.pointofservice.ClaimedBarcodeScanner?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate2(guidOf(0xc0acd2aeu, 0x5b55u, 0x588du, 0x811bbe33a4fdda57uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.ClaimedBarcodeScanner(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onTriggerReleased(handler: (Inspectable?, windows.devices.pointofservice.ClaimedBarcodeScanner?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 23, 24, delegate2(guidOf(0xc0acd2aeu, 0x5b55u, 0x588du, 0x811bbe33a4fdda57uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.ClaimedBarcodeScanner(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onReleaseDeviceRequested(handler: (Inspectable?, windows.devices.pointofservice.ClaimedBarcodeScanner?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 25, 26, delegate2(guidOf(0xc0acd2aeu, 0x5b55u, 0x588du, 0x811bbe33a4fdda57uL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.ClaimedBarcodeScanner(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onImagePreviewReceived(handler: (windows.devices.pointofservice.ClaimedBarcodeScanner?, windows.devices.pointofservice.BarcodeScannerImagePreviewReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 27, 28, delegate2(guidOf(0xfba116afu, 0x2a39u, 0x516fu, 0xa579cc3eaf36a34buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedBarcodeScanner(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.BarcodeScannerImagePreviewReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onErrorOccurred(handler: (windows.devices.pointofservice.ClaimedBarcodeScanner?, windows.devices.pointofservice.BarcodeScannerErrorOccurredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 29, 30, delegate2(guidOf(0xba42ff49u, 0xde12u, 0x5406u, 0x979e06c45ca2d5a4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedBarcodeScanner(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.BarcodeScannerErrorOccurredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun startSoftwareTriggerAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner1_6(query(this@ClaimedBarcodeScanner.ptr, guidOf(0xf61aad0cu, 0x8551u, 0x42b4u, 0x998c970c20210a22uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun stopSoftwareTriggerAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner1_7(query(this@ClaimedBarcodeScanner.ptr, guidOf(0xf61aad0cu, 0x8551u, 0x42b4u, 0x998c970c20210a22uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getSymbologyAttributesAsync(barcodeSymbology: UInt): windows.devices.pointofservice.BarcodeSymbologyAttributes? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner2_6(query(this@ClaimedBarcodeScanner.ptr, guidOf(0xe3b59e8cu, 0x2d8bu, 0x4f70u, 0x8af33448bedd5fe2uL)), barcodeSymbology, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf8fc5a52u, 0x2f45u, 0x5e46u, 0xa82e3da009573b5cuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.BarcodeSymbologyAttributes(it) }
            }
        }
    }
    suspend fun setSymbologyAttributesAsync(barcodeSymbology: UInt, attributes: windows.devices.pointofservice.BarcodeSymbologyAttributes?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner2_7(query(this@ClaimedBarcodeScanner.ptr, guidOf(0xe3b59e8cu, 0x2d8bu, 0x4f70u, 0x8af33448bedd5fe2uL)), barcodeSymbology, attributes?.ptr, out.ptr))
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
    suspend fun showVideoPreviewAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedBarcodeScanner3_6(query(this@ClaimedBarcodeScanner.ptr, guidOf(0xe6ceb430u, 0x712eu, 0x45fcu, 0x8b86cd55f5aef79duL)), out.ptr))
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
    fun hideVideoPreview(): Unit = memScoped {
        checkHresult(abiIClaimedBarcodeScanner3_7(query(this@ClaimedBarcodeScanner.ptr, guidOf(0xe6ceb430u, 0x712eu, 0x45fcu, 0x8b86cd55f5aef79duL))))
        Unit
    }
    var isVideoPreviewShownOnEnable: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedBarcodeScanner3_9(query(this@ClaimedBarcodeScanner.ptr, guidOf(0xe6ceb430u, 0x712eu, 0x45fcu, 0x8b86cd55f5aef79duL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedBarcodeScanner3_8(query(this@ClaimedBarcodeScanner.ptr, guidOf(0xe6ceb430u, 0x712eu, 0x45fcu, 0x8b86cd55f5aef79duL)), (if (value) 1 else 0).toUByte()))
        }
    fun onClosed(handler: (windows.devices.pointofservice.ClaimedBarcodeScanner?, windows.devices.pointofservice.ClaimedBarcodeScannerClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ClaimedBarcodeScanner.ptr, guidOf(0x5d501f97u, 0x376au, 0x41a8u, 0xa2302f37c1949ddeuL)), 6, 7, delegate2(guidOf(0x832b28d4u, 0x6f20u, 0x56d8u, 0xa9ab818fbb922c78uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedBarcodeScanner(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.ClaimedBarcodeScannerClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@ClaimedBarcodeScanner.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a63b49cu, 0x8fa4u, 0x4332u, 0xbb26945d11d81e0fuL)
    }
}

class ClaimedBarcodeScannerClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf7d5489u, 0xa22cu, 0x4c65u, 0xa90188d77d833954uL)
    }
}

private fun abiIClaimedCashDrawer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedCashDrawer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedCashDrawer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedCashDrawer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedCashDrawer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedCashDrawer_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedCashDrawer_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedCashDrawer_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedCashDrawer_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClaimedCashDrawer_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ClaimedCashDrawer(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedCashDrawer_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedCashDrawer_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDrawerOpen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedCashDrawer_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val closeAlarm: windows.devices.pointofservice.CashDrawerCloseAlarm? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedCashDrawer_9(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.CashDrawerCloseAlarm(it) }
    }
    suspend fun openDrawerAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedCashDrawer_10(ptr, out.ptr))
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
    suspend fun enableAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedCashDrawer_11(ptr, out.ptr))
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
    suspend fun disableAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedCashDrawer_12(ptr, out.ptr))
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
    suspend fun retainDeviceAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedCashDrawer_13(ptr, out.ptr))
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
    suspend fun resetStatisticsAsync(statisticsCategories: Inspectable?): Boolean {
        val operation = memScoped {
            val q0 = statisticsCategories?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedCashDrawer_14(ptr, q0, out.ptr))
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
    suspend fun updateStatisticsAsync(statistics: Inspectable?): Boolean {
        val operation = memScoped {
            val q0 = statistics?.let { query(it.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedCashDrawer_15(ptr, q0, out.ptr))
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
    fun onReleaseDeviceRequested(handler: (windows.devices.pointofservice.ClaimedCashDrawer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0xdb886581u, 0x2462u, 0x5c81u, 0x880c06112ca70012uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedCashDrawer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (windows.devices.pointofservice.ClaimedCashDrawer?, windows.devices.pointofservice.ClaimedCashDrawerClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ClaimedCashDrawer.ptr, guidOf(0x9cbab5a2u, 0xde42u, 0x4d5bu, 0xb0c19b57a2ba89c3uL)), 6, 7, delegate2(guidOf(0xb2e562deu, 0xce59u, 0x52eeu, 0x96fcdcb3773e8783uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedCashDrawer(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.ClaimedCashDrawerClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@ClaimedCashDrawer.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca3f99afu, 0xabb8u, 0x42c1u, 0x8a845c66512f5a75uL)
    }
}

class ClaimedCashDrawerClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc573f33u, 0x3f34u, 0x4c5cu, 0xbaaedeadf16cd7fauL)
    }
}

private fun abiIClaimedJournalPrinter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_6(self: COpaquePointer?, a0: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICommonClaimedPosPrinterStation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICommonClaimedPosPrinterStation_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICommonClaimedPosPrinterStation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICommonClaimedPosPrinterStation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiICommonClaimedPosPrinterStation_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonClaimedPosPrinterStation_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ClaimedJournalPrinter(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createJob(): windows.devices.pointofservice.JournalPrintJob? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedJournalPrinter_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.JournalPrintJob(it) }
    }
    var charactersPerLine: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_7(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_6(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    var lineHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_9(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_8(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    var lineSpacing: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_11(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_10(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    val lineWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_12(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
    var isLetterQuality: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_14(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_13(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), (if (value) 1 else 0).toUByte()))
        }
    val isPaperNearEnd: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_15(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    var colorCartridge: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_17(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_16(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    val isCoverOpen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_18(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isCartridgeRemoved: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_19(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isCartridgeEmpty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_20(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isHeadCleaning: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_21(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPaperEmpty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_22(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isReadyToPrint: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_23(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun validateData(data: String): Boolean = memScoped {
        val h0 = hstringOf(data)
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_24(query(this@ClaimedJournalPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x67ea0630u, 0x517du, 0x487fu, 0x9fdfd2e0a0a264a5uL)
    }
}

private fun abiIClaimedLineDisplay_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClaimedLineDisplay2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClaimedLineDisplay2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_LineDisplayPowerStatus: CValue<GUID> get() = guidOf(0x363eedcdu, 0x7922u, 0x5503u, 0x90091c631c9e3653uL)

private fun abiIClaimedLineDisplay2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Size: CValue<GUID> get() = guidOf(0xcb5037fdu, 0x660bu, 0x51f5u, 0x9d2887f40878268duL)

class IVectorView_Size(ptr: COpaquePointer) : ComVector<windows.foundation.Size>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Size = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_6677(ptr, index, out))
        windows.foundation.Size.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6678(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb5037fdu, 0x660bu, 0x51f5u, 0x9d2887f40878268duL)
    }
}

private fun abiIClaimedLineDisplay2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Int32: CValue<GUID> get() = guidOf(0x8d720cdfu, 0x3934u, 0x5d3fu, 0x9a5540e8063b086auL)

class IVectorView_Int32(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_6677(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6678(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d720cdfu, 0x3934u, 0x5d3fu, 0x9a5540e8063b086auL)
    }
}

private fun abiIClaimedLineDisplay2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplay2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClaimedLineDisplay2_17(self: COpaquePointer?, a0: UInt, a1: Int, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, address(a2))

private fun abiIClaimedLineDisplay2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_LineDisplayWindow: CValue<GUID> get() = guidOf(0x9755f05bu, 0x64ccu, 0x5051u, 0x83504acf1ffcbe58uL)

private fun abiIClaimedLineDisplay2_19(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

val IID_IAsyncOperation_LineDisplayStoredBitmap: CValue<GUID> get() = guidOf(0xdda5d77du, 0xb7a1u, 0x541du, 0xa4803d46bed98e9duL)

private fun abiIClaimedLineDisplay2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClaimedLineDisplay2_21(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiIClaimedLineDisplay2_22(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

val IID_IAsyncOperation_ClaimedLineDisplay: CValue<GUID> get() = guidOf(0x4bd0a904u, 0x1aaau, 0x545au, 0x8cbc1d45c3e80e5euL)

private fun abiIClaimedLineDisplayStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClaimedLineDisplayStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedLineDisplayStatics_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class ClaimedLineDisplay(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val capabilities: windows.devices.pointofservice.LineDisplayCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay_7(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.LineDisplayCapabilities(it) }
    }
    val physicalDeviceName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val physicalDeviceDescription: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceControlDescription: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceControlVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceServiceVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val defaultWindow: windows.devices.pointofservice.LineDisplayWindow? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay_13(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.LineDisplayWindow(it) }
    }
    fun retainDevice(): Unit = memScoped {
        checkHresult(abiIClaimedLineDisplay_14(ptr))
        Unit
    }
    fun onReleaseDeviceRequested(handler: (windows.devices.pointofservice.ClaimedLineDisplay?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xc997782bu, 0x46e9u, 0x5d92u, 0xac84ee9d7d073ab5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedLineDisplay(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun getStatisticsAsync(statisticsCategories: Inspectable?): String {
        val operation = memScoped {
            val q0 = statisticsCategories?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplay2_6(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), q0, out.ptr))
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
    suspend fun checkHealthAsync(level: Int): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplay2_7(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), level, out.ptr))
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
    suspend fun checkPowerStatusAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplay2_8(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xabba6d19u, 0xd81fu, 0x5d85u, 0xa90066b96b6d2b32uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun onStatusUpdated(handler: (windows.devices.pointofservice.ClaimedLineDisplay?, windows.devices.pointofservice.LineDisplayStatusUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), 9, 10, delegate2(guidOf(0x25d178ffu, 0x3069u, 0x536cu, 0xa0c288e0250e8a29uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedLineDisplay(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.LineDisplayStatusUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val supportedScreenSizesInCharacters: windows.devices.pointofservice.IVectorView_Size? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay2_11(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_Size(it) }
    }
    val maxBitmapSizeInPixels: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIClaimedLineDisplay2_12(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), out))
        windows.foundation.Size.read(out)
    }
    val supportedCharacterSets: windows.devices.pointofservice.IVectorView_Int32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay2_13(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_Int32(it) }
    }
    val customGlyphs: windows.devices.pointofservice.LineDisplayCustomGlyphs? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay2_14(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.LineDisplayCustomGlyphs(it) }
    }
    fun getAttributes(): windows.devices.pointofservice.LineDisplayAttributes? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedLineDisplay2_15(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.LineDisplayAttributes(it) }
    }
    suspend fun tryUpdateAttributesAsync(attributes: windows.devices.pointofservice.LineDisplayAttributes?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplay2_16(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), attributes?.ptr, out.ptr))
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
    suspend fun trySetDescriptorAsync(descriptor: UInt, descriptorState: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplay2_17(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), descriptor, descriptorState, out.ptr))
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
    suspend fun tryClearDescriptorsAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplay2_18(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), out.ptr))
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
    suspend fun tryCreateWindowAsync(viewport: windows.foundation.Rect, windowSize: windows.foundation.Size): windows.devices.pointofservice.LineDisplayWindow? {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(2)
            viewport.write(s0)
            val s1 = allocArray<LongVar>(1)
            windowSize.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplay2_19(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), byValue(s0, 16L), byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe4d37b02u, 0xb65au, 0x5aecu, 0xa219d1e0b7f3f912uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.LineDisplayWindow(it) }
            }
        }
    }
    suspend fun tryStoreStorageFileBitmapAsync(bitmap: windows.storage.StorageFile?): windows.devices.pointofservice.LineDisplayStoredBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplay2_20(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), bitmap?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa576fa69u, 0x9988u, 0x5a23u, 0x844cf8a69f48a429uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.LineDisplayStoredBitmap(it) }
            }
        }
    }
    suspend fun tryStoreStorageFileBitmapAsync(bitmap: windows.storage.StorageFile?, horizontalAlignment: Int, verticalAlignment: Int): windows.devices.pointofservice.LineDisplayStoredBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplay2_21(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), bitmap?.ptr, horizontalAlignment, verticalAlignment, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa576fa69u, 0x9988u, 0x5a23u, 0x844cf8a69f48a429uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.LineDisplayStoredBitmap(it) }
            }
        }
    }
    suspend fun tryStoreStorageFileBitmapAsync(bitmap: windows.storage.StorageFile?, horizontalAlignment: Int, verticalAlignment: Int, widthInPixels: Int): windows.devices.pointofservice.LineDisplayStoredBitmap? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplay2_22(query(this@ClaimedLineDisplay.ptr, guidOf(0xa31c75edu, 0x41f5u, 0x4e76u, 0xa074795e47a46e97uL)), bitmap?.ptr, horizontalAlignment, verticalAlignment, widthInPixels, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa576fa69u, 0x9988u, 0x5a23u, 0x844cf8a69f48a429uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.LineDisplayStoredBitmap(it) }
            }
        }
    }
    fun onClosed(handler: (windows.devices.pointofservice.ClaimedLineDisplay?, windows.devices.pointofservice.ClaimedLineDisplayClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ClaimedLineDisplay.ptr, guidOf(0x642ecd92u, 0xe9d4u, 0x4eccu, 0xaf75329c274cd18fuL)), 6, 7, delegate2(guidOf(0x53ab62d6u, 0xb038u, 0x5261u, 0xa934cc206f1756e6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedLineDisplay(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.ClaimedLineDisplayClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@ClaimedLineDisplay.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x120ac970u, 0x9a75u, 0x4acfu, 0xaae709972bcf8794uL)
        suspend fun fromIdAsync(deviceId: String): windows.devices.pointofservice.ClaimedLineDisplay? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIClaimedLineDisplayStatics_6(factory("Windows.Devices.PointOfService.ClaimedLineDisplay", guidOf(0x78ca98fbu, 0x8b6bu, 0x4973u, 0x86f03e570c351825uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4e1a79f1u, 0xdff2u, 0x5b18u, 0xbebe2aca010bbfccuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.ClaimedLineDisplay(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplayStatics_7(factory("Windows.Devices.PointOfService.ClaimedLineDisplay", guidOf(0x78ca98fbu, 0x8b6bu, 0x4973u, 0x86f03e570c351825uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelector(connectionTypes: UInt): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedLineDisplayStatics_8(factory("Windows.Devices.PointOfService.ClaimedLineDisplay", guidOf(0x78ca98fbu, 0x8b6bu, 0x4973u, 0x86f03e570c351825uL)), connectionTypes, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

class ClaimedLineDisplayClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf915f364u, 0xd3d5u, 0x4f10u, 0xb51190939edfacd8uL)
    }
}

private fun abiIClaimedMagneticStripeReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIClaimedMagneticStripeReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIClaimedMagneticStripeReader_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIClaimedMagneticStripeReader_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIClaimedMagneticStripeReader_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIClaimedMagneticStripeReader_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_21(self: COpaquePointer?): Int = method(self, 21).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClaimedMagneticStripeReader_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIClaimedMagneticStripeReader_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedMagneticStripeReader_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIClaimedMagneticStripeReader_27(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClaimedMagneticStripeReader_28(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ClaimedMagneticStripeReader(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedMagneticStripeReader_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedMagneticStripeReader_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var isDisabledOnDataReceived: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedMagneticStripeReader_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedMagneticStripeReader_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isDecodeDataEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedMagneticStripeReader_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedMagneticStripeReader_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    val isDeviceAuthenticated: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedMagneticStripeReader_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var dataEncryptionAlgorithm: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIClaimedMagneticStripeReader_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedMagneticStripeReader_13(ptr, value))
        }
    var tracksToRead: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClaimedMagneticStripeReader_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedMagneticStripeReader_15(ptr, value))
        }
    var isTransmitSentinelsEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedMagneticStripeReader_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedMagneticStripeReader_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    suspend fun enableAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedMagneticStripeReader_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun disableAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedMagneticStripeReader_20(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun retainDevice(): Unit = memScoped {
        checkHresult(abiIClaimedMagneticStripeReader_21(ptr))
        Unit
    }
    fun setErrorReportingType(value0: Int): Unit = memScoped {
        checkHresult(abiIClaimedMagneticStripeReader_22(ptr, value0))
        Unit
    }
    suspend fun retrieveDeviceAuthenticationDataAsync(): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedMagneticStripeReader_23(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    suspend fun updateKeyAsync(key: String, keyName: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(key)
            val h1 = hstringOf(keyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedMagneticStripeReader_26(ptr, h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun resetStatisticsAsync(statisticsCategories: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = statisticsCategories?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedMagneticStripeReader_27(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun updateStatisticsAsync(statistics: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = statistics?.let { query(it.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedMagneticStripeReader_28(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onBankCardDataReceived(handler: (windows.devices.pointofservice.ClaimedMagneticStripeReader?, windows.devices.pointofservice.MagneticStripeReaderBankCardDataReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 29, 30, delegate2(guidOf(0x6a41d015u, 0x245eu, 0x51bau, 0xbd6c44775d70bfa2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedMagneticStripeReader(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.MagneticStripeReaderBankCardDataReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAamvaCardDataReceived(handler: (windows.devices.pointofservice.ClaimedMagneticStripeReader?, windows.devices.pointofservice.MagneticStripeReaderAamvaCardDataReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 31, 32, delegate2(guidOf(0x29e08f92u, 0xc3abu, 0x57eau, 0xaaba789f792d7a46uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedMagneticStripeReader(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.MagneticStripeReaderAamvaCardDataReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onVendorSpecificDataReceived(handler: (windows.devices.pointofservice.ClaimedMagneticStripeReader?, windows.devices.pointofservice.MagneticStripeReaderVendorSpecificCardDataReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 33, 34, delegate2(guidOf(0x959124bau, 0xee44u, 0x560cu, 0x818361c6a2308d8fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedMagneticStripeReader(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.MagneticStripeReaderVendorSpecificCardDataReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onReleaseDeviceRequested(handler: (Inspectable?, windows.devices.pointofservice.ClaimedMagneticStripeReader?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 35, 36, delegate2(guidOf(0x8006bf5du, 0x895u, 0x5b8cu, 0x808a6bb8f26794fauL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.ClaimedMagneticStripeReader(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onErrorOccurred(handler: (windows.devices.pointofservice.ClaimedMagneticStripeReader?, windows.devices.pointofservice.MagneticStripeReaderErrorOccurredEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 37, 38, delegate2(guidOf(0x1464a1e6u, 0x9d92u, 0x547eu, 0xb4acf255ac85f950uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedMagneticStripeReader(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.MagneticStripeReaderErrorOccurredEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (windows.devices.pointofservice.ClaimedMagneticStripeReader?, windows.devices.pointofservice.ClaimedMagneticStripeReaderClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ClaimedMagneticStripeReader.ptr, guidOf(0x236fafdfu, 0xe2dcu, 0x4d7du, 0x9c78060df2bf2928uL)), 6, 7, delegate2(guidOf(0x9132fe4du, 0xa48au, 0x5578u, 0x8e769ec03a62f94auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedMagneticStripeReader(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.ClaimedMagneticStripeReaderClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@ClaimedMagneticStripeReader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x475ca8f3u, 0x9417u, 0x48bcu, 0xb9d74163a7844c02uL)
    }
}

class ClaimedMagneticStripeReaderClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14ada93au, 0xadcdu, 0x4c80u, 0xacdac3eaed2647e1uL)
    }
}

private fun abiIClaimedPosPrinter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIClaimedPosPrinter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIClaimedPosPrinter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_13(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIClaimedPosPrinter_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedPosPrinter_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClaimedPosPrinter_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ClaimedPosPrinter(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedPosPrinter_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedPosPrinter_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var characterSet: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIClaimedPosPrinter_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedPosPrinter_8(ptr, value))
        }
    val isCoverOpen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedPosPrinter_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var isCharacterSetMappingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIClaimedPosPrinter_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedPosPrinter_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var mapMode: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClaimedPosPrinter_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIClaimedPosPrinter_13(ptr, value))
        }
    val receipt: windows.devices.pointofservice.ClaimedReceiptPrinter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedPosPrinter_15(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.ClaimedReceiptPrinter(it) }
    }
    val slip: windows.devices.pointofservice.ClaimedSlipPrinter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedPosPrinter_16(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.ClaimedSlipPrinter(it) }
    }
    val journal: windows.devices.pointofservice.ClaimedJournalPrinter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedPosPrinter_17(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.ClaimedJournalPrinter(it) }
    }
    suspend fun enableAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedPosPrinter_18(ptr, out.ptr))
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
    suspend fun disableAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedPosPrinter_19(ptr, out.ptr))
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
    suspend fun retainDeviceAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedPosPrinter_20(ptr, out.ptr))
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
    suspend fun resetStatisticsAsync(statisticsCategories: Inspectable?): Boolean {
        val operation = memScoped {
            val q0 = statisticsCategories?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedPosPrinter_21(ptr, q0, out.ptr))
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
    suspend fun updateStatisticsAsync(statistics: Inspectable?): Boolean {
        val operation = memScoped {
            val q0 = statistics?.let { query(it.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedPosPrinter_22(ptr, q0, out.ptr))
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
    fun onReleaseDeviceRequested(handler: (windows.devices.pointofservice.ClaimedPosPrinter?, windows.devices.pointofservice.PosPrinterReleaseDeviceRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 23, 24, delegate2(guidOf(0x31424f6fu, 0xcfebu, 0x5031u, 0x8a95bea59b09e584uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedPosPrinter(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.PosPrinterReleaseDeviceRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onClosed(handler: (windows.devices.pointofservice.ClaimedPosPrinter?, windows.devices.pointofservice.ClaimedPosPrinterClosedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ClaimedPosPrinter.ptr, guidOf(0x5bf7a3d5u, 0x5198u, 0x437au, 0x82df589993fa77e1uL)), 6, 7, delegate2(guidOf(0x5a2247b1u, 0x84acu, 0x55f3u, 0xa26bd37c551ad58euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.ClaimedPosPrinter(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.ClaimedPosPrinterClosedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@ClaimedPosPrinter.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d64ce0cu, 0xe03eu, 0x4b14u, 0xa38ec28c34b86353uL)
    }
}

class ClaimedPosPrinterClosedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2b7a27bu, 0x4d40u, 0x471du, 0x92ed63375b18c788uL)
    }
}

private fun abiIClaimedReceiptPrinter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedReceiptPrinter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedReceiptPrinter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedReceiptPrinter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedReceiptPrinter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedReceiptPrinter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ClaimedReceiptPrinter(ptr: COpaquePointer) : Inspectable(ptr) {
    val sidewaysMaxLines: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIClaimedReceiptPrinter_6(ptr, out.ptr))
        out.value
    }
    val sidewaysMaxChars: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIClaimedReceiptPrinter_7(ptr, out.ptr))
        out.value
    }
    val linesToPaperCut: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIClaimedReceiptPrinter_8(ptr, out.ptr))
        out.value
    }
    val pageSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIClaimedReceiptPrinter_9(ptr, out))
        windows.foundation.Size.read(out)
    }
    val printArea: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIClaimedReceiptPrinter_10(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun createJob(): windows.devices.pointofservice.ReceiptPrintJob? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedReceiptPrinter_11(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.ReceiptPrintJob(it) }
    }
    var charactersPerLine: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_7(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_6(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    var lineHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_9(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_8(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    var lineSpacing: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_11(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_10(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    val lineWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_12(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
    var isLetterQuality: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_14(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_13(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), (if (value) 1 else 0).toUByte()))
        }
    val isPaperNearEnd: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_15(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    var colorCartridge: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_17(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_16(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    val isCoverOpen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_18(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isCartridgeRemoved: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_19(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isCartridgeEmpty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_20(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isHeadCleaning: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_21(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPaperEmpty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_22(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isReadyToPrint: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_23(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun validateData(data: String): Boolean = memScoped {
        val h0 = hstringOf(data)
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_24(query(this@ClaimedReceiptPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ad27a74u, 0xdd61u, 0x4ee2u, 0x98375b5d72d538b9uL)
    }
}

private fun abiIClaimedSlipPrinter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedSlipPrinter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedSlipPrinter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedSlipPrinter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedSlipPrinter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedSlipPrinter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedSlipPrinter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClaimedSlipPrinter_13(self: COpaquePointer?): Int = method(self, 13).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClaimedSlipPrinter_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIClaimedSlipPrinter_15(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIClaimedSlipPrinter_16(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIClaimedSlipPrinter_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIClaimedSlipPrinter_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ClaimedSlipPrinter(ptr: COpaquePointer) : Inspectable(ptr) {
    val sidewaysMaxLines: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIClaimedSlipPrinter_6(ptr, out.ptr))
        out.value
    }
    val sidewaysMaxChars: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIClaimedSlipPrinter_7(ptr, out.ptr))
        out.value
    }
    val maxLines: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIClaimedSlipPrinter_8(ptr, out.ptr))
        out.value
    }
    val linesNearEndToEnd: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIClaimedSlipPrinter_9(ptr, out.ptr))
        out.value
    }
    val printSide: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIClaimedSlipPrinter_10(ptr, out.ptr))
        out.value
    }
    val pageSize: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIClaimedSlipPrinter_11(ptr, out))
        windows.foundation.Size.read(out)
    }
    val printArea: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIClaimedSlipPrinter_12(ptr, out))
        windows.foundation.Rect.read(out)
    }
    fun openJaws(): Unit = memScoped {
        checkHresult(abiIClaimedSlipPrinter_13(ptr))
        Unit
    }
    fun closeJaws(): Unit = memScoped {
        checkHresult(abiIClaimedSlipPrinter_14(ptr))
        Unit
    }
    suspend fun insertSlipAsync(timeout: windows.foundation.TimeSpan): Boolean {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            timeout.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedSlipPrinter_15(ptr, byValue(s0, 8L), out.ptr))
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
    suspend fun removeSlipAsync(timeout: windows.foundation.TimeSpan): Boolean {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            timeout.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIClaimedSlipPrinter_16(ptr, byValue(s0, 8L), out.ptr))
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
    fun changePrintSide(printSide: Int): Unit = memScoped {
        checkHresult(abiIClaimedSlipPrinter_17(ptr, printSide))
        Unit
    }
    fun createJob(): windows.devices.pointofservice.SlipPrintJob? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIClaimedSlipPrinter_18(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.SlipPrintJob(it) }
    }
    var charactersPerLine: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_7(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_6(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    var lineHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_9(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_8(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    var lineSpacing: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_11(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_10(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    val lineWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_12(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
    var isLetterQuality: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_14(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_13(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), (if (value) 1 else 0).toUByte()))
        }
    val isPaperNearEnd: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_15(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    var colorCartridge: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_17(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_16(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), value))
        }
    val isCoverOpen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_18(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isCartridgeRemoved: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_19(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isCartridgeEmpty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_20(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isHeadCleaning: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_21(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPaperEmpty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_22(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isReadyToPrint: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_23(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun validateData(data: String): Boolean = memScoped {
        val h0 = hstringOf(data)
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_24(query(this@ClaimedSlipPrinter.ptr, guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)), h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd5deff2u, 0xaf90u, 0x4e8au, 0xb77be3ae9ca63a7fuL)
    }
}

class ICashDrawerEventSourceEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val cashDrawer: windows.devices.pointofservice.CashDrawer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICashDrawerEventSourceEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.CashDrawer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x69cb3bc1u, 0x147fu, 0x421cu, 0x9c23090123bb786cuL)
    }
}

class ICommonClaimedPosPrinterStation(ptr: COpaquePointer) : Inspectable(ptr) {
    var charactersPerLine: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_6(ptr, value))
        }
    var lineHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_8(ptr, value))
        }
    var lineSpacing: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_10(ptr, value))
        }
    val lineWidth: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_12(ptr, out.ptr))
        out.value
    }
    var isLetterQuality: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    val isPaperNearEnd: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var colorCartridge: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_17(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiICommonClaimedPosPrinterStation_16(ptr, value))
        }
    val isCoverOpen: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCartridgeRemoved: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCartridgeEmpty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isHeadCleaning: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPaperEmpty: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_22(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isReadyToPrint: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_23(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun validateData(data: String): Boolean = memScoped {
        val h0 = hstringOf(data)
        val out = alloc<UByteVar>()
        checkHresult(abiICommonClaimedPosPrinterStation_24(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7eb66a8u, 0xfe8au, 0x4cfbu, 0x8b42e35b280cb27cuL)
    }
}

private fun abiICommonPosPrintStationCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonPosPrintStationCapabilities_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UInt32: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)

private fun abiICommonPosPrintStationCapabilities_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICommonPosPrintStationCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val isPrinterPresent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDualColorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val colorCartridgeCapabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_8(ptr, out.ptr))
        out.value
    }
    val cartridgeSensors: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_9(ptr, out.ptr))
        out.value
    }
    val isBoldSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isItalicSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isUnderlineSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleHighPrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleWidePrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleHighDoubleWidePrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPaperEmptySensorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPaperNearEndSensorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedCharactersPerLine: windows.devices.pointofservice.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_18(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)
    }
}

private fun abiICommonReceiptSlipCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonReceiptSlipCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonReceiptSlipCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonReceiptSlipCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonReceiptSlipCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonReceiptSlipCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonReceiptSlipCapabilities_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_PosPrinterRotation: CValue<GUID> get() = guidOf(0x6f694309u, 0x1082u, 0x5d84u, 0xa5ea2faed6b6590euL)

class IVectorView_PosPrinterRotation(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_6677(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6678(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f694309u, 0x1082u, 0x5d84u, 0xa5ea2faed6b6590euL)
    }
}

private fun abiICommonReceiptSlipCapabilities_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommonReceiptSlipCapabilities_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ICommonReceiptSlipCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val isBarcodeSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isBitmapSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isLeft90RotationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isRight90RotationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val is180RotationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isPrintAreaSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val ruledLineCapabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_12(ptr, out.ptr))
        out.value
    }
    val supportedBarcodeRotations: windows.devices.pointofservice.IVectorView_PosPrinterRotation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_13(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_PosPrinterRotation(it) }
    }
    val supportedBitmapRotations: windows.devices.pointofservice.IVectorView_PosPrinterRotation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_14(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_PosPrinterRotation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)
    }
}

private fun abiIPosPrinterJob_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterJob_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterJob_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPosPrinterJob_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPosPrinterJob(ptr: COpaquePointer) : Inspectable(ptr) {
    fun print(data: String): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIPosPrinterJob_6(ptr, h0))
        Unit
    }
    fun printLine(data: String): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIPosPrinterJob_7(ptr, h0))
        Unit
    }
    fun printLine(): Unit = memScoped {
        checkHresult(abiIPosPrinterJob_8(ptr))
        Unit
    }
    suspend fun executeAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPosPrinterJob_9(ptr, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x9a94005cu, 0x615u, 0x4591u, 0xa58f30f87edfe2e4uL)
    }
}

private fun abiIReceiptOrSlipJob_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIReceiptOrSlipJob_7(self: COpaquePointer?, a0: Int, a1: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

private fun abiIReceiptOrSlipJob_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIReceiptOrSlipJob_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2)

private fun abiIReceiptOrSlipJob_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: Int, a3: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2, a3.toInt())

private fun abiIReceiptOrSlipJob_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIReceiptOrSlipJob_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt())

private fun abiIReceiptOrSlipJob_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIReceiptOrSlipJob_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt, a3: Int, a4: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt(), a3, a4.toInt())

private fun abiIReceiptOrSlipJob_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: Int, a5: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), a4, a5)

private fun abiIReceiptOrSlipJob_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: Int, a5: UInt): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Int, Int, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), a4, a5.toInt())

private fun abiIReceiptOrSlipJob_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIReceiptOrSlipJob_18(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2.toInt())

private fun abiIReceiptOrSlipJob_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIReceiptOrSlipJob_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

class IReceiptOrSlipJob(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setBarcodeRotation(value0: Int): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_6(ptr, value0))
        Unit
    }
    fun setPrintRotation(value0: Int, includeBitmaps: Boolean): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_7(ptr, value0, (if (includeBitmaps) 1 else 0).toUByte()))
        Unit
    }
    fun setPrintArea(value0: windows.foundation.Rect): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        value0.write(s0)
        checkHresult(abiIReceiptOrSlipJob_8(ptr, byValue(s0, 16L)))
        Unit
    }
    fun setBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_9(ptr, bitmapNumber, bitmap?.ptr, alignment))
        Unit
    }
    fun setBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_10(ptr, bitmapNumber, bitmap?.ptr, alignment, width))
        Unit
    }
    fun setCustomAlignedBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_11(ptr, bitmapNumber, bitmap?.ptr, alignmentDistance))
        Unit
    }
    fun setCustomAlignedBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_12(ptr, bitmapNumber, bitmap?.ptr, alignmentDistance, width))
        Unit
    }
    fun printSavedBitmap(bitmapNumber: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_13(ptr, bitmapNumber))
        Unit
    }
    fun drawRuledLine(positionList: String, lineDirection: Int, lineWidth: UInt, lineStyle: Int, lineColor: UInt): Unit = memScoped {
        val h0 = hstringOf(positionList)
        checkHresult(abiIReceiptOrSlipJob_14(ptr, h0, lineDirection, lineWidth, lineStyle, lineColor))
        Unit
    }
    fun printBarcode(data: String, symbology: UInt, height: UInt, width: UInt, textPosition: Int, alignment: Int): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIReceiptOrSlipJob_15(ptr, h0, symbology, height, width, textPosition, alignment))
        Unit
    }
    fun printBarcodeCustomAlign(data: String, symbology: UInt, height: UInt, width: UInt, textPosition: Int, alignmentDistance: UInt): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIReceiptOrSlipJob_16(ptr, h0, symbology, height, width, textPosition, alignmentDistance))
        Unit
    }
    fun printBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_17(ptr, bitmap?.ptr, alignment))
        Unit
    }
    fun printBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_18(ptr, bitmap?.ptr, alignment, width))
        Unit
    }
    fun printCustomAlignedBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_19(ptr, bitmap?.ptr, alignmentDistance))
        Unit
    }
    fun printCustomAlignedBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_20(ptr, bitmap?.ptr, alignmentDistance, width))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)
    }
}

private fun abiIJournalPrintJob_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIJournalPrintJob_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIJournalPrintJob_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class JournalPrintJob(ptr: COpaquePointer) : Inspectable(ptr) {
    fun print(data: String, printOptions: windows.devices.pointofservice.PosPrinterPrintOptions?): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIJournalPrintJob_6(query(this@JournalPrintJob.ptr, guidOf(0x9f4f2864u, 0xf3f0u, 0x55d0u, 0x8c3974cc91783eeduL)), h0, printOptions?.ptr))
        Unit
    }
    fun feedPaperByLine(lineCount: Int): Unit = memScoped {
        checkHresult(abiIJournalPrintJob_7(query(this@JournalPrintJob.ptr, guidOf(0x9f4f2864u, 0xf3f0u, 0x55d0u, 0x8c3974cc91783eeduL)), lineCount))
        Unit
    }
    fun feedPaperByMapModeUnit(distance: Int): Unit = memScoped {
        checkHresult(abiIJournalPrintJob_8(query(this@JournalPrintJob.ptr, guidOf(0x9f4f2864u, 0xf3f0u, 0x55d0u, 0x8c3974cc91783eeduL)), distance))
        Unit
    }
    fun print(data: String): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIPosPrinterJob_6(ptr, h0))
        Unit
    }
    fun printLine(data: String): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIPosPrinterJob_7(ptr, h0))
        Unit
    }
    fun printLine(): Unit = memScoped {
        checkHresult(abiIPosPrinterJob_8(ptr))
        Unit
    }
    suspend fun executeAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPosPrinterJob_9(ptr, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x9a94005cu, 0x615u, 0x4591u, 0xa58f30f87edfe2e4uL)
    }
}

private fun abiIJournalPrinterCapabilities2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJournalPrinterCapabilities2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJournalPrinterCapabilities2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJournalPrinterCapabilities2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJournalPrinterCapabilities2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIJournalPrinterCapabilities2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class JournalPrinterCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val isReverseVideoSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJournalPrinterCapabilities2_6(query(this@JournalPrinterCapabilities.ptr, guidOf(0x3b0b645u, 0x33b8u, 0x533bu, 0xbaaaa4389283ab0auL)), out.ptr))
        out.value.toInt() != 0
    }
    val isStrikethroughSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJournalPrinterCapabilities2_7(query(this@JournalPrinterCapabilities.ptr, guidOf(0x3b0b645u, 0x33b8u, 0x533bu, 0xbaaaa4389283ab0auL)), out.ptr))
        out.value.toInt() != 0
    }
    val isSuperscriptSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJournalPrinterCapabilities2_8(query(this@JournalPrinterCapabilities.ptr, guidOf(0x3b0b645u, 0x33b8u, 0x533bu, 0xbaaaa4389283ab0auL)), out.ptr))
        out.value.toInt() != 0
    }
    val isSubscriptSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJournalPrinterCapabilities2_9(query(this@JournalPrinterCapabilities.ptr, guidOf(0x3b0b645u, 0x33b8u, 0x533bu, 0xbaaaa4389283ab0auL)), out.ptr))
        out.value.toInt() != 0
    }
    val isReversePaperFeedByLineSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJournalPrinterCapabilities2_10(query(this@JournalPrinterCapabilities.ptr, guidOf(0x3b0b645u, 0x33b8u, 0x533bu, 0xbaaaa4389283ab0auL)), out.ptr))
        out.value.toInt() != 0
    }
    val isReversePaperFeedByMapModeUnitSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIJournalPrinterCapabilities2_11(query(this@JournalPrinterCapabilities.ptr, guidOf(0x3b0b645u, 0x33b8u, 0x533bu, 0xbaaaa4389283ab0auL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPrinterPresent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_6(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDualColorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_7(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val colorCartridgeCapabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_8(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value
    }
    val cartridgeSensors: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_9(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value
    }
    val isBoldSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_10(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isItalicSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_11(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isUnderlineSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_12(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleHighPrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_13(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleWidePrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_14(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleHighDoubleWidePrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_15(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPaperEmptySensorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_16(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPaperNearEndSensorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_17(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val supportedCharactersPerLine: windows.devices.pointofservice.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_18(query(this@JournalPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b5ccc43u, 0xe047u, 0x4463u, 0xbb5817b5ba1d8056uL)
    }
}

private fun abiILineDisplay_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplay_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplay_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplay_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplay_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplay_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplay_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplay_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplay2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_LineDisplay: CValue<GUID> get() = guidOf(0x40ffdae9u, 0xe7c1u, 0x5c44u, 0x91b4bd84ebf8539buL)

private fun abiILineDisplayStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILineDisplayStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayStatics_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiILineDisplayStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LineDisplay(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplay_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val capabilities: windows.devices.pointofservice.LineDisplayCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplay_7(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.LineDisplayCapabilities(it) }
    }
    val physicalDeviceName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplay_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val physicalDeviceDescription: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplay_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceControlDescription: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplay_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceControlVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplay_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceServiceVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplay_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun claimAsync(): windows.devices.pointofservice.ClaimedLineDisplay? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplay_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4e1a79f1u, 0xdff2u, 0x5b18u, 0xbebe2aca010bbfccuL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.ClaimedLineDisplay(it) }
            }
        }
    }
    suspend fun checkPowerStatusAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplay2_6(query(this@LineDisplay.ptr, guidOf(0xc296a628u, 0xef44u, 0x40f3u, 0xbd1cb04c6a5cdc7duL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xabba6d19u, 0xd81fu, 0x5d85u, 0xa90066b96b6d2b32uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@LineDisplay.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24f5df4eu, 0x3c99u, 0x44e2u, 0xb73fe51be3637a8cuL)
        suspend fun fromIdAsync(deviceId: String): windows.devices.pointofservice.LineDisplay? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILineDisplayStatics_6(factory("Windows.Devices.PointOfService.LineDisplay", guidOf(0x22dc0b6u, 0x11b0u, 0x4690u, 0x95470b39c5af2114uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb5c4d476u, 0x4f46u, 0x53c4u, 0x8a4589dbe6d6f286uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.LineDisplay(it) }
                }
            }
        }
    
        suspend fun getDefaultAsync(): windows.devices.pointofservice.LineDisplay? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILineDisplayStatics_7(factory("Windows.Devices.PointOfService.LineDisplay", guidOf(0x22dc0b6u, 0x11b0u, 0x4690u, 0x95470b39c5af2114uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb5c4d476u, 0x4f46u, 0x53c4u, 0x8a4589dbe6d6f286uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.LineDisplay(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayStatics_8(factory("Windows.Devices.PointOfService.LineDisplay", guidOf(0x22dc0b6u, 0x11b0u, 0x4690u, 0x95470b39c5af2114uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getDeviceSelector(connectionTypes: UInt): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayStatics_9(factory("Windows.Devices.PointOfService.LineDisplay", guidOf(0x22dc0b6u, 0x11b0u, 0x4690u, 0x95470b39c5af2114uL)), connectionTypes, out.ptr))
            takeHstring(out.value)
        }
    
        val statisticsCategorySelector: windows.devices.pointofservice.LineDisplayStatisticsCategorySelector? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayStatics2_6(factory("Windows.Devices.PointOfService.LineDisplay", guidOf(0x600c3f1cu, 0x77abu, 0x4968u, 0xa7dec02ff169f2ccuL)), out.ptr))
            out.value?.let { windows.devices.pointofservice.LineDisplayStatisticsCategorySelector(it) }
        }
    
    }
}

private fun abiILineDisplayAttributes_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayAttributes_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILineDisplayAttributes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayAttributes_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILineDisplayAttributes_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayAttributes_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILineDisplayAttributes_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayAttributes_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILineDisplayAttributes_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayAttributes_15(self: COpaquePointer?, a0: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILineDisplayAttributes_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayAttributes_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILineDisplayAttributes_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayAttributes_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LineDisplayAttributes(ptr: COpaquePointer) : Inspectable(ptr) {
    var isPowerNotifyEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayAttributes_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILineDisplayAttributes_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var brightness: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILineDisplayAttributes_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILineDisplayAttributes_9(ptr, value))
        }
    var blinkRate: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineDisplayAttributes_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILineDisplayAttributes_11(ptr, byValue(s0, 8L)))
        }
    var screenSizeInCharacters: windows.foundation.Size
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineDisplayAttributes_12(ptr, out))
        windows.foundation.Size.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILineDisplayAttributes_13(ptr, byValue(s0, 8L)))
        }
    var characterSet: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILineDisplayAttributes_14(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILineDisplayAttributes_15(ptr, value))
        }
    var isCharacterSetMappingEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayAttributes_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILineDisplayAttributes_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var currentWindow: windows.devices.pointofservice.LineDisplayWindow?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplayAttributes_18(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.LineDisplayWindow(it) }
    }
        set(value) = memScoped {
            checkHresult(abiILineDisplayAttributes_19(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc17de99cu, 0x229au, 0x4c14u, 0xa6f1b4e4b1fead92uL)
    }
}

private fun abiILineDisplayCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCapabilities_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LineDisplayCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val isStatisticsReportingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStatisticsUpdatingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val powerReportingType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILineDisplayCapabilities_8(ptr, out.ptr))
        out.value
    }
    val canChangeScreenSize: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canDisplayBitmaps: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canReadCharacterAtCursor: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canMapCharacterSets: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canDisplayCustomGlyphs: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canReverse: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILineDisplayCapabilities_14(ptr, out.ptr))
        out.value
    }
    val canBlink: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILineDisplayCapabilities_15(ptr, out.ptr))
        out.value
    }
    val canChangeBlinkRate: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isBrightnessSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isCursorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isHorizontalMarqueeSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isVerticalMarqueeSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isInterCharacterWaitSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCapabilities_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val supportedDescriptors: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILineDisplayCapabilities_22(ptr, out.ptr))
        out.value
    }
    val supportedWindows: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiILineDisplayCapabilities_23(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a15b5d1u, 0x8dc5u, 0x4b9cu, 0x9172303e47b70c55uL)
    }
}

private fun abiILineDisplayCursor_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursor_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursor_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursor_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursor_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LineDisplayCursor(ptr: COpaquePointer) : Inspectable(ptr) {
    val canCustomize: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCursor_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isBlinkSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCursor_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isBlockSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCursor_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isHalfBlockSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCursor_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isUnderlineSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCursor_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isReverseSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCursor_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isOtherSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCursor_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getAttributes(): windows.devices.pointofservice.LineDisplayCursorAttributes? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplayCursor_13(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.LineDisplayCursorAttributes(it) }
    }
    suspend fun tryUpdateAttributesAsync(attributes: windows.devices.pointofservice.LineDisplayCursorAttributes?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayCursor_14(ptr, attributes?.ptr, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0xecdffc45u, 0x754au, 0x4e3bu, 0xab2b151181085605uL)
    }
}

private fun abiILineDisplayCursorAttributes_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursorAttributes_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILineDisplayCursorAttributes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursorAttributes_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILineDisplayCursorAttributes_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursorAttributes_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILineDisplayCursorAttributes_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCursorAttributes_13(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class LineDisplayCursorAttributes(ptr: COpaquePointer) : Inspectable(ptr) {
    var isBlinkEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCursorAttributes_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILineDisplayCursorAttributes_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var cursorType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILineDisplayCursorAttributes_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILineDisplayCursorAttributes_9(ptr, value))
        }
    var isAutoAdvanceEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILineDisplayCursorAttributes_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILineDisplayCursorAttributes_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var position: windows.foundation.Point
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineDisplayCursorAttributes_12(ptr, out))
        windows.foundation.Point.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILineDisplayCursorAttributes_13(ptr, byValue(s0, 8L)))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e2d54feu, 0x4ffdu, 0x4190u, 0xaae1ce285f20c896uL)
    }
}

object LineDisplayCursorType {
    const val None: Int = 0
    const val Block: Int = 1
    const val HalfBlock: Int = 2
    const val Underline: Int = 3
    const val Reverse: Int = 4
    const val Other: Int = 5
}

private fun abiILineDisplayCustomGlyphs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCustomGlyphs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayCustomGlyphs_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

class LineDisplayCustomGlyphs(ptr: COpaquePointer) : Inspectable(ptr) {
    val sizeInPixels: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineDisplayCustomGlyphs_6(ptr, out))
        windows.foundation.Size.read(out)
    }
    val supportedGlyphCodes: windows.devices.pointofservice.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplayCustomGlyphs_7(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_UInt32(it) }
    }
    suspend fun tryRedefineAsync(glyphCode: UInt, glyphData: Inspectable?): Boolean {
        val operation = memScoped {
            val q1 = glyphData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayCustomGlyphs_8(ptr, glyphCode, q1, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x2257f63cu, 0xf263u, 0x44f1u, 0xa1a0e750a6a0ec54uL)
    }
}

object LineDisplayDescriptorState {
    const val Off: Int = 0
    const val On: Int = 1
    const val Blink: Int = 2
}

object LineDisplayHorizontalAlignment {
    const val Left: Int = 0
    const val Center: Int = 1
    const val Right: Int = 2
}

private fun abiILineDisplayMarquee_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayMarquee_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiILineDisplayMarquee_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayMarquee_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILineDisplayMarquee_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayMarquee_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILineDisplayMarquee_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiILineDisplayMarquee_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LineDisplayMarquee(ptr: COpaquePointer) : Inspectable(ptr) {
    var format: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILineDisplayMarquee_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILineDisplayMarquee_7(ptr, value))
        }
    var repeatWaitInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineDisplayMarquee_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILineDisplayMarquee_9(ptr, byValue(s0, 8L)))
        }
    var scrollWaitInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineDisplayMarquee_10(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILineDisplayMarquee_11(ptr, byValue(s0, 8L)))
        }
    suspend fun tryStartScrollingAsync(direction: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayMarquee_12(ptr, direction, out.ptr))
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
    suspend fun tryStopScrollingAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayMarquee_13(ptr, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0xa3d33e3eu, 0xf46au, 0x4b7au, 0xbc2153eb3b57f8b4uL)
    }
}

object LineDisplayMarqueeFormat {
    const val None: Int = 0
    const val Walk: Int = 1
    const val Place: Int = 2
}

object LineDisplayPowerStatus {
    const val Unknown: Int = 0
    const val Online: Int = 1
    const val Off: Int = 2
    const val Offline: Int = 3
    const val OffOrOffline: Int = 4
}

object LineDisplayScrollDirection {
    const val Up: Int = 0
    const val Down: Int = 1
    const val Left: Int = 2
    const val Right: Int = 3
}

private fun abiILineDisplayStatisticsCategorySelector_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayStatisticsCategorySelector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayStatisticsCategorySelector_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LineDisplayStatisticsCategorySelector(ptr: COpaquePointer) : Inspectable(ptr) {
    val allStatistics: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplayStatisticsCategorySelector_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val unifiedPosStatistics: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplayStatisticsCategorySelector_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val manufacturerStatistics: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplayStatisticsCategorySelector_8(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb521c46bu, 0x9274u, 0x4d24u, 0x94f3b6017b832444uL)
    }
}

private fun abiILineDisplayStatusUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LineDisplayStatusUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILineDisplayStatusUpdatedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xddd57c1au, 0x86fbu, 0x4ebau, 0x93d16f5eda52b752uL)
    }
}

private fun abiILineDisplayStoredBitmap_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayStoredBitmap_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LineDisplayStoredBitmap(ptr: COpaquePointer) : Inspectable(ptr) {
    val escapeSequence: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplayStoredBitmap_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun tryDeleteAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayStoredBitmap_7(ptr, out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0xf621515bu, 0xd81eu, 0x43bau, 0xbf1bbcfa3c785ba0uL)
    }
}

object LineDisplayTextAttribute {
    const val Normal: Int = 0
    const val Blink: Int = 1
    const val Reverse: Int = 2
    const val ReverseBlink: Int = 3
}

object LineDisplayTextAttributeGranularity {
    const val NotSupported: Int = 0
    const val EntireDisplay: Int = 1
    const val PerCharacter: Int = 2
}

object LineDisplayVerticalAlignment {
    const val Top: Int = 0
    const val Center: Int = 1
    const val Bottom: Int = 2
}

private fun abiILineDisplayWindow_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayWindow_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayWindow_8(self: COpaquePointer?, a0: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiILineDisplayWindow_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayWindow_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiILineDisplayWindow_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Long, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiILineDisplayWindow_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILineDisplayWindow_13(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiILineDisplayWindow_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayWindow2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayWindow2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_UInt32: CValue<GUID> get() = guidOf(0xef60385fu, 0xbe78u, 0x584bu, 0xaaef7829ada2b0deuL)

private fun abiILineDisplayWindow2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILineDisplayWindow2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILineDisplayWindow2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILineDisplayWindow2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

private fun abiILineDisplayWindow2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: Int, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3, address(a4))

private fun abiILineDisplayWindow2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiILineDisplayWindow2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

class LineDisplayWindow(ptr: COpaquePointer) : Inspectable(ptr) {
    val sizeInCharacters: windows.foundation.Size get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineDisplayWindow_6(ptr, out))
        windows.foundation.Size.read(out)
    }
    var interCharacterWaitInterval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILineDisplayWindow_7(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiILineDisplayWindow_8(ptr, byValue(s0, 8L)))
        }
    suspend fun tryRefreshAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow_9(ptr, out.ptr))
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
    suspend fun tryDisplayTextAsync(text: String, displayAttribute: Int): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(text)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow_10(ptr, h0, displayAttribute, out.ptr))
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
    suspend fun tryDisplayTextAsync(text: String, displayAttribute: Int, startPosition: windows.foundation.Point): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(text)
            val s2 = allocArray<LongVar>(1)
            startPosition.write(s2)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow_11(ptr, h0, displayAttribute, byValue(s2, 8L), out.ptr))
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
    suspend fun tryDisplayTextAsync(text: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(text)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow_12(ptr, h0, out.ptr))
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
    suspend fun tryScrollTextAsync(direction: Int, numberOfColumnsOrRows: UInt): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow_13(ptr, direction, numberOfColumnsOrRows, out.ptr))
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
    suspend fun tryClearTextAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow_14(ptr, out.ptr))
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
    val cursor: windows.devices.pointofservice.LineDisplayCursor? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplayWindow2_6(query(this@LineDisplayWindow.ptr, guidOf(0xa95ce2e6u, 0xbdd8u, 0x4365u, 0x8e11de94de8dff02uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.LineDisplayCursor(it) }
    }
    val marquee: windows.devices.pointofservice.LineDisplayMarquee? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILineDisplayWindow2_7(query(this@LineDisplayWindow.ptr, guidOf(0xa95ce2e6u, 0xbdd8u, 0x4365u, 0x8e11de94de8dff02uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.LineDisplayMarquee(it) }
    }
    suspend fun readCharacterAtCursorAsync(): UInt {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow2_8(query(this@LineDisplayWindow.ptr, guidOf(0xa95ce2e6u, 0xbdd8u, 0x4365u, 0x8e11de94de8dff02uL)), out.ptr))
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
    suspend fun tryDisplayStoredBitmapAtCursorAsync(bitmap: windows.devices.pointofservice.LineDisplayStoredBitmap?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow2_9(query(this@LineDisplayWindow.ptr, guidOf(0xa95ce2e6u, 0xbdd8u, 0x4365u, 0x8e11de94de8dff02uL)), bitmap?.ptr, out.ptr))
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
    suspend fun tryDisplayStorageFileBitmapAtCursorAsync(bitmap: windows.storage.StorageFile?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow2_10(query(this@LineDisplayWindow.ptr, guidOf(0xa95ce2e6u, 0xbdd8u, 0x4365u, 0x8e11de94de8dff02uL)), bitmap?.ptr, out.ptr))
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
    suspend fun tryDisplayStorageFileBitmapAtCursorAsync(bitmap: windows.storage.StorageFile?, horizontalAlignment: Int, verticalAlignment: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow2_11(query(this@LineDisplayWindow.ptr, guidOf(0xa95ce2e6u, 0xbdd8u, 0x4365u, 0x8e11de94de8dff02uL)), bitmap?.ptr, horizontalAlignment, verticalAlignment, out.ptr))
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
    suspend fun tryDisplayStorageFileBitmapAtCursorAsync(bitmap: windows.storage.StorageFile?, horizontalAlignment: Int, verticalAlignment: Int, widthInPixels: Int): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow2_12(query(this@LineDisplayWindow.ptr, guidOf(0xa95ce2e6u, 0xbdd8u, 0x4365u, 0x8e11de94de8dff02uL)), bitmap?.ptr, horizontalAlignment, verticalAlignment, widthInPixels, out.ptr))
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
    suspend fun tryDisplayStorageFileBitmapAtPointAsync(bitmap: windows.storage.StorageFile?, offsetInPixels: windows.foundation.Point): Boolean {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            offsetInPixels.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow2_13(query(this@LineDisplayWindow.ptr, guidOf(0xa95ce2e6u, 0xbdd8u, 0x4365u, 0x8e11de94de8dff02uL)), bitmap?.ptr, byValue(s1, 8L), out.ptr))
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
    suspend fun tryDisplayStorageFileBitmapAtPointAsync(bitmap: windows.storage.StorageFile?, offsetInPixels: windows.foundation.Point, widthInPixels: Int): Boolean {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            offsetInPixels.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILineDisplayWindow2_14(query(this@LineDisplayWindow.ptr, guidOf(0xa95ce2e6u, 0xbdd8u, 0x4365u, 0x8e11de94de8dff02uL)), bitmap?.ptr, byValue(s1, 8L), widthInPixels, out.ptr))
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
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@LineDisplayWindow.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd21feef4u, 0x2364u, 0x4be5u, 0xbee1851680af4964uL)
    }
}

private fun abiIMagneticStripeReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReader_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_ClaimedMagneticStripeReader: CValue<GUID> get() = guidOf(0x41630bd4u, 0xf45au, 0x590du, 0x8a4ef70c9e49ad01uL)

private fun abiIMagneticStripeReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReader_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMagneticStripeReader_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderStatics2_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperation_MagneticStripeReader: CValue<GUID> get() = guidOf(0x93726e09u, 0x817cu, 0x5f33u, 0xbee4090de7074f19uL)

private fun abiIMagneticStripeReaderStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMagneticStripeReaderStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReader(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReader_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val capabilities: windows.devices.pointofservice.MagneticStripeReaderCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReader_7(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.MagneticStripeReaderCapabilities(it) }
    }
    val deviceAuthenticationProtocol: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMagneticStripeReader_9(ptr, out.ptr))
        out.value
    }
    suspend fun checkHealthAsync(level: Int): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMagneticStripeReader_10(ptr, level, out.ptr))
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
    suspend fun claimReaderAsync(): windows.devices.pointofservice.ClaimedMagneticStripeReader? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMagneticStripeReader_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x946c2d64u, 0x22d4u, 0x552du, 0xabfb9eb341bd67f3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.ClaimedMagneticStripeReader(it) }
            }
        }
    }
    suspend fun retrieveStatisticsAsync(statisticsCategories: Inspectable?): windows.storage.streams.IBuffer? {
        val operation = memScoped {
            val q0 = statisticsCategories?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMagneticStripeReader_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x51c3d2fdu, 0xb8a1u, 0x5620u, 0xb7467ee6d533aca3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IBuffer(it) }
            }
        }
    }
    fun getErrorReportingType(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMagneticStripeReader_13(ptr, out.ptr))
        out.value
    }
    fun onStatusUpdated(handler: (windows.devices.pointofservice.MagneticStripeReader?, windows.devices.pointofservice.MagneticStripeReaderStatusUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x722d8bfau, 0xe10eu, 0x548du, 0xaf2928dd906f6fc9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.MagneticStripeReader(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.MagneticStripeReaderStatusUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@MagneticStripeReader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a92b015u, 0x47c3u, 0x468au, 0x93330c6517574883uL)
        fun getDeviceSelector(connectionTypes: UInt): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMagneticStripeReaderStatics2_6(factory("Windows.Devices.PointOfService.MagneticStripeReader", guidOf(0x8cadc362u, 0xd667u, 0x48fau, 0x86bcf5ae1189262buL)), connectionTypes, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun getDefaultAsync(): windows.devices.pointofservice.MagneticStripeReader? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMagneticStripeReaderStatics_6(factory("Windows.Devices.PointOfService.MagneticStripeReader", guidOf(0xc45fab4au, 0xefd7u, 0x4760u, 0xa5ce15b0e47e94ebuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x32c55f7bu, 0x8ee3u, 0x555du, 0x998b78c98aa9627buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.MagneticStripeReader(it) }
                }
            }
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.pointofservice.MagneticStripeReader? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIMagneticStripeReaderStatics_7(factory("Windows.Devices.PointOfService.MagneticStripeReader", guidOf(0xc45fab4au, 0xefd7u, 0x4760u, 0xa5ce15b0e47e94ebuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x32c55f7bu, 0x8ee3u, 0x555du, 0x998b78c98aa9627buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.MagneticStripeReader(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMagneticStripeReaderStatics_8(factory("Windows.Devices.PointOfService.MagneticStripeReader", guidOf(0xc45fab4au, 0xefd7u, 0x4760u, 0xa5ce15b0e47e94ebuL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReaderAamvaCardDataReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val report: windows.devices.pointofservice.MagneticStripeReaderReport? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.MagneticStripeReaderReport(it) }
    }
    val licenseNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val expirationDate: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val restrictions: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val `class`: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val endorsements: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val birthDate: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val firstName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val surname: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    val suffix: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    val gender: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_16(ptr, out.ptr))
        takeHstring(out.value)
    }
    val hairColor: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_17(ptr, out.ptr))
        takeHstring(out.value)
    }
    val eyeColor: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_18(ptr, out.ptr))
        takeHstring(out.value)
    }
    val height: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_19(ptr, out.ptr))
        takeHstring(out.value)
    }
    val weight: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_20(ptr, out.ptr))
        takeHstring(out.value)
    }
    val address: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_21(ptr, out.ptr))
        takeHstring(out.value)
    }
    val city: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_22(ptr, out.ptr))
        takeHstring(out.value)
    }
    val state: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_23(ptr, out.ptr))
        takeHstring(out.value)
    }
    val postalCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderAamvaCardDataReceivedEventArgs_24(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4bbd51u, 0xc316u, 0x4910u, 0x87f37a62ba862d31uL)
    }
}

object MagneticStripeReaderAuthenticationLevel {
    const val NotSupported: Int = 0
    const val Optional: Int = 1
    const val Required: Int = 2
}

object MagneticStripeReaderAuthenticationProtocol {
    const val None: Int = 0
    const val ChallengeResponse: Int = 1
}

private fun abiIMagneticStripeReaderBankCardDataReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderBankCardDataReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderBankCardDataReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderBankCardDataReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderBankCardDataReceivedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderBankCardDataReceivedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderBankCardDataReceivedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderBankCardDataReceivedEventArgs_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderBankCardDataReceivedEventArgs_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReaderBankCardDataReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val report: windows.devices.pointofservice.MagneticStripeReaderReport? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderBankCardDataReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.MagneticStripeReaderReport(it) }
    }
    val accountNumber: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderBankCardDataReceivedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val expirationDate: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderBankCardDataReceivedEventArgs_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serviceCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderBankCardDataReceivedEventArgs_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderBankCardDataReceivedEventArgs_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val firstName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderBankCardDataReceivedEventArgs_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val middleInitial: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderBankCardDataReceivedEventArgs_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val surname: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderBankCardDataReceivedEventArgs_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val suffix: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderBankCardDataReceivedEventArgs_14(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e958823u, 0xa31au, 0x4763u, 0x882c23725e39b08euL)
    }
}

private fun abiIMagneticStripeReaderCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCapabilities_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCapabilities_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCapabilities_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCapabilities_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCapabilities_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReaderCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val cardAuthentication: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val supportedEncryptionAlgorithms: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_7(ptr, out.ptr))
        out.value
    }
    val authenticationLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_8(ptr, out.ptr))
        out.value
    }
    val isIsoSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isJisOneSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isJisTwoSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val powerReportingType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_12(ptr, out.ptr))
        out.value
    }
    val isStatisticsReportingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStatisticsUpdatingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTrackDataMaskingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTransmitSentinelsSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIMagneticStripeReaderCapabilities_16(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7128809cu, 0xc440u, 0x44a2u, 0xa467469175d02896uL)
    }
}

private fun abiIMagneticStripeReaderCardTypesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCardTypesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCardTypesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderCardTypesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReaderCardTypes(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val unknown: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIMagneticStripeReaderCardTypesStatics_6(factory("Windows.Devices.PointOfService.MagneticStripeReaderCardTypes", guidOf(0x528f2c5du, 0x2986u, 0x474fu, 0x84547ccd05928d5fuL)), out.ptr))
            out.value
        }
    
        val bank: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIMagneticStripeReaderCardTypesStatics_7(factory("Windows.Devices.PointOfService.MagneticStripeReaderCardTypes", guidOf(0x528f2c5du, 0x2986u, 0x474fu, 0x84547ccd05928d5fuL)), out.ptr))
            out.value
        }
    
        val aamva: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIMagneticStripeReaderCardTypesStatics_8(factory("Windows.Devices.PointOfService.MagneticStripeReaderCardTypes", guidOf(0x528f2c5du, 0x2986u, 0x474fu, 0x84547ccd05928d5fuL)), out.ptr))
            out.value
        }
    
        val extendedBase: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIMagneticStripeReaderCardTypesStatics_9(factory("Windows.Devices.PointOfService.MagneticStripeReaderCardTypes", guidOf(0x528f2c5du, 0x2986u, 0x474fu, 0x84547ccd05928d5fuL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIMagneticStripeReaderEncryptionAlgorithmsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderEncryptionAlgorithmsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderEncryptionAlgorithmsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReaderEncryptionAlgorithms(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val none: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIMagneticStripeReaderEncryptionAlgorithmsStatics_6(factory("Windows.Devices.PointOfService.MagneticStripeReaderEncryptionAlgorithms", guidOf(0x53b57350u, 0xc3dbu, 0x4754u, 0x9c0041392374a109uL)), out.ptr))
            out.value
        }
    
        val tripleDesDukpt: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIMagneticStripeReaderEncryptionAlgorithmsStatics_7(factory("Windows.Devices.PointOfService.MagneticStripeReaderEncryptionAlgorithms", guidOf(0x53b57350u, 0xc3dbu, 0x4754u, 0x9c0041392374a109uL)), out.ptr))
            out.value
        }
    
        val extendedBase: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIMagneticStripeReaderEncryptionAlgorithmsStatics_8(factory("Windows.Devices.PointOfService.MagneticStripeReaderEncryptionAlgorithms", guidOf(0x53b57350u, 0xc3dbu, 0x4754u, 0x9c0041392374a109uL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIMagneticStripeReaderErrorOccurredEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderErrorOccurredEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderErrorOccurredEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderErrorOccurredEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderErrorOccurredEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderErrorOccurredEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReaderErrorOccurredEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val track1Status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMagneticStripeReaderErrorOccurredEventArgs_6(ptr, out.ptr))
        out.value
    }
    val track2Status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMagneticStripeReaderErrorOccurredEventArgs_7(ptr, out.ptr))
        out.value
    }
    val track3Status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMagneticStripeReaderErrorOccurredEventArgs_8(ptr, out.ptr))
        out.value
    }
    val track4Status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMagneticStripeReaderErrorOccurredEventArgs_9(ptr, out.ptr))
        out.value
    }
    val errorData: windows.devices.pointofservice.UnifiedPosErrorData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderErrorOccurredEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.UnifiedPosErrorData(it) }
    }
    val partialInputData: windows.devices.pointofservice.MagneticStripeReaderReport? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderErrorOccurredEventArgs_11(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.MagneticStripeReaderReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fedf95du, 0x2c84u, 0x41adu, 0xb778f2356a789ab1uL)
    }
}

object MagneticStripeReaderErrorReportingType {
    const val CardLevel: Int = 0
    const val TrackLevel: Int = 1
}

private fun abiIMagneticStripeReaderReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderReport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_7202(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_7203(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_7204(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_7202(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_7203(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_7204(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMagneticStripeReaderReport_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderReport_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderReport_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderReport_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReaderReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val cardType: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMagneticStripeReaderReport_6(ptr, out.ptr))
        out.value
    }
    val track1: windows.devices.pointofservice.MagneticStripeReaderTrackData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderReport_7(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.MagneticStripeReaderTrackData(it) }
    }
    val track2: windows.devices.pointofservice.MagneticStripeReaderTrackData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderReport_8(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.MagneticStripeReaderTrackData(it) }
    }
    val track3: windows.devices.pointofservice.MagneticStripeReaderTrackData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderReport_9(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.MagneticStripeReaderTrackData(it) }
    }
    val track4: windows.devices.pointofservice.MagneticStripeReaderTrackData? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderReport_10(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.MagneticStripeReaderTrackData(it) }
    }
    val properties: windows.devices.pointofservice.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderReport_11(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IMapView_String_String(it) }
    }
    val cardAuthenticationData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderReport_12(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val cardAuthenticationDataLength: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMagneticStripeReaderReport_13(ptr, out.ptr))
        out.value
    }
    val additionalSecurityInformation: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderReport_14(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a5b6047u, 0x99b0u, 0x4188u, 0xbef1eddf79f78fe6uL)
    }
}

object MagneticStripeReaderStatus {
    const val Unauthenticated: Int = 0
    const val Authenticated: Int = 1
    const val Extended: Int = 2
}

private fun abiIMagneticStripeReaderStatusUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderStatusUpdatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReaderStatusUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIMagneticStripeReaderStatusUpdatedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val extendedStatus: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMagneticStripeReaderStatusUpdatedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cc6bb0u, 0x3262u, 0x401du, 0x9e8ae80d6358906buL)
    }
}

private fun abiIMagneticStripeReaderTrackData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderTrackData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMagneticStripeReaderTrackData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReaderTrackData(ptr: COpaquePointer) : Inspectable(ptr) {
    val data: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderTrackData_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val discretionaryData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderTrackData_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val encryptedData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderTrackData_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x104cf671u, 0x4a9du, 0x446eu, 0xabc520402307ba36uL)
    }
}

object MagneticStripeReaderTrackErrorType {
    const val None: Int = 0
    const val StartSentinelError: Int = 1
    const val EndSentinelError: Int = 2
    const val ParityError: Int = 3
    const val LrcError: Int = 4
    const val Unknown: Int = -1
}

object MagneticStripeReaderTrackIds {
    const val None: Int = 0
    const val Track1: Int = 1
    const val Track2: Int = 2
    const val Track3: Int = 4
    const val Track4: Int = 8
}

private fun abiIMagneticStripeReaderVendorSpecificCardDataReceivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class MagneticStripeReaderVendorSpecificCardDataReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val report: windows.devices.pointofservice.MagneticStripeReaderReport? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMagneticStripeReaderVendorSpecificCardDataReceivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.MagneticStripeReaderReport(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf0a5514u, 0x59ccu, 0x4a60u, 0x99e899a53dace5aauL)
    }
}

object PosConnectionTypes {
    const val Local: Int = 1
    const val IP: Int = 2
    const val Bluetooth: Int = 4
    const val All: Int = -1
}

private fun abiIPosPrinter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ClaimedPosPrinter: CValue<GUID> get() = guidOf(0xb4476f95u, 0x355au, 0x503du, 0xb8441756c8cfda98uL)

private fun abiIPosPrinter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinter_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIPosPrinter_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPosPrinter2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinter2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPosPrinterStatics2_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

val IID_IAsyncOperation_PosPrinter: CValue<GUID> get() = guidOf(0x24f77ceu, 0x51c3u, 0x5afcu, 0x9f3024b3c0f3b25auL)

private fun abiIPosPrinterStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPosPrinterStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PosPrinter(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinter_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val capabilities: windows.devices.pointofservice.PosPrinterCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinter_7(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.PosPrinterCapabilities(it) }
    }
    val supportedCharacterSets: windows.devices.pointofservice.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinter_8(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_UInt32(it) }
    }
    val supportedTypeFaces: windows.devices.pointofservice.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinter_9(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_String(it) }
    }
    val status: windows.devices.pointofservice.PosPrinterStatus? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinter_10(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.PosPrinterStatus(it) }
    }
    suspend fun claimPrinterAsync(): windows.devices.pointofservice.ClaimedPosPrinter? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPosPrinter_11(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1eb0dc3u, 0x3c30u, 0x5eeau, 0x9fceefb398e0be34uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.ClaimedPosPrinter(it) }
            }
        }
    }
    suspend fun checkHealthAsync(level: Int): String {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPosPrinter_12(ptr, level, out.ptr))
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
    suspend fun getStatisticsAsync(statisticsCategories: Inspectable?): String {
        val operation = memScoped {
            val q0 = statisticsCategories?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPosPrinter_13(ptr, q0, out.ptr))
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
    fun onStatusUpdated(handler: (windows.devices.pointofservice.PosPrinter?, windows.devices.pointofservice.PosPrinterStatusUpdatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x20b0c66au, 0x5f41u, 0x5a32u, 0xb45a344f12e70a34uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.PosPrinter(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.PosPrinterStatusUpdatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val supportedBarcodeSymbologies: windows.devices.pointofservice.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinter2_6(query(this@PosPrinter.ptr, guidOf(0x248475e8u, 0x8b98u, 0x5517u, 0x8e48760e86f68987uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_UInt32(it) }
    }
    fun getFontProperty(typeface: String): windows.devices.pointofservice.PosPrinterFontProperty? = memScoped {
        val h0 = hstringOf(typeface)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinter2_7(query(this@PosPrinter.ptr, guidOf(0x248475e8u, 0x8b98u, 0x5517u, 0x8e48760e86f68987uL)), h0, out.ptr))
        out.value?.let { windows.devices.pointofservice.PosPrinterFontProperty(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6688(query(this@PosPrinter.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a03c10eu, 0x9a19u, 0x4a01u, 0x994f12dfad6adcbfuL)
        fun getDeviceSelector(connectionTypes: UInt): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPosPrinterStatics2_6(factory("Windows.Devices.PointOfService.PosPrinter", guidOf(0xeecd2c1cu, 0xb0d0u, 0x42e7u, 0xb137b89b16244d41uL)), connectionTypes, out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun getDefaultAsync(): windows.devices.pointofservice.PosPrinter? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPosPrinterStatics_6(factory("Windows.Devices.PointOfService.PosPrinter", guidOf(0x8ce0d4eau, 0x132fu, 0x4cdfu, 0xa64a2d0d7c96a85buL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5e8dbbc8u, 0x8b60u, 0x5881u, 0x8b6ef699b4949dbauL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.PosPrinter(it) }
                }
            }
        }
    
        suspend fun fromIdAsync(deviceId: String): windows.devices.pointofservice.PosPrinter? {
            val operation = memScoped {
                val h0 = hstringOf(deviceId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPosPrinterStatics_7(factory("Windows.Devices.PointOfService.PosPrinter", guidOf(0x8ce0d4eau, 0x132fu, 0x4cdfu, 0xa64a2d0d7c96a85buL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5e8dbbc8u, 0x8b60u, 0x5881u, 0x8b6ef699b4949dbauL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.pointofservice.PosPrinter(it) }
                }
            }
        }
    
        fun getDeviceSelector(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPosPrinterStatics_8(factory("Windows.Devices.PointOfService.PosPrinter", guidOf(0x8ce0d4eau, 0x132fu, 0x4cdfu, 0xa64a2d0d7c96a85buL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object PosPrinterAlignment {
    const val Left: Int = 0
    const val Center: Int = 1
    const val Right: Int = 2
}

object PosPrinterBarcodeTextPosition {
    const val None: Int = 0
    const val Above: Int = 1
    const val Below: Int = 2
}

private fun abiIPosPrinterCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCapabilities_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCapabilities_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCapabilities_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCapabilities_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCapabilities_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PosPrinterCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val powerReportingType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPosPrinterCapabilities_6(ptr, out.ptr))
        out.value
    }
    val isStatisticsReportingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStatisticsUpdatingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterCapabilities_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val defaultCharacterSet: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPosPrinterCapabilities_9(ptr, out.ptr))
        out.value
    }
    val hasCoverSensor: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterCapabilities_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val canMapCharacterSet: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterCapabilities_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isTransactionSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterCapabilities_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val receipt: windows.devices.pointofservice.ReceiptPrinterCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinterCapabilities_13(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.ReceiptPrinterCapabilities(it) }
    }
    val slip: windows.devices.pointofservice.SlipPrinterCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinterCapabilities_14(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.SlipPrinterCapabilities(it) }
    }
    val journal: windows.devices.pointofservice.JournalPrinterCapabilities? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinterCapabilities_15(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.JournalPrinterCapabilities(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcde95721u, 0x4380u, 0x4985u, 0xadc539db30cd93bcuL)
    }
}

object PosPrinterCartridgeSensors {
    const val None: Int = 0
    const val Removed: Int = 1
    const val Empty: Int = 2
    const val HeadCleaning: Int = 4
    const val NearEnd: Int = 8
}

private fun abiIPosPrinterCharacterSetIdsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCharacterSetIdsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterCharacterSetIdsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PosPrinterCharacterSetIds(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val utf16LE: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIPosPrinterCharacterSetIdsStatics_6(factory("Windows.Devices.PointOfService.PosPrinterCharacterSetIds", guidOf(0x5c709effu, 0x709au, 0x4fe7u, 0xb21506a748a38b39uL)), out.ptr))
            out.value
        }
    
        val ascii: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIPosPrinterCharacterSetIdsStatics_7(factory("Windows.Devices.PointOfService.PosPrinterCharacterSetIds", guidOf(0x5c709effu, 0x709au, 0x4fe7u, 0xb21506a748a38b39uL)), out.ptr))
            out.value
        }
    
        val ansi: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIPosPrinterCharacterSetIdsStatics_8(factory("Windows.Devices.PointOfService.PosPrinterCharacterSetIds", guidOf(0x5c709effu, 0x709au, 0x4fe7u, 0xb21506a748a38b39uL)), out.ptr))
            out.value
        }
    
    }
}

object PosPrinterColorCapabilities {
    const val None: Int = 0
    const val Primary: Int = 1
    const val Custom1: Int = 2
    const val Custom2: Int = 4
    const val Custom3: Int = 8
    const val Custom4: Int = 16
    const val Custom5: Int = 32
    const val Custom6: Int = 64
    const val Cyan: Int = 128
    const val Magenta: Int = 256
    const val Yellow: Int = 512
    const val Full: Int = 1024
}

object PosPrinterColorCartridge {
    const val Unknown: Int = 0
    const val Primary: Int = 1
    const val Custom1: Int = 2
    const val Custom2: Int = 3
    const val Custom3: Int = 4
    const val Custom4: Int = 5
    const val Custom5: Int = 6
    const val Custom6: Int = 7
    const val Cyan: Int = 8
    const val Magenta: Int = 9
    const val Yellow: Int = 10
}

private fun abiIPosPrinterFontProperty_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterFontProperty_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SizeUInt32: CValue<GUID> get() = guidOf(0x88668930u, 0xae66u, 0x5dc9u, 0xb9a5ccaba0735111uL)

data class SizeUInt32(val width: UInt, val height: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<UIntVar>(memory, 0L).value = width
        fieldAt<UIntVar>(memory, 4L).value = height
    }

    companion object {
        fun read(memory: COpaquePointer): SizeUInt32 = SizeUInt32(fieldAt<UIntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

class IVectorView_SizeUInt32(ptr: COpaquePointer) : ComVector<windows.devices.pointofservice.SizeUInt32>(ptr) {
    override operator fun get(index: UInt): windows.devices.pointofservice.SizeUInt32 = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIVectorView_1_6_6677(ptr, index, out))
        windows.devices.pointofservice.SizeUInt32.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6678(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88668930u, 0xae66u, 0x5dc9u, 0xb9a5ccaba0735111uL)
    }
}

private fun abiIPosPrinterFontProperty_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PosPrinterFontProperty(ptr: COpaquePointer) : Inspectable(ptr) {
    val typeFace: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinterFontProperty_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isScalableToAnySize: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterFontProperty_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val characterSizes: windows.devices.pointofservice.IVectorView_SizeUInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinterFontProperty_8(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_SizeUInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7f4e93au, 0xf8acu, 0x5f04u, 0x84d229b16d8a633cuL)
    }
}

object PosPrinterLineDirection {
    const val Horizontal: Int = 0
    const val Vertical: Int = 1
}

object PosPrinterLineStyle {
    const val SingleSolid: Int = 0
    const val DoubleSolid: Int = 1
    const val Broken: Int = 2
    const val Chain: Int = 3
}

object PosPrinterMapMode {
    const val Dots: Int = 0
    const val Twips: Int = 1
    const val English: Int = 2
    const val Metric: Int = 3
}

object PosPrinterMarkFeedCapabilities {
    const val None: Int = 0
    const val ToTakeUp: Int = 1
    const val ToCutter: Int = 2
    const val ToCurrentTopOfForm: Int = 4
    const val ToNextTopOfForm: Int = 8
}

object PosPrinterMarkFeedKind {
    const val ToTakeUp: Int = 0
    const val ToCutter: Int = 1
    const val ToCurrentTopOfForm: Int = 2
    const val ToNextTopOfForm: Int = 3
}

private fun abiIPosPrinterPrintOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPosPrinterPrintOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPosPrinterPrintOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPosPrinterPrintOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPosPrinterPrintOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_17(self: COpaquePointer?, a0: UByte): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPosPrinterPrintOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_19(self: COpaquePointer?, a0: UByte): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPosPrinterPrintOptions_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_21(self: COpaquePointer?, a0: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPosPrinterPrintOptions_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_23(self: COpaquePointer?, a0: UByte): Int = method(self, 23).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPosPrinterPrintOptions_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPosPrinterPrintOptions_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_27(self: COpaquePointer?, a0: UByte): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPosPrinterPrintOptions_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_29(self: COpaquePointer?, a0: Int): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPosPrinterPrintOptions_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterPrintOptions_31(self: COpaquePointer?, a0: UInt): Int = method(self, 31).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PosPrinterPrintOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.PointOfService.PosPrinterPrintOptions"))
    var typeFace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinterPrintOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPosPrinterPrintOptions_7(ptr, h0))
        }
    var characterHeight: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPosPrinterPrintOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_9(ptr, value))
        }
    var bold: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterPrintOptions_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    var italic: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterPrintOptions_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var underline: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterPrintOptions_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_15(ptr, (if (value) 1 else 0).toUByte()))
        }
    var reverseVideo: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterPrintOptions_16(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_17(ptr, (if (value) 1 else 0).toUByte()))
        }
    var strikethrough: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterPrintOptions_18(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_19(ptr, (if (value) 1 else 0).toUByte()))
        }
    var superscript: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterPrintOptions_20(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_21(ptr, (if (value) 1 else 0).toUByte()))
        }
    var subscript: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterPrintOptions_22(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_23(ptr, (if (value) 1 else 0).toUByte()))
        }
    var doubleWide: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterPrintOptions_24(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_25(ptr, (if (value) 1 else 0).toUByte()))
        }
    var doubleHigh: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPosPrinterPrintOptions_26(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_27(ptr, (if (value) 1 else 0).toUByte()))
        }
    var alignment: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPosPrinterPrintOptions_28(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_29(ptr, value))
        }
    var characterSet: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPosPrinterPrintOptions_30(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPosPrinterPrintOptions_31(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa2e16fdu, 0x1d02u, 0x5a58u, 0x9d59bfcde76fde86uL)
    }
}

object PosPrinterPrintSide {
    const val Unknown: Int = 0
    const val Side1: Int = 1
    const val Side2: Int = 2
}

class PosPrinterReleaseDeviceRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2bcba359u, 0x1cefu, 0x40b2u, 0x9ecbf927f856ae3cuL)
    }
}

object PosPrinterRotation {
    const val Normal: Int = 0
    const val Right90: Int = 1
    const val Left90: Int = 2
    const val Rotate180: Int = 3
}

object PosPrinterRuledLineCapabilities {
    const val None: Int = 0
    const val Horizontal: Int = 1
    const val Vertical: Int = 2
}

private fun abiIPosPrinterStatus_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPosPrinterStatus_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PosPrinterStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    val statusKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPosPrinterStatus_6(ptr, out.ptr))
        out.value
    }
    val extendedStatus: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIPosPrinterStatus_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1f0c730u, 0xda40u, 0x4328u, 0xbf765156fa33b747uL)
    }
}

object PosPrinterStatusKind {
    const val Online: Int = 0
    const val Off: Int = 1
    const val Offline: Int = 2
    const val OffOrOffline: Int = 3
    const val Extended: Int = 4
}

private fun abiIPosPrinterStatusUpdatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PosPrinterStatusUpdatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: windows.devices.pointofservice.PosPrinterStatus? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPosPrinterStatusUpdatedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.PosPrinterStatus(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2edb87dfu, 0x13a6u, 0x428du, 0xba81b0e7c3e5a3cduL)
    }
}

private fun abiIReceiptPrintJob_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIReceiptPrintJob_7(self: COpaquePointer?, a0: Double): Int = method(self, 7).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIReceiptPrintJob_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReceiptPrintJob2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIReceiptPrintJob2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIReceiptPrintJob2_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIReceiptPrintJob2_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ReceiptPrintJob(ptr: COpaquePointer) : Inspectable(ptr) {
    fun markFeed(kind: Int): Unit = memScoped {
        checkHresult(abiIReceiptPrintJob_6(ptr, kind))
        Unit
    }
    fun cutPaper(percentage: Double): Unit = memScoped {
        checkHresult(abiIReceiptPrintJob_7(ptr, percentage))
        Unit
    }
    fun cutPaper(): Unit = memScoped {
        checkHresult(abiIReceiptPrintJob_8(ptr))
        Unit
    }
    fun stampPaper(): Unit = memScoped {
        checkHresult(abiIReceiptPrintJob2_6(query(this@ReceiptPrintJob.ptr, guidOf(0xcbc12e3u, 0x9e29u, 0x5179u, 0xbcd81811d3b9a10euL))))
        Unit
    }
    fun print(data: String, printOptions: windows.devices.pointofservice.PosPrinterPrintOptions?): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIReceiptPrintJob2_7(query(this@ReceiptPrintJob.ptr, guidOf(0xcbc12e3u, 0x9e29u, 0x5179u, 0xbcd81811d3b9a10euL)), h0, printOptions?.ptr))
        Unit
    }
    fun feedPaperByLine(lineCount: Int): Unit = memScoped {
        checkHresult(abiIReceiptPrintJob2_8(query(this@ReceiptPrintJob.ptr, guidOf(0xcbc12e3u, 0x9e29u, 0x5179u, 0xbcd81811d3b9a10euL)), lineCount))
        Unit
    }
    fun feedPaperByMapModeUnit(distance: Int): Unit = memScoped {
        checkHresult(abiIReceiptPrintJob2_9(query(this@ReceiptPrintJob.ptr, guidOf(0xcbc12e3u, 0x9e29u, 0x5179u, 0xbcd81811d3b9a10euL)), distance))
        Unit
    }
    fun setBarcodeRotation(value0: Int): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_6(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), value0))
        Unit
    }
    fun setPrintRotation(value0: Int, includeBitmaps: Boolean): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_7(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), value0, (if (includeBitmaps) 1 else 0).toUByte()))
        Unit
    }
    fun setPrintArea(value0: windows.foundation.Rect): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        value0.write(s0)
        checkHresult(abiIReceiptOrSlipJob_8(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), byValue(s0, 16L)))
        Unit
    }
    fun setBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_9(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), bitmapNumber, bitmap?.ptr, alignment))
        Unit
    }
    fun setBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_10(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), bitmapNumber, bitmap?.ptr, alignment, width))
        Unit
    }
    fun setCustomAlignedBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_11(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), bitmapNumber, bitmap?.ptr, alignmentDistance))
        Unit
    }
    fun setCustomAlignedBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_12(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), bitmapNumber, bitmap?.ptr, alignmentDistance, width))
        Unit
    }
    fun printSavedBitmap(bitmapNumber: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_13(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), bitmapNumber))
        Unit
    }
    fun drawRuledLine(positionList: String, lineDirection: Int, lineWidth: UInt, lineStyle: Int, lineColor: UInt): Unit = memScoped {
        val h0 = hstringOf(positionList)
        checkHresult(abiIReceiptOrSlipJob_14(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), h0, lineDirection, lineWidth, lineStyle, lineColor))
        Unit
    }
    fun printBarcode(data: String, symbology: UInt, height: UInt, width: UInt, textPosition: Int, alignment: Int): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIReceiptOrSlipJob_15(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), h0, symbology, height, width, textPosition, alignment))
        Unit
    }
    fun printBarcodeCustomAlign(data: String, symbology: UInt, height: UInt, width: UInt, textPosition: Int, alignmentDistance: UInt): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIReceiptOrSlipJob_16(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), h0, symbology, height, width, textPosition, alignmentDistance))
        Unit
    }
    fun printBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_17(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), bitmap?.ptr, alignment))
        Unit
    }
    fun printBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_18(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), bitmap?.ptr, alignment, width))
        Unit
    }
    fun printCustomAlignedBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_19(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), bitmap?.ptr, alignmentDistance))
        Unit
    }
    fun printCustomAlignedBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_20(query(this@ReceiptPrintJob.ptr, guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)), bitmap?.ptr, alignmentDistance, width))
        Unit
    }
    fun print(data: String): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIPosPrinterJob_6(query(this@ReceiptPrintJob.ptr, guidOf(0x9a94005cu, 0x615u, 0x4591u, 0xa58f30f87edfe2e4uL)), h0))
        Unit
    }
    fun printLine(data: String): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIPosPrinterJob_7(query(this@ReceiptPrintJob.ptr, guidOf(0x9a94005cu, 0x615u, 0x4591u, 0xa58f30f87edfe2e4uL)), h0))
        Unit
    }
    fun printLine(): Unit = memScoped {
        checkHresult(abiIPosPrinterJob_8(query(this@ReceiptPrintJob.ptr, guidOf(0x9a94005cu, 0x615u, 0x4591u, 0xa58f30f87edfe2e4uL))))
        Unit
    }
    suspend fun executeAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPosPrinterJob_9(query(this@ReceiptPrintJob.ptr, guidOf(0x9a94005cu, 0x615u, 0x4591u, 0xa58f30f87edfe2e4uL)), out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0xaa96066eu, 0xacadu, 0x4b79u, 0x9d0fc0cfc08dc77buL)
    }
}

private fun abiIReceiptPrinterCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReceiptPrinterCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReceiptPrinterCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReceiptPrinterCapabilities2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReceiptPrinterCapabilities2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReceiptPrinterCapabilities2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReceiptPrinterCapabilities2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReceiptPrinterCapabilities2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIReceiptPrinterCapabilities2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ReceiptPrinterCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val canCutPaper: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReceiptPrinterCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isStampSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReceiptPrinterCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val markFeedCapabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReceiptPrinterCapabilities_8(ptr, out.ptr))
        out.value
    }
    val isReverseVideoSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReceiptPrinterCapabilities2_6(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x20030638u, 0x8a2cu, 0x55acu, 0x9a7b7576d8869e99uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isStrikethroughSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReceiptPrinterCapabilities2_7(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x20030638u, 0x8a2cu, 0x55acu, 0x9a7b7576d8869e99uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isSuperscriptSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReceiptPrinterCapabilities2_8(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x20030638u, 0x8a2cu, 0x55acu, 0x9a7b7576d8869e99uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isSubscriptSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReceiptPrinterCapabilities2_9(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x20030638u, 0x8a2cu, 0x55acu, 0x9a7b7576d8869e99uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isReversePaperFeedByLineSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReceiptPrinterCapabilities2_10(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x20030638u, 0x8a2cu, 0x55acu, 0x9a7b7576d8869e99uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isReversePaperFeedByMapModeUnitSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIReceiptPrinterCapabilities2_11(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x20030638u, 0x8a2cu, 0x55acu, 0x9a7b7576d8869e99uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isBarcodeSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_6(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isBitmapSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_7(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isLeft90RotationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_8(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isRight90RotationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_9(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val is180RotationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_10(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPrintAreaSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_11(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val ruledLineCapabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_12(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value
    }
    val supportedBarcodeRotations: windows.devices.pointofservice.IVectorView_PosPrinterRotation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_13(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_PosPrinterRotation(it) }
    }
    val supportedBitmapRotations: windows.devices.pointofservice.IVectorView_PosPrinterRotation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_14(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_PosPrinterRotation(it) }
    }
    val isPrinterPresent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_6(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDualColorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_7(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val colorCartridgeCapabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_8(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value
    }
    val cartridgeSensors: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_9(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value
    }
    val isBoldSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_10(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isItalicSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_11(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isUnderlineSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_12(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleHighPrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_13(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleWidePrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_14(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleHighDoubleWidePrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_15(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPaperEmptySensorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_16(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPaperNearEndSensorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_17(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val supportedCharactersPerLine: windows.devices.pointofservice.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_18(query(this@ReceiptPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb8f0b58fu, 0x51a8u, 0x43fcu, 0x9bd58de272a6415buL)
    }
}

private fun abiISlipPrintJob_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISlipPrintJob_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISlipPrintJob_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class SlipPrintJob(ptr: COpaquePointer) : Inspectable(ptr) {
    fun print(data: String, printOptions: windows.devices.pointofservice.PosPrinterPrintOptions?): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiISlipPrintJob_6(query(this@SlipPrintJob.ptr, guidOf(0x5d88f95du, 0x6131u, 0x5a4bu, 0xb7d58ef2da7b4165uL)), h0, printOptions?.ptr))
        Unit
    }
    fun feedPaperByLine(lineCount: Int): Unit = memScoped {
        checkHresult(abiISlipPrintJob_7(query(this@SlipPrintJob.ptr, guidOf(0x5d88f95du, 0x6131u, 0x5a4bu, 0xb7d58ef2da7b4165uL)), lineCount))
        Unit
    }
    fun feedPaperByMapModeUnit(distance: Int): Unit = memScoped {
        checkHresult(abiISlipPrintJob_8(query(this@SlipPrintJob.ptr, guidOf(0x5d88f95du, 0x6131u, 0x5a4bu, 0xb7d58ef2da7b4165uL)), distance))
        Unit
    }
    fun setBarcodeRotation(value0: Int): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_6(ptr, value0))
        Unit
    }
    fun setPrintRotation(value0: Int, includeBitmaps: Boolean): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_7(ptr, value0, (if (includeBitmaps) 1 else 0).toUByte()))
        Unit
    }
    fun setPrintArea(value0: windows.foundation.Rect): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        value0.write(s0)
        checkHresult(abiIReceiptOrSlipJob_8(ptr, byValue(s0, 16L)))
        Unit
    }
    fun setBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_9(ptr, bitmapNumber, bitmap?.ptr, alignment))
        Unit
    }
    fun setBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_10(ptr, bitmapNumber, bitmap?.ptr, alignment, width))
        Unit
    }
    fun setCustomAlignedBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_11(ptr, bitmapNumber, bitmap?.ptr, alignmentDistance))
        Unit
    }
    fun setCustomAlignedBitmap(bitmapNumber: UInt, bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_12(ptr, bitmapNumber, bitmap?.ptr, alignmentDistance, width))
        Unit
    }
    fun printSavedBitmap(bitmapNumber: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_13(ptr, bitmapNumber))
        Unit
    }
    fun drawRuledLine(positionList: String, lineDirection: Int, lineWidth: UInt, lineStyle: Int, lineColor: UInt): Unit = memScoped {
        val h0 = hstringOf(positionList)
        checkHresult(abiIReceiptOrSlipJob_14(ptr, h0, lineDirection, lineWidth, lineStyle, lineColor))
        Unit
    }
    fun printBarcode(data: String, symbology: UInt, height: UInt, width: UInt, textPosition: Int, alignment: Int): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIReceiptOrSlipJob_15(ptr, h0, symbology, height, width, textPosition, alignment))
        Unit
    }
    fun printBarcodeCustomAlign(data: String, symbology: UInt, height: UInt, width: UInt, textPosition: Int, alignmentDistance: UInt): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIReceiptOrSlipJob_16(ptr, h0, symbology, height, width, textPosition, alignmentDistance))
        Unit
    }
    fun printBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_17(ptr, bitmap?.ptr, alignment))
        Unit
    }
    fun printBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignment: Int, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_18(ptr, bitmap?.ptr, alignment, width))
        Unit
    }
    fun printCustomAlignedBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_19(ptr, bitmap?.ptr, alignmentDistance))
        Unit
    }
    fun printCustomAlignedBitmap(bitmap: windows.graphics.imaging.BitmapFrame?, alignmentDistance: UInt, width: UInt): Unit = memScoped {
        checkHresult(abiIReceiptOrSlipJob_20(ptr, bitmap?.ptr, alignmentDistance, width))
        Unit
    }
    fun print(data: String): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIPosPrinterJob_6(query(this@SlipPrintJob.ptr, guidOf(0x9a94005cu, 0x615u, 0x4591u, 0xa58f30f87edfe2e4uL)), h0))
        Unit
    }
    fun printLine(data: String): Unit = memScoped {
        val h0 = hstringOf(data)
        checkHresult(abiIPosPrinterJob_7(query(this@SlipPrintJob.ptr, guidOf(0x9a94005cu, 0x615u, 0x4591u, 0xa58f30f87edfe2e4uL)), h0))
        Unit
    }
    fun printLine(): Unit = memScoped {
        checkHresult(abiIPosPrinterJob_8(query(this@SlipPrintJob.ptr, guidOf(0x9a94005cu, 0x615u, 0x4591u, 0xa58f30f87edfe2e4uL))))
        Unit
    }
    suspend fun executeAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPosPrinterJob_9(query(this@SlipPrintJob.ptr, guidOf(0x9a94005cu, 0x615u, 0x4591u, 0xa58f30f87edfe2e4uL)), out.ptr))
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
        val IID: CValue<GUID> get() = guidOf(0x532199beu, 0xc8c3u, 0x4dc2u, 0x89e95c4a37b34ddcuL)
    }
}

private fun abiISlipPrinterCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISlipPrinterCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISlipPrinterCapabilities2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISlipPrinterCapabilities2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISlipPrinterCapabilities2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISlipPrinterCapabilities2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISlipPrinterCapabilities2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISlipPrinterCapabilities2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SlipPrinterCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val isFullLengthSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISlipPrinterCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isBothSidesPrintingSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISlipPrinterCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isReverseVideoSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISlipPrinterCapabilities2_6(query(this@SlipPrinterCapabilities.ptr, guidOf(0x6ff89671u, 0x2d1au, 0x5000u, 0x87c2b0851bfdf07euL)), out.ptr))
        out.value.toInt() != 0
    }
    val isStrikethroughSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISlipPrinterCapabilities2_7(query(this@SlipPrinterCapabilities.ptr, guidOf(0x6ff89671u, 0x2d1au, 0x5000u, 0x87c2b0851bfdf07euL)), out.ptr))
        out.value.toInt() != 0
    }
    val isSuperscriptSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISlipPrinterCapabilities2_8(query(this@SlipPrinterCapabilities.ptr, guidOf(0x6ff89671u, 0x2d1au, 0x5000u, 0x87c2b0851bfdf07euL)), out.ptr))
        out.value.toInt() != 0
    }
    val isSubscriptSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISlipPrinterCapabilities2_9(query(this@SlipPrinterCapabilities.ptr, guidOf(0x6ff89671u, 0x2d1au, 0x5000u, 0x87c2b0851bfdf07euL)), out.ptr))
        out.value.toInt() != 0
    }
    val isReversePaperFeedByLineSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISlipPrinterCapabilities2_10(query(this@SlipPrinterCapabilities.ptr, guidOf(0x6ff89671u, 0x2d1au, 0x5000u, 0x87c2b0851bfdf07euL)), out.ptr))
        out.value.toInt() != 0
    }
    val isReversePaperFeedByMapModeUnitSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISlipPrinterCapabilities2_11(query(this@SlipPrinterCapabilities.ptr, guidOf(0x6ff89671u, 0x2d1au, 0x5000u, 0x87c2b0851bfdf07euL)), out.ptr))
        out.value.toInt() != 0
    }
    val isBarcodeSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_6(query(this@SlipPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isBitmapSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_7(query(this@SlipPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isLeft90RotationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_8(query(this@SlipPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isRight90RotationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_9(query(this@SlipPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val is180RotationSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_10(query(this@SlipPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPrintAreaSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_11(query(this@SlipPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value.toInt() != 0
    }
    val ruledLineCapabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_12(query(this@SlipPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value
    }
    val supportedBarcodeRotations: windows.devices.pointofservice.IVectorView_PosPrinterRotation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_13(query(this@SlipPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_PosPrinterRotation(it) }
    }
    val supportedBitmapRotations: windows.devices.pointofservice.IVectorView_PosPrinterRotation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommonReceiptSlipCapabilities_14(query(this@SlipPrinterCapabilities.ptr, guidOf(0x9286b8bu, 0x9873u, 0x4d05u, 0xbfbe4727a6038f69uL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_PosPrinterRotation(it) }
    }
    val isPrinterPresent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_6(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDualColorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_7(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val colorCartridgeCapabilities: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_8(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value
    }
    val cartridgeSensors: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_9(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value
    }
    val isBoldSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_10(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isItalicSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_11(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isUnderlineSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_12(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleHighPrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_13(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleWidePrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_14(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isDoubleHighDoubleWidePrintSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_15(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPaperEmptySensorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_16(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val isPaperNearEndSensorSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_17(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    val supportedCharactersPerLine: windows.devices.pointofservice.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICommonPosPrintStationCapabilities_18(query(this@SlipPrinterCapabilities.ptr, guidOf(0xde5b52cau, 0xe02eu, 0x40e9u, 0x9e5e1b488e6aacfcuL)), out.ptr))
        out.value?.let { windows.devices.pointofservice.IVectorView_UInt32(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99b16399u, 0x488cu, 0x4157u, 0x8ac29f57f708d3dbuL)
    }
}

private fun abiIUnifiedPosErrorData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUnifiedPosErrorData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUnifiedPosErrorData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUnifiedPosErrorData_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUnifiedPosErrorDataFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3.toInt(), address(a4))

class UnifiedPosErrorData(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(message: String, severity: Int, reason: Int, extendedReason: UInt) : this(newUnifiedPosErrorData0(message, severity, reason, extendedReason))
    val message: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUnifiedPosErrorData_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val severity: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUnifiedPosErrorData_7(ptr, out.ptr))
        out.value
    }
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUnifiedPosErrorData_8(ptr, out.ptr))
        out.value
    }
    val extendedReason: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUnifiedPosErrorData_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b998c3au, 0x555cu, 0x4889u, 0x8ed8c599bb3a712auL)
    }
}

private fun newUnifiedPosErrorData0(message: String, severity: Int, reason: Int, extendedReason: UInt): COpaquePointer = memScoped {
    val h0 = hstringOf(message)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUnifiedPosErrorDataFactory_6(factory("Windows.Devices.PointOfService.UnifiedPosErrorData", guidOf(0x4b982551u, 0x1ffeu, 0x451bu, 0xa36863e0ce465f5auL)), h0, severity, reason, extendedReason, out.ptr))
    out.value!!
}

object UnifiedPosErrorReason {
    const val UnknownErrorReason: Int = 0
    const val NoService: Int = 1
    const val Disabled: Int = 2
    const val Illegal: Int = 3
    const val NoHardware: Int = 4
    const val Closed: Int = 5
    const val Offline: Int = 6
    const val Failure: Int = 7
    const val Timeout: Int = 8
    const val Busy: Int = 9
    const val Extended: Int = 10
}

object UnifiedPosErrorSeverity {
    const val UnknownErrorSeverity: Int = 0
    const val Warning: Int = 1
    const val Recoverable: Int = 2
    const val Unrecoverable: Int = 3
    const val AssistanceRequired: Int = 4
    const val Fatal: Int = 5
}

object UnifiedPosHealthCheckLevel {
    const val UnknownHealthCheckLevel: Int = 0
    const val POSInternal: Int = 1
    const val External: Int = 2
    const val Interactive: Int = 3
}

object UnifiedPosPowerReportingType {
    const val UnknownPowerReportingType: Int = 0
    const val Standard: Int = 1
    const val Advanced: Int = 2
}

