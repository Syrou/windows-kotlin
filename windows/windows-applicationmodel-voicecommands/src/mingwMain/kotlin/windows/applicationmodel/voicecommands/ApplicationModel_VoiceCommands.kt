@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.applicationmodel.voicecommands

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIVoiceCommand_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IMapView_String_IVectorView_String: CValue<GUID> get() = guidOf(0x2843d34fu, 0xd3e5u, 0x5fcau, 0x9fdcb568dd5c1e64uL)

val IID_IVectorView_String: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)

private fun abiIVectorView_1_6_4380(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_4381(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_String(ptr: COpaquePointer) : ComVector<String>(ptr) {
    override operator fun get(index: UInt): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4380(ptr, index, out.ptr))
        takeHstring(out.value)
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4381(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2f13c006u, 0xa03au, 0x5f69u, 0xb09075a43e33423euL)
    }
}

private fun abiIMapView_2_6_4382(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMapView_2_7_4383(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMapView_2_8_4384(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class IMapView_String_IVectorView_String(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.voicecommands.IVectorView_String? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_4382(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.IVectorView_String(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_4383(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_4384(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2843d34fu, 0xd3e5u, 0x5fcau, 0x9fdcb568dd5c1e64uL)
    }
}

private fun abiIVoiceCommand_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommand_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VoiceCommand(ptr: COpaquePointer) : Inspectable(ptr) {
    val commandName: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommand_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val properties: windows.applicationmodel.voicecommands.IMapView_String_IVectorView_String? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommand_7(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.IMapView_String_IVectorView_String(it) }
    }
    val speechRecognitionResult: windows.media.speechrecognition.SpeechRecognitionResult? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommand_8(ptr, out.ptr))
        out.value?.let { windows.media.speechrecognition.SpeechRecognitionResult(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x936f5273u, 0xec82u, 0x42a6u, 0xa55cd2d79ec6f920uL)
    }
}

private fun abiIVoiceCommandCompletedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VoiceCommandCompletedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val reason: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVoiceCommandCompletedEventArgs_6(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc85e675du, 0xfe42u, 0x432cu, 0x990709df9fcf64e8uL)
    }
}

object VoiceCommandCompletionReason {
    const val Unknown: Int = 0
    const val CommunicationFailed: Int = 1
    const val ResourceLimitsExceeded: Int = 2
    const val Canceled: Int = 3
    const val TimeoutExceeded: Int = 4
    const val AppLaunched: Int = 5
    const val Completed: Int = 6
}

private fun abiIVoiceCommandConfirmationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VoiceCommandConfirmationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val confirmed: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIVoiceCommandConfirmationResult_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa022593eu, 0x8221u, 0x4526u, 0xb083840972262247uL)
    }
}

private fun abiIVoiceCommandContentTile_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandContentTile_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

class VoiceCommandContentTile(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.VoiceCommands.VoiceCommandContentTile"))
    var title: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandContentTile_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVoiceCommandContentTile_7(ptr, h0))
        }
    var textLine1: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandContentTile_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVoiceCommandContentTile_9(ptr, h0))
        }
    var textLine2: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandContentTile_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVoiceCommandContentTile_11(ptr, h0))
        }
    var textLine3: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandContentTile_12(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVoiceCommandContentTile_13(ptr, h0))
        }
    var image: windows.storage.IStorageFile?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandContentTile_14(ptr, out.ptr))
        out.value?.let { windows.storage.IStorageFile(it) }
    }
        set(value) = memScoped {
            val q0 = value?.let { query(it.ptr, guidOf(0xfa3f6186u, 0x4214u, 0x428cu, 0xa64c14c9ac7315eauL)) }
            checkHresult(abiIVoiceCommandContentTile_15(ptr, q0))
        }
    var appContext: Inspectable?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandContentTile_16(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVoiceCommandContentTile_17(ptr, value?.ptr))
        }
    var appLaunchArgument: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandContentTile_18(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVoiceCommandContentTile_19(ptr, h0))
        }
    var contentTileType: Int
        get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIVoiceCommandContentTile_20(ptr, out.ptr))
        out.value
    }
        set(value) = memScoped {
            checkHresult(abiIVoiceCommandContentTile_21(ptr, value))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3eefe9f0u, 0xb8c7u, 0x4c76u, 0xa0de1607895ee327uL)
    }
}

object VoiceCommandContentTileType {
    const val TitleOnly: Int = 0
    const val TitleWithText: Int = 1
    const val TitleWith68x68Icon: Int = 2
    const val TitleWith68x68IconAndText: Int = 3
    const val TitleWith68x92Icon: Int = 4
    const val TitleWith68x92IconAndText: Int = 5
    const val TitleWith280x140Icon: Int = 6
    const val TitleWith280x140IconAndText: Int = 7
}

private fun abiIVoiceCommandDefinition_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandDefinition_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IIterable_String: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)

val IID_IIterator_String: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)

private fun abiIIterator_1_6_4407(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_7_4408(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIIterator_1_8_4409(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterator_String(ptr: COpaquePointer) : ComIterator<String>(ptr) {
    override val current: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_4407(ptr, out.ptr))
        takeHstring(out.value)
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_4408(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_4409(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c304ebbu, 0x6615u, 0x50a4u, 0x8829879ecd443236uL)
    }
}

private fun abiIIterable_1_6_4410(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IIterable_String(ptr: COpaquePointer) : ComIterable<String>(ptr) {
    override fun first(): windows.applicationmodel.voicecommands.IIterator_String? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_4410(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.IIterator_String(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)
    }
}

private fun abiIVoiceCommandDefinition_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

class VoiceCommandDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    val language: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandDefinition_6(ptr, out.ptr))
        takeHstring(out.value)
    }
    val name: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandDefinition_7(ptr, out.ptr))
        takeHstring(out.value)
    }
    suspend fun setPhraseListAsync(phraseListName: String, phraseList: Inspectable?): Unit {
        val operation = memScoped {
            val h0 = hstringOf(phraseListName)
            val q1 = phraseList?.let { query(it.ptr, guidOf(0xe2fcc7c1u, 0x3bfcu, 0x5a0bu, 0xb2b072e769d1cb7euL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandDefinition_8(ptr, h0, q1, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7972aad0u, 0x974u, 0x4979u, 0x984bcb8959cd61aeuL)
    }
}

private fun abiIVoiceCommandDefinitionManagerStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IMapView_String_VoiceCommandDefinition: CValue<GUID> get() = guidOf(0x4c1168f0u, 0xa0b2u, 0x5312u, 0xb99a471abd334e85uL)

class IMapView_String_VoiceCommandDefinition(ptr: COpaquePointer) : Inspectable(ptr) {
    fun lookup(key: String): windows.applicationmodel.voicecommands.VoiceCommandDefinition? = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIMapView_2_6_4382(ptr, h0, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandDefinition(it) }
    }
    val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIMapView_2_7_4383(ptr, out.ptr))
        out.value
    }
    operator fun contains(key: String): Boolean = memScoped {
        val h0 = hstringOf(key)
        val out = alloc<UByteVar>()
        checkHresult(abiIMapView_2_8_4384(ptr, h0, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4c1168f0u, 0xa0b2u, 0x5312u, 0xb99a471abd334e85uL)
    }
}

private fun abiIVoiceCommandDefinitionManagerStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VoiceCommandDefinitionManager(ptr: COpaquePointer) : Inspectable(ptr) {

    companion object {
        suspend fun installCommandDefinitionsFromStorageFileAsync(file: windows.storage.StorageFile?): Unit {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIVoiceCommandDefinitionManagerStatics_6(factory("Windows.ApplicationModel.VoiceCommands.VoiceCommandDefinitionManager", guidOf(0x8fe7a69eu, 0x67eu, 0x4f16u, 0xa18c5b17e9499940uL)), file?.ptr, out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
                results(op, 8)
            }
        }
    
        val installedCommandDefinitions: windows.applicationmodel.voicecommands.IMapView_String_VoiceCommandDefinition? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandDefinitionManagerStatics_7(factory("Windows.ApplicationModel.VoiceCommands.VoiceCommandDefinitionManager", guidOf(0x8fe7a69eu, 0x67eu, 0x4f16u, 0xa18c5b17e9499940uL)), out.ptr))
            out.value?.let { windows.applicationmodel.voicecommands.IMapView_String_VoiceCommandDefinition(it) }
        }
    
    }
}

private fun abiIVoiceCommandDisambiguationResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VoiceCommandDisambiguationResult(ptr: COpaquePointer) : Inspectable(ptr) {
    val selectedItem: windows.applicationmodel.voicecommands.VoiceCommandContentTile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandDisambiguationResult_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandContentTile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xecc68cfeu, 0xc9acu, 0x45dfu, 0xa8eafeea08ef9c5euL)
    }
}

private fun abiIVoiceCommandResponse_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandResponse_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandResponse_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandResponse_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandResponse_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandResponse_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVector_VoiceCommandContentTile: CValue<GUID> get() = guidOf(0xe45fe700u, 0xea08u, 0x5172u, 0xb88cc4b3e048c3e8uL)

private fun abiIVector_1_6_4421(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_7_4422(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IVectorView_VoiceCommandContentTile: CValue<GUID> get() = guidOf(0xcb2c6693u, 0x1fc9u, 0x5b95u, 0x99b57239679619b9uL)

class IVectorView_VoiceCommandContentTile(ptr: COpaquePointer) : ComVector<windows.applicationmodel.voicecommands.VoiceCommandContentTile?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.voicecommands.VoiceCommandContentTile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_4380(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandContentTile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_4381(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcb2c6693u, 0x1fc9u, 0x5b95u, 0x99b57239679619b9uL)
    }
}

private fun abiIVector_1_8_4423(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_10_4424(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_11_4425(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVector_1_12_4426(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVector_1_13_4427(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVector_1_14_4428(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVector_1_15_4429(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

class IVector_VoiceCommandContentTile(ptr: COpaquePointer) : ComVector<windows.applicationmodel.voicecommands.VoiceCommandContentTile?>(ptr) {
    override operator fun get(index: UInt): windows.applicationmodel.voicecommands.VoiceCommandContentTile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_6_4421(ptr, index, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandContentTile(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVector_1_7_4422(ptr, out.ptr))
        out.value
    }
    fun getView(): windows.applicationmodel.voicecommands.IVectorView_VoiceCommandContentTile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVector_1_8_4423(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.IVectorView_VoiceCommandContentTile(it) }
    }
    operator fun set(index: UInt, value0: windows.applicationmodel.voicecommands.VoiceCommandContentTile?): Unit = memScoped {
        checkHresult(abiIVector_1_10_4424(ptr, index, value0?.ptr))
        Unit
    }
    fun insertAt(index: UInt, value0: windows.applicationmodel.voicecommands.VoiceCommandContentTile?): Unit = memScoped {
        checkHresult(abiIVector_1_11_4425(ptr, index, value0?.ptr))
        Unit
    }
    fun removeAt(index: UInt): Unit = memScoped {
        checkHresult(abiIVector_1_12_4426(ptr, index))
        Unit
    }
    fun append(value0: windows.applicationmodel.voicecommands.VoiceCommandContentTile?): Unit = memScoped {
        checkHresult(abiIVector_1_13_4427(ptr, value0?.ptr))
        Unit
    }
    fun removeAtEnd(): Unit = memScoped {
        checkHresult(abiIVector_1_14_4428(ptr))
        Unit
    }
    fun clear(): Unit = memScoped {
        checkHresult(abiIVector_1_15_4429(ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe45fe700u, 0xea08u, 0x5172u, 0xb88cc4b3e048c3e8uL)
    }
}

private fun abiIVoiceCommandResponse_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandResponseStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandResponseStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IIterable_VoiceCommandContentTile: CValue<GUID> get() = guidOf(0xbd13249bu, 0x8099u, 0x5573u, 0xbf747457796e92e5uL)

val IID_IIterator_VoiceCommandContentTile: CValue<GUID> get() = guidOf(0x968d589cu, 0x710u, 0x52f0u, 0x85ed112fac4cff35uL)

class IIterator_VoiceCommandContentTile(ptr: COpaquePointer) : ComIterator<windows.applicationmodel.voicecommands.VoiceCommandContentTile?>(ptr) {
    override val current: windows.applicationmodel.voicecommands.VoiceCommandContentTile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterator_1_6_4407(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandContentTile(it) }
    }
    override val hasCurrent: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_7_4408(ptr, out.ptr))
        out.value.toInt() != 0
    }
    override fun moveNext(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIIterator_1_8_4409(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x968d589cu, 0x710u, 0x52f0u, 0x85ed112fac4cff35uL)
    }
}

class IIterable_VoiceCommandContentTile(ptr: COpaquePointer) : ComIterable<windows.applicationmodel.voicecommands.VoiceCommandContentTile?>(ptr) {
    override fun first(): windows.applicationmodel.voicecommands.IIterator_VoiceCommandContentTile? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIIterable_1_6_4410(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.IIterator_VoiceCommandContentTile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbd13249bu, 0x8099u, 0x5573u, 0xbf747457796e92e5uL)
    }
}

private fun abiIVoiceCommandResponseStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVoiceCommandResponseStatics_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVoiceCommandResponseStatics_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

class VoiceCommandResponse(ptr: COpaquePointer) : Inspectable(ptr) {
    var message: windows.applicationmodel.voicecommands.VoiceCommandUserMessage?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandResponse_6(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandUserMessage(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVoiceCommandResponse_7(ptr, value?.ptr))
        }
    var repeatMessage: windows.applicationmodel.voicecommands.VoiceCommandUserMessage?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandResponse_8(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandUserMessage(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIVoiceCommandResponse_9(ptr, value?.ptr))
        }
    var appLaunchArgument: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandResponse_10(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVoiceCommandResponse_11(ptr, h0))
        }
    val voiceCommandContentTiles: windows.applicationmodel.voicecommands.IVector_VoiceCommandContentTile? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandResponse_12(ptr, out.ptr))
        out.value?.let { windows.applicationmodel.voicecommands.IVector_VoiceCommandContentTile(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x284b30eu, 0x8a3bu, 0x4cc4u, 0xa6a1cad5be2716b5uL)
        val maxSupportedVoiceCommandContentTiles: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIVoiceCommandResponseStatics_6(factory("Windows.ApplicationModel.VoiceCommands.VoiceCommandResponse", guidOf(0x2932f813u, 0xd3bu, 0x49f2u, 0x96dd625019bd3b5duL)), out.ptr))
            out.value
        }
    
        fun createResponse(userMessage: windows.applicationmodel.voicecommands.VoiceCommandUserMessage?): windows.applicationmodel.voicecommands.VoiceCommandResponse? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandResponseStatics_7(factory("Windows.ApplicationModel.VoiceCommands.VoiceCommandResponse", guidOf(0x2932f813u, 0xd3bu, 0x49f2u, 0x96dd625019bd3b5duL)), userMessage?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandResponse(it) }
        }
    
        fun createResponse(message: windows.applicationmodel.voicecommands.VoiceCommandUserMessage?, contentTiles: Inspectable?): windows.applicationmodel.voicecommands.VoiceCommandResponse? = memScoped {
            val q1 = contentTiles?.let { query(it.ptr, guidOf(0xbd13249bu, 0x8099u, 0x5573u, 0xbf747457796e92e5uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandResponseStatics_8(factory("Windows.ApplicationModel.VoiceCommands.VoiceCommandResponse", guidOf(0x2932f813u, 0xd3bu, 0x49f2u, 0x96dd625019bd3b5duL)), message?.ptr, q1, out.ptr))
            out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandResponse(it) }
        }
    
        fun createResponseForPrompt(message: windows.applicationmodel.voicecommands.VoiceCommandUserMessage?, repeatMessage: windows.applicationmodel.voicecommands.VoiceCommandUserMessage?): windows.applicationmodel.voicecommands.VoiceCommandResponse? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandResponseStatics_9(factory("Windows.ApplicationModel.VoiceCommands.VoiceCommandResponse", guidOf(0x2932f813u, 0xd3bu, 0x49f2u, 0x96dd625019bd3b5duL)), message?.ptr, repeatMessage?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandResponse(it) }
        }
    
        fun createResponseForPrompt(message: windows.applicationmodel.voicecommands.VoiceCommandUserMessage?, repeatMessage: windows.applicationmodel.voicecommands.VoiceCommandUserMessage?, contentTiles: Inspectable?): windows.applicationmodel.voicecommands.VoiceCommandResponse? = memScoped {
            val q2 = contentTiles?.let { query(it.ptr, guidOf(0xbd13249bu, 0x8099u, 0x5573u, 0xbf747457796e92e5uL)) }
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandResponseStatics_10(factory("Windows.ApplicationModel.VoiceCommands.VoiceCommandResponse", guidOf(0x2932f813u, 0xd3bu, 0x49f2u, 0x96dd625019bd3b5duL)), message?.ptr, repeatMessage?.ptr, q2, out.ptr))
            out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandResponse(it) }
        }
    
    }
}

val IID_IAsyncOperation_VoiceCommand: CValue<GUID> get() = guidOf(0x815f1854u, 0x4d79u, 0x570du, 0x9b575b47e282cd66uL)

private fun abiIVoiceCommandServiceConnection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IAsyncOperation_VoiceCommandConfirmationResult: CValue<GUID> get() = guidOf(0x3b39db5fu, 0xd2a4u, 0x5d88u, 0x851fe9a0ea0d947euL)

private fun abiIVoiceCommandServiceConnection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

val IID_IAsyncOperation_VoiceCommandDisambiguationResult: CValue<GUID> get() = guidOf(0xb03d44c8u, 0x60fu, 0x5b98u, 0x953afd1eb1d46abcuL)

private fun abiIVoiceCommandServiceConnection_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVoiceCommandServiceConnection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVoiceCommandServiceConnection_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVoiceCommandServiceConnection_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVoiceCommandServiceConnection_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVoiceCommandServiceConnection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandServiceConnectionStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

class VoiceCommandServiceConnection(ptr: COpaquePointer) : Inspectable(ptr) {
    suspend fun getVoiceCommandAsync(): windows.applicationmodel.voicecommands.VoiceCommand? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandServiceConnection_6(ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x1024f849u, 0xb4a1u, 0x52e6u, 0xb7716d2f08c30e63uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.voicecommands.VoiceCommand(it) }
            }
        }
    }
    suspend fun requestConfirmationAsync(response: windows.applicationmodel.voicecommands.VoiceCommandResponse?): windows.applicationmodel.voicecommands.VoiceCommandConfirmationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandServiceConnection_7(ptr, response?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xf5244cb8u, 0xf912u, 0x50c9u, 0xb218d7a0403971aauL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandConfirmationResult(it) }
            }
        }
    }
    suspend fun requestDisambiguationAsync(response: windows.applicationmodel.voicecommands.VoiceCommandResponse?): windows.applicationmodel.voicecommands.VoiceCommandDisambiguationResult? {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandServiceConnection_8(ptr, response?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0x46b96890u, 0x2942u, 0x5564u, 0x82d831a4851bd7b8uL)) { op ->
            memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(call1(op, 8, address(out.ptr)))
                out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandDisambiguationResult(it) }
            }
        }
    }
    suspend fun reportProgressAsync(response: windows.applicationmodel.voicecommands.VoiceCommandResponse?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandServiceConnection_9(ptr, response?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportSuccessAsync(response: windows.applicationmodel.voicecommands.VoiceCommandResponse?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandServiceConnection_10(ptr, response?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun reportFailureAsync(response: windows.applicationmodel.voicecommands.VoiceCommandResponse?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandServiceConnection_11(ptr, response?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    suspend fun requestAppLaunchAsync(response: windows.applicationmodel.voicecommands.VoiceCommandResponse?): Unit {
        val operation = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandServiceConnection_12(ptr, response?.ptr, out.ptr))
            out.value!!
        }
        return await(operation, 6, guidOf(0xa4ed5c81u, 0x76c9u, 0x40bdu, 0x8be6b1d90fb20ae7uL)) { op ->
            results(op, 8)
        }
    }
    val language: windows.globalization.Language? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandServiceConnection_13(ptr, out.ptr))
        out.value?.let { windows.globalization.Language(it) }
    }
    fun onVoiceCommandCompleted(handler: (windows.applicationmodel.voicecommands.VoiceCommandServiceConnection?, windows.applicationmodel.voicecommands.VoiceCommandCompletedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 14, 15, delegate2(guidOf(0x780a6352u, 0xb400u, 0x5767u, 0x993b90875710d937uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.applicationmodel.voicecommands.VoiceCommandServiceConnection(it) }
            val p1 = lent(a1) { windows.applicationmodel.voicecommands.VoiceCommandCompletedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd894bb9fu, 0x21dau, 0x44a4u, 0x98a2fb131920a9ccuL)
        fun fromAppServiceTriggerDetails(triggerDetails: windows.applicationmodel.appservice.AppServiceTriggerDetails?): windows.applicationmodel.voicecommands.VoiceCommandServiceConnection? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIVoiceCommandServiceConnectionStatics_6(factory("Windows.ApplicationModel.VoiceCommands.VoiceCommandServiceConnection", guidOf(0x370ebffbu, 0x2d34u, 0x42dfu, 0x8770074d0f334697uL)), triggerDetails?.ptr, out.ptr))
            out.value?.let { windows.applicationmodel.voicecommands.VoiceCommandServiceConnection(it) }
        }
    
    }
}

private fun abiIVoiceCommandUserMessage_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandUserMessage_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandUserMessage_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVoiceCommandUserMessage_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class VoiceCommandUserMessage(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor() : this(activate("Windows.ApplicationModel.VoiceCommands.VoiceCommandUserMessage"))
    var displayMessage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandUserMessage_6(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVoiceCommandUserMessage_7(ptr, h0))
        }
    var spokenMessage: String
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVoiceCommandUserMessage_8(ptr, out.ptr))
        takeHstring(out.value)
    }
        set(value) = memScoped {
            val h0 = hstringOf(value)
            checkHresult(abiIVoiceCommandUserMessage_9(ptr, h0))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x674eb3c0u, 0x44f6u, 0x4f07u, 0xb9794c723fc08597uL)
    }
}

