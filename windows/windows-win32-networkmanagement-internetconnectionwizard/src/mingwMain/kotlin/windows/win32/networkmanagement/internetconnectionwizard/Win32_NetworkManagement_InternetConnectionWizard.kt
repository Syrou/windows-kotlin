@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.networkmanagement.internetconnectionwizard

import kotlinx.cinterop.*
import windows.runtime.*

const val ICW_REGPATHSETTINGS: String = "Software\\Microsoft\\Internet Connection Wizard"

const val ICW_REGKEYCOMPLETED: String = "Completed"

const val ICW_MAX_ACCTNAME: UInt = 0x100u

const val ICW_MAX_PASSWORD: UInt = 0x100u

const val ICW_MAX_LOGONNAME: UInt = 0x100u

const val ICW_MAX_SERVERNAME: UInt = 0x40u

const val ICW_MAX_RASNAME: UInt = 0x100u

const val ICW_MAX_EMAILNAME: UInt = 0x40u

const val ICW_MAX_EMAILADDR: UInt = 0x80u

const val ICW_CHECKSTATUS: UInt = 0x1u

const val ICW_LAUNCHFULL: UInt = 0x100u

const val ICW_LAUNCHMANUAL: UInt = 0x200u

const val ICW_USE_SHELLNEXT: UInt = 0x400u

const val ICW_FULL_SMARTSTART: UInt = 0x800u

const val ICW_FULLPRESENT: UInt = 0x1u

const val ICW_MANUALPRESENT: UInt = 0x2u

const val ICW_ALREADYRUN: UInt = 0x4u

const val ICW_LAUNCHEDFULL: UInt = 0x100u

const val ICW_LAUNCHEDMANUAL: UInt = 0x200u

const val ICW_USEDEFAULTS: UInt = 0x1u

