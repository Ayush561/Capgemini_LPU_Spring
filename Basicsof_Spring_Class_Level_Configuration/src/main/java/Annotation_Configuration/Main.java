package Annotation_Configuration;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext ioc = new AnnotationConfigApplicationContext(AnnotationConfiguration.class);
		Person person=ioc.getBean(Person.class);
		person.getMessage();
		
		Employee emp = ioc.getBean(Employee.class);
		System.out.println(emp);
		System.out.println(emp.getId());
		System.out.println(emp.getName());
		System.out.println(emp.getSalary());
		
		//Without Auto-wired annotation in the Person where we create an object of Mobile ,it will give null
		System.out.println(person.getMobile().getNumber());
		
		System.out.println(person.getScan());
		
		
		
	}
}
