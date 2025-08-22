package baddesign;

public class MainApp {

	public static void main(String[] args) {
		NotificationService notificationService = new NotificationService();
		notificationService.sendNotification("Email", "Your order is confirmed!", "lnwalker@email.com");
		notificationService.sendNotification("SMS", "Your verification code is 1234", "+1234567890");
		
		 // But this will THROW AN EXCEPTION, breaking existing functionality.
		 try {
			 notificationService.sendNotification("Push", "You have a new message!", "user_device_id");
	        } catch (IllegalArgumentException e) {
	            System.err.println("Error: " + e.getMessage());
	        }
		

	}

}
