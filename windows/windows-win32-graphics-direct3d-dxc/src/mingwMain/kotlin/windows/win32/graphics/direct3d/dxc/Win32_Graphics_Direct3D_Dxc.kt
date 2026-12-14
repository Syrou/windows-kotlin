@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.direct3d.dxc

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(2)

val CLSID_DxcUtils: CValue<GUID> get() = guidOf(0x6245d6afu, 0x66e0u, 0x48fdu, 0x80b44d271796748cuL)

const val DXC_HASHFLAG_INCLUDES_SOURCE: UInt = 0x1u

const val DXC_ARG_DEBUG: String = "-Zi"

const val DXC_ARG_SKIP_VALIDATION: String = "-Vd"

const val DXC_ARG_SKIP_OPTIMIZATIONS: String = "-Od"

const val DXC_ARG_PACK_MATRIX_ROW_MAJOR: String = "-Zpr"

const val DXC_ARG_PACK_MATRIX_COLUMN_MAJOR: String = "-Zpc"

const val DXC_ARG_AVOID_FLOW_CONTROL: String = "-Gfa"

const val DXC_ARG_PREFER_FLOW_CONTROL: String = "-Gfp"

const val DXC_ARG_ENABLE_STRICTNESS: String = "-Ges"

const val DXC_ARG_ENABLE_BACKWARDS_COMPATIBILITY: String = "-Gec"

const val DXC_ARG_IEEE_STRICTNESS: String = "-Gis"

const val DXC_ARG_OPTIMIZATION_LEVEL0: String = "-O0"

const val DXC_ARG_OPTIMIZATION_LEVEL1: String = "-O1"

const val DXC_ARG_OPTIMIZATION_LEVEL2: String = "-O2"

const val DXC_ARG_OPTIMIZATION_LEVEL3: String = "-O3"

const val DXC_ARG_WARNINGS_ARE_ERRORS: String = "-WX"

const val DXC_ARG_RESOURCES_MAY_ALIAS: String = "-res_may_alias"

const val DXC_ARG_ALL_RESOURCES_BOUND: String = "-all_resources_bound"

const val DXC_ARG_DEBUG_NAME_FOR_SOURCE: String = "-Zss"

const val DXC_ARG_DEBUG_NAME_FOR_BINARY: String = "-Zsb"

const val DXC_EXTRA_OUTPUT_NAME_STDOUT: String = "*stdout*"

const val DXC_EXTRA_OUTPUT_NAME_STDERR: String = "*stderr*"

const val DxcValidatorFlags_Default: UInt = 0x0u

const val DxcValidatorFlags_InPlaceEdit: UInt = 0x1u

const val DxcValidatorFlags_RootSignatureOnly: UInt = 0x2u

const val DxcValidatorFlags_ModuleOnly: UInt = 0x4u

const val DxcValidatorFlags_ValidMask: UInt = 0x7u

const val DxcVersionInfoFlags_None: UInt = 0x0u

const val DxcVersionInfoFlags_Debug: UInt = 0x1u

const val DxcVersionInfoFlags_Internal: UInt = 0x2u

val CLSID_DxcCompiler: CValue<GUID> get() = guidOf(0x73e22d93u, 0xe6ceu, 0x47f3u, 0xb5bff0664f39c1b0uL)

val CLSID_DxcLinker: CValue<GUID> get() = guidOf(0xef6a8087u, 0xb0eau, 0x4d56u, 0x9e45d07e1a8b7806uL)

val CLSID_DxcDiaDataSource: CValue<GUID> get() = guidOf(0xcd1f6b73u, 0x2ab0u, 0x484du, 0x8edcebe7a43ca09fuL)

val CLSID_DxcCompilerArgs: CValue<GUID> get() = guidOf(0x3e56ae82u, 0x224du, 0x470fu, 0xa1a1fe3016ee9f9duL)

val CLSID_DxcLibrary: CValue<GUID> get() = guidOf(0x6245d6afu, 0x66e0u, 0x48fdu, 0x80b44d271796748cuL)

val CLSID_DxcValidator: CValue<GUID> get() = guidOf(0x8ca3e215u, 0xf728u, 0x4cf3u, 0x8cdd88af917587a1uL)

val CLSID_DxcAssembler: CValue<GUID> get() = guidOf(0xd728db68u, 0xf903u, 0x4f80u, 0x94cddccf76ec7151uL)

val CLSID_DxcContainerReflection: CValue<GUID> get() = guidOf(0xb9f54489u, 0x55b8u, 0x400cu, 0xba3a1675e4728b91uL)

val CLSID_DxcOptimizer: CValue<GUID> get() = guidOf(0xae2cd79fu, 0xcc22u, 0x453fu, 0x9b6bb124e7a5204cuL)

val CLSID_DxcContainerBuilder: CValue<GUID> get() = guidOf(0x94134294u, 0x411fu, 0x4574u, 0xb4d08741e25240d2uL)

val CLSID_DxcPdbUtils: CValue<GUID> get() = guidOf(0x54621dfbu, 0xf2ceu, 0x457eu, 0xae8cec355faeec7cuL)

fun DxcCreateInstance(rclsid: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 0, "dxcompiler.dll", "DxcCreateInstance").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(rclsid), address(riid), address(ppv))

fun DxcCreateInstance(rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { DxcCreateInstance(rclsid?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun DxcCreateInstance2(pMalloc: CPointer<*>?, rclsid: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 1, "dxcompiler.dll", "DxcCreateInstance2").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pMalloc), address(rclsid), address(riid), address(ppv))

fun DxcCreateInstance2(pMalloc: CValuesRef<*>?, rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { DxcCreateInstance2(pMalloc?.getPointer(this), rclsid?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

typealias DXC_CP = UInt

const val DXC_CP_ACP: UInt = 0x0u

const val DXC_CP_UTF16: UInt = 0x4b0u

const val DXC_CP_UTF8: UInt = 0xfde9u

const val DXC_CP_UTF32: UInt = 0x2ee0u

const val DXC_CP_WIDE: UInt = 0x4b0u

typealias DXC_OUT_KIND = Int

const val DXC_OUT_NONE: Int = 0

const val DXC_OUT_OBJECT: Int = 1

const val DXC_OUT_ERRORS: Int = 2

const val DXC_OUT_PDB: Int = 3

const val DXC_OUT_SHADER_HASH: Int = 4

const val DXC_OUT_DISASSEMBLY: Int = 5

const val DXC_OUT_HLSL: Int = 6

const val DXC_OUT_TEXT: Int = 7

const val DXC_OUT_REFLECTION: Int = 8

const val DXC_OUT_ROOT_SIGNATURE: Int = 9

const val DXC_OUT_EXTRA_OUTPUTS: Int = 10

const val DXC_OUT_REMARKS: Int = 11

const val DXC_OUT_TIME_REPORT: Int = 12

const val DXC_OUT_TIME_TRACE: Int = 13

const val DXC_OUT_LAST: Int = 13

const val DXC_OUT_NUM_ENUMS: Int = 14

class DxcArgPair(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DxcBuffer(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var Ptr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Size: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Encoding: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class DxcDefine(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Name: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class DxcShaderHash(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(20, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val HashDigest: CPointer<UByteVar> get() = arrayMemberAt(4L)
}

private fun abiIDxcAssembler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDxcAssembler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun AssembleToContainer(pShader: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcAssembler_3(ptr, pShader, ppResult))
    fun AssembleToContainer(pShader: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { AssembleToContainer(pShader?.getPointer(this), ppResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91f7a26u, 0x1c1fu, 0x4948u, 0x904be6e3a8a771d5uL)
    }
}

interface IDxcAssemblerImpl {
    fun AssembleToContainer(pShader: COpaquePointer?, ppResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x91f7a26u, 0x1c1fu, 0x4948u, 0x904be6e3a8a771d5uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x91f7a26u, 0x1c1fu, 0x4948u, 0x904be6e3a8a771d5uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcAssemblerImpl).AssembleToContainer(a0, a1) } },
            ))
        }
    }
}

private fun abiIDxcBlob_3(self: COpaquePointer?): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIDxcBlob_4(self: COpaquePointer?): ULong = method(self, 4).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

open class IDxcBlob(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetBufferPointer(): COpaquePointer? = abiIDxcBlob_3(ptr)
    fun GetBufferSize(): ULong = abiIDxcBlob_4(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ba5fb08u, 0x5195u, 0x40e2u, 0xac580d989c3a0102uL)
    }
}

interface IDxcBlobImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8ba5fb08u, 0x5195u, 0x40e2u, 0xac580d989c3a0102uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8ba5fb08u, 0x5195u, 0x40e2u, 0xac580d989c3a0102uL)), listOf(
                null,
                null,
            ))
        }
    }
}

private fun abiIDxcBlobEncoding_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDxcBlobEncoding(ptr: COpaquePointer) : IDxcBlob(ptr) {
    fun GetEncoding(pKnown: CPointer<*>?, pCodePage: CPointer<*>?): Int = checkHresult(abiIDxcBlobEncoding_5(ptr, pKnown, pCodePage))
    fun GetEncoding(pKnown: CValuesRef<*>?, pCodePage: CValuesRef<*>?): Int = memScoped { GetEncoding(pKnown?.getPointer(this), pCodePage?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7241d424u, 0x2646u, 0x4191u, 0x97c098e96e42fc68uL)
    }
}

interface IDxcBlobEncodingImpl : IDxcBlobImpl {
    fun GetEncoding(pKnown: COpaquePointer?, pCodePage: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7241d424u, 0x2646u, 0x4191u, 0x97c098e96e42fc68uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7241d424u, 0x2646u, 0x4191u, 0x97c098e96e42fc68uL), guidOf(0x8ba5fb08u, 0x5195u, 0x40e2u, 0xac580d989c3a0102uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcBlobEncodingImpl).GetEncoding(a0, a1) } },
            ))
        }
    }
}

private fun abiIDxcBlobUtf16_6(self: COpaquePointer?): COpaquePointer? = method(self, 6).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIDxcBlobUtf16_7(self: COpaquePointer?): ULong = method(self, 7).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

open class IDxcBlobUtf16(ptr: COpaquePointer) : IDxcBlobEncoding(ptr) {
    fun GetStringPointer(): COpaquePointer? = abiIDxcBlobUtf16_6(ptr)
    fun GetStringLength(): ULong = abiIDxcBlobUtf16_7(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3f84eabu, 0xfaau, 0x497eu, 0xa39cee6ed60b2d84uL)
    }
}

interface IDxcBlobUtf16Impl : IDxcBlobEncodingImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa3f84eabu, 0xfaau, 0x497eu, 0xa39cee6ed60b2d84uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa3f84eabu, 0xfaau, 0x497eu, 0xa39cee6ed60b2d84uL), guidOf(0x7241d424u, 0x2646u, 0x4191u, 0x97c098e96e42fc68uL), guidOf(0x8ba5fb08u, 0x5195u, 0x40e2u, 0xac580d989c3a0102uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcBlobUtf16Impl).GetEncoding(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIDxcBlobUtf8_6(self: COpaquePointer?): COpaquePointer? = method(self, 6).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIDxcBlobUtf8_7(self: COpaquePointer?): ULong = method(self, 7).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toULong()

open class IDxcBlobUtf8(ptr: COpaquePointer) : IDxcBlobEncoding(ptr) {
    fun GetStringPointer(): COpaquePointer? = abiIDxcBlobUtf8_6(ptr)
    fun GetStringLength(): ULong = abiIDxcBlobUtf8_7(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3da636c9u, 0xba71u, 0x4024u, 0xa30130cbf125305buL)
    }
}

interface IDxcBlobUtf8Impl : IDxcBlobEncodingImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3da636c9u, 0xba71u, 0x4024u, 0xa30130cbf125305buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3da636c9u, 0xba71u, 0x4024u, 0xa30130cbf125305buL), guidOf(0x7241d424u, 0x2646u, 0x4191u, 0x97c098e96e42fc68uL), guidOf(0x8ba5fb08u, 0x5195u, 0x40e2u, 0xac580d989c3a0102uL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcBlobUtf8Impl).GetEncoding(a0, a1) } },
                null,
                null,
            ))
        }
    }
}

private fun abiIDxcCompiler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6), a7.toInt(), address(a8), address(a9))

private fun abiIDxcCompiler_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6), address(a7))

private fun abiIDxcCompiler_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDxcCompiler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Compile(pSource: CPointer<*>?, pSourceName: CPointer<*>?, pEntryPoint: CPointer<*>?, pTargetProfile: CPointer<*>?, pArguments: CPointer<*>?, argCount: UInt, pDefines: CPointer<*>?, defineCount: UInt, pIncludeHandler: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcCompiler_3(ptr, pSource, pSourceName, pEntryPoint, pTargetProfile, pArguments, argCount, pDefines, defineCount, pIncludeHandler, ppResult))
    fun Compile(pSource: CValuesRef<*>?, pSourceName: CValuesRef<*>?, pEntryPoint: CValuesRef<*>?, pTargetProfile: CValuesRef<*>?, pArguments: CValuesRef<*>?, argCount: UInt, pDefines: CValuesRef<*>?, defineCount: UInt, pIncludeHandler: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { Compile(pSource?.getPointer(this), pSourceName?.getPointer(this), pEntryPoint?.getPointer(this), pTargetProfile?.getPointer(this), pArguments?.getPointer(this), argCount, pDefines?.getPointer(this), defineCount, pIncludeHandler?.getPointer(this), ppResult?.getPointer(this)) }
    fun Preprocess(pSource: CPointer<*>?, pSourceName: CPointer<*>?, pArguments: CPointer<*>?, argCount: UInt, pDefines: CPointer<*>?, defineCount: UInt, pIncludeHandler: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcCompiler_4(ptr, pSource, pSourceName, pArguments, argCount, pDefines, defineCount, pIncludeHandler, ppResult))
    fun Preprocess(pSource: CValuesRef<*>?, pSourceName: CValuesRef<*>?, pArguments: CValuesRef<*>?, argCount: UInt, pDefines: CValuesRef<*>?, defineCount: UInt, pIncludeHandler: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { Preprocess(pSource?.getPointer(this), pSourceName?.getPointer(this), pArguments?.getPointer(this), argCount, pDefines?.getPointer(this), defineCount, pIncludeHandler?.getPointer(this), ppResult?.getPointer(this)) }
    fun Disassemble(pSource: CPointer<*>?, ppDisassembly: CPointer<*>?): Int = checkHresult(abiIDxcCompiler_5(ptr, pSource, ppDisassembly))
    fun Disassemble(pSource: CValuesRef<*>?, ppDisassembly: CValuesRef<*>?): Int = memScoped { Disassemble(pSource?.getPointer(this), ppDisassembly?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c210bf3u, 0x11fu, 0x4422u, 0x8d706f9acb8db617uL)
    }
}

interface IDxcCompilerImpl {
    fun Compile(pSource: COpaquePointer?, pSourceName: COpaquePointer?, pEntryPoint: COpaquePointer?, pTargetProfile: COpaquePointer?, pArguments: COpaquePointer?, argCount: UInt, pDefines: COpaquePointer?, defineCount: UInt, pIncludeHandler: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun Preprocess(pSource: COpaquePointer?, pSourceName: COpaquePointer?, pArguments: COpaquePointer?, argCount: UInt, pDefines: COpaquePointer?, defineCount: UInt, pIncludeHandler: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun Disassemble(pSource: COpaquePointer?, ppDisassembly: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c210bf3u, 0x11fu, 0x4422u, 0x8d706f9acb8db617uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c210bf3u, 0x11fu, 0x4422u, 0x8d706f9acb8db617uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDxcCompilerImpl).Compile(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDxcCompilerImpl).Preprocess(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcCompilerImpl).Disassemble(a0, a1) } },
            ))
        }
    }
}

private fun abiIDxcCompiler2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6), a7.toInt(), address(a8), address(a9), address(a10), address(a11))

open class IDxcCompiler2(ptr: COpaquePointer) : IDxcCompiler(ptr) {
    fun CompileWithDebug(pSource: CPointer<*>?, pSourceName: CPointer<*>?, pEntryPoint: CPointer<*>?, pTargetProfile: CPointer<*>?, pArguments: CPointer<*>?, argCount: UInt, pDefines: CPointer<*>?, defineCount: UInt, pIncludeHandler: CPointer<*>?, ppResult: CPointer<*>?, ppDebugBlobName: CPointer<*>?, ppDebugBlob: CPointer<*>?): Int = checkHresult(abiIDxcCompiler2_6(ptr, pSource, pSourceName, pEntryPoint, pTargetProfile, pArguments, argCount, pDefines, defineCount, pIncludeHandler, ppResult, ppDebugBlobName, ppDebugBlob))
    fun CompileWithDebug(pSource: CValuesRef<*>?, pSourceName: CValuesRef<*>?, pEntryPoint: CValuesRef<*>?, pTargetProfile: CValuesRef<*>?, pArguments: CValuesRef<*>?, argCount: UInt, pDefines: CValuesRef<*>?, defineCount: UInt, pIncludeHandler: CValuesRef<*>?, ppResult: CValuesRef<*>?, ppDebugBlobName: CValuesRef<*>?, ppDebugBlob: CValuesRef<*>?): Int = memScoped { CompileWithDebug(pSource?.getPointer(this), pSourceName?.getPointer(this), pEntryPoint?.getPointer(this), pTargetProfile?.getPointer(this), pArguments?.getPointer(this), argCount, pDefines?.getPointer(this), defineCount, pIncludeHandler?.getPointer(this), ppResult?.getPointer(this), ppDebugBlobName?.getPointer(this), ppDebugBlob?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa005a9d9u, 0xb8bbu, 0x4594u, 0xb5c90e633bec4d37uL)
    }
}

interface IDxcCompiler2Impl : IDxcCompilerImpl {
    fun CompileWithDebug(pSource: COpaquePointer?, pSourceName: COpaquePointer?, pEntryPoint: COpaquePointer?, pTargetProfile: COpaquePointer?, pArguments: COpaquePointer?, argCount: UInt, pDefines: COpaquePointer?, defineCount: UInt, pIncludeHandler: COpaquePointer?, ppResult: COpaquePointer?, ppDebugBlobName: COpaquePointer?, ppDebugBlob: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa005a9d9u, 0xb8bbu, 0x4594u, 0xb5c90e633bec4d37uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa005a9d9u, 0xb8bbu, 0x4594u, 0xb5c90e633bec4d37uL), guidOf(0x8c210bf3u, 0x11fu, 0x4422u, 0x8d706f9acb8db617uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IDxcCompiler2Impl).Compile(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IDxcCompiler2Impl).Preprocess(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcCompiler2Impl).Disassemble(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as IDxcCompiler2Impl).CompileWithDebug(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
            ))
        }
    }
}

private fun abiIDxcCompiler3_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIDxcCompiler3_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDxcCompiler3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Compile(pSource: CPointer<*>?, pArguments: CPointer<*>?, argCount: UInt, pIncludeHandler: CPointer<*>?, riid: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcCompiler3_3(ptr, pSource, pArguments, argCount, pIncludeHandler, riid, ppResult))
    fun Compile(pSource: CValuesRef<*>?, pArguments: CValuesRef<*>?, argCount: UInt, pIncludeHandler: CValuesRef<*>?, riid: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { Compile(pSource?.getPointer(this), pArguments?.getPointer(this), argCount, pIncludeHandler?.getPointer(this), riid?.getPointer(this), ppResult?.getPointer(this)) }
    fun Disassemble(pObject: CPointer<*>?, riid: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcCompiler3_4(ptr, pObject, riid, ppResult))
    fun Disassemble(pObject: CValuesRef<*>?, riid: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { Disassemble(pObject?.getPointer(this), riid?.getPointer(this), ppResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x228b4687u, 0x5a6au, 0x4730u, 0x900c9702b2203f54uL)
    }
}

interface IDxcCompiler3Impl {
    fun Compile(pSource: COpaquePointer?, pArguments: COpaquePointer?, argCount: UInt, pIncludeHandler: COpaquePointer?, riid: COpaquePointer?, ppResult: COpaquePointer?): Int
    fun Disassemble(pObject: COpaquePointer?, riid: COpaquePointer?, ppResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x228b4687u, 0x5a6au, 0x4730u, 0x900c9702b2203f54uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x228b4687u, 0x5a6au, 0x4730u, 0x900c9702b2203f54uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IDxcCompiler3Impl).Compile(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDxcCompiler3Impl).Disassemble(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDxcCompilerArgs_3(self: COpaquePointer?): COpaquePointer? = method(self, 3).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

private fun abiIDxcCompilerArgs_4(self: COpaquePointer?): UInt = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDxcCompilerArgs_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDxcCompilerArgs_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDxcCompilerArgs_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

open class IDxcCompilerArgs(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetArguments(): COpaquePointer? = abiIDxcCompilerArgs_3(ptr)
    fun GetCount(): UInt = abiIDxcCompilerArgs_4(ptr)
    fun AddArguments(pArguments: CPointer<*>?, argCount: UInt): Int = checkHresult(abiIDxcCompilerArgs_5(ptr, pArguments, argCount))
    fun AddArguments(pArguments: CValuesRef<*>?, argCount: UInt): Int = memScoped { AddArguments(pArguments?.getPointer(this), argCount) }
    fun AddArgumentsUTF8(pArguments: CPointer<*>?, argCount: UInt): Int = checkHresult(abiIDxcCompilerArgs_6(ptr, pArguments, argCount))
    fun AddArgumentsUTF8(pArguments: CValuesRef<*>?, argCount: UInt): Int = memScoped { AddArgumentsUTF8(pArguments?.getPointer(this), argCount) }
    fun AddDefines(pDefines: CPointer<*>?, defineCount: UInt): Int = checkHresult(abiIDxcCompilerArgs_7(ptr, pDefines, defineCount))
    fun AddDefines(pDefines: CValuesRef<*>?, defineCount: UInt): Int = memScoped { AddDefines(pDefines?.getPointer(this), defineCount) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73effe2au, 0x70dcu, 0x45f8u, 0x9690eff64c02429duL)
    }
}

interface IDxcCompilerArgsImpl {
    fun AddArguments(pArguments: COpaquePointer?, argCount: UInt): Int
    fun AddArgumentsUTF8(pArguments: COpaquePointer?, argCount: UInt): Int
    fun AddDefines(pDefines: COpaquePointer?, defineCount: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x73effe2au, 0x70dcu, 0x45f8u, 0x9690eff64c02429duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x73effe2au, 0x70dcu, 0x45f8u, 0x9690eff64c02429duL)), listOf(
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDxcCompilerArgsImpl).AddArguments(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDxcCompilerArgsImpl).AddArgumentsUTF8(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDxcCompilerArgsImpl).AddDefines(a0, a1) } },
            ))
        }
    }
}

private fun abiIDxcContainerBuilder_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcContainerBuilder_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcContainerBuilder_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDxcContainerBuilder_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDxcContainerBuilder(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Load(pDxilContainerHeader: CPointer<*>?): Int = checkHresult(abiIDxcContainerBuilder_3(ptr, pDxilContainerHeader))
    fun Load(pDxilContainerHeader: CValuesRef<*>?): Int = memScoped { Load(pDxilContainerHeader?.getPointer(this)) }
    fun AddPart(fourCC: UInt, pSource: CPointer<*>?): Int = checkHresult(abiIDxcContainerBuilder_4(ptr, fourCC, pSource))
    fun AddPart(fourCC: UInt, pSource: CValuesRef<*>?): Int = memScoped { AddPart(fourCC, pSource?.getPointer(this)) }
    fun RemovePart(fourCC: UInt): Int = checkHresult(abiIDxcContainerBuilder_5(ptr, fourCC))
    fun SerializeContainer(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcContainerBuilder_6(ptr, ppResult))
    fun SerializeContainer(ppResult: CValuesRef<*>?): Int = memScoped { SerializeContainer(ppResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x334b1f50u, 0x2292u, 0x4b35u, 0x99a125588d8c17feuL)
    }
}

interface IDxcContainerBuilderImpl {
    fun Load(pDxilContainerHeader: COpaquePointer?): Int
    fun AddPart(fourCC: UInt, pSource: COpaquePointer?): Int
    fun RemovePart(fourCC: UInt): Int
    fun SerializeContainer(ppResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x334b1f50u, 0x2292u, 0x4b35u, 0x99a125588d8c17feuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x334b1f50u, 0x2292u, 0x4b35u, 0x99a125588d8c17feuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcContainerBuilderImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcContainerBuilderImpl).AddPart(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDxcContainerBuilderImpl).RemovePart(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcContainerBuilderImpl).SerializeContainer(a0) } },
            ))
        }
    }
}

private fun abiIDxcContainerReflection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcContainerReflection_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcContainerReflection_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcContainerReflection_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcContainerReflection_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcContainerReflection_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IDxcContainerReflection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Load(pContainer: CPointer<*>?): Int = checkHresult(abiIDxcContainerReflection_3(ptr, pContainer))
    fun Load(pContainer: CValuesRef<*>?): Int = memScoped { Load(pContainer?.getPointer(this)) }
    fun GetPartCount(pResult: CPointer<*>?): Int = checkHresult(abiIDxcContainerReflection_4(ptr, pResult))
    fun GetPartCount(pResult: CValuesRef<*>?): Int = memScoped { GetPartCount(pResult?.getPointer(this)) }
    fun GetPartKind(idx: UInt, pResult: CPointer<*>?): Int = checkHresult(abiIDxcContainerReflection_5(ptr, idx, pResult))
    fun GetPartKind(idx: UInt, pResult: CValuesRef<*>?): Int = memScoped { GetPartKind(idx, pResult?.getPointer(this)) }
    fun GetPartContent(idx: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcContainerReflection_6(ptr, idx, ppResult))
    fun GetPartContent(idx: UInt, ppResult: CValuesRef<*>?): Int = memScoped { GetPartContent(idx, ppResult?.getPointer(this)) }
    fun FindFirstPartKind(kind: UInt, pResult: CPointer<*>?): Int = checkHresult(abiIDxcContainerReflection_7(ptr, kind, pResult))
    fun FindFirstPartKind(kind: UInt, pResult: CValuesRef<*>?): Int = memScoped { FindFirstPartKind(kind, pResult?.getPointer(this)) }
    fun GetPartReflection(idx: UInt, iid: CPointer<*>?, ppvObject: CPointer<*>?): Int = checkHresult(abiIDxcContainerReflection_8(ptr, idx, iid, ppvObject))
    fun GetPartReflection(idx: UInt, iid: CValuesRef<*>?, ppvObject: CValuesRef<*>?): Int = memScoped { GetPartReflection(idx, iid?.getPointer(this), ppvObject?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2c21b26u, 0x8350u, 0x4bdcu, 0x976a331ce6f4c54cuL)
    }
}

interface IDxcContainerReflectionImpl {
    fun Load(pContainer: COpaquePointer?): Int
    fun GetPartCount(pResult: COpaquePointer?): Int
    fun GetPartKind(idx: UInt, pResult: COpaquePointer?): Int
    fun GetPartContent(idx: UInt, ppResult: COpaquePointer?): Int
    fun FindFirstPartKind(kind: UInt, pResult: COpaquePointer?): Int
    fun GetPartReflection(idx: UInt, iid: COpaquePointer?, ppvObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd2c21b26u, 0x8350u, 0x4bdcu, 0x976a331ce6f4c54cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd2c21b26u, 0x8350u, 0x4bdcu, 0x976a331ce6f4c54cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcContainerReflectionImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcContainerReflectionImpl).GetPartCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcContainerReflectionImpl).GetPartKind(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcContainerReflectionImpl).GetPartContent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcContainerReflectionImpl).FindFirstPartKind(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDxcContainerReflectionImpl).GetPartReflection(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDxcExtraOutputs_3(self: COpaquePointer?): UInt = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDxcExtraOutputs_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

open class IDxcExtraOutputs(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOutputCount(): UInt = abiIDxcExtraOutputs_3(ptr)
    fun GetOutput(uIndex: UInt, iid: CPointer<*>?, ppvObject: CPointer<*>?, ppOutputType: CPointer<*>?, ppOutputName: CPointer<*>?): Int = checkHresult(abiIDxcExtraOutputs_4(ptr, uIndex, iid, ppvObject, ppOutputType, ppOutputName))
    fun GetOutput(uIndex: UInt, iid: CValuesRef<*>?, ppvObject: CValuesRef<*>?, ppOutputType: CValuesRef<*>?, ppOutputName: CValuesRef<*>?): Int = memScoped { GetOutput(uIndex, iid?.getPointer(this), ppvObject?.getPointer(this), ppOutputType?.getPointer(this), ppOutputName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x319b37a2u, 0xa5c2u, 0x494au, 0xa5de4801b2faf989uL)
    }
}

interface IDxcExtraOutputsImpl {
    fun GetOutput(uIndex: UInt, iid: COpaquePointer?, ppvObject: COpaquePointer?, ppOutputType: COpaquePointer?, ppOutputName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x319b37a2u, 0xa5c2u, 0x494au, 0xa5de4801b2faf989uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x319b37a2u, 0xa5c2u, 0x494au, 0xa5de4801b2faf989uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDxcExtraOutputsImpl).GetOutput(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIDxcIncludeHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDxcIncludeHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun LoadSource(pFilename: CPointer<*>?, ppIncludeSource: CPointer<*>?): Int = checkHresult(abiIDxcIncludeHandler_3(ptr, pFilename, ppIncludeSource))
    fun LoadSource(pFilename: CValuesRef<*>?, ppIncludeSource: CValuesRef<*>?): Int = memScoped { LoadSource(pFilename?.getPointer(this), ppIncludeSource?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f61fc7du, 0x950du, 0x467fu, 0xb3e33c02fb49187cuL)
    }
}

interface IDxcIncludeHandlerImpl {
    fun LoadSource(pFilename: COpaquePointer?, ppIncludeSource: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f61fc7du, 0x950du, 0x467fu, 0xb3e33c02fb49187cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7f61fc7du, 0x950du, 0x467fu, 0xb3e33c02fb49187cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcIncludeHandlerImpl).LoadSource(a0, a1) } },
            ))
        }
    }
}

private fun abiIDxcLibrary_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcLibrary_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDxcLibrary_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDxcLibrary_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDxcLibrary_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDxcLibrary_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIDxcLibrary_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcLibrary_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDxcLibrary_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDxcLibrary_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDxcLibrary(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetMalloc(pMalloc: CPointer<*>?): Int = checkHresult(abiIDxcLibrary_3(ptr, pMalloc))
    fun SetMalloc(pMalloc: CValuesRef<*>?): Int = memScoped { SetMalloc(pMalloc?.getPointer(this)) }
    fun CreateBlobFromBlob(pBlob: CPointer<*>?, offset: UInt, length: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcLibrary_4(ptr, pBlob, offset, length, ppResult))
    fun CreateBlobFromBlob(pBlob: CValuesRef<*>?, offset: UInt, length: UInt, ppResult: CValuesRef<*>?): Int = memScoped { CreateBlobFromBlob(pBlob?.getPointer(this), offset, length, ppResult?.getPointer(this)) }
    fun CreateBlobFromFile(pFileName: CPointer<*>?, codePage: CPointer<*>?, pBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcLibrary_5(ptr, pFileName, codePage, pBlobEncoding))
    fun CreateBlobFromFile(pFileName: CValuesRef<*>?, codePage: CValuesRef<*>?, pBlobEncoding: CValuesRef<*>?): Int = memScoped { CreateBlobFromFile(pFileName?.getPointer(this), codePage?.getPointer(this), pBlobEncoding?.getPointer(this)) }
    fun CreateBlobWithEncodingFromPinned(pText: CPointer<*>?, size: UInt, codePage: UInt, pBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcLibrary_6(ptr, pText, size, codePage, pBlobEncoding))
    fun CreateBlobWithEncodingFromPinned(pText: CValuesRef<*>?, size: UInt, codePage: UInt, pBlobEncoding: CValuesRef<*>?): Int = memScoped { CreateBlobWithEncodingFromPinned(pText?.getPointer(this), size, codePage, pBlobEncoding?.getPointer(this)) }
    fun CreateBlobWithEncodingOnHeapCopy(pText: CPointer<*>?, size: UInt, codePage: UInt, pBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcLibrary_7(ptr, pText, size, codePage, pBlobEncoding))
    fun CreateBlobWithEncodingOnHeapCopy(pText: CValuesRef<*>?, size: UInt, codePage: UInt, pBlobEncoding: CValuesRef<*>?): Int = memScoped { CreateBlobWithEncodingOnHeapCopy(pText?.getPointer(this), size, codePage, pBlobEncoding?.getPointer(this)) }
    fun CreateBlobWithEncodingOnMalloc(pText: CPointer<*>?, pIMalloc: CPointer<*>?, size: UInt, codePage: UInt, pBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcLibrary_8(ptr, pText, pIMalloc, size, codePage, pBlobEncoding))
    fun CreateBlobWithEncodingOnMalloc(pText: CValuesRef<*>?, pIMalloc: CValuesRef<*>?, size: UInt, codePage: UInt, pBlobEncoding: CValuesRef<*>?): Int = memScoped { CreateBlobWithEncodingOnMalloc(pText?.getPointer(this), pIMalloc?.getPointer(this), size, codePage, pBlobEncoding?.getPointer(this)) }
    fun CreateIncludeHandler(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcLibrary_9(ptr, ppResult))
    fun CreateIncludeHandler(ppResult: CValuesRef<*>?): Int = memScoped { CreateIncludeHandler(ppResult?.getPointer(this)) }
    fun CreateStreamFromBlobReadOnly(pBlob: CPointer<*>?, ppStream: CPointer<*>?): Int = checkHresult(abiIDxcLibrary_10(ptr, pBlob, ppStream))
    fun CreateStreamFromBlobReadOnly(pBlob: CValuesRef<*>?, ppStream: CValuesRef<*>?): Int = memScoped { CreateStreamFromBlobReadOnly(pBlob?.getPointer(this), ppStream?.getPointer(this)) }
    fun GetBlobAsUtf8(pBlob: CPointer<*>?, pBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcLibrary_11(ptr, pBlob, pBlobEncoding))
    fun GetBlobAsUtf8(pBlob: CValuesRef<*>?, pBlobEncoding: CValuesRef<*>?): Int = memScoped { GetBlobAsUtf8(pBlob?.getPointer(this), pBlobEncoding?.getPointer(this)) }
    fun GetBlobAsWide(pBlob: CPointer<*>?, pBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcLibrary_12(ptr, pBlob, pBlobEncoding))
    fun GetBlobAsWide(pBlob: CValuesRef<*>?, pBlobEncoding: CValuesRef<*>?): Int = memScoped { GetBlobAsWide(pBlob?.getPointer(this), pBlobEncoding?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5204dc7u, 0xd18cu, 0x4c3cu, 0xbdfb851673980fe7uL)
    }
}

interface IDxcLibraryImpl {
    fun SetMalloc(pMalloc: COpaquePointer?): Int
    fun CreateBlobFromBlob(pBlob: COpaquePointer?, offset: UInt, length: UInt, ppResult: COpaquePointer?): Int
    fun CreateBlobFromFile(pFileName: COpaquePointer?, codePage: COpaquePointer?, pBlobEncoding: COpaquePointer?): Int
    fun CreateBlobWithEncodingFromPinned(pText: COpaquePointer?, size: UInt, codePage: UInt, pBlobEncoding: COpaquePointer?): Int
    fun CreateBlobWithEncodingOnHeapCopy(pText: COpaquePointer?, size: UInt, codePage: UInt, pBlobEncoding: COpaquePointer?): Int
    fun CreateBlobWithEncodingOnMalloc(pText: COpaquePointer?, pIMalloc: COpaquePointer?, size: UInt, codePage: UInt, pBlobEncoding: COpaquePointer?): Int
    fun CreateIncludeHandler(ppResult: COpaquePointer?): Int
    fun CreateStreamFromBlobReadOnly(pBlob: COpaquePointer?, ppStream: COpaquePointer?): Int
    fun GetBlobAsUtf8(pBlob: COpaquePointer?, pBlobEncoding: COpaquePointer?): Int
    fun GetBlobAsWide(pBlob: COpaquePointer?, pBlobEncoding: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5204dc7u, 0xd18cu, 0x4c3cu, 0xbdfb851673980fe7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe5204dc7u, 0xd18cu, 0x4c3cu, 0xbdfb851673980fe7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcLibraryImpl).SetMalloc(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDxcLibraryImpl).CreateBlobFromBlob(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDxcLibraryImpl).CreateBlobFromFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDxcLibraryImpl).CreateBlobWithEncodingFromPinned(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDxcLibraryImpl).CreateBlobWithEncodingOnHeapCopy(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDxcLibraryImpl).CreateBlobWithEncodingOnMalloc(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcLibraryImpl).CreateIncludeHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcLibraryImpl).CreateStreamFromBlobReadOnly(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcLibraryImpl).GetBlobAsUtf8(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcLibraryImpl).GetBlobAsWide(a0, a1) } },
            ))
        }
    }
}

private fun abiIDxcLinker_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDxcLinker_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), a3.toInt(), address(a4), a5.toInt(), address(a6))

open class IDxcLinker(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun RegisterLibrary(pLibName: CPointer<*>?, pLib: CPointer<*>?): Int = checkHresult(abiIDxcLinker_3(ptr, pLibName, pLib))
    fun RegisterLibrary(pLibName: CValuesRef<*>?, pLib: CValuesRef<*>?): Int = memScoped { RegisterLibrary(pLibName?.getPointer(this), pLib?.getPointer(this)) }
    fun Link(pEntryName: CPointer<*>?, pTargetProfile: CPointer<*>?, pLibNames: CPointer<*>?, libCount: UInt, pArguments: CPointer<*>?, argCount: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcLinker_4(ptr, pEntryName, pTargetProfile, pLibNames, libCount, pArguments, argCount, ppResult))
    fun Link(pEntryName: CValuesRef<*>?, pTargetProfile: CValuesRef<*>?, pLibNames: CValuesRef<*>?, libCount: UInt, pArguments: CValuesRef<*>?, argCount: UInt, ppResult: CValuesRef<*>?): Int = memScoped { Link(pEntryName?.getPointer(this), pTargetProfile?.getPointer(this), pLibNames?.getPointer(this), libCount, pArguments?.getPointer(this), argCount, ppResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1b5be2au, 0x62ddu, 0x4327u, 0xa1c242ac1e1e78e6uL)
    }
}

interface IDxcLinkerImpl {
    fun RegisterLibrary(pLibName: COpaquePointer?, pLib: COpaquePointer?): Int
    fun Link(pEntryName: COpaquePointer?, pTargetProfile: COpaquePointer?, pLibNames: COpaquePointer?, libCount: UInt, pArguments: COpaquePointer?, argCount: UInt, ppResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf1b5be2au, 0x62ddu, 0x4327u, 0xa1c242ac1e1e78e6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf1b5be2au, 0x62ddu, 0x4327u, 0xa1c242ac1e1e78e6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcLinkerImpl).RegisterLibrary(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IDxcLinkerImpl).Link(a0, a1, a2, a3, a4, a5, a6) } },
            ))
        }
    }
}

private fun abiIDxcOperationResult_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcOperationResult_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcOperationResult_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDxcOperationResult(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStatus(pStatus: CPointer<*>?): Int = checkHresult(abiIDxcOperationResult_3(ptr, pStatus))
    fun GetStatus(pStatus: CValuesRef<*>?): Int = memScoped { GetStatus(pStatus?.getPointer(this)) }
    fun GetResult(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcOperationResult_4(ptr, ppResult))
    fun GetResult(ppResult: CValuesRef<*>?): Int = memScoped { GetResult(ppResult?.getPointer(this)) }
    fun GetErrorBuffer(ppErrors: CPointer<*>?): Int = checkHresult(abiIDxcOperationResult_5(ptr, ppErrors))
    fun GetErrorBuffer(ppErrors: CValuesRef<*>?): Int = memScoped { GetErrorBuffer(ppErrors?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcedb484au, 0xd4e9u, 0x445au, 0xb991ca21ca157dc2uL)
    }
}

interface IDxcOperationResultImpl {
    fun GetStatus(pStatus: COpaquePointer?): Int
    fun GetResult(ppResult: COpaquePointer?): Int
    fun GetErrorBuffer(ppErrors: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xcedb484au, 0xd4e9u, 0x445au, 0xb991ca21ca157dc2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xcedb484au, 0xd4e9u, 0x445au, 0xb991ca21ca157dc2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcOperationResultImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcOperationResultImpl).GetResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcOperationResultImpl).GetErrorBuffer(a0) } },
            ))
        }
    }
}

private fun abiIDxcOptimizer_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcOptimizer_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcOptimizer_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

open class IDxcOptimizer(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAvailablePassCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcOptimizer_3(ptr, pCount))
    fun GetAvailablePassCount(pCount: CValuesRef<*>?): Int = memScoped { GetAvailablePassCount(pCount?.getPointer(this)) }
    fun GetAvailablePass(index: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcOptimizer_4(ptr, index, ppResult))
    fun GetAvailablePass(index: UInt, ppResult: CValuesRef<*>?): Int = memScoped { GetAvailablePass(index, ppResult?.getPointer(this)) }
    fun RunOptimizer(pBlob: CPointer<*>?, ppOptions: CPointer<*>?, optionCount: UInt, pOutputModule: CPointer<*>?, ppOutputText: CPointer<*>?): Int = checkHresult(abiIDxcOptimizer_5(ptr, pBlob, ppOptions, optionCount, pOutputModule, ppOutputText))
    fun RunOptimizer(pBlob: CValuesRef<*>?, ppOptions: CValuesRef<*>?, optionCount: UInt, pOutputModule: CValuesRef<*>?, ppOutputText: CValuesRef<*>?): Int = memScoped { RunOptimizer(pBlob?.getPointer(this), ppOptions?.getPointer(this), optionCount, pOutputModule?.getPointer(this), ppOutputText?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25740e2eu, 0x9cbau, 0x401bu, 0x91194fb42f39f270uL)
    }
}

interface IDxcOptimizerImpl {
    fun GetAvailablePassCount(pCount: COpaquePointer?): Int
    fun GetAvailablePass(index: UInt, ppResult: COpaquePointer?): Int
    fun RunOptimizer(pBlob: COpaquePointer?, ppOptions: COpaquePointer?, optionCount: UInt, pOutputModule: COpaquePointer?, ppOutputText: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x25740e2eu, 0x9cbau, 0x401bu, 0x91194fb42f39f270uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x25740e2eu, 0x9cbau, 0x401bu, 0x91194fb42f39f270uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcOptimizerImpl).GetAvailablePassCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcOptimizerImpl).GetAvailablePass(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IDxcOptimizerImpl).RunOptimizer(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIDxcOptimizerPass_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcOptimizerPass_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcOptimizerPass_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcOptimizerPass_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcOptimizerPass_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IDxcOptimizerPass(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetOptionName(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcOptimizerPass_3(ptr, ppResult))
    fun GetOptionName(ppResult: CValuesRef<*>?): Int = memScoped { GetOptionName(ppResult?.getPointer(this)) }
    fun GetDescription(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcOptimizerPass_4(ptr, ppResult))
    fun GetDescription(ppResult: CValuesRef<*>?): Int = memScoped { GetDescription(ppResult?.getPointer(this)) }
    fun GetOptionArgCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcOptimizerPass_5(ptr, pCount))
    fun GetOptionArgCount(pCount: CValuesRef<*>?): Int = memScoped { GetOptionArgCount(pCount?.getPointer(this)) }
    fun GetOptionArgName(argIndex: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcOptimizerPass_6(ptr, argIndex, ppResult))
    fun GetOptionArgName(argIndex: UInt, ppResult: CValuesRef<*>?): Int = memScoped { GetOptionArgName(argIndex, ppResult?.getPointer(this)) }
    fun GetOptionArgDescription(argIndex: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcOptimizerPass_7(ptr, argIndex, ppResult))
    fun GetOptionArgDescription(argIndex: UInt, ppResult: CValuesRef<*>?): Int = memScoped { GetOptionArgDescription(argIndex, ppResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae2cd79fu, 0xcc22u, 0x453fu, 0x9b6bb124e7a5204cuL)
    }
}

interface IDxcOptimizerPassImpl {
    fun GetOptionName(ppResult: COpaquePointer?): Int
    fun GetDescription(ppResult: COpaquePointer?): Int
    fun GetOptionArgCount(pCount: COpaquePointer?): Int
    fun GetOptionArgName(argIndex: UInt, ppResult: COpaquePointer?): Int
    fun GetOptionArgDescription(argIndex: UInt, ppResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xae2cd79fu, 0xcc22u, 0x453fu, 0x9b6bb124e7a5204cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xae2cd79fu, 0xcc22u, 0x453fu, 0x9b6bb124e7a5204cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcOptimizerPassImpl).GetOptionName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcOptimizerPassImpl).GetDescription(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcOptimizerPassImpl).GetOptionArgCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcOptimizerPassImpl).GetOptionArgName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcOptimizerPassImpl).GetOptionArgDescription(a0, a1) } },
            ))
        }
    }
}

private fun abiIDxcPdbUtils_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcPdbUtils_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcPdbUtils_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcPdbUtils_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcPdbUtils_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDxcPdbUtils_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcPdbUtils_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_20(self: COpaquePointer?): Int = method(self, 20).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDxcPdbUtils_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils_25(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIDxcPdbUtils_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDxcPdbUtils(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Load(pPdbOrDxil: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_3(ptr, pPdbOrDxil))
    fun Load(pPdbOrDxil: CValuesRef<*>?): Int = memScoped { Load(pPdbOrDxil?.getPointer(this)) }
    fun GetSourceCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_4(ptr, pCount))
    fun GetSourceCount(pCount: CValuesRef<*>?): Int = memScoped { GetSourceCount(pCount?.getPointer(this)) }
    fun GetSource(uIndex: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_5(ptr, uIndex, ppResult))
    fun GetSource(uIndex: UInt, ppResult: CValuesRef<*>?): Int = memScoped { GetSource(uIndex, ppResult?.getPointer(this)) }
    fun GetSourceName(uIndex: UInt, pResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_6(ptr, uIndex, pResult))
    fun GetSourceName(uIndex: UInt, pResult: CValuesRef<*>?): Int = memScoped { GetSourceName(uIndex, pResult?.getPointer(this)) }
    fun GetFlagCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_7(ptr, pCount))
    fun GetFlagCount(pCount: CValuesRef<*>?): Int = memScoped { GetFlagCount(pCount?.getPointer(this)) }
    fun GetFlag(uIndex: UInt, pResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_8(ptr, uIndex, pResult))
    fun GetFlag(uIndex: UInt, pResult: CValuesRef<*>?): Int = memScoped { GetFlag(uIndex, pResult?.getPointer(this)) }
    fun GetArgCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_9(ptr, pCount))
    fun GetArgCount(pCount: CValuesRef<*>?): Int = memScoped { GetArgCount(pCount?.getPointer(this)) }
    fun GetArg(uIndex: UInt, pResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_10(ptr, uIndex, pResult))
    fun GetArg(uIndex: UInt, pResult: CValuesRef<*>?): Int = memScoped { GetArg(uIndex, pResult?.getPointer(this)) }
    fun GetArgPairCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_11(ptr, pCount))
    fun GetArgPairCount(pCount: CValuesRef<*>?): Int = memScoped { GetArgPairCount(pCount?.getPointer(this)) }
    fun GetArgPair(uIndex: UInt, pName: CPointer<*>?, pValue: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_12(ptr, uIndex, pName, pValue))
    fun GetArgPair(uIndex: UInt, pName: CValuesRef<*>?, pValue: CValuesRef<*>?): Int = memScoped { GetArgPair(uIndex, pName?.getPointer(this), pValue?.getPointer(this)) }
    fun GetDefineCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_13(ptr, pCount))
    fun GetDefineCount(pCount: CValuesRef<*>?): Int = memScoped { GetDefineCount(pCount?.getPointer(this)) }
    fun GetDefine(uIndex: UInt, pResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_14(ptr, uIndex, pResult))
    fun GetDefine(uIndex: UInt, pResult: CValuesRef<*>?): Int = memScoped { GetDefine(uIndex, pResult?.getPointer(this)) }
    fun GetTargetProfile(pResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_15(ptr, pResult))
    fun GetTargetProfile(pResult: CValuesRef<*>?): Int = memScoped { GetTargetProfile(pResult?.getPointer(this)) }
    fun GetEntryPoint(pResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_16(ptr, pResult))
    fun GetEntryPoint(pResult: CValuesRef<*>?): Int = memScoped { GetEntryPoint(pResult?.getPointer(this)) }
    fun GetMainFileName(pResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_17(ptr, pResult))
    fun GetMainFileName(pResult: CValuesRef<*>?): Int = memScoped { GetMainFileName(pResult?.getPointer(this)) }
    fun GetHash(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_18(ptr, ppResult))
    fun GetHash(ppResult: CValuesRef<*>?): Int = memScoped { GetHash(ppResult?.getPointer(this)) }
    fun GetName(pResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_19(ptr, pResult))
    fun GetName(pResult: CValuesRef<*>?): Int = memScoped { GetName(pResult?.getPointer(this)) }
    fun IsFullPDB(): Int = abiIDxcPdbUtils_20(ptr)
    fun GetFullPDB(ppFullPDB: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_21(ptr, ppFullPDB))
    fun GetFullPDB(ppFullPDB: CValuesRef<*>?): Int = memScoped { GetFullPDB(ppFullPDB?.getPointer(this)) }
    fun GetVersionInfo(ppVersionInfo: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_22(ptr, ppVersionInfo))
    fun GetVersionInfo(ppVersionInfo: CValuesRef<*>?): Int = memScoped { GetVersionInfo(ppVersionInfo?.getPointer(this)) }
    fun SetCompiler(pCompiler: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_23(ptr, pCompiler))
    fun SetCompiler(pCompiler: CValuesRef<*>?): Int = memScoped { SetCompiler(pCompiler?.getPointer(this)) }
    fun CompileForFullPDB(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_24(ptr, ppResult))
    fun CompileForFullPDB(ppResult: CValuesRef<*>?): Int = memScoped { CompileForFullPDB(ppResult?.getPointer(this)) }
    fun OverrideArgs(pArgPairs: CPointer<*>?, uNumArgPairs: UInt): Int = checkHresult(abiIDxcPdbUtils_25(ptr, pArgPairs, uNumArgPairs))
    fun OverrideArgs(pArgPairs: CValuesRef<*>?, uNumArgPairs: UInt): Int = memScoped { OverrideArgs(pArgPairs?.getPointer(this), uNumArgPairs) }
    fun OverrideRootSignature(pRootSignature: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils_26(ptr, pRootSignature))
    fun OverrideRootSignature(pRootSignature: CValuesRef<*>?): Int = memScoped { OverrideRootSignature(pRootSignature?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6c9647eu, 0x9d6au, 0x4c3bu, 0xb94c524b5a6c343duL)
    }
}

interface IDxcPdbUtilsImpl {
    fun Load(pPdbOrDxil: COpaquePointer?): Int
    fun GetSourceCount(pCount: COpaquePointer?): Int
    fun GetSource(uIndex: UInt, ppResult: COpaquePointer?): Int
    fun GetSourceName(uIndex: UInt, pResult: COpaquePointer?): Int
    fun GetFlagCount(pCount: COpaquePointer?): Int
    fun GetFlag(uIndex: UInt, pResult: COpaquePointer?): Int
    fun GetArgCount(pCount: COpaquePointer?): Int
    fun GetArg(uIndex: UInt, pResult: COpaquePointer?): Int
    fun GetArgPairCount(pCount: COpaquePointer?): Int
    fun GetArgPair(uIndex: UInt, pName: COpaquePointer?, pValue: COpaquePointer?): Int
    fun GetDefineCount(pCount: COpaquePointer?): Int
    fun GetDefine(uIndex: UInt, pResult: COpaquePointer?): Int
    fun GetTargetProfile(pResult: COpaquePointer?): Int
    fun GetEntryPoint(pResult: COpaquePointer?): Int
    fun GetMainFileName(pResult: COpaquePointer?): Int
    fun GetHash(ppResult: COpaquePointer?): Int
    fun GetName(pResult: COpaquePointer?): Int
    fun IsFullPDB(): Int
    fun GetFullPDB(ppFullPDB: COpaquePointer?): Int
    fun GetVersionInfo(ppVersionInfo: COpaquePointer?): Int
    fun SetCompiler(pCompiler: COpaquePointer?): Int
    fun CompileForFullPDB(ppResult: COpaquePointer?): Int
    fun OverrideArgs(pArgPairs: COpaquePointer?, uNumArgPairs: UInt): Int
    fun OverrideRootSignature(pRootSignature: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe6c9647eu, 0x9d6au, 0x4c3bu, 0xb94c524b5a6c343duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe6c9647eu, 0x9d6au, 0x4c3bu, 0xb94c524b5a6c343duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetSourceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetSourceName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetFlagCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetFlag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetArgCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetArg(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetArgPairCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetArgPair(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetDefineCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetDefine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetTargetProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetEntryPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetMainFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetHash(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetName(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).IsFullPDB() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetFullPDB(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).GetVersionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).SetCompiler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).CompileForFullPDB(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IDxcPdbUtilsImpl).OverrideArgs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtilsImpl).OverrideRootSignature(a0) } },
            ))
        }
    }
}

private fun abiIDxcPdbUtils2_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcPdbUtils2_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcPdbUtils2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDxcPdbUtils2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcPdbUtils2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcPdbUtils2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIDxcPdbUtils2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIDxcPdbUtils2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcPdbUtils2_26(self: COpaquePointer?): Int = method(self, 26).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIDxcPdbUtils2_27(self: COpaquePointer?): Int = method(self, 27).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDxcPdbUtils2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Load(pPdbOrDxil: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_3(ptr, pPdbOrDxil))
    fun Load(pPdbOrDxil: CValuesRef<*>?): Int = memScoped { Load(pPdbOrDxil?.getPointer(this)) }
    fun GetSourceCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_4(ptr, pCount))
    fun GetSourceCount(pCount: CValuesRef<*>?): Int = memScoped { GetSourceCount(pCount?.getPointer(this)) }
    fun GetSource(uIndex: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_5(ptr, uIndex, ppResult))
    fun GetSource(uIndex: UInt, ppResult: CValuesRef<*>?): Int = memScoped { GetSource(uIndex, ppResult?.getPointer(this)) }
    fun GetSourceName(uIndex: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_6(ptr, uIndex, ppResult))
    fun GetSourceName(uIndex: UInt, ppResult: CValuesRef<*>?): Int = memScoped { GetSourceName(uIndex, ppResult?.getPointer(this)) }
    fun GetLibraryPDBCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_7(ptr, pCount))
    fun GetLibraryPDBCount(pCount: CValuesRef<*>?): Int = memScoped { GetLibraryPDBCount(pCount?.getPointer(this)) }
    fun GetLibraryPDB(uIndex: UInt, ppOutPdbUtils: CPointer<*>?, ppLibraryName: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_8(ptr, uIndex, ppOutPdbUtils, ppLibraryName))
    fun GetLibraryPDB(uIndex: UInt, ppOutPdbUtils: CValuesRef<*>?, ppLibraryName: CValuesRef<*>?): Int = memScoped { GetLibraryPDB(uIndex, ppOutPdbUtils?.getPointer(this), ppLibraryName?.getPointer(this)) }
    fun GetFlagCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_9(ptr, pCount))
    fun GetFlagCount(pCount: CValuesRef<*>?): Int = memScoped { GetFlagCount(pCount?.getPointer(this)) }
    fun GetFlag(uIndex: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_10(ptr, uIndex, ppResult))
    fun GetFlag(uIndex: UInt, ppResult: CValuesRef<*>?): Int = memScoped { GetFlag(uIndex, ppResult?.getPointer(this)) }
    fun GetArgCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_11(ptr, pCount))
    fun GetArgCount(pCount: CValuesRef<*>?): Int = memScoped { GetArgCount(pCount?.getPointer(this)) }
    fun GetArg(uIndex: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_12(ptr, uIndex, ppResult))
    fun GetArg(uIndex: UInt, ppResult: CValuesRef<*>?): Int = memScoped { GetArg(uIndex, ppResult?.getPointer(this)) }
    fun GetArgPairCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_13(ptr, pCount))
    fun GetArgPairCount(pCount: CValuesRef<*>?): Int = memScoped { GetArgPairCount(pCount?.getPointer(this)) }
    fun GetArgPair(uIndex: UInt, ppName: CPointer<*>?, ppValue: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_14(ptr, uIndex, ppName, ppValue))
    fun GetArgPair(uIndex: UInt, ppName: CValuesRef<*>?, ppValue: CValuesRef<*>?): Int = memScoped { GetArgPair(uIndex, ppName?.getPointer(this), ppValue?.getPointer(this)) }
    fun GetDefineCount(pCount: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_15(ptr, pCount))
    fun GetDefineCount(pCount: CValuesRef<*>?): Int = memScoped { GetDefineCount(pCount?.getPointer(this)) }
    fun GetDefine(uIndex: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_16(ptr, uIndex, ppResult))
    fun GetDefine(uIndex: UInt, ppResult: CValuesRef<*>?): Int = memScoped { GetDefine(uIndex, ppResult?.getPointer(this)) }
    fun GetTargetProfile(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_17(ptr, ppResult))
    fun GetTargetProfile(ppResult: CValuesRef<*>?): Int = memScoped { GetTargetProfile(ppResult?.getPointer(this)) }
    fun GetEntryPoint(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_18(ptr, ppResult))
    fun GetEntryPoint(ppResult: CValuesRef<*>?): Int = memScoped { GetEntryPoint(ppResult?.getPointer(this)) }
    fun GetMainFileName(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_19(ptr, ppResult))
    fun GetMainFileName(ppResult: CValuesRef<*>?): Int = memScoped { GetMainFileName(ppResult?.getPointer(this)) }
    fun GetHash(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_20(ptr, ppResult))
    fun GetHash(ppResult: CValuesRef<*>?): Int = memScoped { GetHash(ppResult?.getPointer(this)) }
    fun GetName(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_21(ptr, ppResult))
    fun GetName(ppResult: CValuesRef<*>?): Int = memScoped { GetName(ppResult?.getPointer(this)) }
    fun GetVersionInfo(ppVersionInfo: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_22(ptr, ppVersionInfo))
    fun GetVersionInfo(ppVersionInfo: CValuesRef<*>?): Int = memScoped { GetVersionInfo(ppVersionInfo?.getPointer(this)) }
    fun GetCustomToolchainID(pID: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_23(ptr, pID))
    fun GetCustomToolchainID(pID: CValuesRef<*>?): Int = memScoped { GetCustomToolchainID(pID?.getPointer(this)) }
    fun GetCustomToolchainData(ppBlob: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_24(ptr, ppBlob))
    fun GetCustomToolchainData(ppBlob: CValuesRef<*>?): Int = memScoped { GetCustomToolchainData(ppBlob?.getPointer(this)) }
    fun GetWholeDxil(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcPdbUtils2_25(ptr, ppResult))
    fun GetWholeDxil(ppResult: CValuesRef<*>?): Int = memScoped { GetWholeDxil(ppResult?.getPointer(this)) }
    fun IsFullPDB(): Int = abiIDxcPdbUtils2_26(ptr)
    fun IsPDBRef(): Int = abiIDxcPdbUtils2_27(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4315d938u, 0xf369u, 0x4f93u, 0x95a2252017cc3807uL)
    }
}

interface IDxcPdbUtils2Impl {
    fun Load(pPdbOrDxil: COpaquePointer?): Int
    fun GetSourceCount(pCount: COpaquePointer?): Int
    fun GetSource(uIndex: UInt, ppResult: COpaquePointer?): Int
    fun GetSourceName(uIndex: UInt, ppResult: COpaquePointer?): Int
    fun GetLibraryPDBCount(pCount: COpaquePointer?): Int
    fun GetLibraryPDB(uIndex: UInt, ppOutPdbUtils: COpaquePointer?, ppLibraryName: COpaquePointer?): Int
    fun GetFlagCount(pCount: COpaquePointer?): Int
    fun GetFlag(uIndex: UInt, ppResult: COpaquePointer?): Int
    fun GetArgCount(pCount: COpaquePointer?): Int
    fun GetArg(uIndex: UInt, ppResult: COpaquePointer?): Int
    fun GetArgPairCount(pCount: COpaquePointer?): Int
    fun GetArgPair(uIndex: UInt, ppName: COpaquePointer?, ppValue: COpaquePointer?): Int
    fun GetDefineCount(pCount: COpaquePointer?): Int
    fun GetDefine(uIndex: UInt, ppResult: COpaquePointer?): Int
    fun GetTargetProfile(ppResult: COpaquePointer?): Int
    fun GetEntryPoint(ppResult: COpaquePointer?): Int
    fun GetMainFileName(ppResult: COpaquePointer?): Int
    fun GetHash(ppResult: COpaquePointer?): Int
    fun GetName(ppResult: COpaquePointer?): Int
    fun GetVersionInfo(ppVersionInfo: COpaquePointer?): Int
    fun GetCustomToolchainID(pID: COpaquePointer?): Int
    fun GetCustomToolchainData(ppBlob: COpaquePointer?): Int
    fun GetWholeDxil(ppResult: COpaquePointer?): Int
    fun IsFullPDB(): Int
    fun IsPDBRef(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4315d938u, 0xf369u, 0x4f93u, 0x95a2252017cc3807uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4315d938u, 0xf369u, 0x4f93u, 0x95a2252017cc3807uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).Load(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetSourceCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetSource(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetSourceName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetLibraryPDBCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetLibraryPDB(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetFlagCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetFlag(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetArgCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetArg(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetArgPairCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetArgPair(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetDefineCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetDefine(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetTargetProfile(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetEntryPoint(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetMainFileName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetHash(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetVersionInfo(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetCustomToolchainID(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetCustomToolchainData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).GetWholeDxil(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).IsFullPDB() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDxcPdbUtils2Impl).IsPDBRef() } },
            ))
        }
    }
}

private fun abiIDxcResult_6(self: COpaquePointer?, a0: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIDxcResult_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3))

private fun abiIDxcResult_8(self: COpaquePointer?): UInt = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self)).toUInt()

private fun abiIDxcResult_9(self: COpaquePointer?, a0: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIDxcResult_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IDxcResult(ptr: COpaquePointer) : IDxcOperationResult(ptr) {
    fun HasOutput(dxcOutKind: Int): Int = abiIDxcResult_6(ptr, dxcOutKind)
    fun GetOutput(dxcOutKind: Int, iid: CPointer<*>?, ppvObject: CPointer<*>?, ppOutputName: CPointer<*>?): Int = checkHresult(abiIDxcResult_7(ptr, dxcOutKind, iid, ppvObject, ppOutputName))
    fun GetOutput(dxcOutKind: Int, iid: CValuesRef<*>?, ppvObject: CValuesRef<*>?, ppOutputName: CValuesRef<*>?): Int = memScoped { GetOutput(dxcOutKind, iid?.getPointer(this), ppvObject?.getPointer(this), ppOutputName?.getPointer(this)) }
    fun GetNumOutputs(): UInt = abiIDxcResult_8(ptr)
    fun GetOutputByIndex(Index: UInt): Int = abiIDxcResult_9(ptr, Index)
    fun PrimaryOutput(): Int = abiIDxcResult_10(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58346cdau, 0xdde7u, 0x4497u, 0x94616f87af5e0659uL)
    }
}

interface IDxcResultImpl : IDxcOperationResultImpl {
    fun HasOutput(dxcOutKind: Int): Int
    fun GetOutput(dxcOutKind: Int, iid: COpaquePointer?, ppvObject: COpaquePointer?, ppOutputName: COpaquePointer?): Int
    fun GetOutputByIndex(Index: UInt): Int
    fun PrimaryOutput(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x58346cdau, 0xdde7u, 0x4497u, 0x94616f87af5e0659uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x58346cdau, 0xdde7u, 0x4497u, 0x94616f87af5e0659uL), guidOf(0xcedb484au, 0xd4e9u, 0x445au, 0xb991ca21ca157dc2uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcResultImpl).GetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcResultImpl).GetResult(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcResultImpl).GetErrorBuffer(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IDxcResultImpl).HasOutput(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDxcResultImpl).GetOutput(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IDxcResultImpl).GetOutputByIndex(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IDxcResultImpl).PrimaryOutput() } },
            ))
        }
    }
}

private fun abiIDxcUtils_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDxcUtils_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDxcUtils_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIDxcUtils_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIDxcUtils_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDxcUtils_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDxcUtils_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIDxcUtils_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDxcUtils_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDxcUtils_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIDxcUtils_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIDxcUtils_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5), a6.toInt(), address(a7))

private fun abiIDxcUtils_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IDxcUtils(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CreateBlobFromBlob(pBlob: CPointer<*>?, offset: UInt, length: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcUtils_3(ptr, pBlob, offset, length, ppResult))
    fun CreateBlobFromBlob(pBlob: CValuesRef<*>?, offset: UInt, length: UInt, ppResult: CValuesRef<*>?): Int = memScoped { CreateBlobFromBlob(pBlob?.getPointer(this), offset, length, ppResult?.getPointer(this)) }
    fun CreateBlobFromPinned(pData: CPointer<*>?, size: UInt, codePage: UInt, ppBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcUtils_4(ptr, pData, size, codePage, ppBlobEncoding))
    fun CreateBlobFromPinned(pData: CValuesRef<*>?, size: UInt, codePage: UInt, ppBlobEncoding: CValuesRef<*>?): Int = memScoped { CreateBlobFromPinned(pData?.getPointer(this), size, codePage, ppBlobEncoding?.getPointer(this)) }
    fun MoveToBlob(pData: CPointer<*>?, pIMalloc: CPointer<*>?, size: UInt, codePage: UInt, ppBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcUtils_5(ptr, pData, pIMalloc, size, codePage, ppBlobEncoding))
    fun MoveToBlob(pData: CValuesRef<*>?, pIMalloc: CValuesRef<*>?, size: UInt, codePage: UInt, ppBlobEncoding: CValuesRef<*>?): Int = memScoped { MoveToBlob(pData?.getPointer(this), pIMalloc?.getPointer(this), size, codePage, ppBlobEncoding?.getPointer(this)) }
    fun CreateBlob(pData: CPointer<*>?, size: UInt, codePage: UInt, ppBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcUtils_6(ptr, pData, size, codePage, ppBlobEncoding))
    fun CreateBlob(pData: CValuesRef<*>?, size: UInt, codePage: UInt, ppBlobEncoding: CValuesRef<*>?): Int = memScoped { CreateBlob(pData?.getPointer(this), size, codePage, ppBlobEncoding?.getPointer(this)) }
    fun LoadFile(pFileName: CPointer<*>?, pCodePage: CPointer<*>?, ppBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcUtils_7(ptr, pFileName, pCodePage, ppBlobEncoding))
    fun LoadFile(pFileName: CValuesRef<*>?, pCodePage: CValuesRef<*>?, ppBlobEncoding: CValuesRef<*>?): Int = memScoped { LoadFile(pFileName?.getPointer(this), pCodePage?.getPointer(this), ppBlobEncoding?.getPointer(this)) }
    fun CreateReadOnlyStreamFromBlob(pBlob: CPointer<*>?, ppStream: CPointer<*>?): Int = checkHresult(abiIDxcUtils_8(ptr, pBlob, ppStream))
    fun CreateReadOnlyStreamFromBlob(pBlob: CValuesRef<*>?, ppStream: CValuesRef<*>?): Int = memScoped { CreateReadOnlyStreamFromBlob(pBlob?.getPointer(this), ppStream?.getPointer(this)) }
    fun CreateDefaultIncludeHandler(ppResult: CPointer<*>?): Int = checkHresult(abiIDxcUtils_9(ptr, ppResult))
    fun CreateDefaultIncludeHandler(ppResult: CValuesRef<*>?): Int = memScoped { CreateDefaultIncludeHandler(ppResult?.getPointer(this)) }
    fun GetBlobAsUtf8(pBlob: CPointer<*>?, ppBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcUtils_10(ptr, pBlob, ppBlobEncoding))
    fun GetBlobAsUtf8(pBlob: CValuesRef<*>?, ppBlobEncoding: CValuesRef<*>?): Int = memScoped { GetBlobAsUtf8(pBlob?.getPointer(this), ppBlobEncoding?.getPointer(this)) }
    fun GetBlobAsWide(pBlob: CPointer<*>?, ppBlobEncoding: CPointer<*>?): Int = checkHresult(abiIDxcUtils_11(ptr, pBlob, ppBlobEncoding))
    fun GetBlobAsWide(pBlob: CValuesRef<*>?, ppBlobEncoding: CValuesRef<*>?): Int = memScoped { GetBlobAsWide(pBlob?.getPointer(this), ppBlobEncoding?.getPointer(this)) }
    fun GetDxilContainerPart(pShader: CPointer<*>?, DxcPart: UInt, ppPartData: CPointer<*>?, pPartSizeInBytes: CPointer<*>?): Int = checkHresult(abiIDxcUtils_12(ptr, pShader, DxcPart, ppPartData, pPartSizeInBytes))
    fun GetDxilContainerPart(pShader: CValuesRef<*>?, DxcPart: UInt, ppPartData: CValuesRef<*>?, pPartSizeInBytes: CValuesRef<*>?): Int = memScoped { GetDxilContainerPart(pShader?.getPointer(this), DxcPart, ppPartData?.getPointer(this), pPartSizeInBytes?.getPointer(this)) }
    fun CreateReflection(pData: CPointer<*>?, iid: CPointer<*>?, ppvReflection: CPointer<*>?): Int = checkHresult(abiIDxcUtils_13(ptr, pData, iid, ppvReflection))
    fun CreateReflection(pData: CValuesRef<*>?, iid: CValuesRef<*>?, ppvReflection: CValuesRef<*>?): Int = memScoped { CreateReflection(pData?.getPointer(this), iid?.getPointer(this), ppvReflection?.getPointer(this)) }
    fun BuildArguments(pSourceName: CPointer<*>?, pEntryPoint: CPointer<*>?, pTargetProfile: CPointer<*>?, pArguments: CPointer<*>?, argCount: UInt, pDefines: CPointer<*>?, defineCount: UInt, ppArgs: CPointer<*>?): Int = checkHresult(abiIDxcUtils_14(ptr, pSourceName, pEntryPoint, pTargetProfile, pArguments, argCount, pDefines, defineCount, ppArgs))
    fun BuildArguments(pSourceName: CValuesRef<*>?, pEntryPoint: CValuesRef<*>?, pTargetProfile: CValuesRef<*>?, pArguments: CValuesRef<*>?, argCount: UInt, pDefines: CValuesRef<*>?, defineCount: UInt, ppArgs: CValuesRef<*>?): Int = memScoped { BuildArguments(pSourceName?.getPointer(this), pEntryPoint?.getPointer(this), pTargetProfile?.getPointer(this), pArguments?.getPointer(this), argCount, pDefines?.getPointer(this), defineCount, ppArgs?.getPointer(this)) }
    fun GetPDBContents(pPDBBlob: CPointer<*>?, ppHash: CPointer<*>?, ppContainer: CPointer<*>?): Int = checkHresult(abiIDxcUtils_15(ptr, pPDBBlob, ppHash, ppContainer))
    fun GetPDBContents(pPDBBlob: CValuesRef<*>?, ppHash: CValuesRef<*>?, ppContainer: CValuesRef<*>?): Int = memScoped { GetPDBContents(pPDBBlob?.getPointer(this), ppHash?.getPointer(this), ppContainer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4605c4cbu, 0x2019u, 0x492au, 0xada465f20bb7d67fuL)
    }
}

interface IDxcUtilsImpl {
    fun CreateBlobFromBlob(pBlob: COpaquePointer?, offset: UInt, length: UInt, ppResult: COpaquePointer?): Int
    fun CreateBlobFromPinned(pData: COpaquePointer?, size: UInt, codePage: UInt, ppBlobEncoding: COpaquePointer?): Int
    fun MoveToBlob(pData: COpaquePointer?, pIMalloc: COpaquePointer?, size: UInt, codePage: UInt, ppBlobEncoding: COpaquePointer?): Int
    fun CreateBlob(pData: COpaquePointer?, size: UInt, codePage: UInt, ppBlobEncoding: COpaquePointer?): Int
    fun LoadFile(pFileName: COpaquePointer?, pCodePage: COpaquePointer?, ppBlobEncoding: COpaquePointer?): Int
    fun CreateReadOnlyStreamFromBlob(pBlob: COpaquePointer?, ppStream: COpaquePointer?): Int
    fun CreateDefaultIncludeHandler(ppResult: COpaquePointer?): Int
    fun GetBlobAsUtf8(pBlob: COpaquePointer?, ppBlobEncoding: COpaquePointer?): Int
    fun GetBlobAsWide(pBlob: COpaquePointer?, ppBlobEncoding: COpaquePointer?): Int
    fun GetDxilContainerPart(pShader: COpaquePointer?, DxcPart: UInt, ppPartData: COpaquePointer?, pPartSizeInBytes: COpaquePointer?): Int
    fun CreateReflection(pData: COpaquePointer?, iid: COpaquePointer?, ppvReflection: COpaquePointer?): Int
    fun BuildArguments(pSourceName: COpaquePointer?, pEntryPoint: COpaquePointer?, pTargetProfile: COpaquePointer?, pArguments: COpaquePointer?, argCount: UInt, pDefines: COpaquePointer?, defineCount: UInt, ppArgs: COpaquePointer?): Int
    fun GetPDBContents(pPDBBlob: COpaquePointer?, ppHash: COpaquePointer?, ppContainer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4605c4cbu, 0x2019u, 0x492au, 0xada465f20bb7d67fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4605c4cbu, 0x2019u, 0x492au, 0xada465f20bb7d67fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).CreateBlobFromBlob(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).CreateBlobFromPinned(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).MoveToBlob(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).CreateBlob(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).LoadFile(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).CreateReadOnlyStreamFromBlob(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).CreateDefaultIncludeHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).GetBlobAsUtf8(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).GetBlobAsWide(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).GetDxilContainerPart(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).CreateReflection(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).BuildArguments(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IDxcUtilsImpl).GetPDBContents(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDxcValidator_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IDxcValidator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Validate(pShader: CPointer<*>?, Flags: UInt, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcValidator_3(ptr, pShader, Flags, ppResult))
    fun Validate(pShader: CValuesRef<*>?, Flags: UInt, ppResult: CValuesRef<*>?): Int = memScoped { Validate(pShader?.getPointer(this), Flags, ppResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6e82bd2u, 0x1fd7u, 0x4826u, 0x98112857e797f49auL)
    }
}

interface IDxcValidatorImpl {
    fun Validate(pShader: COpaquePointer?, Flags: UInt, ppResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa6e82bd2u, 0x1fd7u, 0x4826u, 0x98112857e797f49auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa6e82bd2u, 0x1fd7u, 0x4826u, 0x98112857e797f49auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDxcValidatorImpl).Validate(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIDxcValidator2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

open class IDxcValidator2(ptr: COpaquePointer) : IDxcValidator(ptr) {
    fun ValidateWithDebug(pShader: CPointer<*>?, Flags: UInt, pOptDebugBitcode: CPointer<*>?, ppResult: CPointer<*>?): Int = checkHresult(abiIDxcValidator2_4(ptr, pShader, Flags, pOptDebugBitcode, ppResult))
    fun ValidateWithDebug(pShader: CValuesRef<*>?, Flags: UInt, pOptDebugBitcode: CValuesRef<*>?, ppResult: CValuesRef<*>?): Int = memScoped { ValidateWithDebug(pShader?.getPointer(this), Flags, pOptDebugBitcode?.getPointer(this), ppResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x458e1fd1u, 0xb1b2u, 0x4750u, 0xa6e19c10f03bed92uL)
    }
}

interface IDxcValidator2Impl : IDxcValidatorImpl {
    fun ValidateWithDebug(pShader: COpaquePointer?, Flags: UInt, pOptDebugBitcode: COpaquePointer?, ppResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x458e1fd1u, 0xb1b2u, 0x4750u, 0xa6e19c10f03bed92uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x458e1fd1u, 0xb1b2u, 0x4750u, 0xa6e19c10f03bed92uL), guidOf(0xa6e82bd2u, 0x1fd7u, 0x4826u, 0x98112857e797f49auL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IDxcValidator2Impl).Validate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IDxcValidator2Impl).ValidateWithDebug(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIDxcVersionInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIDxcVersionInfo_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDxcVersionInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetVersion(pMajor: CPointer<*>?, pMinor: CPointer<*>?): Int = checkHresult(abiIDxcVersionInfo_3(ptr, pMajor, pMinor))
    fun GetVersion(pMajor: CValuesRef<*>?, pMinor: CValuesRef<*>?): Int = memScoped { GetVersion(pMajor?.getPointer(this), pMinor?.getPointer(this)) }
    fun GetFlags(pFlags: CPointer<*>?): Int = checkHresult(abiIDxcVersionInfo_4(ptr, pFlags))
    fun GetFlags(pFlags: CValuesRef<*>?): Int = memScoped { GetFlags(pFlags?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb04f5b50u, 0x2059u, 0x4f12u, 0xa8ffa1e0cde1cc7euL)
    }
}

interface IDxcVersionInfoImpl {
    fun GetVersion(pMajor: COpaquePointer?, pMinor: COpaquePointer?): Int
    fun GetFlags(pFlags: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb04f5b50u, 0x2059u, 0x4f12u, 0xa8ffa1e0cde1cc7euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb04f5b50u, 0x2059u, 0x4f12u, 0xa8ffa1e0cde1cc7euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcVersionInfoImpl).GetVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcVersionInfoImpl).GetFlags(a0) } },
            ))
        }
    }
}

private fun abiIDxcVersionInfo2_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IDxcVersionInfo2(ptr: COpaquePointer) : IDxcVersionInfo(ptr) {
    fun GetCommitInfo(pCommitCount: CPointer<*>?, pCommitHash: CPointer<*>?): Int = checkHresult(abiIDxcVersionInfo2_5(ptr, pCommitCount, pCommitHash))
    fun GetCommitInfo(pCommitCount: CValuesRef<*>?, pCommitHash: CValuesRef<*>?): Int = memScoped { GetCommitInfo(pCommitCount?.getPointer(this), pCommitHash?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb6904c4u, 0x42f0u, 0x4b62u, 0x9c46983af7da7c83uL)
    }
}

interface IDxcVersionInfo2Impl : IDxcVersionInfoImpl {
    fun GetCommitInfo(pCommitCount: COpaquePointer?, pCommitHash: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfb6904c4u, 0x42f0u, 0x4b62u, 0x9c46983af7da7c83uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfb6904c4u, 0x42f0u, 0x4b62u, 0x9c46983af7da7c83uL), guidOf(0xb04f5b50u, 0x2059u, 0x4f12u, 0xa8ffa1e0cde1cc7euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcVersionInfo2Impl).GetVersion(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcVersionInfo2Impl).GetFlags(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IDxcVersionInfo2Impl).GetCommitInfo(a0, a1) } },
            ))
        }
    }
}

private fun abiIDxcVersionInfo3_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IDxcVersionInfo3(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetCustomVersionString(pVersionString: CPointer<*>?): Int = checkHresult(abiIDxcVersionInfo3_3(ptr, pVersionString))
    fun GetCustomVersionString(pVersionString: CValuesRef<*>?): Int = memScoped { GetCustomVersionString(pVersionString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e13e843u, 0x9d25u, 0x473cu, 0x9ad203b2d0b44b1euL)
    }
}

interface IDxcVersionInfo3Impl {
    fun GetCustomVersionString(pVersionString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x5e13e843u, 0x9d25u, 0x473cu, 0x9ad203b2d0b44b1euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x5e13e843u, 0x9d25u, 0x473cu, 0x9ad203b2d0b44b1euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IDxcVersionInfo3Impl).GetCustomVersionString(a0) } },
            ))
        }
    }
}

