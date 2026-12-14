@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.security.enterprisedata

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIBufferProtectUnprotectResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBufferProtectUnprotectResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BufferProtectUnprotectResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val buffer: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBufferProtectUnprotectResult_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val protectionInfo: windows.security.enterprisedata.DataProtectionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBufferProtectUnprotectResult_7(ptr, out.ptr))
        out.value?.let { windows.security.enterprisedata.DataProtectionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47995edcu, 0x6cecu, 0x4e3au, 0xb2519e7485d79e7auL)
    }
}

private fun abiIDataProtectionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDataProtectionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DataProtectionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDataProtectionInfo_6(ptr, out.ptr))
        out.value
    }
    val identity: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDataProtectionInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8420b0c1u, 0x5e31u, 0x4405u, 0x95403f943af0cb26uL)
    }
}

val IID_IAsyncOperation_BufferProtectUnprotectResult: CValue<GUID> get() = guidOf(0x11f95a2eu, 0x2e87u, 0x5449u, 0xbca3dcdf2ae6e17auL)

private fun abiIDataProtectionManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDataProtectionManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_DataProtectionInfo: CValue<GUID> get() = guidOf(0xc8ef3f16u, 0xdd70u, 0x5e88u, 0x932385ddddcd2ca5uL)

private fun abiIDataProtectionManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIDataProtectionManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDataProtectionManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDataProtectionManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DataProtectionManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun protectAsync(data: Inspectable?, identity: String): windows.security.enterprisedata.BufferProtectUnprotectResult? {
            val operation = memScoped {
                val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val h1 = hstringOf(identity)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDataProtectionManagerStatics_6(factory("Windows.Security.EnterpriseData.DataProtectionManager", guidOf(0xb6149b74u, 0x9144u, 0x4ee4u, 0x8a8a30b5f361430euL)), q0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x73d780cbu, 0xad38u, 0x59e6u, 0xa236cc0df69f15a8uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.BufferProtectUnprotectResult(it) }
                }
            }
        }
    
        suspend fun unprotectAsync(data: Inspectable?): windows.security.enterprisedata.BufferProtectUnprotectResult? {
            val operation = memScoped {
                val q0 = data?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDataProtectionManagerStatics_7(factory("Windows.Security.EnterpriseData.DataProtectionManager", guidOf(0xb6149b74u, 0x9144u, 0x4ee4u, 0x8a8a30b5f361430euL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x73d780cbu, 0xad38u, 0x59e6u, 0xa236cc0df69f15a8uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.BufferProtectUnprotectResult(it) }
                }
            }
        }
    
        suspend fun protectStreamAsync(unprotectedStream: Inspectable?, identity: String, protectedStream: Inspectable?): windows.security.enterprisedata.DataProtectionInfo? {
            val operation = memScoped {
                val q0 = unprotectedStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val h1 = hstringOf(identity)
                val q2 = protectedStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDataProtectionManagerStatics_8(factory("Windows.Security.EnterpriseData.DataProtectionManager", guidOf(0xb6149b74u, 0x9144u, 0x4ee4u, 0x8a8a30b5f361430euL)), q0, h1, q2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe12bb475u, 0x3f2bu, 0x51c9u, 0x83c6a5661086b6c3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.DataProtectionInfo(it) }
                }
            }
        }
    
        suspend fun unprotectStreamAsync(protectedStream: Inspectable?, unprotectedStream: Inspectable?): windows.security.enterprisedata.DataProtectionInfo? {
            val operation = memScoped {
                val q0 = protectedStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val q1 = unprotectedStream?.let { query(it.ptr, guidOf(0x905a0fe6u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDataProtectionManagerStatics_9(factory("Windows.Security.EnterpriseData.DataProtectionManager", guidOf(0xb6149b74u, 0x9144u, 0x4ee4u, 0x8a8a30b5f361430euL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe12bb475u, 0x3f2bu, 0x51c9u, 0x83c6a5661086b6c3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.DataProtectionInfo(it) }
                }
            }
        }
    
        suspend fun getProtectionInfoAsync(protectedData: Inspectable?): windows.security.enterprisedata.DataProtectionInfo? {
            val operation = memScoped {
                val q0 = protectedData?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDataProtectionManagerStatics_10(factory("Windows.Security.EnterpriseData.DataProtectionManager", guidOf(0xb6149b74u, 0x9144u, 0x4ee4u, 0x8a8a30b5f361430euL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe12bb475u, 0x3f2bu, 0x51c9u, 0x83c6a5661086b6c3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.DataProtectionInfo(it) }
                }
            }
        }
    
        suspend fun getStreamProtectionInfoAsync(protectedStream: Inspectable?): windows.security.enterprisedata.DataProtectionInfo? {
            val operation = memScoped {
                val q0 = protectedStream?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIDataProtectionManagerStatics_11(factory("Windows.Security.EnterpriseData.DataProtectionManager", guidOf(0xb6149b74u, 0x9144u, 0x4ee4u, 0x8a8a30b5f361430euL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe12bb475u, 0x3f2bu, 0x51c9u, 0x83c6a5661086b6c3uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.DataProtectionInfo(it) }
                }
            }
        }
    
    }
}

object DataProtectionStatus {
    const val ProtectedToOtherIdentity: Int = 0
    const val Protected: Int = 1
    const val Revoked: Int = 2
    const val Unprotected: Int = 3
    const val LicenseExpired: Int = 4
    const val AccessSuspended: Int = 5
}

object EnforcementLevel {
    const val NoProtection: Int = 0
    const val Silent: Int = 1
    const val Override: Int = 2
    const val Block: Int = 3
}

private fun abiIFileProtectionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileProtectionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileProtectionInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileProtectionInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FileProtectionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIFileProtectionInfo_6(ptr, out.ptr))
        out.value
    }
    val isRoamable: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFileProtectionInfo_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val identity: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFileProtectionInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val isProtectWhileOpenSupported: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFileProtectionInfo2_6(query(this@FileProtectionInfo.ptr, guidOf(0x82123a4cu, 0x557au, 0x498du, 0x8e94944cd5836432uL)), out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4ee96486u, 0x147eu, 0x4dd0u, 0x8faf5253ed91ad0cuL)
    }
}

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIFileProtectionManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ProtectedContainerImportResult: CValue<GUID> get() = guidOf(0x384e9499u, 0xd491u, 0x5297u, 0xbebab33a3d67f207uL)

private fun abiIFileProtectionManagerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_17816(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_17817(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_17818(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_17816(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_17817(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_17818(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_17819(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.security.enterprisedata.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_17819(ptr, out.ptr))
        out.value?.let { windows.security.enterprisedata.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_ProtectedContainerExportResult: CValue<GUID> get() = guidOf(0xc99f0b2eu, 0x67adu, 0x518au, 0x866fe39b4567b110uL)

private fun abiIFileProtectionManagerStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_FileProtectionInfo: CValue<GUID> get() = guidOf(0x67e04591u, 0x2d11u, 0x5018u, 0x9ff00b85520b888buL)

private fun abiIFileProtectionManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFileProtectionManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFileProtectionManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileProtectionManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileProtectionManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileProtectionManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_ProtectedFileCreateResult: CValue<GUID> get() = guidOf(0xd7f98a9cu, 0x738eu, 0x50f6u, 0x93e32608baf54be9uL)

private fun abiIFileProtectionManagerStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3, address(a4))

private fun abiIFileProtectionManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIFileProtectionManagerStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class FileProtectionManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun isContainerAsync(file: Inspectable?): Boolean {
            val operation = memScoped {
                val q0 = file?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics2_6(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x83d2a745u, 0x483u, 0x41abu, 0xb2d5bc7f23d74ebbuL)), q0, out.ptr))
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
    
        suspend fun loadFileFromContainerAsync(containerFile: Inspectable?, target: Inspectable?, collisionOption: Int): windows.security.enterprisedata.ProtectedContainerImportResult? {
            val operation = memScoped {
                val q0 = containerFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q1 = target?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics2_7(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x83d2a745u, 0x483u, 0x41abu, 0xb2d5bc7f23d74ebbuL)), q0, q1, collisionOption, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcfea00f8u, 0xd2adu, 0x5ad2u, 0xa396e4f71b9a7c3fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.ProtectedContainerImportResult(it) }
                }
            }
        }
    
        suspend fun saveFileAsContainerAsync(protectedFile: Inspectable?, sharedWithIdentities: Inspectable?): windows.security.enterprisedata.ProtectedContainerExportResult? {
            val operation = memScoped {
                val q0 = protectedFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q1 = sharedWithIdentities?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics2_8(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x83d2a745u, 0x483u, 0x41abu, 0xb2d5bc7f23d74ebbuL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x560c5521u, 0x5008u, 0x5272u, 0xa766941f70718bc6uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.ProtectedContainerExportResult(it) }
                }
            }
        }
    
        suspend fun protectAsync(target: Inspectable?, identity: String): windows.security.enterprisedata.FileProtectionInfo? {
            val operation = memScoped {
                val q0 = target?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val h1 = hstringOf(identity)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics_6(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x5846fc9bu, 0xe613u, 0x426bu, 0xbb3888cba1dc9adbuL)), q0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2918ffeau, 0xe091u, 0x53e2u, 0xbde5617c9bb3d8feuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.FileProtectionInfo(it) }
                }
            }
        }
    
        suspend fun copyProtectionAsync(source: Inspectable?, target: Inspectable?): Boolean {
            val operation = memScoped {
                val q0 = source?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val q1 = target?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics_7(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x5846fc9bu, 0xe613u, 0x426bu, 0xbb3888cba1dc9adbuL)), q0, q1, out.ptr))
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
    
        suspend fun getProtectionInfoAsync(source: Inspectable?): windows.security.enterprisedata.FileProtectionInfo? {
            val operation = memScoped {
                val q0 = source?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics_8(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x5846fc9bu, 0xe613u, 0x426bu, 0xbb3888cba1dc9adbuL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2918ffeau, 0xe091u, 0x53e2u, 0xbde5617c9bb3d8feuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.FileProtectionInfo(it) }
                }
            }
        }
    
        suspend fun saveFileAsContainerAsync(protectedFile: Inspectable?): windows.security.enterprisedata.ProtectedContainerExportResult? {
            val operation = memScoped {
                val q0 = protectedFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics_9(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x5846fc9bu, 0xe613u, 0x426bu, 0xbb3888cba1dc9adbuL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x560c5521u, 0x5008u, 0x5272u, 0xa766941f70718bc6uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.ProtectedContainerExportResult(it) }
                }
            }
        }
    
        suspend fun loadFileFromContainerAsync(containerFile: Inspectable?): windows.security.enterprisedata.ProtectedContainerImportResult? {
            val operation = memScoped {
                val q0 = containerFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics_10(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x5846fc9bu, 0xe613u, 0x426bu, 0xbb3888cba1dc9adbuL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcfea00f8u, 0xd2adu, 0x5ad2u, 0xa396e4f71b9a7c3fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.ProtectedContainerImportResult(it) }
                }
            }
        }
    
        suspend fun loadFileFromContainerAsync(containerFile: Inspectable?, target: Inspectable?): windows.security.enterprisedata.ProtectedContainerImportResult? {
            val operation = memScoped {
                val q0 = containerFile?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q1 = target?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics_11(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x5846fc9bu, 0xe613u, 0x426bu, 0xbb3888cba1dc9adbuL)), q0, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcfea00f8u, 0xd2adu, 0x5ad2u, 0xa396e4f71b9a7c3fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.ProtectedContainerImportResult(it) }
                }
            }
        }
    
        suspend fun createProtectedAndOpenAsync(parentFolder: Inspectable?, desiredName: String, identity: String, collisionOption: Int): windows.security.enterprisedata.ProtectedFileCreateResult? {
            val operation = memScoped {
                val q0 = parentFolder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
                val h1 = hstringOf(desiredName)
                val h2 = hstringOf(identity)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics_12(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x5846fc9bu, 0xe613u, 0x426bu, 0xbb3888cba1dc9adbuL)), q0, h1, h2, collisionOption, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x6c44a868u, 0x7c80u, 0x5187u, 0xa08d379be41909f6uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.ProtectedFileCreateResult(it) }
                }
            }
        }
    
        suspend fun unprotectAsync(target: Inspectable?): windows.security.enterprisedata.FileProtectionInfo? {
            val operation = memScoped {
                val q0 = target?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics3_6(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x6918849au, 0x624fu, 0x46d6u, 0xb241e9cd5fdf3e3fuL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2918ffeau, 0xe091u, 0x53e2u, 0xbde5617c9bb3d8feuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.FileProtectionInfo(it) }
                }
            }
        }
    
        suspend fun unprotectAsync(target: Inspectable?, options: windows.security.enterprisedata.FileUnprotectOptions?): windows.security.enterprisedata.FileProtectionInfo? {
            val operation = memScoped {
                val q0 = target?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileProtectionManagerStatics3_7(factory("Windows.Security.EnterpriseData.FileProtectionManager", guidOf(0x6918849au, 0x624fu, 0x46d6u, 0xb241e9cd5fdf3e3fuL)), q0, options?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2918ffeau, 0xe091u, 0x53e2u, 0xbde5617c9bb3d8feuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.enterprisedata.FileProtectionInfo(it) }
                }
            }
        }
    
    }
}

object FileProtectionStatus {
    const val Undetermined: Int = 0
    const val Unknown: Int = 0
    const val Unprotected: Int = 1
    const val Revoked: Int = 2
    const val Protected: Int = 3
    const val ProtectedByOtherUser: Int = 4
    const val ProtectedToOtherEnterprise: Int = 5
    const val NotProtectable: Int = 6
    const val ProtectedToOtherIdentity: Int = 7
    const val LicenseExpired: Int = 8
    const val AccessSuspended: Int = 9
    const val FileInUse: Int = 10
}

val IID_IAsyncOperation_FileProtectionStatus: CValue<GUID> get() = guidOf(0x33efe7cu, 0x709eu, 0x53a8u, 0x8e64cdab6bd1ed59uL)

private fun abiIFileRevocationManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFileRevocationManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIFileRevocationManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileRevocationManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class FileRevocationManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun protectAsync(storageItem: Inspectable?, enterpriseIdentity: String): Int {
            val operation = memScoped {
                val q0 = storageItem?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val h1 = hstringOf(enterpriseIdentity)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRevocationManagerStatics_6(factory("Windows.Security.EnterpriseData.FileRevocationManager", guidOf(0x256bbc3du, 0x1c5du, 0x4260u, 0x8c759144cfb78ba9uL)), q0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe104f25bu, 0xb957u, 0x5ed4u, 0xb1c51993604cfeaeuL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun copyProtectionAsync(sourceStorageItem: Inspectable?, targetStorageItem: Inspectable?): Boolean {
            val operation = memScoped {
                val q0 = sourceStorageItem?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val q1 = targetStorageItem?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRevocationManagerStatics_7(factory("Windows.Security.EnterpriseData.FileRevocationManager", guidOf(0x256bbc3du, 0x1c5du, 0x4260u, 0x8c759144cfb78ba9uL)), q0, q1, out.ptr))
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
    
        fun revoke(enterpriseIdentity: String): Unit = memScoped {
            val h0 = hstringOf(enterpriseIdentity)
            checkHresult(abiIFileRevocationManagerStatics_8(factory("Windows.Security.EnterpriseData.FileRevocationManager", guidOf(0x256bbc3du, 0x1c5du, 0x4260u, 0x8c759144cfb78ba9uL)), h0))
            Unit
        }
    
        suspend fun getStatusAsync(storageItem: Inspectable?): Int {
            val operation = memScoped {
                val q0 = storageItem?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIFileRevocationManagerStatics_9(factory("Windows.Security.EnterpriseData.FileRevocationManager", guidOf(0x256bbc3du, 0x1c5du, 0x4260u, 0x8c759144cfb78ba9uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe104f25bu, 0xb957u, 0x5ed4u, 0xb1c51993604cfeaeuL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
    }
}

private fun abiIFileUnprotectOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFileUnprotectOptions_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFileUnprotectOptionsFactory_6(self: COpaquePointer?, a0: UByte, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

class FileUnprotectOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(audit: Boolean) : this(newFileUnprotectOptions0(audit))
    var audit: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFileUnprotectOptions_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFileUnprotectOptions_6(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7d1312f1u, 0x3b0du, 0x4dd8u, 0xa1f81ec53822e2f3uL)
    }
}

private fun newFileUnprotectOptions0(audit: Boolean): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIFileUnprotectOptionsFactory_6(factory("Windows.Security.EnterpriseData.FileUnprotectOptions", guidOf(0x51aeb39cu, 0xda8cu, 0x4c3fu, 0x9bfbcb73a7cce0dduL)), (if (audit) 1 else 0).toUByte(), out.ptr))
    out.value!!
}

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_17837(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_17838(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_17837(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_17838(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIProtectedAccessResumedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProtectedAccessResumedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val identities: windows.security.enterprisedata.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectedAccessResumedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.security.enterprisedata.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac4dca59u, 0x5d80u, 0x4e95u, 0x8c5f8539450eebe0uL)
    }
}

private fun abiIProtectedAccessSuspendingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectedAccessSuspendingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectedAccessSuspendingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProtectedAccessSuspendingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val identities: windows.security.enterprisedata.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectedAccessSuspendingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.security.enterprisedata.IVectorView_String(it) }
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIProtectedAccessSuspendingEventArgs_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectedAccessSuspendingEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75a193e0u, 0xa344u, 0x429fu, 0xb97504fc1f88c185uL)
    }
}

private fun abiIProtectedContainerExportResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectedContainerExportResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProtectedContainerExportResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProtectedContainerExportResult_6(ptr, out.ptr))
        out.value
    }
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectedContainerExportResult_7(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3948ef95u, 0xf7fbu, 0x4b42u, 0xafb0df70b41543c1uL)
    }
}

private fun abiIProtectedContainerImportResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectedContainerImportResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProtectedContainerImportResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProtectedContainerImportResult_6(ptr, out.ptr))
        out.value
    }
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectedContainerImportResult_7(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcdb780d1u, 0xe7bbu, 0x4d1au, 0x933934dc41149f9buL)
    }
}

private fun abiIProtectedContentRevokedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProtectedContentRevokedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val identities: windows.security.enterprisedata.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectedContentRevokedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.security.enterprisedata.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63686821u, 0x58b9u, 0x47eeu, 0x93d9f0f741cf43f0uL)
    }
}

private fun abiIProtectedFileCreateResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectedFileCreateResult_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectedFileCreateResult_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ProtectedFileCreateResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val file: windows.storage.StorageFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectedFileCreateResult_6(ptr, out.ptr))
        out.value?.let { windows.storage.StorageFile(it) }
    }
    val stream: windows.storage.streams.IRandomAccessStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectedFileCreateResult_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val protectionInfo: windows.security.enterprisedata.FileProtectionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectedFileCreateResult_8(ptr, out.ptr))
        out.value?.let { windows.security.enterprisedata.FileProtectionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28e3ed6au, 0xe9e7u, 0x4a03u, 0x9f53bdb16172699buL)
    }
}

object ProtectedImportExportStatus {
    const val Ok: Int = 0
    const val Undetermined: Int = 1
    const val Unprotected: Int = 2
    const val Revoked: Int = 3
    const val NotRoamable: Int = 4
    const val ProtectedToOtherIdentity: Int = 5
    const val LicenseExpired: Int = 6
    const val AccessSuspended: Int = 7
}

object ProtectionPolicyAuditAction {
    const val Decrypt: Int = 0
    const val CopyToLocation: Int = 1
    const val SendToRecipient: Int = 2
    const val Other: Int = 3
}

private fun abiIProtectionPolicyAuditInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyAuditInfo_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIProtectionPolicyAuditInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyAuditInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyAuditInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyAuditInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyAuditInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyAuditInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyAuditInfoFactory_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4))

private fun abiIProtectionPolicyAuditInfoFactory_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

class ProtectionPolicyAuditInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(action: Int, dataDescription: String, sourceDescription: String, targetDescription: String) : this(newProtectionPolicyAuditInfo0(action, dataDescription, sourceDescription, targetDescription))
    constructor(action: Int, dataDescription: String) : this(newProtectionPolicyAuditInfo1(action, dataDescription))
    var action: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIProtectionPolicyAuditInfo_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIProtectionPolicyAuditInfo_6(ptr, value))
        }
    var dataDescription: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectionPolicyAuditInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIProtectionPolicyAuditInfo_8(ptr, h0))
        }
    var sourceDescription: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectionPolicyAuditInfo_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIProtectionPolicyAuditInfo_10(ptr, h0))
        }
    var targetDescription: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectionPolicyAuditInfo_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIProtectionPolicyAuditInfo_12(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x425ab7e4u, 0xfeb7u, 0x44fcu, 0xb3bbc3c4d7ecbebbuL)
    }
}

private fun newProtectionPolicyAuditInfo0(action: Int, dataDescription: String, sourceDescription: String, targetDescription: String): COpaquePointer = memScoped {
    val h1 = hstringOf(dataDescription)
    val h2 = hstringOf(sourceDescription)
    val h3 = hstringOf(targetDescription)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIProtectionPolicyAuditInfoFactory_6(factory("Windows.Security.EnterpriseData.ProtectionPolicyAuditInfo", guidOf(0x7ed4180bu, 0x92e8u, 0x42d5u, 0x83d425440b423549uL)), action, h1, h2, h3, out.ptr))
    out.value!!
}

private fun newProtectionPolicyAuditInfo1(action: Int, dataDescription: String): COpaquePointer = memScoped {
    val h1 = hstringOf(dataDescription)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIProtectionPolicyAuditInfoFactory_7(factory("Windows.Security.EnterpriseData.ProtectionPolicyAuditInfo", guidOf(0x7ed4180bu, 0x92e8u, 0x42d5u, 0x83d425440b423549uL)), action, h1, out.ptr))
    out.value!!
}

object ProtectionPolicyEvaluationResult {
    const val Allowed: Int = 0
    const val Blocked: Int = 1
    const val ConsentRequired: Int = 2
}

private fun abiIProtectionPolicyManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyManager2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyManager2_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIProtectionPolicyManagerStatics4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ProtectionPolicyEvaluationResult: CValue<GUID> get() = guidOf(0xe8d81715u, 0xc56cu, 0x5a6bu, 0xb7385df6c2775b7buL)

private fun abiIProtectionPolicyManagerStatics4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5))

private fun abiIProtectionPolicyManagerStatics4_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5))

val IID_IIterable_IStorageItem: CValue<GUID> get() = guidOf(0xbb8b8418u, 0x65d1u, 0x544bu, 0xb0836d172f568c73uL)

val IID_IIterator_IStorageItem: CValue<GUID> get() = guidOf(0x5b487c2u, 0x3830u, 0x5d3cu, 0x98da25fa11542dbduL)

class IIterator_IStorageItem(ptr: COpaquePointer) : ComIterator<windows.storage.IStorageItem?>(ptr) {
    override val current: windows.storage.IStorageItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_17816(ptr, out.ptr))
        out.value?.let { windows.storage.IStorageItem(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_17817(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_17818(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b487c2u, 0x3830u, 0x5d3cu, 0x98da25fa11542dbduL)
    }
}

class IIterable_IStorageItem(ptr: COpaquePointer) : ComIterable<windows.storage.IStorageItem?>(ptr) {
    override fun first(): windows.security.enterprisedata.IIterator_IStorageItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_17819(ptr, out.ptr))
        out.value?.let { windows.security.enterprisedata.IIterator_IStorageItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb8b8418u, 0x65d1u, 0x544bu, 0xb0836d172f568c73uL)
    }
}

private fun abiIProtectionPolicyManagerStatics4_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIProtectionPolicyManagerStatics4_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4, address(a5))

private fun abiIProtectionPolicyManagerStatics4_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIProtectionPolicyManagerStatics4_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: Int, a5: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4, address(a5))

private fun abiIProtectionPolicyManagerStatics4_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProtectionPolicyManagerStatics4_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIProtectionPolicyManagerStatics4_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyManagerStatics4_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProtectionPolicyManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIProtectionPolicyManagerStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProtectionPolicyManagerStatics2_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProtectionPolicyManagerStatics2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProtectionPolicyManagerStatics2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProtectionPolicyManagerStatics2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProtectionPolicyManagerStatics2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProtectionPolicyManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProtectionPolicyManagerStatics_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIProtectionPolicyManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIProtectionPolicyManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIProtectionPolicyManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyManagerStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIProtectionPolicyManagerStatics_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProtectionPolicyManagerStatics_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIProtectionPolicyManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIProtectionPolicyManagerStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIProtectionPolicyManagerStatics3_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIProtectionPolicyManagerStatics3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIProtectionPolicyManagerStatics3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class ProtectionPolicyManager(ptr: COpaquePointer) : Inspectable(ptr) {
    var identity: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIProtectionPolicyManager_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIProtectionPolicyManager_6(ptr, h0))
        }
    var showEnterpriseIndicator: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIProtectionPolicyManager2_7(query(this@ProtectionPolicyManager.ptr, guidOf(0xabf7527au, 0x8435u, 0x417fu, 0x99b651beaf365888uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIProtectionPolicyManager2_6(query(this@ProtectionPolicyManager.ptr, guidOf(0xabf7527au, 0x8435u, 0x417fu, 0x99b651beaf365888uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd5703e18u, 0xa08du, 0x47e6u, 0xa2409934d7165eb5uL)
        fun isRoamableProtectionEnabled(identity: String): Boolean = memScoped {
            val h0 = hstringOf(identity)
            val out = alloc<UByteVar>()
            checkHresult(abiIProtectionPolicyManagerStatics4_6(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        suspend fun requestAccessAsync(sourceIdentity: String, targetIdentity: String, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?, messageFromApp: String, behavior: Int): Int {
            val operation = memScoped {
                val h0 = hstringOf(sourceIdentity)
                val h1 = hstringOf(targetIdentity)
                val h3 = hstringOf(messageFromApp)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics4_7(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), h0, h1, auditInfo?.ptr, h3, behavior, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessForAppAsync(sourceIdentity: String, appPackageFamilyName: String, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?, messageFromApp: String, behavior: Int): Int {
            val operation = memScoped {
                val h0 = hstringOf(sourceIdentity)
                val h1 = hstringOf(appPackageFamilyName)
                val h3 = hstringOf(messageFromApp)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics4_8(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), h0, h1, auditInfo?.ptr, h3, behavior, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessToFilesForAppAsync(sourceItemList: Inspectable?, appPackageFamilyName: String, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?): Int {
            val operation = memScoped {
                val q0 = sourceItemList?.let { query(it.ptr, guidOf(0xbb8b8418u, 0x65d1u, 0x544bu, 0xb0836d172f568c73uL)) }
                val h1 = hstringOf(appPackageFamilyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics4_9(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), q0, h1, auditInfo?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessToFilesForAppAsync(sourceItemList: Inspectable?, appPackageFamilyName: String, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?, messageFromApp: String, behavior: Int): Int {
            val operation = memScoped {
                val q0 = sourceItemList?.let { query(it.ptr, guidOf(0xbb8b8418u, 0x65d1u, 0x544bu, 0xb0836d172f568c73uL)) }
                val h1 = hstringOf(appPackageFamilyName)
                val h3 = hstringOf(messageFromApp)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics4_10(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), q0, h1, auditInfo?.ptr, h3, behavior, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessToFilesForProcessAsync(sourceItemList: Inspectable?, processId: UInt, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?): Int {
            val operation = memScoped {
                val q0 = sourceItemList?.let { query(it.ptr, guidOf(0xbb8b8418u, 0x65d1u, 0x544bu, 0xb0836d172f568c73uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics4_11(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), q0, processId, auditInfo?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessToFilesForProcessAsync(sourceItemList: Inspectable?, processId: UInt, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?, messageFromApp: String, behavior: Int): Int {
            val operation = memScoped {
                val q0 = sourceItemList?.let { query(it.ptr, guidOf(0xbb8b8418u, 0x65d1u, 0x544bu, 0xb0836d172f568c73uL)) }
                val h3 = hstringOf(messageFromApp)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics4_12(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), q0, processId, auditInfo?.ptr, h3, behavior, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun isFileProtectionRequiredAsync(target: Inspectable?, identity: String): Boolean {
            val operation = memScoped {
                val q0 = target?.let { query(it.ptr, guidOf(0x4207a996u, 0xca2fu, 0x42f7u, 0xbde88b10457a7f30uL)) }
                val h1 = hstringOf(identity)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics4_13(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), q0, h1, out.ptr))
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
    
        suspend fun isFileProtectionRequiredForNewFileAsync(parentFolder: Inspectable?, identity: String, desiredName: String): Boolean {
            val operation = memScoped {
                val q0 = parentFolder?.let { query(it.ptr, guidOf(0x72d1cb78u, 0xb3efu, 0x4f75u, 0xa80b6fd9dae2944buL)) }
                val h1 = hstringOf(identity)
                val h2 = hstringOf(desiredName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics4_14(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), q0, h1, h2, out.ptr))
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
    
        val primaryManagedIdentity: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProtectionPolicyManagerStatics4_15(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getPrimaryManagedIdentityForIdentity(identity: String): String = memScoped {
            val h0 = hstringOf(identity)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProtectionPolicyManagerStatics4_16(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x20b794dbu, 0xccbdu, 0x490fu, 0x8c8349ccb77aea6cuL)), h0, out.ptr))
            takeHstring(out.value)
        }
    
        fun hasContentBeenRevokedSince(identity: String, since: windows.foundation.DateTime): Boolean = memScoped {
            val h0 = hstringOf(identity)
            val s1 = allocArray<LongVar>(1)
            since.write(s1)
            val out = alloc<UByteVar>()
            checkHresult(abiIProtectionPolicyManagerStatics2_6(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xb68f9a8cu, 0x39e0u, 0x4649u, 0xb2e4070ab8a579b3uL)), h0, byValue(s1, 8L), out.ptr))
            out.value.toInt() != 0
        }
    
        fun checkAccessForApp(sourceIdentity: String, appPackageFamilyName: String): Int = memScoped {
            val h0 = hstringOf(sourceIdentity)
            val h1 = hstringOf(appPackageFamilyName)
            val out = alloc<IntVar>()
            checkHresult(abiIProtectionPolicyManagerStatics2_7(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xb68f9a8cu, 0x39e0u, 0x4649u, 0xb2e4070ab8a579b3uL)), h0, h1, out.ptr))
            out.value
        }
    
        suspend fun requestAccessForAppAsync(sourceIdentity: String, appPackageFamilyName: String): Int {
            val operation = memScoped {
                val h0 = hstringOf(sourceIdentity)
                val h1 = hstringOf(appPackageFamilyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics2_8(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xb68f9a8cu, 0x39e0u, 0x4649u, 0xb2e4070ab8a579b3uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        fun getEnforcementLevel(identity: String): Int = memScoped {
            val h0 = hstringOf(identity)
            val out = alloc<IntVar>()
            checkHresult(abiIProtectionPolicyManagerStatics2_9(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xb68f9a8cu, 0x39e0u, 0x4649u, 0xb2e4070ab8a579b3uL)), h0, out.ptr))
            out.value
        }
    
        fun isUserDecryptionAllowed(identity: String): Boolean = memScoped {
            val h0 = hstringOf(identity)
            val out = alloc<UByteVar>()
            checkHresult(abiIProtectionPolicyManagerStatics2_10(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xb68f9a8cu, 0x39e0u, 0x4649u, 0xb2e4070ab8a579b3uL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isProtectionUnderLockRequired(identity: String): Boolean = memScoped {
            val h0 = hstringOf(identity)
            val out = alloc<UByteVar>()
            checkHresult(abiIProtectionPolicyManagerStatics2_11(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xb68f9a8cu, 0x39e0u, 0x4649u, 0xb2e4070ab8a579b3uL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        fun onPolicyChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xb68f9a8cu, 0x39e0u, 0x4649u, 0xb2e4070ab8a579b3uL)), 12, 13, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        val isProtectionEnabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIProtectionPolicyManagerStatics2_14(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xb68f9a8cu, 0x39e0u, 0x4649u, 0xb2e4070ab8a579b3uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun isIdentityManaged(identity: String): Boolean = memScoped {
            val h0 = hstringOf(identity)
            val out = alloc<UByteVar>()
            checkHresult(abiIProtectionPolicyManagerStatics_6(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        fun tryApplyProcessUIPolicy(identity: String): Boolean = memScoped {
            val h0 = hstringOf(identity)
            val out = alloc<UByteVar>()
            checkHresult(abiIProtectionPolicyManagerStatics_7(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        fun clearProcessUIPolicy(): Unit = memScoped {
            checkHresult(abiIProtectionPolicyManagerStatics_8(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL))))
            Unit
        }
    
        fun createCurrentThreadNetworkContext(identity: String): windows.security.enterprisedata.ThreadNetworkContext? = memScoped {
            val h0 = hstringOf(identity)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProtectionPolicyManagerStatics_9(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), h0, out.ptr))
            out.value?.let { windows.security.enterprisedata.ThreadNetworkContext(it) }
        }
    
        suspend fun getPrimaryManagedIdentityForNetworkEndpointAsync(endpointHost: windows.networking.HostName?): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics_10(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), endpointHost?.ptr, out.ptr))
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
    
        fun revokeContent(identity: String): Unit = memScoped {
            val h0 = hstringOf(identity)
            checkHresult(abiIProtectionPolicyManagerStatics_11(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), h0))
            Unit
        }
    
        fun getForCurrentView(): windows.security.enterprisedata.ProtectionPolicyManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIProtectionPolicyManagerStatics_12(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), out.ptr))
            out.value?.let { windows.security.enterprisedata.ProtectionPolicyManager(it) }
        }
    
        fun onProtectedAccessSuspending(handler: (Inspectable?, windows.security.enterprisedata.ProtectedAccessSuspendingEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), 13, 14, delegate2(guidOf(0xfe8bb4d8u, 0xd3du, 0x5416u, 0xb3909ead5dd9b384uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.security.enterprisedata.ProtectedAccessSuspendingEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onProtectedAccessResumed(handler: (Inspectable?, windows.security.enterprisedata.ProtectedAccessResumedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), 15, 16, delegate2(guidOf(0x9efe4d36u, 0x6549u, 0x5222u, 0x9bc24d5d929d005cuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.security.enterprisedata.ProtectedAccessResumedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun onProtectedContentRevoked(handler: (Inspectable?, windows.security.enterprisedata.ProtectedContentRevokedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), 17, 18, delegate2(guidOf(0x4ff76357u, 0x6805u, 0x573eu, 0xa67d2c594f5004b7uL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.security.enterprisedata.ProtectedContentRevokedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun checkAccess(sourceIdentity: String, targetIdentity: String): Int = memScoped {
            val h0 = hstringOf(sourceIdentity)
            val h1 = hstringOf(targetIdentity)
            val out = alloc<IntVar>()
            checkHresult(abiIProtectionPolicyManagerStatics_19(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), h0, h1, out.ptr))
            out.value
        }
    
        suspend fun requestAccessAsync(sourceIdentity: String, targetIdentity: String): Int {
            val operation = memScoped {
                val h0 = hstringOf(sourceIdentity)
                val h1 = hstringOf(targetIdentity)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics_20(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0xc0bffc66u, 0x8c3du, 0x4d56u, 0x8804c68f0ad32ec5uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessAsync(sourceIdentity: String, targetIdentity: String, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?): Int {
            val operation = memScoped {
                val h0 = hstringOf(sourceIdentity)
                val h1 = hstringOf(targetIdentity)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics3_6(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x48ff9e8cu, 0x6a6fu, 0x4d9fu, 0xbced18ab537aa015uL)), h0, h1, auditInfo?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessAsync(sourceIdentity: String, targetIdentity: String, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?, messageFromApp: String): Int {
            val operation = memScoped {
                val h0 = hstringOf(sourceIdentity)
                val h1 = hstringOf(targetIdentity)
                val h3 = hstringOf(messageFromApp)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics3_7(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x48ff9e8cu, 0x6a6fu, 0x4d9fu, 0xbced18ab537aa015uL)), h0, h1, auditInfo?.ptr, h3, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessForAppAsync(sourceIdentity: String, appPackageFamilyName: String, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?): Int {
            val operation = memScoped {
                val h0 = hstringOf(sourceIdentity)
                val h1 = hstringOf(appPackageFamilyName)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics3_8(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x48ff9e8cu, 0x6a6fu, 0x4d9fu, 0xbced18ab537aa015uL)), h0, h1, auditInfo?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun requestAccessForAppAsync(sourceIdentity: String, appPackageFamilyName: String, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?, messageFromApp: String): Int {
            val operation = memScoped {
                val h0 = hstringOf(sourceIdentity)
                val h1 = hstringOf(appPackageFamilyName)
                val h3 = hstringOf(messageFromApp)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIProtectionPolicyManagerStatics3_9(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x48ff9e8cu, 0x6a6fu, 0x4d9fu, 0xbced18ab537aa015uL)), h0, h1, auditInfo?.ptr, h3, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x2833ba54u, 0xa4e1u, 0x5c2du, 0x8a7a136e8510c78buL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        fun logAuditEvent(sourceIdentity: String, targetIdentity: String, auditInfo: windows.security.enterprisedata.ProtectionPolicyAuditInfo?): Unit = memScoped {
            val h0 = hstringOf(sourceIdentity)
            val h1 = hstringOf(targetIdentity)
            checkHresult(abiIProtectionPolicyManagerStatics3_10(factory("Windows.Security.EnterpriseData.ProtectionPolicyManager", guidOf(0x48ff9e8cu, 0x6a6fu, 0x4d9fu, 0xbced18ab537aa015uL)), h0, h1, auditInfo?.ptr))
            Unit
        }
    
    }
}

object ProtectionPolicyRequestAccessBehavior {
    const val Decrypt: Int = 0
    const val TreatOverridePolicyAsBlock: Int = 1
}

private fun abiIClosable_6_17897(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class ThreadNetworkContext(ptr: COpaquePointer) : Inspectable(ptr) {
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_17897(query(this@ThreadNetworkContext.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa4ea8e9u, 0xef13u, 0x405au, 0xb12cd7348c6f41fcuL)
    }
}

