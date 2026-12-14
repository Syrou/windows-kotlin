@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.update

import kotlinx.cinterop.*
import windows.runtime.*

object SystemUpdateAttentionRequiredReason {
    const val None: Int = 0
    const val NetworkRequired: Int = 1
    const val InsufficientDiskSpace: Int = 2
    const val InsufficientBattery: Int = 3
    const val UpdateBlocked: Int = 4
}

private fun abiISystemUpdateItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemUpdateItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemUpdateItem_6(ptr, out.ptr))
        out.value
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemUpdateItem_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemUpdateItem_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemUpdateItem_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val revision: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiISystemUpdateItem_10(ptr, out.ptr))
        out.value
    }
    val downloadProgress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISystemUpdateItem_11(ptr, out.ptr))
        out.value
    }
    val installProgress: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiISystemUpdateItem_12(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISystemUpdateItem_13(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x779740ebu, 0x5624u, 0x519eu, 0xa8e209e9173b3fb7uL)
    }
}

object SystemUpdateItemState {
    const val NotStarted: Int = 0
    const val Initializing: Int = 1
    const val Preparing: Int = 2
    const val Calculating: Int = 3
    const val Downloading: Int = 4
    const val Installing: Int = 5
    const val Completed: Int = 6
    const val RebootRequired: Int = 7
    const val Error: Int = 8
}

private fun abiISystemUpdateLastErrorInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateLastErrorInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateLastErrorInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemUpdateLastErrorInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemUpdateLastErrorInfo_6(ptr, out.ptr))
        out.value
    }
    val extendedError: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISystemUpdateLastErrorInfo_7(ptr, out))
        windows.foundation.HResult.read(out)
    }
    val isInteractive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiISystemUpdateLastErrorInfo_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ee887f7u, 0x8a44u, 0x5b6eu, 0xbd077aece4116ea9uL)
    }
}

private fun abiISystemUpdateManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_15(self: COpaquePointer?, a0: Long, a1: Long, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiISystemUpdateManagerStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_20348(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_20349(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20348(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20349(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiISystemUpdateManagerStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiISystemUpdateManagerStatics_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISystemUpdateManagerStatics_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISystemUpdateManagerStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SystemUpdateItem: CValue<GUID> get() = guidOf(0x7c77b64cu, 0x8be2u, 0x50e0u, 0x8ca5d8265d80902buL)

class IVectorView_SystemUpdateItem(ptr: COpaquePointer) : ComVector<windows.system.update.SystemUpdateItem?>(ptr) {
    override operator fun get(index: UInt): windows.system.update.SystemUpdateItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20348(ptr, index, out.ptr))
        out.value?.let { windows.system.update.SystemUpdateItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20349(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7c77b64cu, 0x8be2u, 0x50e0u, 0x8ca5d8265d80902buL)
    }
}

private fun abiISystemUpdateManagerStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_25(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISystemUpdateManagerStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemUpdateManagerStatics_27(self: COpaquePointer?, a0: Int): Int = method(self, 27).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISystemUpdateManagerStatics_28(self: COpaquePointer?): Int = method(self, 28).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISystemUpdateManagerStatics_29(self: COpaquePointer?): Int = method(self, 29).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class SystemUpdateManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISystemUpdateManagerStatics_6(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val state: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiISystemUpdateManagerStatics_7(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out.ptr))
            out.value
        }
    
        fun onStateChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), 8, 9, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val downloadProgress: Double get() = memScoped {
            val out = alloc<DoubleVar>()
            checkHresult(abiISystemUpdateManagerStatics_10(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out.ptr))
            out.value
        }
    
        val installProgress: Double get() = memScoped {
            val out = alloc<DoubleVar>()
            checkHresult(abiISystemUpdateManagerStatics_11(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out.ptr))
            out.value
        }
    
        val userActiveHoursStart: windows.foundation.TimeSpan get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiISystemUpdateManagerStatics_12(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out))
            windows.foundation.TimeSpan.read(out)
        }
    
        val userActiveHoursEnd: windows.foundation.TimeSpan get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiISystemUpdateManagerStatics_13(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out))
            windows.foundation.TimeSpan.read(out)
        }
    
        val userActiveHoursMax: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiISystemUpdateManagerStatics_14(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out.ptr))
            out.value
        }
    
        fun trySetUserActiveHours(start: windows.foundation.TimeSpan, end: windows.foundation.TimeSpan): Boolean = memScoped {
            val s0 = allocArray<LongVar>(1)
            start.write(s0)
            val s1 = allocArray<LongVar>(1)
            end.write(s1)
            val out = alloc<UByteVar>()
            checkHresult(abiISystemUpdateManagerStatics_15(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), byValue(s0, 8L), byValue(s1, 8L), out.ptr))
            out.value.toInt() != 0
        }
    
        val lastUpdateCheckTime: windows.foundation.DateTime get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiISystemUpdateManagerStatics_16(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out))
            windows.foundation.DateTime.read(out)
        }
    
        val lastUpdateInstallTime: windows.foundation.DateTime get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiISystemUpdateManagerStatics_17(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out))
            windows.foundation.DateTime.read(out)
        }
    
        val lastErrorInfo: windows.system.update.SystemUpdateLastErrorInfo? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemUpdateManagerStatics_18(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out.ptr))
            out.value?.let { windows.system.update.SystemUpdateLastErrorInfo(it) }
        }
    
        fun getAutomaticRebootBlockIds(): windows.system.update.IVectorView_String? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemUpdateManagerStatics_19(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out.ptr))
            out.value?.let { windows.system.update.IVectorView_String(it) }
        }
    
        suspend fun blockAutomaticRebootAsync(lockId: String): Boolean {
            val operation = memScoped {
                val h0 = hstringOf(lockId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISystemUpdateManagerStatics_20(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), h0, out.ptr))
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
    
        suspend fun unblockAutomaticRebootAsync(lockId: String): Boolean {
            val operation = memScoped {
                val h0 = hstringOf(lockId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISystemUpdateManagerStatics_21(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), h0, out.ptr))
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
    
        val extendedError: windows.foundation.HResult get() = memScoped {
            val out = allocArray<LongVar>(1)
            checkHresult(abiISystemUpdateManagerStatics_22(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out))
            windows.foundation.HResult.read(out)
        }
    
        fun getUpdateItems(): windows.system.update.IVectorView_SystemUpdateItem? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemUpdateManagerStatics_23(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out.ptr))
            out.value?.let { windows.system.update.IVectorView_SystemUpdateItem(it) }
        }
    
        val attentionRequiredReason: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiISystemUpdateManagerStatics_24(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out.ptr))
            out.value
        }
    
        fun setFlightRing(flightRing: String): Boolean = memScoped {
            val h0 = hstringOf(flightRing)
            val out = alloc<UByteVar>()
            checkHresult(abiISystemUpdateManagerStatics_25(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        fun getFlightRing(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemUpdateManagerStatics_26(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun startInstall(action: Int): Unit = memScoped {
            checkHresult(abiISystemUpdateManagerStatics_27(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL)), action))
            Unit
        }
    
        fun rebootToCompleteInstall(): Unit = memScoped {
            checkHresult(abiISystemUpdateManagerStatics_28(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL))))
            Unit
        }
    
        fun startCancelUpdates(): Unit = memScoped {
            checkHresult(abiISystemUpdateManagerStatics_29(factory("Windows.System.Update.SystemUpdateManager", guidOf(0xb2d3fcefu, 0x2971u, 0x51beu, 0xb41a8bd703bb701auL))))
            Unit
        }
    
    }
}

object SystemUpdateManagerState {
    const val Idle: Int = 0
    const val Detecting: Int = 1
    const val ReadyToDownload: Int = 2
    const val Downloading: Int = 3
    const val ReadyToInstall: Int = 4
    const val Installing: Int = 5
    const val RebootRequired: Int = 6
    const val ReadyToFinalize: Int = 7
    const val Finalizing: Int = 8
    const val Completed: Int = 9
    const val AttentionRequired: Int = 10
    const val Error: Int = 11
}

object SystemUpdateStartInstallAction {
    const val UpToReboot: Int = 0
    const val AllowReboot: Int = 1
}

