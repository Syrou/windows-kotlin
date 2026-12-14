@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.communicationblocking

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICommunicationBlockingAccessManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiICommunicationBlockingAccessManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_1791(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_1792(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_1793(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_1791(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_1792(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_1793(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_1794(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.communicationblocking.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_1794(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.communicationblocking.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiICommunicationBlockingAccessManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICommunicationBlockingAccessManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICommunicationBlockingAccessManagerStatics_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICommunicationBlockingAccessManagerStatics_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class CommunicationBlockingAccessManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val isBlockingActive: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiICommunicationBlockingAccessManagerStatics_6(factory("Windows.ApplicationModel.CommunicationBlocking.CommunicationBlockingAccessManager", guidOf(0x1c969998u, 0x9d2au, 0x5db7u, 0xedd50ce407fc2595uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        suspend fun isBlockedNumberAsync(number: String): Boolean {
            val operation = memScoped {
                val h0 = hstringOf(number)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICommunicationBlockingAccessManagerStatics_7(factory("Windows.ApplicationModel.CommunicationBlocking.CommunicationBlockingAccessManager", guidOf(0x1c969998u, 0x9d2au, 0x5db7u, 0xedd50ce407fc2595uL)), h0, out.ptr))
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
    
        fun showBlockNumbersUI(phoneNumbers: Inspectable?): Boolean = memScoped {
            val q0 = phoneNumbers?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<UByteVar>()
            checkHresult(abiICommunicationBlockingAccessManagerStatics_8(factory("Windows.ApplicationModel.CommunicationBlocking.CommunicationBlockingAccessManager", guidOf(0x1c969998u, 0x9d2au, 0x5db7u, 0xedd50ce407fc2595uL)), q0, out.ptr))
            out.value.toInt() != 0
        }
    
        fun showUnblockNumbersUI(phoneNumbers: Inspectable?): Boolean = memScoped {
            val q0 = phoneNumbers?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<UByteVar>()
            checkHresult(abiICommunicationBlockingAccessManagerStatics_9(factory("Windows.ApplicationModel.CommunicationBlocking.CommunicationBlockingAccessManager", guidOf(0x1c969998u, 0x9d2au, 0x5db7u, 0xedd50ce407fc2595uL)), q0, out.ptr))
            out.value.toInt() != 0
        }
    
        fun showBlockedCallsUI(): Unit = memScoped {
            checkHresult(abiICommunicationBlockingAccessManagerStatics_10(factory("Windows.ApplicationModel.CommunicationBlocking.CommunicationBlockingAccessManager", guidOf(0x1c969998u, 0x9d2au, 0x5db7u, 0xedd50ce407fc2595uL))))
            Unit
        }
    
        fun showBlockedMessagesUI(): Unit = memScoped {
            checkHresult(abiICommunicationBlockingAccessManagerStatics_11(factory("Windows.ApplicationModel.CommunicationBlocking.CommunicationBlockingAccessManager", guidOf(0x1c969998u, 0x9d2au, 0x5db7u, 0xedd50ce407fc2595uL))))
            Unit
        }
    
    }
}

private fun abiICommunicationBlockingAppManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICommunicationBlockingAppManagerStatics_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICommunicationBlockingAppManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CommunicationBlockingAppManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val isCurrentAppActiveBlockingApp: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiICommunicationBlockingAppManagerStatics_6(factory("Windows.ApplicationModel.CommunicationBlocking.CommunicationBlockingAppManager", guidOf(0x77db58ecu, 0x14a6u, 0x4baau, 0x942a6a673d999bf2uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun showCommunicationBlockingSettingsUI(): Unit = memScoped {
            checkHresult(abiICommunicationBlockingAppManagerStatics_7(factory("Windows.ApplicationModel.CommunicationBlocking.CommunicationBlockingAppManager", guidOf(0x77db58ecu, 0x14a6u, 0x4baau, 0x942a6a673d999bf2uL))))
            Unit
        }
    
        suspend fun requestSetAsActiveBlockingAppAsync(): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiICommunicationBlockingAppManagerStatics2_6(factory("Windows.ApplicationModel.CommunicationBlocking.CommunicationBlockingAppManager", guidOf(0x14a68eddu, 0xed88u, 0x457au, 0xa364a3634d6f166duL)), out.ptr))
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
    
    }
}

