package gooddesign;

public interface Notifier {
	void send(String message, String recipient);
    boolean isApplicable(String type); 

}
