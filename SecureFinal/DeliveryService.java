package SecureFinal;

import java.util.ArrayList;
import java.util.List;

public class DeliveryService {
    private DataStore dataStore;
    private ShipmentService shipmentService;

    public DeliveryService(DataStore dataStore, ShipmentService shipmentService) {
        this.dataStore = dataStore;
        this.shipmentService = shipmentService;
    }

    public Delivery assignDelivery(int shipmentId, int driverId, int dispatcherId) {
        Delivery delivery = new Delivery(dataStore.getNextDeliveryId(), shipmentId, driverId, dispatcherId);
        dataStore.getDeliveries().add(delivery);
        dataStore.getAuditLogs().add(new AuditLog(dispatcherId, "Assigned shipment #" + shipmentId + " to driver #" + driverId));
        return delivery;
    }

    public List<Delivery> getDriverDeliveries(int driverId) {
        List<Delivery> result = new ArrayList<>();
        for (Delivery delivery : dataStore.getDeliveries()) if (delivery.getDriverId() == driverId) result.add(delivery);
        return result;
    }

    public List<Delivery> getAllDeliveries() { 
    	return dataStore.getDeliveries();
    	}

    public void updateDeliveryStatus(int deliveryId, ShipmentStatus status, int actorId) {
        Delivery delivery = dataStore.findDeliveryById(deliveryId);
        if (delivery != null) {
            delivery.setStatus(status);
            shipmentService.updateShipmentStatus(delivery.getShipmentId(), status, actorId);
            dataStore.getAuditLogs().add(new AuditLog(actorId, "Updated delivery #" + deliveryId + " to " + status));
        }
    }
}
