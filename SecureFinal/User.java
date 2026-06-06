package SecureFinal;

public class User {
    private int id;
    private String name;
    private String idNumber;
    private String contactNumber;
    private String passwordHash;
    private Role role;
    private boolean locked;
    private int failedLoginAttempts;

    public User(int id, String name, String idNumber, String contactNumber, String passwordHash, Role role) {
        this.id = id;
        this.name = name;
        this.idNumber = idNumber;
        this.contactNumber = contactNumber;
        this.passwordHash = passwordHash;
        this.role = role;
        this.locked = false;
        this.failedLoginAttempts = 0;
    }

    public int getId() { 
    	return id;
    }
    public String getName() { 
    	return name;
    }
    public String getIdNumber() { 
    	return idNumber;
    }
    public String getContactNumber() { 
    	return contactNumber;
    }
    public String getPasswordHash() { 
    	return passwordHash;
    }
    public Role getRole() { 
    	return role;
    }
    public boolean isLocked() { 
    	return locked
    		; }
    public int getFailedLoginAttempts() { 
    	return failedLoginAttempts;
    }

    public void setName(String name) { 
    	this.name = name;
    }
    public void setContactNumber(String contactNumber) { 
    	this.contactNumber = contactNumber;
    }
    public void setLocked(boolean locked) { 
    	this.locked = locked;
    }
    public void setFailedLoginAttempts(int failedLoginAttempts) { 
    	this.failedLoginAttempts = failedLoginAttempts;
    }
    public void increaseFailedLoginAttempts() { 
    	this.failedLoginAttempts++;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + idNumber + " | " + contactNumber + " | " + role + " | locked=" + locked;
    }
}
