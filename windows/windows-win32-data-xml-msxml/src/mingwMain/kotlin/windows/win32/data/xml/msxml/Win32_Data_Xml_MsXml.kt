@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.data.xml.msxml

import kotlinx.cinterop.*
import windows.runtime.*

const val E_XML_NOTWF: Int = -1072897501

const val E_XML_NODTD: Int = -1072897500

const val E_XML_INVALID: Int = -1072897499

const val E_XML_BUFFERTOOSMALL: Int = -1072897498

const val XHR_PROP_ONDATA_ALWAYS: UInt = 0x0u

const val XHR_PROP_ONDATA_NEVER: ULong = 0xffffffffffffffffuL

const val DISPID_XOBJ_MIN: UInt = 0x10000u

const val DISPID_XOBJ_MAX: UInt = 0x1ffffu

const val DISPID_XOBJ_BASE: UInt = 0x10000u

const val DISPID_XMLELEMENTCOLLECTION: UInt = 0x10000u

const val DISPID_XMLELEMENTCOLLECTION_LENGTH: UInt = 0x10001u

const val DISPID_XMLELEMENTCOLLECTION_NEWENUM: Int = -4

const val DISPID_XMLELEMENTCOLLECTION_ITEM: UInt = 0x10003u

const val DISPID_XMLDOCUMENT: UInt = 0x10064u

const val DISPID_XMLDOCUMENT_ROOT: UInt = 0x10065u

const val DISPID_XMLDOCUMENT_FILESIZE: UInt = 0x10066u

const val DISPID_XMLDOCUMENT_FILEMODIFIEDDATE: UInt = 0x10067u

const val DISPID_XMLDOCUMENT_FILEUPDATEDDATE: UInt = 0x10068u

const val DISPID_XMLDOCUMENT_URL: UInt = 0x10069u

const val DISPID_XMLDOCUMENT_MIMETYPE: UInt = 0x1006au

const val DISPID_XMLDOCUMENT_READYSTATE: UInt = 0x1006bu

const val DISPID_XMLDOCUMENT_CREATEELEMENT: UInt = 0x1006cu

const val DISPID_XMLDOCUMENT_CHARSET: UInt = 0x1006du

const val DISPID_XMLDOCUMENT_VERSION: UInt = 0x1006eu

const val DISPID_XMLDOCUMENT_DOCTYPE: UInt = 0x1006fu

const val DISPID_XMLDOCUMENT_DTDURL: UInt = 0x10070u

const val DISPID_XMLDOCUMENT_ASYNC: UInt = 0x10071u

const val DISPID_XMLDOCUMENT_CASEINSENSITIVE: UInt = 0x10072u

const val DISPID_XMLDOCUMENT_BASEURL: UInt = 0x10073u

const val DISPID_XMLDOCUMENT_XML: UInt = 0x10074u

const val DISPID_XMLDOCUMENT_LASTERROR: UInt = 0x10075u

const val DISPID_XMLDOCUMENT_TRIMWHITESPACE: UInt = 0x10076u

const val DISPID_XMLDOCUMENT_COMMIT: UInt = 0x10077u

const val DISPID_XMLELEMENT: UInt = 0x100c8u

const val DISPID_XMLELEMENT_TAGNAME: UInt = 0x100c9u

const val DISPID_XMLELEMENT_PARENT: UInt = 0x100cau

const val DISPID_XMLELEMENT_SETATTRIBUTE: UInt = 0x100cbu

const val DISPID_XMLELEMENT_GETATTRIBUTE: UInt = 0x100ccu

const val DISPID_XMLELEMENT_REMOVEATTRIBUTE: UInt = 0x100cdu

const val DISPID_XMLELEMENT_CHILDREN: UInt = 0x100ceu

const val DISPID_XMLELEMENT_TYPE: UInt = 0x100cfu

const val DISPID_XMLELEMENT_TEXT: UInt = 0x100d0u

const val DISPID_XMLELEMENT_ADDCHILD: UInt = 0x100d1u

const val DISPID_XMLELEMENT_REMOVECHILD: UInt = 0x100d2u

const val DISPID_XMLELEMENT_ATTRIBUTES: UInt = 0x100d3u

const val DISPID_XMLNOTIFSINK: UInt = 0x1012cu

const val DISPID_XMLNOTIFSINK_CHILDADDED: UInt = 0x1012du

const val DISPID_XMLATTRIBUTE: UInt = 0x10190u

const val DISPID_XMLATTRIBUTE_NAME: UInt = 0x10191u

const val DISPID_XMLATTRIBUTE_VALUE: UInt = 0x10192u

const val DISPID_XMLERROR: UInt = 0x10190u

const val DISPID_XMLERROR_REASON: UInt = 0x10191u

const val DISPID_XMLERROR_LINE: UInt = 0x10192u

const val DISPID_XMLERROR_POS: UInt = 0x10193u

const val DISPID_NODE: UInt = 0x101f4u

const val DISPID_NODE_NAME: UInt = 0x101f5u

const val DISPID_NODE_PARENT: UInt = 0x101f6u

const val DISPID_NODE_TYPE: UInt = 0x101f7u

const val DISPID_NODE_VALUE: UInt = 0x101f8u

const val DISPID_NODE_SETATTRIBUTE: UInt = 0x101f9u

const val DISPID_NODE_GETATTRIBUTE: UInt = 0x101fau

const val DISPID_NODE_REMOVEATTRIBUTE: UInt = 0x101fbu

const val DISPID_NODE_ATTRIBUTES: UInt = 0x101fcu

const val DISPID_NODE_ADD: UInt = 0x101fdu

const val DISPID_NODE_REMOVE: UInt = 0x101feu

const val DISPID_NODE_CHILDREN: UInt = 0x101ffu

const val DISPID_NODELIST: UInt = 0x10258u

const val DISPID_NODELIST_NEWENUM: UInt = 0x10259u

const val DISPID_NODELIST_NEXT: UInt = 0x1025au

const val DISPID_NODELIST_CURRENT: UInt = 0x1025bu

const val DISPID_NODELIST_MOVE: UInt = 0x1025cu

const val DISPID_NODELIST_MOVETONODE: UInt = 0x1025du

const val DISPID_NODELIST_LENGTH: UInt = 0x1025eu

const val DISPID_NODELIST_ITEM: UInt = 0x1025fu

const val DISPID_DOM_BASE: UInt = 0x1u

const val DISPID_DOM_COLLECTION_BASE: UInt = 0xf4240u

const val DISPID_DOM_COLLECTION_MAX: UInt = 0x2dc6bfu

const val DISPID_DOM_NODE: UInt = 0x1u

const val DISPID_DOM_NODE_NODENAME: UInt = 0x2u

const val DISPID_DOM_NODE_NODEVALUE: UInt = 0x3u

const val DISPID_DOM_NODE_NODETYPE: UInt = 0x4u

const val DISPID_DOM_NODE_NODETYPEENUM: UInt = 0x5u

const val DISPID_DOM_NODE_PARENTNODE: UInt = 0x6u

const val DISPID_DOM_NODE_CHILDNODES: UInt = 0x7u

const val DISPID_DOM_NODE_FIRSTCHILD: UInt = 0x8u

const val DISPID_DOM_NODE_LASTCHILD: UInt = 0x9u

const val DISPID_DOM_NODE_PREVIOUSSIBLING: UInt = 0xau

const val DISPID_DOM_NODE_NEXTSIBLING: UInt = 0xbu

const val DISPID_DOM_NODE_ATTRIBUTES: UInt = 0xcu

const val DISPID_DOM_NODE_INSERTBEFORE: UInt = 0xdu

const val DISPID_DOM_NODE_REPLACECHILD: UInt = 0xeu

const val DISPID_DOM_NODE_REMOVECHILD: UInt = 0xfu

const val DISPID_DOM_NODE_APPENDCHILD: UInt = 0x10u

const val DISPID_DOM_NODE_HASCHILDNODES: UInt = 0x11u

const val DISPID_DOM_NODE_OWNERDOC: UInt = 0x12u

const val DISPID_DOM_NODE_CLONENODE: UInt = 0x13u

const val DISPID_XMLDOM_NODE: UInt = 0x14u

const val DISPID_XMLDOM_NODE_STRINGTYPE: UInt = 0x15u

const val DISPID_XMLDOM_NODE_SPECIFIED: UInt = 0x16u

const val DISPID_XMLDOM_NODE_DEFINITION: UInt = 0x17u

const val DISPID_XMLDOM_NODE_TEXT: UInt = 0x18u

const val DISPID_XMLDOM_NODE_NODETYPEDVALUE: UInt = 0x19u

const val DISPID_XMLDOM_NODE_DATATYPE: UInt = 0x1au

const val DISPID_XMLDOM_NODE_XML: UInt = 0x1bu

const val DISPID_XMLDOM_NODE_TRANSFORMNODE: UInt = 0x1cu

const val DISPID_XMLDOM_NODE_SELECTNODES: UInt = 0x1du

const val DISPID_XMLDOM_NODE_SELECTSINGLENODE: UInt = 0x1eu

const val DISPID_XMLDOM_NODE_PARSED: UInt = 0x1fu

const val DISPID_XMLDOM_NODE_NAMESPACE: UInt = 0x20u

const val DISPID_XMLDOM_NODE_PREFIX: UInt = 0x21u

const val DISPID_XMLDOM_NODE_BASENAME: UInt = 0x22u

const val DISPID_XMLDOM_NODE_TRANSFORMNODETOOBJECT: UInt = 0x23u

const val DISPID_XMLDOM_NODE__TOP: UInt = 0x24u

const val DISPID_DOM_DOCUMENT: UInt = 0x25u

const val DISPID_DOM_DOCUMENT_DOCTYPE: UInt = 0x26u

const val DISPID_DOM_DOCUMENT_IMPLEMENTATION: UInt = 0x27u

const val DISPID_DOM_DOCUMENT_DOCUMENTELEMENT: UInt = 0x28u

const val DISPID_DOM_DOCUMENT_CREATEELEMENT: UInt = 0x29u

const val DISPID_DOM_DOCUMENT_CREATEDOCUMENTFRAGMENT: UInt = 0x2au

const val DISPID_DOM_DOCUMENT_CREATETEXTNODE: UInt = 0x2bu

const val DISPID_DOM_DOCUMENT_CREATECOMMENT: UInt = 0x2cu

const val DISPID_DOM_DOCUMENT_CREATECDATASECTION: UInt = 0x2du

const val DISPID_DOM_DOCUMENT_CREATEPROCESSINGINSTRUCTION: UInt = 0x2eu

const val DISPID_DOM_DOCUMENT_CREATEATTRIBUTE: UInt = 0x2fu

const val DISPID_DOM_DOCUMENT_CREATEENTITY: UInt = 0x30u

const val DISPID_DOM_DOCUMENT_CREATEENTITYREFERENCE: UInt = 0x31u

const val DISPID_DOM_DOCUMENT_GETELEMENTSBYTAGNAME: UInt = 0x32u

const val DISPID_DOM_DOCUMENT_TOP: UInt = 0x33u

const val DISPID_XMLDOM_DOCUMENT: UInt = 0x34u

const val DISPID_XMLDOM_DOCUMENT_DOCUMENTNODE: UInt = 0x35u

const val DISPID_XMLDOM_DOCUMENT_CREATENODE: UInt = 0x36u

const val DISPID_XMLDOM_DOCUMENT_CREATENODEEX: UInt = 0x37u

const val DISPID_XMLDOM_DOCUMENT_NODEFROMID: UInt = 0x38u

const val DISPID_XMLDOM_DOCUMENT_DOCUMENTNAMESPACES: UInt = 0x39u

const val DISPID_XMLDOM_DOCUMENT_LOAD: UInt = 0x3au

const val DISPID_XMLDOM_DOCUMENT_PARSEERROR: UInt = 0x3bu

const val DISPID_XMLDOM_DOCUMENT_URL: UInt = 0x3cu

const val DISPID_XMLDOM_DOCUMENT_ASYNC: UInt = 0x3du

const val DISPID_XMLDOM_DOCUMENT_ABORT: UInt = 0x3eu

const val DISPID_XMLDOM_DOCUMENT_LOADXML: UInt = 0x3fu

const val DISPID_XMLDOM_DOCUMENT_SAVE: UInt = 0x40u

const val DISPID_XMLDOM_DOCUMENT_VALIDATE: UInt = 0x41u

const val DISPID_XMLDOM_DOCUMENT_RESOLVENAMESPACE: UInt = 0x42u

const val DISPID_XMLDOM_DOCUMENT_PRESERVEWHITESPACE: UInt = 0x43u

const val DISPID_XMLDOM_DOCUMENT_ONREADYSTATECHANGE: UInt = 0x44u

const val DISPID_XMLDOM_DOCUMENT_ONDATAAVAILABLE: UInt = 0x45u

const val DISPID_XMLDOM_DOCUMENT_ONTRANSFORMNODE: UInt = 0x46u

const val DISPID_XMLDOM_DOCUMENT__TOP: UInt = 0x47u

const val DISPID_DOM_NODELIST: UInt = 0x48u

const val DISPID_DOM_NODELIST_ITEM: UInt = 0x49u

const val DISPID_DOM_NODELIST_LENGTH: UInt = 0x4au

const val DISPID_XMLDOM_NODELIST: UInt = 0x4bu

const val DISPID_XMLDOM_NODELIST_NEXTNODE: UInt = 0x4cu

const val DISPID_XMLDOM_NODELIST_RESET: UInt = 0x4du

const val DISPID_XMLDOM_NODELIST_NEWENUM: UInt = 0x4eu

const val DISPID_XMLDOM_NODELIST__TOP: UInt = 0x4fu

const val DISPID_DOM_NAMEDNODEMAP: UInt = 0x50u

const val DISPID_DOM_NAMEDNODEMAP_GETNAMEDITEM: UInt = 0x53u

const val DISPID_DOM_NAMEDNODEMAP_SETNAMEDITEM: UInt = 0x54u

const val DISPID_DOM_NAMEDNODEMAP_REMOVENAMEDITEM: UInt = 0x55u

const val DISPID_XMLDOM_NAMEDNODEMAP: UInt = 0x56u

const val DISPID_XMLDOM_NAMEDNODEMAP_GETQUALIFIEDITEM: UInt = 0x57u

const val DISPID_XMLDOM_NAMEDNODEMAP_REMOVEQUALIFIEDITEM: UInt = 0x58u

const val DISPID_XMLDOM_NAMEDNODEMAP_NEXTNODE: UInt = 0x59u

const val DISPID_XMLDOM_NAMEDNODEMAP_RESET: UInt = 0x5au

const val DISPID_XMLDOM_NAMEDNODEMAP_NEWENUM: UInt = 0x5bu

const val DISPID_XMLDOM_NAMEDNODEMAP__TOP: UInt = 0x5cu

const val DISPID_DOM_W3CWRAPPERS: UInt = 0x5du

const val DISPID_DOM_DOCUMENTFRAGMENT: UInt = 0x5eu

const val DISPID_DOM_DOCUMENTFRAGMENT__TOP: UInt = 0x5fu

const val DISPID_DOM_ELEMENT: UInt = 0x60u

const val DISPID_DOM_ELEMENT_GETTAGNAME: UInt = 0x61u

const val DISPID_DOM_ELEMENT_GETATTRIBUTES: UInt = 0x62u

const val DISPID_DOM_ELEMENT_GETATTRIBUTE: UInt = 0x63u

const val DISPID_DOM_ELEMENT_SETATTRIBUTE: UInt = 0x64u

const val DISPID_DOM_ELEMENT_REMOVEATTRIBUTE: UInt = 0x65u

const val DISPID_DOM_ELEMENT_GETATTRIBUTENODE: UInt = 0x66u

const val DISPID_DOM_ELEMENT_SETATTRIBUTENODE: UInt = 0x67u

const val DISPID_DOM_ELEMENT_REMOVEATTRIBUTENODE: UInt = 0x68u

const val DISPID_DOM_ELEMENT_GETELEMENTSBYTAGNAME: UInt = 0x69u

const val DISPID_DOM_ELEMENT_NORMALIZE: UInt = 0x6au

const val DISPID_DOM_ELEMENT__TOP: UInt = 0x6bu

const val DISPID_DOM_DATA: UInt = 0x6cu

const val DISPID_DOM_DATA_DATA: UInt = 0x6du

const val DISPID_DOM_DATA_LENGTH: UInt = 0x6eu

const val DISPID_DOM_DATA_SUBSTRING: UInt = 0x6fu

const val DISPID_DOM_DATA_APPEND: UInt = 0x70u

const val DISPID_DOM_DATA_INSERT: UInt = 0x71u

const val DISPID_DOM_DATA_DELETE: UInt = 0x72u

const val DISPID_DOM_DATA_REPLACE: UInt = 0x73u

const val DISPID_DOM_DATA__TOP: UInt = 0x74u

const val DISPID_DOM_ATTRIBUTE: UInt = 0x75u

const val DISPID_DOM_ATTRIBUTE_GETNAME: UInt = 0x76u

const val DISPID_DOM_ATTRIBUTE_SPECIFIED: UInt = 0x77u

const val DISPID_DOM_ATTRIBUTE_VALUE: UInt = 0x78u

const val DISPID_DOM_ATTRIBUTE__TOP: UInt = 0x79u

const val DISPID_DOM_TEXT: UInt = 0x7au

const val DISPID_DOM_TEXT_SPLITTEXT: UInt = 0x7bu

const val DISPID_DOM_TEXT_JOINTEXT: UInt = 0x7cu

const val DISPID_DOM_TEXT__TOP: UInt = 0x7du

const val DISPID_DOM_PI: UInt = 0x7eu

const val DISPID_DOM_PI_TARGET: UInt = 0x7fu

const val DISPID_DOM_PI_DATA: UInt = 0x80u

const val DISPID_DOM_PI__TOP: UInt = 0x81u

const val DISPID_DOM_DOCUMENTTYPE: UInt = 0x82u

const val DISPID_DOM_DOCUMENTTYPE_NAME: UInt = 0x83u

const val DISPID_DOM_DOCUMENTTYPE_ENTITIES: UInt = 0x84u

const val DISPID_DOM_DOCUMENTTYPE_NOTATIONS: UInt = 0x85u

const val DISPID_DOM_DOCUMENTTYPE__TOP: UInt = 0x86u

const val DISPID_DOM_NOTATION: UInt = 0x87u

const val DISPID_DOM_NOTATION_PUBLICID: UInt = 0x88u

const val DISPID_DOM_NOTATION_SYSTEMID: UInt = 0x89u

const val DISPID_DOM_NOTATION__TOP: UInt = 0x8au

const val DISPID_DOM_ENTITY: UInt = 0x8bu

const val DISPID_DOM_ENTITY_PUBLICID: UInt = 0x8cu

const val DISPID_DOM_ENTITY_SYSTEMID: UInt = 0x8du

const val DISPID_DOM_ENTITY_NOTATIONNAME: UInt = 0x8eu

const val DISPID_DOM_ENTITY__TOP: UInt = 0x8fu

const val DISPID_DOM_W3CWRAPPERS_TOP: UInt = 0x8fu

const val DISPID_DOM_IMPLEMENTATION: UInt = 0x90u

const val DISPID_DOM_IMPLEMENTATION_HASFEATURE: UInt = 0x91u

const val DISPID_DOM_IMPLEMENTATION__TOP: UInt = 0x92u

const val DISPID_DOM__TOP: UInt = 0xb0u

const val DISPID_DOM_ERROR: UInt = 0xb1u

const val DISPID_DOM_ERROR_ERRORCODE: UInt = 0xb2u

const val DISPID_DOM_ERROR_URL: UInt = 0xb3u

const val DISPID_DOM_ERROR_REASON: UInt = 0xb4u

const val DISPID_DOM_ERROR_SRCTEXT: UInt = 0xb5u

const val DISPID_DOM_ERROR_LINE: UInt = 0xb6u

const val DISPID_DOM_ERROR_LINEPOS: UInt = 0xb7u

const val DISPID_DOM_ERROR_FILEPOS: UInt = 0xb8u

const val DISPID_DOM_ERROR__TOP: UInt = 0xb9u

const val DISPID_DOM_ERROR2: UInt = 0xbau

const val DISPID_DOM_ERROR2_ALLERRORS: UInt = 0xbbu

const val DISPID_DOM_ERROR2_ERRORPARAMETERS: UInt = 0xbcu

const val DISPID_DOM_ERROR2_ERRORPARAMETERSCOUNT: UInt = 0xbdu

const val DISPID_DOM_ERROR2_ERRORXPATH: UInt = 0xbeu

const val DISPID_DOM_ERROR2__TOP: UInt = 0xbfu

const val DISPID_DOM_ERRORCOLLECTION: UInt = 0xc0u

const val DISPID_DOM_ERRORCOLLECTION_LENGTH: UInt = 0xc1u

const val DISPID_DOM_ERRORCOLLECTION_NEXT: UInt = 0xc2u

const val DISPID_DOM_ERRORCOLLECTION_RESET: UInt = 0xc3u

const val DISPID_DOM_ERRORCOLLECTION__TOP: UInt = 0xc4u

const val DISPID_XTLRUNTIME: UInt = 0xbau

const val DISPID_XTLRUNTIME_UNIQUEID: UInt = 0xbbu

const val DISPID_XTLRUNTIME_DEPTH: UInt = 0xbcu

const val DISPID_XTLRUNTIME_CHILDNUMBER: UInt = 0xbdu

const val DISPID_XTLRUNTIME_ANCESTORCHILDNUMBER: UInt = 0xbeu

const val DISPID_XTLRUNTIME_ABSOLUTECHILDNUMBER: UInt = 0xbfu

const val DISPID_XTLRUNTIME_FORMATINDEX: UInt = 0xc0u

const val DISPID_XTLRUNTIME_FORMATNUMBER: UInt = 0xc1u

const val DISPID_XTLRUNTIME_FORMATDATE: UInt = 0xc2u

const val DISPID_XTLRUNTIME_FORMATTIME: UInt = 0xc3u

const val DISPID_XTLRUNTIME__TOP: UInt = 0xc4u

const val DISPID_XMLDOMEVENT: UInt = 0xc5u

const val DISPID_XMLDOMEVENT_ONREADYSTATECHANGE: Int = -609

const val DISPID_XMLDOMEVENT_ONDATAAVAILABLE: UInt = 0xc6u

const val DISPID_XMLDOMEVENT__TOP: UInt = 0xc7u

const val DISPID_XMLDOM_DOCUMENT2: UInt = 0xc8u

const val DISPID_XMLDOM_DOCUMENT2_NAMESPACES: UInt = 0xc9u

const val DISPID_XMLDOM_DOCUMENT2_SCHEMAS: UInt = 0xcau

const val DISPID_XMLDOM_DOCUMENT2_VALIDATE: UInt = 0xcbu

const val DISPID_XMLDOM_DOCUMENT2_SETPROPERTY: UInt = 0xccu

const val DISPID_XMLDOM_DOCUMENT2_GETPROPERTY: UInt = 0xcdu

const val DISPID_XMLDOM_DOCUMENT2__TOP: UInt = 0xceu

const val DISPID_XMLDOM_DOCUMENT3: UInt = 0xcfu

const val DISPID_XMLDOM_DOCUMENT3_VALIDATENODE: UInt = 0xd0u

const val DISPID_XMLDOM_DOCUMENT3_IMPORTNODE: UInt = 0xd1u

const val DISPID_XMLDOM_DOCUMENT3__TOP: UInt = 0xd2u

const val DISPID_XMLDOM_SCHEMACOLLECTION: UInt = 0x2u

const val DISPID_XMLDOM_SCHEMACOLLECTION_ADD: UInt = 0x3u

const val DISPID_XMLDOM_SCHEMACOLLECTION_GET: UInt = 0x4u

const val DISPID_XMLDOM_SCHEMACOLLECTION_REMOVE: UInt = 0x5u

const val DISPID_XMLDOM_SCHEMACOLLECTION_LENGTH: UInt = 0x6u

const val DISPID_XMLDOM_SCHEMACOLLECTION_NAMESPACEURI: UInt = 0x7u

const val DISPID_XMLDOM_SCHEMACOLLECTION_ADDCOLLECTION: UInt = 0x8u

const val DISPID_XMLDOM_SCHEMACOLLECTION__TOP: UInt = 0x9u

const val DISPID_XMLDOM_SELECTION: UInt = 0x50u

const val DISPID_XMLDOM_SELECTION_EXPR: UInt = 0x51u

const val DISPID_XMLDOM_SELECTION_CONTEXT: UInt = 0x52u

const val DISPID_XMLDOM_SELECTION_PEEKNODE: UInt = 0x53u

const val DISPID_XMLDOM_SELECTION_MATCHES: UInt = 0x54u

const val DISPID_XMLDOM_SELECTION_REMOVENEXT: UInt = 0x55u

const val DISPID_XMLDOM_SELECTION_REMOVEALL: UInt = 0x56u

const val DISPID_XMLDOM_SELECTION_CLONE: UInt = 0x57u

const val DISPID_XMLDOM_SELECTION_GETPROPERTY: UInt = 0x58u

const val DISPID_XMLDOM_SELECTION_SETPROPERTY: UInt = 0x59u

const val DISPID_XMLDOM_SELECTION__TOP: UInt = 0x5au

const val DISPID_XMLDOM_TEMPLATE: UInt = 0x1u

const val DISPID_XMLDOM_TEMPLATE_STYLESHEET: UInt = 0x2u

const val DISPID_XMLDOM_TEMPLATE_CREATEPROCESSOR: UInt = 0x3u

const val DISPID_XMLDOM_TEMPLATE__TOP: UInt = 0x4u

const val DISPID_XMLDOM_PROCESSOR: UInt = 0x1u

const val DISPID_XMLDOM_PROCESSOR_INPUT: UInt = 0x2u

const val DISPID_XMLDOM_PROCESSOR_XSLTEMPLATE: UInt = 0x3u

const val DISPID_XMLDOM_PROCESSOR_SETSTARTMODE: UInt = 0x4u

const val DISPID_XMLDOM_PROCESSOR_STARTMODE: UInt = 0x5u

const val DISPID_XMLDOM_PROCESSOR_STARTMODEURI: UInt = 0x6u

const val DISPID_XMLDOM_PROCESSOR_OUTPUT: UInt = 0x7u

const val DISPID_XMLDOM_PROCESSOR_TRANSFORM: UInt = 0x8u

const val DISPID_XMLDOM_PROCESSOR_RESET: UInt = 0x9u

const val DISPID_XMLDOM_PROCESSOR_READYSTATE: UInt = 0xau

const val DISPID_XMLDOM_PROCESSOR_ADDPARAMETER: UInt = 0xbu

const val DISPID_XMLDOM_PROCESSOR_ADDOBJECT: UInt = 0xcu

const val DISPID_XMLDOM_PROCESSOR_STYLESHEET: UInt = 0xdu

const val DISPID_XMLDOM_PROCESSOR__TOP: UInt = 0xeu

const val DISPID_XMLDSO: UInt = 0x10000u

const val DISPID_XMLDSO_DOCUMENT: UInt = 0x10001u

const val DISPID_XMLDSO_JAVADSOCOMPATIBLE: UInt = 0x10002u

const val DISPID_SAX_XMLREADER__MIN: UInt = 0x501u

const val DISPID_SAX_XMLREADER__MAX: UInt = 0x10000u

const val DISPID_SAX_XMLREADER__BASE: UInt = 0x501u

const val DISPID_SAX_XMLREADER: UInt = 0x501u

const val DISPID_SAX_XMLREADER_GETFEATURE: UInt = 0x502u

const val DISPID_SAX_XMLREADER_PUTFEATURE: UInt = 0x503u

const val DISPID_SAX_XMLREADER_GETPROPERTY: UInt = 0x504u

const val DISPID_SAX_XMLREADER_PUTPROPERTY: UInt = 0x505u

const val DISPID_SAX_XMLREADER_ENTITYRESOLVER: UInt = 0x506u

const val DISPID_SAX_XMLREADER_CONTENTHANDLER: UInt = 0x507u

const val DISPID_SAX_XMLREADER_DTDHANDLER: UInt = 0x508u

const val DISPID_SAX_XMLREADER_ERRORHANDLER: UInt = 0x509u

const val DISPID_SAX_XMLREADER_BASEURL: UInt = 0x50au

const val DISPID_SAX_XMLREADER_SECUREBASEURL: UInt = 0x50bu

const val DISPID_SAX_XMLREADER_PARSE: UInt = 0x50cu

const val DISPID_SAX_XMLREADER_PARSEURL: UInt = 0x50du

const val DISPID_SAX_XMLREADER_PARENT: UInt = 0x50eu

const val DISPID_SAX_XMLREADER__TOP: UInt = 0x50fu

const val DISPID_SAX_XMLFILTER__BASE: UInt = 0x510u

const val DISPID_SAX_XMLFILTER: UInt = 0x510u

const val DISPID_SAX_XMLFILTER_GETFEATURE: UInt = 0x511u

const val DISPID_SAX_XMLFILTER_PUTFEATURE: UInt = 0x512u

const val DISPID_SAX_XMLFILTER_GETPROPERTY: UInt = 0x513u

const val DISPID_SAX_XMLFILTER_PUTPROPERTY: UInt = 0x514u

const val DISPID_SAX_XMLFILTER_ENTITYRESOLVER: UInt = 0x515u

const val DISPID_SAX_XMLFILTER_CONTENTHANDLER: UInt = 0x516u

const val DISPID_SAX_XMLFILTER_DTDHANDLER: UInt = 0x517u

const val DISPID_SAX_XMLFILTER_ERRORHANDLER: UInt = 0x518u

const val DISPID_SAX_XMLFILTER_BASEURL: UInt = 0x519u

const val DISPID_SAX_XMLFILTER_SECUREBASEURL: UInt = 0x51au

const val DISPID_SAX_XMLFILTER_PARSE: UInt = 0x51bu

const val DISPID_SAX_XMLFILTER_PARSEURL: UInt = 0x51cu

const val DISPID_SAX_XMLFILTER_PARENT: UInt = 0x51du

const val DISPID_SAX_XMLFILTER__TOP: UInt = 0x51fu

const val DISPID_SAX_LOCATOR__BASE: UInt = 0x520u

const val DISPID_SAX_LOCATOR: UInt = 0x520u

const val DISPID_SAX_LOCATOR_COLUMNNUMBER: UInt = 0x521u

const val DISPID_SAX_LOCATOR_LINENUMBER: UInt = 0x522u

const val DISPID_SAX_LOCATOR_PUBLICID: UInt = 0x523u

const val DISPID_SAX_LOCATOR_SYSTEMID: UInt = 0x524u

const val DISPID_SAX_LOCATOR__TOP: UInt = 0x525u

const val DISPID_SAX_ENTITYRESOLVER__BASE: UInt = 0x526u

const val DISPID_SAX_ENTITYRESOLVER: UInt = 0x526u

const val DISPID_SAX_ENTITYRESOLVER_RESOLVEENTITY: UInt = 0x527u

const val DISPID_SAX_ENTITYRESOLVER__TOP: UInt = 0x528u

const val DISPID_SAX_CONTENTHANDLER__BASE: UInt = 0x529u

const val DISPID_SAX_CONTENTHANDLER: UInt = 0x529u

const val DISPID_SAX_CONTENTHANDLER_DOCUMENTLOCATOR: UInt = 0x52au

const val DISPID_SAX_CONTENTHANDLER_STARTDOCUMENT: UInt = 0x52bu

const val DISPID_SAX_CONTENTHANDLER_ENDDOCUMENT: UInt = 0x52cu

const val DISPID_SAX_CONTENTHANDLER_STARTPREFIXMAPPING: UInt = 0x52du

const val DISPID_SAX_CONTENTHANDLER_ENDPREFIXMAPPING: UInt = 0x52eu

const val DISPID_SAX_CONTENTHANDLER_STARTELEMENT: UInt = 0x52fu

const val DISPID_SAX_CONTENTHANDLER_ENDELEMENT: UInt = 0x530u

const val DISPID_SAX_CONTENTHANDLER_CHARACTERS: UInt = 0x531u

const val DISPID_SAX_CONTENTHANDLER_IGNORABLEWHITESPACE: UInt = 0x532u

const val DISPID_SAX_CONTENTHANDLER_PROCESSINGINSTRUCTION: UInt = 0x533u

const val DISPID_SAX_CONTENTHANDLER_SKIPPEDENTITY: UInt = 0x534u

const val DISPID_SAX_CONTENTHANDLER__TOP: UInt = 0x535u

const val DISPID_SAX_DTDHANDLER__BASE: UInt = 0x536u

const val DISPID_SAX_DTDHANDLER: UInt = 0x536u

const val DISPID_SAX_DTDHANDLER_NOTATIONDECL: UInt = 0x537u

const val DISPID_SAX_DTDHANDLER_UNPARSEDENTITYDECL: UInt = 0x538u

const val DISPID_SAX_DTDHANDLER__TOP: UInt = 0x539u

const val DISPID_SAX_ERRORHANDLER__BASE: UInt = 0x53au

const val DISPID_SAX_ERRORHANDLER: UInt = 0x53au

const val DISPID_SAX_ERRORHANDLER_ERROR: UInt = 0x53bu

const val DISPID_SAX_ERRORHANDLER_FATALERROR: UInt = 0x53cu

const val DISPID_SAX_ERRORHANDLER_IGNORABLEWARNING: UInt = 0x53du

const val DISPID_SAX_ERRORHANDLER__TOP: UInt = 0x53eu

const val DISPID_SAX_ATTRIBUTES__BASE: UInt = 0x53fu

const val DISPID_SAX_ATTRIBUTES: UInt = 0x53fu

const val DISPID_SAX_ATTRIBUTES_LENGTH: UInt = 0x540u

const val DISPID_SAX_ATTRIBUTES_GETURI: UInt = 0x541u

const val DISPID_SAX_ATTRIBUTES_GETLOCALNAME: UInt = 0x542u

const val DISPID_SAX_ATTRIBUTES_GETQNAME: UInt = 0x543u

const val DISPID_SAX_ATTRIBUTES_GETINDEXFROMNAME: UInt = 0x544u

const val DISPID_SAX_ATTRIBUTES_GETINDEXFROMQNAME: UInt = 0x545u

const val DISPID_SAX_ATTRIBUTES_GETTYPE: UInt = 0x546u

const val DISPID_SAX_ATTRIBUTES_GETTYPEFROMNAME: UInt = 0x547u

const val DISPID_SAX_ATTRIBUTES_GETTYPEFROMQNAME: UInt = 0x548u

const val DISPID_SAX_ATTRIBUTES_GETVALUE: UInt = 0x549u

const val DISPID_SAX_ATTRIBUTES_GETVALUEFROMNAME: UInt = 0x54au

const val DISPID_SAX_ATTRIBUTES_GETVALUEFROMQNAME: UInt = 0x54bu

const val DISPID_SAX_ATTRIBUTES__TOP: UInt = 0x54cu

const val DISPID_SAX_LEXICALHANDLER__BASE: UInt = 0x54du

const val DISPID_SAX_LEXICALHANDLER: UInt = 0x54du

const val DISPID_SAX_LEXICALHANDLER_STARTDTD: UInt = 0x54eu

const val DISPID_SAX_LEXICALHANDLER_ENDDTD: UInt = 0x54fu

const val DISPID_SAX_LEXICALHANDLER_STARTENTITY: UInt = 0x550u

const val DISPID_SAX_LEXICALHANDLER_ENDENTITY: UInt = 0x551u

const val DISPID_SAX_LEXICALHANDLER_STARTCDATA: UInt = 0x552u

const val DISPID_SAX_LEXICALHANDLER_ENDCDATA: UInt = 0x553u

const val DISPID_SAX_LEXICALHANDLER_COMMENT: UInt = 0x554u

const val DISPID_SAX_LEXICALHANDLER__TOP: UInt = 0x555u

const val DISPID_SAX_DECLHANDLER__BASE: UInt = 0x556u

const val DISPID_SAX_DECLHANDLER: UInt = 0x556u

const val DISPID_SAX_DECLHANDLER_ELEMENTDECL: UInt = 0x557u

const val DISPID_SAX_DECLHANDLER_ATTRIBUTEDECL: UInt = 0x558u

const val DISPID_SAX_DECLHANDLER_INTERNALENTITYDECL: UInt = 0x559u

const val DISPID_SAX_DECLHANDLER_EXTERNALENTITYDECL: UInt = 0x55au

const val DISPID_SAX_DECLHANDLER__TOP: UInt = 0x55bu

const val DISPID_MX_ATTRIBUTES__BASE: UInt = 0x55cu

const val DISPID_MX_ATTRIBUTES: UInt = 0x55cu

const val DISPID_MX_ATTRIBUTES_ADDATTRIBUTE: UInt = 0x55du

const val DISPID_MX_ATTRIBUTES_CLEAR: UInt = 0x55eu

const val DISPID_MX_ATTRIBUTES_REMOVEATTRIBUTE: UInt = 0x55fu

const val DISPID_MX_ATTRIBUTES_SETATTRIBUTE: UInt = 0x560u

const val DISPID_MX_ATTRIBUTES_SETATTRIBUTES: UInt = 0x561u

const val DISPID_MX_ATTRIBUTES_SETLOCALNAME: UInt = 0x562u

const val DISPID_MX_ATTRIBUTES_SETQNAME: UInt = 0x563u

const val DISPID_MX_ATTRIBUTES_SETTYPE: UInt = 0x564u

const val DISPID_MX_ATTRIBUTES_SETURI: UInt = 0x565u

const val DISPID_MX_ATTRIBUTES_SETVALUE: UInt = 0x566u

const val DISPID_MX_ATTRIBUTES_ADDATTRIBUTEFROMINDEX: UInt = 0x567u

const val DISPID_MX_ATTRIBUTES__TOP: UInt = 0x567u

const val DISPID_MX_WRITER__BASE: UInt = 0x568u

const val DISPID_MX_WRITER: UInt = 0x568u

const val DISPID_MX_WRITER_OUTPUT: UInt = 0x569u

const val DISPID_MX_WRITER_DESTINATION: UInt = 0x56au

const val DISPID_MX_WRITER_ENCODING: UInt = 0x56bu

const val DISPID_MX_WRITER_BYTEORDERMARK: UInt = 0x56cu

const val DISPID_MX_WRITER_INDENT: UInt = 0x56du

const val DISPID_MX_WRITER_STANDALONE: UInt = 0x56eu

const val DISPID_MX_WRITER_OMITXMLDECLARATION: UInt = 0x56fu

const val DISPID_MX_WRITER_VERSION: UInt = 0x570u

const val DISPID_MX_WRITER_DISABLEOUTPUTESCAPING: UInt = 0x571u

const val DISPID_MX_WRITER_FLUSH: UInt = 0x572u

const val DISPID_MX_WRITER_RESET: UInt = 0x573u

const val DISPID_MX_WRITER__TOP: UInt = 0x574u

const val DISPID_MX_READER_CONTROL__BASE: UInt = 0x575u

const val DISPID_MX_READER_CONTROL: UInt = 0x575u

const val DISPID_MX_READER_CONTROL_ABORT: UInt = 0x576u

const val DISPID_MX_READER_CONTROL_RESUME: UInt = 0x577u

const val DISPID_MX_READER_CONTROL_SUSPEND: UInt = 0x578u

const val DISPID_MX_READER_CONTROL__TOP: UInt = 0x579u

const val DISPID_MX_SCHEMADECLHANDLER__BASE: UInt = 0x57au

const val DISPID_MX_SCHEMADECLHANDLER: UInt = 0x57au

const val DISPID_MX_SCHEMADECLHANDLER_SCHEMAELEMENTDECL: UInt = 0x57bu

const val DISPID_MX_SCHEMADECLHANDLER__TOP: UInt = 0x57cu

const val DISPID_MX_NSMGR__BASE: UInt = 0x57du

const val DISPID_MX_NSMGR: UInt = 0x57du

const val DISPID_MX_NSMGR_ALLOWOVERRIDE: UInt = 0x57eu

const val DISPID_MX_NSMGR_RESET: UInt = 0x57fu

const val DISPID_MX_NSMGR_PUSHCONTEXT: UInt = 0x580u

const val DISPID_MX_NSMGR_PUSHNODECONTEXT: UInt = 0x581u

const val DISPID_MX_NSMGR_POPCONTEXT: UInt = 0x582u

const val DISPID_MX_NSMGR_DECLAREPREFIX: UInt = 0x583u

const val DISPID_MX_NSMGR_GETDECLAREDPREFIXES: UInt = 0x584u

const val DISPID_MX_NSMGR_GETPREFIXES: UInt = 0x585u

const val DISPID_MX_NSMGR_GETURI: UInt = 0x586u

const val DISPID_MX_NSMGR_GETURIFROMNODE: UInt = 0x587u

const val DISPID_MX_NSMGR_LENGTH: UInt = 0x588u

const val DISPID_MX_NSMGR__TOP: UInt = 0x589u

const val DISPID_MXXML_FILTER__BASE: UInt = 0x58au

const val DISPID_MXXML_FILTER: UInt = 0x58au

const val DISPID_MXXML_FILTER_CONTENTHANDLER: UInt = 0x58bu

const val DISPID_MXXML_FILTER_DTDHANDLER: UInt = 0x58cu

const val DISPID_MXXML_FILTER_ENTITYRESOLVER: UInt = 0x58du

const val DISPID_MXXML_FILTER_ERRORHANDLER: UInt = 0x58eu

const val DISPID_MXXML_FILTER_GETFEATURE: UInt = 0x58fu

const val DISPID_MXXML_FILTER_GETPROPERTY: UInt = 0x590u

const val DISPID_MXXML_FILTER_PUTFEATURE: UInt = 0x591u

const val DISPID_MXXML_FILTER_PUTPROPERTY: UInt = 0x592u

const val DISPID_MXXML_FILTER__TOP: UInt = 0x593u

const val DISPID_SOM: UInt = 0x58au

const val DISPID_SOM_VALIDATE: UInt = 0x58bu

const val DISPID_SOM_VALIDATEONLOAD: UInt = 0x58cu

const val DISPID_SOM_GETSCHEMA: UInt = 0x58du

const val DISPID_SOM_GETDECLARATION: UInt = 0x58eu

const val DISPID_SOM_ITEMBYNAME: UInt = 0x58fu

const val DISPID_SOM_ITEMBYQNAME: UInt = 0x590u

const val DISPID_SOM_ANYATTRIBUTE: UInt = 0x591u

const val DISPID_SOM_ATTRIBUTEGROUPS: UInt = 0x592u

const val DISPID_SOM_ATTRIBUTES: UInt = 0x593u

const val DISPID_SOM_BASETYPES: UInt = 0x594u

const val DISPID_SOM_CONTENTMODEL: UInt = 0x595u

const val DISPID_SOM_CONTENTTYPE: UInt = 0x596u

const val DISPID_SOM_DEFAULTVALUE: UInt = 0x597u

const val DISPID_SOM_DERIVEDBY: UInt = 0x598u

const val DISPID_SOM_DISALLOWED: UInt = 0x599u

const val DISPID_SOM_ELEMENTS: UInt = 0x59au

const val DISPID_SOM_ENUMERATION: UInt = 0x59bu

const val DISPID_SOM_FIELDS: UInt = 0x59cu

const val DISPID_SOM_FINAL: UInt = 0x59du

const val DISPID_SOM_FIXEDVALUE: UInt = 0x59eu

const val DISPID_SOM_FRACTIONDIGITS: UInt = 0x59fu

const val DISPID_SOM_ID: UInt = 0x5a0u

const val DISPID_SOM_IDCONSTRAINTS: UInt = 0x5a1u

const val DISPID_SOM_ISABSTRACT: UInt = 0x5a2u

const val DISPID_SOM_ISNILLABLE: UInt = 0x5a3u

const val DISPID_SOM_ISREFERENCE: UInt = 0x5a4u

const val DISPID_SOM_ISVALID: UInt = 0x5a5u

const val DISPID_SOM_ITEMTYPE: UInt = 0x5a6u

const val DISPID_SOM_LENGTH: UInt = 0x5a7u

const val DISPID_SOM_MAXEXCLUSIVE: UInt = 0x5a8u

const val DISPID_SOM_MAXINCLUSIVE: UInt = 0x5a9u

const val DISPID_SOM_MAXLENGTH: UInt = 0x5aau

const val DISPID_SOM_MAXOCCURS: UInt = 0x5abu

const val DISPID_SOM_MINEXCLUSIVE: UInt = 0x5acu

const val DISPID_SOM_MININCLUSIVE: UInt = 0x5adu

const val DISPID_SOM_MINLENGTH: UInt = 0x5aeu

const val DISPID_SOM_MINOCCURS: UInt = 0x5afu

const val DISPID_SOM_MODELGROUPS: UInt = 0x5b0u

const val DISPID_SOM_NAME: UInt = 0x5b1u

const val DISPID_SOM_NAMESPACES: UInt = 0x5b2u

const val DISPID_SOM_NAMESPACEURI: UInt = 0x5b3u

const val DISPID_SOM_NOTATIONS: UInt = 0x5b4u

const val DISPID_SOM_PARTICLES: UInt = 0x5b5u

const val DISPID_SOM_PATTERNS: UInt = 0x5b6u

const val DISPID_SOM_PROCESSCONTENTS: UInt = 0x5b7u

const val DISPID_SOM_PROHIBITED: UInt = 0x5b8u

const val DISPID_SOM_PUBLICIDENTIFIER: UInt = 0x5b9u

const val DISPID_SOM_REFERENCEDKEY: UInt = 0x5bau

const val DISPID_SOM_SCHEMA: UInt = 0x5bbu

const val DISPID_SOM_SCHEMALOCATIONS: UInt = 0x5bcu

const val DISPID_SOM_SCOPE: UInt = 0x5bdu

const val DISPID_SOM_SELECTOR: UInt = 0x5beu

const val DISPID_SOM_SUBSTITUTIONGROUP: UInt = 0x5bfu

const val DISPID_SOM_EXCLUSIONS: UInt = 0x5c0u

const val DISPID_SOM_SYSTEMIDENTIFIER: UInt = 0x5c1u

const val DISPID_SOM_TARGETNAMESPACE: UInt = 0x5c2u

const val DISPID_SOM_TOTALDIGITS: UInt = 0x5c3u

const val DISPID_SOM_TYPE: UInt = 0x5c4u

const val DISPID_SOM_TYPES: UInt = 0x5c5u

const val DISPID_SOM_UNHANDLEDATTRS: UInt = 0x5c6u

const val DISPID_SOM_USE: UInt = 0x5c7u

const val DISPID_SOM_VARIETY: UInt = 0x5c8u

const val DISPID_SOM_VERSION: UInt = 0x5c9u

const val DISPID_SOM_WHITESPACE: UInt = 0x5cau

const val DISPID_SOM_WRITEANNOTATION: UInt = 0x5cbu

const val DISPID_SOM_TOP: UInt = 0x5ccu

const val DISPID_XMLDSIG: UInt = 0x1u

const val DISPID_XMLDSIG_CREATEKEYFROMCSP: UInt = 0x1u

const val DISPID_XMLDSIG_CREATEKEYFROMHMACSECRET: UInt = 0x2u

const val DISPID_XMLDSIG_CREATEKEYFROMNODE: UInt = 0x3u

const val DISPID_XMLDSIG_CREATESAXPROXY: UInt = 0x4u

const val DISPID_XMLDSIG_GETVERIFYINGCERTIFICATE: UInt = 0x5u

const val DISPID_XMLDSIG_SETREFERENCEDATA: UInt = 0x6u

const val DISPID_XMLDSIG_SIGN: UInt = 0x7u

const val DISPID_XMLDSIG_SIGNATURE: UInt = 0x8u

const val DISPID_XMLDSIG_STORE: UInt = 0x9u

const val DISPID_XMLDSIG_VERIFY: UInt = 0xau

val DOMDocument: CValue<GUID> get() = guidOf(0x2933bf90u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

val DOMDocument60: CValue<GUID> get() = guidOf(0x88d96a05u, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

val DOMFreeThreadedDocument: CValue<GUID> get() = guidOf(0x2933bf91u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

typealias DOMNodeType = Int

const val NODE_INVALID: Int = 0

const val NODE_ELEMENT: Int = 1

const val NODE_ATTRIBUTE: Int = 2

const val NODE_TEXT: Int = 3

const val NODE_CDATA_SECTION: Int = 4

const val NODE_ENTITY_REFERENCE: Int = 5

const val NODE_ENTITY: Int = 6

const val NODE_PROCESSING_INSTRUCTION: Int = 7

const val NODE_COMMENT: Int = 8

const val NODE_DOCUMENT: Int = 9

const val NODE_DOCUMENT_TYPE: Int = 10

const val NODE_DOCUMENT_FRAGMENT: Int = 11

const val NODE_NOTATION: Int = 12

val FreeThreadedDOMDocument60: CValue<GUID> get() = guidOf(0x88d96a06u, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

val FreeThreadedXMLHTTP60: CValue<GUID> get() = guidOf(0x88d96a09u, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

private fun abiIMXAttributes_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIMXAttributes_8(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: Int): Int = memScoped { method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), a1) }

private fun abiIMXAttributes_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMXAttributes_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIMXAttributes_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5))

private fun abiIMXAttributes_12(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMXAttributes_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMXAttributes_14(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMXAttributes_15(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMXAttributes_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMXAttributes_17(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IMXAttributes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun addAttribute(strURI: CPointer<*>?, strLocalName: CPointer<*>?, strQName: CPointer<*>?, strType: CPointer<*>?, strValue: CPointer<*>?): Int = checkHresult(abiIMXAttributes_7(ptr, strURI, strLocalName, strQName, strType, strValue))
    fun addAttribute(strURI: CValuesRef<*>?, strLocalName: CValuesRef<*>?, strQName: CValuesRef<*>?, strType: CValuesRef<*>?, strValue: CValuesRef<*>?): Int = memScoped { addAttribute(strURI?.getPointer(this), strLocalName?.getPointer(this), strQName?.getPointer(this), strType?.getPointer(this), strValue?.getPointer(this)) }
    fun addAttributeFromIndex(varAtts: CValue<windows.win32.system.variant.VARIANT>, nIndex: Int): Int = checkHresult(abiIMXAttributes_8(ptr, varAtts, nIndex))
    fun clear(): Int = checkHresult(abiIMXAttributes_9(ptr))
    fun removeAttribute(nIndex: Int): Int = checkHresult(abiIMXAttributes_10(ptr, nIndex))
    fun setAttribute(nIndex: Int, strURI: CPointer<*>?, strLocalName: CPointer<*>?, strQName: CPointer<*>?, strType: CPointer<*>?, strValue: CPointer<*>?): Int = checkHresult(abiIMXAttributes_11(ptr, nIndex, strURI, strLocalName, strQName, strType, strValue))
    fun setAttribute(nIndex: Int, strURI: CValuesRef<*>?, strLocalName: CValuesRef<*>?, strQName: CValuesRef<*>?, strType: CValuesRef<*>?, strValue: CValuesRef<*>?): Int = memScoped { setAttribute(nIndex, strURI?.getPointer(this), strLocalName?.getPointer(this), strQName?.getPointer(this), strType?.getPointer(this), strValue?.getPointer(this)) }
    fun setAttributes(varAtts: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMXAttributes_12(ptr, varAtts))
    fun setLocalName(nIndex: Int, strLocalName: CPointer<*>?): Int = checkHresult(abiIMXAttributes_13(ptr, nIndex, strLocalName))
    fun setLocalName(nIndex: Int, strLocalName: CValuesRef<*>?): Int = memScoped { setLocalName(nIndex, strLocalName?.getPointer(this)) }
    fun setQName(nIndex: Int, strQName: CPointer<*>?): Int = checkHresult(abiIMXAttributes_14(ptr, nIndex, strQName))
    fun setQName(nIndex: Int, strQName: CValuesRef<*>?): Int = memScoped { setQName(nIndex, strQName?.getPointer(this)) }
    fun setType(nIndex: Int, strType: CPointer<*>?): Int = checkHresult(abiIMXAttributes_15(ptr, nIndex, strType))
    fun setType(nIndex: Int, strType: CValuesRef<*>?): Int = memScoped { setType(nIndex, strType?.getPointer(this)) }
    fun setURI(nIndex: Int, strURI: CPointer<*>?): Int = checkHresult(abiIMXAttributes_16(ptr, nIndex, strURI))
    fun setURI(nIndex: Int, strURI: CValuesRef<*>?): Int = memScoped { setURI(nIndex, strURI?.getPointer(this)) }
    fun setValue(nIndex: Int, strValue: CPointer<*>?): Int = checkHresult(abiIMXAttributes_17(ptr, nIndex, strValue))
    fun setValue(nIndex: Int, strValue: CValuesRef<*>?): Int = memScoped { setValue(nIndex, strValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf10d27ccu, 0x3ec0u, 0x415cu, 0x8ed877ab1c5e7262uL)
    }
}

interface IMXAttributesImpl : windows.win32.system.com.IDispatchImpl {
    fun addAttribute(strURI: COpaquePointer?, strLocalName: COpaquePointer?, strQName: COpaquePointer?, strType: COpaquePointer?, strValue: COpaquePointer?): Int
    fun clear(): Int
    fun removeAttribute(nIndex: Int): Int
    fun setAttribute(nIndex: Int, strURI: COpaquePointer?, strLocalName: COpaquePointer?, strQName: COpaquePointer?, strType: COpaquePointer?, strValue: COpaquePointer?): Int
    fun setLocalName(nIndex: Int, strLocalName: COpaquePointer?): Int
    fun setQName(nIndex: Int, strQName: COpaquePointer?): Int
    fun setType(nIndex: Int, strType: COpaquePointer?): Int
    fun setURI(nIndex: Int, strURI: COpaquePointer?): Int
    fun setValue(nIndex: Int, strValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf10d27ccu, 0x3ec0u, 0x415cu, 0x8ed877ab1c5e7262uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf10d27ccu, 0x3ec0u, 0x415cu, 0x8ed877ab1c5e7262uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).addAttribute(a0, a1, a2, a3, a4) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).clear() } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IMXAttributesImpl).removeAttribute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).setAttribute(a0, a1, a2, a3, a4, a5) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).setLocalName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).setQName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).setType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).setURI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMXAttributesImpl).setValue(a0, a1) } },
            ))
        }
    }
}

private fun abiIMXNamespaceManager_3(self: COpaquePointer?, a0: Short): Int = method(self, 3).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMXNamespaceManager_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXNamespaceManager_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMXNamespaceManager_6(self: COpaquePointer?): Int = method(self, 6).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMXNamespaceManager_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMXNamespaceManager_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMXNamespaceManager_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMXNamespaceManager_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIMXNamespaceManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiIMXNamespaceManager_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IMXNamespaceManager(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun putAllowOverride(fOverride: Short): Int = checkHresult(abiIMXNamespaceManager_3(ptr, fOverride))
    fun getAllowOverride(fOverride: CPointer<*>?): Int = checkHresult(abiIMXNamespaceManager_4(ptr, fOverride))
    fun getAllowOverride(fOverride: CValuesRef<*>?): Int = memScoped { getAllowOverride(fOverride?.getPointer(this)) }
    fun reset(): Int = checkHresult(abiIMXNamespaceManager_5(ptr))
    fun pushContext(): Int = checkHresult(abiIMXNamespaceManager_6(ptr))
    fun pushNodeContext(contextNode: CPointer<*>?, fDeep: Short): Int = checkHresult(abiIMXNamespaceManager_7(ptr, contextNode, fDeep))
    fun pushNodeContext(contextNode: CValuesRef<*>?, fDeep: Short): Int = memScoped { pushNodeContext(contextNode?.getPointer(this), fDeep) }
    fun popContext(): Int = checkHresult(abiIMXNamespaceManager_8(ptr))
    fun declarePrefix(prefix: CPointer<*>?, namespaceURI: CPointer<*>?): Int = checkHresult(abiIMXNamespaceManager_9(ptr, prefix, namespaceURI))
    fun declarePrefix(prefix: CValuesRef<*>?, namespaceURI: CValuesRef<*>?): Int = memScoped { declarePrefix(prefix?.getPointer(this), namespaceURI?.getPointer(this)) }
    fun getDeclaredPrefix(nIndex: Int, pwchPrefix: CPointer<*>?, pcchPrefix: CPointer<*>?): Int = checkHresult(abiIMXNamespaceManager_10(ptr, nIndex, pwchPrefix, pcchPrefix))
    fun getDeclaredPrefix(nIndex: Int, pwchPrefix: CValuesRef<*>?, pcchPrefix: CValuesRef<*>?): Int = memScoped { getDeclaredPrefix(nIndex, pwchPrefix?.getPointer(this), pcchPrefix?.getPointer(this)) }
    fun getPrefix(pwszNamespaceURI: CPointer<*>?, nIndex: Int, pwchPrefix: CPointer<*>?, pcchPrefix: CPointer<*>?): Int = checkHresult(abiIMXNamespaceManager_11(ptr, pwszNamespaceURI, nIndex, pwchPrefix, pcchPrefix))
    fun getPrefix(pwszNamespaceURI: CValuesRef<*>?, nIndex: Int, pwchPrefix: CValuesRef<*>?, pcchPrefix: CValuesRef<*>?): Int = memScoped { getPrefix(pwszNamespaceURI?.getPointer(this), nIndex, pwchPrefix?.getPointer(this), pcchPrefix?.getPointer(this)) }
    fun getURI(pwchPrefix: CPointer<*>?, pContextNode: CPointer<*>?, pwchUri: CPointer<*>?, pcchUri: CPointer<*>?): Int = checkHresult(abiIMXNamespaceManager_12(ptr, pwchPrefix, pContextNode, pwchUri, pcchUri))
    fun getURI(pwchPrefix: CValuesRef<*>?, pContextNode: CValuesRef<*>?, pwchUri: CValuesRef<*>?, pcchUri: CValuesRef<*>?): Int = memScoped { getURI(pwchPrefix?.getPointer(this), pContextNode?.getPointer(this), pwchUri?.getPointer(this), pcchUri?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc90352f6u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL)
    }
}

interface IMXNamespaceManagerImpl {
    fun putAllowOverride(fOverride: Short): Int
    fun getAllowOverride(fOverride: COpaquePointer?): Int
    fun reset(): Int
    fun pushContext(): Int
    fun pushNodeContext(contextNode: COpaquePointer?, fDeep: Short): Int
    fun popContext(): Int
    fun declarePrefix(prefix: COpaquePointer?, namespaceURI: COpaquePointer?): Int
    fun getDeclaredPrefix(nIndex: Int, pwchPrefix: COpaquePointer?, pcchPrefix: COpaquePointer?): Int
    fun getPrefix(pwszNamespaceURI: COpaquePointer?, nIndex: Int, pwchPrefix: COpaquePointer?, pcchPrefix: COpaquePointer?): Int
    fun getURI(pwchPrefix: COpaquePointer?, pContextNode: COpaquePointer?, pwchUri: COpaquePointer?, pcchUri: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc90352f6u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc90352f6u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMXNamespaceManagerImpl).putAllowOverride(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXNamespaceManagerImpl).getAllowOverride(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMXNamespaceManagerImpl).reset() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMXNamespaceManagerImpl).pushContext() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IMXNamespaceManagerImpl).pushNodeContext(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMXNamespaceManagerImpl).popContext() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMXNamespaceManagerImpl).declarePrefix(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IMXNamespaceManagerImpl).getDeclaredPrefix(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMXNamespaceManagerImpl).getPrefix(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IMXNamespaceManagerImpl).getURI(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIMXNamespacePrefixes_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIMXNamespacePrefixes_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXNamespacePrefixes_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMXNamespacePrefixes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_item(index: Int, prefix: CPointer<*>?): Int = checkHresult(abiIMXNamespacePrefixes_7(ptr, index, prefix))
    fun get_item(index: Int, prefix: CValuesRef<*>?): Int = memScoped { get_item(index, prefix?.getPointer(this)) }
    fun get_length(length: CPointer<*>?): Int = checkHresult(abiIMXNamespacePrefixes_8(ptr, length))
    fun get_length(length: CValuesRef<*>?): Int = memScoped { get_length(length?.getPointer(this)) }
    fun get__newEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIMXNamespacePrefixes_9(ptr, ppUnk))
    fun get__newEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__newEnum(ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc90352f4u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL)
    }
}

interface IMXNamespacePrefixesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_item(index: Int, prefix: COpaquePointer?): Int
    fun get_length(length: COpaquePointer?): Int
    fun get__newEnum(ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc90352f4u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc90352f4u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXNamespacePrefixesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMXNamespacePrefixesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMXNamespacePrefixesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMXNamespacePrefixesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IMXNamespacePrefixesImpl).get_item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXNamespacePrefixesImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXNamespacePrefixesImpl).get__newEnum(a0) } },
            ))
        }
    }
}

private fun abiIMXReaderControl_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMXReaderControl_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIMXReaderControl_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMXReaderControl(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun abort(): Int = checkHresult(abiIMXReaderControl_7(ptr))
    fun resume(): Int = checkHresult(abiIMXReaderControl_8(ptr))
    fun suspend(): Int = checkHresult(abiIMXReaderControl_9(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x808f4e35u, 0x8d5au, 0x4fbeu, 0x846633a41279ed30uL)
    }
}

interface IMXReaderControlImpl : windows.win32.system.com.IDispatchImpl {
    fun abort(): Int
    fun resume(): Int
    fun suspend(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x808f4e35u, 0x8d5au, 0x4fbeu, 0x846633a41279ed30uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x808f4e35u, 0x8d5au, 0x4fbeu, 0x846633a41279ed30uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXReaderControlImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMXReaderControlImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMXReaderControlImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMXReaderControlImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMXReaderControlImpl).abort() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMXReaderControlImpl).resume() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMXReaderControlImpl).suspend() } },
            ))
        }
    }
}

private fun abiIMXSchemaDeclHandler_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMXSchemaDeclHandler(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun schemaElementDecl(oSchemaElement: CPointer<*>?): Int = checkHresult(abiIMXSchemaDeclHandler_7(ptr, oSchemaElement))
    fun schemaElementDecl(oSchemaElement: CValuesRef<*>?): Int = memScoped { schemaElementDecl(oSchemaElement?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa4bb38cu, 0xfaf9u, 0x4ccau, 0x9302d1dd0fe520dbuL)
    }
}

interface IMXSchemaDeclHandlerImpl : windows.win32.system.com.IDispatchImpl {
    fun schemaElementDecl(oSchemaElement: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xfa4bb38cu, 0xfaf9u, 0x4ccau, 0x9302d1dd0fe520dbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xfa4bb38cu, 0xfaf9u, 0x4ccau, 0x9302d1dd0fe520dbuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXSchemaDeclHandlerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMXSchemaDeclHandlerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMXSchemaDeclHandlerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMXSchemaDeclHandlerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXSchemaDeclHandlerImpl).schemaElementDecl(a0) } },
            ))
        }
    }
}

private fun abiIMXWriter_7(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMXWriter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXWriter_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXWriter_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXWriter_11(self: COpaquePointer?, a0: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMXWriter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXWriter_13(self: COpaquePointer?, a0: Short): Int = method(self, 13).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMXWriter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXWriter_15(self: COpaquePointer?, a0: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMXWriter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXWriter_17(self: COpaquePointer?, a0: Short): Int = method(self, 17).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMXWriter_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXWriter_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXWriter_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXWriter_21(self: COpaquePointer?, a0: Short): Int = method(self, 21).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIMXWriter_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXWriter_23(self: COpaquePointer?): Int = method(self, 23).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IMXWriter(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_output(varDestination: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMXWriter_7(ptr, varDestination))
    fun get_output(varDestination: CPointer<*>?): Int = checkHresult(abiIMXWriter_8(ptr, varDestination))
    fun get_output(varDestination: CValuesRef<*>?): Int = memScoped { get_output(varDestination?.getPointer(this)) }
    fun put_encoding(strEncoding: CPointer<*>?): Int = checkHresult(abiIMXWriter_9(ptr, strEncoding))
    fun put_encoding(strEncoding: CValuesRef<*>?): Int = memScoped { put_encoding(strEncoding?.getPointer(this)) }
    fun get_encoding(strEncoding: CPointer<*>?): Int = checkHresult(abiIMXWriter_10(ptr, strEncoding))
    fun get_encoding(strEncoding: CValuesRef<*>?): Int = memScoped { get_encoding(strEncoding?.getPointer(this)) }
    fun put_byteOrderMark(fWriteByteOrderMark: Short): Int = checkHresult(abiIMXWriter_11(ptr, fWriteByteOrderMark))
    fun get_byteOrderMark(fWriteByteOrderMark: CPointer<*>?): Int = checkHresult(abiIMXWriter_12(ptr, fWriteByteOrderMark))
    fun get_byteOrderMark(fWriteByteOrderMark: CValuesRef<*>?): Int = memScoped { get_byteOrderMark(fWriteByteOrderMark?.getPointer(this)) }
    fun put_indent(fIndentMode: Short): Int = checkHresult(abiIMXWriter_13(ptr, fIndentMode))
    fun get_indent(fIndentMode: CPointer<*>?): Int = checkHresult(abiIMXWriter_14(ptr, fIndentMode))
    fun get_indent(fIndentMode: CValuesRef<*>?): Int = memScoped { get_indent(fIndentMode?.getPointer(this)) }
    fun put_standalone(fValue: Short): Int = checkHresult(abiIMXWriter_15(ptr, fValue))
    fun get_standalone(fValue: CPointer<*>?): Int = checkHresult(abiIMXWriter_16(ptr, fValue))
    fun get_standalone(fValue: CValuesRef<*>?): Int = memScoped { get_standalone(fValue?.getPointer(this)) }
    fun put_omitXMLDeclaration(fValue: Short): Int = checkHresult(abiIMXWriter_17(ptr, fValue))
    fun get_omitXMLDeclaration(fValue: CPointer<*>?): Int = checkHresult(abiIMXWriter_18(ptr, fValue))
    fun get_omitXMLDeclaration(fValue: CValuesRef<*>?): Int = memScoped { get_omitXMLDeclaration(fValue?.getPointer(this)) }
    fun put_version(strVersion: CPointer<*>?): Int = checkHresult(abiIMXWriter_19(ptr, strVersion))
    fun put_version(strVersion: CValuesRef<*>?): Int = memScoped { put_version(strVersion?.getPointer(this)) }
    fun get_version(strVersion: CPointer<*>?): Int = checkHresult(abiIMXWriter_20(ptr, strVersion))
    fun get_version(strVersion: CValuesRef<*>?): Int = memScoped { get_version(strVersion?.getPointer(this)) }
    fun put_disableOutputEscaping(fValue: Short): Int = checkHresult(abiIMXWriter_21(ptr, fValue))
    fun get_disableOutputEscaping(fValue: CPointer<*>?): Int = checkHresult(abiIMXWriter_22(ptr, fValue))
    fun get_disableOutputEscaping(fValue: CValuesRef<*>?): Int = memScoped { get_disableOutputEscaping(fValue?.getPointer(this)) }
    fun flush(): Int = checkHresult(abiIMXWriter_23(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d7ff4bau, 0x1565u, 0x4ea8u, 0x94e16e724a46f98duL)
    }
}

interface IMXWriterImpl : windows.win32.system.com.IDispatchImpl {
    fun get_output(varDestination: COpaquePointer?): Int
    fun put_encoding(strEncoding: COpaquePointer?): Int
    fun get_encoding(strEncoding: COpaquePointer?): Int
    fun put_byteOrderMark(fWriteByteOrderMark: Short): Int
    fun get_byteOrderMark(fWriteByteOrderMark: COpaquePointer?): Int
    fun put_indent(fIndentMode: Short): Int
    fun get_indent(fIndentMode: COpaquePointer?): Int
    fun put_standalone(fValue: Short): Int
    fun get_standalone(fValue: COpaquePointer?): Int
    fun put_omitXMLDeclaration(fValue: Short): Int
    fun get_omitXMLDeclaration(fValue: COpaquePointer?): Int
    fun put_version(strVersion: COpaquePointer?): Int
    fun get_version(strVersion: COpaquePointer?): Int
    fun put_disableOutputEscaping(fValue: Short): Int
    fun get_disableOutputEscaping(fValue: COpaquePointer?): Int
    fun flush(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x4d7ff4bau, 0x1565u, 0x4ea8u, 0x94e16e724a46f98duL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x4d7ff4bau, 0x1565u, 0x4ea8u, 0x94e16e724a46f98duL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).get_output(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).put_encoding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).get_encoding(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMXWriterImpl).put_byteOrderMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).get_byteOrderMark(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMXWriterImpl).put_indent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).get_indent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMXWriterImpl).put_standalone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).get_standalone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMXWriterImpl).put_omitXMLDeclaration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).get_omitXMLDeclaration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).put_version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).get_version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IMXWriterImpl).put_disableOutputEscaping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).get_disableOutputEscaping(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IMXWriterImpl).flush() } },
            ))
        }
    }
}

private fun abiIMXXMLFilter_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMXXMLFilter_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIMXXMLFilter_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIMXXMLFilter_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIMXXMLFilter_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXXMLFilter_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXXMLFilter_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXXMLFilter_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXXMLFilter_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXXMLFilter_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXXMLFilter_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIMXXMLFilter_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IMXXMLFilter(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun getFeature(strName: CPointer<*>?, fValue: CPointer<*>?): Int = checkHresult(abiIMXXMLFilter_7(ptr, strName, fValue))
    fun getFeature(strName: CValuesRef<*>?, fValue: CValuesRef<*>?): Int = memScoped { getFeature(strName?.getPointer(this), fValue?.getPointer(this)) }
    fun putFeature(strName: CPointer<*>?, fValue: Short): Int = checkHresult(abiIMXXMLFilter_8(ptr, strName, fValue))
    fun putFeature(strName: CValuesRef<*>?, fValue: Short): Int = memScoped { putFeature(strName?.getPointer(this), fValue) }
    fun getProperty(strName: CPointer<*>?, varValue: CPointer<*>?): Int = checkHresult(abiIMXXMLFilter_9(ptr, strName, varValue))
    fun getProperty(strName: CValuesRef<*>?, varValue: CValuesRef<*>?): Int = memScoped { getProperty(strName?.getPointer(this), varValue?.getPointer(this)) }
    fun putProperty(strName: CPointer<*>?, varValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIMXXMLFilter_10(ptr, strName, varValue))
    fun putProperty(strName: CValuesRef<*>?, varValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { putProperty(strName?.getPointer(this), varValue) }
    fun get_entityResolver(oResolver: CPointer<*>?): Int = checkHresult(abiIMXXMLFilter_11(ptr, oResolver))
    fun get_entityResolver(oResolver: CValuesRef<*>?): Int = memScoped { get_entityResolver(oResolver?.getPointer(this)) }
    fun putref_entityResolver(oResolver: CPointer<*>?): Int = checkHresult(abiIMXXMLFilter_12(ptr, oResolver))
    fun putref_entityResolver(oResolver: CValuesRef<*>?): Int = memScoped { putref_entityResolver(oResolver?.getPointer(this)) }
    fun get_contentHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIMXXMLFilter_13(ptr, oHandler))
    fun get_contentHandler(oHandler: CValuesRef<*>?): Int = memScoped { get_contentHandler(oHandler?.getPointer(this)) }
    fun putref_contentHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIMXXMLFilter_14(ptr, oHandler))
    fun putref_contentHandler(oHandler: CValuesRef<*>?): Int = memScoped { putref_contentHandler(oHandler?.getPointer(this)) }
    fun get_dtdHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIMXXMLFilter_15(ptr, oHandler))
    fun get_dtdHandler(oHandler: CValuesRef<*>?): Int = memScoped { get_dtdHandler(oHandler?.getPointer(this)) }
    fun putref_dtdHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIMXXMLFilter_16(ptr, oHandler))
    fun putref_dtdHandler(oHandler: CValuesRef<*>?): Int = memScoped { putref_dtdHandler(oHandler?.getPointer(this)) }
    fun get_errorHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIMXXMLFilter_17(ptr, oHandler))
    fun get_errorHandler(oHandler: CValuesRef<*>?): Int = memScoped { get_errorHandler(oHandler?.getPointer(this)) }
    fun putref_errorHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIMXXMLFilter_18(ptr, oHandler))
    fun putref_errorHandler(oHandler: CValuesRef<*>?): Int = memScoped { putref_errorHandler(oHandler?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc90352f7u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL)
    }
}

interface IMXXMLFilterImpl : windows.win32.system.com.IDispatchImpl {
    fun getFeature(strName: COpaquePointer?, fValue: COpaquePointer?): Int
    fun putFeature(strName: COpaquePointer?, fValue: Short): Int
    fun getProperty(strName: COpaquePointer?, varValue: COpaquePointer?): Int
    fun get_entityResolver(oResolver: COpaquePointer?): Int
    fun putref_entityResolver(oResolver: COpaquePointer?): Int
    fun get_contentHandler(oHandler: COpaquePointer?): Int
    fun putref_contentHandler(oHandler: COpaquePointer?): Int
    fun get_dtdHandler(oHandler: COpaquePointer?): Int
    fun putref_dtdHandler(oHandler: COpaquePointer?): Int
    fun get_errorHandler(oHandler: COpaquePointer?): Int
    fun putref_errorHandler(oHandler: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc90352f7u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc90352f7u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).getFeature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IMXXMLFilterImpl).putFeature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).getProperty(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).get_entityResolver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).putref_entityResolver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).get_contentHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).putref_contentHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).get_dtdHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).putref_dtdHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).get_errorHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IMXXMLFilterImpl).putref_errorHandler(a0) } },
            ))
        }
    }
}

private fun abiISAXAttributes_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXAttributes_4(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISAXAttributes_5(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISAXAttributes_6(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISAXAttributes_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiISAXAttributes_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4))

private fun abiISAXAttributes_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2))

private fun abiISAXAttributes_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISAXAttributes_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), address(a5))

private fun abiISAXAttributes_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

private fun abiISAXAttributes_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiISAXAttributes_14(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), address(a5))

private fun abiISAXAttributes_15(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), address(a3))

open class ISAXAttributes(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun getLength(pnLength: CPointer<*>?): Int = checkHresult(abiISAXAttributes_3(ptr, pnLength))
    fun getLength(pnLength: CValuesRef<*>?): Int = memScoped { getLength(pnLength?.getPointer(this)) }
    fun getURI(nIndex: Int, ppwchUri: CPointer<*>?, pcchUri: CPointer<*>?): Int = checkHresult(abiISAXAttributes_4(ptr, nIndex, ppwchUri, pcchUri))
    fun getURI(nIndex: Int, ppwchUri: CValuesRef<*>?, pcchUri: CValuesRef<*>?): Int = memScoped { getURI(nIndex, ppwchUri?.getPointer(this), pcchUri?.getPointer(this)) }
    fun getLocalName(nIndex: Int, ppwchLocalName: CPointer<*>?, pcchLocalName: CPointer<*>?): Int = checkHresult(abiISAXAttributes_5(ptr, nIndex, ppwchLocalName, pcchLocalName))
    fun getLocalName(nIndex: Int, ppwchLocalName: CValuesRef<*>?, pcchLocalName: CValuesRef<*>?): Int = memScoped { getLocalName(nIndex, ppwchLocalName?.getPointer(this), pcchLocalName?.getPointer(this)) }
    fun getQName(nIndex: Int, ppwchQName: CPointer<*>?, pcchQName: CPointer<*>?): Int = checkHresult(abiISAXAttributes_6(ptr, nIndex, ppwchQName, pcchQName))
    fun getQName(nIndex: Int, ppwchQName: CValuesRef<*>?, pcchQName: CValuesRef<*>?): Int = memScoped { getQName(nIndex, ppwchQName?.getPointer(this), pcchQName?.getPointer(this)) }
    fun getName(nIndex: Int, ppwchUri: CPointer<*>?, pcchUri: CPointer<*>?, ppwchLocalName: CPointer<*>?, pcchLocalName: CPointer<*>?, ppwchQName: CPointer<*>?, pcchQName: CPointer<*>?): Int = checkHresult(abiISAXAttributes_7(ptr, nIndex, ppwchUri, pcchUri, ppwchLocalName, pcchLocalName, ppwchQName, pcchQName))
    fun getName(nIndex: Int, ppwchUri: CValuesRef<*>?, pcchUri: CValuesRef<*>?, ppwchLocalName: CValuesRef<*>?, pcchLocalName: CValuesRef<*>?, ppwchQName: CValuesRef<*>?, pcchQName: CValuesRef<*>?): Int = memScoped { getName(nIndex, ppwchUri?.getPointer(this), pcchUri?.getPointer(this), ppwchLocalName?.getPointer(this), pcchLocalName?.getPointer(this), ppwchQName?.getPointer(this), pcchQName?.getPointer(this)) }
    fun getIndexFromName(pwchUri: CPointer<*>?, cchUri: Int, pwchLocalName: CPointer<*>?, cchLocalName: Int, pnIndex: CPointer<*>?): Int = checkHresult(abiISAXAttributes_8(ptr, pwchUri, cchUri, pwchLocalName, cchLocalName, pnIndex))
    fun getIndexFromName(pwchUri: CValuesRef<*>?, cchUri: Int, pwchLocalName: CValuesRef<*>?, cchLocalName: Int, pnIndex: CValuesRef<*>?): Int = memScoped { getIndexFromName(pwchUri?.getPointer(this), cchUri, pwchLocalName?.getPointer(this), cchLocalName, pnIndex?.getPointer(this)) }
    fun getIndexFromQName(pwchQName: CPointer<*>?, cchQName: Int, pnIndex: CPointer<*>?): Int = checkHresult(abiISAXAttributes_9(ptr, pwchQName, cchQName, pnIndex))
    fun getIndexFromQName(pwchQName: CValuesRef<*>?, cchQName: Int, pnIndex: CValuesRef<*>?): Int = memScoped { getIndexFromQName(pwchQName?.getPointer(this), cchQName, pnIndex?.getPointer(this)) }
    fun getType(nIndex: Int, ppwchType: CPointer<*>?, pcchType: CPointer<*>?): Int = checkHresult(abiISAXAttributes_10(ptr, nIndex, ppwchType, pcchType))
    fun getType(nIndex: Int, ppwchType: CValuesRef<*>?, pcchType: CValuesRef<*>?): Int = memScoped { getType(nIndex, ppwchType?.getPointer(this), pcchType?.getPointer(this)) }
    fun getTypeFromName(pwchUri: CPointer<*>?, cchUri: Int, pwchLocalName: CPointer<*>?, cchLocalName: Int, ppwchType: CPointer<*>?, pcchType: CPointer<*>?): Int = checkHresult(abiISAXAttributes_11(ptr, pwchUri, cchUri, pwchLocalName, cchLocalName, ppwchType, pcchType))
    fun getTypeFromName(pwchUri: CValuesRef<*>?, cchUri: Int, pwchLocalName: CValuesRef<*>?, cchLocalName: Int, ppwchType: CValuesRef<*>?, pcchType: CValuesRef<*>?): Int = memScoped { getTypeFromName(pwchUri?.getPointer(this), cchUri, pwchLocalName?.getPointer(this), cchLocalName, ppwchType?.getPointer(this), pcchType?.getPointer(this)) }
    fun getTypeFromQName(pwchQName: CPointer<*>?, cchQName: Int, ppwchType: CPointer<*>?, pcchType: CPointer<*>?): Int = checkHresult(abiISAXAttributes_12(ptr, pwchQName, cchQName, ppwchType, pcchType))
    fun getTypeFromQName(pwchQName: CValuesRef<*>?, cchQName: Int, ppwchType: CValuesRef<*>?, pcchType: CValuesRef<*>?): Int = memScoped { getTypeFromQName(pwchQName?.getPointer(this), cchQName, ppwchType?.getPointer(this), pcchType?.getPointer(this)) }
    fun getValue(nIndex: Int, ppwchValue: CPointer<*>?, pcchValue: CPointer<*>?): Int = checkHresult(abiISAXAttributes_13(ptr, nIndex, ppwchValue, pcchValue))
    fun getValue(nIndex: Int, ppwchValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): Int = memScoped { getValue(nIndex, ppwchValue?.getPointer(this), pcchValue?.getPointer(this)) }
    fun getValueFromName(pwchUri: CPointer<*>?, cchUri: Int, pwchLocalName: CPointer<*>?, cchLocalName: Int, ppwchValue: CPointer<*>?, pcchValue: CPointer<*>?): Int = checkHresult(abiISAXAttributes_14(ptr, pwchUri, cchUri, pwchLocalName, cchLocalName, ppwchValue, pcchValue))
    fun getValueFromName(pwchUri: CValuesRef<*>?, cchUri: Int, pwchLocalName: CValuesRef<*>?, cchLocalName: Int, ppwchValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): Int = memScoped { getValueFromName(pwchUri?.getPointer(this), cchUri, pwchLocalName?.getPointer(this), cchLocalName, ppwchValue?.getPointer(this), pcchValue?.getPointer(this)) }
    fun getValueFromQName(pwchQName: CPointer<*>?, cchQName: Int, ppwchValue: CPointer<*>?, pcchValue: CPointer<*>?): Int = checkHresult(abiISAXAttributes_15(ptr, pwchQName, cchQName, ppwchValue, pcchValue))
    fun getValueFromQName(pwchQName: CValuesRef<*>?, cchQName: Int, ppwchValue: CValuesRef<*>?, pcchValue: CValuesRef<*>?): Int = memScoped { getValueFromQName(pwchQName?.getPointer(this), cchQName, ppwchValue?.getPointer(this), pcchValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf078abe1u, 0x45d2u, 0x4832u, 0x91ea4466ce2f25c9uL)
    }
}

interface ISAXAttributesImpl {
    fun getLength(pnLength: COpaquePointer?): Int
    fun getURI(nIndex: Int, ppwchUri: COpaquePointer?, pcchUri: COpaquePointer?): Int
    fun getLocalName(nIndex: Int, ppwchLocalName: COpaquePointer?, pcchLocalName: COpaquePointer?): Int
    fun getQName(nIndex: Int, ppwchQName: COpaquePointer?, pcchQName: COpaquePointer?): Int
    fun getName(nIndex: Int, ppwchUri: COpaquePointer?, pcchUri: COpaquePointer?, ppwchLocalName: COpaquePointer?, pcchLocalName: COpaquePointer?, ppwchQName: COpaquePointer?, pcchQName: COpaquePointer?): Int
    fun getIndexFromName(pwchUri: COpaquePointer?, cchUri: Int, pwchLocalName: COpaquePointer?, cchLocalName: Int, pnIndex: COpaquePointer?): Int
    fun getIndexFromQName(pwchQName: COpaquePointer?, cchQName: Int, pnIndex: COpaquePointer?): Int
    fun getType(nIndex: Int, ppwchType: COpaquePointer?, pcchType: COpaquePointer?): Int
    fun getTypeFromName(pwchUri: COpaquePointer?, cchUri: Int, pwchLocalName: COpaquePointer?, cchLocalName: Int, ppwchType: COpaquePointer?, pcchType: COpaquePointer?): Int
    fun getTypeFromQName(pwchQName: COpaquePointer?, cchQName: Int, ppwchType: COpaquePointer?, pcchType: COpaquePointer?): Int
    fun getValue(nIndex: Int, ppwchValue: COpaquePointer?, pcchValue: COpaquePointer?): Int
    fun getValueFromName(pwchUri: COpaquePointer?, cchUri: Int, pwchLocalName: COpaquePointer?, cchLocalName: Int, ppwchValue: COpaquePointer?, pcchValue: COpaquePointer?): Int
    fun getValueFromQName(pwchQName: COpaquePointer?, cchQName: Int, ppwchValue: COpaquePointer?, pcchValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf078abe1u, 0x45d2u, 0x4832u, 0x91ea4466ce2f25c9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf078abe1u, 0x45d2u, 0x4832u, 0x91ea4466ce2f25c9uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getURI(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getLocalName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getQName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getName(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getIndexFromName(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getIndexFromQName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getType(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getTypeFromName(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getTypeFromQName(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getValue(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getValueFromName(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as ISAXAttributesImpl).getValueFromQName(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiISAXContentHandler_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXContentHandler_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISAXContentHandler_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISAXContentHandler_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

private fun abiISAXContentHandler_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISAXContentHandler_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), a5, address(a6))

private fun abiISAXContentHandler_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), a5)

private fun abiISAXContentHandler_10(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISAXContentHandler_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISAXContentHandler_12(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

private fun abiISAXContentHandler_13(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ISAXContentHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun putDocumentLocator(pLocator: CPointer<*>?): Int = checkHresult(abiISAXContentHandler_3(ptr, pLocator))
    fun putDocumentLocator(pLocator: CValuesRef<*>?): Int = memScoped { putDocumentLocator(pLocator?.getPointer(this)) }
    fun startDocument(): Int = checkHresult(abiISAXContentHandler_4(ptr))
    fun endDocument(): Int = checkHresult(abiISAXContentHandler_5(ptr))
    fun startPrefixMapping(pwchPrefix: CPointer<*>?, cchPrefix: Int, pwchUri: CPointer<*>?, cchUri: Int): Int = checkHresult(abiISAXContentHandler_6(ptr, pwchPrefix, cchPrefix, pwchUri, cchUri))
    fun startPrefixMapping(pwchPrefix: CValuesRef<*>?, cchPrefix: Int, pwchUri: CValuesRef<*>?, cchUri: Int): Int = memScoped { startPrefixMapping(pwchPrefix?.getPointer(this), cchPrefix, pwchUri?.getPointer(this), cchUri) }
    fun endPrefixMapping(pwchPrefix: CPointer<*>?, cchPrefix: Int): Int = checkHresult(abiISAXContentHandler_7(ptr, pwchPrefix, cchPrefix))
    fun endPrefixMapping(pwchPrefix: CValuesRef<*>?, cchPrefix: Int): Int = memScoped { endPrefixMapping(pwchPrefix?.getPointer(this), cchPrefix) }
    fun startElement(pwchNamespaceUri: CPointer<*>?, cchNamespaceUri: Int, pwchLocalName: CPointer<*>?, cchLocalName: Int, pwchQName: CPointer<*>?, cchQName: Int, pAttributes: CPointer<*>?): Int = checkHresult(abiISAXContentHandler_8(ptr, pwchNamespaceUri, cchNamespaceUri, pwchLocalName, cchLocalName, pwchQName, cchQName, pAttributes))
    fun startElement(pwchNamespaceUri: CValuesRef<*>?, cchNamespaceUri: Int, pwchLocalName: CValuesRef<*>?, cchLocalName: Int, pwchQName: CValuesRef<*>?, cchQName: Int, pAttributes: CValuesRef<*>?): Int = memScoped { startElement(pwchNamespaceUri?.getPointer(this), cchNamespaceUri, pwchLocalName?.getPointer(this), cchLocalName, pwchQName?.getPointer(this), cchQName, pAttributes?.getPointer(this)) }
    fun endElement(pwchNamespaceUri: CPointer<*>?, cchNamespaceUri: Int, pwchLocalName: CPointer<*>?, cchLocalName: Int, pwchQName: CPointer<*>?, cchQName: Int): Int = checkHresult(abiISAXContentHandler_9(ptr, pwchNamespaceUri, cchNamespaceUri, pwchLocalName, cchLocalName, pwchQName, cchQName))
    fun endElement(pwchNamespaceUri: CValuesRef<*>?, cchNamespaceUri: Int, pwchLocalName: CValuesRef<*>?, cchLocalName: Int, pwchQName: CValuesRef<*>?, cchQName: Int): Int = memScoped { endElement(pwchNamespaceUri?.getPointer(this), cchNamespaceUri, pwchLocalName?.getPointer(this), cchLocalName, pwchQName?.getPointer(this), cchQName) }
    fun characters(pwchChars: CPointer<*>?, cchChars: Int): Int = checkHresult(abiISAXContentHandler_10(ptr, pwchChars, cchChars))
    fun characters(pwchChars: CValuesRef<*>?, cchChars: Int): Int = memScoped { characters(pwchChars?.getPointer(this), cchChars) }
    fun ignorableWhitespace(pwchChars: CPointer<*>?, cchChars: Int): Int = checkHresult(abiISAXContentHandler_11(ptr, pwchChars, cchChars))
    fun ignorableWhitespace(pwchChars: CValuesRef<*>?, cchChars: Int): Int = memScoped { ignorableWhitespace(pwchChars?.getPointer(this), cchChars) }
    fun processingInstruction(pwchTarget: CPointer<*>?, cchTarget: Int, pwchData: CPointer<*>?, cchData: Int): Int = checkHresult(abiISAXContentHandler_12(ptr, pwchTarget, cchTarget, pwchData, cchData))
    fun processingInstruction(pwchTarget: CValuesRef<*>?, cchTarget: Int, pwchData: CValuesRef<*>?, cchData: Int): Int = memScoped { processingInstruction(pwchTarget?.getPointer(this), cchTarget, pwchData?.getPointer(this), cchData) }
    fun skippedEntity(pwchName: CPointer<*>?, cchName: Int): Int = checkHresult(abiISAXContentHandler_13(ptr, pwchName, cchName))
    fun skippedEntity(pwchName: CValuesRef<*>?, cchName: Int): Int = memScoped { skippedEntity(pwchName?.getPointer(this), cchName) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1545cdfau, 0x9e4eu, 0x4497u, 0xa8a42bf7d0112c44uL)
    }
}

interface ISAXContentHandlerImpl {
    fun putDocumentLocator(pLocator: COpaquePointer?): Int
    fun startDocument(): Int
    fun endDocument(): Int
    fun startPrefixMapping(pwchPrefix: COpaquePointer?, cchPrefix: Int, pwchUri: COpaquePointer?, cchUri: Int): Int
    fun endPrefixMapping(pwchPrefix: COpaquePointer?, cchPrefix: Int): Int
    fun startElement(pwchNamespaceUri: COpaquePointer?, cchNamespaceUri: Int, pwchLocalName: COpaquePointer?, cchLocalName: Int, pwchQName: COpaquePointer?, cchQName: Int, pAttributes: COpaquePointer?): Int
    fun endElement(pwchNamespaceUri: COpaquePointer?, cchNamespaceUri: Int, pwchLocalName: COpaquePointer?, cchLocalName: Int, pwchQName: COpaquePointer?, cchQName: Int): Int
    fun characters(pwchChars: COpaquePointer?, cchChars: Int): Int
    fun ignorableWhitespace(pwchChars: COpaquePointer?, cchChars: Int): Int
    fun processingInstruction(pwchTarget: COpaquePointer?, cchTarget: Int, pwchData: COpaquePointer?, cchData: Int): Int
    fun skippedEntity(pwchName: COpaquePointer?, cchName: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1545cdfau, 0x9e4eu, 0x4497u, 0xa8a42bf7d0112c44uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1545cdfau, 0x9e4eu, 0x4497u, 0xa8a42bf7d0112c44uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXContentHandlerImpl).putDocumentLocator(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISAXContentHandlerImpl).startDocument() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISAXContentHandlerImpl).endDocument() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ISAXContentHandlerImpl).startPrefixMapping(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISAXContentHandlerImpl).endPrefixMapping(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int, a6: COpaquePointer? -> implemented(self) { (it as ISAXContentHandlerImpl).startElement(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as ISAXContentHandlerImpl).endElement(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISAXContentHandlerImpl).characters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISAXContentHandlerImpl).ignorableWhitespace(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ISAXContentHandlerImpl).processingInstruction(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISAXContentHandlerImpl).skippedEntity(a0, a1) } },
            ))
        }
    }
}

private fun abiISAXDTDHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), a5)

private fun abiISAXDTDHandler_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?, a7: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), a5, address(a6), a7)

open class ISAXDTDHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun notationDecl(pwchName: CPointer<*>?, cchName: Int, pwchPublicId: CPointer<*>?, cchPublicId: Int, pwchSystemId: CPointer<*>?, cchSystemId: Int): Int = checkHresult(abiISAXDTDHandler_3(ptr, pwchName, cchName, pwchPublicId, cchPublicId, pwchSystemId, cchSystemId))
    fun notationDecl(pwchName: CValuesRef<*>?, cchName: Int, pwchPublicId: CValuesRef<*>?, cchPublicId: Int, pwchSystemId: CValuesRef<*>?, cchSystemId: Int): Int = memScoped { notationDecl(pwchName?.getPointer(this), cchName, pwchPublicId?.getPointer(this), cchPublicId, pwchSystemId?.getPointer(this), cchSystemId) }
    fun unparsedEntityDecl(pwchName: CPointer<*>?, cchName: Int, pwchPublicId: CPointer<*>?, cchPublicId: Int, pwchSystemId: CPointer<*>?, cchSystemId: Int, pwchNotationName: CPointer<*>?, cchNotationName: Int): Int = checkHresult(abiISAXDTDHandler_4(ptr, pwchName, cchName, pwchPublicId, cchPublicId, pwchSystemId, cchSystemId, pwchNotationName, cchNotationName))
    fun unparsedEntityDecl(pwchName: CValuesRef<*>?, cchName: Int, pwchPublicId: CValuesRef<*>?, cchPublicId: Int, pwchSystemId: CValuesRef<*>?, cchSystemId: Int, pwchNotationName: CValuesRef<*>?, cchNotationName: Int): Int = memScoped { unparsedEntityDecl(pwchName?.getPointer(this), cchName, pwchPublicId?.getPointer(this), cchPublicId, pwchSystemId?.getPointer(this), cchSystemId, pwchNotationName?.getPointer(this), cchNotationName) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe15c1bafu, 0xafb3u, 0x4d60u, 0x8c3619a8c45defeduL)
    }
}

interface ISAXDTDHandlerImpl {
    fun notationDecl(pwchName: COpaquePointer?, cchName: Int, pwchPublicId: COpaquePointer?, cchPublicId: Int, pwchSystemId: COpaquePointer?, cchSystemId: Int): Int
    fun unparsedEntityDecl(pwchName: COpaquePointer?, cchName: Int, pwchPublicId: COpaquePointer?, cchPublicId: Int, pwchSystemId: COpaquePointer?, cchSystemId: Int, pwchNotationName: COpaquePointer?, cchNotationName: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe15c1bafu, 0xafb3u, 0x4d60u, 0x8c3619a8c45defeduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe15c1bafu, 0xafb3u, 0x4d60u, 0x8c3619a8c45defeduL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as ISAXDTDHandlerImpl).notationDecl(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int, a6: COpaquePointer?, a7: Int -> implemented(self) { (it as ISAXDTDHandlerImpl).unparsedEntityDecl(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

private fun abiISAXDeclHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

private fun abiISAXDeclHandler_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int, a6: CPointer<*>?, a7: Int, a8: CPointer<*>?, a9: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), a5, address(a6), a7, address(a8), a9)

private fun abiISAXDeclHandler_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3)

private fun abiISAXDeclHandler_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), a5)

open class ISAXDeclHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun elementDecl(pwchName: CPointer<*>?, cchName: Int, pwchModel: CPointer<*>?, cchModel: Int): Int = checkHresult(abiISAXDeclHandler_3(ptr, pwchName, cchName, pwchModel, cchModel))
    fun elementDecl(pwchName: CValuesRef<*>?, cchName: Int, pwchModel: CValuesRef<*>?, cchModel: Int): Int = memScoped { elementDecl(pwchName?.getPointer(this), cchName, pwchModel?.getPointer(this), cchModel) }
    fun attributeDecl(pwchElementName: CPointer<*>?, cchElementName: Int, pwchAttributeName: CPointer<*>?, cchAttributeName: Int, pwchType: CPointer<*>?, cchType: Int, pwchValueDefault: CPointer<*>?, cchValueDefault: Int, pwchValue: CPointer<*>?, cchValue: Int): Int = checkHresult(abiISAXDeclHandler_4(ptr, pwchElementName, cchElementName, pwchAttributeName, cchAttributeName, pwchType, cchType, pwchValueDefault, cchValueDefault, pwchValue, cchValue))
    fun attributeDecl(pwchElementName: CValuesRef<*>?, cchElementName: Int, pwchAttributeName: CValuesRef<*>?, cchAttributeName: Int, pwchType: CValuesRef<*>?, cchType: Int, pwchValueDefault: CValuesRef<*>?, cchValueDefault: Int, pwchValue: CValuesRef<*>?, cchValue: Int): Int = memScoped { attributeDecl(pwchElementName?.getPointer(this), cchElementName, pwchAttributeName?.getPointer(this), cchAttributeName, pwchType?.getPointer(this), cchType, pwchValueDefault?.getPointer(this), cchValueDefault, pwchValue?.getPointer(this), cchValue) }
    fun internalEntityDecl(pwchName: CPointer<*>?, cchName: Int, pwchValue: CPointer<*>?, cchValue: Int): Int = checkHresult(abiISAXDeclHandler_5(ptr, pwchName, cchName, pwchValue, cchValue))
    fun internalEntityDecl(pwchName: CValuesRef<*>?, cchName: Int, pwchValue: CValuesRef<*>?, cchValue: Int): Int = memScoped { internalEntityDecl(pwchName?.getPointer(this), cchName, pwchValue?.getPointer(this), cchValue) }
    fun externalEntityDecl(pwchName: CPointer<*>?, cchName: Int, pwchPublicId: CPointer<*>?, cchPublicId: Int, pwchSystemId: CPointer<*>?, cchSystemId: Int): Int = checkHresult(abiISAXDeclHandler_6(ptr, pwchName, cchName, pwchPublicId, cchPublicId, pwchSystemId, cchSystemId))
    fun externalEntityDecl(pwchName: CValuesRef<*>?, cchName: Int, pwchPublicId: CValuesRef<*>?, cchPublicId: Int, pwchSystemId: CValuesRef<*>?, cchSystemId: Int): Int = memScoped { externalEntityDecl(pwchName?.getPointer(this), cchName, pwchPublicId?.getPointer(this), cchPublicId, pwchSystemId?.getPointer(this), cchSystemId) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x862629acu, 0x771au, 0x47b2u, 0x83374e6843c1be90uL)
    }
}

interface ISAXDeclHandlerImpl {
    fun elementDecl(pwchName: COpaquePointer?, cchName: Int, pwchModel: COpaquePointer?, cchModel: Int): Int
    fun attributeDecl(pwchElementName: COpaquePointer?, cchElementName: Int, pwchAttributeName: COpaquePointer?, cchAttributeName: Int, pwchType: COpaquePointer?, cchType: Int, pwchValueDefault: COpaquePointer?, cchValueDefault: Int, pwchValue: COpaquePointer?, cchValue: Int): Int
    fun internalEntityDecl(pwchName: COpaquePointer?, cchName: Int, pwchValue: COpaquePointer?, cchValue: Int): Int
    fun externalEntityDecl(pwchName: COpaquePointer?, cchName: Int, pwchPublicId: COpaquePointer?, cchPublicId: Int, pwchSystemId: COpaquePointer?, cchSystemId: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x862629acu, 0x771au, 0x47b2u, 0x83374e6843c1be90uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x862629acu, 0x771au, 0x47b2u, 0x83374e6843c1be90uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ISAXDeclHandlerImpl).elementDecl(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int, a6: COpaquePointer?, a7: Int, a8: COpaquePointer?, a9: Int -> implemented(self) { (it as ISAXDeclHandlerImpl).attributeDecl(a0, a1, a2, a3, a4, a5, a6, a7, a8, a9) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int -> implemented(self) { (it as ISAXDeclHandlerImpl).internalEntityDecl(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as ISAXDeclHandlerImpl).externalEntityDecl(a0, a1, a2, a3, a4, a5) } },
            ))
        }
    }
}

private fun abiISAXEntityResolver_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class ISAXEntityResolver(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun resolveEntity(pwchPublicId: CPointer<*>?, pwchSystemId: CPointer<*>?, pvarInput: CPointer<*>?): Int = checkHresult(abiISAXEntityResolver_3(ptr, pwchPublicId, pwchSystemId, pvarInput))
    fun resolveEntity(pwchPublicId: CValuesRef<*>?, pwchSystemId: CValuesRef<*>?, pvarInput: CValuesRef<*>?): Int = memScoped { resolveEntity(pwchPublicId?.getPointer(this), pwchSystemId?.getPointer(this), pvarInput?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99bca7bdu, 0xe8c4u, 0x4d5fu, 0xa0cf6d907901ff07uL)
    }
}

interface ISAXEntityResolverImpl {
    fun resolveEntity(pwchPublicId: COpaquePointer?, pwchSystemId: COpaquePointer?, pvarInput: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x99bca7bdu, 0xe8c4u, 0x4d5fu, 0xa0cf6d907901ff07uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x99bca7bdu, 0xe8c4u, 0x4d5fu, 0xa0cf6d907901ff07uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISAXEntityResolverImpl).resolveEntity(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISAXErrorHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiISAXErrorHandler_4(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiISAXErrorHandler_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class ISAXErrorHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun error(pLocator: CPointer<*>?, pwchErrorMessage: CPointer<*>?, hrErrorCode: Int): Int = checkHresult(abiISAXErrorHandler_3(ptr, pLocator, pwchErrorMessage, hrErrorCode))
    fun error(pLocator: CValuesRef<*>?, pwchErrorMessage: CValuesRef<*>?, hrErrorCode: Int): Int = memScoped { error(pLocator?.getPointer(this), pwchErrorMessage?.getPointer(this), hrErrorCode) }
    fun fatalError(pLocator: CPointer<*>?, pwchErrorMessage: CPointer<*>?, hrErrorCode: Int): Int = checkHresult(abiISAXErrorHandler_4(ptr, pLocator, pwchErrorMessage, hrErrorCode))
    fun fatalError(pLocator: CValuesRef<*>?, pwchErrorMessage: CValuesRef<*>?, hrErrorCode: Int): Int = memScoped { fatalError(pLocator?.getPointer(this), pwchErrorMessage?.getPointer(this), hrErrorCode) }
    fun ignorableWarning(pLocator: CPointer<*>?, pwchErrorMessage: CPointer<*>?, hrErrorCode: Int): Int = checkHresult(abiISAXErrorHandler_5(ptr, pLocator, pwchErrorMessage, hrErrorCode))
    fun ignorableWarning(pLocator: CValuesRef<*>?, pwchErrorMessage: CValuesRef<*>?, hrErrorCode: Int): Int = memScoped { ignorableWarning(pLocator?.getPointer(this), pwchErrorMessage?.getPointer(this), hrErrorCode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa60511c4u, 0xccf5u, 0x479eu, 0x98a3dc8dc545b7d0uL)
    }
}

interface ISAXErrorHandlerImpl {
    fun error(pLocator: COpaquePointer?, pwchErrorMessage: COpaquePointer?, hrErrorCode: Int): Int
    fun fatalError(pLocator: COpaquePointer?, pwchErrorMessage: COpaquePointer?, hrErrorCode: Int): Int
    fun ignorableWarning(pLocator: COpaquePointer?, pwchErrorMessage: COpaquePointer?, hrErrorCode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa60511c4u, 0xccf5u, 0x479eu, 0x98a3dc8dc545b7d0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa60511c4u, 0xccf5u, 0x479eu, 0x98a3dc8dc545b7d0uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISAXErrorHandlerImpl).error(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISAXErrorHandlerImpl).fatalError(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as ISAXErrorHandlerImpl).ignorableWarning(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiISAXLexicalHandler_3(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: CPointer<*>?, a3: Int, a4: CPointer<*>?, a5: Int): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Int, Long, Int, Long, Int) -> Int>>()!!(address(self), address(a0), a1, address(a2), a3, address(a4), a5)

private fun abiISAXLexicalHandler_4(self: COpaquePointer?): Int = method(self, 4).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISAXLexicalHandler_5(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISAXLexicalHandler_6(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

private fun abiISAXLexicalHandler_7(self: COpaquePointer?): Int = method(self, 7).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISAXLexicalHandler_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiISAXLexicalHandler_9(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class ISAXLexicalHandler(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun startDTD(pwchName: CPointer<*>?, cchName: Int, pwchPublicId: CPointer<*>?, cchPublicId: Int, pwchSystemId: CPointer<*>?, cchSystemId: Int): Int = checkHresult(abiISAXLexicalHandler_3(ptr, pwchName, cchName, pwchPublicId, cchPublicId, pwchSystemId, cchSystemId))
    fun startDTD(pwchName: CValuesRef<*>?, cchName: Int, pwchPublicId: CValuesRef<*>?, cchPublicId: Int, pwchSystemId: CValuesRef<*>?, cchSystemId: Int): Int = memScoped { startDTD(pwchName?.getPointer(this), cchName, pwchPublicId?.getPointer(this), cchPublicId, pwchSystemId?.getPointer(this), cchSystemId) }
    fun endDTD(): Int = checkHresult(abiISAXLexicalHandler_4(ptr))
    fun startEntity(pwchName: CPointer<*>?, cchName: Int): Int = checkHresult(abiISAXLexicalHandler_5(ptr, pwchName, cchName))
    fun startEntity(pwchName: CValuesRef<*>?, cchName: Int): Int = memScoped { startEntity(pwchName?.getPointer(this), cchName) }
    fun endEntity(pwchName: CPointer<*>?, cchName: Int): Int = checkHresult(abiISAXLexicalHandler_6(ptr, pwchName, cchName))
    fun endEntity(pwchName: CValuesRef<*>?, cchName: Int): Int = memScoped { endEntity(pwchName?.getPointer(this), cchName) }
    fun startCDATA(): Int = checkHresult(abiISAXLexicalHandler_7(ptr))
    fun endCDATA(): Int = checkHresult(abiISAXLexicalHandler_8(ptr))
    fun comment(pwchChars: CPointer<*>?, cchChars: Int): Int = checkHresult(abiISAXLexicalHandler_9(ptr, pwchChars, cchChars))
    fun comment(pwchChars: CValuesRef<*>?, cchChars: Int): Int = memScoped { comment(pwchChars?.getPointer(this), cchChars) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f85d5f5u, 0x47a8u, 0x4497u, 0xbda584ba04819ea6uL)
    }
}

interface ISAXLexicalHandlerImpl {
    fun startDTD(pwchName: COpaquePointer?, cchName: Int, pwchPublicId: COpaquePointer?, cchPublicId: Int, pwchSystemId: COpaquePointer?, cchSystemId: Int): Int
    fun endDTD(): Int
    fun startEntity(pwchName: COpaquePointer?, cchName: Int): Int
    fun endEntity(pwchName: COpaquePointer?, cchName: Int): Int
    fun startCDATA(): Int
    fun endCDATA(): Int
    fun comment(pwchChars: COpaquePointer?, cchChars: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x7f85d5f5u, 0x47a8u, 0x4497u, 0xbda584ba04819ea6uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x7f85d5f5u, 0x47a8u, 0x4497u, 0xbda584ba04819ea6uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: COpaquePointer?, a3: Int, a4: COpaquePointer?, a5: Int -> implemented(self) { (it as ISAXLexicalHandlerImpl).startDTD(a0, a1, a2, a3, a4, a5) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISAXLexicalHandlerImpl).endDTD() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISAXLexicalHandlerImpl).startEntity(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISAXLexicalHandlerImpl).endEntity(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISAXLexicalHandlerImpl).startCDATA() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as ISAXLexicalHandlerImpl).endCDATA() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as ISAXLexicalHandlerImpl).comment(a0, a1) } },
            ))
        }
    }
}

private fun abiISAXLocator_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXLocator_4(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXLocator_5(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXLocator_6(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISAXLocator(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun getColumnNumber(pnColumn: CPointer<*>?): Int = checkHresult(abiISAXLocator_3(ptr, pnColumn))
    fun getColumnNumber(pnColumn: CValuesRef<*>?): Int = memScoped { getColumnNumber(pnColumn?.getPointer(this)) }
    fun getLineNumber(pnLine: CPointer<*>?): Int = checkHresult(abiISAXLocator_4(ptr, pnLine))
    fun getLineNumber(pnLine: CValuesRef<*>?): Int = memScoped { getLineNumber(pnLine?.getPointer(this)) }
    fun getPublicId(ppwchPublicId: CPointer<*>?): Int = checkHresult(abiISAXLocator_5(ptr, ppwchPublicId))
    fun getPublicId(ppwchPublicId: CValuesRef<*>?): Int = memScoped { getPublicId(ppwchPublicId?.getPointer(this)) }
    fun getSystemId(ppwchSystemId: CPointer<*>?): Int = checkHresult(abiISAXLocator_6(ptr, ppwchSystemId))
    fun getSystemId(ppwchSystemId: CValuesRef<*>?): Int = memScoped { getSystemId(ppwchSystemId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e472au, 0xde4u, 0x4640u, 0xbff384d38a051c31uL)
    }
}

interface ISAXLocatorImpl {
    fun getColumnNumber(pnColumn: COpaquePointer?): Int
    fun getLineNumber(pnLine: COpaquePointer?): Int
    fun getPublicId(ppwchPublicId: COpaquePointer?): Int
    fun getSystemId(ppwchSystemId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x9b7e472au, 0xde4u, 0x4640u, 0xbff384d38a051c31uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x9b7e472au, 0xde4u, 0x4640u, 0xbff384d38a051c31uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXLocatorImpl).getColumnNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXLocatorImpl).getLineNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXLocatorImpl).getPublicId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXLocatorImpl).getSystemId(a0) } },
            ))
        }
    }
}

private fun abiISAXXMLFilter_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLFilter_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISAXXMLFilter(ptr: COpaquePointer) : ISAXXMLReader(ptr) {
    fun getParent(ppReader: CPointer<*>?): Int = checkHresult(abiISAXXMLFilter_21(ptr, ppReader))
    fun getParent(ppReader: CValuesRef<*>?): Int = memScoped { getParent(ppReader?.getPointer(this)) }
    fun putParent(pReader: CPointer<*>?): Int = checkHresult(abiISAXXMLFilter_22(ptr, pReader))
    fun putParent(pReader: CValuesRef<*>?): Int = memScoped { putParent(pReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70409222u, 0xca09u, 0x4475u, 0xacb840312fe8d145uL)
    }
}

interface ISAXXMLFilterImpl : ISAXXMLReaderImpl {
    fun getParent(ppReader: COpaquePointer?): Int
    fun putParent(pReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x70409222u, 0xca09u, 0x4475u, 0xacb840312fe8d145uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x70409222u, 0xca09u, 0x4475u, 0xacb840312fe8d145uL), guidOf(0xa4f96ed0u, 0xf829u, 0x476eu, 0x81c0cdc7bd2a0802uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).getFeature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as ISAXXMLFilterImpl).putFeature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).getProperty(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).getEntityResolver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).putEntityResolver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).getContentHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).putContentHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).getDTDHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).putDTDHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).getErrorHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).putErrorHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).getBaseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).putBaseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).getSecureBaseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).putSecureBaseURL(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).parseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).getParent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLFilterImpl).putParent(a0) } },
            ))
        }
    }
}

private fun abiISAXXMLReader_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISAXXMLReader_4(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiISAXXMLReader_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISAXXMLReader_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISAXXMLReader_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISAXXMLReader_19(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiISAXXMLReader_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISAXXMLReader(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun getFeature(pwchName: CPointer<*>?, pvfValue: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_3(ptr, pwchName, pvfValue))
    fun getFeature(pwchName: CValuesRef<*>?, pvfValue: CValuesRef<*>?): Int = memScoped { getFeature(pwchName?.getPointer(this), pvfValue?.getPointer(this)) }
    fun putFeature(pwchName: CPointer<*>?, vfValue: Short): Int = checkHresult(abiISAXXMLReader_4(ptr, pwchName, vfValue))
    fun putFeature(pwchName: CValuesRef<*>?, vfValue: Short): Int = memScoped { putFeature(pwchName?.getPointer(this), vfValue) }
    fun getProperty(pwchName: CPointer<*>?, pvarValue: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_5(ptr, pwchName, pvarValue))
    fun getProperty(pwchName: CValuesRef<*>?, pvarValue: CValuesRef<*>?): Int = memScoped { getProperty(pwchName?.getPointer(this), pvarValue?.getPointer(this)) }
    fun putProperty(pwchName: CPointer<*>?, varValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISAXXMLReader_6(ptr, pwchName, varValue))
    fun putProperty(pwchName: CValuesRef<*>?, varValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { putProperty(pwchName?.getPointer(this), varValue) }
    fun getEntityResolver(ppResolver: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_7(ptr, ppResolver))
    fun getEntityResolver(ppResolver: CValuesRef<*>?): Int = memScoped { getEntityResolver(ppResolver?.getPointer(this)) }
    fun putEntityResolver(pResolver: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_8(ptr, pResolver))
    fun putEntityResolver(pResolver: CValuesRef<*>?): Int = memScoped { putEntityResolver(pResolver?.getPointer(this)) }
    fun getContentHandler(ppHandler: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_9(ptr, ppHandler))
    fun getContentHandler(ppHandler: CValuesRef<*>?): Int = memScoped { getContentHandler(ppHandler?.getPointer(this)) }
    fun putContentHandler(pHandler: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_10(ptr, pHandler))
    fun putContentHandler(pHandler: CValuesRef<*>?): Int = memScoped { putContentHandler(pHandler?.getPointer(this)) }
    fun getDTDHandler(ppHandler: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_11(ptr, ppHandler))
    fun getDTDHandler(ppHandler: CValuesRef<*>?): Int = memScoped { getDTDHandler(ppHandler?.getPointer(this)) }
    fun putDTDHandler(pHandler: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_12(ptr, pHandler))
    fun putDTDHandler(pHandler: CValuesRef<*>?): Int = memScoped { putDTDHandler(pHandler?.getPointer(this)) }
    fun getErrorHandler(ppHandler: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_13(ptr, ppHandler))
    fun getErrorHandler(ppHandler: CValuesRef<*>?): Int = memScoped { getErrorHandler(ppHandler?.getPointer(this)) }
    fun putErrorHandler(pHandler: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_14(ptr, pHandler))
    fun putErrorHandler(pHandler: CValuesRef<*>?): Int = memScoped { putErrorHandler(pHandler?.getPointer(this)) }
    fun getBaseURL(ppwchBaseUrl: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_15(ptr, ppwchBaseUrl))
    fun getBaseURL(ppwchBaseUrl: CValuesRef<*>?): Int = memScoped { getBaseURL(ppwchBaseUrl?.getPointer(this)) }
    fun putBaseURL(pwchBaseUrl: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_16(ptr, pwchBaseUrl))
    fun putBaseURL(pwchBaseUrl: CValuesRef<*>?): Int = memScoped { putBaseURL(pwchBaseUrl?.getPointer(this)) }
    fun getSecureBaseURL(ppwchSecureBaseUrl: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_17(ptr, ppwchSecureBaseUrl))
    fun getSecureBaseURL(ppwchSecureBaseUrl: CValuesRef<*>?): Int = memScoped { getSecureBaseURL(ppwchSecureBaseUrl?.getPointer(this)) }
    fun putSecureBaseURL(pwchSecureBaseUrl: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_18(ptr, pwchSecureBaseUrl))
    fun putSecureBaseURL(pwchSecureBaseUrl: CValuesRef<*>?): Int = memScoped { putSecureBaseURL(pwchSecureBaseUrl?.getPointer(this)) }
    fun parse(varInput: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiISAXXMLReader_19(ptr, varInput))
    fun parseURL(pwchUrl: CPointer<*>?): Int = checkHresult(abiISAXXMLReader_20(ptr, pwchUrl))
    fun parseURL(pwchUrl: CValuesRef<*>?): Int = memScoped { parseURL(pwchUrl?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4f96ed0u, 0xf829u, 0x476eu, 0x81c0cdc7bd2a0802uL)
    }
}

interface ISAXXMLReaderImpl {
    fun getFeature(pwchName: COpaquePointer?, pvfValue: COpaquePointer?): Int
    fun putFeature(pwchName: COpaquePointer?, vfValue: Short): Int
    fun getProperty(pwchName: COpaquePointer?, pvarValue: COpaquePointer?): Int
    fun getEntityResolver(ppResolver: COpaquePointer?): Int
    fun putEntityResolver(pResolver: COpaquePointer?): Int
    fun getContentHandler(ppHandler: COpaquePointer?): Int
    fun putContentHandler(pHandler: COpaquePointer?): Int
    fun getDTDHandler(ppHandler: COpaquePointer?): Int
    fun putDTDHandler(pHandler: COpaquePointer?): Int
    fun getErrorHandler(ppHandler: COpaquePointer?): Int
    fun putErrorHandler(pHandler: COpaquePointer?): Int
    fun getBaseURL(ppwchBaseUrl: COpaquePointer?): Int
    fun putBaseURL(pwchBaseUrl: COpaquePointer?): Int
    fun getSecureBaseURL(ppwchSecureBaseUrl: COpaquePointer?): Int
    fun putSecureBaseURL(pwchSecureBaseUrl: COpaquePointer?): Int
    fun parseURL(pwchUrl: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa4f96ed0u, 0xf829u, 0x476eu, 0x81c0cdc7bd2a0802uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa4f96ed0u, 0xf829u, 0x476eu, 0x81c0cdc7bd2a0802uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).getFeature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as ISAXXMLReaderImpl).putFeature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).getProperty(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).getEntityResolver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).putEntityResolver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).getContentHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).putContentHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).getDTDHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).putDTDHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).getErrorHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).putErrorHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).getBaseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).putBaseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).getSecureBaseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).putSecureBaseURL(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISAXXMLReaderImpl).parseURL(a0) } },
            ))
        }
    }
}

private fun abiISchema_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchema_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchema_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchema_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchema_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchema_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchema_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchema_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchema_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchema(ptr: COpaquePointer) : ISchemaItem(ptr) {
    fun get_targetNamespace(targetNamespace: CPointer<*>?): Int = checkHresult(abiISchema_14(ptr, targetNamespace))
    fun get_targetNamespace(targetNamespace: CValuesRef<*>?): Int = memScoped { get_targetNamespace(targetNamespace?.getPointer(this)) }
    fun get_version(version: CPointer<*>?): Int = checkHresult(abiISchema_15(ptr, version))
    fun get_version(version: CValuesRef<*>?): Int = memScoped { get_version(version?.getPointer(this)) }
    fun get_types(types: CPointer<*>?): Int = checkHresult(abiISchema_16(ptr, types))
    fun get_types(types: CValuesRef<*>?): Int = memScoped { get_types(types?.getPointer(this)) }
    fun get_elements(elements: CPointer<*>?): Int = checkHresult(abiISchema_17(ptr, elements))
    fun get_elements(elements: CValuesRef<*>?): Int = memScoped { get_elements(elements?.getPointer(this)) }
    fun get_attributes(attributes: CPointer<*>?): Int = checkHresult(abiISchema_18(ptr, attributes))
    fun get_attributes(attributes: CValuesRef<*>?): Int = memScoped { get_attributes(attributes?.getPointer(this)) }
    fun get_attributeGroups(attributeGroups: CPointer<*>?): Int = checkHresult(abiISchema_19(ptr, attributeGroups))
    fun get_attributeGroups(attributeGroups: CValuesRef<*>?): Int = memScoped { get_attributeGroups(attributeGroups?.getPointer(this)) }
    fun get_modelGroups(modelGroups: CPointer<*>?): Int = checkHresult(abiISchema_20(ptr, modelGroups))
    fun get_modelGroups(modelGroups: CValuesRef<*>?): Int = memScoped { get_modelGroups(modelGroups?.getPointer(this)) }
    fun get_notations(notations: CPointer<*>?): Int = checkHresult(abiISchema_21(ptr, notations))
    fun get_notations(notations: CValuesRef<*>?): Int = memScoped { get_notations(notations?.getPointer(this)) }
    fun get_schemaLocations(schemaLocations: CPointer<*>?): Int = checkHresult(abiISchema_22(ptr, schemaLocations))
    fun get_schemaLocations(schemaLocations: CValuesRef<*>?): Int = memScoped { get_schemaLocations(schemaLocations?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b4u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaImpl : ISchemaItemImpl {
    fun get_targetNamespace(targetNamespace: COpaquePointer?): Int
    fun get_version(version: COpaquePointer?): Int
    fun get_types(types: COpaquePointer?): Int
    fun get_elements(elements: COpaquePointer?): Int
    fun get_attributes(attributes: COpaquePointer?): Int
    fun get_attributeGroups(attributeGroups: COpaquePointer?): Int
    fun get_modelGroups(modelGroups: COpaquePointer?): Int
    fun get_notations(notations: COpaquePointer?): Int
    fun get_schemaLocations(schemaLocations: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b4u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08b4u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_targetNamespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_types(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_elements(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_attributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_attributeGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_modelGroups(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_notations(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaImpl).get_schemaLocations(a0) } },
            ))
        }
    }
}

private fun abiISchemaAny_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaAny_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaAny(ptr: COpaquePointer) : ISchemaParticle(ptr) {
    fun get_namespaces(namespaces: CPointer<*>?): Int = checkHresult(abiISchemaAny_16(ptr, namespaces))
    fun get_namespaces(namespaces: CValuesRef<*>?): Int = memScoped { get_namespaces(namespaces?.getPointer(this)) }
    fun get_processContents(processContents: CPointer<*>?): Int = checkHresult(abiISchemaAny_17(ptr, processContents))
    fun get_processContents(processContents: CValuesRef<*>?): Int = memScoped { get_processContents(processContents?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08bcu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaAnyImpl : ISchemaParticleImpl {
    fun get_namespaces(namespaces: COpaquePointer?): Int
    fun get_processContents(processContents: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08bcu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08bcu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b5u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).get_minOccurs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).get_maxOccurs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).get_namespaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAnyImpl).get_processContents(a0) } },
            ))
        }
    }
}

private fun abiISchemaAttribute_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaAttribute_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaAttribute_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaAttribute_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaAttribute_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaAttribute_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaAttribute(ptr: COpaquePointer) : ISchemaItem(ptr) {
    fun get_type(type: CPointer<*>?): Int = checkHresult(abiISchemaAttribute_14(ptr, type))
    fun get_type(type: CValuesRef<*>?): Int = memScoped { get_type(type?.getPointer(this)) }
    fun get_scope(scope: CPointer<*>?): Int = checkHresult(abiISchemaAttribute_15(ptr, scope))
    fun get_scope(scope: CValuesRef<*>?): Int = memScoped { get_scope(scope?.getPointer(this)) }
    fun get_defaultValue(defaultValue: CPointer<*>?): Int = checkHresult(abiISchemaAttribute_16(ptr, defaultValue))
    fun get_defaultValue(defaultValue: CValuesRef<*>?): Int = memScoped { get_defaultValue(defaultValue?.getPointer(this)) }
    fun get_fixedValue(fixedValue: CPointer<*>?): Int = checkHresult(abiISchemaAttribute_17(ptr, fixedValue))
    fun get_fixedValue(fixedValue: CValuesRef<*>?): Int = memScoped { get_fixedValue(fixedValue?.getPointer(this)) }
    fun get_use(use: CPointer<*>?): Int = checkHresult(abiISchemaAttribute_18(ptr, use))
    fun get_use(use: CValuesRef<*>?): Int = memScoped { get_use(use?.getPointer(this)) }
    fun get_isReference(reference: CPointer<*>?): Int = checkHresult(abiISchemaAttribute_19(ptr, reference))
    fun get_isReference(reference: CValuesRef<*>?): Int = memScoped { get_isReference(reference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b6u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaAttributeImpl : ISchemaItemImpl {
    fun get_type(type: COpaquePointer?): Int
    fun get_scope(scope: COpaquePointer?): Int
    fun get_defaultValue(defaultValue: COpaquePointer?): Int
    fun get_fixedValue(fixedValue: COpaquePointer?): Int
    fun get_use(use: COpaquePointer?): Int
    fun get_isReference(reference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b6u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08b6u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_scope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_defaultValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_fixedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_use(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeImpl).get_isReference(a0) } },
            ))
        }
    }
}

private fun abiISchemaAttributeGroup_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaAttributeGroup_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaAttributeGroup(ptr: COpaquePointer) : ISchemaItem(ptr) {
    fun get_anyAttribute(anyAttribute: CPointer<*>?): Int = checkHresult(abiISchemaAttributeGroup_14(ptr, anyAttribute))
    fun get_anyAttribute(anyAttribute: CValuesRef<*>?): Int = memScoped { get_anyAttribute(anyAttribute?.getPointer(this)) }
    fun get_attributes(attributes: CPointer<*>?): Int = checkHresult(abiISchemaAttributeGroup_15(ptr, attributes))
    fun get_attributes(attributes: CValuesRef<*>?): Int = memScoped { get_attributes(attributes?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08bau, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaAttributeGroupImpl : ISchemaItemImpl {
    fun get_anyAttribute(anyAttribute: COpaquePointer?): Int
    fun get_attributes(attributes: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08bau, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08bau, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).get_anyAttribute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaAttributeGroupImpl).get_attributes(a0) } },
            ))
        }
    }
}

private fun abiISchemaComplexType_31(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaComplexType_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaComplexType_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaComplexType_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaComplexType_35(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaComplexType_36(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaComplexType(ptr: COpaquePointer) : ISchemaType(ptr) {
    fun get_isAbstract(abstract: CPointer<*>?): Int = checkHresult(abiISchemaComplexType_31(ptr, abstract))
    fun get_isAbstract(abstract: CValuesRef<*>?): Int = memScoped { get_isAbstract(abstract?.getPointer(this)) }
    fun get_anyAttribute(anyAttribute: CPointer<*>?): Int = checkHresult(abiISchemaComplexType_32(ptr, anyAttribute))
    fun get_anyAttribute(anyAttribute: CValuesRef<*>?): Int = memScoped { get_anyAttribute(anyAttribute?.getPointer(this)) }
    fun get_attributes(attributes: CPointer<*>?): Int = checkHresult(abiISchemaComplexType_33(ptr, attributes))
    fun get_attributes(attributes: CValuesRef<*>?): Int = memScoped { get_attributes(attributes?.getPointer(this)) }
    fun get_contentType(contentType: CPointer<*>?): Int = checkHresult(abiISchemaComplexType_34(ptr, contentType))
    fun get_contentType(contentType: CValuesRef<*>?): Int = memScoped { get_contentType(contentType?.getPointer(this)) }
    fun get_contentModel(contentModel: CPointer<*>?): Int = checkHresult(abiISchemaComplexType_35(ptr, contentModel))
    fun get_contentModel(contentModel: CValuesRef<*>?): Int = memScoped { get_contentModel(contentModel?.getPointer(this)) }
    fun get_prohibitedSubstitutions(prohibited: CPointer<*>?): Int = checkHresult(abiISchemaComplexType_36(ptr, prohibited))
    fun get_prohibitedSubstitutions(prohibited: CValuesRef<*>?): Int = memScoped { get_prohibitedSubstitutions(prohibited?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b9u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaComplexTypeImpl : ISchemaTypeImpl {
    fun get_isAbstract(abstract: COpaquePointer?): Int
    fun get_anyAttribute(anyAttribute: COpaquePointer?): Int
    fun get_attributes(attributes: COpaquePointer?): Int
    fun get_contentType(contentType: COpaquePointer?): Int
    fun get_contentModel(contentModel: COpaquePointer?): Int
    fun get_prohibitedSubstitutions(prohibited: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b9u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08b9u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b8u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_baseTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_final(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_variety(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_derivedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).isValid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_minExclusive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_minInclusive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_maxExclusive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_maxInclusive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_totalDigits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_fractionDigits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_minLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_maxLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_enumeration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_whitespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_patterns(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_isAbstract(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_anyAttribute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_attributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_contentType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_contentModel(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaComplexTypeImpl).get_prohibitedSubstitutions(a0) } },
            ))
        }
    }
}

private fun abiISchemaElement_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaElement_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaElement_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaElement_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaElement_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaElement_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaElement_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaElement_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaElement_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaElement_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaElement_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaElement(ptr: COpaquePointer) : ISchemaParticle(ptr) {
    fun get_type(type: CPointer<*>?): Int = checkHresult(abiISchemaElement_16(ptr, type))
    fun get_type(type: CValuesRef<*>?): Int = memScoped { get_type(type?.getPointer(this)) }
    fun get_scope(scope: CPointer<*>?): Int = checkHresult(abiISchemaElement_17(ptr, scope))
    fun get_scope(scope: CValuesRef<*>?): Int = memScoped { get_scope(scope?.getPointer(this)) }
    fun get_defaultValue(defaultValue: CPointer<*>?): Int = checkHresult(abiISchemaElement_18(ptr, defaultValue))
    fun get_defaultValue(defaultValue: CValuesRef<*>?): Int = memScoped { get_defaultValue(defaultValue?.getPointer(this)) }
    fun get_fixedValue(fixedValue: CPointer<*>?): Int = checkHresult(abiISchemaElement_19(ptr, fixedValue))
    fun get_fixedValue(fixedValue: CValuesRef<*>?): Int = memScoped { get_fixedValue(fixedValue?.getPointer(this)) }
    fun get_isNillable(nillable: CPointer<*>?): Int = checkHresult(abiISchemaElement_20(ptr, nillable))
    fun get_isNillable(nillable: CValuesRef<*>?): Int = memScoped { get_isNillable(nillable?.getPointer(this)) }
    fun get_identityConstraints(constraints: CPointer<*>?): Int = checkHresult(abiISchemaElement_21(ptr, constraints))
    fun get_identityConstraints(constraints: CValuesRef<*>?): Int = memScoped { get_identityConstraints(constraints?.getPointer(this)) }
    fun get_substitutionGroup(element: CPointer<*>?): Int = checkHresult(abiISchemaElement_22(ptr, element))
    fun get_substitutionGroup(element: CValuesRef<*>?): Int = memScoped { get_substitutionGroup(element?.getPointer(this)) }
    fun get_substitutionGroupExclusions(exclusions: CPointer<*>?): Int = checkHresult(abiISchemaElement_23(ptr, exclusions))
    fun get_substitutionGroupExclusions(exclusions: CValuesRef<*>?): Int = memScoped { get_substitutionGroupExclusions(exclusions?.getPointer(this)) }
    fun get_disallowedSubstitutions(disallowed: CPointer<*>?): Int = checkHresult(abiISchemaElement_24(ptr, disallowed))
    fun get_disallowedSubstitutions(disallowed: CValuesRef<*>?): Int = memScoped { get_disallowedSubstitutions(disallowed?.getPointer(this)) }
    fun get_isAbstract(abstract: CPointer<*>?): Int = checkHresult(abiISchemaElement_25(ptr, abstract))
    fun get_isAbstract(abstract: CValuesRef<*>?): Int = memScoped { get_isAbstract(abstract?.getPointer(this)) }
    fun get_isReference(reference: CPointer<*>?): Int = checkHresult(abiISchemaElement_26(ptr, reference))
    fun get_isReference(reference: CValuesRef<*>?): Int = memScoped { get_isReference(reference?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b7u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaElementImpl : ISchemaParticleImpl {
    fun get_type(type: COpaquePointer?): Int
    fun get_scope(scope: COpaquePointer?): Int
    fun get_defaultValue(defaultValue: COpaquePointer?): Int
    fun get_fixedValue(fixedValue: COpaquePointer?): Int
    fun get_isNillable(nillable: COpaquePointer?): Int
    fun get_identityConstraints(constraints: COpaquePointer?): Int
    fun get_substitutionGroup(element: COpaquePointer?): Int
    fun get_substitutionGroupExclusions(exclusions: COpaquePointer?): Int
    fun get_disallowedSubstitutions(disallowed: COpaquePointer?): Int
    fun get_isAbstract(abstract: COpaquePointer?): Int
    fun get_isReference(reference: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b7u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08b7u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b5u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_minOccurs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_maxOccurs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_scope(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_defaultValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_fixedValue(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_isNillable(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_identityConstraints(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_substitutionGroup(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_substitutionGroupExclusions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_disallowedSubstitutions(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_isAbstract(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaElementImpl).get_isReference(a0) } },
            ))
        }
    }
}

private fun abiISchemaIdentityConstraint_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaIdentityConstraint_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaIdentityConstraint_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaIdentityConstraint(ptr: COpaquePointer) : ISchemaItem(ptr) {
    fun get_selector(selector: CPointer<*>?): Int = checkHresult(abiISchemaIdentityConstraint_14(ptr, selector))
    fun get_selector(selector: CValuesRef<*>?): Int = memScoped { get_selector(selector?.getPointer(this)) }
    fun get_fields(fields: CPointer<*>?): Int = checkHresult(abiISchemaIdentityConstraint_15(ptr, fields))
    fun get_fields(fields: CValuesRef<*>?): Int = memScoped { get_fields(fields?.getPointer(this)) }
    fun get_referencedKey(key: CPointer<*>?): Int = checkHresult(abiISchemaIdentityConstraint_16(ptr, key))
    fun get_referencedKey(key: CValuesRef<*>?): Int = memScoped { get_referencedKey(key?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08bdu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaIdentityConstraintImpl : ISchemaItemImpl {
    fun get_selector(selector: COpaquePointer?): Int
    fun get_fields(fields: COpaquePointer?): Int
    fun get_referencedKey(key: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08bdu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08bdu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).get_selector(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).get_fields(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaIdentityConstraintImpl).get_referencedKey(a0) } },
            ))
        }
    }
}

private fun abiISchemaItem_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaItem_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaItem_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaItem_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaItem_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaItem_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaItem_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class ISchemaItem(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_name(name: CPointer<*>?): Int = checkHresult(abiISchemaItem_7(ptr, name))
    fun get_name(name: CValuesRef<*>?): Int = memScoped { get_name(name?.getPointer(this)) }
    fun get_namespaceURI(namespaceURI: CPointer<*>?): Int = checkHresult(abiISchemaItem_8(ptr, namespaceURI))
    fun get_namespaceURI(namespaceURI: CValuesRef<*>?): Int = memScoped { get_namespaceURI(namespaceURI?.getPointer(this)) }
    fun get_schema(schema: CPointer<*>?): Int = checkHresult(abiISchemaItem_9(ptr, schema))
    fun get_schema(schema: CValuesRef<*>?): Int = memScoped { get_schema(schema?.getPointer(this)) }
    fun get_id(id: CPointer<*>?): Int = checkHresult(abiISchemaItem_10(ptr, id))
    fun get_id(id: CValuesRef<*>?): Int = memScoped { get_id(id?.getPointer(this)) }
    fun get_itemType(itemType: CPointer<*>?): Int = checkHresult(abiISchemaItem_11(ptr, itemType))
    fun get_itemType(itemType: CValuesRef<*>?): Int = memScoped { get_itemType(itemType?.getPointer(this)) }
    fun get_unhandledAttributes(attributes: CPointer<*>?): Int = checkHresult(abiISchemaItem_12(ptr, attributes))
    fun get_unhandledAttributes(attributes: CValuesRef<*>?): Int = memScoped { get_unhandledAttributes(attributes?.getPointer(this)) }
    fun writeAnnotation(annotationSink: CPointer<*>?, isWritten: CPointer<*>?): Int = checkHresult(abiISchemaItem_13(ptr, annotationSink, isWritten))
    fun writeAnnotation(annotationSink: CValuesRef<*>?, isWritten: CValuesRef<*>?): Int = memScoped { writeAnnotation(annotationSink?.getPointer(this), isWritten?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaItemImpl : windows.win32.system.com.IDispatchImpl {
    fun get_name(name: COpaquePointer?): Int
    fun get_namespaceURI(namespaceURI: COpaquePointer?): Int
    fun get_schema(schema: COpaquePointer?): Int
    fun get_id(id: COpaquePointer?): Int
    fun get_itemType(itemType: COpaquePointer?): Int
    fun get_unhandledAttributes(attributes: COpaquePointer?): Int
    fun writeAnnotation(annotationSink: COpaquePointer?, isWritten: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaItemImpl).writeAnnotation(a0, a1) } },
            ))
        }
    }
}

private fun abiISchemaItemCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISchemaItemCollection_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISchemaItemCollection_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiISchemaItemCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaItemCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaItemCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_item(index: Int, item: CPointer<*>?): Int = checkHresult(abiISchemaItemCollection_7(ptr, index, item))
    fun get_item(index: Int, item: CValuesRef<*>?): Int = memScoped { get_item(index, item?.getPointer(this)) }
    fun itemByName(name: CPointer<*>?, item: CPointer<*>?): Int = checkHresult(abiISchemaItemCollection_8(ptr, name, item))
    fun itemByName(name: CValuesRef<*>?, item: CValuesRef<*>?): Int = memScoped { itemByName(name?.getPointer(this), item?.getPointer(this)) }
    fun itemByQName(name: CPointer<*>?, namespaceURI: CPointer<*>?, item: CPointer<*>?): Int = checkHresult(abiISchemaItemCollection_9(ptr, name, namespaceURI, item))
    fun itemByQName(name: CValuesRef<*>?, namespaceURI: CValuesRef<*>?, item: CValuesRef<*>?): Int = memScoped { itemByQName(name?.getPointer(this), namespaceURI?.getPointer(this), item?.getPointer(this)) }
    fun get_length(length: CPointer<*>?): Int = checkHresult(abiISchemaItemCollection_10(ptr, length))
    fun get_length(length: CValuesRef<*>?): Int = memScoped { get_length(length?.getPointer(this)) }
    fun get__newEnum(ppunk: CPointer<*>?): Int = checkHresult(abiISchemaItemCollection_11(ptr, ppunk))
    fun get__newEnum(ppunk: CValuesRef<*>?): Int = memScoped { get__newEnum(ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b2u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaItemCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_item(index: Int, item: COpaquePointer?): Int
    fun itemByName(name: COpaquePointer?, item: COpaquePointer?): Int
    fun itemByQName(name: COpaquePointer?, namespaceURI: COpaquePointer?, item: COpaquePointer?): Int
    fun get_length(length: COpaquePointer?): Int
    fun get__newEnum(ppunk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b2u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08b2u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaItemCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaItemCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaItemCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaItemCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISchemaItemCollectionImpl).get_item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaItemCollectionImpl).itemByName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as ISchemaItemCollectionImpl).itemByQName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaItemCollectionImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaItemCollectionImpl).get__newEnum(a0) } },
            ))
        }
    }
}

private fun abiISchemaModelGroup_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaModelGroup(ptr: COpaquePointer) : ISchemaParticle(ptr) {
    fun get_particles(particles: CPointer<*>?): Int = checkHresult(abiISchemaModelGroup_16(ptr, particles))
    fun get_particles(particles: CValuesRef<*>?): Int = memScoped { get_particles(particles?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08bbu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaModelGroupImpl : ISchemaParticleImpl {
    fun get_particles(particles: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08bbu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08bbu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b5u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).get_minOccurs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).get_maxOccurs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaModelGroupImpl).get_particles(a0) } },
            ))
        }
    }
}

private fun abiISchemaNotation_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaNotation_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaNotation(ptr: COpaquePointer) : ISchemaItem(ptr) {
    fun get_systemIdentifier(uri: CPointer<*>?): Int = checkHresult(abiISchemaNotation_14(ptr, uri))
    fun get_systemIdentifier(uri: CValuesRef<*>?): Int = memScoped { get_systemIdentifier(uri?.getPointer(this)) }
    fun get_publicIdentifier(uri: CPointer<*>?): Int = checkHresult(abiISchemaNotation_15(ptr, uri))
    fun get_publicIdentifier(uri: CValuesRef<*>?): Int = memScoped { get_publicIdentifier(uri?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08beu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaNotationImpl : ISchemaItemImpl {
    fun get_systemIdentifier(uri: COpaquePointer?): Int
    fun get_publicIdentifier(uri: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08beu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08beu, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).get_systemIdentifier(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaNotationImpl).get_publicIdentifier(a0) } },
            ))
        }
    }
}

private fun abiISchemaParticle_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaParticle_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaParticle(ptr: COpaquePointer) : ISchemaItem(ptr) {
    fun get_minOccurs(minOccurs: CPointer<*>?): Int = checkHresult(abiISchemaParticle_14(ptr, minOccurs))
    fun get_minOccurs(minOccurs: CValuesRef<*>?): Int = memScoped { get_minOccurs(minOccurs?.getPointer(this)) }
    fun get_maxOccurs(maxOccurs: CPointer<*>?): Int = checkHresult(abiISchemaParticle_15(ptr, maxOccurs))
    fun get_maxOccurs(maxOccurs: CValuesRef<*>?): Int = memScoped { get_maxOccurs(maxOccurs?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b5u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaParticleImpl : ISchemaItemImpl {
    fun get_minOccurs(minOccurs: COpaquePointer?): Int
    fun get_maxOccurs(maxOccurs: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b5u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08b5u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).get_minOccurs(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaParticleImpl).get_maxOccurs(a0) } },
            ))
        }
    }
}

private fun abiISchemaStringCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiISchemaStringCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaStringCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaStringCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_item(index: Int, bstr: CPointer<*>?): Int = checkHresult(abiISchemaStringCollection_7(ptr, index, bstr))
    fun get_item(index: Int, bstr: CValuesRef<*>?): Int = memScoped { get_item(index, bstr?.getPointer(this)) }
    fun get_length(length: CPointer<*>?): Int = checkHresult(abiISchemaStringCollection_8(ptr, length))
    fun get_length(length: CValuesRef<*>?): Int = memScoped { get_length(length?.getPointer(this)) }
    fun get__newEnum(ppunk: CPointer<*>?): Int = checkHresult(abiISchemaStringCollection_9(ptr, ppunk))
    fun get__newEnum(ppunk: CValuesRef<*>?): Int = memScoped { get__newEnum(ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b1u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaStringCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_item(index: Int, bstr: COpaquePointer?): Int
    fun get_length(length: COpaquePointer?): Int
    fun get__newEnum(ppunk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b1u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08b1u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaStringCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaStringCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaStringCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaStringCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as ISchemaStringCollectionImpl).get_item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaStringCollectionImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaStringCollectionImpl).get__newEnum(a0) } },
            ))
        }
    }
}

private fun abiISchemaType_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiISchemaType_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiISchemaType_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class ISchemaType(ptr: COpaquePointer) : ISchemaItem(ptr) {
    fun get_baseTypes(baseTypes: CPointer<*>?): Int = checkHresult(abiISchemaType_14(ptr, baseTypes))
    fun get_baseTypes(baseTypes: CValuesRef<*>?): Int = memScoped { get_baseTypes(baseTypes?.getPointer(this)) }
    fun get_final(final: CPointer<*>?): Int = checkHresult(abiISchemaType_15(ptr, final))
    fun get_final(final: CValuesRef<*>?): Int = memScoped { get_final(final?.getPointer(this)) }
    fun get_variety(variety: CPointer<*>?): Int = checkHresult(abiISchemaType_16(ptr, variety))
    fun get_variety(variety: CValuesRef<*>?): Int = memScoped { get_variety(variety?.getPointer(this)) }
    fun get_derivedBy(derivedBy: CPointer<*>?): Int = checkHresult(abiISchemaType_17(ptr, derivedBy))
    fun get_derivedBy(derivedBy: CValuesRef<*>?): Int = memScoped { get_derivedBy(derivedBy?.getPointer(this)) }
    fun isValid(data: CPointer<*>?, valid: CPointer<*>?): Int = checkHresult(abiISchemaType_18(ptr, data, valid))
    fun isValid(data: CValuesRef<*>?, valid: CValuesRef<*>?): Int = memScoped { isValid(data?.getPointer(this), valid?.getPointer(this)) }
    fun get_minExclusive(minExclusive: CPointer<*>?): Int = checkHresult(abiISchemaType_19(ptr, minExclusive))
    fun get_minExclusive(minExclusive: CValuesRef<*>?): Int = memScoped { get_minExclusive(minExclusive?.getPointer(this)) }
    fun get_minInclusive(minInclusive: CPointer<*>?): Int = checkHresult(abiISchemaType_20(ptr, minInclusive))
    fun get_minInclusive(minInclusive: CValuesRef<*>?): Int = memScoped { get_minInclusive(minInclusive?.getPointer(this)) }
    fun get_maxExclusive(maxExclusive: CPointer<*>?): Int = checkHresult(abiISchemaType_21(ptr, maxExclusive))
    fun get_maxExclusive(maxExclusive: CValuesRef<*>?): Int = memScoped { get_maxExclusive(maxExclusive?.getPointer(this)) }
    fun get_maxInclusive(maxInclusive: CPointer<*>?): Int = checkHresult(abiISchemaType_22(ptr, maxInclusive))
    fun get_maxInclusive(maxInclusive: CValuesRef<*>?): Int = memScoped { get_maxInclusive(maxInclusive?.getPointer(this)) }
    fun get_totalDigits(totalDigits: CPointer<*>?): Int = checkHresult(abiISchemaType_23(ptr, totalDigits))
    fun get_totalDigits(totalDigits: CValuesRef<*>?): Int = memScoped { get_totalDigits(totalDigits?.getPointer(this)) }
    fun get_fractionDigits(fractionDigits: CPointer<*>?): Int = checkHresult(abiISchemaType_24(ptr, fractionDigits))
    fun get_fractionDigits(fractionDigits: CValuesRef<*>?): Int = memScoped { get_fractionDigits(fractionDigits?.getPointer(this)) }
    fun get_length(length: CPointer<*>?): Int = checkHresult(abiISchemaType_25(ptr, length))
    fun get_length(length: CValuesRef<*>?): Int = memScoped { get_length(length?.getPointer(this)) }
    fun get_minLength(minLength: CPointer<*>?): Int = checkHresult(abiISchemaType_26(ptr, minLength))
    fun get_minLength(minLength: CValuesRef<*>?): Int = memScoped { get_minLength(minLength?.getPointer(this)) }
    fun get_maxLength(maxLength: CPointer<*>?): Int = checkHresult(abiISchemaType_27(ptr, maxLength))
    fun get_maxLength(maxLength: CValuesRef<*>?): Int = memScoped { get_maxLength(maxLength?.getPointer(this)) }
    fun get_enumeration(enumeration: CPointer<*>?): Int = checkHresult(abiISchemaType_28(ptr, enumeration))
    fun get_enumeration(enumeration: CValuesRef<*>?): Int = memScoped { get_enumeration(enumeration?.getPointer(this)) }
    fun get_whitespace(whitespace: CPointer<*>?): Int = checkHresult(abiISchemaType_29(ptr, whitespace))
    fun get_whitespace(whitespace: CValuesRef<*>?): Int = memScoped { get_whitespace(whitespace?.getPointer(this)) }
    fun get_patterns(patterns: CPointer<*>?): Int = checkHresult(abiISchemaType_30(ptr, patterns))
    fun get_patterns(patterns: CValuesRef<*>?): Int = memScoped { get_patterns(patterns?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b8u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface ISchemaTypeImpl : ISchemaItemImpl {
    fun get_baseTypes(baseTypes: COpaquePointer?): Int
    fun get_final(final: COpaquePointer?): Int
    fun get_variety(variety: COpaquePointer?): Int
    fun get_derivedBy(derivedBy: COpaquePointer?): Int
    fun isValid(data: COpaquePointer?, valid: COpaquePointer?): Int
    fun get_minExclusive(minExclusive: COpaquePointer?): Int
    fun get_minInclusive(minInclusive: COpaquePointer?): Int
    fun get_maxExclusive(maxExclusive: COpaquePointer?): Int
    fun get_maxInclusive(maxInclusive: COpaquePointer?): Int
    fun get_totalDigits(totalDigits: COpaquePointer?): Int
    fun get_fractionDigits(fractionDigits: COpaquePointer?): Int
    fun get_length(length: COpaquePointer?): Int
    fun get_minLength(minLength: COpaquePointer?): Int
    fun get_maxLength(maxLength: COpaquePointer?): Int
    fun get_enumeration(enumeration: COpaquePointer?): Int
    fun get_whitespace(whitespace: COpaquePointer?): Int
    fun get_patterns(patterns: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b8u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08b8u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x50ea08b3u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_schema(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_id(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_itemType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_unhandledAttributes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).writeAnnotation(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_baseTypes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_final(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_variety(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_derivedBy(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).isValid(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_minExclusive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_minInclusive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_maxExclusive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_maxInclusive(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_totalDigits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_fractionDigits(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_minLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_maxLength(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_enumeration(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_whitespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as ISchemaTypeImpl).get_patterns(a0) } },
            ))
        }
    }
}

private fun abiIServerXMLHTTPRequest_21(self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int): Int = method(self, 21).toCPointer<CFunction<(Long, Int, Int, Int, Int) -> Int>>()!!(address(self), a0, a1, a2, a3)

private fun abiIServerXMLHTTPRequest_22(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIServerXMLHTTPRequest_23(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIServerXMLHTTPRequest_24(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 24).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IServerXMLHTTPRequest(ptr: COpaquePointer) : IXMLHTTPRequest(ptr) {
    fun setTimeouts(resolveTimeout: Int, connectTimeout: Int, sendTimeout: Int, receiveTimeout: Int): Int = checkHresult(abiIServerXMLHTTPRequest_21(ptr, resolveTimeout, connectTimeout, sendTimeout, receiveTimeout))
    fun waitForResponse(timeoutInSeconds: CValue<windows.win32.system.variant.VARIANT>, isSuccessful: CPointer<*>?): Int = checkHresult(abiIServerXMLHTTPRequest_22(ptr, timeoutInSeconds, isSuccessful))
    fun waitForResponse(timeoutInSeconds: CValue<windows.win32.system.variant.VARIANT>, isSuccessful: CValuesRef<*>?): Int = memScoped { waitForResponse(timeoutInSeconds, isSuccessful?.getPointer(this)) }
    fun getOption(option: Int, value0: CPointer<*>?): Int = checkHresult(abiIServerXMLHTTPRequest_23(ptr, option, value0))
    fun getOption(option: Int, value0: CValuesRef<*>?): Int = memScoped { getOption(option, value0?.getPointer(this)) }
    fun setOption(option: Int, value0: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIServerXMLHTTPRequest_24(ptr, option, value0))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e9196bfu, 0x13bau, 0x4dd4u, 0x91ca6c571f281495uL)
    }
}

interface IServerXMLHTTPRequestImpl : IXMLHTTPRequestImpl {
    fun setTimeouts(resolveTimeout: Int, connectTimeout: Int, sendTimeout: Int, receiveTimeout: Int): Int
    fun getOption(option: Int, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e9196bfu, 0x13bau, 0x4dd4u, 0x91ca6c571f281495uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e9196bfu, 0x13bau, 0x4dd4u, 0x91ca6c571f281495uL), guidOf(0xed8c108du, 0x4349u, 0x11d2u, 0x91a400c04f7969e8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).setRequestHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).getResponseHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).getAllResponseHeaders(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).get_statusText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).get_responseXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).get_responseText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).get_responseBody(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).get_responseStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).get_readyState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).put_onreadystatechange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IServerXMLHTTPRequestImpl).setTimeouts(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequestImpl).getOption(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIServerXMLHTTPRequest2_25(self: COpaquePointer?, a0: Int, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 25).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIServerXMLHTTPRequest2_26(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IServerXMLHTTPRequest2(ptr: COpaquePointer) : IServerXMLHTTPRequest(ptr) {
    fun setProxy(proxySetting: Int, varProxyServer: CValue<windows.win32.system.variant.VARIANT>, varBypassList: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIServerXMLHTTPRequest2_25(ptr, proxySetting, varProxyServer, varBypassList))
    fun setProxyCredentials(bstrUserName: CPointer<*>?, bstrPassword: CPointer<*>?): Int = checkHresult(abiIServerXMLHTTPRequest2_26(ptr, bstrUserName, bstrPassword))
    fun setProxyCredentials(bstrUserName: CValuesRef<*>?, bstrPassword: CValuesRef<*>?): Int = memScoped { setProxyCredentials(bstrUserName?.getPointer(this), bstrPassword?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e01311bu, 0xc322u, 0x4b0au, 0xbd77b90cfdc8dce7uL)
    }
}

interface IServerXMLHTTPRequest2Impl : IServerXMLHTTPRequestImpl {
    fun setProxyCredentials(bstrUserName: COpaquePointer?, bstrPassword: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2e01311bu, 0xc322u, 0x4b0au, 0xbd77b90cfdc8dce7uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2e01311bu, 0xc322u, 0x4b0au, 0xbd77b90cfdc8dce7uL), guidOf(0x2e9196bfu, 0x13bau, 0x4dd4u, 0x91ca6c571f281495uL), guidOf(0xed8c108du, 0x4349u, 0x11d2u, 0x91a400c04f7969e8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).setRequestHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).getResponseHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).getAllResponseHeaders(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).get_statusText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).get_responseXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).get_responseText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).get_responseBody(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).get_responseStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).get_readyState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).put_onreadystatechange(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: Int, a3: Int -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).setTimeouts(a0, a1, a2, a3) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).getOption(a0, a1) } },
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IServerXMLHTTPRequest2Impl).setProxyCredentials(a0, a1) } },
            ))
        }
    }
}

private fun abiIVBMXNamespaceManager_7(self: COpaquePointer?, a0: Short): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIVBMXNamespaceManager_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBMXNamespaceManager_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVBMXNamespaceManager_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVBMXNamespaceManager_11(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIVBMXNamespaceManager_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVBMXNamespaceManager_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBMXNamespaceManager_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBMXNamespaceManager_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBMXNamespaceManager_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBMXNamespaceManager_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IVBMXNamespaceManager(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_allowOverride(fOverride: Short): Int = checkHresult(abiIVBMXNamespaceManager_7(ptr, fOverride))
    fun get_allowOverride(fOverride: CPointer<*>?): Int = checkHresult(abiIVBMXNamespaceManager_8(ptr, fOverride))
    fun get_allowOverride(fOverride: CValuesRef<*>?): Int = memScoped { get_allowOverride(fOverride?.getPointer(this)) }
    fun reset(): Int = checkHresult(abiIVBMXNamespaceManager_9(ptr))
    fun pushContext(): Int = checkHresult(abiIVBMXNamespaceManager_10(ptr))
    fun pushNodeContext(contextNode: CPointer<*>?, fDeep: Short): Int = checkHresult(abiIVBMXNamespaceManager_11(ptr, contextNode, fDeep))
    fun pushNodeContext(contextNode: CValuesRef<*>?, fDeep: Short): Int = memScoped { pushNodeContext(contextNode?.getPointer(this), fDeep) }
    fun popContext(): Int = checkHresult(abiIVBMXNamespaceManager_12(ptr))
    fun declarePrefix(prefix: CPointer<*>?, namespaceURI: CPointer<*>?): Int = checkHresult(abiIVBMXNamespaceManager_13(ptr, prefix, namespaceURI))
    fun declarePrefix(prefix: CValuesRef<*>?, namespaceURI: CValuesRef<*>?): Int = memScoped { declarePrefix(prefix?.getPointer(this), namespaceURI?.getPointer(this)) }
    fun getDeclaredPrefixes(prefixes: CPointer<*>?): Int = checkHresult(abiIVBMXNamespaceManager_14(ptr, prefixes))
    fun getDeclaredPrefixes(prefixes: CValuesRef<*>?): Int = memScoped { getDeclaredPrefixes(prefixes?.getPointer(this)) }
    fun getPrefixes(namespaceURI: CPointer<*>?, prefixes: CPointer<*>?): Int = checkHresult(abiIVBMXNamespaceManager_15(ptr, namespaceURI, prefixes))
    fun getPrefixes(namespaceURI: CValuesRef<*>?, prefixes: CValuesRef<*>?): Int = memScoped { getPrefixes(namespaceURI?.getPointer(this), prefixes?.getPointer(this)) }
    fun getURI(prefix: CPointer<*>?, uri: CPointer<*>?): Int = checkHresult(abiIVBMXNamespaceManager_16(ptr, prefix, uri))
    fun getURI(prefix: CValuesRef<*>?, uri: CValuesRef<*>?): Int = memScoped { getURI(prefix?.getPointer(this), uri?.getPointer(this)) }
    fun getURIFromNode(strPrefix: CPointer<*>?, contextNode: CPointer<*>?, uri: CPointer<*>?): Int = checkHresult(abiIVBMXNamespaceManager_17(ptr, strPrefix, contextNode, uri))
    fun getURIFromNode(strPrefix: CValuesRef<*>?, contextNode: CValuesRef<*>?, uri: CValuesRef<*>?): Int = memScoped { getURIFromNode(strPrefix?.getPointer(this), contextNode?.getPointer(this), uri?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc90352f5u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL)
    }
}

interface IVBMXNamespaceManagerImpl : windows.win32.system.com.IDispatchImpl {
    fun put_allowOverride(fOverride: Short): Int
    fun get_allowOverride(fOverride: COpaquePointer?): Int
    fun reset(): Int
    fun pushContext(): Int
    fun pushNodeContext(contextNode: COpaquePointer?, fDeep: Short): Int
    fun popContext(): Int
    fun declarePrefix(prefix: COpaquePointer?, namespaceURI: COpaquePointer?): Int
    fun getDeclaredPrefixes(prefixes: COpaquePointer?): Int
    fun getPrefixes(namespaceURI: COpaquePointer?, prefixes: COpaquePointer?): Int
    fun getURI(prefix: COpaquePointer?, uri: COpaquePointer?): Int
    fun getURIFromNode(strPrefix: COpaquePointer?, contextNode: COpaquePointer?, uri: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc90352f5u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc90352f5u, 0x643cu, 0x4fbcu, 0xbb23e996eb2d51fduL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IVBMXNamespaceManagerImpl).put_allowOverride(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).get_allowOverride(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).reset() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).pushContext() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IVBMXNamespaceManagerImpl).pushNodeContext(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).popContext() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).declarePrefix(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).getDeclaredPrefixes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).getPrefixes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).getURI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVBMXNamespaceManagerImpl).getURIFromNode(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVBSAXAttributes_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXAttributes_8(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIVBSAXAttributes_9(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIVBSAXAttributes_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIVBSAXAttributes_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVBSAXAttributes_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBSAXAttributes_13(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIVBSAXAttributes_14(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVBSAXAttributes_15(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBSAXAttributes_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIVBSAXAttributes_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVBSAXAttributes_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IVBSAXAttributes(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_length(nLength: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_7(ptr, nLength))
    fun get_length(nLength: CValuesRef<*>?): Int = memScoped { get_length(nLength?.getPointer(this)) }
    fun getURI(nIndex: Int, strURI: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_8(ptr, nIndex, strURI))
    fun getURI(nIndex: Int, strURI: CValuesRef<*>?): Int = memScoped { getURI(nIndex, strURI?.getPointer(this)) }
    fun getLocalName(nIndex: Int, strLocalName: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_9(ptr, nIndex, strLocalName))
    fun getLocalName(nIndex: Int, strLocalName: CValuesRef<*>?): Int = memScoped { getLocalName(nIndex, strLocalName?.getPointer(this)) }
    fun getQName(nIndex: Int, strQName: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_10(ptr, nIndex, strQName))
    fun getQName(nIndex: Int, strQName: CValuesRef<*>?): Int = memScoped { getQName(nIndex, strQName?.getPointer(this)) }
    fun getIndexFromName(strURI: CPointer<*>?, strLocalName: CPointer<*>?, nIndex: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_11(ptr, strURI, strLocalName, nIndex))
    fun getIndexFromName(strURI: CValuesRef<*>?, strLocalName: CValuesRef<*>?, nIndex: CValuesRef<*>?): Int = memScoped { getIndexFromName(strURI?.getPointer(this), strLocalName?.getPointer(this), nIndex?.getPointer(this)) }
    fun getIndexFromQName(strQName: CPointer<*>?, nIndex: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_12(ptr, strQName, nIndex))
    fun getIndexFromQName(strQName: CValuesRef<*>?, nIndex: CValuesRef<*>?): Int = memScoped { getIndexFromQName(strQName?.getPointer(this), nIndex?.getPointer(this)) }
    fun getType(nIndex: Int, strType: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_13(ptr, nIndex, strType))
    fun getType(nIndex: Int, strType: CValuesRef<*>?): Int = memScoped { getType(nIndex, strType?.getPointer(this)) }
    fun getTypeFromName(strURI: CPointer<*>?, strLocalName: CPointer<*>?, strType: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_14(ptr, strURI, strLocalName, strType))
    fun getTypeFromName(strURI: CValuesRef<*>?, strLocalName: CValuesRef<*>?, strType: CValuesRef<*>?): Int = memScoped { getTypeFromName(strURI?.getPointer(this), strLocalName?.getPointer(this), strType?.getPointer(this)) }
    fun getTypeFromQName(strQName: CPointer<*>?, strType: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_15(ptr, strQName, strType))
    fun getTypeFromQName(strQName: CValuesRef<*>?, strType: CValuesRef<*>?): Int = memScoped { getTypeFromQName(strQName?.getPointer(this), strType?.getPointer(this)) }
    fun getValue(nIndex: Int, strValue: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_16(ptr, nIndex, strValue))
    fun getValue(nIndex: Int, strValue: CValuesRef<*>?): Int = memScoped { getValue(nIndex, strValue?.getPointer(this)) }
    fun getValueFromName(strURI: CPointer<*>?, strLocalName: CPointer<*>?, strValue: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_17(ptr, strURI, strLocalName, strValue))
    fun getValueFromName(strURI: CValuesRef<*>?, strLocalName: CValuesRef<*>?, strValue: CValuesRef<*>?): Int = memScoped { getValueFromName(strURI?.getPointer(this), strLocalName?.getPointer(this), strValue?.getPointer(this)) }
    fun getValueFromQName(strQName: CPointer<*>?, strValue: CPointer<*>?): Int = checkHresult(abiIVBSAXAttributes_18(ptr, strQName, strValue))
    fun getValueFromQName(strQName: CValuesRef<*>?, strValue: CValuesRef<*>?): Int = memScoped { getValueFromQName(strQName?.getPointer(this), strValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10dc0586u, 0x132bu, 0x4cacu, 0x8bb3db00ac8b7ee0uL)
    }
}

interface IVBSAXAttributesImpl : windows.win32.system.com.IDispatchImpl {
    fun get_length(nLength: COpaquePointer?): Int
    fun getURI(nIndex: Int, strURI: COpaquePointer?): Int
    fun getLocalName(nIndex: Int, strLocalName: COpaquePointer?): Int
    fun getQName(nIndex: Int, strQName: COpaquePointer?): Int
    fun getIndexFromName(strURI: COpaquePointer?, strLocalName: COpaquePointer?, nIndex: COpaquePointer?): Int
    fun getIndexFromQName(strQName: COpaquePointer?, nIndex: COpaquePointer?): Int
    fun getType(nIndex: Int, strType: COpaquePointer?): Int
    fun getTypeFromName(strURI: COpaquePointer?, strLocalName: COpaquePointer?, strType: COpaquePointer?): Int
    fun getTypeFromQName(strQName: COpaquePointer?, strType: COpaquePointer?): Int
    fun getValue(nIndex: Int, strValue: COpaquePointer?): Int
    fun getValueFromName(strURI: COpaquePointer?, strLocalName: COpaquePointer?, strValue: COpaquePointer?): Int
    fun getValueFromQName(strQName: COpaquePointer?, strValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x10dc0586u, 0x132bu, 0x4cacu, 0x8bb3db00ac8b7ee0uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x10dc0586u, 0x132bu, 0x4cacu, 0x8bb3db00ac8b7ee0uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getURI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getLocalName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getQName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getIndexFromName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getIndexFromQName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getType(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getTypeFromName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getTypeFromQName(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getValue(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getValueFromName(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXAttributesImpl).getValueFromQName(a0, a1) } },
            ))
        }
    }
}

private fun abiIVBSAXContentHandler_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXContentHandler_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVBSAXContentHandler_9(self: COpaquePointer?): Int = method(self, 9).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVBSAXContentHandler_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBSAXContentHandler_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXContentHandler_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

private fun abiIVBSAXContentHandler_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVBSAXContentHandler_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXContentHandler_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXContentHandler_16(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBSAXContentHandler_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVBSAXContentHandler(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun putref_documentLocator(oLocator: CPointer<*>?): Int = checkHresult(abiIVBSAXContentHandler_7(ptr, oLocator))
    fun putref_documentLocator(oLocator: CValuesRef<*>?): Int = memScoped { putref_documentLocator(oLocator?.getPointer(this)) }
    fun startDocument(): Int = checkHresult(abiIVBSAXContentHandler_8(ptr))
    fun endDocument(): Int = checkHresult(abiIVBSAXContentHandler_9(ptr))
    fun startPrefixMapping(strPrefix: CPointer<*>?, strURI: CPointer<*>?): Int = checkHresult(abiIVBSAXContentHandler_10(ptr, strPrefix, strURI))
    fun startPrefixMapping(strPrefix: CValuesRef<*>?, strURI: CValuesRef<*>?): Int = memScoped { startPrefixMapping(strPrefix?.getPointer(this), strURI?.getPointer(this)) }
    fun endPrefixMapping(strPrefix: CPointer<*>?): Int = checkHresult(abiIVBSAXContentHandler_11(ptr, strPrefix))
    fun endPrefixMapping(strPrefix: CValuesRef<*>?): Int = memScoped { endPrefixMapping(strPrefix?.getPointer(this)) }
    fun startElement(strNamespaceURI: CPointer<*>?, strLocalName: CPointer<*>?, strQName: CPointer<*>?, oAttributes: CPointer<*>?): Int = checkHresult(abiIVBSAXContentHandler_12(ptr, strNamespaceURI, strLocalName, strQName, oAttributes))
    fun startElement(strNamespaceURI: CValuesRef<*>?, strLocalName: CValuesRef<*>?, strQName: CValuesRef<*>?, oAttributes: CValuesRef<*>?): Int = memScoped { startElement(strNamespaceURI?.getPointer(this), strLocalName?.getPointer(this), strQName?.getPointer(this), oAttributes?.getPointer(this)) }
    fun endElement(strNamespaceURI: CPointer<*>?, strLocalName: CPointer<*>?, strQName: CPointer<*>?): Int = checkHresult(abiIVBSAXContentHandler_13(ptr, strNamespaceURI, strLocalName, strQName))
    fun endElement(strNamespaceURI: CValuesRef<*>?, strLocalName: CValuesRef<*>?, strQName: CValuesRef<*>?): Int = memScoped { endElement(strNamespaceURI?.getPointer(this), strLocalName?.getPointer(this), strQName?.getPointer(this)) }
    fun characters(strChars: CPointer<*>?): Int = checkHresult(abiIVBSAXContentHandler_14(ptr, strChars))
    fun characters(strChars: CValuesRef<*>?): Int = memScoped { characters(strChars?.getPointer(this)) }
    fun ignorableWhitespace(strChars: CPointer<*>?): Int = checkHresult(abiIVBSAXContentHandler_15(ptr, strChars))
    fun ignorableWhitespace(strChars: CValuesRef<*>?): Int = memScoped { ignorableWhitespace(strChars?.getPointer(this)) }
    fun processingInstruction(strTarget: CPointer<*>?, strData: CPointer<*>?): Int = checkHresult(abiIVBSAXContentHandler_16(ptr, strTarget, strData))
    fun processingInstruction(strTarget: CValuesRef<*>?, strData: CValuesRef<*>?): Int = memScoped { processingInstruction(strTarget?.getPointer(this), strData?.getPointer(this)) }
    fun skippedEntity(strName: CPointer<*>?): Int = checkHresult(abiIVBSAXContentHandler_17(ptr, strName))
    fun skippedEntity(strName: CValuesRef<*>?): Int = memScoped { skippedEntity(strName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ed7290au, 0x4dd5u, 0x4b46u, 0xbb264e4155e77faauL)
    }
}

interface IVBSAXContentHandlerImpl : windows.win32.system.com.IDispatchImpl {
    fun putref_documentLocator(oLocator: COpaquePointer?): Int
    fun startDocument(): Int
    fun endDocument(): Int
    fun startPrefixMapping(strPrefix: COpaquePointer?, strURI: COpaquePointer?): Int
    fun endPrefixMapping(strPrefix: COpaquePointer?): Int
    fun startElement(strNamespaceURI: COpaquePointer?, strLocalName: COpaquePointer?, strQName: COpaquePointer?, oAttributes: COpaquePointer?): Int
    fun endElement(strNamespaceURI: COpaquePointer?, strLocalName: COpaquePointer?, strQName: COpaquePointer?): Int
    fun characters(strChars: COpaquePointer?): Int
    fun ignorableWhitespace(strChars: COpaquePointer?): Int
    fun processingInstruction(strTarget: COpaquePointer?, strData: COpaquePointer?): Int
    fun skippedEntity(strName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2ed7290au, 0x4dd5u, 0x4b46u, 0xbb264e4155e77faauL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2ed7290au, 0x4dd5u, 0x4b46u, 0xbb264e4155e77faauL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).putref_documentLocator(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).startDocument() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).endDocument() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).startPrefixMapping(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).endPrefixMapping(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).startElement(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).endElement(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).characters(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).ignorableWhitespace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).processingInstruction(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXContentHandlerImpl).skippedEntity(a0) } },
            ))
        }
    }
}

private fun abiIVBSAXDTDHandler_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVBSAXDTDHandler_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3))

open class IVBSAXDTDHandler(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun notationDecl(strName: CPointer<*>?, strPublicId: CPointer<*>?, strSystemId: CPointer<*>?): Int = checkHresult(abiIVBSAXDTDHandler_7(ptr, strName, strPublicId, strSystemId))
    fun notationDecl(strName: CValuesRef<*>?, strPublicId: CValuesRef<*>?, strSystemId: CValuesRef<*>?): Int = memScoped { notationDecl(strName?.getPointer(this), strPublicId?.getPointer(this), strSystemId?.getPointer(this)) }
    fun unparsedEntityDecl(strName: CPointer<*>?, strPublicId: CPointer<*>?, strSystemId: CPointer<*>?, strNotationName: CPointer<*>?): Int = checkHresult(abiIVBSAXDTDHandler_8(ptr, strName, strPublicId, strSystemId, strNotationName))
    fun unparsedEntityDecl(strName: CValuesRef<*>?, strPublicId: CValuesRef<*>?, strSystemId: CValuesRef<*>?, strNotationName: CValuesRef<*>?): Int = memScoped { unparsedEntityDecl(strName?.getPointer(this), strPublicId?.getPointer(this), strSystemId?.getPointer(this), strNotationName?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24fb3297u, 0x302du, 0x4620u, 0xba393a732d850558uL)
    }
}

interface IVBSAXDTDHandlerImpl : windows.win32.system.com.IDispatchImpl {
    fun notationDecl(strName: COpaquePointer?, strPublicId: COpaquePointer?, strSystemId: COpaquePointer?): Int
    fun unparsedEntityDecl(strName: COpaquePointer?, strPublicId: COpaquePointer?, strSystemId: COpaquePointer?, strNotationName: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x24fb3297u, 0x302du, 0x4620u, 0xba393a732d850558uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x24fb3297u, 0x302du, 0x4620u, 0xba393a732d850558uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXDTDHandlerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXDTDHandlerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXDTDHandlerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBSAXDTDHandlerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXDTDHandlerImpl).notationDecl(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer? -> implemented(self) { (it as IVBSAXDTDHandlerImpl).unparsedEntityDecl(a0, a1, a2, a3) } },
            ))
        }
    }
}

private fun abiIVBSAXDeclHandler_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBSAXDeclHandler_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4))

private fun abiIVBSAXDeclHandler_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBSAXDeclHandler_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IVBSAXDeclHandler(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun elementDecl(strName: CPointer<*>?, strModel: CPointer<*>?): Int = checkHresult(abiIVBSAXDeclHandler_7(ptr, strName, strModel))
    fun elementDecl(strName: CValuesRef<*>?, strModel: CValuesRef<*>?): Int = memScoped { elementDecl(strName?.getPointer(this), strModel?.getPointer(this)) }
    fun attributeDecl(strElementName: CPointer<*>?, strAttributeName: CPointer<*>?, strType: CPointer<*>?, strValueDefault: CPointer<*>?, strValue: CPointer<*>?): Int = checkHresult(abiIVBSAXDeclHandler_8(ptr, strElementName, strAttributeName, strType, strValueDefault, strValue))
    fun attributeDecl(strElementName: CValuesRef<*>?, strAttributeName: CValuesRef<*>?, strType: CValuesRef<*>?, strValueDefault: CValuesRef<*>?, strValue: CValuesRef<*>?): Int = memScoped { attributeDecl(strElementName?.getPointer(this), strAttributeName?.getPointer(this), strType?.getPointer(this), strValueDefault?.getPointer(this), strValue?.getPointer(this)) }
    fun internalEntityDecl(strName: CPointer<*>?, strValue: CPointer<*>?): Int = checkHresult(abiIVBSAXDeclHandler_9(ptr, strName, strValue))
    fun internalEntityDecl(strName: CValuesRef<*>?, strValue: CValuesRef<*>?): Int = memScoped { internalEntityDecl(strName?.getPointer(this), strValue?.getPointer(this)) }
    fun externalEntityDecl(strName: CPointer<*>?, strPublicId: CPointer<*>?, strSystemId: CPointer<*>?): Int = checkHresult(abiIVBSAXDeclHandler_10(ptr, strName, strPublicId, strSystemId))
    fun externalEntityDecl(strName: CValuesRef<*>?, strPublicId: CValuesRef<*>?, strSystemId: CValuesRef<*>?): Int = memScoped { externalEntityDecl(strName?.getPointer(this), strPublicId?.getPointer(this), strSystemId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8917260u, 0x7579u, 0x4be1u, 0xb5dd7afbfa6f077buL)
    }
}

interface IVBSAXDeclHandlerImpl : windows.win32.system.com.IDispatchImpl {
    fun elementDecl(strName: COpaquePointer?, strModel: COpaquePointer?): Int
    fun attributeDecl(strElementName: COpaquePointer?, strAttributeName: COpaquePointer?, strType: COpaquePointer?, strValueDefault: COpaquePointer?, strValue: COpaquePointer?): Int
    fun internalEntityDecl(strName: COpaquePointer?, strValue: COpaquePointer?): Int
    fun externalEntityDecl(strName: COpaquePointer?, strPublicId: COpaquePointer?, strSystemId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe8917260u, 0x7579u, 0x4be1u, 0xb5dd7afbfa6f077buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe8917260u, 0x7579u, 0x4be1u, 0xb5dd7afbfa6f077buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXDeclHandlerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXDeclHandlerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXDeclHandlerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBSAXDeclHandlerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXDeclHandlerImpl).elementDecl(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXDeclHandlerImpl).attributeDecl(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXDeclHandlerImpl).internalEntityDecl(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXDeclHandlerImpl).externalEntityDecl(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVBSAXEntityResolver_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IVBSAXEntityResolver(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun resolveEntity(strPublicId: CPointer<*>?, strSystemId: CPointer<*>?, varInput: CPointer<*>?): Int = checkHresult(abiIVBSAXEntityResolver_7(ptr, strPublicId, strSystemId, varInput))
    fun resolveEntity(strPublicId: CValuesRef<*>?, strSystemId: CValuesRef<*>?, varInput: CValuesRef<*>?): Int = memScoped { resolveEntity(strPublicId?.getPointer(this), strSystemId?.getPointer(this), varInput?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc05d096u, 0xf45bu, 0x4acau, 0xad1aaa0bc25518dcuL)
    }
}

interface IVBSAXEntityResolverImpl : windows.win32.system.com.IDispatchImpl {
    fun resolveEntity(strPublicId: COpaquePointer?, strSystemId: COpaquePointer?, varInput: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xc05d096u, 0xf45bu, 0x4acau, 0xad1aaa0bc25518dcuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xc05d096u, 0xf45bu, 0x4acau, 0xad1aaa0bc25518dcuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXEntityResolverImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXEntityResolverImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXEntityResolverImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBSAXEntityResolverImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXEntityResolverImpl).resolveEntity(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVBSAXErrorHandler_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIVBSAXErrorHandler_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

private fun abiIVBSAXErrorHandler_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: Int): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long, Int) -> Int>>()!!(address(self), address(a0), address(a1), a2)

open class IVBSAXErrorHandler(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun error(oLocator: CPointer<*>?, strErrorMessage: CPointer<*>?, nErrorCode: Int): Int = checkHresult(abiIVBSAXErrorHandler_7(ptr, oLocator, strErrorMessage, nErrorCode))
    fun error(oLocator: CValuesRef<*>?, strErrorMessage: CValuesRef<*>?, nErrorCode: Int): Int = memScoped { error(oLocator?.getPointer(this), strErrorMessage?.getPointer(this), nErrorCode) }
    fun fatalError(oLocator: CPointer<*>?, strErrorMessage: CPointer<*>?, nErrorCode: Int): Int = checkHresult(abiIVBSAXErrorHandler_8(ptr, oLocator, strErrorMessage, nErrorCode))
    fun fatalError(oLocator: CValuesRef<*>?, strErrorMessage: CValuesRef<*>?, nErrorCode: Int): Int = memScoped { fatalError(oLocator?.getPointer(this), strErrorMessage?.getPointer(this), nErrorCode) }
    fun ignorableWarning(oLocator: CPointer<*>?, strErrorMessage: CPointer<*>?, nErrorCode: Int): Int = checkHresult(abiIVBSAXErrorHandler_9(ptr, oLocator, strErrorMessage, nErrorCode))
    fun ignorableWarning(oLocator: CValuesRef<*>?, strErrorMessage: CValuesRef<*>?, nErrorCode: Int): Int = memScoped { ignorableWarning(oLocator?.getPointer(this), strErrorMessage?.getPointer(this), nErrorCode) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd963d3feu, 0x173cu, 0x4862u, 0x9095b92f66995f52uL)
    }
}

interface IVBSAXErrorHandlerImpl : windows.win32.system.com.IDispatchImpl {
    fun error(oLocator: COpaquePointer?, strErrorMessage: COpaquePointer?, nErrorCode: Int): Int
    fun fatalError(oLocator: COpaquePointer?, strErrorMessage: COpaquePointer?, nErrorCode: Int): Int
    fun ignorableWarning(oLocator: COpaquePointer?, strErrorMessage: COpaquePointer?, nErrorCode: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd963d3feu, 0x173cu, 0x4862u, 0x9095b92f66995f52uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd963d3feu, 0x173cu, 0x4862u, 0x9095b92f66995f52uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXErrorHandlerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXErrorHandlerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXErrorHandlerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBSAXErrorHandlerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IVBSAXErrorHandlerImpl).error(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IVBSAXErrorHandlerImpl).fatalError(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: Int -> implemented(self) { (it as IVBSAXErrorHandlerImpl).ignorableWarning(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIVBSAXLexicalHandler_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIVBSAXLexicalHandler_8(self: COpaquePointer?): Int = method(self, 8).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVBSAXLexicalHandler_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXLexicalHandler_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXLexicalHandler_11(self: COpaquePointer?): Int = method(self, 11).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVBSAXLexicalHandler_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIVBSAXLexicalHandler_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVBSAXLexicalHandler(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun startDTD(strName: CPointer<*>?, strPublicId: CPointer<*>?, strSystemId: CPointer<*>?): Int = checkHresult(abiIVBSAXLexicalHandler_7(ptr, strName, strPublicId, strSystemId))
    fun startDTD(strName: CValuesRef<*>?, strPublicId: CValuesRef<*>?, strSystemId: CValuesRef<*>?): Int = memScoped { startDTD(strName?.getPointer(this), strPublicId?.getPointer(this), strSystemId?.getPointer(this)) }
    fun endDTD(): Int = checkHresult(abiIVBSAXLexicalHandler_8(ptr))
    fun startEntity(strName: CPointer<*>?): Int = checkHresult(abiIVBSAXLexicalHandler_9(ptr, strName))
    fun startEntity(strName: CValuesRef<*>?): Int = memScoped { startEntity(strName?.getPointer(this)) }
    fun endEntity(strName: CPointer<*>?): Int = checkHresult(abiIVBSAXLexicalHandler_10(ptr, strName))
    fun endEntity(strName: CValuesRef<*>?): Int = memScoped { endEntity(strName?.getPointer(this)) }
    fun startCDATA(): Int = checkHresult(abiIVBSAXLexicalHandler_11(ptr))
    fun endCDATA(): Int = checkHresult(abiIVBSAXLexicalHandler_12(ptr))
    fun comment(strChars: CPointer<*>?): Int = checkHresult(abiIVBSAXLexicalHandler_13(ptr, strChars))
    fun comment(strChars: CValuesRef<*>?): Int = memScoped { comment(strChars?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32aac35u, 0x8c0eu, 0x4d9du, 0x979fe3b702935576uL)
    }
}

interface IVBSAXLexicalHandlerImpl : windows.win32.system.com.IDispatchImpl {
    fun startDTD(strName: COpaquePointer?, strPublicId: COpaquePointer?, strSystemId: COpaquePointer?): Int
    fun endDTD(): Int
    fun startEntity(strName: COpaquePointer?): Int
    fun endEntity(strName: COpaquePointer?): Int
    fun startCDATA(): Int
    fun endCDATA(): Int
    fun comment(strChars: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x32aac35u, 0x8c0eu, 0x4d9du, 0x979fe3b702935576uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x32aac35u, 0x8c0eu, 0x4d9du, 0x979fe3b702935576uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).startDTD(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).endDTD() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).startEntity(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).endEntity(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).startCDATA() } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).endCDATA() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXLexicalHandlerImpl).comment(a0) } },
            ))
        }
    }
}

private fun abiIVBSAXLocator_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXLocator_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXLocator_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXLocator_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVBSAXLocator(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_columnNumber(nColumn: CPointer<*>?): Int = checkHresult(abiIVBSAXLocator_7(ptr, nColumn))
    fun get_columnNumber(nColumn: CValuesRef<*>?): Int = memScoped { get_columnNumber(nColumn?.getPointer(this)) }
    fun get_lineNumber(nLine: CPointer<*>?): Int = checkHresult(abiIVBSAXLocator_8(ptr, nLine))
    fun get_lineNumber(nLine: CValuesRef<*>?): Int = memScoped { get_lineNumber(nLine?.getPointer(this)) }
    fun get_publicId(strPublicId: CPointer<*>?): Int = checkHresult(abiIVBSAXLocator_9(ptr, strPublicId))
    fun get_publicId(strPublicId: CValuesRef<*>?): Int = memScoped { get_publicId(strPublicId?.getPointer(this)) }
    fun get_systemId(strSystemId: CPointer<*>?): Int = checkHresult(abiIVBSAXLocator_10(ptr, strSystemId))
    fun get_systemId(strSystemId: CValuesRef<*>?): Int = memScoped { get_systemId(strSystemId?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x796e7ac5u, 0x5aa2u, 0x4effu, 0xacad3faaf01a3288uL)
    }
}

interface IVBSAXLocatorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_columnNumber(nColumn: COpaquePointer?): Int
    fun get_lineNumber(nLine: COpaquePointer?): Int
    fun get_publicId(strPublicId: COpaquePointer?): Int
    fun get_systemId(strSystemId: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x796e7ac5u, 0x5aa2u, 0x4effu, 0xacad3faaf01a3288uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x796e7ac5u, 0x5aa2u, 0x4effu, 0xacad3faaf01a3288uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXLocatorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXLocatorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXLocatorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBSAXLocatorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXLocatorImpl).get_columnNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXLocatorImpl).get_lineNumber(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXLocatorImpl).get_publicId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXLocatorImpl).get_systemId(a0) } },
            ))
        }
    }
}

private fun abiIVBSAXXMLFilter_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLFilter_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVBSAXXMLFilter(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_parent(oReader: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLFilter_7(ptr, oReader))
    fun get_parent(oReader: CValuesRef<*>?): Int = memScoped { get_parent(oReader?.getPointer(this)) }
    fun putref_parent(oReader: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLFilter_8(ptr, oReader))
    fun putref_parent(oReader: CValuesRef<*>?): Int = memScoped { putref_parent(oReader?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1299eb1bu, 0x5b88u, 0x433eu, 0x82de82ca75ad4e04uL)
    }
}

interface IVBSAXXMLFilterImpl : windows.win32.system.com.IDispatchImpl {
    fun get_parent(oReader: COpaquePointer?): Int
    fun putref_parent(oReader: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x1299eb1bu, 0x5b88u, 0x433eu, 0x82de82ca75ad4e04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x1299eb1bu, 0x5b88u, 0x433eu, 0x82de82ca75ad4e04uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLFilterImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLFilterImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLFilterImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLFilterImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLFilterImpl).get_parent(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLFilterImpl).putref_parent(a0) } },
            ))
        }
    }
}

private fun abiIVBSAXXMLReader_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBSAXXMLReader_8(self: COpaquePointer?, a0: CPointer<*>?, a1: Short): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1.toInt())

private fun abiIVBSAXXMLReader_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIVBSAXXMLReader_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIVBSAXXMLReader_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIVBSAXXMLReader_23(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIVBSAXXMLReader_24(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IVBSAXXMLReader(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun getFeature(strName: CPointer<*>?, fValue: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_7(ptr, strName, fValue))
    fun getFeature(strName: CValuesRef<*>?, fValue: CValuesRef<*>?): Int = memScoped { getFeature(strName?.getPointer(this), fValue?.getPointer(this)) }
    fun putFeature(strName: CPointer<*>?, fValue: Short): Int = checkHresult(abiIVBSAXXMLReader_8(ptr, strName, fValue))
    fun putFeature(strName: CValuesRef<*>?, fValue: Short): Int = memScoped { putFeature(strName?.getPointer(this), fValue) }
    fun getProperty(strName: CPointer<*>?, varValue: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_9(ptr, strName, varValue))
    fun getProperty(strName: CValuesRef<*>?, varValue: CValuesRef<*>?): Int = memScoped { getProperty(strName?.getPointer(this), varValue?.getPointer(this)) }
    fun putProperty(strName: CPointer<*>?, varValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIVBSAXXMLReader_10(ptr, strName, varValue))
    fun putProperty(strName: CValuesRef<*>?, varValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { putProperty(strName?.getPointer(this), varValue) }
    fun get_entityResolver(oResolver: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_11(ptr, oResolver))
    fun get_entityResolver(oResolver: CValuesRef<*>?): Int = memScoped { get_entityResolver(oResolver?.getPointer(this)) }
    fun putref_entityResolver(oResolver: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_12(ptr, oResolver))
    fun putref_entityResolver(oResolver: CValuesRef<*>?): Int = memScoped { putref_entityResolver(oResolver?.getPointer(this)) }
    fun get_contentHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_13(ptr, oHandler))
    fun get_contentHandler(oHandler: CValuesRef<*>?): Int = memScoped { get_contentHandler(oHandler?.getPointer(this)) }
    fun putref_contentHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_14(ptr, oHandler))
    fun putref_contentHandler(oHandler: CValuesRef<*>?): Int = memScoped { putref_contentHandler(oHandler?.getPointer(this)) }
    fun get_dtdHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_15(ptr, oHandler))
    fun get_dtdHandler(oHandler: CValuesRef<*>?): Int = memScoped { get_dtdHandler(oHandler?.getPointer(this)) }
    fun putref_dtdHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_16(ptr, oHandler))
    fun putref_dtdHandler(oHandler: CValuesRef<*>?): Int = memScoped { putref_dtdHandler(oHandler?.getPointer(this)) }
    fun get_errorHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_17(ptr, oHandler))
    fun get_errorHandler(oHandler: CValuesRef<*>?): Int = memScoped { get_errorHandler(oHandler?.getPointer(this)) }
    fun putref_errorHandler(oHandler: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_18(ptr, oHandler))
    fun putref_errorHandler(oHandler: CValuesRef<*>?): Int = memScoped { putref_errorHandler(oHandler?.getPointer(this)) }
    fun get_baseURL(strBaseURL: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_19(ptr, strBaseURL))
    fun get_baseURL(strBaseURL: CValuesRef<*>?): Int = memScoped { get_baseURL(strBaseURL?.getPointer(this)) }
    fun put_baseURL(strBaseURL: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_20(ptr, strBaseURL))
    fun put_baseURL(strBaseURL: CValuesRef<*>?): Int = memScoped { put_baseURL(strBaseURL?.getPointer(this)) }
    fun get_secureBaseURL(strSecureBaseURL: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_21(ptr, strSecureBaseURL))
    fun get_secureBaseURL(strSecureBaseURL: CValuesRef<*>?): Int = memScoped { get_secureBaseURL(strSecureBaseURL?.getPointer(this)) }
    fun put_secureBaseURL(strSecureBaseURL: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_22(ptr, strSecureBaseURL))
    fun put_secureBaseURL(strSecureBaseURL: CValuesRef<*>?): Int = memScoped { put_secureBaseURL(strSecureBaseURL?.getPointer(this)) }
    fun parse(varInput: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIVBSAXXMLReader_23(ptr, varInput))
    fun parseURL(strURL: CPointer<*>?): Int = checkHresult(abiIVBSAXXMLReader_24(ptr, strURL))
    fun parseURL(strURL: CValuesRef<*>?): Int = memScoped { parseURL(strURL?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c033caau, 0x6cd6u, 0x4f73u, 0xb7284531af74945fuL)
    }
}

interface IVBSAXXMLReaderImpl : windows.win32.system.com.IDispatchImpl {
    fun getFeature(strName: COpaquePointer?, fValue: COpaquePointer?): Int
    fun putFeature(strName: COpaquePointer?, fValue: Short): Int
    fun getProperty(strName: COpaquePointer?, varValue: COpaquePointer?): Int
    fun get_entityResolver(oResolver: COpaquePointer?): Int
    fun putref_entityResolver(oResolver: COpaquePointer?): Int
    fun get_contentHandler(oHandler: COpaquePointer?): Int
    fun putref_contentHandler(oHandler: COpaquePointer?): Int
    fun get_dtdHandler(oHandler: COpaquePointer?): Int
    fun putref_dtdHandler(oHandler: COpaquePointer?): Int
    fun get_errorHandler(oHandler: COpaquePointer?): Int
    fun putref_errorHandler(oHandler: COpaquePointer?): Int
    fun get_baseURL(strBaseURL: COpaquePointer?): Int
    fun put_baseURL(strBaseURL: COpaquePointer?): Int
    fun get_secureBaseURL(strSecureBaseURL: COpaquePointer?): Int
    fun put_secureBaseURL(strSecureBaseURL: COpaquePointer?): Int
    fun parseURL(strURL: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x8c033caau, 0x6cd6u, 0x4f73u, 0xb7284531af74945fuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x8c033caau, 0x6cd6u, 0x4f73u, 0xb7284531af74945fuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).getFeature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short -> implemented(self) { (it as IVBSAXXMLReaderImpl).putFeature(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).getProperty(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).get_entityResolver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).putref_entityResolver(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).get_contentHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).putref_contentHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).get_dtdHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).putref_dtdHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).get_errorHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).putref_errorHandler(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).get_baseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).put_baseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).get_secureBaseURL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).put_secureBaseURL(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IVBSAXXMLReaderImpl).parseURL(a0) } },
            ))
        }
    }
}

private fun abiIXMLAttribute_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLAttribute_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLAttribute(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_name(n: CPointer<*>?): Int = checkHresult(abiIXMLAttribute_7(ptr, n))
    fun get_name(n: CValuesRef<*>?): Int = memScoped { get_name(n?.getPointer(this)) }
    fun get_value(v: CPointer<*>?): Int = checkHresult(abiIXMLAttribute_8(ptr, v))
    fun get_value(v: CValuesRef<*>?): Int = memScoped { get_value(v?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4d4a0fcu, 0x3b73u, 0x11d1u, 0xb2b400c04fb92596uL)
    }
}

interface IXMLAttributeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_name(n: COpaquePointer?): Int
    fun get_value(v: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xd4d4a0fcu, 0x3b73u, 0x11d1u, 0xb2b400c04fb92596uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xd4d4a0fcu, 0x3b73u, 0x11d1u, 0xb2b400c04fb92596uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLAttributeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLAttributeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLAttributeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLAttributeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLAttributeImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLAttributeImpl).get_value(a0) } },
            ))
        }
    }
}

private fun abiIXMLDOMAttribute_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMAttribute_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMAttribute_45(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IXMLDOMAttribute(ptr: COpaquePointer) : IXMLDOMNode(ptr) {
    fun get_name(attributeName: CPointer<*>?): Int = checkHresult(abiIXMLDOMAttribute_43(ptr, attributeName))
    fun get_name(attributeName: CValuesRef<*>?): Int = memScoped { get_name(attributeName?.getPointer(this)) }
    fun get_value(attributeValue: CPointer<*>?): Int = checkHresult(abiIXMLDOMAttribute_44(ptr, attributeValue))
    fun get_value(attributeValue: CValuesRef<*>?): Int = memScoped { get_value(attributeValue?.getPointer(this)) }
    fun put_value(attributeValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMAttribute_45(ptr, attributeValue))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf85u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMAttributeImpl : IXMLDOMNodeImpl {
    fun get_name(attributeName: COpaquePointer?): Int
    fun get_value(attributeValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf85u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf85u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMAttributeImpl).get_value(a0) } },
                null,
            ))
        }
    }
}

open class IXMLDOMCDATASection(ptr: COpaquePointer) : IXMLDOMText(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8au, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMCDATASectionImpl : IXMLDOMTextImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8au, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf8au, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf87u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf84u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).put_data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).substringData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).appendData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).insertData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IXMLDOMCDATASectionImpl).deleteData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).replaceData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCDATASectionImpl).splitText(a0, a1) } },
            ))
        }
    }
}

private fun abiIXMLDOMCharacterData_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMCharacterData_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMCharacterData_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMCharacterData_46(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

private fun abiIXMLDOMCharacterData_47(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMCharacterData_48(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXMLDOMCharacterData_49(self: COpaquePointer?, a0: Int, a1: Int): Int = method(self, 49).toCPointer<CFunction<(Long, Int, Int) -> Int>>()!!(address(self), a0, a1)

private fun abiIXMLDOMCharacterData_50(self: COpaquePointer?, a0: Int, a1: Int, a2: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Int, Int, Long) -> Int>>()!!(address(self), a0, a1, address(a2))

open class IXMLDOMCharacterData(ptr: COpaquePointer) : IXMLDOMNode(ptr) {
    fun get_data(data: CPointer<*>?): Int = checkHresult(abiIXMLDOMCharacterData_43(ptr, data))
    fun get_data(data: CValuesRef<*>?): Int = memScoped { get_data(data?.getPointer(this)) }
    fun put_data(data: CPointer<*>?): Int = checkHresult(abiIXMLDOMCharacterData_44(ptr, data))
    fun put_data(data: CValuesRef<*>?): Int = memScoped { put_data(data?.getPointer(this)) }
    fun get_length(dataLength: CPointer<*>?): Int = checkHresult(abiIXMLDOMCharacterData_45(ptr, dataLength))
    fun get_length(dataLength: CValuesRef<*>?): Int = memScoped { get_length(dataLength?.getPointer(this)) }
    fun substringData(offset: Int, count: Int, data: CPointer<*>?): Int = checkHresult(abiIXMLDOMCharacterData_46(ptr, offset, count, data))
    fun substringData(offset: Int, count: Int, data: CValuesRef<*>?): Int = memScoped { substringData(offset, count, data?.getPointer(this)) }
    fun appendData(data: CPointer<*>?): Int = checkHresult(abiIXMLDOMCharacterData_47(ptr, data))
    fun appendData(data: CValuesRef<*>?): Int = memScoped { appendData(data?.getPointer(this)) }
    fun insertData(offset: Int, data: CPointer<*>?): Int = checkHresult(abiIXMLDOMCharacterData_48(ptr, offset, data))
    fun insertData(offset: Int, data: CValuesRef<*>?): Int = memScoped { insertData(offset, data?.getPointer(this)) }
    fun deleteData(offset: Int, count: Int): Int = checkHresult(abiIXMLDOMCharacterData_49(ptr, offset, count))
    fun replaceData(offset: Int, count: Int, data: CPointer<*>?): Int = checkHresult(abiIXMLDOMCharacterData_50(ptr, offset, count, data))
    fun replaceData(offset: Int, count: Int, data: CValuesRef<*>?): Int = memScoped { replaceData(offset, count, data?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf84u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMCharacterDataImpl : IXMLDOMNodeImpl {
    fun get_data(data: COpaquePointer?): Int
    fun put_data(data: COpaquePointer?): Int
    fun get_length(dataLength: COpaquePointer?): Int
    fun substringData(offset: Int, count: Int, data: COpaquePointer?): Int
    fun appendData(data: COpaquePointer?): Int
    fun insertData(offset: Int, data: COpaquePointer?): Int
    fun deleteData(offset: Int, count: Int): Int
    fun replaceData(offset: Int, count: Int, data: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf84u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf84u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).put_data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).substringData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).appendData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).insertData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IXMLDOMCharacterDataImpl).deleteData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCharacterDataImpl).replaceData(a0, a1, a2) } },
            ))
        }
    }
}

open class IXMLDOMComment(ptr: COpaquePointer) : IXMLDOMCharacterData(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf88u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMCommentImpl : IXMLDOMCharacterDataImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf88u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf88u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf84u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).put_data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).substringData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).appendData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).insertData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IXMLDOMCommentImpl).deleteData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMCommentImpl).replaceData(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIXMLDOMDocument_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_47(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMDocument_48(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMDocument_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMDocument_51(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMDocument_52(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 52).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXMLDOMDocument_53(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 53).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMDocument_54(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 54).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMDocument_55(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 55).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMDocument_56(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?): Int = memScoped { method(self, 56).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), address(a2), address(a3)) }

private fun abiIXMLDOMDocument_57(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 57).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMDocument_58(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?): Int = memScoped { method(self, 58).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1)) }

private fun abiIXMLDOMDocument_59(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 59).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_60(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 60).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_61(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 61).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_62(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 62).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_63(self: COpaquePointer?, a0: Short): Int = method(self, 63).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXMLDOMDocument_64(self: COpaquePointer?): Int = method(self, 64).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXMLDOMDocument_65(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 65).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMDocument_66(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 66).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLDOMDocument_67(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 67).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_68(self: COpaquePointer?, a0: Short): Int = method(self, 68).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXMLDOMDocument_69(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 69).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_70(self: COpaquePointer?, a0: Short): Int = method(self, 70).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXMLDOMDocument_71(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 71).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument_72(self: COpaquePointer?, a0: Short): Int = method(self, 72).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXMLDOMDocument_73(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 73).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLDOMDocument_74(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 74).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLDOMDocument_75(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 75).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IXMLDOMDocument(ptr: COpaquePointer) : IXMLDOMNode(ptr) {
    fun get_doctype(documentType: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_43(ptr, documentType))
    fun get_doctype(documentType: CValuesRef<*>?): Int = memScoped { get_doctype(documentType?.getPointer(this)) }
    fun get_implementation(impl: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_44(ptr, impl))
    fun get_implementation(impl: CValuesRef<*>?): Int = memScoped { get_implementation(impl?.getPointer(this)) }
    fun get_documentElement(DOMElement: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_45(ptr, DOMElement))
    fun get_documentElement(DOMElement: CValuesRef<*>?): Int = memScoped { get_documentElement(DOMElement?.getPointer(this)) }
    fun putref_documentElement(DOMElement: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_46(ptr, DOMElement))
    fun putref_documentElement(DOMElement: CValuesRef<*>?): Int = memScoped { putref_documentElement(DOMElement?.getPointer(this)) }
    fun createElement(tagName: CPointer<*>?, element: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_47(ptr, tagName, element))
    fun createElement(tagName: CValuesRef<*>?, element: CValuesRef<*>?): Int = memScoped { createElement(tagName?.getPointer(this), element?.getPointer(this)) }
    fun createDocumentFragment(docFrag: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_48(ptr, docFrag))
    fun createDocumentFragment(docFrag: CValuesRef<*>?): Int = memScoped { createDocumentFragment(docFrag?.getPointer(this)) }
    fun createTextNode(data: CPointer<*>?, text: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_49(ptr, data, text))
    fun createTextNode(data: CValuesRef<*>?, text: CValuesRef<*>?): Int = memScoped { createTextNode(data?.getPointer(this), text?.getPointer(this)) }
    fun createComment(data: CPointer<*>?, comment: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_50(ptr, data, comment))
    fun createComment(data: CValuesRef<*>?, comment: CValuesRef<*>?): Int = memScoped { createComment(data?.getPointer(this), comment?.getPointer(this)) }
    fun createCDATASection(data: CPointer<*>?, cdata: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_51(ptr, data, cdata))
    fun createCDATASection(data: CValuesRef<*>?, cdata: CValuesRef<*>?): Int = memScoped { createCDATASection(data?.getPointer(this), cdata?.getPointer(this)) }
    fun createProcessingInstruction(target: CPointer<*>?, data: CPointer<*>?, pi: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_52(ptr, target, data, pi))
    fun createProcessingInstruction(target: CValuesRef<*>?, data: CValuesRef<*>?, pi: CValuesRef<*>?): Int = memScoped { createProcessingInstruction(target?.getPointer(this), data?.getPointer(this), pi?.getPointer(this)) }
    fun createAttribute(name: CPointer<*>?, attribute: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_53(ptr, name, attribute))
    fun createAttribute(name: CValuesRef<*>?, attribute: CValuesRef<*>?): Int = memScoped { createAttribute(name?.getPointer(this), attribute?.getPointer(this)) }
    fun createEntityReference(name: CPointer<*>?, entityRef: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_54(ptr, name, entityRef))
    fun createEntityReference(name: CValuesRef<*>?, entityRef: CValuesRef<*>?): Int = memScoped { createEntityReference(name?.getPointer(this), entityRef?.getPointer(this)) }
    fun getElementsByTagName(tagName: CPointer<*>?, resultList: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_55(ptr, tagName, resultList))
    fun getElementsByTagName(tagName: CValuesRef<*>?, resultList: CValuesRef<*>?): Int = memScoped { getElementsByTagName(tagName?.getPointer(this), resultList?.getPointer(this)) }
    fun createNode(Type: CValue<windows.win32.system.variant.VARIANT>, name: CPointer<*>?, namespaceURI: CPointer<*>?, node: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_56(ptr, Type, name, namespaceURI, node))
    fun createNode(Type: CValue<windows.win32.system.variant.VARIANT>, name: CValuesRef<*>?, namespaceURI: CValuesRef<*>?, node: CValuesRef<*>?): Int = memScoped { createNode(Type, name?.getPointer(this), namespaceURI?.getPointer(this), node?.getPointer(this)) }
    fun nodeFromID(idString: CPointer<*>?, node: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_57(ptr, idString, node))
    fun nodeFromID(idString: CValuesRef<*>?, node: CValuesRef<*>?): Int = memScoped { nodeFromID(idString?.getPointer(this), node?.getPointer(this)) }
    fun load(xmlSource: CValue<windows.win32.system.variant.VARIANT>, isSuccessful: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_58(ptr, xmlSource, isSuccessful))
    fun load(xmlSource: CValue<windows.win32.system.variant.VARIANT>, isSuccessful: CValuesRef<*>?): Int = memScoped { load(xmlSource, isSuccessful?.getPointer(this)) }
    fun get_readyState(value0: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_59(ptr, value0))
    fun get_readyState(value0: CValuesRef<*>?): Int = memScoped { get_readyState(value0?.getPointer(this)) }
    fun get_parseError(errorObj: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_60(ptr, errorObj))
    fun get_parseError(errorObj: CValuesRef<*>?): Int = memScoped { get_parseError(errorObj?.getPointer(this)) }
    fun get_url(urlString: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_61(ptr, urlString))
    fun get_url(urlString: CValuesRef<*>?): Int = memScoped { get_url(urlString?.getPointer(this)) }
    fun get_async(isAsync: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_62(ptr, isAsync))
    fun get_async(isAsync: CValuesRef<*>?): Int = memScoped { get_async(isAsync?.getPointer(this)) }
    fun put_async(isAsync: Short): Int = checkHresult(abiIXMLDOMDocument_63(ptr, isAsync))
    fun abort(): Int = checkHresult(abiIXMLDOMDocument_64(ptr))
    fun loadXML(bstrXML: CPointer<*>?, isSuccessful: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_65(ptr, bstrXML, isSuccessful))
    fun loadXML(bstrXML: CValuesRef<*>?, isSuccessful: CValuesRef<*>?): Int = memScoped { loadXML(bstrXML?.getPointer(this), isSuccessful?.getPointer(this)) }
    fun save(destination: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMDocument_66(ptr, destination))
    fun get_validateOnParse(isValidating: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_67(ptr, isValidating))
    fun get_validateOnParse(isValidating: CValuesRef<*>?): Int = memScoped { get_validateOnParse(isValidating?.getPointer(this)) }
    fun put_validateOnParse(isValidating: Short): Int = checkHresult(abiIXMLDOMDocument_68(ptr, isValidating))
    fun get_resolveExternals(isResolving: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_69(ptr, isResolving))
    fun get_resolveExternals(isResolving: CValuesRef<*>?): Int = memScoped { get_resolveExternals(isResolving?.getPointer(this)) }
    fun put_resolveExternals(isResolving: Short): Int = checkHresult(abiIXMLDOMDocument_70(ptr, isResolving))
    fun get_preserveWhiteSpace(isPreserving: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument_71(ptr, isPreserving))
    fun get_preserveWhiteSpace(isPreserving: CValuesRef<*>?): Int = memScoped { get_preserveWhiteSpace(isPreserving?.getPointer(this)) }
    fun put_preserveWhiteSpace(isPreserving: Short): Int = checkHresult(abiIXMLDOMDocument_72(ptr, isPreserving))
    fun put_onreadystatechange(readystatechangeSink: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMDocument_73(ptr, readystatechangeSink))
    fun put_ondataavailable(ondataavailableSink: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMDocument_74(ptr, ondataavailableSink))
    fun put_ontransformnode(ontransformnodeSink: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMDocument_75(ptr, ontransformnodeSink))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf81u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMDocumentImpl : IXMLDOMNodeImpl {
    fun get_doctype(documentType: COpaquePointer?): Int
    fun get_implementation(impl: COpaquePointer?): Int
    fun get_documentElement(DOMElement: COpaquePointer?): Int
    fun putref_documentElement(DOMElement: COpaquePointer?): Int
    fun createElement(tagName: COpaquePointer?, element: COpaquePointer?): Int
    fun createDocumentFragment(docFrag: COpaquePointer?): Int
    fun createTextNode(data: COpaquePointer?, text: COpaquePointer?): Int
    fun createComment(data: COpaquePointer?, comment: COpaquePointer?): Int
    fun createCDATASection(data: COpaquePointer?, cdata: COpaquePointer?): Int
    fun createProcessingInstruction(target: COpaquePointer?, data: COpaquePointer?, pi: COpaquePointer?): Int
    fun createAttribute(name: COpaquePointer?, attribute: COpaquePointer?): Int
    fun createEntityReference(name: COpaquePointer?, entityRef: COpaquePointer?): Int
    fun getElementsByTagName(tagName: COpaquePointer?, resultList: COpaquePointer?): Int
    fun nodeFromID(idString: COpaquePointer?, node: COpaquePointer?): Int
    fun get_readyState(value0: COpaquePointer?): Int
    fun get_parseError(errorObj: COpaquePointer?): Int
    fun get_url(urlString: COpaquePointer?): Int
    fun get_async(isAsync: COpaquePointer?): Int
    fun put_async(isAsync: Short): Int
    fun abort(): Int
    fun loadXML(bstrXML: COpaquePointer?, isSuccessful: COpaquePointer?): Int
    fun get_validateOnParse(isValidating: COpaquePointer?): Int
    fun put_validateOnParse(isValidating: Short): Int
    fun get_resolveExternals(isResolving: COpaquePointer?): Int
    fun put_resolveExternals(isResolving: Short): Int
    fun get_preserveWhiteSpace(isPreserving: COpaquePointer?): Int
    fun put_preserveWhiteSpace(isPreserving: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf81u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf81u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_doctype(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_implementation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_documentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).putref_documentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).createElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).createDocumentFragment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).createTextNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).createComment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).createCDATASection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).createProcessingInstruction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).createAttribute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).createEntityReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).getElementsByTagName(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).nodeFromID(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_readyState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_parseError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_async(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocumentImpl).put_async(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).loadXML(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_validateOnParse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocumentImpl).put_validateOnParse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_resolveExternals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocumentImpl).put_resolveExternals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentImpl).get_preserveWhiteSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocumentImpl).put_preserveWhiteSpace(a0) } },
                null,
                null,
                null,
            ))
        }
    }
}

private fun abiIXMLDOMDocument2_76(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 76).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument2_77(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 77).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument2_78(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 78).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLDOMDocument2_79(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 79).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocument2_80(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 80).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLDOMDocument2_81(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 81).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXMLDOMDocument2(ptr: COpaquePointer) : IXMLDOMDocument(ptr) {
    fun get_namespaces(namespaceCollection: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument2_76(ptr, namespaceCollection))
    fun get_namespaces(namespaceCollection: CValuesRef<*>?): Int = memScoped { get_namespaces(namespaceCollection?.getPointer(this)) }
    fun get_schemas(otherCollection: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument2_77(ptr, otherCollection))
    fun get_schemas(otherCollection: CValuesRef<*>?): Int = memScoped { get_schemas(otherCollection?.getPointer(this)) }
    fun putref_schemas(otherCollection: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMDocument2_78(ptr, otherCollection))
    fun validate(errorObj: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument2_79(ptr, errorObj))
    fun validate(errorObj: CValuesRef<*>?): Int = memScoped { validate(errorObj?.getPointer(this)) }
    fun setProperty(name: CPointer<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMDocument2_80(ptr, name, value0))
    fun setProperty(name: CValuesRef<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { setProperty(name?.getPointer(this), value0) }
    fun getProperty(name: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument2_81(ptr, name, value0))
    fun getProperty(name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { getProperty(name?.getPointer(this), value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf95u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMDocument2Impl : IXMLDOMDocumentImpl {
    fun get_namespaces(namespaceCollection: COpaquePointer?): Int
    fun get_schemas(otherCollection: COpaquePointer?): Int
    fun validate(errorObj: COpaquePointer?): Int
    fun getProperty(name: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf95u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf95u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf81u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_doctype(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_implementation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_documentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).putref_documentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).createElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).createDocumentFragment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).createTextNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).createComment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).createCDATASection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).createProcessingInstruction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).createAttribute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).createEntityReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).getElementsByTagName(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).nodeFromID(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_readyState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_parseError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_async(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocument2Impl).put_async(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).loadXML(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_validateOnParse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocument2Impl).put_validateOnParse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_resolveExternals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocument2Impl).put_resolveExternals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_preserveWhiteSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocument2Impl).put_preserveWhiteSpace(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_namespaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).get_schemas(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).validate(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument2Impl).getProperty(a0, a1) } },
            ))
        }
    }
}

private fun abiIXMLDOMDocument3_82(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 82).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMDocument3_83(self: COpaquePointer?, a0: CPointer<*>?, a1: Short, a2: CPointer<*>?): Int = method(self, 83).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IXMLDOMDocument3(ptr: COpaquePointer) : IXMLDOMDocument2(ptr) {
    fun validateNode(node: CPointer<*>?, errorObj: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument3_82(ptr, node, errorObj))
    fun validateNode(node: CValuesRef<*>?, errorObj: CValuesRef<*>?): Int = memScoped { validateNode(node?.getPointer(this), errorObj?.getPointer(this)) }
    fun importNode(node: CPointer<*>?, deep: Short, clone: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocument3_83(ptr, node, deep, clone))
    fun importNode(node: CValuesRef<*>?, deep: Short, clone: CValuesRef<*>?): Int = memScoped { importNode(node?.getPointer(this), deep, clone?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf96u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMDocument3Impl : IXMLDOMDocument2Impl {
    fun validateNode(node: COpaquePointer?, errorObj: COpaquePointer?): Int
    fun importNode(node: COpaquePointer?, deep: Short, clone: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf96u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf96u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf95u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf81u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_doctype(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_implementation(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_documentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).putref_documentElement(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).createElement(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).createDocumentFragment(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).createTextNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).createComment(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).createCDATASection(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).createProcessingInstruction(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).createAttribute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).createEntityReference(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).getElementsByTagName(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).nodeFromID(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_readyState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_parseError(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_async(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocument3Impl).put_async(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).loadXML(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_validateOnParse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocument3Impl).put_validateOnParse(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_resolveExternals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocument3Impl).put_resolveExternals(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_preserveWhiteSpace(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMDocument3Impl).put_preserveWhiteSpace(a0) } },
                null,
                null,
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_namespaces(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).get_schemas(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).validate(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).getProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).validateNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Short, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocument3Impl).importNode(a0, a1, a2) } },
            ))
        }
    }
}

open class IXMLDOMDocumentFragment(ptr: COpaquePointer) : IXMLDOMNode(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa413u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)
    }
}

interface IXMLDOMDocumentFragmentImpl : IXMLDOMNodeImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa413u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3efaa413u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentFragmentImpl).get_baseName(a0) } },
                null,
            ))
        }
    }
}

private fun abiIXMLDOMDocumentType_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocumentType_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMDocumentType_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDOMDocumentType(ptr: COpaquePointer) : IXMLDOMNode(ptr) {
    fun get_name(rootName: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocumentType_43(ptr, rootName))
    fun get_name(rootName: CValuesRef<*>?): Int = memScoped { get_name(rootName?.getPointer(this)) }
    fun get_entities(entityMap: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocumentType_44(ptr, entityMap))
    fun get_entities(entityMap: CValuesRef<*>?): Int = memScoped { get_entities(entityMap?.getPointer(this)) }
    fun get_notations(notationMap: CPointer<*>?): Int = checkHresult(abiIXMLDOMDocumentType_45(ptr, notationMap))
    fun get_notations(notationMap: CValuesRef<*>?): Int = memScoped { get_notations(notationMap?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8bu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMDocumentTypeImpl : IXMLDOMNodeImpl {
    fun get_name(rootName: COpaquePointer?): Int
    fun get_entities(entityMap: COpaquePointer?): Int
    fun get_notations(notationMap: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8bu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf8bu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_name(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_entities(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMDocumentTypeImpl).get_notations(a0) } },
            ))
        }
    }
}

private fun abiIXMLDOMElement_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMElement_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMElement_45(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 45).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLDOMElement_46(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMElement_47(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMElement_48(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMElement_49(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMElement_50(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 50).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMElement_51(self: COpaquePointer?): Int = method(self, 51).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

open class IXMLDOMElement(ptr: COpaquePointer) : IXMLDOMNode(ptr) {
    fun get_tagName(tagName: CPointer<*>?): Int = checkHresult(abiIXMLDOMElement_43(ptr, tagName))
    fun get_tagName(tagName: CValuesRef<*>?): Int = memScoped { get_tagName(tagName?.getPointer(this)) }
    fun getAttribute(name: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIXMLDOMElement_44(ptr, name, value0))
    fun getAttribute(name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { getAttribute(name?.getPointer(this), value0?.getPointer(this)) }
    fun setAttribute(name: CPointer<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMElement_45(ptr, name, value0))
    fun setAttribute(name: CValuesRef<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { setAttribute(name?.getPointer(this), value0) }
    fun removeAttribute(name: CPointer<*>?): Int = checkHresult(abiIXMLDOMElement_46(ptr, name))
    fun removeAttribute(name: CValuesRef<*>?): Int = memScoped { removeAttribute(name?.getPointer(this)) }
    fun getAttributeNode(name: CPointer<*>?, attributeNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMElement_47(ptr, name, attributeNode))
    fun getAttributeNode(name: CValuesRef<*>?, attributeNode: CValuesRef<*>?): Int = memScoped { getAttributeNode(name?.getPointer(this), attributeNode?.getPointer(this)) }
    fun setAttributeNode(DOMAttribute: CPointer<*>?, attributeNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMElement_48(ptr, DOMAttribute, attributeNode))
    fun setAttributeNode(DOMAttribute: CValuesRef<*>?, attributeNode: CValuesRef<*>?): Int = memScoped { setAttributeNode(DOMAttribute?.getPointer(this), attributeNode?.getPointer(this)) }
    fun removeAttributeNode(DOMAttribute: CPointer<*>?, attributeNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMElement_49(ptr, DOMAttribute, attributeNode))
    fun removeAttributeNode(DOMAttribute: CValuesRef<*>?, attributeNode: CValuesRef<*>?): Int = memScoped { removeAttributeNode(DOMAttribute?.getPointer(this), attributeNode?.getPointer(this)) }
    fun getElementsByTagName(tagName: CPointer<*>?, resultList: CPointer<*>?): Int = checkHresult(abiIXMLDOMElement_50(ptr, tagName, resultList))
    fun getElementsByTagName(tagName: CValuesRef<*>?, resultList: CValuesRef<*>?): Int = memScoped { getElementsByTagName(tagName?.getPointer(this), resultList?.getPointer(this)) }
    fun normalize(): Int = checkHresult(abiIXMLDOMElement_51(ptr))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf86u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMElementImpl : IXMLDOMNodeImpl {
    fun get_tagName(tagName: COpaquePointer?): Int
    fun getAttribute(name: COpaquePointer?, value0: COpaquePointer?): Int
    fun removeAttribute(name: COpaquePointer?): Int
    fun getAttributeNode(name: COpaquePointer?, attributeNode: COpaquePointer?): Int
    fun setAttributeNode(DOMAttribute: COpaquePointer?, attributeNode: COpaquePointer?): Int
    fun removeAttributeNode(DOMAttribute: COpaquePointer?, attributeNode: COpaquePointer?): Int
    fun getElementsByTagName(tagName: COpaquePointer?, resultList: COpaquePointer?): Int
    fun normalize(): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf86u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf86u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).get_tagName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).getAttribute(a0, a1) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).removeAttribute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).getAttributeNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).setAttributeNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).removeAttributeNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).getElementsByTagName(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLDOMElementImpl).normalize() } },
            ))
        }
    }
}

private fun abiIXMLDOMEntity_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMEntity_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMEntity_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDOMEntity(ptr: COpaquePointer) : IXMLDOMNode(ptr) {
    fun get_publicId(publicID: CPointer<*>?): Int = checkHresult(abiIXMLDOMEntity_43(ptr, publicID))
    fun get_publicId(publicID: CValuesRef<*>?): Int = memScoped { get_publicId(publicID?.getPointer(this)) }
    fun get_systemId(systemID: CPointer<*>?): Int = checkHresult(abiIXMLDOMEntity_44(ptr, systemID))
    fun get_systemId(systemID: CValuesRef<*>?): Int = memScoped { get_systemId(systemID?.getPointer(this)) }
    fun get_notationName(name: CPointer<*>?): Int = checkHresult(abiIXMLDOMEntity_45(ptr, name))
    fun get_notationName(name: CValuesRef<*>?): Int = memScoped { get_notationName(name?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8du, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMEntityImpl : IXMLDOMNodeImpl {
    fun get_publicId(publicID: COpaquePointer?): Int
    fun get_systemId(systemID: COpaquePointer?): Int
    fun get_notationName(name: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8du, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf8du, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_publicId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_systemId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityImpl).get_notationName(a0) } },
            ))
        }
    }
}

open class IXMLDOMEntityReference(ptr: COpaquePointer) : IXMLDOMNode(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8eu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMEntityReferenceImpl : IXMLDOMNodeImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8eu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf8eu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMEntityReferenceImpl).get_baseName(a0) } },
                null,
            ))
        }
    }
}

private fun abiIXMLDOMImplementation_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

open class IXMLDOMImplementation(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun hasFeature(feature: CPointer<*>?, version: CPointer<*>?, hasFeature: CPointer<*>?): Int = checkHresult(abiIXMLDOMImplementation_7(ptr, feature, version, hasFeature))
    fun hasFeature(feature: CValuesRef<*>?, version: CValuesRef<*>?, hasFeature: CValuesRef<*>?): Int = memScoped { hasFeature(feature?.getPointer(this), version?.getPointer(this), hasFeature?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8fu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMImplementationImpl : windows.win32.system.com.IDispatchImpl {
    fun hasFeature(feature: COpaquePointer?, version: COpaquePointer?, hasFeature: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8fu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf8fu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMImplementationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMImplementationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMImplementationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMImplementationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMImplementationImpl).hasFeature(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIXMLDOMNamedNodeMap_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMNamedNodeMap_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMNamedNodeMap_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMNamedNodeMap_10(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXMLDOMNamedNodeMap_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNamedNodeMap_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXMLDOMNamedNodeMap_13(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXMLDOMNamedNodeMap_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNamedNodeMap_15(self: COpaquePointer?): Int = method(self, 15).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXMLDOMNamedNodeMap_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDOMNamedNodeMap(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun getNamedItem(name: CPointer<*>?, namedItem: CPointer<*>?): Int = checkHresult(abiIXMLDOMNamedNodeMap_7(ptr, name, namedItem))
    fun getNamedItem(name: CValuesRef<*>?, namedItem: CValuesRef<*>?): Int = memScoped { getNamedItem(name?.getPointer(this), namedItem?.getPointer(this)) }
    fun setNamedItem(newItem: CPointer<*>?, nameItem: CPointer<*>?): Int = checkHresult(abiIXMLDOMNamedNodeMap_8(ptr, newItem, nameItem))
    fun setNamedItem(newItem: CValuesRef<*>?, nameItem: CValuesRef<*>?): Int = memScoped { setNamedItem(newItem?.getPointer(this), nameItem?.getPointer(this)) }
    fun removeNamedItem(name: CPointer<*>?, namedItem: CPointer<*>?): Int = checkHresult(abiIXMLDOMNamedNodeMap_9(ptr, name, namedItem))
    fun removeNamedItem(name: CValuesRef<*>?, namedItem: CValuesRef<*>?): Int = memScoped { removeNamedItem(name?.getPointer(this), namedItem?.getPointer(this)) }
    fun get_item(index: Int, listItem: CPointer<*>?): Int = checkHresult(abiIXMLDOMNamedNodeMap_10(ptr, index, listItem))
    fun get_item(index: Int, listItem: CValuesRef<*>?): Int = memScoped { get_item(index, listItem?.getPointer(this)) }
    fun get_length(listLength: CPointer<*>?): Int = checkHresult(abiIXMLDOMNamedNodeMap_11(ptr, listLength))
    fun get_length(listLength: CValuesRef<*>?): Int = memScoped { get_length(listLength?.getPointer(this)) }
    fun getQualifiedItem(baseName: CPointer<*>?, namespaceURI: CPointer<*>?, qualifiedItem: CPointer<*>?): Int = checkHresult(abiIXMLDOMNamedNodeMap_12(ptr, baseName, namespaceURI, qualifiedItem))
    fun getQualifiedItem(baseName: CValuesRef<*>?, namespaceURI: CValuesRef<*>?, qualifiedItem: CValuesRef<*>?): Int = memScoped { getQualifiedItem(baseName?.getPointer(this), namespaceURI?.getPointer(this), qualifiedItem?.getPointer(this)) }
    fun removeQualifiedItem(baseName: CPointer<*>?, namespaceURI: CPointer<*>?, qualifiedItem: CPointer<*>?): Int = checkHresult(abiIXMLDOMNamedNodeMap_13(ptr, baseName, namespaceURI, qualifiedItem))
    fun removeQualifiedItem(baseName: CValuesRef<*>?, namespaceURI: CValuesRef<*>?, qualifiedItem: CValuesRef<*>?): Int = memScoped { removeQualifiedItem(baseName?.getPointer(this), namespaceURI?.getPointer(this), qualifiedItem?.getPointer(this)) }
    fun nextNode(nextItem: CPointer<*>?): Int = checkHresult(abiIXMLDOMNamedNodeMap_14(ptr, nextItem))
    fun nextNode(nextItem: CValuesRef<*>?): Int = memScoped { nextNode(nextItem?.getPointer(this)) }
    fun reset(): Int = checkHresult(abiIXMLDOMNamedNodeMap_15(ptr))
    fun get__newEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIXMLDOMNamedNodeMap_16(ptr, ppUnk))
    fun get__newEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__newEnum(ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf83u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMNamedNodeMapImpl : windows.win32.system.com.IDispatchImpl {
    fun getNamedItem(name: COpaquePointer?, namedItem: COpaquePointer?): Int
    fun setNamedItem(newItem: COpaquePointer?, nameItem: COpaquePointer?): Int
    fun removeNamedItem(name: COpaquePointer?, namedItem: COpaquePointer?): Int
    fun get_item(index: Int, listItem: COpaquePointer?): Int
    fun get_length(listLength: COpaquePointer?): Int
    fun getQualifiedItem(baseName: COpaquePointer?, namespaceURI: COpaquePointer?, qualifiedItem: COpaquePointer?): Int
    fun removeQualifiedItem(baseName: COpaquePointer?, namespaceURI: COpaquePointer?, qualifiedItem: COpaquePointer?): Int
    fun nextNode(nextItem: COpaquePointer?): Int
    fun reset(): Int
    fun get__newEnum(ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf83u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf83u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).getNamedItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).setNamedItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).removeNamedItem(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).get_item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).getQualifiedItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).removeQualifiedItem(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).nextNode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNamedNodeMapImpl).get__newEnum(a0) } },
            ))
        }
    }
}

private fun abiIXMLDOMNode_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_9(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLDOMNode_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIXMLDOMNode_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXMLDOMNode_20(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMNode_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMNode_22(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 22).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_23(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 23).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_24(self: COpaquePointer?, a0: Short, a1: CPointer<*>?): Int = method(self, 24).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1))

private fun abiIXMLDOMNode_25(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 25).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_26(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 26).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_27(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 27).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_28(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 28).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_29(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 29).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_30(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 30).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_31(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 31).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLDOMNode_32(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 32).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_33(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 33).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_34(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 34).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_35(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 35).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMNode_36(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 36).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMNode_37(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 37).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMNode_38(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 38).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_39(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 39).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_40(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 40).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_41(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 41).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNode_42(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 42).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IXMLDOMNode(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_nodeName(name: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_7(ptr, name))
    fun get_nodeName(name: CValuesRef<*>?): Int = memScoped { get_nodeName(name?.getPointer(this)) }
    fun get_nodeValue(value0: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_8(ptr, value0))
    fun get_nodeValue(value0: CValuesRef<*>?): Int = memScoped { get_nodeValue(value0?.getPointer(this)) }
    fun put_nodeValue(value0: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMNode_9(ptr, value0))
    fun get_nodeType(type: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_10(ptr, type))
    fun get_nodeType(type: CValuesRef<*>?): Int = memScoped { get_nodeType(type?.getPointer(this)) }
    fun get_parentNode(parent: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_11(ptr, parent))
    fun get_parentNode(parent: CValuesRef<*>?): Int = memScoped { get_parentNode(parent?.getPointer(this)) }
    fun get_childNodes(childList: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_12(ptr, childList))
    fun get_childNodes(childList: CValuesRef<*>?): Int = memScoped { get_childNodes(childList?.getPointer(this)) }
    fun get_firstChild(firstChild: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_13(ptr, firstChild))
    fun get_firstChild(firstChild: CValuesRef<*>?): Int = memScoped { get_firstChild(firstChild?.getPointer(this)) }
    fun get_lastChild(lastChild: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_14(ptr, lastChild))
    fun get_lastChild(lastChild: CValuesRef<*>?): Int = memScoped { get_lastChild(lastChild?.getPointer(this)) }
    fun get_previousSibling(previousSibling: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_15(ptr, previousSibling))
    fun get_previousSibling(previousSibling: CValuesRef<*>?): Int = memScoped { get_previousSibling(previousSibling?.getPointer(this)) }
    fun get_nextSibling(nextSibling: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_16(ptr, nextSibling))
    fun get_nextSibling(nextSibling: CValuesRef<*>?): Int = memScoped { get_nextSibling(nextSibling?.getPointer(this)) }
    fun get_attributes(attributeMap: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_17(ptr, attributeMap))
    fun get_attributes(attributeMap: CValuesRef<*>?): Int = memScoped { get_attributes(attributeMap?.getPointer(this)) }
    fun insertBefore(newChild: CPointer<*>?, refChild: CValue<windows.win32.system.variant.VARIANT>, outNewChild: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_18(ptr, newChild, refChild, outNewChild))
    fun insertBefore(newChild: CValuesRef<*>?, refChild: CValue<windows.win32.system.variant.VARIANT>, outNewChild: CValuesRef<*>?): Int = memScoped { insertBefore(newChild?.getPointer(this), refChild, outNewChild?.getPointer(this)) }
    fun replaceChild(newChild: CPointer<*>?, oldChild: CPointer<*>?, outOldChild: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_19(ptr, newChild, oldChild, outOldChild))
    fun replaceChild(newChild: CValuesRef<*>?, oldChild: CValuesRef<*>?, outOldChild: CValuesRef<*>?): Int = memScoped { replaceChild(newChild?.getPointer(this), oldChild?.getPointer(this), outOldChild?.getPointer(this)) }
    fun removeChild(childNode: CPointer<*>?, oldChild: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_20(ptr, childNode, oldChild))
    fun removeChild(childNode: CValuesRef<*>?, oldChild: CValuesRef<*>?): Int = memScoped { removeChild(childNode?.getPointer(this), oldChild?.getPointer(this)) }
    fun appendChild(newChild: CPointer<*>?, outNewChild: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_21(ptr, newChild, outNewChild))
    fun appendChild(newChild: CValuesRef<*>?, outNewChild: CValuesRef<*>?): Int = memScoped { appendChild(newChild?.getPointer(this), outNewChild?.getPointer(this)) }
    fun hasChildNodes(hasChild: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_22(ptr, hasChild))
    fun hasChildNodes(hasChild: CValuesRef<*>?): Int = memScoped { hasChildNodes(hasChild?.getPointer(this)) }
    fun get_ownerDocument(XMLDOMDocument: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_23(ptr, XMLDOMDocument))
    fun get_ownerDocument(XMLDOMDocument: CValuesRef<*>?): Int = memScoped { get_ownerDocument(XMLDOMDocument?.getPointer(this)) }
    fun cloneNode(deep: Short, cloneRoot: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_24(ptr, deep, cloneRoot))
    fun cloneNode(deep: Short, cloneRoot: CValuesRef<*>?): Int = memScoped { cloneNode(deep, cloneRoot?.getPointer(this)) }
    fun get_nodeTypeString(nodeType: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_25(ptr, nodeType))
    fun get_nodeTypeString(nodeType: CValuesRef<*>?): Int = memScoped { get_nodeTypeString(nodeType?.getPointer(this)) }
    fun get_text(text: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_26(ptr, text))
    fun get_text(text: CValuesRef<*>?): Int = memScoped { get_text(text?.getPointer(this)) }
    fun put_text(text: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_27(ptr, text))
    fun put_text(text: CValuesRef<*>?): Int = memScoped { put_text(text?.getPointer(this)) }
    fun get_specified(isSpecified: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_28(ptr, isSpecified))
    fun get_specified(isSpecified: CValuesRef<*>?): Int = memScoped { get_specified(isSpecified?.getPointer(this)) }
    fun get_definition(definitionNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_29(ptr, definitionNode))
    fun get_definition(definitionNode: CValuesRef<*>?): Int = memScoped { get_definition(definitionNode?.getPointer(this)) }
    fun get_nodeTypedValue(typedValue: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_30(ptr, typedValue))
    fun get_nodeTypedValue(typedValue: CValuesRef<*>?): Int = memScoped { get_nodeTypedValue(typedValue?.getPointer(this)) }
    fun put_nodeTypedValue(typedValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMNode_31(ptr, typedValue))
    fun get_dataType(dataTypeName: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_32(ptr, dataTypeName))
    fun get_dataType(dataTypeName: CValuesRef<*>?): Int = memScoped { get_dataType(dataTypeName?.getPointer(this)) }
    fun put_dataType(dataTypeName: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_33(ptr, dataTypeName))
    fun put_dataType(dataTypeName: CValuesRef<*>?): Int = memScoped { put_dataType(dataTypeName?.getPointer(this)) }
    fun get_xml(xmlString: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_34(ptr, xmlString))
    fun get_xml(xmlString: CValuesRef<*>?): Int = memScoped { get_xml(xmlString?.getPointer(this)) }
    fun transformNode(stylesheet: CPointer<*>?, xmlString: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_35(ptr, stylesheet, xmlString))
    fun transformNode(stylesheet: CValuesRef<*>?, xmlString: CValuesRef<*>?): Int = memScoped { transformNode(stylesheet?.getPointer(this), xmlString?.getPointer(this)) }
    fun selectNodes(queryString: CPointer<*>?, resultList: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_36(ptr, queryString, resultList))
    fun selectNodes(queryString: CValuesRef<*>?, resultList: CValuesRef<*>?): Int = memScoped { selectNodes(queryString?.getPointer(this), resultList?.getPointer(this)) }
    fun selectSingleNode(queryString: CPointer<*>?, resultNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_37(ptr, queryString, resultNode))
    fun selectSingleNode(queryString: CValuesRef<*>?, resultNode: CValuesRef<*>?): Int = memScoped { selectSingleNode(queryString?.getPointer(this), resultNode?.getPointer(this)) }
    fun get_parsed(isParsed: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_38(ptr, isParsed))
    fun get_parsed(isParsed: CValuesRef<*>?): Int = memScoped { get_parsed(isParsed?.getPointer(this)) }
    fun get_namespaceURI(namespaceURI: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_39(ptr, namespaceURI))
    fun get_namespaceURI(namespaceURI: CValuesRef<*>?): Int = memScoped { get_namespaceURI(namespaceURI?.getPointer(this)) }
    fun get_prefix(prefixString: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_40(ptr, prefixString))
    fun get_prefix(prefixString: CValuesRef<*>?): Int = memScoped { get_prefix(prefixString?.getPointer(this)) }
    fun get_baseName(nameString: CPointer<*>?): Int = checkHresult(abiIXMLDOMNode_41(ptr, nameString))
    fun get_baseName(nameString: CValuesRef<*>?): Int = memScoped { get_baseName(nameString?.getPointer(this)) }
    fun transformNodeToObject(stylesheet: CPointer<*>?, outputObject: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMNode_42(ptr, stylesheet, outputObject))
    fun transformNodeToObject(stylesheet: CValuesRef<*>?, outputObject: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { transformNodeToObject(stylesheet?.getPointer(this), outputObject) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMNodeImpl : windows.win32.system.com.IDispatchImpl {
    fun get_nodeName(name: COpaquePointer?): Int
    fun get_nodeValue(value0: COpaquePointer?): Int
    fun get_nodeType(type: COpaquePointer?): Int
    fun get_parentNode(parent: COpaquePointer?): Int
    fun get_childNodes(childList: COpaquePointer?): Int
    fun get_firstChild(firstChild: COpaquePointer?): Int
    fun get_lastChild(lastChild: COpaquePointer?): Int
    fun get_previousSibling(previousSibling: COpaquePointer?): Int
    fun get_nextSibling(nextSibling: COpaquePointer?): Int
    fun get_attributes(attributeMap: COpaquePointer?): Int
    fun replaceChild(newChild: COpaquePointer?, oldChild: COpaquePointer?, outOldChild: COpaquePointer?): Int
    fun removeChild(childNode: COpaquePointer?, oldChild: COpaquePointer?): Int
    fun appendChild(newChild: COpaquePointer?, outNewChild: COpaquePointer?): Int
    fun hasChildNodes(hasChild: COpaquePointer?): Int
    fun get_ownerDocument(XMLDOMDocument: COpaquePointer?): Int
    fun cloneNode(deep: Short, cloneRoot: COpaquePointer?): Int
    fun get_nodeTypeString(nodeType: COpaquePointer?): Int
    fun get_text(text: COpaquePointer?): Int
    fun put_text(text: COpaquePointer?): Int
    fun get_specified(isSpecified: COpaquePointer?): Int
    fun get_definition(definitionNode: COpaquePointer?): Int
    fun get_nodeTypedValue(typedValue: COpaquePointer?): Int
    fun get_dataType(dataTypeName: COpaquePointer?): Int
    fun put_dataType(dataTypeName: COpaquePointer?): Int
    fun get_xml(xmlString: COpaquePointer?): Int
    fun transformNode(stylesheet: COpaquePointer?, xmlString: COpaquePointer?): Int
    fun selectNodes(queryString: COpaquePointer?, resultList: COpaquePointer?): Int
    fun selectSingleNode(queryString: COpaquePointer?, resultNode: COpaquePointer?): Int
    fun get_parsed(isParsed: COpaquePointer?): Int
    fun get_namespaceURI(namespaceURI: COpaquePointer?): Int
    fun get_prefix(prefixString: COpaquePointer?): Int
    fun get_baseName(nameString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeImpl).get_baseName(a0) } },
                null,
            ))
        }
    }
}

private fun abiIXMLDOMNodeList_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXMLDOMNodeList_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNodeList_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNodeList_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXMLDOMNodeList_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDOMNodeList(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_item(index: Int, listItem: CPointer<*>?): Int = checkHresult(abiIXMLDOMNodeList_7(ptr, index, listItem))
    fun get_item(index: Int, listItem: CValuesRef<*>?): Int = memScoped { get_item(index, listItem?.getPointer(this)) }
    fun get_length(listLength: CPointer<*>?): Int = checkHresult(abiIXMLDOMNodeList_8(ptr, listLength))
    fun get_length(listLength: CValuesRef<*>?): Int = memScoped { get_length(listLength?.getPointer(this)) }
    fun nextNode(nextItem: CPointer<*>?): Int = checkHresult(abiIXMLDOMNodeList_9(ptr, nextItem))
    fun nextNode(nextItem: CValuesRef<*>?): Int = memScoped { nextNode(nextItem?.getPointer(this)) }
    fun reset(): Int = checkHresult(abiIXMLDOMNodeList_10(ptr))
    fun get__newEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIXMLDOMNodeList_11(ptr, ppUnk))
    fun get__newEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__newEnum(ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf82u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMNodeListImpl : windows.win32.system.com.IDispatchImpl {
    fun get_item(index: Int, listItem: COpaquePointer?): Int
    fun get_length(listLength: COpaquePointer?): Int
    fun nextNode(nextItem: COpaquePointer?): Int
    fun reset(): Int
    fun get__newEnum(ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf82u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf82u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeListImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeListImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeListImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeListImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeListImpl).get_item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeListImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeListImpl).nextNode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeListImpl).reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNodeListImpl).get__newEnum(a0) } },
            ))
        }
    }
}

private fun abiIXMLDOMNotation_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMNotation_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDOMNotation(ptr: COpaquePointer) : IXMLDOMNode(ptr) {
    fun get_publicId(publicID: CPointer<*>?): Int = checkHresult(abiIXMLDOMNotation_43(ptr, publicID))
    fun get_publicId(publicID: CValuesRef<*>?): Int = memScoped { get_publicId(publicID?.getPointer(this)) }
    fun get_systemId(systemID: CPointer<*>?): Int = checkHresult(abiIXMLDOMNotation_44(ptr, systemID))
    fun get_systemId(systemID: CValuesRef<*>?): Int = memScoped { get_systemId(systemID?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8cu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMNotationImpl : IXMLDOMNodeImpl {
    fun get_publicId(publicID: COpaquePointer?): Int
    fun get_systemId(systemID: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf8cu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf8cu, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_publicId(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMNotationImpl).get_systemId(a0) } },
            ))
        }
    }
}

private fun abiIXMLDOMParseError_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMParseError_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMParseError_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMParseError_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMParseError_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMParseError_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMParseError_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDOMParseError(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_errorCode(errorCode: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError_7(ptr, errorCode))
    fun get_errorCode(errorCode: CValuesRef<*>?): Int = memScoped { get_errorCode(errorCode?.getPointer(this)) }
    fun get_url(urlString: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError_8(ptr, urlString))
    fun get_url(urlString: CValuesRef<*>?): Int = memScoped { get_url(urlString?.getPointer(this)) }
    fun get_reason(reasonString: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError_9(ptr, reasonString))
    fun get_reason(reasonString: CValuesRef<*>?): Int = memScoped { get_reason(reasonString?.getPointer(this)) }
    fun get_srcText(sourceString: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError_10(ptr, sourceString))
    fun get_srcText(sourceString: CValuesRef<*>?): Int = memScoped { get_srcText(sourceString?.getPointer(this)) }
    fun get_line(lineNumber: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError_11(ptr, lineNumber))
    fun get_line(lineNumber: CValuesRef<*>?): Int = memScoped { get_line(lineNumber?.getPointer(this)) }
    fun get_linepos(linePosition: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError_12(ptr, linePosition))
    fun get_linepos(linePosition: CValuesRef<*>?): Int = memScoped { get_linepos(linePosition?.getPointer(this)) }
    fun get_filepos(filePosition: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError_13(ptr, filePosition))
    fun get_filepos(filePosition: CValuesRef<*>?): Int = memScoped { get_filepos(filePosition?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa426u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)
    }
}

interface IXMLDOMParseErrorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_errorCode(errorCode: COpaquePointer?): Int
    fun get_url(urlString: COpaquePointer?): Int
    fun get_reason(reasonString: COpaquePointer?): Int
    fun get_srcText(sourceString: COpaquePointer?): Int
    fun get_line(lineNumber: COpaquePointer?): Int
    fun get_linepos(linePosition: COpaquePointer?): Int
    fun get_filepos(filePosition: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa426u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3efaa426u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).get_errorCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).get_url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).get_reason(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).get_srcText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).get_line(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).get_linepos(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorImpl).get_filepos(a0) } },
            ))
        }
    }
}

private fun abiIXMLDOMParseError2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMParseError2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMParseError2_16(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXMLDOMParseError2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDOMParseError2(ptr: COpaquePointer) : IXMLDOMParseError(ptr) {
    fun get_errorXPath(xpathexpr: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError2_14(ptr, xpathexpr))
    fun get_errorXPath(xpathexpr: CValuesRef<*>?): Int = memScoped { get_errorXPath(xpathexpr?.getPointer(this)) }
    fun get_allErrors(allErrors: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError2_15(ptr, allErrors))
    fun get_allErrors(allErrors: CValuesRef<*>?): Int = memScoped { get_allErrors(allErrors?.getPointer(this)) }
    fun errorParameters(index: Int, param1: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError2_16(ptr, index, param1))
    fun errorParameters(index: Int, param1: CValuesRef<*>?): Int = memScoped { errorParameters(index, param1?.getPointer(this)) }
    fun get_errorParametersCount(count: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseError2_17(ptr, count))
    fun get_errorParametersCount(count: CValuesRef<*>?): Int = memScoped { get_errorParametersCount(count?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa428u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)
    }
}

interface IXMLDOMParseError2Impl : IXMLDOMParseErrorImpl {
    fun get_errorXPath(xpathexpr: COpaquePointer?): Int
    fun get_allErrors(allErrors: COpaquePointer?): Int
    fun errorParameters(index: Int, param1: COpaquePointer?): Int
    fun get_errorParametersCount(count: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa428u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3efaa428u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL), guidOf(0x3efaa426u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).get_errorCode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).get_url(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).get_reason(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).get_srcText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).get_line(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).get_linepos(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).get_filepos(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).get_errorXPath(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).get_allErrors(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).errorParameters(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseError2Impl).get_errorParametersCount(a0) } },
            ))
        }
    }
}

private fun abiIXMLDOMParseErrorCollection_7(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXMLDOMParseErrorCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMParseErrorCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMParseErrorCollection_10(self: COpaquePointer?): Int = method(self, 10).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXMLDOMParseErrorCollection_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDOMParseErrorCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_item(index: Int, error: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseErrorCollection_7(ptr, index, error))
    fun get_item(index: Int, error: CValuesRef<*>?): Int = memScoped { get_item(index, error?.getPointer(this)) }
    fun get_length(length: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseErrorCollection_8(ptr, length))
    fun get_length(length: CValuesRef<*>?): Int = memScoped { get_length(length?.getPointer(this)) }
    fun get_next(error: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseErrorCollection_9(ptr, error))
    fun get_next(error: CValuesRef<*>?): Int = memScoped { get_next(error?.getPointer(this)) }
    fun reset(): Int = checkHresult(abiIXMLDOMParseErrorCollection_10(ptr))
    fun get__newEnum(ppunk: CPointer<*>?): Int = checkHresult(abiIXMLDOMParseErrorCollection_11(ptr, ppunk))
    fun get__newEnum(ppunk: CValuesRef<*>?): Int = memScoped { get__newEnum(ppunk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa429u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)
    }
}

interface IXMLDOMParseErrorCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get_item(index: Int, error: COpaquePointer?): Int
    fun get_length(length: COpaquePointer?): Int
    fun get_next(error: COpaquePointer?): Int
    fun reset(): Int
    fun get__newEnum(ppunk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa429u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3efaa429u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorCollectionImpl).get_item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorCollectionImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorCollectionImpl).get_next(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorCollectionImpl).reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMParseErrorCollectionImpl).get__newEnum(a0) } },
            ))
        }
    }
}

private fun abiIXMLDOMProcessingInstruction_43(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMProcessingInstruction_44(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMProcessingInstruction_45(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDOMProcessingInstruction(ptr: COpaquePointer) : IXMLDOMNode(ptr) {
    fun get_target(name: CPointer<*>?): Int = checkHresult(abiIXMLDOMProcessingInstruction_43(ptr, name))
    fun get_target(name: CValuesRef<*>?): Int = memScoped { get_target(name?.getPointer(this)) }
    fun get_data(value0: CPointer<*>?): Int = checkHresult(abiIXMLDOMProcessingInstruction_44(ptr, value0))
    fun get_data(value0: CValuesRef<*>?): Int = memScoped { get_data(value0?.getPointer(this)) }
    fun put_data(value0: CPointer<*>?): Int = checkHresult(abiIXMLDOMProcessingInstruction_45(ptr, value0))
    fun put_data(value0: CValuesRef<*>?): Int = memScoped { put_data(value0?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf89u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMProcessingInstructionImpl : IXMLDOMNodeImpl {
    fun get_target(name: COpaquePointer?): Int
    fun get_data(value0: COpaquePointer?): Int
    fun put_data(value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf89u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf89u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_target(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).get_data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMProcessingInstructionImpl).put_data(a0) } },
            ))
        }
    }
}

private fun abiIXMLDOMSchemaCollection_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLDOMSchemaCollection_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMSchemaCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSchemaCollection_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSchemaCollection_11(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

private fun abiIXMLDOMSchemaCollection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSchemaCollection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDOMSchemaCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun add(namespaceURI: CPointer<*>?, `var`: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMSchemaCollection_7(ptr, namespaceURI, `var`))
    fun add(namespaceURI: CValuesRef<*>?, `var`: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { add(namespaceURI?.getPointer(this), `var`) }
    fun get(namespaceURI: CPointer<*>?, schemaNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMSchemaCollection_8(ptr, namespaceURI, schemaNode))
    fun get(namespaceURI: CValuesRef<*>?, schemaNode: CValuesRef<*>?): Int = memScoped { get(namespaceURI?.getPointer(this), schemaNode?.getPointer(this)) }
    fun remove(namespaceURI: CPointer<*>?): Int = checkHresult(abiIXMLDOMSchemaCollection_9(ptr, namespaceURI))
    fun remove(namespaceURI: CValuesRef<*>?): Int = memScoped { remove(namespaceURI?.getPointer(this)) }
    fun get_length(length: CPointer<*>?): Int = checkHresult(abiIXMLDOMSchemaCollection_10(ptr, length))
    fun get_length(length: CValuesRef<*>?): Int = memScoped { get_length(length?.getPointer(this)) }
    fun get_namespaceURI(index: Int, length: CPointer<*>?): Int = checkHresult(abiIXMLDOMSchemaCollection_11(ptr, index, length))
    fun get_namespaceURI(index: Int, length: CValuesRef<*>?): Int = memScoped { get_namespaceURI(index, length?.getPointer(this)) }
    fun addCollection(otherCollection: CPointer<*>?): Int = checkHresult(abiIXMLDOMSchemaCollection_12(ptr, otherCollection))
    fun addCollection(otherCollection: CValuesRef<*>?): Int = memScoped { addCollection(otherCollection?.getPointer(this)) }
    fun get__newEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIXMLDOMSchemaCollection_13(ptr, ppUnk))
    fun get__newEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__newEnum(ppUnk?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x373984c8u, 0xb845u, 0x449bu, 0x91e745ac83036adeuL)
    }
}

interface IXMLDOMSchemaCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun get(namespaceURI: COpaquePointer?, schemaNode: COpaquePointer?): Int
    fun remove(namespaceURI: COpaquePointer?): Int
    fun get_length(length: COpaquePointer?): Int
    fun get_namespaceURI(index: Int, length: COpaquePointer?): Int
    fun addCollection(otherCollection: COpaquePointer?): Int
    fun get__newEnum(ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x373984c8u, 0xb845u, 0x449bu, 0x91e745ac83036adeuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x373984c8u, 0xb845u, 0x449bu, 0x91e745ac83036adeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollectionImpl).get(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollectionImpl).remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollectionImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollectionImpl).get_namespaceURI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollectionImpl).addCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollectionImpl).get__newEnum(a0) } },
            ))
        }
    }
}

private fun abiIXMLDOMSchemaCollection2_14(self: COpaquePointer?): Int = method(self, 14).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXMLDOMSchemaCollection2_15(self: COpaquePointer?, a0: Short): Int = method(self, 15).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

private fun abiIXMLDOMSchemaCollection2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSchemaCollection2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMSchemaCollection2_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXMLDOMSchemaCollection2(ptr: COpaquePointer) : IXMLDOMSchemaCollection(ptr) {
    fun validate(): Int = checkHresult(abiIXMLDOMSchemaCollection2_14(ptr))
    fun put_validateOnLoad(validateOnLoad: Short): Int = checkHresult(abiIXMLDOMSchemaCollection2_15(ptr, validateOnLoad))
    fun get_validateOnLoad(validateOnLoad: CPointer<*>?): Int = checkHresult(abiIXMLDOMSchemaCollection2_16(ptr, validateOnLoad))
    fun get_validateOnLoad(validateOnLoad: CValuesRef<*>?): Int = memScoped { get_validateOnLoad(validateOnLoad?.getPointer(this)) }
    fun getSchema(namespaceURI: CPointer<*>?, schema: CPointer<*>?): Int = checkHresult(abiIXMLDOMSchemaCollection2_17(ptr, namespaceURI, schema))
    fun getSchema(namespaceURI: CValuesRef<*>?, schema: CValuesRef<*>?): Int = memScoped { getSchema(namespaceURI?.getPointer(this), schema?.getPointer(this)) }
    fun getDeclaration(node: CPointer<*>?, item: CPointer<*>?): Int = checkHresult(abiIXMLDOMSchemaCollection2_18(ptr, node, item))
    fun getDeclaration(node: CValuesRef<*>?, item: CValuesRef<*>?): Int = memScoped { getDeclaration(node?.getPointer(this), item?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b0u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)
    }
}

interface IXMLDOMSchemaCollection2Impl : IXMLDOMSchemaCollectionImpl {
    fun validate(): Int
    fun put_validateOnLoad(validateOnLoad: Short): Int
    fun get_validateOnLoad(validateOnLoad: COpaquePointer?): Int
    fun getSchema(namespaceURI: COpaquePointer?, schema: COpaquePointer?): Int
    fun getDeclaration(node: COpaquePointer?, item: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x50ea08b0u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x50ea08b0u, 0xdd1bu, 0x4664u, 0x9a50c2f40f4bd79auL), guidOf(0x373984c8u, 0xb845u, 0x449bu, 0x91e745ac83036adeuL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).get(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).remove(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).get_namespaceURI(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).addCollection(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).get__newEnum(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).validate() } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).put_validateOnLoad(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).get_validateOnLoad(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).getSchema(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMSchemaCollection2Impl).getDeclaration(a0, a1) } },
            ))
        }
    }
}

private fun abiIXMLDOMSelection_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSelection_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSelection_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSelection_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSelection_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSelection_17(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMSelection_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSelection_19(self: COpaquePointer?): Int = method(self, 19).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXMLDOMSelection_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDOMSelection_21(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLDOMSelection_22(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 22).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

open class IXMLDOMSelection(ptr: COpaquePointer) : IXMLDOMNodeList(ptr) {
    fun get_expr(expression: CPointer<*>?): Int = checkHresult(abiIXMLDOMSelection_12(ptr, expression))
    fun get_expr(expression: CValuesRef<*>?): Int = memScoped { get_expr(expression?.getPointer(this)) }
    fun put_expr(expression: CPointer<*>?): Int = checkHresult(abiIXMLDOMSelection_13(ptr, expression))
    fun put_expr(expression: CValuesRef<*>?): Int = memScoped { put_expr(expression?.getPointer(this)) }
    fun get_context(ppNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMSelection_14(ptr, ppNode))
    fun get_context(ppNode: CValuesRef<*>?): Int = memScoped { get_context(ppNode?.getPointer(this)) }
    fun putref_context(pNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMSelection_15(ptr, pNode))
    fun putref_context(pNode: CValuesRef<*>?): Int = memScoped { putref_context(pNode?.getPointer(this)) }
    fun peekNode(ppNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMSelection_16(ptr, ppNode))
    fun peekNode(ppNode: CValuesRef<*>?): Int = memScoped { peekNode(ppNode?.getPointer(this)) }
    fun matches(pNode: CPointer<*>?, ppNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMSelection_17(ptr, pNode, ppNode))
    fun matches(pNode: CValuesRef<*>?, ppNode: CValuesRef<*>?): Int = memScoped { matches(pNode?.getPointer(this), ppNode?.getPointer(this)) }
    fun removeNext(ppNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMSelection_18(ptr, ppNode))
    fun removeNext(ppNode: CValuesRef<*>?): Int = memScoped { removeNext(ppNode?.getPointer(this)) }
    fun removeAll(): Int = checkHresult(abiIXMLDOMSelection_19(ptr))
    fun clone(ppNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMSelection_20(ptr, ppNode))
    fun clone(ppNode: CValuesRef<*>?): Int = memScoped { clone(ppNode?.getPointer(this)) }
    fun getProperty(name: CPointer<*>?, value0: CPointer<*>?): Int = checkHresult(abiIXMLDOMSelection_21(ptr, name, value0))
    fun getProperty(name: CValuesRef<*>?, value0: CValuesRef<*>?): Int = memScoped { getProperty(name?.getPointer(this), value0?.getPointer(this)) }
    fun setProperty(name: CPointer<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLDOMSelection_22(ptr, name, value0))
    fun setProperty(name: CValuesRef<*>?, value0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { setProperty(name?.getPointer(this), value0) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa634fc7u, 0x5888u, 0x44a7u, 0xa2573a47150d3a0euL)
    }
}

interface IXMLDOMSelectionImpl : IXMLDOMNodeListImpl {
    fun get_expr(expression: COpaquePointer?): Int
    fun put_expr(expression: COpaquePointer?): Int
    fun get_context(ppNode: COpaquePointer?): Int
    fun putref_context(pNode: COpaquePointer?): Int
    fun peekNode(ppNode: COpaquePointer?): Int
    fun matches(pNode: COpaquePointer?, ppNode: COpaquePointer?): Int
    fun removeNext(ppNode: COpaquePointer?): Int
    fun removeAll(): Int
    fun clone(ppNode: COpaquePointer?): Int
    fun getProperty(name: COpaquePointer?, value0: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xaa634fc7u, 0x5888u, 0x44a7u, 0xa2573a47150d3a0euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xaa634fc7u, 0x5888u, 0x44a7u, 0xa2573a47150d3a0euL), guidOf(0x2933bf82u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).get_item(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).nextNode(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).get__newEnum(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).get_expr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).put_expr(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).get_context(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).putref_context(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).peekNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).matches(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).removeNext(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).removeAll() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).clone(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMSelectionImpl).getProperty(a0, a1) } },
                null,
            ))
        }
    }
}

private fun abiIXMLDOMText_51(self: COpaquePointer?, a0: Int, a1: CPointer<*>?): Int = method(self, 51).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, address(a1))

open class IXMLDOMText(ptr: COpaquePointer) : IXMLDOMCharacterData(ptr) {
    fun splitText(offset: Int, rightHandTextNode: CPointer<*>?): Int = checkHresult(abiIXMLDOMText_51(ptr, offset, rightHandTextNode))
    fun splitText(offset: Int, rightHandTextNode: CValuesRef<*>?): Int = memScoped { splitText(offset, rightHandTextNode?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf87u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXMLDOMTextImpl : IXMLDOMCharacterDataImpl {
    fun splitText(offset: Int, rightHandTextNode: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf87u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf87u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf84u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).put_data(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).substringData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).appendData(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).insertData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int -> implemented(self) { (it as IXMLDOMTextImpl).deleteData(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: Int, a2: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).replaceData(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer? -> implemented(self) { (it as IXMLDOMTextImpl).splitText(a0, a1) } },
            ))
        }
    }
}

private fun abiIXMLDSOControl_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDSOControl_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDSOControl_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDSOControl_10(self: COpaquePointer?, a0: Int): Int = method(self, 10).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXMLDSOControl_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLDSOControl(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_XMLDocument(ppDoc: CPointer<*>?): Int = checkHresult(abiIXMLDSOControl_7(ptr, ppDoc))
    fun get_XMLDocument(ppDoc: CValuesRef<*>?): Int = memScoped { get_XMLDocument(ppDoc?.getPointer(this)) }
    fun put_XMLDocument(ppDoc: CPointer<*>?): Int = checkHresult(abiIXMLDSOControl_8(ptr, ppDoc))
    fun put_XMLDocument(ppDoc: CValuesRef<*>?): Int = memScoped { put_XMLDocument(ppDoc?.getPointer(this)) }
    fun get_JavaDSOCompatible(fJavaDSOCompatible: CPointer<*>?): Int = checkHresult(abiIXMLDSOControl_9(ptr, fJavaDSOCompatible))
    fun get_JavaDSOCompatible(fJavaDSOCompatible: CValuesRef<*>?): Int = memScoped { get_JavaDSOCompatible(fJavaDSOCompatible?.getPointer(this)) }
    fun put_JavaDSOCompatible(fJavaDSOCompatible: Int): Int = checkHresult(abiIXMLDSOControl_10(ptr, fJavaDSOCompatible))
    fun get_readyState(state: CPointer<*>?): Int = checkHresult(abiIXMLDSOControl_11(ptr, state))
    fun get_readyState(state: CValuesRef<*>?): Int = memScoped { get_readyState(state?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x310afa62u, 0x575u, 0x11d2u, 0x9ca90060b0ec3d39uL)
    }
}

interface IXMLDSOControlImpl : windows.win32.system.com.IDispatchImpl {
    fun get_XMLDocument(ppDoc: COpaquePointer?): Int
    fun put_XMLDocument(ppDoc: COpaquePointer?): Int
    fun get_JavaDSOCompatible(fJavaDSOCompatible: COpaquePointer?): Int
    fun put_JavaDSOCompatible(fJavaDSOCompatible: Int): Int
    fun get_readyState(state: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x310afa62u, 0x575u, 0x11d2u, 0x9ca90060b0ec3d39uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x310afa62u, 0x575u, 0x11d2u, 0x9ca90060b0ec3d39uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDSOControlImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDSOControlImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDSOControlImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDSOControlImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDSOControlImpl).get_XMLDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDSOControlImpl).put_XMLDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDSOControlImpl).get_JavaDSOCompatible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXMLDSOControlImpl).put_JavaDSOCompatible(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDSOControlImpl).get_readyState(a0) } },
            ))
        }
    }
}

private fun abiIXMLDocument_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument_20(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

open class IXMLDocument(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_root(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_7(ptr, p))
    fun get_root(p: CValuesRef<*>?): Int = memScoped { get_root(p?.getPointer(this)) }
    fun get_fileSize(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_8(ptr, p))
    fun get_fileSize(p: CValuesRef<*>?): Int = memScoped { get_fileSize(p?.getPointer(this)) }
    fun get_fileModifiedDate(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_9(ptr, p))
    fun get_fileModifiedDate(p: CValuesRef<*>?): Int = memScoped { get_fileModifiedDate(p?.getPointer(this)) }
    fun get_fileUpdatedDate(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_10(ptr, p))
    fun get_fileUpdatedDate(p: CValuesRef<*>?): Int = memScoped { get_fileUpdatedDate(p?.getPointer(this)) }
    fun get_URL(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_11(ptr, p))
    fun get_URL(p: CValuesRef<*>?): Int = memScoped { get_URL(p?.getPointer(this)) }
    fun put_URL(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_12(ptr, p))
    fun put_URL(p: CValuesRef<*>?): Int = memScoped { put_URL(p?.getPointer(this)) }
    fun get_mimeType(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_13(ptr, p))
    fun get_mimeType(p: CValuesRef<*>?): Int = memScoped { get_mimeType(p?.getPointer(this)) }
    fun get_readyState(pl: CPointer<*>?): Int = checkHresult(abiIXMLDocument_14(ptr, pl))
    fun get_readyState(pl: CValuesRef<*>?): Int = memScoped { get_readyState(pl?.getPointer(this)) }
    fun get_charset(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_15(ptr, p))
    fun get_charset(p: CValuesRef<*>?): Int = memScoped { get_charset(p?.getPointer(this)) }
    fun put_charset(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_16(ptr, p))
    fun put_charset(p: CValuesRef<*>?): Int = memScoped { put_charset(p?.getPointer(this)) }
    fun get_version(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_17(ptr, p))
    fun get_version(p: CValuesRef<*>?): Int = memScoped { get_version(p?.getPointer(this)) }
    fun get_doctype(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_18(ptr, p))
    fun get_doctype(p: CValuesRef<*>?): Int = memScoped { get_doctype(p?.getPointer(this)) }
    fun get_dtdURL(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument_19(ptr, p))
    fun get_dtdURL(p: CValuesRef<*>?): Int = memScoped { get_dtdURL(p?.getPointer(this)) }
    fun createElement(vType: CValue<windows.win32.system.variant.VARIANT>, var1: CValue<windows.win32.system.variant.VARIANT>, ppElem: CPointer<*>?): Int = checkHresult(abiIXMLDocument_20(ptr, vType, var1, ppElem))
    fun createElement(vType: CValue<windows.win32.system.variant.VARIANT>, var1: CValue<windows.win32.system.variant.VARIANT>, ppElem: CValuesRef<*>?): Int = memScoped { createElement(vType, var1, ppElem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf52e2b61u, 0x18a1u, 0x11d1u, 0xb10500805f49916buL)
    }
}

interface IXMLDocumentImpl : windows.win32.system.com.IDispatchImpl {
    fun get_root(p: COpaquePointer?): Int
    fun get_fileSize(p: COpaquePointer?): Int
    fun get_fileModifiedDate(p: COpaquePointer?): Int
    fun get_fileUpdatedDate(p: COpaquePointer?): Int
    fun get_URL(p: COpaquePointer?): Int
    fun put_URL(p: COpaquePointer?): Int
    fun get_mimeType(p: COpaquePointer?): Int
    fun get_readyState(pl: COpaquePointer?): Int
    fun get_charset(p: COpaquePointer?): Int
    fun put_charset(p: COpaquePointer?): Int
    fun get_version(p: COpaquePointer?): Int
    fun get_doctype(p: COpaquePointer?): Int
    fun get_dtdURL(p: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xf52e2b61u, 0x18a1u, 0x11d1u, 0xb10500805f49916buL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xf52e2b61u, 0x18a1u, 0x11d1u, 0xb10500805f49916buL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_root(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_fileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_fileModifiedDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_fileUpdatedDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_mimeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_readyState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_charset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).put_charset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_doctype(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocumentImpl).get_dtdURL(a0) } },
                null,
            ))
        }
    }
}

private fun abiIXMLDocument2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_20(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 20).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIXMLDocument2_21(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 21).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLDocument2_22(self: COpaquePointer?, a0: Short): Int = method(self, 22).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0.toInt())

open class IXMLDocument2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_root(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_7(ptr, p))
    fun get_root(p: CValuesRef<*>?): Int = memScoped { get_root(p?.getPointer(this)) }
    fun get_fileSize(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_8(ptr, p))
    fun get_fileSize(p: CValuesRef<*>?): Int = memScoped { get_fileSize(p?.getPointer(this)) }
    fun get_fileModifiedDate(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_9(ptr, p))
    fun get_fileModifiedDate(p: CValuesRef<*>?): Int = memScoped { get_fileModifiedDate(p?.getPointer(this)) }
    fun get_fileUpdatedDate(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_10(ptr, p))
    fun get_fileUpdatedDate(p: CValuesRef<*>?): Int = memScoped { get_fileUpdatedDate(p?.getPointer(this)) }
    fun get_URL(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_11(ptr, p))
    fun get_URL(p: CValuesRef<*>?): Int = memScoped { get_URL(p?.getPointer(this)) }
    fun put_URL(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_12(ptr, p))
    fun put_URL(p: CValuesRef<*>?): Int = memScoped { put_URL(p?.getPointer(this)) }
    fun get_mimeType(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_13(ptr, p))
    fun get_mimeType(p: CValuesRef<*>?): Int = memScoped { get_mimeType(p?.getPointer(this)) }
    fun get_readyState(pl: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_14(ptr, pl))
    fun get_readyState(pl: CValuesRef<*>?): Int = memScoped { get_readyState(pl?.getPointer(this)) }
    fun get_charset(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_15(ptr, p))
    fun get_charset(p: CValuesRef<*>?): Int = memScoped { get_charset(p?.getPointer(this)) }
    fun put_charset(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_16(ptr, p))
    fun put_charset(p: CValuesRef<*>?): Int = memScoped { put_charset(p?.getPointer(this)) }
    fun get_version(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_17(ptr, p))
    fun get_version(p: CValuesRef<*>?): Int = memScoped { get_version(p?.getPointer(this)) }
    fun get_doctype(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_18(ptr, p))
    fun get_doctype(p: CValuesRef<*>?): Int = memScoped { get_doctype(p?.getPointer(this)) }
    fun get_dtdURL(p: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_19(ptr, p))
    fun get_dtdURL(p: CValuesRef<*>?): Int = memScoped { get_dtdURL(p?.getPointer(this)) }
    fun createElement(vType: CValue<windows.win32.system.variant.VARIANT>, var1: CValue<windows.win32.system.variant.VARIANT>, ppElem: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_20(ptr, vType, var1, ppElem))
    fun createElement(vType: CValue<windows.win32.system.variant.VARIANT>, var1: CValue<windows.win32.system.variant.VARIANT>, ppElem: CValuesRef<*>?): Int = memScoped { createElement(vType, var1, ppElem?.getPointer(this)) }
    fun get_async(pf: CPointer<*>?): Int = checkHresult(abiIXMLDocument2_21(ptr, pf))
    fun get_async(pf: CValuesRef<*>?): Int = memScoped { get_async(pf?.getPointer(this)) }
    fun put_async(f: Short): Int = checkHresult(abiIXMLDocument2_22(ptr, f))

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b8de2feu, 0x8d2du, 0x11d1u, 0xb2fc00c04fd915a9uL)
    }
}

interface IXMLDocument2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_root(p: COpaquePointer?): Int
    fun get_fileSize(p: COpaquePointer?): Int
    fun get_fileModifiedDate(p: COpaquePointer?): Int
    fun get_fileUpdatedDate(p: COpaquePointer?): Int
    fun get_URL(p: COpaquePointer?): Int
    fun put_URL(p: COpaquePointer?): Int
    fun get_mimeType(p: COpaquePointer?): Int
    fun get_readyState(pl: COpaquePointer?): Int
    fun get_charset(p: COpaquePointer?): Int
    fun put_charset(p: COpaquePointer?): Int
    fun get_version(p: COpaquePointer?): Int
    fun get_doctype(p: COpaquePointer?): Int
    fun get_dtdURL(p: COpaquePointer?): Int
    fun get_async(pf: COpaquePointer?): Int
    fun put_async(f: Short): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b8de2feu, 0x8d2du, 0x11d1u, 0xb2fc00c04fd915a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2b8de2feu, 0x8d2du, 0x11d1u, 0xb2fc00c04fd915a9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_root(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_fileSize(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_fileModifiedDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_fileUpdatedDate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).put_URL(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_mimeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_readyState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_charset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).put_charset(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_version(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_doctype(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_dtdURL(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLDocument2Impl).get_async(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short -> implemented(self) { (it as IXMLDocument2Impl).put_async(a0) } },
            ))
        }
    }
}

private fun abiIXMLElement_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLElement_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLElement_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXMLElement_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLElement(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_tagName(p: CPointer<*>?): Int = checkHresult(abiIXMLElement_7(ptr, p))
    fun get_tagName(p: CValuesRef<*>?): Int = memScoped { get_tagName(p?.getPointer(this)) }
    fun put_tagName(p: CPointer<*>?): Int = checkHresult(abiIXMLElement_8(ptr, p))
    fun put_tagName(p: CValuesRef<*>?): Int = memScoped { put_tagName(p?.getPointer(this)) }
    fun get_parent(ppParent: CPointer<*>?): Int = checkHresult(abiIXMLElement_9(ptr, ppParent))
    fun get_parent(ppParent: CValuesRef<*>?): Int = memScoped { get_parent(ppParent?.getPointer(this)) }
    fun setAttribute(strPropertyName: CPointer<*>?, PropertyValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLElement_10(ptr, strPropertyName, PropertyValue))
    fun setAttribute(strPropertyName: CValuesRef<*>?, PropertyValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { setAttribute(strPropertyName?.getPointer(this), PropertyValue) }
    fun getAttribute(strPropertyName: CPointer<*>?, PropertyValue: CPointer<*>?): Int = checkHresult(abiIXMLElement_11(ptr, strPropertyName, PropertyValue))
    fun getAttribute(strPropertyName: CValuesRef<*>?, PropertyValue: CValuesRef<*>?): Int = memScoped { getAttribute(strPropertyName?.getPointer(this), PropertyValue?.getPointer(this)) }
    fun removeAttribute(strPropertyName: CPointer<*>?): Int = checkHresult(abiIXMLElement_12(ptr, strPropertyName))
    fun removeAttribute(strPropertyName: CValuesRef<*>?): Int = memScoped { removeAttribute(strPropertyName?.getPointer(this)) }
    fun get_children(pp: CPointer<*>?): Int = checkHresult(abiIXMLElement_13(ptr, pp))
    fun get_children(pp: CValuesRef<*>?): Int = memScoped { get_children(pp?.getPointer(this)) }
    fun get_type(plType: CPointer<*>?): Int = checkHresult(abiIXMLElement_14(ptr, plType))
    fun get_type(plType: CValuesRef<*>?): Int = memScoped { get_type(plType?.getPointer(this)) }
    fun get_text(p: CPointer<*>?): Int = checkHresult(abiIXMLElement_15(ptr, p))
    fun get_text(p: CValuesRef<*>?): Int = memScoped { get_text(p?.getPointer(this)) }
    fun put_text(p: CPointer<*>?): Int = checkHresult(abiIXMLElement_16(ptr, p))
    fun put_text(p: CValuesRef<*>?): Int = memScoped { put_text(p?.getPointer(this)) }
    fun addChild(pChildElem: CPointer<*>?, lIndex: Int, lReserved: Int): Int = checkHresult(abiIXMLElement_17(ptr, pChildElem, lIndex, lReserved))
    fun addChild(pChildElem: CValuesRef<*>?, lIndex: Int, lReserved: Int): Int = memScoped { addChild(pChildElem?.getPointer(this), lIndex, lReserved) }
    fun removeChild(pChildElem: CPointer<*>?): Int = checkHresult(abiIXMLElement_18(ptr, pChildElem))
    fun removeChild(pChildElem: CValuesRef<*>?): Int = memScoped { removeChild(pChildElem?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f7f31acu, 0xe15fu, 0x11d0u, 0x9c2500c04fc99c8euL)
    }
}

interface IXMLElementImpl : windows.win32.system.com.IDispatchImpl {
    fun get_tagName(p: COpaquePointer?): Int
    fun put_tagName(p: COpaquePointer?): Int
    fun get_parent(ppParent: COpaquePointer?): Int
    fun getAttribute(strPropertyName: COpaquePointer?, PropertyValue: COpaquePointer?): Int
    fun removeAttribute(strPropertyName: COpaquePointer?): Int
    fun get_children(pp: COpaquePointer?): Int
    fun get_type(plType: COpaquePointer?): Int
    fun get_text(p: COpaquePointer?): Int
    fun put_text(p: COpaquePointer?): Int
    fun addChild(pChildElem: COpaquePointer?, lIndex: Int, lReserved: Int): Int
    fun removeChild(pChildElem: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3f7f31acu, 0xe15fu, 0x11d0u, 0x9c2500c04fc99c8euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3f7f31acu, 0xe15fu, 0x11d0u, 0x9c2500c04fc99c8euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).get_tagName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).put_tagName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).get_parent(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).getAttribute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).removeAttribute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).get_children(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).get_type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IXMLElementImpl).addChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementImpl).removeChild(a0) } },
            ))
        }
    }
}

private fun abiIXMLElement2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement2_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement2_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement2_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLElement2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLElement2_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement2_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement2_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement2_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement2_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement2_17(self: COpaquePointer?, a0: CPointer<*>?, a1: Int, a2: Int): Int = method(self, 17).toCPointer<CFunction<(Long, Long, Int, Int) -> Int>>()!!(address(self), address(a0), a1, a2)

private fun abiIXMLElement2_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElement2_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLElement2(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun get_tagName(p: CPointer<*>?): Int = checkHresult(abiIXMLElement2_7(ptr, p))
    fun get_tagName(p: CValuesRef<*>?): Int = memScoped { get_tagName(p?.getPointer(this)) }
    fun put_tagName(p: CPointer<*>?): Int = checkHresult(abiIXMLElement2_8(ptr, p))
    fun put_tagName(p: CValuesRef<*>?): Int = memScoped { put_tagName(p?.getPointer(this)) }
    fun get_parent(ppParent: CPointer<*>?): Int = checkHresult(abiIXMLElement2_9(ptr, ppParent))
    fun get_parent(ppParent: CValuesRef<*>?): Int = memScoped { get_parent(ppParent?.getPointer(this)) }
    fun setAttribute(strPropertyName: CPointer<*>?, PropertyValue: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLElement2_10(ptr, strPropertyName, PropertyValue))
    fun setAttribute(strPropertyName: CValuesRef<*>?, PropertyValue: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { setAttribute(strPropertyName?.getPointer(this), PropertyValue) }
    fun getAttribute(strPropertyName: CPointer<*>?, PropertyValue: CPointer<*>?): Int = checkHresult(abiIXMLElement2_11(ptr, strPropertyName, PropertyValue))
    fun getAttribute(strPropertyName: CValuesRef<*>?, PropertyValue: CValuesRef<*>?): Int = memScoped { getAttribute(strPropertyName?.getPointer(this), PropertyValue?.getPointer(this)) }
    fun removeAttribute(strPropertyName: CPointer<*>?): Int = checkHresult(abiIXMLElement2_12(ptr, strPropertyName))
    fun removeAttribute(strPropertyName: CValuesRef<*>?): Int = memScoped { removeAttribute(strPropertyName?.getPointer(this)) }
    fun get_children(pp: CPointer<*>?): Int = checkHresult(abiIXMLElement2_13(ptr, pp))
    fun get_children(pp: CValuesRef<*>?): Int = memScoped { get_children(pp?.getPointer(this)) }
    fun get_type(plType: CPointer<*>?): Int = checkHresult(abiIXMLElement2_14(ptr, plType))
    fun get_type(plType: CValuesRef<*>?): Int = memScoped { get_type(plType?.getPointer(this)) }
    fun get_text(p: CPointer<*>?): Int = checkHresult(abiIXMLElement2_15(ptr, p))
    fun get_text(p: CValuesRef<*>?): Int = memScoped { get_text(p?.getPointer(this)) }
    fun put_text(p: CPointer<*>?): Int = checkHresult(abiIXMLElement2_16(ptr, p))
    fun put_text(p: CValuesRef<*>?): Int = memScoped { put_text(p?.getPointer(this)) }
    fun addChild(pChildElem: CPointer<*>?, lIndex: Int, lReserved: Int): Int = checkHresult(abiIXMLElement2_17(ptr, pChildElem, lIndex, lReserved))
    fun addChild(pChildElem: CValuesRef<*>?, lIndex: Int, lReserved: Int): Int = memScoped { addChild(pChildElem?.getPointer(this), lIndex, lReserved) }
    fun removeChild(pChildElem: CPointer<*>?): Int = checkHresult(abiIXMLElement2_18(ptr, pChildElem))
    fun removeChild(pChildElem: CValuesRef<*>?): Int = memScoped { removeChild(pChildElem?.getPointer(this)) }
    fun get_attributes(pp: CPointer<*>?): Int = checkHresult(abiIXMLElement2_19(ptr, pp))
    fun get_attributes(pp: CValuesRef<*>?): Int = memScoped { get_attributes(pp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b8de2ffu, 0x8d2du, 0x11d1u, 0xb2fc00c04fd915a9uL)
    }
}

interface IXMLElement2Impl : windows.win32.system.com.IDispatchImpl {
    fun get_tagName(p: COpaquePointer?): Int
    fun put_tagName(p: COpaquePointer?): Int
    fun get_parent(ppParent: COpaquePointer?): Int
    fun getAttribute(strPropertyName: COpaquePointer?, PropertyValue: COpaquePointer?): Int
    fun removeAttribute(strPropertyName: COpaquePointer?): Int
    fun get_children(pp: COpaquePointer?): Int
    fun get_type(plType: COpaquePointer?): Int
    fun get_text(p: COpaquePointer?): Int
    fun put_text(p: COpaquePointer?): Int
    fun addChild(pChildElem: COpaquePointer?, lIndex: Int, lReserved: Int): Int
    fun removeChild(pChildElem: COpaquePointer?): Int
    fun get_attributes(pp: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2b8de2ffu, 0x8d2du, 0x11d1u, 0xb2fc00c04fd915a9uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2b8de2ffu, 0x8d2du, 0x11d1u, 0xb2fc00c04fd915a9uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).get_tagName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).put_tagName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).get_parent(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).getAttribute(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).removeAttribute(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).get_children(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).get_type(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int, a2: Int -> implemented(self) { (it as IXMLElement2Impl).addChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).removeChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElement2Impl).get_attributes(a0) } },
            ))
        }
    }
}

private fun abiIXMLElementCollection_7(self: COpaquePointer?, a0: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Int) -> Int>>()!!(address(self), a0)

private fun abiIXMLElementCollection_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElementCollection_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLElementCollection_10(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 10).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

open class IXMLElementCollection(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_length(v: Int): Int = checkHresult(abiIXMLElementCollection_7(ptr, v))
    fun get_length(p: CPointer<*>?): Int = checkHresult(abiIXMLElementCollection_8(ptr, p))
    fun get_length(p: CValuesRef<*>?): Int = memScoped { get_length(p?.getPointer(this)) }
    fun get__newEnum(ppUnk: CPointer<*>?): Int = checkHresult(abiIXMLElementCollection_9(ptr, ppUnk))
    fun get__newEnum(ppUnk: CValuesRef<*>?): Int = memScoped { get__newEnum(ppUnk?.getPointer(this)) }
    fun item(var1: CValue<windows.win32.system.variant.VARIANT>, var2: CValue<windows.win32.system.variant.VARIANT>, ppDisp: CPointer<*>?): Int = checkHresult(abiIXMLElementCollection_10(ptr, var1, var2, ppDisp))
    fun item(var1: CValue<windows.win32.system.variant.VARIANT>, var2: CValue<windows.win32.system.variant.VARIANT>, ppDisp: CValuesRef<*>?): Int = memScoped { item(var1, var2, ppDisp?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65725580u, 0x9b5du, 0x11d0u, 0x9bfe00c04fc99c8euL)
    }
}

interface IXMLElementCollectionImpl : windows.win32.system.com.IDispatchImpl {
    fun put_length(v: Int): Int
    fun get_length(p: COpaquePointer?): Int
    fun get__newEnum(ppUnk: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x65725580u, 0x9b5du, 0x11d0u, 0x9bfe00c04fc99c8euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x65725580u, 0x9b5du, 0x11d0u, 0x9bfe00c04fc99c8euL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementCollectionImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLElementCollectionImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLElementCollectionImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLElementCollectionImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: Int -> implemented(self) { (it as IXMLElementCollectionImpl).put_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementCollectionImpl).get_length(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLElementCollectionImpl).get__newEnum(a0) } },
                null,
            ))
        }
    }
}

private fun abiIXMLError_3(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLError(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun GetErrorInfo(pErrorReturn: CPointer<*>?): Int = checkHresult(abiIXMLError_3(ptr, pErrorReturn))
    fun GetErrorInfo(pErrorReturn: CValuesRef<*>?): Int = memScoped { GetErrorInfo(pErrorReturn?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x948c5ad3u, 0xc58du, 0x11d0u, 0x9c0b00c04fc99c8euL)
    }
}

interface IXMLErrorImpl {
    fun GetErrorInfo(pErrorReturn: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x948c5ad3u, 0xc58du, 0x11d0u, 0x9c0b00c04fc99c8euL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x948c5ad3u, 0xc58du, 0x11d0u, 0x9c0b00c04fc99c8euL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLErrorImpl).GetErrorInfo(a0) } },
            ))
        }
    }
}

private fun abiIXMLHTTPRequest_7(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CValue<windows.win32.system.variant.VARIANT>, a4: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a3.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), byValue(a4.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLHTTPRequest_8(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLHTTPRequest_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLHTTPRequest_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLHTTPRequest_11(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXMLHTTPRequest_12(self: COpaquePointer?): Int = method(self, 12).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXMLHTTPRequest_13(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLHTTPRequest_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLHTTPRequest_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLHTTPRequest_16(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 16).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLHTTPRequest_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLHTTPRequest_18(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 18).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLHTTPRequest_19(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLHTTPRequest_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXMLHTTPRequest(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun open(bstrMethod: CPointer<*>?, bstrUrl: CPointer<*>?, varAsync: CValue<windows.win32.system.variant.VARIANT>, bstrUser: CValue<windows.win32.system.variant.VARIANT>, bstrPassword: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLHTTPRequest_7(ptr, bstrMethod, bstrUrl, varAsync, bstrUser, bstrPassword))
    fun open(bstrMethod: CValuesRef<*>?, bstrUrl: CValuesRef<*>?, varAsync: CValue<windows.win32.system.variant.VARIANT>, bstrUser: CValue<windows.win32.system.variant.VARIANT>, bstrPassword: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { open(bstrMethod?.getPointer(this), bstrUrl?.getPointer(this), varAsync, bstrUser, bstrPassword) }
    fun setRequestHeader(bstrHeader: CPointer<*>?, bstrValue: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_8(ptr, bstrHeader, bstrValue))
    fun setRequestHeader(bstrHeader: CValuesRef<*>?, bstrValue: CValuesRef<*>?): Int = memScoped { setRequestHeader(bstrHeader?.getPointer(this), bstrValue?.getPointer(this)) }
    fun getResponseHeader(bstrHeader: CPointer<*>?, pbstrValue: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_9(ptr, bstrHeader, pbstrValue))
    fun getResponseHeader(bstrHeader: CValuesRef<*>?, pbstrValue: CValuesRef<*>?): Int = memScoped { getResponseHeader(bstrHeader?.getPointer(this), pbstrValue?.getPointer(this)) }
    fun getAllResponseHeaders(pbstrHeaders: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_10(ptr, pbstrHeaders))
    fun getAllResponseHeaders(pbstrHeaders: CValuesRef<*>?): Int = memScoped { getAllResponseHeaders(pbstrHeaders?.getPointer(this)) }
    fun send(varBody: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXMLHTTPRequest_11(ptr, varBody))
    fun abort(): Int = checkHresult(abiIXMLHTTPRequest_12(ptr))
    fun get_status(plStatus: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_13(ptr, plStatus))
    fun get_status(plStatus: CValuesRef<*>?): Int = memScoped { get_status(plStatus?.getPointer(this)) }
    fun get_statusText(pbstrStatus: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_14(ptr, pbstrStatus))
    fun get_statusText(pbstrStatus: CValuesRef<*>?): Int = memScoped { get_statusText(pbstrStatus?.getPointer(this)) }
    fun get_responseXML(ppBody: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_15(ptr, ppBody))
    fun get_responseXML(ppBody: CValuesRef<*>?): Int = memScoped { get_responseXML(ppBody?.getPointer(this)) }
    fun get_responseText(pbstrBody: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_16(ptr, pbstrBody))
    fun get_responseText(pbstrBody: CValuesRef<*>?): Int = memScoped { get_responseText(pbstrBody?.getPointer(this)) }
    fun get_responseBody(pvarBody: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_17(ptr, pvarBody))
    fun get_responseBody(pvarBody: CValuesRef<*>?): Int = memScoped { get_responseBody(pvarBody?.getPointer(this)) }
    fun get_responseStream(pvarBody: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_18(ptr, pvarBody))
    fun get_responseStream(pvarBody: CValuesRef<*>?): Int = memScoped { get_responseStream(pvarBody?.getPointer(this)) }
    fun get_readyState(plState: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_19(ptr, plState))
    fun get_readyState(plState: CValuesRef<*>?): Int = memScoped { get_readyState(plState?.getPointer(this)) }
    fun put_onreadystatechange(pReadyStateSink: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest_20(ptr, pReadyStateSink))
    fun put_onreadystatechange(pReadyStateSink: CValuesRef<*>?): Int = memScoped { put_onreadystatechange(pReadyStateSink?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed8c108du, 0x4349u, 0x11d2u, 0x91a400c04f7969e8uL)
    }
}

interface IXMLHTTPRequestImpl : windows.win32.system.com.IDispatchImpl {
    fun setRequestHeader(bstrHeader: COpaquePointer?, bstrValue: COpaquePointer?): Int
    fun getResponseHeader(bstrHeader: COpaquePointer?, pbstrValue: COpaquePointer?): Int
    fun getAllResponseHeaders(pbstrHeaders: COpaquePointer?): Int
    fun abort(): Int
    fun get_status(plStatus: COpaquePointer?): Int
    fun get_statusText(pbstrStatus: COpaquePointer?): Int
    fun get_responseXML(ppBody: COpaquePointer?): Int
    fun get_responseText(pbstrBody: COpaquePointer?): Int
    fun get_responseBody(pvarBody: COpaquePointer?): Int
    fun get_responseStream(pvarBody: COpaquePointer?): Int
    fun get_readyState(plState: COpaquePointer?): Int
    fun put_onreadystatechange(pReadyStateSink: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xed8c108du, 0x4349u, 0x11d2u, 0x91a400c04f7969e8uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xed8c108du, 0x4349u, 0x11d2u, 0x91a400c04f7969e8uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).setRequestHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).getResponseHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).getAllResponseHeaders(a0) } },
                null,
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).get_status(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).get_statusText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).get_responseXML(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).get_responseText(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).get_responseBody(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).get_responseStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).get_readyState(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequestImpl).put_onreadystatechange(a0) } },
            ))
        }
    }
}

private fun abiIXMLHTTPRequest2_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?, a3: CPointer<*>?, a4: CPointer<*>?, a5: CPointer<*>?, a6: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long, Long, Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2), address(a3), address(a4), address(a5), address(a6))

private fun abiIXMLHTTPRequest2_4(self: COpaquePointer?, a0: CPointer<*>?, a1: ULong): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), a1.toLong())

private fun abiIXMLHTTPRequest2_5(self: COpaquePointer?): Int = method(self, 5).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXMLHTTPRequest2_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLHTTPRequest2_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLHTTPRequest2_8(self: COpaquePointer?, a0: Int, a1: ULong): Int = method(self, 8).toCPointer<CFunction<(Long, Int, Long) -> Int>>()!!(address(self), a0, a1.toLong())

private fun abiIXMLHTTPRequest2_9(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLHTTPRequest2_10(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXMLHTTPRequest2_11(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: UInt, a3: CPointer<*>?, a4: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long, Long, Int, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), a2.toInt(), address(a3), address(a4))

private fun abiIXMLHTTPRequest2_12(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

open class IXMLHTTPRequest2(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun Open(pwszMethod: CPointer<*>?, pwszUrl: CPointer<*>?, pStatusCallback: CPointer<*>?, pwszUserName: CPointer<*>?, pwszPassword: CPointer<*>?, pwszProxyUserName: CPointer<*>?, pwszProxyPassword: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2_3(ptr, pwszMethod, pwszUrl, pStatusCallback, pwszUserName, pwszPassword, pwszProxyUserName, pwszProxyPassword))
    fun Open(pwszMethod: CValuesRef<*>?, pwszUrl: CValuesRef<*>?, pStatusCallback: CValuesRef<*>?, pwszUserName: CValuesRef<*>?, pwszPassword: CValuesRef<*>?, pwszProxyUserName: CValuesRef<*>?, pwszProxyPassword: CValuesRef<*>?): Int = memScoped { Open(pwszMethod?.getPointer(this), pwszUrl?.getPointer(this), pStatusCallback?.getPointer(this), pwszUserName?.getPointer(this), pwszPassword?.getPointer(this), pwszProxyUserName?.getPointer(this), pwszProxyPassword?.getPointer(this)) }
    fun Send(pBody: CPointer<*>?, cbBody: ULong): Int = checkHresult(abiIXMLHTTPRequest2_4(ptr, pBody, cbBody))
    fun Send(pBody: CValuesRef<*>?, cbBody: ULong): Int = memScoped { Send(pBody?.getPointer(this), cbBody) }
    fun Abort(): Int = checkHresult(abiIXMLHTTPRequest2_5(ptr))
    fun SetCookie(pCookie: CPointer<*>?, pdwCookieState: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2_6(ptr, pCookie, pdwCookieState))
    fun SetCookie(pCookie: CValuesRef<*>?, pdwCookieState: CValuesRef<*>?): Int = memScoped { SetCookie(pCookie?.getPointer(this), pdwCookieState?.getPointer(this)) }
    fun SetCustomResponseStream(pSequentialStream: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2_7(ptr, pSequentialStream))
    fun SetCustomResponseStream(pSequentialStream: CValuesRef<*>?): Int = memScoped { SetCustomResponseStream(pSequentialStream?.getPointer(this)) }
    fun SetProperty(eProperty: Int, ullValue: ULong): Int = checkHresult(abiIXMLHTTPRequest2_8(ptr, eProperty, ullValue))
    fun SetRequestHeader(pwszHeader: CPointer<*>?, pwszValue: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2_9(ptr, pwszHeader, pwszValue))
    fun SetRequestHeader(pwszHeader: CValuesRef<*>?, pwszValue: CValuesRef<*>?): Int = memScoped { SetRequestHeader(pwszHeader?.getPointer(this), pwszValue?.getPointer(this)) }
    fun GetAllResponseHeaders(ppwszHeaders: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2_10(ptr, ppwszHeaders))
    fun GetAllResponseHeaders(ppwszHeaders: CValuesRef<*>?): Int = memScoped { GetAllResponseHeaders(ppwszHeaders?.getPointer(this)) }
    fun GetCookie(pwszUrl: CPointer<*>?, pwszName: CPointer<*>?, dwFlags: UInt, pcCookies: CPointer<*>?, ppCookies: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2_11(ptr, pwszUrl, pwszName, dwFlags, pcCookies, ppCookies))
    fun GetCookie(pwszUrl: CValuesRef<*>?, pwszName: CValuesRef<*>?, dwFlags: UInt, pcCookies: CValuesRef<*>?, ppCookies: CValuesRef<*>?): Int = memScoped { GetCookie(pwszUrl?.getPointer(this), pwszName?.getPointer(this), dwFlags, pcCookies?.getPointer(this), ppCookies?.getPointer(this)) }
    fun GetResponseHeader(pwszHeader: CPointer<*>?, ppwszValue: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2_12(ptr, pwszHeader, ppwszValue))
    fun GetResponseHeader(pwszHeader: CValuesRef<*>?, ppwszValue: CValuesRef<*>?): Int = memScoped { GetResponseHeader(pwszHeader?.getPointer(this), ppwszValue?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5d37dc0u, 0x552au, 0x4d52u, 0x9cc0a14d546fbd04uL)
    }
}

interface IXMLHTTPRequest2Impl {
    fun Open(pwszMethod: COpaquePointer?, pwszUrl: COpaquePointer?, pStatusCallback: COpaquePointer?, pwszUserName: COpaquePointer?, pwszPassword: COpaquePointer?, pwszProxyUserName: COpaquePointer?, pwszProxyPassword: COpaquePointer?): Int
    fun Send(pBody: COpaquePointer?, cbBody: ULong): Int
    fun Abort(): Int
    fun SetCookie(pCookie: COpaquePointer?, pdwCookieState: COpaquePointer?): Int
    fun SetCustomResponseStream(pSequentialStream: COpaquePointer?): Int
    fun SetProperty(eProperty: Int, ullValue: ULong): Int
    fun SetRequestHeader(pwszHeader: COpaquePointer?, pwszValue: COpaquePointer?): Int
    fun GetAllResponseHeaders(ppwszHeaders: COpaquePointer?): Int
    fun GetCookie(pwszUrl: COpaquePointer?, pwszName: COpaquePointer?, dwFlags: UInt, pcCookies: COpaquePointer?, ppCookies: COpaquePointer?): Int
    fun GetResponseHeader(pwszHeader: COpaquePointer?, ppwszValue: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xe5d37dc0u, 0x552au, 0x4d52u, 0x9cc0a14d546fbd04uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xe5d37dc0u, 0x552au, 0x4d52u, 0x9cc0a14d546fbd04uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2Impl).Open(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IXMLHTTPRequest2Impl).Send(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2Impl).Abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2Impl).SetCookie(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2Impl).SetCustomResponseStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong -> implemented(self) { (it as IXMLHTTPRequest2Impl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2Impl).SetRequestHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2Impl).GetAllResponseHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2Impl).GetCookie(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2Impl).GetResponseHeader(a0, a1) } },
            ))
        }
    }
}

private fun abiIXMLHTTPRequest2Callback_3(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 3).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLHTTPRequest2Callback_4(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 4).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

private fun abiIXMLHTTPRequest2Callback_5(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 5).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLHTTPRequest2Callback_6(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 6).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXMLHTTPRequest2Callback_7(self: COpaquePointer?, a0: CPointer<*>?, a1: Int): Int = method(self, 7).toCPointer<CFunction<(Long, Long, Int) -> Int>>()!!(address(self), address(a0), a1)

open class IXMLHTTPRequest2Callback(ptr: COpaquePointer) : windows.win32.system.com.IUnknown(ptr) {
    fun OnRedirect(pXHR: CPointer<*>?, pwszRedirectUrl: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2Callback_3(ptr, pXHR, pwszRedirectUrl))
    fun OnRedirect(pXHR: CValuesRef<*>?, pwszRedirectUrl: CValuesRef<*>?): Int = memScoped { OnRedirect(pXHR?.getPointer(this), pwszRedirectUrl?.getPointer(this)) }
    fun OnHeadersAvailable(pXHR: CPointer<*>?, dwStatus: UInt, pwszStatus: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2Callback_4(ptr, pXHR, dwStatus, pwszStatus))
    fun OnHeadersAvailable(pXHR: CValuesRef<*>?, dwStatus: UInt, pwszStatus: CValuesRef<*>?): Int = memScoped { OnHeadersAvailable(pXHR?.getPointer(this), dwStatus, pwszStatus?.getPointer(this)) }
    fun OnDataAvailable(pXHR: CPointer<*>?, pResponseStream: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2Callback_5(ptr, pXHR, pResponseStream))
    fun OnDataAvailable(pXHR: CValuesRef<*>?, pResponseStream: CValuesRef<*>?): Int = memScoped { OnDataAvailable(pXHR?.getPointer(this), pResponseStream?.getPointer(this)) }
    fun OnResponseReceived(pXHR: CPointer<*>?, pResponseStream: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest2Callback_6(ptr, pXHR, pResponseStream))
    fun OnResponseReceived(pXHR: CValuesRef<*>?, pResponseStream: CValuesRef<*>?): Int = memScoped { OnResponseReceived(pXHR?.getPointer(this), pResponseStream?.getPointer(this)) }
    fun OnError(pXHR: CPointer<*>?, hrError: Int): Int = checkHresult(abiIXMLHTTPRequest2Callback_7(ptr, pXHR, hrError))
    fun OnError(pXHR: CValuesRef<*>?, hrError: Int): Int = memScoped { OnError(pXHR?.getPointer(this), hrError) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa44a9299u, 0xe321u, 0x40deu, 0x8866341b41669162uL)
    }
}

interface IXMLHTTPRequest2CallbackImpl {
    fun OnRedirect(pXHR: COpaquePointer?, pwszRedirectUrl: COpaquePointer?): Int
    fun OnHeadersAvailable(pXHR: COpaquePointer?, dwStatus: UInt, pwszStatus: COpaquePointer?): Int
    fun OnDataAvailable(pXHR: COpaquePointer?, pResponseStream: COpaquePointer?): Int
    fun OnResponseReceived(pXHR: COpaquePointer?, pResponseStream: COpaquePointer?): Int
    fun OnError(pXHR: COpaquePointer?, hrError: Int): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa44a9299u, 0xe321u, 0x40deu, 0x8866341b41669162uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa44a9299u, 0xe321u, 0x40deu, 0x8866341b41669162uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2CallbackImpl).OnRedirect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2CallbackImpl).OnHeadersAvailable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2CallbackImpl).OnDataAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest2CallbackImpl).OnResponseReceived(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXMLHTTPRequest2CallbackImpl).OnError(a0, a1) } },
            ))
        }
    }
}

private fun abiIXMLHTTPRequest3_13(self: COpaquePointer?, a0: UInt, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 13).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0.toInt(), address(a1), address(a2))

open class IXMLHTTPRequest3(ptr: COpaquePointer) : IXMLHTTPRequest2(ptr) {
    fun SetClientCertificate(cbClientCertificateHash: UInt, pbClientCertificateHash: CPointer<*>?, pwszPin: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest3_13(ptr, cbClientCertificateHash, pbClientCertificateHash, pwszPin))
    fun SetClientCertificate(cbClientCertificateHash: UInt, pbClientCertificateHash: CValuesRef<*>?, pwszPin: CValuesRef<*>?): Int = memScoped { SetClientCertificate(cbClientCertificateHash, pbClientCertificateHash?.getPointer(this), pwszPin?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1c9feeeu, 0x617u, 0x4f23u, 0x9d588961ea43567cuL)
    }
}

interface IXMLHTTPRequest3Impl : IXMLHTTPRequest2Impl {
    fun SetClientCertificate(cbClientCertificateHash: UInt, pbClientCertificateHash: COpaquePointer?, pwszPin: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xa1c9feeeu, 0x617u, 0x4f23u, 0x9d588961ea43567cuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xa1c9feeeu, 0x617u, 0x4f23u, 0x9d588961ea43567cuL), guidOf(0xe5d37dc0u, 0x552au, 0x4d52u, 0x9cc0a14d546fbd04uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer?, a3: COpaquePointer?, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3Impl).Open(a0, a1, a2, a3, a4, a5, a6) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: ULong -> implemented(self) { (it as IXMLHTTPRequest3Impl).Send(a0, a1) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3Impl).Abort() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3Impl).SetCookie(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3Impl).SetCustomResponseStream(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: ULong -> implemented(self) { (it as IXMLHTTPRequest3Impl).SetProperty(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3Impl).SetRequestHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3Impl).GetAllResponseHeaders(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: COpaquePointer?, a4: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3Impl).GetCookie(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3Impl).GetResponseHeader(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3Impl).SetClientCertificate(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIXMLHTTPRequest3Callback_8(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: UInt, a3: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long, Int, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), a2.toInt(), address(a3))

private fun abiIXMLHTTPRequest3Callback_9(self: COpaquePointer?, a0: CPointer<*>?, a1: UInt, a2: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long, Int, Long) -> Int>>()!!(address(self), address(a0), a1.toInt(), address(a2))

open class IXMLHTTPRequest3Callback(ptr: COpaquePointer) : IXMLHTTPRequest2Callback(ptr) {
    fun OnServerCertificateReceived(pXHR: CPointer<*>?, dwCertificateErrors: UInt, cServerCertificateChain: UInt, rgServerCertificateChain: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest3Callback_8(ptr, pXHR, dwCertificateErrors, cServerCertificateChain, rgServerCertificateChain))
    fun OnServerCertificateReceived(pXHR: CValuesRef<*>?, dwCertificateErrors: UInt, cServerCertificateChain: UInt, rgServerCertificateChain: CValuesRef<*>?): Int = memScoped { OnServerCertificateReceived(pXHR?.getPointer(this), dwCertificateErrors, cServerCertificateChain, rgServerCertificateChain?.getPointer(this)) }
    fun OnClientCertificateRequested(pXHR: CPointer<*>?, cIssuerList: UInt, rgpwszIssuerList: CPointer<*>?): Int = checkHresult(abiIXMLHTTPRequest3Callback_9(ptr, pXHR, cIssuerList, rgpwszIssuerList))
    fun OnClientCertificateRequested(pXHR: CValuesRef<*>?, cIssuerList: UInt, rgpwszIssuerList: CValuesRef<*>?): Int = memScoped { OnClientCertificateRequested(pXHR?.getPointer(this), cIssuerList, rgpwszIssuerList?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9e57830u, 0x8c6cu, 0x4a6fu, 0x9c1347772bb047bbuL)
    }
}

interface IXMLHTTPRequest3CallbackImpl : IXMLHTTPRequest2CallbackImpl {
    fun OnServerCertificateReceived(pXHR: COpaquePointer?, dwCertificateErrors: UInt, cServerCertificateChain: UInt, rgServerCertificateChain: COpaquePointer?): Int
    fun OnClientCertificateRequested(pXHR: COpaquePointer?, cIssuerList: UInt, rgpwszIssuerList: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0xb9e57830u, 0x8c6cu, 0x4a6fu, 0x9c1347772bb047bbuL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0xb9e57830u, 0x8c6cu, 0x4a6fu, 0x9c1347772bb047bbuL), guidOf(0xa44a9299u, 0xe321u, 0x40deu, 0x8866341b41669162uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3CallbackImpl).OnRedirect(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3CallbackImpl).OnHeadersAvailable(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3CallbackImpl).OnDataAvailable(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3CallbackImpl).OnResponseReceived(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: Int -> implemented(self) { (it as IXMLHTTPRequest3CallbackImpl).OnError(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: UInt, a3: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3CallbackImpl).OnServerCertificateReceived(a0, a1, a2, a3) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXMLHTTPRequest3CallbackImpl).OnClientCertificateRequested(a0, a1, a2) } },
            ))
        }
    }
}

private fun abiIXSLProcessor_7(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXSLProcessor_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXSLProcessor_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXSLProcessor_10(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 10).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXSLProcessor_11(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 11).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXSLProcessor_12(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 12).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXSLProcessor_13(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>): Int = memScoped { method(self, 13).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>())) }

private fun abiIXSLProcessor_14(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 14).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXSLProcessor_15(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 15).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXSLProcessor_16(self: COpaquePointer?): Int = method(self, 16).toCPointer<CFunction<(Long) -> Int>>()!!(address(self))

private fun abiIXSLProcessor_17(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 17).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXSLProcessor_18(self: COpaquePointer?, a0: CPointer<*>?, a1: CValue<windows.win32.system.variant.VARIANT>, a2: CPointer<*>?): Int = memScoped { method(self, 18).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), byValue(a1.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a2)) }

private fun abiIXSLProcessor_19(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 19).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXSLProcessor_20(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 20).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXSLProcessor(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun put_input(`var`: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXSLProcessor_7(ptr, `var`))
    fun get_input(pVar: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_8(ptr, pVar))
    fun get_input(pVar: CValuesRef<*>?): Int = memScoped { get_input(pVar?.getPointer(this)) }
    fun get_ownerTemplate(ppTemplate: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_9(ptr, ppTemplate))
    fun get_ownerTemplate(ppTemplate: CValuesRef<*>?): Int = memScoped { get_ownerTemplate(ppTemplate?.getPointer(this)) }
    fun setStartMode(mode: CPointer<*>?, namespaceURI: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_10(ptr, mode, namespaceURI))
    fun setStartMode(mode: CValuesRef<*>?, namespaceURI: CValuesRef<*>?): Int = memScoped { setStartMode(mode?.getPointer(this), namespaceURI?.getPointer(this)) }
    fun get_startMode(mode: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_11(ptr, mode))
    fun get_startMode(mode: CValuesRef<*>?): Int = memScoped { get_startMode(mode?.getPointer(this)) }
    fun get_startModeURI(namespaceURI: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_12(ptr, namespaceURI))
    fun get_startModeURI(namespaceURI: CValuesRef<*>?): Int = memScoped { get_startModeURI(namespaceURI?.getPointer(this)) }
    fun put_output(output: CValue<windows.win32.system.variant.VARIANT>): Int = checkHresult(abiIXSLProcessor_13(ptr, output))
    fun get_output(pOutput: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_14(ptr, pOutput))
    fun get_output(pOutput: CValuesRef<*>?): Int = memScoped { get_output(pOutput?.getPointer(this)) }
    fun transform(pDone: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_15(ptr, pDone))
    fun transform(pDone: CValuesRef<*>?): Int = memScoped { transform(pDone?.getPointer(this)) }
    fun reset(): Int = checkHresult(abiIXSLProcessor_16(ptr))
    fun get_readyState(pReadyState: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_17(ptr, pReadyState))
    fun get_readyState(pReadyState: CValuesRef<*>?): Int = memScoped { get_readyState(pReadyState?.getPointer(this)) }
    fun addParameter(baseName: CPointer<*>?, parameter: CValue<windows.win32.system.variant.VARIANT>, namespaceURI: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_18(ptr, baseName, parameter, namespaceURI))
    fun addParameter(baseName: CValuesRef<*>?, parameter: CValue<windows.win32.system.variant.VARIANT>, namespaceURI: CValuesRef<*>?): Int = memScoped { addParameter(baseName?.getPointer(this), parameter, namespaceURI?.getPointer(this)) }
    fun addObject(obj: CPointer<*>?, namespaceURI: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_19(ptr, obj, namespaceURI))
    fun addObject(obj: CValuesRef<*>?, namespaceURI: CValuesRef<*>?): Int = memScoped { addObject(obj?.getPointer(this), namespaceURI?.getPointer(this)) }
    fun get_stylesheet(stylesheet: CPointer<*>?): Int = checkHresult(abiIXSLProcessor_20(ptr, stylesheet))
    fun get_stylesheet(stylesheet: CValuesRef<*>?): Int = memScoped { get_stylesheet(stylesheet?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf92u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXSLProcessorImpl : windows.win32.system.com.IDispatchImpl {
    fun get_input(pVar: COpaquePointer?): Int
    fun get_ownerTemplate(ppTemplate: COpaquePointer?): Int
    fun setStartMode(mode: COpaquePointer?, namespaceURI: COpaquePointer?): Int
    fun get_startMode(mode: COpaquePointer?): Int
    fun get_startModeURI(namespaceURI: COpaquePointer?): Int
    fun get_output(pOutput: COpaquePointer?): Int
    fun transform(pDone: COpaquePointer?): Int
    fun reset(): Int
    fun get_readyState(pReadyState: COpaquePointer?): Int
    fun addObject(obj: COpaquePointer?, namespaceURI: COpaquePointer?): Int
    fun get_stylesheet(stylesheet: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf92u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf92u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).get_input(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).get_ownerTemplate(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).setStartMode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).get_startMode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).get_startModeURI(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).get_output(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).transform(a0) } },
                staticCFunction { self: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).reset() } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).get_readyState(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).addObject(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLProcessorImpl).get_stylesheet(a0) } },
            ))
        }
    }
}

private fun abiIXSLTemplate_7(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 7).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXSLTemplate_8(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 8).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

private fun abiIXSLTemplate_9(self: COpaquePointer?, a0: CPointer<*>?): Int = method(self, 9).toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(self), address(a0))

open class IXSLTemplate(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {
    fun putref_stylesheet(stylesheet: CPointer<*>?): Int = checkHresult(abiIXSLTemplate_7(ptr, stylesheet))
    fun putref_stylesheet(stylesheet: CValuesRef<*>?): Int = memScoped { putref_stylesheet(stylesheet?.getPointer(this)) }
    fun get_stylesheet(stylesheet: CPointer<*>?): Int = checkHresult(abiIXSLTemplate_8(ptr, stylesheet))
    fun get_stylesheet(stylesheet: CValuesRef<*>?): Int = memScoped { get_stylesheet(stylesheet?.getPointer(this)) }
    fun createProcessor(ppProcessor: CPointer<*>?): Int = checkHresult(abiIXSLTemplate_9(ptr, ppProcessor))
    fun createProcessor(ppProcessor: CValuesRef<*>?): Int = memScoped { createProcessor(ppProcessor?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf93u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)
    }
}

interface IXSLTemplateImpl : windows.win32.system.com.IDispatchImpl {
    fun putref_stylesheet(stylesheet: COpaquePointer?): Int
    fun get_stylesheet(stylesheet: COpaquePointer?): Int
    fun createProcessor(ppProcessor: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x2933bf93u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x2933bf93u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLTemplateImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXSLTemplateImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXSLTemplateImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXSLTemplateImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLTemplateImpl).putref_stylesheet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLTemplateImpl).get_stylesheet(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXSLTemplateImpl).createProcessor(a0) } },
            ))
        }
    }
}

private fun abiIXTLRuntime_43(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 43).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXTLRuntime_44(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 44).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXTLRuntime_45(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 45).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXTLRuntime_46(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 46).toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1), address(a2))

private fun abiIXTLRuntime_47(self: COpaquePointer?, a0: CPointer<*>?, a1: CPointer<*>?): Int = method(self, 47).toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(self), address(a0), address(a1))

private fun abiIXTLRuntime_48(self: COpaquePointer?, a0: Int, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 48).toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIXTLRuntime_49(self: COpaquePointer?, a0: Double, a1: CPointer<*>?, a2: CPointer<*>?): Int = method(self, 49).toCPointer<CFunction<(Long, Double, Long, Long) -> Int>>()!!(address(self), a0, address(a1), address(a2))

private fun abiIXTLRuntime_50(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 50).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

private fun abiIXTLRuntime_51(self: COpaquePointer?, a0: CValue<windows.win32.system.variant.VARIANT>, a1: CPointer<*>?, a2: CValue<windows.win32.system.variant.VARIANT>, a3: CPointer<*>?): Int = memScoped { method(self, 51).toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(self), byValue(a0.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a1), byValue(a2.getPointer(this), sizeOf<windows.win32.system.variant.VARIANT>()), address(a3)) }

open class IXTLRuntime(ptr: COpaquePointer) : IXMLDOMNode(ptr) {
    fun uniqueID(pNode: CPointer<*>?, pID: CPointer<*>?): Int = checkHresult(abiIXTLRuntime_43(ptr, pNode, pID))
    fun uniqueID(pNode: CValuesRef<*>?, pID: CValuesRef<*>?): Int = memScoped { uniqueID(pNode?.getPointer(this), pID?.getPointer(this)) }
    fun depth(pNode: CPointer<*>?, pDepth: CPointer<*>?): Int = checkHresult(abiIXTLRuntime_44(ptr, pNode, pDepth))
    fun depth(pNode: CValuesRef<*>?, pDepth: CValuesRef<*>?): Int = memScoped { depth(pNode?.getPointer(this), pDepth?.getPointer(this)) }
    fun childNumber(pNode: CPointer<*>?, pNumber: CPointer<*>?): Int = checkHresult(abiIXTLRuntime_45(ptr, pNode, pNumber))
    fun childNumber(pNode: CValuesRef<*>?, pNumber: CValuesRef<*>?): Int = memScoped { childNumber(pNode?.getPointer(this), pNumber?.getPointer(this)) }
    fun ancestorChildNumber(bstrNodeName: CPointer<*>?, pNode: CPointer<*>?, pNumber: CPointer<*>?): Int = checkHresult(abiIXTLRuntime_46(ptr, bstrNodeName, pNode, pNumber))
    fun ancestorChildNumber(bstrNodeName: CValuesRef<*>?, pNode: CValuesRef<*>?, pNumber: CValuesRef<*>?): Int = memScoped { ancestorChildNumber(bstrNodeName?.getPointer(this), pNode?.getPointer(this), pNumber?.getPointer(this)) }
    fun absoluteChildNumber(pNode: CPointer<*>?, pNumber: CPointer<*>?): Int = checkHresult(abiIXTLRuntime_47(ptr, pNode, pNumber))
    fun absoluteChildNumber(pNode: CValuesRef<*>?, pNumber: CValuesRef<*>?): Int = memScoped { absoluteChildNumber(pNode?.getPointer(this), pNumber?.getPointer(this)) }
    fun formatIndex(lIndex: Int, bstrFormat: CPointer<*>?, pbstrFormattedString: CPointer<*>?): Int = checkHresult(abiIXTLRuntime_48(ptr, lIndex, bstrFormat, pbstrFormattedString))
    fun formatIndex(lIndex: Int, bstrFormat: CValuesRef<*>?, pbstrFormattedString: CValuesRef<*>?): Int = memScoped { formatIndex(lIndex, bstrFormat?.getPointer(this), pbstrFormattedString?.getPointer(this)) }
    fun formatNumber(dblNumber: Double, bstrFormat: CPointer<*>?, pbstrFormattedString: CPointer<*>?): Int = checkHresult(abiIXTLRuntime_49(ptr, dblNumber, bstrFormat, pbstrFormattedString))
    fun formatNumber(dblNumber: Double, bstrFormat: CValuesRef<*>?, pbstrFormattedString: CValuesRef<*>?): Int = memScoped { formatNumber(dblNumber, bstrFormat?.getPointer(this), pbstrFormattedString?.getPointer(this)) }
    fun formatDate(varDate: CValue<windows.win32.system.variant.VARIANT>, bstrFormat: CPointer<*>?, varDestLocale: CValue<windows.win32.system.variant.VARIANT>, pbstrFormattedString: CPointer<*>?): Int = checkHresult(abiIXTLRuntime_50(ptr, varDate, bstrFormat, varDestLocale, pbstrFormattedString))
    fun formatDate(varDate: CValue<windows.win32.system.variant.VARIANT>, bstrFormat: CValuesRef<*>?, varDestLocale: CValue<windows.win32.system.variant.VARIANT>, pbstrFormattedString: CValuesRef<*>?): Int = memScoped { formatDate(varDate, bstrFormat?.getPointer(this), varDestLocale, pbstrFormattedString?.getPointer(this)) }
    fun formatTime(varTime: CValue<windows.win32.system.variant.VARIANT>, bstrFormat: CPointer<*>?, varDestLocale: CValue<windows.win32.system.variant.VARIANT>, pbstrFormattedString: CPointer<*>?): Int = checkHresult(abiIXTLRuntime_51(ptr, varTime, bstrFormat, varDestLocale, pbstrFormattedString))
    fun formatTime(varTime: CValue<windows.win32.system.variant.VARIANT>, bstrFormat: CValuesRef<*>?, varDestLocale: CValue<windows.win32.system.variant.VARIANT>, pbstrFormattedString: CValuesRef<*>?): Int = memScoped { formatTime(varTime, bstrFormat?.getPointer(this), varDestLocale, pbstrFormattedString?.getPointer(this)) }

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa425u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)
    }
}

interface IXTLRuntimeImpl : IXMLDOMNodeImpl {
    fun uniqueID(pNode: COpaquePointer?, pID: COpaquePointer?): Int
    fun depth(pNode: COpaquePointer?, pDepth: COpaquePointer?): Int
    fun childNumber(pNode: COpaquePointer?, pNumber: COpaquePointer?): Int
    fun ancestorChildNumber(bstrNodeName: COpaquePointer?, pNode: COpaquePointer?, pNumber: COpaquePointer?): Int
    fun absoluteChildNumber(pNode: COpaquePointer?, pNumber: COpaquePointer?): Int
    fun formatIndex(lIndex: Int, bstrFormat: COpaquePointer?, pbstrFormattedString: COpaquePointer?): Int
    fun formatNumber(dblNumber: Double, bstrFormat: COpaquePointer?, pbstrFormattedString: COpaquePointer?): Int

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa425u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3efaa425u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL), guidOf(0x2933bf80u, 0x7b36u, 0x11d2u, 0xb20e00c04f983e60uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_nodeName(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_nodeValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_nodeType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_parentNode(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_childNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_firstChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_lastChild(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_previousSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_nextSibling(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_attributes(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).replaceChild(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).removeChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).appendChild(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).hasChildNodes(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_ownerDocument(a0) } },
                staticCFunction { self: COpaquePointer?, a0: Short, a1: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).cloneNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_nodeTypeString(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).put_text(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_specified(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_definition(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_nodeTypedValue(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).put_dataType(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_xml(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).transformNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).selectNodes(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).selectSingleNode(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_parsed(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_namespaceURI(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_prefix(a0) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).get_baseName(a0) } },
                null,
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).uniqueID(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).depth(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).childNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).ancestorChildNumber(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).absoluteChildNumber(a0, a1) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).formatIndex(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: Double, a1: COpaquePointer?, a2: COpaquePointer? -> implemented(self) { (it as IXTLRuntimeImpl).formatNumber(a0, a1, a2) } },
                null,
                null,
            ))
        }
    }
}

val MXHTMLWriter60: CValue<GUID> get() = guidOf(0x88d96a10u, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

val MXNamespaceManager60: CValue<GUID> get() = guidOf(0x88d96a11u, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

val MXXMLWriter60: CValue<GUID> get() = guidOf(0x88d96a0fu, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

val SAXAttributes60: CValue<GUID> get() = guidOf(0x88d96a0eu, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

val SAXXMLReader60: CValue<GUID> get() = guidOf(0x88d96a0cu, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

typealias SCHEMACONTENTTYPE = Int

const val SCHEMACONTENTTYPE_EMPTY: Int = 0

const val SCHEMACONTENTTYPE_TEXTONLY: Int = 1

const val SCHEMACONTENTTYPE_ELEMENTONLY: Int = 2

const val SCHEMACONTENTTYPE_MIXED: Int = 3

typealias SCHEMADERIVATIONMETHOD = Int

const val SCHEMADERIVATIONMETHOD_EMPTY: Int = 0

const val SCHEMADERIVATIONMETHOD_SUBSTITUTION: Int = 1

const val SCHEMADERIVATIONMETHOD_EXTENSION: Int = 2

const val SCHEMADERIVATIONMETHOD_RESTRICTION: Int = 4

const val SCHEMADERIVATIONMETHOD_LIST: Int = 8

const val SCHEMADERIVATIONMETHOD_UNION: Int = 16

const val SCHEMADERIVATIONMETHOD_ALL: Int = 255

const val SCHEMADERIVATIONMETHOD_NONE: Int = 256

typealias SCHEMAPROCESSCONTENTS = Int

const val SCHEMAPROCESSCONTENTS_NONE: Int = 0

const val SCHEMAPROCESSCONTENTS_SKIP: Int = 1

const val SCHEMAPROCESSCONTENTS_LAX: Int = 2

const val SCHEMAPROCESSCONTENTS_STRICT: Int = 3

typealias SCHEMATYPEVARIETY = Int

const val SCHEMATYPEVARIETY_NONE: Int = -1

const val SCHEMATYPEVARIETY_ATOMIC: Int = 0

const val SCHEMATYPEVARIETY_LIST: Int = 1

const val SCHEMATYPEVARIETY_UNION: Int = 2

typealias SCHEMAUSE = Int

const val SCHEMAUSE_OPTIONAL: Int = 0

const val SCHEMAUSE_PROHIBITED: Int = 1

const val SCHEMAUSE_REQUIRED: Int = 2

typealias SCHEMAWHITESPACE = Int

const val SCHEMAWHITESPACE_NONE: Int = -1

const val SCHEMAWHITESPACE_PRESERVE: Int = 0

const val SCHEMAWHITESPACE_REPLACE: Int = 1

const val SCHEMAWHITESPACE_COLLAPSE: Int = 2

typealias SERVERXMLHTTP_OPTION = Int

const val SXH_OPTION_URL: Int = -1

const val SXH_OPTION_URL_CODEPAGE: Int = 0

const val SXH_OPTION_ESCAPE_PERCENT_IN_URL: Int = 1

const val SXH_OPTION_IGNORE_SERVER_SSL_CERT_ERROR_FLAGS: Int = 2

const val SXH_OPTION_SELECT_CLIENT_SSL_CERT: Int = 3

typealias SOMITEMTYPE = Int

const val SOMITEM_SCHEMA: Int = 4096

const val SOMITEM_ATTRIBUTE: Int = 4097

const val SOMITEM_ATTRIBUTEGROUP: Int = 4098

const val SOMITEM_NOTATION: Int = 4099

const val SOMITEM_ANNOTATION: Int = 4100

const val SOMITEM_IDENTITYCONSTRAINT: Int = 4352

const val SOMITEM_KEY: Int = 4353

const val SOMITEM_KEYREF: Int = 4354

const val SOMITEM_UNIQUE: Int = 4355

const val SOMITEM_ANYTYPE: Int = 8192

const val SOMITEM_DATATYPE: Int = 8448

const val SOMITEM_DATATYPE_ANYTYPE: Int = 8449

const val SOMITEM_DATATYPE_ANYURI: Int = 8450

const val SOMITEM_DATATYPE_BASE64BINARY: Int = 8451

const val SOMITEM_DATATYPE_BOOLEAN: Int = 8452

const val SOMITEM_DATATYPE_BYTE: Int = 8453

const val SOMITEM_DATATYPE_DATE: Int = 8454

const val SOMITEM_DATATYPE_DATETIME: Int = 8455

const val SOMITEM_DATATYPE_DAY: Int = 8456

const val SOMITEM_DATATYPE_DECIMAL: Int = 8457

const val SOMITEM_DATATYPE_DOUBLE: Int = 8458

const val SOMITEM_DATATYPE_DURATION: Int = 8459

const val SOMITEM_DATATYPE_ENTITIES: Int = 8460

const val SOMITEM_DATATYPE_ENTITY: Int = 8461

const val SOMITEM_DATATYPE_FLOAT: Int = 8462

const val SOMITEM_DATATYPE_HEXBINARY: Int = 8463

const val SOMITEM_DATATYPE_ID: Int = 8464

const val SOMITEM_DATATYPE_IDREF: Int = 8465

const val SOMITEM_DATATYPE_IDREFS: Int = 8466

const val SOMITEM_DATATYPE_INT: Int = 8467

const val SOMITEM_DATATYPE_INTEGER: Int = 8468

const val SOMITEM_DATATYPE_LANGUAGE: Int = 8469

const val SOMITEM_DATATYPE_LONG: Int = 8470

const val SOMITEM_DATATYPE_MONTH: Int = 8471

const val SOMITEM_DATATYPE_MONTHDAY: Int = 8472

const val SOMITEM_DATATYPE_NAME: Int = 8473

const val SOMITEM_DATATYPE_NCNAME: Int = 8474

const val SOMITEM_DATATYPE_NEGATIVEINTEGER: Int = 8475

const val SOMITEM_DATATYPE_NMTOKEN: Int = 8476

const val SOMITEM_DATATYPE_NMTOKENS: Int = 8477

const val SOMITEM_DATATYPE_NONNEGATIVEINTEGER: Int = 8478

const val SOMITEM_DATATYPE_NONPOSITIVEINTEGER: Int = 8479

const val SOMITEM_DATATYPE_NORMALIZEDSTRING: Int = 8480

const val SOMITEM_DATATYPE_NOTATION: Int = 8481

const val SOMITEM_DATATYPE_POSITIVEINTEGER: Int = 8482

const val SOMITEM_DATATYPE_QNAME: Int = 8483

const val SOMITEM_DATATYPE_SHORT: Int = 8484

const val SOMITEM_DATATYPE_STRING: Int = 8485

const val SOMITEM_DATATYPE_TIME: Int = 8486

const val SOMITEM_DATATYPE_TOKEN: Int = 8487

const val SOMITEM_DATATYPE_UNSIGNEDBYTE: Int = 8488

const val SOMITEM_DATATYPE_UNSIGNEDINT: Int = 8489

const val SOMITEM_DATATYPE_UNSIGNEDLONG: Int = 8490

const val SOMITEM_DATATYPE_UNSIGNEDSHORT: Int = 8491

const val SOMITEM_DATATYPE_YEAR: Int = 8492

const val SOMITEM_DATATYPE_YEARMONTH: Int = 8493

const val SOMITEM_DATATYPE_ANYSIMPLETYPE: Int = 8703

const val SOMITEM_SIMPLETYPE: Int = 8704

const val SOMITEM_COMPLEXTYPE: Int = 9216

const val SOMITEM_PARTICLE: Int = 16384

const val SOMITEM_ANY: Int = 16385

const val SOMITEM_ANYATTRIBUTE: Int = 16386

const val SOMITEM_ELEMENT: Int = 16387

const val SOMITEM_GROUP: Int = 16640

const val SOMITEM_ALL: Int = 16641

const val SOMITEM_CHOICE: Int = 16642

const val SOMITEM_SEQUENCE: Int = 16643

const val SOMITEM_EMPTYPARTICLE: Int = 16644

const val SOMITEM_NULL: Int = 2048

const val SOMITEM_NULL_TYPE: Int = 10240

const val SOMITEM_NULL_ANY: Int = 18433

const val SOMITEM_NULL_ANYATTRIBUTE: Int = 18434

const val SOMITEM_NULL_ELEMENT: Int = 18435

typealias SXH_PROXY_SETTING = Int

const val SXH_PROXY_SET_DEFAULT: Int = 0

const val SXH_PROXY_SET_PRECONFIG: Int = 0

const val SXH_PROXY_SET_DIRECT: Int = 1

const val SXH_PROXY_SET_PROXY: Int = 2

typealias SXH_SERVER_CERT_OPTION = Int

const val SXH_SERVER_CERT_IGNORE_UNKNOWN_CA: Int = 256

const val SXH_SERVER_CERT_IGNORE_WRONG_USAGE: Int = 512

const val SXH_SERVER_CERT_IGNORE_CERT_CN_INVALID: Int = 4096

const val SXH_SERVER_CERT_IGNORE_CERT_DATE_INVALID: Int = 8192

const val SXH_SERVER_CERT_IGNORE_ALL_SERVER_ERRORS: Int = 13056

val ServerXMLHTTP60: CValue<GUID> get() = guidOf(0x88d96a0bu, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

typealias XHR_AUTH = Int

const val XHR_AUTH_ALL: Int = 0

const val XHR_AUTH_NONE: Int = 1

const val XHR_AUTH_PROXY: Int = 2

class XHR_CERT(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(16, 8)

    var cbCert: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var pbCert: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
}

typealias XHR_CERT_ERROR_FLAG = UInt

const val XHR_CERT_ERROR_REVOCATION_FAILED: UInt = 0x800000u

const val XHR_CERT_ERROR_UNKNOWN_CA: UInt = 0x1000000u

const val XHR_CERT_ERROR_CERT_CN_INVALID: UInt = 0x2000000u

const val XHR_CERT_ERROR_CERT_DATE_INVALID: UInt = 0x4000000u

const val XHR_CERT_ERROR_ALL_SERVER_ERRORS: UInt = 0x7800000u

typealias XHR_CERT_IGNORE_FLAG = UInt

const val XHR_CERT_IGNORE_REVOCATION_FAILED: UInt = 0x80u

const val XHR_CERT_IGNORE_UNKNOWN_CA: UInt = 0x100u

const val XHR_CERT_IGNORE_CERT_CN_INVALID: UInt = 0x1000u

const val XHR_CERT_IGNORE_CERT_DATE_INVALID: UInt = 0x2000u

const val XHR_CERT_IGNORE_ALL_SERVER_ERRORS: UInt = 0x3180u

class XHR_COOKIE(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var pwszUrl: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(0L).value
        set(value) {
            memberAt<COpaquePointerVar>(0L).value = value
        }
    var pwszName: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var pwszValue: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(16L).value
        set(value) {
            memberAt<COpaquePointerVar>(16L).value = value
        }
    var pwszP3PPolicy: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    val ftExpires: platform.windows.FILETIME get() = memberAt(32L)
    var dwFlags: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
}

typealias XHR_COOKIE_FLAG = Int

const val XHR_COOKIE_IS_SECURE: Int = 1

const val XHR_COOKIE_IS_SESSION: Int = 2

const val XHR_COOKIE_THIRD_PARTY: Int = 16

const val XHR_COOKIE_PROMPT_REQUIRED: Int = 32

const val XHR_COOKIE_EVALUATE_P3P: Int = 64

const val XHR_COOKIE_APPLY_P3P: Int = 128

const val XHR_COOKIE_P3P_ENABLED: Int = 256

const val XHR_COOKIE_IS_RESTRICTED: Int = 512

const val XHR_COOKIE_IE6: Int = 1024

const val XHR_COOKIE_IS_LEGACY: Int = 2048

const val XHR_COOKIE_NON_SCRIPT: Int = 4096

const val XHR_COOKIE_HTTPONLY: Int = 8192

typealias XHR_COOKIE_STATE = Int

const val XHR_COOKIE_STATE_UNKNOWN: Int = 0

const val XHR_COOKIE_STATE_ACCEPT: Int = 1

const val XHR_COOKIE_STATE_PROMPT: Int = 2

const val XHR_COOKIE_STATE_LEASH: Int = 3

const val XHR_COOKIE_STATE_DOWNGRADE: Int = 4

const val XHR_COOKIE_STATE_REJECT: Int = 5

typealias XHR_CRED_PROMPT = Int

const val XHR_CRED_PROMPT_ALL: Int = 0

const val XHR_CRED_PROMPT_NONE: Int = 1

const val XHR_CRED_PROMPT_PROXY: Int = 2

typealias XHR_PROPERTY = Int

const val XHR_PROP_NO_CRED_PROMPT: Int = 0

const val XHR_PROP_NO_AUTH: Int = 1

const val XHR_PROP_TIMEOUT: Int = 2

const val XHR_PROP_NO_DEFAULT_HEADERS: Int = 3

const val XHR_PROP_REPORT_REDIRECT_STATUS: Int = 4

const val XHR_PROP_NO_CACHE: Int = 5

const val XHR_PROP_EXTENDED_ERROR: Int = 6

const val XHR_PROP_QUERY_STRING_UTF8: Int = 7

const val XHR_PROP_IGNORE_CERT_ERRORS: Int = 8

const val XHR_PROP_ONDATA_THRESHOLD: Int = 9

const val XHR_PROP_SET_ENTERPRISEID: Int = 10

const val XHR_PROP_MAX_CONNECTIONS: Int = 11

open class XMLDOMDocumentEvents(ptr: COpaquePointer) : windows.win32.system.com.IDispatch(ptr) {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa427u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)
    }
}

interface XMLDOMDocumentEventsImpl : windows.win32.system.com.IDispatchImpl {

    companion object {
        val IID: CValue<GUID> get() = guidOf(0x3efaa427u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL)

        val face: ComFace by lazy {
            comFace(listOf(guidOf(0x3efaa427u, 0x272fu, 0x11d2u, 0x836f0000f87a7782uL), guidOf(0x20400u, 0x0u, 0x0u, 0xc000000000000046uL)), listOf(
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer? -> implemented(self) { (it as XMLDOMDocumentEventsImpl).GetTypeInfoCount(a0) } },
                staticCFunction { self: COpaquePointer?, a0: UInt, a1: UInt, a2: COpaquePointer? -> implemented(self) { (it as XMLDOMDocumentEventsImpl).GetTypeInfo(a0, a1, a2) } },
                staticCFunction { self: COpaquePointer?, a0: COpaquePointer?, a1: COpaquePointer?, a2: UInt, a3: UInt, a4: COpaquePointer? -> implemented(self) { (it as XMLDOMDocumentEventsImpl).GetIDsOfNames(a0, a1, a2, a3, a4) } },
                staticCFunction { self: COpaquePointer?, a0: Int, a1: COpaquePointer?, a2: UInt, a3: UShort, a4: COpaquePointer?, a5: COpaquePointer?, a6: COpaquePointer?, a7: COpaquePointer? -> implemented(self) { (it as XMLDOMDocumentEventsImpl).Invoke(a0, a1, a2, a3, a4, a5, a6, a7) } },
            ))
        }
    }
}

val XMLDSOControl: CValue<GUID> get() = guidOf(0x550dda30u, 0x541u, 0x11d2u, 0x9ca90060b0ec3d39uL)

val XMLDocument: CValue<GUID> get() = guidOf(0xcfc399afu, 0xd876u, 0x11d0u, 0x9c1000c04fc99c8euL)

typealias XMLELEM_TYPE = Int

const val XMLELEMTYPE_ELEMENT: Int = 0

const val XMLELEMTYPE_TEXT: Int = 1

const val XMLELEMTYPE_COMMENT: Int = 2

const val XMLELEMTYPE_DOCUMENT: Int = 3

const val XMLELEMTYPE_DTD: Int = 4

const val XMLELEMTYPE_PI: Int = 5

const val XMLELEMTYPE_OTHER: Int = 6

val XMLHTTP60: CValue<GUID> get() = guidOf(0x88d96a0au, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

val XMLHTTPRequest: CValue<GUID> get() = guidOf(0xed8c108eu, 0x4349u, 0x11d2u, 0x91a400c04f7969e8uL)

val XMLSchemaCache60: CValue<GUID> get() = guidOf(0x88d96a07u, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

class XML_ERROR(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(48, 8)

    var _nLine: UInt
        get() = memberAt<UIntVar>(0L).value
        set(value) {
            memberAt<UIntVar>(0L).value = value
        }
    var _pchBuf: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(8L).value
        set(value) {
            memberAt<COpaquePointerVar>(8L).value = value
        }
    var _cchBuf: UInt
        get() = memberAt<UIntVar>(16L).value
        set(value) {
            memberAt<UIntVar>(16L).value = value
        }
    var _ich: UInt
        get() = memberAt<UIntVar>(20L).value
        set(value) {
            memberAt<UIntVar>(20L).value = value
        }
    var _pszFound: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(24L).value
        set(value) {
            memberAt<COpaquePointerVar>(24L).value = value
        }
    var _pszExpected: COpaquePointer?
        get() = memberAt<COpaquePointerVar>(32L).value
        set(value) {
            memberAt<COpaquePointerVar>(32L).value = value
        }
    var _reserved1: UInt
        get() = memberAt<UIntVar>(40L).value
        set(value) {
            memberAt<UIntVar>(40L).value = value
        }
    var _reserved2: UInt
        get() = memberAt<UIntVar>(44L).value
        set(value) {
            memberAt<UIntVar>(44L).value = value
        }
}

val XSLTemplate60: CValue<GUID> get() = guidOf(0x88d96a08u, 0xf192u, 0x11d4u, 0xa65f0040963251e5uL)

class __msxml6_ReferenceRemainingTypes__(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(88, 4)

    var __tagDomNodeType__: Int
        get() = memberAt<IntVar>(0L).value
        set(value) {
            memberAt<IntVar>(0L).value = value
        }
    var __domNodeType__: Int
        get() = memberAt<IntVar>(4L).value
        set(value) {
            memberAt<IntVar>(4L).value = value
        }
    var __serverXmlHttpOptionEnum__: Int
        get() = memberAt<IntVar>(8L).value
        set(value) {
            memberAt<IntVar>(8L).value = value
        }
    var __serverXmlHttpOption__: Int
        get() = memberAt<IntVar>(12L).value
        set(value) {
            memberAt<IntVar>(12L).value = value
        }
    var __serverCertOptionEnum__: Int
        get() = memberAt<IntVar>(16L).value
        set(value) {
            memberAt<IntVar>(16L).value = value
        }
    var __serverCertOption__: Int
        get() = memberAt<IntVar>(20L).value
        set(value) {
            memberAt<IntVar>(20L).value = value
        }
    var __proxySettingEnum__: Int
        get() = memberAt<IntVar>(24L).value
        set(value) {
            memberAt<IntVar>(24L).value = value
        }
    var __proxySetting__: Int
        get() = memberAt<IntVar>(28L).value
        set(value) {
            memberAt<IntVar>(28L).value = value
        }
    var __somItemTypeEnum__: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var __somItemType__: Int
        get() = memberAt<IntVar>(36L).value
        set(value) {
            memberAt<IntVar>(36L).value = value
        }
    var __schemaUseEnum__: Int
        get() = memberAt<IntVar>(40L).value
        set(value) {
            memberAt<IntVar>(40L).value = value
        }
    var __schemaUse__: Int
        get() = memberAt<IntVar>(44L).value
        set(value) {
            memberAt<IntVar>(44L).value = value
        }
    var __schemaDerivationMethodEnum__: Int
        get() = memberAt<IntVar>(48L).value
        set(value) {
            memberAt<IntVar>(48L).value = value
        }
    var __schemaDerivationMethod__: Int
        get() = memberAt<IntVar>(52L).value
        set(value) {
            memberAt<IntVar>(52L).value = value
        }
    var __schemaContentTypeEnum__: Int
        get() = memberAt<IntVar>(56L).value
        set(value) {
            memberAt<IntVar>(56L).value = value
        }
    var __schemaContentType__: Int
        get() = memberAt<IntVar>(60L).value
        set(value) {
            memberAt<IntVar>(60L).value = value
        }
    var __schemaProcessContentsEnum__: Int
        get() = memberAt<IntVar>(64L).value
        set(value) {
            memberAt<IntVar>(64L).value = value
        }
    var __schemaProcessContents__: Int
        get() = memberAt<IntVar>(68L).value
        set(value) {
            memberAt<IntVar>(68L).value = value
        }
    var __schemaWhitespaceEnum__: Int
        get() = memberAt<IntVar>(72L).value
        set(value) {
            memberAt<IntVar>(72L).value = value
        }
    var __schemaWhitespace__: Int
        get() = memberAt<IntVar>(76L).value
        set(value) {
            memberAt<IntVar>(76L).value = value
        }
    var __schemaTypeVarietyEnum__: Int
        get() = memberAt<IntVar>(80L).value
        set(value) {
            memberAt<IntVar>(80L).value = value
        }
    var __schemaTypeVariety__: Int
        get() = memberAt<IntVar>(84L).value
        set(value) {
            memberAt<IntVar>(84L).value = value
        }
}

