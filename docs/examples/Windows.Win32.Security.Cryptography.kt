@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.security.cryptography.BCRYPT_SHA256_ALG_HANDLE
import windows.win32.security.cryptography.BCryptHash

fun main() {
    println(sha256("The quick brown fox jumps over the lazy dog"))
}

fun sha256(text: String): String = memScoped {
    val input = text.encodeToByteArray()
    val digest = allocArray<UByteVar>(32)
    val status = BCryptHash(BCRYPT_SHA256_ALG_HANDLE, null, 0u, input.toCValues(), input.size.toUInt(), digest, 32u)
    check(status == 0) { "BCryptHash failed with status ${status.toUInt().toString(16)}" }
    (0 until 32).joinToString("") { digest[it].toString(16).padStart(2, '0') }
}
