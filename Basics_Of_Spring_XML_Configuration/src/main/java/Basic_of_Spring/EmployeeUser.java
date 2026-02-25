package Basic_of_Spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class EmployeeUser {
	public static void main(String[] args) {
		ApplicationContext ioc = new ClassPathXmlApplicationContext("config.xml");
		Employee emp = ioc.getBean("emp",Employee.class);
		
		System.out.println(emp);
		System.out.println(emp.getId());
		System.out.println(emp.getName());
		System.out.println(emp.getSalary());
		
	}

}
