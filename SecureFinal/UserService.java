package SecureFinal;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private DataStore dataStore;
    private PasswordPolicy passwordPolicy;

    public UserService(DataStore dataStore, PasswordPolicy passwordPolicy) {
        this.dataStore = dataStore;
        this.passwordPolicy = passwordPolicy;
    }

    public String registerUser(String name, String idNumber, String contactNumber, String password, Role role, int actorId) {
        if (dataStore.findUserByIdNumber(idNumber) != null) {
            return "ID number already exists.";
        }

        if (!passwordPolicy.isPasswordStrong(password)) {
            return "Weak password. Password does not match the current policy.";
        }

        String passwordHash = PasswordHasher.hashPassword(password);

        User user = new User(
                dataStore.getNextUserId(),
                name,
                idNumber,
                contactNumber,
                passwordHash,
                role
        );

        dataStore.getUsers().add(user);
        addLog(actorId, "Registered new user with role " + role + ": " + idNumber);

        dataStore.saveUsersToFile();

        return "success";
    }

    public User login(String idNumber, String password) {
        User user = dataStore.findUserByIdNumber(idNumber);

        if (user == null || user.isLocked()) {
            return null;
        }

        if (PasswordHasher.verifyPassword(password, user.getPasswordHash())) {
            user.setFailedLoginAttempts(0);
            addLog(user.getId(), "User logged in");

            dataStore.saveUsersToFile();

            return user;
        }

        user.increaseFailedLoginAttempts();
        addLog(user.getId(), "Failed login attempt");

        if (user.getFailedLoginAttempts() >= passwordPolicy.getMaximumLoginAttempts()) {
            user.setLocked(true);
            addLog(user.getId(), "Account locked after failed login attempts");
        }

        dataStore.saveUsersToFile();

        return null;
    }

    public void updatePersonalInfo(User user, String newName, String newContactNumber) {
        user.setName(newName);
        user.setContactNumber(newContactNumber);
        addLog(user.getId(), "Updated personal information");

        dataStore.saveUsersToFile();
    }

    public void lockUser(int userId, int actorId) {
        User user = dataStore.findUserById(userId);

        if (user != null) {
            user.setLocked(true);
            addLog(actorId, "Locked user account " + userId);

            dataStore.saveUsersToFile();
        }
    }

    public void unlockUser(int userId, int actorId) {
        User user = dataStore.findUserById(userId);

        if (user != null) {
            user.setLocked(false);
            user.setFailedLoginAttempts(0);
            addLog(actorId, "Unlocked user account " + userId);

            dataStore.saveUsersToFile();
        }
    }

    public List<User> getUsersByRole(Role role) {
        List<User> result = new ArrayList<>();

        for (User user : dataStore.getUsers()) {
            if (user.getRole() == role) {
                result.add(user);
            }
        }

        return result;
    }

    public List<User> getAllUsers() {
        return dataStore.getUsers();
    }

    private void addLog(int userId, String action) {
        dataStore.getAuditLogs().add(new AuditLog(userId, action));
    }
}