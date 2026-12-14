@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.profile

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAnalyticsInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnalyticsInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_20065(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_20066(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_20067(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20065(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20066(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20067(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_20068(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.system.profile.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20068(ptr, out.ptr))
        out.value?.let { windows.system.profile.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_IMapView_String_String: CValue<GUID> get() = guidOf(0x817944b6u, 0xf046u, 0x5391u, 0xbb0b4cc34d8040f3uL)

private fun abiIAnalyticsInfoStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_6_20070(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_20071(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_20072(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_20070(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_20071(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_20072(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

class AnalyticsInfo(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val versionInfo: windows.system.profile.AnalyticsVersionInfo? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAnalyticsInfoStatics_6(factory("Windows.System.Profile.AnalyticsInfo", guidOf(0x1d5ee066u, 0x188du, 0x5ba9u, 0x4387acaeb0e7e305uL)), out.ptr))
            out.value?.let { windows.system.profile.AnalyticsVersionInfo(it) }
        }
    
        val deviceForm: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAnalyticsInfoStatics_7(factory("Windows.System.Profile.AnalyticsInfo", guidOf(0x1d5ee066u, 0x188du, 0x5ba9u, 0x4387acaeb0e7e305uL)), out.ptr))
            takeHstring(out.value)
        }
    
        suspend fun getSystemPropertiesAsync(attributeNames: Inspectable?): windows.system.profile.IMapView_String_String? {
            val operation = memScoped {
                val q0 = attributeNames?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIAnalyticsInfoStatics2_6(factory("Windows.System.Profile.AnalyticsInfo", guidOf(0x101704eau, 0xa7f9u, 0x46d2u, 0xab94016865afdb25uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x75e3182cu, 0xe6e1u, 0x589cu, 0xab73e8644bc285bfuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.system.profile.IMapView_String_String(it) }
                }
            }
        }
    
    }
}

private fun abiIAnalyticsVersionInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnalyticsVersionInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAnalyticsVersionInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AnalyticsVersionInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val deviceFamily: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAnalyticsVersionInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deviceFamilyVersion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAnalyticsVersionInfo_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val productName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAnalyticsVersionInfo2_6(query(this@AnalyticsVersionInfo.ptr, guidOf(0x76e915b1u, 0xff36u, 0x407cu, 0x9f57160d3e540747uL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x926130b8u, 0x9955u, 0x4c74u, 0xbdc17cd0decf9b03uL)
    }
}

val IID_IVectorView_UnsupportedAppRequirement: CValue<GUID> get() = guidOf(0x5b638c58u, 0x9d04u, 0x5d1au, 0x92fb860852c3e4d0uL)

private fun abiIVectorView_1_6_20076(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_20077(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UnsupportedAppRequirement(ptr: COpaquePointer) : ComVector<windows.system.profile.UnsupportedAppRequirement?>(ptr) {
    override operator fun get(index: UInt): windows.system.profile.UnsupportedAppRequirement? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20076(ptr, index, out.ptr))
        out.value?.let { windows.system.profile.UnsupportedAppRequirement(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20077(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5b638c58u, 0x9d04u, 0x5d1au, 0x92fb860852c3e4d0uL)
    }
}

private fun abiIAppApplicabilityStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AppApplicability(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getUnsupportedAppRequirements(capabilities: Inspectable?): windows.system.profile.IVectorView_UnsupportedAppRequirement? = memScoped {
            val q0 = capabilities?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppApplicabilityStatics_6(factory("Windows.System.Profile.AppApplicability", guidOf(0x1664a082u, 0xf38u, 0x5c99u, 0x83e448995970861cuL)), q0, out.ptr))
            out.value?.let { windows.system.profile.IVectorView_UnsupportedAppRequirement(it) }
        }
    
    }
}

private fun abiIEducationSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class EducationSettings(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val isEducationEnvironment: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIEducationSettingsStatics_6(factory("Windows.System.Profile.EducationSettings", guidOf(0xfc53f0efu, 0x4d3eu, 0x4e13u, 0x9b23505f4d091e92uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIHardwareIdentificationStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class HardwareIdentification(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getPackageSpecificToken(nonce: Inspectable?): windows.system.profile.HardwareToken? = memScoped {
            val q0 = nonce?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIHardwareIdentificationStatics_6(factory("Windows.System.Profile.HardwareIdentification", guidOf(0x971260e0u, 0xf170u, 0x4a42u, 0xbd55a900b212dae2uL)), q0, out.ptr))
            out.value?.let { windows.system.profile.HardwareToken(it) }
        }
    
    }
}

private fun abiIHardwareToken_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHardwareToken_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIHardwareToken_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class HardwareToken(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHardwareToken_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val signature: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHardwareToken_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val certificate: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIHardwareToken_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x28f6d4c0u, 0xfb12u, 0x40a4u, 0x81677f4e03d2724cuL)
    }
}

private fun abiIKnownRetailInfoPropertiesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownRetailInfoPropertiesStatics_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownRetailInfoProperties(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val retailAccessCode: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_6(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val manufacturerName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_7(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val modelName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_8(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val displayModelName: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_9(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val price: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_10(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val isFeatured: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_11(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val formFactor: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_12(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val screenSize: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_13(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val weight: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_14(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val displayDescription: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_15(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val batteryLifeDescription: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_16(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val processorDescription: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_17(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val memory: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_18(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val storageDescription: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_19(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val graphicsDescription: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_20(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val frontCameraDescription: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_21(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val rearCameraDescription: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_22(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hasNfc: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_23(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hasSdSlot: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_24(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val hasOpticalDrive: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_25(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val isOfficeInstalled: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_26(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val windowsEdition: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownRetailInfoPropertiesStatics_27(factory("Windows.System.Profile.KnownRetailInfoProperties", guidOf(0x99571178u, 0x500fu, 0x487eu, 0x8e7529e551728712uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIPlatformAutomaticAppSignInManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PlatformAutomaticAppSignInManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val policy: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIPlatformAutomaticAppSignInManagerStatics_6(factory("Windows.System.Profile.PlatformAutomaticAppSignInManager", guidOf(0x1ac9afceu, 0x8dd5u, 0x5c2du, 0xb420767d1f3b7d03uL)), out.ptr))
            out.value
        }
    
    }
}

object PlatformAutomaticAppSignInPolicy {
    const val Unknown: Int = 0
    const val PermissionRequired: Int = 1
    const val AlwaysAllowed: Int = 2
}

object PlatformDataCollectionLevel {
    const val Security: Int = 0
    const val Basic: Int = 1
    const val Enhanced: Int = 2
    const val Full: Int = 3
}

private fun abiIPlatformDiagnosticsAndUsageDataSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPlatformDiagnosticsAndUsageDataSettingsStatics_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class PlatformDiagnosticsAndUsageDataSettings(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val collectionLevel: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIPlatformDiagnosticsAndUsageDataSettingsStatics_6(factory("Windows.System.Profile.PlatformDiagnosticsAndUsageDataSettings", guidOf(0xb6e24c1bu, 0x7b1cu, 0x4b32u, 0x8c62a66597ce723auL)), out.ptr))
            out.value
        }
    
        fun onCollectionLevelChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Profile.PlatformDiagnosticsAndUsageDataSettings", guidOf(0xb6e24c1bu, 0x7b1cu, 0x4b32u, 0x8c62a66597ce723auL)), 7, 8, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        fun canCollectDiagnostics(level: Int): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIPlatformDiagnosticsAndUsageDataSettingsStatics_9(factory("Windows.System.Profile.PlatformDiagnosticsAndUsageDataSettings", guidOf(0xb6e24c1bu, 0x7b1cu, 0x4b32u, 0x8c62a66597ce723auL)), level, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIRetailInfoStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRetailInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_20070(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_20071(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_20072(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIRetailInfoStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RetailInfo(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val isDemoModeEnabledEx: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIRetailInfoStatics2_6(factory("Windows.System.Profile.RetailInfo", guidOf(0xa3b5d762u, 0x9e04u, 0x4f4cu, 0xb8e27a3c5d6e8f01uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val isDemoModeEnabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIRetailInfoStatics_6(factory("Windows.System.Profile.RetailInfo", guidOf(0x712c6b8u, 0x8b92u, 0x4f2au, 0x8499031f1798d6efuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val properties: windows.system.profile.IMapView_String_Object? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRetailInfoStatics_7(factory("Windows.System.Profile.RetailInfo", guidOf(0x712c6b8u, 0x8b92u, 0x4f2au, 0x8499031f1798d6efuL)), out.ptr))
            out.value?.let { windows.system.profile.IMapView_String_Object(it) }
        }
    
    }
}

private fun abiISharedModeSettingsStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISharedModeSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SharedModeSettings(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val shouldAvoidLocalStorage: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISharedModeSettingsStatics2_6(factory("Windows.System.Profile.SharedModeSettings", guidOf(0x608988a4u, 0xccf1u, 0x4ee8u, 0xa5e2fd6a1d0cfac8uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val isEnabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISharedModeSettingsStatics_6(factory("Windows.System.Profile.SharedModeSettings", guidOf(0x893df40eu, 0xcad6u, 0x4d50u, 0x8c496fcfc03edb29uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiISmartAppControlPolicyStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SmartAppControlPolicy(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val isEnabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiISmartAppControlPolicyStatics_6(factory("Windows.System.Profile.SmartAppControlPolicy", guidOf(0x5ff8c75bu, 0x73eu, 0x5015u, 0x8d985ff224180a0buL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun onChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Profile.SmartAppControlPolicy", guidOf(0x5ff8c75bu, 0x73eu, 0x5015u, 0x8d985ff224180a0buL)), 7, 8, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

private fun abiISystemIdentificationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemIdentificationStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SystemIdentification(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getSystemIdForPublisher(): windows.system.profile.SystemIdentificationInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemIdentificationStatics_6(factory("Windows.System.Profile.SystemIdentification", guidOf(0x5581f42au, 0xd3dfu, 0x4d93u, 0xa37dc41a616c6d01uL)), out.ptr))
            out.value?.let { windows.system.profile.SystemIdentificationInfo(it) }
        }
    
        fun getSystemIdForUser(user: windows.system.User?): windows.system.profile.SystemIdentificationInfo? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISystemIdentificationStatics_7(factory("Windows.System.Profile.SystemIdentification", guidOf(0x5581f42au, 0xd3dfu, 0x4d93u, 0xa37dc41a616c6d01uL)), user?.ptr, out.ptr))
            out.value?.let { windows.system.profile.SystemIdentificationInfo(it) }
        }
    
    }
}

private fun abiISystemIdentificationInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISystemIdentificationInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemIdentificationInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISystemIdentificationInfo_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }
    val source: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISystemIdentificationInfo_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc659e7du, 0xc3c2u, 0x4d33u, 0xa2df21bc41916eb3uL)
    }
}

object SystemIdentificationSource {
    const val None: Int = 0
    const val Tpm: Int = 1
    const val Uefi: Int = 2
    const val Registry: Int = 3
}

object SystemOutOfBoxExperienceState {
    const val NotStarted: Int = 0
    const val InProgress: Int = 1
    const val Completed: Int = 2
}

private fun abiISystemSetupInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SystemSetupInfo(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val outOfBoxExperienceState: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiISystemSetupInfoStatics_6(factory("Windows.System.Profile.SystemSetupInfo", guidOf(0xb8366a4bu, 0xfb6au, 0x4571u, 0xbe0a9a0f67954123uL)), out.ptr))
            out.value
        }
    
        fun onOutOfBoxExperienceStateChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Profile.SystemSetupInfo", guidOf(0xb8366a4bu, 0xfb6au, 0x4571u, 0xbe0a9a0f67954123uL)), 7, 8, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

private fun abiIUnsupportedAppRequirement_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUnsupportedAppRequirement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UnsupportedAppRequirement(ptr: COpaquePointer) : Inspectable(ptr) {
    val requirement: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUnsupportedAppRequirement_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val reasons: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUnsupportedAppRequirement_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6182445cu, 0x894bu, 0x5cbcu, 0x8976a98e0a9b998duL)
    }
}

object UnsupportedAppRequirementReasons {
    const val Unknown: Int = 0
    const val DeniedBySystem: Int = 1
}

private fun abiIWindowsIntegrityPolicyStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsIntegrityPolicyStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsIntegrityPolicyStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIWindowsIntegrityPolicyStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class WindowsIntegrityPolicy(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val isEnabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIWindowsIntegrityPolicyStatics_6(factory("Windows.System.Profile.WindowsIntegrityPolicy", guidOf(0x7d1d81dbu, 0x8d63u, 0x4789u, 0x9ea5ddcf65a94f3cuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val isEnabledForTrial: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIWindowsIntegrityPolicyStatics_7(factory("Windows.System.Profile.WindowsIntegrityPolicy", guidOf(0x7d1d81dbu, 0x8d63u, 0x4789u, 0x9ea5ddcf65a94f3cuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val canDisable: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIWindowsIntegrityPolicyStatics_8(factory("Windows.System.Profile.WindowsIntegrityPolicy", guidOf(0x7d1d81dbu, 0x8d63u, 0x4789u, 0x9ea5ddcf65a94f3cuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val isDisableSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIWindowsIntegrityPolicyStatics_9(factory("Windows.System.Profile.WindowsIntegrityPolicy", guidOf(0x7d1d81dbu, 0x8d63u, 0x4789u, 0x9ea5ddcf65a94f3cuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun onPolicyChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.Profile.WindowsIntegrityPolicy", guidOf(0x7d1d81dbu, 0x8d63u, 0x4789u, 0x9ea5ddcf65a94f3cuL)), 10, 11, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

