@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.services.targetedcontent

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiITargetedContentAction_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentAction(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun invokeAsync(): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITargetedContentAction_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd75b691eu, 0x6cd6u, 0x4ca0u, 0x9d8f4728b0b7e6b6uL)
    }
}

object TargetedContentAppInstallationState {
    const val NotApplicable: Int = 0
    const val NotInstalled: Int = 1
    const val Installed: Int = 2
}

object TargetedContentAvailability {
    const val None: Int = 0
    const val Partial: Int = 1
    const val All: Int = 2
}

private fun abiITargetedContentAvailabilityChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentAvailabilityChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentAvailabilityChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0f59d26u, 0x5927u, 0x4450u, 0x965c1ceb7becde65uL)
    }
}

private fun abiITargetedContentChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }
    val hasPreviousContentExpired: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITargetedContentChangedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99d488c9u, 0x587eu, 0x4586u, 0x8ef7b54ca9453a16uL)
    }
}

private fun abiITargetedContentCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentCollection_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITargetedContentCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_TargetedContentValue: CValue<GUID> get() = guidOf(0x19a87e94u, 0xab75u, 0x574fu, 0xa2268726a0d8eb3euL)

private fun abiIMapView_2_6_18522(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_18523(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_18524(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_TargetedContentValue(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.services.targetedcontent.TargetedContentValue? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_18522(ptr, h0, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentValue(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_18523(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_18524(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x19a87e94u, 0xab75u, 0x574fu, 0xa2268726a0d8eb3euL)
    }
}

private fun abiITargetedContentCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_TargetedContentCollection: CValue<GUID> get() = guidOf(0xcea4c859u, 0x8736u, 0x5c75u, 0xbb83a686bf7f7c6fuL)

private fun abiIVectorView_1_6_18526(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_18527(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_TargetedContentCollection(ptr: COpaquePointer) : ComVector<windows.services.targetedcontent.TargetedContentCollection?>(ptr) {
    override operator fun get(index: UInt): windows.services.targetedcontent.TargetedContentCollection? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18526(ptr, index, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentCollection(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18527(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcea4c859u, 0x8736u, 0x5c75u, 0xbb83a686bf7f7c6fuL)
    }
}

private fun abiITargetedContentCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_TargetedContentItem: CValue<GUID> get() = guidOf(0x31e3ed33u, 0x8554u, 0x5496u, 0x86a4d78392204c8fuL)

class IVectorView_TargetedContentItem(ptr: COpaquePointer) : ComVector<windows.services.targetedcontent.TargetedContentItem?>(ptr) {
    override operator fun get(index: UInt): windows.services.targetedcontent.TargetedContentItem? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18526(ptr, index, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentItem(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18527(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31e3ed33u, 0x8554u, 0x5496u, 0x86a4d78392204c8fuL)
    }
}

private fun abiITargetedContentCollection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentCollection(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentCollection_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun reportInteraction(interaction: Int): Unit = memScoped {
        checkHresult(abiITargetedContentCollection_7(ptr, interaction))
        Unit
    }
    fun reportCustomInteraction(customInteractionName: String): Unit = memScoped {
        val h0 = hstringOf(customInteractionName)
        checkHresult(abiITargetedContentCollection_8(ptr, h0))
        Unit
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentCollection_9(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.services.targetedcontent.IMapView_String_TargetedContentValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentCollection_10(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IMapView_String_TargetedContentValue(it) }
    }
    val collections: windows.services.targetedcontent.IVectorView_TargetedContentCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentCollection_11(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_TargetedContentCollection(it) }
    }
    val items: windows.services.targetedcontent.IVectorView_TargetedContentItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentCollection_12(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_TargetedContentItem(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2d4b66c5u, 0xf163u, 0x44bau, 0x9f6ee1a4c2bb559duL)
    }
}

private fun abiITargetedContentContainer_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentContainer_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentContainer_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentContainer_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentContainer_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_TargetedContentContainer: CValue<GUID> get() = guidOf(0xe757e0fcu, 0x136u, 0x5f63u, 0x97b86a96b8d0601euL)

private fun abiITargetedContentContainerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TargetedContentContainer(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentContainer_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val timestamp: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiITargetedContentContainer_7(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val availability: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITargetedContentContainer_8(ptr, out.ptr))
        out.value
    }
    val content: windows.services.targetedcontent.TargetedContentCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentContainer_9(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentCollection(it) }
    }
    fun selectSingleObject(path: String): windows.services.targetedcontent.TargetedContentObject? = memScoped {
        val h0 = hstringOf(path)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentContainer_10(ptr, h0, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentObject(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbc2494c9u, 0x8837u, 0x47c2u, 0x850fd79d64595926uL)
        suspend fun getAsync(contentId: String): windows.services.targetedcontent.TargetedContentContainer? {
            val operation = memScoped {
                val h0 = hstringOf(contentId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiITargetedContentContainerStatics_6(factory("Windows.Services.TargetedContent.TargetedContentContainer", guidOf(0x5b47e7fbu, 0x2140u, 0x4c1fu, 0xa736c59583f227d8uL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x8fc6bc2au, 0x26ceu, 0x50b5u, 0x97bbfcc80ca0871duL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.targetedcontent.TargetedContentContainer(it) }
                }
            }
        }
    
    }
}

val IID_IAsyncOperation_IRandomAccessStreamWithContentType: CValue<GUID> get() = guidOf(0xc4a57c5eu, 0x32b0u, 0x55b3u, 0xad13ce1c23041ed6uL)

private fun abiIRandomAccessStreamReference_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentFile(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun openReadAsync(): windows.storage.streams.IRandomAccessStreamWithContentType? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRandomAccessStreamReference_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3dddecf4u, 0x1d39u, 0x58e8u, 0x83b1dbed541c7f35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)
    }
}

private fun abiITargetedContentImage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentImage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentImage(ptr: COpaquePointer) : Inspectable(ptr) {
    val height: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITargetedContentImage_6(ptr, out.ptr))
        out.value
    }
    val width: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiITargetedContentImage_7(ptr, out.ptr))
        out.value
    }
    suspend fun openReadAsync(): windows.storage.streams.IRandomAccessStreamWithContentType? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIRandomAccessStreamReference_6(query(this@TargetedContentImage.ptr, guidOf(0x33ee3134u, 0x1dd6u, 0x4e3au, 0x8067d1c162e8642buL)), out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x3dddecf4u, 0x1d39u, 0x58e8u, 0x83b1dbed541c7f35uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.storage.streams.IRandomAccessStreamWithContentType(it) }
            }
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa7a585d9u, 0x779fu, 0x4b1eu, 0xbbb18eaf53fbeab2uL)
    }
}

object TargetedContentInteraction {
    const val Impression: Int = 0
    const val ClickThrough: Int = 1
    const val Hover: Int = 2
    const val Like: Int = 3
    const val Dislike: Int = 4
    const val Dismiss: Int = 5
    const val Ineligible: Int = 6
    const val Accept: Int = 7
    const val Decline: Int = 8
    const val Defer: Int = 9
    const val Canceled: Int = 10
    const val Conversion: Int = 11
    const val Opportunity: Int = 12
}

private fun abiITargetedContentItem_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentItem_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiITargetedContentItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentItem(ptr: COpaquePointer) : Inspectable(ptr) {
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentItem_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    fun reportInteraction(interaction: Int): Unit = memScoped {
        checkHresult(abiITargetedContentItem_7(ptr, interaction))
        Unit
    }
    fun reportCustomInteraction(customInteractionName: String): Unit = memScoped {
        val h0 = hstringOf(customInteractionName)
        checkHresult(abiITargetedContentItem_8(ptr, h0))
        Unit
    }
    val state: windows.services.targetedcontent.TargetedContentItemState? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentItem_9(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentItemState(it) }
    }
    val properties: windows.services.targetedcontent.IMapView_String_TargetedContentValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentItem_10(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IMapView_String_TargetedContentValue(it) }
    }
    val collections: windows.services.targetedcontent.IVectorView_TargetedContentCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentItem_11(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_TargetedContentCollection(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x38168dc4u, 0x276cu, 0x4c32u, 0x96ba565c6e406e74uL)
    }
}

private fun abiITargetedContentItemState_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentItemState_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentItemState(ptr: COpaquePointer) : Inspectable(ptr) {
    val shouldDisplay: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITargetedContentItemState_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val appInstallationState: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITargetedContentItemState_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73935454u, 0x4c65u, 0x4b47u, 0xa441472de53c79b6uL)
    }
}

private fun abiITargetedContentObject_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentObject_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentObject_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentObject_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentObject(ptr: COpaquePointer) : Inspectable(ptr) {
    val objectKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITargetedContentObject_6(ptr, out.ptr))
        out.value
    }
    val collection: windows.services.targetedcontent.TargetedContentCollection? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentObject_7(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentCollection(it) }
    }
    val item: windows.services.targetedcontent.TargetedContentItem? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentObject_8(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentItem(it) }
    }
    val value: windows.services.targetedcontent.TargetedContentValue? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentObject_9(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentValue(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x41d7969u, 0x2212u, 0x42d1u, 0x9dfa88a8e3033aa3uL)
    }
}

object TargetedContentObjectKind {
    const val Collection: Int = 0
    const val Item: Int = 1
    const val Value: Int = 2
}

private fun abiITargetedContentStateChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentStateChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun getDeferral(): windows.foundation.Deferral? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentStateChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.foundation.Deferral(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9a1cef3du, 0x8073u, 0x4416u, 0x8df2546835a6414fuL)
    }
}

private fun abiITargetedContentSubscription_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentSubscription_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_TargetedContentSubscription: CValue<GUID> get() = guidOf(0x46f16f4bu, 0x8ec1u, 0x5c4fu, 0xb1f5a7e7acd63366uL)

private fun abiITargetedContentSubscriptionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiITargetedContentSubscriptionStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class TargetedContentSubscription(ptr: COpaquePointer) : Inspectable(ptr) {
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentSubscription_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun getContentContainerAsync(): windows.services.targetedcontent.TargetedContentContainer? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITargetedContentSubscription_7(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x8fc6bc2au, 0x26ceu, 0x50b5u, 0x97bbfcc80ca0871duL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.services.targetedcontent.TargetedContentContainer(it) }
            }
        }
    }
    fun onContentChanged(handler: (windows.services.targetedcontent.TargetedContentSubscription?, windows.services.targetedcontent.TargetedContentChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xef11d751u, 0x9d56u, 0x580du, 0x8a9f51ae7e8036e3uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.targetedcontent.TargetedContentSubscription(it) }
            val p1 = lent(a1) { windows.services.targetedcontent.TargetedContentChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onAvailabilityChanged(handler: (windows.services.targetedcontent.TargetedContentSubscription?, windows.services.targetedcontent.TargetedContentAvailabilityChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 10, 11, delegate2(guidOf(0x99929904u, 0x138au, 0x59acu, 0xa11afe0042f0fd50uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.targetedcontent.TargetedContentSubscription(it) }
            val p1 = lent(a1) { windows.services.targetedcontent.TargetedContentAvailabilityChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onStateChanged(handler: (windows.services.targetedcontent.TargetedContentSubscription?, windows.services.targetedcontent.TargetedContentStateChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 12, 13, delegate2(guidOf(0xc4d5acbeu, 0xf65bu, 0x5fa4u, 0x9242d2860de85d52uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.services.targetedcontent.TargetedContentSubscription(it) }
            val p1 = lent(a1) { windows.services.targetedcontent.TargetedContentStateChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x882c2c49u, 0xc652u, 0x4c7au, 0xacad1f7fa2986c73uL)
        suspend fun getAsync(subscriptionId: String): windows.services.targetedcontent.TargetedContentSubscription? {
            val operation = memScoped {
                val h0 = hstringOf(subscriptionId)
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiITargetedContentSubscriptionStatics_6(factory("Windows.Services.TargetedContent.TargetedContentSubscription", guidOf(0xfaddfe80u, 0x360du, 0x4916u, 0xb53c7ea27090d02auL)), h0, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xe4188c71u, 0x5a8eu, 0x57ecu, 0xb0de1d314fb3e2cfuL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.services.targetedcontent.TargetedContentSubscription(it) }
                }
            }
        }
    
        fun getOptions(subscriptionId: String): windows.services.targetedcontent.TargetedContentSubscriptionOptions? = memScoped {
            val h0 = hstringOf(subscriptionId)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiITargetedContentSubscriptionStatics_7(factory("Windows.Services.TargetedContent.TargetedContentSubscription", guidOf(0xfaddfe80u, 0x360du, 0x4916u, 0xb53c7ea27090d02auL)), h0, out.ptr))
            out.value?.let { windows.services.targetedcontent.TargetedContentSubscriptionOptions(it) }
        }
    
    }
}

private fun abiITargetedContentSubscriptionOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentSubscriptionOptions_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentSubscriptionOptions_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

val IID_IMap_String_String: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)

private fun abiIMap_2_6_18559(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMap_2_7_18560(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_8_18561(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_String: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)

class IMapView_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_18522(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_18523(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_18524(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac7f26f2u, 0xfeb7u, 0x5b2au, 0x8ac4345bc62caedeuL)
    }
}

private fun abiIMap_2_9_18562(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_10_18563(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMap_2_11_18564(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMap_2_12_18565(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IMap_String_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): String = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_6_18559(ptr, h0, out.ptr))
        takeHstring(out.value)
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMap_2_7_18560(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_8_18561(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }
    fun getView(): windows.services.targetedcontent.IMapView_String_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMap_2_9_18562(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IMapView_String_String(it) }
    }
    fun insert(key: String, value0: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val h1 = hstringOf(value0)
        val out = alloc<UByteVar>()
        checkHresult(abiIMap_2_10_18563(ptr, h0, h1, out.ptr))
        out.value.toInt() != 0
    }
    fun remove(key: String): Unit = memScoped {
        val h0 = hstringOf(key)
        checkHresult(abiIMap_2_11_18564(ptr, h0))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIMap_2_12_18565(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf6d1f700u, 0x49c2u, 0x52aeu, 0x8154826f9908773cuL)
    }
}

private fun abiITargetedContentSubscriptionOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_String: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)

private fun abiIVector_1_6_18567(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_18568(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18526(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18527(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIVector_1_8_18569(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_18570(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_18571(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_18572(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_18573(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_18574(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_18575(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_18567(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_18568(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.services.targetedcontent.IVectorView_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_18569(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_String(it) }
    }
    operator fun set(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_10_18570(ptr, index, h1))
        Unit
    }
    fun insertAt(index: UInt, value0: String): Unit = memScoped {
        val h1 = hstringOf(value0)
        checkHresult(abiIVector_1_11_18571(ptr, index, h1))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_18572(ptr, index))
        Unit
    }
    fun append(value0: String): Unit = memScoped {
        val h0 = hstringOf(value0)
        checkHresult(abiIVector_1_13_18573(ptr, h0))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_18574(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_18575(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x98b9acc1u, 0x4b56u, 0x532eu, 0xac7303d5291cca90uL)
    }
}

private fun abiITargetedContentSubscriptionOptions_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentSubscriptionOptions_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class TargetedContentSubscriptionOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    val subscriptionId: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentSubscriptionOptions_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    var allowPartialContentAvailability: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITargetedContentSubscriptionOptions_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiITargetedContentSubscriptionOptions_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    val cloudQueryParameters: windows.services.targetedcontent.IMap_String_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentSubscriptionOptions_9(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IMap_String_String(it) }
    }
    val localFilters: windows.services.targetedcontent.IVector_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentSubscriptionOptions_10(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVector_String(it) }
    }
    fun update(): Unit = memScoped {
        checkHresult(abiITargetedContentSubscriptionOptions_11(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x61ee6ad0u, 0x2c83u, 0x421bu, 0x8467413eaf1aeb97uL)
    }
}

private fun abiITargetedContentValue_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentValue_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentValue_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentValue_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentValue_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentValue_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentValue_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentValue_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentValue_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiITargetedContentValue_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Uri: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)

class IVectorView_Uri(ptr: COpaquePointer) : ComVector<windows.foundation.Uri?>(ptr) {
    override operator fun get(index: UInt): windows.foundation.Uri? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18526(ptr, index, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18527(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4b8385bdu, 0xa2cdu, 0x5ff1u, 0xbf747ea580423e50uL)
    }
}

private fun abiITargetedContentValue_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Double: CValue<GUID> get() = guidOf(0xaf7586a8u, 0x6b21u, 0x5f61u, 0xbff11b682293ad96uL)

class IVectorView_Double(ptr: COpaquePointer) : ComVector<Double>(ptr) {
    override operator fun get(index: UInt): Double = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiIVectorView_1_6_18526(ptr, index, out.ptr))
        out.value
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18527(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaf7586a8u, 0x6b21u, 0x5f61u, 0xbff11b682293ad96uL)
    }
}

private fun abiITargetedContentValue_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_Boolean: CValue<GUID> get() = guidOf(0x243a09cbu, 0x6f40u, 0x56afu, 0xa442fe81431fbef5uL)

class IVectorView_Boolean(ptr: COpaquePointer) : ComVector<Boolean>(ptr) {
    override operator fun get(index: UInt): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVectorView_1_6_18526(ptr, index, out.ptr))
        out.value.toInt() != 0
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18527(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x243a09cbu, 0x6f40u, 0x56afu, 0xa442fe81431fbef5uL)
    }
}

private fun abiITargetedContentValue_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_TargetedContentFile: CValue<GUID> get() = guidOf(0xec0d80cbu, 0x9a87u, 0x5f0bu, 0xb6df2c09b6310177uL)

class IVectorView_TargetedContentFile(ptr: COpaquePointer) : ComVector<windows.services.targetedcontent.TargetedContentFile?>(ptr) {
    override operator fun get(index: UInt): windows.services.targetedcontent.TargetedContentFile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18526(ptr, index, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentFile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18527(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xec0d80cbu, 0x9a87u, 0x5f0bu, 0xb6df2c09b6310177uL)
    }
}

private fun abiITargetedContentValue_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_TargetedContentImage: CValue<GUID> get() = guidOf(0xf55ac7c6u, 0x168du, 0x5010u, 0x84cf36bf451ede38uL)

class IVectorView_TargetedContentImage(ptr: COpaquePointer) : ComVector<windows.services.targetedcontent.TargetedContentImage?>(ptr) {
    override operator fun get(index: UInt): windows.services.targetedcontent.TargetedContentImage? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18526(ptr, index, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentImage(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18527(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf55ac7c6u, 0x168du, 0x5010u, 0x84cf36bf451ede38uL)
    }
}

private fun abiITargetedContentValue_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_TargetedContentAction: CValue<GUID> get() = guidOf(0x4299bd84u, 0xe44eu, 0x5fcbu, 0xa465e1bd434a317cuL)

class IVectorView_TargetedContentAction(ptr: COpaquePointer) : ComVector<windows.services.targetedcontent.TargetedContentAction?>(ptr) {
    override operator fun get(index: UInt): windows.services.targetedcontent.TargetedContentAction? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_18526(ptr, index, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentAction(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_18527(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4299bd84u, 0xe44eu, 0x5fcbu, 0xa465e1bd434a317cuL)
    }
}

private fun abiITargetedContentValue_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class TargetedContentValue(ptr: COpaquePointer) : Inspectable(ptr) {
    val valueKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiITargetedContentValue_6(ptr, out.ptr))
        out.value
    }
    val path: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    val string: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_8(ptr, out.ptr))
        takeHstring(out.value)
    }
    val uri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_9(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val number: Double get() = memScoped {
        val out = alloc<DoubleVar>()
        checkHresult(abiITargetedContentValue_10(ptr, out.ptr))
        out.value
    }
    val boolean: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiITargetedContentValue_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val file: windows.services.targetedcontent.TargetedContentFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_12(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentFile(it) }
    }
    val imageFile: windows.services.targetedcontent.TargetedContentImage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_13(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentImage(it) }
    }
    val action: windows.services.targetedcontent.TargetedContentAction? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_14(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.TargetedContentAction(it) }
    }
    val strings: windows.services.targetedcontent.IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_15(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_String(it) }
    }
    val uris: windows.services.targetedcontent.IVectorView_Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_16(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_Uri(it) }
    }
    val numbers: windows.services.targetedcontent.IVectorView_Double? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_17(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_Double(it) }
    }
    val booleans: windows.services.targetedcontent.IVectorView_Boolean? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_18(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_Boolean(it) }
    }
    val files: windows.services.targetedcontent.IVectorView_TargetedContentFile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_19(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_TargetedContentFile(it) }
    }
    val imageFiles: windows.services.targetedcontent.IVectorView_TargetedContentImage? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_20(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_TargetedContentImage(it) }
    }
    val actions: windows.services.targetedcontent.IVectorView_TargetedContentAction? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiITargetedContentValue_21(ptr, out.ptr))
        out.value?.let { windows.services.targetedcontent.IVectorView_TargetedContentAction(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaafde4b3u, 0x4215u, 0x4bf8u, 0x867f43f04865f9bfuL)
    }
}

object TargetedContentValueKind {
    const val String: Int = 0
    const val Uri: Int = 1
    const val Number: Int = 2
    const val Boolean: Int = 3
    const val File: Int = 4
    const val ImageFile: Int = 5
    const val Action: Int = 6
    const val Strings: Int = 7
    const val Uris: Int = 8
    const val Numbers: Int = 9
    const val Booleans: Int = 10
    const val Files: Int = 11
    const val ImageFiles: Int = 12
    const val Actions: Int = 13
}

