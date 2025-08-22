package gooddesign;

public class NotificationService {
    public void sendNotification(Notifier notifier ,String notificationType, String message, String recipient) {
       
			if (notifier.isApplicable(notificationType)) {
                notifier.send(message, recipient);
                return; 
            }
        
        throw new IllegalArgumentException("No notifier found for type: " + notificationType);
    }
}
