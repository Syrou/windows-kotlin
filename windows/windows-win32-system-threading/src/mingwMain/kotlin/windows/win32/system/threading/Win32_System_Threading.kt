@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.threading

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(335)

class APP_MEMORY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var AvailableCommit: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var PrivateCommitUsage: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var PeakPrivateCommitUsage: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var TotalCommitUsage: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
}

typealias AVRT_PRIORITY = Int

const val AVRT_PRIORITY_VERYLOW: Int = -2

const val AVRT_PRIORITY_LOW: Int = -1

const val AVRT_PRIORITY_NORMAL: Int = 0

const val AVRT_PRIORITY_HIGH: Int = 1

const val AVRT_PRIORITY_CRITICAL: Int = 2

class AVRT_TASK_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class AVRT_THREAD_ORDERING_GROUP_HANDLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Value: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

const val CONDITION_VARIABLE_LOCKMODE_SHARED: UInt = 0x1u

const val INIT_ONCE_CHECK_ONLY: UInt = 0x1u

const val INIT_ONCE_ASYNC: UInt = 0x2u

const val INIT_ONCE_INIT_FAILED: UInt = 0x4u

const val INIT_ONCE_CTX_RESERVED_BITS: UInt = 0x2u

val CONDITION_VARIABLE_INIT: CValue<CONDITION_VARIABLE> get() = cValue {
    Ptr = null
}

val SRWLOCK_INIT: CValue<SRWLOCK> get() = cValue {
    Ptr = null
}

val INIT_ONCE_STATIC_INIT: CValue<INIT_ONCE> get() = cValue {
    Ptr = null
}

const val ALL_PROCESSOR_GROUPS: UShort = 65535u

const val RTL_CRITICAL_SECTION_FLAG_NO_DEBUG_INFO: UInt = 0x1000000u

const val RTL_CRITICAL_SECTION_FLAG_DYNAMIC_SPIN: UInt = 0x2000000u

const val RTL_CRITICAL_SECTION_FLAG_STATIC_INIT: UInt = 0x4000000u

const val RTL_CRITICAL_SECTION_FLAG_RESOURCE_TYPE: UInt = 0x8000000u

const val RTL_CRITICAL_SECTION_FLAG_FORCE_DEBUG_INFO: UInt = 0x10000000u

const val RTL_CRITICAL_SECTION_ALL_FLAG_BITS: UInt = 0xff000000u

const val RTL_CRITICAL_SECTION_DEBUG_FLAG_STATIC_INIT: UInt = 0x1u

const val FLS_OUT_OF_INDEXES: UInt = 0xffffffffu

const val PRIVATE_NAMESPACE_FLAG_DESTROY: UInt = 0x1u

const val TLS_OUT_OF_INDEXES: UInt = 0xffffffffu

const val PROC_THREAD_ATTRIBUTE_REPLACE_VALUE: UInt = 0x1u

const val THREAD_POWER_THROTTLING_CURRENT_VERSION: UInt = 0x1u

const val THREAD_POWER_THROTTLING_EXECUTION_SPEED: UInt = 0x1u

const val THREAD_POWER_THROTTLING_VALID_FLAGS: UInt = 0x1u

const val PME_CURRENT_VERSION: UInt = 0x1u

const val PME_FAILFAST_ON_COMMIT_FAIL_DISABLE: UInt = 0x0u

const val PME_FAILFAST_ON_COMMIT_FAIL_ENABLE: UInt = 0x1u

const val PROCESS_POWER_THROTTLING_CURRENT_VERSION: UInt = 0x1u

const val PROCESS_POWER_THROTTLING_EXECUTION_SPEED: UInt = 0x1u

const val PROCESS_POWER_THROTTLING_IGNORE_TIMER_RESOLUTION: UInt = 0x4u

const val PROCESS_LEAP_SECOND_INFO_FLAG_ENABLE_SIXTY_SECOND: UInt = 0x1u

const val PROCESS_LEAP_SECOND_INFO_VALID_FLAGS: UInt = 0x1u

const val CREATE_MUTEX_INITIAL_OWNER: UInt = 0x1u

const val CREATE_WAITABLE_TIMER_MANUAL_RESET: UInt = 0x1u

const val CREATE_WAITABLE_TIMER_HIGH_RESOLUTION: UInt = 0x2u

const val SYNCHRONIZATION_BARRIER_FLAGS_SPIN_ONLY: UInt = 0x1u

const val SYNCHRONIZATION_BARRIER_FLAGS_BLOCK_ONLY: UInt = 0x2u

const val SYNCHRONIZATION_BARRIER_FLAGS_NO_DELETE: UInt = 0x4u

const val INFINITE: UInt = 0xffffffffu

const val PROC_THREAD_ATTRIBUTE_NUMBER: UInt = 0xffffu

const val PROC_THREAD_ATTRIBUTE_THREAD: UInt = 0x10000u

const val PROC_THREAD_ATTRIBUTE_INPUT: UInt = 0x20000u

const val PROC_THREAD_ATTRIBUTE_ADDITIVE: UInt = 0x40000u

const val PROCESS_CREATION_MITIGATION_POLICY_DEP_ENABLE: UInt = 0x1u

const val PROCESS_CREATION_MITIGATION_POLICY_DEP_ATL_THUNK_ENABLE: UInt = 0x2u

const val PROCESS_CREATION_MITIGATION_POLICY_SEHOP_ENABLE: UInt = 0x4u

const val PROCESS_CREATION_MITIGATION_POLICY_FORCE_RELOCATE_IMAGES_MASK: UInt = 0x300u

const val PROCESS_CREATION_MITIGATION_POLICY_FORCE_RELOCATE_IMAGES_DEFER: UInt = 0x0u

const val PROCESS_CREATION_MITIGATION_POLICY_FORCE_RELOCATE_IMAGES_ALWAYS_ON: UInt = 0x100u

const val PROCESS_CREATION_MITIGATION_POLICY_FORCE_RELOCATE_IMAGES_ALWAYS_OFF: UInt = 0x200u

const val PROCESS_CREATION_MITIGATION_POLICY_FORCE_RELOCATE_IMAGES_ALWAYS_ON_REQ_RELOCS: UInt = 0x300u

const val PROCESS_CREATION_MITIGATION_POLICY_HEAP_TERMINATE_MASK: UInt = 0x3000u

const val PROCESS_CREATION_MITIGATION_POLICY_HEAP_TERMINATE_DEFER: UInt = 0x0u

const val PROCESS_CREATION_MITIGATION_POLICY_HEAP_TERMINATE_ALWAYS_ON: UInt = 0x1000u

const val PROCESS_CREATION_MITIGATION_POLICY_HEAP_TERMINATE_ALWAYS_OFF: UInt = 0x2000u

const val PROCESS_CREATION_MITIGATION_POLICY_HEAP_TERMINATE_RESERVED: UInt = 0x3000u

const val PROCESS_CREATION_MITIGATION_POLICY_BOTTOM_UP_ASLR_MASK: UInt = 0x30000u

const val PROCESS_CREATION_MITIGATION_POLICY_BOTTOM_UP_ASLR_DEFER: UInt = 0x0u

const val PROCESS_CREATION_MITIGATION_POLICY_BOTTOM_UP_ASLR_ALWAYS_ON: UInt = 0x10000u

const val PROCESS_CREATION_MITIGATION_POLICY_BOTTOM_UP_ASLR_ALWAYS_OFF: UInt = 0x20000u

const val PROCESS_CREATION_MITIGATION_POLICY_BOTTOM_UP_ASLR_RESERVED: UInt = 0x30000u

const val PROCESS_CREATION_MITIGATION_POLICY_HIGH_ENTROPY_ASLR_MASK: UInt = 0x300000u

const val PROCESS_CREATION_MITIGATION_POLICY_HIGH_ENTROPY_ASLR_DEFER: UInt = 0x0u

const val PROCESS_CREATION_MITIGATION_POLICY_HIGH_ENTROPY_ASLR_ALWAYS_ON: UInt = 0x100000u

const val PROCESS_CREATION_MITIGATION_POLICY_HIGH_ENTROPY_ASLR_ALWAYS_OFF: UInt = 0x200000u

const val PROCESS_CREATION_MITIGATION_POLICY_HIGH_ENTROPY_ASLR_RESERVED: UInt = 0x300000u

const val PROCESS_CREATION_MITIGATION_POLICY_STRICT_HANDLE_CHECKS_MASK: UInt = 0x3000000u

const val PROCESS_CREATION_MITIGATION_POLICY_STRICT_HANDLE_CHECKS_DEFER: UInt = 0x0u

const val PROCESS_CREATION_MITIGATION_POLICY_STRICT_HANDLE_CHECKS_ALWAYS_ON: UInt = 0x1000000u

const val PROCESS_CREATION_MITIGATION_POLICY_STRICT_HANDLE_CHECKS_ALWAYS_OFF: UInt = 0x2000000u

const val PROCESS_CREATION_MITIGATION_POLICY_STRICT_HANDLE_CHECKS_RESERVED: UInt = 0x3000000u

const val PROCESS_CREATION_MITIGATION_POLICY_WIN32K_SYSTEM_CALL_DISABLE_MASK: UInt = 0x30000000u

const val PROCESS_CREATION_MITIGATION_POLICY_WIN32K_SYSTEM_CALL_DISABLE_DEFER: UInt = 0x0u

const val PROCESS_CREATION_MITIGATION_POLICY_WIN32K_SYSTEM_CALL_DISABLE_ALWAYS_ON: UInt = 0x10000000u

const val PROCESS_CREATION_MITIGATION_POLICY_WIN32K_SYSTEM_CALL_DISABLE_ALWAYS_OFF: UInt = 0x20000000u

const val PROCESS_CREATION_MITIGATION_POLICY_WIN32K_SYSTEM_CALL_DISABLE_RESERVED: UInt = 0x30000000u

const val PROCESS_CREATION_MITIGATION_POLICY_EXTENSION_POINT_DISABLE_MASK: ULong = 0x300000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_EXTENSION_POINT_DISABLE_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY_EXTENSION_POINT_DISABLE_ALWAYS_ON: ULong = 0x100000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_EXTENSION_POINT_DISABLE_ALWAYS_OFF: ULong = 0x200000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_EXTENSION_POINT_DISABLE_RESERVED: ULong = 0x300000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_PROHIBIT_DYNAMIC_CODE_MASK: ULong = 0x3000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_PROHIBIT_DYNAMIC_CODE_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY_PROHIBIT_DYNAMIC_CODE_ALWAYS_ON: ULong = 0x1000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_PROHIBIT_DYNAMIC_CODE_ALWAYS_OFF: ULong = 0x2000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_PROHIBIT_DYNAMIC_CODE_ALWAYS_ON_ALLOW_OPT_OUT: ULong = 0x3000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_CONTROL_FLOW_GUARD_MASK: ULong = 0x30000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_CONTROL_FLOW_GUARD_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY_CONTROL_FLOW_GUARD_ALWAYS_ON: ULong = 0x10000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_CONTROL_FLOW_GUARD_ALWAYS_OFF: ULong = 0x20000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_CONTROL_FLOW_GUARD_EXPORT_SUPPRESSION: ULong = 0x30000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_BLOCK_NON_MICROSOFT_BINARIES_MASK: ULong = 0x300000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_BLOCK_NON_MICROSOFT_BINARIES_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY_BLOCK_NON_MICROSOFT_BINARIES_ALWAYS_ON: ULong = 0x100000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_BLOCK_NON_MICROSOFT_BINARIES_ALWAYS_OFF: ULong = 0x200000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_BLOCK_NON_MICROSOFT_BINARIES_ALLOW_STORE: ULong = 0x300000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_FONT_DISABLE_MASK: ULong = 0x3000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_FONT_DISABLE_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY_FONT_DISABLE_ALWAYS_ON: ULong = 0x1000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_FONT_DISABLE_ALWAYS_OFF: ULong = 0x2000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_AUDIT_NONSYSTEM_FONTS: ULong = 0x3000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_NO_REMOTE_MASK: ULong = 0x30000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_NO_REMOTE_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_NO_REMOTE_ALWAYS_ON: ULong = 0x10000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_NO_REMOTE_ALWAYS_OFF: ULong = 0x20000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_NO_REMOTE_RESERVED: ULong = 0x30000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_NO_LOW_LABEL_MASK: ULong = 0x300000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_NO_LOW_LABEL_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_NO_LOW_LABEL_ALWAYS_ON: ULong = 0x100000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_NO_LOW_LABEL_ALWAYS_OFF: ULong = 0x200000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_NO_LOW_LABEL_RESERVED: ULong = 0x300000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_PREFER_SYSTEM32_MASK: ULong = 0x3000000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_PREFER_SYSTEM32_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_PREFER_SYSTEM32_ALWAYS_ON: ULong = 0x1000000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_PREFER_SYSTEM32_ALWAYS_OFF: ULong = 0x2000000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY_IMAGE_LOAD_PREFER_SYSTEM32_RESERVED: ULong = 0x3000000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_LOADER_INTEGRITY_CONTINUITY_MASK: ULong = 0x30uL

const val PROCESS_CREATION_MITIGATION_POLICY2_LOADER_INTEGRITY_CONTINUITY_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_LOADER_INTEGRITY_CONTINUITY_ALWAYS_ON: ULong = 0x10uL

const val PROCESS_CREATION_MITIGATION_POLICY2_LOADER_INTEGRITY_CONTINUITY_ALWAYS_OFF: ULong = 0x20uL

const val PROCESS_CREATION_MITIGATION_POLICY2_LOADER_INTEGRITY_CONTINUITY_AUDIT: ULong = 0x30uL

const val PROCESS_CREATION_MITIGATION_POLICY2_STRICT_CONTROL_FLOW_GUARD_MASK: ULong = 0x300uL

const val PROCESS_CREATION_MITIGATION_POLICY2_STRICT_CONTROL_FLOW_GUARD_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_STRICT_CONTROL_FLOW_GUARD_ALWAYS_ON: ULong = 0x100uL

const val PROCESS_CREATION_MITIGATION_POLICY2_STRICT_CONTROL_FLOW_GUARD_ALWAYS_OFF: ULong = 0x200uL

const val PROCESS_CREATION_MITIGATION_POLICY2_STRICT_CONTROL_FLOW_GUARD_RESERVED: ULong = 0x300uL

const val PROCESS_CREATION_MITIGATION_POLICY2_MODULE_TAMPERING_PROTECTION_MASK: ULong = 0x3000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_MODULE_TAMPERING_PROTECTION_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_MODULE_TAMPERING_PROTECTION_ALWAYS_ON: ULong = 0x1000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_MODULE_TAMPERING_PROTECTION_ALWAYS_OFF: ULong = 0x2000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_MODULE_TAMPERING_PROTECTION_NOINHERIT: ULong = 0x3000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_RESTRICT_INDIRECT_BRANCH_PREDICTION_MASK: ULong = 0x30000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_RESTRICT_INDIRECT_BRANCH_PREDICTION_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_RESTRICT_INDIRECT_BRANCH_PREDICTION_ALWAYS_ON: ULong = 0x10000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_RESTRICT_INDIRECT_BRANCH_PREDICTION_ALWAYS_OFF: ULong = 0x20000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_RESTRICT_INDIRECT_BRANCH_PREDICTION_RESERVED: ULong = 0x30000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_ALLOW_DOWNGRADE_DYNAMIC_CODE_POLICY_MASK: ULong = 0x300000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_ALLOW_DOWNGRADE_DYNAMIC_CODE_POLICY_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_ALLOW_DOWNGRADE_DYNAMIC_CODE_POLICY_ALWAYS_ON: ULong = 0x100000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_ALLOW_DOWNGRADE_DYNAMIC_CODE_POLICY_ALWAYS_OFF: ULong = 0x200000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_ALLOW_DOWNGRADE_DYNAMIC_CODE_POLICY_RESERVED: ULong = 0x300000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_SPECULATIVE_STORE_BYPASS_DISABLE_MASK: ULong = 0x3000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_SPECULATIVE_STORE_BYPASS_DISABLE_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_SPECULATIVE_STORE_BYPASS_DISABLE_ALWAYS_ON: ULong = 0x1000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_SPECULATIVE_STORE_BYPASS_DISABLE_ALWAYS_OFF: ULong = 0x2000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_SPECULATIVE_STORE_BYPASS_DISABLE_RESERVED: ULong = 0x3000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_CET_USER_SHADOW_STACKS_MASK: ULong = 0x30000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_CET_USER_SHADOW_STACKS_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_CET_USER_SHADOW_STACKS_ALWAYS_ON: ULong = 0x10000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_CET_USER_SHADOW_STACKS_ALWAYS_OFF: ULong = 0x20000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_CET_USER_SHADOW_STACKS_STRICT_MODE: ULong = 0x30000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_USER_CET_SET_CONTEXT_IP_VALIDATION_MASK: ULong = 0x300000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_USER_CET_SET_CONTEXT_IP_VALIDATION_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_USER_CET_SET_CONTEXT_IP_VALIDATION_ALWAYS_ON: ULong = 0x100000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_USER_CET_SET_CONTEXT_IP_VALIDATION_ALWAYS_OFF: ULong = 0x200000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_USER_CET_SET_CONTEXT_IP_VALIDATION_RELAXED_MODE: ULong = 0x300000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_BLOCK_NON_CET_BINARIES_MASK: ULong = 0x3000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_BLOCK_NON_CET_BINARIES_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_BLOCK_NON_CET_BINARIES_ALWAYS_ON: ULong = 0x1000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_BLOCK_NON_CET_BINARIES_ALWAYS_OFF: ULong = 0x2000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_BLOCK_NON_CET_BINARIES_NON_EHCONT: ULong = 0x3000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_XTENDED_CONTROL_FLOW_GUARD_MASK: ULong = 0x30000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_XTENDED_CONTROL_FLOW_GUARD_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_XTENDED_CONTROL_FLOW_GUARD_ALWAYS_ON: ULong = 0x10000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_XTENDED_CONTROL_FLOW_GUARD_ALWAYS_OFF: ULong = 0x20000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_XTENDED_CONTROL_FLOW_GUARD_RESERVED: ULong = 0x30000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_POINTER_AUTH_USER_IP_MASK: ULong = 0x300000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_POINTER_AUTH_USER_IP_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_POINTER_AUTH_USER_IP_ALWAYS_ON: ULong = 0x100000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_POINTER_AUTH_USER_IP_ALWAYS_OFF: ULong = 0x200000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_POINTER_AUTH_USER_IP_RESERVED: ULong = 0x300000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_CET_DYNAMIC_APIS_OUT_OF_PROC_ONLY_MASK: ULong = 0x3000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_CET_DYNAMIC_APIS_OUT_OF_PROC_ONLY_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_CET_DYNAMIC_APIS_OUT_OF_PROC_ONLY_ALWAYS_ON: ULong = 0x1000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_CET_DYNAMIC_APIS_OUT_OF_PROC_ONLY_ALWAYS_OFF: ULong = 0x2000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_CET_DYNAMIC_APIS_OUT_OF_PROC_ONLY_RESERVED: ULong = 0x3000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_RESTRICT_CORE_SHARING_MASK: ULong = 0x30000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_RESTRICT_CORE_SHARING_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_RESTRICT_CORE_SHARING_ALWAYS_ON: ULong = 0x10000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_RESTRICT_CORE_SHARING_ALWAYS_OFF: ULong = 0x20000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_RESTRICT_CORE_SHARING_RESERVED: ULong = 0x30000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_FSCTL_SYSTEM_CALL_DISABLE_MASK: ULong = 0x300000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_FSCTL_SYSTEM_CALL_DISABLE_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_POLICY2_FSCTL_SYSTEM_CALL_DISABLE_ALWAYS_ON: ULong = 0x100000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_FSCTL_SYSTEM_CALL_DISABLE_ALWAYS_OFF: ULong = 0x200000000000000uL

const val PROCESS_CREATION_MITIGATION_POLICY2_FSCTL_SYSTEM_CALL_DISABLE_RESERVED: ULong = 0x300000000000000uL

const val PROCESS_CREATION_CHILD_PROCESS_RESTRICTED: UInt = 0x1u

const val PROCESS_CREATION_CHILD_PROCESS_OVERRIDE: UInt = 0x2u

const val PROCESS_CREATION_CHILD_PROCESS_RESTRICTED_UNLESS_SECURE: UInt = 0x4u

const val PROCESS_CREATION_ALL_APPLICATION_PACKAGES_OPT_OUT: UInt = 0x1u

const val PROCESS_CREATION_DESKTOP_APP_BREAKAWAY_ENABLE_PROCESS_TREE: UInt = 0x1u

const val PROCESS_CREATION_DESKTOP_APP_BREAKAWAY_DISABLE_PROCESS_TREE: UInt = 0x2u

const val PROCESS_CREATION_DESKTOP_APP_BREAKAWAY_OVERRIDE: UInt = 0x4u

const val PROCESS_CREATION_DESKTOP_APP_TRUSTED_LAUNCH_ALLOW_WINDOWS_HOST: UInt = 0x8u

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_CET_USER_SHADOW_STACKS_MASK: ULong = 0x30000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_CET_USER_SHADOW_STACKS_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_CET_USER_SHADOW_STACKS_ALWAYS_ON: ULong = 0x10000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_CET_USER_SHADOW_STACKS_ALWAYS_OFF: ULong = 0x20000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_CET_USER_SHADOW_STACKS_RESERVED: ULong = 0x30000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_USER_CET_SET_CONTEXT_IP_VALIDATION_MASK: ULong = 0x300000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_USER_CET_SET_CONTEXT_IP_VALIDATION_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_USER_CET_SET_CONTEXT_IP_VALIDATION_ALWAYS_ON: ULong = 0x100000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_USER_CET_SET_CONTEXT_IP_VALIDATION_ALWAYS_OFF: ULong = 0x200000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_USER_CET_SET_CONTEXT_IP_VALIDATION_RESERVED: ULong = 0x300000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_BLOCK_NON_CET_BINARIES_MASK: ULong = 0x3000000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_BLOCK_NON_CET_BINARIES_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_BLOCK_NON_CET_BINARIES_ALWAYS_ON: ULong = 0x1000000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_BLOCK_NON_CET_BINARIES_ALWAYS_OFF: ULong = 0x2000000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_BLOCK_NON_CET_BINARIES_RESERVED: ULong = 0x3000000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_XTENDED_CONTROL_FLOW_GUARD_MASK: ULong = 0x30000000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_XTENDED_CONTROL_FLOW_GUARD_DEFER: ULong = 0x0uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_XTENDED_CONTROL_FLOW_GUARD_ALWAYS_ON: ULong = 0x10000000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_XTENDED_CONTROL_FLOW_GUARD_ALWAYS_OFF: ULong = 0x20000000000uL

const val PROCESS_CREATION_MITIGATION_AUDIT_POLICY2_XTENDED_CONTROL_FLOW_GUARD_RESERVED: ULong = 0x30000000000uL

const val PROC_THREAD_ATTRIBUTE_PARENT_PROCESS: UInt = 0x20000u

const val PROC_THREAD_ATTRIBUTE_HANDLE_LIST: UInt = 0x20002u

const val PROC_THREAD_ATTRIBUTE_GROUP_AFFINITY: UInt = 0x30003u

const val PROC_THREAD_ATTRIBUTE_PREFERRED_NODE: UInt = 0x20004u

const val PROC_THREAD_ATTRIBUTE_IDEAL_PROCESSOR: UInt = 0x30005u

const val PROC_THREAD_ATTRIBUTE_UMS_THREAD: UInt = 0x30006u

const val PROC_THREAD_ATTRIBUTE_MITIGATION_POLICY: UInt = 0x20007u

const val PROC_THREAD_ATTRIBUTE_SECURITY_CAPABILITIES: UInt = 0x20009u

const val PROC_THREAD_ATTRIBUTE_PROTECTION_LEVEL: UInt = 0x2000bu

const val PROC_THREAD_ATTRIBUTE_PSEUDOCONSOLE: UInt = 0x20016u

const val PROC_THREAD_ATTRIBUTE_MACHINE_TYPE: UInt = 0x20019u

const val PROC_THREAD_ATTRIBUTE_ENABLE_OPTIONAL_XSTATE_FEATURES: UInt = 0x3001bu

const val PROC_THREAD_ATTRIBUTE_WIN32K_FILTER: UInt = 0x20010u

const val PROC_THREAD_ATTRIBUTE_JOB_LIST: UInt = 0x2000du

const val PROC_THREAD_ATTRIBUTE_CHILD_PROCESS_POLICY: UInt = 0x2000eu

const val PROC_THREAD_ATTRIBUTE_ALL_APPLICATION_PACKAGES_POLICY: UInt = 0x2000fu

const val PROC_THREAD_ATTRIBUTE_DESKTOP_APP_POLICY: UInt = 0x20012u

const val PROC_THREAD_ATTRIBUTE_MITIGATION_AUDIT_POLICY: UInt = 0x20018u

const val PROC_THREAD_ATTRIBUTE_COMPONENT_FILTER: UInt = 0x2001au

fun GetCurrentProcessToken(): COpaquePointer? = proc(procs, 0, "FORCEINLINE.dll", "GetCurrentProcessToken").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetCurrentThreadToken(): COpaquePointer? = proc(procs, 1, "FORCEINLINE.dll", "GetCurrentThreadToken").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetCurrentThreadEffectiveToken(): COpaquePointer? = proc(procs, 2, "FORCEINLINE.dll", "GetCurrentThreadEffectiveToken").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetProcessWorkingSetSize(hProcess: CPointer<*>?, lpMinimumWorkingSetSize: CPointer<*>?, lpMaximumWorkingSetSize: CPointer<*>?): Int = proc(procs, 3, "KERNEL32.dll", "GetProcessWorkingSetSize").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(lpMinimumWorkingSetSize), address(lpMaximumWorkingSetSize))

fun GetProcessWorkingSetSize(hProcess: CValuesRef<*>?, lpMinimumWorkingSetSize: CValuesRef<*>?, lpMaximumWorkingSetSize: CValuesRef<*>?): Int = memScoped { GetProcessWorkingSetSize(hProcess?.getPointer(this), lpMinimumWorkingSetSize?.getPointer(this), lpMaximumWorkingSetSize?.getPointer(this)) }

fun SetProcessWorkingSetSize(hProcess: CPointer<*>?, dwMinimumWorkingSetSize: ULong, dwMaximumWorkingSetSize: ULong): Int = proc(procs, 4, "KERNEL32.dll", "SetProcessWorkingSetSize").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), dwMinimumWorkingSetSize.toLong(), dwMaximumWorkingSetSize.toLong())

fun SetProcessWorkingSetSize(hProcess: CValuesRef<*>?, dwMinimumWorkingSetSize: ULong, dwMaximumWorkingSetSize: ULong): Int = memScoped { SetProcessWorkingSetSize(hProcess?.getPointer(this), dwMinimumWorkingSetSize, dwMaximumWorkingSetSize) }

fun FlsAlloc(lpCallback: CPointer<*>?): UInt = proc(procs, 5, "KERNEL32.dll", "FlsAlloc").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpCallback)).toUInt()

fun FlsAlloc(lpCallback: CValuesRef<*>?): UInt = memScoped { FlsAlloc(lpCallback?.getPointer(this)) }

fun FlsGetValue(dwFlsIndex: UInt): COpaquePointer? = proc(procs, 6, "KERNEL32.dll", "FlsGetValue").toCPointer<CFunction<(Int) -> Long>>()!!(dwFlsIndex.toInt()).toCPointer<COpaque>()

fun FlsSetValue(dwFlsIndex: UInt, lpFlsData: CPointer<*>?): Int = proc(procs, 7, "KERNEL32.dll", "FlsSetValue").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwFlsIndex.toInt(), address(lpFlsData))

fun FlsSetValue(dwFlsIndex: UInt, lpFlsData: CValuesRef<*>?): Int = memScoped { FlsSetValue(dwFlsIndex, lpFlsData?.getPointer(this)) }

fun FlsFree(dwFlsIndex: UInt): Int = proc(procs, 8, "KERNEL32.dll", "FlsFree").toCPointer<CFunction<(Int) -> Int>>()!!(dwFlsIndex.toInt())

fun IsThreadAFiber(): Int = proc(procs, 9, "KERNEL32.dll", "IsThreadAFiber").toCPointer<CFunction<() -> Int>>()!!()

fun FlsGetValue2(dwTlsIndex: UInt): COpaquePointer? = proc(procs, 10, "KERNEL32.dll", "FlsGetValue2").toCPointer<CFunction<(Int) -> Long>>()!!(dwTlsIndex.toInt()).toCPointer<COpaque>()

fun InitializeSRWLock(SRWLock: CPointer<*>?): Unit = proc(procs, 11, "KERNEL32.dll", "InitializeSRWLock").toCPointer<CFunction<(Long) -> Unit>>()!!(address(SRWLock))

fun InitializeSRWLock(SRWLock: CValuesRef<*>?): Unit = memScoped { InitializeSRWLock(SRWLock?.getPointer(this)) }

fun ReleaseSRWLockExclusive(SRWLock: CPointer<*>?): Unit = proc(procs, 12, "KERNEL32.dll", "ReleaseSRWLockExclusive").toCPointer<CFunction<(Long) -> Unit>>()!!(address(SRWLock))

fun ReleaseSRWLockExclusive(SRWLock: CValuesRef<*>?): Unit = memScoped { ReleaseSRWLockExclusive(SRWLock?.getPointer(this)) }

fun ReleaseSRWLockShared(SRWLock: CPointer<*>?): Unit = proc(procs, 13, "KERNEL32.dll", "ReleaseSRWLockShared").toCPointer<CFunction<(Long) -> Unit>>()!!(address(SRWLock))

fun ReleaseSRWLockShared(SRWLock: CValuesRef<*>?): Unit = memScoped { ReleaseSRWLockShared(SRWLock?.getPointer(this)) }

fun AcquireSRWLockExclusive(SRWLock: CPointer<*>?): Unit = proc(procs, 14, "KERNEL32.dll", "AcquireSRWLockExclusive").toCPointer<CFunction<(Long) -> Unit>>()!!(address(SRWLock))

fun AcquireSRWLockExclusive(SRWLock: CValuesRef<*>?): Unit = memScoped { AcquireSRWLockExclusive(SRWLock?.getPointer(this)) }

fun AcquireSRWLockShared(SRWLock: CPointer<*>?): Unit = proc(procs, 15, "KERNEL32.dll", "AcquireSRWLockShared").toCPointer<CFunction<(Long) -> Unit>>()!!(address(SRWLock))

fun AcquireSRWLockShared(SRWLock: CValuesRef<*>?): Unit = memScoped { AcquireSRWLockShared(SRWLock?.getPointer(this)) }

fun TryAcquireSRWLockExclusive(SRWLock: CPointer<*>?): UByte = proc(procs, 16, "KERNEL32.dll", "TryAcquireSRWLockExclusive").toCPointer<CFunction<(Long) -> Int>>()!!(address(SRWLock)).toUByte()

fun TryAcquireSRWLockExclusive(SRWLock: CValuesRef<*>?): UByte = memScoped { TryAcquireSRWLockExclusive(SRWLock?.getPointer(this)) }

fun TryAcquireSRWLockShared(SRWLock: CPointer<*>?): UByte = proc(procs, 17, "KERNEL32.dll", "TryAcquireSRWLockShared").toCPointer<CFunction<(Long) -> Int>>()!!(address(SRWLock)).toUByte()

fun TryAcquireSRWLockShared(SRWLock: CValuesRef<*>?): UByte = memScoped { TryAcquireSRWLockShared(SRWLock?.getPointer(this)) }

fun InitializeCriticalSection(lpCriticalSection: CPointer<*>?): Unit = proc(procs, 18, "KERNEL32.dll", "InitializeCriticalSection").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpCriticalSection))

fun InitializeCriticalSection(lpCriticalSection: CValuesRef<*>?): Unit = memScoped { InitializeCriticalSection(lpCriticalSection?.getPointer(this)) }

fun EnterCriticalSection(lpCriticalSection: CPointer<*>?): Unit = proc(procs, 19, "KERNEL32.dll", "EnterCriticalSection").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpCriticalSection))

fun EnterCriticalSection(lpCriticalSection: CValuesRef<*>?): Unit = memScoped { EnterCriticalSection(lpCriticalSection?.getPointer(this)) }

fun LeaveCriticalSection(lpCriticalSection: CPointer<*>?): Unit = proc(procs, 20, "KERNEL32.dll", "LeaveCriticalSection").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpCriticalSection))

fun LeaveCriticalSection(lpCriticalSection: CValuesRef<*>?): Unit = memScoped { LeaveCriticalSection(lpCriticalSection?.getPointer(this)) }

fun InitializeCriticalSectionAndSpinCount(lpCriticalSection: CPointer<*>?, dwSpinCount: UInt): Int = proc(procs, 21, "KERNEL32.dll", "InitializeCriticalSectionAndSpinCount").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpCriticalSection), dwSpinCount.toInt())

fun InitializeCriticalSectionAndSpinCount(lpCriticalSection: CValuesRef<*>?, dwSpinCount: UInt): Int = memScoped { InitializeCriticalSectionAndSpinCount(lpCriticalSection?.getPointer(this), dwSpinCount) }

fun InitializeCriticalSectionEx(lpCriticalSection: CPointer<*>?, dwSpinCount: UInt, Flags: UInt): Int = proc(procs, 22, "KERNEL32.dll", "InitializeCriticalSectionEx").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpCriticalSection), dwSpinCount.toInt(), Flags.toInt())

fun InitializeCriticalSectionEx(lpCriticalSection: CValuesRef<*>?, dwSpinCount: UInt, Flags: UInt): Int = memScoped { InitializeCriticalSectionEx(lpCriticalSection?.getPointer(this), dwSpinCount, Flags) }

fun SetCriticalSectionSpinCount(lpCriticalSection: CPointer<*>?, dwSpinCount: UInt): UInt = proc(procs, 23, "KERNEL32.dll", "SetCriticalSectionSpinCount").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpCriticalSection), dwSpinCount.toInt()).toUInt()

fun SetCriticalSectionSpinCount(lpCriticalSection: CValuesRef<*>?, dwSpinCount: UInt): UInt = memScoped { SetCriticalSectionSpinCount(lpCriticalSection?.getPointer(this), dwSpinCount) }

fun TryEnterCriticalSection(lpCriticalSection: CPointer<*>?): Int = proc(procs, 24, "KERNEL32.dll", "TryEnterCriticalSection").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpCriticalSection))

fun TryEnterCriticalSection(lpCriticalSection: CValuesRef<*>?): Int = memScoped { TryEnterCriticalSection(lpCriticalSection?.getPointer(this)) }

fun DeleteCriticalSection(lpCriticalSection: CPointer<*>?): Unit = proc(procs, 25, "KERNEL32.dll", "DeleteCriticalSection").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpCriticalSection))

fun DeleteCriticalSection(lpCriticalSection: CValuesRef<*>?): Unit = memScoped { DeleteCriticalSection(lpCriticalSection?.getPointer(this)) }

fun InitOnceInitialize(InitOnce: CPointer<*>?): Unit = proc(procs, 26, "KERNEL32.dll", "InitOnceInitialize").toCPointer<CFunction<(Long) -> Unit>>()!!(address(InitOnce))

fun InitOnceInitialize(InitOnce: CValuesRef<*>?): Unit = memScoped { InitOnceInitialize(InitOnce?.getPointer(this)) }

fun InitOnceExecuteOnce(InitOnce: CPointer<*>?, InitFn: CPointer<*>?, Parameter: CPointer<*>?, Context: CPointer<*>?): Int = proc(procs, 27, "KERNEL32.dll", "InitOnceExecuteOnce").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(InitOnce), address(InitFn), address(Parameter), address(Context))

fun InitOnceExecuteOnce(InitOnce: CValuesRef<*>?, InitFn: CValuesRef<*>?, Parameter: CValuesRef<*>?, Context: CValuesRef<*>?): Int = memScoped { InitOnceExecuteOnce(InitOnce?.getPointer(this), InitFn?.getPointer(this), Parameter?.getPointer(this), Context?.getPointer(this)) }

fun InitOnceBeginInitialize(lpInitOnce: CPointer<*>?, dwFlags: UInt, fPending: CPointer<*>?, lpContext: CPointer<*>?): Int = proc(procs, 28, "KERNEL32.dll", "InitOnceBeginInitialize").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(lpInitOnce), dwFlags.toInt(), address(fPending), address(lpContext))

fun InitOnceBeginInitialize(lpInitOnce: CValuesRef<*>?, dwFlags: UInt, fPending: CValuesRef<*>?, lpContext: CValuesRef<*>?): Int = memScoped { InitOnceBeginInitialize(lpInitOnce?.getPointer(this), dwFlags, fPending?.getPointer(this), lpContext?.getPointer(this)) }

fun InitOnceComplete(lpInitOnce: CPointer<*>?, dwFlags: UInt, lpContext: CPointer<*>?): Int = proc(procs, 29, "KERNEL32.dll", "InitOnceComplete").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(lpInitOnce), dwFlags.toInt(), address(lpContext))

fun InitOnceComplete(lpInitOnce: CValuesRef<*>?, dwFlags: UInt, lpContext: CValuesRef<*>?): Int = memScoped { InitOnceComplete(lpInitOnce?.getPointer(this), dwFlags, lpContext?.getPointer(this)) }

fun InitializeConditionVariable(ConditionVariable: CPointer<*>?): Unit = proc(procs, 30, "KERNEL32.dll", "InitializeConditionVariable").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ConditionVariable))

fun InitializeConditionVariable(ConditionVariable: CValuesRef<*>?): Unit = memScoped { InitializeConditionVariable(ConditionVariable?.getPointer(this)) }

fun WakeConditionVariable(ConditionVariable: CPointer<*>?): Unit = proc(procs, 31, "KERNEL32.dll", "WakeConditionVariable").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ConditionVariable))

fun WakeConditionVariable(ConditionVariable: CValuesRef<*>?): Unit = memScoped { WakeConditionVariable(ConditionVariable?.getPointer(this)) }

fun WakeAllConditionVariable(ConditionVariable: CPointer<*>?): Unit = proc(procs, 32, "KERNEL32.dll", "WakeAllConditionVariable").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ConditionVariable))

fun WakeAllConditionVariable(ConditionVariable: CValuesRef<*>?): Unit = memScoped { WakeAllConditionVariable(ConditionVariable?.getPointer(this)) }

fun SleepConditionVariableCS(ConditionVariable: CPointer<*>?, CriticalSection: CPointer<*>?, dwMilliseconds: UInt): Int = proc(procs, 33, "KERNEL32.dll", "SleepConditionVariableCS").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(ConditionVariable), address(CriticalSection), dwMilliseconds.toInt())

fun SleepConditionVariableCS(ConditionVariable: CValuesRef<*>?, CriticalSection: CValuesRef<*>?, dwMilliseconds: UInt): Int = memScoped { SleepConditionVariableCS(ConditionVariable?.getPointer(this), CriticalSection?.getPointer(this), dwMilliseconds) }

fun SleepConditionVariableSRW(ConditionVariable: CPointer<*>?, SRWLock: CPointer<*>?, dwMilliseconds: UInt, Flags: UInt): Int = proc(procs, 34, "KERNEL32.dll", "SleepConditionVariableSRW").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(ConditionVariable), address(SRWLock), dwMilliseconds.toInt(), Flags.toInt())

fun SleepConditionVariableSRW(ConditionVariable: CValuesRef<*>?, SRWLock: CValuesRef<*>?, dwMilliseconds: UInt, Flags: UInt): Int = memScoped { SleepConditionVariableSRW(ConditionVariable?.getPointer(this), SRWLock?.getPointer(this), dwMilliseconds, Flags) }

fun SetEvent(hEvent: CPointer<*>?): Int = proc(procs, 35, "KERNEL32.dll", "SetEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEvent))

fun SetEvent(hEvent: CValuesRef<*>?): Int = memScoped { SetEvent(hEvent?.getPointer(this)) }

fun ResetEvent(hEvent: CPointer<*>?): Int = proc(procs, 36, "KERNEL32.dll", "ResetEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEvent))

fun ResetEvent(hEvent: CValuesRef<*>?): Int = memScoped { ResetEvent(hEvent?.getPointer(this)) }

fun ReleaseSemaphore(hSemaphore: CPointer<*>?, lReleaseCount: Int, lpPreviousCount: CPointer<*>?): Int = proc(procs, 37, "KERNEL32.dll", "ReleaseSemaphore").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(hSemaphore), lReleaseCount, address(lpPreviousCount))

fun ReleaseSemaphore(hSemaphore: CValuesRef<*>?, lReleaseCount: Int, lpPreviousCount: CValuesRef<*>?): Int = memScoped { ReleaseSemaphore(hSemaphore?.getPointer(this), lReleaseCount, lpPreviousCount?.getPointer(this)) }

fun ReleaseMutex(hMutex: CPointer<*>?): Int = proc(procs, 38, "KERNEL32.dll", "ReleaseMutex").toCPointer<CFunction<(Long) -> Int>>()!!(address(hMutex))

fun ReleaseMutex(hMutex: CValuesRef<*>?): Int = memScoped { ReleaseMutex(hMutex?.getPointer(this)) }

fun WaitForSingleObject(hHandle: CPointer<*>?, dwMilliseconds: UInt): UInt = proc(procs, 39, "KERNEL32.dll", "WaitForSingleObject").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hHandle), dwMilliseconds.toInt()).toUInt()

fun WaitForSingleObject(hHandle: CValuesRef<*>?, dwMilliseconds: UInt): UInt = memScoped { WaitForSingleObject(hHandle?.getPointer(this), dwMilliseconds) }

fun SleepEx(dwMilliseconds: UInt, bAlertable: Int): UInt = proc(procs, 40, "KERNEL32.dll", "SleepEx").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwMilliseconds.toInt(), bAlertable).toUInt()

fun WaitForSingleObjectEx(hHandle: CPointer<*>?, dwMilliseconds: UInt, bAlertable: Int): UInt = proc(procs, 41, "KERNEL32.dll", "WaitForSingleObjectEx").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(hHandle), dwMilliseconds.toInt(), bAlertable).toUInt()

fun WaitForSingleObjectEx(hHandle: CValuesRef<*>?, dwMilliseconds: UInt, bAlertable: Int): UInt = memScoped { WaitForSingleObjectEx(hHandle?.getPointer(this), dwMilliseconds, bAlertable) }

fun WaitForMultipleObjectsEx(nCount: UInt, lpHandles: CPointer<*>?, bWaitAll: Int, dwMilliseconds: UInt, bAlertable: Int): UInt = proc(procs, 42, "KERNEL32.dll", "WaitForMultipleObjectsEx").toCPointer<CFunction<(Int, Long, Int, Int, Int) -> Int>>()!!(nCount.toInt(), address(lpHandles), bWaitAll, dwMilliseconds.toInt(), bAlertable).toUInt()

fun WaitForMultipleObjectsEx(nCount: UInt, lpHandles: CValuesRef<*>?, bWaitAll: Int, dwMilliseconds: UInt, bAlertable: Int): UInt = memScoped { WaitForMultipleObjectsEx(nCount, lpHandles?.getPointer(this), bWaitAll, dwMilliseconds, bAlertable) }

fun CreateMutexA(lpMutexAttributes: CPointer<*>?, bInitialOwner: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 43, "KERNEL32.dll", "CreateMutexA").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(lpMutexAttributes), bInitialOwner, address(lpName)).toCPointer<COpaque>()

fun CreateMutexA(lpMutexAttributes: CValuesRef<*>?, bInitialOwner: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateMutexA(lpMutexAttributes?.getPointer(this), bInitialOwner, lpName?.getPointer(this)) }

fun CreateMutexW(lpMutexAttributes: CPointer<*>?, bInitialOwner: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 44, "KERNEL32.dll", "CreateMutexW").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(lpMutexAttributes), bInitialOwner, address(lpName)).toCPointer<COpaque>()

fun CreateMutexW(lpMutexAttributes: CValuesRef<*>?, bInitialOwner: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateMutexW(lpMutexAttributes?.getPointer(this), bInitialOwner, lpName?.getPointer(this)) }

fun OpenMutexW(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 45, "KERNEL32.dll", "OpenMutexW").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpName)).toCPointer<COpaque>()

fun OpenMutexW(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenMutexW(dwDesiredAccess, bInheritHandle, lpName?.getPointer(this)) }

fun CreateEventA(lpEventAttributes: CPointer<*>?, bManualReset: Int, bInitialState: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 46, "KERNEL32.dll", "CreateEventA").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(lpEventAttributes), bManualReset, bInitialState, address(lpName)).toCPointer<COpaque>()

fun CreateEventA(lpEventAttributes: CValuesRef<*>?, bManualReset: Int, bInitialState: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateEventA(lpEventAttributes?.getPointer(this), bManualReset, bInitialState, lpName?.getPointer(this)) }

fun CreateEventW(lpEventAttributes: CPointer<*>?, bManualReset: Int, bInitialState: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 47, "KERNEL32.dll", "CreateEventW").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(lpEventAttributes), bManualReset, bInitialState, address(lpName)).toCPointer<COpaque>()

fun CreateEventW(lpEventAttributes: CValuesRef<*>?, bManualReset: Int, bInitialState: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateEventW(lpEventAttributes?.getPointer(this), bManualReset, bInitialState, lpName?.getPointer(this)) }

fun OpenEventA(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 48, "KERNEL32.dll", "OpenEventA").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpName)).toCPointer<COpaque>()

fun OpenEventA(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenEventA(dwDesiredAccess, bInheritHandle, lpName?.getPointer(this)) }

fun OpenEventW(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 49, "KERNEL32.dll", "OpenEventW").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpName)).toCPointer<COpaque>()

fun OpenEventW(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenEventW(dwDesiredAccess, bInheritHandle, lpName?.getPointer(this)) }

fun OpenSemaphoreW(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 50, "KERNEL32.dll", "OpenSemaphoreW").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpName)).toCPointer<COpaque>()

fun OpenSemaphoreW(dwDesiredAccess: UInt, bInheritHandle: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenSemaphoreW(dwDesiredAccess, bInheritHandle, lpName?.getPointer(this)) }

fun OpenWaitableTimerW(dwDesiredAccess: UInt, bInheritHandle: Int, lpTimerName: CPointer<*>?): COpaquePointer? = proc(procs, 51, "KERNEL32.dll", "OpenWaitableTimerW").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpTimerName)).toCPointer<COpaque>()

fun OpenWaitableTimerW(dwDesiredAccess: UInt, bInheritHandle: Int, lpTimerName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenWaitableTimerW(dwDesiredAccess, bInheritHandle, lpTimerName?.getPointer(this)) }

fun SetWaitableTimerEx(hTimer: CPointer<*>?, lpDueTime: CPointer<*>?, lPeriod: Int, pfnCompletionRoutine: CPointer<*>?, lpArgToCompletionRoutine: CPointer<*>?, WakeContext: CPointer<*>?, TolerableDelay: UInt): Int = proc(procs, 52, "KERNEL32.dll", "SetWaitableTimerEx").toCPointer<CFunction<(Long, Long, Int, Long, Long, Long, Int) -> Int>>()!!(address(hTimer), address(lpDueTime), lPeriod, address(pfnCompletionRoutine), address(lpArgToCompletionRoutine), address(WakeContext), TolerableDelay.toInt())

fun SetWaitableTimerEx(hTimer: CValuesRef<*>?, lpDueTime: CValuesRef<*>?, lPeriod: Int, pfnCompletionRoutine: CValuesRef<*>?, lpArgToCompletionRoutine: CValuesRef<*>?, WakeContext: CValuesRef<*>?, TolerableDelay: UInt): Int = memScoped { SetWaitableTimerEx(hTimer?.getPointer(this), lpDueTime?.getPointer(this), lPeriod, pfnCompletionRoutine?.getPointer(this), lpArgToCompletionRoutine?.getPointer(this), WakeContext?.getPointer(this), TolerableDelay) }

fun SetWaitableTimer(hTimer: CPointer<*>?, lpDueTime: CPointer<*>?, lPeriod: Int, pfnCompletionRoutine: CPointer<*>?, lpArgToCompletionRoutine: CPointer<*>?, fResume: Int): Int = proc(procs, 53, "KERNEL32.dll", "SetWaitableTimer").toCPointer<CFunction<(Long, Long, Int, Long, Long, Int) -> Int>>()!!(address(hTimer), address(lpDueTime), lPeriod, address(pfnCompletionRoutine), address(lpArgToCompletionRoutine), fResume)

fun SetWaitableTimer(hTimer: CValuesRef<*>?, lpDueTime: CValuesRef<*>?, lPeriod: Int, pfnCompletionRoutine: CValuesRef<*>?, lpArgToCompletionRoutine: CValuesRef<*>?, fResume: Int): Int = memScoped { SetWaitableTimer(hTimer?.getPointer(this), lpDueTime?.getPointer(this), lPeriod, pfnCompletionRoutine?.getPointer(this), lpArgToCompletionRoutine?.getPointer(this), fResume) }

fun CancelWaitableTimer(hTimer: CPointer<*>?): Int = proc(procs, 54, "KERNEL32.dll", "CancelWaitableTimer").toCPointer<CFunction<(Long) -> Int>>()!!(address(hTimer))

fun CancelWaitableTimer(hTimer: CValuesRef<*>?): Int = memScoped { CancelWaitableTimer(hTimer?.getPointer(this)) }

fun CreateMutexExA(lpMutexAttributes: CPointer<*>?, lpName: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 55, "KERNEL32.dll", "CreateMutexExA").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(lpMutexAttributes), address(lpName), dwFlags.toInt(), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun CreateMutexExA(lpMutexAttributes: CValuesRef<*>?, lpName: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = memScoped { CreateMutexExA(lpMutexAttributes?.getPointer(this), lpName?.getPointer(this), dwFlags, dwDesiredAccess) }

fun CreateMutexExW(lpMutexAttributes: CPointer<*>?, lpName: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 56, "KERNEL32.dll", "CreateMutexExW").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(lpMutexAttributes), address(lpName), dwFlags.toInt(), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun CreateMutexExW(lpMutexAttributes: CValuesRef<*>?, lpName: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = memScoped { CreateMutexExW(lpMutexAttributes?.getPointer(this), lpName?.getPointer(this), dwFlags, dwDesiredAccess) }

fun CreateEventExA(lpEventAttributes: CPointer<*>?, lpName: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 57, "KERNEL32.dll", "CreateEventExA").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(lpEventAttributes), address(lpName), dwFlags.toInt(), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun CreateEventExA(lpEventAttributes: CValuesRef<*>?, lpName: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = memScoped { CreateEventExA(lpEventAttributes?.getPointer(this), lpName?.getPointer(this), dwFlags, dwDesiredAccess) }

fun CreateEventExW(lpEventAttributes: CPointer<*>?, lpName: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 58, "KERNEL32.dll", "CreateEventExW").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(lpEventAttributes), address(lpName), dwFlags.toInt(), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun CreateEventExW(lpEventAttributes: CValuesRef<*>?, lpName: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = memScoped { CreateEventExW(lpEventAttributes?.getPointer(this), lpName?.getPointer(this), dwFlags, dwDesiredAccess) }

fun CreateSemaphoreExW(lpSemaphoreAttributes: CPointer<*>?, lInitialCount: Int, lMaximumCount: Int, lpName: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 59, "KERNEL32.dll", "CreateSemaphoreExW").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int) -> Long>>()!!(address(lpSemaphoreAttributes), lInitialCount, lMaximumCount, address(lpName), dwFlags.toInt(), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun CreateSemaphoreExW(lpSemaphoreAttributes: CValuesRef<*>?, lInitialCount: Int, lMaximumCount: Int, lpName: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = memScoped { CreateSemaphoreExW(lpSemaphoreAttributes?.getPointer(this), lInitialCount, lMaximumCount, lpName?.getPointer(this), dwFlags, dwDesiredAccess) }

fun CreateWaitableTimerExW(lpTimerAttributes: CPointer<*>?, lpTimerName: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 60, "KERNEL32.dll", "CreateWaitableTimerExW").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(lpTimerAttributes), address(lpTimerName), dwFlags.toInt(), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun CreateWaitableTimerExW(lpTimerAttributes: CValuesRef<*>?, lpTimerName: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = memScoped { CreateWaitableTimerExW(lpTimerAttributes?.getPointer(this), lpTimerName?.getPointer(this), dwFlags, dwDesiredAccess) }

fun EnterSynchronizationBarrier(lpBarrier: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 61, "KERNEL32.dll", "EnterSynchronizationBarrier").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpBarrier), dwFlags.toInt())

fun EnterSynchronizationBarrier(lpBarrier: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { EnterSynchronizationBarrier(lpBarrier?.getPointer(this), dwFlags) }

fun InitializeSynchronizationBarrier(lpBarrier: CPointer<*>?, lTotalThreads: Int, lSpinCount: Int): Int = proc(procs, 62, "KERNEL32.dll", "InitializeSynchronizationBarrier").toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(lpBarrier), lTotalThreads, lSpinCount)

fun InitializeSynchronizationBarrier(lpBarrier: CValuesRef<*>?, lTotalThreads: Int, lSpinCount: Int): Int = memScoped { InitializeSynchronizationBarrier(lpBarrier?.getPointer(this), lTotalThreads, lSpinCount) }

fun DeleteSynchronizationBarrier(lpBarrier: CPointer<*>?): Int = proc(procs, 63, "KERNEL32.dll", "DeleteSynchronizationBarrier").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpBarrier))

fun DeleteSynchronizationBarrier(lpBarrier: CValuesRef<*>?): Int = memScoped { DeleteSynchronizationBarrier(lpBarrier?.getPointer(this)) }

fun Sleep(dwMilliseconds: UInt): Unit = proc(procs, 64, "KERNEL32.dll", "Sleep").toCPointer<CFunction<(Int) -> Unit>>()!!(dwMilliseconds.toInt())

fun WaitOnAddress(Address: CPointer<*>?, CompareAddress: CPointer<*>?, AddressSize: ULong, dwMilliseconds: UInt): Int = proc(procs, 65, "api-ms-win-core-synch-l1-2-0.dll", "WaitOnAddress").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(Address), address(CompareAddress), AddressSize.toLong(), dwMilliseconds.toInt())

fun WaitOnAddress(Address: CValuesRef<*>?, CompareAddress: CValuesRef<*>?, AddressSize: ULong, dwMilliseconds: UInt): Int = memScoped { WaitOnAddress(Address?.getPointer(this), CompareAddress?.getPointer(this), AddressSize, dwMilliseconds) }

fun WakeByAddressSingle(Address: CPointer<*>?): Unit = proc(procs, 66, "api-ms-win-core-synch-l1-2-0.dll", "WakeByAddressSingle").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Address))

fun WakeByAddressSingle(Address: CValuesRef<*>?): Unit = memScoped { WakeByAddressSingle(Address?.getPointer(this)) }

fun WakeByAddressAll(Address: CPointer<*>?): Unit = proc(procs, 67, "api-ms-win-core-synch-l1-2-0.dll", "WakeByAddressAll").toCPointer<CFunction<(Long) -> Unit>>()!!(address(Address))

fun WakeByAddressAll(Address: CValuesRef<*>?): Unit = memScoped { WakeByAddressAll(Address?.getPointer(this)) }

fun WaitForMultipleObjects(nCount: UInt, lpHandles: CPointer<*>?, bWaitAll: Int, dwMilliseconds: UInt): UInt = proc(procs, 68, "KERNEL32.dll", "WaitForMultipleObjects").toCPointer<CFunction<(Int, Long, Int, Int) -> Int>>()!!(nCount.toInt(), address(lpHandles), bWaitAll, dwMilliseconds.toInt()).toUInt()

fun WaitForMultipleObjects(nCount: UInt, lpHandles: CValuesRef<*>?, bWaitAll: Int, dwMilliseconds: UInt): UInt = memScoped { WaitForMultipleObjects(nCount, lpHandles?.getPointer(this), bWaitAll, dwMilliseconds) }

fun CreateSemaphoreW(lpSemaphoreAttributes: CPointer<*>?, lInitialCount: Int, lMaximumCount: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 69, "KERNEL32.dll", "CreateSemaphoreW").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(lpSemaphoreAttributes), lInitialCount, lMaximumCount, address(lpName)).toCPointer<COpaque>()

fun CreateSemaphoreW(lpSemaphoreAttributes: CValuesRef<*>?, lInitialCount: Int, lMaximumCount: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateSemaphoreW(lpSemaphoreAttributes?.getPointer(this), lInitialCount, lMaximumCount, lpName?.getPointer(this)) }

fun CreateWaitableTimerW(lpTimerAttributes: CPointer<*>?, bManualReset: Int, lpTimerName: CPointer<*>?): COpaquePointer? = proc(procs, 70, "KERNEL32.dll", "CreateWaitableTimerW").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(lpTimerAttributes), bManualReset, address(lpTimerName)).toCPointer<COpaque>()

fun CreateWaitableTimerW(lpTimerAttributes: CValuesRef<*>?, bManualReset: Int, lpTimerName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateWaitableTimerW(lpTimerAttributes?.getPointer(this), bManualReset, lpTimerName?.getPointer(this)) }

fun InitializeSListHead(ListHead: CPointer<*>?): Unit = proc(procs, 71, "KERNEL32.dll", "InitializeSListHead").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ListHead))

fun InitializeSListHead(ListHead: CValuesRef<*>?): Unit = memScoped { InitializeSListHead(ListHead?.getPointer(this)) }

fun InterlockedPopEntrySList(ListHead: CPointer<*>?): COpaquePointer? = proc(procs, 72, "KERNEL32.dll", "InterlockedPopEntrySList").toCPointer<CFunction<(Long) -> Long>>()!!(address(ListHead)).toCPointer<COpaque>()

fun InterlockedPopEntrySList(ListHead: CValuesRef<*>?): COpaquePointer? = memScoped { InterlockedPopEntrySList(ListHead?.getPointer(this)) }

fun InterlockedPushEntrySList(ListHead: CPointer<*>?, ListEntry: CPointer<*>?): COpaquePointer? = proc(procs, 73, "KERNEL32.dll", "InterlockedPushEntrySList").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(ListHead), address(ListEntry)).toCPointer<COpaque>()

fun InterlockedPushEntrySList(ListHead: CValuesRef<*>?, ListEntry: CValuesRef<*>?): COpaquePointer? = memScoped { InterlockedPushEntrySList(ListHead?.getPointer(this), ListEntry?.getPointer(this)) }

fun InterlockedPushListSListEx(ListHead: CPointer<*>?, List: CPointer<*>?, ListEnd: CPointer<*>?, Count: UInt): COpaquePointer? = proc(procs, 74, "KERNEL32.dll", "InterlockedPushListSListEx").toCPointer<CFunction<(Long, Long, Long, Int) -> Long>>()!!(address(ListHead), address(List), address(ListEnd), Count.toInt()).toCPointer<COpaque>()

fun InterlockedPushListSListEx(ListHead: CValuesRef<*>?, List: CValuesRef<*>?, ListEnd: CValuesRef<*>?, Count: UInt): COpaquePointer? = memScoped { InterlockedPushListSListEx(ListHead?.getPointer(this), List?.getPointer(this), ListEnd?.getPointer(this), Count) }

fun InterlockedFlushSList(ListHead: CPointer<*>?): COpaquePointer? = proc(procs, 75, "KERNEL32.dll", "InterlockedFlushSList").toCPointer<CFunction<(Long) -> Long>>()!!(address(ListHead)).toCPointer<COpaque>()

fun InterlockedFlushSList(ListHead: CValuesRef<*>?): COpaquePointer? = memScoped { InterlockedFlushSList(ListHead?.getPointer(this)) }

fun QueryDepthSList(ListHead: CPointer<*>?): UShort = proc(procs, 76, "KERNEL32.dll", "QueryDepthSList").toCPointer<CFunction<(Long) -> Int>>()!!(address(ListHead)).toUShort()

fun QueryDepthSList(ListHead: CValuesRef<*>?): UShort = memScoped { QueryDepthSList(ListHead?.getPointer(this)) }

fun QueueUserAPC(pfnAPC: CPointer<*>?, hThread: CPointer<*>?, dwData: ULong): UInt = proc(procs, 77, "KERNEL32.dll", "QueueUserAPC").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pfnAPC), address(hThread), dwData.toLong()).toUInt()

fun QueueUserAPC(pfnAPC: CValuesRef<*>?, hThread: CValuesRef<*>?, dwData: ULong): UInt = memScoped { QueueUserAPC(pfnAPC?.getPointer(this), hThread?.getPointer(this), dwData) }

fun QueueUserAPC2(ApcRoutine: CPointer<*>?, Thread: CPointer<*>?, Data: ULong, Flags: Int): Int = proc(procs, 78, "KERNEL32.dll", "QueueUserAPC2").toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(ApcRoutine), address(Thread), Data.toLong(), Flags)

fun QueueUserAPC2(ApcRoutine: CValuesRef<*>?, Thread: CValuesRef<*>?, Data: ULong, Flags: Int): Int = memScoped { QueueUserAPC2(ApcRoutine?.getPointer(this), Thread?.getPointer(this), Data, Flags) }

fun GetProcessTimes(hProcess: CPointer<*>?, lpCreationTime: CPointer<*>?, lpExitTime: CPointer<*>?, lpKernelTime: CPointer<*>?, lpUserTime: CPointer<*>?): Int = proc(procs, 79, "KERNEL32.dll", "GetProcessTimes").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hProcess), address(lpCreationTime), address(lpExitTime), address(lpKernelTime), address(lpUserTime))

fun GetProcessTimes(hProcess: CValuesRef<*>?, lpCreationTime: CValuesRef<*>?, lpExitTime: CValuesRef<*>?, lpKernelTime: CValuesRef<*>?, lpUserTime: CValuesRef<*>?): Int = memScoped { GetProcessTimes(hProcess?.getPointer(this), lpCreationTime?.getPointer(this), lpExitTime?.getPointer(this), lpKernelTime?.getPointer(this), lpUserTime?.getPointer(this)) }

fun GetCurrentProcess(): COpaquePointer? = proc(procs, 80, "KERNEL32.dll", "GetCurrentProcess").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetCurrentProcessId(): UInt = proc(procs, 81, "KERNEL32.dll", "GetCurrentProcessId").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun ExitProcess(uExitCode: UInt): Unit = proc(procs, 82, "KERNEL32.dll", "ExitProcess").toCPointer<CFunction<(Int) -> Unit>>()!!(uExitCode.toInt())

fun TerminateProcess(hProcess: CPointer<*>?, uExitCode: UInt): Int = proc(procs, 83, "KERNEL32.dll", "TerminateProcess").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hProcess), uExitCode.toInt())

fun TerminateProcess(hProcess: CValuesRef<*>?, uExitCode: UInt): Int = memScoped { TerminateProcess(hProcess?.getPointer(this), uExitCode) }

fun GetExitCodeProcess(hProcess: CPointer<*>?, lpExitCode: CPointer<*>?): Int = proc(procs, 84, "KERNEL32.dll", "GetExitCodeProcess").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(lpExitCode))

fun GetExitCodeProcess(hProcess: CValuesRef<*>?, lpExitCode: CValuesRef<*>?): Int = memScoped { GetExitCodeProcess(hProcess?.getPointer(this), lpExitCode?.getPointer(this)) }

fun SwitchToThread(): Int = proc(procs, 85, "KERNEL32.dll", "SwitchToThread").toCPointer<CFunction<() -> Int>>()!!()

fun CreateThread(lpThreadAttributes: CPointer<*>?, dwStackSize: ULong, lpStartAddress: CPointer<*>?, lpParameter: CPointer<*>?, dwCreationFlags: UInt, lpThreadId: CPointer<*>?): COpaquePointer? = proc(procs, 86, "KERNEL32.dll", "CreateThread").toCPointer<CFunction<(Long, Long, Long, Long, Int, Long) -> Long>>()!!(address(lpThreadAttributes), dwStackSize.toLong(), address(lpStartAddress), address(lpParameter), dwCreationFlags.toInt(), address(lpThreadId)).toCPointer<COpaque>()

fun CreateThread(lpThreadAttributes: CValuesRef<*>?, dwStackSize: ULong, lpStartAddress: CValuesRef<*>?, lpParameter: CValuesRef<*>?, dwCreationFlags: UInt, lpThreadId: CValuesRef<*>?): COpaquePointer? = memScoped { CreateThread(lpThreadAttributes?.getPointer(this), dwStackSize, lpStartAddress?.getPointer(this), lpParameter?.getPointer(this), dwCreationFlags, lpThreadId?.getPointer(this)) }

fun CreateRemoteThread(hProcess: CPointer<*>?, lpThreadAttributes: CPointer<*>?, dwStackSize: ULong, lpStartAddress: CPointer<*>?, lpParameter: CPointer<*>?, dwCreationFlags: UInt, lpThreadId: CPointer<*>?): COpaquePointer? = proc(procs, 87, "KERNEL32.dll", "CreateRemoteThread").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long) -> Long>>()!!(address(hProcess), address(lpThreadAttributes), dwStackSize.toLong(), address(lpStartAddress), address(lpParameter), dwCreationFlags.toInt(), address(lpThreadId)).toCPointer<COpaque>()

fun CreateRemoteThread(hProcess: CValuesRef<*>?, lpThreadAttributes: CValuesRef<*>?, dwStackSize: ULong, lpStartAddress: CValuesRef<*>?, lpParameter: CValuesRef<*>?, dwCreationFlags: UInt, lpThreadId: CValuesRef<*>?): COpaquePointer? = memScoped { CreateRemoteThread(hProcess?.getPointer(this), lpThreadAttributes?.getPointer(this), dwStackSize, lpStartAddress?.getPointer(this), lpParameter?.getPointer(this), dwCreationFlags, lpThreadId?.getPointer(this)) }

fun GetCurrentThread(): COpaquePointer? = proc(procs, 88, "KERNEL32.dll", "GetCurrentThread").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetCurrentThreadId(): UInt = proc(procs, 89, "KERNEL32.dll", "GetCurrentThreadId").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun OpenThread(dwDesiredAccess: UInt, bInheritHandle: Int, dwThreadId: UInt): COpaquePointer? = proc(procs, 90, "KERNEL32.dll", "OpenThread").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, dwThreadId.toInt()).toCPointer<COpaque>()

fun SetThreadPriority(hThread: CPointer<*>?, nPriority: Int): Int = proc(procs, 91, "KERNEL32.dll", "SetThreadPriority").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hThread), nPriority)

fun SetThreadPriority(hThread: CValuesRef<*>?, nPriority: Int): Int = memScoped { SetThreadPriority(hThread?.getPointer(this), nPriority) }

fun SetThreadPriorityBoost(hThread: CPointer<*>?, bDisablePriorityBoost: Int): Int = proc(procs, 92, "KERNEL32.dll", "SetThreadPriorityBoost").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hThread), bDisablePriorityBoost)

fun SetThreadPriorityBoost(hThread: CValuesRef<*>?, bDisablePriorityBoost: Int): Int = memScoped { SetThreadPriorityBoost(hThread?.getPointer(this), bDisablePriorityBoost) }

fun GetThreadPriorityBoost(hThread: CPointer<*>?, pDisablePriorityBoost: CPointer<*>?): Int = proc(procs, 93, "KERNEL32.dll", "GetThreadPriorityBoost").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(pDisablePriorityBoost))

fun GetThreadPriorityBoost(hThread: CValuesRef<*>?, pDisablePriorityBoost: CValuesRef<*>?): Int = memScoped { GetThreadPriorityBoost(hThread?.getPointer(this), pDisablePriorityBoost?.getPointer(this)) }

fun GetThreadPriority(hThread: CPointer<*>?): Int = proc(procs, 94, "KERNEL32.dll", "GetThreadPriority").toCPointer<CFunction<(Long) -> Int>>()!!(address(hThread))

fun GetThreadPriority(hThread: CValuesRef<*>?): Int = memScoped { GetThreadPriority(hThread?.getPointer(this)) }

fun ExitThread(dwExitCode: UInt): Unit = proc(procs, 95, "KERNEL32.dll", "ExitThread").toCPointer<CFunction<(Int) -> Unit>>()!!(dwExitCode.toInt())

fun TerminateThread(hThread: CPointer<*>?, dwExitCode: UInt): Int = proc(procs, 96, "KERNEL32.dll", "TerminateThread").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hThread), dwExitCode.toInt())

fun TerminateThread(hThread: CValuesRef<*>?, dwExitCode: UInt): Int = memScoped { TerminateThread(hThread?.getPointer(this), dwExitCode) }

fun GetExitCodeThread(hThread: CPointer<*>?, lpExitCode: CPointer<*>?): Int = proc(procs, 97, "KERNEL32.dll", "GetExitCodeThread").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(lpExitCode))

fun GetExitCodeThread(hThread: CValuesRef<*>?, lpExitCode: CValuesRef<*>?): Int = memScoped { GetExitCodeThread(hThread?.getPointer(this), lpExitCode?.getPointer(this)) }

fun SuspendThread(hThread: CPointer<*>?): UInt = proc(procs, 98, "KERNEL32.dll", "SuspendThread").toCPointer<CFunction<(Long) -> Int>>()!!(address(hThread)).toUInt()

fun SuspendThread(hThread: CValuesRef<*>?): UInt = memScoped { SuspendThread(hThread?.getPointer(this)) }

fun ResumeThread(hThread: CPointer<*>?): UInt = proc(procs, 99, "KERNEL32.dll", "ResumeThread").toCPointer<CFunction<(Long) -> Int>>()!!(address(hThread)).toUInt()

fun ResumeThread(hThread: CValuesRef<*>?): UInt = memScoped { ResumeThread(hThread?.getPointer(this)) }

fun TlsAlloc(): UInt = proc(procs, 100, "KERNEL32.dll", "TlsAlloc").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun TlsGetValue(dwTlsIndex: UInt): COpaquePointer? = proc(procs, 101, "KERNEL32.dll", "TlsGetValue").toCPointer<CFunction<(Int) -> Long>>()!!(dwTlsIndex.toInt()).toCPointer<COpaque>()

fun TlsSetValue(dwTlsIndex: UInt, lpTlsValue: CPointer<*>?): Int = proc(procs, 102, "KERNEL32.dll", "TlsSetValue").toCPointer<CFunction<(Int, Long) -> Int>>()!!(dwTlsIndex.toInt(), address(lpTlsValue))

fun TlsSetValue(dwTlsIndex: UInt, lpTlsValue: CValuesRef<*>?): Int = memScoped { TlsSetValue(dwTlsIndex, lpTlsValue?.getPointer(this)) }

fun TlsFree(dwTlsIndex: UInt): Int = proc(procs, 103, "KERNEL32.dll", "TlsFree").toCPointer<CFunction<(Int) -> Int>>()!!(dwTlsIndex.toInt())

fun CreateProcessA(lpApplicationName: CPointer<*>?, lpCommandLine: CPointer<*>?, lpProcessAttributes: CPointer<*>?, lpThreadAttributes: CPointer<*>?, bInheritHandles: Int, dwCreationFlags: UInt, lpEnvironment: CPointer<*>?, lpCurrentDirectory: CPointer<*>?, lpStartupInfo: CPointer<*>?, lpProcessInformation: CPointer<*>?): Int = proc(procs, 104, "KERNEL32.dll", "CreateProcessA").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(lpApplicationName), address(lpCommandLine), address(lpProcessAttributes), address(lpThreadAttributes), bInheritHandles, dwCreationFlags.toInt(), address(lpEnvironment), address(lpCurrentDirectory), address(lpStartupInfo), address(lpProcessInformation))

fun CreateProcessA(lpApplicationName: CValuesRef<*>?, lpCommandLine: CValuesRef<*>?, lpProcessAttributes: CValuesRef<*>?, lpThreadAttributes: CValuesRef<*>?, bInheritHandles: Int, dwCreationFlags: UInt, lpEnvironment: CValuesRef<*>?, lpCurrentDirectory: CValuesRef<*>?, lpStartupInfo: CValuesRef<*>?, lpProcessInformation: CValuesRef<*>?): Int = memScoped { CreateProcessA(lpApplicationName?.getPointer(this), lpCommandLine?.getPointer(this), lpProcessAttributes?.getPointer(this), lpThreadAttributes?.getPointer(this), bInheritHandles, dwCreationFlags, lpEnvironment?.getPointer(this), lpCurrentDirectory?.getPointer(this), lpStartupInfo?.getPointer(this), lpProcessInformation?.getPointer(this)) }

fun CreateProcessW(lpApplicationName: CPointer<*>?, lpCommandLine: CPointer<*>?, lpProcessAttributes: CPointer<*>?, lpThreadAttributes: CPointer<*>?, bInheritHandles: Int, dwCreationFlags: UInt, lpEnvironment: CPointer<*>?, lpCurrentDirectory: CPointer<*>?, lpStartupInfo: CPointer<*>?, lpProcessInformation: CPointer<*>?): Int = proc(procs, 105, "KERNEL32.dll", "CreateProcessW").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(lpApplicationName), address(lpCommandLine), address(lpProcessAttributes), address(lpThreadAttributes), bInheritHandles, dwCreationFlags.toInt(), address(lpEnvironment), address(lpCurrentDirectory), address(lpStartupInfo), address(lpProcessInformation))

fun CreateProcessW(lpApplicationName: CValuesRef<*>?, lpCommandLine: CValuesRef<*>?, lpProcessAttributes: CValuesRef<*>?, lpThreadAttributes: CValuesRef<*>?, bInheritHandles: Int, dwCreationFlags: UInt, lpEnvironment: CValuesRef<*>?, lpCurrentDirectory: CValuesRef<*>?, lpStartupInfo: CValuesRef<*>?, lpProcessInformation: CValuesRef<*>?): Int = memScoped { CreateProcessW(lpApplicationName?.getPointer(this), lpCommandLine?.getPointer(this), lpProcessAttributes?.getPointer(this), lpThreadAttributes?.getPointer(this), bInheritHandles, dwCreationFlags, lpEnvironment?.getPointer(this), lpCurrentDirectory?.getPointer(this), lpStartupInfo?.getPointer(this), lpProcessInformation?.getPointer(this)) }

fun SetProcessShutdownParameters(dwLevel: UInt, dwFlags: UInt): Int = proc(procs, 106, "KERNEL32.dll", "SetProcessShutdownParameters").toCPointer<CFunction<(Int, Int) -> Int>>()!!(dwLevel.toInt(), dwFlags.toInt())

fun GetProcessVersion(ProcessId: UInt): UInt = proc(procs, 107, "KERNEL32.dll", "GetProcessVersion").toCPointer<CFunction<(Int) -> Int>>()!!(ProcessId.toInt()).toUInt()

fun GetStartupInfoW(lpStartupInfo: CPointer<*>?): Unit = proc(procs, 108, "KERNEL32.dll", "GetStartupInfoW").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpStartupInfo))

fun GetStartupInfoW(lpStartupInfo: CValuesRef<*>?): Unit = memScoped { GetStartupInfoW(lpStartupInfo?.getPointer(this)) }

fun CreateProcessAsUserW(hToken: CPointer<*>?, lpApplicationName: CPointer<*>?, lpCommandLine: CPointer<*>?, lpProcessAttributes: CPointer<*>?, lpThreadAttributes: CPointer<*>?, bInheritHandles: Int, dwCreationFlags: UInt, lpEnvironment: CPointer<*>?, lpCurrentDirectory: CPointer<*>?, lpStartupInfo: CPointer<*>?, lpProcessInformation: CPointer<*>?): Int = proc(procs, 109, "ADVAPI32.dll", "CreateProcessAsUserW").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(hToken), address(lpApplicationName), address(lpCommandLine), address(lpProcessAttributes), address(lpThreadAttributes), bInheritHandles, dwCreationFlags.toInt(), address(lpEnvironment), address(lpCurrentDirectory), address(lpStartupInfo), address(lpProcessInformation))

fun CreateProcessAsUserW(hToken: CValuesRef<*>?, lpApplicationName: CValuesRef<*>?, lpCommandLine: CValuesRef<*>?, lpProcessAttributes: CValuesRef<*>?, lpThreadAttributes: CValuesRef<*>?, bInheritHandles: Int, dwCreationFlags: UInt, lpEnvironment: CValuesRef<*>?, lpCurrentDirectory: CValuesRef<*>?, lpStartupInfo: CValuesRef<*>?, lpProcessInformation: CValuesRef<*>?): Int = memScoped { CreateProcessAsUserW(hToken?.getPointer(this), lpApplicationName?.getPointer(this), lpCommandLine?.getPointer(this), lpProcessAttributes?.getPointer(this), lpThreadAttributes?.getPointer(this), bInheritHandles, dwCreationFlags, lpEnvironment?.getPointer(this), lpCurrentDirectory?.getPointer(this), lpStartupInfo?.getPointer(this), lpProcessInformation?.getPointer(this)) }

fun SetThreadToken(Thread: CPointer<*>?, Token: CPointer<*>?): Int = proc(procs, 110, "ADVAPI32.dll", "SetThreadToken").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Thread), address(Token))

fun SetThreadToken(Thread: CValuesRef<*>?, Token: CValuesRef<*>?): Int = memScoped { SetThreadToken(Thread?.getPointer(this), Token?.getPointer(this)) }

fun OpenProcessToken(ProcessHandle: CPointer<*>?, DesiredAccess: UInt, TokenHandle: CPointer<*>?): Int = proc(procs, 111, "ADVAPI32.dll", "OpenProcessToken").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(ProcessHandle), DesiredAccess.toInt(), address(TokenHandle))

fun OpenProcessToken(ProcessHandle: CValuesRef<*>?, DesiredAccess: UInt, TokenHandle: CValuesRef<*>?): Int = memScoped { OpenProcessToken(ProcessHandle?.getPointer(this), DesiredAccess, TokenHandle?.getPointer(this)) }

fun OpenThreadToken(ThreadHandle: CPointer<*>?, DesiredAccess: UInt, OpenAsSelf: Int, TokenHandle: CPointer<*>?): Int = proc(procs, 112, "ADVAPI32.dll", "OpenThreadToken").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(ThreadHandle), DesiredAccess.toInt(), OpenAsSelf, address(TokenHandle))

fun OpenThreadToken(ThreadHandle: CValuesRef<*>?, DesiredAccess: UInt, OpenAsSelf: Int, TokenHandle: CValuesRef<*>?): Int = memScoped { OpenThreadToken(ThreadHandle?.getPointer(this), DesiredAccess, OpenAsSelf, TokenHandle?.getPointer(this)) }

fun SetPriorityClass(hProcess: CPointer<*>?, dwPriorityClass: UInt): Int = proc(procs, 113, "KERNEL32.dll", "SetPriorityClass").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hProcess), dwPriorityClass.toInt())

fun SetPriorityClass(hProcess: CValuesRef<*>?, dwPriorityClass: UInt): Int = memScoped { SetPriorityClass(hProcess?.getPointer(this), dwPriorityClass) }

fun GetPriorityClass(hProcess: CPointer<*>?): UInt = proc(procs, 114, "KERNEL32.dll", "GetPriorityClass").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProcess)).toUInt()

fun GetPriorityClass(hProcess: CValuesRef<*>?): UInt = memScoped { GetPriorityClass(hProcess?.getPointer(this)) }

fun SetThreadStackGuarantee(StackSizeInBytes: CPointer<*>?): Int = proc(procs, 115, "KERNEL32.dll", "SetThreadStackGuarantee").toCPointer<CFunction<(Long) -> Int>>()!!(address(StackSizeInBytes))

fun SetThreadStackGuarantee(StackSizeInBytes: CValuesRef<*>?): Int = memScoped { SetThreadStackGuarantee(StackSizeInBytes?.getPointer(this)) }

fun GetProcessId(Process: CPointer<*>?): UInt = proc(procs, 116, "KERNEL32.dll", "GetProcessId").toCPointer<CFunction<(Long) -> Int>>()!!(address(Process)).toUInt()

fun GetProcessId(Process: CValuesRef<*>?): UInt = memScoped { GetProcessId(Process?.getPointer(this)) }

fun GetThreadId(Thread: CPointer<*>?): UInt = proc(procs, 117, "KERNEL32.dll", "GetThreadId").toCPointer<CFunction<(Long) -> Int>>()!!(address(Thread)).toUInt()

fun GetThreadId(Thread: CValuesRef<*>?): UInt = memScoped { GetThreadId(Thread?.getPointer(this)) }

fun FlushProcessWriteBuffers(): Unit = proc(procs, 118, "KERNEL32.dll", "FlushProcessWriteBuffers").toCPointer<CFunction<() -> Unit>>()!!()

fun GetProcessIdOfThread(Thread: CPointer<*>?): UInt = proc(procs, 119, "KERNEL32.dll", "GetProcessIdOfThread").toCPointer<CFunction<(Long) -> Int>>()!!(address(Thread)).toUInt()

fun GetProcessIdOfThread(Thread: CValuesRef<*>?): UInt = memScoped { GetProcessIdOfThread(Thread?.getPointer(this)) }

fun InitializeProcThreadAttributeList(lpAttributeList: CPointer<*>?, dwAttributeCount: UInt, dwFlags: UInt, lpSize: CPointer<*>?): Int = proc(procs, 120, "KERNEL32.dll", "InitializeProcThreadAttributeList").toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(lpAttributeList), dwAttributeCount.toInt(), dwFlags.toInt(), address(lpSize))

fun InitializeProcThreadAttributeList(lpAttributeList: CValuesRef<*>?, dwAttributeCount: UInt, dwFlags: UInt, lpSize: CValuesRef<*>?): Int = memScoped { InitializeProcThreadAttributeList(lpAttributeList?.getPointer(this), dwAttributeCount, dwFlags, lpSize?.getPointer(this)) }

fun DeleteProcThreadAttributeList(lpAttributeList: CPointer<*>?): Unit = proc(procs, 121, "KERNEL32.dll", "DeleteProcThreadAttributeList").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpAttributeList))

fun DeleteProcThreadAttributeList(lpAttributeList: CValuesRef<*>?): Unit = memScoped { DeleteProcThreadAttributeList(lpAttributeList?.getPointer(this)) }

fun UpdateProcThreadAttribute(lpAttributeList: CPointer<*>?, dwFlags: UInt, Attribute: ULong, lpValue: CPointer<*>?, cbSize: ULong, lpPreviousValue: CPointer<*>?, lpReturnSize: CPointer<*>?): Int = proc(procs, 122, "KERNEL32.dll", "UpdateProcThreadAttribute").toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(lpAttributeList), dwFlags.toInt(), Attribute.toLong(), address(lpValue), cbSize.toLong(), address(lpPreviousValue), address(lpReturnSize))

fun UpdateProcThreadAttribute(lpAttributeList: CValuesRef<*>?, dwFlags: UInt, Attribute: ULong, lpValue: CValuesRef<*>?, cbSize: ULong, lpPreviousValue: CValuesRef<*>?, lpReturnSize: CValuesRef<*>?): Int = memScoped { UpdateProcThreadAttribute(lpAttributeList?.getPointer(this), dwFlags, Attribute, lpValue?.getPointer(this), cbSize, lpPreviousValue?.getPointer(this), lpReturnSize?.getPointer(this)) }

fun SetProcessDynamicEHContinuationTargets(Process: CPointer<*>?, NumberOfTargets: UShort, Targets: CPointer<*>?): Int = proc(procs, 123, "KERNEL32.dll", "SetProcessDynamicEHContinuationTargets").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Process), NumberOfTargets.toInt(), address(Targets))

fun SetProcessDynamicEHContinuationTargets(Process: CValuesRef<*>?, NumberOfTargets: UShort, Targets: CValuesRef<*>?): Int = memScoped { SetProcessDynamicEHContinuationTargets(Process?.getPointer(this), NumberOfTargets, Targets?.getPointer(this)) }

fun SetProcessDynamicEnforcedCetCompatibleRanges(Process: CPointer<*>?, NumberOfRanges: UShort, Ranges: CPointer<*>?): Int = proc(procs, 124, "KERNEL32.dll", "SetProcessDynamicEnforcedCetCompatibleRanges").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(Process), NumberOfRanges.toInt(), address(Ranges))

fun SetProcessDynamicEnforcedCetCompatibleRanges(Process: CValuesRef<*>?, NumberOfRanges: UShort, Ranges: CValuesRef<*>?): Int = memScoped { SetProcessDynamicEnforcedCetCompatibleRanges(Process?.getPointer(this), NumberOfRanges, Ranges?.getPointer(this)) }

fun SetProcessAffinityUpdateMode(hProcess: CPointer<*>?, dwFlags: UInt): Int = proc(procs, 125, "KERNEL32.dll", "SetProcessAffinityUpdateMode").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hProcess), dwFlags.toInt())

fun SetProcessAffinityUpdateMode(hProcess: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { SetProcessAffinityUpdateMode(hProcess?.getPointer(this), dwFlags) }

fun QueryProcessAffinityUpdateMode(hProcess: CPointer<*>?, lpdwFlags: CPointer<*>?): Int = proc(procs, 126, "KERNEL32.dll", "QueryProcessAffinityUpdateMode").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(lpdwFlags))

fun QueryProcessAffinityUpdateMode(hProcess: CValuesRef<*>?, lpdwFlags: CValuesRef<*>?): Int = memScoped { QueryProcessAffinityUpdateMode(hProcess?.getPointer(this), lpdwFlags?.getPointer(this)) }

fun CreateRemoteThreadEx(hProcess: CPointer<*>?, lpThreadAttributes: CPointer<*>?, dwStackSize: ULong, lpStartAddress: CPointer<*>?, lpParameter: CPointer<*>?, dwCreationFlags: UInt, lpAttributeList: CPointer<*>?, lpThreadId: CPointer<*>?): COpaquePointer? = proc(procs, 127, "KERNEL32.dll", "CreateRemoteThreadEx").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Long, Long) -> Long>>()!!(address(hProcess), address(lpThreadAttributes), dwStackSize.toLong(), address(lpStartAddress), address(lpParameter), dwCreationFlags.toInt(), address(lpAttributeList), address(lpThreadId)).toCPointer<COpaque>()

fun CreateRemoteThreadEx(hProcess: CValuesRef<*>?, lpThreadAttributes: CValuesRef<*>?, dwStackSize: ULong, lpStartAddress: CValuesRef<*>?, lpParameter: CValuesRef<*>?, dwCreationFlags: UInt, lpAttributeList: CValuesRef<*>?, lpThreadId: CValuesRef<*>?): COpaquePointer? = memScoped { CreateRemoteThreadEx(hProcess?.getPointer(this), lpThreadAttributes?.getPointer(this), dwStackSize, lpStartAddress?.getPointer(this), lpParameter?.getPointer(this), dwCreationFlags, lpAttributeList?.getPointer(this), lpThreadId?.getPointer(this)) }

fun GetCurrentThreadStackLimits(LowLimit: CPointer<*>?, HighLimit: CPointer<*>?): Unit = proc(procs, 128, "KERNEL32.dll", "GetCurrentThreadStackLimits").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(address(LowLimit), address(HighLimit))

fun GetCurrentThreadStackLimits(LowLimit: CValuesRef<*>?, HighLimit: CValuesRef<*>?): Unit = memScoped { GetCurrentThreadStackLimits(LowLimit?.getPointer(this), HighLimit?.getPointer(this)) }

fun GetProcessMitigationPolicy(hProcess: CPointer<*>?, MitigationPolicy: Int, lpBuffer: CPointer<*>?, dwLength: ULong): Int = proc(procs, 129, "KERNEL32.dll", "GetProcessMitigationPolicy").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hProcess), MitigationPolicy, address(lpBuffer), dwLength.toLong())

fun GetProcessMitigationPolicy(hProcess: CValuesRef<*>?, MitigationPolicy: Int, lpBuffer: CValuesRef<*>?, dwLength: ULong): Int = memScoped { GetProcessMitigationPolicy(hProcess?.getPointer(this), MitigationPolicy, lpBuffer?.getPointer(this), dwLength) }

fun SetProcessMitigationPolicy(MitigationPolicy: Int, lpBuffer: CPointer<*>?, dwLength: ULong): Int = proc(procs, 130, "KERNEL32.dll", "SetProcessMitigationPolicy").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(MitigationPolicy, address(lpBuffer), dwLength.toLong())

fun SetProcessMitigationPolicy(MitigationPolicy: Int, lpBuffer: CValuesRef<*>?, dwLength: ULong): Int = memScoped { SetProcessMitigationPolicy(MitigationPolicy, lpBuffer?.getPointer(this), dwLength) }

fun GetThreadTimes(hThread: CPointer<*>?, lpCreationTime: CPointer<*>?, lpExitTime: CPointer<*>?, lpKernelTime: CPointer<*>?, lpUserTime: CPointer<*>?): Int = proc(procs, 131, "KERNEL32.dll", "GetThreadTimes").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(hThread), address(lpCreationTime), address(lpExitTime), address(lpKernelTime), address(lpUserTime))

fun GetThreadTimes(hThread: CValuesRef<*>?, lpCreationTime: CValuesRef<*>?, lpExitTime: CValuesRef<*>?, lpKernelTime: CValuesRef<*>?, lpUserTime: CValuesRef<*>?): Int = memScoped { GetThreadTimes(hThread?.getPointer(this), lpCreationTime?.getPointer(this), lpExitTime?.getPointer(this), lpKernelTime?.getPointer(this), lpUserTime?.getPointer(this)) }

fun OpenProcess(dwDesiredAccess: UInt, bInheritHandle: Int, dwProcessId: UInt): COpaquePointer? = proc(procs, 132, "KERNEL32.dll", "OpenProcess").toCPointer<CFunction<(Int, Int, Int) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, dwProcessId.toInt()).toCPointer<COpaque>()

fun IsProcessorFeaturePresent(ProcessorFeature: UInt): Int = proc(procs, 133, "KERNEL32.dll", "IsProcessorFeaturePresent").toCPointer<CFunction<(Int) -> Int>>()!!(ProcessorFeature.toInt())

fun GetProcessHandleCount(hProcess: CPointer<*>?, pdwHandleCount: CPointer<*>?): Int = proc(procs, 134, "KERNEL32.dll", "GetProcessHandleCount").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(pdwHandleCount))

fun GetProcessHandleCount(hProcess: CValuesRef<*>?, pdwHandleCount: CValuesRef<*>?): Int = memScoped { GetProcessHandleCount(hProcess?.getPointer(this), pdwHandleCount?.getPointer(this)) }

fun GetCurrentProcessorNumber(): UInt = proc(procs, 135, "KERNEL32.dll", "GetCurrentProcessorNumber").toCPointer<CFunction<() -> Int>>()!!().toUInt()

fun SetThreadIdealProcessorEx(hThread: CPointer<*>?, lpIdealProcessor: CPointer<*>?, lpPreviousIdealProcessor: CPointer<*>?): Int = proc(procs, 136, "KERNEL32.dll", "SetThreadIdealProcessorEx").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hThread), address(lpIdealProcessor), address(lpPreviousIdealProcessor))

fun SetThreadIdealProcessorEx(hThread: CValuesRef<*>?, lpIdealProcessor: CValuesRef<*>?, lpPreviousIdealProcessor: CValuesRef<*>?): Int = memScoped { SetThreadIdealProcessorEx(hThread?.getPointer(this), lpIdealProcessor?.getPointer(this), lpPreviousIdealProcessor?.getPointer(this)) }

fun GetThreadIdealProcessorEx(hThread: CPointer<*>?, lpIdealProcessor: CPointer<*>?): Int = proc(procs, 137, "KERNEL32.dll", "GetThreadIdealProcessorEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(lpIdealProcessor))

fun GetThreadIdealProcessorEx(hThread: CValuesRef<*>?, lpIdealProcessor: CValuesRef<*>?): Int = memScoped { GetThreadIdealProcessorEx(hThread?.getPointer(this), lpIdealProcessor?.getPointer(this)) }

fun GetCurrentProcessorNumberEx(ProcNumber: CPointer<*>?): Unit = proc(procs, 138, "KERNEL32.dll", "GetCurrentProcessorNumberEx").toCPointer<CFunction<(Long) -> Unit>>()!!(address(ProcNumber))

fun GetCurrentProcessorNumberEx(ProcNumber: CValuesRef<*>?): Unit = memScoped { GetCurrentProcessorNumberEx(ProcNumber?.getPointer(this)) }

fun GetProcessPriorityBoost(hProcess: CPointer<*>?, pDisablePriorityBoost: CPointer<*>?): Int = proc(procs, 139, "KERNEL32.dll", "GetProcessPriorityBoost").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(pDisablePriorityBoost))

fun GetProcessPriorityBoost(hProcess: CValuesRef<*>?, pDisablePriorityBoost: CValuesRef<*>?): Int = memScoped { GetProcessPriorityBoost(hProcess?.getPointer(this), pDisablePriorityBoost?.getPointer(this)) }

fun SetProcessPriorityBoost(hProcess: CPointer<*>?, bDisablePriorityBoost: Int): Int = proc(procs, 140, "KERNEL32.dll", "SetProcessPriorityBoost").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hProcess), bDisablePriorityBoost)

fun SetProcessPriorityBoost(hProcess: CValuesRef<*>?, bDisablePriorityBoost: Int): Int = memScoped { SetProcessPriorityBoost(hProcess?.getPointer(this), bDisablePriorityBoost) }

fun GetThreadIOPendingFlag(hThread: CPointer<*>?, lpIOIsPending: CPointer<*>?): Int = proc(procs, 141, "KERNEL32.dll", "GetThreadIOPendingFlag").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(lpIOIsPending))

fun GetThreadIOPendingFlag(hThread: CValuesRef<*>?, lpIOIsPending: CValuesRef<*>?): Int = memScoped { GetThreadIOPendingFlag(hThread?.getPointer(this), lpIOIsPending?.getPointer(this)) }

fun GetSystemTimes(lpIdleTime: CPointer<*>?, lpKernelTime: CPointer<*>?, lpUserTime: CPointer<*>?): Int = proc(procs, 142, "KERNEL32.dll", "GetSystemTimes").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(lpIdleTime), address(lpKernelTime), address(lpUserTime))

fun GetSystemTimes(lpIdleTime: CValuesRef<*>?, lpKernelTime: CValuesRef<*>?, lpUserTime: CValuesRef<*>?): Int = memScoped { GetSystemTimes(lpIdleTime?.getPointer(this), lpKernelTime?.getPointer(this), lpUserTime?.getPointer(this)) }

fun GetThreadInformation(hThread: CPointer<*>?, ThreadInformationClass: Int, ThreadInformation: CPointer<*>?, ThreadInformationSize: UInt): Int = proc(procs, 143, "KERNEL32.dll", "GetThreadInformation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hThread), ThreadInformationClass, address(ThreadInformation), ThreadInformationSize.toInt())

fun GetThreadInformation(hThread: CValuesRef<*>?, ThreadInformationClass: Int, ThreadInformation: CValuesRef<*>?, ThreadInformationSize: UInt): Int = memScoped { GetThreadInformation(hThread?.getPointer(this), ThreadInformationClass, ThreadInformation?.getPointer(this), ThreadInformationSize) }

fun SetThreadInformation(hThread: CPointer<*>?, ThreadInformationClass: Int, ThreadInformation: CPointer<*>?, ThreadInformationSize: UInt): Int = proc(procs, 144, "KERNEL32.dll", "SetThreadInformation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hThread), ThreadInformationClass, address(ThreadInformation), ThreadInformationSize.toInt())

fun SetThreadInformation(hThread: CValuesRef<*>?, ThreadInformationClass: Int, ThreadInformation: CValuesRef<*>?, ThreadInformationSize: UInt): Int = memScoped { SetThreadInformation(hThread?.getPointer(this), ThreadInformationClass, ThreadInformation?.getPointer(this), ThreadInformationSize) }

fun IsProcessCritical(hProcess: CPointer<*>?, Critical: CPointer<*>?): Int = proc(procs, 145, "KERNEL32.dll", "IsProcessCritical").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(Critical))

fun IsProcessCritical(hProcess: CValuesRef<*>?, Critical: CValuesRef<*>?): Int = memScoped { IsProcessCritical(hProcess?.getPointer(this), Critical?.getPointer(this)) }

fun SetProtectedPolicy(PolicyGuid: CPointer<*>?, PolicyValue: ULong, OldPolicyValue: CPointer<*>?): Int = proc(procs, 146, "KERNEL32.dll", "SetProtectedPolicy").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(PolicyGuid), PolicyValue.toLong(), address(OldPolicyValue))

fun SetProtectedPolicy(PolicyGuid: CValuesRef<*>?, PolicyValue: ULong, OldPolicyValue: CValuesRef<*>?): Int = memScoped { SetProtectedPolicy(PolicyGuid?.getPointer(this), PolicyValue, OldPolicyValue?.getPointer(this)) }

fun QueryProtectedPolicy(PolicyGuid: CPointer<*>?, PolicyValue: CPointer<*>?): Int = proc(procs, 147, "KERNEL32.dll", "QueryProtectedPolicy").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(PolicyGuid), address(PolicyValue))

fun QueryProtectedPolicy(PolicyGuid: CValuesRef<*>?, PolicyValue: CValuesRef<*>?): Int = memScoped { QueryProtectedPolicy(PolicyGuid?.getPointer(this), PolicyValue?.getPointer(this)) }

fun SetThreadIdealProcessor(hThread: CPointer<*>?, dwIdealProcessor: UInt): UInt = proc(procs, 148, "KERNEL32.dll", "SetThreadIdealProcessor").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hThread), dwIdealProcessor.toInt()).toUInt()

fun SetThreadIdealProcessor(hThread: CValuesRef<*>?, dwIdealProcessor: UInt): UInt = memScoped { SetThreadIdealProcessor(hThread?.getPointer(this), dwIdealProcessor) }

fun SetProcessInformation(hProcess: CPointer<*>?, ProcessInformationClass: Int, ProcessInformation: CPointer<*>?, ProcessInformationSize: UInt): Int = proc(procs, 149, "KERNEL32.dll", "SetProcessInformation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hProcess), ProcessInformationClass, address(ProcessInformation), ProcessInformationSize.toInt())

fun SetProcessInformation(hProcess: CValuesRef<*>?, ProcessInformationClass: Int, ProcessInformation: CValuesRef<*>?, ProcessInformationSize: UInt): Int = memScoped { SetProcessInformation(hProcess?.getPointer(this), ProcessInformationClass, ProcessInformation?.getPointer(this), ProcessInformationSize) }

fun GetProcessInformation(hProcess: CPointer<*>?, ProcessInformationClass: Int, ProcessInformation: CPointer<*>?, ProcessInformationSize: UInt): Int = proc(procs, 150, "KERNEL32.dll", "GetProcessInformation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(hProcess), ProcessInformationClass, address(ProcessInformation), ProcessInformationSize.toInt())

fun GetProcessInformation(hProcess: CValuesRef<*>?, ProcessInformationClass: Int, ProcessInformation: CValuesRef<*>?, ProcessInformationSize: UInt): Int = memScoped { GetProcessInformation(hProcess?.getPointer(this), ProcessInformationClass, ProcessInformation?.getPointer(this), ProcessInformationSize) }

fun GetProcessDefaultCpuSets(Process: CPointer<*>?, CpuSetIds: CPointer<*>?, CpuSetIdCount: UInt, RequiredIdCount: CPointer<*>?): Int = proc(procs, 151, "KERNEL32.dll", "GetProcessDefaultCpuSets").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Process), address(CpuSetIds), CpuSetIdCount.toInt(), address(RequiredIdCount))

fun GetProcessDefaultCpuSets(Process: CValuesRef<*>?, CpuSetIds: CValuesRef<*>?, CpuSetIdCount: UInt, RequiredIdCount: CValuesRef<*>?): Int = memScoped { GetProcessDefaultCpuSets(Process?.getPointer(this), CpuSetIds?.getPointer(this), CpuSetIdCount, RequiredIdCount?.getPointer(this)) }

fun SetProcessDefaultCpuSets(Process: CPointer<*>?, CpuSetIds: CPointer<*>?, CpuSetIdCount: UInt): Int = proc(procs, 152, "KERNEL32.dll", "SetProcessDefaultCpuSets").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Process), address(CpuSetIds), CpuSetIdCount.toInt())

fun SetProcessDefaultCpuSets(Process: CValuesRef<*>?, CpuSetIds: CValuesRef<*>?, CpuSetIdCount: UInt): Int = memScoped { SetProcessDefaultCpuSets(Process?.getPointer(this), CpuSetIds?.getPointer(this), CpuSetIdCount) }

fun GetThreadSelectedCpuSets(Thread: CPointer<*>?, CpuSetIds: CPointer<*>?, CpuSetIdCount: UInt, RequiredIdCount: CPointer<*>?): Int = proc(procs, 153, "KERNEL32.dll", "GetThreadSelectedCpuSets").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Thread), address(CpuSetIds), CpuSetIdCount.toInt(), address(RequiredIdCount))

fun GetThreadSelectedCpuSets(Thread: CValuesRef<*>?, CpuSetIds: CValuesRef<*>?, CpuSetIdCount: UInt, RequiredIdCount: CValuesRef<*>?): Int = memScoped { GetThreadSelectedCpuSets(Thread?.getPointer(this), CpuSetIds?.getPointer(this), CpuSetIdCount, RequiredIdCount?.getPointer(this)) }

fun SetThreadSelectedCpuSets(Thread: CPointer<*>?, CpuSetIds: CPointer<*>?, CpuSetIdCount: UInt): Int = proc(procs, 154, "KERNEL32.dll", "SetThreadSelectedCpuSets").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Thread), address(CpuSetIds), CpuSetIdCount.toInt())

fun SetThreadSelectedCpuSets(Thread: CValuesRef<*>?, CpuSetIds: CValuesRef<*>?, CpuSetIdCount: UInt): Int = memScoped { SetThreadSelectedCpuSets(Thread?.getPointer(this), CpuSetIds?.getPointer(this), CpuSetIdCount) }

fun CreateProcessAsUserA(hToken: CPointer<*>?, lpApplicationName: CPointer<*>?, lpCommandLine: CPointer<*>?, lpProcessAttributes: CPointer<*>?, lpThreadAttributes: CPointer<*>?, bInheritHandles: Int, dwCreationFlags: UInt, lpEnvironment: CPointer<*>?, lpCurrentDirectory: CPointer<*>?, lpStartupInfo: CPointer<*>?, lpProcessInformation: CPointer<*>?): Int = proc(procs, 155, "ADVAPI32.dll", "CreateProcessAsUserA").toCPointer<CFunction<(Long, Long, Long, Long, Long, Int, Int, Long, Long, Long, Long) -> Int>>()!!(address(hToken), address(lpApplicationName), address(lpCommandLine), address(lpProcessAttributes), address(lpThreadAttributes), bInheritHandles, dwCreationFlags.toInt(), address(lpEnvironment), address(lpCurrentDirectory), address(lpStartupInfo), address(lpProcessInformation))

fun CreateProcessAsUserA(hToken: CValuesRef<*>?, lpApplicationName: CValuesRef<*>?, lpCommandLine: CValuesRef<*>?, lpProcessAttributes: CValuesRef<*>?, lpThreadAttributes: CValuesRef<*>?, bInheritHandles: Int, dwCreationFlags: UInt, lpEnvironment: CValuesRef<*>?, lpCurrentDirectory: CValuesRef<*>?, lpStartupInfo: CValuesRef<*>?, lpProcessInformation: CValuesRef<*>?): Int = memScoped { CreateProcessAsUserA(hToken?.getPointer(this), lpApplicationName?.getPointer(this), lpCommandLine?.getPointer(this), lpProcessAttributes?.getPointer(this), lpThreadAttributes?.getPointer(this), bInheritHandles, dwCreationFlags, lpEnvironment?.getPointer(this), lpCurrentDirectory?.getPointer(this), lpStartupInfo?.getPointer(this), lpProcessInformation?.getPointer(this)) }

fun GetProcessShutdownParameters(lpdwLevel: CPointer<*>?, lpdwFlags: CPointer<*>?): Int = proc(procs, 156, "KERNEL32.dll", "GetProcessShutdownParameters").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(lpdwLevel), address(lpdwFlags))

fun GetProcessShutdownParameters(lpdwLevel: CValuesRef<*>?, lpdwFlags: CValuesRef<*>?): Int = memScoped { GetProcessShutdownParameters(lpdwLevel?.getPointer(this), lpdwFlags?.getPointer(this)) }

fun GetProcessDefaultCpuSetMasks(Process: CPointer<*>?, CpuSetMasks: CPointer<*>?, CpuSetMaskCount: UShort, RequiredMaskCount: CPointer<*>?): Int = proc(procs, 157, "KERNEL32.dll", "GetProcessDefaultCpuSetMasks").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Process), address(CpuSetMasks), CpuSetMaskCount.toInt(), address(RequiredMaskCount))

fun GetProcessDefaultCpuSetMasks(Process: CValuesRef<*>?, CpuSetMasks: CValuesRef<*>?, CpuSetMaskCount: UShort, RequiredMaskCount: CValuesRef<*>?): Int = memScoped { GetProcessDefaultCpuSetMasks(Process?.getPointer(this), CpuSetMasks?.getPointer(this), CpuSetMaskCount, RequiredMaskCount?.getPointer(this)) }

fun SetProcessDefaultCpuSetMasks(Process: CPointer<*>?, CpuSetMasks: CPointer<*>?, CpuSetMaskCount: UShort): Int = proc(procs, 158, "KERNEL32.dll", "SetProcessDefaultCpuSetMasks").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Process), address(CpuSetMasks), CpuSetMaskCount.toInt())

fun SetProcessDefaultCpuSetMasks(Process: CValuesRef<*>?, CpuSetMasks: CValuesRef<*>?, CpuSetMaskCount: UShort): Int = memScoped { SetProcessDefaultCpuSetMasks(Process?.getPointer(this), CpuSetMasks?.getPointer(this), CpuSetMaskCount) }

fun GetThreadSelectedCpuSetMasks(Thread: CPointer<*>?, CpuSetMasks: CPointer<*>?, CpuSetMaskCount: UShort, RequiredMaskCount: CPointer<*>?): Int = proc(procs, 159, "KERNEL32.dll", "GetThreadSelectedCpuSetMasks").toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(Thread), address(CpuSetMasks), CpuSetMaskCount.toInt(), address(RequiredMaskCount))

fun GetThreadSelectedCpuSetMasks(Thread: CValuesRef<*>?, CpuSetMasks: CValuesRef<*>?, CpuSetMaskCount: UShort, RequiredMaskCount: CValuesRef<*>?): Int = memScoped { GetThreadSelectedCpuSetMasks(Thread?.getPointer(this), CpuSetMasks?.getPointer(this), CpuSetMaskCount, RequiredMaskCount?.getPointer(this)) }

fun SetThreadSelectedCpuSetMasks(Thread: CPointer<*>?, CpuSetMasks: CPointer<*>?, CpuSetMaskCount: UShort): Int = proc(procs, 160, "KERNEL32.dll", "SetThreadSelectedCpuSetMasks").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Thread), address(CpuSetMasks), CpuSetMaskCount.toInt())

fun SetThreadSelectedCpuSetMasks(Thread: CValuesRef<*>?, CpuSetMasks: CValuesRef<*>?, CpuSetMaskCount: UShort): Int = memScoped { SetThreadSelectedCpuSetMasks(Thread?.getPointer(this), CpuSetMasks?.getPointer(this), CpuSetMaskCount) }

fun GetMachineTypeAttributes(Machine: UShort, MachineTypeAttributes: CPointer<*>?): Int = proc(procs, 161, "KERNEL32.dll", "GetMachineTypeAttributes").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Machine.toInt(), address(MachineTypeAttributes))

fun GetMachineTypeAttributes(Machine: UShort, MachineTypeAttributes: CValuesRef<*>?): Int = memScoped { GetMachineTypeAttributes(Machine, MachineTypeAttributes?.getPointer(this)) }

fun SetThreadDescription(hThread: CPointer<*>?, lpThreadDescription: CPointer<*>?): Int = proc(procs, 162, "KERNEL32.dll", "SetThreadDescription").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(lpThreadDescription))

fun SetThreadDescription(hThread: CValuesRef<*>?, lpThreadDescription: CValuesRef<*>?): Int = memScoped { SetThreadDescription(hThread?.getPointer(this), lpThreadDescription?.getPointer(this)) }

fun GetThreadDescription(hThread: CPointer<*>?, ppszThreadDescription: CPointer<*>?): Int = proc(procs, 163, "KERNEL32.dll", "GetThreadDescription").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(ppszThreadDescription))

fun GetThreadDescription(hThread: CValuesRef<*>?, ppszThreadDescription: CValuesRef<*>?): Int = memScoped { GetThreadDescription(hThread?.getPointer(this), ppszThreadDescription?.getPointer(this)) }

fun TlsGetValue2(dwTlsIndex: UInt): COpaquePointer? = proc(procs, 164, "KERNEL32.dll", "TlsGetValue2").toCPointer<CFunction<(Int) -> Long>>()!!(dwTlsIndex.toInt()).toCPointer<COpaque>()

fun QueueUserWorkItem(Function: CPointer<*>?, Context: CPointer<*>?, Flags: UInt): Int = proc(procs, 165, "KERNEL32.dll", "QueueUserWorkItem").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Function), address(Context), Flags.toInt())

fun QueueUserWorkItem(Function: CValuesRef<*>?, Context: CValuesRef<*>?, Flags: UInt): Int = memScoped { QueueUserWorkItem(Function?.getPointer(this), Context?.getPointer(this), Flags) }

fun UnregisterWaitEx(WaitHandle: CPointer<*>?, CompletionEvent: CPointer<*>?): Int = proc(procs, 166, "KERNEL32.dll", "UnregisterWaitEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(WaitHandle), address(CompletionEvent))

fun UnregisterWaitEx(WaitHandle: CValuesRef<*>?, CompletionEvent: CValuesRef<*>?): Int = memScoped { UnregisterWaitEx(WaitHandle?.getPointer(this), CompletionEvent?.getPointer(this)) }

fun CreateTimerQueue(): COpaquePointer? = proc(procs, 167, "KERNEL32.dll", "CreateTimerQueue").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun CreateTimerQueueTimer(phNewTimer: CPointer<*>?, TimerQueue: CPointer<*>?, Callback: CPointer<*>?, Parameter: CPointer<*>?, DueTime: UInt, Period: UInt, Flags: UInt): Int = proc(procs, 168, "KERNEL32.dll", "CreateTimerQueueTimer").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int, Int) -> Int>>()!!(address(phNewTimer), address(TimerQueue), address(Callback), address(Parameter), DueTime.toInt(), Period.toInt(), Flags.toInt())

fun CreateTimerQueueTimer(phNewTimer: CValuesRef<*>?, TimerQueue: CValuesRef<*>?, Callback: CValuesRef<*>?, Parameter: CValuesRef<*>?, DueTime: UInt, Period: UInt, Flags: UInt): Int = memScoped { CreateTimerQueueTimer(phNewTimer?.getPointer(this), TimerQueue?.getPointer(this), Callback?.getPointer(this), Parameter?.getPointer(this), DueTime, Period, Flags) }

fun ChangeTimerQueueTimer(TimerQueue: CPointer<*>?, Timer: CPointer<*>?, DueTime: UInt, Period: UInt): Int = proc(procs, 169, "KERNEL32.dll", "ChangeTimerQueueTimer").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(TimerQueue), address(Timer), DueTime.toInt(), Period.toInt())

fun ChangeTimerQueueTimer(TimerQueue: CValuesRef<*>?, Timer: CValuesRef<*>?, DueTime: UInt, Period: UInt): Int = memScoped { ChangeTimerQueueTimer(TimerQueue?.getPointer(this), Timer?.getPointer(this), DueTime, Period) }

fun DeleteTimerQueueTimer(TimerQueue: CPointer<*>?, Timer: CPointer<*>?, CompletionEvent: CPointer<*>?): Int = proc(procs, 170, "KERNEL32.dll", "DeleteTimerQueueTimer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(TimerQueue), address(Timer), address(CompletionEvent))

fun DeleteTimerQueueTimer(TimerQueue: CValuesRef<*>?, Timer: CValuesRef<*>?, CompletionEvent: CValuesRef<*>?): Int = memScoped { DeleteTimerQueueTimer(TimerQueue?.getPointer(this), Timer?.getPointer(this), CompletionEvent?.getPointer(this)) }

fun DeleteTimerQueue(TimerQueue: CPointer<*>?): Int = proc(procs, 171, "KERNEL32.dll", "DeleteTimerQueue").toCPointer<CFunction<(Long) -> Int>>()!!(address(TimerQueue))

fun DeleteTimerQueue(TimerQueue: CValuesRef<*>?): Int = memScoped { DeleteTimerQueue(TimerQueue?.getPointer(this)) }

fun DeleteTimerQueueEx(TimerQueue: CPointer<*>?, CompletionEvent: CPointer<*>?): Int = proc(procs, 172, "KERNEL32.dll", "DeleteTimerQueueEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(TimerQueue), address(CompletionEvent))

fun DeleteTimerQueueEx(TimerQueue: CValuesRef<*>?, CompletionEvent: CValuesRef<*>?): Int = memScoped { DeleteTimerQueueEx(TimerQueue?.getPointer(this), CompletionEvent?.getPointer(this)) }

fun CreateThreadpool(reserved: CPointer<*>?): Long = proc(procs, 173, "KERNEL32.dll", "CreateThreadpool").toCPointer<CFunction<(Long) -> Long>>()!!(address(reserved))

fun CreateThreadpool(reserved: CValuesRef<*>?): Long = memScoped { CreateThreadpool(reserved?.getPointer(this)) }

fun SetThreadpoolThreadMaximum(ptpp: Long, cthrdMost: UInt): Unit = proc(procs, 174, "KERNEL32.dll", "SetThreadpoolThreadMaximum").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(ptpp, cthrdMost.toInt())

fun SetThreadpoolThreadMinimum(ptpp: Long, cthrdMic: UInt): Int = proc(procs, 175, "KERNEL32.dll", "SetThreadpoolThreadMinimum").toCPointer<CFunction<(Long, Int) -> Int>>()!!(ptpp, cthrdMic.toInt())

fun SetThreadpoolStackInformation(ptpp: Long, ptpsi: CPointer<*>?): Int = proc(procs, 176, "KERNEL32.dll", "SetThreadpoolStackInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ptpp, address(ptpsi))

fun SetThreadpoolStackInformation(ptpp: Long, ptpsi: CValuesRef<*>?): Int = memScoped { SetThreadpoolStackInformation(ptpp, ptpsi?.getPointer(this)) }

fun QueryThreadpoolStackInformation(ptpp: Long, ptpsi: CPointer<*>?): Int = proc(procs, 177, "KERNEL32.dll", "QueryThreadpoolStackInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(ptpp, address(ptpsi))

fun QueryThreadpoolStackInformation(ptpp: Long, ptpsi: CValuesRef<*>?): Int = memScoped { QueryThreadpoolStackInformation(ptpp, ptpsi?.getPointer(this)) }

fun CloseThreadpool(ptpp: Long): Unit = proc(procs, 178, "KERNEL32.dll", "CloseThreadpool").toCPointer<CFunction<(Long) -> Unit>>()!!(ptpp)

fun CreateThreadpoolCleanupGroup(): Long = proc(procs, 179, "KERNEL32.dll", "CreateThreadpoolCleanupGroup").toCPointer<CFunction<() -> Long>>()!!()

fun CloseThreadpoolCleanupGroupMembers(ptpcg: Long, fCancelPendingCallbacks: Int, pvCleanupContext: CPointer<*>?): Unit = proc(procs, 180, "KERNEL32.dll", "CloseThreadpoolCleanupGroupMembers").toCPointer<CFunction<(Long, Int, Long) -> Unit>>()!!(ptpcg, fCancelPendingCallbacks, address(pvCleanupContext))

fun CloseThreadpoolCleanupGroupMembers(ptpcg: Long, fCancelPendingCallbacks: Int, pvCleanupContext: CValuesRef<*>?): Unit = memScoped { CloseThreadpoolCleanupGroupMembers(ptpcg, fCancelPendingCallbacks, pvCleanupContext?.getPointer(this)) }

fun CloseThreadpoolCleanupGroup(ptpcg: Long): Unit = proc(procs, 181, "KERNEL32.dll", "CloseThreadpoolCleanupGroup").toCPointer<CFunction<(Long) -> Unit>>()!!(ptpcg)

fun SetEventWhenCallbackReturns(pci: Long, evt: CPointer<*>?): Unit = proc(procs, 182, "KERNEL32.dll", "SetEventWhenCallbackReturns").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(pci, address(evt))

fun SetEventWhenCallbackReturns(pci: Long, evt: CValuesRef<*>?): Unit = memScoped { SetEventWhenCallbackReturns(pci, evt?.getPointer(this)) }

fun ReleaseSemaphoreWhenCallbackReturns(pci: Long, sem: CPointer<*>?, crel: UInt): Unit = proc(procs, 183, "KERNEL32.dll", "ReleaseSemaphoreWhenCallbackReturns").toCPointer<CFunction<(Long, Long, Int) -> Unit>>()!!(pci, address(sem), crel.toInt())

fun ReleaseSemaphoreWhenCallbackReturns(pci: Long, sem: CValuesRef<*>?, crel: UInt): Unit = memScoped { ReleaseSemaphoreWhenCallbackReturns(pci, sem?.getPointer(this), crel) }

fun ReleaseMutexWhenCallbackReturns(pci: Long, mut: CPointer<*>?): Unit = proc(procs, 184, "KERNEL32.dll", "ReleaseMutexWhenCallbackReturns").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(pci, address(mut))

fun ReleaseMutexWhenCallbackReturns(pci: Long, mut: CValuesRef<*>?): Unit = memScoped { ReleaseMutexWhenCallbackReturns(pci, mut?.getPointer(this)) }

fun LeaveCriticalSectionWhenCallbackReturns(pci: Long, pcs: CPointer<*>?): Unit = proc(procs, 185, "KERNEL32.dll", "LeaveCriticalSectionWhenCallbackReturns").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(pci, address(pcs))

fun LeaveCriticalSectionWhenCallbackReturns(pci: Long, pcs: CValuesRef<*>?): Unit = memScoped { LeaveCriticalSectionWhenCallbackReturns(pci, pcs?.getPointer(this)) }

fun FreeLibraryWhenCallbackReturns(pci: Long, mod: CPointer<*>?): Unit = proc(procs, 186, "KERNEL32.dll", "FreeLibraryWhenCallbackReturns").toCPointer<CFunction<(Long, Long) -> Unit>>()!!(pci, address(mod))

fun FreeLibraryWhenCallbackReturns(pci: Long, mod: CValuesRef<*>?): Unit = memScoped { FreeLibraryWhenCallbackReturns(pci, mod?.getPointer(this)) }

fun CallbackMayRunLong(pci: Long): Int = proc(procs, 187, "KERNEL32.dll", "CallbackMayRunLong").toCPointer<CFunction<(Long) -> Int>>()!!(pci)

fun DisassociateCurrentThreadFromCallback(pci: Long): Unit = proc(procs, 188, "KERNEL32.dll", "DisassociateCurrentThreadFromCallback").toCPointer<CFunction<(Long) -> Unit>>()!!(pci)

fun TrySubmitThreadpoolCallback(pfns: CPointer<*>?, pv: CPointer<*>?, pcbe: CPointer<*>?): Int = proc(procs, 189, "KERNEL32.dll", "TrySubmitThreadpoolCallback").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(pfns), address(pv), address(pcbe))

fun TrySubmitThreadpoolCallback(pfns: CValuesRef<*>?, pv: CValuesRef<*>?, pcbe: CValuesRef<*>?): Int = memScoped { TrySubmitThreadpoolCallback(pfns?.getPointer(this), pv?.getPointer(this), pcbe?.getPointer(this)) }

fun CreateThreadpoolWork(pfnwk: CPointer<*>?, pv: CPointer<*>?, pcbe: CPointer<*>?): Long = proc(procs, 190, "KERNEL32.dll", "CreateThreadpoolWork").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pfnwk), address(pv), address(pcbe))

fun CreateThreadpoolWork(pfnwk: CValuesRef<*>?, pv: CValuesRef<*>?, pcbe: CValuesRef<*>?): Long = memScoped { CreateThreadpoolWork(pfnwk?.getPointer(this), pv?.getPointer(this), pcbe?.getPointer(this)) }

fun SubmitThreadpoolWork(pwk: Long): Unit = proc(procs, 191, "KERNEL32.dll", "SubmitThreadpoolWork").toCPointer<CFunction<(Long) -> Unit>>()!!(pwk)

fun WaitForThreadpoolWorkCallbacks(pwk: Long, fCancelPendingCallbacks: Int): Unit = proc(procs, 192, "KERNEL32.dll", "WaitForThreadpoolWorkCallbacks").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(pwk, fCancelPendingCallbacks)

fun CloseThreadpoolWork(pwk: Long): Unit = proc(procs, 193, "KERNEL32.dll", "CloseThreadpoolWork").toCPointer<CFunction<(Long) -> Unit>>()!!(pwk)

fun CreateThreadpoolTimer(pfnti: CPointer<*>?, pv: CPointer<*>?, pcbe: CPointer<*>?): Long = proc(procs, 194, "KERNEL32.dll", "CreateThreadpoolTimer").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pfnti), address(pv), address(pcbe))

fun CreateThreadpoolTimer(pfnti: CValuesRef<*>?, pv: CValuesRef<*>?, pcbe: CValuesRef<*>?): Long = memScoped { CreateThreadpoolTimer(pfnti?.getPointer(this), pv?.getPointer(this), pcbe?.getPointer(this)) }

fun SetThreadpoolTimer(pti: Long, pftDueTime: CPointer<*>?, msPeriod: UInt, msWindowLength: UInt): Unit = proc(procs, 195, "KERNEL32.dll", "SetThreadpoolTimer").toCPointer<CFunction<(Long, Long, Int, Int) -> Unit>>()!!(pti, address(pftDueTime), msPeriod.toInt(), msWindowLength.toInt())

fun SetThreadpoolTimer(pti: Long, pftDueTime: CValuesRef<*>?, msPeriod: UInt, msWindowLength: UInt): Unit = memScoped { SetThreadpoolTimer(pti, pftDueTime?.getPointer(this), msPeriod, msWindowLength) }

fun IsThreadpoolTimerSet(pti: Long): Int = proc(procs, 196, "KERNEL32.dll", "IsThreadpoolTimerSet").toCPointer<CFunction<(Long) -> Int>>()!!(pti)

fun WaitForThreadpoolTimerCallbacks(pti: Long, fCancelPendingCallbacks: Int): Unit = proc(procs, 197, "KERNEL32.dll", "WaitForThreadpoolTimerCallbacks").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(pti, fCancelPendingCallbacks)

fun CloseThreadpoolTimer(pti: Long): Unit = proc(procs, 198, "KERNEL32.dll", "CloseThreadpoolTimer").toCPointer<CFunction<(Long) -> Unit>>()!!(pti)

fun CreateThreadpoolWait(pfnwa: CPointer<*>?, pv: CPointer<*>?, pcbe: CPointer<*>?): Long = proc(procs, 199, "KERNEL32.dll", "CreateThreadpoolWait").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(pfnwa), address(pv), address(pcbe))

fun CreateThreadpoolWait(pfnwa: CValuesRef<*>?, pv: CValuesRef<*>?, pcbe: CValuesRef<*>?): Long = memScoped { CreateThreadpoolWait(pfnwa?.getPointer(this), pv?.getPointer(this), pcbe?.getPointer(this)) }

fun SetThreadpoolWait(pwa: Long, h: CPointer<*>?, pftTimeout: CPointer<*>?): Unit = proc(procs, 200, "KERNEL32.dll", "SetThreadpoolWait").toCPointer<CFunction<(Long, Long, Long) -> Unit>>()!!(pwa, address(h), address(pftTimeout))

fun SetThreadpoolWait(pwa: Long, h: CValuesRef<*>?, pftTimeout: CValuesRef<*>?): Unit = memScoped { SetThreadpoolWait(pwa, h?.getPointer(this), pftTimeout?.getPointer(this)) }

fun WaitForThreadpoolWaitCallbacks(pwa: Long, fCancelPendingCallbacks: Int): Unit = proc(procs, 201, "KERNEL32.dll", "WaitForThreadpoolWaitCallbacks").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(pwa, fCancelPendingCallbacks)

fun CloseThreadpoolWait(pwa: Long): Unit = proc(procs, 202, "KERNEL32.dll", "CloseThreadpoolWait").toCPointer<CFunction<(Long) -> Unit>>()!!(pwa)

fun CreateThreadpoolIo(fl: CPointer<*>?, pfnio: CPointer<*>?, pv: CPointer<*>?, pcbe: CPointer<*>?): Long = proc(procs, 203, "KERNEL32.dll", "CreateThreadpoolIo").toCPointer<CFunction<(Long, Long, Long, Long) -> Long>>()!!(address(fl), address(pfnio), address(pv), address(pcbe))

fun CreateThreadpoolIo(fl: CValuesRef<*>?, pfnio: CValuesRef<*>?, pv: CValuesRef<*>?, pcbe: CValuesRef<*>?): Long = memScoped { CreateThreadpoolIo(fl?.getPointer(this), pfnio?.getPointer(this), pv?.getPointer(this), pcbe?.getPointer(this)) }

fun StartThreadpoolIo(pio: Long): Unit = proc(procs, 204, "KERNEL32.dll", "StartThreadpoolIo").toCPointer<CFunction<(Long) -> Unit>>()!!(pio)

fun CancelThreadpoolIo(pio: Long): Unit = proc(procs, 205, "KERNEL32.dll", "CancelThreadpoolIo").toCPointer<CFunction<(Long) -> Unit>>()!!(pio)

fun WaitForThreadpoolIoCallbacks(pio: Long, fCancelPendingCallbacks: Int): Unit = proc(procs, 206, "KERNEL32.dll", "WaitForThreadpoolIoCallbacks").toCPointer<CFunction<(Long, Int) -> Unit>>()!!(pio, fCancelPendingCallbacks)

fun CloseThreadpoolIo(pio: Long): Unit = proc(procs, 207, "KERNEL32.dll", "CloseThreadpoolIo").toCPointer<CFunction<(Long) -> Unit>>()!!(pio)

fun SetThreadpoolTimerEx(pti: Long, pftDueTime: CPointer<*>?, msPeriod: UInt, msWindowLength: UInt): Int = proc(procs, 208, "KERNEL32.dll", "SetThreadpoolTimerEx").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(pti, address(pftDueTime), msPeriod.toInt(), msWindowLength.toInt())

fun SetThreadpoolTimerEx(pti: Long, pftDueTime: CValuesRef<*>?, msPeriod: UInt, msWindowLength: UInt): Int = memScoped { SetThreadpoolTimerEx(pti, pftDueTime?.getPointer(this), msPeriod, msWindowLength) }

fun SetThreadpoolWaitEx(pwa: Long, h: CPointer<*>?, pftTimeout: CPointer<*>?, Reserved: CPointer<*>?): Int = proc(procs, 209, "KERNEL32.dll", "SetThreadpoolWaitEx").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(pwa, address(h), address(pftTimeout), address(Reserved))

fun SetThreadpoolWaitEx(pwa: Long, h: CValuesRef<*>?, pftTimeout: CValuesRef<*>?, Reserved: CValuesRef<*>?): Int = memScoped { SetThreadpoolWaitEx(pwa, h?.getPointer(this), pftTimeout?.getPointer(this), Reserved?.getPointer(this)) }

fun IsWow64Process(hProcess: CPointer<*>?, Wow64Process: CPointer<*>?): Int = proc(procs, 210, "KERNEL32.dll", "IsWow64Process").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(Wow64Process))

fun IsWow64Process(hProcess: CValuesRef<*>?, Wow64Process: CValuesRef<*>?): Int = memScoped { IsWow64Process(hProcess?.getPointer(this), Wow64Process?.getPointer(this)) }

fun Wow64SetThreadDefaultGuestMachine(Machine: UShort): UShort = proc(procs, 211, "api-ms-win-core-wow64-l1-1-1.dll", "Wow64SetThreadDefaultGuestMachine").toCPointer<CFunction<(Int) -> Int>>()!!(Machine.toInt()).toUShort()

fun IsWow64Process2(hProcess: CPointer<*>?, pProcessMachine: CPointer<*>?, pNativeMachine: CPointer<*>?): Int = proc(procs, 212, "KERNEL32.dll", "IsWow64Process2").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(pProcessMachine), address(pNativeMachine))

fun IsWow64Process2(hProcess: CValuesRef<*>?, pProcessMachine: CValuesRef<*>?, pNativeMachine: CValuesRef<*>?): Int = memScoped { IsWow64Process2(hProcess?.getPointer(this), pProcessMachine?.getPointer(this), pNativeMachine?.getPointer(this)) }

fun Wow64SuspendThread(hThread: CPointer<*>?): UInt = proc(procs, 213, "KERNEL32.dll", "Wow64SuspendThread").toCPointer<CFunction<(Long) -> Int>>()!!(address(hThread)).toUInt()

fun Wow64SuspendThread(hThread: CValuesRef<*>?): UInt = memScoped { Wow64SuspendThread(hThread?.getPointer(this)) }

fun CreatePrivateNamespaceW(lpPrivateNamespaceAttributes: CPointer<*>?, lpBoundaryDescriptor: CPointer<*>?, lpAliasPrefix: CPointer<*>?): COpaquePointer? = proc(procs, 214, "KERNEL32.dll", "CreatePrivateNamespaceW").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(lpPrivateNamespaceAttributes), address(lpBoundaryDescriptor), address(lpAliasPrefix)).toCPointer<COpaque>()

fun CreatePrivateNamespaceW(lpPrivateNamespaceAttributes: CValuesRef<*>?, lpBoundaryDescriptor: CValuesRef<*>?, lpAliasPrefix: CValuesRef<*>?): COpaquePointer? = memScoped { CreatePrivateNamespaceW(lpPrivateNamespaceAttributes?.getPointer(this), lpBoundaryDescriptor?.getPointer(this), lpAliasPrefix?.getPointer(this)) }

fun OpenPrivateNamespaceW(lpBoundaryDescriptor: CPointer<*>?, lpAliasPrefix: CPointer<*>?): COpaquePointer? = proc(procs, 215, "KERNEL32.dll", "OpenPrivateNamespaceW").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpBoundaryDescriptor), address(lpAliasPrefix)).toCPointer<COpaque>()

fun OpenPrivateNamespaceW(lpBoundaryDescriptor: CValuesRef<*>?, lpAliasPrefix: CValuesRef<*>?): COpaquePointer? = memScoped { OpenPrivateNamespaceW(lpBoundaryDescriptor?.getPointer(this), lpAliasPrefix?.getPointer(this)) }

fun ClosePrivateNamespace(Handle: CPointer<*>?, Flags: UInt): UByte = proc(procs, 216, "KERNEL32.dll", "ClosePrivateNamespace").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(Handle), Flags.toInt()).toUByte()

fun ClosePrivateNamespace(Handle: CValuesRef<*>?, Flags: UInt): UByte = memScoped { ClosePrivateNamespace(Handle?.getPointer(this), Flags) }

fun CreateBoundaryDescriptorW(Name: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 217, "KERNEL32.dll", "CreateBoundaryDescriptorW").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(Name), Flags.toInt()).toCPointer<COpaque>()

fun CreateBoundaryDescriptorW(Name: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { CreateBoundaryDescriptorW(Name?.getPointer(this), Flags) }

fun AddSIDToBoundaryDescriptor(BoundaryDescriptor: CPointer<*>?, RequiredSid: CPointer<*>?): Int = proc(procs, 218, "KERNEL32.dll", "AddSIDToBoundaryDescriptor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BoundaryDescriptor), address(RequiredSid))

fun AddSIDToBoundaryDescriptor(BoundaryDescriptor: CValuesRef<*>?, RequiredSid: CValuesRef<*>?): Int = memScoped { AddSIDToBoundaryDescriptor(BoundaryDescriptor?.getPointer(this), RequiredSid?.getPointer(this)) }

fun DeleteBoundaryDescriptor(BoundaryDescriptor: CPointer<*>?): Unit = proc(procs, 219, "KERNEL32.dll", "DeleteBoundaryDescriptor").toCPointer<CFunction<(Long) -> Unit>>()!!(address(BoundaryDescriptor))

fun DeleteBoundaryDescriptor(BoundaryDescriptor: CValuesRef<*>?): Unit = memScoped { DeleteBoundaryDescriptor(BoundaryDescriptor?.getPointer(this)) }

fun GetNumaHighestNodeNumber(HighestNodeNumber: CPointer<*>?): Int = proc(procs, 220, "KERNEL32.dll", "GetNumaHighestNodeNumber").toCPointer<CFunction<(Long) -> Int>>()!!(address(HighestNodeNumber))

fun GetNumaHighestNodeNumber(HighestNodeNumber: CValuesRef<*>?): Int = memScoped { GetNumaHighestNodeNumber(HighestNodeNumber?.getPointer(this)) }

fun GetNumaNodeProcessorMaskEx(Node: UShort, ProcessorMask: CPointer<*>?): Int = proc(procs, 221, "KERNEL32.dll", "GetNumaNodeProcessorMaskEx").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Node.toInt(), address(ProcessorMask))

fun GetNumaNodeProcessorMaskEx(Node: UShort, ProcessorMask: CValuesRef<*>?): Int = memScoped { GetNumaNodeProcessorMaskEx(Node, ProcessorMask?.getPointer(this)) }

fun GetNumaNodeProcessorMask2(NodeNumber: UShort, ProcessorMasks: CPointer<*>?, ProcessorMaskCount: UShort, RequiredMaskCount: CPointer<*>?): Int = proc(procs, 222, "KERNEL32.dll", "GetNumaNodeProcessorMask2").toCPointer<CFunction<(Int, Long, Int, Long) -> Int>>()!!(NodeNumber.toInt(), address(ProcessorMasks), ProcessorMaskCount.toInt(), address(RequiredMaskCount))

fun GetNumaNodeProcessorMask2(NodeNumber: UShort, ProcessorMasks: CValuesRef<*>?, ProcessorMaskCount: UShort, RequiredMaskCount: CValuesRef<*>?): Int = memScoped { GetNumaNodeProcessorMask2(NodeNumber, ProcessorMasks?.getPointer(this), ProcessorMaskCount, RequiredMaskCount?.getPointer(this)) }

fun GetNumaProximityNodeEx(ProximityId: UInt, NodeNumber: CPointer<*>?): Int = proc(procs, 223, "KERNEL32.dll", "GetNumaProximityNodeEx").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ProximityId.toInt(), address(NodeNumber))

fun GetNumaProximityNodeEx(ProximityId: UInt, NodeNumber: CValuesRef<*>?): Int = memScoped { GetNumaProximityNodeEx(ProximityId, NodeNumber?.getPointer(this)) }

fun GetProcessGroupAffinity(hProcess: CPointer<*>?, GroupCount: CPointer<*>?, GroupArray: CPointer<*>?): Int = proc(procs, 224, "KERNEL32.dll", "GetProcessGroupAffinity").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(GroupCount), address(GroupArray))

fun GetProcessGroupAffinity(hProcess: CValuesRef<*>?, GroupCount: CValuesRef<*>?, GroupArray: CValuesRef<*>?): Int = memScoped { GetProcessGroupAffinity(hProcess?.getPointer(this), GroupCount?.getPointer(this), GroupArray?.getPointer(this)) }

fun GetThreadGroupAffinity(hThread: CPointer<*>?, GroupAffinity: CPointer<*>?): Int = proc(procs, 225, "KERNEL32.dll", "GetThreadGroupAffinity").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hThread), address(GroupAffinity))

fun GetThreadGroupAffinity(hThread: CValuesRef<*>?, GroupAffinity: CValuesRef<*>?): Int = memScoped { GetThreadGroupAffinity(hThread?.getPointer(this), GroupAffinity?.getPointer(this)) }

fun SetThreadGroupAffinity(hThread: CPointer<*>?, GroupAffinity: CPointer<*>?, PreviousGroupAffinity: CPointer<*>?): Int = proc(procs, 226, "KERNEL32.dll", "SetThreadGroupAffinity").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hThread), address(GroupAffinity), address(PreviousGroupAffinity))

fun SetThreadGroupAffinity(hThread: CValuesRef<*>?, GroupAffinity: CValuesRef<*>?, PreviousGroupAffinity: CValuesRef<*>?): Int = memScoped { SetThreadGroupAffinity(hThread?.getPointer(this), GroupAffinity?.getPointer(this), PreviousGroupAffinity?.getPointer(this)) }

fun AvRevertMmThreadCharacteristics(AvrtHandle: CValue<AVRT_TASK_HANDLE>): Int = memScoped { proc(procs, 227, "AVRT.dll", "AvRevertMmThreadCharacteristics").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(AvrtHandle.getPointer(this), sizeOf<AVRT_TASK_HANDLE>())) }

fun AvSetMmThreadPriority(AvrtHandle: CValue<AVRT_TASK_HANDLE>, Priority: Int): Int = memScoped { proc(procs, 228, "AVRT.dll", "AvSetMmThreadPriority").toCPointer<CFunction<(Long, Int) -> Int>>()!!(byValue(AvrtHandle.getPointer(this), sizeOf<AVRT_TASK_HANDLE>()), Priority) }

fun AvRtCreateThreadOrderingGroup(Context: CPointer<*>?, Period: CPointer<*>?, ThreadOrderingGuid: CPointer<*>?, Timeout: CPointer<*>?): Int = proc(procs, 229, "AVRT.dll", "AvRtCreateThreadOrderingGroup").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Context), address(Period), address(ThreadOrderingGuid), address(Timeout))

fun AvRtCreateThreadOrderingGroup(Context: CValuesRef<*>?, Period: CValuesRef<*>?, ThreadOrderingGuid: CValuesRef<*>?, Timeout: CValuesRef<*>?): Int = memScoped { AvRtCreateThreadOrderingGroup(Context?.getPointer(this), Period?.getPointer(this), ThreadOrderingGuid?.getPointer(this), Timeout?.getPointer(this)) }

fun AvRtCreateThreadOrderingGroupExA(Context: CPointer<*>?, Period: CPointer<*>?, ThreadOrderingGuid: CPointer<*>?, Timeout: CPointer<*>?, TaskName: CPointer<*>?): Int = proc(procs, 230, "AVRT.dll", "AvRtCreateThreadOrderingGroupExA").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(Context), address(Period), address(ThreadOrderingGuid), address(Timeout), address(TaskName))

fun AvRtCreateThreadOrderingGroupExA(Context: CValuesRef<*>?, Period: CValuesRef<*>?, ThreadOrderingGuid: CValuesRef<*>?, Timeout: CValuesRef<*>?, TaskName: CValuesRef<*>?): Int = memScoped { AvRtCreateThreadOrderingGroupExA(Context?.getPointer(this), Period?.getPointer(this), ThreadOrderingGuid?.getPointer(this), Timeout?.getPointer(this), TaskName?.getPointer(this)) }

fun AvRtCreateThreadOrderingGroupExW(Context: CPointer<*>?, Period: CPointer<*>?, ThreadOrderingGuid: CPointer<*>?, Timeout: CPointer<*>?, TaskName: CPointer<*>?): Int = proc(procs, 231, "AVRT.dll", "AvRtCreateThreadOrderingGroupExW").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(Context), address(Period), address(ThreadOrderingGuid), address(Timeout), address(TaskName))

fun AvRtCreateThreadOrderingGroupExW(Context: CValuesRef<*>?, Period: CValuesRef<*>?, ThreadOrderingGuid: CValuesRef<*>?, Timeout: CValuesRef<*>?, TaskName: CValuesRef<*>?): Int = memScoped { AvRtCreateThreadOrderingGroupExW(Context?.getPointer(this), Period?.getPointer(this), ThreadOrderingGuid?.getPointer(this), Timeout?.getPointer(this), TaskName?.getPointer(this)) }

fun AvRtJoinThreadOrderingGroup(Context: CPointer<*>?, ThreadOrderingGuid: CPointer<*>?, Before: Int): Int = proc(procs, 232, "AVRT.dll", "AvRtJoinThreadOrderingGroup").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(Context), address(ThreadOrderingGuid), Before)

fun AvRtJoinThreadOrderingGroup(Context: CValuesRef<*>?, ThreadOrderingGuid: CValuesRef<*>?, Before: Int): Int = memScoped { AvRtJoinThreadOrderingGroup(Context?.getPointer(this), ThreadOrderingGuid?.getPointer(this), Before) }

fun AvRtWaitOnThreadOrderingGroup(Context: CValue<AVRT_THREAD_ORDERING_GROUP_HANDLE>): Int = memScoped { proc(procs, 233, "AVRT.dll", "AvRtWaitOnThreadOrderingGroup").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(Context.getPointer(this), sizeOf<AVRT_THREAD_ORDERING_GROUP_HANDLE>())) }

fun AvRtLeaveThreadOrderingGroup(Context: CValue<AVRT_THREAD_ORDERING_GROUP_HANDLE>): Int = memScoped { proc(procs, 234, "AVRT.dll", "AvRtLeaveThreadOrderingGroup").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(Context.getPointer(this), sizeOf<AVRT_THREAD_ORDERING_GROUP_HANDLE>())) }

fun AvRtDeleteThreadOrderingGroup(Context: CValue<AVRT_THREAD_ORDERING_GROUP_HANDLE>): Int = memScoped { proc(procs, 235, "AVRT.dll", "AvRtDeleteThreadOrderingGroup").toCPointer<CFunction<(Long) -> Int>>()!!(byValue(Context.getPointer(this), sizeOf<AVRT_THREAD_ORDERING_GROUP_HANDLE>())) }

fun AvQuerySystemResponsiveness(AvrtHandle: CValue<AVRT_TASK_HANDLE>, SystemResponsivenessValue: CPointer<*>?): Int = memScoped { proc(procs, 236, "AVRT.dll", "AvQuerySystemResponsiveness").toCPointer<CFunction<(Long, Long) -> Int>>()!!(byValue(AvrtHandle.getPointer(this), sizeOf<AVRT_TASK_HANDLE>()), address(SystemResponsivenessValue)) }

fun AvQuerySystemResponsiveness(AvrtHandle: CValue<AVRT_TASK_HANDLE>, SystemResponsivenessValue: CValuesRef<*>?): Int = memScoped { AvQuerySystemResponsiveness(AvrtHandle, SystemResponsivenessValue?.getPointer(this)) }

fun RtwqStartup(): Int = proc(procs, 237, "RTWorkQ.dll", "RtwqStartup").toCPointer<CFunction<() -> Int>>()!!()

fun RtwqShutdown(): Int = proc(procs, 238, "RTWorkQ.dll", "RtwqShutdown").toCPointer<CFunction<() -> Int>>()!!()

fun RtwqLockWorkQueue(workQueueId: UInt): Int = proc(procs, 239, "RTWorkQ.dll", "RtwqLockWorkQueue").toCPointer<CFunction<(Int) -> Int>>()!!(workQueueId.toInt())

fun RtwqUnlockWorkQueue(workQueueId: UInt): Int = proc(procs, 240, "RTWorkQ.dll", "RtwqUnlockWorkQueue").toCPointer<CFunction<(Int) -> Int>>()!!(workQueueId.toInt())

fun RtwqLockSharedWorkQueue(usageClass: CPointer<*>?, basePriority: Int, taskId: CPointer<*>?, id: CPointer<*>?): Int = proc(procs, 241, "RTWorkQ.dll", "RtwqLockSharedWorkQueue").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(usageClass), basePriority, address(taskId), address(id))

fun RtwqLockSharedWorkQueue(usageClass: CValuesRef<*>?, basePriority: Int, taskId: CValuesRef<*>?, id: CValuesRef<*>?): Int = memScoped { RtwqLockSharedWorkQueue(usageClass?.getPointer(this), basePriority, taskId?.getPointer(this), id?.getPointer(this)) }

fun RtwqJoinWorkQueue(workQueueId: UInt, hFile: CPointer<*>?, out0: CPointer<*>?): Int = proc(procs, 242, "RTWorkQ.dll", "RtwqJoinWorkQueue").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(workQueueId.toInt(), address(hFile), address(out0))

fun RtwqJoinWorkQueue(workQueueId: UInt, hFile: CValuesRef<*>?, out0: CValuesRef<*>?): Int = memScoped { RtwqJoinWorkQueue(workQueueId, hFile?.getPointer(this), out0?.getPointer(this)) }

fun RtwqUnjoinWorkQueue(workQueueId: UInt, hFile: CPointer<*>?): Int = proc(procs, 243, "RTWorkQ.dll", "RtwqUnjoinWorkQueue").toCPointer<CFunction<(Int, Long) -> Int>>()!!(workQueueId.toInt(), address(hFile))

fun RtwqUnjoinWorkQueue(workQueueId: UInt, hFile: CValuesRef<*>?): Int = memScoped { RtwqUnjoinWorkQueue(workQueueId, hFile?.getPointer(this)) }

fun RtwqCreateAsyncResult(appObject: CPointer<*>?, callback: CPointer<*>?, appState: CPointer<*>?, asyncResult: CPointer<*>?): Int = proc(procs, 244, "RTWorkQ.dll", "RtwqCreateAsyncResult").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(appObject), address(callback), address(appState), address(asyncResult))

fun RtwqCreateAsyncResult(appObject: CValuesRef<*>?, callback: CValuesRef<*>?, appState: CValuesRef<*>?, asyncResult: CValuesRef<*>?): Int = memScoped { RtwqCreateAsyncResult(appObject?.getPointer(this), callback?.getPointer(this), appState?.getPointer(this), asyncResult?.getPointer(this)) }

fun RtwqInvokeCallback(result: CPointer<*>?): Int = proc(procs, 245, "RTWorkQ.dll", "RtwqInvokeCallback").toCPointer<CFunction<(Long) -> Int>>()!!(address(result))

fun RtwqInvokeCallback(result: CValuesRef<*>?): Int = memScoped { RtwqInvokeCallback(result?.getPointer(this)) }

fun RtwqLockPlatform(): Int = proc(procs, 246, "RTWorkQ.dll", "RtwqLockPlatform").toCPointer<CFunction<() -> Int>>()!!()

fun RtwqUnlockPlatform(): Int = proc(procs, 247, "RTWorkQ.dll", "RtwqUnlockPlatform").toCPointer<CFunction<() -> Int>>()!!()

fun RtwqRegisterPlatformWithMMCSS(usageClass: CPointer<*>?, taskId: CPointer<*>?, lPriority: Int): Int = proc(procs, 248, "RTWorkQ.dll", "RtwqRegisterPlatformWithMMCSS").toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(usageClass), address(taskId), lPriority)

fun RtwqRegisterPlatformWithMMCSS(usageClass: CValuesRef<*>?, taskId: CValuesRef<*>?, lPriority: Int): Int = memScoped { RtwqRegisterPlatformWithMMCSS(usageClass?.getPointer(this), taskId?.getPointer(this), lPriority) }

fun RtwqUnregisterPlatformFromMMCSS(): Int = proc(procs, 249, "RTWorkQ.dll", "RtwqUnregisterPlatformFromMMCSS").toCPointer<CFunction<() -> Int>>()!!()

fun RtwqPutWorkItem(dwQueue: UInt, lPriority: Int, result: CPointer<*>?): Int = proc(procs, 250, "RTWorkQ.dll", "RtwqPutWorkItem").toCPointer<CFunction<(Int, Int, Long) -> Int>>()!!(dwQueue.toInt(), lPriority, address(result))

fun RtwqPutWorkItem(dwQueue: UInt, lPriority: Int, result: CValuesRef<*>?): Int = memScoped { RtwqPutWorkItem(dwQueue, lPriority, result?.getPointer(this)) }

fun RtwqPutWaitingWorkItem(hEvent: CPointer<*>?, lPriority: Int, result: CPointer<*>?, key: CPointer<*>?): Int = proc(procs, 251, "RTWorkQ.dll", "RtwqPutWaitingWorkItem").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hEvent), lPriority, address(result), address(key))

fun RtwqPutWaitingWorkItem(hEvent: CValuesRef<*>?, lPriority: Int, result: CValuesRef<*>?, key: CValuesRef<*>?): Int = memScoped { RtwqPutWaitingWorkItem(hEvent?.getPointer(this), lPriority, result?.getPointer(this), key?.getPointer(this)) }

fun RtwqAllocateSerialWorkQueue(workQueueIdIn: UInt, workQueueIdOut: CPointer<*>?): Int = proc(procs, 252, "RTWorkQ.dll", "RtwqAllocateSerialWorkQueue").toCPointer<CFunction<(Int, Long) -> Int>>()!!(workQueueIdIn.toInt(), address(workQueueIdOut))

fun RtwqAllocateSerialWorkQueue(workQueueIdIn: UInt, workQueueIdOut: CValuesRef<*>?): Int = memScoped { RtwqAllocateSerialWorkQueue(workQueueIdIn, workQueueIdOut?.getPointer(this)) }

fun RtwqScheduleWorkItem(result: CPointer<*>?, Timeout: Long, key: CPointer<*>?): Int = proc(procs, 253, "RTWorkQ.dll", "RtwqScheduleWorkItem").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(result), Timeout, address(key))

fun RtwqScheduleWorkItem(result: CValuesRef<*>?, Timeout: Long, key: CValuesRef<*>?): Int = memScoped { RtwqScheduleWorkItem(result?.getPointer(this), Timeout, key?.getPointer(this)) }

fun RtwqAddPeriodicCallback(Callback: CPointer<*>?, context: CPointer<*>?, key: CPointer<*>?): Int = proc(procs, 254, "RTWorkQ.dll", "RtwqAddPeriodicCallback").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Callback), address(context), address(key))

fun RtwqAddPeriodicCallback(Callback: CValuesRef<*>?, context: CValuesRef<*>?, key: CValuesRef<*>?): Int = memScoped { RtwqAddPeriodicCallback(Callback?.getPointer(this), context?.getPointer(this), key?.getPointer(this)) }

fun RtwqRemovePeriodicCallback(dwKey: UInt): Int = proc(procs, 255, "RTWorkQ.dll", "RtwqRemovePeriodicCallback").toCPointer<CFunction<(Int) -> Int>>()!!(dwKey.toInt())

fun RtwqCancelWorkItem(Key: ULong): Int = proc(procs, 256, "RTWorkQ.dll", "RtwqCancelWorkItem").toCPointer<CFunction<(Long) -> Int>>()!!(Key.toLong())

fun RtwqAllocateWorkQueue(WorkQueueType: Int, workQueueId: CPointer<*>?): Int = proc(procs, 257, "RTWorkQ.dll", "RtwqAllocateWorkQueue").toCPointer<CFunction<(Int, Long) -> Int>>()!!(WorkQueueType, address(workQueueId))

fun RtwqAllocateWorkQueue(WorkQueueType: Int, workQueueId: CValuesRef<*>?): Int = memScoped { RtwqAllocateWorkQueue(WorkQueueType, workQueueId?.getPointer(this)) }

fun RtwqBeginRegisterWorkQueueWithMMCSS(workQueueId: UInt, usageClass: CPointer<*>?, dwTaskId: UInt, lPriority: Int, doneCallback: CPointer<*>?, doneState: CPointer<*>?): Int = proc(procs, 258, "RTWorkQ.dll", "RtwqBeginRegisterWorkQueueWithMMCSS").toCPointer<CFunction<(Int, Long, Int, Int, Long, Long) -> Int>>()!!(workQueueId.toInt(), address(usageClass), dwTaskId.toInt(), lPriority, address(doneCallback), address(doneState))

fun RtwqBeginRegisterWorkQueueWithMMCSS(workQueueId: UInt, usageClass: CValuesRef<*>?, dwTaskId: UInt, lPriority: Int, doneCallback: CValuesRef<*>?, doneState: CValuesRef<*>?): Int = memScoped { RtwqBeginRegisterWorkQueueWithMMCSS(workQueueId, usageClass?.getPointer(this), dwTaskId, lPriority, doneCallback?.getPointer(this), doneState?.getPointer(this)) }

fun RtwqBeginUnregisterWorkQueueWithMMCSS(workQueueId: UInt, doneCallback: CPointer<*>?, doneState: CPointer<*>?): Int = proc(procs, 259, "RTWorkQ.dll", "RtwqBeginUnregisterWorkQueueWithMMCSS").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(workQueueId.toInt(), address(doneCallback), address(doneState))

fun RtwqBeginUnregisterWorkQueueWithMMCSS(workQueueId: UInt, doneCallback: CValuesRef<*>?, doneState: CValuesRef<*>?): Int = memScoped { RtwqBeginUnregisterWorkQueueWithMMCSS(workQueueId, doneCallback?.getPointer(this), doneState?.getPointer(this)) }

fun RtwqEndRegisterWorkQueueWithMMCSS(result: CPointer<*>?, taskId: CPointer<*>?): Int = proc(procs, 260, "RTWorkQ.dll", "RtwqEndRegisterWorkQueueWithMMCSS").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(result), address(taskId))

fun RtwqEndRegisterWorkQueueWithMMCSS(result: CValuesRef<*>?, taskId: CValuesRef<*>?): Int = memScoped { RtwqEndRegisterWorkQueueWithMMCSS(result?.getPointer(this), taskId?.getPointer(this)) }

fun RtwqGetWorkQueueMMCSSClass(workQueueId: UInt, usageClass: CPointer<*>?, usageClassLength: CPointer<*>?): Int = proc(procs, 261, "RTWorkQ.dll", "RtwqGetWorkQueueMMCSSClass").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(workQueueId.toInt(), address(usageClass), address(usageClassLength))

fun RtwqGetWorkQueueMMCSSClass(workQueueId: UInt, usageClass: CValuesRef<*>?, usageClassLength: CValuesRef<*>?): Int = memScoped { RtwqGetWorkQueueMMCSSClass(workQueueId, usageClass?.getPointer(this), usageClassLength?.getPointer(this)) }

fun RtwqGetWorkQueueMMCSSTaskId(workQueueId: UInt, taskId: CPointer<*>?): Int = proc(procs, 262, "RTWorkQ.dll", "RtwqGetWorkQueueMMCSSTaskId").toCPointer<CFunction<(Int, Long) -> Int>>()!!(workQueueId.toInt(), address(taskId))

fun RtwqGetWorkQueueMMCSSTaskId(workQueueId: UInt, taskId: CValuesRef<*>?): Int = memScoped { RtwqGetWorkQueueMMCSSTaskId(workQueueId, taskId?.getPointer(this)) }

fun RtwqGetWorkQueueMMCSSPriority(workQueueId: UInt, priority: CPointer<*>?): Int = proc(procs, 263, "RTWorkQ.dll", "RtwqGetWorkQueueMMCSSPriority").toCPointer<CFunction<(Int, Long) -> Int>>()!!(workQueueId.toInt(), address(priority))

fun RtwqGetWorkQueueMMCSSPriority(workQueueId: UInt, priority: CValuesRef<*>?): Int = memScoped { RtwqGetWorkQueueMMCSSPriority(workQueueId, priority?.getPointer(this)) }

fun RtwqRegisterPlatformEvents(platformEvents: CPointer<*>?): Int = proc(procs, 264, "RTWorkQ.dll", "RtwqRegisterPlatformEvents").toCPointer<CFunction<(Long) -> Int>>()!!(address(platformEvents))

fun RtwqRegisterPlatformEvents(platformEvents: CValuesRef<*>?): Int = memScoped { RtwqRegisterPlatformEvents(platformEvents?.getPointer(this)) }

fun RtwqUnregisterPlatformEvents(platformEvents: CPointer<*>?): Int = proc(procs, 265, "RTWorkQ.dll", "RtwqUnregisterPlatformEvents").toCPointer<CFunction<(Long) -> Int>>()!!(address(platformEvents))

fun RtwqUnregisterPlatformEvents(platformEvents: CValuesRef<*>?): Int = memScoped { RtwqUnregisterPlatformEvents(platformEvents?.getPointer(this)) }

fun RtwqSetLongRunning(workQueueId: UInt, enable: Int): Int = proc(procs, 266, "RTWorkQ.dll", "RtwqSetLongRunning").toCPointer<CFunction<(Int, Int) -> Int>>()!!(workQueueId.toInt(), enable)

fun RtwqSetDeadline(workQueueId: UInt, deadlineInHNS: Long, pRequest: CPointer<*>?): Int = proc(procs, 267, "RTWorkQ.dll", "RtwqSetDeadline").toCPointer<CFunction<(Int, Long, Long) -> Int>>()!!(workQueueId.toInt(), deadlineInHNS, address(pRequest))

fun RtwqSetDeadline(workQueueId: UInt, deadlineInHNS: Long, pRequest: CValuesRef<*>?): Int = memScoped { RtwqSetDeadline(workQueueId, deadlineInHNS, pRequest?.getPointer(this)) }

fun RtwqSetDeadline2(workQueueId: UInt, deadlineInHNS: Long, preDeadlineInHNS: Long, pRequest: CPointer<*>?): Int = proc(procs, 268, "RTWorkQ.dll", "RtwqSetDeadline2").toCPointer<CFunction<(Int, Long, Long, Long) -> Int>>()!!(workQueueId.toInt(), deadlineInHNS, preDeadlineInHNS, address(pRequest))

fun RtwqSetDeadline2(workQueueId: UInt, deadlineInHNS: Long, preDeadlineInHNS: Long, pRequest: CValuesRef<*>?): Int = memScoped { RtwqSetDeadline2(workQueueId, deadlineInHNS, preDeadlineInHNS, pRequest?.getPointer(this)) }

fun RtwqCancelDeadline(pRequest: CPointer<*>?): Int = proc(procs, 269, "RTWorkQ.dll", "RtwqCancelDeadline").toCPointer<CFunction<(Long) -> Int>>()!!(address(pRequest))

fun RtwqCancelDeadline(pRequest: CValuesRef<*>?): Int = memScoped { RtwqCancelDeadline(pRequest?.getPointer(this)) }

fun GetProcessHandleFromHwnd(hwnd: CPointer<*>?): COpaquePointer? = proc(procs, 270, "OLEACC.dll", "GetProcessHandleFromHwnd").toCPointer<CFunction<(Long) -> Long>>()!!(address(hwnd)).toCPointer<COpaque>()

fun GetProcessHandleFromHwnd(hwnd: CValuesRef<*>?): COpaquePointer? = memScoped { GetProcessHandleFromHwnd(hwnd?.getPointer(this)) }

fun AttachThreadInput(idAttach: UInt, idAttachTo: UInt, fAttach: Int): Int = proc(procs, 271, "USER32.dll", "AttachThreadInput").toCPointer<CFunction<(Int, Int, Int) -> Int>>()!!(idAttach.toInt(), idAttachTo.toInt(), fAttach)

fun WaitForInputIdle(hProcess: CPointer<*>?, dwMilliseconds: UInt): UInt = proc(procs, 272, "USER32.dll", "WaitForInputIdle").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hProcess), dwMilliseconds.toInt()).toUInt()

fun WaitForInputIdle(hProcess: CValuesRef<*>?, dwMilliseconds: UInt): UInt = memScoped { WaitForInputIdle(hProcess?.getPointer(this), dwMilliseconds) }

fun GetGuiResources(hProcess: CPointer<*>?, uiFlags: UInt): UInt = proc(procs, 273, "USER32.dll", "GetGuiResources").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(hProcess), uiFlags.toInt()).toUInt()

fun GetGuiResources(hProcess: CValuesRef<*>?, uiFlags: UInt): UInt = memScoped { GetGuiResources(hProcess?.getPointer(this), uiFlags) }

fun IsImmersiveProcess(hProcess: CPointer<*>?): Int = proc(procs, 274, "USER32.dll", "IsImmersiveProcess").toCPointer<CFunction<(Long) -> Int>>()!!(address(hProcess))

fun IsImmersiveProcess(hProcess: CValuesRef<*>?): Int = memScoped { IsImmersiveProcess(hProcess?.getPointer(this)) }

fun SetProcessRestrictionExemption(fEnableExemption: Int): Int = proc(procs, 275, "USER32.dll", "SetProcessRestrictionExemption").toCPointer<CFunction<(Int) -> Int>>()!!(fEnableExemption)

fun GetProcessAffinityMask(hProcess: CPointer<*>?, lpProcessAffinityMask: CPointer<*>?, lpSystemAffinityMask: CPointer<*>?): Int = proc(procs, 276, "KERNEL32.dll", "GetProcessAffinityMask").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(lpProcessAffinityMask), address(lpSystemAffinityMask))

fun GetProcessAffinityMask(hProcess: CValuesRef<*>?, lpProcessAffinityMask: CValuesRef<*>?, lpSystemAffinityMask: CValuesRef<*>?): Int = memScoped { GetProcessAffinityMask(hProcess?.getPointer(this), lpProcessAffinityMask?.getPointer(this), lpSystemAffinityMask?.getPointer(this)) }

fun SetProcessAffinityMask(hProcess: CPointer<*>?, dwProcessAffinityMask: ULong): Int = proc(procs, 277, "KERNEL32.dll", "SetProcessAffinityMask").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), dwProcessAffinityMask.toLong())

fun SetProcessAffinityMask(hProcess: CValuesRef<*>?, dwProcessAffinityMask: ULong): Int = memScoped { SetProcessAffinityMask(hProcess?.getPointer(this), dwProcessAffinityMask) }

fun GetProcessIoCounters(hProcess: CPointer<*>?, lpIoCounters: CPointer<*>?): Int = proc(procs, 278, "KERNEL32.dll", "GetProcessIoCounters").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hProcess), address(lpIoCounters))

fun GetProcessIoCounters(hProcess: CValuesRef<*>?, lpIoCounters: CValuesRef<*>?): Int = memScoped { GetProcessIoCounters(hProcess?.getPointer(this), lpIoCounters?.getPointer(this)) }

fun SwitchToFiber(lpFiber: CPointer<*>?): Unit = proc(procs, 279, "KERNEL32.dll", "SwitchToFiber").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpFiber))

fun SwitchToFiber(lpFiber: CValuesRef<*>?): Unit = memScoped { SwitchToFiber(lpFiber?.getPointer(this)) }

fun DeleteFiber(lpFiber: CPointer<*>?): Unit = proc(procs, 280, "KERNEL32.dll", "DeleteFiber").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpFiber))

fun DeleteFiber(lpFiber: CValuesRef<*>?): Unit = memScoped { DeleteFiber(lpFiber?.getPointer(this)) }

fun ConvertFiberToThread(): Int = proc(procs, 281, "KERNEL32.dll", "ConvertFiberToThread").toCPointer<CFunction<() -> Int>>()!!()

fun CreateFiberEx(dwStackCommitSize: ULong, dwStackReserveSize: ULong, dwFlags: UInt, lpStartAddress: CPointer<*>?, lpParameter: CPointer<*>?): COpaquePointer? = proc(procs, 282, "KERNEL32.dll", "CreateFiberEx").toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Long>>()!!(dwStackCommitSize.toLong(), dwStackReserveSize.toLong(), dwFlags.toInt(), address(lpStartAddress), address(lpParameter)).toCPointer<COpaque>()

fun CreateFiberEx(dwStackCommitSize: ULong, dwStackReserveSize: ULong, dwFlags: UInt, lpStartAddress: CValuesRef<*>?, lpParameter: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFiberEx(dwStackCommitSize, dwStackReserveSize, dwFlags, lpStartAddress?.getPointer(this), lpParameter?.getPointer(this)) }

fun ConvertThreadToFiberEx(lpParameter: CPointer<*>?, dwFlags: UInt): COpaquePointer? = proc(procs, 283, "KERNEL32.dll", "ConvertThreadToFiberEx").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(lpParameter), dwFlags.toInt()).toCPointer<COpaque>()

fun ConvertThreadToFiberEx(lpParameter: CValuesRef<*>?, dwFlags: UInt): COpaquePointer? = memScoped { ConvertThreadToFiberEx(lpParameter?.getPointer(this), dwFlags) }

fun CreateFiber(dwStackSize: ULong, lpStartAddress: CPointer<*>?, lpParameter: CPointer<*>?): COpaquePointer? = proc(procs, 284, "KERNEL32.dll", "CreateFiber").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(dwStackSize.toLong(), address(lpStartAddress), address(lpParameter)).toCPointer<COpaque>()

fun CreateFiber(dwStackSize: ULong, lpStartAddress: CValuesRef<*>?, lpParameter: CValuesRef<*>?): COpaquePointer? = memScoped { CreateFiber(dwStackSize, lpStartAddress?.getPointer(this), lpParameter?.getPointer(this)) }

fun ConvertThreadToFiber(lpParameter: CPointer<*>?): COpaquePointer? = proc(procs, 285, "KERNEL32.dll", "ConvertThreadToFiber").toCPointer<CFunction<(Long) -> Long>>()!!(address(lpParameter)).toCPointer<COpaque>()

fun ConvertThreadToFiber(lpParameter: CValuesRef<*>?): COpaquePointer? = memScoped { ConvertThreadToFiber(lpParameter?.getPointer(this)) }

fun CreateUmsCompletionList(UmsCompletionList: CPointer<*>?): Int = proc(procs, 286, "KERNEL32.dll", "CreateUmsCompletionList").toCPointer<CFunction<(Long) -> Int>>()!!(address(UmsCompletionList))

fun CreateUmsCompletionList(UmsCompletionList: CValuesRef<*>?): Int = memScoped { CreateUmsCompletionList(UmsCompletionList?.getPointer(this)) }

fun DequeueUmsCompletionListItems(UmsCompletionList: CPointer<*>?, WaitTimeOut: UInt, UmsThreadList: CPointer<*>?): Int = proc(procs, 287, "KERNEL32.dll", "DequeueUmsCompletionListItems").toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(UmsCompletionList), WaitTimeOut.toInt(), address(UmsThreadList))

fun DequeueUmsCompletionListItems(UmsCompletionList: CValuesRef<*>?, WaitTimeOut: UInt, UmsThreadList: CValuesRef<*>?): Int = memScoped { DequeueUmsCompletionListItems(UmsCompletionList?.getPointer(this), WaitTimeOut, UmsThreadList?.getPointer(this)) }

fun GetUmsCompletionListEvent(UmsCompletionList: CPointer<*>?, UmsCompletionEvent: CPointer<*>?): Int = proc(procs, 288, "KERNEL32.dll", "GetUmsCompletionListEvent").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(UmsCompletionList), address(UmsCompletionEvent))

fun GetUmsCompletionListEvent(UmsCompletionList: CValuesRef<*>?, UmsCompletionEvent: CValuesRef<*>?): Int = memScoped { GetUmsCompletionListEvent(UmsCompletionList?.getPointer(this), UmsCompletionEvent?.getPointer(this)) }

fun ExecuteUmsThread(UmsThread: CPointer<*>?): Int = proc(procs, 289, "KERNEL32.dll", "ExecuteUmsThread").toCPointer<CFunction<(Long) -> Int>>()!!(address(UmsThread))

fun ExecuteUmsThread(UmsThread: CValuesRef<*>?): Int = memScoped { ExecuteUmsThread(UmsThread?.getPointer(this)) }

fun UmsThreadYield(SchedulerParam: CPointer<*>?): Int = proc(procs, 290, "KERNEL32.dll", "UmsThreadYield").toCPointer<CFunction<(Long) -> Int>>()!!(address(SchedulerParam))

fun UmsThreadYield(SchedulerParam: CValuesRef<*>?): Int = memScoped { UmsThreadYield(SchedulerParam?.getPointer(this)) }

fun DeleteUmsCompletionList(UmsCompletionList: CPointer<*>?): Int = proc(procs, 291, "KERNEL32.dll", "DeleteUmsCompletionList").toCPointer<CFunction<(Long) -> Int>>()!!(address(UmsCompletionList))

fun DeleteUmsCompletionList(UmsCompletionList: CValuesRef<*>?): Int = memScoped { DeleteUmsCompletionList(UmsCompletionList?.getPointer(this)) }

fun GetCurrentUmsThread(): COpaquePointer? = proc(procs, 292, "KERNEL32.dll", "GetCurrentUmsThread").toCPointer<CFunction<() -> Long>>()!!().toCPointer<COpaque>()

fun GetNextUmsListItem(UmsContext: CPointer<*>?): COpaquePointer? = proc(procs, 293, "KERNEL32.dll", "GetNextUmsListItem").toCPointer<CFunction<(Long) -> Long>>()!!(address(UmsContext)).toCPointer<COpaque>()

fun GetNextUmsListItem(UmsContext: CValuesRef<*>?): COpaquePointer? = memScoped { GetNextUmsListItem(UmsContext?.getPointer(this)) }

fun QueryUmsThreadInformation(UmsThread: CPointer<*>?, UmsThreadInfoClass: Int, UmsThreadInformation: CPointer<*>?, UmsThreadInformationLength: UInt, ReturnLength: CPointer<*>?): Int = proc(procs, 294, "KERNEL32.dll", "QueryUmsThreadInformation").toCPointer<CFunction<(Long, Int, Long, Int, Long) -> Int>>()!!(address(UmsThread), UmsThreadInfoClass, address(UmsThreadInformation), UmsThreadInformationLength.toInt(), address(ReturnLength))

fun QueryUmsThreadInformation(UmsThread: CValuesRef<*>?, UmsThreadInfoClass: Int, UmsThreadInformation: CValuesRef<*>?, UmsThreadInformationLength: UInt, ReturnLength: CValuesRef<*>?): Int = memScoped { QueryUmsThreadInformation(UmsThread?.getPointer(this), UmsThreadInfoClass, UmsThreadInformation?.getPointer(this), UmsThreadInformationLength, ReturnLength?.getPointer(this)) }

fun SetUmsThreadInformation(UmsThread: CPointer<*>?, UmsThreadInfoClass: Int, UmsThreadInformation: CPointer<*>?, UmsThreadInformationLength: UInt): Int = proc(procs, 295, "KERNEL32.dll", "SetUmsThreadInformation").toCPointer<CFunction<(Long, Int, Long, Int) -> Int>>()!!(address(UmsThread), UmsThreadInfoClass, address(UmsThreadInformation), UmsThreadInformationLength.toInt())

fun SetUmsThreadInformation(UmsThread: CValuesRef<*>?, UmsThreadInfoClass: Int, UmsThreadInformation: CValuesRef<*>?, UmsThreadInformationLength: UInt): Int = memScoped { SetUmsThreadInformation(UmsThread?.getPointer(this), UmsThreadInfoClass, UmsThreadInformation?.getPointer(this), UmsThreadInformationLength) }

fun DeleteUmsThreadContext(UmsThread: CPointer<*>?): Int = proc(procs, 296, "KERNEL32.dll", "DeleteUmsThreadContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(UmsThread))

fun DeleteUmsThreadContext(UmsThread: CValuesRef<*>?): Int = memScoped { DeleteUmsThreadContext(UmsThread?.getPointer(this)) }

fun CreateUmsThreadContext(lpUmsThread: CPointer<*>?): Int = proc(procs, 297, "KERNEL32.dll", "CreateUmsThreadContext").toCPointer<CFunction<(Long) -> Int>>()!!(address(lpUmsThread))

fun CreateUmsThreadContext(lpUmsThread: CValuesRef<*>?): Int = memScoped { CreateUmsThreadContext(lpUmsThread?.getPointer(this)) }

fun EnterUmsSchedulingMode(SchedulerStartupInfo: CPointer<*>?): Int = proc(procs, 298, "KERNEL32.dll", "EnterUmsSchedulingMode").toCPointer<CFunction<(Long) -> Int>>()!!(address(SchedulerStartupInfo))

fun EnterUmsSchedulingMode(SchedulerStartupInfo: CValuesRef<*>?): Int = memScoped { EnterUmsSchedulingMode(SchedulerStartupInfo?.getPointer(this)) }

fun GetUmsSystemThreadInformation(ThreadHandle: CPointer<*>?, SystemThreadInfo: CPointer<*>?): Int = proc(procs, 299, "KERNEL32.dll", "GetUmsSystemThreadInformation").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ThreadHandle), address(SystemThreadInfo))

fun GetUmsSystemThreadInformation(ThreadHandle: CValuesRef<*>?, SystemThreadInfo: CValuesRef<*>?): Int = memScoped { GetUmsSystemThreadInformation(ThreadHandle?.getPointer(this), SystemThreadInfo?.getPointer(this)) }

fun SetThreadAffinityMask(hThread: CPointer<*>?, dwThreadAffinityMask: ULong): ULong = proc(procs, 300, "KERNEL32.dll", "SetThreadAffinityMask").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(hThread), dwThreadAffinityMask.toLong()).toULong()

fun SetThreadAffinityMask(hThread: CValuesRef<*>?, dwThreadAffinityMask: ULong): ULong = memScoped { SetThreadAffinityMask(hThread?.getPointer(this), dwThreadAffinityMask) }

fun SetProcessDEPPolicy(dwFlags: UInt): Int = proc(procs, 301, "KERNEL32.dll", "SetProcessDEPPolicy").toCPointer<CFunction<(Int) -> Int>>()!!(dwFlags.toInt())

fun GetProcessDEPPolicy(hProcess: CPointer<*>?, lpFlags: CPointer<*>?, lpPermanent: CPointer<*>?): Int = proc(procs, 302, "KERNEL32.dll", "GetProcessDEPPolicy").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(hProcess), address(lpFlags), address(lpPermanent))

fun GetProcessDEPPolicy(hProcess: CValuesRef<*>?, lpFlags: CValuesRef<*>?, lpPermanent: CValuesRef<*>?): Int = memScoped { GetProcessDEPPolicy(hProcess?.getPointer(this), lpFlags?.getPointer(this), lpPermanent?.getPointer(this)) }

fun PulseEvent(hEvent: CPointer<*>?): Int = proc(procs, 303, "KERNEL32.dll", "PulseEvent").toCPointer<CFunction<(Long) -> Int>>()!!(address(hEvent))

fun PulseEvent(hEvent: CValuesRef<*>?): Int = memScoped { PulseEvent(hEvent?.getPointer(this)) }

fun WinExec(lpCmdLine: CPointer<*>?, uCmdShow: UInt): UInt = proc(procs, 304, "KERNEL32.dll", "WinExec").toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(lpCmdLine), uCmdShow.toInt()).toUInt()

fun WinExec(lpCmdLine: CValuesRef<*>?, uCmdShow: UInt): UInt = memScoped { WinExec(lpCmdLine?.getPointer(this), uCmdShow) }

fun SignalObjectAndWait(hObjectToSignal: CPointer<*>?, hObjectToWaitOn: CPointer<*>?, dwMilliseconds: UInt, bAlertable: Int): UInt = proc(procs, 305, "KERNEL32.dll", "SignalObjectAndWait").toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(hObjectToSignal), address(hObjectToWaitOn), dwMilliseconds.toInt(), bAlertable).toUInt()

fun SignalObjectAndWait(hObjectToSignal: CValuesRef<*>?, hObjectToWaitOn: CValuesRef<*>?, dwMilliseconds: UInt, bAlertable: Int): UInt = memScoped { SignalObjectAndWait(hObjectToSignal?.getPointer(this), hObjectToWaitOn?.getPointer(this), dwMilliseconds, bAlertable) }

fun CreateSemaphoreA(lpSemaphoreAttributes: CPointer<*>?, lInitialCount: Int, lMaximumCount: Int, lpName: CPointer<*>?): COpaquePointer? = proc(procs, 306, "KERNEL32.dll", "CreateSemaphoreA").toCPointer<CFunction<(Long, Int, Int, Long) -> Long>>()!!(address(lpSemaphoreAttributes), lInitialCount, lMaximumCount, address(lpName)).toCPointer<COpaque>()

fun CreateSemaphoreA(lpSemaphoreAttributes: CValuesRef<*>?, lInitialCount: Int, lMaximumCount: Int, lpName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateSemaphoreA(lpSemaphoreAttributes?.getPointer(this), lInitialCount, lMaximumCount, lpName?.getPointer(this)) }

fun CreateWaitableTimerA(lpTimerAttributes: CPointer<*>?, bManualReset: Int, lpTimerName: CPointer<*>?): COpaquePointer? = proc(procs, 307, "KERNEL32.dll", "CreateWaitableTimerA").toCPointer<CFunction<(Long, Int, Long) -> Long>>()!!(address(lpTimerAttributes), bManualReset, address(lpTimerName)).toCPointer<COpaque>()

fun CreateWaitableTimerA(lpTimerAttributes: CValuesRef<*>?, bManualReset: Int, lpTimerName: CValuesRef<*>?): COpaquePointer? = memScoped { CreateWaitableTimerA(lpTimerAttributes?.getPointer(this), bManualReset, lpTimerName?.getPointer(this)) }

fun OpenWaitableTimerA(dwDesiredAccess: UInt, bInheritHandle: Int, lpTimerName: CPointer<*>?): COpaquePointer? = proc(procs, 308, "KERNEL32.dll", "OpenWaitableTimerA").toCPointer<CFunction<(Int, Int, Long) -> Long>>()!!(dwDesiredAccess.toInt(), bInheritHandle, address(lpTimerName)).toCPointer<COpaque>()

fun OpenWaitableTimerA(dwDesiredAccess: UInt, bInheritHandle: Int, lpTimerName: CValuesRef<*>?): COpaquePointer? = memScoped { OpenWaitableTimerA(dwDesiredAccess, bInheritHandle, lpTimerName?.getPointer(this)) }

fun CreateSemaphoreExA(lpSemaphoreAttributes: CPointer<*>?, lInitialCount: Int, lMaximumCount: Int, lpName: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 309, "KERNEL32.dll", "CreateSemaphoreExA").toCPointer<CFunction<(Long, Int, Int, Long, Int, Int) -> Long>>()!!(address(lpSemaphoreAttributes), lInitialCount, lMaximumCount, address(lpName), dwFlags.toInt(), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun CreateSemaphoreExA(lpSemaphoreAttributes: CValuesRef<*>?, lInitialCount: Int, lMaximumCount: Int, lpName: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = memScoped { CreateSemaphoreExA(lpSemaphoreAttributes?.getPointer(this), lInitialCount, lMaximumCount, lpName?.getPointer(this), dwFlags, dwDesiredAccess) }

fun CreateWaitableTimerExA(lpTimerAttributes: CPointer<*>?, lpTimerName: CPointer<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = proc(procs, 310, "KERNEL32.dll", "CreateWaitableTimerExA").toCPointer<CFunction<(Long, Long, Int, Int) -> Long>>()!!(address(lpTimerAttributes), address(lpTimerName), dwFlags.toInt(), dwDesiredAccess.toInt()).toCPointer<COpaque>()

fun CreateWaitableTimerExA(lpTimerAttributes: CValuesRef<*>?, lpTimerName: CValuesRef<*>?, dwFlags: UInt, dwDesiredAccess: UInt): COpaquePointer? = memScoped { CreateWaitableTimerExA(lpTimerAttributes?.getPointer(this), lpTimerName?.getPointer(this), dwFlags, dwDesiredAccess) }

fun QueryFullProcessImageNameA(hProcess: CPointer<*>?, dwFlags: UInt, lpExeName: CPointer<*>?, lpdwSize: CPointer<*>?): Int = proc(procs, 311, "KERNEL32.dll", "QueryFullProcessImageNameA").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hProcess), dwFlags.toInt(), address(lpExeName), address(lpdwSize))

fun QueryFullProcessImageNameA(hProcess: CValuesRef<*>?, dwFlags: UInt, lpExeName: CValuesRef<*>?, lpdwSize: CValuesRef<*>?): Int = memScoped { QueryFullProcessImageNameA(hProcess?.getPointer(this), dwFlags, lpExeName?.getPointer(this), lpdwSize?.getPointer(this)) }

fun QueryFullProcessImageNameW(hProcess: CPointer<*>?, dwFlags: UInt, lpExeName: CPointer<*>?, lpdwSize: CPointer<*>?): Int = proc(procs, 312, "KERNEL32.dll", "QueryFullProcessImageNameW").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(hProcess), dwFlags.toInt(), address(lpExeName), address(lpdwSize))

fun QueryFullProcessImageNameW(hProcess: CValuesRef<*>?, dwFlags: UInt, lpExeName: CValuesRef<*>?, lpdwSize: CValuesRef<*>?): Int = memScoped { QueryFullProcessImageNameW(hProcess?.getPointer(this), dwFlags, lpExeName?.getPointer(this), lpdwSize?.getPointer(this)) }

fun GetStartupInfoA(lpStartupInfo: CPointer<*>?): Unit = proc(procs, 313, "KERNEL32.dll", "GetStartupInfoA").toCPointer<CFunction<(Long) -> Unit>>()!!(address(lpStartupInfo))

fun GetStartupInfoA(lpStartupInfo: CValuesRef<*>?): Unit = memScoped { GetStartupInfoA(lpStartupInfo?.getPointer(this)) }

fun CreateProcessWithLogonW(lpUsername: CPointer<*>?, lpDomain: CPointer<*>?, lpPassword: CPointer<*>?, dwLogonFlags: UInt, lpApplicationName: CPointer<*>?, lpCommandLine: CPointer<*>?, dwCreationFlags: UInt, lpEnvironment: CPointer<*>?, lpCurrentDirectory: CPointer<*>?, lpStartupInfo: CPointer<*>?, lpProcessInformation: CPointer<*>?): Int = proc(procs, 314, "ADVAPI32.dll", "CreateProcessWithLogonW").toCPointer<CFunction<(Long, Long, Long, Int, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(lpUsername), address(lpDomain), address(lpPassword), dwLogonFlags.toInt(), address(lpApplicationName), address(lpCommandLine), dwCreationFlags.toInt(), address(lpEnvironment), address(lpCurrentDirectory), address(lpStartupInfo), address(lpProcessInformation))

fun CreateProcessWithLogonW(lpUsername: CValuesRef<*>?, lpDomain: CValuesRef<*>?, lpPassword: CValuesRef<*>?, dwLogonFlags: UInt, lpApplicationName: CValuesRef<*>?, lpCommandLine: CValuesRef<*>?, dwCreationFlags: UInt, lpEnvironment: CValuesRef<*>?, lpCurrentDirectory: CValuesRef<*>?, lpStartupInfo: CValuesRef<*>?, lpProcessInformation: CValuesRef<*>?): Int = memScoped { CreateProcessWithLogonW(lpUsername?.getPointer(this), lpDomain?.getPointer(this), lpPassword?.getPointer(this), dwLogonFlags, lpApplicationName?.getPointer(this), lpCommandLine?.getPointer(this), dwCreationFlags, lpEnvironment?.getPointer(this), lpCurrentDirectory?.getPointer(this), lpStartupInfo?.getPointer(this), lpProcessInformation?.getPointer(this)) }

fun CreateProcessWithTokenW(hToken: CPointer<*>?, dwLogonFlags: UInt, lpApplicationName: CPointer<*>?, lpCommandLine: CPointer<*>?, dwCreationFlags: UInt, lpEnvironment: CPointer<*>?, lpCurrentDirectory: CPointer<*>?, lpStartupInfo: CPointer<*>?, lpProcessInformation: CPointer<*>?): Int = proc(procs, 315, "ADVAPI32.dll", "CreateProcessWithTokenW").toCPointer<CFunction<(Long, Int, Long, Long, Int, Long, Long, Long, Long) -> Int>>()!!(address(hToken), dwLogonFlags.toInt(), address(lpApplicationName), address(lpCommandLine), dwCreationFlags.toInt(), address(lpEnvironment), address(lpCurrentDirectory), address(lpStartupInfo), address(lpProcessInformation))

fun CreateProcessWithTokenW(hToken: CValuesRef<*>?, dwLogonFlags: UInt, lpApplicationName: CValuesRef<*>?, lpCommandLine: CValuesRef<*>?, dwCreationFlags: UInt, lpEnvironment: CValuesRef<*>?, lpCurrentDirectory: CValuesRef<*>?, lpStartupInfo: CValuesRef<*>?, lpProcessInformation: CValuesRef<*>?): Int = memScoped { CreateProcessWithTokenW(hToken?.getPointer(this), dwLogonFlags, lpApplicationName?.getPointer(this), lpCommandLine?.getPointer(this), dwCreationFlags, lpEnvironment?.getPointer(this), lpCurrentDirectory?.getPointer(this), lpStartupInfo?.getPointer(this), lpProcessInformation?.getPointer(this)) }

fun RegisterWaitForSingleObject(phNewWaitObject: CPointer<*>?, hObject: CPointer<*>?, Callback: CPointer<*>?, Context: CPointer<*>?, dwMilliseconds: UInt, dwFlags: UInt): Int = proc(procs, 316, "KERNEL32.dll", "RegisterWaitForSingleObject").toCPointer<CFunction<(Long, Long, Long, Long, Int, Int) -> Int>>()!!(address(phNewWaitObject), address(hObject), address(Callback), address(Context), dwMilliseconds.toInt(), dwFlags.toInt())

fun RegisterWaitForSingleObject(phNewWaitObject: CValuesRef<*>?, hObject: CValuesRef<*>?, Callback: CValuesRef<*>?, Context: CValuesRef<*>?, dwMilliseconds: UInt, dwFlags: UInt): Int = memScoped { RegisterWaitForSingleObject(phNewWaitObject?.getPointer(this), hObject?.getPointer(this), Callback?.getPointer(this), Context?.getPointer(this), dwMilliseconds, dwFlags) }

fun UnregisterWait(WaitHandle: CPointer<*>?): Int = proc(procs, 317, "KERNEL32.dll", "UnregisterWait").toCPointer<CFunction<(Long) -> Int>>()!!(address(WaitHandle))

fun UnregisterWait(WaitHandle: CValuesRef<*>?): Int = memScoped { UnregisterWait(WaitHandle?.getPointer(this)) }

fun SetTimerQueueTimer(TimerQueue: CPointer<*>?, Callback: CPointer<*>?, Parameter: CPointer<*>?, DueTime: UInt, Period: UInt, PreferIo: Int): COpaquePointer? = proc(procs, 318, "KERNEL32.dll", "SetTimerQueueTimer").toCPointer<CFunction<(Long, Long, Long, Int, Int, Int) -> Long>>()!!(address(TimerQueue), address(Callback), address(Parameter), DueTime.toInt(), Period.toInt(), PreferIo).toCPointer<COpaque>()

fun SetTimerQueueTimer(TimerQueue: CValuesRef<*>?, Callback: CValuesRef<*>?, Parameter: CValuesRef<*>?, DueTime: UInt, Period: UInt, PreferIo: Int): COpaquePointer? = memScoped { SetTimerQueueTimer(TimerQueue?.getPointer(this), Callback?.getPointer(this), Parameter?.getPointer(this), DueTime, Period, PreferIo) }

fun CancelTimerQueueTimer(TimerQueue: CPointer<*>?, Timer: CPointer<*>?): Int = proc(procs, 319, "KERNEL32.dll", "CancelTimerQueueTimer").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(TimerQueue), address(Timer))

fun CancelTimerQueueTimer(TimerQueue: CValuesRef<*>?, Timer: CValuesRef<*>?): Int = memScoped { CancelTimerQueueTimer(TimerQueue?.getPointer(this), Timer?.getPointer(this)) }

fun CreatePrivateNamespaceA(lpPrivateNamespaceAttributes: CPointer<*>?, lpBoundaryDescriptor: CPointer<*>?, lpAliasPrefix: CPointer<*>?): COpaquePointer? = proc(procs, 320, "KERNEL32.dll", "CreatePrivateNamespaceA").toCPointer<CFunction<(Long, Long, Long) -> Long>>()!!(address(lpPrivateNamespaceAttributes), address(lpBoundaryDescriptor), address(lpAliasPrefix)).toCPointer<COpaque>()

fun CreatePrivateNamespaceA(lpPrivateNamespaceAttributes: CValuesRef<*>?, lpBoundaryDescriptor: CValuesRef<*>?, lpAliasPrefix: CValuesRef<*>?): COpaquePointer? = memScoped { CreatePrivateNamespaceA(lpPrivateNamespaceAttributes?.getPointer(this), lpBoundaryDescriptor?.getPointer(this), lpAliasPrefix?.getPointer(this)) }

fun OpenPrivateNamespaceA(lpBoundaryDescriptor: CPointer<*>?, lpAliasPrefix: CPointer<*>?): COpaquePointer? = proc(procs, 321, "KERNEL32.dll", "OpenPrivateNamespaceA").toCPointer<CFunction<(Long, Long) -> Long>>()!!(address(lpBoundaryDescriptor), address(lpAliasPrefix)).toCPointer<COpaque>()

fun OpenPrivateNamespaceA(lpBoundaryDescriptor: CValuesRef<*>?, lpAliasPrefix: CValuesRef<*>?): COpaquePointer? = memScoped { OpenPrivateNamespaceA(lpBoundaryDescriptor?.getPointer(this), lpAliasPrefix?.getPointer(this)) }

fun CreateBoundaryDescriptorA(Name: CPointer<*>?, Flags: UInt): COpaquePointer? = proc(procs, 322, "KERNEL32.dll", "CreateBoundaryDescriptorA").toCPointer<CFunction<(Long, Int) -> Long>>()!!(address(Name), Flags.toInt()).toCPointer<COpaque>()

fun CreateBoundaryDescriptorA(Name: CValuesRef<*>?, Flags: UInt): COpaquePointer? = memScoped { CreateBoundaryDescriptorA(Name?.getPointer(this), Flags) }

fun AddIntegrityLabelToBoundaryDescriptor(BoundaryDescriptor: CPointer<*>?, IntegrityLabel: CPointer<*>?): Int = proc(procs, 323, "KERNEL32.dll", "AddIntegrityLabelToBoundaryDescriptor").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(BoundaryDescriptor), address(IntegrityLabel))

fun AddIntegrityLabelToBoundaryDescriptor(BoundaryDescriptor: CValuesRef<*>?, IntegrityLabel: CValuesRef<*>?): Int = memScoped { AddIntegrityLabelToBoundaryDescriptor(BoundaryDescriptor?.getPointer(this), IntegrityLabel?.getPointer(this)) }

fun GetActiveProcessorGroupCount(): UShort = proc(procs, 324, "KERNEL32.dll", "GetActiveProcessorGroupCount").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun GetMaximumProcessorGroupCount(): UShort = proc(procs, 325, "KERNEL32.dll", "GetMaximumProcessorGroupCount").toCPointer<CFunction<() -> Int>>()!!().toUShort()

fun GetActiveProcessorCount(GroupNumber: UShort): UInt = proc(procs, 326, "KERNEL32.dll", "GetActiveProcessorCount").toCPointer<CFunction<(Int) -> Int>>()!!(GroupNumber.toInt()).toUInt()

fun GetMaximumProcessorCount(GroupNumber: UShort): UInt = proc(procs, 327, "KERNEL32.dll", "GetMaximumProcessorCount").toCPointer<CFunction<(Int) -> Int>>()!!(GroupNumber.toInt()).toUInt()

fun GetNumaProcessorNode(Processor: UByte, NodeNumber: CPointer<*>?): Int = proc(procs, 328, "KERNEL32.dll", "GetNumaProcessorNode").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Processor.toInt(), address(NodeNumber))

fun GetNumaProcessorNode(Processor: UByte, NodeNumber: CValuesRef<*>?): Int = memScoped { GetNumaProcessorNode(Processor, NodeNumber?.getPointer(this)) }

fun GetNumaNodeNumberFromHandle(hFile: CPointer<*>?, NodeNumber: CPointer<*>?): Int = proc(procs, 329, "KERNEL32.dll", "GetNumaNodeNumberFromHandle").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(hFile), address(NodeNumber))

fun GetNumaNodeNumberFromHandle(hFile: CValuesRef<*>?, NodeNumber: CValuesRef<*>?): Int = memScoped { GetNumaNodeNumberFromHandle(hFile?.getPointer(this), NodeNumber?.getPointer(this)) }

fun GetNumaProcessorNodeEx(Processor: CPointer<*>?, NodeNumber: CPointer<*>?): Int = proc(procs, 330, "KERNEL32.dll", "GetNumaProcessorNodeEx").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Processor), address(NodeNumber))

fun GetNumaProcessorNodeEx(Processor: CValuesRef<*>?, NodeNumber: CValuesRef<*>?): Int = memScoped { GetNumaProcessorNodeEx(Processor?.getPointer(this), NodeNumber?.getPointer(this)) }

fun GetNumaNodeProcessorMask(Node: UByte, ProcessorMask: CPointer<*>?): Int = proc(procs, 331, "KERNEL32.dll", "GetNumaNodeProcessorMask").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Node.toInt(), address(ProcessorMask))

fun GetNumaNodeProcessorMask(Node: UByte, ProcessorMask: CValuesRef<*>?): Int = memScoped { GetNumaNodeProcessorMask(Node, ProcessorMask?.getPointer(this)) }

fun GetNumaAvailableMemoryNode(Node: UByte, AvailableBytes: CPointer<*>?): Int = proc(procs, 332, "KERNEL32.dll", "GetNumaAvailableMemoryNode").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Node.toInt(), address(AvailableBytes))

fun GetNumaAvailableMemoryNode(Node: UByte, AvailableBytes: CValuesRef<*>?): Int = memScoped { GetNumaAvailableMemoryNode(Node, AvailableBytes?.getPointer(this)) }

fun GetNumaAvailableMemoryNodeEx(Node: UShort, AvailableBytes: CPointer<*>?): Int = proc(procs, 333, "KERNEL32.dll", "GetNumaAvailableMemoryNodeEx").toCPointer<CFunction<(Int, Long) -> Int>>()!!(Node.toInt(), address(AvailableBytes))

fun GetNumaAvailableMemoryNodeEx(Node: UShort, AvailableBytes: CValuesRef<*>?): Int = memScoped { GetNumaAvailableMemoryNodeEx(Node, AvailableBytes?.getPointer(this)) }

fun GetNumaProximityNode(ProximityId: UInt, NodeNumber: CPointer<*>?): Int = proc(procs, 334, "KERNEL32.dll", "GetNumaProximityNode").toCPointer<CFunction<(Int, Long) -> Int>>()!!(ProximityId.toInt(), address(NodeNumber))

fun GetNumaProximityNode(ProximityId: UInt, NodeNumber: CValuesRef<*>?): Int = memScoped { GetNumaProximityNode(ProximityId, NodeNumber?.getPointer(this)) }

class CONDITION_VARIABLE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Ptr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

typealias CREATE_EVENT = UInt

const val CREATE_EVENT_INITIAL_SET: UInt = 0x2u

const val CREATE_EVENT_MANUAL_RESET: UInt = 0x1u

typealias CREATE_PROCESS_LOGON_FLAGS = UInt

const val LOGON_WITH_PROFILE: UInt = 0x1u

const val LOGON_NETCREDENTIALS_ONLY: UInt = 0x2u

class CRITICAL_SECTION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(40, 8)

    var DebugInfo: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var LockCount: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var RecursionCount: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var OwningThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var LockSemaphore: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var SpinCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
}

class CRITICAL_SECTION_DEBUG(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var Type: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var CreatorBackTraceIndex: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var CriticalSection: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    val ProcessLocksList: windows.win32.system.kernel.LIST_ENTRY get() = memberAt(16L)
    var EntryCount: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var ContentionCount: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var CreatorBackTraceIndexHigh: UShort
        get() = memberAt<UShortVar>(44L).value
        set(value) {
            memberAt<UShortVar>(44L).value = value
        }
    var Identifier: UShort
        get() = memberAt<UShortVar>(46L).value
        set(value) {
            memberAt<UShortVar>(46L).value = value
        }
}

typealias GET_GUI_RESOURCES_FLAGS = UInt

const val GR_GLOBAL: UInt = 0xfffffffeu

const val GR_GDIOBJECTS: UInt = 0x0u

const val GR_GDIOBJECTS_PEAK: UInt = 0x2u

const val GR_USEROBJECTS: UInt = 0x1u

const val GR_USEROBJECTS_PEAK: UInt = 0x4u

class INIT_ONCE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Ptr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class IO_COUNTERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ReadOperationCount: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var WriteOperationCount: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var OtherOperationCount: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var ReadTransferCount: ULong
        get() = memberAt<ULongVar>(24L).value
        set(value) {
            memberAt<ULongVar>(24L).value = value
        }
    var WriteTransferCount: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var OtherTransferCount: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

private fun abiIRtwqAsyncCallback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIRtwqAsyncCallback_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IRtwqAsyncCallback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetParameters(pdwFlags: CPointer<*>?, pdwQueue: CPointer<*>?): Int = checkHresult(abiIRtwqAsyncCallback_3(ptr, pdwFlags, pdwQueue))
    fun GetParameters(pdwFlags: CValuesRef<*>?, pdwQueue: CValuesRef<*>?): Int = memScoped { GetParameters(pdwFlags?.getPointer(this), pdwQueue?.getPointer(this)) }
    fun Invoke(pAsyncResult: CPointer<*>?): Int = checkHresult(abiIRtwqAsyncCallback_4(ptr, pAsyncResult))
    fun Invoke(pAsyncResult: CValuesRef<*>?): Int = memScoped { Invoke(pAsyncResult?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa27003cfu, 0x2354u, 0x4f2au, 0x8d6aab7cff15437euL)
    }
}

interface IRtwqAsyncCallbackImpl {
    fun GetParameters(pdwFlags: COpaquePointer?, pdwQueue: COpaquePointer?): Int
    fun Invoke(pAsyncResult: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa27003cfu, 0x2354u, 0x4f2au, 0x8d6aab7cff15437euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa27003cfu, 0x2354u, 0x4f2au, 0x8d6aab7cff15437euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IRtwqAsyncCallbackImpl).GetParameters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRtwqAsyncCallbackImpl).Invoke(a0) } },
            ))
        }
    }
}

private fun abiIRtwqAsyncResult_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRtwqAsyncResult_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRtwqAsyncResult_5(self: COpaquePointer?, a0: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIRtwqAsyncResult_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIRtwqAsyncResult_7(self: COpaquePointer?): COpaquePointer? = method(self, 7).toCPointer<CFunction<(Long) -> Long>>()!!(address(self)).toCPointer<COpaque>()

open class IRtwqAsyncResult(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetState(ppunkState: CPointer<*>?): Int = checkHresult(abiIRtwqAsyncResult_3(ptr, ppunkState))
    fun GetState(ppunkState: CValuesRef<*>?): Int = memScoped { GetState(ppunkState?.getPointer(this)) }
    fun GetStatus(): Int = checkHresult(abiIRtwqAsyncResult_4(ptr))
    fun SetStatus(hrStatus: Int): Int = checkHresult(abiIRtwqAsyncResult_5(ptr, hrStatus))
    fun GetObject(ppObject: CPointer<*>?): Int = checkHresult(abiIRtwqAsyncResult_6(ptr, ppObject))
    fun GetObject(ppObject: CValuesRef<*>?): Int = memScoped { GetObject(ppObject?.getPointer(this)) }
    fun GetStateNoAddRef(): COpaquePointer? = abiIRtwqAsyncResult_7(ptr)

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac6b7889u, 0x740u, 0x4d51u, 0x8619905994a55cc6uL)
    }
}

interface IRtwqAsyncResultImpl {
    fun GetState(ppunkState: COpaquePointer?): Int
    fun GetStatus(): Int
    fun SetStatus(hrStatus: Int): Int
    fun GetObject(ppObject: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xac6b7889u, 0x740u, 0x4d51u, 0x8619905994a55cc6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xac6b7889u, 0x740u, 0x4d51u, 0x8619905994a55cc6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRtwqAsyncResultImpl).GetState(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRtwqAsyncResultImpl).GetStatus() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IRtwqAsyncResultImpl).SetStatus(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IRtwqAsyncResultImpl).GetObject(a0) } },
                null,
            ))
        }
    }
}

private fun abiIRtwqPlatformEvents_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRtwqPlatformEvents_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIRtwqPlatformEvents_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IRtwqPlatformEvents(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun InitializationComplete(): Int = checkHresult(abiIRtwqPlatformEvents_3(ptr))
    fun ShutdownStart(): Int = checkHresult(abiIRtwqPlatformEvents_4(ptr))
    fun ShutdownComplete(): Int = checkHresult(abiIRtwqPlatformEvents_5(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63d9255au, 0x7ff1u, 0x4b61u, 0x8fafed6460dacf2buL)
    }
}

interface IRtwqPlatformEventsImpl {
    fun InitializationComplete(): Int
    fun ShutdownStart(): Int
    fun ShutdownComplete(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x63d9255au, 0x7ff1u, 0x4b61u, 0x8fafed6460dacf2buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x63d9255au, 0x7ff1u, 0x4b61u, 0x8fafed6460dacf2buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRtwqPlatformEventsImpl).InitializationComplete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRtwqPlatformEventsImpl).ShutdownStart() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IRtwqPlatformEventsImpl).ShutdownComplete() } },
            ))
        }
    }
}

typealias LPPROC_THREAD_ATTRIBUTE_LIST = COpaquePointer?

typealias MACHINE_ATTRIBUTES = Int

const val UserEnabled: Int = 1

const val KernelEnabled: Int = 2

const val Wow64Container: Int = 4

typealias MEMORY_PRIORITY = UInt

const val MEMORY_PRIORITY_VERY_LOW: UInt = 0x1u

const val MEMORY_PRIORITY_LOW: UInt = 0x2u

const val MEMORY_PRIORITY_MEDIUM: UInt = 0x3u

const val MEMORY_PRIORITY_BELOW_NORMAL: UInt = 0x4u

const val MEMORY_PRIORITY_NORMAL: UInt = 0x5u

class MEMORY_PRIORITY_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var MemoryPriority: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class OVERRIDE_PREFETCH_PARAMETER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var Value: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

class PEB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(712, 8)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
    var BeingDebugged: UByte
        get() = memberAt<UByteVar>(2L).value
        set(value) {
            memberAt<UByteVar>(2L).value = value
        }
    val Reserved2: CPointer<UByteVar> get() = arrayMemberAt(3L)
    val Reserved3: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
    var Ldr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var ProcessParameters: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    val Reserved4: CPointer<COpaquePointerVar> get() = arrayMemberAt(40L)
    var AtlThunkSListPtr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(64L).value
        set(value) {
            memberAt<COpaquePointerVar>(64L).value = value
        }
    var Reserved5: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var Reserved6: UInt
        get() = memberAt<UIntVar>(80L).value
        set(value) {
            memberAt<UIntVar>(80L).value = value
        }
    var Reserved7: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var Reserved8: UInt
        get() = memberAt<UIntVar>(96L).value
        set(value) {
            memberAt<UIntVar>(96L).value = value
        }
    var AtlThunkSListPtr32: UInt
        get() = memberAt<UIntVar>(100L).value
        set(value) {
            memberAt<UIntVar>(100L).value = value
        }
    val Reserved9: CPointer<COpaquePointerVar> get() = arrayMemberAt(104L)
    val Reserved10: CPointer<UByteVar> get() = arrayMemberAt(464L)
    var PostProcessInitRoutine: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(560L).value
        set(value) {
            memberAt<COpaquePointerVar>(560L).value = value
        }
    val Reserved11: CPointer<UByteVar> get() = arrayMemberAt(568L)
    val Reserved12: CPointer<COpaquePointerVar> get() = arrayMemberAt(696L)
    var SessionId: UInt
        get() = memberAt<UIntVar>(704L).value
        set(value) {
            memberAt<UIntVar>(704L).value = value
        }
}

class PEB_LDR_DATA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Reserved2: CPointer<COpaquePointerVar> get() = arrayMemberAt(8L)
    val InMemoryOrderModuleList: windows.win32.system.kernel.LIST_ENTRY get() = memberAt(32L)
}

typealias POWER_REQUEST_CONTEXT_FLAGS = UInt

const val POWER_REQUEST_CONTEXT_DETAILED_STRING: UInt = 0x2u

const val POWER_REQUEST_CONTEXT_SIMPLE_STRING: UInt = 0x1u

typealias PROCESSOR_FEATURE_ID = UInt

const val PF_FLOATING_POINT_PRECISION_ERRATA: UInt = 0x0u

const val PF_FLOATING_POINT_EMULATED: UInt = 0x1u

const val PF_COMPARE_EXCHANGE_DOUBLE: UInt = 0x2u

const val PF_MMX_INSTRUCTIONS_AVAILABLE: UInt = 0x3u

const val PF_PPC_MOVEMEM_64BIT_OK: UInt = 0x4u

const val PF_ALPHA_BYTE_INSTRUCTIONS: UInt = 0x5u

const val PF_XMMI_INSTRUCTIONS_AVAILABLE: UInt = 0x6u

const val PF_3DNOW_INSTRUCTIONS_AVAILABLE: UInt = 0x7u

const val PF_RDTSC_INSTRUCTION_AVAILABLE: UInt = 0x8u

const val PF_PAE_ENABLED: UInt = 0x9u

const val PF_XMMI64_INSTRUCTIONS_AVAILABLE: UInt = 0xau

const val PF_SSE_DAZ_MODE_AVAILABLE: UInt = 0xbu

const val PF_NX_ENABLED: UInt = 0xcu

const val PF_SSE3_INSTRUCTIONS_AVAILABLE: UInt = 0xdu

const val PF_COMPARE_EXCHANGE128: UInt = 0xeu

const val PF_COMPARE64_EXCHANGE128: UInt = 0xfu

const val PF_CHANNELS_ENABLED: UInt = 0x10u

const val PF_XSAVE_ENABLED: UInt = 0x11u

const val PF_ARM_VFP_32_REGISTERS_AVAILABLE: UInt = 0x12u

const val PF_ARM_NEON_INSTRUCTIONS_AVAILABLE: UInt = 0x13u

const val PF_SECOND_LEVEL_ADDRESS_TRANSLATION: UInt = 0x14u

const val PF_VIRT_FIRMWARE_ENABLED: UInt = 0x15u

const val PF_RDWRFSGSBASE_AVAILABLE: UInt = 0x16u

const val PF_FASTFAIL_AVAILABLE: UInt = 0x17u

const val PF_ARM_DIVIDE_INSTRUCTION_AVAILABLE: UInt = 0x18u

const val PF_ARM_64BIT_LOADSTORE_ATOMIC: UInt = 0x19u

const val PF_ARM_EXTERNAL_CACHE_AVAILABLE: UInt = 0x1au

const val PF_ARM_FMAC_INSTRUCTIONS_AVAILABLE: UInt = 0x1bu

const val PF_RDRAND_INSTRUCTION_AVAILABLE: UInt = 0x1cu

const val PF_ARM_V8_INSTRUCTIONS_AVAILABLE: UInt = 0x1du

const val PF_ARM_V8_CRYPTO_INSTRUCTIONS_AVAILABLE: UInt = 0x1eu

const val PF_ARM_V8_CRC32_INSTRUCTIONS_AVAILABLE: UInt = 0x1fu

const val PF_RDTSCP_INSTRUCTION_AVAILABLE: UInt = 0x20u

const val PF_RDPID_INSTRUCTION_AVAILABLE: UInt = 0x21u

const val PF_ARM_V81_ATOMIC_INSTRUCTIONS_AVAILABLE: UInt = 0x22u

const val PF_MONITORX_INSTRUCTION_AVAILABLE: UInt = 0x23u

const val PF_SSSE3_INSTRUCTIONS_AVAILABLE: UInt = 0x24u

const val PF_SSE4_1_INSTRUCTIONS_AVAILABLE: UInt = 0x25u

const val PF_SSE4_2_INSTRUCTIONS_AVAILABLE: UInt = 0x26u

const val PF_AVX_INSTRUCTIONS_AVAILABLE: UInt = 0x27u

const val PF_AVX2_INSTRUCTIONS_AVAILABLE: UInt = 0x28u

const val PF_AVX512F_INSTRUCTIONS_AVAILABLE: UInt = 0x29u

const val PF_ERMS_AVAILABLE: UInt = 0x2au

const val PF_ARM_V82_DP_INSTRUCTIONS_AVAILABLE: UInt = 0x2bu

const val PF_ARM_V83_JSCVT_INSTRUCTIONS_AVAILABLE: UInt = 0x2cu

const val PF_ARM_V83_LRCPC_INSTRUCTIONS_AVAILABLE: UInt = 0x2du

const val PF_ARM_SVE_INSTRUCTIONS_AVAILABLE: UInt = 0x2eu

const val PF_ARM_SVE2_INSTRUCTIONS_AVAILABLE: UInt = 0x2fu

const val PF_ARM_SVE2_1_INSTRUCTIONS_AVAILABLE: UInt = 0x30u

const val PF_ARM_SVE_AES_INSTRUCTIONS_AVAILABLE: UInt = 0x31u

const val PF_ARM_SVE_PMULL128_INSTRUCTIONS_AVAILABLE: UInt = 0x32u

const val PF_ARM_SVE_BITPERM_INSTRUCTIONS_AVAILABLE: UInt = 0x33u

const val PF_ARM_SVE_BF16_INSTRUCTIONS_AVAILABLE: UInt = 0x34u

const val PF_ARM_SVE_EBF16_INSTRUCTIONS_AVAILABLE: UInt = 0x35u

const val PF_ARM_SVE_B16B16_INSTRUCTIONS_AVAILABLE: UInt = 0x36u

const val PF_ARM_SVE_SHA3_INSTRUCTIONS_AVAILABLE: UInt = 0x37u

const val PF_ARM_SVE_SM4_INSTRUCTIONS_AVAILABLE: UInt = 0x38u

const val PF_ARM_SVE_I8MM_INSTRUCTIONS_AVAILABLE: UInt = 0x39u

const val PF_ARM_SVE_F32MM_INSTRUCTIONS_AVAILABLE: UInt = 0x3au

const val PF_ARM_SVE_F64MM_INSTRUCTIONS_AVAILABLE: UInt = 0x3bu

const val PF_BMI2_INSTRUCTIONS_AVAILABLE: UInt = 0x3cu

const val PF_MOVDIR64B_INSTRUCTION_AVAILABLE: UInt = 0x3du

const val PF_ARM_LSE2_AVAILABLE: UInt = 0x3eu

const val PF_RESERVED_FEATURE: UInt = 0x3fu

const val PF_ARM_SHA3_INSTRUCTIONS_AVAILABLE: UInt = 0x40u

const val PF_ARM_SHA512_INSTRUCTIONS_AVAILABLE: UInt = 0x41u

const val PF_ARM_V82_I8MM_INSTRUCTIONS_AVAILABLE: UInt = 0x42u

const val PF_ARM_V82_FP16_INSTRUCTIONS_AVAILABLE: UInt = 0x43u

const val PF_ARM_V86_BF16_INSTRUCTIONS_AVAILABLE: UInt = 0x44u

const val PF_ARM_V86_EBF16_INSTRUCTIONS_AVAILABLE: UInt = 0x45u

const val PF_ARM_SME_INSTRUCTIONS_AVAILABLE: UInt = 0x46u

const val PF_ARM_SME2_INSTRUCTIONS_AVAILABLE: UInt = 0x47u

const val PF_ARM_SME2_1_INSTRUCTIONS_AVAILABLE: UInt = 0x48u

const val PF_ARM_SME2_2_INSTRUCTIONS_AVAILABLE: UInt = 0x49u

const val PF_ARM_SME_AES_INSTRUCTIONS_AVAILABLE: UInt = 0x4au

const val PF_ARM_SME_SBITPERM_INSTRUCTIONS_AVAILABLE: UInt = 0x4bu

const val PF_ARM_SME_SF8MM4_INSTRUCTIONS_AVAILABLE: UInt = 0x4cu

const val PF_ARM_SME_SF8MM8_INSTRUCTIONS_AVAILABLE: UInt = 0x4du

const val PF_ARM_SME_SF8DP2_INSTRUCTIONS_AVAILABLE: UInt = 0x4eu

const val PF_ARM_SME_SF8DP4_INSTRUCTIONS_AVAILABLE: UInt = 0x4fu

const val PF_ARM_SME_SF8FMA_INSTRUCTIONS_AVAILABLE: UInt = 0x50u

const val PF_ARM_SME_F8F32_INSTRUCTIONS_AVAILABLE: UInt = 0x51u

const val PF_ARM_SME_F8F16_INSTRUCTIONS_AVAILABLE: UInt = 0x52u

const val PF_ARM_SME_F16F16_INSTRUCTIONS_AVAILABLE: UInt = 0x53u

const val PF_ARM_SME_B16B16_INSTRUCTIONS_AVAILABLE: UInt = 0x54u

const val PF_ARM_SME_F64F64_INSTRUCTIONS_AVAILABLE: UInt = 0x55u

const val PF_ARM_SME_I16I64_INSTRUCTIONS_AVAILABLE: UInt = 0x56u

const val PF_ARM_SME_LUTv2_INSTRUCTIONS_AVAILABLE: UInt = 0x57u

const val PF_ARM_SME_FA64_INSTRUCTIONS_AVAILABLE: UInt = 0x58u

const val PF_UMONITOR_INSTRUCTION_AVAILABLE: UInt = 0x59u

typealias PROCESS_ACCESS_RIGHTS = UInt

const val PROCESS_TERMINATE: UInt = 0x1u

const val PROCESS_CREATE_THREAD: UInt = 0x2u

const val PROCESS_SET_SESSIONID: UInt = 0x4u

const val PROCESS_VM_OPERATION: UInt = 0x8u

const val PROCESS_VM_READ: UInt = 0x10u

const val PROCESS_VM_WRITE: UInt = 0x20u

const val PROCESS_DUP_HANDLE: UInt = 0x40u

const val PROCESS_CREATE_PROCESS: UInt = 0x80u

const val PROCESS_SET_QUOTA: UInt = 0x100u

const val PROCESS_SET_INFORMATION: UInt = 0x200u

const val PROCESS_QUERY_INFORMATION: UInt = 0x400u

const val PROCESS_SUSPEND_RESUME: UInt = 0x800u

const val PROCESS_QUERY_LIMITED_INFORMATION: UInt = 0x1000u

const val PROCESS_SET_LIMITED_INFORMATION: UInt = 0x2000u

const val PROCESS_ALL_ACCESS: UInt = 0x1fffffu

const val PROCESS_DELETE: UInt = 0x10000u

const val PROCESS_READ_CONTROL: UInt = 0x20000u

const val PROCESS_WRITE_DAC: UInt = 0x40000u

const val PROCESS_WRITE_OWNER: UInt = 0x80000u

const val PROCESS_SYNCHRONIZE: UInt = 0x100000u

const val PROCESS_STANDARD_RIGHTS_REQUIRED: UInt = 0xf0000u

typealias PROCESS_AFFINITY_AUTO_UPDATE_FLAGS = UInt

const val PROCESS_AFFINITY_DISABLE_AUTO_UPDATE: UInt = 0x0u

const val PROCESS_AFFINITY_ENABLE_AUTO_UPDATE: UInt = 0x1u

class PROCESS_BASIC_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var ExitStatus: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var PebBaseAddress: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var AffinityMask: ULong
        get() = memberAt<ULongVar>(16L).value
        set(value) {
            memberAt<ULongVar>(16L).value = value
        }
    var BasePriority: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var UniqueProcessId: ULong
        get() = memberAt<ULongVar>(32L).value
        set(value) {
            memberAt<ULongVar>(32L).value = value
        }
    var InheritedFromUniqueProcessId: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
}

typealias PROCESS_CREATION_FLAGS = UInt

const val DEBUG_PROCESS: UInt = 0x1u

const val DEBUG_ONLY_THIS_PROCESS: UInt = 0x2u

const val CREATE_SUSPENDED: UInt = 0x4u

const val DETACHED_PROCESS: UInt = 0x8u

const val CREATE_NEW_CONSOLE: UInt = 0x10u

const val NORMAL_PRIORITY_CLASS: UInt = 0x20u

const val IDLE_PRIORITY_CLASS: UInt = 0x40u

const val HIGH_PRIORITY_CLASS: UInt = 0x80u

const val REALTIME_PRIORITY_CLASS: UInt = 0x100u

const val CREATE_NEW_PROCESS_GROUP: UInt = 0x200u

const val CREATE_UNICODE_ENVIRONMENT: UInt = 0x400u

const val CREATE_SEPARATE_WOW_VDM: UInt = 0x800u

const val CREATE_SHARED_WOW_VDM: UInt = 0x1000u

const val CREATE_FORCEDOS: UInt = 0x2000u

const val BELOW_NORMAL_PRIORITY_CLASS: UInt = 0x4000u

const val ABOVE_NORMAL_PRIORITY_CLASS: UInt = 0x8000u

const val INHERIT_PARENT_AFFINITY: UInt = 0x10000u

const val INHERIT_CALLER_PRIORITY: UInt = 0x20000u

const val CREATE_PROTECTED_PROCESS: UInt = 0x40000u

const val EXTENDED_STARTUPINFO_PRESENT: UInt = 0x80000u

const val PROCESS_MODE_BACKGROUND_BEGIN: UInt = 0x100000u

const val PROCESS_MODE_BACKGROUND_END: UInt = 0x200000u

const val CREATE_SECURE_PROCESS: UInt = 0x400000u

const val CREATE_BREAKAWAY_FROM_JOB: UInt = 0x1000000u

const val CREATE_PRESERVE_CODE_AUTHZ_LEVEL: UInt = 0x2000000u

const val CREATE_DEFAULT_ERROR_MODE: UInt = 0x4000000u

const val CREATE_NO_WINDOW: UInt = 0x8000000u

const val PROFILE_USER: UInt = 0x10000000u

const val PROFILE_KERNEL: UInt = 0x20000000u

const val PROFILE_SERVER: UInt = 0x40000000u

const val CREATE_IGNORE_SYSTEM_DEFAULT: UInt = 0x80000000u

typealias PROCESS_DEP_FLAGS = UInt

const val PROCESS_DEP_ENABLE: UInt = 0x1u

const val PROCESS_DEP_DISABLE_ATL_THUNK_EMULATION: UInt = 0x2u

const val PROCESS_DEP_NONE: UInt = 0x0u

class PROCESS_DYNAMIC_EH_CONTINUATION_TARGET(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var TargetAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Flags: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class PROCESS_DYNAMIC_EH_CONTINUATION_TARGETS_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumberOfTargets: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Targets: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PROCESS_DYNAMIC_ENFORCED_ADDRESS_RANGE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var BaseAddress: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var Size: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
}

class PROCESS_DYNAMIC_ENFORCED_ADDRESS_RANGES_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var NumberOfRanges: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var Ranges: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

class PROCESS_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(24, 8)

    var hProcess: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var hThread: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var dwProcessId: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var dwThreadId: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
}

typealias PROCESS_INFORMATION_CLASS = Int

const val ProcessMemoryPriority: Int = 0

const val ProcessMemoryExhaustionInfo: Int = 1

const val ProcessAppMemoryInfo: Int = 2

const val ProcessInPrivateInfo: Int = 3

const val ProcessPowerThrottling: Int = 4

const val ProcessReservedValue1: Int = 5

const val ProcessTelemetryCoverageInfo: Int = 6

const val ProcessProtectionLevelInfo: Int = 7

const val ProcessLeapSecondInfo: Int = 8

const val ProcessMachineTypeInfo: Int = 9

const val ProcessOverrideSubsequentPrefetchParameter: Int = 10

const val ProcessMaxOverridePrefetchParameter: Int = 11

const val ProcessInformationClassMax: Int = 12

class PROCESS_LEAP_SECOND_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var Flags: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
}

class PROCESS_MACHINE_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    var ProcessMachine: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Res0: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var MachineAttributes: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
}

class PROCESS_MEMORY_EXHAUSTION_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var Version: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var Reserved: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
    var Type: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var Value: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

typealias PROCESS_MEMORY_EXHAUSTION_TYPE = Int

const val PMETypeFailFastOnCommitFailure: Int = 0

const val PMETypeMax: Int = 1

typealias PROCESS_MITIGATION_POLICY = Int

const val ProcessDEPPolicy: Int = 0

const val ProcessASLRPolicy: Int = 1

const val ProcessDynamicCodePolicy: Int = 2

const val ProcessStrictHandleCheckPolicy: Int = 3

const val ProcessSystemCallDisablePolicy: Int = 4

const val ProcessMitigationOptionsMask: Int = 5

const val ProcessExtensionPointDisablePolicy: Int = 6

const val ProcessControlFlowGuardPolicy: Int = 7

const val ProcessSignaturePolicy: Int = 8

const val ProcessFontDisablePolicy: Int = 9

const val ProcessImageLoadPolicy: Int = 10

const val ProcessSystemCallFilterPolicy: Int = 11

const val ProcessPayloadRestrictionPolicy: Int = 12

const val ProcessChildProcessPolicy: Int = 13

const val ProcessSideChannelIsolationPolicy: Int = 14

const val ProcessUserShadowStackPolicy: Int = 15

const val ProcessRedirectionTrustPolicy: Int = 16

const val ProcessUserPointerAuthPolicy: Int = 17

const val ProcessSEHOPPolicy: Int = 18

const val ProcessActivationContextTrustPolicy: Int = 19

const val MaxProcessMitigationPolicy: Int = 20

typealias PROCESS_NAME_FORMAT = UInt

const val PROCESS_NAME_WIN32: UInt = 0x0u

const val PROCESS_NAME_NATIVE: UInt = 0x1u

class PROCESS_POWER_THROTTLING_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ControlMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StateMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias PROCESS_PROTECTION_LEVEL = UInt

const val PROTECTION_LEVEL_WINTCB_LIGHT: UInt = 0x0u

const val PROTECTION_LEVEL_WINDOWS: UInt = 0x1u

const val PROTECTION_LEVEL_WINDOWS_LIGHT: UInt = 0x2u

const val PROTECTION_LEVEL_ANTIMALWARE_LIGHT: UInt = 0x3u

const val PROTECTION_LEVEL_LSA_LIGHT: UInt = 0x4u

const val PROTECTION_LEVEL_WINTCB: UInt = 0x5u

const val PROTECTION_LEVEL_CODEGEN_LIGHT: UInt = 0x6u

const val PROTECTION_LEVEL_AUTHENTICODE: UInt = 0x7u

const val PROTECTION_LEVEL_PPL_APP: UInt = 0x8u

const val PROTECTION_LEVEL_NONE: UInt = 0xfffffffeu

class PROCESS_PROTECTION_LEVEL_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 4)

    var ProtectionLevel: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
}

typealias PROC_THREAD_ATTRIBUTE_NUM = UInt

const val ProcThreadAttributeParentProcess: UInt = 0x0u

const val ProcThreadAttributeHandleList: UInt = 0x2u

const val ProcThreadAttributeGroupAffinity: UInt = 0x3u

const val ProcThreadAttributePreferredNode: UInt = 0x4u

const val ProcThreadAttributeIdealProcessor: UInt = 0x5u

const val ProcThreadAttributeUmsThread: UInt = 0x6u

const val ProcThreadAttributeMitigationPolicy: UInt = 0x7u

const val ProcThreadAttributeSecurityCapabilities: UInt = 0x9u

const val ProcThreadAttributeProtectionLevel: UInt = 0xbu

const val ProcThreadAttributeJobList: UInt = 0xdu

const val ProcThreadAttributeChildProcessPolicy: UInt = 0xeu

const val ProcThreadAttributeAllApplicationPackagesPolicy: UInt = 0xfu

const val ProcThreadAttributeWin32kFilter: UInt = 0x10u

const val ProcThreadAttributeSafeOpenPromptOriginClaim: UInt = 0x11u

const val ProcThreadAttributeDesktopAppPolicy: UInt = 0x12u

const val ProcThreadAttributePseudoConsole: UInt = 0x16u

const val ProcThreadAttributeMitigationAuditPolicy: UInt = 0x18u

const val ProcThreadAttributeMachineType: UInt = 0x19u

const val ProcThreadAttributeComponentFilter: UInt = 0x1au

const val ProcThreadAttributeEnableOptionalXStateFeatures: UInt = 0x1bu

const val ProcThreadAttributeTrustedApp: UInt = 0x1du

const val ProcThreadAttributeSveVectorLength: UInt = 0x1eu

const val ProcThreadAttributeSmeVectorLength: UInt = 0x1fu

const val ProcThreadAttributeContainmentConfiguration: UInt = 0x21u

typealias PTP_CALLBACK_INSTANCE = Long

typealias PTP_CLEANUP_GROUP = Long

typealias PTP_IO = Long

typealias PTP_POOL = Long

typealias PTP_TIMER = Long

typealias PTP_WAIT = Long

typealias PTP_WORK = Long

typealias QUEUE_USER_APC_FLAGS = Int

const val QUEUE_USER_APC_FLAGS_NONE: Int = 0

const val QUEUE_USER_APC_FLAGS_SPECIAL_USER_APC: Int = 1

const val QUEUE_USER_APC_CALLBACK_DATA_CONTEXT: Int = 65536

class REASON_CONTEXT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    class _Reason_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(24, 8)

        class _Detailed_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(24, 8)

            var LocalizedReasonModule: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(0L).value
                set(value) {
                    memberAt<COpaquePointerVar>(0L).value = value
                }
            var LocalizedReasonId: UInt
                get() = memberAt<UIntVar>(8L).value
                set(value) {
                    memberAt<UIntVar>(8L).value = value
                }
            var ReasonStringCount: UInt
                get() = memberAt<UIntVar>(12L).value
                set(value) {
                    memberAt<UIntVar>(12L).value = value
                }
            var ReasonStrings: COpaquePointer?
                get() = memberAt<COpaquePointerVar>(16L).value
                set(value) {
                    memberAt<COpaquePointerVar>(16L).value = value
                }
        }

        val Detailed: _Detailed_e__Struct get() = memberAt(0L)
        var SimpleReasonString: COpaquePointer?
            get() = memberAt<COpaquePointerVar>(0L).value
            set(value) {
                memberAt<COpaquePointerVar>(0L).value = value
            }
    }

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Flags: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Reason: _Reason_e__Union get() = memberAt(8L)
}

class RTL_USER_PROCESS_PARAMETERS(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(128, 8)

    val Reserved1: CPointer<UByteVar> get() = arrayMemberAt(0L)
    val Reserved2: CPointer<COpaquePointerVar> get() = arrayMemberAt(16L)
    val ImagePathName: windows.win32.foundation.UNICODE_STRING get() = memberAt(96L)
    val CommandLine: windows.win32.foundation.UNICODE_STRING get() = memberAt(112L)
}

open class RTWQASYNCRESULT(ptr: COpaquePointer) : IRtwqAsyncResult(ptr) {
}

typealias RTWQ_WORKQUEUE_TYPE = Int

const val RTWQ_STANDARD_WORKQUEUE: Int = 0

const val RTWQ_WINDOW_WORKQUEUE: Int = 1

const val RTWQ_MULTITHREADED_WORKQUEUE: Int = 2

class SRWLOCK(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 8)

    var Ptr: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
}

class STARTUPINFOA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpDesktop: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwX: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwY: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwXSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwYSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwXCountChars: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwYCountChars: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwFillAttribute: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var wShowWindow: UShort
        get() = memberAt<UShortVar>(64L).value
        set(value) {
            memberAt<UShortVar>(64L).value = value
        }
    var cbReserved2: UShort
        get() = memberAt<UShortVar>(66L).value
        set(value) {
            memberAt<UShortVar>(66L).value = value
        }
    var lpReserved2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var hStdInput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var hStdOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var hStdError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

class STARTUPINFOEXA(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val StartupInfo: STARTUPINFOA get() = memberAt(0L)
    var lpAttributeList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class STARTUPINFOEXW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(112, 8)

    val StartupInfo: STARTUPINFOW get() = memberAt(0L)
    var lpAttributeList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(104L).value
        set(value) {
            memberAt<COpaquePointerVar>(104L).value = value
        }
}

class STARTUPINFOW(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(104, 8)

    var cb: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpReserved: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var lpDesktop: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var lpTitle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var dwX: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var dwY: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var dwXSize: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var dwYSize: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
    var dwXCountChars: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var dwYCountChars: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var dwFillAttribute: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var dwFlags: UInt
        get() = memberAt<UIntVar>(60L).value
        set(value) {
            memberAt<UIntVar>(60L).value = value
        }
    var wShowWindow: UShort
        get() = memberAt<UShortVar>(64L).value
        set(value) {
            memberAt<UShortVar>(64L).value = value
        }
    var cbReserved2: UShort
        get() = memberAt<UShortVar>(66L).value
        set(value) {
            memberAt<UShortVar>(66L).value = value
        }
    var lpReserved2: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(72L).value
        set(value) {
            memberAt<COpaquePointerVar>(72L).value = value
        }
    var hStdInput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(80L).value
        set(value) {
            memberAt<COpaquePointerVar>(80L).value = value
        }
    var hStdOutput: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(88L).value
        set(value) {
            memberAt<COpaquePointerVar>(88L).value = value
        }
    var hStdError: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
}

typealias STARTUPINFOW_FLAGS = UInt

const val STARTF_FORCEONFEEDBACK: UInt = 0x40u

const val STARTF_FORCEOFFFEEDBACK: UInt = 0x80u

const val STARTF_PREVENTPINNING: UInt = 0x2000u

const val STARTF_RUNFULLSCREEN: UInt = 0x20u

const val STARTF_TITLEISAPPID: UInt = 0x1000u

const val STARTF_TITLEISLINKNAME: UInt = 0x800u

const val STARTF_UNTRUSTEDSOURCE: UInt = 0x8000u

const val STARTF_USECOUNTCHARS: UInt = 0x8u

const val STARTF_USEFILLATTRIBUTE: UInt = 0x10u

const val STARTF_USEHOTKEY: UInt = 0x200u

const val STARTF_USEPOSITION: UInt = 0x4u

const val STARTF_USESHOWWINDOW: UInt = 0x1u

const val STARTF_USESIZE: UInt = 0x2u

const val STARTF_USESTDHANDLES: UInt = 0x100u

typealias SYNCHRONIZATION_ACCESS_RIGHTS = UInt

const val EVENT_ALL_ACCESS: UInt = 0x1f0003u

const val EVENT_MODIFY_STATE: UInt = 0x2u

const val MUTEX_ALL_ACCESS: UInt = 0x1f0001u

const val MUTEX_MODIFY_STATE: UInt = 0x1u

const val SEMAPHORE_ALL_ACCESS: UInt = 0x1f0003u

const val SEMAPHORE_MODIFY_STATE: UInt = 0x2u

const val TIMER_ALL_ACCESS: UInt = 0x1f0003u

const val TIMER_MODIFY_STATE: UInt = 0x2u

const val TIMER_QUERY_STATE: UInt = 0x1u

const val SYNCHRONIZATION_DELETE: UInt = 0x10000u

const val SYNCHRONIZATION_READ_CONTROL: UInt = 0x20000u

const val SYNCHRONIZATION_WRITE_DAC: UInt = 0x40000u

const val SYNCHRONIZATION_WRITE_OWNER: UInt = 0x80000u

const val SYNCHRONIZATION_SYNCHRONIZE: UInt = 0x100000u

class SYNCHRONIZATION_BARRIER(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var Reserved1: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Reserved2: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    val Reserved3: CPointer<ULongVar> get() = arrayMemberAt(8L)
    var Reserved4: UInt
        get() = memberAt<UIntVar>(24L).value
        set(value) {
            memberAt<UIntVar>(24L).value = value
        }
    var Reserved5: UInt
        get() = memberAt<UIntVar>(28L).value
        set(value) {
            memberAt<UIntVar>(28L).value = value
        }
}

class TEB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(6024, 8)

    val Reserved1: CPointer<COpaquePointerVar> get() = arrayMemberAt(0L)
    var ProcessEnvironmentBlock: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(96L).value
        set(value) {
            memberAt<COpaquePointerVar>(96L).value = value
        }
    val Reserved2: CPointer<COpaquePointerVar> get() = arrayMemberAt(104L)
    val Reserved3: CPointer<UByteVar> get() = arrayMemberAt(3296L)
    val TlsSlots: CPointer<COpaquePointerVar> get() = arrayMemberAt(5248L)
    val Reserved4: CPointer<UByteVar> get() = arrayMemberAt(5760L)
    val Reserved5: CPointer<COpaquePointerVar> get() = arrayMemberAt(5768L)
    var ReservedForOle: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(5976L).value
        set(value) {
            memberAt<COpaquePointerVar>(5976L).value = value
        }
    val Reserved6: CPointer<COpaquePointerVar> get() = arrayMemberAt(5984L)
    var TlsExpansionSlots: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(6016L).value
        set(value) {
            memberAt<COpaquePointerVar>(6016L).value = value
        }
}

typealias THREAD_ACCESS_RIGHTS = UInt

const val THREAD_TERMINATE: UInt = 0x1u

const val THREAD_SUSPEND_RESUME: UInt = 0x2u

const val THREAD_GET_CONTEXT: UInt = 0x8u

const val THREAD_SET_CONTEXT: UInt = 0x10u

const val THREAD_SET_INFORMATION: UInt = 0x20u

const val THREAD_QUERY_INFORMATION: UInt = 0x40u

const val THREAD_SET_THREAD_TOKEN: UInt = 0x80u

const val THREAD_IMPERSONATE: UInt = 0x100u

const val THREAD_DIRECT_IMPERSONATION: UInt = 0x200u

const val THREAD_SET_LIMITED_INFORMATION: UInt = 0x400u

const val THREAD_QUERY_LIMITED_INFORMATION: UInt = 0x800u

const val THREAD_RESUME: UInt = 0x1000u

const val THREAD_ALL_ACCESS: UInt = 0x1fffffu

const val THREAD_DELETE: UInt = 0x10000u

const val THREAD_READ_CONTROL: UInt = 0x20000u

const val THREAD_WRITE_DAC: UInt = 0x40000u

const val THREAD_WRITE_OWNER: UInt = 0x80000u

const val THREAD_SYNCHRONIZE: UInt = 0x100000u

const val THREAD_STANDARD_RIGHTS_REQUIRED: UInt = 0xf0000u

typealias THREAD_CREATION_FLAGS = UInt

const val THREAD_CREATE_RUN_IMMEDIATELY: UInt = 0x0u

const val THREAD_CREATE_SUSPENDED: UInt = 0x4u

const val STACK_SIZE_PARAM_IS_A_RESERVATION: UInt = 0x10000u

typealias THREAD_INFORMATION_CLASS = Int

const val ThreadMemoryPriority: Int = 0

const val ThreadAbsoluteCpuPriority: Int = 1

const val ThreadDynamicCodePolicy: Int = 2

const val ThreadPowerThrottling: Int = 3

const val ThreadInformationClassMax: Int = 4

class THREAD_POWER_THROTTLING_STATE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(12, 4)

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var ControlMask: UInt
        get() = memberAt<UIntVar>(4L).value
        set(value) {
            memberAt<UIntVar>(4L).value = value
        }
    var StateMask: UInt
        get() = memberAt<UIntVar>(8L).value
        set(value) {
            memberAt<UIntVar>(8L).value = value
        }
}

typealias THREAD_PRIORITY = Int

const val THREAD_MODE_BACKGROUND_BEGIN: Int = 65536

const val THREAD_MODE_BACKGROUND_END: Int = 131072

const val THREAD_PRIORITY_ABOVE_NORMAL: Int = 1

const val THREAD_PRIORITY_BELOW_NORMAL: Int = -1

const val THREAD_PRIORITY_HIGHEST: Int = 2

const val THREAD_PRIORITY_IDLE: Int = -15

const val THREAD_PRIORITY_MIN: Int = -2

const val THREAD_PRIORITY_LOWEST: Int = -2

const val THREAD_PRIORITY_NORMAL: Int = 0

const val THREAD_PRIORITY_TIME_CRITICAL: Int = 15

class TP_CALLBACK_ENVIRON_V3(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(72, 8)

    class _u_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _s_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        var Flags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
        val s: _s_e__Struct get() = memberAt(0L)
    }

    var Version: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var Pool: Long
        get() = memberAt<LongVar>(8L).value
        set(value) {
            memberAt<LongVar>(8L).value = value
        }
    var CleanupGroup: Long
        get() = memberAt<LongVar>(16L).value
        set(value) {
            memberAt<LongVar>(16L).value = value
        }
    var CleanupGroupCancelCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var RaceDll: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var ActivationContext: Long
        get() = memberAt<LongVar>(40L).value
        set(value) {
            memberAt<LongVar>(40L).value = value
        }
    var FinalizationCallback: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(48L).value
        set(value) {
            memberAt<COpaquePointerVar>(48L).value = value
        }
    val u: _u_e__Union get() = memberAt(56L)
    var CallbackPriority: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var Size: UInt
        get() = memberAt<UIntVar>(64L).value
        set(value) {
            memberAt<UIntVar>(64L).value = value
        }
}

typealias TP_CALLBACK_PRIORITY = Int

const val TP_CALLBACK_PRIORITY_HIGH: Int = 0

const val TP_CALLBACK_PRIORITY_NORMAL: Int = 1

const val TP_CALLBACK_PRIORITY_LOW: Int = 2

const val TP_CALLBACK_PRIORITY_INVALID: Int = 3

const val TP_CALLBACK_PRIORITY_COUNT: Int = 3

class TP_POOL_STACK_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var StackReserve: ULong
        get() = memberAt<ULongVar>(0L).value
        set(value) {
            memberAt<ULongVar>(0L).value = value
        }
    var StackCommit: ULong
        get() = memberAt<ULongVar>(8L).value
        set(value) {
            memberAt<ULongVar>(8L).value = value
        }
}

class UMS_SCHEDULER_STARTUP_INFO(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    var UmsVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var CompletionList: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var SchedulerProc: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var SchedulerParam: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class UMS_SYSTEM_THREAD_INFORMATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(8, 4)

    class _Anonymous_e__Union(rawPtr: NativePtr) : CStructVar(rawPtr) {
        companion object : CStructVar.Type(4, 4)

        class _Anonymous_e__Struct(rawPtr: NativePtr) : CStructVar(rawPtr) {
            companion object : CStructVar.Type(4, 4)

            var _bitfield: UInt
                get() = memberAt<UIntVar>(0L).value
                set(value) {
                    memberAt<UIntVar>(0L).value = value
                }
        }

        val Anonymous: _Anonymous_e__Struct get() = memberAt(0L)
        var ThreadUmsFlags: UInt
            get() = memberAt<UIntVar>(0L).value
            set(value) {
                memberAt<UIntVar>(0L).value = value
            }
    }

    var UmsVersion: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    val Anonymous: _Anonymous_e__Union get() = memberAt(4L)
}

typealias UMS_THREAD_INFO_CLASS = Int

const val UmsThreadInvalidInfoClass: Int = 0

const val UmsThreadUserContext: Int = 1

const val UmsThreadPriority: Int = 2

const val UmsThreadAffinity: Int = 3

const val UmsThreadTeb: Int = 4

const val UmsThreadIsSuspended: Int = 5

const val UmsThreadIsTerminated: Int = 6

const val UmsThreadMaxInfoClass: Int = 7

typealias WORKER_THREAD_FLAGS = UInt

const val WT_EXECUTEDEFAULT: UInt = 0x0u

const val WT_EXECUTEINIOTHREAD: UInt = 0x1u

const val WT_EXECUTEINPERSISTENTTHREAD: UInt = 0x80u

const val WT_EXECUTEINWAITTHREAD: UInt = 0x4u

const val WT_EXECUTELONGFUNCTION: UInt = 0x10u

const val WT_EXECUTEONLYONCE: UInt = 0x8u

const val WT_TRANSFER_IMPERSONATION: UInt = 0x100u

const val WT_EXECUTEINTIMERTHREAD: UInt = 0x20u

