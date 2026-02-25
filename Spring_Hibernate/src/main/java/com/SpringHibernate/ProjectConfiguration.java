package com.SpringHibernate;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.SpringHibernate")
public class ProjectConfiguration {
	
	
	//We have commented everything because we are making the connection in JPAUtil so there is no need of this bean now.
	
	
	//@Bean
	//@PostConstruct //We can either use Bean or PostConstruct to make a Bean but PostConstruct will run automatically after ioc has been created and we run the code. We don't need to Make objects.
	//When using PostConstruct we must remove autowired in the DAO class.
//	public EntityManager getEntityManager() {
//		EntityManagerFactory emf = Persistence.createEntityManagerFactory("postgres");
//		EntityManager em = emf.createEntityManager();
//		return em;
//	}

}
