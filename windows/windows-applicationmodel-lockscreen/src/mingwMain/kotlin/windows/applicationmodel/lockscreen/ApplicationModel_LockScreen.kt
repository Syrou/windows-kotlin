@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.lockscreen

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiILockApplicationHost_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiILockApplicationHostStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LockApplicationHost(ptr: COpaquePointer) : Inspectable(ptr) {
    fun requestUnlock(): Unit = memScoped {
        checkHresult(abiILockApplicationHost_6(ptr))
        Unit
    }
    fun onUnlocking(handler: (windows.applicationmodel.lockscreen.LockApplicationHost?, windows.applicationmodel.lockscreen.LockScreenUnlockingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 7, 8, delegate2(guidOf(0x2e5776u, 0x8a5bu, 0x5b93u, 0x8c6c9c4c8788f5b4uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.lockscreen.LockApplicationHost(it) }
            val p1 = lent(a1) { windows.applicationmodel.lockscreen.LockScreenUnlockingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38ee31adu, 0xd94fu, 0x4e7cu, 0x81fa4f4436506281uL)
        fun getForCurrentView(): windows.applicationmodel.lockscreen.LockApplicationHost? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiILockApplicationHostStatics_6(factory("Windows.ApplicationModel.LockScreen.LockApplicationHost", guidOf(0xf48fab8eu, 0x23d7u, 0x4e63u, 0x96a1666ff52d3b2cuL)), out.ptr))
            out.value?.let { windows.applicationmodel.lockscreen.LockApplicationHost(it) }
        }
    
    }
}

private fun abiILockScreenBadge_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockScreenBadge_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_UInt32: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)

private fun abiIReference_1_6_3216(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_UInt32(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIReference_1_6_3216(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x513ef3afu, 0xe784u, 0x5325u, 0xa91e97c2b8111cf3uL)
    }
}

private fun abiILockScreenBadge_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockScreenBadge_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockScreenBadge_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class LockScreenBadge(ptr: COpaquePointer) : Inspectable(ptr) {
    val logo: windows.storage.streams.IRandomAccessStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenBadge_6(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val glyph: windows.storage.streams.IRandomAccessStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenBadge_7(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    val number: windows.applicationmodel.lockscreen.IReference_UInt32? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenBadge_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.lockscreen.IReference_UInt32(it) }
    }
    val automationName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenBadge_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun launchApp(): Unit = memScoped {
        checkHresult(abiILockScreenBadge_10(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe95105d9u, 0x2bffu, 0x4db0u, 0x9b4f3824778b9c9auL)
    }
}

private fun abiILockScreenInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_LockScreenBadge: CValue<GUID> get() = guidOf(0xa0734995u, 0x94c2u, 0x50c2u, 0x88a2d070fcd1d338uL)

private fun abiIVectorView_1_6_3221(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_3222(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_LockScreenBadge(ptr: COpaquePointer) : ComVector<windows.applicationmodel.lockscreen.LockScreenBadge?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.lockscreen.LockScreenBadge? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3221(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.lockscreen.LockScreenBadge(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3222(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa0734995u, 0x94c2u, 0x50c2u, 0x88a2d070fcd1d338uL)
    }
}

private fun abiILockScreenInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_3221(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_3222(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiILockScreenInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockScreenInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LockScreenInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onLockScreenImageChanged(handler: (windows.applicationmodel.lockscreen.LockScreenInfo?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x8be9e6a3u, 0xf88au, 0x5429u, 0x8da3676b7d4f1a5buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.lockscreen.LockScreenInfo(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val lockScreenImage: windows.storage.streams.IRandomAccessStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenInfo_8(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }
    fun onBadgesChanged(handler: (windows.applicationmodel.lockscreen.LockScreenInfo?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x8be9e6a3u, 0xf88au, 0x5429u, 0x8da3676b7d4f1a5buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.lockscreen.LockScreenInfo(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val badges: windows.applicationmodel.lockscreen.IVectorView_LockScreenBadge? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenInfo_11(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.lockscreen.IVectorView_LockScreenBadge(it) }
    }
    fun onDetailTextChanged(handler: (windows.applicationmodel.lockscreen.LockScreenInfo?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x8be9e6a3u, 0xf88au, 0x5429u, 0x8da3676b7d4f1a5buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.lockscreen.LockScreenInfo(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val detailText: windows.applicationmodel.lockscreen.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenInfo_14(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.lockscreen.IVectorView_String(it) }
    }
    fun onAlarmIconChanged(handler: (windows.applicationmodel.lockscreen.LockScreenInfo?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 15, 16, delegate2(guidOf(0x8be9e6a3u, 0xf88au, 0x5429u, 0x8da3676b7d4f1a5buL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.lockscreen.LockScreenInfo(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val alarmIcon: windows.storage.streams.IRandomAccessStream? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenInfo_17(ptr, out.ptr))
        out.value?.let { windows.storage.streams.IRandomAccessStream(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf59aa65cu, 0x9711u, 0x4dc9u, 0xa63095b6cb8cdad0uL)
    }
}

private fun abiILockScreenUnlockingDeferral_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class LockScreenUnlockingDeferral(ptr: COpaquePointer) : Inspectable(ptr) {
    fun complete(): Unit = memScoped {
        checkHresult(abiILockScreenUnlockingDeferral_6(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7e7d1ad6u, 0x5203u, 0x43e7u, 0x9bd67c3947d1e3feuL)
    }
}

private fun abiILockScreenUnlockingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiILockScreenUnlockingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class LockScreenUnlockingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.applicationmodel.lockscreen.LockScreenUnlockingDeferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiILockScreenUnlockingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.lockscreen.LockScreenUnlockingDeferral(it) }
    }
    val deadline: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiILockScreenUnlockingEventArgs_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x44e6c007u, 0x75fbu, 0x4abbu, 0x9f8b824748900c71uL)
    }
}

