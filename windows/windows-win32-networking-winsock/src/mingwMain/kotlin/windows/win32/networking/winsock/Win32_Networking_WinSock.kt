@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networking.winsock

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(203)

class AAL5_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ForwardMaxCPCSSDUSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var BackwardMaxCPCSSDUSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Mode: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var SSCSType: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

class AALUSER_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var UserDefined: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class AAL_PARAMETERS_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    class _AALSpecificParameters_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(12, 4)

        val AAL5Parameters: AAL5_PARAMETERS get() = memberAt(0L)
        val AALUserParameters: AALUSER_PARAMETERS get() = memberAt(0L)
    }

    var AALType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val AALSpecificParameters: _AALSpecificParameters_e__Union get() = memberAt(4L)
}

typealias AAL_TYPE = Int

const val AALTYPE_5: Int = 5

const val AALTYPE_USER: Int = 16

typealias ADDRESS_FAMILY = UShort

const val AF_INET: UShort = 2u

const val AF_INET6: UShort = 23u

const val AF_UNSPEC: UShort = 0u

class ADDRINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class ADDRINFOEX2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_blob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ai_bloblen: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ai_provider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ai_version: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var ai_fqdn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class ADDRINFOEX2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_blob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ai_bloblen: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ai_provider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ai_version: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var ai_fqdn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class ADDRINFOEX3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(96, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_blob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ai_bloblen: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ai_provider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ai_version: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var ai_fqdn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ai_interfaceindex: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
}

class ADDRINFOEX4(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_blob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ai_bloblen: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ai_provider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ai_version: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var ai_fqdn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ai_interfaceindex: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var ai_resolutionhandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class ADDRINFOEX5(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_blob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ai_bloblen: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ai_provider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ai_version: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var ai_fqdn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ai_interfaceindex: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var ai_resolutionhandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var ai_ttl: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
}

class ADDRINFOEX6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_blob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ai_bloblen: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ai_provider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ai_version: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var ai_fqdn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ai_interfaceindex: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var ai_resolutionhandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var ai_ttl: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var ai_numservers: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var ai_servers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var ai_responseflags: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
}

class ADDRINFOEX7(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_blob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ai_bloblen: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ai_provider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var ai_version: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var ai_fqdn: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var ai_interfaceindex: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var ai_resolutionhandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var ai_ttl: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var ai_numservers: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var ai_servers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var ai_responseflags: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var ai_extraflags: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
}

class ADDRINFOEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_blob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ai_bloblen: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ai_provider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class ADDRINFOEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_blob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ai_bloblen: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var ai_provider: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class ADDRINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ai_flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ai_family: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ai_socktype: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var ai_protocol: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var ai_addrlen: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ai_canonname: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ai_next: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

class ADDRINFO_DNS_SERVER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 8)

        var ai_template: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
        var ai_hostname: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var ai_servertype: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ai_flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var ai_addrlen: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ai_addr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(32L)
}

class AFPROTOCOLS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var iAddressFamily: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var iProtocol: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias ARP_HARDWARE_TYPE = Int

const val ARP_HW_ENET: Int = 1

const val ARP_HW_802: Int = 6

class ARP_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 2)

    var HardwareAddressSpace: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var ProtocolAddressSpace: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var HardwareAddressLength: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var ProtocolAddressLength: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Opcode: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val SenderHardwareAddress: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

typealias ARP_OPCODE = Int

const val ARP_REQUEST: Int = 1

const val ARP_RESPONSE: Int = 2

class ASSOCIATE_NAMERES_CONTEXT_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    val TransportSettingId: TRANSPORT_SETTING_ID get() = memberAt(0L)
    var Handle: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class ATM_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var AddressType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var NumofDigits: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Addr: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class ATM_BHLI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var HighLayerInfoType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var HighLayerInfoLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val HighLayerInfo: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class ATM_BLLI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var Layer2Protocol: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Layer2UserSpecifiedProtocol: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Layer3Protocol: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Layer3UserSpecifiedProtocol: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Layer3IPI: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val SnapID: CPointer<UByteVar> get() = arrayMemberAt(20L)
}

class ATM_BLLI_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var Layer2Protocol: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Layer2Mode: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var Layer2WindowSize: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
    var Layer2UserSpecifiedProtocol: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Layer3Protocol: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var Layer3Mode: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var Layer3DefaultPacketSize: UByte
        get() = memberAt<UByteVar>(17L).value
        set(value) {
            memberAt<UByteVar>(17L).value = value
        }
    var Layer3PacketWindowSize: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var Layer3UserSpecifiedProtocol: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Layer3IPI: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val SnapID: CPointer<UByteVar> get() = arrayMemberAt(28L)
}

class ATM_BROADBAND_BEARER_CAPABILITY_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    var BearerClass: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var TrafficType: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var TimingRequirements: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var ClippingSusceptability: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    var UserPlaneConnectionConfig: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
}

class ATM_CALLING_PARTY_NUMBER_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val ATM_Number: ATM_ADDRESS get() = memberAt(0L)
    var Presentation_Indication: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
    var Screening_Indicator: UByte
        get() = memberAt<UByteVar>(29L).value
        set(value) {
            memberAt<UByteVar>(29L).value = value
        }
}

class ATM_CAUSE_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(7, 1)

    var Location: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Cause: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var DiagnosticsLength: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val Diagnostics: CPointer<UByteVar> get() = arrayMemberAt(3L)
}

class ATM_CONNECTION_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var DeviceNumber: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var VPI: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var VCI: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ATM_PVC_PARAMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(92, 4)

    val PvcConnectionId: ATM_CONNECTION_ID get() = memberAt(0L)
    val PvcQos: QOS get() = memberAt(12L)
}

class ATM_QOS_CLASS_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var QOSClassForward: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var QOSClassBackward: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class ATM_TD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var PeakCellRate_CLP0: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var PeakCellRate_CLP01: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SustainableCellRate_CLP0: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var SustainableCellRate_CLP01: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var MaxBurstSize_CLP0: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var MaxBurstSize_CLP01: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var Tagging: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
}

class ATM_TRAFFIC_DESCRIPTOR_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(60, 4)

    val Forward: ATM_TD get() = memberAt(0L)
    val Backward: ATM_TD get() = memberAt(28L)
    var BestEffort: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
}

class ATM_TRANSIT_NETWORK_SELECTION_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var TypeOfNetworkId: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var NetworkIdPlan: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var NetworkIdLength: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val NetworkId: CPointer<UByteVar> get() = arrayMemberAt(3L)
}

val SOCKET_DEFAULT2_QM_POLICY: CValue<GUID> get() = guidOf(0xaec2ef9cu, 0x3a4du, 0x4d3eu, 0x8842239942e39a47uL)

val REAL_TIME_NOTIFICATION_CAPABILITY: CValue<GUID> get() = guidOf(0x6b59819au, 0x5caeu, 0x492du, 0xa9012a3c2c50164fuL)

val REAL_TIME_NOTIFICATION_CAPABILITY_EX: CValue<GUID> get() = guidOf(0x6843da03u, 0x154au, 0x4616u, 0xa50844371295f96buL)

val ASSOCIATE_NAMERES_CONTEXT: CValue<GUID> get() = guidOf(0x59a38b67u, 0xd4feu, 0x46e1u, 0xba3c87ea74ca3049uL)

const val SIO_RCVALL: UInt = 0x98000001u

const val SIO_RCVALL_MCAST: UInt = 0x98000002u

const val SIO_RCVALL_IGMPMCAST: UInt = 0x98000003u

const val SIO_KEEPALIVE_VALS: UInt = 0x98000004u

const val SIO_ABSORB_RTRALERT: UInt = 0x98000005u

const val SIO_UCAST_IF: UInt = 0x98000006u

const val SIO_LIMIT_BROADCASTS: UInt = 0x98000007u

const val SIO_INDEX_BIND: UInt = 0x98000008u

const val SIO_INDEX_MCASTIF: UInt = 0x98000009u

const val SIO_INDEX_ADD_MCAST: UInt = 0x9800000au

const val SIO_INDEX_DEL_MCAST: UInt = 0x9800000bu

const val SIO_RCVALL_MCAST_IF: UInt = 0x9800000du

const val SIO_RCVALL_IF: UInt = 0x9800000eu

const val SIO_LOOPBACK_FAST_PATH: UInt = 0x98000010u

const val SIO_TCP_INITIAL_RTO: UInt = 0x98000011u

const val SIO_APPLY_TRANSPORT_SETTING: UInt = 0x98000013u

const val SIO_QUERY_TRANSPORT_SETTING: UInt = 0x98000014u

const val SIO_TCP_SET_ICW: UInt = 0x98000016u

const val SIO_TCP_SET_ACK_FREQUENCY: UInt = 0x98000017u

const val SIO_SET_PRIORITY_HINT: UInt = 0x98000018u

const val SIO_PRIORITY_HINT: UInt = 0x98000018u

const val SIO_TCP_INFO: UInt = 0xd8000027u

const val SIO_CPU_AFFINITY: UInt = 0x98000015u

const val SIO_TIMESTAMPING: UInt = 0x980000ebu

const val TIMESTAMPING_FLAG_RX: UInt = 0x1u

const val TIMESTAMPING_FLAG_TX: UInt = 0x2u

const val SO_TIMESTAMP: UInt = 0x300au

const val SO_TIMESTAMP_ID: UInt = 0x300bu

const val SIO_GET_TX_TIMESTAMP: UInt = 0x980000eau

const val TCP_INITIAL_RTO_UNSPECIFIED_MAX_SYN_RETRANSMISSIONS: UShort = 65535u

const val TCP_INITIAL_RTO_DEFAULT_RTT: UInt = 0x0u

const val TCP_INITIAL_RTO_DEFAULT_MAX_SYN_RETRANSMISSIONS: UInt = 0x0u

const val TCP_INITIAL_RTO_NO_SYN_RETRANSMISSIONS: UShort = 65534u

const val SIO_ACQUIRE_PORT_RESERVATION: UInt = 0x98000064u

const val SIO_RELEASE_PORT_RESERVATION: UInt = 0x98000065u

const val SIO_ASSOCIATE_PORT_RESERVATION: UInt = 0x98000066u

const val SIO_SET_SECURITY: UInt = 0x980000c8u

const val SIO_QUERY_SECURITY: UInt = 0xd80000c9u

const val SIO_SET_PEER_TARGET_NAME: UInt = 0x980000cau

const val SIO_DELETE_PEER_TARGET_NAME: UInt = 0x980000cbu

const val SIO_QUERY_WFP_CONNECTION_REDIRECT_RECORDS: UInt = 0x980000dcu

const val SIO_QUERY_WFP_CONNECTION_REDIRECT_CONTEXT: UInt = 0x980000ddu

const val SIO_SET_WFP_CONNECTION_REDIRECT_RECORDS: UInt = 0x980000deu

const val SIO_SOCKET_USAGE_NOTIFICATION: UInt = 0x980000ccu

const val SOCKET_SETTINGS_GUARANTEE_ENCRYPTION: UInt = 0x1u

const val SOCKET_SETTINGS_ALLOW_INSECURE: UInt = 0x2u

const val SOCKET_SETTINGS_IPSEC_SKIP_FILTER_INSTANTIATION: UInt = 0x1u

const val SOCKET_SETTINGS_IPSEC_OPTIONAL_PEER_NAME_VERIFICATION: UInt = 0x2u

const val SOCKET_SETTINGS_IPSEC_ALLOW_FIRST_INBOUND_PKT_UNENCRYPTED: UInt = 0x4u

const val SOCKET_SETTINGS_IPSEC_PEER_NAME_IS_RAW_FORMAT: UInt = 0x8u

const val SOCKET_QUERY_IPSEC2_ABORT_CONNECTION_ON_FIELD_CHANGE: UInt = 0x1u

const val SOCKET_QUERY_IPSEC2_FIELD_MASK_MM_SA_ID: UInt = 0x1u

const val SOCKET_QUERY_IPSEC2_FIELD_MASK_QM_SA_ID: UInt = 0x2u

const val SOCKET_INFO_CONNECTION_SECURED: UInt = 0x1u

const val SOCKET_INFO_CONNECTION_ENCRYPTED: UInt = 0x2u

const val SOCKET_INFO_CONNECTION_IMPERSONATED: UInt = 0x4u

const val SIO_QUERY_WFP_ALE_ENDPOINT_HANDLE: UInt = 0x580000cdu

const val SIO_QUERY_RSS_SCALABILITY_INFO: UInt = 0x580000d2u

const val IN4ADDR_ANY: UInt = 0x0u

const val IN4ADDR_LOOPBACK: UInt = 0x100007fu

const val IN4ADDR_BROADCAST: UInt = 0xffffffffu

const val IN4ADDR_LOOPBACKPREFIX_LENGTH: UInt = 0x8u

const val IN4ADDR_LINKLOCALPREFIX_LENGTH: UInt = 0x10u

const val IN4ADDR_MULTICASTPREFIX_LENGTH: UInt = 0x4u

const val SIO_SET_COMPATIBILITY_MODE: UInt = 0x9800012cu

const val RIO_MSG_DONT_NOTIFY: UInt = 0x1u

const val RIO_MSG_DEFER: UInt = 0x2u

const val RIO_MSG_WAITALL: UInt = 0x4u

const val RIO_MSG_COMMIT_ONLY: UInt = 0x8u

const val RIO_MAX_CQ_SIZE: UInt = 0x8000000u

const val RIO_CORRUPT_CQ: UInt = 0xffffffffu

const val AF_UNIX: UShort = 1u

const val AF_IMPLINK: UShort = 3u

const val AF_PUP: UShort = 4u

const val AF_CHAOS: UShort = 5u

const val AF_NS: UShort = 6u

const val AF_IPX: UShort = 6u

const val AF_ISO: UShort = 7u

const val AF_OSI: UShort = 7u

const val AF_ECMA: UShort = 8u

const val AF_DATAKIT: UShort = 9u

const val AF_CCITT: UShort = 10u

const val AF_SNA: UShort = 11u

const val AF_DECnet: UShort = 12u

const val AF_DLI: UShort = 13u

const val AF_LAT: UShort = 14u

const val AF_HYLINK: UShort = 15u

const val AF_APPLETALK: UShort = 16u

const val AF_NETBIOS: UShort = 17u

const val AF_VOICEVIEW: UShort = 18u

const val AF_FIREFOX: UShort = 19u

const val AF_UNKNOWN1: UShort = 20u

const val AF_BAN: UShort = 21u

const val AF_ATM: UShort = 22u

const val AF_CLUSTER: UShort = 24u

const val AF_12844: UShort = 25u

const val AF_IRDA: UShort = 26u

const val AF_NETDES: UShort = 28u

const val AF_MAX: UShort = 29u

const val AF_TCNPROCESS: UShort = 29u

const val AF_TCNMESSAGE: UShort = 30u

const val AF_ICLFXBM: UShort = 31u

const val AF_LINK: UShort = 33u

const val AF_HYPERV: UShort = 34u

const val SOL_SOCKET: Int = 65535

const val SOL_IP: UInt = 0xfffbu

const val SOL_IPV6: UInt = 0xfffau

const val SO_DEBUG: Int = 1

const val SO_ACCEPTCONN: Int = 2

const val SO_REUSEADDR: Int = 4

const val SO_KEEPALIVE: Int = 8

const val SO_DONTROUTE: Int = 16

const val SO_BROADCAST: Int = 32

const val SO_USELOOPBACK: Int = 64

const val SO_LINGER: Int = 128

const val SO_OOBINLINE: Int = 256

const val SO_SNDBUF: Int = 4097

const val SO_RCVBUF: Int = 4098

const val SO_SNDLOWAT: Int = 4099

const val SO_RCVLOWAT: Int = 4100

const val SO_SNDTIMEO: Int = 4101

const val SO_RCVTIMEO: Int = 4102

const val SO_ERROR: Int = 4103

const val SO_TYPE: Int = 4104

const val SO_BSP_STATE: Int = 4105

const val SO_GROUP_ID: Int = 8193

const val SO_GROUP_PRIORITY: Int = 8194

const val SO_MAX_MSG_SIZE: Int = 8195

const val SO_CONDITIONAL_ACCEPT: Int = 12290

const val SO_PAUSE_ACCEPT: UInt = 0x3003u

const val SO_COMPARTMENT_ID: UInt = 0x3004u

const val SO_RANDOMIZE_PORT: Int = 12293

const val SO_PORT_SCALABILITY: Int = 12294

const val SO_REUSE_UNICASTPORT: Int = 12295

const val SO_REUSE_MULTICASTPORT: Int = 12296

const val SO_ORIGINAL_DST: UInt = 0x300fu

const val IP6T_SO_ORIGINAL_DST: UInt = 0x300fu

const val SO_RECEIVED_HOPLIMIT: UInt = 0x3010u

const val SO_RECEIVED_PROCESSOR: UInt = 0x3011u

const val WSK_SO_BASE: UInt = 0x4000u

const val TCP_NODELAY: Int = 1

const val _SS_MAXSIZE: UInt = 0x80u

const val IOC_UNIX: UInt = 0x0u

const val IOC_WS2: UInt = 0x8000000u

const val IOC_PROTOCOL: UInt = 0x10000000u

const val IOC_VENDOR: UInt = 0x18000000u

const val SIO_ASSOCIATE_HANDLE: UInt = 0x88000001u

const val SIO_ENABLE_CIRCULAR_QUEUEING: UInt = 0x28000002u

const val SIO_FIND_ROUTE: UInt = 0x48000003u

const val SIO_FLUSH: UInt = 0x28000004u

const val SIO_GET_BROADCAST_ADDRESS: UInt = 0x48000005u

const val SIO_GET_EXTENSION_FUNCTION_POINTER: UInt = 0xc8000006u

const val SIO_GET_QOS: UInt = 0xc8000007u

const val SIO_GET_GROUP_QOS: UInt = 0xc8000008u

const val SIO_MULTIPOINT_LOOPBACK: UInt = 0x88000009u

const val SIO_MULTICAST_SCOPE: UInt = 0x8800000au

const val SIO_SET_QOS: UInt = 0x8800000bu

const val SIO_SET_GROUP_QOS: UInt = 0x8800000cu

const val SIO_TRANSLATE_HANDLE: UInt = 0xc800000du

const val SIO_ROUTING_INTERFACE_QUERY: UInt = 0xc8000014u

const val SIO_ROUTING_INTERFACE_CHANGE: UInt = 0x88000015u

const val SIO_ADDRESS_LIST_QUERY: UInt = 0x48000016u

const val SIO_ADDRESS_LIST_CHANGE: UInt = 0x28000017u

const val SIO_QUERY_TARGET_PNP_HANDLE: UInt = 0x48000018u

const val SIO_QUERY_RSS_PROCESSOR_INFO: UInt = 0x48000025u

const val SIO_ADDRESS_LIST_SORT: UInt = 0xc8000019u

const val SIO_RESERVED_1: UInt = 0x8800001au

const val SIO_RESERVED_2: UInt = 0x88000021u

const val SIO_GET_MULTIPLE_EXTENSION_FUNCTION_POINTER: UInt = 0xc8000024u

const val IPPORT_TCPMUX: UInt = 0x1u

const val IPPORT_ECHO: UInt = 0x7u

const val IPPORT_DISCARD: UInt = 0x9u

const val IPPORT_SYSTAT: UInt = 0xbu

const val IPPORT_DAYTIME: UInt = 0xdu

const val IPPORT_NETSTAT: UInt = 0xfu

const val IPPORT_QOTD: UInt = 0x11u

const val IPPORT_MSP: UInt = 0x12u

const val IPPORT_CHARGEN: UInt = 0x13u

const val IPPORT_FTP_DATA: UInt = 0x14u

const val IPPORT_FTP: UInt = 0x15u

const val IPPORT_TELNET: UInt = 0x17u

const val IPPORT_SMTP: UInt = 0x19u

const val IPPORT_TIMESERVER: UInt = 0x25u

const val IPPORT_NAMESERVER: UInt = 0x2au

const val IPPORT_WHOIS: UInt = 0x2bu

const val IPPORT_MTP: UInt = 0x39u

const val IPPORT_TFTP: UInt = 0x45u

const val IPPORT_RJE: UInt = 0x4du

const val IPPORT_FINGER: UInt = 0x4fu

const val IPPORT_TTYLINK: UInt = 0x57u

const val IPPORT_SUPDUP: UInt = 0x5fu

const val IPPORT_POP3: UInt = 0x6eu

const val IPPORT_NTP: UInt = 0x7bu

const val IPPORT_EPMAP: UInt = 0x87u

const val IPPORT_NETBIOS_NS: UInt = 0x89u

const val IPPORT_NETBIOS_DGM: UInt = 0x8au

const val IPPORT_NETBIOS_SSN: UInt = 0x8bu

const val IPPORT_IMAP: UInt = 0x8fu

const val IPPORT_SNMP: UInt = 0xa1u

const val IPPORT_SNMP_TRAP: UInt = 0xa2u

const val IPPORT_IMAP3: UInt = 0xdcu

const val IPPORT_LDAP: UInt = 0x185u

const val IPPORT_HTTPS: UInt = 0x1bbu

const val IPPORT_MICROSOFT_DS: UInt = 0x1bdu

const val IPPORT_EXECSERVER: UInt = 0x200u

const val IPPORT_LOGINSERVER: UInt = 0x201u

const val IPPORT_CMDSERVER: UInt = 0x202u

const val IPPORT_EFSSERVER: UInt = 0x208u

const val IPPORT_BIFFUDP: UInt = 0x200u

const val IPPORT_WHOSERVER: UInt = 0x201u

const val IPPORT_ROUTESERVER: UInt = 0x208u

const val IPPORT_RESERVED: UInt = 0x400u

const val IPPORT_REGISTERED_MIN: UInt = 0x400u

const val IPPORT_REGISTERED_MAX: UInt = 0xbfffu

const val IPPORT_DYNAMIC_MIN: UInt = 0xc000u

const val IPPORT_DYNAMIC_MAX: UInt = 0xffffu

const val IN_CLASSA_NET: UInt = 0xff000000u

const val IN_CLASSA_NSHIFT: UInt = 0x18u

const val IN_CLASSA_HOST: UInt = 0xffffffu

const val IN_CLASSA_MAX: UInt = 0x80u

const val IN_CLASSB_NET: UInt = 0xffff0000u

const val IN_CLASSB_NSHIFT: UInt = 0x10u

const val IN_CLASSB_HOST: UInt = 0xffffu

const val IN_CLASSB_MAX: UInt = 0x10000u

const val IN_CLASSC_NET: UInt = 0xffffff00u

const val IN_CLASSC_NSHIFT: UInt = 0x8u

const val IN_CLASSC_HOST: UInt = 0xffu

const val IN_CLASSD_NET: UInt = 0xf0000000u

const val IN_CLASSD_NSHIFT: UInt = 0x1cu

const val IN_CLASSD_HOST: UInt = 0xfffffffu

const val INADDR_LOOPBACK: UInt = 0x7f000001u

const val INADDR_NONE: UInt = 0xffffffffu

const val IOCPARM_MASK: UInt = 0x7fu

const val IOC_VOID: UInt = 0x20000000u

const val IOC_OUT: UInt = 0x40000000u

const val IOC_IN: UInt = 0x80000000u

const val MSG_TRUNC: UInt = 0x100u

const val MSG_CTRUNC: UInt = 0x200u

const val MSG_BCAST: UInt = 0x400u

const val MSG_MCAST: UInt = 0x800u

const val MSG_ERRQUEUE: UInt = 0x1000u

const val AI_PASSIVE: UInt = 0x1u

const val AI_CANONNAME: UInt = 0x2u

const val AI_NUMERICHOST: UInt = 0x4u

const val AI_NUMERICSERV: UInt = 0x8u

const val AI_DNS_ONLY: UInt = 0x10u

const val AI_FORCE_CLEAR_TEXT: UInt = 0x20u

const val AI_BYPASS_DNS_CACHE: UInt = 0x40u

const val AI_RETURN_TTL: UInt = 0x80u

const val AI_ALL: UInt = 0x100u

const val AI_ADDRCONFIG: UInt = 0x400u

const val AI_V4MAPPED: UInt = 0x800u

const val AI_NON_AUTHORITATIVE: UInt = 0x4000u

const val AI_SECURE: UInt = 0x8000u

const val AI_RETURN_PREFERRED_NAMES: UInt = 0x10000u

const val AI_FQDN: UInt = 0x20000u

const val AI_FILESERVER: UInt = 0x40000u

const val AI_DISABLE_IDN_ENCODING: UInt = 0x80000u

const val AI_SECURE_WITH_FALLBACK: UInt = 0x100000u

const val AI_EXCLUSIVE_CUSTOM_SERVERS: UInt = 0x200000u

const val AI_RETURN_RESPONSE_FLAGS: UInt = 0x10000000u

const val AI_REQUIRE_SECURE: UInt = 0x20000000u

const val AI_RESOLUTION_HANDLE: UInt = 0x40000000u

const val AI_EXTENDED: UInt = 0x80000000u

const val ADDRINFOEX_VERSION_2: UInt = 0x2u

const val ADDRINFOEX_VERSION_3: UInt = 0x3u

const val ADDRINFOEX_VERSION_4: UInt = 0x4u

const val ADDRINFOEX_VERSION_5: UInt = 0x5u

const val ADDRINFOEX_VERSION_6: UInt = 0x6u

const val ADDRINFOEX_VERSION_7: UInt = 0x7u

const val AI_DNS_SERVER_TYPE_UDP: UInt = 0x1u

const val AI_DNS_SERVER_TYPE_DOH: UInt = 0x2u

const val AI_DNS_SERVER_TYPE_DOT: UInt = 0x3u

const val AI_DNS_SERVER_UDP_FALLBACK: UInt = 0x1u

const val AI_DNS_RESPONSE_SECURE: UInt = 0x1u

const val AI_DNS_RESPONSE_HOSTFILE: UInt = 0x2u

const val AI_EXTRA_DNSSEC_REQUIRED: ULong = 0x1uL

const val NS_ALL: UInt = 0x0u

const val NS_SAP: UInt = 0x1u

const val NS_NDS: UInt = 0x2u

const val NS_PEER_BROWSE: UInt = 0x3u

const val NS_SLP: UInt = 0x5u

const val NS_DHCP: UInt = 0x6u

const val NS_TCPIP_LOCAL: UInt = 0xau

const val NS_TCPIP_HOSTS: UInt = 0xbu

const val NS_DNS: UInt = 0xcu

const val NS_NETBT: UInt = 0xdu

const val NS_WINS: UInt = 0xeu

const val NS_NLA: UInt = 0xfu

const val NS_NBP: UInt = 0x14u

const val NS_MS: UInt = 0x1eu

const val NS_STDA: UInt = 0x1fu

const val NS_NTDS: UInt = 0x20u

const val NS_EMAIL: UInt = 0x25u

const val NS_X500: UInt = 0x28u

const val NS_NIS: UInt = 0x29u

const val NS_NISPLUS: UInt = 0x2au

const val NS_WRQ: UInt = 0x32u

const val NS_NETDES: UInt = 0x3cu

const val NI_NOFQDN: UInt = 0x1u

const val NI_NUMERICHOST: UInt = 0x2u

const val NI_NAMEREQD: UInt = 0x4u

const val NI_NUMERICSERV: UInt = 0x8u

const val NI_DGRAM: UInt = 0x10u

const val NI_MAXHOST: UInt = 0x401u

const val NI_MAXSERV: UInt = 0x20u

const val IFF_UP: UInt = 0x1u

const val IFF_BROADCAST: UInt = 0x2u

const val IFF_LOOPBACK: UInt = 0x4u

const val IFF_POINTTOPOINT: UInt = 0x8u

const val IFF_MULTICAST: UInt = 0x10u

const val IP_OPTIONS: Int = 1

const val IP_HDRINCL: Int = 2

const val IP_TOS: Int = 3

const val IP_TTL: Int = 4

const val IP_MULTICAST_IF: Int = 9

const val IP_MULTICAST_TTL: Int = 10

const val IP_MULTICAST_LOOP: Int = 11

const val IP_ADD_MEMBERSHIP: Int = 12

const val IP_DROP_MEMBERSHIP: Int = 13

const val IP_DONTFRAGMENT: Int = 14

const val IP_ADD_SOURCE_MEMBERSHIP: Int = 15

const val IP_DROP_SOURCE_MEMBERSHIP: Int = 16

const val IP_BLOCK_SOURCE: Int = 17

const val IP_UNBLOCK_SOURCE: Int = 18

const val IP_PKTINFO: Int = 19

const val IP_HOPLIMIT: Int = 21

const val IP_RECVTTL: Int = 21

const val IP_RECEIVE_BROADCAST: Int = 22

const val IP_RECVIF: Int = 24

const val IP_RECVDSTADDR: Int = 25

const val IP_IFLIST: Int = 28

const val IP_ADD_IFLIST: Int = 29

const val IP_DEL_IFLIST: Int = 30

const val IP_UNICAST_IF: Int = 31

const val IP_RTHDR: Int = 32

const val IP_GET_IFLIST: Int = 33

const val IP_RECVRTHDR: Int = 38

const val IP_TCLASS: Int = 39

const val IP_RECVTCLASS: Int = 40

const val IP_RECVTOS: Int = 40

const val IP_ORIGINAL_ARRIVAL_IF: Int = 47

const val IP_ECN: Int = 50

const val IP_RECVECN: Int = 50

const val IP_PKTINFO_EX: Int = 51

const val IP_WFP_REDIRECT_RECORDS: Int = 60

const val IP_WFP_REDIRECT_CONTEXT: Int = 70

const val IP_MTU_DISCOVER: Int = 71

const val IP_MTU: Int = 73

const val IP_NRT_INTERFACE: Int = 74

const val IP_RECVERR: Int = 75

const val IP_USER_MTU: Int = 76

const val IP_UNSPECIFIED_TYPE_OF_SERVICE: Int = -1

const val IP_UNSPECIFIED_USER_MTU: UInt = 0xffffffffu

const val IN6ADDR_LINKLOCALPREFIX_LENGTH: UInt = 0x40u

const val IN6ADDR_MULTICASTPREFIX_LENGTH: UInt = 0x8u

const val IN6ADDR_SOLICITEDNODEMULTICASTPREFIX_LENGTH: UInt = 0x68u

const val IN6ADDR_V4MAPPEDPREFIX_LENGTH: UInt = 0x60u

const val IN6ADDR_6TO4PREFIX_LENGTH: UInt = 0x10u

const val IN6ADDR_TEREDOPREFIX_LENGTH: UInt = 0x20u

const val MCAST_JOIN_GROUP: UInt = 0x29u

const val MCAST_LEAVE_GROUP: UInt = 0x2au

const val MCAST_BLOCK_SOURCE: UInt = 0x2bu

const val MCAST_UNBLOCK_SOURCE: UInt = 0x2cu

const val MCAST_JOIN_SOURCE_GROUP: UInt = 0x2du

const val MCAST_LEAVE_SOURCE_GROUP: UInt = 0x2eu

const val IPV6_HOPOPTS: Int = 1

const val IPV6_HDRINCL: Int = 2

const val IPV6_UNICAST_HOPS: Int = 4

const val IPV6_MULTICAST_IF: Int = 9

const val IPV6_MULTICAST_HOPS: Int = 10

const val IPV6_MULTICAST_LOOP: Int = 11

const val IPV6_ADD_MEMBERSHIP: Int = 12

const val IPV6_JOIN_GROUP: Int = 12

const val IPV6_DROP_MEMBERSHIP: Int = 13

const val IPV6_LEAVE_GROUP: Int = 13

const val IPV6_DONTFRAG: Int = 14

const val IPV6_PKTINFO: Int = 19

const val IPV6_HOPLIMIT: Int = 21

const val IPV6_PROTECTION_LEVEL: Int = 23

const val IPV6_RECVIF: Int = 24

const val IPV6_RECVDSTADDR: Int = 25

const val IPV6_CHECKSUM: Int = 26

const val IPV6_V6ONLY: Int = 27

const val IPV6_IFLIST: Int = 28

const val IPV6_ADD_IFLIST: Int = 29

const val IPV6_DEL_IFLIST: Int = 30

const val IPV6_UNICAST_IF: Int = 31

const val IPV6_RTHDR: Int = 32

const val IPV6_GET_IFLIST: Int = 33

const val IPV6_RECVRTHDR: Int = 38

const val IPV6_TCLASS: Int = 39

const val IPV6_RECVTCLASS: Int = 40

const val IPV6_ECN: Int = 50

const val IPV6_RECVECN: Int = 50

const val IPV6_PKTINFO_EX: Int = 51

const val IPV6_WFP_REDIRECT_RECORDS: Int = 60

const val IPV6_WFP_REDIRECT_CONTEXT: Int = 70

const val IPV6_MTU_DISCOVER: Int = 71

const val IPV6_MTU: Int = 72

const val IPV6_NRT_INTERFACE: Int = 74

const val IPV6_RECVERR: Int = 75

const val IPV6_USER_MTU: Int = 76

const val IP_UNSPECIFIED_HOP_LIMIT: Int = -1

const val IP_PROTECTION_LEVEL: Int = 23

const val PROTECTION_LEVEL_UNRESTRICTED: UInt = 0xau

const val PROTECTION_LEVEL_EDGERESTRICTED: UInt = 0x14u

const val PROTECTION_LEVEL_RESTRICTED: UInt = 0x1eu

const val PROTECTION_LEVEL_DEFAULT: UInt = 0x14u

const val INET_ADDRSTRLEN: UInt = 0x16u

const val INET6_ADDRSTRLEN: UInt = 0x41u

const val TCP_OFFLOAD_NO_PREFERENCE: Int = 0

const val TCP_OFFLOAD_NOT_PREFERRED: Int = 1

const val TCP_OFFLOAD_PREFERRED: Int = 2

const val TCP_EXPEDITED_1122: Int = 2

const val TCP_KEEPALIVE: Int = 3

const val TCP_MAXSEG: Int = 4

const val TCP_MAXRT: Int = 5

const val TCP_STDURG: Int = 6

const val TCP_NOURG: Int = 7

const val TCP_ATMARK: Int = 8

const val TCP_NOSYNRETRIES: Int = 9

const val TCP_TIMESTAMPS: Int = 10

const val TCP_OFFLOAD_PREFERENCE: Int = 11

const val TCP_CONGESTION_ALGORITHM: Int = 12

const val TCP_DELAY_FIN_ACK: Int = 13

const val TCP_MAXRTMS: Int = 14

const val TCP_FASTOPEN: Int = 15

const val TCP_KEEPCNT: Int = 16

const val TCP_KEEPIDLE: Int = 3

const val TCP_KEEPINTVL: Int = 17

const val TCP_FAIL_CONNECT_ON_ICMP_ERROR: Int = 18

const val TCP_ICMP_ERROR_INFO: Int = 19

const val UDP_SEND_MSG_SIZE: Int = 2

const val UDP_RECV_MAX_COALESCED_SIZE: Int = 3

const val UDP_COALESCED_INFO: UInt = 0x3u

const val WINDOWS_AF_IRDA: UInt = 0x1au

const val WINDOWS_PF_IRDA: UInt = 0x1au

const val WCE_AF_IRDA: UInt = 0x16u

const val WCE_PF_IRDA: UInt = 0x16u

const val IRDA_PROTO_SOCK_STREAM: UInt = 0x1u

const val PF_IRDA: UShort = 26u

const val SOL_IRLMP: Int = 255

const val IRLMP_ENUMDEVICES: Int = 16

const val IRLMP_IAS_SET: Int = 17

const val IRLMP_IAS_QUERY: Int = 18

const val IRLMP_SEND_PDU_LEN: Int = 19

const val IRLMP_EXCLUSIVE_MODE: Int = 20

const val IRLMP_IRLPT_MODE: Int = 21

const val IRLMP_9WIRE_MODE: Int = 22

const val IRLMP_TINYTP_MODE: Int = 23

const val IRLMP_PARAMETERS: Int = 24

const val IRLMP_DISCOVERY_MODE: Int = 25

const val IRLMP_SHARP_MODE: Int = 32

const val IAS_ATTRIB_NO_CLASS: UInt = 0x10u

const val IAS_ATTRIB_NO_ATTRIB: UInt = 0x0u

const val IAS_ATTRIB_INT: UInt = 0x1u

const val IAS_ATTRIB_OCTETSEQ: UInt = 0x2u

const val IAS_ATTRIB_STR: UInt = 0x3u

const val IAS_MAX_USER_STRING: UInt = 0x100u

const val IAS_MAX_OCTET_STRING: UInt = 0x400u

const val IAS_MAX_CLASSNAME: UInt = 0x40u

const val IAS_MAX_ATTRIBNAME: UInt = 0x100u

const val LmCharSetASCII: UInt = 0x0u

const val LmCharSetISO_8859_1: UInt = 0x1u

const val LmCharSetISO_8859_2: UInt = 0x2u

const val LmCharSetISO_8859_3: UInt = 0x3u

const val LmCharSetISO_8859_4: UInt = 0x4u

const val LmCharSetISO_8859_5: UInt = 0x5u

const val LmCharSetISO_8859_6: UInt = 0x6u

const val LmCharSetISO_8859_7: UInt = 0x7u

const val LmCharSetISO_8859_8: UInt = 0x8u

const val LmCharSetISO_8859_9: UInt = 0x9u

const val LmCharSetUNICODE: UInt = 0xffu

const val LM_BAUD_1200: UInt = 0x4b0u

const val LM_BAUD_2400: UInt = 0x960u

const val LM_BAUD_9600: UInt = 0x2580u

const val LM_BAUD_19200: UInt = 0x4b00u

const val LM_BAUD_38400: UInt = 0x9600u

const val LM_BAUD_57600: UInt = 0xe100u

const val LM_BAUD_115200: UInt = 0x1c200u

const val LM_BAUD_576K: UInt = 0x8ca00u

const val LM_BAUD_1152K: UInt = 0x119400u

const val LM_BAUD_4M: UInt = 0x3d0900u

const val LM_BAUD_16M: UInt = 0xf42400u

const val SO_CONNDATA: Int = 28672

const val SO_CONNOPT: Int = 28673

const val SO_DISCDATA: Int = 28674

const val SO_DISCOPT: Int = 28675

const val SO_CONNDATALEN: Int = 28676

const val SO_CONNOPTLEN: Int = 28677

const val SO_DISCDATALEN: Int = 28678

const val SO_DISCOPTLEN: Int = 28679

const val SO_OPENTYPE: Int = 28680

const val SO_SYNCHRONOUS_ALERT: UInt = 0x10u

const val SO_SYNCHRONOUS_NONALERT: UInt = 0x20u

const val SO_MAXDG: Int = 28681

const val SO_MAXPATHDG: Int = 28682

const val SO_UPDATE_ACCEPT_CONTEXT: Int = 28683

const val SO_CONNECT_TIME: Int = 28684

const val SO_UPDATE_CONNECT_CONTEXT: Int = 28688

const val TCP_BSDURGENT: Int = 28672

const val SIO_UDP_CONNRESET: UInt = 0x9800000cu

const val SIO_SOCKET_CLOSE_NOTIFY: UInt = 0x9800000du

const val SIO_UDP_NETRESET: UInt = 0x9800000fu

const val TF_DISCONNECT: UInt = 0x1u

const val TF_REUSE_SOCKET: UInt = 0x2u

const val TF_WRITE_BEHIND: UInt = 0x4u

const val TF_USE_DEFAULT_WORKER: UInt = 0x0u

const val TF_USE_SYSTEM_THREAD: UInt = 0x10u

const val TF_USE_KERNEL_APC: UInt = 0x20u

val WSAID_TRANSMITFILE: CValue<GUID> get() = guidOf(0xb5367df0u, 0xcbacu, 0x11cfu, 0x95ca00805f48a192uL)

val WSAID_ACCEPTEX: CValue<GUID> get() = guidOf(0xb5367df1u, 0xcbacu, 0x11cfu, 0x95ca00805f48a192uL)

val WSAID_GETACCEPTEXSOCKADDRS: CValue<GUID> get() = guidOf(0xb5367df2u, 0xcbacu, 0x11cfu, 0x95ca00805f48a192uL)

const val TP_ELEMENT_MEMORY: UInt = 0x1u

const val TP_ELEMENT_FILE: UInt = 0x2u

const val TP_ELEMENT_EOP: UInt = 0x4u

const val TP_DISCONNECT: UInt = 0x1u

const val TP_REUSE_SOCKET: UInt = 0x2u

const val TP_USE_DEFAULT_WORKER: UInt = 0x0u

const val TP_USE_SYSTEM_THREAD: UInt = 0x10u

const val TP_USE_KERNEL_APC: UInt = 0x20u

val WSAID_TRANSMITPACKETS: CValue<GUID> get() = guidOf(0xd9689da0u, 0x1f90u, 0x11d3u, 0x997100c04f68c876uL)

val WSAID_CONNECTEX: CValue<GUID> get() = guidOf(0x25a207b9u, 0xddf3u, 0x4660u, 0x8ee976e58c74063euL)

val WSAID_DISCONNECTEX: CValue<GUID> get() = guidOf(0x7fda2e11u, 0x8630u, 0x436fu, 0xa031f536a6eec157uL)

const val DE_REUSE_SOCKET: UInt = 0x2u

val NLA_NAMESPACE_GUID: CValue<GUID> get() = guidOf(0x6642243au, 0x3ba8u, 0x4aa6u, 0xbaa52e0bd71fdd83uL)

val NLA_SERVICE_CLASS_GUID: CValue<GUID> get() = guidOf(0x37e515u, 0xb5c9u, 0x4a43u, 0xbada8b48a87ad239uL)

const val NLA_ALLUSERS_NETWORK: UInt = 0x1u

const val NLA_FRIENDLY_NAME: UInt = 0x2u

val WSAID_WSARECVMSG: CValue<GUID> get() = guidOf(0xf689d7c8u, 0x6f1fu, 0x436bu, 0x8a53e54fe351c322uL)

const val SIO_BSP_HANDLE: UInt = 0x4800001bu

const val SIO_BSP_HANDLE_SELECT: UInt = 0x4800001cu

const val SIO_BSP_HANDLE_POLL: UInt = 0x4800001du

const val SIO_BASE_HANDLE: UInt = 0x48000022u

const val SIO_EXT_SELECT: UInt = 0xc800001eu

const val SIO_EXT_POLL: UInt = 0xc800001fu

const val SIO_EXT_SENDMSG: UInt = 0xc8000020u

val WSAID_WSASENDMSG: CValue<GUID> get() = guidOf(0xa441e712u, 0x754fu, 0x43cau, 0x84a70dee44cf606duL)

val WSAID_WSAPOLL: CValue<GUID> get() = guidOf(0x18c76f85u, 0xdc66u, 0x4964u, 0x972e23c27238312buL)

val WSAID_MULTIPLE_RIO: CValue<GUID> get() = guidOf(0x8509e081u, 0x96ddu, 0x4005u, 0xb1659e2ee8c79e3fuL)

const val SERVICE_RESOURCE: UInt = 0x1u

const val SERVICE_SERVICE: UInt = 0x2u

const val SERVICE_LOCAL: UInt = 0x4u

const val SERVICE_FLAG_DEFER: UInt = 0x1u

const val SERVICE_FLAG_HARD: UInt = 0x2u

const val PROP_COMMENT: UInt = 0x1u

const val PROP_LOCALE: UInt = 0x2u

const val PROP_DISPLAY_HINT: UInt = 0x4u

const val PROP_VERSION: UInt = 0x8u

const val PROP_START_TIME: UInt = 0x10u

const val PROP_MACHINE: UInt = 0x20u

const val PROP_ADDRESSES: UInt = 0x100u

const val PROP_SD: UInt = 0x200u

const val PROP_ALL: UInt = 0x80000000u

const val SERVICE_ADDRESS_FLAG_RPC_CN: UInt = 0x1u

const val SERVICE_ADDRESS_FLAG_RPC_DG: UInt = 0x2u

const val SERVICE_ADDRESS_FLAG_RPC_NB: UInt = 0x4u

const val NS_DEFAULT: UInt = 0x0u

const val NS_VNS: UInt = 0x32u

const val NSTYPE_HIERARCHICAL: UInt = 0x1u

const val NSTYPE_DYNAMIC: UInt = 0x2u

const val NSTYPE_ENUMERABLE: UInt = 0x4u

const val NSTYPE_WORKGROUP: UInt = 0x8u

const val XP_CONNECTIONLESS: UInt = 0x1u

const val XP_GUARANTEED_DELIVERY: UInt = 0x2u

const val XP_GUARANTEED_ORDER: UInt = 0x4u

const val XP_MESSAGE_ORIENTED: UInt = 0x8u

const val XP_PSEUDO_STREAM: UInt = 0x10u

const val XP_GRACEFUL_CLOSE: UInt = 0x20u

const val XP_EXPEDITED_DATA: UInt = 0x40u

const val XP_CONNECT_DATA: UInt = 0x80u

const val XP_DISCONNECT_DATA: UInt = 0x100u

const val XP_SUPPORTS_BROADCAST: UInt = 0x200u

const val XP_SUPPORTS_MULTICAST: UInt = 0x400u

const val XP_BANDWIDTH_ALLOCATION: UInt = 0x800u

const val XP_FRAGMENTATION: UInt = 0x1000u

const val XP_ENCRYPTS: UInt = 0x2000u

const val RES_SOFT_SEARCH: UInt = 0x1u

const val RES_FIND_MULTIPLE: UInt = 0x2u

const val RES_SERVICE: UInt = 0x4u

const val SERVICE_TYPE_VALUE_SAPIDA: String = "SapId"

const val SERVICE_TYPE_VALUE_SAPIDW: String = "SapId"

const val SERVICE_TYPE_VALUE_CONNA: String = "ConnectionOriented"

const val SERVICE_TYPE_VALUE_CONNW: String = "ConnectionOriented"

const val SERVICE_TYPE_VALUE_TCPPORTA: String = "TcpPort"

const val SERVICE_TYPE_VALUE_TCPPORTW: String = "TcpPort"

const val SERVICE_TYPE_VALUE_UDPPORTA: String = "UdpPort"

const val SERVICE_TYPE_VALUE_UDPPORTW: String = "UdpPort"

const val SERVICE_TYPE_VALUE_SAPID: String = "SapId"

const val SERVICE_TYPE_VALUE_CONN: String = "ConnectionOriented"

const val SERVICE_TYPE_VALUE_TCPPORT: String = "TcpPort"

const val SERVICE_TYPE_VALUE_UDPPORT: String = "UdpPort"

const val SET_SERVICE_PARTIAL_SUCCESS: UInt = 0x1u

const val FD_SETSIZE: UInt = 0x40u

const val IMPLINK_IP: UInt = 0x9bu

const val IMPLINK_LOWEXPER: UInt = 0x9cu

const val IMPLINK_HIGHEXPER: UInt = 0x9eu

const val WSADESCRIPTION_LEN: UInt = 0x100u

const val WSASYS_STATUS_LEN: UInt = 0x80u

const val IP_DEFAULT_MULTICAST_TTL: UInt = 0x1u

const val IP_DEFAULT_MULTICAST_LOOP: UInt = 0x1u

const val IP_MAX_MEMBERSHIPS: UInt = 0x14u

const val SOCKET_ERROR: Int = -1

const val PF_UNIX: UShort = 1u

const val PF_IMPLINK: UShort = 3u

const val PF_PUP: UShort = 4u

const val PF_CHAOS: UShort = 5u

const val PF_NS: UShort = 6u

const val PF_IPX: UShort = 6u

const val PF_ISO: UShort = 7u

const val PF_OSI: UShort = 7u

const val PF_ECMA: UShort = 8u

const val PF_DATAKIT: UShort = 9u

const val PF_CCITT: UShort = 10u

const val PF_SNA: UShort = 11u

const val PF_DECnet: UShort = 12u

const val PF_DLI: UShort = 13u

const val PF_LAT: UShort = 14u

const val PF_HYLINK: UShort = 15u

const val PF_APPLETALK: UShort = 16u

const val PF_VOICEVIEW: UShort = 18u

const val PF_FIREFOX: UShort = 19u

const val PF_UNKNOWN1: UShort = 20u

const val PF_BAN: UShort = 21u

const val PF_MAX: UShort = 29u

const val SOMAXCONN: UInt = 0x5u

const val MSG_MAXIOVLEN: UInt = 0x10u

const val MSG_PARTIAL: UInt = 0x8000u

const val MAXGETHOSTSTRUCT: UInt = 0x400u

const val FD_READ: UInt = 0x1u

const val FD_WRITE: UInt = 0x2u

const val FD_OOB: UInt = 0x4u

const val FD_ACCEPT: UInt = 0x8u

const val FD_CONNECT: UInt = 0x10u

const val FD_CLOSE: UInt = 0x20u

const val INCL_WINSOCK_API_PROTOTYPES: UInt = 0x1u

const val INCL_WINSOCK_API_TYPEDEFS: UInt = 0x0u

const val ADDR_ANY: UInt = 0x0u

const val FROM_PROTOCOL_INFO: Int = -1

const val SO_PROTOCOL_INFOA: Int = 8196

const val SO_PROTOCOL_INFOW: Int = 8197

const val SO_PROTOCOL_INFO: Int = 8197

const val PVD_CONFIG: Int = 12289

const val PF_ATM: UShort = 22u

const val MSG_INTERRUPT: UInt = 0x10u

const val FD_READ_BIT: UInt = 0x0u

const val FD_WRITE_BIT: UInt = 0x1u

const val FD_OOB_BIT: UInt = 0x2u

const val FD_ACCEPT_BIT: UInt = 0x3u

const val FD_CONNECT_BIT: UInt = 0x4u

const val FD_CLOSE_BIT: UInt = 0x5u

const val FD_QOS_BIT: UInt = 0x6u

const val FD_GROUP_QOS_BIT: UInt = 0x7u

const val FD_ROUTING_INTERFACE_CHANGE_BIT: UInt = 0x8u

const val FD_ADDRESS_LIST_CHANGE_BIT: UInt = 0x9u

const val FD_MAX_EVENTS: UInt = 0xau

const val WSA_MAXIMUM_WAIT_EVENTS: UInt = 0x40u

const val WSA_WAIT_FAILED: UInt = 0xffffffffu

const val WSA_WAIT_TIMEOUT: UInt = 0x102u

const val CF_ACCEPT: UInt = 0x0u

const val CF_REJECT: UInt = 0x1u

const val CF_DEFER: UInt = 0x2u

const val SG_UNCONSTRAINED_GROUP: UInt = 0x1u

const val SG_CONSTRAINED_GROUP: UInt = 0x2u

const val MAX_PROTOCOL_CHAIN: UInt = 0x7u

const val BASE_PROTOCOL: UInt = 0x1u

const val LAYERED_PROTOCOL: UInt = 0x0u

const val WSAPROTOCOL_LEN: UInt = 0xffu

const val PFL_MULTIPLE_PROTO_ENTRIES: UInt = 0x1u

const val PFL_RECOMMENDED_PROTO_ENTRY: UInt = 0x2u

const val PFL_HIDDEN: UInt = 0x4u

const val PFL_MATCHES_PROTOCOL_ZERO: UInt = 0x8u

const val PFL_NETWORKDIRECT_PROVIDER: UInt = 0x10u

const val XP1_CONNECTIONLESS: UInt = 0x1u

const val XP1_GUARANTEED_DELIVERY: UInt = 0x2u

const val XP1_GUARANTEED_ORDER: UInt = 0x4u

const val XP1_MESSAGE_ORIENTED: UInt = 0x8u

const val XP1_PSEUDO_STREAM: UInt = 0x10u

const val XP1_GRACEFUL_CLOSE: UInt = 0x20u

const val XP1_EXPEDITED_DATA: UInt = 0x40u

const val XP1_CONNECT_DATA: UInt = 0x80u

const val XP1_DISCONNECT_DATA: UInt = 0x100u

const val XP1_SUPPORT_BROADCAST: UInt = 0x200u

const val XP1_SUPPORT_MULTIPOINT: UInt = 0x400u

const val XP1_MULTIPOINT_CONTROL_PLANE: UInt = 0x800u

const val XP1_MULTIPOINT_DATA_PLANE: UInt = 0x1000u

const val XP1_QOS_SUPPORTED: UInt = 0x2000u

const val XP1_INTERRUPT: UInt = 0x4000u

const val XP1_UNI_SEND: UInt = 0x8000u

const val XP1_UNI_RECV: UInt = 0x10000u

const val XP1_IFS_HANDLES: UInt = 0x20000u

const val XP1_PARTIAL_MESSAGE: UInt = 0x40000u

const val XP1_SAN_SUPPORT_SDP: UInt = 0x80000u

const val BIGENDIAN: UInt = 0x0u

const val LITTLEENDIAN: UInt = 0x1u

const val SECURITY_PROTOCOL_NONE: UInt = 0x0u

const val JL_SENDER_ONLY: UInt = 0x1u

const val JL_RECEIVER_ONLY: UInt = 0x2u

const val JL_BOTH: UInt = 0x4u

const val WSA_FLAG_OVERLAPPED: UInt = 0x1u

const val WSA_FLAG_MULTIPOINT_C_ROOT: UInt = 0x2u

const val WSA_FLAG_MULTIPOINT_C_LEAF: UInt = 0x4u

const val WSA_FLAG_MULTIPOINT_D_ROOT: UInt = 0x8u

const val WSA_FLAG_MULTIPOINT_D_LEAF: UInt = 0x10u

const val WSA_FLAG_ACCESS_SYSTEM_SECURITY: UInt = 0x40u

const val WSA_FLAG_NO_HANDLE_INHERIT: UInt = 0x80u

const val WSA_FLAG_REGISTERED_IO: UInt = 0x100u

const val SIO_NSP_NOTIFY_CHANGE: UInt = 0x88000019u

const val TH_NETDEV: UInt = 0x1u

const val TH_TAPI: UInt = 0x2u

const val SERVICE_MULTIPLE: UInt = 0x1u

const val NS_LOCALNAME: UInt = 0x13u

const val RES_UNUSED_1: UInt = 0x1u

const val RES_FLUSH_CACHE: UInt = 0x2u

const val SERVICE_TYPE_VALUE_IPXPORTA: String = "IpxSocket"

const val SERVICE_TYPE_VALUE_IPXPORTW: String = "IpxSocket"

const val SERVICE_TYPE_VALUE_OBJECTIDA: String = "ObjectId"

const val SERVICE_TYPE_VALUE_OBJECTIDW: String = "ObjectId"

const val SERVICE_TYPE_VALUE_OBJECTID: String = "ObjectId"

const val LUP_DEEP: UInt = 0x1u

const val LUP_CONTAINERS: UInt = 0x2u

const val LUP_NOCONTAINERS: UInt = 0x4u

const val LUP_NEAREST: UInt = 0x8u

const val LUP_RETURN_NAME: UInt = 0x10u

const val LUP_RETURN_TYPE: UInt = 0x20u

const val LUP_RETURN_VERSION: UInt = 0x40u

const val LUP_RETURN_COMMENT: UInt = 0x80u

const val LUP_RETURN_ADDR: UInt = 0x100u

const val LUP_RETURN_BLOB: UInt = 0x200u

const val LUP_RETURN_ALIASES: UInt = 0x400u

const val LUP_RETURN_QUERY_STRING: UInt = 0x800u

const val LUP_RETURN_ALL: UInt = 0xff0u

const val LUP_RES_SERVICE: UInt = 0x8000u

const val LUP_FLUSHCACHE: UInt = 0x1000u

const val LUP_FLUSHPREVIOUS: UInt = 0x2000u

const val LUP_NON_AUTHORITATIVE: UInt = 0x4000u

const val LUP_SECURE: UInt = 0x8000u

const val LUP_RETURN_PREFERRED_NAMES: UInt = 0x10000u

const val LUP_DNS_ONLY: UInt = 0x20000u

const val LUP_RETURN_RESPONSE_FLAGS: UInt = 0x40000u

const val LUP_RESERVED_UNUSED: UInt = 0x80000u

const val LUP_ADDRCONFIG: UInt = 0x100000u

const val LUP_DUAL_ADDR: UInt = 0x200000u

const val LUP_FILESERVER: UInt = 0x400000u

const val LUP_DISABLE_IDN_ENCODING: UInt = 0x800000u

const val LUP_API_ANSI: UInt = 0x1000000u

const val LUP_EXTENDED_QUERYSET: UInt = 0x2000000u

const val LUP_SECURE_WITH_FALLBACK: UInt = 0x4000000u

const val LUP_EXCLUSIVE_CUSTOM_SERVERS: UInt = 0x8000000u

const val LUP_REQUIRE_SECURE: UInt = 0x10000000u

const val LUP_RETURN_TTL: UInt = 0x20000000u

const val LUP_FORCE_CLEAR_TEXT: UInt = 0x40000000u

const val LUP_RESOLUTION_HANDLE: UInt = 0x80000000u

const val RESULT_IS_ALIAS: UInt = 0x1u

const val RESULT_IS_ADDED: UInt = 0x10u

const val RESULT_IS_CHANGED: UInt = 0x20u

const val RESULT_IS_DELETED: UInt = 0x40u

const val SOCK_NOTIFY_REGISTER_EVENT_NONE: UInt = 0x0u

const val SOCK_NOTIFY_REGISTER_EVENT_IN: UInt = 0x1u

const val SOCK_NOTIFY_REGISTER_EVENT_OUT: UInt = 0x2u

const val SOCK_NOTIFY_REGISTER_EVENT_HANGUP: UInt = 0x4u

const val SOCK_NOTIFY_EVENT_IN: UInt = 0x1u

const val SOCK_NOTIFY_EVENT_OUT: UInt = 0x2u

const val SOCK_NOTIFY_EVENT_HANGUP: UInt = 0x4u

const val SOCK_NOTIFY_EVENT_ERR: UInt = 0x40u

const val SOCK_NOTIFY_EVENT_REMOVE: UInt = 0x80u

const val SOCK_NOTIFY_OP_NONE: UInt = 0x0u

const val SOCK_NOTIFY_OP_ENABLE: UInt = 0x1u

const val SOCK_NOTIFY_OP_DISABLE: UInt = 0x2u

const val SOCK_NOTIFY_OP_REMOVE: UInt = 0x4u

const val SOCK_NOTIFY_TRIGGER_ONESHOT: UInt = 0x1u

const val SOCK_NOTIFY_TRIGGER_PERSISTENT: UInt = 0x2u

const val SOCK_NOTIFY_TRIGGER_LEVEL: UInt = 0x4u

const val SOCK_NOTIFY_TRIGGER_EDGE: UInt = 0x8u

const val ATMPROTO_AALUSER: UInt = 0x0u

const val ATMPROTO_AAL1: UInt = 0x1u

const val ATMPROTO_AAL2: UInt = 0x2u

const val ATMPROTO_AAL34: UInt = 0x3u

const val ATMPROTO_AAL5: UInt = 0x5u

const val SAP_FIELD_ABSENT: UInt = 0xfffffffeu

const val SAP_FIELD_ANY: UInt = 0xffffffffu

const val SAP_FIELD_ANY_AESA_SEL: UInt = 0xfffffffau

const val SAP_FIELD_ANY_AESA_REST: UInt = 0xfffffffbu

const val ATM_E164: UInt = 0x1u

const val ATM_NSAP: UInt = 0x2u

const val ATM_AESA: UInt = 0x2u

const val ATM_ADDR_SIZE: UInt = 0x14u

const val BLLI_L2_ISO_1745: UInt = 0x1u

const val BLLI_L2_Q921: UInt = 0x2u

const val BLLI_L2_X25L: UInt = 0x6u

const val BLLI_L2_X25M: UInt = 0x7u

const val BLLI_L2_ELAPB: UInt = 0x8u

const val BLLI_L2_HDLC_ARM: UInt = 0x9u

const val BLLI_L2_HDLC_NRM: UInt = 0xau

const val BLLI_L2_HDLC_ABM: UInt = 0xbu

const val BLLI_L2_LLC: UInt = 0xcu

const val BLLI_L2_X75: UInt = 0xdu

const val BLLI_L2_Q922: UInt = 0xeu

const val BLLI_L2_USER_SPECIFIED: UInt = 0x10u

const val BLLI_L2_ISO_7776: UInt = 0x11u

const val BLLI_L3_X25: UInt = 0x6u

const val BLLI_L3_ISO_8208: UInt = 0x7u

const val BLLI_L3_X223: UInt = 0x8u

const val BLLI_L3_SIO_8473: UInt = 0x9u

const val BLLI_L3_T70: UInt = 0xau

const val BLLI_L3_ISO_TR9577: UInt = 0xbu

const val BLLI_L3_USER_SPECIFIED: UInt = 0x10u

const val BLLI_L3_IPI_SNAP: UInt = 0x80u

const val BLLI_L3_IPI_IP: UInt = 0xccu

const val BHLI_ISO: UInt = 0x0u

const val BHLI_UserSpecific: UInt = 0x1u

const val BHLI_HighLayerProfile: UInt = 0x2u

const val BHLI_VendorSpecificAppId: UInt = 0x3u

const val AAL5_MODE_MESSAGE: UInt = 0x1u

const val AAL5_MODE_STREAMING: UInt = 0x2u

const val AAL5_SSCS_NULL: UInt = 0x0u

const val AAL5_SSCS_SSCOP_ASSURED: UInt = 0x1u

const val AAL5_SSCS_SSCOP_NON_ASSURED: UInt = 0x2u

const val AAL5_SSCS_FRAME_RELAY: UInt = 0x4u

const val BCOB_A: UInt = 0x1u

const val BCOB_C: UInt = 0x3u

const val BCOB_X: UInt = 0x10u

const val TT_NOIND: UInt = 0x0u

const val TT_CBR: UInt = 0x4u

const val TT_VBR: UInt = 0x8u

const val TR_NOIND: UInt = 0x0u

const val TR_END_TO_END: UInt = 0x1u

const val TR_NO_END_TO_END: UInt = 0x2u

const val CLIP_NOT: UInt = 0x0u

const val CLIP_SUS: UInt = 0x20u

const val UP_P2P: UInt = 0x0u

const val UP_P2MP: UInt = 0x1u

const val BLLI_L2_MODE_NORMAL: UInt = 0x40u

const val BLLI_L2_MODE_EXT: UInt = 0x80u

const val BLLI_L3_MODE_NORMAL: UInt = 0x40u

const val BLLI_L3_MODE_EXT: UInt = 0x80u

const val BLLI_L3_PACKET_16: UInt = 0x4u

const val BLLI_L3_PACKET_32: UInt = 0x5u

const val BLLI_L3_PACKET_64: UInt = 0x6u

const val BLLI_L3_PACKET_128: UInt = 0x7u

const val BLLI_L3_PACKET_256: UInt = 0x8u

const val BLLI_L3_PACKET_512: UInt = 0x9u

const val BLLI_L3_PACKET_1024: UInt = 0xau

const val BLLI_L3_PACKET_2048: UInt = 0xbu

const val BLLI_L3_PACKET_4096: UInt = 0xcu

const val PI_ALLOWED: UInt = 0x0u

const val PI_RESTRICTED: UInt = 0x40u

const val PI_NUMBER_NOT_AVAILABLE: UInt = 0x80u

const val SI_USER_NOT_SCREENED: UInt = 0x0u

const val SI_USER_PASSED: UInt = 0x1u

const val SI_USER_FAILED: UInt = 0x2u

const val SI_NETWORK: UInt = 0x3u

const val CAUSE_LOC_USER: UInt = 0x0u

const val CAUSE_LOC_PRIVATE_LOCAL: UInt = 0x1u

const val CAUSE_LOC_PUBLIC_LOCAL: UInt = 0x2u

const val CAUSE_LOC_TRANSIT_NETWORK: UInt = 0x3u

const val CAUSE_LOC_PUBLIC_REMOTE: UInt = 0x4u

const val CAUSE_LOC_PRIVATE_REMOTE: UInt = 0x5u

const val CAUSE_LOC_INTERNATIONAL_NETWORK: UInt = 0x7u

const val CAUSE_LOC_BEYOND_INTERWORKING: UInt = 0xau

const val CAUSE_UNALLOCATED_NUMBER: UInt = 0x1u

const val CAUSE_NO_ROUTE_TO_TRANSIT_NETWORK: UInt = 0x2u

const val CAUSE_NO_ROUTE_TO_DESTINATION: UInt = 0x3u

const val CAUSE_VPI_VCI_UNACCEPTABLE: UInt = 0xau

const val CAUSE_NORMAL_CALL_CLEARING: UInt = 0x10u

const val CAUSE_USER_BUSY: UInt = 0x11u

const val CAUSE_NO_USER_RESPONDING: UInt = 0x12u

const val CAUSE_CALL_REJECTED: UInt = 0x15u

const val CAUSE_NUMBER_CHANGED: UInt = 0x16u

const val CAUSE_USER_REJECTS_CLIR: UInt = 0x17u

const val CAUSE_DESTINATION_OUT_OF_ORDER: UInt = 0x1bu

const val CAUSE_INVALID_NUMBER_FORMAT: UInt = 0x1cu

const val CAUSE_STATUS_ENQUIRY_RESPONSE: UInt = 0x1eu

const val CAUSE_NORMAL_UNSPECIFIED: UInt = 0x1fu

const val CAUSE_VPI_VCI_UNAVAILABLE: UInt = 0x23u

const val CAUSE_NETWORK_OUT_OF_ORDER: UInt = 0x26u

const val CAUSE_TEMPORARY_FAILURE: UInt = 0x29u

const val CAUSE_ACCESS_INFORMAION_DISCARDED: UInt = 0x2bu

const val CAUSE_NO_VPI_VCI_AVAILABLE: UInt = 0x2du

const val CAUSE_RESOURCE_UNAVAILABLE: UInt = 0x2fu

const val CAUSE_QOS_UNAVAILABLE: UInt = 0x31u

const val CAUSE_USER_CELL_RATE_UNAVAILABLE: UInt = 0x33u

const val CAUSE_BEARER_CAPABILITY_UNAUTHORIZED: UInt = 0x39u

const val CAUSE_BEARER_CAPABILITY_UNAVAILABLE: UInt = 0x3au

const val CAUSE_OPTION_UNAVAILABLE: UInt = 0x3fu

const val CAUSE_BEARER_CAPABILITY_UNIMPLEMENTED: UInt = 0x41u

const val CAUSE_UNSUPPORTED_TRAFFIC_PARAMETERS: UInt = 0x49u

const val CAUSE_INVALID_CALL_REFERENCE: UInt = 0x51u

const val CAUSE_CHANNEL_NONEXISTENT: UInt = 0x52u

const val CAUSE_INCOMPATIBLE_DESTINATION: UInt = 0x58u

const val CAUSE_INVALID_ENDPOINT_REFERENCE: UInt = 0x59u

const val CAUSE_INVALID_TRANSIT_NETWORK_SELECTION: UInt = 0x5bu

const val CAUSE_TOO_MANY_PENDING_ADD_PARTY: UInt = 0x5cu

const val CAUSE_AAL_PARAMETERS_UNSUPPORTED: UInt = 0x5du

const val CAUSE_MANDATORY_IE_MISSING: UInt = 0x60u

const val CAUSE_UNIMPLEMENTED_MESSAGE_TYPE: UInt = 0x61u

const val CAUSE_UNIMPLEMENTED_IE: UInt = 0x63u

const val CAUSE_INVALID_IE_CONTENTS: UInt = 0x64u

const val CAUSE_INVALID_STATE_FOR_MESSAGE: UInt = 0x65u

const val CAUSE_RECOVERY_ON_TIMEOUT: UInt = 0x66u

const val CAUSE_INCORRECT_MESSAGE_LENGTH: UInt = 0x68u

const val CAUSE_PROTOCOL_ERROR: UInt = 0x6fu

const val CAUSE_COND_UNKNOWN: UInt = 0x0u

const val CAUSE_COND_PERMANENT: UInt = 0x1u

const val CAUSE_COND_TRANSIENT: UInt = 0x2u

const val CAUSE_REASON_USER: UInt = 0x0u

const val CAUSE_REASON_IE_MISSING: UInt = 0x4u

const val CAUSE_REASON_IE_INSUFFICIENT: UInt = 0x8u

const val CAUSE_PU_PROVIDER: UInt = 0x0u

const val CAUSE_PU_USER: UInt = 0x8u

const val CAUSE_NA_NORMAL: UInt = 0x0u

const val CAUSE_NA_ABNORMAL: UInt = 0x4u

const val QOS_CLASS0: UInt = 0x0u

const val QOS_CLASS1: UInt = 0x1u

const val QOS_CLASS2: UInt = 0x2u

const val QOS_CLASS3: UInt = 0x3u

const val QOS_CLASS4: UInt = 0x4u

const val TNS_TYPE_NATIONAL: UInt = 0x40u

const val TNS_PLAN_CARRIER_ID_CODE: UInt = 0x1u

const val SIO_GET_NUMBER_OF_ATM_DEVICES: UInt = 0x50160001u

const val SIO_GET_ATM_ADDRESS: UInt = 0xd0160002u

const val SIO_ASSOCIATE_PVC: UInt = 0x90160003u

const val SIO_GET_ATM_CONNECTION_ID: UInt = 0x50160004u

const val WSPDESCRIPTION_LEN: UInt = 0xffu

const val WSS_OPERATION_IN_PROGRESS: Int = 259

const val LSP_SYSTEM: UInt = 0x80000000u

const val LSP_INSPECTOR: UInt = 0x1u

const val LSP_REDIRECTOR: UInt = 0x2u

const val LSP_PROXY: UInt = 0x4u

const val LSP_FIREWALL: UInt = 0x8u

const val LSP_INBOUND_MODIFY: UInt = 0x10u

const val LSP_OUTBOUND_MODIFY: UInt = 0x20u

const val LSP_CRYPTO_COMPRESS: UInt = 0x40u

const val LSP_LOCAL_CACHE: UInt = 0x80u

const val UDP_NOCHECKSUM: Int = 1

const val UDP_CHECKSUM_COVERAGE: Int = 20

const val GAI_STRERROR_BUFFER_SIZE: UInt = 0x400u

const val IPX_PTYPE: Int = 16384

const val IPX_FILTERPTYPE: Int = 16385

const val IPX_STOPFILTERPTYPE: Int = 16387

const val IPX_DSTYPE: Int = 16386

const val IPX_EXTENDED_ADDRESS: Int = 16388

const val IPX_RECVHDR: Int = 16389

const val IPX_MAXSIZE: Int = 16390

const val IPX_ADDRESS: Int = 16391

const val IPX_GETNETINFO: Int = 16392

const val IPX_GETNETINFO_NORIP: Int = 16393

const val IPX_SPXGETCONNECTIONSTATUS: Int = 16395

const val IPX_ADDRESS_NOTIFY: Int = 16396

const val IPX_MAX_ADAPTER_NUM: Int = 16397

const val IPX_RERIPNETNUMBER: Int = 16398

const val IPX_RECEIVE_BROADCAST: Int = 16399

const val IPX_IMMEDIATESPXACK: Int = 16400

const val MAX_MCAST_TTL: UInt = 0xffu

const val RM_OPTIONSBASE: Int = 1000

const val RM_RATE_WINDOW_SIZE: Int = 1001

const val RM_SET_MESSAGE_BOUNDARY: Int = 1002

const val RM_FLUSHCACHE: Int = 1003

const val RM_SENDER_WINDOW_ADVANCE_METHOD: Int = 1004

const val RM_SENDER_STATISTICS: Int = 1005

const val RM_LATEJOIN: Int = 1006

const val RM_SET_SEND_IF: Int = 1007

const val RM_ADD_RECEIVE_IF: Int = 1008

const val RM_DEL_RECEIVE_IF: Int = 1009

const val RM_SEND_WINDOW_ADV_RATE: Int = 1010

const val RM_USE_FEC: Int = 1011

const val RM_SET_MCAST_TTL: Int = 1012

const val RM_RECEIVER_STATISTICS: Int = 1013

const val RM_HIGH_SPEED_INTRANET_OPT: Int = 1014

const val SENDER_DEFAULT_RATE_KBITS_PER_SEC: UInt = 0x38u

const val SENDER_DEFAULT_WINDOW_ADV_PERCENTAGE: UInt = 0xfu

const val MAX_WINDOW_INCREMENT_PERCENTAGE: UInt = 0x19u

const val SENDER_DEFAULT_LATE_JOINER_PERCENTAGE: UInt = 0x0u

const val SENDER_MAX_LATE_JOINER_PERCENTAGE: UInt = 0x4bu

const val BITS_PER_BYTE: UInt = 0x8u

const val LOG2_BITS_PER_BYTE: UInt = 0x3u

const val UNIX_PATH_MAX: UInt = 0x6cu

const val SIO_AF_UNIX_GETPEERPID: UInt = 0x58000100u

const val SIO_AF_UNIX_SETBINDPARENTPATH: UInt = 0x98000101u

const val SIO_AF_UNIX_SETCONNPARENTPATH: UInt = 0x98000102u

const val ISOPROTO_TP0: UInt = 0x19u

const val ISOPROTO_TP1: UInt = 0x1au

const val ISOPROTO_TP2: UInt = 0x1bu

const val ISOPROTO_TP3: UInt = 0x1cu

const val ISOPROTO_TP4: UInt = 0x1du

const val ISOPROTO_TP: UInt = 0x1du

const val ISOPROTO_CLTP: UInt = 0x1eu

const val ISOPROTO_CLNP: UInt = 0x1fu

const val ISOPROTO_X25: UInt = 0x20u

const val ISOPROTO_INACT_NL: UInt = 0x21u

const val ISOPROTO_ESIS: UInt = 0x22u

const val ISOPROTO_INTRAISIS: UInt = 0x23u

const val ISO_MAX_ADDR_LENGTH: UInt = 0x40u

const val ISO_HIERARCHICAL: UInt = 0x0u

const val ISO_NON_HIERARCHICAL: UInt = 0x1u

const val ISO_EXP_DATA_USE: UInt = 0x0u

const val ISO_EXP_DATA_NUSE: UInt = 0x1u

const val NSPROTO_IPX: UInt = 0x3e8u

const val NSPROTO_SPX: UInt = 0x4e8u

const val NSPROTO_SPXII: UInt = 0x4e9u

const val NETBIOS_NAME_LENGTH: UInt = 0x10u

const val NETBIOS_UNIQUE_NAME: UInt = 0x0u

const val NETBIOS_GROUP_NAME: UInt = 0x1u

const val NETBIOS_TYPE_QUICK_UNIQUE: UInt = 0x2u

const val NETBIOS_TYPE_QUICK_GROUP: UInt = 0x3u

const val VNSPROTO_IPC: UInt = 0x1u

const val VNSPROTO_RELIABLE_IPC: UInt = 0x2u

const val VNSPROTO_SPP: UInt = 0x3u

const val _LITTLE_ENDIAN: UInt = 0x4d2u

const val _BIG_ENDIAN: UInt = 0x10e1u

const val _PDP_ENDIAN: UInt = 0xd54u

const val BYTE_ORDER: UInt = 0x4d2u

const val DL_ADDRESS_LENGTH_MAXIMUM: UInt = 0x20u

const val DL_HEADER_LENGTH_MAXIMUM: UInt = 0x40u

const val SNAP_DSAP: UInt = 0xaau

const val SNAP_SSAP: UInt = 0xaau

const val SNAP_CONTROL: UInt = 0x3u

const val SNAP_OUI: UInt = 0x0u

const val ETH_LENGTH_OF_HEADER: UInt = 0xeu

const val ETH_LENGTH_OF_VLAN_HEADER: UInt = 0x4u

const val ETH_LENGTH_OF_SNAP_HEADER: UInt = 0x8u

const val ETHERNET_TYPE_MINIMUM: UInt = 0x600u

const val ETHERNET_TYPE_IPV4: UInt = 0x800u

const val ETHERNET_TYPE_ARP: UInt = 0x806u

const val ETHERNET_TYPE_IPV6: UInt = 0x86ddu

const val ETHERNET_TYPE_802_1Q: UInt = 0x8100u

const val ETHERNET_TYPE_802_1AD: UInt = 0x88a8u

const val IP_VER_MASK: UInt = 0xf0u

const val IPV4_VERSION: UInt = 0x4u

const val MAX_IPV4_PACKET: UInt = 0xffffu

const val MAX_IPV4_HLEN: UInt = 0x3cu

const val IPV4_MINIMUM_MTU: UInt = 0x240u

const val IPV4_MIN_MINIMUM_MTU: UInt = 0x160u

const val IPV4_MAX_MINIMUM_MTU: UInt = 0x240u

const val SIZEOF_IP_OPT_ROUTING_HEADER: UInt = 0x3u

const val SIZEOF_IP_OPT_TIMESTAMP_HEADER: UInt = 0x4u

const val SIZEOF_IP_OPT_SECURITY: UInt = 0xbu

const val SIZEOF_IP_OPT_STREAMIDENTIFIER: UInt = 0x4u

const val SIZEOF_IP_OPT_ROUTERALERT: UInt = 0x4u

const val IP4_OFF_MASK: UInt = 0xff1fu

const val ICMPV4_INVALID_PREFERENCE_LEVEL: UInt = 0x80000000u

const val IGMP_QUERY_TYPE: UInt = 0x11u

const val IGMP_VERSION1_REPORT_TYPE: UInt = 0x12u

const val IGMP_VERSION2_REPORT_TYPE: UInt = 0x16u

const val IGMP_LEAVE_GROUP_TYPE: UInt = 0x17u

const val IGMP_VERSION3_REPORT_TYPE: UInt = 0x22u

const val IPV6_VERSION: UInt = 0x60u

const val IPV6_TRAFFIC_CLASS_MASK: UInt = 0xc00fu

const val IPV6_FULL_TRAFFIC_CLASS_MASK: UInt = 0xf00fu

const val IPV6_ECN_MASK: UInt = 0x3000u

const val IPV6_FLOW_LABEL_MASK: UInt = 0xffff0f00u

const val MAX_IPV6_PAYLOAD: UInt = 0xffffu

const val IPV6_ECN_SHIFT: UInt = 0xcu

const val IPV6_MINIMUM_MTU: UInt = 0x500u

const val IP6F_OFF_MASK: UInt = 0xf8ffu

const val IP6F_RESERVED_MASK: UInt = 0x600u

const val IP6F_MORE_FRAG: UInt = 0x100u

const val EXT_LEN_UNIT: UInt = 0x8u

const val IP6OPT_TYPE_SKIP: UInt = 0x0u

const val IP6OPT_TYPE_DISCARD: UInt = 0x40u

const val IP6OPT_TYPE_FORCEICMP: UInt = 0x80u

const val IP6OPT_TYPE_ICMP: UInt = 0xc0u

const val IP6OPT_MUTABLE: UInt = 0x20u

const val ICMP6_DST_UNREACH_NOROUTE: UInt = 0x0u

const val ICMP6_DST_UNREACH_ADMIN: UInt = 0x1u

const val ICMP6_DST_UNREACH_BEYONDSCOPE: UInt = 0x2u

const val ICMP6_DST_UNREACH_ADDR: UInt = 0x3u

const val ICMP6_DST_UNREACH_NOPORT: UInt = 0x4u

const val ICMP6_TIME_EXCEED_TRANSIT: UInt = 0x0u

const val ICMP6_TIME_EXCEED_REASSEMBLY: UInt = 0x1u

const val ICMP6_PARAMPROB_HEADER: UInt = 0x0u

const val ICMP6_PARAMPROB_NEXTHEADER: UInt = 0x1u

const val ICMP6_PARAMPROB_OPTION: UInt = 0x2u

const val ICMP6_PARAMPROB_FIRSTFRAGMENT: UInt = 0x3u

const val ICMPV6_ECHO_REQUEST_FLAG_REVERSE: UInt = 0x1u

const val ND_RA_FLAG_MANAGED: UInt = 0x80u

const val ND_RA_FLAG_OTHER: UInt = 0x40u

const val ND_RA_FLAG_HOME_AGENT: UInt = 0x20u

const val ND_RA_FLAG_PREFERENCE: UInt = 0x18u

const val ND_NA_FLAG_ROUTER: UInt = 0x80000000u

const val ND_NA_FLAG_SOLICITED: UInt = 0x40000000u

const val ND_NA_FLAG_OVERRIDE: UInt = 0x20000000u

const val ND_OPT_PI_FLAG_ONLINK: UInt = 0x80u

const val ND_OPT_PI_FLAG_AUTO: UInt = 0x40u

const val ND_OPT_PI_FLAG_ROUTER_ADDR: UInt = 0x20u

const val ND_OPT_PI_FLAG_SITE_PREFIX: UInt = 0x10u

const val ND_OPT_PI_FLAG_ROUTE: UInt = 0x1u

const val ND_OPT_RI_FLAG_PREFERENCE: UInt = 0x18u

const val ND_OPT_RDNSS_MIN_LEN: UInt = 0x18u

const val ND_OPT_DNSSL_MIN_LEN: UInt = 0x10u

const val IN6_EMBEDDEDV4_UOCTET_POSITION: UInt = 0x8u

const val IN6_EMBEDDEDV4_BITS_IN_BYTE: UInt = 0x8u

const val TH_MAX_LEN: UInt = 0x3cu

const val TH_FIN: UInt = 0x1u

const val TH_SYN: UInt = 0x2u

const val TH_RST: UInt = 0x4u

const val TH_PSH: UInt = 0x8u

const val TH_ACK: UInt = 0x10u

const val TH_URG: UInt = 0x20u

const val TH_ECE: UInt = 0x40u

const val TH_CWR: UInt = 0x80u

const val TH_OPT_EOL: UInt = 0x0u

const val TH_OPT_NOP: UInt = 0x1u

const val TH_OPT_MSS: UInt = 0x2u

const val TH_OPT_WS: UInt = 0x3u

const val TH_OPT_SACK_PERMITTED: UInt = 0x4u

const val TH_OPT_SACK: UInt = 0x5u

const val TH_OPT_TS: UInt = 0x8u

const val TH_OPT_FASTOPEN: UInt = 0x22u

const val NMR_REG_KEY_PATH: String = "\\Registry\\Machine\\System\\CurrentControlSet\\Control\\NMR\\providers"

const val INVALID_SOCKET: ULong = 0xffffffffffffffffuL

const val WSA_INFINITE: UInt = 0xffffffffu

const val WSA_INVALID_EVENT: Long = 0L

const val IOC_INOUT: UInt = 0xc0000000u

const val FIONREAD: Int = 1074030207

const val FIONBIO: Int = -2147195266

const val FIOASYNC: Int = -2147195267

const val SIOCSHIWAT: Int = -2147192064

const val SIOCGHIWAT: Int = 1074033409

const val SIOCSLOWAT: Int = -2147192062

const val SIOCGLOWAT: Int = 1074033411

const val SIOCATMARK: Int = 1074033415

const val INADDR_ANY: UInt = 0x0u

const val INADDR_BROADCAST: UInt = 0xffffffffu

const val SO_DONTLINGER: Int = -129

const val SO_EXCLUSIVEADDRUSE: Int = -5

const val LM_HB_Extension: Int = 128

const val LM_HB1_PnP: Int = 1

const val LM_HB1_PDA_Palmtop: Int = 2

const val LM_HB1_Computer: Int = 4

const val LM_HB1_Printer: Int = 8

const val LM_HB1_Modem: Int = 16

const val LM_HB1_Fax: Int = 32

const val LM_HB1_LANAccess: Int = 64

const val LM_HB2_Telephony: Int = 1

const val LM_HB2_FileServer: Int = 2

fun WSCEnumProtocols32(lpiProtocols: CPointer<*>?, lpProtocolBuffer: CPointer<*>?, lpdwBufferLength: CPointer<*>?, lpErrno: CPointer<*>?): Int = proc(procs, 0, "WS2_32.dll", "WSCEnumProtocols32").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpiProtocols), address(lpProtocolBuffer), address(lpdwBufferLength), address(lpErrno))

fun WSCEnumProtocols32(lpiProtocols: CValuesRef<*>?, lpProtocolBuffer: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?, lpErrno: CValuesRef<*>?): Int = memScoped { WSCEnumProtocols32(lpiProtocols?.getPointer(this), lpProtocolBuffer?.getPointer(this), lpdwBufferLength?.getPointer(this), lpErrno?.getPointer(this)) }

fun WSCDeinstallProvider32(lpProviderId: CPointer<*>?, lpErrno: CPointer<*>?): Int = proc(procs, 1, "WS2_32.dll", "WSCDeinstallProvider32").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpProviderId), address(lpErrno))

fun WSCDeinstallProvider32(lpProviderId: CValuesRef<*>?, lpErrno: CValuesRef<*>?): Int = memScoped { WSCDeinstallProvider32(lpProviderId?.getPointer(this), lpErrno?.getPointer(this)) }

fun WSCInstallProvider64_32(lpProviderId: CPointer<*>?, lpszProviderDllPath: CPointer<*>?, lpProtocolInfoList: CPointer<*>?, dwNumberOfEntries: UInt, lpErrno: CPointer<*>?): Int = proc(procs, 2, "WS2_32.dll", "WSCInstallProvider64_32").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpProviderId), address(lpszProviderDllPath), address(lpProtocolInfoList), dwNumberOfEntries.toInt(), address(lpErrno))

fun WSCInstallProvider64_32(lpProviderId: CValuesRef<*>?, lpszProviderDllPath: CValuesRef<*>?, lpProtocolInfoList: CValuesRef<*>?, dwNumberOfEntries: UInt, lpErrno: CValuesRef<*>?): Int = memScoped { WSCInstallProvider64_32(lpProviderId?.getPointer(this), lpszProviderDllPath?.getPointer(this), lpProtocolInfoList?.getPointer(this), dwNumberOfEntries, lpErrno?.getPointer(this)) }

fun WSCGetProviderPath32(lpProviderId: CPointer<*>?, lpszProviderDllPath: CPointer<*>?, lpProviderDllPathLen: CPointer<*>?, lpErrno: CPointer<*>?): Int = proc(procs, 3, "WS2_32.dll", "WSCGetProviderPath32").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpProviderId), address(lpszProviderDllPath), address(lpProviderDllPathLen), address(lpErrno))

fun WSCGetProviderPath32(lpProviderId: CValuesRef<*>?, lpszProviderDllPath: CValuesRef<*>?, lpProviderDllPathLen: CValuesRef<*>?, lpErrno: CValuesRef<*>?): Int = memScoped { WSCGetProviderPath32(lpProviderId?.getPointer(this), lpszProviderDllPath?.getPointer(this), lpProviderDllPathLen?.getPointer(this), lpErrno?.getPointer(this)) }

fun WSCUpdateProvider32(lpProviderId: CPointer<*>?, lpszProviderDllPath: CPointer<*>?, lpProtocolInfoList: CPointer<*>?, dwNumberOfEntries: UInt, lpErrno: CPointer<*>?): Int = proc(procs, 4, "WS2_32.dll", "WSCUpdateProvider32").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpProviderId), address(lpszProviderDllPath), address(lpProtocolInfoList), dwNumberOfEntries.toInt(), address(lpErrno))

fun WSCUpdateProvider32(lpProviderId: CValuesRef<*>?, lpszProviderDllPath: CValuesRef<*>?, lpProtocolInfoList: CValuesRef<*>?, dwNumberOfEntries: UInt, lpErrno: CValuesRef<*>?): Int = memScoped { WSCUpdateProvider32(lpProviderId?.getPointer(this), lpszProviderDllPath?.getPointer(this), lpProtocolInfoList?.getPointer(this), dwNumberOfEntries, lpErrno?.getPointer(this)) }

fun WSCSetProviderInfo32(lpProviderId: CPointer<*>?, InfoType: Int, Info: CPointer<*>?, InfoSize: ULong, Flags: UInt, lpErrno: CPointer<*>?): Int = proc(procs, 5, "WS2_32.dll", "WSCSetProviderInfo32").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(lpProviderId), InfoType, address(Info), InfoSize.toLong(), Flags.toInt(), address(lpErrno))

fun WSCSetProviderInfo32(lpProviderId: CValuesRef<*>?, InfoType: Int, Info: CValuesRef<*>?, InfoSize: ULong, Flags: UInt, lpErrno: CValuesRef<*>?): Int = memScoped { WSCSetProviderInfo32(lpProviderId?.getPointer(this), InfoType, Info?.getPointer(this), InfoSize, Flags, lpErrno?.getPointer(this)) }

fun WSCGetProviderInfo32(lpProviderId: CPointer<*>?, InfoType: Int, Info: CPointer<*>?, InfoSize: CPointer<*>?, Flags: UInt, lpErrno: CPointer<*>?): Int = proc(procs, 6, "WS2_32.dll", "WSCGetProviderInfo32").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(lpProviderId), InfoType, address(Info), address(InfoSize), Flags.toInt(), address(lpErrno))

fun WSCGetProviderInfo32(lpProviderId: CValuesRef<*>?, InfoType: Int, Info: CValuesRef<*>?, InfoSize: CValuesRef<*>?, Flags: UInt, lpErrno: CValuesRef<*>?): Int = memScoped { WSCGetProviderInfo32(lpProviderId?.getPointer(this), InfoType, Info?.getPointer(this), InfoSize?.getPointer(this), Flags, lpErrno?.getPointer(this)) }

fun WSCEnumNameSpaceProviders32(lpdwBufferLength: CPointer<*>?, lpnspBuffer: CPointer<*>?): Int = proc(procs, 7, "WS2_32.dll", "WSCEnumNameSpaceProviders32").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpdwBufferLength), address(lpnspBuffer))

fun WSCEnumNameSpaceProviders32(lpdwBufferLength: CValuesRef<*>?, lpnspBuffer: CValuesRef<*>?): Int = memScoped { WSCEnumNameSpaceProviders32(lpdwBufferLength?.getPointer(this), lpnspBuffer?.getPointer(this)) }

fun WSCEnumNameSpaceProvidersEx32(lpdwBufferLength: CPointer<*>?, lpnspBuffer: CPointer<*>?): Int = proc(procs, 8, "WS2_32.dll", "WSCEnumNameSpaceProvidersEx32").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpdwBufferLength), address(lpnspBuffer))

fun WSCEnumNameSpaceProvidersEx32(lpdwBufferLength: CValuesRef<*>?, lpnspBuffer: CValuesRef<*>?): Int = memScoped { WSCEnumNameSpaceProvidersEx32(lpdwBufferLength?.getPointer(this), lpnspBuffer?.getPointer(this)) }

fun WSCInstallNameSpace32(lpszIdentifier: CPointer<*>?, lpszPathName: CPointer<*>?, dwNameSpace: UInt, dwVersion: UInt, lpProviderId: CPointer<*>?): Int = proc(procs, 9, "WS2_32.dll", "WSCInstallNameSpace32").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(lpszIdentifier), address(lpszPathName), dwNameSpace.toInt(), dwVersion.toInt(), address(lpProviderId))

fun WSCInstallNameSpace32(lpszIdentifier: CValuesRef<*>?, lpszPathName: CValuesRef<*>?, dwNameSpace: UInt, dwVersion: UInt, lpProviderId: CValuesRef<*>?): Int = memScoped { WSCInstallNameSpace32(lpszIdentifier?.getPointer(this), lpszPathName?.getPointer(this), dwNameSpace, dwVersion, lpProviderId?.getPointer(this)) }

fun WSCInstallNameSpaceEx32(lpszIdentifier: CPointer<*>?, lpszPathName: CPointer<*>?, dwNameSpace: UInt, dwVersion: UInt, lpProviderId: CPointer<*>?, lpProviderSpecific: CPointer<*>?): Int = proc(procs, 10, "WS2_32.dll", "WSCInstallNameSpaceEx32").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(lpszIdentifier), address(lpszPathName), dwNameSpace.toInt(), dwVersion.toInt(), address(lpProviderId), address(lpProviderSpecific))

fun WSCInstallNameSpaceEx32(lpszIdentifier: CValuesRef<*>?, lpszPathName: CValuesRef<*>?, dwNameSpace: UInt, dwVersion: UInt, lpProviderId: CValuesRef<*>?, lpProviderSpecific: CValuesRef<*>?): Int = memScoped { WSCInstallNameSpaceEx32(lpszIdentifier?.getPointer(this), lpszPathName?.getPointer(this), dwNameSpace, dwVersion, lpProviderId?.getPointer(this), lpProviderSpecific?.getPointer(this)) }

fun WSCUnInstallNameSpace32(lpProviderId: CPointer<*>?): Int = proc(procs, 11, "WS2_32.dll", "WSCUnInstallNameSpace32").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpProviderId))

fun WSCUnInstallNameSpace32(lpProviderId: CValuesRef<*>?): Int = memScoped { WSCUnInstallNameSpace32(lpProviderId?.getPointer(this)) }

fun WSCEnableNSProvider32(lpProviderId: CPointer<*>?, fEnable: Int): Int = proc(procs, 12, "WS2_32.dll", "WSCEnableNSProvider32").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpProviderId), fEnable)

fun WSCEnableNSProvider32(lpProviderId: CValuesRef<*>?, fEnable: Int): Int = memScoped { WSCEnableNSProvider32(lpProviderId?.getPointer(this), fEnable) }

fun WSCInstallProviderAndChains64_32(lpProviderId: CPointer<*>?, lpszProviderDllPath: CPointer<*>?, lpszProviderDllPath32: CPointer<*>?, lpszLspName: CPointer<*>?, dwServiceFlags: UInt, lpProtocolInfoList: CPointer<*>?, dwNumberOfEntries: UInt, lpdwCatalogEntryId: CPointer<*>?, lpErrno: CPointer<*>?): Int = proc(procs, 13, "WS2_32.dll", "WSCInstallProviderAndChains64_32").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(lpProviderId), address(lpszProviderDllPath), address(lpszProviderDllPath32), address(lpszLspName), dwServiceFlags.toInt(), address(lpProtocolInfoList), dwNumberOfEntries.toInt(), address(lpdwCatalogEntryId), address(lpErrno))

fun WSCInstallProviderAndChains64_32(lpProviderId: CValuesRef<*>?, lpszProviderDllPath: CValuesRef<*>?, lpszProviderDllPath32: CValuesRef<*>?, lpszLspName: CValuesRef<*>?, dwServiceFlags: UInt, lpProtocolInfoList: CValuesRef<*>?, dwNumberOfEntries: UInt, lpdwCatalogEntryId: CValuesRef<*>?, lpErrno: CValuesRef<*>?): Int = memScoped { WSCInstallProviderAndChains64_32(lpProviderId?.getPointer(this), lpszProviderDllPath?.getPointer(this), lpszProviderDllPath32?.getPointer(this), lpszLspName?.getPointer(this), dwServiceFlags, lpProtocolInfoList?.getPointer(this), dwNumberOfEntries, lpdwCatalogEntryId?.getPointer(this), lpErrno?.getPointer(this)) }

fun WSCWriteProviderOrder32(lpwdCatalogEntryId: CPointer<*>?, dwNumberOfEntries: UInt): Int = proc(procs, 14, "WS2_32.dll", "WSCWriteProviderOrder32").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpwdCatalogEntryId), dwNumberOfEntries.toInt())

fun WSCWriteProviderOrder32(lpwdCatalogEntryId: CValuesRef<*>?, dwNumberOfEntries: UInt): Int = memScoped { WSCWriteProviderOrder32(lpwdCatalogEntryId?.getPointer(this), dwNumberOfEntries) }

fun WSCWriteNameSpaceOrder32(lpProviderId: CPointer<*>?, dwNumberOfEntries: UInt): Int = proc(procs, 15, "WS2_32.dll", "WSCWriteNameSpaceOrder32").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpProviderId), dwNumberOfEntries.toInt())

fun WSCWriteNameSpaceOrder32(lpProviderId: CValuesRef<*>?, dwNumberOfEntries: UInt): Int = memScoped { WSCWriteNameSpaceOrder32(lpProviderId?.getPointer(this), dwNumberOfEntries) }

fun __WSAFDIsSet(fd: ULong, param1: CPointer<*>?): Int = proc(procs, 16, "WS2_32.dll", "__WSAFDIsSet").toCPointer<CFunction<(Long, Long) -> Int>>()!!(fd.toLong(), address(param1))

fun __WSAFDIsSet(fd: ULong, param1: CValuesRef<*>?): Int = memScoped { __WSAFDIsSet(fd, param1?.getPointer(this)) }

fun accept(s: ULong, addr: CPointer<*>?, addrlen: CPointer<*>?): ULong = proc(procs, 17, "WS2_32.dll", "accept").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(s.toLong(), address(addr), address(addrlen)).toULong()

fun accept(s: ULong, addr: CValuesRef<*>?, addrlen: CValuesRef<*>?): ULong = memScoped { accept(s, addr?.getPointer(this), addrlen?.getPointer(this)) }

fun bind(s: ULong, name: CPointer<*>?, namelen: Int): Int = proc(procs, 18, "WS2_32.dll", "bind").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(s.toLong(), address(name), namelen)

fun bind(s: ULong, name: CValuesRef<*>?, namelen: Int): Int = memScoped { bind(s, name?.getPointer(this), namelen) }

fun closesocket(s: ULong): Int = proc(procs, 19, "WS2_32.dll", "closesocket").toCPointer<CFunction<(Long) -> Int>>()!!(s.toLong())

fun connect(s: ULong, name: CPointer<*>?, namelen: Int): Int = proc(procs, 20, "WS2_32.dll", "connect").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(s.toLong(), address(name), namelen)

fun connect(s: ULong, name: CValuesRef<*>?, namelen: Int): Int = memScoped { connect(s, name?.getPointer(this), namelen) }

fun ioctlsocket(s: ULong, cmd: Int, argp: CPointer<*>?): Int = proc(procs, 21, "WS2_32.dll", "ioctlsocket").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(s.toLong(), cmd, address(argp))

fun ioctlsocket(s: ULong, cmd: Int, argp: CValuesRef<*>?): Int = memScoped { ioctlsocket(s, cmd, argp?.getPointer(this)) }

fun getpeername(s: ULong, name: CPointer<*>?, namelen: CPointer<*>?): Int = proc(procs, 22, "WS2_32.dll", "getpeername").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(s.toLong(), address(name), address(namelen))

fun getpeername(s: ULong, name: CValuesRef<*>?, namelen: CValuesRef<*>?): Int = memScoped { getpeername(s, name?.getPointer(this), namelen?.getPointer(this)) }

fun getsockname(s: ULong, name: CPointer<*>?, namelen: CPointer<*>?): Int = proc(procs, 23, "WS2_32.dll", "getsockname").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(s.toLong(), address(name), address(namelen))

fun getsockname(s: ULong, name: CValuesRef<*>?, namelen: CValuesRef<*>?): Int = memScoped { getsockname(s, name?.getPointer(this), namelen?.getPointer(this)) }

fun getsockopt(s: ULong, level: Int, optname: Int, optval: CPointer<*>?, optlen: CPointer<*>?): Int = proc(procs, 24, "WS2_32.dll", "getsockopt").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(s.toLong(), level, optname, address(optval), address(optlen))

fun getsockopt(s: ULong, level: Int, optname: Int, optval: CValuesRef<*>?, optlen: CValuesRef<*>?): Int = memScoped { getsockopt(s, level, optname, optval?.getPointer(this), optlen?.getPointer(this)) }

fun htonl(hostlong: UInt): UInt = proc(procs, 25, "WS2_32.dll", "htonl").toCPointer<CFunction<(Int) -> Int>>()!!(hostlong.toInt()).toUInt()

fun htons(hostshort: UShort): UShort = proc(procs, 26, "WS2_32.dll", "htons").toCPointer<CFunction<(Int) -> Int>>()!!(hostshort.toInt()).toUShort()

fun inet_addr(cp: CPointer<*>?): UInt = proc(procs, 27, "WS2_32.dll", "inet_addr").toCPointer<CFunction<(Long) -> Int>>()!!(address(cp)).toUInt()

fun inet_addr(cp: CValuesRef<*>?): UInt = memScoped { inet_addr(cp?.getPointer(this)) }

fun inet_ntoa(`in`: CValue<IN_ADDR>): COpaquePointer? = memScoped { proc(procs, 28, "WS2_32.dll", "inet_ntoa").toCPointer<CFunction<(Long) -> Long>>()!!(byValue(`in`.getPointer(this), sizeOf<IN_ADDR>())).toCPointer<COpaque>() }

fun listen(s: ULong, backlog: Int): Int = proc(procs, 29, "WS2_32.dll", "listen").toCPointer<CFunction<(Long, Int) -> Int>>()!!(s.toLong(), backlog)

fun ntohl(netlong: UInt): UInt = proc(procs, 30, "WS2_32.dll", "ntohl").toCPointer<CFunction<(Int) -> Int>>()!!(netlong.toInt()).toUInt()

fun ntohs(netshort: UShort): UShort = proc(procs, 31, "WS2_32.dll", "ntohs").toCPointer<CFunction<(Int) -> Int>>()!!(netshort.toInt()).toUShort()

fun recv(s: ULong, buf: CPointer<*>?, len: Int, flags: Int): Int = proc(procs, 32, "WS2_32.dll", "recv").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(s.toLong(), address(buf), len, flags)

fun recv(s: ULong, buf: CValuesRef<*>?, len: Int, flags: Int): Int = memScoped { recv(s, buf?.getPointer(this), len, flags) }

fun recvfrom(s: ULong, buf: CPointer<*>?, len: Int, flags: Int, from: CPointer<*>?, fromlen: CPointer<*>?): Int = proc(procs, 33, "WS2_32.dll", "recvfrom").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(s.toLong(), address(buf), len, flags, address(from), address(fromlen))

fun recvfrom(s: ULong, buf: CValuesRef<*>?, len: Int, flags: Int, from: CValuesRef<*>?, fromlen: CValuesRef<*>?): Int = memScoped { recvfrom(s, buf?.getPointer(this), len, flags, from?.getPointer(this), fromlen?.getPointer(this)) }

fun select(nfds: Int, readfds: CPointer<*>?, writefds: CPointer<*>?, exceptfds: CPointer<*>?, timeout: CPointer<*>?): Int = proc(procs, 34, "WS2_32.dll", "select").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(nfds, address(readfds), address(writefds), address(exceptfds), address(timeout))

fun select(nfds: Int, readfds: CValuesRef<*>?, writefds: CValuesRef<*>?, exceptfds: CValuesRef<*>?, timeout: CValuesRef<*>?): Int = memScoped { select(nfds, readfds?.getPointer(this), writefds?.getPointer(this), exceptfds?.getPointer(this), timeout?.getPointer(this)) }

fun send(s: ULong, buf: CPointer<*>?, len: Int, flags: Int): Int = proc(procs, 35, "WS2_32.dll", "send").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(s.toLong(), address(buf), len, flags)

fun send(s: ULong, buf: CValuesRef<*>?, len: Int, flags: Int): Int = memScoped { send(s, buf?.getPointer(this), len, flags) }

fun sendto(s: ULong, buf: CPointer<*>?, len: Int, flags: Int, to: CPointer<*>?, tolen: Int): Int = proc(procs, 36, "WS2_32.dll", "sendto").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int) -> Int>>()!!(s.toLong(), address(buf), len, flags, address(to), tolen)

fun sendto(s: ULong, buf: CValuesRef<*>?, len: Int, flags: Int, to: CValuesRef<*>?, tolen: Int): Int = memScoped { sendto(s, buf?.getPointer(this), len, flags, to?.getPointer(this), tolen) }

fun setsockopt(s: ULong, level: Int, optname: Int, optval: CPointer<*>?, optlen: Int): Int = proc(procs, 37, "WS2_32.dll", "setsockopt").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(s.toLong(), level, optname, address(optval), optlen)

fun setsockopt(s: ULong, level: Int, optname: Int, optval: CValuesRef<*>?, optlen: Int): Int = memScoped { setsockopt(s, level, optname, optval?.getPointer(this), optlen) }

fun shutdown(s: ULong, how: Int): Int = proc(procs, 38, "WS2_32.dll", "shutdown").toCPointer<CFunction<(Long, Int) -> Int>>()!!(s.toLong(), how)

fun socket(af: Int, type: Int, protocol: Int): ULong = proc(procs, 39, "WS2_32.dll", "socket").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(af, type, protocol).toULong()

fun gethostbyaddr(addr: CPointer<*>?, len: Int, type: Int): COpaquePointer? = proc(procs, 40, "WS2_32.dll", "gethostbyaddr").toCPointer<CFunction<(Long, Int, Int) -> Long>>()!!(address(addr), len, type).toCPointer<COpaque>()

fun gethostbyaddr(addr: CValuesRef<*>?, len: Int, type: Int): COpaquePointer? = memScoped { gethostbyaddr(addr?.getPointer(this), len, type) }

fun gethostbyname(name: CPointer<*>?): COpaquePointer? = proc(procs, 41, "WS2_32.dll", "gethostbyname").toCPointer<CFunction<(Long) -> Long>>()!!(address(name)).toCPointer<COpaque>()

fun gethostbyname(name: CValuesRef<*>?): COpaquePointer? = memScoped { gethostbyname(name?.getPointer(this)) }

fun gethostname(name: CPointer<*>?, namelen: Int): Int = proc(procs, 42, "WS2_32.dll", "gethostname").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(name), namelen)

fun gethostname(name: CValuesRef<*>?, namelen: Int): Int = memScoped { gethostname(name?.getPointer(this), namelen) }

fun GetHostNameW(name: CPointer<*>?, namelen: Int): Int = proc(procs, 43, "WS2_32.dll", "GetHostNameW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(name), namelen)

fun GetHostNameW(name: CValuesRef<*>?, namelen: Int): Int = memScoped { GetHostNameW(name?.getPointer(this), namelen) }

fun getservbyport(port: Int, proto: CPointer<*>?): COpaquePointer? = proc(procs, 44, "WS2_32.dll", "getservbyport").toCPointer<CFunction<(Int, Long) -> Long>>()!!(port, address(proto)).toCPointer<COpaque>()

fun getservbyport(port: Int, proto: CValuesRef<*>?): COpaquePointer? = memScoped { getservbyport(port, proto?.getPointer(this)) }

fun getservbyname(name: CPointer<*>?, proto: CPointer<*>?): COpaquePointer? = proc(procs, 45, "WS2_32.dll", "getservbyname").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(name), address(proto)).toCPointer<COpaque>()

fun getservbyname(name: CValuesRef<*>?, proto: CValuesRef<*>?): COpaquePointer? = memScoped { getservbyname(name?.getPointer(this), proto?.getPointer(this)) }

fun getprotobynumber(number: Int): COpaquePointer? = proc(procs, 46, "WS2_32.dll", "getprotobynumber").toCPointer<CFunction<(Int) -> Long>>()!!(number).toCPointer<COpaque>()

fun getprotobyname(name: CPointer<*>?): COpaquePointer? = proc(procs, 47, "WS2_32.dll", "getprotobyname").toCPointer<CFunction<(Long) -> Long>>()!!(address(name)).toCPointer<COpaque>()

fun getprotobyname(name: CValuesRef<*>?): COpaquePointer? = memScoped { getprotobyname(name?.getPointer(this)) }

fun WSAStartup(wVersionRequested: UShort, lpWSAData: CPointer<*>?): Int = proc(procs, 48, "WS2_32.dll", "WSAStartup").toCPointer<CFunction<(Int, Long) -> Int>>()!!(wVersionRequested.toInt(), address(lpWSAData))

fun WSAStartup(wVersionRequested: UShort, lpWSAData: CValuesRef<*>?): Int = memScoped { WSAStartup(wVersionRequested, lpWSAData?.getPointer(this)) }

fun WSACleanup(): Int = proc(procs, 49, "WS2_32.dll", "WSACleanup").toCPointer<CFunction<() -> Int>>()!!()

fun WSASetLastError(iError: Int): Unit = proc(procs, 50, "WS2_32.dll", "WSASetLastError").toCPointer<CFunction<(Int) -> Unit>>()!!(iError)

fun WSAGetLastError(): Int = proc(procs, 51, "WS2_32.dll", "WSAGetLastError").toCPointer<CFunction<() -> Int>>()!!()

fun WSAIsBlocking(): Int = proc(procs, 52, "WS2_32.dll", "WSAIsBlocking").toCPointer<CFunction<() -> Int>>()!!()

fun WSAUnhookBlockingHook(): Int = proc(procs, 53, "WS2_32.dll", "WSAUnhookBlockingHook").toCPointer<CFunction<() -> Int>>()!!()

fun WSASetBlockingHook(lpBlockFunc: CPointer<*>?): COpaquePointer? = proc(procs, 54, "WS2_32.dll", "WSASetBlockingHook").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpBlockFunc)).toCPointer<COpaque>()

fun WSASetBlockingHook(lpBlockFunc: CValuesRef<*>?): COpaquePointer? = memScoped { WSASetBlockingHook(lpBlockFunc?.getPointer(this)) }

fun WSACancelBlockingCall(): Int = proc(procs, 55, "WS2_32.dll", "WSACancelBlockingCall").toCPointer<CFunction<() -> Int>>()!!()

fun WSAAsyncGetServByName(hWnd: CPointer<*>?, wMsg: UInt, name: CPointer<*>?, proto: CPointer<*>?, buf: CPointer<*>?, buflen: Int): COpaquePointer? = proc(procs, 56, "WS2_32.dll", "WSAAsyncGetServByName").toCPointer<CFunction<(Long, Int, Long, Long, Long, Int) -> Long>>()!!(address(hWnd), wMsg.toInt(), address(name), address(proto), address(buf), buflen).toCPointer<COpaque>()

fun WSAAsyncGetServByName(hWnd: CValuesRef<*>?, wMsg: UInt, name: CValuesRef<*>?, proto: CValuesRef<*>?, buf: CValuesRef<*>?, buflen: Int): COpaquePointer? = memScoped { WSAAsyncGetServByName(hWnd?.getPointer(this), wMsg, name?.getPointer(this), proto?.getPointer(this), buf?.getPointer(this), buflen) }

fun WSAAsyncGetServByPort(hWnd: CPointer<*>?, wMsg: UInt, port: Int, proto: CPointer<*>?, buf: CPointer<*>?, buflen: Int): COpaquePointer? = proc(procs, 57, "WS2_32.dll", "WSAAsyncGetServByPort").toCPointer<CFunction<(Long, Int, Int, Long, Long, Int) -> Long>>()!!(address(hWnd), wMsg.toInt(), port, address(proto), address(buf), buflen).toCPointer<COpaque>()

fun WSAAsyncGetServByPort(hWnd: CValuesRef<*>?, wMsg: UInt, port: Int, proto: CValuesRef<*>?, buf: CValuesRef<*>?, buflen: Int): COpaquePointer? = memScoped { WSAAsyncGetServByPort(hWnd?.getPointer(this), wMsg, port, proto?.getPointer(this), buf?.getPointer(this), buflen) }

fun WSAAsyncGetProtoByName(hWnd: CPointer<*>?, wMsg: UInt, name: CPointer<*>?, buf: CPointer<*>?, buflen: Int): COpaquePointer? = proc(procs, 58, "WS2_32.dll", "WSAAsyncGetProtoByName").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Long>>()!!(address(hWnd), wMsg.toInt(), address(name), address(buf), buflen).toCPointer<COpaque>()

fun WSAAsyncGetProtoByName(hWnd: CValuesRef<*>?, wMsg: UInt, name: CValuesRef<*>?, buf: CValuesRef<*>?, buflen: Int): COpaquePointer? = memScoped { WSAAsyncGetProtoByName(hWnd?.getPointer(this), wMsg, name?.getPointer(this), buf?.getPointer(this), buflen) }

fun WSAAsyncGetProtoByNumber(hWnd: CPointer<*>?, wMsg: UInt, number: Int, buf: CPointer<*>?, buflen: Int): COpaquePointer? = proc(procs, 59, "WS2_32.dll", "WSAAsyncGetProtoByNumber").toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Long>>()!!(address(hWnd), wMsg.toInt(), number, address(buf), buflen).toCPointer<COpaque>()

fun WSAAsyncGetProtoByNumber(hWnd: CValuesRef<*>?, wMsg: UInt, number: Int, buf: CValuesRef<*>?, buflen: Int): COpaquePointer? = memScoped { WSAAsyncGetProtoByNumber(hWnd?.getPointer(this), wMsg, number, buf?.getPointer(this), buflen) }

fun WSAAsyncGetHostByName(hWnd: CPointer<*>?, wMsg: UInt, name: CPointer<*>?, buf: CPointer<*>?, buflen: Int): COpaquePointer? = proc(procs, 60, "WS2_32.dll", "WSAAsyncGetHostByName").toCPointer<CFunction<(Long, Int, Long, Long, Int) -> Long>>()!!(address(hWnd), wMsg.toInt(), address(name), address(buf), buflen).toCPointer<COpaque>()

fun WSAAsyncGetHostByName(hWnd: CValuesRef<*>?, wMsg: UInt, name: CValuesRef<*>?, buf: CValuesRef<*>?, buflen: Int): COpaquePointer? = memScoped { WSAAsyncGetHostByName(hWnd?.getPointer(this), wMsg, name?.getPointer(this), buf?.getPointer(this), buflen) }

fun WSAAsyncGetHostByAddr(hWnd: CPointer<*>?, wMsg: UInt, addr: CPointer<*>?, len: Int, type: Int, buf: CPointer<*>?, buflen: Int): COpaquePointer? = proc(procs, 61, "WS2_32.dll", "WSAAsyncGetHostByAddr").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Int) -> Long>>()!!(address(hWnd), wMsg.toInt(), address(addr), len, type, address(buf), buflen).toCPointer<COpaque>()

fun WSAAsyncGetHostByAddr(hWnd: CValuesRef<*>?, wMsg: UInt, addr: CValuesRef<*>?, len: Int, type: Int, buf: CValuesRef<*>?, buflen: Int): COpaquePointer? = memScoped { WSAAsyncGetHostByAddr(hWnd?.getPointer(this), wMsg, addr?.getPointer(this), len, type, buf?.getPointer(this), buflen) }

fun WSACancelAsyncRequest(hAsyncTaskHandle: CPointer<*>?): Int = proc(procs, 62, "WS2_32.dll", "WSACancelAsyncRequest").toCPointer<CFunction<(Long) -> Int>>()!!(address(hAsyncTaskHandle))

fun WSACancelAsyncRequest(hAsyncTaskHandle: CValuesRef<*>?): Int = memScoped { WSACancelAsyncRequest(hAsyncTaskHandle?.getPointer(this)) }

fun WSAAsyncSelect(s: ULong, hWnd: CPointer<*>?, wMsg: UInt, lEvent: Int): Int = proc(procs, 63, "WS2_32.dll", "WSAAsyncSelect").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(s.toLong(), address(hWnd), wMsg.toInt(), lEvent)

fun WSAAsyncSelect(s: ULong, hWnd: CValuesRef<*>?, wMsg: UInt, lEvent: Int): Int = memScoped { WSAAsyncSelect(s, hWnd?.getPointer(this), wMsg, lEvent) }

fun WSAAccept(s: ULong, addr: CPointer<*>?, addrlen: CPointer<*>?, lpfnCondition: CPointer<*>?, dwCallbackData: ULong): ULong = proc(procs, 64, "WS2_32.dll", "WSAAccept").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Long>>()!!(s.toLong(), address(addr), address(addrlen), address(lpfnCondition), dwCallbackData.toLong()).toULong()

fun WSAAccept(s: ULong, addr: CValuesRef<*>?, addrlen: CValuesRef<*>?, lpfnCondition: CValuesRef<*>?, dwCallbackData: ULong): ULong = memScoped { WSAAccept(s, addr?.getPointer(this), addrlen?.getPointer(this), lpfnCondition?.getPointer(this), dwCallbackData) }

fun WSACloseEvent(hEvent: Long): Int = proc(procs, 65, "WS2_32.dll", "WSACloseEvent").toCPointer<CFunction<(Long) -> Int>>()!!(hEvent)

fun WSAConnect(s: ULong, name: CPointer<*>?, namelen: Int, lpCallerData: CPointer<*>?, lpCalleeData: CPointer<*>?, lpSQOS: CPointer<*>?, lpGQOS: CPointer<*>?): Int = proc(procs, 66, "WS2_32.dll", "WSAConnect").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(s.toLong(), address(name), namelen, address(lpCallerData), address(lpCalleeData), address(lpSQOS), address(lpGQOS))

fun WSAConnect(s: ULong, name: CValuesRef<*>?, namelen: Int, lpCallerData: CValuesRef<*>?, lpCalleeData: CValuesRef<*>?, lpSQOS: CValuesRef<*>?, lpGQOS: CValuesRef<*>?): Int = memScoped { WSAConnect(s, name?.getPointer(this), namelen, lpCallerData?.getPointer(this), lpCalleeData?.getPointer(this), lpSQOS?.getPointer(this), lpGQOS?.getPointer(this)) }

fun WSAConnectByNameW(s: ULong, nodename: CPointer<*>?, servicename: CPointer<*>?, LocalAddressLength: CPointer<*>?, LocalAddress: CPointer<*>?, RemoteAddressLength: CPointer<*>?, RemoteAddress: CPointer<*>?, timeout: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 67, "WS2_32.dll", "WSAConnectByNameW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(s.toLong(), address(nodename), address(servicename), address(LocalAddressLength), address(LocalAddress), address(RemoteAddressLength), address(RemoteAddress), address(timeout), address(Reserved))

fun WSAConnectByNameW(s: ULong, nodename: CValuesRef<*>?, servicename: CValuesRef<*>?, LocalAddressLength: CValuesRef<*>?, LocalAddress: CValuesRef<*>?, RemoteAddressLength: CValuesRef<*>?, RemoteAddress: CValuesRef<*>?, timeout: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { WSAConnectByNameW(s, nodename?.getPointer(this), servicename?.getPointer(this), LocalAddressLength?.getPointer(this), LocalAddress?.getPointer(this), RemoteAddressLength?.getPointer(this), RemoteAddress?.getPointer(this), timeout?.getPointer(this), Reserved?.getPointer(this)) }

fun WSAConnectByNameA(s: ULong, nodename: CPointer<*>?, servicename: CPointer<*>?, LocalAddressLength: CPointer<*>?, LocalAddress: CPointer<*>?, RemoteAddressLength: CPointer<*>?, RemoteAddress: CPointer<*>?, timeout: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 68, "WS2_32.dll", "WSAConnectByNameA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(s.toLong(), address(nodename), address(servicename), address(LocalAddressLength), address(LocalAddress), address(RemoteAddressLength), address(RemoteAddress), address(timeout), address(Reserved))

fun WSAConnectByNameA(s: ULong, nodename: CValuesRef<*>?, servicename: CValuesRef<*>?, LocalAddressLength: CValuesRef<*>?, LocalAddress: CValuesRef<*>?, RemoteAddressLength: CValuesRef<*>?, RemoteAddress: CValuesRef<*>?, timeout: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { WSAConnectByNameA(s, nodename?.getPointer(this), servicename?.getPointer(this), LocalAddressLength?.getPointer(this), LocalAddress?.getPointer(this), RemoteAddressLength?.getPointer(this), RemoteAddress?.getPointer(this), timeout?.getPointer(this), Reserved?.getPointer(this)) }

fun WSAConnectByList(s: ULong, SocketAddress: CPointer<*>?, LocalAddressLength: CPointer<*>?, LocalAddress: CPointer<*>?, RemoteAddressLength: CPointer<*>?, RemoteAddress: CPointer<*>?, timeout: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 69, "WS2_32.dll", "WSAConnectByList").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(s.toLong(), address(SocketAddress), address(LocalAddressLength), address(LocalAddress), address(RemoteAddressLength), address(RemoteAddress), address(timeout), address(Reserved))

fun WSAConnectByList(s: ULong, SocketAddress: CValuesRef<*>?, LocalAddressLength: CValuesRef<*>?, LocalAddress: CValuesRef<*>?, RemoteAddressLength: CValuesRef<*>?, RemoteAddress: CValuesRef<*>?, timeout: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { WSAConnectByList(s, SocketAddress?.getPointer(this), LocalAddressLength?.getPointer(this), LocalAddress?.getPointer(this), RemoteAddressLength?.getPointer(this), RemoteAddress?.getPointer(this), timeout?.getPointer(this), Reserved?.getPointer(this)) }

fun WSACreateEvent(): Long = proc(procs, 70, "WS2_32.dll", "WSACreateEvent").toCPointer<CFunction<() -> Long>>()!!()

fun WSADuplicateSocketA(s: ULong, dwProcessId: UInt, lpProtocolInfo: CPointer<*>?): Int = proc(procs, 71, "WS2_32.dll", "WSADuplicateSocketA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(s.toLong(), dwProcessId.toInt(), address(lpProtocolInfo))

fun WSADuplicateSocketA(s: ULong, dwProcessId: UInt, lpProtocolInfo: CValuesRef<*>?): Int = memScoped { WSADuplicateSocketA(s, dwProcessId, lpProtocolInfo?.getPointer(this)) }

fun WSADuplicateSocketW(s: ULong, dwProcessId: UInt, lpProtocolInfo: CPointer<*>?): Int = proc(procs, 72, "WS2_32.dll", "WSADuplicateSocketW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(s.toLong(), dwProcessId.toInt(), address(lpProtocolInfo))

fun WSADuplicateSocketW(s: ULong, dwProcessId: UInt, lpProtocolInfo: CValuesRef<*>?): Int = memScoped { WSADuplicateSocketW(s, dwProcessId, lpProtocolInfo?.getPointer(this)) }

fun WSAEnumNetworkEvents(s: ULong, hEventObject: Long, lpNetworkEvents: CPointer<*>?): Int = proc(procs, 73, "WS2_32.dll", "WSAEnumNetworkEvents").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(s.toLong(), hEventObject, address(lpNetworkEvents))

fun WSAEnumNetworkEvents(s: ULong, hEventObject: Long, lpNetworkEvents: CValuesRef<*>?): Int = memScoped { WSAEnumNetworkEvents(s, hEventObject, lpNetworkEvents?.getPointer(this)) }

fun WSAEnumProtocolsA(lpiProtocols: CPointer<*>?, lpProtocolBuffer: CPointer<*>?, lpdwBufferLength: CPointer<*>?): Int = proc(procs, 74, "WS2_32.dll", "WSAEnumProtocolsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpiProtocols), address(lpProtocolBuffer), address(lpdwBufferLength))

fun WSAEnumProtocolsA(lpiProtocols: CValuesRef<*>?, lpProtocolBuffer: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?): Int = memScoped { WSAEnumProtocolsA(lpiProtocols?.getPointer(this), lpProtocolBuffer?.getPointer(this), lpdwBufferLength?.getPointer(this)) }

fun WSAEnumProtocolsW(lpiProtocols: CPointer<*>?, lpProtocolBuffer: CPointer<*>?, lpdwBufferLength: CPointer<*>?): Int = proc(procs, 75, "WS2_32.dll", "WSAEnumProtocolsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpiProtocols), address(lpProtocolBuffer), address(lpdwBufferLength))

fun WSAEnumProtocolsW(lpiProtocols: CValuesRef<*>?, lpProtocolBuffer: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?): Int = memScoped { WSAEnumProtocolsW(lpiProtocols?.getPointer(this), lpProtocolBuffer?.getPointer(this), lpdwBufferLength?.getPointer(this)) }

fun WSAEventSelect(s: ULong, hEventObject: Long, lNetworkEvents: Int): Int = proc(procs, 76, "WS2_32.dll", "WSAEventSelect").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(s.toLong(), hEventObject, lNetworkEvents)

fun WSAGetOverlappedResult(s: ULong, lpOverlapped: CPointer<*>?, lpcbTransfer: CPointer<*>?, fWait: Int, lpdwFlags: CPointer<*>?): Int = proc(procs, 77, "WS2_32.dll", "WSAGetOverlappedResult").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(s.toLong(), address(lpOverlapped), address(lpcbTransfer), fWait, address(lpdwFlags))

fun WSAGetOverlappedResult(s: ULong, lpOverlapped: CValuesRef<*>?, lpcbTransfer: CValuesRef<*>?, fWait: Int, lpdwFlags: CValuesRef<*>?): Int = memScoped { WSAGetOverlappedResult(s, lpOverlapped?.getPointer(this), lpcbTransfer?.getPointer(this), fWait, lpdwFlags?.getPointer(this)) }

fun WSAGetQOSByName(s: ULong, lpQOSName: CPointer<*>?, lpQOS: CPointer<*>?): Int = proc(procs, 78, "WS2_32.dll", "WSAGetQOSByName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(s.toLong(), address(lpQOSName), address(lpQOS))

fun WSAGetQOSByName(s: ULong, lpQOSName: CValuesRef<*>?, lpQOS: CValuesRef<*>?): Int = memScoped { WSAGetQOSByName(s, lpQOSName?.getPointer(this), lpQOS?.getPointer(this)) }

fun WSAHtonl(s: ULong, hostlong: UInt, lpnetlong: CPointer<*>?): Int = proc(procs, 79, "WS2_32.dll", "WSAHtonl").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(s.toLong(), hostlong.toInt(), address(lpnetlong))

fun WSAHtonl(s: ULong, hostlong: UInt, lpnetlong: CValuesRef<*>?): Int = memScoped { WSAHtonl(s, hostlong, lpnetlong?.getPointer(this)) }

fun WSAHtons(s: ULong, hostshort: UShort, lpnetshort: CPointer<*>?): Int = proc(procs, 80, "WS2_32.dll", "WSAHtons").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(s.toLong(), hostshort.toInt(), address(lpnetshort))

fun WSAHtons(s: ULong, hostshort: UShort, lpnetshort: CValuesRef<*>?): Int = memScoped { WSAHtons(s, hostshort, lpnetshort?.getPointer(this)) }

fun WSAIoctl(s: ULong, dwIoControlCode: UInt, lpvInBuffer: CPointer<*>?, cbInBuffer: UInt, lpvOutBuffer: CPointer<*>?, cbOutBuffer: UInt, lpcbBytesReturned: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?): Int = proc(procs, 81, "WS2_32.dll", "WSAIoctl").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(s.toLong(), dwIoControlCode.toInt(), address(lpvInBuffer), cbInBuffer.toInt(), address(lpvOutBuffer), cbOutBuffer.toInt(), address(lpcbBytesReturned), address(lpOverlapped), address(lpCompletionRoutine))

fun WSAIoctl(s: ULong, dwIoControlCode: UInt, lpvInBuffer: CValuesRef<*>?, cbInBuffer: UInt, lpvOutBuffer: CValuesRef<*>?, cbOutBuffer: UInt, lpcbBytesReturned: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?): Int = memScoped { WSAIoctl(s, dwIoControlCode, lpvInBuffer?.getPointer(this), cbInBuffer, lpvOutBuffer?.getPointer(this), cbOutBuffer, lpcbBytesReturned?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this)) }

fun WSAJoinLeaf(s: ULong, name: CPointer<*>?, namelen: Int, lpCallerData: CPointer<*>?, lpCalleeData: CPointer<*>?, lpSQOS: CPointer<*>?, lpGQOS: CPointer<*>?, dwFlags: UInt): ULong = proc(procs, 82, "WS2_32.dll", "WSAJoinLeaf").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Int) -> Long>>()!!(s.toLong(), address(name), namelen, address(lpCallerData), address(lpCalleeData), address(lpSQOS), address(lpGQOS), dwFlags.toInt()).toULong()

fun WSAJoinLeaf(s: ULong, name: CValuesRef<*>?, namelen: Int, lpCallerData: CValuesRef<*>?, lpCalleeData: CValuesRef<*>?, lpSQOS: CValuesRef<*>?, lpGQOS: CValuesRef<*>?, dwFlags: UInt): ULong = memScoped { WSAJoinLeaf(s, name?.getPointer(this), namelen, lpCallerData?.getPointer(this), lpCalleeData?.getPointer(this), lpSQOS?.getPointer(this), lpGQOS?.getPointer(this), dwFlags) }

fun WSANtohl(s: ULong, netlong: UInt, lphostlong: CPointer<*>?): Int = proc(procs, 83, "WS2_32.dll", "WSANtohl").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(s.toLong(), netlong.toInt(), address(lphostlong))

fun WSANtohl(s: ULong, netlong: UInt, lphostlong: CValuesRef<*>?): Int = memScoped { WSANtohl(s, netlong, lphostlong?.getPointer(this)) }

fun WSANtohs(s: ULong, netshort: UShort, lphostshort: CPointer<*>?): Int = proc(procs, 84, "WS2_32.dll", "WSANtohs").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(s.toLong(), netshort.toInt(), address(lphostshort))

fun WSANtohs(s: ULong, netshort: UShort, lphostshort: CValuesRef<*>?): Int = memScoped { WSANtohs(s, netshort, lphostshort?.getPointer(this)) }

fun WSARecv(s: ULong, lpBuffers: CPointer<*>?, dwBufferCount: UInt, lpNumberOfBytesRecvd: CPointer<*>?, lpFlags: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?): Int = proc(procs, 85, "WS2_32.dll", "WSARecv").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(s.toLong(), address(lpBuffers), dwBufferCount.toInt(), address(lpNumberOfBytesRecvd), address(lpFlags), address(lpOverlapped), address(lpCompletionRoutine))

fun WSARecv(s: ULong, lpBuffers: CValuesRef<*>?, dwBufferCount: UInt, lpNumberOfBytesRecvd: CValuesRef<*>?, lpFlags: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?): Int = memScoped { WSARecv(s, lpBuffers?.getPointer(this), dwBufferCount, lpNumberOfBytesRecvd?.getPointer(this), lpFlags?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this)) }

fun WSARecvDisconnect(s: ULong, lpInboundDisconnectData: CPointer<*>?): Int = proc(procs, 86, "WS2_32.dll", "WSARecvDisconnect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(s.toLong(), address(lpInboundDisconnectData))

fun WSARecvDisconnect(s: ULong, lpInboundDisconnectData: CValuesRef<*>?): Int = memScoped { WSARecvDisconnect(s, lpInboundDisconnectData?.getPointer(this)) }

fun WSARecvFrom(s: ULong, lpBuffers: CPointer<*>?, dwBufferCount: UInt, lpNumberOfBytesRecvd: CPointer<*>?, lpFlags: CPointer<*>?, lpFrom: CPointer<*>?, lpFromlen: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?): Int = proc(procs, 87, "WS2_32.dll", "WSARecvFrom").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(s.toLong(), address(lpBuffers), dwBufferCount.toInt(), address(lpNumberOfBytesRecvd), address(lpFlags), address(lpFrom), address(lpFromlen), address(lpOverlapped), address(lpCompletionRoutine))

fun WSARecvFrom(s: ULong, lpBuffers: CValuesRef<*>?, dwBufferCount: UInt, lpNumberOfBytesRecvd: CValuesRef<*>?, lpFlags: CValuesRef<*>?, lpFrom: CValuesRef<*>?, lpFromlen: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?): Int = memScoped { WSARecvFrom(s, lpBuffers?.getPointer(this), dwBufferCount, lpNumberOfBytesRecvd?.getPointer(this), lpFlags?.getPointer(this), lpFrom?.getPointer(this), lpFromlen?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this)) }

fun WSAResetEvent(hEvent: Long): Int = proc(procs, 88, "WS2_32.dll", "WSAResetEvent").toCPointer<CFunction<(Long) -> Int>>()!!(hEvent)

fun WSASend(s: ULong, lpBuffers: CPointer<*>?, dwBufferCount: UInt, lpNumberOfBytesSent: CPointer<*>?, dwFlags: UInt, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?): Int = proc(procs, 89, "WS2_32.dll", "WSASend").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(s.toLong(), address(lpBuffers), dwBufferCount.toInt(), address(lpNumberOfBytesSent), dwFlags.toInt(), address(lpOverlapped), address(lpCompletionRoutine))

fun WSASend(s: ULong, lpBuffers: CValuesRef<*>?, dwBufferCount: UInt, lpNumberOfBytesSent: CValuesRef<*>?, dwFlags: UInt, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?): Int = memScoped { WSASend(s, lpBuffers?.getPointer(this), dwBufferCount, lpNumberOfBytesSent?.getPointer(this), dwFlags, lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this)) }

fun WSASendMsg(Handle: ULong, lpMsg: CPointer<*>?, dwFlags: UInt, lpNumberOfBytesSent: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?): Int = proc(procs, 90, "WS2_32.dll", "WSASendMsg").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long) -> Int>>()!!(Handle.toLong(), address(lpMsg), dwFlags.toInt(), address(lpNumberOfBytesSent), address(lpOverlapped), address(lpCompletionRoutine))

fun WSASendMsg(Handle: ULong, lpMsg: CValuesRef<*>?, dwFlags: UInt, lpNumberOfBytesSent: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?): Int = memScoped { WSASendMsg(Handle, lpMsg?.getPointer(this), dwFlags, lpNumberOfBytesSent?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this)) }

fun WSASendDisconnect(s: ULong, lpOutboundDisconnectData: CPointer<*>?): Int = proc(procs, 91, "WS2_32.dll", "WSASendDisconnect").toCPointer<CFunction<(Long, Long) -> Int>>()!!(s.toLong(), address(lpOutboundDisconnectData))

fun WSASendDisconnect(s: ULong, lpOutboundDisconnectData: CValuesRef<*>?): Int = memScoped { WSASendDisconnect(s, lpOutboundDisconnectData?.getPointer(this)) }

fun WSASendTo(s: ULong, lpBuffers: CPointer<*>?, dwBufferCount: UInt, lpNumberOfBytesSent: CPointer<*>?, dwFlags: UInt, lpTo: CPointer<*>?, iTolen: Int, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?): Int = proc(procs, 92, "WS2_32.dll", "WSASendTo").toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(s.toLong(), address(lpBuffers), dwBufferCount.toInt(), address(lpNumberOfBytesSent), dwFlags.toInt(), address(lpTo), iTolen, address(lpOverlapped), address(lpCompletionRoutine))

fun WSASendTo(s: ULong, lpBuffers: CValuesRef<*>?, dwBufferCount: UInt, lpNumberOfBytesSent: CValuesRef<*>?, dwFlags: UInt, lpTo: CValuesRef<*>?, iTolen: Int, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?): Int = memScoped { WSASendTo(s, lpBuffers?.getPointer(this), dwBufferCount, lpNumberOfBytesSent?.getPointer(this), dwFlags, lpTo?.getPointer(this), iTolen, lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this)) }

fun WSASetEvent(hEvent: Long): Int = proc(procs, 93, "WS2_32.dll", "WSASetEvent").toCPointer<CFunction<(Long) -> Int>>()!!(hEvent)

fun WSASocketA(af: Int, type: Int, protocol: Int, lpProtocolInfo: CPointer<*>?, g: UInt, dwFlags: UInt): ULong = proc(procs, 94, "WS2_32.dll", "WSASocketA").toCPointer<CFunction<(Int, Int, Int, Long, Int, Int) -> Long>>()!!(af, type, protocol, address(lpProtocolInfo), g.toInt(), dwFlags.toInt()).toULong()

fun WSASocketA(af: Int, type: Int, protocol: Int, lpProtocolInfo: CValuesRef<*>?, g: UInt, dwFlags: UInt): ULong = memScoped { WSASocketA(af, type, protocol, lpProtocolInfo?.getPointer(this), g, dwFlags) }

fun WSASocketW(af: Int, type: Int, protocol: Int, lpProtocolInfo: CPointer<*>?, g: UInt, dwFlags: UInt): ULong = proc(procs, 95, "WS2_32.dll", "WSASocketW").toCPointer<CFunction<(Int, Int, Int, Long, Int, Int) -> Long>>()!!(af, type, protocol, address(lpProtocolInfo), g.toInt(), dwFlags.toInt()).toULong()

fun WSASocketW(af: Int, type: Int, protocol: Int, lpProtocolInfo: CValuesRef<*>?, g: UInt, dwFlags: UInt): ULong = memScoped { WSASocketW(af, type, protocol, lpProtocolInfo?.getPointer(this), g, dwFlags) }

fun WSAWaitForMultipleEvents(cEvents: UInt, lphEvents: CPointer<*>?, fWaitAll: Int, dwTimeout: UInt, fAlertable: Int): UInt = proc(procs, 96, "WS2_32.dll", "WSAWaitForMultipleEvents").toCPointer<CFunction<(Int, Long, Int, Int, Int) -> Int>>()!!(cEvents.toInt(), address(lphEvents), fWaitAll, dwTimeout.toInt(), fAlertable).toUInt()

fun WSAWaitForMultipleEvents(cEvents: UInt, lphEvents: CValuesRef<*>?, fWaitAll: Int, dwTimeout: UInt, fAlertable: Int): UInt = memScoped { WSAWaitForMultipleEvents(cEvents, lphEvents?.getPointer(this), fWaitAll, dwTimeout, fAlertable) }

fun WSAAddressToStringA(lpsaAddress: CPointer<*>?, dwAddressLength: UInt, lpProtocolInfo: CPointer<*>?, lpszAddressString: CPointer<*>?, lpdwAddressStringLength: CPointer<*>?): Int = proc(procs, 97, "WS2_32.dll", "WSAAddressToStringA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(lpsaAddress), dwAddressLength.toInt(), address(lpProtocolInfo), address(lpszAddressString), address(lpdwAddressStringLength))

fun WSAAddressToStringA(lpsaAddress: CValuesRef<*>?, dwAddressLength: UInt, lpProtocolInfo: CValuesRef<*>?, lpszAddressString: CValuesRef<*>?, lpdwAddressStringLength: CValuesRef<*>?): Int = memScoped { WSAAddressToStringA(lpsaAddress?.getPointer(this), dwAddressLength, lpProtocolInfo?.getPointer(this), lpszAddressString?.getPointer(this), lpdwAddressStringLength?.getPointer(this)) }

fun WSAAddressToStringW(lpsaAddress: CPointer<*>?, dwAddressLength: UInt, lpProtocolInfo: CPointer<*>?, lpszAddressString: CPointer<*>?, lpdwAddressStringLength: CPointer<*>?): Int = proc(procs, 98, "WS2_32.dll", "WSAAddressToStringW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(lpsaAddress), dwAddressLength.toInt(), address(lpProtocolInfo), address(lpszAddressString), address(lpdwAddressStringLength))

fun WSAAddressToStringW(lpsaAddress: CValuesRef<*>?, dwAddressLength: UInt, lpProtocolInfo: CValuesRef<*>?, lpszAddressString: CValuesRef<*>?, lpdwAddressStringLength: CValuesRef<*>?): Int = memScoped { WSAAddressToStringW(lpsaAddress?.getPointer(this), dwAddressLength, lpProtocolInfo?.getPointer(this), lpszAddressString?.getPointer(this), lpdwAddressStringLength?.getPointer(this)) }

fun WSAStringToAddressA(AddressString: CPointer<*>?, AddressFamily: Int, lpProtocolInfo: CPointer<*>?, lpAddress: CPointer<*>?, lpAddressLength: CPointer<*>?): Int = proc(procs, 99, "WS2_32.dll", "WSAStringToAddressA").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(AddressString), AddressFamily, address(lpProtocolInfo), address(lpAddress), address(lpAddressLength))

fun WSAStringToAddressA(AddressString: CValuesRef<*>?, AddressFamily: Int, lpProtocolInfo: CValuesRef<*>?, lpAddress: CValuesRef<*>?, lpAddressLength: CValuesRef<*>?): Int = memScoped { WSAStringToAddressA(AddressString?.getPointer(this), AddressFamily, lpProtocolInfo?.getPointer(this), lpAddress?.getPointer(this), lpAddressLength?.getPointer(this)) }

fun WSAStringToAddressW(AddressString: CPointer<*>?, AddressFamily: Int, lpProtocolInfo: CPointer<*>?, lpAddress: CPointer<*>?, lpAddressLength: CPointer<*>?): Int = proc(procs, 100, "WS2_32.dll", "WSAStringToAddressW").toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(AddressString), AddressFamily, address(lpProtocolInfo), address(lpAddress), address(lpAddressLength))

fun WSAStringToAddressW(AddressString: CValuesRef<*>?, AddressFamily: Int, lpProtocolInfo: CValuesRef<*>?, lpAddress: CValuesRef<*>?, lpAddressLength: CValuesRef<*>?): Int = memScoped { WSAStringToAddressW(AddressString?.getPointer(this), AddressFamily, lpProtocolInfo?.getPointer(this), lpAddress?.getPointer(this), lpAddressLength?.getPointer(this)) }

fun WSALookupServiceBeginA(lpqsRestrictions: CPointer<*>?, dwControlFlags: UInt, lphLookup: CPointer<*>?): Int = proc(procs, 101, "WS2_32.dll", "WSALookupServiceBeginA").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpqsRestrictions), dwControlFlags.toInt(), address(lphLookup))

fun WSALookupServiceBeginA(lpqsRestrictions: CValuesRef<*>?, dwControlFlags: UInt, lphLookup: CValuesRef<*>?): Int = memScoped { WSALookupServiceBeginA(lpqsRestrictions?.getPointer(this), dwControlFlags, lphLookup?.getPointer(this)) }

fun WSALookupServiceBeginW(lpqsRestrictions: CPointer<*>?, dwControlFlags: UInt, lphLookup: CPointer<*>?): Int = proc(procs, 102, "WS2_32.dll", "WSALookupServiceBeginW").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpqsRestrictions), dwControlFlags.toInt(), address(lphLookup))

fun WSALookupServiceBeginW(lpqsRestrictions: CValuesRef<*>?, dwControlFlags: UInt, lphLookup: CValuesRef<*>?): Int = memScoped { WSALookupServiceBeginW(lpqsRestrictions?.getPointer(this), dwControlFlags, lphLookup?.getPointer(this)) }

fun WSALookupServiceNextA(hLookup: CPointer<*>?, dwControlFlags: UInt, lpdwBufferLength: CPointer<*>?, lpqsResults: CPointer<*>?): Int = proc(procs, 103, "WS2_32.dll", "WSALookupServiceNextA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hLookup), dwControlFlags.toInt(), address(lpdwBufferLength), address(lpqsResults))

fun WSALookupServiceNextA(hLookup: CValuesRef<*>?, dwControlFlags: UInt, lpdwBufferLength: CValuesRef<*>?, lpqsResults: CValuesRef<*>?): Int = memScoped { WSALookupServiceNextA(hLookup?.getPointer(this), dwControlFlags, lpdwBufferLength?.getPointer(this), lpqsResults?.getPointer(this)) }

fun WSALookupServiceNextW(hLookup: CPointer<*>?, dwControlFlags: UInt, lpdwBufferLength: CPointer<*>?, lpqsResults: CPointer<*>?): Int = proc(procs, 104, "WS2_32.dll", "WSALookupServiceNextW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hLookup), dwControlFlags.toInt(), address(lpdwBufferLength), address(lpqsResults))

fun WSALookupServiceNextW(hLookup: CValuesRef<*>?, dwControlFlags: UInt, lpdwBufferLength: CValuesRef<*>?, lpqsResults: CValuesRef<*>?): Int = memScoped { WSALookupServiceNextW(hLookup?.getPointer(this), dwControlFlags, lpdwBufferLength?.getPointer(this), lpqsResults?.getPointer(this)) }

fun WSANSPIoctl(hLookup: CPointer<*>?, dwControlCode: UInt, lpvInBuffer: CPointer<*>?, cbInBuffer: UInt, lpvOutBuffer: CPointer<*>?, cbOutBuffer: UInt, lpcbBytesReturned: CPointer<*>?, lpCompletion: CPointer<*>?): Int = proc(procs, 105, "WS2_32.dll", "WSANSPIoctl").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(hLookup), dwControlCode.toInt(), address(lpvInBuffer), cbInBuffer.toInt(), address(lpvOutBuffer), cbOutBuffer.toInt(), address(lpcbBytesReturned), address(lpCompletion))

fun WSANSPIoctl(hLookup: CValuesRef<*>?, dwControlCode: UInt, lpvInBuffer: CValuesRef<*>?, cbInBuffer: UInt, lpvOutBuffer: CValuesRef<*>?, cbOutBuffer: UInt, lpcbBytesReturned: CValuesRef<*>?, lpCompletion: CValuesRef<*>?): Int = memScoped { WSANSPIoctl(hLookup?.getPointer(this), dwControlCode, lpvInBuffer?.getPointer(this), cbInBuffer, lpvOutBuffer?.getPointer(this), cbOutBuffer, lpcbBytesReturned?.getPointer(this), lpCompletion?.getPointer(this)) }

fun WSALookupServiceEnd(hLookup: CPointer<*>?): Int = proc(procs, 106, "WS2_32.dll", "WSALookupServiceEnd").toCPointer<CFunction<(Long) -> Int>>()!!(address(hLookup))

fun WSALookupServiceEnd(hLookup: CValuesRef<*>?): Int = memScoped { WSALookupServiceEnd(hLookup?.getPointer(this)) }

fun WSAInstallServiceClassA(lpServiceClassInfo: CPointer<*>?): Int = proc(procs, 107, "WS2_32.dll", "WSAInstallServiceClassA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpServiceClassInfo))

fun WSAInstallServiceClassA(lpServiceClassInfo: CValuesRef<*>?): Int = memScoped { WSAInstallServiceClassA(lpServiceClassInfo?.getPointer(this)) }

fun WSAInstallServiceClassW(lpServiceClassInfo: CPointer<*>?): Int = proc(procs, 108, "WS2_32.dll", "WSAInstallServiceClassW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpServiceClassInfo))

fun WSAInstallServiceClassW(lpServiceClassInfo: CValuesRef<*>?): Int = memScoped { WSAInstallServiceClassW(lpServiceClassInfo?.getPointer(this)) }

fun WSARemoveServiceClass(lpServiceClassId: CPointer<*>?): Int = proc(procs, 109, "WS2_32.dll", "WSARemoveServiceClass").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpServiceClassId))

fun WSARemoveServiceClass(lpServiceClassId: CValuesRef<*>?): Int = memScoped { WSARemoveServiceClass(lpServiceClassId?.getPointer(this)) }

fun WSAGetServiceClassInfoA(lpProviderId: CPointer<*>?, lpServiceClassId: CPointer<*>?, lpdwBufSize: CPointer<*>?, lpServiceClassInfo: CPointer<*>?): Int = proc(procs, 110, "WS2_32.dll", "WSAGetServiceClassInfoA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpProviderId), address(lpServiceClassId), address(lpdwBufSize), address(lpServiceClassInfo))

fun WSAGetServiceClassInfoA(lpProviderId: CValuesRef<*>?, lpServiceClassId: CValuesRef<*>?, lpdwBufSize: CValuesRef<*>?, lpServiceClassInfo: CValuesRef<*>?): Int = memScoped { WSAGetServiceClassInfoA(lpProviderId?.getPointer(this), lpServiceClassId?.getPointer(this), lpdwBufSize?.getPointer(this), lpServiceClassInfo?.getPointer(this)) }

fun WSAGetServiceClassInfoW(lpProviderId: CPointer<*>?, lpServiceClassId: CPointer<*>?, lpdwBufSize: CPointer<*>?, lpServiceClassInfo: CPointer<*>?): Int = proc(procs, 111, "WS2_32.dll", "WSAGetServiceClassInfoW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpProviderId), address(lpServiceClassId), address(lpdwBufSize), address(lpServiceClassInfo))

fun WSAGetServiceClassInfoW(lpProviderId: CValuesRef<*>?, lpServiceClassId: CValuesRef<*>?, lpdwBufSize: CValuesRef<*>?, lpServiceClassInfo: CValuesRef<*>?): Int = memScoped { WSAGetServiceClassInfoW(lpProviderId?.getPointer(this), lpServiceClassId?.getPointer(this), lpdwBufSize?.getPointer(this), lpServiceClassInfo?.getPointer(this)) }

fun WSAEnumNameSpaceProvidersA(lpdwBufferLength: CPointer<*>?, lpnspBuffer: CPointer<*>?): Int = proc(procs, 112, "WS2_32.dll", "WSAEnumNameSpaceProvidersA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpdwBufferLength), address(lpnspBuffer))

fun WSAEnumNameSpaceProvidersA(lpdwBufferLength: CValuesRef<*>?, lpnspBuffer: CValuesRef<*>?): Int = memScoped { WSAEnumNameSpaceProvidersA(lpdwBufferLength?.getPointer(this), lpnspBuffer?.getPointer(this)) }

fun WSAEnumNameSpaceProvidersW(lpdwBufferLength: CPointer<*>?, lpnspBuffer: CPointer<*>?): Int = proc(procs, 113, "WS2_32.dll", "WSAEnumNameSpaceProvidersW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpdwBufferLength), address(lpnspBuffer))

fun WSAEnumNameSpaceProvidersW(lpdwBufferLength: CValuesRef<*>?, lpnspBuffer: CValuesRef<*>?): Int = memScoped { WSAEnumNameSpaceProvidersW(lpdwBufferLength?.getPointer(this), lpnspBuffer?.getPointer(this)) }

fun WSAEnumNameSpaceProvidersExA(lpdwBufferLength: CPointer<*>?, lpnspBuffer: CPointer<*>?): Int = proc(procs, 114, "WS2_32.dll", "WSAEnumNameSpaceProvidersExA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpdwBufferLength), address(lpnspBuffer))

fun WSAEnumNameSpaceProvidersExA(lpdwBufferLength: CValuesRef<*>?, lpnspBuffer: CValuesRef<*>?): Int = memScoped { WSAEnumNameSpaceProvidersExA(lpdwBufferLength?.getPointer(this), lpnspBuffer?.getPointer(this)) }

fun WSAEnumNameSpaceProvidersExW(lpdwBufferLength: CPointer<*>?, lpnspBuffer: CPointer<*>?): Int = proc(procs, 115, "WS2_32.dll", "WSAEnumNameSpaceProvidersExW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpdwBufferLength), address(lpnspBuffer))

fun WSAEnumNameSpaceProvidersExW(lpdwBufferLength: CValuesRef<*>?, lpnspBuffer: CValuesRef<*>?): Int = memScoped { WSAEnumNameSpaceProvidersExW(lpdwBufferLength?.getPointer(this), lpnspBuffer?.getPointer(this)) }

fun WSAGetServiceClassNameByClassIdA(lpServiceClassId: CPointer<*>?, lpszServiceClassName: CPointer<*>?, lpdwBufferLength: CPointer<*>?): Int = proc(procs, 116, "WS2_32.dll", "WSAGetServiceClassNameByClassIdA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpServiceClassId), address(lpszServiceClassName), address(lpdwBufferLength))

fun WSAGetServiceClassNameByClassIdA(lpServiceClassId: CValuesRef<*>?, lpszServiceClassName: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?): Int = memScoped { WSAGetServiceClassNameByClassIdA(lpServiceClassId?.getPointer(this), lpszServiceClassName?.getPointer(this), lpdwBufferLength?.getPointer(this)) }

fun WSAGetServiceClassNameByClassIdW(lpServiceClassId: CPointer<*>?, lpszServiceClassName: CPointer<*>?, lpdwBufferLength: CPointer<*>?): Int = proc(procs, 117, "WS2_32.dll", "WSAGetServiceClassNameByClassIdW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpServiceClassId), address(lpszServiceClassName), address(lpdwBufferLength))

fun WSAGetServiceClassNameByClassIdW(lpServiceClassId: CValuesRef<*>?, lpszServiceClassName: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?): Int = memScoped { WSAGetServiceClassNameByClassIdW(lpServiceClassId?.getPointer(this), lpszServiceClassName?.getPointer(this), lpdwBufferLength?.getPointer(this)) }

fun WSASetServiceA(lpqsRegInfo: CPointer<*>?, essoperation: Int, dwControlFlags: UInt): Int = proc(procs, 118, "WS2_32.dll", "WSASetServiceA").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpqsRegInfo), essoperation, dwControlFlags.toInt())

fun WSASetServiceA(lpqsRegInfo: CValuesRef<*>?, essoperation: Int, dwControlFlags: UInt): Int = memScoped { WSASetServiceA(lpqsRegInfo?.getPointer(this), essoperation, dwControlFlags) }

fun WSASetServiceW(lpqsRegInfo: CPointer<*>?, essoperation: Int, dwControlFlags: UInt): Int = proc(procs, 119, "WS2_32.dll", "WSASetServiceW").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpqsRegInfo), essoperation, dwControlFlags.toInt())

fun WSASetServiceW(lpqsRegInfo: CValuesRef<*>?, essoperation: Int, dwControlFlags: UInt): Int = memScoped { WSASetServiceW(lpqsRegInfo?.getPointer(this), essoperation, dwControlFlags) }

fun WSAProviderConfigChange(lpNotificationHandle: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?): Int = proc(procs, 120, "WS2_32.dll", "WSAProviderConfigChange").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpNotificationHandle), address(lpOverlapped), address(lpCompletionRoutine))

fun WSAProviderConfigChange(lpNotificationHandle: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?): Int = memScoped { WSAProviderConfigChange(lpNotificationHandle?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this)) }

fun WSAPoll(fdArray: CPointer<*>?, fds: UInt, timeout: Int): Int = proc(procs, 121, "WS2_32.dll", "WSAPoll").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(fdArray), fds.toInt(), timeout)

fun WSAPoll(fdArray: CValuesRef<*>?, fds: UInt, timeout: Int): Int = memScoped { WSAPoll(fdArray?.getPointer(this), fds, timeout) }

fun ProcessSocketNotifications(completionPort: CPointer<*>?, registrationCount: UInt, registrationInfos: CPointer<*>?, timeoutMs: UInt, completionCount: UInt, completionPortEntries: CPointer<*>?, receivedEntryCount: CPointer<*>?): UInt = proc(procs, 122, "WS2_32.dll", "ProcessSocketNotifications").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(completionPort), registrationCount.toInt(), address(registrationInfos), timeoutMs.toInt(), completionCount.toInt(), address(completionPortEntries), address(receivedEntryCount)).toUInt()

fun ProcessSocketNotifications(completionPort: CValuesRef<*>?, registrationCount: UInt, registrationInfos: CValuesRef<*>?, timeoutMs: UInt, completionCount: UInt, completionPortEntries: CValuesRef<*>?, receivedEntryCount: CValuesRef<*>?): UInt = memScoped { ProcessSocketNotifications(completionPort?.getPointer(this), registrationCount, registrationInfos?.getPointer(this), timeoutMs, completionCount, completionPortEntries?.getPointer(this), receivedEntryCount?.getPointer(this)) }

fun RtlIpv4AddressToStringA(Addr: CPointer<*>?, S: CPointer<*>?): COpaquePointer? = proc(procs, 123, "ntdll.dll", "RtlIpv4AddressToStringA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(Addr), address(S)).toCPointer<COpaque>()

fun RtlIpv4AddressToStringA(Addr: CValuesRef<*>?, S: CValuesRef<*>?): COpaquePointer? = memScoped { RtlIpv4AddressToStringA(Addr?.getPointer(this), S?.getPointer(this)) }

fun RtlIpv4AddressToStringExA(Address: CPointer<*>?, Port: UShort, AddressString: CPointer<*>?, AddressStringLength: CPointer<*>?): Int = proc(procs, 124, "ntdll.dll", "RtlIpv4AddressToStringExA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Address), Port.toInt(), address(AddressString), address(AddressStringLength))

fun RtlIpv4AddressToStringExA(Address: CValuesRef<*>?, Port: UShort, AddressString: CValuesRef<*>?, AddressStringLength: CValuesRef<*>?): Int = memScoped { RtlIpv4AddressToStringExA(Address?.getPointer(this), Port, AddressString?.getPointer(this), AddressStringLength?.getPointer(this)) }

fun RtlIpv4AddressToStringW(Addr: CPointer<*>?, S: CPointer<*>?): COpaquePointer? = proc(procs, 125, "ntdll.dll", "RtlIpv4AddressToStringW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(Addr), address(S)).toCPointer<COpaque>()

fun RtlIpv4AddressToStringW(Addr: CValuesRef<*>?, S: CValuesRef<*>?): COpaquePointer? = memScoped { RtlIpv4AddressToStringW(Addr?.getPointer(this), S?.getPointer(this)) }

fun RtlIpv4AddressToStringExW(Address: CPointer<*>?, Port: UShort, AddressString: CPointer<*>?, AddressStringLength: CPointer<*>?): Int = proc(procs, 126, "ntdll.dll", "RtlIpv4AddressToStringExW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(Address), Port.toInt(), address(AddressString), address(AddressStringLength))

fun RtlIpv4AddressToStringExW(Address: CValuesRef<*>?, Port: UShort, AddressString: CValuesRef<*>?, AddressStringLength: CValuesRef<*>?): Int = memScoped { RtlIpv4AddressToStringExW(Address?.getPointer(this), Port, AddressString?.getPointer(this), AddressStringLength?.getPointer(this)) }

fun RtlIpv4StringToAddressA(S: CPointer<*>?, Strict: UByte, Terminator: CPointer<*>?, Addr: CPointer<*>?): Int = proc(procs, 127, "ntdll.dll", "RtlIpv4StringToAddressA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(S), Strict.toInt(), address(Terminator), address(Addr))

fun RtlIpv4StringToAddressA(S: CValuesRef<*>?, Strict: UByte, Terminator: CValuesRef<*>?, Addr: CValuesRef<*>?): Int = memScoped { RtlIpv4StringToAddressA(S?.getPointer(this), Strict, Terminator?.getPointer(this), Addr?.getPointer(this)) }

fun RtlIpv4StringToAddressExA(AddressString: CPointer<*>?, Strict: UByte, Address: CPointer<*>?, Port: CPointer<*>?): Int = proc(procs, 128, "ntdll.dll", "RtlIpv4StringToAddressExA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(AddressString), Strict.toInt(), address(Address), address(Port))

fun RtlIpv4StringToAddressExA(AddressString: CValuesRef<*>?, Strict: UByte, Address: CValuesRef<*>?, Port: CValuesRef<*>?): Int = memScoped { RtlIpv4StringToAddressExA(AddressString?.getPointer(this), Strict, Address?.getPointer(this), Port?.getPointer(this)) }

fun RtlIpv4StringToAddressW(S: CPointer<*>?, Strict: UByte, Terminator: CPointer<*>?, Addr: CPointer<*>?): Int = proc(procs, 129, "ntdll.dll", "RtlIpv4StringToAddressW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(S), Strict.toInt(), address(Terminator), address(Addr))

fun RtlIpv4StringToAddressW(S: CValuesRef<*>?, Strict: UByte, Terminator: CValuesRef<*>?, Addr: CValuesRef<*>?): Int = memScoped { RtlIpv4StringToAddressW(S?.getPointer(this), Strict, Terminator?.getPointer(this), Addr?.getPointer(this)) }

fun RtlIpv4StringToAddressExW(AddressString: CPointer<*>?, Strict: UByte, Address: CPointer<*>?, Port: CPointer<*>?): Int = proc(procs, 130, "ntdll.dll", "RtlIpv4StringToAddressExW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(AddressString), Strict.toInt(), address(Address), address(Port))

fun RtlIpv4StringToAddressExW(AddressString: CValuesRef<*>?, Strict: UByte, Address: CValuesRef<*>?, Port: CValuesRef<*>?): Int = memScoped { RtlIpv4StringToAddressExW(AddressString?.getPointer(this), Strict, Address?.getPointer(this), Port?.getPointer(this)) }

fun RtlIpv6AddressToStringA(Addr: CPointer<*>?, S: CPointer<*>?): COpaquePointer? = proc(procs, 131, "ntdll.dll", "RtlIpv6AddressToStringA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(Addr), address(S)).toCPointer<COpaque>()

fun RtlIpv6AddressToStringA(Addr: CValuesRef<*>?, S: CValuesRef<*>?): COpaquePointer? = memScoped { RtlIpv6AddressToStringA(Addr?.getPointer(this), S?.getPointer(this)) }

fun RtlIpv6AddressToStringExA(Address: CPointer<*>?, ScopeId: UInt, Port: UShort, AddressString: CPointer<*>?, AddressStringLength: CPointer<*>?): Int = proc(procs, 132, "ntdll.dll", "RtlIpv6AddressToStringExA").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(Address), ScopeId.toInt(), Port.toInt(), address(AddressString), address(AddressStringLength))

fun RtlIpv6AddressToStringExA(Address: CValuesRef<*>?, ScopeId: UInt, Port: UShort, AddressString: CValuesRef<*>?, AddressStringLength: CValuesRef<*>?): Int = memScoped { RtlIpv6AddressToStringExA(Address?.getPointer(this), ScopeId, Port, AddressString?.getPointer(this), AddressStringLength?.getPointer(this)) }

fun RtlIpv6AddressToStringW(Addr: CPointer<*>?, S: CPointer<*>?): COpaquePointer? = proc(procs, 133, "ntdll.dll", "RtlIpv6AddressToStringW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(Addr), address(S)).toCPointer<COpaque>()

fun RtlIpv6AddressToStringW(Addr: CValuesRef<*>?, S: CValuesRef<*>?): COpaquePointer? = memScoped { RtlIpv6AddressToStringW(Addr?.getPointer(this), S?.getPointer(this)) }

fun RtlIpv6AddressToStringExW(Address: CPointer<*>?, ScopeId: UInt, Port: UShort, AddressString: CPointer<*>?, AddressStringLength: CPointer<*>?): Int = proc(procs, 134, "ntdll.dll", "RtlIpv6AddressToStringExW").toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(Address), ScopeId.toInt(), Port.toInt(), address(AddressString), address(AddressStringLength))

fun RtlIpv6AddressToStringExW(Address: CValuesRef<*>?, ScopeId: UInt, Port: UShort, AddressString: CValuesRef<*>?, AddressStringLength: CValuesRef<*>?): Int = memScoped { RtlIpv6AddressToStringExW(Address?.getPointer(this), ScopeId, Port, AddressString?.getPointer(this), AddressStringLength?.getPointer(this)) }

fun RtlIpv6StringToAddressA(S: CPointer<*>?, Terminator: CPointer<*>?, Addr: CPointer<*>?): Int = proc(procs, 135, "ntdll.dll", "RtlIpv6StringToAddressA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(S), address(Terminator), address(Addr))

fun RtlIpv6StringToAddressA(S: CValuesRef<*>?, Terminator: CValuesRef<*>?, Addr: CValuesRef<*>?): Int = memScoped { RtlIpv6StringToAddressA(S?.getPointer(this), Terminator?.getPointer(this), Addr?.getPointer(this)) }

fun RtlIpv6StringToAddressExA(AddressString: CPointer<*>?, Address: CPointer<*>?, ScopeId: CPointer<*>?, Port: CPointer<*>?): Int = proc(procs, 136, "ntdll.dll", "RtlIpv6StringToAddressExA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(AddressString), address(Address), address(ScopeId), address(Port))

fun RtlIpv6StringToAddressExA(AddressString: CValuesRef<*>?, Address: CValuesRef<*>?, ScopeId: CValuesRef<*>?, Port: CValuesRef<*>?): Int = memScoped { RtlIpv6StringToAddressExA(AddressString?.getPointer(this), Address?.getPointer(this), ScopeId?.getPointer(this), Port?.getPointer(this)) }

fun RtlIpv6StringToAddressW(S: CPointer<*>?, Terminator: CPointer<*>?, Addr: CPointer<*>?): Int = proc(procs, 137, "ntdll.dll", "RtlIpv6StringToAddressW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(S), address(Terminator), address(Addr))

fun RtlIpv6StringToAddressW(S: CValuesRef<*>?, Terminator: CValuesRef<*>?, Addr: CValuesRef<*>?): Int = memScoped { RtlIpv6StringToAddressW(S?.getPointer(this), Terminator?.getPointer(this), Addr?.getPointer(this)) }

fun RtlIpv6StringToAddressExW(AddressString: CPointer<*>?, Address: CPointer<*>?, ScopeId: CPointer<*>?, Port: CPointer<*>?): Int = proc(procs, 138, "ntdll.dll", "RtlIpv6StringToAddressExW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(AddressString), address(Address), address(ScopeId), address(Port))

fun RtlIpv6StringToAddressExW(AddressString: CValuesRef<*>?, Address: CValuesRef<*>?, ScopeId: CValuesRef<*>?, Port: CValuesRef<*>?): Int = memScoped { RtlIpv6StringToAddressExW(AddressString?.getPointer(this), Address?.getPointer(this), ScopeId?.getPointer(this), Port?.getPointer(this)) }

fun RtlEthernetAddressToStringA(Addr: CPointer<*>?, S: CPointer<*>?): COpaquePointer? = proc(procs, 139, "ntdll.dll", "RtlEthernetAddressToStringA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(Addr), address(S)).toCPointer<COpaque>()

fun RtlEthernetAddressToStringA(Addr: CValuesRef<*>?, S: CValuesRef<*>?): COpaquePointer? = memScoped { RtlEthernetAddressToStringA(Addr?.getPointer(this), S?.getPointer(this)) }

fun RtlEthernetAddressToStringW(Addr: CPointer<*>?, S: CPointer<*>?): COpaquePointer? = proc(procs, 140, "ntdll.dll", "RtlEthernetAddressToStringW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(Addr), address(S)).toCPointer<COpaque>()

fun RtlEthernetAddressToStringW(Addr: CValuesRef<*>?, S: CValuesRef<*>?): COpaquePointer? = memScoped { RtlEthernetAddressToStringW(Addr?.getPointer(this), S?.getPointer(this)) }

fun RtlEthernetStringToAddressA(S: CPointer<*>?, Terminator: CPointer<*>?, Addr: CPointer<*>?): Int = proc(procs, 141, "ntdll.dll", "RtlEthernetStringToAddressA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(S), address(Terminator), address(Addr))

fun RtlEthernetStringToAddressA(S: CValuesRef<*>?, Terminator: CValuesRef<*>?, Addr: CValuesRef<*>?): Int = memScoped { RtlEthernetStringToAddressA(S?.getPointer(this), Terminator?.getPointer(this), Addr?.getPointer(this)) }

fun RtlEthernetStringToAddressW(S: CPointer<*>?, Terminator: CPointer<*>?, Addr: CPointer<*>?): Int = proc(procs, 142, "ntdll.dll", "RtlEthernetStringToAddressW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(S), address(Terminator), address(Addr))

fun RtlEthernetStringToAddressW(S: CValuesRef<*>?, Terminator: CValuesRef<*>?, Addr: CValuesRef<*>?): Int = memScoped { RtlEthernetStringToAddressW(S?.getPointer(this), Terminator?.getPointer(this), Addr?.getPointer(this)) }

fun WSARecvEx(s: ULong, buf: CPointer<*>?, len: Int, flags: CPointer<*>?): Int = proc(procs, 143, "MSWSOCK.dll", "WSARecvEx").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(s.toLong(), address(buf), len, address(flags))

fun WSARecvEx(s: ULong, buf: CValuesRef<*>?, len: Int, flags: CValuesRef<*>?): Int = memScoped { WSARecvEx(s, buf?.getPointer(this), len, flags?.getPointer(this)) }

fun TransmitFile(hSocket: ULong, hFile: CPointer<*>?, nNumberOfBytesToWrite: UInt, nNumberOfBytesPerSend: UInt, lpOverlapped: CPointer<*>?, lpTransmitBuffers: CPointer<*>?, dwReserved: UInt): Int = proc(procs, 144, "MSWSOCK.dll", "TransmitFile").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int) -> Int>>()!!(hSocket.toLong(), address(hFile), nNumberOfBytesToWrite.toInt(), nNumberOfBytesPerSend.toInt(), address(lpOverlapped), address(lpTransmitBuffers), dwReserved.toInt())

fun TransmitFile(hSocket: ULong, hFile: CValuesRef<*>?, nNumberOfBytesToWrite: UInt, nNumberOfBytesPerSend: UInt, lpOverlapped: CValuesRef<*>?, lpTransmitBuffers: CValuesRef<*>?, dwReserved: UInt): Int = memScoped { TransmitFile(hSocket, hFile?.getPointer(this), nNumberOfBytesToWrite, nNumberOfBytesPerSend, lpOverlapped?.getPointer(this), lpTransmitBuffers?.getPointer(this), dwReserved) }

fun AcceptEx(sListenSocket: ULong, sAcceptSocket: ULong, lpOutputBuffer: CPointer<*>?, dwReceiveDataLength: UInt, dwLocalAddressLength: UInt, dwRemoteAddressLength: UInt, lpdwBytesReceived: CPointer<*>?, lpOverlapped: CPointer<*>?): Int = proc(procs, 145, "MSWSOCK.dll", "AcceptEx").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int, Long, Long) -> Int>>()!!(sListenSocket.toLong(), sAcceptSocket.toLong(), address(lpOutputBuffer), dwReceiveDataLength.toInt(), dwLocalAddressLength.toInt(), dwRemoteAddressLength.toInt(), address(lpdwBytesReceived), address(lpOverlapped))

fun AcceptEx(sListenSocket: ULong, sAcceptSocket: ULong, lpOutputBuffer: CValuesRef<*>?, dwReceiveDataLength: UInt, dwLocalAddressLength: UInt, dwRemoteAddressLength: UInt, lpdwBytesReceived: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?): Int = memScoped { AcceptEx(sListenSocket, sAcceptSocket, lpOutputBuffer?.getPointer(this), dwReceiveDataLength, dwLocalAddressLength, dwRemoteAddressLength, lpdwBytesReceived?.getPointer(this), lpOverlapped?.getPointer(this)) }

fun GetAcceptExSockaddrs(lpOutputBuffer: CPointer<*>?, dwReceiveDataLength: UInt, dwLocalAddressLength: UInt, dwRemoteAddressLength: UInt, LocalSockaddr: CPointer<*>?, LocalSockaddrLength: CPointer<*>?, RemoteSockaddr: CPointer<*>?, RemoteSockaddrLength: CPointer<*>?): Unit = proc(procs, 146, "MSWSOCK.dll", "GetAcceptExSockaddrs").toCPointer<CFunction<(Long, Int, Int, Int, Long, Long, Long, Long) -> Unit>>()!!(address(lpOutputBuffer), dwReceiveDataLength.toInt(), dwLocalAddressLength.toInt(), dwRemoteAddressLength.toInt(), address(LocalSockaddr), address(LocalSockaddrLength), address(RemoteSockaddr), address(RemoteSockaddrLength))

fun GetAcceptExSockaddrs(lpOutputBuffer: CValuesRef<*>?, dwReceiveDataLength: UInt, dwLocalAddressLength: UInt, dwRemoteAddressLength: UInt, LocalSockaddr: CValuesRef<*>?, LocalSockaddrLength: CValuesRef<*>?, RemoteSockaddr: CValuesRef<*>?, RemoteSockaddrLength: CValuesRef<*>?): Unit = memScoped { GetAcceptExSockaddrs(lpOutputBuffer?.getPointer(this), dwReceiveDataLength, dwLocalAddressLength, dwRemoteAddressLength, LocalSockaddr?.getPointer(this), LocalSockaddrLength?.getPointer(this), RemoteSockaddr?.getPointer(this), RemoteSockaddrLength?.getPointer(this)) }

fun WSCEnumProtocols(lpiProtocols: CPointer<*>?, lpProtocolBuffer: CPointer<*>?, lpdwBufferLength: CPointer<*>?, lpErrno: CPointer<*>?): Int = proc(procs, 147, "WS2_32.dll", "WSCEnumProtocols").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpiProtocols), address(lpProtocolBuffer), address(lpdwBufferLength), address(lpErrno))

fun WSCEnumProtocols(lpiProtocols: CValuesRef<*>?, lpProtocolBuffer: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?, lpErrno: CValuesRef<*>?): Int = memScoped { WSCEnumProtocols(lpiProtocols?.getPointer(this), lpProtocolBuffer?.getPointer(this), lpdwBufferLength?.getPointer(this), lpErrno?.getPointer(this)) }

fun WSCDeinstallProvider(lpProviderId: CPointer<*>?, lpErrno: CPointer<*>?): Int = proc(procs, 148, "WS2_32.dll", "WSCDeinstallProvider").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpProviderId), address(lpErrno))

fun WSCDeinstallProvider(lpProviderId: CValuesRef<*>?, lpErrno: CValuesRef<*>?): Int = memScoped { WSCDeinstallProvider(lpProviderId?.getPointer(this), lpErrno?.getPointer(this)) }

fun WSCInstallProvider(lpProviderId: CPointer<*>?, lpszProviderDllPath: CPointer<*>?, lpProtocolInfoList: CPointer<*>?, dwNumberOfEntries: UInt, lpErrno: CPointer<*>?): Int = proc(procs, 149, "WS2_32.dll", "WSCInstallProvider").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpProviderId), address(lpszProviderDllPath), address(lpProtocolInfoList), dwNumberOfEntries.toInt(), address(lpErrno))

fun WSCInstallProvider(lpProviderId: CValuesRef<*>?, lpszProviderDllPath: CValuesRef<*>?, lpProtocolInfoList: CValuesRef<*>?, dwNumberOfEntries: UInt, lpErrno: CValuesRef<*>?): Int = memScoped { WSCInstallProvider(lpProviderId?.getPointer(this), lpszProviderDllPath?.getPointer(this), lpProtocolInfoList?.getPointer(this), dwNumberOfEntries, lpErrno?.getPointer(this)) }

fun WSCGetProviderPath(lpProviderId: CPointer<*>?, lpszProviderDllPath: CPointer<*>?, lpProviderDllPathLen: CPointer<*>?, lpErrno: CPointer<*>?): Int = proc(procs, 150, "WS2_32.dll", "WSCGetProviderPath").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(lpProviderId), address(lpszProviderDllPath), address(lpProviderDllPathLen), address(lpErrno))

fun WSCGetProviderPath(lpProviderId: CValuesRef<*>?, lpszProviderDllPath: CValuesRef<*>?, lpProviderDllPathLen: CValuesRef<*>?, lpErrno: CValuesRef<*>?): Int = memScoped { WSCGetProviderPath(lpProviderId?.getPointer(this), lpszProviderDllPath?.getPointer(this), lpProviderDllPathLen?.getPointer(this), lpErrno?.getPointer(this)) }

fun WSCUpdateProvider(lpProviderId: CPointer<*>?, lpszProviderDllPath: CPointer<*>?, lpProtocolInfoList: CPointer<*>?, dwNumberOfEntries: UInt, lpErrno: CPointer<*>?): Int = proc(procs, 151, "WS2_32.dll", "WSCUpdateProvider").toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(lpProviderId), address(lpszProviderDllPath), address(lpProtocolInfoList), dwNumberOfEntries.toInt(), address(lpErrno))

fun WSCUpdateProvider(lpProviderId: CValuesRef<*>?, lpszProviderDllPath: CValuesRef<*>?, lpProtocolInfoList: CValuesRef<*>?, dwNumberOfEntries: UInt, lpErrno: CValuesRef<*>?): Int = memScoped { WSCUpdateProvider(lpProviderId?.getPointer(this), lpszProviderDllPath?.getPointer(this), lpProtocolInfoList?.getPointer(this), dwNumberOfEntries, lpErrno?.getPointer(this)) }

fun WSCSetProviderInfo(lpProviderId: CPointer<*>?, InfoType: Int, Info: CPointer<*>?, InfoSize: ULong, Flags: UInt, lpErrno: CPointer<*>?): Int = proc(procs, 152, "WS2_32.dll", "WSCSetProviderInfo").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(lpProviderId), InfoType, address(Info), InfoSize.toLong(), Flags.toInt(), address(lpErrno))

fun WSCSetProviderInfo(lpProviderId: CValuesRef<*>?, InfoType: Int, Info: CValuesRef<*>?, InfoSize: ULong, Flags: UInt, lpErrno: CValuesRef<*>?): Int = memScoped { WSCSetProviderInfo(lpProviderId?.getPointer(this), InfoType, Info?.getPointer(this), InfoSize, Flags, lpErrno?.getPointer(this)) }

fun WSCGetProviderInfo(lpProviderId: CPointer<*>?, InfoType: Int, Info: CPointer<*>?, InfoSize: CPointer<*>?, Flags: UInt, lpErrno: CPointer<*>?): Int = proc(procs, 153, "WS2_32.dll", "WSCGetProviderInfo").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(lpProviderId), InfoType, address(Info), address(InfoSize), Flags.toInt(), address(lpErrno))

fun WSCGetProviderInfo(lpProviderId: CValuesRef<*>?, InfoType: Int, Info: CValuesRef<*>?, InfoSize: CValuesRef<*>?, Flags: UInt, lpErrno: CValuesRef<*>?): Int = memScoped { WSCGetProviderInfo(lpProviderId?.getPointer(this), InfoType, Info?.getPointer(this), InfoSize?.getPointer(this), Flags, lpErrno?.getPointer(this)) }

fun WSCSetApplicationCategory(Path: CPointer<*>?, PathLength: UInt, Extra: CPointer<*>?, ExtraLength: UInt, PermittedLspCategories: UInt, pPrevPermLspCat: CPointer<*>?, lpErrno: CPointer<*>?): Int = proc(procs, 154, "WS2_32.dll", "WSCSetApplicationCategory").toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long) -> Int>>()!!(address(Path), PathLength.toInt(), address(Extra), ExtraLength.toInt(), PermittedLspCategories.toInt(), address(pPrevPermLspCat), address(lpErrno))

fun WSCSetApplicationCategory(Path: CValuesRef<*>?, PathLength: UInt, Extra: CValuesRef<*>?, ExtraLength: UInt, PermittedLspCategories: UInt, pPrevPermLspCat: CValuesRef<*>?, lpErrno: CValuesRef<*>?): Int = memScoped { WSCSetApplicationCategory(Path?.getPointer(this), PathLength, Extra?.getPointer(this), ExtraLength, PermittedLspCategories, pPrevPermLspCat?.getPointer(this), lpErrno?.getPointer(this)) }

fun WSCGetApplicationCategory(Path: CPointer<*>?, PathLength: UInt, Extra: CPointer<*>?, ExtraLength: UInt, pPermittedLspCategories: CPointer<*>?, lpErrno: CPointer<*>?): Int = proc(procs, 155, "WS2_32.dll", "WSCGetApplicationCategory").toCPointer<CFunction<(Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(Path), PathLength.toInt(), address(Extra), ExtraLength.toInt(), address(pPermittedLspCategories), address(lpErrno))

fun WSCGetApplicationCategory(Path: CValuesRef<*>?, PathLength: UInt, Extra: CValuesRef<*>?, ExtraLength: UInt, pPermittedLspCategories: CValuesRef<*>?, lpErrno: CValuesRef<*>?): Int = memScoped { WSCGetApplicationCategory(Path?.getPointer(this), PathLength, Extra?.getPointer(this), ExtraLength, pPermittedLspCategories?.getPointer(this), lpErrno?.getPointer(this)) }

fun WPUCompleteOverlappedRequest(s: ULong, lpOverlapped: CPointer<*>?, dwError: UInt, cbTransferred: UInt, lpErrno: CPointer<*>?): Int = proc(procs, 156, "WS2_32.dll", "WPUCompleteOverlappedRequest").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(s.toLong(), address(lpOverlapped), dwError.toInt(), cbTransferred.toInt(), address(lpErrno))

fun WPUCompleteOverlappedRequest(s: ULong, lpOverlapped: CValuesRef<*>?, dwError: UInt, cbTransferred: UInt, lpErrno: CValuesRef<*>?): Int = memScoped { WPUCompleteOverlappedRequest(s, lpOverlapped?.getPointer(this), dwError, cbTransferred, lpErrno?.getPointer(this)) }

fun WSCInstallNameSpace(lpszIdentifier: CPointer<*>?, lpszPathName: CPointer<*>?, dwNameSpace: UInt, dwVersion: UInt, lpProviderId: CPointer<*>?): Int = proc(procs, 157, "WS2_32.dll", "WSCInstallNameSpace").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(lpszIdentifier), address(lpszPathName), dwNameSpace.toInt(), dwVersion.toInt(), address(lpProviderId))

fun WSCInstallNameSpace(lpszIdentifier: CValuesRef<*>?, lpszPathName: CValuesRef<*>?, dwNameSpace: UInt, dwVersion: UInt, lpProviderId: CValuesRef<*>?): Int = memScoped { WSCInstallNameSpace(lpszIdentifier?.getPointer(this), lpszPathName?.getPointer(this), dwNameSpace, dwVersion, lpProviderId?.getPointer(this)) }

fun WSCUnInstallNameSpace(lpProviderId: CPointer<*>?): Int = proc(procs, 158, "WS2_32.dll", "WSCUnInstallNameSpace").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpProviderId))

fun WSCUnInstallNameSpace(lpProviderId: CValuesRef<*>?): Int = memScoped { WSCUnInstallNameSpace(lpProviderId?.getPointer(this)) }

fun WSCInstallNameSpaceEx(lpszIdentifier: CPointer<*>?, lpszPathName: CPointer<*>?, dwNameSpace: UInt, dwVersion: UInt, lpProviderId: CPointer<*>?, lpProviderSpecific: CPointer<*>?): Int = proc(procs, 159, "WS2_32.dll", "WSCInstallNameSpaceEx").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(lpszIdentifier), address(lpszPathName), dwNameSpace.toInt(), dwVersion.toInt(), address(lpProviderId), address(lpProviderSpecific))

fun WSCInstallNameSpaceEx(lpszIdentifier: CValuesRef<*>?, lpszPathName: CValuesRef<*>?, dwNameSpace: UInt, dwVersion: UInt, lpProviderId: CValuesRef<*>?, lpProviderSpecific: CValuesRef<*>?): Int = memScoped { WSCInstallNameSpaceEx(lpszIdentifier?.getPointer(this), lpszPathName?.getPointer(this), dwNameSpace, dwVersion, lpProviderId?.getPointer(this), lpProviderSpecific?.getPointer(this)) }

fun WSCEnableNSProvider(lpProviderId: CPointer<*>?, fEnable: Int): Int = proc(procs, 160, "WS2_32.dll", "WSCEnableNSProvider").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpProviderId), fEnable)

fun WSCEnableNSProvider(lpProviderId: CValuesRef<*>?, fEnable: Int): Int = memScoped { WSCEnableNSProvider(lpProviderId?.getPointer(this), fEnable) }

fun WSAAdvertiseProvider(puuidProviderId: CPointer<*>?, pNSPv2Routine: CPointer<*>?): Int = proc(procs, 161, "WS2_32.dll", "WSAAdvertiseProvider").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(puuidProviderId), address(pNSPv2Routine))

fun WSAAdvertiseProvider(puuidProviderId: CValuesRef<*>?, pNSPv2Routine: CValuesRef<*>?): Int = memScoped { WSAAdvertiseProvider(puuidProviderId?.getPointer(this), pNSPv2Routine?.getPointer(this)) }

fun WSAUnadvertiseProvider(puuidProviderId: CPointer<*>?): Int = proc(procs, 162, "WS2_32.dll", "WSAUnadvertiseProvider").toCPointer<CFunction<(Long) -> Int>>()!!(address(puuidProviderId))

fun WSAUnadvertiseProvider(puuidProviderId: CValuesRef<*>?): Int = memScoped { WSAUnadvertiseProvider(puuidProviderId?.getPointer(this)) }

fun WSAProviderCompleteAsyncCall(hAsyncCall: CPointer<*>?, iRetCode: Int): Int = proc(procs, 163, "WS2_32.dll", "WSAProviderCompleteAsyncCall").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hAsyncCall), iRetCode)

fun WSAProviderCompleteAsyncCall(hAsyncCall: CValuesRef<*>?, iRetCode: Int): Int = memScoped { WSAProviderCompleteAsyncCall(hAsyncCall?.getPointer(this), iRetCode) }

fun EnumProtocolsA(lpiProtocols: CPointer<*>?, lpProtocolBuffer: CPointer<*>?, lpdwBufferLength: CPointer<*>?): Int = proc(procs, 164, "MSWSOCK.dll", "EnumProtocolsA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpiProtocols), address(lpProtocolBuffer), address(lpdwBufferLength))

fun EnumProtocolsA(lpiProtocols: CValuesRef<*>?, lpProtocolBuffer: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?): Int = memScoped { EnumProtocolsA(lpiProtocols?.getPointer(this), lpProtocolBuffer?.getPointer(this), lpdwBufferLength?.getPointer(this)) }

fun EnumProtocolsW(lpiProtocols: CPointer<*>?, lpProtocolBuffer: CPointer<*>?, lpdwBufferLength: CPointer<*>?): Int = proc(procs, 165, "MSWSOCK.dll", "EnumProtocolsW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpiProtocols), address(lpProtocolBuffer), address(lpdwBufferLength))

fun EnumProtocolsW(lpiProtocols: CValuesRef<*>?, lpProtocolBuffer: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?): Int = memScoped { EnumProtocolsW(lpiProtocols?.getPointer(this), lpProtocolBuffer?.getPointer(this), lpdwBufferLength?.getPointer(this)) }

fun GetAddressByNameA(dwNameSpace: UInt, lpServiceType: CPointer<*>?, lpServiceName: CPointer<*>?, lpiProtocols: CPointer<*>?, dwResolution: UInt, lpServiceAsyncInfo: CPointer<*>?, lpCsaddrBuffer: CPointer<*>?, lpdwBufferLength: CPointer<*>?, lpAliasBuffer: CPointer<*>?, lpdwAliasBufferLength: CPointer<*>?): Int = proc(procs, 166, "MSWSOCK.dll", "GetAddressByNameA").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(dwNameSpace.toInt(), address(lpServiceType), address(lpServiceName), address(lpiProtocols), dwResolution.toInt(), address(lpServiceAsyncInfo), address(lpCsaddrBuffer), address(lpdwBufferLength), address(lpAliasBuffer), address(lpdwAliasBufferLength))

fun GetAddressByNameA(dwNameSpace: UInt, lpServiceType: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, lpiProtocols: CValuesRef<*>?, dwResolution: UInt, lpServiceAsyncInfo: CValuesRef<*>?, lpCsaddrBuffer: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?, lpAliasBuffer: CValuesRef<*>?, lpdwAliasBufferLength: CValuesRef<*>?): Int = memScoped { GetAddressByNameA(dwNameSpace, lpServiceType?.getPointer(this), lpServiceName?.getPointer(this), lpiProtocols?.getPointer(this), dwResolution, lpServiceAsyncInfo?.getPointer(this), lpCsaddrBuffer?.getPointer(this), lpdwBufferLength?.getPointer(this), lpAliasBuffer?.getPointer(this), lpdwAliasBufferLength?.getPointer(this)) }

fun GetAddressByNameW(dwNameSpace: UInt, lpServiceType: CPointer<*>?, lpServiceName: CPointer<*>?, lpiProtocols: CPointer<*>?, dwResolution: UInt, lpServiceAsyncInfo: CPointer<*>?, lpCsaddrBuffer: CPointer<*>?, lpdwBufferLength: CPointer<*>?, lpAliasBuffer: CPointer<*>?, lpdwAliasBufferLength: CPointer<*>?): Int = proc(procs, 167, "MSWSOCK.dll", "GetAddressByNameW").toCPointer<CFunction<(Int, Long, Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(dwNameSpace.toInt(), address(lpServiceType), address(lpServiceName), address(lpiProtocols), dwResolution.toInt(), address(lpServiceAsyncInfo), address(lpCsaddrBuffer), address(lpdwBufferLength), address(lpAliasBuffer), address(lpdwAliasBufferLength))

fun GetAddressByNameW(dwNameSpace: UInt, lpServiceType: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, lpiProtocols: CValuesRef<*>?, dwResolution: UInt, lpServiceAsyncInfo: CValuesRef<*>?, lpCsaddrBuffer: CValuesRef<*>?, lpdwBufferLength: CValuesRef<*>?, lpAliasBuffer: CValuesRef<*>?, lpdwAliasBufferLength: CValuesRef<*>?): Int = memScoped { GetAddressByNameW(dwNameSpace, lpServiceType?.getPointer(this), lpServiceName?.getPointer(this), lpiProtocols?.getPointer(this), dwResolution, lpServiceAsyncInfo?.getPointer(this), lpCsaddrBuffer?.getPointer(this), lpdwBufferLength?.getPointer(this), lpAliasBuffer?.getPointer(this), lpdwAliasBufferLength?.getPointer(this)) }

fun GetTypeByNameA(lpServiceName: CPointer<*>?, lpServiceType: CPointer<*>?): Int = proc(procs, 168, "MSWSOCK.dll", "GetTypeByNameA").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpServiceName), address(lpServiceType))

fun GetTypeByNameA(lpServiceName: CValuesRef<*>?, lpServiceType: CValuesRef<*>?): Int = memScoped { GetTypeByNameA(lpServiceName?.getPointer(this), lpServiceType?.getPointer(this)) }

fun GetTypeByNameW(lpServiceName: CPointer<*>?, lpServiceType: CPointer<*>?): Int = proc(procs, 169, "MSWSOCK.dll", "GetTypeByNameW").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpServiceName), address(lpServiceType))

fun GetTypeByNameW(lpServiceName: CValuesRef<*>?, lpServiceType: CValuesRef<*>?): Int = memScoped { GetTypeByNameW(lpServiceName?.getPointer(this), lpServiceType?.getPointer(this)) }

fun GetNameByTypeA(lpServiceType: CPointer<*>?, lpServiceName: CPointer<*>?, dwNameLength: UInt): Int = proc(procs, 170, "MSWSOCK.dll", "GetNameByTypeA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpServiceType), address(lpServiceName), dwNameLength.toInt())

fun GetNameByTypeA(lpServiceType: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, dwNameLength: UInt): Int = memScoped { GetNameByTypeA(lpServiceType?.getPointer(this), lpServiceName?.getPointer(this), dwNameLength) }

fun GetNameByTypeW(lpServiceType: CPointer<*>?, lpServiceName: CPointer<*>?, dwNameLength: UInt): Int = proc(procs, 171, "MSWSOCK.dll", "GetNameByTypeW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(lpServiceType), address(lpServiceName), dwNameLength.toInt())

fun GetNameByTypeW(lpServiceType: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, dwNameLength: UInt): Int = memScoped { GetNameByTypeW(lpServiceType?.getPointer(this), lpServiceName?.getPointer(this), dwNameLength) }

fun SetServiceA(dwNameSpace: UInt, dwOperation: UInt, dwFlags: UInt, lpServiceInfo: CPointer<*>?, lpServiceAsyncInfo: CPointer<*>?, lpdwStatusFlags: CPointer<*>?): Int = proc(procs, 172, "MSWSOCK.dll", "SetServiceA").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long) -> Int>>()!!(dwNameSpace.toInt(), dwOperation.toInt(), dwFlags.toInt(), address(lpServiceInfo), address(lpServiceAsyncInfo), address(lpdwStatusFlags))

fun SetServiceA(dwNameSpace: UInt, dwOperation: UInt, dwFlags: UInt, lpServiceInfo: CValuesRef<*>?, lpServiceAsyncInfo: CValuesRef<*>?, lpdwStatusFlags: CValuesRef<*>?): Int = memScoped { SetServiceA(dwNameSpace, dwOperation, dwFlags, lpServiceInfo?.getPointer(this), lpServiceAsyncInfo?.getPointer(this), lpdwStatusFlags?.getPointer(this)) }

fun SetServiceW(dwNameSpace: UInt, dwOperation: UInt, dwFlags: UInt, lpServiceInfo: CPointer<*>?, lpServiceAsyncInfo: CPointer<*>?, lpdwStatusFlags: CPointer<*>?): Int = proc(procs, 173, "MSWSOCK.dll", "SetServiceW").toCPointer<CFunction<(Int, Int, Int, Long, Long, Long) -> Int>>()!!(dwNameSpace.toInt(), dwOperation.toInt(), dwFlags.toInt(), address(lpServiceInfo), address(lpServiceAsyncInfo), address(lpdwStatusFlags))

fun SetServiceW(dwNameSpace: UInt, dwOperation: UInt, dwFlags: UInt, lpServiceInfo: CValuesRef<*>?, lpServiceAsyncInfo: CValuesRef<*>?, lpdwStatusFlags: CValuesRef<*>?): Int = memScoped { SetServiceW(dwNameSpace, dwOperation, dwFlags, lpServiceInfo?.getPointer(this), lpServiceAsyncInfo?.getPointer(this), lpdwStatusFlags?.getPointer(this)) }

fun GetServiceA(dwNameSpace: UInt, lpGuid: CPointer<*>?, lpServiceName: CPointer<*>?, dwProperties: UInt, lpBuffer: CPointer<*>?, lpdwBufferSize: CPointer<*>?, lpServiceAsyncInfo: CPointer<*>?): Int = proc(procs, 174, "MSWSOCK.dll", "GetServiceA").toCPointer<CFunction<(Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(dwNameSpace.toInt(), address(lpGuid), address(lpServiceName), dwProperties.toInt(), address(lpBuffer), address(lpdwBufferSize), address(lpServiceAsyncInfo))

fun GetServiceA(dwNameSpace: UInt, lpGuid: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, dwProperties: UInt, lpBuffer: CValuesRef<*>?, lpdwBufferSize: CValuesRef<*>?, lpServiceAsyncInfo: CValuesRef<*>?): Int = memScoped { GetServiceA(dwNameSpace, lpGuid?.getPointer(this), lpServiceName?.getPointer(this), dwProperties, lpBuffer?.getPointer(this), lpdwBufferSize?.getPointer(this), lpServiceAsyncInfo?.getPointer(this)) }

fun GetServiceW(dwNameSpace: UInt, lpGuid: CPointer<*>?, lpServiceName: CPointer<*>?, dwProperties: UInt, lpBuffer: CPointer<*>?, lpdwBufferSize: CPointer<*>?, lpServiceAsyncInfo: CPointer<*>?): Int = proc(procs, 175, "MSWSOCK.dll", "GetServiceW").toCPointer<CFunction<(Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(dwNameSpace.toInt(), address(lpGuid), address(lpServiceName), dwProperties.toInt(), address(lpBuffer), address(lpdwBufferSize), address(lpServiceAsyncInfo))

fun GetServiceW(dwNameSpace: UInt, lpGuid: CValuesRef<*>?, lpServiceName: CValuesRef<*>?, dwProperties: UInt, lpBuffer: CValuesRef<*>?, lpdwBufferSize: CValuesRef<*>?, lpServiceAsyncInfo: CValuesRef<*>?): Int = memScoped { GetServiceW(dwNameSpace, lpGuid?.getPointer(this), lpServiceName?.getPointer(this), dwProperties, lpBuffer?.getPointer(this), lpdwBufferSize?.getPointer(this), lpServiceAsyncInfo?.getPointer(this)) }

fun getaddrinfo(pNodeName: CPointer<*>?, pServiceName: CPointer<*>?, pHints: CPointer<*>?, ppResult: CPointer<*>?): Int = proc(procs, 176, "WS2_32.dll", "getaddrinfo").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pNodeName), address(pServiceName), address(pHints), address(ppResult))

fun getaddrinfo(pNodeName: CValuesRef<*>?, pServiceName: CValuesRef<*>?, pHints: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { getaddrinfo(pNodeName?.getPointer(this), pServiceName?.getPointer(this), pHints?.getPointer(this), ppResult?.getPointer(this)) }

fun GetAddrInfoW(pNodeName: CPointer<*>?, pServiceName: CPointer<*>?, pHints: CPointer<*>?, ppResult: CPointer<*>?): Int = proc(procs, 177, "WS2_32.dll", "GetAddrInfoW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pNodeName), address(pServiceName), address(pHints), address(ppResult))

fun GetAddrInfoW(pNodeName: CValuesRef<*>?, pServiceName: CValuesRef<*>?, pHints: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { GetAddrInfoW(pNodeName?.getPointer(this), pServiceName?.getPointer(this), pHints?.getPointer(this), ppResult?.getPointer(this)) }

fun GetAddrInfoExA(pName: CPointer<*>?, pServiceName: CPointer<*>?, dwNameSpace: UInt, lpNspId: CPointer<*>?, hints: CPointer<*>?, ppResult: CPointer<*>?, timeout: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?, lpNameHandle: CPointer<*>?): Int = proc(procs, 178, "WS2_32.dll", "GetAddrInfoExA").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pName), address(pServiceName), dwNameSpace.toInt(), address(lpNspId), address(hints), address(ppResult), address(timeout), address(lpOverlapped), address(lpCompletionRoutine), address(lpNameHandle))

fun GetAddrInfoExA(pName: CValuesRef<*>?, pServiceName: CValuesRef<*>?, dwNameSpace: UInt, lpNspId: CValuesRef<*>?, hints: CValuesRef<*>?, ppResult: CValuesRef<*>?, timeout: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?, lpNameHandle: CValuesRef<*>?): Int = memScoped { GetAddrInfoExA(pName?.getPointer(this), pServiceName?.getPointer(this), dwNameSpace, lpNspId?.getPointer(this), hints?.getPointer(this), ppResult?.getPointer(this), timeout?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this), lpNameHandle?.getPointer(this)) }

fun GetAddrInfoExW(pName: CPointer<*>?, pServiceName: CPointer<*>?, dwNameSpace: UInt, lpNspId: CPointer<*>?, hints: CPointer<*>?, ppResult: CPointer<*>?, timeout: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?, lpHandle: CPointer<*>?): Int = proc(procs, 179, "WS2_32.dll", "GetAddrInfoExW").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pName), address(pServiceName), dwNameSpace.toInt(), address(lpNspId), address(hints), address(ppResult), address(timeout), address(lpOverlapped), address(lpCompletionRoutine), address(lpHandle))

fun GetAddrInfoExW(pName: CValuesRef<*>?, pServiceName: CValuesRef<*>?, dwNameSpace: UInt, lpNspId: CValuesRef<*>?, hints: CValuesRef<*>?, ppResult: CValuesRef<*>?, timeout: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?, lpHandle: CValuesRef<*>?): Int = memScoped { GetAddrInfoExW(pName?.getPointer(this), pServiceName?.getPointer(this), dwNameSpace, lpNspId?.getPointer(this), hints?.getPointer(this), ppResult?.getPointer(this), timeout?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this), lpHandle?.getPointer(this)) }

fun GetAddrInfoExCancel(lpHandle: CPointer<*>?): Int = proc(procs, 180, "WS2_32.dll", "GetAddrInfoExCancel").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpHandle))

fun GetAddrInfoExCancel(lpHandle: CValuesRef<*>?): Int = memScoped { GetAddrInfoExCancel(lpHandle?.getPointer(this)) }

fun GetAddrInfoExOverlappedResult(lpOverlapped: CPointer<*>?): Int = proc(procs, 181, "WS2_32.dll", "GetAddrInfoExOverlappedResult").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpOverlapped))

fun GetAddrInfoExOverlappedResult(lpOverlapped: CValuesRef<*>?): Int = memScoped { GetAddrInfoExOverlappedResult(lpOverlapped?.getPointer(this)) }

fun SetAddrInfoExA(pName: CPointer<*>?, pServiceName: CPointer<*>?, pAddresses: CPointer<*>?, dwAddressCount: UInt, lpBlob: CPointer<*>?, dwFlags: UInt, dwNameSpace: UInt, lpNspId: CPointer<*>?, timeout: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?, lpNameHandle: CPointer<*>?): Int = proc(procs, 182, "WS2_32.dll", "SetAddrInfoExA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pName), address(pServiceName), address(pAddresses), dwAddressCount.toInt(), address(lpBlob), dwFlags.toInt(), dwNameSpace.toInt(), address(lpNspId), address(timeout), address(lpOverlapped), address(lpCompletionRoutine), address(lpNameHandle))

fun SetAddrInfoExA(pName: CValuesRef<*>?, pServiceName: CValuesRef<*>?, pAddresses: CValuesRef<*>?, dwAddressCount: UInt, lpBlob: CValuesRef<*>?, dwFlags: UInt, dwNameSpace: UInt, lpNspId: CValuesRef<*>?, timeout: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?, lpNameHandle: CValuesRef<*>?): Int = memScoped { SetAddrInfoExA(pName?.getPointer(this), pServiceName?.getPointer(this), pAddresses?.getPointer(this), dwAddressCount, lpBlob?.getPointer(this), dwFlags, dwNameSpace, lpNspId?.getPointer(this), timeout?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this), lpNameHandle?.getPointer(this)) }

fun SetAddrInfoExW(pName: CPointer<*>?, pServiceName: CPointer<*>?, pAddresses: CPointer<*>?, dwAddressCount: UInt, lpBlob: CPointer<*>?, dwFlags: UInt, dwNameSpace: UInt, lpNspId: CPointer<*>?, timeout: CPointer<*>?, lpOverlapped: CPointer<*>?, lpCompletionRoutine: CPointer<*>?, lpNameHandle: CPointer<*>?): Int = proc(procs, 183, "WS2_32.dll", "SetAddrInfoExW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pName), address(pServiceName), address(pAddresses), dwAddressCount.toInt(), address(lpBlob), dwFlags.toInt(), dwNameSpace.toInt(), address(lpNspId), address(timeout), address(lpOverlapped), address(lpCompletionRoutine), address(lpNameHandle))

fun SetAddrInfoExW(pName: CValuesRef<*>?, pServiceName: CValuesRef<*>?, pAddresses: CValuesRef<*>?, dwAddressCount: UInt, lpBlob: CValuesRef<*>?, dwFlags: UInt, dwNameSpace: UInt, lpNspId: CValuesRef<*>?, timeout: CValuesRef<*>?, lpOverlapped: CValuesRef<*>?, lpCompletionRoutine: CValuesRef<*>?, lpNameHandle: CValuesRef<*>?): Int = memScoped { SetAddrInfoExW(pName?.getPointer(this), pServiceName?.getPointer(this), pAddresses?.getPointer(this), dwAddressCount, lpBlob?.getPointer(this), dwFlags, dwNameSpace, lpNspId?.getPointer(this), timeout?.getPointer(this), lpOverlapped?.getPointer(this), lpCompletionRoutine?.getPointer(this), lpNameHandle?.getPointer(this)) }

fun freeaddrinfo(pAddrInfo: CPointer<*>?): Unit = proc(procs, 184, "WS2_32.dll", "freeaddrinfo").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pAddrInfo))

fun freeaddrinfo(pAddrInfo: CValuesRef<*>?): Unit = memScoped { freeaddrinfo(pAddrInfo?.getPointer(this)) }

fun FreeAddrInfoW(pAddrInfo: CPointer<*>?): Unit = proc(procs, 185, "WS2_32.dll", "FreeAddrInfoW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pAddrInfo))

fun FreeAddrInfoW(pAddrInfo: CValuesRef<*>?): Unit = memScoped { FreeAddrInfoW(pAddrInfo?.getPointer(this)) }

fun FreeAddrInfoEx(pAddrInfoEx: CPointer<*>?): Unit = proc(procs, 186, "WS2_32.dll", "FreeAddrInfoEx").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pAddrInfoEx))

fun FreeAddrInfoEx(pAddrInfoEx: CValuesRef<*>?): Unit = memScoped { FreeAddrInfoEx(pAddrInfoEx?.getPointer(this)) }

fun FreeAddrInfoExW(pAddrInfoEx: CPointer<*>?): Unit = proc(procs, 187, "WS2_32.dll", "FreeAddrInfoExW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(pAddrInfoEx))

fun FreeAddrInfoExW(pAddrInfoEx: CValuesRef<*>?): Unit = memScoped { FreeAddrInfoExW(pAddrInfoEx?.getPointer(this)) }

fun getnameinfo(pSockaddr: CPointer<*>?, SockaddrLength: Int, pNodeBuffer: CPointer<*>?, NodeBufferSize: UInt, pServiceBuffer: CPointer<*>?, ServiceBufferSize: UInt, Flags: Int): Int = proc(procs, 188, "WS2_32.dll", "getnameinfo").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int) -> Int>>()!!(address(pSockaddr), SockaddrLength, address(pNodeBuffer), NodeBufferSize.toInt(), address(pServiceBuffer), ServiceBufferSize.toInt(), Flags)

fun getnameinfo(pSockaddr: CValuesRef<*>?, SockaddrLength: Int, pNodeBuffer: CValuesRef<*>?, NodeBufferSize: UInt, pServiceBuffer: CValuesRef<*>?, ServiceBufferSize: UInt, Flags: Int): Int = memScoped { getnameinfo(pSockaddr?.getPointer(this), SockaddrLength, pNodeBuffer?.getPointer(this), NodeBufferSize, pServiceBuffer?.getPointer(this), ServiceBufferSize, Flags) }

fun GetNameInfoW(pSockaddr: CPointer<*>?, SockaddrLength: Int, pNodeBuffer: CPointer<*>?, NodeBufferSize: UInt, pServiceBuffer: CPointer<*>?, ServiceBufferSize: UInt, Flags: Int): Int = proc(procs, 189, "WS2_32.dll", "GetNameInfoW").toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int) -> Int>>()!!(address(pSockaddr), SockaddrLength, address(pNodeBuffer), NodeBufferSize.toInt(), address(pServiceBuffer), ServiceBufferSize.toInt(), Flags)

fun GetNameInfoW(pSockaddr: CValuesRef<*>?, SockaddrLength: Int, pNodeBuffer: CValuesRef<*>?, NodeBufferSize: UInt, pServiceBuffer: CValuesRef<*>?, ServiceBufferSize: UInt, Flags: Int): Int = memScoped { GetNameInfoW(pSockaddr?.getPointer(this), SockaddrLength, pNodeBuffer?.getPointer(this), NodeBufferSize, pServiceBuffer?.getPointer(this), ServiceBufferSize, Flags) }

fun inet_pton(Family: Int, pszAddrString: CPointer<*>?, pAddrBuf: CPointer<*>?): Int = proc(procs, 190, "WS2_32.dll", "inet_pton").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Family, address(pszAddrString), address(pAddrBuf))

fun inet_pton(Family: Int, pszAddrString: CValuesRef<*>?, pAddrBuf: CValuesRef<*>?): Int = memScoped { inet_pton(Family, pszAddrString?.getPointer(this), pAddrBuf?.getPointer(this)) }

fun InetPtonW(Family: Int, pszAddrString: CPointer<*>?, pAddrBuf: CPointer<*>?): Int = proc(procs, 191, "WS2_32.dll", "InetPtonW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(Family, address(pszAddrString), address(pAddrBuf))

fun InetPtonW(Family: Int, pszAddrString: CValuesRef<*>?, pAddrBuf: CValuesRef<*>?): Int = memScoped { InetPtonW(Family, pszAddrString?.getPointer(this), pAddrBuf?.getPointer(this)) }

fun inet_ntop(Family: Int, pAddr: CPointer<*>?, pStringBuf: CPointer<*>?, StringBufSize: ULong): COpaquePointer? = proc(procs, 192, "WS2_32.dll", "inet_ntop").toCPointer<CFunction<(Int, Long, Long, Long) -> Long>>()!!(Family, address(pAddr), address(pStringBuf), StringBufSize.toLong()).toCPointer<COpaque>()

fun inet_ntop(Family: Int, pAddr: CValuesRef<*>?, pStringBuf: CValuesRef<*>?, StringBufSize: ULong): COpaquePointer? = memScoped { inet_ntop(Family, pAddr?.getPointer(this), pStringBuf?.getPointer(this), StringBufSize) }

fun InetNtopW(Family: Int, pAddr: CPointer<*>?, pStringBuf: CPointer<*>?, StringBufSize: ULong): COpaquePointer? = proc(procs, 193, "WS2_32.dll", "InetNtopW").toCPointer<CFunction<(Int, Long, Long, Long) -> Long>>()!!(Family, address(pAddr), address(pStringBuf), StringBufSize.toLong()).toCPointer<COpaque>()

fun InetNtopW(Family: Int, pAddr: CValuesRef<*>?, pStringBuf: CValuesRef<*>?, StringBufSize: ULong): COpaquePointer? = memScoped { InetNtopW(Family, pAddr?.getPointer(this), pStringBuf?.getPointer(this), StringBufSize) }

fun WSASetSocketSecurity(Socket: ULong, SecuritySettings: CPointer<*>?, SecuritySettingsLen: UInt, Overlapped: CPointer<*>?, CompletionRoutine: CPointer<*>?): Int = proc(procs, 194, "fwpuclnt.dll", "WSASetSocketSecurity").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(Socket.toLong(), address(SecuritySettings), SecuritySettingsLen.toInt(), address(Overlapped), address(CompletionRoutine))

fun WSASetSocketSecurity(Socket: ULong, SecuritySettings: CValuesRef<*>?, SecuritySettingsLen: UInt, Overlapped: CValuesRef<*>?, CompletionRoutine: CValuesRef<*>?): Int = memScoped { WSASetSocketSecurity(Socket, SecuritySettings?.getPointer(this), SecuritySettingsLen, Overlapped?.getPointer(this), CompletionRoutine?.getPointer(this)) }

fun WSAQuerySocketSecurity(Socket: ULong, SecurityQueryTemplate: CPointer<*>?, SecurityQueryTemplateLen: UInt, SecurityQueryInfo: CPointer<*>?, SecurityQueryInfoLen: CPointer<*>?, Overlapped: CPointer<*>?, CompletionRoutine: CPointer<*>?): Int = proc(procs, 195, "fwpuclnt.dll", "WSAQuerySocketSecurity").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(Socket.toLong(), address(SecurityQueryTemplate), SecurityQueryTemplateLen.toInt(), address(SecurityQueryInfo), address(SecurityQueryInfoLen), address(Overlapped), address(CompletionRoutine))

fun WSAQuerySocketSecurity(Socket: ULong, SecurityQueryTemplate: CValuesRef<*>?, SecurityQueryTemplateLen: UInt, SecurityQueryInfo: CValuesRef<*>?, SecurityQueryInfoLen: CValuesRef<*>?, Overlapped: CValuesRef<*>?, CompletionRoutine: CValuesRef<*>?): Int = memScoped { WSAQuerySocketSecurity(Socket, SecurityQueryTemplate?.getPointer(this), SecurityQueryTemplateLen, SecurityQueryInfo?.getPointer(this), SecurityQueryInfoLen?.getPointer(this), Overlapped?.getPointer(this), CompletionRoutine?.getPointer(this)) }

fun WSASetSocketPeerTargetName(Socket: ULong, PeerTargetName: CPointer<*>?, PeerTargetNameLen: UInt, Overlapped: CPointer<*>?, CompletionRoutine: CPointer<*>?): Int = proc(procs, 196, "fwpuclnt.dll", "WSASetSocketPeerTargetName").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(Socket.toLong(), address(PeerTargetName), PeerTargetNameLen.toInt(), address(Overlapped), address(CompletionRoutine))

fun WSASetSocketPeerTargetName(Socket: ULong, PeerTargetName: CValuesRef<*>?, PeerTargetNameLen: UInt, Overlapped: CValuesRef<*>?, CompletionRoutine: CValuesRef<*>?): Int = memScoped { WSASetSocketPeerTargetName(Socket, PeerTargetName?.getPointer(this), PeerTargetNameLen, Overlapped?.getPointer(this), CompletionRoutine?.getPointer(this)) }

fun WSADeleteSocketPeerTargetName(Socket: ULong, PeerAddr: CPointer<*>?, PeerAddrLen: UInt, Overlapped: CPointer<*>?, CompletionRoutine: CPointer<*>?): Int = proc(procs, 197, "fwpuclnt.dll", "WSADeleteSocketPeerTargetName").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(Socket.toLong(), address(PeerAddr), PeerAddrLen.toInt(), address(Overlapped), address(CompletionRoutine))

fun WSADeleteSocketPeerTargetName(Socket: ULong, PeerAddr: CValuesRef<*>?, PeerAddrLen: UInt, Overlapped: CValuesRef<*>?, CompletionRoutine: CValuesRef<*>?): Int = memScoped { WSADeleteSocketPeerTargetName(Socket, PeerAddr?.getPointer(this), PeerAddrLen, Overlapped?.getPointer(this), CompletionRoutine?.getPointer(this)) }

fun WSAImpersonateSocketPeer(Socket: ULong, PeerAddr: CPointer<*>?, PeerAddrLen: UInt): Int = proc(procs, 198, "fwpuclnt.dll", "WSAImpersonateSocketPeer").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(Socket.toLong(), address(PeerAddr), PeerAddrLen.toInt())

fun WSAImpersonateSocketPeer(Socket: ULong, PeerAddr: CValuesRef<*>?, PeerAddrLen: UInt): Int = memScoped { WSAImpersonateSocketPeer(Socket, PeerAddr?.getPointer(this), PeerAddrLen) }

fun WSARevertImpersonation(): Int = proc(procs, 199, "fwpuclnt.dll", "WSARevertImpersonation").toCPointer<CFunction<() -> Int>>()!!()

fun SetSocketMediaStreamingMode(value0: Int): Int = proc(procs, 200, "Windows.Networking.dll", "SetSocketMediaStreamingMode").toCPointer<CFunction<(Int) -> Int>>()!!(value0)

fun WSCWriteProviderOrder(lpwdCatalogEntryId: CPointer<*>?, dwNumberOfEntries: UInt): Int = proc(procs, 201, "WS2_32.dll", "WSCWriteProviderOrder").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpwdCatalogEntryId), dwNumberOfEntries.toInt())

fun WSCWriteProviderOrder(lpwdCatalogEntryId: CValuesRef<*>?, dwNumberOfEntries: UInt): Int = memScoped { WSCWriteProviderOrder(lpwdCatalogEntryId?.getPointer(this), dwNumberOfEntries) }

fun WSCWriteNameSpaceOrder(lpProviderId: CPointer<*>?, dwNumberOfEntries: UInt): Int = proc(procs, 202, "WS2_32.dll", "WSCWriteNameSpaceOrder").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpProviderId), dwNumberOfEntries.toInt())

fun WSCWriteNameSpaceOrder(lpProviderId: CValuesRef<*>?, dwNumberOfEntries: UInt): Int = memScoped { WSCWriteNameSpaceOrder(lpProviderId?.getPointer(this), dwNumberOfEntries) }

class CMSGHDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cmsg_len: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var cmsg_level: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var cmsg_type: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
}

typealias CONTROL_CHANNEL_TRIGGER_STATUS = Int

const val CONTROL_CHANNEL_TRIGGER_STATUS_INVALID: Int = 0

const val CONTROL_CHANNEL_TRIGGER_STATUS_SOFTWARE_SLOT_ALLOCATED: Int = 1

const val CONTROL_CHANNEL_TRIGGER_STATUS_HARDWARE_SLOT_ALLOCATED: Int = 2

const val CONTROL_CHANNEL_TRIGGER_STATUS_POLICY_ERROR: Int = 3

const val CONTROL_CHANNEL_TRIGGER_STATUS_SYSTEM_ERROR: Int = 4

const val CONTROL_CHANNEL_TRIGGER_STATUS_TRANSPORT_DISCONNECTED: Int = 5

const val CONTROL_CHANNEL_TRIGGER_STATUS_SERVICE_UNAVAILABLE: Int = 6

class CSADDR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val LocalAddr: SOCKET_ADDRESS get() = memberAt(0L)
    val RemoteAddr: SOCKET_ADDRESS get() = memberAt(16L)
    var iSocketType: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var iProtocol: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
}

class DL_EI48(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    val Byte: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class DL_EI64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(5, 1)

    val Byte: CPointer<UByteVar> get() = arrayMemberAt(0L)
}

class DL_EUI48(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(6, 1)

        val Oui: DL_OUI get() = memberAt(0L)
        val Ei48: DL_EI48 get() = memberAt(3L)
    }

    val Byte: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class DL_EUI64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(5, 1)

            class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(5, 1)

                var Type: UByte
                    get() = memberAt<UByteVar>(0L).value
                    set(value) {
                        memberAt<UByteVar>(0L).value = value
                    }
                var Tse: UByte
                    get() = memberAt<UByteVar>(1L).value
                    set(value) {
                        memberAt<UByteVar>(1L).value = value
                    }
                val Ei48: DL_EI48 get() = memberAt(2L)
            }

            val Ei64: DL_EI64 get() = memberAt(0L)
            val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        }

        val Oui: DL_OUI get() = memberAt(0L)
        val Anonymous: _Anonymous_e__Union get() = memberAt(3L)
    }

    val Byte: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var Value: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class DL_OUI(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Byte: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
}

class DL_TEREDO_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 1)

            var Flags: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var MappedPort: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
            val MappedAddress: IN_ADDR get() = memberAt(4L)
        }

        val Eui64: DL_EUI64 get() = memberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(6L)
}

class DL_TEREDO_ADDRESS_PRV(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(30, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 1)

            var Flags: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var MappedPort: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
            val MappedAddress: IN_ADDR get() = memberAt(4L)
            val LocalAddress: IN_ADDR get() = memberAt(8L)
            var InterfaceIndex: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var LocalPort: UShort
                get() = memberAt<UShortVar>(16L).value
                set(value) {
                    memberAt<UShortVar>(16L).value = value
                }
            val DlDestination: DL_EUI48 get() = memberAt(18L)
        }

        val Eui64: DL_EUI64 get() = memberAt(0L)
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(6L)
}

class DL_TUNNEL_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var CompartmentId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val ScopeId: SCOPE_ID get() = memberAt(4L)
    val IpAddress: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class ETHERNET_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 2)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        var Type: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        var Length: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    val Destination: DL_EUI48 get() = memberAt(0L)
    val Source: DL_EUI48 get() = memberAt(6L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(12L)
}

typealias FALLBACK_INDEX = Int

const val FallbackIndexTcpFastopen: Int = 0

const val FallbackIndexMax: Int = 1

class FD_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(520, 8)

    var fd_count: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val fd_array: CPointer<ULongVar> get() = arrayMemberAt(8L)
}

class FLOWSPEC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var TokenRate: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TokenBucketSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PeakBandwidth: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Latency: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var DelayVariation: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var ServiceType: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MaxSduSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var MinimumPolicedSize: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class GROUP_FILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(272, 8)

    var gf_interface: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val gf_group: SOCKADDR_STORAGE get() = memberAt(8L)
    var gf_fmode: Int
        get() = memberAt<IntVar>(136L).value
        set(value) {
            memberAt<IntVar>(136L).value = value
        }
    var gf_numsrc: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    val gf_slist: CPointer<SOCKADDR_STORAGE> get() = arrayMemberAt(144L)
}

class GROUP_REQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var gr_interface: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val gr_group: SOCKADDR_STORAGE get() = memberAt(8L)
}

class GROUP_SOURCE_REQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(264, 8)

    var gsr_interface: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val gsr_group: SOCKADDR_STORAGE get() = memberAt(8L)
    val gsr_source: SOCKADDR_STORAGE get() = memberAt(136L)
}

class HOSTENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var h_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var h_aliases: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var h_addrtype: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
    var h_length: Short
        get() = memberAt<ShortVar>(18L).value
        set(value) {
            memberAt<ShortVar>(18L).value = value
        }
    var h_addr_list: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias ICMP4_TIME_EXCEED_CODE = Int

const val ICMP4_TIME_EXCEED_TRANSIT: Int = 0

const val ICMP4_TIME_EXCEED_REASSEMBLY: Int = 1

typealias ICMP4_UNREACH_CODE = Int

const val ICMP4_UNREACH_NET: Int = 0

const val ICMP4_UNREACH_HOST: Int = 1

const val ICMP4_UNREACH_PROTOCOL: Int = 2

const val ICMP4_UNREACH_PORT: Int = 3

const val ICMP4_UNREACH_FRAG_NEEDED: Int = 4

const val ICMP4_UNREACH_SOURCEROUTE_FAILED: Int = 5

const val ICMP4_UNREACH_NET_UNKNOWN: Int = 6

const val ICMP4_UNREACH_HOST_UNKNOWN: Int = 7

const val ICMP4_UNREACH_ISOLATED: Int = 8

const val ICMP4_UNREACH_NET_ADMIN: Int = 9

const val ICMP4_UNREACH_HOST_ADMIN: Int = 10

const val ICMP4_UNREACH_NET_TOS: Int = 11

const val ICMP4_UNREACH_HOST_TOS: Int = 12

const val ICMP4_UNREACH_ADMIN: Int = 13

class ICMPV4_ADDRESS_MASK_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Header: ICMP_MESSAGE get() = memberAt(0L)
    var AddressMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class ICMPV4_ROUTER_ADVERT_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val RouterAdvertAddr: IN_ADDR get() = memberAt(0L)
    var PreferenceLevel: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class ICMPV4_ROUTER_ADVERT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val RaHeader: ICMP_MESSAGE get() = memberAt(0L)
}

class ICMPV4_ROUTER_SOLICIT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val RsHeader: ICMP_MESSAGE get() = memberAt(0L)
}

class ICMPV4_TIMESTAMP_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val Header: ICMP_MESSAGE get() = memberAt(0L)
    var OriginateTimestamp: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var ReceiveTimestamp: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var TransmitTimestamp: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class ICMP_ERROR_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val srcaddress: SOCKADDR_INET get() = memberAt(0L)
    var protocol: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var type: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
    var code: UByte
        get() = memberAt<UByteVar>(33L).value
        set(value) {
            memberAt<UByteVar>(33L).value = value
        }
}

class ICMP_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Code: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Checksum: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class ICMP_MESSAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        val Data32: CPointer<UIntVar> get() = arrayMemberAt(0L)
        val Data16: CPointer<UShortVar> get() = arrayMemberAt(0L)
        val Data8: CPointer<UByteVar> get() = arrayMemberAt(0L)
    }

    val Header: ICMP_HEADER get() = memberAt(0L)
    val Data: _Data_e__Union get() = memberAt(4L)
}

class IGMPV3_QUERY_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var MaxRespCode: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var QueriersQueryInterfaceCode: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var Type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(1L)
    var Checksum: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val MulticastAddress: IN_ADDR get() = memberAt(4L)
    var _bitfield: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(9L)
    var SourceCount: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
}

class IGMPV3_REPORT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var Type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Checksum: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved2: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var RecordCount: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class IGMPV3_REPORT_RECORD_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AuxillaryDataLength: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var SourceCount: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val MulticastAddress: IN_ADDR get() = memberAt(4L)
}

class IGMP_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var VersionType: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var Reserved: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var MaxRespTime: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        var Code: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(1L)
    var Checksum: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val MulticastAddress: IN_ADDR get() = memberAt(4L)
}

typealias IGMP_MAX_RESP_CODE_TYPE = Int

const val IGMP_MAX_RESP_CODE_TYPE_NORMAL: Int = 0

const val IGMP_MAX_RESP_CODE_TYPE_FLOAT: Int = 1

class IN6_ADDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 2)

        val Byte: CPointer<UByteVar> get() = arrayMemberAt(0L)
        val Word: CPointer<UShortVar> get() = arrayMemberAt(0L)
    }

    val u: _u_e__Union get() = memberAt(0L)
}

class IN6_PKTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val ipi6_addr: IN6_ADDR get() = memberAt(0L)
    var ipi6_ifindex: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class IN6_PKTINFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val pkt_info: IN6_PKTINFO get() = memberAt(0L)
    val scope_id: SCOPE_ID get() = memberAt(20L)
}

class INET_PORT_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var StartPort: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var NumberOfPorts: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class INET_PORT_RESERVATION_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var OwningPid: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class INET_PORT_RESERVATION_INSTANCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    val Reservation: INET_PORT_RANGE get() = memberAt(0L)
    val Token: INET_PORT_RESERVATION_TOKEN get() = memberAt(8L)
}

class INET_PORT_RESERVATION_TOKEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Token: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class INTERFACE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var iiFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val iiAddress: sockaddr_gen get() = memberAt(4L)
    val iiBroadcastAddress: sockaddr_gen get() = memberAt(28L)
    val iiNetmask: sockaddr_gen get() = memberAt(52L)
}

class INTERFACE_INFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var iiFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val iiAddress: SOCKET_ADDRESS get() = memberAt(8L)
    val iiBroadcastAddress: SOCKET_ADDRESS get() = memberAt(24L)
    val iiNetmask: SOCKET_ADDRESS get() = memberAt(40L)
}

class IN_ADDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _S_un_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _S_un_b_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            var s_b1: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var s_b2: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            var s_b3: UByte
                get() = memberAt<UByteVar>(2L).value
                set(value) {
                    memberAt<UByteVar>(2L).value = value
                }
            var s_b4: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        class _S_un_w_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 2)

            var s_w1: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            var s_w2: UShort
                get() = memberAt<UShortVar>(2L).value
                set(value) {
                    memberAt<UShortVar>(2L).value = value
                }
        }

        val S_un_b: _S_un_b_e__Struct get() = memberAt(0L)
        val S_un_w: _S_un_w_e__Struct get() = memberAt(0L)
        var S_addr: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val S_un: _S_un_e__Union get() = memberAt(0L)
}

class IN_PKTINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val ipi_addr: IN_ADDR get() = memberAt(0L)
    var ipi_ifindex: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IN_PKTINFO_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val pkt_info: IN_PKTINFO get() = memberAt(0L)
    val scope_id: SCOPE_ID get() = memberAt(8L)
}

class IN_RECVERR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var protocol: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var info: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var type: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var code: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
}

typealias IPPROTO = Int

const val IPPROTO_HOPOPTS: Int = 0

const val IPPROTO_ICMP: Int = 1

const val IPPROTO_IGMP: Int = 2

const val IPPROTO_GGP: Int = 3

const val IPPROTO_IPV4: Int = 4

const val IPPROTO_ST: Int = 5

const val IPPROTO_TCP: Int = 6

const val IPPROTO_CBT: Int = 7

const val IPPROTO_EGP: Int = 8

const val IPPROTO_IGP: Int = 9

const val IPPROTO_PUP: Int = 12

const val IPPROTO_UDP: Int = 17

const val IPPROTO_IDP: Int = 22

const val IPPROTO_RDP: Int = 27

const val IPPROTO_IPV6: Int = 41

const val IPPROTO_ROUTING: Int = 43

const val IPPROTO_FRAGMENT: Int = 44

const val IPPROTO_ESP: Int = 50

const val IPPROTO_AH: Int = 51

const val IPPROTO_ICMPV6: Int = 58

const val IPPROTO_NONE: Int = 59

const val IPPROTO_DSTOPTS: Int = 60

const val IPPROTO_ND: Int = 77

const val IPPROTO_ICLFXBM: Int = 78

const val IPPROTO_PIM: Int = 103

const val IPPROTO_PGM: Int = 113

const val IPPROTO_L2TP: Int = 115

const val IPPROTO_SCTP: Int = 132

const val IPPROTO_RAW: Int = 255

const val IPPROTO_MAX: Int = 256

const val IPPROTO_RESERVED_RAW: Int = 257

const val IPPROTO_RESERVED_IPSEC: Int = 258

const val IPPROTO_RESERVED_IPSECOFFLOAD: Int = 259

const val IPPROTO_RESERVED_WNV: Int = 260

const val IPPROTO_RESERVED_MAX: Int = 261

const val IPPROTO_IP: Int = 0

const val IPPROTO_RM: Int = 113

class IPTLS_METADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var SequenceNumber: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
}

class IPV4_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var VersionAndHeaderLength: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var TypeOfServiceAndEcnField: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous3_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        var FlagsAndOffset: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous1: _Anonymous1_e__Union get() = memberAt(0L)
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(1L)
    var TotalLength: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Identification: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    val Anonymous3: _Anonymous3_e__Union get() = memberAt(6L)
    var TimeToLive: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var Protocol: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var HeaderChecksum: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    val SourceAddress: IN_ADDR get() = memberAt(12L)
    val DestinationAddress: IN_ADDR get() = memberAt(16L)
}

class IPV4_OPTION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var OptionType: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var OptionLength: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

typealias IPV4_OPTION_TYPE = Int

const val IP_OPT_EOL: Int = 0

const val IP_OPT_NOP: Int = 1

const val IP_OPT_SECURITY: Int = 130

const val IP_OPT_LSRR: Int = 131

const val IP_OPT_TS: Int = 68

const val IP_OPT_RR: Int = 7

const val IP_OPT_SSRR: Int = 137

const val IP_OPT_SID: Int = 136

const val IP_OPT_ROUTER_ALERT: Int = 148

const val IP_OPT_MULTIDEST: Int = 149

class IPV4_ROUTING_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    val OptionHeader: IPV4_OPTION_HEADER get() = memberAt(0L)
    var Pointer: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class IPV4_TIMESTAMP_OPTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var FlagsOverflow: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val OptionHeader: IPV4_OPTION_HEADER get() = memberAt(0L)
    var Pointer: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(3L)
}

class IPV6_EXTENSION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var NextHeader: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class IPV6_FRAGMENT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var OffsetAndFlags: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
    }

    var NextHeader: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Reserved: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(2L)
    var Id: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class IPV6_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var VersionClassFlow: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var PayloadLength: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var NextHeader: UByte
        get() = memberAt<UByteVar>(6L).value
        set(value) {
            memberAt<UByteVar>(6L).value = value
        }
    var HopLimit: UByte
        get() = memberAt<UByteVar>(7L).value
        set(value) {
            memberAt<UByteVar>(7L).value = value
        }
    val SourceAddress: IN6_ADDR get() = memberAt(8L)
    val DestinationAddress: IN6_ADDR get() = memberAt(24L)
}

class IPV6_MREQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val ipv6mr_multiaddr: IN6_ADDR get() = memberAt(0L)
    var ipv6mr_interface: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class IPV6_NEIGHBOR_ADVERTISEMENT_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(1L)
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var Value: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class IPV6_OPTION_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var Type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var DataLength: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class IPV6_OPTION_JUMBOGRAM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    val Header: IPV6_OPTION_HEADER get() = memberAt(0L)
    val JumbogramLength: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class IPV6_OPTION_ROUTER_ALERT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    val Header: IPV6_OPTION_HEADER get() = memberAt(0L)
    val Value: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

typealias IPV6_OPTION_TYPE = Int

const val IP6OPT_PAD1: Int = 0

const val IP6OPT_PADN: Int = 1

const val IP6OPT_TUNNEL_LIMIT: Int = 4

const val IP6OPT_ROUTER_ALERT: Int = 5

const val IP6OPT_JUMBO: Int = 194

const val IP6OPT_NSAP_ADDR: Int = 195

class IPV6_ROUTER_ADVERTISEMENT_FLAGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        var _bitfield: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    var Value: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class IPV6_ROUTING_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 1)

    var NextHeader: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var RoutingType: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    var SegmentsLeft: UByte
        get() = memberAt<UByteVar>(3L).value
        set(value) {
            memberAt<UByteVar>(3L).value = value
        }
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class IPX_ADDRESS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var adapternum: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val netnum: CPointer<UByteVar> get() = arrayMemberAt(4L)
    val nodenum: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var wan: UByte
        get() = memberAt<UByteVar>(14L).value
        set(value) {
            memberAt<UByteVar>(14L).value = value
        }
    var status: UByte
        get() = memberAt<UByteVar>(15L).value
        set(value) {
            memberAt<UByteVar>(15L).value = value
        }
    var maxpkt: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var linkspeed: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class IPX_NETNUM_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val netnum: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var hopcount: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var netdelay: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var cardnum: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val router: CPointer<UByteVar> get() = arrayMemberAt(12L)
}

class IPX_SPXCONNSTATUS_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 2)

    var ConnectionState: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var WatchDogActive: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var LocalConnectionId: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var RemoteConnectionId: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var LocalSequenceNumber: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var LocalAckNumber: UShort
        get() = memberAt<UShortVar>(8L).value
        set(value) {
            memberAt<UShortVar>(8L).value = value
        }
    var LocalAllocNumber: UShort
        get() = memberAt<UShortVar>(10L).value
        set(value) {
            memberAt<UShortVar>(10L).value = value
        }
    var RemoteAckNumber: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
    var RemoteAllocNumber: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var LocalSocket: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    val ImmediateAddress: CPointer<UByteVar> get() = arrayMemberAt(18L)
    val RemoteNetwork: CPointer<UByteVar> get() = arrayMemberAt(24L)
    val RemoteNode: CPointer<UByteVar> get() = arrayMemberAt(28L)
    var RemoteSocket: UShort
        get() = memberAt<UShortVar>(34L).value
        set(value) {
            memberAt<UShortVar>(34L).value = value
        }
    var RetransmissionCount: UShort
        get() = memberAt<UShortVar>(36L).value
        set(value) {
            memberAt<UShortVar>(36L).value = value
        }
    var EstimatedRoundTripDelay: UShort
        get() = memberAt<UShortVar>(38L).value
        set(value) {
            memberAt<UShortVar>(38L).value = value
        }
    var RetransmittedPackets: UShort
        get() = memberAt<UShortVar>(40L).value
        set(value) {
            memberAt<UShortVar>(40L).value = value
        }
    var SuppressedPacket: UShort
        get() = memberAt<UShortVar>(42L).value
        set(value) {
            memberAt<UShortVar>(42L).value = value
        }
}

class IP_MREQ(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val imr_multiaddr: IN_ADDR get() = memberAt(0L)
    val imr_interface: IN_ADDR get() = memberAt(4L)
}

class IP_MREQ_SOURCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val imr_multiaddr: IN_ADDR get() = memberAt(0L)
    val imr_sourceaddr: IN_ADDR get() = memberAt(4L)
    val imr_interface: IN_ADDR get() = memberAt(8L)
}

class IP_MSFILTER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    val imsf_multiaddr: IN_ADDR get() = memberAt(0L)
    val imsf_interface: IN_ADDR get() = memberAt(4L)
    var imsf_fmode: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var imsf_numsrc: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    val imsf_slist: CPointer<IN_ADDR> get() = arrayMemberAt(16L)
}

typealias IP_OPTION_TIMESTAMP_FLAGS = Int

const val IP_OPTION_TIMESTAMP_ONLY: Int = 0

const val IP_OPTION_TIMESTAMP_ADDRESS: Int = 1

const val IP_OPTION_TIMESTAMP_SPECIFIC_ADDRESS: Int = 3

class LINGER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var l_onoff: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var l_linger: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class LM_IRPARMS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var nTXDataBytes: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var nRXDataBytes: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nBaudRate: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var thresholdTime: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var discTime: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var nMSLinkTurn: UShort
        get() = memberAt<UShortVar>(20L).value
        set(value) {
            memberAt<UShortVar>(20L).value = value
        }
    var nTXPackets: UByte
        get() = memberAt<UByteVar>(22L).value
        set(value) {
            memberAt<UByteVar>(22L).value = value
        }
    var nRXPackets: UByte
        get() = memberAt<UByteVar>(23L).value
        set(value) {
            memberAt<UByteVar>(23L).value = value
        }
}

class MLDV2_QUERY_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 2)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        var MaxRespCode: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var QueriersQueryInterfaceCode: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val IcmpHeader: ICMP_HEADER get() = memberAt(0L)
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(4L)
    var Reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val MulticastAddress: IN6_ADDR get() = memberAt(8L)
    var _bitfield: UByte
        get() = memberAt<UByteVar>(24L).value
        set(value) {
            memberAt<UByteVar>(24L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(25L)
    var SourceCount: UShort
        get() = memberAt<UShortVar>(26L).value
        set(value) {
            memberAt<UShortVar>(26L).value = value
        }
}

class MLDV2_REPORT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    val IcmpHeader: ICMP_HEADER get() = memberAt(0L)
    var Reserved: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var RecordCount: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class MLDV2_REPORT_RECORD_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 2)

    var Type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var AuxillaryDataLength: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var SourceCount: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val MulticastAddress: IN6_ADDR get() = memberAt(4L)
}

class MLD_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 2)

    val IcmpHeader: ICMP_HEADER get() = memberAt(0L)
    var MaxRespTime: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val MulticastAddress: IN6_ADDR get() = memberAt(8L)
}

typealias MLD_MAX_RESP_CODE_TYPE = Int

const val MLD_MAX_RESP_CODE_TYPE_NORMAL: Int = 0

const val MLD_MAX_RESP_CODE_TYPE_FLOAT: Int = 1

typealias MULTICAST_MODE_TYPE = Int

const val MCAST_INCLUDE: Int = 0

const val MCAST_EXCLUDE: Int = 1

class NAPI_DOMAIN_DESCRIPTION_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var AuthLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cchDomainName: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var OffsetNextDomainDescription: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var OffsetThisDomainName: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class NAPI_PROVIDER_INSTALLATION_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwProviderType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var fSupportsWildCard: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var cDomains: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var OffsetFirstDomain: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias NAPI_PROVIDER_LEVEL = Int

const val ProviderLevel_None: Int = 0

const val ProviderLevel_Secondary: Int = 1

const val ProviderLevel_Primary: Int = 2

typealias NAPI_PROVIDER_TYPE = Int

const val ProviderType_Application: Int = 1

const val ProviderType_Service: Int = 2

class ND_NEIGHBOR_ADVERT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val nd_na_hdr: ICMP_MESSAGE get() = memberAt(0L)
    val nd_na_target: IN6_ADDR get() = memberAt(8L)
}

class ND_NEIGHBOR_SOLICIT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val nd_ns_hdr: ICMP_MESSAGE get() = memberAt(0L)
    val nd_ns_target: IN6_ADDR get() = memberAt(8L)
}

class ND_OPTION_DNSSL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nd_opt_dnssl_type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var nd_opt_dnssl_len: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var nd_opt_dnssl_reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var nd_opt_dnssl_lifetime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class ND_OPTION_HDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var nd_opt_type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var nd_opt_len: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class ND_OPTION_MTU(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nd_opt_mtu_type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var nd_opt_mtu_len: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var nd_opt_mtu_reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var nd_opt_mtu_mtu: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class ND_OPTION_PREF64(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        var nd_opt_p64_lifetime_plc: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var nd_opt_p64_type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var nd_opt_p64_len: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(2L)
    val nd_opt_p64_prefix: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

class ND_OPTION_PREFIX_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    class _Anonymous1_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Flags_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var nd_opt_pi_flags_reserved: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Flags: _Flags_e__Struct get() = memberAt(0L)
    }

    class _Anonymous2_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 1)

            val nd_opt_pi_reserved3: CPointer<UByteVar> get() = arrayMemberAt(0L)
            var nd_opt_pi_site_prefix_len: UByte
                get() = memberAt<UByteVar>(3L).value
                set(value) {
                    memberAt<UByteVar>(3L).value = value
                }
        }

        var nd_opt_pi_reserved2: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    var nd_opt_pi_type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var nd_opt_pi_len: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var nd_opt_pi_prefix_len: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val Anonymous1: _Anonymous1_e__Union get() = memberAt(3L)
    var nd_opt_pi_valid_time: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var nd_opt_pi_preferred_time: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Anonymous2: _Anonymous2_e__Union get() = memberAt(12L)
    val nd_opt_pi_prefix: IN6_ADDR get() = memberAt(16L)
}

class ND_OPTION_RDNSS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nd_opt_rdnss_type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var nd_opt_rdnss_len: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var nd_opt_rdnss_reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var nd_opt_rdnss_lifetime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class ND_OPTION_RD_HDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var nd_opt_rh_type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var nd_opt_rh_len: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var nd_opt_rh_reserved1: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var nd_opt_rh_reserved2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class ND_OPTION_ROUTE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1, 1)

        class _Flags_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            var _bitfield: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
        }

        var nd_opt_ri_flags_reserved: UByte
            get() = memberAt<UByteVar>(0L).value
            set(value) {
                memberAt<UByteVar>(0L).value = value
            }
        val Flags: _Flags_e__Struct get() = memberAt(0L)
    }

    var nd_opt_ri_type: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var nd_opt_ri_len: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var nd_opt_ri_prefix_len: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(3L)
    var nd_opt_ri_route_lifetime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val nd_opt_ri_prefix: IN6_ADDR get() = memberAt(8L)
}

typealias ND_OPTION_TYPE = Int

const val ND_OPT_SOURCE_LINKADDR: Int = 1

const val ND_OPT_TARGET_LINKADDR: Int = 2

const val ND_OPT_PREFIX_INFORMATION: Int = 3

const val ND_OPT_REDIRECTED_HEADER: Int = 4

const val ND_OPT_MTU: Int = 5

const val ND_OPT_NBMA_SHORTCUT_LIMIT: Int = 6

const val ND_OPT_ADVERTISEMENT_INTERVAL: Int = 7

const val ND_OPT_HOME_AGENT_INFORMATION: Int = 8

const val ND_OPT_SOURCE_ADDR_LIST: Int = 9

const val ND_OPT_TARGET_ADDR_LIST: Int = 10

const val ND_OPT_ROUTE_INFO: Int = 24

const val ND_OPT_RDNSS: Int = 25

const val ND_OPT_DNSSL: Int = 31

const val ND_OPT_PREF64: Int = 38

typealias ND_OPT_PREF64_PREFIX_LENGTH_CODE = Int

const val ND_OPT_PREF64_PREFIX_LENGTH_96: Int = 0

const val ND_OPT_PREF64_PREFIX_LENGTH_64: Int = 1

const val ND_OPT_PREF64_PREFIX_LENGTH_56: Int = 2

const val ND_OPT_PREF64_PREFIX_LENGTH_48: Int = 3

const val ND_OPT_PREF64_PREFIX_LENGTH_40: Int = 4

const val ND_OPT_PREF64_PREFIX_LENGTH_32: Int = 5

class ND_REDIRECT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 4)

    val nd_rd_hdr: ICMP_MESSAGE get() = memberAt(0L)
    val nd_rd_target: IN6_ADDR get() = memberAt(8L)
    val nd_rd_dst: IN6_ADDR get() = memberAt(24L)
}

class ND_ROUTER_ADVERT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val nd_ra_hdr: ICMP_MESSAGE get() = memberAt(0L)
    var nd_ra_reachable: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var nd_ra_retransmit: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

class ND_ROUTER_SOLICIT_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    val nd_rs_hdr: ICMP_MESSAGE get() = memberAt(0L)
}

class NETRESOURCE2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwScope: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwUsage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwDisplayType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpRemoteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ns_info: NS_INFOA get() = memberAt(40L)
    val ServiceType: GUID get() = memberAt(56L)
    var dwProtocols: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var lpiProtocols: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class NETRESOURCE2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwScope: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwUsage: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwDisplayType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpLocalName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpRemoteName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ns_info: NS_INFOA get() = memberAt(40L)
    val ServiceType: GUID get() = memberAt(56L)
    var dwProtocols: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var lpiProtocols: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class NLA_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1048, 4)

    class _header_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(12, 4)

        var type: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        var dwSize: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
        var nextOffset: UInt
            get() = memberAt<UIntVar>(8L).value
            set(value) {
                memberAt<UIntVar>(8L).value = value
            }
    }

    class _data_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1036, 4)

        class _interfaceData_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(12, 4)

            var dwType: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var dwSpeed: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            val adapterName: CPointer<ByteVar> get() = arrayMemberAt(8L)
        }

        class _locationData_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1, 1)

            val information: CPointer<ByteVar> get() = arrayMemberAt(0L)
        }

        class _connectivity_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 4)

            var type: Int
                get() = memberAt<IntVar>(0L).value
                set(value) {
                    memberAt<IntVar>(0L).value = value
                }
            var internet: Int
                get() = memberAt<IntVar>(4L).value
                set(value) {
                    memberAt<IntVar>(4L).value = value
                }
        }

        class _ICS_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1036, 4)

            class _remote_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
                companion object : CStructVar.Type(1036, 4)

                var speed: UInt
                    get() = memberAt<UIntVar>(0L).value
                    set(value) {
                        memberAt<UIntVar>(0L).value = value
                    }
                var type: UInt
                    get() = memberAt<UIntVar>(4L).value
                    set(value) {
                        memberAt<UIntVar>(4L).value = value
                    }
                var state: UInt
                    get() = memberAt<UIntVar>(8L).value
                    set(value) {
                        memberAt<UIntVar>(8L).value = value
                    }
                val machineName: CPointer<UShortVar> get() = arrayMemberAt(12L)
                val sharedAdapterName: CPointer<UShortVar> get() = arrayMemberAt(524L)
            }

            val remote: _remote_e__Struct get() = memberAt(0L)
        }

        val rawData: CPointer<ByteVar> get() = arrayMemberAt(0L)
        val interfaceData: _interfaceData_e__Struct get() = memberAt(0L)
        val locationData: _locationData_e__Struct get() = memberAt(0L)
        val connectivity: _connectivity_e__Struct get() = memberAt(0L)
        val ICS: _ICS_e__Struct get() = memberAt(0L)
    }

    val header: _header_e__Struct get() = memberAt(0L)
    val data: _data_e__Union get() = memberAt(12L)
}

typealias NLA_BLOB_DATA_TYPE = Int

const val NLA_RAW_DATA: Int = 0

const val NLA_INTERFACE: Int = 1

const val NLA_802_1X_LOCATION: Int = 2

const val NLA_CONNECTIVITY: Int = 3

const val NLA_ICS: Int = 4

typealias NLA_CONNECTIVITY_TYPE = Int

const val NLA_NETWORK_AD_HOC: Int = 0

const val NLA_NETWORK_MANAGED: Int = 1

const val NLA_NETWORK_UNMANAGED: Int = 2

const val NLA_NETWORK_UNKNOWN: Int = 3

typealias NLA_INTERNET = Int

const val NLA_INTERNET_UNKNOWN: Int = 0

const val NLA_INTERNET_NO: Int = 1

const val NLA_INTERNET_YES: Int = 2

typealias NL_ADDRESS_TYPE = Int

const val NlatUnspecified: Int = 0

const val NlatUnicast: Int = 1

const val NlatAnycast: Int = 2

const val NlatMulticast: Int = 3

const val NlatBroadcast: Int = 4

const val NlatInvalid: Int = 5

typealias NL_BANDWIDTH_FLAG = Int

const val NlbwDisabled: Int = 0

const val NlbwEnabled: Int = 1

const val NlbwUnchanged: Int = -1

class NL_BANDWIDTH_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Bandwidth: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Instability: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var BandwidthPeaked: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

typealias NL_DAD_STATE = Int

const val NldsInvalid: Int = 0

const val NldsTentative: Int = 1

const val NldsDuplicate: Int = 2

const val NldsDeprecated: Int = 3

const val NldsPreferred: Int = 4

const val IpDadStateInvalid: Int = 0

const val IpDadStateTentative: Int = 1

const val IpDadStateDuplicate: Int = 2

const val IpDadStateDeprecated: Int = 3

const val IpDadStatePreferred: Int = 4

typealias NL_INTERFACE_NETWORK_CATEGORY_STATE = Int

const val NlincCategoryUnknown: Int = 0

const val NlincPublic: Int = 1

const val NlincPrivate: Int = 2

const val NlincDomainAuthenticated: Int = 3

const val NlincCategoryStateMax: Int = 4

class NL_INTERFACE_OFFLOAD_ROD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var _bitfield: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

typealias NL_LINK_LOCAL_ADDRESS_BEHAVIOR = Int

const val LinkLocalAlwaysOff: Int = 0

const val LinkLocalDelayed: Int = 1

const val LinkLocalAlwaysOn: Int = 2

const val LinkLocalUnchanged: Int = -1

typealias NL_NEIGHBOR_STATE = Int

const val NlnsUnreachable: Int = 0

const val NlnsIncomplete: Int = 1

const val NlnsProbe: Int = 2

const val NlnsDelay: Int = 3

const val NlnsStale: Int = 4

const val NlnsReachable: Int = 5

const val NlnsPermanent: Int = 6

const val NlnsMaximum: Int = 7

typealias NL_NETWORK_CATEGORY = Int

const val NetworkCategoryPublic: Int = 0

const val NetworkCategoryPrivate: Int = 1

const val NetworkCategoryDomainAuthenticated: Int = 2

const val NetworkCategoryUnchanged: Int = -1

const val NetworkCategoryUnknown: Int = -1

typealias NL_NETWORK_CONNECTIVITY_COST_HINT = Int

const val NetworkConnectivityCostHintUnknown: Int = 0

const val NetworkConnectivityCostHintUnrestricted: Int = 1

const val NetworkConnectivityCostHintFixed: Int = 2

const val NetworkConnectivityCostHintVariable: Int = 3

class NL_NETWORK_CONNECTIVITY_HINT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var ConnectivityLevel: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var ConnectivityCost: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var ApproachingDataLimit: UByte
        get() = memberAt<UByteVar>(8L).value
        set(value) {
            memberAt<UByteVar>(8L).value = value
        }
    var OverDataLimit: UByte
        get() = memberAt<UByteVar>(9L).value
        set(value) {
            memberAt<UByteVar>(9L).value = value
        }
    var Roaming: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
}

typealias NL_NETWORK_CONNECTIVITY_LEVEL_HINT = Int

const val NetworkConnectivityLevelHintUnknown: Int = 0

const val NetworkConnectivityLevelHintNone: Int = 1

const val NetworkConnectivityLevelHintLocalAccess: Int = 2

const val NetworkConnectivityLevelHintInternetAccess: Int = 3

const val NetworkConnectivityLevelHintConstrainedInternetAccess: Int = 4

const val NetworkConnectivityLevelHintHidden: Int = 5

class NL_PATH_BANDWIDTH_ROD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Bandwidth: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Instability: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var BandwidthPeaked: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
}

typealias NL_PREFIX_ORIGIN = Int

const val IpPrefixOriginOther: Int = 0

const val IpPrefixOriginManual: Int = 1

const val IpPrefixOriginWellKnown: Int = 2

const val IpPrefixOriginDhcp: Int = 3

const val IpPrefixOriginRouterAdvertisement: Int = 4

const val IpPrefixOriginUnchanged: Int = 16

typealias NL_ROUTER_DISCOVERY_BEHAVIOR = Int

const val RouterDiscoveryDisabled: Int = 0

const val RouterDiscoveryEnabled: Int = 1

const val RouterDiscoveryDhcp: Int = 2

const val RouterDiscoveryUnchanged: Int = -1

typealias NL_ROUTE_ORIGIN = Int

const val NlroManual: Int = 0

const val NlroWellKnown: Int = 1

const val NlroDHCP: Int = 2

const val NlroRouterAdvertisement: Int = 3

const val Nlro6to4: Int = 4

typealias NL_ROUTE_PROTOCOL = Int

const val RouteProtocolOther: Int = 1

const val RouteProtocolLocal: Int = 2

const val RouteProtocolNetMgmt: Int = 3

const val RouteProtocolIcmp: Int = 4

const val RouteProtocolEgp: Int = 5

const val RouteProtocolGgp: Int = 6

const val RouteProtocolHello: Int = 7

const val RouteProtocolRip: Int = 8

const val RouteProtocolIsIs: Int = 9

const val RouteProtocolEsIs: Int = 10

const val RouteProtocolCisco: Int = 11

const val RouteProtocolBbn: Int = 12

const val RouteProtocolOspf: Int = 13

const val RouteProtocolBgp: Int = 14

const val RouteProtocolIdpr: Int = 15

const val RouteProtocolEigrp: Int = 16

const val RouteProtocolDvmrp: Int = 17

const val RouteProtocolRpl: Int = 18

const val RouteProtocolDhcp: Int = 19

const val MIB_IPPROTO_OTHER: Int = 1

const val PROTO_IP_OTHER: Int = 1

const val MIB_IPPROTO_LOCAL: Int = 2

const val PROTO_IP_LOCAL: Int = 2

const val MIB_IPPROTO_NETMGMT: Int = 3

const val PROTO_IP_NETMGMT: Int = 3

const val MIB_IPPROTO_ICMP: Int = 4

const val PROTO_IP_ICMP: Int = 4

const val MIB_IPPROTO_EGP: Int = 5

const val PROTO_IP_EGP: Int = 5

const val MIB_IPPROTO_GGP: Int = 6

const val PROTO_IP_GGP: Int = 6

const val MIB_IPPROTO_HELLO: Int = 7

const val PROTO_IP_HELLO: Int = 7

const val MIB_IPPROTO_RIP: Int = 8

const val PROTO_IP_RIP: Int = 8

const val MIB_IPPROTO_IS_IS: Int = 9

const val PROTO_IP_IS_IS: Int = 9

const val MIB_IPPROTO_ES_IS: Int = 10

const val PROTO_IP_ES_IS: Int = 10

const val MIB_IPPROTO_CISCO: Int = 11

const val PROTO_IP_CISCO: Int = 11

const val MIB_IPPROTO_BBN: Int = 12

const val PROTO_IP_BBN: Int = 12

const val MIB_IPPROTO_OSPF: Int = 13

const val PROTO_IP_OSPF: Int = 13

const val MIB_IPPROTO_BGP: Int = 14

const val PROTO_IP_BGP: Int = 14

const val MIB_IPPROTO_IDPR: Int = 15

const val PROTO_IP_IDPR: Int = 15

const val MIB_IPPROTO_EIGRP: Int = 16

const val PROTO_IP_EIGRP: Int = 16

const val MIB_IPPROTO_DVMRP: Int = 17

const val PROTO_IP_DVMRP: Int = 17

const val MIB_IPPROTO_RPL: Int = 18

const val PROTO_IP_RPL: Int = 18

const val MIB_IPPROTO_DHCP: Int = 19

const val PROTO_IP_DHCP: Int = 19

const val MIB_IPPROTO_NT_AUTOSTATIC: Int = 10002

const val PROTO_IP_NT_AUTOSTATIC: Int = 10002

const val MIB_IPPROTO_NT_STATIC: Int = 10006

const val PROTO_IP_NT_STATIC: Int = 10006

const val MIB_IPPROTO_NT_STATIC_NON_DOD: Int = 10007

const val PROTO_IP_NT_STATIC_NON_DOD: Int = 10007

typealias NL_SUFFIX_ORIGIN = Int

const val NlsoOther: Int = 0

const val NlsoManual: Int = 1

const val NlsoWellKnown: Int = 2

const val NlsoDhcp: Int = 3

const val NlsoLinkLayerAddress: Int = 4

const val NlsoRandom: Int = 5

const val IpSuffixOriginOther: Int = 0

const val IpSuffixOriginManual: Int = 1

const val IpSuffixOriginWellKnown: Int = 2

const val IpSuffixOriginDhcp: Int = 3

const val IpSuffixOriginLinkLayerAddress: Int = 4

const val IpSuffixOriginRandom: Int = 5

const val IpSuffixOriginUnchanged: Int = 16

class NPI_MODULEID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 4)

        val Guid: GUID get() = memberAt(0L)
        val IfLuid: platform.windows.LUID get() = memberAt(0L)
    }

    var Length: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias NPI_MODULEID_TYPE = Int

const val MIT_GUID: Int = 1

const val MIT_IF_LUID: Int = 2

class NSPV2_ROUTINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NSPv2Startup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NSPv2Cleanup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NSPv2LookupServiceBegin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var NSPv2LookupServiceNextEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NSPv2LookupServiceEnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var NSPv2SetServiceEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var NSPv2ClientSessionRundown: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
}

class NSP_ROUTINE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwMajorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwMinorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var NSPCleanup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var NSPLookupServiceBegin: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var NSPLookupServiceNext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var NSPLookupServiceEnd: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var NSPSetService: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var NSPInstallServiceClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var NSPRemoveServiceClass: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var NSPGetServiceClassInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var NSPIoctl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
}

class NS_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNameSpaceFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpNameSpace: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NS_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwNameSpaceFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var lpNameSpace: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class NS_SERVICE_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ServiceInfo: SERVICE_INFOA get() = memberAt(8L)
}

class NS_SERVICE_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val ServiceInfo: SERVICE_INFOW get() = memberAt(8L)
}

typealias PMTUD_STATE = Int

const val IP_PMTUDISC_NOT_SET: Int = 0

const val IP_PMTUDISC_DO: Int = 1

const val IP_PMTUDISC_DONT: Int = 2

const val IP_PMTUDISC_PROBE: Int = 3

const val IP_PMTUDISC_MAX: Int = 4

class PRIORITY_STATUS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Sender: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Receiver: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class PROTOCOL_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwServiceFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iAddressFamily: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iMaxSockAddr: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iMinSockAddr: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var iSocketType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iProtocol: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwMessageSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpProtocol: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class PROTOCOL_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwServiceFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var iAddressFamily: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var iMaxSockAddr: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var iMinSockAddr: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var iSocketType: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var iProtocol: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwMessageSize: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpProtocol: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class PROTOENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var p_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var p_aliases: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var p_proto: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
}

class Q2931_IE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var IEType: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var IELength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val IE: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

typealias Q2931_IE_TYPE = Int

const val IE_AALParameters: Int = 0

const val IE_TrafficDescriptor: Int = 1

const val IE_BroadbandBearerCapability: Int = 2

const val IE_BHLI: Int = 3

const val IE_BLLI: Int = 4

const val IE_CalledPartyNumber: Int = 5

const val IE_CalledPartySubaddress: Int = 6

const val IE_CallingPartyNumber: Int = 7

const val IE_CallingPartySubaddress: Int = 8

const val IE_Cause: Int = 9

const val IE_QOSClass: Int = 10

const val IE_TransitNetworkSelection: Int = 11

class QOS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    val SendingFlowspec: FLOWSPEC get() = memberAt(0L)
    val ReceivingFlowspec: FLOWSPEC get() = memberAt(32L)
    val ProviderSpecific: WSABUF get() = memberAt(64L)
}

class RCVALL_IF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Mode: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Interface: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias RCVALL_VALUE = Int

const val RCVALL_OFF: Int = 0

const val RCVALL_ON: Int = 1

const val RCVALL_SOCKETLEVELONLY: Int = 2

const val RCVALL_IPLEVEL: Int = 3

class REAL_TIME_NOTIFICATION_SETTING_INPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    val TransportSettingId: TRANSPORT_SETTING_ID get() = memberAt(0L)
    val BrokerEventGuid: GUID get() = memberAt(16L)
}

class REAL_TIME_NOTIFICATION_SETTING_INPUT_EX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    val TransportSettingId: TRANSPORT_SETTING_ID get() = memberAt(0L)
    val BrokerEventGuid: GUID get() = memberAt(16L)
    var Unmark: UByte
        get() = memberAt<UByteVar>(32L).value
        set(value) {
            memberAt<UByteVar>(32L).value = value
        }
}

class REAL_TIME_NOTIFICATION_SETTING_OUTPUT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ChannelStatus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

typealias RESOURCE_DISPLAY_TYPE = UInt

const val RESOURCEDISPLAYTYPE_DOMAIN: UInt = 0x1u

const val RESOURCEDISPLAYTYPE_FILE: UInt = 0x4u

const val RESOURCEDISPLAYTYPE_GENERIC: UInt = 0x0u

const val RESOURCEDISPLAYTYPE_GROUP: UInt = 0x5u

const val RESOURCEDISPLAYTYPE_SERVER: UInt = 0x2u

const val RESOURCEDISPLAYTYPE_SHARE: UInt = 0x3u

const val RESOURCEDISPLAYTYPE_TREE: UInt = 0xau

class RIORESULT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Status: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var BytesTransferred: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var SocketContext: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var RequestContext: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class RIO_BUF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var BufferId: Long
        get() = memberAt<LongVar>(0L).value
        set(value) {
            memberAt<LongVar>(0L).value = value
        }
    var Offset: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Length: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
}

typealias RIO_BUFFERID = Long

class RIO_CMSG_BUFFER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var TotalLength: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias RIO_CQ = Long

class RIO_EXTENSION_FUNCTION_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var cbSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var RIOReceive: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RIOReceiveEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var RIOSend: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RIOSendEx: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var RIOCloseCompletionQueue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var RIOCreateCompletionQueue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var RIOCreateRequestQueue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var RIODequeueCompletion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var RIODeregisterBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var RIONotify: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var RIORegisterBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var RIOResizeCompletionQueue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var RIOResizeRequestQueue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class RIO_NOTIFICATION_COMPLETION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _Event_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var EventHandle: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var NotifyReset: Int
                get() = memberAt<IntVar>(8L).value
                set(value) {
                    memberAt<IntVar>(8L).value = value
                }
        }

        class _Iocp_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var IocpHandle: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var CompletionKey: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var Overlapped: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        val Event: _Event_e__Struct get() = memberAt(0L)
        val Iocp: _Iocp_e__Struct get() = memberAt(0L)
    }

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

typealias RIO_NOTIFICATION_COMPLETION_TYPE = Int

const val RIO_EVENT_COMPLETION: Int = 1

const val RIO_IOCP_COMPLETION: Int = 2

typealias RIO_RQ = Long

class RM_FEC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 2)

    var FECBlockSize: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var FECProActivePackets: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var FECGroupSize: UByte
        get() = memberAt<UByteVar>(4L).value
        set(value) {
            memberAt<UByteVar>(4L).value = value
        }
    var fFECOnDemandParityEnabled: UByte
        get() = memberAt<UByteVar>(5L).value
        set(value) {
            memberAt<UByteVar>(5L).value = value
        }
}

class RM_RECEIVER_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var NumODataPacketsReceived: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var NumRDataPacketsReceived: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var NumDuplicateDataPackets: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var DataBytesReceived: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var TotalBytesReceived: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var RateKBitsPerSecOverall: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var RateKBitsPerSecLast: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var TrailingEdgeSeqId: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var LeadingEdgeSeqId: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var AverageSequencesInWindow: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var MinSequencesInWindow: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var MaxSequencesInWindow: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var FirstNakSequenceNumber: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var NumPendingNaks: ULong
        get() = memberAt<ULongVar>(104L).value
        set(value) {
            memberAt<ULongVar>(104L).value = value
        }
    var NumOutstandingNaks: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var NumDataPacketsBuffered: ULong
        get() = memberAt<ULongVar>(120L).value
        set(value) {
            memberAt<ULongVar>(120L).value = value
        }
    var TotalSelectiveNaksSent: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var TotalParityNaksSent: ULong
        get() = memberAt<ULongVar>(136L).value
        set(value) {
            memberAt<ULongVar>(136L).value = value
        }
}

class RM_SENDER_STATS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var DataBytesSent: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var TotalBytesSent: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var NaksReceived: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var NaksReceivedTooLate: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var NumOutstandingNaks: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var NumNaksAfterRData: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var RepairPacketsSent: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var BufferSpaceAvailable: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var TrailingEdgeSeqId: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var LeadingEdgeSeqId: ULong
        get() = memberAt<ULongVar>(72L).value
        set(value) {
            memberAt<ULongVar>(72L).value = value
        }
    var RateKBitsPerSecOverall: ULong
        get() = memberAt<ULongVar>(80L).value
        set(value) {
            memberAt<ULongVar>(80L).value = value
        }
    var RateKBitsPerSecLast: ULong
        get() = memberAt<ULongVar>(88L).value
        set(value) {
            memberAt<ULongVar>(88L).value = value
        }
    var TotalODataPacketsSent: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
}

class RM_SEND_WINDOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var RateKbitsPerSec: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var WindowSizeInMSecs: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var WindowSizeInBytes: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class RSS_SCALABILITY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var RssEnabled: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class SCOPE_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var Value: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
}

typealias SCOPE_LEVEL = Int

const val ScopeLevelInterface: Int = 1

const val ScopeLevelLink: Int = 2

const val ScopeLevelSubnet: Int = 3

const val ScopeLevelAdmin: Int = 4

const val ScopeLevelSite: Int = 5

const val ScopeLevelOrganization: Int = 8

const val ScopeLevelGlobal: Int = 14

const val ScopeLevelCount: Int = 16

typealias SEND_RECV_FLAGS = Int

const val MSG_OOB: Int = 1

const val MSG_PEEK: Int = 2

const val MSG_DONTROUTE: Int = 4

const val MSG_WAITALL: Int = 8

const val MSG_PUSH_IMMEDIATE: Int = 32

class SERVENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var s_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var s_aliases: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var s_proto: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var s_port: Short
        get() = memberAt<ShortVar>(24L).value
        set(value) {
            memberAt<ShortVar>(24L).value = value
        }
}

class SERVICE_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwAddressType: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwAddressFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwAddressLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwPrincipalLength: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var lpAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpPrincipal: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SERVICE_ADDRESSES(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var dwAddressCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Addresses: CPointer<SERVICE_ADDRESS> get() = arrayMemberAt(8L)
}

class SERVICE_ASYNC_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var lpServiceCallbackProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lParam: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var hAsyncTaskHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

class SERVICE_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var lpServiceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpLocale: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwDisplayHint: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lpMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpServiceAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val ServiceSpecificInfo: windows.win32.system.com.BLOB get() = memberAt(64L)
}

class SERVICE_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(80, 8)

    var lpServiceType: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpServiceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpLocale: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwDisplayHint: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwTime: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lpMachineName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpServiceAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    val ServiceSpecificInfo: windows.win32.system.com.BLOB get() = memberAt(64L)
}

class SERVICE_TYPE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var dwTypeNameOffset: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwValueCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Values: CPointer<SERVICE_TYPE_VALUE> get() = arrayMemberAt(8L)
}

class SERVICE_TYPE_INFO_ABSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var lpTypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwValueCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Values: CPointer<SERVICE_TYPE_VALUE_ABSA> get() = arrayMemberAt(16L)
}

class SERVICE_TYPE_INFO_ABSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var lpTypeName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwValueCount: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val Values: CPointer<SERVICE_TYPE_VALUE_ABSW> get() = arrayMemberAt(16L)
}

class SERVICE_TYPE_VALUE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwValueType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwValueSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwValueNameOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwValueOffset: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class SERVICE_TYPE_VALUE_ABSA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwValueType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwValueSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpValueName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class SERVICE_TYPE_VALUE_ABSW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwValueType: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwValueSize: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpValueName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

typealias SET_SERVICE_OPERATION = UInt

const val SERVICE_REGISTER: UInt = 0x1u

const val SERVICE_DEREGISTER: UInt = 0x2u

const val SERVICE_FLUSH: UInt = 0x3u

const val SERVICE_ADD_TYPE: UInt = 0x4u

const val SERVICE_DELETE_TYPE: UInt = 0x5u

class SNAP_HEADER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var Dsap: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Ssap: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Control: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val Oui: CPointer<UByteVar> get() = arrayMemberAt(3L)
    var Type: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

class SOCKADDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    var sa_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val sa_data: CPointer<ByteVar> get() = arrayMemberAt(2L)
}

class SOCKADDR_ATM(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(76, 4)

    var satm_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val satm_number: ATM_ADDRESS get() = memberAt(4L)
    val satm_blli: ATM_BLLI get() = memberAt(32L)
    val satm_bhli: ATM_BHLI get() = memberAt(60L)
}

class SOCKADDR_DL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 2)

    var sdl_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val sdl_data: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val sdl_zero: CPointer<UByteVar> get() = arrayMemberAt(10L)
}

class SOCKADDR_IN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    var sin_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var sin_port: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val sin_addr: IN_ADDR get() = memberAt(4L)
    val sin_zero: CPointer<ByteVar> get() = arrayMemberAt(8L)
}

class SOCKADDR_IN6(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var sin6_scope_id: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val sin6_scope_struct: SCOPE_ID get() = memberAt(0L)
    }

    var sin6_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var sin6_port: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var sin6_flowinfo: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val sin6_addr: IN6_ADDR get() = memberAt(8L)
    val Anonymous: _Anonymous_e__Union get() = memberAt(24L)
}

class SOCKADDR_IN6_PAIR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var SourceAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var DestinationAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class SOCKADDR_IN6_W2KSP1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    var sin6_family: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var sin6_port: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var sin6_flowinfo: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val sin6_addr: IN6_ADDR get() = memberAt(8L)
    var sin6_scope_id: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class SOCKADDR_INET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val Ipv4: SOCKADDR_IN get() = memberAt(0L)
    val Ipv6: SOCKADDR_IN6 get() = memberAt(0L)
    var si_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

class SOCKADDR_IPX(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(14, 2)

    var sa_family: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    val sa_netnum: CPointer<ByteVar> get() = arrayMemberAt(2L)
    val sa_nodenum: CPointer<ByteVar> get() = arrayMemberAt(6L)
    var sa_socket: UShort
        get() = memberAt<UShortVar>(12L).value
        set(value) {
            memberAt<UShortVar>(12L).value = value
        }
}

class SOCKADDR_IRDA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 2)

    var irdaAddressFamily: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val irdaDeviceID: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val irdaServiceName: CPointer<ByteVar> get() = arrayMemberAt(6L)
}

class SOCKADDR_NB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 2)

    var snb_family: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var snb_type: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val snb_name: CPointer<ByteVar> get() = arrayMemberAt(4L)
}

class SOCKADDR_STORAGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var ss_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val __ss_pad1: CPointer<ByteVar> get() = arrayMemberAt(2L)
    var __ss_align: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val __ss_pad2: CPointer<ByteVar> get() = arrayMemberAt(16L)
}

class SOCKADDR_STORAGE_XP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    var ss_family: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    val __ss_pad1: CPointer<ByteVar> get() = arrayMemberAt(2L)
    var __ss_align: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    val __ss_pad2: CPointer<ByteVar> get() = arrayMemberAt(16L)
}

class SOCKADDR_TP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 2)

    var tp_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var tp_addr_type: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var tp_taddr_len: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var tp_tsel_len: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    val tp_addr: CPointer<UByteVar> get() = arrayMemberAt(8L)
}

class SOCKADDR_UN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(110, 2)

    var sun_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val sun_path: CPointer<ByteVar> get() = arrayMemberAt(2L)
}

class SOCKADDR_VNS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 2)

    var sin_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    val net_address: CPointer<UByteVar> get() = arrayMemberAt(2L)
    val subnet_addr: CPointer<UByteVar> get() = arrayMemberAt(6L)
    val port: CPointer<UByteVar> get() = arrayMemberAt(8L)
    var hops: UByte
        get() = memberAt<UByteVar>(10L).value
        set(value) {
            memberAt<UByteVar>(10L).value = value
        }
    val filler: CPointer<UByteVar> get() = arrayMemberAt(11L)
}

typealias SOCKET = ULong

class SOCKET_ADDRESS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var lpSockaddr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var iSockaddrLength: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
}

class SOCKET_ADDRESS_LIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var iAddressCount: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Address: CPointer<SOCKET_ADDRESS> get() = arrayMemberAt(8L)
}

class SOCKET_PEER_TARGET_NAME(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var SecurityProtocol: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val PeerAddress: SOCKADDR_STORAGE get() = memberAt(8L)
    var PeerTargetNameStringLen: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    val AllStrings: CPointer<UShortVar> get() = arrayMemberAt(140L)
}

typealias SOCKET_PRIORITY_HINT = Int

const val SocketPriorityHintVeryLow: Int = 0

const val SocketPriorityHintLow: Int = 1

const val SocketPriorityHintNormal: Int = 2

const val SocketMaximumPriorityHintType: Int = 3

class SOCKET_PROCESSOR_AFFINITY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    val Processor: windows.win32.system.kernel.PROCESSOR_NUMBER get() = memberAt(0L)
    var NumaNodeId: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

typealias SOCKET_SECURITY_PROTOCOL = Int

const val SOCKET_SECURITY_PROTOCOL_DEFAULT: Int = 0

const val SOCKET_SECURITY_PROTOCOL_IPSEC: Int = 1

const val SOCKET_SECURITY_PROTOCOL_IPSEC2: Int = 2

const val SOCKET_SECURITY_PROTOCOL_INVALID: Int = 3

class SOCKET_SECURITY_QUERY_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var SecurityProtocol: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PeerApplicationAccessTokenHandle: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var PeerMachineAccessTokenHandle: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
}

class SOCKET_SECURITY_QUERY_INFO_IPSEC2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    var SecurityProtocol: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var PeerApplicationAccessTokenHandle: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var PeerMachineAccessTokenHandle: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var MmSaId: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var QmSaId: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var NegotiationWinerr: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    val SaLookupContext: GUID get() = memberAt(44L)
}

class SOCKET_SECURITY_QUERY_TEMPLATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(144, 8)

    var SecurityProtocol: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val PeerAddress: SOCKADDR_STORAGE get() = memberAt(8L)
    var PeerTokenAccessMask: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
}

class SOCKET_SECURITY_QUERY_TEMPLATE_IPSEC2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var SecurityProtocol: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val PeerAddress: SOCKADDR_STORAGE get() = memberAt(8L)
    var PeerTokenAccessMask: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(140L).value
        set(value) {
            memberAt<UIntVar>(140L).value = value
        }
    var FieldMask: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
}

class SOCKET_SECURITY_SETTINGS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var SecurityProtocol: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SecurityFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class SOCKET_SECURITY_SETTINGS_IPSEC(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var SecurityProtocol: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var SecurityFlags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var IpsecFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    val AuthipMMPolicyKey: GUID get() = memberAt(12L)
    val AuthipQMPolicyKey: GUID get() = memberAt(28L)
    val Reserved: GUID get() = memberAt(44L)
    var Reserved2: ULong
        get() = memberAt<ULongVar>(64L).value
        set(value) {
            memberAt<ULongVar>(64L).value = value
        }
    var UserNameStringLen: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var DomainNameStringLen: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var PasswordStringLen: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    val AllStrings: CPointer<UShortVar> get() = arrayMemberAt(84L)
}

typealias SOCKET_USAGE_TYPE = Int

const val SYSTEM_CRITICAL_SOCKET: Int = 1

class SOCK_NOTIFY_REGISTRATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var socket: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var completionKey: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var eventFilter: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var operation: UByte
        get() = memberAt<UByteVar>(18L).value
        set(value) {
            memberAt<UByteVar>(18L).value = value
        }
    var triggerFlags: UByte
        get() = memberAt<UByteVar>(19L).value
        set(value) {
            memberAt<UByteVar>(19L).value = value
        }
    var registrationResult: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias TCPSTATE = Int

const val TCPSTATE_CLOSED: Int = 0

const val TCPSTATE_LISTEN: Int = 1

const val TCPSTATE_SYN_SENT: Int = 2

const val TCPSTATE_SYN_RCVD: Int = 3

const val TCPSTATE_ESTABLISHED: Int = 4

const val TCPSTATE_FIN_WAIT_1: Int = 5

const val TCPSTATE_FIN_WAIT_2: Int = 6

const val TCPSTATE_CLOSE_WAIT: Int = 7

const val TCPSTATE_CLOSING: Int = 8

const val TCPSTATE_LAST_ACK: Int = 9

const val TCPSTATE_TIME_WAIT: Int = 10

const val TCPSTATE_MAX: Int = 11

class TCP_ACK_FREQUENCY_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var TcpDelayedAckFrequency: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class TCP_HDR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 1)

    var th_sport: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var th_dport: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var th_seq: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var th_ack: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var _bitfield: UByte
        get() = memberAt<UByteVar>(12L).value
        set(value) {
            memberAt<UByteVar>(12L).value = value
        }
    var th_flags: UByte
        get() = memberAt<UByteVar>(13L).value
        set(value) {
            memberAt<UByteVar>(13L).value = value
        }
    var th_win: UShort
        get() = memberAt<UShortVar>(14L).value
        set(value) {
            memberAt<UShortVar>(14L).value = value
        }
    var th_sum: UShort
        get() = memberAt<UShortVar>(16L).value
        set(value) {
            memberAt<UShortVar>(16L).value = value
        }
    var th_urp: UShort
        get() = memberAt<UShortVar>(18L).value
        set(value) {
            memberAt<UShortVar>(18L).value = value
        }
}

typealias TCP_ICW_LEVEL = Int

const val TCP_ICW_LEVEL_DEFAULT: Int = 0

const val TCP_ICW_LEVEL_HIGH: Int = 1

const val TCP_ICW_LEVEL_VERY_HIGH: Int = 2

const val TCP_ICW_LEVEL_AGGRESSIVE: Int = 3

const val TCP_ICW_LEVEL_EXPERIMENTAL: Int = 4

const val TCP_ICW_LEVEL_COMPAT: Int = 254

const val TCP_ICW_LEVEL_MAX: Int = 255

class TCP_ICW_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Level: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
}

class TCP_INFO_v0(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 8)

    var State: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Mss: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConnectionTimeMs: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var TimestampsEnabled: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var RttUs: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MinRttUs: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BytesInFlight: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Cwnd: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var SndWnd: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var RcvWnd: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var RcvBuf: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var BytesOut: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var BytesIn: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var BytesReordered: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var BytesRetrans: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var FastRetrans: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var DupAcksIn: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var TimeoutEpisodes: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var SynRetrans: UByte
        get() = memberAt<UByteVar>(84L).value
        set(value) {
            memberAt<UByteVar>(84L).value = value
        }
}

class TCP_INFO_v1(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(136, 8)

    var State: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Mss: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConnectionTimeMs: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var TimestampsEnabled: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var RttUs: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MinRttUs: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BytesInFlight: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Cwnd: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var SndWnd: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var RcvWnd: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var RcvBuf: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var BytesOut: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var BytesIn: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var BytesReordered: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var BytesRetrans: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var FastRetrans: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var DupAcksIn: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var TimeoutEpisodes: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var SynRetrans: UByte
        get() = memberAt<UByteVar>(84L).value
        set(value) {
            memberAt<UByteVar>(84L).value = value
        }
    var SndLimTransRwin: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var SndLimTimeRwin: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var SndLimBytesRwin: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var SndLimTransCwnd: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var SndLimTimeCwnd: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var SndLimBytesCwnd: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var SndLimTransSnd: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var SndLimTimeSnd: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var SndLimBytesSnd: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
}

class TCP_INFO_v2(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(152, 8)

    var State: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var Mss: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var ConnectionTimeMs: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var TimestampsEnabled: UByte
        get() = memberAt<UByteVar>(16L).value
        set(value) {
            memberAt<UByteVar>(16L).value = value
        }
    var RttUs: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var MinRttUs: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var BytesInFlight: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
    var Cwnd: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var SndWnd: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var RcvWnd: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var RcvBuf: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var BytesOut: ULong
        get() = memberAt<ULongVar>(48L).value
        set(value) {
            memberAt<ULongVar>(48L).value = value
        }
    var BytesIn: ULong
        get() = memberAt<ULongVar>(56L).value
        set(value) {
            memberAt<ULongVar>(56L).value = value
        }
    var BytesReordered: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var BytesRetrans: UInt
        get() = memberAt<UIntVar>(68L).value
        set(value) {
            memberAt<UIntVar>(68L).value = value
        }
    var FastRetrans: UInt
        get() = memberAt<UIntVar>(72L).value
        set(value) {
            memberAt<UIntVar>(72L).value = value
        }
    var DupAcksIn: UInt
        get() = memberAt<UIntVar>(76L).value
        set(value) {
            memberAt<UIntVar>(76L).value = value
        }
    var TimeoutEpisodes: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var SynRetrans: UByte
        get() = memberAt<UByteVar>(84L).value
        set(value) {
            memberAt<UByteVar>(84L).value = value
        }
    var SndLimTransRwin: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var SndLimTimeRwin: UInt
        get() = memberAt<UIntVar>(92L).value
        set(value) {
            memberAt<UIntVar>(92L).value = value
        }
    var SndLimBytesRwin: ULong
        get() = memberAt<ULongVar>(96L).value
        set(value) {
            memberAt<ULongVar>(96L).value = value
        }
    var SndLimTransCwnd: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var SndLimTimeCwnd: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var SndLimBytesCwnd: ULong
        get() = memberAt<ULongVar>(112L).value
        set(value) {
            memberAt<ULongVar>(112L).value = value
        }
    var SndLimTransSnd: UInt
        get() = memberAt<UIntVar>(120L).value
        set(value) {
            memberAt<UIntVar>(120L).value = value
        }
    var SndLimTimeSnd: UInt
        get() = memberAt<UIntVar>(124L).value
        set(value) {
            memberAt<UIntVar>(124L).value = value
        }
    var SndLimBytesSnd: ULong
        get() = memberAt<ULongVar>(128L).value
        set(value) {
            memberAt<ULongVar>(128L).value = value
        }
    var OutOfOrderPktsIn: UInt
        get() = memberAt<UIntVar>(136L).value
        set(value) {
            memberAt<UIntVar>(136L).value = value
        }
    var EcnNegotiated: UByte
        get() = memberAt<UByteVar>(140L).value
        set(value) {
            memberAt<UByteVar>(140L).value = value
        }
    var EceAcksIn: UInt
        get() = memberAt<UIntVar>(144L).value
        set(value) {
            memberAt<UIntVar>(144L).value = value
        }
    var PtoEpisodes: UInt
        get() = memberAt<UIntVar>(148L).value
        set(value) {
            memberAt<UIntVar>(148L).value = value
        }
}

class TCP_INITIAL_RTO_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var Rtt: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var MaxSynRetransmissions: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class TCP_OPT_FASTOPEN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var Kind: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Cookie: CPointer<UByteVar> get() = arrayMemberAt(2L)
}

class TCP_OPT_MSS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 1)

    var Kind: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Mss: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class TCP_OPT_SACK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    class tcp_opt_sack_block(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(8, 1)

        var Left: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var Right: UInt
            get() = memberAt<UIntVar>(4L).value
            set(value) {
                memberAt<UIntVar>(4L).value = value
            }
    }

    var Kind: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    val Block: CPointer<tcp_opt_sack_block> get() = arrayMemberAt(2L)
}

class TCP_OPT_SACK_PERMITTED(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var Kind: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class TCP_OPT_TS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(10, 1)

    var Kind: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var Val: UInt
        get() = memberAt<UIntVar>(2L).value
        set(value) {
            memberAt<UIntVar>(2L).value = value
        }
    var EcR: UInt
        get() = memberAt<UIntVar>(6L).value
        set(value) {
            memberAt<UIntVar>(6L).value = value
        }
}

class TCP_OPT_UNKNOWN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var Kind: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class TCP_OPT_WS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(3, 1)

    var Kind: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var Length: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var ShiftCnt: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
}

class TIMESTAMPING_CONFIG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var TxTimestampsBuffered: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
}

class TIMEVAL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var tv_sec: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var tv_usec: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class TRANSMIT_FILE_BUFFERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Head: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var HeadLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var Tail: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var TailLength: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
}

class TRANSMIT_PACKETS_ELEMENT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(16, 8)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var nFileOffset: Long
                get() = memberAt<LongVar>(0L).value
                set(value) {
                    memberAt<LongVar>(0L).value = value
                }
            var hFile: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var pBuffer: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var dwElFlags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var cLength: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class TRANSPORT_SETTING_ID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val Guid: GUID get() = memberAt(0L)
}

typealias TUNNEL_SUB_TYPE = Int

const val TUNNEL_SUB_TYPE_NONE: Int = 0

const val TUNNEL_SUB_TYPE_CP: Int = 1

const val TUNNEL_SUB_TYPE_IPTLS: Int = 2

const val TUNNEL_SUB_TYPE_HA: Int = 3

class VLAN_TAG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(2, 2)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(2, 2)

            var _bitfield: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
        }

        var Tag: UShort
            get() = memberAt<UShortVar>(0L).value
            set(value) {
                memberAt<UShortVar>(0L).value = value
            }
        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
    }

    val Anonymous: _Anonymous_e__Union get() = memberAt(0L)
    var Type: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class WCE_DEVICELIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var numDevice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Device: CPointer<WCE_IRDA_DEVICE_INFO> get() = arrayMemberAt(4L)
}

class WCE_IRDA_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 1)

    val irdaDeviceID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val irdaDeviceName: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val Reserved: CPointer<UByteVar> get() = arrayMemberAt(26L)
}

class WINDOWS_DEVICELIST(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(36, 4)

    var numDevice: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Device: CPointer<WINDOWS_IRDA_DEVICE_INFO> get() = arrayMemberAt(4L)
}

class WINDOWS_IAS_QUERY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1356, 4)

    class _irdaAttribute_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1028, 4)

        class _irdaAttribOctetSeq_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1028, 4)

            var Len: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            val OctetSeq: CPointer<UByteVar> get() = arrayMemberAt(4L)
        }

        class _irdaAttribUsrStr_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(264, 4)

            var Len: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
            var CharSet: UInt
                get() = memberAt<UIntVar>(4L).value
                set(value) {
                    memberAt<UIntVar>(4L).value = value
                }
            val UsrStr: CPointer<UByteVar> get() = arrayMemberAt(8L)
        }

        var irdaAttribInt: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val irdaAttribOctetSeq: _irdaAttribOctetSeq_e__Struct get() = memberAt(0L)
        val irdaAttribUsrStr: _irdaAttribUsrStr_e__Struct get() = memberAt(0L)
    }

    val irdaDeviceID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val irdaClassName: CPointer<ByteVar> get() = arrayMemberAt(4L)
    val irdaAttribName: CPointer<ByteVar> get() = arrayMemberAt(68L)
    var irdaAttribType: UInt
        get() = memberAt<UIntVar>(324L).value
        set(value) {
            memberAt<UIntVar>(324L).value = value
        }
    val irdaAttribute: _irdaAttribute_e__Union get() = memberAt(328L)
}

class WINDOWS_IAS_SET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1352, 4)

    class _irdaAttribute_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(1028, 4)

        class _irdaAttribOctetSeq_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(1026, 2)

            var Len: UShort
                get() = memberAt<UShortVar>(0L).value
                set(value) {
                    memberAt<UShortVar>(0L).value = value
                }
            val OctetSeq: CPointer<UByteVar> get() = arrayMemberAt(2L)
        }

        class _irdaAttribUsrStr_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(258, 1)

            var Len: UByte
                get() = memberAt<UByteVar>(0L).value
                set(value) {
                    memberAt<UByteVar>(0L).value = value
                }
            var CharSet: UByte
                get() = memberAt<UByteVar>(1L).value
                set(value) {
                    memberAt<UByteVar>(1L).value = value
                }
            val UsrStr: CPointer<UByteVar> get() = arrayMemberAt(2L)
        }

        var irdaAttribInt: Int
            get() = memberAt<IntVar>(0L).value
            set(value) {
                memberAt<IntVar>(0L).value = value
            }
        val irdaAttribOctetSeq: _irdaAttribOctetSeq_e__Struct get() = memberAt(0L)
        val irdaAttribUsrStr: _irdaAttribUsrStr_e__Struct get() = memberAt(0L)
    }

    val irdaClassName: CPointer<ByteVar> get() = arrayMemberAt(0L)
    val irdaAttribName: CPointer<ByteVar> get() = arrayMemberAt(64L)
    var irdaAttribType: UInt
        get() = memberAt<UIntVar>(320L).value
        set(value) {
            memberAt<UIntVar>(320L).value = value
        }
    val irdaAttribute: _irdaAttribute_e__Union get() = memberAt(324L)
}

class WINDOWS_IRDA_DEVICE_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(29, 1)

    val irdaDeviceID: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val irdaDeviceName: CPointer<ByteVar> get() = arrayMemberAt(4L)
    var irdaDeviceHints1: UByte
        get() = memberAt<UByteVar>(26L).value
        set(value) {
            memberAt<UByteVar>(26L).value = value
        }
    var irdaDeviceHints2: UByte
        get() = memberAt<UByteVar>(27L).value
        set(value) {
            memberAt<UByteVar>(27L).value = value
        }
    var irdaCharSet: UByte
        get() = memberAt<UByteVar>(28L).value
        set(value) {
            memberAt<UByteVar>(28L).value = value
        }
}

typealias WINSOCK_SHUTDOWN_HOW = Int

const val SD_RECEIVE: Int = 0

const val SD_SEND: Int = 1

const val SD_BOTH: Int = 2

typealias WINSOCK_SOCKET_TYPE = Int

const val SOCK_STREAM: Int = 1

const val SOCK_DGRAM: Int = 2

const val SOCK_RAW: Int = 3

const val SOCK_RDM: Int = 4

const val SOCK_SEQPACKET: Int = 5

class WSABUF(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var len: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var buf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class WSACOMPLETION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Parameters_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _WindowMessage_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var hWnd: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var uMsg: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var context: ULong
                get() = memberAt<ULongVar>(16L).value
                set(value) {
                    memberAt<ULongVar>(16L).value = value
                }
        }

        class _Event_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(8, 8)

            var lpOverlapped: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
        }

        class _Apc_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(16, 8)

            var lpOverlapped: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var lpfnCompletionProc: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
        }

        class _Port_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var lpOverlapped: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var hPort: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(8L).value
                set(value) {
                    memberAt<COpaquePointerVar>(8L).value = value
                }
            var Key: ULong
                get() = memberAt<ULongVar>(16L).value
                set(value) {
                    memberAt<ULongVar>(16L).value = value
                }
        }

        val WindowMessage: _WindowMessage_e__Struct get() = memberAt(0L)
        val Event: _Event_e__Struct get() = memberAt(0L)
        val Apc: _Apc_e__Struct get() = memberAt(0L)
        val Port: _Port_e__Struct get() = memberAt(0L)
    }

    var Type: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val Parameters: _Parameters_e__Union get() = memberAt(8L)
}

typealias WSACOMPLETIONTYPE = Int

const val NSP_NOTIFY_IMMEDIATELY: Int = 0

const val NSP_NOTIFY_HWND: Int = 1

const val NSP_NOTIFY_EVENT: Int = 2

const val NSP_NOTIFY_PORT: Int = 3

const val NSP_NOTIFY_APC: Int = 4

class WSADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(408, 8)

    var wVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wHighVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var iMaxSockets: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var iMaxUdpDg: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var lpVendorInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val szDescription: CPointer<ByteVar> get() = arrayMemberAt(16L)
    val szSystemStatus: CPointer<ByteVar> get() = arrayMemberAt(273L)
}

typealias WSAECOMPARATOR = Int

const val COMP_EQUAL: Int = 0

const val COMP_NOTLESS: Int = 1

typealias WSAESETSERVICEOP = Int

const val RNRSERVICE_REGISTER: Int = 0

const val RNRSERVICE_DEREGISTER: Int = 1

const val RNRSERVICE_DELETE: Int = 2

typealias WSAEVENT = Long

class WSAMSG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var namelen: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var lpBuffers: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var dwBufferCount: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    val Control: WSABUF get() = memberAt(32L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

class WSANAMESPACE_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val NSProviderId: GUID get() = memberAt(0L)
    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fActive: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpszIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WSANAMESPACE_INFOEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val NSProviderId: GUID get() = memberAt(0L)
    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fActive: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpszIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ProviderSpecific: windows.win32.system.com.BLOB get() = memberAt(40L)
}

class WSANAMESPACE_INFOEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    val NSProviderId: GUID get() = memberAt(0L)
    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fActive: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpszIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val ProviderSpecific: windows.win32.system.com.BLOB get() = memberAt(40L)
}

class WSANAMESPACE_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    val NSProviderId: GUID get() = memberAt(0L)
    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var fActive: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var dwVersion: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var lpszIdentifier: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WSANETWORKEVENTS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(44, 4)

    var lNetworkEvents: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val iErrorCode: CPointer<IntVar> get() = arrayMemberAt(4L)
}

class WSANSCLASSINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var lpszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwValueType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwValueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WSANSCLASSINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var lpszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwValueType: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwValueSize: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WSAPOLLDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var result: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var fds: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var timeout: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    val fdArray: CPointer<WSAPOLLFD> get() = arrayMemberAt(16L)
}

class WSAPOLLFD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var fd: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var events: Short
        get() = memberAt<ShortVar>(8L).value
        set(value) {
            memberAt<ShortVar>(8L).value = value
        }
    var revents: Short
        get() = memberAt<ShortVar>(10L).value
        set(value) {
            memberAt<ShortVar>(10L).value = value
        }
}

typealias WSAPOLL_EVENT_FLAGS = Short

const val POLLRDNORM: Short = 256

const val POLLRDBAND: Short = 512

const val POLLIN: Short = 768

const val POLLPRI: Short = 1024

const val POLLWRNORM: Short = 16

const val POLLOUT: Short = 16

const val POLLWRBAND: Short = 32

const val POLLERR: Short = 1

const val POLLHUP: Short = 2

const val POLLNVAL: Short = 4

class WSAPROTOCOLCHAIN(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 4)

    var ChainLen: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    val ChainEntries: CPointer<UIntVar> get() = arrayMemberAt(4L)
}

class WSAPROTOCOL_INFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(372, 4)

    var dwServiceFlags1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwServiceFlags2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwServiceFlags3: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwServiceFlags4: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwProviderFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val ProviderId: GUID get() = memberAt(20L)
    var dwCatalogEntryId: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val ProtocolChain: WSAPROTOCOLCHAIN get() = memberAt(40L)
    var iVersion: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var iAddressFamily: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var iMaxSockAddr: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var iMinSockAddr: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var iSocketType: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var iProtocol: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var iProtocolMaxOffset: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var iNetworkByteOrder: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var iSecurityScheme: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var dwMessageSize: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var dwProviderReserved: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    val szProtocol: CPointer<ByteVar> get() = arrayMemberAt(116L)
}

class WSAPROTOCOL_INFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(628, 4)

    var dwServiceFlags1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwServiceFlags2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwServiceFlags3: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var dwServiceFlags4: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var dwProviderFlags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val ProviderId: GUID get() = memberAt(20L)
    var dwCatalogEntryId: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    val ProtocolChain: WSAPROTOCOLCHAIN get() = memberAt(40L)
    var iVersion: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var iAddressFamily: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var iMaxSockAddr: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var iMinSockAddr: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
    var iSocketType: Int
        get() = memberAt<IntVar>(88L).value
        set(value) {
            memberAt<IntVar>(88L).value = value
        }
    var iProtocol: Int
        get() = memberAt<IntVar>(92L).value
        set(value) {
            memberAt<IntVar>(92L).value = value
        }
    var iProtocolMaxOffset: Int
        get() = memberAt<IntVar>(96L).value
        set(value) {
            memberAt<IntVar>(96L).value = value
        }
    var iNetworkByteOrder: Int
        get() = memberAt<IntVar>(100L).value
        set(value) {
            memberAt<IntVar>(100L).value = value
        }
    var iSecurityScheme: Int
        get() = memberAt<IntVar>(104L).value
        set(value) {
            memberAt<IntVar>(104L).value = value
        }
    var dwMessageSize: UInt
        get() = memberAt<UIntVar>(108L).value
        set(value) {
            memberAt<UIntVar>(108L).value = value
        }
    var dwProviderReserved: UInt
        get() = memberAt<UIntVar>(112L).value
        set(value) {
            memberAt<UIntVar>(112L).value = value
        }
    val szProtocol: CPointer<UShortVar> get() = arrayMemberAt(116L)
}

class WSAQUERYSET2A(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszServiceInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpNSProviderId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwNumberOfProtocols: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lpafpProtocols: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpszQueryString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwNumberOfCsAddrs: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var lpcsaBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var dwOutputFlags: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lpBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class WSAQUERYSET2W(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszServiceInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpszComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var lpNSProviderId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpszContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var dwNumberOfProtocols: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var lpafpProtocols: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpszQueryString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var dwNumberOfCsAddrs: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var lpcsaBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var dwOutputFlags: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var lpBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class WSAQUERYSETA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszServiceInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpServiceClassId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpszComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lpNSProviderId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpszContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwNumberOfProtocols: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var lpafpProtocols: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpszQueryString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var dwNumberOfCsAddrs: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var lpcsaBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var dwOutputFlags: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var lpBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

class WSAQUERYSETW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var dwSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpszServiceInstanceName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpServiceClassId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpVersion: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpszComment: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var dwNameSpace: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var lpNSProviderId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpszContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var dwNumberOfProtocols: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
    var lpafpProtocols: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpszQueryString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var dwNumberOfCsAddrs: UInt
        get() = memberAt<UIntVar>(88L).value
        set(value) {
            memberAt<UIntVar>(88L).value = value
        }
    var lpcsaBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var dwOutputFlags: UInt
        get() = memberAt<UIntVar>(104L).value
        set(value) {
            memberAt<UIntVar>(104L).value = value
        }
    var lpBlob: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

class WSASENDMSG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var lpMsg: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var lpNumberOfBytesSent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpOverlapped: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpCompletionRoutine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
}

class WSASERVICECLASSINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var lpServiceClassId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpszServiceClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpClassInfos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WSASERVICECLASSINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var lpServiceClassId: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpszServiceClassName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwCount: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var lpClassInfos: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class WSATHREADID(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var ThreadHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Reserved: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class WSAVERSION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var dwVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ecHow: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

typealias WSA_COMPATIBILITY_BEHAVIOR_ID = Int

const val WsaBehaviorAll: Int = 0

const val WsaBehaviorReceiveBuffering: Int = 1

const val WsaBehaviorAutoTuning: Int = 2

class WSA_COMPATIBILITY_MODE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var BehaviorId: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var TargetOsVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

typealias WSA_ERROR = Int

const val WSA_IO_PENDING: Int = 997

const val WSA_IO_INCOMPLETE: Int = 996

const val WSA_INVALID_HANDLE: Int = 6

const val WSA_INVALID_PARAMETER: Int = 87

const val WSA_NOT_ENOUGH_MEMORY: Int = 8

const val WSA_OPERATION_ABORTED: Int = 995

const val WSA_WAIT_EVENT_0: Int = 0

const val WSA_WAIT_IO_COMPLETION: Int = 192

const val WSABASEERR: Int = 10000

const val WSAEINTR: Int = 10004

const val WSAEBADF: Int = 10009

const val WSAEACCES: Int = 10013

const val WSAEFAULT: Int = 10014

const val WSAEINVAL: Int = 10022

const val WSAEMFILE: Int = 10024

const val WSAEWOULDBLOCK: Int = 10035

const val WSAEINPROGRESS: Int = 10036

const val WSAEALREADY: Int = 10037

const val WSAENOTSOCK: Int = 10038

const val WSAEDESTADDRREQ: Int = 10039

const val WSAEMSGSIZE: Int = 10040

const val WSAEPROTOTYPE: Int = 10041

const val WSAENOPROTOOPT: Int = 10042

const val WSAEPROTONOSUPPORT: Int = 10043

const val WSAESOCKTNOSUPPORT: Int = 10044

const val WSAEOPNOTSUPP: Int = 10045

const val WSAEPFNOSUPPORT: Int = 10046

const val WSAEAFNOSUPPORT: Int = 10047

const val WSAEADDRINUSE: Int = 10048

const val WSAEADDRNOTAVAIL: Int = 10049

const val WSAENETDOWN: Int = 10050

const val WSAENETUNREACH: Int = 10051

const val WSAENETRESET: Int = 10052

const val WSAECONNABORTED: Int = 10053

const val WSAECONNRESET: Int = 10054

const val WSAENOBUFS: Int = 10055

const val WSAEISCONN: Int = 10056

const val WSAENOTCONN: Int = 10057

const val WSAESHUTDOWN: Int = 10058

const val WSAETOOMANYREFS: Int = 10059

const val WSAETIMEDOUT: Int = 10060

const val WSAECONNREFUSED: Int = 10061

const val WSAELOOP: Int = 10062

const val WSAENAMETOOLONG: Int = 10063

const val WSAEHOSTDOWN: Int = 10064

const val WSAEHOSTUNREACH: Int = 10065

const val WSAENOTEMPTY: Int = 10066

const val WSAEPROCLIM: Int = 10067

const val WSAEUSERS: Int = 10068

const val WSAEDQUOT: Int = 10069

const val WSAESTALE: Int = 10070

const val WSAEREMOTE: Int = 10071

const val WSASYSNOTREADY: Int = 10091

const val WSAVERNOTSUPPORTED: Int = 10092

const val WSANOTINITIALISED: Int = 10093

const val WSAEDISCON: Int = 10101

const val WSAENOMORE: Int = 10102

const val WSAECANCELLED: Int = 10103

const val WSAEINVALIDPROCTABLE: Int = 10104

const val WSAEINVALIDPROVIDER: Int = 10105

const val WSAEPROVIDERFAILEDINIT: Int = 10106

const val WSASYSCALLFAILURE: Int = 10107

const val WSASERVICE_NOT_FOUND: Int = 10108

const val WSATYPE_NOT_FOUND: Int = 10109

const val WSA_E_NO_MORE: Int = 10110

const val WSA_E_CANCELLED: Int = 10111

const val WSAEREFUSED: Int = 10112

const val WSAHOST_NOT_FOUND: Int = 11001

const val WSATRY_AGAIN: Int = 11002

const val WSANO_RECOVERY: Int = 11003

const val WSANO_DATA: Int = 11004

const val WSA_QOS_RECEIVERS: Int = 11005

const val WSA_QOS_SENDERS: Int = 11006

const val WSA_QOS_NO_SENDERS: Int = 11007

const val WSA_QOS_NO_RECEIVERS: Int = 11008

const val WSA_QOS_REQUEST_CONFIRMED: Int = 11009

const val WSA_QOS_ADMISSION_FAILURE: Int = 11010

const val WSA_QOS_POLICY_FAILURE: Int = 11011

const val WSA_QOS_BAD_STYLE: Int = 11012

const val WSA_QOS_BAD_OBJECT: Int = 11013

const val WSA_QOS_TRAFFIC_CTRL_ERROR: Int = 11014

const val WSA_QOS_GENERIC_ERROR: Int = 11015

const val WSA_QOS_ESERVICETYPE: Int = 11016

const val WSA_QOS_EFLOWSPEC: Int = 11017

const val WSA_QOS_EPROVSPECBUF: Int = 11018

const val WSA_QOS_EFILTERSTYLE: Int = 11019

const val WSA_QOS_EFILTERTYPE: Int = 11020

const val WSA_QOS_EFILTERCOUNT: Int = 11021

const val WSA_QOS_EOBJLENGTH: Int = 11022

const val WSA_QOS_EFLOWCOUNT: Int = 11023

const val WSA_QOS_EUNKOWNPSOBJ: Int = 11024

const val WSA_QOS_EPOLICYOBJ: Int = 11025

const val WSA_QOS_EFLOWDESC: Int = 11026

const val WSA_QOS_EPSFLOWSPEC: Int = 11027

const val WSA_QOS_EPSFILTERSPEC: Int = 11028

const val WSA_QOS_ESDMODEOBJ: Int = 11029

const val WSA_QOS_ESHAPERATEOBJ: Int = 11030

const val WSA_QOS_RESERVED_PETYPE: Int = 11031

const val WSA_SECURE_HOST_NOT_FOUND: Int = 11032

const val WSA_IPSEC_NAME_POLICY_ERROR: Int = 11033

class WSC_PROVIDER_AUDIT_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var RecordSize: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias WSC_PROVIDER_INFO_TYPE = Int

const val ProviderInfoLspCategories: Int = 0

const val ProviderInfoAudit: Int = 1

class WSPDATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(516, 2)

    var wVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var wHighVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val szDescription: CPointer<UShortVar> get() = arrayMemberAt(4L)
}

class WSPPROC_TABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(240, 8)

    var lpWSPAccept: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpWSPAddressToString: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpWSPAsyncSelect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpWSPBind: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpWSPCancelBlockingCall: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpWSPCleanup: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpWSPCloseSocket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpWSPConnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpWSPDuplicateSocket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpWSPEnumNetworkEvents: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpWSPEventSelect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpWSPGetOverlappedResult: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var lpWSPGetPeerName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var lpWSPGetSockName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lpWSPGetSockOpt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
    var lpWSPGetQOSByName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(120L).value
        set(value) {
            memberAt<COpaquePointerVar>(120L).value = value
        }
    var lpWSPIoctl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(128L).value
        set(value) {
            memberAt<COpaquePointerVar>(128L).value = value
        }
    var lpWSPJoinLeaf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(136L).value
        set(value) {
            memberAt<COpaquePointerVar>(136L).value = value
        }
    var lpWSPListen: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(144L).value
        set(value) {
            memberAt<COpaquePointerVar>(144L).value = value
        }
    var lpWSPRecv: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(152L).value
        set(value) {
            memberAt<COpaquePointerVar>(152L).value = value
        }
    var lpWSPRecvDisconnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(160L).value
        set(value) {
            memberAt<COpaquePointerVar>(160L).value = value
        }
    var lpWSPRecvFrom: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(168L).value
        set(value) {
            memberAt<COpaquePointerVar>(168L).value = value
        }
    var lpWSPSelect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(176L).value
        set(value) {
            memberAt<COpaquePointerVar>(176L).value = value
        }
    var lpWSPSend: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(184L).value
        set(value) {
            memberAt<COpaquePointerVar>(184L).value = value
        }
    var lpWSPSendDisconnect: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(192L).value
        set(value) {
            memberAt<COpaquePointerVar>(192L).value = value
        }
    var lpWSPSendTo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(200L).value
        set(value) {
            memberAt<COpaquePointerVar>(200L).value = value
        }
    var lpWSPSetSockOpt: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(208L).value
        set(value) {
            memberAt<COpaquePointerVar>(208L).value = value
        }
    var lpWSPShutdown: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(216L).value
        set(value) {
            memberAt<COpaquePointerVar>(216L).value = value
        }
    var lpWSPSocket: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(224L).value
        set(value) {
            memberAt<COpaquePointerVar>(224L).value = value
        }
    var lpWSPStringToAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(232L).value
        set(value) {
            memberAt<COpaquePointerVar>(232L).value = value
        }
}

class WSPUPCALLTABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(120, 8)

    var lpWPUCloseEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var lpWPUCloseSocketHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpWPUCreateEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpWPUCreateSocketHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var lpWPUFDIsSet: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var lpWPUGetProviderPath: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var lpWPUModifyIFSHandle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    var lpWPUPostMessage: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(56L).value
        set(value) {
            memberAt<COpaquePointerVar>(56L).value = value
        }
    var lpWPUQueryBlockingCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var lpWPUQuerySocketHandleContext: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var lpWPUQueueApc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var lpWPUResetEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var lpWPUSetEvent: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    var lpWPUOpenCurrentThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
    var lpWPUCloseThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(112L).value
        set(value) {
            memberAt<COpaquePointerVar>(112L).value = value
        }
}

typealias eWINDOW_ADVANCE_METHOD = Int

const val E_WINDOW_ADVANCE_BY_TIME: Int = 1

const val E_WINDOW_USE_AS_DATA_CACHE: Int = 2

class netent(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var n_name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var n_aliases: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var n_addrtype: Short
        get() = memberAt<ShortVar>(16L).value
        set(value) {
            memberAt<ShortVar>(16L).value = value
        }
    var n_net: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

class sockaddr_gen(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    val Address: SOCKADDR get() = memberAt(0L)
    val AddressIn: SOCKADDR_IN get() = memberAt(0L)
    val AddressIn6: sockaddr_in6_old get() = memberAt(0L)
}

class sockaddr_in6_old(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    var sin6_family: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var sin6_port: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var sin6_flowinfo: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val sin6_addr: IN6_ADDR get() = memberAt(8L)
}

typealias socklen_t = Int

class sockproto(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var sp_family: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var sp_protocol: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

class tcp_keepalive(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var onoff: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var keepalivetime: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var keepaliveinterval: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

