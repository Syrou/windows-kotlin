@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.devices.properties

import kotlinx.cinterop.*
import windows.runtime.*

const val DEVPROP_TRUE: UByte = 255u

const val DEVPROP_FALSE: UByte = 0u

val DEVPKEY_DeviceInterface_Autoplay_Silent: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x434dd28fu, 0x9e75u, 0x450au, 0x9ab9ff61e618bad0uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_NAME: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xb725f130u, 0x47efu, 0x101au, 0xa5f102608c9eebacuL).place(fmtid.ptr)
    pid = 0xau
}

val DEVPKEY_Device_DeviceDesc: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_HardwareIds: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_Device_CompatibleIds: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_Device_Service: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_Device_Class: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_Device_ClassGuid: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0xau
}

val DEVPKEY_Device_Driver: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0xbu
}

val DEVPKEY_Device_ConfigFlags: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0xcu
}

val DEVPKEY_Device_Manufacturer: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0xdu
}

val DEVPKEY_Device_FriendlyName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0xeu
}

val DEVPKEY_Device_LocationInfo: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0xfu
}

val DEVPKEY_Device_PDOName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x10u
}

val DEVPKEY_Device_Capabilities: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x11u
}

val DEVPKEY_Device_UINumber: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x12u
}

val DEVPKEY_Device_UpperFilters: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x13u
}

val DEVPKEY_Device_LowerFilters: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x14u
}

val DEVPKEY_Device_BusTypeGuid: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x15u
}

val DEVPKEY_Device_LegacyBusType: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x16u
}

val DEVPKEY_Device_BusNumber: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x17u
}

val DEVPKEY_Device_EnumeratorName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x18u
}

val DEVPKEY_Device_Security: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x19u
}

val DEVPKEY_Device_SecuritySDS: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x1au
}

val DEVPKEY_Device_DevType: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x1bu
}

val DEVPKEY_Device_Exclusive: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x1cu
}

val DEVPKEY_Device_Characteristics: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x1du
}

val DEVPKEY_Device_Address: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x1eu
}

val DEVPKEY_Device_UINumberDescFormat: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x1fu
}

val DEVPKEY_Device_PowerData: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x20u
}

val DEVPKEY_Device_RemovalPolicy: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x21u
}

val DEVPKEY_Device_RemovalPolicyDefault: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x22u
}

val DEVPKEY_Device_RemovalPolicyOverride: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x23u
}

val DEVPKEY_Device_InstallState: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x24u
}

val DEVPKEY_Device_LocationPaths: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x25u
}

val DEVPKEY_Device_BaseContainerId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa45c254eu, 0xdf1cu, 0x4efdu, 0x802067d146a850e0uL).place(fmtid.ptr)
    pid = 0x26u
}

val DEVPKEY_Device_InstanceId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x100u
}

val DEVPKEY_Device_DevNodeStatus: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_ProblemCode: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_Device_EjectionRelations: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_Device_RemovalRelations: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_Device_PowerRelations: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_Device_BusRelations: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0x7u
}

val DEVPKEY_Device_Parent: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0x8u
}

val DEVPKEY_Device_Children: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_Device_Siblings: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0xau
}

val DEVPKEY_Device_TransportRelations: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0xbu
}

val DEVPKEY_Device_ProblemStatus: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4340a6c5u, 0x93fau, 0x4706u, 0x972c7b648008a5a7uL).place(fmtid.ptr)
    pid = 0xcu
}

val DEVPKEY_Device_Reported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x80497100u, 0x8c73u, 0x48b9u, 0xaad9ce387e19c56euL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_Legacy: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x80497100u, 0x8c73u, 0x48b9u, 0xaad9ce387e19c56euL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_Device_ContainerId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x8c7ed206u, 0x3f8au, 0x4827u, 0xb3abae9e1faefc6cuL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_InLocalMachineContainer: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x8c7ed206u, 0x3f8au, 0x4827u, 0xb3abae9e1faefc6cuL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_Device_ContainerModelName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x7d0300e4u, 0x4fb7u, 0x493du, 0x8a95656f00e6a271uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_ContainerManufacturer: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x7d0300e4u, 0x4fb7u, 0x493du, 0x8a95656f00e6a271uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_Device_ContainerCategories: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x7d0300e4u, 0x4fb7u, 0x493du, 0x8a95656f00e6a271uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_Device_ContainerIcon: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x7d0300e4u, 0x4fb7u, 0x493du, 0x8a95656f00e6a271uL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_Device_Model: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x27u
}

val DEVPKEY_Device_ModelId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_FriendlyNameAttributes: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_Device_ManufacturerAttributes: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_Device_PresenceNotForDevice: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_Device_SignalStrength: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_Device_IsAssociateableByUserAction: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr)
    pid = 0x7u
}

val DEVPKEY_Device_ShowInUninstallUI: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x80d81ea6u, 0x7473u, 0x4b0cu, 0x8216efc11a2c4c8buL).place(fmtid.ptr)
    pid = 0x8u
}

val DEVPKEY_Device_CompanionApps: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x6a742654u, 0xd0b2u, 0x4420u, 0xa523e068352ac1dfuL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_PrimaryCompanionApp: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x6a742654u, 0xd0b2u, 0x4420u, 0xa523e068352ac1dfuL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_Device_Numa_Proximity_Domain: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x1u
}

val DEVPKEY_Device_DHP_Rebalance_Policy: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_Numa_Node: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_Device_BusReportedDeviceDesc: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_Device_IsPresent: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_Device_HasProblem: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_Device_ConfigurationId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x7u
}

val DEVPKEY_Device_ReportedDeviceIdsHash: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x8u
}

val DEVPKEY_Device_PhysicalDeviceLocation: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_Device_BiosDeviceName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0xau
}

val DEVPKEY_Device_DriverProblemDesc: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0xbu
}

val DEVPKEY_Device_DebuggerSafe: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0xcu
}

val DEVPKEY_Device_PostInstallInProgress: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0xdu
}

val DEVPKEY_Device_Stack: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0xeu
}

val DEVPKEY_Device_ExtendedConfigurationIds: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0xfu
}

val DEVPKEY_Device_IsRebootRequired: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x10u
}

val DEVPKEY_Device_FirmwareDate: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x11u
}

val DEVPKEY_Device_FirmwareVersion: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x12u
}

val DEVPKEY_Device_FirmwareRevision: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x13u
}

val DEVPKEY_Device_DependencyProviders: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x14u
}

val DEVPKEY_Device_DependencyDependents: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x15u
}

val DEVPKEY_Device_SoftRestartSupported: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x16u
}

val DEVPKEY_Device_ExtendedAddress: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x17u
}

val DEVPKEY_Device_AssignedToGuest: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x18u
}

val DEVPKEY_Device_CreatorProcessId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x19u
}

val DEVPKEY_Device_FirmwareVendor: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x540b947eu, 0x8b40u, 0x45bcu, 0xa8a26a0b894cbda2uL).place(fmtid.ptr)
    pid = 0x1au
}

val DEVPKEY_Device_SessionId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x83da6326u, 0x97a6u, 0x4088u, 0x9453a1923f573b29uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_Device_InstallDate: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x83da6326u, 0x97a6u, 0x4088u, 0x9453a1923f573b29uL).place(fmtid.ptr)
    pid = 0x64u
}

val DEVPKEY_Device_FirstInstallDate: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x83da6326u, 0x97a6u, 0x4088u, 0x9453a1923f573b29uL).place(fmtid.ptr)
    pid = 0x65u
}

val DEVPKEY_Device_LastArrivalDate: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x83da6326u, 0x97a6u, 0x4088u, 0x9453a1923f573b29uL).place(fmtid.ptr)
    pid = 0x66u
}

val DEVPKEY_Device_LastRemovalDate: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x83da6326u, 0x97a6u, 0x4088u, 0x9453a1923f573b29uL).place(fmtid.ptr)
    pid = 0x67u
}

val DEVPKEY_Device_DriverDate: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_DriverVersion: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_Device_DriverDesc: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_Device_DriverInfPath: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_Device_DriverInfSection: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_Device_DriverInfSectionExt: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x7u
}

val DEVPKEY_Device_MatchingDeviceId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x8u
}

val DEVPKEY_Device_DriverProvider: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_Device_DriverPropPageProvider: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0xau
}

val DEVPKEY_Device_DriverCoInstallers: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0xbu
}

val DEVPKEY_Device_ResourcePickerTags: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0xcu
}

val DEVPKEY_Device_ResourcePickerExceptions: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0xdu
}

val DEVPKEY_Device_DriverRank: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0xeu
}

val DEVPKEY_Device_DriverLogoLevel: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0xfu
}

val DEVPKEY_Device_NoConnectSound: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x11u
}

val DEVPKEY_Device_GenericDriverInstalled: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x12u
}

val DEVPKEY_Device_AdditionalSoftwareRequested: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xa8b865ddu, 0x2e3du, 0x4094u, 0xad97e593a70c75d6uL).place(fmtid.ptr)
    pid = 0x13u
}

val DEVPKEY_Device_SafeRemovalRequired: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xafd97640u, 0x86a3u, 0x4210u, 0xb67c289c41aabe55uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_Device_SafeRemovalRequiredOverride: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xafd97640u, 0x86a3u, 0x4210u, 0xb67c289c41aabe55uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_DrvPkg_Model: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_DrvPkg_VendorWebSite: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_DrvPkg_DetailedDescription: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_DrvPkg_DocumentationLink: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_DrvPkg_Icon: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_DrvPkg_BrandingIcon: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xcf73bb51u, 0x3abfu, 0x44a2u, 0x85e09a3dc7a12132uL).place(fmtid.ptr)
    pid = 0x7u
}

val DEVPKEY_DeviceClass_UpperFilters: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr)
    pid = 0x13u
}

val DEVPKEY_DeviceClass_LowerFilters: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr)
    pid = 0x14u
}

val DEVPKEY_DeviceClass_Security: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr)
    pid = 0x19u
}

val DEVPKEY_DeviceClass_SecuritySDS: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr)
    pid = 0x1au
}

val DEVPKEY_DeviceClass_DevType: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr)
    pid = 0x1bu
}

val DEVPKEY_DeviceClass_Exclusive: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr)
    pid = 0x1cu
}

val DEVPKEY_DeviceClass_Characteristics: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x4321918bu, 0xf69eu, 0x470du, 0xa5de4d88c75ad24buL).place(fmtid.ptr)
    pid = 0x1du
}

val DEVPKEY_DeviceClass_Name: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_DeviceClass_ClassName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_DeviceClass_Icon: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_DeviceClass_ClassInstaller: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_DeviceClass_PropPageProvider: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_DeviceClass_NoInstallClass: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0x7u
}

val DEVPKEY_DeviceClass_NoDisplayClass: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0x8u
}

val DEVPKEY_DeviceClass_SilentInstall: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_DeviceClass_NoUseClass: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0xau
}

val DEVPKEY_DeviceClass_DefaultService: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0xbu
}

val DEVPKEY_DeviceClass_IconPath: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x259abffcu, 0x50a7u, 0x47ceu, 0xaf0868c9a7d73366uL).place(fmtid.ptr)
    pid = 0xcu
}

val DEVPKEY_DeviceClass_DHPRebalanceOptOut: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0xd14d3ef3u, 0x66cfu, 0x4ba2u, 0x9d380ddb37ab4701uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_DeviceClass_ClassCoInstallers: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x713d1703u, 0xa2e2u, 0x49f5u, 0x921456472ef3da5cuL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_DeviceInterface_FriendlyName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_DeviceInterface_Enabled: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_DeviceInterface_ClassGuid: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr)
    pid = 0x4u
}

val DEVPKEY_DeviceInterface_ReferenceString: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr)
    pid = 0x5u
}

val DEVPKEY_DeviceInterface_Restricted: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr)
    pid = 0x6u
}

val DEVPKEY_DeviceInterface_UnrestrictedAppCapabilities: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr)
    pid = 0x8u
}

val DEVPKEY_DeviceInterface_SchematicName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x26e516eu, 0xb814u, 0x414bu, 0x83cd856d6fef4822uL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_DeviceInterfaceClass_DefaultInterface: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x14c83a99u, 0xb3fu, 0x44b7u, 0xbe4ca178d3990564uL).place(fmtid.ptr)
    pid = 0x2u
}

val DEVPKEY_DeviceInterfaceClass_Name: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x14c83a99u, 0xb3fu, 0x44b7u, 0xbe4ca178d3990564uL).place(fmtid.ptr)
    pid = 0x3u
}

val DEVPKEY_DeviceContainer_Address: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x33u
}

val DEVPKEY_DeviceContainer_DiscoveryMethod: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x34u
}

val DEVPKEY_DeviceContainer_IsEncrypted: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x35u
}

val DEVPKEY_DeviceContainer_IsAuthenticated: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x36u
}

val DEVPKEY_DeviceContainer_IsConnected: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x37u
}

val DEVPKEY_DeviceContainer_IsPaired: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x38u
}

val DEVPKEY_DeviceContainer_Icon: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x39u
}

val DEVPKEY_DeviceContainer_Version: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x41u
}

val DEVPKEY_DeviceContainer_Last_Seen: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x42u
}

val DEVPKEY_DeviceContainer_Last_Connected: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x43u
}

val DEVPKEY_DeviceContainer_IsShowInDisconnectedState: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x44u
}

val DEVPKEY_DeviceContainer_IsLocalMachine: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x46u
}

val DEVPKEY_DeviceContainer_MetadataPath: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x47u
}

val DEVPKEY_DeviceContainer_IsMetadataSearchInProgress: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x48u
}

val DEVPKEY_DeviceContainer_MetadataChecksum: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x49u
}

val DEVPKEY_DeviceContainer_IsNotInterestingForDisplay: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x4au
}

val DEVPKEY_DeviceContainer_LaunchDeviceStageOnDeviceConnect: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x4cu
}

val DEVPKEY_DeviceContainer_LaunchDeviceStageFromExplorer: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x4du
}

val DEVPKEY_DeviceContainer_BaselineExperienceId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x4eu
}

val DEVPKEY_DeviceContainer_IsDeviceUniquelyIdentifiable: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x4fu
}

val DEVPKEY_DeviceContainer_AssociationArray: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x50u
}

val DEVPKEY_DeviceContainer_DeviceDescription1: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x51u
}

val DEVPKEY_DeviceContainer_DeviceDescription2: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x52u
}

val DEVPKEY_DeviceContainer_HasProblem: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x53u
}

val DEVPKEY_DeviceContainer_IsSharedDevice: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x54u
}

val DEVPKEY_DeviceContainer_IsNetworkDevice: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x55u
}

val DEVPKEY_DeviceContainer_IsDefaultDevice: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x56u
}

val DEVPKEY_DeviceContainer_MetadataCabinet: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x57u
}

val DEVPKEY_DeviceContainer_RequiresPairingElevation: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x58u
}

val DEVPKEY_DeviceContainer_ExperienceId: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x59u
}

val DEVPKEY_DeviceContainer_Category: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x5au
}

val DEVPKEY_DeviceContainer_Category_Desc_Singular: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x5bu
}

val DEVPKEY_DeviceContainer_Category_Desc_Plural: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x5cu
}

val DEVPKEY_DeviceContainer_Category_Icon: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x5du
}

val DEVPKEY_DeviceContainer_CategoryGroup_Desc: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x5eu
}

val DEVPKEY_DeviceContainer_CategoryGroup_Icon: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x5fu
}

val DEVPKEY_DeviceContainer_PrimaryCategory: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x61u
}

val DEVPKEY_DeviceContainer_UnpairUninstall: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x62u
}

val DEVPKEY_DeviceContainer_RequiresUninstallElevation: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x63u
}

val DEVPKEY_DeviceContainer_DeviceFunctionSubRank: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x64u
}

val DEVPKEY_DeviceContainer_AlwaysShowDeviceAsConnected: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x65u
}

val DEVPKEY_DeviceContainer_ConfigFlags: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x69u
}

val DEVPKEY_DeviceContainer_PrivilegedPackageFamilyNames: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x6au
}

val DEVPKEY_DeviceContainer_CustomPrivilegedPackageFamilyNames: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x6bu
}

val DEVPKEY_DeviceContainer_IsRebootRequired: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x78c34fc8u, 0x104au, 0x4acau, 0x9ea4524d52996e57uL).place(fmtid.ptr)
    pid = 0x6cu
}

val DEVPKEY_DeviceContainer_FriendlyName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr)
    pid = 0x3000u
}

val DEVPKEY_DeviceContainer_Manufacturer: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr)
    pid = 0x2000u
}

val DEVPKEY_DeviceContainer_ModelName: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr)
    pid = 0x2002u
}

val DEVPKEY_DeviceContainer_ModelNumber: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x656a3bb3u, 0xecc0u, 0x43fdu, 0x84774ae0404a96cduL).place(fmtid.ptr)
    pid = 0x2003u
}

val DEVPKEY_DeviceContainer_InstallInProgress: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x83da6326u, 0x97a6u, 0x4088u, 0x9453a1923f573b29uL).place(fmtid.ptr)
    pid = 0x9u
}

val DEVPKEY_DevQuery_ObjectType: CValue<windows.win32.foundation.DEVPROPKEY> get() = cValue {
    guidOf(0x13673f42u, 0xa3d6u, 0x49f6u, 0xb4daae46e0c5237cuL).place(fmtid.ptr)
    pid = 0x2u
}

const val MAX_DEVPROP_TYPE: UInt = 0x19u

const val MAX_DEVPROP_TYPEMOD: UInt = 0x2000u

const val DEVPROP_MASK_TYPE: UInt = 0xfffu

const val DEVPROP_MASK_TYPEMOD: UInt = 0xf000u

const val DEVPROPID_FIRST_USABLE: UInt = 0x2u

class DEVPROPCOMPKEY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(32, 8)

    val Key: windows.win32.foundation.DEVPROPKEY get() = memberAt(0L)
    var Store: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var LocaleName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
}

class DEVPROPERTY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    val CompKey: DEVPROPCOMPKEY get() = memberAt(0L)
    var Type: UInt
        get() = memberAt<UIntVar>(32L).value
        set(value) {
            memberAt<UIntVar>(32L).value = value
        }
    var BufferSize: UInt
        get() = memberAt<UIntVar>(36L).value
        set(value) {
            memberAt<UIntVar>(36L).value = value
        }
    var Buffer: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(40L).value
        set(value) {
            memberAt<COpaquePointerVar>(40L).value = value
        }
}

typealias DEVPROPSTORE = Int

const val DEVPROP_STORE_SYSTEM: Int = 0

const val DEVPROP_STORE_USER: Int = 1

typealias DEVPROPTYPE = UInt

const val DEVPROP_TYPEMOD_ARRAY: UInt = 0x1000u

const val DEVPROP_TYPEMOD_LIST: UInt = 0x2000u

const val DEVPROP_TYPE_EMPTY: UInt = 0x0u

const val DEVPROP_TYPE_NULL: UInt = 0x1u

const val DEVPROP_TYPE_SBYTE: UInt = 0x2u

const val DEVPROP_TYPE_BYTE: UInt = 0x3u

const val DEVPROP_TYPE_INT16: UInt = 0x4u

const val DEVPROP_TYPE_UINT16: UInt = 0x5u

const val DEVPROP_TYPE_INT32: UInt = 0x6u

const val DEVPROP_TYPE_UINT32: UInt = 0x7u

const val DEVPROP_TYPE_INT64: UInt = 0x8u

const val DEVPROP_TYPE_UINT64: UInt = 0x9u

const val DEVPROP_TYPE_FLOAT: UInt = 0xau

const val DEVPROP_TYPE_DOUBLE: UInt = 0xbu

const val DEVPROP_TYPE_DECIMAL: UInt = 0xcu

const val DEVPROP_TYPE_GUID: UInt = 0xdu

const val DEVPROP_TYPE_CURRENCY: UInt = 0xeu

const val DEVPROP_TYPE_DATE: UInt = 0xfu

const val DEVPROP_TYPE_FILETIME: UInt = 0x10u

const val DEVPROP_TYPE_BOOLEAN: UInt = 0x11u

const val DEVPROP_TYPE_STRING: UInt = 0x12u

const val DEVPROP_TYPE_STRING_LIST: UInt = 0x2012u

const val DEVPROP_TYPE_SECURITY_DESCRIPTOR: UInt = 0x13u

const val DEVPROP_TYPE_SECURITY_DESCRIPTOR_STRING: UInt = 0x14u

const val DEVPROP_TYPE_DEVPROPKEY: UInt = 0x15u

const val DEVPROP_TYPE_DEVPROPTYPE: UInt = 0x16u

const val DEVPROP_TYPE_BINARY: UInt = 0x1003u

const val DEVPROP_TYPE_ERROR: UInt = 0x17u

const val DEVPROP_TYPE_NTSTATUS: UInt = 0x18u

const val DEVPROP_TYPE_STRING_INDIRECT: UInt = 0x19u

typealias DEVPROP_BOOLEAN = UByte

