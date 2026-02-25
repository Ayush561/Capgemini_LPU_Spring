package CaseStudy1;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
@Lazy
public class CreditCardPayment implements PaymentService {

    public CreditCardPayment() {
        System.out.println("CreditCardPayment bean created");
    }

    public void processPayment(double amount) {
        System.out.println("Paid using Credit Card: " + amount);
    }
}