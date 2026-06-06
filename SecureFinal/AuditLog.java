package SecureFinal;

import java.time.LocalDateTime;

public class AuditLog {
    private int userId;
    private String action;
    private LocalDateTime time;

    public AuditLog(int userId, String action) {
        this.userId = userId;
        this.action = action;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return time + " | userId=" + userId + " | " + action;
    }
}
