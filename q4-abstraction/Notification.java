// Name:Brafi Banabas
// Student ID: 22453123
// Question 3: abstract 

public abstract class Notification {
    private final String recipient, message;
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }
    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();
    public final String send() {
        if (!isValidRecipient()) return "Failed: invalid recipient " + recipient;
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format(java.util.Locale.US, "%s | %s | %s | GHS %.2f", getChannel(), recipient, preview, getCost());
    }
}
