package SecureFinal;

import com.code_intelligence.jazzer.api.FuzzedDataProvider;

public class LoginFuzzing {

    public static void fuzzerTestOneInput(FuzzedDataProvider data) {

        String idNumber = data.consumeString(50);
        String password = data.consumeString(50);

        DataStore store = new DataStore();
        PasswordPolicy policy = new PasswordPolicy();
        UserService userService = new UserService(store, policy);

        userService.registerUser("Ahmad","12345","0799999999","Customer@123",Role.CUSTOMER,0);

        System.out.println("Fuzzed ID: " + idNumber);
        System.out.println("Fuzzed Password: " + password);

        User result = userService.login(idNumber, password);

        System.out.println("Login result: " + result);
    }
}