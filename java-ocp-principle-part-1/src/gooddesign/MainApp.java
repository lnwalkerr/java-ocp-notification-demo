package gooddesign;

public class MainApp {

    public static void main(String[] args) {
        NotificationService notificationService = new NotificationService();

        Notifier emailNotifier = new EmailNotifier();
        Notifier smsNotifier = new SmsNotifier();
        Notifier pushNotifier = new PushNotifier();

        System.out.println("=== Main Service Application Started ===\n");

        System.out.println("(Order Service - " + emailNotifier.getClass().getSimpleName() + "):");
        notificationService.sendNotification(emailNotifier,"Email", "Your order #1234 has been confirmed!", "customer@example.com");

        System.out.println("\n(Auth Service - " + smsNotifier.getClass().getSimpleName() + "):");
        notificationService.sendNotification(smsNotifier, "SMS", "Your login code is: 987654", "+1234567890");

        System.out.println("\n(Message Service - " + pushNotifier.getClass().getSimpleName() + "):");
        notificationService.sendNotification(pushNotifier,"Push", "You have a new message from John", "user_device_id_abc");

        System.out.println("\n=== All notifications processed successfully ===");
    }
}