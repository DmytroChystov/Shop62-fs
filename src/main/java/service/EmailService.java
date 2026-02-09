package service;

import processor.Component;

@Component
public class EmailService implements MessageService {
    @Override
    public void sendMessage(String message, String recipient) {
        System.out.println("Sending Email to " + recipient);
        System.out.println("Message: " + message);
    }
}
