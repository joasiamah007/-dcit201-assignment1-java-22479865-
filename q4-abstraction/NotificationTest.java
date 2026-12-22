
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsBody = "Reminder: End-of-semester examinations begin next Monday. "
                + "Please bring your student ID card, exam timetable printout, and approved "
                + "calculators to your assigned hall at least 30 minutes early.";

        service.add(new SmsNotification("0244123456", "Quiz 2 is at 10am."));
        service.add(new SmsNotification("0559876543", longSmsBody));
        service.add(new SmsNotification("12345", "Invalid SMS recipient"));
        service.add(new EmailNotification("student@ug.edu.gh", "Lab 4 slides are uploaded."));
        service.add(new EmailNotification("invalid-email", "Broken email address"));
        service.add(new PushNotification("tok_98a7b6c5d4", "New grade posted in SIS."));
        service.add(new PushNotification("bad_tok", "Short token"));

        System.out.println("=== Sending Notifications ===");
        double totalCost = service.sendAll();
        System.out.printf("Total Cost (Valid): GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling Valid Schedulable Notifications ===");
        service.scheduleAll("2026-12-22 08:30");
    }
}
