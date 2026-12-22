import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications = new ArrayList<>();

    public void add(Notification notification) {
        if (notification != null) {
            notifications.add(notification);
        }
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (Notification n : notifications) {
            String result = n.send();
            System.out.println(result);
            if (n.isValidRecipient()) {
                totalCost += n.getCost();
            }
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : notifications) {
            if (n.isValidRecipient() && n instanceof Schedulable schedulable) {
                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}