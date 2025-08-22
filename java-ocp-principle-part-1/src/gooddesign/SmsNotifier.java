package gooddesign;

public class SmsNotifier implements Notifier {

	@Override
	public void send(String message, String recipient) {
		// TODO Auto-generated method stub
		 System.out.println("[SMS] To: " + recipient + " | Message: " + message);

	}

	@Override
	public boolean isApplicable(String type) {
		return "SMS".equalsIgnoreCase(type);
	}

}
