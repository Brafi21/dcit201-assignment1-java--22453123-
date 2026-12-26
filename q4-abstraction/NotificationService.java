// Name:Brafi Banabas
// Student ID: 22453123
// Question 3: abstract 

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();
    public void add(Notification notification) {
        if (notification == null) throw new IllegalArgumentException("Notification is required");
        notifications.add(notification);
    }
    public double sendAll() {
        double total = 0;
        for (Notification n : notifications) {
            System.out.println(n.send());
            if (n.isValidRecipient()) total += n.getCost();
        }
        return total;
    }
    public void scheduleAll(String dateTime) {
        for (Notification n : notifications)
            if (n.isValidRecipient() && n instanceof Schedulable scheduled)
                System.out.println(scheduled.schedule(dateTime));
    }
}

