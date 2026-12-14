@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.pointofservice.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBarcodeScannerDisableScannerRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerDisableScannerRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerDisableScannerRequest2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBarcodeScannerDisableScannerRequest2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class BarcodeScannerDisableScannerRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerDisableScannerRequest_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerDisableScannerRequest_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerDisableScannerRequest2_6(query(this@BarcodeScannerDisableScannerRequest.ptr, guidOf(0xccdfe625u, 0x65c3u, 0x4cccu, 0xb457f39c7a9ea60duL)), reason, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int, failedReasonDescription: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(failedReasonDescription)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerDisableScannerRequest2_7(query(this@BarcodeScannerDisableScannerRequest.ptr, guidOf(0xccdfe625u, 0x65c3u, 0x4cccu, 0xb457f39c7a9ea60duL)), reason, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88ecf7c0u, 0x37b9u, 0x4275u, 0x8e77c8e52ae5a9c8uL)
    }
}

private fun abiIBarcodeScannerDisableScannerRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerDisableScannerRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerDisableScannerRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.devices.pointofservice.provider.BarcodeScannerDisableScannerRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerDisableScannerRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerDisableScannerRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerDisableScannerRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7006e142u, 0xe802u, 0x46f5u, 0xb604352a15ce9232uL)
    }
}

private fun abiIBarcodeScannerEnableScannerRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerEnableScannerRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerEnableScannerRequest2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBarcodeScannerEnableScannerRequest2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class BarcodeScannerEnableScannerRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerEnableScannerRequest_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerEnableScannerRequest_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerEnableScannerRequest2_6(query(this@BarcodeScannerEnableScannerRequest.ptr, guidOf(0x71a4f2a8u, 0x9905u, 0x41acu, 0x9121b645916a84a1uL)), reason, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int, failedReasonDescription: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(failedReasonDescription)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerEnableScannerRequest2_7(query(this@BarcodeScannerEnableScannerRequest.ptr, guidOf(0x71a4f2a8u, 0x9905u, 0x41acu, 0x9121b645916a84a1uL)), reason, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0b3e9bau, 0x816au, 0x452bu, 0xbd77b7e453ec446duL)
    }
}

private fun abiIBarcodeScannerEnableScannerRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerEnableScannerRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerEnableScannerRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.devices.pointofservice.provider.BarcodeScannerEnableScannerRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerEnableScannerRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerEnableScannerRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerEnableScannerRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x956c9419u, 0x7b4eu, 0x4451u, 0x8c418e10cfbc5b41uL)
    }
}

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIBarcodeScannerFrameReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerFrameReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_BarcodeScannerVideoFrame: CValue<GUID> get() = guidOf(0x33e8319bu, 0x2bd5u, 0x502eu, 0x96f46465456ca13auL)

private fun abiIBarcodeScannerFrameReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerFrameReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_7322(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class BarcodeScannerFrameReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun startAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerFrameReader_6(ptr, out.ptr))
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
    suspend fun stopAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerFrameReader_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun tryAcquireLatestFrameAsync(): windows.devices.pointofservice.provider.BarcodeScannerVideoFrame? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerFrameReader_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2004d87fu, 0x6e77u, 0x5658u, 0x909292a3f1cce4c4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerVideoFrame(it) }
            }
        }
    }
    val connection: windows.devices.pointofservice.provider.BarcodeScannerProviderConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerFrameReader_9(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerProviderConnection(it) }
    }
    fun onFrameArrived(handler: (windows.devices.pointofservice.provider.BarcodeScannerFrameReader?, windows.devices.pointofservice.provider.BarcodeScannerFrameReaderFrameArrivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x730d5c4au, 0x54e7u, 0x57ddu, 0xaaa208527518c449uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.provider.BarcodeScannerFrameReader(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.provider.BarcodeScannerFrameReaderFrameArrivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_7322(query(this@BarcodeScannerFrameReader.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdbc72b07u, 0x64c3u, 0x482bu, 0x93c865fb33c22208uL)
    }
}

private fun abiIBarcodeScannerFrameReaderFrameArrivedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerFrameReaderFrameArrivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerFrameReaderFrameArrivedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0bbd604u, 0x54fdu, 0x436du, 0x8629712e787223dduL)
    }
}

private fun abiIBarcodeScannerGetSymbologyAttributesRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerGetSymbologyAttributesRequest_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBarcodeScannerGetSymbologyAttributesRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerGetSymbologyAttributesRequest2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBarcodeScannerGetSymbologyAttributesRequest2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class BarcodeScannerGetSymbologyAttributesRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val symbology: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarcodeScannerGetSymbologyAttributesRequest_6(ptr, out.ptr))
        out.value
    }
    suspend fun reportCompletedAsync(attributes: windows.devices.pointofservice.BarcodeSymbologyAttributes?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerGetSymbologyAttributesRequest_7(ptr, attributes?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerGetSymbologyAttributesRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerGetSymbologyAttributesRequest2_6(query(this@BarcodeScannerGetSymbologyAttributesRequest.ptr, guidOf(0x6a6a2b13u, 0x75a8u, 0x49fbu, 0xb852bfb93d760af7uL)), reason, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int, failedReasonDescription: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(failedReasonDescription)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerGetSymbologyAttributesRequest2_7(query(this@BarcodeScannerGetSymbologyAttributesRequest.ptr, guidOf(0x6a6a2b13u, 0x75a8u, 0x49fbu, 0xb852bfb93d760af7uL)), reason, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9774c46au, 0x58e4u, 0x4c5fu, 0xb8e9e41467632700uL)
    }
}

private fun abiIBarcodeScannerGetSymbologyAttributesRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerGetSymbologyAttributesRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerGetSymbologyAttributesRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.devices.pointofservice.provider.BarcodeScannerGetSymbologyAttributesRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerGetSymbologyAttributesRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerGetSymbologyAttributesRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerGetSymbologyAttributesRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f89de3eu, 0xfb5du, 0x493cu, 0xb402356b24d574a6uL)
    }
}

private fun abiIBarcodeScannerHideVideoPreviewRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerHideVideoPreviewRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerHideVideoPreviewRequest2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBarcodeScannerHideVideoPreviewRequest2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class BarcodeScannerHideVideoPreviewRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerHideVideoPreviewRequest_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerHideVideoPreviewRequest_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerHideVideoPreviewRequest2_6(query(this@BarcodeScannerHideVideoPreviewRequest.ptr, guidOf(0x7e28435du, 0x9814u, 0x431du, 0xa2f2d6248c5ad4b5uL)), reason, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int, failedReasonDescription: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(failedReasonDescription)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerHideVideoPreviewRequest2_7(query(this@BarcodeScannerHideVideoPreviewRequest.ptr, guidOf(0x7e28435du, 0x9814u, 0x431du, 0xa2f2d6248c5ad4b5uL)), reason, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa4ebe7fu, 0x6670u, 0x40e1u, 0xb90bbb10d8d425fauL)
    }
}

private fun abiIBarcodeScannerHideVideoPreviewRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerHideVideoPreviewRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerHideVideoPreviewRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.devices.pointofservice.provider.BarcodeScannerHideVideoPreviewRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerHideVideoPreviewRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerHideVideoPreviewRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerHideVideoPreviewRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x16a281fcu, 0xd6beu, 0x4bc7u, 0x9df133741f3eadeauL)
    }
}

private fun abiIBarcodeScannerProviderConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerProviderConnection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_UInt32: CValue<GUID> get() = guidOf(0x534832edu, 0x2a03u, 0x5604u, 0x890d5a928cd427b9uL)

private fun abiIVector_1_6_7339(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_7340(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UInt32: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)

private fun abiIVectorView_1_6_7341(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_7342(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_6_7341(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_7342(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5ce1a07u, 0x8d33u, 0x5007u, 0xba647d2508ccf85cuL)
    }
}

private fun abiIVector_1_8_7343(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_7344(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIVector_1_11_7345(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIVector_1_12_7346(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_7347(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_14_7348(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_7349(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_UInt32(ptr: COpaquePointer) : ComVector<UInt>(ptr) {
    override operator fun get(index: UInt): UInt = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_6_7339(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_7340(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.devices.pointofservice.provider.IVectorView_UInt32? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_7343(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.IVectorView_UInt32(it) }
    }
    operator fun set(index: UInt, value0: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_10_7344(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_11_7345(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_7346(ptr, index))
        Unit
    }
    fun append(value0: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_13_7347(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_7348(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_7349(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x534832edu, 0x2a03u, 0x5604u, 0x890d5a928cd427b9uL)
    }
}

private fun abiIBarcodeScannerProviderConnection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerProviderConnection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerProviderConnection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerProviderConnection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerProviderConnection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerProviderConnection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerProviderConnection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerProviderConnection_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBarcodeScannerProviderConnection_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBarcodeScannerProviderConnection_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBarcodeScannerProviderConnection_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBarcodeScannerProviderConnection_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

val IID_IAsyncOperation_BarcodeScannerFrameReader: CValue<GUID> get() = guidOf(0xbfdc3725u, 0xf790u, 0x54a2u, 0x83058994b0979e0auL)

private fun abiIBarcodeScannerProviderConnection2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerProviderConnection2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBarcodeScannerProviderConnection2_8(self: COpaquePointer?, a0: Int, a1: Long, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

class BarcodeScannerProviderConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerProviderConnection_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val videoDeviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerProviderConnection_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val supportedSymbologies: windows.devices.pointofservice.provider.IVector_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerProviderConnection_8(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.IVector_UInt32(it) }
    }
    var companyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerProviderConnection_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBarcodeScannerProviderConnection_10(ptr, h0))
        }
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerProviderConnection_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBarcodeScannerProviderConnection_12(ptr, h0))
        }
    var version: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerProviderConnection_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBarcodeScannerProviderConnection_14(ptr, h0))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIBarcodeScannerProviderConnection_15(ptr))
        Unit
    }
    suspend fun reportScannedDataAsync(report: windows.devices.pointofservice.BarcodeScannerReport?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerProviderConnection_16(ptr, report?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportTriggerStateAsync(state: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerProviderConnection_17(ptr, state, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportErrorAsync(errorData: windows.devices.pointofservice.UnifiedPosErrorData?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerProviderConnection_18(ptr, errorData?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportErrorAsync(errorData: windows.devices.pointofservice.UnifiedPosErrorData?, isRetriable: Boolean, scanReport: windows.devices.pointofservice.BarcodeScannerReport?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerProviderConnection_19(ptr, errorData?.ptr, (if (isRetriable) 1 else 0).toUByte(), scanReport?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun onEnableScannerRequested(handler: (windows.devices.pointofservice.provider.BarcodeScannerProviderConnection?, windows.devices.pointofservice.provider.BarcodeScannerEnableScannerRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 20, 21, delegate2(guidOf(0x44f1a2dcu, 0x3f2au, 0x5338u, 0xb58efcc2709d07a7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.provider.BarcodeScannerProviderConnection(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.provider.BarcodeScannerEnableScannerRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onDisableScannerRequested(handler: (windows.devices.pointofservice.provider.BarcodeScannerProviderConnection?, windows.devices.pointofservice.provider.BarcodeScannerDisableScannerRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0xd801fc9fu, 0x851fu, 0x5a8au, 0x9558a3df780339b0uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.provider.BarcodeScannerProviderConnection(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.provider.BarcodeScannerDisableScannerRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSetActiveSymbologiesRequested(handler: (windows.devices.pointofservice.provider.BarcodeScannerProviderConnection?, windows.devices.pointofservice.provider.BarcodeScannerSetActiveSymbologiesRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 24, 25, delegate2(guidOf(0x9dc3de50u, 0xd6f6u, 0x58b2u, 0x9093d6090b8323feuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.provider.BarcodeScannerProviderConnection(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.provider.BarcodeScannerSetActiveSymbologiesRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStartSoftwareTriggerRequested(handler: (windows.devices.pointofservice.provider.BarcodeScannerProviderConnection?, windows.devices.pointofservice.provider.BarcodeScannerStartSoftwareTriggerRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 26, 27, delegate2(guidOf(0x16220e79u, 0x8b03u, 0x5498u, 0x9983b93568921676uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.provider.BarcodeScannerProviderConnection(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.provider.BarcodeScannerStartSoftwareTriggerRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopSoftwareTriggerRequested(handler: (windows.devices.pointofservice.provider.BarcodeScannerProviderConnection?, windows.devices.pointofservice.provider.BarcodeScannerStopSoftwareTriggerRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 28, 29, delegate2(guidOf(0xd695be73u, 0xbf91u, 0x5036u, 0x95d2159032c94cb3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.provider.BarcodeScannerProviderConnection(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.provider.BarcodeScannerStopSoftwareTriggerRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onGetBarcodeSymbologyAttributesRequested(handler: (windows.devices.pointofservice.provider.BarcodeScannerProviderConnection?, windows.devices.pointofservice.provider.BarcodeScannerGetSymbologyAttributesRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 30, 31, delegate2(guidOf(0xe590f9b4u, 0x1481u, 0x5945u, 0xb5bd0ab4b10a4b5fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.provider.BarcodeScannerProviderConnection(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.provider.BarcodeScannerGetSymbologyAttributesRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onSetBarcodeSymbologyAttributesRequested(handler: (windows.devices.pointofservice.provider.BarcodeScannerProviderConnection?, windows.devices.pointofservice.provider.BarcodeScannerSetSymbologyAttributesRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 32, 33, delegate2(guidOf(0xc9b13f0u, 0x5d9fu, 0x56cau, 0x89890746bd811a21uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.provider.BarcodeScannerProviderConnection(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.provider.BarcodeScannerSetSymbologyAttributesRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onHideVideoPreviewRequested(handler: (windows.devices.pointofservice.provider.BarcodeScannerProviderConnection?, windows.devices.pointofservice.provider.BarcodeScannerHideVideoPreviewRequestEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 34, 35, delegate2(guidOf(0xf3679d04u, 0xd6d9u, 0x5e95u, 0xb6741135bfd4f42fuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.pointofservice.provider.BarcodeScannerProviderConnection(it) }
            val p1 = lent(a1) { windows.devices.pointofservice.provider.BarcodeScannerHideVideoPreviewRequestEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun createFrameReaderAsync(): windows.devices.pointofservice.provider.BarcodeScannerFrameReader? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerProviderConnection2_6(query(this@BarcodeScannerProviderConnection.ptr, guidOf(0xbe9b53cdu, 0x1134u, 0x418cu, 0xa06b04423a73f3d7uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x282ade1eu, 0xdffdu, 0x5e70u, 0xa29e7a514fc2d779uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerFrameReader(it) }
            }
        }
    }
    suspend fun createFrameReaderAsync(preferredFormat: Int): windows.devices.pointofservice.provider.BarcodeScannerFrameReader? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerProviderConnection2_7(query(this@BarcodeScannerProviderConnection.ptr, guidOf(0xbe9b53cdu, 0x1134u, 0x418cu, 0xa06b04423a73f3d7uL)), preferredFormat, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x282ade1eu, 0xdffdu, 0x5e70u, 0xa29e7a514fc2d779uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerFrameReader(it) }
            }
        }
    }
    suspend fun createFrameReaderAsync(preferredFormat: Int, preferredSize: windows.graphics.imaging.BitmapSize): windows.devices.pointofservice.provider.BarcodeScannerFrameReader? {
        val operation = memScoped {
            val s1 = allocArray<LongVar>(1)
            preferredSize.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerProviderConnection2_8(query(this@BarcodeScannerProviderConnection.ptr, guidOf(0xbe9b53cdu, 0x1134u, 0x418cu, 0xa06b04423a73f3d7uL)), preferredFormat, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x282ade1eu, 0xdffdu, 0x5e70u, 0xa29e7a514fc2d779uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerFrameReader(it) }
            }
        }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_7322(query(this@BarcodeScannerProviderConnection.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb44acbedu, 0xb3au, 0x4fa3u, 0x86c5491ea30780ebuL)
    }
}

private fun abiIBarcodeScannerProviderTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerProviderTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val connection: windows.devices.pointofservice.provider.BarcodeScannerProviderConnection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerProviderTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerProviderConnection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50856d82u, 0x24e3u, 0x48ceu, 0x99c770aac1cbc9f7uL)
    }
}

private fun abiIBarcodeScannerSetActiveSymbologiesRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerSetActiveSymbologiesRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerSetActiveSymbologiesRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerSetActiveSymbologiesRequest2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBarcodeScannerSetActiveSymbologiesRequest2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class BarcodeScannerSetActiveSymbologiesRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val symbologies: windows.devices.pointofservice.provider.IVectorView_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerSetActiveSymbologiesRequest_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.IVectorView_UInt32(it) }
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerSetActiveSymbologiesRequest_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerSetActiveSymbologiesRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerSetActiveSymbologiesRequest2_6(query(this@BarcodeScannerSetActiveSymbologiesRequest.ptr, guidOf(0xf5ff6edfu, 0xfa9au, 0x4749u, 0xb11be8fccb75bc6buL)), reason, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int, failedReasonDescription: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(failedReasonDescription)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerSetActiveSymbologiesRequest2_7(query(this@BarcodeScannerSetActiveSymbologiesRequest.ptr, guidOf(0xf5ff6edfu, 0xfa9au, 0x4749u, 0xb11be8fccb75bc6buL)), reason, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb3f32b9u, 0xf7dau, 0x41a1u, 0x9f7907bcd95f0bdfuL)
    }
}

private fun abiIBarcodeScannerSetActiveSymbologiesRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerSetActiveSymbologiesRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerSetActiveSymbologiesRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.devices.pointofservice.provider.BarcodeScannerSetActiveSymbologiesRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerSetActiveSymbologiesRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerSetActiveSymbologiesRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerSetActiveSymbologiesRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6305afau, 0x7bf6u, 0x4d52u, 0x801a330272f60ae1uL)
    }
}

private fun abiIBarcodeScannerSetSymbologyAttributesRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerSetSymbologyAttributesRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerSetSymbologyAttributesRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerSetSymbologyAttributesRequest_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerSetSymbologyAttributesRequest2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBarcodeScannerSetSymbologyAttributesRequest2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class BarcodeScannerSetSymbologyAttributesRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val symbology: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarcodeScannerSetSymbologyAttributesRequest_6(ptr, out.ptr))
        out.value
    }
    val attributes: windows.devices.pointofservice.BarcodeSymbologyAttributes? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerSetSymbologyAttributesRequest_7(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.BarcodeSymbologyAttributes(it) }
    }
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerSetSymbologyAttributesRequest_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerSetSymbologyAttributesRequest_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerSetSymbologyAttributesRequest2_6(query(this@BarcodeScannerSetSymbologyAttributesRequest.ptr, guidOf(0xdffbbfc1u, 0xdba8u, 0x4b77u, 0xbe1eb56cd72f65b3uL)), reason, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int, failedReasonDescription: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(failedReasonDescription)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerSetSymbologyAttributesRequest2_7(query(this@BarcodeScannerSetSymbologyAttributesRequest.ptr, guidOf(0xdffbbfc1u, 0xdba8u, 0x4b77u, 0xbe1eb56cd72f65b3uL)), reason, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32fb814fu, 0xa37fu, 0x48b0u, 0xaceadce1480f12aeuL)
    }
}

private fun abiIBarcodeScannerSetSymbologyAttributesRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerSetSymbologyAttributesRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerSetSymbologyAttributesRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.devices.pointofservice.provider.BarcodeScannerSetSymbologyAttributesRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerSetSymbologyAttributesRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerSetSymbologyAttributesRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerSetSymbologyAttributesRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb2b89809u, 0x9824u, 0x47d4u, 0x85bdd0077baa7bd2uL)
    }
}

private fun abiIBarcodeScannerStartSoftwareTriggerRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerStartSoftwareTriggerRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerStartSoftwareTriggerRequest2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBarcodeScannerStartSoftwareTriggerRequest2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class BarcodeScannerStartSoftwareTriggerRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerStartSoftwareTriggerRequest_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerStartSoftwareTriggerRequest_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerStartSoftwareTriggerRequest2_6(query(this@BarcodeScannerStartSoftwareTriggerRequest.ptr, guidOf(0xeb72a25cu, 0x6658u, 0x4765u, 0xa68e327482653debuL)), reason, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int, failedReasonDescription: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(failedReasonDescription)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerStartSoftwareTriggerRequest2_7(query(this@BarcodeScannerStartSoftwareTriggerRequest.ptr, guidOf(0xeb72a25cu, 0x6658u, 0x4765u, 0xa68e327482653debuL)), reason, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3fa7b27u, 0xff62u, 0x4454u, 0xaf4acb6144a3e3f7uL)
    }
}

private fun abiIBarcodeScannerStartSoftwareTriggerRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerStartSoftwareTriggerRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerStartSoftwareTriggerRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.devices.pointofservice.provider.BarcodeScannerStartSoftwareTriggerRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerStartSoftwareTriggerRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerStartSoftwareTriggerRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerStartSoftwareTriggerRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2305d843u, 0xc88fu, 0x4f3bu, 0x8c3bd3df071051ecuL)
    }
}

private fun abiIBarcodeScannerStopSoftwareTriggerRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerStopSoftwareTriggerRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerStopSoftwareTriggerRequest2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBarcodeScannerStopSoftwareTriggerRequest2_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class BarcodeScannerStopSoftwareTriggerRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun reportCompletedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerStopSoftwareTriggerRequest_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerStopSoftwareTriggerRequest_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerStopSoftwareTriggerRequest2_6(query(this@BarcodeScannerStopSoftwareTriggerRequest.ptr, guidOf(0xcb57c5ddu, 0xfe50u, 0x49f8u, 0xa0b4bdc230814da2uL)), reason, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailedAsync(reason: Int, failedReasonDescription: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(failedReasonDescription)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBarcodeScannerStopSoftwareTriggerRequest2_7(query(this@BarcodeScannerStopSoftwareTriggerRequest.ptr, guidOf(0xcb57c5ddu, 0xfe50u, 0x49f8u, 0xa0b4bdc230814da2uL)), reason, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f9faf35u, 0xe287u, 0x4ca8u, 0xb70d5a91d694f668uL)
    }
}

private fun abiIBarcodeScannerStopSoftwareTriggerRequestEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerStopSoftwareTriggerRequestEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerStopSoftwareTriggerRequestEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.devices.pointofservice.provider.BarcodeScannerStopSoftwareTriggerRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerStopSoftwareTriggerRequestEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.provider.BarcodeScannerStopSoftwareTriggerRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerStopSoftwareTriggerRequestEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeac34450u, 0x4eb7u, 0x481au, 0x9273147a273b99b8uL)
    }
}

object BarcodeScannerTriggerState {
    const val Released: Int = 0
    const val Pressed: Int = 1
}

private fun abiIBarcodeScannerVideoFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerVideoFrame_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerVideoFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeScannerVideoFrame_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeScannerVideoFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    val format: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBarcodeScannerVideoFrame_6(ptr, out.ptr))
        out.value
    }
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarcodeScannerVideoFrame_7(ptr, out.ptr))
        out.value
    }
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIBarcodeScannerVideoFrame_8(ptr, out.ptr))
        out.value
    }
    val pixelData: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeScannerVideoFrame_9(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_7322(query(this@BarcodeScannerVideoFrame.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e585248u, 0x9df7u, 0x4121u, 0xa175801d8000112euL)
    }
}

private fun abiIBarcodeSymbologyAttributesBuilder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologyAttributesBuilder_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBarcodeSymbologyAttributesBuilder_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologyAttributesBuilder_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBarcodeSymbologyAttributesBuilder_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBarcodeSymbologyAttributesBuilder_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIBarcodeSymbologyAttributesBuilder_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BarcodeSymbologyAttributesBuilder(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.PointOfService.Provider.BarcodeSymbologyAttributesBuilder"))
    var isCheckDigitValidationSupported: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeSymbologyAttributesBuilder_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBarcodeSymbologyAttributesBuilder_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isCheckDigitTransmissionSupported: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeSymbologyAttributesBuilder_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBarcodeSymbologyAttributesBuilder_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    var isDecodeLengthSupported: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBarcodeSymbologyAttributesBuilder_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIBarcodeSymbologyAttributesBuilder_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun createAttributes(): windows.devices.pointofservice.BarcodeSymbologyAttributes? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBarcodeSymbologyAttributesBuilder_12(ptr, out.ptr))
        out.value?.let { windows.devices.pointofservice.BarcodeSymbologyAttributes(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc57b0cbfu, 0xe4f5u, 0x40b9u, 0x84cfe63fbaea42b4uL)
    }
}

