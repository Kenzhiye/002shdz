package dip;

public class SmsSender implements MessageSender {

    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}
