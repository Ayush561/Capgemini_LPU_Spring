package Annotation_Configuration;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person {
	
	//Dependency Injection
	//@Autowired  //Without this if we try to access mobile it will give null as we didn't initialize the mobile variable but if we use 'Autowired' annotation it Spring will inject the dependency
	private Mobile mobile;  //null , reference
	
	@Autowired
	private Scanner scan;  //With Autowired annotation it will try to inject the dependency but Scanner is an inbuilt class so we need to create a Scanner method in Configuration class and make it getter setter
	
	//Constructor injection, no need to use Autowired annotation, it will directly get injected at the time of 
	Person(Mobile mobile){
		this.mobile=mobile;
	}
	
	public Scanner getScan() {
		return scan;
	}


	public void setScan(Scanner scan) {
		this.scan = scan;
	}


	public Mobile getMobile() {
		return mobile;
	}


	//@Autowired
	public void setMobile(Mobile mobile) {
		this.mobile = mobile;
	}


	public void getMessage() {
		System.out.println("Hi from Person class");
	}

}
