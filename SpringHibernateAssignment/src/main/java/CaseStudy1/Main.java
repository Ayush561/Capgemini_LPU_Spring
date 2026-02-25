package CaseStudy1;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main{
    public static void main(String[] args) {

        AnnotationConfigApplicationContext ioc = new AnnotationConfigApplicationContext(AppConfig.class);

        PaymentProcessor p1 = ioc.getBean(PaymentProcessor.class);
        p1.pay(500);

        PaymentProcessor p2 = ioc.getBean(PaymentProcessor.class);
        p2.pay(1000);

        ioc.close();
    }
}
