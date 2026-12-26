// Name:Brafi Banabas
// Student ID: 22453123 
// Question 3: abstract

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();
        SmsNotification longSms = new SmsNotification("0241234567", "A".repeat(161));
        service.add(longSms);
        service.add(new EmailNotification("ama@example.com", "Exam timetable ready"));
        service.add(new PushNotification("tok_12345678", "Lecture starts at 9"));
        service.add(new SmsNotification("123", "Invalid recipient"));
        double total = service.sendAll();
        System.out.printf(java.util.Locale.US, "Total cost: GHS %.2f%n", total);
        System.out.println("Scheduled notifications:");
        service.scheduleAll("2026-12-25 09:00");
        if (Math.abs(total - 0.10) > 0.00001 || longSms.getCost() != 0.10)
            throw new AssertionError("SMS cost");
    }
}
