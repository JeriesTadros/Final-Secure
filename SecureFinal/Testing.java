package SecureFinal;

import static org.junit.Assert.*;

import org.junit.Test;

public class Testing {

    @Test
    public void loginWithCorrectUsernameAndPassword() {
        DataStore store = new DataStore();
        PasswordPolicy policy = new PasswordPolicy();
        UserService userService = new UserService(store, policy);

        userService.registerUser("Ahmad", "12345", "0799999999", "Customer@123", Role.CUSTOMER, 0);

        User user = userService.login("12345", "Customer@123");

        assertNotNull(user);
        assertEquals(Role.CUSTOMER, user.getRole());
    }

    @Test
    public void loginWithWrongUsernameAndWrongPassword() {
        DataStore store = new DataStore();
        PasswordPolicy policy = new PasswordPolicy();
        UserService userService = new UserService(store, policy);

        userService.registerUser("Ahmad", "12345", "0799999999", "Customer@123", Role.CUSTOMER, 0);

        User user = userService.login("99999", "Wrong@123");

        assertNull(user);
    }

    @Test
    public void loginWithCorrectPasswordAndWrongUsername() {
        DataStore store = new DataStore();
        PasswordPolicy policy = new PasswordPolicy();
        UserService userService = new UserService(store, policy);

        userService.registerUser("Ahmad", "12345", "0799999999", "Customer@123", Role.CUSTOMER, 0);

        User user = userService.login("99999", "Customer@123");

        assertNull(user);
    }

    @Test
    public void loginWithCorrectUsernameAndWrongPassword() {
        DataStore store = new DataStore();
        PasswordPolicy policy = new PasswordPolicy();
        UserService userService = new UserService(store, policy);

        userService.registerUser("Ahmad", "12345", "0799999999", "Customer@123", Role.CUSTOMER, 0);

        User user = userService.login("12345", "Wrong@123");

        assertNull(user);
    }


    @Test
    public void registerCustomerWithCorrectData() {
        DataStore store = new DataStore();
        PasswordPolicy policy = new PasswordPolicy();
        UserService userService = new UserService(store, policy);

        String result = userService.registerUser("Ahmad","12345","0799999999","Customer@123",Role.CUSTOMER,0);

        assertEquals("success", result);
        assertEquals(1, store.getUsers().size());
    }

    @Test
    public void registerCustomerWithDuplicateUserId() {
        DataStore store = new DataStore();
        PasswordPolicy policy = new PasswordPolicy();
        UserService userService = new UserService(store, policy);

        userService.registerUser("Ahmad","12345","0799999999","Customer@123",Role.CUSTOMER,0);

        String result = userService.registerUser("Ali","12345","0788888888","Ali@1234",Role.CUSTOMER,0);

        assertEquals("ID number already exists.", result);
        assertEquals(1, store.getUsers().size());
    }

    @Test
    public void registerCustomerWithWeakPassword() {
        DataStore store = new DataStore();
        PasswordPolicy policy = new PasswordPolicy();
        UserService userService = new UserService(store, policy);

        String result = userService.registerUser("Ali","54321","0788888888","weakpass",Role.CUSTOMER,0);

        assertEquals("Weak password. Password does not match the current policy.", result);
        assertEquals(0, store.getUsers().size());
    }
}


    