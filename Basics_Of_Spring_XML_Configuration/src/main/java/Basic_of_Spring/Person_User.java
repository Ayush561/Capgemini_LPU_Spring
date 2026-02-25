package Basic_of_Spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Person_User {

	public static void main(String[] args) {
//		Person p = new Person();
//		p.message();
		
		//we have create a bean of Person class in config.xml
		ApplicationContext ioc = new ClassPathXmlApplicationContext("config.xml");
		
		Person person=ioc.getBean("person",Person.class);
		
		person.message();
	}
}
