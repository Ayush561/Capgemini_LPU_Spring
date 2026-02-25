package CaseStudy1;


import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class UpiPayment implements PaymentService {

    public UpiPayment() {
        System.out.println("UPI Payment bean created");
    }

    public void processPayment(double amount) {
        System.out.println("Paid using UPI: " + amount);
    }
}