@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.socialinfo.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISocialDashboardItemUpdater_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialDashboardItemUpdater_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialDashboardItemUpdater_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialDashboardItemUpdater_9(self: COpaquePointer?, a0: Long): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISocialDashboardItemUpdater_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialDashboardItemUpdater_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialDashboardItemUpdater_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialDashboardItemUpdater_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialDashboardItemUpdater_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SocialDashboardItemUpdater(ptr: COpaquePointer) : Inspectable(ptr) {
    val ownerRemoteId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialDashboardItemUpdater_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val content: windows.applicationmodel.socialinfo.SocialFeedContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialDashboardItemUpdater_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedContent(it) }
    }
    var timestamp: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISocialDashboardItemUpdater_8(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISocialDashboardItemUpdater_9(ptr, byValue(s0, 8L)))
        }
    var thumbnail: windows.applicationmodel.socialinfo.SocialItemThumbnail?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialDashboardItemUpdater_11(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialItemThumbnail(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialDashboardItemUpdater_10(ptr, value?.ptr))
        }
    suspend fun commitAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISocialDashboardItemUpdater_12(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    var targetUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialDashboardItemUpdater_13(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialDashboardItemUpdater_14(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3cde9dc9u, 0x4800u, 0x46cdu, 0x869b1973ec685bdeuL)
    }
}

private fun abiISocialFeedUpdater_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedUpdater_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_SocialFeedItem: CValue<GUID> get() = guidOf(0x36cd5297u, 0x36c3u, 0x56a7u, 0x9656ec9d5bde7abauL)

private fun abiIVector_1_6_3709(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_3710(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SocialFeedItem: CValue<GUID> get() = guidOf(0xe6be2bb8u, 0xfc75u, 0x585cu, 0x836c34f3ff87680fuL)

private fun abiIVectorView_1_6_3711(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3712(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SocialFeedItem(ptr: COpaquePointer) : ComVector<windows.applicationmodel.socialinfo.SocialFeedItem?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.socialinfo.SocialFeedItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3711(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3712(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6be2bb8u, 0xfc75u, 0x585cu, 0x836c34f3ff87680fuL)
    }
}

private fun abiIVector_1_8_3713(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_3714(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_3715(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_3716(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_3717(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_3718(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_3719(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_SocialFeedItem(ptr: COpaquePointer) : ComVector<windows.applicationmodel.socialinfo.SocialFeedItem?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.socialinfo.SocialFeedItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_3709(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_3710(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.socialinfo.provider.IVectorView_SocialFeedItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_3713(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.provider.IVectorView_SocialFeedItem(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.socialinfo.SocialFeedItem?): Unit = memScoped {
        checkHresult(abiIVector_1_10_3714(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.socialinfo.SocialFeedItem?): Unit = memScoped {
        checkHresult(abiIVector_1_11_3715(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_3716(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.socialinfo.SocialFeedItem?): Unit = memScoped {
        checkHresult(abiIVector_1_13_3717(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_3718(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_3719(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x36cd5297u, 0x36c3u, 0x56a7u, 0x9656ec9d5bde7abauL)
    }
}

private fun abiISocialFeedUpdater_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedUpdater_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SocialFeedUpdater(ptr: COpaquePointer) : Inspectable(ptr) {
    val ownerRemoteId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedUpdater_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISocialFeedUpdater_7(ptr, out.ptr))
        out.value
    }
    val items: windows.applicationmodel.socialinfo.provider.IVector_SocialFeedItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedUpdater_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.provider.IVector_SocialFeedItem(it) }
    }
    suspend fun commitAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISocialFeedUpdater_9(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7a0c0aa7u, 0xed89u, 0x4bd5u, 0xa8d915f4d9861c10uL)
    }
}

val IID_IAsyncOperation_SocialFeedUpdater: CValue<GUID> get() = guidOf(0x4efa4da9u, 0xc556u, 0x59f4u, 0x9d99e7801c5b0f45uL)

private fun abiISocialInfoProviderManagerStatics_6(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Long) -> Int>>()!!(address(self), a0, a1, address(a2), address(a3))

val IID_IAsyncOperation_SocialDashboardItemUpdater: CValue<GUID> get() = guidOf(0x8bbca9a4u, 0xa4fcu, 0x5fe2u, 0xb6b10e5a75d05b07uL)

private fun abiISocialInfoProviderManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISocialInfoProviderManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISocialInfoProviderManagerStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiISocialInfoProviderManagerStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialInfoProviderManagerStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SocialInfoProviderManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun createSocialFeedUpdaterAsync(kind: Int, mode: Int, ownerRemoteId: String): windows.applicationmodel.socialinfo.provider.SocialFeedUpdater? {
            val operation = memScoped {
                val h2 = hstringOf(ownerRemoteId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISocialInfoProviderManagerStatics_6(factory("Windows.ApplicationModel.SocialInfo.Provider.SocialInfoProviderManager", guidOf(0x1b88e52bu, 0x7787u, 0x48d6u, 0xaa12d8e8f47ab85auL)), kind, mode, h2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb227474u, 0x80c0u, 0x5f33u, 0x9ff9234403abd6fauL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.socialinfo.provider.SocialFeedUpdater(it) }
                }
            }
        }
    
        suspend fun createDashboardItemUpdaterAsync(ownerRemoteId: String): windows.applicationmodel.socialinfo.provider.SocialDashboardItemUpdater? {
            val operation = memScoped {
                val h0 = hstringOf(ownerRemoteId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISocialInfoProviderManagerStatics_7(factory("Windows.ApplicationModel.SocialInfo.Provider.SocialInfoProviderManager", guidOf(0x1b88e52bu, 0x7787u, 0x48d6u, 0xaa12d8e8f47ab85auL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x33cfd9aau, 0x6c3cu, 0x50dfu, 0xbbc834c22a0e5b6buL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.socialinfo.provider.SocialDashboardItemUpdater(it) }
                }
            }
        }
    
        fun updateBadgeCountValue(itemRemoteId: String, newCount: Int): Unit = memScoped {
            val h0 = hstringOf(itemRemoteId)
            checkHresult(abiISocialInfoProviderManagerStatics_8(factory("Windows.ApplicationModel.SocialInfo.Provider.SocialInfoProviderManager", guidOf(0x1b88e52bu, 0x7787u, 0x48d6u, 0xaa12d8e8f47ab85auL)), h0, newCount))
            Unit
        }
    
        fun reportNewContentAvailable(contactRemoteId: String, kind: Int): Unit = memScoped {
            val h0 = hstringOf(contactRemoteId)
            checkHresult(abiISocialInfoProviderManagerStatics_9(factory("Windows.ApplicationModel.SocialInfo.Provider.SocialInfoProviderManager", guidOf(0x1b88e52bu, 0x7787u, 0x48d6u, 0xaa12d8e8f47ab85auL)), h0, kind))
            Unit
        }
    
        suspend fun provisionAsync(): Boolean {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISocialInfoProviderManagerStatics_10(factory("Windows.ApplicationModel.SocialInfo.Provider.SocialInfoProviderManager", guidOf(0x1b88e52bu, 0x7787u, 0x48d6u, 0xaa12d8e8f47ab85auL)), out.ptr))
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
    
        suspend fun deprovisionAsync(): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiISocialInfoProviderManagerStatics_11(factory("Windows.ApplicationModel.SocialInfo.Provider.SocialInfoProviderManager", guidOf(0x1b88e52bu, 0x7787u, 0x48d6u, 0xaa12d8e8f47ab85auL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

