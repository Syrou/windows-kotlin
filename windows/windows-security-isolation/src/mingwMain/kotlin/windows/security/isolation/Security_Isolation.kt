@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.isolation

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIIsolatedWindowsEnvironment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IsolatedWindowsEnvironmentStartProcessResult: CValue<GUID> get() = guidOf(0x7ccbc39fu, 0x2baau, 0x5747u, 0xa988ffa38f14a446uL)

private fun abiIIsolatedWindowsEnvironment_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIIsolatedWindowsEnvironment_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3), address(a4))

val IID_IAsyncOperation_IsolatedWindowsEnvironmentShareFolderResult: CValue<GUID> get() = guidOf(0x89424dedu, 0xb21au, 0x55adu, 0x9d4a8e53f15464a2uL)

private fun abiIIsolatedWindowsEnvironment_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIIsolatedWindowsEnvironment_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_IsolatedWindowsEnvironmentLaunchFileResult: CValue<GUID> get() = guidOf(0xaf891fa2u, 0x3f89u, 0x5e5bu, 0xa72bdf936bb1ad45uL)

private fun abiIIsolatedWindowsEnvironment_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIIsolatedWindowsEnvironment_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIIsolatedWindowsEnvironment_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironment_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIsolatedWindowsEnvironment3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IsolatedWindowsEnvironmentShareFileResult: CValue<GUID> get() = guidOf(0x76ce76bfu, 0xec05u, 0x513du, 0x843f79af1766e490uL)

private fun abiIIsolatedWindowsEnvironment3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIIsolatedWindowsEnvironment3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIIsolatedWindowsEnvironment4_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperationWithProgress_IsolatedWindowsEnvironmentCreateResult_IsolatedWindowsEnvironmentCreateProgress: CValue<GUID> get() = guidOf(0xdf32b4b4u, 0x4508u, 0x594au, 0x830bb46ced2a4ae0uL)

private fun abiIIsolatedWindowsEnvironmentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIsolatedWindowsEnvironmentFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIIsolatedWindowsEnvironmentFactory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_IsolatedWindowsEnvironment: CValue<GUID> get() = guidOf(0x74f0ee08u, 0x295bu, 0x5b41u, 0x93cb10c4b7a7a56cuL)

private fun abiIVectorView_1_6_17949(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_17950(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IsolatedWindowsEnvironment(ptr: COpaquePointer) : ComVector<windows.security.isolation.IsolatedWindowsEnvironment?>(ptr) {
    override operator fun get(index: UInt): windows.security.isolation.IsolatedWindowsEnvironment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17949(ptr, index, out.ptr))
        out.value?.let { windows.security.isolation.IsolatedWindowsEnvironment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17950(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74f0ee08u, 0x295bu, 0x5b41u, 0x93cb10c4b7a7a56cuL)
    }
}

private fun abiIIsolatedWindowsEnvironmentFactory_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IsolatedWindowsEnvironment(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironment_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun startProcessSilentlyAsync(hostExePath: String, arguments: String, activator: Int): windows.security.isolation.IsolatedWindowsEnvironmentStartProcessResult? {
        val operation = memScoped {
            val h0 = hstringOf(hostExePath)
            val h1 = hstringOf(arguments)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironment_7(ptr, h0, h1, activator, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x687867cu, 0x5e3fu, 0x53bbu, 0x91c0cc931948d524uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentStartProcessResult(it) }
            }
        }
    }
    suspend fun startProcessSilentlyAsync(hostExePath: String, arguments: String, activator: Int, telemetryParameters: windows.security.isolation.IsolatedWindowsEnvironmentTelemetryParameters?): windows.security.isolation.IsolatedWindowsEnvironmentStartProcessResult? {
        val operation = memScoped {
            val h0 = hstringOf(hostExePath)
            val h1 = hstringOf(arguments)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironment_8(ptr, h0, h1, activator, telemetryParameters?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x687867cu, 0x5e3fu, 0x53bbu, 0x91c0cc931948d524uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentStartProcessResult(it) }
            }
        }
    }
    suspend fun shareFolderAsync(hostFolder: String, requestOptions: windows.security.isolation.IsolatedWindowsEnvironmentShareFolderRequestOptions?): windows.security.isolation.IsolatedWindowsEnvironmentShareFolderResult? {
        val operation = memScoped {
            val h0 = hstringOf(hostFolder)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironment_9(ptr, h0, requestOptions?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x555c4bcau, 0xd35bu, 0x5e94u, 0xb8e5a7e3c44bd1c1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentShareFolderResult(it) }
            }
        }
    }
    suspend fun shareFolderAsync(hostFolder: String, requestOptions: windows.security.isolation.IsolatedWindowsEnvironmentShareFolderRequestOptions?, telemetryParameters: windows.security.isolation.IsolatedWindowsEnvironmentTelemetryParameters?): windows.security.isolation.IsolatedWindowsEnvironmentShareFolderResult? {
        val operation = memScoped {
            val h0 = hstringOf(hostFolder)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironment_10(ptr, h0, requestOptions?.ptr, telemetryParameters?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x555c4bcau, 0xd35bu, 0x5e94u, 0xb8e5a7e3c44bd1c1uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentShareFolderResult(it) }
            }
        }
    }
    suspend fun launchFileWithUIAsync(appExePath: String, argumentsTemplate: String, filePath: String): windows.security.isolation.IsolatedWindowsEnvironmentLaunchFileResult? {
        val operation = memScoped {
            val h0 = hstringOf(appExePath)
            val h1 = hstringOf(argumentsTemplate)
            val h2 = hstringOf(filePath)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironment_11(ptr, h0, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x940ee865u, 0x8c8cu, 0x5b6bu, 0x88f6a0371f58b386uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentLaunchFileResult(it) }
            }
        }
    }
    suspend fun launchFileWithUIAsync(appExePath: String, argumentsTemplate: String, filePath: String, telemetryParameters: windows.security.isolation.IsolatedWindowsEnvironmentTelemetryParameters?): windows.security.isolation.IsolatedWindowsEnvironmentLaunchFileResult? {
        val operation = memScoped {
            val h0 = hstringOf(appExePath)
            val h1 = hstringOf(argumentsTemplate)
            val h2 = hstringOf(filePath)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironment_12(ptr, h0, h1, h2, telemetryParameters?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x940ee865u, 0x8c8cu, 0x5b6bu, 0x88f6a0371f58b386uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentLaunchFileResult(it) }
            }
        }
    }
    suspend fun terminateAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironment_13(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun terminateAsync(telemetryParameters: windows.security.isolation.IsolatedWindowsEnvironmentTelemetryParameters?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironment_14(ptr, telemetryParameters?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getUserInfo(): windows.security.isolation.IsolatedWindowsEnvironmentUserInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironment3_6(query(this@IsolatedWindowsEnvironment.ptr, guidOf(0xcb7fc7d2u, 0xd06eu, 0x4c26u, 0x8adadacdaaad03f5uL)), out.ptr))
        out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentUserInfo(it) }
    }
    suspend fun shareFileAsync(filePath: String, options: windows.security.isolation.IsolatedWindowsEnvironmentShareFileRequestOptions?): windows.security.isolation.IsolatedWindowsEnvironmentShareFileResult? {
        val operation = memScoped {
            val h0 = hstringOf(filePath)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironment3_7(query(this@IsolatedWindowsEnvironment.ptr, guidOf(0xcb7fc7d2u, 0xd06eu, 0x4c26u, 0x8adadacdaaad03f5uL)), h0, options?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8baca361u, 0x2935u, 0x5255u, 0x84dc1c854f4fef69uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentShareFileResult(it) }
            }
        }
    }
    suspend fun shareFileAsync(filePath: String, options: windows.security.isolation.IsolatedWindowsEnvironmentShareFileRequestOptions?, telemetryParameters: windows.security.isolation.IsolatedWindowsEnvironmentTelemetryParameters?): windows.security.isolation.IsolatedWindowsEnvironmentShareFileResult? {
        val operation = memScoped {
            val h0 = hstringOf(filePath)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironment3_8(query(this@IsolatedWindowsEnvironment.ptr, guidOf(0xcb7fc7d2u, 0xd06eu, 0x4c26u, 0x8adadacdaaad03f5uL)), h0, options?.ptr, telemetryParameters?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8baca361u, 0x2935u, 0x5255u, 0x84dc1c854f4fef69uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentShareFileResult(it) }
            }
        }
    }
    fun changePriority(Priority: Int): Unit = memScoped {
        checkHresult(abiIIsolatedWindowsEnvironment4_6(query(this@IsolatedWindowsEnvironment.ptr, guidOf(0x11e3701au, 0xdd9eu, 0x4f1bu, 0x812c4020f307f93cuL)), Priority))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41d24597u, 0xc328u, 0x4467u, 0xb37f4dfc6f60b6bcuL)
        suspend fun createAsync(options: windows.security.isolation.IsolatedWindowsEnvironmentOptions?): windows.security.isolation.IsolatedWindowsEnvironmentCreateResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIIsolatedWindowsEnvironmentFactory_6(factory("Windows.Security.Isolation.IsolatedWindowsEnvironment", guidOf(0x1aca93e7u, 0xe804u, 0x454du, 0x8466f9897c20b0f6uL)), options?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 8, guidOf(0x6c4e60b8u, 0xed93u, 0x5e10u, 0x96c5fafadb68ff31uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 10, address(out.ptr)))
                    out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentCreateResult(it) }
                }
            }
        }
    
        suspend fun createAsync(options: windows.security.isolation.IsolatedWindowsEnvironmentOptions?, telemetryParameters: windows.security.isolation.IsolatedWindowsEnvironmentTelemetryParameters?): windows.security.isolation.IsolatedWindowsEnvironmentCreateResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIIsolatedWindowsEnvironmentFactory_7(factory("Windows.Security.Isolation.IsolatedWindowsEnvironment", guidOf(0x1aca93e7u, 0xe804u, 0x454du, 0x8466f9897c20b0f6uL)), options?.ptr, telemetryParameters?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 8, guidOf(0x6c4e60b8u, 0xed93u, 0x5e10u, 0x96c5fafadb68ff31uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 10, address(out.ptr)))
                    out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentCreateResult(it) }
                }
            }
        }
    
        fun getById(environmentId: String): windows.security.isolation.IsolatedWindowsEnvironment? = memScoped {
            val h0 = hstringOf(environmentId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironmentFactory_8(factory("Windows.Security.Isolation.IsolatedWindowsEnvironment", guidOf(0x1aca93e7u, 0xe804u, 0x454du, 0x8466f9897c20b0f6uL)), h0, out.ptr))
            out.value?.let { windows.security.isolation.IsolatedWindowsEnvironment(it) }
        }
    
        fun findByOwnerId(environmentOwnerId: String): windows.security.isolation.IVectorView_IsolatedWindowsEnvironment? = memScoped {
            val h0 = hstringOf(environmentOwnerId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironmentFactory_9(factory("Windows.Security.Isolation.IsolatedWindowsEnvironment", guidOf(0x1aca93e7u, 0xe804u, 0x454du, 0x8466f9897c20b0f6uL)), h0, out.ptr))
            out.value?.let { windows.security.isolation.IVectorView_IsolatedWindowsEnvironment(it) }
        }
    
    }
}

object IsolatedWindowsEnvironmentActivator {
    const val System: Int = 0
    const val User: Int = 1
}

object IsolatedWindowsEnvironmentAllowedClipboardFormats {
    const val None: Int = 0
    const val Text: Int = 1
    const val Image: Int = 2
    const val Rtf: Int = 4
}

object IsolatedWindowsEnvironmentAvailablePrinters {
    const val None: Int = 0
    const val Local: Int = 1
    const val Network: Int = 2
    const val SystemPrintToPdf: Int = 4
    const val SystemPrintToXps: Int = 8
}

object IsolatedWindowsEnvironmentClipboardCopyPasteDirections {
    const val None: Int = 0
    const val HostToIsolatedWindowsEnvironment: Int = 1
    const val IsolatedWindowsEnvironmentToHost: Int = 2
}

data class IsolatedWindowsEnvironmentCreateProgress(val state: Int, val percentComplete: UInt) {
    fun write(memory: COpaquePointer) {
        fieldAt<IntVar>(memory, 0L).value = state
        fieldAt<UIntVar>(memory, 4L).value = percentComplete
    }

    companion object {
        fun read(memory: COpaquePointer): IsolatedWindowsEnvironmentCreateProgress = IsolatedWindowsEnvironmentCreateProgress(fieldAt<IntVar>(memory, 0L).value, fieldAt<UIntVar>(memory, 4L).value)
    }
}

private fun abiIIsolatedWindowsEnvironmentCreateResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentCreateResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentCreateResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentCreateResult2_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IsolatedWindowsEnvironmentCreateResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentCreateResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIsolatedWindowsEnvironmentCreateResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val environment: windows.security.isolation.IsolatedWindowsEnvironment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentCreateResult_8(ptr, out.ptr))
        out.value?.let { windows.security.isolation.IsolatedWindowsEnvironment(it) }
    }
    fun changeCreationPriority(priority: Int): Unit = memScoped {
        checkHresult(abiIIsolatedWindowsEnvironmentCreateResult2_6(query(this@IsolatedWindowsEnvironmentCreateResult.ptr, guidOf(0xa547dbc7u, 0x61d4u, 0x4fb8u, 0xab5cedefa3d388aduL)), priority))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef9a5e58u, 0xdcd7u, 0x45c2u, 0x9c85ab642a715e8euL)
    }
}

object IsolatedWindowsEnvironmentCreateStatus {
    const val Success: Int = 0
    const val FailureByPolicy: Int = 1
    const val UnknownFailure: Int = 2
}

object IsolatedWindowsEnvironmentCreationPriority {
    const val Low: Int = 0
    const val Normal: Int = 1
}

private fun abiIIsolatedWindowsEnvironmentFile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentFile_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIIsolatedWindowsEnvironmentFile2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentFile2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentFile(ptr: COpaquePointer) : Inspectable(ptr) {
    val hostPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentFile_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIIsolatedWindowsEnvironmentFile_8(ptr))
        Unit
    }
    val guestPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentFile2_6(query(this@IsolatedWindowsEnvironmentFile.ptr, guidOf(0x4eeb8decu, 0xad5du, 0x4b0au, 0xb754f36c3d46d684uL)), out.ptr))
        takeHstring(out.value)
    }
    val isReadOnly: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentFile2_7(query(this@IsolatedWindowsEnvironmentFile.ptr, guidOf(0x4eeb8decu, 0xad5du, 0x4b0au, 0xb754f36c3d46d684uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d5ae1efu, 0x29fu, 0x4101u, 0x8c35fe91bf9cd5f0uL)
    }
}

private fun abiIIsolatedWindowsEnvironmentHostStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IsolatedWindowsEnvironmentHostError: CValue<GUID> get() = guidOf(0xa830f621u, 0xa4aeu, 0x5f5cu, 0xa003985fe3e01e51uL)

class IVectorView_IsolatedWindowsEnvironmentHostError(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_17949(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17950(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa830f621u, 0xa4aeu, 0x5f5cu, 0xa003985fe3e01e51uL)
    }
}

private fun abiIIsolatedWindowsEnvironmentHostStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentHost(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val isReady: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIIsolatedWindowsEnvironmentHostStatics_6(factory("Windows.Security.Isolation.IsolatedWindowsEnvironmentHost", guidOf(0x2c0e22c7u, 0x5a0u, 0x517au, 0xb81c6ee8790c381fuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val hostErrors: windows.security.isolation.IVectorView_IsolatedWindowsEnvironmentHostError? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironmentHostStatics_7(factory("Windows.Security.Isolation.IsolatedWindowsEnvironmentHost", guidOf(0x2c0e22c7u, 0x5a0u, 0x517au, 0xb81c6ee8790c381fuL)), out.ptr))
            out.value?.let { windows.security.isolation.IVectorView_IsolatedWindowsEnvironmentHostError(it) }
        }
    
    }
}

object IsolatedWindowsEnvironmentHostError {
    const val AdminPolicyIsDisabledOrNotPresent: Int = 0
    const val FeatureNotInstalled: Int = 1
    const val HardwareRequirementsNotMet: Int = 2
    const val RebootRequired: Int = 3
    const val UnknownError: Int = 4
}

private fun abiIIsolatedWindowsEnvironmentLaunchFileResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentLaunchFileResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentLaunchFileResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentLaunchFileResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentLaunchFileResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIsolatedWindowsEnvironmentLaunchFileResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val file: windows.security.isolation.IsolatedWindowsEnvironmentFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentLaunchFileResult_8(ptr, out.ptr))
        out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x685d4176u, 0xf6e0u, 0x4569u, 0xb1aa215c0ff5b257uL)
    }
}

object IsolatedWindowsEnvironmentLaunchFileStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val EnvironmentUnavailable: Int = 2
    const val FileNotFound: Int = 3
    const val TimedOut: Int = 4
    const val AlreadySharedWithConflictingOptions: Int = 5
}

private fun abiIIsolatedWindowsEnvironmentOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIsolatedWindowsEnvironmentOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions_11(self: COpaquePointer?, a0: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIsolatedWindowsEnvironmentOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIsolatedWindowsEnvironmentOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIIsolatedWindowsEnvironmentOptions_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions_18(self: COpaquePointer?, a0: UByte): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIsolatedWindowsEnvironmentOptions_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions_20(self: COpaquePointer?, a0: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIsolatedWindowsEnvironmentOptions_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions_22(self: COpaquePointer?, a0: UByte): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIsolatedWindowsEnvironmentOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions3_7(self: COpaquePointer?, a0: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIsolatedWindowsEnvironmentOptions3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions3_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIsolatedWindowsEnvironmentOptions3_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOptions3_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class IsolatedWindowsEnvironmentOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Isolation.IsolatedWindowsEnvironmentOptions"))
    var environmentOwnerId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIsolatedWindowsEnvironmentOptions_7(ptr, h0))
        }
    var allowedClipboardFormats: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentOptions_9(ptr, value))
        }
    var clipboardCopyPasteDirections: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentOptions_11(ptr, value))
        }
    var availablePrinters: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentOptions_13(ptr, value))
        }
    val sharedHostFolderPath: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions_14(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sharedFolderNameInEnvironment: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions_15(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun shareHostFolderForUntrustedItems(SharedHostFolderPath: String, ShareFolderNameInEnvironment: String): Unit = memScoped {
        val h0 = hstringOf(SharedHostFolderPath)
        val h1 = hstringOf(ShareFolderNameInEnvironment)
        checkHresult(abiIIsolatedWindowsEnvironmentOptions_16(ptr, h0, h1))
        Unit
    }
    var persistUserProfile: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions_17(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentOptions_18(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allowGraphicsHardwareAcceleration: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions_19(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentOptions_20(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allowCameraAndMicrophoneAccess: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions_21(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentOptions_22(ptr, (if (value) 1 else 0).toUByte()))
        }
    var windowAnnotationOverride: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions2_6(query(this@IsolatedWindowsEnvironmentOptions.ptr, guidOf(0x10d7cc31u, 0x8b8fu, 0x4b9du, 0xb22c617103b55b08uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIIsolatedWindowsEnvironmentOptions2_7(query(this@IsolatedWindowsEnvironmentOptions.ptr, guidOf(0x10d7cc31u, 0x8b8fu, 0x4b9du, 0xb22c617103b55b08uL)), h0))
        }
    var allowedClipboardFormatsToEnvironment: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions3_6(query(this@IsolatedWindowsEnvironmentOptions.ptr, guidOf(0x98d5aa23u, 0x161fu, 0x4cd9u, 0x8a9c269b30122b0duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentOptions3_7(query(this@IsolatedWindowsEnvironmentOptions.ptr, guidOf(0x98d5aa23u, 0x161fu, 0x4cd9u, 0x8a9c269b30122b0duL)), value))
        }
    var allowedClipboardFormatsToHost: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions3_8(query(this@IsolatedWindowsEnvironmentOptions.ptr, guidOf(0x98d5aa23u, 0x161fu, 0x4cd9u, 0x8a9c269b30122b0duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentOptions3_9(query(this@IsolatedWindowsEnvironmentOptions.ptr, guidOf(0x98d5aa23u, 0x161fu, 0x4cd9u, 0x8a9c269b30122b0duL)), value))
        }
    var creationPriority: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOptions3_10(query(this@IsolatedWindowsEnvironmentOptions.ptr, guidOf(0x98d5aa23u, 0x161fu, 0x4cd9u, 0x8a9c269b30122b0duL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentOptions3_11(query(this@IsolatedWindowsEnvironmentOptions.ptr, guidOf(0x98d5aa23u, 0x161fu, 0x4cd9u, 0x8a9c269b30122b0duL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb71d98f7u, 0x61f0u, 0x4008u, 0xb2070bf9eb2d76f2uL)
    }
}

private fun abiIIsolatedWindowsEnvironmentOwnerRegistrationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIIsolatedWindowsEnvironmentOwnerRegistrationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentOwnerRegistration(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun register(ownerName: String, ownerRegistrationData: windows.security.isolation.IsolatedWindowsEnvironmentOwnerRegistrationData?): windows.security.isolation.IsolatedWindowsEnvironmentOwnerRegistrationResult? = memScoped {
            val h0 = hstringOf(ownerName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironmentOwnerRegistrationStatics_6(factory("Windows.Security.Isolation.IsolatedWindowsEnvironmentOwnerRegistration", guidOf(0x10951754u, 0x204bu, 0x5ec9u, 0x9de3df792d074a61uL)), h0, ownerRegistrationData?.ptr, out.ptr))
            out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentOwnerRegistrationResult(it) }
        }
    
        fun unregister(ownerName: String): Unit = memScoped {
            val h0 = hstringOf(ownerName)
            checkHresult(abiIIsolatedWindowsEnvironmentOwnerRegistrationStatics_7(factory("Windows.Security.Isolation.IsolatedWindowsEnvironmentOwnerRegistration", guidOf(0x10951754u, 0x204bu, 0x5ec9u, 0x9de3df792d074a61uL)), h0))
            Unit
        }
    
    }
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_17992(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_17993(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17949(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17950(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_17994(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_17995(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_17996(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_17997(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_17998(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_17999(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_18000(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_17992(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_17993(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.security.isolation.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_17994(ptr, out.ptr))
        out.value?.let { windows.security.isolation.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_17995(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_17996(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_17997(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_17998(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_17999(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_18000(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIIsolatedWindowsEnvironmentOwnerRegistrationData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOwnerRegistrationData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOwnerRegistrationData_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOwnerRegistrationData_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentOwnerRegistrationData(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Isolation.IsolatedWindowsEnvironmentOwnerRegistrationData"))
    val shareableFolders: windows.security.isolation.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOwnerRegistrationData_6(ptr, out.ptr))
        out.value?.let { windows.security.isolation.IVector_String(it) }
    }
    val processesRunnableAsSystem: windows.security.isolation.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOwnerRegistrationData_7(ptr, out.ptr))
        out.value?.let { windows.security.isolation.IVector_String(it) }
    }
    val processesRunnableAsUser: windows.security.isolation.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOwnerRegistrationData_8(ptr, out.ptr))
        out.value?.let { windows.security.isolation.IVector_String(it) }
    }
    val activationFileExtensions: windows.security.isolation.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOwnerRegistrationData_9(ptr, out.ptr))
        out.value?.let { windows.security.isolation.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf888ec22u, 0xe8cfu, 0x56c0u, 0xb1df90af4ad80e84uL)
    }
}

private fun abiIIsolatedWindowsEnvironmentOwnerRegistrationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentOwnerRegistrationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentOwnerRegistrationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentOwnerRegistrationResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIsolatedWindowsEnvironmentOwnerRegistrationResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6dab9451u, 0x6169u, 0x55dfu, 0x8f51790e99d7277duL)
    }
}

object IsolatedWindowsEnvironmentOwnerRegistrationStatus {
    const val Success: Int = 0
    const val InvalidArgument: Int = 1
    const val AccessDenied: Int = 2
    const val InsufficientMemory: Int = 3
    const val UnknownFailure: Int = 4
}

private fun abiIIsolatedWindowsEnvironmentPostMessageResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentPostMessageResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentPostMessageResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentPostMessageResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIsolatedWindowsEnvironmentPostMessageResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdfa28fau, 0x2ef0u, 0x4d8fu, 0xb3413171b2df93b1uL)
    }
}

object IsolatedWindowsEnvironmentPostMessageStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val EnvironmentUnavailable: Int = 2
}

private fun abiIIsolatedWindowsEnvironmentProcess_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentProcess_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentProcess_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIIsolatedWindowsEnvironmentProcess_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIIsolatedWindowsEnvironmentProcess_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentProcess(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentProcess_6(ptr, out.ptr))
        out.value
    }
    val exitCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentProcess_7(ptr, out.ptr))
        out.value
    }
    fun waitForExit(): Unit = memScoped {
        checkHresult(abiIIsolatedWindowsEnvironmentProcess_8(ptr))
        Unit
    }
    fun waitForExitWithTimeout(timeoutMilliseconds: UInt): Unit = memScoped {
        checkHresult(abiIIsolatedWindowsEnvironmentProcess_9(ptr, timeoutMilliseconds))
        Unit
    }
    suspend fun waitForExitAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironmentProcess_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa858c3efu, 0x8172u, 0x4f10u, 0xaf93cbe60af88d09uL)
    }
}

object IsolatedWindowsEnvironmentProcessState {
    const val Running: Int = 1
    const val Aborted: Int = 2
    const val Completed: Int = 3
}

object IsolatedWindowsEnvironmentProgressState {
    const val Queued: Int = 0
    const val Processing: Int = 1
    const val Completed: Int = 2
    const val Creating: Int = 3
    const val Retrying: Int = 4
    const val Starting: Int = 5
    const val Finalizing: Int = 6
}

private fun abiIIsolatedWindowsEnvironmentShareFileRequestOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentShareFileRequestOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class IsolatedWindowsEnvironmentShareFileRequestOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Isolation.IsolatedWindowsEnvironmentShareFileRequestOptions"))
    var allowWrite: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentShareFileRequestOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentShareFileRequestOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9190ed8u, 0xfd0u, 0x4946u, 0xbb88117a60737b61uL)
    }
}

private fun abiIIsolatedWindowsEnvironmentShareFileResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentShareFileResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentShareFileResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentShareFileResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentShareFileResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIsolatedWindowsEnvironmentShareFileResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val file: windows.security.isolation.IsolatedWindowsEnvironmentFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentShareFileResult_8(ptr, out.ptr))
        out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaec7caa7u, 0x9ac6u, 0x4bf5u, 0x8b915c1adf0d7d00uL)
    }
}

object IsolatedWindowsEnvironmentShareFileStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val EnvironmentUnavailable: Int = 2
    const val AlreadySharedWithConflictingOptions: Int = 3
    const val FileNotFound: Int = 4
    const val AccessDenied: Int = 5
}

private fun abiIIsolatedWindowsEnvironmentShareFolderRequestOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentShareFolderRequestOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class IsolatedWindowsEnvironmentShareFolderRequestOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Isolation.IsolatedWindowsEnvironmentShareFolderRequestOptions"))
    var allowWrite: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentShareFolderRequestOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIIsolatedWindowsEnvironmentShareFolderRequestOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc405eb7du, 0x7053u, 0x4f6au, 0x9b87746846ed19b2uL)
    }
}

private fun abiIIsolatedWindowsEnvironmentShareFolderResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentShareFolderResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentShareFolderResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentShareFolderResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIsolatedWindowsEnvironmentShareFolderResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x556ba72eu, 0xca9du, 0x4211u, 0xb1431cedc86eb2feuL)
    }
}

object IsolatedWindowsEnvironmentShareFolderStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val EnvironmentUnavailable: Int = 2
    const val FolderNotFound: Int = 3
    const val AccessDenied: Int = 4
}

object IsolatedWindowsEnvironmentSignInProgress {
    const val Connecting: Int = 0
    const val Connected: Int = 1
    const val Authenticating: Int = 2
    const val SettingUpAccount: Int = 3
    const val Finalizing: Int = 4
    const val Completed: Int = 5
}

private fun abiIIsolatedWindowsEnvironmentStartProcessResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentStartProcessResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentStartProcessResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentStartProcessResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentStartProcessResult_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIIsolatedWindowsEnvironmentStartProcessResult_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val process: windows.security.isolation.IsolatedWindowsEnvironmentProcess? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentStartProcessResult_8(ptr, out.ptr))
        out.value?.let { windows.security.isolation.IsolatedWindowsEnvironmentProcess(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8fa1dc2fu, 0x57dau, 0x4bb5u, 0x9c06fa072d2032e2uL)
    }
}

object IsolatedWindowsEnvironmentStartProcessStatus {
    const val Success: Int = 0
    const val UnknownFailure: Int = 1
    const val EnvironmentUnavailable: Int = 2
    const val FileNotFound: Int = 3
    const val AppNotRegistered: Int = 4
}

class IsolatedWindowsEnvironmentTelemetryParameters(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Security.Isolation.IsolatedWindowsEnvironmentTelemetryParameters"))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebdb3cabu, 0x7a3au, 0x4524u, 0xa0f4f96e284d33cduL)
    }
}

private fun abiIIsolatedWindowsEnvironmentUserInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIsolatedWindowsEnvironmentUserInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIIsolatedWindowsEnvironmentUserInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperationWithProgress_Boolean_IsolatedWindowsEnvironmentSignInProgress: CValue<GUID> get() = guidOf(0x3342214cu, 0x85a9u, 0x5729u, 0xb0f1fc667640078auL)

private fun abiIIsolatedWindowsEnvironmentUserInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IsolatedWindowsEnvironmentUserInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val environmentUserSid: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentUserInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val environmentUserName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIsolatedWindowsEnvironmentUserInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun tryWaitForSignInAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironmentUserInfo_8(ptr, out.ptr))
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
    suspend fun tryWaitForSignInWithProgressAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIIsolatedWindowsEnvironmentUserInfo2_6(query(this@IsolatedWindowsEnvironmentUserInfo.ptr, guidOf(0xb0bdd5ddu, 0x91d7u, 0x481eu, 0x94f22a5a6bdf9383uL)), out.ptr))
            out.value!!
        }
        return await(operation, 8, guidOf(0xe55295a4u, 0xd669u, 0x5922u, 0xbf42bbe7eaeb4596uL)) { op ->
            memScoped {
                val out = alloc<UByteVar>()
                checkHresult(call1(op, 10, address(out.ptr)))
                out.value.toInt() != 0
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a9c75aeu, 0x69bau, 0x4001u, 0x96fc19a02703b340uL)
    }
}

class IsolatedWindowsHostMessenger(ptr: COpaquePointer) : Inspectable(ptr) {
}

