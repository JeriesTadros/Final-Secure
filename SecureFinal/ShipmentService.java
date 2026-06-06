package SecureFinal;

import java.util.ArrayList;
import java.util.List;

public class ShipmentService {
    private DataStore dataStore;

    public ShipmentService(DataStore dataStore) {
    	this.dataStore = dataStore; 
    	}

    public Shipment createShipment(int customerId, String receiverName, String pickupAddress,String deliveryAddress, String packageDescription) {
        Shipment shipment = new Shipment(dataStore.getNextShipmentId(), customerId, receiverName,pickupAddress, deliveryAddress, packageDescription);
        dataStore.getShipments().add(shipment);
        dataStore.getAuditLogs().add(new AuditLog(customerId, "Created shipment request #" + shipment.getId()));
        return shipment;
    }

    public List<Shipment> getCustomerShipments(int customerId) {
        List<Shipment> result = new ArrayList<>();
        for (Shipment shipment : dataStore.getShipments()) {
        	if (shipment.getCustomerId() == customerId) result.add(shipment);
        }
        return result;
    }

    public List<Shipment> getAllShipments() { 
    	return dataStore.getShipments(); 
    	}

    public void updateShipmentStatus(int shipmentId, ShipmentStatus status, int actorId) {
        Shipment shipment = dataStore.findShipmentById(shipmentId);
        if (shipment != null) {
            shipment.setStatus(status);
            dataStore.getAuditLogs().add(new AuditLog(actorId, "Updated shipment #" + shipmentId + " to " + status));
        }
    }
}
