@file:OptIn(ExperimentalForeignApi::class)
@file:Suppress("DEPRECATION")

package windows.win32.system.hostcomputenetwork

import kotlinx.cinterop.*
import windows.runtime.*

private val procs = LongArray(43)

fun HcnEnumerateNetworks(Query: CPointer<*>?, Networks: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 0, "computenetwork.dll", "HcnEnumerateNetworks").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Query), address(Networks), address(ErrorRecord))

fun HcnEnumerateNetworks(Query: CValuesRef<*>?, Networks: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnEnumerateNetworks(Query?.getPointer(this), Networks?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnCreateNetwork(Id: CPointer<*>?, Settings: CPointer<*>?, Network: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 1, "computenetwork.dll", "HcnCreateNetwork").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Id), address(Settings), address(Network), address(ErrorRecord))

fun HcnCreateNetwork(Id: CValuesRef<*>?, Settings: CValuesRef<*>?, Network: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnCreateNetwork(Id?.getPointer(this), Settings?.getPointer(this), Network?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnOpenNetwork(Id: CPointer<*>?, Network: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 2, "computenetwork.dll", "HcnOpenNetwork").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Id), address(Network), address(ErrorRecord))

fun HcnOpenNetwork(Id: CValuesRef<*>?, Network: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnOpenNetwork(Id?.getPointer(this), Network?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnModifyNetwork(Network: CPointer<*>?, Settings: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 3, "computenetwork.dll", "HcnModifyNetwork").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Network), address(Settings), address(ErrorRecord))

fun HcnModifyNetwork(Network: CValuesRef<*>?, Settings: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnModifyNetwork(Network?.getPointer(this), Settings?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnQueryNetworkProperties(Network: CPointer<*>?, Query: CPointer<*>?, Properties: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 4, "computenetwork.dll", "HcnQueryNetworkProperties").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Network), address(Query), address(Properties), address(ErrorRecord))

fun HcnQueryNetworkProperties(Network: CValuesRef<*>?, Query: CValuesRef<*>?, Properties: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnQueryNetworkProperties(Network?.getPointer(this), Query?.getPointer(this), Properties?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnDeleteNetwork(Id: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 5, "computenetwork.dll", "HcnDeleteNetwork").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Id), address(ErrorRecord))

fun HcnDeleteNetwork(Id: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnDeleteNetwork(Id?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnCloseNetwork(Network: CPointer<*>?): Int = proc(procs, 6, "computenetwork.dll", "HcnCloseNetwork").toCPointer<CFunction<(Long) -> Int>>()!!(address(Network))

fun HcnCloseNetwork(Network: CValuesRef<*>?): Int = memScoped { HcnCloseNetwork(Network?.getPointer(this)) }

fun HcnEnumerateNamespaces(Query: CPointer<*>?, Namespaces: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 7, "computenetwork.dll", "HcnEnumerateNamespaces").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Query), address(Namespaces), address(ErrorRecord))

fun HcnEnumerateNamespaces(Query: CValuesRef<*>?, Namespaces: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnEnumerateNamespaces(Query?.getPointer(this), Namespaces?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnCreateNamespace(Id: CPointer<*>?, Settings: CPointer<*>?, Namespace: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 8, "computenetwork.dll", "HcnCreateNamespace").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Id), address(Settings), address(Namespace), address(ErrorRecord))

fun HcnCreateNamespace(Id: CValuesRef<*>?, Settings: CValuesRef<*>?, Namespace: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnCreateNamespace(Id?.getPointer(this), Settings?.getPointer(this), Namespace?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnOpenNamespace(Id: CPointer<*>?, Namespace: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 9, "computenetwork.dll", "HcnOpenNamespace").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Id), address(Namespace), address(ErrorRecord))

fun HcnOpenNamespace(Id: CValuesRef<*>?, Namespace: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnOpenNamespace(Id?.getPointer(this), Namespace?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnModifyNamespace(Namespace: CPointer<*>?, Settings: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 10, "computenetwork.dll", "HcnModifyNamespace").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Namespace), address(Settings), address(ErrorRecord))

fun HcnModifyNamespace(Namespace: CValuesRef<*>?, Settings: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnModifyNamespace(Namespace?.getPointer(this), Settings?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnQueryNamespaceProperties(Namespace: CPointer<*>?, Query: CPointer<*>?, Properties: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 11, "computenetwork.dll", "HcnQueryNamespaceProperties").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Namespace), address(Query), address(Properties), address(ErrorRecord))

fun HcnQueryNamespaceProperties(Namespace: CValuesRef<*>?, Query: CValuesRef<*>?, Properties: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnQueryNamespaceProperties(Namespace?.getPointer(this), Query?.getPointer(this), Properties?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnDeleteNamespace(Id: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 12, "computenetwork.dll", "HcnDeleteNamespace").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Id), address(ErrorRecord))

fun HcnDeleteNamespace(Id: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnDeleteNamespace(Id?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnCloseNamespace(Namespace: CPointer<*>?): Int = proc(procs, 13, "computenetwork.dll", "HcnCloseNamespace").toCPointer<CFunction<(Long) -> Int>>()!!(address(Namespace))

fun HcnCloseNamespace(Namespace: CValuesRef<*>?): Int = memScoped { HcnCloseNamespace(Namespace?.getPointer(this)) }

fun HcnEnumerateEndpoints(Query: CPointer<*>?, Endpoints: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 14, "computenetwork.dll", "HcnEnumerateEndpoints").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Query), address(Endpoints), address(ErrorRecord))

fun HcnEnumerateEndpoints(Query: CValuesRef<*>?, Endpoints: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnEnumerateEndpoints(Query?.getPointer(this), Endpoints?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnCreateEndpoint(Network: CPointer<*>?, Id: CPointer<*>?, Settings: CPointer<*>?, Endpoint: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 15, "computenetwork.dll", "HcnCreateEndpoint").toCPointer<CFunction<(Long, Long, Long, Long, Long) -> Int>>()!!(address(Network), address(Id), address(Settings), address(Endpoint), address(ErrorRecord))

fun HcnCreateEndpoint(Network: CValuesRef<*>?, Id: CValuesRef<*>?, Settings: CValuesRef<*>?, Endpoint: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnCreateEndpoint(Network?.getPointer(this), Id?.getPointer(this), Settings?.getPointer(this), Endpoint?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnOpenEndpoint(Id: CPointer<*>?, Endpoint: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 16, "computenetwork.dll", "HcnOpenEndpoint").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Id), address(Endpoint), address(ErrorRecord))

fun HcnOpenEndpoint(Id: CValuesRef<*>?, Endpoint: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnOpenEndpoint(Id?.getPointer(this), Endpoint?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnModifyEndpoint(Endpoint: CPointer<*>?, Settings: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 17, "computenetwork.dll", "HcnModifyEndpoint").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Endpoint), address(Settings), address(ErrorRecord))

fun HcnModifyEndpoint(Endpoint: CValuesRef<*>?, Settings: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnModifyEndpoint(Endpoint?.getPointer(this), Settings?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnQueryEndpointProperties(Endpoint: CPointer<*>?, Query: CPointer<*>?, Properties: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 18, "computenetwork.dll", "HcnQueryEndpointProperties").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Endpoint), address(Query), address(Properties), address(ErrorRecord))

fun HcnQueryEndpointProperties(Endpoint: CValuesRef<*>?, Query: CValuesRef<*>?, Properties: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnQueryEndpointProperties(Endpoint?.getPointer(this), Query?.getPointer(this), Properties?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnDeleteEndpoint(Id: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 19, "computenetwork.dll", "HcnDeleteEndpoint").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Id), address(ErrorRecord))

fun HcnDeleteEndpoint(Id: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnDeleteEndpoint(Id?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnCloseEndpoint(Endpoint: CPointer<*>?): Int = proc(procs, 20, "computenetwork.dll", "HcnCloseEndpoint").toCPointer<CFunction<(Long) -> Int>>()!!(address(Endpoint))

fun HcnCloseEndpoint(Endpoint: CValuesRef<*>?): Int = memScoped { HcnCloseEndpoint(Endpoint?.getPointer(this)) }

fun HcnEnumerateLoadBalancers(Query: CPointer<*>?, LoadBalancer: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 21, "computenetwork.dll", "HcnEnumerateLoadBalancers").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Query), address(LoadBalancer), address(ErrorRecord))

fun HcnEnumerateLoadBalancers(Query: CValuesRef<*>?, LoadBalancer: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnEnumerateLoadBalancers(Query?.getPointer(this), LoadBalancer?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnCreateLoadBalancer(Id: CPointer<*>?, Settings: CPointer<*>?, LoadBalancer: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 22, "computenetwork.dll", "HcnCreateLoadBalancer").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Id), address(Settings), address(LoadBalancer), address(ErrorRecord))

fun HcnCreateLoadBalancer(Id: CValuesRef<*>?, Settings: CValuesRef<*>?, LoadBalancer: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnCreateLoadBalancer(Id?.getPointer(this), Settings?.getPointer(this), LoadBalancer?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnOpenLoadBalancer(Id: CPointer<*>?, LoadBalancer: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 23, "computenetwork.dll", "HcnOpenLoadBalancer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Id), address(LoadBalancer), address(ErrorRecord))

fun HcnOpenLoadBalancer(Id: CValuesRef<*>?, LoadBalancer: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnOpenLoadBalancer(Id?.getPointer(this), LoadBalancer?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnModifyLoadBalancer(LoadBalancer: CPointer<*>?, Settings: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 24, "computenetwork.dll", "HcnModifyLoadBalancer").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(LoadBalancer), address(Settings), address(ErrorRecord))

fun HcnModifyLoadBalancer(LoadBalancer: CValuesRef<*>?, Settings: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnModifyLoadBalancer(LoadBalancer?.getPointer(this), Settings?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnQueryLoadBalancerProperties(LoadBalancer: CPointer<*>?, Query: CPointer<*>?, Properties: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 25, "computenetwork.dll", "HcnQueryLoadBalancerProperties").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(LoadBalancer), address(Query), address(Properties), address(ErrorRecord))

fun HcnQueryLoadBalancerProperties(LoadBalancer: CValuesRef<*>?, Query: CValuesRef<*>?, Properties: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnQueryLoadBalancerProperties(LoadBalancer?.getPointer(this), Query?.getPointer(this), Properties?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnDeleteLoadBalancer(Id: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 26, "computenetwork.dll", "HcnDeleteLoadBalancer").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Id), address(ErrorRecord))

fun HcnDeleteLoadBalancer(Id: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnDeleteLoadBalancer(Id?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnCloseLoadBalancer(LoadBalancer: CPointer<*>?): Int = proc(procs, 27, "computenetwork.dll", "HcnCloseLoadBalancer").toCPointer<CFunction<(Long) -> Int>>()!!(address(LoadBalancer))

fun HcnCloseLoadBalancer(LoadBalancer: CValuesRef<*>?): Int = memScoped { HcnCloseLoadBalancer(LoadBalancer?.getPointer(this)) }

fun HcnRegisterServiceCallback(Callback: CPointer<*>?, Context: CPointer<*>?, CallbackHandle: CPointer<*>?): Int = proc(procs, 28, "computenetwork.dll", "HcnRegisterServiceCallback").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(Callback), address(Context), address(CallbackHandle))

fun HcnRegisterServiceCallback(Callback: CValuesRef<*>?, Context: CValuesRef<*>?, CallbackHandle: CValuesRef<*>?): Int = memScoped { HcnRegisterServiceCallback(Callback?.getPointer(this), Context?.getPointer(this), CallbackHandle?.getPointer(this)) }

fun HcnUnregisterServiceCallback(CallbackHandle: CPointer<*>?): Int = proc(procs, 29, "computenetwork.dll", "HcnUnregisterServiceCallback").toCPointer<CFunction<(Long) -> Int>>()!!(address(CallbackHandle))

fun HcnUnregisterServiceCallback(CallbackHandle: CValuesRef<*>?): Int = memScoped { HcnUnregisterServiceCallback(CallbackHandle?.getPointer(this)) }

fun HcnRegisterGuestNetworkServiceCallback(GuestNetworkService: CPointer<*>?, Callback: CPointer<*>?, Context: CPointer<*>?, CallbackHandle: CPointer<*>?): Int = proc(procs, 30, "computenetwork.dll", "HcnRegisterGuestNetworkServiceCallback").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(GuestNetworkService), address(Callback), address(Context), address(CallbackHandle))

fun HcnRegisterGuestNetworkServiceCallback(GuestNetworkService: CValuesRef<*>?, Callback: CValuesRef<*>?, Context: CValuesRef<*>?, CallbackHandle: CValuesRef<*>?): Int = memScoped { HcnRegisterGuestNetworkServiceCallback(GuestNetworkService?.getPointer(this), Callback?.getPointer(this), Context?.getPointer(this), CallbackHandle?.getPointer(this)) }

fun HcnUnregisterGuestNetworkServiceCallback(CallbackHandle: CPointer<*>?): Int = proc(procs, 31, "computenetwork.dll", "HcnUnregisterGuestNetworkServiceCallback").toCPointer<CFunction<(Long) -> Int>>()!!(address(CallbackHandle))

fun HcnUnregisterGuestNetworkServiceCallback(CallbackHandle: CValuesRef<*>?): Int = memScoped { HcnUnregisterGuestNetworkServiceCallback(CallbackHandle?.getPointer(this)) }

fun HcnCreateGuestNetworkService(Id: CPointer<*>?, Settings: CPointer<*>?, GuestNetworkService: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 32, "computenetwork.dll", "HcnCreateGuestNetworkService").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Id), address(Settings), address(GuestNetworkService), address(ErrorRecord))

fun HcnCreateGuestNetworkService(Id: CValuesRef<*>?, Settings: CValuesRef<*>?, GuestNetworkService: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnCreateGuestNetworkService(Id?.getPointer(this), Settings?.getPointer(this), GuestNetworkService?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnCloseGuestNetworkService(GuestNetworkService: CPointer<*>?): Int = proc(procs, 33, "computenetwork.dll", "HcnCloseGuestNetworkService").toCPointer<CFunction<(Long) -> Int>>()!!(address(GuestNetworkService))

fun HcnCloseGuestNetworkService(GuestNetworkService: CValuesRef<*>?): Int = memScoped { HcnCloseGuestNetworkService(GuestNetworkService?.getPointer(this)) }

fun HcnModifyGuestNetworkService(GuestNetworkService: CPointer<*>?, Settings: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 34, "computenetwork.dll", "HcnModifyGuestNetworkService").toCPointer<CFunction<(Long, Long, Long) -> Int>>()!!(address(GuestNetworkService), address(Settings), address(ErrorRecord))

fun HcnModifyGuestNetworkService(GuestNetworkService: CValuesRef<*>?, Settings: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnModifyGuestNetworkService(GuestNetworkService?.getPointer(this), Settings?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnDeleteGuestNetworkService(Id: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 35, "computenetwork.dll", "HcnDeleteGuestNetworkService").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(Id), address(ErrorRecord))

fun HcnDeleteGuestNetworkService(Id: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnDeleteGuestNetworkService(Id?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnReserveGuestNetworkServicePort(GuestNetworkService: CPointer<*>?, Protocol: Int, Access: Int, Port: UShort, PortReservationHandle: CPointer<*>?): Int = proc(procs, 36, "computenetwork.dll", "HcnReserveGuestNetworkServicePort").toCPointer<CFunction<(Long, Int, Int, Int, Long) -> Int>>()!!(address(GuestNetworkService), Protocol, Access, Port.toInt(), address(PortReservationHandle))

fun HcnReserveGuestNetworkServicePort(GuestNetworkService: CValuesRef<*>?, Protocol: Int, Access: Int, Port: UShort, PortReservationHandle: CValuesRef<*>?): Int = memScoped { HcnReserveGuestNetworkServicePort(GuestNetworkService?.getPointer(this), Protocol, Access, Port, PortReservationHandle?.getPointer(this)) }

fun HcnReserveGuestNetworkServicePortRange(GuestNetworkService: CPointer<*>?, PortCount: UShort, PortRangeReservation: CPointer<*>?, PortReservationHandle: CPointer<*>?): Int = proc(procs, 37, "computenetwork.dll", "HcnReserveGuestNetworkServicePortRange").toCPointer<CFunction<(Long, Int, Long, Long) -> Int>>()!!(address(GuestNetworkService), PortCount.toInt(), address(PortRangeReservation), address(PortReservationHandle))

fun HcnReserveGuestNetworkServicePortRange(GuestNetworkService: CValuesRef<*>?, PortCount: UShort, PortRangeReservation: CValuesRef<*>?, PortReservationHandle: CValuesRef<*>?): Int = memScoped { HcnReserveGuestNetworkServicePortRange(GuestNetworkService?.getPointer(this), PortCount, PortRangeReservation?.getPointer(this), PortReservationHandle?.getPointer(this)) }

fun HcnReleaseGuestNetworkServicePortReservationHandle(PortReservationHandle: CPointer<*>?): Int = proc(procs, 38, "computenetwork.dll", "HcnReleaseGuestNetworkServicePortReservationHandle").toCPointer<CFunction<(Long) -> Int>>()!!(address(PortReservationHandle))

fun HcnReleaseGuestNetworkServicePortReservationHandle(PortReservationHandle: CValuesRef<*>?): Int = memScoped { HcnReleaseGuestNetworkServicePortReservationHandle(PortReservationHandle?.getPointer(this)) }

fun HcnEnumerateGuestNetworkPortReservations(ReturnCount: CPointer<*>?, PortEntries: CPointer<*>?): Int = proc(procs, 39, "computenetwork.dll", "HcnEnumerateGuestNetworkPortReservations").toCPointer<CFunction<(Long, Long) -> Int>>()!!(address(ReturnCount), address(PortEntries))

fun HcnEnumerateGuestNetworkPortReservations(ReturnCount: CValuesRef<*>?, PortEntries: CValuesRef<*>?): Int = memScoped { HcnEnumerateGuestNetworkPortReservations(ReturnCount?.getPointer(this), PortEntries?.getPointer(this)) }

fun HcnFreeGuestNetworkPortReservations(PortEntries: CPointer<*>?): Unit = proc(procs, 40, "computenetwork.dll", "HcnFreeGuestNetworkPortReservations").toCPointer<CFunction<(Long) -> Unit>>()!!(address(PortEntries))

fun HcnFreeGuestNetworkPortReservations(PortEntries: CValuesRef<*>?): Unit = memScoped { HcnFreeGuestNetworkPortReservations(PortEntries?.getPointer(this)) }

fun HcnQueryEndpointStats(Endpoint: CPointer<*>?, Query: CPointer<*>?, Stats: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 41, "computenetwork.dll", "HcnQueryEndpointStats").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Endpoint), address(Query), address(Stats), address(ErrorRecord))

fun HcnQueryEndpointStats(Endpoint: CValuesRef<*>?, Query: CValuesRef<*>?, Stats: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnQueryEndpointStats(Endpoint?.getPointer(this), Query?.getPointer(this), Stats?.getPointer(this), ErrorRecord?.getPointer(this)) }

fun HcnQueryEndpointAddresses(Endpoint: CPointer<*>?, Query: CPointer<*>?, Addresses: CPointer<*>?, ErrorRecord: CPointer<*>?): Int = proc(procs, 42, "computenetwork.dll", "HcnQueryEndpointAddresses").toCPointer<CFunction<(Long, Long, Long, Long) -> Int>>()!!(address(Endpoint), address(Query), address(Addresses), address(ErrorRecord))

fun HcnQueryEndpointAddresses(Endpoint: CValuesRef<*>?, Query: CValuesRef<*>?, Addresses: CValuesRef<*>?, ErrorRecord: CValuesRef<*>?): Int = memScoped { HcnQueryEndpointAddresses(Endpoint?.getPointer(this), Query?.getPointer(this), Addresses?.getPointer(this), ErrorRecord?.getPointer(this)) }

typealias HCN_NOTIFICATIONS = Int

const val HcnNotificationInvalid: Int = 0

const val HcnNotificationNetworkPreCreate: Int = 1

const val HcnNotificationNetworkCreate: Int = 2

const val HcnNotificationNetworkPreDelete: Int = 3

const val HcnNotificationNetworkDelete: Int = 4

const val HcnNotificationNamespaceCreate: Int = 5

const val HcnNotificationNamespaceDelete: Int = 6

const val HcnNotificationGuestNetworkServiceCreate: Int = 7

const val HcnNotificationGuestNetworkServiceDelete: Int = 8

const val HcnNotificationNetworkEndpointAttached: Int = 9

const val HcnNotificationNetworkEndpointDetached: Int = 16

const val HcnNotificationGuestNetworkServiceStateChanged: Int = 17

const val HcnNotificationGuestNetworkServiceInterfaceStateChanged: Int = 18

const val HcnNotificationServiceDisconnect: Int = 16777216

const val HcnNotificationFlagsReserved: Int = -268435456

typealias HCN_PORT_ACCESS = Int

const val HCN_PORT_ACCESS_EXCLUSIVE: Int = 1

const val HCN_PORT_ACCESS_SHARED: Int = 2

typealias HCN_PORT_PROTOCOL = Int

const val HCN_PORT_PROTOCOL_TCP: Int = 1

const val HCN_PORT_PROTOCOL_UDP: Int = 2

const val HCN_PORT_PROTOCOL_BOTH: Int = 3

class HCN_PORT_RANGE_ENTRY(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(64, 8)

    val OwningPartitionId: GUID get() = memberAt(0L)
    val TargetPartitionId: GUID get() = memberAt(16L)
    var Protocol: Int
        get() = memberAt<IntVar>(32L).value
        set(value) {
            memberAt<IntVar>(32L).value = value
        }
    var Priority: ULong
        get() = memberAt<ULongVar>(40L).value
        set(value) {
            memberAt<ULongVar>(40L).value = value
        }
    var ReservationType: UInt
        get() = memberAt<UIntVar>(48L).value
        set(value) {
            memberAt<UIntVar>(48L).value = value
        }
    var SharingFlags: UInt
        get() = memberAt<UIntVar>(52L).value
        set(value) {
            memberAt<UIntVar>(52L).value = value
        }
    var DeliveryMode: UInt
        get() = memberAt<UIntVar>(56L).value
        set(value) {
            memberAt<UIntVar>(56L).value = value
        }
    var StartingPort: UShort
        get() = memberAt<UShortVar>(60L).value
        set(value) {
            memberAt<UShortVar>(60L).value = value
        }
    var EndingPort: UShort
        get() = memberAt<UShortVar>(62L).value
        set(value) {
            memberAt<UShortVar>(62L).value = value
        }
}

class HCN_PORT_RANGE_RESERVATION(rawPtr: NativePtr) : CStructVar(rawPtr) {
    companion object : CStructVar.Type(4, 2)

    var startingPort: UShort
        get() = memberAt<UShortVar>(0L).value
        set(value) {
            memberAt<UShortVar>(0L).value = value
        }
    var endingPort: UShort
        get() = memberAt<UShortVar>(2L).value
        set(value) {
            memberAt<UShortVar>(2L).value = value
        }
}

