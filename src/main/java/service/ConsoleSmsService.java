package service;

public class ConsoleSmsService implements SMSService{


    @Override
    public void sendSms(String phoneNumber, String message) {
        System.out.println("Sms" + phoneNumber + " : " + message );
    }
}
