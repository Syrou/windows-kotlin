@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.graphics.direct3d.fxc

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(25)

const val D3DCOMPILER_DLL_W: String = "d3dcompiler_47.dll"

const val D3DCOMPILER_DLL_A: String = "d3dcompiler_47.dll"

const val D3D_COMPILER_VERSION: UInt = 0x2fu

const val D3DCOMPILE_DEBUG: UInt = 0x1u

const val D3DCOMPILE_SKIP_VALIDATION: UInt = 0x2u

const val D3DCOMPILE_SKIP_OPTIMIZATION: UInt = 0x4u

const val D3DCOMPILE_PACK_MATRIX_ROW_MAJOR: UInt = 0x8u

const val D3DCOMPILE_PACK_MATRIX_COLUMN_MAJOR: UInt = 0x10u

const val D3DCOMPILE_PARTIAL_PRECISION: UInt = 0x20u

const val D3DCOMPILE_FORCE_VS_SOFTWARE_NO_OPT: UInt = 0x40u

const val D3DCOMPILE_FORCE_PS_SOFTWARE_NO_OPT: UInt = 0x80u

const val D3DCOMPILE_NO_PRESHADER: UInt = 0x100u

const val D3DCOMPILE_AVOID_FLOW_CONTROL: UInt = 0x200u

const val D3DCOMPILE_PREFER_FLOW_CONTROL: UInt = 0x400u

const val D3DCOMPILE_ENABLE_STRICTNESS: UInt = 0x800u

const val D3DCOMPILE_ENABLE_BACKWARDS_COMPATIBILITY: UInt = 0x1000u

const val D3DCOMPILE_IEEE_STRICTNESS: UInt = 0x2000u

const val D3DCOMPILE_OPTIMIZATION_LEVEL0: UInt = 0x4000u

const val D3DCOMPILE_OPTIMIZATION_LEVEL1: UInt = 0x0u

const val D3DCOMPILE_OPTIMIZATION_LEVEL3: UInt = 0x8000u

const val D3DCOMPILE_RESERVED16: UInt = 0x10000u

const val D3DCOMPILE_RESERVED17: UInt = 0x20000u

const val D3DCOMPILE_WARNINGS_ARE_ERRORS: UInt = 0x40000u

const val D3DCOMPILE_RESOURCES_MAY_ALIAS: UInt = 0x80000u

const val D3DCOMPILE_ENABLE_UNBOUNDED_DESCRIPTOR_TABLES: UInt = 0x100000u

const val D3DCOMPILE_ALL_RESOURCES_BOUND: UInt = 0x200000u

const val D3DCOMPILE_DEBUG_NAME_FOR_SOURCE: UInt = 0x400000u

const val D3DCOMPILE_DEBUG_NAME_FOR_BINARY: UInt = 0x800000u

const val D3DCOMPILE_EFFECT_CHILD_EFFECT: UInt = 0x1u

const val D3DCOMPILE_EFFECT_ALLOW_SLOW_OPS: UInt = 0x2u

const val D3DCOMPILE_FLAGS2_FORCE_ROOT_SIGNATURE_LATEST: UInt = 0x0u

const val D3DCOMPILE_FLAGS2_FORCE_ROOT_SIGNATURE_1_0: UInt = 0x10u

const val D3DCOMPILE_FLAGS2_FORCE_ROOT_SIGNATURE_1_1: UInt = 0x20u

const val D3DCOMPILE_SECDATA_MERGE_UAV_SLOTS: UInt = 0x1u

const val D3DCOMPILE_SECDATA_PRESERVE_TEMPLATE_SLOTS: UInt = 0x2u

const val D3DCOMPILE_SECDATA_REQUIRE_TEMPLATE_MATCH: UInt = 0x4u

const val D3D_DISASM_ENABLE_COLOR_CODE: UInt = 0x1u

const val D3D_DISASM_ENABLE_DEFAULT_VALUE_PRINTS: UInt = 0x2u

const val D3D_DISASM_ENABLE_INSTRUCTION_NUMBERING: UInt = 0x4u

const val D3D_DISASM_ENABLE_INSTRUCTION_CYCLE: UInt = 0x8u

const val D3D_DISASM_DISABLE_DEBUG_INFO: UInt = 0x10u

const val D3D_DISASM_ENABLE_INSTRUCTION_OFFSET: UInt = 0x20u

const val D3D_DISASM_INSTRUCTION_ONLY: UInt = 0x40u

const val D3D_DISASM_PRINT_HEX_LITERALS: UInt = 0x80u

const val D3D_GET_INST_OFFSETS_INCLUDE_NON_EXECUTABLE: UInt = 0x1u

const val D3D_COMPRESS_SHADER_KEEP_ALL_PARTS: UInt = 0x1u

fun D3DReadFileToBlob(pFileName: CPointer<*>?, ppContents: CPointer<*>?): Int = proc(procs, 0, "D3DCOMPILER_47.dll", "D3DReadFileToBlob").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(pFileName), address(ppContents))

fun D3DReadFileToBlob(pFileName: CValuesRef<*>?, ppContents: CValuesRef<*>?): Int = memScoped { D3DReadFileToBlob(pFileName?.getPointer(this), ppContents?.getPointer(this)) }

fun D3DWriteBlobToFile(pBlob: CPointer<*>?, pFileName: CPointer<*>?, bOverwrite: Int): Int = proc(procs, 1, "D3DCOMPILER_47.dll", "D3DWriteBlobToFile").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(pBlob), address(pFileName), bOverwrite)

fun D3DWriteBlobToFile(pBlob: CValuesRef<*>?, pFileName: CValuesRef<*>?, bOverwrite: Int): Int = memScoped { D3DWriteBlobToFile(pBlob?.getPointer(this), pFileName?.getPointer(this), bOverwrite) }

fun D3DCompile(pSrcData: CPointer<*>?, SrcDataSize: ULong, pSourceName: CPointer<*>?, pDefines: CPointer<*>?, pInclude: CPointer<*>?, pEntrypoint: CPointer<*>?, pTarget: CPointer<*>?, Flags1: UInt, Flags2: UInt, ppCode: CPointer<*>?, ppErrorMsgs: CPointer<*>?): Int = proc(procs, 2, "D3DCOMPILER_47.dll", "D3DCompile").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(pSourceName), address(pDefines), address(pInclude), address(pEntrypoint), address(pTarget), Flags1.toInt(), Flags2.toInt(), address(ppCode), address(ppErrorMsgs))

fun D3DCompile(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, pSourceName: CValuesRef<*>?, pDefines: CValuesRef<*>?, pInclude: CValuesRef<*>?, pEntrypoint: CValuesRef<*>?, pTarget: CValuesRef<*>?, Flags1: UInt, Flags2: UInt, ppCode: CValuesRef<*>?, ppErrorMsgs: CValuesRef<*>?): Int = memScoped { D3DCompile(pSrcData?.getPointer(this), SrcDataSize, pSourceName?.getPointer(this), pDefines?.getPointer(this), pInclude?.getPointer(this), pEntrypoint?.getPointer(this), pTarget?.getPointer(this), Flags1, Flags2, ppCode?.getPointer(this), ppErrorMsgs?.getPointer(this)) }

fun D3DCompile2(pSrcData: CPointer<*>?, SrcDataSize: ULong, pSourceName: CPointer<*>?, pDefines: CPointer<*>?, pInclude: CPointer<*>?, pEntrypoint: CPointer<*>?, pTarget: CPointer<*>?, Flags1: UInt, Flags2: UInt, SecondaryDataFlags: UInt, pSecondaryData: CPointer<*>?, SecondaryDataSize: ULong, ppCode: CPointer<*>?, ppErrorMsgs: CPointer<*>?): Int = proc(procs, 3, "D3DCOMPILER_47.dll", "D3DCompile2").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(pSourceName), address(pDefines), address(pInclude), address(pEntrypoint), address(pTarget), Flags1.toInt(), Flags2.toInt(), SecondaryDataFlags.toInt(), address(pSecondaryData), SecondaryDataSize.toLong(), address(ppCode), address(ppErrorMsgs))

fun D3DCompile2(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, pSourceName: CValuesRef<*>?, pDefines: CValuesRef<*>?, pInclude: CValuesRef<*>?, pEntrypoint: CValuesRef<*>?, pTarget: CValuesRef<*>?, Flags1: UInt, Flags2: UInt, SecondaryDataFlags: UInt, pSecondaryData: CValuesRef<*>?, SecondaryDataSize: ULong, ppCode: CValuesRef<*>?, ppErrorMsgs: CValuesRef<*>?): Int = memScoped { D3DCompile2(pSrcData?.getPointer(this), SrcDataSize, pSourceName?.getPointer(this), pDefines?.getPointer(this), pInclude?.getPointer(this), pEntrypoint?.getPointer(this), pTarget?.getPointer(this), Flags1, Flags2, SecondaryDataFlags, pSecondaryData?.getPointer(this), SecondaryDataSize, ppCode?.getPointer(this), ppErrorMsgs?.getPointer(this)) }

fun D3DCompileFromFile(pFileName: CPointer<*>?, pDefines: CPointer<*>?, pInclude: CPointer<*>?, pEntrypoint: CPointer<*>?, pTarget: CPointer<*>?, Flags1: UInt, Flags2: UInt, ppCode: CPointer<*>?, ppErrorMsgs: CPointer<*>?): Int = proc(procs, 4, "D3DCOMPILER_47.dll", "D3DCompileFromFile").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(pFileName), address(pDefines), address(pInclude), address(pEntrypoint), address(pTarget), Flags1.toInt(), Flags2.toInt(), address(ppCode), address(ppErrorMsgs))

fun D3DCompileFromFile(pFileName: CValuesRef<*>?, pDefines: CValuesRef<*>?, pInclude: CValuesRef<*>?, pEntrypoint: CValuesRef<*>?, pTarget: CValuesRef<*>?, Flags1: UInt, Flags2: UInt, ppCode: CValuesRef<*>?, ppErrorMsgs: CValuesRef<*>?): Int = memScoped { D3DCompileFromFile(pFileName?.getPointer(this), pDefines?.getPointer(this), pInclude?.getPointer(this), pEntrypoint?.getPointer(this), pTarget?.getPointer(this), Flags1, Flags2, ppCode?.getPointer(this), ppErrorMsgs?.getPointer(this)) }

fun D3DPreprocess(pSrcData: CPointer<*>?, SrcDataSize: ULong, pSourceName: CPointer<*>?, pDefines: CPointer<*>?, pInclude: CPointer<*>?, ppCodeText: CPointer<*>?, ppErrorMsgs: CPointer<*>?): Int = proc(procs, 5, "D3DCOMPILER_47.dll", "D3DPreprocess").toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(pSourceName), address(pDefines), address(pInclude), address(ppCodeText), address(ppErrorMsgs))

fun D3DPreprocess(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, pSourceName: CValuesRef<*>?, pDefines: CValuesRef<*>?, pInclude: CValuesRef<*>?, ppCodeText: CValuesRef<*>?, ppErrorMsgs: CValuesRef<*>?): Int = memScoped { D3DPreprocess(pSrcData?.getPointer(this), SrcDataSize, pSourceName?.getPointer(this), pDefines?.getPointer(this), pInclude?.getPointer(this), ppCodeText?.getPointer(this), ppErrorMsgs?.getPointer(this)) }

fun D3DGetDebugInfo(pSrcData: CPointer<*>?, SrcDataSize: ULong, ppDebugInfo: CPointer<*>?): Int = proc(procs, 6, "D3DCOMPILER_47.dll", "D3DGetDebugInfo").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(ppDebugInfo))

fun D3DGetDebugInfo(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, ppDebugInfo: CValuesRef<*>?): Int = memScoped { D3DGetDebugInfo(pSrcData?.getPointer(this), SrcDataSize, ppDebugInfo?.getPointer(this)) }

fun D3DReflect(pSrcData: CPointer<*>?, SrcDataSize: ULong, pInterface: CPointer<*>?, ppReflector: CPointer<*>?): Int = proc(procs, 7, "D3DCOMPILER_47.dll", "D3DReflect").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(pInterface), address(ppReflector))

fun D3DReflect(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, pInterface: CValuesRef<*>?, ppReflector: CValuesRef<*>?): Int = memScoped { D3DReflect(pSrcData?.getPointer(this), SrcDataSize, pInterface?.getPointer(this), ppReflector?.getPointer(this)) }

fun D3DReflectLibrary(pSrcData: CPointer<*>?, SrcDataSize: ULong, riid: CPointer<*>?, ppReflector: CPointer<*>?): Int = proc(procs, 8, "D3DCOMPILER_47.dll", "D3DReflectLibrary").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(riid), address(ppReflector))

fun D3DReflectLibrary(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, riid: CValuesRef<*>?, ppReflector: CValuesRef<*>?): Int = memScoped { D3DReflectLibrary(pSrcData?.getPointer(this), SrcDataSize, riid?.getPointer(this), ppReflector?.getPointer(this)) }

fun D3DDisassemble(pSrcData: CPointer<*>?, SrcDataSize: ULong, Flags: UInt, szComments: CPointer<*>?, ppDisassembly: CPointer<*>?): Int = proc(procs, 9, "D3DCOMPILER_47.dll", "D3DDisassemble").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), Flags.toInt(), address(szComments), address(ppDisassembly))

fun D3DDisassemble(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, Flags: UInt, szComments: CValuesRef<*>?, ppDisassembly: CValuesRef<*>?): Int = memScoped { D3DDisassemble(pSrcData?.getPointer(this), SrcDataSize, Flags, szComments?.getPointer(this), ppDisassembly?.getPointer(this)) }

fun D3DDisassembleRegion(pSrcData: CPointer<*>?, SrcDataSize: ULong, Flags: UInt, szComments: CPointer<*>?, StartByteOffset: ULong, NumInsts: ULong, pFinishByteOffset: CPointer<*>?, ppDisassembly: CPointer<*>?): Int = proc(procs, 10, "D3DCOMPILER_47.dll", "D3DDisassembleRegion").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), Flags.toInt(), address(szComments), StartByteOffset.toLong(), NumInsts.toLong(), address(pFinishByteOffset), address(ppDisassembly))

fun D3DDisassembleRegion(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, Flags: UInt, szComments: CValuesRef<*>?, StartByteOffset: ULong, NumInsts: ULong, pFinishByteOffset: CValuesRef<*>?, ppDisassembly: CValuesRef<*>?): Int = memScoped { D3DDisassembleRegion(pSrcData?.getPointer(this), SrcDataSize, Flags, szComments?.getPointer(this), StartByteOffset, NumInsts, pFinishByteOffset?.getPointer(this), ppDisassembly?.getPointer(this)) }

fun D3DCreateLinker(ppLinker: CPointer<*>?): Int = proc(procs, 11, "D3DCOMPILER_47.dll", "D3DCreateLinker").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppLinker))

fun D3DCreateLinker(ppLinker: CValuesRef<*>?): Int = memScoped { D3DCreateLinker(ppLinker?.getPointer(this)) }

fun D3DLoadModule(pSrcData: CPointer<*>?, cbSrcDataSize: ULong, ppModule: CPointer<*>?): Int = proc(procs, 12, "D3DCOMPILER_47.dll", "D3DLoadModule").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSrcData), cbSrcDataSize.toLong(), address(ppModule))

fun D3DLoadModule(pSrcData: CValuesRef<*>?, cbSrcDataSize: ULong, ppModule: CValuesRef<*>?): Int = memScoped { D3DLoadModule(pSrcData?.getPointer(this), cbSrcDataSize, ppModule?.getPointer(this)) }

fun D3DCreateFunctionLinkingGraph(uFlags: UInt, ppFunctionLinkingGraph: CPointer<*>?): Int = proc(procs, 13, "D3DCOMPILER_47.dll", "D3DCreateFunctionLinkingGraph").toCPointer<CFunction<(Int, Long) -> Int>>()!!(uFlags.toInt(), address(ppFunctionLinkingGraph))

fun D3DCreateFunctionLinkingGraph(uFlags: UInt, ppFunctionLinkingGraph: CValuesRef<*>?): Int = memScoped { D3DCreateFunctionLinkingGraph(uFlags, ppFunctionLinkingGraph?.getPointer(this)) }

fun D3DGetTraceInstructionOffsets(pSrcData: CPointer<*>?, SrcDataSize: ULong, Flags: UInt, StartInstIndex: ULong, NumInsts: ULong, pOffsets: CPointer<*>?, pTotalInsts: CPointer<*>?): Int = proc(procs, 14, "D3DCOMPILER_47.dll", "D3DGetTraceInstructionOffsets").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), Flags.toInt(), StartInstIndex.toLong(), NumInsts.toLong(), address(pOffsets), address(pTotalInsts))

fun D3DGetTraceInstructionOffsets(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, Flags: UInt, StartInstIndex: ULong, NumInsts: ULong, pOffsets: CValuesRef<*>?, pTotalInsts: CValuesRef<*>?): Int = memScoped { D3DGetTraceInstructionOffsets(pSrcData?.getPointer(this), SrcDataSize, Flags, StartInstIndex, NumInsts, pOffsets?.getPointer(this), pTotalInsts?.getPointer(this)) }

fun D3DGetInputSignatureBlob(pSrcData: CPointer<*>?, SrcDataSize: ULong, ppSignatureBlob: CPointer<*>?): Int = proc(procs, 15, "D3DCOMPILER_47.dll", "D3DGetInputSignatureBlob").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(ppSignatureBlob))

fun D3DGetInputSignatureBlob(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, ppSignatureBlob: CValuesRef<*>?): Int = memScoped { D3DGetInputSignatureBlob(pSrcData?.getPointer(this), SrcDataSize, ppSignatureBlob?.getPointer(this)) }

fun D3DGetOutputSignatureBlob(pSrcData: CPointer<*>?, SrcDataSize: ULong, ppSignatureBlob: CPointer<*>?): Int = proc(procs, 16, "D3DCOMPILER_47.dll", "D3DGetOutputSignatureBlob").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(ppSignatureBlob))

fun D3DGetOutputSignatureBlob(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, ppSignatureBlob: CValuesRef<*>?): Int = memScoped { D3DGetOutputSignatureBlob(pSrcData?.getPointer(this), SrcDataSize, ppSignatureBlob?.getPointer(this)) }

fun D3DGetInputAndOutputSignatureBlob(pSrcData: CPointer<*>?, SrcDataSize: ULong, ppSignatureBlob: CPointer<*>?): Int = proc(procs, 17, "D3DCOMPILER_47.dll", "D3DGetInputAndOutputSignatureBlob").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), address(ppSignatureBlob))

fun D3DGetInputAndOutputSignatureBlob(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, ppSignatureBlob: CValuesRef<*>?): Int = memScoped { D3DGetInputAndOutputSignatureBlob(pSrcData?.getPointer(this), SrcDataSize, ppSignatureBlob?.getPointer(this)) }

fun D3DStripShader(pShaderBytecode: CPointer<*>?, BytecodeLength: ULong, uStripFlags: UInt, ppStrippedBlob: CPointer<*>?): Int = proc(procs, 18, "D3DCOMPILER_47.dll", "D3DStripShader").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(pShaderBytecode), BytecodeLength.toLong(), uStripFlags.toInt(), address(ppStrippedBlob))

fun D3DStripShader(pShaderBytecode: CValuesRef<*>?, BytecodeLength: ULong, uStripFlags: UInt, ppStrippedBlob: CValuesRef<*>?): Int = memScoped { D3DStripShader(pShaderBytecode?.getPointer(this), BytecodeLength, uStripFlags, ppStrippedBlob?.getPointer(this)) }

fun D3DGetBlobPart(pSrcData: CPointer<*>?, SrcDataSize: ULong, Part: Int, Flags: UInt, ppPart: CPointer<*>?): Int = proc(procs, 19, "D3DCOMPILER_47.dll", "D3DGetBlobPart").toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), Part, Flags.toInt(), address(ppPart))

fun D3DGetBlobPart(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, Part: Int, Flags: UInt, ppPart: CValuesRef<*>?): Int = memScoped { D3DGetBlobPart(pSrcData?.getPointer(this), SrcDataSize, Part, Flags, ppPart?.getPointer(this)) }

fun D3DSetBlobPart(pSrcData: CPointer<*>?, SrcDataSize: ULong, Part: Int, Flags: UInt, pPart: CPointer<*>?, PartSize: ULong, ppNewShader: CPointer<*>?): Int = proc(procs, 20, "D3DCOMPILER_47.dll", "D3DSetBlobPart").toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), Part, Flags.toInt(), address(pPart), PartSize.toLong(), address(ppNewShader))

fun D3DSetBlobPart(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, Part: Int, Flags: UInt, pPart: CValuesRef<*>?, PartSize: ULong, ppNewShader: CValuesRef<*>?): Int = memScoped { D3DSetBlobPart(pSrcData?.getPointer(this), SrcDataSize, Part, Flags, pPart?.getPointer(this), PartSize, ppNewShader?.getPointer(this)) }

fun D3DCreateBlob(Size: ULong, ppBlob: CPointer<*>?): Int = proc(procs, 21, "D3DCOMPILER_47.dll", "D3DCreateBlob").toCPointer<CFunction<(Long, Long) -> Int>>()!!(Size.toLong(), address(ppBlob))

fun D3DCreateBlob(Size: ULong, ppBlob: CValuesRef<*>?): Int = memScoped { D3DCreateBlob(Size, ppBlob?.getPointer(this)) }

fun D3DCompressShaders(uNumShaders: UInt, pShaderData: CPointer<*>?, uFlags: UInt, ppCompressedData: CPointer<*>?): Int = proc(procs, 22, "D3DCOMPILER_47.dll", "D3DCompressShaders").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(uNumShaders.toInt(), address(pShaderData), uFlags.toInt(), address(ppCompressedData))

fun D3DCompressShaders(uNumShaders: UInt, pShaderData: CValuesRef<*>?, uFlags: UInt, ppCompressedData: CValuesRef<*>?): Int = memScoped { D3DCompressShaders(uNumShaders, pShaderData?.getPointer(this), uFlags, ppCompressedData?.getPointer(this)) }

fun D3DDecompressShaders(pSrcData: CPointer<*>?, SrcDataSize: ULong, uNumShaders: UInt, uStartIndex: UInt, pIndices: CPointer<*>?, uFlags: UInt, ppShaders: CPointer<*>?, pTotalShaders: CPointer<*>?): Int = proc(procs, 23, "D3DCOMPILER_47.dll", "D3DDecompressShaders").toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(pSrcData), SrcDataSize.toLong(), uNumShaders.toInt(), uStartIndex.toInt(), address(pIndices), uFlags.toInt(), address(ppShaders), address(pTotalShaders))

fun D3DDecompressShaders(pSrcData: CValuesRef<*>?, SrcDataSize: ULong, uNumShaders: UInt, uStartIndex: UInt, pIndices: CValuesRef<*>?, uFlags: UInt, ppShaders: CValuesRef<*>?, pTotalShaders: CValuesRef<*>?): Int = memScoped { D3DDecompressShaders(pSrcData?.getPointer(this), SrcDataSize, uNumShaders, uStartIndex, pIndices?.getPointer(this), uFlags, ppShaders?.getPointer(this), pTotalShaders?.getPointer(this)) }

fun D3DDisassemble10Effect(pEffect: CPointer<*>?, Flags: UInt, ppDisassembly: CPointer<*>?): Int = proc(procs, 24, "D3DCOMPILER_47.dll", "D3DDisassemble10Effect").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(pEffect), Flags.toInt(), address(ppDisassembly))

fun D3DDisassemble10Effect(pEffect: CValuesRef<*>?, Flags: UInt, ppDisassembly: CValuesRef<*>?): Int = memScoped { D3DDisassemble10Effect(pEffect?.getPointer(this), Flags, ppDisassembly?.getPointer(this)) }

typealias D3DCOMPILER_STRIP_FLAGS = Int

const val D3DCOMPILER_STRIP_REFLECTION_DATA: Int = 1

const val D3DCOMPILER_STRIP_DEBUG_INFO: Int = 2

const val D3DCOMPILER_STRIP_TEST_BLOBS: Int = 4

const val D3DCOMPILER_STRIP_PRIVATE_DATA: Int = 8

const val D3DCOMPILER_STRIP_ROOT_SIGNATURE: Int = 16

typealias D3D_BLOB_PART = Int

const val D3D_BLOB_INPUT_SIGNATURE_BLOB: Int = 0

const val D3D_BLOB_OUTPUT_SIGNATURE_BLOB: Int = 1

const val D3D_BLOB_INPUT_AND_OUTPUT_SIGNATURE_BLOB: Int = 2

const val D3D_BLOB_PATCH_CONSTANT_SIGNATURE_BLOB: Int = 3

const val D3D_BLOB_ALL_SIGNATURE_BLOB: Int = 4

const val D3D_BLOB_DEBUG_INFO: Int = 5

const val D3D_BLOB_LEGACY_SHADER: Int = 6

const val D3D_BLOB_XNA_PREPASS_SHADER: Int = 7

const val D3D_BLOB_XNA_SHADER: Int = 8

const val D3D_BLOB_PDB: Int = 9

const val D3D_BLOB_PRIVATE_DATA: Int = 10

const val D3D_BLOB_ROOT_SIGNATURE: Int = 11

const val D3D_BLOB_DEBUG_NAME: Int = 12

const val D3D_BLOB_TEST_ALTERNATE_SHADER: Int = 32768

const val D3D_BLOB_TEST_COMPILE_DETAILS: Int = 32769

const val D3D_BLOB_TEST_COMPILE_PERF: Int = 32770

const val D3D_BLOB_TEST_COMPILE_REPORT: Int = 32771

class D3D_SHADER_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var pBytecode: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var BytecodeLength: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

