package CaseStudy3;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main{
    public static void main(String[] args) {

        AnnotationConfigApplicationContext ioc = new AnnotationConfigApplicationContext(BankAppConfig.class);

        LoanService service = ioc.getBean(LoanService.class);
        service.applyLoan(20000);

        ioc.close();
    }
}