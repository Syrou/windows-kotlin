@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppActivationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppActivationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppActivationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppActivationResult_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val appResourceGroupInfo: windows.system.AppResourceGroupInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppActivationResult_7(ptr, out.ptr))
        out.value?.let { windows.system.AppResourceGroupInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6b528900u, 0xf46eu, 0x4eb0u, 0xaa6c38af557cf9eduL)
    }
}

private fun abiIAppDiagnosticInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_AppResourceGroupInfo: CValue<GUID> get() = guidOf(0xbd7d69a0u, 0xd57u, 0x5148u, 0x8b2349a08654f0c7uL)

private fun abiIVector_1_6_19662(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_19663(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AppResourceGroupInfo: CValue<GUID> get() = guidOf(0x480079cu, 0xfd03u, 0x59e3u, 0xaba396f9f9206070uL)

private fun abiIVectorView_1_6_19664(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_19665(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AppResourceGroupInfo(ptr: COpaquePointer) : ComVector<windows.system.AppResourceGroupInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.AppResourceGroupInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19664(ptr, index, out.ptr))
        out.value?.let { windows.system.AppResourceGroupInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19665(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x480079cu, 0xfd03u, 0x59e3u, 0xaba396f9f9206070uL)
    }
}

private fun abiIVector_1_8_19666(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_19667(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_19668(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_19669(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_19670(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_19671(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_19672(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_AppResourceGroupInfo(ptr: COpaquePointer) : ComVector<windows.system.AppResourceGroupInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.AppResourceGroupInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19662(ptr, index, out.ptr))
        out.value?.let { windows.system.AppResourceGroupInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19663(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.system.IVectorView_AppResourceGroupInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19666(ptr, out.ptr))
        out.value?.let { windows.system.IVectorView_AppResourceGroupInfo(it) }
    }
    operator fun set(index: UInt, value0: windows.system.AppResourceGroupInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_10_19667(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.system.AppResourceGroupInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_11_19668(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19669(ptr, index))
        Unit
    }
    fun append(value0: windows.system.AppResourceGroupInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_13_19670(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19671(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19672(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd7d69a0u, 0xd57u, 0x5148u, 0x8b2349a08654f0c7uL)
    }
}

private fun abiIAppDiagnosticInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDiagnosticInfo2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AppActivationResult: CValue<GUID> get() = guidOf(0xb6f373b8u, 0xbd4du, 0x50bfu, 0x82b45b1d452a5f83uL)

private fun abiIAppDiagnosticInfo3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDiagnosticInfoStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_DiagnosticAccessStatus: CValue<GUID> get() = guidOf(0x61c11bbeu, 0x2618u, 0x588au, 0xa7caf60691272324uL)

private fun abiIAppDiagnosticInfoStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVector_AppDiagnosticInfo: CValue<GUID> get() = guidOf(0xd6a9d3b9u, 0xf63cu, 0x59beu, 0xa0963e9557c41182uL)

private fun abiIAppDiagnosticInfoStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_AppDiagnosticInfo: CValue<GUID> get() = guidOf(0xb0c2c7a4u, 0x78bau, 0x50fdu, 0x84fe00e02a6c1d42uL)

class IVectorView_AppDiagnosticInfo(ptr: COpaquePointer) : ComVector<windows.system.AppDiagnosticInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.AppDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19664(ptr, index, out.ptr))
        out.value?.let { windows.system.AppDiagnosticInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19665(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0c2c7a4u, 0x78bau, 0x50fdu, 0x84fe00e02a6c1d42uL)
    }
}

class IVector_AppDiagnosticInfo(ptr: COpaquePointer) : ComVector<windows.system.AppDiagnosticInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.AppDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19662(ptr, index, out.ptr))
        out.value?.let { windows.system.AppDiagnosticInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19663(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.system.IVectorView_AppDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19666(ptr, out.ptr))
        out.value?.let { windows.system.IVectorView_AppDiagnosticInfo(it) }
    }
    operator fun set(index: UInt, value0: windows.system.AppDiagnosticInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_10_19667(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.system.AppDiagnosticInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_11_19668(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19669(ptr, index))
        Unit
    }
    fun append(value0: windows.system.AppDiagnosticInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_13_19670(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19671(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19672(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9cffa2c3u, 0x7eebu, 0x599cu, 0xb94dc794b11f807fuL)
    }
}

private fun abiIAppDiagnosticInfoStatics2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDiagnosticInfoStatics2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppDiagnosticInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppDiagnosticInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val appInfo: windows.applicationmodel.AppInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDiagnosticInfo_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.AppInfo(it) }
    }
    fun getResourceGroups(): windows.system.IVector_AppResourceGroupInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDiagnosticInfo2_6(query(this@AppDiagnosticInfo.ptr, guidOf(0xdf46fbd7u, 0x191au, 0x446cu, 0x94738fbc2374a354uL)), out.ptr))
        out.value?.let { windows.system.IVector_AppResourceGroupInfo(it) }
    }
    fun createResourceGroupWatcher(): windows.system.AppResourceGroupInfoWatcher? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDiagnosticInfo2_7(query(this@AppDiagnosticInfo.ptr, guidOf(0xdf46fbd7u, 0x191au, 0x446cu, 0x94738fbc2374a354uL)), out.ptr))
        out.value?.let { windows.system.AppResourceGroupInfoWatcher(it) }
    }
    suspend fun launchAsync(): windows.system.AppActivationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppDiagnosticInfo3_6(query(this@AppDiagnosticInfo.ptr, guidOf(0xc895c63du, 0xdd61u, 0x4c65u, 0xbabd81a10b4f9815uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x966e2307u, 0xd529u, 0x50eau, 0x98728dfb35cfeffduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.system.AppActivationResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe348a69au, 0x8889u, 0x4ca3u, 0xbe07d5ffff5f0804uL)
        fun createWatcher(): windows.system.AppDiagnosticInfoWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppDiagnosticInfoStatics2_6(factory("Windows.System.AppDiagnosticInfo", guidOf(0x5b24b86u, 0x1000u, 0x4c90u, 0xbb9f7235071c50feuL)), out.ptr))
            out.value?.let { windows.system.AppDiagnosticInfoWatcher(it) }
        }
    
        suspend fun requestAccessAsync(): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppDiagnosticInfoStatics2_7(factory("Windows.System.AppDiagnosticInfo", guidOf(0x5b24b86u, 0x1000u, 0x4c90u, 0xbb9f7235071c50feuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5d1302d7u, 0x5497u, 0x5a92u, 0xbf43eb8b50679aabuL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestInfoForPackageAsync(packageFamilyName: String): windows.system.IVector_AppDiagnosticInfo? {
            val operation = memScoped {
                val h0 = hstringOf(packageFamilyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppDiagnosticInfoStatics2_8(factory("Windows.System.AppDiagnosticInfo", guidOf(0x5b24b86u, 0x1000u, 0x4c90u, 0xbb9f7235071c50feuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcc3f5f7eu, 0x4160u, 0x567fu, 0xa0f6aa9aeb187af3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVector_AppDiagnosticInfo(it) }
                }
            }
        }
    
        suspend fun requestInfoForAppAsync(): windows.system.IVector_AppDiagnosticInfo? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppDiagnosticInfoStatics2_9(factory("Windows.System.AppDiagnosticInfo", guidOf(0x5b24b86u, 0x1000u, 0x4c90u, 0xbb9f7235071c50feuL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcc3f5f7eu, 0x4160u, 0x567fu, 0xa0f6aa9aeb187af3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVector_AppDiagnosticInfo(it) }
                }
            }
        }
    
        suspend fun requestInfoForAppAsync(appUserModelId: String): windows.system.IVector_AppDiagnosticInfo? {
            val operation = memScoped {
                val h0 = hstringOf(appUserModelId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppDiagnosticInfoStatics2_10(factory("Windows.System.AppDiagnosticInfo", guidOf(0x5b24b86u, 0x1000u, 0x4c90u, 0xbb9f7235071c50feuL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcc3f5f7eu, 0x4160u, 0x567fu, 0xa0f6aa9aeb187af3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVector_AppDiagnosticInfo(it) }
                }
            }
        }
    
        suspend fun requestInfoAsync(): windows.system.IVector_AppDiagnosticInfo? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAppDiagnosticInfoStatics_6(factory("Windows.System.AppDiagnosticInfo", guidOf(0xce6925bfu, 0x10cau, 0x40c8u, 0xa9cac5c96501866euL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcc3f5f7eu, 0x4160u, 0x567fu, 0xa0f6aa9aeb187af3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVector_AppDiagnosticInfo(it) }
                }
            }
        }
    
    }
}

private fun abiIAppDiagnosticInfoWatcher_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppDiagnosticInfoWatcher_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppDiagnosticInfoWatcher_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AppDiagnosticInfoWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAdded(handler: (windows.system.AppDiagnosticInfoWatcher?, windows.system.AppDiagnosticInfoWatcherEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x7c8c6f9fu, 0xd6bfu, 0x5566u, 0xb01339c141e0ff8cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.AppDiagnosticInfoWatcher(it) }
            val p1 = lent(a1) { windows.system.AppDiagnosticInfoWatcherEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.system.AppDiagnosticInfoWatcher?, windows.system.AppDiagnosticInfoWatcherEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x7c8c6f9fu, 0xd6bfu, 0x5566u, 0xb01339c141e0ff8cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.AppDiagnosticInfoWatcher(it) }
            val p1 = lent(a1) { windows.system.AppDiagnosticInfoWatcherEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.system.AppDiagnosticInfoWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x895dee2fu, 0xe0f2u, 0x5304u, 0xa40e1c67a2c058aauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.AppDiagnosticInfoWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.system.AppDiagnosticInfoWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x895dee2fu, 0xe0f2u, 0x5304u, 0xa40e1c67a2c058aauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.AppDiagnosticInfoWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppDiagnosticInfoWatcher_14(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIAppDiagnosticInfoWatcher_15(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAppDiagnosticInfoWatcher_16(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75575070u, 0x1d3u, 0x489au, 0x932552f9cc6ede0auL)
    }
}

private fun abiIAppDiagnosticInfoWatcherEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppDiagnosticInfoWatcherEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appDiagnosticInfo: windows.system.AppDiagnosticInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppDiagnosticInfoWatcherEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.AppDiagnosticInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7017c716u, 0xe1dau, 0x4c65u, 0x99df046dff5be71auL)
    }
}

object AppDiagnosticInfoWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
    const val Aborted: Int = 5
}

private fun abiIAppExecutionStateChangeResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppExecutionStateChangeResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppExecutionStateChangeResult_6(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f039bf0u, 0xf91bu, 0x4df8u, 0xae773033ccb69114uL)
    }
}

private fun abiIAppMemoryReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppMemoryReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppMemoryReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppMemoryReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppMemoryReport2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppMemoryReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val privateCommitUsage: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppMemoryReport_6(ptr, out.ptr))
        out.value
    }
    val peakPrivateCommitUsage: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppMemoryReport_7(ptr, out.ptr))
        out.value
    }
    val totalCommitUsage: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppMemoryReport_8(ptr, out.ptr))
        out.value
    }
    val totalCommitLimit: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppMemoryReport_9(ptr, out.ptr))
        out.value
    }
    val expectedTotalCommitLimit: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppMemoryReport2_6(query(this@AppMemoryReport.ptr, guidOf(0x5f7f3738u, 0x51b7u, 0x42dcu, 0xb7ed79ba46d28857uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d65339bu, 0x4d6fu, 0x45bcu, 0x9c5ee49b3ff2758duL)
    }
}

object AppMemoryUsageLevel {
    const val Low: Int = 0
    const val Medium: Int = 1
    const val High: Int = 2
    const val OverLimit: Int = 3
}

private fun abiIAppMemoryUsageLimitChangingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppMemoryUsageLimitChangingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppMemoryUsageLimitChangingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val oldLimit: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppMemoryUsageLimitChangingEventArgs_6(ptr, out.ptr))
        out.value
    }
    val newLimit: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppMemoryUsageLimitChangingEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79f86664u, 0xfecau, 0x4da5u, 0x9e402bc63efdc979uL)
    }
}

private fun abiIAppResourceGroupBackgroundTaskReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupBackgroundTaskReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupBackgroundTaskReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppResourceGroupBackgroundTaskReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupBackgroundTaskReport_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val trigger: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupBackgroundTaskReport_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val entryPoint: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupBackgroundTaskReport_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2566e74eu, 0xb05du, 0x40c2u, 0x9dc11a4f039ea120uL)
    }
}

object AppResourceGroupEnergyQuotaState {
    const val Unknown: Int = 0
    const val Over: Int = 1
    const val Under: Int = 2
}

object AppResourceGroupExecutionState {
    const val Unknown: Int = 0
    const val Running: Int = 1
    const val Suspending: Int = 2
    const val Suspended: Int = 3
    const val NotRunning: Int = 4
}

private fun abiIAppResourceGroupInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_AppResourceGroupBackgroundTaskReport: CValue<GUID> get() = guidOf(0x80f1820au, 0xdb02u, 0x5cb2u, 0xa1285172151d1444uL)

val IID_IVectorView_AppResourceGroupBackgroundTaskReport: CValue<GUID> get() = guidOf(0x4e917da3u, 0x45abu, 0x51c3u, 0xb9e1e7d4e7a1b4e5uL)

class IVectorView_AppResourceGroupBackgroundTaskReport(ptr: COpaquePointer) : ComVector<windows.system.AppResourceGroupBackgroundTaskReport?>(ptr) {
    override operator fun get(index: UInt): windows.system.AppResourceGroupBackgroundTaskReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19664(ptr, index, out.ptr))
        out.value?.let { windows.system.AppResourceGroupBackgroundTaskReport(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19665(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e917da3u, 0x45abu, 0x51c3u, 0xb9e1e7d4e7a1b4e5uL)
    }
}

class IVector_AppResourceGroupBackgroundTaskReport(ptr: COpaquePointer) : ComVector<windows.system.AppResourceGroupBackgroundTaskReport?>(ptr) {
    override operator fun get(index: UInt): windows.system.AppResourceGroupBackgroundTaskReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19662(ptr, index, out.ptr))
        out.value?.let { windows.system.AppResourceGroupBackgroundTaskReport(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19663(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.system.IVectorView_AppResourceGroupBackgroundTaskReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19666(ptr, out.ptr))
        out.value?.let { windows.system.IVectorView_AppResourceGroupBackgroundTaskReport(it) }
    }
    operator fun set(index: UInt, value0: windows.system.AppResourceGroupBackgroundTaskReport?): Unit = memScoped {
        checkHresult(abiIVector_1_10_19667(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.system.AppResourceGroupBackgroundTaskReport?): Unit = memScoped {
        checkHresult(abiIVector_1_11_19668(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19669(ptr, index))
        Unit
    }
    fun append(value0: windows.system.AppResourceGroupBackgroundTaskReport?): Unit = memScoped {
        checkHresult(abiIVector_1_13_19670(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19671(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19672(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80f1820au, 0xdb02u, 0x5cb2u, 0xa1285172151d1444uL)
    }
}

private fun abiIAppResourceGroupInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ProcessDiagnosticInfo: CValue<GUID> get() = guidOf(0xf62e2d01u, 0xc1ddu, 0x5b60u, 0xb5da16518cba0bb0uL)

val IID_IVectorView_ProcessDiagnosticInfo: CValue<GUID> get() = guidOf(0x74ab2473u, 0x9624u, 0x5a06u, 0x90256d91e622bf8euL)

class IVectorView_ProcessDiagnosticInfo(ptr: COpaquePointer) : ComVector<windows.system.diagnostics.ProcessDiagnosticInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.diagnostics.ProcessDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19664(ptr, index, out.ptr))
        out.value?.let { windows.system.diagnostics.ProcessDiagnosticInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19665(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x74ab2473u, 0x9624u, 0x5a06u, 0x90256d91e622bf8euL)
    }
}

class IVector_ProcessDiagnosticInfo(ptr: COpaquePointer) : ComVector<windows.system.diagnostics.ProcessDiagnosticInfo?>(ptr) {
    override operator fun get(index: UInt): windows.system.diagnostics.ProcessDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19662(ptr, index, out.ptr))
        out.value?.let { windows.system.diagnostics.ProcessDiagnosticInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19663(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.system.IVectorView_ProcessDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19666(ptr, out.ptr))
        out.value?.let { windows.system.IVectorView_ProcessDiagnosticInfo(it) }
    }
    operator fun set(index: UInt, value0: windows.system.diagnostics.ProcessDiagnosticInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_10_19667(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.system.diagnostics.ProcessDiagnosticInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_11_19668(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19669(ptr, index))
        Unit
    }
    fun append(value0: windows.system.diagnostics.ProcessDiagnosticInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_13_19670(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19671(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19672(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf62e2d01u, 0xc1ddu, 0x5b60u, 0xb5da16518cba0bb0uL)
    }
}

private fun abiIAppResourceGroupInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AppExecutionStateChangeResult: CValue<GUID> get() = guidOf(0xc251cc22u, 0xaba9u, 0x59b8u, 0xbf8720677fc4924euL)

private fun abiIAppResourceGroupInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupInfo2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupInfo2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppResourceGroupInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val isShared: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppResourceGroupInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun getBackgroundTaskReports(): windows.system.IVector_AppResourceGroupBackgroundTaskReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupInfo_8(ptr, out.ptr))
        out.value?.let { windows.system.IVector_AppResourceGroupBackgroundTaskReport(it) }
    }
    fun getMemoryReport(): windows.system.AppResourceGroupMemoryReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupInfo_9(ptr, out.ptr))
        out.value?.let { windows.system.AppResourceGroupMemoryReport(it) }
    }
    fun getProcessDiagnosticInfos(): windows.system.IVector_ProcessDiagnosticInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupInfo_10(ptr, out.ptr))
        out.value?.let { windows.system.IVector_ProcessDiagnosticInfo(it) }
    }
    fun getStateReport(): windows.system.AppResourceGroupStateReport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupInfo_11(ptr, out.ptr))
        out.value?.let { windows.system.AppResourceGroupStateReport(it) }
    }
    suspend fun startSuspendAsync(): windows.system.AppExecutionStateChangeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppResourceGroupInfo2_6(query(this@AppResourceGroupInfo.ptr, guidOf(0xee9b236du, 0xd305u, 0x4d6bu, 0x92f76afdad72dedcuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc162b59au, 0xbdd2u, 0x5e4du, 0xa309b476eb97b823uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.system.AppExecutionStateChangeResult(it) }
            }
        }
    }
    suspend fun startResumeAsync(): windows.system.AppExecutionStateChangeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppResourceGroupInfo2_7(query(this@AppResourceGroupInfo.ptr, guidOf(0xee9b236du, 0xd305u, 0x4d6bu, 0x92f76afdad72dedcuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc162b59au, 0xbdd2u, 0x5e4du, 0xa309b476eb97b823uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.system.AppExecutionStateChangeResult(it) }
            }
        }
    }
    suspend fun startTerminateAsync(): windows.system.AppExecutionStateChangeResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppResourceGroupInfo2_8(query(this@AppResourceGroupInfo.ptr, guidOf(0xee9b236du, 0xd305u, 0x4d6bu, 0x92f76afdad72dedcuL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc162b59au, 0xbdd2u, 0x5e4du, 0xa309b476eb97b823uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.system.AppExecutionStateChangeResult(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb913f77au, 0xe807u, 0x49f4u, 0x845e7b8bdcfe8ee7uL)
    }
}

private fun abiIAppResourceGroupInfoWatcher_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupInfoWatcher_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppResourceGroupInfoWatcher_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class AppResourceGroupInfoWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAdded(handler: (windows.system.AppResourceGroupInfoWatcher?, windows.system.AppResourceGroupInfoWatcherEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xa7e14baeu, 0xc778u, 0x5661u, 0xa41c1ac3ac635f79uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.AppResourceGroupInfoWatcher(it) }
            val p1 = lent(a1) { windows.system.AppResourceGroupInfoWatcherEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.system.AppResourceGroupInfoWatcher?, windows.system.AppResourceGroupInfoWatcherEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xa7e14baeu, 0xc778u, 0x5661u, 0xa41c1ac3ac635f79uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.AppResourceGroupInfoWatcher(it) }
            val p1 = lent(a1) { windows.system.AppResourceGroupInfoWatcherEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.system.AppResourceGroupInfoWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xe23a2901u, 0x197au, 0x5867u, 0x87289c9db9498d76uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.AppResourceGroupInfoWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.system.AppResourceGroupInfoWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xe23a2901u, 0x197au, 0x5867u, 0x87289c9db9498d76uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.AppResourceGroupInfoWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onExecutionStateChanged(handler: (windows.system.AppResourceGroupInfoWatcher?, windows.system.AppResourceGroupInfoWatcherExecutionStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x93f9724cu, 0x17f8u, 0x5df5u, 0xa6cf2f0ab90c0a27uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.AppResourceGroupInfoWatcher(it) }
            val p1 = lent(a1) { windows.system.AppResourceGroupInfoWatcherExecutionStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppResourceGroupInfoWatcher_16(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIAppResourceGroupInfoWatcher_17(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIAppResourceGroupInfoWatcher_18(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd9b0a0fdu, 0x6e5au, 0x4c72u, 0x8b1709fec4a212bduL)
    }
}

private fun abiIAppResourceGroupInfoWatcherEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupInfoWatcherEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppResourceGroupInfoWatcherEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appDiagnosticInfos: windows.system.IVectorView_AppDiagnosticInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupInfoWatcherEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.IVectorView_AppDiagnosticInfo(it) }
    }
    val appResourceGroupInfo: windows.system.AppResourceGroupInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupInfoWatcherEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.system.AppResourceGroupInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a787637u, 0x6302u, 0x4d2fu, 0xbf891c12d0b2a6b9uL)
    }
}

private fun abiIAppResourceGroupInfoWatcherExecutionStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupInfoWatcherExecutionStateChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppResourceGroupInfoWatcherExecutionStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val appDiagnosticInfos: windows.system.IVectorView_AppDiagnosticInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupInfoWatcherExecutionStateChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.IVectorView_AppDiagnosticInfo(it) }
    }
    val appResourceGroupInfo: windows.system.AppResourceGroupInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppResourceGroupInfoWatcherExecutionStateChangedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.system.AppResourceGroupInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bdbedd7u, 0xfee6u, 0x4fd4u, 0x98dde92a2cc299f3uL)
    }
}

object AppResourceGroupInfoWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
    const val Aborted: Int = 5
}

private fun abiIAppResourceGroupMemoryReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupMemoryReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupMemoryReport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupMemoryReport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppResourceGroupMemoryReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val commitUsageLimit: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppResourceGroupMemoryReport_6(ptr, out.ptr))
        out.value
    }
    val commitUsageLevel: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppResourceGroupMemoryReport_7(ptr, out.ptr))
        out.value
    }
    val privateCommitUsage: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppResourceGroupMemoryReport_8(ptr, out.ptr))
        out.value
    }
    val totalCommitUsage: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIAppResourceGroupMemoryReport_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2c8c06b1u, 0x7db1u, 0x4c51u, 0xa2257fae2d49e431uL)
    }
}

private fun abiIAppResourceGroupStateReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppResourceGroupStateReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppResourceGroupStateReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val executionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppResourceGroupStateReport_6(ptr, out.ptr))
        out.value
    }
    val energyQuotaState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppResourceGroupStateReport_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x52849f18u, 0x2f70u, 0x4236u, 0xab40d04db0c7b931uL)
    }
}

private fun abiIAppUriHandlerHost_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUriHandlerHost_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUriHandlerHost2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUriHandlerHost2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIAppUriHandlerHostFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AppUriHandlerHost(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String) : this(newAppUriHandlerHost0(name))
    constructor() : this(activate("Windows.System.AppUriHandlerHost"))
    var name: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppUriHandlerHost_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAppUriHandlerHost_7(ptr, h0))
        }
    var isEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppUriHandlerHost2_6(query(this@AppUriHandlerHost.ptr, guidOf(0x3a0bee95u, 0x29e4u, 0x51bfu, 0x8095a3c068e3c72auL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIAppUriHandlerHost2_7(query(this@AppUriHandlerHost.ptr, guidOf(0x3a0bee95u, 0x29e4u, 0x51bfu, 0x8095a3c068e3c72auL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5d50cac5u, 0x92d2u, 0x5409u, 0xb56f7f73e10ea4c3uL)
    }
}

private fun newAppUriHandlerHost0(name: String): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAppUriHandlerHostFactory_6(factory("Windows.System.AppUriHandlerHost", guidOf(0x257c3c96u, 0xce04u, 0x5f98u, 0x96bb3ebd3e9275bbuL)), h0, out.ptr))
    out.value!!
}

private fun abiIAppUriHandlerRegistration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUriHandlerRegistration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVector_AppUriHandlerHost: CValue<GUID> get() = guidOf(0xa87e4877u, 0xf690u, 0x5883u, 0xb2bd9e3c2ab66413uL)

private fun abiIAppUriHandlerRegistration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AppUriHandlerHost: CValue<GUID> get() = guidOf(0xb5b07811u, 0x1c9eu, 0x5f97u, 0xbb5617c80b1b1a45uL)

class IVectorView_AppUriHandlerHost(ptr: COpaquePointer) : ComVector<windows.system.AppUriHandlerHost?>(ptr) {
    override operator fun get(index: UInt): windows.system.AppUriHandlerHost? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19664(ptr, index, out.ptr))
        out.value?.let { windows.system.AppUriHandlerHost(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19665(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5b07811u, 0x1c9eu, 0x5f97u, 0xbb5617c80b1b1a45uL)
    }
}

class IVector_AppUriHandlerHost(ptr: COpaquePointer) : ComVector<windows.system.AppUriHandlerHost?>(ptr) {
    override operator fun get(index: UInt): windows.system.AppUriHandlerHost? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19662(ptr, index, out.ptr))
        out.value?.let { windows.system.AppUriHandlerHost(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19663(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.system.IVectorView_AppUriHandlerHost? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19666(ptr, out.ptr))
        out.value?.let { windows.system.IVectorView_AppUriHandlerHost(it) }
    }
    operator fun set(index: UInt, value0: windows.system.AppUriHandlerHost?): Unit = memScoped {
        checkHresult(abiIVector_1_10_19667(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.system.AppUriHandlerHost?): Unit = memScoped {
        checkHresult(abiIVector_1_11_19668(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19669(ptr, index))
        Unit
    }
    fun append(value0: windows.system.AppUriHandlerHost?): Unit = memScoped {
        checkHresult(abiIVector_1_13_19670(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19671(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19672(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4a226614u, 0x2197u, 0x526au, 0xa9ff03025d18e322uL)
    }
}

val IID_IIterable_AppUriHandlerHost: CValue<GUID> get() = guidOf(0xf6e575bdu, 0xeab7u, 0x5981u, 0xba0149ff976ca186uL)

val IID_IIterator_AppUriHandlerHost: CValue<GUID> get() = guidOf(0x66078237u, 0xa994u, 0x50deu, 0xb1ea338d7cf89a2cuL)

private fun abiIIterator_1_6_19726(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_19727(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_19728(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_AppUriHandlerHost(ptr: COpaquePointer) : ComIterator<windows.system.AppUriHandlerHost?>(ptr) {
    override val current: windows.system.AppUriHandlerHost? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_19726(ptr, out.ptr))
        out.value?.let { windows.system.AppUriHandlerHost(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_19727(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_19728(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x66078237u, 0xa994u, 0x50deu, 0xb1ea338d7cf89a2cuL)
    }
}

private fun abiIIterable_1_6_19729(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_AppUriHandlerHost(ptr: COpaquePointer) : ComIterable<windows.system.AppUriHandlerHost?>(ptr) {
    override fun first(): windows.system.IIterator_AppUriHandlerHost? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_19729(ptr, out.ptr))
        out.value?.let { windows.system.IIterator_AppUriHandlerHost(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6e575bdu, 0xeab7u, 0x5981u, 0xba0149ff976ca186uL)
    }
}

private fun abiIAppUriHandlerRegistration_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVector_AppUriHandlerHost: CValue<GUID> get() = guidOf(0x4a226614u, 0x2197u, 0x526au, 0xa9ff03025d18e322uL)

private fun abiIAppUriHandlerRegistration2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUriHandlerRegistration2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUriHandlerRegistration2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppUriHandlerRegistration(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppUriHandlerRegistration_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppUriHandlerRegistration_7(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    suspend fun getAppAddedHostsAsync(): windows.system.IVector_AppUriHandlerHost? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppUriHandlerRegistration_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd725228cu, 0x1dcdu, 0x5748u, 0xa84ae5b03c41e397uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.system.IVector_AppUriHandlerHost(it) }
            }
        }
    }
    suspend fun setAppAddedHostsAsync(hosts: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = hosts?.let { query(it.ptr, guidOf(0xf6e575bdu, 0xeab7u, 0x5981u, 0xba0149ff976ca186uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppUriHandlerRegistration_9(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getAllHosts(): windows.system.IVector_AppUriHandlerHost? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppUriHandlerRegistration2_6(query(this@AppUriHandlerRegistration.ptr, guidOf(0xd54dac97u, 0xcb39u, 0x5f1fu, 0x883e01853730bd6duL)), out.ptr))
        out.value?.let { windows.system.IVector_AppUriHandlerHost(it) }
    }
    fun updateHosts(hosts: Inspectable?): Unit = memScoped {
        val q0 = hosts?.let { query(it.ptr, guidOf(0xf6e575bdu, 0xeab7u, 0x5981u, 0xba0149ff976ca186uL)) }
        checkHresult(abiIAppUriHandlerRegistration2_7(query(this@AppUriHandlerRegistration.ptr, guidOf(0xd54dac97u, 0xcb39u, 0x5f1fu, 0x883e01853730bd6duL)), q0))
        Unit
    }
    val packageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppUriHandlerRegistration2_8(query(this@AppUriHandlerRegistration.ptr, guidOf(0xd54dac97u, 0xcb39u, 0x5f1fu, 0x883e01853730bd6duL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f73aeb1u, 0x4569u, 0x5c3fu, 0x9ba099123eea32c3uL)
    }
}

private fun abiIAppUriHandlerRegistrationManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUriHandlerRegistrationManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppUriHandlerRegistrationManager2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUriHandlerRegistrationManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppUriHandlerRegistrationManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppUriHandlerRegistrationManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppUriHandlerRegistrationManagerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class AppUriHandlerRegistrationManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppUriHandlerRegistrationManager_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    fun tryGetRegistration(name: String): windows.system.AppUriHandlerRegistration? = memScoped {
        val h0 = hstringOf(name)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppUriHandlerRegistrationManager_7(ptr, h0, out.ptr))
        out.value?.let { windows.system.AppUriHandlerRegistration(it) }
    }
    val packageFamilyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppUriHandlerRegistrationManager2_6(query(this@AppUriHandlerRegistrationManager.ptr, guidOf(0xbddfcaf1u, 0xb51au, 0x5e69u, 0xaefd7088d9f2b123uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe62c9a52u, 0xac94u, 0x5750u, 0xac1b6cfb6f250263uL)
        fun getDefault(): windows.system.AppUriHandlerRegistrationManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppUriHandlerRegistrationManagerStatics_6(factory("Windows.System.AppUriHandlerRegistrationManager", guidOf(0xd5cedd9fu, 0x5729u, 0x5b76u, 0xa1d40285f295c124uL)), out.ptr))
            out.value?.let { windows.system.AppUriHandlerRegistrationManager(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.system.AppUriHandlerRegistrationManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppUriHandlerRegistrationManagerStatics_7(factory("Windows.System.AppUriHandlerRegistrationManager", guidOf(0xd5cedd9fu, 0x5729u, 0x5b76u, 0xa1d40285f295c124uL)), user?.ptr, out.ptr))
            out.value?.let { windows.system.AppUriHandlerRegistrationManager(it) }
        }
    
        fun getForPackage(packageFamilyName: String): windows.system.AppUriHandlerRegistrationManager? = memScoped {
            val h0 = hstringOf(packageFamilyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppUriHandlerRegistrationManagerStatics2_6(factory("Windows.System.AppUriHandlerRegistrationManager", guidOf(0x14f78379u, 0x6890u, 0x5080u, 0x90a798824a7f079euL)), h0, out.ptr))
            out.value?.let { windows.system.AppUriHandlerRegistrationManager(it) }
        }
    
        fun getForPackageForUser(packageFamilyName: String, user: windows.system.User?): windows.system.AppUriHandlerRegistrationManager? = memScoped {
            val h0 = hstringOf(packageFamilyName)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppUriHandlerRegistrationManagerStatics2_7(factory("Windows.System.AppUriHandlerRegistrationManager", guidOf(0x14f78379u, 0x6890u, 0x5080u, 0x90a798824a7f079euL)), h0, user?.ptr, out.ptr))
            out.value?.let { windows.system.AppUriHandlerRegistrationManager(it) }
        }
    
    }
}

object AutoUpdateTimeZoneStatus {
    const val Attempted: Int = 0
    const val TimedOut: Int = 1
    const val Failed: Int = 2
}

private fun abiIDateTimeSettingsStatics_6(self: COpaquePointer?, a0: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

class DateTimeSettings(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun setSystemDateTime(utcDateTime: windows.foundation.DateTime): Unit = memScoped {
            val s0 = allocArray<LongVar>(1)
            utcDateTime.write(s0)
            checkHresult(abiIDateTimeSettingsStatics_6(factory("Windows.System.DateTimeSettings", guidOf(0x5d2150d1u, 0x47eeu, 0x48abu, 0xa52b9f1954278d82uL)), byValue(s0, 8L)))
            Unit
        }
    
    }
}

object DiagnosticAccessStatus {
    const val Unspecified: Int = 0
    const val Denied: Int = 1
    const val Limited: Int = 2
    const val Allowed: Int = 3
}

private fun abiIDispatcherQueue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispatcherQueue_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDispatcherQueue_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIDispatcherQueue2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispatcherQueueStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DispatcherQueue(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createTimer(): windows.system.DispatcherQueueTimer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDispatcherQueue_6(ptr, out.ptr))
        out.value?.let { windows.system.DispatcherQueueTimer(it) }
    }
    fun tryEnqueue(callback: () -> Unit): Boolean = memScoped {
        val d0 = delegate0(guidOf(0xdfa2dc9cu, 0x1a2du, 0x4917u, 0x98f2939af1d6e0c8uL)) {
            callback()
        }
        defer { releaseRef(d0) }
        val out = alloc<UByteVar>()
        checkHresult(abiIDispatcherQueue_7(ptr, d0, out.ptr))
        out.value.toInt() != 0
    }
    fun tryEnqueue(priority: Int, callback: () -> Unit): Boolean = memScoped {
        val d1 = delegate0(guidOf(0xdfa2dc9cu, 0x1a2du, 0x4917u, 0x98f2939af1d6e0c8uL)) {
            callback()
        }
        defer { releaseRef(d1) }
        val out = alloc<UByteVar>()
        checkHresult(abiIDispatcherQueue_8(ptr, priority, d1, out.ptr))
        out.value.toInt() != 0
    }
    fun onShutdownStarting(handler: (windows.system.DispatcherQueue?, windows.system.DispatcherQueueShutdownStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xb58b5e24u, 0xe1c6u, 0x528eu, 0x9d9907ec8829dea5uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.DispatcherQueue(it) }
            val p1 = lent(a1) { windows.system.DispatcherQueueShutdownStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onShutdownCompleted(handler: (windows.system.DispatcherQueue?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xfe79f855u, 0x2f40u, 0x5b88u, 0xa0c34c042a05dd05uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.DispatcherQueue(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val hasThreadAccess: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDispatcherQueue2_6(query(this@DispatcherQueue.ptr, guidOf(0xc822c647u, 0x30efu, 0x506eu, 0xbd1ea647ae6675ffuL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x603e88e4u, 0xa338u, 0x4ffeu, 0xa457a5cfb9ceb899uL)
        fun getForCurrentThread(): windows.system.DispatcherQueue? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDispatcherQueueStatics_6(factory("Windows.System.DispatcherQueue", guidOf(0xa96d83d7u, 0x9371u, 0x4517u, 0x9245d0824ac12c74uL)), out.ptr))
            out.value?.let { windows.system.DispatcherQueue(it) }
        }
    
    }
}

private fun abiIDispatcherQueueController_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispatcherQueueController_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispatcherQueueControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DispatcherQueueController(ptr: COpaquePointer) : Inspectable(ptr) {
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDispatcherQueueController_6(ptr, out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }
    suspend fun shutdownQueueAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDispatcherQueueController_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x22f34e66u, 0x50dbu, 0x4e36u, 0xa98d61c01b384d20uL)
        fun createOnDedicatedThread(): windows.system.DispatcherQueueController? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDispatcherQueueControllerStatics_6(factory("Windows.System.DispatcherQueueController", guidOf(0xa6c98e0u, 0x5198u, 0x49a2u, 0xa3133f70d1f13c27uL)), out.ptr))
            out.value?.let { windows.system.DispatcherQueueController(it) }
        }
    
    }
}

object DispatcherQueuePriority {
    const val Low: Int = -10
    const val Normal: Int = 0
    const val High: Int = 10
}

private fun abiIDispatcherQueueShutdownStartingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DispatcherQueueShutdownStartingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDispatcherQueueShutdownStartingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4724c4cu, 0xff97u, 0x40c0u, 0xa226cc0aaa545e89uL)
    }
}

private fun abiIDispatcherQueueTimer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispatcherQueueTimer_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIDispatcherQueueTimer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispatcherQueueTimer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDispatcherQueueTimer_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDispatcherQueueTimer_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDispatcherQueueTimer_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class DispatcherQueueTimer(ptr: COpaquePointer) : Inspectable(ptr) {
    var interval: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIDispatcherQueueTimer_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIDispatcherQueueTimer_7(ptr, byValue(s0, 8L)))
        }
    val isRunning: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDispatcherQueueTimer_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var isRepeating: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDispatcherQueueTimer_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIDispatcherQueueTimer_10(ptr, (if (value) 1 else 0).toUByte()))
        }
    fun start(): Unit = memScoped {
        checkHresult(abiIDispatcherQueueTimer_11(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIDispatcherQueueTimer_12(ptr))
        Unit
    }
    fun onTick(handler: (windows.system.DispatcherQueueTimer?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x8b5644c8u, 0x8b57u, 0x50ceu, 0x89337ab2cc5a14efuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.DispatcherQueueTimer(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5feabb1du, 0xa31cu, 0x4727u, 0xb1ac37454649d56auL)
    }
}

val IID_IVector_IStorageItem: CValue<GUID> get() = guidOf(0x802508e2u, 0x9c2cu, 0x5b91u, 0x89a839bcf7223344uL)

val IID_IVectorView_IStorageItem: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)

class IVectorView_IStorageItem(ptr: COpaquePointer) : ComVector<windows.storage.IStorageItem?>(ptr) {
    override operator fun get(index: UInt): windows.storage.IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19664(ptr, index, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19665(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85575a41u, 0x6cbu, 0x58d0u, 0xb98a7c8f06e6e9d7uL)
    }
}

class IVector_IStorageItem(ptr: COpaquePointer) : ComVector<windows.storage.IStorageItem?>(ptr) {
    override operator fun get(index: UInt): windows.storage.IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19662(ptr, index, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19663(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.system.IVectorView_IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19666(ptr, out.ptr))
        out.value?.let { windows.system.IVectorView_IStorageItem(it) }
    }
    operator fun set(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        checkHresult(abiIVector_1_10_19667(ptr, index, q1))
        Unit
    }
    fun insertAt(index: UInt, value0: Inspectable?): Unit = memScoped {
        val q1 = value0?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        checkHresult(abiIVector_1_11_19668(ptr, index, q1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19669(ptr, index))
        Unit
    }
    fun append(value0: Inspectable?): Unit = memScoped {
        val q0 = value0?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
        checkHresult(abiIVector_1_13_19670(ptr, q0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19671(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19672(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x802508e2u, 0x9c2cu, 0x5b91u, 0x89a839bcf7223344uL)
    }
}

private fun abiIFolderLauncherOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherViewOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherViewOptions_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class FolderLauncherOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.System.FolderLauncherOptions"))
    val itemsToSelect: windows.system.IVector_IStorageItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFolderLauncherOptions_6(ptr, out.ptr))
        out.value?.let { windows.system.IVector_IStorageItem(it) }
    }
    var desiredRemainingView: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILauncherViewOptions_6(query(this@FolderLauncherOptions.ptr, guidOf(0x8a9b29f1u, 0x7ca7u, 0x49deu, 0x9bd33c5b7184f616uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILauncherViewOptions_7(query(this@FolderLauncherOptions.ptr, guidOf(0x8a9b29f1u, 0x7ca7u, 0x49deu, 0x9bd33c5b7184f616uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb91c27du, 0x6b87u, 0x432au, 0xbd04776c6f5fb2abuL)
    }
}

class ILauncherViewOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var desiredRemainingView: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILauncherViewOptions_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILauncherViewOptions_7(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8a9b29f1u, 0x7ca7u, 0x49deu, 0x9bd33c5b7184f616uL)
    }
}

private fun abiIKnownUserPropertiesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUserPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUserPropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUserPropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUserPropertiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUserPropertiesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUserPropertiesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUserPropertiesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUserPropertiesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownUserPropertiesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownUserProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val ageEnforcementRegion: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUserPropertiesStatics2_6(factory("Windows.System.KnownUserProperties", guidOf(0x5b450782u, 0xf620u, 0x577eu, 0xb1b3dd56644d79b1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val displayName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUserPropertiesStatics_6(factory("Windows.System.KnownUserProperties", guidOf(0x7755911au, 0x70c5u, 0x48e5u, 0xb6375ba3441e4ee4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val firstName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUserPropertiesStatics_7(factory("Windows.System.KnownUserProperties", guidOf(0x7755911au, 0x70c5u, 0x48e5u, 0xb6375ba3441e4ee4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val lastName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUserPropertiesStatics_8(factory("Windows.System.KnownUserProperties", guidOf(0x7755911au, 0x70c5u, 0x48e5u, 0xb6375ba3441e4ee4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val providerName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUserPropertiesStatics_9(factory("Windows.System.KnownUserProperties", guidOf(0x7755911au, 0x70c5u, 0x48e5u, 0xb6375ba3441e4ee4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val accountName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUserPropertiesStatics_10(factory("Windows.System.KnownUserProperties", guidOf(0x7755911au, 0x70c5u, 0x48e5u, 0xb6375ba3441e4ee4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val guestHost: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUserPropertiesStatics_11(factory("Windows.System.KnownUserProperties", guidOf(0x7755911au, 0x70c5u, 0x48e5u, 0xb6375ba3441e4ee4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val principalName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUserPropertiesStatics_12(factory("Windows.System.KnownUserProperties", guidOf(0x7755911au, 0x70c5u, 0x48e5u, 0xb6375ba3441e4ee4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val domainName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUserPropertiesStatics_13(factory("Windows.System.KnownUserProperties", guidOf(0x7755911au, 0x70c5u, 0x48e5u, 0xb6375ba3441e4ee4uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val sessionInitiationProtocolUri: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownUserPropertiesStatics_14(factory("Windows.System.KnownUserProperties", guidOf(0x7755911au, 0x70c5u, 0x48e5u, 0xb6375ba3441e4ee4uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

object LaunchFileStatus {
    const val Success: Int = 0
    const val AppUnavailable: Int = 1
    const val DeniedByPolicy: Int = 2
    const val FileTypeNotSupported: Int = 3
    const val Unknown: Int = 4
}

object LaunchQuerySupportStatus {
    const val Available: Int = 0
    const val AppNotInstalled: Int = 1
    const val AppUnavailable: Int = 2
    const val NotSupported: Int = 3
    const val Unknown: Int = 4
}

object LaunchQuerySupportType {
    const val Uri: Int = 0
    const val UriForResults: Int = 1
}

private fun abiILaunchUriResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILaunchUriResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LaunchUriResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILaunchUriResult_6(ptr, out.ptr))
        out.value
    }
    val result: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILaunchUriResult_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec27a8dfu, 0xf6d5u, 0x45cau, 0x913a70a40c5c8221uL)
    }
}

object LaunchUriStatus {
    const val Success: Int = 0
    const val AppUnavailable: Int = 1
    const val ProtocolUnavailable: Int = 2
    const val Unknown: Int = 3
}

val IID_IAsyncOperation_LaunchQuerySupportStatus: CValue<GUID> get() = guidOf(0xe7539992u, 0x2220u, 0x5d2du, 0x82c43d44f8750d91uL)

private fun abiILauncherStatics4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILauncherStatics4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_IVectorView_AppInfo: CValue<GUID> get() = guidOf(0x7543d91u, 0x8610u, 0x5152u, 0xb0e443d6e4cdd0cbuL)

private fun abiILauncherStatics4_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVectorView_AppInfo(ptr: COpaquePointer) : ComVector<windows.applicationmodel.AppInfo?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.AppInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19664(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.AppInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19665(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8246ed12u, 0x33e8u, 0x52b3u, 0xa5c519779de9999euL)
    }
}

val IID_IAsyncOperation_LaunchUriStatus: CValue<GUID> get() = guidOf(0xab3d721bu, 0xa4f3u, 0x5861u, 0xb034030b15233c52uL)

private fun abiILauncherStatics4_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILauncherStatics4_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiILauncherStatics4_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

val IID_IAsyncOperation_LaunchUriResult: CValue<GUID> get() = guidOf(0x7f97fc15u, 0x1cd6u, 0x54b7u, 0xa290acb60dba81a1uL)

private fun abiILauncherStatics4_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiILauncherStatics4_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiILauncherStatics5_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILauncherStatics5_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILauncherStatics5_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILauncherStatics5_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiILauncherStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILauncherStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILauncherStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILauncherStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILauncherStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILauncherStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILauncherStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILauncherStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiILauncherStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiILauncherStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiILauncherStatics2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiILauncherStatics2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILauncherStatics2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiILauncherStatics2_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILauncherStatics2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiILauncherStatics2_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class Launcher(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun queryAppUriSupportAsync(uri: windows.foundation.Uri?): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics4_6(factory("Windows.System.Launcher", guidOf(0xb9ec819fu, 0xb5a5u, 0x41c6u, 0xb3b3dd1b3178bcf2uL)), uri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x198cac52u, 0xabcdu, 0x5529u, 0x933f071cc93fd635uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun queryAppUriSupportAsync(uri: windows.foundation.Uri?, packageFamilyName: String): Int {
            val operation = memScoped {
                val h1 = hstringOf(packageFamilyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics4_7(factory("Windows.System.Launcher", guidOf(0xb9ec819fu, 0xb5a5u, 0x41c6u, 0xb3b3dd1b3178bcf2uL)), uri?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x198cac52u, 0xabcdu, 0x5529u, 0x933f071cc93fd635uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun findAppUriHandlersAsync(uri: windows.foundation.Uri?): windows.system.IVectorView_AppInfo? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics4_8(factory("Windows.System.Launcher", guidOf(0xb9ec819fu, 0xb5a5u, 0x41c6u, 0xb3b3dd1b3178bcf2uL)), uri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7f25b6fu, 0xf054u, 0x5649u, 0xa5ceb348ddc618b6uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVectorView_AppInfo(it) }
                }
            }
        }
    
        suspend fun launchUriForUserAsync(user: windows.system.User?, uri: windows.foundation.Uri?): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics4_9(factory("Windows.System.Launcher", guidOf(0xb9ec819fu, 0xb5a5u, 0x41c6u, 0xb3b3dd1b3178bcf2uL)), user?.ptr, uri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x520aa58eu, 0x40d6u, 0x5a57u, 0xa6dccb5faea5cca5uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun launchUriForUserAsync(user: windows.system.User?, uri: windows.foundation.Uri?, options: windows.system.LauncherOptions?): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics4_10(factory("Windows.System.Launcher", guidOf(0xb9ec819fu, 0xb5a5u, 0x41c6u, 0xb3b3dd1b3178bcf2uL)), user?.ptr, uri?.ptr, options?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x520aa58eu, 0x40d6u, 0x5a57u, 0xa6dccb5faea5cca5uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun launchUriForUserAsync(user: windows.system.User?, uri: windows.foundation.Uri?, options: windows.system.LauncherOptions?, inputData: windows.foundation.collections.ValueSet?): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics4_11(factory("Windows.System.Launcher", guidOf(0xb9ec819fu, 0xb5a5u, 0x41c6u, 0xb3b3dd1b3178bcf2uL)), user?.ptr, uri?.ptr, options?.ptr, inputData?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x520aa58eu, 0x40d6u, 0x5a57u, 0xa6dccb5faea5cca5uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun launchUriForResultsForUserAsync(user: windows.system.User?, uri: windows.foundation.Uri?, options: windows.system.LauncherOptions?): windows.system.LaunchUriResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics4_12(factory("Windows.System.Launcher", guidOf(0xb9ec819fu, 0xb5a5u, 0x41c6u, 0xb3b3dd1b3178bcf2uL)), user?.ptr, uri?.ptr, options?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x70a97bf8u, 0xe0a5u, 0x59bbu, 0x9174812a131d85a0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.LaunchUriResult(it) }
                }
            }
        }
    
        suspend fun launchUriForResultsForUserAsync(user: windows.system.User?, uri: windows.foundation.Uri?, options: windows.system.LauncherOptions?, inputData: windows.foundation.collections.ValueSet?): windows.system.LaunchUriResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics4_13(factory("Windows.System.Launcher", guidOf(0xb9ec819fu, 0xb5a5u, 0x41c6u, 0xb3b3dd1b3178bcf2uL)), user?.ptr, uri?.ptr, options?.ptr, inputData?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x70a97bf8u, 0xe0a5u, 0x59bbu, 0x9174812a131d85a0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.LaunchUriResult(it) }
                }
            }
        }
    
        suspend fun launchFolderPathAsync(path: String): Boolean {
            val operation = memScoped {
                val h0 = hstringOf(path)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics5_6(factory("Windows.System.Launcher", guidOf(0x5b24ef84u, 0xd895u, 0x5feau, 0x91531ac49aed9ba9uL)), h0, out.ptr))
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
    
        suspend fun launchFolderPathAsync(path: String, options: windows.system.FolderLauncherOptions?): Boolean {
            val operation = memScoped {
                val h0 = hstringOf(path)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics5_7(factory("Windows.System.Launcher", guidOf(0x5b24ef84u, 0xd895u, 0x5feau, 0x91531ac49aed9ba9uL)), h0, options?.ptr, out.ptr))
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
    
        suspend fun launchFolderPathForUserAsync(user: windows.system.User?, path: String): Boolean {
            val operation = memScoped {
                val h1 = hstringOf(path)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics5_8(factory("Windows.System.Launcher", guidOf(0x5b24ef84u, 0xd895u, 0x5feau, 0x91531ac49aed9ba9uL)), user?.ptr, h1, out.ptr))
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
    
        suspend fun launchFolderPathForUserAsync(user: windows.system.User?, path: String, options: windows.system.FolderLauncherOptions?): Boolean {
            val operation = memScoped {
                val h1 = hstringOf(path)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics5_9(factory("Windows.System.Launcher", guidOf(0x5b24ef84u, 0xd895u, 0x5feau, 0x91531ac49aed9ba9uL)), user?.ptr, h1, options?.ptr, out.ptr))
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
    
        suspend fun launchFileAsync(file: Inspectable?): Boolean {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics_6(factory("Windows.System.Launcher", guidOf(0x277151c3u, 0x9e3eu, 0x42f6u, 0x91a45dfdeb232451uL)), q0, out.ptr))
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
    
        suspend fun launchFileAsync(file: Inspectable?, options: windows.system.LauncherOptions?): Boolean {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics_7(factory("Windows.System.Launcher", guidOf(0x277151c3u, 0x9e3eu, 0x42f6u, 0x91a45dfdeb232451uL)), q0, options?.ptr, out.ptr))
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
    
        suspend fun launchUriAsync(uri: windows.foundation.Uri?): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics_8(factory("Windows.System.Launcher", guidOf(0x277151c3u, 0x9e3eu, 0x42f6u, 0x91a45dfdeb232451uL)), uri?.ptr, out.ptr))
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
    
        suspend fun launchUriAsync(uri: windows.foundation.Uri?, options: windows.system.LauncherOptions?): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics_9(factory("Windows.System.Launcher", guidOf(0x277151c3u, 0x9e3eu, 0x42f6u, 0x91a45dfdeb232451uL)), uri?.ptr, options?.ptr, out.ptr))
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
    
        suspend fun launchFolderAsync(folder: Inspectable?): Boolean {
            val operation = memScoped {
                val q0 = folder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics3_6(factory("Windows.System.Launcher", guidOf(0x234261a8u, 0x9db3u, 0x4683u, 0xaa42dc6f51d33847uL)), q0, out.ptr))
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
    
        suspend fun launchFolderAsync(folder: Inspectable?, options: windows.system.FolderLauncherOptions?): Boolean {
            val operation = memScoped {
                val q0 = folder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics3_7(factory("Windows.System.Launcher", guidOf(0x234261a8u, 0x9db3u, 0x4683u, 0xaa42dc6f51d33847uL)), q0, options?.ptr, out.ptr))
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
    
        suspend fun launchUriForResultsAsync(uri: windows.foundation.Uri?, options: windows.system.LauncherOptions?): windows.system.LaunchUriResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics2_6(factory("Windows.System.Launcher", guidOf(0x59ba2fbbu, 0x24cbu, 0x4c02u, 0xa4c48294569d54f1uL)), uri?.ptr, options?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x70a97bf8u, 0xe0a5u, 0x59bbu, 0x9174812a131d85a0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.LaunchUriResult(it) }
                }
            }
        }
    
        suspend fun launchUriForResultsAsync(uri: windows.foundation.Uri?, options: windows.system.LauncherOptions?, inputData: windows.foundation.collections.ValueSet?): windows.system.LaunchUriResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics2_7(factory("Windows.System.Launcher", guidOf(0x59ba2fbbu, 0x24cbu, 0x4c02u, 0xa4c48294569d54f1uL)), uri?.ptr, options?.ptr, inputData?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x70a97bf8u, 0xe0a5u, 0x59bbu, 0x9174812a131d85a0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.LaunchUriResult(it) }
                }
            }
        }
    
        suspend fun launchUriAsync(uri: windows.foundation.Uri?, options: windows.system.LauncherOptions?, inputData: windows.foundation.collections.ValueSet?): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics2_8(factory("Windows.System.Launcher", guidOf(0x59ba2fbbu, 0x24cbu, 0x4c02u, 0xa4c48294569d54f1uL)), uri?.ptr, options?.ptr, inputData?.ptr, out.ptr))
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
    
        suspend fun queryUriSupportAsync(uri: windows.foundation.Uri?, launchQuerySupportType: Int): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics2_9(factory("Windows.System.Launcher", guidOf(0x59ba2fbbu, 0x24cbu, 0x4c02u, 0xa4c48294569d54f1uL)), uri?.ptr, launchQuerySupportType, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x198cac52u, 0xabcdu, 0x5529u, 0x933f071cc93fd635uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun queryUriSupportAsync(uri: windows.foundation.Uri?, launchQuerySupportType: Int, packageFamilyName: String): Int {
            val operation = memScoped {
                val h2 = hstringOf(packageFamilyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics2_10(factory("Windows.System.Launcher", guidOf(0x59ba2fbbu, 0x24cbu, 0x4c02u, 0xa4c48294569d54f1uL)), uri?.ptr, launchQuerySupportType, h2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x198cac52u, 0xabcdu, 0x5529u, 0x933f071cc93fd635uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun queryFileSupportAsync(file: windows.storage.StorageFile?): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics2_11(factory("Windows.System.Launcher", guidOf(0x59ba2fbbu, 0x24cbu, 0x4c02u, 0xa4c48294569d54f1uL)), file?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x198cac52u, 0xabcdu, 0x5529u, 0x933f071cc93fd635uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun queryFileSupportAsync(file: windows.storage.StorageFile?, packageFamilyName: String): Int {
            val operation = memScoped {
                val h1 = hstringOf(packageFamilyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics2_12(factory("Windows.System.Launcher", guidOf(0x59ba2fbbu, 0x24cbu, 0x4c02u, 0xa4c48294569d54f1uL)), file?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x198cac52u, 0xabcdu, 0x5529u, 0x933f071cc93fd635uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun findUriSchemeHandlersAsync(scheme: String): windows.system.IVectorView_AppInfo? {
            val operation = memScoped {
                val h0 = hstringOf(scheme)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics2_13(factory("Windows.System.Launcher", guidOf(0x59ba2fbbu, 0x24cbu, 0x4c02u, 0xa4c48294569d54f1uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7f25b6fu, 0xf054u, 0x5649u, 0xa5ceb348ddc618b6uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVectorView_AppInfo(it) }
                }
            }
        }
    
        suspend fun findUriSchemeHandlersAsync(scheme: String, launchQuerySupportType: Int): windows.system.IVectorView_AppInfo? {
            val operation = memScoped {
                val h0 = hstringOf(scheme)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics2_14(factory("Windows.System.Launcher", guidOf(0x59ba2fbbu, 0x24cbu, 0x4c02u, 0xa4c48294569d54f1uL)), h0, launchQuerySupportType, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7f25b6fu, 0xf054u, 0x5649u, 0xa5ceb348ddc618b6uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVectorView_AppInfo(it) }
                }
            }
        }
    
        suspend fun findFileHandlersAsync(extension: String): windows.system.IVectorView_AppInfo? {
            val operation = memScoped {
                val h0 = hstringOf(extension)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILauncherStatics2_15(factory("Windows.System.Launcher", guidOf(0x59ba2fbbu, 0x24cbu, 0x4c02u, 0xa4c48294569d54f1uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7f25b6fu, 0xf054u, 0x5649u, 0xa5ceb348ddc618b6uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVectorView_AppInfo(it) }
                }
            }
        }
    
    }
}

private fun abiILauncherOptions2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILauncherOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_9(self: COpaquePointer?, a0: UByte): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILauncherOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiILauncherOptions4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherOptions4_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class LauncherOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.System.LauncherOptions"))
    var targetApplicationPackageFamilyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILauncherOptions2_6(query(this@LauncherOptions.ptr, guidOf(0x3ba08eb4u, 0x6e40u, 0x4dceu, 0xa1a32f53950afb49uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiILauncherOptions2_7(query(this@LauncherOptions.ptr, guidOf(0x3ba08eb4u, 0x6e40u, 0x4dceu, 0xa1a32f53950afb49uL)), h0))
        }
    var neighboringFilesQuery: windows.storage.search.StorageFileQueryResult?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILauncherOptions2_8(query(this@LauncherOptions.ptr, guidOf(0x3ba08eb4u, 0x6e40u, 0x4dceu, 0xa1a32f53950afb49uL)), out.ptr))
        out.value?.let { windows.storage.search.StorageFileQueryResult(it) }
    }
        set(value) = memScoped {
            checkHresult(abiILauncherOptions2_9(query(this@LauncherOptions.ptr, guidOf(0x3ba08eb4u, 0x6e40u, 0x4dceu, 0xa1a32f53950afb49uL)), value?.ptr))
        }
    var treatAsUntrusted: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILauncherOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILauncherOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var displayApplicationPicker: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILauncherOptions_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILauncherOptions_9(ptr, (if (value) 1 else 0).toUByte()))
        }
    val uI: windows.system.LauncherUIOptions? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILauncherOptions_10(ptr, out.ptr))
        out.value?.let { windows.system.LauncherUIOptions(it) }
    }
    var preferredApplicationPackageFamilyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILauncherOptions_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiILauncherOptions_12(ptr, h0))
        }
    var preferredApplicationDisplayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILauncherOptions_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiILauncherOptions_14(ptr, h0))
        }
    var fallbackUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILauncherOptions_15(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiILauncherOptions_16(ptr, value?.ptr))
        }
    var contentType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILauncherOptions_17(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiILauncherOptions_18(ptr, h0))
        }
    var ignoreAppUriHandlers: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILauncherOptions3_6(query(this@LauncherOptions.ptr, guidOf(0xf0770655u, 0x4b63u, 0x4e3au, 0x91074e687841923auL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILauncherOptions3_7(query(this@LauncherOptions.ptr, guidOf(0xf0770655u, 0x4b63u, 0x4e3au, 0x91074e687841923auL)), (if (value) 1 else 0).toUByte()))
        }
    var limitPickerToCurrentAppAndAppUriHandlers: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiILauncherOptions4_6(query(this@LauncherOptions.ptr, guidOf(0xef6fd10eu, 0xe6fbu, 0x4814u, 0xa44e57e8b9d9a01buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiILauncherOptions4_7(query(this@LauncherOptions.ptr, guidOf(0xef6fd10eu, 0xe6fbu, 0x4814u, 0xa44e57e8b9d9a01buL)), (if (value) 1 else 0).toUByte()))
        }
    var desiredRemainingView: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILauncherViewOptions_6(query(this@LauncherOptions.ptr, guidOf(0x8a9b29f1u, 0x7ca7u, 0x49deu, 0x9bd33c5b7184f616uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILauncherViewOptions_7(query(this@LauncherOptions.ptr, guidOf(0x8a9b29f1u, 0x7ca7u, 0x49deu, 0x9bd33c5b7184f616uL)), value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbafa21d8u, 0xb071u, 0x4cd8u, 0x853e341203e557d3uL)
    }
}

val IID_IReference_Point: CValue<GUID> get() = guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)

private fun abiIReference_1_6_19822(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_Point(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Point get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_19822(ptr, out))
        windows.foundation.Point.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)
    }
}

private fun abiILauncherUIOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherUIOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_Rect: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)

class IReference_Rect(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIReference_1_6_19822(ptr, out))
        windows.foundation.Rect.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)
    }
}

private fun abiILauncherUIOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherUIOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherUIOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILauncherUIOptions_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class LauncherUIOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var invocationPoint: windows.system.IReference_Point?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILauncherUIOptions_6(ptr, out.ptr))
        out.value?.let { windows.system.IReference_Point(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x84f14c22u, 0xa00au, 0x5272u, 0x8d3d82112e66df00uL)) }
            checkHresult(abiILauncherUIOptions_7(ptr, q0))
        }
    var selectionRect: windows.system.IReference_Rect?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILauncherUIOptions_8(ptr, out.ptr))
        out.value?.let { windows.system.IReference_Rect(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x80423f11u, 0x54fu, 0x5eacu, 0xafd363b6ce15e77buL)) }
            checkHresult(abiILauncherUIOptions_9(ptr, q0))
        }
    var preferredPlacement: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiILauncherUIOptions_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiILauncherUIOptions_11(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1b25da6eu, 0x8aa6u, 0x41e9u, 0x82514165f5985f49uL)
    }
}

private fun abiIMemoryManagerStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMemoryManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMemoryManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMemoryManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMemoryManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMemoryManagerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMemoryManagerStatics3_6(self: COpaquePointer?, a0: ULong, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0.toLong(), address(a1))

class MemoryManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val expectedAppMemoryUsageLimit: ULong get() = memScoped {
            val out = alloc<ULongVar>()
            checkHresult(abiIMemoryManagerStatics4_6(factory("Windows.System.MemoryManager", guidOf(0xc5a94828u, 0xe84eu, 0x4886u, 0x8a0d44b3190e3b72uL)), out.ptr))
            out.value
        }
    
        val appMemoryUsage: ULong get() = memScoped {
            val out = alloc<ULongVar>()
            checkHresult(abiIMemoryManagerStatics_6(factory("Windows.System.MemoryManager", guidOf(0x5c6c279cu, 0xd7cau, 0x4779u, 0x91884057219ce64cuL)), out.ptr))
            out.value
        }
    
        val appMemoryUsageLimit: ULong get() = memScoped {
            val out = alloc<ULongVar>()
            checkHresult(abiIMemoryManagerStatics_7(factory("Windows.System.MemoryManager", guidOf(0x5c6c279cu, 0xd7cau, 0x4779u, 0x91884057219ce64cuL)), out.ptr))
            out.value
        }
    
        val appMemoryUsageLevel: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIMemoryManagerStatics_8(factory("Windows.System.MemoryManager", guidOf(0x5c6c279cu, 0xd7cau, 0x4779u, 0x91884057219ce64cuL)), out.ptr))
            out.value
        }
    
        fun onAppMemoryUsageIncreased(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.MemoryManager", guidOf(0x5c6c279cu, 0xd7cau, 0x4779u, 0x91884057219ce64cuL)), 9, 10, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onAppMemoryUsageDecreased(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.MemoryManager", guidOf(0x5c6c279cu, 0xd7cau, 0x4779u, 0x91884057219ce64cuL)), 11, 12, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onAppMemoryUsageLimitChanging(handler: (Inspectable?, windows.system.AppMemoryUsageLimitChangingEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.MemoryManager", guidOf(0x5c6c279cu, 0xd7cau, 0x4779u, 0x91884057219ce64cuL)), 13, 14, delegate2(guidOf(0x6030e7c3u, 0xf93fu, 0x5e9cu, 0x9ba29a018d2b09c0uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.system.AppMemoryUsageLimitChangingEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun getAppMemoryReport(): windows.system.AppMemoryReport? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMemoryManagerStatics2_6(factory("Windows.System.MemoryManager", guidOf(0x6eee351fu, 0x6d62u, 0x423fu, 0x9479b01f9c9f7669uL)), out.ptr))
            out.value?.let { windows.system.AppMemoryReport(it) }
        }
    
        fun getProcessMemoryReport(): windows.system.ProcessMemoryReport? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIMemoryManagerStatics2_7(factory("Windows.System.MemoryManager", guidOf(0x6eee351fu, 0x6d62u, 0x423fu, 0x9479b01f9c9f7669uL)), out.ptr))
            out.value?.let { windows.system.ProcessMemoryReport(it) }
        }
    
        fun trySetAppMemoryUsageLimit(value0: ULong): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIMemoryManagerStatics3_6(factory("Windows.System.MemoryManager", guidOf(0x149b59ceu, 0x92adu, 0x4e35u, 0x89eb50dfb4c0d91cuL)), value0, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object PowerState {
    const val ConnectedStandby: Int = 0
    const val SleepS3: Int = 1
}

val IID_IAsyncOperation_ProcessLauncherResult: CValue<GUID> get() = guidOf(0xe6827240u, 0x7a8du, 0x51beu, 0x8d21e093268ccc15uL)

private fun abiIProcessLauncherStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProcessLauncherStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class ProcessLauncher(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun runToCompletionAsync(fileName: String, args: String): windows.system.ProcessLauncherResult? {
            val operation = memScoped {
                val h0 = hstringOf(fileName)
                val h1 = hstringOf(args)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProcessLauncherStatics_6(factory("Windows.System.ProcessLauncher", guidOf(0x33ab66e7u, 0x2d0eu, 0x448bu, 0xa6a0c13c3836d09cuL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8d787ee6u, 0x7e4u, 0x5dceu, 0x8fe5b503a1f6368cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.ProcessLauncherResult(it) }
                }
            }
        }
    
        suspend fun runToCompletionAsync(fileName: String, args: String, options: windows.system.ProcessLauncherOptions?): windows.system.ProcessLauncherResult? {
            val operation = memScoped {
                val h0 = hstringOf(fileName)
                val h1 = hstringOf(args)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProcessLauncherStatics_7(factory("Windows.System.ProcessLauncher", guidOf(0x33ab66e7u, 0x2d0eu, 0x448bu, 0xa6a0c13c3836d09cuL)), h0, h1, options?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8d787ee6u, 0x7e4u, 0x5dceu, 0x8fe5b503a1f6368cuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.ProcessLauncherResult(it) }
                }
            }
        }
    
    }
}

private fun abiIProcessLauncherOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessLauncherOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessLauncherOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessLauncherOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessLauncherOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessLauncherOptions_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessLauncherOptions_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessLauncherOptions_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessLauncherOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.System.ProcessLauncherOptions"))
    var standardInput: windows.storage.streams.IInputStream?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessLauncherOptions_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IInputStream(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIProcessLauncherOptions_7(ptr, q0))
        }
    var standardOutput: windows.storage.streams.IOutputStream?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessLauncherOptions_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIProcessLauncherOptions_9(ptr, q0))
        }
    var standardError: windows.storage.streams.IOutputStream?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessLauncherOptions_10(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IOutputStream(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            checkHresult(abiIProcessLauncherOptions_11(ptr, q0))
        }
    var workingDirectory: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProcessLauncherOptions_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIProcessLauncherOptions_13(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3080b9cfu, 0xf444u, 0x4a83u, 0xbeafa549a0f3229cuL)
    }
}

private fun abiIProcessLauncherResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessLauncherResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val exitCode: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIProcessLauncherResult_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x544c8934u, 0x86d8u, 0x4991u, 0x8e75ece8a43b6b6duL)
    }
}

private fun abiIProcessMemoryReport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProcessMemoryReport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProcessMemoryReport(ptr: COpaquePointer) : Inspectable(ptr) {
    val privateWorkingSetUsage: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryReport_6(ptr, out.ptr))
        out.value
    }
    val totalWorkingSetUsage: ULong get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIProcessMemoryReport_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x87305a8u, 0x9b70u, 0x4782u, 0x87413a982b6ce5e4uL)
    }
}

object ProcessorArchitecture {
    const val X86: Int = 0
    const val Arm: Int = 5
    const val X64: Int = 9
    const val Neutral: Int = 11
    const val Arm64: Int = 12
    const val X86OnArm64: Int = 14
    const val Unknown: Int = 65535
}

private fun abiIProtocolForResultsOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProtocolForResultsOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun reportCompleted(data: windows.foundation.collections.ValueSet?): Unit = memScoped {
        checkHresult(abiIProtocolForResultsOperation_6(ptr, data?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd581293au, 0x6de9u, 0x4d28u, 0x9378f86782e182bbuL)
    }
}

object RemoteLaunchUriStatus {
    const val Unknown: Int = 0
    const val Success: Int = 1
    const val AppUnavailable: Int = 2
    const val ProtocolUnavailable: Int = 3
    const val RemoteSystemUnavailable: Int = 4
    const val ValueSetTooLarge: Int = 5
    const val DeniedByLocalSystem: Int = 6
    const val DeniedByRemoteSystem: Int = 7
}

val IID_IAsyncOperation_RemoteLaunchUriStatus: CValue<GUID> get() = guidOf(0xbb70e5cdu, 0x62c2u, 0x5f78u, 0xac8df4b973981da4uL)

private fun abiIRemoteLauncherStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRemoteLauncherStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIRemoteLauncherStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class RemoteLauncher(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun launchUriAsync(remoteSystemConnectionRequest: windows.system.remotesystems.RemoteSystemConnectionRequest?, uri: windows.foundation.Uri?): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRemoteLauncherStatics_6(factory("Windows.System.RemoteLauncher", guidOf(0xd7db7a93u, 0xa30cu, 0x48b7u, 0x9f21051026a4e517uL)), remoteSystemConnectionRequest?.ptr, uri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3f8f4b1bu, 0xcd54u, 0x543cu, 0x817f2630487f1878uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun launchUriAsync(remoteSystemConnectionRequest: windows.system.remotesystems.RemoteSystemConnectionRequest?, uri: windows.foundation.Uri?, options: windows.system.RemoteLauncherOptions?): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRemoteLauncherStatics_7(factory("Windows.System.RemoteLauncher", guidOf(0xd7db7a93u, 0xa30cu, 0x48b7u, 0x9f21051026a4e517uL)), remoteSystemConnectionRequest?.ptr, uri?.ptr, options?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3f8f4b1bu, 0xcd54u, 0x543cu, 0x817f2630487f1878uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun launchUriAsync(remoteSystemConnectionRequest: windows.system.remotesystems.RemoteSystemConnectionRequest?, uri: windows.foundation.Uri?, options: windows.system.RemoteLauncherOptions?, inputData: windows.foundation.collections.ValueSet?): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRemoteLauncherStatics_8(factory("Windows.System.RemoteLauncher", guidOf(0xd7db7a93u, 0xa30cu, 0x48b7u, 0x9f21051026a4e517uL)), remoteSystemConnectionRequest?.ptr, uri?.ptr, options?.ptr, inputData?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x3f8f4b1bu, 0xcd54u, 0x543cu, 0x817f2630487f1878uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

private fun abiIRemoteLauncherOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteLauncherOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19664(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19665(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_19662(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_19663(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.system.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_19666(ptr, out.ptr))
        out.value?.let { windows.system.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_19667(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_19668(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_19669(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_19670(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_19671(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_19672(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIRemoteLauncherOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteLauncherOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.System.RemoteLauncherOptions"))
    var fallbackUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteLauncherOptions_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIRemoteLauncherOptions_7(ptr, value?.ptr))
        }
    val preferredAppIds: windows.system.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteLauncherOptions_8(ptr, out.ptr))
        out.value?.let { windows.system.IVector_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e3a2788u, 0x2891u, 0x4cdfu, 0xa2d69dff7d02e693uL)
    }
}

object ShutdownKind {
    const val Shutdown: Int = 0
    const val Restart: Int = 1
}

private fun abiIShutdownManagerStatics_6(self: COpaquePointer?, a0: Int, a1: Long): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1)

private fun abiIShutdownManagerStatics_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIShutdownManagerStatics2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIShutdownManagerStatics2_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIShutdownManagerStatics2_8(self: COpaquePointer?, a0: Int, a1: Long): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1)

class ShutdownManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun beginShutdown(shutdownKind: Int, timeout: windows.foundation.TimeSpan): Unit = memScoped {
            val s1 = allocArray<LongVar>(1)
            timeout.write(s1)
            checkHresult(abiIShutdownManagerStatics_6(factory("Windows.System.ShutdownManager", guidOf(0x72e247edu, 0xdd5bu, 0x4d6cu, 0xb1d0c57a7bbb5f94uL)), shutdownKind, byValue(s1, 8L)))
            Unit
        }
    
        fun cancelShutdown(): Unit = memScoped {
            checkHresult(abiIShutdownManagerStatics_7(factory("Windows.System.ShutdownManager", guidOf(0x72e247edu, 0xdd5bu, 0x4d6cu, 0xb1d0c57a7bbb5f94uL))))
            Unit
        }
    
        fun isPowerStateSupported(powerState: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIShutdownManagerStatics2_6(factory("Windows.System.ShutdownManager", guidOf(0xf69a02fu, 0x9c34u, 0x43c7u, 0xa8c370b30a7f7504uL)), powerState, out.ptr))
            out.value.toInt() != 0
        }
    
        fun enterPowerState(powerState: Int): Unit = memScoped {
            checkHresult(abiIShutdownManagerStatics2_7(factory("Windows.System.ShutdownManager", guidOf(0xf69a02fu, 0x9c34u, 0x43c7u, 0xa8c370b30a7f7504uL)), powerState))
            Unit
        }
    
        fun enterPowerState(powerState: Int, wakeUpAfter: windows.foundation.TimeSpan): Unit = memScoped {
            val s1 = allocArray<LongVar>(1)
            wakeUpAfter.write(s1)
            checkHresult(abiIShutdownManagerStatics2_8(factory("Windows.System.ShutdownManager", guidOf(0xf69a02fu, 0x9c34u, 0x43c7u, 0xa8c370b30a7f7504uL)), powerState, byValue(s1, 8L)))
            Unit
        }
    
    }
}

private fun abiITimeZoneSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeZoneSettingsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeZoneSettingsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITimeZoneSettingsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AutoUpdateTimeZoneStatus: CValue<GUID> get() = guidOf(0xb69475acu, 0xa5d4u, 0x53d7u, 0xa53abb01b69620fauL)

private fun abiITimeZoneSettingsStatics2_6(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

class TimeZoneSettings(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val currentTimeZoneDisplayName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimeZoneSettingsStatics_6(factory("Windows.System.TimeZoneSettings", guidOf(0x9b3b2beau, 0xa101u, 0x41aeu, 0x9fbd028728bab73duL)), out.ptr))
            takeHstring(out.value)
        }
    
        val supportedTimeZoneDisplayNames: windows.system.IVectorView_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITimeZoneSettingsStatics_7(factory("Windows.System.TimeZoneSettings", guidOf(0x9b3b2beau, 0xa101u, 0x41aeu, 0x9fbd028728bab73duL)), out.ptr))
            out.value?.let { windows.system.IVectorView_String(it) }
        }
    
        val canChangeTimeZone: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiITimeZoneSettingsStatics_8(factory("Windows.System.TimeZoneSettings", guidOf(0x9b3b2beau, 0xa101u, 0x41aeu, 0x9fbd028728bab73duL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun changeTimeZoneByDisplayName(timeZoneDisplayName: String): Unit = memScoped {
            val h0 = hstringOf(timeZoneDisplayName)
            checkHresult(abiITimeZoneSettingsStatics_9(factory("Windows.System.TimeZoneSettings", guidOf(0x9b3b2beau, 0xa101u, 0x41aeu, 0x9fbd028728bab73duL)), h0))
            Unit
        }
    
        suspend fun autoUpdateTimeZoneAsync(timeout: windows.foundation.TimeSpan): Int {
            val operation = memScoped {
                val s0 = allocArray<LongVar>(1)
                timeout.write(s0)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiITimeZoneSettingsStatics2_6(factory("Windows.System.TimeZoneSettings", guidOf(0x555c0db8u, 0x39a8u, 0x49fau, 0xb4f6a2c7fc2842ecuL)), byValue(s0, 8L), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xc2b7624cu, 0x9f35u, 0x5074u, 0x80210633184899a7uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

private fun abiIUser_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUser_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUser_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Object: CValue<GUID> get() = guidOf(0xabf53c57u, 0xee50u, 0x5342u, 0xb52a26e3b8cc024fuL)

private fun abiIUser_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IPropertySet: CValue<GUID> get() = guidOf(0x490b0686u, 0xafd7u, 0x5037u, 0x9647d8fe248f182cuL)

private fun abiIUser_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IRandomAccessStreamReference: CValue<GUID> get() = guidOf(0x65178d50u, 0xe6a2u, 0x5d16u, 0xb24465e9725e5a0cuL)

private fun abiIUser_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_UserAgeConsentResult: CValue<GUID> get() = guidOf(0xd4df0010u, 0x172u, 0x5efau, 0xbd5c6444de94af74uL)

private fun abiIUser2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUserStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_User: CValue<GUID> get() = guidOf(0xe44ea1dfu, 0xbb85u, 0x5a8cu, 0xbddcc8e960c355c9uL)

private fun abiIUserStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_User(ptr: COpaquePointer) : ComVector<windows.system.User?>(ptr) {
    override operator fun get(index: UInt): windows.system.User? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_19664(ptr, index, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19665(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8cbd762au, 0x1222u, 0x5ee5u, 0xb745489e7a42c6ecuL)
    }
}

private fun abiIUserStatics_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIUserStatics_9(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIUserStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class User(ptr: COpaquePointer) : Inspectable(ptr) {
    val nonRoamableId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUser_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val authenticationStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUser_7(ptr, out.ptr))
        out.value
    }
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUser_8(ptr, out.ptr))
        out.value
    }
    suspend fun getPropertyAsync(value0: String): Inspectable? {
        val operation = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUser_9(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3f08262eu, 0xa2e1u, 0x5134u, 0x9297e9211f481a2duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { Inspectable(it) }
            }
        }
    }
    suspend fun getPropertiesAsync(values: Inspectable?): windows.foundation.collections.IPropertySet? {
        val operation = memScoped {
            val q0 = values?.let { query(it.ptr, guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUser_10(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x5075a55fu, 0x68bau, 0x56f2u, 0x97e69b1cbfa2c5f2uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.foundation.collections.IPropertySet(it) }
            }
        }
    }
    suspend fun getPictureAsync(desiredSize: Int): windows.storage.streams.IRandomAccessStreamReference? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUser_11(ptr, desiredSize, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x60847289u, 0xea0bu, 0x5df6u, 0x89dff2c62cba9693uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
            }
        }
    }
    suspend fun checkUserAgeConsentGroupAsync(consentGroup: Int): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUser2_6(query(this@User.ptr, guidOf(0x98ba5628u, 0xa6e3u, 0x518eu, 0x89d9d3b2b1991a10uL)), consentGroup, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x5ff26075u, 0x34fu, 0x5186u, 0x8fd39eda8da3e739uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdf9a26c6u, 0xe746u, 0x4bcdu, 0xb5d4120103c4209buL)
        fun createWatcher(): windows.system.UserWatcher? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserStatics_6(factory("Windows.System.User", guidOf(0x155eb23bu, 0x242au, 0x45e0u, 0xa2e93171fc6a7fdduL)), out.ptr))
            out.value?.let { windows.system.UserWatcher(it) }
        }
    
        suspend fun findAllAsync(): windows.system.IVectorView_User? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserStatics_7(factory("Windows.System.User", guidOf(0x155eb23bu, 0x242au, 0x45e0u, 0xa2e93171fc6a7fdduL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9870533u, 0xf7cbu, 0x569cu, 0xb797dcb48debd709uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVectorView_User(it) }
                }
            }
        }
    
        suspend fun findAllAsync(type: Int): windows.system.IVectorView_User? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserStatics_8(factory("Windows.System.User", guidOf(0x155eb23bu, 0x242au, 0x45e0u, 0xa2e93171fc6a7fdduL)), type, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9870533u, 0xf7cbu, 0x569cu, 0xb797dcb48debd709uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVectorView_User(it) }
                }
            }
        }
    
        suspend fun findAllAsync(type: Int, status: Int): windows.system.IVectorView_User? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserStatics_9(factory("Windows.System.User", guidOf(0x155eb23bu, 0x242au, 0x45e0u, 0xa2e93171fc6a7fdduL)), type, status, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9870533u, 0xf7cbu, 0x569cu, 0xb797dcb48debd709uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.IVectorView_User(it) }
                }
            }
        }
    
        fun getFromId(nonRoamableId: String): windows.system.User? = memScoped {
            val h0 = hstringOf(nonRoamableId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserStatics_10(factory("Windows.System.User", guidOf(0x155eb23bu, 0x242au, 0x45e0u, 0xa2e93171fc6a7fdduL)), h0, out.ptr))
            out.value?.let { windows.system.User(it) }
        }
    
        fun getDefault(): windows.system.User? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserStatics2_6(factory("Windows.System.User", guidOf(0x74a37e11u, 0x2eb5u, 0x4487u, 0xb0d52c6790e013e9uL)), out.ptr))
            out.value?.let { windows.system.User(it) }
        }
    
    }
}

object UserAgeConsentGroup {
    const val Child: Int = 0
    const val Minor: Int = 1
    const val Adult: Int = 2
}

object UserAgeConsentResult {
    const val NotEnforced: Int = 0
    const val Included: Int = 1
    const val NotIncluded: Int = 2
    const val Unknown: Int = 3
    const val Ambiguous: Int = 4
}

object UserAuthenticationStatus {
    const val Unauthenticated: Int = 0
    const val LocallyAuthenticated: Int = 1
    const val RemotelyAuthenticated: Int = 2
}

private fun abiIUserAuthenticationStatusChangeDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class UserAuthenticationStatusChangeDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIUserAuthenticationStatusChangeDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88b59568u, 0xbb30u, 0x42fbu, 0xa270e9902e40efa7uL)
    }
}

private fun abiIUserAuthenticationStatusChangingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserAuthenticationStatusChangingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserAuthenticationStatusChangingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserAuthenticationStatusChangingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserAuthenticationStatusChangingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.system.UserAuthenticationStatusChangeDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserAuthenticationStatusChangingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.UserAuthenticationStatusChangeDeferral(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserAuthenticationStatusChangingEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val newStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserAuthenticationStatusChangingEventArgs_8(ptr, out.ptr))
        out.value
    }
    val currentStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserAuthenticationStatusChangingEventArgs_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c030f28u, 0xa711u, 0x4c1eu, 0xab4804179c15938fuL)
    }
}

private fun abiIUserChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UserWatcherUpdateKind: CValue<GUID> get() = guidOf(0x92b358cdu, 0xc1cau, 0x5552u, 0x9e2e67e2d6ead4d1uL)

class IVectorView_UserWatcherUpdateKind(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_19664(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_19665(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92b358cdu, 0xc1cau, 0x5552u, 0x9e2e67e2d6ead4d1uL)
    }
}

private fun abiIUserChangedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val changedPropertyKinds: windows.system.IVectorView_UserWatcherUpdateKind? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserChangedEventArgs2_6(query(this@UserChangedEventArgs.ptr, guidOf(0x6b2ccb44u, 0x6f01u, 0x560cu, 0x97adfc7f32ec581fuL)), out.ptr))
        out.value?.let { windows.system.IVectorView_UserWatcherUpdateKind(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x86459dcu, 0x18c6u, 0x48dbu, 0xbc99724fb9203cccuL)
    }
}

private fun abiIUserDeviceAssociationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserDeviceAssociation(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun findUserFromDeviceId(deviceId: String): windows.system.User? = memScoped {
            val h0 = hstringOf(deviceId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserDeviceAssociationStatics_6(factory("Windows.System.UserDeviceAssociation", guidOf(0x7e491e14u, 0xf85au, 0x4c07u, 0x8da97fe3d0542343uL)), h0, out.ptr))
            out.value?.let { windows.system.User(it) }
        }
    
        fun onUserDeviceAssociationChanged(handler: (Inspectable?, windows.system.UserDeviceAssociationChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.UserDeviceAssociation", guidOf(0x7e491e14u, 0xf85au, 0x4c07u, 0x8da97fe3d0542343uL)), 7, 8, delegate2(guidOf(0xd3a3d4c5u, 0xd8b6u, 0x5a0eu, 0x88eda5499c377be3uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.system.UserDeviceAssociationChangedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

private fun abiIUserDeviceAssociationChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDeviceAssociationChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserDeviceAssociationChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserDeviceAssociationChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDeviceAssociationChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val newUser: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDeviceAssociationChangedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val oldUser: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserDeviceAssociationChangedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd1f6f6cu, 0xbb5du, 0x4d7bu, 0xa5f0c8cd11a38d42uL)
    }
}

private fun abiIUserPicker_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserPicker_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUserPicker_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserPicker_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_User: CValue<GUID> get() = guidOf(0xa895d2f9u, 0x2399u, 0x5104u, 0xa5325ba44ab4b165uL)

private fun abiIUserPicker_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserPickerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserPicker(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.System.UserPicker"))
    var allowGuestAccounts: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUserPicker_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUserPicker_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var suggestedSelectedUser: windows.system.User?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserPicker_8(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUserPicker_9(ptr, value?.ptr))
        }
    suspend fun pickSingleUserAsync(): windows.system.User? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserPicker_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf913e3a2u, 0xd1c5u, 0x5308u, 0xbecf4c2d8167824auL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.system.User(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d548008u, 0xf1e3u, 0x4a6cu, 0x8ddca9bb0f488aeduL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUserPickerStatics_6(factory("Windows.System.UserPicker", guidOf(0xde3290dcu, 0x7e73u, 0x4df6u, 0xa1ae4d7eca82b40duL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

object UserPictureSize {
    const val Size64x64: Int = 0
    const val Size208x208: Int = 1
    const val Size424x424: Int = 2
    const val Size1080x1080: Int = 3
}

object UserType {
    const val LocalUser: Int = 0
    const val RemoteUser: Int = 1
    const val LocalGuest: Int = 2
    const val RemoteGuest: Int = 3
    const val SystemManaged: Int = 4
}

private fun abiIUserWatcher_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserWatcher_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUserWatcher_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class UserWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserWatcher_6(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIUserWatcher_7(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIUserWatcher_8(ptr))
        Unit
    }
    fun onAdded(handler: (windows.system.UserWatcher?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0xeb9d0454u, 0x25dbu, 0x5620u, 0x98b8be4c5d0dbc67uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.UserWatcher(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.system.UserWatcher?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xeb9d0454u, 0x25dbu, 0x5620u, 0x98b8be4c5d0dbc67uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.UserWatcher(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdated(handler: (windows.system.UserWatcher?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0xeb9d0454u, 0x25dbu, 0x5620u, 0x98b8be4c5d0dbc67uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.UserWatcher(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAuthenticationStatusChanged(handler: (windows.system.UserWatcher?, windows.system.UserChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0xeb9d0454u, 0x25dbu, 0x5620u, 0x98b8be4c5d0dbc67uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.UserWatcher(it) }
            val p1 = lent(a1) { windows.system.UserChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAuthenticationStatusChanging(handler: (windows.system.UserWatcher?, windows.system.UserAuthenticationStatusChangingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 17, 18, delegate2(guidOf(0x9ec3d9d5u, 0xb413u, 0x51dfu, 0x8c64640e3356e351uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.UserWatcher(it) }
            val p1 = lent(a1) { windows.system.UserAuthenticationStatusChangingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.system.UserWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 19, 20, delegate2(guidOf(0xf155e0ffu, 0xdbb5u, 0x5c34u, 0xac0c7e291e3300abuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.UserWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.system.UserWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 21, 22, delegate2(guidOf(0xf155e0ffu, 0xdbb5u, 0x5c34u, 0xac0c7e291e3300abuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.system.UserWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x155eb23bu, 0x242au, 0x45e0u, 0xa2e93171fc6a7fbbuL)
    }
}

object UserWatcherStatus {
    const val Created: Int = 0
    const val Started: Int = 1
    const val EnumerationCompleted: Int = 2
    const val Stopping: Int = 3
    const val Stopped: Int = 4
    const val Aborted: Int = 5
}

object UserWatcherUpdateKind {
    const val Properties: Int = 0
    const val Picture: Int = 1
}

object VirtualKey {
    const val None: Int = 0
    const val LeftButton: Int = 1
    const val RightButton: Int = 2
    const val Cancel: Int = 3
    const val MiddleButton: Int = 4
    const val XButton1: Int = 5
    const val XButton2: Int = 6
    const val Back: Int = 8
    const val Tab: Int = 9
    const val Clear: Int = 12
    const val Enter: Int = 13
    const val Shift: Int = 16
    const val Control: Int = 17
    const val Menu: Int = 18
    const val Pause: Int = 19
    const val CapitalLock: Int = 20
    const val Kana: Int = 21
    const val Hangul: Int = 21
    const val ImeOn: Int = 22
    const val Junja: Int = 23
    const val Final: Int = 24
    const val Hanja: Int = 25
    const val Kanji: Int = 25
    const val ImeOff: Int = 26
    const val Escape: Int = 27
    const val Convert: Int = 28
    const val NonConvert: Int = 29
    const val Accept: Int = 30
    const val ModeChange: Int = 31
    const val Space: Int = 32
    const val PageUp: Int = 33
    const val PageDown: Int = 34
    const val End: Int = 35
    const val Home: Int = 36
    const val Left: Int = 37
    const val Up: Int = 38
    const val Right: Int = 39
    const val Down: Int = 40
    const val Select: Int = 41
    const val Print: Int = 42
    const val Execute: Int = 43
    const val Snapshot: Int = 44
    const val Insert: Int = 45
    const val Delete: Int = 46
    const val Help: Int = 47
    const val Number0: Int = 48
    const val Number1: Int = 49
    const val Number2: Int = 50
    const val Number3: Int = 51
    const val Number4: Int = 52
    const val Number5: Int = 53
    const val Number6: Int = 54
    const val Number7: Int = 55
    const val Number8: Int = 56
    const val Number9: Int = 57
    const val A: Int = 65
    const val B: Int = 66
    const val C: Int = 67
    const val D: Int = 68
    const val E: Int = 69
    const val F: Int = 70
    const val G: Int = 71
    const val H: Int = 72
    const val I: Int = 73
    const val J: Int = 74
    const val K: Int = 75
    const val L: Int = 76
    const val M: Int = 77
    const val N: Int = 78
    const val O: Int = 79
    const val P: Int = 80
    const val Q: Int = 81
    const val R: Int = 82
    const val S: Int = 83
    const val T: Int = 84
    const val U: Int = 85
    const val V: Int = 86
    const val W: Int = 87
    const val X: Int = 88
    const val Y: Int = 89
    const val Z: Int = 90
    const val LeftWindows: Int = 91
    const val RightWindows: Int = 92
    const val Application: Int = 93
    const val Sleep: Int = 95
    const val NumberPad0: Int = 96
    const val NumberPad1: Int = 97
    const val NumberPad2: Int = 98
    const val NumberPad3: Int = 99
    const val NumberPad4: Int = 100
    const val NumberPad5: Int = 101
    const val NumberPad6: Int = 102
    const val NumberPad7: Int = 103
    const val NumberPad8: Int = 104
    const val NumberPad9: Int = 105
    const val Multiply: Int = 106
    const val Add: Int = 107
    const val Separator: Int = 108
    const val Subtract: Int = 109
    const val Decimal: Int = 110
    const val Divide: Int = 111
    const val F1: Int = 112
    const val F2: Int = 113
    const val F3: Int = 114
    const val F4: Int = 115
    const val F5: Int = 116
    const val F6: Int = 117
    const val F7: Int = 118
    const val F8: Int = 119
    const val F9: Int = 120
    const val F10: Int = 121
    const val F11: Int = 122
    const val F12: Int = 123
    const val F13: Int = 124
    const val F14: Int = 125
    const val F15: Int = 126
    const val F16: Int = 127
    const val F17: Int = 128
    const val F18: Int = 129
    const val F19: Int = 130
    const val F20: Int = 131
    const val F21: Int = 132
    const val F22: Int = 133
    const val F23: Int = 134
    const val F24: Int = 135
    const val NavigationView: Int = 136
    const val NavigationMenu: Int = 137
    const val NavigationUp: Int = 138
    const val NavigationDown: Int = 139
    const val NavigationLeft: Int = 140
    const val NavigationRight: Int = 141
    const val NavigationAccept: Int = 142
    const val NavigationCancel: Int = 143
    const val NumberKeyLock: Int = 144
    const val Scroll: Int = 145
    const val LeftShift: Int = 160
    const val RightShift: Int = 161
    const val LeftControl: Int = 162
    const val RightControl: Int = 163
    const val LeftMenu: Int = 164
    const val RightMenu: Int = 165
    const val GoBack: Int = 166
    const val GoForward: Int = 167
    const val Refresh: Int = 168
    const val Stop: Int = 169
    const val Search: Int = 170
    const val Favorites: Int = 171
    const val GoHome: Int = 172
    const val GamepadA: Int = 195
    const val GamepadB: Int = 196
    const val GamepadX: Int = 197
    const val GamepadY: Int = 198
    const val GamepadRightShoulder: Int = 199
    const val GamepadLeftShoulder: Int = 200
    const val GamepadLeftTrigger: Int = 201
    const val GamepadRightTrigger: Int = 202
    const val GamepadDPadUp: Int = 203
    const val GamepadDPadDown: Int = 204
    const val GamepadDPadLeft: Int = 205
    const val GamepadDPadRight: Int = 206
    const val GamepadMenu: Int = 207
    const val GamepadView: Int = 208
    const val GamepadLeftThumbstickButton: Int = 209
    const val GamepadRightThumbstickButton: Int = 210
    const val GamepadLeftThumbstickUp: Int = 211
    const val GamepadLeftThumbstickDown: Int = 212
    const val GamepadLeftThumbstickRight: Int = 213
    const val GamepadLeftThumbstickLeft: Int = 214
    const val GamepadRightThumbstickUp: Int = 215
    const val GamepadRightThumbstickDown: Int = 216
    const val GamepadRightThumbstickRight: Int = 217
    const val GamepadRightThumbstickLeft: Int = 218
}

object VirtualKeyModifiers {
    const val None: Int = 0
    const val Control: Int = 1
    const val Menu: Int = 2
    const val Shift: Int = 4
    const val Windows: Int = 8
}

