@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.foundation.ERROR_SUCCESS
import windows.win32.foundation.LocalFree
import windows.win32.foundation.MAX_PATH
import windows.win32.security.LookupAccountSidW
import windows.win32.security.OWNER_SECURITY_INFORMATION
import windows.win32.security.authorization.GetNamedSecurityInfoW
import windows.win32.security.authorization.SE_FILE_OBJECT
import windows.win32.system.libraryloader.GetModuleFileNameW

fun main() {
    val owner = memScoped {
        val path = allocArray<UShortVar>(MAX_PATH.toInt())
        val length = GetModuleFileNameW(null, path, MAX_PATH)
        if (length == 0u || length == MAX_PATH) null else ownerOf(path)
    }
    println(if (owner == null) "cannot tell who owns this program" else "this program belongs to $owner")
}

fun ownerOf(path: CPointer<UShortVar>): String? = memScoped {
    val owner = alloc<COpaquePointerVar>()
    val descriptor = alloc<COpaquePointerVar>()
    if (GetNamedSecurityInfoW(path, SE_FILE_OBJECT, OWNER_SECURITY_INFORMATION, owner.ptr, null, null, null, descriptor.ptr) != ERROR_SUCCESS) return null
    try {
        accountOf(owner.value)
    } finally {
        LocalFree(descriptor.value)
    }
}

fun accountOf(sid: COpaquePointer?): String? = memScoped {
    val name = allocArray<UShortVar>(256)
    val domain = allocArray<UShortVar>(256)
    val nameLength = alloc<UIntVar> { value = 256u }
    val domainLength = alloc<UIntVar> { value = 256u }
    val use = alloc<IntVar>()
    if (LookupAccountSidW(null, sid, name, nameLength.ptr, domain, domainLength.ptr, use.ptr) == 0) return null
    "${domain.toKString()}\\${name.toKString()}"
}
