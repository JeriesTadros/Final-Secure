package SecureFinal;

public class PasswordPolicy {
    private int minimumLength = 8;
    private int minimumUppercase = 1;
    private int minimumLowercase = 1;
    private int minimumDigits = 1;
    private int minimumSpecialCharacters = 1;
    private int maximumLoginAttempts = 3;

    public boolean isPasswordStrong(String password) {
        if (password == null || password.length() < minimumLength) {
        	return false;
        }
        int uppercaseCount = 0, lowercaseCount = 0, digitCount = 0, specialCount = 0;
        for (char character : password.toCharArray()) {
            if (Character.isUpperCase(character)) {
            	uppercaseCount++;
            }
            else if (Character.isLowerCase(character)) {
            	lowercaseCount++;
            }
            else if (Character.isDigit(character)) {
            	digitCount++;
            }
            else {
            	specialCount++;
            }
        }
        return uppercaseCount >= minimumUppercase && lowercaseCount >= minimumLowercase && digitCount >= minimumDigits && specialCount >= minimumSpecialCharacters;
    }

    public int getMaximumLoginAttempts() { 
    	return maximumLoginAttempts; 
    	}

    public void updatePolicy(int minimumLength, int minimumUppercase, int minimumLowercase,int minimumDigits, int minimumSpecialCharacters, int maximumLoginAttempts) {
        this.minimumLength = minimumLength;
        this.minimumUppercase = minimumUppercase;
        this.minimumLowercase = minimumLowercase;
        this.minimumDigits = minimumDigits;
        this.minimumSpecialCharacters = minimumSpecialCharacters;
        this.maximumLoginAttempts = maximumLoginAttempts;
    }

    @Override
    public String toString() {
        return "Minimum length=" + minimumLength + ", uppercase=" + minimumUppercase
            + ", lowercase=" + minimumLowercase + ", digits=" + minimumDigits
            + ", special=" + minimumSpecialCharacters + ", max login attempts=" + maximumLoginAttempts;
    }
}
