package Annotation_Configuration;

import java.util.Scanner;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "Annotation_Configuration")  //We have to put the package name in which we have put our component classes
public class AnnotationConfiguration {
	
	//For inbuilt classes like Scanner we can't make beans as it is not present in the base package.
	@Bean //Without this Dependency Injection will not work.
	public Scanner getScanner() {
		return new Scanner(System.in);
	}

}
