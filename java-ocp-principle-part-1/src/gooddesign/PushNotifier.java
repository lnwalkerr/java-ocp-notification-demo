package gooddesign;

public class PushNotifier implements Notifier {

	 @Override
	    public void send(String message, String recipient) {
	        System.out.println("[PUSH] To device: " + recipient + " | Message: " + message);
	    }

	    @Override
	    public boolean isApplicable(String type) {
	        return "Push".equalsIgnoreCase(type);
	    }

}
