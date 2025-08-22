package baddesign;

public class NotificationService {
    public void sendNotification(String notificationType, String message, String recipient) {
    	if(notificationType.equals("Email")) {
    		 System.out.println("Sending Email to: " + recipient + ", Message: " + message);
    	}else if(notificationType.equals("SMS")) {
    		System.out.println("Sending SMS to :" + recipient + ", Message: " + message);
    	}else {
    		throw new IllegalArgumentException("Unsupported notification type: " + notificationType);
    	}
    }
}
