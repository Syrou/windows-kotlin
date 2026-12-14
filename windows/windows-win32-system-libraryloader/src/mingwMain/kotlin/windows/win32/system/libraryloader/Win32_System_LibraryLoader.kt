@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.libraryloader

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(49)

const val FIND_RESOURCE_DIRECTORY_TYPES: UInt = 0x100u

const val FIND_RESOURCE_DIRECTORY_NAMES: UInt = 0x200u

const val FIND_RESOURCE_DIRECTORY_LANGUAGES: UInt = 0x400u

const val RESOURCE_ENUM_LN: UInt = 0x1u

const val RESOURCE_ENUM_MUI: UInt = 0x2u

const val RESOURCE_ENUM_MUI_SYSTEM: UInt = 0x4u

const val RESOURCE_ENUM_VALIDATE: UInt = 0x8u

const val RESOURCE_ENUM_MODULE_EXACT: UInt = 0x10u

const val SUPPORT_LANG_NUMBER: UInt = 0x20u

const val GET_MODULE_HANDLE_EX_FLAG_PIN: UInt = 0x1u

const val GET_MODULE_HANDLE_EX_FLAG_UNCHANGED_REFCOUNT: UInt = 0x2u

const val GET_MODULE_HANDLE_EX_FLAG_FROM_ADDRESS: UInt = 0x4u

const val CURRENT_IMPORT_REDIRECTION_VERSION: UInt = 0x1u

const val LOAD_LIBRARY_OS_INTEGRITY_CONTINUITY: UInt = 0x8000u

fun DisableThreadLibraryCalls(hLibModule: CPointer<*>?): Int = proc(procs, 0, "KERNEL32.dll", "DisableThreadLibraryCalls").toCPointer<CFunction<(Long) -> Int>>()!!(address(hLibModule))

fun DisableThreadLibraryCalls(hLibModule: CValuesRef<*>?): Int = memScoped { DisableThreadLibraryCalls(hLibModule?.getPointer(this)) }

fun FindResourceExW(hModule: CPointer<*>?, lpType: CPointer<*>?, lpName: CPointer<*>?, wLanguage: UShort): COpaquePointer? = proc(procs, 1, "KERNEL32.dll", "FindResourceExW").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(hModule), address(lpType), address(lpName), wLanguage.toInt()).toCPointer<COpaque>()

fun FindResourceExW(hModule: CValuesRef<*>?, lpType: CValuesRef<*>?, lpName: CValuesRef<*>?, wLanguage: UShort): COpaquePointer? = memScoped { FindResourceExW(hModule?.getPointer(this), lpType?.getPointer(this), lpName?.getPointer(this), wLanguage) }

fun FreeLibraryAndExitThread(hLibModule: CPointer<*>?, dwExitCode: UInt): Unit = proc(procs, 2, "KERNEL32.dll", "FreeLibraryAndExitThread").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(address(hLibModule), dwExitCode.toInt())

fun FreeLibraryAndExitThread(hLibModule: CValuesRef<*>?, dwExitCode: UInt): Unit = memScoped { FreeLibraryAndExitThread(hLibModule?.getPointer(this), dwExitCode) }

fun FreeResource(hResData: CPointer<*>?): Int = proc(procs, 3, "KERNEL32.dll", "FreeResource").toCPointer<CFunction<(Long) -> Int>>()!!(address(hResData))

fun FreeResource(hResData: CValuesRef<*>?): Int = memScoped { FreeResource(hResData?.getPointer(this)) }

fun GetModuleFileNameA(hModule: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 4, "KERNEL32.dll", "GetModuleFileNameA").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hModule), address(lpFilename), nSize.toInt()).toUInt()

fun GetModuleFileNameA(hModule: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetModuleFileNameA(hModule?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun GetModuleFileNameW(hModule: CPointer<*>?, lpFilename: CPointer<*>?, nSize: UInt): UInt = proc(procs, 5, "KERNEL32.dll", "GetModuleFileNameW").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(hModule), address(lpFilename), nSize.toInt()).toUInt()

fun GetModuleFileNameW(hModule: CValuesRef<*>?, lpFilename: CValuesRef<*>?, nSize: UInt): UInt = memScoped { GetModuleFileNameW(hModule?.getPointer(this), lpFilename?.getPointer(this), nSize) }

fun GetModuleHandleA(lpModuleName: CPointer<*>?): COpaquePointer? = proc(procs, 6, "KERNEL32.dll", "GetModuleHandleA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpModuleName)).toCPointer<COpaque>()

fun GetModuleHandleA(lpModuleName: CValuesRef<*>?): COpaquePointer? = memScoped { GetModuleHandleA(lpModuleName?.getPointer(this)) }

fun GetModuleHandleW(lpModuleName: CPointer<*>?): COpaquePointer? = proc(procs, 7, "KERNEL32.dll", "GetModuleHandleW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpModuleName)).toCPointer<COpaque>()

fun GetModuleHandleW(lpModuleName: CValuesRef<*>?): COpaquePointer? = memScoped { GetModuleHandleW(lpModuleName?.getPointer(this)) }

fun GetModuleHandleExA(dwFlags: UInt, lpModuleName: CPointer<*>?, phModule: CPointer<*>?): Int = proc(procs, 8, "KERNEL32.dll", "GetModuleHandleExA").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(lpModuleName), address(phModule))

fun GetModuleHandleExA(dwFlags: UInt, lpModuleName: CValuesRef<*>?, phModule: CValuesRef<*>?): Int = memScoped { GetModuleHandleExA(dwFlags, lpModuleName?.getPointer(this), phModule?.getPointer(this)) }

fun GetModuleHandleExW(dwFlags: UInt, lpModuleName: CPointer<*>?, phModule: CPointer<*>?): Int = proc(procs, 9, "KERNEL32.dll", "GetModuleHandleExW").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(dwFlags.toInt(), address(lpModuleName), address(phModule))

fun GetModuleHandleExW(dwFlags: UInt, lpModuleName: CValuesRef<*>?, phModule: CValuesRef<*>?): Int = memScoped { GetModuleHandleExW(dwFlags, lpModuleName?.getPointer(this), phModule?.getPointer(this)) }

fun GetProcAddress(hModule: CPointer<*>?, lpProcName: CPointer<*>?): COpaquePointer? = proc(procs, 10, "KERNEL32.dll", "GetProcAddress").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hModule), address(lpProcName)).toCPointer<COpaque>()

fun GetProcAddress(hModule: CValuesRef<*>?, lpProcName: CValuesRef<*>?): COpaquePointer? = memScoped { GetProcAddress(hModule?.getPointer(this), lpProcName?.getPointer(this)) }

fun LoadLibraryExA(lpLibFileName: CPointer<*>?, hFile: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 11, "KERNEL32.dll", "LoadLibraryExA").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(lpLibFileName), address(hFile), dwFlags.toInt()).toCPointer<COpaque>()

fun LoadLibraryExA(lpLibFileName: CValuesRef<*>?, hFile: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { LoadLibraryExA(lpLibFileName?.getPointer(this), hFile?.getPointer(this), dwFlags) }

fun LoadLibraryExW(lpLibFileName: CPointer<*>?, hFile: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 12, "KERNEL32.dll", "LoadLibraryExW").toCPointer<CFunction<(Long, Long, Int) -> Long>>()!!(address(lpLibFileName), address(hFile), dwFlags.toInt()).toCPointer<COpaque>()

fun LoadLibraryExW(lpLibFileName: CValuesRef<*>?, hFile: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { LoadLibraryExW(lpLibFileName?.getPointer(this), hFile?.getPointer(this), dwFlags) }

fun LoadResource(hModule: CPointer<*>?, hResInfo: CPointer<*>?): COpaquePointer? = proc(procs, 13, "KERNEL32.dll", "LoadResource").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hModule), address(hResInfo)).toCPointer<COpaque>()

fun LoadResource(hModule: CValuesRef<*>?, hResInfo: CValuesRef<*>?): COpaquePointer? = memScoped { LoadResource(hModule?.getPointer(this), hResInfo?.getPointer(this)) }

fun LockResource(hResData: CPointer<*>?): COpaquePointer? = proc(procs, 14, "KERNEL32.dll", "LockResource").toCPointer<CFunction<(Long) -> Long>>()!!(address(hResData)).toCPointer<COpaque>()

fun LockResource(hResData: CValuesRef<*>?): COpaquePointer? = memScoped { LockResource(hResData?.getPointer(this)) }

fun SizeofResource(hModule: CPointer<*>?, hResInfo: CPointer<*>?): UInt = proc(procs, 15, "KERNEL32.dll", "SizeofResource").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hModule), address(hResInfo)).toUInt()

fun SizeofResource(hModule: CValuesRef<*>?, hResInfo: CValuesRef<*>?): UInt = memScoped { SizeofResource(hModule?.getPointer(this), hResInfo?.getPointer(this)) }

fun AddDllDirectory(NewDirectory: CPointer<*>?): COpaquePointer? = proc(procs, 16, "KERNEL32.dll", "AddDllDirectory").toCPointer<CFunction<(Long) -> Long>>()!!(address(NewDirectory)).toCPointer<COpaque>()

fun AddDllDirectory(NewDirectory: CValuesRef<*>?): COpaquePointer? = memScoped { AddDllDirectory(NewDirectory?.getPointer(this)) }

fun RemoveDllDirectory(Cookie: CPointer<*>?): Int = proc(procs, 17, "KERNEL32.dll", "RemoveDllDirectory").toCPointer<CFunction<(Long) -> Int>>()!!(address(Cookie))

fun RemoveDllDirectory(Cookie: CValuesRef<*>?): Int = memScoped { RemoveDllDirectory(Cookie?.getPointer(this)) }

fun SetDefaultDllDirectories(DirectoryFlags: UInt): Int = proc(procs, 18, "KERNEL32.dll", "SetDefaultDllDirectories").toCPointer<CFunction<(Int) -> Int>>()!!(DirectoryFlags.toInt())

fun EnumResourceLanguagesExA(hModule: CPointer<*>?, lpType: CPointer<*>?, lpName: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = proc(procs, 19, "KERNEL32.dll", "EnumResourceLanguagesExA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hModule), address(lpType), address(lpName), address(lpEnumFunc), lParam, dwFlags.toInt(), LangId.toInt())

fun EnumResourceLanguagesExA(hModule: CValuesRef<*>?, lpType: CValuesRef<*>?, lpName: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = memScoped { EnumResourceLanguagesExA(hModule?.getPointer(this), lpType?.getPointer(this), lpName?.getPointer(this), lpEnumFunc?.getPointer(this), lParam, dwFlags, LangId) }

fun EnumResourceLanguagesExW(hModule: CPointer<*>?, lpType: CPointer<*>?, lpName: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = proc(procs, 20, "KERNEL32.dll", "EnumResourceLanguagesExW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hModule), address(lpType), address(lpName), address(lpEnumFunc), lParam, dwFlags.toInt(), LangId.toInt())

fun EnumResourceLanguagesExW(hModule: CValuesRef<*>?, lpType: CValuesRef<*>?, lpName: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = memScoped { EnumResourceLanguagesExW(hModule?.getPointer(this), lpType?.getPointer(this), lpName?.getPointer(this), lpEnumFunc?.getPointer(this), lParam, dwFlags, LangId) }

fun EnumResourceNamesExA(hModule: CPointer<*>?, lpType: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = proc(procs, 21, "KERNEL32.dll", "EnumResourceNamesExA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hModule), address(lpType), address(lpEnumFunc), lParam, dwFlags.toInt(), LangId.toInt())

fun EnumResourceNamesExA(hModule: CValuesRef<*>?, lpType: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = memScoped { EnumResourceNamesExA(hModule?.getPointer(this), lpType?.getPointer(this), lpEnumFunc?.getPointer(this), lParam, dwFlags, LangId) }

fun EnumResourceNamesExW(hModule: CPointer<*>?, lpType: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = proc(procs, 22, "KERNEL32.dll", "EnumResourceNamesExW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(hModule), address(lpType), address(lpEnumFunc), lParam, dwFlags.toInt(), LangId.toInt())

fun EnumResourceNamesExW(hModule: CValuesRef<*>?, lpType: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = memScoped { EnumResourceNamesExW(hModule?.getPointer(this), lpType?.getPointer(this), lpEnumFunc?.getPointer(this), lParam, dwFlags, LangId) }

fun EnumResourceTypesExA(hModule: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = proc(procs, 23, "KERNEL32.dll", "EnumResourceTypesExA").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hModule), address(lpEnumFunc), lParam, dwFlags.toInt(), LangId.toInt())

fun EnumResourceTypesExA(hModule: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = memScoped { EnumResourceTypesExA(hModule?.getPointer(this), lpEnumFunc?.getPointer(this), lParam, dwFlags, LangId) }

fun EnumResourceTypesExW(hModule: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = proc(procs, 24, "KERNEL32.dll", "EnumResourceTypesExW").toCPointer<CFunction<(Long, Long, Long, Int, Int) -> Int>>()!!(address(hModule), address(lpEnumFunc), lParam, dwFlags.toInt(), LangId.toInt())

fun EnumResourceTypesExW(hModule: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long, dwFlags: UInt, LangId: UShort): Int = memScoped { EnumResourceTypesExW(hModule?.getPointer(this), lpEnumFunc?.getPointer(this), lParam, dwFlags, LangId) }

fun FindResourceW(hModule: CPointer<*>?, lpName: CPointer<*>?, lpType: CPointer<*>?): COpaquePointer? = proc(procs, 25, "KERNEL32.dll", "FindResourceW").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(hModule), address(lpName), address(lpType)).toCPointer<COpaque>()

fun FindResourceW(hModule: CValuesRef<*>?, lpName: CValuesRef<*>?, lpType: CValuesRef<*>?): COpaquePointer? = memScoped { FindResourceW(hModule?.getPointer(this), lpName?.getPointer(this), lpType?.getPointer(this)) }

fun LoadLibraryA(lpLibFileName: CPointer<*>?): COpaquePointer? = proc(procs, 26, "KERNEL32.dll", "LoadLibraryA").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpLibFileName)).toCPointer<COpaque>()

fun LoadLibraryA(lpLibFileName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadLibraryA(lpLibFileName?.getPointer(this)) }

fun LoadLibraryW(lpLibFileName: CPointer<*>?): COpaquePointer? = proc(procs, 27, "KERNEL32.dll", "LoadLibraryW").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpLibFileName)).toCPointer<COpaque>()

fun LoadLibraryW(lpLibFileName: CValuesRef<*>?): COpaquePointer? = memScoped { LoadLibraryW(lpLibFileName?.getPointer(this)) }

fun EnumResourceNamesW(hModule: CPointer<*>?, lpType: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 28, "KERNEL32.dll", "EnumResourceNamesW").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hModule), address(lpType), address(lpEnumFunc), lParam)

fun EnumResourceNamesW(hModule: CValuesRef<*>?, lpType: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumResourceNamesW(hModule?.getPointer(this), lpType?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun EnumResourceNamesA(hModule: CPointer<*>?, lpType: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 29, "KERNEL32.dll", "EnumResourceNamesA").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(hModule), address(lpType), address(lpEnumFunc), lParam)

fun EnumResourceNamesA(hModule: CValuesRef<*>?, lpType: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumResourceNamesA(hModule?.getPointer(this), lpType?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun LoadPackagedLibrary(lpwLibFileName: CPointer<*>?, Reserved: UInt): COpaquePointer? = proc(procs, 30, "KERNEL32.dll", "LoadPackagedLibrary").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(lpwLibFileName), Reserved.toInt()).toCPointer<COpaque>()

fun LoadPackagedLibrary(lpwLibFileName: CValuesRef<*>?, Reserved: UInt): COpaquePointer? = memScoped { LoadPackagedLibrary(lpwLibFileName?.getPointer(this), Reserved) }

fun QueryOptionalDelayLoadedAPI(hParentModule: CPointer<*>?, lpDllName: CPointer<*>?, lpProcName: CPointer<*>?, Reserved: UInt): Int = proc(procs, 31, "api-ms-win-core-libraryloader-l2-1-0.dll", "QueryOptionalDelayLoadedAPI").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(hParentModule), address(lpDllName), address(lpProcName), Reserved.toInt())

fun QueryOptionalDelayLoadedAPI(hParentModule: CValuesRef<*>?, lpDllName: CValuesRef<*>?, lpProcName: CValuesRef<*>?, Reserved: UInt): Int = memScoped { QueryOptionalDelayLoadedAPI(hParentModule?.getPointer(this), lpDllName?.getPointer(this), lpProcName?.getPointer(this), Reserved) }

fun LoadModule(lpModuleName: CPointer<*>?, lpParameterBlock: CPointer<*>?): UInt = proc(procs, 32, "KERNEL32.dll", "LoadModule").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpModuleName), address(lpParameterBlock)).toUInt()

fun LoadModule(lpModuleName: CValuesRef<*>?, lpParameterBlock: CValuesRef<*>?): UInt = memScoped { LoadModule(lpModuleName?.getPointer(this), lpParameterBlock?.getPointer(this)) }

fun FindResourceA(hModule: CPointer<*>?, lpName: CPointer<*>?, lpType: CPointer<*>?): COpaquePointer? = proc(procs, 33, "KERNEL32.dll", "FindResourceA").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(hModule), address(lpName), address(lpType)).toCPointer<COpaque>()

fun FindResourceA(hModule: CValuesRef<*>?, lpName: CValuesRef<*>?, lpType: CValuesRef<*>?): COpaquePointer? = memScoped { FindResourceA(hModule?.getPointer(this), lpName?.getPointer(this), lpType?.getPointer(this)) }

fun FindResourceExA(hModule: CPointer<*>?, lpType: CPointer<*>?, lpName: CPointer<*>?, wLanguage: UShort): COpaquePointer? = proc(procs, 34, "KERNEL32.dll", "FindResourceExA").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(hModule), address(lpType), address(lpName), wLanguage.toInt()).toCPointer<COpaque>()

fun FindResourceExA(hModule: CValuesRef<*>?, lpType: CValuesRef<*>?, lpName: CValuesRef<*>?, wLanguage: UShort): COpaquePointer? = memScoped { FindResourceExA(hModule?.getPointer(this), lpType?.getPointer(this), lpName?.getPointer(this), wLanguage) }

fun EnumResourceTypesA(hModule: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 35, "KERNEL32.dll", "EnumResourceTypesA").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hModule), address(lpEnumFunc), lParam)

fun EnumResourceTypesA(hModule: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumResourceTypesA(hModule?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun EnumResourceTypesW(hModule: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 36, "KERNEL32.dll", "EnumResourceTypesW").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hModule), address(lpEnumFunc), lParam)

fun EnumResourceTypesW(hModule: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumResourceTypesW(hModule?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun EnumResourceLanguagesA(hModule: CPointer<*>?, lpType: CPointer<*>?, lpName: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 37, "KERNEL32.dll", "EnumResourceLanguagesA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hModule), address(lpType), address(lpName), address(lpEnumFunc), lParam)

fun EnumResourceLanguagesA(hModule: CValuesRef<*>?, lpType: CValuesRef<*>?, lpName: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumResourceLanguagesA(hModule?.getPointer(this), lpType?.getPointer(this), lpName?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun EnumResourceLanguagesW(hModule: CPointer<*>?, lpType: CPointer<*>?, lpName: CPointer<*>?, lpEnumFunc: CPointer<*>?, lParam: Long): Int = proc(procs, 38, "KERNEL32.dll", "EnumResourceLanguagesW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hModule), address(lpType), address(lpName), address(lpEnumFunc), lParam)

fun EnumResourceLanguagesW(hModule: CValuesRef<*>?, lpType: CValuesRef<*>?, lpName: CValuesRef<*>?, lpEnumFunc: CValuesRef<*>?, lParam: Long): Int = memScoped { EnumResourceLanguagesW(hModule?.getPointer(this), lpType?.getPointer(this), lpName?.getPointer(this), lpEnumFunc?.getPointer(this), lParam) }

fun BeginUpdateResourceA(pFileName: CPointer<*>?, bDeleteExistingResources: Int): COpaquePointer? = proc(procs, 39, "KERNEL32.dll", "BeginUpdateResourceA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pFileName), bDeleteExistingResources).toCPointer<COpaque>()

fun BeginUpdateResourceA(pFileName: CValuesRef<*>?, bDeleteExistingResources: Int): COpaquePointer? = memScoped { BeginUpdateResourceA(pFileName?.getPointer(this), bDeleteExistingResources) }

fun BeginUpdateResourceW(pFileName: CPointer<*>?, bDeleteExistingResources: Int): COpaquePointer? = proc(procs, 40, "KERNEL32.dll", "BeginUpdateResourceW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(pFileName), bDeleteExistingResources).toCPointer<COpaque>()

fun BeginUpdateResourceW(pFileName: CValuesRef<*>?, bDeleteExistingResources: Int): COpaquePointer? = memScoped { BeginUpdateResourceW(pFileName?.getPointer(this), bDeleteExistingResources) }

fun UpdateResourceA(hUpdate: CPointer<*>?, lpType: CPointer<*>?, lpName: CPointer<*>?, wLanguage: UShort, lpData: CPointer<*>?, cb: UInt): Int = proc(procs, 41, "KERNEL32.dll", "UpdateResourceA").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(hUpdate), address(lpType), address(lpName), wLanguage.toInt(), address(lpData), cb.toInt())

fun UpdateResourceA(hUpdate: CValuesRef<*>?, lpType: CValuesRef<*>?, lpName: CValuesRef<*>?, wLanguage: UShort, lpData: CValuesRef<*>?, cb: UInt): Int = memScoped { UpdateResourceA(hUpdate?.getPointer(this), lpType?.getPointer(this), lpName?.getPointer(this), wLanguage, lpData?.getPointer(this), cb) }

fun UpdateResourceW(hUpdate: CPointer<*>?, lpType: CPointer<*>?, lpName: CPointer<*>?, wLanguage: UShort, lpData: CPointer<*>?, cb: UInt): Int = proc(procs, 42, "KERNEL32.dll", "UpdateResourceW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Int) -> Int>>()!!(address(hUpdate), address(lpType), address(lpName), wLanguage.toInt(), address(lpData), cb.toInt())

fun UpdateResourceW(hUpdate: CValuesRef<*>?, lpType: CValuesRef<*>?, lpName: CValuesRef<*>?, wLanguage: UShort, lpData: CValuesRef<*>?, cb: UInt): Int = memScoped { UpdateResourceW(hUpdate?.getPointer(this), lpType?.getPointer(this), lpName?.getPointer(this), wLanguage, lpData?.getPointer(this), cb) }

fun EndUpdateResourceA(hUpdate: CPointer<*>?, fDiscard: Int): Int = proc(procs, 43, "KERNEL32.dll", "EndUpdateResourceA").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hUpdate), fDiscard)

fun EndUpdateResourceA(hUpdate: CValuesRef<*>?, fDiscard: Int): Int = memScoped { EndUpdateResourceA(hUpdate?.getPointer(this), fDiscard) }

fun EndUpdateResourceW(hUpdate: CPointer<*>?, fDiscard: Int): Int = proc(procs, 44, "KERNEL32.dll", "EndUpdateResourceW").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hUpdate), fDiscard)

fun EndUpdateResourceW(hUpdate: CValuesRef<*>?, fDiscard: Int): Int = memScoped { EndUpdateResourceW(hUpdate?.getPointer(this), fDiscard) }

fun SetDllDirectoryA(lpPathName: CPointer<*>?): Int = proc(procs, 45, "KERNEL32.dll", "SetDllDirectoryA").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPathName))

fun SetDllDirectoryA(lpPathName: CValuesRef<*>?): Int = memScoped { SetDllDirectoryA(lpPathName?.getPointer(this)) }

fun SetDllDirectoryW(lpPathName: CPointer<*>?): Int = proc(procs, 46, "KERNEL32.dll", "SetDllDirectoryW").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpPathName))

fun SetDllDirectoryW(lpPathName: CValuesRef<*>?): Int = memScoped { SetDllDirectoryW(lpPathName?.getPointer(this)) }

fun GetDllDirectoryA(nBufferLength: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 47, "KERNEL32.dll", "GetDllDirectoryA").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBufferLength.toInt(), address(lpBuffer)).toUInt()

fun GetDllDirectoryA(nBufferLength: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { GetDllDirectoryA(nBufferLength, lpBuffer?.getPointer(this)) }

fun GetDllDirectoryW(nBufferLength: UInt, lpBuffer: CPointer<*>?): UInt = proc(procs, 48, "KERNEL32.dll", "GetDllDirectoryW").toCPointer<CFunction<(Int, Long) -> Int>>()!!(nBufferLength.toInt(), address(lpBuffer)).toUInt()

fun GetDllDirectoryW(nBufferLength: UInt, lpBuffer: CValuesRef<*>?): UInt = memScoped { GetDllDirectoryW(nBufferLength, lpBuffer?.getPointer(this)) }

class ENUMUILANG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumOfEnumUILang: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var SizeOfEnumUIBuffer: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var pEnumUIBuffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias LOAD_LIBRARY_FLAGS = UInt

const val DONT_RESOLVE_DLL_REFERENCES: UInt = 0x1u

const val LOAD_LIBRARY_AS_DATAFILE: UInt = 0x2u

const val LOAD_WITH_ALTERED_SEARCH_PATH: UInt = 0x8u

const val LOAD_IGNORE_CODE_AUTHZ_LEVEL: UInt = 0x10u

const val LOAD_LIBRARY_AS_IMAGE_RESOURCE: UInt = 0x20u

const val LOAD_LIBRARY_AS_DATAFILE_EXCLUSIVE: UInt = 0x40u

const val LOAD_LIBRARY_REQUIRE_SIGNED_TARGET: UInt = 0x80u

const val LOAD_LIBRARY_SEARCH_DLL_LOAD_DIR: UInt = 0x100u

const val LOAD_LIBRARY_SEARCH_APPLICATION_DIR: UInt = 0x200u

const val LOAD_LIBRARY_SEARCH_USER_DIRS: UInt = 0x400u

const val LOAD_LIBRARY_SEARCH_SYSTEM32: UInt = 0x800u

const val LOAD_LIBRARY_SEARCH_DEFAULT_DIRS: UInt = 0x1000u

const val LOAD_LIBRARY_SAFE_CURRENT_DIRS: UInt = 0x2000u

const val LOAD_LIBRARY_SEARCH_SYSTEM32_NO_FORWARDER: UInt = 0x4000u

class REDIRECTION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var FunctionCount: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Redirections: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class REDIRECTION_FUNCTION_DESCRIPTOR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var DllName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var FunctionName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var RedirectionTarget: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
}

