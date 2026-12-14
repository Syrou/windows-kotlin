@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.notifications

import kotlinx.cinterop.*
import windows.runtime.*

object AdaptiveNotificationContentKind {
    const val Text: Int = 0
}

private fun abiIAdaptiveNotificationText_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveNotificationText_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveNotificationText_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveNotificationText_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAdaptiveNotificationContent_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_22591(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_22592(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_22593(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_22594(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_22595(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_22596(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_22594(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_22595(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_22596(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_22597(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_22598(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_22599(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_22600(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_22591(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_22592(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_22593(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.ui.notifications.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_22597(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_22598(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_22599(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_22600(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiIAdaptiveNotificationContent_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AdaptiveNotificationText(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Notifications.AdaptiveNotificationText"))
    var text: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveNotificationText_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAdaptiveNotificationText_7(ptr, h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveNotificationText_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIAdaptiveNotificationText_9(ptr, h0))
        }
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveNotificationContent_6(query(this@AdaptiveNotificationText.ptr, guidOf(0xeb0dbe66u, 0x7448u, 0x448du, 0x9db8d78acd2abba9uL)), out.ptr))
        out.value
    }
    val hints: windows.ui.notifications.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveNotificationContent_7(query(this@AdaptiveNotificationText.ptr, guidOf(0xeb0dbe66u, 0x7448u, 0x448du, 0x9db8d78acd2abba9uL)), out.ptr))
        out.value?.let { windows.ui.notifications.IMap_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x46d4a3beu, 0x609au, 0x4326u, 0xa40bbfde872034a3uL)
    }
}

private fun abiIBadgeNotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_22603(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_22603(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIBadgeNotification_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBadgeNotification_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBadgeNotificationFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BadgeNotification(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: windows.data.xml.dom.XmlDocument?) : this(newBadgeNotification0(content))
    val content: windows.data.xml.dom.XmlDocument? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBadgeNotification_6(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
    var expirationTime: windows.ui.notifications.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBadgeNotification_8(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIBadgeNotification_7(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75cb4cau, 0xd08au, 0x4e2fu, 0x92337e289c1f7722uL)
    }
}

private fun newBadgeNotification0(content: windows.data.xml.dom.XmlDocument?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIBadgeNotificationFactory_6(factory("Windows.UI.Notifications.BadgeNotification", guidOf(0xedf255ceu, 0x618u, 0x4d59u, 0x948a5a61040c52f9uL)), content?.ptr, out.ptr))
    out.value!!
}

object BadgeTemplateType {
    const val BadgeGlyph: Int = 0
    const val BadgeNumber: Int = 1
}

private fun abiIBadgeUpdateManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBadgeUpdateManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBadgeUpdateManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBadgeUpdateManagerStatics_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIBadgeUpdateManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class BadgeUpdateManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun createBadgeUpdaterForApplication(): windows.ui.notifications.BadgeUpdater? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBadgeUpdateManagerStatics_6(factory("Windows.UI.Notifications.BadgeUpdateManager", guidOf(0x33400faau, 0x6dd5u, 0x4105u, 0xaebc9b50fca492dauL)), out.ptr))
            out.value?.let { windows.ui.notifications.BadgeUpdater(it) }
        }
    
        fun createBadgeUpdaterForApplication(applicationId: String): windows.ui.notifications.BadgeUpdater? = memScoped {
            val h0 = hstringOf(applicationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBadgeUpdateManagerStatics_7(factory("Windows.UI.Notifications.BadgeUpdateManager", guidOf(0x33400faau, 0x6dd5u, 0x4105u, 0xaebc9b50fca492dauL)), h0, out.ptr))
            out.value?.let { windows.ui.notifications.BadgeUpdater(it) }
        }
    
        fun createBadgeUpdaterForSecondaryTile(tileId: String): windows.ui.notifications.BadgeUpdater? = memScoped {
            val h0 = hstringOf(tileId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBadgeUpdateManagerStatics_8(factory("Windows.UI.Notifications.BadgeUpdateManager", guidOf(0x33400faau, 0x6dd5u, 0x4105u, 0xaebc9b50fca492dauL)), h0, out.ptr))
            out.value?.let { windows.ui.notifications.BadgeUpdater(it) }
        }
    
        fun getTemplateContent(type: Int): windows.data.xml.dom.XmlDocument? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBadgeUpdateManagerStatics_9(factory("Windows.UI.Notifications.BadgeUpdateManager", guidOf(0x33400faau, 0x6dd5u, 0x4105u, 0xaebc9b50fca492dauL)), type, out.ptr))
            out.value?.let { windows.data.xml.dom.XmlDocument(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.ui.notifications.BadgeUpdateManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIBadgeUpdateManagerStatics2_6(factory("Windows.UI.Notifications.BadgeUpdateManager", guidOf(0x979a35ceu, 0xf940u, 0x48bfu, 0x94e8ca244d400b41uL)), user?.ptr, out.ptr))
            out.value?.let { windows.ui.notifications.BadgeUpdateManagerForUser(it) }
        }
    
    }
}

private fun abiIBadgeUpdateManagerForUser_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBadgeUpdateManagerForUser_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBadgeUpdateManagerForUser_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIBadgeUpdateManagerForUser_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class BadgeUpdateManagerForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createBadgeUpdaterForApplication(): windows.ui.notifications.BadgeUpdater? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBadgeUpdateManagerForUser_6(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.BadgeUpdater(it) }
    }
    fun createBadgeUpdaterForApplication(applicationId: String): windows.ui.notifications.BadgeUpdater? = memScoped {
        val h0 = hstringOf(applicationId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBadgeUpdateManagerForUser_7(ptr, h0, out.ptr))
        out.value?.let { windows.ui.notifications.BadgeUpdater(it) }
    }
    fun createBadgeUpdaterForSecondaryTile(tileId: String): windows.ui.notifications.BadgeUpdater? = memScoped {
        val h0 = hstringOf(tileId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBadgeUpdateManagerForUser_8(ptr, h0, out.ptr))
        out.value?.let { windows.ui.notifications.BadgeUpdater(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIBadgeUpdateManagerForUser_9(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x996b21bcu, 0x386u, 0x44e5u, 0xba8d0c1077a62e92uL)
    }
}

private fun abiIBadgeUpdater_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIBadgeUpdater_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIBadgeUpdater_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiIBadgeUpdater_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIBadgeUpdater_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class BadgeUpdater(ptr: COpaquePointer) : Inspectable(ptr) {
    fun update(notification: windows.ui.notifications.BadgeNotification?): Unit = memScoped {
        checkHresult(abiIBadgeUpdater_6(ptr, notification?.ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIBadgeUpdater_7(ptr))
        Unit
    }
    fun startPeriodicUpdate(badgeContent: windows.foundation.Uri?, requestedInterval: Int): Unit = memScoped {
        checkHresult(abiIBadgeUpdater_8(ptr, badgeContent?.ptr, requestedInterval))
        Unit
    }
    fun startPeriodicUpdate(badgeContent: windows.foundation.Uri?, startTime: windows.foundation.DateTime, requestedInterval: Int): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        startTime.write(s1)
        checkHresult(abiIBadgeUpdater_9(ptr, badgeContent?.ptr, byValue(s1, 8L), requestedInterval))
        Unit
    }
    fun stopPeriodicUpdate(): Unit = memScoped {
        checkHresult(abiIBadgeUpdater_10(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb5fa1fd4u, 0x7562u, 0x4f6cu, 0xbfa31b6ed2e57f2fuL)
    }
}

class IAdaptiveNotificationContent(ptr: COpaquePointer) : Inspectable(ptr) {
    val kind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAdaptiveNotificationContent_6(ptr, out.ptr))
        out.value
    }
    val hints: windows.ui.notifications.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAdaptiveNotificationContent_7(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IMap_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeb0dbe66u, 0x7448u, 0x448du, 0x9db8d78acd2abba9uL)
    }
}

private fun abiIKnownAdaptiveNotificationHintsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationHintsStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationHintsStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationHintsStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationHintsStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationHintsStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownAdaptiveNotificationHints(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val style: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationHintsStatics_6(factory("Windows.UI.Notifications.KnownAdaptiveNotificationHints", guidOf(0x6206598u, 0xd496u, 0x497du, 0x86924f7d7c2770dfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val wrap: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationHintsStatics_7(factory("Windows.UI.Notifications.KnownAdaptiveNotificationHints", guidOf(0x6206598u, 0xd496u, 0x497du, 0x86924f7d7c2770dfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val maxLines: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationHintsStatics_8(factory("Windows.UI.Notifications.KnownAdaptiveNotificationHints", guidOf(0x6206598u, 0xd496u, 0x497du, 0x86924f7d7c2770dfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val minLines: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationHintsStatics_9(factory("Windows.UI.Notifications.KnownAdaptiveNotificationHints", guidOf(0x6206598u, 0xd496u, 0x497du, 0x86924f7d7c2770dfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val textStacking: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationHintsStatics_10(factory("Windows.UI.Notifications.KnownAdaptiveNotificationHints", guidOf(0x6206598u, 0xd496u, 0x497du, 0x86924f7d7c2770dfuL)), out.ptr))
            takeHstring(out.value)
        }
    
        val align: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationHintsStatics_11(factory("Windows.UI.Notifications.KnownAdaptiveNotificationHints", guidOf(0x6206598u, 0xd496u, 0x497du, 0x86924f7d7c2770dfuL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIKnownAdaptiveNotificationTextStylesStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownAdaptiveNotificationTextStylesStatics_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownAdaptiveNotificationTextStyles(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val caption: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_6(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val body: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_7(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val base: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_8(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val subtitle: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_9(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val title: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_10(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val subheader: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_11(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val header: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_12(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val titleNumeral: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_13(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val subheaderNumeral: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_14(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val headerNumeral: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_15(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val captionSubtle: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_16(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val bodySubtle: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_17(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val baseSubtle: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_18(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val subtitleSubtle: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_19(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val titleSubtle: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_20(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val subheaderSubtle: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_21(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val subheaderNumeralSubtle: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_22(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val headerSubtle: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_23(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
        val headerNumeralSubtle: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownAdaptiveNotificationTextStylesStatics_24(factory("Windows.UI.Notifications.KnownAdaptiveNotificationTextStyles", guidOf(0x202192d7u, 0x8996u, 0x45aau, 0x8ba1d461d72c2a1buL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiIKnownNotificationBindingsStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownNotificationBindings(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val toastGeneric: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownNotificationBindingsStatics_6(factory("Windows.UI.Notifications.KnownNotificationBindings", guidOf(0x79427baeu, 0xa8b7u, 0x4d58u, 0x89ea76a7b7bccdeduL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

private fun abiINotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotification_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotification_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotification_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class Notification(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.UI.Notifications.Notification"))
    var expirationTime: windows.ui.notifications.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotification_6(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiINotification_7(ptr, q0))
        }
    var visual: windows.ui.notifications.NotificationVisual?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotification_8(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.NotificationVisual(it) }
    }
        set(value) = memScoped {
            checkHresult(abiINotification_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x108037feu, 0xeb76u, 0x4f82u, 0x97bcda07530a2e20uL)
    }
}

private fun abiINotificationBinding_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotificationBinding_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotificationBinding_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotificationBinding_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotificationBinding_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_AdaptiveNotificationText: CValue<GUID> get() = guidOf(0xb60de92bu, 0x4e12u, 0x55afu, 0xb42fafe2d70ba278uL)

private fun abiIVectorView_1_6_22656(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_22657(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_AdaptiveNotificationText(ptr: COpaquePointer) : ComVector<windows.ui.notifications.AdaptiveNotificationText?>(ptr) {
    override operator fun get(index: UInt): windows.ui.notifications.AdaptiveNotificationText? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22656(ptr, index, out.ptr))
        out.value?.let { windows.ui.notifications.AdaptiveNotificationText(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22657(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb60de92bu, 0x4e12u, 0x55afu, 0xb42fafe2d70ba278uL)
    }
}

private fun abiINotificationBinding_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NotificationBinding(ptr: COpaquePointer) : Inspectable(ptr) {
    var template: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotificationBinding_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINotificationBinding_7(ptr, h0))
        }
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotificationBinding_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINotificationBinding_9(ptr, h0))
        }
    val hints: windows.ui.notifications.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotificationBinding_10(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IMap_String_String(it) }
    }
    fun getTextElements(): windows.ui.notifications.IVectorView_AdaptiveNotificationText? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotificationBinding_11(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IVectorView_AdaptiveNotificationText(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf29e4b85u, 0x370u, 0x4ad3u, 0xb4eada9e35e7eabfuL)
    }
}

private fun abiINotificationData_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotificationData_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotificationData_8(self: COpaquePointer?, a0: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IIterable_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)

val IID_IIterator_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)

val IID_IKeyValuePair_String_String: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)

private fun abiIKeyValuePair_2_6_22662(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKeyValuePair_2_7_22663(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IKeyValuePair_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    val key: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_6_22662(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIKeyValuePair_2_7_22663(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x60310303u, 0x49c5u, 0x52e6u, 0xabc6a9b36eccc716uL)
    }
}

private fun abiIIterator_1_6_22664(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_22665(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_22666(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterator<windows.ui.notifications.IKeyValuePair_String_String?>(ptr) {
    override val current: windows.ui.notifications.IKeyValuePair_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_22664(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IKeyValuePair_String_String(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22665(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22666(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5eb86f1u, 0x7140u, 0x5517u, 0xb88dcbaebe57e6b1uL)
    }
}

private fun abiIIterable_1_6_22667(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_IKeyValuePair_String_String(ptr: COpaquePointer) : ComIterable<windows.ui.notifications.IKeyValuePair_String_String?>(ptr) {
    override fun first(): windows.ui.notifications.IIterator_IKeyValuePair_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22667(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IIterator_IKeyValuePair_String_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)
    }
}

private fun abiINotificationDataFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiINotificationDataFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class NotificationData(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(initialValues: Inspectable?, sequenceNumber: UInt) : this(newNotificationData0(initialValues, sequenceNumber))
    constructor(initialValues: Inspectable?) : this(newNotificationData1(initialValues))
    constructor() : this(activate("Windows.UI.Notifications.NotificationData"))
    val values: windows.ui.notifications.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotificationData_6(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IMap_String_String(it) }
    }
    var sequenceNumber: UInt
        get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiINotificationData_7(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiINotificationData_8(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9ffd2312u, 0x9d6au, 0x4aafu, 0xb6acff17f0c1f280uL)
    }
}

private fun newNotificationData0(initialValues: Inspectable?, sequenceNumber: UInt): COpaquePointer = memScoped {
    val q0 = initialValues?.let { query(it.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiINotificationDataFactory_6(factory("Windows.UI.Notifications.NotificationData", guidOf(0x23c1e33au, 0x1c10u, 0x46fbu, 0x8040dec384621cf8uL)), q0, sequenceNumber, out.ptr))
    out.value!!
}

private fun newNotificationData1(initialValues: Inspectable?): COpaquePointer = memScoped {
    val q0 = initialValues?.let { query(it.ptr, guidOf(0xe9bdaaf0u, 0xcbf6u, 0x5c72u, 0xbe9029cbf3a1319buL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiINotificationDataFactory_7(factory("Windows.UI.Notifications.NotificationData", guidOf(0x23c1e33au, 0x1c10u, 0x46fbu, 0x8040dec384621cf8uL)), q0, out.ptr))
    out.value!!
}

object NotificationKinds {
    const val Unknown: Int = 0
    const val Toast: Int = 1
}

object NotificationMirroring {
    const val Allowed: Int = 0
    const val Disabled: Int = 1
}

object NotificationSetting {
    const val Enabled: Int = 0
    const val DisabledForApplication: Int = 1
    const val DisabledForUser: Int = 2
    const val DisabledByGroupPolicy: Int = 3
    const val DisabledByManifest: Int = 4
}

object NotificationUpdateResult {
    const val Succeeded: Int = 0
    const val Failed: Int = 1
    const val NotificationNotFound: Int = 2
}

private fun abiINotificationVisual_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotificationVisual_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_NotificationBinding: CValue<GUID> get() = guidOf(0x7f7d8ad7u, 0xb4d2u, 0x5a03u, 0xbe6f2b89875fb32duL)

private fun abiIVector_1_6_22672(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_22673(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_NotificationBinding: CValue<GUID> get() = guidOf(0x9e4d0240u, 0x6d5cu, 0x582au, 0xa29d734e84750738uL)

class IVectorView_NotificationBinding(ptr: COpaquePointer) : ComVector<windows.ui.notifications.NotificationBinding?>(ptr) {
    override operator fun get(index: UInt): windows.ui.notifications.NotificationBinding? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22656(ptr, index, out.ptr))
        out.value?.let { windows.ui.notifications.NotificationBinding(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22657(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9e4d0240u, 0x6d5cu, 0x582au, 0xa29d734e84750738uL)
    }
}

private fun abiIVector_1_8_22674(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_22675(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_22676(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_22677(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_22678(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_22679(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_22680(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_NotificationBinding(ptr: COpaquePointer) : ComVector<windows.ui.notifications.NotificationBinding?>(ptr) {
    override operator fun get(index: UInt): windows.ui.notifications.NotificationBinding? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_22672(ptr, index, out.ptr))
        out.value?.let { windows.ui.notifications.NotificationBinding(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_22673(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.ui.notifications.IVectorView_NotificationBinding? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_22674(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IVectorView_NotificationBinding(it) }
    }
    operator fun set(index: UInt, value0: windows.ui.notifications.NotificationBinding?): Unit = memScoped {
        checkHresult(abiIVector_1_10_22675(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.ui.notifications.NotificationBinding?): Unit = memScoped {
        checkHresult(abiIVector_1_11_22676(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_22677(ptr, index))
        Unit
    }
    fun append(value0: windows.ui.notifications.NotificationBinding?): Unit = memScoped {
        checkHresult(abiIVector_1_13_22678(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_22679(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_22680(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f7d8ad7u, 0xb4d2u, 0x5a03u, 0xbe6f2b89875fb32duL)
    }
}

private fun abiINotificationVisual_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINotificationVisual_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class NotificationVisual(ptr: COpaquePointer) : Inspectable(ptr) {
    var language: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotificationVisual_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiINotificationVisual_7(ptr, h0))
        }
    val bindings: windows.ui.notifications.IVector_NotificationBinding? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotificationVisual_8(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IVector_NotificationBinding(it) }
    }
    fun getBinding(templateName: String): windows.ui.notifications.NotificationBinding? = memScoped {
        val h0 = hstringOf(templateName)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINotificationVisual_9(ptr, h0, out.ptr))
        out.value?.let { windows.ui.notifications.NotificationBinding(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x68835b8eu, 0xaa56u, 0x4e11u, 0x86d35f9a6957bc5buL)
    }
}

object PeriodicUpdateRecurrence {
    const val HalfHour: Int = 0
    const val Hour: Int = 1
    const val SixHours: Int = 2
    const val TwelveHours: Int = 3
    const val Daily: Int = 4
}

private fun abiIScheduledTileNotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledTileNotification_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledTileNotification_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledTileNotification_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledTileNotification_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledTileNotification_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledTileNotification_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledTileNotification_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledTileNotificationFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

class ScheduledTileNotification(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: windows.data.xml.dom.XmlDocument?, deliveryTime: windows.foundation.DateTime) : this(newScheduledTileNotification0(content, deliveryTime))
    val content: windows.data.xml.dom.XmlDocument? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledTileNotification_6(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
    val deliveryTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIScheduledTileNotification_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    var expirationTime: windows.ui.notifications.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledTileNotification_9(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIScheduledTileNotification_8(ptr, q0))
        }
    var tag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledTileNotification_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIScheduledTileNotification_10(ptr, h0))
        }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledTileNotification_13(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIScheduledTileNotification_12(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xabca6d5u, 0x99dcu, 0x4c78u, 0xa11cc9e7f86d7ef7uL)
    }
}

private fun newScheduledTileNotification0(content: windows.data.xml.dom.XmlDocument?, deliveryTime: windows.foundation.DateTime): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(1)
    deliveryTime.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIScheduledTileNotificationFactory_6(factory("Windows.UI.Notifications.ScheduledTileNotification", guidOf(0x3383138au, 0x98c0u, 0x4c3bu, 0xbbd64a633c7cfc29uL)), content?.ptr, byValue(s1, 8L), out.ptr))
    out.value!!
}

private fun abiIScheduledToastNotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_TimeSpan: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)

class IReference_TimeSpan(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_22603(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x604d0c4cu, 0x91deu, 0x5c2au, 0x935f362f13eaf800uL)
    }
}

private fun abiIScheduledToastNotification_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification2_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIScheduledToastNotification3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIScheduledToastNotification3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotification4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotificationFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiIScheduledToastNotificationFactory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: UInt, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, a2, a3.toInt(), address(a4))

class ScheduledToastNotification(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: windows.data.xml.dom.XmlDocument?, deliveryTime: windows.foundation.DateTime) : this(newScheduledToastNotification0(content, deliveryTime))
    constructor(content: windows.data.xml.dom.XmlDocument?, deliveryTime: windows.foundation.DateTime, snoozeInterval: windows.foundation.TimeSpan, maximumSnoozeCount: UInt) : this(newScheduledToastNotification1(content, deliveryTime, snoozeInterval, maximumSnoozeCount))
    val content: windows.data.xml.dom.XmlDocument? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledToastNotification_6(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
    val deliveryTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIScheduledToastNotification_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val snoozeInterval: windows.ui.notifications.IReference_TimeSpan? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledToastNotification_8(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IReference_TimeSpan(it) }
    }
    val maximumSnoozeCount: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIScheduledToastNotification_9(ptr, out.ptr))
        out.value
    }
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledToastNotification_11(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIScheduledToastNotification_10(ptr, h0))
        }
    var tag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledToastNotification2_7(query(this@ScheduledToastNotification.ptr, guidOf(0xa66ea09cu, 0x31b4u, 0x43b0u, 0xb5dd7a40e85363b1uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIScheduledToastNotification2_6(query(this@ScheduledToastNotification.ptr, guidOf(0xa66ea09cu, 0x31b4u, 0x43b0u, 0xb5dd7a40e85363b1uL)), h0))
        }
    var group: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledToastNotification2_9(query(this@ScheduledToastNotification.ptr, guidOf(0xa66ea09cu, 0x31b4u, 0x43b0u, 0xb5dd7a40e85363b1uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIScheduledToastNotification2_8(query(this@ScheduledToastNotification.ptr, guidOf(0xa66ea09cu, 0x31b4u, 0x43b0u, 0xb5dd7a40e85363b1uL)), h0))
        }
    var suppressPopup: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScheduledToastNotification2_11(query(this@ScheduledToastNotification.ptr, guidOf(0xa66ea09cu, 0x31b4u, 0x43b0u, 0xb5dd7a40e85363b1uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIScheduledToastNotification2_10(query(this@ScheduledToastNotification.ptr, guidOf(0xa66ea09cu, 0x31b4u, 0x43b0u, 0xb5dd7a40e85363b1uL)), (if (value) 1 else 0).toUByte()))
        }
    var notificationMirroring: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIScheduledToastNotification3_6(query(this@ScheduledToastNotification.ptr, guidOf(0x98429e8bu, 0xbd32u, 0x4a3bu, 0x9d1522aea49462a1uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIScheduledToastNotification3_7(query(this@ScheduledToastNotification.ptr, guidOf(0x98429e8bu, 0xbd32u, 0x4a3bu, 0x9d1522aea49462a1uL)), value))
        }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledToastNotification3_8(query(this@ScheduledToastNotification.ptr, guidOf(0x98429e8bu, 0xbd32u, 0x4a3bu, 0x9d1522aea49462a1uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIScheduledToastNotification3_9(query(this@ScheduledToastNotification.ptr, guidOf(0x98429e8bu, 0xbd32u, 0x4a3bu, 0x9d1522aea49462a1uL)), h0))
        }
    var expirationTime: windows.ui.notifications.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledToastNotification4_6(query(this@ScheduledToastNotification.ptr, guidOf(0x1d4761fdu, 0xbdefu, 0x4e4au, 0x96be0101369b58d2uL)), out.ptr))
        out.value?.let { windows.ui.notifications.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIScheduledToastNotification4_7(query(this@ScheduledToastNotification.ptr, guidOf(0x1d4761fdu, 0xbdefu, 0x4e4au, 0x96be0101369b58d2uL)), q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79f577f8u, 0xde7u, 0x48cdu, 0x97409b370490c838uL)
    }
}

private fun newScheduledToastNotification0(content: windows.data.xml.dom.XmlDocument?, deliveryTime: windows.foundation.DateTime): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(1)
    deliveryTime.write(s1)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIScheduledToastNotificationFactory_6(factory("Windows.UI.Notifications.ScheduledToastNotification", guidOf(0xe7bed191u, 0xbb9u, 0x4189u, 0x839431761b476fd7uL)), content?.ptr, byValue(s1, 8L), out.ptr))
    out.value!!
}

private fun newScheduledToastNotification1(content: windows.data.xml.dom.XmlDocument?, deliveryTime: windows.foundation.DateTime, snoozeInterval: windows.foundation.TimeSpan, maximumSnoozeCount: UInt): COpaquePointer = memScoped {
    val s1 = allocArray<LongVar>(1)
    deliveryTime.write(s1)
    val s2 = allocArray<LongVar>(1)
    snoozeInterval.write(s2)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIScheduledToastNotificationFactory_7(factory("Windows.UI.Notifications.ScheduledToastNotification", guidOf(0xe7bed191u, 0xbb9u, 0x4189u, 0x839431761b476fd7uL)), content?.ptr, byValue(s1, 8L), byValue(s2, 8L), maximumSnoozeCount, out.ptr))
    out.value!!
}

private fun abiIScheduledToastNotificationShowingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotificationShowingEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIScheduledToastNotificationShowingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIScheduledToastNotificationShowingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ScheduledToastNotificationShowingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var cancel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIScheduledToastNotificationShowingEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIScheduledToastNotificationShowingEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val scheduledToastNotification: windows.ui.notifications.ScheduledToastNotification? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledToastNotificationShowingEventArgs_8(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.ScheduledToastNotification(it) }
    }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIScheduledToastNotificationShowingEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6173f6b4u, 0x412au, 0x5e2cu, 0xa6eda0209aef9a09uL)
    }
}

private fun abiIShownTileNotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ShownTileNotification(ptr: COpaquePointer) : Inspectable(ptr) {
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIShownTileNotification_6(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x342d8988u, 0x5af2u, 0x481au, 0xa6a3f2fdc78de88euL)
    }
}

private fun abiITileFlyoutNotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileFlyoutNotification_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileFlyoutNotification_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileFlyoutNotificationFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TileFlyoutNotification(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: windows.data.xml.dom.XmlDocument?) : this(newTileFlyoutNotification0(content))
    val content: windows.data.xml.dom.XmlDocument? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileFlyoutNotification_6(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
    var expirationTime: windows.ui.notifications.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileFlyoutNotification_8(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiITileFlyoutNotification_7(ptr, q0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a53b261u, 0xc70cu, 0x42beu, 0xb2f3f42aa97d34e5uL)
    }
}

private fun newTileFlyoutNotification0(content: windows.data.xml.dom.XmlDocument?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiITileFlyoutNotificationFactory_6(factory("Windows.UI.Notifications.TileFlyoutNotification", guidOf(0xef556ff5u, 0x5226u, 0x4f2bu, 0xb27888a35dfe569fuL)), content?.ptr, out.ptr))
    out.value!!
}

object TileFlyoutTemplateType {
    const val TileFlyoutTemplate01: Int = 0
}

private fun abiITileFlyoutUpdateManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileFlyoutUpdateManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITileFlyoutUpdateManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITileFlyoutUpdateManagerStatics_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

class TileFlyoutUpdateManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun createTileFlyoutUpdaterForApplication(): windows.ui.notifications.TileFlyoutUpdater? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileFlyoutUpdateManagerStatics_6(factory("Windows.UI.Notifications.TileFlyoutUpdateManager", guidOf(0x4363b0bu, 0x1ac0u, 0x4b99u, 0x88e7ada83e953d48uL)), out.ptr))
            out.value?.let { windows.ui.notifications.TileFlyoutUpdater(it) }
        }
    
        fun createTileFlyoutUpdaterForApplication(applicationId: String): windows.ui.notifications.TileFlyoutUpdater? = memScoped {
            val h0 = hstringOf(applicationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileFlyoutUpdateManagerStatics_7(factory("Windows.UI.Notifications.TileFlyoutUpdateManager", guidOf(0x4363b0bu, 0x1ac0u, 0x4b99u, 0x88e7ada83e953d48uL)), h0, out.ptr))
            out.value?.let { windows.ui.notifications.TileFlyoutUpdater(it) }
        }
    
        fun createTileFlyoutUpdaterForSecondaryTile(tileId: String): windows.ui.notifications.TileFlyoutUpdater? = memScoped {
            val h0 = hstringOf(tileId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileFlyoutUpdateManagerStatics_8(factory("Windows.UI.Notifications.TileFlyoutUpdateManager", guidOf(0x4363b0bu, 0x1ac0u, 0x4b99u, 0x88e7ada83e953d48uL)), h0, out.ptr))
            out.value?.let { windows.ui.notifications.TileFlyoutUpdater(it) }
        }
    
        fun getTemplateContent(type: Int): windows.data.xml.dom.XmlDocument? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileFlyoutUpdateManagerStatics_9(factory("Windows.UI.Notifications.TileFlyoutUpdateManager", guidOf(0x4363b0bu, 0x1ac0u, 0x4b99u, 0x88e7ada83e953d48uL)), type, out.ptr))
            out.value?.let { windows.data.xml.dom.XmlDocument(it) }
        }
    
    }
}

private fun abiITileFlyoutUpdater_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileFlyoutUpdater_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITileFlyoutUpdater_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITileFlyoutUpdater_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiITileFlyoutUpdater_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITileFlyoutUpdater_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TileFlyoutUpdater(ptr: COpaquePointer) : Inspectable(ptr) {
    fun update(notification: windows.ui.notifications.TileFlyoutNotification?): Unit = memScoped {
        checkHresult(abiITileFlyoutUpdater_6(ptr, notification?.ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiITileFlyoutUpdater_7(ptr))
        Unit
    }
    fun startPeriodicUpdate(tileFlyoutContent: windows.foundation.Uri?, requestedInterval: Int): Unit = memScoped {
        checkHresult(abiITileFlyoutUpdater_8(ptr, tileFlyoutContent?.ptr, requestedInterval))
        Unit
    }
    fun startPeriodicUpdate(tileFlyoutContent: windows.foundation.Uri?, startTime: windows.foundation.DateTime, requestedInterval: Int): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        startTime.write(s1)
        checkHresult(abiITileFlyoutUpdater_9(ptr, tileFlyoutContent?.ptr, byValue(s1, 8L), requestedInterval))
        Unit
    }
    fun stopPeriodicUpdate(): Unit = memScoped {
        checkHresult(abiITileFlyoutUpdater_10(ptr))
        Unit
    }
    val setting: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITileFlyoutUpdater_11(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8d40c76au, 0xc465u, 0x4052u, 0xa7405c2654c1a089uL)
    }
}

private fun abiITileNotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileNotification_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileNotification_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileNotification_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileNotification_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileNotificationFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TileNotification(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: windows.data.xml.dom.XmlDocument?) : this(newTileNotification0(content))
    val content: windows.data.xml.dom.XmlDocument? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileNotification_6(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
    var expirationTime: windows.ui.notifications.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileNotification_8(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiITileNotification_7(ptr, q0))
        }
    var tag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileNotification_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiITileNotification_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xebaec8fau, 0x50ecu, 0x4c18u, 0xb4d03af02e5540abuL)
    }
}

private fun newTileNotification0(content: windows.data.xml.dom.XmlDocument?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiITileNotificationFactory_6(factory("Windows.UI.Notifications.TileNotification", guidOf(0xc6abdd6eu, 0x4928u, 0x46c8u, 0xbdbf81a047dea0d4uL)), content?.ptr, out.ptr))
    out.value!!
}

object TileTemplateType {
    const val TileSquareImage: Int = 0
    const val TileSquareBlock: Int = 1
    const val TileSquareText01: Int = 2
    const val TileSquareText02: Int = 3
    const val TileSquareText03: Int = 4
    const val TileSquareText04: Int = 5
    const val TileSquarePeekImageAndText01: Int = 6
    const val TileSquarePeekImageAndText02: Int = 7
    const val TileSquarePeekImageAndText03: Int = 8
    const val TileSquarePeekImageAndText04: Int = 9
    const val TileWideImage: Int = 10
    const val TileWideImageCollection: Int = 11
    const val TileWideImageAndText01: Int = 12
    const val TileWideImageAndText02: Int = 13
    const val TileWideBlockAndText01: Int = 14
    const val TileWideBlockAndText02: Int = 15
    const val TileWidePeekImageCollection01: Int = 16
    const val TileWidePeekImageCollection02: Int = 17
    const val TileWidePeekImageCollection03: Int = 18
    const val TileWidePeekImageCollection04: Int = 19
    const val TileWidePeekImageCollection05: Int = 20
    const val TileWidePeekImageCollection06: Int = 21
    const val TileWidePeekImageAndText01: Int = 22
    const val TileWidePeekImageAndText02: Int = 23
    const val TileWidePeekImage01: Int = 24
    const val TileWidePeekImage02: Int = 25
    const val TileWidePeekImage03: Int = 26
    const val TileWidePeekImage04: Int = 27
    const val TileWidePeekImage05: Int = 28
    const val TileWidePeekImage06: Int = 29
    const val TileWideSmallImageAndText01: Int = 30
    const val TileWideSmallImageAndText02: Int = 31
    const val TileWideSmallImageAndText03: Int = 32
    const val TileWideSmallImageAndText04: Int = 33
    const val TileWideSmallImageAndText05: Int = 34
    const val TileWideText01: Int = 35
    const val TileWideText02: Int = 36
    const val TileWideText03: Int = 37
    const val TileWideText04: Int = 38
    const val TileWideText05: Int = 39
    const val TileWideText06: Int = 40
    const val TileWideText07: Int = 41
    const val TileWideText08: Int = 42
    const val TileWideText09: Int = 43
    const val TileWideText10: Int = 44
    const val TileWideText11: Int = 45
    const val TileSquare150x150Image: Int = 0
    const val TileSquare150x150Block: Int = 1
    const val TileSquare150x150Text01: Int = 2
    const val TileSquare150x150Text02: Int = 3
    const val TileSquare150x150Text03: Int = 4
    const val TileSquare150x150Text04: Int = 5
    const val TileSquare150x150PeekImageAndText01: Int = 6
    const val TileSquare150x150PeekImageAndText02: Int = 7
    const val TileSquare150x150PeekImageAndText03: Int = 8
    const val TileSquare150x150PeekImageAndText04: Int = 9
    const val TileWide310x150Image: Int = 10
    const val TileWide310x150ImageCollection: Int = 11
    const val TileWide310x150ImageAndText01: Int = 12
    const val TileWide310x150ImageAndText02: Int = 13
    const val TileWide310x150BlockAndText01: Int = 14
    const val TileWide310x150BlockAndText02: Int = 15
    const val TileWide310x150PeekImageCollection01: Int = 16
    const val TileWide310x150PeekImageCollection02: Int = 17
    const val TileWide310x150PeekImageCollection03: Int = 18
    const val TileWide310x150PeekImageCollection04: Int = 19
    const val TileWide310x150PeekImageCollection05: Int = 20
    const val TileWide310x150PeekImageCollection06: Int = 21
    const val TileWide310x150PeekImageAndText01: Int = 22
    const val TileWide310x150PeekImageAndText02: Int = 23
    const val TileWide310x150PeekImage01: Int = 24
    const val TileWide310x150PeekImage02: Int = 25
    const val TileWide310x150PeekImage03: Int = 26
    const val TileWide310x150PeekImage04: Int = 27
    const val TileWide310x150PeekImage05: Int = 28
    const val TileWide310x150PeekImage06: Int = 29
    const val TileWide310x150SmallImageAndText01: Int = 30
    const val TileWide310x150SmallImageAndText02: Int = 31
    const val TileWide310x150SmallImageAndText03: Int = 32
    const val TileWide310x150SmallImageAndText04: Int = 33
    const val TileWide310x150SmallImageAndText05: Int = 34
    const val TileWide310x150Text01: Int = 35
    const val TileWide310x150Text02: Int = 36
    const val TileWide310x150Text03: Int = 37
    const val TileWide310x150Text04: Int = 38
    const val TileWide310x150Text05: Int = 39
    const val TileWide310x150Text06: Int = 40
    const val TileWide310x150Text07: Int = 41
    const val TileWide310x150Text08: Int = 42
    const val TileWide310x150Text09: Int = 43
    const val TileWide310x150Text10: Int = 44
    const val TileWide310x150Text11: Int = 45
    const val TileSquare310x310BlockAndText01: Int = 46
    const val TileSquare310x310BlockAndText02: Int = 47
    const val TileSquare310x310Image: Int = 48
    const val TileSquare310x310ImageAndText01: Int = 49
    const val TileSquare310x310ImageAndText02: Int = 50
    const val TileSquare310x310ImageAndTextOverlay01: Int = 51
    const val TileSquare310x310ImageAndTextOverlay02: Int = 52
    const val TileSquare310x310ImageAndTextOverlay03: Int = 53
    const val TileSquare310x310ImageCollectionAndText01: Int = 54
    const val TileSquare310x310ImageCollectionAndText02: Int = 55
    const val TileSquare310x310ImageCollection: Int = 56
    const val TileSquare310x310SmallImagesAndTextList01: Int = 57
    const val TileSquare310x310SmallImagesAndTextList02: Int = 58
    const val TileSquare310x310SmallImagesAndTextList03: Int = 59
    const val TileSquare310x310SmallImagesAndTextList04: Int = 60
    const val TileSquare310x310Text01: Int = 61
    const val TileSquare310x310Text02: Int = 62
    const val TileSquare310x310Text03: Int = 63
    const val TileSquare310x310Text04: Int = 64
    const val TileSquare310x310Text05: Int = 65
    const val TileSquare310x310Text06: Int = 66
    const val TileSquare310x310Text07: Int = 67
    const val TileSquare310x310Text08: Int = 68
    const val TileSquare310x310TextList01: Int = 69
    const val TileSquare310x310TextList02: Int = 70
    const val TileSquare310x310TextList03: Int = 71
    const val TileSquare310x310SmallImageAndText01: Int = 72
    const val TileSquare310x310SmallImagesAndTextList05: Int = 73
    const val TileSquare310x310Text09: Int = 74
    const val TileSquare71x71IconWithBadge: Int = 75
    const val TileSquare150x150IconWithBadge: Int = 76
    const val TileWide310x150IconWithBadgeAndText: Int = 77
    const val TileSquare71x71Image: Int = 78
    const val TileTall150x310Image: Int = 79
}

private fun abiITileUpdateManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileUpdateManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITileUpdateManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITileUpdateManagerStatics_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiITileUpdateManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TileUpdateManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun createTileUpdaterForApplication(): windows.ui.notifications.TileUpdater? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileUpdateManagerStatics_6(factory("Windows.UI.Notifications.TileUpdateManager", guidOf(0xda159e5du, 0x3ea9u, 0x4986u, 0x8d84b09d5e12276duL)), out.ptr))
            out.value?.let { windows.ui.notifications.TileUpdater(it) }
        }
    
        fun createTileUpdaterForApplication(applicationId: String): windows.ui.notifications.TileUpdater? = memScoped {
            val h0 = hstringOf(applicationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileUpdateManagerStatics_7(factory("Windows.UI.Notifications.TileUpdateManager", guidOf(0xda159e5du, 0x3ea9u, 0x4986u, 0x8d84b09d5e12276duL)), h0, out.ptr))
            out.value?.let { windows.ui.notifications.TileUpdater(it) }
        }
    
        fun createTileUpdaterForSecondaryTile(tileId: String): windows.ui.notifications.TileUpdater? = memScoped {
            val h0 = hstringOf(tileId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileUpdateManagerStatics_8(factory("Windows.UI.Notifications.TileUpdateManager", guidOf(0xda159e5du, 0x3ea9u, 0x4986u, 0x8d84b09d5e12276duL)), h0, out.ptr))
            out.value?.let { windows.ui.notifications.TileUpdater(it) }
        }
    
        fun getTemplateContent(type: Int): windows.data.xml.dom.XmlDocument? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileUpdateManagerStatics_9(factory("Windows.UI.Notifications.TileUpdateManager", guidOf(0xda159e5du, 0x3ea9u, 0x4986u, 0x8d84b09d5e12276duL)), type, out.ptr))
            out.value?.let { windows.data.xml.dom.XmlDocument(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.ui.notifications.TileUpdateManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITileUpdateManagerStatics2_6(factory("Windows.UI.Notifications.TileUpdateManager", guidOf(0x731c1ddcu, 0x8e14u, 0x4b7cu, 0xa34b9d22de76c84duL)), user?.ptr, out.ptr))
            out.value?.let { windows.ui.notifications.TileUpdateManagerForUser(it) }
        }
    
    }
}

private fun abiITileUpdateManagerForUser_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileUpdateManagerForUser_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITileUpdateManagerForUser_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITileUpdateManagerForUser_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TileUpdateManagerForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createTileUpdaterForApplicationForUser(): windows.ui.notifications.TileUpdater? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileUpdateManagerForUser_6(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.TileUpdater(it) }
    }
    fun createTileUpdaterForApplication(applicationId: String): windows.ui.notifications.TileUpdater? = memScoped {
        val h0 = hstringOf(applicationId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileUpdateManagerForUser_7(ptr, h0, out.ptr))
        out.value?.let { windows.ui.notifications.TileUpdater(it) }
    }
    fun createTileUpdaterForSecondaryTile(tileId: String): windows.ui.notifications.TileUpdater? = memScoped {
        val h0 = hstringOf(tileId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileUpdateManagerForUser_8(ptr, h0, out.ptr))
        out.value?.let { windows.ui.notifications.TileUpdater(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileUpdateManagerForUser_9(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x55141348u, 0x2ee2u, 0x4e2du, 0x9cc1216a20decc9fuL)
    }
}

private fun abiITileUpdater_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileUpdater_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiITileUpdater_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITileUpdater_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileUpdater_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileUpdater_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ScheduledTileNotification: CValue<GUID> get() = guidOf(0x4f729c64u, 0xa213u, 0x52e9u, 0xaf8b58adca3e597fuL)

class IVectorView_ScheduledTileNotification(ptr: COpaquePointer) : ComVector<windows.ui.notifications.ScheduledTileNotification?>(ptr) {
    override operator fun get(index: UInt): windows.ui.notifications.ScheduledTileNotification? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22656(ptr, index, out.ptr))
        out.value?.let { windows.ui.notifications.ScheduledTileNotification(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22657(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f729c64u, 0xa213u, 0x52e9u, 0xaf8b58adca3e597fuL)
    }
}

private fun abiITileUpdater_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITileUpdater_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITileUpdater_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiITileUpdater_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

val IID_IIterable_Uri: CValue<GUID> get() = guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)

val IID_IIterator_Uri: CValue<GUID> get() = guidOf(0x1c157d0fu, 0x5efeu, 0x5cecu, 0xbbd60c6ce9af07a5uL)

class IIterator_Uri(ptr: COpaquePointer) : ComIterator<windows.foundation.Uri?>(ptr) {
    override val current: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_22664(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_22665(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_22666(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1c157d0fu, 0x5efeu, 0x5cecu, 0xbbd60c6ce9af07a5uL)
    }
}

class IIterable_Uri(ptr: COpaquePointer) : ComIterable<windows.foundation.Uri?>(ptr) {
    override fun first(): windows.ui.notifications.IIterator_Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_22667(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IIterator_Uri(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)
    }
}

private fun abiITileUpdater_16(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiITileUpdater_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiITileUpdater2_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITileUpdater2_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiITileUpdater2_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class TileUpdater(ptr: COpaquePointer) : Inspectable(ptr) {
    fun update(notification: windows.ui.notifications.TileNotification?): Unit = memScoped {
        checkHresult(abiITileUpdater_6(ptr, notification?.ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiITileUpdater_7(ptr))
        Unit
    }
    fun enableNotificationQueue(enable: Boolean): Unit = memScoped {
        checkHresult(abiITileUpdater_8(ptr, (if (enable) 1 else 0).toUByte()))
        Unit
    }
    val setting: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITileUpdater_9(ptr, out.ptr))
        out.value
    }
    fun addToSchedule(scheduledTile: windows.ui.notifications.ScheduledTileNotification?): Unit = memScoped {
        checkHresult(abiITileUpdater_10(ptr, scheduledTile?.ptr))
        Unit
    }
    fun removeFromSchedule(scheduledTile: windows.ui.notifications.ScheduledTileNotification?): Unit = memScoped {
        checkHresult(abiITileUpdater_11(ptr, scheduledTile?.ptr))
        Unit
    }
    fun getScheduledTileNotifications(): windows.ui.notifications.IVectorView_ScheduledTileNotification? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITileUpdater_12(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IVectorView_ScheduledTileNotification(it) }
    }
    fun startPeriodicUpdate(tileContent: windows.foundation.Uri?, requestedInterval: Int): Unit = memScoped {
        checkHresult(abiITileUpdater_13(ptr, tileContent?.ptr, requestedInterval))
        Unit
    }
    fun startPeriodicUpdate(tileContent: windows.foundation.Uri?, startTime: windows.foundation.DateTime, requestedInterval: Int): Unit = memScoped {
        val s1 = allocArray<LongVar>(1)
        startTime.write(s1)
        checkHresult(abiITileUpdater_14(ptr, tileContent?.ptr, byValue(s1, 8L), requestedInterval))
        Unit
    }
    fun stopPeriodicUpdate(): Unit = memScoped {
        checkHresult(abiITileUpdater_15(ptr))
        Unit
    }
    fun startPeriodicUpdateBatch(tileContents: Inspectable?, requestedInterval: Int): Unit = memScoped {
        val q0 = tileContents?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
        checkHresult(abiITileUpdater_16(ptr, q0, requestedInterval))
        Unit
    }
    fun startPeriodicUpdateBatch(tileContents: Inspectable?, startTime: windows.foundation.DateTime, requestedInterval: Int): Unit = memScoped {
        val q0 = tileContents?.let { query(it.ptr, guidOf(0xb0d63b78u, 0x78adu, 0x5e31u, 0xb6d8e32a0e16c447uL)) }
        val s1 = allocArray<LongVar>(1)
        startTime.write(s1)
        checkHresult(abiITileUpdater_17(ptr, q0, byValue(s1, 8L), requestedInterval))
        Unit
    }
    fun enableNotificationQueueForSquare150x150(enable: Boolean): Unit = memScoped {
        checkHresult(abiITileUpdater2_6(query(this@TileUpdater.ptr, guidOf(0xa2266e12u, 0x15eeu, 0x43edu, 0x83f565b352bb1a84uL)), (if (enable) 1 else 0).toUByte()))
        Unit
    }
    fun enableNotificationQueueForWide310x150(enable: Boolean): Unit = memScoped {
        checkHresult(abiITileUpdater2_7(query(this@TileUpdater.ptr, guidOf(0xa2266e12u, 0x15eeu, 0x43edu, 0x83f565b352bb1a84uL)), (if (enable) 1 else 0).toUByte()))
        Unit
    }
    fun enableNotificationQueueForSquare310x310(enable: Boolean): Unit = memScoped {
        checkHresult(abiITileUpdater2_8(query(this@TileUpdater.ptr, guidOf(0xa2266e12u, 0x15eeu, 0x43edu, 0x83f565b352bb1a84uL)), (if (enable) 1 else 0).toUByte()))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x942a48bu, 0x1d91u, 0x44ecu, 0x9243c1e821c29a20uL)
    }
}

private fun abiIToastActivatedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastActivatedEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToastActivatedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val arguments: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastActivatedEventArgs_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val userInput: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastActivatedEventArgs2_6(query(this@ToastActivatedEventArgs.ptr, guidOf(0xab7da512u, 0xcc61u, 0x568eu, 0x81be304ac31038fauL)), out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe3bf92f3u, 0xc197u, 0x436fu, 0x82650625824f8dacuL)
    }
}

private fun abiIToastCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastCollection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastCollectionFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class ToastCollection(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(collectionId: String, displayName: String, launchArgs: String, iconUri: windows.foundation.Uri?) : this(newToastCollection0(collectionId, displayName, launchArgs, iconUri))
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastCollection_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastCollection_7(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIToastCollection_8(ptr, h0))
        }
    var launchArgs: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastCollection_9(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIToastCollection_10(ptr, h0))
        }
    var icon: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastCollection_11(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIToastCollection_12(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa8bc3b0u, 0xe0beu, 0x4858u, 0xbc2a89dfe0b32863uL)
    }
}

private fun newToastCollection0(collectionId: String, displayName: String, launchArgs: String, iconUri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h0 = hstringOf(collectionId)
    val h1 = hstringOf(displayName)
    val h2 = hstringOf(launchArgs)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIToastCollectionFactory_6(factory("Windows.UI.Notifications.ToastCollection", guidOf(0x164dd3d7u, 0x73c4u, 0x44f7u, 0xb4fffb6d4bf1f4c6uL)), h0, h1, h2, iconUri?.ptr, out.ptr))
    out.value!!
}

private fun abiIToastCollectionManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_IVectorView_ToastCollection: CValue<GUID> get() = guidOf(0x34d4fa14u, 0x252bu, 0x5cb4u, 0xa7da971ee5daec7cuL)

private fun abiIToastCollectionManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_ToastCollection(ptr: COpaquePointer) : ComVector<windows.ui.notifications.ToastCollection?>(ptr) {
    override operator fun get(index: UInt): windows.ui.notifications.ToastCollection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22656(ptr, index, out.ptr))
        out.value?.let { windows.ui.notifications.ToastCollection(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22657(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe09d090au, 0x12e2u, 0x569bu, 0xad29fb0dfb98a1dauL)
    }
}

val IID_IAsyncOperation_ToastCollection: CValue<GUID> get() = guidOf(0x9310ec47u, 0x9f0au, 0x5999u, 0x80c24b31e9f77e8euL)

private fun abiIToastCollectionManager_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIToastCollectionManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIToastCollectionManager_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastCollectionManager_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastCollectionManager_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToastCollectionManager(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun saveToastCollectionAsync(collection: windows.ui.notifications.ToastCollection?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastCollectionManager_6(ptr, collection?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun findAllToastCollectionsAsync(): windows.ui.notifications.IVectorView_ToastCollection? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastCollectionManager_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x4650e069u, 0x3052u, 0x530eu, 0xbc3893c411773b77uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.notifications.IVectorView_ToastCollection(it) }
            }
        }
    }
    suspend fun getToastCollectionAsync(collectionId: String): windows.ui.notifications.ToastCollection? {
        val operation = memScoped {
            val h0 = hstringOf(collectionId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastCollectionManager_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8d44ca1eu, 0x15d7u, 0x5bcbu, 0xb002384c87171c74uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.notifications.ToastCollection(it) }
            }
        }
    }
    suspend fun removeToastCollectionAsync(collectionId: String): Unit {
        val operation = memScoped {
            val h0 = hstringOf(collectionId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastCollectionManager_9(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun removeAllToastCollectionsAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastCollectionManager_10(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastCollectionManager_11(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    val appId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastCollectionManager_12(ptr, out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2a1821feu, 0x179du, 0x49bcu, 0xb79da527920d3665uL)
    }
}

object ToastDismissalReason {
    const val UserCanceled: Int = 0
    const val ApplicationHidden: Int = 1
    const val TimedOut: Int = 2
}

private fun abiIToastDismissedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToastDismissedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToastDismissedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f89d935u, 0xd9cbu, 0x4538u, 0xa0f0ffe7659938f8uL)
    }
}

private fun abiIToastFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToastFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val errorCode: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIToastFailedEventArgs_6(ptr, out))
        windows.foundation.HResult.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x35176862u, 0xcfd4u, 0x44f8u, 0xad64f500fd896c3buL)
    }
}

object ToastHistoryChangedType {
    const val Cleared: Int = 0
    const val Removed: Int = 1
    const val Expired: Int = 2
    const val Added: Int = 3
}

private fun abiIToastNotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification2_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIToastNotification3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification3_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIToastNotification3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification3_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification4_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification4_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification4_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification4_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIToastNotification6_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotification6_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIToastNotificationStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class ToastNotification(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(content: windows.data.xml.dom.XmlDocument?) : this(newToastNotification0(content))
    val content: windows.data.xml.dom.XmlDocument? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotification_6(ptr, out.ptr))
        out.value?.let { windows.data.xml.dom.XmlDocument(it) }
    }
    var expirationTime: windows.ui.notifications.IReference_DateTime?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotification_8(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IReference_DateTime(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)) }
            checkHresult(abiIToastNotification_7(ptr, q0))
        }
    fun onDismissed(handler: (windows.ui.notifications.ToastNotification?, windows.ui.notifications.ToastDismissedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x61c2402fu, 0xed0u, 0x5a18u, 0xab6959f4aa99a368uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.notifications.ToastNotification(it) }
            val p1 = lent(a1) { windows.ui.notifications.ToastDismissedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onActivated(handler: (windows.ui.notifications.ToastNotification?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 11, 12, delegate2(guidOf(0xab54de2du, 0x97d9u, 0x5528u, 0xb6ad105afe156530uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.notifications.ToastNotification(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onFailed(handler: (windows.ui.notifications.ToastNotification?, windows.ui.notifications.ToastFailedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 13, 14, delegate2(guidOf(0x95e3e803u, 0xc969u, 0x5e3au, 0x9753ea2ad22a9a33uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.notifications.ToastNotification(it) }
            val p1 = lent(a1) { windows.ui.notifications.ToastFailedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    var tag: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotification2_7(query(this@ToastNotification.ptr, guidOf(0x9dfb9fd1u, 0x143au, 0x490eu, 0x90bfb9fba7132de7uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIToastNotification2_6(query(this@ToastNotification.ptr, guidOf(0x9dfb9fd1u, 0x143au, 0x490eu, 0x90bfb9fba7132de7uL)), h0))
        }
    var group: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotification2_9(query(this@ToastNotification.ptr, guidOf(0x9dfb9fd1u, 0x143au, 0x490eu, 0x90bfb9fba7132de7uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIToastNotification2_8(query(this@ToastNotification.ptr, guidOf(0x9dfb9fd1u, 0x143au, 0x490eu, 0x90bfb9fba7132de7uL)), h0))
        }
    var suppressPopup: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIToastNotification2_11(query(this@ToastNotification.ptr, guidOf(0x9dfb9fd1u, 0x143au, 0x490eu, 0x90bfb9fba7132de7uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIToastNotification2_10(query(this@ToastNotification.ptr, guidOf(0x9dfb9fd1u, 0x143au, 0x490eu, 0x90bfb9fba7132de7uL)), (if (value) 1 else 0).toUByte()))
        }
    var notificationMirroring: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToastNotification3_6(query(this@ToastNotification.ptr, guidOf(0x31e8aed8u, 0x8141u, 0x4f99u, 0xbc0ac4ed21297d77uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIToastNotification3_7(query(this@ToastNotification.ptr, guidOf(0x31e8aed8u, 0x8141u, 0x4f99u, 0xbc0ac4ed21297d77uL)), value))
        }
    var remoteId: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotification3_8(query(this@ToastNotification.ptr, guidOf(0x31e8aed8u, 0x8141u, 0x4f99u, 0xbc0ac4ed21297d77uL)), out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIToastNotification3_9(query(this@ToastNotification.ptr, guidOf(0x31e8aed8u, 0x8141u, 0x4f99u, 0xbc0ac4ed21297d77uL)), h0))
        }
    var data: windows.ui.notifications.NotificationData?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotification4_6(query(this@ToastNotification.ptr, guidOf(0x15154935u, 0x28eau, 0x4727u, 0x88e9c58680e2d118uL)), out.ptr))
        out.value?.let { windows.ui.notifications.NotificationData(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIToastNotification4_7(query(this@ToastNotification.ptr, guidOf(0x15154935u, 0x28eau, 0x4727u, 0x88e9c58680e2d118uL)), value?.ptr))
        }
    var priority: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToastNotification4_8(query(this@ToastNotification.ptr, guidOf(0x15154935u, 0x28eau, 0x4727u, 0x88e9c58680e2d118uL)), out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIToastNotification4_9(query(this@ToastNotification.ptr, guidOf(0x15154935u, 0x28eau, 0x4727u, 0x88e9c58680e2d118uL)), value))
        }
    var expiresOnReboot: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIToastNotification6_6(query(this@ToastNotification.ptr, guidOf(0x43ebfe53u, 0x89aeu, 0x5c1eu, 0xa2793aecfe9b6f54uL)), out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIToastNotification6_7(query(this@ToastNotification.ptr, guidOf(0x43ebfe53u, 0x89aeu, 0x5c1eu, 0xa2793aecfe9b6f54uL)), (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x997e2675u, 0x59eu, 0x4e60u, 0x8b061760917c8b80uL)
        val isExpandableContentSupported: Boolean get() = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIToastNotificationStatics_6(factory("Windows.UI.Notifications.ToastNotification", guidOf(0x2aa8f213u, 0xd8c9u, 0x48feu, 0xb6414a63d69ce079uL)), out.ptr))
            out.value.toInt() != 0
        }
    
    }
}

private fun newToastNotification0(content: windows.data.xml.dom.XmlDocument?): COpaquePointer = memScoped {
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIToastNotificationFactory_6(factory("Windows.UI.Notifications.ToastNotification", guidOf(0x4124b20u, 0x82c6u, 0x4229u, 0xb109fd9ed4662b53uL)), content?.ptr, out.ptr))
    out.value!!
}

private fun abiIToastNotificationActionTriggerDetail_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationActionTriggerDetail_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToastNotificationActionTriggerDetail(ptr: COpaquePointer) : Inspectable(ptr) {
    val argument: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationActionTriggerDetail_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val userInput: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationActionTriggerDetail_7(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9445135au, 0x38f3u, 0x42f6u, 0x96aa7955b0f03da2uL)
    }
}

val IID_IVectorView_ToastNotification: CValue<GUID> get() = guidOf(0xa819f3deu, 0x60aau, 0x5159u, 0x8407f0a7fb1f6832uL)

class IVectorView_ToastNotification(ptr: COpaquePointer) : ComVector<windows.ui.notifications.ToastNotification?>(ptr) {
    override operator fun get(index: UInt): windows.ui.notifications.ToastNotification? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22656(ptr, index, out.ptr))
        out.value?.let { windows.ui.notifications.ToastNotification(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22657(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa819f3deu, 0x60aau, 0x5159u, 0x8407f0a7fb1f6832uL)
    }
}

private fun abiIToastNotificationHistory2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationHistory2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIToastNotificationHistory_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationHistory_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIToastNotificationHistory_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIToastNotificationHistory_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIToastNotificationHistory_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationHistory_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIToastNotificationHistory_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToastNotificationHistory(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getHistory(): windows.ui.notifications.IVectorView_ToastNotification? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationHistory2_6(query(this@ToastNotificationHistory.ptr, guidOf(0x3bc3d253u, 0x2f31u, 0x4092u, 0x91298ad5abf067dauL)), out.ptr))
        out.value?.let { windows.ui.notifications.IVectorView_ToastNotification(it) }
    }
    fun getHistory(applicationId: String): windows.ui.notifications.IVectorView_ToastNotification? = memScoped {
        val h0 = hstringOf(applicationId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationHistory2_7(query(this@ToastNotificationHistory.ptr, guidOf(0x3bc3d253u, 0x2f31u, 0x4092u, 0x91298ad5abf067dauL)), h0, out.ptr))
        out.value?.let { windows.ui.notifications.IVectorView_ToastNotification(it) }
    }
    fun removeGroup(group: String): Unit = memScoped {
        val h0 = hstringOf(group)
        checkHresult(abiIToastNotificationHistory_6(ptr, h0))
        Unit
    }
    fun removeGroup(group: String, applicationId: String): Unit = memScoped {
        val h0 = hstringOf(group)
        val h1 = hstringOf(applicationId)
        checkHresult(abiIToastNotificationHistory_7(ptr, h0, h1))
        Unit
    }
    fun remove(tag: String, group: String, applicationId: String): Unit = memScoped {
        val h0 = hstringOf(tag)
        val h1 = hstringOf(group)
        val h2 = hstringOf(applicationId)
        checkHresult(abiIToastNotificationHistory_8(ptr, h0, h1, h2))
        Unit
    }
    fun remove(tag: String, group: String): Unit = memScoped {
        val h0 = hstringOf(tag)
        val h1 = hstringOf(group)
        checkHresult(abiIToastNotificationHistory_9(ptr, h0, h1))
        Unit
    }
    fun remove(tag: String): Unit = memScoped {
        val h0 = hstringOf(tag)
        checkHresult(abiIToastNotificationHistory_10(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIToastNotificationHistory_11(ptr))
        Unit
    }
    fun clear(applicationId: String): Unit = memScoped {
        val h0 = hstringOf(applicationId)
        checkHresult(abiIToastNotificationHistory_12(ptr, h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5caddc63u, 0x1d3u, 0x4c97u, 0x986f0533483fee14uL)
    }
}

private fun abiIToastNotificationHistoryChangedTriggerDetail_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationHistoryChangedTriggerDetail2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToastNotificationHistoryChangedTriggerDetail(ptr: COpaquePointer) : Inspectable(ptr) {
    val changeType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToastNotificationHistoryChangedTriggerDetail_6(ptr, out.ptr))
        out.value
    }
    val collectionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationHistoryChangedTriggerDetail2_6(query(this@ToastNotificationHistoryChangedTriggerDetail.ptr, guidOf(0xb36e982u, 0xc871u, 0x49fbu, 0xbabb25bdbc4cc45buL)), out.ptr))
        takeHstring(out.value)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xdb037ffau, 0x68u, 0x412cu, 0x9c83267c37f65670uL)
    }
}

private fun abiIToastNotificationManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIToastNotificationManagerStatics_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIToastNotificationManagerStatics4_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIToastNotificationManagerStatics4_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIToastNotificationManagerStatics5_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToastNotificationManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val history: windows.ui.notifications.ToastNotificationHistory? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastNotificationManagerStatics2_6(factory("Windows.UI.Notifications.ToastNotificationManager", guidOf(0x7ab93c52u, 0xe48u, 0x4750u, 0xba9d1a4113981847uL)), out.ptr))
            out.value?.let { windows.ui.notifications.ToastNotificationHistory(it) }
        }
    
        fun createToastNotifier(): windows.ui.notifications.ToastNotifier? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastNotificationManagerStatics_6(factory("Windows.UI.Notifications.ToastNotificationManager", guidOf(0x50ac103fu, 0xd235u, 0x4598u, 0xbbef98fe4d1a3ad4uL)), out.ptr))
            out.value?.let { windows.ui.notifications.ToastNotifier(it) }
        }
    
        fun createToastNotifier(applicationId: String): windows.ui.notifications.ToastNotifier? = memScoped {
            val h0 = hstringOf(applicationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastNotificationManagerStatics_7(factory("Windows.UI.Notifications.ToastNotificationManager", guidOf(0x50ac103fu, 0xd235u, 0x4598u, 0xbbef98fe4d1a3ad4uL)), h0, out.ptr))
            out.value?.let { windows.ui.notifications.ToastNotifier(it) }
        }
    
        fun getTemplateContent(type: Int): windows.data.xml.dom.XmlDocument? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastNotificationManagerStatics_8(factory("Windows.UI.Notifications.ToastNotificationManager", guidOf(0x50ac103fu, 0xd235u, 0x4598u, 0xbbef98fe4d1a3ad4uL)), type, out.ptr))
            out.value?.let { windows.data.xml.dom.XmlDocument(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.ui.notifications.ToastNotificationManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastNotificationManagerStatics4_6(factory("Windows.UI.Notifications.ToastNotificationManager", guidOf(0x8f993fd3u, 0xe516u, 0x45fbu, 0x8130398e93fa52c3uL)), user?.ptr, out.ptr))
            out.value?.let { windows.ui.notifications.ToastNotificationManagerForUser(it) }
        }
    
        fun configureNotificationMirroring(value0: Int): Unit = memScoped {
            checkHresult(abiIToastNotificationManagerStatics4_7(factory("Windows.UI.Notifications.ToastNotificationManager", guidOf(0x8f993fd3u, 0xe516u, 0x45fbu, 0x8130398e93fa52c3uL)), value0))
            Unit
        }
    
        fun getDefault(): windows.ui.notifications.ToastNotificationManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastNotificationManagerStatics5_6(factory("Windows.UI.Notifications.ToastNotificationManager", guidOf(0xd6f5f569u, 0xd40du, 0x407cu, 0x898988cab42cfd14uL)), out.ptr))
            out.value?.let { windows.ui.notifications.ToastNotificationManagerForUser(it) }
        }
    
    }
}

private fun abiIToastNotificationManagerForUser_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationManagerForUser_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIToastNotificationManagerForUser_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationManagerForUser_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_ToastNotifier: CValue<GUID> get() = guidOf(0x2dddc10eu, 0x38e6u, 0x5655u, 0xadf3820e8fb14dccuL)

private fun abiIToastNotificationManagerForUser2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_ToastNotificationHistory: CValue<GUID> get() = guidOf(0x2a22fecbu, 0x4b96u, 0x551fu, 0xb7b9a7b5beecad05uL)

private fun abiIToastNotificationManagerForUser2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIToastNotificationManagerForUser2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotificationManagerForUser2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIToastNotificationManagerForUser3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class ToastNotificationManagerForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    fun createToastNotifier(): windows.ui.notifications.ToastNotifier? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationManagerForUser_6(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.ToastNotifier(it) }
    }
    fun createToastNotifier(applicationId: String): windows.ui.notifications.ToastNotifier? = memScoped {
        val h0 = hstringOf(applicationId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationManagerForUser_7(ptr, h0, out.ptr))
        out.value?.let { windows.ui.notifications.ToastNotifier(it) }
    }
    val history: windows.ui.notifications.ToastNotificationHistory? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationManagerForUser_8(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.ToastNotificationHistory(it) }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationManagerForUser_9(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    suspend fun getToastNotifierForToastCollectionIdAsync(collectionId: String): windows.ui.notifications.ToastNotifier? {
        val operation = memScoped {
            val h0 = hstringOf(collectionId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastNotificationManagerForUser2_6(query(this@ToastNotificationManagerForUser.ptr, guidOf(0x679c64b7u, 0x81abu, 0x42c2u, 0x8819c958767753f4uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xfde26ed7u, 0xbc37u, 0x5a7cu, 0xb3da3e41ac97bba4uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.notifications.ToastNotifier(it) }
            }
        }
    }
    suspend fun getHistoryForToastCollectionIdAsync(collectionId: String): windows.ui.notifications.ToastNotificationHistory? {
        val operation = memScoped {
            val h0 = hstringOf(collectionId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIToastNotificationManagerForUser2_7(query(this@ToastNotificationManagerForUser.ptr, guidOf(0x679c64b7u, 0x81abu, 0x42c2u, 0x8819c958767753f4uL)), h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xc661d5dau, 0x6762u, 0x5d93u, 0x9138e7dacd571056uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.notifications.ToastNotificationHistory(it) }
            }
        }
    }
    fun getToastCollectionManager(): windows.ui.notifications.ToastCollectionManager? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationManagerForUser2_8(query(this@ToastNotificationManagerForUser.ptr, guidOf(0x679c64b7u, 0x81abu, 0x42c2u, 0x8819c958767753f4uL)), out.ptr))
        out.value?.let { windows.ui.notifications.ToastCollectionManager(it) }
    }
    fun getToastCollectionManager(appId: String): windows.ui.notifications.ToastCollectionManager? = memScoped {
        val h0 = hstringOf(appId)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotificationManagerForUser2_9(query(this@ToastNotificationManagerForUser.ptr, guidOf(0x679c64b7u, 0x81abu, 0x42c2u, 0x8819c958767753f4uL)), h0, out.ptr))
        out.value?.let { windows.ui.notifications.ToastCollectionManager(it) }
    }
    val notificationMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToastNotificationManagerForUser3_6(query(this@ToastNotificationManagerForUser.ptr, guidOf(0x3efcb176u, 0x6cc1u, 0x56dcu, 0x973b251f7aacb1c5uL)), out.ptr))
        out.value
    }
    fun onNotificationModeChanged(handler: (windows.ui.notifications.ToastNotificationManagerForUser?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ToastNotificationManagerForUser.ptr, guidOf(0x3efcb176u, 0x6cc1u, 0x56dcu, 0x973b251f7aacb1c5uL)), 7, 8, delegate2(guidOf(0x821bdf6bu, 0x29au, 0x5299u, 0x93f33077b2ee5e33uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.notifications.ToastNotificationManagerForUser(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x79ab57f6u, 0x43feu, 0x487bu, 0x8a7f99567200ae94uL)
    }
}

object ToastNotificationMode {
    const val Unrestricted: Int = 0
    const val PriorityOnly: Int = 1
    const val AlarmsOnly: Int = 2
}

object ToastNotificationPriority {
    const val Default: Int = 0
    const val High: Int = 1
}

private fun abiIToastNotifier_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotifier_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotifier_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotifier_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotifier_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_ScheduledToastNotification: CValue<GUID> get() = guidOf(0xba0aff1fu, 0x6a8au, 0x5a7eu, 0xa9f7505b6266a436uL)

class IVectorView_ScheduledToastNotification(ptr: COpaquePointer) : ComVector<windows.ui.notifications.ScheduledToastNotification?>(ptr) {
    override operator fun get(index: UInt): windows.ui.notifications.ScheduledToastNotification? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22656(ptr, index, out.ptr))
        out.value?.let { windows.ui.notifications.ScheduledToastNotification(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22657(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba0aff1fu, 0x6a8au, 0x5a7eu, 0xa9f7505b6266a436uL)
    }
}

private fun abiIToastNotifier_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIToastNotifier2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIToastNotifier2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class ToastNotifier(ptr: COpaquePointer) : Inspectable(ptr) {
    fun show(notification: windows.ui.notifications.ToastNotification?): Unit = memScoped {
        checkHresult(abiIToastNotifier_6(ptr, notification?.ptr))
        Unit
    }
    fun hide(notification: windows.ui.notifications.ToastNotification?): Unit = memScoped {
        checkHresult(abiIToastNotifier_7(ptr, notification?.ptr))
        Unit
    }
    val setting: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIToastNotifier_8(ptr, out.ptr))
        out.value
    }
    fun addToSchedule(scheduledToast: windows.ui.notifications.ScheduledToastNotification?): Unit = memScoped {
        checkHresult(abiIToastNotifier_9(ptr, scheduledToast?.ptr))
        Unit
    }
    fun removeFromSchedule(scheduledToast: windows.ui.notifications.ScheduledToastNotification?): Unit = memScoped {
        checkHresult(abiIToastNotifier_10(ptr, scheduledToast?.ptr))
        Unit
    }
    fun getScheduledToastNotifications(): windows.ui.notifications.IVectorView_ScheduledToastNotification? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIToastNotifier_11(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.IVectorView_ScheduledToastNotification(it) }
    }
    fun update(data: windows.ui.notifications.NotificationData?, tag: String, group: String): Int = memScoped {
        val h1 = hstringOf(tag)
        val h2 = hstringOf(group)
        val out = alloc<IntVar>()
        checkHresult(abiIToastNotifier2_6(query(this@ToastNotifier.ptr, guidOf(0x354389c6u, 0x7c01u, 0x4bd5u, 0x9c20604340cd2b74uL)), data?.ptr, h1, h2, out.ptr))
        out.value
    }
    fun update(data: windows.ui.notifications.NotificationData?, tag: String): Int = memScoped {
        val h1 = hstringOf(tag)
        val out = alloc<IntVar>()
        checkHresult(abiIToastNotifier2_7(query(this@ToastNotifier.ptr, guidOf(0x354389c6u, 0x7c01u, 0x4bd5u, 0x9c20604340cd2b74uL)), data?.ptr, h1, out.ptr))
        out.value
    }
    fun onScheduledToastNotificationShowing(handler: (windows.ui.notifications.ToastNotifier?, windows.ui.notifications.ScheduledToastNotificationShowingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@ToastNotifier.ptr, guidOf(0xae75a04au, 0x3b0cu, 0x51adu, 0xb7e8b08ab6052549uL)), 6, 7, delegate2(guidOf(0xb1bb0cabu, 0xf8b9u, 0x5909u, 0xa872ef29e05a8c7auL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.notifications.ToastNotifier(it) }
            val p1 = lent(a1) { windows.ui.notifications.ScheduledToastNotificationShowingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75927b93u, 0x3f3u, 0x41ecu, 0x91d36e5bac1b38e7uL)
    }
}

object ToastTemplateType {
    const val ToastImageAndText01: Int = 0
    const val ToastImageAndText02: Int = 1
    const val ToastImageAndText03: Int = 2
    const val ToastImageAndText04: Int = 3
    const val ToastText01: Int = 4
    const val ToastText02: Int = 5
    const val ToastText03: Int = 6
    const val ToastText04: Int = 7
}

private fun abiIUserNotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserNotification_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserNotification_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserNotification_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserNotification(ptr: COpaquePointer) : Inspectable(ptr) {
    val notification: windows.ui.notifications.Notification? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserNotification_6(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.Notification(it) }
    }
    val appInfo: windows.applicationmodel.AppInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserNotification_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.AppInfo(it) }
    }
    val id: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUserNotification_8(ptr, out.ptr))
        out.value
    }
    val creationTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIUserNotification_9(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xadf7e52fu, 0x4e53u, 0x42d5u, 0x9c33eb5ea515b23euL)
    }
}

private fun abiIUserNotificationChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserNotificationChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserNotificationChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val changeKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserNotificationChangedEventArgs_6(ptr, out.ptr))
        out.value
    }
    val userNotificationId: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIUserNotificationChangedEventArgs_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6bd6839u, 0x79cfu, 0x4b25u, 0x82c00ce1eef81f8cuL)
    }
}

object UserNotificationChangedKind {
    const val Added: Int = 0
    const val Removed: Int = 1
}

