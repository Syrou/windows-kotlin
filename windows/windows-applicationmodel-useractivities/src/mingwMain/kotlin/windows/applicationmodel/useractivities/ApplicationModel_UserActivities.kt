@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.useractivities

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIUserActivityContentInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IUserActivityContentInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun toJson(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityContentInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb399e5adu, 0x137fu, 0x409du, 0x822de1af27ce08dcuL)
    }
}

private fun abiIUserActivity_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivity3_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUserActivityStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IVector_UserActivity: CValue<GUID> get() = guidOf(0xe3004e95u, 0xb05u, 0x55dcu, 0xbf3bbe06fae03152uL)

private fun abiIVector_1_6_4030(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_4031(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_UserActivity: CValue<GUID> get() = guidOf(0x192a5116u, 0x61d6u, 0x5e18u, 0x86790af4f7090816uL)

private fun abiIVectorView_1_6_4032(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4033(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UserActivity(ptr: COpaquePointer) : ComVector<windows.applicationmodel.useractivities.UserActivity?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.useractivities.UserActivity? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4032(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.UserActivity(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4033(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x192a5116u, 0x61d6u, 0x5e18u, 0x86790af4f7090816uL)
    }
}

private fun abiIVector_1_8_4034(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_4035(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_4036(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_4037(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_4038(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_4039(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_4040(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_UserActivity(ptr: COpaquePointer) : ComVector<windows.applicationmodel.useractivities.UserActivity?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.useractivities.UserActivity? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_4030(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.UserActivity(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_4031(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.useractivities.IVectorView_UserActivity? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_4034(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.IVectorView_UserActivity(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.useractivities.UserActivity?): Unit = memScoped {
        checkHresult(abiIVector_1_10_4035(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.useractivities.UserActivity?): Unit = memScoped {
        checkHresult(abiIVector_1_11_4036(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_4037(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.useractivities.UserActivity?): Unit = memScoped {
        checkHresult(abiIVector_1_13_4038(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_4039(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_4040(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3004e95u, 0xb05u, 0x55dcu, 0xbf3bbe06fae03152uL)
    }
}

private fun abiIUserActivityStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_UserActivity: CValue<GUID> get() = guidOf(0x37e6ab55u, 0x1f30u, 0x5622u, 0x97781bdc07ac799fuL)

val IID_IIterator_UserActivity: CValue<GUID> get() = guidOf(0x2ca0633bu, 0x505u, 0x5f88u, 0xa98f8e7c5b08f25buL)

private fun abiIIterator_1_6_4042(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_4043(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_4044(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_UserActivity(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.useractivities.UserActivity?>(ptr) {
    override val current: windows.applicationmodel.useractivities.UserActivity? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_4042(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.UserActivity(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_4043(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_4044(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ca0633bu, 0x505u, 0x5f88u, 0xa98f8e7c5b08f25buL)
    }
}

private fun abiIIterable_1_6_4045(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_UserActivity(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.useractivities.UserActivity?>(ptr) {
    override fun first(): windows.applicationmodel.useractivities.IIterator_UserActivity? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_4045(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.IIterator_UserActivity(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x37e6ab55u, 0x1f30u, 0x5622u, 0x97781bdc07ac799fuL)
    }
}

private fun abiIUserActivityStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserActivityFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserActivity(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(activityId: String) : this(newUserActivity0(activityId))
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserActivity_6(ptr, out.ptr))
        out.value
    }
    val activityId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivity_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val visualElements: windows.applicationmodel.useractivities.UserActivityVisualElements? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivity_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.UserActivityVisualElements(it) }
    }
    var contentUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivity_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUserActivity_10(ptr, value?.ptr))
        }
    var contentType: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivity_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserActivity_12(ptr, h0))
        }
    var fallbackUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivity_13(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUserActivity_14(ptr, value?.ptr))
        }
    var activationUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivity_15(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUserActivity_16(ptr, value?.ptr))
        }
    var contentInfo: windows.applicationmodel.useractivities.IUserActivityContentInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivity_17(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.IUserActivityContentInfo(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xb399e5adu, 0x137fu, 0x409du, 0x822de1af27ce08dcuL)) }
            checkHresult(abiIUserActivity_18(ptr, q0))
        }
    suspend fun saveAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivity_19(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    fun createSession(): windows.applicationmodel.useractivities.UserActivitySession? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivity_20(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.UserActivitySession(it) }
    }
    fun toJson(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivity2_6(query(this@UserActivity.ptr, guidOf(0x9dc40c62u, 0x8c4u, 0x47acu, 0xaa9c2bb2221c55fduL)), out.ptr))
        takeHstring(out.value)
    }
    var isRoamable: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUserActivity3_6(query(this@UserActivity.ptr, guidOf(0xe7697744u, 0xe1a2u, 0x5147u, 0x8e0655f1eeef271cuL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUserActivity3_7(query(this@UserActivity.ptr, guidOf(0xe7697744u, 0xe1a2u, 0x5147u, 0x8e0655f1eeef271cuL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfc103e9eu, 0x2cabu, 0x4d36u, 0xaea2b4bb556cef0fuL)
        fun tryParseFromJson(json: String): windows.applicationmodel.useractivities.UserActivity? = memScoped {
            val h0 = hstringOf(json)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityStatics_6(factory("Windows.ApplicationModel.UserActivities.UserActivity", guidOf(0x8c8fd333u, 0xe09u, 0x47f6u, 0x9ac795cf5c39367buL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.useractivities.UserActivity(it) }
        }
    
        fun tryParseFromJsonArray(json: String): windows.applicationmodel.useractivities.IVector_UserActivity? = memScoped {
            val h0 = hstringOf(json)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityStatics_7(factory("Windows.ApplicationModel.UserActivities.UserActivity", guidOf(0x8c8fd333u, 0xe09u, 0x47f6u, 0x9ac795cf5c39367buL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.useractivities.IVector_UserActivity(it) }
        }
    
        fun toJsonArray(activities: Inspectable?): String = memScoped {
            val q0 = activities?.let { query(it.ptr, guidOf(0x37e6ab55u, 0x1f30u, 0x5622u, 0x97781bdc07ac799fuL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityStatics_8(factory("Windows.ApplicationModel.UserActivities.UserActivity", guidOf(0x8c8fd333u, 0xe09u, 0x47f6u, 0x9ac795cf5c39367buL)), q0, out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun newUserActivity0(activityId: String): COpaquePointer = memScoped {
    val h0 = hstringOf(activityId)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUserActivityFactory_6(factory("Windows.ApplicationModel.UserActivities.UserActivity", guidOf(0x7c385758u, 0x361du, 0x4a67u, 0x8a3b34ca2978f9a3uL)), h0, out.ptr))
    out.value!!
}

private fun abiIUserActivityAttribution_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityAttribution_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityAttribution_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityAttribution_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityAttribution_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityAttribution_11(self: COpaquePointer?, a0: UByte): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUserActivityAttributionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserActivityAttribution(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.UserActivities.UserActivityAttribution"))
    constructor(iconUri: windows.foundation.Uri?) : this(newUserActivityAttribution0(iconUri))
    var iconUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityAttribution_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUserActivityAttribution_7(ptr, value?.ptr))
        }
    var alternateText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityAttribution_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserActivityAttribution_9(ptr, h0))
        }
    var addImageQuery: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIUserActivityAttribution_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIUserActivityAttribution_11(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x34a5c8b5u, 0x86ddu, 0x4aecu, 0xa4916a4faea5d22euL)
    }
}

private fun newUserActivityAttribution0(iconUri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIUserActivityAttributionFactory_6(factory("Windows.ApplicationModel.UserActivities.UserActivityAttribution", guidOf(0xe62bd252u, 0xc566u, 0x4f42u, 0x9974916c4d76377euL)), iconUri?.ptr, out.ptr))
    out.value!!
}

val IID_IAsyncOperation_UserActivity: CValue<GUID> get() = guidOf(0x35095983u, 0x7790u, 0x5974u, 0xa6601c2dbdd2efa7uL)

private fun abiIUserActivityChannel_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserActivityChannel_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserActivityChannel_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVector_UserActivitySessionHistoryItem: CValue<GUID> get() = guidOf(0xd0d0c30au, 0x255cu, 0x5238u, 0xa7a2aa905d383919uL)

private fun abiIUserActivityChannel2_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

val IID_IVectorView_UserActivitySessionHistoryItem: CValue<GUID> get() = guidOf(0x6a83c1u, 0x59ffu, 0x5870u, 0x8d8d0583814af160uL)

class IVectorView_UserActivitySessionHistoryItem(ptr: COpaquePointer) : ComVector<windows.applicationmodel.useractivities.UserActivitySessionHistoryItem?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.useractivities.UserActivitySessionHistoryItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4032(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.UserActivitySessionHistoryItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4033(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a83c1u, 0x59ffu, 0x5870u, 0x8d8d0583814af160uL)
    }
}

class IVector_UserActivitySessionHistoryItem(ptr: COpaquePointer) : ComVector<windows.applicationmodel.useractivities.UserActivitySessionHistoryItem?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.useractivities.UserActivitySessionHistoryItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_4030(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.UserActivitySessionHistoryItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_4031(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.useractivities.IVectorView_UserActivitySessionHistoryItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_4034(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.IVectorView_UserActivitySessionHistoryItem(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.useractivities.UserActivitySessionHistoryItem?): Unit = memScoped {
        checkHresult(abiIVector_1_10_4035(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.useractivities.UserActivitySessionHistoryItem?): Unit = memScoped {
        checkHresult(abiIVector_1_11_4036(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_4037(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.useractivities.UserActivitySessionHistoryItem?): Unit = memScoped {
        checkHresult(abiIVector_1_13_4038(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_4039(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_4040(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8765461cu, 0x2f90u, 0x586eu, 0x83ec58b3e4309480uL)
    }
}

private fun abiIUserActivityChannel2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIUserActivityChannelStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityChannelStatics3_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIUserActivityChannelStatics2_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUserActivityChannelStatics2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserActivityChannel(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getOrCreateUserActivityAsync(activityId: String): windows.applicationmodel.useractivities.UserActivity? {
        val operation = memScoped {
            val h0 = hstringOf(activityId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityChannel_6(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x652507c7u, 0xbc6u, 0x5d0bu, 0x82be97ad2257b685uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.useractivities.UserActivity(it) }
            }
        }
    }
    suspend fun deleteActivityAsync(activityId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(activityId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityChannel_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun deleteAllActivitiesAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityChannel_8(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun getRecentUserActivitiesAsync(maxUniqueActivities: Int): windows.applicationmodel.useractivities.IVector_UserActivitySessionHistoryItem? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityChannel2_6(query(this@UserActivityChannel.ptr, guidOf(0x1698e35bu, 0xeb7eu, 0x4ea0u, 0xbf17a459e8be706cuL)), maxUniqueActivities, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3df67ad8u, 0x7d8du, 0x52bdu, 0x98920ff9bf93fc80uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.useractivities.IVector_UserActivitySessionHistoryItem(it) }
            }
        }
    }
    suspend fun getSessionHistoryItemsForUserActivityAsync(activityId: String, startTime: windows.foundation.DateTime): windows.applicationmodel.useractivities.IVector_UserActivitySessionHistoryItem? {
        val operation = memScoped {
            val h0 = hstringOf(activityId)
            val s1 = allocArray<LongVar>(1)
            startTime.write(s1)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityChannel2_7(query(this@UserActivityChannel.ptr, guidOf(0x1698e35bu, 0xeb7eu, 0x4ea0u, 0xbf17a459e8be706cuL)), h0, byValue(s1, 8L), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3df67ad8u, 0x7d8du, 0x52bdu, 0x98920ff9bf93fc80uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.useractivities.IVector_UserActivitySessionHistoryItem(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbac0f8b8u, 0xa0e4u, 0x483bu, 0xb9489cbabd06070cuL)
        fun getDefault(): windows.applicationmodel.useractivities.UserActivityChannel? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityChannelStatics_6(factory("Windows.ApplicationModel.UserActivities.UserActivityChannel", guidOf(0xc8c005abu, 0x198du, 0x4d80u, 0xabb2c9775ec4a729uL)), out.ptr))
            out.value?.let { windows.applicationmodel.useractivities.UserActivityChannel(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.applicationmodel.useractivities.UserActivityChannel? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityChannelStatics3_6(factory("Windows.ApplicationModel.UserActivities.UserActivityChannel", guidOf(0x53bc4ddbu, 0xbbdfu, 0x5984u, 0x802a5305874e205cuL)), user?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.useractivities.UserActivityChannel(it) }
        }
    
        fun disableAutoSessionCreation(): Unit = memScoped {
            checkHresult(abiIUserActivityChannelStatics2_6(factory("Windows.ApplicationModel.UserActivities.UserActivityChannel", guidOf(0x8e87de30u, 0xaa4fu, 0x4624u, 0x9ad0d40f3ba0317cuL))))
            Unit
        }
    
        fun tryGetForWebAccount(account: windows.security.credentials.WebAccount?): windows.applicationmodel.useractivities.UserActivityChannel? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityChannelStatics2_7(factory("Windows.ApplicationModel.UserActivities.UserActivityChannel", guidOf(0x8e87de30u, 0xaa4fu, 0x4624u, 0x9ad0d40f3ba0317cuL)), account?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.useractivities.UserActivityChannel(it) }
        }
    
    }
}

private fun abiIUserActivityContentInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class UserActivityContentInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun toJson(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityContentInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb399e5adu, 0x137fu, 0x409du, 0x822de1af27ce08dcuL)
        fun fromJson(value0: String): windows.applicationmodel.useractivities.UserActivityContentInfo? = memScoped {
            val h0 = hstringOf(value0)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityContentInfoStatics_6(factory("Windows.ApplicationModel.UserActivities.UserActivityContentInfo", guidOf(0x9988c34bu, 0x386u, 0x4bc9u, 0x968a8200b004144fuL)), h0, out.ptr))
            out.value?.let { windows.applicationmodel.useractivities.UserActivityContentInfo(it) }
        }
    
    }
}

private fun abiIUserActivityRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserActivityRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setUserActivity(activity: windows.applicationmodel.useractivities.UserActivity?): Unit = memScoped {
        checkHresult(abiIUserActivityRequest_6(ptr, activity?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0ef6355u, 0xcf35u, 0x4ff0u, 0x883350cb4b72e06duL)
    }
}

private fun abiIUserActivityRequestManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserActivityRequestManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onUserActivityRequested(handler: (windows.applicationmodel.useractivities.UserActivityRequestManager?, windows.applicationmodel.useractivities.UserActivityRequestedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xb71f6fdau, 0x21f5u, 0x5bcdu, 0xb83b6c9eadff2410uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.useractivities.UserActivityRequestManager(it) }
            val p1 = lent(a1) { windows.applicationmodel.useractivities.UserActivityRequestedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc30be4eu, 0x903du, 0x48d6u, 0x82d44043ed57791buL)
        fun getForCurrentView(): windows.applicationmodel.useractivities.UserActivityRequestManager? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserActivityRequestManagerStatics_6(factory("Windows.ApplicationModel.UserActivities.UserActivityRequestManager", guidOf(0xc0392df1u, 0x224au, 0x432cu, 0x81e50c76b4c4cefauL)), out.ptr))
            out.value?.let { windows.applicationmodel.useractivities.UserActivityRequestManager(it) }
        }
    
    }
}

private fun abiIUserActivityRequestedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityRequestedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserActivityRequestedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val request: windows.applicationmodel.useractivities.UserActivityRequest? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityRequestedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.UserActivityRequest(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityRequestedEventArgs_7(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4cc7a4cu, 0x8229u, 0x4cfdu, 0xa3bcc61d318575a4uL)
    }
}

private fun abiIUserActivitySession_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIClosable_6_4070(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class UserActivitySession(ptr: COpaquePointer) : Inspectable(ptr) {
    val activityId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivitySession_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_4070(query(this@UserActivitySession.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae434d78u, 0x24fau, 0x44a3u, 0xad486eda61aa1924uL)
    }
}

private fun abiIUserActivitySessionHistoryItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivitySessionHistoryItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_4073(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_4073(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIUserActivitySessionHistoryItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserActivitySessionHistoryItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val userActivity: windows.applicationmodel.useractivities.UserActivity? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivitySessionHistoryItem_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.UserActivity(it) }
    }
    val startTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUserActivitySessionHistoryItem_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val endTime: windows.applicationmodel.useractivities.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivitySessionHistoryItem_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.IReference_DateTime(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8d59bd3u, 0x3e5du, 0x49fdu, 0x98d76da97521e255uL)
    }
}

object UserActivityState {
    const val New: Int = 0
    const val Published: Int = 1
}

private fun abiIUserActivityVisualElements_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityVisualElements_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityVisualElements_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityVisualElements_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityVisualElements_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityVisualElements_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIUserActivityVisualElements_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityVisualElements_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityVisualElements_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityVisualElements_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityVisualElements2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserActivityVisualElements2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserActivityVisualElements(ptr: COpaquePointer) : Inspectable(ptr) {
    var displayText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityVisualElements_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserActivityVisualElements_7(ptr, h0))
        }
    var description: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityVisualElements_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserActivityVisualElements_9(ptr, h0))
        }
    var backgroundColor: windows.ui.Color
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUserActivityVisualElements_10(ptr, out))
        windows.ui.Color.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIUserActivityVisualElements_11(ptr, byValue(s0, 4L)))
        }
    var attribution: windows.applicationmodel.useractivities.UserActivityAttribution?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityVisualElements_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.useractivities.UserActivityAttribution(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIUserActivityVisualElements_13(ptr, value?.ptr))
        }
    var content: windows.ui.shell.IAdaptiveCard?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityVisualElements_15(ptr, out.ptr))
        out.value?.let { windows.ui.shell.IAdaptiveCard(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x72d0568cu, 0xa274u, 0x41cdu, 0x82a8989d40b9b05euL)) }
            checkHresult(abiIUserActivityVisualElements_14(ptr, q0))
        }
    var attributionDisplayText: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserActivityVisualElements2_6(query(this@UserActivityVisualElements.ptr, guidOf(0xcaae7fc7u, 0x3eefu, 0x4359u, 0x825c9d51b9220de3uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIUserActivityVisualElements2_7(query(this@UserActivityVisualElements.ptr, guidOf(0xcaae7fc7u, 0x3eefu, 0x4359u, 0x825c9d51b9220de3uL)), h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x94757513u, 0x262fu, 0x49efu, 0xbbbf9b75d2e85250uL)
    }
}

