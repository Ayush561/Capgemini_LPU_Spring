package Dependency_Injection_ArrayList_HashMap;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.*;

@Configuration
@ComponentScan(basePackages = "Dependency_Injection_ArrayList_HashMap")
public class AnnotationConfiguration {

	@Bean
	public List<String> getList(){
		return new ArrayList<String>();
		
	}
	
	@Bean
	public Map<String,Integer> getMap(){
		Map<String,Integer> map = new HashMap<String, Integer>();
		map.put("AYUSH",98);
		map.put("HIMANI", 92);
		return map;
	}
}
