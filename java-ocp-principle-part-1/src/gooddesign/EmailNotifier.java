package gooddesign;

public class EmailNotifier implements Notifier {

	@Override
	public void send(String message, String recipient) {
		// TODO Auto-generated method stub
		System.out.println("[EMAIL] To: " + recipient + " | Message: " + message);

	}

	@Override
	public boolean isApplicable(String type) {
		return "Email".equalsIgnoreCase(type);
	}

}
