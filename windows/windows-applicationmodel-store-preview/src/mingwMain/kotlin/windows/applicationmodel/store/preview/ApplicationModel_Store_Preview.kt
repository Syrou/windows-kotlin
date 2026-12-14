@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.store.preview

import kotlinx.cinterop.*
import windows.runtime.*

object DeliveryOptimizationDownloadMode {
    const val Simple: Int = 0
    const val HttpOnly: Int = 1
    const val Lan: Int = 2
    const val Group: Int = 3
    const val Internet: Int = 4
    const val Bypass: Int = 5
}

object DeliveryOptimizationDownloadModeSource {
    const val Default: Int = 0
    const val Policy: Int = 1
}

private fun abiIDeliveryOptimizationSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeliveryOptimizationSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDeliveryOptimizationSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class DeliveryOptimizationSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val downloadMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeliveryOptimizationSettings_6(ptr, out.ptr))
        out.value
    }
    val downloadModeSource: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIDeliveryOptimizationSettings_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1810fda0u, 0xe853u, 0x565eu, 0xb8747a8a7b9a0e0fuL)
        fun getCurrentSettings(): windows.applicationmodel.store.preview.DeliveryOptimizationSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDeliveryOptimizationSettingsStatics_6(factory("Windows.ApplicationModel.Store.Preview.DeliveryOptimizationSettings", guidOf(0x5c817cafu, 0xaed5u, 0x5999u, 0xb4c98c60898bc4f3uL)), out.ptr))
            out.value?.let { windows.applicationmodel.store.preview.DeliveryOptimizationSettings(it) }
        }
    
    }
}

private fun abiIStoreConfigurationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Long, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2, address(a3))

private fun abiIStoreConfigurationStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt())

private fun abiIStoreConfigurationStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreConfigurationStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_StoreSystemFeature: CValue<GUID> get() = guidOf(0x98a8577au, 0xb128u, 0x5400u, 0x8d3d58654eaaf957uL)

val IID_IIterator_StoreSystemFeature: CValue<GUID> get() = guidOf(0xd0455b2du, 0xd8aau, 0x557eu, 0x89a363c33e8cee99uL)

private fun abiIIterator_1_6_3836(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_3837(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_3838(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_StoreSystemFeature(ptr: COpaquePointer) : ComIterator<Int>(ptr) {
    override val current: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIIterator_1_6_3836(ptr, out.ptr))
        out.value
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_3837(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_3838(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0455b2du, 0xd8aau, 0x557eu, 0x89a363c33e8cee99uL)
    }
}

private fun abiIIterable_1_6_3839(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_StoreSystemFeature(ptr: COpaquePointer) : ComIterable<Int>(ptr) {
    override fun first(): windows.applicationmodel.store.preview.IIterator_StoreSystemFeature? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_3839(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.store.preview.IIterator_StoreSystemFeature(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98a8577au, 0xb128u, 0x5400u, 0x8d3d58654eaaf957uL)
    }
}

val IID_IAsyncOperation_IVectorView_StoreSystemFeature: CValue<GUID> get() = guidOf(0xb1713163u, 0xee1bu, 0x5290u, 0x8316f7ebb9d53163uL)

private fun abiIStoreConfigurationStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVectorView_1_6_3841(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3842(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StoreSystemFeature(ptr: COpaquePointer) : ComVector<Int>(ptr) {
    override operator fun get(index: UInt): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVectorView_1_6_3841(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3842(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc8f90757u, 0xebcfu, 0x5f2cu, 0xb9186487105b0ca1uL)
    }
}

private fun abiIStoreConfigurationStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics3_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IRandomAccessStreamReference: CValue<GUID> get() = guidOf(0x65178d50u, 0xe6a2u, 0x5d16u, 0xb24465e9725e5a0cuL)

private fun abiIStoreConfigurationStatics3_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIStoreConfigurationStatics3_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreConfigurationStatics3_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_3848(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_3848(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiIStoreConfigurationStatics3_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreConfigurationStatics3_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreConfigurationStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics4_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreConfigurationStatics4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics4_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreConfigurationStatics4_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics4_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreConfigurationStatics4_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics4_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIStoreConfigurationStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics5_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics5_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics5_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreConfigurationStatics5_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class StoreConfiguration(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun setSystemConfiguration(catalogHardwareManufacturerId: String, catalogStoreContentModifierId: String, systemConfigurationExpiration: windows.foundation.DateTime, catalogHardwareDescriptor: String): Unit = memScoped {
            val h0 = hstringOf(catalogHardwareManufacturerId)
            val h1 = hstringOf(catalogStoreContentModifierId)
            val s2 = allocArray<LongVar>(1)
            systemConfigurationExpiration.write(s2)
            val h3 = hstringOf(catalogHardwareDescriptor)
            checkHresult(abiIStoreConfigurationStatics_6(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x728f7fc0u, 0x8628u, 0x42ecu, 0x84a207780eb44d8buL)), h0, h1, byValue(s2, 8L), h3))
            Unit
        }
    
        fun setMobileOperatorConfiguration(mobileOperatorId: String, appDownloadLimitInMegabytes: UInt, updateDownloadLimitInMegabytes: UInt): Unit = memScoped {
            val h0 = hstringOf(mobileOperatorId)
            checkHresult(abiIStoreConfigurationStatics_7(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x728f7fc0u, 0x8628u, 0x42ecu, 0x84a207780eb44d8buL)), h0, appDownloadLimitInMegabytes, updateDownloadLimitInMegabytes))
            Unit
        }
    
        fun setStoreWebAccountId(webAccountId: String): Unit = memScoped {
            val h0 = hstringOf(webAccountId)
            checkHresult(abiIStoreConfigurationStatics_8(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x728f7fc0u, 0x8628u, 0x42ecu, 0x84a207780eb44d8buL)), h0))
            Unit
        }
    
        fun isStoreWebAccountId(webAccountId: String): Boolean = memScoped {
            val h0 = hstringOf(webAccountId)
            val out = alloc<UByteVar>()
            checkHresult(abiIStoreConfigurationStatics_9(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x728f7fc0u, 0x8628u, 0x42ecu, 0x84a207780eb44d8buL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        val hardwareManufacturerInfo: windows.applicationmodel.store.preview.StoreHardwareManufacturerInfo? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreConfigurationStatics_10(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x728f7fc0u, 0x8628u, 0x42ecu, 0x84a207780eb44d8buL)), out.ptr))
            out.value?.let { windows.applicationmodel.store.preview.StoreHardwareManufacturerInfo(it) }
        }
    
        suspend fun filterUnsupportedSystemFeaturesAsync(systemFeatures: Inspectable?): windows.applicationmodel.store.preview.IVectorView_StoreSystemFeature? {
            val operation = memScoped {
                val q0 = systemFeatures?.let { query(it.ptr, guidOf(0x98a8577au, 0xb128u, 0x5400u, 0x8d3d58654eaaf957uL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStoreConfigurationStatics_11(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x728f7fc0u, 0x8628u, 0x42ecu, 0x84a207780eb44d8buL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x7e7946efu, 0xf8f0u, 0x53fdu, 0x96137261cb35daf4uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.preview.IVectorView_StoreSystemFeature(it) }
                }
            }
        }
    
        fun hasStoreWebAccount(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIStoreConfigurationStatics3_6(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x6d45f57cu, 0xf144u, 0x4cb5u, 0x9d3f4eb05e30b6d3uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun hasStoreWebAccountForUser(user: windows.system.User?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIStoreConfigurationStatics3_7(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x6d45f57cu, 0xf144u, 0x4cb5u, 0x9d3f4eb05e30b6d3uL)), user?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        suspend fun getStoreLogDataAsync(options: UInt): windows.storage.streams.IRandomAccessStreamReference? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStoreConfigurationStatics3_8(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x6d45f57cu, 0xf144u, 0x4cb5u, 0x9d3f4eb05e30b6d3uL)), options, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x60847289u, 0xea0bu, 0x5df6u, 0x89dff2c62cba9693uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.storage.streams.IRandomAccessStreamReference(it) }
                }
            }
        }
    
        fun setStoreWebAccountIdForUser(user: windows.system.User?, webAccountId: String): Unit = memScoped {
            val h1 = hstringOf(webAccountId)
            checkHresult(abiIStoreConfigurationStatics3_9(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x6d45f57cu, 0xf144u, 0x4cb5u, 0x9d3f4eb05e30b6d3uL)), user?.ptr, h1))
            Unit
        }
    
        fun isStoreWebAccountIdForUser(user: windows.system.User?, webAccountId: String): Boolean = memScoped {
            val h1 = hstringOf(webAccountId)
            val out = alloc<UByteVar>()
            checkHresult(abiIStoreConfigurationStatics3_10(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x6d45f57cu, 0xf144u, 0x4cb5u, 0x9d3f4eb05e30b6d3uL)), user?.ptr, h1, out.ptr))
            out.value.toInt() != 0
        }
    
        fun getPurchasePromptingPolicyForUser(user: windows.system.User?): windows.applicationmodel.store.preview.IReference_UInt32? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreConfigurationStatics3_11(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x6d45f57cu, 0xf144u, 0x4cb5u, 0x9d3f4eb05e30b6d3uL)), user?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.store.preview.IReference_UInt32(it) }
        }
    
        fun setPurchasePromptingPolicyForUser(user: windows.system.User?, value0: Inspectable?): Unit = memScoped {
            val q1 = value0?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
            checkHresult(abiIStoreConfigurationStatics3_12(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x6d45f57cu, 0xf144u, 0x4cb5u, 0x9d3f4eb05e30b6d3uL)), user?.ptr, q1))
            Unit
        }
    
        var purchasePromptingPolicy: windows.applicationmodel.store.preview.IReference_UInt32?
            get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreConfigurationStatics2_6(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x657c4595u, 0xc8b7u, 0x4fe9u, 0x9f4c4d71027d347euL)), out.ptr))
            out.value?.let { windows.applicationmodel.store.preview.IReference_UInt32(it) }
        }
            set(value) = memScoped {
                val q0 = value?.let { query(it.ptr, guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)) }
                checkHresult(abiIStoreConfigurationStatics2_7(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x657c4595u, 0xc8b7u, 0x4fe9u, 0x9f4c4d71027d347euL)), q0))
            }
    
        fun getStoreWebAccountId(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreConfigurationStatics4_6(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x20ff56d2u, 0x4ee3u, 0x4cf0u, 0x9b12552c03310f75uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getStoreWebAccountIdForUser(user: windows.system.User?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreConfigurationStatics4_7(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x20ff56d2u, 0x4ee3u, 0x4cf0u, 0x9b12552c03310f75uL)), user?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun setEnterpriseStoreWebAccountId(webAccountId: String): Unit = memScoped {
            val h0 = hstringOf(webAccountId)
            checkHresult(abiIStoreConfigurationStatics4_8(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x20ff56d2u, 0x4ee3u, 0x4cf0u, 0x9b12552c03310f75uL)), h0))
            Unit
        }
    
        fun setEnterpriseStoreWebAccountIdForUser(user: windows.system.User?, webAccountId: String): Unit = memScoped {
            val h1 = hstringOf(webAccountId)
            checkHresult(abiIStoreConfigurationStatics4_9(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x20ff56d2u, 0x4ee3u, 0x4cf0u, 0x9b12552c03310f75uL)), user?.ptr, h1))
            Unit
        }
    
        fun getEnterpriseStoreWebAccountId(): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreConfigurationStatics4_10(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x20ff56d2u, 0x4ee3u, 0x4cf0u, 0x9b12552c03310f75uL)), out.ptr))
            takeHstring(out.value)
        }
    
        fun getEnterpriseStoreWebAccountIdForUser(user: windows.system.User?): String = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIStoreConfigurationStatics4_11(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x20ff56d2u, 0x4ee3u, 0x4cf0u, 0x9b12552c03310f75uL)), user?.ptr, out.ptr))
            takeHstring(out.value)
        }
    
        fun shouldRestrictToEnterpriseStoreOnly(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIStoreConfigurationStatics4_12(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x20ff56d2u, 0x4ee3u, 0x4cf0u, 0x9b12552c03310f75uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun shouldRestrictToEnterpriseStoreOnlyForUser(user: windows.system.User?): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIStoreConfigurationStatics4_13(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0x20ff56d2u, 0x4ee3u, 0x4cf0u, 0x9b12552c03310f75uL)), user?.ptr, out.ptr))
            out.value.toInt() != 0
        }
    
        fun isPinToDesktopSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIStoreConfigurationStatics5_6(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0xf7613191u, 0x8fa9u, 0x49dbu, 0x822b0160e7e4e5c5uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun isPinToTaskbarSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIStoreConfigurationStatics5_7(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0xf7613191u, 0x8fa9u, 0x49dbu, 0x822b0160e7e4e5c5uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun isPinToStartSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIStoreConfigurationStatics5_8(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0xf7613191u, 0x8fa9u, 0x49dbu, 0x822b0160e7e4e5c5uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun pinToDesktop(appPackageFamilyName: String): Unit = memScoped {
            val h0 = hstringOf(appPackageFamilyName)
            checkHresult(abiIStoreConfigurationStatics5_9(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0xf7613191u, 0x8fa9u, 0x49dbu, 0x822b0160e7e4e5c5uL)), h0))
            Unit
        }
    
        fun pinToDesktopForUser(user: windows.system.User?, appPackageFamilyName: String): Unit = memScoped {
            val h1 = hstringOf(appPackageFamilyName)
            checkHresult(abiIStoreConfigurationStatics5_10(factory("Windows.ApplicationModel.Store.Preview.StoreConfiguration", guidOf(0xf7613191u, 0x8fa9u, 0x49dbu, 0x822b0160e7e4e5c5uL)), user?.ptr, h1))
            Unit
        }
    
    }
}

private fun abiIStoreHardwareManufacturerInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreHardwareManufacturerInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreHardwareManufacturerInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStoreHardwareManufacturerInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StoreHardwareManufacturerInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val hardwareManufacturerId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreHardwareManufacturerInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val storeContentModifierId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreHardwareManufacturerInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val modelName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreHardwareManufacturerInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val manufacturerName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStoreHardwareManufacturerInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf292dc08u, 0xc654u, 0x43acu, 0xa21f34801c9d3388uL)
    }
}

object StoreLogOptions {
    const val None: Int = 0
    const val TryElevate: Int = 1
}

val IID_IAsyncOperation_StorePreviewPurchaseResults: CValue<GUID> get() = guidOf(0x9aa2af80u, 0xdcbu, 0x5ec1u, 0x84350b687ed374a5uL)

private fun abiIStorePreview_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

val IID_IAsyncOperation_IVectorView_StorePreviewProductInfo: CValue<GUID> get() = guidOf(0x49c36a66u, 0x3908u, 0x51b3u, 0x8402eb8e94c68864uL)

private fun abiIStorePreview_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_StorePreviewProductInfo(ptr: COpaquePointer) : ComVector<windows.applicationmodel.store.preview.StorePreviewProductInfo?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.store.preview.StorePreviewProductInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3841(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.store.preview.StorePreviewProductInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3842(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfcc6add5u, 0xdc28u, 0x500fu, 0x8e24b22d1ab56aaduL)
    }
}

class StorePreview(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestProductPurchaseByProductIdAndSkuIdAsync(productId: String, skuId: String): windows.applicationmodel.store.preview.StorePreviewPurchaseResults? {
            val operation = memScoped {
                val h0 = hstringOf(productId)
                val h1 = hstringOf(skuId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorePreview_6(factory("Windows.ApplicationModel.Store.Preview.StorePreview", guidOf(0x8a157241u, 0x840eu, 0x49a9u, 0xbc015d5b01fbc8e9uL)), h0, h1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xb1ea16e7u, 0x8268u, 0x51ffu, 0x8129dcefd493f35fuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.preview.StorePreviewPurchaseResults(it) }
                }
            }
        }
    
        suspend fun loadAddOnProductInfosAsync(): windows.applicationmodel.store.preview.IVectorView_StorePreviewProductInfo? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIStorePreview_7(factory("Windows.ApplicationModel.Store.Preview.StorePreview", guidOf(0x8a157241u, 0x840eu, 0x49a9u, 0xbc015d5b01fbc8e9uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x167564b0u, 0xc6f5u, 0x5143u, 0xb66fa6f9ca69e7a2uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.applicationmodel.store.preview.IVectorView_StorePreviewProductInfo(it) }
                }
            }
        }
    
    }
}

private fun abiIStorePreviewProductInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewProductInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewProductInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewProductInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_StorePreviewSkuInfo: CValue<GUID> get() = guidOf(0x47418723u, 0xa671u, 0x5fdcu, 0x864768f7d8c31416uL)

class IVectorView_StorePreviewSkuInfo(ptr: COpaquePointer) : ComVector<windows.applicationmodel.store.preview.StorePreviewSkuInfo?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.store.preview.StorePreviewSkuInfo? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3841(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.store.preview.StorePreviewSkuInfo(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3842(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x47418723u, 0xa671u, 0x5fdcu, 0x864768f7d8c31416uL)
    }
}

private fun abiIStorePreviewProductInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorePreviewProductInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val productId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewProductInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val productType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewProductInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewProductInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewProductInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val skuInfoList: windows.applicationmodel.store.preview.IVectorView_StorePreviewSkuInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewProductInfo_10(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.store.preview.IVectorView_StorePreviewSkuInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1937dbb3u, 0x6c01u, 0x4c9du, 0x85cd5babaac2b351uL)
    }
}

object StorePreviewProductPurchaseStatus {
    const val Succeeded: Int = 0
    const val AlreadyPurchased: Int = 1
    const val NotFulfilled: Int = 2
    const val NotPurchased: Int = 3
}

private fun abiIStorePreviewPurchaseResults_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorePreviewPurchaseResults(ptr: COpaquePointer) : Inspectable(ptr) {
    val productPurchaseStatus: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIStorePreviewPurchaseResults_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0daaed1u, 0xd6c5u, 0x4e53u, 0xa043fba0d8e61231uL)
    }
}

private fun abiIStorePreviewSkuInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewSkuInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewSkuInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewSkuInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewSkuInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewSkuInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewSkuInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewSkuInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIStorePreviewSkuInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class StorePreviewSkuInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val productId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewSkuInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val skuId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewSkuInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val skuType: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewSkuInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewSkuInfo_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val description: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewSkuInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }
    val customDeveloperData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewSkuInfo_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val currencyCode: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewSkuInfo_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val formattedListPrice: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewSkuInfo_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val extendedData: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIStorePreviewSkuInfo_14(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x81fd76e2u, 0xb26u, 0x48d9u, 0x98ce27461c669d6cuL)
    }
}

object StoreSystemFeature {
    const val ArchitectureX86: Int = 0
    const val ArchitectureX64: Int = 1
    const val ArchitectureArm: Int = 2
    const val DirectX9: Int = 3
    const val DirectX10: Int = 4
    const val DirectX11: Int = 5
    const val D3D12HardwareFL11: Int = 6
    const val D3D12HardwareFL12: Int = 7
    const val Memory300MB: Int = 8
    const val Memory750MB: Int = 9
    const val Memory1GB: Int = 10
    const val Memory2GB: Int = 11
    const val CameraFront: Int = 12
    const val CameraRear: Int = 13
    const val Gyroscope: Int = 14
    const val Hover: Int = 15
    const val Magnetometer: Int = 16
    const val Nfc: Int = 17
    const val Resolution720P: Int = 18
    const val ResolutionWvga: Int = 19
    const val ResolutionWvgaOr720P: Int = 20
    const val ResolutionWxga: Int = 21
    const val ResolutionWvgaOrWxga: Int = 22
    const val ResolutionWxgaOr720P: Int = 23
    const val Memory4GB: Int = 24
    const val Memory6GB: Int = 25
    const val Memory8GB: Int = 26
    const val Memory12GB: Int = 27
    const val Memory16GB: Int = 28
    const val Memory20GB: Int = 29
    const val VideoMemory2GB: Int = 30
    const val VideoMemory4GB: Int = 31
    const val VideoMemory6GB: Int = 32
    const val VideoMemory1GB: Int = 33
    const val ArchitectureArm64: Int = 34
}

val IID_IAsyncOperation_WebTokenRequestResult: CValue<GUID> get() = guidOf(0xa815852u, 0x7c44u, 0x5674u, 0xb3d2fa2e4c1e46c9uL)

private fun abiIWebAuthenticationCoreManagerHelper_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIWebAuthenticationCoreManagerHelper_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class WebAuthenticationCoreManagerHelper(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestTokenWithUIElementHostingAsync(request: windows.security.authentication.web.core.WebTokenRequest?, uiElement: windows.ui.xaml.UIElement?): windows.security.authentication.web.core.WebTokenRequestResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerHelper_6(factory("Windows.ApplicationModel.Store.Preview.WebAuthenticationCoreManagerHelper", guidOf(0x6a50525u, 0xe715u, 0x4123u, 0x92769d6f865ba55fuL)), request?.ptr, uiElement?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdeb54b22u, 0x70f2u, 0x55abu, 0x97c06cbdc5ddb6f0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.core.WebTokenRequestResult(it) }
                }
            }
        }
    
        suspend fun requestTokenWithUIElementHostingAsync(request: windows.security.authentication.web.core.WebTokenRequest?, webAccount: windows.security.credentials.WebAccount?, uiElement: windows.ui.xaml.UIElement?): windows.security.authentication.web.core.WebTokenRequestResult? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIWebAuthenticationCoreManagerHelper_7(factory("Windows.ApplicationModel.Store.Preview.WebAuthenticationCoreManagerHelper", guidOf(0x6a50525u, 0xe715u, 0x4123u, 0x92769d6f865ba55fuL)), request?.ptr, webAccount?.ptr, uiElement?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xdeb54b22u, 0x70f2u, 0x55abu, 0x97c06cbdc5ddb6f0uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.security.authentication.web.core.WebTokenRequestResult(it) }
                }
            }
        }
    
    }
}

