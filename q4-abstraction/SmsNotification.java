// Name:Brafi Banabas 
// Student ID: 22453123
// Question 3: abstract

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) { super(recipient, message); }
    @Override public String getChannel() { return "SMS"; }
    @Override public boolean isValidRecipient() {
        return getRecipient() != null && getRecipient().matches("0[0-9]{9}");
    }
    @Override public double getCost() { return Math.ceil(getMessage().length() / 160.0) * 0.05; }
    @Override public String schedule(String dateTime) { return "SMS scheduled for " + getRecipient() + " at " + dateTime; }
}
