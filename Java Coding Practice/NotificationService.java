abstract class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    abstract void send();

    // Each subclass implements a copy constructor to preserve its own fields.
}

class EmailNotification extends Notification {
    String subject;
    boolean hasAttachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean hasAttachment) {
        super(recipient, message);
        this.subject = subject;
        this.hasAttachment = hasAttachment;
    }

    EmailNotification(EmailNotification other) {
        this(other.recipient, other.message, other.subject, other.hasAttachment);
    }

    @Override
    void send() {
        System.out.println("EMAIL to " + recipient + " | Subject: " + subject
            + " | Attachment: " + hasAttachment + " | Message: " + message);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phoneNumber, int characterLimit) {
        super(recipient, message);
        this.phoneNumber = phoneNumber;
        this.characterLimit = characterLimit;
    }

    SMSNotification(SMSNotification other) {
        this(other.recipient, other.message, other.phoneNumber, other.characterLimit);
    }

    @Override
    void send() {
        String outgoing = message;
        if (outgoing.length() > characterLimit) {
            outgoing = outgoing.substring(0, characterLimit);
        }
        System.out.println("SMS to " + recipient + " (" + phoneNumber + "): " + outgoing);
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {
        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification(PushNotification other) {
        this(other.recipient, other.message, other.deviceId, other.priority);
    }

    @Override
    void send() {
        System.out.println("PUSH to " + recipient + " | Device: " + deviceId
            + " | Priority: " + priority + " | Message: " + message);
    }
}

public class NotificationService {
    public static void main(String[] args) {
        String message = "Your order has been shipped and will arrive tomorrow.";

        EmailNotification email = new EmailNotification(
            "Asha", message, "Order Update", true);
        SMSNotification sms = new SMSNotification(
            "Asha", message, "9876543210", 30);
        PushNotification push = new PushNotification(
            "Asha", message, "DEVICE-A123", "High");

        // Resend copies retain the channel-specific fields.
        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}