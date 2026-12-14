@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.networking.pushnotifications

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPushNotificationChannel_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationChannel_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationChannel_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PushNotificationChannel(ptr: COpaquePointer) : Inspectable(ptr) {
    val uri: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPushNotificationChannel_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val expirationTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPushNotificationChannel_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIPushNotificationChannel_8(ptr))
        Unit
    }
    fun onPushNotificationReceived(handler: (windows.networking.pushnotifications.PushNotificationChannel?, windows.networking.pushnotifications.PushNotificationReceivedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 9, 10, delegate2(guidOf(0x55fa217du, 0x1fc3u, 0x5863u, 0xb9807094d4379694uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.networking.pushnotifications.PushNotificationChannel(it) }
            val p1 = lent(a1) { windows.networking.pushnotifications.PushNotificationReceivedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b28102eu, 0xef0bu, 0x4f39u, 0x9b8aa3c194de7081uL)
    }
}

private fun abiIPushNotificationChannelManagerStatics3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationChannelManagerStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_PushNotificationChannel: CValue<GUID> get() = guidOf(0x70945a09u, 0x331au, 0x5e40u, 0xb85466b7a3233babuL)

private fun abiIPushNotificationChannelManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationChannelManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPushNotificationChannelManagerStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PushNotificationChannelManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun getDefault(): windows.networking.pushnotifications.PushNotificationChannelManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPushNotificationChannelManagerStatics3_6(factory("Windows.Networking.PushNotifications.PushNotificationChannelManager", guidOf(0x4701fefeu, 0xedeu, 0x4a3fu, 0xae78bfa471496925uL)), out.ptr))
            out.value?.let { windows.networking.pushnotifications.PushNotificationChannelManagerForUser(it) }
        }
    
        fun getForUser(user: windows.system.User?): windows.networking.pushnotifications.PushNotificationChannelManagerForUser? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPushNotificationChannelManagerStatics2_6(factory("Windows.Networking.PushNotifications.PushNotificationChannelManager", guidOf(0xb444a65du, 0xa7e9u, 0x4b28u, 0x950ef375a907f9dfuL)), user?.ptr, out.ptr))
            out.value?.let { windows.networking.pushnotifications.PushNotificationChannelManagerForUser(it) }
        }
    
        suspend fun createPushNotificationChannelForApplicationAsync(): windows.networking.pushnotifications.PushNotificationChannel? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPushNotificationChannelManagerStatics_6(factory("Windows.Networking.PushNotifications.PushNotificationChannelManager", guidOf(0x8baf9b65u, 0x77a1u, 0x4588u, 0xbd19861529a9dcf0uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcf7c902fu, 0xf0du, 0x5b22u, 0x90b185141b5816cduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.pushnotifications.PushNotificationChannel(it) }
                }
            }
        }
    
        suspend fun createPushNotificationChannelForApplicationAsync(applicationId: String): windows.networking.pushnotifications.PushNotificationChannel? {
            val operation = memScoped {
                val h0 = hstringOf(applicationId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPushNotificationChannelManagerStatics_7(factory("Windows.Networking.PushNotifications.PushNotificationChannelManager", guidOf(0x8baf9b65u, 0x77a1u, 0x4588u, 0xbd19861529a9dcf0uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcf7c902fu, 0xf0du, 0x5b22u, 0x90b185141b5816cduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.pushnotifications.PushNotificationChannel(it) }
                }
            }
        }
    
        suspend fun createPushNotificationChannelForSecondaryTileAsync(tileId: String): windows.networking.pushnotifications.PushNotificationChannel? {
            val operation = memScoped {
                val h0 = hstringOf(tileId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPushNotificationChannelManagerStatics_8(factory("Windows.Networking.PushNotifications.PushNotificationChannelManager", guidOf(0x8baf9b65u, 0x77a1u, 0x4588u, 0xbd19861529a9dcf0uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xcf7c902fu, 0xf0du, 0x5b22u, 0x90b185141b5816cduL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.networking.pushnotifications.PushNotificationChannel(it) }
                }
            }
        }
    
        fun onChannelsRevoked(handler: (Inspectable?, windows.networking.pushnotifications.PushNotificationChannelsRevokedEventArgs?) -> Unit): AutoCloseable = memScoped {
            subscribe(factory("Windows.Networking.PushNotifications.PushNotificationChannelManager", guidOf(0xbc540efbu, 0x7820u, 0x5a5bu, 0x9c01b4757f774025uL)), 6, 7, delegate2(guidOf(0x7d4309e7u, 0xb3cau, 0x5fdeu, 0x9b37be323adb370fuL)) { a0, a1 ->
                val p0 = lent(a0) { Inspectable(it) }
                val p1 = lent(a1) { windows.networking.pushnotifications.PushNotificationChannelsRevokedEventArgs(it) }
                handler(p0, p1)
                p0?.release()
                p1?.release()
            })
        }
    
    }
}

private fun abiIPushNotificationChannelManagerForUser_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationChannelManagerForUser_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPushNotificationChannelManagerForUser_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPushNotificationChannelManagerForUser_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationChannelManagerForUser2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIPushNotificationChannelManagerForUser2_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class PushNotificationChannelManagerForUser(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun createPushNotificationChannelForApplicationAsync(): windows.networking.pushnotifications.PushNotificationChannel? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPushNotificationChannelManagerForUser_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcf7c902fu, 0xf0du, 0x5b22u, 0x90b185141b5816cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.pushnotifications.PushNotificationChannel(it) }
            }
        }
    }
    suspend fun createPushNotificationChannelForApplicationAsync(applicationId: String): windows.networking.pushnotifications.PushNotificationChannel? {
        val operation = memScoped {
            val h0 = hstringOf(applicationId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPushNotificationChannelManagerForUser_7(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcf7c902fu, 0xf0du, 0x5b22u, 0x90b185141b5816cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.pushnotifications.PushNotificationChannel(it) }
            }
        }
    }
    suspend fun createPushNotificationChannelForSecondaryTileAsync(tileId: String): windows.networking.pushnotifications.PushNotificationChannel? {
        val operation = memScoped {
            val h0 = hstringOf(tileId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPushNotificationChannelManagerForUser_8(ptr, h0, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcf7c902fu, 0xf0du, 0x5b22u, 0x90b185141b5816cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.pushnotifications.PushNotificationChannel(it) }
            }
        }
    }
    val user: windows.system.User? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPushNotificationChannelManagerForUser_9(ptr, out.ptr))
        out.value?.let { windows.system.User(it) }
    }
    suspend fun createRawPushNotificationChannelWithAlternateKeyForApplicationAsync(appServerKey: Inspectable?, channelId: String): windows.networking.pushnotifications.PushNotificationChannel? {
        val operation = memScoped {
            val q0 = appServerKey?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val h1 = hstringOf(channelId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPushNotificationChannelManagerForUser2_6(query(this@PushNotificationChannelManagerForUser.ptr, guidOf(0xc38b066au, 0x7cc1u, 0x4dacu, 0x87fdbe6e920414a4uL)), q0, h1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcf7c902fu, 0xf0du, 0x5b22u, 0x90b185141b5816cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.pushnotifications.PushNotificationChannel(it) }
            }
        }
    }
    suspend fun createRawPushNotificationChannelWithAlternateKeyForApplicationAsync(appServerKey: Inspectable?, channelId: String, appId: String): windows.networking.pushnotifications.PushNotificationChannel? {
        val operation = memScoped {
            val q0 = appServerKey?.let { query(it.ptr, guidOf(0x905a0fe0u, 0xbc53u, 0x11dfu, 0x8c49001e4fc686dauL)) }
            val h1 = hstringOf(channelId)
            val h2 = hstringOf(appId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPushNotificationChannelManagerForUser2_7(query(this@PushNotificationChannelManagerForUser.ptr, guidOf(0xc38b066au, 0x7cc1u, 0x4dacu, 0x87fdbe6e920414a4uL)), q0, h1, h2, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xcf7c902fu, 0xf0du, 0x5b22u, 0x90b185141b5816cduL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.networking.pushnotifications.PushNotificationChannel(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4c45704u, 0x1182u, 0x42c7u, 0x8890f563c4890dc4uL)
    }
}

class PushNotificationChannelsRevokedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20e1a24cu, 0x1a34u, 0x5bebu, 0xaae240c232c8c140uL)
    }
}

private fun abiIPushNotificationReceivedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationReceivedEventArgs_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIPushNotificationReceivedEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationReceivedEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationReceivedEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationReceivedEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPushNotificationReceivedEventArgs_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PushNotificationReceivedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var cancel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPushNotificationReceivedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPushNotificationReceivedEventArgs_6(ptr, (if (value) 1 else 0).toUByte()))
        }
    val notificationType: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPushNotificationReceivedEventArgs_8(ptr, out.ptr))
        out.value
    }
    val toastNotification: windows.ui.notifications.ToastNotification? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPushNotificationReceivedEventArgs_9(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.ToastNotification(it) }
    }
    val tileNotification: windows.ui.notifications.TileNotification? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPushNotificationReceivedEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.TileNotification(it) }
    }
    val badgeNotification: windows.ui.notifications.BadgeNotification? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPushNotificationReceivedEventArgs_11(ptr, out.ptr))
        out.value?.let { windows.ui.notifications.BadgeNotification(it) }
    }
    val rawNotification: windows.networking.pushnotifications.RawNotification? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPushNotificationReceivedEventArgs_12(ptr, out.ptr))
        out.value?.let { windows.networking.pushnotifications.RawNotification(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd1065e0cu, 0x36cdu, 0x484cu, 0xb9350a99b753cf00uL)
    }
}

object PushNotificationType {
    const val Toast: Int = 0
    const val Tile: Int = 1
    const val Badge: Int = 2
    const val Raw: Int = 3
    const val TileFlyout: Int = 4
}

private fun abiIRawNotification_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

private fun abiIMapView_2_6_16229(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_16230(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_16231(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_16229(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_16230(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_16231(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIRawNotification2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawNotification2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRawNotification3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class RawNotification(ptr: COpaquePointer) : Inspectable(ptr) {
    val content: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRawNotification_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val headers: windows.networking.pushnotifications.IMapView_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRawNotification2_6(query(this@RawNotification.ptr, guidOf(0xe6d0cf19u, 0xc6fu, 0x4cddu, 0x9424eec5be014d26uL)), out.ptr))
        out.value?.let { windows.networking.pushnotifications.IMapView_String_String(it) }
    }
    val channelId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRawNotification2_7(query(this@RawNotification.ptr, guidOf(0xe6d0cf19u, 0xc6fu, 0x4cddu, 0x9424eec5be014d26uL)), out.ptr))
        takeHstring(out.value)
    }
    val contentBytes: windows.storage.streams.IBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIRawNotification3_6(query(this@RawNotification.ptr, guidOf(0x62737ddeu, 0x8a73u, 0x424cu, 0xab445635f40a96e5uL)), out.ptr))
        out.value?.let { windows.storage.streams.IBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1a227281u, 0x3b79u, 0x42acu, 0x996322ab00d4f0b7uL)
    }
}

