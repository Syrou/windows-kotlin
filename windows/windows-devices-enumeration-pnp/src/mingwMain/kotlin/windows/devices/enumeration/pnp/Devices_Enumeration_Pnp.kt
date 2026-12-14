@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.enumeration.pnp

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPnpObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPnpObject_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_Object: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)

private fun abiIMapView_2_6_5833(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_5834(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_5835(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_Object(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): Inspectable? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_5833(ptr, h0, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_5834(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_5835(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbb78502au, 0xf79du, 0x54fau, 0x92c990c5039fdf7euL)
    }
}

private fun abiIPnpObject_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPnpObject_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_5838(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_5839(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_5840(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_5838(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_5839(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_5840(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_5841(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.devices.enumeration.pnp.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_5841(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.pnp.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

val IID_IAsyncOperation_PnpObject: CValue<GUID> get() = guidOf(0x22b0fb93u, 0x30e6u, 0x501au, 0xbd3b9fa3063e9c16uL)

private fun abiIPnpObjectStatics_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

val IID_IAsyncOperation_PnpObjectCollection: CValue<GUID> get() = guidOf(0xf383c2ccu, 0xf326u, 0x5bbeu, 0x95d1cbc24714ef86uL)

private fun abiIPnpObjectStatics_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIPnpObjectStatics_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIPnpObjectStatics_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIPnpObjectStatics_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

class PnpObject(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPnpObject_6(ptr, out.ptr))
        out.value
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPnpObject_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.devices.enumeration.pnp.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPnpObject_8(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.pnp.IMapView_String_Object(it) }
    }
    fun update(updateInfo: windows.devices.enumeration.pnp.PnpObjectUpdate?): Unit = memScoped {
        checkHresult(abiIPnpObject_9(ptr, updateInfo?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x95c66258u, 0x733bu, 0x4a8fu, 0x93a3db078ac870c1uL)
        suspend fun createFromIdAsync(type: Int, id: String, requestedProperties: Inspectable?): windows.devices.enumeration.pnp.PnpObject? {
            val operation = memScoped {
                val h1 = hstringOf(id)
                val q2 = requestedProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPnpObjectStatics_6(factory("Windows.Devices.Enumeration.Pnp.PnpObject", guidOf(0xb3c32a3du, 0xd168u, 0x4660u, 0xbbf3a733b14b6e01uL)), type, h1, q2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x9d615463u, 0x6879u, 0x521fu, 0x8e97e66d3ddbc95euL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.pnp.PnpObject(it) }
                }
            }
        }
    
        suspend fun findAllAsync(type: Int, requestedProperties: Inspectable?): windows.devices.enumeration.pnp.PnpObjectCollection? {
            val operation = memScoped {
                val q1 = requestedProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPnpObjectStatics_7(factory("Windows.Devices.Enumeration.Pnp.PnpObject", guidOf(0xb3c32a3du, 0xd168u, 0x4660u, 0xbbf3a733b14b6e01uL)), type, q1, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x811d834cu, 0xa15eu, 0x5522u, 0xb7f4e53004fc58ffuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.pnp.PnpObjectCollection(it) }
                }
            }
        }
    
        suspend fun findAllAsync(type: Int, requestedProperties: Inspectable?, aqsFilter: String): windows.devices.enumeration.pnp.PnpObjectCollection? {
            val operation = memScoped {
                val q1 = requestedProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
                val h2 = hstringOf(aqsFilter)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIPnpObjectStatics_8(factory("Windows.Devices.Enumeration.Pnp.PnpObject", guidOf(0xb3c32a3du, 0xd168u, 0x4660u, 0xbbf3a733b14b6e01uL)), type, q1, h2, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x811d834cu, 0xa15eu, 0x5522u, 0xb7f4e53004fc58ffuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.devices.enumeration.pnp.PnpObjectCollection(it) }
                }
            }
        }
    
        fun createWatcher(type: Int, requestedProperties: Inspectable?): windows.devices.enumeration.pnp.PnpObjectWatcher? = memScoped {
            val q1 = requestedProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPnpObjectStatics_9(factory("Windows.Devices.Enumeration.Pnp.PnpObject", guidOf(0xb3c32a3du, 0xd168u, 0x4660u, 0xbbf3a733b14b6e01uL)), type, q1, out.ptr))
            out.value?.let { windows.devices.enumeration.pnp.PnpObjectWatcher(it) }
        }
    
        fun createWatcher(type: Int, requestedProperties: Inspectable?, aqsFilter: String): windows.devices.enumeration.pnp.PnpObjectWatcher? = memScoped {
            val q1 = requestedProperties?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val h2 = hstringOf(aqsFilter)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPnpObjectStatics_10(factory("Windows.Devices.Enumeration.Pnp.PnpObject", guidOf(0xb3c32a3du, 0xd168u, 0x4660u, 0xbbf3a733b14b6e01uL)), type, q1, h2, out.ptr))
            out.value?.let { windows.devices.enumeration.pnp.PnpObjectWatcher(it) }
        }
    
    }
}

private fun abiIVectorView_1_6_5847(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_5848(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterator_PnpObject: CValue<GUID> get() = guidOf(0x6bb6d2f1u, 0xb5fbu, 0x57f0u, 0x8251f20cde5a6871uL)

class IIterator_PnpObject(ptr: COpaquePointer) : ComIterator<windows.devices.enumeration.pnp.PnpObject?>(ptr) {
    override val current: windows.devices.enumeration.pnp.PnpObject? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_5838(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.pnp.PnpObject(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_5839(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_5840(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6bb6d2f1u, 0xb5fbu, 0x57f0u, 0x8251f20cde5a6871uL)
    }
}

class PnpObjectCollection(ptr: COpaquePointer) : ComVector<windows.devices.enumeration.pnp.PnpObject?>(ptr) {
    override operator fun get(index: UInt): windows.devices.enumeration.pnp.PnpObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_5847(ptr, index, out.ptr))
        out.value?.let { windows.devices.enumeration.pnp.PnpObject(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_5848(ptr, out.ptr))
        out.value
    }
    fun first(): windows.devices.enumeration.pnp.IIterator_PnpObject? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_5841(query(this@PnpObjectCollection.ptr, guidOf(0x30b50092u, 0x36eeu, 0x53ffu, 0x9450029004436c60uL)), out.ptr))
        out.value?.let { windows.devices.enumeration.pnp.IIterator_PnpObject(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcce5a798u, 0xd269u, 0x5fceu, 0x99ceef0ae3cd0569uL)
    }
}

object PnpObjectType {
    const val Unknown: Int = 0
    const val DeviceInterface: Int = 1
    const val DeviceContainer: Int = 2
    const val Device: Int = 3
    const val DeviceInterfaceClass: Int = 4
    const val AssociationEndpoint: Int = 5
    const val AssociationEndpointContainer: Int = 6
    const val AssociationEndpointService: Int = 7
    const val DevicePanel: Int = 8
    const val AssociationEndpointProtocol: Int = 9
}

private fun abiIPnpObjectUpdate_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPnpObjectUpdate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPnpObjectUpdate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PnpObjectUpdate(ptr: COpaquePointer) : Inspectable(ptr) {
    val type: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPnpObjectUpdate_6(ptr, out.ptr))
        out.value
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPnpObjectUpdate_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.devices.enumeration.pnp.IMapView_String_Object? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPnpObjectUpdate_8(ptr, out.ptr))
        out.value?.let { windows.devices.enumeration.pnp.IMapView_String_Object(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6f59e812u, 0x1eu, 0x4844u, 0xbcc6432886856a17uL)
    }
}

private fun abiIPnpObjectWatcher_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPnpObjectWatcher_17(self: COpaquePointer?): Int = method(self, 17).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPnpObjectWatcher_18(self: COpaquePointer?): Int = method(self, 18).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class PnpObjectWatcher(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onAdded(handler: (windows.devices.enumeration.pnp.PnpObjectWatcher?, windows.devices.enumeration.pnp.PnpObject?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xd578eed2u, 0x58e5u, 0x5825u, 0x8af212f89387b656uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.pnp.PnpObjectWatcher(it) }
            val p1 = lent(a1) { windows.devices.enumeration.pnp.PnpObject(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onUpdated(handler: (windows.devices.enumeration.pnp.PnpObjectWatcher?, windows.devices.enumeration.pnp.PnpObjectUpdate?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xaf8f929du, 0x8058u, 0x5c38u, 0xa3d830aa7a08b588uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.pnp.PnpObjectWatcher(it) }
            val p1 = lent(a1) { windows.devices.enumeration.pnp.PnpObjectUpdate(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onRemoved(handler: (windows.devices.enumeration.pnp.PnpObjectWatcher?, windows.devices.enumeration.pnp.PnpObjectUpdate?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0xaf8f929du, 0x8058u, 0x5c38u, 0xa3d830aa7a08b588uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.pnp.PnpObjectWatcher(it) }
            val p1 = lent(a1) { windows.devices.enumeration.pnp.PnpObjectUpdate(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onEnumerationCompleted(handler: (windows.devices.enumeration.pnp.PnpObjectWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0x2ee2b4c9u, 0xb696u, 0x5eccu, 0xb29bf1e0ef5fe1f7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.pnp.PnpObjectWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStopped(handler: (windows.devices.enumeration.pnp.PnpObjectWatcher?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x2ee2b4c9u, 0xb696u, 0x5eccu, 0xb29bf1e0ef5fe1f7uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.devices.enumeration.pnp.PnpObjectWatcher(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    val status: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPnpObjectWatcher_16(ptr, out.ptr))
        out.value
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPnpObjectWatcher_17(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIPnpObjectWatcher_18(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x83c95ca8u, 0x4772u, 0x4a7au, 0xaca8e48c42a89c44uL)
    }
}

