@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.devices.perception.provider

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIPerceptionFrameProvider_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProvider_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProvider_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProvider_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPerceptionFrameProvider_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPerceptionFrameProvider_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IPerceptionFrameProvider(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameProviderInfo: windows.devices.perception.provider.PerceptionFrameProviderInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrameProvider_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.provider.PerceptionFrameProviderInfo(it) }
    }
    val available: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionFrameProvider_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val properties: windows.foundation.collections.IPropertySet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrameProvider_8(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.IPropertySet(it) }
    }
    fun start(): Unit = memScoped {
        checkHresult(abiIPerceptionFrameProvider_9(ptr))
        Unit
    }
    fun stop(): Unit = memScoped {
        checkHresult(abiIPerceptionFrameProvider_10(ptr))
        Unit
    }
    fun setProperty(value0: windows.devices.perception.provider.PerceptionPropertyChangeRequest?): Unit = memScoped {
        checkHresult(abiIPerceptionFrameProvider_11(ptr, value0?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x794f7ab9u, 0xb37du, 0x3b33u, 0xa10d30626419ce65uL)
    }
}

private fun abiIPerceptionFrameProviderManager_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IPerceptionFrameProviderManager(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getFrameProvider(frameProviderInfo: windows.devices.perception.provider.PerceptionFrameProviderInfo?): windows.devices.perception.provider.IPerceptionFrameProvider? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrameProviderManager_6(ptr, frameProviderInfo?.ptr, out.ptr))
        out.value?.let { windows.devices.perception.provider.IPerceptionFrameProvider(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa959ce07u, 0xead3u, 0x33dfu, 0x8ec1b924abe019c4uL)
    }
}

private fun abiIKnownPerceptionFrameKindStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionFrameKindStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIKnownPerceptionFrameKindStatics_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class KnownPerceptionFrameKind(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        val color: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionFrameKindStatics_6(factory("Windows.Devices.Perception.Provider.KnownPerceptionFrameKind", guidOf(0x3ae651d6u, 0x9669u, 0x4106u, 0x9fae4835c1b96104uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val depth: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionFrameKindStatics_7(factory("Windows.Devices.Perception.Provider.KnownPerceptionFrameKind", guidOf(0x3ae651d6u, 0x9669u, 0x4106u, 0x9fae4835c1b96104uL)), out.ptr))
            takeHstring(out.value)
        }
    
        val infrared: String get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIKnownPerceptionFrameKindStatics_8(factory("Windows.Devices.Perception.Provider.KnownPerceptionFrameKind", guidOf(0x3ae651d6u, 0x9669u, 0x4106u, 0x9fae4835c1b96104uL)), out.ptr))
            takeHstring(out.value)
        }
    
    }
}

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_6624(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_6625(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6624(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6625(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIPerceptionControlGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_6627(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_6628(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_6629(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_6627(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_6628(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_6629(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_6630(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.devices.perception.provider.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_6630(ptr, out.ptr))
        out.value?.let { windows.devices.perception.provider.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIPerceptionControlGroupFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PerceptionControlGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(ids: Inspectable?) : this(newPerceptionControlGroup0(ids))
    val frameProviderIds: windows.devices.perception.provider.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionControlGroup_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.provider.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x172c4882u, 0x2fd9u, 0x4c4eu, 0xba34fdf20a73dde5uL)
    }
}

private fun newPerceptionControlGroup0(ids: Inspectable?): COpaquePointer = memScoped {
    val q0 = ids?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPerceptionControlGroupFactory_6(factory("Windows.Devices.Perception.Provider.PerceptionControlGroup", guidOf(0x2f1af2e0u, 0xbaf1u, 0x453bu, 0xbed4cd9d4619154cuL)), q0, out.ptr))
    out.value!!
}

private fun abiIPerceptionCorrelation_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionCorrelation_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionCorrelation_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionCorrelationFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Long, a2: Long, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1, a2, address(a3))

class PerceptionCorrelation(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(targetId: String, position: windows.foundation.numerics.Vector3, orientation: windows.foundation.numerics.Quaternion) : this(newPerceptionCorrelation0(targetId, position, orientation))
    val targetId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionCorrelation_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val position: windows.foundation.numerics.Vector3 get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPerceptionCorrelation_7(ptr, out))
        windows.foundation.numerics.Vector3.read(out)
    }
    val orientation: windows.foundation.numerics.Quaternion get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiIPerceptionCorrelation_8(ptr, out))
        windows.foundation.numerics.Quaternion.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb4131a82u, 0xdff5u, 0x4047u, 0x8a193b4d805f7176uL)
    }
}

private fun newPerceptionCorrelation0(targetId: String, position: windows.foundation.numerics.Vector3, orientation: windows.foundation.numerics.Quaternion): COpaquePointer = memScoped {
    val h0 = hstringOf(targetId)
    val s1 = allocArray<LongVar>(2)
    position.write(s1)
    val s2 = allocArray<LongVar>(2)
    orientation.write(s2)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPerceptionCorrelationFactory_6(factory("Windows.Devices.Perception.Provider.PerceptionCorrelation", guidOf(0xd4a6c425u, 0x2884u, 0x4a8fu, 0x81342835d7286cbfuL)), h0, byValue(s1, 12L), byValue(s2, 16L), out.ptr))
    out.value!!
}

val IID_IVectorView_PerceptionCorrelation: CValue<GUID> get() = guidOf(0x244cad66u, 0xafbeu, 0x5394u, 0xb7b743a61fcbfc6duL)

class IVectorView_PerceptionCorrelation(ptr: COpaquePointer) : ComVector<windows.devices.perception.provider.PerceptionCorrelation?>(ptr) {
    override operator fun get(index: UInt): windows.devices.perception.provider.PerceptionCorrelation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_6624(ptr, index, out.ptr))
        out.value?.let { windows.devices.perception.provider.PerceptionCorrelation(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_6625(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x244cad66u, 0xafbeu, 0x5394u, 0xb7b743a61fcbfc6duL)
    }
}

private fun abiIPerceptionCorrelationGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_PerceptionCorrelation: CValue<GUID> get() = guidOf(0xca6bf87eu, 0x1745u, 0x5cd0u, 0xaee259736f5a206duL)

val IID_IIterator_PerceptionCorrelation: CValue<GUID> get() = guidOf(0xc4db1093u, 0xd705u, 0x5503u, 0x8bce68535cd42ffauL)

class IIterator_PerceptionCorrelation(ptr: COpaquePointer) : ComIterator<windows.devices.perception.provider.PerceptionCorrelation?>(ptr) {
    override val current: windows.devices.perception.provider.PerceptionCorrelation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_6627(ptr, out.ptr))
        out.value?.let { windows.devices.perception.provider.PerceptionCorrelation(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_6628(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_6629(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc4db1093u, 0xd705u, 0x5503u, 0x8bce68535cd42ffauL)
    }
}

class IIterable_PerceptionCorrelation(ptr: COpaquePointer) : ComIterable<windows.devices.perception.provider.PerceptionCorrelation?>(ptr) {
    override fun first(): windows.devices.perception.provider.IIterator_PerceptionCorrelation? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_6630(ptr, out.ptr))
        out.value?.let { windows.devices.perception.provider.IIterator_PerceptionCorrelation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca6bf87eu, 0x1745u, 0x5cd0u, 0xaee259736f5a206duL)
    }
}

private fun abiIPerceptionCorrelationGroupFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PerceptionCorrelationGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(relativeLocations: Inspectable?) : this(newPerceptionCorrelationGroup0(relativeLocations))
    val relativeLocations: windows.devices.perception.provider.IVectorView_PerceptionCorrelation? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionCorrelationGroup_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.provider.IVectorView_PerceptionCorrelation(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x752a0906u, 0x36a7u, 0x47bbu, 0x9b7956cc6b746770uL)
    }
}

private fun newPerceptionCorrelationGroup0(relativeLocations: Inspectable?): COpaquePointer = memScoped {
    val q0 = relativeLocations?.let { query(it.ptr, guidOf(0xca6bf87eu, 0x1745u, 0x5cd0u, 0xaee259736f5a206duL)) }
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPerceptionCorrelationGroupFactory_6(factory("Windows.Devices.Perception.Provider.PerceptionCorrelationGroup", guidOf(0x7dfe2088u, 0x63dfu, 0x48edu, 0x83b14ab829132995uL)), q0, out.ptr))
    out.value!!
}

private fun abiIPerceptionFaceAuthenticationGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionFaceAuthenticationGroup(ptr: COpaquePointer) : Inspectable(ptr) {
    val frameProviderIds: windows.devices.perception.provider.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFaceAuthenticationGroup_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.provider.IVectorView_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8019814u, 0x4a91u, 0x41b0u, 0x83a6881a1775353euL)
    }
}

private fun abiIPerceptionFrame_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrame_7(self: COpaquePointer?, a0: Long): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), a0)

private fun abiIPerceptionFrame_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrame_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionFrame(ptr: COpaquePointer) : Inspectable(ptr) {
    var relativeTime: windows.foundation.TimeSpan
        get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIPerceptionFrame_6(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }
        set(value) = memScoped {
            val s0 = allocArray<LongVar>(1)
            value.write(s0)
            checkHresult(abiIPerceptionFrame_7(ptr, byValue(s0, 8L)))
        }
    val properties: windows.foundation.collections.ValueSet? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrame_8(ptr, out.ptr))
        out.value?.let { windows.foundation.collections.ValueSet(it) }
    }
    val frameData: windows.foundation.IMemoryBuffer? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrame_9(ptr, out.ptr))
        out.value?.let { windows.foundation.IMemoryBuffer(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7cfe7825u, 0x54bbu, 0x4d9du, 0xbec58ef66151d2acuL)
    }
}

private fun abiIPerceptionFrameProviderInfo_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProviderInfo_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProviderInfo_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProviderInfo_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProviderInfo_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProviderInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProviderInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProviderInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProviderInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionFrameProviderInfo_15(self: COpaquePointer?, a0: UByte): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class PerceptionFrameProviderInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.Devices.Perception.Provider.PerceptionFrameProviderInfo"))
    var id: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrameProviderInfo_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPerceptionFrameProviderInfo_7(ptr, h0))
        }
    var displayName: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrameProviderInfo_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPerceptionFrameProviderInfo_9(ptr, h0))
        }
    var deviceKind: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrameProviderInfo_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPerceptionFrameProviderInfo_11(ptr, h0))
        }
    var frameKind: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionFrameProviderInfo_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIPerceptionFrameProviderInfo_13(ptr, h0))
        }
    var hidden: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIPerceptionFrameProviderInfo_14(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIPerceptionFrameProviderInfo_15(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcca959e8u, 0x797eu, 0x4e83u, 0x9b87036a74142fc4uL)
    }
}

private fun abiIPerceptionFrameProviderManagerServiceStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionFrameProviderManagerServiceStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionFrameProviderManagerServiceStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionFrameProviderManagerServiceStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionFrameProviderManagerServiceStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionFrameProviderManagerServiceStatics_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionFrameProviderManagerServiceStatics_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionFrameProviderManagerServiceStatics_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIPerceptionFrameProviderManagerServiceStatics_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UByte): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIPerceptionFrameProviderManagerServiceStatics_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class PerceptionFrameProviderManagerService(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        fun registerFrameProviderInfo(manager: Inspectable?, frameProviderInfo: windows.devices.perception.provider.PerceptionFrameProviderInfo?): Unit = memScoped {
            val q0 = manager?.let { query(it.ptr, guidOf(0xa959ce07u, 0xead3u, 0x33dfu, 0x8ec1b924abe019c4uL)) }
            checkHresult(abiIPerceptionFrameProviderManagerServiceStatics_6(factory("Windows.Devices.Perception.Provider.PerceptionFrameProviderManagerService", guidOf(0xae8386e6u, 0xcad9u, 0x4359u, 0x8f968eae51810526uL)), q0, frameProviderInfo?.ptr))
            Unit
        }
    
        fun unregisterFrameProviderInfo(manager: Inspectable?, frameProviderInfo: windows.devices.perception.provider.PerceptionFrameProviderInfo?): Unit = memScoped {
            val q0 = manager?.let { query(it.ptr, guidOf(0xa959ce07u, 0xead3u, 0x33dfu, 0x8ec1b924abe019c4uL)) }
            checkHresult(abiIPerceptionFrameProviderManagerServiceStatics_7(factory("Windows.Devices.Perception.Provider.PerceptionFrameProviderManagerService", guidOf(0xae8386e6u, 0xcad9u, 0x4359u, 0x8f968eae51810526uL)), q0, frameProviderInfo?.ptr))
            Unit
        }
    
        fun registerFaceAuthenticationGroup(manager: Inspectable?, faceAuthenticationGroup: windows.devices.perception.provider.PerceptionFaceAuthenticationGroup?): Unit = memScoped {
            val q0 = manager?.let { query(it.ptr, guidOf(0xa959ce07u, 0xead3u, 0x33dfu, 0x8ec1b924abe019c4uL)) }
            checkHresult(abiIPerceptionFrameProviderManagerServiceStatics_8(factory("Windows.Devices.Perception.Provider.PerceptionFrameProviderManagerService", guidOf(0xae8386e6u, 0xcad9u, 0x4359u, 0x8f968eae51810526uL)), q0, faceAuthenticationGroup?.ptr))
            Unit
        }
    
        fun unregisterFaceAuthenticationGroup(manager: Inspectable?, faceAuthenticationGroup: windows.devices.perception.provider.PerceptionFaceAuthenticationGroup?): Unit = memScoped {
            val q0 = manager?.let { query(it.ptr, guidOf(0xa959ce07u, 0xead3u, 0x33dfu, 0x8ec1b924abe019c4uL)) }
            checkHresult(abiIPerceptionFrameProviderManagerServiceStatics_9(factory("Windows.Devices.Perception.Provider.PerceptionFrameProviderManagerService", guidOf(0xae8386e6u, 0xcad9u, 0x4359u, 0x8f968eae51810526uL)), q0, faceAuthenticationGroup?.ptr))
            Unit
        }
    
        fun registerControlGroup(manager: Inspectable?, controlGroup: windows.devices.perception.provider.PerceptionControlGroup?): Unit = memScoped {
            val q0 = manager?.let { query(it.ptr, guidOf(0xa959ce07u, 0xead3u, 0x33dfu, 0x8ec1b924abe019c4uL)) }
            checkHresult(abiIPerceptionFrameProviderManagerServiceStatics_10(factory("Windows.Devices.Perception.Provider.PerceptionFrameProviderManagerService", guidOf(0xae8386e6u, 0xcad9u, 0x4359u, 0x8f968eae51810526uL)), q0, controlGroup?.ptr))
            Unit
        }
    
        fun unregisterControlGroup(manager: Inspectable?, controlGroup: windows.devices.perception.provider.PerceptionControlGroup?): Unit = memScoped {
            val q0 = manager?.let { query(it.ptr, guidOf(0xa959ce07u, 0xead3u, 0x33dfu, 0x8ec1b924abe019c4uL)) }
            checkHresult(abiIPerceptionFrameProviderManagerServiceStatics_11(factory("Windows.Devices.Perception.Provider.PerceptionFrameProviderManagerService", guidOf(0xae8386e6u, 0xcad9u, 0x4359u, 0x8f968eae51810526uL)), q0, controlGroup?.ptr))
            Unit
        }
    
        fun registerCorrelationGroup(manager: Inspectable?, correlationGroup: windows.devices.perception.provider.PerceptionCorrelationGroup?): Unit = memScoped {
            val q0 = manager?.let { query(it.ptr, guidOf(0xa959ce07u, 0xead3u, 0x33dfu, 0x8ec1b924abe019c4uL)) }
            checkHresult(abiIPerceptionFrameProviderManagerServiceStatics_12(factory("Windows.Devices.Perception.Provider.PerceptionFrameProviderManagerService", guidOf(0xae8386e6u, 0xcad9u, 0x4359u, 0x8f968eae51810526uL)), q0, correlationGroup?.ptr))
            Unit
        }
    
        fun unregisterCorrelationGroup(manager: Inspectable?, correlationGroup: windows.devices.perception.provider.PerceptionCorrelationGroup?): Unit = memScoped {
            val q0 = manager?.let { query(it.ptr, guidOf(0xa959ce07u, 0xead3u, 0x33dfu, 0x8ec1b924abe019c4uL)) }
            checkHresult(abiIPerceptionFrameProviderManagerServiceStatics_13(factory("Windows.Devices.Perception.Provider.PerceptionFrameProviderManagerService", guidOf(0xae8386e6u, 0xcad9u, 0x4359u, 0x8f968eae51810526uL)), q0, correlationGroup?.ptr))
            Unit
        }
    
        fun updateAvailabilityForProvider(provider: Inspectable?, available: Boolean): Unit = memScoped {
            val q0 = provider?.let { query(it.ptr, guidOf(0x794f7ab9u, 0xb37du, 0x3b33u, 0xa10d30626419ce65uL)) }
            checkHresult(abiIPerceptionFrameProviderManagerServiceStatics_14(factory("Windows.Devices.Perception.Provider.PerceptionFrameProviderManagerService", guidOf(0xae8386e6u, 0xcad9u, 0x4359u, 0x8f968eae51810526uL)), q0, (if (available) 1 else 0).toUByte()))
            Unit
        }
    
        fun publishFrameForProvider(provider: Inspectable?, frame: windows.devices.perception.provider.PerceptionFrame?): Unit = memScoped {
            val q0 = provider?.let { query(it.ptr, guidOf(0x794f7ab9u, 0xb37du, 0x3b33u, 0xa10d30626419ce65uL)) }
            checkHresult(abiIPerceptionFrameProviderManagerServiceStatics_15(factory("Windows.Devices.Perception.Provider.PerceptionFrameProviderManagerService", guidOf(0xae8386e6u, 0xcad9u, 0x4359u, 0x8f968eae51810526uL)), q0, frame?.ptr))
            Unit
        }
    
    }
}

private fun abiIPerceptionPropertyChangeRequest_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionPropertyChangeRequest_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionPropertyChangeRequest_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionPropertyChangeRequest_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIPerceptionPropertyChangeRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PerceptionPropertyChangeRequest(ptr: COpaquePointer) : Inspectable(ptr) {
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionPropertyChangeRequest_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val value: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionPropertyChangeRequest_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    var status: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIPerceptionPropertyChangeRequest_8(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIPerceptionPropertyChangeRequest_9(ptr, value))
        }
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionPropertyChangeRequest_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3c5aeb51u, 0x350bu, 0x4df8u, 0x941459e09815510buL)
    }
}

private fun abiIPerceptionVideoFrameAllocator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPerceptionVideoFrameAllocator_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIClosable_6_6670(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIPerceptionVideoFrameAllocatorFactory_6(self: COpaquePointer?, a0: UInt, a1: Int, a2: Long, a3: Int, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1, a2, a3, address(a4))

class PerceptionVideoFrameAllocator(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(maxOutstandingFrameCountForWrite: UInt, format: Int, resolution: windows.foundation.Size, alpha: Int) : this(newPerceptionVideoFrameAllocator0(maxOutstandingFrameCountForWrite, format, resolution, alpha))
    fun allocateFrame(): windows.devices.perception.provider.PerceptionFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionVideoFrameAllocator_6(ptr, out.ptr))
        out.value?.let { windows.devices.perception.provider.PerceptionFrame(it) }
    }
    fun copyFromVideoFrame(frame: windows.media.VideoFrame?): windows.devices.perception.provider.PerceptionFrame? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPerceptionVideoFrameAllocator_7(ptr, frame?.ptr, out.ptr))
        out.value?.let { windows.devices.perception.provider.PerceptionFrame(it) }
    }
    fun close(): Unit = memScoped {
        checkHresult(abiIClosable_6_6670(query(this@PerceptionVideoFrameAllocator.ptr, guidOf(0x30d5a829u, 0x7fa4u, 0x4026u, 0x83bbd75bae4ea99euL))))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c38a7dau, 0xfdd8u, 0x4ed4u, 0xa0392a6f9b235038uL)
    }
}

private fun newPerceptionVideoFrameAllocator0(maxOutstandingFrameCountForWrite: UInt, format: Int, resolution: windows.foundation.Size, alpha: Int): COpaquePointer = memScoped {
    val s2 = allocArray<LongVar>(1)
    resolution.write(s2)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIPerceptionVideoFrameAllocatorFactory_6(factory("Windows.Devices.Perception.Provider.PerceptionVideoFrameAllocator", guidOf(0x1a58b0e1u, 0xe91au, 0x481eu, 0xb876a89e2bbc6b33uL)), maxOutstandingFrameCountForWrite, format, byValue(s2, 8L), alpha, out.ptr))
    out.value!!
}

