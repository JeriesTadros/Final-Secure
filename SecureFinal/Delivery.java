package SecureFinal;

public class Delivery {
    private int id;
    private int shipmentId;
    private int driverId;
    private int dispatcherId;
    private ShipmentStatus status;

    public Delivery(int id, int shipmentId, int driverId, int dispatcherId) {
        this.id = id;
        this.shipmentId = shipmentId;
        this.driverId = driverId;
        this.dispatcherId = dispatcherId;
        this.status = ShipmentStatus.PENDING;
    }

    public int getId() { 
    	return id; 
    	}
    public int getShipmentId() {
    	return shipmentId; 
    	}
    public int getDriverId() {
    	return driverId;
    }
    public ShipmentStatus getStatus() { 
    	return status;
    	}
    public void setStatus(ShipmentStatus status) { 
    	this.status = status; 
    	}

    @Override
    public String toString() {
        return "Delivery #" + id + " | shipment=" + shipmentId + " | driver=" + driverId + " | dispatcher=" + dispatcherId + " | status=" + status;
    }
}
