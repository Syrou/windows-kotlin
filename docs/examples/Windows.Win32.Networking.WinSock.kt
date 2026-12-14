@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.networking.winsock.*

fun main() {
    memScoped {
        val wsa = alloc<WSADATA>()
        check(WSAStartup(0x202u, wsa.ptr) == 0) { "Winsock did not start" }
        val hints = alloc<ADDRINFOW> {
            ai_family = AF_INET.toInt()
            ai_socktype = SOCK_STREAM
        }
        val found = alloc<CPointerVar<ADDRINFOW>>()
        val error = GetAddrInfoW("example.com".wcstr, null, hints.ptr, found.ptr)
        if (error == 0) {
            val text = allocArray<UShortVar>(46)
            var address = found.value
            while (address != null) {
                val ipv4 = address.pointed.ai_addr!!.reinterpret<SOCKADDR_IN>().pointed
                InetNtopW(AF_INET.toInt(), ipv4.sin_addr.ptr, text, 46u)
                println(text.toKString())
                address = address.pointed.ai_next?.reinterpret()
            }
            FreeAddrInfoW(found.value)
        } else {
            println("example.com was not found, error $error")
        }
        WSACleanup()
    }
}
