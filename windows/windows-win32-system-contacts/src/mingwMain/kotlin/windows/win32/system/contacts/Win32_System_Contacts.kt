@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.contacts

import kotlinx.cinterop.*
import windows.runtime.*

const val CGD_DEFAULT: UInt = 0x0u

const val CGD_UNKNOWN_PROPERTY: UInt = 0x0u

const val CGD_STRING_PROPERTY: UInt = 0x1u

const val CGD_DATE_PROPERTY: UInt = 0x2u

const val CGD_BINARY_PROPERTY: UInt = 0x4u

const val CGD_ARRAY_NODE: UInt = 0x8u

val CLSID_ContactAggregationManager: CValue<GUID> get() = guidOf(0x96c8ad95u, 0xc199u, 0x44deu, 0xb34eac33c442df39uL)

const val CONTACTPROP_PUB_NOTES: String = "Notes"

const val CONTACTPROP_PUB_MAILER: String = "Mailer"

const val CONTACTPROP_PUB_PROGID: String = "ProgID"

const val CONTACTPROP_PUB_GENDER: String = "Gender"

const val CONTACTPROP_PUB_GENDER_UNSPECIFIED: String = "Unspecified"

const val CONTACTPROP_PUB_GENDER_MALE: String = "Male"

const val CONTACTPROP_PUB_GENDER_FEMALE: String = "Female"

const val CONTACTPROP_PUB_CREATIONDATE: String = "CreationDate"

const val CONTACTPROP_PUB_L1_CONTACTIDCOLLECTION: String = "ContactIDCollection"

const val CONTACTPROP_PUB_L2_CONTACTID: String = "/ContactID"

const val CONTACTPROP_PUB_L3_VALUE: String = "/Value"

const val CONTACTPROP_PUB_L1_NAMECOLLECTION: String = "NameCollection"

const val CONTACTPROP_PUB_L2_NAME: String = "/Name"

const val CONTACTPROP_PUB_L3_FORMATTEDNAME: String = "/FormattedName"

const val CONTACTPROP_PUB_L3_PHONETIC: String = "/Phonetic"

const val CONTACTPROP_PUB_L3_PREFIX: String = "/Prefix"

const val CONTACTPROP_PUB_L3_TITLE: String = "/Title"

const val CONTACTPROP_PUB_L3_GIVENNAME: String = "/GivenName"

const val CONTACTPROP_PUB_L3_FAMILYNAME: String = "/FamilyName"

const val CONTACTPROP_PUB_L3_MIDDLENAME: String = "/MiddleName"

const val CONTACTPROP_PUB_L3_GENERATION: String = "/Generation"

const val CONTACTPROP_PUB_L3_SUFFIX: String = "/Suffix"

const val CONTACTPROP_PUB_L3_NICKNAME: String = "/NickName"

const val CONTACTPROP_PUB_L1_POSITIONCOLLECTION: String = "PositionCollection"

const val CONTACTPROP_PUB_L2_POSITION: String = "/Position"

const val CONTACTPROP_PUB_L3_ORGANIZATION: String = "/Organization"

const val CONTACTPROP_PUB_L3_COMPANY: String = "/Company"

const val CONTACTPROP_PUB_L3_DEPARTMENT: String = "/Department"

const val CONTACTPROP_PUB_L3_OFFICE: String = "/Office"

const val CONTACTPROP_PUB_L3_JOB_TITLE: String = "/JobTitle"

const val CONTACTPROP_PUB_L3_PROFESSION: String = "/Profession"

const val CONTACTPROP_PUB_L3_ROLE: String = "/Role"

const val CONTACTPROP_PUB_L1_PERSONCOLLECTION: String = "PersonCollection"

const val CONTACTPROP_PUB_L2_PERSON: String = "/Person"

const val CONTACTPROP_PUB_L3_PERSONID: String = "/PersonID"

const val CONTACTPROP_PUB_L1_DATECOLLECTION: String = "DateCollection"

const val CONTACTPROP_PUB_L2_DATE: String = "/Date"

const val CONTACTPROP_PUB_L1_EMAILADDRESSCOLLECTION: String = "EmailAddressCollection"

const val CONTACTPROP_PUB_L2_EMAILADDRESS: String = "/EmailAddress"

const val CONTACTPROP_PUB_L3_ADDRESS: String = "/Address"

const val CONTACTPROP_PUB_L3_TYPE: String = "/Type"

const val CONTACTPROP_PUB_L1_CERTIFICATECOLLECTION: String = "CertificateCollection"

const val CONTACTPROP_PUB_L2_CERTIFICATE: String = "/Certificate"

const val CONTACTPROP_PUB_L3_THUMBPRINT: String = "/ThumbPrint"

const val CONTACTPROP_PUB_L1_PHONENUMBERCOLLECTION: String = "PhoneNumberCollection"

const val CONTACTPROP_PUB_L2_PHONENUMBER: String = "/PhoneNumber"

const val CONTACTPROP_PUB_L3_NUMBER: String = "/Number"

const val CONTACTPROP_PUB_L3_ALTERNATE: String = "/Alternate"

const val CONTACTPROP_PUB_L1_PHYSICALADDRESSCOLLECTION: String = "PhysicalAddressCollection"

const val CONTACTPROP_PUB_L2_PHYSICALADDRESS: String = "/PhysicalAddress"

const val CONTACTPROP_PUB_L3_ADDRESSLABEL: String = "/AddressLabel"

const val CONTACTPROP_PUB_L3_STREET: String = "/Street"

const val CONTACTPROP_PUB_L3_LOCALITY: String = "/Locality"

const val CONTACTPROP_PUB_L3_REGION: String = "/Region"

const val CONTACTPROP_PUB_L3_POSTALCODE: String = "/PostalCode"

const val CONTACTPROP_PUB_L3_COUNTRY: String = "/Country"

const val CONTACTPROP_PUB_L3_POBOX: String = "/POBox"

const val CONTACTPROP_PUB_L3_EXTENDEDADDRESS: String = "/ExtendedAddress"

const val CONTACTPROP_PUB_L1_IMADDRESSCOLLECTION: String = "IMAddressCollection"

const val CONTACTPROP_PUB_L2_IMADDRESSENTRY: String = "/IMAddress"

const val CONTACTPROP_PUB_L3_PROTOCOL: String = "/Protocol"

const val CONTACTPROP_PUB_L1_URLCOLLECTION: String = "UrlCollection"

const val CONTACTPROP_PUB_L2_URL: String = "/Url"

const val CONTACTPROP_PUB_L1_PHOTOCOLLECTION: String = "PhotoCollection"

const val CONTACTPROP_PUB_L2_PHOTO: String = "/Photo"

const val CONTACTPROP_PUB_L3_URL: String = "/Url"

const val CONTACTLABEL_PUB_PREFERRED: String = "Preferred"

const val CONTACTLABEL_PUB_PERSONAL: String = "Personal"

const val CONTACTLABEL_PUB_BUSINESS: String = "Business"

const val CONTACTLABEL_PUB_OTHER: String = "Other"

const val CONTACTLABEL_PUB_VOICE: String = "Voice"

const val CONTACTLABEL_PUB_MOBILE: String = "Mobile"

const val CONTACTLABEL_PUB_PCS: String = "PCS"

const val CONTACTLABEL_PUB_CELLULAR: String = "Cellular"

const val CONTACTLABEL_PUB_CAR: String = "Car"

const val CONTACTLABEL_PUB_PAGER: String = "Pager"

const val CONTACTLABEL_PUB_TTY: String = "TTY"

const val CONTACTLABEL_PUB_FAX: String = "Fax"

const val CONTACTLABEL_PUB_VIDEO: String = "Video"

const val CONTACTLABEL_PUB_MODEM: String = "Modem"

const val CONTACTLABEL_PUB_BBS: String = "BBS"

const val CONTACTLABEL_PUB_ISDN: String = "ISDN"

const val CONTACTLABEL_PUB_AGENT: String = "Agent"

const val CONTACTLABEL_PUB_DOMESTIC: String = "Domestic"

const val CONTACTLABEL_PUB_INTERNATIONAL: String = "International"

const val CONTACTLABEL_PUB_POSTAL: String = "Postal"

const val CONTACTLABEL_PUB_PARCEL: String = "Parcel"

const val CONTACTLABEL_PUB_USERTILE: String = "UserTile"

const val CONTACTLABEL_PUB_LOGO: String = "Logo"

const val CONTACTLABEL_WAB_SPOUSE: String = "wab:Spouse"

const val CONTACTLABEL_WAB_CHILD: String = "wab:Child"

const val CONTACTLABEL_WAB_MANAGER: String = "wab:Manager"

const val CONTACTLABEL_WAB_ASSISTANT: String = "wab:Assistant"

const val CONTACTLABEL_WAB_BIRTHDAY: String = "wab:Birthday"

const val CONTACTLABEL_WAB_ANNIVERSARY: String = "wab:Anniversary"

const val CONTACTLABEL_WAB_SOCIALNETWORK: String = "wab:SocialNetwork"

const val CONTACTLABEL_WAB_SCHOOL: String = "wab:School"

const val CONTACTLABEL_WAB_WISHLIST: String = "wab:WishList"

class CONTACT_AGGREGATION_BLOB(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var dwCount: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var lpb: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias CONTACT_AGGREGATION_COLLECTION_OPTIONS = Int

const val CACO_DEFAULT: Int = 0

const val CACO_INCLUDE_EXTERNAL: Int = 1

const val CACO_EXTERNAL_ONLY: Int = 2

typealias CONTACT_AGGREGATION_CREATE_OR_OPEN_OPTIONS = Int

const val CA_CREATE_LOCAL: Int = 0

const val CA_CREATE_EXTERNAL: Int = 1

val Contact: CValue<GUID> get() = guidOf(0x61b68808u, 0x8eeeu, 0x4fd1u, 0xacb83d804c8db056uL)

val ContactManager: CValue<GUID> get() = guidOf(0x7165c8abu, 0xaf88u, 0x42bdu, 0x86fd5310b4285a02uL)

private fun abiIContact_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIContact_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIContact_5(self: COpaquePointer?, a0: UInt): Int = method(self, 5).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IContact(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetContactID(pszContactID: CPointer<*>?, cchContactID: UInt, pdwcchContactIDRequired: CPointer<*>?): Int = checkHresult(abiIContact_3(ptr, pszContactID, cchContactID, pdwcchContactIDRequired))
    fun GetContactID(pszContactID: CValuesRef<*>?, cchContactID: UInt, pdwcchContactIDRequired: CValuesRef<*>?): Int = memScoped { GetContactID(pszContactID?.getPointer(this), cchContactID, pdwcchContactIDRequired?.getPointer(this)) }
    fun GetPath(pszPath: CPointer<*>?, cchPath: UInt, pdwcchPathRequired: CPointer<*>?): Int = checkHresult(abiIContact_4(ptr, pszPath, cchPath, pdwcchPathRequired))
    fun GetPath(pszPath: CValuesRef<*>?, cchPath: UInt, pdwcchPathRequired: CValuesRef<*>?): Int = memScoped { GetPath(pszPath?.getPointer(this), cchPath, pdwcchPathRequired?.getPointer(this)) }
    fun CommitChanges(dwCommitFlags: UInt): Int = checkHresult(abiIContact_5(ptr, dwCommitFlags))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf941b671u, 0xbda7u, 0x4f77u, 0x884af46462f226a7uL)
    }
}

interface IContactImpl {
    fun GetContactID(pszContactID: COpaquePointer?, cchContactID: UInt, pdwcchContactIDRequired: COpaquePointer?): Int
    fun GetPath(pszPath: COpaquePointer?, cchPath: UInt, pdwcchPathRequired: COpaquePointer?): Int
    fun CommitChanges(dwCommitFlags: UInt): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf941b671u, 0xbda7u, 0x4f77u, 0x884af46462f226a7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf941b671u, 0xbda7u, 0x4f77u, 0x884af46462f226a7uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IContactImpl).GetContactID(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IContactImpl).GetPath(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IContactImpl).CommitChanges(a0) } },
            ))
        }
    }
}

private fun abiIContactAggregationAggregate_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationAggregate_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationAggregate_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationAggregate_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIContactAggregationAggregate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationAggregate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationAggregate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationAggregate_10(self: COpaquePointer?, a0: UInt): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactAggregationAggregate_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactAggregationAggregate(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Save(): Int = checkHresult(abiIContactAggregationAggregate_3(ptr))
    fun GetComponentItems(pComponentItems: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregate_4(ptr, pComponentItems))
    fun GetComponentItems(pComponentItems: CValuesRef<*>?): Int = memScoped { GetComponentItems(pComponentItems?.getPointer(this)) }
    fun Link(pAggregateId: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregate_5(ptr, pAggregateId))
    fun Link(pAggregateId: CValuesRef<*>?): Int = memScoped { Link(pAggregateId?.getPointer(this)) }
    fun get_Groups(options: Int, ppGroups: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregate_6(ptr, options, ppGroups))
    fun get_Groups(options: Int, ppGroups: CValuesRef<*>?): Int = memScoped { get_Groups(options, ppGroups?.getPointer(this)) }
    fun get_AntiLink(ppAntiLink: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregate_7(ptr, ppAntiLink))
    fun get_AntiLink(ppAntiLink: CValuesRef<*>?): Int = memScoped { get_AntiLink(ppAntiLink?.getPointer(this)) }
    fun put_AntiLink(pAntiLink: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregate_8(ptr, pAntiLink))
    fun put_AntiLink(pAntiLink: CValuesRef<*>?): Int = memScoped { put_AntiLink(pAntiLink?.getPointer(this)) }
    fun get_FavoriteOrder(pFavoriteOrder: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregate_9(ptr, pFavoriteOrder))
    fun get_FavoriteOrder(pFavoriteOrder: CValuesRef<*>?): Int = memScoped { get_FavoriteOrder(pFavoriteOrder?.getPointer(this)) }
    fun put_FavoriteOrder(favoriteOrder: UInt): Int = checkHresult(abiIContactAggregationAggregate_10(ptr, favoriteOrder))
    fun get_Id(ppItemId: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregate_11(ptr, ppItemId))
    fun get_Id(ppItemId: CValuesRef<*>?): Int = memScoped { get_Id(ppItemId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ed1c814u, 0xcd30u, 0x43c8u, 0x9b8d2e489e53d54buL)
    }
}

interface IContactAggregationAggregateImpl {
    fun Save(): Int
    fun GetComponentItems(pComponentItems: COpaquePointer?): Int
    fun Link(pAggregateId: COpaquePointer?): Int
    fun get_Groups(options: Int, ppGroups: COpaquePointer?): Int
    fun get_AntiLink(ppAntiLink: COpaquePointer?): Int
    fun put_AntiLink(pAntiLink: COpaquePointer?): Int
    fun get_FavoriteOrder(pFavoriteOrder: COpaquePointer?): Int
    fun put_FavoriteOrder(favoriteOrder: UInt): Int
    fun get_Id(ppItemId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7ed1c814u, 0xcd30u, 0x43c8u, 0x9b8d2e489e53d54buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7ed1c814u, 0xcd30u, 0x43c8u, 0x9b8d2e489e53d54buL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateImpl).GetComponentItems(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateImpl).Link(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateImpl).get_Groups(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateImpl).get_AntiLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateImpl).put_AntiLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateImpl).get_FavoriteOrder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IContactAggregationAggregateImpl).put_FavoriteOrder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateImpl).get_Id(a0) } },
            ))
        }
    }
}

private fun abiIContactAggregationAggregateCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationAggregateCollection_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAggregationAggregateCollection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationAggregateCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactAggregationAggregateCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindFirst(ppAggregate: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregateCollection_3(ptr, ppAggregate))
    fun FindFirst(ppAggregate: CValuesRef<*>?): Int = memScoped { FindFirst(ppAggregate?.getPointer(this)) }
    fun FindFirstByAntiLinkId(pAntiLinkId: CPointer<*>?, ppAggregate: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregateCollection_4(ptr, pAntiLinkId, ppAggregate))
    fun FindFirstByAntiLinkId(pAntiLinkId: CValuesRef<*>?, ppAggregate: CValuesRef<*>?): Int = memScoped { FindFirstByAntiLinkId(pAntiLinkId?.getPointer(this), ppAggregate?.getPointer(this)) }
    fun FindNext(ppAggregate: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregateCollection_5(ptr, ppAggregate))
    fun FindNext(ppAggregate: CValuesRef<*>?): Int = memScoped { FindNext(ppAggregate?.getPointer(this)) }
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiIContactAggregationAggregateCollection_6(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2359f3a6u, 0x3a68u, 0x40afu, 0x98db0f9eb143c3bbuL)
    }
}

interface IContactAggregationAggregateCollectionImpl {
    fun FindFirst(ppAggregate: COpaquePointer?): Int
    fun FindFirstByAntiLinkId(pAntiLinkId: COpaquePointer?, ppAggregate: COpaquePointer?): Int
    fun FindNext(ppAggregate: COpaquePointer?): Int
    fun get_Count(pCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2359f3a6u, 0x3a68u, 0x40afu, 0x98db0f9eb143c3bbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2359f3a6u, 0x3a68u, 0x40afu, 0x98db0f9eb143c3bbuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateCollectionImpl).FindFirst(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateCollectionImpl).FindFirstByAntiLinkId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateCollectionImpl).FindNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationAggregateCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIContactAggregationContact_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationContact_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationContact_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationContact_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactAggregationContact_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContact_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactAggregationContact(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Delete(): Int = checkHresult(abiIContactAggregationContact_3(ptr))
    fun Save(): Int = checkHresult(abiIContactAggregationContact_4(ptr))
    fun MoveToAggregate(pAggregateId: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_5(ptr, pAggregateId))
    fun MoveToAggregate(pAggregateId: CValuesRef<*>?): Int = memScoped { MoveToAggregate(pAggregateId?.getPointer(this)) }
    fun Unlink(): Int = checkHresult(abiIContactAggregationContact_6(ptr))
    fun get_AccountId(ppAccountId: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_7(ptr, ppAccountId))
    fun get_AccountId(ppAccountId: CValuesRef<*>?): Int = memScoped { get_AccountId(ppAccountId?.getPointer(this)) }
    fun put_AccountId(pAccountId: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_8(ptr, pAccountId))
    fun put_AccountId(pAccountId: CValuesRef<*>?): Int = memScoped { put_AccountId(pAccountId?.getPointer(this)) }
    fun get_AggregateId(ppAggregateId: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_9(ptr, ppAggregateId))
    fun get_AggregateId(ppAggregateId: CValuesRef<*>?): Int = memScoped { get_AggregateId(ppAggregateId?.getPointer(this)) }
    fun get_Id(ppItemId: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_10(ptr, ppItemId))
    fun get_Id(ppItemId: CValuesRef<*>?): Int = memScoped { get_Id(ppItemId?.getPointer(this)) }
    fun get_IsMe(pIsMe: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_11(ptr, pIsMe))
    fun get_IsMe(pIsMe: CValuesRef<*>?): Int = memScoped { get_IsMe(pIsMe?.getPointer(this)) }
    fun get_IsExternal(pIsExternal: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_12(ptr, pIsExternal))
    fun get_IsExternal(pIsExternal: CValuesRef<*>?): Int = memScoped { get_IsExternal(pIsExternal?.getPointer(this)) }
    fun get_NetworkSourceId(pNetworkSourceId: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_13(ptr, pNetworkSourceId))
    fun get_NetworkSourceId(pNetworkSourceId: CValuesRef<*>?): Int = memScoped { get_NetworkSourceId(pNetworkSourceId?.getPointer(this)) }
    fun put_NetworkSourceId(networkSourceId: UInt): Int = checkHresult(abiIContactAggregationContact_14(ptr, networkSourceId))
    fun get_NetworkSourceIdString(ppNetworkSourceId: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_15(ptr, ppNetworkSourceId))
    fun get_NetworkSourceIdString(ppNetworkSourceId: CValuesRef<*>?): Int = memScoped { get_NetworkSourceIdString(ppNetworkSourceId?.getPointer(this)) }
    fun put_NetworkSourceIdString(pNetworkSourceId: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_16(ptr, pNetworkSourceId))
    fun put_NetworkSourceIdString(pNetworkSourceId: CValuesRef<*>?): Int = memScoped { put_NetworkSourceIdString(pNetworkSourceId?.getPointer(this)) }
    fun get_RemoteObjectId(ppRemoteObjectId: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_17(ptr, ppRemoteObjectId))
    fun get_RemoteObjectId(ppRemoteObjectId: CValuesRef<*>?): Int = memScoped { get_RemoteObjectId(ppRemoteObjectId?.getPointer(this)) }
    fun put_RemoteObjectId(pRemoteObjectId: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_18(ptr, pRemoteObjectId))
    fun put_RemoteObjectId(pRemoteObjectId: CValuesRef<*>?): Int = memScoped { put_RemoteObjectId(pRemoteObjectId?.getPointer(this)) }
    fun get_SyncIdentityHash(ppSyncIdentityHash: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_19(ptr, ppSyncIdentityHash))
    fun get_SyncIdentityHash(ppSyncIdentityHash: CValuesRef<*>?): Int = memScoped { get_SyncIdentityHash(ppSyncIdentityHash?.getPointer(this)) }
    fun put_SyncIdentityHash(pSyncIdentityHash: CPointer<*>?): Int = checkHresult(abiIContactAggregationContact_20(ptr, pSyncIdentityHash))
    fun put_SyncIdentityHash(pSyncIdentityHash: CValuesRef<*>?): Int = memScoped { put_SyncIdentityHash(pSyncIdentityHash?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1eb22e86u, 0x4c86u, 0x41f0u, 0x9f9fc251e9fda6c3uL)
    }
}

interface IContactAggregationContactImpl {
    fun Delete(): Int
    fun Save(): Int
    fun MoveToAggregate(pAggregateId: COpaquePointer?): Int
    fun Unlink(): Int
    fun get_AccountId(ppAccountId: COpaquePointer?): Int
    fun put_AccountId(pAccountId: COpaquePointer?): Int
    fun get_AggregateId(ppAggregateId: COpaquePointer?): Int
    fun get_Id(ppItemId: COpaquePointer?): Int
    fun get_IsMe(pIsMe: COpaquePointer?): Int
    fun get_IsExternal(pIsExternal: COpaquePointer?): Int
    fun get_NetworkSourceId(pNetworkSourceId: COpaquePointer?): Int
    fun put_NetworkSourceId(networkSourceId: UInt): Int
    fun get_NetworkSourceIdString(ppNetworkSourceId: COpaquePointer?): Int
    fun put_NetworkSourceIdString(pNetworkSourceId: COpaquePointer?): Int
    fun get_RemoteObjectId(ppRemoteObjectId: COpaquePointer?): Int
    fun put_RemoteObjectId(pRemoteObjectId: COpaquePointer?): Int
    fun get_SyncIdentityHash(ppSyncIdentityHash: COpaquePointer?): Int
    fun put_SyncIdentityHash(pSyncIdentityHash: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1eb22e86u, 0x4c86u, 0x41f0u, 0x9f9fc251e9fda6c3uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1eb22e86u, 0x4c86u, 0x41f0u, 0x9f9fc251e9fda6c3uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).MoveToAggregate(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).Unlink() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).get_AccountId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).put_AccountId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).get_AggregateId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).get_IsMe(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).get_IsExternal(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).get_NetworkSourceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IContactAggregationContactImpl).put_NetworkSourceId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).get_NetworkSourceIdString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).put_NetworkSourceIdString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).get_RemoteObjectId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).put_RemoteObjectId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).get_SyncIdentityHash(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactImpl).put_SyncIdentityHash(a0) } },
            ))
        }
    }
}

private fun abiIContactAggregationContactCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContactCollection_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContactCollection_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIContactAggregationContactCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationContactCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IContactAggregationContactCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindFirst(ppItem: CPointer<*>?): Int = checkHresult(abiIContactAggregationContactCollection_3(ptr, ppItem))
    fun FindFirst(ppItem: CValuesRef<*>?): Int = memScoped { FindFirst(ppItem?.getPointer(this)) }
    fun FindNext(ppItem: CPointer<*>?): Int = checkHresult(abiIContactAggregationContactCollection_4(ptr, ppItem))
    fun FindNext(ppItem: CValuesRef<*>?): Int = memScoped { FindNext(ppItem?.getPointer(this)) }
    fun FindFirstByIdentityHash(pSourceType: CPointer<*>?, pAccountId: CPointer<*>?, pIdentityHash: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiIContactAggregationContactCollection_5(ptr, pSourceType, pAccountId, pIdentityHash, ppItem))
    fun FindFirstByIdentityHash(pSourceType: CValuesRef<*>?, pAccountId: CValuesRef<*>?, pIdentityHash: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { FindFirstByIdentityHash(pSourceType?.getPointer(this), pAccountId?.getPointer(this), pIdentityHash?.getPointer(this), ppItem?.getPointer(this)) }
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiIContactAggregationContactCollection_6(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }
    fun FindFirstByRemoteId(pSourceType: CPointer<*>?, pAccountId: CPointer<*>?, pRemoteObjectId: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiIContactAggregationContactCollection_7(ptr, pSourceType, pAccountId, pRemoteObjectId, ppItem))
    fun FindFirstByRemoteId(pSourceType: CValuesRef<*>?, pAccountId: CValuesRef<*>?, pRemoteObjectId: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { FindFirstByRemoteId(pSourceType?.getPointer(this), pAccountId?.getPointer(this), pRemoteObjectId?.getPointer(this), ppItem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x826e66fau, 0x81deu, 0x43cau, 0xa6fb8c785cd996c6uL)
    }
}

interface IContactAggregationContactCollectionImpl {
    fun FindFirst(ppItem: COpaquePointer?): Int
    fun FindNext(ppItem: COpaquePointer?): Int
    fun FindFirstByIdentityHash(pSourceType: COpaquePointer?, pAccountId: COpaquePointer?, pIdentityHash: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun get_Count(pCount: COpaquePointer?): Int
    fun FindFirstByRemoteId(pSourceType: COpaquePointer?, pAccountId: COpaquePointer?, pRemoteObjectId: COpaquePointer?, ppItem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x826e66fau, 0x81deu, 0x43cau, 0xa6fb8c785cd996c6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x826e66fau, 0x81deu, 0x43cau, 0xa6fb8c785cd996c6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactCollectionImpl).FindFirst(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactCollectionImpl).FindNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactCollectionImpl).FindFirstByIdentityHash(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactCollectionImpl).get_Count(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IContactAggregationContactCollectionImpl).FindFirstByRemoteId(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIContactAggregationGroup_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationGroup_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationGroup_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationGroup_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationGroup_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationGroup_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationGroup_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationGroup_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationGroup_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationGroup_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactAggregationGroup(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Delete(): Int = checkHresult(abiIContactAggregationGroup_3(ptr))
    fun Save(): Int = checkHresult(abiIContactAggregationGroup_4(ptr))
    fun Add(pAggregateId: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroup_5(ptr, pAggregateId))
    fun Add(pAggregateId: CValuesRef<*>?): Int = memScoped { Add(pAggregateId?.getPointer(this)) }
    fun Remove(pAggregateId: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroup_6(ptr, pAggregateId))
    fun Remove(pAggregateId: CValuesRef<*>?): Int = memScoped { Remove(pAggregateId?.getPointer(this)) }
    fun get_Members(ppAggregateContactCollection: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroup_7(ptr, ppAggregateContactCollection))
    fun get_Members(ppAggregateContactCollection: CValuesRef<*>?): Int = memScoped { get_Members(ppAggregateContactCollection?.getPointer(this)) }
    fun get_GlobalObjectId(pGlobalObjectId: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroup_8(ptr, pGlobalObjectId))
    fun get_GlobalObjectId(pGlobalObjectId: CValuesRef<*>?): Int = memScoped { get_GlobalObjectId(pGlobalObjectId?.getPointer(this)) }
    fun put_GlobalObjectId(pGlobalObjectId: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroup_9(ptr, pGlobalObjectId))
    fun put_GlobalObjectId(pGlobalObjectId: CValuesRef<*>?): Int = memScoped { put_GlobalObjectId(pGlobalObjectId?.getPointer(this)) }
    fun get_Id(ppItemId: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroup_10(ptr, ppItemId))
    fun get_Id(ppItemId: CValuesRef<*>?): Int = memScoped { get_Id(ppItemId?.getPointer(this)) }
    fun get_Name(ppName: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroup_11(ptr, ppName))
    fun get_Name(ppName: CValuesRef<*>?): Int = memScoped { get_Name(ppName?.getPointer(this)) }
    fun put_Name(pName: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroup_12(ptr, pName))
    fun put_Name(pName: CValuesRef<*>?): Int = memScoped { put_Name(pName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc93c545fu, 0x1284u, 0x499bu, 0x96af07372af473e0uL)
    }
}

interface IContactAggregationGroupImpl {
    fun Delete(): Int
    fun Save(): Int
    fun Add(pAggregateId: COpaquePointer?): Int
    fun Remove(pAggregateId: COpaquePointer?): Int
    fun get_Members(ppAggregateContactCollection: COpaquePointer?): Int
    fun get_GlobalObjectId(pGlobalObjectId: COpaquePointer?): Int
    fun put_GlobalObjectId(pGlobalObjectId: COpaquePointer?): Int
    fun get_Id(ppItemId: COpaquePointer?): Int
    fun get_Name(ppName: COpaquePointer?): Int
    fun put_Name(pName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc93c545fu, 0x1284u, 0x499bu, 0x96af07372af473e0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc93c545fu, 0x1284u, 0x499bu, 0x96af07372af473e0uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupImpl).Add(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupImpl).Remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupImpl).get_Members(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupImpl).get_GlobalObjectId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupImpl).put_GlobalObjectId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupImpl).get_Name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupImpl).put_Name(a0) } },
            ))
        }
    }
}

private fun abiIContactAggregationGroupCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationGroupCollection_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAggregationGroupCollection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationGroupCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactAggregationGroupCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindFirst(ppGroup: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroupCollection_3(ptr, ppGroup))
    fun FindFirst(ppGroup: CValuesRef<*>?): Int = memScoped { FindFirst(ppGroup?.getPointer(this)) }
    fun FindFirstByGlobalObjectId(pGlobalObjectId: CPointer<*>?, ppGroup: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroupCollection_4(ptr, pGlobalObjectId, ppGroup))
    fun FindFirstByGlobalObjectId(pGlobalObjectId: CValuesRef<*>?, ppGroup: CValuesRef<*>?): Int = memScoped { FindFirstByGlobalObjectId(pGlobalObjectId?.getPointer(this), ppGroup?.getPointer(this)) }
    fun FindNext(ppGroup: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroupCollection_5(ptr, ppGroup))
    fun FindNext(ppGroup: CValuesRef<*>?): Int = memScoped { FindNext(ppGroup?.getPointer(this)) }
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiIContactAggregationGroupCollection_6(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20a19a9cu, 0xd2f3u, 0x4b83u, 0x9143beffd2cc226duL)
    }
}

interface IContactAggregationGroupCollectionImpl {
    fun FindFirst(ppGroup: COpaquePointer?): Int
    fun FindFirstByGlobalObjectId(pGlobalObjectId: COpaquePointer?, ppGroup: COpaquePointer?): Int
    fun FindNext(ppGroup: COpaquePointer?): Int
    fun get_Count(pCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x20a19a9cu, 0xd2f3u, 0x4b83u, 0x9143beffd2cc226duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x20a19a9cu, 0xd2f3u, 0x4b83u, 0x9143beffd2cc226duL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupCollectionImpl).FindFirst(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupCollectionImpl).FindFirstByGlobalObjectId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupCollectionImpl).FindNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationGroupCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIContactAggregationLink_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationLink_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationLink_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_9(self: COpaquePointer?, a0: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactAggregationLink_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLink_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactAggregationLink(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Delete(): Int = checkHresult(abiIContactAggregationLink_3(ptr))
    fun Save(): Int = checkHresult(abiIContactAggregationLink_4(ptr))
    fun get_AccountId(ppAccountId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_5(ptr, ppAccountId))
    fun get_AccountId(ppAccountId: CValuesRef<*>?): Int = memScoped { get_AccountId(ppAccountId?.getPointer(this)) }
    fun put_AccountId(pAccountId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_6(ptr, pAccountId))
    fun put_AccountId(pAccountId: CValuesRef<*>?): Int = memScoped { put_AccountId(pAccountId?.getPointer(this)) }
    fun get_Id(ppItemId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_7(ptr, ppItemId))
    fun get_Id(ppItemId: CValuesRef<*>?): Int = memScoped { get_Id(ppItemId?.getPointer(this)) }
    fun get_IsLinkResolved(pIsLinkResolved: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_8(ptr, pIsLinkResolved))
    fun get_IsLinkResolved(pIsLinkResolved: CValuesRef<*>?): Int = memScoped { get_IsLinkResolved(pIsLinkResolved?.getPointer(this)) }
    fun put_IsLinkResolved(isLinkResolved: Int): Int = checkHresult(abiIContactAggregationLink_9(ptr, isLinkResolved))
    fun get_NetworkSourceIdString(ppNetworkSourceId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_10(ptr, ppNetworkSourceId))
    fun get_NetworkSourceIdString(ppNetworkSourceId: CValuesRef<*>?): Int = memScoped { get_NetworkSourceIdString(ppNetworkSourceId?.getPointer(this)) }
    fun put_NetworkSourceIdString(pNetworkSourceId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_11(ptr, pNetworkSourceId))
    fun put_NetworkSourceIdString(pNetworkSourceId: CValuesRef<*>?): Int = memScoped { put_NetworkSourceIdString(pNetworkSourceId?.getPointer(this)) }
    fun get_RemoteObjectId(ppRemoteObjectId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_12(ptr, ppRemoteObjectId))
    fun get_RemoteObjectId(ppRemoteObjectId: CValuesRef<*>?): Int = memScoped { get_RemoteObjectId(ppRemoteObjectId?.getPointer(this)) }
    fun put_RemoteObjectId(pRemoteObjectId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_13(ptr, pRemoteObjectId))
    fun put_RemoteObjectId(pRemoteObjectId: CValuesRef<*>?): Int = memScoped { put_RemoteObjectId(pRemoteObjectId?.getPointer(this)) }
    fun get_ServerPerson(ppServerPersonId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_14(ptr, ppServerPersonId))
    fun get_ServerPerson(ppServerPersonId: CValuesRef<*>?): Int = memScoped { get_ServerPerson(ppServerPersonId?.getPointer(this)) }
    fun put_ServerPerson(pServerPersonId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_15(ptr, pServerPersonId))
    fun put_ServerPerson(pServerPersonId: CValuesRef<*>?): Int = memScoped { put_ServerPerson(pServerPersonId?.getPointer(this)) }
    fun get_ServerPersonBaseline(ppServerPersonId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_16(ptr, ppServerPersonId))
    fun get_ServerPersonBaseline(ppServerPersonId: CValuesRef<*>?): Int = memScoped { get_ServerPersonBaseline(ppServerPersonId?.getPointer(this)) }
    fun put_ServerPersonBaseline(pServerPersonId: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_17(ptr, pServerPersonId))
    fun put_ServerPersonBaseline(pServerPersonId: CValuesRef<*>?): Int = memScoped { put_ServerPersonBaseline(pServerPersonId?.getPointer(this)) }
    fun get_SyncIdentityHash(ppSyncIdentityHash: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_18(ptr, ppSyncIdentityHash))
    fun get_SyncIdentityHash(ppSyncIdentityHash: CValuesRef<*>?): Int = memScoped { get_SyncIdentityHash(ppSyncIdentityHash?.getPointer(this)) }
    fun put_SyncIdentityHash(pSyncIdentityHash: CPointer<*>?): Int = checkHresult(abiIContactAggregationLink_19(ptr, pSyncIdentityHash))
    fun put_SyncIdentityHash(pSyncIdentityHash: CValuesRef<*>?): Int = memScoped { put_SyncIdentityHash(pSyncIdentityHash?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6813323u, 0xa183u, 0x4654u, 0x862779b30de3a0ecuL)
    }
}

interface IContactAggregationLinkImpl {
    fun Delete(): Int
    fun Save(): Int
    fun get_AccountId(ppAccountId: COpaquePointer?): Int
    fun put_AccountId(pAccountId: COpaquePointer?): Int
    fun get_Id(ppItemId: COpaquePointer?): Int
    fun get_IsLinkResolved(pIsLinkResolved: COpaquePointer?): Int
    fun put_IsLinkResolved(isLinkResolved: Int): Int
    fun get_NetworkSourceIdString(ppNetworkSourceId: COpaquePointer?): Int
    fun put_NetworkSourceIdString(pNetworkSourceId: COpaquePointer?): Int
    fun get_RemoteObjectId(ppRemoteObjectId: COpaquePointer?): Int
    fun put_RemoteObjectId(pRemoteObjectId: COpaquePointer?): Int
    fun get_ServerPerson(ppServerPersonId: COpaquePointer?): Int
    fun put_ServerPerson(pServerPersonId: COpaquePointer?): Int
    fun get_ServerPersonBaseline(ppServerPersonId: COpaquePointer?): Int
    fun put_ServerPersonBaseline(pServerPersonId: COpaquePointer?): Int
    fun get_SyncIdentityHash(ppSyncIdentityHash: COpaquePointer?): Int
    fun put_SyncIdentityHash(pSyncIdentityHash: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6813323u, 0xa183u, 0x4654u, 0x862779b30de3a0ecuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb6813323u, 0xa183u, 0x4654u, 0x862779b30de3a0ecuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).get_AccountId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).put_AccountId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).get_IsLinkResolved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IContactAggregationLinkImpl).put_IsLinkResolved(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).get_NetworkSourceIdString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).put_NetworkSourceIdString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).get_RemoteObjectId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).put_RemoteObjectId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).get_ServerPerson(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).put_ServerPerson(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).get_ServerPersonBaseline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).put_ServerPersonBaseline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).get_SyncIdentityHash(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkImpl).put_SyncIdentityHash(a0) } },
            ))
        }
    }
}

private fun abiIContactAggregationLinkCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLinkCollection_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIContactAggregationLinkCollection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationLinkCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactAggregationLinkCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindFirst(ppServerContactLink: CPointer<*>?): Int = checkHresult(abiIContactAggregationLinkCollection_3(ptr, ppServerContactLink))
    fun FindFirst(ppServerContactLink: CValuesRef<*>?): Int = memScoped { FindFirst(ppServerContactLink?.getPointer(this)) }
    fun FindFirstByRemoteId(pSourceType: CPointer<*>?, pAccountId: CPointer<*>?, pRemoteId: CPointer<*>?, ppServerContactLink: CPointer<*>?): Int = checkHresult(abiIContactAggregationLinkCollection_4(ptr, pSourceType, pAccountId, pRemoteId, ppServerContactLink))
    fun FindFirstByRemoteId(pSourceType: CValuesRef<*>?, pAccountId: CValuesRef<*>?, pRemoteId: CValuesRef<*>?, ppServerContactLink: CValuesRef<*>?): Int = memScoped { FindFirstByRemoteId(pSourceType?.getPointer(this), pAccountId?.getPointer(this), pRemoteId?.getPointer(this), ppServerContactLink?.getPointer(this)) }
    fun FindNext(ppServerContactLink: CPointer<*>?): Int = checkHresult(abiIContactAggregationLinkCollection_5(ptr, ppServerContactLink))
    fun FindNext(ppServerContactLink: CValuesRef<*>?): Int = memScoped { FindNext(ppServerContactLink?.getPointer(this)) }
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiIContactAggregationLinkCollection_6(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8bc0e93u, 0xfb55u, 0x4f28u, 0xb9fab1c274153292uL)
    }
}

interface IContactAggregationLinkCollectionImpl {
    fun FindFirst(ppServerContactLink: COpaquePointer?): Int
    fun FindFirstByRemoteId(pSourceType: COpaquePointer?, pAccountId: COpaquePointer?, pRemoteId: COpaquePointer?, ppServerContactLink: COpaquePointer?): Int
    fun FindNext(ppServerContactLink: COpaquePointer?): Int
    fun get_Count(pCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf8bc0e93u, 0xfb55u, 0x4f28u, 0xb9fab1c274153292uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf8bc0e93u, 0xfb55u, 0x4f28u, 0xb9fab1c274153292uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkCollectionImpl).FindFirst(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkCollectionImpl).FindFirstByRemoteId(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkCollectionImpl).FindNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationLinkCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIContactAggregationManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAggregationManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIContactAggregationManager_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationManager_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAggregationManager_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAggregationManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAggregationManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAggregationManager_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIContactAggregationManager_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIContactAggregationManager_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIContactAggregationManager_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationManager_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IContactAggregationManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetVersionInfo(plMajorVersion: CPointer<*>?, plMinorVersion: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_3(ptr, plMajorVersion, plMinorVersion))
    fun GetVersionInfo(plMajorVersion: CValuesRef<*>?, plMinorVersion: CValuesRef<*>?): Int = memScoped { GetVersionInfo(plMajorVersion?.getPointer(this), plMinorVersion?.getPointer(this)) }
    fun CreateOrOpenGroup(pGroupName: CPointer<*>?, options: Int, pCreatedGroup: CPointer<*>?, ppGroup: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_4(ptr, pGroupName, options, pCreatedGroup, ppGroup))
    fun CreateOrOpenGroup(pGroupName: CValuesRef<*>?, options: Int, pCreatedGroup: CValuesRef<*>?, ppGroup: CValuesRef<*>?): Int = memScoped { CreateOrOpenGroup(pGroupName?.getPointer(this), options, pCreatedGroup?.getPointer(this), ppGroup?.getPointer(this)) }
    fun CreateExternalContact(ppItem: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_5(ptr, ppItem))
    fun CreateExternalContact(ppItem: CValuesRef<*>?): Int = memScoped { CreateExternalContact(ppItem?.getPointer(this)) }
    fun CreateServerPerson(ppServerPerson: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_6(ptr, ppServerPerson))
    fun CreateServerPerson(ppServerPerson: CValuesRef<*>?): Int = memScoped { CreateServerPerson(ppServerPerson?.getPointer(this)) }
    fun CreateServerContactLink(ppServerContactLink: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_7(ptr, ppServerContactLink))
    fun CreateServerContactLink(ppServerContactLink: CValuesRef<*>?): Int = memScoped { CreateServerContactLink(ppServerContactLink?.getPointer(this)) }
    fun Flush(): Int = checkHresult(abiIContactAggregationManager_8(ptr))
    fun OpenAggregateContact(pItemId: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_9(ptr, pItemId, ppItem))
    fun OpenAggregateContact(pItemId: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { OpenAggregateContact(pItemId?.getPointer(this), ppItem?.getPointer(this)) }
    fun OpenContact(pItemId: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_10(ptr, pItemId, ppItem))
    fun OpenContact(pItemId: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { OpenContact(pItemId?.getPointer(this), ppItem?.getPointer(this)) }
    fun OpenServerContactLink(pItemId: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_11(ptr, pItemId, ppItem))
    fun OpenServerContactLink(pItemId: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { OpenServerContactLink(pItemId?.getPointer(this), ppItem?.getPointer(this)) }
    fun OpenServerPerson(pItemId: CPointer<*>?, ppItem: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_12(ptr, pItemId, ppItem))
    fun OpenServerPerson(pItemId: CValuesRef<*>?, ppItem: CValuesRef<*>?): Int = memScoped { OpenServerPerson(pItemId?.getPointer(this), ppItem?.getPointer(this)) }
    fun get_Contacts(options: Int, ppItems: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_13(ptr, options, ppItems))
    fun get_Contacts(options: Int, ppItems: CValuesRef<*>?): Int = memScoped { get_Contacts(options, ppItems?.getPointer(this)) }
    fun get_AggregateContacts(options: Int, ppAggregates: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_14(ptr, options, ppAggregates))
    fun get_AggregateContacts(options: Int, ppAggregates: CValuesRef<*>?): Int = memScoped { get_AggregateContacts(options, ppAggregates?.getPointer(this)) }
    fun get_Groups(options: Int, ppGroups: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_15(ptr, options, ppGroups))
    fun get_Groups(options: Int, ppGroups: CValuesRef<*>?): Int = memScoped { get_Groups(options, ppGroups?.getPointer(this)) }
    fun get_ServerPersons(ppServerPersonCollection: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_16(ptr, ppServerPersonCollection))
    fun get_ServerPersons(ppServerPersonCollection: CValuesRef<*>?): Int = memScoped { get_ServerPersons(ppServerPersonCollection?.getPointer(this)) }
    fun get_ServerContactLinks(pPersonItemId: CPointer<*>?, ppServerContactLinkCollection: CPointer<*>?): Int = checkHresult(abiIContactAggregationManager_17(ptr, pPersonItemId, ppServerContactLinkCollection))
    fun get_ServerContactLinks(pPersonItemId: CValuesRef<*>?, ppServerContactLinkCollection: CValuesRef<*>?): Int = memScoped { get_ServerContactLinks(pPersonItemId?.getPointer(this), ppServerContactLinkCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d865989u, 0x4b1fu, 0x4b60u, 0x8f34c2ad468b2b50uL)
    }
}

interface IContactAggregationManagerImpl {
    fun GetVersionInfo(plMajorVersion: COpaquePointer?, plMinorVersion: COpaquePointer?): Int
    fun CreateOrOpenGroup(pGroupName: COpaquePointer?, options: Int, pCreatedGroup: COpaquePointer?, ppGroup: COpaquePointer?): Int
    fun CreateExternalContact(ppItem: COpaquePointer?): Int
    fun CreateServerPerson(ppServerPerson: COpaquePointer?): Int
    fun CreateServerContactLink(ppServerContactLink: COpaquePointer?): Int
    fun Flush(): Int
    fun OpenAggregateContact(pItemId: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun OpenContact(pItemId: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun OpenServerContactLink(pItemId: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun OpenServerPerson(pItemId: COpaquePointer?, ppItem: COpaquePointer?): Int
    fun get_Contacts(options: Int, ppItems: COpaquePointer?): Int
    fun get_AggregateContacts(options: Int, ppAggregates: COpaquePointer?): Int
    fun get_Groups(options: Int, ppGroups: COpaquePointer?): Int
    fun get_ServerPersons(ppServerPersonCollection: COpaquePointer?): Int
    fun get_ServerContactLinks(pPersonItemId: COpaquePointer?, ppServerContactLinkCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1d865989u, 0x4b1fu, 0x4b60u, 0x8f34c2ad468b2b50uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1d865989u, 0x4b1fu, 0x4b60u, 0x8f34c2ad468b2b50uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).GetVersionInfo(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).CreateOrOpenGroup(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).CreateExternalContact(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).CreateServerPerson(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).CreateServerContactLink(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).Flush() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).OpenAggregateContact(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).OpenContact(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).OpenServerContactLink(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).OpenServerPerson(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).get_Contacts(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).get_AggregateContacts(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).get_Groups(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).get_ServerPersons(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationManagerImpl).get_ServerContactLinks(a0, a1) } },
            ))
        }
    }
}

private fun abiIContactAggregationServerPerson_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationServerPerson_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactAggregationServerPerson_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_12(self: COpaquePointer?, a0: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactAggregationServerPerson_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_14(self: COpaquePointer?, a0: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIContactAggregationServerPerson_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_21(self: COpaquePointer?, a0: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIContactAggregationServerPerson_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPerson_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactAggregationServerPerson(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Delete(): Int = checkHresult(abiIContactAggregationServerPerson_3(ptr))
    fun Save(): Int = checkHresult(abiIContactAggregationServerPerson_4(ptr))
    fun get_AggregateId(ppAggregateId: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_5(ptr, ppAggregateId))
    fun get_AggregateId(ppAggregateId: CValuesRef<*>?): Int = memScoped { get_AggregateId(ppAggregateId?.getPointer(this)) }
    fun put_AggregateId(pAggregateId: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_6(ptr, pAggregateId))
    fun put_AggregateId(pAggregateId: CValuesRef<*>?): Int = memScoped { put_AggregateId(pAggregateId?.getPointer(this)) }
    fun get_AntiLink(ppAntiLink: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_7(ptr, ppAntiLink))
    fun get_AntiLink(ppAntiLink: CValuesRef<*>?): Int = memScoped { get_AntiLink(ppAntiLink?.getPointer(this)) }
    fun put_AntiLink(pAntiLink: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_8(ptr, pAntiLink))
    fun put_AntiLink(pAntiLink: CValuesRef<*>?): Int = memScoped { put_AntiLink(pAntiLink?.getPointer(this)) }
    fun get_AntiLinkBaseline(ppAntiLink: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_9(ptr, ppAntiLink))
    fun get_AntiLinkBaseline(ppAntiLink: CValuesRef<*>?): Int = memScoped { get_AntiLinkBaseline(ppAntiLink?.getPointer(this)) }
    fun put_AntiLinkBaseline(pAntiLink: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_10(ptr, pAntiLink))
    fun put_AntiLinkBaseline(pAntiLink: CValuesRef<*>?): Int = memScoped { put_AntiLinkBaseline(pAntiLink?.getPointer(this)) }
    fun get_FavoriteOrder(pFavoriteOrder: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_11(ptr, pFavoriteOrder))
    fun get_FavoriteOrder(pFavoriteOrder: CValuesRef<*>?): Int = memScoped { get_FavoriteOrder(pFavoriteOrder?.getPointer(this)) }
    fun put_FavoriteOrder(favoriteOrder: UInt): Int = checkHresult(abiIContactAggregationServerPerson_12(ptr, favoriteOrder))
    fun get_FavoriteOrderBaseline(pFavoriteOrder: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_13(ptr, pFavoriteOrder))
    fun get_FavoriteOrderBaseline(pFavoriteOrder: CValuesRef<*>?): Int = memScoped { get_FavoriteOrderBaseline(pFavoriteOrder?.getPointer(this)) }
    fun put_FavoriteOrderBaseline(favoriteOrder: UInt): Int = checkHresult(abiIContactAggregationServerPerson_14(ptr, favoriteOrder))
    fun get_Groups(pGroups: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_15(ptr, pGroups))
    fun get_Groups(pGroups: CValuesRef<*>?): Int = memScoped { get_Groups(pGroups?.getPointer(this)) }
    fun put_Groups(pGroups: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_16(ptr, pGroups))
    fun put_Groups(pGroups: CValuesRef<*>?): Int = memScoped { put_Groups(pGroups?.getPointer(this)) }
    fun get_GroupsBaseline(ppGroups: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_17(ptr, ppGroups))
    fun get_GroupsBaseline(ppGroups: CValuesRef<*>?): Int = memScoped { get_GroupsBaseline(ppGroups?.getPointer(this)) }
    fun put_GroupsBaseline(pGroups: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_18(ptr, pGroups))
    fun put_GroupsBaseline(pGroups: CValuesRef<*>?): Int = memScoped { put_GroupsBaseline(pGroups?.getPointer(this)) }
    fun get_Id(ppId: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_19(ptr, ppId))
    fun get_Id(ppId: CValuesRef<*>?): Int = memScoped { get_Id(ppId?.getPointer(this)) }
    fun get_IsTombstone(pIsTombstone: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_20(ptr, pIsTombstone))
    fun get_IsTombstone(pIsTombstone: CValuesRef<*>?): Int = memScoped { get_IsTombstone(pIsTombstone?.getPointer(this)) }
    fun put_IsTombstone(isTombstone: Int): Int = checkHresult(abiIContactAggregationServerPerson_21(ptr, isTombstone))
    fun get_LinkedAggregateId(ppLinkedAggregateId: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_22(ptr, ppLinkedAggregateId))
    fun get_LinkedAggregateId(ppLinkedAggregateId: CValuesRef<*>?): Int = memScoped { get_LinkedAggregateId(ppLinkedAggregateId?.getPointer(this)) }
    fun put_LinkedAggregateId(pLinkedAggregateId: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_23(ptr, pLinkedAggregateId))
    fun put_LinkedAggregateId(pLinkedAggregateId: CValuesRef<*>?): Int = memScoped { put_LinkedAggregateId(pLinkedAggregateId?.getPointer(this)) }
    fun get_ObjectId(ppObjectId: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_24(ptr, ppObjectId))
    fun get_ObjectId(ppObjectId: CValuesRef<*>?): Int = memScoped { get_ObjectId(ppObjectId?.getPointer(this)) }
    fun put_ObjectId(pObjectId: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPerson_25(ptr, pObjectId))
    fun put_ObjectId(pObjectId: CValuesRef<*>?): Int = memScoped { put_ObjectId(pObjectId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fdc3d4bu, 0x1b82u, 0x4334u, 0x85c525184ee5a5f2uL)
    }
}

interface IContactAggregationServerPersonImpl {
    fun Delete(): Int
    fun Save(): Int
    fun get_AggregateId(ppAggregateId: COpaquePointer?): Int
    fun put_AggregateId(pAggregateId: COpaquePointer?): Int
    fun get_AntiLink(ppAntiLink: COpaquePointer?): Int
    fun put_AntiLink(pAntiLink: COpaquePointer?): Int
    fun get_AntiLinkBaseline(ppAntiLink: COpaquePointer?): Int
    fun put_AntiLinkBaseline(pAntiLink: COpaquePointer?): Int
    fun get_FavoriteOrder(pFavoriteOrder: COpaquePointer?): Int
    fun put_FavoriteOrder(favoriteOrder: UInt): Int
    fun get_FavoriteOrderBaseline(pFavoriteOrder: COpaquePointer?): Int
    fun put_FavoriteOrderBaseline(favoriteOrder: UInt): Int
    fun get_Groups(pGroups: COpaquePointer?): Int
    fun put_Groups(pGroups: COpaquePointer?): Int
    fun get_GroupsBaseline(ppGroups: COpaquePointer?): Int
    fun put_GroupsBaseline(pGroups: COpaquePointer?): Int
    fun get_Id(ppId: COpaquePointer?): Int
    fun get_IsTombstone(pIsTombstone: COpaquePointer?): Int
    fun put_IsTombstone(isTombstone: Int): Int
    fun get_LinkedAggregateId(ppLinkedAggregateId: COpaquePointer?): Int
    fun put_LinkedAggregateId(pLinkedAggregateId: COpaquePointer?): Int
    fun get_ObjectId(ppObjectId: COpaquePointer?): Int
    fun put_ObjectId(pObjectId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7fdc3d4bu, 0x1b82u, 0x4334u, 0x85c525184ee5a5f2uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7fdc3d4bu, 0x1b82u, 0x4334u, 0x85c525184ee5a5f2uL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).Delete() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).Save() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_AggregateId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).put_AggregateId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_AntiLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).put_AntiLink(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_AntiLinkBaseline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).put_AntiLinkBaseline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_FavoriteOrder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IContactAggregationServerPersonImpl).put_FavoriteOrder(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_FavoriteOrderBaseline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt -> implemented(self) { (it as IContactAggregationServerPersonImpl).put_FavoriteOrderBaseline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_Groups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).put_Groups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_GroupsBaseline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).put_GroupsBaseline(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_Id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_IsTombstone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IContactAggregationServerPersonImpl).put_IsTombstone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_LinkedAggregateId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).put_LinkedAggregateId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).get_ObjectId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonImpl).put_ObjectId(a0) } },
            ))
        }
    }
}

private fun abiIContactAggregationServerPersonCollection_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPersonCollection_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAggregationServerPersonCollection_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAggregationServerPersonCollection_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactAggregationServerPersonCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactAggregationServerPersonCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactAggregationServerPersonCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun FindFirst(ppServerPerson: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPersonCollection_3(ptr, ppServerPerson))
    fun FindFirst(ppServerPerson: CValuesRef<*>?): Int = memScoped { FindFirst(ppServerPerson?.getPointer(this)) }
    fun FindFirstByServerId(pServerId: CPointer<*>?, ppServerPerson: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPersonCollection_4(ptr, pServerId, ppServerPerson))
    fun FindFirstByServerId(pServerId: CValuesRef<*>?, ppServerPerson: CValuesRef<*>?): Int = memScoped { FindFirstByServerId(pServerId?.getPointer(this), ppServerPerson?.getPointer(this)) }
    fun FindFirstByAggregateId(pAggregateId: CPointer<*>?, ppServerPerson: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPersonCollection_5(ptr, pAggregateId, ppServerPerson))
    fun FindFirstByAggregateId(pAggregateId: CValuesRef<*>?, ppServerPerson: CValuesRef<*>?): Int = memScoped { FindFirstByAggregateId(pAggregateId?.getPointer(this), ppServerPerson?.getPointer(this)) }
    fun FindFirstByLinkedAggregateId(pAggregateId: CPointer<*>?, ppServerPerson: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPersonCollection_6(ptr, pAggregateId, ppServerPerson))
    fun FindFirstByLinkedAggregateId(pAggregateId: CValuesRef<*>?, ppServerPerson: CValuesRef<*>?): Int = memScoped { FindFirstByLinkedAggregateId(pAggregateId?.getPointer(this), ppServerPerson?.getPointer(this)) }
    fun FindNext(ppServerPerson: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPersonCollection_7(ptr, ppServerPerson))
    fun FindNext(ppServerPerson: CValuesRef<*>?): Int = memScoped { FindNext(ppServerPerson?.getPointer(this)) }
    fun get_Count(pCount: CPointer<*>?): Int = checkHresult(abiIContactAggregationServerPersonCollection_8(ptr, pCount))
    fun get_Count(pCount: CValuesRef<*>?): Int = memScoped { get_Count(pCount?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f730a4au, 0x6604u, 0x47b6u, 0xa987669ecf1e5751uL)
    }
}

interface IContactAggregationServerPersonCollectionImpl {
    fun FindFirst(ppServerPerson: COpaquePointer?): Int
    fun FindFirstByServerId(pServerId: COpaquePointer?, ppServerPerson: COpaquePointer?): Int
    fun FindFirstByAggregateId(pAggregateId: COpaquePointer?, ppServerPerson: COpaquePointer?): Int
    fun FindFirstByLinkedAggregateId(pAggregateId: COpaquePointer?, ppServerPerson: COpaquePointer?): Int
    fun FindNext(ppServerPerson: COpaquePointer?): Int
    fun get_Count(pCount: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4f730a4au, 0x6604u, 0x47b6u, 0xa987669ecf1e5751uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4f730a4au, 0x6604u, 0x47b6u, 0xa987669ecf1e5751uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonCollectionImpl).FindFirst(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonCollectionImpl).FindFirstByServerId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonCollectionImpl).FindFirstByAggregateId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonCollectionImpl).FindFirstByLinkedAggregateId(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonCollectionImpl).FindNext(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactAggregationServerPersonCollectionImpl).get_Count(a0) } },
            ))
        }
    }
}

private fun abiIContactCollection_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactCollection_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactCollection_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Reset(): Int = checkHresult(abiIContactCollection_3(ptr))
    fun Next(): Int = checkHresult(abiIContactCollection_4(ptr))
    fun GetCurrent(ppContact: CPointer<*>?): Int = checkHresult(abiIContactCollection_5(ptr, ppContact))
    fun GetCurrent(ppContact: CValuesRef<*>?): Int = memScoped { GetCurrent(ppContact?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6afa338u, 0xd779u, 0x11d9u, 0x8bdef66bad1e3f3auL)
    }
}

interface IContactCollectionImpl {
    fun Reset(): Int
    fun Next(): Int
    fun GetCurrent(ppContact: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb6afa338u, 0xd779u, 0x11d9u, 0x8bdef66bad1e3f3auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb6afa338u, 0xd779u, 0x11d9u, 0x8bdef66bad1e3f3auL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactCollectionImpl).Reset() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactCollectionImpl).Next() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactCollectionImpl).GetCurrent(a0) } },
            ))
        }
    }
}

private fun abiIContactManager_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactManager_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactManager_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIContactManager_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManager_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IContactManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Initialize(pszAppName: CPointer<*>?, pszAppVersion: CPointer<*>?): Int = checkHresult(abiIContactManager_3(ptr, pszAppName, pszAppVersion))
    fun Initialize(pszAppName: CValuesRef<*>?, pszAppVersion: CValuesRef<*>?): Int = memScoped { Initialize(pszAppName?.getPointer(this), pszAppVersion?.getPointer(this)) }
    fun Load(pszContactID: CPointer<*>?, ppContact: CPointer<*>?): Int = checkHresult(abiIContactManager_4(ptr, pszContactID, ppContact))
    fun Load(pszContactID: CValuesRef<*>?, ppContact: CValuesRef<*>?): Int = memScoped { Load(pszContactID?.getPointer(this), ppContact?.getPointer(this)) }
    fun MergeContactIDs(pszNewContactID: CPointer<*>?, pszOldContactID: CPointer<*>?): Int = checkHresult(abiIContactManager_5(ptr, pszNewContactID, pszOldContactID))
    fun MergeContactIDs(pszNewContactID: CValuesRef<*>?, pszOldContactID: CValuesRef<*>?): Int = memScoped { MergeContactIDs(pszNewContactID?.getPointer(this), pszOldContactID?.getPointer(this)) }
    fun GetMeContact(ppMeContact: CPointer<*>?): Int = checkHresult(abiIContactManager_6(ptr, ppMeContact))
    fun GetMeContact(ppMeContact: CValuesRef<*>?): Int = memScoped { GetMeContact(ppMeContact?.getPointer(this)) }
    fun SetMeContact(pMeContact: CPointer<*>?): Int = checkHresult(abiIContactManager_7(ptr, pMeContact))
    fun SetMeContact(pMeContact: CValuesRef<*>?): Int = memScoped { SetMeContact(pMeContact?.getPointer(this)) }
    fun GetContactCollection(ppContactCollection: CPointer<*>?): Int = checkHresult(abiIContactManager_8(ptr, ppContactCollection))
    fun GetContactCollection(ppContactCollection: CValuesRef<*>?): Int = memScoped { GetContactCollection(ppContactCollection?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad553d98u, 0xdeb1u, 0x474au, 0x8e17fc0c2075b738uL)
    }
}

interface IContactManagerImpl {
    fun Initialize(pszAppName: COpaquePointer?, pszAppVersion: COpaquePointer?): Int
    fun Load(pszContactID: COpaquePointer?, ppContact: COpaquePointer?): Int
    fun MergeContactIDs(pszNewContactID: COpaquePointer?, pszOldContactID: COpaquePointer?): Int
    fun GetMeContact(ppMeContact: COpaquePointer?): Int
    fun SetMeContact(pMeContact: COpaquePointer?): Int
    fun GetContactCollection(ppContactCollection: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xad553d98u, 0xdeb1u, 0x474au, 0x8e17fc0c2075b738uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xad553d98u, 0xdeb1u, 0x474au, 0x8e17fc0c2075b738uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactManagerImpl).Initialize(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactManagerImpl).Load(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IContactManagerImpl).MergeContactIDs(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactManagerImpl).GetMeContact(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactManagerImpl).SetMeContact(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactManagerImpl).GetContactCollection(a0) } },
            ))
        }
    }
}

private fun abiIContactProperties_3(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIContactProperties_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIContactProperties_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), address(a5))

private fun abiIContactProperties_6(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4))

private fun abiIContactProperties_7(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIContactProperties_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CValue<platform.windows.FILETIME>): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), byValue(a2.getPointer(this), sizeOf<platform.windows.FILETIME>())) }

private fun abiIContactProperties_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), address(a3))

private fun abiIContactProperties_10(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIContactProperties_11(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: Int, a3: CPointer<*>?, a4: UInt, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2, address(a3), a4.toInt(), address(a5))

private fun abiIContactProperties_12(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIContactProperties_13(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIContactProperties_14(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIContactProperties_15(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?, a3: UInt, a4: CPointer<*>?, a5: Int): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2), a3.toInt(), address(a4), a5)

open class IContactProperties(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetString(pszPropertyName: CPointer<*>?, dwFlags: UInt, pszValue: CPointer<*>?, cchValue: UInt, pdwcchPropertyValueRequired: CPointer<*>?): Int = checkHresult(abiIContactProperties_3(ptr, pszPropertyName, dwFlags, pszValue, cchValue, pdwcchPropertyValueRequired))
    fun GetString(pszPropertyName: CValuesRef<*>?, dwFlags: UInt, pszValue: CValuesRef<*>?, cchValue: UInt, pdwcchPropertyValueRequired: CValuesRef<*>?): Int = memScoped { GetString(pszPropertyName?.getPointer(this), dwFlags, pszValue?.getPointer(this), cchValue, pdwcchPropertyValueRequired?.getPointer(this)) }
    fun GetDate(pszPropertyName: CPointer<*>?, dwFlags: UInt, pftDateTime: CPointer<*>?): Int = checkHresult(abiIContactProperties_4(ptr, pszPropertyName, dwFlags, pftDateTime))
    fun GetDate(pszPropertyName: CValuesRef<*>?, dwFlags: UInt, pftDateTime: CValuesRef<*>?): Int = memScoped { GetDate(pszPropertyName?.getPointer(this), dwFlags, pftDateTime?.getPointer(this)) }
    fun GetBinary(pszPropertyName: CPointer<*>?, dwFlags: UInt, pszContentType: CPointer<*>?, cchContentType: UInt, pdwcchContentTypeRequired: CPointer<*>?, ppStream: CPointer<*>?): Int = checkHresult(abiIContactProperties_5(ptr, pszPropertyName, dwFlags, pszContentType, cchContentType, pdwcchContentTypeRequired, ppStream))
    fun GetBinary(pszPropertyName: CValuesRef<*>?, dwFlags: UInt, pszContentType: CValuesRef<*>?, cchContentType: UInt, pdwcchContentTypeRequired: CValuesRef<*>?, ppStream: CValuesRef<*>?): Int = memScoped { GetBinary(pszPropertyName?.getPointer(this), dwFlags, pszContentType?.getPointer(this), cchContentType, pdwcchContentTypeRequired?.getPointer(this), ppStream?.getPointer(this)) }
    fun GetLabels(pszArrayElementName: CPointer<*>?, dwFlags: UInt, pszLabels: CPointer<*>?, cchLabels: UInt, pdwcchLabelsRequired: CPointer<*>?): Int = checkHresult(abiIContactProperties_6(ptr, pszArrayElementName, dwFlags, pszLabels, cchLabels, pdwcchLabelsRequired))
    fun GetLabels(pszArrayElementName: CValuesRef<*>?, dwFlags: UInt, pszLabels: CValuesRef<*>?, cchLabels: UInt, pdwcchLabelsRequired: CValuesRef<*>?): Int = memScoped { GetLabels(pszArrayElementName?.getPointer(this), dwFlags, pszLabels?.getPointer(this), cchLabels, pdwcchLabelsRequired?.getPointer(this)) }
    fun SetString(pszPropertyName: CPointer<*>?, dwFlags: UInt, pszValue: CPointer<*>?): Int = checkHresult(abiIContactProperties_7(ptr, pszPropertyName, dwFlags, pszValue))
    fun SetString(pszPropertyName: CValuesRef<*>?, dwFlags: UInt, pszValue: CValuesRef<*>?): Int = memScoped { SetString(pszPropertyName?.getPointer(this), dwFlags, pszValue?.getPointer(this)) }
    fun SetDate(pszPropertyName: CPointer<*>?, dwFlags: UInt, ftDateTime: CValue<platform.windows.FILETIME>): Int = checkHresult(abiIContactProperties_8(ptr, pszPropertyName, dwFlags, ftDateTime))
    fun SetDate(pszPropertyName: CValuesRef<*>?, dwFlags: UInt, ftDateTime: CValue<platform.windows.FILETIME>): Int = memScoped { SetDate(pszPropertyName?.getPointer(this), dwFlags, ftDateTime) }
    fun SetBinary(pszPropertyName: CPointer<*>?, dwFlags: UInt, pszContentType: CPointer<*>?, pStream: CPointer<*>?): Int = checkHresult(abiIContactProperties_9(ptr, pszPropertyName, dwFlags, pszContentType, pStream))
    fun SetBinary(pszPropertyName: CValuesRef<*>?, dwFlags: UInt, pszContentType: CValuesRef<*>?, pStream: CValuesRef<*>?): Int = memScoped { SetBinary(pszPropertyName?.getPointer(this), dwFlags, pszContentType?.getPointer(this), pStream?.getPointer(this)) }
    fun SetLabels(pszArrayElementName: CPointer<*>?, dwFlags: UInt, dwLabelCount: UInt, ppszLabels: CPointer<*>?): Int = checkHresult(abiIContactProperties_10(ptr, pszArrayElementName, dwFlags, dwLabelCount, ppszLabels))
    fun SetLabels(pszArrayElementName: CValuesRef<*>?, dwFlags: UInt, dwLabelCount: UInt, ppszLabels: CValuesRef<*>?): Int = memScoped { SetLabels(pszArrayElementName?.getPointer(this), dwFlags, dwLabelCount, ppszLabels?.getPointer(this)) }
    fun CreateArrayNode(pszArrayName: CPointer<*>?, dwFlags: UInt, fAppend: Int, pszNewArrayElementName: CPointer<*>?, cchNewArrayElementName: UInt, pdwcchNewArrayElementNameRequired: CPointer<*>?): Int = checkHresult(abiIContactProperties_11(ptr, pszArrayName, dwFlags, fAppend, pszNewArrayElementName, cchNewArrayElementName, pdwcchNewArrayElementNameRequired))
    fun CreateArrayNode(pszArrayName: CValuesRef<*>?, dwFlags: UInt, fAppend: Int, pszNewArrayElementName: CValuesRef<*>?, cchNewArrayElementName: UInt, pdwcchNewArrayElementNameRequired: CValuesRef<*>?): Int = memScoped { CreateArrayNode(pszArrayName?.getPointer(this), dwFlags, fAppend, pszNewArrayElementName?.getPointer(this), cchNewArrayElementName, pdwcchNewArrayElementNameRequired?.getPointer(this)) }
    fun DeleteProperty(pszPropertyName: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIContactProperties_12(ptr, pszPropertyName, dwFlags))
    fun DeleteProperty(pszPropertyName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { DeleteProperty(pszPropertyName?.getPointer(this), dwFlags) }
    fun DeleteArrayNode(pszArrayElementName: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIContactProperties_13(ptr, pszArrayElementName, dwFlags))
    fun DeleteArrayNode(pszArrayElementName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { DeleteArrayNode(pszArrayElementName?.getPointer(this), dwFlags) }
    fun DeleteLabels(pszArrayElementName: CPointer<*>?, dwFlags: UInt): Int = checkHresult(abiIContactProperties_14(ptr, pszArrayElementName, dwFlags))
    fun DeleteLabels(pszArrayElementName: CValuesRef<*>?, dwFlags: UInt): Int = memScoped { DeleteLabels(pszArrayElementName?.getPointer(this), dwFlags) }
    fun GetPropertyCollection(ppPropertyCollection: CPointer<*>?, dwFlags: UInt, pszMultiValueName: CPointer<*>?, dwLabelCount: UInt, ppszLabels: CPointer<*>?, fAnyLabelMatches: Int): Int = checkHresult(abiIContactProperties_15(ptr, ppPropertyCollection, dwFlags, pszMultiValueName, dwLabelCount, ppszLabels, fAnyLabelMatches))
    fun GetPropertyCollection(ppPropertyCollection: CValuesRef<*>?, dwFlags: UInt, pszMultiValueName: CValuesRef<*>?, dwLabelCount: UInt, ppszLabels: CValuesRef<*>?, fAnyLabelMatches: Int): Int = memScoped { GetPropertyCollection(ppPropertyCollection?.getPointer(this), dwFlags, pszMultiValueName?.getPointer(this), dwLabelCount, ppszLabels?.getPointer(this), fAnyLabelMatches) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70dd27ddu, 0x5cbdu, 0x46e8u, 0xbef023b6b346288fuL)
    }
}

interface IContactPropertiesImpl {
    fun GetString(pszPropertyName: COpaquePointer?, dwFlags: UInt, pszValue: COpaquePointer?, cchValue: UInt, pdwcchPropertyValueRequired: COpaquePointer?): Int
    fun GetDate(pszPropertyName: COpaquePointer?, dwFlags: UInt, pftDateTime: COpaquePointer?): Int
    fun GetBinary(pszPropertyName: COpaquePointer?, dwFlags: UInt, pszContentType: COpaquePointer?, cchContentType: UInt, pdwcchContentTypeRequired: COpaquePointer?, ppStream: COpaquePointer?): Int
    fun GetLabels(pszArrayElementName: COpaquePointer?, dwFlags: UInt, pszLabels: COpaquePointer?, cchLabels: UInt, pdwcchLabelsRequired: COpaquePointer?): Int
    fun SetString(pszPropertyName: COpaquePointer?, dwFlags: UInt, pszValue: COpaquePointer?): Int
    fun SetBinary(pszPropertyName: COpaquePointer?, dwFlags: UInt, pszContentType: COpaquePointer?, pStream: COpaquePointer?): Int
    fun SetLabels(pszArrayElementName: COpaquePointer?, dwFlags: UInt, dwLabelCount: UInt, ppszLabels: COpaquePointer?): Int
    fun CreateArrayNode(pszArrayName: COpaquePointer?, dwFlags: UInt, fAppend: Int, pszNewArrayElementName: COpaquePointer?, cchNewArrayElementName: UInt, pdwcchNewArrayElementNameRequired: COpaquePointer?): Int
    fun DeleteProperty(pszPropertyName: COpaquePointer?, dwFlags: UInt): Int
    fun DeleteArrayNode(pszArrayElementName: COpaquePointer?, dwFlags: UInt): Int
    fun DeleteLabels(pszArrayElementName: COpaquePointer?, dwFlags: UInt): Int
    fun GetPropertyCollection(ppPropertyCollection: COpaquePointer?, dwFlags: UInt, pszMultiValueName: COpaquePointer?, dwLabelCount: UInt, ppszLabels: COpaquePointer?, fAnyLabelMatches: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70dd27ddu, 0x5cbdu, 0x46e8u, 0xbef023b6b346288fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70dd27ddu, 0x5cbdu, 0x46e8u, 0xbef023b6b346288fuL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IContactPropertiesImpl).GetString(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IContactPropertiesImpl).GetDate(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IContactPropertiesImpl).GetBinary(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IContactPropertiesImpl).GetLabels(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IContactPropertiesImpl).SetString(a0, a1, a2) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IContactPropertiesImpl).SetBinary(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IContactPropertiesImpl).SetLabels(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: Int, a3: COpaquePointer?, a4: UInt, a5: COpaquePointer? -> implemented(self) { (it as IContactPropertiesImpl).CreateArrayNode(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IContactPropertiesImpl).DeleteProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IContactPropertiesImpl).DeleteArrayNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt -> implemented(self) { (it as IContactPropertiesImpl).DeleteLabels(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer?, a3: UInt, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as IContactPropertiesImpl).GetPropertyCollection(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiIContactPropertyCollection_3(self: COpaquePointer?): Int = method(self, 3).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactPropertyCollection_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIContactPropertyCollection_5(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIContactPropertyCollection_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPropertyCollection_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPropertyCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIContactPropertyCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IContactPropertyCollection(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Reset(): Int = checkHresult(abiIContactPropertyCollection_3(ptr))
    fun Next(): Int = checkHresult(abiIContactPropertyCollection_4(ptr))
    fun GetPropertyName(pszPropertyName: CPointer<*>?, cchPropertyName: UInt, pdwcchPropertyNameRequired: CPointer<*>?): Int = checkHresult(abiIContactPropertyCollection_5(ptr, pszPropertyName, cchPropertyName, pdwcchPropertyNameRequired))
    fun GetPropertyName(pszPropertyName: CValuesRef<*>?, cchPropertyName: UInt, pdwcchPropertyNameRequired: CValuesRef<*>?): Int = memScoped { GetPropertyName(pszPropertyName?.getPointer(this), cchPropertyName, pdwcchPropertyNameRequired?.getPointer(this)) }
    fun GetPropertyType(pdwType: CPointer<*>?): Int = checkHresult(abiIContactPropertyCollection_6(ptr, pdwType))
    fun GetPropertyType(pdwType: CValuesRef<*>?): Int = memScoped { GetPropertyType(pdwType?.getPointer(this)) }
    fun GetPropertyVersion(pdwVersion: CPointer<*>?): Int = checkHresult(abiIContactPropertyCollection_7(ptr, pdwVersion))
    fun GetPropertyVersion(pdwVersion: CValuesRef<*>?): Int = memScoped { GetPropertyVersion(pdwVersion?.getPointer(this)) }
    fun GetPropertyModificationDate(pftModificationDate: CPointer<*>?): Int = checkHresult(abiIContactPropertyCollection_8(ptr, pftModificationDate))
    fun GetPropertyModificationDate(pftModificationDate: CValuesRef<*>?): Int = memScoped { GetPropertyModificationDate(pftModificationDate?.getPointer(this)) }
    fun GetPropertyArrayElementID(pszArrayElementID: CPointer<*>?, cchArrayElementID: UInt, pdwcchArrayElementIDRequired: CPointer<*>?): Int = checkHresult(abiIContactPropertyCollection_9(ptr, pszArrayElementID, cchArrayElementID, pdwcchArrayElementIDRequired))
    fun GetPropertyArrayElementID(pszArrayElementID: CValuesRef<*>?, cchArrayElementID: UInt, pdwcchArrayElementIDRequired: CValuesRef<*>?): Int = memScoped { GetPropertyArrayElementID(pszArrayElementID?.getPointer(this), cchArrayElementID, pdwcchArrayElementIDRequired?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffd3adf8u, 0xfa64u, 0x4328u, 0xb1b62e0db509cb3cuL)
    }
}

interface IContactPropertyCollectionImpl {
    fun Reset(): Int
    fun Next(): Int
    fun GetPropertyName(pszPropertyName: COpaquePointer?, cchPropertyName: UInt, pdwcchPropertyNameRequired: COpaquePointer?): Int
    fun GetPropertyType(pdwType: COpaquePointer?): Int
    fun GetPropertyVersion(pdwVersion: COpaquePointer?): Int
    fun GetPropertyModificationDate(pftModificationDate: COpaquePointer?): Int
    fun GetPropertyArrayElementID(pszArrayElementID: COpaquePointer?, cchArrayElementID: UInt, pdwcchArrayElementIDRequired: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xffd3adf8u, 0xfa64u, 0x4328u, 0xb1b62e0db509cb3cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xffd3adf8u, 0xfa64u, 0x4328u, 0xb1b62e0db509cb3cuL)), listOf(
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactPropertyCollectionImpl).Reset() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IContactPropertyCollectionImpl).Next() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IContactPropertyCollectionImpl).GetPropertyName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactPropertyCollectionImpl).GetPropertyType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactPropertyCollectionImpl).GetPropertyVersion(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IContactPropertyCollectionImpl).GetPropertyModificationDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IContactPropertyCollectionImpl).GetPropertyArrayElementID(a0, a1, a2) } },
            ))
        }
    }
}

