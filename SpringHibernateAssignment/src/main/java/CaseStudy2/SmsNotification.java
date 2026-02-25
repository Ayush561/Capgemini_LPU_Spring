package CaseStudy2;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class SmsNotification implements NotificationService {

    public SmsNotification() {
        System.out.println("SMS Notification Bean Created");
    }

    public void sendNotification(String message) {
        System.out.println("SMS sent: " + message);
    }
}