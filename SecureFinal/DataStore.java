package SecureFinal;

import java.util.ArrayList;
import java.util.List;
import java.io.*;

public class DataStore {
    private List<User> users = new ArrayList<>();
    private List<Shipment> shipments = new ArrayList<>();
    private List<Delivery> deliveries = new ArrayList<>();
    private List<AuditLog> auditLogs = new ArrayList<>();

    private int nextUserId = 1;
    private int nextShipmentId = 1;
    private int nextDeliveryId = 1;

    private static final String USERS_FILE = "users.txt";

    public int getNextUserId() { 
    	return nextUserId++; 
    	}
    public int getNextShipmentId() { 
    	return nextShipmentId++; 
    	}
    public int getNextDeliveryId() { 
    	return nextDeliveryId++;
    }

    public List<User> getUsers() { 
    	return users; 
    	}
    public List<Shipment> getShipments() { 
    	return shipments; }
    public List<Delivery> getDeliveries() { return deliveries;
    }
    public List<AuditLog> getAuditLogs() { 
    	return auditLogs; 
    }

    public User findUserByIdNumber(String idNumber) {
        for (User user : users) {
            if (user.getIdNumber().equalsIgnoreCase(idNumber)) {
                return user;
            }
        }
        return null;
    }

    public User findUserById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    public Shipment findShipmentById(int id) {
        for (Shipment shipment : shipments) {
            if (shipment.getId() == id) {
                return shipment;
            }
        }
        return null;
    }

    public Delivery findDeliveryById(int id) {
        for (Delivery delivery : deliveries) {
            if (delivery.getId() == id) {
                return delivery;
            }
        }
        return null;
    }

    public void saveUsersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE))) {
            for (User user : users) {
                writer.write(user.getId() + "," +user.getName() + "," +user.getIdNumber() + "," +user.getContactNumber() + "," +user.getPasswordHash() + "," +user.getRole() + "," +user.isLocked() + "," +user.getFailedLoginAttempts());
                writer.newLine();
            }
        } 
        catch (IOException e) {
            System.out.println("Error saving users to file.");
        }
    }

    public void loadUsersFromFile() {

        try {
            InputStream is = DataStore.class.getResourceAsStream("/resource/users.txt");

            if (is == null) {
                return;
            }

            BufferedReader reader = new BufferedReader(new InputStreamReader(is));

            String line;
            int maxId = 0;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                if (parts.length == 8) {
                    int id = Integer.parseInt(parts[0]);
                    String name = parts[1];
                    String idNumber = parts[2];
                    String contactNumber = parts[3];
                    String passwordHash = parts[4];
                    Role role = Role.valueOf(parts[5]);
                    boolean locked = Boolean.parseBoolean(parts[6]);
                    int failedAttempts = Integer.parseInt(parts[7]);

                    User user = new User(id, name, idNumber, contactNumber, passwordHash, role);
                    user.setLocked(locked);
                    user.setFailedLoginAttempts(failedAttempts);

                    users.add(user);

                    if (id > maxId) {
                        maxId = id;
                    }
                }
            }

            nextUserId = maxId + 1;
            reader.close();

        } 
        catch (IOException | NumberFormatException e) {
            System.out.println("Error loading users from file.");
        }
    }
}