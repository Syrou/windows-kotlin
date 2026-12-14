@file:OptIn(ExperimentalForeignApi::class)

import kotlinx.cinterop.*
import windows.win32.globalization.LCIDToLocaleName
import windows.win32.system.systemservices.LOCALE_NAME_MAX_LENGTH
import windows.win32.ui.input.keyboardandmouse.GetKeyboardLayout
import windows.win32.ui.input.keyboardandmouse.GetKeyboardLayoutList
import windows.win32.ui.input.keyboardandmouse.GetKeyboardLayoutNameW
import windows.win32.ui.windowsandmessaging.KL_NAMELENGTH

fun main() {
    val active = GetKeyboardLayout(0u).toLong()
    println("this thread types ${languageOf(active)} with keyboard layout ${layoutName() ?: "unknown"}")
    println("layouts loaded: ${loadedLayouts().joinToString { languageOf(it) }}")
}

fun layoutName(): String? = memScoped {
    val name = allocArray<UShortVar>(KL_NAMELENGTH.toInt())
    if (GetKeyboardLayoutNameW(name) == 0) null else name.toKString()
}

fun loadedLayouts(): List<Long> = memScoped {
    val count = GetKeyboardLayoutList(0, null)
    val layouts = allocArray<COpaquePointerVar>(count)
    List(GetKeyboardLayoutList(count, layouts)) { layouts[it].toLong() }
}

fun languageOf(layout: Long): String = memScoped {
    val language = (layout and 0xffff).toUInt()
    val name = allocArray<UShortVar>(LOCALE_NAME_MAX_LENGTH.toInt())
    if (LCIDToLocaleName(language, name, LOCALE_NAME_MAX_LENGTH.toInt(), 0u) == 0) "language 0x${language.toString(16)}" else name.toKString()
}
