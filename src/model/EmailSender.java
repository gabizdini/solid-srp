package model;

public class EmailSender implements Notifier {
	
	@Override
	public void notify(String email, String formattedContent) {
        System.out.println("Sending email to " + email + ":\n" + formattedContent);
    }
	
}

