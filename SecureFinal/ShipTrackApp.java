package SecureFinal;

import java.util.List;
import java.util.Scanner;

public class ShipTrackApp {
    private Scanner scanner = new Scanner(System.in);
    private DataStore dataStore = new DataStore();
    private PasswordPolicy passwordPolicy = new PasswordPolicy();
    private UserService userService = new UserService(dataStore, passwordPolicy);
    private ShipmentService shipmentService = new ShipmentService(dataStore);
    private DeliveryService deliveryService = new DeliveryService(dataStore, shipmentService);

    public static void main(String[] args) {
        ShipTrackApp app = new ShipTrackApp();

        app.dataStore.loadUsersFromFile();
        app.seedDefaultAdmin();
        app.run();
    }

    private void seedDefaultAdmin() {
        if (userService.getAllUsers().isEmpty()) {
            userService.registerUser("System Admin", "ADMIN001", "0790000000", "Admin@123", Role.ADMIN, 0);
        }
    }

    private void run() {
        while (true) {
            System.out.println("===== ShipTrack =====");
            System.out.println("1. Login");
            System.out.println("2. Register as Customer");
            System.out.println("0. Exit");

            String choice = read("Choose: ");

            if ("1".equals(choice)) {
                loginMenu();
            } else if ("2".equals(choice)) {
                registerCustomer();
            } else if ("0".equals(choice)) {
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private void loginMenu() {
        String idNumber = read("ID Number: ");
        String password = read("Password: ");

        User user = userService.login(idNumber, password);

        if (user == null) {
            System.out.println("Login failed. Check ID/password or account lock status.");
            return;
        }

        System.out.println("Welcome " + user.getName());

        if (user.getRole() == Role.ADMIN) {
            adminMenu(user);
        } else if (user.getRole() == Role.DISPATCHER) {
            dispatcherMenu(user);
        } else if (user.getRole() == Role.CUSTOMER) {
            customerMenu(user);
        } else if (user.getRole() == Role.DRIVER) {
            driverMenu(user);
        }
    }

    private void registerCustomer() {
        System.out.println("--- Customer Registration ---");

        String result = userService.registerUser(
                read("Name: "),
                read("ID Number: "),
                read("Contact Number: "),
                read("Password: "),
                Role.CUSTOMER,
                0
        );

        System.out.println(result.equals("success") ? "Customer registered successfully." : result);
    }

    private void adminMenu(User admin) {
        while (true) {
            System.out.println("--- Admin Menu ---");
            System.out.println("1. Register Dispatcher");
            System.out.println("2. Lock User");
            System.out.println("3. Unlock User");
            System.out.println("4. Define Security Policy");
            System.out.println("5. View Users");
            System.out.println("6. View Audit Logs");
            System.out.println("0. Logout");

            String choice = read("Choose: ");

            if ("1".equals(choice)) {
                registerStaff(Role.DISPATCHER, admin.getId());
            } else if ("2".equals(choice)) {
                userService.lockUser(readInt("User ID to lock: "), admin.getId());
            } else if ("3".equals(choice)) {
                userService.unlockUser(readInt("User ID to unlock: "), admin.getId());
            } else if ("4".equals(choice)) {
                updateSecurityPolicy();
            } else if ("5".equals(choice)) {
                printList(userService.getAllUsers());
            } else if ("6".equals(choice)) {
                printList(dataStore.getAuditLogs());
            } else if ("0".equals(choice)) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private void dispatcherMenu(User dispatcher) {
        while (true) {
            System.out.println("--- Dispatcher Menu ---");
            System.out.println("1. Register Delivery Personnel");
            System.out.println("2. Assign Delivery to Driver");
            System.out.println("3. Update Delivery Status");
            System.out.println("4. View / Update Personnel Information");
            System.out.println("5. View Shipments");
            System.out.println("0. Logout");

            String choice = read("Choose: ");

            if ("1".equals(choice)) {
                registerStaff(Role.DRIVER, dispatcher.getId());
            } else if ("2".equals(choice)) {
                assignDelivery(dispatcher);
            } else if ("3".equals(choice)) {
                updateDeliveryStatus(dispatcher);
            } else if ("4".equals(choice)) {
                updatePersonalInfo(dispatcher);
            } else if ("5".equals(choice)) {
                printList(shipmentService.getAllShipments());
            } else if ("0".equals(choice)) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private void customerMenu(User customer) {
        while (true) {
            System.out.println("--- Customer Menu ---");
            System.out.println("1. Create Shipment Request");
            System.out.println("2. Track My Packages");
            System.out.println("3. View / Update Personal Information");
            System.out.println("0. Logout");

            String choice = read("Choose: ");

            if ("1".equals(choice)) {
                createShipment(customer);
            } else if ("2".equals(choice)) {
                printList(shipmentService.getCustomerShipments(customer.getId()));
            } else if ("3".equals(choice)) {
                updatePersonalInfo(customer);
            } else if ("0".equals(choice)) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private void driverMenu(User driver) {
        while (true) {
            System.out.println("--- Delivery Personnel Menu ---");
            System.out.println("1. View Assigned Deliveries");
            System.out.println("2. Update Delivery Status");
            System.out.println("0. Logout");

            String choice = read("Choose: ");

            if ("1".equals(choice)) {
                printList(deliveryService.getDriverDeliveries(driver.getId()));
            } else if ("2".equals(choice)) {
                updateDeliveryStatus(driver);
            } else if ("0".equals(choice)) {
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    private void registerStaff(Role role, int actorId) {
        String result = userService.registerUser(
                read("Name: "),
                read("ID Number: "),
                read("Contact Number: "),
                read("Password: "),
                role,
                actorId
        );

        System.out.println(result.equals("success") ? role + " registered successfully." : result);
    }

    private void createShipment(User customer) {
        Shipment shipment = shipmentService.createShipment(
                customer.getId(),
                read("Receiver Name: "),
                read("Pickup Address: "),
                read("Delivery Address: "),
                read("Package Description: ")
        );

        System.out.println("Shipment created: " + shipment);
    }

    private void assignDelivery(User dispatcher) {
        System.out.println("Available Shipments:");
        printList(shipmentService.getAllShipments());

        System.out.println("Available Drivers:");
        printList(userService.getUsersByRole(Role.DRIVER));

        Delivery delivery = deliveryService.assignDelivery(
                readInt("Shipment ID: "),
                readInt("Driver ID: "),
                dispatcher.getId()
        );

        System.out.println("Delivery assigned: " + delivery);
    }

    private void updateDeliveryStatus(User actor) {
        if (actor.getRole() == Role.DRIVER) {
            printList(deliveryService.getDriverDeliveries(actor.getId()));
        } else {
            printList(deliveryService.getAllDeliveries());
        }

        deliveryService.updateDeliveryStatus(
                readInt("Delivery ID: "),
                readStatus(),
                actor.getId()
        );

        System.out.println("Delivery status updated.");
    }

    private ShipmentStatus readStatus() {
        System.out.println("1. PENDING");
        System.out.println("2. PICKED_UP");
        System.out.println("3. IN_TRANSIT");
        System.out.println("4. DELIVERED");

        String choice = read("Choose status: ");

        if ("2".equals(choice)) return ShipmentStatus.PICKED_UP;
        if ("3".equals(choice)) return ShipmentStatus.IN_TRANSIT;
        if ("4".equals(choice)) return ShipmentStatus.DELIVERED;

        return ShipmentStatus.PENDING;
    }

    private void updatePersonalInfo(User user) {
        userService.updatePersonalInfo(
                user,
                read("New Name: "),
                read("New Contact Number: ")
        );

        System.out.println("Personal information updated.");
    }

    private void updateSecurityPolicy() {
        passwordPolicy.updatePolicy(
                readInt("Minimum characters: "),
                readInt("Minimum uppercase letters: "),
                readInt("Minimum lowercase letters: "),
                readInt("Minimum digits: "),
                readInt("Minimum special characters: "),
                readInt("Maximum login attempts: ")
        );

        System.out.println("Updated policy: " + passwordPolicy);
    }

    private String read(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    private int readInt(String message) {
        while (true) {
            try {
                return Integer.parseInt(read(message));
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private void printList(List<?> items) {
        if (items.isEmpty()) {
            System.out.println("No records found.");
            return;
        }

        for (Object item : items) {
            System.out.println(item);
        }
    }
}