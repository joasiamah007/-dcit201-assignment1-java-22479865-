public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String r = getRecipient();
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage() == null ? 0 : getMessage().length();
        int units = Math.max(1, (length + 159) / 160);
        return units * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SMS] Scheduled for %s at %s.", getRecipient(), dateTime);
    }
}