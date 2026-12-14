@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.search.common

import kotlinx.cinterop.*
import windows.runtime.*

typealias CONDITION_OPERATION = Int

const val COP_IMPLICIT: Int = 0

const val COP_EQUAL: Int = 1

const val COP_NOTEQUAL: Int = 2

const val COP_LESSTHAN: Int = 3

const val COP_GREATERTHAN: Int = 4

const val COP_LESSTHANOREQUAL: Int = 5

const val COP_GREATERTHANOREQUAL: Int = 6

const val COP_VALUE_STARTSWITH: Int = 7

const val COP_VALUE_ENDSWITH: Int = 8

const val COP_VALUE_CONTAINS: Int = 9

const val COP_VALUE_NOTCONTAINS: Int = 10

const val COP_DOSWILDCARDS: Int = 11

const val COP_WORD_EQUAL: Int = 12

const val COP_WORD_STARTSWITH: Int = 13

const val COP_APPLICATION_SPECIFIC: Int = 14

typealias CONDITION_TYPE = Int

const val CT_AND_CONDITION: Int = 0

const val CT_OR_CONDITION: Int = 1

const val CT_NOT_CONDITION: Int = 2

const val CT_LEAF_CONDITION: Int = 3

