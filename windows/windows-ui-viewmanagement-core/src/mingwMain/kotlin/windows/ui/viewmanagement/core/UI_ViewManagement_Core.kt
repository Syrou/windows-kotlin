@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.viewmanagement.core

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiICoreFrameworkInputViewStatics_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICoreFrameworkInputViewStatics_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreFrameworkInputView(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onPrimaryViewAnimationStarting(handler: (windows.ui.viewmanagement.core.CoreFrameworkInputView?, windows.ui.viewmanagement.core.CoreFrameworkInputViewAnimationStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0xcfd46669u, 0xe5au, 0x5c60u, 0xa8a2dc2d899789dauL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.core.CoreFrameworkInputView(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.core.CoreFrameworkInputViewAnimationStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onOcclusionsChanged(handler: (windows.ui.viewmanagement.core.CoreFrameworkInputView?, windows.ui.viewmanagement.core.CoreFrameworkInputViewOcclusionsChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 8, 9, delegate2(guidOf(0xd081e63bu, 0xb7c7u, 0x5859u, 0x8a08bb19bf0c90b2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.core.CoreFrameworkInputView(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.core.CoreFrameworkInputViewOcclusionsChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd77c94aeu, 0x46b8u, 0x5d4au, 0x94898ddec3d639a6uL)
        fun getForUIContext(context: windows.ui.UIContext?): windows.ui.viewmanagement.core.CoreFrameworkInputView? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreFrameworkInputViewStatics_6(factory("Windows.UI.ViewManagement.Core.CoreFrameworkInputView", guidOf(0x6eebd9b6u, 0xeac2u, 0x5f8bu, 0x975f772ee3e42eebuL)), context?.ptr, out.ptr))
            out.value?.let { windows.ui.viewmanagement.core.CoreFrameworkInputView(it) }
        }
    
        fun getForCurrentView(): windows.ui.viewmanagement.core.CoreFrameworkInputView? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreFrameworkInputViewStatics_7(factory("Windows.UI.ViewManagement.Core.CoreFrameworkInputView", guidOf(0x6eebd9b6u, 0xeac2u, 0x5f8bu, 0x975f772ee3e42eebuL)), out.ptr))
            out.value?.let { windows.ui.viewmanagement.core.CoreFrameworkInputView(it) }
        }
    
    }
}

val IID_IVectorView_CoreInputViewOcclusion: CValue<GUID> get() = guidOf(0xe0963578u, 0xa246u, 0x5680u, 0x86d127519423e212uL)

private fun abiIVectorView_1_6_23590(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIVectorView_1_7_23591(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class IVectorView_CoreInputViewOcclusion(ptr: COpaquePointer) : ComVector<windows.ui.viewmanagement.core.CoreInputViewOcclusion?>(ptr) {
    override operator fun get(index: UInt): windows.ui.viewmanagement.core.CoreInputViewOcclusion? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIVectorView_1_6_23590(ptr, index, out.ptr))
        out.value?.let { windows.ui.viewmanagement.core.CoreInputViewOcclusion(it) }
    }
    override val size: UInt get() = memScoped {
        val out = alloc<UIntVar>()
        checkHresult(abiIVectorView_1_7_23591(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe0963578u, 0xa246u, 0x5680u, 0x86d127519423e212uL)
    }
}

private fun abiICoreFrameworkInputViewAnimationStartingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreFrameworkInputViewAnimationStartingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreFrameworkInputViewAnimationStartingEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreFrameworkInputViewAnimationStartingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val occlusions: windows.ui.viewmanagement.core.IVectorView_CoreInputViewOcclusion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreFrameworkInputViewAnimationStartingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.core.IVectorView_CoreInputViewOcclusion(it) }
    }
    val frameworkAnimationRecommended: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreFrameworkInputViewAnimationStartingEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
    val animationDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreFrameworkInputViewAnimationStartingEventArgs_8(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc0ec901cu, 0xbba4u, 0x501bu, 0xae8b65c9e756a719uL)
    }
}

private fun abiICoreFrameworkInputViewOcclusionsChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreFrameworkInputViewOcclusionsChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreFrameworkInputViewOcclusionsChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val occlusions: windows.ui.viewmanagement.core.IVectorView_CoreInputViewOcclusion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreFrameworkInputViewOcclusionsChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.core.IVectorView_CoreInputViewOcclusion(it) }
    }
    val handled: Boolean get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreFrameworkInputViewOcclusionsChangedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf36f4949u, 0xc82cu, 0x53d1u, 0xa75d2b2baf0d9b0duL)
    }
}

private fun abiICoreInputView_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputView_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputView_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputView2_10(self: COpaquePointer?, a0: Long, a1: Int, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiICoreInputView3_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputView3_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICoreInputView3_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputView5_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiICoreInputViewStatics2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICoreInputViewStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreInputView(ptr: COpaquePointer) : Inspectable(ptr) {
    fun onOcclusionsChanged(handler: (windows.ui.viewmanagement.core.CoreInputView?, windows.ui.viewmanagement.core.CoreInputViewOcclusionsChangedEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(ptr, 6, 7, delegate2(guidOf(0x5adecf04u, 0xedd1u, 0x5133u, 0xabc7582a027f09bbuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.core.CoreInputView(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.core.CoreInputViewOcclusionsChangedEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun getCoreInputViewOcclusions(): windows.ui.viewmanagement.core.IVectorView_CoreInputViewOcclusion? = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreInputView_8(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.core.IVectorView_CoreInputViewOcclusion(it) }
    }
    fun tryShowPrimaryView(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputView_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun tryHidePrimaryView(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputView_10(ptr, out.ptr))
        out.value.toInt() != 0
    }
    fun onXYFocusTransferringFromPrimaryView(handler: (windows.ui.viewmanagement.core.CoreInputView?, windows.ui.viewmanagement.core.CoreInputViewTransferringXYFocusEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreInputView.ptr, guidOf(0xed726c1u, 0xe09au, 0x4ae8u, 0xaedfdfa4857d1a01uL)), 6, 7, delegate2(guidOf(0x881e8198u, 0x7ff6u, 0x5cd9u, 0x8a646dd4292267aduL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.core.CoreInputView(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.core.CoreInputViewTransferringXYFocusEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onXYFocusTransferredToPrimaryView(handler: (windows.ui.viewmanagement.core.CoreInputView?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreInputView.ptr, guidOf(0xed726c1u, 0xe09au, 0x4ae8u, 0xaedfdfa4857d1a01uL)), 8, 9, delegate2(guidOf(0x2bc0e7f6u, 0xc772u, 0x56e0u, 0x9439650666c78d0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.core.CoreInputView(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun tryTransferXYFocusToPrimaryView(origin: windows.foundation.Rect, direction: Int): Boolean = memScoped {
        val s0 = allocArray<LongVar>(2)
        origin.write(s0)
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputView2_10(query(this@CoreInputView.ptr, guidOf(0xed726c1u, 0xe09au, 0x4ae8u, 0xaedfdfa4857d1a01uL)), byValue(s0, 16L), direction, out.ptr))
        out.value.toInt() != 0
    }
    fun tryShow(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputView3_6(query(this@CoreInputView.ptr, guidOf(0xbc941653u, 0x3ab9u, 0x4849u, 0x8f5846e7f0353cfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun tryShow(type: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputView3_7(query(this@CoreInputView.ptr, guidOf(0xbc941653u, 0x3ab9u, 0x4849u, 0x8f5846e7f0353cfcuL)), type, out.ptr))
        out.value.toInt() != 0
    }
    fun tryHide(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputView3_8(query(this@CoreInputView.ptr, guidOf(0xbc941653u, 0x3ab9u, 0x4849u, 0x8f5846e7f0353cfcuL)), out.ptr))
        out.value.toInt() != 0
    }
    fun onPrimaryViewShowing(handler: (windows.ui.viewmanagement.core.CoreInputView?, windows.ui.viewmanagement.core.CoreInputViewShowingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreInputView.ptr, guidOf(0x2863d6u, 0xd9efu, 0x57ebu, 0x8cef77f6ce1b7ee7uL)), 6, 7, delegate2(guidOf(0xa300e2f9u, 0x737bu, 0x5330u, 0x8ea268e7a3aaedb2uL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.core.CoreInputView(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.core.CoreInputViewShowingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPrimaryViewHiding(handler: (windows.ui.viewmanagement.core.CoreInputView?, windows.ui.viewmanagement.core.CoreInputViewHidingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreInputView.ptr, guidOf(0x2863d6u, 0xd9efu, 0x57ebu, 0x8cef77f6ce1b7ee7uL)), 8, 9, delegate2(guidOf(0x3188afc6u, 0x4b93u, 0x58a0u, 0xb5b0cbed65be0c7euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.core.CoreInputView(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.core.CoreInputViewHidingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun isKindSupported(type: Int): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputView5_6(query(this@CoreInputView.ptr, guidOf(0x136316e0u, 0xc6d5u, 0x5c57u, 0x811e1ad8a99ba6abuL)), type, out.ptr))
        out.value.toInt() != 0
    }
    fun onSupportedKindsChanged(handler: (windows.ui.viewmanagement.core.CoreInputView?, Inspectable?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreInputView.ptr, guidOf(0x136316e0u, 0xc6d5u, 0x5c57u, 0x811e1ad8a99ba6abuL)), 7, 8, delegate2(guidOf(0x2bc0e7f6u, 0xc772u, 0x56e0u, 0x9439650666c78d0cuL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.core.CoreInputView(it) }
            val p1 = lent(a1) { Inspectable(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }
    fun onPrimaryViewAnimationStarting(handler: (windows.ui.viewmanagement.core.CoreInputView?, windows.ui.viewmanagement.core.CoreInputViewAnimationStartingEventArgs?) -> Unit): AutoCloseable = memScoped {
        subscribe(query(this@CoreInputView.ptr, guidOf(0x136316e0u, 0xc6d5u, 0x5c57u, 0x811e1ad8a99ba6abuL)), 9, 10, delegate2(guidOf(0x70cc1cfu, 0x2c3au, 0x5e23u, 0xa0aa0dabe6d4d27euL)) { a0, a1 ->
            val p0 = lent(a0) { windows.ui.viewmanagement.core.CoreInputView(it) }
            val p1 = lent(a1) { windows.ui.viewmanagement.core.CoreInputViewAnimationStartingEventArgs(it) }
            handler(p0, p1)
            p0?.release()
            p1?.release()
        })
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc770cd7au, 0x7001u, 0x4c32u, 0xbf9425c1f554cbf1uL)
        fun getForUIContext(context: windows.ui.UIContext?): windows.ui.viewmanagement.core.CoreInputView? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreInputViewStatics2_6(factory("Windows.UI.ViewManagement.Core.CoreInputView", guidOf(0x7ebc0862u, 0xd049u, 0x4e52u, 0x87b01e90e98c49eduL)), context?.ptr, out.ptr))
            out.value?.let { windows.ui.viewmanagement.core.CoreInputView(it) }
        }
    
        fun getForCurrentView(): windows.ui.viewmanagement.core.CoreInputView? = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiICoreInputViewStatics_6(factory("Windows.UI.ViewManagement.Core.CoreInputView", guidOf(0x7d9b97cdu, 0xedbeu, 0x49cfu, 0xa54f337de052907fuL)), out.ptr))
            out.value?.let { windows.ui.viewmanagement.core.CoreInputView(it) }
        }
    
    }
}

private fun abiICoreInputViewAnimationStartingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputViewAnimationStartingEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputViewAnimationStartingEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreInputViewAnimationStartingEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreInputViewAnimationStartingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val occlusions: windows.ui.viewmanagement.core.IVectorView_CoreInputViewOcclusion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreInputViewAnimationStartingEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.core.IVectorView_CoreInputViewOcclusion(it) }
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputViewAnimationStartingEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreInputViewAnimationStartingEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    val animationDuration: windows.foundation.TimeSpan get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiICoreInputViewAnimationStartingEventArgs_9(ptr, out))
        windows.foundation.TimeSpan.read(out)
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa9144af2u, 0xb55cu, 0x5ea1u, 0xb8ab5340f3e94897uL)
    }
}

private fun abiICoreInputViewHidingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreInputViewHidingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun tryCancel(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputViewHidingEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xeada47bdu, 0xbac5u, 0x5336u, 0x848d41083584daaduL)
    }
}

object CoreInputViewKind {
    const val Default: Int = 0
    const val Keyboard: Int = 1
    const val Handwriting: Int = 2
    const val Emoji: Int = 3
    const val Symbols: Int = 4
    const val Clipboard: Int = 5
    const val Dictation: Int = 6
    const val Gamepad: Int = 7
}

private fun abiICoreInputViewOcclusion_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputViewOcclusion_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreInputViewOcclusion(ptr: COpaquePointer) : Inspectable(ptr) {
    val occludingRect: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICoreInputViewOcclusion_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val occlusionKind: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreInputViewOcclusion_7(ptr, out.ptr))
        out.value
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcc36ce06u, 0x3865u, 0x4177u, 0xb5f58b65e0b9ce84uL)
    }
}

object CoreInputViewOcclusionKind {
    const val Docked: Int = 0
    const val Floating: Int = 1
    const val Overlay: Int = 2
}

private fun abiICoreInputViewOcclusionsChangedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputViewOcclusionsChangedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputViewOcclusionsChangedEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class CoreInputViewOcclusionsChangedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val occlusions: windows.ui.viewmanagement.core.IVectorView_CoreInputViewOcclusion? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiICoreInputViewOcclusionsChangedEventArgs_6(ptr, out.ptr))
        out.value?.let { windows.ui.viewmanagement.core.IVectorView_CoreInputViewOcclusion(it) }
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputViewOcclusionsChangedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreInputViewOcclusionsChangedEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbe1027e8u, 0xb3eeu, 0x4df7u, 0x955489cdc66082c2uL)
    }
}

private fun abiICoreInputViewShowingEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class CoreInputViewShowingEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    fun tryCancel(): Boolean = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputViewShowingEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xca52261bu, 0xfb9eu, 0x5dafu, 0xa98c262b8b76af50uL)
    }
}

private fun abiICoreInputViewTransferringXYFocusEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputViewTransferringXYFocusEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputViewTransferringXYFocusEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputViewTransferringXYFocusEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiICoreInputViewTransferringXYFocusEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICoreInputViewTransferringXYFocusEventArgs_10(self: COpaquePointer?, a0: UByte): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class CoreInputViewTransferringXYFocusEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val origin: windows.foundation.Rect get() = memScoped {
        val out = allocArray<LongVar>(2)
        checkHresult(abiICoreInputViewTransferringXYFocusEventArgs_6(ptr, out))
        windows.foundation.Rect.read(out)
    }
    val direction: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiICoreInputViewTransferringXYFocusEventArgs_7(ptr, out.ptr))
        out.value
    }
    var transferHandled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputViewTransferringXYFocusEventArgs_9(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreInputViewTransferringXYFocusEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }
    var keepPrimaryViewVisible: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiICoreInputViewTransferringXYFocusEventArgs_11(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiICoreInputViewTransferringXYFocusEventArgs_10(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4de169fu, 0xba02u, 0x4850u, 0x8b55d82d03ba6d7fuL)
    }
}

object CoreInputViewXYFocusTransferDirection {
    const val Up: Int = 0
    const val Right: Int = 1
    const val Down: Int = 2
    const val Left: Int = 3
}

private fun abiIUISettingsController_6(self: COpaquePointer?, a0: UByte): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUISettingsController_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUISettingsController_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUISettingsController_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIUISettingsController_10(self: COpaquePointer?, a0: Double): Int = method(self, 10).toCPointer<CFunction<(Long, Double) -> Int>>()!!(address(self), a0)

val IID_IAsyncOperation_UISettingsController: CValue<GUID> get() = guidOf(0xbc3153c5u, 0x58d0u, 0x5b0bu, 0xa9a51b7cc2faef5fuL)

private fun abiIUISettingsControllerStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class UISettingsController(ptr: COpaquePointer) : Inspectable(ptr) {
    fun setAdvancedEffectsEnabled(value0: Boolean): Unit = memScoped {
        checkHresult(abiIUISettingsController_6(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun setAnimationsEnabled(value0: Boolean): Unit = memScoped {
        checkHresult(abiIUISettingsController_7(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun setAutoHideScrollBars(value0: Boolean): Unit = memScoped {
        checkHresult(abiIUISettingsController_8(ptr, (if (value0) 1 else 0).toUByte()))
        Unit
    }
    fun setMessageDuration(value0: UInt): Unit = memScoped {
        checkHresult(abiIUISettingsController_9(ptr, value0))
        Unit
    }
    fun setTextScaleFactor(value0: Double): Unit = memScoped {
        checkHresult(abiIUISettingsController_10(ptr, value0))
        Unit
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x78a51ac4u, 0x15c0u, 0x5a1bu, 0xa75bacbf9cb8bb9euL)
        suspend fun requestDefaultAsync(): windows.ui.viewmanagement.core.UISettingsController? {
            val operation = memScoped {
                val out = alloc<COpaquePointerVar>()
                checkHresult(abiIUISettingsControllerStatics_6(factory("Windows.UI.ViewManagement.Core.UISettingsController", guidOf(0xeb3c68ccu, 0xc220u, 0x578cu, 0x81197db324ed26a6uL)), out.ptr))
                out.value!!
            }
            return await(operation, 6, guidOf(0x88dda56bu, 0xdfc1u, 0x5165u, 0xac13fc9868bb4ab7uL)) { op ->
                memScoped {
                    val out = alloc<COpaquePointerVar>()
                    checkHresult(call1(op, 8, address(out.ptr)))
                    out.value?.let { windows.ui.viewmanagement.core.UISettingsController(it) }
                }
            }
        }
    
    }
}

