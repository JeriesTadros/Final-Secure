package SecureFinal;

public class Shipment {
    private int id;
    private int customerId;
    private String receiverName;
    private String pickupAddress;
    private String deliveryAddress;
    private String packageDescription;
    private ShipmentStatus status;

    public Shipment(int id, int customerId, String receiverName, String pickupAddress,String deliveryAddress, String packageDescription) {
        this.id = id;
        this.customerId = customerId;
        this.receiverName = receiverName;
        this.pickupAddress = pickupAddress;
        this.deliveryAddress = deliveryAddress;
        this.packageDescription = packageDescription;
        this.status = ShipmentStatus.PENDING;
    }

    public int getId() { 
    	return id; 
    	}
    public int getCustomerId() { 
    	return customerId; 
    	}
    public ShipmentStatus getStatus() { 
    	return status; 
    	}
    public void setStatus(ShipmentStatus status) {
    	this.status = status; 
    	}

    @Override
    public String toString() {
        return "Shipment #" + id + " | receiver=" + receiverName + " | pickup=" + pickupAddress
            + " | delivery=" + deliveryAddress + " | package=" + packageDescription + " | status=" + status;
    }
}
