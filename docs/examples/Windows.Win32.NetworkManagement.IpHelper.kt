@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.ERROR_BUFFER_OVERFLOW
import windows.win32.networking.winsock.AF_INET
import windows.win32.networking.winsock.InetNtopW
import windows.win32.networking.winsock.SOCKADDR_IN
import windows.win32.networkmanagement.iphelper.GAA_FLAG_SKIP_ANYCAST
import windows.win32.networkmanagement.iphelper.GAA_FLAG_SKIP_DNS_SERVER
import windows.win32.networkmanagement.iphelper.GAA_FLAG_SKIP_MULTICAST
import windows.win32.networkmanagement.iphelper.GetAdaptersAddresses
import windows.win32.networkmanagement.iphelper.IF_TYPE_SOFTWARE_LOOPBACK
import windows.win32.networkmanagement.iphelper.IP_ADAPTER_ADDRESSES_LH
import windows.win32.networkmanagement.iphelper.IP_ADAPTER_UNICAST_ADDRESS_LH
import windows.win32.networkmanagement.ndis.IfOperStatusUp

val flags = GAA_FLAG_SKIP_ANYCAST or GAA_FLAG_SKIP_MULTICAST or GAA_FLAG_SKIP_DNS_SERVER

fun main() = memScoped {
    val size = alloc<UIntVar> { value = 15_000u }
    var buffer = allocArray<ByteVar>(size.value.toInt())
    var result = GetAdaptersAddresses(AF_INET.toUInt(), flags, null, buffer, size.ptr)
    if (result == ERROR_BUFFER_OVERFLOW) {
        buffer = allocArray(size.value.toInt())
        result = GetAdaptersAddresses(AF_INET.toUInt(), flags, null, buffer, size.ptr)
    }
    if (result != 0u) {
        println("cannot list the network adapters, error $result")
        return@memScoped
    }
    val text = allocArray<UShortVar>(16)
    var next: COpaquePointer? = buffer
    while (next != null) {
        val adapter = next.reinterpret<IP_ADAPTER_ADDRESSES_LH>().pointed
        if (adapter.OperStatus == IfOperStatusUp && adapter.IfType != IF_TYPE_SOFTWARE_LOOPBACK) {
            val addresses = mutableListOf<String>()
            var unicast = adapter.FirstUnicastAddress
            while (unicast != null) {
                val address = unicast.reinterpret<IP_ADAPTER_UNICAST_ADDRESS_LH>().pointed
                val ipv4 = address.Address.lpSockaddr!!.reinterpret<SOCKADDR_IN>().pointed
                InetNtopW(AF_INET.toInt(), ipv4.sin_addr.ptr, text, 16u)
                addresses += text.toKString()
                unicast = address.Next
            }
            println("${adapter.FriendlyName!!.reinterpret<UShortVar>().toKString()}: ${addresses.joinToString()}")
        }
        next = adapter.Next
    }
}
