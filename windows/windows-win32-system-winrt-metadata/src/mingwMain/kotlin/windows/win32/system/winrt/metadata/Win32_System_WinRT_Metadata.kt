@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.winrt.metadata

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(11)

class ASSEMBLYMETADATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(56, 8)

    var usMajorVersion: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var usMinorVersion: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var usBuildNumber: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var usRevisionNumber: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
    var szLocale: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbLocale: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var rProcessor: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ulProcessor: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var rOS: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
    var ulOS: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
}

const val INVALID_CONNECTION_ID: UInt = 0x0u

const val INVALID_TASK_ID: UInt = 0x0u

const val MAX_CONNECTION_NAME: UInt = 0x104u

const val MAIN_CLR_MODULE_NAME_W: String = "coreclr"

const val MAIN_CLR_MODULE_NAME_A: String = "coreclr"

const val MSCOREE_SHIM_W: String = "mscoree.dll"

const val MSCOREE_SHIM_A: String = "mscoree.dll"

const val COR_NATIVE_LINK_CUSTOM_VALUE: String = "COMPLUS_NativeLink"

const val COR_NATIVE_LINK_CUSTOM_VALUE_ANSI: String = "COMPLUS_NativeLink"

const val COR_NATIVE_LINK_CUSTOM_VALUE_CC: UInt = 0x12u

const val COR_BASE_SECURITY_ATTRIBUTE_CLASS: String = "System.Security.Permissions.SecurityAttribute"

const val COR_BASE_SECURITY_ATTRIBUTE_CLASS_ANSI: String = "System.Security.Permissions.SecurityAttribute"

const val COR_SUPPRESS_UNMANAGED_CODE_CHECK_ATTRIBUTE: String = "System.Security.SuppressUnmanagedCodeSecurityAttribute"

const val COR_SUPPRESS_UNMANAGED_CODE_CHECK_ATTRIBUTE_ANSI: String = "System.Security.SuppressUnmanagedCodeSecurityAttribute"

const val COR_UNVER_CODE_ATTRIBUTE: String = "System.Security.UnverifiableCodeAttribute"

const val COR_UNVER_CODE_ATTRIBUTE_ANSI: String = "System.Security.UnverifiableCodeAttribute"

const val COR_REQUIRES_SECOBJ_ATTRIBUTE: String = "System.Security.DynamicSecurityMethodAttribute"

const val COR_REQUIRES_SECOBJ_ATTRIBUTE_ANSI: String = "System.Security.DynamicSecurityMethodAttribute"

const val COR_COMPILERSERVICE_DISCARDABLEATTRIBUTE: String = "System.Runtime.CompilerServices.DiscardableAttribute"

const val COR_COMPILERSERVICE_DISCARDABLEATTRIBUTE_ASNI: String = "System.Runtime.CompilerServices.DiscardableAttribute"

const val COR_E_UNAUTHORIZEDACCESS: Int = -2147024891

const val COR_E_ARGUMENT: Int = -2147024809

const val COR_E_INVALIDCAST: Int = -2147467262

const val COR_E_OUTOFMEMORY: Int = -2147024882

const val COR_E_NULLREFERENCE: Int = -2147467261

const val COR_E_AMBIGUOUSMATCH: Int = -2147475171

const val COR_E_TARGETPARAMCOUNT: Int = -2147352562

const val COR_E_DIVIDEBYZERO: Int = -2147352558

const val COR_E_BADIMAGEFORMAT: Int = -2147024885

const val FRAMEWORK_REGISTRY_KEY: String = "Software\\Microsoft\\.NETFramework"

const val FRAMEWORK_REGISTRY_KEY_W: String = "Software\\Microsoft\\.NETFramework"

const val USER_FRAMEWORK_REGISTRY_KEY: String = "Software\\Microsoft\\.NETFramework64"

const val USER_FRAMEWORK_REGISTRY_KEY_W: String = "Software\\Microsoft\\.NETFramework64"

const val COR_CTOR_METHOD_NAME: String = ".ctor"

const val COR_CTOR_METHOD_NAME_W: String = ".ctor"

const val COR_CCTOR_METHOD_NAME: String = ".cctor"

const val COR_CCTOR_METHOD_NAME_W: String = ".cctor"

const val COR_ENUM_FIELD_NAME: String = "value__"

const val COR_ENUM_FIELD_NAME_W: String = "value__"

const val COR_DELETED_NAME_A: String = "_Deleted"

const val COR_DELETED_NAME_W: String = "_Deleted"

const val COR_VTABLEGAP_NAME_A: String = "_VtblGap"

const val COR_VTABLEGAP_NAME_W: String = "_VtblGap"

const val INTEROP_DISPID_TYPE_W: String = "System.Runtime.InteropServices.DispIdAttribute"

const val INTEROP_DISPID_TYPE: String = "System.Runtime.InteropServices.DispIdAttribute"

const val INTEROP_INTERFACETYPE_TYPE_W: String = "System.Runtime.InteropServices.InterfaceTypeAttribute"

const val INTEROP_INTERFACETYPE_TYPE: String = "System.Runtime.InteropServices.InterfaceTypeAttribute"

const val INTEROP_CLASSINTERFACE_TYPE_W: String = "System.Runtime.InteropServices.ClassInterfaceAttribute"

const val INTEROP_CLASSINTERFACE_TYPE: String = "System.Runtime.InteropServices.ClassInterfaceAttribute"

const val INTEROP_COMVISIBLE_TYPE_W: String = "System.Runtime.InteropServices.ComVisibleAttribute"

const val INTEROP_COMVISIBLE_TYPE: String = "System.Runtime.InteropServices.ComVisibleAttribute"

const val INTEROP_COMREGISTERFUNCTION_TYPE_W: String = "System.Runtime.InteropServices.ComRegisterFunctionAttribute"

const val INTEROP_COMREGISTERFUNCTION_TYPE: String = "System.Runtime.InteropServices.ComRegisterFunctionAttribute"

const val INTEROP_COMUNREGISTERFUNCTION_TYPE_W: String = "System.Runtime.InteropServices.ComUnregisterFunctionAttribute"

const val INTEROP_COMUNREGISTERFUNCTION_TYPE: String = "System.Runtime.InteropServices.ComUnregisterFunctionAttribute"

const val INTEROP_IMPORTEDFROMTYPELIB_TYPE_W: String = "System.Runtime.InteropServices.ImportedFromTypeLibAttribute"

const val INTEROP_IMPORTEDFROMTYPELIB_TYPE: String = "System.Runtime.InteropServices.ImportedFromTypeLibAttribute"

const val INTEROP_PRIMARYINTEROPASSEMBLY_TYPE_W: String = "System.Runtime.InteropServices.PrimaryInteropAssemblyAttribute"

const val INTEROP_PRIMARYINTEROPASSEMBLY_TYPE: String = "System.Runtime.InteropServices.PrimaryInteropAssemblyAttribute"

const val INTEROP_IDISPATCHIMPL_TYPE_W: String = "System.Runtime.InteropServices.IDispatchImplAttribute"

const val INTEROP_IDISPATCHIMPL_TYPE: String = "System.Runtime.InteropServices.IDispatchImplAttribute"

const val INTEROP_COMSOURCEINTERFACES_TYPE_W: String = "System.Runtime.InteropServices.ComSourceInterfacesAttribute"

const val INTEROP_COMSOURCEINTERFACES_TYPE: String = "System.Runtime.InteropServices.ComSourceInterfacesAttribute"

const val INTEROP_COMDEFAULTINTERFACE_TYPE_W: String = "System.Runtime.InteropServices.ComDefaultInterfaceAttribute"

const val INTEROP_COMDEFAULTINTERFACE_TYPE: String = "System.Runtime.InteropServices.ComDefaultInterfaceAttribute"

const val INTEROP_COMCONVERSIONLOSS_TYPE_W: String = "System.Runtime.InteropServices.ComConversionLossAttribute"

const val INTEROP_COMCONVERSIONLOSS_TYPE: String = "System.Runtime.InteropServices.ComConversionLossAttribute"

const val INTEROP_BESTFITMAPPING_TYPE_W: String = "System.Runtime.InteropServices.BestFitMappingAttribute"

const val INTEROP_BESTFITMAPPING_TYPE: String = "System.Runtime.InteropServices.BestFitMappingAttribute"

const val INTEROP_TYPELIBTYPE_TYPE_W: String = "System.Runtime.InteropServices.TypeLibTypeAttribute"

const val INTEROP_TYPELIBTYPE_TYPE: String = "System.Runtime.InteropServices.TypeLibTypeAttribute"

const val INTEROP_TYPELIBFUNC_TYPE_W: String = "System.Runtime.InteropServices.TypeLibFuncAttribute"

const val INTEROP_TYPELIBFUNC_TYPE: String = "System.Runtime.InteropServices.TypeLibFuncAttribute"

const val INTEROP_TYPELIBVAR_TYPE_W: String = "System.Runtime.InteropServices.TypeLibVarAttribute"

const val INTEROP_TYPELIBVAR_TYPE: String = "System.Runtime.InteropServices.TypeLibVarAttribute"

const val INTEROP_MARSHALAS_TYPE_W: String = "System.Runtime.InteropServices.MarshalAsAttribute"

const val INTEROP_MARSHALAS_TYPE: String = "System.Runtime.InteropServices.MarshalAsAttribute"

const val INTEROP_COMIMPORT_TYPE_W: String = "System.Runtime.InteropServices.ComImportAttribute"

const val INTEROP_COMIMPORT_TYPE: String = "System.Runtime.InteropServices.ComImportAttribute"

const val INTEROP_GUID_TYPE_W: String = "System.Runtime.InteropServices.GuidAttribute"

const val INTEROP_GUID_TYPE: String = "System.Runtime.InteropServices.GuidAttribute"

const val INTEROP_DEFAULTMEMBER_TYPE_W: String = "System.Reflection.DefaultMemberAttribute"

const val INTEROP_DEFAULTMEMBER_TYPE: String = "System.Reflection.DefaultMemberAttribute"

const val INTEROP_COMEMULATE_TYPE_W: String = "System.Runtime.InteropServices.ComEmulateAttribute"

const val INTEROP_COMEMULATE_TYPE: String = "System.Runtime.InteropServices.ComEmulateAttribute"

const val INTEROP_PRESERVESIG_TYPE_W: String = "System.Runtime.InteropServices.PreserveSigAttribure"

const val INTEROP_PRESERVESIG_TYPE: String = "System.Runtime.InteropServices.PreserveSigAttribure"

const val INTEROP_IN_TYPE_W: String = "System.Runtime.InteropServices.InAttribute"

const val INTEROP_IN_TYPE: String = "System.Runtime.InteropServices.InAttribute"

const val INTEROP_OUT_TYPE_W: String = "System.Runtime.InteropServices.OutAttribute"

const val INTEROP_OUT_TYPE: String = "System.Runtime.InteropServices.OutAttribute"

const val INTEROP_COMALIASNAME_TYPE_W: String = "System.Runtime.InteropServices.ComAliasNameAttribute"

const val INTEROP_COMALIASNAME_TYPE: String = "System.Runtime.InteropServices.ComAliasNameAttribute"

const val INTEROP_PARAMARRAY_TYPE_W: String = "System.ParamArrayAttribute"

const val INTEROP_PARAMARRAY_TYPE: String = "System.ParamArrayAttribute"

const val INTEROP_LCIDCONVERSION_TYPE_W: String = "System.Runtime.InteropServices.LCIDConversionAttribute"

const val INTEROP_LCIDCONVERSION_TYPE: String = "System.Runtime.InteropServices.LCIDConversionAttribute"

const val INTEROP_COMSUBSTITUTABLEINTERFACE_TYPE_W: String = "System.Runtime.InteropServices.ComSubstitutableInterfaceAttribute"

const val INTEROP_COMSUBSTITUTABLEINTERFACE_TYPE: String = "System.Runtime.InteropServices.ComSubstitutableInterfaceAttribute"

const val INTEROP_DECIMALVALUE_TYPE_W: String = "System.Runtime.CompilerServices.DecimalConstantAttribute"

const val INTEROP_DECIMALVALUE_TYPE: String = "System.Runtime.CompilerServices.DecimalConstantAttribute"

const val INTEROP_DATETIMEVALUE_TYPE_W: String = "System.Runtime.CompilerServices.DateTimeConstantAttribute"

const val INTEROP_DATETIMEVALUE_TYPE: String = "System.Runtime.CompilerServices.DateTimeConstantAttribute"

const val INTEROP_IUNKNOWNVALUE_TYPE_W: String = "System.Runtime.CompilerServices.IUnknownConstantAttribute"

const val INTEROP_IUNKNOWNVALUE_TYPE: String = "System.Runtime.CompilerServices.IUnknownConstantAttribute"

const val INTEROP_IDISPATCHVALUE_TYPE_W: String = "System.Runtime.CompilerServices.IDispatchConstantAttribute"

const val INTEROP_IDISPATCHVALUE_TYPE: String = "System.Runtime.CompilerServices.IDispatchConstantAttribute"

const val INTEROP_AUTOPROXY_TYPE_W: String = "System.Runtime.InteropServices.AutomationProxyAttribute"

const val INTEROP_AUTOPROXY_TYPE: String = "System.Runtime.InteropServices.AutomationProxyAttribute"

const val INTEROP_TYPELIBIMPORTCLASS_TYPE_W: String = "System.Runtime.InteropServices.TypeLibImportClassAttribute"

const val INTEROP_TYPELIBIMPORTCLASS_TYPE: String = "System.Runtime.InteropServices.TypeLibImportClassAttribute"

const val INTEROP_TYPELIBVERSION_TYPE_W: String = "System.Runtime.InteropServices.TypeLibVersionAttribute"

const val INTEROP_TYPELIBVERSION_TYPE: String = "System.Runtime.InteropServices.TypeLibVersionAttribute"

const val INTEROP_COMCOMPATIBLEVERSION_TYPE_W: String = "System.Runtime.InteropServices.ComCompatibleVersionAttribute"

const val INTEROP_COMCOMPATIBLEVERSION_TYPE: String = "System.Runtime.InteropServices.ComCompatibleVersionAttribute"

const val INTEROP_COMEVENTINTERFACE_TYPE_W: String = "System.Runtime.InteropServices.ComEventInterfaceAttribute"

const val INTEROP_COMEVENTINTERFACE_TYPE: String = "System.Runtime.InteropServices.ComEventInterfaceAttribute"

const val INTEROP_COCLASS_TYPE_W: String = "System.Runtime.InteropServices.CoClassAttribute"

const val INTEROP_COCLASS_TYPE: String = "System.Runtime.InteropServices.CoClassAttribute"

const val INTEROP_SERIALIZABLE_TYPE_W: String = "System.SerializableAttribute"

const val INTEROP_SERIALIZABLE_TYPE: String = "System.SerializableAttribute"

const val INTEROP_SETWIN32CONTEXTINIDISPATCHATTRIBUTE_TYPE_W: String = "System.Runtime.InteropServices.SetWin32ContextInIDispatchAttribute"

const val INTEROP_SETWIN32CONTEXTINIDISPATCHATTRIBUTE_TYPE: String = "System.Runtime.InteropServices.SetWin32ContextInIDispatchAttribute"

const val FORWARD_INTEROP_STUB_METHOD_TYPE_W: String = "System.Runtime.InteropServices.ManagedToNativeComInteropStubAttribute"

const val FORWARD_INTEROP_STUB_METHOD_TYPE: String = "System.Runtime.InteropServices.ManagedToNativeComInteropStubAttribute"

const val FRIEND_ASSEMBLY_TYPE_W: String = "System.Runtime.CompilerServices.InternalsVisibleToAttribute"

const val FRIEND_ASSEMBLY_TYPE: String = "System.Runtime.CompilerServices.InternalsVisibleToAttribute"

const val FRIEND_ACCESS_ALLOWED_ATTRIBUTE_TYPE_W: String = "System.Runtime.CompilerServices.FriendAccessAllowedAttribute"

const val FRIEND_ACCESS_ALLOWED_ATTRIBUTE_TYPE: String = "System.Runtime.CompilerServices.FriendAccessAllowedAttribute"

const val SUBJECT_ASSEMBLY_TYPE_W: String = "System.Runtime.CompilerServices.IgnoresAccessChecksToAttribute"

const val SUBJECT_ASSEMBLY_TYPE: String = "System.Runtime.CompilerServices.IgnoresAccessChecksToAttribute"

const val DISABLED_PRIVATE_REFLECTION_TYPE_W: String = "System.Runtime.CompilerServices.DisablePrivateReflectionAttribute"

const val DISABLED_PRIVATE_REFLECTION_TYPE: String = "System.Runtime.CompilerServices.DisablePrivateReflectionAttribute"

const val DEFAULTDOMAIN_STA_TYPE_W: String = "System.STAThreadAttribute"

const val DEFAULTDOMAIN_STA_TYPE: String = "System.STAThreadAttribute"

const val DEFAULTDOMAIN_MTA_TYPE_W: String = "System.MTAThreadAttribute"

const val DEFAULTDOMAIN_MTA_TYPE: String = "System.MTAThreadAttribute"

const val DEFAULTDOMAIN_LOADEROPTIMIZATION_TYPE_W: String = "System.LoaderOptimizationAttribute"

const val DEFAULTDOMAIN_LOADEROPTIMIZATION_TYPE: String = "System.LoaderOptimizationAttribute"

const val NONVERSIONABLE_TYPE_W: String = "System.Runtime.Versioning.NonVersionableAttribute"

const val NONVERSIONABLE_TYPE: String = "System.Runtime.Versioning.NonVersionableAttribute"

const val COMPILATIONRELAXATIONS_TYPE_W: String = "System.Runtime.CompilerServices.CompilationRelaxationsAttribute"

const val COMPILATIONRELAXATIONS_TYPE: String = "System.Runtime.CompilerServices.CompilationRelaxationsAttribute"

const val RUNTIMECOMPATIBILITY_TYPE_W: String = "System.Runtime.CompilerServices.RuntimeCompatibilityAttribute"

const val RUNTIMECOMPATIBILITY_TYPE: String = "System.Runtime.CompilerServices.RuntimeCompatibilityAttribute"

const val DEFAULTDEPENDENCY_TYPE_W: String = "System.Runtime.CompilerServices.DefaultDependencyAttribute"

const val DEFAULTDEPENDENCY_TYPE: String = "System.Runtime.CompilerServices.DefaultDependencyAttribute"

const val DEPENDENCY_TYPE_W: String = "System.Runtime.CompilerServices.DependencyAttribute"

const val DEPENDENCY_TYPE: String = "System.Runtime.CompilerServices.DependencyAttribute"

const val TARGET_FRAMEWORK_TYPE_W: String = "System.Runtime.Versioning.TargetFrameworkAttribute"

const val TARGET_FRAMEWORK_TYPE: String = "System.Runtime.Versioning.TargetFrameworkAttribute"

const val ASSEMBLY_METADATA_TYPE_W: String = "System.Reflection.AssemblyMetadataAttribute"

const val ASSEMBLY_METADATA_TYPE: String = "System.Reflection.AssemblyMetadataAttribute"

const val CMOD_CALLCONV_NAMESPACE_OLD: String = "System.Runtime.InteropServices"

const val CMOD_CALLCONV_NAMESPACE: String = "System.Runtime.CompilerServices"

const val CMOD_CALLCONV_NAME_CDECL: String = "CallConvCdecl"

const val CMOD_CALLCONV_NAME_STDCALL: String = "CallConvStdcall"

const val CMOD_CALLCONV_NAME_THISCALL: String = "CallConvThiscall"

const val CMOD_CALLCONV_NAME_FASTCALL: String = "CallConvFastcall"

val LIBID_ComPlusRuntime: CValue<GUID> get() = guidOf(0xbed7f4eau, 0x1a96u, 0x11d2u, 0x8f0800a0c9a6186duL)

val GUID_ExportedFromComPlus: CValue<GUID> get() = guidOf(0x90883f05u, 0x3d28u, 0x11d2u, 0x8f1700a0c9a6186duL)

val GUID_ManagedName: CValue<GUID> get() = guidOf(0xf21f359u, 0xab84u, 0x41e8u, 0x9a7836d110e6d2f9uL)

val GUID_Function2Getter: CValue<GUID> get() = guidOf(0x54fc8f55u, 0x38deu, 0x4703u, 0x9c4e250351302b1cuL)

val CLSID_CorMetaDataDispenserRuntime: CValue<GUID> get() = guidOf(0x1ec2de53u, 0x75ccu, 0x11d2u, 0x977500a0c9b4d50cuL)

val GUID_DispIdOverride: CValue<GUID> get() = guidOf(0xcd2bc5c9u, 0xf452u, 0x4326u, 0xb714f9c539d4da58uL)

val GUID_ForceIEnumerable: CValue<GUID> get() = guidOf(0xb64784ebu, 0xd8d4u, 0x4d9bu, 0x9acd0e30806426f7uL)

val GUID_PropGetCA: CValue<GUID> get() = guidOf(0x2941ff83u, 0x88d8u, 0x4f73u, 0xb6a9bdf8712d000duL)

val GUID_PropPutCA: CValue<GUID> get() = guidOf(0x29533527u, 0x3683u, 0x4364u, 0xabc0db1add822fa2uL)

val CLSID_CLR_v1_MetaData: CValue<GUID> get() = guidOf(0x5023cau, 0x72b1u, 0x11d3u, 0x9fc400c04f79a0a3uL)

val CLSID_CLR_v2_MetaData: CValue<GUID> get() = guidOf(0xefea471au, 0x44fdu, 0x4862u, 0x92920c58d46e1f3auL)

val MetaDataCheckDuplicatesFor: CValue<GUID> get() = guidOf(0x30fe7be8u, 0xd7d9u, 0x11d2u, 0x9f8000c04f79a0a3uL)

val MetaDataRefToDefCheck: CValue<GUID> get() = guidOf(0xde3856f8u, 0xd7d9u, 0x11d2u, 0x9f8000c04f79a0a3uL)

val MetaDataNotificationForTokenMovement: CValue<GUID> get() = guidOf(0xe5d71a4cu, 0xd7dau, 0x11d2u, 0x9f8000c04f79a0a3uL)

val MetaDataSetUpdate: CValue<GUID> get() = guidOf(0x2eee315cu, 0xd7dbu, 0x11d2u, 0x9f8000c04f79a0a3uL)

val MetaDataImportOption: CValue<GUID> get() = guidOf(0x79700f36u, 0x4aacu, 0x11d3u, 0x84c3009027868cb1uL)

val MetaDataThreadSafetyOptions: CValue<GUID> get() = guidOf(0xf7559806u, 0xf266u, 0x42eau, 0x8c630adb45e8b234uL)

val MetaDataErrorIfEmitOutOfOrder: CValue<GUID> get() = guidOf(0x1547872du, 0xdc03u, 0x11d2u, 0x94200000f8083460uL)

val MetaDataGenerateTCEAdapters: CValue<GUID> get() = guidOf(0xdcc9de90u, 0x4151u, 0x11d3u, 0x88d600902754c43auL)

val MetaDataTypeLibImportNamespace: CValue<GUID> get() = guidOf(0xf17ff889u, 0x5a63u, 0x11d3u, 0x9ff200c04ff7431auL)

val MetaDataLinkerOptions: CValue<GUID> get() = guidOf(0x47e099b6u, 0xae7cu, 0x4797u, 0x8317b48aa645b8f9uL)

val MetaDataRuntimeVersion: CValue<GUID> get() = guidOf(0x47e099b7u, 0xae7cu, 0x4797u, 0x8317b48aa645b8f9uL)

val MetaDataMergerOptions: CValue<GUID> get() = guidOf(0x132d3a6eu, 0xb35du, 0x464eu, 0x951a42efb9fb6601uL)

val MetaDataPreserveLocalRefs: CValue<GUID> get() = guidOf(0xa55c0354u, 0xe91bu, 0x468bu, 0x86487cc31035d533uL)

const val DESCR_GROUP_METHODDEF: Int = 0

const val DESCR_GROUP_METHODIMPL: Int = 1

val CLSID_Cor: CValue<GUID> get() = guidOf(0xbee00010u, 0xee77u, 0x11d0u, 0xa01500c04fbbb884uL)

val CLSID_CorMetaDataDispenser: CValue<GUID> get() = guidOf(0xe5cb7a31u, 0x7512u, 0x11d2u, 0x89ce0080c792e5d8uL)

val CLSID_CorMetaDataDispenserReg: CValue<GUID> get() = guidOf(0x435755ffu, 0x7397u, 0x11d2u, 0x977100a0c9b4d50cuL)

val CLSID_CorMetaDataReg: CValue<GUID> get() = guidOf(0x87f3a1f5u, 0x7397u, 0x11d2u, 0x977100a0c9b4d50cuL)

const val SIGN_MASK_ONEBYTE: Int = -64

const val SIGN_MASK_TWOBYTE: Int = -8192

const val SIGN_MASK_FOURBYTE: Int = -268435456

fun MetaDataGetDispenser(rclsid: CPointer<*>?, riid: CPointer<*>?, ppv: CPointer<*>?): Int = proc(procs, 0, "RoMetadata.dll", "MetaDataGetDispenser").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(rclsid), address(riid), address(ppv))

fun MetaDataGetDispenser(rclsid: CValuesRef<*>?, riid: CValuesRef<*>?, ppv: CValuesRef<*>?): Int = memScoped { MetaDataGetDispenser(rclsid?.getPointer(this), riid?.getPointer(this), ppv?.getPointer(this)) }

fun RoGetMetaDataFile(name: CPointer<*>?, metaDataDispenser: CPointer<*>?, metaDataFilePath: CPointer<*>?, metaDataImport: CPointer<*>?, typeDefToken: CPointer<*>?): Int = proc(procs, 1, "api-ms-win-ro-typeresolution-l1-1-0.dll", "RoGetMetaDataFile").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(name), address(metaDataDispenser), address(metaDataFilePath), address(metaDataImport), address(typeDefToken))

fun RoGetMetaDataFile(name: CValuesRef<*>?, metaDataDispenser: CValuesRef<*>?, metaDataFilePath: CValuesRef<*>?, metaDataImport: CValuesRef<*>?, typeDefToken: CValuesRef<*>?): Int = memScoped { RoGetMetaDataFile(name?.getPointer(this), metaDataDispenser?.getPointer(this), metaDataFilePath?.getPointer(this), metaDataImport?.getPointer(this), typeDefToken?.getPointer(this)) }

fun RoParseTypeName(typeName: CPointer<*>?, partsCount: CPointer<*>?, typeNameParts: CPointer<*>?): Int = proc(procs, 2, "api-ms-win-ro-typeresolution-l1-1-0.dll", "RoParseTypeName").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(typeName), address(partsCount), address(typeNameParts))

fun RoParseTypeName(typeName: CValuesRef<*>?, partsCount: CValuesRef<*>?, typeNameParts: CValuesRef<*>?): Int = memScoped { RoParseTypeName(typeName?.getPointer(this), partsCount?.getPointer(this), typeNameParts?.getPointer(this)) }

fun RoResolveNamespace(name: CPointer<*>?, windowsMetaDataDir: CPointer<*>?, packageGraphDirsCount: UInt, packageGraphDirs: CPointer<*>?, metaDataFilePathsCount: CPointer<*>?, metaDataFilePaths: CPointer<*>?, subNamespacesCount: CPointer<*>?, subNamespaces: CPointer<*>?): Int = proc(procs, 3, "api-ms-win-ro-typeresolution-l1-1-0.dll", "RoResolveNamespace").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(name), address(windowsMetaDataDir), packageGraphDirsCount.toInt(), address(packageGraphDirs), address(metaDataFilePathsCount), address(metaDataFilePaths), address(subNamespacesCount), address(subNamespaces))

fun RoResolveNamespace(name: CValuesRef<*>?, windowsMetaDataDir: CValuesRef<*>?, packageGraphDirsCount: UInt, packageGraphDirs: CValuesRef<*>?, metaDataFilePathsCount: CValuesRef<*>?, metaDataFilePaths: CValuesRef<*>?, subNamespacesCount: CValuesRef<*>?, subNamespaces: CValuesRef<*>?): Int = memScoped { RoResolveNamespace(name?.getPointer(this), windowsMetaDataDir?.getPointer(this), packageGraphDirsCount, packageGraphDirs?.getPointer(this), metaDataFilePathsCount?.getPointer(this), metaDataFilePaths?.getPointer(this), subNamespacesCount?.getPointer(this), subNamespaces?.getPointer(this)) }

fun RoIsApiContractPresent(name: CPointer<*>?, majorVersion: UShort, minorVersion: UShort, present: CPointer<*>?): Int = proc(procs, 4, "api-ms-win-ro-typeresolution-l1-1-1.dll", "RoIsApiContractPresent").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(name), majorVersion.toInt(), minorVersion.toInt(), address(present))

fun RoIsApiContractPresent(name: CValuesRef<*>?, majorVersion: UShort, minorVersion: UShort, present: CValuesRef<*>?): Int = memScoped { RoIsApiContractPresent(name?.getPointer(this), majorVersion, minorVersion, present?.getPointer(this)) }

fun RoIsApiContractMajorVersionPresent(name: CPointer<*>?, majorVersion: UShort, present: CPointer<*>?): Int = proc(procs, 5, "api-ms-win-ro-typeresolution-l1-1-1.dll", "RoIsApiContractMajorVersionPresent").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(name), majorVersion.toInt(), address(present))

fun RoIsApiContractMajorVersionPresent(name: CValuesRef<*>?, majorVersion: UShort, present: CValuesRef<*>?): Int = memScoped { RoIsApiContractMajorVersionPresent(name?.getPointer(this), majorVersion, present?.getPointer(this)) }

fun RoCreateNonAgilePropertySet(ppPropertySet: CPointer<*>?): Int = proc(procs, 6, "api-ms-win-ro-typeresolution-l1-1-1.dll", "RoCreateNonAgilePropertySet").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppPropertySet))

fun RoCreateNonAgilePropertySet(ppPropertySet: CValuesRef<*>?): Int = memScoped { RoCreateNonAgilePropertySet(ppPropertySet?.getPointer(this)) }

fun RoCreatePropertySetSerializer(ppPropertySetSerializer: CPointer<*>?): Int = proc(procs, 7, "api-ms-win-ro-typeresolution-l1-1-1.dll", "RoCreatePropertySetSerializer").toCPointer<CFunction<(Long) -> Int>>()!!(address(ppPropertySetSerializer))

fun RoCreatePropertySetSerializer(ppPropertySetSerializer: CValuesRef<*>?): Int = memScoped { RoCreatePropertySetSerializer(ppPropertySetSerializer?.getPointer(this)) }

fun RoGetParameterizedTypeInstanceIID(nameElementCount: UInt, nameElements: CPointer<*>?, metaDataLocator: CPointer<*>?, iid: CPointer<*>?, pExtra: CPointer<*>?): Int = proc(procs, 8, "api-ms-win-core-winrt-roparameterizediid-l1-1-0.dll", "RoGetParameterizedTypeInstanceIID").toCPointer<CFunction<(Int, Long, Long, Long, Long) -> Int>>()!!(nameElementCount.toInt(), address(nameElements), address(metaDataLocator), address(iid), address(pExtra))

fun RoGetParameterizedTypeInstanceIID(nameElementCount: UInt, nameElements: CValuesRef<*>?, metaDataLocator: CValuesRef<*>?, iid: CValuesRef<*>?, pExtra: CValuesRef<*>?): Int = memScoped { RoGetParameterizedTypeInstanceIID(nameElementCount, nameElements?.getPointer(this), metaDataLocator?.getPointer(this), iid?.getPointer(this), pExtra?.getPointer(this)) }

fun RoFreeParameterizedTypeExtra(extra: CPointer<*>?): Unit = proc(procs, 9, "api-ms-win-core-winrt-roparameterizediid-l1-1-0.dll", "RoFreeParameterizedTypeExtra").toCPointer<CFunction<(Long) -> Unit>>()!!(address(extra))

fun RoFreeParameterizedTypeExtra(extra: CValuesRef<*>?): Unit = memScoped { RoFreeParameterizedTypeExtra(extra?.getPointer(this)) }

fun RoParameterizedTypeExtraGetTypeSignature(extra: CPointer<*>?): COpaquePointer? = proc(procs, 10, "api-ms-win-core-winrt-roparameterizediid-l1-1-0.dll", "RoParameterizedTypeExtraGetTypeSignature").toCPointer<CFunction<(Long) -> Long>>()!!(address(extra)).toCPointer<COpaque>()

fun RoParameterizedTypeExtraGetTypeSignature(extra: CValuesRef<*>?): COpaquePointer? = memScoped { RoParameterizedTypeExtraGetTypeSignature(extra?.getPointer(this)) }

typealias COINITICOR = Int

const val COINITCOR_DEFAULT: Int = 0

typealias COINITIEE = Int

const val COINITEE_DEFAULT: Int = 0

const val COINITEE_DLL: Int = 1

const val COINITEE_MAIN: Int = 2

class COR_FIELD_OFFSET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ridOfField: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ulOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class COR_NATIVE_LINK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6, 1)

    var m_linkType: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var m_flags: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
    var m_entryPoint: UInt
        get() = memberAt<UIntVar>(2L).value
        set(value) {
            memberAt<UIntVar>(2L).value = value
        }
}

class COR_SECATTR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var tkCtor: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pCustomAttribute: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var cbCustomAttribute: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

typealias COUNINITIEE = Int

const val COUNINITEE_DEFAULT: Int = 0

const val COUNINITEE_DLL: Int = 1

class CVStruct(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 2)

    var Major: Short
        get() = memberAt<ShortVar>(0L).value
        set(value) {
            memberAt<ShortVar>(0L).value = value
        }
    var Minor: Short
        get() = memberAt<ShortVar>(2L).value
        set(value) {
            memberAt<ShortVar>(2L).value = value
        }
    var Sub: Short
        get() = memberAt<ShortVar>(4L).value
        set(value) {
            memberAt<ShortVar>(4L).value = value
        }
    var Build: Short
        get() = memberAt<ShortVar>(6L).value
        set(value) {
            memberAt<ShortVar>(6L).value = value
        }
}

typealias CeeSectionAttr = Long

const val sdNone: Long = 0L

const val sdReadOnly: Long = 1073741888L

const val sdReadWrite: Long = 3221225536L

const val sdExecute: Long = 1610612768L

class CeeSectionRelocExtra(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 2)

    var highAdj: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
}

typealias CeeSectionRelocType = Int

const val srRelocAbsolute: Int = 0

const val srRelocHighLow: Int = 3

const val srRelocHighAdj: Int = 4

const val srRelocMapToken: Int = 5

const val srRelocRelative: Int = 6

const val srRelocFilePos: Int = 7

const val srRelocCodeRelative: Int = 8

const val srRelocIA64Imm64: Int = 9

const val srRelocDir64: Int = 10

const val srRelocIA64PcRel25: Int = 11

const val srRelocIA64PcRel64: Int = 12

const val srRelocAbsoluteTagged: Int = 13

const val srRelocSentinel: Int = 14

const val srNoBaseReloc: Int = 16384

const val srRelocPtr: Int = 32768

const val srRelocAbsolutePtr: Int = 32768

const val srRelocHighLowPtr: Int = 32771

const val srRelocRelativePtr: Int = 32774

const val srRelocIA64Imm64Ptr: Int = 32777

const val srRelocDir64Ptr: Int = 32778

typealias CompilationRelaxationsEnum = Int

const val CompilationRelaxations_NoStringInterning: Int = 8

typealias CorArgType = Int

const val IMAGE_CEE_CS_END: Int = 0

const val IMAGE_CEE_CS_VOID: Int = 1

const val IMAGE_CEE_CS_I4: Int = 2

const val IMAGE_CEE_CS_I8: Int = 3

const val IMAGE_CEE_CS_R4: Int = 4

const val IMAGE_CEE_CS_R8: Int = 5

const val IMAGE_CEE_CS_PTR: Int = 6

const val IMAGE_CEE_CS_OBJECT: Int = 7

const val IMAGE_CEE_CS_STRUCT4: Int = 8

const val IMAGE_CEE_CS_STRUCT32: Int = 9

const val IMAGE_CEE_CS_BYVALUE: Int = 10

typealias CorAssemblyFlags = Int

const val afPublicKey: Int = 1

const val afPA_None: Int = 0

const val afPA_MSIL: Int = 16

const val afPA_x86: Int = 32

const val afPA_IA64: Int = 48

const val afPA_AMD64: Int = 64

const val afPA_ARM: Int = 80

const val afPA_NoPlatform: Int = 112

const val afPA_Specified: Int = 128

const val afPA_Mask: Int = 112

const val afPA_FullMask: Int = 240

const val afPA_Shift: Int = 4

const val afEnableJITcompileTracking: Int = 32768

const val afDisableJITcompileOptimizer: Int = 16384

const val afRetargetable: Int = 256

const val afContentType_Default: Int = 0

const val afContentType_WindowsRuntime: Int = 512

const val afContentType_Mask: Int = 3584

typealias CorAttributeTargets = Int

const val catAssembly: Int = 1

const val catModule: Int = 2

const val catClass: Int = 4

const val catStruct: Int = 8

const val catEnum: Int = 16

const val catConstructor: Int = 32

const val catMethod: Int = 64

const val catProperty: Int = 128

const val catField: Int = 256

const val catEvent: Int = 512

const val catInterface: Int = 1024

const val catParameter: Int = 2048

const val catDelegate: Int = 4096

const val catGenericParameter: Int = 16384

const val catAll: Int = 24575

const val catClassMembers: Int = 6140

typealias CorCallingConvention = Int

const val IMAGE_CEE_CS_CALLCONV_DEFAULT: Int = 0

const val IMAGE_CEE_CS_CALLCONV_VARARG: Int = 5

const val IMAGE_CEE_CS_CALLCONV_FIELD: Int = 6

const val IMAGE_CEE_CS_CALLCONV_LOCAL_SIG: Int = 7

const val IMAGE_CEE_CS_CALLCONV_PROPERTY: Int = 8

const val IMAGE_CEE_CS_CALLCONV_UNMGD: Int = 9

const val IMAGE_CEE_CS_CALLCONV_GENERICINST: Int = 10

const val IMAGE_CEE_CS_CALLCONV_NATIVEVARARG: Int = 11

const val IMAGE_CEE_CS_CALLCONV_MAX: Int = 12

const val IMAGE_CEE_CS_CALLCONV_MASK: Int = 15

const val IMAGE_CEE_CS_CALLCONV_HASTHIS: Int = 32

const val IMAGE_CEE_CS_CALLCONV_EXPLICITTHIS: Int = 64

const val IMAGE_CEE_CS_CALLCONV_GENERIC: Int = 16

typealias CorCheckDuplicatesFor = Int

const val MDDupAll: Int = -1

const val MDDupENC: Int = -1

const val MDNoDupChecks: Int = 0

const val MDDupTypeDef: Int = 1

const val MDDupInterfaceImpl: Int = 2

const val MDDupMethodDef: Int = 4

const val MDDupTypeRef: Int = 8

const val MDDupMemberRef: Int = 16

const val MDDupCustomAttribute: Int = 32

const val MDDupParamDef: Int = 64

const val MDDupPermission: Int = 128

const val MDDupProperty: Int = 256

const val MDDupEvent: Int = 512

const val MDDupFieldDef: Int = 1024

const val MDDupSignature: Int = 2048

const val MDDupModuleRef: Int = 4096

const val MDDupTypeSpec: Int = 8192

const val MDDupImplMap: Int = 16384

const val MDDupAssemblyRef: Int = 32768

const val MDDupFile: Int = 65536

const val MDDupExportedType: Int = 131072

const val MDDupManifestResource: Int = 262144

const val MDDupGenericParam: Int = 524288

const val MDDupMethodSpec: Int = 1048576

const val MDDupGenericParamConstraint: Int = 2097152

const val MDDupAssembly: Int = 268435456

const val MDDupDefault: Int = 1058840

typealias CorDeclSecurity = Int

const val dclActionMask: Int = 31

const val dclActionNil: Int = 0

const val dclRequest: Int = 1

const val dclDemand: Int = 2

const val dclAssert: Int = 3

const val dclDeny: Int = 4

const val dclPermitOnly: Int = 5

const val dclLinktimeCheck: Int = 6

const val dclInheritanceCheck: Int = 7

const val dclRequestMinimum: Int = 8

const val dclRequestOptional: Int = 9

const val dclRequestRefuse: Int = 10

const val dclPrejitGrant: Int = 11

const val dclPrejitDenied: Int = 12

const val dclNonCasDemand: Int = 13

const val dclNonCasLinkDemand: Int = 14

const val dclNonCasInheritance: Int = 15

const val dclMaximumValue: Int = 15

typealias CorElementType = UByte

const val ELEMENT_TYPE_END: UByte = 0u

const val ELEMENT_TYPE_VOID: UByte = 1u

const val ELEMENT_TYPE_BOOLEAN: UByte = 2u

const val ELEMENT_TYPE_CHAR: UByte = 3u

const val ELEMENT_TYPE_I1: UByte = 4u

const val ELEMENT_TYPE_U1: UByte = 5u

const val ELEMENT_TYPE_I2: UByte = 6u

const val ELEMENT_TYPE_U2: UByte = 7u

const val ELEMENT_TYPE_I4: UByte = 8u

const val ELEMENT_TYPE_U4: UByte = 9u

const val ELEMENT_TYPE_I8: UByte = 10u

const val ELEMENT_TYPE_U8: UByte = 11u

const val ELEMENT_TYPE_R4: UByte = 12u

const val ELEMENT_TYPE_R8: UByte = 13u

const val ELEMENT_TYPE_STRING: UByte = 14u

const val ELEMENT_TYPE_PTR: UByte = 15u

const val ELEMENT_TYPE_BYREF: UByte = 16u

const val ELEMENT_TYPE_VALUETYPE: UByte = 17u

const val ELEMENT_TYPE_CLASS: UByte = 18u

const val ELEMENT_TYPE_VAR: UByte = 19u

const val ELEMENT_TYPE_ARRAY: UByte = 20u

const val ELEMENT_TYPE_GENERICINST: UByte = 21u

const val ELEMENT_TYPE_TYPEDBYREF: UByte = 22u

const val ELEMENT_TYPE_I: UByte = 24u

const val ELEMENT_TYPE_U: UByte = 25u

const val ELEMENT_TYPE_FNPTR: UByte = 27u

const val ELEMENT_TYPE_OBJECT: UByte = 28u

const val ELEMENT_TYPE_SZARRAY: UByte = 29u

const val ELEMENT_TYPE_MVAR: UByte = 30u

const val ELEMENT_TYPE_CMOD_REQD: UByte = 31u

const val ELEMENT_TYPE_CMOD_OPT: UByte = 32u

const val ELEMENT_TYPE_INTERNAL: UByte = 33u

const val ELEMENT_TYPE_MAX: UByte = 34u

const val ELEMENT_TYPE_MODIFIER: UByte = 64u

const val ELEMENT_TYPE_SENTINEL: UByte = 65u

const val ELEMENT_TYPE_PINNED: UByte = 69u

typealias CorErrorIfEmitOutOfOrder = Int

const val MDErrorOutOfOrderDefault: Int = 0

const val MDErrorOutOfOrderNone: Int = 0

const val MDErrorOutOfOrderAll: Int = -1

const val MDMethodOutOfOrder: Int = 1

const val MDFieldOutOfOrder: Int = 2

const val MDParamOutOfOrder: Int = 4

const val MDPropertyOutOfOrder: Int = 8

const val MDEventOutOfOrder: Int = 16

typealias CorEventAttr = Int

const val evSpecialName: Int = 512

const val evReservedMask: Int = 1024

const val evRTSpecialName: Int = 1024

typealias CorExceptionFlag = Int

const val COR_ILEXCEPTION_CLAUSE_NONE: Int = 0

const val COR_ILEXCEPTION_CLAUSE_OFFSETLEN: Int = 0

const val COR_ILEXCEPTION_CLAUSE_DEPRECATED: Int = 0

const val COR_ILEXCEPTION_CLAUSE_FILTER: Int = 1

const val COR_ILEXCEPTION_CLAUSE_FINALLY: Int = 2

const val COR_ILEXCEPTION_CLAUSE_FAULT: Int = 4

const val COR_ILEXCEPTION_CLAUSE_DUPLICATED: Int = 8

typealias CorFieldAttr = Int

const val fdFieldAccessMask: Int = 7

const val fdPrivateScope: Int = 0

const val fdPrivate: Int = 1

const val fdFamANDAssem: Int = 2

const val fdAssembly: Int = 3

const val fdFamily: Int = 4

const val fdFamORAssem: Int = 5

const val fdPublic: Int = 6

const val fdStatic: Int = 16

const val fdInitOnly: Int = 32

const val fdLiteral: Int = 64

const val fdNotSerialized: Int = 128

const val fdSpecialName: Int = 512

const val fdPinvokeImpl: Int = 8192

const val fdReservedMask: Int = 38144

const val fdRTSpecialName: Int = 1024

const val fdHasFieldMarshal: Int = 4096

const val fdHasDefault: Int = 32768

const val fdHasFieldRVA: Int = 256

typealias CorFileFlags = Int

const val ffContainsMetaData: Int = 0

const val ffContainsNoMetaData: Int = 1

typealias CorFileMapping = Int

const val fmFlat: Int = 0

const val fmExecutableImage: Int = 1

typealias CorGenericParamAttr = Int

const val gpVarianceMask: Int = 3

const val gpNonVariant: Int = 0

const val gpCovariant: Int = 1

const val gpContravariant: Int = 2

const val gpSpecialConstraintMask: Int = 28

const val gpNoSpecialConstraint: Int = 0

const val gpReferenceTypeConstraint: Int = 4

const val gpNotNullableValueTypeConstraint: Int = 8

const val gpDefaultConstructorConstraint: Int = 16

typealias CorILMethodFlags = Int

const val CorILMethod_InitLocals: Int = 16

const val CorILMethod_MoreSects: Int = 8

const val CorILMethod_CompressedIL: Int = 64

const val CorILMethod_FormatShift: Int = 3

const val CorILMethod_FormatMask: Int = 7

const val CorILMethod_TinyFormat: Int = 2

const val CorILMethod_SmallFormat: Int = 0

const val CorILMethod_FatFormat: Int = 3

const val CorILMethod_TinyFormat1: Int = 6

typealias CorILMethodSect = Int

const val CorILMethod_Sect_Reserved: Int = 0

const val CorILMethod_Sect_EHTable: Int = 1

const val CorILMethod_Sect_OptILTable: Int = 2

const val CorILMethod_Sect_KindMask: Int = 63

const val CorILMethod_Sect_FatFormat: Int = 64

const val CorILMethod_Sect_MoreSects: Int = 128

typealias CorImportOptions = Int

const val MDImportOptionDefault: Int = 0

const val MDImportOptionAll: Int = -1

const val MDImportOptionAllTypeDefs: Int = 1

const val MDImportOptionAllMethodDefs: Int = 2

const val MDImportOptionAllFieldDefs: Int = 4

const val MDImportOptionAllProperties: Int = 8

const val MDImportOptionAllEvents: Int = 16

const val MDImportOptionAllCustomAttributes: Int = 32

const val MDImportOptionAllExportedTypes: Int = 64

typealias CorLinkerOptions = Int

const val MDAssembly: Int = 0

const val MDNetModule: Int = 1

typealias CorLocalRefPreservation = Int

const val MDPreserveLocalRefsNone: Int = 0

const val MDPreserveLocalTypeRef: Int = 1

const val MDPreserveLocalMemberRef: Int = 2

typealias CorManifestResourceFlags = Int

const val mrVisibilityMask: Int = 7

const val mrPublic: Int = 1

const val mrPrivate: Int = 2

typealias CorMethodAttr = Int

const val mdMemberAccessMask: Int = 7

const val mdPrivateScope: Int = 0

const val mdPrivate: Int = 1

const val mdFamANDAssem: Int = 2

const val mdAssem: Int = 3

const val mdFamily: Int = 4

const val mdFamORAssem: Int = 5

const val mdPublic: Int = 6

const val mdStatic: Int = 16

const val mdFinal: Int = 32

const val mdVirtual: Int = 64

const val mdHideBySig: Int = 128

const val mdVtableLayoutMask: Int = 256

const val mdReuseSlot: Int = 0

const val mdNewSlot: Int = 256

const val mdCheckAccessOnOverride: Int = 512

const val mdAbstract: Int = 1024

const val mdSpecialName: Int = 2048

const val mdPinvokeImpl: Int = 8192

const val mdUnmanagedExport: Int = 8

const val mdReservedMask: Int = 53248

const val mdRTSpecialName: Int = 4096

const val mdHasSecurity: Int = 16384

const val mdRequireSecObject: Int = 32768

typealias CorMethodImpl = Int

const val miCodeTypeMask: Int = 3

const val miIL: Int = 0

const val miNative: Int = 1

const val miOPTIL: Int = 2

const val miRuntime: Int = 3

const val miManagedMask: Int = 4

const val miUnmanaged: Int = 4

const val miManaged: Int = 0

const val miForwardRef: Int = 16

const val miPreserveSig: Int = 128

const val miInternalCall: Int = 4096

const val miSynchronized: Int = 32

const val miNoInlining: Int = 8

const val miAggressiveInlining: Int = 256

const val miNoOptimization: Int = 64

const val miSecurityMitigations: Int = 1024

const val miUserMask: Int = 5628

const val miMaxMethodImplVal: Int = 65535

typealias CorMethodSemanticsAttr = Int

const val msSetter: Int = 1

const val msGetter: Int = 2

const val msOther: Int = 4

const val msAddOn: Int = 8

const val msRemoveOn: Int = 16

const val msFire: Int = 32

typealias CorNativeLinkFlags = Int

const val nlfNone: Int = 0

const val nlfLastError: Int = 1

const val nlfNoMangle: Int = 2

const val nlfMaxValue: Int = 3

typealias CorNativeLinkType = Int

const val nltNone: Int = 1

const val nltAnsi: Int = 2

const val nltUnicode: Int = 3

const val nltAuto: Int = 4

const val nltOle: Int = 5

const val nltMaxValue: Int = 7

typealias CorNativeType = Int

const val NATIVE_TYPE_END: Int = 0

const val NATIVE_TYPE_VOID: Int = 1

const val NATIVE_TYPE_BOOLEAN: Int = 2

const val NATIVE_TYPE_I1: Int = 3

const val NATIVE_TYPE_U1: Int = 4

const val NATIVE_TYPE_I2: Int = 5

const val NATIVE_TYPE_U2: Int = 6

const val NATIVE_TYPE_I4: Int = 7

const val NATIVE_TYPE_U4: Int = 8

const val NATIVE_TYPE_I8: Int = 9

const val NATIVE_TYPE_U8: Int = 10

const val NATIVE_TYPE_R4: Int = 11

const val NATIVE_TYPE_R8: Int = 12

const val NATIVE_TYPE_SYSCHAR: Int = 13

const val NATIVE_TYPE_VARIANT: Int = 14

const val NATIVE_TYPE_CURRENCY: Int = 15

const val NATIVE_TYPE_PTR: Int = 16

const val NATIVE_TYPE_DECIMAL: Int = 17

const val NATIVE_TYPE_DATE: Int = 18

const val NATIVE_TYPE_BSTR: Int = 19

const val NATIVE_TYPE_LPSTR: Int = 20

const val NATIVE_TYPE_LPWSTR: Int = 21

const val NATIVE_TYPE_LPTSTR: Int = 22

const val NATIVE_TYPE_FIXEDSYSSTRING: Int = 23

const val NATIVE_TYPE_OBJECTREF: Int = 24

const val NATIVE_TYPE_IUNKNOWN: Int = 25

const val NATIVE_TYPE_IDISPATCH: Int = 26

const val NATIVE_TYPE_STRUCT: Int = 27

const val NATIVE_TYPE_INTF: Int = 28

const val NATIVE_TYPE_SAFEARRAY: Int = 29

const val NATIVE_TYPE_FIXEDARRAY: Int = 30

const val NATIVE_TYPE_INT: Int = 31

const val NATIVE_TYPE_UINT: Int = 32

const val NATIVE_TYPE_NESTEDSTRUCT: Int = 33

const val NATIVE_TYPE_BYVALSTR: Int = 34

const val NATIVE_TYPE_ANSIBSTR: Int = 35

const val NATIVE_TYPE_TBSTR: Int = 36

const val NATIVE_TYPE_VARIANTBOOL: Int = 37

const val NATIVE_TYPE_FUNC: Int = 38

const val NATIVE_TYPE_ASANY: Int = 40

const val NATIVE_TYPE_ARRAY: Int = 42

const val NATIVE_TYPE_LPSTRUCT: Int = 43

const val NATIVE_TYPE_CUSTOMMARSHALER: Int = 44

const val NATIVE_TYPE_ERROR: Int = 45

const val NATIVE_TYPE_IINSPECTABLE: Int = 46

const val NATIVE_TYPE_HSTRING: Int = 47

const val NATIVE_TYPE_LPUTF8STR: Int = 48

const val NATIVE_TYPE_MAX: Int = 80

typealias CorNotificationForTokenMovement = Int

const val MDNotifyDefault: Int = 15

const val MDNotifyAll: Int = -1

const val MDNotifyNone: Int = 0

const val MDNotifyMethodDef: Int = 1

const val MDNotifyMemberRef: Int = 2

const val MDNotifyFieldDef: Int = 4

const val MDNotifyTypeRef: Int = 8

const val MDNotifyTypeDef: Int = 16

const val MDNotifyParamDef: Int = 32

const val MDNotifyInterfaceImpl: Int = 64

const val MDNotifyProperty: Int = 128

const val MDNotifyEvent: Int = 256

const val MDNotifySignature: Int = 512

const val MDNotifyTypeSpec: Int = 1024

const val MDNotifyCustomAttribute: Int = 2048

const val MDNotifySecurityValue: Int = 4096

const val MDNotifyPermission: Int = 8192

const val MDNotifyModuleRef: Int = 16384

const val MDNotifyNameSpace: Int = 32768

const val MDNotifyAssemblyRef: Int = 16777216

const val MDNotifyFile: Int = 33554432

const val MDNotifyExportedType: Int = 67108864

const val MDNotifyResource: Int = 134217728

typealias CorOpenFlags = Int

const val ofRead: Int = 0

const val ofWrite: Int = 1

const val ofReadWriteMask: Int = 1

const val ofCopyMemory: Int = 2

const val ofReadOnly: Int = 16

const val ofTakeOwnership: Int = 32

const val ofNoTypeLib: Int = 128

const val ofNoTransform: Int = 4096

const val ofCheckIntegrity: Int = 2048

const val ofReserved1: Int = 256

const val ofReserved2: Int = 512

const val ofReserved3: Int = 1024

const val ofReserved: Int = -6336

typealias CorPEKind = Int

const val peNot: Int = 0

const val peILonly: Int = 1

const val pe32BitRequired: Int = 2

const val pe32Plus: Int = 4

const val pe32Unmanaged: Int = 8

const val pe32BitPreferred: Int = 16

typealias CorParamAttr = Int

const val pdIn: Int = 1

const val pdOut: Int = 2

const val pdOptional: Int = 16

const val pdReservedMask: Int = 61440

const val pdHasDefault: Int = 4096

const val pdHasFieldMarshal: Int = 8192

const val pdUnused: Int = 53216

typealias CorPinvokeMap = Int

const val pmNoMangle: Int = 1

const val pmCharSetMask: Int = 6

const val pmCharSetNotSpec: Int = 0

const val pmCharSetAnsi: Int = 2

const val pmCharSetUnicode: Int = 4

const val pmCharSetAuto: Int = 6

const val pmBestFitUseAssem: Int = 0

const val pmBestFitEnabled: Int = 16

const val pmBestFitDisabled: Int = 32

const val pmBestFitMask: Int = 48

const val pmThrowOnUnmappableCharUseAssem: Int = 0

const val pmThrowOnUnmappableCharEnabled: Int = 4096

const val pmThrowOnUnmappableCharDisabled: Int = 8192

const val pmThrowOnUnmappableCharMask: Int = 12288

const val pmSupportsLastError: Int = 64

const val pmCallConvMask: Int = 1792

const val pmCallConvWinapi: Int = 256

const val pmCallConvCdecl: Int = 512

const val pmCallConvStdcall: Int = 768

const val pmCallConvThiscall: Int = 1024

const val pmCallConvFastcall: Int = 1280

const val pmMaxValue: Int = 65535

typealias CorPropertyAttr = Int

const val prSpecialName: Int = 512

const val prReservedMask: Int = 62464

const val prRTSpecialName: Int = 1024

const val prHasDefault: Int = 4096

const val prUnused: Int = 59903

typealias CorRefToDefCheck = Int

const val MDRefToDefDefault: Int = 3

const val MDRefToDefAll: Int = -1

const val MDRefToDefNone: Int = 0

const val MDTypeRefToDef: Int = 1

const val MDMemberRefToDef: Int = 2

typealias CorRegFlags = Int

const val regNoCopy: Int = 1

const val regConfig: Int = 2

const val regHasRefs: Int = 4

typealias CorSaveSize = Int

const val cssAccurate: Int = 0

const val cssQuick: Int = 1

const val cssDiscardTransientCAs: Int = 2

typealias CorSerializationType = Int

const val SERIALIZATION_TYPE_UNDEFINED: Int = 0

const val SERIALIZATION_TYPE_BOOLEAN: Int = 2

const val SERIALIZATION_TYPE_CHAR: Int = 3

const val SERIALIZATION_TYPE_I1: Int = 4

const val SERIALIZATION_TYPE_U1: Int = 5

const val SERIALIZATION_TYPE_I2: Int = 6

const val SERIALIZATION_TYPE_U2: Int = 7

const val SERIALIZATION_TYPE_I4: Int = 8

const val SERIALIZATION_TYPE_U4: Int = 9

const val SERIALIZATION_TYPE_I8: Int = 10

const val SERIALIZATION_TYPE_U8: Int = 11

const val SERIALIZATION_TYPE_R4: Int = 12

const val SERIALIZATION_TYPE_R8: Int = 13

const val SERIALIZATION_TYPE_STRING: Int = 14

const val SERIALIZATION_TYPE_SZARRAY: Int = 29

const val SERIALIZATION_TYPE_TYPE: Int = 80

const val SERIALIZATION_TYPE_TAGGED_OBJECT: Int = 81

const val SERIALIZATION_TYPE_FIELD: Int = 83

const val SERIALIZATION_TYPE_PROPERTY: Int = 84

const val SERIALIZATION_TYPE_ENUM: Int = 85

typealias CorSetENC = Int

const val MDSetENCOn: Int = 1

const val MDSetENCOff: Int = 2

const val MDUpdateENC: Int = 1

const val MDUpdateFull: Int = 2

const val MDUpdateExtension: Int = 3

const val MDUpdateIncremental: Int = 4

const val MDUpdateDelta: Int = 5

const val MDUpdateMask: Int = 7

typealias CorThreadSafetyOptions = Int

const val MDThreadSafetyDefault: Int = 0

const val MDThreadSafetyOff: Int = 0

const val MDThreadSafetyOn: Int = 1

typealias CorTokenType = Int

const val mdtModule: Int = 0

const val mdtTypeRef: Int = 16777216

const val mdtTypeDef: Int = 33554432

const val mdtFieldDef: Int = 67108864

const val mdtMethodDef: Int = 100663296

const val mdtParamDef: Int = 134217728

const val mdtInterfaceImpl: Int = 150994944

const val mdtMemberRef: Int = 167772160

const val mdtCustomAttribute: Int = 201326592

const val mdtPermission: Int = 234881024

const val mdtSignature: Int = 285212672

const val mdtEvent: Int = 335544320

const val mdtProperty: Int = 385875968

const val mdtMethodImpl: Int = 419430400

const val mdtModuleRef: Int = 436207616

const val mdtTypeSpec: Int = 452984832

const val mdtAssembly: Int = 536870912

const val mdtAssemblyRef: Int = 587202560

const val mdtFile: Int = 637534208

const val mdtExportedType: Int = 654311424

const val mdtManifestResource: Int = 671088640

const val mdtGenericParam: Int = 704643072

const val mdtMethodSpec: Int = 721420288

const val mdtGenericParamConstraint: Int = 738197504

const val mdtString: Int = 1879048192

const val mdtName: Int = 1895825408

const val mdtBaseType: Int = 1912602624

typealias CorTypeAttr = Int

const val tdVisibilityMask: Int = 7

const val tdNotPublic: Int = 0

const val tdPublic: Int = 1

const val tdNestedPublic: Int = 2

const val tdNestedPrivate: Int = 3

const val tdNestedFamily: Int = 4

const val tdNestedAssembly: Int = 5

const val tdNestedFamANDAssem: Int = 6

const val tdNestedFamORAssem: Int = 7

const val tdLayoutMask: Int = 24

const val tdAutoLayout: Int = 0

const val tdSequentialLayout: Int = 8

const val tdExplicitLayout: Int = 16

const val tdClassSemanticsMask: Int = 32

const val tdClass: Int = 0

const val tdInterface: Int = 32

const val tdAbstract: Int = 128

const val tdSealed: Int = 256

const val tdSpecialName: Int = 1024

const val tdImport: Int = 4096

const val tdSerializable: Int = 8192

const val tdWindowsRuntime: Int = 16384

const val tdStringFormatMask: Int = 196608

const val tdAnsiClass: Int = 0

const val tdUnicodeClass: Int = 65536

const val tdAutoClass: Int = 131072

const val tdCustomFormatClass: Int = 196608

const val tdCustomFormatMask: Int = 12582912

const val tdBeforeFieldInit: Int = 1048576

const val tdForwarder: Int = 2097152

const val tdReservedMask: Int = 264192

const val tdRTSpecialName: Int = 2048

const val tdHasSecurity: Int = 262144

typealias CorUnmanagedCallingConvention = Int

const val IMAGE_CEE_UNMANAGED_CALLCONV_C: Int = 1

const val IMAGE_CEE_UNMANAGED_CALLCONV_STDCALL: Int = 2

const val IMAGE_CEE_UNMANAGED_CALLCONV_THISCALL: Int = 3

const val IMAGE_CEE_UNMANAGED_CALLCONV_FASTCALL: Int = 4

const val IMAGE_CEE_CS_CALLCONV_C: Int = 1

const val IMAGE_CEE_CS_CALLCONV_STDCALL: Int = 2

const val IMAGE_CEE_CS_CALLCONV_THISCALL: Int = 3

const val IMAGE_CEE_CS_CALLCONV_FASTCALL: Int = 4

typealias CorValidatorModuleType = Int

const val ValidatorModuleTypeInvalid: Int = 0

const val ValidatorModuleTypeMin: Int = 1

const val ValidatorModuleTypePE: Int = 1

const val ValidatorModuleTypeObj: Int = 2

const val ValidatorModuleTypeEnc: Int = 3

const val ValidatorModuleTypeIncr: Int = 4

const val ValidatorModuleTypeMax: Int = 4

private fun abiICeeGen_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICeeGen_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICeeGen_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiICeeGen_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiICeeGen_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICeeGen_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiICeeGen_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICeeGen_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICeeGen_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3)

private fun abiICeeGen_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiICeeGen_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiICeeGen_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiICeeGen_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiICeeGen_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiICeeGen_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class ICeeGen(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun EmitString(lpString: CPointer<*>?, RVA: CPointer<*>?): Int = checkHresult(abiICeeGen_3(ptr, lpString, RVA))
    fun EmitString(lpString: CValuesRef<*>?, RVA: CValuesRef<*>?): Int = memScoped { EmitString(lpString?.getPointer(this), RVA?.getPointer(this)) }
    fun GetString(RVA: UInt, lpString: CPointer<*>?): Int = checkHresult(abiICeeGen_4(ptr, RVA, lpString))
    fun GetString(RVA: UInt, lpString: CValuesRef<*>?): Int = memScoped { GetString(RVA, lpString?.getPointer(this)) }
    fun AllocateMethodBuffer(cchBuffer: UInt, lpBuffer: CPointer<*>?, RVA: CPointer<*>?): Int = checkHresult(abiICeeGen_5(ptr, cchBuffer, lpBuffer, RVA))
    fun AllocateMethodBuffer(cchBuffer: UInt, lpBuffer: CValuesRef<*>?, RVA: CValuesRef<*>?): Int = memScoped { AllocateMethodBuffer(cchBuffer, lpBuffer?.getPointer(this), RVA?.getPointer(this)) }
    fun GetMethodBuffer(RVA: UInt, lpBuffer: CPointer<*>?): Int = checkHresult(abiICeeGen_6(ptr, RVA, lpBuffer))
    fun GetMethodBuffer(RVA: UInt, lpBuffer: CValuesRef<*>?): Int = memScoped { GetMethodBuffer(RVA, lpBuffer?.getPointer(this)) }
    fun GetIMapTokenIface(pIMapToken: CPointer<*>?): Int = checkHresult(abiICeeGen_7(ptr, pIMapToken))
    fun GetIMapTokenIface(pIMapToken: CValuesRef<*>?): Int = memScoped { GetIMapTokenIface(pIMapToken?.getPointer(this)) }
    fun GenerateCeeFile(): Int = checkHresult(abiICeeGen_8(ptr))
    fun GetIlSection(section: CPointer<*>?): Int = checkHresult(abiICeeGen_9(ptr, section))
    fun GetIlSection(section: CValuesRef<*>?): Int = memScoped { GetIlSection(section?.getPointer(this)) }
    fun GetStringSection(section: CPointer<*>?): Int = checkHresult(abiICeeGen_10(ptr, section))
    fun GetStringSection(section: CValuesRef<*>?): Int = memScoped { GetStringSection(section?.getPointer(this)) }
    fun AddSectionReloc(section: CPointer<*>?, offset: UInt, relativeTo: CPointer<*>?, relocType: Int): Int = checkHresult(abiICeeGen_11(ptr, section, offset, relativeTo, relocType))
    fun AddSectionReloc(section: CValuesRef<*>?, offset: UInt, relativeTo: CValuesRef<*>?, relocType: Int): Int = memScoped { AddSectionReloc(section?.getPointer(this), offset, relativeTo?.getPointer(this), relocType) }
    fun GetSectionCreate(name: CPointer<*>?, flags: UInt, section: CPointer<*>?): Int = checkHresult(abiICeeGen_12(ptr, name, flags, section))
    fun GetSectionCreate(name: CValuesRef<*>?, flags: UInt, section: CValuesRef<*>?): Int = memScoped { GetSectionCreate(name?.getPointer(this), flags, section?.getPointer(this)) }
    fun GetSectionDataLen(section: CPointer<*>?, dataLen: CPointer<*>?): Int = checkHresult(abiICeeGen_13(ptr, section, dataLen))
    fun GetSectionDataLen(section: CValuesRef<*>?, dataLen: CValuesRef<*>?): Int = memScoped { GetSectionDataLen(section?.getPointer(this), dataLen?.getPointer(this)) }
    fun GetSectionBlock(section: CPointer<*>?, len: UInt, align: UInt, ppBytes: CPointer<*>?): Int = checkHresult(abiICeeGen_14(ptr, section, len, align, ppBytes))
    fun GetSectionBlock(section: CValuesRef<*>?, len: UInt, align: UInt, ppBytes: CValuesRef<*>?): Int = memScoped { GetSectionBlock(section?.getPointer(this), len, align, ppBytes?.getPointer(this)) }
    fun TruncateSection(section: CPointer<*>?, len: UInt): Int = checkHresult(abiICeeGen_15(ptr, section, len))
    fun TruncateSection(section: CValuesRef<*>?, len: UInt): Int = memScoped { TruncateSection(section?.getPointer(this), len) }
    fun GenerateCeeMemoryImage(ppImage: CPointer<*>?): Int = checkHresult(abiICeeGen_16(ptr, ppImage))
    fun GenerateCeeMemoryImage(ppImage: CValuesRef<*>?): Int = memScoped { GenerateCeeMemoryImage(ppImage?.getPointer(this)) }
    fun ComputePointer(section: CPointer<*>?, RVA: UInt, lpBuffer: CPointer<*>?): Int = checkHresult(abiICeeGen_17(ptr, section, RVA, lpBuffer))
    fun ComputePointer(section: CValuesRef<*>?, RVA: UInt, lpBuffer: CValuesRef<*>?): Int = memScoped { ComputePointer(section?.getPointer(this), RVA, lpBuffer?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ed1bdffu, 0x8e36u, 0x11d2u, 0x9c5600a0c9b7cc45uL)
    }
}

interface ICeeGenImpl {
    fun EmitString(lpString: COpaquePointer?, RVA: COpaquePointer?): Int
    fun GetString(RVA: UInt, lpString: COpaquePointer?): Int
    fun AllocateMethodBuffer(cchBuffer: UInt, lpBuffer: COpaquePointer?, RVA: COpaquePointer?): Int
    fun GetMethodBuffer(RVA: UInt, lpBuffer: COpaquePointer?): Int
    fun GetIMapTokenIface(pIMapToken: COpaquePointer?): Int
    fun GenerateCeeFile(): Int
    fun GetIlSection(section: COpaquePointer?): Int
    fun GetStringSection(section: COpaquePointer?): Int
    fun AddSectionReloc(section: COpaquePointer?, offset: UInt, relativeTo: COpaquePointer?, relocType: Int): Int
    fun GetSectionCreate(name: COpaquePointer?, flags: UInt, section: COpaquePointer?): Int
    fun GetSectionDataLen(section: COpaquePointer?, dataLen: COpaquePointer?): Int
    fun GetSectionBlock(section: COpaquePointer?, len: UInt, align: UInt, ppBytes: COpaquePointer?): Int
    fun TruncateSection(section: COpaquePointer?, len: UInt): Int
    fun GenerateCeeMemoryImage(ppImage: COpaquePointer?): Int
    fun ComputePointer(section: COpaquePointer?, RVA: UInt, lpBuffer: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ed1bdffu, 0x8e36u, 0x11d2u, 0x9c5600a0c9b7cc45uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7ed1bdffu, 0x8e36u, 0x11d2u, 0x9c5600a0c9b7cc45uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).EmitString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).GetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).AllocateMethodBuffer(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).GetMethodBuffer(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).GetIMapTokenIface(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).GenerateCeeFile() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).GetIlSection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).GetStringSection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ICeeGenImpl).AddSectionReloc(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).GetSectionCreate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).GetSectionDataLen(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).GetSectionBlock(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as ICeeGenImpl).TruncateSection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).GenerateCeeMemoryImage(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ICeeGenImpl).ComputePointer(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIHostFilter_3(self: COpaquePointer?, a0: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IHostFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun MarkToken(tk: UInt): Int = checkHresult(abiIHostFilter_3(ptr, tk))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0e80dd3u, 0x12d4u, 0x11d3u, 0xb39d00c04ff81795uL)
    }
}

interface IHostFilterImpl {
    fun MarkToken(tk: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0e80dd3u, 0x12d4u, 0x11d3u, 0xb39d00c04ff81795uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd0e80dd3u, 0x12d4u, 0x11d3u, 0xb39d00c04ff81795uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IHostFilterImpl).MarkToken(a0) } },
            ))
        }
    }
}

class IMAGE_COR_ILMETHOD(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    val Tiny: IMAGE_COR_ILMETHOD_TINY get() = memberAt(0L)
    val Fat: IMAGE_COR_ILMETHOD_FAT get() = memberAt(0L)
}

class IMAGE_COR_ILMETHOD_FAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CodeSize: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var LocalVarSigTok: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

class IMAGE_COR_ILMETHOD_SECT_EH(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val Small: IMAGE_COR_ILMETHOD_SECT_EH_SMALL get() = memberAt(0L)
    val Fat: IMAGE_COR_ILMETHOD_SECT_EH_FAT get() = memberAt(0L)
}

class IMAGE_COR_ILMETHOD_SECT_EH_CLAUSE_FAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var ClassToken: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var FilterOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var Flags: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var TryOffset: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var TryLength: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
    var HandlerOffset: UInt
        get() = memberAt<UIntVar>(12L).value
        set(value) {
            memberAt<UIntVar>(12L).value = value
        }
    var HandlerLength: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(20L)
}

class IMAGE_COR_ILMETHOD_SECT_EH_CLAUSE_SMALL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        var ClassToken: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        var FilterOffset: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var _bitfield1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var _bitfield2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(8L)
}

class IMAGE_COR_ILMETHOD_SECT_EH_FAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(28, 4)

    val SectFat: IMAGE_COR_ILMETHOD_SECT_FAT get() = memberAt(0L)
    val Clauses: CPointer<IMAGE_COR_ILMETHOD_SECT_EH_CLAUSE_FAT> get() = arrayMemberAt(4L)
}

class IMAGE_COR_ILMETHOD_SECT_EH_SMALL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 4)

    val SectSmall: IMAGE_COR_ILMETHOD_SECT_SMALL get() = memberAt(0L)
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    val Clauses: CPointer<IMAGE_COR_ILMETHOD_SECT_EH_CLAUSE_SMALL> get() = arrayMemberAt(4L)
}

class IMAGE_COR_ILMETHOD_SECT_FAT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var _bitfield: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class IMAGE_COR_ILMETHOD_SECT_SMALL(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(2, 1)

    var Kind: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
    var DataSize: UByte
        get() = memberAt<UByteVar>(1L).value
        set(value) {
            memberAt<UByteVar>(1L).value = value
        }
}

class IMAGE_COR_ILMETHOD_TINY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(1, 1)

    var Flags_CodeSize: UByte
        get() = memberAt<UByteVar>(0L).value
        set(value) {
            memberAt<UByteVar>(0L).value = value
        }
}

class IMAGE_COR_VTABLEFIXUP(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var RVA: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Count: UShort
        get() = memberAt<UShortVar>(4L).value
        set(value) {
            memberAt<UShortVar>(4L).value = value
        }
    var Type: UShort
        get() = memberAt<UShortVar>(6L).value
        set(value) {
            memberAt<UShortVar>(6L).value = value
        }
}

private fun abiIMapToken_3(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

open class IMapToken(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Map(tkImp: UInt, tkEmit: UInt): Int = checkHresult(abiIMapToken_3(ptr, tkImp, tkEmit))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a3ea8bu, 0x225u, 0x11d1u, 0xbf7200c04fc31e12uL)
    }
}

interface IMapTokenImpl {
    fun Map(tkImp: UInt, tkEmit: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x6a3ea8bu, 0x225u, 0x11d1u, 0xbf7200c04fc31e12uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x6a3ea8bu, 0x225u, 0x11d1u, 0xbf7200c04fc31e12uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMapTokenImpl).Map(a0, a1) } },
            ))
        }
    }
}

private fun abiIMetaDataAssemblyEmit_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIMetaDataAssemblyEmit_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: UInt, a7: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), address(a4), a5.toInt(), a6.toInt(), address(a7))

private fun abiIMetaDataAssemblyEmit_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), a3.toInt(), address(a4))

private fun abiIMetaDataAssemblyEmit_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

private fun abiIMetaDataAssemblyEmit_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: UInt, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), a3.toInt(), address(a4))

private fun abiIMetaDataAssemblyEmit_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), address(a4), address(a5), a6.toInt())

private fun abiIMetaDataAssemblyEmit_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: UInt): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4), address(a5), a6.toInt(), a7.toInt())

private fun abiIMetaDataAssemblyEmit_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt())

private fun abiIMetaDataAssemblyEmit_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIMetaDataAssemblyEmit_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt())

open class IMetaDataAssemblyEmit(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DefineAssembly(pbPublicKey: CPointer<*>?, cbPublicKey: UInt, ulHashAlgId: UInt, szName: CPointer<*>?, pMetaData: CPointer<*>?, dwAssemblyFlags: UInt, pma: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyEmit_3(ptr, pbPublicKey, cbPublicKey, ulHashAlgId, szName, pMetaData, dwAssemblyFlags, pma))
    fun DefineAssembly(pbPublicKey: CValuesRef<*>?, cbPublicKey: UInt, ulHashAlgId: UInt, szName: CValuesRef<*>?, pMetaData: CValuesRef<*>?, dwAssemblyFlags: UInt, pma: CValuesRef<*>?): Int = memScoped { DefineAssembly(pbPublicKey?.getPointer(this), cbPublicKey, ulHashAlgId, szName?.getPointer(this), pMetaData?.getPointer(this), dwAssemblyFlags, pma?.getPointer(this)) }
    fun DefineAssemblyRef(pbPublicKeyOrToken: CPointer<*>?, cbPublicKeyOrToken: UInt, szName: CPointer<*>?, pMetaData: CPointer<*>?, pbHashValue: CPointer<*>?, cbHashValue: UInt, dwAssemblyRefFlags: UInt, pmdar: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyEmit_4(ptr, pbPublicKeyOrToken, cbPublicKeyOrToken, szName, pMetaData, pbHashValue, cbHashValue, dwAssemblyRefFlags, pmdar))
    fun DefineAssemblyRef(pbPublicKeyOrToken: CValuesRef<*>?, cbPublicKeyOrToken: UInt, szName: CValuesRef<*>?, pMetaData: CValuesRef<*>?, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, dwAssemblyRefFlags: UInt, pmdar: CValuesRef<*>?): Int = memScoped { DefineAssemblyRef(pbPublicKeyOrToken?.getPointer(this), cbPublicKeyOrToken, szName?.getPointer(this), pMetaData?.getPointer(this), pbHashValue?.getPointer(this), cbHashValue, dwAssemblyRefFlags, pmdar?.getPointer(this)) }
    fun DefineFile(szName: CPointer<*>?, pbHashValue: CPointer<*>?, cbHashValue: UInt, dwFileFlags: UInt, pmdf: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyEmit_5(ptr, szName, pbHashValue, cbHashValue, dwFileFlags, pmdf))
    fun DefineFile(szName: CValuesRef<*>?, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, dwFileFlags: UInt, pmdf: CValuesRef<*>?): Int = memScoped { DefineFile(szName?.getPointer(this), pbHashValue?.getPointer(this), cbHashValue, dwFileFlags, pmdf?.getPointer(this)) }
    fun DefineExportedType(szName: CPointer<*>?, tkImplementation: UInt, tkTypeDef: UInt, dwExportedTypeFlags: UInt, pmdct: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyEmit_6(ptr, szName, tkImplementation, tkTypeDef, dwExportedTypeFlags, pmdct))
    fun DefineExportedType(szName: CValuesRef<*>?, tkImplementation: UInt, tkTypeDef: UInt, dwExportedTypeFlags: UInt, pmdct: CValuesRef<*>?): Int = memScoped { DefineExportedType(szName?.getPointer(this), tkImplementation, tkTypeDef, dwExportedTypeFlags, pmdct?.getPointer(this)) }
    fun DefineManifestResource(szName: CPointer<*>?, tkImplementation: UInt, dwOffset: UInt, dwResourceFlags: UInt, pmdmr: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyEmit_7(ptr, szName, tkImplementation, dwOffset, dwResourceFlags, pmdmr))
    fun DefineManifestResource(szName: CValuesRef<*>?, tkImplementation: UInt, dwOffset: UInt, dwResourceFlags: UInt, pmdmr: CValuesRef<*>?): Int = memScoped { DefineManifestResource(szName?.getPointer(this), tkImplementation, dwOffset, dwResourceFlags, pmdmr?.getPointer(this)) }
    fun SetAssemblyProps(pma: UInt, pbPublicKey: CPointer<*>?, cbPublicKey: UInt, ulHashAlgId: UInt, szName: CPointer<*>?, pMetaData: CPointer<*>?, dwAssemblyFlags: UInt): Int = checkHresult(abiIMetaDataAssemblyEmit_8(ptr, pma, pbPublicKey, cbPublicKey, ulHashAlgId, szName, pMetaData, dwAssemblyFlags))
    fun SetAssemblyProps(pma: UInt, pbPublicKey: CValuesRef<*>?, cbPublicKey: UInt, ulHashAlgId: UInt, szName: CValuesRef<*>?, pMetaData: CValuesRef<*>?, dwAssemblyFlags: UInt): Int = memScoped { SetAssemblyProps(pma, pbPublicKey?.getPointer(this), cbPublicKey, ulHashAlgId, szName?.getPointer(this), pMetaData?.getPointer(this), dwAssemblyFlags) }
    fun SetAssemblyRefProps(ar: UInt, pbPublicKeyOrToken: CPointer<*>?, cbPublicKeyOrToken: UInt, szName: CPointer<*>?, pMetaData: CPointer<*>?, pbHashValue: CPointer<*>?, cbHashValue: UInt, dwAssemblyRefFlags: UInt): Int = checkHresult(abiIMetaDataAssemblyEmit_9(ptr, ar, pbPublicKeyOrToken, cbPublicKeyOrToken, szName, pMetaData, pbHashValue, cbHashValue, dwAssemblyRefFlags))
    fun SetAssemblyRefProps(ar: UInt, pbPublicKeyOrToken: CValuesRef<*>?, cbPublicKeyOrToken: UInt, szName: CValuesRef<*>?, pMetaData: CValuesRef<*>?, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, dwAssemblyRefFlags: UInt): Int = memScoped { SetAssemblyRefProps(ar, pbPublicKeyOrToken?.getPointer(this), cbPublicKeyOrToken, szName?.getPointer(this), pMetaData?.getPointer(this), pbHashValue?.getPointer(this), cbHashValue, dwAssemblyRefFlags) }
    fun SetFileProps(file: UInt, pbHashValue: CPointer<*>?, cbHashValue: UInt, dwFileFlags: UInt): Int = checkHresult(abiIMetaDataAssemblyEmit_10(ptr, file, pbHashValue, cbHashValue, dwFileFlags))
    fun SetFileProps(file: UInt, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, dwFileFlags: UInt): Int = memScoped { SetFileProps(file, pbHashValue?.getPointer(this), cbHashValue, dwFileFlags) }
    fun SetExportedTypeProps(ct: UInt, tkImplementation: UInt, tkTypeDef: UInt, dwExportedTypeFlags: UInt): Int = checkHresult(abiIMetaDataAssemblyEmit_11(ptr, ct, tkImplementation, tkTypeDef, dwExportedTypeFlags))
    fun SetManifestResourceProps(mr: UInt, tkImplementation: UInt, dwOffset: UInt, dwResourceFlags: UInt): Int = checkHresult(abiIMetaDataAssemblyEmit_12(ptr, mr, tkImplementation, dwOffset, dwResourceFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x211ef15bu, 0x5317u, 0x4438u, 0xb196dec87b887693uL)
    }
}

interface IMetaDataAssemblyEmitImpl {
    fun DefineAssembly(pbPublicKey: COpaquePointer?, cbPublicKey: UInt, ulHashAlgId: UInt, szName: COpaquePointer?, pMetaData: COpaquePointer?, dwAssemblyFlags: UInt, pma: COpaquePointer?): Int
    fun DefineAssemblyRef(pbPublicKeyOrToken: COpaquePointer?, cbPublicKeyOrToken: UInt, szName: COpaquePointer?, pMetaData: COpaquePointer?, pbHashValue: COpaquePointer?, cbHashValue: UInt, dwAssemblyRefFlags: UInt, pmdar: COpaquePointer?): Int
    fun DefineFile(szName: COpaquePointer?, pbHashValue: COpaquePointer?, cbHashValue: UInt, dwFileFlags: UInt, pmdf: COpaquePointer?): Int
    fun DefineExportedType(szName: COpaquePointer?, tkImplementation: UInt, tkTypeDef: UInt, dwExportedTypeFlags: UInt, pmdct: COpaquePointer?): Int
    fun DefineManifestResource(szName: COpaquePointer?, tkImplementation: UInt, dwOffset: UInt, dwResourceFlags: UInt, pmdmr: COpaquePointer?): Int
    fun SetAssemblyProps(pma: UInt, pbPublicKey: COpaquePointer?, cbPublicKey: UInt, ulHashAlgId: UInt, szName: COpaquePointer?, pMetaData: COpaquePointer?, dwAssemblyFlags: UInt): Int
    fun SetAssemblyRefProps(ar: UInt, pbPublicKeyOrToken: COpaquePointer?, cbPublicKeyOrToken: UInt, szName: COpaquePointer?, pMetaData: COpaquePointer?, pbHashValue: COpaquePointer?, cbHashValue: UInt, dwAssemblyRefFlags: UInt): Int
    fun SetFileProps(file: UInt, pbHashValue: COpaquePointer?, cbHashValue: UInt, dwFileFlags: UInt): Int
    fun SetExportedTypeProps(ct: UInt, tkImplementation: UInt, tkTypeDef: UInt, dwExportedTypeFlags: UInt): Int
    fun SetManifestResourceProps(mr: UInt, tkImplementation: UInt, dwOffset: UInt, dwResourceFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x211ef15bu, 0x5317u, 0x4438u, 0xb196dec87b887693uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x211ef15bu, 0x5317u, 0x4438u, 0xb196dec87b887693uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyEmitImpl).DefineAssembly(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyEmitImpl).DefineAssemblyRef(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyEmitImpl).DefineFile(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyEmitImpl).DefineExportedType(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyEmitImpl).DefineManifestResource(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt -> implemented(self) { (it as IMetaDataAssemblyEmitImpl).SetAssemblyProps(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: UInt -> implemented(self) { (it as IMetaDataAssemblyEmitImpl).SetAssemblyRefProps(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt -> implemented(self) { (it as IMetaDataAssemblyEmitImpl).SetFileProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IMetaDataAssemblyEmitImpl).SetExportedTypeProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IMetaDataAssemblyEmitImpl).SetManifestResourceProps(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMetaDataAssemblyImport_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6), address(a7), address(a8))

private fun abiIMetaDataAssemblyImport_4(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6), address(a7), address(a8), address(a9))

private fun abiIMetaDataAssemblyImport_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIMetaDataAssemblyImport_6(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIMetaDataAssemblyImport_7(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4), address(a5), address(a6))

private fun abiIMetaDataAssemblyImport_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataAssemblyImport_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataAssemblyImport_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataAssemblyImport_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataAssemblyImport_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMetaDataAssemblyImport_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMetaDataAssemblyImport_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMetaDataAssemblyImport_15(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 15).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIMetaDataAssemblyImport_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), a4.toInt(), address(a5))

open class IMetaDataAssemblyImport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetAssemblyProps(mda: UInt, ppbPublicKey: CPointer<*>?, pcbPublicKey: CPointer<*>?, pulHashAlgId: CPointer<*>?, szName: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?, pMetaData: CPointer<*>?, pdwAssemblyFlags: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_3(ptr, mda, ppbPublicKey, pcbPublicKey, pulHashAlgId, szName, cchName, pchName, pMetaData, pdwAssemblyFlags))
    fun GetAssemblyProps(mda: UInt, ppbPublicKey: CValuesRef<*>?, pcbPublicKey: CValuesRef<*>?, pulHashAlgId: CValuesRef<*>?, szName: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?, pMetaData: CValuesRef<*>?, pdwAssemblyFlags: CValuesRef<*>?): Int = memScoped { GetAssemblyProps(mda, ppbPublicKey?.getPointer(this), pcbPublicKey?.getPointer(this), pulHashAlgId?.getPointer(this), szName?.getPointer(this), cchName, pchName?.getPointer(this), pMetaData?.getPointer(this), pdwAssemblyFlags?.getPointer(this)) }
    fun GetAssemblyRefProps(mdar: UInt, ppbPublicKeyOrToken: CPointer<*>?, pcbPublicKeyOrToken: CPointer<*>?, szName: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?, pMetaData: CPointer<*>?, ppbHashValue: CPointer<*>?, pcbHashValue: CPointer<*>?, pdwAssemblyRefFlags: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_4(ptr, mdar, ppbPublicKeyOrToken, pcbPublicKeyOrToken, szName, cchName, pchName, pMetaData, ppbHashValue, pcbHashValue, pdwAssemblyRefFlags))
    fun GetAssemblyRefProps(mdar: UInt, ppbPublicKeyOrToken: CValuesRef<*>?, pcbPublicKeyOrToken: CValuesRef<*>?, szName: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?, pMetaData: CValuesRef<*>?, ppbHashValue: CValuesRef<*>?, pcbHashValue: CValuesRef<*>?, pdwAssemblyRefFlags: CValuesRef<*>?): Int = memScoped { GetAssemblyRefProps(mdar, ppbPublicKeyOrToken?.getPointer(this), pcbPublicKeyOrToken?.getPointer(this), szName?.getPointer(this), cchName, pchName?.getPointer(this), pMetaData?.getPointer(this), ppbHashValue?.getPointer(this), pcbHashValue?.getPointer(this), pdwAssemblyRefFlags?.getPointer(this)) }
    fun GetFileProps(mdf: UInt, szName: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?, ppbHashValue: CPointer<*>?, pcbHashValue: CPointer<*>?, pdwFileFlags: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_5(ptr, mdf, szName, cchName, pchName, ppbHashValue, pcbHashValue, pdwFileFlags))
    fun GetFileProps(mdf: UInt, szName: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?, ppbHashValue: CValuesRef<*>?, pcbHashValue: CValuesRef<*>?, pdwFileFlags: CValuesRef<*>?): Int = memScoped { GetFileProps(mdf, szName?.getPointer(this), cchName, pchName?.getPointer(this), ppbHashValue?.getPointer(this), pcbHashValue?.getPointer(this), pdwFileFlags?.getPointer(this)) }
    fun GetExportedTypeProps(mdct: UInt, szName: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?, ptkImplementation: CPointer<*>?, ptkTypeDef: CPointer<*>?, pdwExportedTypeFlags: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_6(ptr, mdct, szName, cchName, pchName, ptkImplementation, ptkTypeDef, pdwExportedTypeFlags))
    fun GetExportedTypeProps(mdct: UInt, szName: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?, ptkImplementation: CValuesRef<*>?, ptkTypeDef: CValuesRef<*>?, pdwExportedTypeFlags: CValuesRef<*>?): Int = memScoped { GetExportedTypeProps(mdct, szName?.getPointer(this), cchName, pchName?.getPointer(this), ptkImplementation?.getPointer(this), ptkTypeDef?.getPointer(this), pdwExportedTypeFlags?.getPointer(this)) }
    fun GetManifestResourceProps(mdmr: UInt, szName: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?, ptkImplementation: CPointer<*>?, pdwOffset: CPointer<*>?, pdwResourceFlags: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_7(ptr, mdmr, szName, cchName, pchName, ptkImplementation, pdwOffset, pdwResourceFlags))
    fun GetManifestResourceProps(mdmr: UInt, szName: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?, ptkImplementation: CValuesRef<*>?, pdwOffset: CValuesRef<*>?, pdwResourceFlags: CValuesRef<*>?): Int = memScoped { GetManifestResourceProps(mdmr, szName?.getPointer(this), cchName, pchName?.getPointer(this), ptkImplementation?.getPointer(this), pdwOffset?.getPointer(this), pdwResourceFlags?.getPointer(this)) }
    fun EnumAssemblyRefs(phEnum: CPointer<*>?, rAssemblyRefs: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_8(ptr, phEnum, rAssemblyRefs, cMax, pcTokens))
    fun EnumAssemblyRefs(phEnum: CValuesRef<*>?, rAssemblyRefs: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumAssemblyRefs(phEnum?.getPointer(this), rAssemblyRefs?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumFiles(phEnum: CPointer<*>?, rFiles: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_9(ptr, phEnum, rFiles, cMax, pcTokens))
    fun EnumFiles(phEnum: CValuesRef<*>?, rFiles: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumFiles(phEnum?.getPointer(this), rFiles?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumExportedTypes(phEnum: CPointer<*>?, rExportedTypes: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_10(ptr, phEnum, rExportedTypes, cMax, pcTokens))
    fun EnumExportedTypes(phEnum: CValuesRef<*>?, rExportedTypes: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumExportedTypes(phEnum?.getPointer(this), rExportedTypes?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumManifestResources(phEnum: CPointer<*>?, rManifestResources: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_11(ptr, phEnum, rManifestResources, cMax, pcTokens))
    fun EnumManifestResources(phEnum: CValuesRef<*>?, rManifestResources: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumManifestResources(phEnum?.getPointer(this), rManifestResources?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun GetAssemblyFromScope(ptkAssembly: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_12(ptr, ptkAssembly))
    fun GetAssemblyFromScope(ptkAssembly: CValuesRef<*>?): Int = memScoped { GetAssemblyFromScope(ptkAssembly?.getPointer(this)) }
    fun FindExportedTypeByName(szName: CPointer<*>?, mdtExportedType: UInt, ptkExportedType: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_13(ptr, szName, mdtExportedType, ptkExportedType))
    fun FindExportedTypeByName(szName: CValuesRef<*>?, mdtExportedType: UInt, ptkExportedType: CValuesRef<*>?): Int = memScoped { FindExportedTypeByName(szName?.getPointer(this), mdtExportedType, ptkExportedType?.getPointer(this)) }
    fun FindManifestResourceByName(szName: CPointer<*>?, ptkManifestResource: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_14(ptr, szName, ptkManifestResource))
    fun FindManifestResourceByName(szName: CValuesRef<*>?, ptkManifestResource: CValuesRef<*>?): Int = memScoped { FindManifestResourceByName(szName?.getPointer(this), ptkManifestResource?.getPointer(this)) }
    fun CloseEnum(hEnum: CPointer<*>?): Unit = abiIMetaDataAssemblyImport_15(ptr, hEnum)
    fun CloseEnum(hEnum: CValuesRef<*>?): Unit = memScoped { CloseEnum(hEnum?.getPointer(this)) }
    fun FindAssembliesByName(szAppBase: CPointer<*>?, szPrivateBin: CPointer<*>?, szAssemblyName: CPointer<*>?, ppIUnk: CPointer<*>?, cMax: UInt, pcAssemblies: CPointer<*>?): Int = checkHresult(abiIMetaDataAssemblyImport_16(ptr, szAppBase, szPrivateBin, szAssemblyName, ppIUnk, cMax, pcAssemblies))
    fun FindAssembliesByName(szAppBase: CValuesRef<*>?, szPrivateBin: CValuesRef<*>?, szAssemblyName: CValuesRef<*>?, ppIUnk: CValuesRef<*>?, cMax: UInt, pcAssemblies: CValuesRef<*>?): Int = memScoped { FindAssembliesByName(szAppBase?.getPointer(this), szPrivateBin?.getPointer(this), szAssemblyName?.getPointer(this), ppIUnk?.getPointer(this), cMax, pcAssemblies?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee62470bu, 0xe94bu, 0x424eu, 0x9b7c2f00c9249f93uL)
    }
}

interface IMetaDataAssemblyImportImpl {
    fun GetAssemblyProps(mda: UInt, ppbPublicKey: COpaquePointer?, pcbPublicKey: COpaquePointer?, pulHashAlgId: COpaquePointer?, szName: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?, pMetaData: COpaquePointer?, pdwAssemblyFlags: COpaquePointer?): Int
    fun GetAssemblyRefProps(mdar: UInt, ppbPublicKeyOrToken: COpaquePointer?, pcbPublicKeyOrToken: COpaquePointer?, szName: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?, pMetaData: COpaquePointer?, ppbHashValue: COpaquePointer?, pcbHashValue: COpaquePointer?, pdwAssemblyRefFlags: COpaquePointer?): Int
    fun GetFileProps(mdf: UInt, szName: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?, ppbHashValue: COpaquePointer?, pcbHashValue: COpaquePointer?, pdwFileFlags: COpaquePointer?): Int
    fun GetExportedTypeProps(mdct: UInt, szName: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?, ptkImplementation: COpaquePointer?, ptkTypeDef: COpaquePointer?, pdwExportedTypeFlags: COpaquePointer?): Int
    fun GetManifestResourceProps(mdmr: UInt, szName: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?, ptkImplementation: COpaquePointer?, pdwOffset: COpaquePointer?, pdwResourceFlags: COpaquePointer?): Int
    fun EnumAssemblyRefs(phEnum: COpaquePointer?, rAssemblyRefs: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumFiles(phEnum: COpaquePointer?, rFiles: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumExportedTypes(phEnum: COpaquePointer?, rExportedTypes: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumManifestResources(phEnum: COpaquePointer?, rManifestResources: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun GetAssemblyFromScope(ptkAssembly: COpaquePointer?): Int
    fun FindExportedTypeByName(szName: COpaquePointer?, mdtExportedType: UInt, ptkExportedType: COpaquePointer?): Int
    fun FindManifestResourceByName(szName: COpaquePointer?, ptkManifestResource: COpaquePointer?): Int
    fun FindAssembliesByName(szAppBase: COpaquePointer?, szPrivateBin: COpaquePointer?, szAssemblyName: COpaquePointer?, ppIUnk: COpaquePointer?, cMax: UInt, pcAssemblies: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xee62470bu, 0xe94bu, 0x424eu, 0x9b7c2f00c9249f93uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xee62470bu, 0xe94bu, 0x424eu, 0x9b7c2f00c9249f93uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).GetAssemblyProps(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).GetAssemblyRefProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).GetFileProps(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).GetExportedTypeProps(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).GetManifestResourceProps(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).EnumAssemblyRefs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).EnumFiles(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).EnumExportedTypes(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).EnumManifestResources(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).GetAssemblyFromScope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).FindExportedTypeByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).FindManifestResourceByName(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataAssemblyImportImpl).FindAssembliesByName(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIMetaDataDispenser_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIMetaDataDispenser_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIMetaDataDispenser_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

open class IMetaDataDispenser(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun DefineScope(rclsid: CPointer<*>?, dwCreateFlags: UInt, riid: CPointer<*>?, ppIUnk: CPointer<*>?): Int = checkHresult(abiIMetaDataDispenser_3(ptr, rclsid, dwCreateFlags, riid, ppIUnk))
    fun DefineScope(rclsid: CValuesRef<*>?, dwCreateFlags: UInt, riid: CValuesRef<*>?, ppIUnk: CValuesRef<*>?): Int = memScoped { DefineScope(rclsid?.getPointer(this), dwCreateFlags, riid?.getPointer(this), ppIUnk?.getPointer(this)) }
    fun OpenScope(szScope: CPointer<*>?, dwOpenFlags: UInt, riid: CPointer<*>?, ppIUnk: CPointer<*>?): Int = checkHresult(abiIMetaDataDispenser_4(ptr, szScope, dwOpenFlags, riid, ppIUnk))
    fun OpenScope(szScope: CValuesRef<*>?, dwOpenFlags: UInt, riid: CValuesRef<*>?, ppIUnk: CValuesRef<*>?): Int = memScoped { OpenScope(szScope?.getPointer(this), dwOpenFlags, riid?.getPointer(this), ppIUnk?.getPointer(this)) }
    fun OpenScopeOnMemory(pData: CPointer<*>?, cbData: UInt, dwOpenFlags: UInt, riid: CPointer<*>?, ppIUnk: CPointer<*>?): Int = checkHresult(abiIMetaDataDispenser_5(ptr, pData, cbData, dwOpenFlags, riid, ppIUnk))
    fun OpenScopeOnMemory(pData: CValuesRef<*>?, cbData: UInt, dwOpenFlags: UInt, riid: CValuesRef<*>?, ppIUnk: CValuesRef<*>?): Int = memScoped { OpenScopeOnMemory(pData?.getPointer(this), cbData, dwOpenFlags, riid?.getPointer(this), ppIUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x809c652eu, 0x7396u, 0x11d2u, 0x977100a0c9b4d50cuL)
    }
}

interface IMetaDataDispenserImpl {
    fun DefineScope(rclsid: COpaquePointer?, dwCreateFlags: UInt, riid: COpaquePointer?, ppIUnk: COpaquePointer?): Int
    fun OpenScope(szScope: COpaquePointer?, dwOpenFlags: UInt, riid: COpaquePointer?, ppIUnk: COpaquePointer?): Int
    fun OpenScopeOnMemory(pData: COpaquePointer?, cbData: UInt, dwOpenFlags: UInt, riid: COpaquePointer?, ppIUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x809c652eu, 0x7396u, 0x11d2u, 0x977100a0c9b4d50cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x809c652eu, 0x7396u, 0x11d2u, 0x977100a0c9b4d50cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserImpl).DefineScope(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserImpl).OpenScope(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserImpl).OpenScopeOnMemory(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIMetaDataDispenserEx_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMetaDataDispenserEx_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMetaDataDispenserEx_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIMetaDataDispenserEx_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMetaDataDispenserEx_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), a5.toInt(), address(a6))

private fun abiIMetaDataDispenserEx_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), a6.toInt(), address(a7))

open class IMetaDataDispenserEx(ptr: COpaquePointer) : IMetaDataDispenser(ptr) {
    fun SetOption(optionid: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIMetaDataDispenserEx_6(ptr, optionid, value0))
    fun SetOption(optionid: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { SetOption(optionid?.getPointer(this), value0?.getPointer(this)) }
    fun GetOption(optionid: CPointer<*>?, pvalue: CPointer<*>?): Int = checkHresult(abiIMetaDataDispenserEx_7(ptr, optionid, pvalue))
    fun GetOption(optionid: CValuesRef<*>?, pvalue: CValuesRef<*>?): Int = memScoped { GetOption(optionid?.getPointer(this), pvalue?.getPointer(this)) }
    fun OpenScopeOnITypeInfo(pITI: CPointer<*>?, dwOpenFlags: UInt, riid: CPointer<*>?, ppIUnk: CPointer<*>?): Int = checkHresult(abiIMetaDataDispenserEx_8(ptr, pITI, dwOpenFlags, riid, ppIUnk))
    fun OpenScopeOnITypeInfo(pITI: CValuesRef<*>?, dwOpenFlags: UInt, riid: CValuesRef<*>?, ppIUnk: CValuesRef<*>?): Int = memScoped { OpenScopeOnITypeInfo(pITI?.getPointer(this), dwOpenFlags, riid?.getPointer(this), ppIUnk?.getPointer(this)) }
    fun GetCORSystemDirectory(szBuffer: CPointer<*>?, cchBuffer: UInt, pchBuffer: CPointer<*>?): Int = checkHresult(abiIMetaDataDispenserEx_9(ptr, szBuffer, cchBuffer, pchBuffer))
    fun GetCORSystemDirectory(szBuffer: CValuesRef<*>?, cchBuffer: UInt, pchBuffer: CValuesRef<*>?): Int = memScoped { GetCORSystemDirectory(szBuffer?.getPointer(this), cchBuffer, pchBuffer?.getPointer(this)) }
    fun FindAssembly(szAppBase: CPointer<*>?, szPrivateBin: CPointer<*>?, szGlobalBin: CPointer<*>?, szAssemblyName: CPointer<*>?, szName: CPointer<*>?, cchName: UInt, pcName: CPointer<*>?): Int = checkHresult(abiIMetaDataDispenserEx_10(ptr, szAppBase, szPrivateBin, szGlobalBin, szAssemblyName, szName, cchName, pcName))
    fun FindAssembly(szAppBase: CValuesRef<*>?, szPrivateBin: CValuesRef<*>?, szGlobalBin: CValuesRef<*>?, szAssemblyName: CValuesRef<*>?, szName: CValuesRef<*>?, cchName: UInt, pcName: CValuesRef<*>?): Int = memScoped { FindAssembly(szAppBase?.getPointer(this), szPrivateBin?.getPointer(this), szGlobalBin?.getPointer(this), szAssemblyName?.getPointer(this), szName?.getPointer(this), cchName, pcName?.getPointer(this)) }
    fun FindAssemblyModule(szAppBase: CPointer<*>?, szPrivateBin: CPointer<*>?, szGlobalBin: CPointer<*>?, szAssemblyName: CPointer<*>?, szModuleName: CPointer<*>?, szName: CPointer<*>?, cchName: UInt, pcName: CPointer<*>?): Int = checkHresult(abiIMetaDataDispenserEx_11(ptr, szAppBase, szPrivateBin, szGlobalBin, szAssemblyName, szModuleName, szName, cchName, pcName))
    fun FindAssemblyModule(szAppBase: CValuesRef<*>?, szPrivateBin: CValuesRef<*>?, szGlobalBin: CValuesRef<*>?, szAssemblyName: CValuesRef<*>?, szModuleName: CValuesRef<*>?, szName: CValuesRef<*>?, cchName: UInt, pcName: CValuesRef<*>?): Int = memScoped { FindAssemblyModule(szAppBase?.getPointer(this), szPrivateBin?.getPointer(this), szGlobalBin?.getPointer(this), szAssemblyName?.getPointer(this), szModuleName?.getPointer(this), szName?.getPointer(this), cchName, pcName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31bcfce2u, 0xdafbu, 0x11d2u, 0x9f8100c04f79a0a3uL)
    }
}

interface IMetaDataDispenserExImpl : IMetaDataDispenserImpl {
    fun SetOption(optionid: COpaquePointer?, value0: COpaquePointer?): Int
    fun GetOption(optionid: COpaquePointer?, pvalue: COpaquePointer?): Int
    fun OpenScopeOnITypeInfo(pITI: COpaquePointer?, dwOpenFlags: UInt, riid: COpaquePointer?, ppIUnk: COpaquePointer?): Int
    fun GetCORSystemDirectory(szBuffer: COpaquePointer?, cchBuffer: UInt, pchBuffer: COpaquePointer?): Int
    fun FindAssembly(szAppBase: COpaquePointer?, szPrivateBin: COpaquePointer?, szGlobalBin: COpaquePointer?, szAssemblyName: COpaquePointer?, szName: COpaquePointer?, cchName: UInt, pcName: COpaquePointer?): Int
    fun FindAssemblyModule(szAppBase: COpaquePointer?, szPrivateBin: COpaquePointer?, szGlobalBin: COpaquePointer?, szAssemblyName: COpaquePointer?, szModuleName: COpaquePointer?, szName: COpaquePointer?, cchName: UInt, pcName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x31bcfce2u, 0xdafbu, 0x11d2u, 0x9f8100c04f79a0a3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x31bcfce2u, 0xdafbu, 0x11d2u, 0x9f8100c04f79a0a3uL), guidOf(0x809c652eu, 0x7396u, 0x11d2u, 0x977100a0c9b4d50cuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserExImpl).DefineScope(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserExImpl).OpenScope(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserExImpl).OpenScopeOnMemory(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserExImpl).SetOption(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserExImpl).GetOption(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserExImpl).OpenScopeOnITypeInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserExImpl).GetCORSystemDirectory(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserExImpl).FindAssembly(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataDispenserExImpl).FindAssemblyModule(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiIMetaDataEmit_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMetaDataEmit_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMetaDataEmit_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMetaDataEmit_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMetaDataEmit_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), address(a4))

private fun abiIMetaDataEmit_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIMetaDataEmit_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMetaDataEmit_10(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: UInt, a7: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), a5.toInt(), a6.toInt(), address(a7))

private fun abiIMetaDataEmit_11(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt())

private fun abiIMetaDataEmit_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMetaDataEmit_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5), address(a6))

private fun abiIMetaDataEmit_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataEmit_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), a4.toInt(), address(a5), a6.toInt(), address(a7))

private fun abiIMetaDataEmit_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: UInt, a5: UInt, a6: UInt, a7: CPointer<*>?, a8: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long, Int, Int, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), a4.toInt(), a5.toInt(), a6.toInt(), address(a7), address(a8))

private fun abiIMetaDataEmit_17(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt())

private fun abiIMetaDataEmit_18(self: COpaquePointer?, a0: UInt): Int = method(self, 18).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMetaDataEmit_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIMetaDataEmit_20(self: COpaquePointer?, a0: UInt): Int = method(self, 20).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMetaDataEmit_21(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataEmit_22(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 22).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIMetaDataEmit_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMetaDataEmit_24(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMetaDataEmit_25(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 25).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIMetaDataEmit_26(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMetaDataEmit_27(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 27).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMetaDataEmit_28(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMetaDataEmit_29(self: COpaquePointer?, a0: UInt): Int = method(self, 29).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMetaDataEmit_30(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt())

private fun abiIMetaDataEmit_31(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIMetaDataEmit_32(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: UInt, a6: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Int, Int, Int, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), a3.toInt(), a4.toInt(), a5.toInt(), address(a6))

private fun abiIMetaDataEmit_33(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataEmit_34(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt())

private fun abiIMetaDataEmit_35(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt): Int = method(self, 35).toCPointer<CFunction<(Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt())

private fun abiIMetaDataEmit_36(self: COpaquePointer?, a0: UInt): Int = method(self, 36).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMetaDataEmit_37(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataEmit_38(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt): Int = method(self, 38).toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt())

private fun abiIMetaDataEmit_39(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), a5.toInt(), address(a6), a7.toInt(), address(a8))

private fun abiIMetaDataEmit_40(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: CPointer<*>?, a7: UInt, a8: UInt, a9: UInt, a10: CPointer<*>?, a11: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Int, Long, Int, Long, Int, Int, Long, Int, Int, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), a4.toInt(), a5.toInt(), address(a6), a7.toInt(), a8.toInt(), a9.toInt(), address(a10), address(a11))

private fun abiIMetaDataEmit_41(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: UInt, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Int, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), a4.toInt(), address(a5), a6.toInt(), address(a7))

private fun abiIMetaDataEmit_42(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt): Int = method(self, 42).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), a4.toInt())

private fun abiIMetaDataEmit_43(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: UInt, a6: UInt, a7: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), a5.toInt(), a6.toInt(), address(a7))

private fun abiIMetaDataEmit_44(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: UInt, a4: CPointer<*>?, a5: UInt): Int = method(self, 44).toCPointer<CFunction<(Long, Int, Long, Int, Int, Long, Int) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), a3.toInt(), address(a4), a5.toInt())

private fun abiIMetaDataEmit_45(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataEmit_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMetaDataEmit_47(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: UInt, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: UInt, a10: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4), a5.toInt(), address(a6), address(a7), address(a8), a9.toInt(), address(a10))

private fun abiIMetaDataEmit_48(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 48).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIMetaDataEmit_49(self: COpaquePointer?, a0: UInt, a1: UInt): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0.toInt(), a1.toInt())

private fun abiIMetaDataEmit_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIMetaDataEmit_51(self: COpaquePointer?): Int = method(self, 51).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMetaDataEmit(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun SetModuleProps(szName: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_3(ptr, szName))
    fun SetModuleProps(szName: CValuesRef<*>?): Int = memScoped { SetModuleProps(szName?.getPointer(this)) }
    fun Save(szFile: CPointer<*>?, dwSaveFlags: UInt): Int = checkHresult(abiIMetaDataEmit_4(ptr, szFile, dwSaveFlags))
    fun Save(szFile: CValuesRef<*>?, dwSaveFlags: UInt): Int = memScoped { Save(szFile?.getPointer(this), dwSaveFlags) }
    fun SaveToStream(pIStream: CPointer<*>?, dwSaveFlags: UInt): Int = checkHresult(abiIMetaDataEmit_5(ptr, pIStream, dwSaveFlags))
    fun SaveToStream(pIStream: CValuesRef<*>?, dwSaveFlags: UInt): Int = memScoped { SaveToStream(pIStream?.getPointer(this), dwSaveFlags) }
    fun GetSaveSize(fSave: Int, pdwSaveSize: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_6(ptr, fSave, pdwSaveSize))
    fun GetSaveSize(fSave: Int, pdwSaveSize: CValuesRef<*>?): Int = memScoped { GetSaveSize(fSave, pdwSaveSize?.getPointer(this)) }
    fun DefineTypeDef(szTypeDef: CPointer<*>?, dwTypeDefFlags: UInt, tkExtends: UInt, rtkImplements: CPointer<*>?, ptd: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_7(ptr, szTypeDef, dwTypeDefFlags, tkExtends, rtkImplements, ptd))
    fun DefineTypeDef(szTypeDef: CValuesRef<*>?, dwTypeDefFlags: UInt, tkExtends: UInt, rtkImplements: CValuesRef<*>?, ptd: CValuesRef<*>?): Int = memScoped { DefineTypeDef(szTypeDef?.getPointer(this), dwTypeDefFlags, tkExtends, rtkImplements?.getPointer(this), ptd?.getPointer(this)) }
    fun DefineNestedType(szTypeDef: CPointer<*>?, dwTypeDefFlags: UInt, tkExtends: UInt, rtkImplements: CPointer<*>?, tdEncloser: UInt, ptd: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_8(ptr, szTypeDef, dwTypeDefFlags, tkExtends, rtkImplements, tdEncloser, ptd))
    fun DefineNestedType(szTypeDef: CValuesRef<*>?, dwTypeDefFlags: UInt, tkExtends: UInt, rtkImplements: CValuesRef<*>?, tdEncloser: UInt, ptd: CValuesRef<*>?): Int = memScoped { DefineNestedType(szTypeDef?.getPointer(this), dwTypeDefFlags, tkExtends, rtkImplements?.getPointer(this), tdEncloser, ptd?.getPointer(this)) }
    fun SetHandler(pUnk: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_9(ptr, pUnk))
    fun SetHandler(pUnk: CValuesRef<*>?): Int = memScoped { SetHandler(pUnk?.getPointer(this)) }
    fun DefineMethod(td: UInt, szName: CPointer<*>?, dwMethodFlags: UInt, pvSigBlob: CPointer<*>?, cbSigBlob: UInt, ulCodeRVA: UInt, dwImplFlags: UInt, pmd: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_10(ptr, td, szName, dwMethodFlags, pvSigBlob, cbSigBlob, ulCodeRVA, dwImplFlags, pmd))
    fun DefineMethod(td: UInt, szName: CValuesRef<*>?, dwMethodFlags: UInt, pvSigBlob: CValuesRef<*>?, cbSigBlob: UInt, ulCodeRVA: UInt, dwImplFlags: UInt, pmd: CValuesRef<*>?): Int = memScoped { DefineMethod(td, szName?.getPointer(this), dwMethodFlags, pvSigBlob?.getPointer(this), cbSigBlob, ulCodeRVA, dwImplFlags, pmd?.getPointer(this)) }
    fun DefineMethodImpl(td: UInt, tkBody: UInt, tkDecl: UInt): Int = checkHresult(abiIMetaDataEmit_11(ptr, td, tkBody, tkDecl))
    fun DefineTypeRefByName(tkResolutionScope: UInt, szName: CPointer<*>?, ptr0: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_12(ptr, tkResolutionScope, szName, ptr0))
    fun DefineTypeRefByName(tkResolutionScope: UInt, szName: CValuesRef<*>?, ptr0: CValuesRef<*>?): Int = memScoped { DefineTypeRefByName(tkResolutionScope, szName?.getPointer(this), ptr0?.getPointer(this)) }
    fun DefineImportType(pAssemImport: CPointer<*>?, pbHashValue: CPointer<*>?, cbHashValue: UInt, pImport: CPointer<*>?, tdImport: UInt, pAssemEmit: CPointer<*>?, ptr0: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_13(ptr, pAssemImport, pbHashValue, cbHashValue, pImport, tdImport, pAssemEmit, ptr0))
    fun DefineImportType(pAssemImport: CValuesRef<*>?, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, pImport: CValuesRef<*>?, tdImport: UInt, pAssemEmit: CValuesRef<*>?, ptr0: CValuesRef<*>?): Int = memScoped { DefineImportType(pAssemImport?.getPointer(this), pbHashValue?.getPointer(this), cbHashValue, pImport?.getPointer(this), tdImport, pAssemEmit?.getPointer(this), ptr0?.getPointer(this)) }
    fun DefineMemberRef(tkImport: UInt, szName: CPointer<*>?, pvSigBlob: CPointer<*>?, cbSigBlob: UInt, pmr: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_14(ptr, tkImport, szName, pvSigBlob, cbSigBlob, pmr))
    fun DefineMemberRef(tkImport: UInt, szName: CValuesRef<*>?, pvSigBlob: CValuesRef<*>?, cbSigBlob: UInt, pmr: CValuesRef<*>?): Int = memScoped { DefineMemberRef(tkImport, szName?.getPointer(this), pvSigBlob?.getPointer(this), cbSigBlob, pmr?.getPointer(this)) }
    fun DefineImportMember(pAssemImport: CPointer<*>?, pbHashValue: CPointer<*>?, cbHashValue: UInt, pImport: CPointer<*>?, mbMember: UInt, pAssemEmit: CPointer<*>?, tkParent: UInt, pmr: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_15(ptr, pAssemImport, pbHashValue, cbHashValue, pImport, mbMember, pAssemEmit, tkParent, pmr))
    fun DefineImportMember(pAssemImport: CValuesRef<*>?, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, pImport: CValuesRef<*>?, mbMember: UInt, pAssemEmit: CValuesRef<*>?, tkParent: UInt, pmr: CValuesRef<*>?): Int = memScoped { DefineImportMember(pAssemImport?.getPointer(this), pbHashValue?.getPointer(this), cbHashValue, pImport?.getPointer(this), mbMember, pAssemEmit?.getPointer(this), tkParent, pmr?.getPointer(this)) }
    fun DefineEvent(td: UInt, szEvent: CPointer<*>?, dwEventFlags: UInt, tkEventType: UInt, mdAddOn: UInt, mdRemoveOn: UInt, mdFire: UInt, rmdOtherMethods: CPointer<*>?, pmdEvent: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_16(ptr, td, szEvent, dwEventFlags, tkEventType, mdAddOn, mdRemoveOn, mdFire, rmdOtherMethods, pmdEvent))
    fun DefineEvent(td: UInt, szEvent: CValuesRef<*>?, dwEventFlags: UInt, tkEventType: UInt, mdAddOn: UInt, mdRemoveOn: UInt, mdFire: UInt, rmdOtherMethods: CValuesRef<*>?, pmdEvent: CValuesRef<*>?): Int = memScoped { DefineEvent(td, szEvent?.getPointer(this), dwEventFlags, tkEventType, mdAddOn, mdRemoveOn, mdFire, rmdOtherMethods?.getPointer(this), pmdEvent?.getPointer(this)) }
    fun SetClassLayout(td: UInt, dwPackSize: UInt, rFieldOffsets: CPointer<*>?, ulClassSize: UInt): Int = checkHresult(abiIMetaDataEmit_17(ptr, td, dwPackSize, rFieldOffsets, ulClassSize))
    fun SetClassLayout(td: UInt, dwPackSize: UInt, rFieldOffsets: CValuesRef<*>?, ulClassSize: UInt): Int = memScoped { SetClassLayout(td, dwPackSize, rFieldOffsets?.getPointer(this), ulClassSize) }
    fun DeleteClassLayout(td: UInt): Int = checkHresult(abiIMetaDataEmit_18(ptr, td))
    fun SetFieldMarshal(tk: UInt, pvNativeType: CPointer<*>?, cbNativeType: UInt): Int = checkHresult(abiIMetaDataEmit_19(ptr, tk, pvNativeType, cbNativeType))
    fun SetFieldMarshal(tk: UInt, pvNativeType: CValuesRef<*>?, cbNativeType: UInt): Int = memScoped { SetFieldMarshal(tk, pvNativeType?.getPointer(this), cbNativeType) }
    fun DeleteFieldMarshal(tk: UInt): Int = checkHresult(abiIMetaDataEmit_20(ptr, tk))
    fun DefinePermissionSet(tk: UInt, dwAction: UInt, pvPermission: CPointer<*>?, cbPermission: UInt, ppm: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_21(ptr, tk, dwAction, pvPermission, cbPermission, ppm))
    fun DefinePermissionSet(tk: UInt, dwAction: UInt, pvPermission: CValuesRef<*>?, cbPermission: UInt, ppm: CValuesRef<*>?): Int = memScoped { DefinePermissionSet(tk, dwAction, pvPermission?.getPointer(this), cbPermission, ppm?.getPointer(this)) }
    fun SetRVA(md: UInt, ulRVA: UInt): Int = checkHresult(abiIMetaDataEmit_22(ptr, md, ulRVA))
    fun GetTokenFromSig(pvSig: CPointer<*>?, cbSig: UInt, pmsig: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_23(ptr, pvSig, cbSig, pmsig))
    fun GetTokenFromSig(pvSig: CValuesRef<*>?, cbSig: UInt, pmsig: CValuesRef<*>?): Int = memScoped { GetTokenFromSig(pvSig?.getPointer(this), cbSig, pmsig?.getPointer(this)) }
    fun DefineModuleRef(szName: CPointer<*>?, pmur: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_24(ptr, szName, pmur))
    fun DefineModuleRef(szName: CValuesRef<*>?, pmur: CValuesRef<*>?): Int = memScoped { DefineModuleRef(szName?.getPointer(this), pmur?.getPointer(this)) }
    fun SetParent(mr: UInt, tk: UInt): Int = checkHresult(abiIMetaDataEmit_25(ptr, mr, tk))
    fun GetTokenFromTypeSpec(pvSig: CPointer<*>?, cbSig: UInt, ptypespec: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_26(ptr, pvSig, cbSig, ptypespec))
    fun GetTokenFromTypeSpec(pvSig: CValuesRef<*>?, cbSig: UInt, ptypespec: CValuesRef<*>?): Int = memScoped { GetTokenFromTypeSpec(pvSig?.getPointer(this), cbSig, ptypespec?.getPointer(this)) }
    fun SaveToMemory(pbData: CPointer<*>?, cbData: UInt): Int = checkHresult(abiIMetaDataEmit_27(ptr, pbData, cbData))
    fun SaveToMemory(pbData: CValuesRef<*>?, cbData: UInt): Int = memScoped { SaveToMemory(pbData?.getPointer(this), cbData) }
    fun DefineUserString(szString: CPointer<*>?, cchString: UInt, pstk: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_28(ptr, szString, cchString, pstk))
    fun DefineUserString(szString: CValuesRef<*>?, cchString: UInt, pstk: CValuesRef<*>?): Int = memScoped { DefineUserString(szString?.getPointer(this), cchString, pstk?.getPointer(this)) }
    fun DeleteToken(tkObj: UInt): Int = checkHresult(abiIMetaDataEmit_29(ptr, tkObj))
    fun SetMethodProps(md: UInt, dwMethodFlags: UInt, ulCodeRVA: UInt, dwImplFlags: UInt): Int = checkHresult(abiIMetaDataEmit_30(ptr, md, dwMethodFlags, ulCodeRVA, dwImplFlags))
    fun SetTypeDefProps(td: UInt, dwTypeDefFlags: UInt, tkExtends: UInt, rtkImplements: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_31(ptr, td, dwTypeDefFlags, tkExtends, rtkImplements))
    fun SetTypeDefProps(td: UInt, dwTypeDefFlags: UInt, tkExtends: UInt, rtkImplements: CValuesRef<*>?): Int = memScoped { SetTypeDefProps(td, dwTypeDefFlags, tkExtends, rtkImplements?.getPointer(this)) }
    fun SetEventProps(ev: UInt, dwEventFlags: UInt, tkEventType: UInt, mdAddOn: UInt, mdRemoveOn: UInt, mdFire: UInt, rmdOtherMethods: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_32(ptr, ev, dwEventFlags, tkEventType, mdAddOn, mdRemoveOn, mdFire, rmdOtherMethods))
    fun SetEventProps(ev: UInt, dwEventFlags: UInt, tkEventType: UInt, mdAddOn: UInt, mdRemoveOn: UInt, mdFire: UInt, rmdOtherMethods: CValuesRef<*>?): Int = memScoped { SetEventProps(ev, dwEventFlags, tkEventType, mdAddOn, mdRemoveOn, mdFire, rmdOtherMethods?.getPointer(this)) }
    fun SetPermissionSetProps(tk: UInt, dwAction: UInt, pvPermission: CPointer<*>?, cbPermission: UInt, ppm: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_33(ptr, tk, dwAction, pvPermission, cbPermission, ppm))
    fun SetPermissionSetProps(tk: UInt, dwAction: UInt, pvPermission: CValuesRef<*>?, cbPermission: UInt, ppm: CValuesRef<*>?): Int = memScoped { SetPermissionSetProps(tk, dwAction, pvPermission?.getPointer(this), cbPermission, ppm?.getPointer(this)) }
    fun DefinePinvokeMap(tk: UInt, dwMappingFlags: UInt, szImportName: CPointer<*>?, mrImportDLL: UInt): Int = checkHresult(abiIMetaDataEmit_34(ptr, tk, dwMappingFlags, szImportName, mrImportDLL))
    fun DefinePinvokeMap(tk: UInt, dwMappingFlags: UInt, szImportName: CValuesRef<*>?, mrImportDLL: UInt): Int = memScoped { DefinePinvokeMap(tk, dwMappingFlags, szImportName?.getPointer(this), mrImportDLL) }
    fun SetPinvokeMap(tk: UInt, dwMappingFlags: UInt, szImportName: CPointer<*>?, mrImportDLL: UInt): Int = checkHresult(abiIMetaDataEmit_35(ptr, tk, dwMappingFlags, szImportName, mrImportDLL))
    fun SetPinvokeMap(tk: UInt, dwMappingFlags: UInt, szImportName: CValuesRef<*>?, mrImportDLL: UInt): Int = memScoped { SetPinvokeMap(tk, dwMappingFlags, szImportName?.getPointer(this), mrImportDLL) }
    fun DeletePinvokeMap(tk: UInt): Int = checkHresult(abiIMetaDataEmit_36(ptr, tk))
    fun DefineCustomAttribute(tkOwner: UInt, tkCtor: UInt, pCustomAttribute: CPointer<*>?, cbCustomAttribute: UInt, pcv: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_37(ptr, tkOwner, tkCtor, pCustomAttribute, cbCustomAttribute, pcv))
    fun DefineCustomAttribute(tkOwner: UInt, tkCtor: UInt, pCustomAttribute: CValuesRef<*>?, cbCustomAttribute: UInt, pcv: CValuesRef<*>?): Int = memScoped { DefineCustomAttribute(tkOwner, tkCtor, pCustomAttribute?.getPointer(this), cbCustomAttribute, pcv?.getPointer(this)) }
    fun SetCustomAttributeValue(pcv: UInt, pCustomAttribute: CPointer<*>?, cbCustomAttribute: UInt): Int = checkHresult(abiIMetaDataEmit_38(ptr, pcv, pCustomAttribute, cbCustomAttribute))
    fun SetCustomAttributeValue(pcv: UInt, pCustomAttribute: CValuesRef<*>?, cbCustomAttribute: UInt): Int = memScoped { SetCustomAttributeValue(pcv, pCustomAttribute?.getPointer(this), cbCustomAttribute) }
    fun DefineField(td: UInt, szName: CPointer<*>?, dwFieldFlags: UInt, pvSigBlob: CPointer<*>?, cbSigBlob: UInt, dwCPlusTypeFlag: UInt, pValue: CPointer<*>?, cchValue: UInt, pmd: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_39(ptr, td, szName, dwFieldFlags, pvSigBlob, cbSigBlob, dwCPlusTypeFlag, pValue, cchValue, pmd))
    fun DefineField(td: UInt, szName: CValuesRef<*>?, dwFieldFlags: UInt, pvSigBlob: CValuesRef<*>?, cbSigBlob: UInt, dwCPlusTypeFlag: UInt, pValue: CValuesRef<*>?, cchValue: UInt, pmd: CValuesRef<*>?): Int = memScoped { DefineField(td, szName?.getPointer(this), dwFieldFlags, pvSigBlob?.getPointer(this), cbSigBlob, dwCPlusTypeFlag, pValue?.getPointer(this), cchValue, pmd?.getPointer(this)) }
    fun DefineProperty(td: UInt, szProperty: CPointer<*>?, dwPropFlags: UInt, pvSig: CPointer<*>?, cbSig: UInt, dwCPlusTypeFlag: UInt, pValue: CPointer<*>?, cchValue: UInt, mdSetter: UInt, mdGetter: UInt, rmdOtherMethods: CPointer<*>?, pmdProp: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_40(ptr, td, szProperty, dwPropFlags, pvSig, cbSig, dwCPlusTypeFlag, pValue, cchValue, mdSetter, mdGetter, rmdOtherMethods, pmdProp))
    fun DefineProperty(td: UInt, szProperty: CValuesRef<*>?, dwPropFlags: UInt, pvSig: CValuesRef<*>?, cbSig: UInt, dwCPlusTypeFlag: UInt, pValue: CValuesRef<*>?, cchValue: UInt, mdSetter: UInt, mdGetter: UInt, rmdOtherMethods: CValuesRef<*>?, pmdProp: CValuesRef<*>?): Int = memScoped { DefineProperty(td, szProperty?.getPointer(this), dwPropFlags, pvSig?.getPointer(this), cbSig, dwCPlusTypeFlag, pValue?.getPointer(this), cchValue, mdSetter, mdGetter, rmdOtherMethods?.getPointer(this), pmdProp?.getPointer(this)) }
    fun DefineParam(md: UInt, ulParamSeq: UInt, szName: CPointer<*>?, dwParamFlags: UInt, dwCPlusTypeFlag: UInt, pValue: CPointer<*>?, cchValue: UInt, ppd: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_41(ptr, md, ulParamSeq, szName, dwParamFlags, dwCPlusTypeFlag, pValue, cchValue, ppd))
    fun DefineParam(md: UInt, ulParamSeq: UInt, szName: CValuesRef<*>?, dwParamFlags: UInt, dwCPlusTypeFlag: UInt, pValue: CValuesRef<*>?, cchValue: UInt, ppd: CValuesRef<*>?): Int = memScoped { DefineParam(md, ulParamSeq, szName?.getPointer(this), dwParamFlags, dwCPlusTypeFlag, pValue?.getPointer(this), cchValue, ppd?.getPointer(this)) }
    fun SetFieldProps(fd: UInt, dwFieldFlags: UInt, dwCPlusTypeFlag: UInt, pValue: CPointer<*>?, cchValue: UInt): Int = checkHresult(abiIMetaDataEmit_42(ptr, fd, dwFieldFlags, dwCPlusTypeFlag, pValue, cchValue))
    fun SetFieldProps(fd: UInt, dwFieldFlags: UInt, dwCPlusTypeFlag: UInt, pValue: CValuesRef<*>?, cchValue: UInt): Int = memScoped { SetFieldProps(fd, dwFieldFlags, dwCPlusTypeFlag, pValue?.getPointer(this), cchValue) }
    fun SetPropertyProps(pr: UInt, dwPropFlags: UInt, dwCPlusTypeFlag: UInt, pValue: CPointer<*>?, cchValue: UInt, mdSetter: UInt, mdGetter: UInt, rmdOtherMethods: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_43(ptr, pr, dwPropFlags, dwCPlusTypeFlag, pValue, cchValue, mdSetter, mdGetter, rmdOtherMethods))
    fun SetPropertyProps(pr: UInt, dwPropFlags: UInt, dwCPlusTypeFlag: UInt, pValue: CValuesRef<*>?, cchValue: UInt, mdSetter: UInt, mdGetter: UInt, rmdOtherMethods: CValuesRef<*>?): Int = memScoped { SetPropertyProps(pr, dwPropFlags, dwCPlusTypeFlag, pValue?.getPointer(this), cchValue, mdSetter, mdGetter, rmdOtherMethods?.getPointer(this)) }
    fun SetParamProps(pd: UInt, szName: CPointer<*>?, dwParamFlags: UInt, dwCPlusTypeFlag: UInt, pValue: CPointer<*>?, cchValue: UInt): Int = checkHresult(abiIMetaDataEmit_44(ptr, pd, szName, dwParamFlags, dwCPlusTypeFlag, pValue, cchValue))
    fun SetParamProps(pd: UInt, szName: CValuesRef<*>?, dwParamFlags: UInt, dwCPlusTypeFlag: UInt, pValue: CValuesRef<*>?, cchValue: UInt): Int = memScoped { SetParamProps(pd, szName?.getPointer(this), dwParamFlags, dwCPlusTypeFlag, pValue?.getPointer(this), cchValue) }
    fun DefineSecurityAttributeSet(tkObj: UInt, rSecAttrs: CPointer<*>?, cSecAttrs: UInt, pulErrorAttr: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_45(ptr, tkObj, rSecAttrs, cSecAttrs, pulErrorAttr))
    fun DefineSecurityAttributeSet(tkObj: UInt, rSecAttrs: CValuesRef<*>?, cSecAttrs: UInt, pulErrorAttr: CValuesRef<*>?): Int = memScoped { DefineSecurityAttributeSet(tkObj, rSecAttrs?.getPointer(this), cSecAttrs, pulErrorAttr?.getPointer(this)) }
    fun ApplyEditAndContinue(pImport: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_46(ptr, pImport))
    fun ApplyEditAndContinue(pImport: CValuesRef<*>?): Int = memScoped { ApplyEditAndContinue(pImport?.getPointer(this)) }
    fun TranslateSigWithScope(pAssemImport: CPointer<*>?, pbHashValue: CPointer<*>?, cbHashValue: UInt, import: CPointer<*>?, pbSigBlob: CPointer<*>?, cbSigBlob: UInt, pAssemEmit: CPointer<*>?, emit: CPointer<*>?, pvTranslatedSig: CPointer<*>?, cbTranslatedSigMax: UInt, pcbTranslatedSig: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_47(ptr, pAssemImport, pbHashValue, cbHashValue, import, pbSigBlob, cbSigBlob, pAssemEmit, emit, pvTranslatedSig, cbTranslatedSigMax, pcbTranslatedSig))
    fun TranslateSigWithScope(pAssemImport: CValuesRef<*>?, pbHashValue: CValuesRef<*>?, cbHashValue: UInt, import: CValuesRef<*>?, pbSigBlob: CValuesRef<*>?, cbSigBlob: UInt, pAssemEmit: CValuesRef<*>?, emit: CValuesRef<*>?, pvTranslatedSig: CValuesRef<*>?, cbTranslatedSigMax: UInt, pcbTranslatedSig: CValuesRef<*>?): Int = memScoped { TranslateSigWithScope(pAssemImport?.getPointer(this), pbHashValue?.getPointer(this), cbHashValue, import?.getPointer(this), pbSigBlob?.getPointer(this), cbSigBlob, pAssemEmit?.getPointer(this), emit?.getPointer(this), pvTranslatedSig?.getPointer(this), cbTranslatedSigMax, pcbTranslatedSig?.getPointer(this)) }
    fun SetMethodImplFlags(md: UInt, dwImplFlags: UInt): Int = checkHresult(abiIMetaDataEmit_48(ptr, md, dwImplFlags))
    fun SetFieldRVA(fd: UInt, ulRVA: UInt): Int = checkHresult(abiIMetaDataEmit_49(ptr, fd, ulRVA))
    fun Merge(pImport: CPointer<*>?, pHostMapToken: CPointer<*>?, pHandler: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit_50(ptr, pImport, pHostMapToken, pHandler))
    fun Merge(pImport: CValuesRef<*>?, pHostMapToken: CValuesRef<*>?, pHandler: CValuesRef<*>?): Int = memScoped { Merge(pImport?.getPointer(this), pHostMapToken?.getPointer(this), pHandler?.getPointer(this)) }
    fun MergeEnd(): Int = checkHresult(abiIMetaDataEmit_51(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba3fee4cu, 0xecb9u, 0x4e41u, 0x83b7183fa41cd859uL)
    }
}

interface IMetaDataEmitImpl {
    fun SetModuleProps(szName: COpaquePointer?): Int
    fun Save(szFile: COpaquePointer?, dwSaveFlags: UInt): Int
    fun SaveToStream(pIStream: COpaquePointer?, dwSaveFlags: UInt): Int
    fun GetSaveSize(fSave: Int, pdwSaveSize: COpaquePointer?): Int
    fun DefineTypeDef(szTypeDef: COpaquePointer?, dwTypeDefFlags: UInt, tkExtends: UInt, rtkImplements: COpaquePointer?, ptd: COpaquePointer?): Int
    fun DefineNestedType(szTypeDef: COpaquePointer?, dwTypeDefFlags: UInt, tkExtends: UInt, rtkImplements: COpaquePointer?, tdEncloser: UInt, ptd: COpaquePointer?): Int
    fun SetHandler(pUnk: COpaquePointer?): Int
    fun DefineMethod(td: UInt, szName: COpaquePointer?, dwMethodFlags: UInt, pvSigBlob: COpaquePointer?, cbSigBlob: UInt, ulCodeRVA: UInt, dwImplFlags: UInt, pmd: COpaquePointer?): Int
    fun DefineMethodImpl(td: UInt, tkBody: UInt, tkDecl: UInt): Int
    fun DefineTypeRefByName(tkResolutionScope: UInt, szName: COpaquePointer?, ptr0: COpaquePointer?): Int
    fun DefineImportType(pAssemImport: COpaquePointer?, pbHashValue: COpaquePointer?, cbHashValue: UInt, pImport: COpaquePointer?, tdImport: UInt, pAssemEmit: COpaquePointer?, ptr0: COpaquePointer?): Int
    fun DefineMemberRef(tkImport: UInt, szName: COpaquePointer?, pvSigBlob: COpaquePointer?, cbSigBlob: UInt, pmr: COpaquePointer?): Int
    fun DefineImportMember(pAssemImport: COpaquePointer?, pbHashValue: COpaquePointer?, cbHashValue: UInt, pImport: COpaquePointer?, mbMember: UInt, pAssemEmit: COpaquePointer?, tkParent: UInt, pmr: COpaquePointer?): Int
    fun DefineEvent(td: UInt, szEvent: COpaquePointer?, dwEventFlags: UInt, tkEventType: UInt, mdAddOn: UInt, mdRemoveOn: UInt, mdFire: UInt, rmdOtherMethods: COpaquePointer?, pmdEvent: COpaquePointer?): Int
    fun SetClassLayout(td: UInt, dwPackSize: UInt, rFieldOffsets: COpaquePointer?, ulClassSize: UInt): Int
    fun DeleteClassLayout(td: UInt): Int
    fun SetFieldMarshal(tk: UInt, pvNativeType: COpaquePointer?, cbNativeType: UInt): Int
    fun DeleteFieldMarshal(tk: UInt): Int
    fun DefinePermissionSet(tk: UInt, dwAction: UInt, pvPermission: COpaquePointer?, cbPermission: UInt, ppm: COpaquePointer?): Int
    fun SetRVA(md: UInt, ulRVA: UInt): Int
    fun GetTokenFromSig(pvSig: COpaquePointer?, cbSig: UInt, pmsig: COpaquePointer?): Int
    fun DefineModuleRef(szName: COpaquePointer?, pmur: COpaquePointer?): Int
    fun SetParent(mr: UInt, tk: UInt): Int
    fun GetTokenFromTypeSpec(pvSig: COpaquePointer?, cbSig: UInt, ptypespec: COpaquePointer?): Int
    fun SaveToMemory(pbData: COpaquePointer?, cbData: UInt): Int
    fun DefineUserString(szString: COpaquePointer?, cchString: UInt, pstk: COpaquePointer?): Int
    fun DeleteToken(tkObj: UInt): Int
    fun SetMethodProps(md: UInt, dwMethodFlags: UInt, ulCodeRVA: UInt, dwImplFlags: UInt): Int
    fun SetTypeDefProps(td: UInt, dwTypeDefFlags: UInt, tkExtends: UInt, rtkImplements: COpaquePointer?): Int
    fun SetEventProps(ev: UInt, dwEventFlags: UInt, tkEventType: UInt, mdAddOn: UInt, mdRemoveOn: UInt, mdFire: UInt, rmdOtherMethods: COpaquePointer?): Int
    fun SetPermissionSetProps(tk: UInt, dwAction: UInt, pvPermission: COpaquePointer?, cbPermission: UInt, ppm: COpaquePointer?): Int
    fun DefinePinvokeMap(tk: UInt, dwMappingFlags: UInt, szImportName: COpaquePointer?, mrImportDLL: UInt): Int
    fun SetPinvokeMap(tk: UInt, dwMappingFlags: UInt, szImportName: COpaquePointer?, mrImportDLL: UInt): Int
    fun DeletePinvokeMap(tk: UInt): Int
    fun DefineCustomAttribute(tkOwner: UInt, tkCtor: UInt, pCustomAttribute: COpaquePointer?, cbCustomAttribute: UInt, pcv: COpaquePointer?): Int
    fun SetCustomAttributeValue(pcv: UInt, pCustomAttribute: COpaquePointer?, cbCustomAttribute: UInt): Int
    fun DefineField(td: UInt, szName: COpaquePointer?, dwFieldFlags: UInt, pvSigBlob: COpaquePointer?, cbSigBlob: UInt, dwCPlusTypeFlag: UInt, pValue: COpaquePointer?, cchValue: UInt, pmd: COpaquePointer?): Int
    fun DefineProperty(td: UInt, szProperty: COpaquePointer?, dwPropFlags: UInt, pvSig: COpaquePointer?, cbSig: UInt, dwCPlusTypeFlag: UInt, pValue: COpaquePointer?, cchValue: UInt, mdSetter: UInt, mdGetter: UInt, rmdOtherMethods: COpaquePointer?, pmdProp: COpaquePointer?): Int
    fun DefineParam(md: UInt, ulParamSeq: UInt, szName: COpaquePointer?, dwParamFlags: UInt, dwCPlusTypeFlag: UInt, pValue: COpaquePointer?, cchValue: UInt, ppd: COpaquePointer?): Int
    fun SetFieldProps(fd: UInt, dwFieldFlags: UInt, dwCPlusTypeFlag: UInt, pValue: COpaquePointer?, cchValue: UInt): Int
    fun SetPropertyProps(pr: UInt, dwPropFlags: UInt, dwCPlusTypeFlag: UInt, pValue: COpaquePointer?, cchValue: UInt, mdSetter: UInt, mdGetter: UInt, rmdOtherMethods: COpaquePointer?): Int
    fun SetParamProps(pd: UInt, szName: COpaquePointer?, dwParamFlags: UInt, dwCPlusTypeFlag: UInt, pValue: COpaquePointer?, cchValue: UInt): Int
    fun DefineSecurityAttributeSet(tkObj: UInt, rSecAttrs: COpaquePointer?, cSecAttrs: UInt, pulErrorAttr: COpaquePointer?): Int
    fun ApplyEditAndContinue(pImport: COpaquePointer?): Int
    fun TranslateSigWithScope(pAssemImport: COpaquePointer?, pbHashValue: COpaquePointer?, cbHashValue: UInt, import: COpaquePointer?, pbSigBlob: COpaquePointer?, cbSigBlob: UInt, pAssemEmit: COpaquePointer?, emit: COpaquePointer?, pvTranslatedSig: COpaquePointer?, cbTranslatedSigMax: UInt, pcbTranslatedSig: COpaquePointer?): Int
    fun SetMethodImplFlags(md: UInt, dwImplFlags: UInt): Int
    fun SetFieldRVA(fd: UInt, ulRVA: UInt): Int
    fun Merge(pImport: COpaquePointer?, pHostMapToken: COpaquePointer?, pHandler: COpaquePointer?): Int
    fun MergeEnd(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xba3fee4cu, 0xecb9u, 0x4e41u, 0x83b7183fa41cd859uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xba3fee4cu, 0xecb9u, 0x4e41u, 0x83b7183fa41cd859uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).SetModuleProps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataEmitImpl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SaveToStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).GetSaveSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineTypeDef(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineNestedType(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).SetHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineMethod(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IMetaDataEmitImpl).DefineMethodImpl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineTypeRefByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineImportType(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineMemberRef(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineImportMember(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: UInt, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineEvent(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetClassLayout(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataEmitImpl).DeleteClassLayout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetFieldMarshal(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataEmitImpl).DeleteFieldMarshal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefinePermissionSet(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetRVA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).GetTokenFromSig(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineModuleRef(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).GetTokenFromTypeSpec(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SaveToMemory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineUserString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataEmitImpl).DeleteToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetMethodProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).SetTypeDefProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).SetEventProps(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).SetPermissionSetProps(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMetaDataEmitImpl).DefinePinvokeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetPinvokeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataEmitImpl).DeletePinvokeMap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineCustomAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetCustomAttributeValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineField(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: UInt, a9: UInt, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineProperty(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineParam(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetFieldProps(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).SetPropertyProps(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetParamProps(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).DefineSecurityAttributeSet(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).ApplyEditAndContinue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: UInt, a10: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).TranslateSigWithScope(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetMethodImplFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMetaDataEmitImpl).SetFieldRVA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).Merge(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMetaDataEmitImpl).MergeEnd() } },
            ))
        }
    }
}

private fun abiIMetaDataEmit2_52(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataEmit2_53(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMetaDataEmit2_54(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMetaDataEmit2_55(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMetaDataEmit2_56(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 56).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMetaDataEmit2_57(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Int, Int, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), address(a5), address(a6))

private fun abiIMetaDataEmit2_58(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataEmit2_59(self: COpaquePointer?): Int = method(self, 59).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMetaDataEmit2(ptr: COpaquePointer) : IMetaDataEmit(ptr) {
    fun DefineMethodSpec(tkParent: UInt, pvSigBlob: CPointer<*>?, cbSigBlob: UInt, pmi: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit2_52(ptr, tkParent, pvSigBlob, cbSigBlob, pmi))
    fun DefineMethodSpec(tkParent: UInt, pvSigBlob: CValuesRef<*>?, cbSigBlob: UInt, pmi: CValuesRef<*>?): Int = memScoped { DefineMethodSpec(tkParent, pvSigBlob?.getPointer(this), cbSigBlob, pmi?.getPointer(this)) }
    fun GetDeltaSaveSize(fSave: Int, pdwSaveSize: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit2_53(ptr, fSave, pdwSaveSize))
    fun GetDeltaSaveSize(fSave: Int, pdwSaveSize: CValuesRef<*>?): Int = memScoped { GetDeltaSaveSize(fSave, pdwSaveSize?.getPointer(this)) }
    fun SaveDelta(szFile: CPointer<*>?, dwSaveFlags: UInt): Int = checkHresult(abiIMetaDataEmit2_54(ptr, szFile, dwSaveFlags))
    fun SaveDelta(szFile: CValuesRef<*>?, dwSaveFlags: UInt): Int = memScoped { SaveDelta(szFile?.getPointer(this), dwSaveFlags) }
    fun SaveDeltaToStream(pIStream: CPointer<*>?, dwSaveFlags: UInt): Int = checkHresult(abiIMetaDataEmit2_55(ptr, pIStream, dwSaveFlags))
    fun SaveDeltaToStream(pIStream: CValuesRef<*>?, dwSaveFlags: UInt): Int = memScoped { SaveDeltaToStream(pIStream?.getPointer(this), dwSaveFlags) }
    fun SaveDeltaToMemory(pbData: CPointer<*>?, cbData: UInt): Int = checkHresult(abiIMetaDataEmit2_56(ptr, pbData, cbData))
    fun SaveDeltaToMemory(pbData: CValuesRef<*>?, cbData: UInt): Int = memScoped { SaveDeltaToMemory(pbData?.getPointer(this), cbData) }
    fun DefineGenericParam(tk: UInt, ulParamSeq: UInt, dwParamFlags: UInt, szname: CPointer<*>?, reserved: UInt, rtkConstraints: CPointer<*>?, pgp: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit2_57(ptr, tk, ulParamSeq, dwParamFlags, szname, reserved, rtkConstraints, pgp))
    fun DefineGenericParam(tk: UInt, ulParamSeq: UInt, dwParamFlags: UInt, szname: CValuesRef<*>?, reserved: UInt, rtkConstraints: CValuesRef<*>?, pgp: CValuesRef<*>?): Int = memScoped { DefineGenericParam(tk, ulParamSeq, dwParamFlags, szname?.getPointer(this), reserved, rtkConstraints?.getPointer(this), pgp?.getPointer(this)) }
    fun SetGenericParamProps(gp: UInt, dwParamFlags: UInt, szName: CPointer<*>?, reserved: UInt, rtkConstraints: CPointer<*>?): Int = checkHresult(abiIMetaDataEmit2_58(ptr, gp, dwParamFlags, szName, reserved, rtkConstraints))
    fun SetGenericParamProps(gp: UInt, dwParamFlags: UInt, szName: CValuesRef<*>?, reserved: UInt, rtkConstraints: CValuesRef<*>?): Int = memScoped { SetGenericParamProps(gp, dwParamFlags, szName?.getPointer(this), reserved, rtkConstraints?.getPointer(this)) }
    fun ResetENCLog(): Int = checkHresult(abiIMetaDataEmit2_59(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5dd9950u, 0xf693u, 0x42e6u, 0x830e7b833e8146a9uL)
    }
}

interface IMetaDataEmit2Impl : IMetaDataEmitImpl {
    fun DefineMethodSpec(tkParent: UInt, pvSigBlob: COpaquePointer?, cbSigBlob: UInt, pmi: COpaquePointer?): Int
    fun GetDeltaSaveSize(fSave: Int, pdwSaveSize: COpaquePointer?): Int
    fun SaveDelta(szFile: COpaquePointer?, dwSaveFlags: UInt): Int
    fun SaveDeltaToStream(pIStream: COpaquePointer?, dwSaveFlags: UInt): Int
    fun SaveDeltaToMemory(pbData: COpaquePointer?, cbData: UInt): Int
    fun DefineGenericParam(tk: UInt, ulParamSeq: UInt, dwParamFlags: UInt, szname: COpaquePointer?, reserved: UInt, rtkConstraints: COpaquePointer?, pgp: COpaquePointer?): Int
    fun SetGenericParamProps(gp: UInt, dwParamFlags: UInt, szName: COpaquePointer?, reserved: UInt, rtkConstraints: COpaquePointer?): Int
    fun ResetENCLog(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf5dd9950u, 0xf693u, 0x42e6u, 0x830e7b833e8146a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf5dd9950u, 0xf693u, 0x42e6u, 0x830e7b833e8146a9uL), guidOf(0xba3fee4cu, 0xecb9u, 0x4e41u, 0x83b7183fa41cd859uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).SetModuleProps(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).Save(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SaveToStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).GetSaveSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineTypeDef(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineNestedType(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).SetHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineMethod(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).DefineMethodImpl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineTypeRefByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineImportType(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineMemberRef(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineImportMember(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: UInt, a5: UInt, a6: UInt, a7: COpaquePointer?, a8: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineEvent(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetClassLayout(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).DeleteClassLayout(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetFieldMarshal(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).DeleteFieldMarshal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefinePermissionSet(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetRVA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).GetTokenFromSig(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineModuleRef(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetParent(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).GetTokenFromTypeSpec(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SaveToMemory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineUserString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).DeleteToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetMethodProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).SetTypeDefProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: UInt, a4: UInt, a5: UInt, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).SetEventProps(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).SetPermissionSetProps(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).DefinePinvokeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetPinvokeMap(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).DeletePinvokeMap(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineCustomAttribute(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetCustomAttributeValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineField(a0, a1, a2, a3, a4, a5, a6, a7, a8) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: COpaquePointer?, a7: UInt, a8: UInt, a9: UInt, a10: COpaquePointer?, a11: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineProperty(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: UInt, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineParam(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetFieldProps(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: UInt, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).SetPropertyProps(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer?, a5: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetParamProps(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineSecurityAttributeSet(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).ApplyEditAndContinue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: UInt, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: UInt, a10: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).TranslateSigWithScope(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetMethodImplFlags(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SetFieldRVA(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).Merge(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).MergeEnd() } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineMethodSpec(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).GetDeltaSaveSize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SaveDelta(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SaveDeltaToStream(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataEmit2Impl).SaveDeltaToMemory(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).DefineGenericParam(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).SetGenericParamProps(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMetaDataEmit2Impl).ResetENCLog() } },
            ))
        }
    }
}

private fun abiIMetaDataError_3(self: COpaquePointer?, a0: Int, a1: UInt): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1.toInt())

open class IMetaDataError(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnError(hrError: Int, token: UInt): Int = checkHresult(abiIMetaDataError_3(ptr, hrError, token))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b09c19uL)
    }
}

interface IMetaDataErrorImpl {
    fun OnError(hrError: Int, token: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b09c19uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb81ff171u, 0x20f3u, 0x11d2u, 0x8dcc00a0c9b09c19uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Int, a1: UInt -> implemented(self) { (it as IMetaDataErrorImpl).OnError(a0, a1) } },
            ))
        }
    }
}

private fun abiIMetaDataFilter_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMetaDataFilter_4(self: COpaquePointer?, a0: UInt): Int = method(self, 4).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMetaDataFilter_5(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMetaDataFilter(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun UnmarkAll(): Int = checkHresult(abiIMetaDataFilter_3(ptr))
    fun MarkToken(tk: UInt): Int = checkHresult(abiIMetaDataFilter_4(ptr, tk))
    fun IsTokenMarked(tk: UInt, pIsMarked: CPointer<*>?): Int = checkHresult(abiIMetaDataFilter_5(ptr, tk, pIsMarked))
    fun IsTokenMarked(tk: UInt, pIsMarked: CValuesRef<*>?): Int = memScoped { IsTokenMarked(tk, pIsMarked?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0e80dd1u, 0x12d4u, 0x11d3u, 0xb39d00c04ff81795uL)
    }
}

interface IMetaDataFilterImpl {
    fun UnmarkAll(): Int
    fun MarkToken(tk: UInt): Int
    fun IsTokenMarked(tk: UInt, pIsMarked: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd0e80dd1u, 0x12d4u, 0x11d3u, 0xb39d00c04ff81795uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd0e80dd1u, 0x12d4u, 0x11d3u, 0xb39d00c04ff81795uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMetaDataFilterImpl).UnmarkAll() } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataFilterImpl).MarkToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataFilterImpl).IsTokenMarked(a0, a1) } },
            ))
        }
    }
}

private fun abiIMetaDataImport_3(self: COpaquePointer?, a0: CPointer<*>?): Unit = method(self, 3).toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(self), address(a0))

private fun abiIMetaDataImport_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMetaDataImport_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMetaDataImport_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataImport_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataImport_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMetaDataImport_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIMetaDataImport_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMetaDataImport_12(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3), address(a4), address(a5))

private fun abiIMetaDataImport_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMetaDataImport_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIMetaDataImport_16(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_17(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIMetaDataImport_18(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_19(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIMetaDataImport_20(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_21(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIMetaDataImport_22(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_23(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_24(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3), a4.toInt(), address(a5))

private fun abiIMetaDataImport_25(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIMetaDataImport_26(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_27(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_28(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_29(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_30(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9))

private fun abiIMetaDataImport_31(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6))

private fun abiIMetaDataImport_32(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_33(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_34(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: UInt, a12: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10), a11.toInt(), address(a12))

private fun abiIMetaDataImport_35(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport_36(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMetaDataImport_37(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIMetaDataImport_38(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMetaDataImport_39(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMetaDataImport_40(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIMetaDataImport_41(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMetaDataImport_42(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 42).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataImport_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataImport_44(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMetaDataImport_45(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMetaDataImport_46(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataImport_47(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataImport_48(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIMetaDataImport_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataImport_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataImport_51(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3))

private fun abiIMetaDataImport_52(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMetaDataImport_53(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3), a4.toInt(), address(a5))

private fun abiIMetaDataImport_54(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4))

private fun abiIMetaDataImport_55(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMetaDataImport_56(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?, a12: CPointer<*>?): Int = method(self, 56).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10), address(a11), address(a12))

private fun abiIMetaDataImport_57(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10))

private fun abiIMetaDataImport_58(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?, a10: CPointer<*>?, a11: CPointer<*>?, a12: CPointer<*>?, a13: CPointer<*>?, a14: UInt, a15: CPointer<*>?): Int = method(self, 58).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long, Long, Long, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4), address(a5), address(a6), address(a7), address(a8), address(a9), address(a10), address(a11), address(a12), address(a13), a14.toInt(), address(a15))

private fun abiIMetaDataImport_59(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?, a6: CPointer<*>?, a7: CPointer<*>?, a8: CPointer<*>?, a9: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Int, Long, Long, Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), a4.toInt(), address(a5), address(a6), address(a7), address(a8), address(a9))

private fun abiIMetaDataImport_60(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIMetaDataImport_61(self: COpaquePointer?, a0: UInt): Int = method(self, 61).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMetaDataImport_62(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMetaDataImport_63(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 63).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMetaDataImport_64(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 64).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMetaDataImport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun CloseEnum(hEnum: CPointer<*>?): Unit = abiIMetaDataImport_3(ptr, hEnum)
    fun CloseEnum(hEnum: CValuesRef<*>?): Unit = memScoped { CloseEnum(hEnum?.getPointer(this)) }
    fun CountEnum(hEnum: CPointer<*>?, pulCount: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_4(ptr, hEnum, pulCount))
    fun CountEnum(hEnum: CValuesRef<*>?, pulCount: CValuesRef<*>?): Int = memScoped { CountEnum(hEnum?.getPointer(this), pulCount?.getPointer(this)) }
    fun ResetEnum(hEnum: CPointer<*>?, ulPos: UInt): Int = checkHresult(abiIMetaDataImport_5(ptr, hEnum, ulPos))
    fun ResetEnum(hEnum: CValuesRef<*>?, ulPos: UInt): Int = memScoped { ResetEnum(hEnum?.getPointer(this), ulPos) }
    fun EnumTypeDefs(phEnum: CPointer<*>?, rTypeDefs: CPointer<*>?, cMax: UInt, pcTypeDefs: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_6(ptr, phEnum, rTypeDefs, cMax, pcTypeDefs))
    fun EnumTypeDefs(phEnum: CValuesRef<*>?, rTypeDefs: CValuesRef<*>?, cMax: UInt, pcTypeDefs: CValuesRef<*>?): Int = memScoped { EnumTypeDefs(phEnum?.getPointer(this), rTypeDefs?.getPointer(this), cMax, pcTypeDefs?.getPointer(this)) }
    fun EnumInterfaceImpls(phEnum: CPointer<*>?, td: UInt, rImpls: CPointer<*>?, cMax: UInt, pcImpls: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_7(ptr, phEnum, td, rImpls, cMax, pcImpls))
    fun EnumInterfaceImpls(phEnum: CValuesRef<*>?, td: UInt, rImpls: CValuesRef<*>?, cMax: UInt, pcImpls: CValuesRef<*>?): Int = memScoped { EnumInterfaceImpls(phEnum?.getPointer(this), td, rImpls?.getPointer(this), cMax, pcImpls?.getPointer(this)) }
    fun EnumTypeRefs(phEnum: CPointer<*>?, rTypeRefs: CPointer<*>?, cMax: UInt, pcTypeRefs: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_8(ptr, phEnum, rTypeRefs, cMax, pcTypeRefs))
    fun EnumTypeRefs(phEnum: CValuesRef<*>?, rTypeRefs: CValuesRef<*>?, cMax: UInt, pcTypeRefs: CValuesRef<*>?): Int = memScoped { EnumTypeRefs(phEnum?.getPointer(this), rTypeRefs?.getPointer(this), cMax, pcTypeRefs?.getPointer(this)) }
    fun FindTypeDefByName(szTypeDef: CPointer<*>?, tkEnclosingClass: UInt, ptd: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_9(ptr, szTypeDef, tkEnclosingClass, ptd))
    fun FindTypeDefByName(szTypeDef: CValuesRef<*>?, tkEnclosingClass: UInt, ptd: CValuesRef<*>?): Int = memScoped { FindTypeDefByName(szTypeDef?.getPointer(this), tkEnclosingClass, ptd?.getPointer(this)) }
    fun GetScopeProps(szName: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?, pmvid: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_10(ptr, szName, cchName, pchName, pmvid))
    fun GetScopeProps(szName: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?, pmvid: CValuesRef<*>?): Int = memScoped { GetScopeProps(szName?.getPointer(this), cchName, pchName?.getPointer(this), pmvid?.getPointer(this)) }
    fun GetModuleFromScope(pmd: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_11(ptr, pmd))
    fun GetModuleFromScope(pmd: CValuesRef<*>?): Int = memScoped { GetModuleFromScope(pmd?.getPointer(this)) }
    fun GetTypeDefProps(td: UInt, szTypeDef: CPointer<*>?, cchTypeDef: UInt, pchTypeDef: CPointer<*>?, pdwTypeDefFlags: CPointer<*>?, ptkExtends: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_12(ptr, td, szTypeDef, cchTypeDef, pchTypeDef, pdwTypeDefFlags, ptkExtends))
    fun GetTypeDefProps(td: UInt, szTypeDef: CValuesRef<*>?, cchTypeDef: UInt, pchTypeDef: CValuesRef<*>?, pdwTypeDefFlags: CValuesRef<*>?, ptkExtends: CValuesRef<*>?): Int = memScoped { GetTypeDefProps(td, szTypeDef?.getPointer(this), cchTypeDef, pchTypeDef?.getPointer(this), pdwTypeDefFlags?.getPointer(this), ptkExtends?.getPointer(this)) }
    fun GetInterfaceImplProps(iiImpl: UInt, pClass: CPointer<*>?, ptkIface: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_13(ptr, iiImpl, pClass, ptkIface))
    fun GetInterfaceImplProps(iiImpl: UInt, pClass: CValuesRef<*>?, ptkIface: CValuesRef<*>?): Int = memScoped { GetInterfaceImplProps(iiImpl, pClass?.getPointer(this), ptkIface?.getPointer(this)) }
    fun GetTypeRefProps(tr: UInt, ptkResolutionScope: CPointer<*>?, szName: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_14(ptr, tr, ptkResolutionScope, szName, cchName, pchName))
    fun GetTypeRefProps(tr: UInt, ptkResolutionScope: CValuesRef<*>?, szName: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?): Int = memScoped { GetTypeRefProps(tr, ptkResolutionScope?.getPointer(this), szName?.getPointer(this), cchName, pchName?.getPointer(this)) }
    fun ResolveTypeRef(tr: UInt, riid: CPointer<*>?, ppIScope: CPointer<*>?, ptd: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_15(ptr, tr, riid, ppIScope, ptd))
    fun ResolveTypeRef(tr: UInt, riid: CValuesRef<*>?, ppIScope: CValuesRef<*>?, ptd: CValuesRef<*>?): Int = memScoped { ResolveTypeRef(tr, riid?.getPointer(this), ppIScope?.getPointer(this), ptd?.getPointer(this)) }
    fun EnumMembers(phEnum: CPointer<*>?, cl: UInt, rMembers: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_16(ptr, phEnum, cl, rMembers, cMax, pcTokens))
    fun EnumMembers(phEnum: CValuesRef<*>?, cl: UInt, rMembers: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumMembers(phEnum?.getPointer(this), cl, rMembers?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumMembersWithName(phEnum: CPointer<*>?, cl: UInt, szName: CPointer<*>?, rMembers: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_17(ptr, phEnum, cl, szName, rMembers, cMax, pcTokens))
    fun EnumMembersWithName(phEnum: CValuesRef<*>?, cl: UInt, szName: CValuesRef<*>?, rMembers: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumMembersWithName(phEnum?.getPointer(this), cl, szName?.getPointer(this), rMembers?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumMethods(phEnum: CPointer<*>?, cl: UInt, rMethods: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_18(ptr, phEnum, cl, rMethods, cMax, pcTokens))
    fun EnumMethods(phEnum: CValuesRef<*>?, cl: UInt, rMethods: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumMethods(phEnum?.getPointer(this), cl, rMethods?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumMethodsWithName(phEnum: CPointer<*>?, cl: UInt, szName: CPointer<*>?, rMethods: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_19(ptr, phEnum, cl, szName, rMethods, cMax, pcTokens))
    fun EnumMethodsWithName(phEnum: CValuesRef<*>?, cl: UInt, szName: CValuesRef<*>?, rMethods: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumMethodsWithName(phEnum?.getPointer(this), cl, szName?.getPointer(this), rMethods?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumFields(phEnum: CPointer<*>?, cl: UInt, rFields: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_20(ptr, phEnum, cl, rFields, cMax, pcTokens))
    fun EnumFields(phEnum: CValuesRef<*>?, cl: UInt, rFields: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumFields(phEnum?.getPointer(this), cl, rFields?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumFieldsWithName(phEnum: CPointer<*>?, cl: UInt, szName: CPointer<*>?, rFields: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_21(ptr, phEnum, cl, szName, rFields, cMax, pcTokens))
    fun EnumFieldsWithName(phEnum: CValuesRef<*>?, cl: UInt, szName: CValuesRef<*>?, rFields: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumFieldsWithName(phEnum?.getPointer(this), cl, szName?.getPointer(this), rFields?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumParams(phEnum: CPointer<*>?, mb: UInt, rParams: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_22(ptr, phEnum, mb, rParams, cMax, pcTokens))
    fun EnumParams(phEnum: CValuesRef<*>?, mb: UInt, rParams: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumParams(phEnum?.getPointer(this), mb, rParams?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumMemberRefs(phEnum: CPointer<*>?, tkParent: UInt, rMemberRefs: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_23(ptr, phEnum, tkParent, rMemberRefs, cMax, pcTokens))
    fun EnumMemberRefs(phEnum: CValuesRef<*>?, tkParent: UInt, rMemberRefs: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumMemberRefs(phEnum?.getPointer(this), tkParent, rMemberRefs?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumMethodImpls(phEnum: CPointer<*>?, td: UInt, rMethodBody: CPointer<*>?, rMethodDecl: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_24(ptr, phEnum, td, rMethodBody, rMethodDecl, cMax, pcTokens))
    fun EnumMethodImpls(phEnum: CValuesRef<*>?, td: UInt, rMethodBody: CValuesRef<*>?, rMethodDecl: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumMethodImpls(phEnum?.getPointer(this), td, rMethodBody?.getPointer(this), rMethodDecl?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun EnumPermissionSets(phEnum: CPointer<*>?, tk: UInt, dwActions: UInt, rPermission: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_25(ptr, phEnum, tk, dwActions, rPermission, cMax, pcTokens))
    fun EnumPermissionSets(phEnum: CValuesRef<*>?, tk: UInt, dwActions: UInt, rPermission: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumPermissionSets(phEnum?.getPointer(this), tk, dwActions, rPermission?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun FindMember(td: UInt, szName: CPointer<*>?, pvSigBlob: CPointer<*>?, cbSigBlob: UInt, pmb: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_26(ptr, td, szName, pvSigBlob, cbSigBlob, pmb))
    fun FindMember(td: UInt, szName: CValuesRef<*>?, pvSigBlob: CValuesRef<*>?, cbSigBlob: UInt, pmb: CValuesRef<*>?): Int = memScoped { FindMember(td, szName?.getPointer(this), pvSigBlob?.getPointer(this), cbSigBlob, pmb?.getPointer(this)) }
    fun FindMethod(td: UInt, szName: CPointer<*>?, pvSigBlob: CPointer<*>?, cbSigBlob: UInt, pmb: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_27(ptr, td, szName, pvSigBlob, cbSigBlob, pmb))
    fun FindMethod(td: UInt, szName: CValuesRef<*>?, pvSigBlob: CValuesRef<*>?, cbSigBlob: UInt, pmb: CValuesRef<*>?): Int = memScoped { FindMethod(td, szName?.getPointer(this), pvSigBlob?.getPointer(this), cbSigBlob, pmb?.getPointer(this)) }
    fun FindField(td: UInt, szName: CPointer<*>?, pvSigBlob: CPointer<*>?, cbSigBlob: UInt, pmb: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_28(ptr, td, szName, pvSigBlob, cbSigBlob, pmb))
    fun FindField(td: UInt, szName: CValuesRef<*>?, pvSigBlob: CValuesRef<*>?, cbSigBlob: UInt, pmb: CValuesRef<*>?): Int = memScoped { FindField(td, szName?.getPointer(this), pvSigBlob?.getPointer(this), cbSigBlob, pmb?.getPointer(this)) }
    fun FindMemberRef(td: UInt, szName: CPointer<*>?, pvSigBlob: CPointer<*>?, cbSigBlob: UInt, pmr: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_29(ptr, td, szName, pvSigBlob, cbSigBlob, pmr))
    fun FindMemberRef(td: UInt, szName: CValuesRef<*>?, pvSigBlob: CValuesRef<*>?, cbSigBlob: UInt, pmr: CValuesRef<*>?): Int = memScoped { FindMemberRef(td, szName?.getPointer(this), pvSigBlob?.getPointer(this), cbSigBlob, pmr?.getPointer(this)) }
    fun GetMethodProps(mb: UInt, pClass: CPointer<*>?, szMethod: CPointer<*>?, cchMethod: UInt, pchMethod: CPointer<*>?, pdwAttr: CPointer<*>?, ppvSigBlob: CPointer<*>?, pcbSigBlob: CPointer<*>?, pulCodeRVA: CPointer<*>?, pdwImplFlags: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_30(ptr, mb, pClass, szMethod, cchMethod, pchMethod, pdwAttr, ppvSigBlob, pcbSigBlob, pulCodeRVA, pdwImplFlags))
    fun GetMethodProps(mb: UInt, pClass: CValuesRef<*>?, szMethod: CValuesRef<*>?, cchMethod: UInt, pchMethod: CValuesRef<*>?, pdwAttr: CValuesRef<*>?, ppvSigBlob: CValuesRef<*>?, pcbSigBlob: CValuesRef<*>?, pulCodeRVA: CValuesRef<*>?, pdwImplFlags: CValuesRef<*>?): Int = memScoped { GetMethodProps(mb, pClass?.getPointer(this), szMethod?.getPointer(this), cchMethod, pchMethod?.getPointer(this), pdwAttr?.getPointer(this), ppvSigBlob?.getPointer(this), pcbSigBlob?.getPointer(this), pulCodeRVA?.getPointer(this), pdwImplFlags?.getPointer(this)) }
    fun GetMemberRefProps(mr: UInt, ptk: CPointer<*>?, szMember: CPointer<*>?, cchMember: UInt, pchMember: CPointer<*>?, ppvSigBlob: CPointer<*>?, pbSig: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_31(ptr, mr, ptk, szMember, cchMember, pchMember, ppvSigBlob, pbSig))
    fun GetMemberRefProps(mr: UInt, ptk: CValuesRef<*>?, szMember: CValuesRef<*>?, cchMember: UInt, pchMember: CValuesRef<*>?, ppvSigBlob: CValuesRef<*>?, pbSig: CValuesRef<*>?): Int = memScoped { GetMemberRefProps(mr, ptk?.getPointer(this), szMember?.getPointer(this), cchMember, pchMember?.getPointer(this), ppvSigBlob?.getPointer(this), pbSig?.getPointer(this)) }
    fun EnumProperties(phEnum: CPointer<*>?, td: UInt, rProperties: CPointer<*>?, cMax: UInt, pcProperties: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_32(ptr, phEnum, td, rProperties, cMax, pcProperties))
    fun EnumProperties(phEnum: CValuesRef<*>?, td: UInt, rProperties: CValuesRef<*>?, cMax: UInt, pcProperties: CValuesRef<*>?): Int = memScoped { EnumProperties(phEnum?.getPointer(this), td, rProperties?.getPointer(this), cMax, pcProperties?.getPointer(this)) }
    fun EnumEvents(phEnum: CPointer<*>?, td: UInt, rEvents: CPointer<*>?, cMax: UInt, pcEvents: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_33(ptr, phEnum, td, rEvents, cMax, pcEvents))
    fun EnumEvents(phEnum: CValuesRef<*>?, td: UInt, rEvents: CValuesRef<*>?, cMax: UInt, pcEvents: CValuesRef<*>?): Int = memScoped { EnumEvents(phEnum?.getPointer(this), td, rEvents?.getPointer(this), cMax, pcEvents?.getPointer(this)) }
    fun GetEventProps(ev: UInt, pClass: CPointer<*>?, szEvent: CPointer<*>?, cchEvent: UInt, pchEvent: CPointer<*>?, pdwEventFlags: CPointer<*>?, ptkEventType: CPointer<*>?, pmdAddOn: CPointer<*>?, pmdRemoveOn: CPointer<*>?, pmdFire: CPointer<*>?, rmdOtherMethod: CPointer<*>?, cMax: UInt, pcOtherMethod: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_34(ptr, ev, pClass, szEvent, cchEvent, pchEvent, pdwEventFlags, ptkEventType, pmdAddOn, pmdRemoveOn, pmdFire, rmdOtherMethod, cMax, pcOtherMethod))
    fun GetEventProps(ev: UInt, pClass: CValuesRef<*>?, szEvent: CValuesRef<*>?, cchEvent: UInt, pchEvent: CValuesRef<*>?, pdwEventFlags: CValuesRef<*>?, ptkEventType: CValuesRef<*>?, pmdAddOn: CValuesRef<*>?, pmdRemoveOn: CValuesRef<*>?, pmdFire: CValuesRef<*>?, rmdOtherMethod: CValuesRef<*>?, cMax: UInt, pcOtherMethod: CValuesRef<*>?): Int = memScoped { GetEventProps(ev, pClass?.getPointer(this), szEvent?.getPointer(this), cchEvent, pchEvent?.getPointer(this), pdwEventFlags?.getPointer(this), ptkEventType?.getPointer(this), pmdAddOn?.getPointer(this), pmdRemoveOn?.getPointer(this), pmdFire?.getPointer(this), rmdOtherMethod?.getPointer(this), cMax, pcOtherMethod?.getPointer(this)) }
    fun EnumMethodSemantics(phEnum: CPointer<*>?, mb: UInt, rEventProp: CPointer<*>?, cMax: UInt, pcEventProp: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_35(ptr, phEnum, mb, rEventProp, cMax, pcEventProp))
    fun EnumMethodSemantics(phEnum: CValuesRef<*>?, mb: UInt, rEventProp: CValuesRef<*>?, cMax: UInt, pcEventProp: CValuesRef<*>?): Int = memScoped { EnumMethodSemantics(phEnum?.getPointer(this), mb, rEventProp?.getPointer(this), cMax, pcEventProp?.getPointer(this)) }
    fun GetMethodSemantics(mb: UInt, tkEventProp: UInt, pdwSemanticsFlags: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_36(ptr, mb, tkEventProp, pdwSemanticsFlags))
    fun GetMethodSemantics(mb: UInt, tkEventProp: UInt, pdwSemanticsFlags: CValuesRef<*>?): Int = memScoped { GetMethodSemantics(mb, tkEventProp, pdwSemanticsFlags?.getPointer(this)) }
    fun GetClassLayout(td: UInt, pdwPackSize: CPointer<*>?, rFieldOffset: CPointer<*>?, cMax: UInt, pcFieldOffset: CPointer<*>?, pulClassSize: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_37(ptr, td, pdwPackSize, rFieldOffset, cMax, pcFieldOffset, pulClassSize))
    fun GetClassLayout(td: UInt, pdwPackSize: CValuesRef<*>?, rFieldOffset: CValuesRef<*>?, cMax: UInt, pcFieldOffset: CValuesRef<*>?, pulClassSize: CValuesRef<*>?): Int = memScoped { GetClassLayout(td, pdwPackSize?.getPointer(this), rFieldOffset?.getPointer(this), cMax, pcFieldOffset?.getPointer(this), pulClassSize?.getPointer(this)) }
    fun GetFieldMarshal(tk: UInt, ppvNativeType: CPointer<*>?, pcbNativeType: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_38(ptr, tk, ppvNativeType, pcbNativeType))
    fun GetFieldMarshal(tk: UInt, ppvNativeType: CValuesRef<*>?, pcbNativeType: CValuesRef<*>?): Int = memScoped { GetFieldMarshal(tk, ppvNativeType?.getPointer(this), pcbNativeType?.getPointer(this)) }
    fun GetRVA(tk: UInt, pulCodeRVA: CPointer<*>?, pdwImplFlags: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_39(ptr, tk, pulCodeRVA, pdwImplFlags))
    fun GetRVA(tk: UInt, pulCodeRVA: CValuesRef<*>?, pdwImplFlags: CValuesRef<*>?): Int = memScoped { GetRVA(tk, pulCodeRVA?.getPointer(this), pdwImplFlags?.getPointer(this)) }
    fun GetPermissionSetProps(pm: UInt, pdwAction: CPointer<*>?, ppvPermission: CPointer<*>?, pcbPermission: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_40(ptr, pm, pdwAction, ppvPermission, pcbPermission))
    fun GetPermissionSetProps(pm: UInt, pdwAction: CValuesRef<*>?, ppvPermission: CValuesRef<*>?, pcbPermission: CValuesRef<*>?): Int = memScoped { GetPermissionSetProps(pm, pdwAction?.getPointer(this), ppvPermission?.getPointer(this), pcbPermission?.getPointer(this)) }
    fun GetSigFromToken(mdSig: UInt, ppvSig: CPointer<*>?, pcbSig: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_41(ptr, mdSig, ppvSig, pcbSig))
    fun GetSigFromToken(mdSig: UInt, ppvSig: CValuesRef<*>?, pcbSig: CValuesRef<*>?): Int = memScoped { GetSigFromToken(mdSig, ppvSig?.getPointer(this), pcbSig?.getPointer(this)) }
    fun GetModuleRefProps(mur: UInt, szName: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_42(ptr, mur, szName, cchName, pchName))
    fun GetModuleRefProps(mur: UInt, szName: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?): Int = memScoped { GetModuleRefProps(mur, szName?.getPointer(this), cchName, pchName?.getPointer(this)) }
    fun EnumModuleRefs(phEnum: CPointer<*>?, rModuleRefs: CPointer<*>?, cmax: UInt, pcModuleRefs: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_43(ptr, phEnum, rModuleRefs, cmax, pcModuleRefs))
    fun EnumModuleRefs(phEnum: CValuesRef<*>?, rModuleRefs: CValuesRef<*>?, cmax: UInt, pcModuleRefs: CValuesRef<*>?): Int = memScoped { EnumModuleRefs(phEnum?.getPointer(this), rModuleRefs?.getPointer(this), cmax, pcModuleRefs?.getPointer(this)) }
    fun GetTypeSpecFromToken(typespec: UInt, ppvSig: CPointer<*>?, pcbSig: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_44(ptr, typespec, ppvSig, pcbSig))
    fun GetTypeSpecFromToken(typespec: UInt, ppvSig: CValuesRef<*>?, pcbSig: CValuesRef<*>?): Int = memScoped { GetTypeSpecFromToken(typespec, ppvSig?.getPointer(this), pcbSig?.getPointer(this)) }
    fun GetNameFromToken(tk: UInt, pszUtf8NamePtr: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_45(ptr, tk, pszUtf8NamePtr))
    fun GetNameFromToken(tk: UInt, pszUtf8NamePtr: CValuesRef<*>?): Int = memScoped { GetNameFromToken(tk, pszUtf8NamePtr?.getPointer(this)) }
    fun EnumUnresolvedMethods(phEnum: CPointer<*>?, rMethods: CPointer<*>?, cMax: UInt, pcTokens: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_46(ptr, phEnum, rMethods, cMax, pcTokens))
    fun EnumUnresolvedMethods(phEnum: CValuesRef<*>?, rMethods: CValuesRef<*>?, cMax: UInt, pcTokens: CValuesRef<*>?): Int = memScoped { EnumUnresolvedMethods(phEnum?.getPointer(this), rMethods?.getPointer(this), cMax, pcTokens?.getPointer(this)) }
    fun GetUserString(stk: UInt, szString: CPointer<*>?, cchString: UInt, pchString: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_47(ptr, stk, szString, cchString, pchString))
    fun GetUserString(stk: UInt, szString: CValuesRef<*>?, cchString: UInt, pchString: CValuesRef<*>?): Int = memScoped { GetUserString(stk, szString?.getPointer(this), cchString, pchString?.getPointer(this)) }
    fun GetPinvokeMap(tk: UInt, pdwMappingFlags: CPointer<*>?, szImportName: CPointer<*>?, cchImportName: UInt, pchImportName: CPointer<*>?, pmrImportDLL: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_48(ptr, tk, pdwMappingFlags, szImportName, cchImportName, pchImportName, pmrImportDLL))
    fun GetPinvokeMap(tk: UInt, pdwMappingFlags: CValuesRef<*>?, szImportName: CValuesRef<*>?, cchImportName: UInt, pchImportName: CValuesRef<*>?, pmrImportDLL: CValuesRef<*>?): Int = memScoped { GetPinvokeMap(tk, pdwMappingFlags?.getPointer(this), szImportName?.getPointer(this), cchImportName, pchImportName?.getPointer(this), pmrImportDLL?.getPointer(this)) }
    fun EnumSignatures(phEnum: CPointer<*>?, rSignatures: CPointer<*>?, cmax: UInt, pcSignatures: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_49(ptr, phEnum, rSignatures, cmax, pcSignatures))
    fun EnumSignatures(phEnum: CValuesRef<*>?, rSignatures: CValuesRef<*>?, cmax: UInt, pcSignatures: CValuesRef<*>?): Int = memScoped { EnumSignatures(phEnum?.getPointer(this), rSignatures?.getPointer(this), cmax, pcSignatures?.getPointer(this)) }
    fun EnumTypeSpecs(phEnum: CPointer<*>?, rTypeSpecs: CPointer<*>?, cmax: UInt, pcTypeSpecs: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_50(ptr, phEnum, rTypeSpecs, cmax, pcTypeSpecs))
    fun EnumTypeSpecs(phEnum: CValuesRef<*>?, rTypeSpecs: CValuesRef<*>?, cmax: UInt, pcTypeSpecs: CValuesRef<*>?): Int = memScoped { EnumTypeSpecs(phEnum?.getPointer(this), rTypeSpecs?.getPointer(this), cmax, pcTypeSpecs?.getPointer(this)) }
    fun EnumUserStrings(phEnum: CPointer<*>?, rStrings: CPointer<*>?, cmax: UInt, pcStrings: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_51(ptr, phEnum, rStrings, cmax, pcStrings))
    fun EnumUserStrings(phEnum: CValuesRef<*>?, rStrings: CValuesRef<*>?, cmax: UInt, pcStrings: CValuesRef<*>?): Int = memScoped { EnumUserStrings(phEnum?.getPointer(this), rStrings?.getPointer(this), cmax, pcStrings?.getPointer(this)) }
    fun GetParamForMethodIndex(md: UInt, ulParamSeq: UInt, ppd: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_52(ptr, md, ulParamSeq, ppd))
    fun GetParamForMethodIndex(md: UInt, ulParamSeq: UInt, ppd: CValuesRef<*>?): Int = memScoped { GetParamForMethodIndex(md, ulParamSeq, ppd?.getPointer(this)) }
    fun EnumCustomAttributes(phEnum: CPointer<*>?, tk: UInt, tkType: UInt, rCustomAttributes: CPointer<*>?, cMax: UInt, pcCustomAttributes: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_53(ptr, phEnum, tk, tkType, rCustomAttributes, cMax, pcCustomAttributes))
    fun EnumCustomAttributes(phEnum: CValuesRef<*>?, tk: UInt, tkType: UInt, rCustomAttributes: CValuesRef<*>?, cMax: UInt, pcCustomAttributes: CValuesRef<*>?): Int = memScoped { EnumCustomAttributes(phEnum?.getPointer(this), tk, tkType, rCustomAttributes?.getPointer(this), cMax, pcCustomAttributes?.getPointer(this)) }
    fun GetCustomAttributeProps(cv: UInt, ptkObj: CPointer<*>?, ptkType: CPointer<*>?, ppBlob: CPointer<*>?, pcbSize: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_54(ptr, cv, ptkObj, ptkType, ppBlob, pcbSize))
    fun GetCustomAttributeProps(cv: UInt, ptkObj: CValuesRef<*>?, ptkType: CValuesRef<*>?, ppBlob: CValuesRef<*>?, pcbSize: CValuesRef<*>?): Int = memScoped { GetCustomAttributeProps(cv, ptkObj?.getPointer(this), ptkType?.getPointer(this), ppBlob?.getPointer(this), pcbSize?.getPointer(this)) }
    fun FindTypeRef(tkResolutionScope: UInt, szName: CPointer<*>?, ptr0: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_55(ptr, tkResolutionScope, szName, ptr0))
    fun FindTypeRef(tkResolutionScope: UInt, szName: CValuesRef<*>?, ptr0: CValuesRef<*>?): Int = memScoped { FindTypeRef(tkResolutionScope, szName?.getPointer(this), ptr0?.getPointer(this)) }
    fun GetMemberProps(mb: UInt, pClass: CPointer<*>?, szMember: CPointer<*>?, cchMember: UInt, pchMember: CPointer<*>?, pdwAttr: CPointer<*>?, ppvSigBlob: CPointer<*>?, pcbSigBlob: CPointer<*>?, pulCodeRVA: CPointer<*>?, pdwImplFlags: CPointer<*>?, pdwCPlusTypeFlag: CPointer<*>?, ppValue: CPointer<*>?, pcchValue: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_56(ptr, mb, pClass, szMember, cchMember, pchMember, pdwAttr, ppvSigBlob, pcbSigBlob, pulCodeRVA, pdwImplFlags, pdwCPlusTypeFlag, ppValue, pcchValue))
    fun GetMemberProps(mb: UInt, pClass: CValuesRef<*>?, szMember: CValuesRef<*>?, cchMember: UInt, pchMember: CValuesRef<*>?, pdwAttr: CValuesRef<*>?, ppvSigBlob: CValuesRef<*>?, pcbSigBlob: CValuesRef<*>?, pulCodeRVA: CValuesRef<*>?, pdwImplFlags: CValuesRef<*>?, pdwCPlusTypeFlag: CValuesRef<*>?, ppValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): Int = memScoped { GetMemberProps(mb, pClass?.getPointer(this), szMember?.getPointer(this), cchMember, pchMember?.getPointer(this), pdwAttr?.getPointer(this), ppvSigBlob?.getPointer(this), pcbSigBlob?.getPointer(this), pulCodeRVA?.getPointer(this), pdwImplFlags?.getPointer(this), pdwCPlusTypeFlag?.getPointer(this), ppValue?.getPointer(this), pcchValue?.getPointer(this)) }
    fun GetFieldProps(mb: UInt, pClass: CPointer<*>?, szField: CPointer<*>?, cchField: UInt, pchField: CPointer<*>?, pdwAttr: CPointer<*>?, ppvSigBlob: CPointer<*>?, pcbSigBlob: CPointer<*>?, pdwCPlusTypeFlag: CPointer<*>?, ppValue: CPointer<*>?, pcchValue: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_57(ptr, mb, pClass, szField, cchField, pchField, pdwAttr, ppvSigBlob, pcbSigBlob, pdwCPlusTypeFlag, ppValue, pcchValue))
    fun GetFieldProps(mb: UInt, pClass: CValuesRef<*>?, szField: CValuesRef<*>?, cchField: UInt, pchField: CValuesRef<*>?, pdwAttr: CValuesRef<*>?, ppvSigBlob: CValuesRef<*>?, pcbSigBlob: CValuesRef<*>?, pdwCPlusTypeFlag: CValuesRef<*>?, ppValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): Int = memScoped { GetFieldProps(mb, pClass?.getPointer(this), szField?.getPointer(this), cchField, pchField?.getPointer(this), pdwAttr?.getPointer(this), ppvSigBlob?.getPointer(this), pcbSigBlob?.getPointer(this), pdwCPlusTypeFlag?.getPointer(this), ppValue?.getPointer(this), pcchValue?.getPointer(this)) }
    fun GetPropertyProps(prop: UInt, pClass: CPointer<*>?, szProperty: CPointer<*>?, cchProperty: UInt, pchProperty: CPointer<*>?, pdwPropFlags: CPointer<*>?, ppvSig: CPointer<*>?, pbSig: CPointer<*>?, pdwCPlusTypeFlag: CPointer<*>?, ppDefaultValue: CPointer<*>?, pcchDefaultValue: CPointer<*>?, pmdSetter: CPointer<*>?, pmdGetter: CPointer<*>?, rmdOtherMethod: CPointer<*>?, cMax: UInt, pcOtherMethod: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_58(ptr, prop, pClass, szProperty, cchProperty, pchProperty, pdwPropFlags, ppvSig, pbSig, pdwCPlusTypeFlag, ppDefaultValue, pcchDefaultValue, pmdSetter, pmdGetter, rmdOtherMethod, cMax, pcOtherMethod))
    fun GetPropertyProps(prop: UInt, pClass: CValuesRef<*>?, szProperty: CValuesRef<*>?, cchProperty: UInt, pchProperty: CValuesRef<*>?, pdwPropFlags: CValuesRef<*>?, ppvSig: CValuesRef<*>?, pbSig: CValuesRef<*>?, pdwCPlusTypeFlag: CValuesRef<*>?, ppDefaultValue: CValuesRef<*>?, pcchDefaultValue: CValuesRef<*>?, pmdSetter: CValuesRef<*>?, pmdGetter: CValuesRef<*>?, rmdOtherMethod: CValuesRef<*>?, cMax: UInt, pcOtherMethod: CValuesRef<*>?): Int = memScoped { GetPropertyProps(prop, pClass?.getPointer(this), szProperty?.getPointer(this), cchProperty, pchProperty?.getPointer(this), pdwPropFlags?.getPointer(this), ppvSig?.getPointer(this), pbSig?.getPointer(this), pdwCPlusTypeFlag?.getPointer(this), ppDefaultValue?.getPointer(this), pcchDefaultValue?.getPointer(this), pmdSetter?.getPointer(this), pmdGetter?.getPointer(this), rmdOtherMethod?.getPointer(this), cMax, pcOtherMethod?.getPointer(this)) }
    fun GetParamProps(tk: UInt, pmd: CPointer<*>?, pulSequence: CPointer<*>?, szName: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?, pdwAttr: CPointer<*>?, pdwCPlusTypeFlag: CPointer<*>?, ppValue: CPointer<*>?, pcchValue: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_59(ptr, tk, pmd, pulSequence, szName, cchName, pchName, pdwAttr, pdwCPlusTypeFlag, ppValue, pcchValue))
    fun GetParamProps(tk: UInt, pmd: CValuesRef<*>?, pulSequence: CValuesRef<*>?, szName: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?, pdwAttr: CValuesRef<*>?, pdwCPlusTypeFlag: CValuesRef<*>?, ppValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): Int = memScoped { GetParamProps(tk, pmd?.getPointer(this), pulSequence?.getPointer(this), szName?.getPointer(this), cchName, pchName?.getPointer(this), pdwAttr?.getPointer(this), pdwCPlusTypeFlag?.getPointer(this), ppValue?.getPointer(this), pcchValue?.getPointer(this)) }
    fun GetCustomAttributeByName(tkObj: UInt, szName: CPointer<*>?, ppData: CPointer<*>?, pcbData: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_60(ptr, tkObj, szName, ppData, pcbData))
    fun GetCustomAttributeByName(tkObj: UInt, szName: CValuesRef<*>?, ppData: CValuesRef<*>?, pcbData: CValuesRef<*>?): Int = memScoped { GetCustomAttributeByName(tkObj, szName?.getPointer(this), ppData?.getPointer(this), pcbData?.getPointer(this)) }
    fun IsValidToken(tk: UInt): Int = abiIMetaDataImport_61(ptr, tk)
    fun GetNestedClassProps(tdNestedClass: UInt, ptdEnclosingClass: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_62(ptr, tdNestedClass, ptdEnclosingClass))
    fun GetNestedClassProps(tdNestedClass: UInt, ptdEnclosingClass: CValuesRef<*>?): Int = memScoped { GetNestedClassProps(tdNestedClass, ptdEnclosingClass?.getPointer(this)) }
    fun GetNativeCallConvFromSig(pvSig: CPointer<*>?, cbSig: UInt, pCallConv: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_63(ptr, pvSig, cbSig, pCallConv))
    fun GetNativeCallConvFromSig(pvSig: CValuesRef<*>?, cbSig: UInt, pCallConv: CValuesRef<*>?): Int = memScoped { GetNativeCallConvFromSig(pvSig?.getPointer(this), cbSig, pCallConv?.getPointer(this)) }
    fun IsGlobal(pd: UInt, pbGlobal: CPointer<*>?): Int = checkHresult(abiIMetaDataImport_64(ptr, pd, pbGlobal))
    fun IsGlobal(pd: UInt, pbGlobal: CValuesRef<*>?): Int = memScoped { IsGlobal(pd, pbGlobal?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7dac8207u, 0xd3aeu, 0x4c75u, 0x9b6792801a497d44uL)
    }
}

interface IMetaDataImportImpl {
    fun CountEnum(hEnum: COpaquePointer?, pulCount: COpaquePointer?): Int
    fun ResetEnum(hEnum: COpaquePointer?, ulPos: UInt): Int
    fun EnumTypeDefs(phEnum: COpaquePointer?, rTypeDefs: COpaquePointer?, cMax: UInt, pcTypeDefs: COpaquePointer?): Int
    fun EnumInterfaceImpls(phEnum: COpaquePointer?, td: UInt, rImpls: COpaquePointer?, cMax: UInt, pcImpls: COpaquePointer?): Int
    fun EnumTypeRefs(phEnum: COpaquePointer?, rTypeRefs: COpaquePointer?, cMax: UInt, pcTypeRefs: COpaquePointer?): Int
    fun FindTypeDefByName(szTypeDef: COpaquePointer?, tkEnclosingClass: UInt, ptd: COpaquePointer?): Int
    fun GetScopeProps(szName: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?, pmvid: COpaquePointer?): Int
    fun GetModuleFromScope(pmd: COpaquePointer?): Int
    fun GetTypeDefProps(td: UInt, szTypeDef: COpaquePointer?, cchTypeDef: UInt, pchTypeDef: COpaquePointer?, pdwTypeDefFlags: COpaquePointer?, ptkExtends: COpaquePointer?): Int
    fun GetInterfaceImplProps(iiImpl: UInt, pClass: COpaquePointer?, ptkIface: COpaquePointer?): Int
    fun GetTypeRefProps(tr: UInt, ptkResolutionScope: COpaquePointer?, szName: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?): Int
    fun ResolveTypeRef(tr: UInt, riid: COpaquePointer?, ppIScope: COpaquePointer?, ptd: COpaquePointer?): Int
    fun EnumMembers(phEnum: COpaquePointer?, cl: UInt, rMembers: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumMembersWithName(phEnum: COpaquePointer?, cl: UInt, szName: COpaquePointer?, rMembers: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumMethods(phEnum: COpaquePointer?, cl: UInt, rMethods: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumMethodsWithName(phEnum: COpaquePointer?, cl: UInt, szName: COpaquePointer?, rMethods: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumFields(phEnum: COpaquePointer?, cl: UInt, rFields: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumFieldsWithName(phEnum: COpaquePointer?, cl: UInt, szName: COpaquePointer?, rFields: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumParams(phEnum: COpaquePointer?, mb: UInt, rParams: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumMemberRefs(phEnum: COpaquePointer?, tkParent: UInt, rMemberRefs: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumMethodImpls(phEnum: COpaquePointer?, td: UInt, rMethodBody: COpaquePointer?, rMethodDecl: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun EnumPermissionSets(phEnum: COpaquePointer?, tk: UInt, dwActions: UInt, rPermission: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun FindMember(td: UInt, szName: COpaquePointer?, pvSigBlob: COpaquePointer?, cbSigBlob: UInt, pmb: COpaquePointer?): Int
    fun FindMethod(td: UInt, szName: COpaquePointer?, pvSigBlob: COpaquePointer?, cbSigBlob: UInt, pmb: COpaquePointer?): Int
    fun FindField(td: UInt, szName: COpaquePointer?, pvSigBlob: COpaquePointer?, cbSigBlob: UInt, pmb: COpaquePointer?): Int
    fun FindMemberRef(td: UInt, szName: COpaquePointer?, pvSigBlob: COpaquePointer?, cbSigBlob: UInt, pmr: COpaquePointer?): Int
    fun GetMethodProps(mb: UInt, pClass: COpaquePointer?, szMethod: COpaquePointer?, cchMethod: UInt, pchMethod: COpaquePointer?, pdwAttr: COpaquePointer?, ppvSigBlob: COpaquePointer?, pcbSigBlob: COpaquePointer?, pulCodeRVA: COpaquePointer?, pdwImplFlags: COpaquePointer?): Int
    fun GetMemberRefProps(mr: UInt, ptk: COpaquePointer?, szMember: COpaquePointer?, cchMember: UInt, pchMember: COpaquePointer?, ppvSigBlob: COpaquePointer?, pbSig: COpaquePointer?): Int
    fun EnumProperties(phEnum: COpaquePointer?, td: UInt, rProperties: COpaquePointer?, cMax: UInt, pcProperties: COpaquePointer?): Int
    fun EnumEvents(phEnum: COpaquePointer?, td: UInt, rEvents: COpaquePointer?, cMax: UInt, pcEvents: COpaquePointer?): Int
    fun GetEventProps(ev: UInt, pClass: COpaquePointer?, szEvent: COpaquePointer?, cchEvent: UInt, pchEvent: COpaquePointer?, pdwEventFlags: COpaquePointer?, ptkEventType: COpaquePointer?, pmdAddOn: COpaquePointer?, pmdRemoveOn: COpaquePointer?, pmdFire: COpaquePointer?, rmdOtherMethod: COpaquePointer?, cMax: UInt, pcOtherMethod: COpaquePointer?): Int
    fun EnumMethodSemantics(phEnum: COpaquePointer?, mb: UInt, rEventProp: COpaquePointer?, cMax: UInt, pcEventProp: COpaquePointer?): Int
    fun GetMethodSemantics(mb: UInt, tkEventProp: UInt, pdwSemanticsFlags: COpaquePointer?): Int
    fun GetClassLayout(td: UInt, pdwPackSize: COpaquePointer?, rFieldOffset: COpaquePointer?, cMax: UInt, pcFieldOffset: COpaquePointer?, pulClassSize: COpaquePointer?): Int
    fun GetFieldMarshal(tk: UInt, ppvNativeType: COpaquePointer?, pcbNativeType: COpaquePointer?): Int
    fun GetRVA(tk: UInt, pulCodeRVA: COpaquePointer?, pdwImplFlags: COpaquePointer?): Int
    fun GetPermissionSetProps(pm: UInt, pdwAction: COpaquePointer?, ppvPermission: COpaquePointer?, pcbPermission: COpaquePointer?): Int
    fun GetSigFromToken(mdSig: UInt, ppvSig: COpaquePointer?, pcbSig: COpaquePointer?): Int
    fun GetModuleRefProps(mur: UInt, szName: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?): Int
    fun EnumModuleRefs(phEnum: COpaquePointer?, rModuleRefs: COpaquePointer?, cmax: UInt, pcModuleRefs: COpaquePointer?): Int
    fun GetTypeSpecFromToken(typespec: UInt, ppvSig: COpaquePointer?, pcbSig: COpaquePointer?): Int
    fun GetNameFromToken(tk: UInt, pszUtf8NamePtr: COpaquePointer?): Int
    fun EnumUnresolvedMethods(phEnum: COpaquePointer?, rMethods: COpaquePointer?, cMax: UInt, pcTokens: COpaquePointer?): Int
    fun GetUserString(stk: UInt, szString: COpaquePointer?, cchString: UInt, pchString: COpaquePointer?): Int
    fun GetPinvokeMap(tk: UInt, pdwMappingFlags: COpaquePointer?, szImportName: COpaquePointer?, cchImportName: UInt, pchImportName: COpaquePointer?, pmrImportDLL: COpaquePointer?): Int
    fun EnumSignatures(phEnum: COpaquePointer?, rSignatures: COpaquePointer?, cmax: UInt, pcSignatures: COpaquePointer?): Int
    fun EnumTypeSpecs(phEnum: COpaquePointer?, rTypeSpecs: COpaquePointer?, cmax: UInt, pcTypeSpecs: COpaquePointer?): Int
    fun EnumUserStrings(phEnum: COpaquePointer?, rStrings: COpaquePointer?, cmax: UInt, pcStrings: COpaquePointer?): Int
    fun GetParamForMethodIndex(md: UInt, ulParamSeq: UInt, ppd: COpaquePointer?): Int
    fun EnumCustomAttributes(phEnum: COpaquePointer?, tk: UInt, tkType: UInt, rCustomAttributes: COpaquePointer?, cMax: UInt, pcCustomAttributes: COpaquePointer?): Int
    fun GetCustomAttributeProps(cv: UInt, ptkObj: COpaquePointer?, ptkType: COpaquePointer?, ppBlob: COpaquePointer?, pcbSize: COpaquePointer?): Int
    fun FindTypeRef(tkResolutionScope: UInt, szName: COpaquePointer?, ptr0: COpaquePointer?): Int
    fun GetMemberProps(mb: UInt, pClass: COpaquePointer?, szMember: COpaquePointer?, cchMember: UInt, pchMember: COpaquePointer?, pdwAttr: COpaquePointer?, ppvSigBlob: COpaquePointer?, pcbSigBlob: COpaquePointer?, pulCodeRVA: COpaquePointer?, pdwImplFlags: COpaquePointer?, pdwCPlusTypeFlag: COpaquePointer?, ppValue: COpaquePointer?, pcchValue: COpaquePointer?): Int
    fun GetFieldProps(mb: UInt, pClass: COpaquePointer?, szField: COpaquePointer?, cchField: UInt, pchField: COpaquePointer?, pdwAttr: COpaquePointer?, ppvSigBlob: COpaquePointer?, pcbSigBlob: COpaquePointer?, pdwCPlusTypeFlag: COpaquePointer?, ppValue: COpaquePointer?, pcchValue: COpaquePointer?): Int
    fun GetPropertyProps(prop: UInt, pClass: COpaquePointer?, szProperty: COpaquePointer?, cchProperty: UInt, pchProperty: COpaquePointer?, pdwPropFlags: COpaquePointer?, ppvSig: COpaquePointer?, pbSig: COpaquePointer?, pdwCPlusTypeFlag: COpaquePointer?, ppDefaultValue: COpaquePointer?, pcchDefaultValue: COpaquePointer?, pmdSetter: COpaquePointer?, pmdGetter: COpaquePointer?, rmdOtherMethod: COpaquePointer?, cMax: UInt, pcOtherMethod: COpaquePointer?): Int
    fun GetParamProps(tk: UInt, pmd: COpaquePointer?, pulSequence: COpaquePointer?, szName: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?, pdwAttr: COpaquePointer?, pdwCPlusTypeFlag: COpaquePointer?, ppValue: COpaquePointer?, pcchValue: COpaquePointer?): Int
    fun GetCustomAttributeByName(tkObj: UInt, szName: COpaquePointer?, ppData: COpaquePointer?, pcbData: COpaquePointer?): Int
    fun IsValidToken(tk: UInt): Int
    fun GetNestedClassProps(tdNestedClass: UInt, ptdEnclosingClass: COpaquePointer?): Int
    fun GetNativeCallConvFromSig(pvSig: COpaquePointer?, cbSig: UInt, pCallConv: COpaquePointer?): Int
    fun IsGlobal(pd: UInt, pbGlobal: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7dac8207u, 0xd3aeu, 0x4c75u, 0x9b6792801a497d44uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7dac8207u, 0xd3aeu, 0x4c75u, 0x9b6792801a497d44uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).CountEnum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataImportImpl).ResetEnum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumTypeDefs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumInterfaceImpls(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumTypeRefs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).FindTypeDefByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetScopeProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetModuleFromScope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetTypeDefProps(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetInterfaceImplProps(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetTypeRefProps(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).ResolveTypeRef(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumMembers(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumMembersWithName(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumMethods(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumMethodsWithName(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumFields(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumFieldsWithName(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumParams(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumMemberRefs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumMethodImpls(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumPermissionSets(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).FindMember(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).FindMethod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).FindField(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).FindMemberRef(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetMethodProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetMemberRefProps(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumProperties(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumEvents(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: UInt, a12: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetEventProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumMethodSemantics(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetMethodSemantics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetClassLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetFieldMarshal(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetRVA(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetPermissionSetProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetSigFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetModuleRefProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumModuleRefs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetTypeSpecFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetNameFromToken(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumUnresolvedMethods(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetUserString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetPinvokeMap(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumSignatures(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumTypeSpecs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumUserStrings(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetParamForMethodIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).EnumCustomAttributes(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetCustomAttributeProps(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).FindTypeRef(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer?, a12: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetMemberProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetFieldProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer?, a14: UInt, a15: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetPropertyProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetParamProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetCustomAttributeByName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataImportImpl).IsValidToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetNestedClassProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).GetNativeCallConvFromSig(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataImportImpl).IsGlobal(a0, a1) } },
            ))
        }
    }
}

private fun abiIMetaDataImport2_65(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport2_66(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: UInt, a7: CPointer<*>?): Int = method(self, 66).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5), a6.toInt(), address(a7))

private fun abiIMetaDataImport2_67(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIMetaDataImport2_68(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 68).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIMetaDataImport2_69(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMetaDataImport2_70(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 70).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMetaDataImport2_71(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIMetaDataImport2_72(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 72).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

open class IMetaDataImport2(ptr: COpaquePointer) : IMetaDataImport(ptr) {
    fun EnumGenericParams(phEnum: CPointer<*>?, tk: UInt, rGenericParams: CPointer<*>?, cMax: UInt, pcGenericParams: CPointer<*>?): Int = checkHresult(abiIMetaDataImport2_65(ptr, phEnum, tk, rGenericParams, cMax, pcGenericParams))
    fun EnumGenericParams(phEnum: CValuesRef<*>?, tk: UInt, rGenericParams: CValuesRef<*>?, cMax: UInt, pcGenericParams: CValuesRef<*>?): Int = memScoped { EnumGenericParams(phEnum?.getPointer(this), tk, rGenericParams?.getPointer(this), cMax, pcGenericParams?.getPointer(this)) }
    fun GetGenericParamProps(gp: UInt, pulParamSeq: CPointer<*>?, pdwParamFlags: CPointer<*>?, ptOwner: CPointer<*>?, reserved: CPointer<*>?, wzname: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?): Int = checkHresult(abiIMetaDataImport2_66(ptr, gp, pulParamSeq, pdwParamFlags, ptOwner, reserved, wzname, cchName, pchName))
    fun GetGenericParamProps(gp: UInt, pulParamSeq: CValuesRef<*>?, pdwParamFlags: CValuesRef<*>?, ptOwner: CValuesRef<*>?, reserved: CValuesRef<*>?, wzname: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?): Int = memScoped { GetGenericParamProps(gp, pulParamSeq?.getPointer(this), pdwParamFlags?.getPointer(this), ptOwner?.getPointer(this), reserved?.getPointer(this), wzname?.getPointer(this), cchName, pchName?.getPointer(this)) }
    fun GetMethodSpecProps(mi: UInt, tkParent: CPointer<*>?, ppvSigBlob: CPointer<*>?, pcbSigBlob: CPointer<*>?): Int = checkHresult(abiIMetaDataImport2_67(ptr, mi, tkParent, ppvSigBlob, pcbSigBlob))
    fun GetMethodSpecProps(mi: UInt, tkParent: CValuesRef<*>?, ppvSigBlob: CValuesRef<*>?, pcbSigBlob: CValuesRef<*>?): Int = memScoped { GetMethodSpecProps(mi, tkParent?.getPointer(this), ppvSigBlob?.getPointer(this), pcbSigBlob?.getPointer(this)) }
    fun EnumGenericParamConstraints(phEnum: CPointer<*>?, tk: UInt, rGenericParamConstraints: CPointer<*>?, cMax: UInt, pcGenericParamConstraints: CPointer<*>?): Int = checkHresult(abiIMetaDataImport2_68(ptr, phEnum, tk, rGenericParamConstraints, cMax, pcGenericParamConstraints))
    fun EnumGenericParamConstraints(phEnum: CValuesRef<*>?, tk: UInt, rGenericParamConstraints: CValuesRef<*>?, cMax: UInt, pcGenericParamConstraints: CValuesRef<*>?): Int = memScoped { EnumGenericParamConstraints(phEnum?.getPointer(this), tk, rGenericParamConstraints?.getPointer(this), cMax, pcGenericParamConstraints?.getPointer(this)) }
    fun GetGenericParamConstraintProps(gpc: UInt, ptGenericParam: CPointer<*>?, ptkConstraintType: CPointer<*>?): Int = checkHresult(abiIMetaDataImport2_69(ptr, gpc, ptGenericParam, ptkConstraintType))
    fun GetGenericParamConstraintProps(gpc: UInt, ptGenericParam: CValuesRef<*>?, ptkConstraintType: CValuesRef<*>?): Int = memScoped { GetGenericParamConstraintProps(gpc, ptGenericParam?.getPointer(this), ptkConstraintType?.getPointer(this)) }
    fun GetPEKind(pdwPEKind: CPointer<*>?, pdwMAchine: CPointer<*>?): Int = checkHresult(abiIMetaDataImport2_70(ptr, pdwPEKind, pdwMAchine))
    fun GetPEKind(pdwPEKind: CValuesRef<*>?, pdwMAchine: CValuesRef<*>?): Int = memScoped { GetPEKind(pdwPEKind?.getPointer(this), pdwMAchine?.getPointer(this)) }
    fun GetVersionString(pwzBuf: CPointer<*>?, ccBufSize: UInt, pccBufSize: CPointer<*>?): Int = checkHresult(abiIMetaDataImport2_71(ptr, pwzBuf, ccBufSize, pccBufSize))
    fun GetVersionString(pwzBuf: CValuesRef<*>?, ccBufSize: UInt, pccBufSize: CValuesRef<*>?): Int = memScoped { GetVersionString(pwzBuf?.getPointer(this), ccBufSize, pccBufSize?.getPointer(this)) }
    fun EnumMethodSpecs(phEnum: CPointer<*>?, tk: UInt, rMethodSpecs: CPointer<*>?, cMax: UInt, pcMethodSpecs: CPointer<*>?): Int = checkHresult(abiIMetaDataImport2_72(ptr, phEnum, tk, rMethodSpecs, cMax, pcMethodSpecs))
    fun EnumMethodSpecs(phEnum: CValuesRef<*>?, tk: UInt, rMethodSpecs: CValuesRef<*>?, cMax: UInt, pcMethodSpecs: CValuesRef<*>?): Int = memScoped { EnumMethodSpecs(phEnum?.getPointer(this), tk, rMethodSpecs?.getPointer(this), cMax, pcMethodSpecs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfce5efa0u, 0x8bbau, 0x4f8eu, 0xa0368f2022b08466uL)
    }
}

interface IMetaDataImport2Impl : IMetaDataImportImpl {
    fun EnumGenericParams(phEnum: COpaquePointer?, tk: UInt, rGenericParams: COpaquePointer?, cMax: UInt, pcGenericParams: COpaquePointer?): Int
    fun GetGenericParamProps(gp: UInt, pulParamSeq: COpaquePointer?, pdwParamFlags: COpaquePointer?, ptOwner: COpaquePointer?, reserved: COpaquePointer?, wzname: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?): Int
    fun GetMethodSpecProps(mi: UInt, tkParent: COpaquePointer?, ppvSigBlob: COpaquePointer?, pcbSigBlob: COpaquePointer?): Int
    fun EnumGenericParamConstraints(phEnum: COpaquePointer?, tk: UInt, rGenericParamConstraints: COpaquePointer?, cMax: UInt, pcGenericParamConstraints: COpaquePointer?): Int
    fun GetGenericParamConstraintProps(gpc: UInt, ptGenericParam: COpaquePointer?, ptkConstraintType: COpaquePointer?): Int
    fun GetPEKind(pdwPEKind: COpaquePointer?, pdwMAchine: COpaquePointer?): Int
    fun GetVersionString(pwzBuf: COpaquePointer?, ccBufSize: UInt, pccBufSize: COpaquePointer?): Int
    fun EnumMethodSpecs(phEnum: COpaquePointer?, tk: UInt, rMethodSpecs: COpaquePointer?, cMax: UInt, pcMethodSpecs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfce5efa0u, 0x8bbau, 0x4f8eu, 0xa0368f2022b08466uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfce5efa0u, 0x8bbau, 0x4f8eu, 0xa0368f2022b08466uL), guidOf(0x7dac8207u, 0xd3aeu, 0x4c75u, 0x9b6792801a497d44uL)), listOf(
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).CountEnum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IMetaDataImport2Impl).ResetEnum(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumTypeDefs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumInterfaceImpls(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumTypeRefs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).FindTypeDefByName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetScopeProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetModuleFromScope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetTypeDefProps(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetInterfaceImplProps(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetTypeRefProps(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).ResolveTypeRef(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumMembers(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumMembersWithName(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumMethods(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumMethodsWithName(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumFields(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumFieldsWithName(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumParams(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumMemberRefs(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumMethodImpls(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumPermissionSets(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).FindMember(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).FindMethod(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).FindField(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).FindMemberRef(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetMethodProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetMemberRefProps(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumProperties(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumEvents(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: UInt, a12: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetEventProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumMethodSemantics(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetMethodSemantics(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetClassLayout(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetFieldMarshal(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetRVA(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetPermissionSetProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetSigFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetModuleRefProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumModuleRefs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetTypeSpecFromToken(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetNameFromToken(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumUnresolvedMethods(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetUserString(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetPinvokeMap(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumSignatures(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumTypeSpecs(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumUserStrings(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetParamForMethodIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumCustomAttributes(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetCustomAttributeProps(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).FindTypeRef(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer?, a12: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetMemberProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetFieldProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer?, a10: COpaquePointer?, a11: COpaquePointer?, a12: COpaquePointer?, a13: COpaquePointer?, a14: UInt, a15: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetPropertyProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9, a10, a11, a12, a13, a14, a15) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer?, a8: COpaquePointer?, a9: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetParamProps(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetCustomAttributeByName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IMetaDataImport2Impl).IsValidToken(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetNestedClassProps(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetNativeCallConvFromSig(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).IsGlobal(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumGenericParams(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: UInt, a7: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetGenericParamProps(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetMethodSpecProps(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumGenericParamConstraints(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetGenericParamConstraintProps(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetPEKind(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).GetVersionString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataImport2Impl).EnumMethodSpecs(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIMetaDataInfo_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IMetaDataInfo(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetFileMapping(ppvData: CPointer<*>?, pcbData: CPointer<*>?, pdwMappingType: CPointer<*>?): Int = checkHresult(abiIMetaDataInfo_3(ptr, ppvData, pcbData, pdwMappingType))
    fun GetFileMapping(ppvData: CValuesRef<*>?, pcbData: CValuesRef<*>?, pdwMappingType: CValuesRef<*>?): Int = memScoped { GetFileMapping(ppvData?.getPointer(this), pcbData?.getPointer(this), pdwMappingType?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7998ea64u, 0x7f95u, 0x48b8u, 0x86fc17caf48bf5cbuL)
    }
}

interface IMetaDataInfoImpl {
    fun GetFileMapping(ppvData: COpaquePointer?, pcbData: COpaquePointer?, pdwMappingType: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7998ea64u, 0x7f95u, 0x48b8u, 0x86fc17caf48bf5cbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7998ea64u, 0x7f95u, 0x48b8u, 0x86fc17caf48bf5cbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataInfoImpl).GetFileMapping(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIMetaDataTables_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMetaDataTables_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMetaDataTables_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMetaDataTables_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMetaDataTables_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMetaDataTables_8(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMetaDataTables_9(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIMetaDataTables_10(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2), address(a3), address(a4), address(a5))

private fun abiIMetaDataTables_11(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

private fun abiIMetaDataTables_12(self: COpaquePointer?, a0: UInt, a1: UInt, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), address(a2))

private fun abiIMetaDataTables_13(self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(self), a0.toInt(), a1.toInt(), a2.toInt(), address(a3))

private fun abiIMetaDataTables_14(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMetaDataTables_15(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMetaDataTables_16(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMetaDataTables_17(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

private fun abiIMetaDataTables_18(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMetaDataTables_19(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMetaDataTables_20(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMetaDataTables_21(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

open class IMetaDataTables(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetStringHeapSize(pcbStrings: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_3(ptr, pcbStrings))
    fun GetStringHeapSize(pcbStrings: CValuesRef<*>?): Int = memScoped { GetStringHeapSize(pcbStrings?.getPointer(this)) }
    fun GetBlobHeapSize(pcbBlobs: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_4(ptr, pcbBlobs))
    fun GetBlobHeapSize(pcbBlobs: CValuesRef<*>?): Int = memScoped { GetBlobHeapSize(pcbBlobs?.getPointer(this)) }
    fun GetGuidHeapSize(pcbGuids: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_5(ptr, pcbGuids))
    fun GetGuidHeapSize(pcbGuids: CValuesRef<*>?): Int = memScoped { GetGuidHeapSize(pcbGuids?.getPointer(this)) }
    fun GetUserStringHeapSize(pcbBlobs: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_6(ptr, pcbBlobs))
    fun GetUserStringHeapSize(pcbBlobs: CValuesRef<*>?): Int = memScoped { GetUserStringHeapSize(pcbBlobs?.getPointer(this)) }
    fun GetNumTables(pcTables: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_7(ptr, pcTables))
    fun GetNumTables(pcTables: CValuesRef<*>?): Int = memScoped { GetNumTables(pcTables?.getPointer(this)) }
    fun GetTableIndex(token: UInt, pixTbl: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_8(ptr, token, pixTbl))
    fun GetTableIndex(token: UInt, pixTbl: CValuesRef<*>?): Int = memScoped { GetTableIndex(token, pixTbl?.getPointer(this)) }
    fun GetTableInfo(ixTbl: UInt, pcbRow: CPointer<*>?, pcRows: CPointer<*>?, pcCols: CPointer<*>?, piKey: CPointer<*>?, ppName: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_9(ptr, ixTbl, pcbRow, pcRows, pcCols, piKey, ppName))
    fun GetTableInfo(ixTbl: UInt, pcbRow: CValuesRef<*>?, pcRows: CValuesRef<*>?, pcCols: CValuesRef<*>?, piKey: CValuesRef<*>?, ppName: CValuesRef<*>?): Int = memScoped { GetTableInfo(ixTbl, pcbRow?.getPointer(this), pcRows?.getPointer(this), pcCols?.getPointer(this), piKey?.getPointer(this), ppName?.getPointer(this)) }
    fun GetColumnInfo(ixTbl: UInt, ixCol: UInt, poCol: CPointer<*>?, pcbCol: CPointer<*>?, pType: CPointer<*>?, ppName: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_10(ptr, ixTbl, ixCol, poCol, pcbCol, pType, ppName))
    fun GetColumnInfo(ixTbl: UInt, ixCol: UInt, poCol: CValuesRef<*>?, pcbCol: CValuesRef<*>?, pType: CValuesRef<*>?, ppName: CValuesRef<*>?): Int = memScoped { GetColumnInfo(ixTbl, ixCol, poCol?.getPointer(this), pcbCol?.getPointer(this), pType?.getPointer(this), ppName?.getPointer(this)) }
    fun GetCodedTokenInfo(ixCdTkn: UInt, pcTokens: CPointer<*>?, ppTokens: CPointer<*>?, ppName: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_11(ptr, ixCdTkn, pcTokens, ppTokens, ppName))
    fun GetCodedTokenInfo(ixCdTkn: UInt, pcTokens: CValuesRef<*>?, ppTokens: CValuesRef<*>?, ppName: CValuesRef<*>?): Int = memScoped { GetCodedTokenInfo(ixCdTkn, pcTokens?.getPointer(this), ppTokens?.getPointer(this), ppName?.getPointer(this)) }
    fun GetRow(ixTbl: UInt, rid: UInt, ppRow: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_12(ptr, ixTbl, rid, ppRow))
    fun GetRow(ixTbl: UInt, rid: UInt, ppRow: CValuesRef<*>?): Int = memScoped { GetRow(ixTbl, rid, ppRow?.getPointer(this)) }
    fun GetColumn(ixTbl: UInt, ixCol: UInt, rid: UInt, pVal: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_13(ptr, ixTbl, ixCol, rid, pVal))
    fun GetColumn(ixTbl: UInt, ixCol: UInt, rid: UInt, pVal: CValuesRef<*>?): Int = memScoped { GetColumn(ixTbl, ixCol, rid, pVal?.getPointer(this)) }
    fun GetString(ixString: UInt, ppString: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_14(ptr, ixString, ppString))
    fun GetString(ixString: UInt, ppString: CValuesRef<*>?): Int = memScoped { GetString(ixString, ppString?.getPointer(this)) }
    fun GetBlob(ixBlob: UInt, pcbData: CPointer<*>?, ppData: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_15(ptr, ixBlob, pcbData, ppData))
    fun GetBlob(ixBlob: UInt, pcbData: CValuesRef<*>?, ppData: CValuesRef<*>?): Int = memScoped { GetBlob(ixBlob, pcbData?.getPointer(this), ppData?.getPointer(this)) }
    fun GetGuid(ixGuid: UInt, ppGUID: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_16(ptr, ixGuid, ppGUID))
    fun GetGuid(ixGuid: UInt, ppGUID: CValuesRef<*>?): Int = memScoped { GetGuid(ixGuid, ppGUID?.getPointer(this)) }
    fun GetUserString(ixUserString: UInt, pcbData: CPointer<*>?, ppData: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_17(ptr, ixUserString, pcbData, ppData))
    fun GetUserString(ixUserString: UInt, pcbData: CValuesRef<*>?, ppData: CValuesRef<*>?): Int = memScoped { GetUserString(ixUserString, pcbData?.getPointer(this), ppData?.getPointer(this)) }
    fun GetNextString(ixString: UInt, pNext: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_18(ptr, ixString, pNext))
    fun GetNextString(ixString: UInt, pNext: CValuesRef<*>?): Int = memScoped { GetNextString(ixString, pNext?.getPointer(this)) }
    fun GetNextBlob(ixBlob: UInt, pNext: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_19(ptr, ixBlob, pNext))
    fun GetNextBlob(ixBlob: UInt, pNext: CValuesRef<*>?): Int = memScoped { GetNextBlob(ixBlob, pNext?.getPointer(this)) }
    fun GetNextGuid(ixGuid: UInt, pNext: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_20(ptr, ixGuid, pNext))
    fun GetNextGuid(ixGuid: UInt, pNext: CValuesRef<*>?): Int = memScoped { GetNextGuid(ixGuid, pNext?.getPointer(this)) }
    fun GetNextUserString(ixUserString: UInt, pNext: CPointer<*>?): Int = checkHresult(abiIMetaDataTables_21(ptr, ixUserString, pNext))
    fun GetNextUserString(ixUserString: UInt, pNext: CValuesRef<*>?): Int = memScoped { GetNextUserString(ixUserString, pNext?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8f579abu, 0x402du, 0x4b8eu, 0x82d95d63b1065c68uL)
    }
}

interface IMetaDataTablesImpl {
    fun GetStringHeapSize(pcbStrings: COpaquePointer?): Int
    fun GetBlobHeapSize(pcbBlobs: COpaquePointer?): Int
    fun GetGuidHeapSize(pcbGuids: COpaquePointer?): Int
    fun GetUserStringHeapSize(pcbBlobs: COpaquePointer?): Int
    fun GetNumTables(pcTables: COpaquePointer?): Int
    fun GetTableIndex(token: UInt, pixTbl: COpaquePointer?): Int
    fun GetTableInfo(ixTbl: UInt, pcbRow: COpaquePointer?, pcRows: COpaquePointer?, pcCols: COpaquePointer?, piKey: COpaquePointer?, ppName: COpaquePointer?): Int
    fun GetColumnInfo(ixTbl: UInt, ixCol: UInt, poCol: COpaquePointer?, pcbCol: COpaquePointer?, pType: COpaquePointer?, ppName: COpaquePointer?): Int
    fun GetCodedTokenInfo(ixCdTkn: UInt, pcTokens: COpaquePointer?, ppTokens: COpaquePointer?, ppName: COpaquePointer?): Int
    fun GetRow(ixTbl: UInt, rid: UInt, ppRow: COpaquePointer?): Int
    fun GetColumn(ixTbl: UInt, ixCol: UInt, rid: UInt, pVal: COpaquePointer?): Int
    fun GetString(ixString: UInt, ppString: COpaquePointer?): Int
    fun GetBlob(ixBlob: UInt, pcbData: COpaquePointer?, ppData: COpaquePointer?): Int
    fun GetGuid(ixGuid: UInt, ppGUID: COpaquePointer?): Int
    fun GetUserString(ixUserString: UInt, pcbData: COpaquePointer?, ppData: COpaquePointer?): Int
    fun GetNextString(ixString: UInt, pNext: COpaquePointer?): Int
    fun GetNextBlob(ixBlob: UInt, pNext: COpaquePointer?): Int
    fun GetNextGuid(ixGuid: UInt, pNext: COpaquePointer?): Int
    fun GetNextUserString(ixUserString: UInt, pNext: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd8f579abu, 0x402du, 0x4b8eu, 0x82d95d63b1065c68uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd8f579abu, 0x402du, 0x4b8eu, 0x82d95d63b1065c68uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetStringHeapSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetBlobHeapSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetGuidHeapSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetUserStringHeapSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetNumTables(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetTableIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetTableInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetColumnInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetCodedTokenInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetRow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetColumn(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetBlob(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetGuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetUserString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetNextString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetNextBlob(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetNextGuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTablesImpl).GetNextUserString(a0, a1) } },
            ))
        }
    }
}

private fun abiIMetaDataTables2_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMetaDataTables2_23(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), address(a3))

open class IMetaDataTables2(ptr: COpaquePointer) : IMetaDataTables(ptr) {
    fun GetMetaDataStorage(ppvMd: CPointer<*>?, pcbMd: CPointer<*>?): Int = checkHresult(abiIMetaDataTables2_22(ptr, ppvMd, pcbMd))
    fun GetMetaDataStorage(ppvMd: CValuesRef<*>?, pcbMd: CValuesRef<*>?): Int = memScoped { GetMetaDataStorage(ppvMd?.getPointer(this), pcbMd?.getPointer(this)) }
    fun GetMetaDataStreamInfo(ix: UInt, ppchName: CPointer<*>?, ppv: CPointer<*>?, pcb: CPointer<*>?): Int = checkHresult(abiIMetaDataTables2_23(ptr, ix, ppchName, ppv, pcb))
    fun GetMetaDataStreamInfo(ix: UInt, ppchName: CValuesRef<*>?, ppv: CValuesRef<*>?, pcb: CValuesRef<*>?): Int = memScoped { GetMetaDataStreamInfo(ix, ppchName?.getPointer(this), ppv?.getPointer(this), pcb?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbadb5f70u, 0x58dau, 0x43a9u, 0xa1c6d74819f19b15uL)
    }
}

interface IMetaDataTables2Impl : IMetaDataTablesImpl {
    fun GetMetaDataStorage(ppvMd: COpaquePointer?, pcbMd: COpaquePointer?): Int
    fun GetMetaDataStreamInfo(ix: UInt, ppchName: COpaquePointer?, ppv: COpaquePointer?, pcb: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xbadb5f70u, 0x58dau, 0x43a9u, 0xa1c6d74819f19b15uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xbadb5f70u, 0x58dau, 0x43a9u, 0xa1c6d74819f19b15uL), guidOf(0xd8f579abu, 0x402du, 0x4b8eu, 0x82d95d63b1065c68uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetStringHeapSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetBlobHeapSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetGuidHeapSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetUserStringHeapSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetNumTables(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetTableIndex(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetTableInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetColumnInfo(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetCodedTokenInfo(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetRow(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetColumn(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetBlob(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetGuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetUserString(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetNextString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetNextBlob(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetNextGuid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetNextUserString(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetMetaDataStorage(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMetaDataTables2Impl).GetMetaDataStreamInfo(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMetaDataValidate_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIMetaDataValidate_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMetaDataValidate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun ValidatorInit(dwModuleType: UInt, pUnk: CPointer<*>?): Int = checkHresult(abiIMetaDataValidate_3(ptr, dwModuleType, pUnk))
    fun ValidatorInit(dwModuleType: UInt, pUnk: CValuesRef<*>?): Int = memScoped { ValidatorInit(dwModuleType, pUnk?.getPointer(this)) }
    fun ValidateMetaData(): Int = checkHresult(abiIMetaDataValidate_4(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4709c9c6u, 0x81ffu, 0x11d3u, 0x9fc700c04f79a0a3uL)
    }
}

interface IMetaDataValidateImpl {
    fun ValidatorInit(dwModuleType: UInt, pUnk: COpaquePointer?): Int
    fun ValidateMetaData(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4709c9c6u, 0x81ffu, 0x11d3u, 0x9fc700c04f79a0a3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4709c9c6u, 0x81ffu, 0x11d3u, 0x9fc700c04f79a0a3uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer? -> implemented(self) { (it as IMetaDataValidateImpl).ValidatorInit(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMetaDataValidateImpl).ValidateMetaData() } },
            ))
        }
    }
}

private fun abiIMetaDataWinMDImport_3(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Int, Long, Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2), a3.toInt(), address(a4))

open class IMetaDataWinMDImport(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetUntransformedTypeRefProps(tr: UInt, ptkResolutionScope: CPointer<*>?, szName: CPointer<*>?, cchName: UInt, pchName: CPointer<*>?): Int = checkHresult(abiIMetaDataWinMDImport_3(ptr, tr, ptkResolutionScope, szName, cchName, pchName))
    fun GetUntransformedTypeRefProps(tr: UInt, ptkResolutionScope: CValuesRef<*>?, szName: CValuesRef<*>?, cchName: UInt, pchName: CValuesRef<*>?): Int = memScoped { GetUntransformedTypeRefProps(tr, ptkResolutionScope?.getPointer(this), szName?.getPointer(this), cchName, pchName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x969ea0c5u, 0x964eu, 0x411bu, 0xa807b0f3c2dfcbd4uL)
    }
}

interface IMetaDataWinMDImportImpl {
    fun GetUntransformedTypeRefProps(tr: UInt, ptkResolutionScope: COpaquePointer?, szName: COpaquePointer?, cchName: UInt, pchName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x969ea0c5u, 0x964eu, 0x411bu, 0xa807b0f3c2dfcbd4uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x969ea0c5u, 0x964eu, 0x411bu, 0xa807b0f3c2dfcbd4uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMetaDataWinMDImportImpl).GetUntransformedTypeRefProps(a0, a1, a2, a3, a4) } },
            ))
        }
    }
}

private fun abiIRoMetaDataLocator_0(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 0).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IRoMetaDataLocator(ptr: COpaquePointer) : ComObject(ptr) {
    fun Locate(nameElement: CPointer<*>?, metaDataDestination: CPointer<*>?): Int = checkHresult(abiIRoMetaDataLocator_0(ptr, nameElement, metaDataDestination))
    fun Locate(nameElement: CValuesRef<*>?, metaDataDestination: CValuesRef<*>?): Int = memScoped { Locate(nameElement?.getPointer(this), metaDataDestination?.getPointer(this)) }
}

private fun abiIRoSimpleMetaDataBuilder_0(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 0).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIRoSimpleMetaDataBuilder_1(self: COpaquePointer?, a0: CValue<GUID>): Int = memScoped { method(self, 1).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>())) }

private fun abiIRoSimpleMetaDataBuilder_2(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 2).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRoSimpleMetaDataBuilder_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIRoSimpleMetaDataBuilder_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIRoSimpleMetaDataBuilder_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIRoSimpleMetaDataBuilder_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIRoSimpleMetaDataBuilder_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRoSimpleMetaDataBuilder_8(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt()) }

private fun abiIRoSimpleMetaDataBuilder_9(self: COpaquePointer?, a0: CValue<GUID>, a1: UInt): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<GUID>()), a1.toInt()) }

open class IRoSimpleMetaDataBuilder(ptr: COpaquePointer) : ComObject(ptr) {
    fun SetWinRtInterface(iid: CValue<GUID>): Int = checkHresult(abiIRoSimpleMetaDataBuilder_0(ptr, iid))
    fun SetDelegate(iid: CValue<GUID>): Int = checkHresult(abiIRoSimpleMetaDataBuilder_1(ptr, iid))
    fun SetInterfaceGroupSimpleDefault(name: CPointer<*>?, defaultInterfaceName: CPointer<*>?, defaultInterfaceIID: CPointer<*>?): Int = checkHresult(abiIRoSimpleMetaDataBuilder_2(ptr, name, defaultInterfaceName, defaultInterfaceIID))
    fun SetInterfaceGroupSimpleDefault(name: CValuesRef<*>?, defaultInterfaceName: CValuesRef<*>?, defaultInterfaceIID: CValuesRef<*>?): Int = memScoped { SetInterfaceGroupSimpleDefault(name?.getPointer(this), defaultInterfaceName?.getPointer(this), defaultInterfaceIID?.getPointer(this)) }
    fun SetInterfaceGroupParameterizedDefault(name: CPointer<*>?, elementCount: UInt, defaultInterfaceNameElements: CPointer<*>?): Int = checkHresult(abiIRoSimpleMetaDataBuilder_3(ptr, name, elementCount, defaultInterfaceNameElements))
    fun SetInterfaceGroupParameterizedDefault(name: CValuesRef<*>?, elementCount: UInt, defaultInterfaceNameElements: CValuesRef<*>?): Int = memScoped { SetInterfaceGroupParameterizedDefault(name?.getPointer(this), elementCount, defaultInterfaceNameElements?.getPointer(this)) }
    fun SetRuntimeClassSimpleDefault(name: CPointer<*>?, defaultInterfaceName: CPointer<*>?, defaultInterfaceIID: CPointer<*>?): Int = checkHresult(abiIRoSimpleMetaDataBuilder_4(ptr, name, defaultInterfaceName, defaultInterfaceIID))
    fun SetRuntimeClassSimpleDefault(name: CValuesRef<*>?, defaultInterfaceName: CValuesRef<*>?, defaultInterfaceIID: CValuesRef<*>?): Int = memScoped { SetRuntimeClassSimpleDefault(name?.getPointer(this), defaultInterfaceName?.getPointer(this), defaultInterfaceIID?.getPointer(this)) }
    fun SetRuntimeClassParameterizedDefault(name: CPointer<*>?, elementCount: UInt, defaultInterfaceNameElements: CPointer<*>?): Int = checkHresult(abiIRoSimpleMetaDataBuilder_5(ptr, name, elementCount, defaultInterfaceNameElements))
    fun SetRuntimeClassParameterizedDefault(name: CValuesRef<*>?, elementCount: UInt, defaultInterfaceNameElements: CValuesRef<*>?): Int = memScoped { SetRuntimeClassParameterizedDefault(name?.getPointer(this), elementCount, defaultInterfaceNameElements?.getPointer(this)) }
    fun SetStruct(name: CPointer<*>?, numFields: UInt, fieldTypeNames: CPointer<*>?): Int = checkHresult(abiIRoSimpleMetaDataBuilder_6(ptr, name, numFields, fieldTypeNames))
    fun SetStruct(name: CValuesRef<*>?, numFields: UInt, fieldTypeNames: CValuesRef<*>?): Int = memScoped { SetStruct(name?.getPointer(this), numFields, fieldTypeNames?.getPointer(this)) }
    fun SetEnum(name: CPointer<*>?, baseType: CPointer<*>?): Int = checkHresult(abiIRoSimpleMetaDataBuilder_7(ptr, name, baseType))
    fun SetEnum(name: CValuesRef<*>?, baseType: CValuesRef<*>?): Int = memScoped { SetEnum(name?.getPointer(this), baseType?.getPointer(this)) }
    fun SetParameterizedInterface(piid: CValue<GUID>, numArgs: UInt): Int = checkHresult(abiIRoSimpleMetaDataBuilder_8(ptr, piid, numArgs))
    fun SetParameterizedDelegate(piid: CValue<GUID>, numArgs: UInt): Int = checkHresult(abiIRoSimpleMetaDataBuilder_9(ptr, piid, numArgs))
}

typealias LoadHintEnum = Int

const val LoadDefault: Int = 0

const val LoadAlways: Int = 1

const val LoadSometimes: Int = 2

const val LoadNever: Int = 3

typealias MergeFlags = Int

const val MergeFlagsNone: Int = 0

const val MergeManifest: Int = 1

const val DropMemberRefCAs: Int = 2

const val NoDupCheck: Int = 4

const val MergeExportedTypes: Int = 8

typealias NGenHintEnum = Int

const val NGenDefault: Int = 0

const val NGenEager: Int = 1

const val NGenLazy: Int = 2

const val NGenNever: Int = 3

typealias NativeTypeArrayFlags = Int

const val ntaSizeParamIndexSpecified: Int = 1

const val ntaReserved: Int = 65534

class OSINFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var dwOSPlatformId: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var dwOSMajorVersion: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var dwOSMinorVersion: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias ROPARAMIIDHANDLE = COpaquePointer?

typealias ReplacesGeneralNumericDefines = Int

const val IMAGE_DIRECTORY_ENTRY_COMHEADER: Int = 14

