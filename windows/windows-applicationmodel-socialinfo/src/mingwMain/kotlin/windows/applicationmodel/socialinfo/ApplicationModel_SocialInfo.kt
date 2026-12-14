@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.socialinfo

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiISocialFeedChildItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedChildItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedChildItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedChildItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedChildItem_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISocialFeedChildItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedChildItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_SocialItemThumbnail: CValue<GUID> get() = guidOf(0xc210bbd7u, 0x2f56u, 0x5076u, 0xbb0eb7497726cf95uL)

private fun abiIVector_1_6_3634(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_3635(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_SocialItemThumbnail: CValue<GUID> get() = guidOf(0x9a3e6d46u, 0xe880u, 0x5debu, 0x900692fe5c43ace1uL)

private fun abiIVectorView_1_6_3636(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3637(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_SocialItemThumbnail(ptr: COpaquePointer) : ComVector<windows.applicationmodel.socialinfo.SocialItemThumbnail?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.socialinfo.SocialItemThumbnail? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3636(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialItemThumbnail(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3637(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a3e6d46u, 0xe880u, 0x5debu, 0x900692fe5c43ace1uL)
    }
}

private fun abiIVector_1_8_3638(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_3639(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_3640(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_3641(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_3642(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_3643(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_3644(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_SocialItemThumbnail(ptr: COpaquePointer) : ComVector<windows.applicationmodel.socialinfo.SocialItemThumbnail?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.socialinfo.SocialItemThumbnail? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_3634(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialItemThumbnail(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_3635(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.socialinfo.IVectorView_SocialItemThumbnail? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_3638(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.IVectorView_SocialItemThumbnail(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.socialinfo.SocialItemThumbnail?): Unit = memScoped {
        checkHresult(abiIVector_1_10_3639(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.socialinfo.SocialItemThumbnail?): Unit = memScoped {
        checkHresult(abiIVector_1_11_3640(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_3641(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.socialinfo.SocialItemThumbnail?): Unit = memScoped {
        checkHresult(abiIVector_1_13_3642(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_3643(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_3644(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc210bbd7u, 0x2f56u, 0x5076u, 0xbb0eb7497726cf95uL)
    }
}

private fun abiISocialFeedChildItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedChildItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedChildItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SocialFeedChildItem(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.SocialInfo.SocialFeedChildItem"))
    val author: windows.applicationmodel.socialinfo.SocialUserInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedChildItem_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialUserInfo(it) }
    }
    val primaryContent: windows.applicationmodel.socialinfo.SocialFeedContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedChildItem_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedContent(it) }
    }
    val secondaryContent: windows.applicationmodel.socialinfo.SocialFeedContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedChildItem_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedContent(it) }
    }
    var timestamp: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISocialFeedChildItem_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISocialFeedChildItem_10(ptr, byValue(s0, 8L)))
        }
    var targetUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedChildItem_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedChildItem_12(ptr, value?.ptr))
        }
    val thumbnails: windows.applicationmodel.socialinfo.IVector_SocialItemThumbnail? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedChildItem_13(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.IVector_SocialItemThumbnail(it) }
    }
    var sharedItem: windows.applicationmodel.socialinfo.SocialFeedSharedItem?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedChildItem_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedSharedItem(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedChildItem_15(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6a985au, 0xd59du, 0x40beu, 0x980c488a2ab30a83uL)
    }
}

private fun abiISocialFeedContent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedContent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedContent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedContent_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedContent_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedContent_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SocialFeedContent(ptr: COpaquePointer) : Inspectable(ptr) {
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedContent_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISocialFeedContent_7(ptr, h0))
        }
    var message: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedContent_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISocialFeedContent_9(ptr, h0))
        }
    var targetUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedContent_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedContent_11(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa234e429u, 0x3e39u, 0x494du, 0xa37cf462a2494514uL)
    }
}

private fun abiISocialFeedItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISocialFeedItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_17(self: COpaquePointer?, a0: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISocialFeedItem_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_19(self: COpaquePointer?, a0: Int): Int = method(self, 19).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiISocialFeedItem_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedItem_25(self: COpaquePointer?, a0: Int): Int = method(self, 25).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class SocialFeedItem(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.SocialInfo.SocialFeedItem"))
    val author: windows.applicationmodel.socialinfo.SocialUserInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedItem_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialUserInfo(it) }
    }
    val primaryContent: windows.applicationmodel.socialinfo.SocialFeedContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedItem_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedContent(it) }
    }
    val secondaryContent: windows.applicationmodel.socialinfo.SocialFeedContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedItem_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedContent(it) }
    }
    var timestamp: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISocialFeedItem_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISocialFeedItem_10(ptr, byValue(s0, 8L)))
        }
    var targetUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedItem_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedItem_12(ptr, value?.ptr))
        }
    val thumbnails: windows.applicationmodel.socialinfo.IVector_SocialItemThumbnail? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedItem_13(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.IVector_SocialItemThumbnail(it) }
    }
    var sharedItem: windows.applicationmodel.socialinfo.SocialFeedSharedItem?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedItem_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedSharedItem(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedItem_15(ptr, value?.ptr))
        }
    var badgeStyle: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISocialFeedItem_16(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedItem_17(ptr, value))
        }
    var badgeCountValue: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISocialFeedItem_18(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedItem_19(ptr, value))
        }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedItem_20(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISocialFeedItem_21(ptr, h0))
        }
    var childItem: windows.applicationmodel.socialinfo.SocialFeedChildItem?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedItem_22(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedChildItem(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedItem_23(ptr, value?.ptr))
        }
    var style: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiISocialFeedItem_24(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedItem_25(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f1392abu, 0x1f72u, 0x4d33u, 0xb695de3e1db60317uL)
    }
}

object SocialFeedItemStyle {
    const val Default: Int = 0
    const val Photo: Int = 1
}

object SocialFeedKind {
    const val HomeFeed: Int = 0
    const val ContactFeed: Int = 1
    const val Dashboard: Int = 2
}

private fun abiISocialFeedSharedItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedSharedItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedSharedItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedSharedItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedSharedItem_10(self: COpaquePointer?, a0: Long): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISocialFeedSharedItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedSharedItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedSharedItem_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialFeedSharedItem_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SocialFeedSharedItem(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.SocialInfo.SocialFeedSharedItem"))
    var originalSource: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedSharedItem_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedSharedItem_7(ptr, value?.ptr))
        }
    val content: windows.applicationmodel.socialinfo.SocialFeedContent? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedSharedItem_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialFeedContent(it) }
    }
    var timestamp: windows.foundation.DateTime
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISocialFeedSharedItem_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISocialFeedSharedItem_10(ptr, byValue(s0, 8L)))
        }
    var targetUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedSharedItem_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedSharedItem_12(ptr, value?.ptr))
        }
    var thumbnail: windows.applicationmodel.socialinfo.SocialItemThumbnail?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialFeedSharedItem_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.socialinfo.SocialItemThumbnail(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialFeedSharedItem_13(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7bfb9e40u, 0xa6aau, 0x45a7u, 0x9ff654c42105dd1fuL)
    }
}

object SocialFeedUpdateMode {
    const val Append: Int = 0
    const val Replace: Int = 1
}

object SocialItemBadgeStyle {
    const val Hidden: Int = 0
    const val Visible: Int = 1
    const val VisibleWithCount: Int = 2
}

private fun abiISocialItemThumbnail_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialItemThumbnail_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialItemThumbnail_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialItemThumbnail_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialItemThumbnail_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialItemThumbnail_11(self: COpaquePointer?, a0: Long): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiISocialItemThumbnail_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class SocialItemThumbnail(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.SocialInfo.SocialItemThumbnail"))
    var targetUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialItemThumbnail_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialItemThumbnail_7(ptr, value?.ptr))
        }
    var imageUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialItemThumbnail_8(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialItemThumbnail_9(ptr, value?.ptr))
        }
    var bitmapSize: windows.graphics.imaging.BitmapSize
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiISocialItemThumbnail_10(ptr, out))
        windows.graphics.imaging.BitmapSize.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiISocialItemThumbnail_11(ptr, byValue(s0, 8L)))
        }
    suspend fun setImageAsync(image: Inspectable?): Unit {
        val operation = memScoped {
            val q0 = image?.let { query(it.ptr, guidOf(0x905a0fe2u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiISocialItemThumbnail_12(ptr, q0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5cbf831au, 0x3f08u, 0x497fu, 0x917f57e09d84b141uL)
    }
}

private fun abiISocialUserInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialUserInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialUserInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialUserInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialUserInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialUserInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialUserInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISocialUserInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class SocialUserInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialUserInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISocialUserInfo_7(ptr, h0))
        }
    var userName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialUserInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISocialUserInfo_9(ptr, h0))
        }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialUserInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiISocialUserInfo_11(ptr, h0))
        }
    var targetUri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiISocialUserInfo_12(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiISocialUserInfo_13(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e5e1bd1u, 0x90d0u, 0x4e1du, 0x9554844d46607f61uL)
    }
}

