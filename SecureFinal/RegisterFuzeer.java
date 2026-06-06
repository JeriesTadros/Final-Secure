package SecureFinal;

import com.code_intelligence.jazzer.api.FuzzedDataProvider;

public class RegisterFuzeer {

    public static void fuzzerTestOneInput(FuzzedDataProvider data) {

        String name = data.consumeString(50);
        String idNumber = data.consumeString(50);
        String contactNumber = data.consumeString(50);
        String password = data.consumeString(50);

        DataStore store = new DataStore();
        PasswordPolicy policy = new PasswordPolicy();
        UserService userService = new UserService(store, policy);

        System.out.println("Fuzzed Name: " + name);
        System.out.println("Fuzzed ID: " + idNumber);
        System.out.println("Fuzzed Contact: " + contactNumber);
        System.out.println("Fuzzed Password: " + password);

        String result = userService.registerUser(name,idNumber,contactNumber,password,Role.CUSTOMER,0);

        System.out.println("Register result: " + result);
    }
}