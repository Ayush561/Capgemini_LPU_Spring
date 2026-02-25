package CaseStudy3;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class AuditService {

    @PostConstruct
    public void init() {
        System.out.println("Audit Service Initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Audit Service Closed");
    }

    public void audit(String msg) {
        System.out.println("AUDIT: " + msg);
    }
}