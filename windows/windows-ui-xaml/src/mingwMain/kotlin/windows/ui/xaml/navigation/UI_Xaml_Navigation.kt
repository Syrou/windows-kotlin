@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.ui.xaml.navigation

import kotlinx.cinterop.*
import windows.runtime.*

private fun abiIFrameNavigationOptions_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameNavigationOptions_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIFrameNavigationOptions_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIFrameNavigationOptions_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class FrameNavigationOptions(ptr: COpaquePointer) : Inspectable(ptr) {
    var isNavigationStackEnabled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiIFrameNavigationOptions_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiIFrameNavigationOptions_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    var transitionInfoOverride: windows.ui.xaml.media.animation.NavigationTransitionInfo?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIFrameNavigationOptions_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.NavigationTransitionInfo(it) }
    }
        set(value) = memScoped {
            checkHresult(abiIFrameNavigationOptions_9(ptr, value?.ptr))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb539ad2au, 0x9fb7u, 0x520au, 0x8f4157a50c59cf92uL)
    }
}

private fun abiINavigatingCancelEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigatingCancelEventArgs_7(self: COpaquePointer?, a0: UByte): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiINavigatingCancelEventArgs_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigatingCancelEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigatingCancelEventArgs2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NavigatingCancelEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    var cancel: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINavigatingCancelEventArgs_6(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINavigatingCancelEventArgs_7(ptr, (if (value) 1 else 0).toUByte()))
        }
    val navigationMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINavigatingCancelEventArgs_8(ptr, out.ptr))
        out.value
    }
    val parameter: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINavigatingCancelEventArgs2_6(query(this@NavigatingCancelEventArgs.ptr, guidOf(0x5407b704u, 0x8147u, 0x4343u, 0x838fdd1ee908c137uL)), out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val navigationTransitionInfo: windows.ui.xaml.media.animation.NavigationTransitionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINavigatingCancelEventArgs2_7(query(this@NavigatingCancelEventArgs.ptr, guidOf(0x5407b704u, 0x8147u, 0x4343u, 0x838fdd1ee908c137uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.NavigationTransitionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfd1d67aeu, 0xeafbu, 0x4079u, 0xbe806dc92a03aedfuL)
    }
}

object NavigationCacheMode {
    const val Disabled: Int = 0
    const val Required: Int = 1
    const val Enabled: Int = 2
}

private fun abiINavigationEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationEventArgs_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationEventArgs_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationEventArgs_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationEventArgs2_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class NavigationEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val content: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINavigationEventArgs_6(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val parameter: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINavigationEventArgs_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val navigationMode: Int get() = memScoped {
        val out = alloc<IntVar>()
        checkHresult(abiINavigationEventArgs_9(ptr, out.ptr))
        out.value
    }
    var uri: windows.foundation.Uri?
        get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINavigationEventArgs_10(ptr, out.ptr))
        out.value?.let { windows.foundation.Uri(it) }
    }
        set(value) = memScoped {
            checkHresult(abiINavigationEventArgs_11(ptr, value?.ptr))
        }
    val navigationTransitionInfo: windows.ui.xaml.media.animation.NavigationTransitionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiINavigationEventArgs2_6(query(this@NavigationEventArgs.ptr, guidOf(0xdbff71d9u, 0x979au, 0x4b2eu, 0xa49b3bb17fdef574uL)), out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.NavigationTransitionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6aa9834u, 0x6691u, 0x44d1u, 0xbdf758820c27b0d0uL)
    }
}

private fun abiINavigationFailedEventArgs_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationFailedEventArgs_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiINavigationFailedEventArgs_8(self: COpaquePointer?, a0: UByte): Int = method(self, 8).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

class NavigationFailedEventArgs(ptr: COpaquePointer) : Inspectable(ptr) {
    val exception: windows.foundation.HResult get() = memScoped {
        val out = allocArray<LongVar>(1)
        checkHresult(abiINavigationFailedEventArgs_6(ptr, out))
        windows.foundation.HResult.read(out)
    }
    var handled: Boolean
        get() = memScoped {
        val out = alloc<UByteVar>()
        checkHresult(abiINavigationFailedEventArgs_7(ptr, out.ptr))
        out.value.toInt() != 0
    }
        set(value) = memScoped {
            checkHresult(abiINavigationFailedEventArgs_8(ptr, (if (value) 1 else 0).toUByte()))
        }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x11c1dff7u, 0x36c2u, 0x4102u, 0xb2ef0217a97289b3uL)
    }
}

object NavigationMode {
    const val New: Int = 0
    const val Back: Int = 1
    const val Forward: Int = 2
    const val Refresh: Int = 3
}

private fun abiIPageStackEntry_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPageStackEntry_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIPageStackEntryStatics_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

class PageStackEntry(ptr: COpaquePointer) : Inspectable(ptr) {
    val parameter: Inspectable? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPageStackEntry_7(ptr, out.ptr))
        out.value?.let { Inspectable(it) }
    }
    val navigationTransitionInfo: windows.ui.xaml.media.animation.NavigationTransitionInfo? get() = memScoped {
        val out = alloc<COpaquePointerVar>()
        checkHresult(abiIPageStackEntry_8(ptr, out.ptr))
        out.value?.let { windows.ui.xaml.media.animation.NavigationTransitionInfo(it) }
    }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xef8814a6u, 0x9388u, 0x4acau, 0x8572405194069080uL)
        val sourcePageTypeProperty: windows.ui.xaml.DependencyProperty? get() = memScoped {
            val out = alloc<COpaquePointerVar>()
            checkHresult(abiIPageStackEntryStatics_6(factory("Windows.UI.Xaml.Navigation.PageStackEntry", guidOf(0xaceff8e3u, 0x246cu, 0x4033u, 0x9f0101cb0da5254euL)), out.ptr))
            out.value?.let { windows.ui.xaml.DependencyProperty(it) }
        }
    
    }
}

