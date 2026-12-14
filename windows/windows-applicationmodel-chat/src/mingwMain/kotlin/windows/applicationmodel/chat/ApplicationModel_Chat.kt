@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.chat

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIChatCapabilities_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatCapabilities_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatCapabilities_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatCapabilities_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatCapabilities_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatCapabilities(ptr: COpaquePointer) : Inspectable(ptr) {
    val isOnline: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatCapabilities_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isChatCapable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatCapabilities_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isFileTransferCapable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatCapabilities_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isGeoLocationPushCapable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatCapabilities_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isIntegratedMessagingCapable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatCapabilities_10(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3aff77bcu, 0x39c9u, 0x4dd1u, 0xad2d3964dd9d403fuL)
    }
}

val IID_IAsyncOperation_ChatCapabilities: CValue<GUID> get() = guidOf(0x30889035u, 0xc687u, 0x573bu, 0x86e4024e38f2aa6duL)

private fun abiIChatCapabilitiesManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatCapabilitiesManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatCapabilitiesManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIChatCapabilitiesManagerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class ChatCapabilitiesManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun getCachedCapabilitiesAsync(address0: String): windows.applicationmodel.chat.ChatCapabilities? {
            val operation = memScoped {
                val h0 = hstringOf(address0)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatCapabilitiesManagerStatics_6(factory("Windows.ApplicationModel.Chat.ChatCapabilitiesManager", guidOf(0xb57a2f30u, 0x7041u, 0x458eu, 0xb0cf7c0d9fea333auL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xce2d035cu, 0x7686u, 0x56bdu, 0xa2ca194735fd8617uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.chat.ChatCapabilities(it) }
                }
            }
        }
    
        suspend fun getCapabilitiesFromNetworkAsync(address0: String): windows.applicationmodel.chat.ChatCapabilities? {
            val operation = memScoped {
                val h0 = hstringOf(address0)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatCapabilitiesManagerStatics_7(factory("Windows.ApplicationModel.Chat.ChatCapabilitiesManager", guidOf(0xb57a2f30u, 0x7041u, 0x458eu, 0xb0cf7c0d9fea333auL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xce2d035cu, 0x7686u, 0x56bdu, 0xa2ca194735fd8617uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.chat.ChatCapabilities(it) }
                }
            }
        }
    
        suspend fun getCachedCapabilitiesAsync(address0: String, transportId: String): windows.applicationmodel.chat.ChatCapabilities? {
            val operation = memScoped {
                val h0 = hstringOf(address0)
                val h1 = hstringOf(transportId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatCapabilitiesManagerStatics2_6(factory("Windows.ApplicationModel.Chat.ChatCapabilitiesManager", guidOf(0xe30d4274u, 0xd5c1u, 0x4ac9u, 0x9ffc40e69184fec8uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xce2d035cu, 0x7686u, 0x56bdu, 0xa2ca194735fd8617uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.chat.ChatCapabilities(it) }
                }
            }
        }
    
        suspend fun getCapabilitiesFromNetworkAsync(address0: String, transportId: String): windows.applicationmodel.chat.ChatCapabilities? {
            val operation = memScoped {
                val h0 = hstringOf(address0)
                val h1 = hstringOf(transportId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatCapabilitiesManagerStatics2_7(factory("Windows.ApplicationModel.Chat.ChatCapabilitiesManager", guidOf(0xe30d4274u, 0xd5c1u, 0x4ac9u, 0x9ffc40e69184fec8uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xce2d035cu, 0x7686u, 0x56bdu, 0xa2ca194735fd8617uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.chat.ChatCapabilities(it) }
                }
            }
        }
    
    }
}

private fun abiIChatConversation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChatConversation_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_1566(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_1567(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_1568(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_1569(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1568(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1569(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_1570(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_1571(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_1572(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_1573(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_1574(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_1575(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_1576(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1566(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1567(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.chat.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1570(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_1571(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_1572(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1573(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_1574(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1575(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1576(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIChatConversation_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_18(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIChatConversation_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIChatConversation_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt())

private fun abiIChatConversation2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversation2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChatItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatConversation(ptr: COpaquePointer) : Inspectable(ptr) {
    val hasUnreadMessages: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatConversation_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatConversation_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    var subject: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatConversation_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatConversation_9(ptr, h0))
        }
    var isConversationMuted: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatConversation_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChatConversation_11(ptr, (if (value) 1 else 0).toUByte()))
        }
    val mostRecentMessageId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatConversation_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val participants: windows.applicationmodel.chat.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatConversation_13(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IVector_String(it) }
    }
    val threadingInfo: windows.applicationmodel.chat.ChatConversationThreadingInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatConversation_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatConversationThreadingInfo(it) }
    }
    suspend fun deleteAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatConversation_15(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getMessageReader(): windows.applicationmodel.chat.ChatMessageReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatConversation_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageReader(it) }
    }
    suspend fun markMessagesAsReadAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatConversation_17(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun markMessagesAsReadAsync(value0: windows.foundation.DateTime): Unit {
        val operation = memScoped {
            val s0 = allocArray<LongVar>(1)
            value0.write(s0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatConversation_18(ptr, byValue(s0, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatConversation_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun notifyLocalParticipantComposing(transportId: String, participantAddress: String, isComposing: Boolean): Unit = memScoped {
        val h0 = hstringOf(transportId)
        val h1 = hstringOf(participantAddress)
        checkHresult(abiIChatConversation_20(ptr, h0, h1, (if (isComposing) 1 else 0).toUByte()))
        Unit
    }
    fun notifyRemoteParticipantComposing(transportId: String, participantAddress: String, isComposing: Boolean): Unit = memScoped {
        val h0 = hstringOf(transportId)
        val h1 = hstringOf(participantAddress)
        checkHresult(abiIChatConversation_21(ptr, h0, h1, (if (isComposing) 1 else 0).toUByte()))
        Unit
    }
    fun onRemoteParticipantComposingChanged(handler: (windows.applicationmodel.chat.ChatConversation?, windows.applicationmodel.chat.RemoteParticipantComposingChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 22, 23, delegate2(guidOf(0x9e43bb2u, 0x692du, 0x5330u, 0xb9e7adf69ad5c1a9uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.chat.ChatConversation(it) }
            val p1 = lent(a1) { windows.applicationmodel.chat.RemoteParticipantComposingChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var canModifyParticipants: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatConversation2_6(query(this@ChatConversation.ptr, guidOf(0xa030cd1u, 0x983au, 0x47aau, 0x9a90ee48ee997b59uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChatConversation2_7(query(this@ChatConversation.ptr, guidOf(0xa030cd1u, 0x983au, 0x47aau, 0x9a90ee48ee997b59uL)), (if (value) 1 else 0).toUByte()))
        }
    val itemKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatItem_6(query(this@ChatConversation.ptr, guidOf(0x8751d000u, 0xceb1u, 0x4243u, 0xb80315d45a1dd428uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa58c080du, 0x1a6fu, 0x46dcu, 0x8f3df5028660b6eeuL)
    }
}

val IID_IAsyncOperation_IVectorView_ChatConversation: CValue<GUID> get() = guidOf(0xd531f714u, 0xd3c7u, 0x589bu, 0x875cbfaa27522478uL)

private fun abiIChatConversationReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ChatConversation(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.ChatConversation?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.ChatConversation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1568(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatConversation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1569(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d4e5cf4u, 0x610bu, 0x5a29u, 0xb66a2649700f5245uL)
    }
}

private fun abiIChatConversationReader_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ChatConversationReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readBatchAsync(): windows.applicationmodel.chat.IVectorView_ChatConversation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatConversationReader_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa54ad656u, 0x836fu, 0x5b3eu, 0xaebd17c3e98de48euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.IVectorView_ChatConversation(it) }
            }
        }
    }
    suspend fun readBatchAsync(count: Int): windows.applicationmodel.chat.IVectorView_ChatConversation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatConversationReader_7(ptr, count, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa54ad656u, 0x836fu, 0x5b3eu, 0xaebd17c3e98de48euL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.IVectorView_ChatConversation(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55136d2u, 0xde32u, 0x4a47u, 0xa93ab3dc0833852buL)
    }
}

private fun abiIChatConversationThreadingInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversationThreadingInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversationThreadingInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversationThreadingInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversationThreadingInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversationThreadingInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversationThreadingInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversationThreadingInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatConversationThreadingInfo_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ChatConversationThreadingInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Chat.ChatConversationThreadingInfo"))
    var contactId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatConversationThreadingInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatConversationThreadingInfo_7(ptr, h0))
        }
    var custom: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatConversationThreadingInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatConversationThreadingInfo_9(ptr, h0))
        }
    var conversationId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatConversationThreadingInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatConversationThreadingInfo_11(ptr, h0))
        }
    val participants: windows.applicationmodel.chat.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatConversationThreadingInfo_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IVector_String(it) }
    }
    var kind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatConversationThreadingInfo_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIChatConversationThreadingInfo_14(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x331c21dcu, 0x7a07u, 0x4422u, 0xa32c24be7c6dab24uL)
    }
}

object ChatConversationThreadingKind {
    const val Participants: Int = 0
    const val ContactId: Int = 1
    const val ConversationId: Int = 2
    const val Custom: Int = 3
}

object ChatItemKind {
    const val Message: Int = 0
    const val Conversation: Int = 1
}

val IID_IVector_ChatMessageAttachment: CValue<GUID> get() = guidOf(0xad2127f1u, 0x3216u, 0x58fbu, 0x8154b241a60b4252uL)

val IID_IVectorView_ChatMessageAttachment: CValue<GUID> get() = guidOf(0x50f5c38bu, 0x749fu, 0x5bf6u, 0x956011a9876f20d1uL)

class IVectorView_ChatMessageAttachment(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.ChatMessageAttachment?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.ChatMessageAttachment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1568(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageAttachment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1569(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50f5c38bu, 0x749fu, 0x5bf6u, 0x956011a9876f20d1uL)
    }
}

class IVector_ChatMessageAttachment(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.ChatMessageAttachment?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.ChatMessageAttachment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1566(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageAttachment(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1567(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.chat.IVectorView_ChatMessageAttachment? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1570(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IVectorView_ChatMessageAttachment(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.chat.ChatMessageAttachment?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1571(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.chat.ChatMessageAttachment?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1572(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1573(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.chat.ChatMessageAttachment?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1574(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1575(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1576(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad2127f1u, 0x3216u, 0x58fbu, 0x8154b241a60b4252uL)
    }
}

private fun abiIChatMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_ChatMessageStatus: CValue<GUID> get() = guidOf(0x6a44ff0fu, 0xa172u, 0x5285u, 0x9ba5b9fdd699a0feuL)

private fun abiIMapView_2_6_1611(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_1612(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_1613(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_ChatMessageStatus(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Int = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<IntVar>()
        checkHresult(abiIMapView_2_6_1611(ptr, h0, out.ptr))
        out.value
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_1612(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_1613(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a44ff0fu, 0xa172u, 0x5285u, 0x9ba5b9fdd699a0feuL)
    }
}

private fun abiIChatMessage_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_7(self: COpaquePointer?, a0: ULong): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0.toLong())

private fun abiIChatMessage2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChatMessage2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_16(self: COpaquePointer?, a0: UByte): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChatMessage2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_20(self: COpaquePointer?, a0: Int): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIChatMessage2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_22(self: COpaquePointer?, a0: Int): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIChatMessage2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_25(self: COpaquePointer?, a0: UByte): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChatMessage2_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_30(self: COpaquePointer?, a0: UByte): Int = method(self, 30).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChatMessage2_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage2_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_ChatRecipientDeliveryInfo: CValue<GUID> get() = guidOf(0x14640361u, 0x3f8du, 0x5606u, 0x8fcb973208b76d72uL)

val IID_IVectorView_ChatRecipientDeliveryInfo: CValue<GUID> get() = guidOf(0x7897ffd3u, 0x7d86u, 0x5c89u, 0xbbe2ca708d1a3398uL)

class IVectorView_ChatRecipientDeliveryInfo(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.ChatRecipientDeliveryInfo?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.ChatRecipientDeliveryInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1568(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatRecipientDeliveryInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1569(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7897ffd3u, 0x7d86u, 0x5c89u, 0xbbe2ca708d1a3398uL)
    }
}

class IVector_ChatRecipientDeliveryInfo(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.ChatRecipientDeliveryInfo?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.ChatRecipientDeliveryInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_1566(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatRecipientDeliveryInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_1567(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.chat.IVectorView_ChatRecipientDeliveryInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_1570(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IVectorView_ChatRecipientDeliveryInfo(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.chat.ChatRecipientDeliveryInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_10_1571(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.chat.ChatRecipientDeliveryInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_11_1572(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_1573(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.chat.ChatRecipientDeliveryInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_13_1574(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_1575(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_1576(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14640361u, 0x3f8du, 0x5606u, 0x8fcb973208b76d72uL)
    }
}

private fun abiIChatMessage2_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessage4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Chat.ChatMessage"))
    val attachments: windows.applicationmodel.chat.IVector_ChatMessageAttachment? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IVector_ChatMessageAttachment(it) }
    }
    var body: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatMessage_8(ptr, h0))
        }
    val from: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isForwardingDisabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessage_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isIncoming: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessage_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isRead: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessage_13(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val localTimestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIChatMessage_14(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val networkTimestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIChatMessage_15(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val recipients: windows.applicationmodel.chat.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage_16(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IVector_String(it) }
    }
    val recipientSendStatuses: windows.applicationmodel.chat.IMapView_String_ChatMessageStatus? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage_17(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IMapView_String_ChatMessageStatus(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatMessage_18(ptr, out.ptr))
        out.value
    }
    val subject: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage_19(ptr, out.ptr))
        takeHstring(out.value)
    }
    val transportFriendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage_20(ptr, out.ptr))
        takeHstring(out.value)
    }
    var transportId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage_21(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatMessage_22(ptr, h0))
        }
    var estimatedDownloadSize: ULong
        get() = memScoped {
        val out = alloc<ULongVar>()
        checkHresult(abiIChatMessage2_6(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIChatMessage2_7(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), value))
        }
    var isAutoReply: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessage2_9(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChatMessage2_10(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), (if (value) 1 else 0).toUByte()))
        }
    val isReplyDisabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessage2_12(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value.toInt() != 0
    }
    var isSeen: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessage2_15(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChatMessage2_16(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), (if (value) 1 else 0).toUByte()))
        }
    val isSimMessage: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessage2_17(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value.toInt() != 0
    }
    var messageKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatMessage2_19(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIChatMessage2_20(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), value))
        }
    var messageOperatorKind: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatMessage2_21(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIChatMessage2_22(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), value))
        }
    var isReceivedDuringQuietHours: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessage2_24(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChatMessage2_25(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), (if (value) 1 else 0).toUByte()))
        }
    var shouldSuppressNotification: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessage2_29(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChatMessage2_30(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), (if (value) 1 else 0).toUByte()))
        }
    var threadingInfo: windows.applicationmodel.chat.ChatConversationThreadingInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage2_31(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatConversationThreadingInfo(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIChatMessage2_32(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), value?.ptr))
        }
    val recipientsDeliveryInfos: windows.applicationmodel.chat.IVector_ChatRecipientDeliveryInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage2_33(query(this@ChatMessage.ptr, guidOf(0x86668332u, 0x543fu, 0x49f5u, 0xac716c2afc6565fduL)), out.ptr))
        out.value?.let { windows.applicationmodel.chat.IVector_ChatRecipientDeliveryInfo(it) }
    }
    val remoteId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage3_6(query(this@ChatMessage.ptr, guidOf(0x74eb2fb0u, 0x3ba7u, 0x459fu, 0x8e0be8af0febd9aduL)), out.ptr))
        takeHstring(out.value)
    }
    var syncId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessage4_6(query(this@ChatMessage.ptr, guidOf(0x2d144b0fu, 0xd2bfu, 0x460cu, 0xaa686d3f8483c9bfuL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatMessage4_7(query(this@ChatMessage.ptr, guidOf(0x2d144b0fu, 0xd2bfu, 0x460cu, 0xaa686d3f8483c9bfuL)), h0))
        }
    val itemKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatItem_6(query(this@ChatMessage.ptr, guidOf(0x8751d000u, 0xceb1u, 0x4243u, 0xb80315d45a1dd428uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b39052au, 0x1142u, 0x5089u, 0x76daf2db3d17cd05uL)
    }
}

private fun abiIChatMessageAttachment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChatMessageAttachment_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment2_9(self: COpaquePointer?, a0: Double): Int = method(self, 9).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

private fun abiIChatMessageAttachment2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachment2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageAttachmentFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class ChatMessageAttachment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(mimeType: String, dataStreamReference: Inspectable?) : this(newChatMessageAttachment0(mimeType, dataStreamReference))
    var dataStreamReference: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageAttachment_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIChatMessageAttachment_7(ptr, q0))
        }
    var groupId: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIChatMessageAttachment_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIChatMessageAttachment_9(ptr, value))
        }
    var mimeType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageAttachment_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatMessageAttachment_11(ptr, h0))
        }
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageAttachment_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatMessageAttachment_13(ptr, h0))
        }
    var thumbnail: windows.storage.streams.IRandomAccessStreamReference?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageAttachment2_6(query(this@ChatMessageAttachment.ptr, guidOf(0x5ed99270u, 0x7dd1u, 0x4a87u, 0xa8ceacdd87d80dc8uL)), out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
            checkHresult(abiIChatMessageAttachment2_7(query(this@ChatMessageAttachment.ptr, guidOf(0x5ed99270u, 0x7dd1u, 0x4a87u, 0xa8ceacdd87d80dc8uL)), q0))
        }
    var transferProgress: Double
        get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIChatMessageAttachment2_8(query(this@ChatMessageAttachment.ptr, guidOf(0x5ed99270u, 0x7dd1u, 0x4a87u, 0xa8ceacdd87d80dc8uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIChatMessageAttachment2_9(query(this@ChatMessageAttachment.ptr, guidOf(0x5ed99270u, 0x7dd1u, 0x4a87u, 0xa8ceacdd87d80dc8uL)), value))
        }
    var originalFileName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageAttachment2_10(query(this@ChatMessageAttachment.ptr, guidOf(0x5ed99270u, 0x7dd1u, 0x4a87u, 0xa8ceacdd87d80dc8uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatMessageAttachment2_11(query(this@ChatMessageAttachment.ptr, guidOf(0x5ed99270u, 0x7dd1u, 0x4a87u, 0xa8ceacdd87d80dc8uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7c4fd74u, 0xbf63u, 0x58ebu, 0x508c8b863ff16b67uL)
    }
}

private fun newChatMessageAttachment0(mimeType: String, dataStreamReference: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(mimeType)
    val q1 = dataStreamReference?.let { query(it.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIChatMessageAttachmentFactory_6(factory("Windows.ApplicationModel.Chat.ChatMessageAttachment", guidOf(0x205852a2u, 0xa356u, 0x5b71u, 0x6ca966c985b7d0d5uL)), h0, q1, out.ptr))
    out.value!!
}

private fun abiIChatMessageBlockingStatic_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class ChatMessageBlocking(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun markMessageAsBlockedAsync(localChatMessageId: String, blocked: Boolean): Unit {
            val operation = memScoped {
                val h0 = hstringOf(localChatMessageId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatMessageBlockingStatic_6(factory("Windows.ApplicationModel.Chat.ChatMessageBlocking", guidOf(0xf6b9a380u, 0xcdeau, 0x11e4u, 0x88300800200c9a66uL)), h0, (if (blocked) 1 else 0).toUByte(), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

private fun abiIChatMessageChange_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageChange_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatMessageChange(ptr: COpaquePointer) : Inspectable(ptr) {
    val changeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatMessageChange_6(ptr, out.ptr))
        out.value
    }
    val message: windows.applicationmodel.chat.ChatMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageChange_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c18c355u, 0x421eu, 0x54b8u, 0x6d386b3a6c82fcccuL)
    }
}

private fun abiIChatMessageChangeReader_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIChatMessageChangeReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_ChatMessageChange: CValue<GUID> get() = guidOf(0x831968b7u, 0xaa61u, 0x58ccu, 0x871398f65cad4ed9uL)

private fun abiIChatMessageChangeReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ChatMessageChange(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.ChatMessageChange?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.ChatMessageChange? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1568(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageChange(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1569(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x447a59fcu, 0xe729u, 0x5846u, 0x91dab650fdeca785uL)
    }
}

class ChatMessageChangeReader(ptr: COpaquePointer) : Inspectable(ptr) {
    fun acceptChanges(): Unit = memScoped {
        checkHresult(abiIChatMessageChangeReader_6(ptr))
        Unit
    }
    fun acceptChangesThrough(lastChangeToAcknowledge: windows.applicationmodel.chat.ChatMessageChange?): Unit = memScoped {
        checkHresult(abiIChatMessageChangeReader_7(ptr, lastChangeToAcknowledge?.ptr))
        Unit
    }
    suspend fun readBatchAsync(): windows.applicationmodel.chat.IVectorView_ChatMessageChange? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageChangeReader_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x38b09bc0u, 0x5029u, 0x54deu, 0x9165dcd8b3b9b549uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.IVectorView_ChatMessageChange(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x14267020u, 0x28ceu, 0x5f26u, 0x7b059a5c7cce87cauL)
    }
}

private fun abiIChatMessageChangeTracker_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIChatMessageChangeTracker_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageChangeTracker_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ChatMessageChangeTracker(ptr: COpaquePointer) : Inspectable(ptr) {
    fun enable(): Unit = memScoped {
        checkHresult(abiIChatMessageChangeTracker_6(ptr))
        Unit
    }
    fun getChangeReader(): windows.applicationmodel.chat.ChatMessageChangeReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageChangeTracker_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageChangeReader(it) }
    }
    fun reset(): Unit = memScoped {
        checkHresult(abiIChatMessageChangeTracker_8(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60b7f066u, 0x70a0u, 0x5224u, 0x508c242ef7c1d06fuL)
    }
}

object ChatMessageChangeType {
    const val MessageCreated: Int = 0
    const val MessageModified: Int = 1
    const val MessageDeleted: Int = 2
    const val ChangeTrackingLost: Int = 3
}

private fun abiIChatMessageChangedDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ChatMessageChangedDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiIChatMessageChangedDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfbc6b30cu, 0x788cu, 0x4dccu, 0xace76282382968cfuL)
    }
}

private fun abiIChatMessageChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatMessageChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.applicationmodel.chat.ChatMessageChangedDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageChangedDeferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6b73e2du, 0x691cu, 0x4edfu, 0x86606eb9896892e3uL)
    }
}

object ChatMessageKind {
    const val Standard: Int = 0
    const val FileTransferRequest: Int = 1
    const val TransportCustom: Int = 2
    const val JoinedConversation: Int = 3
    const val LeftConversation: Int = 4
    const val OtherParticipantJoinedConversation: Int = 5
    const val OtherParticipantLeftConversation: Int = 6
}

val IID_IAsyncOperation_IVectorView_ChatMessageTransport: CValue<GUID> get() = guidOf(0xd558786du, 0x95ceu, 0x5f23u, 0x9e90539902ac92a6uL)

private fun abiIChatMessageManagerStatic_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ChatMessageTransport(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.ChatMessageTransport?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.ChatMessageTransport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1568(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageTransport(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1569(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc7b1733fu, 0x6e87u, 0x5a65u, 0x8542cf36a4521695uL)
    }
}

val IID_IAsyncOperation_ChatMessageStore: CValue<GUID> get() = guidOf(0x19642405u, 0xe06u, 0x5119u, 0x9ac516cfd106b337uL)

private fun abiIChatMessageManagerStatic_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageManagerStatic_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageManagerStatic_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IAsyncOperation_ChatSyncManager: CValue<GUID> get() = guidOf(0xa4667a6au, 0x1c64u, 0x51f6u, 0x972ea1050719f8eauL)

private fun abiIChatMessageManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIChatMessageManager2Statics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ChatMessageTransport: CValue<GUID> get() = guidOf(0x275e7895u, 0x3a8eu, 0x5175u, 0xb76f21d2e045bd2fuL)

private fun abiIChatMessageManager2Statics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ChatMessageManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun getTransportsAsync(): windows.applicationmodel.chat.IVectorView_ChatMessageTransport? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatMessageManagerStatic_6(factory("Windows.ApplicationModel.Chat.ChatMessageManager", guidOf(0xf15c60f7u, 0xd5e8u, 0x5e92u, 0x556de03b60253104uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa40a3b3au, 0x6a96u, 0x5297u, 0x8afbcbb497d48e15uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.chat.IVectorView_ChatMessageTransport(it) }
                }
            }
        }
    
        suspend fun requestStoreAsync(): windows.applicationmodel.chat.ChatMessageStore? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatMessageManagerStatic_7(factory("Windows.ApplicationModel.Chat.ChatMessageManager", guidOf(0xf15c60f7u, 0xd5e8u, 0x5e92u, 0x556de03b60253104uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa9174f86u, 0x1fc7u, 0x50f4u, 0x8d7e103d3fd6e5a3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.chat.ChatMessageStore(it) }
                }
            }
        }
    
        suspend fun showComposeSmsMessageAsync(message: windows.applicationmodel.chat.ChatMessage?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatMessageManagerStatic_8(factory("Windows.ApplicationModel.Chat.ChatMessageManager", guidOf(0xf15c60f7u, 0xd5e8u, 0x5e92u, 0x556de03b60253104uL)), message?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        fun showSmsSettings(): Unit = memScoped {
            checkHresult(abiIChatMessageManagerStatic_9(factory("Windows.ApplicationModel.Chat.ChatMessageManager", guidOf(0xf15c60f7u, 0xd5e8u, 0x5e92u, 0x556de03b60253104uL))))
            Unit
        }
    
        suspend fun requestSyncManagerAsync(): windows.applicationmodel.chat.ChatSyncManager? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatMessageManagerStatics3_6(factory("Windows.ApplicationModel.Chat.ChatMessageManager", guidOf(0x208b830du, 0x6755u, 0x48ccu, 0x9ab3fd03c463fc92uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x5b3512ccu, 0x8528u, 0x5e87u, 0xb0611b982a647fc4uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.chat.ChatSyncManager(it) }
                }
            }
        }
    
        suspend fun registerTransportAsync(): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatMessageManager2Statics_6(factory("Windows.ApplicationModel.Chat.ChatMessageManager", guidOf(0x1d45390fu, 0x9f4fu, 0x4e35u, 0x964e1b9ca61ac044uL)), out.ptr))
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
    
        suspend fun getTransportAsync(transportId: String): windows.applicationmodel.chat.ChatMessageTransport? {
            val operation = memScoped {
                val h0 = hstringOf(transportId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIChatMessageManager2Statics_7(factory("Windows.ApplicationModel.Chat.ChatMessageManager", guidOf(0x1d45390fu, 0x9f4fu, 0x4e35u, 0x964e1b9ca61ac044uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x69dc85b1u, 0xba0bu, 0x57d3u, 0xb7c3618e0156f8cbuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.chat.ChatMessageTransport(it) }
                }
            }
        }
    
    }
}

private fun abiIChatMessageNotificationTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageNotificationTriggerDetails2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageNotificationTriggerDetails2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageNotificationTriggerDetails2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageNotificationTriggerDetails2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatMessageNotificationTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val chatMessage: windows.applicationmodel.chat.ChatMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageNotificationTriggerDetails_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessage(it) }
    }
    val shouldDisplayToast: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessageNotificationTriggerDetails2_6(query(this@ChatMessageNotificationTriggerDetails.ptr, guidOf(0x6bb522e0u, 0xaa07u, 0x4fd1u, 0x947177934fb75ee6uL)), out.ptr))
        out.value.toInt() != 0
    }
    val shouldUpdateDetailText: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessageNotificationTriggerDetails2_7(query(this@ChatMessageNotificationTriggerDetails.ptr, guidOf(0x6bb522e0u, 0xaa07u, 0x4fd1u, 0x947177934fb75ee6uL)), out.ptr))
        out.value.toInt() != 0
    }
    val shouldUpdateBadge: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessageNotificationTriggerDetails2_8(query(this@ChatMessageNotificationTriggerDetails.ptr, guidOf(0x6bb522e0u, 0xaa07u, 0x4fd1u, 0x947177934fb75ee6uL)), out.ptr))
        out.value.toInt() != 0
    }
    val shouldUpdateActionCenter: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessageNotificationTriggerDetails2_9(query(this@ChatMessageNotificationTriggerDetails.ptr, guidOf(0x6bb522e0u, 0xaa07u, 0x4fd1u, 0x947177934fb75ee6uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd344dfbu, 0x3063u, 0x4e17u, 0x8586c6c08262e6c0uL)
    }
}

object ChatMessageOperatorKind {
    const val Unspecified: Int = 0
    const val Sms: Int = 1
    const val Mms: Int = 2
    const val Rcs: Int = 3
}

val IID_IAsyncOperation_IVectorView_ChatMessage: CValue<GUID> get() = guidOf(0xd9f6a9ddu, 0x7fcfu, 0x5e9eu, 0x86c7151663db67ccuL)

private fun abiIChatMessageReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ChatMessage(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.ChatMessage?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.ChatMessage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1568(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1569(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac612e87u, 0x63fdu, 0x5c05u, 0x999a0dae0d8ec7a3uL)
    }
}

private fun abiIChatMessageReader2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ChatMessageReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readBatchAsync(): windows.applicationmodel.chat.IVectorView_ChatMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageReader_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe136bd95u, 0x1ecau, 0x5b87u, 0xb2339d47d6aa5224uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.IVectorView_ChatMessage(it) }
            }
        }
    }
    suspend fun readBatchAsync(count: Int): windows.applicationmodel.chat.IVectorView_ChatMessage? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageReader2_6(query(this@ChatMessageReader.ptr, guidOf(0x89643683u, 0x64bbu, 0x470du, 0x9df40de8be1a05bfuL)), count, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xe136bd95u, 0x1ecau, 0x5b87u, 0xb2339d47d6aa5224uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.IVectorView_ChatMessage(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6ea78ceu, 0x4489u, 0x56f9u, 0x76aae204682514cfuL)
    }
}

object ChatMessageStatus {
    const val Draft: Int = 0
    const val Sending: Int = 1
    const val Sent: Int = 2
    const val SendRetryNeeded: Int = 3
    const val SendFailed: Int = 4
    const val Received: Int = 5
    const val ReceiveDownloadNeeded: Int = 6
    const val ReceiveDownloadFailed: Int = 7
    const val ReceiveDownloading: Int = 8
    const val Deleted: Int = 9
    const val Declined: Int = 10
    const val Cancelled: Int = 11
    const val Recalled: Int = 12
    const val ReceiveRetryNeeded: Int = 13
}

private fun abiIChatMessageStore_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageStore_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ChatMessage: CValue<GUID> get() = guidOf(0xee129c22u, 0xda8fu, 0x5c55u, 0x90b6a73bacc9d735uL)

private fun abiIChatMessageStore_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageStore_11(self: COpaquePointer?, a0: Long, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIChatMessageStore_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_1692(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_1693(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_1694(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_1692(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_1693(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_1694(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_1695(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.chat.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_1695(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIChatMessageStore2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_ChatConversation: CValue<GUID> get() = guidOf(0xc4d8e414u, 0xe54u, 0x5adfu, 0x88c3e56d4e88b5d4uL)

private fun abiIChatMessageStore2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIChatMessageStore2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageStore2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_Int32: CValue<GUID> get() = guidOf(0x968b9665u, 0x6edu, 0x5774u, 0x8f538edeabd5f7b5uL)

private fun abiIChatMessageStore2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageStore2_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageStore2_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore2_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIChatMessageStore2_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore2_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatMessageStore3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ChatMessageStore(ptr: COpaquePointer) : Inspectable(ptr) {
    val changeTracker: windows.applicationmodel.chat.ChatMessageChangeTracker? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageStore_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageChangeTracker(it) }
    }
    suspend fun deleteMessageAsync(localMessageId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localMessageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun downloadMessageAsync(localChatMessageId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localChatMessageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getMessageAsync(localChatMessageId: String): windows.applicationmodel.chat.ChatMessage? {
        val operation = memScoped {
            val h0 = hstringOf(localChatMessageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore_9(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2704edecu, 0x9du, 0x5abbu, 0xa718767718158d88uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.ChatMessage(it) }
            }
        }
    }
    fun getMessageReader(): windows.applicationmodel.chat.ChatMessageReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageStore_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageReader(it) }
    }
    fun getMessageReader(recentTimeLimit: windows.foundation.TimeSpan): windows.applicationmodel.chat.ChatMessageReader? = memScoped {
        val s0 = allocArray<LongVar>(1)
        recentTimeLimit.write(s0)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageStore_11(ptr, byValue(s0, 8L), out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageReader(it) }
    }
    suspend fun markMessageReadAsync(localChatMessageId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localChatMessageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore_12(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun retrySendMessageAsync(localChatMessageId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(localChatMessageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore_13(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun sendMessageAsync(chatMessage: windows.applicationmodel.chat.ChatMessage?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore_14(ptr, chatMessage?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun validateMessage(chatMessage: windows.applicationmodel.chat.ChatMessage?): windows.applicationmodel.chat.ChatMessageValidationResult? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageStore_15(ptr, chatMessage?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageValidationResult(it) }
    }
    fun onMessageChanged(handler: (windows.applicationmodel.chat.ChatMessageStore?, windows.applicationmodel.chat.ChatMessageChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 16, 17, delegate2(guidOf(0x2a4ed3d1u, 0xd01u, 0x5133u, 0xb9e4ddf68f099485uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.chat.ChatMessageStore(it) }
            val p1 = lent(a1) { windows.applicationmodel.chat.ChatMessageChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun forwardMessageAsync(localChatMessageId: String, addresses: Inspectable?): windows.applicationmodel.chat.ChatMessage? {
        val operation = memScoped {
            val h0 = hstringOf(localChatMessageId)
            val q1 = addresses?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_6(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), h0, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2704edecu, 0x9du, 0x5abbu, 0xa718767718158d88uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.ChatMessage(it) }
            }
        }
    }
    suspend fun getConversationAsync(conversationId: String): windows.applicationmodel.chat.ChatConversation? {
        val operation = memScoped {
            val h0 = hstringOf(conversationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_7(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb9c15f1u, 0x1871u, 0x50c5u, 0x86de6e614d593c57uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.ChatConversation(it) }
            }
        }
    }
    suspend fun getConversationAsync(conversationId: String, transportIds: Inspectable?): windows.applicationmodel.chat.ChatConversation? {
        val operation = memScoped {
            val h0 = hstringOf(conversationId)
            val q1 = transportIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_8(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), h0, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb9c15f1u, 0x1871u, 0x50c5u, 0x86de6e614d593c57uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.ChatConversation(it) }
            }
        }
    }
    suspend fun getConversationFromThreadingInfoAsync(threadingInfo: windows.applicationmodel.chat.ChatConversationThreadingInfo?): windows.applicationmodel.chat.ChatConversation? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_9(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), threadingInfo?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xb9c15f1u, 0x1871u, 0x50c5u, 0x86de6e614d593c57uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.ChatConversation(it) }
            }
        }
    }
    fun getConversationReader(): windows.applicationmodel.chat.ChatConversationReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageStore2_10(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatConversationReader(it) }
    }
    fun getConversationReader(transportIds: Inspectable?): windows.applicationmodel.chat.ChatConversationReader? = memScoped {
        val q0 = transportIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageStore2_11(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), q0, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatConversationReader(it) }
    }
    suspend fun getMessageByRemoteIdAsync(transportId: String, remoteId: String): windows.applicationmodel.chat.ChatMessage? {
        val operation = memScoped {
            val h0 = hstringOf(transportId)
            val h1 = hstringOf(remoteId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_12(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), h0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2704edecu, 0x9du, 0x5abbu, 0xa718767718158d88uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.ChatMessage(it) }
            }
        }
    }
    suspend fun getUnseenCountAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_13(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd60cae9du, 0x88cbu, 0x59f1u, 0x85763fba44796be8uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun getUnseenCountAsync(transportIds: Inspectable?): Int {
        val operation = memScoped {
            val q0 = transportIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_14(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xd60cae9du, 0x88cbu, 0x59f1u, 0x85763fba44796be8uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun markAsSeenAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_15(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun markAsSeenAsync(transportIds: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = transportIds?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_16(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun getSearchReader(value0: windows.applicationmodel.chat.ChatQueryOptions?): windows.applicationmodel.chat.ChatSearchReader? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageStore2_17(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), value0?.ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatSearchReader(it) }
    }
    suspend fun saveMessageAsync(chatMessage: windows.applicationmodel.chat.ChatMessage?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_18(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), chatMessage?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun tryCancelDownloadMessageAsync(localChatMessageId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(localChatMessageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_19(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), h0, out.ptr))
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
    suspend fun tryCancelSendMessageAsync(localChatMessageId: String): Boolean {
        val operation = memScoped {
            val h0 = hstringOf(localChatMessageId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore2_20(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), h0, out.ptr))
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
    fun onStoreChanged(handler: (windows.applicationmodel.chat.ChatMessageStore?, windows.applicationmodel.chat.ChatMessageStoreChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ChatMessageStore.ptr, guidOf(0xad4dc4eeu, 0x3ad4u, 0x491bu, 0xb311abdf9bb22768uL)), 21, 22, delegate2(guidOf(0x3b5903d7u, 0xa037u, 0x5c7cu, 0x833688423d81e408uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.chat.ChatMessageStore(it) }
            val p1 = lent(a1) { windows.applicationmodel.chat.ChatMessageStoreChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun getMessageBySyncIdAsync(syncId: String): windows.applicationmodel.chat.ChatMessage? {
        val operation = memScoped {
            val h0 = hstringOf(syncId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageStore3_6(query(this@ChatMessageStore.ptr, guidOf(0x9adbbb09u, 0x4345u, 0x4ec1u, 0x8b74b7338243719cuL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x2704edecu, 0x9du, 0x5abbu, 0xa718767718158d88uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.ChatMessage(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31f2fd01u, 0xccf6u, 0x580bu, 0x49760a07dd5d3b47uL)
    }
}

private fun abiIChatMessageStoreChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageStoreChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatMessageStoreChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageStoreChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatMessageStoreChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65c66facu, 0xfe8cu, 0x46d4u, 0x911957b8410311d5uL)
    }
}

private fun abiIChatMessageTransport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageTransport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageTransport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageTransport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageTransport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageTransport2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageTransport2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatMessageTransport(ptr: COpaquePointer) : Inspectable(ptr) {
    val isAppSetAsNotificationProvider: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessageTransport_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatMessageTransport_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val transportFriendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageTransport_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val transportId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageTransport_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun requestSetAsNotificationProviderAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatMessageTransport_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val configuration: windows.applicationmodel.chat.ChatMessageTransportConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageTransport2_6(query(this@ChatMessageTransport.ptr, guidOf(0x90a75622u, 0xd84au, 0x4c22u, 0xa94d544444edc8a1uL)), out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatMessageTransportConfiguration(it) }
    }
    val transportKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatMessageTransport2_7(query(this@ChatMessageTransport.ptr, guidOf(0x90a75622u, 0xd84au, 0x4c22u, 0xa94d544444edc8a1uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63a9dbf8u, 0xe6b3u, 0x5c9au, 0x5f85d47925b9bd18uL)
    }
}

private fun abiIChatMessageTransportConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageTransportConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageTransportConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageTransportConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_1611(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_1612(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_1613(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIChatMessageTransportConfiguration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatMessageTransportConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxAttachmentCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatMessageTransportConfiguration_6(ptr, out.ptr))
        out.value
    }
    val maxMessageSizeInKilobytes: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatMessageTransportConfiguration_7(ptr, out.ptr))
        out.value
    }
    val maxRecipientCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatMessageTransportConfiguration_8(ptr, out.ptr))
        out.value
    }
    val supportedVideoFormat: windows.media.mediaproperties.MediaEncodingProfile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageTransportConfiguration_9(ptr, out.ptr))
        out.value?.let { windows.media.mediaproperties.MediaEncodingProfile(it) }
    }
    val extendedProperties: windows.applicationmodel.chat.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageTransportConfiguration_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x879ff725u, 0x1a08u, 0x4acau, 0xa0753355126312e6uL)
    }
}

object ChatMessageTransportKind {
    const val Text: Int = 0
    const val Untriaged: Int = 1
    const val Blocked: Int = 2
    const val Custom: Int = 3
}

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_1726(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_1726(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIChatMessageValidationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageValidationResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageValidationResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatMessageValidationResult_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatMessageValidationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxPartCount: windows.applicationmodel.chat.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageValidationResult_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IReference_UInt32(it) }
    }
    val partCount: windows.applicationmodel.chat.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageValidationResult_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IReference_UInt32(it) }
    }
    val remainingCharacterCountInPart: windows.applicationmodel.chat.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatMessageValidationResult_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IReference_UInt32(it) }
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatMessageValidationResult_9(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25e93a03u, 0x28ecu, 0x5889u, 0x569b7e486b126f18uL)
    }
}

object ChatMessageValidationStatus {
    const val Valid: Int = 0
    const val NoRecipients: Int = 1
    const val InvalidData: Int = 2
    const val MessageTooLarge: Int = 3
    const val TooManyRecipients: Int = 4
    const val TransportInactive: Int = 5
    const val TransportNotFound: Int = 6
    const val TooManyAttachments: Int = 7
    const val InvalidRecipients: Int = 8
    const val InvalidBody: Int = 9
    const val InvalidOther: Int = 10
    const val ValidWithLargeMessage: Int = 11
    const val VoiceRoamingRestriction: Int = 12
    const val DataRoamingRestriction: Int = 13
}

private fun abiIChatQueryOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatQueryOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatQueryOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Chat.ChatQueryOptions"))
    var searchString: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatQueryOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatQueryOptions_7(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2fd364a6u, 0xbf36u, 0x42f7u, 0xb7e7923c0aabfe16uL)
    }
}

private fun abiIChatRecipientDeliveryInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatRecipientDeliveryInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_1726(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIChatRecipientDeliveryInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatRecipientDeliveryInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatRecipientDeliveryInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatRecipientDeliveryInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatRecipientDeliveryInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatRecipientDeliveryInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatRecipientDeliveryInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatRecipientDeliveryInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatRecipientDeliveryInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ChatRecipientDeliveryInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.Chat.ChatRecipientDeliveryInfo"))
    var transportAddress: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatRecipientDeliveryInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIChatRecipientDeliveryInfo_7(ptr, h0))
        }
    var deliveryTime: windows.applicationmodel.chat.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatRecipientDeliveryInfo_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIChatRecipientDeliveryInfo_9(ptr, q0))
        }
    var readTime: windows.applicationmodel.chat.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatRecipientDeliveryInfo_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIChatRecipientDeliveryInfo_11(ptr, q0))
        }
    val transportErrorCodeCategory: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatRecipientDeliveryInfo_12(ptr, out.ptr))
        out.value
    }
    val transportInterpretedErrorCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatRecipientDeliveryInfo_13(ptr, out.ptr))
        out.value
    }
    val transportErrorCode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatRecipientDeliveryInfo_14(ptr, out.ptr))
        out.value
    }
    val isErrorPermanent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatRecipientDeliveryInfo_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatRecipientDeliveryInfo_16(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffc7b2a2u, 0x283cu, 0x4c0au, 0x8a0e8c33bdbf0545uL)
    }
}

object ChatRestoreHistorySpan {
    const val LastMonth: Int = 0
    const val LastYear: Int = 1
    const val AnyTime: Int = 2
}

val IID_IAsyncOperation_IVectorView_IChatItem: CValue<GUID> get() = guidOf(0x65b3eea1u, 0x7b6fu, 0x51a0u, 0xa2eb7fb1dc473022uL)

private fun abiIChatSearchReader_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IChatItem(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.IChatItem?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.IChatItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1568(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IChatItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1569(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4e46b3dbu, 0xf003u, 0x5bfcu, 0x9eebf702f0801949uL)
    }
}

private fun abiIChatSearchReader_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class ChatSearchReader(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun readBatchAsync(): windows.applicationmodel.chat.IVectorView_IChatItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatSearchReader_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x53daad1eu, 0x44e7u, 0x5a96u, 0x86882db7c00d8143uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.IVectorView_IChatItem(it) }
            }
        }
    }
    suspend fun readBatchAsync(count: Int): windows.applicationmodel.chat.IVectorView_IChatItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatSearchReader_7(ptr, count, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x53daad1eu, 0x44e7u, 0x5a96u, 0x86882db7c00d8143uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.chat.IVectorView_IChatItem(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4665fe49u, 0x9020u, 0x4752u, 0x980d39612325f589uL)
    }
}

object ChatStoreChangedEventKind {
    const val NotificationsMissed: Int = 0
    const val StoreModified: Int = 1
    const val MessageCreated: Int = 2
    const val MessageModified: Int = 3
    const val MessageDeleted: Int = 4
    const val ConversationModified: Int = 5
    const val ConversationDeleted: Int = 6
    const val ConversationTransportDeleted: Int = 7
}

private fun abiIChatSyncConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatSyncConfiguration_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIChatSyncConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatSyncConfiguration_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class ChatSyncConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    var isSyncEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatSyncConfiguration_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIChatSyncConfiguration_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var restoreHistorySpan: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatSyncConfiguration_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIChatSyncConfiguration_9(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9f869b2u, 0x69f4u, 0x4affu, 0x82b606992ff402d2uL)
    }
}

private fun abiIChatSyncManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatSyncManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatSyncManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIChatSyncManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIChatSyncManager_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIChatSyncManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ChatSyncManager(ptr: COpaquePointer) : Inspectable(ptr) {
    val configuration: windows.applicationmodel.chat.ChatSyncConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIChatSyncManager_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.ChatSyncConfiguration(it) }
    }
    suspend fun associateAccountAsync(webAccount: windows.security.credentials.WebAccount?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatSyncManager_7(ptr, webAccount?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun unassociateAccountAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatSyncManager_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun isAccountAssociated(webAccount: windows.security.credentials.WebAccount?): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIChatSyncManager_9(ptr, webAccount?.ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun startSync(): Unit = memScoped {
        checkHresult(abiIChatSyncManager_10(ptr))
        Unit
    }
    suspend fun setConfigurationAsync(configuration: windows.applicationmodel.chat.ChatSyncConfiguration?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIChatSyncManager_11(ptr, configuration?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ba52c63u, 0x2650u, 0x486fu, 0xb4b46bd9d3d63c84uL)
    }
}

object ChatTransportErrorCodeCategory {
    const val None: Int = 0
    const val Http: Int = 1
    const val Network: Int = 2
    const val MmsServer: Int = 3
}

object ChatTransportInterpretedErrorCode {
    const val None: Int = 0
    const val Unknown: Int = 1
    const val InvalidRecipientAddress: Int = 2
    const val NetworkConnectivity: Int = 3
    const val ServiceDenied: Int = 4
    const val Timeout: Int = 5
}

class IChatItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val itemKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIChatItem_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8751d000u, 0xceb1u, 0x4243u, 0xb80315d45a1dd428uL)
    }
}

private fun abiIRcsEndUserMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsEndUserMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsEndUserMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsEndUserMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_RcsEndUserMessageAction: CValue<GUID> get() = guidOf(0x9607e377u, 0xe873u, 0x5091u, 0x9e328695e8f50e7auL)

class IVectorView_RcsEndUserMessageAction(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.RcsEndUserMessageAction?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.RcsEndUserMessageAction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1568(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.RcsEndUserMessageAction(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1569(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9607e377u, 0xe873u, 0x5091u, 0x9e328695e8f50e7auL)
    }
}

private fun abiIRcsEndUserMessage_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsEndUserMessage_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRcsEndUserMessage_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class RcsEndUserMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    val transportId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsEndUserMessage_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsEndUserMessage_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsEndUserMessage_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isPinRequired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRcsEndUserMessage_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val actions: windows.applicationmodel.chat.IVectorView_RcsEndUserMessageAction? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsEndUserMessage_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IVectorView_RcsEndUserMessageAction(it) }
    }
    suspend fun sendResponseAsync(action: windows.applicationmodel.chat.RcsEndUserMessageAction?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRcsEndUserMessage_11(ptr, action?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun sendResponseWithPinAsync(action: windows.applicationmodel.chat.RcsEndUserMessageAction?, pin: String): Unit {
        val operation = memScoped {
            val h1 = hstringOf(pin)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRcsEndUserMessage_12(ptr, action?.ptr, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7cda5ebu, 0xcbd7u, 0x4f3bu, 0x8526b506dec35c53uL)
    }
}

private fun abiIRcsEndUserMessageAction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RcsEndUserMessageAction(ptr: COpaquePointer) : Inspectable(ptr) {
    val label: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsEndUserMessageAction_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92378737u, 0x9b42u, 0x46d3u, 0x9d5e3c1b2dae7cb8uL)
    }
}

private fun abiIRcsEndUserMessageAvailableEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsEndUserMessageAvailableEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RcsEndUserMessageAvailableEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val isMessageAvailable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRcsEndUserMessageAvailableEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val message: windows.applicationmodel.chat.RcsEndUserMessage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsEndUserMessageAvailableEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.RcsEndUserMessage(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d45ae01u, 0x3f89u, 0x41eau, 0x97029e9ed411aa98uL)
    }
}

private fun abiIRcsEndUserMessageAvailableTriggerDetails_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsEndUserMessageAvailableTriggerDetails_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RcsEndUserMessageAvailableTriggerDetails(ptr: COpaquePointer) : Inspectable(ptr) {
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsEndUserMessageAvailableTriggerDetails_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsEndUserMessageAvailableTriggerDetails_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b97742du, 0x351fu, 0x4692u, 0xb41e1b035dc18986uL)
    }
}

class RcsEndUserMessageManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onMessageAvailableChanged(handler: (windows.applicationmodel.chat.RcsEndUserMessageManager?, windows.applicationmodel.chat.RcsEndUserMessageAvailableEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x8d6beb36u, 0xf6ceu, 0x5769u, 0x96c225326eb463f6uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.chat.RcsEndUserMessageManager(it) }
            val p1 = lent(a1) { windows.applicationmodel.chat.RcsEndUserMessageAvailableEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3054ae5au, 0x4d1fu, 0x4b59u, 0x9433126c734e86a6uL)
    }
}

private fun abiIRcsManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_RcsTransport: CValue<GUID> get() = guidOf(0x17e1f428u, 0x6e60u, 0x5153u, 0xb0a65faf186561c1uL)

private fun abiIRcsManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_RcsTransport(ptr: COpaquePointer) : ComVector<windows.applicationmodel.chat.RcsTransport?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.chat.RcsTransport? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_1568(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.chat.RcsTransport(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_1569(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x627ce33u, 0x6cf1u, 0x5bc9u, 0x9508938d67a494eduL)
    }
}

val IID_IAsyncOperation_RcsTransport: CValue<GUID> get() = guidOf(0xf88774e8u, 0x9664u, 0x5df5u, 0xabbdc64556d25062uL)

private fun abiIRcsManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRcsManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class RcsManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getEndUserMessageManager(): windows.applicationmodel.chat.RcsEndUserMessageManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRcsManagerStatics_6(factory("Windows.ApplicationModel.Chat.RcsManager", guidOf(0x7d270ac5u, 0xabdu, 0x4f31u, 0x9b99a59e71a7b731uL)), out.ptr))
            out.value?.let { windows.applicationmodel.chat.RcsEndUserMessageManager(it) }
        }
    
        suspend fun getTransportsAsync(): windows.applicationmodel.chat.IVectorView_RcsTransport? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRcsManagerStatics_7(factory("Windows.ApplicationModel.Chat.RcsManager", guidOf(0x7d270ac5u, 0xabdu, 0x4f31u, 0x9b99a59e71a7b731uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xf6555a8du, 0xa624u, 0x5eb4u, 0xa2f3f5b1c5c1a0d2uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.chat.IVectorView_RcsTransport(it) }
                }
            }
        }
    
        suspend fun getTransportAsync(transportId: String): windows.applicationmodel.chat.RcsTransport? {
            val operation = memScoped {
                val h0 = hstringOf(transportId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRcsManagerStatics_8(factory("Windows.ApplicationModel.Chat.RcsManager", guidOf(0x7d270ac5u, 0xabdu, 0x4f31u, 0x9b99a59e71a7b731uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7851a9c5u, 0x1467u, 0x5c7du, 0xaf7457ec6bd33417uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.chat.RcsTransport(it) }
                }
            }
        }
    
        suspend fun leaveConversationAsync(conversation: windows.applicationmodel.chat.ChatConversation?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIRcsManagerStatics_9(factory("Windows.ApplicationModel.Chat.RcsManager", guidOf(0x7d270ac5u, 0xabdu, 0x4f31u, 0x9b99a59e71a7b731uL)), conversation?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        fun onTransportListChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.ApplicationModel.Chat.RcsManager", guidOf(0xcd49ad18u, 0xad8au, 0x42aau, 0x8eeba798a8808959uL)), 6, 7, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

object RcsServiceKind {
    const val Chat: Int = 0
    const val GroupChat: Int = 1
    const val FileTransfer: Int = 2
    const val Capability: Int = 3
}

private fun abiIRcsServiceKindSupportedChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RcsServiceKindSupportedChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val serviceKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRcsServiceKindSupportedChangedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf47ea244u, 0xe783u, 0x4866u, 0xb3a74e5ccf023070uL)
    }
}

private fun abiIRcsTransport_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsTransport_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsTransport_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsTransport_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsTransport_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsTransport_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIRcsTransport_12(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class RcsTransport(ptr: COpaquePointer) : Inspectable(ptr) {
    val extendedProperties: windows.applicationmodel.chat.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsTransport_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.IMapView_String_Object(it) }
    }
    val isActive: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRcsTransport_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val transportFriendlyName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsTransport_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val transportId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsTransport_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val configuration: windows.applicationmodel.chat.RcsTransportConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRcsTransport_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.chat.RcsTransportConfiguration(it) }
    }
    fun isStoreAndForwardEnabled(serviceKind: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRcsTransport_11(ptr, serviceKind, out.ptr))
        out.value.toInt() != 0
    }
    fun isServiceKindSupported(serviceKind: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRcsTransport_12(ptr, serviceKind, out.ptr))
        out.value.toInt() != 0
    }
    fun onServiceKindSupportedChanged(handler: (windows.applicationmodel.chat.RcsTransport?, windows.applicationmodel.chat.RcsServiceKindSupportedChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0xe5f1c3a4u, 0xe498u, 0x50b0u, 0x91fe94ebb01de0abuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.chat.RcsTransport(it) }
            val p1 = lent(a1) { windows.applicationmodel.chat.RcsServiceKindSupportedChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfea34759u, 0xf37cu, 0x4319u, 0x8546ec84d21d30ffuL)
    }
}

private fun abiIRcsTransportConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsTransportConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsTransportConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsTransportConfiguration_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsTransportConfiguration_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRcsTransportConfiguration_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RcsTransportConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val maxAttachmentCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRcsTransportConfiguration_6(ptr, out.ptr))
        out.value
    }
    val maxMessageSizeInKilobytes: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRcsTransportConfiguration_7(ptr, out.ptr))
        out.value
    }
    val maxGroupMessageSizeInKilobytes: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRcsTransportConfiguration_8(ptr, out.ptr))
        out.value
    }
    val maxRecipientCount: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRcsTransportConfiguration_9(ptr, out.ptr))
        out.value
    }
    val maxFileSizeInKilobytes: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRcsTransportConfiguration_10(ptr, out.ptr))
        out.value
    }
    val warningFileSizeInKilobytes: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIRcsTransportConfiguration_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1fccb102u, 0x2472u, 0x4bb9u, 0x9988c1211c83e8a9uL)
    }
}

private fun abiIRemoteParticipantComposingChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteParticipantComposingChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRemoteParticipantComposingChangedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RemoteParticipantComposingChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val transportId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteParticipantComposingChangedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val participantAddress: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRemoteParticipantComposingChangedEventArgs_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isComposing: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIRemoteParticipantComposingChangedEventArgs_8(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1ec045a7u, 0xcfc9u, 0x45c9u, 0x9876449f2bc180f5uL)
    }
}

