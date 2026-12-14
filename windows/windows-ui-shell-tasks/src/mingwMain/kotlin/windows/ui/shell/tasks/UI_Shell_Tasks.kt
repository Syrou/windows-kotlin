@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.shell.tasks

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIAppTaskContent_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppTaskContent_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppTaskContent_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskContentStatics_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIAppTaskContentStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppTaskContentStatics_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class AppTaskContent(ptr: COpaquePointer) : Inspectable(ptr) {
    fun addButton(text: String, actionUri: windows.foundation.Uri?): Unit = memScoped {
        val h0 = hstringOf(text)
        checkHresult(abiIAppTaskContent_6(ptr, h0, actionUri?.ptr))
        Unit
    }
    fun setTextInput(placeholderText: String, actionUriTemplate: String): Unit = memScoped {
        val h0 = hstringOf(placeholderText)
        val h1 = hstringOf(actionUriTemplate)
        checkHresult(abiIAppTaskContent_7(ptr, h0, h1))
        Unit
    }
    fun setQuestion(question: String): Unit = memScoped {
        val h0 = hstringOf(question)
        checkHresult(abiIAppTaskContent_8(ptr, h0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2411bf59u, 0x1b2du, 0x5b63u, 0x818103d6c2248a68uL)
        fun createPreviewThumbnail(imageUri: windows.foundation.Uri?, executingStep: String): windows.ui.shell.tasks.AppTaskContent? = memScoped {
            val h1 = hstringOf(executingStep)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppTaskContentStatics_7(factory("Windows.UI.Shell.Tasks.AppTaskContent", guidOf(0xaabd19f6u, 0x7afcu, 0x5b1bu, 0x94f65dc9dc9af9e7uL)), imageUri?.ptr, h1, out.ptr))
            out.value?.let { windows.ui.shell.tasks.AppTaskContent(it) }
        }
    
        fun createTextSummaryResult(text: String): windows.ui.shell.tasks.AppTaskContent? = memScoped {
            val h0 = hstringOf(text)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppTaskContentStatics_8(factory("Windows.UI.Shell.Tasks.AppTaskContent", guidOf(0xaabd19f6u, 0x7afcu, 0x5b1bu, 0x94f65dc9dc9af9e7uL)), h0, out.ptr))
            out.value?.let { windows.ui.shell.tasks.AppTaskContent(it) }
        }
    
        val maxButtons: UInt get() = memScoped {
            val out = alloc<UIntVar>()
            checkHresult(abiIAppTaskContentStatics_10(factory("Windows.UI.Shell.Tasks.AppTaskContent", guidOf(0xaabd19f6u, 0x7afcu, 0x5b1bu, 0x94f65dc9dc9af9e7uL)), out.ptr))
            out.value
        }
    
    }
}

private fun abiIAppTaskInfo_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIAppTaskInfo_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIAppTaskInfo_8(self: COpaquePointer?, a0: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIAppTaskInfo_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIAppTaskInfo_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfo_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfo_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfo_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfo_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfo_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfo_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

val IID_IReference_DateTime: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)

private fun abiIReference_1_6_22999(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IReference_DateTime(ptr: COpaquePointer) : Inspectable(ptr) {
    val value: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIReference_1_6_22999(ptr, out))
        windows.foundation.DateTime.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5541d8a7u, 0x497cu, 0x5aa4u, 0x86fc7713adbf2a2cuL)
    }
}

private fun abiIAppTaskInfo_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfo2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfo2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfo2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfoStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIAppTaskInfoStatics_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5))

class AppTaskInfo(ptr: COpaquePointer) : Inspectable(ptr) {
    fun remove(): Unit = memScoped {
        checkHresult(abiIAppTaskInfo_6(ptr))
        Unit
    }
    fun update(state: Int, content: windows.ui.shell.tasks.AppTaskContent?): Unit = memScoped {
        checkHresult(abiIAppTaskInfo_7(ptr, state, content?.ptr))
        Unit
    }
    fun updateState(state: Int): Unit = memScoped {
        checkHresult(abiIAppTaskInfo_8(ptr, state))
        Unit
    }
    fun updateTitles(title: String, subtitle: String): Unit = memScoped {
        val h0 = hstringOf(title)
        val h1 = hstringOf(subtitle)
        checkHresult(abiIAppTaskInfo_9(ptr, h0, h1))
        Unit
    }
    fun getExecutingStep(): String = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppTaskInfo_11(ptr, out.ptr))
        takeHstring(out.value)
    }
    val title: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppTaskInfo_12(ptr, out.ptr))
        takeHstring(out.value)
    }
    val subtitle: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppTaskInfo_13(ptr, out.ptr))
        takeHstring(out.value)
    }
    val deepLink: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppTaskInfo_14(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val iconUri: windows.foundation.Uri? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppTaskInfo_15(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
    val state: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiIAppTaskInfo_16(ptr, out.ptr))
        out.value
    }
    val startTime: windows.foundation.DateTime get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiIAppTaskInfo_17(ptr, out))
        windows.foundation.DateTime.read(out)
    }
    val endTime: windows.ui.shell.tasks.IReference_DateTime? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppTaskInfo_18(ptr, out.ptr))
        out.value?.let { windows.ui.shell.tasks.IReference_DateTime(it) }
    }
    val id: String get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIAppTaskInfo2_6(query(this@AppTaskInfo.ptr, guidOf(0xad724d71u, 0xf137u, 0x51c0u, 0x81113552436bf447uL)), out.ptr))
        takeHstring(out.value)
    }
    val hiddenByUser: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIAppTaskInfo2_7(query(this@AppTaskInfo.ptr, guidOf(0xad724d71u, 0xf137u, 0x51c0u, 0x81113552436bf447uL)), out.ptr))
        out.value.toInt() != 0
    }
    fun updateDeepLink(deepLink: windows.foundation.Uri?): Unit = memScoped {
        checkHresult(abiIAppTaskInfo2_8(query(this@AppTaskInfo.ptr, guidOf(0xad724d71u, 0xf137u, 0x51c0u, 0x81113552436bf447uL)), deepLink?.ptr))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6720eed6u, 0x435bu, 0x5db9u, 0xbe669343b70654f7uL)
        fun isSupported(): Boolean = memScoped {
            val out = alloc<UByteVar>()
            checkHresult(abiIAppTaskInfoStatics_6(factory("Windows.UI.Shell.Tasks.AppTaskInfo", guidOf(0xa0b0434fu, 0xc640u, 0x5800u, 0x88c9d7691ac2f48fuL)), out.ptr))
            out.value.toInt() != 0
        }
    
        fun create(title: String, subtitle: String, deepLink: windows.foundation.Uri?, iconUri: windows.foundation.Uri?, content: windows.ui.shell.tasks.AppTaskContent?): windows.ui.shell.tasks.AppTaskInfo? = memScoped {
            val h0 = hstringOf(title)
            val h1 = hstringOf(subtitle)
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIAppTaskInfoStatics_8(factory("Windows.UI.Shell.Tasks.AppTaskInfo", guidOf(0xa0b0434fu, 0xc640u, 0x5800u, 0x88c9d7691ac2f48fuL)), h0, h1, deepLink?.ptr, iconUri?.ptr, content?.ptr, out.ptr))
            out.value?.let { windows.ui.shell.tasks.AppTaskInfo(it) }
        }
    
    }
}

private fun abiIAppTaskResultAssetFactory_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

class AppTaskResultAsset(ptr: COpaquePointer) : Inspectable(ptr) {
    constructor(name: String, context: String, iconUri: windows.foundation.Uri?, assetUri: windows.foundation.Uri?) : this(newAppTaskResultAsset0(name, context, iconUri, assetUri))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x75d0c2b3u, 0x8a31u, 0x5f8fu, 0xbda4bdca96e95532uL)
    }
}

private fun newAppTaskResultAsset0(name: String, context: String, iconUri: windows.foundation.Uri?, assetUri: windows.foundation.Uri?): COpaquePointer = memScoped {
    val h0 = hstringOf(name)
    val h1 = hstringOf(context)
    val out = alloc<COpaquePointerVar>()
    checkHresult(abiIAppTaskResultAssetFactory_6(factory("Windows.UI.Shell.Tasks.AppTaskResultAsset", guidOf(0x334d9dfu, 0xe06u, 0x5999u, 0xba4185d72e980085uL)), h0, h1, iconUri?.ptr, assetUri?.ptr, out.ptr))
    out.value!!
}

object AppTaskState {
    const val Running: Int = 0
    const val Completed: Int = 1
    const val NeedsAttention: Int = 2
    const val Paused: Int = 3
    const val Error: Int = 4
}

