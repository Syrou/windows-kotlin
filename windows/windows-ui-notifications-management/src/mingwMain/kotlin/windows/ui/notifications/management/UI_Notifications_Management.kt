@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.notifications.management

import kotlinx.cinterop.*
import windows.runtime.*

val IID_IAsyncOperation_UserNotificationListenerAccessStatus: CValue<GUID> get() = guidOf(0xfbad8c7u, 0x86fu, 0x5bf9u, 0x81e28d79e7184803uL)

private fun abiIUserNotificationListener_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIUserNotificationListener_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_IVectorView_UserNotification: CValue<GUID> get() = guidOf(0xbf7f3d3cu, 0x230fu, 0x54eau, 0xad740cf6c55cd8d1uL)

private fun abiIUserNotificationListener_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_6_22847(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_22848(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_UserNotification(ptr: COpaquePointer) : ComVector<windows.ui.notifications.UserNotification?>(ptr) {
    override operator fun get(index: UInt): windows.ui.notifications.UserNotification? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_22847(ptr, index, out.ptr))
        out.value?.let { windows.ui.notifications.UserNotification(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_22848(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5a08f98cu, 0x8e45u, 0x5705u, 0xaf54f5418e598392uL)
    }
}

private fun abiIUserNotificationListener_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIUserNotificationListener_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIUserNotificationListener_13(self: COpaquePointer?, a0: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUserNotificationListenerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UserNotificationListener(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun requestAccessAsync(): Int {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserNotificationListener_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf09e843au, 0x13cbu, 0x559bu, 0xa9fc015722c2cd57uL)) { op ->
            memScoped {
                val out = alloc<IntVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value
            }
        }
    }
    fun getAccessStatus(): Int = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIUserNotificationListener_7(ptr, out.ptr))
        out.value
    }
    fun onNotificationChanged(handler: (windows.ui.notifications.management.UserNotificationListener?, windows.ui.notifications.UserNotificationChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0x10242902u, 0xb897u, 0x5507u, 0x99222c0a7d34464duL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.notifications.management.UserNotificationListener(it) }
            val p1 = lent(a1) { windows.ui.notifications.UserNotificationChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    suspend fun getNotificationsAsync(kinds: UInt): windows.ui.notifications.management.IVectorView_UserNotification? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserNotificationListener_10(ptr, kinds, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x9e42ed08u, 0x45b3u, 0x5643u, 0xb5c7b216f5781594uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.ui.notifications.management.IVectorView_UserNotification(it) }
            }
        }
    }
    fun getNotification(notificationId: UInt): windows.ui.notifications.UserNotification? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIUserNotificationListener_11(ptr, notificationId, out.ptr))
        out.value?.let { windows.ui.notifications.UserNotification(it) }
    }
    fun clearNotifications(): Unit = memScoped {
        checkHresult(abiIUserNotificationListener_12(ptr))
        Unit
    }
    fun removeNotification(notificationId: UInt): Unit = memScoped {
        checkHresult(abiIUserNotificationListener_13(ptr, notificationId))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x62553e41u, 0x8a06u, 0x4cefu, 0x82156033a5be4b03uL)
        val current: windows.ui.notifications.management.UserNotificationListener? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIUserNotificationListenerStatics_6(factory("Windows.UI.Notifications.Management.UserNotificationListener", guidOf(0xff6123cfu, 0x4386u, 0x4aa3u, 0xb73db804e5b63b23uL)), out.ptr))
            out.value?.let { windows.ui.notifications.management.UserNotificationListener(it) }
        }
    
    }
}

object UserNotificationListenerAccessStatus {
    const val Unspecified: Int = 0
    const val Allowed: Int = 1
    const val Denied: Int = 2
}

