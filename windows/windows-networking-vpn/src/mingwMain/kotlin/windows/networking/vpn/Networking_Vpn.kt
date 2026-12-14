@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.networking.vpn

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIVpnChannelStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVpnChannelStatics(ptr: COpaquePointer) : Inspectable(ptr) {
    fun processEventAsync(thirdPartyPlugIn: Inspectable?, event: Inspectable?): Unit = memScoped {
        checkHresult(abiIVpnChannelStatics_6(ptr, thirdPartyPlugIn?.ptr, event?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x88eb062du, 0xe818u, 0x4ffdu, 0x98a6363e3736c95duL)
    }
}

private fun abiIVpnCredential_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCredential_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCredential_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCredential_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVpnCredential(ptr: COpaquePointer) : Inspectable(ptr) {
    val passkeyCredential: windows.security.credentials.PasswordCredential? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCredential_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
    val certificateCredential: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCredential_7(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    val additionalPin: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCredential_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val oldPasswordCredential: windows.security.credentials.PasswordCredential? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCredential_9(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7e78af3u, 0xa46du, 0x404bu, 0x87291832522853acuL)
    }
}

private fun abiIVpnCustomPrompt_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPrompt_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPrompt_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPrompt_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnCustomPrompt_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPrompt_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class IVpnCustomPrompt(ptr: COpaquePointer) : Inspectable(ptr) {
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPrompt_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPrompt_6(ptr, h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var bordered: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_10(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)
    }
}

private fun abiIVpnCustomPromptElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPromptElement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPromptElement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPromptElement_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnCustomPromptElement_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPromptElement_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class IVpnCustomPromptElement(ptr: COpaquePointer) : Inspectable(ptr) {
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPromptElement_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPromptElement_6(ptr, h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptElement_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptElement_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var emphasized: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptElement_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptElement_10(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)
    }
}

val IID_IIterable_HostName: CValue<GUID> get() = guidOf(0x9e5f3ed0u, 0xcf1cu, 0x5d38u, 0x832cacea6164bf5cuL)

val IID_IIterator_HostName: CValue<GUID> get() = guidOf(0x557bf83cu, 0xa428u, 0x5dbdu, 0xa0fe05f6ee543d45uL)

private fun abiIIterator_1_6_16517(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_16518(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_16519(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_HostName(ptr: COpaquePointer) : ComIterator<windows.networking.HostName?>(ptr) {
    override val current: windows.networking.HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_16517(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_16518(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_16519(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x557bf83cu, 0xa428u, 0x5dbdu, 0xa0fe05f6ee543d45uL)
    }
}

private fun abiIIterable_1_6_16520(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_HostName(ptr: COpaquePointer) : ComIterable<windows.networking.HostName?>(ptr) {
    override fun first(): windows.networking.vpn.IIterator_HostName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_16520(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IIterator_HostName(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e5f3ed0u, 0xcf1cu, 0x5d38u, 0x832cacea6164bf5cuL)
    }
}

private fun abiIVpnDomainNameInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3), address(a4))

class IVpnDomainNameInfoFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createVpnDomainNameInfo(name: String, nameType: Int, dnsServerList: Inspectable?, proxyServerList: Inspectable?): windows.networking.vpn.VpnDomainNameInfo? = memScoped {
        val h0 = hstringOf(name)
        val q2 = dnsServerList?.let { query(it.ptr, guidOf(0x9e5f3ed0u, 0xcf1cu, 0x5d38u, 0x832cacea6164bf5cuL)) }
        val q3 = proxyServerList?.let { query(it.ptr, guidOf(0x9e5f3ed0u, 0xcf1cu, 0x5d38u, 0x832cacea6164bf5cuL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnDomainNameInfoFactory_6(ptr, h0, nameType, q2, q3, out.ptr))
        out.value?.let { windows.networking.vpn.VpnDomainNameInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2507bb75u, 0x28fu, 0x4688u, 0x8d3ac4531df37da8uL)
    }
}

class IVpnInterfaceIdFactory(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e2ddca2u, 0x1712u, 0x4ce4u, 0xb1798c652c6d1000uL)
    }
}

val IID_IVector_HostName: CValue<GUID> get() = guidOf(0x90c71c29u, 0xa9b5u, 0x5267u, 0xa5ad8b756736317cuL)

private fun abiIVector_1_6_16522(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_16523(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_HostName: CValue<GUID> get() = guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)

private fun abiIVectorView_1_6_16524(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_16525(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_HostName(ptr: COpaquePointer) : ComVector<windows.networking.HostName?>(ptr) {
    override operator fun get(index: UInt): windows.networking.HostName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)
    }
}

private fun abiIVector_1_8_16526(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_16527(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_16528(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_16529(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_16530(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_16531(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_16532(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_HostName(ptr: COpaquePointer) : ComVector<windows.networking.HostName?>(ptr) {
    override operator fun get(index: UInt): windows.networking.HostName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_16522(ptr, index, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16523(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.vpn.IVectorView_HostName? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16526(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_HostName(it) }
    }
    operator fun set(index: UInt, value0: windows.networking.HostName?): Unit = memScoped {
        checkHresult(abiIVector_1_10_16527(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.networking.HostName?): Unit = memScoped {
        checkHresult(abiIVector_1_11_16528(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16529(ptr, index))
        Unit
    }
    fun append(value0: windows.networking.HostName?): Unit = memScoped {
        checkHresult(abiIVector_1_13_16530(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16531(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16532(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x90c71c29u, 0xa9b5u, 0x5267u, 0xa5ad8b756736317cuL)
    }
}

private fun abiIVpnNamespaceInfoFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class IVpnNamespaceInfoFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createVpnNamespaceInfo(name: String, dnsServerList: Inspectable?, proxyServerList: Inspectable?): windows.networking.vpn.VpnNamespaceInfo? = memScoped {
        val h0 = hstringOf(name)
        val q1 = dnsServerList?.let { query(it.ptr, guidOf(0x90c71c29u, 0xa9b5u, 0x5267u, 0xa5ad8b756736317cuL)) }
        val q2 = proxyServerList?.let { query(it.ptr, guidOf(0x90c71c29u, 0xa9b5u, 0x5267u, 0xa5ad8b756736317cuL)) }
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnNamespaceInfoFactory_6(ptr, h0, q1, q2, out.ptr))
        out.value?.let { windows.networking.vpn.VpnNamespaceInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb3e951au, 0xb0ceu, 0x442bu, 0xacbb5f99b202c31cuL)
    }
}

private fun abiIVpnPacketBufferFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

class IVpnPacketBufferFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createVpnPacketBuffer(parentBuffer: windows.networking.vpn.VpnPacketBuffer?, offset: UInt, length: UInt): windows.networking.vpn.VpnPacketBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPacketBufferFactory_6(ptr, parentBuffer?.ptr, offset, length, out.ptr))
        out.value?.let { windows.networking.vpn.VpnPacketBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e2ddca2u, 0x1712u, 0x4ce4u, 0xb1798c652c6d9999uL)
    }
}

private fun abiIVpnPlugIn_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPlugIn_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPlugIn_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVpnPlugIn_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class IVpnPlugIn(ptr: COpaquePointer) : Inspectable(ptr) {
    fun connect(channel: windows.networking.vpn.VpnChannel?): Unit = memScoped {
        checkHresult(abiIVpnPlugIn_6(ptr, channel?.ptr))
        Unit
    }
    fun disconnect(channel: windows.networking.vpn.VpnChannel?): Unit = memScoped {
        checkHresult(abiIVpnPlugIn_7(ptr, channel?.ptr))
        Unit
    }
    fun encapsulate(channel: windows.networking.vpn.VpnChannel?, packets: windows.networking.vpn.VpnPacketBufferList?, encapulatedPackets: windows.networking.vpn.VpnPacketBufferList?): Unit = memScoped {
        checkHresult(abiIVpnPlugIn_9(ptr, channel?.ptr, packets?.ptr, encapulatedPackets?.ptr))
        Unit
    }
    fun decapsulate(channel: windows.networking.vpn.VpnChannel?, encapBuffer: windows.networking.vpn.VpnPacketBuffer?, decapsulatedPackets: windows.networking.vpn.VpnPacketBufferList?, controlPacketsToSend: windows.networking.vpn.VpnPacketBufferList?): Unit = memScoped {
        checkHresult(abiIVpnPlugIn_10(ptr, channel?.ptr, encapBuffer?.ptr, decapsulatedPackets?.ptr, controlPacketsToSend?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xceb78d07u, 0xd0a8u, 0x4703u, 0xa091c8c2c0915bc4uL)
    }
}

private fun abiIVpnPlugInReconnectTransport_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IVpnPlugInReconnectTransport(ptr: COpaquePointer) : Inspectable(ptr) {
    fun reconnectTransport(channel: windows.networking.vpn.VpnChannel?, context: Inspectable?): Unit = memScoped {
        checkHresult(abiIVpnPlugInReconnectTransport_6(ptr, channel?.ptr, context?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9d5a1092u, 0xbb46u, 0x4d34u, 0x9d88f217893076f4uL)
    }
}

private fun abiIVpnProfile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnProfile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_VpnAppId: CValue<GUID> get() = guidOf(0x89097d58u, 0xedb8u, 0x5ad4u, 0xabc5603f21dd4b15uL)

val IID_IVectorView_VpnAppId: CValue<GUID> get() = guidOf(0xfaecbc50u, 0xda9au, 0x5102u, 0x82291dd24e873d1fuL)

class IVectorView_VpnAppId(ptr: COpaquePointer) : ComVector<windows.networking.vpn.VpnAppId?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.VpnAppId? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.VpnAppId(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfaecbc50u, 0xda9au, 0x5102u, 0x82291dd24e873d1fuL)
    }
}

class IVector_VpnAppId(ptr: COpaquePointer) : ComVector<windows.networking.vpn.VpnAppId?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.VpnAppId? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_16522(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.VpnAppId(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16523(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.vpn.IVectorView_VpnAppId? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16526(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_VpnAppId(it) }
    }
    operator fun set(index: UInt, value0: windows.networking.vpn.VpnAppId?): Unit = memScoped {
        checkHresult(abiIVector_1_10_16527(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.networking.vpn.VpnAppId?): Unit = memScoped {
        checkHresult(abiIVector_1_11_16528(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16529(ptr, index))
        Unit
    }
    fun append(value0: windows.networking.vpn.VpnAppId?): Unit = memScoped {
        checkHresult(abiIVector_1_13_16530(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16531(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16532(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x89097d58u, 0xedb8u, 0x5ad4u, 0xabc5603f21dd4b15uL)
    }
}

private fun abiIVpnProfile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_VpnRoute: CValue<GUID> get() = guidOf(0x5b026bd8u, 0x2cc5u, 0x5570u, 0xbde50db7c4331279uL)

val IID_IVectorView_VpnRoute: CValue<GUID> get() = guidOf(0x43701a74u, 0xe497u, 0x5559u, 0xa71b11d0156fa839uL)

class IVectorView_VpnRoute(ptr: COpaquePointer) : ComVector<windows.networking.vpn.VpnRoute?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.VpnRoute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.VpnRoute(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43701a74u, 0xe497u, 0x5559u, 0xa71b11d0156fa839uL)
    }
}

class IVector_VpnRoute(ptr: COpaquePointer) : ComVector<windows.networking.vpn.VpnRoute?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.VpnRoute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_16522(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.VpnRoute(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16523(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.vpn.IVectorView_VpnRoute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16526(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_VpnRoute(it) }
    }
    operator fun set(index: UInt, value0: windows.networking.vpn.VpnRoute?): Unit = memScoped {
        checkHresult(abiIVector_1_10_16527(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.networking.vpn.VpnRoute?): Unit = memScoped {
        checkHresult(abiIVector_1_11_16528(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16529(ptr, index))
        Unit
    }
    fun append(value0: windows.networking.vpn.VpnRoute?): Unit = memScoped {
        checkHresult(abiIVector_1_13_16530(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16531(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16532(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b026bd8u, 0x2cc5u, 0x5570u, 0xbde50db7c4331279uL)
    }
}

private fun abiIVpnProfile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_VpnDomainNameInfo: CValue<GUID> get() = guidOf(0x8179b6f2u, 0x7273u, 0x5ca3u, 0xa81b53e902ca209buL)

val IID_IVectorView_VpnDomainNameInfo: CValue<GUID> get() = guidOf(0xd4772f57u, 0x2328u, 0x5c25u, 0x9a11246da17e39d5uL)

class IVectorView_VpnDomainNameInfo(ptr: COpaquePointer) : ComVector<windows.networking.vpn.VpnDomainNameInfo?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.VpnDomainNameInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.VpnDomainNameInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4772f57u, 0x2328u, 0x5c25u, 0x9a11246da17e39d5uL)
    }
}

class IVector_VpnDomainNameInfo(ptr: COpaquePointer) : ComVector<windows.networking.vpn.VpnDomainNameInfo?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.VpnDomainNameInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_16522(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.VpnDomainNameInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16523(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.vpn.IVectorView_VpnDomainNameInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16526(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_VpnDomainNameInfo(it) }
    }
    operator fun set(index: UInt, value0: windows.networking.vpn.VpnDomainNameInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_10_16527(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.networking.vpn.VpnDomainNameInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_11_16528(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16529(ptr, index))
        Unit
    }
    fun append(value0: windows.networking.vpn.VpnDomainNameInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_13_16530(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16531(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16532(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8179b6f2u, 0x7273u, 0x5ca3u, 0xa81b53e902ca209buL)
    }
}

private fun abiIVpnProfile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_VpnTrafficFilter: CValue<GUID> get() = guidOf(0x2a5b9ad8u, 0xf005u, 0x5f69u, 0xad81300642e7c667uL)

val IID_IVectorView_VpnTrafficFilter: CValue<GUID> get() = guidOf(0x75de1766u, 0xee22u, 0x56e9u, 0xbe992714065349e5uL)

class IVectorView_VpnTrafficFilter(ptr: COpaquePointer) : ComVector<windows.networking.vpn.VpnTrafficFilter?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.VpnTrafficFilter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.VpnTrafficFilter(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75de1766u, 0xee22u, 0x56e9u, 0xbe992714065349e5uL)
    }
}

class IVector_VpnTrafficFilter(ptr: COpaquePointer) : ComVector<windows.networking.vpn.VpnTrafficFilter?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.VpnTrafficFilter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_16522(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.VpnTrafficFilter(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16523(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.vpn.IVectorView_VpnTrafficFilter? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16526(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_VpnTrafficFilter(it) }
    }
    operator fun set(index: UInt, value0: windows.networking.vpn.VpnTrafficFilter?): Unit = memScoped {
        checkHresult(abiIVector_1_10_16527(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.networking.vpn.VpnTrafficFilter?): Unit = memScoped {
        checkHresult(abiIVector_1_11_16528(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16529(ptr, index))
        Unit
    }
    fun append(value0: windows.networking.vpn.VpnTrafficFilter?): Unit = memScoped {
        checkHresult(abiIVector_1_13_16530(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16531(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16532(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a5b9ad8u, 0xf005u, 0x5f69u, 0xad81300642e7c667uL)
    }
}

private fun abiIVpnProfile_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnProfile_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnProfile_13(self: COpaquePointer?, a0: UByte): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnProfile_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnProfile_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class IVpnProfile(ptr: COpaquePointer) : Inspectable(ptr) {
    var profileName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnProfile_7(ptr, h0))
        }
    val appTriggers: windows.networking.vpn.IVector_VpnAppId? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_8(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnAppId(it) }
    }
    val routes: windows.networking.vpn.IVector_VpnRoute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_9(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnRoute(it) }
    }
    val domainNameInfoList: windows.networking.vpn.IVector_VpnDomainNameInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_10(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnDomainNameInfo(it) }
    }
    val trafficFilters: windows.networking.vpn.IVector_VpnTrafficFilter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_11(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnTrafficFilter(it) }
    }
    var rememberCredentials: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnProfile_12(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnProfile_13(ptr, (if (value) 1 else 0).toUByte()))
        }
    var alwaysOn: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnProfile_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnProfile_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)
    }
}

private fun abiIVpnRouteFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

class IVpnRouteFactory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createVpnRoute(address0: windows.networking.HostName?, prefixSize: UByte): windows.networking.vpn.VpnRoute? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnRouteFactory_6(ptr, address0?.ptr, prefixSize, out.ptr))
        out.value?.let { windows.networking.vpn.VpnRoute(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbdeab5ffu, 0x45cfu, 0x4b99u, 0x83fbdb3bc2672b02uL)
    }
}

private fun abiIVpnAppId_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnAppId_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVpnAppId_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnAppId_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnAppIdFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class VpnAppId(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(type: Int, value0: String) : this(newVpnAppId0(type, value0))
    var type: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnAppId_6(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnAppId_7(ptr, value))
        }
    var value: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnAppId_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnAppId_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7b06a635u, 0x5c58u, 0x41d9u, 0x94a7bfbcf1d8ca54uL)
    }
}

private fun newVpnAppId0(type: Int, value0: String): COpaquePointer = memScoped {
    val h1 = hstringOf(value0)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVpnAppIdFactory_6(factory("Windows.Networking.Vpn.VpnAppId", guidOf(0x46adfd2au, 0xaabu, 0x4fdbu, 0x821dd3ddc919788buL)), type, h1, out.ptr))
    out.value!!
}

object VpnAppIdType {
    const val PackageFamilyName: Int = 0
    const val FullyQualifiedBinaryName: Int = 1
    const val FilePath: Int = 2
}

object VpnAuthenticationMethod {
    const val Mschapv2: Int = 0
    const val Eap: Int = 1
    const val Certificate: Int = 2
    const val PresharedKey: Int = 3
}

private fun abiIVpnChannel_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVpnChannel_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: UByte, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), a7.toInt(), address(a8), address(a9))

private fun abiIVpnChannel_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVpnChannel_9(self: COpaquePointer?, a0: Int, a1: UByte, a2: UByte, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIVpnChannel_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IVpnCustomPrompt: CValue<GUID> get() = guidOf(0x804449c2u, 0x3bc1u, 0x5cfeu, 0x84683bbece4a5cd7uL)

class IVectorView_IVpnCustomPrompt(ptr: COpaquePointer) : ComVector<windows.networking.vpn.IVpnCustomPrompt?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.IVpnCustomPrompt? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.IVpnCustomPrompt(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x804449c2u, 0x3bc1u, 0x5cfeu, 0x84683bbece4a5cd7uL)
    }
}

private fun abiIVpnChannel_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIVpnChannel2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: UByte, a8: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), a7.toInt(), address(a8))

private fun abiIVpnChannel2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), a7.toInt())

private fun abiIVpnChannel2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_IVpnCustomPromptElement: CValue<GUID> get() = guidOf(0x25eaf5ebu, 0x2f39u, 0x5b4du, 0xbb6ee652c7d00f6auL)

class IVectorView_IVpnCustomPromptElement(ptr: COpaquePointer) : ComVector<windows.networking.vpn.IVpnCustomPromptElement?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.IVpnCustomPromptElement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.IVpnCustomPromptElement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25eaf5ebu, 0x2f39u, 0x5b4du, 0xbb6ee652c7d00f6auL)
    }
}

private fun abiIVpnChannel2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_VpnCredential: CValue<GUID> get() = guidOf(0x216a6f97u, 0xdba1u, 0x5f71u, 0xa14b2818ad3c4c69uL)

private fun abiIVpnChannel2_13(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2), address(a3))

private fun abiIVpnChannel2_14(self: COpaquePointer?, a0: Int, a1: UInt, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1.toInt(), address(a2))

private fun abiIVpnChannel2_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIVpnChannel2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: UByte, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), a7.toInt(), address(a8), address(a9), address(a10))

private fun abiIVpnChannel4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_Object: CValue<GUID> get() = guidOf(0x92b849bu, 0x60b1u, 0x52beu, 0xa44a6fe8e933cbe4uL)

val IID_IIterator_Object: CValue<GUID> get() = guidOf(0x44a94f2du, 0x4f8u, 0x5091u, 0xb336be7892dd10beuL)

class IIterator_Object(ptr: COpaquePointer) : ComIterator<Inspectable?>(ptr) {
    override val current: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_16517(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_16518(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_16519(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44a94f2du, 0x4f8u, 0x5091u, 0xb336be7892dd10beuL)
    }
}

class IIterable_Object(ptr: COpaquePointer) : ComIterable<Inspectable?>(ptr) {
    override fun first(): windows.networking.vpn.IIterator_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_16520(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IIterator_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x92b849bu, 0x60b1u, 0x52beu, 0xa44a6fe8e933cbe4uL)
    }
}

private fun abiIVpnChannel4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: UByte, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), a7.toInt(), address(a8), address(a9))

private fun abiIVpnChannel4_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVpnChannel4_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVpnChannel4_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVpnChannel4_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannel5_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVpnChannel5_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVpnChannel6_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class VpnChannel(ptr: COpaquePointer) : Inspectable(ptr) {
    fun associateTransport(mainOuterTunnelTransport: Inspectable?, optionalOuterTunnelTransport: Inspectable?): Unit = memScoped {
        checkHresult(abiIVpnChannel_6(ptr, mainOuterTunnelTransport?.ptr, optionalOuterTunnelTransport?.ptr))
        Unit
    }
    fun start(assignedClientIPv4list: Inspectable?, assignedClientIPv6list: Inspectable?, vpnInterfaceId: windows.networking.vpn.VpnInterfaceId?, routeScope: windows.networking.vpn.VpnRouteAssignment?, namespaceScope: windows.networking.vpn.VpnNamespaceAssignment?, mtuSize: UInt, maxFrameSize: UInt, optimizeForLowCostNetwork: Boolean, mainOuterTunnelTransport: Inspectable?, optionalOuterTunnelTransport: Inspectable?): Unit = memScoped {
        val q0 = assignedClientIPv4list?.let { query(it.ptr, guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)) }
        val q1 = assignedClientIPv6list?.let { query(it.ptr, guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)) }
        checkHresult(abiIVpnChannel_7(ptr, q0, q1, vpnInterfaceId?.ptr, routeScope?.ptr, namespaceScope?.ptr, mtuSize, maxFrameSize, (if (optimizeForLowCostNetwork) 1 else 0).toUByte(), mainOuterTunnelTransport?.ptr, optionalOuterTunnelTransport?.ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIVpnChannel_8(ptr))
        Unit
    }
    fun requestCredentials(credType: Int, isRetry: Boolean, isSingleSignOnCredential: Boolean, certificate: windows.security.cryptography.certificates.Certificate?): windows.networking.vpn.VpnPickedCredential? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannel_9(ptr, credType, (if (isRetry) 1 else 0).toUByte(), (if (isSingleSignOnCredential) 1 else 0).toUByte(), certificate?.ptr, out.ptr))
        out.value?.let { windows.networking.vpn.VpnPickedCredential(it) }
    }
    fun logDiagnosticMessage(message: String): Unit = memScoped {
        val h0 = hstringOf(message)
        checkHresult(abiIVpnChannel_11(ptr, h0))
        Unit
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVpnChannel_12(ptr, out.ptr))
        out.value
    }
    val configuration: windows.networking.vpn.VpnChannelConfiguration? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannel_13(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.VpnChannelConfiguration(it) }
    }
    fun onActivityChange(handler: (windows.networking.vpn.VpnChannel?, windows.networking.vpn.VpnChannelActivityEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x39907949u, 0xa8ccu, 0x5ce5u, 0x9e0a06e3b2d31570uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.vpn.VpnChannel(it) }
            val p1 = lent(a1) { windows.networking.vpn.VpnChannelActivityEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var plugInContext: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannel_17(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVpnChannel_16(ptr, value?.ptr))
        }
    val systemHealth: windows.networking.vpn.VpnSystemHealth? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannel_18(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.VpnSystemHealth(it) }
    }
    fun requestCustomPrompt(customPrompt: Inspectable?): Unit = memScoped {
        val q0 = customPrompt?.let { query(it.ptr, guidOf(0x804449c2u, 0x3bc1u, 0x5cfeu, 0x84683bbece4a5cd7uL)) }
        checkHresult(abiIVpnChannel_19(ptr, q0))
        Unit
    }
    fun setErrorMessage(message: String): Unit = memScoped {
        val h0 = hstringOf(message)
        checkHresult(abiIVpnChannel_20(ptr, h0))
        Unit
    }
    fun setAllowedSslTlsVersions(tunnelTransport: Inspectable?, useTls12: Boolean): Unit = memScoped {
        checkHresult(abiIVpnChannel_21(ptr, tunnelTransport?.ptr, (if (useTls12) 1 else 0).toUByte()))
        Unit
    }
    fun startWithMainTransport(assignedClientIPv4list: Inspectable?, assignedClientIPv6list: Inspectable?, vpnInterfaceId: windows.networking.vpn.VpnInterfaceId?, assignedRoutes: windows.networking.vpn.VpnRouteAssignment?, assignedDomainName: windows.networking.vpn.VpnDomainNameAssignment?, mtuSize: UInt, maxFrameSize: UInt, Reserved: Boolean, mainOuterTunnelTransport: Inspectable?): Unit = memScoped {
        val q0 = assignedClientIPv4list?.let { query(it.ptr, guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)) }
        val q1 = assignedClientIPv6list?.let { query(it.ptr, guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)) }
        checkHresult(abiIVpnChannel2_6(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), q0, q1, vpnInterfaceId?.ptr, assignedRoutes?.ptr, assignedDomainName?.ptr, mtuSize, maxFrameSize, (if (Reserved) 1 else 0).toUByte(), mainOuterTunnelTransport?.ptr))
        Unit
    }
    fun startExistingTransports(assignedClientIPv4list: Inspectable?, assignedClientIPv6list: Inspectable?, vpnInterfaceId: windows.networking.vpn.VpnInterfaceId?, assignedRoutes: windows.networking.vpn.VpnRouteAssignment?, assignedDomainName: windows.networking.vpn.VpnDomainNameAssignment?, mtuSize: UInt, maxFrameSize: UInt, Reserved: Boolean): Unit = memScoped {
        val q0 = assignedClientIPv4list?.let { query(it.ptr, guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)) }
        val q1 = assignedClientIPv6list?.let { query(it.ptr, guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)) }
        checkHresult(abiIVpnChannel2_7(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), q0, q1, vpnInterfaceId?.ptr, assignedRoutes?.ptr, assignedDomainName?.ptr, mtuSize, maxFrameSize, (if (Reserved) 1 else 0).toUByte()))
        Unit
    }
    fun onActivityStateChange(handler: (windows.networking.vpn.VpnChannel?, windows.networking.vpn.VpnChannelActivityStateChangedArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), 8, 9, delegate2(guidOf(0x2cfcf1bau, 0xbffcu, 0x5746u, 0xb8682e45a46d2958uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.vpn.VpnChannel(it) }
            val p1 = lent(a1) { windows.networking.vpn.VpnChannelActivityStateChangedArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getVpnSendPacketBuffer(): windows.networking.vpn.VpnPacketBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannel2_10(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), out.ptr))
        out.value?.let { windows.networking.vpn.VpnPacketBuffer(it) }
    }
    fun getVpnReceivePacketBuffer(): windows.networking.vpn.VpnPacketBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannel2_11(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), out.ptr))
        out.value?.let { windows.networking.vpn.VpnPacketBuffer(it) }
    }
    suspend fun requestCustomPromptAsync(customPromptElement: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = customPromptElement?.let { query(it.ptr, guidOf(0x25eaf5ebu, 0x2f39u, 0x5b4du, 0xbb6ee652c7d00f6auL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnChannel2_12(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun requestCredentialsAsync(credType: Int, credOptions: UInt, certificate: windows.security.cryptography.certificates.Certificate?): windows.networking.vpn.VpnCredential? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnChannel2_13(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), credType, credOptions, certificate?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1c9c4504u, 0x4b75u, 0x57eau, 0x837d5338358bb762uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.vpn.VpnCredential(it) }
            }
        }
    }
    suspend fun requestCredentialsAsync(credType: Int, credOptions: UInt): windows.networking.vpn.VpnCredential? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnChannel2_14(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), credType, credOptions, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1c9c4504u, 0x4b75u, 0x57eau, 0x837d5338358bb762uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.vpn.VpnCredential(it) }
            }
        }
    }
    suspend fun requestCredentialsAsync(credType: Int): windows.networking.vpn.VpnCredential? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnChannel2_15(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), credType, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1c9c4504u, 0x4b75u, 0x57eau, 0x837d5338358bb762uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.vpn.VpnCredential(it) }
            }
        }
    }
    fun terminateConnection(message: String): Unit = memScoped {
        val h0 = hstringOf(message)
        checkHresult(abiIVpnChannel2_16(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), h0))
        Unit
    }
    fun startWithTrafficFilter(assignedClientIpv4List: Inspectable?, assignedClientIpv6List: Inspectable?, vpnInterfaceId: windows.networking.vpn.VpnInterfaceId?, assignedRoutes: windows.networking.vpn.VpnRouteAssignment?, assignedNamespace: windows.networking.vpn.VpnDomainNameAssignment?, mtuSize: UInt, maxFrameSize: UInt, reserved: Boolean, mainOuterTunnelTransport: Inspectable?, optionalOuterTunnelTransport: Inspectable?, assignedTrafficFilters: windows.networking.vpn.VpnTrafficFilterAssignment?): Unit = memScoped {
        val q0 = assignedClientIpv4List?.let { query(it.ptr, guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)) }
        val q1 = assignedClientIpv6List?.let { query(it.ptr, guidOf(0xf4706ab1u, 0x55a3u, 0x5270u, 0xafb2732988fe8227uL)) }
        checkHresult(abiIVpnChannel2_17(query(this@VpnChannel.ptr, guidOf(0x2255d165u, 0x993bu, 0x4629u, 0xad60f1c3f3537f50uL)), q0, q1, vpnInterfaceId?.ptr, assignedRoutes?.ptr, assignedNamespace?.ptr, mtuSize, maxFrameSize, (if (reserved) 1 else 0).toUByte(), mainOuterTunnelTransport?.ptr, optionalOuterTunnelTransport?.ptr, assignedTrafficFilters?.ptr))
        Unit
    }
    fun addAndAssociateTransport(transport: Inspectable?, context: Inspectable?): Unit = memScoped {
        checkHresult(abiIVpnChannel4_6(query(this@VpnChannel.ptr, guidOf(0xd7266edeu, 0x2937u, 0x419du, 0x9570486aebb81803uL)), transport?.ptr, context?.ptr))
        Unit
    }
    fun startWithTrafficFilter(assignedClientIpv4Addresses: Inspectable?, assignedClientIpv6Addresses: Inspectable?, vpninterfaceId: windows.networking.vpn.VpnInterfaceId?, assignedRoutes: windows.networking.vpn.VpnRouteAssignment?, assignedNamespace: windows.networking.vpn.VpnDomainNameAssignment?, mtuSize: UInt, maxFrameSize: UInt, reserved: Boolean, transports: Inspectable?, assignedTrafficFilters: windows.networking.vpn.VpnTrafficFilterAssignment?): Unit = memScoped {
        val q0 = assignedClientIpv4Addresses?.let { query(it.ptr, guidOf(0x9e5f3ed0u, 0xcf1cu, 0x5d38u, 0x832cacea6164bf5cuL)) }
        val q1 = assignedClientIpv6Addresses?.let { query(it.ptr, guidOf(0x9e5f3ed0u, 0xcf1cu, 0x5d38u, 0x832cacea6164bf5cuL)) }
        val q8 = transports?.let { query(it.ptr, guidOf(0x92b849bu, 0x60b1u, 0x52beu, 0xa44a6fe8e933cbe4uL)) }
        checkHresult(abiIVpnChannel4_7(query(this@VpnChannel.ptr, guidOf(0xd7266edeu, 0x2937u, 0x419du, 0x9570486aebb81803uL)), q0, q1, vpninterfaceId?.ptr, assignedRoutes?.ptr, assignedNamespace?.ptr, mtuSize, maxFrameSize, (if (reserved) 1 else 0).toUByte(), q8, assignedTrafficFilters?.ptr))
        Unit
    }
    fun replaceAndAssociateTransport(transport: Inspectable?, context: Inspectable?): Unit = memScoped {
        checkHresult(abiIVpnChannel4_8(query(this@VpnChannel.ptr, guidOf(0xd7266edeu, 0x2937u, 0x419du, 0x9570486aebb81803uL)), transport?.ptr, context?.ptr))
        Unit
    }
    fun startReconnectingTransport(transport: Inspectable?, context: Inspectable?): Unit = memScoped {
        checkHresult(abiIVpnChannel4_9(query(this@VpnChannel.ptr, guidOf(0xd7266edeu, 0x2937u, 0x419du, 0x9570486aebb81803uL)), transport?.ptr, context?.ptr))
        Unit
    }
    fun getSlotTypeForTransportContext(context: Inspectable?): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnChannel4_10(query(this@VpnChannel.ptr, guidOf(0xd7266edeu, 0x2937u, 0x419du, 0x9570486aebb81803uL)), context?.ptr, out.ptr))
        out.value
    }
    val currentRequestTransportContext: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannel4_11(query(this@VpnChannel.ptr, guidOf(0xd7266edeu, 0x2937u, 0x419du, 0x9570486aebb81803uL)), out.ptr))
        out.value?.let { Inspectable(it) }
    }
    fun appendVpnReceivePacketBuffer(decapsulatedPacketBuffer: windows.networking.vpn.VpnPacketBuffer?): Unit = memScoped {
        checkHresult(abiIVpnChannel5_6(query(this@VpnChannel.ptr, guidOf(0xde7a0992u, 0x8384u, 0x4fbcu, 0x882c1fd23124cd3buL)), decapsulatedPacketBuffer?.ptr))
        Unit
    }
    fun appendVpnSendPacketBuffer(encapsulatedPacketBuffer: windows.networking.vpn.VpnPacketBuffer?): Unit = memScoped {
        checkHresult(abiIVpnChannel5_7(query(this@VpnChannel.ptr, guidOf(0xde7a0992u, 0x8384u, 0x4fbcu, 0x882c1fd23124cd3buL)), encapsulatedPacketBuffer?.ptr))
        Unit
    }
    fun flushVpnReceivePacketBuffers(): Unit = memScoped {
        checkHresult(abiIVpnChannel5_8(query(this@VpnChannel.ptr, guidOf(0xde7a0992u, 0x8384u, 0x4fbcu, 0x882c1fd23124cd3buL))))
        Unit
    }
    fun flushVpnSendPacketBuffers(): Unit = memScoped {
        checkHresult(abiIVpnChannel5_9(query(this@VpnChannel.ptr, guidOf(0xde7a0992u, 0x8384u, 0x4fbcu, 0x882c1fd23124cd3buL))))
        Unit
    }
    fun activateForeground(packageRelativeAppId: String, sharedContext: windows.foundation.collections.ValueSet?): windows.foundation.collections.ValueSet? = memScoped {
        val h0 = hstringOf(packageRelativeAppId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannel6_6(query(this@VpnChannel.ptr, guidOf(0x55843696u, 0xbd63u, 0x49c5u, 0xabca5da77885551auL)), h0, sharedContext?.ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ac78d07u, 0xd1a8u, 0x4303u, 0xa091c8d2e0915bc3uL)
        fun processEventAsync(thirdPartyPlugIn: Inspectable?, event: Inspectable?): Unit = memScoped {
            checkHresult(abiIVpnChannelStatics_6(factory("Windows.Networking.Vpn.VpnChannel", guidOf(0x88eb062du, 0xe818u, 0x4ffdu, 0x98a6363e3736c95duL)), thirdPartyPlugIn?.ptr, event?.ptr))
            Unit
        }
    
    }
}

private fun abiIVpnChannelActivityEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnChannelActivityEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnChannelActivityEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa36c88f2u, 0xafdcu, 0x4775u, 0x855dd4ac0a35fc55uL)
    }
}

object VpnChannelActivityEventType {
    const val Idle: Int = 0
    const val Active: Int = 1
}

private fun abiIVpnChannelActivityStateChangedArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnChannelActivityStateChangedArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val activityState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnChannelActivityStateChangedArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3d750565u, 0xfdc0u, 0x4bbeu, 0xa23b45fffc6d97a1uL)
    }
}

private fun abiIVpnChannelConfiguration_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannelConfiguration_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnChannelConfiguration_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Uri: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)

class IVectorView_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)
    }
}

private fun abiIVpnChannelConfiguration2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnChannelConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {
    val serverServiceName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannelConfiguration_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serverHostNameList: windows.networking.vpn.IVectorView_HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannelConfiguration_7(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_HostName(it) }
    }
    val customField: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannelConfiguration_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val serverUris: windows.networking.vpn.IVectorView_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnChannelConfiguration2_6(query(this@VpnChannelConfiguration.ptr, guidOf(0xf30b574cu, 0x7824u, 0x471cu, 0xa11863dbc93ae4c7uL)), out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2ddca2u, 0x2012u, 0x4fe4u, 0xb1798c652c6d107euL)
    }
}

object VpnChannelRequestCredentialsOptions {
    const val None: Int = 0
    const val Retrying: Int = 1
    const val UseForSingleSignIn: Int = 2
}

class VpnCredential(ptr: COpaquePointer) : Inspectable(ptr) {
    val passkeyCredential: windows.security.credentials.PasswordCredential? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCredential_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
    val certificateCredential: windows.security.cryptography.certificates.Certificate? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCredential_7(ptr, out.ptr))
        out.value?.let { windows.security.cryptography.certificates.Certificate(it) }
    }
    val additionalPin: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCredential_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val oldPasswordCredential: windows.security.credentials.PasswordCredential? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCredential_9(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb7e78af3u, 0xa46du, 0x404bu, 0x87291832522853acuL)
    }
}

object VpnCredentialType {
    const val UsernamePassword: Int = 0
    const val UsernameOtpPin: Int = 1
    const val UsernamePasswordAndPin: Int = 2
    const val UsernamePasswordChange: Int = 3
    const val SmartCard: Int = 4
    const val ProtectedCertificate: Int = 5
    const val UnProtectedCertificate: Int = 6
}

private fun abiIVpnCustomCheckBox_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomCheckBox_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnCustomCheckBox_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnCustomCheckBox(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnCustomCheckBox"))
    var initialCheckState: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomCheckBox_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomCheckBox_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    val checked: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomCheckBox_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPrompt_7(query(this@VpnCustomCheckBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPrompt_6(query(this@VpnCustomCheckBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_9(query(this@VpnCustomCheckBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_8(query(this@VpnCustomCheckBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), (if (value) 1 else 0).toUByte()))
        }
    var bordered: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_11(query(this@VpnCustomCheckBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_10(query(this@VpnCustomCheckBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x43878753u, 0x3c5u, 0x4e61u, 0x93d7a957714c4282uL)
    }
}

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVpnCustomComboBox_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomComboBox_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomComboBox_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnCustomComboBox(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnCustomComboBox"))
    var optionsText: windows.networking.vpn.IVectorView_String?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomComboBox_7(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_String(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)) }
            checkHresult(abiIVpnCustomComboBox_6(ptr, q0))
        }
    val selected: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVpnCustomComboBox_8(ptr, out.ptr))
        out.value
    }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPrompt_7(query(this@VpnCustomComboBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPrompt_6(query(this@VpnCustomComboBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_9(query(this@VpnCustomComboBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_8(query(this@VpnCustomComboBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), (if (value) 1 else 0).toUByte()))
        }
    var bordered: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_11(query(this@VpnCustomComboBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_10(query(this@VpnCustomComboBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a24158eu, 0xdba1u, 0x4c6fu, 0x8270dcf3c9761c4cuL)
    }
}

private fun abiIVpnCustomEditBox_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomEditBox_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomEditBox_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomEditBox_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnCustomEditBox_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnCustomEditBox(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnCustomEditBox"))
    var defaultText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomEditBox_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomEditBox_6(ptr, h0))
        }
    var noEcho: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomEditBox_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomEditBox_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomEditBox_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPrompt_7(query(this@VpnCustomEditBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPrompt_6(query(this@VpnCustomEditBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_9(query(this@VpnCustomEditBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_8(query(this@VpnCustomEditBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), (if (value) 1 else 0).toUByte()))
        }
    var bordered: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_11(query(this@VpnCustomEditBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_10(query(this@VpnCustomEditBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3002d9a0u, 0xcfbfu, 0x4c0bu, 0x8f3c66f503c20b39uL)
    }
}

class VpnCustomErrorBox(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnCustomErrorBox"))
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPrompt_7(query(this@VpnCustomErrorBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPrompt_6(query(this@VpnCustomErrorBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_9(query(this@VpnCustomErrorBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_8(query(this@VpnCustomErrorBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), (if (value) 1 else 0).toUByte()))
        }
    var bordered: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_11(query(this@VpnCustomErrorBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_10(query(this@VpnCustomErrorBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ec4efb2u, 0xc942u, 0x42afu, 0xb223588b48328721uL)
    }
}

private fun abiIVpnCustomPromptBooleanInput_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPromptBooleanInput_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnCustomPromptBooleanInput_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnCustomPromptBooleanInput(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnCustomPromptBooleanInput"))
    var initialValue: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptBooleanInput_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptBooleanInput_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    val value: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptBooleanInput_8(ptr, out.ptr))
        out.value.toInt() != 0
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPromptElement_7(query(this@VpnCustomPromptBooleanInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPromptElement_6(query(this@VpnCustomPromptBooleanInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptElement_9(query(this@VpnCustomPromptBooleanInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptElement_8(query(this@VpnCustomPromptBooleanInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), (if (value) 1 else 0).toUByte()))
        }
    var emphasized: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptElement_11(query(this@VpnCustomPromptBooleanInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptElement_10(query(this@VpnCustomPromptBooleanInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4c9a69eu, 0xff47u, 0x4527u, 0x9f27a49292019979uL)
    }
}

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_16522(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16523(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.vpn.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16526(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_16527(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_16528(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16529(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_16530(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16531(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16532(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiIVpnCustomPromptOptionSelector_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPromptOptionSelector_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnCustomPromptOptionSelector(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnCustomPromptOptionSelector"))
    val options: windows.networking.vpn.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPromptOptionSelector_6(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_String(it) }
    }
    val selectedIndex: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVpnCustomPromptOptionSelector_7(ptr, out.ptr))
        out.value
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPromptElement_7(query(this@VpnCustomPromptOptionSelector.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPromptElement_6(query(this@VpnCustomPromptOptionSelector.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptElement_9(query(this@VpnCustomPromptOptionSelector.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptElement_8(query(this@VpnCustomPromptOptionSelector.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), (if (value) 1 else 0).toUByte()))
        }
    var emphasized: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptElement_11(query(this@VpnCustomPromptOptionSelector.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptElement_10(query(this@VpnCustomPromptOptionSelector.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3b8f34d9u, 0x8ec1u, 0x4e95u, 0x9a4e7ba64d38f330uL)
    }
}

private fun abiIVpnCustomPromptText_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPromptText_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnCustomPromptText(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnCustomPromptText"))
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPromptText_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPromptText_6(ptr, h0))
        }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPromptElement_7(query(this@VpnCustomPromptText.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPromptElement_6(query(this@VpnCustomPromptText.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptElement_9(query(this@VpnCustomPromptText.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptElement_8(query(this@VpnCustomPromptText.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), (if (value) 1 else 0).toUByte()))
        }
    var emphasized: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptElement_11(query(this@VpnCustomPromptText.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptElement_10(query(this@VpnCustomPromptText.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3bc8bdeeu, 0x3a42u, 0x49a3u, 0xabdd07b2edea752duL)
    }
}

private fun abiIVpnCustomPromptTextInput_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPromptTextInput_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPromptTextInput_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomPromptTextInput_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnCustomPromptTextInput_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnCustomPromptTextInput(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnCustomPromptTextInput"))
    var placeholderText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPromptTextInput_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPromptTextInput_6(ptr, h0))
        }
    var isTextHidden: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptTextInput_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptTextInput_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    val text: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPromptTextInput_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPromptElement_7(query(this@VpnCustomPromptTextInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPromptElement_6(query(this@VpnCustomPromptTextInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptElement_9(query(this@VpnCustomPromptTextInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptElement_8(query(this@VpnCustomPromptTextInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), (if (value) 1 else 0).toUByte()))
        }
    var emphasized: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPromptElement_11(query(this@VpnCustomPromptTextInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPromptElement_10(query(this@VpnCustomPromptTextInput.ptr, guidOf(0x73bd5638u, 0x6f04u, 0x404du, 0x93dd50a44924a38buL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc9da9c75u, 0x913cu, 0x47d5u, 0x88ba48fc48930235uL)
    }
}

private fun abiIVpnCustomTextBox_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnCustomTextBox_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnCustomTextBox(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnCustomTextBox"))
    var displayText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomTextBox_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomTextBox_6(ptr, h0))
        }
    var label: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnCustomPrompt_7(query(this@VpnCustomTextBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnCustomPrompt_6(query(this@VpnCustomTextBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), h0))
        }
    var compulsory: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_9(query(this@VpnCustomTextBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_8(query(this@VpnCustomTextBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), (if (value) 1 else 0).toUByte()))
        }
    var bordered: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnCustomPrompt_11(query(this@VpnCustomTextBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnCustomPrompt_10(query(this@VpnCustomTextBox.ptr, guidOf(0x9b2ebe7bu, 0x87d5u, 0x433cu, 0xb4f6eee6aa68a244uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdaa4c3cau, 0x8f23u, 0x4d36u, 0x91f176d937827942uL)
    }
}

object VpnDataPathType {
    const val Send: Int = 0
    const val Receive: Int = 1
}

private fun abiIVpnDomainNameAssignment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnDomainNameAssignment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnDomainNameAssignment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnDomainNameAssignment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnDomainNameAssignment"))
    val domainNameList: windows.networking.vpn.IVector_VpnDomainNameInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnDomainNameAssignment_6(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnDomainNameInfo(it) }
    }
    var proxyAutoConfigurationUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnDomainNameAssignment_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVpnDomainNameAssignment_7(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4135b141u, 0xccdbu, 0x49b5u, 0x9401039a8ae767e9uL)
    }
}

private fun abiIVpnDomainNameInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnDomainNameInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnDomainNameInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnDomainNameInfo_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVpnDomainNameInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnDomainNameInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_Uri: CValue<GUID> get() = guidOf(0xd82bd8du, 0xfe62u, 0x5d67u, 0xa7b97886dd75bc4euL)

class IVector_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_16522(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16523(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.vpn.IVectorView_Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16526(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_Uri(it) }
    }
    operator fun set(index: UInt, value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_10_16527(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_11_16528(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16529(ptr, index))
        Unit
    }
    fun append(value0: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIVector_1_13_16530(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16531(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16532(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd82bd8du, 0xfe62u, 0x5d67u, 0xa7b97886dd75bc4euL)
    }
}

private fun abiIVpnDomainNameInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnDomainNameInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String, nameType: Int, dnsServerList: Inspectable?, proxyServerList: Inspectable?) : this(newVpnDomainNameInfo0(name, nameType, dnsServerList, proxyServerList))
    var domainName: windows.networking.HostName?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnDomainNameInfo_7(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVpnDomainNameInfo_6(ptr, value?.ptr))
        }
    var domainNameType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnDomainNameInfo_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnDomainNameInfo_8(ptr, value))
        }
    val dnsServers: windows.networking.vpn.IVector_HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnDomainNameInfo_10(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_HostName(it) }
    }
    val webProxyServers: windows.networking.vpn.IVector_HostName? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnDomainNameInfo_11(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_HostName(it) }
    }
    val webProxyUris: windows.networking.vpn.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnDomainNameInfo2_6(query(this@VpnDomainNameInfo.ptr, guidOf(0xab871151u, 0x6c53u, 0x4828u, 0x9883d886de104407uL)), out.ptr))
        out.value?.let { windows.networking.vpn.IVector_Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad2eb82fu, 0xea8eu, 0x4f7au, 0x843e1a87e32e1b9auL)
    }
}

private fun newVpnDomainNameInfo0(name: String, nameType: Int, dnsServerList: Inspectable?, proxyServerList: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val q2 = dnsServerList?.let { query(it.ptr, guidOf(0x9e5f3ed0u, 0xcf1cu, 0x5d38u, 0x832cacea6164bf5cuL)) }
    val q3 = proxyServerList?.let { query(it.ptr, guidOf(0x9e5f3ed0u, 0xcf1cu, 0x5d38u, 0x832cacea6164bf5cuL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVpnDomainNameInfoFactory_6(factory("Windows.Networking.Vpn.VpnDomainNameInfo", guidOf(0x2507bb75u, 0x28fu, 0x4688u, 0x8d3ac4531df37da8uL)), h0, nameType, q2, q3, out.ptr))
    out.value!!
}

object VpnDomainNameType {
    const val Suffix: Int = 0
    const val FullyQualified: Int = 1
    const val Reserved: Int = 65535
}

private fun abiIVpnForegroundActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnForegroundActivatedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnForegroundActivatedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_6_16634(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_7_16635(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgs_8_16636(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIActivatedEventArgsWithUser_6_16637(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnForegroundActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val profileName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnForegroundActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val sharedContext: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnForegroundActivatedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val activationOperation: windows.networking.vpn.VpnForegroundActivationOperation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnForegroundActivatedEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.VpnForegroundActivationOperation(it) }
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_6_16634(query(this@VpnForegroundActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val previousExecutionState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIActivatedEventArgs_7_16635(query(this@VpnForegroundActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value
    }
    val splashScreen: windows.applicationmodel.activation.SplashScreen? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgs_8_16636(query(this@VpnForegroundActivatedEventArgs.ptr, guidOf(0xcf651713u, 0xcd08u, 0x4fd8u, 0xb697a281b6544e2euL)), out.ptr))
        out.value?.let { windows.applicationmodel.activation.SplashScreen(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIActivatedEventArgsWithUser_6_16637(query(this@VpnForegroundActivatedEventArgs.ptr, guidOf(0x1cf09b9eu, 0x9962u, 0x4936u, 0x80ffafc8e8ae5c8cuL)), out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x85b465b0u, 0xcadbu, 0x4d70u, 0xac92543a24dc9ebcuL)
    }
}

private fun abiIVpnForegroundActivationOperation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnForegroundActivationOperation(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(result: windows.foundation.collections.ValueSet?): Unit = memScoped {
        checkHresult(abiIVpnForegroundActivationOperation_6(ptr, result?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e010d57u, 0xf17au, 0x4bd5u, 0x9b6df984f1297d3cuL)
    }
}

object VpnIPProtocol {
    const val None: Int = 0
    const val Tcp: Int = 6
    const val Udp: Int = 17
    const val Icmp: Int = 1
    const val Ipv6Icmp: Int = 58
    const val Igmp: Int = 2
    const val Pgm: Int = 113
}

class VpnInterfaceId(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e2ddca2u, 0x1712u, 0x4ce4u, 0xb1798c652c6d1011uL)
    }
}

val IID_IAsyncOperation_VpnManagementErrorStatus: CValue<GUID> get() = guidOf(0xe99b86dcu, 0x6b65u, 0x5f23u, 0x941990b55852f283uL)

private fun abiIVpnManagementAgent_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVpnManagementAgent_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVpnManagementAgent_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVpnManagementAgent_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_IVpnProfile: CValue<GUID> get() = guidOf(0x69d957beu, 0x45eu, 0x538fu, 0x98f61aa65cee244auL)

private fun abiIVpnManagementAgent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_IVpnProfile(ptr: COpaquePointer) : ComVector<windows.networking.vpn.IVpnProfile?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.IVpnProfile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.IVpnProfile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1dc8f7du, 0xca33u, 0x53fdu, 0x9d4c40c51b5873ecuL)
    }
}

private fun abiIVpnManagementAgent_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVpnManagementAgent_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVpnManagementAgent_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVpnManagementAgent_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class VpnManagementAgent(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnManagementAgent"))
    suspend fun addProfileFromXmlAsync(xml: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(xml)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnManagementAgent_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x31229f8cu, 0x709du, 0x5017u, 0x862957ef1289e616uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun addProfileFromObjectAsync(profile: Inspectable?): Int {
        val operation = memScoped {
            val q0 = profile?.let { query(it.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnManagementAgent_7(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x31229f8cu, 0x709du, 0x5017u, 0x862957ef1289e616uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun updateProfileFromXmlAsync(xml: String): Int {
        val operation = memScoped {
            val h0 = hstringOf(xml)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnManagementAgent_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x31229f8cu, 0x709du, 0x5017u, 0x862957ef1289e616uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun updateProfileFromObjectAsync(profile: Inspectable?): Int {
        val operation = memScoped {
            val q0 = profile?.let { query(it.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnManagementAgent_9(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x31229f8cu, 0x709du, 0x5017u, 0x862957ef1289e616uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun getProfilesAsync(): windows.networking.vpn.IVectorView_IVpnProfile? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnManagementAgent_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xdac6dd72u, 0xa5d1u, 0x56d4u, 0xafc4989f84dcb2b3uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.vpn.IVectorView_IVpnProfile(it) }
            }
        }
    }
    suspend fun deleteProfileAsync(profile: Inspectable?): Int {
        val operation = memScoped {
            val q0 = profile?.let { query(it.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnManagementAgent_11(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x31229f8cu, 0x709du, 0x5017u, 0x862957ef1289e616uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun connectProfileAsync(profile: Inspectable?): Int {
        val operation = memScoped {
            val q0 = profile?.let { query(it.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnManagementAgent_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x31229f8cu, 0x709du, 0x5017u, 0x862957ef1289e616uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun connectProfileWithPasswordCredentialAsync(profile: Inspectable?, passwordCredential: windows.security.credentials.PasswordCredential?): Int {
        val operation = memScoped {
            val q0 = profile?.let { query(it.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnManagementAgent_13(ptr, q0, passwordCredential?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x31229f8cu, 0x709du, 0x5017u, 0x862957ef1289e616uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    suspend fun disconnectProfileAsync(profile: Inspectable?): Int {
        val operation = memScoped {
            val q0 = profile?.let { query(it.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVpnManagementAgent_14(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x31229f8cu, 0x709du, 0x5017u, 0x862957ef1289e616uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x193696cdu, 0xa5c4u, 0x4abeu, 0x852b785be4cb3e34uL)
    }
}

object VpnManagementConnectionStatus {
    const val Disconnected: Int = 0
    const val Disconnecting: Int = 1
    const val Connected: Int = 2
    const val Connecting: Int = 3
}

object VpnManagementErrorStatus {
    const val Ok: Int = 0
    const val Other: Int = 1
    const val InvalidXmlSyntax: Int = 2
    const val ProfileNameTooLong: Int = 3
    const val ProfileInvalidAppId: Int = 4
    const val AccessDenied: Int = 5
    const val CannotFindProfile: Int = 6
    const val AlreadyDisconnecting: Int = 7
    const val AlreadyConnected: Int = 8
    const val GeneralAuthenticationFailure: Int = 9
    const val EapFailure: Int = 10
    const val SmartCardFailure: Int = 11
    const val CertificateFailure: Int = 12
    const val ServerConfiguration: Int = 13
    const val NoConnection: Int = 14
    const val ServerConnection: Int = 15
    const val UserNamePassword: Int = 16
    const val DnsNotResolvable: Int = 17
    const val InvalidIP: Int = 18
}

val IID_IVector_VpnNamespaceInfo: CValue<GUID> get() = guidOf(0x56bddf2u, 0x135du, 0x542eu, 0xa32236aa4ca0e60duL)

val IID_IVectorView_VpnNamespaceInfo: CValue<GUID> get() = guidOf(0xc6ed05a9u, 0x4dc7u, 0x507du, 0x9c927c78c2ef4786uL)

class IVectorView_VpnNamespaceInfo(ptr: COpaquePointer) : ComVector<windows.networking.vpn.VpnNamespaceInfo?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.VpnNamespaceInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_16524(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.VpnNamespaceInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_16525(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc6ed05a9u, 0x4dc7u, 0x507du, 0x9c927c78c2ef4786uL)
    }
}

class IVector_VpnNamespaceInfo(ptr: COpaquePointer) : ComVector<windows.networking.vpn.VpnNamespaceInfo?>(ptr) {
    override operator fun get(index: UInt): windows.networking.vpn.VpnNamespaceInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_16522(ptr, index, out.ptr))
        out.value?.let { windows.networking.vpn.VpnNamespaceInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_16523(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.networking.vpn.IVectorView_VpnNamespaceInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_16526(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVectorView_VpnNamespaceInfo(it) }
    }
    operator fun set(index: UInt, value0: windows.networking.vpn.VpnNamespaceInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_10_16527(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.networking.vpn.VpnNamespaceInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_11_16528(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_16529(ptr, index))
        Unit
    }
    fun append(value0: windows.networking.vpn.VpnNamespaceInfo?): Unit = memScoped {
        checkHresult(abiIVector_1_13_16530(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_16531(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_16532(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56bddf2u, 0x135du, 0x542eu, 0xa32236aa4ca0e60duL)
    }
}

private fun abiIVpnNamespaceAssignment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNamespaceAssignment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNamespaceAssignment_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNamespaceAssignment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnNamespaceAssignment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnNamespaceAssignment"))
    var namespaceList: windows.networking.vpn.IVector_VpnNamespaceInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnNamespaceAssignment_7(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnNamespaceInfo(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x56bddf2u, 0x135du, 0x542eu, 0xa32236aa4ca0e60duL)) }
            checkHresult(abiIVpnNamespaceAssignment_6(ptr, q0))
        }
    var proxyAutoConfigUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnNamespaceAssignment_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVpnNamespaceAssignment_8(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd7f7db18u, 0x307du, 0x4c0eu, 0xbd628fa270bbadd6uL)
    }
}

private fun abiIVpnNamespaceInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNamespaceInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNamespaceInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNamespaceInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNamespaceInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNamespaceInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnNamespaceInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String, dnsServerList: Inspectable?, proxyServerList: Inspectable?) : this(newVpnNamespaceInfo0(name, dnsServerList, proxyServerList))
    var namespace: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnNamespaceInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnNamespaceInfo_6(ptr, h0))
        }
    var dnsServers: windows.networking.vpn.IVector_HostName?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnNamespaceInfo_9(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_HostName(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x90c71c29u, 0xa9b5u, 0x5267u, 0xa5ad8b756736317cuL)) }
            checkHresult(abiIVpnNamespaceInfo_8(ptr, q0))
        }
    var webProxyServers: windows.networking.vpn.IVector_HostName?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnNamespaceInfo_11(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_HostName(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x90c71c29u, 0xa9b5u, 0x5267u, 0xa5ad8b756736317cuL)) }
            checkHresult(abiIVpnNamespaceInfo_10(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x30edfb43u, 0x444fu, 0x44c5u, 0x8167a35a91f1af94uL)
    }
}

private fun newVpnNamespaceInfo0(name: String, dnsServerList: Inspectable?, proxyServerList: Inspectable?): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val q1 = dnsServerList?.let { query(it.ptr, guidOf(0x90c71c29u, 0xa9b5u, 0x5267u, 0xa5ad8b756736317cuL)) }
    val q2 = proxyServerList?.let { query(it.ptr, guidOf(0x90c71c29u, 0xa9b5u, 0x5267u, 0xa5ad8b756736317cuL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVpnNamespaceInfoFactory_6(factory("Windows.Networking.Vpn.VpnNamespaceInfo", guidOf(0xcb3e951au, 0xb0ceu, 0x442bu, 0xacbb5f99b202c31cuL)), h0, q1, q2, out.ptr))
    out.value!!
}

private fun abiIVpnNativeProfile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNativeProfile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNativeProfile_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVpnNativeProfile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNativeProfile_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVpnNativeProfile_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNativeProfile_12(self: COpaquePointer?, a0: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVpnNativeProfile_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNativeProfile_14(self: COpaquePointer?, a0: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVpnNativeProfile_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNativeProfile_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNativeProfile2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnNativeProfile2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnNativeProfile2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnNativeProfile(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnNativeProfile"))
    val servers: windows.networking.vpn.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnNativeProfile_6(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_String(it) }
    }
    var routingPolicyType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnNativeProfile_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnNativeProfile_8(ptr, value))
        }
    var nativeProtocolType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnNativeProfile_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnNativeProfile_10(ptr, value))
        }
    var userAuthenticationMethod: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnNativeProfile_11(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnNativeProfile_12(ptr, value))
        }
    var tunnelAuthenticationMethod: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnNativeProfile_13(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnNativeProfile_14(ptr, value))
        }
    var eapConfiguration: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnNativeProfile_15(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnNativeProfile_16(ptr, h0))
        }
    var profileName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_6(query(this@VpnNativeProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnProfile_7(query(this@VpnNativeProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), h0))
        }
    val appTriggers: windows.networking.vpn.IVector_VpnAppId? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_8(query(this@VpnNativeProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnAppId(it) }
    }
    val routes: windows.networking.vpn.IVector_VpnRoute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_9(query(this@VpnNativeProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnRoute(it) }
    }
    val domainNameInfoList: windows.networking.vpn.IVector_VpnDomainNameInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_10(query(this@VpnNativeProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnDomainNameInfo(it) }
    }
    val trafficFilters: windows.networking.vpn.IVector_VpnTrafficFilter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_11(query(this@VpnNativeProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnTrafficFilter(it) }
    }
    var rememberCredentials: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnProfile_12(query(this@VpnNativeProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnProfile_13(query(this@VpnNativeProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), (if (value) 1 else 0).toUByte()))
        }
    var alwaysOn: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnProfile_14(query(this@VpnNativeProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnProfile_15(query(this@VpnNativeProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), (if (value) 1 else 0).toUByte()))
        }
    var requireVpnClientAppUI: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnNativeProfile2_6(query(this@VpnNativeProfile.ptr, guidOf(0xfec2467u, 0xcdb5u, 0x4ac7u, 0xb5a30afb5ec47682uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnNativeProfile2_7(query(this@VpnNativeProfile.ptr, guidOf(0xfec2467u, 0xcdb5u, 0x4ac7u, 0xb5a30afb5ec47682uL)), (if (value) 1 else 0).toUByte()))
        }
    val connectionStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnNativeProfile2_8(query(this@VpnNativeProfile.ptr, guidOf(0xfec2467u, 0xcdb5u, 0x4ac7u, 0xb5a30afb5ec47682uL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4aee29eu, 0x6417u, 0x4333u, 0x9842f0a66db69802uL)
    }
}

object VpnNativeProtocolType {
    const val Pptp: Int = 0
    const val L2tp: Int = 1
    const val IpsecIkev2: Int = 2
}

private fun abiIVpnPacketBuffer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPacketBuffer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPacketBuffer_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVpnPacketBuffer_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPacketBuffer_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnPacketBuffer2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPacketBuffer3_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPacketBuffer3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnPacketBuffer(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(parentBuffer: windows.networking.vpn.VpnPacketBuffer?, offset: UInt, length: UInt) : this(newVpnPacketBuffer0(parentBuffer, offset, length))
    val buffer: windows.storage.streams.Buffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPacketBuffer_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.Buffer(it) }
    }
    var status: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnPacketBuffer_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnPacketBuffer_7(ptr, value))
        }
    var transportAffinity: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVpnPacketBuffer_10(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnPacketBuffer_9(ptr, value))
        }
    val appId: windows.networking.vpn.VpnAppId? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPacketBuffer2_6(query(this@VpnPacketBuffer.ptr, guidOf(0x665e91f0u, 0x8805u, 0x4bf5u, 0xa6192e84882e6b4fuL)), out.ptr))
        out.value?.let { windows.networking.vpn.VpnAppId(it) }
    }
    var transportContext: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPacketBuffer3_7(query(this@VpnPacketBuffer.ptr, guidOf(0xe256072fu, 0x107bu, 0x4c40u, 0xb1275bc53e0ad960uL)), out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVpnPacketBuffer3_6(query(this@VpnPacketBuffer.ptr, guidOf(0xe256072fu, 0x107bu, 0x4c40u, 0xb1275bc53e0ad960uL)), value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2f891fcu, 0x4d5cu, 0x4a63u, 0xb70d4e307eacce55uL)
    }
}

private fun newVpnPacketBuffer0(parentBuffer: windows.networking.vpn.VpnPacketBuffer?, offset: UInt, length: UInt): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVpnPacketBufferFactory_6(factory("Windows.Networking.Vpn.VpnPacketBuffer", guidOf(0x9e2ddca2u, 0x1712u, 0x4ce4u, 0xb1798c652c6d9999uL)), parentBuffer?.ptr, offset, length, out.ptr))
    out.value!!
}

private fun abiIVpnPacketBufferList_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPacketBufferList_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPacketBufferList_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPacketBufferList_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPacketBufferList_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVpnPacketBufferList_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPacketBufferList_11(self: COpaquePointer?, a0: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVpnPacketBufferList_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_VpnPacketBuffer: CValue<GUID> get() = guidOf(0x4c88ba5u, 0x5e9u, 0x53b2u, 0x8524df458d2a9179uL)

class IIterator_VpnPacketBuffer(ptr: COpaquePointer) : ComIterator<windows.networking.vpn.VpnPacketBuffer?>(ptr) {
    override val current: windows.networking.vpn.VpnPacketBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_16517(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.VpnPacketBuffer(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_16518(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_16519(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c88ba5u, 0x5e9u, 0x53b2u, 0x8524df458d2a9179uL)
    }
}

class VpnPacketBufferList(ptr: COpaquePointer) : ComIterable<windows.networking.vpn.VpnPacketBuffer?>(ptr) {
    fun append(nextVpnPacketBuffer: windows.networking.vpn.VpnPacketBuffer?): Unit = memScoped {
        checkHresult(abiIVpnPacketBufferList_6(ptr, nextVpnPacketBuffer?.ptr))
        Unit
    }
    fun addAtBegin(nextVpnPacketBuffer: windows.networking.vpn.VpnPacketBuffer?): Unit = memScoped {
        checkHresult(abiIVpnPacketBufferList_7(ptr, nextVpnPacketBuffer?.ptr))
        Unit
    }
    fun removeAtEnd(): windows.networking.vpn.VpnPacketBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPacketBufferList_8(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.VpnPacketBuffer(it) }
    }
    fun removeAtBegin(): windows.networking.vpn.VpnPacketBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPacketBufferList_9(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.VpnPacketBuffer(it) }
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVpnPacketBufferList_10(ptr))
        Unit
    }
    var status: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnPacketBufferList_12(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnPacketBufferList_11(ptr, value))
        }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVpnPacketBufferList_13(ptr, out.ptr))
        out.value
    }
    override fun first(): windows.networking.vpn.IIterator_VpnPacketBuffer? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_16520(query(this@VpnPacketBufferList.ptr, guidOf(0xfa954f6eu, 0x30d7u, 0x50e0u, 0x9d43dadb6c53e196uL)), out.ptr))
        out.value?.let { windows.networking.vpn.IIterator_VpnPacketBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc2f891fcu, 0x4d5cu, 0x4a63u, 0xb70d4e307eacce77uL)
    }
}

object VpnPacketBufferStatus {
    const val Ok: Int = 0
    const val InvalidBufferSize: Int = 1
}

private fun abiIVpnPickedCredential_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPickedCredential_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPickedCredential_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnPickedCredential(ptr: COpaquePointer) : Inspectable(ptr) {
    val passkeyCredential: windows.security.credentials.PasswordCredential? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPickedCredential_6(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }
    val additionalPin: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPickedCredential_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val oldPasswordCredential: windows.security.credentials.PasswordCredential? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPickedCredential_8(ptr, out.ptr))
        out.value?.let { windows.security.credentials.PasswordCredential(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a793ac7u, 0x8854u, 0x4e52u, 0xad9724dd9a842bceuL)
    }
}

private fun abiIVpnPlugInProfile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPlugInProfile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPlugInProfile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPlugInProfile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPlugInProfile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPlugInProfile2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnPlugInProfile2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnPlugInProfile2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnPlugInProfile(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnPlugInProfile"))
    val serverUris: windows.networking.vpn.IVector_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPlugInProfile_6(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_Uri(it) }
    }
    var customConfiguration: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPlugInProfile_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnPlugInProfile_8(ptr, h0))
        }
    var vpnPluginPackageFamilyName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnPlugInProfile_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnPlugInProfile_10(ptr, h0))
        }
    var profileName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_6(query(this@VpnPlugInProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVpnProfile_7(query(this@VpnPlugInProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), h0))
        }
    val appTriggers: windows.networking.vpn.IVector_VpnAppId? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_8(query(this@VpnPlugInProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnAppId(it) }
    }
    val routes: windows.networking.vpn.IVector_VpnRoute? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_9(query(this@VpnPlugInProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnRoute(it) }
    }
    val domainNameInfoList: windows.networking.vpn.IVector_VpnDomainNameInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_10(query(this@VpnPlugInProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnDomainNameInfo(it) }
    }
    val trafficFilters: windows.networking.vpn.IVector_VpnTrafficFilter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnProfile_11(query(this@VpnPlugInProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnTrafficFilter(it) }
    }
    var rememberCredentials: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnProfile_12(query(this@VpnPlugInProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnProfile_13(query(this@VpnPlugInProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), (if (value) 1 else 0).toUByte()))
        }
    var alwaysOn: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnProfile_14(query(this@VpnPlugInProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnProfile_15(query(this@VpnPlugInProfile.ptr, guidOf(0x7875b751u, 0xb0d7u, 0x43dbu, 0x8a93d3fe2479e56auL)), (if (value) 1 else 0).toUByte()))
        }
    var requireVpnClientAppUI: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnPlugInProfile2_6(query(this@VpnPlugInProfile.ptr, guidOf(0x611c4892u, 0xcf94u, 0x4ad6u, 0xba9900f4ff34565euL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnPlugInProfile2_7(query(this@VpnPlugInProfile.ptr, guidOf(0x611c4892u, 0xcf94u, 0x4ad6u, 0xba9900f4ff34565euL)), (if (value) 1 else 0).toUByte()))
        }
    val connectionStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnPlugInProfile2_8(query(this@VpnPlugInProfile.ptr, guidOf(0x611c4892u, 0xcf94u, 0x4ad6u, 0xba9900f4ff34565euL)), out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xedf0da4u, 0x4f00u, 0x4589u, 0x8d7b4bf988f6542cuL)
    }
}

private fun abiIVpnRoute_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRoute_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRoute_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRoute_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class VpnRoute(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(address0: windows.networking.HostName?, prefixSize: UByte) : this(newVpnRoute0(address0, prefixSize))
    var address: windows.networking.HostName?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnRoute_7(ptr, out.ptr))
        out.value?.let { windows.networking.HostName(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVpnRoute_6(ptr, value?.ptr))
        }
    var prefixSize: UByte
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnRoute_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnRoute_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5731b83u, 0x969u, 0x4699u, 0x938e7776db29cfb3uL)
    }
}

private fun newVpnRoute0(address0: windows.networking.HostName?, prefixSize: UByte): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVpnRouteFactory_6(factory("Windows.Networking.Vpn.VpnRoute", guidOf(0xbdeab5ffu, 0x45cfu, 0x4b99u, 0x83fbdb3bc2672b02uL)), address0?.ptr, prefixSize, out.ptr))
    out.value!!
}

private fun abiIVpnRouteAssignment_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRouteAssignment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRouteAssignment_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRouteAssignment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRouteAssignment_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRouteAssignment_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRouteAssignment_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRouteAssignment_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRouteAssignment_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnRouteAssignment_14(self: COpaquePointer?, a0: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class VpnRouteAssignment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnRouteAssignment"))
    var ipv4InclusionRoutes: windows.networking.vpn.IVector_VpnRoute?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnRouteAssignment_8(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnRoute(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5b026bd8u, 0x2cc5u, 0x5570u, 0xbde50db7c4331279uL)) }
            checkHresult(abiIVpnRouteAssignment_6(ptr, q0))
        }
    var ipv6InclusionRoutes: windows.networking.vpn.IVector_VpnRoute?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnRouteAssignment_9(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnRoute(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5b026bd8u, 0x2cc5u, 0x5570u, 0xbde50db7c4331279uL)) }
            checkHresult(abiIVpnRouteAssignment_7(ptr, q0))
        }
    var ipv4ExclusionRoutes: windows.networking.vpn.IVector_VpnRoute?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnRouteAssignment_12(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnRoute(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5b026bd8u, 0x2cc5u, 0x5570u, 0xbde50db7c4331279uL)) }
            checkHresult(abiIVpnRouteAssignment_10(ptr, q0))
        }
    var ipv6ExclusionRoutes: windows.networking.vpn.IVector_VpnRoute?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnRouteAssignment_13(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnRoute(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5b026bd8u, 0x2cc5u, 0x5570u, 0xbde50db7c4331279uL)) }
            checkHresult(abiIVpnRouteAssignment_11(ptr, q0))
        }
    var excludeLocalSubnets: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnRouteAssignment_15(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnRouteAssignment_14(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb64de22u, 0xce39u, 0x4a76u, 0x9550f61039f80e48uL)
    }
}

object VpnRoutingPolicyType {
    const val SplitRouting: Int = 0
    const val ForceAllTrafficOverVpn: Int = 1
}

private fun abiIVpnSystemHealth_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VpnSystemHealth(ptr: COpaquePointer) : Inspectable(ptr) {
    val statementOfHealth: windows.storage.streams.Buffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnSystemHealth_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.Buffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99a8f8afu, 0xc0eeu, 0x4e75u, 0x817af231aee5123duL)
    }
}

private fun abiIVpnTrafficFilter_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilter_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVpnTrafficFilter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilter_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilter_16(self: COpaquePointer?, a0: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIVpnTrafficFilterFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class VpnTrafficFilter(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(appId: windows.networking.vpn.VpnAppId?) : this(newVpnTrafficFilter0(appId))
    var appId: windows.networking.vpn.VpnAppId?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnTrafficFilter_6(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.VpnAppId(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVpnTrafficFilter_7(ptr, value?.ptr))
        }
    val appClaims: windows.networking.vpn.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnTrafficFilter_8(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_String(it) }
    }
    var protocol: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnTrafficFilter_9(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnTrafficFilter_10(ptr, value))
        }
    val localPortRanges: windows.networking.vpn.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnTrafficFilter_11(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_String(it) }
    }
    val remotePortRanges: windows.networking.vpn.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnTrafficFilter_12(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_String(it) }
    }
    val localAddressRanges: windows.networking.vpn.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnTrafficFilter_13(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_String(it) }
    }
    val remoteAddressRanges: windows.networking.vpn.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnTrafficFilter_14(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_String(it) }
    }
    var routingPolicyType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVpnTrafficFilter_15(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVpnTrafficFilter_16(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f691b60u, 0x6c9fu, 0x47f5u, 0xac36bb1b042e2c50uL)
    }
}

private fun newVpnTrafficFilter0(appId: windows.networking.vpn.VpnAppId?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIVpnTrafficFilterFactory_6(factory("Windows.Networking.Vpn.VpnTrafficFilter", guidOf(0x480d41d5u, 0x7f99u, 0x474cu, 0x86ee96df168318f1uL)), appId?.ptr, out.ptr))
    out.value!!
}

private fun abiIVpnTrafficFilterAssignment_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilterAssignment_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilterAssignment_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVpnTrafficFilterAssignment_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVpnTrafficFilterAssignment_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class VpnTrafficFilterAssignment(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Networking.Vpn.VpnTrafficFilterAssignment"))
    val trafficFilterList: windows.networking.vpn.IVector_VpnTrafficFilter? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVpnTrafficFilterAssignment_6(ptr, out.ptr))
        out.value?.let { windows.networking.vpn.IVector_VpnTrafficFilter(it) }
    }
    var allowOutbound: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnTrafficFilterAssignment_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnTrafficFilterAssignment_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var allowInbound: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVpnTrafficFilterAssignment_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIVpnTrafficFilterAssignment_10(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x56ccd45cu, 0xe664u, 0x471eu, 0x89cd601603b9e0f3uL)
    }
}

