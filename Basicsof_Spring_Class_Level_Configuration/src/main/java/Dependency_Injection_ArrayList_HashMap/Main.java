package Dependency_Injection_ArrayList_HashMap;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		
		ApplicationContext ioc = new AnnotationConfigApplicationContext(AnnotationConfiguration.class);
		
		Order order = ioc.getBean(Order.class);
		order.setId(1);
		order.setName("Bhalu");
		List<String> items = Arrays.asList("Santoor","5kg Aata","1kg Sugar","2kg Ghee");
		order.setItems(items);
		
		System.out.println(order);
		
		System.out.println(order.getMap());
		
		
	}

}
