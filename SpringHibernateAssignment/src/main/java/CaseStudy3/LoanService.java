package CaseStudy3;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class LoanService {

    private LoanValidator validator;
    private AuditService auditService;

    public LoanService(@Qualifier("incomeValidator") LoanValidator validator) {
        this.validator = validator;
    }

    @Autowired
    public void setAuditService(AuditService auditService) {
        this.auditService = auditService;
    }

    public void applyLoan(double amount) {
        boolean status = validator.validateLoan(amount);
        auditService.audit("Loan request: " + amount + " Approved: " + status);
    }
}