package CaseStudy3;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class IncomeValidator implements LoanValidator {

    public IncomeValidator() {
        System.out.println("IncomeValidator bean created");
    }

    public boolean validateLoan(double amount) {
        System.out.println("Income validation done");
        return amount <= 30000;
    }
}