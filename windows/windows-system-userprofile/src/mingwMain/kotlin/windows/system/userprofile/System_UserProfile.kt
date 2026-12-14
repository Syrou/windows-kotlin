@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.system.userprofile

import kotlinx.cinterop.*
import windows.runtime.*

object AccountPictureKind {
    const val SmallImage: Int = 0
    const val LargeImage: Int = 1
    const val Video: Int = 2
}

private fun abiIAdvertisingManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAdvertisingManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdvertisingManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getForUser(user: windows.system.User?): windows.system.userprofile.AdvertisingManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAdvertisingManagerStatics2_6(factory("Windows.System.UserProfile.AdvertisingManager", guidOf(0xdd0947afu, 0x1a6du, 0x46b0u, 0x95bcf3f9d6beb9fbuL)), user?.ptr, out.ptr))
            out.value?.let { windows.system.userprofile.AdvertisingManagerForUser(it) }
        }
    
        val advertisingId: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAdvertisingManagerStatics_6(factory("Windows.System.UserProfile.AdvertisingManager", guidOf(0xadd3468cu, 0xa273u, 0x48cbu, 0xb3463544522d5581uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIAdvertisingManagerForUser_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdvertisingManagerForUser_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdvertisingManagerForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    val advertisingId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvertisingManagerForUser_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdvertisingManagerForUser_7(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x928bf3d0u, 0xcf7cu, 0x4ab0u, 0xa7dc6dc5bcd44252uL)
    }
}

private fun abiIAssignedAccessSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAssignedAccessSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAssignedAccessSettings_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAssignedAccessSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAssignedAccessSettingsStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class AssignedAccessSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val isEnabled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAssignedAccessSettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val isSingleAppKioskMode: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAssignedAccessSettings_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAssignedAccessSettings_8(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1bc57f1cu, 0xe971u, 0x5757u, 0xb8e0512f8b8c46d2uL)
        fun getDefault(): windows.system.userprofile.AssignedAccessSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAssignedAccessSettingsStatics_6(factory("Windows.System.UserProfile.AssignedAccessSettings", guidOf(0x34a81d0du, 0x8a29u, 0x5ef3u, 0xa7be618e6ac3bd01uL)), out.ptr))
            out.value?.let { windows.system.userprofile.AssignedAccessSettings(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.system.userprofile.AssignedAccessSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAssignedAccessSettingsStatics_7(factory("Windows.System.UserProfile.AssignedAccessSettings", guidOf(0x34a81d0du, 0x8a29u, 0x5ef3u, 0xa7be618e6ac3bd01uL)), user?.ptr, out.ptr))
            out.value?.let { windows.system.userprofile.AssignedAccessSettings(it) }
        }
    
    }
}

private fun abiIDiagnosticsSettings_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiagnosticsSettings_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiagnosticsSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDiagnosticsSettingsStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class DiagnosticsSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    val canUseDiagnosticsToTailorExperiences: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIDiagnosticsSettings_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIDiagnosticsSettings_7(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5e9eccdu, 0x2711u, 0x44e0u, 0x973c491d78048d24uL)
        fun getDefault(): windows.system.userprofile.DiagnosticsSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDiagnosticsSettingsStatics_6(factory("Windows.System.UserProfile.DiagnosticsSettings", guidOf(0x72d2e80fu, 0x5390u, 0x4793u, 0x990b3ccc7d6ac9c8uL)), out.ptr))
            out.value?.let { windows.system.userprofile.DiagnosticsSettings(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.system.userprofile.DiagnosticsSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIDiagnosticsSettingsStatics_7(factory("Windows.System.UserProfile.DiagnosticsSettings", guidOf(0x72d2e80fu, 0x5390u, 0x4793u, 0x990b3ccc7d6ac9c8uL)), user?.ptr, out.ptr))
            out.value?.let { windows.system.userprofile.DiagnosticsSettings(it) }
        }
    
    }
}

private fun abiIMapView_2_6_20374(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_20375(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_20376(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterator_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)

val IID_IKeyValuePair_String_Object: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)

private fun abiIKeyValuePair_2_6_20377(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_20378(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_20377(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_20378(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9335560u, 0x6c6bu, 0x5a26u, 0x934897b781132b20uL)
    }
}

private fun abiIIterator_1_6_20379(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_20380(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_20381(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_Object(ptr: COpaquePointer) : ComIterator<windows.system.userprofile.IKeyValuePair_String_Object?>(ptr) {
    override val current: windows.system.userprofile.IKeyValuePair_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20379(ptr, out.ptr))
        out.value?.let { windows.system.userprofile.IKeyValuePair_String_Object(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20380(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20381(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5db5fa32u, 0x707cu, 0x5849u, 0xa06b91c8eb9d10e8uL)
    }
}

private fun abiIIterable_1_6_20382(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFirstSignInSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FirstSignInSettings(ptr: COpaquePointer) : ComIterable<windows.system.userprofile.IKeyValuePair_String_Object?>(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_20374(query(this@FirstSignInSettings.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_20375(query(this@FirstSignInSettings.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_20376(query(this@FirstSignInSettings.ptr, guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)), h0, out.ptr))
        out.value.toInt() != 0
    }
    override fun first(): windows.system.userprofile.IIterator_IKeyValuePair_String_Object? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20382(query(this@FirstSignInSettings.ptr, guidOf(0xfe2f3d47u, 0x5d47u, 0x5499u, 0x8374430c7cda0204uL)), out.ptr))
        out.value?.let { windows.system.userprofile.IIterator_IKeyValuePair_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3e945153u, 0x3a5eu, 0x452eu, 0xa601f5baad2a4870uL)
        fun getDefault(): windows.system.userprofile.FirstSignInSettings? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIFirstSignInSettingsStatics_6(factory("Windows.System.UserProfile.FirstSignInSettings", guidOf(0x1ce18f0fu, 0x1c41u, 0x4ea0u, 0xb7a26f0c1c7e8438uL)), out.ptr))
            out.value?.let { windows.system.userprofile.FirstSignInSettings(it) }
        }
    
    }
}

private fun abiIGlobalizationPreferencesStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_20385(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_20386(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_20385(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_20386(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIGlobalizationPreferencesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_20379(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_20380(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_20381(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.system.userprofile.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_20382(ptr, out.ptr))
        out.value?.let { windows.system.userprofile.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIGlobalizationPreferencesStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class GlobalizationPreferences(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getForUser(user: windows.system.User?): windows.system.userprofile.GlobalizationPreferencesForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalizationPreferencesStatics3_6(factory("Windows.System.UserProfile.GlobalizationPreferences", guidOf(0x1e059733u, 0x35f5u, 0x40d8u, 0xb9e8aef3ef856fceuL)), user?.ptr, out.ptr))
            out.value?.let { windows.system.userprofile.GlobalizationPreferencesForUser(it) }
        }
    
        val calendars: windows.system.userprofile.IVectorView_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalizationPreferencesStatics_6(factory("Windows.System.UserProfile.GlobalizationPreferences", guidOf(0x1bf4326u, 0xed37u, 0x4e96u, 0xb0e9c1340d1ea158uL)), out.ptr))
            out.value?.let { windows.system.userprofile.IVectorView_String(it) }
        }
    
        val clocks: windows.system.userprofile.IVectorView_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalizationPreferencesStatics_7(factory("Windows.System.UserProfile.GlobalizationPreferences", guidOf(0x1bf4326u, 0xed37u, 0x4e96u, 0xb0e9c1340d1ea158uL)), out.ptr))
            out.value?.let { windows.system.userprofile.IVectorView_String(it) }
        }
    
        val currencies: windows.system.userprofile.IVectorView_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalizationPreferencesStatics_8(factory("Windows.System.UserProfile.GlobalizationPreferences", guidOf(0x1bf4326u, 0xed37u, 0x4e96u, 0xb0e9c1340d1ea158uL)), out.ptr))
            out.value?.let { windows.system.userprofile.IVectorView_String(it) }
        }
    
        val languages: windows.system.userprofile.IVectorView_String? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalizationPreferencesStatics_9(factory("Windows.System.UserProfile.GlobalizationPreferences", guidOf(0x1bf4326u, 0xed37u, 0x4e96u, 0xb0e9c1340d1ea158uL)), out.ptr))
            out.value?.let { windows.system.userprofile.IVectorView_String(it) }
        }
    
        val homeGeographicRegion: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIGlobalizationPreferencesStatics_10(factory("Windows.System.UserProfile.GlobalizationPreferences", guidOf(0x1bf4326u, 0xed37u, 0x4e96u, 0xb0e9c1340d1ea158uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val weekStartsOn: Int get() = memScoped {
            val out = alloc<IntVar>()
            checkHresult(abiIGlobalizationPreferencesStatics_11(factory("Windows.System.UserProfile.GlobalizationPreferences", guidOf(0x1bf4326u, 0xed37u, 0x4e96u, 0xb0e9c1340d1ea158uL)), out.ptr))
            out.value
        }
    
        fun trySetHomeGeographicRegion(region: String): Boolean = memScoped {
            val h0 = hstringOf(region)
            val out = alloc<UByteVar>()
            checkHresult(abiIGlobalizationPreferencesStatics2_6(factory("Windows.System.UserProfile.GlobalizationPreferences", guidOf(0xfcce85f1u, 0x4300u, 0x4cd0u, 0x9cac1a8e7b7e18f4uL)), h0, out.ptr))
            out.value.toInt() != 0
        }
    
        fun trySetLanguages(languageTags: Inspectable?): Boolean = memScoped {
            val q0 = languageTags?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<UByteVar>()
            checkHresult(abiIGlobalizationPreferencesStatics2_7(factory("Windows.System.UserProfile.GlobalizationPreferences", guidOf(0xfcce85f1u, 0x4300u, 0x4cd0u, 0x9cac1a8e7b7e18f4uL)), q0, out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun abiIGlobalizationPreferencesForUser_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesForUser_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesForUser_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesForUser_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesForUser_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesForUser_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIGlobalizationPreferencesForUser_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class GlobalizationPreferencesForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalizationPreferencesForUser_6(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val calendars: windows.system.userprofile.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalizationPreferencesForUser_7(ptr, out.ptr))
        out.value?.let { windows.system.userprofile.IVectorView_String(it) }
    }
    val clocks: windows.system.userprofile.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalizationPreferencesForUser_8(ptr, out.ptr))
        out.value?.let { windows.system.userprofile.IVectorView_String(it) }
    }
    val currencies: windows.system.userprofile.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalizationPreferencesForUser_9(ptr, out.ptr))
        out.value?.let { windows.system.userprofile.IVectorView_String(it) }
    }
    val languages: windows.system.userprofile.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalizationPreferencesForUser_10(ptr, out.ptr))
        out.value?.let { windows.system.userprofile.IVectorView_String(it) }
    }
    val homeGeographicRegion: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIGlobalizationPreferencesForUser_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val weekStartsOn: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIGlobalizationPreferencesForUser_12(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x150f0795u, 0x4f6eu, 0x40bau, 0xa010e27d81bda7f5uL)
    }
}

val IID_IAsyncOperation_SetImageFeedResult: CValue<GUID> get() = guidOf(0x5361bfc9u, 0x740u, 0x544au, 0x97971ffe5e73c54euL)

private fun abiILockScreenImageFeedStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILockScreenImageFeedStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockScreenStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockScreenStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockScreenStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiILockScreenStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class LockScreen(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun requestSetImageFeedAsync(syndicationFeedUri: windows.foundation.Uri?): Int {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILockScreenImageFeedStatics_6(factory("Windows.System.UserProfile.LockScreen", guidOf(0x2c0d73f6u, 0x3a9u, 0x41a6u, 0x9b01495251ff51d5uL)), syndicationFeedUri?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xf214731au, 0x1305u, 0x5b44u, 0x932caf9a1e4d78c9uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        fun tryRemoveImageFeed(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiILockScreenImageFeedStatics_7(factory("Windows.System.UserProfile.LockScreen", guidOf(0x2c0d73f6u, 0x3a9u, 0x41a6u, 0x9b01495251ff51d5uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val originalImageFile: windows.foundation.Uri? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILockScreenStatics_6(factory("Windows.System.UserProfile.LockScreen", guidOf(0x3ee9d3adu, 0xb607u, 0x40aeu, 0xb4267631d9821269uL)), out.ptr))
            out.value?.let { windows.foundation.Uri(it) }
        }
    
        fun getImageStream(): windows.storage.streams.IRandomAccessStream? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILockScreenStatics_7(factory("Windows.System.UserProfile.LockScreen", guidOf(0x3ee9d3adu, 0xb607u, 0x40aeu, 0xb4267631d9821269uL)), out.ptr))
            out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
        }
    
        suspend fun setImageFileAsync(value0: Inspectable?): Unit {
            val operation = memScoped {
                val q0 = value0?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILockScreenStatics_8(factory("Windows.System.UserProfile.LockScreen", guidOf(0x3ee9d3adu, 0xb607u, 0x40aeu, 0xb4267631d9821269uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        suspend fun setImageStreamAsync(value0: Inspectable?): Unit {
            val operation = memScoped {
                val q0 = value0?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiILockScreenStatics_9(factory("Windows.System.UserProfile.LockScreen", guidOf(0x3ee9d3adu, 0xb607u, 0x40aeu, 0xb4267631d9821269uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
    }
}

object SetAccountPictureResult {
    const val Success: Int = 0
    const val ChangeDisabled: Int = 1
    const val LargeOrDynamicError: Int = 2
    const val VideoFrameSizeError: Int = 3
    const val FileSizeError: Int = 4
    const val Failure: Int = 5
}

object SetImageFeedResult {
    const val Success: Int = 0
    const val ChangeDisabled: Int = 1
    const val UserCanceled: Int = 2
}

private fun abiIUserInformationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInformationStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInformationStatics_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IAsyncOperation_SetAccountPictureResult: CValue<GUID> get() = guidOf(0x6809e406u, 0x6d3bu, 0x5164u, 0x8f32b845b0781405uL)

private fun abiIUserInformationStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserInformationStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIUserInformationStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserInformationStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

val IID_IAsyncOperation_String: CValue<GUID> get() = guidOf(0x3e1fe603u, 0xf897u, 0x5263u, 0xb3280806426b8a79uL)

private fun abiIUserInformationStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInformationStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInformationStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInformationStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_Uri: CValue<GUID> get() = guidOf(0x641cb9ddu, 0xa28du, 0x59e2u, 0xb8dba227eda6cf2euL)

private fun abiIUserInformationStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserInformationStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserInformation(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val accountPictureChangeEnabled: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUserInformationStatics_6(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        val nameAccessAllowed: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUserInformationStatics_7(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun getAccountPicture(kind: Int): windows.storage.IStorageFile? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserInformationStatics_8(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), kind, out.ptr))
            out.value?.let { windows.storage.IStorageFile(it) }
        }
    
        suspend fun setAccountPictureAsync(image: Inspectable?): Int {
            val operation = memScoped {
                val q0 = image?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserInformationStatics_9(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x603f3e31u, 0x7a51u, 0x518cu, 0x9280c188ea4213d8uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun setAccountPicturesAsync(smallImage: Inspectable?, largeImage: Inspectable?, video: Inspectable?): Int {
            val operation = memScoped {
                val q0 = smallImage?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q1 = largeImage?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val q2 = video?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserInformationStatics_10(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), q0, q1, q2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x603f3e31u, 0x7a51u, 0x518cu, 0x9280c188ea4213d8uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun setAccountPictureFromStreamAsync(image: Inspectable?): Int {
            val operation = memScoped {
                val q0 = image?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserInformationStatics_11(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), q0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x603f3e31u, 0x7a51u, 0x518cu, 0x9280c188ea4213d8uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        suspend fun setAccountPicturesFromStreamsAsync(smallImage: Inspectable?, largeImage: Inspectable?, video: Inspectable?): Int {
            val operation = memScoped {
                val q0 = smallImage?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val q1 = largeImage?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val q2 = video?.let { query(it.ptr, guidOf(0x905a0fe1u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserInformationStatics_12(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), q0, q1, q2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x603f3e31u, 0x7a51u, 0x518cu, 0x9280c188ea4213d8uL)) { op ->
                memScoped {
                    val out = alloc<IntVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value
                }
            }
        }
    
        fun onAccountPictureChanged(handler: (Inspectable?, Inspectable?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), 13, 14, delegate2(guidOf(0xc50898f6u, 0xc536u, 0x5f47u, 0x85838b2c2438a13buL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { Inspectable(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
        suspend fun getDisplayNameAsync(): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserInformationStatics_15(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), out.ptr))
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
    
        suspend fun getFirstNameAsync(): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserInformationStatics_16(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), out.ptr))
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
    
        suspend fun getLastNameAsync(): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserInformationStatics_17(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), out.ptr))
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
    
        suspend fun getPrincipalNameAsync(): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserInformationStatics_18(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), out.ptr))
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
    
        suspend fun getSessionInitiationProtocolUriAsync(): windows.foundation.Uri? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserInformationStatics_19(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xad46f1ccu, 0x2bb0u, 0x585cu, 0x988503c2780d4d58uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.foundation.Uri(it) }
                }
            }
        }
    
        suspend fun getDomainNameAsync(): String {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUserInformationStatics_20(factory("Windows.System.UserProfile.UserInformation", guidOf(0x77f3a910u, 0x48fau, 0x489cu, 0x934e2ae85ba8f772uL)), out.ptr))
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
    
    }
}

val IID_IAsyncOperation_Boolean: CValue<GUID> get() = guidOf(0xcdb5efb3u, 0x5788u, 0x509du, 0x9be171ccb8a3362auL)

private fun abiIUserProfilePersonalizationSettings_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserProfilePersonalizationSettings_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserProfilePersonalizationSettingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserProfilePersonalizationSettingsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserProfilePersonalizationSettings(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun trySetLockScreenImageAsync(imageFile: windows.storage.StorageFile?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserProfilePersonalizationSettings_6(ptr, imageFile?.ptr, out.ptr))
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
    suspend fun trySetWallpaperImageAsync(imageFile: windows.storage.StorageFile?): Boolean {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserProfilePersonalizationSettings_7(ptr, imageFile?.ptr, out.ptr))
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

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ceddab4u, 0x7998u, 0x46d5u, 0x8dd3184f1c5f9ab9uL)
        val current: windows.system.userprofile.UserProfilePersonalizationSettings? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserProfilePersonalizationSettingsStatics_6(factory("Windows.System.UserProfile.UserProfilePersonalizationSettings", guidOf(0x91acb841u, 0x5037u, 0x454bu, 0x9883bb772d08dd16uL)), out.ptr))
            out.value?.let { windows.system.userprofile.UserProfilePersonalizationSettings(it) }
        }
    
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIUserProfilePersonalizationSettingsStatics_7(factory("Windows.System.UserProfile.UserProfilePersonalizationSettings", guidOf(0x91acb841u, 0x5037u, 0x454bu, 0x9883bb772d08dd16uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

