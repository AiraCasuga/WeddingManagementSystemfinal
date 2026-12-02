import java.io.Serializable;
import java.time.LocalDateTime;

public class ActivityLog implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String message;
    private final LocalDateTime timestamp;

    public ActivityLog(String message) {
        this.message = message;
        this.timestamp = LocalDateTime.now();
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
