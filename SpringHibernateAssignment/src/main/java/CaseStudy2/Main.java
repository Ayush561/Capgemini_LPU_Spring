package CaseStudy2;


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext ioc = new AnnotationConfigApplicationContext(FoodAppConfig.class);

        OrderService service = ioc.getBean(OrderService.class);
        service.placeOrder();

        ioc.close();
    }
}