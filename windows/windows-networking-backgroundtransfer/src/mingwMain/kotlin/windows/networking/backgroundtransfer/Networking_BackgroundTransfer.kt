@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.networking.backgroundtransfer

import kotlinx.cinterop.*
import windows.runtime.*

data class BackgroundDownloadProgress(val bytesReceived: ULong, val totalBytesToReceive: ULong, val status: Int, val hasResponseChanged: Boolean, val hasRestarted: Boolean) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = bytesReceived
        fieldAt<ULongVar>(memory, 8L).value = totalBytesToReceive
        fieldAt<IntVar>(memory, 16L).value = status
        fieldAt<UByteVar>(memory, 20L).value = if (hasResponseChanged) 1u else 0u
        fieldAt<UByteVar>(memory, 21L).value = if (hasRestarted) 1u else 0u
    }

    companion object {
        fun read(memory: COpaquePointer): BackgroundDownloadProgress = BackgroundDownloadProgress(fieldAt<ULongVar>(memory, 0L).value, fieldAt<ULongVar>(memory, 8L).value, fieldAt<IntVar>(memory, 16L).value, fieldAt<UByteVar>(memory, 20L).value.toInt() != 0, fieldAt<UByteVar>(memory, 21L).value.toInt() != 0)
    }
}

private fun abiIBackgroundDownloader_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIBackgroundDownloader_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_DownloadOperation: CValue<GUID> get() = guidOf(0x43ef3a5fu, 0xcc7du, 0x566du, 0xa92a4caa76b92a1fuL)

private fun abiIBackgroundDownloader_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIBackgroundTransferBase_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundTransferBase_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferBase_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferBase_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferBase_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferBase_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferBase_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferBase_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferBase_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferBase_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferBase_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBackgroundDownloader2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundDownloader2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundDownloader2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundDownloader2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundDownloader2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundDownloader2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundDownloader2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundDownloader2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundDownloader2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundDownloader2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundDownloader3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_DownloadOperation: CValue<GUID> get() = guidOf(0xae42cddfu, 0x3042u, 0x5d92u, 0xa01e643c252b8050uL)

private fun abiIBackgroundDownloaderStaticMethods_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVectorView_1_6_15493(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_15494(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_DownloadOperation(ptr: COpaquePointer) : ComVector<windows.networking.backgroundtransfer.DownloadOperation?>(ptr) {
    override operator fun get(index: UInt): windows.networking.backgroundtransfer.DownloadOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15493(ptr, index, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.DownloadOperation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15494(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf87d9755u, 0x2a7du, 0x59fcu, 0xbc92b48636f4d955uL)
    }
}

private fun abiIBackgroundDownloaderStaticMethods_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundDownloaderStaticMethods2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundDownloaderFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_DownloadOperation: CValue<GUID> get() = guidOf(0xf6fd69cbu, 0xe6e7u, 0x56d5u, 0x9be6e0dc4683fa80uL)

val IID_IIterator_DownloadOperation: CValue<GUID> get() = guidOf(0x2ab61055u, 0x2d0au, 0x59cbu, 0x8cbd056f2d7fb454uL)

private fun abiIIterator_1_6_15498(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_15499(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_15500(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_DownloadOperation(ptr: COpaquePointer) : ComIterator<windows.networking.backgroundtransfer.DownloadOperation?>(ptr) {
    override val current: windows.networking.backgroundtransfer.DownloadOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15498(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.DownloadOperation(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15499(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15500(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ab61055u, 0x2d0au, 0x59cbu, 0x8cbd056f2d7fb454uL)
    }
}

private fun abiIIterable_1_6_15501(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_DownloadOperation(ptr: COpaquePointer) : ComIterable<windows.networking.backgroundtransfer.DownloadOperation?>(ptr) {
    override fun first(): windows.networking.backgroundtransfer.IIterator_DownloadOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_15501(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IIterator_DownloadOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6fd69cbu, 0xe6e7u, 0x56d5u, 0x9be6e0dc4683fa80uL)
    }
}

val IID_IAsyncOperation_UnconstrainedTransferRequestResult: CValue<GUID> get() = guidOf(0xa8dc2a04u, 0x3f44u, 0x5046u, 0x8182cd0ec147e17duL)

private fun abiIBackgroundDownloaderUserConsent_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BackgroundDownloader(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.BackgroundTransfer.BackgroundDownloader"))
    constructor(completionGroup: windows.networking.backgroundtransfer.BackgroundTransferCompletionGroup?) : this(newBackgroundDownloader0(completionGroup))
    fun createDownload(uri: windows.foundation.Uri?, resultFile: Inspectable?): windows.networking.backgroundtransfer.DownloadOperation? = memScoped {
        val q1 = resultFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundDownloader_6(ptr, uri?.ptr, q1, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.DownloadOperation(it) }
    }
    fun createDownload(uri: windows.foundation.Uri?, resultFile: Inspectable?, requestBodyFile: Inspectable?): windows.networking.backgroundtransfer.DownloadOperation? = memScoped {
        val q1 = resultFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        val q2 = requestBodyFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundDownloader_7(ptr, uri?.ptr, q1, q2, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.DownloadOperation(it) }
    }
    suspend fun createDownloadAsync(uri: windows.foundation.Uri?, resultFile: Inspectable?, requestBodyStream: Inspectable?): windows.networking.backgroundtransfer.DownloadOperation? {
        val operation = memScoped {
            val q1 = resultFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            val q2 = requestBodyStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundDownloader_8(ptr, uri?.ptr, q1, q2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2aa63857u, 0xffafu, 0x5cf6u, 0x9b2c0dc597b60a60uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.backgroundtransfer.DownloadOperation(it) }
            }
        }
    }
    fun setRequestHeader(headerName: String, headerValue: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        val h1 = hstringOf(headerValue)
        checkHresult(abiIBackgroundTransferBase_6(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), h0, h1))
        Unit
    }
    var serverCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_7(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferBase_8(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), value?.ptr))
        }
    var proxyCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_9(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferBase_10(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), value?.ptr))
        }
    var method: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_11(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBackgroundTransferBase_12(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), h0))
        }
    var group: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_13(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBackgroundTransferBase_14(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), h0))
        }
    var costPolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackgroundTransferBase_15(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferBase_16(query(this@BackgroundDownloader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), value))
        }
    var transferGroup: windows.networking.backgroundtransfer.BackgroundTransferGroup?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundDownloader2_6(query(this@BackgroundDownloader.ptr, guidOf(0xa94a5847u, 0x348du, 0x4a35u, 0x890e8a1ef3798479uL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.BackgroundTransferGroup(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundDownloader2_7(query(this@BackgroundDownloader.ptr, guidOf(0xa94a5847u, 0x348du, 0x4a35u, 0x890e8a1ef3798479uL)), value?.ptr))
        }
    var successToastNotification: windows.ui.notifications.ToastNotification?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundDownloader2_8(query(this@BackgroundDownloader.ptr, guidOf(0xa94a5847u, 0x348du, 0x4a35u, 0x890e8a1ef3798479uL)), out.ptr))
        out.value?.let { windows.ui.notifications.ToastNotification(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundDownloader2_9(query(this@BackgroundDownloader.ptr, guidOf(0xa94a5847u, 0x348du, 0x4a35u, 0x890e8a1ef3798479uL)), value?.ptr))
        }
    var failureToastNotification: windows.ui.notifications.ToastNotification?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundDownloader2_10(query(this@BackgroundDownloader.ptr, guidOf(0xa94a5847u, 0x348du, 0x4a35u, 0x890e8a1ef3798479uL)), out.ptr))
        out.value?.let { windows.ui.notifications.ToastNotification(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundDownloader2_11(query(this@BackgroundDownloader.ptr, guidOf(0xa94a5847u, 0x348du, 0x4a35u, 0x890e8a1ef3798479uL)), value?.ptr))
        }
    var successTileNotification: windows.ui.notifications.TileNotification?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundDownloader2_12(query(this@BackgroundDownloader.ptr, guidOf(0xa94a5847u, 0x348du, 0x4a35u, 0x890e8a1ef3798479uL)), out.ptr))
        out.value?.let { windows.ui.notifications.TileNotification(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundDownloader2_13(query(this@BackgroundDownloader.ptr, guidOf(0xa94a5847u, 0x348du, 0x4a35u, 0x890e8a1ef3798479uL)), value?.ptr))
        }
    var failureTileNotification: windows.ui.notifications.TileNotification?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundDownloader2_14(query(this@BackgroundDownloader.ptr, guidOf(0xa94a5847u, 0x348du, 0x4a35u, 0x890e8a1ef3798479uL)), out.ptr))
        out.value?.let { windows.ui.notifications.TileNotification(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundDownloader2_15(query(this@BackgroundDownloader.ptr, guidOf(0xa94a5847u, 0x348du, 0x4a35u, 0x890e8a1ef3798479uL)), value?.ptr))
        }
    val completionGroup: windows.networking.backgroundtransfer.BackgroundTransferCompletionGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundDownloader3_6(query(this@BackgroundDownloader.ptr, guidOf(0xd11a8c48u, 0x86e8u, 0x48e2u, 0xb6156976aabf861duL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.BackgroundTransferCompletionGroup(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc1c79333u, 0x6649u, 0x4b1du, 0xa826a4b3dd234d0buL)
        suspend fun getCurrentDownloadsAsync(): windows.networking.backgroundtransfer.IVectorView_DownloadOperation? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundDownloaderStaticMethods_6(factory("Windows.Networking.BackgroundTransfer.BackgroundDownloader", guidOf(0x52a65a35u, 0xc64eu, 0x426cu, 0x9919540d0d21a650uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x1986b372u, 0xddbu, 0x520cu, 0xb72dfb2577e99ff5uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.backgroundtransfer.IVectorView_DownloadOperation(it) }
                }
            }
        }
    
        suspend fun getCurrentDownloadsAsync(group: String): windows.networking.backgroundtransfer.IVectorView_DownloadOperation? {
            val operation = memScoped {
                val h0 = hstringOf(group)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundDownloaderStaticMethods_7(factory("Windows.Networking.BackgroundTransfer.BackgroundDownloader", guidOf(0x52a65a35u, 0xc64eu, 0x426cu, 0x9919540d0d21a650uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x1986b372u, 0xddbu, 0x520cu, 0xb72dfb2577e99ff5uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.backgroundtransfer.IVectorView_DownloadOperation(it) }
                }
            }
        }
    
        suspend fun getCurrentDownloadsForTransferGroupAsync(group: windows.networking.backgroundtransfer.BackgroundTransferGroup?): windows.networking.backgroundtransfer.IVectorView_DownloadOperation? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundDownloaderStaticMethods2_6(factory("Windows.Networking.BackgroundTransfer.BackgroundDownloader", guidOf(0x2faa1327u, 0x1ad4u, 0x4ca5u, 0xb2cd08dbf0746afeuL)), group?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x1986b372u, 0xddbu, 0x520cu, 0xb72dfb2577e99ff5uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.backgroundtransfer.IVectorView_DownloadOperation(it) }
                }
            }
        }
    
        suspend fun requestUnconstrainedDownloadsAsync(operations: Inspectable?): windows.networking.backgroundtransfer.UnconstrainedTransferRequestResult? {
            val operation = memScoped {
                val q0 = operations?.let { query(it.ptr, guidOf(0xf6fd69cbu, 0xe6e7u, 0x56d5u, 0x9be6e0dc4683fa80uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundDownloaderUserConsent_6(factory("Windows.Networking.BackgroundTransfer.BackgroundDownloader", guidOf(0x5d14e906u, 0x9266u, 0x4808u, 0xbd715925f2a3130auL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4f52bfe8u, 0x9b0eu, 0x5b22u, 0x916b834425b4ab97uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.backgroundtransfer.UnconstrainedTransferRequestResult(it) }
                }
            }
        }
    
    }
}

private fun newBackgroundDownloader0(completionGroup: windows.networking.backgroundtransfer.BackgroundTransferCompletionGroup?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBackgroundDownloaderFactory_6(factory("Windows.Networking.BackgroundTransfer.BackgroundDownloader", guidOf(0x26836c24u, 0xd89eu, 0x46f4u, 0xa29a4f4d4f144155uL)), completionGroup?.ptr, out.ptr))
    out.value!!
}

object BackgroundTransferBehavior {
    const val Parallel: Int = 0
    const val Serialized: Int = 1
}

private fun abiIBackgroundTransferCompletionGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferCompletionGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferCompletionGroup_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class BackgroundTransferCompletionGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.BackgroundTransfer.BackgroundTransferCompletionGroup"))
    val trigger: windows.applicationmodel.background.IBackgroundTrigger? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferCompletionGroup_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.background.IBackgroundTrigger(it) }
    }
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBackgroundTransferCompletionGroup_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun enable(): Unit = memScoped {
        checkHresult(abiIBackgroundTransferCompletionGroup_8(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d930225u, 0x986bu, 0x574du, 0x79500add47f5d706uL)
    }
}

val IID_IVectorView_DownloadOperation: CValue<GUID> get() = guidOf(0xf87d9755u, 0x2a7du, 0x59fcu, 0xbc92b48636f4d955uL)

private fun abiIBackgroundTransferCompletionGroupTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UploadOperation: CValue<GUID> get() = guidOf(0x8e96d4b0u, 0xf0aeu, 0x51cbu, 0xb7c4024251bd16d8uL)

class IVectorView_UploadOperation(ptr: COpaquePointer) : ComVector<windows.networking.backgroundtransfer.UploadOperation?>(ptr) {
    override operator fun get(index: UInt): windows.networking.backgroundtransfer.UploadOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15493(ptr, index, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.UploadOperation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15494(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8e96d4b0u, 0xf0aeu, 0x51cbu, 0xb7c4024251bd16d8uL)
    }
}

private fun abiIBackgroundTransferCompletionGroupTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackgroundTransferCompletionGroupTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val downloads: windows.networking.backgroundtransfer.IVectorView_DownloadOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferCompletionGroupTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IVectorView_DownloadOperation(it) }
    }
    val uploads: windows.networking.backgroundtransfer.IVectorView_UploadOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferCompletionGroupTriggerDetails_7(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IVectorView_UploadOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b6be286u, 0x6e47u, 0x5136u, 0x7fcbfa4389f46f5buL)
    }
}

private fun abiIBackgroundTransferContentPart_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundTransferContentPart_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferContentPart_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferContentPartFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundTransferContentPartFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class BackgroundTransferContentPart(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.BackgroundTransfer.BackgroundTransferContentPart"))
    constructor(name: String) : this(newBackgroundTransferContentPart0(name))
    constructor(name: String, fileName: String) : this(newBackgroundTransferContentPart1(name, fileName))
    fun setHeader(headerName: String, headerValue: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        val h1 = hstringOf(headerValue)
        checkHresult(abiIBackgroundTransferContentPart_6(ptr, h0, h1))
        Unit
    }
    fun setText(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIBackgroundTransferContentPart_7(ptr, h0))
        Unit
    }
    fun setFile(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        checkHresult(abiIBackgroundTransferContentPart_8(ptr, q0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8e15657u, 0xd7d1u, 0x4ed8u, 0x838e674ac217ace6uL)
    }
}

private fun newBackgroundTransferContentPart0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBackgroundTransferContentPartFactory_6(factory("Windows.Networking.BackgroundTransfer.BackgroundTransferContentPart", guidOf(0x90ef98a9u, 0x7a01u, 0x4a0bu, 0x9f80a0b0bb370f8duL)), h0, out.ptr))
    out.value!!
}

private fun newBackgroundTransferContentPart1(name: String, fileName: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val h1 = hstringOf(fileName)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBackgroundTransferContentPartFactory_7(factory("Windows.Networking.BackgroundTransfer.BackgroundTransferContentPart", guidOf(0x90ef98a9u, 0x7a01u, 0x4a0bu, 0x9f80a0b0bb370f8duL)), h0, h1, out.ptr))
    out.value!!
}

object BackgroundTransferCostPolicy {
    const val Default: Int = 0
    const val UnrestrictedOnly: Int = 1
    const val Always: Int = 2
}

private fun abiIBackgroundTransferErrorStaticMethods_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class BackgroundTransferError(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getStatus(hresult: Int): Int = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIBackgroundTransferErrorStaticMethods_6(factory("Windows.Networking.BackgroundTransfer.BackgroundTransferError", guidOf(0xaad33b04u, 0x1192u, 0x4bf4u, 0x8b6839c5add244e2uL)), hresult, out.ptr))
            out.value
        }
    
    }
}

data class BackgroundTransferFileRange(val offset: ULong, val length: ULong) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = offset
        fieldAt<ULongVar>(memory, 8L).value = length
    }

    companion object {
        fun read(memory: COpaquePointer): BackgroundTransferFileRange = BackgroundTransferFileRange(fieldAt<ULongVar>(memory, 0L).value, fieldAt<ULongVar>(memory, 8L).value)
    }
}

private fun abiIBackgroundTransferGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferGroup_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBackgroundTransferGroupStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BackgroundTransferGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferGroup_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var transferBehavior: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackgroundTransferGroup_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferGroup_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8c3e3e4u, 0x6459u, 0x4540u, 0x85ebaaa1c8903677uL)
        fun createGroup(name: String): windows.networking.backgroundtransfer.BackgroundTransferGroup? = memScoped {
            val h0 = hstringOf(name)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundTransferGroupStatics_6(factory("Windows.Networking.BackgroundTransfer.BackgroundTransferGroup", guidOf(0x2ec50b2u, 0x7d18u, 0x495bu, 0xaa2232a97d45d3e2uL)), h0, out.ptr))
            out.value?.let { windows.networking.backgroundtransfer.BackgroundTransferGroup(it) }
        }
    
    }
}

object BackgroundTransferPriority {
    const val Default: Int = 0
    const val High: Int = 1
    const val Low: Int = 2
}

private fun abiIBackgroundTransferRangesDownloadedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_BackgroundTransferFileRange: CValue<GUID> get() = guidOf(0xc73ceef0u, 0x854au, 0x5947u, 0x9e7c527e3915d335uL)

private fun abiIVector_1_6_15519(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_15520(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_BackgroundTransferFileRange: CValue<GUID> get() = guidOf(0x5be7934bu, 0xd9fcu, 0x540au, 0x8ffe5fb9c88c6558uL)

class IVectorView_BackgroundTransferFileRange(ptr: COpaquePointer) : ComVector<windows.networking.backgroundtransfer.BackgroundTransferFileRange>(ptr) {
    override operator fun get(index: UInt): windows.networking.backgroundtransfer.BackgroundTransferFileRange = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVectorView_1_6_15493(ptr, index, out))
        windows.networking.backgroundtransfer.BackgroundTransferFileRange.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15494(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5be7934bu, 0xd9fcu, 0x540au, 0x8ffe5fb9c88c6558uL)
    }
}

private fun abiIVector_1_8_15521(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_15522(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_15523(self: COpaquePointer?, a0: UInt, a1: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_12_15524(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_15525(self: COpaquePointer?, a0: Long): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIVector_1_14_15526(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_15527(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_BackgroundTransferFileRange(ptr: COpaquePointer) : ComVector<windows.networking.backgroundtransfer.BackgroundTransferFileRange>(ptr) {
    override operator fun get(index: UInt): windows.networking.backgroundtransfer.BackgroundTransferFileRange = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIVector_1_6_15519(ptr, index, out))
        windows.networking.backgroundtransfer.BackgroundTransferFileRange.read(out)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_15520(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.backgroundtransfer.IVectorView_BackgroundTransferFileRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_15521(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IVectorView_BackgroundTransferFileRange(it) }
    }
    operator fun set(index: UInt, value0: windows.networking.backgroundtransfer.BackgroundTransferFileRange): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiIVector_1_10_15522(ptr, index, byValue(s1, 16L)))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.networking.backgroundtransfer.BackgroundTransferFileRange): Unit = memScoped {
        val s1 = allocArray<LongVar>(2)
        value0.write(s1)
        checkHresult(abiIVector_1_11_15523(ptr, index, byValue(s1, 16L)))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_15524(ptr, index))
        Unit
    }
    fun append(value0: windows.networking.backgroundtransfer.BackgroundTransferFileRange): Unit = memScoped {
        val s0 = allocArray<LongVar>(2)
        value0.write(s0)
        checkHresult(abiIVector_1_13_15525(ptr, byValue(s0, 16L)))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_15526(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_15527(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc73ceef0u, 0x854au, 0x5947u, 0x9e7c527e3915d335uL)
    }
}

private fun abiIBackgroundTransferRangesDownloadedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferRangesDownloadedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BackgroundTransferRangesDownloadedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val wasDownloadRestarted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIBackgroundTransferRangesDownloadedEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val addedRanges: windows.networking.backgroundtransfer.IVector_BackgroundTransferFileRange? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferRangesDownloadedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IVector_BackgroundTransferFileRange(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferRangesDownloadedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3ebc7453u, 0xbf48u, 0x4a88u, 0x9248b0c165184f5cuL)
    }
}

object BackgroundTransferStatus {
    const val Idle: Int = 0
    const val Running: Int = 1
    const val PausedByApplication: Int = 2
    const val PausedCostedNetwork: Int = 3
    const val PausedNoNetwork: Int = 4
    const val Completed: Int = 5
    const val Canceled: Int = 6
    const val Error: Int = 7
    const val PausedRecoverableWebErrorStatus: Int = 8
    const val PausedSystemPolicy: Int = 32
}

data class BackgroundUploadProgress(val bytesReceived: ULong, val bytesSent: ULong, val totalBytesToReceive: ULong, val totalBytesToSend: ULong, val status: Int, val hasResponseChanged: Boolean, val hasRestarted: Boolean) {
    fun write(memory: COpaquePointer) {
        fieldAt<ULongVar>(memory, 0L).value = bytesReceived
        fieldAt<ULongVar>(memory, 8L).value = bytesSent
        fieldAt<ULongVar>(memory, 16L).value = totalBytesToReceive
        fieldAt<ULongVar>(memory, 24L).value = totalBytesToSend
        fieldAt<IntVar>(memory, 32L).value = status
        fieldAt<UByteVar>(memory, 36L).value = if (hasResponseChanged) 1u else 0u
        fieldAt<UByteVar>(memory, 37L).value = if (hasRestarted) 1u else 0u
    }

    companion object {
        fun read(memory: COpaquePointer): BackgroundUploadProgress = BackgroundUploadProgress(fieldAt<ULongVar>(memory, 0L).value, fieldAt<ULongVar>(memory, 8L).value, fieldAt<ULongVar>(memory, 16L).value, fieldAt<ULongVar>(memory, 24L).value, fieldAt<IntVar>(memory, 32L).value, fieldAt<UByteVar>(memory, 36L).value.toInt() != 0, fieldAt<UByteVar>(memory, 37L).value.toInt() != 0)
    }
}

private fun abiIBackgroundUploader_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_UploadOperation: CValue<GUID> get() = guidOf(0x44212ea1u, 0xb524u, 0x5aeeu, 0xa3207199225381d1uL)

private fun abiIBackgroundUploader_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IIterable_BackgroundTransferContentPart: CValue<GUID> get() = guidOf(0xcf303199u, 0xde3bu, 0x5dacu, 0xa7036c57d80821c4uL)

val IID_IIterator_BackgroundTransferContentPart: CValue<GUID> get() = guidOf(0x7fbc351u, 0x781du, 0x52c7u, 0x9558a453e5703f29uL)

class IIterator_BackgroundTransferContentPart(ptr: COpaquePointer) : ComIterator<windows.networking.backgroundtransfer.BackgroundTransferContentPart?>(ptr) {
    override val current: windows.networking.backgroundtransfer.BackgroundTransferContentPart? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15498(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.BackgroundTransferContentPart(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15499(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15500(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fbc351u, 0x781du, 0x52c7u, 0x9558a453e5703f29uL)
    }
}

class IIterable_BackgroundTransferContentPart(ptr: COpaquePointer) : ComIterable<windows.networking.backgroundtransfer.BackgroundTransferContentPart?>(ptr) {
    override fun first(): windows.networking.backgroundtransfer.IIterator_BackgroundTransferContentPart? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_15501(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IIterator_BackgroundTransferContentPart(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcf303199u, 0xde3bu, 0x5dacu, 0xa7036c57d80821c4uL)
    }
}

private fun abiIBackgroundUploader_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIBackgroundUploader_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIBackgroundUploader_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIBackgroundUploader2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploader2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploader2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploader2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploader2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploader2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploader2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploader2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploader2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploader2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploader3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_UploadOperation: CValue<GUID> get() = guidOf(0x79778799u, 0x38ccu, 0x5b67u, 0x9cd0043fc47a9ef7uL)

val IID_IIterator_UploadOperation: CValue<GUID> get() = guidOf(0xcaa85133u, 0x73d7u, 0x5f96u, 0xab2dfbb4fa00f715uL)

class IIterator_UploadOperation(ptr: COpaquePointer) : ComIterator<windows.networking.backgroundtransfer.UploadOperation?>(ptr) {
    override val current: windows.networking.backgroundtransfer.UploadOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_15498(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.UploadOperation(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_15499(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_15500(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcaa85133u, 0x73d7u, 0x5f96u, 0xab2dfbb4fa00f715uL)
    }
}

class IIterable_UploadOperation(ptr: COpaquePointer) : ComIterable<windows.networking.backgroundtransfer.UploadOperation?>(ptr) {
    override fun first(): windows.networking.backgroundtransfer.IIterator_UploadOperation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_15501(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IIterator_UploadOperation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79778799u, 0x38ccu, 0x5b67u, 0x9cd0043fc47a9ef7uL)
    }
}

private fun abiIBackgroundUploaderUserConsent_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_UploadOperation: CValue<GUID> get() = guidOf(0x3e4c6a3cu, 0x48a4u, 0x5e22u, 0xb29a3e429469462fuL)

private fun abiIBackgroundUploaderStaticMethods_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundUploaderStaticMethods_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundUploaderFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBackgroundUploaderStaticMethods2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BackgroundUploader(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.BackgroundTransfer.BackgroundUploader"))
    constructor(completionGroup: windows.networking.backgroundtransfer.BackgroundTransferCompletionGroup?) : this(newBackgroundUploader0(completionGroup))
    fun createUpload(uri: windows.foundation.Uri?, sourceFile: Inspectable?): windows.networking.backgroundtransfer.UploadOperation? = memScoped {
        val q1 = sourceFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundUploader_6(ptr, uri?.ptr, q1, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.UploadOperation(it) }
    }
    suspend fun createUploadFromStreamAsync(uri: windows.foundation.Uri?, sourceStream: Inspectable?): windows.networking.backgroundtransfer.UploadOperation? {
        val operation = memScoped {
            val q1 = sourceStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundUploader_7(ptr, uri?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xead68818u, 0xc38u, 0x5cdeu, 0xaec1c6a7618711f7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.backgroundtransfer.UploadOperation(it) }
            }
        }
    }
    suspend fun createUploadAsync(uri: windows.foundation.Uri?, parts: Inspectable?): windows.networking.backgroundtransfer.UploadOperation? {
        val operation = memScoped {
            val q1 = parts?.let { query(it.ptr, guidOf(0xcf303199u, 0xde3bu, 0x5dacu, 0xa7036c57d80821c4uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundUploader_8(ptr, uri?.ptr, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xead68818u, 0xc38u, 0x5cdeu, 0xaec1c6a7618711f7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.backgroundtransfer.UploadOperation(it) }
            }
        }
    }
    suspend fun createUploadAsync(uri: windows.foundation.Uri?, parts: Inspectable?, subType: String): windows.networking.backgroundtransfer.UploadOperation? {
        val operation = memScoped {
            val q1 = parts?.let { query(it.ptr, guidOf(0xcf303199u, 0xde3bu, 0x5dacu, 0xa7036c57d80821c4uL)) }
            val h2 = hstringOf(subType)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundUploader_9(ptr, uri?.ptr, q1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xead68818u, 0xc38u, 0x5cdeu, 0xaec1c6a7618711f7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.backgroundtransfer.UploadOperation(it) }
            }
        }
    }
    suspend fun createUploadAsync(uri: windows.foundation.Uri?, parts: Inspectable?, subType: String, boundary: String): windows.networking.backgroundtransfer.UploadOperation? {
        val operation = memScoped {
            val q1 = parts?.let { query(it.ptr, guidOf(0xcf303199u, 0xde3bu, 0x5dacu, 0xa7036c57d80821c4uL)) }
            val h2 = hstringOf(subType)
            val h3 = hstringOf(boundary)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBackgroundUploader_10(ptr, uri?.ptr, q1, h2, h3, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xead68818u, 0xc38u, 0x5cdeu, 0xaec1c6a7618711f7uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.backgroundtransfer.UploadOperation(it) }
            }
        }
    }
    fun setRequestHeader(headerName: String, headerValue: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        val h1 = hstringOf(headerValue)
        checkHresult(abiIBackgroundTransferBase_6(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), h0, h1))
        Unit
    }
    var serverCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_7(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferBase_8(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), value?.ptr))
        }
    var proxyCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_9(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferBase_10(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), value?.ptr))
        }
    var method: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_11(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBackgroundTransferBase_12(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), h0))
        }
    var group: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_13(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBackgroundTransferBase_14(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), h0))
        }
    var costPolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackgroundTransferBase_15(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferBase_16(query(this@BackgroundUploader.ptr, guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)), value))
        }
    var transferGroup: windows.networking.backgroundtransfer.BackgroundTransferGroup?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundUploader2_6(query(this@BackgroundUploader.ptr, guidOf(0x8e0612ceu, 0xc34u, 0x4463u, 0x807f198a1b8bd4aduL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.BackgroundTransferGroup(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundUploader2_7(query(this@BackgroundUploader.ptr, guidOf(0x8e0612ceu, 0xc34u, 0x4463u, 0x807f198a1b8bd4aduL)), value?.ptr))
        }
    var successToastNotification: windows.ui.notifications.ToastNotification?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundUploader2_8(query(this@BackgroundUploader.ptr, guidOf(0x8e0612ceu, 0xc34u, 0x4463u, 0x807f198a1b8bd4aduL)), out.ptr))
        out.value?.let { windows.ui.notifications.ToastNotification(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundUploader2_9(query(this@BackgroundUploader.ptr, guidOf(0x8e0612ceu, 0xc34u, 0x4463u, 0x807f198a1b8bd4aduL)), value?.ptr))
        }
    var failureToastNotification: windows.ui.notifications.ToastNotification?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundUploader2_10(query(this@BackgroundUploader.ptr, guidOf(0x8e0612ceu, 0xc34u, 0x4463u, 0x807f198a1b8bd4aduL)), out.ptr))
        out.value?.let { windows.ui.notifications.ToastNotification(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundUploader2_11(query(this@BackgroundUploader.ptr, guidOf(0x8e0612ceu, 0xc34u, 0x4463u, 0x807f198a1b8bd4aduL)), value?.ptr))
        }
    var successTileNotification: windows.ui.notifications.TileNotification?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundUploader2_12(query(this@BackgroundUploader.ptr, guidOf(0x8e0612ceu, 0xc34u, 0x4463u, 0x807f198a1b8bd4aduL)), out.ptr))
        out.value?.let { windows.ui.notifications.TileNotification(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundUploader2_13(query(this@BackgroundUploader.ptr, guidOf(0x8e0612ceu, 0xc34u, 0x4463u, 0x807f198a1b8bd4aduL)), value?.ptr))
        }
    var failureTileNotification: windows.ui.notifications.TileNotification?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundUploader2_14(query(this@BackgroundUploader.ptr, guidOf(0x8e0612ceu, 0xc34u, 0x4463u, 0x807f198a1b8bd4aduL)), out.ptr))
        out.value?.let { windows.ui.notifications.TileNotification(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundUploader2_15(query(this@BackgroundUploader.ptr, guidOf(0x8e0612ceu, 0xc34u, 0x4463u, 0x807f198a1b8bd4aduL)), value?.ptr))
        }
    val completionGroup: windows.networking.backgroundtransfer.BackgroundTransferCompletionGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundUploader3_6(query(this@BackgroundUploader.ptr, guidOf(0xb95e9439u, 0x5bf0u, 0x4b3au, 0x8c472c6199a854b9uL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.BackgroundTransferCompletionGroup(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc595c9aeu, 0xceadu, 0x465bu, 0x8801c55ac90a01ceuL)
        suspend fun requestUnconstrainedUploadsAsync(operations: Inspectable?): windows.networking.backgroundtransfer.UnconstrainedTransferRequestResult? {
            val operation = memScoped {
                val q0 = operations?.let { query(it.ptr, guidOf(0x79778799u, 0x38ccu, 0x5b67u, 0x9cd0043fc47a9ef7uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundUploaderUserConsent_6(factory("Windows.Networking.BackgroundTransfer.BackgroundUploader", guidOf(0x3bb384cbu, 0x760u, 0x461du, 0x907f5138f84d44c1uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x4f52bfe8u, 0x9b0eu, 0x5b22u, 0x916b834425b4ab97uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.backgroundtransfer.UnconstrainedTransferRequestResult(it) }
                }
            }
        }
    
        suspend fun getCurrentUploadsAsync(): windows.networking.backgroundtransfer.IVectorView_UploadOperation? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundUploaderStaticMethods_6(factory("Windows.Networking.BackgroundTransfer.BackgroundUploader", guidOf(0xf2875cfbu, 0x9b05u, 0x4741u, 0x9121740a83e247dfuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x608a29a8u, 0xbbc5u, 0x5ea3u, 0xb3f787edc4e7bbbcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.backgroundtransfer.IVectorView_UploadOperation(it) }
                }
            }
        }
    
        suspend fun getCurrentUploadsAsync(group: String): windows.networking.backgroundtransfer.IVectorView_UploadOperation? {
            val operation = memScoped {
                val h0 = hstringOf(group)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundUploaderStaticMethods_7(factory("Windows.Networking.BackgroundTransfer.BackgroundUploader", guidOf(0xf2875cfbu, 0x9b05u, 0x4741u, 0x9121740a83e247dfuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x608a29a8u, 0xbbc5u, 0x5ea3u, 0xb3f787edc4e7bbbcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.backgroundtransfer.IVectorView_UploadOperation(it) }
                }
            }
        }
    
        suspend fun getCurrentUploadsForTransferGroupAsync(group: windows.networking.backgroundtransfer.BackgroundTransferGroup?): windows.networking.backgroundtransfer.IVectorView_UploadOperation? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIBackgroundUploaderStaticMethods2_6(factory("Windows.Networking.BackgroundTransfer.BackgroundUploader", guidOf(0xe919ac62u, 0xea08u, 0x42f0u, 0xa2ac07e467549080uL)), group?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x608a29a8u, 0xbbc5u, 0x5ea3u, 0xb3f787edc4e7bbbcuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.backgroundtransfer.IVectorView_UploadOperation(it) }
                }
            }
        }
    
    }
}

private fun newBackgroundUploader0(completionGroup: windows.networking.backgroundtransfer.BackgroundTransferCompletionGroup?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBackgroundUploaderFactory_6(factory("Windows.Networking.BackgroundTransfer.BackgroundUploader", guidOf(0x736203c7u, 0x10e7u, 0x48a0u, 0xac3c1ac71095ec57uL)), completionGroup?.ptr, out.ptr))
    out.value!!
}

val IID_IVector_Uri: CValue<GUID> get() = guidOf(0xd82bd8du, 0xfe62u, 0x5d67u, 0xa7b97886dd75bc4euL)

val IID_IVectorView_Uri: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)

class IVectorView_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_15493(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15494(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)
    }
}

private fun abiIVector_1_10_15551(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_15552(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_13_15553(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVector_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_15519(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_15520(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.backgroundtransfer.IVectorView_Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_15521(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IVectorView_Uri(it) }
    }
    operator fun set(index: UInt, value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_10_15551(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_11_15552(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_15524(ptr, index))
        Unit
    }
    fun append(value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_13_15553(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_15526(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_15527(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd82bd8du, 0xfe62u, 0x5d67u, 0xa7b97886dd75bc4euL)
    }
}

private fun abiIContentPrefetcher_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentPrefetcher_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContentPrefetcher_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_15557(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_15557(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIContentPrefetcherTime_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ContentPrefetcher(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val contentUris: windows.networking.backgroundtransfer.IVector_Uri? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentPrefetcher_6(factory("Windows.Networking.BackgroundTransfer.ContentPrefetcher", guidOf(0xa8d6f754u, 0x7dc1u, 0x4cd9u, 0x88102a6aa9417e11uL)), out.ptr))
            out.value?.let { windows.networking.backgroundtransfer.IVector_Uri(it) }
        }
    
        var indirectContentUri: windows.foundation.Uri?
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentPrefetcher_8(factory("Windows.Networking.BackgroundTransfer.ContentPrefetcher", guidOf(0xa8d6f754u, 0x7dc1u, 0x4cd9u, 0x88102a6aa9417e11uL)), out.ptr))
            out.value?.let { windows.foundation.Uri(it) }
        }
            set(value) = memScoped {
                checkHresult(abiIContentPrefetcher_7(factory("Windows.Networking.BackgroundTransfer.ContentPrefetcher", guidOf(0xa8d6f754u, 0x7dc1u, 0x4cd9u, 0x88102a6aa9417e11uL)), value?.ptr))
            }
    
        val lastSuccessfulPrefetchTime: windows.networking.backgroundtransfer.IReference_DateTime? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIContentPrefetcherTime_6(factory("Windows.Networking.BackgroundTransfer.ContentPrefetcher", guidOf(0xe361fd08u, 0x132au, 0x4fdeu, 0xa7ccfcb0e66523afuL)), out.ptr))
            out.value?.let { windows.networking.backgroundtransfer.IReference_DateTime(it) }
        }
    
    }
}

private fun abiIDownloadOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_DownloadOperation_DownloadOperation: CValue<GUID> get() = guidOf(0xe86a4f5du, 0x743au, 0x5f18u, 0x9d4cbc8ed5942659uL)

private fun abiIDownloadOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadOperation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadOperation_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDownloadOperation_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBackgroundTransferOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferOperation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferOperation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferOperation_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIBackgroundTransferOperation_12(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

private fun abiIBackgroundTransferOperation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferOperationPriority_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBackgroundTransferOperationPriority_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDownloadOperation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadOperation3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadOperation3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDownloadOperation3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadOperation3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_WebErrorStatus: CValue<GUID> get() = guidOf(0x61bc06e3u, 0xb752u, 0x5b56u, 0x83743b45a214693fuL)

val IID_IVectorView_WebErrorStatus: CValue<GUID> get() = guidOf(0xf5d10d42u, 0xa776u, 0x533au, 0x8f4b2e1c6e5bbf24uL)

class IVectorView_WebErrorStatus(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_15493(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_15494(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5d10d42u, 0xa776u, 0x533au, 0x8f4b2e1c6e5bbf24uL)
    }
}

private fun abiIVector_1_10_15579(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_11_15580(self: COpaquePointer?, a0: UInt, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1)

private fun abiIVector_1_13_15581(self: COpaquePointer?, a0: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IVector_WebErrorStatus(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVector_1_6_15519(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_15520(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.backgroundtransfer.IVectorView_WebErrorStatus? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_15521(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IVectorView_WebErrorStatus(it) }
    }
    operator fun set(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_10_15579(ptr, index, value0))
        Unit
    }
    fun insertAt(index: UInt, value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_11_15580(ptr, index, value0))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_15524(ptr, index))
        Unit
    }
    fun append(value0: Int): Unit = memScoped {
        checkHresult(abiIVector_1_13_15581(ptr, value0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_15526(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_15527(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61bc06e3u, 0xb752u, 0x5b56u, 0x83743b45a214693fuL)
    }
}

private fun abiIDownloadOperation3_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_WebErrorStatus: CValue<GUID> get() = guidOf(0xf2b26336u, 0x6a9du, 0x54deu, 0x8eca00d6c871e469uL)

class IReference_WebErrorStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIReference_1_6_15557(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf2b26336u, 0x6a9du, 0x54deu, 0x8eca00d6c871e469uL)
    }
}

private fun abiIDownloadOperation3_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDownloadOperation4_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDownloadOperation5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDownloadOperation5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DownloadOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val resultFile: windows.storage.IStorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDownloadOperation_6(ptr, out.ptr))
        out.value?.let { windows.storage.IStorageFile(it) }
    }
    val progress: windows.networking.backgroundtransfer.BackgroundDownloadProgress get() = memScoped {
        val out = allocArray<LongVar>(3)
        checkHresult(abiIDownloadOperation_7(ptr, out))
        windows.networking.backgroundtransfer.BackgroundDownloadProgress.read(out)
    }
    suspend fun startAsync(): windows.networking.backgroundtransfer.DownloadOperation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDownloadOperation_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x781b479cu, 0x207u, 0x5d15u, 0xa4e57837d13bf93duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.networking.backgroundtransfer.DownloadOperation(it) }
            }
        }
    }
    suspend fun attachAsync(): windows.networking.backgroundtransfer.DownloadOperation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDownloadOperation_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x781b479cu, 0x207u, 0x5d15u, 0xa4e57837d13bf93duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.networking.backgroundtransfer.DownloadOperation(it) }
            }
        }
    }
    fun pause(): Unit = memScoped {
        checkHresult(abiIDownloadOperation_10(ptr))
        Unit
    }
    fun resume(): Unit = memScoped {
        checkHresult(abiIDownloadOperation_11(ptr))
        Unit
    }
    val requestedUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_7(query(this@DownloadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val method: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_8(query(this@DownloadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), out.ptr))
        takeHstring(out.value)
    }
    val group: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_9(query(this@DownloadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), out.ptr))
        takeHstring(out.value)
    }
    var costPolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackgroundTransferOperation_10(query(this@DownloadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferOperation_11(query(this@DownloadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), value))
        }
    fun getResultStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_12(query(this@DownloadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getResponseInformation(): windows.networking.backgroundtransfer.ResponseInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_13(query(this@DownloadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.ResponseInformation(it) }
    }
    var priority: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackgroundTransferOperationPriority_6(query(this@DownloadOperation.ptr, guidOf(0x4854327u, 0x5254u, 0x4b3au, 0x915e0aa49275c0f9uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferOperationPriority_7(query(this@DownloadOperation.ptr, guidOf(0x4854327u, 0x5254u, 0x4b3au, 0x915e0aa49275c0f9uL)), value))
        }
    val transferGroup: windows.networking.backgroundtransfer.BackgroundTransferGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDownloadOperation2_6(query(this@DownloadOperation.ptr, guidOf(0xa3cced40u, 0x8f9cu, 0x4353u, 0x9cd4290dee387c38uL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.BackgroundTransferGroup(it) }
    }
    var isRandomAccessRequired: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDownloadOperation3_6(query(this@DownloadOperation.ptr, guidOf(0x5027351cu, 0x7d5eu, 0x4adcu, 0xb8d3df5c6031b9ccuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDownloadOperation3_7(query(this@DownloadOperation.ptr, guidOf(0x5027351cu, 0x7d5eu, 0x4adcu, 0xb8d3df5c6031b9ccuL)), (if (value) 1 else 0).toUByte()))
        }
    fun getResultRandomAccessStreamReference(): windows.storage.streams.IRandomAccessStreamReference? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDownloadOperation3_8(query(this@DownloadOperation.ptr, guidOf(0x5027351cu, 0x7d5eu, 0x4adcu, 0xb8d3df5c6031b9ccuL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
    fun getDownloadedRanges(): windows.networking.backgroundtransfer.IVector_BackgroundTransferFileRange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDownloadOperation3_9(query(this@DownloadOperation.ptr, guidOf(0x5027351cu, 0x7d5eu, 0x4adcu, 0xb8d3df5c6031b9ccuL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IVector_BackgroundTransferFileRange(it) }
    }
    fun onRangesDownloaded(handler: (windows.networking.backgroundtransfer.DownloadOperation?, windows.networking.backgroundtransfer.BackgroundTransferRangesDownloadedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@DownloadOperation.ptr, guidOf(0x5027351cu, 0x7d5eu, 0x4adcu, 0xb8d3df5c6031b9ccuL)), 10, 11, delegate2(guidOf(0x93a20d85u, 0xbdfcu, 0x5195u, 0x90d98cb56cbcb3d8uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.backgroundtransfer.DownloadOperation(it) }
            val p1 = lent(a1) { windows.networking.backgroundtransfer.BackgroundTransferRangesDownloadedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val recoverableWebErrorStatuses: windows.networking.backgroundtransfer.IVector_WebErrorStatus? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDownloadOperation3_13(query(this@DownloadOperation.ptr, guidOf(0x5027351cu, 0x7d5eu, 0x4adcu, 0xb8d3df5c6031b9ccuL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IVector_WebErrorStatus(it) }
    }
    val currentWebErrorStatus: windows.networking.backgroundtransfer.IReference_WebErrorStatus? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDownloadOperation3_14(query(this@DownloadOperation.ptr, guidOf(0x5027351cu, 0x7d5eu, 0x4adcu, 0xb8d3df5c6031b9ccuL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IReference_WebErrorStatus(it) }
    }
    fun makeCurrentInTransferGroup(): Unit = memScoped {
        checkHresult(abiIDownloadOperation4_6(query(this@DownloadOperation.ptr, guidOf(0xcdaaef4u, 0x8cefu, 0x404au, 0x966df058400bed80uL))))
        Unit
    }
    fun setRequestHeader(headerName: String, headerValue: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        val h1 = hstringOf(headerValue)
        checkHresult(abiIDownloadOperation5_6(query(this@DownloadOperation.ptr, guidOf(0xa699a86fu, 0x5590u, 0x463au, 0xb8d61e491a2760a5uL)), h0, h1))
        Unit
    }
    fun removeRequestHeader(headerName: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        checkHresult(abiIDownloadOperation5_7(query(this@DownloadOperation.ptr, guidOf(0xa699a86fu, 0x5590u, 0x463au, 0xb8d61e491a2760a5uL)), h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd87ebb0u, 0x5714u, 0x4e09u, 0xba68bef73903b0d7uL)
    }
}

class IBackgroundTransferBase(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setRequestHeader(headerName: String, headerValue: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        val h1 = hstringOf(headerValue)
        checkHresult(abiIBackgroundTransferBase_6(ptr, h0, h1))
        Unit
    }
    var serverCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_7(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferBase_8(ptr, value?.ptr))
        }
    var proxyCredential: windows.security.credentials.PasswordCredential?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_9(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferBase_10(ptr, value?.ptr))
        }
    var method: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBackgroundTransferBase_12(ptr, h0))
        }
    var group: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferBase_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIBackgroundTransferBase_14(ptr, h0))
        }
    var costPolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackgroundTransferBase_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferBase_16(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a9da250u, 0xc769u, 0x458cu, 0xafe8feb8d4d3b2efuL)
    }
}

class IBackgroundTransferContentPartFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createWithName(name: String): windows.networking.backgroundtransfer.BackgroundTransferContentPart? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferContentPartFactory_6(ptr, h0, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.BackgroundTransferContentPart(it) }
    }
    fun createWithNameAndFileName(name: String, fileName: String): windows.networking.backgroundtransfer.BackgroundTransferContentPart? = memScoped {
        val h0 = hstringOf(name)
        val h1 = hstringOf(fileName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferContentPartFactory_7(ptr, h0, h1, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.BackgroundTransferContentPart(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90ef98a9u, 0x7a01u, 0x4a0bu, 0x9f80a0b0bb370f8duL)
    }
}

class IBackgroundTransferOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val requestedUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val method: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val group: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    var costPolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackgroundTransferOperation_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferOperation_11(ptr, value))
        }
    fun getResultStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_12(ptr, position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getResponseInformation(): windows.networking.backgroundtransfer.ResponseInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_13(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.ResponseInformation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)
    }
}

class IBackgroundTransferOperationPriority(ptr: COpaquePointer) : Inspectable(ptr) {
    var priority: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackgroundTransferOperationPriority_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferOperationPriority_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4854327u, 0x5254u, 0x4b3au, 0x915e0aa49275c0f9uL)
    }
}

private fun abiIResponseInformation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResponseInformation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIResponseInformation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_15590(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_15591(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_15592(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_15590(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_15591(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_15592(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIResponseInformation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ResponseInformation(ptr: COpaquePointer) : Inspectable(ptr) {
    val isResumable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIResponseInformation_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val actualUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResponseInformation_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val statusCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIResponseInformation_8(ptr, out.ptr))
        out.value
    }
    val headers: windows.networking.backgroundtransfer.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIResponseInformation_9(ptr, out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.IMapView_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8bb9a12u, 0xf713u, 0x4792u, 0x8b68d9d297f91d2euL)
    }
}

private fun abiIUnconstrainedTransferRequestResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UnconstrainedTransferRequestResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val isUnconstrained: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUnconstrainedTransferRequestResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c24b81fu, 0xd944u, 0x4112u, 0xa98e6a69522b7ebbuL)
    }
}

private fun abiIUploadOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUploadOperation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_UploadOperation_UploadOperation: CValue<GUID> get() = guidOf(0x35ddaefau, 0xdb6au, 0x5d0du, 0xba54a0728401171euL)

private fun abiIUploadOperation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUploadOperation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUploadOperation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUploadOperation3_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUploadOperation4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUploadOperation4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UploadOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    val sourceFile: windows.storage.IStorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUploadOperation_6(ptr, out.ptr))
        out.value?.let { windows.storage.IStorageFile(it) }
    }
    val progress: windows.networking.backgroundtransfer.BackgroundUploadProgress get() = memScoped {
        val out = allocArray<LongVar>(5)
        checkHresult(abiIUploadOperation_7(ptr, out))
        windows.networking.backgroundtransfer.BackgroundUploadProgress.read(out)
    }
    suspend fun startAsync(): windows.networking.backgroundtransfer.UploadOperation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUploadOperation_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x79fcae93u, 0x53ecu, 0x5f66u, 0xab34826af78ec11auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.networking.backgroundtransfer.UploadOperation(it) }
            }
        }
    }
    suspend fun attachAsync(): windows.networking.backgroundtransfer.UploadOperation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUploadOperation_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0x79fcae93u, 0x53ecu, 0x5f66u, 0xab34826af78ec11auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value?.let { windows.networking.backgroundtransfer.UploadOperation(it) }
            }
        }
    }
    val requestedUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_7(query(this@UploadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val method: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_8(query(this@UploadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), out.ptr))
        takeHstring(out.value)
    }
    val group: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_9(query(this@UploadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), out.ptr))
        takeHstring(out.value)
    }
    var costPolicy: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackgroundTransferOperation_10(query(this@UploadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferOperation_11(query(this@UploadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), value))
        }
    fun getResultStreamAt(position: ULong): windows.storage.streams.IInputStream? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_12(query(this@UploadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), position, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
    fun getResponseInformation(): windows.networking.backgroundtransfer.ResponseInformation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBackgroundTransferOperation_13(query(this@UploadOperation.ptr, guidOf(0xded06846u, 0x90cau, 0x44fbu, 0x8fb1124154c0d539uL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.ResponseInformation(it) }
    }
    var priority: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIBackgroundTransferOperationPriority_6(query(this@UploadOperation.ptr, guidOf(0x4854327u, 0x5254u, 0x4b3au, 0x915e0aa49275c0f9uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIBackgroundTransferOperationPriority_7(query(this@UploadOperation.ptr, guidOf(0x4854327u, 0x5254u, 0x4b3au, 0x915e0aa49275c0f9uL)), value))
        }
    val transferGroup: windows.networking.backgroundtransfer.BackgroundTransferGroup? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUploadOperation2_6(query(this@UploadOperation.ptr, guidOf(0x556189f2u, 0x2774u, 0x4df6u, 0x9fa5209f2bfb12f7uL)), out.ptr))
        out.value?.let { windows.networking.backgroundtransfer.BackgroundTransferGroup(it) }
    }
    fun makeCurrentInTransferGroup(): Unit = memScoped {
        checkHresult(abiIUploadOperation3_6(query(this@UploadOperation.ptr, guidOf(0x42c92ca3u, 0xde39u, 0x4546u, 0xbc623774b4294de3uL))))
        Unit
    }
    fun setRequestHeader(headerName: String, headerValue: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        val h1 = hstringOf(headerValue)
        checkHresult(abiIUploadOperation4_6(query(this@UploadOperation.ptr, guidOf(0x50edef31u, 0xfac5u, 0x41eeu, 0xb030dc77caee9faauL)), h0, h1))
        Unit
    }
    fun removeRequestHeader(headerName: String): Unit = memScoped {
        val h0 = hstringOf(headerName)
        checkHresult(abiIUploadOperation4_7(query(this@UploadOperation.ptr, guidOf(0x50edef31u, 0xfac5u, 0x41eeu, 0xb030dc77caee9faauL)), h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e5624e0u, 0x7389u, 0x434cu, 0x8b35427fd36bbdaeuL)
    }
}

