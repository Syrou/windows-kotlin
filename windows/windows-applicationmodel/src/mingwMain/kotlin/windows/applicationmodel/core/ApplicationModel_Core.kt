@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppListEntry_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIAppListEntry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppListEntry2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppListEntry3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppListEntry4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppListEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val displayInfo: windows.applicationmodel.AppDisplayInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppListEntry_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.AppDisplayInfo(it) }
    }
    suspend fun launchAsync(): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppListEntry_7(ptr, out.ptr))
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
    val appUserModelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppListEntry2_6(query(this@AppListEntry.ptr, guidOf(0xd0a618adu, 0xbf35u, 0x42acu, 0xac0686eeeb41d04buL)), out.ptr))
        takeHstring(out.value)
    }
    suspend fun launchForUserAsync(user: windows.system.User?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppListEntry3_6(query(this@AppListEntry.ptr, guidOf(0x6099f28du, 0xfc32u, 0x470au, 0xbc694b061a76ef2euL)), user?.ptr, out.ptr))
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
    val appInfo: windows.applicationmodel.AppInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppListEntry4_6(query(this@AppListEntry.ptr, guidOf(0x2a131ed2u, 0x56f5u, 0x487cu, 0x86975166f3b33da0uL)), out.ptr))
        out.value?.let { windows.applicationmodel.AppInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef00f07fu, 0x2108u, 0x490au, 0x877a8a9f17c25faduL)
    }
}

object AppRestartFailureReason {
    const val RestartPending: Int = 0
    const val NotInForeground: Int = 1
    const val InvalidUser: Int = 2
    const val Other: Int = 3
}

private fun abiICoreApplicationUseCount_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreApplicationUseCount_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreImmersiveApplication2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_CoreApplicationView: CValue<GUID> get() = guidOf(0xde9e16c4u, 0x1b7cu, 0x5126u, 0xb1d87cd04f13bd08uL)

private fun abiIVectorView_1_6_2419(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_2420(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_CoreApplicationView(ptr: COpaquePointer) : ComVector<windows.applicationmodel.core.CoreApplicationView?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.core.CoreApplicationView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_2419(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.core.CoreApplicationView(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_2420(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xde9e16c4u, 0x1b7cu, 0x5126u, 0xb1d87cd04f13bd08uL)
    }
}

private fun abiICoreImmersiveApplication_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreImmersiveApplication_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICoreImmersiveApplication_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationExit_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICoreApplication_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplication_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplication_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplication_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplication_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_AppRestartFailureReason: CValue<GUID> get() = guidOf(0x938905du, 0x54c0u, 0x572fu, 0x84514bfd2b52eddauL)

private fun abiICoreApplication3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICoreApplication3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiICoreApplication2_12(self: COpaquePointer?, a0: UByte): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreImmersiveApplication3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class CoreApplication(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun incrementApplicationUseCount(): Unit = memScoped {
            checkHresult(abiICoreApplicationUseCount_6(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x518dc408u, 0xc077u, 0x475bu, 0x809e0bc0c57e4b74uL))))
            Unit
        }
    
        fun decrementApplicationUseCount(): Unit = memScoped {
            checkHresult(abiICoreApplicationUseCount_7(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x518dc408u, 0xc077u, 0x475bu, 0x809e0bc0c57e4b74uL))))
            Unit
        }
    
        fun createNewView(): windows.applicationmodel.core.CoreApplicationView? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreImmersiveApplication2_6(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x828e1e36u, 0xe9e3u, 0x4cfcu, 0x9b6648b78ea9bb2cuL)), out.ptr))
            out.value?.let { windows.applicationmodel.core.CoreApplicationView(it) }
        }
    
        val views: windows.applicationmodel.core.IVectorView_CoreApplicationView? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreImmersiveApplication_6(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x1ada0e3eu, 0xe4a2u, 0x4123u, 0xb451dc96bf800419uL)), out.ptr))
            out.value?.let { windows.applicationmodel.core.IVectorView_CoreApplicationView(it) }
        }
    
        fun createNewView(runtimeType: String, entryPoint: String): windows.applicationmodel.core.CoreApplicationView? = memScoped {
            val h0 = hstringOf(runtimeType)
            val h1 = hstringOf(entryPoint)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreImmersiveApplication_7(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x1ada0e3eu, 0xe4a2u, 0x4123u, 0xb451dc96bf800419uL)), h0, h1, out.ptr))
            out.value?.let { windows.applicationmodel.core.CoreApplicationView(it) }
        }
    
        val mainView: windows.applicationmodel.core.CoreApplicationView? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreImmersiveApplication_8(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x1ada0e3eu, 0xe4a2u, 0x4123u, 0xb451dc96bf800419uL)), out.ptr))
            out.value?.let { windows.applicationmodel.core.CoreApplicationView(it) }
        }
    
        fun exit(): Unit = memScoped {
            checkHresult(abiICoreApplicationExit_6(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xcf86461du, 0x261eu, 0x4b72u, 0x9acd44ed2ace6a29uL))))
            Unit
        }
    
        fun onExiting(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xcf86461du, 0x261eu, 0x4b72u, 0x9acd44ed2ace6a29uL)), 7, 8, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val id: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreApplication_6(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xaacf7a4u, 0x5e1du, 0x49dfu, 0x8034fb6a68bc5ed1uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun onSuspending(handler: (Inspectable?, windows.applicationmodel.SuspendingEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xaacf7a4u, 0x5e1du, 0x49dfu, 0x8034fb6a68bc5ed1uL)), 7, 8, delegate2(guidOf(0x338579bfu, 0x1a35u, 0x5cc4u, 0xa622a6f384fd892cuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.SuspendingEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onResuming(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xaacf7a4u, 0x5e1du, 0x49dfu, 0x8034fb6a68bc5ed1uL)), 9, 10, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreApplication_11(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xaacf7a4u, 0x5e1du, 0x49dfu, 0x8034fb6a68bc5ed1uL)), out.ptr))
            out.value?.let { windows.foundation.collections.IPropertySet(it) }
        }
    
        fun getCurrentView(): windows.applicationmodel.core.CoreApplicationView? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreApplication_12(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xaacf7a4u, 0x5e1du, 0x49dfu, 0x8034fb6a68bc5ed1uL)), out.ptr))
            out.value?.let { windows.applicationmodel.core.CoreApplicationView(it) }
        }
    
        fun run(viewSource: Inspectable?): Unit = memScoped {
            val q0 = viewSource?.let { query(it.ptr, guidOf(0xcd770614u, 0x65c4u, 0x426cu, 0x949434fc43554862uL)) }
            checkHresult(abiICoreApplication_13(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xaacf7a4u, 0x5e1du, 0x49dfu, 0x8034fb6a68bc5ed1uL)), q0))
            Unit
        }
    
        fun runWithActivationFactories(activationFactoryCallback: Inspectable?): Unit = memScoped {
            val q0 = activationFactoryCallback?.let { query(it.ptr, guidOf(0x4edb8ee2u, 0x96ddu, 0x49a7u, 0x94f74607ddab8e3cuL)) }
            checkHresult(abiICoreApplication_14(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xaacf7a4u, 0x5e1du, 0x49dfu, 0x8034fb6a68bc5ed1uL)), q0))
            Unit
        }
    
        suspend fun requestRestartAsync(launchArguments: String): Int {
            val operation = memScoped {
                val h0 = hstringOf(launchArguments)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICoreApplication3_6(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xfeec0d39u, 0x598bu, 0x4507u, 0x8a67772632580a57uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdcec478au, 0x9f27u, 0x5c5du, 0xafdbc91aee4f1f02uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestRestartForUserAsync(user: windows.system.User?, launchArguments: String): Int {
            val operation = memScoped {
                val h1 = hstringOf(launchArguments)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICoreApplication3_7(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xfeec0d39u, 0x598bu, 0x4507u, 0x8a67772632580a57uL)), user?.ptr, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdcec478au, 0x9f27u, 0x5c5du, 0xafdbc91aee4f1f02uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        fun onBackgroundActivated(handler: (Inspectable?, windows.applicationmodel.activation.BackgroundActivatedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x998681fbu, 0x1ab6u, 0x4b7fu, 0xbe4a9a0645224c04uL)), 6, 7, delegate2(guidOf(0x49a07732u, 0xe7b8u, 0x5c5bu, 0x9de722e33cb97004uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.activation.BackgroundActivatedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onLeavingBackground(handler: (Inspectable?, windows.applicationmodel.LeavingBackgroundEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x998681fbu, 0x1ab6u, 0x4b7fu, 0xbe4a9a0645224c04uL)), 8, 9, delegate2(guidOf(0x9b6171c2u, 0xabb2u, 0x5194u, 0xafc0cef167c424ebuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.LeavingBackgroundEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onEnteredBackground(handler: (Inspectable?, windows.applicationmodel.EnteredBackgroundEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x998681fbu, 0x1ab6u, 0x4b7fu, 0xbe4a9a0645224c04uL)), 10, 11, delegate2(guidOf(0xe0739c32u, 0xfc14u, 0x5361u, 0xa8b30809699fbcbduL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.EnteredBackgroundEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun enablePrelaunch(value0: Boolean): Unit = memScoped {
            checkHresult(abiICoreApplication2_12(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x998681fbu, 0x1ab6u, 0x4b7fu, 0xbe4a9a0645224c04uL)), (if (value0) 1 else 0).toUByte()))
            Unit
        }
    
        fun onUnhandledErrorDetected(handler: (Inspectable?, windows.applicationmodel.core.UnhandledErrorDetectedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0xf0e24ab0u, 0xdd09u, 0x42e1u, 0xb0bce0e131f78d7euL)), 6, 7, delegate2(guidOf(0xf68bc421u, 0x6b54u, 0x559bu, 0x9cdd489aad0bd41duL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.applicationmodel.core.UnhandledErrorDetectedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun createNewView(viewSource: Inspectable?): windows.applicationmodel.core.CoreApplicationView? = memScoped {
            val q0 = viewSource?.let { query(it.ptr, guidOf(0xcd770614u, 0x65c4u, 0x426cu, 0x949434fc43554862uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreImmersiveApplication3_6(factory("Windows.ApplicationModel.Core.CoreApplication", guidOf(0x34a05b2fu, 0xee0du, 0x41e5u, 0x8314cf10c91bf0afuL)), q0, out.ptr))
            out.value?.let { windows.applicationmodel.core.CoreApplicationView(it) }
        }
    
    }
}

private fun abiICoreApplicationView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationView_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationView_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationView2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationView3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationView3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationView5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationView6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreApplicationView(ptr: COpaquePointer) : Inspectable(ptr) {
    val coreWindow: windows.ui.core.CoreWindow? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreApplicationView_6(ptr, out.ptr))
        out.value?.let { windows.ui.core.CoreWindow(it) }
    }
    fun onActivated(handler: (windows.applicationmodel.core.CoreApplicationView?, windows.applicationmodel.activation.IActivatedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0xcf193a96u, 0xeb13u, 0x5e3bu, 0x8bdf87b6efae8339uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.core.CoreApplicationView(it) }
            val p1 = lent(a1) { windows.applicationmodel.activation.IActivatedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val isMain: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreApplicationView_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isHosted: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreApplicationView_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val dispatcher: windows.ui.core.CoreDispatcher? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreApplicationView2_6(query(this@CoreApplicationView.ptr, guidOf(0x68eb7adfu, 0x917fu, 0x48ebu, 0x9aeb7de53e086ab1uL)), out.ptr))
        out.value?.let { windows.ui.core.CoreDispatcher(it) }
    }
    val isComponent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreApplicationView3_6(query(this@CoreApplicationView.ptr, guidOf(0x7ebe1b3u, 0xa4cfu, 0x4550u, 0xab70b07e85330bc8uL)), out.ptr))
        out.value.toInt() != 0
    }
    val titleBar: windows.applicationmodel.core.CoreApplicationViewTitleBar? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreApplicationView3_7(query(this@CoreApplicationView.ptr, guidOf(0x7ebe1b3u, 0xa4cfu, 0x4550u, 0xab70b07e85330bc8uL)), out.ptr))
        out.value?.let { windows.applicationmodel.core.CoreApplicationViewTitleBar(it) }
    }
    fun onHostedViewClosing(handler: (windows.applicationmodel.core.CoreApplicationView?, windows.applicationmodel.core.HostedViewClosingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreApplicationView.ptr, guidOf(0x7ebe1b3u, 0xa4cfu, 0x4550u, 0xab70b07e85330bc8uL)), 8, 9, delegate2(guidOf(0xd9a3f433u, 0x9bccu, 0x54d6u, 0xb3cf7b01f026d4cduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.core.CoreApplicationView(it) }
            val p1 = lent(a1) { windows.applicationmodel.core.HostedViewClosingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreApplicationView5_6(query(this@CoreApplicationView.ptr, guidOf(0x2bc095a8u, 0x8ef0u, 0x446du, 0x9e603a3e0428c671uL)), out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    val dispatcherQueue: windows.system.DispatcherQueue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreApplicationView6_6(query(this@CoreApplicationView.ptr, guidOf(0xc119d49au, 0x679u, 0x49bau, 0x803fb79c5cf34ccauL)), out.ptr))
        out.value?.let { windows.system.DispatcherQueue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x638bb2dbu, 0x451du, 0x4661u, 0xb099414f34ffb9f1uL)
    }
}

private fun abiICoreApplicationViewTitleBar_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationViewTitleBar_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreApplicationViewTitleBar_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationViewTitleBar_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationViewTitleBar_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreApplicationViewTitleBar_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreApplicationViewTitleBar(ptr: COpaquePointer) : Inspectable(ptr) {
    var extendViewIntoTitleBar: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreApplicationViewTitleBar_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreApplicationViewTitleBar_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    val systemOverlayLeftInset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICoreApplicationViewTitleBar_8(ptr, out.ptr))
        out.value
    }
    val systemOverlayRightInset: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICoreApplicationViewTitleBar_9(ptr, out.ptr))
        out.value
    }
    val height: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiICoreApplicationViewTitleBar_10(ptr, out.ptr))
        out.value
    }
    fun onLayoutMetricsChanged(handler: (windows.applicationmodel.core.CoreApplicationViewTitleBar?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0x28342e21u, 0xdad3u, 0x5e32u, 0xbae1afe7b26c66fbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.core.CoreApplicationViewTitleBar(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val isVisible: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreApplicationViewTitleBar_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onIsVisibleChanged(handler: (windows.applicationmodel.core.CoreApplicationViewTitleBar?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x28342e21u, 0xdad3u, 0x5e32u, 0xbae1afe7b26c66fbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.core.CoreApplicationViewTitleBar(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6d35e3u, 0xe1f1u, 0x431bu, 0x950829b96926ac53uL)
    }
}

private fun abiIHostedViewClosingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HostedViewClosingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHostedViewClosingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd238943cu, 0xb24eu, 0x4790u, 0xacb53e4243c4ff87uL)
    }
}

class ICoreApplicationUnhandledError(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onUnhandledErrorDetected(handler: (Inspectable?, windows.applicationmodel.core.UnhandledErrorDetectedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xf68bc421u, 0x6b54u, 0x559bu, 0x9cdd489aad0bd41duL)) { a0, a1 ->
            val p0 = lent(a0) { Inspectable(it) }
            val p1 = lent(a1) { windows.applicationmodel.core.UnhandledErrorDetectedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf0e24ab0u, 0xdd09u, 0x42e1u, 0xb0bce0e131f78d7euL)
    }
}

private fun abiIFrameworkView_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkView_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkView_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameworkView_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIFrameworkView_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IFrameworkView(ptr: COpaquePointer) : Inspectable(ptr) {
    fun initialize(applicationView: windows.applicationmodel.core.CoreApplicationView?): Unit = memScoped {
        checkHresult(abiIFrameworkView_6(ptr, applicationView?.ptr))
        Unit
    }
    fun setWindow(window: windows.ui.core.CoreWindow?): Unit = memScoped {
        checkHresult(abiIFrameworkView_7(ptr, window?.ptr))
        Unit
    }
    fun load(entryPoint: String): Unit = memScoped {
        val h0 = hstringOf(entryPoint)
        checkHresult(abiIFrameworkView_8(ptr, h0))
        Unit
    }
    fun run(): Unit = memScoped {
        checkHresult(abiIFrameworkView_9(ptr))
        Unit
    }
    fun uninitialize(): Unit = memScoped {
        checkHresult(abiIFrameworkView_10(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfaab5cd0u, 0x8924u, 0x45acu, 0xad0fa08fae5d0324uL)
    }
}

private fun abiIFrameworkViewSource_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IFrameworkViewSource(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createView(): windows.applicationmodel.core.IFrameworkView? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameworkViewSource_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.core.IFrameworkView(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcd770614u, 0x65c4u, 0x426cu, 0x949434fc43554862uL)
    }
}

private fun abiIUnhandledError_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUnhandledError_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class UnhandledError(ptr: COpaquePointer) : Inspectable(ptr) {
    val handled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUnhandledError_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun propagate(): Unit = memScoped {
        checkHresult(abiIUnhandledError_7(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9459b726u, 0x53b5u, 0x4686u, 0x9eaffa8162dc3980uL)
    }
}

private fun abiIUnhandledErrorDetectedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UnhandledErrorDetectedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val unhandledError: windows.applicationmodel.core.UnhandledError? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUnhandledErrorDetectedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.core.UnhandledError(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x679ab78bu, 0xb336u, 0x4822u, 0xac400d750f0b7a2buL)
    }
}

